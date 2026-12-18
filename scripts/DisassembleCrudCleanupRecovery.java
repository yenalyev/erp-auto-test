import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery for the exact manifest from the first legacy CRUD execution only. */
public class DisassembleCrudCleanupRecovery {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper().findAndRegisterModules();
        String md = Files.readString(Path.of(args[0])).replace("\r\n", "\n");
        var manifest = mapper.readTree(md.substring(md.indexOf("```json\n") + 8, md.lastIndexOf("```")));
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var resources = new ResourceFixture(context, api); var storages = new StorageFixture(context, api);
            // Validate exact names and already archived locations before any mutation.
            for (var node : manifest.path("locations")) {
                var value = storages.getById(UserRole.ADMIN, node.path("id").asLong());
                assertThat(value.getName()).isEqualTo(node.path("name").asText());
                assertThat(value.getActive()).isFalse();
            }
            for (var node : manifest.path("resources")) {
                var value = resources.getById(UserRole.ADMIN, node.path("id").asLong());
                assertThat(value.getName()).isEqualTo(node.path("name").asText());
            }
            assertThat(new TechnologicalMapFixture(context, api).deactivateTechMap(UserRole.ADMIN,
                    manifest.path("techMapId").asLong(), manifest.path("storageId").asLong()).statusCode()).isBetween(200, 299);
            for (var node : manifest.path("resources")) {
                long id = node.path("id").asLong();
                if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN, id).getActive()))
                    assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
                assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
            }
        }
        Files.writeString(Path.of(args[1]), "# CRUD r1 cleanup recovery\n\nExact owned locations confirmed archived by GET; own tech map deactivated; both exact owned resources inactive by GET. Historical r1 disassemblies and receipts remain on archived locations. No shared parent or supplier was modified.\n");
    }
}
