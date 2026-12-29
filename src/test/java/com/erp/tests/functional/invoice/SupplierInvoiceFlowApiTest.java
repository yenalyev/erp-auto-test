package com.erp.tests.functional.invoice;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.fixtures.SupplierInvoiceFlowFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.SupplierInvoiceFlowFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Документи постачальника") @Feature("Документообіг накладних")
public class SupplierInvoiceFlowApiTest extends BaseFunctionalTest {
    private SupplierInvoiceFlowFixture d;
    @BeforeMethod(alwaysRun=true) public void arrangeInvoiceFlow() { d=new SupplierInvoiceFlowFixture(testContext,apiExecutor); d.arrange(); }
    @AfterMethod(alwaysRun=true) public void cleanupInvoiceFlow() { if(d!=null) d.cleanup(); }

    @Test @TestCaseId("TC-SIF-API-030")
    @Description("CPMA-1259 AC-02: the same number is valid for different dynamically created suppliers. "
            + "Candidates and suggestions exclude the other supplier's receipt; replaying its real match entry "
            + "is rejected without changing either invoice or receipt. Matching the rightful invoice then covers only its receipt.")
    public void supplierScopesDuplicateNumbersCandidatesAndMatches() {
        long receipt=d.receive(4);
        String number=d.marker()+"-supplier-scope";
        long own=d.create(d.request(number,true,List.of(d.line(4))));
        var candidate=d.candidates(own,d.lineId(own)).getFirst();
        assertThat(number(candidate.get("relocationId"))).isEqualTo(receipt);
        var otherSupplier=d.catalog.createSupplier();
        var duplicate=ok(apiExecutor.executeWithQueryParams(SUPPLIER_INVOICE_DUPLICATE,UserRole.ADMIN,
                Map.of("supplierId",otherSupplier.getId(),"number",number)));
        assertThat(duplicate.jsonPath().getBoolean("exists")).isFalse();
        var request=d.request(number,true,List.of(d.line(4)));
        request.put("supplierId",otherSupplier.getId());
        long other=d.create(request),otherLine=d.lineId(other);
        var ownBefore=d.get(own).jsonPath().getMap("");
        var otherBefore=d.get(other).jsonPath().getMap("");
        var receiptBefore=d.documents(receipt).jsonPath().getMap("");
        assertThat(d.candidates(other,otherLine)).isEmpty();
        var suggestions=ok(d.call(SUPPLIER_INVOICE_SUGGESTIONS,Map.of("supplierId",otherSupplier.getId(),
                "lines",List.of(Map.of("key","scope","kind","RESOURCE","resourceId",d.catalog.resource.getId(),"outstanding",4)))));
        assertThat(suggestions.jsonPath().getList("receipts")).isEmpty();
        assertThat(d.match(other,otherLine,candidate,4).statusCode()).isIn(400,409);
        assertThat(d.get(own).jsonPath().getMap("")).isEqualTo(ownBefore);
        assertThat(d.get(other).jsonPath().getMap("")).isEqualTo(otherBefore);
        assertThat(d.documents(receipt).jsonPath().getMap("")).isEqualTo(receiptBefore);
        ok(d.match(own,d.lineId(own),candidate,4));
        assertThat(d.get(own).jsonPath().getDouble("matched")).isEqualTo(4);
        assertThat(d.documents(receipt).jsonPath().getString("summary.status")).isEqualTo("COVERED");
        assertThat(d.get(other).jsonPath().getMap("")).isEqualTo(otherBefore);
        assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(4);
        assertThat(d.catalog.stock(otherSupplier.getId(),d.catalog.resource.getId())).isZero();
        d.isolation();
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-API-024")
    @Description("AC-11: real multipart request sends equipmentModelName instead of equipmentModelId. GET verifies model, document name, serial and sibling; entered document reuses the normalized name without changing stock.")
    public void newModelPersistsAndExistingNameIsReused() {
        String name=d.marker()+" Прилад Д-120";
        assertThat(d.modelsNamed(name)).isEmpty();
        var line=d.newModelLine(name,2);
        line.put("accResourceId",d.marker()+" бухгалтерська назва");
        line.put("units",List.of(Map.of("serialNumber",d.marker()+"-SN")));
        long id=d.create(d.request(d.marker()+"-model-draft",false,List.of(line,d.line(d.catalog.sibling.getId(),1))));
        var saved=d.get(id);
        assertThat(saved.jsonPath().getString("status")).isEqualTo("DRAFT");
        var model=d.modelsNamed(name);assertThat(model).hasSize(1);
        long modelId=number(model.getFirst().get("id"));
        assertThat(model.getFirst().get("status")).isEqualTo("ACTIVE");
        assertThat(saved.jsonPath().getLong("lines[0].equipmentModelId")).isEqualTo(modelId);
        assertThat(saved.jsonPath().getString("lines[0].itemName")).isEqualTo(name);
        assertThat(saved.jsonPath().getString("lines[0].accResourceId")).isEqualTo(line.get("accResourceId"));
        assertThat(saved.jsonPath().getString("lines[0].units[0].serialNumber")).isEqualTo(d.marker()+"-SN");
        assertThat(saved.jsonPath().getDouble("lines[0].amount")).isEqualTo(2);
        var before=saved.jsonPath().getMap("");
        long second=d.create(d.request(d.marker()+"-model-reuse",true,List.of(d.newModelLine("  "+name.toUpperCase(Locale.ROOT)+"  ",1))));
        assertThat(d.get(second).jsonPath().getString("status")).isEqualTo("ENTERED");
        assertThat(d.get(second).jsonPath().getLong("lines[0].equipmentModelId")).isEqualTo(modelId);
        assertThat(d.modelsNamed(name)).hasSize(1);
        assertThat(d.get(id).jsonPath().getMap("")).isEqualTo(before);
        assertThat(d.get(id).jsonPath().getLong("lines[1].resourceId")).isEqualTo(d.catalog.sibling.getId());
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-API-025")
    @Description("AC-11 catalogue integrity: blank, archived model names and a valid new name followed by an invalid resource are rejected atomically; read back catalogue, invoice registry and control snapshot.")
    public void invalidNewModelRequestsAreAtomic() {
        String archived=d.marker()+" archived model",phantom=d.marker()+" must not exist";
        long control=d.create(d.request(d.marker()+"-archive-control",false,List.of(d.newModelLine(archived,1))));
        long model=number(d.modelsNamed(archived).getFirst().get("id"));
        ok(d.call(EQUIPMENT_MODEL_ARCHIVE,null,model));
        var before=d.get(control).jsonPath().getMap("");var registry=d.invoiceIds();
        var cases=List.of(List.of(d.newModelLine("   ",1)),List.of(d.newModelLine(archived,1)),
                List.of(d.newModelLine(phantom,1),new LinkedHashMap<String,Object>(Map.of("kind","RESOURCE","amount",1))));
        int index=0;
        for(var lines:cases) {
            var r=d.createRaw(d.request(d.marker()+"-invalid-model-"+(index++),false,lines));
            assertThat(r.statusCode()).as(r.asString()).isBetween(400,499);
            assertThat(d.modelsNamed(phantom)).isEmpty();
            assertThat(d.invoiceIds()).containsExactlyInAnyOrderElementsOf(registry);
            assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(before);
        }
        assertThat(d.modelsNamed(archived)).singleElement().satisfies(m-> {
            assertThat(number(m.get("id"))).isEqualTo(model);assertThat(m.get("status")).isEqualTo("ARCHIVED");
        });
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-API-026")
    @Description("AC-11 arrange -> GET full edit snapshot -> change to equipmentModelName -> PUT -> GET. Keep accounting name, IDs, sibling row and stock. Known dev defect: editing UNKNOWN to EQUIPMENT with a new model returns HTTP 500 instead of saving the line; retain the expected 2xx assertion.")
    @SuppressWarnings("unchecked")
    public void editCreatesNewModelWithoutChangingSiblings() {
        var unknown=new LinkedHashMap<String,Object>(Map.of("kind","UNKNOWN","accResourceId",d.marker()+" original","amount",1));
        long id=d.create(d.request(d.marker()+"-model-edit",false,List.of(unknown,d.line(d.catalog.sibling.getId(),2))));
        var before=d.get(id);long lineId=d.lineId(id);var sibling=before.jsonPath().getMap("lines[1]");
        var body=d.editSnapshot(id);var line=((List<Map<String,Object>>)body.get("lines")).getFirst();
        String edited=d.marker()+" edited model";
        line.putAll(d.newModelLine(edited,1));line.put("equipmentModelId",null);
        ok(d.call(SUPPLIER_INVOICE_UPDATE,body,id));
        assertModelLink(id,edited,lineId);
        assertThat(d.get(id).jsonPath().getMap("lines[1]")).isEqualTo(sibling);
        assertThat(d.get(id).jsonPath().getString("lines[0].accResourceId")).isEqualTo(unknown.get("accResourceId"));
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups={"supplier-invoice-new-model","supplier-invoice-model-identify"}) @TestCaseId("TC-SIF-API-029")
    @Description("AC-11 independent identification regression: UNKNOWN original document name -> identify EQUIPMENT with equipmentModelName -> GET. Separate from edit so its known failure cannot prevent identification coverage; verify model, stable row ID, document name and control invoice.")
    public void identifyCreatesNewModelWithoutChangingControlInvoice() {
        long id=d.create(d.request(d.marker()+"-identify-control",false,List.of(d.line(1))));
        var control=d.get(id).jsonPath().getMap("");
        var unknown=new LinkedHashMap<String,Object>(Map.of("kind","UNKNOWN","accResourceId",d.marker()+" original","amount",1));
        long other=d.create(d.request(d.marker()+"-model-identify",false,List.of(unknown)));
        long otherLine=d.lineId(other);String identified=d.marker()+" identified model";
        ok(d.call(SUPPLIER_INVOICE_IDENTIFY,Map.of("kind","EQUIPMENT","equipmentModelName",identified),other,otherLine));
        assertModelLink(other,identified,otherLine);
        assertThat(d.get(other).jsonPath().getString("lines[0].accResourceId")).isEqualTo(unknown.get("accResourceId"));
        assertThat(d.get(id).jsonPath().getMap("")).isEqualTo(control);d.catalog.assertUnchanged();d.isolation();
    }

    private void assertModelLink(long invoice,String name,long lineId) {
        var saved=d.get(invoice);var models=d.modelsNamed(name);assertThat(models).hasSize(1);
        assertThat(models.getFirst().get("status")).isEqualTo("ACTIVE");
        assertThat(saved.jsonPath().getLong("lines[0].equipmentModelId")).isEqualTo(number(models.getFirst().get("id")));
        assertThat(saved.jsonPath().getLong("lines[0].id")).isEqualTo(lineId);
        assertThat(saved.jsonPath().getString("lines[0].kind")).isEqualTo("EQUIPMENT");
        assertThat(saved.jsonPath().getString("lines[0].itemName")).isEqualTo(name);
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-API-027")
    @Description("AC-11: warmed independent clients create independent invoice numbers with one shared new name, then distinct names. Barrier and HTTP start/end timestamps demonstrate client overlap; GET verifies every success and unique model IDs. HTTP overlap does not prove DB transaction overlap.")
    public void concurrentNewModelNamesRemainUniqueAndIsolated() throws Exception {
        long control=d.create(d.request(d.marker()+"-race-control",false,List.of(d.line(1))));
        var before=d.get(control).jsonPath().getMap("");
        var clients=List.of(apiExecutor,new ApiExecutor(new com.erp.api.clients.SessionClient(),authService));
        clients.forEach(c->ok(c.execute(SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,control)));
        String shared=d.marker()+" shared model",a=d.marker()+" independent A",b=d.marker()+" independent B";
        for(var names:List.of(List.of(shared,shared),List.of(a,b))) {
            names.forEach(n->assertThat(d.modelsNamed(n)).isEmpty());
            var payloads=List.of(d.request(d.marker()+"-race-"+UUID.randomUUID(),false,List.of(d.newModelLine(names.get(0),1))),
                    d.request(d.marker()+"-race-"+UUID.randomUUID(),false,List.of(d.newModelLine(names.get(1),2))));
            var barrier=new CyclicBarrier(2);var pool=Executors.newFixedThreadPool(2);
            record Call(long start,long end,Response response) {}
            try {
                var futures=new ArrayList<Future<Call>>();
                for(int i=0;i<2;i++) {
                    final int index=i;
                    futures.add(pool.submit(()-> {
                        barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();
                        var r=clients.get(index).executeSupplierInvoiceCreate(UserRole.ADMIN,payloads.get(index),null);
                        return new Call(start,System.nanoTime(),r);
                    }));
                }
                var calls=new ArrayList<Call>();
                for(var f:futures) {var call=f.get(90,TimeUnit.SECONDS);calls.add(call);
                    if(call.response().statusCode()/100==2) d.track(call.response().jsonPath().getLong("id"));}
                var first=calls.get(0);var second=calls.get(1);
                double overlap=(Math.min(first.end(),second.end())-Math.max(first.start(),second.start()))/1e6;
                Allure.addAttachment("Concurrent invoice model creation","start/end ns: "+first.start()+"/"+first.end()+", "+second.start()+"/"+second.end()+
                        "; overlapMs="+overlap+"\n"+first.response().asString()+"\n"+second.response().asString());
                var modelIds=new ArrayList<Long>();
                for(int i=0;i<2;i++) {
                    long id=ok(calls.get(i).response()).jsonPath().getLong("id");
                    var saved=d.get(id);var models=d.modelsNamed(names.get(i));assertThat(models).hasSize(1);
                    long modelId=number(models.getFirst().get("id"));modelIds.add(modelId);
                    assertThat(saved.jsonPath().getLong("lines[0].equipmentModelId")).isEqualTo(modelId);
                    assertThat(saved.jsonPath().getString("number")).isEqualTo(payloads.get(i).get("number"));
                    assertThat(saved.jsonPath().getDouble("lines[0].amount")).isEqualTo(i+1);
                }
                if(names.get(0).equals(names.get(1))) assertThat(modelIds.get(0)).isEqualTo(modelIds.get(1));
                else assertThat(modelIds.get(0)).isNotEqualTo(modelIds.get(1));
                assertThat(overlap).as("real concurrent HTTP requests").isPositive();
                assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(before);d.catalog.assertUnchanged();d.isolation();
            } finally {pool.shutdownNow();}
        }
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-API-028")
    @Description("AC-11 permission regression: anonymous and an actor scoped only to our dynamically created recipient submit equipmentModelName in multipart create and full edit of a document assigned to another own service. No catalogue or invoice mutation is allowed.")
    @SuppressWarnings("unchecked")
    public void newModelNameCannotBypassInvoicePermissions() {
        long id=d.create(d.request(d.marker()+"-model-access-control",false,List.of(d.line(1))));
        var before=d.get(id).jsonPath().getMap("");var registry=d.invoiceIds();
        d.catalog.bindOwner(getPlaywrightSessionProvider());
        for(var role:List.of(UserRole.ANONYMOUS,UserRole.DYNAMIC_LOCATION_OWNER)) {
            String name=d.marker()+" forbidden "+role;
            var request=d.request(d.marker()+"-forbidden-"+role,false,List.of(d.newModelLine(name,1)));
            var create=apiExecutor.executeSupplierInvoiceCreate(role,request,null);
            Allure.addAttachment("Unauthorized new model create "+role,"application/json",create.asString(),".json");
            if(create.statusCode()/100==2) d.track(create.jsonPath().getLong("id"));
            assertThat(create.statusCode()).isIn(401,403,404);
            var edit=d.editSnapshot(id);var line=((List<Map<String,Object>>)edit.get("lines")).getFirst();
            line.putAll(d.newModelLine(name,1));line.put("resourceId",null);line.put("equipmentModelId",null);
            var update=apiExecutor.execute(SUPPLIER_INVOICE_UPDATE,role,edit,id);
            assertThat(update.statusCode()).isIn(401,403,404);
            assertThat(d.modelsNamed(name)).isEmpty();
            assertThat(d.invoiceIds()).containsExactlyInAnyOrderElementsOf(registry);
            assertThat(d.get(id).jsonPath().getMap("")).isEqualTo(before);
        }
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-fields") @TestCaseId("TC-SIF-API-016")
    @Description("AC-09: real multipart create with document fields; repeated GET verifies leading zeroes, Unicode and decimal price without changing catalogue units or stock.")
    public void documentFieldsAndDecimalPricePersistWithoutChangingCatalogue() {
        var line=d.line(2.5);
        line.putAll(Map.of("nomenclatureCode","00070196896","documentUnit","ящ.","grade","ІІ / А",
                "unitPrice",new java.math.BigDecimal("1057800.50")));
        long id=d.create(d.request(d.marker()+"-fields",false,List.of(line,d.line(d.catalog.sibling.getId(),1))));
        var saved=d.get(id);
        assertThat(saved.jsonPath().getString("lines[0].nomenclatureCode")).isEqualTo("00070196896");
        assertThat(saved.jsonPath().getString("lines[0].documentUnit")).isEqualTo("ящ.");
        assertThat(saved.jsonPath().getString("lines[0].grade")).isEqualTo("ІІ / А");
        assertThat(saved.jsonPath().getDouble("lines[0].unitPrice")).isEqualTo(1057800.50);
        assertThat(saved.jsonPath().getLong("lines[1].resourceId")).isEqualTo(d.catalog.sibling.getId());
        for(String field:List.of("nomenclatureCode","documentUnit","grade","unitPrice"))
            assertThat((Object)saved.jsonPath().get("lines[1]."+field)).as("control row %s",field).isNull();
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-fields") @TestCaseId("TC-SIF-API-017")
    @Description("AC-10, 2026-12-14: real multipart client payload uses manualSum=99.99, amount=2 and unitPrice=10.25. Repeated GET must return both manualSum and effective sum=99.99 with sibling isolation.")
    public void manualSumIsPersistedInsteadOfRecalculated() {
        long control=d.create(d.request(d.marker()+"-sum-control",false,List.of(d.line(1))));
        var before=d.get(control).jsonPath().getMap("");
        var line=d.line(2);line.putAll(Map.of("unitPrice",new java.math.BigDecimal("10.25"),"manualSum",new java.math.BigDecimal("99.99")));
        long id=d.create(d.request(d.marker()+"-manual-sum",false,List.of(line)));
        var saved=d.get(id);
        assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(before);
        d.catalog.assertUnchanged();d.isolation();
        assertThat(saved.jsonPath().getDouble("lines[0].amount")).isEqualTo(2);
        assertThat(saved.jsonPath().getDouble("lines[0].unitPrice")).isEqualTo(10.25);
        assertThat(saved.jsonPath().getDouble("lines[0].sum")).as("manually entered sum must persist independently of amount × price").isEqualTo(99.99);
        assertThat(saved.jsonPath().getDouble("lines[0].manualSum")).isEqualTo(99.99);
    }

    @Test(groups={"supplier-invoice-manual-sum","supplier-invoice-manual-sum-edit"}) @TestCaseId("TC-SIF-API-021")
    @Description("AC-10.1/4/5: multipart create with manualSum and null price; GET snapshot -> PUT quantity only -> GET -> first price -> changed price. Every replay preserves the manualSum read from storage.")
    public void manualSumWithoutPriceSurvivesCreateAndFullEdit() {
        long control=d.create(d.request(d.marker()+"-manual-control",false,List.of(d.line(1))));
        var before=d.get(control).jsonPath().getMap("");
        var line=d.line(2);line.put("manualSum",99.99);line.put("unitPrice",null);
        long id=d.create(d.request(d.marker()+"-no-price",false,List.of(line,d.line(d.catalog.sibling.getId(),1))));
        var sibling=d.get(id).jsonPath().getMap("lines[1]");
        assertManualMoney(id,null);
        d.editFirstLine(id,Map.of("amount",3));assertManualMoney(id,null);
        d.editFirstLine(id,Map.of("unitPrice",10.25));assertManualMoney(id,10.25);
        d.editFirstLine(id,Map.of("amount",4,"unitPrice",5));assertManualMoney(id,5.0);
        assertThat(d.get(id).jsonPath().getDouble("lines[0].amount")).isEqualTo(4);
        assertThat(d.get(id).jsonPath().getMap("lines[1]")).isEqualTo(sibling);
        assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(before);
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups={"supplier-invoice-manual-sum","supplier-invoice-manual-sum-edit"}) @TestCaseId("TC-SIF-API-022")
    @Description("AC-10.2/3/4: UI-shaped create without manualSum, then full snapshot PUT amount=3, manualSum=99.99, then amount=4/price=5; repeat GET after each step.")
    public void automaticSumUpdatesUntilManualOverrideIsSaved() {
        var line=d.line(2);line.put("unitPrice",10.25);
        long id=d.create(d.request(d.marker()+"-auto",false,List.of(line,d.line(d.catalog.sibling.getId(),1))));
        var sibling=d.get(id).jsonPath().getMap("lines[1]");
        assertAutomaticMoney(id,20.50);
        d.editFirstLine(id,Map.of("amount",3));assertAutomaticMoney(id,30.75);
        d.editFirstLine(id,Map.of("manualSum",99.99));assertManualMoney(id,10.25);
        d.editFirstLine(id,Map.of("amount",4,"unitPrice",5));assertManualMoney(id,5.0);
        assertThat(d.get(id).jsonPath().getDouble("lines[0].amount")).isEqualTo(4);
        assertThat(d.get(id).jsonPath().getMap("lines[1]")).isEqualTo(sibling);
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-manual-sum") @TestCaseId("TC-SIF-API-023")
    @Description("AC-10 edit: matched invoice without price -> reopen -> actual positions payload id/kind/amount/manualSum=99.99 and sibling snapshot. Assert sum, nullable price, exact matches, receipt coverage and stock.")
    public void positionsManualSumWithoutPricePreservesCoverageAndSibling() {
        long control=d.create(d.request(d.marker()+"-positions-control",false,List.of(d.line(1))));
        var controlBefore=d.get(control).jsonPath().getMap("");
        long receipt=d.receive(4);
        var request=d.request(d.marker()+"-positions-manual",true,List.of(d.line(2),d.line(2)));
        request.put("sourceRelocationId",receipt);long id=d.create(request);
        ok(d.call(SUPPLIER_INVOICE_REOPEN,Map.of("reason",d.marker()+" manual sum"),id));
        var before=d.get(id);var matches=before.jsonPath().getList("lines[0].matches");
        var sibling=before.jsonPath().getMap("lines[1]");
        var edits=new ArrayList<Map<String,Object>>();
        for(var source:before.jsonPath().<Map<String,Object>>getList("lines")) {
            var edit=new LinkedHashMap<String,Object>();
            for(String key:List.of("id","kind","amount","nomenclatureCode","documentUnit","grade","manualSum")) edit.put(key,source.get(key));
            edits.add(edit);
        }
        edits.getFirst().put("manualSum",99.99);
        ok(d.call(SUPPLIER_INVOICE_POSITIONS,Map.of("version",before.jsonPath().getLong("version"),"lines",edits),id));
        assertManualMoney(id,null);var saved=d.get(id);
        assertThat(saved.jsonPath().getList("lines[0].matches")).isEqualTo(matches);
        assertThat(saved.jsonPath().getMap("lines[1]")).isEqualTo(sibling);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(4);
        assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(4);
        assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(controlBefore);d.isolation();
    }

    @Step("GET verifies persisted manual sum=99.99 and expected nullable price")
    private void assertManualMoney(long id,Double price) {
        var saved=d.get(id);
        assertThat(saved.jsonPath().getDouble("lines[0].sum")).isEqualTo(99.99);
        assertThat(saved.jsonPath().getDouble("lines[0].manualSum")).isEqualTo(99.99);
        if(price==null) assertThat((Object)saved.jsonPath().get("lines[0].unitPrice")).isNull();
        else assertThat(saved.jsonPath().getDouble("lines[0].unitPrice")).isEqualTo(price);
    }
    @Step("GET verifies automatic sum and absence of manual override")
    private void assertAutomaticMoney(long id,double sum) {
        var saved=d.get(id);
        assertThat(saved.jsonPath().getDouble("lines[0].sum")).isEqualTo(sum);
        assertThat((Object)saved.jsonPath().get("lines[0].manualSum")).isNull();
    }

    @Test(groups="supplier-invoice-fields") @TestCaseId("TC-SIF-API-018")
    @Description("AC-09: arrange matched receipt, reopen, replay actual UI positions snapshot id/kind/amount with edited metadata. Repeated GET checks exact matches, receipt coverage, stock and sibling invoice.")
    public void editingDocumentFieldsPreservesMatchedReceiptAndSibling() {
        long control=d.create(d.request(d.marker()+"-edit-control",false,List.of(d.line(1))));
        var controlBefore=d.get(control).jsonPath().getMap("");
        long receipt=d.receive(4);
        var line=d.line(4);line.putAll(Map.of("nomenclatureCode","0001","documentUnit","шт","grade","ІІ","unitPrice",10));
        var body=d.request(d.marker()+"-edit-fields",true,List.of(line));body.put("sourceRelocationId",receipt);
        long id=d.create(body);ok(d.call(SUPPLIER_INVOICE_REOPEN,Map.of("reason",d.marker()+" уточнити реквізити"),id));
        var before=d.get(id);var matches=before.jsonPath().getList("lines[0].matches");
        ok(d.call(SUPPLIER_INVOICE_POSITIONS,Map.of("version",before.jsonPath().getLong("version"),"lines",List.of(
                Map.of("id",d.lineId(id),"kind","RESOURCE","amount",4,"nomenclatureCode","0002","documentUnit","ящ.","grade",""))),id));
        var saved=d.get(id);
        assertThat(saved.jsonPath().getString("lines[0].nomenclatureCode")).isEqualTo("0002");
        assertThat(saved.jsonPath().getString("lines[0].documentUnit")).isEqualTo("ящ.");
        assertThat(saved.jsonPath().getString("lines[0].grade")).isNull();
        assertThat(saved.jsonPath().getDouble("lines[0].unitPrice")).isEqualTo(10);
        assertThat(saved.jsonPath().getList("lines[0].matches")).isEqualTo(matches);
        assertThat(saved.jsonPath().getDouble("matched")).isEqualTo(4);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(4);
        assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(4);
        assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(controlBefore);d.isolation();
    }

    @Test(groups="supplier-invoice-fields") @TestCaseId("TC-SIF-API-019")
    public void optionalDocumentFieldsAndZeroPriceRemainValid() {
        var zero=d.line(d.catalog.sibling.getId(),1);zero.put("unitPrice",0);
        long id=d.create(d.request(d.marker()+"-optional",false,List.of(d.line(1),zero)));
        var saved=d.get(id);
        for(String field:List.of("nomenclatureCode","documentUnit","grade","unitPrice"))
            assertThat((Object)saved.jsonPath().get("lines[0]."+field)).as("optional %s",field).isNull();
        assertThat(saved.jsonPath().getDouble("lines[1].unitPrice")).isZero();
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-fields") @TestCaseId("TC-SIF-API-020")
    @Description("AC-09/10 isolation regression: two warm clients start from the same saved version. Conflicting metadata and manualSum edits must have one winner and one 409; the winner's code and sum must not mix. Independent invoice edits must both persist. HTTP overlap does not establish DB transaction overlap.")
    public void concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices() throws Exception {
        long receipt=d.receive(2);
        var firstBody=d.request(d.marker()+"-edit-race-a",true,List.of(d.line(1)));firstBody.put("sourceRelocationId",receipt);
        var secondBody=d.request(d.marker()+"-edit-race-b",true,List.of(d.line(1)));secondBody.put("sourceRelocationId",receipt);
        long first=d.create(firstBody),second=d.create(secondBody);
        for(long id:List.of(first,second)) ok(d.call(SUPPLIER_INVOICE_REOPEN,Map.of("reason",d.marker()+" concurrent metadata"),id));
        var controlBefore=d.get(second).jsonPath().getMap("");
        var clients=List.of(apiExecutor,new ApiExecutor(new com.erp.api.clients.SessionClient(),authService));
        clients.forEach(c->ok(c.execute(SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,first)));
        long version=d.get(first).jsonPath().getLong("version"),line=d.lineId(first);
        var bodies=List.of(documentEdit(version,line,"RACE-A"),documentEdit(version,line,"RACE-B"));
        var conflict=raceDocumentEdits(clients,List.of(first,first),bodies);
        assertThat(conflict.stream().filter(r->r.statusCode()/100==2).count()).isEqualTo(1);
        assertThat(conflict.stream().filter(r->r.statusCode()/100!=2).map(Response::statusCode).toList()).containsExactly(409);
        int winner=conflict.getFirst().statusCode()/100==2?0:1;
        assertThat(d.get(first).jsonPath().getString("lines[0].nomenclatureCode")).isEqualTo(winner==0?"RACE-A":"RACE-B");
        assertThat(d.get(first).jsonPath().getDouble("lines[0].sum")).isEqualTo(winner==0?99.99:88.88);
        assertThat(d.get(first).jsonPath().getDouble("lines[0].manualSum")).isEqualTo(winner==0?99.99:88.88);
        assertThat(d.get(second).jsonPath().getMap("")).isEqualTo(controlBefore);
        var compatible=List.of(documentEdit(d.get(first).jsonPath().getLong("version"),line,"OWN-A"),
                documentEdit(d.get(second).jsonPath().getLong("version"),d.lineId(second),"OWN-B"));
        raceDocumentEdits(clients,List.of(first,second),compatible).forEach(SupplierInvoiceFlowFixture::ok);
        assertThat(d.get(first).jsonPath().getString("lines[0].nomenclatureCode")).isEqualTo("OWN-A");
        assertThat(d.get(second).jsonPath().getString("lines[0].nomenclatureCode")).isEqualTo("OWN-B");
        assertThat(d.get(first).jsonPath().getDouble("lines[0].sum")).isEqualTo(99.99);
        assertThat(d.get(second).jsonPath().getDouble("lines[0].sum")).isEqualTo(88.88);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(2);
        assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(2);d.isolation();
    }
    private Map<String,Object> documentEdit(long version,long line,String code) {
        return Map.of("version",version,"lines",List.of(Map.of("id",line,"kind","RESOURCE","amount",1,
                "nomenclatureCode",code,"documentUnit","шт","grade","І","manualSum",code.endsWith("A")?99.99:88.88)));
    }
    private List<Response> raceDocumentEdits(List<ApiExecutor> clients,List<Long> ids,List<Map<String,Object>> bodies) throws Exception {
        var barrier=new CyclicBarrier(2);var pool=Executors.newFixedThreadPool(2);
        record TimedEdit(long start,long end,Response response) {}
        try {
            List<Future<TimedEdit>> futures=new ArrayList<>();
            for(int i=0;i<2;i++) { final int index=i;futures.add(pool.submit(()-> {
                barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();
                var response=clients.get(index).execute(SUPPLIER_INVOICE_POSITIONS,UserRole.ADMIN,bodies.get(index),ids.get(index));
                return new TimedEdit(start,System.nanoTime(),response);
            })); }
            var left=futures.get(0).get(60,TimeUnit.SECONDS);var right=futures.get(1).get(60,TimeUnit.SECONDS);
            long overlap=Math.min(left.end(),right.end())-Math.max(left.start(),right.start());
            Allure.addAttachment("Concurrent document edits","left="+left.start()+".."+left.end()+"; right="+right.start()+".."+right.end()+
                    "; overlapNanos="+overlap+"\nleft="+left.response().asString()+"\nright="+right.response().asString());
            assertThat(overlap).as("client HTTP requests overlap").isPositive();
            return List.of(left.response(),right.response());
        } finally { pool.shutdownNow(); }
    }

    @Test(groups="supplier-invoice-adjacent") @TestCaseId("TC-SIF-API-001")
    @Description("Real receive multipart: supplierInvoice.lines and items.invoiceLineIndex=0; GET invoice and receipt coverage after atomic save.")
    public void goodsAndInvoiceAreSavedTogether() {
        var line=d.line(4); line.put("accResourceId",d.catalog.resource.getName());
        var r=ok(d.receiveRaw(4,d.receiptInvoice(d.marker()+"-together",List.of(line)),null,0,0));
        Long invoice=r.jsonPath().getLong("supplierInvoiceId"); assertThat(invoice).isNotNull();
        assertThat(d.get(invoice).jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(d.get(invoice).jsonPath().getDouble("lines[0].matched")).isEqualTo(4);
        assertThat(d.get(invoice).jsonPath().getString("lines[0].accResourceId")).isEqualTo(d.catalog.resource.getName());
        assertThat(d.documents(r.jsonPath().getLong("id")).jsonPath().getString("summary.status")).isEqualTo("COVERED");
        assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(4); d.isolation();
    }
    @Test @TestCaseId("TC-SIF-API-002")
    public void invoiceFromReceiptClosesBothImmediately() {
        long receipt=d.receive(4); var body=d.request(d.marker()+"-after",true,List.of(d.line(4)));
        body.put("sourceRelocationId",receipt); long id=d.create(body);
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(d.get(id).jsonPath().getLong("sourceReceipt.relocationId")).isEqualTo(receipt);
        assertThat(d.documents(receipt).jsonPath().getString("summary.status")).isEqualTo("COVERED"); d.isolation();
    }
    @Test(groups="supplier-invoice-adjacent") @TestCaseId("TC-SIF-API-003")
    public void draftIsReadBackAndCoversReceiptsOnDifferentDays() {
        long id=d.create(d.request(d.marker()+"-before",false,List.of(d.line(8))));
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("DRAFT");
        long line=d.lineId(id); ok(d.call(SUPPLIER_INVOICE_ENTER,null,id));
        var first=ok(d.receiveRaw(3,Map.of("invoiceId",id),line,null,1));
        var partial=d.get(id); assertThat(partial.jsonPath().getString("status")).isEqualTo("ENTERED");
        assertThat(partial.jsonPath().getDouble("lines[0].matched")).isEqualTo(3);
        assertThat(d.documents(first.jsonPath().getLong("id")).jsonPath().getString("summary.status")).isEqualTo("COVERED");
        ok(d.receiveRaw(5,Map.of("invoiceId",id),line,null,0));
        var closed=d.get(id); assertThat(closed.jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(closed.jsonPath().getDouble("matched")).isEqualTo(8);
        assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(8); d.isolation();
    }
    @Test @TestCaseId("TC-SIF-API-004")
    public void duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice() {
        String number=d.marker()+"-duplicate"; var body=d.request(number,false,List.of(d.line(2)));
        body.put("documentDate",java.time.LocalDate.parse(d.today).minusDays(3).toString());
        long id=d.create(body); var before=d.get(id).jsonPath().getMap(""); long receipt=d.receive(2);
        var duplicate=apiExecutor.executeWithQueryParams(SUPPLIER_INVOICE_DUPLICATE,UserRole.ADMIN,Map.of("supplierId",d.supplier(),"number",number));
        assertThat(ok(duplicate).jsonPath().getBoolean("exists")).isTrue();
        var other=d.request(number,true,List.of(d.line(2))); other.put("sourceRelocationId",receipt);
        assertThat(d.createRaw(other).statusCode()).isIn(400,409);
        assertThat(d.get(id).jsonPath().getMap("")).isEqualTo(before);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isZero(); d.isolation();
    }
    @Test @TestCaseId("TC-SIF-API-005")
    public void unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability() {
        long receipt=d.receive(4); String name="Оригінальна назва № "+d.marker();
        long id=d.create(d.request(d.marker()+"-unknown",true,List.of(new LinkedHashMap<>(Map.of("kind","UNKNOWN","accResourceId",name,"amount",4)))));
        long line=d.lineId(id);
        assertThat(d.get(id).jsonPath().getString("lines[0].itemName")).isEqualTo(name);
        assertThat(d.get(id).jsonPath().getList("review.attention.kind")).contains("NEEDS_IDENTIFICATION");
        ok(d.call(SUPPLIER_INVOICE_IDENTIFY,Map.of("kind","RESOURCE","resourceId",d.catalog.resource.getId()),id,line));
        assertThat(d.get(id).jsonPath().getString("lines[0].accResourceId")).isEqualTo(name);
        var candidate=d.candidates(id,line).getFirst(); ok(d.match(id,line,candidate,2));
        var saved=d.get(id); assertThat(saved.jsonPath().getDouble("lines[0].matched")).isEqualTo(2);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(2);
        long match=saved.jsonPath().getLong("lines[0].matches[0].id"); ok(d.call(SUPPLIER_INVOICE_UNLINK,null,id,match));
        assertThat(d.get(id).jsonPath().getDouble("lines[0].matched")).isZero();
        assertThat(((Number)d.candidates(id,line).getFirst().get("available")).doubleValue()).isEqualTo(4);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isZero(); d.isolation();
        assertThat(ok(d.call(SUPPLIER_INVOICE_HISTORY,null,id)).jsonPath().getList("action")).contains("MATCH_REMOVED");
    }
    @Test @TestCaseId("TC-SIF-API-006")
    public void receiptAndInvoiceCloseIndependently() {
        long receipt=d.receive(3); var body=d.request(d.marker()+"-separate",true,List.of(d.line(5)));
        body.put("sourceRelocationId",receipt); long id=d.create(body);
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("ENTERED");
        assertThat(d.get(id).jsonPath().getDouble("matched")).isEqualTo(3);
        assertThat(d.documents(receipt).jsonPath().getString("summary.status")).isEqualTo("COVERED");
        assertThat(d.call(SUPPLIER_INVOICE_CLOSE,null,id).statusCode()).isIn(400,409);
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("ENTERED"); d.isolation();
    }
    @Test(groups="supplier-invoice-adjacent") @TestCaseId("TC-SIF-API-007")
    @Description("Keep retained line IDs and amounts exactly as UI positions payload; delete one matched line, add unknown; check released amount and unchanged retained match.")
    public void reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory() {
        long receipt=d.receive(5);
        long id=d.create(d.request(d.marker()+"-positions",true,List.of(d.line(2),d.line(3))));
        var lines=d.lines(id); long a=number(lines.get(0).get("id")), b=number(lines.get(1).get("id"));
        ok(d.match(id,a,d.candidates(id,a).getFirst(),2)); ok(d.match(id,b,d.candidates(id,b).getFirst(),3));
        ok(d.call(SUPPLIER_INVOICE_CLOSE,null,id));
        String reason=d.marker()+" виправити рядок"; ok(d.call(SUPPLIER_INVOICE_REOPEN,Map.of("reason",reason),id));
        var before=d.get(id); var retained=stableMatches(before,"lines[1].matches");
        ok(d.call(SUPPLIER_INVOICE_POSITIONS,Map.of("version",before.jsonPath().getLong("version"),"lines",List.of(
                Map.of("id",b,"kind","RESOURCE","amount",3),Map.of("kind","UNKNOWN","accResourceId",d.marker()+" added","amount",1))),id));
        var after=d.get(id); assertThat(stableMatches(after,"lines[0].matches")).isEqualTo(retained);
        // receiptCovered is a projection of the whole receipt, so it must fall from 5 to 3 on the retained match too.
        assertThat(after.jsonPath().getDouble("lines[0].matches[0].receiptCovered")).isEqualTo(3);
        assertThat(after.jsonPath().getDouble("matched")).isEqualTo(3);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(3);
        var history=ok(d.call(SUPPLIER_INVOICE_HISTORY,null,id));
        assertThat(history.jsonPath().getList("action")).contains("REOPENED","LINE_ADDED","LINE_REMOVED");
        assertThat(history.jsonPath().getString("find { it.action == 'LINE_REMOVED' }.details.released")).isEqualTo("2");
        assertThat(history.asString()).contains(reason); d.isolation();
    }
    @Test(groups="supplier-invoice-adjacent") @TestCaseId("TC-SIF-API-008")
    public void anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt() {
        long receipt=d.receive(2); long id=d.create(d.request(d.marker()+"-access",false,List.of(d.line(2))));
        assertThat(apiExecutor.execute(SUPPLIER_INVOICE_GET,UserRole.ANONYMOUS,null,id).statusCode()).isIn(401,403);
        d.catalog.bindOwner(getPlaywrightSessionProvider());
        // Actor is scoped to the freshly created recipient; supplier documents still require document permissions.
        var before=d.get(id).jsonPath().getMap("");
        var edit=d.editSnapshot(id);
        @SuppressWarnings("unchecked") var lines=(List<Map<String,Object>>)edit.get("lines");
        lines.getFirst().put("manualSum",99.99);
        assertThat(apiExecutor.execute(SUPPLIER_INVOICE_UPDATE,UserRole.ANONYMOUS,edit,id).statusCode()).isIn(401,403);
        assertThat(apiExecutor.execute(SUPPLIER_INVOICE_UPDATE,UserRole.DYNAMIC_LOCATION_OWNER,edit,id).statusCode()).isIn(403,404);
        assertThat(apiExecutor.execute(SUPPLIER_INVOICE_CANCEL,UserRole.DYNAMIC_LOCATION_OWNER,null,id).statusCode()).isIn(403,404);
        assertThat(d.get(id).jsonPath().getMap("")).isEqualTo(before);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isZero();
    }
    @Test @TestCaseId("TC-SIF-API-009")
    public void concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity() throws Exception {
        long receipt=d.receive(5); long first=d.create(d.request(d.marker()+"-race-a",true,List.of(d.line(5))));
        long second=d.create(d.request(d.marker()+"-race-b",true,List.of(d.line(5))));
        long a=d.lineId(first),b=d.lineId(second); var candidate=d.candidates(first,a).getFirst();
        var clients=List.of(apiExecutor,new ApiExecutor(new com.erp.api.clients.SessionClient(),authService));
        clients.forEach(c->ok(c.execute(SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,first)));
        var conflict=race(clients,first,a,second,b,candidate,4,4);
        assertThat(conflict.stream().filter(r->r.statusCode()/100==2).count()).isEqualTo(1);
        assertThat(conflict.stream().filter(r->r.statusCode()/100!=2).map(Response::statusCode).toList()).allMatch(s->s==400||s==409);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(4);
        for(long id:List.of(first,second)) {
            var saved=d.get(id); List<Integer> mids=saved.jsonPath().getList("lines[0].matches.id");
            for(Number mid:mids) ok(d.call(SUPPLIER_INVOICE_UNLINK,null,id,mid.longValue()));
        }
        var compatible=race(clients,first,a,second,b,candidate,2,3); compatible.forEach(SupplierInvoiceFlowFixture::ok);
        assertThat(d.get(first).jsonPath().getDouble("matched")).isEqualTo(2);
        assertThat(d.get(second).jsonPath().getDouble("matched")).isEqualTo(3);
        assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(5);
        assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(5); d.isolation();
    }
    private List<Response> race(List<ApiExecutor> clients,long first,long a,long second,long b,
                                 Map<String,Object> candidate,double x,double y) throws Exception {
        var barrier=new CyclicBarrier(2); var pool=Executors.newFixedThreadPool(2);
        var ids=List.of(first,second);var lines=List.of(a,b);var amounts=List.of(x,y);
        // Both bodies are built from the same saved candidate before launching either request.
        var payloads=amounts.stream().map(n->d.matchBody(candidate,n)).toList();
        record Timed(long start,long end,Response response) {}
        try {
            List<Future<Timed>> calls=new ArrayList<>();
            for(int i=0;i<2;i++) { final int index=i; calls.add(pool.submit(()-> {
                barrier.await(15,TimeUnit.SECONDS); long start=System.nanoTime();
                var r=clients.get(index).execute(SUPPLIER_INVOICE_MATCH,UserRole.ADMIN,payloads.get(index),ids.get(index),lines.get(index));
                return new Timed(start,System.nanoTime(),r);
            })); }
            var left=calls.get(0).get(60,TimeUnit.SECONDS);var right=calls.get(1).get(60,TimeUnit.SECONDS);
            double overlap=(Math.min(left.end,right.end)-Math.max(left.start,right.start))/1e6;
            Allure.addAttachment("Concurrent invoice matches","overlapMs="+overlap+"; client timing, DB overlap unproven\n"+
                    left.response.asString()+"\n"+right.response.asString());
            assertThat(overlap).isPositive(); return List.of(left.response,right.response);
        } finally { pool.shutdownNow(); }
    }

    @Test @TestCaseId("TC-SIF-API-010")
    public void equipmentSerialAndAccountingNamePersistWithInvoice() {
        String serial=d.marker()+"-SN-1",name=d.marker()+" прилад";
        var unit=new LinkedHashMap<String,Object>(Map.of("name",name,"categoryId",d.category(),
                "serialNumber",serial,"inventoryNumber",d.marker()+"-INV-1","provider","VOLUNTEER","invoiceLineIndex",0,
                "accResourceId",name));
        var invoice=d.receiptInvoice(d.marker()+"-equipment",List.of(Map.of("kind","UNKNOWN","accResourceId",name,
                "amount",1,"units",List.of(Map.of("serialNumber",serial)))));
        var response=d.equipmentReceipt(List.of(unit),List.of(),invoice);
        long id=response.jsonPath().getLong("supplierInvoiceId"),eid=response.jsonPath().getLong("equipments[0].id");
        var saved=d.get(id);
        assertThat(saved.jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(saved.jsonPath().getString("lines[0].kind")).isEqualTo("EQUIPMENT");
        assertThat(saved.jsonPath().getString("lines[0].accResourceId")).isEqualTo(name);
        assertThat(saved.jsonPath().getLong("lines[0].units[0].matchedEquipmentId")).isEqualTo(eid);
        assertThat(saved.jsonPath().getLong("lines[0].matches[0].equipmentId")).isEqualTo(eid);
        long receipt=saved.jsonPath().getLong("lines[0].matches[0].relocationId");
        assertThat(d.documents(receipt).jsonPath().getString("summary.status")).isEqualTo("COVERED"); d.isolation();
    }
    @Test(groups="supplier-invoice-kits") @TestCaseId("TC-SIF-API-011")
    @Description("Receive kit against version 1; publish version 2 with additional part; version-1 kit remains incomplete until its original pending part arrives, then closes without needing version-2 additions.")
    public void kitUsesReceivedTemplateVersionAndClosesAfterLatePart() {
        var parts=List.of(specPart(1,"Модуль"),specPart(2,"Блок живлення"));
        var template=d.template(Map.of("name",d.marker()+" комплект","items",parts));
        long tid=template.jsonPath().getLong("id"),version=template.jsonPath().getLong("version");
        var card=new LinkedHashMap<String,Object>(Map.of("specificationId",tid,"specificationVersion",version,
                "templateAction","KEEP","provider","VOLUNTEER","kits",List.of(kit())));
        var line=Map.<String,Object>of("kind","EQUIPMENT","equipmentModelId",template.jsonPath().getLong("equipmentModelId"),
                "accResourceId",d.marker()+" комплект","amount",1,"units",List.of(Map.of("serialNumber",d.marker()+"-KIT")));
        var received=d.equipmentReceipt(List.of(),List.of(card),d.receiptInvoice(d.marker()+"-kit",List.of(line)));
        long id=received.jsonPath().getLong("supplierInvoiceId"),kit=received.jsonPath().getLong("kits[0].id");
        long pending=received.jsonPath().getLong("kits[0].pendingParts[0].id");
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("ENTERED");
        assertThat(d.get(id).jsonPath().getList("review.attention.kind")).contains("KIT_INCOMPLETE");
        long receipt=d.get(id).jsonPath().getLong("lines[0].matches[0].relocationId");
        assertThat(d.documents(receipt).jsonPath().getLong("lines[0].kit.templateVersion")).isEqualTo(version);
        d.template(Map.of("id",tid,"name",d.marker()+" комплект","items",List.of(parts.get(0),parts.get(1),specPart(3,"Новий модуль"))));
        var complete=ok(d.call(KIT_RECEIVE_PENDING_PART,Map.of("serialNumber",d.marker()+"-PSU"),kit,pending));
        d.trackKitParts(complete.jsonPath().getMap(""));
        assertThat(complete.jsonPath().getBoolean("complete")).isTrue();
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(d.documents(receipt).jsonPath().getLong("lines[0].kit.templateVersion")).isEqualTo(version);
        assertThat(ok(d.call(SUPPLIER_INVOICE_HISTORY,null,id)).jsonPath().getList("action")).contains("PART_RECEIVED");d.isolation();
    }
    @Test(groups="supplier-invoice-kits") @TestCaseId("TC-SIF-API-012")
    @Description("AC-05. KEEP без specificationId з накладною, модуль received=true, блок живлення received=false. "
            +"Відомий дефект dev 2026-12-18 — HTTP 400 на parts[1].received. Очікуємо успішне приймання "
            +"та відкриту накладну до отримання блока в той самий комплект.")
    public void kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart() {
        var saved=receiveAgreedKit(List.of("Блок живлення"));
        long pending=saved.pending().get("Блок живлення");
        var request=Map.of("serialNumber",d.marker()+"-PSU");
        Allure.step("Анонімне приймання відхилено без зміни комплекту та накладної",()-> {
            var denied=apiExecutor.execute(KIT_RECEIVE_PENDING_PART,UserRole.ANONYMOUS,request,saved.kit(),pending);
            trackLateParts(denied);
            assertThat(denied.statusCode()).isIn(401,403);
            verifyAgreedKit(saved,Map.of(),List.of("Блок живлення"));
        });
        Allure.step("Прийняти очікувану складову та перечитати той самий комплект",()-> {
            var complete=d.call(KIT_RECEIVE_PENDING_PART,request,saved.kit(),pending);
            trackLateParts(complete);
            assertThat(ok(complete).jsonPath().getLong("id")).isEqualTo(saved.kit());
            verifyAgreedKit(saved,Map.of("Блок живлення",request.get("serialNumber")),List.of());
        });
    }

    private record AgreedKit(long invoice,long kit,long module,Map<String,Long> pending) {}

    @Step("Прийняти без шаблону модуль і зафіксувати очікувані складові {roles}")
    private AgreedKit receiveAgreedKit(List<String> roles) {
        var card=Map.<String,Object>of("name",d.marker()+" без шаблону","templateAction","KEEP","provider","VOLUNTEER","kits",List.of(kitWithPending(roles)));
        var line=Map.<String,Object>of("kind","UNKNOWN","accResourceId",d.marker()+" без шаблону","amount",1,
                "units",List.of(Map.of("serialNumber",d.marker()+"-KIT")));
        var received=d.equipmentReceipt(List.of(),List.of(card),d.receiptInvoice(d.marker()+"-no-template",List.of(line)));
        long id=received.jsonPath().getLong("supplierInvoiceId"),kit=received.jsonPath().getLong("kits[0].id");
        var snapshot=ok(d.call(EQUIPMENT_KIT_GET_BY_ID,null,kit)).jsonPath();
        var pending=new LinkedHashMap<String,Long>();
        for(var part:snapshot.<Map<String,Object>>getList("pendingParts")) {
            String role=(String)part.get("role");
            assertThat(part.get("name")).isEqualTo(d.marker()+" "+role);
            assertThat(part.get("receivedEquipmentId")).isNull();
            assertThat(pending.put(role,number(part.get("id")))).isNull();
        }
        assertThat(pending.keySet()).containsExactlyInAnyOrderElementsOf(roles);
        var saved=new AgreedKit(id,kit,snapshot.getLong("outOfSpecificationEquipment[0].id"),pending);
        verifyAgreedKit(saved,Map.of(),roles);
        return saved;
    }

    @Step("GET комплекту та накладної. Перевірити ролі, серійні номери, прив’язку і повноту")
    private void verifyAgreedKit(AgreedKit saved,Map<String,String> late,List<String> missing) {
        var kit=ok(d.call(EQUIPMENT_KIT_GET_BY_ID,null,saved.kit())).jsonPath();
        assertThat(kit.getLong("id")).isEqualTo(saved.kit());
        assertThat(kit.getMap("specification")).isNull();
        assertThat(kit.getBoolean("complete")).isEqualTo(missing.isEmpty());
        assertThat(kit.getList("items")).isEmpty();
        var expected=new LinkedHashMap<>(late);
        expected.put("Модуль",d.marker()+"-MODULE");
        var units=kit.<Map<String,Object>>getList("outOfSpecificationEquipment");
        assertThat(units).extracting(u->u.get("kitItemName")).containsExactlyInAnyOrderElementsOf(expected.keySet());
        assertThat(units).extracting(u->u.get("id")).doesNotHaveDuplicates();
        for(var unit:units) {
            String role=(String)unit.get("kitItemName");
            assertThat(unit.get("serialNumber")).isEqualTo(expected.get(role));
            if("Модуль".equals(role)) assertThat(number(unit.get("id"))).isEqualTo(saved.module());
        }
        var invoice=d.get(saved.invoice()).jsonPath();
        assertThat(invoice.getList("lines[0].matches.equipmentId",Long.class)).containsExactly(saved.kit());
        assertThat(invoice.getString("status")).isEqualTo(missing.isEmpty()?"CLOSED":"ENTERED");
        if(missing.isEmpty()) assertThat(invoice.getList("review.incompleteKits")).isEmpty();
        else {
            assertThat(invoice.getList("review.incompleteKits.kitId",Long.class)).containsExactly(saved.kit());
            assertThat(invoice.getList("review.incompleteKits[0].missingParts",String.class))
                    .containsExactlyInAnyOrderElementsOf(missing);
        }
        d.isolation();
    }

    private void trackLateParts(Response response) {
        if(response.statusCode()/100==2) d.trackKitParts(response.jsonPath().getMap(""));
    }

    @Test(groups={"supplier-invoice-kits","supplier-invoice-kit-race"}) @TestCaseId("TC-SIF-API-031")
    @Description("KEEP без шаблону, одна прийнята й три очікувані складові. Два POST за одним pendingPartId, "
            +"потім два POST за різними pendingPartId того самого комплекту.")
    public void concurrentLatePartsPreserveAgreedKit() throws Exception {
        var saved=receiveAgreedKit(List.of("Блок живлення","Кабель","Антена"));
        var clients=List.of(apiExecutor,new ApiExecutor(new com.erp.api.clients.SessionClient(),authService));
        for(var client:clients) ok(client.execute(EQUIPMENT_KIT_GET_BY_ID,UserRole.ADMIN,null,saved.kit()));
        long psu=saved.pending().get("Блок живлення");
        var conflict=raceParts(clients,saved.kit(),psu,psu,"PSU-A","PSU-B");
        assertThat(conflict).filteredOn(c->c.response().statusCode()/100==2).hasSize(1);
        assertThat(conflict).filteredOn(c->c.response().statusCode()/100!=2).singleElement()
                .satisfies(c->assertThat(c.response().statusCode()).isIn(400,409));
        String winner=conflict.stream().filter(c->c.response().statusCode()/100==2).findFirst().orElseThrow().serial();
        verifyAgreedKit(saved,Map.of("Блок живлення",winner),List.of("Кабель","Антена"));
        var compatible=raceParts(clients,saved.kit(),saved.pending().get("Кабель"),saved.pending().get("Антена"),"CABLE","ANT");
        compatible.forEach(c->ok(c.response()));
        verifyAgreedKit(saved,Map.of("Блок живлення",winner,"Кабель",d.marker()+"-CABLE","Антена",d.marker()+"-ANT"),List.of());
    }

    private record PartCall(String serial,long start,long end,Response response) {}

    @Step("Паралельне приймання складових {left} і {right} комплекту {kit}")
    private List<PartCall> raceParts(List<ApiExecutor> clients,long kit,long left,long right,String a,String b) throws Exception {
        var barrier=new CyclicBarrier(2);
        var ids=List.of(left,right);
        var bodies=List.of(a,b).stream().map(s->Map.of("serialNumber",d.marker()+"-"+s)).toList();
        var calls=new ArrayList<PartCall>();
        try(var pool=Executors.newFixedThreadPool(2)) {
            var tasks=new ArrayList<Callable<PartCall>>();
            for(int i=0;i<2;i++) {
                int index=i;
                tasks.add(()-> {
                    barrier.await(15,TimeUnit.SECONDS);
                    long start=System.nanoTime();
                    var r=clients.get(index).execute(KIT_RECEIVE_PENDING_PART,UserRole.ADMIN,bodies.get(index),kit,ids.get(index));
                    return new PartCall(bodies.get(index).get("serialNumber"),start,System.nanoTime(),r);
                });
            }
            var results=pool.invokeAll(tasks,60,TimeUnit.SECONDS);
            for(var result:results) if(result.state()==Future.State.SUCCESS) {
                var call=result.get();
                trackLateParts(call.response());
                calls.add(call);
            }
            for(var result:results) result.get();
        }
        long overlap=Math.min(calls.getFirst().end(),calls.getLast().end())-Math.max(calls.getFirst().start(),calls.getLast().start());
        var timing=new StringBuilder("overlapNs="+overlap);
        for(var call:calls) timing.append("\n").append(call.serial()).append(" startNs=").append(call.start())
                .append(" endNs=").append(call.end()).append(" HTTP ").append(call.response().statusCode());
        Allure.addAttachment("Kit part requests",timing.toString());
        assertThat(overlap).as("Перекриття запитів на клієнті, нс").isPositive();
        return calls;
    }
    private Map<String,Object> specPart(int position,String role) {
        return Map.of("position",position,"quantity",1,"itemType","EQUIPMENT","itemScope","ASSET", "name",role,
                "itemFilter",Map.of("type","EQUIPMENT"),"defaultName",d.marker()+" "+role);
    }
    @Test @TestCaseId("TC-SIF-API-013")
    public void concurrentDuplicateCreationHasOnePersistedInvoice() throws Exception {
        long receipt=d.receive(2);
        var request=d.request(d.marker()+"-duplicate-race",true,List.of(d.line(2)));request.put("sourceRelocationId",receipt);
        byte[] workbook = d.catalog.workbook(false, false);
        var clients=List.of(apiExecutor,new ApiExecutor(new com.erp.api.clients.SessionClient(),authService));
        clients.forEach(c->ok(c.executeWithQueryParams(SUPPLIER_INVOICE_DUPLICATE,UserRole.ADMIN,Map.of("supplierId",d.supplier(),"number",request.get("number")))));
        var barrier=new CyclicBarrier(2);var pool=Executors.newFixedThreadPool(2);
        record Call(long start,long end,Response r) {}
        try {
            var calls=new ArrayList<Future<Call>>();
            for(var c:clients) calls.add(pool.submit(()-> {
                barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();
                var r=c.executeSupplierInvoiceCreate(UserRole.ADMIN,request,workbook);return new Call(start,System.nanoTime(),r);
            }));
            var a=calls.get(0).get(60,TimeUnit.SECONDS);var b=calls.get(1).get(60,TimeUnit.SECONDS);
            var responses=List.of(a.r,b.r);
            responses.stream().filter(r->r.statusCode()/100==2).forEach(r->d.track(r.jsonPath().getLong("id")));
            double overlap=(Math.min(a.end,b.end)-Math.max(a.start,b.start))/1e6;
            Allure.addAttachment("Duplicate creation race","overlapMs="+overlap+"\n"+a.r.asString()+"\n"+b.r.asString());
            assertThat(overlap).isPositive();
            assertThat(responses.stream().filter(r->r.statusCode()/100==2).count()).isEqualTo(1);
            assertThat(responses.stream().filter(r->r.statusCode()/100!=2).map(Response::statusCode).toList()).allMatch(s->s==400||s==409);
            var registry=ok(apiExecutor.executeWithQueryParams(SUPPLIER_INVOICE_LIST,UserRole.ADMIN,Map.of("supplierIds",d.supplier())));
            assertThat(registry.jsonPath().getList("content")).hasSize(1);
            long id=registry.jsonPath().getLong("content[0].id");
            assertThat(d.get(id).jsonPath().getDouble("matched")).isEqualTo(2);
            assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(2);d.isolation();
        } finally {pool.shutdownNow();}
    }
    @Test @TestCaseId("TC-SIF-API-014")
    public void serialSelectsOnlyTheRequestedPreviouslyReceivedUnit() {
        String name=d.marker()+" модель";
        var units=d.equipmentReceipt(List.of(
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-A","provider","VOLUNTEER"),
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-B","provider","VOLUNTEER")),List.of(),null);
        long first=units.jsonPath().getLong("equipments[0].id"),second=units.jsonPath().getLong("equipments[1].id");
        var models=ok(apiExecutor.executeWithQueryParams(EQUIPMENT_MODELS_GET_PAGE,UserRole.ADMIN,Map.of("modelName",name)));
        long model=models.jsonPath().getLong("content[0].id");
        var suggested=ok(d.call(SUPPLIER_INVOICE_SUGGESTIONS,Map.of("supplierId",d.supplier(),"lines",List.of(
                Map.of("key","x","kind","EQUIPMENT","equipmentModelId",model,"outstanding",1,
                        "units",List.of(Map.of("serialNumber",d.marker()+"-B")))))));
        assertThat(suggested.jsonPath().getList("receipts.entries.flatten().findAll { it.basis == 'SERIAL' }.equipmentId",Long.class)).contains(second);
        long receipt=new com.erp.fixtures.EquipmentFixture(testContext,apiExecutor).findEquipmentReceiveRelocationId(UserRole.ADMIN,d.recipient(),second);
        var request=d.request(d.marker()+"-serial-match",true,List.of(Map.of("kind","EQUIPMENT","equipmentModelId",model,
                "amount",1,"units",List.of(Map.of("serialNumber",d.marker()+"-B")))));request.put("sourceRelocationId",receipt);
        long id=d.create(request);var saved=d.get(id);
        assertThat(saved.jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(saved.jsonPath().getList("lines[0].matches.equipmentId",Long.class)).containsExactly(second);
        var docs=d.documents(receipt);
        assertThat(docs.jsonPath().getDouble("lines.find { it.equipmentId == "+first+" }.covered")).isZero();
        assertThat(docs.jsonPath().getDouble("lines.find { it.equipmentId == "+second+" }.covered")).isEqualTo(1);d.isolation();
    }
    @Test @TestCaseId("TC-SIF-API-015")
    @Description("AC-02: два прийняті прилади однієї моделі, рядок накладної на один без serial/inventory. Жодна одиниця не є однозначною: до підтвердження користувачем matched=0. Код auto-matcher обирає перший MODEL-збіг; перевіряємо погоджену поведінку на dev.")
    public void ambiguousEquipmentRequiresUserConfirmationBeforeMatching() {
        String name=d.marker()+" ambiguous model";
        var received=d.equipmentReceipt(List.of(
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-ONE","provider","VOLUNTEER"),
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-TWO","provider","VOLUNTEER")),List.of(),null);
        long second=received.jsonPath().getLong("equipments[1].id");
        long receipt=new com.erp.fixtures.EquipmentFixture(testContext,apiExecutor).findEquipmentReceiveRelocationId(UserRole.ADMIN,d.recipient(),second);
        long model=ok(apiExecutor.executeWithQueryParams(EQUIPMENT_MODELS_GET_PAGE,UserRole.ADMIN,Map.of("modelName",name))).jsonPath().getLong("content[0].id");
        var request=d.request(d.marker()+"-ambiguous",true,List.of(Map.of("kind","EQUIPMENT","equipmentModelId",model,"amount",1)));
        request.put("sourceRelocationId",receipt);long id=d.create(request);
        var saved=d.get(id);
        assertThat(saved.jsonPath().getDouble("matched")).as("Ambiguous model-only candidates require explicit selection").isZero();
        assertThat(saved.jsonPath().getString("status")).isEqualTo("ENTERED");
        var candidate=d.candidates(id,d.lineId(id)).stream().filter(c->number(c.get("equipmentId"))==second).findFirst().orElseThrow();
        ok(d.match(id,d.lineId(id),candidate,1));
        assertThat(d.get(id).jsonPath().getList("lines[0].matches.equipmentId",Long.class)).containsExactly(second);d.isolation();
    }
    private Map<String,Object> kit() {
        return kitWithPending(List.of("Блок живлення"));
    }
    private Map<String,Object> kitWithPending(List<String> roles) {
        var parts=new ArrayList<Map<String,Object>>();
        parts.add(Map.of("role","Модуль","name",d.marker()+" Модуль","categoryId",d.category(),"quantity",1,
                "inventoryNumbers",List.of(),"serialNumbers",List.of(d.marker()+"-MODULE"),"received",true));
        for(String role:roles) parts.add(Map.of("role",role,"name",d.marker()+" "+role,"categoryId",d.category(),"quantity",1,
                "inventoryNumbers",List.of(),"serialNumbers",List.of(),"received",false));
        return Map.of("serialNumber",d.marker()+"-KIT","invoiceLineIndex",0,"parts",parts);
    }
    private static List<Map<String,Object>> stableMatches(Response response,String path) {
        return response.jsonPath().<Map<String,Object>>getList(path).stream().map(match-> {
            var stable=new LinkedHashMap<>(match);stable.remove("receiptCovered");return (Map<String,Object>)stable;
        }).toList();
    }
}
