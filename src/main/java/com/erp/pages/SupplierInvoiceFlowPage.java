package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SupplierInvoiceFlowPage extends BasePage {
    public SupplierInvoiceFlowPage(Page page) { super(page); }
    public Locator field(String suffix) { return page.getByTestId("supplier-invoice-"+suffix); }
    public Locator editableSum(String linePrefix) {
        return field(linePrefix+"-sum").and(page.locator("input, textarea, [contenteditable='true']"));
    }
    @Step("UI: measure invoice dialog horizontal bounds — {label}")
    @SuppressWarnings("unchecked")
    public java.util.List<String> horizontalLayoutProblems(String label) {
        assertThat(field("form-dialog")).isVisible();
        var report = (java.util.Map<String,Object>) field("form-dialog").evaluate("""
                dialog => {
                  const bounds = dialog.getBoundingClientRect();
                  const issues = [];
                  const controls = [];
                  if (dialog.scrollWidth > dialog.clientWidth + 1)
                    issues.push(`dialog scrollWidth=${dialog.scrollWidth}, clientWidth=${dialog.clientWidth}`);
                  if (bounds.left < -1 || bounds.right > innerWidth + 1)
                    issues.push(`dialog outside viewport: ${bounds.left}..${bounds.right}`);
                  for (const el of dialog.querySelectorAll('input, button, [role="combobox"]')) {
                    const r = el.getBoundingClientRect();
                    if (!r.width || !r.height || getComputedStyle(el).visibility === 'hidden') continue;
                    const id = el.dataset.testid || el.getAttribute('aria-label') || el.textContent.trim();
                    controls.push({id, left:r.left, right:r.right, width:r.width});
                    if (r.left < bounds.left - 1 || r.right > bounds.right + 1 ||
                        r.left < -1 || r.right > innerWidth + 1)
                      issues.push(`${id}: horizontal bounds ${r.left}..${r.right}`);
                  }
                  for (const el of dialog.querySelectorAll('*')) {
                    if (['auto','scroll'].includes(getComputedStyle(el).overflowX) &&
                        el.clientWidth && el.scrollWidth > el.clientWidth + 1)
                      issues.push(`${el.dataset.testid || el.tagName}: nested horizontal scroll ${el.scrollWidth}/${el.clientWidth}`);
                  }
                  return {viewport:innerWidth, clientWidth:dialog.clientWidth,
                    scrollWidth:dialog.scrollWidth, scrollLeft:dialog.scrollLeft, controls, issues};
                }
                """);
        io.qameta.allure.Allure.addAttachment(label, "application/json",
                new com.google.gson.Gson().toJson(report), ".json");
        return (java.util.List<String>) report.get("issues");
    }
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
    @Step("Обрати лише службу {id} для накладної")
    public void selectOnlyService(long id) {
        Locator target = field("form-service-" + id);
        target.check();
        for (Locator checked : page.locator("[data-testid^='supplier-invoice-form-service-'][aria-checked='true']").all()) {
            if (!checked.getAttribute("data-testid").equals(target.getAttribute("data-testid"))) checked.uncheck();
        }
        assertThat(target).isChecked();
    }

    @Step("UI: choose Create model for {name} in {linePrefix}")
    public void createModel(String linePrefix,String name) {
        field(linePrefix+"-item").getByRole(com.microsoft.playwright.options.AriaRole.COMBOBOX).click();
        page.getByPlaceholder("Пошук...",new Page.GetByPlaceholderOptions().setExact(true)).fill(name);
        var create=page.getByTestId("autocomplete-create");
        assertThat(create).hasText("Створити модель «"+name+"»");create.click();
        assertThat(field(linePrefix+"-item")).containsText(name);
        assertThat(field(linePrefix+"-item")).containsText("нова");
    }
    @Step("UI: select existing equipment model {name}")
    public void selectModel(String linePrefix,String name) {
        field(linePrefix+"-item").getByRole(com.microsoft.playwright.options.AriaRole.COMBOBOX).click();
        page.getByPlaceholder("Пошук...",new Page.GetByPlaceholderOptions().setExact(true)).fill(name);
        var option=page.getByRole(com.microsoft.playwright.options.AriaRole.OPTION,
                new Page.GetByRoleOptions().setName(name).setExact(true));
        assertThat(option).isVisible();assertThat(page.getByTestId("autocomplete-create")).hasCount(0);option.click();
        assertThat(field(linePrefix+"-item")).containsText(name);
    }
    @Step("UI: reopen invoice with required reason")
    public void reopen(String reason) {
        field("reopen").click(); assertThat(field("reopen-confirm")).isDisabled();
        field("reopen-reason").fill(reason); field("reopen-confirm").click();
        assertThat(field("reopen-dialog")).hasCount(0);
    }
}
