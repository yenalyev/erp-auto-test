package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.util.List;

/** Column controls and row cells, scoped to the production journal table. */
public class ProductionLocationColumnPage extends BasePage {
    public ProductionLocationColumnPage(Page page) { super(page); }

    public List<String> headers() { return table().locator("thead th").allInnerTexts().stream().map(String::trim).toList(); }
    public List<String> rows() { return table().locator("tbody tr").allInnerTexts(); }
    public List<String> columnOptions() {
        openColumns();
        List<String> labels = page.getByRole(AriaRole.MENUITEMCHECKBOX).allInnerTexts();
        page.keyboard().press("Escape");
        return labels.stream().map(String::trim).toList();
    }

    @Step("Колонки → {label}: visible={visible}")
    public void setColumnVisible(String label, boolean visible) {
        openColumns();
        Locator item = page.getByRole(AriaRole.MENUITEMCHECKBOX,
                new Page.GetByRoleOptions().setName(label).setExact(true));
        item.waitFor();
        if (Boolean.parseBoolean(item.getAttribute("aria-checked")) != visible) item.click();
        page.keyboard().press("Escape");
        page.waitForCondition(() -> headers().contains(label) == visible);
    }

    public String locationForBatch(String batch) {
        int index = headers().indexOf("Локація");
        if (index < 0) return "<колонка відсутня>";
        return table().locator("tbody tr").filter(new Locator.FilterOptions().setHasText(batch))
                .locator("td").nth(index).innerText().trim();
    }

    @Step("Очікувати лише власні записи: {batches}")
    public void waitForBatches(List<String> batches) {
        page.waitForCondition(() -> {
            if (table().count() == 0) return false;
            List<String> actual = rows();
            return actual.size() == batches.size()
                    && batches.stream().allMatch(batch -> actual.stream().anyMatch(row -> row.contains(batch)));
        });
    }

    private Locator table() {
        // Sortable headers may include an accessible sort-button label after «Продукт».
        return page.locator("table").filter(new Locator.FilterOptions()
                .setHas(page.locator("thead th").filter(new Locator.FilterOptions().setHasText("Продукт")))).first();
    }

    private void openColumns() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Колонки").setExact(true)).click();
        page.getByRole(AriaRole.MENU).waitFor();
    }
}
