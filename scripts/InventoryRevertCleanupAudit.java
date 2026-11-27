import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only final verification of exact POST-created IDs from this task's Allure evidence. */
public class InventoryRevertCleanupAudit {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        var checkedLocations = new ArrayList<Long>(); var checkedResources = new ArrayList<Long>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var storages = new StorageFixture(new GlobalTestContext(), api);
            for (var node : manifest.path("locations")) {
                long id = node.path("id").asLong(); var saved = storages.getById(UserRole.ADMIN, id);
                assertThat(saved.getName()).isEqualTo(node.path("name").asText()).startsWith("inv-revert-");
                assertThat(saved.getActive()).isFalse();
                assertThat(saved.getItems()).allSatisfy(row -> assertThat(row.getAmount()).isEqualTo(0.0));
                checkedLocations.add(id);
            }
            for (var node : manifest.path("resources")) {
                long id = node.path("id").asLong();
                var get = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id));
                assertThat(get.statusCode()).isEqualTo(200); var saved = get.as(ResourceResponse.class);
                assertThat(saved.getName()).isEqualTo(node.path("name").asText()).startsWith("inv-revert-");
                assertThat(saved.getActive()).isFalse(); checkedResources.add(id);
            }
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),
                Map.of("environment", "dev", "result", "SUCCESS", "readOnly", true,
                        "archivedLocationIds", checkedLocations, "inactiveResourceIds", checkedResources));
    }
}
