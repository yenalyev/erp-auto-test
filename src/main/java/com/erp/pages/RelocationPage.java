package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.erp.models.common.RelocationJournalRow;
import com.erp.models.query.RelocationJournalQuery;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Slf4j
public class RelocationPage extends BasePage {

    public static final String PATH = "/relocations";
    public static final String LOGISTICS_PATH = "/logistics";

    private static final String RECEIVE_BUTTON = "Отримати";
    private static final String SEND_BUTTON = "Видати";
    private static final String ISSUE_TO_CREW_BUTTON = "Видати на екіпаж";
    private static final String ISSUE_BETWEEN_FLY_POINTS_BUTTON = "Видати між точками вильоту";
    private static final String RECEIVE_FROM_CREW_BUTTON = "Отримати з точки вильоту";
    private static final String HISTORY_RECEIVED_TAB = "Отримано";
    private static final String EXPORT_EXCEL_BUTTON = "Експорт в Excel";
    private static final String IN_TRANSIT_TAB = "В дорозі";
    private static final String SENT_TAB = "Видано";
    private static final String LOST_TAB = "Втрачено";
    private static final String BUNDLES_TAB = "Комплекти для видачі";
    private static final Pattern CREATE_INCIDENT_ACTION = Pattern.compile("^(Створити інцидент|Інцидент)$");
    private static final Pattern INCIDENT_DETAILS_BUTTON = Pattern.compile("^Деталі(?: інциденту)?$");
    private static final Pattern EDIT_ACTION = Pattern.compile("^Редагувати(?:$|\\s)");
    private static final Pattern DELETE_ACTION = Pattern.compile("^Видалити(?:$|\\s)");
    private static final Pattern ACCEPT_ACTION = Pattern.compile("^Прийняти(?:$|\\s)");
    private static final Pattern CANCEL_ACTION = Pattern.compile("^Скасувати(?:$|\\s)");
    private static final String DELETE_INCIDENT_BUTTON = "Видалити інцидент";
    private static final String CATEGORY_LABEL_TEXT = "Категорія";
    private static final java.util.regex.Pattern PRODUCT_LABEL_TEXT =
            java.util.regex.Pattern.compile("(?:Продукт|Виріб)");
    private static final String EQUIPMENT_LABEL_TEXT = "Обладнання";
    private static final String LOADING_TEXT = "Завантаження...";
    private static final String TABLE_CONTAINER_SELECTOR = "[data-slot='table-container']";
    private static final String PAGE_SIZE_STORAGE_PREFIX = "pageSize_";

    public RelocationPage(Page page) {
        super(page);
    }

    public RelocationPage open() {
        try {
            return navigateToJournal();
        } catch (TimeoutError e) {
            // The SPA sometimes renders an empty shell here (no sidebar, no tabs) when a navigation
            // races the session bootstrap. Reloading once recovers it and keeps the scenario meaningful
            // instead of reporting a framework timeout for a product-behaviour test.
            log.warn("Relocation journal did not render, reloading once: {}", e.getMessage());
            attachScreenshot("Relocation journal blank — reloading");
            return navigateToJournal();
        }
    }

    private RelocationPage navigateToJournal() {
        waitForResponseTolerant(
                response -> response.url().contains("/creation-options"),
                () -> navigateTo(ConfigProvider.getBaseUrl() + PATH, "Журнал переміщень"),
                "GET /relocations/creation-options");
        return waitForLoaded();
    }

    public RelocationPage openLogistics() {
        navigateTo(ConfigProvider.getBaseUrl() + LOGISTICS_PATH, "Логістика");
        return waitForLoaded();
    }

    /** Visible value of the first logistics «Відправник» combobox (placeholder «Всі локації...»). */
    public String getLogisticsSenderFilterValue() {
        Locator senderInput = logisticsSenderInput();
        senderInput.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        String value = normalizeFilterText(senderInput.inputValue());
        if (!value.isEmpty() && !"Всі локації...".equals(value)) {
            return value;
        }
        String attr = normalizeFilterText(senderInput.getAttribute("value"));
        if (!attr.isEmpty() && !"Всі локації...".equals(attr)) {
            return attr;
        }
        return value;
    }

    /** True when the sender combobox dropdown lists a storage whose name contains {@code name}. */
    public boolean logisticsSenderOptionsContain(String name) {
        logisticsSenderInput().click();
        waitForComboboxOptionsSettled();
        Locator item = page.locator("[data-slot='combobox-item']")
                .filter(new Locator.FilterOptions().setHasText(name));
        boolean found = item.count() > 0;
        page.keyboard().press("Escape");
        return found;
    }

