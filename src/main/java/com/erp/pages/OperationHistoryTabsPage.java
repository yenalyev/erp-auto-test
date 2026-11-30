package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

/** Tab-specific contract; deliberately does not depend on the legacy two-table page. */
public class OperationHistoryTabsPage extends BasePage {
    public static final String RESOURCES = "Ресурси";
    public static final String EQUIPMENT = "Обладнання";

    public OperationHistoryTabsPage(Page page) {
        super(page);
    }

    public OperationHistoryTabsPage open() {
        LocalDate today = LocalDate.now();
        return open(today, today.plusDays(1));
    }

    public OperationHistoryTabsPage open(LocalDate start, LocalDate end) {
        navigateTo(ConfigProvider.getBaseUrl() + "/history?startDate=" + start + "&endDate=" + end,
                "Історія операцій — таби");
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions()
                .setName("Історія операцій").setExact(true)).waitFor();
        return this;
    }

    public Locator tab(String name) {
        return page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(name).setExact(true));
    }

    public Locator activePanel() {
        return page.locator("[role='tabpanel']:visible");
    }

    public Locator resourceTable() {
        return page.locator("table:visible").filter(new Locator.FilterOptions()
                .setHas(page.locator("thead th").filter(new Locator.FilterOptions()
                        .setHasText(java.util.regex.Pattern.compile("^Ресурс$")))));
    }

    public Locator equipmentTable() {
        return activePanel().locator("table:visible")
                .filter(new Locator.FilterOptions().setHas(tableHeader(Pattern.compile("^Обладнання$"))))
                .filter(new Locator.FilterOptions().setHas(tableHeader(Pattern.compile("^Операція$"))));
    }

    private Locator tableHeader(Pattern text) {
        return page.locator("thead th").filter(new Locator.FilterOptions().setHasText(text));
    }

    public OperationHistoryTabsPage waitForEquipmentHistory() {
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(tab(EQUIPMENT))
                .hasAttribute("aria-selected", "true");
        equipmentTable().or(emptyMessage().and(page.locator(":visible"))).first().waitFor();
        return this;
    }

    public Locator resourceRow(String name) {
        return resourceTable().locator("tbody tr").filter(new Locator.FilterOptions().setHasText(name));
    }

    public Locator resourceCell(Locator row, String column) {
        List<String> headers = resourceTable().locator("thead th").allInnerTexts().stream()
                .map(String::strip).toList();
        int index = headers.indexOf(column);
        if (index < 0) {
            throw new AssertionError("Resource history column '" + column + "' is missing: " + headers);
        }
        return row.locator("td").nth(index);
    }

    public Locator equipmentRow(String name) {
        return equipmentTable().locator("tbody tr").filter(new Locator.FilterOptions().setHasText(name));
    }

    public Locator visibleCardTitles() {
        return page.locator("[data-slot='card-title']:visible");
    }

    public Locator summaryCard(String title) {
        return activePanel().locator("[data-slot='card']:visible").filter(new Locator.FilterOptions()
                .setHas(page.getByText(title, new Page.GetByTextOptions().setExact(true))
                        .and(page.locator("[data-slot='card-title']"))));
    }

    public Locator search() {
        return page.getByPlaceholder("Пошук по назві...", new Page.GetByPlaceholderOptions().setExact(true));
    }

    public OperationHistoryTabsPage select(String name) {
        tab(name).click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(tab(name))
                .hasAttribute("aria-selected", "true");
        return this;
    }

    public List<String> resourceRows() {
        return resourceTable().locator("tbody tr").allTextContents();
    }

    public List<String> equipmentRows() {
        return equipmentTable().locator("tbody tr").allTextContents();
    }

    public Locator emptyMessage() {
        return activePanel().getByText("Немає даних за вибраний період",
                new Locator.GetByTextOptions().setExact(true));
    }
}
