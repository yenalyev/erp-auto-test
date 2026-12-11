package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SupplierInvoiceFlowPage extends BasePage {
    public SupplierInvoiceFlowPage(Page page) { super(page); }
    public Locator field(String suffix) { return page.getByTestId("supplier-invoice-"+suffix); }
    @Step("UI: open supplier invoice registry")
    public SupplierInvoiceFlowPage registry() {
        page.navigate(ConfigProvider.getBaseUrl()+"/supplier-invoices");
        assertThat(field("list-create")).isVisible(); return this;
    }
    public SupplierInvoiceFlowPage card(long id) { page.navigate(ConfigProvider.getBaseUrl()+"/supplier-invoices/"+id); return this; }
    public void chooseSupplier(String name,long id) {
        field("form-supplier").click(); field("form-supplier").fill(name);
        field("form-supplier-"+id).click();
    }
    @Step("UI: reopen invoice with required reason")
    public void reopen(String reason) {
        field("reopen").click(); assertThat(field("reopen-confirm")).isDisabled();
        field("reopen-reason").fill(reason); field("reopen-confirm").click();
        assertThat(field("reopen-dialog")).hasCount(0);
    }
}
