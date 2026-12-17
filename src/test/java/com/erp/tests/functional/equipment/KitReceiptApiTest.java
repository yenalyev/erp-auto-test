package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.SupplierInvoiceFlowFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("Отримання комплектів з шаблонами")
public class KitReceiptApiTest extends BaseFunctionalTest {
    private KitReceiptFixture d;
    private EmployeeFixture employees;
    private Long employee;
    @BeforeMethod(alwaysRun=true) public void arrange() {
        employee=null; d=new KitReceiptFixture(testContext,apiExecutor);d.arrange();
        employees=new EmployeeFixture(testContext,apiExecutor);
    }
    @AfterMethod(alwaysRun=true) public void cleanup() {
        Throwable failure=null;
        try {if(d!=null)d.cleanup();} catch(Throwable e) {failure=e;}
        try {if(employee!=null) assertThat(employees.deleteRaw(UserRole.ADMIN,employee).statusCode()).isBetween(200,299);}
        catch(Throwable e) {if(failure==null)failure=e;else failure.addSuppressed(e);}
        if(failure!=null)throw new AssertionError("Kit receipt cleanup failed",failure);
    }
    private Response template() { return d.template("template",List.of(d.specPart(1,"Антена",1),d.specPart(2,"Кабель",2))); }
    private Map<String,Object> kit() { return d.kit(List.of(d.part("Антена",1),d.part("Кабель",2))); }
    private List<Map<String,Object>> registry() {
        return ok(apiExecutor.executeWithQueryParams(EQUIPMENT_GET_PAGE,UserRole.ADMIN,
                Map.of("storageIds",d.recipient(),"size",100))).jsonPath().getList("content");
    }
    @Test @TestCaseId("TC-KIT-RCV-API-001")
    @Description("AC1/2/3/9: real multipart receipts: ordinary unit, then two kits with per-block parts and numbers; repeated GET of kit and all units; ordinary sibling unchanged.")
    public void receivesIndependentKitsAndAssignsEveryPart() {
        var ordinary=d.equipmentReceipt(List.of(Map.of("name",d.marker()+" ordinary","categoryId",d.category(),"provider","VOLUNTEER")),List.of(),null);
        long control=ordinary.jsonPath().getLong("equipments[0].id");var before=ok(d.call(EQUIPMENT_GET_BY_ID,null,control)).jsonPath().getMap("");
        employee=employees.createEmployee(UserRole.ADMIN,d.recipient(),d.marker()+" assignee").getId();
        var t=template(); var first=kit();var second=d.kit(List.of(d.part("Антена",1),d.part("Кабель",1),d.part("Роутер",1)));
        first.put("inventoryNumber",d.marker()+"-MANUAL"); first.put("serialNumber",d.marker()+"-K1");second.put("serialNumber",d.marker()+"-K2");
        var card=d.card(t,List.of(first,second));card.put("assigneeId",employee);card.put("description",d.marker()+" description");
        var received=d.receive(card);assertThat(received.jsonPath().getList("kits")).hasSize(2);
        for(int i=0;i<2;i++) {
            long id=received.jsonPath().getLong("kits["+i+"].id");d.assertKit(id,3,employee);
            var saved=d.savedKit(id);assertThat(saved.jsonPath().getString("description")).isEqualTo(d.marker()+" description");
            assertThat(saved.jsonPath().getString("serialNumber")).isEqualTo(d.marker()+"-K"+(i+1));
            assertThat(d.units(saved).stream().map(p->p.get("name")).toList()).containsExactlyInAnyOrder(
                    d.marker()+" Антена",d.marker()+" Кабель",d.marker()+(i==0?" Кабель":" Роутер"));
        }
        assertThat(d.savedKit(received.jsonPath().getLong("kits[0].id")).jsonPath().getString("inventoryNumber")).isEqualTo(d.marker()+"-MANUAL");
        assertThat(ok(d.call(EQUIPMENT_GET_BY_ID,null,control)).jsonPath().getMap("")).isEqualTo(before);
        assertThat(d.templateVersion(t,1).jsonPath().getList("items")).hasSize(2);
    }
    @Test @TestCaseId("TC-KIT-RCV-API-002")
    @Description("AC5: arrange existing kit, receive identical changed blocks with UPDATE, then replay receipt from v2; GET original kit remains v1 with original units.")
    public void updatesTemplateOnlyForFutureReceipts() {
        var t=template();long original=d.receive(d.card(t,List.of(kit()))).jsonPath().getLong("kits[0].id");
        var originalUnits=d.units(d.savedKit(original));
        var modified=d.kit(List.of(d.part("Антена",1),d.part("Роутер",1)));
        var card=d.card(t,List.of(modified,modified));card.put("templateAction","UPDATE");d.receive(card);
        var newer=d.templateVersion(t,2);assertThat(newer.jsonPath().getList("items.name")).containsExactly("Антена","Роутер");
        assertThat(d.units(d.savedKit(original))).isEqualTo(originalUnits);
        assertThat(d.savedKit(original).jsonPath().getLong("specification.version")).isEqualTo(1L);
        long next=d.receive(d.card(newer,List.of(modified))).jsonPath().getLong("kits[0].id");d.assertKit(next,2,null);
        assertThat(d.savedKit(next).jsonPath().getLong("specification.version")).isEqualTo(2L);
    }
    @Test @TestCaseId("TC-KIT-RCV-API-003")
    public void differingBlocksAndRenamedModelsKeepTemplate() {
        var t=template();var before=new LinkedHashMap<>(d.templateVersion(t,1).jsonPath().getMap(""));before.remove("stats");
        d.receive(d.card(t,List.of(kit(),d.kit(List.of(d.part("Антена",1))))));
        var antenna=d.part("Антена",1);antenna.put("name",d.marker()+" other antenna model");
        d.receive(d.card(t,List.of(d.kit(List.of(antenna,d.part("Кабель",2))))));
        var after=new LinkedHashMap<>(d.templateVersion(t,1).jsonPath().getMap(""));after.remove("stats");
        assertThat(after).isEqualTo(before);d.isolation();
    }
    @Test @TestCaseId("TC-KIT-RCV-API-004")
    public void createsNewTemplateAndEditsArchivesWithoutReceipt() {
        var t=template();var old=d.templateVersion(t,1).jsonPath().getMap("");
        var card=d.card(t,List.of(d.kit(List.of(d.part("Антена",1)))));card.put("templateAction","NEW");card.put("newTemplateName",d.marker()+" new template");
        var received=d.receive(card);
        long newId=received.jsonPath().getLong("kits[0].specification.id");d.trackTemplate(newId);
        var created=ok(d.call(KIT_SPECIFICATION_VERSION,null,newId,1));
        var edited=d.template(Map.of("id",newId,"name",d.marker()+" renamed template","items",List.of(d.specPart(1,"Антена",1))));
        assertThat(d.templateVersion(t,1).jsonPath().getMap("")).isEqualTo(old);
        assertThat(created.jsonPath().getString("name")).isEqualTo(d.marker()+" new template");
        var archived=ok(d.call(KIT_SPECIFICATION_ARCHIVE,Map.of("id",newId)));
        assertThat(archived.jsonPath().getLong("version")).isGreaterThan(edited.jsonPath().getLong("version"));
        assertThat(ok(d.call(KIT_SPECIFICATION_VERSION,null,newId,archived.jsonPath().getLong("version"))).jsonPath().getString("status")).isEqualTo("ARCHIVE");d.isolation();
    }
    @Test @TestCaseId("TC-KIT-RCV-API-005")
    @Description("AC8: duplicate serials within same nomenclature/kit, repeated receipt inventory and occupied inventory are rejected atomically; GET registry and control kit unchanged.")
    public void rejectsDuplicateNumbersAtomically() {
        var t=template();long control=d.receive(d.card(t,List.of(kit()))).jsonPath().getLong("kits[0].id");
        var before=d.savedKit(control).jsonPath().getMap("");var rows=registry();
        var duplicate=d.part("Кабель",2);duplicate.put("serialNumbers",List.of("DUP","DUP"));
        var requests=new ArrayList<Map<String,Object>>();
        requests.add(d.card(t,List.of(d.kit(List.of(d.part("Антена",1),duplicate)))));
        var a=kit();var b=kit();a.put("inventoryNumber",d.marker()+" repeat");b.put("inventoryNumber",d.marker()+" repeat");requests.add(d.card(t,List.of(a,b)));
        var occupied=kit();occupied.put("inventoryNumber",before.get("inventoryNumber"));requests.add(d.card(t,List.of(occupied)));
        for(var request:requests) {
            var r=d.receiveRaw(d.body(List.of(request)),UserRole.ADMIN);assertThat(r.statusCode()).as(r.asString()).isIn(400,409);
            assertThat(registry()).containsExactlyInAnyOrderElementsOf(rows);assertThat(d.savedKit(control).jsonPath().getMap("")).isEqualTo(before);d.isolation();
        }
    }
    @Test @TestCaseId("TC-KIT-RCV-API-006")
    public void serialsCanRepeatAcrossKitsAndTemplateNamesAreValidated() {
        var t=template();var antenna=d.part("Антена",1);antenna.put("serialNumbers",List.of("SHARED"));
        var received=d.receive(d.card(t,List.of(d.kit(List.of(antenna,d.part("Кабель",2))),d.kit(List.of(antenna,d.part("Кабель",2))))));
        for(int i=0;i<2;i++)d.assertKit(received.jsonPath().getLong("kits["+i+"].id"),3,null);
    }
    @Test @TestCaseId("TC-KIT-RCV-API-009")
    public void namesAreNormalizedAndTemplatesRequirePartsAndRoles() {
        var t=template();
        var softly=new org.assertj.core.api.SoftAssertions();
        var before=d.templateVersion(t,1).jsonPath().getMap("");
        for(var body:List.of(Map.of("name","  "+d.marker().toUpperCase()+"   TEMPLATE  ","items",List.of(d.specPart(1,"Role",1))),
                Map.of("name",d.marker()+" empty","items",List.of()),
                Map.of("name",d.marker()+" no role","items",List.of(d.specPart(1,"",1)))))
        {
            var response=d.call(KIT_SPECIFICATION_CREATE_VERSION,body);
            if(response.statusCode()/100==2)d.trackTemplate(response.jsonPath().getLong("id"));
            softly.assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
        }
        var units=List.<Map<String,Object>>of(Map.of("name",d.marker()+" TEMPLATE","categoryId",d.category(),"provider","VOLUNTEER"));
        var body=new LinkedHashMap<String,Object>(d.body(List.of()));body.put("items",units);
        softly.assertThat(d.receiveRaw(body,UserRole.ADMIN).statusCode()).as("ordinary equipment cannot use a template name").isEqualTo(400);
        softly.assertThat(d.templateVersion(t,1).jsonPath().getMap("")).isEqualTo(before);softly.assertThat(registry()).isEmpty();
        String ordinary=d.marker()+" ordinary model";
        d.equipmentReceipt(List.of(Map.of("name",ordinary,"categoryId",d.category(),"provider","VOLUNTEER")),List.of(),null);
        var rows=registry();
        var conflict=d.call(KIT_SPECIFICATION_CREATE_VERSION,Map.of("name","  "+ordinary.toUpperCase()+"  ","items",List.of(d.specPart(1,"Роль",1))));
        if(conflict.statusCode()/100==2)d.trackTemplate(conflict.jsonPath().getLong("id"));
        softly.assertThat(conflict.statusCode()).as(conflict.asString()).isEqualTo(400);
        var plain=d.card(null,List.of(kit()));plain.put("name","  "+ordinary.toUpperCase()+"  ");
        softly.assertThat(d.receiveRaw(d.body(List.of(plain)),UserRole.ADMIN).statusCode()).as("plain kit cannot use ordinary equipment name").isEqualTo(400);
        softly.assertThat(registry()).containsExactlyInAnyOrderElementsOf(rows);d.isolation();softly.assertAll();
    }
    @Test @TestCaseId("TC-KIT-RCV-API-007")
    public void locationOwnerCannotReceiveIntoOtherLocation() {
        var t=template();d.catalog.bindOwner(getPlaywrightSessionProvider());
        var request=new LinkedHashMap<String,Object>(d.body(List.of(d.card(t,List.of(kit())))));
        request.put("storageId",d.supplier());
        var r=d.receiveRaw(request,UserRole.DYNAMIC_LOCATION_OWNER);assertThat(r.statusCode()).isIn(403,404);
        assertThat(registry()).isEmpty();d.isolation();
    }
    @Test @TestCaseId("TC-KIT-RCV-API-008")
    @Description("Two warmed clients, barrier and overlapping HTTP intervals: compatible auto numbers and conflicting manual number. Every success tracked and reread. HTTP overlap does not prove DB transaction overlap.")
    public void concurrentAutoAndManualNumbersPreserveUniqueness() throws Exception {
        var t=template();
        var clients=List.of(apiExecutor,new ApiExecutor(new SessionClient(),authService));
        clients.forEach(c->ok(c.execute(KIT_SPECIFICATION_VERSION,UserRole.ADMIN,null,t.jsonPath().getLong("id"),1)));
        for(boolean conflict:List.of(false,true)) {
            var requests=new ArrayList<Map<String,Object>>();
            for(int i=0;i<2;i++){var kit=kit();if(conflict)kit.put("inventoryNumber",d.marker()+"-RACE");requests.add(d.body(List.of(d.card(t,List.of(kit)))));}
            var barrier=new CyclicBarrier(2);var pool=Executors.newFixedThreadPool(2);
            record Call(long start,long end,Response response){}
            try {
                var futures=new ArrayList<Future<Call>>();
                for(int i=0;i<2;i++){final int index=i;futures.add(pool.submit(()->{barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();var r=clients.get(index).executeEquipmentReceipt(requests.get(index),UserRole.ADMIN);return new Call(start,System.nanoTime(),r);}));}
                var a=futures.get(0).get(90,TimeUnit.SECONDS);var b=futures.get(1).get(90,TimeUnit.SECONDS);
                var responses=List.of(a.response,b.response);responses.forEach(d::trackEquipmentReceipt);
                double overlap=(Math.min(a.end,b.end)-Math.max(a.start,b.start))/1e6;
                Allure.addAttachment("Kit number race", "conflict="+conflict+"; a="+a.start+".."+a.end+"; b="+b.start+".."+b.end+"; overlapMs="+overlap+"\n"+a.response.asString()+"\n"+b.response.asString());
                assertThat(overlap).isPositive();
                for(var r:responses)if(r.statusCode()/100==2)d.assertKit(r.jsonPath().getLong("kits[0].id"),3,null);
                assertThat(responses.stream().filter(r->r.statusCode()/100==2).count()).isEqualTo(conflict?1:2);
                var rows=registry();assertThat(rows.stream().map(row->row.get("inventoryNumber")).toList()).doesNotHaveDuplicates();d.isolation();
                assertThat(responses.stream().filter(r->r.statusCode()/100!=2).map(Response::statusCode).toList()).allMatch(s->s==400||s==409);
            } finally {pool.shutdownNow();}
        }
    }
}
