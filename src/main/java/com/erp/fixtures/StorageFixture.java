package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.StorageKind;
import com.erp.enums.StorageRelation;
import com.erp.enums.UnitType;
import com.erp.enums.UserRole;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.config.RuntimeTestData;
import com.erp.utils.helpers.PollUtils;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.erp.utils.helpers.PollUtils;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
public class StorageFixture extends BaseFixture {

    private final Set<Long> storagesToCleanup = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private final Set<Long> storagesToRetry = java.util.concurrent.ConcurrentHashMap.newKeySet();

    /**
     * Matches tk {@code StorageController} {@code ALL_DATA_PAGE_SIZE} so /names is not truncated.
     * A fixture {@code size=500} dropped newly created test storages on populated envs (sort=name).
     */
    private static final int NAMES_PAGE_SIZE = 999_999_999;
    private static final long HIERARCHY_TIMEOUT_MS = 5_000;

    public StorageFixture(TestContext testContext, ApiExecutor apiExecutor) {
        super(testContext, apiExecutor);
    }

    @Step("FIXTURE: Підготовка базового складу")
    public void prepareContext() {
        if (testContext.get(ContextKey.DYNAMIC_STORAGE) == null) {
            setupSharedStorage();
        }
    }

    @Step("FIXTURE: Створення спільного складу")
    public StorageResponse setupSharedStorage() {
        StorageResponse parent = resolveParentUnit();
        StorageRequest request = StorageDataFactory.childStorage(parent.getId(), "shared-").build();

        Response createResponse = apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_POST_CREATE, UserRole.ADMIN, request);
        validateSuccess(createResponse, "Create shared storage");
        StorageResponse response = createResponse.as(StorageResponse.class);
        trackForCleanup(response.getId());

        List<StorageResponse> storageResponseList = List.of(response);

