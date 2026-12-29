package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.RelocationResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.*;
import io.restassured.response.Response;
import java.time.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Owns the supplier, recipient, resources, receipts and invoices; no configured location IDs. */
public class SupplierInvoiceFlowFixture {
    public final InvoiceImportFixture catalog;
    private final ApiExecutor api;
    private final StorageFixture services;
    private final Set<Long> invoices = new LinkedHashSet<>();
    private final Set<Long> equipmentIds = new LinkedHashSet<>(), kitIds = new LinkedHashSet<>(), templateIds = new LinkedHashSet<>();
    private Long category;
    public Long service;
    public final String today = LocalDate.now(ZoneId.of("Europe/Kyiv")).toString();
    public SupplierInvoiceFlowFixture(TestContext context, ApiExecutor api) {
        this.api=api; catalog=new InvoiceImportFixture(context,api); services=new StorageFixture(context,api);
    }
    @Step("Arrange: isolated supplier, recipient, service, control resource")
    public void arrange() {
        catalog.arrange();
        service=services.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(catalog.marker+"-service"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS).features(Set.of(LocationFeature.SERVICE)).build()).getId();
    }
    public long supplier() { return catalog.control.getId(); }
    public long recipient() { return catalog.recipient.getId(); }
    public String marker() { return catalog.marker; }
    public Map<String,Object> line(double amount) { return line(catalog.resource.getId(),amount); }
    public Map<String,Object> line(long resource,double amount) {
        return new LinkedHashMap<>(Map.of("kind","RESOURCE","resourceId",resource,"amount",amount));
    }
    public Map<String,Object> newModelLine(String name,double amount) {
        return new LinkedHashMap<>(Map.of("kind","EQUIPMENT","equipmentModelName",name,"amount",amount));
    }
    @Step("GET equipment models by exact name, including archived records")
    public List<Map<String,Object>> modelsNamed(String name) {
        return models(name,null).stream().filter(m->m.get("name").toString().trim().equalsIgnoreCase(name.trim())).toList();
    }
    private List<Map<String,Object>> models(String name,String status) {
        var query=new LinkedHashMap<String,Object>(Map.of("modelName",name,"size",100));
        if(status!=null) query.put("status",status);
        var response=ok(api.executeWithQueryParams(EQUIPMENT_MODELS_GET_PAGE,UserRole.ADMIN,query));
        evidence("Equipment model catalogue readback",response);
        return response.jsonPath().getList("content");
    }
    @Step("GET invoice registry for the isolated supplier")
    public List<Long> invoiceIds() {
        return ok(api.executeWithQueryParams(SUPPLIER_INVOICE_LIST,UserRole.ADMIN,
                Map.of("supplierIds",supplier(),"size",100))).jsonPath().getList("content.id",Long.class);
    }
    public Map<String,Object> request(String number,boolean enter,List<Map<String,Object>> lines) {
        return new LinkedHashMap<>(Map.of("supplierId",supplier(),"number",number,"documentDate",today,
                "serviceIds",List.of(service),"enter",enter,"lines",lines));
    }
    public Map<String,Object> receiptInvoice(String number,List<Map<String,Object>> lines) {
        return new LinkedHashMap<>(Map.of("number",number,"documentDate",today,"serviceIds",List.of(service),"lines",lines));
    }
    public void track(long id) { invoices.add(id); }
    public long category() {
        if(category==null) category=ok(call(EQUIPMENT_CATEGORY_POST_CREATE,
                com.erp.models.request.EquipmentCategoryRequest.builder().name(marker()+" category").build())).jsonPath().getLong("id");
        return category;
    }
    public void trackEquipment(long id) { equipmentIds.add(id); }
    public byte[] equipmentWorkbook(String name) {
        return equipmentWorkbook(name, List.of(marker()+"-S1",marker()+"-S2"));
    }
    public byte[] equipmentWorkbook(String name, List<String> serials) {
        try(var book=new org.apache.poi.xssf.usermodel.XSSFWorkbook();var out=new java.io.ByteArrayOutputStream()) {
            var sheet=book.createSheet();
            String[][] rows={{"Постачальник",catalog.control.getName()},{"№ накладної",marker()+"-ui-equipment"},
                    {"Дата",LocalDate.parse(today).format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"))},
                    {"Назва в накладній","Кількість","Серійні номери","Категорія","Без серійного номера"},
                    {name,Integer.toString(serials.size()),String.join("; ",serials),marker()+" category",""}};
            for(int i=0;i<rows.length;i++) {var row=sheet.createRow(i);for(int j=0;j<rows[i].length;j++) row.createCell(j).setCellValue(rows[i][j]);}
            book.write(out);return out.toByteArray();
        } catch(java.io.IOException e) {throw new java.io.UncheckedIOException(e);}
    }
    public Response template(Map<String,Object> request) {
        var saved=ok(call(KIT_SPECIFICATION_CREATE_VERSION,request)); templateIds.add(saved.jsonPath().getLong("id")); return saved;
    }
    public void trackTemplate(long id) { templateIds.add(id); }
    public Response equipmentReceipt(List<Map<String,Object>> items,List<Map<String,Object>> kits,Map<String,Object> invoice) {
        var body=new LinkedHashMap<String,Object>(Map.of("storageId",recipient(),"senderStorageId",supplier(),
                "invoiceNumber",marker()+"-equipment","items",items,"kits",kits));
        if(invoice!=null) body.put("supplierInvoice",invoice);
        var r = invoice == null ? api.executeEquipmentReceipt(body, UserRole.ADMIN)
                : api.executeEquipmentReceipt(body, UserRole.ADMIN, catalog.workbook(false, false));
        evidence("Equipment receipt",r);
        trackEquipmentReceipt(r);
        return ok(r);
    }
    /** Register UI and raw responses before assertions, including unexpectedly accepted negative requests. */
    public void trackEquipmentReceipt(Response r) {
        if(r.statusCode()/100==2) {
            Long id=r.jsonPath().getObject("supplierInvoiceId",Long.class);if(id!=null) track(id);
            List<Map<String,Object>> units=r.jsonPath().getList("equipments");
            units.forEach(unit->trackEquipment(number(unit.get("id"))));
            for(var kit:r.jsonPath().<Map<String,Object>>getList("kits")) {
                long kitId=number(kit.get("id"));kitIds.add(kitId);trackEquipment(kitId);
                trackKitParts(kit);
            }
        }
    }
    @SuppressWarnings("unchecked")
    public void trackKitParts(Map<String,Object> kit) {
        for(var item:(List<Map<String,Object>>)kit.get("items"))
            for(var unit:(List<Map<String,Object>>)item.get("equipment")) trackEquipment(number(unit.get("id")));
        for(var unit:(List<Map<String,Object>>)kit.getOrDefault("outOfSpecificationEquipment",List.of()))
            trackEquipment(number(unit.get("id")));
    }
    @Step("Create supplier invoice and register its ID before assertions")
    public Response createRaw(Map<String,Object> request) {
        var r=api.executeSupplierInvoiceCreate(UserRole.ADMIN, request, catalog.workbook(false, false));
        if(r.statusCode()/100==2) track(r.jsonPath().getLong("id"));
        evidence("Create invoice",r); return r;
    }
    public long create(Map<String,Object> request) { return ok(createRaw(request)).jsonPath().getLong("id"); }
    @Step("Receive resource with the real multipart payload and optional invoice reference")
    public Response receiveRaw(double amount,Map<String,Object> invoice,Long lineId,Integer index,int daysAgo) {
        var item=RelocationDataFactory.usageForExternalBatch(catalog.resource.getId(),amount,
                marker()+"-"+UUID.randomUUID(),false).toBuilder().invoiceLineId(lineId).invoiceLineIndex(index).build();
        var body=RelocationDataFactory.buildReceiveRequest(supplier(),recipient(),List.of(item),marker())
                .toBuilder().date(LocalDate.parse(today).minusDays(daysAgo)).supplierInvoice(invoice).build();
        var r = invoice == null || invoice.containsKey("invoiceId")
                ? api.executeRelocationReceive(body, UserRole.ADMIN)
                : api.executeReceiptDocuments(null, recipient(), body, UserRole.ADMIN,
                        List.of(new com.erp.api.clients.SessionClient.UploadFile("invoice.xlsx",
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                                catalog.workbook(false, false))), false);
        if(r.statusCode()/100==2) {
            catalog.trackRelocation(r.jsonPath().getLong("id"));
            Long invoiceId=r.jsonPath().getObject("supplierInvoiceId",Long.class); if(invoiceId!=null) track(invoiceId);
        }
        evidence("Receive resource",r); return r;
    }
    public long receive(double amount) { return ok(receiveRaw(amount,null,null,null,0)).jsonPath().getLong("id"); }
    public Response get(long id) { return ok(call(SUPPLIER_INVOICE_GET,null,id)); }
    @Step("Restore full editable invoice snapshot from GET, retaining manual sum and nullable price")
    public Map<String,Object> editSnapshot(long id) {
        var saved=get(id);
        var body=request(saved.jsonPath().getString("number"),false,new ArrayList<>());
        body.put("documentDate",saved.jsonPath().getString("documentDate"));
        body.put("comment",saved.jsonPath().get("comment"));
        body.put("version",saved.jsonPath().getLong("version"));
        body.put("sourceRelocationId",null);
        var lines=new ArrayList<Map<String,Object>>();
        for(var source:saved.jsonPath().<Map<String,Object>>getList("lines")) {
            var line=new LinkedHashMap<String,Object>();
            for(String key:List.of("id","kind","resourceId","equipmentModelId","accResourceId","amount",
                    "unitPrice","manualSum","nomenclatureCode","documentUnit","grade")) line.put(key,source.get(key));
            var units=new ArrayList<Map<String,Object>>();
            for(var unit:(List<?>)source.get("units")) {
                var values=(Map<?,?>)unit;var numbers=new LinkedHashMap<String,Object>();
                numbers.put("serialNumber",values.get("serialNumber"));numbers.put("inventoryNumber",values.get("inventoryNumber"));
                units.add(numbers);
            }
            line.put("units",units);lines.add(line);
        }
        body.put("lines",lines);return body;
    }
    @SuppressWarnings("unchecked")
    @Step("Edit invoice using the full UI-shaped snapshot and verify accepted response")
    public void editFirstLine(long id,Map<String,Object> patch) {
        var body=editSnapshot(id);
        ((List<Map<String,Object>>)body.get("lines")).getFirst().putAll(patch);
        ok(call(SUPPLIER_INVOICE_UPDATE,body,id));
    }
    public Response documents(long id) { return ok(call(SUPPLIER_RECEIPT_DOCUMENTS,null,id)); }
    public Response call(ApiEndpointDefinition endpoint,Object body,Object... ids) {
        var r=api.execute(endpoint,UserRole.ADMIN,body,ids); evidence(endpoint.name(),r); return r;
    }
    public List<Map<String,Object>> lines(long id) { return get(id).jsonPath().getList("lines"); }
    public long lineId(long id) { return number(lines(id).getFirst().get("id")); }
    public List<Map<String,Object>> candidates(long id,long line) {
        return ok(call(SUPPLIER_INVOICE_CANDIDATES,null,id,line)).jsonPath().getList("");
    }
    public Map<String,Object> entry(Map<String,Object> candidate,double amount) {
        var body=new LinkedHashMap<String,Object>();
        for(String key:List.of("relocationId","batchId","equipmentId"))
            if(candidate.get(key)!=null) body.put(key,candidate.get(key));
        body.put("amount",amount); return body;
    }
    public Response match(long id,long line,Map<String,Object> candidate,double amount) {
        return call(SUPPLIER_INVOICE_MATCH,matchBody(candidate,amount),id,line);
    }
    public Map<String,Object> matchBody(Map<String,Object> candidate,double amount) {
        var body=new LinkedHashMap<String,Object>();body.put("matches",List.of(entry(candidate,amount)));
        body.put("accResourceId",null);body.put("enter",false);return body;
    }
    @Step("GET isolation: sibling resource and supplier stock remain zero")
    public void isolation() {
        assertThat(catalog.stock(recipient(),catalog.sibling.getId())).isZero();
        assertThat(catalog.stock(supplier(),catalog.resource.getId())).isZero();
    }
    public static long number(Object value) { return ((Number)value).longValue(); }
    public static Response ok(Response r) {
        assertThat(r.statusCode()).as("Response: %s",r.asString()).isBetween(200,299); return r;
    }
    private static void evidence(String name,Response r) { Allure.addAttachment(name,"application/json",r.asString(),".json"); }
    @Step("Cleanup: cancel tracked invoices, delete owned receipts, archive resources and locations; GET readback")
    public void cleanup() {
        var errors=new ArrayList<Throwable>();
        // Also discover an accepted UI save or concurrent response if its callback failed before registration.
        attempt(errors,()-> {
            if(catalog.control==null) return;
            var r=ok(api.executeWithQueryParams(SUPPLIER_INVOICE_LIST,UserRole.ADMIN,
                    Map.of("supplierIds",supplier(),"size",100)));
            for(var row:r.jsonPath().<Map<String,Object>>getList("content")) {
                assertThat(row.get("number").toString()).startsWith(marker()); track(number(row.get("id")));
            }
        });
        for(long id:invoices) attempt(errors,()-> {
            String status=get(id).jsonPath().getString("status");
            if("DRAFT".equals(status)) {
                ok(call(SUPPLIER_INVOICE_DELETE,null,id));
                assertThat(call(SUPPLIER_INVOICE_GET,null,id).statusCode()).isEqualTo(404);
            } else {
                if("CLOSED".equals(status)) ok(call(SUPPLIER_INVOICE_REOPEN,Map.of("reason",marker()+" cleanup"),id));
                if(!"CANCELLED".equals(status)) ok(call(SUPPLIER_INVOICE_CANCEL,null,id));
                var saved=get(id); assertThat(saved.jsonPath().getString("status")).isEqualTo("CANCELLED");
                assertThat(saved.jsonPath().getDouble("matched")).isZero();
            }
        });
        // Discover only receipts on our unique recipient and only equipment created by this scenario.
        if(!equipmentIds.isEmpty()) attempt(errors,()-> {
            var rows=ok(api.executeWithQueryParams(RELOCATION_GET_PAGE,UserRole.ADMIN,Map.of("receiverIds",recipient(),"size",100)))
                    .jsonPath().<Map<String,Object>>getList("content");
            for(var row:rows) catalog.trackRelocation(number(row.get("id")));
        });
        for(long id:kitIds) attempt(errors,()-> ok(call(EQUIPMENT_KIT_UNGROUP,Map.of("resources",List.of()),id)));
        for(long id:equipmentIds) attempt(errors,()-> {
            var r=call(EQUIPMENT_GET_BY_ID,null,id);
            if(r.statusCode()==404) return;
            if("ASSIGNED".equals(ok(r).jsonPath().getString("status")))
                ok(call(EQUIPMENT_PUT_ASSIGNMENT_RETURN,Map.of("note",marker()+" cleanup"),id));
            if(!"RETIRED".equals(ok(r).jsonPath().getString("status")))
                ok(call(EQUIPMENT_PUT_STATUS,Map.of("status","RETIRED","comment",marker()+" cleanup"),id));
        });
        attempt(errors,catalog::cleanup);
        for(long id:equipmentIds) attempt(errors,()-> assertThat(call(EQUIPMENT_GET_BY_ID,null,id).statusCode()).isEqualTo(404));
        for(long id:templateIds) attempt(errors,()-> ok(call(KIT_SPECIFICATION_ARCHIVE,Map.of("id",id))));
        attempt(errors,()-> {
            var rows=models(marker(),"ACTIVE");
            for(var model:rows) {
                assertThat(model.get("name").toString().toLowerCase(Locale.ROOT)).startsWith(marker().toLowerCase(Locale.ROOT));
                long id=number(model.get("id"));
                ok(call(EQUIPMENT_MODEL_ARCHIVE,null,id));
                assertThat(models(model.get("name").toString(),"ARCHIVED"))
                        .anySatisfy(saved-> {
                            assertThat(number(saved.get("id"))).isEqualTo(id);
                            assertThat(saved.get("status")).isEqualTo("ARCHIVED");
                        });
            }
        });
        if(category!=null) attempt(errors,()-> ok(call(EQUIPMENT_CATEGORY_DELETE,null,category)));
        attempt(errors,()-> services.deactivateTrackedStorages(UserRole.ADMIN));
        if(service!=null) attempt(errors,()-> assertThat(services.getById(UserRole.ADMIN,service).getActive()).isFalse());
        Allure.addAttachment("Supplier flow cleanup","invoices="+invoices+"; service="+service+"; errors="+errors.size());
        if(!errors.isEmpty()) { var e=new AssertionError("Supplier invoice cleanup failed"); errors.forEach(e::addSuppressed); throw e; }
    }
    private static void attempt(List<Throwable> errors,Runnable action) { try { action.run(); } catch(Throwable e) { errors.add(e); } }
}
