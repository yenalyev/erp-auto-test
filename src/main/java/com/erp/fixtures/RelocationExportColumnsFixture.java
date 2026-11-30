package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.models.request.RelocationItemBatchRequest;
import com.erp.models.request.ResourceBatchSelectionRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.*;
import com.erp.test_context.*;
import com.erp.utils.helpers.BusinessCalendar;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.RemainderExportParents;
import io.qameta.allure.Allure;

import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Only owned locations/resources are mutated. Group settings are a read-only oracle. */
public class RelocationExportColumnsFixture {
    public record Transfer(RelocationResponse relocation, StorageResponse sender, StorageResponse recipient,
                           String senderGroup, String recipientGroup, String kind) { }
    public final LocalDate today = BusinessCalendar.today();
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    private final StorageRegionFixture regions;
    private final ApiExecutor executor;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<Long> batchSelectionLocations = new ArrayList<>();
    private final List<RelocationResponse> created = new ArrayList<>();
    private final List<ResourceResponse> products = new ArrayList<>();
    private final List<Transfer> transfers = new ArrayList<>();
    private final Map<Long, List<ResourceUsageRequest>> sentItems = new LinkedHashMap<>();

    public RelocationExportColumnsFixture(TestContext context, ApiExecutor executor) {
        this.executor = executor;
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
    }

    public void arrangeKinds(long parent) {
        initProducts();
        var sender = sender(parent);
        var recipients = new ArrayList<StorageResponse>();
        for (var kind : StorageKind.values()) {
            var recipient = location(parent, kind);
            recipients.add(recipient);
            send(sender, recipient, null, null);
        }
        // Two distinct relocations with identical business cells must both survive export.
        send(sender, recipients.getFirst(), null, null);
    }

    public void arrangeKinds() {
        var parent = storages.createRootStorage("rel-columns-root-");
        locations.add(parent);
        arrangeKinds(parent.getId());
    }

    public void arrangeGroups(Connection connection) throws Exception {
        initProducts();
        var parents = new ArrayList<>(RemainderExportParents.resolve(connection).entrySet());
        for (int i = 0; i < parents.size(); i++) {
            var recipientParent = parents.get(i);
            var senderParent = parents.get((i + 1) % parents.size());
            var ownedSenderParent = location(senderParent.getValue(), StorageKind.LOCATION);
            var ownedRecipientParent = location(recipientParent.getValue(), StorageKind.LOCATION);
            var sender = sender(ownedSenderParent.getId());
            for (var kind : StorageKind.values()) {
                send(sender, location(ownedRecipientParent.getId(), kind),
                        senderParent.getKey(), recipientParent.getKey());
            }
        }
    }

    private void initProducts() {
        if (!products.isEmpty()) return;
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        products.add(resources.createUniqueResource("rel-columns-A-"));
        products.add(resources.createUniqueResource("rel-columns-B-"));
    }

    private StorageResponse location(long parent, StorageKind kind) {
        var storage = storages.createStorage(StorageDataFactory.childStorage(parent, "rel-columns-")
                .kind(kind).features(kind == StorageKind.LOCATION
                        ? Set.of(LocationFeature.RELOCATIONS) : Set.of()).build());
        locations.add(storage);
        return storage;
    }

    private StorageResponse sender(long parent) {
        var storage = storages.createProductionStorage(parent, "rel-columns-sender-");
        locations.add(storage);
        batchSelectionLocations.add(storage.getId());
        for (var product : products) setBatchSelection(storage.getId(), product.getId(), true);
        return storage;
    }

