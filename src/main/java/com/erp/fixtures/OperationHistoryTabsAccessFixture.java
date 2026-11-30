package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.UserRole;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.BusinessCalendar;
import io.qameta.allure.Allure;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** A/B under an isolated parent, plus foreign C, with positive controls in each location. */
public class OperationHistoryTabsAccessFixture {
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final EquipmentFixture equipment;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    private final TestContext context;
    public final LocalDate today = BusinessCalendar.today();
    public StorageResponse parent;
    private ResourceResponse parentResource;
    private Long parentReceive;
    public StorageResponse grandchild;
    public ResourceResponse grandchildResource;
    private Long grandchildReceive;
    public EquipmentResponse parentEquipment;
    public EquipmentResponse grandchildEquipment;
    private Long parentEquipmentReceive;
    private Long grandchildEquipmentReceive;
    public final List<StorageResponse> locations = new ArrayList<>();
    public final List<ResourceResponse> resourceItems = new ArrayList<>();
    public final List<EquipmentResponse> units = new ArrayList<>();
    private final List<Long> receives = new ArrayList<>();
    private final List<Long> equipmentReceives = new ArrayList<>();
    private final java.util.Set<Long> historicalEquipment = new java.util.HashSet<>();

    /** User-approved cleanup: settled audit history remains; only own moved units are retired. */
    public void retainHistoricalEquipment(Long equipmentId) { historicalEquipment.add(equipmentId); }

    public OperationHistoryTabsAccessFixture(TestContext context, ApiExecutor executor) {
        this.context = context;
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        equipment = new EquipmentFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        this.executor = executor;
    }
    private final ApiExecutor executor;

