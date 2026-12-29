package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.ProductionShiftExportFixture;
import com.erp.pages.DisassembleExcelExportPage;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.pages.components.AppliedDateRangePickerComponent;
import com.erp.utils.assertions.ProductionShiftExportAssertions;
import com.erp.utils.assertions.ProductionShiftExportAssertions.SheetKind;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.io.IOException;
import java.nio.file.Files;

import static com.erp.enums.UserRole.ADMIN;
import static com.erp.utils.assertions.ProductionShiftExportAssertions.SheetKind.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Production")
@Feature("Зміна та працівники в Excel виробництва й розбирання")
@BrowserTimezone(BrowserTimezone.KYIV)
public class ProductionShiftExportUiTest extends BaseUITest {
    private ProductionShiftExportFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepare() {
        data = new ProductionShiftExportFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(ADMIN), sessionCookieDomain());
        injectWorkspaceView(ADMIN, data.location().getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        if (data != null) data.cleanup();
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-UI-001")
    public void productionDownloadMatchesVisibleShift() throws Exception {
        var journal = new DisassembleExcelExportPage(page).openProduction();
        selectDay();
        String batch = data.produced.getOutputs().getFirst().batchNumber();
        journal.search(data.productionSearch(), batch, "productions");
        expectJournalShift(batch);
        expectJournalBlank(data.producedWithoutShift.getOutputs().getFirst().batchNumber());
        journal.attachScreenshot("Журнал виробництва та працівники збереженої зміни");
        var bytes = download(journal.exportButton(), "Виробництво.xlsx");
        ProductionShiftExportAssertions.verify(bytes, data, PRODUCTION);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-UI-002")
    public void disassemblyDownloadMatchesVisibleShift() throws Exception {
        var journal = new DisassembleExcelExportPage(page).open();
        selectDay();
        journal.search(data.disassemblySearch(), data.disassembled.getOutputs().getFirst().getBatchNumber());
        expectJournalShift(data.disassembled.getOutputs().getFirst().getBatchNumber());
        expectJournalBlank(data.disassembledWithoutShift.getOutputs().getFirst().getBatchNumber());
        journal.attachScreenshot("Журнал розбирання та працівники збереженої зміни");
        var bytes = download(journal.exportButton(), "Розбирання.xlsx");
        ProductionShiftExportAssertions.verify(bytes, data, DISASSEMBLY);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-UI-003")
    public void producedAnalyticsDownloadsSelectedPeriod() throws Exception {
        analyticsDownload("Виробництво", PRODUCED);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-UI-004")
    public void disassembledAnalyticsDownloadsSelectedPeriod() throws Exception {
        analyticsDownload("Розбір", DISASSEMBLED);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-UI-005")
    public void fullAnalyticsDownloadContainsBothWorksheets() throws Exception {
        analyticsDownload("Експортувати все в один документ", PRODUCED, DISASSEMBLED);
    }

    @Step("Перевірити назву зміни й підказку з кількістю працівників у рядку партії {batch}")
    private void expectJournalShift(String batch) {
        Locator row = row(batch);
        var shift = row.getByText(data.original.getName(), new Locator.GetByTextOptions().setExact(true));
        assertThat(shift).isVisible();
        shift.hover();
        assertThat(page.getByRole(AriaRole.TOOLTIP)).containsText("Працівників: " + data.original.getWorkerQty());
    }

    @Step("Перевірити рядок партії {batch} без зміни")
    private void expectJournalBlank(String batch) {
        assertThat(row(batch).getByText("Зміна не вказана", new Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    private Locator row(String batch) {
        return page.locator("tbody tr").filter(new Locator.FilterOptions().setHasText(batch));
    }

    @Step("Вибрати період одного дня у фільтрі")
    private void selectDay() {
        new AppliedDateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .setRange(data.date, data.date);
    }

    @Step("Відкрити Експорт даних і вибрати {option}")
    private void analyticsDownload(String option, SheetKind... sheets) throws Exception {
        var analytics = new ExportAnalyticsPage(page).open();
        page.getByTestId("export-analytics-type-select").click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option).setExact(true)).click();
        selectDay();
        analytics.attachScreenshot("Експорт даних — " + option);
        var bytes = download(page.getByTestId("export-analytics-submit"), null);
        ProductionShiftExportAssertions.verify(bytes, data, sheets);
    }

    @Step("Завантажити реальний Excel із кнопки експорту")
    private byte[] download(Locator button, String expectedFilename) throws IOException {
        assertThat(button).isEnabled();
        var download = page.waitForDownload(new Page.WaitForDownloadOptions().setTimeout(120_000), button::click);
        String name = download.suggestedFilename();
        org.assertj.core.api.Assertions.assertThat(download.failure()).isNull();
        UiDownloadAssertions.assertXlsxSuggestedName(name);
        if (expectedFilename != null && !"download".equals(name)) {
            org.assertj.core.api.Assertions.assertThat(name).isEqualTo(expectedFilename);
        }
        Allure.addAttachment("Завантажений файл", name);
        return Files.readAllBytes(download.path());
    }
}
