import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery is restricted to successful responses saved from this exact run. No name-prefix sweep. */
public class NonSeriesTransferCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper = new ObjectMapper().findAndRegisterModules();
        var manifest = mapper.readTree(Files.readString(Path.of(args[0])));
        Set<Long> locations = new LinkedHashSet<>();
        Map<Long, String> locationNames = new LinkedHashMap<>();
        Map<Long, String> resourceNames = new LinkedHashMap<>();
        Map<Long, RelocationResponse> transfers = new LinkedHashMap<>();
        for (var item : manifest) {
            if (item.has("features") && item.path("name").asText().startsWith("nsp-transfer-")) {
                locations.add(item.path("id").asLong());
                locationNames.put(item.path("id").asLong(), item.path("name").asText());
            }
            if (item.has("unit") && item.path("name").asText().startsWith("nsp-transfer-"))
                resourceNames.put(item.path("id").asLong(), item.path("name").asText());
            if (item.hasNonNull("productResource"))
                resourceNames.put(item.path("productResource").path("id").asLong(), item.path("productResource").path("name").asText());
            if (item.path("state").asText().equals("CREATED") && item.path("sender").path("name").asText().startsWith("nsp-transfer-"))
                transfers.put(item.path("id").asLong(), mapper.treeToValue(item, RelocationResponse.class));
        }
        assertThat(locations).isNotEmpty().hasSizeLessThanOrEqualTo(12);
        assertThat(locations.size() * 2).isEqualTo(resourceNames.size() * 3);
        var results = new ArrayList<Map<String, Object>>();
        var retained = new LinkedHashSet<Long>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var resources = new ResourceFixture(context, api);
            var inventory = new InventoryFixture(context, api);
            var relocations = new RelocationFixture(context, api);
            for (var entry : locationNames.entrySet()) {
                var actual = storages.getById(UserRole.ADMIN, entry.getKey());
                assertThat(actual.getName()).isEqualTo(entry.getValue());
                if (!Boolean.TRUE.equals(actual.getActive()))
                    assertThat(storages.unarchive(UserRole.ADMIN, entry.getKey()).statusCode()).isEqualTo(200);
            }
            for (var entry : resourceNames.entrySet())
                assertThat(resources.getById(UserRole.ADMIN, entry.getKey()).getName()).isEqualTo(entry.getValue());
            for (var transfer : transfers.values()) {
                var pending = relocations.findInTransitById(UserRole.ADMIN, transfer.getSender().getId(), transfer.getId());
                if (pending != null && pending.getState() == RelocationState.CREATED) {
                    relocations.resolve(UserRole.ADMIN, transfer.getId(), transfer.getRecipient().getId(), RelocationState.CANCELLED);
                    relocations.resolve(UserRole.ADMIN, transfer.getId(), transfer.getSender().getId(), RelocationState.RETURNED);
                }
                assertThat(relocations.findInTransitById(UserRole.ADMIN, transfer.getSender().getId(), transfer.getId())).isNull();
            }
            for (Long location : locations) {
                for (Long resource : resourceNames.keySet()) inventory.removeResourceFromStorage(location, resource, UserRole.ADMIN);
                for (Long resource : resourceNames.keySet())
                    assertThat(com.erp.utils.helpers.ProductionStockAssertions.resourceStockExact(api, location, UserRole.ADMIN, resource)).isZero();
            }
            for (Long resource : resourceNames.keySet()) {
                if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN, resource).getActive())) {
                    var response = resources.deactivate(UserRole.ADMIN, resource);
                    assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
                }
                assertThat(resources.getById(UserRole.ADMIN, resource).getActive()).isFalse();
            }
            for (Long location : locations) {
                assertThat(storages.deactivate(UserRole.ADMIN, location).statusCode()).isEqualTo(200);
                assertThat(storages.getById(UserRole.ADMIN, location).getActive()).isFalse();
                results.add(Map.of("location", location, "active", false, "ownStock", 0));
            }
            for (var item : manifest) if (item.hasNonNull("productResource")) {
                var read = api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                        null, item.path("id").asLong(), item.path("storage").path("id").asLong());
                assertThat(read.statusCode()).isIn(200,400,404);
                if (read.statusCode()==200) retained.add(item.path("id").asLong());
            }
        }
        Files.writeString(Path.of(args[1]), "# Recovery of the initial NSP transfer attempt\n\n"
                + "Only exact owned locations and resources from successful responses were touched. "
                + "The pending transfer was cancelled/returned. Stock rows removed; resources and locations archived with GET. "
                + "Retained production IDs after GET: " + retained + ". Initial-attempt receipt 26936 remains under archived 5814 because the first cleanup removed its original batches. Settled/returned relocation history is immutable. "
                + "No database or product-code changes were made.\n\n```json\n"
                + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(results) + "\n```\n");
    }
}
