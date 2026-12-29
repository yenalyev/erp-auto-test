package com.erp.fixtures;

import com.erp.utils.config.ConfigProvider;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.*;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own locations/resources only. Every accepted create, including negative/racing requests, is tracked. */
public class ExpenseWriteOffFixture {
    private final ApiExecutor api;
    private final TestContext context;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> catalog = new ArrayList<>();
    private final Map<Long,Long> operations = new LinkedHashMap<>(), receives = new LinkedHashMap<>();
    public final String marker = "exp-" + UUID.randomUUID().toString().substring(0,8);
    public StorageResponse a,b,external;
    public ResourceResponse raw,second;

    public ExpenseWriteOffFixture(TestContext context, ApiExecutor api) {
        this.context=context; this.api=api;
        storages=new StorageFixture(context,api); resources=new ResourceFixture(context,api);
        relocations=new RelocationFixture(context,api); inventory=new InventoryFixture(context,api);
    }
    public static String today() { return LocalDate.now(ZoneId.of("Europe/Kyiv")).toString(); }

    @Step("Prepare isolated expense locations, FIFO batches and control stock")
    public void prepare() { prepare(false); }

    public void prepare(boolean expenseControl) {
        assertThat("dev".equals(System.getProperty("env", "dev")) || ConfigProvider.isIsolatedLocalWorker())
                .as("Fixture requires dev or an isolated local worker").isTrue();
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        a=location("a",true,false); b=location("control",expenseControl,false); external=location("supplier",false,true);
        raw=resources.createUniqueResource(marker+"-raw");catalog.add(raw);manifest();
        second=resources.createUniqueResource(marker+"-second");catalog.add(second);manifest();
        context.set(ContextKey.RELOCATION_SUPPLIER_ID,external.getId());
        seed(a,raw,6,"old",LocalDate.parse(today()).minusDays(2));
        seed(a,raw,4,"new",LocalDate.parse(today()).minusDays(1));
        seed(a,second,5,"second",LocalDate.parse(today()));
        seed(b,raw,7,"control",LocalDate.parse(today()));
        assertBaseline();
    }
    private StorageResponse location(String suffix,boolean expense,boolean outside) {
        Set<LocationFeature> features=new HashSet<>(Set.of(LocationFeature.RELOCATIONS,LocationFeature.EQUIPMENT));
        // The batch-mode setting belongs to production.batch-selection.manage (NEEDS_PRODUCE).
        if(expense) features.addAll(Set.of(LocationFeature.EXPENSE_WRITE_OFF,LocationFeature.PRODUCE));
        var s=storages.createStorage(StorageRequest.builder().name(StorageDataFactory.uniqueName(marker+"-"+suffix))
                .kind(StorageKind.LOCATION).features(features).relation(outside?StorageRelation.EXTERNAL:StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS).build());
        locations.add(s);manifest();return s;
    }
    private void seed(StorageResponse storage,ResourceResponse resource,double amount,String batch,LocalDate date) {
        var r=relocations.createExternalReceive(UserRole.ADMIN,storage.getId(),resource.getId(),amount,marker+"-"+batch,false,date);
        receives.put(r.getId(),storage.getId());manifest();
    }
    public Map<String,Object> body(double amount) {
        return new LinkedHashMap<>(Map.of("storageId",a.getId(),"date",today(),"description",marker+" work",
                "workerQty",3,"durationInHours",0.5,"resources",List.of(line(raw.getId(),amount))));
    }
    public static Map<String,Object> line(long id,double amount) { return new LinkedHashMap<>(Map.of("resourceId",id,"amount",amount)); }
    @Step("Change category of an owned expense resource")
    public void changeCategory(ResourceResponse resource,long categoryId) {
        assertThat(catalog).contains(resource);
        var current=api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID,UserRole.ADMIN,String.valueOf(resource.getId()));
        assertThat(current.statusCode()).isEqualTo(200);
        Map<String,Object> body=new LinkedHashMap<>(current.jsonPath().getMap(""));
        body.put("measurementUnitId",resource.getUnit().getId());body.put("categoryId",categoryId);
        assertThat(api.execute(ApiEndpointDefinition.RESOURCE_UPDATE_NAME,UserRole.ADMIN,body,resource.getId()).statusCode()).isEqualTo(200);
        assertThat(api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID,UserRole.ADMIN,String.valueOf(resource.getId())).jsonPath().getLong("category.id")).isEqualTo(categoryId);
    }
    public Response post(UserRole role,Map<String,Object> body) { return post(role,body,null); }
    public Response post(UserRole role,Map<String,Object> body,byte[] file) {
        Response r=api.executeExpenseWriteOffCreate(role,body,file,marker+".png","image/png");
        if(r.statusCode()>=200 && r.statusCode()<300) track(r.jsonPath().getLong("id"),((Number)body.get("storageId")).longValue());
        return r;
    }
    public long create(Map<String,Object> body) {
        var r=post(UserRole.ADMIN,body);assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);return r.jsonPath().getLong("id");
    }
    public synchronized void track(long id,long storage) { operations.put(id,storage);manifest(); }
    public void verifyDeleted(long id,long storage) {
        assertThat(get(id,storage).statusCode()).isEqualTo(404);operations.remove(id);manifest();
    }
    public Response get(long id,long storage) { return api.executeWithQueryParams(ApiEndpointDefinition.EXPENSE_WRITE_OFF_GET,UserRole.ADMIN,Map.of("storageId",storage),id); }
    public Response update(long id,Map<String,Object> body) { return api.execute(ApiEndpointDefinition.EXPENSE_WRITE_OFF_UPDATE,UserRole.ADMIN,body,id); }
    public Response delete(long id,long storage) { return api.executeWithQueryParams(ApiEndpointDefinition.EXPENSE_WRITE_OFF_DELETE,UserRole.ADMIN,Map.of("storageId",storage),id); }
    public void remove(long id,long storage) {
        var r=delete(id,storage);assertThat(r.statusCode()).as(r.asString()).isIn(200,204);
        assertThat(get(id,storage).statusCode()).isEqualTo(404);operations.remove(id);manifest();
    }
    public Response list(Map<String,?> filters) {
        Map<String,Object> q=new LinkedHashMap<>(Map.of("parentStorageId",a.getId(),"size",100,"page",0));q.putAll(filters);
        return api.executeWithQueryParams(ApiEndpointDefinition.EXPENSE_WRITE_OFF_LIST,UserRole.ADMIN,q);
    }
    public List<Long> ids(Map<String,?> filters) {
        var r=list(filters);assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);return r.jsonPath().getList("page.content.id",Long.class);
    }
    public double stock(long storage,long resource) { return inventory.getResourceStock(storage,resource,UserRole.ADMIN); }
    public void assertStock(double rawAmount,double secondAmount) {
        assertThat(stock(a.getId(),raw.getId())).isEqualTo(rawAmount);
        assertThat(stock(a.getId(),second.getId())).isEqualTo(secondAmount);
        assertThat(stock(b.getId(),raw.getId())).as("Control location unchanged").isEqualTo(7);
    }
    public void assertBaseline() { assertStock(10,5); }
    public Map<String,Double> batches() {
        var r=api.executeWithQueryParams(ApiEndpointDefinition.STORAGE_ITEM_BATCHES_GET_BY_RESOURCE,UserRole.ADMIN,
                Map.of("storageId",a.getId(),"resourceId",raw.getId()));
        assertThat(r.statusCode()).isEqualTo(200);
        Map<String,Double> result=new LinkedHashMap<>();
        for(var row:r.jsonPath().getList("",StorageItemBatchResponse.class)) result.put(row.getBatchUuid().toString(),row.getAmount());
        return result;
    }
    private synchronized void manifest() {
        try {
            Path p=Path.of(System.getProperty("test.output.directory","target"),"expense-owned-"+marker+".json");Files.createDirectories(p.getParent());
            new com.fasterxml.jackson.databind.ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(p.toFile(),
                    Map.of("marker",marker,"locations",locations.stream().map(s->Map.of("id",s.getId(),"name",s.getName())).toList(),
                            "resources",catalog.stream().map(s->Map.of("id",s.getId(),"name",s.getName())).toList(),"operations",operations,"receives",receives));
        } catch(java.io.IOException e) { throw new IllegalStateException(e); }
    }
    @Step("Cleanup own expense operations, receipts, zero rows and verify archives")
    public void cleanup() {
        List<Throwable> failures=new ArrayList<>();
        for(var e:new LinkedHashMap<>(operations).entrySet()) try { remove(e.getKey(),e.getValue()); } catch(Throwable t) { failures.add(t); }
        for(var e:new ArrayList<>(receives.entrySet()).reversed()) try {
            relocations.deleteRelocation(UserRole.ADMIN,e.getKey(),e.getValue());receives.remove(e.getKey());manifest();
        } catch(Throwable t) { failures.add(t); }
        for(var location:locations.reversed()) try {
            List<ResourceUsageRequest> removed=new ArrayList<>();
            for(var resource:catalog) {
                var r=api.execute(ApiEndpointDefinition.STORAGE_INVENTORY_ITEM_BY_RESOURCE,UserRole.ADMIN,null,location.getId(),resource.getId());
                assertThat(r.statusCode()).isIn(200,404);if(r.statusCode()==404) continue;
                var item=r.as(StorageItemResponse.class);assertThat(item.getAmount()).as("Never discard nonzero stock").isZero();
                removed.add(ResourceUsageRequest.builder().resourceId(resource.getId()).amount(java.math.BigDecimal.ZERO).version(item.getVersion()).removed(true).build());
            }
            if(!removed.isEmpty()) {
                inventory.ensureClosed(location.getId());inventory.openSession(location.getId());
                try { inventory.conductInventory(location.getId(),UserRole.ADMIN,InventoryRequest.builder().resources(removed)
                        .knownResourceIds(removed.stream().map(ResourceUsageRequest::getResourceId).toList()).build()); }
                finally { inventory.closeSession(location.getId()); }
                for(var row:removed) assertThat(api.execute(ApiEndpointDefinition.STORAGE_INVENTORY_ITEM_BY_RESOURCE,UserRole.ADMIN,null,location.getId(),row.getResourceId()).statusCode()).isEqualTo(404);
            }
            assertThat(storages.archiveStorage(UserRole.ADMIN,location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN,location.getId()).getActive()).isFalse();storages.untrackForCleanup(location.getId());
        } catch(Throwable t) { failures.add(t); }
        for(var r:catalog) try {
            assertThat(resources.deactivate(UserRole.ADMIN,r.getId()).statusCode()).isIn(200,204);
            assertThat(resources.getById(UserRole.ADMIN,r.getId()).getActive()).isFalse();
        } catch(Throwable t) { failures.add(t); }
        manifest();if(!failures.isEmpty()) { var e=new AssertionError("Expense cleanup failed; see own manifest");failures.forEach(e::addSuppressed);throw e; }
    }
}
