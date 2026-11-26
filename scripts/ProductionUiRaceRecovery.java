import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.query.*;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recover only artifacts proved by the supplied successful-POST manifest from the failed UI gate run. */
public class ProductionUiRaceRecovery {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper = new ObjectMapper();
        String text = Files.readString(Path.of(args[0])).replace("\r\n", "\n");
        var manifest = mapper.readTree(text.substring(text.indexOf("```json\n") + 8, text.lastIndexOf("```")));
        String marker = manifest.path("marker").asText();
        assertThat(marker).startsWith("alt-day-").hasSizeGreaterThan(10);
        Set<Long> resourceIds = new LinkedHashSet<>();
        manifest.path("resources").forEach(r -> resourceIds.add(r.path("id").asLong()));
        assertThat(resourceIds).hasSize(6);
        var failures = new ArrayList<String>();
        var deleted = new ArrayList<Long>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var resources = new ResourceFixture(context, api);
            var inventory = new InventoryFixture(context, api);
            var production = new ProductionFixture(context, api);
            var relocations = new RelocationFixture(context, api);
            List<Long> locationIds = new ArrayList<>();
            for (var location : manifest.path("storages")) {
                long id = location.path("id").asLong();
                var actual = storages.getById(UserRole.ADMIN, id);
                assertThat(actual.getName()).isEqualTo(location.path("name").asText()).startsWith(marker);
                locationIds.add(id);
            }
            for (var resource : manifest.path("resources")) {
                var actual = resources.getById(UserRole.ADMIN, resource.path("id").asLong());
                assertThat(actual.getName()).isEqualTo(resource.path("name").asText()).startsWith(marker);
            }
            try {
                for (long id : locationIds) {
                    if (!Boolean.TRUE.equals(storages.getById(UserRole.ADMIN, id).getActive()))
                        assertThat(storages.unarchive(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                }
                for (long id : resourceIds) {
                    if (!Boolean.TRUE.equals(resources.getById(UserRole.ADMIN, id).getActive()))
                        assertThat(resources.unarchive(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                }
                for (var location : manifest.path("storages")) {
                    if (!location.path("name").asText().contains("-work") && !location.path("name").asText().contains("-control")) continue;
                    long id = location.path("id").asLong();
                    var journal = api.executeWithQueryParams(ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,
                            UserRole.ADMIN, ProductionJournalQuery.uiDefaults(id).toQueryParams());
                    assertThat(journal.statusCode()).isEqualTo(200);
                    var records = DatabaseIntegrityValidator.extractList(journal, ManufacturingItemResponse.class);
                    var receives = relocations.getJournalPage(RelocationJournalQuery.receivedHistoryUi(id).toBuilder().pageSize(100).build(), UserRole.ADMIN);
                    assertThat(records).allSatisfy(r -> assertThat(r.getProduct().getId()).isIn(resourceIds));
                    assertThat(receives).allSatisfy(r -> {
                        assertThat(r.getRecipient().getId()).isEqualTo(id);
                        assertThat(r.getItems()).allSatisfy(item -> assertThat(item.getResource().getId()).isIn(resourceIds));
                    });
                    if (records.isEmpty() && receives.isEmpty()) continue;
                    Map<Long, Double> restore = new LinkedHashMap<>(); resourceIds.forEach(r -> restore.put(r, 0.0));
                    receives.forEach(r -> r.getItems().forEach(item -> restore.merge(item.getResource().getId(), item.getAmount().doubleValue(), Double::sum)));
                    for (var summary : records) {
                        var record = production.getById(UserRole.ADMIN, summary.getId(), id);
                        restore.merge(record.getProduct().getId(), record.getAmount(), Double::sum);
                        record.getInput().forEach(input -> restore.merge(input.getResource().getId(), -input.getTotalAmount(), Double::sum));
                    }
                    assertThat(restore.values()).allSatisfy(amount -> assertThat(amount).isGreaterThanOrEqualTo(0));
                    inventory.ensureClosed(id); inventory.openSession(id);
                    try { inventory.conductInventory(id, UserRole.ADMIN, InventoryDataFactory.seedAmounts(restore)); }
                    finally { inventory.closeSession(id); }
                    for (var record : records) { production.deleteAs(UserRole.ADMIN, record.getId(), id); deleted.add(record.getId()); }
                    for (var receive : receives) { relocations.deleteRelocation(UserRole.ADMIN, receive.getId(), id); deleted.add(receive.getId()); }
                    var after = api.executeWithQueryParams(ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,
                            UserRole.ADMIN, ProductionJournalQuery.uiDefaults(id).toQueryParams());
                    assertThat(DatabaseIntegrityValidator.extractPageTotalElements(after)).isZero();
                    assertThat(relocations.getJournalPage(RelocationJournalQuery.receivedHistoryUi(id), UserRole.ADMIN)).isEmpty();
                }
            } catch (Throwable failure) { failures.add(failure.toString()); }
            finally {
                for (long id : locationIds) {
                    try { ProductionAlternativeBatchFixture.removeOwnedStockRows(context, api, id, resourceIds); }
                    catch (Throwable failure) { failures.add("stock " + id + ": " + failure.getMessage()); }
                }
                Collections.reverse(locationIds);
                for (long id : locationIds) {
                    try {
                        if (Boolean.TRUE.equals(storages.getById(UserRole.ADMIN, id).getActive()))
                            assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                        assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                    } catch (Throwable failure) { failures.add("archive " + id + ": " + failure.getMessage()); }
                }
                for (long id : resourceIds) {
                    try {
                        if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN, id).getActive()))
                            assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                        assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
                    } catch (Throwable failure) { failures.add("resource " + id + ": " + failure.getMessage()); }
                }
            }
        }
        Files.writeString(Path.of(args[1]), "# UI race preparation recovery\n\n```json\n"
                + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(Map.of("result", failures.isEmpty() ? "PASS" : "PARTIAL",
                        "marker", marker, "deletedProductionAndRelocationIds", deleted, "failures", failures)) + "\n```\n");
        assertThat(failures).as("Recovery").isEmpty();
    }
}
