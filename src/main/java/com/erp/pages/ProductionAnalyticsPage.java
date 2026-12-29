package com.erp.pages;

import com.erp.pages.components.DateRangePickerComponent;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

/**
 * Аналітика виробництва — {@code /analytics/production}.
 * DateRangePicker sits inside PeriodStepper (prev/next chevrons around the trigger).
 */
@Slf4j
public class ProductionAnalyticsPage extends BasePage {

    private static final String PATH = "/analytics/production";
    public static final String TAB_DAILY = "Поденне";
    public static final String TAB_STATISTICS = "Статистика";
    public static final String TAB_EXPENSES = "Витрати";
    public static final String TAB_PRODUCTIVITY = "Продуктивність";
    public static final String TAB_BY_CATEGORIES = "За категоріями";
    public static final String TAB_BY_TAGS = "За тегами";
    public static final String TAB_BY_PRODUCTS = "За виробами";
    public static final String TAB_ASSEMBLY = "Виготовлення";
    public static final String TAB_DISASSEMBLY = "Розбір";
    public static final String TAB_NON_SERIES = "Несерійне виробництво";
    private static final String EMPTY_STATE = "Немає даних для відображення";
    private static final String ONLY_MATERIALS_TEST_ID = "production-input-raw-resources-checkbox";
    private static final String EXPENSE_SEARCH_PLACEHOLDER = "Пошук за назвою...";

    public ProductionAnalyticsPage(Page page) {
        super(page);
    }

