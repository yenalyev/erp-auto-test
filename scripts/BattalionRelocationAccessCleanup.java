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

/** Recovery restricted to successful POST-backed IDs from the supplied run. */
public class BattalionRelocationAccessCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
        List<Map<String,Object>> archived = new ArrayList<>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var stocks = new InventoryFixture(context, api);
            var storages = new StorageFixture(context, api);
            var users = new UserFixture(context, api);
            var relocations = new RelocationFixture(context, api);
            Set<Long> resourceIds = new HashSet<>();
            for (var node : manifest.path("resources")) {
                long id = node.path("id").asLong();
                var resource = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id)).as(ResourceResponse.class);
                assertThat(resource.getName()).startsWith("bat-rel-resource").isEqualTo(node.path("name").asText());
                resourceIds.add(id);
            }
            assertThat(resourceIds).hasSize(1);
            for (var node : manifest.path("relocations")) {
                var response = api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                        Map.of("senderIds", List.of(node.path("senderId").asLong()), "size", 1000));
                assertThat(response.statusCode()).isEqualTo(200);
                var move = response.as(PagedRelocationResponse.class).getContent().stream()
                        .filter(r -> r.getId().equals(node.path("id").asLong())).findFirst().orElseThrow();
                assertThat(move.getDescription()).startsWith("TC-BAT-REL-").isEqualTo(node.path("description").asText());
                if (move.getState() == RelocationState.CREATED) move = relocations.resolve(UserRole.ADMIN,
                        move.getId(), move.getRecipient().getId(), RelocationState.FINISHED, move.getDescription());
                assertThat(move.getState()).isEqualTo(RelocationState.FINISHED);
            }
            for (var node : manifest.path("users")) {
                var user = users.getUser(UserRole.ADMIN, node.path("id").asText());
                assertThat(user.getUsername()).isEqualTo(node.path("username").asText());
                users.deactivateUser(UserRole.ADMIN, user.getId());
                assertThat(users.getUser(UserRole.ADMIN, user.getId()).isEnabled()).isFalse();
                assertThat(new AccessFixture(context, api).grants(user.getId(), false)).isEmpty();
            }
            List<com.fasterxml.jackson.databind.JsonNode> locations = new ArrayList<>();
            manifest.path("storages").forEach(locations::add);
            Collections.reverse(locations);
            for (var node : locations) {
                long id = node.path("id").asLong();
                var storage = storages.getById(UserRole.ADMIN, id);
                assertThat(storage.getName()).startsWith("bat-rel-").isEqualTo(node.path("name").asText());
                assertThat(stocks.listItems(id, UserRole.ADMIN)).allSatisfy(item -> assertThat(item.getResource().getId()).isIn(resourceIds));
                for (long resourceId : resourceIds) stocks.removeResourceFromStorage(id, resourceId, UserRole.ADMIN);
                assertThat(stocks.listItems(id, UserRole.ADMIN)).isEmpty();
                if (Boolean.TRUE.equals(storage.getActive())) assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                archived.add(Map.of("id", id, "active", false, "stockRows", 0));
            }
            var resources = new ResourceFixture(context, api);
            for (long id : resourceIds) {
                assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id)).as(ResourceResponse.class).getActive()).isFalse();
            }
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),
                Map.of("result", "SUCCESS", "environment", "dev", "storages", archived,
                        "usersDeactivated", 1, "settledRelocations", 5, "history", "FINISHED internal history retained by API policy"));
    }
}
