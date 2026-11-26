import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import static org.assertj.core.api.Assertions.assertThat;

/** Resume only the two interrupted cleanup attempts evidenced by their saved fixture manifests. */
public class ProductionLocationColumnCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(args).hasSize(2);
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
        List<Map<String,Object>> results = new ArrayList<>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var resources = new ResourceFixture(context, api);
            var storages = new StorageFixture(context, api);
            for (var attempt : manifest.path("attempts")) {
                String marker = attempt.path("marker").asText();
                assertThat(marker).matches("prod-loc-[0-9a-f]{8}");
                List<ResourceResponse> catalog = resources.getPage(UserRole.ADMIN, true, marker);
                assertThat(catalog).hasSize(3).allSatisfy(r -> assertThat(r.getName())
                        .matches(java.util.regex.Pattern.quote(marker) + "-(input1|input2|output)_.+"));
                Set<Long> owned = catalog.stream().map(ResourceResponse::getId).collect(Collectors.toSet());
                for (var node : attempt.path("locations")) {
                    long id = node.asLong();
                    var location = storages.getById(UserRole.ADMIN, id);
                    assertThat(location.getName()).startsWith(marker + "-");
                    assertThat(location.getActive()).isFalse();
                    ProductionAlternativeBatchFixture.removeOwnedStockRows(context, api, id, owned);
                    assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                }
                for (var resource : catalog) {
                    var response = resources.deactivate(UserRole.ADMIN, resource.getId());
                    assertThat(response.statusCode()).as("Own resource %s: %s", resource.getId(), response.asString()).isBetween(200,299);
                    assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
                }
                results.add(Map.of("marker", marker, "resourceIds", owned, "stockRowsRemoved", true,
                        "resourcesArchived", true, "locationsRemainArchived", true));
            }
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),
                Map.of("environment", "dev", "result", "SUCCESS", "attempts", results));
    }
}
