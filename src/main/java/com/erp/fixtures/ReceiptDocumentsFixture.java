package com.erp.fixtures;

import com.erp.utils.config.ConfigProvider;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient.UploadFile;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.*;
import io.restassured.response.Response;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own hierarchy and resource; scoped discovery also catches partially committed uploads. */
public class ReceiptDocumentsFixture {
    public final String marker="receipt-doc-"+UUID.randomUUID().toString().substring(0,8);
    public final StorageFixture storages;
    private final ApiExecutor api;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations=new ArrayList<>();
    private final Set<Long> receipts=Collections.synchronizedSet(new LinkedHashSet<>());
    public StorageResponse parent,recipient,control,supplier;
    public ResourceResponse resource;
    public ReceiptDocumentsFixture(TestContext context,ApiExecutor api) {
        this.api=api;storages=new StorageFixture(context,api);
        resources=new ResourceFixture(context,api);inventory=new InventoryFixture(context,api);
    }
    @Step("Arrange own receipt hierarchy, supplier and resource")
    public void prepare() {
        assertThat("dev".equals(System.getProperty("env", "dev")) || ConfigProvider.isIsolatedLocalWorker())
                .as("Fixture requires dev or an isolated local worker").isTrue();
        parent=own(storages.createRootStorage(marker+"-root"));
        recipient=own(storages.createChildStorage(parent.getId(),marker+"-recipient"));
        control=own(storages.createChildStorage(parent.getId(),marker+"-control"));
        supplier=own(storages.createExternalChildStorage(parent.getId(),marker+"-supplier"));
        resources.fetchSharedUnit(1);resources.fetchSharedResourceCategory();
        resource=resources.createUniqueResource(marker);
        Allure.addAttachment("Owned receipt IDs",locations.stream().map(StorageResponse::getId).toList().toString());
    }
    private StorageResponse own(StorageResponse s) { locations.add(s);return s; }
    public Object body() { return RelocationDataFactory.buildReceiveRequest(supplier.getId(),recipient.getId(),
            resource.getId(),1,marker+"-"+UUID.randomUUID()).toBuilder().description(marker).build(); }
    @Step("Receipt multipart request + files, id={id}")
    public Response save(Long id,Object body,List<UploadFile> files) { return save(api,id,body,files,false); }
    public Response save(ApiExecutor client,Long id,Object body,List<UploadFile> files,boolean legacy) {
        var r=client.executeReceiptDocuments(id,recipient.getId(),body,UserRole.ADMIN,files,legacy);
        if(r.statusCode()>=200 && r.statusCode()<300) receipts.add(r.jsonPath().getLong("id"));
        Allure.addAttachment("Receipt save result",r.statusCode()+"\n"+r.asString());return r;
    }
    public long create(List<UploadFile> files) {
        var r=save(null,body(),files);ok(r);return r.jsonPath().getLong("id");
    }
    public static Response ok(Response r) { assertThat(r.statusCode()).as(r.asString()).isIn(200,201);return r; }
    @Step("Read persisted attachment IDs on receipt {id}")
    public static List<Long> attachmentIds(ApiExecutor client, Long storageId, Long id) {
        List<Map<String, Object>> rows = ok(client.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,
                UserRole.ADMIN, Map.of("receiverIds", storageId, "size", 500))).jsonPath().getList("content");
        var row = rows.stream().filter(r -> id.equals(((Number) r.get("id")).longValue())).findFirst().orElseThrow();
        assertThat(row.get("files")).as("Receipt files for %s", id).isInstanceOf(List.class);
        return ((List<?>) row.get("files")).stream()
                .map(file -> ((Number) ((Map<?, ?>) file).get("id")).longValue()).toList();
    }

    public List<Map<String,Object>> rows() {
        return ok(api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,UserRole.ADMIN,
                Map.of("receiverIds",recipient.getId(),"size",500))).jsonPath().getList("content");
    }
    @Step("Repeat GET receipt {id}")
    public Map<String,Object> get(long id) {
        return rows().stream().filter(r->((Number)r.get("id")).longValue()==id).findFirst().orElseThrow();
    }
    @SuppressWarnings("unchecked") public List<Map<String,Object>> files(long id) {
        var value=(List<Map<String,Object>>)get(id).get("files");
        assertThat(value).as("Persisted receipt files").isNotNull();return value;
    }
    /** Replays the same full row/batch snapshot the edit form sends. */
    public Map<String,Object> edit(long id,List<Long> removed) {
        var snapshot=get(id);var body=new LinkedHashMap<String,Object>();
        for(String k:List.of("description","invoiceNumber","date","isPaidByCash","paidAmount"))
            if(snapshot.get(k)!=null) body.put(k,snapshot.get(k));
        body.put("senderId",supplier.getId());body.put("recipientId",recipient.getId());
        body.put("removedFileIds",removed);
        List<Map<String,Object>> items=new ArrayList<>();
        for(var item:(List<Map<String,Object>>)snapshot.get("items")) {
            var line=new LinkedHashMap<>(item);line.put("resourceId",((Map<?,?>)line.remove("resource")).get("id"));items.add(line);
        }
        body.put("items",items);return body;
    }
    public Response download(long id,long file,long storage,UserRole role) {
        return api.execute(ApiEndpointDefinition.RELOCATION_FILE_GET,role,null,id,file,storage);
    }
    public Response zip(long id) { return api.execute(ApiEndpointDefinition.RELOCATION_FILES_ZIP,UserRole.ADMIN,null,id,recipient.getId()); }
    public double stock() { return inventory.getResourceStock(recipient.getId(),resource.getId(),UserRole.ADMIN); }
    public void isolation() { assertThat(inventory.getResourceStock(control.getId(),resource.getId(),UserRole.ADMIN)).isZero(); }
    public record Legacy(long id,long recipientId,long fileId,String name,String installedOn) {}
    @Step("Read-only discovery of an actual unchanged pre-V251 receipt document")
    public List<Legacy> discoverLegacyCandidates() {
        var db=new com.erp.utils.helpers.DatabaseHelper();
        try {
            var connection=db.getConnection();connection.setReadOnly(true);
            try(var statement=connection.createStatement()) {
                statement.setQueryTimeout(15);
                try(var rows=statement.executeQuery("""
                    SELECT r.id,r.recipient_id,f.id,f.original_name,h.installed_on
                    FROM relocation r JOIN relocation_file f ON f.relocation_id=r.id
                    JOIN storage s ON s.id=r.recipient_id
                    CROSS JOIN flyway_schema_history h
                    WHERE h.version='251' AND h.success=true AND f.size_bytes IS NULL
                      AND r.created_at<h.installed_on AND r.updated_at<h.installed_on
                      AND s.is_active=true
                      AND (SELECT count(*) FROM relocation_file x WHERE x.relocation_id=r.id)=1
                    ORDER BY r.id DESC LIMIT 20
                    """)) {
                    var candidates=new ArrayList<Legacy>();
                    while(rows.next()) candidates.add(new Legacy(rows.getLong(1),rows.getLong(2),rows.getLong(3),rows.getString(4),rows.getString(5)));
                    assertThat(candidates).as("An unchanged real legacy document must exist").isNotEmpty();
                    Allure.addAttachment("Historical receipt candidates",candidates.toString());return candidates;
                }
            }
        } catch(java.sql.SQLException e) { throw new IllegalStateException("Read-only legacy discovery failed",e); }
        finally { db.closeConnection(); }
    }
    @Step("Delete owned receipts, archive owned resource/locations and verify repeat GET")
    public void cleanup() {
        var errors=new ArrayList<Throwable>();
        if(recipient!=null) attempt(errors,()->rows().forEach(r->receipts.add(((Number)r.get("id")).longValue())));
        for(long id:List.copyOf(receipts).reversed()) attempt(errors,()->{
            var r=api.executeRelocationDelete(id,recipient.getId(),UserRole.ADMIN);
            assertThat(r.statusCode()).as(r.asString()).isIn(200,204);
            assertThat(rows()).noneMatch(row->((Number)row.get("id")).longValue()==id);
        });
        for(var s:List.copyOf(locations).reversed()) attempt(errors,()->{
            inventory.clearStock(s.getId());
            if(resource!=null) inventory.removeResourceFromStorage(s.getId(),resource.getId(),UserRole.ADMIN);
            storages.archiveOwnedEmptyStorage(s,locations);
        });
        if(resource!=null) attempt(errors,()->{
            assertThat(resources.deactivate(UserRole.ADMIN,resource.getId()).statusCode()).isIn(200,204);
            assertThat(resources.getById(UserRole.ADMIN,resource.getId()).getActive()).isFalse();
        });
        Allure.addAttachment("Receipt cleanup verified","receipts="+receipts+"; locations="+
                locations.stream().map(StorageResponse::getId).toList()+"; errors="+errors.size());
        if(!errors.isEmpty()) { var e=new AssertionError("Receipt cleanup incomplete");errors.forEach(e::addSuppressed);throw e; }
    }
    private static void attempt(List<Throwable> errors,Runnable action) { try { action.run(); } catch(Exception|AssertionError e) { errors.add(e); } }
}
