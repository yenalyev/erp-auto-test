package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import java.util.List;

public class BattalionLocationFilterPage extends BasePage {
    public BattalionLocationFilterPage(Page page) { super(page); }

    private Locator input() {
        return page.getByTestId("inventory-filter-location").getByRole(AriaRole.COMBOBOX);
    }

    @Step("Open the real Locations combobox")
    public BattalionLocationFilterPage openOptions() {
        Locator toggle = page.getByTestId("inventory-filters-toggle");
        if (toggle.isVisible() && "false".equals(toggle.getAttribute("aria-expanded"))) {
            toggle.click();
        }
        if (!"true".equals(input().getAttribute("aria-expanded"))) input().click();
        return this;
    }

    @Step("Search location options for {name}")
    public List<String> options(String name) {
        openOptions();
        input().fill(name);
        // Base UI filters the supplied hierarchy synchronously with its controlled input.
        var options = page.getByRole(AriaRole.OPTION);
        if (name.isEmpty()) options.first().waitFor();
        return options.allTextContents();
    }

    @Step("Select location {name} using the real filter")
    public BattalionLocationFilterPage select(String name) {
        openOptions();
        input().fill(name);
        var response = page.waitForResponse(r -> r.request().method().equals("GET")
                        && r.url().contains("/storages/inventory?") && !r.url().contains("/totals") && r.status() == 200,
                () -> page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(name)).click());
        io.qameta.allure.Allure.addAttachment("UI selected locations response", "application/json",
                response.url() + "\n" + response.text(), ".json");
        attachScreenshot("Location selected — " + name);
        page.keyboard().press("Escape");
        return this;
    }

    @Step("Clear real inventory filters")
    public void clear() {
        page.keyboard().press("Escape");
        page.waitForResponse(r -> r.request().method().equals("GET")
                        && r.url().contains("/storages/inventory?") && !r.url().contains("/totals") && r.status() == 200,
                () -> page.getByTestId("inventory-filter-reset").click());
    }
}
