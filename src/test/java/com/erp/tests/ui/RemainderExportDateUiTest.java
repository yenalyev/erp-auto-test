package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.pages.ExportAnalyticsPage;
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
    @Description("Чиста сесія без збереженого пресета: початкова дата Залишків — 01.09.2026. "
            + "Дата має бути фактично вибрана; placeholder не задовольняє вимогу, підтверджену 20.10.2026.")
    public void initialRemainderDateIsSeptemberFirst2026() {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        assertThat(export.remainderDateControl()).hasText("01.09.2026");
        page.reload();
        export.waitForLoaded().selectRemaindersExport();
        assertThat(export.remainderDateControl()).hasText("01.09.2026");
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
    @Description("Експорт одразу після вибору Залишків передає дату за замовчуванням atDate=2026-09-01.")
    public void initialExportSendsSeptemberFirst2026() throws Exception {
        var export = new ExportAnalyticsPage(page).open().selectRemaindersExport();
        RemainderExportAssertions.rows(export.downloadRemaindersWorkbook(java.time.LocalDate.of(2026, 9, 1)));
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