    public void prepare() {
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        equipment.prepareCategoryContext();
        long supplier = RelocationStockSeeder.resolveSupplierStorageId();
        parent = createRoot("hist-tabs-access-parent-");
        for (String label : List.of("a", "b", "c")) {
            StorageResponse location = label.equals("c") ? createRoot("hist-tabs-access-c-")
                    : storages.createChildStorage(parent.getId(), "hist-tabs-access-" + label + "-");
            locations.add(location);
            ResourceResponse resource = resources.createUniqueResource("hist-tabs-access-" + label + "-resource-");
            resourceItems.add(resource);
            var response = executor.executeRelocationReceive(RelocationDataFactory.buildReceiveRequest(supplier,
                    location.getId(), resource.getId(), 3.0, RelocationDataFactory.uniqueBatchNumber())
                    .toBuilder().date(today).build(), UserRole.ADMIN);
            assertThat(response.statusCode()).isBetween(200, 299);
            receives.add(response.as(RelocationResponse.class).getId());
            EquipmentResponse unit = equipment.createEquipmentOnStorage(UserRole.ADMIN, location.getId(),
                    context.get(ContextKey.EQUIPMENT_CATEGORY_ID));
            units.add(unit);
            equipmentReceives.add(equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, location.getId(), unit.getId()));
        }
    }

    private StorageResponse createRoot(String prefix) {
        return storages.createStorage(com.erp.models.request.StorageRequest.builder()
                .name(com.erp.data.factories.storage.StorageDataFactory.uniqueName(prefix))
                .kind(com.erp.enums.StorageKind.LOCATION)
                .features(java.util.Set.of(com.erp.enums.LocationFeature.RELOCATIONS, com.erp.enums.LocationFeature.EQUIPMENT))
                .relation(com.erp.enums.StorageRelation.INTERNAL)
                .accessMode(com.erp.enums.StorageAccessMode.FULL_ACCESS).build());
    }

    public void cleanup() {
        List<String> errors = new ArrayList<>();
        if (grandchildEquipment != null) attempt(errors, () -> equipment.deleteRelocation(UserRole.ADMIN,
                grandchildEquipmentReceive != null ? grandchildEquipmentReceive : equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, grandchild.getId(), grandchildEquipment.getId()), grandchild.getId()));
        if (parentEquipment != null) attempt(errors, () -> equipment.deleteRelocation(UserRole.ADMIN,
                parentEquipmentReceive != null ? parentEquipmentReceive : equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, parent.getId(), parentEquipment.getId()), parent.getId()));
        if (grandchildReceive != null) attempt(errors, () -> relocations.deleteRelocation(UserRole.ADMIN, grandchildReceive, grandchild.getId()));
        if (grandchildResource != null) {
            attempt(errors, () -> inventory.removeResourceFromStorage(grandchild.getId(), grandchildResource.getId(), UserRole.ADMIN));
            attempt(errors, () -> {
                assertThat(resources.deactivate(UserRole.ADMIN, grandchildResource.getId()).statusCode()).isBetween(200, 299);
                assertThat(resources.getById(UserRole.ADMIN, grandchildResource.getId()).getActive()).isFalse();
            });
        }
        if (grandchild != null) attempt(errors, () -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, grandchild.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, grandchild.getId()).getActive()).isFalse();
        });
        if (parentReceive != null) attempt(errors, () -> relocations.deleteRelocation(UserRole.ADMIN, parentReceive, parent.getId()));
        for (int i = 0; i < units.size(); i++) {
            int index = i;
            attempt(errors, () -> {
                if (historicalEquipment.contains(units.get(index).getId())) {
                    equipment.changeEquipmentStatus(UserRole.ADMIN, units.get(index).getId(), com.erp.enums.EquipmentStatus.RETIRED);
                    assertThat(executor.execute(com.erp.api.endpoints.ApiEndpointDefinition.EQUIPMENT_GET_BY_ID,
                            UserRole.ADMIN, null, units.get(index).getId()).as(EquipmentResponse.class).getStatus())
                            .isEqualTo(com.erp.enums.EquipmentStatus.RETIRED);
                    return;
                }
                long id = index < equipmentReceives.size() ? equipmentReceives.get(index)
                        : equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, locations.get(index).getId(), units.get(index).getId());
                equipment.deleteRelocation(UserRole.ADMIN, id, locations.get(index).getId());
            });
        }
        for (int i = 0; i < receives.size(); i++) {
            int index = i;
            attempt(errors, () -> relocations.deleteRelocation(UserRole.ADMIN, receives.get(index), locations.get(index).getId()));
        }
        for (int i = 0; i < resourceItems.size(); i++) {
            int index = i;
            attempt(errors, () -> inventory.removeResourceFromStorage(locations.get(index).getId(), resourceItems.get(index).getId(), UserRole.ADMIN));
            attempt(errors, () -> {
                assertThat(resources.deactivate(UserRole.ADMIN, resourceItems.get(index).getId()).statusCode()).isBetween(200, 299);
                assertThat(resources.getById(UserRole.ADMIN, resourceItems.get(index).getId()).getActive()).isFalse();
            });
        }
        if (parentResource != null) {
            attempt(errors, () -> inventory.removeResourceFromStorage(parent.getId(), parentResource.getId(), UserRole.ADMIN));
            attempt(errors, () -> {
                assertThat(resources.deactivate(UserRole.ADMIN, parentResource.getId()).statusCode()).isBetween(200, 299);
                assertThat(resources.getById(UserRole.ADMIN, parentResource.getId()).getActive()).isFalse();
            });
        }
        for (StorageResponse location : locations) attempt(errors, () -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
        });
        if (parent != null) attempt(errors, () -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, parent.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, parent.getId()).getActive()).isFalse();
        });
        Allure.addAttachment("History tabs access data cleanup", errors.isEmpty() ? "PASS: independent receipts deleted; user-approved immutable history/receipt anchors retained for retired own equipment "
                + historicalEquipment + "; resource rows removed, resources and locations inactive" : String.join("\n", errors));
        assertThat(errors).as("History tabs access fixture cleanup").isEmpty();
    }

    /** Positive control for export: an authorised P row must survive exclusion of ungranted children. */
    public ResourceResponse prepareParentResource() {
        if (parentResource != null) return parentResource;
        parentResource = resources.createUniqueResource("hist-tabs-access-parent-resource-");
        long supplier = RelocationStockSeeder.resolveSupplierStorageId();
        var response = executor.executeRelocationReceive(RelocationDataFactory.buildReceiveRequest(supplier,
                parent.getId(), parentResource.getId(), 7.0, RelocationDataFactory.uniqueBatchNumber())
                .toBuilder().date(today).build(), UserRole.ADMIN);
        assertThat(response.statusCode()).isBetween(200, 299);
        parentReceive = response.as(RelocationResponse.class).getId();
        return parentResource;
    }

    public ResourceResponse prepareGrandchildResource() {
        if (grandchildResource != null) return grandchildResource;
        if (grandchild == null) grandchild = storages.createChildStorage(locations.getFirst().getId(), "hist-tabs-access-grandchild-");
        grandchildResource = resources.createUniqueResource("hist-tabs-access-grandchild-resource-");
        long supplier = RelocationStockSeeder.resolveSupplierStorageId();
        var response = executor.executeRelocationReceive(RelocationDataFactory.buildReceiveRequest(supplier,
                grandchild.getId(), grandchildResource.getId(), 11.0, RelocationDataFactory.uniqueBatchNumber())
                .toBuilder().date(today).build(), UserRole.ADMIN);
        assertThat(response.statusCode()).isBetween(200, 299);
        grandchildReceive = response.as(RelocationResponse.class).getId();
        return grandchildResource;
    }

    @io.qameta.allure.Step("SUBTREE: контрольне обладнання на батькові та онуку")
    public void prepareParentAndGrandchildEquipment() {
        if (grandchild == null) grandchild = storages.createChildStorage(locations.getFirst().getId(), "hist-tabs-access-grandchild-");
        if (parentEquipment == null) {
            parentEquipment = equipment.createEquipmentOnStorage(UserRole.ADMIN, parent.getId(), context.get(ContextKey.EQUIPMENT_CATEGORY_ID));
            parentEquipmentReceive = equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, parent.getId(), parentEquipment.getId());
        }
        if (grandchildEquipment == null) {
            grandchildEquipment = equipment.createEquipmentOnStorage(UserRole.ADMIN, grandchild.getId(), context.get(ContextKey.EQUIPMENT_CATEGORY_ID));
            grandchildEquipmentReceive = equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, grandchild.getId(), grandchildEquipment.getId());
        }
    }

    private void attempt(List<String> errors, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { errors.add(e.toString()); }
    }
}
