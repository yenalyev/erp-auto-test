package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Page Object for the Unit Management (Залишки) page.
 * URL: /inventory
 */
@Slf4j
public class UnitManagementPage extends BasePage {

    private static final String PATH = "/inventory";
    private static final Pattern PAGE_TITLE_PATTERN =
            Pattern.compile("^Залишки$");
    private static final String OPEN_INVENTORY_BUTTON_TEXT = "Відкрити інвентаризацію";
    private static final String CLOSE_INVENTORY_BUTTON_TEXT = "Закрити інвентаризацію";
    private static final String EXPORT_TO_EXCEL_BUTTON_TEXT = "Експорт в Excel";
    private static final String COPY_BUTTON_TEXT = "Скопіювати";
    private static final String COPIED_FEEDBACK_TEXT = "Скопійовано";
    /** Quantity column of the stock table — «Кількість» only labels the per-batch detail table. */
    private static final String AMOUNT_HEADER = "Всього";
    public static final String BADGE_ABSENT = "відсутній";
    public static final String BADGE_BELOW_NORM = "менше норми";
    public static final String BADGE_ENOUGH = "достатньо";
    private static final String ALL_LOCATIONS_TOOLTIP = "Оберіть конкретну локацію для виконання дії";
    private static final String ADMIN_CONDUCT_TOOLTIP = "Зверніться до адміністратора для проведення інвентаризації";
    private static final String EXPORT_API_FRAGMENT = "/export-analytics/";
    private static final int DOWNLOAD_EVENT_GRACE_MS = 5_000;
    private static final Pattern CONTENT_DISPOSITION_UTF8 =
            Pattern.compile("filename\\*=UTF-8''([^;]+)", Pattern.CASE_INSENSITIVE);
    private static final Pattern CONTENT_DISPOSITION_PLAIN =
            Pattern.compile("filename=\"?([^\";]+)\"?", Pattern.CASE_INSENSITIVE);

    public UnitManagementPage(Page page) {
        super(page);
    }

    public UnitManagementPage open() {
        return openForStorage(null);
    }

    public UnitManagementPage openForAllLocations() {
        String url = ConfigProvider.getBaseUrl() + PATH;
        log.info("Opening Unit Management page in all-locations mode: {}", url);
        page.navigate(url);
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.evaluate("localStorage.setItem('selectedStorageId', 'all');");
        waitForInventoryTableDuring(() -> page.reload());
        return waitForLoaded();
    }

    public UnitManagementPage openForStorage(Long storageId) {
        String url = ConfigProvider.getBaseUrl() + PATH;
        log.info("Opening Unit Management page: {}", url);
        if (storageId != null) {
            page.navigate(url);
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            page.evaluate("localStorage.setItem('selectedStorageId', '" + storageId + "');");
            waitForInventoryTableDuring(() -> page.reload());
        } else {
            waitForInventoryTableDuring(() -> navigateTo(url, "Залишки (/inventory)"));
        }
        return waitForLoaded();
    }

    /** Deep-link зі analytics: /inventory?storageId=… (CREW / FLY_POINT поза sidebar tree). */
    public UnitManagementPage openWithStorageIdQuery(long storageId) {
        return openWithStorageIdQuery(storageId, true);
    }

