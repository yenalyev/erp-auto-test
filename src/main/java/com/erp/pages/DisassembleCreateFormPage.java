package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;

/** Form interactions for batch-number tests; operates the same selectors as the real create flow. */
public class DisassembleCreateFormPage extends BasePage {
    public DisassembleCreateFormPage(Page page) {
        super(page);
    }

    public DisassembleCreateFormPage open() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production/createDisassemble");
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Запис про розбір"))
                .waitFor();
        return this;
    }

    private Locator input(String label) {
        return page.locator("label").filter(new Locator.FilterOptions().setHasText(label))
                .locator("xpath=following-sibling::input[1]").first();
    }

    private Locator techMap() {
        return page.locator("label").filter(new Locator.FilterOptions().setHasText("Тех. карта"))
                .locator("xpath=following-sibling::select[1]").first();
    }

    public String getBatchNumber() { return input("Номер партії").inputValue(); }
    public String getDate() { return input("Дата розбирання").inputValue(); }

    public DisassembleCreateFormPage fillDate(String value) {
        input("Дата розбирання").fill(value);
        return this;
    }

    public DisassembleCreateFormPage fillBatchNumber(String value) {
        input("Номер партії").fill(value);
        return this;
    }

    public DisassembleCreateFormPage fillAmount(String value) {
        input("Кількість").fill(value);
        return this;
    }

    /** Disassembly records the actual output quantity independently of the number of items taken apart. */
    public DisassembleCreateFormPage fillOutputTotal(String resourceName, String value) {
        page.getByText(resourceName.trim(), new Page.GetByTextOptions().setExact(true))
                .locator("xpath=ancestor::div[.//input[@type='number']][1]")
                .locator("input[type='number']").fill(value);
        return this;
    }

    public DisassembleCreateFormPage selectProduct(String name) {
        Locator product = page.getByPlaceholder("Оберіть продукт...");
        product.fill(name.substring(0, Math.min(12, name.length())));
        page.locator("[data-slot='combobox-item']")
                .filter(new Locator.FilterOptions().setHasText(name.trim())).first().click();
        page.waitForCondition(() -> techMap().locator("option").count() > 1
                        || !techMap().inputValue().isBlank(),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public DisassembleCreateFormPage selectTechMap(long id) {
        if (String.valueOf(id).equals(techMap().inputValue())) {
            return this;
        }
        page.waitForResponse(r -> r.request().method().equals("GET")
                        && r.url().contains("/technological-maps/" + id),
                () -> techMap().selectOption(String.valueOf(id)));
        return this;
    }

    public DisassembleCreateFormPage waitForBatchNumber(String value) {
        page.waitForCondition(() -> value.equals(getBatchNumber()),
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return this;
    }

    public Response submitAndCapture() {
        Locator save = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти всі"));
        page.waitForCondition(save::isEnabled,
                new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        return page.waitForResponse(r -> r.request().method().equals("POST")
                        && r.url().contains("/disassemble/"),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()), save::click);
    }
}
