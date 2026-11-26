import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.request.*;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recover only the explicitly identified artifacts of the 21 October cleanup-failed run. */
public class FlyPointVisibilityCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        long resourceId = 5341L;
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var inventory = new InventoryFixture(context, api);
            var resource = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN,
                    String.valueOf(resourceId)).as(ResourceResponse.class);
            assertThat(resource.getName()).startsWith("fpvis-db1dfaec-resource-");
            var results = new ArrayList<Map<String, Object>>();
            for (long id : List.of(4550L, 4548L, 4549L)) {
                var current = inventory.listItems(id, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000));
                assertThat(current).allSatisfy(i -> assertThat(i.getResource().getId()).isEqualTo(resourceId));
                if (!current.isEmpty()) {
                    inventory.ensureClosed(id);
                    inventory.openSession(id);
                    try {
                        inventory.conductInventory(id, UserRole.ADMIN, InventoryRequest.builder()
                                .knownResourceIds(current.stream().map(i -> i.getResource().getId()).toList())
                                .resources(current.stream().map(i -> ResourceUsageRequest.builder()
                                        .resourceId(i.getResource().getId()).version(i.getVersion())
                                        .amount(BigDecimal.ZERO).removed(true).build()).toList())
                                .comment("fpvis-db1dfaec owned cleanup recovery").build());
                    } finally { inventory.closeSession(id); }
                }
                var after = inventory.listItems(id, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000));
                assertThat(after).isEmpty();
                results.add(Map.of("storageId", id, "beforeCount", current.size(), "afterCount", after.size()));
            }
            assertThat(new ResourceFixture(context, api).deactivate(UserRole.ADMIN, resourceId).statusCode()).isIn(200, 204);
            var after = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN,
                    String.valueOf(resourceId)).as(ResourceResponse.class);
            assertThat(after.getActive()).isFalse();
            new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(
                    Path.of("docs/audits/2026-10-21/fly-point-visibility-initial-cleanup.json").toFile(),
                    Map.of("result", "SUCCESS", "environment", "dev", "resourceId", resourceId,
                            "resourceActive", after.getActive(), "storages", results));
        }
    }
}