    /**
     * @param requireSessionControls ADMIN/owner with inventory-status sees Open/Close/Conduct.
     *        Outsiders may load the page with none of those buttons — pass {@code false}.
     */
    public UnitManagementPage openWithStorageIdQuery(long storageId, boolean requireSessionControls) {
        String url = ConfigProvider.getBaseUrl() + PATH + "?storageId=" + storageId;
        log.info("Opening Unit Management via storageId query: {}", url);
        waitForInventoryTableDuring(() -> navigateTo(url, "Залишки (?storageId)"));
        waitForLoaded();
        if (requireSessionControls) {
            page.waitForCondition(
                    () -> isOpenInventoryButtonVisible()
                            || isCloseInventoryButtonVisible()
                            || isInventoryRequestButtonVisible()
                            || isInventoryRequestPendingVisible()
                            || isConductInventoryButtonVisible(),
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        }
        return this;
    }

    public UnitManagementPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.locator("h1, [data-slot='card-title']").filter(new Locator.FilterOptions().setHasText(PAGE_TITLE_PATTERN))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Reloads the page and waits for the inventory list GET to complete. */
    public UnitManagementPage refreshInventoryTable() {
        waitForInventoryTableDuring(() -> page.reload());
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.locator("h1, [data-slot='card-title']").filter(new Locator.FilterOptions().setHasText(PAGE_TITLE_PATTERN))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isOpenInventoryButtonVisible() {
        return inventoryToggleButton(OPEN_INVENTORY_BUTTON_TEXT).isVisible();
    }

    public boolean isCloseInventoryButtonVisible() {
        return inventoryToggleButton(CLOSE_INVENTORY_BUTTON_TEXT).isVisible();
    }

    public boolean isConductInventoryButtonEnabled() {
        Locator button = conductButton();
        return button.count() > 0 && button.first().isVisible() && button.first().isEnabled();
    }

    public boolean isConductInventoryButtonVisible() {
        return conductButton().count() > 0 && conductButton().first().isVisible();
    }

    public String conductInventoryButtonText() {
        return conductButton().innerText().trim();
    }

    public boolean isInventoryRequestButtonVisible() {
        Locator button = page.getByTestId("inventory-request-open");
        return button.count() > 0 && button.first().isVisible();
    }

    public String inventoryRequestButtonText() {
        return page.getByTestId("inventory-request-open").innerText().trim();
    }

    public UnitManagementPage expectRejectedInventoryRequest() {
        var request = PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-open"));
        request.isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(uiTimeoutMs()));
        request.hasText("Запит на інвентаризацію");
        PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-rejected-hint"))
                .isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isInventoryRequestPendingVisible() {
        Locator button = page.getByTestId("inventory-request-pending");
        return button.count() > 0 && button.first().isVisible();
    }

    public UnitManagementPage openInventoryRequestDialog() {
        page.getByTestId("inventory-request-open").click();
        page.getByTestId("inventory-request-dialog").waitFor(
                new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isInventoryRequestSubmitEnabled() {
        return page.getByTestId("inventory-request-submit").isEnabled();
    }

    public UnitManagementPage fillInventoryRequestComment(String comment) {
        page.getByTestId("inventory-request-comment").fill(comment);
        return this;
    }

    public UnitManagementPage selectInventoryRequestReason(String reasonCode) {
        page.getByTestId("inventory-request-reason").click();
        page.getByTestId("inventory-request-reason-" + reasonCode).click();
        return this;
    }

    public UnitManagementPage submitInventoryRequest(String comment) {
        fillInventoryRequestComment(comment);
        page.waitForResponse(
                response -> response.url().contains("/storages/inventory")
                        && "POST".equals(response.request().method())
                        && response.status() >= 200
                        && response.status() < 300,
                () -> page.getByTestId("inventory-request-submit").click());
        page.getByTestId("inventory-request-pending").waitFor(
                new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isRejectedInventoryHintVisible() {
        Locator hint = page.getByTestId("inventory-request-rejected-hint");
        return hint.count() > 0 && hint.isVisible();
    }

    public String rejectedInventoryHintText() {
        page.getByTestId("inventory-request-rejected-hint").click();
        Locator dialog = page.getByTestId("inventory-request-rejected-dialog");
        Locator rejection = dialog.locator("[data-type='REJECTED']")
                .getByTestId("inventory-request-rejected-history-comment");
        rejection.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        String comment = rejection.innerText().trim();
        page.keyboard().press("Escape");
        return comment;
    }

    public boolean isExportToExcelButtonVisible() {
        return exportToExcelButton().isVisible();
    }

    public boolean isExportToExcelButtonEnabled() {
        return exportToExcelButton().isEnabled();
    }

    /** True when the «Скопіювати» button is visible (specific location, not «Всі локації»). */
    public boolean isCopyButtonVisible() {
        Locator button = copyButton();
        return button.count() > 0 && button.first().isVisible();
    }

    public boolean isCopyButtonEnabled() {
        return copyButton().isEnabled();
    }

    /** Тогл «Показувати нульові залишки» — той самий {@code showZeroStock}, що йде в Excel-експорт. */
    public boolean isShowZeroStockOn() {
        Locator toggle = zeroStockSwitch();
        if (toggle.count() == 0) {
            return false;
        }
        String aria = toggle.first().getAttribute("aria-checked");
        if (aria != null) {
            return "true".equalsIgnoreCase(aria);
        }
        return "checked".equalsIgnoreCase(toggle.first().getAttribute("data-state"));
    }

    public UnitManagementPage setShowZeroStock(boolean show) {
        Locator toggle = zeroStockSwitch();
        toggle.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        if (isShowZeroStockOn() == show) {
            return this;
        }
        waitForInventoryTableDuring(() -> toggle.first().click());
        page.waitForCondition(
                () -> isShowZeroStockOn() == show,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public UnitManagementPage waitForResourceAbsentFromTable(String resourceName) {
        page.waitForCondition(
                () -> !isResourceVisibleInTable(resourceName),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isConfigureAlertsButtonVisible() {
        Locator control = configureAlertsControl();
        return control.count() > 0 && control.first().isVisible();
    }

    public StorageAlertsPage openConfigureAlerts() {
        Locator control = configureAlertsControl();
        control.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        control.first().click();
        return new StorageAlertsPage(page).waitForLoaded();
    }

    /**
     * Stubs {@code navigator.clipboard.writeText} so the payload can be read back without OS
     * clipboard permissions (reliable in headless CI). Call before {@link #clickCopyRemainders()}.
     */
    public UnitManagementPage installClipboardCapture() {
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

    /** Waits until «Скопіювати» is visible (e.g. after the «Скопійовано» feedback clears). */
    public UnitManagementPage waitForCopyButtonReady() {
        copyButton().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public UnitManagementPage clickCopyRemainders() {
        waitForCopyButtonReady();
        copyButton().click();
        return this;
    }

    public UnitManagementPage waitForCopiedFeedback() {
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

    /**
     * Clicks «Експорт в Excel» and returns the exported file.
     *
     * <p>tk-ui fetches the file as a blob and triggers it through a synthetic {@code <a download>}
     * that is removed and revoked immediately, so the Chromium download event is unreliable.
     * The export response itself is the dependable signal; the download event is still observed
     * (registered before the click) and preferred when it does arrive, otherwise the response
     * payload is written to a temp file so callers can inspect the real bytes either way.
     */
    public ExportDownloadResult clickExportToExcelAndDownload() {
        List<Download> downloads = Collections.synchronizedList(new ArrayList<>());
        Consumer<Download> downloadListener = downloads::add;
        page.onDownload(downloadListener);
        try {
            com.microsoft.playwright.Response response = page.waitForResponse(
                    r -> r.url().contains(EXPORT_API_FRAGMENT),
                    new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                    () -> exportToExcelButton().click());

            try {
                page.waitForCondition(() -> !downloads.isEmpty(),
                        new Page.WaitForConditionOptions().setTimeout(DOWNLOAD_EVENT_GRACE_MS));
            } catch (PlaywrightException e) {
                log.debug("No browser download event for the export — using the response payload");
            }

            if (!downloads.isEmpty()) {
                Download download = downloads.getFirst();
                Path path = download.path();
                long sizeBytes = path != null ? path.toFile().length() : 0L;
                log.info("Unit management export download: {} ({} bytes, path={})",
                        download.suggestedFilename(), sizeBytes, path);
                return new ExportDownloadResult(download.suggestedFilename(), sizeBytes, path);
            }

            byte[] body = response.body();
            Path path = Files.createTempFile("erp-inventory-export-", ".xlsx");
            Files.write(path, body);
            log.info("Unit management export captured from response: {} bytes, path={}", body.length, path);
            return new ExportDownloadResult(exportFilename(response), body.length, path);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot persist the inventory export payload", e);
        } finally {
            page.offDownload(downloadListener);
        }
    }

    private static String exportFilename(com.microsoft.playwright.Response response) {
        String disposition = response.headerValue("content-disposition");
        if (disposition == null) {
            return "";
        }
        Matcher utf8 = CONTENT_DISPOSITION_UTF8.matcher(disposition);
        if (utf8.find()) {
            return URLDecoder.decode(utf8.group(1).trim(), StandardCharsets.UTF_8);
        }
        Matcher plain = CONTENT_DISPOSITION_PLAIN.matcher(disposition);
        return plain.find() ? plain.group(1).trim() : "";
    }

    public UnitManagementPage clickOpenInventory() {
        Locator openBtn = inventoryToggleButton(OPEN_INVENTORY_BUTTON_TEXT);
        openBtn.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        page.waitForCondition(openBtn::isEnabled,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        if (!openBtn.isEnabled()) {
            throw new IllegalStateException("Кнопка «" + OPEN_INVENTORY_BUTTON_TEXT + "» недоступна");
        }
        openBtn.click();
        inventoryToggleButton(CLOSE_INVENTORY_BUTTON_TEXT)
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public UnitManagementPage clickCloseInventory() {
        waitForSessionOpenState(true);
        Locator closeBtn = inventoryToggleButton(CLOSE_INVENTORY_BUTTON_TEXT);
        if (!closeBtn.isEnabled()) {
            throw new IllegalStateException("Кнопка «" + CLOSE_INVENTORY_BUTTON_TEXT + "» недоступна");
        }
        closeBtn.click();
        inventoryToggleButton(OPEN_INVENTORY_BUTTON_TEXT)
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public UnitManagementPage clickConductInventory() {
        waitForConductButtonEnabled();
        conductButton().click();
        page.waitForURL("**/inventory/**", new Page.WaitForURLOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public UnitManagementPage waitForSessionOpenState(boolean open) {
        if (open) {
            conductButton().waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(uiTimeoutMs()));
        } else {
            page.waitForCondition(
                    () -> isInventoryRequestButtonVisible() || isInventoryRequestPendingVisible(),
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        }
        return this;
    }

    public UnitManagementPage waitForConductButtonEnabled() {
        conductButton().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        page.waitForCondition(
                () -> conductButton().isEnabled(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public UnitManagementPage assertInventorySessionOpen() {
        if (!isCloseInventoryButtonVisible()) {
            throw new AssertionError("Очікувалась кнопка «" + CLOSE_INVENTORY_BUTTON_TEXT + "»");
        }
        return this;
    }

    public UnitManagementPage search(String query) {
        Locator searchInput = page.getByTestId("inventory-filter-name");
        waitForInventoryTableDuring(() -> searchInput.fill(query));
        return this;
    }

    /** Ignore the initial inventory load and totals while the name field is debouncing. */
    public UnitManagementPage searchExactStock(String resourceName, double expectedAmount) {
        Locator input = page.getByTestId("inventory-filter-name");
        if (!resourceName.equals(input.inputValue())) {
            var response = page.waitForResponse(r -> {
                var uri = java.net.URI.create(r.url());
                return "GET".equals(r.request().method()) && uri.getPath().endsWith("/storages/inventory")
                        && uri.getRawQuery() != null
                        && java.util.Arrays.stream(uri.getRawQuery().split("&"))
                                .map(value -> URLDecoder.decode(value, StandardCharsets.UTF_8))
                                .anyMatch(("searchTerm=" + resourceName)::equals);
            }, () -> input.fill(resourceName));
            org.assertj.core.api.Assertions.assertThat(response.status()).as("Filtered inventory").isEqualTo(200);
            response.finished();
        }
        PlaywrightAssertions.assertThat(input).hasValue(resourceName);
        return assertExactResourceAmountVisible(resourceName, expectedAmount);
    }

    public UnitManagementPage waitForResourceInTable(String resourceName) {
        try {
            resourceRow(resourceName).waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        } catch (RuntimeException e) {
            log.warn("Resource «{}» not found in table (url={})", resourceName, page.url());
            attachScreenshot("Resource not in table — " + resourceName);
            throw e;
        }
        return this;
    }

    public UnitManagementPage searchAndWaitForResource(String query, String resourceName) {
        try {
            search(query);
            waitForResourceInTable(resourceName);
        } catch (RuntimeException e) {
            log.warn("Search «{}» did not surface resource «{}» (url={})", query, resourceName, page.url());
            attachScreenshot("Search failed — " + resourceName);
            throw e;
        }
        return this;
    }

    public boolean isResourceVisibleInTable(String resourceName) {
        return resourceRow(resourceName).count() > 0;
    }

    public List<String> getVisibleResourceNames() {
        List<String> names = new ArrayList<>();
        for (String text : stockTableBodyRows().locator("td:nth-child(2)").allInnerTexts()) {
            if (text != null && !text.isBlank()) {
                names.add(text.trim().replaceAll("\\s+", " "));
            }
        }
        return names;
    }

    /** Click once only: retrying the action could change the direction again. */
    @io.qameta.allure.Step("UI: click inventory sort {field} once")
    public String clickInventorySort(String field) {
        if (!List.of("name", "total").contains(field)) throw new IllegalArgumentException(field);
        var response = page.waitForResponse(
                r -> java.net.URI.create(r.url()).getPath().endsWith("/storages/inventory")
                        && "GET".equals(r.request().method()),
                () -> page.getByTestId("inventory-sort-" + field).click());
        io.qameta.allure.Allure.addAttachment("Sort request and response", "application/json",
                "{\"url\":\"" + response.url() + "\",\"status\":" + response.status()
                        + ",\"body\":" + response.text() + "}", ".json");
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        waitForInventoryTableSettled();
        return URLDecoder.decode(response.url(), StandardCharsets.UTF_8);
    }

    /** Resource name text excludes badges and resolves the current column position. */
    public List<String> getOrderedResourceNames() {
        int column = columnIndexByHeader("Ресурс");
        return stockTableBodyRows().all().stream()
                .map(row -> row.locator("td").nth(column).locator("div").first().innerText().trim())
                .toList();
    }

    public int indexOfResource(String resourceName) {
        return indexOfResource(getVisibleResourceNames(), resourceName);
    }

    public static int indexOfResource(List<String> names, String resourceName) {
        String needle = rowFilterNeedle(resourceName);
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).contains(needle)) {
                return i;
            }
        }
        return -1;
    }

    public String getLocationCellText(String resourceName) {
        Locator row = resourceRow(resourceName).first();
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        // In a single-location view the last column is headed by the location's name,
        // not by a fixed «Локація» label.
        return row.locator("td").last().innerText()
                .trim()
                .replaceAll("\\s+", " ");
    }

    public Locator statusBadge(String resourceName, String badgeText) {
        return resourceRow(resourceName).locator("[data-slot='badge']")
                .filter(new Locator.FilterOptions().setHasText(badgeText));
    }

    public boolean hasStatusBadge(String resourceName, String badgeText) {
        Locator badge = statusBadge(resourceName, badgeText);
        if (badge.count() > 0 && badge.first().isVisible()) {
            return true;
        }
        Locator visibleText = resourceRow(resourceName).getByText(badgeText);
        return visibleText.count() > 0 && visibleText.first().isVisible();
    }

    public String statusBadgeVariant(String resourceName, String badgeText) {
        Locator badge = statusBadge(resourceName, badgeText).first();
        badge.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return badge.getAttribute("data-variant");
    }

    public UnitManagementPage waitForTagBadge(String tag) {
        try {
            page.waitForCondition(
                    () -> isTagBadgeVisible(tag),
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        } catch (PlaywrightException e) {
            List<String> chips = page.locator("[data-slot='badge']").allTextContents();
            throw new AssertionError(
                    "Tag chip '%s' not found on /inventory. visibleChips=%d sample=%s"
                            .formatted(tag, chips.size(), chips.stream().limit(25).toList()),
                    e);
        }
        return this;
    }

    public UnitManagementPage clickTagFilterBadge(String tag) {
        Locator badge = tagFilterBadge(tag);
        badge.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        page.waitForResponse(
                response -> response.url().contains("/storages/inventory")
                        && !response.url().contains("/totals")
                        && "GET".equals(response.request().method())
                        && response.status() == 200,
                badge::click);
        waitForInventoryTableSettled();
        return this;
    }

    public UnitManagementPage waitForInventoryTableSettled() {
        page.locator("[data-page-fill] [role='status'][aria-busy='true']")
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isTagBadgeVisible(String tag) {
        return tagFilterBadge(tag).count() > 0;
    }

    public boolean isTagBadgeSelected(String tag) {
        Locator badge = tagFilterBadge(tag);
        if (badge.count() == 0) {
            return false;
        }
        String className = badge.getAttribute("class");
        return className != null && className.contains("ring-green-700");
    }

    private Locator tagFilterBadge(String tag) {
        // Inventory chips are `{tag}` on [data-slot=badge]. Do not use Pattern.quote —
        // Playwright evaluates the regex in JS, where \Q...\E is not valid.
        return page.locator("[data-slot='badge']")
                .filter(new Locator.FilterOptions().setHasText(tag))
                .first();
    }

    public UnitManagementPage clickResourceAmountLink(String resourceName) {
        Locator row = resourceRow(resourceName).first();
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        row.locator("button.text-blue-600, button[class*='text-blue-600']").first().click();
        batchDialogTitle()
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public UnitManagementPage waitForBatchNumber(String batchNumber) {
        batchRow(batchNumber).waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public List<String> getBatchTableHeaders() {
        return batchTable().locator("thead th").allInnerTexts().stream()
                .map(UnitManagementPage::normalizedText)
                .toList();
    }

    public String getBatchTechMapText(String batchNumber) {
        return normalizedText(batchCell(batchNumber, "Техкарта").innerText());
    }

    /** Long names must use normal white-space so the cell can wrap instead of widening the dialog. */
    public boolean isBatchTechMapNameWrappable(String batchNumber) {
        Object whiteSpace = batchCell(batchNumber, "Техкарта")
                .locator("div")
                .evaluate("element => getComputedStyle(element).whiteSpace");
        return "normal".equals(String.valueOf(whiteSpace));
    }

    public List<String> getVisibleBatchNumbers() {
        int batchNumberIndex = batchColumnIndex("Номер партії");
        Locator rows = batchDataRows();
        List<String> result = new ArrayList<>();
        for (int i = 0; i < rows.count(); i++) {
            result.add(normalizedText(rows.nth(i).locator("td").nth(batchNumberIndex).innerText()));
        }
        return result;
    }

    public List<String> getTechMapChipTexts() {
        return batchDialog().locator("button[data-slot='badge']").allInnerTexts().stream()
                .map(UnitManagementPage::normalizedText)
                .toList();
    }

    public boolean isTechMapChipVisible(String label) {
        Locator chip = techMapChip(label);
        return chip.count() > 0 && chip.first().isVisible();
    }

    public UnitManagementPage clickTechMapChip(String label) {
        techMapChip(label).click();
        return this;
    }

    public UnitManagementPage clickTechMapChipByName(String techMapName) {
        techMapChipByName(techMapName).click();
        return this;
    }

    public boolean isTechMapChipSelected(String label) {
        Locator chip = techMapChip(label);
        if (chip.count() == 0) {
            return false;
        }
        String classes = chip.first().getAttribute("class");
        return classes != null && classes.contains("ring-green-700");
    }

    public UnitManagementPage closeBatchDialog() {
        batchDialog().getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName("Закрити").setExact(true))
                .click();
        batchDialog().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isAllLocationsTableVisible() {
        return isMultiLocationTableVisible();
    }

    /** The stock table names each location in its own column after «Всього». */
    public List<String> getLocationColumnHeaders() {
        Locator headers = stockTable().locator("thead th");
        List<String> labels = headers.allInnerTexts();
        List<String> names = new ArrayList<>();
        boolean afterTotal = false;
        for (int i = 0; i < labels.size(); i++) {
            String text = normalizedText(labels.get(i));
            if (afterTotal && !text.isEmpty()) {
                names.add(text);
            } else if (matchesStockColumnHeader(headers.nth(i), AMOUNT_HEADER, text)) {
                afterTotal = true;
            }
        }
        return names;
    }

    /** Multi-location table has one column per returned location. */
    public boolean isMultiLocationTableVisible() {
        try {
            Locator total = stockTable().locator("thead th")
                    .filter(new Locator.FilterOptions().setHasText(AMOUNT_HEADER)).first();
            total.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
            return total.isVisible() && !getLocationColumnHeaders().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSingleLocationStatusColumnVisible() {
        Locator header = page.locator("table thead th")
                .filter(new Locator.FilterOptions().setHasText("Статус"));
        try {
            header.first().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
            return header.first().isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isHierarchyCheckboxVisible() {
        return hierarchyCheckbox().count() > 0 && hierarchyCheckbox().isVisible();
    }

    public boolean isHierarchyCheckboxChecked() {
        return hierarchyCheckbox().isChecked();
    }

    public boolean isHierarchyCheckboxEnabled() {
        return hierarchyCheckbox().isEnabled();
    }

    public UnitManagementPage enableHierarchyView() {
        Locator checkbox = hierarchyCheckbox();
        checkbox.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        if (!checkbox.isChecked()) {
            waitForInventoryTableDuring(() -> checkbox.check());
        }
        return this;
    }

    public UnitManagementPage disableHierarchyView() {
        Locator checkbox = hierarchyCheckbox();
        checkbox.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        if (checkbox.isChecked() && checkbox.isEnabled()) {
            waitForInventoryTableDuring(() -> checkbox.uncheck());
        }
        return this;
    }

    private Locator hierarchyCheckbox() {
        return page.locator("#hierarchy-view");
    }

    public boolean isBatchDialogVisible() {
        Locator dialog = batchDialog();
        return dialog.count() > 0 && dialog.first().isVisible();
    }

    private Locator batchDialog() {
        return page.getByRole(AriaRole.DIALOG)
                .filter(new Locator.FilterOptions().setHasText("Партії ресурсу"));
    }

    private Locator batchDialogTitle() {
        return page.getByText("Партії ресурсу", new Page.GetByTextOptions().setExact(false));
    }

    private Locator batchTable() {
        return batchDialog().locator("table");
    }

    private Locator batchDataRows() {
        return batchTable().locator("tbody tr:has(td:nth-child(5))");
    }

    private Locator batchRow(String batchNumber) {
        return batchDataRows().filter(new Locator.FilterOptions().setHasText(batchNumber)).first();
    }

    private Locator batchCell(String batchNumber, String header) {
        return batchRow(batchNumber).locator("td").nth(batchColumnIndex(header));
    }

    private int batchColumnIndex(String header) {
        List<String> headers = getBatchTableHeaders();
        int index = headers.indexOf(header);
        if (index < 0) {
            throw new IllegalStateException("Column «" + header + "» not found in batch dialog: " + headers);
        }
        return index;
    }

    private Locator techMapChip(String label) {
        return batchDialog().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(label).setExact(true));
    }

    private Locator techMapChipByName(String techMapName) {
        return batchDialog().locator("button[data-slot='badge']")
                .filter(new Locator.FilterOptions().setHasText(techMapName))
                .first();
    }

    private static String normalizedText(String text) {
        return text == null ? "" : text.trim().replaceAll("\\s+", " ");
    }

    public boolean hasStockRows() {
        return stockTableBodyRows().count() > 0;
    }

    public int stockRowCount() {
        return stockTableBodyRows().count();
    }

    /** Waits until at least one data row appears in the main stock table (not the spinner row). */
    public UnitManagementPage waitForStockRows() {
        page.waitForCondition(
                () -> {
                    Locator spinner = stockTable().locator("tbody .animate-spin");
                    if (spinner.count() > 0 && spinner.first().isVisible()) {
                        return false;
                    }
                    return stockTableBodyRows().count() > 0;
                },
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /**
     * Asserts the stock table has rows; attaches a screenshot to Allure before failing
     * so diagnostics are available even when the assertion runs inside an Allure step.
     */
    public UnitManagementPage assertHasStockRows() {
        try {
            waitForStockRows();
        } catch (RuntimeException e) {
            int count = stockTableBodyRows().count();
            log.warn("Stock table empty after wait (count={}, url={})", count, page.url());
            attachScreenshot("Empty stock table");
            throw new AssertionError(String.format(
                    "Таблиця «Залишки» не містить рядків (count=%d, url=%s)", count, page.url()), e);
        }
        return this;
    }

    public UnitManagementPage assertTableHeadersVisible() {
        page.locator("table thead th")
                .filter(new Locator.FilterOptions().setHasText("Ресурс"))
                .first()
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        page.locator("table thead th")
                .filter(new Locator.FilterOptions().setHasText(AMOUNT_HEADER))
                .first()
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Raw text from the quantity cell (e.g. "50 шт" or "50.5 кг"). */
    public String getResourceAmountText(String resourceName) {
        Locator row = resourceRow(resourceName).first();
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        Locator amountCell = row.locator("td").nth(columnIndexByHeader(AMOUNT_HEADER));
        return amountCell.innerText().trim().replaceAll("\\s+", " ");
    }

    /** Resolves a body-cell index from a stock table header label, so column order can shift. */
    private int columnIndexByHeader(String headerText) {
        Locator headers = stockTable().locator("thead th");
        int count = headers.count();
        for (int i = 0; i < count; i++) {
            Locator header = headers.nth(i);
            String text = normalizedText(header.innerText());
            if (matchesStockColumnHeader(header, headerText, text)) {
                return i;
            }
        }
        throw new IllegalStateException(
                "Column «" + headerText + "» not found in the stock table header. Present: "
                        + headers.allInnerTexts());
    }

    private static boolean matchesStockColumnHeader(Locator header, String label, String text) {
        return label.equals(text) || (AMOUNT_HEADER.equals(label)
                && text.startsWith(AMOUNT_HEADER + " ") && header.getByTestId("inventory-hint-total").count() == 1);
    }

    /** Parses numeric amount from the quantity cell. */
    public double getResourceAmount(String resourceName) {
        return parseAmountFromCellText(getResourceAmountText(resourceName));
    }

    /** Numeric value of the «Всього» column on the hierarchy inventory table. */
    public double getResourceTotalAmount(String resourceName) {
        Locator row = resourceRow(resourceName).first();
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        return parseAmountFromCellText(
                row.locator("td").nth(columnIndexByHeader("Всього")).innerText());
    }

    /** Quantity under a named location; resolves the header rather than a fixed cell index. */
    public double getResourceLocationAmount(String resourceName, String locationName) {
        List<String> headers = stockTable().locator("thead th").allInnerTexts();
        for (int i = 0; i < headers.size(); i++) {
            if (headers.get(i).contains(locationName)) {
                return parseAmountFromCellText(resourceRow(resourceName).first().locator("td").nth(i).innerText());
            }
        }
        throw new AssertionError("Location column not found: " + locationName + "; headers=" + headers);
    }

    /** Status text shown in the inventory row for a specific resource. */
    public boolean hasResourceStatusText(String resourceName, String statusText) {
        Locator status = resourceRow(resourceName).getByText(statusText);
        return status.count() > 0 && status.first().isVisible();
    }

    public UnitManagementPage assertResourceAmountVisible(String resourceName, double expected) {
        double actual = getResourceAmount(resourceName);
        if (Math.abs(actual - expected) > 0.01) {
            throw new AssertionError(String.format(
                    "Очікувалась кількість %.2f для «%s», на UI: %.2f (%s)",
                    expected, resourceName, actual, getResourceAmountText(resourceName)));
        }
        return this;
    }

    /** Exact names are required when several owned resources share the same long run prefix. */
    @io.qameta.allure.Step("UI: точний залишок ресурсу {resourceName} = {expected}")
    public UnitManagementPage assertExactResourceAmountVisible(String resourceName, double expected) {
        Locator row = exactResourceRow(resourceName);
        PlaywrightAssertions.assertThat(row).hasCount(1);
        row.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        double actual = parseAmountFromCellText(row.locator("td").nth(columnIndexByHeader(AMOUNT_HEADER)).innerText());
        io.qameta.allure.Allure.addAttachment("UI stock exact resource", resourceName + " = " + actual);
        org.assertj.core.api.Assertions.assertThat(actual).as("UI stock of exact resource %s", resourceName)
                .isCloseTo(expected, org.assertj.core.api.Assertions.within(0.0001));
        return this;
    }

    public boolean isExactResourceVisibleInTable(String resourceName) {
        return exactResourceRow(resourceName).count() > 0;
    }

    private Locator exactResourceRow(String resourceName) {
        return stockTableBodyRows().filter(new Locator.FilterOptions()
                .setHas(page.getByText(resourceName.trim(), new Page.GetByTextOptions().setExact(true))));
    }

    static double parseAmountFromCellText(String cellText) {
        if (cellText == null || cellText.isBlank()) {
            return 0.0;
        }
        String normalized = cellText.trim().replace(',', '.');
        java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile("(-?\\d+(?:\\.\\d+)?)")
                .matcher(normalized);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        throw new IllegalArgumentException("Cannot parse amount from: " + cellText);
    }

    public boolean isOpenInventoryButtonDisabled() {
        Locator btn = inventoryToggleButton(OPEN_INVENTORY_BUTTON_TEXT);
        return btn.isVisible() && btn.isDisabled();
    }

    /**
     * In «Всі локації» mode the session toggle is either hidden (no concrete storage)
     * or rendered disabled — both block opening a session.
     */
    public boolean isInventorySessionToggleBlocked() {
        if (!isOpenInventoryButtonVisible()) {
            return true;
        }
        return inventoryToggleButton(OPEN_INVENTORY_BUTTON_TEXT).isDisabled();
    }

    public String conductButtonTooltip() {
        conductButton().hover();
        Locator tip = page.locator("[role='tooltip']").filter(new Locator.FilterOptions()
                .setHasText(ADMIN_CONDUCT_TOOLTIP));
        if (tip.count() > 0 && tip.first().isVisible()) {
            return tip.first().innerText();
        }
        return "";
    }

    private Locator inventoryToggleButton(String label) {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(label));
    }

    private Locator conductButton() {
        return page.getByTestId("inventory-start");
    }

    private Locator exportToExcelButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(EXPORT_TO_EXCEL_BUTTON_TEXT));
    }

    private Locator copyButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(COPY_BUTTON_TEXT));
    }

    private Locator zeroStockSwitch() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText("Показувати нульові"))
                .locator("[role='switch']");
    }

    private Locator configureAlertsControl() {
        Locator button = page.getByRole(
                AriaRole.BUTTON, new Page.GetByRoleOptions().setName(StorageAlertsPage.CONFIGURE_BUTTON));
        if (button.count() > 0) {
            return button;
        }
        Locator link = page.getByRole(
                AriaRole.LINK, new Page.GetByRoleOptions().setName(StorageAlertsPage.CONFIGURE_BUTTON));
        if (link.count() > 0) {
            return link;
        }
        return page.getByText(StorageAlertsPage.CONFIGURE_BUTTON);
    }

    public record ExportDownloadResult(String suggestedFilename, long sizeBytes, Path path) {}

    /** Data rows only — the loading spinner is a single colSpan cell in tbody. */
    private Locator stockTableBodyRows() {
        return stockTable().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHas(page.locator("td:nth-child(2)")));
    }

    private Locator stockTable() {
        return page.locator("table").filter(new Locator.FilterOptions()
                .setHas(page.locator("thead th").filter(new Locator.FilterOptions().setHasText("Ресурс"))));
    }

    private Locator resourceRow(String resourceName) {
        return stockTableBodyRows().filter(new Locator.FilterOptions().setHasText(rowFilterNeedle(resourceName)));
    }

    private static String rowFilterNeedle(String resourceName) {
        String needle = resourceName.trim();
        return needle.length() > 24 ? needle.substring(0, 24) : needle;
    }

    private void waitForInventoryTableDuring(Runnable action) {
        try {
            page.waitForResponse(
                    response -> response.url().contains("/inventory")
                            && !response.url().contains("/status")
                            && !response.url().contains("/batches")
                            && !response.url().contains("/tag-statistics")
                            && "GET".equals(response.request().method())
                            && response.status() == 200,
                    action);
        } catch (Exception e) {
            log.warn("Inventory table response wait timed out: {}", e.getMessage());
            action.run();
            page.waitForTimeout(2000);
        }
    }
}
