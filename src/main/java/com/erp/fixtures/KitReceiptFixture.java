package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.SupplierInvoiceFlowFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Real receipt payload, isolated locations and tracked cleanup shared with invoice coverage. */
public class KitReceiptFixture extends SupplierInvoiceFlowFixture {
    private final ApiExecutor api;
    public KitReceiptFixture(TestContext context, ApiExecutor api) { super(context,api); this.api=api; }
    public Map<String,Object> specPart(int position,String role,int quantity) {
        return Map.of("position",position,"quantity",quantity,"itemType","EQUIPMENT","itemScope","ASSET",
                "name",role,"defaultName",marker()+" "+role,
                "itemFilter",Map.of("type","EQUIPMENT","equipmentCategories",List.of(category())));
    }
    public Response template(String suffix,List<Map<String,Object>> parts) {
        return template(Map.of("name",marker()+" "+suffix,"items",parts));
    }
    public Map<String,Object> part(String role,int quantity) {
        return new LinkedHashMap<>(Map.of("role",role,"name",marker()+" "+role,"quantity",quantity,
                "categoryId",category(),"inventoryNumbers",List.of(),"serialNumbers",List.of(),"received",true));
    }
    public Map<String,Object> kit(List<Map<String,Object>> parts) {
        return new LinkedHashMap<>(Map.of("parts",parts));
    }
    public Map<String,Object> card(Response template,List<Map<String,Object>> kits) {
        var card=new LinkedHashMap<String,Object>(Map.of("provider","VOLUNTEER","templateAction","KEEP","kits",kits));
        if(template==null) card.put("name",marker()+" plain kit");
        else {card.put("specificationId",template.jsonPath().getLong("id"));card.put("specificationVersion",template.jsonPath().getLong("version"));}
        return card;
    }
    public Map<String,Object> body(List<Map<String,Object>> cards) {
        return Map.of("storageId",recipient(),"senderStorageId",supplier(),"items",List.of(),"kits",cards,"invoiceNumber",marker());
    }
    public Response receiveRaw(Map<String,Object> body,UserRole role) {
        var r=api.executeEquipmentReceipt(body,role); trackEquipmentReceipt(r);
        Allure.addAttachment("Kit receipt request","application/json",new com.google.gson.Gson().toJson(body),".json");
        Allure.addAttachment("Kit receipt response "+r.statusCode(),"application/json",r.asString(),".json");return r;
    }
    public Response receive(Map<String,Object> card) { return ok(receiveRaw(body(List.of(card)),UserRole.ADMIN)); }
    public Response savedKit(long id) { return ok(call(EQUIPMENT_KIT_GET_BY_ID,null,id)); }
    @SuppressWarnings("unchecked")
    public List<Map<String,Object>> units(Response kit) {
        List<Map<String,Object>> result=new ArrayList<>();
        for(var item:kit.jsonPath().<Map<String,Object>>getList("items"))
            result.addAll((List<Map<String,Object>>)item.get("equipment"));
        result.addAll(kit.jsonPath().getList("outOfSpecificationEquipment")); return result;
    }
    public void assertKit(long id,int count,Long employee) {
        var saved=savedKit(id);var parts=units(saved);assertThat(parts).hasSize(count);
        Set<String> numbers=new HashSet<>();numbers.add(saved.jsonPath().getString("inventoryNumber"));
        for(var part:parts) {
            var unit=ok(call(EQUIPMENT_GET_BY_ID,null,number(part.get("id"))));
            assertThat(unit.jsonPath().getLong("kitId")).isEqualTo(id);
            assertThat(unit.jsonPath().getLong("storage.id")).isEqualTo(recipient());
            assertThat(unit.jsonPath().getString("inventoryNumber")).isNotBlank();
            assertThat(numbers.add(unit.jsonPath().getString("inventoryNumber"))).isTrue();
            assertThat(unit.jsonPath().getObject("currentAssignee.id",Long.class)).isEqualTo(employee);
        }
        assertThat(saved.jsonPath().getObject("currentAssignee.id",Long.class)).isEqualTo(employee);isolation();
    }
    public Response templateVersion(Response template,long version) {
        return ok(call(KIT_SPECIFICATION_VERSION,null,template.jsonPath().getLong("id"),version));
    }
}
