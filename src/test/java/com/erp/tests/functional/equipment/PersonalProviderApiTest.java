package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.fixtures.PersonalProviderFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.SupplierInvoiceFlowFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("REQ-EQU-PERSONAL — Особисте")
public class PersonalProviderApiTest extends BaseFunctionalTest {
    private PersonalProviderFixture d;
    @BeforeMethod(alwaysRun=true) public void arrange() {d=new PersonalProviderFixture(testContext,apiExecutor);d.arrange();}
    @AfterMethod(alwaysRun=true) public void cleanup() {if(d!=null)d.cleanup();}

    @Test @TestCaseId("TC-EQU-PERSONAL-API-001")
    @Description("Реальний multipart POST /equipment/receipts: PERSONAL count=2 та GOVERNMENT count=1 в одному отриманні; повторний GET кожної одиниці й контрольної локації.")
    public void personalAndExistingSourcePersistIndependently() {
        var personal=d.item("personal","PERSONAL");personal.put("count",2);
        var existing=d.item("government","GOVERNMENT");
        var before=d.registry(d.recipient());
        var result=ok(d.receiveRaw(d.ordinary(List.of(personal,existing)),UserRole.ADMIN));
        d.assertUnits(result,Map.of(personal.get("name").toString(),"PERSONAL",existing.get("name").toString(),"GOVERNMENT"),3);
        assertThat(d.registry(d.recipient())).hasSize(before.size()+3);
    }
    @DataProvider public Object[][] invalidProviders() {return new Object[][]{{null},{"UNKNOWN_PERSONAL"}};}
    @Test(dataProvider="invalidProviders") @TestCaseId("TC-EQU-PERSONAL-API-002")
    public void missingOrUnknownSourceRejectsWholeReceipt(String provider) {
        var before=d.registry(d.recipient());
        var response=d.receiveRaw(d.ordinary(List.of(d.item("valid","PERSONAL"),d.item("invalid",provider))),UserRole.ADMIN);
        assertThat(d.registry(d.recipient())).containsExactlyInAnyOrderElementsOf(before);d.assertIsolation();
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
    }
    @Test @TestCaseId("TC-EQU-PERSONAL-API-003")
    public void personalDoesNotBypassLocationPermissions() {
        d.catalog.bindOwner(getPlaywrightSessionProvider());
        var request=d.ordinary(List.of(d.item("forbidden","PERSONAL")));request.put("storageId",d.supplier());
        var before=d.registry(d.recipient());
        var response=d.receiveRaw(request,UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(d.registry(d.recipient())).containsExactlyInAnyOrderElementsOf(before);d.assertIsolation();
        assertThat(response.statusCode()).as(response.asString()).isIn(403,404);
    }
    @Test @TestCaseId("TC-EQU-PERSONAL-API-004")
    @Description("Два користувачі одночасно POST multipart request: PERSONAL count=1, різні назви, один ручний inventoryNumber. Очікується 201 + 400/409 з поясненням; відомий дефект до CPMA-6665: 500 Something went wrong. HTTP overlap не доводить overlap транзакцій БД.")
    public void concurrentPersonalReceiptsKeepUniqueNumbers() throws Exception {
        concurrentReceipts(true,false,false);
    }
    @Test @TestCaseId("TC-EQU-PERSONAL-API-005")
    @Description("Конфліктний multipart має спочатку незалежну вільну позицію, потім спільний ручний номер: rollback усього отримання. GET майна, реєстру отримань і залишків після обох відповідей.")
    public void rejectedConcurrentReceiptRollsBackAllPositions() throws Exception {
        concurrentReceipts(true,true,false);
    }
    @Test @TestCaseId("TC-EQU-PERSONAL-API-006")
    @Description("Два користувачі одночасно POST multipart PERSONAL з різними вільними ручними inventoryNumber; точні name, serialNumber, description, category, provider та storage після GET.")
    public void concurrentDistinctManualNumbersPersistIndependently() throws Exception {
        concurrentReceipts(false,false,false);
    }
    @Test @TestCaseId("TC-EQU-PERSONAL-API-007")
    @Description("Суміжна регресія: два конкурентні отримання з порожнім inventoryNumber генерують різні номери, кожне з власними даними; контроль незмінний.")
    public void concurrentAutomaticNumbersRemainUnique() throws Exception {
        concurrentReceipts(false,false,true);
    }

    private record Call(long start,long end,Response response) {}

    @Step("Два прогріті користувачі, barrier та перевірка атомарності після конкурентних multipart POST")
    private void concurrentReceipts(boolean conflict,boolean companion,boolean automatic) throws Exception {
        d.catalog.bindOwner(getPlaywrightSessionProvider());
        // The owner binding lives on apiExecutor; use a separate admin client.
        var clients=List.of(new ApiExecutor(new SessionClient(),authService),apiExecutor);
        var roles=List.of(UserRole.ADMIN,UserRole.DYNAMIC_LOCATION_OWNER);
        for(int i=0;i<2;i++)ok(clients.get(i).execute(USER_GET_ME,roles.get(i),null));
        var before=d.registry(d.recipient());var receiptsBefore=d.receipts();
        var requests=new ArrayList<Map<String,Object>>();
        for(int i=0;i<2;i++) {
            var item=d.item("race-"+i,"PERSONAL");
            item.put("inventoryNumber",automatic?"":d.marker()+(conflict?"-MANUAL":"-MANUAL-"+i));
            item.put("serialNumber",d.marker()+"-SERIAL-"+i);
            item.put("description",d.marker()+" description "+i);
            var items=new ArrayList<Map<String,Object>>();
            if(companion) {
                var independent=d.item("independent-"+i,"PERSONAL");
                independent.put("inventoryNumber",d.marker()+"-FREE-"+i);
                independent.put("serialNumber",d.marker()+"-FREE-SERIAL-"+i);
                independent.put("description",d.marker()+" independent description "+i);items.add(independent);
            }
            items.add(item);var request=d.ordinary(items);
            request.put("invoiceNumber",d.marker()+"-receipt-"+i);requests.add(request);
        }
        Allure.addAttachment("Personal race initial snapshot and payloads","application/json",
                new com.google.gson.Gson().toJson(Map.of("equipment",before,"receipts",receiptsBefore,"requests",requests)),".json");
        var barrier=new CyclicBarrier(2);var calls=new ArrayList<Call>();
        try(var pool=Executors.newFixedThreadPool(2)) {
            var futures=new ArrayList<Future<Call>>();
            for(int i=0;i<2;i++) {final int index=i;futures.add(pool.submit(()->{
                barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();
                var response=clients.get(index).executeEquipmentReceipt(requests.get(index),roles.get(index));
                long end=System.nanoTime();
                synchronized(d){d.trackEquipmentReceipt(response);}
                return new Call(start,end,response);
            }));}
            for(var future:futures)calls.add(future.get(90,TimeUnit.SECONDS));
        }
        var a=calls.get(0);var b=calls.get(1);
        double overlap=(Math.min(a.end,b.end)-Math.max(a.start,b.start))/1e6;
        Allure.addAttachment("Personal receipt concurrency","conflict="+conflict+"; companion="+companion+
                "; automatic="+automatic+"; a="+a.start+".."+a.end+"; b="+b.start+".."+b.end+"; overlapMs="+overlap+
                "\nstatusA="+a.response.statusCode()+"; statusB="+b.response.statusCode()+"\n"+a.response.asString()+"\n"+b.response.asString());
        var softly=new org.assertj.core.api.SoftAssertions();
        softly.assertThat(overlap).as("HTTP requests overlap").isPositive();
        int expectedReceipts=conflict?1:2;int positions=companion?2:1;
        softly.assertThat(calls.stream().filter(c->c.response.statusCode()==201).count()).as("Successful receipts").isEqualTo(expectedReceipts);
        var expectedIds=new ArrayList<Long>();var acceptedInvoiceNumbers=new ArrayList<String>();
        for(int i=0;i<2;i++) {
            var response=calls.get(i).response;
            var items=(List<Map<String,Object>>)requests.get(i).get("items");
            if(response.statusCode()/100==2) {
                softly.assertThat(response.statusCode()).isEqualTo(201);
                d.assertUnits(response,items.stream().collect(java.util.stream.Collectors.toMap(
                        item->item.get("name").toString(),item->"PERSONAL")),positions);
                var units=response.jsonPath().<Map<String,Object>>getList("equipments");
                for(var row:units) {
                    long id=number(row.get("id"));expectedIds.add(id);
                    var saved=d.unit(id).jsonPath().<String,Object>getMap("");
                    var expected=items.stream().filter(item->item.get("name").equals(saved.get("name"))).findFirst().orElseThrow();
                    for(String key:List.of("name","serialNumber","description"))
                        if(expected.containsKey(key))softly.assertThat(saved.get(key)).as("Persisted %s of %s",key,id).isEqualTo(expected.get(key));
                    if(!automatic)softly.assertThat(saved.get("inventoryNumber")).isEqualTo(expected.get("inventoryNumber"));
                }
                acceptedInvoiceNumbers.add(requests.get(i).get("invoiceNumber").toString());
            } else {
                softly.assertThat(response.statusCode()).as(response.asString()).isIn(400,409);
                String message=response.asString().toLowerCase(Locale.ROOT);
                softly.assertThat(message).as("Conflict explains inventory number already used")
                        .containsPattern("(інвентарн|inventory)").containsPattern("(вже|уже|already|taken|використову|зайнят|exists)");
                for(var item:items)softly.assertThat(d.modelsNamed(item.get("name").toString())).as("No model from rejected receipt").isEmpty();
            }
        }
        // Read all state even if the rejected response was 500: HTTP failure must not hide rollback evidence.
        var after=d.registry(d.recipient());var receiptsAfter=d.receipts();
        softly.assertThat(after).as("Exact equipment stock delta").hasSize(before.size()+expectedReceipts*positions);
        softly.assertThat(after).containsAll(before);
        var added=after.stream().filter(row->before.stream().noneMatch(old->old.get("id").equals(row.get("id")))).toList();
        added.forEach(row->d.trackEquipment(number(row.get("id"))));
        softly.assertThat(added.stream().map(row->number(row.get("id"))).toList()).containsExactlyInAnyOrderElementsOf(expectedIds);
        softly.assertThat(after.stream().map(row->row.get("inventoryNumber")).toList()).doesNotHaveDuplicates();
        softly.assertThat(receiptsAfter).hasSize(receiptsBefore.size()+expectedReceipts).containsAll(receiptsBefore);
        var addedReceipts=receiptsAfter.stream().filter(row->receiptsBefore.stream().noneMatch(old->old.get("id").equals(row.get("id")))).toList();
        softly.assertThat(addedReceipts.stream().map(row->row.get("invoiceNumber").toString()).toList()).containsExactlyInAnyOrderElementsOf(acceptedInvoiceNumbers);
        var receiptEquipment=new ArrayList<Long>();
        for(var receipt:addedReceipts) {
            var units=(List<Map<String,Object>>)receipt.get("equipmentItems");
            softly.assertThat(units).hasSize(positions);
            units.forEach(unit->receiptEquipment.add(number(unit.get("id"))));
        }
        softly.assertThat(receiptEquipment).containsExactlyInAnyOrderElementsOf(expectedIds);
        d.assertIsolation();
        Allure.addAttachment("Personal race persisted invariants","equipmentBefore="+before.size()+"; equipmentAfter="+after.size()+
                "; receiptsBefore="+receiptsBefore.size()+"; receiptsAfter="+receiptsAfter.size()+"; expectedEquipmentIds="+expectedIds+
                "; receiptEquipmentIds="+receiptEquipment+"; control and resource stock unchanged");
        softly.assertAll();
    }
}