    private void setBatchSelection(Long storageId, Long resourceId, boolean enabled) {
        var response = executor.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT, UserRole.ADMIN,
                new ResourceBatchSelectionRequest(enabled), storageId, resourceId);
        assertThat(response.statusCode()).as("Batch selection for %s at %s: %s",
                resourceId, storageId, response.asString()).isBetween(200, 299);
    }

    private void countIntoNewBatches(Long storageId, Map<Long, Double> amounts) {
        inventory.openSession(storageId);
        try {
            var request = InventoryDataFactory.mergeWithExisting(inventory.listItems(storageId, UserRole.ADMIN), amounts)
                    .toBuilder().newBatchResourceIds(List.copyOf(amounts.keySet())).build();
            inventory.conductInventory(storageId, UserRole.ADMIN, request);
        } finally {
            inventory.closeSession(storageId);
        }
    }

    private ResourceUsageRequest cargo(Long storageId, ResourceResponse resource, List<Double> expectedAmounts) {
        var batches = ProductionStockAssertions.queryBatches(executor, storageId, UserRole.ADMIN,
                        resource.getId(), false, null).stream()
                .filter(batch -> batch.getAmount() > 0).toList();
        assertThat(batches).extracting(StorageItemBatchResponse::getAmount)
                .containsExactlyInAnyOrderElementsOf(expectedAmounts);
        assertThat(batches).extracting(StorageItemBatchResponse::getBatchUuid)
                .doesNotContainNull().doesNotHaveDuplicates();
        assertThat(batches).extracting(StorageItemBatchResponse::getBatchNumber)
                .doesNotHaveDuplicates().allSatisfy(name ->
                        assertThat(name).matches("\\d{2}\\.\\d{2}\\.\\d{4}-" + resource.getId() + "-\\d+"));
        var selected = batches.stream().map(batch -> RelocationItemBatchRequest.builder()
                .batchUuid(batch.getBatchUuid()).batchNumber(batch.getBatchNumber())
                .amount(BigDecimal.valueOf(batch.getAmount())).isProduced(false).build()).toList();
        return ResourceUsageRequest.builder().resourceId(resource.getId()).batches(selected)
                .amount(selected.stream().map(RelocationItemBatchRequest::getAmount)
                        .reduce(BigDecimal.ZERO, BigDecimal::add)).build();
    }

    private void send(StorageResponse sender, StorageResponse recipient, String senderGroup, String recipientGroup) {
        var first = products.getFirst();
        var second = products.getLast();
        countIntoNewBatches(sender.getId(), Map.of(first.getId(), 1.25, second.getId(), 4.75));
        countIntoNewBatches(sender.getId(), Map.of(first.getId(), 3.75));
        var items = List.of(cargo(sender.getId(), first, List.of(1.25, 2.5)),
                cargo(sender.getId(), second, List.of(4.75)));
        var sent = relocations.createSendMultiItem(UserRole.ADMIN, sender.getId(), recipient.getId(), items,
                "rel-columns-" + UUID.randomUUID(), today);
        sentItems.put(sent.getId(), items);
        created.add(sent);
        if (sent.getState() == RelocationState.CREATED) {
            sent = relocations.resolve(UserRole.ADMIN, sent.getId(),
                    recipient.getKind() == StorageKind.LOCATION ? recipient.getId() : sender.getId(),
                    RelocationState.FINISHED);
        }
        assertThat(sent.getState()).isIn(RelocationState.FINISHED, RelocationState.AUTO_FINISHED);
        transfers.add(new Transfer(sent, sender, recipient, senderGroup, recipientGroup, switch (recipient.getKind()) {
            case LOCATION -> "Локація";
            case FLY_POINT -> "Точка вильоту";
            case CREW -> "Екіпаж";
        }));
    }

    public List<Transfer> transfers() { return List.copyOf(transfers); }
    public List<ResourceResponse> products() { return List.copyOf(products); }

    public Map<String, BigDecimal> expectedBatchAmounts(long relocationId, String resourceName) {
        var resourceId = products.stream().filter(product -> product.getName().equals(resourceName))
                .findFirst().orElseThrow().getId();
        var item = sentItems.get(relocationId).stream()
                .filter(entry -> entry.getResourceId().equals(resourceId)).findFirst().orElseThrow();
        var amounts = new LinkedHashMap<String, BigDecimal>();
        for (var batch : item.getBatches()) {
            assertThat(amounts.put(batch.getBatchNumber(), batch.getAmount()))
                    .as("Each selected batch has a unique number").isNull();
        }
        return Map.copyOf(amounts);
    }

    /** Follow all pages in BOTH journal perspectives and compare IDs before flattening items. */
    public List<RelocationResponse> journalOracle() {
        Map<Long, RelocationResponse> sent = new LinkedHashMap<>();
        Map<Long, RelocationResponse> received = new LinkedHashMap<>();
        for (var perspective : RelocationJournalQuery.Perspective.values()) {
            var locationsToRead = transfers.stream().map(t -> perspective == RelocationJournalQuery.Perspective.SENT
                    ? t.sender().getId() : t.recipient().getId()).distinct().toList();
            var target = perspective == RelocationJournalQuery.Perspective.SENT ? sent : received;
            for (var storageId : locationsToRead) {
                for (int page = 0; page < 100; page++) {
                    var rows = relocations.getJournalPage(RelocationJournalQuery.builder().storageId(storageId)
                            .perspective(perspective).page(page).pageSize(2).build(), UserRole.ADMIN);
                    for (var row : rows) {
                        if (transfers.stream().anyMatch(t -> t.relocation().getId().equals(row.getId()))) {
                            assertThat(target.put(row.getId(), row)).as("Journal ID repeated across pages").isNull();
                        }
                    }
                    if (rows.size() < 2) break;
                    assertThat(page).as("Journal pagination must terminate").isLessThan(99);
                }
            }
        }
        var expectedIds = transfers.stream().map(t -> t.relocation().getId()).toList();
        assertThat(sent.keySet()).containsExactlyInAnyOrderElementsOf(expectedIds);
        assertThat(received.keySet()).containsExactlyInAnyOrderElementsOf(expectedIds);
        for (long id : expectedIds) assertThat(received.get(id).getItems()).isEqualTo(sent.get(id).getItems());
        Allure.addAttachment("Journal IDs: sent and received", expectedIds.toString());
        return List.copyOf(sent.values());
    }

    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        // Finished history stays in ERP. Restore batch selection and remove the owned inventory.
        Allure.addAttachment("Retained completed relocation history",
                created.stream().map(RelocationResponse::getId).toList().toString());
        for (var storageId : batchSelectionLocations) {
            for (var product : products) {
                try { setBatchSelection(storageId, product.getId(), false); }
                catch (RuntimeException | AssertionError error) { errors.add(error); }
            }
            try {
                var response = executor.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_GET, UserRole.ADMIN,
                        (Object) null, storageId);
                assertThat(response.statusCode()).isEqualTo(200);
                assertThat(response.jsonPath().getList("$", Long.class)).isEmpty();
            } catch (RuntimeException | AssertionError error) { errors.add(error); }
        }
        for (var location : locations) for (var product : products) {
            try { inventory.removeResourceFromStorage(location.getId(), product.getId(), UserRole.ADMIN); }
            catch (Throwable error) { errors.add(error); }
        }
        for (var product : products) {
            try { assertThat(resources.deactivate(UserRole.ADMIN, product.getId()).statusCode()).isBetween(200, 299); }
            catch (Throwable error) { errors.add(error); }
        }
        try {
            TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages);
            for (var location : locations) assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
        }
        catch (Throwable error) { errors.add(error); }
        if (!errors.isEmpty()) {
            var failure = new AssertionError("Relocation columns cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }
}
