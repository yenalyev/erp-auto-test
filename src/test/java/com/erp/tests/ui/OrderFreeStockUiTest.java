package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.RelocationState;
import com.erp.fixtures.InventoryFixture;
import com.erp.models.response.OrderResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.pages.InventoryEditPage;
import com.erp.pages.RelocationPage;
import com.erp.pages.RelocationUpdateOutputPage;
import com.erp.pages.UnitManagementPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Orders")
@Feature("REQ-ORD Free stock UI")
public class OrderFreeStockUiTest extends OrderUiTestBase {

    private static final double TOTAL_STOCK = 10.0;
    private static final double HOLD_QTY = 8.0;
    private static final double FREE_SEND_QTY = 2.0;
    private static final double EDIT_INTO_BOOKED_QTY = 5.0;

    @BeforeMethod(alwaysRun = true)
    public void prepareSession() {
        loginAsAdmin();
    }

    @Test(priority = 1)
    @TestCaseId("TC-ORD-101")
    @Story("Inventory free quantity")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Після активної броні колонка «Всього» показує вільну кількість, бейдж 5 і підказку зі складською кількістю 10, бронею 5 та вільною кількістю 5.")
    public void inventoryShowsFreeQuantityHeaderAfterHold() {
        OrderResponse order = prepareManagedInProgressUi();
        new InventoryFixture(testContext, apiExecutor).resetResourceStock(
                gatheringStorageId, resourceId, TOTAL_STOCK, MANAGER);
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, 5.0);

        reopenPageWithSession(GATHERER, gatheringStorageId);
        UnitManagementPage stock = new UnitManagementPage(page).open().waitForInventoryTableSettled();
        var row = page.locator("tbody tr").filter(new Locator.FilterOptions().setHasText(resourceName));
        var badge = row.locator("span:has(> svg.lucide-bookmark)").first();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(badge).hasText("5");
        badge.hover();
        var tooltip = page.getByRole(AriaRole.TOOLTIP);
        for (var value : Map.of("Всього:", 10, "Заброньовано:", 5, "Вільно:", 5).entrySet()) {
            var line = tooltip.getByText(value.getKey(), new Locator.GetByTextOptions().setExact(true))
                    .locator("..");
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(line.locator(":scope > :last-child"))
                    .hasText(value.getValue() + " шт");
        }
        stock.attachScreenshot("TC-ORD-101 — inventory free qty");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.locator("thead")
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Всього").setExact(true))).isVisible();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(badge.locator(".."))
                .containsText("5 шт");
    }

    @Test(priority = 2)
    @TestCaseId("TC-ORD-102")
    @Story("Inventory edit booked hint")
    @Severity(SeverityLevel.NORMAL)
    @Description("Inventory edit: «з них N заброньовано».")
    public void inventoryEditShowsBookedHint() {
        OrderResponse order = prepareManagedInProgressUi();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, 5.0);
        inventoryFixtureOpenIfNeeded();

        reopenPageWithSession(GATHERER, gatheringStorageId);
        InventoryEditPage edit = new InventoryEditPage(page).open(gatheringStorageId);
        edit.attachScreenshot("TC-ORD-102 — booked hint");
        if (page.getByText("заброньовано").count() == 0) {
            throw new AssertionError("Booked hint not visible — session may be closed or resource not on form");
        }
        assertThat(page.getByText("заброньовано").count()).isGreaterThan(0);
    }

    @Test(priority = 3)
    @TestCaseId("TC-ORD-UI-026")
    @Story("Edit send booked limit")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            REQ-ORD AC-10: форма «Редагування видачі» показує заброньований залишок як недоступний
            і не дає зберегти збільшення в цю частину («Підтвердити» disabled).
            """)
    public void editSendFormBlocksBookedQuantity() {
        pinGatheringOnHand(TOTAL_STOCK);
        OrderResponse order = prepareManagedInProgressUi(HOLD_QTY);
        new InventoryFixture(testContext, apiExecutor)
                .resetResourceStock(gatheringStorageId, resourceId, TOTAL_STOCK, MANAGER);
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, HOLD_QTY);

        Long recipientId = elsewhereRecipientId();
        String marker = "TC-ORD-UI-026-" + System.currentTimeMillis();
        RelocationResponse sent = relocationFixture.createSendWithDescription(
                GATHERER, gatheringStorageId, recipientId, resourceId, FREE_SEND_QTY, marker);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);

        reopenPageWithSession(MANAGER, gatheringStorageId);
        RelocationPage journal = new RelocationPage(page).open().openInTransitTab();
        journal.attachScreenshot("TC-ORD-UI-026 — in transit");
        RelocationUpdateOutputPage form = journal.clickEditSendInRow(sent.getId(), marker);
        form.waitForBookedLimitHint();
        form.attachScreenshot("TC-ORD-UI-026 — booked hint");
        assertThat(form.hasBookedUnavailableHint())
                .as("Підказка «заброньовано … (недоступно)»")
                .isTrue();

        form.fillProductAmount(EDIT_INTO_BOOKED_QTY);
        form.attachScreenshot("TC-ORD-UI-026 — amount into booked");
        assertThat(form.showsAmountOverAvailable() || form.isConfirmDisabled())
                .as("Кількість понад вільний ліміт: помилка на полі або «Підтвердити» disabled")
                .isTrue();
        assertThat(form.isConfirmDisabled())
                .as("«Підтвердити» disabled коли кількість заходить у бронь")
                .isTrue();
        RelocationResponse saved = relocationFixture.findInTransitById(MANAGER, gatheringStorageId, sent.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getItems()).singleElement()
                .satisfies(item -> assertThat(item.getAmount())
                        .isEqualByComparingTo(java.math.BigDecimal.valueOf(FREE_SEND_QTY)));
    }

    private void inventoryFixtureOpenIfNeeded() {
        new InventoryFixture(testContext, apiExecutor).openSession(gatheringStorageId);
    }

    private void pinGatheringOnHand(double onHandTarget) {
        InventoryFixture inventory = new InventoryFixture(testContext, apiExecutor);
        RuntimeException last = null;
        for (int attempt = 0; attempt < 5; attempt++) {
            orderFixture.clearInProgressOrders(MANAGER, gatheringStorageId, requesterStorageId);
            try {
                inventory.resetResourceStock(gatheringStorageId, resourceId, onHandTarget, MANAGER);
                return;
            } catch (RuntimeException e) {
                last = e;
                log.warn("pinGatheringOnHand attempt {} failed: {}", attempt + 1, e.getMessage());
            }
        }
        throw new AssertionError(
                "Cannot pin gathering on-hand to " + onHandTarget
                        + (last == null ? "" : ": " + last.getMessage()), last);
    }

    private Long elsewhereRecipientId() {
        long controlStorageId = ConfigProvider.getPrimaryTestLocationId();
        if (controlStorageId != gatheringStorageId) {
            return controlStorageId;
        }
        return ConfigProvider.getSecondaryTestLocationId();
    }
}
