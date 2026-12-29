package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import lombok.extern.slf4j.Slf4j;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Page Object for resource tracking journal.
 * URL: /resources-viewer/relocation
 */
@Slf4j
public class ResourceRelocationViewerPage extends BasePage {

    private static final String PATH = "/resources-viewer/relocation";
    private static final String PAGE_TITLE = "Відстеження ресурсів";
    private static final String CATEGORY_LABEL = "Категорії";
    private static final String RECEIVER_FILTER_LABEL = "Отримувачі";
    private static final String RESOURCE_FILTER_LABEL = "Ресурси для відстеження";
    private static final String CLEAR_BUTTON_TEXT = "Очистити";
    private static final String SEARCH_PLACEHOLDER = "Пошук...";
    private static final String EXPORT_BUTTON_TEXT = "Експорт в Excel";
    private static final String AUTOCOMPLETE_OPTION_SELECTOR = "[cmdk-item], [role='option']";

    private com.microsoft.playwright.Response receiverTreeResponse;

    public ResourceRelocationViewerPage(Page page) {
        super(page);
        page.onRequest(request -> {
            if (request.url().contains(ApiEndpointDefinition.RESOURCE_VIEWER_RECEIVERS_GET.getPath())) {
                receiverTreeResponse = null;
            }
        });
        page.onResponse(response -> {
            if (response.url().contains(ApiEndpointDefinition.RESOURCE_VIEWER_RECEIVERS_GET.getPath())) {
                receiverTreeResponse = response;
            }
        });
    }

    public ResourceRelocationViewerPage open() {
        String url = ConfigProvider.getBaseUrl() + PATH;
        navigateTo(url, "Відстеження ресурсів (/resources-viewer/relocation)");
        return waitForLoaded();
    }

