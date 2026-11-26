package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Owned groups, parents, stocks and exact scoped actors; no configured location IDs. */
public class BattalionInternalRequestFixture {
    public static final UserRole REQUESTER = UserRole.DYNAMIC_LOCATION_OWNER;
    public static final UserRole RESPONDER = UserRole.ORDER_SOURCE_KEEPER;
    public static final UserRole OUTSIDER = UserRole.DYNAMIC_GLOBAL_ACTOR;
    public final String marker = "bir-" + UUID.randomUUID().toString().substring(0, 8);
    public StorageResponse parent, battalion, requester, supplier, otherBattalion, foreign;
    public ResourceResponse resource, control;
    public ResourceCategoryResponse category, otherCategory;
    public UserFixture.BusinessActor requesterActor, responderActor, outsiderActor;
    public String readKey, createKey, respondKey;
    public final List<StorageResponse> locations = new ArrayList<>();
    private final List<Long> categoryIds = new ArrayList<>();
    private final Set<Long> requests = ConcurrentHashMap.newKeySet();
    private final Set<Long> shipments = ConcurrentHashMap.newKeySet();
    private final List<ResourceResponse> resources = new ArrayList<>();
    private final ApiExecutor api;
    private final TestContext context;
    private Long cleanupCategoryId;
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final InventoryFixture inventory;
    private final ResourceFixture catalog;
    private final UserFixture users;
    private final AccessFixture access;
    private final RelocationFixture relocations;

