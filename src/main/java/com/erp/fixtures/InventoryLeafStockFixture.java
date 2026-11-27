package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/** Owned locations, supplier and resource; never resolves configured owner storages. */
public class InventoryLeafStockFixture {
    public final StorageFixture storages;
    public final InventoryFixture inventory;
    private final ResourceFixture resources;
    private final StorageRegionFixture regions;
    private final RelocationFixture relocations;
    private final TestContext context;
    private final List<StorageResponse> created = new ArrayList<>();
    private final List<StorageResponse> seeded = new ArrayList<>();
    public StorageResponse root, target, control;
    public ResourceResponse resource;
    public final String batch = "leaf-" + UUID.randomUUID();
    private double targetAmount = 7.25;
    private StorageResponse stockedChild;

    public InventoryLeafStockFixture(TestContext context, ApiExecutor executor) {
        this.context = context;
        storages = new StorageFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
    }

    @Step("Arrange isolated leaf, control stock and supplier as ADMIN")
    public void prepare() {
        root = track(storages.createRootStorage("leaf-root-"));
        target = track(storages.createChildStorage(root.getId(), "leaf-target-"));
        control = track(storages.createChildStorage(root.getId(), "leaf-control-"));
        var supplier = track(storages.createExternalChildStorage(root.getId(), "leaf-supplier-"));
        context.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        resource = resources.createUniqueResource("leaf-stock-");
        seeded.add(target);
        seeded.add(control);
        relocations.seedBatchOnStorage(target.getId(), resource.getId(), targetAmount, batch);
        relocations.seedBatchOnStorage(control.getId(), resource.getId(), 99.0, batch + "-control");
        assertUnchanged();
    }

    @Step("Create child of selected location, stock={amount}")
    public StorageResponse addChild(double amount) {
        var child = track(storages.createChildStorage(target.getId(), "leaf-child-"));
        if (amount > 0) {
            seeded.add(child);
            relocations.seedBatchOnStorage(child.getId(), resource.getId(), amount, batch + "-child");
            stockedChild = child;
        }
        return child;
    }

    @Step("Prepare persisted zero stock")
    public void makeZero() {
        inventory.depleteToZero(target.getId(), resource.getId());
        targetAmount = 0;
    }

    @Step("Verify selected, child and control inventories remain unchanged")
    public void assertUnchanged() {
        assertThat(relocations.getResourceStock(target.getId(), resource.getId(), UserRole.ADMIN))
                .as("Selected location stock").isEqualTo(targetAmount);
        assertThat(relocations.getResourceStock(control.getId(), resource.getId(), UserRole.ADMIN))
                .as("Control location stock must remain isolated").isEqualTo(99.0);
        if (stockedChild != null) {
            assertThat(relocations.getResourceStock(stockedChild.getId(), resource.getId(), UserRole.ADMIN))
                    .as("Child stock").isEqualTo(3.5);
        }
    }

    @Step("Cleanup owned data and verify every location archived by repeated GET")
    public void cleanup() {
        if (resource != null) {
            for (var location : seeded) {
                inventory.removeResourceFromStorage(location.getId(), resource.getId(), UserRole.ADMIN);
            }
        }
        TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages);
        SoftAssertions softly = new SoftAssertions();
        for (var location : created) {
            var saved = storages.getById(UserRole.ADMIN, location.getId());
            Allure.addAttachment("Cleanup location " + location.getId(), "active=" + saved.getActive());
            softly.assertThat(saved.getActive()).as("Archived location %s", location.getId()).isFalse();
        }
        if (resource != null) {
            softly.assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            softly.assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        }
        softly.assertAll();
    }

    @Step("Remove owned child stock and archive child")
    public void archiveChild(StorageResponse child) {
        assertThat(created).contains(child);
        inventory.removeResourceFromStorage(child.getId(), resource.getId(), UserRole.ADMIN);
        assertThat(storages.archiveStorage(UserRole.ADMIN, child.getId())).isTrue();
        assertThat(storages.getById(UserRole.ADMIN, child.getId()).getActive()).isFalse();
    }

    private StorageResponse track(StorageResponse storage) {
        created.add(storage);
        Allure.addAttachment("Owned location " + storage.getId(), storage.getName());
        return storage;
    }
}
