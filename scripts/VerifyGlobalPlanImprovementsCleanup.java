import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Audit exact POST-evidenced IDs; optional recovery of this run's empty runtime-actor locations. */
public class VerifyGlobalPlanImprovementsCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(args.length).isBetween(3, 4); // resources CSV, locations CSV, Markdown; optional actor-location CSV
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var lines = new ArrayList<String>(List.of("# Повторна перевірка cleanup глобальних планів", "",
                "ERP dev; точні ID з успішних POST цих прогонів. Ресурси та основні локації лише читаються.", ""));
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            if (args.length == 4) {
                var context = new GlobalTestContext();
                var storages = new StorageFixture(context, api);
                var inventory = new InventoryFixture(context, api);
                for (String raw : args[3].split(",")) {
                    long id = Long.parseLong(raw);
                    var location = storages.getById(UserRole.ADMIN, id);
                    assertThat(location.getName()).startsWith("autotest-owner_2-loc_");
                    assertThat(inventory.listItems(id, UserRole.ADMIN))
                            .allSatisfy(row -> assertThat(row.getAmount()).isZero());
                    if (Boolean.TRUE.equals(location.getActive()))
                        assertThat(storages.deactivate(UserRole.ADMIN, id).statusCode()).isEqualTo(200);
                    assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
                    lines.add("- Runtime actor location " + id + ": stock=0; archived; GET 200, active=false, " + location.getName());
                }
            }
            for (String raw : args[0].split(",")) {
                long id = Long.parseLong(raw);
                var read = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id));
                assertThat(read.statusCode()).isEqualTo(200);
                var resource = read.as(ResourceResponse.class);
                assertThat(resource.getName()).startsWith("GP-IMP-");
                assertThat(resource.getActive()).isFalse();
                lines.add("- Resource " + id + ": GET 200, active=false, " + resource.getName());
            }
            for (String raw : args[1].split(",")) {
                long id = Long.parseLong(raw);
                var read = api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id));
                assertThat(read.statusCode()).isEqualTo(200);
                var storage = read.as(StorageResponse.class);
                assertThat(storage.getName()).startsWith("gp-imp-");
                assertThat(storage.getActive()).isFalse();
                lines.add("- Location " + id + ": GET 200, active=false, " + storage.getName());
            }
        }
        Files.writeString(Path.of(args[2]), String.join("\n", lines));
        System.out.println("Cleanup readback verified: " + args[2]);
    }
}