    public BattalionInternalRequestFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        this.context = context;
        storages = new StorageFixture(context, api);
        regions = new StorageRegionFixture(context, api);
        inventory = new InventoryFixture(context, api);
        catalog = new ResourceFixture(context, api);
        users = new UserFixture(context, api);
        access = new AccessFixture(context, api);
        relocations = new RelocationFixture(context, api);
    }

    @Step("Підготувати два ізольовані батальйони, склади та scoped акторів")
    public void prepare(PlaywrightSessionProvider playwright) {
        parent = track(storages.createRootStorage(marker + "-parent"));
        battalion = track(storages.createStorage(StorageDataFactory.unitStorage(parent.getId(), marker + "-battalion")
                .milUnitType(MilUnitType.BATALION)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.LOCATION_REQUESTS)).build()));
        requester = track(storages.createChildStorage(battalion.getId(), marker + "-requester"));
        supplier = track(storages.createChildStorage(battalion.getId(), marker + "-supplier"));
        otherBattalion = track(storages.createStorage(StorageDataFactory.unitStorage(parent.getId(), marker + "-other-battalion")
                .milUnitType(MilUnitType.BATALION)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.LOCATION_REQUESTS)).build()));
        foreign = track(storages.createChildStorage(otherBattalion.getId(), marker + "-foreign"));
        catalog.fetchSharedUnit(1);
        catalog.fetchSharedResourceCategory();
        cleanupCategoryId = context.get(com.erp.test_context.ContextKey.SHARED_RESOURCE_CATEGORY_ID);
        category = category(marker + "-category");
        otherCategory = category(marker + "-other-category");
        resource = catalog.createUniqueResource(marker + "-resource", category.getId());
        resources.add(resource);
        control = catalog.createUniqueResource(marker + "-control", otherCategory.getId());
        resources.add(control);
        List<AccessPermissionResponse> permissions = access.listCatalog();
        Allure.addAttachment("Internal request permission catalog", "text/plain", permissions.stream()
                .filter(p -> p.getKey().contains("request")).toList().toString());
        readKey = key(permissions, "read");
        createKey = key(permissions, "create");
        respondKey = key(permissions, "respond");
        requesterActor = actor(playwright, REQUESTER, requester, List.of(readKey, createKey));
        responderActor = actor(playwright, RESPONDER, supplier,
                List.of(readKey, respondKey, "relocation.read", "relocation.create", "inventory.read", "location.read"));
        outsiderActor = actor(playwright, OUTSIDER, foreign, List.of(readKey, createKey, respondKey));
        Allure.addAttachment("Owned scenario IDs", "text/plain", locations.stream()
                .map(l -> l.getId() + "=" + l.getName()).toList().toString());
        resetStock();
    }

    private String key(List<AccessPermissionResponse> permissions, String operation) {
        return permissions.stream().map(AccessPermissionResponse::getKey)
                .filter(k -> k.equals("location-request." + operation))
                .findFirst().orElseThrow(() -> new AssertionError("Missing location-request " + operation + " permission"));
    }

    private UserFixture.BusinessActor actor(PlaywrightSessionProvider playwright, UserRole slot,
                                            StorageResponse location, List<String> keys) {
        var actor = users.createPermissionActor(playwright, List.of(), List.of());
        access.ensureGrants(actor.userId(), List.of(), keys, GrantScopeKind.LOCATION, location.getId());
        api.setSessionForRole(slot, actor.username(), actor.password());
        assertThat(users.getMe(slot).getIsAdmin()).isFalse();
        assertThat(access.grants(actor.userId(), false)).hasSize(keys.size());
        return actor;
    }

    private StorageResponse track(StorageResponse s) { locations.add(s); return s; }

    private ResourceCategoryResponse category(String name) {
        Response r = api.execute(RESOURCE_CATEGORY_CREATE, UserRole.ADMIN,
                ResourceCategoryRequest.builder().name(name).build());
        success(r);
        ResourceCategoryResponse result = r.as(ResourceCategoryResponse.class);
        categoryIds.add(result.getId());
        return result;
    }

    @Step("Повернути контрольні залишки перед незалежним сценарієм")
    public void resetStock() {
        for (StorageResponse s : List.of(requester, supplier, foreign)) {
            inventory.resetResourceStock(s.getId(), resource.getId(), s == requester ? 3 : s == supplier ? 10 : 99, UserRole.ADMIN);
            inventory.resetResourceStock(s.getId(), control.getId(), 5, UserRole.ADMIN);
        }
    }

    public void setSupplierStock(double amount) {
        inventory.resetResourceStock(supplier.getId(), resource.getId(), amount, UserRole.ADMIN);
    }

    public Map<String, Double> stock() {
        Map<String, Double> result = new TreeMap<>();
        for (StorageResponse s : List.of(requester, supplier, foreign)) {
            var items = inventory.listItems(s.getId(), UserRole.ADMIN);
            for (ResourceResponse r : List.of(resource, control)) {
                result.put(s.getId() + ":" + r.getId(), items.stream()
                        .filter(i -> i.getResource().getId().equals(r.getId()))
                        .mapToDouble(i -> i.getAmount() == null ? 0 : i.getAmount()).sum());
            }
        }
        return result;
    }

    public Map<String, Object> payload(double amount) { return payload(supplier.getId(), amount); }

    public Map<String, Object> payload(long supplierId, double amount) {
        return Map.of("requesterStorageId", requester.getId(), "requests", List.of(
                Map.of("supplierStorageId", supplierId, "note", marker + "-initial-comment",
                        "lines", List.of(Map.of("resourceId", resource.getId(), "amount", amount)))));
    }

    @Step("Створити batch з тим самим payload, що надсилає форма")
    public Response create(UserRole role, Map<String, Object> body) {
        Response r = api.execute(LOCATION_REQUEST_CREATE_BATCH, role, body);
        if (r.statusCode() >= 200 && r.statusCode() < 300) trackCreated(r);
        return r;
    }

    public void trackCreated(Response r) {
        for (Object id : r.jsonPath().getList("id")) requests.add(((Number) id).longValue());
    }

    public void trackRequest(long id) { requests.add(id); }

    public long create(double amount) {
        Response r = create(REQUESTER, payload(amount));
        success(r);
        return r.jsonPath().getLong("[0].id");
    }

    public Response get(UserRole role, long id) { return api.execute(LOCATION_REQUEST_GET, role, null, id); }

    public Response list(UserRole role, long storageId, String direction) {
        return api.executeWithQueryParams(LOCATION_REQUEST_LIST, role,
                Map.of("storageIds", storageId, "direction", direction, "size", 100, "page", 0));
    }

    public Set<Long> ids(long storageId) {
        Response r = list(UserRole.ADMIN, storageId, "OUTGOING");
        success(r);
        Set<Long> ids = new HashSet<>();
        for (Object id : r.jsonPath().getList("content.id")) ids.add(((Number) id).longValue());
        return ids;
    }

    public Response decline(UserRole role, long id, long storageId, String reason) {
        return api.execute(LOCATION_REQUEST_DECLINE, role, Map.of("reason", reason), id, storageId);
    }

    public RelocationOutputRequest shipmentBody(long id, double amount) {
        return RelocationDataFactory.buildSendRequest(supplier.getId(), requester.getId(), resource.getId(), amount, marker)
                .toBuilder().locationRequestId(id).build();
    }

    public Response ship(UserRole role, RelocationOutputRequest body) {
        Response r = api.execute(RELOCATION_POST_SEND, role, body);
        if (r.statusCode() >= 200 && r.statusCode() < 300) shipments.add(r.jsonPath().getLong("id"));
        return r;
    }

    public void receive(long shipment) {
        relocations.resolve(UserRole.ADMIN, shipment, requester.getId(), RelocationState.FINISHED, marker);
    }

    public void removeCreatePermission() {
        access.revokeAll(requesterActor.userId());
        access.ensureGrants(requesterActor.userId(), List.of(), List.of(readKey), GrantScopeKind.LOCATION, requester.getId());
        api.evictSessionForRole(REQUESTER);
    }

    /** Ordinary UI prerequisites are separate from the request-only permission probe. */
    public void requesterUiAccess(boolean enabled) {
        access.revokeAll(requesterActor.userId());
        List<String> keys = new ArrayList<>(List.of(readKey, createKey));
        if (enabled) keys.addAll(List.of("relocation.read", "location.read", "resource.read"));
        access.ensureGrants(requesterActor.userId(), List.of(), keys, GrantScopeKind.LOCATION, requester.getId());
        api.evictSessionForRole(REQUESTER);
    }

    @Step("Закрити лише власні запити та переміщення")
    public void closeRequests() {
        SoftAssertions checks = new SoftAssertions();
        for (long id : List.copyOf(requests)) {
            try {
                Response r = get(UserRole.ADMIN, id);
                success(r);
                Long shipment = r.jsonPath().getObject("relocationId", Long.class);
                if (shipment != null) shipments.add(shipment);
                String state = r.jsonPath().getString("state");
                if ("NEW".equals(state)) success(api.execute(LOCATION_REQUEST_CANCEL, UserRole.ADMIN, null, id, requester.getId()));
                else if (Boolean.TRUE.equals(r.jsonPath().getBoolean("needsFollowUp")))
                    success(api.execute(LOCATION_REQUEST_CLOSE, UserRole.ADMIN, null, id, requester.getId()));
                if ("SHIPPED".equals(state) && shipment != null) receive(shipment);
                Response saved = get(UserRole.ADMIN, id);
                success(saved);
                checks.assertThat(saved.jsonPath().getString("state")).isNotIn("NEW", "SHIPPED");
            } catch (Throwable e) { checks.fail("Request cleanup " + id + ": " + e.getMessage(), e); }
        }
        // Internal FINISHED relocation history cannot be deleted. Keep the closed
        // history, then clear only our own inventory and archive the locations.
        checks.assertAll();
        requests.clear();
        shipments.clear();
    }

    @Step("Cleanup: перевірити архівацію власних локацій повторними GET")
    public void cleanup() {
        SoftAssertions checks = new SoftAssertions();
        try { closeRequests(); } catch (Throwable e) { checks.fail("Close requests", e); }
        for (UserRole role : List.of(REQUESTER, RESPONDER, OUTSIDER)) api.restoreDefaultSessionForRole(role);
        try { users.deactivateTrackedUsers(); } catch (Throwable e) { checks.fail("Users", e); }
        List<StorageResponse> reverse = new ArrayList<>(locations);
        Collections.reverse(reverse);
        for (StorageResponse s : reverse) {
            try {
                checks.assertThat(storages.archiveStorage(UserRole.ADMIN, s.getId())).as("Archive " + s.getId()).isTrue();
                checks.assertThat(storages.getById(UserRole.ADMIN, s.getId()).getActive()).as("GET archived " + s.getId()).isFalse();
            } catch (Throwable e) { checks.fail("Location cleanup " + s.getId(), e); }
        }
        TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages);
        for (ResourceResponse r : resources) {
            try {
                success(api.execute(RESOURCE_UPDATE_NAME, UserRole.ADMIN,
                        com.erp.data.factories.ResourceDataFactory.fromExisting(r, cleanupCategoryId).build(), r.getId()));
                success(catalog.deactivate(UserRole.ADMIN, r.getId()));
                checks.assertThat(catalog.getById(UserRole.ADMIN, r.getId()).getActive()).isFalse();
            }
            catch (Throwable e) { checks.fail("Resource cleanup " + r.getId(), e); }
        }
        for (long id : categoryIds) {
            try { success(api.execute(RESOURCE_CATEGORY_DELETE, UserRole.ADMIN, null, id)); }
            catch (Throwable e) { checks.fail("Category cleanup " + id + ": " + e.getMessage(), e); }
        }
        Allure.addAttachment("Cleanup owned location IDs", "text/plain", reverse.stream().map(s -> s.getId().toString()).toList().toString());
        checks.assertAll();
    }

    public static void success(Response r) {
        assertThat(r.statusCode()).as("HTTP response: %s", r.asString()).isBetween(200, 299);
    }
}
