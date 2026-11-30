package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.StorageKind;
import com.erp.enums.StorageRelation;
import com.erp.enums.UnitType;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.OrderResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.OrderListPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.EnumSet;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Orders")
@Feature("REQ-ORD Orders UI")
public class OrderCreateEditUiTest extends OrderUiTestBase {

    @BeforeMethod(alwaysRun = true)
    public void prepareSession() {
        loginAsOwner();
    }

    @Test(priority = 1)
    @TestCaseId("TC-ORD-UI-005")
    @Story("Create order dialog")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Натиснути «Створити замовлення» → діалог «Нове замовлення».
            У формі видимий селектор локації доставки.
            Submit без рядків → валідація «Додайте хоча б один ресурс».
            """)
    public void createDialogShowsValidationOnEmptySubmit() {
        OrderListPage ordersPage = new OrderListPage(page).open();

        if (!ordersPage.isCreateButtonVisible()) {
            throw new AssertionError("Create order button not visible for requester on requester UNIT");
        }
        if (ordersPage.isCreateDisabled()) {
            throw new AssertionError("Create order button disabled — cannot open create dialog");
        }

        ordersPage.clickCreateOrder();

        assertThat(ordersPage.isDeliveryStorageSelectorVisible())
                .as("Форма створення має містити селектор локації доставки")
                .isTrue();

        ordersPage.submitCreateDialog();

        assertThat(ordersPage.isCreateValidationVisible())
                .as("Порожній submit має показати «Додайте хоча б один ресурс»")
                .isTrue();
    }

    @Test(priority = 2)
    @TestCaseId("TC-ORD-UI-008")
    @Story("Delivery location selector types")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Селектор доставки показує активні UNIT, STORAGE і PRODUCTION.
            CREW та FLY_POINT відсутні у списку опцій.
            """)
    public void deliverySelectorContainsOnlySupportedLocationTypes() {
        try {
            StorageResponse unit = createOrderDestination(storageFixture, "ord-delivery-unit-", UnitType.UNIT);
            StorageResponse storage = createOrderDestination(storageFixture, "ord-delivery-storage-", UnitType.STORAGE);
            StorageResponse production = createOrderDestination(
                    storageFixture, "ord-delivery-production-", UnitType.PRODUCTION);
            StorageResponse crew = storageFixture.createCrewStorage(requesterStorageId, "ord-delivery-crew-");
            StorageResponse flyPoint = storageFixture.createFlyPointStorage(requesterStorageId, "ord-delivery-fly-");

            loginAsAdmin();
            OrderListPage ordersPage = new OrderListPage(page).open().clickCreateOrder();

            List<String> initialOptions = ordersPage
                    .openDeliveryStorageSelector()
                    .collectDeliveryStorageOptionLabels();
            assertThat(initialOptions)
                    .as("Початковий список не містить CREW")
                    .noneMatch(label -> label.contains(crew.getName()));
            assertThat(initialOptions)
                    .as("Початковий список не містить FLY_POINT")
                    .noneMatch(label -> label.contains(flyPoint.getName()));

            for (StorageResponse allowed : List.of(unit, storage, production)) {
                assertThat(initialOptions)
                        .as("%s має бути доступна в selector", allowed.getKind())
                        .anyMatch(label -> label.contains(allowed.getName()));
            }

            for (StorageResponse forbidden : List.of(crew, flyPoint)) {
                assertThat(initialOptions)
                        .as("%s не повинна з'являтися у selector", forbidden.getKind())
                        .noneMatch(label -> label.contains(forbidden.getName()));
            }
        } finally {
            storageFixture.deactivateTrackedStorages(MANAGER);
        }
    }

    @Test(priority = 3)
    @TestCaseId("TC-ORD-UI-009")
    @Story("Select explicit delivery location")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Обрати STORAGE, відмінний від поточного workspace.
            Селектор зберігає явно обрану локацію доставки у формі.
            """)
    public void keepsExplicitlySelectedDeliveryStorage() {
        StorageFixture destinations = new StorageFixture(testContext, apiExecutor);
        try {
            // The form is scoped to the current requester UNIT; a sibling under the
            // availability root is not a valid delivery option for this workspace.
            StorageResponse destination = createOrderDestination(
                    destinations, "ord-delivery-storage-", UnitType.STORAGE);
            assertThat(destination.getKind()).isEqualTo(StorageKind.LOCATION);
            loginAsAdmin();
            OrderListPage ordersPage = new OrderListPage(page).open().clickCreateOrder();
            ordersPage.selectDeliveryStorageByName(destination.getName());

            assertThat(ordersPage.getSelectedDeliveryStorageLabel())
                    .as("У формі має залишитися явно обрана локація доставки")
                    .contains(destination.getName());
        } finally {
            destinations.deactivateTrackedStorages(MANAGER);
        }
    }

    private StorageResponse createOrderDestination(StorageFixture fixture, String prefix, UnitType type) {
        var builder = StorageDataFactory.childStorage(requesterStorageId, prefix, type, StorageRelation.INTERNAL);
        var features = EnumSet.copyOf(builder.build().getFeatures());
        features.add(LocationFeature.ORDERS);
        return fixture.createStorage(builder.features(features).build());
    }

    @Test(priority = 4)
    @TestCaseId("TC-ORD-UI-006")
    @Story("Edit NEW order")
    @Description("Редагувати NEW (update): Зберегти видима; після take-to-work edit зникає.")
    public void saveVisibleOnNewThenHiddenAfterTakeToWork() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);
        new OrderListPage(page).openDeepLink(order.getId());
        page.getByTestId("order-detail-edit").click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.getByTestId("order-detail-edit-save")).isVisible();

        loginAsAdmin();
        orderFixture.takeToWork(MANAGER, order.getId(), requesterStorageId);
        loginAsOwner();
        OrderListPage ordersPage = new OrderListPage(page).openDeepLink(order.getId()).waitForOrderState("В роботі");
        assertThat(ordersPage.isEditOrderVisible()).isFalse();
        assertThat(ordersPage.isSaveButtonVisible())
                .as("Після take-to-work редагування має зникнути")
                .isFalse();
    }
}
