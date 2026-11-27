package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory;
import com.erp.data.factories.relocation.*;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.test_context.ContextKey;
import io.qameta.allure.*;
import io.restassured.response.Response;

import java.math.BigDecimal;
import java.time.*;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Own locations, inputs, outputs and every accepted write, including competing requests. */
public class NonSeriesTransferFixture {
    public final String marker = "nsp-transfer-" + UUID.randomUUID();
    public final ApiExecutor api;
    public final StorageFixture storages;
    public final ResourceFixture resources;
    public final UserFixture users;
    public final InventoryFixture inventory;
    private final StorageRegionFixture regions;
    private final RelocationFixture relocations;
    private final NonSeriesProductionFixture production;
    private final TestContext context;
    private final List<Long> locationIds = new ArrayList<>();
    private final List<Long> productionIds = Collections.synchronizedList(new ArrayList<>());
    private final List<Long> productIds = Collections.synchronizedList(new ArrayList<>());
    private final Map<Long, RelocationResponse> transfers = Collections.synchronizedMap(new LinkedHashMap<>());
    public StorageResponse a, b, c;
    public ResourceResponse raw;
    public NonSeriesProductionResponse main;
    private Long receipt;
    private StorageResponse supplier;

    public NonSeriesTransferFixture(TestContext context, ApiExecutor api) {
        this.context = context;
        this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        users = new UserFixture(context, api);
        inventory = new InventoryFixture(context, api);
        regions = new StorageRegionFixture(context, api);
        relocations = new RelocationFixture(context, api);
        production = new NonSeriesProductionFixture(context, api);
    }

    @Step("Підготувати власні A/B/C, сировину 100 і несерійний результат 10")
    public void prepare() {
        prepare(StorageAccessMode.FULL_ACCESS);
    }

