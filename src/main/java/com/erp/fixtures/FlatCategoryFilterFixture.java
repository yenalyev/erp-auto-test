package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.enums.RelocationState;
import com.erp.enums.StorageKind;
import com.erp.enums.StorageRelation;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.LocationFeature;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own hierarchy and journal rows; filter actions themselves only read these records. */
public class FlatCategoryFilterFixture extends BaseFixture {
    public final String marker = "flat-cat-" + UUID.randomUUID().toString().substring(0, 8);
    private final StorageFixture storages;
    private final List<ResourceCategoryResponse> owned = new ArrayList<>();
    public StorageResponse storage;
    public ResourceCategoryResponse root, child, grandchild, sibling;
    public final List<ResourceResponse> products = new ArrayList<>();
    private final List<ResourceResponse> catalog = new ArrayList<>();
    private final List<TechnologicalMapResponse> maps = new ArrayList<>();
    private final List<ManufacturingItemResponse> records = new ArrayList<>();
    private final List<RelocationResponse> moves = new ArrayList<>();
    private final List<StorageResponse> locations = new ArrayList<>();
    private final ResourceFixture resources;
    private final ProductionFixture production;
    private final RelocationFixture relocations;
    private final IncidentFixture incidents;
    private Long cleanupCategory, lostId;
    private StorageResponse recipient, supplier;

    public FlatCategoryFilterFixture(TestContext context, ApiExecutor api) {
        super(context, api);
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        production = new ProductionFixture(context, api);
        relocations = new RelocationFixture(context, api);
        incidents = new IncidentFixture(context, api);
    }

    @Step("Arrange: власна локація і root → child → grandchild, sibling")
    public void prepare() {
        storage = storages.createRootStorage(marker);
        locations.add(storage);
        storage = storages.ensureProductionFeature(UserRole.ADMIN, storage.getId());
        root = create("root", null);
        child = create("child", root.getId());
        grandchild = create("grandchild", child.getId());
        sibling = create("sibling", null);
        prepareRows();
        Allure.addAttachment("Flat category fixture", "storage=" + storage.getId() + "; categories=" + owned);
    }

