package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Actual list pages; assertions use row-specific weight test IDs shipped by Forgejo. */
public class ProductWeightPage extends BasePage {
    public ProductWeightPage(Page page) { super(page); }

    public ProductWeightPage resources(long storageId, String name) {
        new ResourcesListPage(page).open(storageId).searchAndWait(name);
        assertThat(row(name)).isVisible();
        return this;
    }

    public ProductWeightPage inventory(String name) {
        navigateTo(ConfigProvider.getBaseUrl() + "/inventory", "Залишки — вага виробів");
        assertThat(row(name)).isVisible();
        return this;
    }

    public Locator resourceWeight(long id) { return page.getByTestId("resources-row-" + id + "-weight"); }
    public Locator inventoryWeight(long id) { return page.getByTestId("inventory-row-" + id + "-weight"); }
    public Locator row(String name) {
        return page.locator("table tbody tr").filter(new Locator.FilterOptions().setHasText(name));
    }

    public Locator properties(String name) {
        var headers = page.locator("table thead th");
        for (int i = 0; i < headers.count(); i++) {
            if (headers.nth(i).innerText().trim().equals("Властивості")) return row(name).locator("td").nth(i);
        }
        throw new AssertionError("Колонку Властивості не знайдено");
    }

    public void expectResourceWeight(long id, String name, long grams) {
        assertThat(resourceWeight(id)).hasText(Pattern.compile("Вага:\\s*" + grams + " г"));
        org.assertj.core.api.Assertions.assertThat(properties(name).innerText()).doesNotContain("Вага, г:");
    }

    public void expectInventoryWeight(long id, String name, long grams) {
        assertThat(inventoryWeight(id)).hasText(grams + " г");
        assertThat(row(name)).containsText(name);
    }
}
