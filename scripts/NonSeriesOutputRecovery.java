import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery of the exact three UUID scopes interrupted by dev503, with identity checks before every mutation. */
public class NonSeriesOutputRecovery {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        var mapper=new ObjectMapper().findAndRegisterModules();
        var markers=Set.of("nsp-output-85b16d2e-a870-4308-b083-482ca8852dd1", "nsp-output-34328f87-1ee2-41e0-8966-dc1f4a904a48", "nsp-output-13b37f3e-5a49-4495-b649-53d870ce69d5");
        Map<Long,String> locations=new LinkedHashMap<>(), resources=new LinkedHashMap<>(), categories=new LinkedHashMap<>();
        Map<Long,JsonNode> productions=new LinkedHashMap<>();
        for(var item:mapper.readTree(Files.readString(Path.of(args[0])))) {
            String name=item.path("name").asText("");
            if(item.has("features")&&markers.stream().anyMatch(name::startsWith)) locations.put(item.path("id").asLong(),name);
            if(item.has("unit")&&!item.has("productKind")&&markers.stream().anyMatch(name::startsWith)) resources.put(item.path("id").asLong(),name);
            if(item.has("parameters")&&markers.contains(name)&&!item.has("storage")) categories.put(item.path("id").asLong(),name);
            if(item.has("productKind")&&markers.stream().anyMatch(item.path("product").asText()::startsWith)) productions.put(item.path("id").asLong(),item);
        }
        assertThat(locations).hasSize(6); assertThat(resources).hasSize(3); assertThat(productions).hasSize(3); assertThat(categories).hasSize(3);
        var proof=new ArrayList<Map<String,Object>>();
        try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth=new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
            var api=new ApiExecutor(new SessionClient(),auth); var context=new GlobalTestContext();
            var storage=new StorageFixture(context,api); var resource=new ResourceFixture(context,api); var inventory=new InventoryFixture(context,api);
            for(var e:locations.entrySet()) assertThat(storage.getById(UserRole.ADMIN,e.getKey()).getName()).isEqualTo(e.getValue());
            for(var e:resources.entrySet()) assertThat(resource.getById(UserRole.ADMIN,e.getKey()).getName()).isEqualTo(e.getValue());
            for(var e:productions.entrySet()) {
                long location=e.getValue().path("storage").path("id").asLong(); assertThat(locations).containsKey(location);
                var before=api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID,UserRole.ADMIN,null,e.getKey(),location);
                if(before.statusCode()==200) {
                    assertThat(before.jsonPath().getString("product")).isEqualTo(e.getValue().path("product").asText());
                    assertThat(api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE,UserRole.ADMIN,null,e.getKey(),location).statusCode()).isEqualTo(200);
                } else assertThat(before.statusCode()).isIn(400,404);
                assertThat(api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID,UserRole.ADMIN,null,e.getKey(),location).statusCode()).isIn(400,404);
            }
            for(long location:locations.keySet()) {
                if(Boolean.TRUE.equals(storage.getById(UserRole.ADMIN,location).getActive())) {
                    inventory.ensureClosed(location);
                    assertThat(inventory.listItems(location,UserRole.ADMIN)).allSatisfy(row -> assertThat(resources).containsKey(row.getResource().getId()));
                    for(long id:resources.keySet()) inventory.removeResourceFromStorage(location,id,UserRole.ADMIN);
                }
                for(long id:resources.keySet()) assertThat(inventory.getResourceStock(location,id,UserRole.ADMIN)).isZero();
                var equipment=api.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_PAGE,UserRole.ADMIN,Map.of("storageIds",List.of(location),"nonSeries",true,"size",100));
                assertThat(equipment.statusCode()).isEqualTo(200); assertThat(equipment.jsonPath().getList("content")).isEmpty();
            }
            for(var marker:markers) {
                var response=api.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,UserRole.ADMIN,Map.of("name",marker,"size",100));
                assertThat(response.statusCode()).isEqualTo(200);
                for(var model:response.as(EquipmentModelPageResponse.class).getContent()) if(marker.equals(model.getName())&&!"ARCHIVED".equals(model.getStatus()))
                    assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_MODEL_ARCHIVE,UserRole.ADMIN,null,model.getId()).statusCode()).isEqualTo(200);
            }
            for(var e:categories.entrySet()) {
                var before=api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID,UserRole.ADMIN,null,e.getKey());
                if(before.statusCode()==200) {
                    assertThat(before.jsonPath().getString("name")).isEqualTo(e.getValue());
                    assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_DELETE,UserRole.ADMIN,null,e.getKey()).statusCode()).isEqualTo(204);
                } else assertThat(before.statusCode()).isIn(400,404);
                assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID,UserRole.ADMIN,null,e.getKey()).statusCode()).isIn(400,404);
            }
            for(long id:resources.keySet()) {
                if(Boolean.TRUE.equals(resource.getById(UserRole.ADMIN,id).getActive())) assertThat(resource.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
                assertThat(resource.getById(UserRole.ADMIN,id).getActive()).isFalse();
            }
            for(long id:locations.keySet()) {
                if(Boolean.TRUE.equals(storage.getById(UserRole.ADMIN,id).getActive())) assertThat(storage.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
                assertThat(storage.getById(UserRole.ADMIN,id).getActive()).isFalse();
                proof.add(Map.of("location",id,"active",false,"stock",0,"equipment",0));
            }
        }
        Files.writeString(Path.of(args[1]),"# Cleanup після dev503\n\nПеревірено точні імена/ID з успішних відповідей цього прогону. Виробництва й обладнання видалені, категорії прибрані, ресурси й локації архівовані з повторним GET.\n\n```json\n"+mapper.writerWithDefaultPrettyPrinter().writeValueAsString(proof)+"\n```\n");
    }
}
