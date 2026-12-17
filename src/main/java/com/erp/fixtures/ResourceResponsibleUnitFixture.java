package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Own catalogue and complete visibility tree; existing units/categories are read only. */
public class ResourceResponsibleUnitFixture {
    public final String marker = "res-service-" + UUID.randomUUID().toString().substring(0, 8);
    public ResourceResponse target, sibling, hidden;
    public StorageResponse root, scope, control;
    private final ApiExecutor api;
    public final ResourceFixture resources;
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final UserFixture users;
    private final AccessFixture access;
    private final List<Long> ids = new ArrayList<>();
    private final List<Long> locations = new ArrayList<>();
    private Long regionId;
    private boolean readerBound;
    private Map<String, Object> siblingSnapshot;

    public ResourceResponsibleUnitFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        resources = new ResourceFixture(context, api);
        storages = new StorageFixture(context, api);
        regions = new StorageRegionFixture(context, api);
        users = new UserFixture(context, api);
        access = new AccessFixture(context, api);
    }

    @Step("Arrange: три ресурси і власні parent/scope/control локації")
    public void prepare() {
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        target = create("target"); sibling = create("sibling"); hidden = create("hidden");
        root = location(storages.createRootStorage(marker + "-parent"));
        scope = location(storages.createStorage(StorageDataFactory.restrictedUnitStorage(root.getId(), marker + "-scope").build()));
        control = location(storages.createStorage(StorageDataFactory.restrictedUnitStorage(root.getId(), marker + "-control").build()));
        regionId = regions.createRegion(scope, StorageAccessMode.RESOURCES, marker + "-region").getId();
        regions.addRegionMembers(regionId, scope.getId());
        regions.addRegionResources(regionId, target.getId(), sibling.getId());
        siblingSnapshot = raw(sibling.getId());
        Allure.addAttachment("Owned service data", "marker=" + marker + " resources=" + ids + " locations=" + locations);
    }

    public ResourceResponse create(String suffix) {
        ResourceResponse r = resources.createUniqueResourceWithSupplier(marker + "-" + suffix, "Інші");
        ids.add(r.getId());
        return r;
    }

    private StorageResponse location(StorageResponse s) { locations.add(s.getId()); return s; }

    @Step("GET збережений ресурс {id}")
    public Map<String, Object> raw(long id) {
        Response r = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id);
        assertThat(r.statusCode()).isEqualTo(200);
        return r.jsonPath().getMap("");
    }

    /** Same full payload as useResourceForm.toPayload, derived from persisted snapshot. */
    @SuppressWarnings("unchecked")
    public Map<String, Object> payload(long id) {
        var r = raw(id);
        Map<String, Object> body = new LinkedHashMap<>();
        for (String key : List.of("name", "properties", "notes", "assetCategory", "responsibleUnit")) body.put(key, r.get(key));
        body.put("measurementUnitId", ((Map<String, Object>) r.get("unit")).get("id"));
        body.put("categoryId", ((Map<String, Object>) r.get("category")).get("id"));
        body.put("removeImage", false);
        return body;
    }

    @Step("PUT ресурсу {id} від {role}")
    public Response update(long id, UserRole role, Map<String, Object> body) {
        return api.execute(ApiEndpointDefinition.RESOURCE_UPDATE_NAME, role, body, id);
    }

    public void set(long id, String unit) {
        var body = payload(id); body.put("responsibleUnit", unit);
        assertThat(update(id, UserRole.ADMIN, body).statusCode()).isEqualTo(200);
        assertThat(raw(id).get("responsibleUnit")).isEqualTo(unit);
    }

    @Step("GET каталог: служба {unit}, локація {storage}, сторінка {page}")
    public Response list(String unit, Long storage, int page, int size) {
        Map<String, Object> q = new LinkedHashMap<>(Map.of("name", marker, "page", page, "size", size, "isActive", true));
        if (unit != null) q.put("responsibleUnit", unit);
        if (storage != null) q.put("storageId", storage);
        Response r = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.ADMIN, q);
        assertThat(r.statusCode()).isEqualTo(200);
        return r;
    }

    public static List<Long> ids(Response r) { return r.jsonPath().getList("content.id", Long.class); }

    public void assertSiblingUnchanged() { assertThat(raw(sibling.getId())).isEqualTo(siblingSnapshot); }

    @Step("Reader на власній локації без глобального resource.manage")
    public UserRole reader(PlaywrightSessionProvider provider) {
        var actor = users.createPermissionActor(provider, List.of(), List.of());
        access.ensureGrants(actor.userId(), List.of(), List.of("resource.read"), GrantScopeKind.LOCATION, scope.getId());
        assertThat(access.hasEffectivePermission(actor.userId(), "resource.manage", null)).isFalse();
        readerBound = true;
        api.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
        return UserRole.DYNAMIC_LOCATION_OWNER;
    }

    @Step("Cleanup власних даних із повторним GET")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        if (readerBound) attempt(errors, () -> api.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER));
        attempt(errors, users::deactivateTrackedUsers);
        for (long id : ids) attempt(errors, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isIn(200, 204);
            assertThat(raw(id).get("active")).isEqualTo(false);
            Allure.addAttachment("Cleanup resource " + id, "active=false");
        });
        attempt(errors, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        if (regionId != null) attempt(errors, () -> assertThat(api.execute(ApiEndpointDefinition.STORAGE_REGION_GET_BY_ID,
                UserRole.ADMIN, null, regionId).statusCode()).isEqualTo(404));
        for (long id : locations) attempt(errors, () -> {
            assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
            Allure.addAttachment("Cleanup location " + id, "active=false");
        });
        if (!errors.isEmpty()) { var failure = new AssertionError("Responsible unit cleanup failed"); errors.forEach(failure::addSuppressed); throw failure; }
    }

    private static void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (Exception | AssertionError e) { errors.add(e); }
    }
}
