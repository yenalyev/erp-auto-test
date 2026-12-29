package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import lombok.extern.slf4j.Slf4j;

import java.util.regex.Pattern;

@Slf4j
public class RelocationCreateInputPage extends BasePage {

    public static final String PATH = "/relocation/create-input";
    private static final String TITLE = "Отримано";
    private static final String SUBMIT = "Підтвердити";
    private static final String ADD_POSITION = "Додати позицію";
    private static final String RESOURCE_PLACEHOLDER = "Оберіть ресурс...";
    private static final String RESOURCE_SEARCH_PLACEHOLDER = "Пошук...";
    private static final String QUANTITY_PLACEHOLDER = "Кількість";
    private static final String ACCOUNTING_SEARCH_PLACEHOLDER = "Пошук або нова назва...";
    private static final String PAID_TOTAL_LABEL = "Сплачена сума";

    public RelocationCreateInputPage(Page page) {
        super(page);
    }

    public RelocationCreateInputPage waitForLoaded() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(TITLE))
                .waitFor();
        return this;
    }

    public RelocationCreateInputPage fillInvoiceNumber(String invoiceNumber) {
        page.locator("div.space-y-2")
                .filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText("№ Накладної"))
                .locator("input")
                .fill(invoiceNumber);
        return this;
    }

    public RelocationCreateInputPage fillDescription(String description) {
        page.getByLabel("Примітки").fill(description);
        return this;
    }

    public RelocationCreateInputPage fillDate(String isoDate) {
        selectCalendarDate(page.getByTestId("relocation-input-date"), java.time.LocalDate.parse(isoDate));
        return this;
    }

    public RelocationCreateInputPage selectSourceByName(String name) {
        Locator source = page.getByPlaceholder("Оберіть склад...");
        source.click();
        source.fill(name);
        waitForComboboxOptionsSettled();
        page.locator("[data-slot='combobox-item']")
                .filter(new Locator.FilterOptions().setHasText(name))
                .first().click();
        return this;
    }

    public RelocationCreateInputPage selectResourceByName(String resourceNamePart) {
        return selectResourceByName(0, resourceNamePart);
    }

    public RelocationCreateInputPage selectResourceByName(int rowIndex, String resourceNamePart) {
        String normalizedName = resourceNamePart.trim();
        String searchTerm = normalizedName.length() > 12
                ? normalizedName.substring(0, 12)
                : normalizedName;
        Locator resourceTrigger = productRow(rowIndex)
                .getByRole(AriaRole.COMBOBOX)
                .first();
        resourceTrigger.click();
        page.locator("input[placeholder='" + RESOURCE_SEARCH_PLACEHOLDER + "']:visible")
                .last()
                .fill(searchTerm);
        waitForComboboxOptionsSettled();
        Locator matching = page.getByRole(AriaRole.OPTION)
                .filter(new Locator.FilterOptions().setHasText(normalizedName));
        matching.first().waitFor(new Locator.WaitForOptions().setTimeout(uiTimeoutMs()));
        matching.first().click();
        return this;
    }

    public RelocationCreateInputPage fillQuantity(int rowIndex, String amount) {
        page.getByPlaceholder(QUANTITY_PLACEHOLDER).nth(rowIndex).fill(amount);
        return this;
    }

    public RelocationCreateInputPage fillPaidAmount(int rowIndex, String amount) {
        paidAmountInput(rowIndex).fill(amount);
        return this;
    }

    public RelocationCreateInputPage typePaidAmount(int rowIndex, String amount) {
        paidAmountInput(rowIndex).fill("");
        paidAmountInput(rowIndex).pressSequentially(amount);
        return this;
    }

    /** Uses browser copy/paste shortcuts so the application's real paste handler runs. */
    public RelocationCreateInputPage pastePaidAmount(int rowIndex, String text, boolean replaceAll) {
        try (Page source = page.context().newPage()) {
            source.setContent("<textarea aria-label='Clipboard source'></textarea>");
            Locator clipboard = source.getByLabel("Clipboard source");
            clipboard.fill(text);
            clipboard.press("ControlOrMeta+A");
            clipboard.press("ControlOrMeta+C");
        }
        Locator input = paidAmountInput(rowIndex);
        input.focus();
        if (replaceAll) input.press("ControlOrMeta+A");
        else input.press("End");
        input.press("ControlOrMeta+V");
        return this;
    }

    public boolean isPaidAmountVisible(int rowIndex) {
        return paidAmountInput(rowIndex).isVisible();
    }

    public String paidAmountPlaceholder(int rowIndex) {
        return paidAmountInput(rowIndex).getAttribute("placeholder");
    }

    public String paidAmountValue(int rowIndex) {
        return paidAmountInput(rowIndex).inputValue();
    }

    public boolean isAccountingSelectVisible(int rowIndex) {
        return accountingSelect(rowIndex).isVisible();
    }

    public RelocationCreateInputPage openAccountingSelect(int rowIndex) {
        accountingSelect(rowIndex).click();
        return this;
    }

    public boolean isAccountingSearchPlaceholderVisible() {
        Locator search = page.getByPlaceholder(ACCOUNTING_SEARCH_PLACEHOLDER);
        return search.count() > 0 && search.last().isVisible();
    }

    public RelocationCreateInputPage selectAccountingName(int rowIndex, String accountingName) {
        return selectAccountingNameExact(rowIndex, accountingName);
    }

    public RelocationCreateInputPage selectAccountingNameExact(int rowIndex, String accountingName) {
        accountingSelect(rowIndex).click();
        page.getByPlaceholder(ACCOUNTING_SEARCH_PLACEHOLDER).fill(accountingName.trim());
        waitForComboboxOptionsSettled();
        page.getByRole(AriaRole.OPTION,
                        new Page.GetByRoleOptions().setName(accountingName.trim()).setExact(true))
                .first()
                .click();
        return this;
    }

    public RelocationCreateInputPage clickAddPosition() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(ADD_POSITION)).click();
        return this;
    }

    public int productRowCount() {
        return productRowNumberSpans().count();
    }

    public boolean isSubmitEnabled() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(SUBMIT)).isEnabled();
    }

    public boolean isDuplicateAccountingErrorVisible() {
        Locator error = page.getByText(Pattern.compile(
                "Ця бухгалтерська назва вже є в ряд(?:ку|ках).*Оберіть іншу\\."));
        return error.count() > 0 && error.first().isVisible();
    }

    public boolean isPaidTotalVisible() {
        Locator paidTotal = paidTotalInput();
        return paidTotal.count() > 0 && paidTotal.isVisible();
    }

    public boolean isPaidTotalLabelVisible() {
        Locator label = paidTotalInput().locator("xpath=preceding-sibling::label");
        return label.count() > 0 && label.isVisible()
                && label.innerText().contains(PAID_TOTAL_LABEL);
    }

    public String paidTotalValue() {
        return paidTotalInput().inputValue();
    }

    public RelocationPage submit() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(SUBMIT)).click();
        return new RelocationPage(page);
    }

    private Locator paidAmountInput(int rowIndex) {
        return page.getByTestId("relocation-item-" + rowIndex + "-paid-amount");
    }

    private Locator paidTotalInput() {
        return page.getByTestId("relocation-input-paid-amount");
    }

    private Locator accountingSelect(int rowIndex) {
        return page.getByTestId("relocation-item-" + rowIndex + "-acc-resource");
    }

    private Locator productRow(int rowIndex) {
        return productRowNumberSpans().nth(rowIndex).locator("xpath=parent::div");
    }

    private Locator productRowNumberSpans() {
        return page.locator("span.text-sm.text-gray-400")
                .filter(new Locator.FilterOptions().setHasText(Pattern.compile("^\\d+\\.$")));
    }
}
