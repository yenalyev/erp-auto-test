import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.AccessFixture;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only confirmation for exact successful POST IDs from this task's Allure evidence. */
public class VerifyLocationProviderCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Files.readString(Path.of(args[0])));
        List<Map<String,Object>> verified = new ArrayList<>();
        List<Map<String,Object>> verifiedUsers = new ArrayList<>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var storages = new StorageFixture(new GlobalTestContext(), api);
            for (var expected : manifest) {
                assertThat(expected.get("name").asText()).startsWith("loc-provider-omitted-loc_");
                var stored = storages.getById(UserRole.ADMIN, expected.get("id").asLong());
                assertThat(stored.getName()).isEqualTo(expected.get("name").asText());
                assertThat(stored.getActive()).isFalse();
                verified.add(Map.of("id",stored.getId(),"name",stored.getName(),"active",false,"readAt",System.currentTimeMillis()));
            }
            if (args.length > 2) {
                var users = new UserFixture(new GlobalTestContext(), api);
                var access = new AccessFixture(new GlobalTestContext(), api);
                for (var expected : mapper.readTree(Files.readString(Path.of(args[2])))) {
                    var user = users.getUser(UserRole.ADMIN, expected.get("id").asText());
                    assertThat(user.getUsername()).startsWith("autotest-permission-");
                    assertThat(user.isEnabled()).isFalse();
                    assertThat(access.grants(user.getId(), false)).isEmpty();
                    verifiedUsers.add(Map.of("id",user.getId(),"enabled",false,"activeGrants",0,"run",expected.get("run").asText()));
                }
            }
        }
        Files.writeString(Path.of(args[1]), "# Read-only cleanup confirmation\n\nExact successful POST IDs; no mutations.\n\n```json\n"
                + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(verified) + "\n```\n"
                + (verifiedUsers.isEmpty() ? "" : "\n## Test users — GET readback\n\n```json\n"
                + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(verifiedUsers) + "\n```\n"));
        System.out.println("Verified archived locations: " + verified.size());
    }
}
