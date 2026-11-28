package com.erp.tests.functional.invoice;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InvoiceImportFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.math.BigDecimal;
import java.util.Map;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import java.util.List;
import java.util.concurrent.*;
import java.util.ArrayList;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Переміщення") @Feature("Парсинг Excel накладних")
public class InvoiceImportApiTest extends BaseFunctionalTest {
    private InvoiceImportFixture data;
    @BeforeMethod(alwaysRun=true)
    public void arrangeImport() { data = new InvoiceImportFixture(testContext, apiExecutor); data.arrange(); }
    @AfterMethod(alwaysRun=true)
    public void cleanupImport() { if (data != null) { try { data.cleanup(); } finally { data=null; } } }

    @Test @TestCaseId("TC-REL-IP-API-001")
    @Description("Реальний multipart file XLSX як relocationInvoiceImportApi.parse; точні реквізити/числа/одиниці, MATCHED; parse без мутацій.")
    public void xlsxPreservesInvoiceValues() { checkTemplate(false); }
    @Test @TestCaseId("TC-REL-IP-API-002")
    @Description("Справжній HSSF XLS, не перейменований XLSX; той самий payload і незмінність каталогу/двох локацій.")
    public void xlsPreservesInvoiceValues() { checkTemplate(true); }

    private Response parse(boolean xls, boolean partial) {
        var response = apiExecutor.executeInvoiceParse(data.recipient.getId(), UserRole.ADMIN,
                data.workbook(xls, partial), xls ? "invoice.xls" : "invoice.xlsx");
        Allure.addAttachment("Invoice parse response", "application/json", response.asString(), ".json");
        assertThat(response.statusCode()).as("invoice parse response: %s", response.asString()).isEqualTo(200);
        return response;
    }
    private void checkTemplate(boolean xls) {
        var response=parse(xls,false);
        assertThat(response.jsonPath().getString("number")).isEqualTo(data.marker);
        assertThat(response.jsonPath().getString("date")).isEqualTo("2026-11-05");
        assertThat(response.jsonPath().getString("sender")).isEqualTo("Тестовий постачальник");
        assertThat(response.jsonPath().getString("receiver")).isEqualTo("Тестовий отримувач");
        assertThat(response.jsonPath().getString("description")).contains("Відправник: Тестовий постачальник", "Отримувач: Тестовий отримувач");
        assertThat(response.jsonPath().getList("lines")).hasSize(1);
        assertThat(response.jsonPath().getList("unrecognizedRows")).isEmpty();
        checkMatched(response);
        data.assertUnchanged();
    }
    private void checkMatched(Response response) {
        assertThat(response.jsonPath().getString("lines[0].rawName")).isEqualTo(data.resource.getName());
        assertThat(response.jsonPath().getString("lines[0].articleCode")).isEqualTo(data.marker+"-A");
        assertThat(response.jsonPath().getString("lines[0].accResourceId")).isEqualTo(data.marker+"-A");
        assertThat(response.jsonPath().getString("lines[0].status")).isEqualTo("MATCHED");
        assertThat(response.jsonPath().getLong("lines[0].resourceId")).isEqualTo(data.resource.getId());
        assertThat(response.jsonPath().getLong("lines[0].unitId")).isEqualTo(data.resource.getUnit().getId());
        assertThat(response.jsonPath().getList("lines[0].resourceCandidates.resourceId", Long.class)).containsExactly(data.resource.getId());
        for (var entry: Map.of("quantity","1234.5","unitPrice","2.5","lineTotal","3086.25").entrySet())
            assertThat(new BigDecimal(response.jsonPath().getString("lines[0]."+entry.getKey()))).isEqualByComparingTo(entry.getValue());
    }

