package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

/** Page Object for /export-analytics */
@Slf4j
public class ExportAnalyticsPage extends BasePage {

    private static final String PATH = "/export-analytics";
    private static final String PAGE_TITLE_TEXT = "Експорт даних";
    private static final String SIDEBAR_LINK_TEXT = "Експорт даних";
    private static final String EXPORT_BUTTON_TEXT = "Експорт в Excel";
    private static final String SUCCESS_TOAST_FRAGMENT = "успішно";
    private static final String ERROR_TOAST_FRAGMENT = "Не вдалося";

    public ExportAnalyticsPage(Page page) {
        super(page);
    }

    public ExportAnalyticsPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + PATH, "Експорт даних (/export-analytics)");
        return waitForLoaded();
    }

    public ExportAnalyticsPage navigateWithoutAccessCheck() {
        navigateTo(ConfigProvider.getBaseUrl() + PATH, "Експорт даних (/export-analytics)");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        return this;
    }

    public ExportAnalyticsPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        AppSidebarPage sidebar = new AppSidebarPage(page);
        sidebar.isSidebarVisible();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_TITLE_TEXT))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isLoaded() {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName(PAGE_TITLE_TEXT)).isVisible();
    }

    public boolean isSidebarLinkVisible() {
        return new AppSidebarPage(page).isNavItemVisible(SIDEBAR_LINK_TEXT);
    }

    public ExportAnalyticsPage selectRemaindersExport() {
        // The sidebar workspace selector is also a combobox; scope to the export form.
        page.getByRole(AriaRole.MAIN).getByRole(AriaRole.COMBOBOX).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Залишки").setExact(true)).click();
        return this;
    }

    public ExportAnalyticsPage selectTechMapsExport() {
        page.getByRole(AriaRole.MAIN).getByRole(AriaRole.COMBOBOX).click();
        page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName("Технологічні карти").setExact(true)).click();
        return this;
    }

    public byte[] downloadTechMapsWorkbook() throws IOException {
        return UiDownloadAssertions.downloadXlsx(page, exportButton(), ApiEndpointDefinition.EXPORT_TECH_MAPS_GET);
    }

    public ExportAnalyticsPage selectResourcesExport() {
        page.getByRole(AriaRole.MAIN).getByRole(AriaRole.COMBOBOX).click();
        page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName("Ресурси (Довідник)").setExact(true)).click();
        return this;
    }

    public byte[] downloadResourcesWorkbook() throws java.io.IOException {
        var downloaded = new java.util.concurrent.atomic.AtomicReference<Download>();
        String path = com.erp.api.endpoints.ApiEndpointDefinition.EXPORT_RESOURCES_GET.getPath();
        var response = page.waitForResponse(r -> java.net.URI.create(r.url()).getPath().endsWith(path),
                () -> downloaded.set(page.waitForDownload(() -> exportButton().click())));
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(response.request().method()).isEqualTo("GET");
        org.assertj.core.api.Assertions.assertThat(java.net.URI.create(response.url()).getQuery()).isNull();
        var download = downloaded.get();
        UiDownloadAssertions.assertXlsxSuggestedName(download.suggestedFilename());
        byte[] bytes = java.nio.file.Files.readAllBytes(download.path());
        io.qameta.allure.Allure.addAttachment(download.suggestedFilename(),
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }

    public ExportAnalyticsPage selectRelocationsExport() {
        page.getByRole(AriaRole.MAIN).getByRole(AriaRole.COMBOBOX).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Переміщення").setExact(true)).click();
        return this;
    }

    public byte[] downloadRelocationsWorkbook(java.time.LocalDate start, java.time.LocalDate end) throws java.io.IOException {
        return downloadRelocationsWorkbook(start, end, false);
    }

    public Locator relocationBatchesCheckbox() {
        return page.getByRole(AriaRole.CHECKBOX,
                new Page.GetByRoleOptions().setName("Включити партії та техкарти").setExact(true));
    }

    public byte[] downloadRelocationsWorkbook(java.time.LocalDate start, java.time.LocalDate end, boolean batches) throws java.io.IOException {
        var download = page.waitForDownload(() -> {
            var response = page.waitForResponse(r -> java.net.URI.create(r.url()).getPath()
                            .endsWith(com.erp.api.endpoints.ApiEndpointDefinition.EXPORT_RELOCATIONS_GET.getPath()),
                    () -> exportButton().click());
            var uri = java.net.URI.create(response.url());
            io.qameta.allure.Allure.addAttachment("Invoice export HTTP UI",
                    response.request().method() + " " + uri.getPath() + "?" + uri.getQuery() + " → " + response.status());
            org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
            org.assertj.core.api.Assertions.assertThat(response.request().method()).isEqualTo("GET");
            org.assertj.core.api.Assertions.assertThat(uri.getQuery().split("&")).containsExactlyInAnyOrder(
                    "start=" + start, "end=" + end, "include_batches=" + batches);
        });
        UiDownloadAssertions.assertXlsxSuggestedName(download.suggestedFilename());
        byte[] bytes = java.nio.file.Files.readAllBytes(download.path());
        io.qameta.allure.Allure.addAttachment(download.suggestedFilename(),
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }

    /** Single date for the global remainder export; independent from the other exports' period. */
    public Locator remainderDateControl() {
        return page.getByTestId("export-analytics-at-date");
    }

    public String displayedRemainderDate() {
        return remainderDateControl().innerText().trim();
    }

    public ExportAnalyticsPage openRemainderCalendar() {
        remainderDateControl().click();
        page.locator("[data-slot='calendar']:visible").first().waitFor();
        return this;
    }

    public ExportAnalyticsPage selectRemainderDate(java.time.LocalDate date) {
        openRemainderCalendar();
        Locator calendar = page.locator("[data-slot='calendar']:visible");
        calendar.locator("select").nth(0).selectOption(String.valueOf(date.getMonthValue() - 1));
        calendar.locator("select").nth(1).selectOption(String.valueOf(date.getYear()));
        calendar.locator("button[data-day='" + date.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                + "']").click();
        return this;
    }

    public ExportAnalyticsPage clickExport() {
        exportButton().click();
        return this;
    }

    public ExportDownloadResult clickExportAndDownload() {
        Download download = page.waitForDownload(() -> exportButton().click());
        String suggestedFilename = download.suggestedFilename();
        long sizeBytes = download.path() != null ? download.path().toFile().length() : 0L;
        log.info("Export download: {} ({} bytes)", suggestedFilename, sizeBytes);
        return new ExportDownloadResult(suggestedFilename, sizeBytes);
    }

    /** Download from the real UI and verify that this is the unfiltered remainders request. */
    public byte[] downloadRemaindersWorkbook() throws java.io.IOException {
        return downloadRemaindersWorkbook(null);
    }

    /** Assert the exact date query so a successful download cannot hide an ignored UI selection. */
    public byte[] downloadRemaindersWorkbook(java.time.LocalDate atDate) throws java.io.IOException {
        java.util.concurrent.atomic.AtomicReference<Download> downloaded = new java.util.concurrent.atomic.AtomicReference<>();
        var response = page.waitForResponse(r -> r.url().contains("/api/v1/export-analytics/export-remainder"),
                () -> downloaded.set(page.waitForDownload(() -> exportButton().click())));
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(response.request().method()).isEqualTo("GET");
        var uri = java.net.URI.create(response.url());
        org.assertj.core.api.Assertions.assertThat(uri.getPath()).endsWith("/api/v1/export-analytics/export-remainder");
        if (atDate == null) {
            org.assertj.core.api.Assertions.assertThat(uri.getQuery()).isNull();
        } else {
            org.assertj.core.api.Assertions.assertThat(uri.getQuery()).isEqualTo("atDate=" + atDate);
        }
        Download download = downloaded.get();
        UiDownloadAssertions.assertXlsxSuggestedName(download.suggestedFilename());
        byte[] bytes = java.nio.file.Files.readAllBytes(download.path());
        io.qameta.allure.Allure.addAttachment(download.suggestedFilename(),
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }

    public boolean isExportSuccessToastVisible() {
        Locator toast = page.locator("[data-sonner-toast], [role='status']")
                .filter(new Locator.FilterOptions().setHasText(SUCCESS_TOAST_FRAGMENT));
        try {
            toast.first().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
            return toast.first().isVisible();
        } catch (Exception e) {
            return page.getByText(SUCCESS_TOAST_FRAGMENT, new Page.GetByTextOptions().setExact(false)).isVisible();
        }
    }

    public ExportAnalyticsPage assertExportSuccessToast() {
        if (!isExportSuccessToastVisible()) {
            throw new AssertionError("Очікувався toast про успішний експорт");
        }
        return this;
    }

    public boolean isExportErrorToastVisible() {
        Locator toast = page.locator("[data-sonner-toast], [role='status']")
                .filter(new Locator.FilterOptions().setHasText(ERROR_TOAST_FRAGMENT));
        try {
            toast.first().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
            return toast.first().isVisible();
        } catch (Exception e) {
            return page.getByText(ERROR_TOAST_FRAGMENT, new Page.GetByTextOptions().setExact(false)).isVisible();
        }
    }

    public ExportAnalyticsPage assertExportErrorToast() {
        if (!isExportErrorToastVisible()) {
            throw new AssertionError("Очікувався toast про помилку експорту (403 / немає доступу)");
        }
        return this;
    }

    private Locator exportButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(EXPORT_BUTTON_TEXT));
    }

    public record ExportDownloadResult(String suggestedFilename, long sizeBytes) {}
}
