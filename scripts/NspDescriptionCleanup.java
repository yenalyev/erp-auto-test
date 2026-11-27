import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Resume only archival after successful rollback, using the exact successful-response manifest. */
public class NspDescriptionCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
        String marker = manifest.path("marker").asText();
        assertThat(marker).startsWith("nsp-transfer-").hasSize(49);
        var proof = new ArrayList<Map<String, Object>>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var resources = new ResourceFixture(context, api);
            var inventory = new InventoryFixture(context, api);
            var moves = new RelocationFixture(context, api);
            long source = manifest.path("sourceId").asLong();
            var gone = api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                    null, manifest.path("productionId").asLong(), source);
            assertThat(gone.statusCode()).isIn(400, 404);
            assertThat(moves.getJournalPage(RelocationJournalQuery.receivedHistoryUi(source).toBuilder().pageSize(100).build(), UserRole.ADMIN))
                    .noneMatch(r -> r.getId().equals(manifest.path("receiptId").asLong()));
            assertThat(moves.findInTransitById(UserRole.ADMIN, source, manifest.path("transferId").asLong())).isNull();
            // Validate every ownership boundary before the first mutation.
            for (var location : manifest.path("locations"))
                assertThat(storages.getById(UserRole.ADMIN, location.path("id").asLong()).getName())
                        .startsWith(marker).isEqualTo(location.path("name").asText());
            for (var resource : manifest.path("resources"))
                assertThat(resources.getById(UserRole.ADMIN, resource.path("id").asLong()).getName())
                        .startsWith(marker).isEqualTo(resource.path("name").asText());
            for (var location : manifest.path("locations")) {
                long id = location.path("id").asLong();
                var rows = inventory.listItems(id, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000));
                assertThat(rows).allSatisfy(row -> {
                    assertThat(row.getResource().getName()).startsWith(marker);
                    assertThat(row.getAmount()).isZero();
                });
                for (var resource : manifest.path("resources")) {
                    long item = resource.path("id").asLong();
                    assertThat(inventory.getResourceStock(id, item, UserRole.ADMIN)).isZero();
                    if (rows.stream().anyMatch(row -> row.getResource().getId().equals(item)))
                        inventory.removeResourceFromStorage(id, item, UserRole.ADMIN);
                }
                assertThat(inventory.listItems(id, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000))).isEmpty();
            }
            for (var resource : manifest.path("resources")) {
                long id = resource.path("id").asLong();
                if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN, id).getActive()))
                    assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
                proof.add(Map.of("resourceId", id, "active", false));
            }
            for (var location : manifest.path("locations")) {
                long id = location.path("id").asLong();
                if (Boolean.TRUE.equals(storages.getById(UserRole.ADMIN, id).getActive()))
                    assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                proof.add(Map.of("locationId", id, "active", false, "stock", 0));
            }
        }
        Files.writeString(Path.of(args[1]), "# Відновлення cleanup після Connection refused\n\n"
                + "Перевірено точні ID/назви з успішних відповідей цього прогону. Виробництво й надходження вже видалено; "
                + "переміщення не в дорозі; всі власні запаси нульові. Лише власні порожні stock rows прибрано; "
                + "ресурси й локації, включно з постачальником, архівовано й повторно прочитано GET.\n\n```json\n"
                + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(proof) + "\n```\n");
    }
}
