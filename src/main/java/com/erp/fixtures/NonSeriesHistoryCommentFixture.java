package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.NonSeriesProductionStatus;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.StorageKind;
import com.erp.enums.StorageRelation;
import com.erp.enums.UserRole;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.time.LocalDate;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Each method owns two dynamic locations and all resource/operation IDs it creates. */
public class NonSeriesHistoryCommentFixture {
    private final ApiExecutor executor;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final RelocationFixture relocations;
    private final NonSeriesProductionFixture production;
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final List<Long> locations = new ArrayList<>();
    public Long storageId;
    public Long otherStorageId;
    public final List<ResourceResponse> items = new ArrayList<>();
    private final List<Long> receives = new ArrayList<>();
    private final List<Long> products = new ArrayList<>();
    public NonSeriesProductionResponse main;
    public NonSeriesProductionResponse sibling;

    public NonSeriesHistoryCommentFixture(TestContext context, ApiExecutor executor) {
        this.executor = executor;
        resources = new ResourceFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
        production = new NonSeriesProductionFixture(context, executor);
        storages = new StorageFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
    }

    @Step("Підготувати два ресурси й дві незалежні несерійні операції")
    public void prepare(NonSeriesProductionStatus status, String description) {
        storageId = createLocation("nsp-hist-comment-main-");
        otherStorageId = createLocation("nsp-hist-comment-other-");
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        long supplier = RelocationStockSeeder.resolveSupplierStorageId();
        for (int i = 0; i < 2; i++) {
            ResourceResponse resource = resources.createUniqueResource("nsp-hist-comment-" + i + "-");
            items.add(resource);
            var response = executor.executeRelocationReceive(RelocationDataFactory.buildReceiveRequest(
                    supplier, storageId, resource.getId(), 30.0, RelocationDataFactory.uniqueBatchNumber()), UserRole.ADMIN);
            assertThat(response.statusCode()).isBetween(200, 299);
            receives.add(response.as(RelocationResponse.class).getId());
        }
        main = create(status, description, true);
        sibling = create(NonSeriesProductionStatus.IN_PROGRESS, "Опис сусідньої операції " + UUID.randomUUID(), false);
    }

    private Long createLocation(String prefix) {
        var created = storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(prefix))
                .kind(StorageKind.LOCATION)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.PRODUCE))
                .relation(StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS)
                .build());
        locations.add(created.getId());
        Allure.addAttachment("Dynamic history comment location", "id=" + created.getId() + "; name=" + created.getName());
        return created.getId();
    }

    private NonSeriesProductionResponse create(NonSeriesProductionStatus status, String description, boolean twoResources) {
        var usages = twoResources
                ? List.of(NonSeriesProductionDataFactory.usage(items.get(0).getId(), 2),
                          NonSeriesProductionDataFactory.usage(items.get(1).getId(), 3))
                : List.of(NonSeriesProductionDataFactory.usage(items.get(0).getId(), 1));
        var body = NonSeriesProductionDataFactory.buildCreateRequest(storageId, status,
                NonSeriesProductionDataFactory.uniqueProductName(), twoResources ? 2 : 1, usages)
                .toBuilder().end(LocalDate.now()).description(description).build();
        var response = executor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_POST_CREATE, UserRole.ADMIN, body);
        assertThat(response.statusCode()).isBetween(200, 299);
        var created = response.as(NonSeriesProductionResponse.class);
        products.add(created.getId());
        assertThat(read(created.getId()).getDescription()).isEqualTo(description);
        Allure.addAttachment("Created non-series history data", "id=" + created.getId()
                + "; storageId=" + storageId + "; description=" + description);
        return created;
    }

    public NonSeriesProductionResponse read(long id) {
        return production.getById(UserRole.ADMIN, id, storageId);
    }

    @Step("PUT зі snapshot GET: змінити тільки опис операції")
    public void changeDescription(String description) {
        var snapshot = read(main.getId());
        production.updateAs(UserRole.ADMIN, main.getId(),
                NonSeriesProductionFixture.toUpdateRequest(snapshot, storageId).toBuilder().description(description).build());
        main = read(main.getId());
        assertThat(main.getDescription()).isEqualTo(description);
    }

    @Step("Прочитати історію тільки власних ресурсів як {role}")
    public List<ResourceHistoryResponse> history(UserRole role) {
        return history(storageId, role);
    }

    public List<ResourceHistoryResponse> history(long location, UserRole role) {
        var group = inventory.parseOperationHistory(inventory.getOperationHistoryToday(location, role));
        var rows = group.getOperationHistoryList().stream()
                .filter(r -> r.getResource() != null && items.stream().anyMatch(i -> i.getId().equals(r.getResource().getId())))
                .toList();
        Allure.addAttachment("History rows: " + role + ", location=" + location, rows.toString());
        return rows;
    }

    public Map<Long, Double> stocks() {
        Map<Long, Double> result = new LinkedHashMap<>();
        for (var item : items) result.put(item.getId(), production.getResourceStock(UserRole.ADMIN, storageId, item.getId()));
        return result;
    }

    @Step("Cleanup: видалити лише власні виробництва, надходження, залишки й архівувати ресурси")
    public void cleanup() {
        List<String> errors = new ArrayList<>();
        for (Long id : products.reversed()) attempt(errors, () -> {
            production.deleteAs(UserRole.ADMIN, id, storageId);
            var response = executor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                    null, id.toString(), Long.toString(storageId));
            assertThat(response.statusCode()).as("Deleted production %s", id).isIn(400, 404);
        });
        for (Long id : receives.reversed()) attempt(errors, () -> relocations.deleteRelocation(UserRole.ADMIN, id, storageId));
        for (var item : items) {
            attempt(errors, () -> inventory.removeResourceFromStorage(storageId, item.getId(), UserRole.ADMIN));
            attempt(errors, () -> {
                assertThat(production.getResourceStock(UserRole.ADMIN, storageId, item.getId())).isZero();
                assertThat(resources.deactivate(UserRole.ADMIN, item.getId()).statusCode()).isBetween(200, 299);
                assertThat(resources.isPresentInDeactivatedPage(UserRole.ADMIN, item.getId(), item.getName())).isTrue();
            });
        }
        attempt(errors, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        for (Long id : locations) attempt(errors, () ->
                assertThat(storages.getById(UserRole.ADMIN, id).getActive()).as("Dynamic location %s archived", id).isFalse());
        Allure.addAttachment("NSP history comment cleanup", errors.isEmpty() ? "PASS: productions and receipts deleted, own stocks zero, resources and dynamic locations archived with readback" : String.join("\n", errors));
        assertThat(errors).as("Cleanup of NSP history comment data").isEmpty();
    }

    private static void attempt(List<String> errors, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { errors.add(e.toString()); }
    }
}
