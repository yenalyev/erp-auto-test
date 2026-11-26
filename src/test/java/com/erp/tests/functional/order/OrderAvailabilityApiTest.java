package com.erp.tests.functional.order;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.OrderAvailabilityLocationResponse;
import com.erp.models.response.OrderAvailabilityResponse;
import com.erp.models.response.OrderResponse;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Orders")
@Feature("REQ-ORD Order availability")
public class OrderAvailabilityApiTest extends OrderApiTestBase {

    @Test(priority = 10)
    @TestCaseId("TC-ORD-050")
    @Story("Resource availability")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetAvailabilityForInProgressOrder() {
        OrderResponse order = prepareManagedInProgress();

        List<OrderAvailabilityResponse> availability = orderFixture.getAvailability(
                MANAGER, order.getId(), requesterStorageId);

        assertThat(availability).isNotEmpty();
        OrderAvailabilityResponse line = availability.stream()
                .filter(a -> resourceId.equals(a.getResourceId()))
                .findFirst()
                .orElseThrow();
        assertThat(line.getLocations()).isNotEmpty();

        OrderAvailabilityLocationResponse location = line.getLocations().stream()
                .filter(l -> gatheringStorageId.equals(l.getStorageId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("У доступності немає створеного складу збору " + gatheringStorageId));
        assertThat(location.getAmount()).isNotNull();
        assertThat(location.getAmount().doubleValue()).isGreaterThan(0);
        if (location.getHeldByThisOrder() != null) {
            assertThat(location.getHeldByThisOrder().doubleValue()).isGreaterThanOrEqualTo(0);
        }
        assertThat(line.getProduction())
                .as("CPMA-725: production[] is present (empty when no open ВЗ)")
                .isNotNull();
    }

    @Test(priority = 11)
    @TestCaseId("TC-ORD-051")
    @Story("Availability scope")
    @Description("Запас того самого ресурсу всередині дерева доступний, а запас підрозділу за межами дерева виключений.")
    public void testAvailabilityScopedToConfiguredRoot() {
        OrderResponse order = prepareManagedInProgress();
        long root = ConfigProvider.getOrderAvailabilityRootStorageId();
        var storages = new StorageFixture(testContext, apiExecutor);
        assertThat(hasAncestor(storages, gatheringStorageId, root)).isTrue();
        assertThat(hasAncestor(storages, requesterStorageId, root)).isFalse();

        try {
            relocationFixture.seedExactStock(requesterStorageId, resourceId, 3.0, MANAGER);
            List<OrderAvailabilityResponse> availability = orderFixture.getAvailability(
                    MANAGER, order.getId(), requesterStorageId);
            assertThat(availability).filteredOn(line -> resourceId.equals(line.getResourceId()))
                    .singleElement().satisfies(line -> assertThat(line.getLocations())
                            .extracting(OrderAvailabilityLocationResponse::getStorageId)
                            .contains(gatheringStorageId).doesNotContain(requesterStorageId));
        } finally {
            inventoryFixture.resetResourceStock(requesterStorageId, resourceId, 0.0, MANAGER);
        }
    }

    private static boolean hasAncestor(StorageFixture storages, Long id, long root) {
        while (id != null) {
            if (id == root) return true;
            var parent = storages.getById(UserRole.ADMIN, id).getParent();
            id = parent == null ? null : parent.getId();
        }
        return false;
    }

    @Test(priority = 12)
    @TestCaseId("TC-ORD-052")
    @Story("Availability without root config")
    @Description("""
            Ізольована ERP з JDBC. ADMIN готує замовлення та залишки на створених для тесту локаціях.
            Без order_availability_root_storage API повертає доступність для обох локацій із запасом.
            Фікстура після перевірки відновлює початкове глобальне налаштування з його знімка.
            """)
    public void testAvailabilityWithoutRootConfig() {
        if (!Boolean.getBoolean("order.availability.isolated-erp")
                || !ConfigProvider.useDatabase() || getDbHelper() == null) {
            throw new SkipException("TC-ORD-052 змінює глобальний параметр. Запустіть на ізольованій ERP "
                    + "з -Dorder.availability.isolated-erp=true -Duse.database=true");
        }
        OrderResponse order = prepareManagedInProgress();
        try {
            relocationFixture.seedExactStock(requesterStorageId, resourceId, 3.0, MANAGER);
            orderFixture.withoutAvailabilityRootConfig(getDbHelper(), () -> {
                List<OrderAvailabilityResponse> availability = orderFixture.getAvailability(
                        MANAGER, order.getId(), requesterStorageId);
                assertThat(availability)
                        .filteredOn(line -> resourceId.equals(line.getResourceId()))
                        .singleElement().satisfies(line -> assertThat(line.getLocations())
                                .extracting(OrderAvailabilityLocationResponse::getStorageId)
                                .contains(gatheringStorageId, requesterStorageId));
            });
        } finally {
            inventoryFixture.resetResourceStock(requesterStorageId, resourceId, 0.0, MANAGER);
        }
    }

    @Test(priority = 13)
    @TestCaseId("TC-ORD-053")
    @Story("Availability RBAC")
    @Description("Availability лише з manage на requester.")
    public void testAvailabilityRequiresManageOnRequester() {
        OrderResponse order = prepareManagedInProgress();
        Response denied = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_GET_AVAILABILITY,
                REQUESTER,
                null,
                order.getId(),
                requesterStorageId);
        assertThat(denied.statusCode()).isEqualTo(403);
    }
}
