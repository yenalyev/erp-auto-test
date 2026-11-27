import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recover only category IDs proven by this exact failed setup run's results. */
public class NonSeriesOutputCategoryRecovery {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper = new ObjectMapper();
        var owned = new LinkedHashMap<Long,String>();
        try (var files = Files.list(Path.of(args[0]))) {
            for (var file : files.filter(p -> p.toString().endsWith("-result.json")).toList()) {
                var result = mapper.readTree(Files.readString(file));
                if (!result.path("fullName").asText().contains("NonSeriesOutput")) continue;
                var message = result.path("statusDetails").path("message").asText();
                var matcher = java.util.regex.Pattern.compile("\\{\\\"id\\\":(\\d+),\\\"name\\\":\\\"(nsp-output-[a-f0-9-]{36})\\\",\\\"parameters\\\":\\[\\]\\}").matcher(message);
                if (matcher.find()) owned.put(Long.valueOf(matcher.group(1)), matcher.group(2));
            }
        }
        assertThat(owned).isNotEmpty();
        var proof = new ArrayList<Map<String,Object>>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            for (var entry : owned.entrySet()) {
                var before = api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID, UserRole.ADMIN, null, entry.getKey());
                if (before.statusCode() == 200) {
                    assertThat(before.jsonPath().getString("name")).isEqualTo(entry.getValue());
                    assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_DELETE, UserRole.ADMIN, null, entry.getKey()).statusCode()).isEqualTo(204);
                } else assertThat(before.statusCode()).isIn(400,404);
                var after = api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID, UserRole.ADMIN, null, entry.getKey());
                assertThat(after.statusCode()).isIn(400,404);
                proof.add(Map.of("id",entry.getKey(),"name",entry.getValue(),"getAfter",after.statusCode()));
            }
        }
        Files.writeString(Path.of(args[1]), "# Cleanup категорій початкового прогону\n\nЛише ID й точні UUID-маркери, підтверджені помилками setup цього прогону. Повторний GET підтвердив видалення.\n\n```json\n" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(proof) + "\n```\n");
    }
}
