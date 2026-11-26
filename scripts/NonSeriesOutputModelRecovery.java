import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Archive only empty models whose UUID markers are proven by this run's owned-location attachments. */
public class NonSeriesOutputModelRecovery {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper = new ObjectMapper();
        var directory = Path.of(args[0]).toAbsolutePath().normalize();
        var markers = new TreeSet<String>();
        try (var files = Files.list(directory)) {
            for (var file : files.filter(p -> p.toString().endsWith("-result.json")).toList()) {
                var result = mapper.readTree(Files.readString(file));
                if (result.path("fullName").asText().startsWith(
                        "com.erp.tests.functional.non_series_production.NonSeriesOutputApiTest."))
                    collectOwnedMarkers(result, directory, markers);
            }
        }
        assertThat(markers).isNotEmpty();
        var proof = new ArrayList<Map<String,Object>>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            for (var marker : markers) {
                var models = models(api, marker);
                assertThat(models).hasSizeLessThanOrEqualTo(1);
                for (var model : models) {
                    assertThat(model.getEquipmentCount()).isZero();
                    if (!"ARCHIVED".equals(model.getStatus()))
                        assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_MODEL_ARCHIVE,
                                UserRole.ADMIN, null, model.getId()).statusCode()).isEqualTo(204);
                    var after = models(api, marker);
                    assertThat(after).singleElement().satisfies(saved -> {
                        assertThat(saved.getId()).isEqualTo(model.getId());
                        assertThat(saved.getStatus()).isEqualTo("ARCHIVED");
                        assertThat(saved.getEquipmentCount()).isZero();
                    });
                    proof.add(Map.of("marker", marker, "id", model.getId(), "status", "ARCHIVED", "equipmentCount", 0));
                }
                if (models.isEmpty()) proof.add(Map.of("marker", marker, "models", 0));
            }
        }
        Files.writeString(Path.of(args[1]), "# Cleanup моделей початкового прогону\n\n"
                + "Маркери взято лише з Owned output location у результатах цього виконання. "
                + "Перед архівацією equipmentCount=0; після GET підтверджено той самий ID, ARCHIVED і count0.\n\n```json\n"
                + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(proof) + "\n```\n");
    }

    private static List<EquipmentModelResponse> models(ApiExecutor api, String marker) {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,
                UserRole.ADMIN, Map.of("modelName", marker, "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.as(EquipmentModelPageResponse.class).getContent().stream()
                .filter(m -> marker.equals(m.getName())).toList();
    }

    private static void collectOwnedMarkers(JsonNode node, Path directory, Set<String> markers) throws Exception {
        for (var attachment : node.path("attachments")) {
            if (!"Owned output location".equals(attachment.path("name").asText())) continue;
            var source = directory.resolve(attachment.path("source").asText()).normalize();
            assertThat(source.getParent()).isEqualTo(directory);
            var match = java.util.regex.Pattern.compile("nsp-output-[a-f0-9-]{36}").matcher(Files.readString(source));
            assertThat(match.find()).isTrue();
            markers.add(match.group());
        }
        for (var step : node.path("steps")) collectOwnedMarkers(step, directory, markers);
    }
}
