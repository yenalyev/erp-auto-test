package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.pages.UnitManagementPage;
import com.erp.tests.functional.analytics.StockBackfill;
import io.qameta.allure.Allure;
import com.erp.utils.assertions.RemainderExportAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Експорт даних")
@Feature("Залишки — вибір дати")
@Severity(SeverityLevel.CRITICAL)
public class RemainderExportDateUiTest extends BaseUITest {
    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        // A saved preset must not turn this first-visit default check into a preference check.
        browserContext.addInitScript(
                "localStorage.removeItem('date-range-picker:default-preset:export-analytics');");
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-001")
    @Description("ADMIN → Експорт даних → Залишки: календар видимий і доступний для вибору дати.")
    public void remainderDateSelectionIsEnabled() {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        assertThat(export.remainderDateControl()).isVisible();
        assertThat(export.remainderDateControl()).isEnabled();
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-002")
    @Description("Без вибраної дати відкриваються поточні залишки, зокрема після перезавантаження.")
    public void currentRemaindersAreDefaultAfterReload() {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        assertThat(export.remainderDateControl()).hasText("Поточні залишки");
        page.reload();
        export.waitForLoaded().selectRemaindersExport();
        assertThat(export.remainderDateControl()).hasText("Поточні залишки");
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-003")
    @Description("Клік календаря Залишків відкриває реальний календар із доступними днями. "
            + "Escape закриває календар без зміни вибраної дати.")
    public void calendarOpensAndCancelPreservesDate() {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        assertThat(export.remainderDateControl()).isEnabled();
        String original = export.displayedRemainderDate();
        export.openRemainderCalendar();
        org.assertj.core.api.Assertions.assertThat(
                page.locator("[data-slot='calendar']:visible button[data-day]:enabled").count())
                .as("Календар містить доступні дні").isPositive();
        page.keyboard().press("Escape");
        assertThat(page.locator("[data-slot='calendar']:visible")).hasCount(0);
        assertThat(export.remainderDateControl()).hasText(original);
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-004")
    @Description("Обрати 01.09.2026, завантажити Excel, потім 15.09.2026 і повторити. "
            + "Кожен реальний GET має тільки відповідний atDate; обидва файли читаються як XLSX з колонками залишків.")
    public void selectedDateIsSentAndChangesOnNextExport() throws Exception {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        for (var date : java.util.List.of(java.time.LocalDate.of(2026, 9, 1), java.time.LocalDate.of(2026, 9, 15))) {
            export.selectRemainderDate(date);
            assertThat(export.remainderDateControl()).hasText(
                    date.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
            RemainderExportAssertions.rows(export.downloadRemaindersWorkbook(date));
        }
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-005")
    @Description("Експорт поточних залишків без вибраної дати не передає atDate.")
    public void initialExportOmitsDate() throws Exception {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        RemainderExportAssertions.rows(export.downloadRemaindersWorkbook());
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-007")
    @Description("Залишки → натиснути кількість Саморіз 2х7мм → Історія залишку. "
            + "На 01.11.2026 після ремонту очікується 11886 замість −35148.")
    public void correctedHistoryIsVisible() throws Exception {
        var item = StockBackfill.reference(getDbHelper());
        injectWorkspaceView(UserRole.ADMIN, item.storageId());
        Allure.step("Знайти контрольний ресурс і відкрити історію", () -> {
            new UnitManagementPage(page).open().searchAndWaitForResource(item.key().resource(), item.key().resource());
            page.getByTestId("inventory-stock-" + item.storageId() + "-" + item.resourceId() + "-history").click();
        });
        var rows = page.getByTestId("inventory-stock-history").locator("tbody tr");
        assertThat(rows.first()).isVisible();
        var format = java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy");
        int matches = 0;
        for (var row : rows.all()) {
            var cells = row.locator("td").allTextContents();
            var from = java.time.LocalDate.parse(cells.get(0).trim(), format);
            var to = cells.get(1).isBlank() ? java.time.LocalDate.MAX
                    : java.time.LocalDate.parse(cells.get(1).trim(), format);
            if (!StockBackfill.DAY.isBefore(from) && !StockBackfill.DAY.isAfter(to)) {
                matches++;
                row.scrollIntoViewIfNeeded();
                attachScreenshot("TC-REM-DATE-UI-007 — історія 01.11.2026");
                org.assertj.core.api.Assertions.assertThat(cells.get(2).trim().split("\\s+")[0]).isEqualTo("11886");
            }
        }
        org.assertj.core.api.Assertions.assertThat(matches).as("Один період на дату").isOne();
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-008")
    @Description("Вибрати 01.11.2026 у календарі, завантажити XLSX та звірити всі склади з EXTERNAL.")
    public void historicalWorkbookExcludesExternalLocations() throws Exception {
        var external = StockBackfill.externalNames(getDbHelper());
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        export.selectRemainderDate(StockBackfill.DAY);
        attachScreenshot("TC-REM-DATE-UI-008 — вибрано 01.11.2026");
        var book = StockBackfill.workbook(export.downloadRemaindersWorkbook(StockBackfill.DAY));
        long count = book.entrySet().stream().filter(e -> external.contains(e.getKey().storage()))
                .mapToLong(e -> e.getValue().size()).sum();
        Allure.addAttachment("EXTERNAL", "names=" + external.size() + " rows="
                + book.values().stream().mapToInt(java.util.List::size).sum() + " externalRows=" + count);
        org.assertj.core.api.Assertions.assertThat(count).as("Рядки контрагентів").isZero();
        var amounts = book.get(StockBackfill.reference(getDbHelper()).key());
        org.assertj.core.api.Assertions.assertThat(amounts).hasSize(1);
        org.assertj.core.api.Assertions.assertThat(amounts.getFirst()).isEqualByComparingTo(StockBackfill.REFERENCE_AMOUNT);
    }

    @Test
    @TestCaseId("TC-REM-DATE-UI-006")
    @Description("Кнопка Сьогодні обирає календарну дату браузера і передає її у GET як atDate без зсуву дня.")
    public void todayShortcutExportsBrowserCalendarDate() throws Exception {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport().openRemainderCalendar();
        var today = java.time.LocalDate.parse((String) page.evaluate("""
                () => { const d = new Date(); return d.getFullYear() + '-'
                  + String(d.getMonth() + 1).padStart(2, '0') + '-'
                  + String(d.getDate()).padStart(2, '0'); }
                """));
        page.getByTestId("export-analytics-at-date-today").click();
        assertThat(export.remainderDateControl()).hasText(today.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
        RemainderExportAssertions.rows(export.downloadRemaindersWorkbook(today));
    }
}
