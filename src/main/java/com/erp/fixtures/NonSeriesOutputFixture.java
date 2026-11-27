package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.*;
import io.qameta.allure.*;
import io.restassured.response.Response;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own locations and raw stock; all accepted writes tracked before assertions. */
public class NonSeriesOutputFixture {
    public final String marker = "nsp-output-" + UUID.randomUUID();
    public final ApiExecutor api;
    public final StorageFixture storages;
    public final UserFixture users;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final StorageRegionFixture regions;
    private final TestContext context;
    private final List<Long> locations = new ArrayList<>();
    private final Set<Long> resourceIds = new LinkedHashSet<>();
    private final Map<Long, NonSeriesProductionResponse> records = Collections.synchronizedMap(new LinkedHashMap<>());
    public StorageResponse a, control;
    public ResourceResponse raw;
    public EquipmentCategoryResponse category;

    public NonSeriesOutputFixture(TestContext context, ApiExecutor api) {
        this.context = context; this.api = api;
        storages = new StorageFixture(context, api); users = new UserFixture(context, api);
        resources = new ResourceFixture(context, api); inventory = new InventoryFixture(context, api);
        regions = new StorageRegionFixture(context, api);
    }

    @Step("Створити ізольовані локації з PRODUCE/EQUIPMENT та власну сировину")
    public void prepare() {
        a = location("main"); control = location("control");
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        raw = resources.createUniqueResource(marker + "-raw-"); resourceIds.add(raw.getId());
        inventory.resetResourceStock(a.getId(), raw.getId(), 20, UserRole.ADMIN);
        inventory.resetResourceStock(control.getId(), raw.getId(), 9, UserRole.ADMIN);
        var response = api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_POST_CREATE, UserRole.ADMIN,
                EquipmentCategoryRequest.builder().name(marker).build());
        if (response.statusCode() >= 200 && response.statusCode() < 300)
            category = response.as(EquipmentCategoryResponse.class);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(201);
    }

    private StorageResponse location(String suffix) {
        var result = storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + "-" + suffix + "-"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.INTERNAL)
                .features(Set.of(LocationFeature.PRODUCE, LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT))
                .accessMode(StorageAccessMode.FULL_ACCESS).build());
        locations.add(result.getId());
        Allure.addAttachment("Owned output location", result.toString());
        return result;
    }

    public NonSeriesProductionRequest request(NonSeriesProductKind kind) {
        var body = NonSeriesProductionRequest.builder().productKind(kind).storageId(a.getId())
                .start(LocalDate.now(ZoneId.of("Europe/Kyiv"))).end(LocalDate.now(ZoneId.of("Europe/Kyiv")))
                .workerQty(1).amount(BigDecimal.valueOf(2)).description(marker)
                .resourceUsageList(List.of(NonSeriesProductionDataFactory.usage(raw.getId(), 3))).build();
        switch (kind) {
            case NONE -> body.setProduct(marker + "-name");
            case STOCK -> body.setNewProduct(NonSeriesProductRequest.builder().name(marker + "-product")
                    .measurementUnitId(context.get(ContextKey.SHARED_UNIT_ID))
                    .categoryId(context.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID)).build());
            case EQUIPMENT -> body.setEquipment(NonSeriesEquipmentRequest.builder().modelName(marker)
                    .categoryId(category.getId()).serialNumbers(List.of(marker + "-1", marker + "-2")).build());
        }
        return body;
    }

    public Response post(NonSeriesProductionRequest body, UserRole role) {
        var result = api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_POST_CREATE, role, body);
        track(result); return result;
    }

    public synchronized void track(Response response) {
        if (response.statusCode() < 200 || response.statusCode() >= 300) return;
        var record = response.as(NonSeriesProductionResponse.class);
        records.put(record.getId(), record);
        if (record.getProductResource() != null) resourceIds.add(record.getProductResource().getId());
        Allure.addAttachment("Owned output production", record.toString());
    }

    public NonSeriesProductionResponse read(long id) {
        var response = api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN, null, id, a.getId());
        ok(response); return response.as(NonSeriesProductionResponse.class);
    }

    public double stock(long location, long resource) { return inventory.getResourceStock(location, resource, UserRole.ADMIN); }

    public Response equipment(long location) {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_PAGE, UserRole.ADMIN,
                Map.of("storageIds", List.of(location), "nonSeries", true, "size", 100));
        ok(response); return response;
    }

    public List<EquipmentModelResponse> models() {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_MODELS_GET_PAGE, UserRole.ADMIN,
                Map.of("modelName", marker, "size", 100));
        ok(response);
        return response.as(EquipmentModelPageResponse.class).getContent().stream()
                .filter(model -> marker.equals(model.getName())).toList();
    }

    public Response journal(long location) {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_ALL, UserRole.ADMIN,
                Map.of("storageIds", List.of(location), "size", 100));
        ok(response); return response;
    }

    @Step("Повторний GET: режим, точний результат, сировина й контрольна локація")
    public void assertResult(NonSeriesProductionResponse created, NonSeriesProductKind kind, double rawRemaining) {
        assertResult(created, kind, rawRemaining, 2);
    }

    public void assertResult(NonSeriesProductionResponse created, NonSeriesProductKind kind, double rawRemaining, double outputStock) {
        var saved = read(created.getId());
        assertThat(saved.getProductKind()).isEqualTo(kind);
        assertThat(saved.getProduct()).isEqualTo(created.getProduct());
        assertThat(saved.getAmount()).isEqualByComparingTo("2");
        assertThat(saved.getResourceUsageList()).singleElement().satisfies(usage -> {
            assertThat(usage.getResource().getId()).isEqualTo(raw.getId());
            assertThat(usage.getAmount()).isEqualByComparingTo("3");
        });
        assertThat(stock(a.getId(), raw.getId())).isEqualTo(rawRemaining);
        assertThat(stock(control.getId(), raw.getId())).isEqualTo(9);
        assertThat(equipment(control.getId()).jsonPath().getList("content")).isEmpty();
        if (kind == NonSeriesProductKind.STOCK) {
            assertThat(saved.getProductResource()).isNotNull();
            assertThat(saved.getProductBatchUuid()).isNotNull();
            assertThat(stock(a.getId(), saved.getProductResource().getId())).isEqualTo(outputStock);
            assertThat(stock(control.getId(), saved.getProductResource().getId())).isZero();
            assertThat(resources.getById(UserRole.ADMIN, saved.getProductResource().getId()).getNonSeries()).isTrue();
            var batches = com.erp.utils.helpers.ProductionStockAssertions.queryBatches(api, a.getId(), UserRole.ADMIN,
                    saved.getProductResource().getId(), true, saved.getProductBatchName());
            assertThat(batches.stream().filter(b -> saved.getProductBatchUuid().equals(b.getBatchUuid())).toList())
                    .singleElement().satisfies(batch -> assertThat(batch.getAmount()).isEqualTo(2.0));
            assertThat(saved.getEquipment()).isEmpty();
        } else {
            assertThat(saved.getProductResource()).isNull();
            assertThat(saved.getProductBatchUuid()).isNull();
        }
        var stockRows = inventory.listItems(a.getId(), UserRole.ADMIN);
        var catalog = api.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.ADMIN,
                Map.of("name", saved.getProduct(), "includeNonSeries", true, "isActive", true, "size", 100));
        ok(catalog);
        assertThat(com.erp.utils.helpers.DatabaseIntegrityValidator.extractList(catalog, ResourceResponse.class).stream()
                .filter(r -> saved.getProduct().equals(r.getName())).toList())
                .hasSize(kind == NonSeriesProductKind.STOCK ? 1 : 0);
        assertThat(stockRows).allSatisfy(row -> assertThat(row.getResource().getId())
                .isIn(raw.getId(), kind == NonSeriesProductKind.STOCK ? saved.getProductResource().getId() : raw.getId()));
        if (kind == NonSeriesProductKind.EQUIPMENT) {
            assertThat(saved.getEquipment()).hasSize(2);
            assertThat(saved.getEquipment()).extracting(EquipmentSimpleResponse::getInventoryNumber).doesNotHaveDuplicates().doesNotContainNull();
            assertThat(saved.getEquipment()).extracting(EquipmentSimpleResponse::getSerialNumber).containsExactlyInAnyOrder(marker + "-1", marker + "-2");
            assertThat(equipment(a.getId()).jsonPath().getList("content.id", Long.class))
                    .containsExactlyInAnyOrderElementsOf(saved.getEquipment().stream().map(EquipmentSimpleResponse::getId).toList());
        } else assertThat(equipment(a.getId()).jsonPath().getList("content")).isEmpty();
        Allure.addAttachment("Persisted output and stock", saved + "; raw=" + rawRemaining + "; control=9");
    }

    public void delete(long id) {
        var record = records.get(id);
        ok(api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE, UserRole.ADMIN, null, id, a.getId()));
        assertThat(api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN, null, id, a.getId()).statusCode()).isIn(400, 404);
        for (var item : record.getEquipment())
            assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, item.getId()).statusCode()).isIn(400, 404);
        records.remove(id);
    }

    @Step("Cleanup власних виробництв, обладнання, запасів, ресурсів, категорії та локацій з GET")
    public void cleanup() {
        var errors = new ArrayList<String>();
        attempt(errors, users::deactivateTrackedUsers);
        for (long id : List.copyOf(records.keySet()).reversed()) attempt(errors, () -> delete(id));
        // Keep recoverable state if an output could not be rolled back.
        assertThat(errors).as("Output cleanup prerequisite; marker=" + marker + "; records=" + records.keySet()).isEmpty();
        for (long location : locations) for (long resource : resourceIds) attempt(errors, () -> {
            inventory.removeResourceFromStorage(location, resource, UserRole.ADMIN);
            assertThat(stock(location, resource)).isZero();
        });
        for (long resource : resourceIds) attempt(errors, () -> {
            ok(resources.deactivate(UserRole.ADMIN, resource));
            assertThat(resources.getById(UserRole.ADMIN, resource).getActive()).isFalse();
        });
        // The unique model is a dictionary entry independent of the produced items.
        attempt(errors, () -> {
            for (var model : models()) {
                var archived = api.execute(ApiEndpointDefinition.EQUIPMENT_MODEL_ARCHIVE, UserRole.ADMIN, null, model.getId());
                assertThat(archived.statusCode()).as(archived.asString()).isEqualTo(204);
                assertThat(models()).anySatisfy(saved -> {
                    assertThat(saved.getId()).isEqualTo(model.getId());
                    assertThat(saved.getStatus()).isEqualTo("ARCHIVED");
                    assertThat(saved.getEquipmentCount()).isZero();
                });
            }
        });
        if (category != null) attempt(errors, () -> {
            var removed = api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_DELETE, UserRole.ADMIN, null, category.getId());
            assertThat(removed.statusCode()).as(removed.asString()).isEqualTo(204);
            assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_GET_BY_ID, UserRole.ADMIN, null, category.getId()).statusCode()).isIn(400, 404);
        });
        attempt(errors, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        for (long id : locations) attempt(errors, () -> assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse());
        Allure.addAttachment("NSP output cleanup", "marker=" + marker + "; locations=" + locations + "; errors=" + errors);
        assertThat(errors).as("Cleanup " + marker).isEmpty();
    }

    private static void attempt(List<String> errors, Runnable action) { try { action.run(); } catch (RuntimeException | AssertionError e) { errors.add(e.toString()); } }
    public static void ok(Response response) { assertThat(response.statusCode()).as(response.asString()).isEqualTo(200); }
}
