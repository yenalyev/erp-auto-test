import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery only for exact names and IDs proved by this session's successful POST responses. */
public class ProductionAlternativeBatchCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        assertThat(args).hasSize(2);
        var mapper = new ObjectMapper();
        String source = Files.readString(Path.of(args[0])).replace("\r\n", "\n");
        var manifest = mapper.readTree(source.substring(source.indexOf("```json\n") + 8, source.lastIndexOf("```")));
        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
        Set<Long> ownedIds = new LinkedHashSet<>();
        for (var resource : manifest.path("resources")) ownedIds.add(resource.path("id").asLong());
        assertThat(ownedIds).hasSize(12);
        var results = new ArrayList<Map<String, Object>>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var resources = new ResourceFixture(context, api);
            for (var entry : manifest.path("resources")) {
                var actual = resources.getById(UserRole.ADMIN, entry.path("id").asLong());
                assertThat(actual.getName()).isEqualTo(entry.path("name").asText()).startsWith("alt-day-");
            }
            for (var entry : manifest.path("storages")) {
                long id = entry.path("id").asLong();
                var actual = storages.getById(UserRole.ADMIN, id);
                assertThat(actual.getName()).isEqualTo(entry.path("name").asText()).startsWith("alt-day-");
                boolean wasActive = Boolean.TRUE.equals(actual.getActive());
                if (!wasActive) assertThat(storages.unarchive(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                try { ProductionAlternativeBatchFixture.removeOwnedStockRows(context, api, id, ownedIds); }
                finally { assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299); }
                assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                results.add(Map.of("storageId", id, "active", false, "stockRows", 0));
            }
            for (var entry : manifest.path("resources")) {
                long id = entry.path("id").asLong();
                ResourceResponse actual = resources.getById(UserRole.ADMIN, id);
                if (Boolean.TRUE.equals(actual.getActive())) {
                    var response = resources.deactivate(UserRole.ADMIN, id);
                    assertThat(response.statusCode()).as("Resource cleanup %s: %s", id, response.asString()).isBetween(200, 299);
                }
                assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
            }
        }
        Files.writeString(Path.of(args[1]), "# Alternative batch cleanup recovery\n\n```json\n"
                + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(Map.of("result", "PASS", "environment", "dev",
                        "locations", results, "inactiveResources", ownedIds)) + "\n```\n");
    }
}
