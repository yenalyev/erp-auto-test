import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only diagnostic for the exact extended-r1 nested-disassembly manifest. */
public class ResourceViewerDisassemblyReadProbe {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var evidence = new StringBuilder("# Persisted source recipe and nested ancestry — read-only\n\n");
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(),auth);
            var recipe = api.execute(ApiEndpointDefinition.PRODUCTION_GET_BATCH_RECIPE,UserRole.ADMIN,null,
                    20010L,18962L,"rvw-dis-187a45a4-nested-source");
            assertThat(recipe.statusCode()).isEqualTo(200);
            evidence.append("## Persisted source batch recipe\n\n```json\n").append(recipe.asPrettyString()).append("\n```\n");
            var map = api.execute(ApiEndpointDefinition.TECH_MAP_GET_BY_ID,UserRole.ADMIN,null,6229L,20010L);
            assertThat(map.statusCode()).isEqualTo(200);
            evidence.append("\n## Source tech map\n\n```json\n").append(map.asPrettyString()).append("\n```\n");
            var production = api.executeWithQueryParams(ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,UserRole.ADMIN,
                    Map.of("storageIds",List.of(20010L),"size",100));
            assertThat(production.statusCode()).isEqualTo(200);
            evidence.append("\n## Persisted own production facts\n\n```json\n").append(production.asPrettyString()).append("\n```\n");
            for (Long target : List.of(18957L,18962L)) {
                var response = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,UserRole.ADMIN,
                        Map.of("resourceIds",List.of(target),"relocationIds",List.of(34309L),"size",100));
                assertThat(response.statusCode()).isEqualTo(200);
                evidence.append("\n## Viewer target ").append(target).append("\n\n```json\n").append(response.asPrettyString()).append("\n```\n");
            }
        }
        Files.writeString(Path.of(args[0]),evidence.toString());
    }
}
