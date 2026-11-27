package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.*;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/** Real completed inventories on one owned location with a separate owned stock source. */
public class InventoryNameFilterFixture {
    private final ApiExecutor executor;
    private final String completionComment;
    public final InventoryFixture inventory;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final List<ResourceResponse> created = new ArrayList<>();
    public final String marker = "inv-name-" + UUID.randomUUID().toString().substring(0, 8);
    public StorageResponse storage;
    public ResourceResponse alpha, beta, cable;
    public InventoryProcessResponse mixed, cableOnly, manual, rejected;
    private StorageResponse stockSource;
    private Long pendingTransferId;
    private Map<Long, InventoryProcessResponse> baseline;

    public InventoryNameFilterFixture(TestContext context, ApiExecutor executor) {
        this(context, executor, null);
    }

    public InventoryNameFilterFixture(TestContext context, ApiExecutor executor, String completionComment) {
        this.executor = executor;
        this.completionComment = completionComment;
        inventory = new InventoryFixture(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
    }

    public void arrange() {
        storage = storages.createUniqueStorage(marker + "-");
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        alpha = resource(marker + " Акумулятор А-");
        beta = resource(marker + " Акумулятор Б-");
        cable = resource(marker + " Кабель-");
        seedStock();
        mixed = complete(Map.of(alpha.getId(), 12.25, beta.getId(), 6.5, cable.getId(), 14.0));
        cableOnly = complete(Map.of(alpha.getId(), 12.25, beta.getId(), 6.5, cable.getId(), 15.0));
        manual = inventory.requestInventory(storage.getId(), UserRole.ADMIN, marker + " manual");
        inventory.approveInventory(storage.getId(), UserRole.ADMIN, marker);
        inventory.closeSession(storage.getId());
        rejected = inventory.requestInventory(storage.getId(), UserRole.ADMIN, marker + " rejected");
        inventory.rejectInventory(storage.getId(), UserRole.ADMIN, marker);
        baseline = processes(Map.of()).stream().collect(Collectors.toMap(InventoryProcessResponse::getId, p -> p));
        assertThat(baseline.keySet()).containsExactlyInAnyOrder(mixed.getId(), cableOnly.getId(), manual.getId(), rejected.getId());
        assertDiff(baseline.get(mixed.getId()), Map.of(alpha.getId(), 2.25, beta.getId(), -3.5, cable.getId(), 4.0));
        assertDiff(baseline.get(cableOnly.getId()), Map.of(cable.getId(), 1.0));
    }

    private ResourceResponse resource(String name) {
        var result = resources.createUniqueResource(name);
        created.add(result);
        return result;
    }

    @Step("Підготувати початковий залишок на окремому складі й перемістити його на тестову локацію")
    private void seedStock() {
        stockSource = storages.createUniqueStorage(marker + "-stock-");
        Map<Long, Double> startingStock = Map.of(alpha.getId(), 10.0, beta.getId(), 10.0, cable.getId(), 10.0);
        inventory.openSession(stockSource.getId());
        try {
            inventory.conductInventory(stockSource.getId(), UserRole.ADMIN, InventoryDataFactory.seedAmounts(startingStock));
        } finally {
            inventory.closeSession(stockSource.getId());
        }

        var items = startingStock.entrySet().stream()
                .map(entry -> RelocationDataFactory.usage(entry.getKey(), entry.getValue())).toList();
        var request = RelocationDataFactory.buildSendMultiItem(stockSource.getId(), storage.getId(), items, marker + "-stock");
        var sent = relocations.sendRaw(UserRole.ADMIN, request);
        assertThat(sent.statusCode()).as("Transfer fixture stock: %s", sent.asString()).isBetween(200, 299);
        pendingTransferId = sent.jsonPath().getLong("id");
        assertThat(pendingTransferId).isNotNull();
        if (RelocationState.CREATED.name().equals(sent.jsonPath().getString("state"))) {
            finishStockTransfer();
        } else {
            assertThat(sent.jsonPath().getString("state")).isEqualTo(RelocationState.AUTO_FINISHED.name());
            pendingTransferId = null;
        }
        assertThat(stockAmounts()).as("Opening stock on the location under test").isEqualTo(startingStock);
    }

    private void finishStockTransfer() {
        var accepted = relocations.resolve(UserRole.ADMIN, pendingTransferId, storage.getId(), RelocationState.FINISHED);
        assertThat(accepted.getState()).isEqualTo(RelocationState.FINISHED);
        pendingTransferId = null;
    }

    private InventoryProcessResponse complete(Map<Long, Double> amounts) {
        var process = inventory.requestInventory(storage.getId(), UserRole.ADMIN, marker);
        inventory.approveInventory(storage.getId(), UserRole.ADMIN, marker);
        var request = InventoryDataFactory.seedAmounts(amounts);
        request.setComment(completionComment);
        inventory.conductInventory(storage.getId(), UserRole.ADMIN, request);
        return process;
    }

    public Map<String, Object> filters(Map<String, ?> extra) {
        var params = new HashMap<String, Object>();
        params.put("parentStorageId", storage.getId());
        params.put("states", List.of("CLOSED", "REJECTED"));
        params.putAll(extra);
        return params;
    }

    public Response list(Map<String, ?> extra) {
        var params = filters(Map.of("size", 100, "page", 0, "sort", "id,asc"));
        params.putAll(extra);
        var response = executor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_INVENTORY_PROCESSES_GET,
                UserRole.ADMIN, params);
        assertThat(response.statusCode()).isEqualTo(200);
        return response;
    }

