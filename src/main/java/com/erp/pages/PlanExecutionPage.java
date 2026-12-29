package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.time.YearMonth;
import java.util.List;
import java.util.function.Consumer;
import java.util.regex.Pattern;

/**
 * Page Object for the Plan Execution page (tk-ui {@code PlanExecutionPage.tsx}).
 * URL: /plan-execution
 *
 * <p>The current UI separates planned products from production outside the plan and always
 * renders the five summary indicators, including «Темп», even for an empty period.
 */
@Slf4j
public class PlanExecutionPage extends BasePage {

    private static final String PATH = "/plan-execution";

    private static final String EXECUTION_TAB_TEXT = "Виконання";
    private static final String EMPTY_STATE_TEXT = "Даних про виконання плану за цей місяць ще немає";
    private static final String ALL_LOCATIONS_GUARD_TEXT =
            "Ця сторінка працює з однією локацією.";
    private static final String TEMPO_LABEL = "Темп";
    private static final String GOAL_PLACEHOLDER = "—";
    private static final String PRODUCED_HEADER = "Зроблено";
    private static final String GOAL_HEADER = "Ціль";
    private static final String COPY_BUTTON_TEXT = "Скопіювати";
    private static final String COPIED_FEEDBACK_TEXT = "Скопійовано зроблене";
    private static final String PRODUCED_GOAL_LABEL = "Зроблено / Ціль";
    private static final String OUT_OF_PLAN_TEXT = "Поза планом";
    private static final String EXPORT_BUTTON_TEXT = "Експорт в Excel";

    /** tk-ui CPMA-587: filter toggle on the «Виконання» tab (product requirement: «Тільки обрані»). */
    private static final String FAVOURITES_ONLY_BUTTON_TEXT = "Лише обрані";
    /** tk-ui CPMA-587: opens the manage-favourites dialog (product requirement: «Налаштувати обрані»). */
    private static final String MANAGE_FAVOURITES_BUTTON_PREFIX = "Керувати обраними";
    private static final String MANAGE_FAVOURITES_DIALOG_TITLE = "Керування обраними ресурсами";
    private static final String MANAGE_FAVOURITES_SAVE_PREFIX = "Зберегти";
    private static final String MANAGE_FAVOURITES_CANCEL_TEXT = "Скасувати";

    private static final String DISASSEMBLE_HEADING = "Розбір";

    public static final String NEEDED_TAB_TEXT = "Потрібні ресурси";
    public static final String NEEDED_EMPTY_TEXT = "Немає потреби в додаткових ресурсах";
    public static final String NEEDED_FILTER_EMPTY_TEXT = "Нічого не знайдено";
    public static final String NEEDED_UNAVAILABLE_TEXT = "Розрахунок недоступний";
    public static final String NEEDED_PRODUCED_BADGE = "виробляється";
    public static final String NEEDED_SOURCES_LABEL = "Звідки потреба";
    public static final String INCLUDE_STOCK_LABEL = "Враховувати залишки на складі";
    public static final String INCLUDE_PRODUCED_LABEL = "Залишок до виконання";
    public static final String ONLY_SHORTAGES_LABEL = "Лише дефіцит";
    public static final String NEEDED_COPIED_FEEDBACK = "Скопійовано";

    /** Stems that match both date-fns standalone (серпень) and Java CLDR genitive (серпня). */
    private static final String[] UK_MONTH_STEMS = {
            "січ", "лют", "берез", "квіт", "трав", "черв",
            "липень", "серп", "верес", "жовт", "листоп", "груд"
    };

    public PlanExecutionPage(Page page) {
        super(page);
    }

    /**
     * Opens the page and waits for the {@code POST .../statistics/execution} response that feeds
     * both the table and the summary indicators — a DOM-only heuristic (e.g. "any table row present")
     * is unreliable here because the page also renders an unrelated "Розбір" (disassembly)
     * {@code DataTable} below the tabs that can populate its own rows before the execution fetch
     * resolves.
     */
    public PlanExecutionPage open() {
        String url = ConfigProvider.getBaseUrl() + PATH;
        page.waitForResponse(
                r -> r.url().contains("/statistics/execution")
                        && !r.url().contains("execution-periods-with-plan")
                        && "POST".equals(r.request().method()),
                () -> page.waitForResponse(
                        r -> r.url().contains("execution-periods-with-plan")
                                && "GET".equals(r.request().method()),
                        () -> navigateTo(url, "Виконання плану (/plan-execution)")));
        return waitForLoaded();
    }

