package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Receipt payload from useEquipmentCreate; all locations and cleanup are owned. */
public class PersonalProviderFixture extends KitReceiptFixture {
    private final ApiExecutor api;
    private Map<String,Object> control;
    private long controlId;
    public PersonalProviderFixture(TestContext context, ApiExecutor api) { super(context,api);this.api=api; }
    @Override public void arrange() {
        super.arrange();
        var receipt=equipmentReceipt(List.of(item("control","VOLUNTEER")),List.of(),null);
        controlId=receipt.jsonPath().getLong("equipments[0].id");
        control=unit(controlId).jsonPath().getMap("");
    }
    public Map<String,Object> item(String suffix,String provider) {
        var item=new LinkedHashMap<String,Object>();
        item.put("name",marker()+"-"+suffix);item.put("categoryId",category());
        item.put("inventoryNumber","");item.put("serialNumber","");
        item.put("count",1);item.put("provider",provider);return item;
    }
    public Map<String,Object> ordinary(List<Map<String,Object>> items) {
        var body=new LinkedHashMap<>(body(List.of()));body.put("items",items);return body;
    }
    public Response unit(long id) { return ok(call(EQUIPMENT_GET_BY_ID,null,id)); }
    public List<Map<String,Object>> registry(long storage) {
        var response=ok(api.executeWithQueryParams(EQUIPMENT_GET_PAGE,com.erp.enums.UserRole.ADMIN,
                Map.of("storageIds",storage,"size",100)));
        Allure.addAttachment("Personal registry "+storage,"application/json",response.asString(),".json");
        assertThat(response.jsonPath().getLong("page.totalElements")).isLessThanOrEqualTo(100);
        return response.jsonPath().getList("content");
    }
    @Step("Повторний GET реєстру отримань власної локації")
    public List<Map<String,Object>> receipts() {
        var response=ok(api.executeWithQueryParams(RELOCATION_GET_PAGE,com.erp.enums.UserRole.ADMIN,
                Map.of("receiverIds",recipient(),"size",100)));
        Allure.addAttachment("Personal receipts readback","application/json",response.asString(),".json");
        assertThat(response.jsonPath().getLong("page.totalElements")).isLessThanOrEqualTo(100);
        return response.jsonPath().getList("content");
    }
    @Step("Повторний GET: кожна одиниця має точне джерело, локацію й унікальний номер")
    public void assertUnits(Response response,Map<String,String> providers,int count) {
        var rows=response.jsonPath().<Map<String,Object>>getList("equipments");assertThat(rows).hasSize(count);
        var numbers=new HashSet<String>();
        for(var row:rows) {
            var saved=unit(number(row.get("id")));
            assertThat(providers).containsKey(saved.jsonPath().getString("name"));
            assertThat(saved.jsonPath().getString("provider")).isEqualTo(providers.get(saved.jsonPath().getString("name")));
            assertThat(saved.jsonPath().getLong("storage.id")).isEqualTo(recipient());
            assertThat(saved.jsonPath().getLong("category.id")).isEqualTo(category());
            String inventory=saved.jsonPath().getString("inventoryNumber");assertThat(inventory).isNotBlank();
            assertThat(numbers.add(inventory)).isTrue();
        }
        assertIsolation();
    }
    @Step("Контрольна одиниця, постачальник і сусідні ресурси не змінилися")
    public void assertIsolation() {
        assertThat(unit(controlId).jsonPath().getMap("")).isEqualTo(control);
        assertThat(registry(supplier())).isEmpty();isolation();
    }
}
