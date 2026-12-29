package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.FilePayload;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class InvoiceImportPage extends BasePage {
    public InvoiceImportPage(Page page) { super(page); }
    @Step("UI: open real receive form and upload invoice via file input")
    public InvoiceImportPage open() {
        page.navigate(ConfigProvider.getBaseUrl()+RelocationCreateInputPage.PATH);
        new RelocationCreateInputPage(page).waitForLoaded();
        assertThat(page.getByTestId("invoice-import-open")).isEnabled();
        return this;
    }
    public void upload(byte[] bytes,String filename) {
        page.getByTestId("invoice-import-file").setInputFiles(new FilePayload(filename,"application/octet-stream",bytes));
    }
    public Locator dialog() { return page.getByTestId("invoice-import-dialog"); }
    public Locator field(String suffix) { return page.getByTestId("invoice-import-"+suffix); }
    @Step("UI: select own source in the import dialog")
    public void source(String name) {
        var input=field("from"); input.click(); input.fill(name);
        page.locator("[data-slot='combobox-item']").filter(new Locator.FilterOptions().setHasText(name)).first().click();
    }

    public void setInvoiceDate(java.time.LocalDate date) {
        selectCalendarDate(page.getByTestId("relocation-input-invoice-date"), date);
    }
}