        testContext.set(ContextKey.DYNAMIC_STORAGE, response);
        testContext.set(ContextKey.SHARED_STORAGE_LIST, storageResponseList);
        log.info("Shared Storage created: {} (ID: {})", response.getName(), response.getId());
        return response;
    }

    @Step("FIXTURE: створити щонайменше {count} тестових складів")
    public List<StorageResponse> setupSharedStorageList(int count) {
        List<StorageResponse> testStorages = new ArrayList<>();
        List<StorageResponse> current = testContext.get(ContextKey.SHARED_STORAGE_LIST);
        if (current != null) {
            current.stream()
                    .filter(storage -> apiExecutor.getArtifactRegistry().isPending(
                            TestArtifactRegistry.Kind.STORAGE, storage.getId()))
                    .forEach(testStorages::add);
        }
        while (testStorages.size() < count) {
            testStorages.add(setupSharedStorage());
        }
        testContext.set(ContextKey.SHARED_STORAGE_LIST, testStorages);
        if (!testStorages.isEmpty()) {
            testContext.set(ContextKey.DYNAMIC_STORAGE, testStorages.getFirst());
        }
        return testStorages;
    }

    @Step("API: отримати постачальника, створеного для прогону")
    public StorageResponse resolveSupplierParent() {
        return getById(UserRole.ADMIN, RuntimeTestData.location(RuntimeTestData.Location.EXTERNAL_SUPPLIER));
    }

    @Step("API: створити альтернативну батьківську локацію й знайти її в /storages/names")
    public StorageResponse resolveAlternateParent(Long currentParentId, Long selfId) {
        StorageResponse alternate = createRootStorage("alternate-parent");
        return getNames(UserRole.ADMIN, true, alternate.getName()).stream()
                .filter(storage -> Objects.equals(storage.getId(), alternate.getId()))
                .filter(storage -> !Objects.equals(storage.getId(), selfId))
                .filter(storage -> !Objects.equals(storage.getId(), currentParentId))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Generated alternate parent " + alternate.getId() + " missing from /storages/names"));
    }

    @Step("API: отримати батьківську локацію, створену для прогону")
    public StorageResponse resolveParentUnit() {
        return getById(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());
    }

    @Step("API: створити дочірню локацію «{namePrefix}»")
    public StorageResponse createChildStorage(String namePrefix) {
        StorageResponse parent = resolveParentUnit();
        return createChildStorage(parent.getId(), namePrefix);
    }

    @Step("API: POST створити локацію (автоматично в cleanup-чергу для архівації)")
    public StorageResponse createStorage(StorageRequest request) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_POST_CREATE, UserRole.ADMIN, request);
        validateSuccess(response, "Create storage");
        StorageResponse created = response.as(StorageResponse.class);
        trackForCleanup(created.getId());
        return created;
    }

    @Step("API: створити ізольовану батьківську локацію «{namePrefix}»")
    public StorageResponse createRootStorage(String namePrefix) {
        return createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(namePrefix))
                .kind(StorageKind.LOCATION)
                .features(Set.of(LocationFeature.RELOCATIONS))
                .relation(StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS).build());
    }

    @Step("API: створити тестового постачальника «{namePrefix}»")
    public StorageResponse createSupplierStorage(String namePrefix) {
        return createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(namePrefix))
                .kind(StorageKind.LOCATION)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT))
                .relation(StorageRelation.EXTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS)
                .build());
    }

    public void trackForCleanup(Long storageId) {
        if (apiExecutor.getArtifactRegistry().owns(TestArtifactRegistry.Kind.STORAGE, storageId)) {
            storagesToCleanup.add(storageId);
        }
    }

    /** Виключити локацію з cleanup (наприклад, спільний контекст suite). */
    public void untrackForCleanup(Long storageId) {
        if (storageId != null) {
            storagesToCleanup.remove(storageId);
            storagesToRetry.remove(storageId);
        }
    }

    public void clearTrackedStorages() {
        storagesToCleanup.clear();
        storagesToRetry.clear();
    }

    @Step("FIXTURE: деактивувати локації поточного тесту")
    void deactivateNewTrackedStorages(UserRole role) {
        deactivateTrackedStorages(role, false);
    }

    @Step("FIXTURE: деактивувати тестові локації та повторити відкладене очищення")
    public void deactivateTrackedStorages(UserRole role) {
        deactivateTrackedStorages(role, true);
    }

    private void deactivateTrackedStorages(UserRole role, boolean retryDeferred) {
        Set<Long> candidates = new LinkedHashSet<>(storagesToCleanup);
        if (retryDeferred) {
            candidates.addAll(storagesToRetry);
        }
        // Registry ordering handles child locations before the parents created for them.
        for (Long storageId : apiExecutor.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.STORAGE, candidates)) {
            if (archiveStorage(role, storageId)) {
                untrackForCleanup(storageId);
            } else {
                if (!retryDeferred) {
                    storagesToRetry.add(storageId);
                    storagesToCleanup.remove(storageId);
                }
                log.warn("Cleanup: failed to archive test storage id={}; retained for retry", storageId);
            }
        }
    }

    @Step("FIXTURE: деактивувати залишки локацій поточного запуску")
    public int deactivateAutotestStorages(UserRole role) {
        int archived = 0;
        for (Long id : apiExecutor.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.STORAGE)) {
            if (archiveStorage(role, id)) {
                untrackForCleanup(id);
                archived++;
            }
        }
        return archived;
    }

    @Step("API: створити дочірню локацію parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createChildStorage(Long parentId, String namePrefix) {
        StorageRequest request = StorageDataFactory.childStorage(parentId, namePrefix).build();
        return createStorage(request);
    }

    /** Isolated child location that can host production tech maps. */
    @Step("API: створити дочірню production-локацію parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createProductionStorage(Long parentId, String namePrefix) {
        StorageRequest request = StorageDataFactory.childStorage(parentId, namePrefix)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT, LocationFeature.PRODUCE))
                .build();
        return createStorage(request);
    }

    /** Isolated production location that can also receive production-order tasks. */
    @Step("API: створити дочірню production/task-локацію parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createProductionTaskStorage(Long parentId, String namePrefix) {
        StorageRequest request = StorageDataFactory.childStorage(parentId, namePrefix)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT,
                        LocationFeature.PRODUCE, LocationFeature.TASKS))
                .build();
        return createStorage(request);
    }

    /** Production group is a routing node and cannot own stock or tasks. */
    @Step("API: створити дочірню групу виробництва parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createProductionGroupStorage(Long parentId, String namePrefix) {
        StorageRequest request = StorageDataFactory.childStorage(parentId, namePrefix)
                .features(Set.of(LocationFeature.PRODUCTION_GROUP))
                .build();
        return createStorage(request);
    }

    /** CPMA-711: gathering candidate — STORAGE + {@code orderHub=true}. */
    @Step("API: створити orderHub STORAGE parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createOrderHubStorage(Long parentId, String namePrefix) {
        StorageRequest request = StorageDataFactory.childStorage(parentId, namePrefix)
                .features(Set.of(
                        LocationFeature.RELOCATIONS,
                        LocationFeature.EQUIPMENT,
                        LocationFeature.ORDER_HUB))
                .orderHub(true)
                .build();
        return createStorage(request);
    }

    @Step("API: створити підрозділ UNIT parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createUnitStorage(Long parentId, String namePrefix) {
        return createStorage(StorageDataFactory.unitStorage(parentId, namePrefix).build());
    }

    @Step("API: створити екіпаж CREW parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createCrewStorage(Long parentId, String namePrefix) {
        return createStorage(StorageDataFactory.crewStorage(parentId, namePrefix).build());
    }

    @Step("API: створити точку вильоту FLY_POINT parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createFlyPointStorage(Long parentId, String namePrefix) {
        return createStorage(StorageDataFactory.flyPointStorage(parentId, namePrefix).build());
    }

    @Step("API: створити EXTERNAL дочірню локацію parentId={parentId}, prefix={namePrefix}")
    public StorageResponse createExternalChildStorage(Long parentId, String namePrefix) {
        StorageRequest request = StorageDataFactory.externalStorage(parentId, namePrefix).build();
        return createStorage(request);
    }

    @Step("API: POST створити локацію type={type}, relation={relation}, prefix={namePrefix}")
    public StorageResponse createChildStorage(
            Long parentId,
            String namePrefix,
            UnitType type,
            StorageRelation relation) {
        StorageRequest request = StorageDataFactory.childStorage(parentId, namePrefix, type, relation).build();
        return createStorage(request);
    }

    @Step("API: створити ізольовану локацію «{namePrefix}»")
    public StorageResponse createUniqueStorage(String namePrefix) {
        return createChildStorage(namePrefix);
    }

    @Step("API: GET локація id={storageId}")
    public StorageResponse getById(UserRole role, Long storageId) {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_GET_BY_ID, role, null, String.valueOf(storageId));
        validateSuccess(response, "Get storage by id " + storageId);
        return response.as(StorageResponse.class);
    }

    @Step("API: дочекатися появи локації id={storageId} в ієрархії")
    public void awaitHierarchyRegistration(UserRole role, Long storageId) {
        PollUtils.waitUntilTrue(() -> {
            Response response = apiExecutor.execute(
                    ApiEndpointDefinition.STORAGE_GET_BY_ID, role, null, String.valueOf(storageId));
            validateSuccess(response, "Get storage hierarchy metadata for " + storageId);
            Map<String, Object> view = response.jsonPath().getMap("milInfo");
            return view != null && view.get("id") instanceof Number id && id.longValue() == storageId;
        }, HIERARCHY_TIMEOUT_MS, "Storage hierarchy registration for " + storageId);
    }

    @Step("API: PUT оновити локацію id={storageId}")
    public Response update(UserRole role, Long storageId, StorageRequest body) {
        return apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_PUT_UPDATE, role, body, String.valueOf(storageId));
    }

    @Step("API: PUT accessMode={mode} на локацію id={storageId}")
    public StorageResponse setAccessMode(UserRole role, Long storageId, StorageAccessMode mode) {
        StorageResponse existing = getById(role, storageId);
        if (mode.name().equals(existing.getAccessMode())) {
            return existing;
        }
        StorageRequest body = StorageDataFactory.withAccessMode(existing, mode);
        Response response = update(role, storageId, body);
        validateSuccess(response, "Set accessMode " + mode + " on storage " + storageId);
        return response.as(StorageResponse.class);
    }

    /** CPMA-711: gathering candidates require {@code storage.orderHub == true}. */
    @Step("API: ensure storage {storageId} is orderHub")
    public StorageResponse ensureOrderHub(UserRole role, Long storageId) {
        StorageResponse existing = getById(role, storageId);
        Set<LocationFeature> features = new LinkedHashSet<>(
                existing.getFeatures() != null ? existing.getFeatures() : Set.of());
        if (Boolean.TRUE.equals(existing.getOrderHub())
                && features.contains(LocationFeature.ORDER_HUB)) {
            return existing;
        }
        features.add(LocationFeature.ORDER_HUB);
        StorageRequest body = StorageDataFactory.updateFromExisting(
                existing,
                builder -> builder.orderHub(true).features(features));
        Response response = update(role, storageId, body);
        validateSuccess(response, "Enable orderHub on storage " + storageId);
        return response.as(StorageResponse.class);
    }

    /** Adds production capability to an existing location without changing its other features. */
    @Step("API: ensure storage {storageId} has production feature")
    public StorageResponse ensureProductionFeature(UserRole role, Long storageId) {
        StorageResponse existing = getById(role, storageId);
        Set<LocationFeature> features = new LinkedHashSet<>(
                existing.getFeatures() != null ? existing.getFeatures() : Set.of());
        if (!features.add(LocationFeature.PRODUCE)) {
            return existing;
        }
        StorageRequest body = StorageDataFactory.updateFromExisting(
                existing, builder -> builder.features(features));
        Response response = update(role, storageId, body);
        validateSuccess(response, "Enable production on storage " + storageId);
        return response.as(StorageResponse.class);
    }

    /**
     * Змінює {@code parentId} локації (напр. CREW → інша FLY_POINT).
     * При прикріпленні CREW до FLY_POINT backend авто-переміщує залишок екіпажу на точку.
     */
    @Step("API: reparent локації id={storageId} → parentId={newParentId}")
    public StorageResponse reparent(UserRole role, Long storageId, Long newParentId) {
        StorageResponse existing = getById(role, storageId);
        StorageRequest body = StorageDataFactory.updateFromExisting(
                existing, builder -> builder.parentId(newParentId));
        Response response = update(role, storageId, body);
        validateSuccess(response, "Reparent storage " + storageId + " → parent " + newParentId);
        return response.as(StorageResponse.class);
    }

    @Step("API: DELETE деактивувати локацію id={storageId}")
    public Response deactivate(UserRole role, Long storageId) {
        return apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_DELETE_DEACTIVATE, role, null, String.valueOf(storageId));
    }

    /** Archive this fixture's empty location after its tracked children have been archived. */
    public void archiveOwnedEmptyStorage(StorageResponse storage, Collection<StorageResponse> owned) {
        Long id = storage.getId();
        var registry = apiExecutor.getArtifactRegistry();
        assertThat(registry.owns(TestArtifactRegistry.Kind.STORAGE, id))
                .as("Storage %s belongs to this run", id).isTrue();
        var children = owned.stream().filter(child -> child.getParent() != null && id.equals(child.getParent().getId()))
                .toList();
        for (var child : children) {
            assertThat(getById(UserRole.ADMIN, child.getId()).getActive())
                    .as("Child %s must be archived before its parent %s", child.getId(), id).isFalse();
        }
        Response response = children.isEmpty() ? deactivate(UserRole.ADMIN, id) : PollUtils.waitUntil(
                () -> deactivate(UserRole.ADMIN, id), candidate -> candidate.statusCode() != 400
                        || !candidate.asString().contains("існують активні дочірні локації"),
                5_000, "Storage hierarchy to reflect archived children of " + id);
        assertThat(response.statusCode()).as("Archive storage %s: %s", id, response.asString()).isIn(200, 204);
        assertThat(getById(UserRole.ADMIN, id).getActive()).as("Archived storage %s", id).isFalse();
        registry.cleaned(TestArtifactRegistry.Kind.STORAGE, id);
        untrackForCleanup(id);
    }

    /** Archive a location created by this suite, clearing only its own stock if required. */
    @Step("API: архівація власної локації id={storageId}")
    public boolean archiveStorage(UserRole role, Long storageId) {
        if (!apiExecutor.getArtifactRegistry().owns(TestArtifactRegistry.Kind.STORAGE, storageId)) {
            log.warn("Refusing cleanup of storage {}: not created by this suite", storageId);
            return false;
        }
        if (!apiExecutor.getArtifactRegistry().isPending(TestArtifactRegistry.Kind.STORAGE, storageId)) {
            return true;
        }
        try {
            Response response = archiveAfterHierarchyUpdate(role, storageId);
            if (response.statusCode() == 400 && hasArchiveError(response, "items")) {
                new InventoryFixture(testContext, apiExecutor).clearStock(storageId);
                response = archiveAfterHierarchyUpdate(role, storageId);
            }
            if (response.statusCode() / 100 == 2 || response.statusCode() == 404) {
                log.debug("Archived storage id={}", storageId);
                apiExecutor.getArtifactRegistry().cleaned(TestArtifactRegistry.Kind.STORAGE, storageId);
                return true;
            }
            log.warn("Archive storage id={}: deactivate returned HTTP {}", storageId, response.statusCode());
            return false;
        } catch (RuntimeException | AssertionError e) {
            log.warn("Archive storage id={}: cleanup failed: {}", storageId, e.getMessage());
            return false;
        }
    }

    private Response archiveAfterHierarchyUpdate(UserRole role, Long storageId) {
        // ERP validates descendants against a hierarchy refreshed asynchronously after writes.
        return PollUtils.waitUntil(() -> deactivate(role, storageId), response -> {
            if (response.statusCode() == 404) {
                Response current = apiExecutor.execute(
                        ApiEndpointDefinition.STORAGE_GET_BY_ID, role, null, String.valueOf(storageId));
                if (current.statusCode() == 404) return true;
                validateSuccess(current, "Read storage after archive 404 for " + storageId);
                return Boolean.FALSE.equals(current.jsonPath().getBoolean("active"));
            }
            return response.statusCode() != 400 || !hasArchiveError(response, "storage");
        }, HIERARCHY_TIMEOUT_MS, "Archive storage after hierarchy refresh for " + storageId);
    }

    private static boolean hasArchiveError(Response response, String field) {
        List<String> fields = response.jsonPath().getList("errors.field", String.class);
        return fields != null && fields.contains(field);
    }

    @Step("API: PUT розархівувати локацію id={storageId}")
    public Response unarchive(UserRole role, Long storageId) {
        return apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_PUT_UNARCHIVE, role, null, String.valueOf(storageId));
    }

    @Step("API: GET /storages/names isActive={isActive} (raw response)")
    public Response getNamesRaw(UserRole role, Boolean isActive) {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 0);
        params.put("size", NAMES_PAGE_SIZE);
        if (isActive != null) {
            params.put("isActive", isActive);
        }
        return apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.STORAGE_GET_NAMES, role, params);
    }

    @Step("API: GET /storages/names isActive={isActive}")
    public List<StorageResponse> getNames(UserRole role, Boolean isActive, String nameFilter) {
        return getNames(role, isActive, null, null, nameFilter, null);
    }

    /**
     * Same contract as tk-ui send form: {@code GET /storages/{contextStorageId}/names}.
     * Unscoped {@code /storages/names} ignores REGIONS when the JWT looks like full-access.
     */
    @Step("API: GET /storages/{contextStorageId}/names isActive={isActive}")
    public List<StorageResponse> getNamesInStorageContext(UserRole role, Long contextStorageId, Boolean isActive) {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 0);
        params.put("size", NAMES_PAGE_SIZE);
        if (isActive != null) {
            params.put("isActive", isActive);
        }
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.STORAGE_GET_NAMES_FOR_STORAGE,
                role,
                params,
                String.valueOf(contextStorageId));
        validateSuccess(response, "Get storage names in context of " + contextStorageId);
        return DatabaseIntegrityValidator.extractList(response, StorageResponse.class);
    }

    @Step("API: GET /storages/names isActive={isActive} id={storageId}")
    public List<StorageResponse> getNames(UserRole role, Boolean isActive, String nameFilter, Long storageId) {
        return getNames(role, isActive, null, null, nameFilter, storageId);
    }

    @Step("API: GET /storages/names relation={relation}")
    public List<StorageResponse> getNames(UserRole role,
                                         Boolean isActive,
                                         StorageRelation relation,
                                         List<UnitType> types,
                                         String nameFilter,
                                         Long storageId) {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 0);
        params.put("size", NAMES_PAGE_SIZE);
        if (isActive != null) {
            params.put("isActive", isActive);
        }
        if (relation != null) {
            params.put("relation", relation.name());
        }
        if (types != null && !types.isEmpty()) {
            params.put("types", types.stream().map(UnitType::name).toList());
        }
        if (nameFilter != null && !nameFilter.isBlank()) {
            params.put("name", nameFilter);
        }
        if (storageId != null) {
            params.put("id", storageId);
        }
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.STORAGE_GET_NAMES, role, params);
        validateSuccess(response, "Get storage names isActive=" + isActive + " relation=" + relation);
        return DatabaseIntegrityValidator.extractList(response, StorageResponse.class);
    }

    @Step("API: GET /storages/names/my-units")
    public List<StorageResponse> getMyUnits(UserRole role) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.STORAGE_GET_MY_UNITS, role);
        validateSuccess(response, "Get my internal units");
        return DatabaseIntegrityValidator.extractList(response, StorageResponse.class);
    }

    @Step("API: GET /storages з query params")
    public Response getPage(UserRole role, Map<String, Object> queryParams) {
        Map<String, Object> params = new HashMap<>(queryParams);
        params.putIfAbsent("page", 0);
        params.putIfAbsent("size", 500);
        return apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_GET_ALL, role, params);
    }

    @Step("API: GET /storages content з query params")
    public List<StorageResponse> getPageContent(UserRole role, Map<String, Object> queryParams) {
        Response response = getPage(role, queryParams);
        validateSuccess(response, "Get storages page");
        return DatabaseIntegrityValidator.extractList(response, StorageResponse.class);
    }

    public boolean isPresentInNames(UserRole role, Long storageId, Boolean isActive, String nameFilter) {
        return getNames(role, isActive, nameFilter, storageId).stream()
                .anyMatch(s -> Objects.equals(s.getId(), storageId));
    }

    public static void assertValidationError(Response response, String expectedField, String expectedMessageFragment) {
        assertThat(response.statusCode()).as("Очікувався статус 400").isEqualTo(400);
        assertThat(response.jsonPath().getString("errors[0].field")).isEqualTo(expectedField);
        List<String> messages = response.jsonPath().getList("errors[0].messages");
        assertThat(messages).isNotNull().isNotEmpty();
        assertThat(messages.getFirst()).contains(expectedMessageFragment);
    }
}
