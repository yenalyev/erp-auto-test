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
    @Description("Два прогріті клієнти і barrier: сумісні авто номери та конфлікт одного ручного номера. HTTP overlap не доводить перекриття транзакцій БД.")
    public void concurrentPersonalReceiptsKeepUniqueNumbers() throws Exception {
        var clients=List.of(apiExecutor,new ApiExecutor(new SessionClient(),authService));
        clients.forEach(c->ok(c.execute(EQUIPMENT_CATEGORY_GET_BY_ID,UserRole.ADMIN,null,d.category())));
        for(boolean conflict:List.of(false,true)) {
            var before=d.registry(d.recipient());
            var requests=new ArrayList<Map<String,Object>>();var names=new LinkedHashMap<String,String>();
            for(int i=0;i<2;i++) {
                var item=d.item("race-"+conflict+"-"+i,"PERSONAL");
                if(conflict)item.put("inventoryNumber",d.marker()+"-MANUAL");
                names.put(item.get("name").toString(),"PERSONAL");requests.add(d.ordinary(List.of(item)));
            }
            var barrier=new CyclicBarrier(2);
            record Call(long start,long end,Response response){}
            try(var pool=Executors.newFixedThreadPool(2)) {
                var futures=new ArrayList<Future<Call>>();
                for(int i=0;i<2;i++) {final int index=i;futures.add(pool.submit(()->{
                    barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();
                    var response=clients.get(index).executeEquipmentReceipt(requests.get(index),UserRole.ADMIN);
                    long end=System.nanoTime();
                    // Track before any assertion, including unexpectedly accepted conflicts.
                    synchronized(d){d.trackEquipmentReceipt(response);}
                    return new Call(start,end,response);
                }));}
                var a=futures.get(0).get(90,TimeUnit.SECONDS);var b=futures.get(1).get(90,TimeUnit.SECONDS);
                double overlap=(Math.min(a.end,b.end)-Math.max(a.start,b.start))/1e6;
                Allure.addAttachment("Personal receipt concurrency","conflict="+conflict+"; a="+a.start+".."+a.end+"; b="+b.start+".."+b.end+"; overlapMs="+overlap+"\n"+a.response.asString()+"\n"+b.response.asString());
                assertThat(overlap).isPositive();var responses=List.of(a.response,b.response);
                int expected=conflict?1:2;
                assertThat(responses.stream().filter(r->r.statusCode()/100==2).count()).isEqualTo(expected);
                for(var response:responses) {
                    if(response.statusCode()/100==2)d.assertUnits(response,names,1);
                    else assertThat(response.statusCode()).as(response.asString()).isIn(400,409);
                }
                var after=d.registry(d.recipient());assertThat(after).hasSize(before.size()+expected);
                assertThat(after.stream().map(row->row.get("inventoryNumber")).toList()).doesNotHaveDuplicates();d.assertIsolation();
            }
        }
    }
}