    public ProductionAnalyticsPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + PATH, "Аналітика виробництва (/analytics/production)");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        return waitForLoaded();
    }

    public ProductionAnalyticsPage waitForLoaded() {
        try {
            page.waitForCondition(
                    () -> isDailyTabVisible() || isAccessForbidden() || isLoginFormVisible(),
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        } catch (TimeoutError e) {
            throw new AssertionError(pageDump("Сторінка /analytics/production не завантажилась"), e);
        }
        if (isLoginFormVisible()) {
            throw new AssertionError(pageDump("Немає сесії — редірект на Keycloak login"));
        }
        if (isAccessForbidden()) {
            throw new AssertionError(pageDump("403 на /analytics/production"));
        }
        previousPeriodButton().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isDailyTabVisible() {
        return dailyTab().count() > 0 && dailyTab().first().isVisible();
    }

    public boolean isStatisticsTabVisible() {
        return tab(TAB_STATISTICS).count() > 0 && tab(TAB_STATISTICS).first().isVisible();
    }

    public boolean isExcelExportButtonVisible() {
        Locator button = excelExportButton();
        return button.count() == 1 && button.isVisible();
    }

    public boolean isExcelExportButtonEnabled() {
        Locator button = excelExportButton();
        return button.count() == 1 && button.isEnabled();
    }

    public boolean clickExcelExportAndWaitForError() {
        excelExportButton().click();
        Locator toast = page.getByText("Не вдалося завантажити файл",
                new Page.GetByTextOptions().setExact(true));
        toast.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return toast.isVisible();
    }

    public boolean isTabSelected(String name) {
        Locator selectedTab = tab(name);
        return "active".equals(selectedTab.getAttribute("data-state"))
                || "true".equals(selectedTab.getAttribute("aria-selected"));
    }

    public List<String> statisticsViewTabLabels() {
        Locator productsTab = page.getByRole(AriaRole.TAB,
                new Page.GetByRoleOptions().setName(TAB_BY_PRODUCTS).setExact(true));
        Locator viewTabs = page.getByRole(AriaRole.TABLIST)
                .filter(new Locator.FilterOptions().setHas(productsTab));
        viewTabs.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return viewTabs.getByRole(AriaRole.TAB).allInnerTexts();
    }

    public ProductionAnalyticsPage openDailyTab() {
        tab(TAB_DAILY).click();
        previousPeriodButton().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public ProductionAnalyticsPage openStatisticsTab() {
        tab(TAB_STATISTICS).click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(tab(TAB_STATISTICS))
                .hasAttribute("aria-selected", "true");
        page.getByTestId("production-analytics-export-excel")
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        previousPeriodButton().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public ProductionAnalyticsPage openNonSeriesExpenses() {
        return openExpenses(TAB_NON_SERIES);
    }

    public ProductionAnalyticsPage openExpenses(String productionType) {
        openStatisticsTab();
        tab(TAB_EXPENSES).click();
        tab(productionType).click();
        onlyMaterialsCheckbox().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public ProductionAnalyticsPage openStatisticsProductionType(String productionType) {
        tab(productionType).waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        tab(productionType).click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(tab(productionType))
                .hasAttribute("aria-selected", "true");
        return this;
    }

    public ProductionAnalyticsPage selectDailyFilterOption(String label, String optionName) {
        return selectFilterOption(label, optionName);
    }

    /** Selects an option from the shared top filter bar on either analytics view. */
    public ProductionAnalyticsPage selectFilterOption(String label, String optionName) {
        Locator trigger = filterTrigger(label);
        trigger.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        trigger.click();

        trigger.locator("input:visible").fill(optionName);
        Locator option = page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName(optionName).setExact(true));
        option.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        option.click();
        page.keyboard().press("Escape");
        return this;
    }

    public String dailyMetricValueText(String label) {
        Locator labelNode = page.getByText(label).first();
        labelNode.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        String[] lines = labelNode.locator("xpath=parent::*").innerText().split("\\R");
        for (String line : lines) {
            String value = line.trim().replace('\u00a0', ' ');
            if (value.matches("-?\\d+(?:[.,]\\d+)?")) {
                return value;
            }
        }
        throw new AssertionError("Numeric value not found for daily metric «" + label + "»");
    }

    public boolean hasDailyFilters() {
        return labelsVisible("Локації", "Категорії", "Вироби");
    }

    public boolean isDailyContentReady() {
        Locator empty = page.getByText(EMPTY_STATE, new Page.GetByTextOptions().setExact(true));
        Locator chart = page.locator(".recharts-responsive-container, svg.recharts-surface, canvas");
        return firstVisible(empty) || firstVisible(chart);
    }

    public boolean hasLoadError() {
        String body = page.locator("body").innerText();
        return body.contains("Не вдалося завантажити")
                || body.contains("Помилка завантаження")
                || body.contains("Щось пішло не так");
    }

    public ProductionAnalyticsPage waitForExpenseResource(String resourceName) {
        page.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions().setHasText(resourceName))
                .first()
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public String expenseResourceRowText(String resourceName) {
        return page.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions().setHasText(resourceName))
                .first()
                .innerText()
                .trim();
    }

    public boolean isExpenseResourceVisible(String resourceName) {
        Locator row = page.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions().setHasText(resourceName));
        return row.count() > 0 && row.first().isVisible();
    }

    public boolean hasOnlyMaterialsControl() {
        Locator checkbox = onlyMaterialsCheckbox();
        Locator label = page.getByText("Лише матеріали", new Page.GetByTextOptions().setExact(true));
        return checkbox.count() == 1 && checkbox.isVisible()
                && label.count() > 0 && label.first().isVisible();
    }

    public boolean isOnlyMaterialsChecked() {
        Locator checkbox = onlyMaterialsCheckbox();
        return "checked".equals(checkbox.getAttribute("data-state"))
                || "true".equals(checkbox.getAttribute("aria-checked"));
    }

    public ProductionAnalyticsPage setOnlyMaterials(boolean enabled) {
        Locator checkbox = onlyMaterialsCheckbox();
        checkbox.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        if (isOnlyMaterialsChecked() != enabled) {
            checkbox.click();
        }
        return this;
    }

    public String onlyMaterialsTooltipText() {
        Locator container = onlyMaterialsCheckbox().locator("xpath=parent::*");
        Locator icon = container.locator("svg").last();
        icon.hover();
        Locator tooltip = page.getByRole(AriaRole.TOOLTIP);
        tooltip.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return tooltip.innerText().trim();
    }

    public ProductionAnalyticsPage searchExpensesByName(String resourceName) {
        Locator search = page.getByPlaceholder(EXPENSE_SEARCH_PLACEHOLDER);
        search.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        search.fill(resourceName);
        return this;
    }

    public String statisticValueText(String label) {
        Locator labelNode = page.getByText(label, new Page.GetByTextOptions().setExact(true)).first();
        labelNode.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return labelNode.locator("xpath=parent::*").innerText().trim();
    }

    /** Verifies the browser download, including fetch/blob exports. HTTP success alone is insufficient. */
    public ExportDownloadResult exportStatisticsToExcel() {
        Response[] exportResponse = new Response[1];
        Download download = page.waitForDownload(
                new Page.WaitForDownloadOptions().setTimeout(uiTimeoutMs()),
                () -> exportResponse[0] = page.waitForResponse(
                        response -> response.url().contains("/api/v1/production/analytic/export")
                                && "GET".equals(response.request().method()),
                        new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                        () -> excelExportButton().click()));
        if (!isSpreadsheetResponse(exportResponse[0])) {
            throw new AssertionError("Invalid export response: HTTP " + exportResponse[0].status());
        }
        String failure = download.failure();
        if (failure != null) {
            throw new AssertionError("Production analytics download failed: " + failure);
        }
        try {
            Path path = download.path();
            return new ExportDownloadResult(
                    download.suggestedFilename(), Files.size(path), path, exportResponse[0].url());
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read production analytics download", e);
        }
    }

    public DateRangePickerComponent periodPicker() {
        return new DateRangePickerComponent(page, periodFilterGroup(), uiTimeoutMs());
    }

    public LocalDate browserToday() {
        String iso = (String) page.evaluate("""
                () => {
                  const d = new Date();
                  const month = String(d.getMonth() + 1).padStart(2, '0');
                  const day = String(d.getDate()).padStart(2, '0');
                  return `${d.getFullYear()}-${month}-${day}`;
                }
                """);
        return LocalDate.parse(iso);
    }

    public ProductionAnalyticsPage waitUntilTriggerChanges(String previousText) {
        try {
            page.waitForCondition(
                    () -> !previousText.equals(periodPicker().getTriggerText()),
                    new Page.WaitForConditionOptions().setTimeout(5_000));
        } catch (TimeoutError e) {
            log.warn("DateRangePicker trigger did not change after preset (was '{}')", previousText);
        }
        return this;
    }

    private Locator dailyTab() {
        return tab(TAB_DAILY);
    }

    private Locator tab(String name) {
        return page.locator("[data-slot='tabs-trigger']")
                .filter(new Locator.FilterOptions().setHasText(name))
                .first();
    }

    private Locator previousPeriodButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Попередній період").setExact(true));
    }

    private Locator periodFilterGroup() {
        return previousPeriodButton().locator("xpath=ancestor::div[1]");
    }

    private Locator filterTrigger(String label) {
        String id = switch (label) {
            case "Локації" -> "location";
            case "Категорії", "Категорії матеріалів" -> "category";
            case "Вироби", "Матеріали" -> "resource";
            default -> throw new IllegalArgumentException("Unknown analytics filter " + label);
        };
        return page.getByTestId("production-analytics-filter-" + id);
    }

    private Locator onlyMaterialsCheckbox() {
        return page.getByTestId(ONLY_MATERIALS_TEST_ID);
    }

    private Locator excelExportButton() {
        Locator byTestId = page.getByTestId("production-analytics-export-excel");
        if (byTestId.count() > 0) {
            return byTestId.first();
        }
        return page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Експорт в Excel").setExact(true));
    }

    private boolean isAccessForbidden() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("403")).count() > 0
                || page.getByText(AccessForbiddenPage.FORBIDDEN_MESSAGE).count() > 0;
    }

    private boolean isLoginFormVisible() {
        return page.locator("#username").count() > 0 && page.locator("#kc-login").count() > 0;
    }

    private boolean labelsVisible(String... labels) {
        for (String label : labels) {
            Locator locator = page.getByText(label, new Page.GetByTextOptions().setExact(true));
            if (locator.count() == 0 || !locator.first().isVisible()) {
                return false;
            }
        }
        return true;
    }

    private boolean tabsVisible(String... labels) {
        for (String label : labels) {
            Locator locator = tab(label);
            if (locator.count() == 0 || !locator.isVisible()) {
                return false;
            }
        }
        return true;
    }

    private static boolean firstVisible(Locator locator) {
        return locator.count() > 0 && locator.first().isVisible();
    }

    private static boolean isSpreadsheetResponse(Response response) {
        if (response.status() != 200) {
            return false;
        }
        String contentType = response.headerValue("content-type");
        String disposition = response.headerValue("content-disposition");
        String type = contentType != null ? contentType.toLowerCase() : "";
        String filename = disposition != null ? disposition.toLowerCase() : "";
        return type.contains("spreadsheet")
                || type.contains("excel")
                || type.contains("octet-stream")
                || filename.contains(".xlsx");
    }

    private String pageDump(String reason) {
        List<String> tabs = page.locator("[data-slot='tabs-trigger']").allTextContents();
        return "%s. url=%s heading='%s' tabs=%s".formatted(
                reason,
                page.url(),
                page.locator("h1").first().count() > 0 ? page.locator("h1").first().innerText().trim() : "",
                tabs);
    }

    public record ExportDownloadResult(
            String suggestedFilename,
            long sizeBytes,
            Path path,
            String requestUrl) {}
}