    private static String normalizeFilterText(String raw) {
        return raw == null ? "" : raw.trim().replaceAll("\\s+", " ");
    }

    public boolean isRelocationRowHighlighted() {
        Locator highlighted = page.locator(".highlight-row");
        return highlighted.count() > 0 && highlighted.first().isVisible();
    }

    private Locator logisticsSenderInput() {
        Locator labeled = page.locator("[data-slot='combobox-label']")
                .filter(new Locator.FilterOptions().setHasText("Відправник"))
                .locator("xpath=ancestor::div[contains(@class,'flex-col')][1]")
                .locator("input")
                .first();
        if (labeled.count() > 0) {
            return labeled;
        }
        return page.locator("input[placeholder='Всі локації...']").first();
    }

    public boolean isIssueToCrewButtonVisible() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(ISSUE_TO_CREW_BUTTON))
                .isVisible();
    }

    public RelocationCreateOutputCrewPage clickIssueToCrew() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(ISSUE_TO_CREW_BUTTON)).click();
        return new RelocationCreateOutputCrewPage(page).waitForLoaded();
    }

    public boolean isIssueBetweenFlyPointsButtonVisible() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(ISSUE_BETWEEN_FLY_POINTS_BUTTON))
                .isVisible();
    }

    public RelocationCreateOutputFlyPointPage clickIssueBetweenFlyPoints() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(ISSUE_BETWEEN_FLY_POINTS_BUTTON)).click();
        return new RelocationCreateOutputFlyPointPage(page).waitForLoaded();
    }

    public boolean isReceiveFromCrewButtonVisible() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                        .setName(RECEIVE_FROM_CREW_BUTTON).setExact(true))
                .isVisible();
    }

    public RelocationCreateInputCrewPage clickReceiveFromCrew() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                .setName(RECEIVE_FROM_CREW_BUTTON).setExact(true)).click();
        return new RelocationCreateInputCrewPage(page).waitForLoaded();
    }

    public RelocationPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(IN_TRANSIT_TAB))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    public RelocationPage waitForJournalDataSettled() {
        page.waitForCondition(() -> {
            if (isJournalLoadErrorVisible()) {
                return true;
            }
            // The page can keep a separate "Завантаження..." label mounted after
            // the journal rows are ready. Visible rows are the stronger signal.
            Locator table = journalTableWrapper();
            if (table.count() > 0 && table.locator("tbody tr").count() > 0) {
                return true;
            }
            Locator loading = page.getByText(LOADING_TEXT);
            if (loading.count() > 0 && loading.isVisible()) {
                return false;
            }
            return table.count() > 0;
        }, new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isReceiveButtonVisible() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                        .setName(RECEIVE_BUTTON)
                        .setExact(true))
                .isVisible();
    }

    public boolean isSendButtonVisible() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(SEND_BUTTON)).first().isVisible();
    }

    public boolean isCategoryFilterVisible() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(CATEGORY_LABEL_TEXT))
                .count() > 0;
    }

    public boolean isJournalTableVisible() {
        Locator wrapper = journalTableWrapper();
        return wrapper.count() > 0 && wrapper.isVisible();
    }

    public boolean isJournalLoadErrorVisible() {
        Locator alert = page.locator("[role='alert'].border-red-200, [role='alert'][class*='red']");
        return alert.count() > 0 && alert.first().isVisible();
    }

    public int getDisplayedRowCount() {
        return journalTableWrapper().locator("tbody tr").count();
    }

    public List<RelocationJournalRow> getDisplayedJournalRows() {
        Locator rows = journalTableWrapper().locator("tbody tr");
        int count = rows.count();
        List<RelocationJournalRow> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            result.add(parseJournalRow(rows.nth(i)));
        }
        return result;
    }

    public static String pageSizeStorageKey(String tableId) {
        return PAGE_SIZE_STORAGE_PREFIX + tableId;
    }

    public RelocationPage filterByCategory(String categoryName) {
        runJournalFilterAction(() -> {
            categoryTrigger().click();
            page.locator("[data-radix-popper-content-wrapper] button, [role='dialog'] button, [role='menuitem']")
                    .filter(new Locator.FilterOptions().setHasText(categoryName))
                    .first()
                    .click();
        });
        return this;
    }

    public RelocationPage filterByProduct(String productSearchTerm) {
        runJournalFilterAction(() -> selectAutocompleteFilterOption(productFilterTrigger(), productSearchTerm));
        return this;
    }

    public RelocationPage filterByExactProduct(String productName) {
        runJournalFilterAction(() -> {
            productFilterTrigger().click();
            Locator popup = page.locator("[data-radix-popper-content-wrapper] [data-state='open']")
                    .filter(new Locator.FilterOptions().setHas(page.locator("[cmdk-input]")));
            popup.getByPlaceholder("Пошук...").fill(productName);
            popup.getByRole(AriaRole.OPTION,
                    new Locator.GetByRoleOptions().setName(productName).setExact(true)).click();
            page.keyboard().press("Escape");
        });
        return this;
    }

    public RelocationPage filterByEquipment(String equipmentSearchTerm) {
        runJournalFilterAction(() -> selectAutocompleteFilterOption(equipmentFilterTrigger(), equipmentSearchTerm));
        return this;
    }

    public boolean isEquipmentFilterVisible() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(EQUIPMENT_LABEL_TEXT))
                .count() > 0;
    }

    public boolean isProductFilterVisible() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(PRODUCT_LABEL_TEXT))
                .count() > 0;
    }

    /**
     * Change journal page size via {@code PageSizeSelect} (values: 10, 20, 50, …).
     */
    public RelocationPage selectPageSize(int pageSize) {
        String size = String.valueOf(pageSize);
        runJournalFilterAction(() -> {
            Locator trigger = pageSizeSelectTrigger();
            trigger.click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(size).setExact(true))
                    .click();
        });
        return this;
    }

    public int getSelectedPageSize() {
        Locator trigger = pageSizeSelectTrigger();
        if (trigger.count() == 0 || !trigger.isVisible()) {
            return RelocationJournalQuery.DEFAULT_UI_PAGE_SIZE;
        }
        String value = trigger.innerText();
        if (value == null || value.isBlank()) {
            return RelocationJournalQuery.DEFAULT_UI_PAGE_SIZE;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            log.warn("Cannot parse relocation page size from UI value '{}'", value);
            return RelocationJournalQuery.DEFAULT_UI_PAGE_SIZE;
        }
    }

    /** Row identity texts for pagination stability checks (full row text, trimmed). */
    public List<String> getDisplayedRowIdentityTexts() {
        Locator rows = journalTableWrapper().locator("tbody tr");
        int count = rows.count();
        List<String> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            String text = rows.nth(i).innerText();
            if (text != null) {
                result.add(text.trim().replaceAll("\\s+", " "));
            }
        }
        return result;
    }

    public List<Long> getDisplayedRelocationIds() {
        List<?> ids = (List<?>) page.getByRole(AriaRole.TABPANEL)
                .getByTestId(Pattern.compile("^relocation-row-\\d+$"))
                .evaluateAll("rows => rows.map(row => row.dataset.testid.replace('relocation-row-', ''))");
        return ids.stream().map(id -> Long.parseLong(id.toString())).toList();
    }

    private void selectAutocompleteFilterOption(Locator trigger, String searchTerm) {
        String term = searchTerm == null ? "" : searchTerm.trim();
        String shortTerm = term.length() > 16 ? term.substring(0, 16) : term;
        trigger.click();
        Locator searchInput = page.locator(
                "[data-slot='command-input'], [cmdk-input], input[placeholder*='Оберіть'], input[placeholder*='Пошук']");
        searchInput.first().fill(shortTerm);
        Locator option = page.locator("[data-slot='command-item'], [cmdk-item], [role='option']")
                .filter(new Locator.FilterOptions().setHasText(shortTerm))
                .first();
        option.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        option.click();
    }

    public RelocationPage sortByColumn(String columnHeader) {
        runJournalFilterAction(() -> journalTableWrapper()
                .locator("thead th")
                .filter(new Locator.FilterOptions().setHasText(columnHeader))
                .locator("button")
                .first()
                .click());
        return this;
    }

    public Response sortByRecipientAscending() {
        Locator route = page.getByTestId("relocation-sort-route");
        Locator cardSort = page.getByTestId("relocation-cards-sort");
        if (route.isVisible()) {
            route.click();
            return awaitRecipientSort(() -> page.getByTestId("relocation-sort-route-recipient_name-asc").click(), true);
        }
        if (cardSort.isVisible()) {
            cardSort.click();
            return awaitRecipientSort(() -> page.getByRole(AriaRole.OPTION,
                    new Page.GetByRoleOptions().setName("До ↑").setExact(true)).click(), true);
        }
        Locator header = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("До").setExact(true));
        Response first = awaitRecipientSort(header::click, false);
        return URI.create(first.url()).getQuery().contains("recipient.name,DESC")
                ? awaitRecipientSort(header::click, true) : first;
    }

    private Response awaitRecipientSort(Runnable action, boolean ascendingOnly) {
        Response response = page.waitForResponse(result -> {
            URI url = URI.create(result.url());
            return url.getPath().equals("/api/v1/relocations") && "GET".equals(result.request().method())
                    && url.getQuery() != null
                    && (url.getQuery().contains("recipient.name,ASC")
                            || !ascendingOnly && url.getQuery().contains("recipient.name,DESC"));
        }, action);
        if (!response.ok()) throw new AssertionError("Recipient sort failed: HTTP " + response.status());
        response.finished();
        return response;
    }

    public boolean isRowWithTextVisible(String text) {
        return journalTableWrapper().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(text))
                .count() > 0;
    }

    public boolean isInvoiceLinkVisible(String invoiceNumber) {
        return invoiceLink(invoiceNumber).count() > 0;
    }

    /**
     * Клік по № накладної → axios blob + програмний {@code <a download>}; чекаємо Playwright {@link Download}.
     */
    public InvoiceUiDownloadResult clickInvoiceLinkAndWaitForDownload(String invoiceNumber) {
        Locator link = invoiceLink(invoiceNumber);
        link.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        Download download = page.waitForDownload(link::click);
        String suggestedFilename = download.suggestedFilename();
        Path path = download.path();
        long sizeBytes = path != null ? path.toFile().length() : 0L;
        log.info("Invoice UI download: {} ({} bytes, path={})", suggestedFilename, sizeBytes, path);
        return new InvoiceUiDownloadResult(suggestedFilename, sizeBytes, path);
    }

    /**
     * Клік по посиланню не повинен ініціювати завантаження (наприклад, UNIT-відправник на «В дорозі»).
     */
    public void clickInvoiceLinkAndAssertNoDownload(String invoiceNumber, int noDownloadTimeoutMs) {
        Locator link = invoiceLink(invoiceNumber);
        link.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        try {
            Download unexpected = page.waitForDownload(
                    new Page.WaitForDownloadOptions().setTimeout(noDownloadTimeoutMs),
                    link::click);
            throw new AssertionError(
                    "Unexpected file download after invoice link click: " + unexpected.suggestedFilename());
        } catch (TimeoutError expected) {
            log.info("Invoice link click produced no download within {}ms (expected)", noDownloadTimeoutMs);
        }
    }

    public boolean isInvoiceNumberVisibleInRow(String rowMarker, String invoiceNumber) {
        return journalTableWrapper().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(rowMarker))
                .filter(new Locator.FilterOptions().setHasText(invoiceNumber))
                .count() > 0;
    }

    public RelocationCreateInputPage clickReceive() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions()
                        .setName(RECEIVE_BUTTON)
                        .setExact(true))
                .click();
        return new RelocationCreateInputPage(page).waitForLoaded();
    }

    public RelocationCreateOutputPage clickSend() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(SEND_BUTTON))
                .first()
                .click();
        return new RelocationCreateOutputPage(page).waitForLoaded();
    }

    public RelocationPage openReceivedHistoryTab() {
        return openReceivedTab();
    }

    public ExcelDownloadResult exportToExcel() {
        Download download = page.waitForDownload(
                new Page.WaitForDownloadOptions().setTimeout(120_000),
                () -> page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName(EXPORT_EXCEL_BUTTON).setExact(true)).click());
        try {
            return new ExcelDownloadResult(download.suggestedFilename(),
                    Files.size(download.path()), download.path());
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read relocation Excel download", e);
        }
    }

    @io.qameta.allure.Step("UI: Експорт переміщень → Попартійно")
    public ExcelDownloadResult exportByBatches() {
        page.getByTestId("relocation-export-menu").click();
        Download download = page.waitForDownload(new Page.WaitForDownloadOptions().setTimeout(120_000),
                () -> page.getByTestId("relocation-export-batches").click());
        try { return new ExcelDownloadResult(download.suggestedFilename(), Files.size(download.path()), download.path()); }
        catch (IOException e) { throw new IllegalStateException("Cannot read detailed relocation Excel", e); }
    }

    public RelocationPage openExportOptions() {
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(EXPORT_EXCEL_BUTTON).setExact(true)).click();
        // An immediate download or a split-menu is a product failure against the modal AC.
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByRole(AriaRole.DIALOG)).isVisible();
        return this;
    }

    public Locator exportBatchesCheckbox() {
        return page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.CHECKBOX,
                new Locator.GetByRoleOptions().setName("Включити партії та техкарти").setExact(true));
    }

    public RelocationPage cancelExportOptions() {
        page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
        return this;
    }

    public ExcelDownloadResult confirmExportOptions() {
        Download download = page.waitForDownload(new Page.WaitForDownloadOptions().setTimeout(120_000),
                () -> page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName(java.util.regex.Pattern.compile("Експорт|Завантажити"))).click());
        try { return new ExcelDownloadResult(download.suggestedFilename(), Files.size(download.path()), download.path()); }
        catch (IOException e) { throw new IllegalStateException("Cannot read relocation Excel", e); }
    }

    public record ExcelDownloadResult(String suggestedFilename, long sizeBytes, Path path) {}

    public RelocationPage openReceivedTab() {
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(HISTORY_RECEIVED_TAB)).click();
        waitForJournalDataSettled();
        return this;
    }

    public RelocationPage openActiveTab() {
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(IN_TRANSIT_TAB)).click();
        waitForJournalDataSettled();
        return this;
    }

    public RelocationPage openHistoryTab() {
        return openSentTab();
    }

    public RelocationPage openSentTab() {
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(SENT_TAB)).click();
        waitForJournalDataSettled();
        return this;
    }

    public RelocationPage openInTransitTab() {
        return openActiveTab();
    }

    public RelocationPage selectEquipmentType() {
        Locator equipment = page.locator("[data-slot='toggle-group-item']")
                .and(page.getByText("Обладнання", new Page.GetByTextOptions().setExact(true)));
        if (!"on".equals(equipment.getAttribute("data-state"))) {
            equipment.click();
        }
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(equipment)
                .hasAttribute("data-state", "on");
        return waitForJournalDataSettled();
    }

    public RelocationPage openLostTab() {
        Locator lostTab = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(LOST_TAB).setExact(true));
        lostTab.click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(lostTab).hasAttribute("aria-selected", "true");
        waitForJournalDataSettled();
        return this;
    }

    public boolean isBundlesTabVisible() {
        return page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(BUNDLES_TAB)).isVisible();
    }

    public RelocationBundlesTabPage openBundlesTab() {
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(BUNDLES_TAB)).click();
        return new RelocationBundlesTabPage(page).waitForLoaded();
    }

    public boolean isLostTabVisible() {
        return page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(LOST_TAB)).isVisible();
    }

    public boolean isActiveTabVisible() {
        return page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(IN_TRANSIT_TAB)).isVisible();
    }

    public RelocationCreateIncidentPage clickCreateIncidentInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.waitFor();
        rowAction(row, CREATE_INCIDENT_ACTION).click();
        return new RelocationCreateIncidentPage(page).waitForLoaded();
    }

    public boolean isCreateIncidentButtonVisibleInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.waitFor();
        Locator action = rowAction(row, CREATE_INCIDENT_ACTION);
        boolean visible = action.isVisible();
        Locator menu = page.getByRole(AriaRole.MENU);
        if (menu.isVisible()) page.keyboard().press("Escape");
        return visible;
    }

    private Locator rowAction(Locator row, Pattern label) {
        Locator inline = row.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(label)).first();
        if (inline.isVisible()) return inline;
        Locator more = row.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Інші дії").setExact(true));
        if (!more.isVisible()) return inline;
        if (!"true".equals(more.getAttribute("aria-expanded"))) {
            more.click();
        }
        Locator menu = page.getByRole(AriaRole.MENU);
        menu.waitFor();
        return menu.getByRole(AriaRole.MENUITEM,
                new Locator.GetByRoleOptions().setName(label)).first();
    }

    public RelocationPage openIncidentDetailsInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        Locator details = row.getByTestId(Pattern.compile("^relocation-row-\\d+-incident-details$"));
        details.or(row.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(INCIDENT_DETAILS_BUTTON))).first().click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Інцидент"))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        // Wait until incident payload is rendered inside the dialog (not the journal tab «Втрачено»).
        incidentDialog().getByText("Опис", new Locator.GetByTextOptions().setExact(true))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isIncidentDescriptionVisible(String description) {
        return incidentDialog().getByText(description).count() > 0;
    }

    /** True when incident details dialog shows partial-delivery column/header. */
    public boolean isPartialDeliveryDetailsVisible(String deliveryStorageName) {
        Locator dialog = incidentDialog();
        if (dialog.getByText("Частково доставлено до " + deliveryStorageName).count() > 0) {
            return true;
        }
        return dialog.getByText("Частково доставлено до").count() > 0;
    }

    /**
     * Amount shown next to {@code resourceName} in a journal row (Lost tab «Ресурси» cell).
     * Expected contract: WRITE_OFF / lost qty, not the original relocation sent total.
     */
    public double getResourceAmountInRow(String rowMarker, String resourceName) {
        return resourceAmountInRow(rowContainingText(rowMarker), rowMarker, resourceName);
    }

    public double getResourceAmountInRow(long relocationId, String resourceName) {
        String testId = "relocation-row-" + relocationId;
        return resourceAmountInRow(journalTableWrapper().getByTestId(testId), testId, resourceName);
    }

    private double resourceAmountInRow(Locator row, String rowMarker, String resourceName) {
        row.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        String text = row.innerText();
        java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile(java.util.regex.Pattern.quote(resourceName) + "\\s*:\\s*([\\d.,]+)")
                .matcher(text);
        if (!matcher.find()) {
            throw new IllegalStateException(
                    "Resource «" + resourceName + "» amount not found in row for marker «" + rowMarker
                            + "». Row text: " + text);
        }
        return Double.parseDouble(matcher.group(1).replace(',', '.'));
    }

    private Locator incidentDialog() {
        return page.locator("[role='dialog']").filter(
                new Locator.FilterOptions().setHas(
                        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Інцидент"))));
    }

    public RelocationPage deleteIncidentFromDetails() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(DELETE_INCIDENT_BUTTON)).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Видалити")).last().click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Інцидент"))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(uiTimeoutMs()));
        waitForJournalDataSettled();
        return this;
    }

    public void clickResolveInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Завершити")).click();
    }

    public void clickRejectInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Відхилити")).click();
    }

    public void clickReturnInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Повернути")).click();
    }

    public Locator rowContainingText(String text) {
        return rowsContainingText(text).first();
    }

    public Locator rowsContainingText(String text) {
        return page.locator("table tbody tr")
                .or(page.getByTestId(Pattern.compile("^relocation-row-\\d+$")))
                .filter(new Locator.FilterOptions().setHasText(text));
    }

    public boolean hasOrderBadgeInRow(String rowText) {
        return orderBadgeInRow(rowText).count() > 0;
    }

    public String hoverOrderBadgeTooltip(String rowText) {
        Locator row = journalRowContaining(rowText);
        row.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        orderBadgeInRow(rowText).first().hover();
        Locator tooltip = page.locator("[role='tooltip']")
                .filter(new Locator.FilterOptions().setHasText("Створено на основі замовлення"));
        tooltip.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(5_000));
        return tooltip.innerText().trim();
    }

    private Locator journalRowContaining(String rowText) {
        return journalTableWrapper().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(rowText))
                .first();
    }

    private Locator orderBadgeInRow(String rowText) {
        return journalRowContaining(rowText)
                .locator("[data-slot='tooltip-trigger']")
                .filter(new Locator.FilterOptions().setHas(page.locator("svg.lucide-clipboard-list")));
    }

    public boolean isEditButtonVisibleInRow(String rowText) {
        return inspectRowAction(rowText, EDIT_ACTION, false);
    }

    public boolean isEditButtonDisabledInRow(String rowText) {
        return inspectRowAction(rowText, EDIT_ACTION, true);
    }

    public String hoverDisabledEditTooltip(String rowText) {
        Locator btn = editButtonInRow(rowText);
        btn.locator("xpath=ancestor::span[1]").hover();
        Locator tooltip = page.locator("[role='tooltip']")
                .filter(new Locator.FilterOptions().setHasText("Оберіть конкретну локацію"));
        tooltip.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(5_000));
        return tooltip.innerText().trim();
    }

    public boolean isAcceptButtonVisibleInRow(String rowText) {
        return inspectRowAction(rowText, ACCEPT_ACTION, false);
    }

    public boolean isAcceptButtonDisabledInRow(String rowText) {
        return inspectRowAction(rowText, ACCEPT_ACTION, true);
    }

    public boolean isCancelButtonVisibleInRow(String rowText) {
        return inspectRowAction(rowText, CANCEL_ACTION, false);
    }

    public boolean isCancelButtonDisabledInRow(String rowText) {
        return inspectRowAction(rowText, CANCEL_ACTION, true);
    }

    /**
     * Hover disabled «Прийняти» (TooltipTrigger wraps the button in {@code <span>}).
     */
    public String hoverDisabledAcceptTooltip(String rowText) {
        Locator btn = acceptButtonInRow(rowText);
        btn.locator("xpath=ancestor::span[1]").hover();
        Locator tooltip = page.locator("[role='tooltip']")
                .filter(new Locator.FilterOptions().setHasText("Оберіть конкретну локацію в бічній панелі"));
        tooltip.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(5_000));
        return tooltip.innerText().trim();
    }

    public boolean hasResolveErrorBanner() {
        Locator banner = page.getByText("Оновіть сторінку");
        return banner.count() > 0 && banner.first().isVisible();
    }

    private Locator acceptButtonInRow(String rowText) {
        return rowContainingText(rowText)
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Прийняти"));
    }

    private Locator cancelButtonInRow(String rowText) {
        return rowContainingText(rowText)
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Скасувати"));
    }

    private Locator editButtonInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        Locator named = row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Редагувати"));
        if (named.count() > 0) {
            return named.first();
        }
        return row.locator("button[title='Редагувати']");
    }

    public boolean isDeleteButtonVisibleInRow(String rowText) {
        return inspectRowAction(rowText, DELETE_ACTION, false);
    }

    private boolean inspectRowAction(String rowText, Pattern label, boolean requireDisabled) {
        Locator row = rowContainingText(rowText);
        row.waitFor();
        Locator action = rowAction(row, label);
        try {
            return action.isVisible() && (!requireDisabled || action.isDisabled());
        } finally {
            Locator menu = page.getByRole(AriaRole.MENU);
            if (menu.isVisible()) {
                page.keyboard().press("Escape");
                menu.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
            }
        }
    }

    public RelocationUpdateInputPage clickEditInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.waitFor();
        rowAction(row, EDIT_ACTION).click();
        return new RelocationUpdateInputPage(page).waitForLoaded();
    }

    public RelocationUpdateInputPage clickEditInRow(long relocationId, String rowText) {
        openRowEditor(relocationId, rowText, "update-input");
        return new RelocationUpdateInputPage(page).waitForLoaded();
    }

    public RelocationUpdateOutputPage clickEditSendInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        // Form hydrates from journal location.state — there is no GET /relocations/{id}.
        // Waiting for that GET only burns uiTimeout and lets async invoice bump @Version.
        rowAction(row, EDIT_ACTION).click();
        return new RelocationUpdateOutputPage(page).waitForLoaded();
    }

    public RelocationUpdateOutputPage clickEditSendInRow(long relocationId, String rowText) {
        openRowEditor(relocationId, rowText, "update-output");
        return new RelocationUpdateOutputPage(page).waitForLoaded();
    }

    private void openRowEditor(long relocationId, String rowText, String editor) {
        String rowId = "relocation-row-" + relocationId;
        String editId = rowId + "-edit";
        Locator row = rowsContainingText(rowText).and(page.getByTestId(rowId));
        row.waitFor();
        Locator inlineEdit = row.getByTestId(editId);
        if (inlineEdit.isVisible()) {
            inlineEdit.click();
        } else {
            row.getByTestId(rowId + "-more").press("Enter");
            page.getByRole(AriaRole.MENUITEM).and(page.getByTestId(editId)).press("Enter");
        }
        page.waitForURL(url -> URI.create(url).getPath().equals("/relocation/" + editor + "/" + relocationId));
    }

    /**
     * Recipient accepts an in-transit send with one click.
     */
    public RelocationPage acceptInTransitAsRecipient(String rowText) {
        clickAcceptWithoutDateDialog(rowText);
        if (hasAcceptDateDialog()) throw new AssertionError("Прийняття не повинно відкривати модалку вибору дати");
        return waitForJournalDataSettled();
    }

    /** Feature contract: a single click accepts immediately, without a receipt-date dialog. */
    public RelocationPage clickAcceptWithoutDateDialog(String rowText) {
        acceptButtonInRow(rowText).click();
        page.waitForCondition(() -> hasAcceptDateDialog()
                        || acceptButtonInRow(rowText).count() == 0 || hasResolveErrorBanner(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        attachScreenshot("Acceptance — first click result");
        return this;
    }

    public boolean hasAcceptDateDialog() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions()
                .setName("Підтвердити прийом?").setExact(true)).isVisible();
    }

    public RelocationPage openAcceptDialog(String rowText) {
        Locator row = rowContainingText(rowText);
        row.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Прийняти")).click();

        Locator dialog = cancelDialog();
        dialog.getByRole(AriaRole.HEADING,
                        new Locator.GetByRoleOptions().setName("Підтвердити прийом?"))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    public String acceptDateMin() {
        return acceptDateInput().getAttribute("min");
    }

    public String acceptDateMax() {
        return acceptDateInput().getAttribute("max");
    }

    public String acceptDateValue() {
        return acceptDateInput().inputValue();
    }

    public String acceptDateInputType() {
        return acceptDateInput().getAttribute("type");
    }

    public RelocationPage fillAcceptDate(String isoDate) {
        acceptDateInput().fill(isoDate);
        return this;
    }

    public boolean isAcceptConfirmationEnabled() {
        return cancelDialog().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Підтвердити")).isEnabled();
    }

    public RelocationPage confirmAcceptDialog() {
        Locator dialog = cancelDialog();
        var response = page.waitForResponse(
                r -> r.url().contains("/resolve") && "PUT".equals(r.request().method()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> dialog.getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName("Підтвердити")).click());
        if (response.status() < 200 || response.status() >= 300) {
            attachScreenshot("PUT resolve FINISHED failed — status " + response.status());
            throw new IllegalStateException(
                    "PUT /relocations/{id}/resolve failed with status " + response.status());
        }
        waitForJournalDataSettled();
        return this;
    }

    private Locator acceptDateInput() {
        return cancelDialog().locator("input[type='date']");
    }

    /**
     * Sender cancels an in-transit send. Dialog confirm is «Повернено» and resolves RETURNED
     * (UI sends the current relocation; no stale API version).
     */
    public RelocationPage cancelInTransitAsSender(String rowText, String reason) {
        Locator row = rowContainingText(rowText);
        row.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Скасувати")).click();

        Locator dialog = cancelDialog();
        Locator reasonField = dialog.getByPlaceholder("Напишіть чому...");
        reasonField.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        reasonField.fill(reason);
        var response = page.waitForResponse(
                r -> r.url().contains("/resolve") && "PUT".equals(r.request().method()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                () -> dialog.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Повернено"))
                        .click());
        if (response.status() < 200 || response.status() >= 300) {
            attachScreenshot("PUT resolve RETURNED failed — status " + response.status());
            throw new IllegalStateException(
                    "PUT /relocations/{id}/resolve failed with status " + response.status());
        }
        waitForJournalDataSettled();
        return this;
    }

    public RelocationPage deleteRowAndConfirm(String rowText) {
        Locator row = rowContainingText(rowText);
        row.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        clickDeleteInRow(rowText);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Видалити переміщення?"))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        var response = page.waitForResponse(
                r -> r.url().contains("/relocations/")
                        && "DELETE".equals(r.request().method()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                this::confirmDeleteDialog);
        if (response.status() < 200 || response.status() >= 300) {
            attachScreenshot("DELETE relocation failed — status " + response.status());
            throw new IllegalStateException(
                    "DELETE /relocations/{id} failed with status " + response.status());
        }
        waitForJournalDataSettled();
        return this;
    }

    public void clickDeleteInRow(String rowText) {
        Locator row = rowContainingText(rowText);
        row.waitFor();
        rowAction(row, Pattern.compile("^Видалити$")).click();
    }

    public void confirmDeleteDialog() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Видалити")).last().click();
    }

    private Locator cancelDialog() {
        Locator alert = page.getByRole(AriaRole.ALERTDIALOG);
        try {
            alert.last().waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(uiTimeoutMs()));
            return alert.last();
        } catch (TimeoutError e) {
            Locator dialog = page.getByRole(AriaRole.DIALOG).last();
            dialog.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(uiTimeoutMs()));
            return dialog;
        }
    }

    private void runJournalFilterAction(Runnable action) {
        page.waitForResponse(
                response -> response.url().contains("/relocations")
                        && !response.url().contains("/creation-options")
                        && "GET".equals(response.request().method()),
                action);
        waitForJournalDataSettled();
    }

    private Locator journalTableWrapper() {
        // Some journal views render a plain table without the shadcn table-container slot.
        // Both shapes contain the same tbody rows used by the assertions below.
        return page.locator(TABLE_CONTAINER_SELECTOR + ", table").last();
    }

    private Locator categoryTrigger() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(CATEGORY_LABEL_TEXT))
                .locator("xpath=following::button[1]")
                .first();
    }

    private Locator productFilterTrigger() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(PRODUCT_LABEL_TEXT))
                .locator("xpath=following::button[1]")
                .first();
    }

    private Locator equipmentFilterTrigger() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(EQUIPMENT_LABEL_TEXT))
                .locator("xpath=following::button[1]")
                .first();
    }

    private Locator pageSizeSelectTrigger() {
        return page.getByRole(AriaRole.TABPANEL).getByText("Показувати по:",
                new Locator.GetByTextOptions().setExact(true)).locator("..")
                .locator("[data-slot='select-trigger']");
    }

    /**
     * Sent-tab columns: Дата, Від, До, Ресурси, № накладної, Статус, Примітки, [actions].
     */
    private RelocationJournalRow parseJournalRow(Locator row) {
        Locator cells = row.locator("td");
        return RelocationJournalRow.builder()
                .senderName(cellText(cells, 1))
                .recipientName(cellText(cells, 2))
                .invoiceNumber(cellText(cells, 4))
                .description(cellText(cells, 6))
                .build();
    }

    private Locator invoiceLink(String invoiceNumber) {
        return journalTableWrapper().locator("a")
                .filter(new Locator.FilterOptions().setHasText(invoiceNumber));
    }

    private static String cellText(Locator cells, int index) {
        if (cells.count() <= index) {
            return null;
        }
        String text = cells.nth(index).innerText();
        return text != null ? text.trim().replaceAll("\\s+", " ") : null;
    }

    public record InvoiceUiDownloadResult(String suggestedFilename, long sizeBytes, Path path) {}
}
