package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.models.request.EquipmentAssignmentRequest;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;

/** All locations, services, people, actors and assets belong to this invocation. */
public class EquipmentResponsibilityFixture {
    public final EquipmentServiceRequestFixture data;
    private final ApiExecutor api;
    private final EmployeeFixture people;
    private final Set<Long> ids = new LinkedHashSet<>();
    private final Map<Long,Long> employeeLocations = new LinkedHashMap<>();
    public Long localPerson, remotePerson;
    public String localName, remoteName;

    public EquipmentResponsibilityFixture(TestContext context, ApiExecutor api) {
        this.api=api; data=new EquipmentServiceRequestFixture(context,api); people=new EmployeeFixture(context,api);
    }
    public void prepare() {
        data.prepare();
        localName=data.equipment.data.marker+"-local-person"; remoteName=data.equipment.data.marker+"-remote-person";
        localPerson=people.createEmployee(UserRole.ADMIN,data.equipment.data.targetId,localName).getId(); employeeLocations.put(localPerson,data.equipment.data.targetId);
        remotePerson=people.createEmployee(UserRole.ADMIN,data.equipment.data.controlId,remoteName).getId(); employeeLocations.put(remotePerson,data.equipment.data.controlId);
    }
    public long create(String suffix, boolean marked) {
        long id=data.createEquipment(suffix,1,false).getFirst(); ids.add(id);
        if(marked)ok(data.mark(EQUIPMENT_SERVICE_CLAIM,data.serviceA.getId(),List.of(id),UserRole.ADMIN));
        return id;
    }
    @Step("Client PUT responsible {selected}, employee={person}, actor={role}")
    public Response responsible(List<Long> selected,Long person,UserRole role) {
        Map<String,Object> body=new LinkedHashMap<>();body.put("assetIds",selected);body.put("employeeId",person);
        var r=api.execute(SERVICE_ASSETS_RESPONSIBLE,role,body,data.serviceA.getId()); evidence("Responsible HTTP",r);return r;
    }
    public Response assign(long id,UserRole role) {
        var r=api.execute(EQUIPMENT_POST_ASSIGNMENT,role,EquipmentAssignmentRequest.builder().assigneeId(localPerson).note(data.equipment.data.marker).build(),id);
        evidence("Temporary use HTTP",r);return r;
    }
    public Response returnItem(long id,UserRole role) {
        var r=api.execute(EQUIPMENT_PUT_ASSIGNMENT_RETURN,role,Map.of("note",data.equipment.data.marker),id);
        evidence("Return HTTP",r);return r;
    }
    public UserRole serviceActor(PlaywrightSessionProvider browser) {
        var role=data.actor(browser,data.serviceA.getId(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        data.grantLastActor(data.serviceA.getId(),"equipment.responsible.manage");return role;
    }
    public UserRole ownerActor(PlaywrightSessionProvider browser) {
        var role=data.actor(browser,data.equipment.data.targetId,true,UserRole.DYNAMIC_LOCATION_OWNER);
        data.grantLastActor(data.equipment.data.targetId,"equipment.assign","equipment.update","employee.read","employee.manage");return role;
    }
    public Map<String,Object> read(long id){return data.equipment.read(id);}
    public Response createPerson(String suffix,Long location,UserRole role){
        var r=people.createEmployeeRaw(role,location,data.equipment.data.marker+"-"+suffix);
        if(r.statusCode()>=200&&r.statusCode()<300)employeeLocations.put(r.jsonPath().getLong("id"),location);
        evidence("Person creation HTTP",r);return r;
    }
    public List<com.erp.models.response.EmployeeResponse> people(Long location){return people.getEmployees(UserRole.ADMIN,location);}
    public void assertPerson(long id,String field,Long expected) {
        var value=read(id).get(field);
        if(expected==null)assertThat(value).as("%s on %s",field,id).isNull();
        else {assertThat(value).as("%s on %s",field,id).isInstanceOf(Map.class);assertThat(((Number)((Map<?,?>)value).get("id")).longValue()).isEqualTo(expected);}
    }
    public static void evidence(String name,Response r){Allure.addAttachment(name,"application/json",r.asString(),".json");}
    @Step("Cleanup: return temporary use, remove own people, then verified fixture cleanup")
    public void cleanup() {
        List<Throwable> errors=new ArrayList<>();
        for(long id:ids)try{if("ASSIGNED".equals(read(id).get("status")))ok(returnItem(id,UserRole.ADMIN));}catch(Throwable e){errors.add(e);}
        // Keep people until asset cleanup has completed; history may retain a reference.
        try{data.cleanup();}catch(Throwable e){errors.add(e);}
        for(var entry:employeeLocations.entrySet())try{
            long person=entry.getKey();
            var r=people.deleteRaw(UserRole.ADMIN,person);assertThat(r.statusCode()).as(r.asString()).isIn(200,204);
            var list=people.getEmployees(UserRole.ADMIN,entry.getValue());
            assertThat(list).noneMatch(p->p.getId().equals(person)&&Boolean.TRUE.equals(p.getActive()));
        }catch(Throwable e){errors.add(e);}
        if(!errors.isEmpty()){var e=new AssertionError("Responsibility fixture cleanup failed");errors.forEach(e::addSuppressed);throw e;}
    }
}
