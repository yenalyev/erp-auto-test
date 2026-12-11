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

    @Test @TestCaseId("TC-SIF-API-001")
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
    @Test @TestCaseId("TC-SIF-API-003")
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
    @Test @TestCaseId("TC-SIF-API-007")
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
    @Test @TestCaseId("TC-SIF-API-008")
    public void anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt() {
        long receipt=d.receive(2); long id=d.create(d.request(d.marker()+"-access",false,List.of(d.line(2))));
        assertThat(apiExecutor.execute(SUPPLIER_INVOICE_GET,UserRole.ANONYMOUS,null,id).statusCode()).isIn(401,403);
        d.catalog.bindOwner(getPlaywrightSessionProvider());
        // Actor is scoped to the freshly created recipient; supplier documents still require document permissions.
        var before=d.get(id).jsonPath().getMap("");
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
                "serialNumber",serial,"inventoryNumber",d.marker()+"-INV-1","provider","FUND","invoiceLineIndex",0,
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
    @Test @TestCaseId("TC-SIF-API-011")
    @Description("Receive kit against version 1; publish version 2 with additional part; version-1 kit remains incomplete until its original pending part arrives, then closes without needing version-2 additions.")
    public void kitUsesReceivedTemplateVersionAndClosesAfterLatePart() {
        var parts=List.of(specPart(1,"Модуль"),specPart(2,"Блок живлення"));
        var template=d.template(Map.of("name",d.marker()+" комплект","items",parts));
        long tid=template.jsonPath().getLong("id"),version=template.jsonPath().getLong("version");
        var card=new LinkedHashMap<String,Object>(Map.of("specificationId",tid,"specificationVersion",version,
                "templateAction","KEEP","provider","FUND","kits",List.of(kit())));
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
    @Test @TestCaseId("TC-SIF-API-012")
    @Description("AC-05: комплект без шаблону використовує погоджений склад і приймає пізнішу складову. Відомий дефект dev 2026-12-08: receive повертає 400, бо очікування складової дозволено лише із шаблоном. Очікується успішне приймання.")
    public void kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart() {
        var card=Map.<String,Object>of("name",d.marker()+" без шаблону","templateAction","KEEP","provider","FUND","kits",List.of(kit()));
        var line=Map.<String,Object>of("kind","UNKNOWN","accResourceId",d.marker()+" без шаблону","amount",1,
                "units",List.of(Map.of("serialNumber",d.marker()+"-KIT")));
        var received=d.equipmentReceipt(List.of(),List.of(card),d.receiptInvoice(d.marker()+"-no-template",List.of(line)));
        long id=received.jsonPath().getLong("supplierInvoiceId"),kit=received.jsonPath().getLong("kits[0].id");
        long pending=received.jsonPath().getLong("kits[0].pendingParts[0].id");
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("ENTERED");
        var complete=ok(d.call(KIT_RECEIVE_PENDING_PART,Map.of("serialNumber",d.marker()+"-PSU"),kit,pending));
        d.trackKitParts(complete.jsonPath().getMap(""));
        assertThat(complete.jsonPath().getBoolean("complete")).isTrue();
        assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("CLOSED");d.isolation();
    }
    private Map<String,Object> specPart(int position,String role) {
        return Map.of("position",position,"quantity",1,"itemType","EQUIPMENT","itemScope","ASSET", "name",role,
                "itemFilter",Map.of("type","EQUIPMENT"),"defaultName",d.marker()+" "+role);
    }
    @Test @TestCaseId("TC-SIF-API-013")
    public void concurrentDuplicateCreationHasOnePersistedInvoice() throws Exception {
        long receipt=d.receive(2);
        var request=d.request(d.marker()+"-duplicate-race",true,List.of(d.line(2)));request.put("sourceRelocationId",receipt);
        var clients=List.of(apiExecutor,new ApiExecutor(new com.erp.api.clients.SessionClient(),authService));
        clients.forEach(c->ok(c.executeWithQueryParams(SUPPLIER_INVOICE_DUPLICATE,UserRole.ADMIN,Map.of("supplierId",d.supplier(),"number",request.get("number")))));
        var barrier=new CyclicBarrier(2);var pool=Executors.newFixedThreadPool(2);
        record Call(long start,long end,Response r) {}
        try {
            var calls=new ArrayList<Future<Call>>();
            for(var c:clients) calls.add(pool.submit(()-> {
                barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();
                var r=c.executeSupplierInvoiceCreate(UserRole.ADMIN,request,null);return new Call(start,System.nanoTime(),r);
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
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-A","provider","FUND"),
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-B","provider","FUND")),List.of(),null);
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
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-ONE","provider","FUND"),
                Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-TWO","provider","FUND")),List.of(),null);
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
        return Map.of("serialNumber",d.marker()+"-KIT","invoiceLineIndex",0,"parts",List.of(
                Map.of("role","Модуль","name",d.marker()+" Модуль","categoryId",d.category(),"quantity",1,
                        "inventoryNumbers",List.of(),"serialNumbers",List.of(d.marker()+"-MODULE"),"received",true),
                Map.of("role","Блок живлення","name",d.marker()+" Блок живлення","categoryId",d.category(),"quantity",1,
                        "inventoryNumbers",List.of(),"serialNumbers",List.of(),"received",false)));
    }
    private static List<Map<String,Object>> stableMatches(Response response,String path) {
        return response.jsonPath().<Map<String,Object>>getList(path).stream().map(match-> {
            var stable=new LinkedHashMap<>(match);stable.remove("receiptCovered");return (Map<String,Object>)stable;
        }).toList();
    }
}
