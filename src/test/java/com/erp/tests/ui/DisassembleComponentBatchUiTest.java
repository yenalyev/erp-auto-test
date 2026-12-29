package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.DisassembleComponentBatchFixture;
import com.erp.fixtures.ShiftFixture;
import com.erp.pages.DisassembleCreateFormPage;
import com.erp.pages.DisassembleExcelExportPage;
import com.erp.pages.UnitManagementPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("CPMA-1277 — партії складових через UI")
@BrowserTimezone(BrowserTimezone.KYIV)
public class DisassembleComponentBatchUiTest extends BaseUITest {
    private DisassembleComponentBatchFixture data;
    private ShiftFixture shifts;
    private Long shiftId;
    private String shiftName;

    @AfterMethod(alwaysRun = true)
    public void cleanupMethodRecords() {
        if (data != null) data.cleanupCreatedRecords();
    }

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        data = new DisassembleComponentBatchFixture(testContext, apiExecutor);
        data.prepare();
        shifts = new ShiftFixture(testContext, apiExecutor);
        var shift = shifts.create(UserRole.ADMIN, data.storageId, shifts.uniqueRequest(data.marker + "-shift-"));
        shiftId = shift.getId(); shiftName = shift.getName();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.storageId);
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        List<String> failures = new ArrayList<>();
        // Records must be removed before the shift snapshot and location are archived.
        if (data != null) attempt(data::cleanupCreatedRecords, failures);
        if (shifts != null && shiftId != null) attempt(() -> {
            var remaining = shifts.getAll(UserRole.ADMIN, data.storageId);
            if (remaining.size() == 1 && shiftId.equals(remaining.getFirst().getId())) {
                // ERP rejects deletion of the last shift. It remains bound to the owned location,
                // whose inactive state is verified by data.cleanup() below.
                Allure.addAttachment("Last owned shift retained on archived location", shiftId.toString());
            } else {
                assertThat(shifts.deleteRaw(UserRole.ADMIN, shiftId, data.storageId).statusCode()).isIn(200, 204);
                assertThat(shifts.getAll(UserRole.ADMIN, data.storageId)).noneMatch(s -> shiftId.equals(s.getId()));
            }
        }, failures);
        if (data != null) attempt(data::cleanup, failures);
        assertThat(failures).as("UI component batch cleanup").isEmpty();
    }

    private void attempt(Runnable action, List<String> failures) {
        try { action.run(); } catch (RuntimeException | AssertionError error) { failures.add(error.toString()); }
    }

    @Test @TestCaseId("TC-DIS-COMP-UI-001") @Severity(SeverityLevel.CRITICAL)
    @Description("Реальний UI: журнал → Розбір → продукт/техкарта/кількість 2.5 → автоматичні номери двох outputs → Зберегти всі. "
            + "Перехоплюється тільки фактичний browser POST /disassemble/{ownStorageId}; створення через API не підміняє UI. "
            + "Журнал, відкриття редактора через кнопку та reload показують обидві партії з 1.25/3.75. "
            + "API GET доводить різні UUID, точні залишки та незмінність контрольних даних. Усі локації власні й динамічні.")
    public void uiCreatesAndReopensSeparateComponentBatches() {
        page.setViewportSize(1600, 1100);
        var before = data.stock(); var control = data.stock(data.controlId);
        var form = new DisassembleCreateFormPage(page);
        Allure.step("Заповнити форму розбору двох складових, дочекатися автоматичних номерів", () -> {
            form.openFromJournal().selectProduct(data.input.getName()).selectTechMap(data.techMap.getId());
            form.waitForSelectedShift(shiftName);
            form.waitForComponentBatches(data.first.getName(), data.second.getName());
            // The tech-map response precedes React's output-row render. Arrange the loaded form
            // before changing its amount, so the mutation applies to both rendered output rows.
            form.fillAmount("2.5");
            form.expectPersistedComponent(data.first.getName(), data.first.getId(), form.componentBatchNumber(data.first.getName()), "1.25");
            form.expectPersistedComponent(data.second.getName(), data.second.getId(), form.componentBatchNumber(data.second.getName()), "3.75");
        });
        String first = form.componentBatchNumber(data.first.getName());
        String second = form.componentBatchNumber(data.second.getName());
        form.attachScreenshot("TC-DIS-COMP-UI-001 — окремі автоматичні номери складових перед збереженням");
        assertThat(first).isNotBlank().isNotEqualTo(second);
        Allure.addAttachment("UI component batch numbers", data.first.getId() + "=" + first + "\n" + data.second.getId() + "=" + second);

        var response = form.submitAndCapture(data.storageId);
        String body = response.text();
        List<Long> created = response.ok() ? data.trackBrowserCreated(body) : List.of();
        Allure.addAttachment("Browser create response", body);
        assertThat(response.status()).as("Actual UI save response: %s", body).isEqualTo(200);
        assertThat(created).hasSize(1);
        long id = created.getFirst();
        data.assertBatches(id, first, second, 1.25, 3.75);
        data.assertDelta(before, control, 2.5);

        Allure.step("Перечитати збережений запис через журнал і перезавантаження редактора", () -> {
            new DisassembleExcelExportPage(page).open().search(data.input.getName(), first);
            form.openStoredFromJournal(id, first, second);
            form.expectPersistedComponent(data.first.getName(), data.first.getId(), first, "1.25");
            form.expectPersistedComponent(data.second.getName(), data.second.getId(), second, "3.75");
            form.attachScreenshot("TC-DIS-COMP-UI-001 — збережені окремі партії в редакторі");
            page.reload();
            form.waitForComponentBatches(data.first.getName(), data.second.getName());
            form.expectPersistedComponent(data.first.getName(), data.first.getId(), first, "1.25");
            form.expectPersistedComponent(data.second.getName(), data.second.getId(), second, "3.75");
            form.attachScreenshot("TC-DIS-COMP-UI-001 — окремі партії після reload");
        });
        data.assertBatches(id, first, second, 1.25, 3.75);
        data.assertDelta(before, control, 2.5);
    }

    private record SavedUi(long id, String first, String second, java.util.UUID uuidA, java.util.UUID uuidB) { }

    private SavedUi createThroughUi(String caseId) {
        page.setViewportSize(1600, 1100);
        var form = new DisassembleCreateFormPage(page).openFromJournal()
                .selectProduct(data.input.getName()).selectTechMap(data.techMap.getId());
        form.waitForSelectedShift(shiftName);
        form.waitForComponentBatches(data.first.getName(), data.second.getName());
        form.fillAmount("2.5");
        String a = form.componentBatchNumber(data.first.getName()), b = form.componentBatchNumber(data.second.getName());
        form.expectPersistedComponent(data.first.getName(), data.first.getId(), a, "1.25");
        form.expectPersistedComponent(data.second.getName(), data.second.getId(), b, "3.75");
        form.attachScreenshot(caseId + " — створення окремих партій перед lifecycle");
        var response = form.submitAndCapture(data.storageId);
        var ids = response.ok() ? data.trackBrowserCreated(response.text()) : List.<Long>of();
        Allure.addAttachment("Browser create response", response.text());
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        assertThat(ids).hasSize(1);
        long id = ids.getFirst();
        data.assertBatches(id, a, b, 1.25, 3.75);
        return new SavedUi(id, a, b, data.matching(data.first.getId(), a).getBatchUuid(),
                data.matching(data.second.getId(), b).getBatchUuid());
    }

    private DisassembleCreateFormPage openEditor(SavedUi saved) {
        new DisassembleExcelExportPage(page).open().search(data.input.getName(), saved.first());
        var form = new DisassembleCreateFormPage(page);
        form.openStoredFromJournal(saved.id(), saved.first(), saved.second());
        form.waitForComponentBatches(data.first.getName(), data.second.getName());
        return form;
    }

    private void editThroughUi(SavedUi saved, String amount, String totalA, String totalB, String caseId) {
        var form = openEditor(saved);
        form.expectComponentBatchLocked(data.first.getName(), saved.first());
        form.expectComponentBatchLocked(data.second.getName(), saved.second());
        form.fillAmount(amount);
        form.expectPersistedComponent(data.first.getName(), data.first.getId(), saved.first(), totalA);
        form.expectPersistedComponent(data.second.getName(), data.second.getId(), saved.second(), totalB);
        form.attachScreenshot(caseId + " — редагування обсягу " + amount + " зі збереженими номерами");
        var response = form.saveUpdateAndCapture(saved.id(), data.storageId);
        Allure.addAttachment("Browser update response", response.text());
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        form = openEditor(saved);
        page.reload();
        form.waitForComponentBatches(data.first.getName(), data.second.getName());
        form.expectPersistedComponent(data.first.getName(), data.first.getId(), saved.first(), totalA);
        form.expectPersistedComponent(data.second.getName(), data.second.getId(), saved.second(), totalB);
        form.attachScreenshot(caseId + " — збережені партії після зміни " + amount + " і reload");
        data.assertBatches(saved.id(), saved.first(), saved.second(), Double.parseDouble(totalA), Double.parseDouble(totalB));
        assertThat(data.matching(data.first.getId(), saved.first()).getBatchUuid()).isEqualTo(saved.uuidA());
        assertThat(data.matching(data.second.getId(), saved.second()).getBatchUuid()).isEqualTo(saved.uuidB());
        assertThat(data.get(saved.id()).jsonPath().getDouble("amount")).isEqualTo(Double.valueOf(amount));
    }

    private void assertStockOnUi(double amount, String label) {
        var stock = new UnitManagementPage(page).open();
        stock.search(data.marker);
        stock.assertExactResourceAmountVisible(data.input.getName(), 100.0 - amount);
        stock.assertExactResourceAmountVisible(data.untouched.getName(), 7.0);
        if (amount > 0) {
            stock.assertExactResourceAmountVisible(data.first.getName(), amount * 0.5);
            stock.assertExactResourceAmountVisible(data.second.getName(), amount * 1.5);
        } else {
            if (stock.isExactResourceVisibleInTable(data.first.getName())) stock.assertExactResourceAmountVisible(data.first.getName(), 0);
            if (stock.isExactResourceVisibleInTable(data.second.getName())) stock.assertExactResourceAmountVisible(data.second.getName(), 0);
        }
        stock.attachScreenshot(label + " — залишки після UI-операції");
    }

    @Test @TestCaseId("TC-DIS-COMP-UI-002") @Severity(SeverityLevel.CRITICAL)
    @Description("UI create 2.5 → editor PUT 3.5 → reload → PUT 1 → reload. Партії складових мають ті самі номери й UUID. "
            + "Залишки на UI та API: input 97.5→96.5→99, outputs 1.25/3.75→1.75/5.25→0.5/1.5; контроль незмінний.")
    public void uiEditKeepsComponentBatchesAndRecalculatesStock() {
        var before = data.stock(); var control = data.stock(data.controlId);
        var saved = createThroughUi("TC-DIS-COMP-UI-002");
        data.assertDelta(before, control, 2.5);
        editThroughUi(saved, "3.5", "1.75", "5.25", "TC-DIS-COMP-UI-002");
        data.assertDelta(before, control, 3.5);
        assertStockOnUi(3.5, "TC-DIS-COMP-UI-002 — збільшення до 3.5");
        editThroughUi(saved, "1", "0.5", "1.5", "TC-DIS-COMP-UI-002");
        data.assertDelta(before, control, 1);
        assertStockOnUi(1, "TC-DIS-COMP-UI-002 — зменшення до 1");
    }

    @Test @TestCaseId("TC-DIS-COMP-UI-003") @Severity(SeverityLevel.CRITICAL)
    @Description("UI create 2.5 → edit 3.5 → скасування видалення без змін → confirm DELETE. "
            + "GET 404 і журнал/reload не містять запису. API/UI stock: input 100, outputs 0/0; у двох партіях немає залишку. "
            + "Відкат поточного відредагованого обсягу, незмінний контроль, усі дії mutate — через UI.")
    public void uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing() {
        var before = data.stock(); var control = data.stock(data.controlId);
        var saved = createThroughUi("TC-DIS-COMP-UI-003");
        editThroughUi(saved, "3.5", "1.75", "5.25", "TC-DIS-COMP-UI-003");
        data.assertDelta(before, control, 3.5);
        new DisassembleExcelExportPage(page).open().search(data.input.getName(), saved.first());
        var form = new DisassembleCreateFormPage(page);
        var state = data.snapshot();
        form.cancelDeleteFromJournal(saved.id());
        assertThat(data.snapshot()).as("Cancel delete preserves records, both batches and stocks").isEqualTo(state);
        form.attachScreenshot("TC-DIS-COMP-UI-003 — скасоване видалення зберігає розбір");
        var response = form.confirmDeleteAndCapture(saved.id(), data.storageId);
        Allure.addAttachment("Browser delete response", "HTTP " + response.status() + "\n" + response.text());
        assertThat(response.status()).as(response.text()).isIn(200, 204);
        form.expectJournalRecordAbsent(saved.id());
        page.reload();
        new DisassembleExcelExportPage(page).open();
        form.expectJournalRecordAbsent(saved.id());
        form.attachScreenshot("TC-DIS-COMP-UI-003 — розбір відсутній після видалення й reload");
        data.assertBrowserDeleted(saved.id());
        data.assertBatchHasNoStock(data.first.getId(), saved.first());
        data.assertBatchHasNoStock(data.second.getId(), saved.second());
        data.assertDelta(before, control, 0);
        assertStockOnUi(0, "TC-DIS-COMP-UI-003 — видалення відредагованого розбору");
    }
}
