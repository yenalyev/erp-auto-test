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

/** One-run recovery: validate exact manifest names and relocation endpoints before any mutation. */
public class InventoryRevertCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var inventory = new InventoryFixture(context, api);
            var resources = new ResourceFixture(context, api);
            var relocations = new RelocationFixture(context, api);
            Set<Long> resourceIds = new HashSet<>();
            for (var node : manifest.path("resources")) {
                long id = node.path("id").asLong(); resourceIds.add(id);
                var resource = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id)).as(ResourceResponse.class);
                assertThat(resource.getName()).startsWith(manifest.path("marker").asText());
                assertThat(resource.getName()).isEqualTo(node.path("name").asText());
            }
            for (var node : manifest.path("locations")) {
                long id = node.path("id").asLong();
                var location = storages.getById(UserRole.ADMIN, id);
                assertThat(location.getName()).isEqualTo(node.path("name").asText());
                assertThat(location.getName()).startsWith(manifest.path("marker").asText());
                assertThat(inventory.listItems(id, UserRole.ADMIN)).allSatisfy(row ->
                        assertThat(row.getResource().getId()).isIn(resourceIds));
            }
            long issueId = manifest.path("relocationId").asLong();
            long sourceId = manifest.path("sourceId").asLong();
            long controlId = manifest.path("controlId").asLong();
            var get = api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                    Map.of("senderIds", sourceId, "size", 100, "page", 0));
            assertThat(get.statusCode()).isEqualTo(200);
            var issue = get.jsonPath().getList("content", RelocationResponse.class).stream()
                    .filter(row -> row.getId() == issueId).findFirst().orElseThrow();
            assertThat(issue.getSender().getId()).isEqualTo(sourceId);
            assertThat(issue.getRecipient().getId()).isEqualTo(controlId);
            assertThat(issue.getItems()).allSatisfy(row -> assertThat(row.getResource().getId()).isIn(resourceIds));
            // Reopen only these verified archived test locations to settle their pending issue.
            for (var node : manifest.path("locations")) {
                long id = node.path("id").asLong();
                if (!Boolean.TRUE.equals(storages.getById(UserRole.ADMIN, id).getActive()))
                    assertThat(storages.unarchive(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
            }
            if (issue.getState() == RelocationState.CREATED)
                relocations.resolve(UserRole.ADMIN, issueId, controlId, RelocationState.FINISHED);
            // Internal completed relocations cannot be deleted. Keep their history and clear
            // only these verified test locations, matching InventoryConcurrentIssueFixture.
            var locations = new ArrayList<com.fasterxml.jackson.databind.JsonNode>();
            manifest.path("locations").forEach(locations::add);
            for (var node : locations.reversed()) {
                long id = node.path("id").asLong();
                inventory.ensureClosed(id); inventory.clearStock(id);
                assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
            }
            for (long id : resourceIds) {
                var resource = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id)).as(ResourceResponse.class);
                if (Boolean.TRUE.equals(resource.getActive())) assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id)).as(ResourceResponse.class).getActive()).isFalse();
            }
            mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),
                    Map.of("result", "SUCCESS", "environment", "dev", "relocationSettled", issueId,
                            "archivedLocationIds", locations.stream().map(n -> n.path("id").asLong()).toList(),
                            "deactivatedResourceIds", resourceIds));
        }
    }
}
