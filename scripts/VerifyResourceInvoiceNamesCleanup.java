import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Verify only exact owned IDs/names collected from the adjacent run's Allure responses. */
public class VerifyResourceInvoiceNamesCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Files.readString(Path.of(args[0])));
        List<String> rows = new ArrayList<>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            for (var entry : manifest.path("records")) {
                long id = entry.path("id").asLong();
                String name = entry.path("name").asText();
                boolean location = entry.path("type").asText().equals("location");
                boolean runtimeParent = entry.path("runtimeParent").asBoolean();
                assertThat(name).matches(runtimeParent ? "autotest-owner_1-loc_\\d+_T\\d+" : "res-mod-sort-[a-f0-9]{8}.*");
                var endpoint = location ? ApiEndpointDefinition.STORAGE_GET_BY_ID : ApiEndpointDefinition.RESOURCE_GET_BY_ID;
                var response = api.execute(endpoint, UserRole.ADMIN, null, id);
                assertThat(response.statusCode()).isEqualTo(200);
                assertThat(response.jsonPath().getString("name")).isEqualTo(name);
                boolean archivedByAudit = false;
                if (runtimeParent && Boolean.TRUE.equals(response.jsonPath().getBoolean("active"))) {
                    assertThat(location).isTrue();
                    assertThat(args).contains("archive-owned-runtime-parent");
                    // The adjacent suite created this exact parent, as shown by its saved POST response.
                    assertThat(api.execute(ApiEndpointDefinition.STORAGE_DELETE_DEACTIVATE, UserRole.ADMIN, null, id)
                            .statusCode()).isBetween(200, 299);
                    archivedByAudit = true;
                    response = api.execute(endpoint, UserRole.ADMIN, null, id);
                    assertThat(response.statusCode()).isEqualTo(200);
                    assertThat(response.jsonPath().getString("name")).isEqualTo(name);
                }
                assertThat(response.jsonPath().getBoolean("active")).as("Archived %s %s", name, id).isFalse();
                rows.add("- " + entry.path("type").asText() + " " + id + " (`" + name + "`): active=false; recovered=" + archivedByAudit);
            }
            for (var entry : manifest.path("regions")) {
                assertThat(api.execute(ApiEndpointDefinition.STORAGE_REGION_GET_BY_ID, UserRole.ADMIN, null, entry.asLong())
                        .statusCode()).isEqualTo(404);
                rows.add("- region " + entry.asLong() + ": GET=404");
            }
        }
        Files.writeString(Path.of(args[1]), "# Adjacent regression cleanup\n\nERP dev. Exact IDs/names from this run's responses.\n\n"
                + String.join("\n", rows) + "\n\nAll readbacks passed.\n");
        System.out.println("Verified adjacent artifacts: " + rows.size());
    }
}
