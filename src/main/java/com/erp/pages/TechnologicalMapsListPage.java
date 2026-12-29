package com.erp.pages;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Page Object for technological maps list (tk-ui {@code TechnologicalMapsListPage.tsx}).
 * URL: /technological-maps
 */
@Slf4j
public class TechnologicalMapsListPage extends BasePage {

    public static final String PATH = "/technological-maps";

    private static final String PAGE_TITLE = "Техкарти";
    private static final String CALCULATOR_BUTTON = "Калькулятор розхідників";
    private static final String ALL_LOCATIONS_TOOLTIP = "Оберіть конкретну локацію для виконання дії";
    private static final String PRODUCT_FILTER_ID = "technological-maps-filter-product";
    private static final String NAME_FILTER_ID = "technological-maps-filter-name";
    private static final String INGREDIENT_FILTER_ID = "technological-maps-filter-ingredient";
    private static final String LOADING_TEXT = "Завантаження...";
    private static final String EMPTY_ID = "technological-maps-empty";
    private static final String NOTES_COLUMN_HEADER = "Примітки";
    private static final String NOTES_EDIT_BUTTON_LABEL = "Редагувати примітки";
    private static final String NOTES_DIALOG_PLACEHOLDER = "Введіть примітки...";
    private static final String NOTES_SAVE_BUTTON = "Зберегти";
    private static final int SEARCH_DEBOUNCE_BUFFER_MS = 450;
    private static final Pattern TAG_BADGE_PATTERN = Pattern.compile("(#\\S+) \\((\\d+)\\)");

    public TechnologicalMapsListPage(Page page) {
        super(page);
    }

    public TechnologicalMapsListPage open() {
        page.navigate(ConfigProvider.getBaseUrl() + PATH);
        return waitForLoaded();
    }

    public TechnologicalMapsListPage openForStorage(long storageId) {
        String url = ConfigProvider.getBaseUrl() + PATH;
        page.navigate(url);
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.evaluate("localStorage.setItem('selectedStorageId', '" + storageId + "');");
        waitForTechMapsDuring(page::reload);
        return waitForLoaded();
    }

    public TechnologicalMapsListPage openAllLocations() {
        String url = ConfigProvider.getBaseUrl() + PATH;
        page.navigate(url);
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.evaluate("localStorage.setItem('selectedStorageId', 'all');");
        try {
            waitForTechMapsDuring(page::reload);
        } catch (com.microsoft.playwright.PlaywrightException e) {
            log.debug("Tech maps reload on «Всі локації» did not wait for list API: {}", e.getMessage());
            page.reload();
        }
        return waitForLoaded();
    }

    public boolean isCalculatorButtonEnabled() {
        Locator button = calculatorButton();
        return button.count() > 0 && button.isEnabled();
    }

    public boolean isCalculatorButtonVisible() {
        Locator button = calculatorButton();
        return button.count() > 0 && button.isVisible();
    }

    /**
     * Hover the TooltipTrigger wrapper (disabled button itself does not receive pointer events).
     */
    public String calculatorDisabledTooltip() {
        Locator button = calculatorButton();
        button.locator("xpath=ancestor::span[1]").or(button).first().hover();
        Locator tip = page.locator("[role='tooltip']").filter(new Locator.FilterOptions()
                .setHasText(ALL_LOCATIONS_TOOLTIP));
        tip.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return tip.first().innerText().trim();
    }

    public ResourceCalculatorPage openCalculator() {
        calculatorButton().click();
        ResourceCalculatorPage calculator = new ResourceCalculatorPage(page);
        calculator.waitForTitle();
        return calculator;
    }

