import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.RelocationResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Exact first-attempt ownership manifest; no discovery or cleanup of other runs. */
public class ResourceViewerDisassemblyCleanupRecovery {
    record Owned(String marker, List<Long> locations, List<Long> resources, List<Long> relocations) {}
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var manifest = List.of(
                new Owned("rvw-dis-955af673", List.of(19985L,19986L,19987L,19988L),
                        List.of(18927L,18928L,18929L,18930L,18931L), List.of(34290L,34291L,34292L)),
                new Owned("rvw-dis-69081136", List.of(19989L,19990L,19991L,19992L),
                        List.of(18932L,18933L,18934L,18935L,18936L), List.of(34293L,34294L,34295L)),
                new Owned("rvw-dis-621a7dc7", List.of(19993L,19994L,19995L,19996L),
                        List.of(18937L,18938L,18939L,18940L,18941L), List.of(34296L,34297L,34298L)),
                new Owned("rvw-dis-a0f09928", List.of(19997L,19998L,19999L,20000L),
                        List.of(18942L,18943L,18944L,18945L,18946L), List.of()));
        var evidence = new StringBuilder("# First attempt cleanup recovery\n\n");
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var resources = new ResourceFixture(context, api);
            var relocations = new RelocationFixture(context, api);
            for (var own : manifest) {
                for (Long id : own.locations()) {
                    var saved = storages.getById(UserRole.ADMIN, id);
                    assertThat(saved.getName()).startsWith(own.marker());
                }
                for (Long id : own.resources()) {
                    var saved = resources.getById(UserRole.ADMIN, id);
                    assertThat(saved.getName()).startsWith(own.marker());
                }
                long sender = own.locations().get(1), recipient = own.locations().get(2);
                var ownedIds = new HashSet<>(own.relocations());
                var pendingResponse = api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                        Map.of("senderIds", List.of(sender), "states", List.of("CREATED"), "size",100));
                assertThat(pendingResponse.statusCode()).isEqualTo(200);
                for (var pending : pendingResponse.jsonPath().getList("content", RelocationResponse.class)) {
                    assertThat(pending.getDescription()).startsWith(own.marker());
                    ownedIds.add(pending.getId());
                }
                for (Long id : ownedIds) {
                    var pending = relocations.findInTransitById(UserRole.ADMIN, sender, id);
                    if (pending != null) {
                        assertThat(pending.getDescription()).startsWith(own.marker());
                        assertThat(pending.getSender().getId()).isEqualTo(sender);
                        assertThat(pending.getRecipient().getId()).isEqualTo(recipient);
                        assertThat(pending.getState()).isEqualTo(RelocationState.CREATED);
                        assertThat(relocations.resolve(UserRole.ADMIN, id, recipient, RelocationState.FINISHED).getState())
                                .isEqualTo(RelocationState.FINISHED);
                    }
                    var response = api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                            Map.of("senderIds", List.of(sender), "states", List.of("FINISHED"), "size", 100));
                    assertThat(response.statusCode()).isEqualTo(200);
                    assertThat(response.jsonPath().getList("content", RelocationResponse.class))
                            .filteredOn(r -> id.equals(r.getId())).singleElement().satisfies(r -> {
                                assertThat(r.getDescription()).startsWith(own.marker());
                                assertThat(r.getState()).isEqualTo(RelocationState.FINISHED);
                            });
                    evidence.append("- Relocation ").append(id).append(": FINISHED confirmed by repeated GET.\n");
                }
                var maps = new TechnologicalMapFixture(context,api);
                for (var map : maps.getActiveTechMapsByName(sender,UserRole.ADMIN,own.marker())) {
                    assertThat(map.getName()).startsWith(own.marker());
                    assertThat(maps.deactivateTechMap(UserRole.ADMIN,map.getId(),sender).statusCode()).isEqualTo(200);
                }
                for (Long id : own.locations().reversed()) {
                    new InventoryFixture(context,api).clearStock(id);
                    if (Boolean.TRUE.equals(storages.getById(UserRole.ADMIN,id).getActive()))
                        assertThat(storages.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
                    assertThat(storages.getById(UserRole.ADMIN,id).getActive()).isFalse();
                }
                for (Long id : own.resources()) {
                    if (Boolean.TRUE.equals(resources.getById(UserRole.ADMIN,id).getActive())) {
                        var response = resources.deactivate(UserRole.ADMIN,id);
                        assertThat(response.statusCode()).as("Resource %s: %s",id,response.asString()).isEqualTo(200);
                    }
                    assertThat(resources.getById(UserRole.ADMIN,id).getActive()).isFalse();
                }
                evidence.append("- ").append(own.marker()).append(": exact locations ").append(own.locations())
                        .append(" and resources ").append(own.resources()).append(" confirmed inactive by GET.\n");
            }
        }
        evidence.append("\nProduction history retained on archived isolated locations. No unrelated IDs modified.\n");
        Files.writeString(Path.of(args[0]), evidence.toString());
    }
}
