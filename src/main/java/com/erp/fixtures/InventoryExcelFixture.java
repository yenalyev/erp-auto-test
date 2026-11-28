package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.response.ResourceCategoryResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.helpers.HashtagTestData;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThat;

/** Own locations/resources only. Same fixture supports API and real browser exports. */
public class InventoryExcelFixture {
    public static final UserRole OWNER = UserRole.SECONDARY_LOCATION_OWNER;
    public final InventoryFixture inventory;
    public final StorageFixture storages;
    public final OrderFixture orders;
    private final ResourceFixture resources;
    private final StorageRegionFixture regions;
    private final IsolatedMultiLocationOwnerScope scope;
    private final ApiExecutor executor;
    private final List<ResourceResponse> created = new ArrayList<>();
    private final Map<Long, Map<Long, Double>> seeded = new TreeMap<>();
    private boolean ready;
    public IsolatedMultiLocationOwnerScope.Context owner;
    public StorageResponse a, b, child, empty, foreign;
    public ResourceResponse shared, onlyA, onlyB, zero, otherCategory;
    public final String tag = HashtagTestData.uniqueTag("xlsx");

    public InventoryExcelFixture(TestContext context, ApiExecutor executor, PlaywrightSessionProvider browser) {
        this.executor = executor;
        inventory = new InventoryFixture(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        orders = new OrderFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
        scope = new IsolatedMultiLocationOwnerScope(storages, new UserFixture(context, executor), executor, browser);
    }

    @Step("Arrange isolated inventory Excel data")
    public void arrange() {
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        owner = scope.acquire(OWNER);
        a = storages.getById(UserRole.ADMIN, owner.storageAId());
        b = storages.getById(UserRole.ADMIN, owner.storageBId());
        child = storages.createChildStorage(a.getId(), "xlsx-child-");
        empty = storages.createChildStorage(a.getId(), "xlsx-empty-");
        foreign = storages.createUniqueStorage("xlsx-foreign-");
        shared = resources.createUniqueResourceWithSupplier("xlsx-shared-Україна-", "МОУ");
        created.add(shared);
        onlyA = resources.createUniqueResourceWithSupplier("xlsx-only-a-", "Інші");
        created.add(onlyA);
        onlyB = resource("xlsx-only-b-");
        zero = resource("xlsx-zero-");
        var categories = executor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, UserRole.ADMIN)
                .jsonPath().getList("", ResourceCategoryResponse.class);
        long otherId = categories.stream().map(ResourceCategoryResponse::getId)
                .filter(id -> !id.equals(shared.getCategory().getId())).findFirst().orElseThrow();
        otherCategory = resources.createUniqueResource("xlsx-category-", otherId);
        created.add(otherCategory);
        resources.updateNotes(UserRole.ADMIN, shared.getId(), HashtagTestData.notesWithTags(tag));
        seed(a, Map.of(shared.getId(), 2.25, onlyA.getId(), 7.0, otherCategory.getId(), 17.0, zero.getId(), 1.0));
        seed(b, Map.of(shared.getId(), 3.5, onlyB.getId(), 11.0));
        seed(child, Map.of(shared.getId(), 1.75));
        seed(foreign, Map.of(shared.getId(), 99.0));
        inventory.depleteToZero(a.getId(), zero.getId());
        seeded.get(a.getId()).put(zero.getId(), 0.0);
        assertUnchanged();
        ready = true;
    }

    private ResourceResponse resource(String prefix) {
        var resource = resources.createUniqueResource(prefix);
        created.add(resource);
        return resource;
    }

    @Step("Підготувати залишки тестової локації інвентаризацією")
    private void seed(StorageResponse storage, Map<Long, Double> amounts) {
        long storageId = storage.getId();
        seeded.put(storageId, new TreeMap<>(amounts));
        inventory.openSession(storageId);
        try {
            inventory.conductInventory(storageId, UserRole.ADMIN, InventoryDataFactory.seedAmounts(amounts));
        } finally {
            inventory.closeSession(storageId);
        }
    }

    public boolean isReady() { return ready; }

    @Step("Verify exports did not change any fixture stock, including foreign location")
    public void assertUnchanged() {
        seeded.forEach((storage, expected) -> {
            var actual = new TreeMap<Long, Double>();
            inventory.listItems(storage, UserRole.ADMIN).forEach(item ->
                    actual.put(item.getResource().getId(), item.getAmount()));
            expected.forEach((resource, amount) -> assertThat(actual.getOrDefault(resource, 0.0))
                    .as("Stock storage=%s resource=%s", storage, resource).isEqualTo(amount));
            assertThat(actual.keySet()).as("No phantom resource at %s", storage).isSubsetOf(expected.keySet());
        });
    }

    @Step("Cleanup owned Excel data and owner grants")
    public void cleanup() {
        ready = false;
        List<Throwable> errors = new ArrayList<>();
        seeded.forEach((storage, items) -> {
            try { inventory.ensureClosed(storage); }
            catch (Throwable error) { errors.add(error); }
            for (var resource : items.keySet()) {
                try { inventory.removeResourceFromStorage(storage, resource, UserRole.ADMIN); }
                catch (Throwable error) { errors.add(error); }
            }
        });
        for (var resource : created) {
            try { assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299); }
            catch (Throwable error) { errors.add(error); }
        }
        try { TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages); }
        catch (Throwable error) { errors.add(error); }
        try { scope.release(); }
        catch (Throwable error) { errors.add(error); }
        if (!errors.isEmpty()) {
            var failure = new AssertionError("Inventory Excel cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }
}
