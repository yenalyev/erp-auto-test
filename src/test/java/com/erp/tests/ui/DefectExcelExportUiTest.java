package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.DefectExcelExportFixture;
import com.erp.models.response.DefectResponse;
import com.erp.pages.DefectExcelExportPage;
import com.erp.pages.DefectsPage;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.pages.components.AppliedDateRangePickerComponent;
import com.erp.utils.assertions.DefectExportAssertions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Defects")
@Feature("Брак — експорт в Excel")
@Severity(SeverityLevel.CRITICAL)
public class DefectExcelExportUiTest extends BaseUITest {
    private static final String GAP = "Очікується успішний XLSX із точним складом рядків. "
            + "Реальні фільтри клієнта: resourceSearch, startDate/endDate, types[], isWriteOff, storageIds. "
            + "Основні стовпці відповідають поточному журналу. ";
    private DefectExcelExportFixture fixture;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareExportData() {
        fixture = new DefectExcelExportFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.storageId);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExportData() { if (fixture != null) fixture.cleanup(); }

    private DefectExcelExportPage journal() { return new DefectExcelExportPage(page).openClean(); }

    private void verify(DefectExcelExportPage journal, String label, List<DefectResponse> expected) throws Exception {
        journal.expectRows(expected);
        journal.attachScreenshot(label);
        DefectExportAssertions.assertMatches(journal.download(), expected);
    }

