import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Verify exact locations from successful POST responses; recovery requires an explicit flag. */
public class VerifyReceivedDateCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Files.readString(Path.of(args[0])));
        assertThat(manifest.size()).isBetween(1, 30);
        var rows = new ArrayList<String>();
        var active = new ArrayList<Long>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var storages = new StorageFixture(new GlobalTestContext(), api);
            boolean recover = args.length > 2 && args[2].equals("archive-owned");
            var fields = manifest.fields();
            while (fields.hasNext()) {
                var entry = fields.next();
                long id = Long.parseLong(entry.getKey());
                var actual = storages.getById(UserRole.ADMIN, id);
                assertThat(actual.getName()).isEqualTo(entry.getValue().asText());
                if (recover && Boolean.TRUE.equals(actual.getActive())) {
                    new com.erp.fixtures.InventoryFixture(new GlobalTestContext(), api).clearStock(id);
                    assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                    actual = storages.getById(UserRole.ADMIN, id);
                }
                if (!Boolean.FALSE.equals(actual.getActive())) active.add(id);
                rows.add("- " + id + ": active=" + actual.getActive());
            }
            if (args.length > 3) {
                var users = new com.erp.fixtures.UserFixture(new GlobalTestContext(), api);
                var access = new com.erp.fixtures.AccessFixture(new GlobalTestContext(), api);
                var ownedUsers = mapper.readTree(Files.readString(Path.of(args[3]))).fields();
                while (ownedUsers.hasNext()) {
                    var entry = ownedUsers.next();
                    var actual = users.getUser(UserRole.ADMIN, entry.getKey());
                    assertThat(actual.getUsername()).isEqualTo(entry.getValue().asText());
                    assertThat(actual.isEnabled()).isFalse();
                    assertThat(access.grants(entry.getKey(), false)).isEmpty();
                    rows.add("- User " + entry.getKey() + ": enabled=false, active grants=[]");
                }
            }
        }
        Files.writeString(Path.of(args[1]), "# Receipt cleanup: independent GET readback\n\n"
                + "ERP dev. Exact IDs and names from successful POST responses; GET verifies final state.\n\n"
                + String.join("\n", rows) + "\n\nActive remaining: " + active + "\n");
        assertThat(active).as("All locations owned by this run are archived").isEmpty();
    }
}
