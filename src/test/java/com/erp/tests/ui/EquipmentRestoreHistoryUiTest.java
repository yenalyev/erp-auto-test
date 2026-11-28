package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.*;
import com.erp.fixtures.EquipmentRestoreHistoryFixture;
import com.erp.pages.*;
import com.microsoft.playwright.Locator;
import io.qameta.allure.*;
import org.testng.annotations.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.erp.utils.assertions.EquipmentRestoreHistoryAssertions.assertOneRestore;

@Epic("Equipment") @Feature("REQ-EQU-RESTORE-HISTORY")
public class EquipmentRestoreHistoryUiTest extends BaseUITest {
    private EquipmentRestoreHistoryFixture fixture;
    @BeforeMethod(alwaysRun = true) public void prepareRestore() {
        fixture = new EquipmentRestoreHistoryFixture(testContext, apiExecutor); fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.source);
    }
    @AfterMethod(alwaysRun = true) public void cleanupRestore() { if (fixture != null) fixture.cleanup(); }

    @Test @TestCaseId("TC-EQRH-UI-001")
    @Description("Actual UI Зняти зі списання: cancel preserves RETIRED snapshot; confirm {status:AVAILABLE,comment}; exact new restoration message is visible in unit and global histories before/after reload; sibling unchanged.")
    public void restoreVisibleAfterReopen() {
        var item = fixture.create("ui-restore"); var control = fixture.create("control");
        var controlHistory = fixture.history(control.getId());
        assertThat(fixture.status(item.getId(), EquipmentStatus.RETIRED, fixture.marker + " write-off").statusCode()).isEqualTo(200);
        var retired = fixture.item(item.getId()); var before = fixture.history(item.getId()); var global = fixture.operations(fixture.source);
        new EquipmentListPage(page).openForStorage(fixture.source).includeStatus("Списане").openUnitDialog(item.getName());
        var restore = new EquipmentRestoreHistoryPage(page);
        restore.beginRestore(); restore.attachScreenshot("TC-EQRH-UI-001 — форма повернення зі списання");
        restore.cancelRestore();
        assertThat(fixture.item(item.getId())).usingRecursiveComparison().isEqualTo(retired);
        assertThat(fixture.history(item.getId())).containsExactlyInAnyOrderElementsOf(before);
        assertThat(fixture.operations(fixture.source)).containsExactlyInAnyOrderElementsOf(global);
        restore.beginRestore(); String comment = fixture.marker + " Повернення зі списання ✓";
        assertThat(restore.confirmRestore(item.getId(), comment).status()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        // Capture the rendered state before an API assertion can fail.
        restore.attachScreenshot("TC-EQRH-UI-001 — історія деталей після повернення");
        var row = assertOneRestore(before, fixture.history(item.getId()), item.getId(), fixture.source, comment);
        assertRestorationRow(restore.row(restore.unitTable(), row.getMessage()), row.getMessage(), comment);
        restore.attachScreenshot("TC-EQRH-UI-001 — запис повернення в історії деталей");
        page.reload();
        new EquipmentDetailDialog(page).waitForOpen();
        assertRestorationRow(restore.row(restore.unitTable(), row.getMessage()), row.getMessage(), comment);
        restore.attachScreenshot("TC-EQRH-UI-001 — історія деталей після reload");
        new OperationHistoryPage(page).open();
        var tabs = new OperationHistoryTabsPage(page).select(OperationHistoryTabsPage.EQUIPMENT);
        assertRestorationRow(restore.row(tabs.equipmentTable(), row.getMessage()), row.getMessage(), comment);
        restore.attachScreenshot("TC-EQRH-UI-001 — Історія операцій після повернення");
        assertThat(restore.row(tabs.equipmentTable(), row.getMessage())).containsText(item.getName());
        page.reload(); tabs.select(OperationHistoryTabsPage.EQUIPMENT);
        assertRestorationRow(restore.row(tabs.equipmentTable(), row.getMessage()), row.getMessage(), comment);
        restore.attachScreenshot("TC-EQRH-UI-001 — Історія операцій після reload");
        assertThat(restore.row(tabs.equipmentTable(), row.getMessage())).containsText(item.getName());
        assertThat(assertOneRestore(global, fixture.operations(fixture.source), item.getId(), fixture.source, comment)).isEqualTo(row);
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        assertThat(fixture.history(control.getId())).containsExactlyInAnyOrderElementsOf(controlHistory);
    }

    private void assertRestorationRow(Locator row, String message, String comment) {
        assertThat(row).hasCount(1);
        assertThat(row.getByTestId("equipment-history-message")).hasText(message);
        assertThat(row).containsText(comment);
        row.scrollIntoViewIfNeeded();
    }
}
