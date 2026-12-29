package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.EquipmentProvider;
import com.erp.enums.UserRole;
import com.erp.models.request.EquipmentCreateRequest;
import com.erp.models.request.EquipmentRequest;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;

import java.util.List;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

public class PlanningEquipmentFixture {
    private final ApiExecutor api;
    private final TestContext context;
    private final EquipmentFixture equipment;
    private final StorageFixture storages;
    private final long storageId;
    private Long id;
    private Long supplierId;
    private boolean configured;

    public PlanningEquipmentFixture(TestContext context, ApiExecutor api, long storageId) {
        this.api = api;
        this.context = context;
        this.storageId = storageId;
        this.equipment = new EquipmentFixture(context, api);
        this.storages = new StorageFixture(context, api);
    }

    @Step("Створити обладнання та активувати його для планування")
    public long create(String marker) {
        equipment.prepareCategoryContext();
        supplierId = storages.createSupplierStorage(marker + "-equipment-supplier").getId();
        var request = EquipmentCreateRequest.builder().storageId(storageId).senderStorageId(supplierId)
                .invoiceNumber(marker).isPaidByCash(false).items(List.of(EquipmentRequest.builder()
                .name(marker + "-equipment").inventoryNumber(marker).serialNumber(marker)
                .provider(EquipmentProvider.VOLUNTEER)
                .categoryId(context.get(ContextKey.EQUIPMENT_CATEGORY_ID)).build())).build();
        var response = api.executeEquipmentCreate(request, UserRole.ADMIN);
        assertThat(response.statusCode()).as(response.asString()).isBetween(200, 299);
        id = EquipmentFixture.createdEquipment(response).getFirst().getId();
        var saved = api.execute(PLANNING_EQUIPMENT_CONFIGURE, UserRole.ADMIN, List.of(
                Map.of("equipmentId", id, "configuration", Map.of("productionArea", "CPK"))), storageId);
        assertThat(saved.statusCode()).as(saved.asString()).isBetween(200, 299);
        configured = true;
        return id;
    }

    @Step("Видалити конфігурацію та отримання власного обладнання, перевірити GET")
    public void cleanup() {
        try {
            if (id != null) cleanupEquipment();
        } finally {
            if (supplierId != null) {
                assertThat(storages.deactivate(UserRole.ADMIN, supplierId).statusCode()).isIn(200, 204);
                assertThat(storages.getById(UserRole.ADMIN, supplierId).getActive()).isFalse();
                storages.untrackForCleanup(supplierId);
            }
        }
    }

    private void cleanupEquipment() {
        try {
            if (configured) {
                var deleted = api.execute(PLANNING_EQUIPMENT_CONFIGURATION_DELETE, UserRole.ADMIN, null, id, storageId);
                assertThat(deleted.statusCode()).as(deleted.asString()).isBetween(200, 299);
            }
        } finally {
            var receive = equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, storageId, id);
            equipment.deleteRelocation(UserRole.ADMIN, receive, storageId);
            assertThat(api.execute(EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id).statusCode()).isEqualTo(404);
        }
    }
}
