import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Exact successful-POST ownership only. User explicitly approved retirement of the two moved units. */
public class EquipmentHistoryExcelCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
        var checks = new ArrayList<Map<String, Object>>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var equipment = new EquipmentFixture(context, api);
            var resources = new ResourceFixture(context, api);
            var inventory = new InventoryFixture(context, api);
            var users = new UserFixture(context, api);
            var access = new AccessFixture(context, api);
            // Validate every identity before the first mutation.
            Set<Long> locationIds = new HashSet<>();
            for (var node : manifest.path("storages")) {
                long id = node.path("id").asLong(); locationIds.add(id);
                assertThat(storages.getById(UserRole.ADMIN, id).getName()).isEqualTo(node.path("name").asText()).startsWith("hist-tabs-access-");
            }
            for (var node : manifest.path("resources"))
                assertThat(resources.getById(UserRole.ADMIN, node.path("id").asLong()).getName()).isEqualTo(node.path("name").asText()).startsWith("hist-tabs-access-");
            Set<Long> moved = new HashSet<>();
            for (var node : manifest.path("equipment")) {
                var response = api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, node.path("id").asLong());
                assertThat(response.statusCode()).isIn(200, 404);
                if (response.statusCode() == 200) {
                    var unit = response.as(EquipmentResponse.class);
                    assertThat(unit.getName()).isEqualTo(node.path("name").asText());
                    assertThat(unit.getInventoryNumber()).isEqualTo(node.path("inventoryNumber").asText());
                    assertThat(unit.getStorage().getId()).isIn(locationIds);
                    if (!unit.getStorage().getId().equals(node.path("originalStorageId").asLong())) moved.add(unit.getId());
                }
            }
            assertThat(moved).as("Only the two explicitly approved moved units").containsExactlyInAnyOrder(2369L, 2371L);
            for (var node : manifest.path("users"))
                assertThat(users.getUser(UserRole.ADMIN, node.path("id").asText()).getUsername()).isEqualTo(node.path("username").asText()).startsWith("autotest-permission-");
            for (var node : manifest.path("users")) {
                String id = node.path("id").asText();
                users.deactivateUser(UserRole.ADMIN, id);
                assertThat(users.getUser(UserRole.ADMIN, id).isEnabled()).isFalse();
                assertThat(access.grants(id, false)).isEmpty();
                checks.add(Map.of("kind", "user", "id", id, "enabled", false, "grants", 0));
            }
            for (var node : manifest.path("equipment")) {
                long id = node.path("id").asLong(), original = node.path("originalStorageId").asLong();
                var response = api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id);
                if (response.statusCode() == 404) { checks.add(Map.of("kind", "equipment", "id", id, "deleted", true)); continue; }
                assertThat(response.statusCode()).isEqualTo(200);
                if (moved.contains(id)) {
                    equipment.changeEquipmentStatus(UserRole.ADMIN, id, EquipmentStatus.RETIRED);
                    assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id)
                            .as(EquipmentResponse.class).getStatus()).isEqualTo(EquipmentStatus.RETIRED);
                    checks.add(Map.of("kind", "equipment", "id", id, "status", "RETIRED", "history", "User-approved immutable transfers and receipt anchors retained"));
                } else {
                    long receipt = equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, original, id);
                    equipment.deleteRelocation(UserRole.ADMIN, receipt, original);
                    assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id).statusCode()).isEqualTo(404);
                    checks.add(Map.of("kind", "equipment", "id", id, "deleted", true));
                }
            }
            for (var node : manifest.path("receives")) {
                long id = node.path("id").asLong(), storage = node.path("recipientId").asLong();
                var response = api.executeRelocationDelete(id, storage, UserRole.ADMIN);
                assertThat(response.statusCode()).as("Delete own resource receive %s", id).isIn(200, 204, 404);
            }
            for (var node : manifest.path("resources")) {
                long id = node.path("id").asLong();
                for (Long storage : locationIds) inventory.removeResourceFromStorage(storage, id, UserRole.ADMIN);
                if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN, id).getActive()))
                    assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
                checks.add(Map.of("kind", "resource", "id", id, "active", false));
            }
            var locations = new ArrayList<com.fasterxml.jackson.databind.JsonNode>();
            manifest.path("storages").forEach(locations::add);
            locations.sort(Comparator.comparingLong((com.fasterxml.jackson.databind.JsonNode n) -> n.path("id").asLong()).reversed());
            for (var node : locations) {
                long id = node.path("id").asLong();
                if (Boolean.TRUE.equals(storages.getById(UserRole.ADMIN, id).getActive()))
                    assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                assertThat(inventory.listItems(id, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000))).isEmpty();
                checks.add(Map.of("kind", "storage", "id", id, "active", false, "resourceRows", 0));
            }
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),
                Map.of("result", "SUCCESS", "environment", "dev", "sourceManifest", args[0], "checks", checks));
        System.out.println("Verified owned cleanup entities: " + checks.size());
    }
}