    @Step("Arrange: власні рядки каталогу, техкарт, виробництва та всіх вкладок переміщень")
    private void prepareRows() {
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        cleanupCategory = testContext.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID);
        recipient = storages.createChildStorage(storage.getId(), marker + "-recipient");
        locations.add(recipient);
        supplier = storages.createStorage(StorageRequest.builder().name(marker + "-supplier")
                .kind(StorageKind.LOCATION).features(Set.of(LocationFeature.RELOCATIONS))
                .relation(StorageRelation.EXTERNAL).accessMode(StorageAccessMode.FULL_ACCESS).build());
        locations.add(supplier);
        ResourceResponse raw = resources.createUniqueResource(marker + "-raw", cleanupCategory);
        catalog.add(raw);
        for (var category : List.of(root, child, grandchild, sibling)) {
            var resource = resources.createUniqueResource(marker + "-product-" + products.size(), category.getId());
            products.add(resource);
            catalog.add(resource);
        }
        receive(List.of(new ResourceUsageRequest(raw.getId(), 100.0)), "raw");
        for (var product : products) {
            var map = production.getTechMapFixture().createTechMapWithRequest(UserRole.ADMIN,
                    TechnologicalMapRequest.builder().name(marker + "-map-" + product.getId()).type("PRODUCTION")
                            .storageIds(Set.of(storage.getId()))
                            .input(List.of(new ResourceUsageRequest(raw.getId(), 1.0)))
                            .output(List.of(new ResourceUsageRequest(product.getId(), 1.0))).build());
            maps.add(map);
        }
        receive(products.stream().map(p -> new ResourceUsageRequest(p.getId(), 10.0)).toList(), "products");
        List<ResourceUsageRequest> cargo = products.stream().map(p -> {
            String batchName = marker + "-products-" + p.getId();
            var batchId = ProductionStockAssertions.requireBatchUuid(apiExecutor, storage.getId(), UserRole.ADMIN,
                    p.getId(), batchName, false);
            return RelocationDataFactory.usageWithBatch(p.getId(), 1.0, batchId, batchName, false);
        }).toList();
        for (String state : List.of("active", "sent", "lost")) {
            var move = relocations.createSendMultiItem(UserRole.ADMIN, storage.getId(), recipient.getId(), cargo, marker + "-" + state);
            moves.add(move);
            if (state.equals("sent")) {
                relocations.resolve(UserRole.ADMIN, move.getId(), recipient.getId(), RelocationState.FINISHED);
                move.setState(RelocationState.FINISHED);
            } else if (state.equals("lost")) {
                incidents.createIncident(UserRole.ADMIN, move, marker + "-lost");
                lostId = move.getId();
            }
        }
        // Produce after sends: relocation history must not consume the production batches
        // that cleanup will delete through the production API.
        for (var map : maps) records.add(production.createAs(UserRole.ADMIN, storage.getId(), map,
                10, marker + "-batch-" + map.getId()));
    }

    private void receive(List<ResourceUsageRequest> cargo, String suffix) {
        var externalCargo = cargo.stream().map(item -> RelocationDataFactory.usageForExternalBatch(
                item.getResourceId(), item.getAmount().doubleValue(), marker + "-" + suffix + "-" + item.getResourceId(), false)).toList();
        var response = apiExecutor.executeRelocationReceive(RelocationDataFactory.buildReceiveRequest(
                supplier.getId(), storage.getId(), externalCargo, marker + "-" + suffix), UserRole.ADMIN);
        assertThat(response.statusCode()).isBetween(200, 299);
        moves.add(response.as(RelocationResponse.class));
    }

    private ResourceCategoryResponse create(String suffix, Long parent) {
        var response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_CREATE, UserRole.ADMIN,
                ResourceCategoryRequest.builder().name(marker + "-" + suffix).parentId(parent).build());
        assertThat(response.statusCode()).as("Create own category").isBetween(200, 299);
        var created = response.as(ResourceCategoryResponse.class);
        owned.add(created);
        return created;
    }

    @Step("Повторний GET: фільтр не змінив власну ієрархію та sibling")
    public void assertUnchanged() {
        var current = categories();
        for (var before : owned) assertThat(current.stream().filter(c -> c.getId().equals(before.getId()))
                .findFirst().orElseThrow()).isEqualTo(before);
    }

    private List<ResourceCategoryResponse> categories() {
        var response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, UserRole.ADMIN);
        assertThat(response.statusCode()).isEqualTo(200);
        return Arrays.asList(response.as(ResourceCategoryResponse[].class));
    }

    @Step("Cleanup: видалити власні категорії та архівувати локацію; перевірити GET")
    public void cleanup() {
        List<Throwable> failures = new ArrayList<>();
        if (lostId != null) attempt(failures, () -> incidents.deleteIncident(UserRole.ADMIN, lostId));
        for (var move : moves) if (move.getState() == RelocationState.CREATED) attempt(failures, () ->
                relocations.resolve(UserRole.ADMIN, move.getId(), recipient.getId(), RelocationState.FINISHED));
        for (var record : records) attempt(failures, () -> production.deleteAs(UserRole.ADMIN, record.getId(), storage.getId()));
        for (var map : maps) attempt(failures, () -> assertThat(production.getTechMapFixture()
                .deactivateTechMap(UserRole.ADMIN, map.getId(), storage.getId()).statusCode()).isBetween(200, 299));
        Set<Long> resourceIds = new HashSet<>(catalog.stream().map(ResourceResponse::getId).toList());
        if (!resourceIds.isEmpty()) for (var location : locations) attempt(failures, () ->
                ProductionAlternativeBatchFixture.removeOwnedStockRows(testContext, apiExecutor, location.getId(), resourceIds));
        for (var resource : catalog) attempt(failures, () -> {
            resources.update(UserRole.ADMIN, resource.getId(), ResourceRequest.builder().name(resource.getName())
                    .measurementUnitId(resource.getUnit().getId()).categoryId(cleanupCategory).build());
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        List<ResourceCategoryResponse> reverse = new ArrayList<>(owned);
        Collections.reverse(reverse);
        for (var category : reverse) attempt(failures, () -> {
            var response = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_DELETE,
                    UserRole.ADMIN, null, category.getId());
            assertThat(response.statusCode()).isBetween(200, 299);
        });
        if (!owned.isEmpty()) attempt(failures, () -> assertThat(categories()).extracting(ResourceCategoryResponse::getId)
                .doesNotContainAnyElementsOf(owned.stream().map(ResourceCategoryResponse::getId).toList()));
        List<StorageResponse> reverseLocations = new ArrayList<>(locations);
        Collections.reverse(reverseLocations);
        for (var location : reverseLocations) attempt(failures, () -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
        });
        Allure.addAttachment("Flat category cleanup", "categories=" + owned.stream()
                .map(ResourceCategoryResponse::getId).toList() + "; storage="
                + (storage == null ? null : storage.getId()) + "; locations=" + locations.stream().map(StorageResponse::getId).toList()
                + "; errors=" + failures.size() + "; retained immutable relocation history=" + moves.stream().map(RelocationResponse::getId).toList());
        if (!failures.isEmpty()) {
            AssertionError failure = new AssertionError("Flat category cleanup failed");
            failures.forEach(failure::addSuppressed);
            throw failure;
        }
    }

    private static void attempt(List<Throwable> failures, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { failures.add(e); }
    }
}