    public List<InventoryProcessResponse> processes(Map<String, ?> extra) {
        return list(extra).jsonPath().getList("content", InventoryProcessResponse.class);
    }

    public Response export(Map<String, ?> extra) {
        var response = executor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_INVENTORY_PROCESSES_EXPORT_GET,
                UserRole.ADMIN, filters(extra));
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.header("Content-Disposition")).contains("attachment", ".xlsx");
        return response;
    }

    public static void assertDiff(InventoryProcessResponse process, Map<Long, Double> expected) {
        var actual = new HashMap<Long, Double>();
        for (var row : process.getDiff()) {
            if (row.path("resourceId").isNull()) continue;
            assertThat(actual.put(row.path("resourceId").asLong(), row.path("diffAmount").asDouble()))
                    .as("No duplicate resource in process %s", process.getId()).isNull();
        }
        assertThat(actual).as("Exact filtered differences for process %s", process.getId()).isEqualTo(expected);
    }

    public void assertUnchanged() {
        if (baseline == null) return;
        var current = processes(Map.of()).stream().collect(Collectors.toMap(InventoryProcessResponse::getId, p -> p));
        assertThat(current).isEqualTo(baseline);
        assertThat(stockAmounts()).isEqualTo(Map.of(alpha.getId(), 12.25, beta.getId(), 6.5, cable.getId(), 15.0));
    }

    private Map<Long, Double> stockAmounts() {
        return storages.getById(UserRole.ADMIN, storage.getId()).getItems().stream()
                .collect(Collectors.toMap(i -> i.getResource().getId(), StorageItemResponse::getAmount));
    }

    public void cleanup() {
        var errors = new ArrayList<Throwable>();
        if (pendingTransferId != null) attempt(errors, () -> {
            if (relocations.findInTransitById(UserRole.ADMIN, stockSource.getId(), pendingTransferId) != null) {
                finishStockTransfer();
            }
        });
        var locations = Arrays.asList(storage, stockSource);
        for (var location : locations) {
            if (location == null) continue;
            attempt(errors, () -> inventory.ensureClosed(location.getId()));
            for (var resource : created) attempt(errors, () ->
                    inventory.removeResourceFromStorage(location.getId(), resource.getId(), UserRole.ADMIN));
        }
        for (var resource : created) attempt(errors, () -> assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299));
        for (var location : locations) {
            if (location != null) attempt(errors, () ->
                    assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue());
        }
        if (!errors.isEmpty()) {
            var error = new AssertionError("Inventory name filter fixture cleanup failed");
            errors.forEach(error::addSuppressed);
            throw error;
        }
    }

    private void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError error) { errors.add(error); }
    }
}