    @Test @TestCaseId("TC-REL-IP-API-003")
    @Description("Один валідний, один нечисловий і один невідомий рядок: частковий результат без втрат і мутацій.")
    public void partialRowsRemainAvailable() {
        var response=parse(false,true);
        assertThat(response.jsonPath().getList("lines")).hasSize(2);
        checkMatched(response);
        assertThat(response.jsonPath().getString("lines[1].status")).isEqualTo("UNMATCHED");
        assertThat((Object) response.jsonPath().get("lines[1].resourceId")).isNull();
        assertThat(response.jsonPath().getList("lines[1].resourceCandidates")).isEmpty();
        assertThat(response.jsonPath().getList("unrecognizedRows")).hasSize(1);
        assertThat(response.jsonPath().getString("unrecognizedRows[0][4]")).isEqualTo("не число");
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-API-004")
    public void unsupportedFileIsRejected() { reject(new byte[]{1,2,3},"invoice.pdf"); }
    @Test @TestCaseId("TC-REL-IP-API-005")
    public void brokenWorkbookIsRejected() { reject(new byte[]{1,2,3},"invoice.xlsx"); }
    @Test @TestCaseId("TC-REL-IP-API-006")
    public void emptyWorkbookIsRejected() { reject(new byte[0],"invoice.xlsx"); }
    private void reject(byte[] bytes, String filename) {
        var response=apiExecutor.executeInvoiceParse(data.recipient.getId(),UserRole.ADMIN,bytes,filename);
        Allure.addAttachment("Invalid invoice response", "application/json", response.asString(), ".json");
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(response.jsonPath().getList("errors.field",String.class)).contains("file");
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-API-007")
    @Description("Новий location owner на власній динамічній локації; replay того самого файлу на контрольну локацію має 403.")
    public void recipientPermissionIsEnforced() {
        data.bindOwner(getPlaywrightSessionProvider());
        byte[] bytes=data.workbook(false,false);
        var allowed=apiExecutor.executeInvoiceParse(data.recipient.getId(),UserRole.DYNAMIC_LOCATION_OWNER,bytes,"invoice.xlsx");
        assertThat(allowed.statusCode()).as(allowed.asString()).isEqualTo(200);
        var denied=apiExecutor.executeInvoiceParse(data.control.getId(),UserRole.DYNAMIC_LOCATION_OWNER,bytes,"invoice.xlsx");
        assertThat(denied.statusCode()).as(denied.asString()).isEqualTo(403);
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-API-008")
    @Description("Arrange SUGGESTED за токенами; mutate ACCOUNTING alias для articleCode; replay того самого XLSX має MATCHED за alias.")
    public void accountingAliasOverridesNameSuggestions() {
        byte[] bytes=data.workbook(false,false,data.resource.getName()+" extra");
        var before=apiExecutor.executeInvoiceParse(data.recipient.getId(),UserRole.ADMIN,bytes,"invoice.xlsx");
        assertThat(before.statusCode()).isEqualTo(200);
        assertThat(before.jsonPath().getString("lines[0].status")).isEqualTo("SUGGESTED");
        assertThat(before.jsonPath().getList("lines[0].resourceCandidates.resourceId",Long.class)).contains(data.resource.getId());
        data.assertUnchanged();
        String alias = data.marker + "-A";
        var saved=apiExecutor.execute(ApiEndpointDefinition.RESOURCE_RECONCILIATION_CREATE,UserRole.ADMIN,
                data.mapping(alias,data.sibling.getId()));
        assertThat(saved.statusCode()).isBetween(200,299);
        var mappings = readMappings(data.sibling.getId());
        assertThat(mappings).hasSize(1);
        org.assertj.core.api.SoftAssertions.assertSoftly(softly ->
                assertMapping(mappings, alias, data.sibling.getId(), List.of(saved), softly));
        var mappedBaseline = data.snapshotWithAccountingMappings(Map.of(data.sibling.getId(), mappings));
        var after=apiExecutor.executeInvoiceParse(data.recipient.getId(),UserRole.ADMIN,bytes,"invoice.xlsx");
        assertThat(after.statusCode()).isEqualTo(200);
        assertThat(after.jsonPath().getString("lines[0].status")).isEqualTo("MATCHED");
        assertThat(after.jsonPath().getLong("lines[0].resourceId")).isEqualTo(data.sibling.getId());
        data.assertUnchanged(mappedBaseline);
    }

    @Test @TestCaseId("TC-REL-IP-API-009")
    public void unknownTemplateReturnsUnrecognizedRows() {
        var response=apiExecutor.executeInvoiceParse(data.recipient.getId(),UserRole.ADMIN,data.unknownTemplate(),"unknown.xlsx");
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getList("lines")).isEmpty();
        assertThat(response.jsonPath().getList("unrecognizedRows")).hasSize(2);
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-API-010")
    @Description("Реальний remember payload: source=ACCOUNTING, externalId, externalName, resourceIds=[id]. Два прогріті HTTP-клієнти ADMIN зі спільного snapshot через barrier: однакові mapping, повтор після збереження, сумісні mapping двох ресурсів. Обидва запити мають 200 і повертають збережені ID; GET перевіряє точні трійки та незмінність сусіднього ресурсу. Історичний дефект dev 2026-11-24: 200/500; CPMA-1216 у Forgejo develop потребує runtime ретесту.")
    public void concurrentAccountingMappingsStayUnique() throws Exception {
        var softly=new org.assertj.core.api.SoftAssertions();
        var clients=List.of(apiExecutor,new ApiExecutor(new SessionClient(),authService));
        Allure.step("Прогріти обидва клієнти до barrier та перевірити порожній спільний snapshot", () -> {
            for(var client:clients)
                assertThat(client.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID,UserRole.ADMIN,null,data.resource.getId()).statusCode()).isEqualTo(200);
            assertThat(data.mappings(data.resource.getId())).isEmpty();
            assertThat(data.mappings(data.sibling.getId())).isEmpty();
        });
        String same=data.marker+"-same", shared=data.marker+"-shared";
        var identical=race(clients,same,data.resource.getId(),data.resource.getId(),softly);
        var saved=readMappings(data.resource.getId());
        softly.assertThat(saved).hasSize(1);
        assertMapping(saved,same,data.resource.getId(),identical,softly);
        softly.assertThat(readMappings(data.sibling.getId())).as("identical save leaves sibling mappings unchanged").isEmpty();
        Allure.step("Повторити той самий snapshot після збереження: той самий ID і жодних змін запису", () -> {
            var repeated=apiExecutor.execute(ApiEndpointDefinition.RESOURCE_RECONCILIATION_CREATE,UserRole.ADMIN,data.mapping(same,data.resource.getId()));
            softly.assertThat(repeated.statusCode()).as("sequential replay: %s",repeated.asString()).isEqualTo(200);
            assertMapping(saved,same,data.resource.getId(),List.of(repeated),softly);
            softly.assertThat(readMappings(data.resource.getId())).as("replay preserves full mapping including audit fields").isEqualTo(saved);
        });
        var compatible=race(clients,shared,data.resource.getId(),data.sibling.getId(),softly);
        var primary=readMappings(data.resource.getId());
        var sibling=readMappings(data.sibling.getId());
        softly.assertThat(primary).hasSize(2);
        softly.assertThat(sibling).hasSize(1);
        softly.assertThat(primary.stream().filter(r -> same.equals(r.get("externalId"))).toList()).isEqualTo(saved);
        assertMapping(primary,shared,data.resource.getId(),List.of(compatible.get(0)),softly);
        assertMapping(sibling,shared,data.sibling.getId(),List.of(compatible.get(1)),softly);
        softly.check(() -> data.snapshotWithAccountingMappings(
                Map.of(data.resource.getId(), primary, data.sibling.getId(), sibling)));
        softly.assertAll();
    }

    @Step("GET ACCOUNTING mappings ресурсу {resourceId}")
    private List<Map<String,Object>> readMappings(long resourceId) {
        var rows=data.mappings(resourceId);
        Allure.addAttachment("Accounting mapping readback "+resourceId,"application/json",
                new com.google.gson.Gson().toJson(rows),".json");
        return rows;
    }

    private void assertMapping(List<Map<String,Object>> rows,String key,long resourceId,List<Response> responses,
                               org.assertj.core.api.SoftAssertions softly) {
        var matches=rows.stream().filter(r -> key.equals(r.get("externalId"))).toList();
        softly.assertThat(matches).as("one persisted mapping for ACCOUNTING/%s/%s",key,resourceId).hasSize(1);
        for(var row:matches) {
            softly.assertThat(row.get("source")).isEqualTo("ACCOUNTING");
            softly.assertThat(row.get("externalName")).isEqualTo(data.marker+" external");
            softly.assertThat(((Number)((Map<?,?>)row.get("resource")).get("id")).longValue()).isEqualTo(resourceId);
            for(var response:responses) if(response.statusCode()==200) {
                softly.assertThat(response.jsonPath().getList("")).hasSize(1);
                softly.assertThat(response.jsonPath().getLong("[0].id")).isEqualTo(((Number)row.get("id")).longValue());
            }
        }
    }

    @Step("Конкурентні POST зі спільного snapshot {key}")
    private List<Response> race(List<ApiExecutor> clients,String key,long first,long second,org.assertj.core.api.SoftAssertions softly) throws Exception {
        // Prepare both payloads before the barrier; no authorization or data preparation in the timed interval.
        var requests=List.of(data.mapping(key,first),data.mapping(key,second));
        var barrier=new CyclicBarrier(2); var pool=Executors.newFixedThreadPool(2);
        try {
            List<Future<MappingCall>> futures=new ArrayList<>();
            for(int i=0;i<2;i++) {
                var client=clients.get(i); var request=requests.get(i);
                futures.add(pool.submit(() -> {
                barrier.await(15,TimeUnit.SECONDS); long start=System.nanoTime();
                var startedAt=java.time.Instant.now();
                var response=client.execute(ApiEndpointDefinition.RESOURCE_RECONCILIATION_CREATE,UserRole.ADMIN,request);
                long end=System.nanoTime();
                return new MappingCall(start,end,startedAt,java.time.Instant.now(),response);
                }));
            }
            var a=futures.get(0).get(45,TimeUnit.SECONDS); var b=futures.get(1).get(45,TimeUnit.SECONDS);
            double overlapMs=(Math.min(a.end(),b.end())-Math.max(a.start(),b.start()))/1_000_000.0;
            Allure.addAttachment("Accounting mapping race "+key,"overlapMs="+overlapMs+"\n"+a.evidence()+"\n"+b.evidence());
            softly.assertThat(overlapMs).as("HTTP requests overlap; not proof of DB transaction overlap").isPositive();
            for(var call:List.of(a,b))
                softly.assertThat(call.response().statusCode()).as("concurrent save: %s",call.response().asString()).isEqualTo(200);
            return List.of(a.response(),b.response());
        } finally { pool.shutdownNow(); }
    }

    private record MappingCall(long start,long end,java.time.Instant startedAt,java.time.Instant endedAt,Response response) {
        String evidence() { return "startedAt="+startedAt+", endedAt="+endedAt+", status="+response.statusCode()+", body="+response.asString(); }
    }
}
