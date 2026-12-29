package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Admin page for inventory requests, open processes and completed history. */
public class InventoryProcessesPage extends BasePage {

    public InventoryProcessesPage(Page page) {
        super(page);
    }

    public InventoryProcessesPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + "/inventory-processes", "Інвентаризація");
        return waitForLoaded();
    }

    public InventoryProcessesPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        requestedTab().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public String requestedTabText() {
        return requestedTab().innerText().trim();
    }

    /** For an isolated branch that fits on one page, wait until React replaces the previous scope's rows. */
    public InventoryProcessesPage waitForRequestedRowCount(int count) {
        assertThat(page.locator("tr[data-testid^='inventory-process-row-']")).hasCount(count,
                new com.microsoft.playwright.assertions.LocatorAssertions.HasCountOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Collect the actual rendered pages, preserving ids and visible row contents. */
    public java.util.Map<Long, String> allRequestedRows() {
        java.util.Map<Long, String> result = new java.util.LinkedHashMap<>();
        page.getByRole(AriaRole.TABLE).waitFor();
        Locator first = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Сторінка 1").setExact(true));
        if (first.isVisible() && !"page".equals(first.getAttribute("aria-current"))) {
            page.waitForResponse(this::isProcessListResponse, first::click);
        }
        for (int index = 0; index < 10000; index++) {
            Locator next = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Наступна сторінка").setExact(true));
            page.getByRole(AriaRole.TABLE).waitFor(); // ServerTable removes the table while fetching.
            Locator rows = page.locator("tr[data-testid^='inventory-process-row-']");
            for (Locator row : rows.all()) {
                long id = Long.parseLong(row.getAttribute("data-testid").replace("inventory-process-row-", ""));
                if (result.put(id, row.innerText()) != null) {
                    throw new AssertionError("Duplicate process across UI pages: " + id);
                }
            }
            if (!next.isVisible() || !next.isEnabled()) return result;
            page.waitForResponse(this::isProcessListResponse, next::click);
        }
        throw new AssertionError("UI inventory pagination did not terminate");
    }

    private boolean isProcessListResponse(com.microsoft.playwright.Response response) {
        return response.url().contains("/storages/inventory/processes?")
                && response.request().method().equals("GET") && response.status() == 200;
    }

    public String openTabText() {
        return page.getByTestId("inventory-processes-tab-open").innerText().trim();
    }

    public String closedTabText() {
        return page.getByTestId("inventory-processes-tab-closed").innerText().trim();
    }

    public boolean isRequestRowVisible(long processId) {
        Locator row = page.getByTestId("inventory-process-row-" + processId);
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return row.isVisible();
    }

    public String processRowText(long processId) {
        Locator row = page.getByTestId("inventory-process-row-" + processId);
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return row.innerText();
    }

    public InventoryProcessesPage showClosed() {
        page.getByTestId("inventory-processes-tab-closed").click();
        return this;
    }

    public String resultCellText(long processId) {
        return processCell(processId, "Розбіжності").innerText();
    }

    public String completionCellText(long processId) {
        return processCell(processId, "Проведено").innerText();
    }

    public Locator openHistory(long processId) {
        page.getByTestId("inventory-process-row-" + processId).getByRole(AriaRole.CELL).first().click();
        Locator history = page.getByTestId("inventory-process-details-history");
        assertThat(history).isVisible();
        return history;
    }

    public void expectRequestComment(long processId, String comment) {
        assertThat(processCell(processId, "Запит створено").getByText(
                comment, new Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    public String resolutionCellText(long processId) {
        return processCell(processId, "Закрито").innerText();
    }

    public Locator compactHistory(long processId) {
        return page.getByTestId("inventory-process-row-" + processId + "-history");
    }

    public void expectRequestedActions(long processId) {
        assertThat(page.getByTestId("inventory-process-row-" + processId + "-open")).isEnabled();
        page.getByTestId("inventory-process-row-" + processId + "-menu").click();
        assertThat(page.getByTestId("inventory-process-row-" + processId + "-reject")).isVisible();
        page.keyboard().press("Escape");
    }

    private Locator processCell(long processId, String header) {
        Locator row = page.getByTestId("inventory-process-row-" + processId);
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        Locator table = row.locator("xpath=ancestor::table");
        int column = table.locator("thead th").allInnerTexts().stream()
                .map(String::trim).toList().indexOf(header);
        if (column < 0) {
            throw new AssertionError("Inventory history column not found: " + header);
        }
        return row.locator("td").nth(column);
    }

    public InventoryProcessesPage approve(long processId, String comment) {
        page.getByTestId("inventory-process-row-" + processId + "-open").click();
        page.getByTestId("inventory-process-open-comment").fill(comment);
        page.waitForResponse(
                response -> response.url().contains("/storages/inventory")
                        && "PUT".equals(response.request().method())
                        && response.status() >= 200
                        && response.status() < 300,
                () -> page.getByTestId("inventory-process-open-submit").click());
        return this;
    }

    public InventoryProcessesPage reject(long processId, String explanation) {
        page.getByTestId("inventory-process-row-" + processId + "-menu").click();
        page.getByTestId("inventory-process-row-" + processId + "-reject").click();
        page.getByTestId("inventory-process-reject-comment").fill(explanation);
        page.waitForResponse(
                response -> response.url().contains("/storages/inventory")
                        && "DELETE".equals(response.request().method())
                        && response.status() >= 200
                        && response.status() < 300,
                () -> page.getByTestId("inventory-process-reject-submit").click());
        return this;
    }

    private Locator requestedTab() {
        return page.getByTestId("inventory-processes-tab-requested");
    }

    public InventoryProcessesPage showRequested() {
        requestedTab().click();
        return this;
    }

    public Locator revertAction(long processId) {
        return page.getByTestId("inventory-process-row-" + processId + "-revert");
    }

    public InventoryProcessesPage openRevert(long processId) {
        revertAction(processId).click();
        return this;
    }

    public InventoryProcessesPage revertComment(String comment) {
        page.getByTestId("inventory-process-revert-comment").fill(comment);
        return this;
    }

    public com.microsoft.playwright.Response confirmRevert() {
        return page.waitForResponse(r -> r.url().endsWith("/revert") && r.request().method().equals("POST"),
                () -> page.getByTestId("inventory-process-revert-submit").click());
    }

    public InventoryProcessesPage dismissRevert() {
        page.getByTestId("inventory-process-revert-cancel").click();
        return this;
    }
}