    public ResourceRelocationViewerPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_TITLE))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        // Searching before receiver data arrives leaves the matching branch collapsed:
        // the tree computes expanded ancestors when the search text changes.
        page.waitForCondition(() -> receiverTreeResponse != null,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        receiverTreeResponse.finished();
        if (receiverTreeResponse.status() != 200) {
            throw new IllegalStateException("Receiver tree returned HTTP " + receiverTreeResponse.status());
        }
        log.info("Resource relocation viewer loaded — url: {}", page.url());
        return this;
    }

    public boolean isLoaded() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_TITLE)).isVisible();
    }

    public ResourceRelocationViewerPage openInvoiceSearch() {
        page.getByTestId("resource-viewer-invoice-search-open").click();
        page.getByTestId("resource-viewer-invoice-search-input").waitFor();
        return this;
    }

    public ResourceRelocationViewerPage addInvoice(String number) {
        page.getByTestId("resource-viewer-invoice-search-input").fill(number);
        page.waitForResponse(r -> r.url().contains(ApiEndpointDefinition.RESOURCE_VIEWER_INVOICES_GET.getPath())
                        && r.status() == 200,
                () -> page.getByTestId("resource-viewer-invoice-search-add").click());
        return this;
    }

    public ResourceRelocationViewerPage removeInvoice(String number) {
        page.getByTestId("resource-viewer-invoice-search-row-" + number + "-remove").click();
        return this;
    }

    public boolean canApplyInvoices() {
        return page.getByTestId("resource-viewer-invoice-search-submit").isEnabled();
    }

    public boolean hasMissingInvoice(String number) {
        return page.getByTestId("resource-viewer-invoice-search-row-" + number)
                .getByText("Накладну не знайдено", new Locator.GetByTextOptions().setExact(true)).isVisible();
    }

    public int invoiceRowCount(String number) {
        return page.getByTestId("resource-viewer-invoice-search-row-" + number).count();
    }

    public ResourceRelocationViewerPage applyInvoices() {
        page.waitForResponse(r -> r.url().contains(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET.getPath())
                        && r.status() == 200,
                () -> page.getByTestId("resource-viewer-invoice-search-submit").click());
        return this;
    }

    public ResourceRelocationViewerPage resetInvoices() {
        page.getByTestId("resource-viewer-invoice-search-reset").click();
        page.getByTestId("resource-viewer-invoice-search-reset").waitFor(
                new Locator.WaitForOptions().setState(com.microsoft.playwright.options.WaitForSelectorState.HIDDEN));
        return this;
    }

    public boolean areSearchControlsVisible() {
        return categoryFilterTrigger().isVisible()
                && resourceAutocompleteTrigger().isVisible()
                && page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Шукати")).isVisible();
    }

    public boolean isJournalAreaVisible() {
        return page.locator("table").count() > 0 || page.getByTestId("resource-viewer-empty").count() > 0;
    }

    public ResourceRelocationViewerPage clearFilters() {
        Locator clearButton = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(CLEAR_BUTTON_TEXT));
        page.waitForResponse(response -> response.url().contains("/resources-viewer/relocations")
                && response.status() == 200, clearButton::click);
        return this;
    }

    public ResourceRelocationViewerPage selectResource(String resourceName) {
        resourceAutocompleteTrigger().click();
        Locator searchInput = page.getByPlaceholder(SEARCH_PLACEHOLDER).last();
        String searchToken = extractSearchPrefix(resourceName);
        searchResourceOptions(searchInput, searchToken);
        popoverOptions()
                .filter(new Locator.FilterOptions().setHasText(resourceName))
                .first()
                .click();
        page.keyboard().press("Escape");
        return this;
    }

    public ResourceRelocationViewerPage selectReceiver(String receiverName) {
        receiverAutocompleteTrigger().click();
        page.getByPlaceholder(SEARCH_PLACEHOLDER).last().fill(receiverName);
        receiverTreeNode(receiverName).click();
        page.keyboard().press("Escape");
        return this;
    }

    public List<String> receiverRootNames() {
        receiverAutocompleteTrigger().click();
        receiverTreeNode("ПМ 414").waitFor();
        List<String> names = List.of("ПМ 414", "СБС без ПМ 414", "Інші").stream()
                .filter(name -> receiverTreeNode(name).isVisible()).toList();
        page.keyboard().press("Escape");
        return names;
    }

    public ResourceRelocationViewerPage resetReceivers() {
        receiverAutocompleteTrigger().click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Скинути").setExact(true)).click();
        page.keyboard().press("Escape");
        return this;
    }

    public ResourceRelocationViewerPage returnExcludedReceiver(String name) {
        receiverAutocompleteTrigger().click();
        page.getByText("без " + name, new Page.GetByTextOptions().setExact(true))
                .locator("..").getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName("Повернути")).click();
        page.keyboard().press("Escape");
        return this;
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> savedFilters() {
        return (Map<String, Object>) page.evaluate(
                "() => JSON.parse(localStorage.getItem('resourceRelocationFilters'))");
    }

    private Locator receiverTreeNode(String name) {
        // Expandable nodes also announce the disclosure action in their accessible name.
        Locator label = page.locator("span.truncate").and(page.getByText(name,
                new Page.GetByTextOptions().setExact(true)));
        return page.locator("[data-radix-popper-content-wrapper] button[type='button']")
                .filter(new Locator.FilterOptions().setHas(label));
    }

    public ResourceRelocationViewerPage restoreReceiverOnlyFilter(Long receiverId, String receiverName) {
        Map<String, Object> filters = new HashMap<>();
        filters.put("selectedCategories", List.of());
        filters.put("selectedResources", List.of());
        filters.put("selectedReceivers", List.of(receiverId.intValue()));
        filters.put("excludedReceivers", List.of());
        filters.put("groupByLowestComponents", true);
        page.evaluate(
                "filters => localStorage.setItem('resourceRelocationFilters', JSON.stringify(filters))",
                filters);
        page.reload();
        return waitForLoaded();
    }

    public ResourceRelocationViewerPage restoreResourceOnlyFilter(Long resourceId, String resourceName) {
        Map<String, Object> filters = new HashMap<>();
        filters.put("selectedCategories", List.of());
        filters.put("selectedResources", List.of(Map.of(
                "id", resourceId.intValue(), "name", resourceName)));
        filters.put("selectedReceivers", List.of());
        filters.put("excludedReceivers", List.of());
        filters.put("groupByLowestComponents", true);
        page.evaluate(
                "filters => localStorage.setItem('resourceRelocationFilters', JSON.stringify(filters))",
                filters);
        page.reload();
        return waitForLoaded();
    }

    public boolean isLowestComponentGroupingEnabled() {
        return !groupByLowestComponentsCheckbox().isDisabled();
    }

    public boolean isLowestComponentGroupingChecked() {
        return groupByLowestComponentsCheckbox().isChecked();
    }

    public ResourceRelocationViewerPage setLowestComponentGrouping(boolean enabled) {
        Locator checkbox = groupByLowestComponentsCheckbox();
        if (enabled != checkbox.isChecked()) {
            checkbox.setChecked(enabled);
        }
        return this;
    }

    public ResourceRelocationViewerPage restoreCategoryFilter(
            Long categoryId,
            Long receiverId,
            String receiverName) {
        return restoreTrackingFilters(
                List.of(categoryId.intValue()),
                List.of(),
                receiverId,
                receiverName);
    }

    public ResourceRelocationViewerPage restoreResourceFilters(
            Map<Long, String> resources,
            Long receiverId,
            String receiverName) {
        List<Map<String, Object>> selectedResources = resources.entrySet().stream()
                .map(entry -> Map.<String, Object>of(
                        "id", entry.getKey().intValue(),
                        "name", entry.getValue()))
                .toList();
        return restoreTrackingFilters(
                List.of(),
                selectedResources,
                receiverId,
                receiverName);
    }

    public ResourceRelocationViewerPage search() {
        page.waitForResponse(
                response -> response.url().contains("/resources-viewer/relocations")
                        && response.status() == 200,
                () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Шукати"))
                        .click());
        return this;
    }

    public boolean isSummaryCardVisible() {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Сумарно переміщено")).isVisible();
    }

    public Double summaryAmountForResource(String resourceName) {
        Locator row = page.locator("div.flex.items-baseline.justify-between")
                .filter(new Locator.FilterOptions().setHasText(resourceName))
                .first();
        if (row.count() == 0 || !row.isVisible()) {
            return null;
        }
        String text = row.locator("span.font-semibold").innerText().trim();
        String number = text.replace('\u00a0', ' ').replace(" ", "").replace(',', '.');
        number = number.replaceAll("[^0-9.]", "");
        if (number.isBlank()) {
            return null;
        }
        return Double.parseDouble(number);
    }

    public boolean tableContainsText(String text) {
        return page.getByText(text, new Page.GetByTextOptions().setExact(false)).count() > 0;
    }

    public int journalRowCountContaining(String text) {
        return journalRows().filter(new Locator.FilterOptions().setHasText(text)).count();
    }

    public ResourceRelocationViewerPage waitForJournalRowCount(String text, int expectedCount) {
        page.waitForCondition(
                () -> journalRowCountContaining(text) == expectedCount,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean journalRowContainsAll(String anchorText, String... expectedTexts) {
        Locator row = journalRows()
                .filter(new Locator.FilterOptions().setHasText(anchorText))
                .first();
        if (row.count() == 0 || !row.isVisible()) {
            return false;
        }
        String rowText = row.innerText();
        for (String expectedText : expectedTexts) {
            if (!rowText.contains(expectedText)) {
                return false;
            }
        }
        return true;
    }

    public boolean journalRowHasGroupedMark(String anchorText) {
        return groupedMarkCountInRows(anchorText) > 0;
    }

    public int groupedMarkCountInRows(String anchorText) {
        Locator rows = journalRows().filter(new Locator.FilterOptions().setHasText(anchorText));
        int marks = 0;
        for (int i = 0; i < rows.count(); i++) {
            marks += rows.nth(i)
                    .getByText("Згруповано", new Locator.GetByTextOptions().setExact(true))
                    .count();
        }
        return marks;
    }

    public ExportDownloadResult exportCurrentResult() {
        Locator exportButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(EXPORT_BUTTON_TEXT));
        Download download = page.waitForDownload(exportButton::click);
        Path path = download.path();
        long sizeBytes = path.toFile().length();
        return new ExportDownloadResult(download.suggestedFilename(), sizeBytes, path);
    }

    public ResourceRelocationViewerPage selectCategory(String categoryName) {
        Locator input = page.getByTestId("category-multi-select-input");
        input.click();
        input.fill(categoryName);
        page.locator("[data-testid^='category-multi-select-item-']")
                .filter(new Locator.FilterOptions().setHas(
                        page.getByText(categoryName, new Page.GetByTextOptions().setExact(true))))
                .click();
        input.press("Escape");
        categoryFilterTrigger().getByText(categoryName, new Locator.GetByTextOptions().setExact(true))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public List<String> searchResourcesAndCollectOptionNames(String searchToken) {
        resourceAutocompleteTrigger().click();
        Locator searchInput = page.getByPlaceholder(SEARCH_PLACEHOLDER).last();
        searchResourceOptions(searchInput, searchToken);
        return readAutocompleteOptionNames();
    }

    public boolean isResourceOptionVisible(String resourceName) {
        return searchResourcesAndCollectOptionNames(extractSearchPrefix(resourceName)).stream()
                .anyMatch(option -> option.contains(resourceName.trim()));
    }

    public ResourceRelocationViewerPage closeResourceAutocomplete() {
        page.keyboard().press("Escape");
        return this;
    }

    private void searchResourceOptions(Locator searchInput, String searchToken) {
        // Force a new query even when reopening the picker with the same search text.
        searchInput.fill("");
        page.getByText("Введіть мінімум 2 символи", new Page.GetByTextOptions().setExact(true)).waitFor();
        var response = page.waitForResponse(r -> r.url().contains(ApiEndpointDefinition.RESOURCE_AUTOCOMPLETE.getPath())
                        && r.status() == 200,
                () -> searchInput.fill(searchToken));
        response.finished();
        try {
            int expectedOptions = new ObjectMapper().readTree(response.text()).size();
            page.waitForCondition(() -> popoverOptions().count() == expectedOptions,
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        } catch (java.io.IOException e) {
            throw new IllegalStateException("Cannot read resource autocomplete response", e);
        }
        waitForAutocompleteOptionsSettled();
    }

    private void waitForAutocompleteOptionsSettled() {
        page.waitForCondition(() -> {
            Locator loading = page.locator(".animate-spin");
            if (loading.count() > 0 && loading.last().isVisible()) {
                return false;
            }
            Locator hint = page.getByText("Введіть мінімум 2 символи");
            if (hint.count() > 0 && hint.isVisible()) {
                return false;
            }
            return popoverOptions().count() > 0
                    || page.getByTestId("resource-viewer-empty").isVisible();
        }, new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
    }

    private List<String> readAutocompleteOptionNames() {
        return readOptionNames(popoverOptions());
    }

    private List<String> readOptionNames(Locator options) {
        List<String> names = new ArrayList<>();
        int count = options.count();
        for (int i = 0; i < count; i++) {
            String text = options.nth(i).innerText().trim();
            if (!text.isBlank()) {
                names.add(text);
            }
        }
        return names;
    }

    private Locator categoryFilterTrigger() {
        return page.getByTestId("category-multi-select");
    }

    private Locator resourceAutocompleteTrigger() {
        return page.getByText(RESOURCE_FILTER_LABEL, new Page.GetByTextOptions().setExact(true))
                .locator("..").getByRole(AriaRole.COMBOBOX);
    }

    private Locator receiverAutocompleteTrigger() {
        return page.getByText(RECEIVER_FILTER_LABEL, new Page.GetByTextOptions().setExact(true))
                .locator("..").getByRole(AriaRole.COMBOBOX);
    }

    private Locator popoverOptions() {
        return page.locator(AUTOCOMPLETE_OPTION_SELECTOR);
    }

    private Locator journalRows() {
        return page.locator("tbody tr");
    }

    private ResourceRelocationViewerPage restoreTrackingFilters(
            List<Integer> categoryIds,
            List<Map<String, Object>> resources,
            Long receiverId,
            String receiverName) {
        Map<String, Object> filters = new HashMap<>();
        filters.put("selectedCategories", categoryIds);
        filters.put("selectedResources", resources);
        filters.put("selectedReceivers", List.of(receiverId.intValue()));
        filters.put("excludedReceivers", List.of());
        filters.put("groupByLowestComponents", true);
        page.evaluate(
                "filters => localStorage.setItem('resourceRelocationFilters', JSON.stringify(filters))",
                filters);
        page.reload();
        return waitForLoaded();
    }

    private Locator groupByLowestComponentsCheckbox() {
        return page.locator("#groupByLowest");
    }

    private static String extractSearchPrefix(String resourceName) {
        int underscore = resourceName.indexOf('_');
        if (underscore > 0) {
            return resourceName.substring(0, underscore);
        }
        return resourceName.length() > 8 ? resourceName.substring(0, 8) : resourceName;
    }

    public record ExportDownloadResult(String suggestedFilename, long sizeBytes, Path path) {}
}
