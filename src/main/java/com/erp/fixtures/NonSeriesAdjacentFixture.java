package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.models.common.DefectBatchItem;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.qameta.allure.*;
import io.restassured.response.Response;

import java.math.BigDecimal;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Real NSP output, exact batch provenance, and dependency-ordered cleanup. */
public class NonSeriesAdjacentFixture extends NonSeriesTransferFixture {
    public final RelocationFixture moves;
    private final Map<Long, Long> defects = Collections.synchronizedMap(new LinkedHashMap<>());
    private final Map<Long, Long> writeOffs = new LinkedHashMap<>();
    private final Set<Long> inventoryLocations = new LinkedHashSet<>();
    private final Map<Long, Long> techMaps = new LinkedHashMap<>();
    private final Set<Long> orders = new LinkedHashSet<>();

    public NonSeriesAdjacentFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        moves = new RelocationFixture(context, api);
    }

    /** Current UI STOCK edit payload, copied from the persisted record, changing only description. */
    public NonSeriesProductionRequest descriptionRequest(NonSeriesProductionResponse snapshot, String description) {
        return NonSeriesProductionRequest.builder().productKind(snapshot.getProductKind())
                .productResourceId(snapshot.getProductResource().getId()).storageId(snapshot.getStorage().getId())
                .start(snapshot.getStart()).end(snapshot.getEnd()).workerQty(snapshot.getWorkerQty())
                .amount(snapshot.getAmount()).description(description)
                .resourceUsageList(snapshot.getResourceUsageList().stream().map(usage ->
                        NonSeriesProductionResourceUsageRequest.builder().resourceId(usage.getResource().getId())
                                .amount(usage.getAmount()).batchUuid(usage.getBatchUuid()).build()).toList()).build();
    }

    @Step("Прочитати всі партії власного результату й сировини на A/B/C")
    public Map<String, List<StorageItemBatchResponse>> descriptionBatchSnapshot() {
        Map<String, List<StorageItemBatchResponse>> result = new LinkedHashMap<>();
        for (var location : List.of(a, b, c)) for (long resource : List.of(raw.getId(), productId()))
            result.put(location.getId() + ":" + resource, ProductionStockAssertions.queryBatches(
                    api, location.getId(), UserRole.ADMIN, resource, null, null));
        return result;
    }

    public RelocationResponse settledRelocation(long id) {
        var query = com.erp.models.query.RelocationJournalQuery.sentHistoryUi(a.getId()).toBuilder().pageSize(100).build();
        return moves.getJournalPage(query, UserRole.ADMIN).stream().filter(row -> row.getId().equals(id))
                .findFirst().orElseThrow(() -> new AssertionError("Missing settled relocation " + id));
    }

    public DefectRequest defectRequest(long location, double amount, Long relocationId) {
        return DefectRequest.builder().date(today()).storageId(location).resourceId(productId())
                .description(marker).amount(BigDecimal.valueOf(amount))
                .type(relocationId == null ? DefectType.STORAGE : DefectType.RELOCATION)
                .relocationId(relocationId).isProduced(relocationId == null ? true : null)
                .defectBatches(List.of(DefectBatchItem.builder().batchUuid(main.getProductBatchUuid())
                        .batchNumber(main.getProductBatchName()).isProduced(true)
                        .amount(BigDecimal.valueOf(amount)).build())).build();
    }

    @Step("Зареєструвати брак саме несерійного результату з UUID його партії")
    public Response createDefect(DefectRequest request) {
        var response = api.executeDefectCreate(request, UserRole.ADMIN);
        trackDefect(response, request.getStorageId());
        return response;
    }

    public synchronized void trackDefect(Response response, long location) {
        if (response.statusCode() == 200) defects.put(response.as(DefectResponse.class).getId(), location);
    }

    public DefectResponse defect(long id, long location) {
        var response = api.execute(ApiEndpointDefinition.DEFECT_GET_BY_ID, UserRole.ADMIN, null, id, location);
        ok(response);
        return response.as(DefectResponse.class);
    }

    public Response deleteDefect(long id, long location) {
        var response = api.execute(ApiEndpointDefinition.DEFECT_DELETE, UserRole.ADMIN, null, id, location);
        if (response.statusCode() == 200) defects.remove(id);
        return response;
    }

    public Response writeOff(DefectWriteOffRequest request) {
        var response = api.execute(ApiEndpointDefinition.DEFECT_POST_WRITE_OFF, UserRole.ADMIN, request);
        if (response.statusCode() == 200) writeOffs.put(response.as(DefectWriteOffResponse.class).getId(), request.getStorageId());
        return response;
    }

    public void cancelWriteOff(long id, long location) {
        ok(api.execute(ApiEndpointDefinition.DEFECT_DELETE_WRITE_OFF, UserRole.ADMIN, null, id, location));
        writeOffs.remove(id);
    }

    public RelocationResponse sendTo(long from, long to, NonSeriesProductionResponse product, double amount) {
        var request = com.erp.data.factories.relocation.RelocationDataFactory.buildSendWithBatch(from, to,
                product.getProductResource().getId(), amount, product.getProductBatchUuid(), product.getProductBatchName(), true);
        var response = send(request, UserRole.ADMIN);
        ok(response);
        return response.as(RelocationResponse.class);
    }

    public RelocationResponse current(RelocationResponse record) {
        var current = moves.findInTransitById(UserRole.ADMIN, record.getSender().getId(), record.getId());
        assertThat(current).as("Persisted in-transit relocation %s", record.getId()).isNotNull();
        trackRelocation(current);
        return current;
    }

    public RelocationResponse accept(RelocationResponse record) {
        var accepted = moves.resolve(UserRole.ADMIN, record.getId(), record.getRecipient().getId(), RelocationState.FINISHED);
        trackRelocation(accepted);
        return accepted;
    }

    /** Same fields as useRelocationUpdateOutput: batch identities and optimistic version from GET. */
    public RelocationOutputEditRequest editSnapshot(RelocationResponse record) {
        return RelocationOutputEditRequest.builder().senderId(record.getSender().getId())
                .recipientId(record.getRecipient().getId()).date(record.getDate()).description(record.getDescription())
                .version(record.getVersion()).sendingPersonName(record.getSendingPersonName())
                .sendingPersonRank(record.getSendingPersonRank()).receivingPersonName(record.getReceivingPersonName())
                .receivingPersonRank(record.getReceivingPersonRank())
                .items(record.getItems().stream().map(item -> ResourceUsageRequest.builder()
                        .resourceId(item.getResource().getId()).amount(item.getAmount())
                        .batches(item.getBatches().stream().map(batch -> RelocationItemBatchRequest.builder()
                                .batchUuid(batch.getBatchUuid()).batchNumber(batch.getBatchNumber())
                                .isProduced(batch.getIsProduced()).amount(batch.getAmount())
                                .accResourceId(batch.getAccResourceId()).paidAmount(batch.getPaidAmount()).build()).toList())
                        .build()).toList()).build();
    }

    public RelocationOutputEditRequest quantity(RelocationResponse record, double amount) {
        var body = editSnapshot(record);
        var item = body.getItems().getFirst();
        return body.toBuilder().items(List.of(item.toBuilder().amount(BigDecimal.valueOf(amount))
                .batches(List.of(item.getBatches().getFirst().toBuilder().amount(BigDecimal.valueOf(amount)).build())).build())).build();
    }

    public Response edit(RelocationResponse record, RelocationOutputEditRequest body) {
        var response = moves.editSendRaw(UserRole.ADMIN, record.getId(), record.getSender().getId(), body);
        trackRelocation(response);
        return response;
    }

    public void assertBatch(long location, UUID uuid, String name, long resource, double amount) {
        var batches = ProductionStockAssertions.queryBatches(api, location, UserRole.ADMIN, resource, true, name);
        assertThat(batches.stream().filter(b -> uuid.equals(b.getBatchUuid())).mapToDouble(StorageItemBatchResponse::getAmount).sum())
                .as("Batch %s on %s", uuid, location).isEqualTo(amount);
    }

    public void assertMainBatch(long location, double amount) {
        assertBatch(location, main.getProductBatchUuid(), main.getProductBatchName(), productId(), amount);
    }

    public List<StorageItemResponse> stockSnapshot(long location) {
        return storages.getById(UserRole.ADMIN, location).getItems();
    }

    public InventoryProcessResponse openInventory(long location) {
        inventoryLocations.add(location);
        inventory.ensureClosed(location);
        inventory.requestInventory(location, UserRole.ADMIN, marker);
        return inventory.approveInventory(location, UserRole.ADMIN, marker);
    }

    public InventoryRequest inventorySnapshot(long location) {
        var rows = stockSnapshot(location);
        assertThat(rows).allSatisfy(r -> assertThat(r.getVersion()).isNotNull());
        return InventoryRequest.builder().comment(marker).knownResourceIds(rows.stream().map(r -> r.getResource().getId()).toList())
                .resources(rows.stream().map(r -> ResourceUsageRequest.builder().resourceId(r.getResource().getId())
                        .amount(BigDecimal.valueOf(r.getAmount())).version(r.getVersion()).build()).toList()).build();
    }

    public List<ResourceHistoryResponse> history(long location) {
        return inventory.parseOperationHistory(inventory.getOperationHistoryToday(location, UserRole.ADMIN)).getOperationHistoryList();
    }

    public Response createTechMap(TechnologicalMapRequest body) {
        var response = api.execute(ApiEndpointDefinition.TECH_MAP_CREATE, UserRole.ADMIN, body);
        if (response.statusCode() == 200) techMaps.put(response.as(TechnologicalMapResponse.class).getId(), body.getStorageIds().iterator().next());
        return response;
    }

    public Response createOrder(ProductionOrderRequest body) {
        var response = api.execute(ApiEndpointDefinition.PRODUCTION_ORDER_POST_CREATE, UserRole.ADMIN, body);
        if (response.statusCode() == 200) orders.add(response.as(ProductionOrderResponse.class).getId());
        return response;
    }

    @Override @Step("Cleanup: списання → брак → інвентаризація → рух у зворотному порядку → виробництва → ресурси/локації")
    public void cleanup() {
        List<String> errors = new ArrayList<>();
        for (var entry : List.copyOf(writeOffs.entrySet()).reversed()) attempt(errors, () -> cancelWriteOff(entry.getKey(), entry.getValue()));
        for (var entry : List.copyOf(defects.entrySet()).reversed()) attempt(errors, () -> ok(deleteDefect(entry.getKey(), entry.getValue())));
        for (long location : inventoryLocations) attempt(errors, () -> inventory.ensureClosed(location));
        for (long id : orders) attempt(errors, () -> ok(api.execute(ApiEndpointDefinition.PRODUCTION_ORDER_DELETE, UserRole.ADMIN, null, id)));
        for (var entry : techMaps.entrySet()) attempt(errors, () -> ok(movesTechMapArchive(entry.getKey(), entry.getValue())));
        Allure.addAttachment("NSP adjacent dependency cleanup", "marker=" + marker + "; errors=" + errors);
        assertThat(errors).as("Preserve stock/batches if prerequisite cleanup failed").isEmpty();
        super.cleanup();
    }

    private Response movesTechMapArchive(long id, long location) {
        return api.execute(ApiEndpointDefinition.TECH_MAP_DEACTIVATE, UserRole.ADMIN, null, id, location);
    }

    private static void attempt(List<String> errors, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError error) { errors.add(error.toString()); }
    }

    public static void ok(Response response) {
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
    }
}
