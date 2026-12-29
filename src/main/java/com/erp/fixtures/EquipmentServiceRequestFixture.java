package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** All equipment, parent/control locations, services and actors are owned by this fixture. */
public class EquipmentServiceRequestFixture extends BaseFixture {
    public final EquipmentBulkEditFixture equipment;
    private final StorageFixture services;
    private final UserFixture users;
    private final AccessFixture access;
    private final List<StorageResponse> serviceLocations = new ArrayList<>();
    private final List<Long> requests = Collections.synchronizedList(new ArrayList<>());
    private final List<String> actors = new ArrayList<>();
    private final Set<UserRole> boundRoles = new LinkedHashSet<>();
    private final Set<Long> extraReceiptStorages = new LinkedHashSet<>();
    private final List<Long> extraCategories = new ArrayList<>();
    private final List<long[]> transfers = new ArrayList<>();
    private final Set<Long> categoryServices = new LinkedHashSet<>();
    private final Set<Long> ownedEquipment = new LinkedHashSet<>();
    public StorageResponse serviceA, serviceB;
    public EquipmentServiceRequestFixture(TestContext context, ApiExecutor api) {
        super(context, api); equipment = new EquipmentBulkEditFixture(context, api);
        services = new StorageFixture(context, api); users = new UserFixture(context, api);
        access = new AccessFixture(context, api);
    }
    @Step("Arrange: власне майно, незалежні локації та дві служби")
    public void prepare() {
        equipment.prepare();
        serviceA = service("A"); serviceB = service("B");
    }
    private StorageResponse service(String suffix) {
        var s = services.createStorage(StorageDataFactory.childStorage(equipment.data.targetId,
                equipment.data.marker + "-service-" + suffix)
                .features(Set.of(LocationFeature.SERVICE, LocationFeature.EQUIPMENT, LocationFeature.RELOCATIONS)).build());
        serviceLocations.add(s); return s;
    }
    public List<Long> createEquipment(String suffix, int count, boolean control) {
        var ids = equipment.create(suffix, count, EquipmentProvider.GOVERNMENT, control);
        ownedEquipment.addAll(ids);
        return ids;
    }
    public long extraCategory() {
        var r=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_POST_CREATE,UserRole.ADMIN,
                com.erp.models.request.EquipmentCategoryRequest.builder().name(equipment.data.marker+"-other-category").build());
        assertThat(r.statusCode()).as(r.asString()).isEqualTo(201);long id=r.jsonPath().getLong("id");extraCategories.add(id);return id;
    }
    public List<Long> createEquipment(String suffix,int count,boolean control,Long category,String serial) {
        var item=equipment.data.item(suffix).count(count).categoryId(category).serialNumber(serial).build();
        Long location=control?equipment.data.controlId:equipment.data.targetId;
        var ids = equipment.data.assertCreated(equipment.data.create(equipment.data.request(location,item)),item,location,count)
                .stream().map(com.erp.models.response.EquipmentResponse::getId).toList();
        ownedEquipment.addAll(ids);
        return ids;
    }
    public long createOwnServiceEquipment(String suffix,Long service) {
        extraReceiptStorages.add(service);var item=equipment.data.item(suffix).count(1).build();
        var r=equipment.data.create(equipment.data.request(service,item));
        long id = equipment.data.assertCreated(r,item,service,1).getFirst().getId();
        ownedEquipment.add(id);
        return id;
    }
    public void trackOwnServiceCategories(long serviceId){
        assertThat(serviceLocations).extracting(StorageResponse::getId).contains(serviceId);categoryServices.add(serviceId);
    }
    public Map<String,Object> serviceCategories(long serviceId){
        var r=apiExecutor.execute(ApiEndpointDefinition.SERVICE_CATEGORIES_LIST,UserRole.ADMIN,null,serviceId);ok(r);return r.jsonPath().getMap("$");
    }
    public Response assignServiceCategory(long serviceId,long categoryId,List<Long> ids,UserRole role){
        var r=apiExecutor.execute(ApiEndpointDefinition.SERVICE_CATEGORY_ASSIGN,role,Map.of("equipmentIds",ids,"categoryId",categoryId),serviceId);
        evidence("Service category assignment",r);return r;
    }
    public Map<String,Object> sendToService(long id,Long from,Long to) {
        var body=com.erp.models.request.EquipmentRelocationSendRequest.builder().fromStorageId(from).toStorageId(to)
                .equipmentIds(List.of(id)).date(java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")))
                .description(equipment.data.marker+" ownership transfer").sendingPersonName("Autotest")
                .sendingPersonRank("Сержант").receivingPersonName("Autotest receiver").receivingPersonRank("Лейтенант").build();
        var r=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_RELOCATION_POST_SEND,UserRole.ADMIN,body);
        if(r.statusCode()>=200&&r.statusCode()<300){
            trackOwnedTransfer(r.jsonPath().getLong("id"),from,to,id);
        }
        evidence("Sent ownership transfer",r);ok(r);return r.jsonPath().getMap("$");
    }
    public void trackOwnedTransfer(long transfer,Long from,Long to,long id) {
        equipment.data.retainHistoricalEquipment(id);equipment.data.retainHistoricalRelocation(transfer);
        if(transfers.stream().noneMatch(t->t[0]==transfer))transfers.add(new long[]{transfer,from,to,id});
    }
    public void receiveTransfer(long transfer,Long from,Long to) {
        var helper=new EquipmentFixture(testContext,apiExecutor);
        for(int attempt=0;attempt<2;attempt++){
            var snapshot=helper.readEquipmentSendForUpdate(UserRole.ADMIN,from,transfer,false);
            assertThat(snapshot.getState()).isEqualTo(RelocationState.CREATED);
            assertThat(snapshot.getSender().getId()).isEqualTo(from);assertThat(snapshot.getRecipient().getId()).isEqualTo(to);
            var own=transfers.stream().filter(t->t[0]==transfer).findFirst().orElseThrow();
            assertThat(snapshot.getEquipmentItems()).extracting(com.erp.models.response.EquipmentSimpleResponse::getId).containsExactly(own[3]);
            var body=com.erp.models.request.RelocationUpdateRequest.builder().state(RelocationState.FINISHED)
                    .version(snapshot.getVersion()).receivedDate(java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")))
                    .resolutionComment(equipment.data.marker).build();
            var r=apiExecutor.executeRelocationResolve(transfer,to,body,UserRole.ADMIN);
            Allure.addAttachment("Transfer receipt attempt","attempt="+attempt+", version="+snapshot.getVersion()+", status="+r.statusCode()+", response="+r.asString());
            if(r.statusCode()==409&&attempt==0)continue; // One real reopen/GET replay; never repeat unchanged snapshots.
            ok(r);Allure.addAttachment("Received transfer","application/json",r.asString(),".json");return;
        }
    }
    @Step("POST service request: service={service}, equipment={ids}, actor={role}")
    public Response create(Long service, List<Long> ids, UserRole role) {
        Map<String,Object> body = new LinkedHashMap<>();
        body.put("serviceId", service); body.put("equipmentIds", ids); body.put("comment", equipment.data.marker);
        var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_SERVICE_CREATE, role, body);
        if (response.statusCode() == 200) requests.addAll(response.jsonPath().getList("id", Long.class));
        evidence("Create requests", response); return response;
    }
    @Step("POST preview: service={service}, equipment={ids}")
    public Response preview(Long service, List<Long> ids) {
        return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_SERVICE_PREVIEW, UserRole.ADMIN,
                Map.of("serviceId", service, "equipmentIds", ids));
    }
    public Response get(long id, UserRole role) {
        return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_SERVICE_GET, role, null, id);
    }
    public Map<String,Object> read(long id) { var r=get(id, UserRole.ADMIN); ok(r); return r.jsonPath().getMap("$"); }
    public List<Map<String,Object>> list(Long service, Long storage) {
        Map<String,Object> query=new LinkedHashMap<>(Map.of("size",100));
        if(service!=null) query.put("serviceId",service); if(storage!=null) query.put("storageIds",storage);
        var r=apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_SERVICE_LIST,UserRole.ADMIN,query);
        ok(r); return r.jsonPath().getList("content");
    }
    public Map<String,Object> decision(Map<String,Object> snapshot, String decision, String reason) {
        Map<String,Object> item=new LinkedHashMap<>(); item.put("id",snapshot.get("id"));
        item.put("version",snapshot.get("version")); item.put("decision",decision); item.put("reason",reason); return item;
    }
    @Step("PUT рішення зі збережених snapshot від {role}")
    public Response decide(List<Map<String,Object>> items, UserRole role) {
        var r=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_SERVICE_DECIDE,role,Map.of("items",items));
        evidence("Decisions",r); return r;
    }
    public Response cancel(Map<String,Object> snapshot, UserRole role) {
        return apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_SERVICE_CANCEL,role,
                Map.of("items",List.of(Map.of("id",snapshot.get("id"),"version",snapshot.get("version")))));
    }
    @Step("Змінити позначку {endpoint}: service={service}, equipment={ids}, actor={role}")
    public Response mark(ApiEndpointDefinition endpoint, Long service, List<Long> ids, UserRole role) {
        var r=apiExecutor.execute(endpoint,role,Map.of("serviceId",service,"equipmentIds",ids));
        evidence(endpoint.name(),r); return r;
    }
    public List<Long> free(Long service, String view) {
        var r=apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_SERVICE_FREE,UserRole.ADMIN,
                Map.of("serviceId",service,"view",view,"name",equipment.data.marker,"size",100));
        ok(r); return r.jsonPath().getList("content.id",Long.class);
    }
    @Step("GET: позначка не змінює локацію, власника, відповідального, стан та статус")
    public void assertMarkOnly(long id, Map<String,Object> before, Long service) {
        var after=equipment.read(id);
        if(service==null) assertThat(after.get("service")).isNull();
        else assertThat(((Number)((Map<?,?>)after.get("service")).get("id")).longValue()).isEqualTo(service);
        for(String key:List.of("storage","route","currentAssignee","responsiblePerson","assignments","status","state","provider","inventoryNumber","serialNumber","name"))
            assertThat(after.get(key)).as("Equipment %s unchanged %s",id,key).isEqualTo(before.get(key));
    }
    public UserRole actor(PlaywrightSessionProvider browser, Long location, boolean creator, UserRole slot) {
        var actor=users.createPermissionActor(browser,List.of(),List.of()); actors.add(actor.userId());
        var permission=creator?"equipment.service-request.create":"equipment.service-request.decide";
        access.ensureGrants(actor.userId(),List.of(),List.of(permission,"equipment.read","location.read"),GrantScopeKind.LOCATION,location);
        assertThat(access.hasEffectivePermission(actor.userId(),permission,location)).isTrue();
        boundRoles.add(slot);apiExecutor.setSessionForRole(slot,actor.username(),actor.password()); apiExecutor.sessionCookies(slot); return slot;
    }
    @Step("Allow reading the global equipment category directory without granting location edits")
    public void allowCategoryDirectoryRead() {
        String permission = "equipment-category.read";
        access.ensureGrants(actors.getLast(), List.of(), List.of(permission), GrantScopeKind.ALL, null);
        assertThat(access.hasEffectivePermission(actors.getLast(), permission, null)).isTrue();
    }
    public void grantLastActor(Long location, String... permissions) {
        access.ensureGrants(actors.getLast(),List.of(),List.of(permissions),GrantScopeKind.LOCATION,location);
        verifyLastActorPermissions(location,true,permissions);
    }
    @Step("Create actual Керівник локації role scoped only to owned service A")
    public UserRole serviceLocationHead(PlaywrightSessionProvider browser) {
        return locationHead(browser,serviceA.getId(),UserRole.DYNAMIC_GLOBAL_ACTOR);
    }
    @Step("Create actual Керівник локації role scoped only to owned location {locationId}")
    public UserRole locationHead(PlaywrightSessionProvider browser,Long locationId,UserRole slot) {
        assertThat(Set.of(serviceA.getId(),serviceB.getId(),equipment.data.targetId,equipment.data.controlId)).contains(locationId);
        var location=services.getById(UserRole.ADMIN,locationId);
        var actor=users.createBusinessActor(browser,BusinessRole.BUSINESS_UNIT_OWNER,List.of(location));
        actors.add(actor.userId());
        var grants=access.grants(actor.userId(),false);
        assertThat(grants).hasSize(1);
        assertThat(grants.getFirst().getRole().getName()).isEqualTo(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME);
        assertThat(grants.getFirst().getScopeKind()).isEqualTo(GrantScopeKind.LOCATION);
        assertThat(grants.getFirst().getStorage().getId()).isEqualTo(locationId);
        assertThat(grants.getFirst().getPermissionKey()).isNull();
        var role=access.roleByName(UserFixture.BUSINESS_UNIT_OWNER_ROLE_NAME);
        try {Allure.addAttachment("Location head role and grants","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("actorId",actor.userId(),"role",role,"grants",grants,"assignedLocation",location,
                        "serviceEffective",access.effective(actor.userId(),locationId),
                        "physicalEffective",access.effective(actor.userId(),equipment.data.targetId))),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        for(Long control:List.of(equipment.data.targetId,serviceA.getId(),serviceB.getId()))
            if(!control.equals(locationId))verifyLastActorPermissions(control,false,"equipment.update");
        boundRoles.add(slot);
        apiExecutor.setSessionForRole(slot,actor.username(),actor.password());apiExecutor.sessionCookies(slot);return slot;
    }
    @Step("Read effective role prerequisites on owned location {location}: granted={granted}")
    public void verifyLastActorPermissions(Long location,boolean granted,String... permissions) {
        Map<String,Boolean> actual=new LinkedHashMap<>();
        for(var permission:permissions)actual.put(permission,access.hasEffectivePermission(actors.getLast(),permission,location));
        try {Allure.addAttachment("Role prerequisites","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("actorId",actors.getLast(),"locationId",location,"expectedGranted",granted,"effective",actual)),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        actual.forEach((permission,allowed)->assertThat(allowed).as("Effective %s on location %s",permission,location).isEqualTo(granted));
    }
    @Step("Multipart edit зі snapshot: service={service} для equipment={id}")
    public Response editService(long id,Long service,UserRole role){
        var old=equipment.read(id);Map<String,Object> payload=new LinkedHashMap<>();
        for(var key:List.of("name","inventoryNumber","serialNumber","description","parameters","provider"))payload.put(key,old.get(key));
        payload.put("categoryId", old.get("category") instanceof Map<?, ?> category ? category.get("id") : null);
        payload.put("removeImage",false);payload.put("serviceId",service);
        var r=apiExecutor.executeEquipmentUpdate(id,payload,role);evidence("Edit service",r);return r;
    }
    public static void ok(Response r) { assertThat(r.statusCode()).as(r.asString()).isEqualTo(200); }
    @Step("Read-back cleanup manifest from the previous owned transfer attempt")
    public void verifyRetainedCleanupManifest(String path){
        if(path==null||path.isBlank())return;
        if(path.contains(";")){for(var file:path.split(";"))verifyRetainedCleanupManifest(file);return;}
        try{
            var text=java.nio.file.Files.readString(java.nio.file.Path.of(path));
            var mapper=new com.fasterxml.jackson.databind.ObjectMapper();
            int start=text.indexOf("```json")+7;int end=text.indexOf("```",start);
            assertThat(start).isGreaterThanOrEqualTo(7);assertThat(end).isGreaterThan(start);
            var manifest=mapper.readTree(text.substring(start,end).strip());
            String marker=manifest.get("marker").asText();
            Map<String,Object> evidence=new LinkedHashMap<>();var units=new ArrayList<Map<String,Object>>();
            for(var node:manifest.get("equipmentIds")){
                var item=equipment.read(node.asLong());assertThat((String)item.get("name")).startsWith(marker+"-");
                assertThat(item.get("status")).isEqualTo("RETIRED");units.add(item);
                if(item.get("category") instanceof Map<?,?> category){
                    var r=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID,UserRole.ADMIN,null,((Number)category.get("id")).longValue());ok(r);
                    assertThat(r.jsonPath().getString("name")).isEqualTo(marker);
                }
            }
            for(var node:manifest.get("deletedEquipmentIds"))assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID,UserRole.ADMIN,null,node.asLong()).statusCode()).isEqualTo(404);
            var locations=new ArrayList<Map<String,Object>>();
            for(var node:manifest.get("locationIds")){
                var r=apiExecutor.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID,UserRole.ADMIN,null,node.asLong());ok(r);
                assertThat(r.jsonPath().getString("name")).startsWith(marker);assertThat(r.jsonPath().getBoolean("active")).isFalse();locations.add(r.jsonPath().getMap("$"));
            }
            var models=apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE,UserRole.ADMIN,Map.of("modelName",marker,"size",100));ok(models);
            var rows=models.jsonPath().<Map<String,Object>>getList("content");assertThat(rows).isNotEmpty();
            for(var row:rows){assertThat((String)row.get("name")).startsWith(marker+"-");assertThat(row.get("status")).isEqualTo("ARCHIVED");assertThat(((Number)row.get("equipmentCount")).longValue()).isZero();}
            evidence.put("manifest",manifest);evidence.put("units",units);evidence.put("locations",locations);evidence.put("models",rows);evidence.put("verified",true);
            Allure.addAttachment("Previous transfer cleanup readback","application/json",mapper.writeValueAsString(evidence),".json");
        }catch(java.io.IOException e){throw new RuntimeException(e);}
    }
    private static void evidence(String name,Response r) { Allure.addAttachment(name,"application/json",r.asString(),".json"); }
    // V286 prevents deleting an in-use category. Clear only our own service categories on
    // units created by this fixture, before their receipts and service marks are retired.
    private void detachOwnedCategories(long serviceId) {
        var categories = (List<?>) serviceCategories(serviceId).get("categories");
        Set<Long> ids = new HashSet<>();
        for (Object row : categories) {
            var category = (Map<?, ?>) row;
            assertThat((String) category.get("name")).startsWith(equipment.data.marker + "-");
            if (((Number) category.get("equipmentCount")).longValue() > 0) {
                ids.add(((Number) category.get("id")).longValue());
            }
        }
        if (ids.isEmpty()) return;
        List<Long> assigned = new ArrayList<>();
        for (long id : ownedEquipment) {
            if (equipment.read(id).get("category") instanceof Map<?, ?> c
                    && ids.contains(((Number) c.get("id")).longValue())) {
                assigned.add(id);
            }
        }
        if (!assigned.isEmpty()) {
            ok(apiExecutor.execute(ApiEndpointDefinition.SERVICE_CATEGORY_ASSIGN, UserRole.ADMIN,
                    Map.of("equipmentIds", assigned), serviceId));
            for (long id : assigned) assertThat(equipment.read(id).get("category")).isNull();
        }
    }

    @Step("Cleanup: власні request/equipment/actors/services/locations; повторні GET")
    public void cleanup() {
        List<Throwable> errors=new ArrayList<>();
        for (long serviceId : categoryServices) {
            try { detachOwnedCategories(serviceId); }
            catch (Throwable failure) { errors.add(failure); }
        }
        for(var t:transfers) try {
            var snapshot=new EquipmentFixture(testContext,apiExecutor).readEquipmentSend(UserRole.ADMIN,t[1],t[0]);
            if(snapshot.getState()==RelocationState.CREATED)receiveTransfer(t[0],t[1],t[2]);
        }catch(Throwable e){errors.add(e);}
        try {
            var ownLocations=new LinkedHashSet<Long>();
            if(equipment.data.targetId!=null)ownLocations.add(equipment.data.targetId);
            if(equipment.data.controlId!=null)ownLocations.add(equipment.data.controlId);
            ownLocations.addAll(extraReceiptStorages);
            for(var location:ownLocations) for(var r:list(null,location)) {
                long id=((Number)r.get("id")).longValue(); if(!requests.contains(id)) requests.add(id);
                if("NEW".equals(r.get("status"))) ok(cancel(r,UserRole.ADMIN));
            }
        } catch(Throwable e){errors.add(e);}
        try {
            for(var role:boundRoles)apiExecutor.restoreDefaultSessionForRole(role);
            users.deactivateTrackedUsers(); for(var id:actors) assertThat(users.getUser(UserRole.ADMIN,id).isEnabled()).isFalse();
        }catch(Throwable e){errors.add(e);}
        for(Long storage:extraReceiptStorages)try {
            for(var receipt:equipment.data.receipts(storage))new EquipmentFixture(testContext,apiExecutor)
                    .deleteRelocation(UserRole.ADMIN,receipt.getId(),storage);
            assertThat(equipment.data.stock(storage)).isEmpty();assertThat(equipment.data.receipts(storage)).isEmpty();
        }catch(Throwable e){errors.add(e);}
        // Retire immutable moved history before archiving its service location.
        for(var t:transfers)try {
            var journal=new EquipmentFixture(testContext,apiExecutor).readEquipmentSend(UserRole.ADMIN,t[1],t[0]);
            for(var item:journal.getEquipmentItems()) {
                var r=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_PUT_STATUS,UserRole.ADMIN,
                        Map.of("status","RETIRED","comment",equipment.data.marker+" history cleanup"),item.getId());ok(r);
            }
        }catch(Throwable e){errors.add(e);}
        for(long serviceId:categoryServices)try {
            @SuppressWarnings("unchecked") var categories=(List<Map<String,Object>>)serviceCategories(serviceId).get("categories");
            for(var category:categories){
                assertThat((String)category.get("name")).as("Delete only own service category").startsWith(equipment.data.marker+"-");
                var r=apiExecutor.execute(ApiEndpointDefinition.SERVICE_CATEGORY_DELETE,UserRole.ADMIN,null,serviceId,((Number)category.get("id")).longValue());
                assertThat(r.statusCode()).as(r.asString()).isEqualTo(204);
            }
            assertThat((List<?>)serviceCategories(serviceId).get("categories")).isEmpty();
            Allure.addAttachment("Service category cleanup","service="+serviceId+", own categories deleted="+categories.size()+", readback empty=true");
        }catch(Throwable e){errors.add(e);}
        try { services.deactivateTrackedStorages(UserRole.ADMIN);
            for(var s:serviceLocations) assertThat(services.getById(UserRole.ADMIN,s.getId()).getActive()).isFalse();
        }catch(Throwable e){errors.add(e);}
        try {equipment.cleanup();}catch(Throwable e){errors.add(e);}
        for(Long id:extraCategories)try {
            var r=apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_DELETE,UserRole.ADMIN,null,id);
            assertThat(r.statusCode()).isIn(200,204);
            assertThat(apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID,UserRole.ADMIN,null,id).statusCode()).isEqualTo(404);
        }catch(Throwable e){errors.add(e);}
        for(Long id:requests) try { assertThat(get(id,UserRole.ADMIN).statusCode()).isEqualTo(404); }catch(Throwable e){errors.add(e);}
        Allure.addAttachment("Service request cleanup","requests="+requests+", services="+serviceLocations.stream().map(StorageResponse::getId).toList()+", errors="+errors.size());
        if(!errors.isEmpty()){var e=new AssertionError("Service request cleanup failed");errors.forEach(e::addSuppressed);throw e;}
    }
}
