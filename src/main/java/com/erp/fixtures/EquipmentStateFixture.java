package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.test_context.TestContext;
import io.qameta.allure.*;
import io.restassured.response.Response;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;

/** CPMA-1290: all services, locations, receipts and kit parts belong to this invocation. */
public class EquipmentStateFixture {
    public final EquipmentServiceRequestFixture data;
    private final ApiExecutor api;
    private final List<Long> kits = new ArrayList<>();
    public EquipmentStateFixture(TestContext context, ApiExecutor api) {
        this.api=api; data=new EquipmentServiceRequestFixture(context,api);
    }
    public void prepare(){data.prepare();}
    public String marker(){return data.equipment.data.marker;}
    public long source(){return data.equipment.data.targetId;}
    public long target(){return data.equipment.data.controlId;}
    public long service(){return data.serviceA.getId();}
    public long create(String suffix){
        long id=data.createEquipment(suffix,1,false).getFirst();
        ok(data.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(id),UserRole.ADMIN));return id;
    }
    @Step("GET persisted equipment {id}, including computed state and route")
    public Map<String,Object> read(long id){
        var r=api.execute(EQUIPMENT_GET_BY_ID,UserRole.ADMIN,null,id);ok(r);evidence("Equipment state readback",r);return r.jsonPath().getMap("$");
    }
    public Response status(long id,String status,UserRole actor){
        var r=api.execute(EQUIPMENT_PUT_STATUS,actor,Map.of("status",status,"comment",marker()),id);evidence("State transition "+status,r);return r;
    }
    public void status(long id,String status){ok(status(id,status,UserRole.ADMIN));}
    @Step("Send owned equipment {id}: {from} → {to}")
    public long send(long id,long from,long to){return ((Number)data.sendToService(id,from,to).get("id")).longValue();}
    public void receive(long move,long from,long to){data.receiveTransfer(move,from,to);}
    public void stock(long id){long move=send(id,source(),service());receive(move,source(),service());}
    public List<Long> filtered(String state){
        var r=api.executeWithQueryParams(EQUIPMENT_GET_PAGE,UserRole.ADMIN,Map.of("name",marker(),"states",state,"size",100));ok(r);evidence("Filter "+state,r);
        return r.jsonPath().getList("content.id",Long.class);
    }
    public List<Long> assets(String tab){
        var r=api.executeWithQueryParams(SERVICE_EQUIPMENT_ASSETS,UserRole.ADMIN,Map.of("tab",tab,"size",100),service());ok(r);evidence("Service assets "+tab,r);
        return r.jsonPath().getList("content.id",Long.class);
    }
    @Step("Create owned kit with parts {parts}")
    public long kit(List<Long> parts){
        var body=Map.of("storageId",source(),"name",marker()+"-kit","inventoryNumber","KIT-"+marker(),
                "parts",parts.stream().map(id->Map.of("equipmentId",id)).toList(),"resources",List.of(),"provider","GOVERNMENT");
        var r=api.execute(EQUIPMENT_KIT_CREATE,UserRole.ADMIN,body);assertThat(r.statusCode()).as(r.asString()).isEqualTo(201);
        long id=r.jsonPath().getLong("id");kits.add(id);data.equipment.data.retainHistoricalEquipment(id);
        ok(data.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(id),UserRole.ADMIN));return id;
    }
    @Step("Take part {part} out of kit {kit} before independent repair")
    public void takeOut(long kit,long part){
        var r=api.execute(EQUIPMENT_KIT_TAKE_OUT,UserRole.ADMIN,Map.of("parts",List.of(part),"retire",false,"comment",marker()),kit);ok(r);evidence("Part taken out",r);
    }
    public List<Map<String,Object>> history(long id){
        var r=api.execute(EQUIPMENT_GET_UNIT_HISTORY,UserRole.ADMIN,null,id);ok(r);return r.jsonPath().getList("$");
    }
    public static void evidence(String name,Response r){Allure.addAttachment(name,"application/json",r.asString(),".json");}
    @Step("Cleanup owned kits and fixture data; verify persisted retirement and location archival")
    public void cleanup(){
        List<Throwable> errors=new ArrayList<>();
        for(long id:kits)try{
            String state=(String)read(id).get("status");
            if("IN_REPAIR".equals(state))status(id,"AVAILABLE");
            if(!"RETIRED".equals(state))ok(api.execute(EQUIPMENT_KIT_UNGROUP,UserRole.ADMIN,Map.of("resources",List.of(),"comment",marker()+" cleanup"),id));
            assertThat(read(id).get("status")).isEqualTo("RETIRED");
        }catch(Throwable e){errors.add(e);}
        try{data.cleanup();}catch(Throwable e){errors.add(e);}
        Allure.addAttachment("CPMA-1290 cleanup","marker="+marker()+"; kits="+kits+"; errors="+errors.size());
        if(!errors.isEmpty()){var e=new AssertionError("Equipment state cleanup failed");errors.forEach(e::addSuppressed);throw e;}
    }
}
