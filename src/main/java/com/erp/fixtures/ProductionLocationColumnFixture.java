package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import lombok.Getter;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Owned production locations and one identifiable journal row per location. */
@Getter
public class ProductionLocationColumnFixture {
    private final ApiExecutor api;
    private final TestContext context;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final ProductionFixture production;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> catalog = new ArrayList<>();
    private final List<ManufacturingItemResponse> records = new ArrayList<>();
    private final String marker = "prod-loc-" + UUID.randomUUID().toString().substring(0, 8);
    private StorageResponse parent;
    private TechnologicalMapResponse techMap;

    public ProductionLocationColumnFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        this.context = context;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        production = new ProductionFixture(context, api);
    }

    @Step("Arrange: ізольовані parent/A/B, техкарта й два записи виробництва")
    public void prepare() {
        prepareLocations("A", "B");
        prepareTechMap();
        for (int i = 0; i < locations.size(); i++) {
            var location = locations.get(i);
            RelocationStockSeeder.receiveFromSupplier(api, UserRole.ADMIN, location.getId(),
                    Map.of(catalog.get(0).getId(), 30.0, catalog.get(1).getId(), 20.0));
            records.add(production.createAs(UserRole.ADMIN, location.getId(), techMap, 1, marker + "-batch-" + i));
        }
        Allure.addAttachment("Production location fixture IDs", "parent=" + parent.getId()
                + "; locations=" + locations.stream().map(StorageResponse::getId).toList()
                + "; records=" + records.stream().map(ManufacturingItemResponse::getId).toList());
    }

    @Step("Підготувати один серійний запис для журналу виробництва")
    public void prepareSingleLocation() {
        prepareLocations("journal");
        long storageId = locations.getFirst().getId();
        prepareTechMap();
        var inventory = new InventoryFixture(context, api);
        inventory.openSession(storageId);
        try {
            var openingStock = Map.of(catalog.get(0).getId(), 30.0, catalog.get(1).getId(), 20.0);
            inventory.conductInventory(storageId, UserRole.ADMIN, InventoryDataFactory.seedAmounts(openingStock));
        } finally {
            inventory.closeSession(storageId);
        }
        records.add(production.createAs(UserRole.ADMIN, storageId, techMap, 1,
                ProductionDataFactory.uniqueBatchNumber(), LocalDate.now(ZoneId.of("Europe/Kyiv"))));
    }

    private void prepareLocations(String... suffixes) {
        parent = storages.createRootStorage(marker + "-parent-");
        parent = storages.ensureProductionFeature(UserRole.ADMIN, parent.getId());
        for (String suffix : suffixes) {
            locations.add(storages.createProductionStorage(parent.getId(), marker + "-" + suffix + "-"));
        }
    }

    private void prepareTechMap() {
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        for (String suffix : List.of("input1", "input2", "output")) {
            catalog.add(resources.createUniqueResource(marker + "-" + suffix));
        }
        var locationIds = Set.copyOf(locations.stream().map(StorageResponse::getId).toList());
        techMap = production.getTechMapFixture().createTechMapWithRequest(UserRole.ADMIN,
                TechnologicalMapDataFactory.createProductionTechMap(catalog, locations.getFirst().getId())
                        .name(marker + "-map").storageIds(locationIds).build());
    }

    @Step("Повторний GET: обидва записи та їх локації незмінні")
    public void assertRecordsUnchanged() {
        for (var record : records) {
            assertThat(production.getById(UserRole.ADMIN, record.getId(), record.getStorage().getId()))
                    .usingRecursiveComparison().isEqualTo(record);
        }
    }

    @Step("Cleanup: власні записи, техкарта, ресурси та архівація parent/A/B з GET")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        for (var record : records) attempt(errors, () ->
                production.deleteAs(UserRole.ADMIN, record.getId(), record.getStorage().getId()));
        if (techMap != null) attempt(errors, () -> {
            assertThat(production.getTechMapFixture()
                    .deactivateTechMap(UserRole.ADMIN, techMap.getId(), locations.getFirst().getId()).statusCode()).isBetween(200, 299);
            assertThat(production.getTechMapFixture().getActiveTechMapsByName(
                    locations.getFirst().getId(), UserRole.ADMIN, techMap.getName()))
                    .extracting(TechnologicalMapResponse::getId).doesNotContain(techMap.getId());
        });
        // Zeroing stock leaves StorageItem rows, which still block resource archival.
        // This existing helper sends removed=true and verifies that even zero rows disappeared.
        Set<Long> resourceIds = new HashSet<>(catalog.stream().map(ResourceResponse::getId).toList());
        for (var location : locations) attempt(errors, () -> ProductionAlternativeBatchFixture
                .removeOwnedStockRows(context, api, location.getId(), resourceIds));
        // archiveStorage clears remaining seed stock and verifies registry ownership.
        List<StorageResponse> reverse = new ArrayList<>(locations);
        Collections.reverse(reverse);
        if (parent != null) reverse.add(parent);
        for (var location : reverse) attempt(errors, () -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive())
                    .as("Archived own location %s", location.getId()).isFalse();
        });
        for (var resource : catalog) attempt(errors, () -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        });
        Allure.addAttachment("Production location cleanup", "locations="
                + reverse.stream().map(StorageResponse::getId).toList() + "; errors=" + errors.size());
        if (!errors.isEmpty()) {
            AssertionError failure = new AssertionError("Production location cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }

    private static void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { errors.add(e); }
    }
}