    public void prepare(StorageAccessMode accessMode) {
        a = location("a", accessMode); b = location("b", accessMode); c = location("control", accessMode);
        supplier = storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + "-supplier-"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.EXTERNAL)
                .features(Set.of(LocationFeature.RELOCATIONS)).accessMode(StorageAccessMode.FULL_ACCESS).build());
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        raw = resources.createUniqueResource(marker + "-raw-");
        var received = api.executeRelocationReceive(RelocationDataFactory.buildReceiveRequest(
                supplier.getId(), a.getId(), raw.getId(),
                100, RelocationDataFactory.uniqueBatchNumber()), UserRole.ADMIN);
        assertThat(received.statusCode()).isEqualTo(200);
        receipt = received.as(RelocationResponse.class).getId();
        main = create(createRequest(), UserRole.ADMIN);
    }

    private StorageResponse location(String suffix, StorageAccessMode accessMode) {
        var created = storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + "-" + suffix + "-"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.INTERNAL)
                .features(Set.of(LocationFeature.PRODUCE, LocationFeature.RELOCATIONS))
                .accessMode(accessMode).build());
        locationIds.add(created.getId());
        Allure.addAttachment("Owned location", "id=" + created.getId() + "; name=" + created.getName());
        return created;
    }

    public NonSeriesProductionRequest createRequest() {
        return NonSeriesProductionRequest.builder().productKind(NonSeriesProductKind.STOCK).storageId(a.getId())
                .start(today()).end(today()).workerQty(1).amount(BigDecimal.TEN).description(marker)
                .newProduct(NonSeriesProductRequest.builder().name(marker + "-product")
                        .measurementUnitId(context.get(ContextKey.SHARED_UNIT_ID))
                        .categoryId(context.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID)).build())
                .resourceUsageList(List.of(NonSeriesProductionDataFactory.usage(raw.getId(), 2))).build();
    }

    public NonSeriesProductionRequest existingRequest(double amount) {
        return createRequest().toBuilder().newProduct(null).productResourceId(productId())
                .amount(BigDecimal.valueOf(amount)).build();
    }

    public NonSeriesProductionRequest updateRequest() {
        return existingRequest(main.getAmount().doubleValue()).toBuilder()
                .start(main.getStart()).end(main.getEnd()).description(main.getDescription()).build();
    }

    public Response post(NonSeriesProductionRequest body, UserRole role) {
        Response response = api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_POST_CREATE, role, body);
        trackProduction(response);
        return response;
    }

    public synchronized void trackProduction(Response response) {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            var created = response.as(NonSeriesProductionResponse.class);
            if (!productionIds.contains(created.getId())) productionIds.add(created.getId());
            if (created.getProductResource() != null && !productIds.contains(created.getProductResource().getId()))
                productIds.add(created.getProductResource().getId());
        }
    }

    public NonSeriesProductionResponse create(NonSeriesProductionRequest body, UserRole role) {
        var response = post(body, role);
        assertThat(response.statusCode()).as("CPMA-1066 create: %s", response.asString()).isEqualTo(200);
        var saved = response.as(NonSeriesProductionResponse.class);
        return production.getById(UserRole.ADMIN, saved.getId(), body.getStorageId());
    }

    public long productId() {
        assertThat(main.getProductResource()).as("Produced non-series resource is persisted").isNotNull();
        return main.getProductResource().getId();
    }

    public RelocationOutputRequest sendRequest(long recipient, double amount) {
        return RelocationDataFactory.buildSendWithBatch(a.getId(), recipient, productId(), amount,
                main.getProductBatchUuid(), main.getProductBatchName(), true);
    }

    public Response send(RelocationOutputRequest request, UserRole role) {
        var response = relocations.sendRaw(role, request);
        trackRelocation(response);
        return response;
    }

    public synchronized void trackRelocation(Response response) {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            var transfer = response.as(RelocationResponse.class);
            transfers.put(transfer.getId(), transfer);
        }
    }

    /** Refresh after an edit/resolve, including recipient and the persisted batch breakdown. */
    public synchronized void trackRelocation(RelocationResponse transfer) {
        transfers.put(transfer.getId(), transfer);
    }

    @Step("Передати результат A → B і підтвердити приймання")
    public RelocationResponse transfer(double amount) {
        var sent = send(sendRequest(b.getId(), amount), UserRole.ADMIN);
        assertThat(sent.statusCode()).as(sent.asString()).isEqualTo(200);
        var relocation = sent.as(RelocationResponse.class);
        if (relocation.getState() != RelocationState.FINISHED)
            relocation = relocations.resolve(UserRole.ADMIN, relocation.getId(), b.getId(), RelocationState.FINISHED);
        transfers.put(relocation.getId(), relocation);
        return relocation;
    }

    public Response readRaw() {
        return api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                null, main.getId().toString(), a.getId().toString());
    }

    public NonSeriesProductionResponse read() { return readRaw().as(NonSeriesProductionResponse.class); }

    public void untrackProduction(long id) { productionIds.remove(id); }

    public double stock(long location, long resource) {
        return production.getResourceStock(UserRole.ADMIN, location, resource);
    }

    public Map<String, Double> stocks() {
        Map<String, Double> result = new LinkedHashMap<>();
        for (Long loc : locationIds) for (long item : List.of(raw.getId(), productId()))
            result.put(loc + ":" + item, stock(loc, item));
        Allure.addAttachment("Stock snapshot", result.toString());
        return result;
    }

    public void assertStock(double source, double destination) {
        assertThat(stock(a.getId(), productId())).isEqualTo(source);
        assertThat(stock(b.getId(), productId())).isEqualTo(destination);
        assertThat(stock(c.getId(), productId())).isZero();
        assertThat(stock(a.getId(), raw.getId())).isEqualTo(80);
        assertThat(stock(b.getId(), raw.getId())).isZero();
        assertThat(stock(c.getId(), raw.getId())).isZero();
    }

    @Step("Cleanup власних передач, виробництв, надходження, ресурсів і A/B/C з повторним GET")
    public void cleanup() {
        List<String> errors = new ArrayList<>();
        attempt(errors, () -> users.deactivateTrackedUsers());
        for (var transfer : new ArrayList<>(transfers.values()).reversed()) attempt(errors, () -> {
            if (transfer.getState() == RelocationState.CREATED) {
                relocations.resolve(UserRole.ADMIN, transfer.getId(), transfer.getRecipient().getId(), RelocationState.CANCELLED);
                relocations.resolve(UserRole.ADMIN, transfer.getId(), transfer.getSender().getId(), RelocationState.RETURNED);
            } else if (transfer.getState() == RelocationState.FINISHED) {
                // Settled relocations are immutable audit history. Move our batch back through the normal lifecycle.
                var reverse = RelocationOutputRequest.builder().senderId(transfer.getRecipient().getId())
                        .recipientId(transfer.getSender().getId()).date(today()).description(marker + " cleanup reverse")
                        .items(transfer.getItems().stream().map(item -> ResourceUsageRequest.builder()
                                .resourceId(item.getResource().getId()).amount(item.getAmount())
                                .batches(item.getBatches().stream().map(batch -> RelocationItemBatchRequest.builder()
                                        .batchUuid(batch.getBatchUuid()).batchNumber(batch.getBatchNumber())
                                        .amount(batch.getAmount()).isProduced(batch.getIsProduced())
                                        .paidAmount(batch.getPaidAmount()).accResourceId(batch.getAccResourceId()).build()).toList())
                                .build()).toList()).build();
                var sent = relocations.sendRaw(UserRole.ADMIN, reverse);
                assertThat(sent.statusCode()).as(sent.asString()).isEqualTo(200);
                var returned = sent.as(RelocationResponse.class);
                relocations.resolve(UserRole.ADMIN, returned.getId(), transfer.getSender().getId(), RelocationState.FINISHED);
            }
            assertThat(relocations.findInTransitById(UserRole.ADMIN, a.getId(), transfer.getId())).isNull();
        });
        for (Long id : List.copyOf(productionIds).reversed()) attempt(errors, () -> {
            production.deleteAs(UserRole.ADMIN, id, a.getId());
            var gone = api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                    null, id.toString(), a.getId().toString());
            assertThat(gone.statusCode()).isIn(400, 404);
        });
        if (receipt != null) attempt(errors, () -> relocations.deleteRelocation(UserRole.ADMIN, receipt, a.getId()));
        // Preserve the failed state for recovery; do not destroy batches needed to roll it back.
        if (!errors.isEmpty()) {
            Allure.addAttachment("NSP transfer recovery manifest", "marker=" + marker + "; locations=" + locationIds
                    + "; productions=" + productionIds + "; products=" + productIds + "; raw=" + (raw == null ? null : raw.getId())
                    + "; receipt=" + receipt + "; transfers=" + transfers.values());
            assertThat(errors).as("Operation cleanup must complete before removing stock rows").isEmpty();
        }
        List<Long> items = new ArrayList<>(productIds);
        if (raw != null) items.add(raw.getId());
        for (Long loc : locationIds) for (Long item : items) attempt(errors, () -> {
            inventory.removeResourceFromStorage(loc, item, UserRole.ADMIN);
            assertThat(stock(loc, item)).isZero();
        });
        for (Long id : items) attempt(errors, () -> {
            var archived = resources.deactivate(UserRole.ADMIN, id);
            assertThat(archived.statusCode()).as(archived.asString()).isEqualTo(200);
            assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
        });
        attempt(errors, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        for (Long id : locationIds) attempt(errors, () -> assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse());
        if (supplier != null) attempt(errors, () -> assertThat(storages.getById(UserRole.ADMIN, supplier.getId()).getActive()).isFalse());
        Allure.addAttachment("NSP transfer cleanup", errors.isEmpty() ? "PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET" : errors.toString());
        assertThat(errors).as("Cleanup " + marker).isEmpty();
    }

    private static void attempt(List<String> errors, Runnable operation) {
        try { operation.run(); } catch (RuntimeException | AssertionError error) { errors.add(error.toString()); }
    }

    public static LocalDate today() { return LocalDate.now(ZoneId.of("Europe/Kyiv")); }
}
