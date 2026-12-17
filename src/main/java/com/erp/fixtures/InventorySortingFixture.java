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

/** Read-only sorting scenarios share data; all locations, including the supplier, are owned. */
public class InventorySortingFixture {
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final RelocationFixture relocations;
    private final AlertFixture alerts;
    private final TestContext context;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> items = new ArrayList<>();
    private final List<long[]> seeded = new ArrayList<>();
    public StorageResponse target, control;
    public final String marker = "sort-" + UUID.randomUUID().toString().substring(0, 8);
    private final double[] amounts = {2.5, 100, 10, 0, 4, 0};

    public InventorySortingFixture(TestContext context, ApiExecutor executor) {
        this.context = context;
        storages = new StorageFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
        alerts = new AlertFixture(context, executor);
    }

    @Step("Arrange A=2.5/M=100 plain; N=4/Z=10 low; B=0/Y=0 absent; control Z=99")
    public void prepare() {
        var root = track(storages.createRootStorage("sort-root-"));
        target = track(storages.createChildStorage(root.getId(), "sort-target-"));
        control = track(storages.createChildStorage(root.getId(), "sort-control-"));
        var supplier = track(storages.createExternalChildStorage(root.getId(), "sort-supplier-"));
        context.set(ContextKey.RELOCATION_SUPPLIER_ID, supplier.getId());
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        String[] labels = {"A-", "M-", "Z-", "Y-", "N-", "B-"};
        for (int i = 0; i < labels.length; i++) {
            var resource = resources.createUniqueResource(labels[i] + marker + "-");
            items.add(resource);
            seed(target, resource, amounts[i] == 0 ? 1 : amounts[i]);
            if (i >= 2) {
                alerts.createOrUpdateStockAlert(UserRole.ADMIN, target.getId(), resource.getId(), 20);
                if (amounts[i] == 0) {
                    inventory.resetResourceStock(target.getId(), resource.getId(), 0, UserRole.ADMIN);
                    var zero = inventory.findItemIncludingZero(target.getId(), resource.getId(), UserRole.ADMIN);
                    assertThat(zero).as("Persisted zero with active alert").isNotNull();
                    assertThat(zero.getWeight()).isEqualTo(AlertFixture.RED_WEIGHT);
                }
            }
        }
        seed(control, items.get(2), 99);
        assertUnchanged();
    }

    public List<String> names() { return items.stream().map(ResourceResponse::getName).toList(); }

    public List<String> alphabeticalNames() { return names().stream().sorted().toList(); }

    /** Default: zero alerts, low-stock alerts, then ordinary rows; A-Z within each group. */
    public List<String> defaultOrder() {
        return List.of(names().get(5), names().get(3), names().get(4), names().get(2), names().get(0), names().get(1));
    }

    public List<Double> amountsAscending() { return List.of(0.0, 0.0, 2.5, 4.0, 10.0, 100.0); }

    @Step("GET verifies exact target quantities and isolated control quantities")
    public void assertUnchanged() {
        for (int i = 0; i < items.size(); i++) {
            assertThat(relocations.getResourceStock(target.getId(), items.get(i).getId(), UserRole.ADMIN))
                    .as("Target %s", items.get(i).getName()).isEqualTo(amounts[i]);
            assertThat(relocations.getResourceStock(control.getId(), items.get(i).getId(), UserRole.ADMIN))
                    .as("Control %s", items.get(i).getName()).isEqualTo(i == 2 ? 99 : 0);
        }
    }

    @Step("Cleanup all owned artifacts, continuing after errors; GET verifies archived locations/resources")
    public void cleanup() {
        SoftAssertions softly = new SoftAssertions();
        if (target != null) attempt(softly, () -> {
            alerts.deleteAlertForStorage(target.getId(), UserRole.ADMIN);
            assertThat(alerts.getByStorageId(target.getId(), UserRole.ADMIN)).isNull();
        });
        for (var pair : seeded) attempt(softly, () -> {
            inventory.removeResourceFromStorage(pair[0], pair[1], UserRole.ADMIN);
            assertThat(relocations.getResourceStock(pair[0], pair[1], UserRole.ADMIN)).isZero();
        });
        attempt(softly, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        for (var location : locations) attempt(softly, () -> {
            var saved = storages.getById(UserRole.ADMIN, location.getId());
            Allure.addAttachment("Sorting cleanup location " + location.getId(), "active=" + saved.getActive());
            assertThat(saved.getActive()).as("Archived location %s", location.getId()).isFalse();
        });
        for (var resource : items) attempt(softly, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        softly.assertAll();
    }

    private void seed(StorageResponse location, ResourceResponse resource, double amount) {
        seeded.add(new long[]{location.getId(), resource.getId()});
        relocations.seedBatchOnStorage(location.getId(), resource.getId(), amount, marker + "-" + seeded.size());
    }

    private StorageResponse track(StorageResponse location) {
        locations.add(location);
        Allure.addAttachment("Sorting owned location " + location.getId(), location.getName());
        return location;
    }

    private static void attempt(SoftAssertions softly, Runnable action) {
        try { action.run(); }
        catch (Exception | AssertionError error) { softly.fail("Cleanup: " + error.getMessage(), error); }
    }
}
