package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.ResourceDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.query.TechnologicalMapListQuery;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** All parents/locations and catalog objects are owned by this scenario. */
public class EntityChangeRequestFixture {
    public final String marker = "ecr-" + UUID.randomUUID().toString().substring(0, 8);
    public final boolean resource;
    public StorageResponse root, location;
    public ResourceResponse sourceResource, siblingResource;
    public TechnologicalMapResponse sourceMap, siblingMap;
    private final ApiExecutor executor;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final TechnologicalMapFixture maps;
    private final UserFixture users;
    private final AccessFixture access;
    private UserFixture.BusinessActor reader;
    private boolean readerBound;
    private final List<Long> resourceIds = new ArrayList<>();
    private final Set<Long> mapIds = new LinkedHashSet<>();
    private final Set<Long> requestIds = new LinkedHashSet<>();

    public EntityChangeRequestFixture(TestContext context, ApiExecutor executor, boolean resource) {
        this.executor = executor;
        this.resource = resource;
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        maps = new TechnologicalMapFixture(context, executor);
        users = new UserFixture(context, executor);
        access = new AccessFixture(context, executor);
    }

    @Step("Підготувати власні локації та контрольний каталог")
    public void prepare() {
        root = storages.createRootStorage(marker + "-parent");
        location = storages.createProductionStorage(root.getId(), marker + "-production");
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        List<ResourceResponse> ingredients = new ArrayList<>();
        for (int i = 0; i < (resource ? 2 : 3); i++) {
            ResourceResponse created = resources.createUniqueResource(marker + "-r" + i);
            resourceIds.add(created.getId());
            ingredients.add(created);
        }
        sourceResource = ingredients.getFirst();
        siblingResource = ingredients.get(1);
        if (!resource) {
            sourceMap = maps.createTechMapWithRequest(UserRole.ADMIN,
                    TechnologicalMapDataFactory.createProductionTechMap(ingredients, location.getId())
                            .name(marker + "-source").build());
            mapIds.add(sourceMap.getId());
            siblingMap = maps.createTechMapWithRequest(UserRole.ADMIN,
                    TechnologicalMapDataFactory.fromExisting(sourceMap).name(marker + "-sibling").build());
            mapIds.add(siblingMap.getId());
        }
    }

    public ApiEndpointDefinition endpoint(String operation) {
        return ApiEndpointDefinition.valueOf((resource ? "RESOURCE" : "TECH_MAP") + "_CHANGE_" + operation);
    }

    public long sourceId() { return resource ? sourceResource.getId() : sourceMap.getId(); }
    public String sourceName() { return resource ? sourceResource.getName() : sourceMap.getName(); }
    public String entityIdField() { return resource ? "resourceId" : "techMapId"; }

