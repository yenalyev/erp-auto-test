package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Owned locations/resources/actors only; no shared configured owner or location IDs. */
public class TransportRequestVisibilityFixture extends BaseFixture {
    public final String marker="tr-vis-"+UUID.randomUUID().toString().substring(0,8);
    public final StorageFixture storages;
    public final StorageRegionFixture regions;
    public final ResourceFixture resources;
    private final UserFixture users;
    private final InventoryFixture inventory;
    public final UserRole restricted=UserRole.DYNAMIC_LOCATION_OWNER, full=UserRole.DYNAMIC_GLOBAL_ACTOR;
    public StorageResponse parent,home,visible,hidden,external,fullHome;
    public ResourceResponse allowedResource,revocableResource,hiddenResource;
    public StorageRegionResponse locationRegion,resourceRegion;
    private final List<StorageResponse> locations=new ArrayList<>();
    private final List<ResourceResponse> catalog=new ArrayList<>();
    private final List<Long> regionIds=new ArrayList<>();
    private final List<String> actorIds=new ArrayList<>();
    private final Set<UserRole> bound=new HashSet<>();
    private Map<String,Double> originalStock;
    public final List<Long> requestIds=Collections.synchronizedList(new ArrayList<>());

    public TransportRequestVisibilityFixture(TestContext context,ApiExecutor api) {
        super(context,api);storages=new StorageFixture(context,api);regions=new StorageRegionFixture(context,api);
        resources=new ResourceFixture(context,api);users=new UserFixture(context,api);inventory=new InventoryFixture(context,api);
    }
    public void prepareContext(){throw new IllegalStateException("Use prepare(browser) for isolated actors");}
    private StorageResponse own(StorageResponse s){locations.add(s);manifest();return s;}
    private ResourceResponse own(ResourceResponse r){catalog.add(r);manifest();return r;}
    private StorageRegionResponse own(StorageRegionResponse r){regionIds.add(r.getId());manifest();return r;}
    private void bind(PlaywrightSessionProvider browser,StorageResponse location,UserRole slot) {
        var actor=users.createRestrictedOwner(browser,location);actorIds.add(actor.userId());
        var access=new AccessFixture(testContext,apiExecutor);
        assertThat(access.roleByName(TransportRequestRoleFixture.ROLE_NAME).getPermissionKeys()).contains("logistics-request.create").doesNotContain("location.read","resource.read","inventory.read");
        access.ensureGrants(actor.userId(),
                List.of(TransportRequestRoleFixture.ROLE_NAME),List.of(),
                com.erp.models.access.GrantScopeKind.ALL,null);
        apiExecutor.setSessionForRole(slot,actor.username(),actor.password());bound.add(slot);apiExecutor.sessionCookies(slot);manifest();
    }
    @Step("Create owned REGIONS and FULL_ACCESS actors, visible/hidden locations and resource regions")
    public void prepare(PlaywrightSessionProvider browser) {
        parent=own(storages.createRootStorage(marker+"-parent"));
        home=own(storages.createStorage(StorageDataFactory.restrictedStorage(parent.getId(),marker+"-home").build()));
        fullHome=own(storages.createChildStorage(parent.getId(),marker+"-full"));
        visible=own(storages.createRootStorage(marker+"-visible"));
        hidden=own(storages.createRootStorage(marker+"-hidden"));
        external=own(storages.createSupplierStorage(marker+"-external"));
        fetchSharedUnit(3);fetchSharedResourceCategory();
        allowedResource=own(resources.createUniqueResource(marker+"-allowed"));
        revocableResource=own(resources.createUniqueResource(marker+"-revocable"));
        hiddenResource=own(resources.createUniqueResource(marker+"-hidden"));
        var hiddenBody=com.erp.data.factories.ResourceDataFactory.uniqueResource(marker+"-hidden-weight",
                testContext.get(com.erp.test_context.ContextKey.SHARED_UNIT_ID),testContext.get(com.erp.test_context.ContextKey.SHARED_RESOURCE_CATEGORY_ID))
                .toBuilder().properties(List.of(com.erp.models.request.ResourcePropertyRequest.builder().name("Вага, г").value("777").build())).build();
        resources.update(UserRole.ADMIN,hiddenResource.getId(),hiddenBody);
        hiddenResource=resources.getById(UserRole.ADMIN,hiddenResource.getId());
        assertThat(storages.update(UserRole.ADMIN,hidden.getId(),StorageDataFactory.fromExisting(hidden).alias(marker+"-hidden-alias").build()).statusCode()).isEqualTo(200);
        hidden=storages.getById(UserRole.ADMIN,hidden.getId());
        assertThat(storages.update(UserRole.ADMIN,visible.getId(),StorageDataFactory.fromExisting(visible).alias(marker+"-visible-alias").build()).statusCode()).isEqualTo(200);
        visible=storages.getById(UserRole.ADMIN,visible.getId());
        assertThat(call(LOGISTICS_ADDRESS_CREATE,UserRole.ADMIN,Map.of("address",marker+" secret address"),external.getId()).statusCode()).isEqualTo(200);
        locationRegion=own(regions.createRegion(visible,StorageAccessMode.FULL_ACCESS,marker+"-locations"));
        regions.addRegionLocations(locationRegion.getId(),visible.getId());regions.addRegionMembers(locationRegion.getId(),home.getId());
        resourceRegion=own(regions.createRegion(home,StorageAccessMode.RESOURCES,marker+"-resources"));
        regions.addRegionMembers(resourceRegion.getId(),home.getId());
        regions.addRegionResources(resourceRegion.getId(),allowedResource.getId(),revocableResource.getId());
        inventory.resetResourceStock(home.getId(),allowedResource.getId(),9,UserRole.ADMIN);
        inventory.resetResourceStock(hidden.getId(),hiddenResource.getId(),7,UserRole.ADMIN);
        bind(browser,home,restricted);bind(browser,fullHome,full);
        verifyRestrictedControls();originalStock=stock();manifest();
    }
    @Step("Prove the ordinary scoped selectors allow the controls and hide the outside entities")
    public void verifyRestrictedControls() {
        assertThat(storages.getNamesInStorageContext(restricted,home.getId(),true).stream().map(StorageResponse::getId))
                .contains(home.getId(),visible.getId()).doesNotContain(hidden.getId(),external.getId());
        assertThat(resources.autocompleteForStorage(restricted,home.getId(),marker,false).stream().map(ResourceResponse::getId))
                .contains(allowedResource.getId(),revocableResource.getId()).doesNotContain(hiddenResource.getId());
    }
    public void manifest() {
        Allure.addAttachment("Transport visibility owned manifest","application/json",json(Map.of(
                "marker",marker,"locations",locations.stream().map(StorageResponse::getId).toList(),
                "resources",catalog.stream().map(ResourceResponse::getId).toList(),"regions",regionIds,"actors",actorIds,"requests",requestIds)),".json");
    }
    public static String json(Object value){try{return new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(value);}catch(Exception e){throw new IllegalStateException(e);}}
    public Response query(ApiEndpointDefinition endpoint,UserRole role,Map<String,?> params,Object... path){
        var r=apiExecutor.executeWithQueryParams(endpoint,role,params,path);Allure.addAttachment(endpoint.name()+" HTTP "+r.statusCode(),r.asString());return r;
    }
    public Response call(ApiEndpointDefinition endpoint,UserRole role,Object body,Object... path){
        var r=apiExecutor.execute(endpoint,role,body,path);Allure.addAttachment(endpoint.name()+" HTTP "+r.statusCode(),r.asString());return r;
    }
    public static List<Long> ids(Response r,String field){assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);return r.jsonPath().getList(field,Long.class);}
    public List<Long> tree(UserRole role){
        var r=call(LOGISTICS_LOCATION_TREE,role,null);assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);
        var result=new ArrayList<Long>();flatten(r.jsonPath().getList("",Map.class),result);return result;
    }
    private static void flatten(List<? extends Map> nodes,List<Long> ids){
        for(var n:nodes){if(n.get("id") instanceof Number id)ids.add(id.longValue());
            if(n.get("locations") instanceof List children)flatten(children,ids);
            if(n.get("children") instanceof List children)flatten(children,ids);}
    }
    public List<Long> flat(UserRole role,String q){return ids(query(LOGISTICS_LOCATIONS,role,Map.of("q",q,"size",100)),"id");}
    public List<Long> cargo(UserRole role,Long storageId,String q,int page,int size){
        var params=new LinkedHashMap<String,Object>(Map.of("q",q,"page",page,"size",size));if(storageId!=null)params.put("storageId",storageId);
        return ids(query(LOGISTICS_CARGO_OPTIONS,role,params),"resourceId");
    }
    @Step("Revoke/reinstate only the owned revocable resource visibility")
    public void revokeResource(boolean revoke){
        if(revoke)regions.removeRegionResources(resourceRegion.getId(),revocableResource.getId());
        else regions.addRegionResources(resourceRegion.getId(),revocableResource.getId());
    }
    public void revokeLocation(boolean revoke){
        if(revoke)regions.removeRegionLocations(locationRegion.getId(),visible.getId());
        else regions.addRegionLocations(locationRegion.getId(),visible.getId());
    }
    public Map<String,Object> body(boolean dictionaryFrom,boolean dictionaryTo,boolean dictionaryCargo){
        var from=dictionaryFrom?Map.<String,Object>of("storageId",home.getId()):Map.<String,Object>of("name",hidden.getName(),"address",marker+" typed from");
        var to=dictionaryTo?Map.<String,Object>of("storageId",visible.getId()):Map.<String,Object>of("name",external.getName(),"address",marker+" typed to");
        var cargo=new LinkedHashMap<String,Object>(Map.of("type","OTHER","weightKg",12.5));
        if(dictionaryCargo)cargo.put("resourceId",allowedResource.getId());else cargo.put("name",hiddenResource.getName());
        return new LinkedHashMap<>(Map.of("from",from,"to",to,"cargo",List.of(cargo),
                "loadingDate",java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")).plusDays(2).toString(),
                "loadingTime","10:30","comment",marker));
    }
    public Map<String,Object> submit(Map<String,Object> body){
        var response=call(LOGISTICS_CREATE,restricted,body);
        if(response.statusCode()==200)requestIds.add(response.jsonPath().getLong("id"));
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        return read(response.jsonPath().getLong("id"));
    }
    public Map<String,Object> read(long id){var r=call(LOGISTICS_GET,restricted,null,id);assertThat(r.statusCode()).isEqualTo(200);return r.jsonPath().getMap("");}
    public Map<String,Object> effects(){
        var result=new LinkedHashMap<String,Object>();result.put("stock",stock());
        var ids=new ArrayList<Long>();
        for(var location:locations){var r=query(RELOCATION_GET_PAGE,UserRole.ADMIN,Map.of("senderIds",location.getId(),"receiverIds",location.getId(),"isOr",true,"size",500));assertThat(r.statusCode()).isEqualTo(200);ids.addAll(r.jsonPath().getList("content.id",Long.class));}
        result.put("movements",new TreeSet<>(ids));
        result.put("catalog",resources.getPage(UserRole.ADMIN,null,marker).stream().map(ResourceResponse::getId).sorted().toList());
        result.put("locations",storages.getNamesInStorageContext(UserRole.ADMIN,fullHome.getId(),true).stream().filter(s->s.getName().contains(marker)).map(StorageResponse::getId).sorted().toList());
        return result;
    }
    public StorageResponse aliasAnchor,aliasInside;
    public StorageRegionResponse aliasRegion;
    @Step("Owned REGIONS alias hides internal location names")
    public void prepareAlias(){
        aliasAnchor=own(storages.createRootStorage(marker+"-alias-anchor-private"));
        aliasInside=own(storages.createRootStorage(marker+"-alias-inside-private"));
        aliasRegion=own(regions.createRegion(aliasAnchor,StorageAccessMode.REGIONS,marker+"-region-alias"));
        regions.addRegionLocations(aliasRegion.getId(),aliasInside.getId());regions.addRegionMembers(aliasRegion.getId(),home.getId());
        assertThat(storages.getNamesInStorageContext(restricted,home.getId(),true)).anySatisfy(row->{assertThat(row.getId()).isEqualTo(aliasAnchor.getId());assertThat(row.getName()).isEqualTo(aliasRegion.getName());});
    }
    public List<Long> mine(){return ids(query(LOGISTICS_MY,restricted,Map.of("size",500)),"content.id");}
    @Step("Snapshot owned stock and prove selection/submission has no inventory effects")
    public Map<String,Double> stock(){
        var result=new LinkedHashMap<String,Double>();
        for(var s:List.of(home,hidden))for(var r:catalog)result.put(s.getId()+":"+r.getId(),inventory.getResourceStock(s.getId(),r.getId(),UserRole.ADMIN));
        Allure.addAttachment("Transport visibility scoped stock",json(result));return result;
    }
    @Step("Cleanup owned users, stock, resources, regions and locations; verify repeated GET")
    public void cleanup(){
        var errors=new ArrayList<Throwable>();
        if(originalStock!=null)attempt(errors,()->assertThat(stock()).isEqualTo(originalStock));
        for(long id:requestIds)attempt(errors,()->{
            var r=call(LOGISTICS_GET,UserRole.ADMIN,null,id);assertThat(r.statusCode()).isEqualTo(200);var saved=r.jsonPath().getMap("");
            if("NEW".equals(saved.get("status"))){assertThat(call(LOGISTICS_ACCEPT,UserRole.ADMIN,Map.of("version",saved.get("version")),id).statusCode()).isEqualTo(200);saved=call(LOGISTICS_GET,UserRole.ADMIN,null,id).jsonPath().getMap("");}
            if("IN_WORK".equals(saved.get("status")))assertThat(call(LOGISTICS_CANCEL,UserRole.ADMIN,Map.of("version",saved.get("version")),id).statusCode()).isEqualTo(200);
            assertThat(call(LOGISTICS_GET,UserRole.ADMIN,null,id).jsonPath().getString("status")).isIn("CANCELLED","DONE","DECLINED");
        });
        for(var role:bound)attempt(errors,()->apiExecutor.restoreDefaultSessionForRole(role));
        attempt(errors,()->users.deactivateTrackedUsers());
        for(var id:actorIds)attempt(errors,()->assertThat(users.getUser(UserRole.ADMIN,id).isEnabled()).isFalse());
        if(home!=null&&allowedResource!=null)attempt(errors,()->{inventory.resetResourceStock(home.getId(),allowedResource.getId(),0,UserRole.ADMIN);assertThat(inventory.getResourceStock(home.getId(),allowedResource.getId(),UserRole.ADMIN)).isZero();});
        if(hidden!=null&&hiddenResource!=null)attempt(errors,()->{inventory.resetResourceStock(hidden.getId(),hiddenResource.getId(),0,UserRole.ADMIN);assertThat(inventory.getResourceStock(hidden.getId(),hiddenResource.getId(),UserRole.ADMIN)).isZero();});
        for(var r:catalog)attempt(errors,()->{assertThat(resources.deactivate(UserRole.ADMIN,r.getId()).statusCode()).isBetween(200,299);assertThat(resources.getById(UserRole.ADMIN,r.getId()).getActive()).isFalse();});
        attempt(errors,()->TestArtifactCleanup.cleanupRegionsAndStorages(regions,storages));
        for(var s:locations)attempt(errors,()->assertThat(storages.getById(UserRole.ADMIN,s.getId()).getActive()).isFalse());
        for(var id:regionIds)attempt(errors,()->assertThat(call(STORAGE_REGION_GET_BY_ID,UserRole.ADMIN,null,id).statusCode()).isEqualTo(404));
        Allure.addAttachment("Transport visibility cleanup verified",json(Map.of("marker",marker,"errors",errors.stream().map(Throwable::toString).toList(),"locations",locations.stream().map(StorageResponse::getId).toList(),"regions",regionIds,"resources",catalog.stream().map(ResourceResponse::getId).toList(),"actors",actorIds,"requests",requestIds)));
        if(!errors.isEmpty()){var e=new AssertionError("Transport visibility cleanup/inventory verification failed");errors.forEach(e::addSuppressed);throw e;}
    }
    private static void attempt(List<Throwable> errors,Runnable action){try{action.run();}catch(Throwable e){errors.add(e);}}
}
