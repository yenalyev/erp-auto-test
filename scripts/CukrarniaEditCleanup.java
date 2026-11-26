import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recover only owned parent IDs from this feature's successful-create/failed-cleanup evidence. */
public class CukrarniaEditCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(args).hasSize(2);
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
        var results = new ArrayList<Map<String, Object>>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var inventory = new InventoryFixture(context, api);
            var maps = new TechnologicalMapFixture(context, api);
            for (var node : manifest.path("storageIds")) {
                long id = node.asLong();
                assertThat(id).isPositive();
                var storage = storages.getById(UserRole.ADMIN, id);
                assertThat(storage.getName()).startsWith("tm-cuk-").contains("-child-");
                assertThat(inventory.listItems(id, UserRole.ADMIN, Map.of("showZeroStock", true, "size", 1000))).isEmpty();
                assertThat(maps.getActiveTechMapsByName(id, UserRole.ADMIN, "tm-cuk-")).isEmpty();
                if (Boolean.TRUE.equals(storage.getActive()))
                    assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                results.add(Map.of("id", id, "name", storage.getName(), "active", false));
            }
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),
                Map.of("environment", "dev", "status", "SUCCESS", "sourceManifest", args[0], "storages", results));
    }
}
