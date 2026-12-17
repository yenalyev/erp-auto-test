package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentCommentFixture;
import com.erp.pages.EquipmentDetailDialog;
import com.erp.pages.EquipmentListPage;
import com.erp.pages.OperationHistoryTabsPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.ZoneId;

import static com.erp.pages.EquipmentDetailDialog.OP_ADDED;
import static com.erp.pages.EquipmentDetailDialog.OP_ASSIGNED;
import static com.erp.pages.EquipmentDetailDialog.OP_RETURNED;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Equipment")
@Feature("CPMA-1235 Equipment assignment history")
public class EquipmentAssignmentHistoryUiTest extends BaseUITest {
    private EquipmentCommentFixture fixture;

    @BeforeMethod(alwaysRun = true)
    public void prepareAssignmentHistory() {
        fixture = new EquipmentCommentFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.source);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupAssignmentHistory() {
        if (fixture != null) {
            fixture.cleanup();
        }
    }

    @Test(groups = "equipment-assignment-history")
    @TestCaseId("TC-EQ-AH-UI-001")
    @Description("Assign and return through the real equipment dialog, reopen it, then verify ADDED, ASSIGNED and RETURNED together in one table with the employee and without a separate assignment-history section.")
    public void unitDialogShowsOneHistoryTable() {
        var unit = fixture.create("unified-card");
        String returnNote = fixture.marker + " примітка повернення";
        var dialog = new EquipmentListPage(page).openForStorage(fixture.source).openUnitDialog(unit.getName());
        Allure.step("Закріпити й повернути обладнання через картку", () ->
                dialog.assignTo(fixture.employeeName).returnFromAssignee(returnNote));
        page.reload();
        dialog.waitForOpen();
        Allure.step("Перевірити всі три події в одній таблиці історії", () -> {
            dialog.attachScreenshot("TC-EQ-AH-UI-001 — картка обладнання після перезавантаження");
            Locator table = dialog.historyTable();
            assertThat(table).hasCount(1);
            assertThat(dialog.legacyAssignmentHistoryLabel()).hasCount(0);
            assertThat(operationRows(table, OP_ADDED)).hasCount(1);
            assertAssignmentRows(table, returnNote);
        });
    }

    @Test(groups = "equipment-assignment-history")
    @TestCaseId("TC-EQ-AH-UI-002")
    @Description("Open Історія операцій and select Обладнання. The unit's inventory number identifies one ASSIGNED and one RETURNED row with the employee and the stored notes, together with ADDED.")
    public void operationsEquipmentTabShowsAssignmentAndReturn() {
        var unit = fixture.create("unified-operations");
        String assignmentNote = fixture.marker + " примітка закріплення";
        String returnNote = fixture.marker + " примітка повернення";
        org.assertj.core.api.Assertions.assertThat(fixture.assign(unit.getId(), assignmentNote).statusCode()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(fixture.returnItem(unit.getId(), returnNote).statusCode()).isEqualTo(200);
        LocalDate today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        var history = new OperationHistoryTabsPage(page).open(today.minusDays(1), today.plusDays(1))
                .select(OperationHistoryTabsPage.EQUIPMENT);
        Allure.step("Звірити записи за інвентарним номером у вкладці «Обладнання»", () -> {
            history.waitForEquipmentHistory();
            history.attachScreenshot("TC-EQ-AH-UI-002 — вкладка Обладнання");
            var table = history.equipmentTable();
            assertAssignmentRows(table, returnNote);
            var assigned = operationRows(table, OP_ASSIGNED);
            assertThat(assigned).containsText(unit.getInventoryNumber());
            assertThat(assigned).containsText(assignmentNote);
            assertThat(operationRows(table, OP_RETURNED)).containsText(unit.getInventoryNumber());
            assertThat(operationRows(table, OP_ADDED)).containsText(unit.getInventoryNumber());
        });
    }

    private void assertAssignmentRows(Locator table, String returnNote) {
        Locator assigned = operationRows(table, OP_ASSIGNED);
        Locator returned = operationRows(table, OP_RETURNED);
        assertThat(assigned).hasCount(1);
        assertThat(assigned).containsText(fixture.employeeName);
        assertThat(returned).hasCount(1);
        assertThat(returned).containsText(fixture.employeeName);
        assertThat(returned).containsText(returnNote);
    }

    private Locator operationRows(Locator table, String operation) {
        return table.locator("tbody tr").filter(new Locator.FilterOptions().setHas(
                page.getByText(operation, new Page.GetByTextOptions().setExact(true))));
    }
}
