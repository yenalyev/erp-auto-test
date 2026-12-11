package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.request.InventoryRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static com.erp.models.response.InventoryEventResponse.Type.REVERTED;
import static org.assertj.core.api.Assertions.assertThat;

/** All locations, including the parent and control, belong to this invocation. */
public class InventoryRevertFixture extends BaseFixture {
    public final InventoryFixture inventory;
    public final StorageFixture storages;
    private final ResourceFixture resources;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    public StorageResponse root, source, control;
    public ResourceResponse surplus, shortage, sibling, added;
    public InventoryProcessResponse process;
    public final String marker = "inv-revert-" + UUID.randomUUID().toString().substring(0, 8);
    private Map<Long, Double> controlStock;
    private List<InventoryProcessResponse> controlProcesses;
    private Map<Long, List<String>> originalBatches;
    private List<ResourceHistoryResponse> originalHistory;

    public InventoryRevertFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        inventory = new InventoryFixture(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
    }

    @Step("Arrange: власні root/source/control; A=10, B=5, C=7")
    public void prepare() {
        root = track(storages.createRootStorage(marker + "-root"));
        source = track(storages.createChildStorage(root.getId(), marker + "-source"));
        control = track(storages.createChildStorage(root.getId(), marker + "-control"));
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        surplus = resource("surplus"); shortage = resource("shortage");
        sibling = resource("sibling"); added = resource("added");
        inventory.openSession(source.getId());
        inventory.conductInventory(source.getId(), UserRole.ADMIN,
                com.erp.data.factories.inventory.InventoryDataFactory.seedAmounts(baseline()));
        inventory.openSession(control.getId());
        inventory.conductInventory(control.getId(), UserRole.ADMIN,
                com.erp.data.factories.inventory.InventoryDataFactory.seedAmounts(Map.of(surplus.getId(), 9.0)));
        controlStock = stock(control.getId());
        controlProcesses = processes(control.getId());
        originalBatches = batches();
        originalHistory = historyIds();
    }

    private StorageResponse track(StorageResponse storage) { locations.add(storage); return storage; }
    private ResourceResponse resource(String suffix) {
        var resource = resources.createUniqueResource(marker + "-" + suffix);
        ownedResources.add(resource);
        return resource;
    }
    public Map<Long, Double> baseline() {
        return Map.of(surplus.getId(), 10.0, shortage.getId(), 5.0, sibling.getId(), 7.0);
    }

    @Step("Arrange: request → open → count A=15, delete B, keep C=7, add D=3")
    public InventoryProcessResponse count() {
        return count(Map.of(surplus.getId(), 15.0, shortage.getId(), 0.0,
                sibling.getId(), 7.0, added.getId(), 3.0), true);
    }

    public InventoryProcessResponse count(Map<Long, Double> amounts, boolean removeShortage) {
        process = inventory.requestInventory(source.getId(), UserRole.ADMIN, marker + " request");
        inventory.approveInventory(source.getId(), UserRole.ADMIN, marker + " approval");
        inventory.conductInventory(source.getId(), UserRole.ADMIN,
                request(amounts, removeShortage));
        process = read(process.getId());
        assertThat(process.getState()).isEqualTo("CLOSED");
        amounts.forEach((id, amount) -> assertThat(stock(source.getId()).getOrDefault(id, 0.0)).isEqualTo(amount));
        return process;
    }

    /** Exact current client snapshot, including explicit row tombstone and versions. */
    public InventoryRequest request(Map<Long, Double> amounts, boolean removeShortage) {
        var snapshot = storages.getById(UserRole.ADMIN, source.getId()).getItems();
        var versions = snapshot.stream().collect(Collectors.toMap(i -> i.getResource().getId(),
                i -> Optional.ofNullable(i.getVersion()).orElse(0L)));
        return InventoryRequest.builder().comment(marker + " completed")
                .knownResourceIds(snapshot.stream().map(i -> i.getResource().getId()).toList())
                .resources(amounts.entrySet().stream().map(e -> ResourceUsageRequest.builder()
                        .resourceId(e.getKey()).amount(BigDecimal.valueOf(e.getValue()))
                        .version(versions.get(e.getKey()))
                        .removed(removeShortage && e.getKey().equals(shortage.getId()) ? true : null)
                        .build()).toList()).build();
    }

