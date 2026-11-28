package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.util.regex.Pattern;

/**
 * Page Object for production create wizard (tk-ui {@code ProductionCreateProductMainPage}).
 * URL: /production/createProduction
 */
@Slf4j
public class ProductionCreateFormPage extends BasePage {

    public static final String PATH = "/production/createProduction";

    private static final Pattern CREATE_API_PATH = Pattern.compile("/api/v1/productions/\\d+$");
    private static final String PAGE_HEADING = "Запис про виготовлення";
    private static final String ALT_SECTION_TITLE = "Альтернативні ресурси";
    private static final String PRODUCT_LABEL = "Оберіть продукт...";
    private static final String TECH_MAP_LABEL = "Тех. карта";
    private static final String AMOUNT_LABEL = "Кількість";
    private static final String BATCH_LABEL = "Номер партії";
    private static final String EMPTY_ALT_OPTION = "Оберіть ресурс...";
    private static final String COMBOBOX_ITEM_SELECTOR = "[data-slot='combobox-item']";

    public ProductionCreateFormPage(Page page) {
        super(page);
    }

    public ProductionCreateFormPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + PATH, "Запис про виготовлення");
        return waitForLoaded();
    }

    public ProductionCreateFormPage openForStorage(long storageId) {
        navigateTo(ConfigProvider.getBaseUrl() + PATH + "?storageId=" + storageId, "Запис про виготовлення");
        return waitForLoaded();
    }

    public ProductionCreateFormPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_HEADING))
                .waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        page.waitForTimeout(500);
        return this;
    }

    public ProductionCreateFormPage ensureShiftSelected() {
        page.waitForCondition(() -> !page.getByText("Завантаження змін...").isVisible(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));

        Locator shiftTrigger = shiftTrigger();
        shiftTrigger.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        Locator selectedValue = selectedShift();
        String value = selectedValue.innerText().trim();
        if (value.isEmpty() || value.equals("Оберіть зміну")) {
            shiftTrigger.click();
            page.getByRole(AriaRole.OPTION)
                    .filter(new Locator.FilterOptions().setHasNotText("Оберіть зміну"))
                    .first().click();
            page.waitForCondition(() -> !selectedValue.innerText().trim().equals("Оберіть зміну"),
                    new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        }
        return this;
    }

    public Locator selectedShift() {
        return shiftTrigger().locator("[data-slot='select-value']");
    }

    private Locator shiftTrigger() {
        return page.locator("form [data-slot='select-trigger']").first();
    }

    public ProductionCreateFormPage selectProduct(String productName) {
        String trimmed = productName.trim();
        String term = trimmed.length() <= 12 ? trimmed : trimmed.substring(0, 12);

        Locator productInput = page.getByPlaceholder(PRODUCT_LABEL);
        productInput.waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        page.waitForCondition(
                () -> productInput.isEnabled(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        productInput.click();
        productInput.fill(term);
        waitForComboboxOptionsSettled();

        page.locator(COMBOBOX_ITEM_SELECTOR)
                .filter(new Locator.FilterOptions().setHasText(trimmed))
                .first()
                .click();

        // After productId is set, techMapList loads. A single map is auto-selected; with multiple maps
        // the placeholder remains selected, so the populated options are the readiness signal.
        page.waitForCondition(
                () -> {
                    Locator select = techMapSelect();
                    if (select.count() == 0) {
                        return false;
                    }
                    String value = select.first().inputValue();
                    return value != null && !value.isBlank()
                            || select.first().locator("option").count() > 1;
                },
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /**
     * Selects tech map by label. When the product has exactly one map, tk-ui {@code SelectField}
     * auto-selects it and keeps the control disabled — then this is a no-op wait for load.
     */
    public ProductionCreateFormPage selectTechMap(String techMapName) {
        Locator select = techMapSelect();
        page.waitForCondition(
                () -> {
                    if (select.count() == 0) {
                        return false;
                    }
                    Locator first = select.first();
                    if (first.isEnabled()) {
                        return true;
                    }
                    String value = first.inputValue();
                    return value != null && !value.isBlank();
                },
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));

        if (select.first().isEnabled()) {
            select.first().selectOption(new SelectOption().setLabel(techMapName));
        }
        // Wait until tech-map GET populates groups (alt section) or fixed inputs.
        page.waitForCondition(
                () -> isAlternativeResourcesSectionVisible()
                        || page.getByText("Витрати ресурсів").count() > 0
                        && page.getByText("Витрати ресурсів").first().isVisible(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    private Locator amountInput() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(AMOUNT_LABEL))
                .locator("xpath=following-sibling::input[1]");
    }

    private Locator techMapSelect() {
        Locator byLabel = page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(TECH_MAP_LABEL))
                .locator("xpath=following-sibling::select[1]");
        if (byLabel.count() > 0) {
            return byLabel;
        }
        return page.locator("select").filter(new Locator.FilterOptions()
                .setHas(page.locator("option").filter(new Locator.FilterOptions()
                        .setHasText("Оберіть тех. карту"))));
    }

    public ProductionCreateFormPage fillAmount(String amount) {
        amountInput().first().fill(amount);
        return this;
    }

    public ProductionCreateFormPage fillRuns(String runs) {
        page.locator("input[data-testid^='production-create-'][data-testid$='-runs']").fill(runs);
        return this;
    }

    public Locator outputAmount(long resourceId) {
        return page.locator("[data-testid^='production-create-'][data-testid$='-output-" + resourceId + "-amount']");
    }

    public Locator outputBatch(long resourceId) {
        Locator outputRow = outputAmount(resourceId).locator("xpath=../..");
        return outputRow.locator("input[data-testid$='-batch-number']");
    }

    public ProductionCreateFormPage fillBatchNumber(String batchNumber) {
        Locator input = batchNumberInput();
        input.fill(batchNumber);
        return this;
    }

    public String getBatchNumber() {
        return batchNumberInput().inputValue();
    }

    public String getDate() {
        return dateInput().inputValue();
    }

    public ProductionCreateFormPage fillDate(String date) {
        dateInput().fill(date);
        return this;
    }

    private Locator dateInput() {
        return page.locator("label").filter(new Locator.FilterOptions().setHasText("Дата"))
                .locator("xpath=following-sibling::input[1]").first();
    }

    public ProductionCreateFormPage selectTechMapById(long id) {
        if (String.valueOf(id).equals(techMapSelect().first().inputValue())) {
            return this;
        }
        page.waitForResponse(r -> r.request().method().equals("GET")
                        && r.url().contains("/technological-maps/" + id),
                () -> techMapSelect().first().selectOption(String.valueOf(id)));
        page.waitForCondition(() -> techMapSelect().first().inputValue().equals(String.valueOf(id)),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public ProductionCreateFormPage waitForBatchNumber(String expected) {
        page.waitForCondition(() -> expected.equals(getBatchNumber()),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    /** Returns the server response before navigation, so callers can track all created IDs for cleanup. */
    public Response submitAndCapture() {
        waitUntilSubmitEnabled();
        return page.waitForResponse(
                r -> isCreateRequest(r.request()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()), submitButton()::click);
    }

    public static boolean isCreateRequest(Request request) {
        return "POST".equals(request.method()) && CREATE_API_PATH.matcher(URI.create(request.url()).getPath()).find();
    }

    public boolean hasRawInputBatchOption(String resourceName, java.util.UUID batchUuid) {
        return page.locator("select option[value='" + batchUuid + "']").count() > 0;
    }

    public ProductionCreateFormPage selectRawInputBatch(String resourceName, java.util.UUID batchUuid) {
        page.locator("select option[value='" + batchUuid + "']")
                .first().locator("xpath=..").selectOption(batchUuid.toString());
        return this;
    }

    public ProductionCreateFormPage waitForBatchRecipeLock(String batchNumber) {
        page.waitForCondition(
                () -> getBatchRecipeHint().contains(batchNumber) && isTechMapDisabled(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public ProductionCreateFormPage waitForBatchRecipeUnlock() {
        page.waitForCondition(
                () -> getBatchRecipeHint().isBlank() && !isTechMapDisabled(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isTechMapDisabled() {
        Locator select = techMapSelect().first();
        return select.count() == 0 || select.isDisabled();
    }

    public String getSelectedTechMapLabel() {
        return techMapSelect().first().locator("option:checked").innerText().trim();
    }

    public String getBatchRecipeHint() {
        Locator hint = page.locator("p")
                .filter(new Locator.FilterOptions().setHasText("Техкарту визначено партією"));
        return hint.count() > 0 && hint.first().isVisible() ? hint.first().innerText().trim() : "";
    }

    public boolean isAlternativeSelectionDisabled(String groupName) {
        return alternativeSelectForGroup(groupName).isDisabled();
    }

    private Locator batchNumberInput() {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(BATCH_LABEL))
                .locator("xpath=following-sibling::input[1]")
                .first();
    }

    public boolean isAlternativeResourcesSectionVisible() {
        Locator heading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(ALT_SECTION_TITLE));
        if (heading.count() > 0 && heading.first().isVisible()) {
            return true;
        }
        Locator h4 = page.locator("h4").filter(new Locator.FilterOptions().setHasText(ALT_SECTION_TITLE));
        return h4.count() > 0 && h4.first().isVisible();
    }

    public String getSelectedAlternativeResourceLabel(String groupName) {
        Locator select = alternativeSelectForGroup(groupName);
        return select.locator("option:checked").innerText().trim();
    }

    public ProductionCreateFormPage selectAlternativeResource(String groupName, String optionLabelSubstring) {
        Locator select = alternativeSelectForGroup(groupName);
        Locator option = select.locator("option").filter(new Locator.FilterOptions()
                .setHasText(optionLabelSubstring));
        String value = option.first().getAttribute("value");
        select.selectOption(value);
        page.waitForTimeout(200);
        return this;
    }

    public ProductionCreateFormPage clearAlternativeSelection(String groupName) {
        Locator select = alternativeSelectForGroup(groupName);
        Locator option = select.locator("option").filter(new Locator.FilterOptions()
                .setHasText(EMPTY_ALT_OPTION));
        String value = option.first().getAttribute("value");
        select.selectOption(value != null ? value : "");
        page.waitForTimeout(200);
        return this;
    }

    public boolean isSubmitEnabled() {
        Locator button = submitButton();
        if (!button.isVisible()) {
            return false;
        }
        return button.isEnabled();
    }

    public boolean hasStockErrorBanner() {
        return page.getByText("Помилка залишків:").count() > 0
                && page.getByText("Помилка залишків:").first().isVisible();
    }

    public boolean hasStockErrorContaining(String resourceNameFragment) {
        if (!hasStockErrorBanner()) {
            return false;
        }
        return page.locator("ul li")
                .filter(new Locator.FilterOptions().setHasText(resourceNameFragment))
                .count() > 0;
    }

    public java.util.List<String> getStockErrorTexts() {
        if (!hasStockErrorBanner()) {
            return java.util.List.of();
        }
        return page.locator("div.bg-red-50 ul li").allInnerTexts().stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    public ProductionCreateFormPage submit() {
        submitButton().click();
        page.waitForTimeout(1000);
        return this;
    }

    /** Leave the rejected form through the same link as a user, discarding its stale batch number. */
    public ProductionCreateFormPage cancel() {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
        page.waitForURL(url -> url.endsWith("/production"));
        return this;
    }

    public ProductionCreateFormPage waitUntilSubmitEnabled() {
        page.waitForCondition(this::isSubmitEnabled,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public ProductionCreateFormPage submitExpectSuccess() {
        Response response = page.waitForResponse(
                r -> isCreateRequest(r.request()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                submitButton()::click);
        if (response.status() < 200 || response.status() >= 300) {
            throw new IllegalStateException("Create production failed: HTTP " + response.status()
                    + ", body=" + response.text());
        }
        page.waitForURL(url -> url.contains("/production") && !url.contains("createProduction"),
                new Page.WaitForURLOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isOnProductionJournal() {
        return page.url().contains("/production") && !page.url().contains("createProduction");
    }

    private Locator submitButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти всі"));
    }

    private Locator alternativeSelectForGroup(String groupName) {
        return page.locator("label")
                .filter(new Locator.FilterOptions().setHasText(groupName))
                .locator("xpath=following-sibling::select[1]");
    }
}
