package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.*;
import com.erp.models.request.RelocationUpdateRequest;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** All parents, locations, resources and stock used by receipt-date tests are owned. */
public class ReceivedDateFixture extends RelocationFixture {
    public static final ZoneId KYIV = ZoneId.of("Europe/Kyiv");
    private final ApiExecutor api;
    private final TestContext context;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final StorageRegionFixture regions;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<RelocationResponse> transfers = new ArrayList<>();
    public final String marker = "receipt-" + UUID.randomUUID().toString().substring(0, 8);
    public StorageResponse parent, sender, recipient, control, supplier;
    public ResourceResponse product, untouchedProduct;

    public ReceivedDateFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        this.api = api; this.context = context;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        inventory = new InventoryFixture(context, api);
        regions = new StorageRegionFixture(context, api);
    }

    @Step("Arrange: власні parent, sender, recipient, control, supplier та ресурси")
    public void prepareOwned() {
        prepareOwned(false);
    }

    public void prepareOwned(boolean producedSenderBatch) {
        parent = own(storages.createRootStorage(marker + "-root"));
        sender = own(storages.createChildStorage(parent.getId(), marker + "-sender"));
        recipient = own(storages.createChildStorage(parent.getId(), marker + "-recipient"));
        control = own(storages.createChildStorage(parent.getId(), marker + "-control"));
        supplier = own(storages.createExternalChildStorage(parent.getId(), marker + "-supplier"));
        context.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        product = resources.createUniqueResource(marker + "-product");
        untouchedProduct = resources.createUniqueResource(marker + "-untouched");
        createExternalReceive(UserRole.ADMIN, sender.getId(), product.getId(), 100, marker + "-seed", producedSenderBatch);
        seedBatchOnStorage(control.getId(), product.getId(), 7, marker + "-control");
        seedBatchOnStorage(recipient.getId(), untouchedProduct.getId(), 11, marker + "-untouched");
        Allure.addAttachment("Owned receipt data", "locations=" + locations.stream().map(StorageResponse::getId).toList()
                + "; resources=" + List.of(product.getId(), untouchedProduct.getId()));
    }

    private StorageResponse own(StorageResponse value) { locations.add(value); return value; }

    @Step("Send owned internal transfer with shipping date {sentDate}")
    public RelocationResponse sendOwned(LocalDate sentDate) {
        var response = sendRaw(UserRole.ADMIN, RelocationDataFactory.buildSendRequest(sender.getId(),
                recipient.getId(), product.getId(), 1, marker + "-send-" + UUID.randomUUID())
                .toBuilder().date(sentDate).build());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var sent = response.as(RelocationResponse.class);
        transfers.add(sent);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);
        return sent;
    }

    public RelocationUpdateRequest currentReceipt(RelocationResponse snapshot) {
        return RelocationUpdateRequest.builder().state(RelocationState.FINISHED)
                .receivedDate(LocalDate.now(KYIV)).version(snapshot.getVersion()).build();
    }

    @Step("GET journal: persisted relocation {id}")
    public RelocationResponse saved(Long id) {
        var response = api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN,
                Map.of("senderIds", List.of(sender.getId()), "size", 100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content", RelocationResponse.class).stream()
                .filter(row -> id.equals(row.getId())).findFirst().orElseThrow();
    }

    public double stock(StorageResponse location, ResourceResponse resource) {
        return inventory.getResourceStock(location.getId(), resource.getId(), UserRole.ADMIN);
    }

    @Step("Cleanup own transfers/stock/resources; archive locations and verify by GET")
    public void cleanupOwned() {
        List<Throwable> errors = new ArrayList<>();
        for (var transfer : transfers) attempt(errors, () -> {
            var current = saved(transfer.getId());
            if (current.getState() == RelocationState.CREATED)
                resolve(UserRole.ADMIN, current.getId(), recipient.getId(), RelocationState.FINISHED);
        });
        for (var resource : Arrays.asList(product, untouchedProduct)) if (resource != null) {
            for (var location : Arrays.asList(sender, recipient, control, supplier)) if (location != null)
                attempt(errors, () -> inventory.removeResourceFromStorage(location.getId(), resource.getId(), UserRole.ADMIN));
            attempt(errors, () -> assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200,299));
        }
        attempt(errors, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        for (var location : locations) attempt(errors, () -> assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive())
                .as("Archived own location %s", location.getId()).isFalse());
        Allure.addAttachment("Receipt cleanup verified", "locations=" + locations.stream().map(StorageResponse::getId).toList()
                + "; errors=" + errors.size() + "; historical transfers=" + transfers.stream().map(RelocationResponse::getId).toList());
        if (!errors.isEmpty()) { var failure = new AssertionError("Receipt cleanup failed"); errors.forEach(failure::addSuppressed); throw failure; }
    }

    private static void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (Exception | AssertionError error) { errors.add(error); }
    }
}
