package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryRevertFixture;
import com.erp.pages.InventoryProcessesPage;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.concurrent.atomic.AtomicInteger;

import static com.erp.models.response.InventoryEventResponse.Type.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Inventory")
@Feature("REQ-INV-REVERT")
public class InventoryRevertUiTest extends BaseUITest {
    private InventoryRevertFixture data;

    @BeforeMethod(alwaysRun = true)
    public void prepareOwnedScenario() {
        data = new InventoryRevertFixture(testContext, apiExecutor);
        data.prepare(); data.count();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnedScenario() { if (data != null) data.cleanup(); }

    private InventoryProcessesPage open() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.source.getId());
        var journal = new InventoryProcessesPage(page).open().showClosed();
        assertThat(page.getByTestId("inventory-process-row-" + data.process.getId())).isVisible();
        return journal;
    }

    @Test
    @TestCaseId("TC-INV-REVERT-UI-001")
    public void confirmationCanBeDismissedWithoutMutation() {
        var before = data.read(data.process.getId()); var stock = data.stock(data.source.getId());
        var batches = data.batches(); var history = data.historyIds();
        var requests = new AtomicInteger();
        page.onRequest(r -> { if (r.url().endsWith("/revert") && r.method().equals("POST")) requests.incrementAndGet(); });
        var journal = open().openRevert(data.process.getId());
        assertThat(page.getByRole(AriaRole.ALERTDIALOG)).containsText("Залишки та партії повернуться");
        assertThat(page.getByRole(AriaRole.ALERTDIALOG)).containsText("лише в день завершення");
        journal.revertComment("Не підтверджувати");
        journal.attachScreenshot("TC-INV-REVERT-UI-001 — confirmation before dismiss");
        journal.dismissRevert();
        assertThat(page.getByRole(AriaRole.ALERTDIALOG)).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(data.read(data.process.getId())).isEqualTo(before);
        org.assertj.core.api.Assertions.assertThat(data.stock(data.source.getId())).isEqualTo(stock);
        org.assertj.core.api.Assertions.assertThat(data.batches()).isEqualTo(batches);
        org.assertj.core.api.Assertions.assertThat(data.historyIds()).isEqualTo(history);
        org.assertj.core.api.Assertions.assertThat(requests.get()).isZero(); data.assertControl();
    }

    @Test
    @TestCaseId("TC-INV-REVERT-UI-002")
    @Description("API arrange; реальний клік Скасувати → POST {comment}; GET і UI Запитані, audit, reload. API не замінює UI submit.")
    public void confirmMovesRecordToRequestedAndPersistsAudit() {
        var journal = open().openRevert(data.process.getId()).revertComment("Помилковий підрахунок");
        journal.attachScreenshot("TC-INV-REVERT-UI-002 — before submit");
        var response = journal.confirmRevert();
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(response.request().postData()).contains("Помилковий підрахунок");
        data.assertRestored(); data.assertRequested("Помилковий підрахунок");
        journal.showRequested();
        var audit = page.getByTestId("inventory-process-row-" + data.process.getId() + "-history");
        assertThat(audit).containsText("Скасовано"); assertThat(audit).containsText("Помилковий підрахунок");
        assertThat(audit).containsText(data.read(data.process.getId()).lastEvent(REVERTED).createdBy());
        journal.attachScreenshot("TC-INV-REVERT-UI-002 — requested with audit");
        page.reload(); new InventoryProcessesPage(page).waitForLoaded().showRequested();
        assertThat(audit).containsText("Помилковий підрахунок");
        data.assertRestored();
    }

    @Test
    @TestCaseId("TC-INV-REVERT-UI-003")
    public void previousRecordHasNoRevertAction() {
        data.inventory.requestInventory(data.source.getId(), UserRole.ADMIN, "newer request " + data.marker);
        var journal = open();
        assertThat(journal.revertAction(data.process.getId())).hasCount(0);
        journal.attachScreenshot("TC-INV-REVERT-UI-003 — previous record unavailable");
        org.assertj.core.api.Assertions.assertThat(data.read(data.process.getId()).getState()).isEqualTo("CLOSED");
        org.assertj.core.api.Assertions.assertThat(data.stock(data.source.getId())).containsEntry(data.surplus.getId(), 15.0);
        data.assertControl();
    }
}