    private Locator calculatorButton() {
        Locator byRole = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(CALCULATOR_BUTTON));
        if (byRole.count() > 0) {
            return byRole.first();
        }
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(CALCULATOR_BUTTON)).first();
    }

    public TechnologicalMapsListPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_TITLE))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        page.getByTestId(PRODUCT_FILTER_ID)
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        waitForTableSettled();
        return this;
    }

    public boolean isPageTitleVisible() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_TITLE)).isVisible();
    }

    public Locator exportExcelButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Експорт в Excel").setExact(true));
    }

    public byte[] downloadExcel() throws IOException {
        return UiDownloadAssertions.downloadXlsx(page, exportExcelButton(), ApiEndpointDefinition.EXPORT_FILTERED_TECH_MAPS_GET);
    }

    public TechnologicalMapsListPage filterArchived() {
        waitForTechMapsDuring(() -> {
            page.getByRole(AriaRole.COMBOBOX).filter(new Locator.FilterOptions().setHasText("Активні")).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions()
                    .setName(java.util.regex.Pattern.compile("^(Архівні|Неактивні)$"))).click();
        });
        waitForTableSettled();
        return this;
    }

    public TechnologicalMapsListPage filterActive() {
        waitForTechMapsDuring(() -> {
            page.getByRole(AriaRole.COMBOBOX).filter(new Locator.FilterOptions()
                    .setHasText(Pattern.compile("Архівні|Неактивні"))).click();
            page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Активні").setExact(true)).click();
        });
        waitForTableSettled();
        return this;
    }

    public TechnologicalMapsListPage archiveTechMap(long id) {
        page.getByTestId("technological-map-row-" + id + "-menu").click();
        page.getByTestId("technological-map-row-" + id + "-archive").click();
        String path = ApiEndpointDefinition.TECH_MAP_DEACTIVATE.getPath().split("\\?")[0]
                .replace("{id}", Long.toString(id));
        var response = page.waitForResponse(r -> "DELETE".equals(r.request().method())
                        && java.net.URI.create(r.url()).getPath().endsWith(path),
                () -> page.getByTestId("technological-maps-deactivate-dialog-confirm").click());
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isIn(200, 204);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.getByTestId("technological-map-row-" + id)).hasCount(0);
        return waitForTableSettled();
    }

    public boolean isProductSearchVisible() {
        return productSearchInput().isVisible();
    }

    public boolean isIngredientSearchVisible() {
        return ingredientSearchInput().isVisible();
    }

    public boolean isNewTechMapButtonVisible() {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Нова тех. карта")).isVisible()
                || page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Нова тех. карта")).isVisible();
    }

    public TechnologicalMapsListPage filterByProduct(String productTerm) {
        runSearchFilterAction(() -> productSearchInput().fill(productTerm));
        return this;
    }

    public TechnologicalMapsListPage filterByName(String nameTerm) {
        runSearchFilterAction(() -> page.getByTestId(NAME_FILTER_ID).fill(nameTerm));
        return this;
    }

    public Locator categoryFilter() {
        return page.getByTestId("technological-maps-filter-categories");
    }

    public TechnologicalMapsListPage toggleProductCategory(long categoryId, String categoryName) {
        Locator input = page.getByTestId("technological-maps-filter-categories-input");
        input.click();
        input.fill(categoryName);
        waitForCategoryListChange(() ->
                page.getByTestId("technological-maps-filter-categories-item-" + categoryId).click());
        input.press("Escape");
        return this;
    }

    public TechnologicalMapsListPage clearProductCategories() {
        Locator remove = categoryFilter().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Прибрати").setExact(true));
        while (remove.count() > 0) {
            waitForCategoryListChange(() -> remove.first().click());
        }
        return this;
    }

    private void waitForCategoryListChange(Runnable action) {
        var response = page.waitForResponse(r ->
                java.net.URI.create(r.url()).getPath().endsWith("/api/v1/technological-maps")
                        && "GET".equals(r.request().method()), action);
        if (response.status() != 200) {
            throw new AssertionError("Category list request returned " + response.status());
        }
        waitForTableSettled();
    }

    public Locator attachmentsButton(long techMapId) {
        return page.getByTestId("technological-map-row-" + techMapId + "-attachments");
    }

    public String attachmentsColumnTitle(long techMapId) {
        Locator cell = attachmentsButton(techMapId).locator("xpath=ancestor::td[1]");
        int column = cell.locator("xpath=preceding-sibling::td").count();
        return cell.locator("xpath=ancestor::table[1]").locator("thead th").nth(column).innerText().trim();
    }

    public Locator attachmentsDialog() {
        return page.getByTestId("technological-map-attachments-dialog");
    }

    public TechnologicalMapsListPage openAttachments(long techMapId) {
        attachmentsButton(techMapId).click();
        attachmentsDialog().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return this;
    }

    public Locator attachmentDownloadLink(String attachmentId) {
        return attachmentsDialog().getByTestId("technological-map-attachments-" + attachmentId + "-download");
    }

    public Locator attachmentDownloadControls() {
        return attachmentsDialog().locator("[data-testid^='technological-map-attachments-'][data-testid$='-download']");
    }

    public com.microsoft.playwright.Download downloadAttachment(String attachmentId) {
        return page.waitForDownload(() -> attachmentDownloadLink(attachmentId).click());
    }

    public void closeAttachments() {
        attachmentsDialog().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Close").setExact(true)).click();
        attachmentsDialog().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }

    public TechnologicalMapsListPage filterByIngredient(String ingredientTerm) {
        runSearchFilterAction(() -> ingredientSearchInput().fill(ingredientTerm));
        return this;
    }

    public boolean isTechMapNameVisible(String techMapName) {
        return page.getByText(techMapName, new Page.GetByTextOptions().setExact(true)).count() > 0;
    }

    /** Use the row action so workspace-dependent availability is exercised. */
    public TechnologicalMapFormPage editTechMap(String techMapName) {
        clickTechMapAction(techMapName, "Редагувати");
        return new TechnologicalMapFormPage(page).waitForUpdateLoaded();
    }

    public TechnologicalMapFormPage editTechMap(long id) {
        clickTechMapAction(page.getByTestId("technological-map-row-" + id), "Редагувати");
        return new TechnologicalMapFormPage(page).waitForUpdateLoaded();
    }

    public TechnologicalMapFormPage cloneTechMap(String techMapName) {
        clickTechMapAction(techMapName, "Клонувати");
        return new TechnologicalMapFormPage(page).waitForCloneLoaded();
    }

    /** Does not assume the action can load a form in the selected workspace. */
    public void clickTechMapAction(String techMapName, String action) {
        clickTechMapAction(techMapRow(techMapName), action);
    }

    private void clickTechMapAction(Locator row, String action) {
        if (action.equals("Редагувати") || action.equals("Клонувати")) {
            row.getByTitle("Інші дії", new Locator.GetByTitleOptions().setExact(true)).click();
            page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName(action).setExact(true)).click();
        } else {
            row.getByTitle(action, new Locator.GetByTitleOptions().setExact(true)).click();
        }
    }

    public String waitForLocationHint(String locationName) {
        Locator toast = page.locator("[data-sonner-toast]").filter(new Locator.FilterOptions()
                .setHasText("Для вибраної Технологічної карти виберіть одну з наступних локацій: " + locationName));
        toast.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE).setTimeout(uiTimeoutMs()));
        return toast.first().innerText().trim();
    }

    private Locator techMapRow(String techMapName) {
        return page.locator("table tbody tr").filter(new Locator.FilterOptions()
                .setHas(page.getByText(techMapName, new Page.GetByTextOptions().setExact(true))));
    }

    public List<String> getDisplayedTechMapNames() {
        return page.locator("table tbody tr").all().stream()
                .map(this::techMapNameInRow)
                .filter(name -> !name.isBlank())
                .toList();
    }

    public boolean isEmptyStateVisible() {
        Locator empty = page.getByTestId(EMPTY_ID);
        return empty.count() > 0 && empty.first().isVisible();
    }

    public TechnologicalMapsListPage waitForTableSettled() {
        page.waitForCondition(() -> {
            Locator loading = page.getByText(LOADING_TEXT);
            if (loading.count() > 0 && loading.first().isVisible()) {
                return false;
            }
            Locator empty = page.getByTestId(EMPTY_ID);
            if (empty.count() > 0 && empty.first().isVisible()) {
                return true;
            }
            return page.locator("table tbody tr").count() > 0
                    || page.locator("table").count() > 0;
        }, new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    private void runSearchFilterAction(Runnable fillAction) {
        try {
            waitForTechMapsDuring(() -> {
                fillAction.run();
                page.waitForTimeout(SEARCH_DEBOUNCE_BUFFER_MS);
            });
        } catch (com.microsoft.playwright.PlaywrightException e) {
            log.debug("Tech maps filter did not trigger API response, applying filter anyway: {}", e.getMessage());
            fillAction.run();
            page.waitForTimeout(SEARCH_DEBOUNCE_BUFFER_MS);
        }
        waitForTableSettled();
    }

    private void waitForTechMapsDuring(Runnable action) {
        page.waitForResponse(
                response -> {
                    String url = response.url();
                    return url.contains("/technological-maps")
                            && !url.contains("/technological-maps/mode")
                            && !url.contains("/technological-maps/output-resources")
                            && !url.contains("/tag-statistics")
                            && !url.contains("/calculate-resource-usage")
                            && "GET".equals(response.request().method())
                            && response.status() < 500;
                },
                action);
    }

    public int findRowIndexByTechMapName(String techMapName) {
        Locator rows = page.locator("table tbody tr");
        int count = rows.count();
        for (int i = 0; i < count; i++) {
            String name = techMapNameInRow(rows.nth(i));
            if (techMapName.equals(name)) {
                return i;
            }
        }
        throw new IllegalStateException("Tech map row not found: " + techMapName);
    }

    private String techMapNameInRow(Locator row) {
        Locator name = row.locator("td:first-child > div > div:first-child > span:first-child");
        if (name.count() == 0) {
            return "";
        }
        return ((String) name.evaluate("span => span.firstChild?.textContent ?? ''"))
                .trim().replaceAll("\\s+", " ");
    }

    public String getNotesTextForRow(int rowIndex) {
        int notesColumnIndex = columnIndexByHeader(NOTES_COLUMN_HEADER);
        Locator notesCell = page.locator("table tbody tr")
                .nth(rowIndex)
                .locator("td")
                .nth(notesColumnIndex);
        Locator taggedText = notesCell.locator("[data-slot='tagged-text']");
        if (taggedText.count() > 0) {
            return textContent(taggedText.first());
        }
        return textContent(notesCell);
    }

    public List<String> getHighlightedTagsForRow(int rowIndex) {
        int notesColumnIndex = columnIndexByHeader(NOTES_COLUMN_HEADER);
        Locator tags = page.locator("table tbody tr")
                .nth(rowIndex)
                .locator("td")
                .nth(notesColumnIndex)
                .locator("[data-slot='tagged-text-tag']");
        List<String> result = new ArrayList<>();
        int count = tags.count();
        for (int i = 0; i < count; i++) {
            result.add(textContent(tags.nth(i)));
        }
        return result;
    }

    public TechnologicalMapsListPage openNotesEditorForTechMapName(String techMapName) {
        return openNotesEditorForRow(findRowIndexByTechMapName(techMapName));
    }

    public TechnologicalMapsListPage openNotesEditorForRow(int rowIndex) {
        int notesColumnIndex = columnIndexByHeader(NOTES_COLUMN_HEADER);
        page.locator("table tbody tr")
                .nth(rowIndex)
                .locator("td")
                .nth(notesColumnIndex)
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(NOTES_EDIT_BUTTON_LABEL))
                .click();
        page.getByRole(AriaRole.DIALOG)
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    public TechnologicalMapsListPage fillNotesDialog(String text) {
        page.getByPlaceholder(NOTES_DIALOG_PLACEHOLDER).fill(text);
        return this;
    }

    public TechnologicalMapsListPage saveNotesDialog() {
        page.waitForResponse(
                response -> response.url().contains("/technological-maps/")
                        && response.url().contains("/notes")
                        && "PATCH".equals(response.request().method()),
                () -> page.getByRole(AriaRole.DIALOG)
                        .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(NOTES_SAVE_BUTTON))
                        .click());
        page.getByRole(AriaRole.DIALOG)
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(uiTimeoutMs()));
        waitForTableSettled();
        return this;
    }

    public boolean isNotesColumnVisible() {
        try {
            columnIndexByHeader(NOTES_COLUMN_HEADER);
            return true;
        } catch (IllegalStateException e) {
            return false;
        }
    }

    /** Re-applies product filter to refresh tag-statistics toolbar after notes change. */
    public TechnologicalMapsListPage refreshTagStatistics(String productTerm) {
        if (productTerm == null || productTerm.isBlank()) {
            return this;
        }
        filterByProduct("");
        return filterByProduct(productTerm);
    }

    public List<String> getVisibleTagBadges() {
        List<String> badges = new ArrayList<>();
        Locator buttons = page.locator("button").filter(new Locator.FilterOptions().setHasText("#"));
        int count = buttons.count();
        for (int i = 0; i < count; i++) {
            String label = textContent(buttons.nth(i));
            Matcher matcher = TAG_BADGE_PATTERN.matcher(label);
            if (matcher.matches()) {
                badges.add(matcher.group(1));
            }
        }
        return badges;
    }

    public TechnologicalMapsListPage clickTagFilterBadge(String tag) {
        Locator badge = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(tag + " (")).first();
        badge.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        waitForTechMapsDuring(badge::click);
        waitForTableSettled();
        return this;
    }

    public boolean isTagBadgeVisible(String tag) {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(tag + " (")).count() > 0;
    }

    public boolean isTagBadgeSelected(String tag) {
        Locator badge = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(tag + " (")).first();
        if (badge.count() == 0) {
            return false;
        }
        String className = badge.getAttribute("class");
        return className != null && className.contains("ring-green-700");
    }

    public boolean rowWithTechMapNameIsVisible(String techMapName) {
        try {
            findRowIndexByTechMapName(techMapName);
            return true;
        } catch (IllegalStateException e) {
            return false;
        }
    }

    public Locator ingredientCell(long techMapId) {
        int columnIndex = columnIndexByHeader("Сировина");
        return page.getByTestId("technological-map-row-" + techMapId)
                .getByRole(AriaRole.CELL).nth(columnIndex);
    }

    private int columnIndexByHeader(String headerText) {
        Locator headers = page.locator("table thead th");
        int count = headers.count();
        for (int i = 0; i < count; i++) {
            if (headerText.equals(textContent(headers.nth(i)))) {
                return i;
            }
        }
        throw new IllegalStateException("Column header not found: " + headerText);
    }

    private static String textContent(Locator cell) {
        String text = cell.innerText();
        return text != null ? text.trim().replaceAll("\\s+", " ") : "";
    }

    private Locator productSearchInput() {
        return page.getByTestId(PRODUCT_FILTER_ID);
    }

    private Locator ingredientSearchInput() {
        return page.getByTestId(INGREDIENT_FILTER_ID);
    }
}