    @Step("API: скасувати process={id} на location={storageId} як {role}")
    public Response revert(long storageId, long id, UserRole role, String comment) {
        return apiExecutor.execute(ApiEndpointDefinition.STORAGE_INVENTORY_REVERT_POST, role,
                comment == null ? Map.of() : Map.of("comment", comment), String.valueOf(storageId), id);
    }
    public Response revert(String comment) { return revert(source.getId(), process.getId(), UserRole.ADMIN, comment); }

    public List<InventoryProcessResponse> processes(long id) {
        return inventory.listInventoryProcesses(UserRole.ADMIN,
                Map.of("parentStorageId", id, "page", 0, "size", 100, "sort", "id,asc"));
    }
    public InventoryProcessResponse read(long id) {
        return processes(source.getId()).stream().filter(p -> p.getId() == id).findFirst().orElseThrow();
    }
    public Map<Long, Double> stock(long id) {
        return storages.getById(UserRole.ADMIN, id).getItems().stream()
                .filter(i -> i.getAmount() != null && i.getAmount() != 0)
                .collect(Collectors.toMap(i -> i.getResource().getId(), StorageItemResponse::getAmount));
    }
    public Map<Long, List<String>> batches() {
        Map<Long, List<String>> result = new TreeMap<>();
        for (var r : ownedResources) {
            var rows = inventory.getBatchesByResource(source.getId(), r.getId(), UserRole.ADMIN).stream()
                    .filter(b -> b.getAmount() != null && b.getAmount() > 0)
                    .map(b -> b.getBatchUuid() + "|" + b.getBatchNumber() + "|" + b.getAmount()
                            + "|" + b.getDate() + "|" + b.getIsProduced())
                    .sorted().toList();
            if (!rows.isEmpty()) result.put(r.getId(), rows);
        }
        return result;
    }
    public List<ResourceHistoryResponse> historyIds() {
        var history = inventory.parseOperationHistory(inventory.getOperationHistoryToday(source.getId(), UserRole.ADMIN));
        return history.getOperationHistoryList().stream().sorted(Comparator.comparing(Object::toString)).toList();
    }
    @Step("GET: rollback точних залишків/партій/історії та ізоляція control")
    public void assertRestored() {
        assertThat(stock(source.getId())).isEqualTo(baseline());
        assertThat(batches()).isEqualTo(originalBatches);
        assertThat(historyIds()).isEqualTo(originalHistory);
        assertControl();
    }
    public void assertControl() {
        assertThat(stock(control.getId())).isEqualTo(controlStock);
        assertThat(processes(control.getId())).isEqualTo(controlProcesses);
        assertThat(stock(root.getId())).isEmpty();
    }
    public void assertRequested(String comment) {
        var saved = read(process.getId());
        assertThat(saved.getState()).isEqualTo("REQUESTED");
        assertThat(saved.getRequestedAt()).isEqualTo(process.getRequestedAt());
        assertThat(saved.getRequestedComment()).isEqualTo(process.getRequestedComment());
        assertThat(saved.getOpenedAt()).isNull(); assertThat(saved.getClosedAt()).isNull();
        assertThat(saved.getCompletedBy()).isNull();
        assertThat(saved.getResolutionBy()).isNull();
        assertThat(saved.getDiff() == null || saved.getDiff().isNull()
                || saved.getDiff().isArray() && saved.getDiff().isEmpty())
                .as("No persisted differences after revert (GET serializes SQL JSON null as [])").isTrue();
        var reverted = saved.lastEvent(REVERTED);
        assertThat(reverted.createdAt()).isNotNull();
        assertThat(reverted.createdBy()).isNotBlank();
        assertThat(reverted.comment()).isEqualTo(comment);
        assertThat(saved.getEvents()).startsWith(process.getEvents().toArray(InventoryEventResponse[]::new));
        assertThat(inventory.getInventoryState(source.getId(), UserRole.ADMIN).getState()).isEqualTo("REQUESTED");
    }

    @Step("Cleanup: обнулити й архівувати лише створені локації; повторний GET")
    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        for (var location : locations.reversed()) {
            try {
                inventory.ensureClosed(location.getId());
                assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
                assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
                Allure.addAttachment("cleanup verified", "text/plain", "archived location " + location.getId());
            } catch (Throwable error) { failures.add(error); }
        }
        for (var resource : ownedResources) {
            try { assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200); }
            catch (Throwable error) { failures.add(error); }
        }
        if (!failures.isEmpty()) {
            var error = new AssertionError("Inventory revert cleanup failed");
            failures.forEach(error::addSuppressed); throw error;
        }
    }
}
