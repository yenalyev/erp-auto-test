package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.models.request.ResourceReconciliationRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Read-only catalogue scenarios: own resources, mappings and the complete visibility tree. */
public class ResourceInvoiceNamesFixture {
    private final ApiExecutor api;
    private final ResourceFixture resources;
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final List<ResourceResponse> owned = new ArrayList<>();
    private final List<Long> locationIds = new ArrayList<>();
    private final List<Long> mappingIds = new ArrayList<>();
    private Long regionId;
    private final Map<Long, Map<String, Object>> snapshots = new LinkedHashMap<>();
    private final Map<Long, List<Map<String, Object>>> mappingSnapshots = new LinkedHashMap<>();
    public final String marker = "rin-" + UUID.randomUUID().toString().substring(0, 8);
    public final String aliasTerm = "Сапфір-" + marker;
    public final String bothTerm = "Спільно-" + marker;
    public final String flightTerm = "Політ-" + marker;
    public final List<String> aliases = List.of("Накладна " + aliasTerm + " Перша", "Інша " + aliasTerm + " Друга");
    public ResourceResponse aliasOnly, both, plain, hidden;
    public StorageResponse restricted, control;

    public ResourceInvoiceNamesFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        resources = new ResourceFixture(context, api);
        storages = new StorageFixture(context, api);
        regions = new StorageRegionFixture(context, api);
    }

    @Step("Arrange: власні root/restricted/control, чотири ресурси та ACCOUNTING/FLIGHT назви")
    public void prepare() {
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        aliasOnly = resource(marker + " Каталог");
        both = resource(bothTerm);
        plain = resource(marker + " Без назв");
        hidden = resource(marker + " Прихований");
        for (String name : aliases) mapping(aliasOnly, "ACCOUNTING", name);
        mapping(aliasOnly, "FLIGHT", flightTerm);
        mapping(both, "ACCOUNTING", "Накладна " + bothTerm);
        mapping(hidden, "ACCOUNTING", "Прихована " + aliasTerm);

        var root = location(storages.createRootStorage("invoice-names-parent"));
        restricted = location(storages.createStorage(StorageDataFactory.restrictedUnitStorage(
                root.getId(), "invoice-names-scope").build()));
        control = location(storages.createStorage(StorageDataFactory.restrictedUnitStorage(
                root.getId(), "invoice-names-control").build()));
        regionId = regions.createRegion(restricted, StorageAccessMode.RESOURCES, "invoice-names-region").getId();
        regions.addRegionMembers(regionId, restricted.getId());
        regions.addRegionResources(regionId, aliasOnly.getId(), both.getId(), plain.getId());
        for (var value : owned) {
            snapshots.put(value.getId(), rawResource(value.getId()));
            mappingSnapshots.put(value.getId(), mappings(value.getId(), "ACCOUNTING"));
        }
        Allure.addAttachment("Owned invoice-name data", "text/plain", "marker=" + marker
                + " resources=" + owned.stream().map(ResourceResponse::getId).toList()
                + " locations=" + locationIds + " mappings=" + mappingIds);
    }

    private ResourceResponse resource(String prefix) {
        var result = resources.createUniqueResource(prefix);
        owned.add(result);
        return result;
    }

    private StorageResponse location(StorageResponse value) { locationIds.add(value.getId()); return value; }

    private void mapping(ResourceResponse resource, String source, String name) {
        var body = ResourceReconciliationRequest.builder().source(source).externalName(name)
                .externalId(marker + "-" + UUID.randomUUID()).resourceIds(List.of(resource.getId())).build();
        var response = api.execute(ApiEndpointDefinition.RESOURCE_RECONCILIATION_CREATE, UserRole.ADMIN, body);
        assertThat(response.statusCode()).isEqualTo(200);
        for (Object id : response.jsonPath().getList("id")) mappingIds.add(((Number) id).longValue());
        assertThat(mappings(resource.getId(), source)).extracting(row -> row.get("externalName")).contains(name);
    }

    public List<Map<String, Object>> mappings(long resourceId, String source) {
        var response = api.execute(ApiEndpointDefinition.RESOURCE_RECONCILIATION_GET_FOR_RESOURCE,
                UserRole.ADMIN, null, resourceId, source);
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("");
    }

    @Step("GET каталог: scope={scope}, name={term}, page={page}, size={size}")
    public Response list(Long scope, String term, int page, int size) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("name", term);
        query.put("isActive", true);
        query.put("page", page);
        query.put("size", size);
        query.put("sort", "name,ASC");
        if (scope != null) query.put("storageId", scope);
        var response = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.ADMIN, query);
        assertThat(response.statusCode()).isEqualTo(200);
        Allure.addAttachment("Catalogue " + term + " scope=" + scope, "application/json", response.asString());
        return response;
    }

    public static List<Long> ids(Response response) {
        return response.jsonPath().getList("content.id", Long.class);
    }

    public Map<String, Object> rawResource(long id) {
        var response = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, id);
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getMap("");
    }

    @Step("Readback: каталог, сусідні ресурси та ACCOUNTING mappings не змінені")
    public void assertUnchanged() {
        snapshots.forEach((id, before) -> assertThat(rawResource(id)).as("resource %s unchanged", id).isEqualTo(before));
        mappingSnapshots.forEach((id, before) -> assertThat(mappings(id, "ACCOUNTING"))
                .as("mappings of %s unchanged", id).containsExactlyInAnyOrderElementsOf(before));
    }

    @Step("Cleanup: видалити власні mappings/region, архівувати ресурси й локації; повторний GET")
    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        for (long id : mappingIds) attempt(failures, () -> assertThat(api.execute(
                ApiEndpointDefinition.RESOURCE_RECONCILIATION_DELETE_BY_ID, UserRole.ADMIN, null, id)
                .statusCode()).isBetween(200, 299));
        for (var value : owned) attempt(failures, () -> {
            assertThat(mappings(value.getId(), "ACCOUNTING")).isEmpty();
            assertThat(mappings(value.getId(), "FLIGHT")).isEmpty();
            assertThat(resources.deactivate(UserRole.ADMIN, value.getId()).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, value.getId()).getActive()).isFalse();
            Allure.addAttachment("Cleanup resource " + value.getId(), "active=false; mappings=[]");
        });
        attempt(failures, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        if (regionId != null) attempt(failures, () -> {
            assertThat(api.execute(ApiEndpointDefinition.STORAGE_REGION_GET_BY_ID, UserRole.ADMIN, null, regionId)
                    .statusCode()).isEqualTo(404);
            Allure.addAttachment("Cleanup region " + regionId, "GET=404");
        });
        for (long id : locationIds) attempt(failures, () -> {
            assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
            Allure.addAttachment("Cleanup location " + id, "active=false");
        });
        if (!failures.isEmpty()) {
            var error = new AssertionError("Invoice names cleanup failed");
            failures.forEach(error::addSuppressed);
            throw error;
        }
    }

    private static void attempt(List<Throwable> failures, Runnable action) {
        try { action.run(); } catch (Exception | AssertionError error) { failures.add(error); }
    }
}
