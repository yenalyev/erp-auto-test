package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.ResourceDataFactory;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.math.BigDecimal;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own catalogue, production location and empty control location; no configured location IDs. */
public class ProductWeightFixture {
    private final ApiExecutor api;
    private final TestContext context;
    private final ResourceFixture resources;
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final TechnologicalMapFixture maps;
    private final InventoryFixture inventory;
    private final List<Long> resourceIds = new ArrayList<>();
    private final List<Long> mapIds = new ArrayList<>();
    private final List<Long> storageIds = new ArrayList<>();
    private final Map<Long, Map<String, Object>> snapshots = new LinkedHashMap<>();
    public ResourceResponse product, input, control;
    public Long storageId, controlStorageId;
    private boolean stocked;

    public ProductWeightFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        this.context = context;
        resources = new ResourceFixture(context, api);
        storages = new StorageFixture(context, api);
        regions = new StorageRegionFixture(context, api);
        maps = new TechnologicalMapFixture(context, api);
        inventory = new InventoryFixture(context, api);
    }

    @Step("Arrange ваги: власні ресурси та ізольовані production/control локації")
    public void arrange(String propertyWeight) {
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        long parent = storages.createRootStorage("weight-parent").getId();
        storageIds.add(parent);
        storageId = storages.createProductionStorage(parent, "weight-production").getId();
        storageIds.add(storageId);
        controlStorageId = storages.createChildStorage(parent, "weight-control").getId();
        storageIds.add(controlStorageId);
        product = createResource("weight-product-", propertyWeight);
        input = createResource("weight-input-", null);
        control = createResource("weight-sibling-", "888");
    }

    private ResourceResponse createResource(String prefix, String weight) {
        var request = ResourceDataFactory.uniqueResource(prefix,
                context.get(ContextKey.SHARED_UNIT_ID), context.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID))
                .toBuilder().properties(weight == null ? List.of() : List.of(
                        ResourcePropertyRequest.builder().name("Вага, г").value(weight).build())).build();
        var response = api.execute(ApiEndpointDefinition.RESOURCE_CREATE, UserRole.ADMIN, request);
        assertThat(response.statusCode()).isEqualTo(200);
        var result = response.as(ResourceResponse.class);
        resourceIds.add(result.getId());
        snapshots.put(result.getId(), rawResource(result.getId()));
        return result;
    }

    @Step("Створити PRODUCTION карту: output min={min}, max={max}; перечитати збережене")
    public TechnologicalMapResponse map(String min, String max) {
        var spec = min == null && max == null ? null : WeightSpec.builder()
                .minWeight(min == null ? null : new BigDecimal(min))
                .maxWeight(max == null ? null : new BigDecimal(max)).build();
        var output = new ResourceUsageRequest(product.getId(), 1.0);
        output.setWeightSpec(spec);
        var incoming = new ResourceUsageRequest(input.getId(), 1.0);
        if (spec != null) {
            BigDecimal mid = spec.getMinWeight() != null && spec.getMaxWeight() != null
                    ? spec.getMinWeight().add(spec.getMaxWeight()).divide(BigDecimal.valueOf(2))
                    : spec.getMinWeight() != null ? spec.getMinWeight() : spec.getMaxWeight();
            incoming.setWeightSpec(WeightSpec.builder().weight(mid).build());
        }
        var request = TechnologicalMapDataFactory.createProductionMapWithStorages("weight-map",
                List.of(incoming), List.of(output), Set.of(storageId)).build();
        var result = maps.createTechMapWithRequest(UserRole.ADMIN, request);
        mapIds.add(result.getId());
        var saved = maps.getById(UserRole.ADMIN, result.getId(), storageId);
        assertThat(saved.getOutput()).hasSize(1);
        assertThat(saved.getOutput().getFirst().getResource().getId()).isEqualTo(product.getId());
        var actual = saved.getOutput().getFirst().getWeightSpec();
        if (spec != null) {
            assertThat(actual).isNotNull();
            if (spec.getMinWeight() != null) assertThat(actual.getMinWeight()).isEqualByComparingTo(spec.getMinWeight());
            if (spec.getMaxWeight() != null) assertThat(actual.getMaxWeight()).isEqualByComparingTo(spec.getMaxWeight());
        } else if (actual != null) {
            assertThat(actual.getMinWeight()).isNull();
            assertThat(actual.getMaxWeight()).isNull();
        }
        return saved;
    }

    @Step("Seed: 3 вироби, 5 контрольних ресурсів, 7 inputs; контрольна локація порожня")
    public void stock() {
        stocked = true; // cleanup must also handle a partially completed seed.
        inventory.resetResourceStock(storageId, product.getId(), 3, UserRole.ADMIN);
        inventory.resetResourceStock(storageId, control.getId(), 5, UserRole.ADMIN);
        inventory.resetResourceStock(storageId, input.getId(), 7, UserRole.ADMIN);
    }

    @Step("GET resources includeFields=productWeight для ресурсу {id}")
    public ResourceResponse listed(long id) {
        String name = resources.getById(UserRole.ADMIN, id).getName();
        var response = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.ADMIN,
                Map.of("name", name, "includeFields", "productWeight", "size", 50));
        assertThat(response.statusCode()).isEqualTo(200);
        List<ResourceResponse> rows = response.jsonPath().getList("content", ResourceResponse.class);
        assertThat(rows).extracting(ResourceResponse::getId).contains(id);
        return rows.stream().filter(r -> r.getId() == id).findFirst().orElseThrow();
    }

    @Step("GET inventory ({hierarchy}) — перевірити вагу, кількості та ізоляцію")
    public List<MultiLocationStorageItemResponse> stockRows(boolean hierarchy) {
        var response = hierarchy ? inventory.getHierarchyInventory(storageId, UserRole.ADMIN)
                : inventory.getMultiLocationInventory(UserRole.ADMIN, storageId.toString());
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content", MultiLocationStorageItemResponse.class);
    }

    @Step("GET readback: сусідні ресурси, кількості та контрольна локація незмінні")
    public void assertUnchanged() {
        snapshots.forEach((id, before) -> assertThat(rawResource(id)).as("resource %s unchanged", id).isEqualTo(before));
        assertThat(listed(control.getId()).getProductWeight()).isEqualTo(888L);
        assertThat(listed(input.getId()).getProductWeight()).isNull();
        if (stocked) {
            var amounts = inventory.listItems(storageId, UserRole.ADMIN);
            for (var expected : Map.of(product.getId(), 3.0, control.getId(), 5.0, input.getId(), 7.0).entrySet()) {
                assertThat(amounts.stream().filter(i -> i.getResource().getId().equals(expected.getKey()))
                        .findFirst().orElseThrow().getAmount()).isEqualTo(expected.getValue());
            }
            var empty = inventory.getHierarchyInventory(controlStorageId, UserRole.ADMIN);
            assertThat(empty.statusCode()).isEqualTo(200);
            assertThat(empty.jsonPath().getList("content")).isEmpty();
        }
    }

    private Map<String, Object> rawResource(long id) {
        var response = api.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, String.valueOf(id));
        assertThat(response.statusCode()).isEqualTo(200);
        Map<String, Object> result = new LinkedHashMap<>(response.jsonPath().getMap(""));
        // Map creation intentionally changes these relationships, not catalogue attributes.
        result.remove("outputOfTechMaps");
        result.remove("ingredientOfTechMaps");
        return result;
    }

    @Step("Cleanup ваги: обнулити власні запаси, архівувати карти/ресурси/локації, повторити GET")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        if (stocked && storageId != null) attempt(errors, () -> inventory.clearStock(storageId));
        var reverseMaps = new ArrayList<>(mapIds);
        Collections.reverse(reverseMaps);
        for (Long id : reverseMaps) attempt(errors, () -> {
            assertThat(maps.deactivateTechMap(UserRole.ADMIN, id, storageId).statusCode()).isBetween(200, 299);
        });
        for (Long id : resourceIds) attempt(errors, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, id).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
            Allure.addAttachment("Cleanup verified resource " + id, "active=false");
        });
        attempt(errors, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        for (Long id : storageIds) attempt(errors, () -> {
            if (!TestArtifactCleanup.shouldSkipApiCleanup()) {
                retryStorageArchive(id);
            }
            assertThat(storages.getById(UserRole.ADMIN, id).getActive())
                    .as("Cleanup storage %s is inactive", id).isFalse();
            Allure.addAttachment("Cleanup verified storage " + id, "active=false");
        });
        if (!errors.isEmpty()) {
            var failure = new AssertionError("Product weight cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }

    private void retryStorageArchive(Long id) {
        // The hierarchy updates asynchronously after a child is archived.
        for (int retry = 0; retry < 6; retry++) {
            if (storages.archiveStorage(UserRole.ADMIN, id)) {
                return;
            }
            if (retry == 5) {
                break;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException error) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting to archive storage " + id, error);
            }
        }
    }

    private static void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (Throwable error) { errors.add(error); }
    }
}
