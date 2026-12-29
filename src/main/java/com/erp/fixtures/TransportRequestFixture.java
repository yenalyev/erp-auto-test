package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.ResourceDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.request.ResourcePropertyRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.time.LocalDate;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Isolated transport data; every mutable identifier belongs to this fixture. */
public class TransportRequestFixture extends BaseFixture {
    public final String marker = "transport-" + UUID.randomUUID().toString().substring(0, 10);
    public final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final ResourceFixture resources;
    private final UserFixture users;
    public StorageResponse from, to, control, external;
    public ResourceResponse resource;
    public final List<Long> requestIds = Collections.synchronizedList(new ArrayList<>());
    private final List<Long> locationIds = new ArrayList<>();
    private final Set<UserRole> roles = new HashSet<>();
    private final List<String> actorIds = new ArrayList<>();
    public long palletSize, alternateSize;

    public TransportRequestFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        storages = new StorageFixture(context, api); regions = new StorageRegionFixture(context, api);
        resources = new ResourceFixture(context, api); users = new UserFixture(context, api);
    }
    public void prepareContext() { prepare(); }

    @Step("Prepare owned locations, 500 g resource and pallet-size dictionary")
    public void prepare() {
        var sizes = call(LOGISTICS_PALLET_SIZES, UserRole.ADMIN, null); ok(sizes);
        var rows = sizes.jsonPath().getList("", Map.class);
        assertThat(rows).hasSizeGreaterThanOrEqualTo(2);
        palletSize = id(rows.getFirst()); alternateSize = id(rows.get(1));
        // Keep independent workflows selectable in the current manager's first-100 preload.
        // UI-011 separately asserts that an arbitrary later location must also be searchable.
        from = own(storages.createRootStorage("000-" + marker + "-from"));
        to = own(storages.createChildStorage(from.getId(), "000-" + marker + "-to"));
        control = own(storages.createRootStorage("000-" + marker + "-control"));
        external = own(storages.createSupplierStorage(marker + "-external"));
        fetchSharedUnit(5);
        fetchSharedResourceCategory();
        var body = ResourceDataFactory.uniqueResource(marker,
                testContext.get(ContextKey.SHARED_UNIT_ID), testContext.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID))
                .toBuilder().properties(List.of(ResourcePropertyRequest.builder().name("Вага, г").value("500").build())).build();
        var r = call(RESOURCE_CREATE, UserRole.ADMIN, body); ok(r); resource = r.as(ResourceResponse.class);
        new InventoryFixture(testContext,apiExecutor).resetResourceStock(from.getId(),resource.getId(),9,UserRole.ADMIN);
        new InventoryFixture(testContext,apiExecutor).resetResourceStock(control.getId(),resource.getId(),5,UserRole.ADMIN);
        evidence("Fixture identifiers", Map.of("marker", marker, "locations", locationIds, "resource", resource.getId()));
    }
    private StorageResponse own(StorageResponse s) { locationIds.add(s.getId()); return s; }
    public StorageResponse newExternal(String suffix){return own(storages.createSupplierStorage(marker+"-"+suffix));}
    public StorageResponse newRoot(String prefix){return own(storages.createRootStorage(prefix));}
    public static long id(Map<?,?> r) { return ((Number)r.get("id")).longValue(); }
    public static Map<String,Object> place(long id) { return new LinkedHashMap<>(Map.of("storageId", id)); }
    public Map<String,Object> row(long size, int count, int pieces, double weight, boolean manual) {
        return new LinkedHashMap<>(Map.of("count",count,"palletSizeId",size,"piecesPerPallet",pieces,
                "palletWeightKg",weight,"weightManual",manual));
    }
    public Map<String,Object> pallet(boolean manual, int pieces, double weight) {
        return new LinkedHashMap<>(Map.of("type","PALLET","resourceId",resource.getId(),
                "pallets",List.of(row(palletSize,2,pieces,weight,manual))));
    }
    public Map<String,Object> body() {
        return new LinkedHashMap<>(Map.of("from",place(from.getId()),"to",place(to.getId()),
                "loadingDate",LocalDate.now().plusDays(2).toString(),"loadingTime","10:30",
                "cargo",List.of(pallet(false,600,0)),"comment",marker));
    }
    @Step("Submit real transport form payload and track returned request")
    public Map<String,Object> create(Map<String,Object> body, UserRole role) {
        var r = call(LOGISTICS_CREATE, role, body); ok(r); var saved = r.jsonPath().getMap("");
        requestIds.add(id(saved)); return read(id(saved),role);
    }
    public Map<String,Object> create() { return create(body(),UserRole.ADMIN); }
    public Map<String,Object> read(long id, UserRole role) {
        var r=call(LOGISTICS_GET,role,null,id);ok(r);return r.jsonPath().getMap("");
    }
    public Map<String,Object> read(long id) { return read(id,UserRole.ADMIN); }
    public Response call(ApiEndpointDefinition endpoint, UserRole role, Object body, Object... params) {
        var r=apiExecutor.execute(endpoint,role,body,params);
        Allure.addAttachment(endpoint.name()+" HTTP "+r.statusCode(),r.asString()); return r;
    }
    public Response query(ApiEndpointDefinition endpoint, UserRole role, Map<String,?> params, Object... path) {
        var r=apiExecutor.executeWithQueryParams(endpoint,role,params,path);
        Allure.addAttachment(endpoint.name()+" HTTP "+r.statusCode(),r.asString()); return r;
    }
    public Response decide(ApiEndpointDefinition action, Map<String,Object> snapshot, UserRole role) {
        return call(action,role,Map.of("version",snapshot.get("version")),id(snapshot));
    }
    public List<Map<String,Object>> addresses() {
        return addresses(external.getId());
    }
    public List<Map<String,Object>> addresses(long storageId) {
        var r=call(LOGISTICS_ADDRESSES,UserRole.ADMIN,null,storageId);ok(r);return r.jsonPath().getList("");
    }
    @Step("Create actor with explicit permissions bound to the owned location")
    public UserRole actor(PlaywrightSessionProvider browser, boolean manager, UserRole slot) {
        var a=users.createPermissionActor(browser,List.of(),List.of());
        actorIds.add(a.userId());
        var access=new AccessFixture(testContext,apiExecutor);
        if(manager) access.ensureGrants(a.userId(),List.of(),List.of("logistics-request.manage"),GrantScopeKind.ALL,null);
        else {
            access.ensureGrants(a.userId(),List.of(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME),List.of(),GrantScopeKind.LOCATION,from.getId());
            // AC-21/22: owning the departure location does not grant request creation.
            var transportRole = users.transportRequestRole();
            assertThat(transportRole.getPermissionKeys()).contains("logistics-request.create");
            access.ensureGrants(a.userId(), List.of(transportRole.getName()),
                    List.of(), GrantScopeKind.ALL, null);
        }
        roles.add(slot);apiExecutor.setSessionForRole(slot,a.username(),a.password());apiExecutor.sessionCookies(slot);
        return slot;
    }
    @Step("Read scoped inventory and relocation journals without mutation")
    public Map<String,Object> stockSnapshot() {
        Map<String,Object> result=new LinkedHashMap<>();
        for(var s:List.of(from,to,control)) {
            var inv=call(STORAGE_INVENTORY_GET,UserRole.ADMIN,null,s.getId());ok(inv);
            result.put("inventory-"+s.getId(),inv.jsonPath().get());
            var rel=query(RELOCATION_GET_ALL_BY_STORE_ID,UserRole.ADMIN,Map.of("size",500,"senderIds",s.getId(),"receiverIds",s.getId()));ok(rel);
            result.put("relocations-"+s.getId(),rel.jsonPath().get());
        }
        return result;
    }
    public static void ok(Response r) { assertThat(r.statusCode()).as(r.asString()).isEqualTo(200); }
    public static void evidence(String name,Object value) { Allure.addAttachment(name,String.valueOf(value)); }

    @Step("Recover exact owned artifacts from an earlier crashed execution manifest")
    public void recover(String manifestPath) {
        if(manifestPath==null||manifestPath.isBlank())return;
        try {
            String text=java.nio.file.Files.readString(java.nio.file.Path.of(manifestPath));
            int start=text.indexOf("```json")+7,end=text.indexOf("```",start);
            assertThat(start).isGreaterThanOrEqualTo(7);assertThat(end).isGreaterThan(start);
            var data=new com.fasterxml.jackson.databind.ObjectMapper().readTree(text.substring(start,end));
            for(var manifest:data.get("manifests")){
                String previousMarker=manifest.get("marker").asText();assertThat(previousMarker).startsWith("transport-");
                var locations=new ArrayList<Long>();
                for(var node:manifest.get("locations")){
                    long location=node.asLong();var current=storages.getById(UserRole.ADMIN,location);
                    assertThat(current.getName()).as("Recovery ownership: exact manifest ID and marker").contains(previousMarker);locations.add(location);
                }
                var requests=new LinkedHashSet<Long>();
                for(long location:locations){var r=query(LOGISTICS_LIST,UserRole.ADMIN,Map.of("fromStorageId",location,"size",500));ok(r);requests.addAll(r.jsonPath().getList("content.id",Long.class));}
                for(long request:requests){var s=read(request);assertThat(s.get("comment")).isEqualTo(previousMarker);
                    if("NEW".equals(s.get("status"))){ok(decide(LOGISTICS_ACCEPT,s,UserRole.ADMIN));s=read(request);}
                    if("IN_WORK".equals(s.get("status"))){ok(decide(LOGISTICS_CANCEL,s,UserRole.ADMIN));s=read(request);}
                    assertThat(s.get("status")).isIn("DONE","DECLINED","CANCELLED");evidence("Cleanup recovered request "+request,s);
                }
                for(long location:locations)new InventoryFixture(testContext,apiExecutor).clearStock(location);
                long previousResource=manifest.get("resource").asLong();assertThat(resources.getById(UserRole.ADMIN,previousResource).getName()).startsWith(previousMarker);
                if(Boolean.TRUE.equals(resources.getById(UserRole.ADMIN,previousResource).getActive()))assertThat(resources.deactivate(UserRole.ADMIN,previousResource).statusCode()).isBetween(200,299);
                assertThat(resources.getById(UserRole.ADMIN,previousResource).getActive()).isFalse();evidence("Cleanup recovered resource "+previousResource,"active=false");
                Collections.reverse(locations);
                for(long location:locations){
                    for(int retry=0;retry<10&&Boolean.TRUE.equals(storages.getById(UserRole.ADMIN,location).getActive());retry++){
                        var r=storages.deactivate(UserRole.ADMIN,location);if(r.statusCode()==200)break;
                        assertThat(r.statusCode()).as(r.asString()).isEqualTo(400);Thread.sleep(500);
                    }
                    assertThat(storages.getById(UserRole.ADMIN,location).getActive()).isFalse();evidence("Cleanup recovered location "+location,"active=false");
                }
            }
        } catch(java.io.IOException e){throw new IllegalStateException("Cannot read recovery manifest",e);}
        catch(InterruptedException e){Thread.currentThread().interrupt();throw new IllegalStateException(e);}
    }

    @Step("Cleanup owned requests, actors, resource and locations with GET readback")
    public void cleanup() {
        List<Throwable> errors=new ArrayList<>();
        for(long requestId:requestIds) attempt(errors,()->{
            var s=read(requestId);if("NEW".equals(s.get("status"))) { ok(decide(LOGISTICS_ACCEPT,s,UserRole.ADMIN));s=read(requestId); }
            if("IN_WORK".equals(s.get("status"))) { ok(decide(LOGISTICS_CANCEL,s,UserRole.ADMIN));s=read(requestId); }
            assertThat(s.get("status")).isIn("DONE","DECLINED","CANCELLED");
            evidence("Cleanup request "+requestId,s);
        });
        attempt(errors,()->{ for(var role:roles)apiExecutor.restoreDefaultSessionForRole(role);users.deactivateTrackedUsers();
            for(var id:actorIds){assertThat(users.getUser(UserRole.ADMIN,id).isEnabled()).isFalse();evidence("Cleanup actor "+id,"enabled=false");} });
        for(long location:locationIds) attempt(errors,()->new InventoryFixture(testContext,apiExecutor).clearStock(location));
        if(resource!=null) attempt(errors,()->{
            assertThat(resources.deactivate(UserRole.ADMIN,resource.getId()).statusCode()).isBetween(200,299);
            assertThat(resources.getById(UserRole.ADMIN,resource.getId()).getActive()).isFalse();
            evidence("Cleanup resource "+resource.getId(),"active=false");
        });
        attempt(errors,()->TestArtifactCleanup.cleanupRegionsAndStorages(regions,storages));
        for(long location:locationIds) attempt(errors,()->{
            assertThat(storages.getById(UserRole.ADMIN,location).getActive()).isFalse();
            evidence("Cleanup location "+location,"active=false");
        });
        if(!errors.isEmpty()){var e=new AssertionError("Transport cleanup failed");errors.forEach(e::addSuppressed);throw e;}
    }
    private static void attempt(List<Throwable> errors,Runnable action){try{action.run();}catch(Throwable e){errors.add(e);}}
}
