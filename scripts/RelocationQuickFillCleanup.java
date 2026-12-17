import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery only for the five exact locations and two resources captured from this run. */
public class RelocationQuickFillCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper=new ObjectMapper().findAndRegisterModules();
        String md=Files.readString(Path.of(args[0])).replace("\r\n","\n");
        var manifest=mapper.readTree(md.substring(md.indexOf("```json\n")+8,md.lastIndexOf("```")));
        String marker=manifest.path("marker").asText();
        assertThat(marker).startsWith("receipt-").hasSize(16);
        List<Long> locations=new ArrayList<>(), resources=new ArrayList<>();
        manifest.path("locations").forEach(v->locations.add(v.asLong()));
        manifest.path("resources").forEach(v->resources.add(v.asLong()));
        assertThat(locations).hasSize(5).doesNotHaveDuplicates(); assertThat(resources).hasSize(2).doesNotHaveDuplicates();
        List<Long> settled=new ArrayList<>();
        try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(browser);
            var api=new ApiExecutor(new SessionClient(),auth);var context=new GlobalTestContext();
            var storages=new StorageFixture(context,api);var catalog=new ResourceFixture(context,api);
            var inventory=new InventoryFixture(context,api);var relocations=new RelocationFixture(context,api);
            // Validate all IDs before the first mutation.
            for(long id:locations) assertThat(storages.getById(UserRole.ADMIN,id).getName()).startsWith(marker+"-");
            for(long id:resources) assertThat(catalog.getById(UserRole.ADMIN,id).getName()).startsWith(marker+"-");
            for(long id:locations) if(!Boolean.TRUE.equals(storages.getById(UserRole.ADMIN,id).getActive()))
                assertThat(storages.unarchive(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
            var response=api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,UserRole.ADMIN,
                    Map.of("senderIds",List.of(locations.get(1)),"size",100));
            assertThat(response.statusCode()).isEqualTo(200);
            for(var send:response.jsonPath().getList("content",RelocationResponse.class)) {
                if(send.getState()!=RelocationState.CREATED)continue;
                assertThat(send.getSender().getId()).isEqualTo(locations.get(1));
                assertThat(send.getRecipient().getId()).isEqualTo(locations.get(2));
                assertThat(send.getItems()).allSatisfy(i->assertThat(resources).contains(i.getResource().getId()));
                relocations.resolve(UserRole.ADMIN,send.getId(),send.getRecipient().getId(),RelocationState.FINISHED);
                assertThat(relocations.findInTransitById(UserRole.ADMIN,send.getSender().getId(),send.getId())).isNull();
                settled.add(send.getId());
            }
            for(long id:locations) for(long resource:resources) {
                inventory.removeResourceFromStorage(id,resource,UserRole.ADMIN);
                assertThat(inventory.getResourceStock(id,resource,UserRole.ADMIN)).isZero();
            }
            for(long id:resources) {
                if(Boolean.TRUE.equals(catalog.getById(UserRole.ADMIN,id).getActive()))
                    assertThat(catalog.deactivate(UserRole.ADMIN,id).statusCode()).isBetween(200,299);
                assertThat(catalog.getById(UserRole.ADMIN,id).getActive()).isFalse();
            }
            for(long id:locations.reversed()) {
                assertThat(storages.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
                assertThat(storages.getById(UserRole.ADMIN,id).getActive()).isFalse();
            }
        }
        Files.writeString(Path.of(args[1]),"# Cleanup recovery verified\n\nExact owned marker: "+marker
                +". All five locations archived (GET), two resources inactive (GET), own stock zero (GET), pending sends settled: "+settled
                +". Historical receipts and settled transfers retained.\n\n```json\n"
                +mapper.writerWithDefaultPrettyPrinter().writeValueAsString(manifest)+"\n```\n");
    }
}
