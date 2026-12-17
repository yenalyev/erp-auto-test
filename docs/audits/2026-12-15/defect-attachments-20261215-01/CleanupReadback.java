import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only confirmation of IDs extracted from this invocation's first-run cleanup log. */
class CleanupReadback {
    public static void main(String[] args) throws Exception {
        System.setProperty("env", "dev");
        var manifest = new ObjectMapper().readTree(Files.readString(Path.of(args[0])));
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            for (var location : manifest.get("locations")) {
                long id = location.asLong();
                var storage = api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.ADMIN, null, id);
                assertThat(storage.statusCode()).isEqualTo(200);
                assertThat(storage.jsonPath().getBoolean("active")).as("Archived location %s", id).isFalse();
                var defects = api.executeWithQueryParams(ApiEndpointDefinition.DEFECT_GET_PAGE, UserRole.ADMIN,
                        Map.of("storageIds", List.of(id), "size", 500));
                assertThat(defects.statusCode()).isEqualTo(200);
                assertThat(defects.jsonPath().getList("content")).as("No residual defects in %s", id).isEmpty();
                System.out.println("PASS: archived location " + id + "; GET defect list empty");
            }
            for (var resource : manifest.get("resources")) {
                long id = resource.asLong();
                var response = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id);
                assertThat(response.statusCode()).isEqualTo(200);
                assertThat(response.jsonPath().getBoolean("active")).as("Archived resource %s", id).isFalse();
                System.out.println("PASS: archived resource " + id);
            }
        }
        System.out.println("PASS: first-run cleanup independently confirmed");
    }
}