    public PlanExecutionPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        Locator ready = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(EXECUTION_TAB_TEXT))
                .or(page.getByText(ALL_LOCATIONS_GUARD_TEXT))
                .or(page.getByText(EMPTY_STATE_TEXT))
                .or(page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName(FAVOURITES_ONLY_BUTTON_TEXT)))
                .or(page.locator("table").first())
                .first();
        ready.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        waitForExecutionDataSettled();
        log.info("Plan Execution page loaded — url: {}", page.url());
        return this;
    }

    /** Navigate without waiting for {@code POST /statistics/execution} (e.g. «Всі локації»). */
    public PlanExecutionPage openWithoutExecutionFetch() {
        String url = ConfigProvider.getBaseUrl() + PATH;
        navigateTo(url, "Виконання плану (/plan-execution)");
        return waitForLoaded();
    }

    public PlanExecutionPage openNeededResourcesTab() {
        Locator tab = neededTab();
        tab.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        if (!"active".equalsIgnoreCase(tab.getAttribute("data-state"))) {
            tab.click();
        }
        return waitForNeededSettled();
    }

    public PlanExecutionPage waitForNeededSettled() {
        page.waitForCondition(
                () -> getNeededRowCount() > 0
                        || isNeededEmptyVisible()
                        || isNeededFilterEmptyVisible()
                        || isNeededUnavailableVisible()
                        || isAllLocationsGuardVisible(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isNeededTabEnabled() {
        Locator tab = neededTab();
        return tab.count() > 0 && tab.first().isEnabled();
    }

    public boolean isNeededTabDisabled() {
        Locator tab = neededTab();
        return tab.count() > 0 && !tab.first().isEnabled();
    }

    public boolean isNeededTabVisible() {
        Locator tab = neededTab();
        return tab.count() > 0 && tab.first().isVisible();
    }

    public boolean isNeededUnavailableVisible() {
        Locator unavailable = page.getByText(NEEDED_UNAVAILABLE_TEXT);
        return unavailable.count() > 0 && unavailable.first().isVisible();
    }

    public int getNeededRowCount() {
        return neededDataRows().count();
    }

    public boolean isNeededRowVisible(String resourceName) {
        Locator row = neededRow(resourceName);
        return row.count() > 0 && row.first().isVisible();
    }

    public boolean isNeededProducedBadgeVisible(String resourceName) {
        Locator badge = neededRow(resourceName).getByText(NEEDED_PRODUCED_BADGE);
        return badge.count() > 0 && badge.first().isVisible();
    }

    public boolean isNeededEmptyVisible() {
        Locator empty = page.getByText(NEEDED_EMPTY_TEXT);
        return empty.count() > 0 && empty.first().isVisible();
    }

    public boolean isNeededFilterEmptyVisible() {
        Locator empty = page.getByTestId("plan-needed-empty").getByText(NEEDED_FILTER_EMPTY_TEXT);
        return empty.count() > 0 && empty.first().isVisible();
    }

    public boolean isNeededSourcesVisible() {
        Locator label = page.getByText(NEEDED_SOURCES_LABEL);
        return label.count() > 0 && label.first().isVisible();
    }

    public String getNeededSourcesText() {
        Locator block = page.locator("tr").filter(
                new Locator.FilterOptions().setHasText(NEEDED_SOURCES_LABEL));
        if (block.count() == 0) {
            return "";
        }
        String text = block.first().innerText();
        return text != null ? text.trim().replaceAll("\\s+", " ") : "";
    }

    public PlanExecutionPage expandNeededRow(String resourceName) {
        if (!isNeededSourcesVisible()) {
            neededRow(resourceName).first().click();
        }
        page.waitForCondition(
                this::isNeededSourcesVisible,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public PlanExecutionPage collapseNeededRow(String resourceName) {
        if (isNeededSourcesVisible()) {
            neededRow(resourceName).first().click();
        }
        page.waitForCondition(
                () -> !isNeededSourcesVisible(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public PlanExecutionPage setIncludeStock(boolean enabled) {
        return toggleNeededCheckbox(INCLUDE_STOCK_LABEL, enabled);
    }

    public PlanExecutionPage setIncludeProduced(boolean enabled) {
        Locator option = neededCalculationOption(enabled ? INCLUDE_PRODUCED_LABEL : "Весь план");
        if (isTogglePressed(option)) {
            return this;
        }
        var mode = Pattern.compile("\"includeProduced\"\\s*:\\s*" + enabled + "\\b");
        var response = page.waitForResponse(r -> r.url().contains("/statistics/needed-resources")
                && "POST".equals(r.request().method()) && r.request().postData() != null
                && mode.matcher(r.request().postData()).find(), option::click);
        org.assertj.core.api.Assertions.assertThat(response.status()).as("Requested needed-resources calculation").isEqualTo(200);
        return waitForNeededSettled();
    }

    public PlanExecutionPage waitForNeededAmount(String resourceName, double amount) {
        page.waitForCondition(() -> isNeededRowVisible(resourceName)
                        && Double.compare(getNeededAmount(resourceName), amount) == 0,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public PlanExecutionPage setOnlyShortages(boolean enabled) {
        Locator checkbox = neededCheckbox(ONLY_SHORTAGES_LABEL);
        if (isToggleChecked(checkbox) != enabled) {
            checkbox.click();
        }
        return waitForNeededSettled();
    }

    public boolean isIncludeStockChecked() {
        return isToggleChecked(neededCheckbox(INCLUDE_STOCK_LABEL));
    }

    public PlanExecutionPage selectNeededCategory(String categoryName) {
        Locator input = page.getByTestId("category-multi-select-input").first();
        findCategoryInTree(input, categoryName).click();
        input.press("Escape");
        return waitForNeededSettled();
    }

    public PlanExecutionPage clickNeededSort(String header) {
        neededTable().locator("thead button")
                .filter(new Locator.FilterOptions().setHasText(header))
                .first()
                .click();
        return this;
    }

    public List<String> neededResourceNames() {
        int count = neededDataRows().count();
        java.util.ArrayList<String> names = new java.util.ArrayList<>();
        for (int i = 0; i < count; i++) {
            names.add(neededDataRows().nth(i).locator("td").nth(1).innerText().trim().split("\\n")[0].trim());
        }
        return names;
    }

    public double getNeededAmount(String resourceName) {
        return parseLeadingNumber(
                neededRow(resourceName).locator("td").nth(neededColumnIndex("Потрібно")).innerText());
    }

    public double getNeededShortageAmount(String resourceName) {
        return parseLeadingNumber(
                neededRow(resourceName).locator("td").nth(neededColumnIndex("Дефіцит")).innerText());
    }

    public boolean isNeededHeaderVisible(String header) {
        Locator cell = neededTable().locator("thead th")
                .filter(new Locator.FilterOptions().setHasText(header));
        return cell.count() > 0;
    }

    public PlanExecutionPage clickCopyNeeded() {
        copyButton().click();
        return this;
    }

    public PlanExecutionPage waitForNeededCopiedFeedback() {
        page.getByText(NEEDED_COPIED_FEEDBACK)
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    public PlanExecutionPage selectPeriod(String periodLabel) {
        return selectPeriodOption(periodLabel);
    }

    /**
     * Opens the period popover from the current label and picks {@code targetPeriodLabel}.
     */
    public PlanExecutionPage selectPeriodFrom(String currentPeriodLabel, String targetPeriodLabel) {
        return selectPeriod(targetPeriodLabel);
    }

    /** Picks a period in the date-fns uk {@code LLLL yyyy} popover (nominative or genitive month). */
    public PlanExecutionPage selectPeriod(YearMonth period) {
        String stem = UK_MONTH_STEMS[period.getMonthValue() - 1];
        String year = String.valueOf(period.getYear());
        periodTriggerButton().click();
        Locator option = periodOptionButtons()
                .filter(new Locator.FilterOptions().setHasText(
                        Pattern.compile(stem, Pattern.CASE_INSENSITIVE)))
                .filter(new Locator.FilterOptions().setHasText(year))
                .last();
        option.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        page.waitForResponse(
                r -> r.url().contains("/statistics/execution")
                        && !r.url().contains("execution-periods-with-plan")
                        && "POST".equals(r.request().method()),
                option::click);
        return waitForSelectedTabSettled();
    }

    /**
     * Picks a period by index in the open picker (backend returns newest first; 0 is typically
     * the current month, 1 the previous month that has a plan).
     */
    public PlanExecutionPage selectPeriodAt(int index) {
        periodTriggerButton().click();
        Locator options = periodOptionButtons();
        options.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        page.waitForCondition(
                () -> options.count() > index,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        page.waitForResponse(
                r -> r.url().contains("/statistics/execution")
                        && !r.url().contains("execution-periods-with-plan")
                        && "POST".equals(r.request().method()),
                () -> options.nth(index).click());
        return waitForSelectedTabSettled();
    }

    private PlanExecutionPage selectPeriodOption(String optionText) {
        periodTriggerButton().click();
        Locator option = periodOptionButtons()
                .filter(new Locator.FilterOptions().setHasText(optionText))
                .last();
        option.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        page.waitForResponse(
                r -> r.url().contains("/statistics/execution")
                        && !r.url().contains("execution-periods-with-plan")
                        && "POST".equals(r.request().method()),
                option::click);
        return waitForSelectedTabSettled();
    }

    /** Period selection preserves the active tab, so settle the content that is actually mounted. */
    private PlanExecutionPage waitForSelectedTabSettled() {
        Locator tab = neededTab();
        if (tab.count() > 0 && "active".equalsIgnoreCase(tab.first().getAttribute("data-state"))) {
            return waitForNeededSettled();
        }
        return waitForExecutionDataSettled();
    }

    private Locator periodTriggerButton() {
        // Workspace names in the sidebar can also contain a year.
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                .setName(Pattern.compile("^[А-Яа-яІіЇїЄєҐґ]+\\s+20\\d{2}$")));
    }

    private Locator periodOptionButtons() {
        return page.locator("[data-radix-popper-content-wrapper] button");
    }

    private PlanExecutionPage toggleNeededCheckbox(String label, boolean enabled) {
        Locator checkbox = neededCheckbox(label);
        if (isToggleChecked(checkbox) == enabled) {
            return this;
        }
        page.waitForResponse(
                r -> r.url().contains("/statistics/needed-resources") && "POST".equals(r.request().method()),
                checkbox::click);
        return waitForNeededSettled();
    }

    private Locator neededCheckbox(String label) {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(label))
                .locator("[role='switch'], [role='checkbox'], input[type='checkbox']")
                .first();
    }

    private Locator neededCalculationOption(String label) {
        return page.locator("[data-slot='toggle-group-item']")
                .filter(new Locator.FilterOptions().setHasText(label))
                .first();
    }

    private boolean isToggleChecked(Locator control) {
        String state = control.getAttribute("data-state");
        if (state != null) {
            return "checked".equalsIgnoreCase(state) || "on".equalsIgnoreCase(state);
        }
        String ariaChecked = control.getAttribute("aria-checked");
        if (ariaChecked != null) {
            return Boolean.parseBoolean(ariaChecked);
        }
        return control.isChecked();
    }

    private boolean isTogglePressed(Locator control) {
        String state = control.getAttribute("data-state");
        if (state != null) {
            return "on".equalsIgnoreCase(state) || "checked".equalsIgnoreCase(state);
        }
        return Boolean.parseBoolean(control.getAttribute("aria-pressed"));
    }

    private Locator neededTab() {
        return page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(NEEDED_TAB_TEXT));
    }

    private Locator neededTable() {
        return page.locator("table").first();
    }

    private Locator neededDataRows() {
        return neededTable().locator("tbody tr").filter(
                new Locator.FilterOptions().setHasNotText(NEEDED_EMPTY_TEXT)
                        .setHasNotText(NEEDED_FILTER_EMPTY_TEXT)
                        .setHasNotText(NEEDED_SOURCES_LABEL));
    }

    private Locator neededRow(String resourceName) {
        return neededDataRows().filter(new Locator.FilterOptions().setHasText(resourceName));
    }

    private int neededColumnIndex(String headerText) {
        Locator headers = neededTable().locator("thead th");
        int count = headers.count();
        for (int i = 0; i < count; i++) {
            String text = headers.nth(i).innerText();
            if (text != null && text.contains(headerText)) {
                return i;
            }
        }
        throw new IllegalStateException(
                "Column «" + headerText + "» not found in the needed-resources table header. Present: "
                        + headers.allInnerTexts());
    }

    /** Wait until the execution tab finishes loading (rows, empty state, or all-locations guard rendered). */
    public PlanExecutionPage waitForExecutionDataSettled() {
        page.waitForCondition(
                () -> getProductRowCount() > 0
                        || isEmptyStateVisible()
                        || page.getByTestId("plan-execution-empty").isVisible()
                        || isAllLocationsGuardVisible(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isAllLocationsGuardVisible() {
        Locator guard = page.getByTestId("location-required");
        return guard.getByText(ALL_LOCATIONS_GUARD_TEXT, new Locator.GetByTextOptions().setExact(true)).isVisible()
                && guard.getByTestId("location-required-picker").isVisible();
    }

    public boolean isEmptyStateVisible() {
        Locator empty = page.getByText(EMPTY_STATE_TEXT);
        return empty.count() > 0 && empty.first().isVisible();
    }

    /** The redesigned UI always renders the «Темп» summary, including an empty period. */
    public boolean isTempoSummaryVisible() {
        Locator summary = summaryStatItem(TEMPO_LABEL);
        return summary.count() > 0 && summary.first().isVisible();
    }

    public String getExecutionSummaryValue() {
        return getSummaryStatValue("Виконання");
    }

    public int getProductRowCount() {
        return executionTableRows().count();
    }

    public boolean isProductRowVisible(String productName) {
        return productRow(productName).count() > 0 && productRow(productName).first().isVisible();
    }

    public int getProductRowCount(String productName) {
        return productRow(productName).count();
    }

    /** «Ціль» cell text for the given product row, or {@code GOAL_PLACEHOLDER} ("—") when no plan targets it. */
    public String getGoalCellText(String productName) {
        return cellText(productName, columnIndexByHeader(GOAL_HEADER));
    }

    /** «Зроблено» cell text for the given product row. */
    public String getProducedCellText(String productName) {
        return cellText(productName, columnIndexByHeader(PRODUCED_HEADER));
    }

    /** Value of a summary indicator above the execution table (e.g. «Зроблено / Ціль»). */
    public String getSummaryStatValue(String label) {
        Locator item = summaryStatItem(label);
        item.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        Locator value = item.locator("xpath=./*[2]");
        String text = value.innerText();
        return text != null ? text.trim().replaceAll("\\s+", " ") : "";
    }

    public String getProducedGoalSummary() {
        return getSummaryStatValue(PRODUCED_GOAL_LABEL);
    }

    public boolean isGoalAbsent(String productName) {
        return GOAL_PLACEHOLDER.equals(getGoalCellText(productName));
    }

    public boolean isOutOfPlanSectionVisible() {
        Locator toggle = outOfPlanToggle();
        return toggle.count() > 0 && toggle.first().isVisible();
    }

    public PlanExecutionPage expandOutOfPlanSection() {
        outOfPlanToggle().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        if (!"true".equalsIgnoreCase(outOfPlanToggle().getAttribute("aria-expanded"))) {
            // Execution filters re-render the accordion trigger. A forced click on a freshly
            // resolved locator avoids Playwright waiting on an element that React just detached.
            outOfPlanToggle().click(new Locator.ClickOptions().setForce(true));
        }
        page.waitForCondition(
                () -> {
                    Locator currentToggle = outOfPlanToggle();
                    return currentToggle.count() > 0
                            && currentToggle.first().isVisible()
                            && "true".equalsIgnoreCase(currentToggle.getAttribute("aria-expanded"))
                            && outOfPlanTable().count() > 0
                            && outOfPlanTable().first().isVisible();
                },
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public PlanExecutionPage collapseOutOfPlanSection() {
        Locator toggle = outOfPlanToggle();
        if ("true".equals(toggle.getAttribute("aria-expanded"))) toggle.click();
        page.waitForCondition(() -> "false".equals(outOfPlanToggle().getAttribute("aria-expanded")));
        return this;
    }

    public boolean isOutOfPlanProductRowVisible(String productName) {
        Locator row = outOfPlanTable().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(productName));
        return row.count() > 0 && row.first().isVisible();
    }

    public String getOutOfPlanProducedCellText(String productName) {
        Locator table = outOfPlanTable();
        Locator row = table.locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(productName))
                .first();
        String text = row.locator("td").nth(columnIndexByHeader(table, PRODUCED_HEADER)).innerText();
        return text != null ? text.trim().replaceAll("\\s+", " ") : "";
    }

    public int getOutOfPlanProductRowCount(String productName) {
        return outOfPlanTable().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(productName)).count();
    }

    /** Waits for the client-side product search to finish updating the out-of-plan rows. */
    public PlanExecutionPage waitForOutOfPlanProductVisibility(String productName, boolean visible) {
        page.waitForCondition(
                () -> isOutOfPlanProductRowVisible(productName) == visible,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Text of the aggregate row in the expanded «Поза планом» table. */
    public String getOutOfPlanFooterText() {
        Locator total = outOfPlanTable().locator("tfoot")
                .or(outOfPlanTable().locator("tr")
                        .filter(new Locator.FilterOptions().setHasText("Разом")))
                .first();
        total.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return total.innerText().trim().replaceAll("\\s+", " ");
    }

    /** Applies one or more values in the execution-page category multiselect. */
    public PlanExecutionPage selectExecutionCategories(String... categoryNames) {
        Locator input = page.getByTestId("category-multi-select-input").first();
        for (String categoryName : categoryNames) {
            Locator item = findCategoryInTree(input, categoryName);
            page.waitForResponse(
                    r -> r.url().contains("/statistics/execution") && "POST".equals(r.request().method()),
                    item::click);
        }
        input.press("Escape");
        waitForExecutionDataSettled();
        // The fetch is complete before React commits the filtered table/empty state.
        page.waitForTimeout(300);
        return this;
    }

    private Locator findCategoryInTree(Locator input, String categoryName) {
        input.click();
        input.fill(categoryName);
        return page.locator("[data-testid^='category-multi-select-item-']")
                .filter(new Locator.FilterOptions()
                        .setHas(page.getByText(categoryName, new Page.GetByTextOptions().setExact(true))));
    }

    public PlanExecutionPage searchExecutionProduct(String value) {
        page.getByPlaceholder("Пошук продукту").fill(value);
        return this;
    }

    /** Captures the real XLSX payload even when the blob download event is not emitted by Chromium. */
    public ExportDownloadResult clickExportToExcelAndDownload() {
        List<Download> downloads = Collections.synchronizedList(new ArrayList<>());
        Consumer<Download> listener = downloads::add;
        page.onDownload(listener);
        try {
            com.microsoft.playwright.Response response = page.waitForResponse(
                    r -> r.url().contains("/statistics/execution-export"),
                    () -> page.getByRole(AriaRole.BUTTON,
                            new Page.GetByRoleOptions().setName(EXPORT_BUTTON_TEXT)).click());
            try {
                page.waitForCondition(() -> !downloads.isEmpty(),
                        new Page.WaitForConditionOptions().setTimeout(1_500));
            } catch (PlaywrightException ignored) {
                // Blob downloads are often delivered only as a fetch response.
            }
            if (!downloads.isEmpty()) {
                Download download = downloads.getFirst();
                Path path = download.path();
                return new ExportDownloadResult(download.suggestedFilename(), path.toFile().length(), path);
            }
            byte[] body = response.body();
            Path path = Files.createTempFile("erp-plan-execution-", ".xlsx");
            Files.write(path, body);
            return new ExportDownloadResult("plan-execution.xlsx", body.length, path);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot persist plan-execution export", e);
        } finally {
            page.offDownload(listener);
        }
    }

    /** Clicks export and verifies the UI error path does not emit a browser download. */
    public boolean clickExportAndWaitForErrorWithoutDownload() {
        List<Download> downloads = Collections.synchronizedList(new ArrayList<>());
        Consumer<Download> listener = downloads::add;
        page.onDownload(listener);
        try {
            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName(EXPORT_BUTTON_TEXT)).click();
            page.getByText("Не вдалося експортувати файл")
                    .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(uiTimeoutMs()));
            try {
                page.waitForCondition(() -> !downloads.isEmpty(),
                        new Page.WaitForConditionOptions().setTimeout(1_000));
            } catch (PlaywrightException ignored) {
                // Expected: failed request must not create a download.
            }
            return downloads.isEmpty();
        } finally {
            page.offDownload(listener);
        }
    }

    public boolean isExportButtonEnabled() {
        return page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(EXPORT_BUTTON_TEXT)).isEnabled();
    }

    /** True when the «Скопіювати» button is visible on the «Виконання» tab. */
    public boolean isCopyButtonVisible() {
        Locator button = copyButton();
        return button.count() > 0 && button.first().isVisible();
    }

    public boolean isCopyButtonEnabled() {
        return copyButton().isEnabled();
    }

    /**
     * Stubs {@code navigator.clipboard.writeText} so the payload can be read back without OS
     * clipboard permissions (reliable in headless CI). Call before {@link #clickCopyProduced()}.
     */
    public PlanExecutionPage installClipboardCapture() {
        page.evaluate("""
                () => {
                  window.__erpClipboardText = undefined;
                  navigator.clipboard.writeText = async (text) => {
                    window.__erpClipboardText = text;
                  };
                }
                """);
        return this;
    }

    public PlanExecutionPage clickCopyProduced() {
        copyButton().click();
        return this;
    }

    public PlanExecutionPage waitForCopiedFeedback() {
        page.getByText(COPIED_FEEDBACK_TEXT)
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Text captured by {@link #installClipboardCapture()}, or empty when nothing was written. */
    public String getCapturedClipboardText() {
        page.waitForCondition(
                () -> Boolean.TRUE.equals(page.evaluate("() => window.__erpClipboardText !== undefined")),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        Object value = page.evaluate("() => window.__erpClipboardText");
        return value != null ? value.toString() : "";
    }

    // -------------------------------------------------------------------
    // Favourite products filter (CPMA-587)
    // -------------------------------------------------------------------

    public boolean isFavouritesOnlyButtonVisible() {
        Locator button = favouritesOnlyButton();
        return button.count() > 0 && button.first().isVisible();
    }

    /**
     * True when the «Лише обрані» toggle can be activated. The current UI disables it while no
     * favourite resources are configured.
     */
    public boolean isFavouritesOnlyButtonEnabled() {
        return favouritesOnlyButton().isEnabled();
    }

    public boolean isFavouritesOnlyPressed() {
        String pressed = favouritesOnlyButton().getAttribute("aria-pressed");
        return "true".equalsIgnoreCase(pressed);
    }

    public PlanExecutionPage clickFavouritesOnly() {
        boolean pressedBefore = isFavouritesOnlyPressed();
        favouritesOnlyButton().click();
        page.waitForCondition(
                () -> isFavouritesOnlyPressed() != pressedBefore,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isManageFavouritesButtonVisible() {
        Locator button = manageFavouritesButton();
        return button.count() > 0 && button.first().isVisible();
    }

    public String getManageFavouritesButtonText() {
        String text = manageFavouritesButton().innerText();
        return text != null ? text.trim().replaceAll("\\s+", " ") : "";
    }

    public PlanExecutionPage openManageFavouritesDialog() {
        return showManageFavouritesDialog().waitForManageDialogReady();
    }

    public PlanExecutionPage showManageFavouritesDialog() {
        manageFavouritesButton().click();
        manageFavouritesDialog().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Uses «Обрати все» / «Зняти все» for the resources currently visible under dialog filters. */
    public PlanExecutionPage clickManageDialogBulkAction(String action) {
        manageFavouritesDialog().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Керування обраним")).click();
        page.getByRole(AriaRole.MENUITEM,
                new Page.GetByRoleOptions().setName(action).setExact(true)).click();
        return this;
    }

    public String getManageDialogSaveButtonText() {
        return manageFavouritesDialog().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(Pattern.compile("^" + MANAGE_FAVOURITES_SAVE_PREFIX)))
                .innerText().trim();
    }

    /** Switches the resource-state filter between «Активні» and «Архівні». */
    public PlanExecutionPage selectManageDialogResourceState(String state) {
        Locator trigger = manageFavouritesDialog().getByRole(AriaRole.COMBOBOX)
                .filter(new Locator.FilterOptions().setHasText(Pattern.compile("Активні|Архівні")))
                .first();
        trigger.click();
        String expectedState = "Архівні".equals(state) ? "isActive=false" : "isActive=true";
        armManageDialogSpinnerObserver();
        page.waitForResponse(
                r -> r.url().contains("/resources/with-technological-map")
                        && r.url().contains(expectedState)
                        && "GET".equals(r.request().method()),
                () -> page.getByRole(AriaRole.OPTION,
                        new Page.GetByRoleOptions().setName(state).setExact(true)).click());
        return waitForManageDialogReload();
    }

    public PlanExecutionPage selectManageDialogCategory(String categoryName) {
        Locator categorySelect = manageFavouritesDialog().getByRole(AriaRole.COMBOBOX).first();
        categorySelect.click();
        page.waitForResponse(
                r -> r.url().contains("/resources/with-technological-map") && "GET".equals(r.request().method()),
                () -> page.getByRole(AriaRole.OPTION,
                        new Page.GetByRoleOptions().setName(categoryName).setExact(true)).click());
        return waitForManageDialogReady();
    }

    /**
     * Filters the manage-dialog resource table by name (placeholder «Фільтр за назвою») and waits
     * until a matching row is visible.
     *
     * <p>tk-ui debounces catalog reload by 250&nbsp;ms ({@code ManageFavoriteResourcesDialog});
     * a fixed short sleep after {@code fill()} is flaky on staging — wait for
     * {@code GET /resources/with-technological-map} then for the row.
     */
    public PlanExecutionPage filterManageDialogByName(String nameFragment) {
        Locator input = manageFavouritesDialog().getByPlaceholder("Фільтр за назвою");
        armManageDialogSpinnerObserver();
        page.waitForResponse(
                r -> r.url().contains("/resources/with-technological-map")
                        && "GET".equals(r.request().method()),
                () -> input.fill(nameFragment));
        waitForManageDialogReload();
        manageDialogProductRow(nameFragment).first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Clears the name filter and types {@code nameFragment} without waiting for a matching row. */
    public PlanExecutionPage typeManageDialogNameFilter(String nameFragment) {
        manageFavouritesDialog().getByPlaceholder("Фільтр за назвою").fill(nameFragment);
        return this;
    }

    /** Name filter variant for negative/archived searches where an empty result is a valid settled state. */
    public PlanExecutionPage filterManageDialogByNameAllowEmpty(String nameFragment) {
        Locator input = manageFavouritesDialog().getByPlaceholder("Фільтр за назвою");
        armManageDialogSpinnerObserver();
        page.waitForResponse(
                r -> r.url().contains("/resources/with-technological-map")
                        && "GET".equals(r.request().method()),
                () -> input.fill(nameFragment));
        return waitForManageDialogReload();
    }

    /** Filters by name and returns the catalog request URL for asserting name/isActive params. */
    public String filterManageDialogByNameAndCaptureRequestUrl(String nameFragment) {
        Locator input = manageFavouritesDialog().getByPlaceholder("Фільтр за назвою");
        String expectedName = "name=" + java.net.URLEncoder.encode(
                nameFragment, java.nio.charset.StandardCharsets.UTF_8).replace("+", "%20");
        armManageDialogSpinnerObserver();
        var response = page.waitForResponse(
                r -> r.url().contains("/resources/with-technological-map")
                        && r.url().contains(expectedName)
                        && "GET".equals(r.request().method()),
                () -> input.fill(nameFragment));
        waitForManageDialogReload();
        log.info("Manage favourites name-filter request: {}; response contains requested resource={}",
                response.url(), response.text().contains(nameFragment));
        return response.url();
    }

    /** Waits until a positive name-search result is committed to the popup table. */
    public PlanExecutionPage waitForManageDialogProduct(String productName) {
        manageDialogProductRow(productName).first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isManageFavouritesDialogVisible() {
        Locator dialog = manageFavouritesDialog();
        return dialog.count() > 0 && dialog.first().isVisible();
    }

    /** Waits until the manage-dialog loading spinner is gone and content has settled. */
    public PlanExecutionPage waitForManageDialogReady() {
        page.waitForCondition(() -> {
            Locator spinner = manageFavouritesDialog().locator("svg.animate-spin");
            boolean loading = spinner.count() > 0 && spinner.first().isVisible();
            if (loading) {
                return false;
            }
            return manageFavouritesDialog().locator("tbody tr").count() > 0
                    || manageFavouritesDialog().getByText("Немає записів").count() > 0;
        }, new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /**
     * Arms a DOM observer before a popup filter action so a fast loading cycle cannot be missed.
     * Waiting only after the catalog response is racy: React may still expose the previous rows or
     * empty state for one render while the spinner is about to mount.
     */
    private void armManageDialogSpinnerObserver() {
        page.evaluate("""
                () => {
                  window.__erpManageDialogSpinnerObserver?.disconnect();
                  window.__erpManageDialogSpinnerSeen = false;
                  const dialog = [...document.querySelectorAll('[role="dialog"]')]
                    .find(element => element.textContent?.includes('Керування обраними ресурсами'));
                  const probe = () => {
                    if (dialog?.querySelector('svg.animate-spin')) {
                      window.__erpManageDialogSpinnerSeen = true;
                    }
                  };
                  probe();
                  const observer = new MutationObserver(probe);
                  observer.observe(dialog ?? document.body, {
                    childList: true,
                    subtree: true,
                    attributes: true,
                    attributeFilter: ['class']
                  });
                  window.__erpManageDialogSpinnerObserver = observer;
                }
                """);
    }

    /** Waits for the observed spinner to appear and finish, then for the resulting table state. */
    private PlanExecutionPage waitForManageDialogReload() {
        page.waitForCondition(
                () -> Boolean.TRUE.equals(page.evaluate(
                        "() => window.__erpManageDialogSpinnerSeen === true")),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        manageFavouritesDialog().locator("svg.animate-spin").first().waitFor(
                new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(uiTimeoutMs()));
        page.evaluate("() => window.__erpManageDialogSpinnerObserver?.disconnect()");
        return waitForManageDialogReady();
    }

    /**
     * Toggles the in-dialog «Лише обрані» checkbox (distinct from the page-level filter button).
     * When checked, the dialog shows rows seeded from already-saved favourites (resourceInfo),
     * so existing favourites remain editable even if GET /resources/with-technological-map is empty.
     */
    public PlanExecutionPage setManageDialogOnlyFavourites(boolean onlyFavourites) {
        boolean checked = isManageDialogOnlyFavouritesChecked();
        if (checked != onlyFavourites) {
            // Click the label text — more reliable than the radix checkbox button itself.
            manageFavouritesDialog()
                    .locator("label")
                    .filter(new Locator.FilterOptions().setHasText("Лише обрані"))
                    .click();
        }
        page.waitForCondition(
                () -> isManageDialogOnlyFavouritesChecked() == onlyFavourites,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        if (onlyFavourites) {
            page.waitForCondition(
                    () -> manageFavouritesDialog().locator("tbody tr").count() > 0
                            || manageFavouritesDialog().getByText("Немає записів").count() > 0,
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        } else {
            waitForManageDialogReady();
        }
        return this;
    }

    public boolean isManageDialogOnlyFavouritesChecked() {
        Locator checkbox = manageDialogOnlyFavouritesCheckbox();
        String state = checkbox.getAttribute("data-state");
        if (state != null) {
            return "checked".equalsIgnoreCase(state);
        }
        return checkbox.isChecked();
    }

    /** True when the manage dialog lists a row whose name cell contains {@code productName}. */
    public boolean isProductListedInManageDialog(String productName) {
        return manageDialogProductRow(productName).count() > 0
                && manageDialogProductRow(productName).first().isVisible();
    }

    public List<String> getManageDialogProductNames() {
        return manageFavouritesDialog().locator("tbody tr td:first-child").allInnerTexts();
    }

    public boolean isProductFavouritedInManageDialog(String productName) {
        Locator row = manageDialogProductRow(productName).first();
        if (row.count() == 0) {
            return false;
        }
        Locator removeBtn = row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
                .setName("Прибрати з обраного"));
        return removeBtn.count() > 0 && removeBtn.first().isVisible();
    }

    public PlanExecutionPage toggleFavouriteInManageDialog(String productName) {
        manageDialogFavouriteStar(productName).first().click();
        return this;
    }

    public PlanExecutionPage saveManageFavouritesDialog() {
        Locator save = manageFavouritesDialog()
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
                        .setName(Pattern.compile("^" + MANAGE_FAVOURITES_SAVE_PREFIX)));
        page.waitForResponse(
                r -> r.url().contains("/api/v1/storages/")
                        && r.url().contains("/favourite-resources")
                        && "PUT".equals(r.request().method()),
                save::click);
        manageFavouritesDialog().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public PlanExecutionPage cancelManageFavouritesDialog() {
        manageFavouritesDialog()
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(MANAGE_FAVOURITES_CANCEL_TEXT))
                .click();
        manageFavouritesDialog().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    private Locator manageDialogOnlyFavouritesCheckbox() {
        return manageFavouritesDialog()
                .locator("label")
                .filter(new Locator.FilterOptions().setHasText("Лише обрані"))
                .locator("[role='checkbox'], button[role='checkbox'], input[type='checkbox']")
                .first();
    }

    private Locator manageDialogFavouriteStar(String productName) {
        return manageDialogProductRow(productName)
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
                        .setName(Pattern.compile("Прибрати з обраного|Додати в обране")));
    }

    public boolean isFavouritesEmptyStateVisible() {
        return page.getByTestId("plan-execution-empty").getByText("Нічого не знайдено",
                new Locator.GetByTextOptions().setExact(true)).isVisible() && isFavouritesOnlyPressed();
    }

    /**
     * Product rows on the «Виконання» tab, excluding the totals footer row
     * («Виготовлено за …»). Prefer this over {@link #getProductRowCount()} when asserting
     * favourites filtering — the footer stays rendered even for a filtered empty/partial list.
     */
    public int getNamedProductRowCount() {
        return executionTableRows()
                .filter(new Locator.FilterOptions().setHasNotText("Виготовлено за"))
                .count();
    }

    /** True when the «Розбір» block under the execution tab is rendered. */
    public boolean isDisassembleSectionVisible() {
        Locator toggle = disassembleToggle();
        return toggle.count() > 0 && toggle.first().isVisible();
    }

    /**
     * Day amount for the disassembled input resource in the «Розбір» table
     * (column «Розібрано за …»: {@code N шт ResourceName}).
     */
    public double getDisassembleDayInputAmount(String inputResourceName) {
        Locator row = disassembleTableRows()
                .filter(new Locator.FilterOptions().setHasText(inputResourceName))
                .first();
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        String text = row.locator("td").first().innerText();
        return parseLeadingNumber(text);
    }

    /**
     * Day amount for an output resource in the «Розбір» table
     * (column «Отримано за …»: {@code N unit ResourceName}).
     */
    public double getDisassembleDayOutputAmount(String outputResourceName) {
        Locator row = disassembleTableRows()
                .filter(new Locator.FilterOptions().setHasText(outputResourceName))
                .first();
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        Locator outputLine = row.locator("li")
                .filter(new Locator.FilterOptions().setHasText(outputResourceName))
                .first();
        String text = outputLine.innerText();
        return parseLeadingNumber(text);
    }

    public PlanExecutionPage waitForDisassembleSection() {
        Locator toggle = disassembleToggle();
        toggle.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        if (disassembleTableRows().count() == 0) {
            toggle.click();
        }
        page.waitForCondition(
                () -> disassembleTableRows().count() > 0,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    private Locator disassembleToggle() {
        return page.getByText(DISASSEMBLE_HEADING, new Page.GetByTextOptions().setExact(true))
                .locator("xpath=ancestor::button[1]")
                .first();
    }

    /**
     * Desktop «Розбір» {@code DataTable} is the first table after the collapsible toggle
     * (execution table is earlier in the DOM while the Виконання tab is active).
     */
    private Locator disassembleTableRows() {
        return disassembleToggle()
                .locator("xpath=following::table[1]")
                .locator("tbody tr");
    }

    private static double parseLeadingNumber(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalStateException("Cannot parse amount from empty text");
        }
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("([\\d.,]+)").matcher(text.trim());
        if (!matcher.find()) {
            throw new IllegalStateException("Cannot parse amount from: " + text);
        }
        return Double.parseDouble(matcher.group(1).replace(',', '.'));
    }

    private Locator favouritesOnlyButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(FAVOURITES_ONLY_BUTTON_TEXT));
    }

    private Locator manageFavouritesButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                .setName(Pattern.compile("^" + MANAGE_FAVOURITES_BUTTON_PREFIX)));
    }

    private Locator manageFavouritesDialog() {
        return page.getByRole(AriaRole.DIALOG)
                .filter(new Locator.FilterOptions().setHasText(MANAGE_FAVOURITES_DIALOG_TITLE));
    }

    private Locator manageDialogProductRow(String productName) {
        return manageFavouritesDialog().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(productName));
    }

    private Locator copyButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(COPY_BUTTON_TEXT));
    }

    private String cellText(String productName, int columnIndex) {
        Locator row = productRow(productName).first();
        Locator cell = row.locator("td").nth(columnIndex);
        String text = cell.innerText();
        return text != null ? text.trim().replaceAll("\\s+", " ") : "";
    }

    private int columnIndexByHeader(String headerText) {
        return columnIndexByHeader(executionTable(), headerText);
    }

    /** Supports both the former two-row table and the redesigned single-row table. */
    private int columnIndexByHeader(Locator table, String headerText) {
        Locator headers = table.locator("thead tr").last().locator("th");
        int count = headers.count();
        int offset = headers.filter(new Locator.FilterOptions().setHasText("Продукт")).count() > 0 ? 0 : 1;
        for (int i = 0; i < count; i++) {
            String text = headers.nth(i).innerText();
            if (text != null && headerText.equals(text.trim().replaceAll("\\s+", " "))) {
                return i + offset;
            }
        }
        throw new IllegalStateException(
                "Column «" + headerText + "» not found in the plan execution table header. Present: "
                        + headers.allInnerTexts());
    }

    private Locator productRow(String productName) {
        return executionTableRows()
                .filter(new Locator.FilterOptions().setHasText(productName));
    }

    private Locator outOfPlanToggle() {
        return page.getByText(OUT_OF_PLAN_TEXT, new Page.GetByTextOptions().setExact(true))
                .locator("xpath=ancestor::button[1]")
                .first();
    }

    private Locator outOfPlanTable() {
        return outOfPlanToggle().locator("xpath=following::table[1]");
    }

    /**
     * Rows of the "Виконання" tab's execution table. The page also renders an unrelated
     * "Розбір" (disassembly) {@code DataTable} below the tabs, so row lookups must be scoped to
     * the execution table specifically — otherwise a settled/populated disassembly table could be
     * mistaken for the execution table having finished loading. The execution table is always the
     * first {@code <table>} in the DOM while the default "Виконання" tab is active (Radix Tabs
     * only mounts the active tab's content).
     */
    private Locator executionTableRows() {
        return executionTable().locator("tbody tr");
    }

    private Locator executionTable() {
        return page.locator("table").first();
    }

    private Locator summaryStatItem(String label) {
        return page.getByText(label, new Page.GetByTextOptions().setExact(true))
                .locator("xpath=..")
                .first();
    }

    public record ExportDownloadResult(String suggestedFilename, long sizeBytes, Path path) {}
}
