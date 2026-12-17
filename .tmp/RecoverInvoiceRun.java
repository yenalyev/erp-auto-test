import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.util.*;

public class RecoverInvoiceRun {
    public static void main(String[] args) throws Exception {
        System.setProperty("env", "dev");
        var mapper = new ObjectMapper();
        var manifest = mapper.readTree(Path.of(args[0]).toFile());
        if (!manifest.path("run").asText().equals("rvw-invoice-dev-r1")) throw new IllegalArgumentException("Wrong run");
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var storages = new StorageFixture(context, api);
            var resources = new ResourceFixture(context, api);
            var relocations = new RelocationFixture(context, api);
            List<Map<String,Object>> verified = new ArrayList<>();
            for (var item : manifest.path("locations")) {
                long id = item.path("id").asLong();
                var actual = storages.getById(UserRole.ADMIN,id);
                if (!actual.getName().equals(item.path("name").asText()) || !actual.getName().startsWith("rvw-invoice-")) throw new IllegalStateException("Ownership mismatch");
                if (!Boolean.TRUE.equals(actual.getActive())) {
                    var response = storages.unarchive(UserRole.ADMIN,id);
                    if (response.statusCode()!=200) throw new IllegalStateException("Unarchive own location HTTP "+response.statusCode());
                }
            }
            for (var item : manifest.path("relocations")) {
                var actual = relocations.findInTransitByDescription(UserRole.ADMIN,item.path("senderId").asLong(),item.path("description").asText());
                if (actual == null || actual.getId()!=item.path("id").asLong()) throw new IllegalStateException("Relocation ownership mismatch");
                var result = relocations.resolve(UserRole.ADMIN,actual.getId(),item.path("recipientId").asLong(),RelocationState.FINISHED);
                if (result.getState()!=RelocationState.FINISHED) throw new IllegalStateException("Own relocation unfinished");
                verified.add(Map.of("relocationId",actual.getId(),"state","FINISHED"));
            }
            var locations = new ArrayList<JsonNode>(); manifest.path("locations").forEach(locations::add);
            Collections.reverse(locations);
            for (var item : locations) {
                long id=item.path("id").asLong();
                new InventoryFixture(context,api).clearStock(id);
                var response=api.execute(ApiEndpointDefinition.STORAGE_DELETE_DEACTIVATE,UserRole.ADMIN,null,String.valueOf(id));
                if(response.statusCode()!=200 || !Boolean.FALSE.equals(storages.getById(UserRole.ADMIN,id).getActive())) throw new IllegalStateException("Own location not archived "+id);
                verified.add(Map.of("locationId",id,"active",false));
            }
            for (var item : manifest.path("resources")) {
                long id=item.path("id").asLong();
                var actual=resources.getById(UserRole.ADMIN,id);
                if(!actual.getName().equals(item.path("name").asText()) || !actual.getName().startsWith("RVW-INV-")) throw new IllegalStateException("Resource ownership mismatch");
                if(Boolean.TRUE.equals(actual.getActive()) && resources.deactivate(UserRole.ADMIN,id).statusCode()!=200) throw new IllegalStateException("Resource not archived "+id);
                if(!Boolean.FALSE.equals(resources.getById(UserRole.ADMIN,id).getActive())) throw new IllegalStateException("Resource GET active "+id);
                verified.add(Map.of("resourceId",id,"active",false));
            }
            mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),Map.of("run","rvw-invoice-dev-r1","verified",verified,"complete",true));
        }
    }
}
