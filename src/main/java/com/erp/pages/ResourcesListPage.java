package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Page Object for the Resources dictionary page.
 * URL: /resources
 */
@Slf4j
public class ResourcesListPage extends BasePage {

    private static final String PATH = "/resources";
    private static final String SEARCH_PLACEHOLDER = "Пошук по назві...";
    private static final String PROPERTIES_BUTTON = "Властивості";
    private static final String PROPERTY_VALUE_PLACEHOLDER = "Виберіть значення";
    private static final String NEW_RESOURCE_BUTTON = "Новий ресурс";
    private static final String LOADING_TEXT = "Завантаження...";
    private static final String EMPTY_STATE_TEXT = "Ресурсів не знайдено";
    private static final String NAME_COLUMN_HEADER = "Назва";
    private static final Pattern WHITESPACE = Pattern.compile("\\s+");

    public ResourcesListPage(Page page) {
        super(page);
    }

    public ResourcesListPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + PATH, "Словник ресурсів (/resources)");
        return waitForLoaded();
    }

    public ResourcesListPage open(long storageId) {
        String url = ConfigProvider.getBaseUrl() + PATH;
        log.info("Opening Resources page for storageId={}: {}", storageId, url);
        navigateTo(url, "Словник ресурсів (/resources)");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.evaluate("localStorage.setItem('selectedStorageId', '" + storageId + "');");
        page.reload();
        return waitForLoaded();
    }

    public ResourcesListPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE,
                    new Page.WaitForLoadStateOptions().setTimeout(uiTimeoutMs()));
        } catch (Exception e) {
            log.debug("NETWORKIDLE not reached — proceeding: {}", e.getMessage());
        }

        Locator ready = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(NEW_RESOURCE_BUTTON))
                .or(page.getByPlaceholder(SEARCH_PLACEHOLDER))
                .or(page.getByText(EMPTY_STATE_TEXT));
        ready.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        waitForLoadingFinished();
        return this;
    }

    public ResourcesListPage searchByName(String text) {
        Locator input = page.getByPlaceholder(SEARCH_PLACEHOLDER);
        input.click();
        input.fill(text);
        waitForLoadingFinished();
        return this;
    }

    public ResourcesListPage searchAndWait(String text) {
        return searchAndWait(text, null);
    }

    public ResourcesListPage searchAndWait(String text, Long storageId) {
        var response = page.waitForResponse(candidate -> isResourceListResponse(candidate)
                        && hasQueryParameter(candidate.url(), "name=" + text)
                        && (storageId == null || hasQueryParameter(candidate.url(), "storageId=" + storageId)),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> page.getByPlaceholder(SEARCH_PLACEHOLDER).fill(text));
        if (!response.ok()) {
            throw new IllegalStateException("Resource search returned HTTP " + response.status() + ": " + response.url());
        }
        waitForLoadingFinished();
        return this;
    }

    /** UI cycle: ASC -> DESC -> default name sort. Returns the actual server response. */
    public com.microsoft.playwright.Response clickModifiedSort(String direction) {
        var response = page.waitForResponse(candidate -> {
                    if (!isResourceListResponse(candidate)) return false;
                    String url = decodedUrl(candidate);
                    return direction == null ? !url.contains("sort=")
                            : url.contains("sort=updated_at," + direction);
                }, new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Змінено").setExact(true)).click());
        waitForLoadingFinished();
        return response;
    }

    public List<String> getVisibleModifiedValues() {
        Locator headers = page.locator("table thead th");
        for (int i = 0; i < headers.count(); i++) {
            if ("Змінено".equals(headers.nth(i).innerText().trim())) {
                return page.locator("table tbody tr td:nth-child(" + (i + 1) + ")").allTextContents()
                        .stream().map(String::trim).toList();
            }
        }
        throw new IllegalStateException("Колонку Змінено не знайдено");
    }

    private static boolean isResourceListResponse(com.microsoft.playwright.Response response) {
        return response.url().contains("/api/v1/resources?")
                && "GET".equalsIgnoreCase(response.request().method());
    }

    private static String decodedUrl(com.microsoft.playwright.Response response) {
        return URLDecoder.decode(response.url(), StandardCharsets.UTF_8);
    }

    private static boolean hasQueryParameter(String url, String parameter) {
        String query = URI.create(url).getRawQuery();
        return query != null && Arrays.stream(query.split("&"))
                .map(pair -> URLDecoder.decode(pair, StandardCharsets.UTF_8))
                .anyMatch(parameter::equals);
    }

    public boolean isPropertyFilterVisible() {
        return propertyFilterButton().isVisible();
    }

    public ResourcesListPage selectPropertyValue(String propertyName, String propertyValue) {
        propertyFilterButton().click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                        .setName(propertyName)
                        .setExact(true))
                .click();

        Locator valueSelect = page.locator("button[role='combobox']")
                .filter(new Locator.FilterOptions().setHasText(PROPERTY_VALUE_PLACEHOLDER))
                .last();
        valueSelect.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        valueSelect.click();

        Locator option = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions()
                .setName(propertyValue)
                .setExact(true));
        option.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        page.waitForResponse(
                response -> response.url().contains("/api/v1/resources?")
                        && "GET".equalsIgnoreCase(response.request().method())
                        && response.url().contains("propertyValues="),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                option::click);
        waitForLoadingFinished();
        return this;
    }

    public List<String> getVisibleResourceNames() {
        List<?> names = (List<?>) page.locator("table").evaluateAll("""
                (tables, nameHeader) => tables.flatMap(table => {
                    const headers = Array.from(table.querySelectorAll('thead th'));
                    const index = headers.findIndex(header => header.innerText.trim() === nameHeader);
                    const nameColumn = index < 0 ? 2 : index + 1;
                    return Array.from(table.querySelectorAll(`tbody tr td:nth-child(${nameColumn})`), cell =>
                        Array.from(cell.childNodes)
                            .filter(node => node.nodeType === Node.TEXT_NODE
                                || (node.nodeType === Node.ELEMENT_NODE
                                    && node.matches('mark, [data-testid$="-reconciliations"]')))
                            .map(node => node.textContent).join(''));
                })
                """, NAME_COLUMN_HEADER);
        return names.stream()
                .map(String.class::cast)
                .filter(name -> !name.isBlank())
                .map(ResourcesListPage::normalizeName)
                .toList();
    }

    public boolean isResourceVisible(String resourceName) {
        String normalized = normalizeName(resourceName);
        return getVisibleResourceNames().stream()
                .anyMatch(name -> name.equals(normalized) || name.contains(normalized));
    }

    public boolean isEmptyStateVisible() {
        return page.getByText(EMPTY_STATE_TEXT).isVisible();
    }

    public boolean isResourceRowVisible(String resourceName) {
        return page.locator("table tbody tr")
                .filter(new Locator.FilterOptions().setHasText(resourceName)).count() > 0;
    }

    public Locator resourceRow(String name) {
        return page.locator("table tbody tr").filter(new Locator.FilterOptions()
                .setHas(page.getByText(name, new Page.GetByTextOptions().setExact(true))));
    }

    public Locator invoiceNamesTrigger(long resourceId) {
        return page.getByTestId("resources-row-" + resourceId + "-reconciliations");
    }

    public Locator invoiceMatch(long resourceId) {
        return page.getByTestId("resources-row-" + resourceId + "-invoice-match");
    }

    public Locator invoiceNamesTooltip(long resourceId) {
        invoiceNamesTrigger(resourceId).hover();
        Locator tooltip = page.getByRole(AriaRole.TOOLTIP);
        tooltip.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return tooltip;
    }

    public ResourcesListPage openResourceCard(long resourceId) {
        page.locator("a[href='/resources/update/" + resourceId + "']").click();
        new ResourceEditPage(page).waitForLoaded();
        return this;
    }

    public boolean isManualBatchAccounting(String resourceName) {
        return "checked".equals(batchAccountingSwitch(resourceName).getAttribute("data-state"));
    }

    public Locator manualBatchSwitch(long resourceId) {
        return page.getByTestId("resources-row-" + resourceId + "-batch-selection");
    }

    public Locator batchScopeDialog() {
        return page.getByRole(AriaRole.DIALOG);
    }

    public com.microsoft.playwright.Response confirmBatchScope(long locationId, long resourceId) {
        String path = ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT.getPath(locationId, resourceId);
        return page.waitForResponse(response -> response.url().endsWith(path) && response.request().method().equals("PUT"),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> batchScopeDialog().getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName("Застосувати").setExact(true)).click());
    }

    public ResourcesListPage setManualBatchAccounting(String resourceName, boolean enabled) {
        Locator toggle = batchAccountingSwitch(resourceName);
        if (isManualBatchAccounting(resourceName) != enabled) {
            page.waitForResponse(response -> response.url().contains("/batch-selection-resources/")
                            && "PUT".equalsIgnoreCase(response.request().method()),
                    new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()), toggle::click);
            page.waitForCondition(() -> isManualBatchAccounting(resourceName) == enabled,
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        }
        return this;
    }

    public ResourcesListPage selectBatchAccountingFilter(String option) {
        page.locator("button[data-slot='select-trigger']")
                .filter(new Locator.FilterOptions().setHasText(
                        Pattern.compile("Усі способи обліку|Обліковувати попартійно|Не попартійно")))
                .click();
        Locator selected = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option));
        page.waitForResponse(response -> response.url().contains("/api/v1/resources?")
                        && "GET".equalsIgnoreCase(response.request().method()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()), selected::click);
        waitForLoadingFinished();
        return this;
    }

    private Locator batchAccountingSwitch(String resourceName) {
        return page.locator("table tbody tr")
                .filter(new Locator.FilterOptions().setHasText(resourceName))
                .locator("button[role='switch']").first();
    }

    private Locator propertyFilterButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                .setName(PROPERTIES_BUTTON)
                .setExact(true));
    }

    private void waitForLoadingFinished() {
        Locator loading = page.getByText(LOADING_TEXT);
        if (loading.count() > 0 && loading.first().isVisible()) {
            loading.first().waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.HIDDEN)
                    .setTimeout(uiTimeoutMs()));
        }
    }

    private static String normalizeName(String value) {
        return WHITESPACE.matcher(value.trim()).replaceAll(" ");
    }
}