    @Step("Створити заявника без права рішення із правом {scope} на власну локацію/піддерево")
    public UserRole bindReader(PlaywrightSessionProvider playwright, GrantScopeKind scope) {
        reader = users.createPermissionActor(playwright, List.of(), List.of());
        // Canonical catalog permissions bundle request read/create; raw controller actions are not grant keys.
        String permission = resource ? "resource.suggest" : "tech-map.suggest";
        access.ensureGrants(reader.userId(), List.of(), List.of(permission), scope,
                scope == GrantScopeKind.SUBTREE ? root.getId() : location.getId());
        assertThat(access.hasEffectivePermission(reader.userId(), permission, location.getId())).isTrue();
        assertThat(access.hasEffectivePermission(reader.userId(), "resource.manage", null)).isFalse();
        assertThat(access.hasEffectivePermission(reader.userId(), "tech-map.update", location.getId())).isFalse();
        assertThat(access.hasEffectivePermission(reader.userId(), "tech-map.edit-locked", location.getId())).isFalse();
        readerBound = true;
        executor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, reader.username(), reader.password());
        return UserRole.DYNAMIC_LOCATION_OWNER;
    }

    /** Exact client shape: JSON request part for resources, JSON body for maps; full proposal snapshot. */
    public Map<String, Object> payload(boolean update, String reason) {
        Object proposed = resource
                ? ResourceDataFactory.uniqueResource(marker + "-proposed", sourceResource.getUnit().getId(), sourceResource.getCategory().getId())
                : TechnologicalMapDataFactory.fromExisting(sourceMap).name(marker + "-proposed").build();
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("type", update ? "UPDATE" : "CREATE");
        body.put("storageId", location.getId());
        body.put("reason", reason);
        body.put("proposed", proposed);
        if (update) body.put(entityIdField(), sourceId());
        if (resource) body.put("imageAction", "KEEP");
        return body;
    }

    @Step("Подати пропозицію повним клієнтським payload")
    public Response submit(Map<String, Object> body) {
        Response response = resource ? executor.executeResourceChangeCreate(body, UserRole.ADMIN)
                : executor.execute(endpoint("CREATE"), UserRole.ADMIN, body);
        if (response.statusCode() == 200 || response.statusCode() == 201) {
            Number id = response.jsonPath().get("id");
            if (id != null) requestIds.add(id.longValue());
            trackEntity(response);
        }
        return response;
    }

    public long create(boolean update) {
        Response response = submit(payload(update, marker + " reason"));
        success(response);
        return ((Number) response.jsonPath().get("id")).longValue();
    }

    public Response read(long id) {
        Response response = executor.execute(endpoint("GET"), UserRole.ADMIN, null, id);
        success(response);
        trackEntity(response);
        return response;
    }

    public Response decide(long id, boolean apply, String comment) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("comment", comment);
        // The browser always sends this required primitive, even when no image is proposed.
        if (resource && apply) body.put("applyImage", false);
        Response response = executor.execute(endpoint(apply ? "APPLY" : "REJECT"), UserRole.ADMIN,
                body, id);
        if (response.statusCode() == 200) trackEntity(response);
        return response;
    }

    public Response rawEntity(long id) {
        return resource ? executor.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id)
                : executor.execute(ApiEndpointDefinition.TECH_MAP_GET_BY_ID, UserRole.ADMIN, null, id, location.getId());
    }

    public List<Long> selectableIds() {
        if (resource) return resources.autocompleteForStorage(UserRole.ADMIN, location.getId(), marker, false)
                .stream().map(ResourceResponse::getId).toList();
        return maps.listByQuery(UserRole.ADMIN, TechnologicalMapListQuery.forStorage(location.getId()).toBuilder()
                .name(marker).isActive(true).build()).stream().map(TechnologicalMapResponse::getId).toList();
    }

    public void assertSourceFieldsUnchanged() {
        Response current = rawEntity(sourceId());
        success(current);
        if (resource) {
            assertThat(current.as(ResourceResponse.class)).usingRecursiveComparison().ignoringFields("active")
                    .isEqualTo(sourceResource);
        } else assertThat(current.as(TechnologicalMapResponse.class)).usingRecursiveComparison().isEqualTo(sourceMap);
    }

    public void assertSiblingUnchanged() {
        if (resource) assertThat(resources.getById(UserRole.ADMIN, siblingResource.getId()))
                .usingRecursiveComparison().isEqualTo(siblingResource);
        else assertThat(maps.getById(UserRole.ADMIN, siblingMap.getId(), location.getId()))
                .usingRecursiveComparison().isEqualTo(siblingMap);
    }

    private synchronized void trackEntity(Response response) {
        Number id = response.jsonPath().get(entityIdField());
        if (id == null) return;
        if (resource) { if (!resourceIds.contains(id.longValue())) resourceIds.add(id.longValue()); }
        else mapIds.add(id.longValue());
    }

    public static void success(Response response) {
        assertThat(response.statusCode()).as("Successful API response: %s", response.asString()).isIn(200, 201, 204);
    }

    @Step("Cleanup власних запитів, каталогу та локацій з повторним GET")
    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        if (readerBound) attempt(failures, () -> {
            executor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
            readerBound = false;
        });
        if (reader != null) attempt(failures, () -> {
            users.deactivateUser(UserRole.ADMIN, reader.userId());
            assertThat(users.getUser(UserRole.ADMIN, reader.userId()).isEnabled()).isFalse();
        });
        attempt(failures, users::deactivateTrackedUsers);
        for (long id : requestIds) attempt(failures, () -> {
            Response request = read(id);
            if ("NEW".equals(request.jsonPath().getString("status"))) {
                success(executor.execute(endpoint("CANCEL"), UserRole.ADMIN, null, id));
                assertThat(read(id).jsonPath().getString("status")).isEqualTo("CANCELLED");
            }
        });
        for (long id : List.copyOf(mapIds)) attempt(failures, () -> {
            TechnologicalMapResponse map = maps.getById(UserRole.ADMIN, id, location.getId());
            for (var version : maps.getVersionsByGroupId(UserRole.ADMIN, map.getGroupId(), location.getId())) {
                success(maps.deactivateTechMap(UserRole.ADMIN, version.getId(), location.getId()));
            }
            assertThat(selectableIds()).doesNotContain(id);
        });
        for (long id : List.copyOf(resourceIds)) attempt(failures, () -> {
            Response current = rawResource(id);
            if (current.statusCode() == 404) return; // rejection may have deleted a new object
            success(current);
            if (Boolean.TRUE.equals(current.jsonPath().getBoolean("active"))) success(resources.deactivate(UserRole.ADMIN, id));
            assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
        });
        for (StorageResponse storage : new StorageResponse[]{location, root}) {
            if (storage == null) continue;
            attempt(failures, () -> {
                assertThat(storages.archiveStorage(UserRole.ADMIN, storage.getId())).isTrue();
                storages.untrackForCleanup(storage.getId());
                assertThat(storages.getById(UserRole.ADMIN, storage.getId()).getActive()).isFalse();
            });
        }
        attempt(failures, () -> storages.deactivateTrackedStorages(UserRole.ADMIN));
        assertThat(failures).as("Cleanup failures").isEmpty();
    }

    private Response rawResource(long id) {
        return executor.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id);
    }

    private void attempt(List<Throwable> failures, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError error) { failures.add(error); }
    }
}
