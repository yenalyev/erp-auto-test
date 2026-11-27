import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only verification, restricted to this invocation's exact own manifests. */
public class VerifyGpSelectiveCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var json = new ObjectMapper();
        var proofs = new ArrayList<Map<String,Object>>();
        try (var provider = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(provider);
            var api = new ApiExecutor(new SessionClient(), auth);
            for (String directory : Arrays.copyOfRange(args, 1, args.length)) {
                try (var files = Files.list(Path.of(directory))) {
                    for (var file : files.filter(p -> p.getFileName().toString().matches("gp-selective-[a-f0-9-]+-owned\\.json")).sorted().toList()) {
                        var manifest = json.readTree(file.toFile());
                        String marker = manifest.path("marker").asText();
                        assertThat(marker).matches("gp-selective-[a-f0-9-]{36}");
                        assertThat(manifest.path("environment").asText()).isEqualTo("dev");
                        long gp = manifest.path("globalPlanId").asLong();
                        assertThat(gp).isPositive();
                        assertThat(api.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID, UserRole.ADMIN, null, gp).statusCode()).isEqualTo(404);
                        var locationIds = new HashSet<Long>();
                        for (var location : manifest.path("locations")) {
                            long id = location.path("id").asLong();
                            assertThat(location.path("name").asText()).startsWith(marker);
                            locationIds.add(id);
                            var response = api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.ADMIN, null, id);
                            assertThat(response.statusCode()).isEqualTo(200);
                            var actual = response.as(StorageResponse.class);
                            assertThat(actual.getName()).isEqualTo(location.path("name").asText());
                            assertThat(actual.getActive()).isFalse();
                            var plans = api.execute(ApiEndpointDefinition.PLAN_GET_ALL, UserRole.ADMIN, String.valueOf(id));
                            assertThat(plans.statusCode()).isEqualTo(200);
                            assertThat(DatabaseIntegrityValidator.extractList(plans, PlanResponse.class)).isEmpty();
                        }
                        for (var resource : manifest.path("resources")) {
                            long id = resource.path("id").asLong();
                            assertThat(resource.path("name").asText()).startsWith(marker);
                            var response = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id);
                            assertThat(response.statusCode()).isEqualTo(200);
                            var actual = response.as(ResourceResponse.class);
                            assertThat(actual.getName()).isEqualTo(resource.path("name").asText());
                            assertThat(actual.getActive()).isFalse();
                        }
                        var mapLocations = new HashSet<Long>();
                        manifest.path("maps").elements().forEachRemaining(n -> mapLocations.add(n.asLong()));
                        assertThat(locationIds).containsAll(mapLocations);
                        for (long id : mapLocations) {
                            var response = api.execute(ApiEndpointDefinition.TECH_MAP_GET_ACTIVE_BY_STORAGE_AND_NAME,
                                    UserRole.ADMIN, null, String.valueOf(id), marker);
                            assertThat(response.statusCode()).isEqualTo(200);
                            assertThat(DatabaseIntegrityValidator.extractList(response, TechnologicalMapResponse.class)).isEmpty();
                        }
                        proofs.add(Map.of("manifest", file.toString(), "marker", marker, "globalPlanId", gp,
                                "globalPlanGet", 404, "emptyLocationPlanLists", locationIds.size(),
                                "archivedLocations", locationIds.size(), "archivedResources", manifest.path("resources").size(),
                                "emptyActiveMapLocations", mapLocations.size(), "verified", true));
                    }
                }
            }
        }
        assertThat(proofs).isNotEmpty();
        json.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[0]).toFile(), Map.of("environment", "dev", "readOnly", true, "proofs", proofs));
        System.out.println("Verified exact own manifests: " + proofs.size());
    }
}
