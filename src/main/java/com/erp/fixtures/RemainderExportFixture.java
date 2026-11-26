package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.StorageKind;
import com.erp.enums.UserRole;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.assertions.RemainderExportAssertions.ExpectedRow;
import io.qameta.allure.Step;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Same resource on different owned locations detects accidental metadata reuse between rows. */
public class RemainderExportFixture {
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    private final StorageRegionFixture regions;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ExpectedRow> expected = new ArrayList<>();
    private ResourceResponse resource;

    public RemainderExportFixture(TestContext context, ApiExecutor executor) {
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
    }

    @Step("Arrange: усі три kind на власних локаціях у групі {affiliation}")
    public void addKinds(long parentId, String affiliation) {
        if (resource == null) {
            resources.fetchSharedUnit(1);
            resources.fetchSharedResourceCategory();
            resource = resources.createUniqueResource("remainder-columns-");
        }
        for (StorageKind kind : List.of(StorageKind.LOCATION, StorageKind.FLY_POINT, StorageKind.CREW)) {
            var location = storages.createStorage(StorageDataFactory.childStorage(parentId,
                    "remainder-" + kind.name().toLowerCase() + "-").kind(kind)
                    .features(kind == StorageKind.LOCATION
                            ? java.util.Set.of(com.erp.enums.LocationFeature.RELOCATIONS)
                            : java.util.Set.of()).build());
            locations.add(location); // Track before seeding so partial setup is also cleaned.
            BigDecimal amount = new BigDecimal("2.25").add(BigDecimal.valueOf(expected.size()));
            relocations.seedExactStock(location.getId(), resource.getId(), amount.doubleValue());
            expected.add(new ExpectedRow(location.getName(), resource.getName(), switch (kind) {
                case LOCATION -> "Локація";
                case FLY_POINT -> "Точка вильоту";
                case CREW -> "Екіпаж";
            }, affiliation, amount, resource.getUnit().getShortName(), resource.getCategory().getName()));
        }
    }

    public List<ExpectedRow> expected() { return List.copyOf(expected); }

    @Step("Змінити parent лише власної локації та перечитати збережену ієрархію")
    public void moveFirstLocation(long parentId, String affiliation) {
        var location = locations.getFirst();
        var response = storages.update(UserRole.ADMIN, location.getId(),
                StorageDataFactory.fromExisting(location).parentId(parentId).build());
        assertThat(response.statusCode()).isBetween(200, 299);
        var saved = storages.getById(UserRole.ADMIN, location.getId());
        assertThat(saved.getParent().getId()).isEqualTo(parentId);
        var previous = expected.getFirst();
        expected.set(0, new ExpectedRow(previous.storage(), previous.resource(), previous.kind(), affiliation,
                previous.amount(), previous.unit(), previous.category()));
    }

    @Step("Cleanup: обнулити власний ресурс, архівувати ресурс і власні локації")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        if (resource != null) {
            for (var location : locations) {
                try { inventory.removeResourceFromStorage(location.getId(), resource.getId(), UserRole.ADMIN); }
                catch (Throwable error) { errors.add(error); }
            }
            try { assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299); }
            catch (Throwable error) { errors.add(error); }
        }
        try { TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages); }
        catch (Throwable error) { errors.add(error); }
        if (!errors.isEmpty()) {
            var failure = new AssertionError("Remainder export fixture cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }
}
