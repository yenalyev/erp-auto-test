package com.erp.pages;

import com.erp.utils.helpers.UiDownloadAssertions;
import com.erp.models.response.DefectResponse;
import com.erp.pages.components.AppliedDateRangePickerComponent;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Real UI interactions only. No export endpoint is assumed before the product defines one. */
public class DefectExcelExportPage extends DefectsPage {
    public DefectExcelExportPage(Page page) { super(page); }

    public DefectExcelExportPage openClean() {
        open();
        clearPeriodFilter();
        return this;
    }

    public DefectExcelExportPage resource(String value) {
        searchByResource(value);
        return this;
    }

    public DefectExcelExportPage dates(LocalDate start, LocalDate end) {
        var picker = new AppliedDateRangePickerComponent(page, uiTimeoutMs());
        reload(() -> picker.setRange(start, end));
        picker.waitUntilRange(start, end);
        return this;
    }

    public DefectExcelExportPage toggleType(String label) {
        page.locator("label").filter(new Locator.FilterOptions().setHasText("Тип браку"))
                .locator("..").locator("button[aria-haspopup='dialog']").click();
        reload(() -> page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(label).setExact(true)).click());
        page.keyboard().press("Escape");
        return this;
    }

    public DefectExcelExportPage clearFilters() {
        // Current SUT renders an icon-only FilterX button without an accessible name.
        reload(() -> page.getByRole(AriaRole.BUTTON).filter(new Locator.FilterOptions()
                .setHas(page.locator("svg.lucide-funnel-x, svg.lucide-filter-x"))).click());
        return this;
    }

    public DefectExcelExportPage expectRows(List<DefectResponse> expected) {
        if (expected.isEmpty()) {
            assertThat(page.getByText("Записів не знайдено", new Page.GetByTextOptions().setExact(true))).isVisible();
            return this;
        }
        assertThat(page.locator("table tbody tr")).hasCount(expected.size());
        for (var defect : expected) {
            assertThat(page.locator("table tbody tr").filter(new Locator.FilterOptions()
                    .setHasText(defect.getDescription()))).hasCount(1);
        }
        return this;
    }

    public DefectExcelExportPage secondPageWithSize25() {
        var size = page.getByRole(AriaRole.COMBOBOX).last();
        if (!size.innerText().trim().equals("25")) {
            size.click();
            reload(() -> page.getByRole(AriaRole.OPTION,
                    new Page.GetByRoleOptions().setName("25").setExact(true)).click());
        }
        assertThat(page.getByText("Сторінка 1 з 2", new Page.GetByTextOptions().setExact(true))).isVisible();
        reload(() -> page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Далі").setExact(true)).click());
        assertThat(page.getByText("Сторінка 2 з 2", new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(page.locator("table tbody tr")).hasCount(1);
        return this;
    }

    public byte[] download() throws Exception { return downloadWorkbook(page); }

    /** Also shared by /export-analytics; validates the file actually downloaded by the browser. */
    public static byte[] downloadWorkbook(Page page) throws Exception {
        var button = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Експорт в Excel").setExact(true));
        assertThat(button).isVisible();
        assertThat(button).isEnabled();
        var download = page.waitForDownload(button::click);
        org.assertj.core.api.Assertions.assertThat(download.failure()).as("Download succeeded").isNull();
        UiDownloadAssertions.assertXlsxSuggestedName(download.suggestedFilename());
        byte[] bytes = Files.readAllBytes(download.path());
        Allure.addAttachment(download.suggestedFilename(),
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), ".xlsx");
        return bytes;
    }

    private void reload(Runnable action) {
        var response = page.waitForResponse(r -> java.net.URI.create(r.url()).getPath().endsWith("/api/v1/defects")
                && "GET".equals(r.request().method()), action);
        org.assertj.core.api.Assertions.assertThat(response.status()).as("Reload defect journal").isEqualTo(200);
        waitForDataSettled();
    }
}
