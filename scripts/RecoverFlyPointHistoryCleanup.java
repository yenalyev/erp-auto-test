import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Retry only exact IDs/names recovered from this run's successful POST response evidence. */
public class RecoverFlyPointHistoryCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var manifest = new ObjectMapper().readTree(Files.readString(Path.of(args[0])));
        var rows = new ArrayList<String>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(),auth);
            var inventory = new com.erp.fixtures.InventoryFixture(new com.erp.test_context.GlobalTestContext(),api);
            var ownedResources = new HashSet<Long>();
            manifest.get("resources").forEach(n -> ownedResources.add(n.path("id").asLong()));
            var locations = new ArrayList<com.fasterxml.jackson.databind.JsonNode>();
            manifest.get("storages").forEach(locations::add);
            locations.sort(Comparator.comparingLong((com.fasterxml.jackson.databind.JsonNode n) -> n.path("id").asLong()).reversed());
            for (var node : locations) {
                long id=node.path("id").asLong(); String name=node.path("name").asText();
                assertThat(name.startsWith("fp-") || name.startsWith("bat-war-komirnik-")).isTrue();
                assertThat(name).matches(".*-loc_[0-9]+_T[0-9]+");
                var response=api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID,UserRole.ADMIN,null,id);
                assertThat(response.statusCode()).isEqualTo(200);
                assertThat(response.jsonPath().getString("name")).isEqualTo(name);
                boolean active=response.jsonPath().getBoolean("active");
                if(active) {
                    for (var item : inventory.listItems(id,UserRole.ADMIN)) {
                        assertThat(ownedResources).as("Only this run's resources in owned storage %s",id)
                                .contains(item.getResource().getId());
                    }
                    inventory.clearStock(id);
                    var archived=com.erp.utils.helpers.PollUtils.waitUntil(
                            () -> api.execute(ApiEndpointDefinition.STORAGE_DELETE_DEACTIVATE,UserRole.ADMIN,null,id),
                            result -> result.statusCode()!=400
                                    || !result.asString().contains("існують активні дочірні локації"),
                            30_000,"Hierarchy refresh before archiving owned "+id);
                    assertThat(archived.statusCode()).as("Archive owned %s: %s",id,archived.asString()).isIn(200,204);
                }
                assertThat(api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID,UserRole.ADMIN,null,id)
                        .jsonPath().getBoolean("active")).isFalse();
                rows.add("- Storage "+id+" (`"+name+"`): active=false verified; recovery mutation="+active+".");
                save(args[1],rows);
            }
            if (manifest.has("users")) {
                var users=new com.erp.fixtures.UserFixture(new com.erp.test_context.GlobalTestContext(),api);
                for(var node:manifest.get("users")) {
                    String id=node.path("id").asText(), username=node.path("username").asText();
                    assertThat(username).startsWith("autotest-");
                    var current=users.getUser(UserRole.ADMIN,id);
                    assertThat(current.getUsername()).isEqualTo(username);
                    boolean enabled=current.isEnabled();
                    if(enabled) users.deactivateUser(UserRole.ADMIN,id);
                    assertThat(users.getUser(UserRole.ADMIN,id).isEnabled()).isFalse();
                    rows.add("- User "+id+" (`"+username+"`): enabled=false verified; recovery mutation="+enabled+".");
                    save(args[1],rows);
                }
            }
            for (var node : manifest.get("resources")) {
                long id=node.path("id").asLong(); String name=node.path("name").asText();
                assertThat(name).startsWith("fp-");
                var response=api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID,UserRole.ADMIN,null,id);
                assertThat(response.statusCode()).isEqualTo(200);
                assertThat(response.jsonPath().getString("name")).isEqualTo(name);
                boolean active=response.jsonPath().getBoolean("active");
                if(active) assertThat(api.execute(ApiEndpointDefinition.RESOURCE_DEACTIVATE,UserRole.ADMIN,null,id)
                        .statusCode()).isIn(200,204);
                assertThat(api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID,UserRole.ADMIN,null,id)
                        .jsonPath().getBoolean("active")).isFalse();
                rows.add("- Resource "+id+" (`"+name+"`): active=false verified; recovery mutation="+active+".");
                save(args[1],rows);
            }
        }
        System.out.println("Cleanup readbacks: "+rows.size());
    }
    private static void save(String path,List<String> rows) throws Exception {
        Files.writeString(Path.of(path),"# Cleanup recovery after dev HTTP 503\n\nERP dev. Exact successful POST IDs/names from this execution only.\n\n"+String.join("\n",rows)+"\n");
    }
}
