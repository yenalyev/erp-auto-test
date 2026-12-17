package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;

/** CPMA-6637. Reuses tracked receipts, categories, users and dynamic parent/control/service locations. */
public class ServiceCategoryFixture extends BaseFixture {
    public final EquipmentServiceRequestFixture data;
    public ServiceCategoryFixture(TestContext context, ApiExecutor api) { super(context,api);data=new EquipmentServiceRequestFixture(context,api); }
    public void prepare(){data.prepare();data.trackOwnServiceCategories(service());data.trackOwnServiceCategories(data.serviceB.getId());}
    public long service(){return data.serviceA.getId();}
    public String name(String suffix){return data.equipment.data.marker+"-"+suffix;}
    @Step("CPMA-6637 POST category name={name} on service={service}")
    public Response create(long service,String name,UserRole role){
        var r=apiExecutor.execute(SERVICE_CATEGORY_CREATE,role,Map.of("name",name),service);evidence("Category create",r);return r;
    }
    public long category(String suffix){var r=create(service(),name(suffix),UserRole.ADMIN);assertThat(r.statusCode()).as(r.asString()).isEqualTo(201);return r.jsonPath().getLong("id");}
    public Response rename(long service,long id,String name,UserRole role){var r=apiExecutor.execute(SERVICE_CATEGORY_UPDATE,role,Map.of("name",name),service,id);evidence("Category rename",r);return r;}
    public List<Map<String,Object>> categories(long service){return rows(data.serviceCategories(service));}
    @SuppressWarnings("unchecked") private List<Map<String,Object>> rows(Map<String,Object> result){return (List<Map<String,Object>>)result.get("categories");}
    public Map<String,Object> category(long id){return categories(service()).stream().filter(c->((Number)c.get("id")).longValue()==id).findFirst().orElseThrow();}
    public long equipment(String suffix,boolean marked){
        long id=data.createEquipment(suffix,1,false).getFirst();if(marked)ok(data.editService(id,service(),UserRole.ADMIN));return id;
    }
    public long serviceEquipment(String suffix,boolean marked){
        long id=data.createOwnServiceEquipment(suffix,service());if(marked)ok(data.editService(id,service(),UserRole.ADMIN));return id;
    }
    @Step("CPMA-6637 assign category={category} on {ids}")
    public Response assign(Long category,List<Long> ids,UserRole role){
        Map<String,Object> body=new LinkedHashMap<>();body.put("equipmentIds",ids);body.put("categoryId",category);
        var r=apiExecutor.execute(SERVICE_CATEGORY_ASSIGN,role,body,service());evidence("Category assignment",r);return r;
    }
    @Step("GET verifies only serviceCategory changes, preserving global category, owner and write-off data")
    public void assertCategoryOnly(long id,Map<String,Object> before,Long category){
        var after=data.equipment.read(id);
        if(category==null)assertThat(after.get("serviceCategory")).isNull();
        else assertThat(((Number)((Map<?,?>)after.get("serviceCategory")).get("id")).longValue()).isEqualTo(category);
        var expected=new LinkedHashMap<>(before);var actual=new LinkedHashMap<>(after);
        for(var key:List.of("serviceCategory","version","updatedAt")){expected.remove(key);actual.remove(key);}
        assertThat(actual).as("All neighboring business fields stay unchanged").isEqualTo(expected);
        evidence("Persisted category and business fields",after);
    }
    public UserRole actor(PlaywrightSessionProvider browser,boolean editor,boolean owner){
        long scope=owner?data.equipment.data.targetId:service();
        var role=data.actor(browser,scope,false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        if(editor)data.grantLastActor(scope,"equipment.update");
        return role;
    }
    public void cleanup(){data.cleanup();}
    public static void evidence(String title,Response r){Allure.addAttachment(title,"application/json",r.asString(),".json");}
    public static void evidence(String title,Object value){try{Allure.addAttachment(title,"application/json",new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(value),".json");}catch(Exception e){throw new RuntimeException(e);}}
}
