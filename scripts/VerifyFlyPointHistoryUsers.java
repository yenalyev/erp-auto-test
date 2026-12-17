import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.enums.UserRole;
import com.erp.fixtures.UserFixture;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.AuthService;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only verification of exact test users: no update, revoke, or deactivate calls. */
public class VerifyFlyPointHistoryUsers {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var manifest = new ObjectMapper().readTree(Files.readString(Path.of(args[0])));
        var rows = new ArrayList<String>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var users = new UserFixture(new GlobalTestContext(), new ApiExecutor(new SessionClient(), auth));
            for (var node : manifest.get("users")) {
                String id = node.path("id").asText(), username = node.path("username").asText();
                assertThat(username).startsWith("autotest-");
                var current = users.getUser(UserRole.ADMIN, id);
                assertThat(current.getUsername()).isEqualTo(username);
                rows.add("- User " + id + " (`" + username + "`): enabled=" + current.isEnabled() + "; GET only.");
                Files.writeString(Path.of(args[1]), "# Read-only verification of this task's other test users\n\n"
                        + String.join("\n", rows) + "\n");
                assertThat(current.isEnabled()).isFalse();
            }
        }
        System.out.println("Verified disabled users with GET only: " + rows.size());
    }
}