    @Test @TestCaseId("TC-DEF-XLSX-001")
    @Description(GAP + "Кнопка експорту на сторінці браку завантажує XLSX з усіма власними записами; інша локація виключена.")
    public void exportsJournalWithoutChangingDefectsOrStock() throws Exception {
        String before = fixture.snapshot();
        verify(journal(), "TC-DEF-XLSX-001 — експорт журналу", fixture.primary());
        assertThat(fixture.snapshot()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-DEF-XLSX-002")
    @Description(GAP + "Пошук ресурсу через UI переноситься до Excel; інший ресурс та інша локація виключені.")
    public void exportsResourceFilter() throws Exception {
        var journal = journal().resource(fixture.alpha.getName());
        verify(journal, "TC-DEF-XLSX-002 — ресурс Альфа",
                List.of(fixture.before, fixture.first, fixture.partial, fixture.after));
    }

    @Test @TestCaseId("TC-DEF-XLSX-003")
    @Description(GAP + "Один тип та кілька типів працюють як OR у types[]; записи іншого типу виключені.")
    public void exportsSingleAndMultipleTypes() throws Exception {
        var journal = journal().toggleType("Склад");
        verify(journal, "TC-DEF-XLSX-003 — тип Склад",
                List.of(fixture.before, fixture.first, fixture.partial, fixture.written));
        journal.toggleType("Переміщення");
        verify(journal, "TC-DEF-XLSX-003 — два типи", fixture.primary());
        journal.toggleType("Склад");
        verify(journal, "TC-DEF-XLSX-003 — лише переміщення", List.of(fixture.after));
    }

    @Test @TestCaseId("TC-DEF-XLSX-004")
    @Description(GAP + "Списано = залишок 0; Не списано включає частково списаний брак; Excel має залишок 3.25 та списання 1.25.")
    public void exportsWriteOffFiltersAndDecimalQuantities() throws Exception {
        var journal = journal();
        journal.selectWriteOffFilter(DefectsPage.WRITE_OFF_FILTER_WRITTEN);
        verify(journal, "TC-DEF-XLSX-004 — повне списання", List.of(fixture.written));
        journal.selectWriteOffFilter(DefectsPage.WRITE_OFF_FILTER_NOT_WRITTEN);
        verify(journal, "TC-DEF-XLSX-004 — не списано повністю",
                List.of(fixture.before, fixture.first, fixture.partial, fixture.after));
    }

    @Test @TestCaseId("TC-DEF-XLSX-005")
    @Description(GAP + "Період включає обидві межі; записи за день до/після виключені; окремий експорт за один день.")
    public void exportsInclusivePeriodAndSingleDay() throws Exception {
        var journal = journal().dates(fixture.start, fixture.end);
        verify(journal, "TC-DEF-XLSX-005 — включні межі", List.of(fixture.first, fixture.partial, fixture.written));
        journal.dates(fixture.start.plusDays(1), fixture.start.plusDays(1));
        verify(journal, "TC-DEF-XLSX-005 — один день", List.of(fixture.partial));
    }

    @Test @TestCaseId("TC-DEF-XLSX-006")
    @Description(GAP + "Ресурс AND період AND тип AND списання: Excel містить лише перетин усіх активних умов.")
    public void exportsIntersectionOfAllFilters() throws Exception {
        var journal = journal().resource(fixture.alpha.getName()).dates(fixture.start, fixture.end).toggleType("Склад");
        journal.selectWriteOffFilter(DefectsPage.WRITE_OFF_FILTER_NOT_WRITTEN);
        verify(journal, "TC-DEF-XLSX-006 — AND фільтрів", List.of(fixture.first, fixture.partial));
    }

    @Test @TestCaseId("TC-DEF-XLSX-007")
    @Description(GAP + "Повторні експорти після зміни ресурсу та загального скидання використовують актуальні фільтри.")
    public void exportsChangedAndClearedFilters() throws Exception {
        var journal = journal().resource(fixture.beta.getName());
        verify(journal, "TC-DEF-XLSX-007 — Бета", List.of(fixture.written));
        journal.resource(fixture.alpha.getName());
        verify(journal, "TC-DEF-XLSX-007 — змінено на Альфа",
                List.of(fixture.before, fixture.first, fixture.partial, fixture.after));
        journal.dates(fixture.start, fixture.end).toggleType("Склад");
        journal.selectWriteOffFilter(DefectsPage.WRITE_OFF_FILTER_NOT_WRITTEN);
        journal.clearFilters();
        verify(journal, "TC-DEF-XLSX-007 — скинуто всі умови", fixture.primary());
    }

    @Test @TestCaseId("TC-DEF-XLSX-008")
    @Description(GAP + "Пошук без збігів: успішний валідний XLSX із заголовками й без рядків чужих або попередніх вибірок.")
    public void exportsEmptyResult() throws Exception {
        verify(journal().resource(fixture.marker + "-missing"), "TC-DEF-XLSX-008 — немає збігів", List.of());
    }

    @Test @TestCaseId("TC-DEF-XLSX-009")
    @Description(GAP + "Експорт даних → Брак: вибраний період застосовано до всіх локацій, включно з обома межами; зміна на один день.")
    public void exportsDefectsFromDataExportForSelectedPeriod() throws Exception {
        var export = openGlobalExport();
        var picker = new AppliedDateRangePickerComponent(page, 30000);
        picker.setRange(fixture.start, fixture.end).waitUntilRange(fixture.start, fixture.end);
        export.attachScreenshot("TC-DEF-XLSX-009 — Брак, вибраний період");
        DefectExportAssertions.assertGlobalPeriod(DefectExcelExportPage.downloadWorkbook(page),
                List.of(fixture.first, fixture.partial, fixture.written, fixture.elsewhere),
                fixture.resourceNames(), fixture.start, fixture.end);
        var day = fixture.start.plusDays(1);
        picker.setRange(day, day).waitUntilRange(day, day);
        export.attachScreenshot("TC-DEF-XLSX-009 — зміна періоду на один день");
        DefectExportAssertions.assertGlobalPeriod(DefectExcelExportPage.downloadWorkbook(page),
                List.of(fixture.partial, fixture.elsewhere), fixture.resourceNames(), day, day);
    }

    @Test @TestCaseId("TC-DEF-XLSX-010")
    @Description(GAP + "Експорт даних → Брак: період обов'язковий за поточним UX інших експортів; очищення блокує кнопку, повний період активує.")
    public void requiresPeriodForGlobalDefectExport() {
        var export = openGlobalExport();
        var picker = new AppliedDateRangePickerComponent(page, 30000);
        picker.clear().waitUntilCleared();
        export.attachScreenshot("TC-DEF-XLSX-010 — період очищено");
        var button = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Експорт в Excel").setExact(true));
        assertThat(button).isDisabled();
        picker.setRange(fixture.start, fixture.end).waitUntilRange(fixture.start, fixture.end);
        assertThat(button).isEnabled();
    }

    private ExportAnalyticsPage openGlobalExport() {
        var export = new ExportAnalyticsPage(page).open();
        page.getByTestId("export-analytics-type-select").click();
        export.attachScreenshot("Брак — доступні таблиці експорту");
        var option = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Брак").setExact(true));
        assertThat(option).isVisible();
        option.click();
        return export;
    }

    @Test(priority = 100) @TestCaseId("TC-DEF-XLSX-011")
    @Description(GAP + "26 записів на двох сторінках: з другої сторінки Excel експортує всі 26; інша локація не потрапляє у файл.")
    public void exportsAllPagesFromSecondPage() throws Exception {
        var expected = new ArrayList<>(fixture.primary());
        for (int i = 0; i < 21; i++) expected.add(fixture.create(fixture.storageId, fixture.alpha,
                fixture.today, "пагінація " + i, 1, null));
        var journal = journal().secondPageWithSize25();
        journal.attachScreenshot("TC-DEF-XLSX-011 — друга сторінка з 26 записів");
        String before = fixture.snapshot();
        DefectExportAssertions.assertMatches(journal.download(), expected);
        assertThat(fixture.snapshot()).isEqualTo(before);
    }
}
