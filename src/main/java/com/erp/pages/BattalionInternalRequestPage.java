package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

/** Real request UI; selectors taken from Forgejo frontend develop. */
public class BattalionInternalRequestPage extends BasePage {
    public BattalionInternalRequestPage(Page page) { super(page); }

    @Step("Відкрити запити вибраного складу")
    public BattalionInternalRequestPage open(long storageId, boolean incoming) {
        navigateTo(ConfigProvider.getBaseUrl() + "/relocations?tab=requests&dir="
                + (incoming ? "incoming" : "outgoing") + "&storageId=" + storageId, "Запити батальйону");
        Locator tab = page.getByTestId(incoming ? "location-request-tab-incoming" : "location-request-tab-outgoing");
        Locator forbidden = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("403").setExact(true));
        tab.or(forbidden).first().waitFor();
        if (forbidden.isVisible()) {
            attachScreenshot("403 — маршрут запитів батальйону");
            throw new AssertionError("ERP UI denied the relocation requests route with 403 for storage "
                    + storageId + " at " + page.url());
        }
        return this;
    }

    @Step("Відкрити форму створення запиту")
    public void create() {
        page.getByTestId("location-request-create").click();
        page.getByTestId("location-request-create-dialog").waitFor();
    }

    public void category(long categoryId) {
        page.getByTestId("order-lines-category-filter").click();
        page.getByTestId("order-lines-category-filter-item-" + categoryId).click();
        page.keyboard().press("Escape");
    }

    public void searchResource(String name) {
        Locator search = page.getByPlaceholder("Пошук...").last();
        if (search.count() == 0 || !search.isVisible()) {
            dialog().locator("button[role='combobox']")
                    .filter(new Locator.FilterOptions().setHasText("Оберіть ресурс")).first().click();
        }
        page.getByPlaceholder("Пошук...").last().fill(name);
    }
    public Locator resourceOption(String name) { return page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(name)); }

    @Step("Обрати ресурс і кількість потреби")
    public void resource(String name, double amount) {
        searchResource(name);
        resourceOption(name).click();
        page.getByPlaceholder("Кількість", new Page.GetByPlaceholderOptions().setExact(true)).fill(String.valueOf(amount));
    }

    public Locator ownStock(long resourceId) { return page.getByTestId("location-request-create-stock-requester-" + resourceId); }
    public Locator sources(long resourceId) { return page.getByTestId("location-request-create-sources-" + resourceId); }
    public Locator supplierRow(long resourceId, long supplierId) { return page.getByTestId("location-request-sources-" + resourceId + "-row-" + supplierId); }
    public Locator amount(long resourceId, long supplierId) { return page.getByTestId("location-request-sources-" + resourceId + "-amount-" + supplierId); }
    public Locator submit() { return page.getByTestId("location-request-create-submit"); }
    public Locator dialog() { return page.getByTestId("location-request-create-dialog"); }

    public void next() { page.getByTestId("location-request-create-next").click(); }
    public void note(long supplierId, String text) { page.getByTestId("location-request-create-summary-" + supplierId + "-note").fill(text); }

    @Step("Відкрити вхідний запит зі списку")
    public void detail(long id) {
        page.getByTestId("location-request-row-" + id).click();
        page.getByTestId("location-request-detail-dialog").waitFor();
        page.getByTestId("location-request-decline").waitFor();
    }

    public void decline() { page.getByTestId("location-request-decline").click(); }
    public Locator declineSubmit() { return page.getByTestId("location-request-decline-submit"); }
    public void reason(String reason) { page.getByTestId("location-request-decline-reason-input").fill(reason); }
    public void ship() { page.getByTestId("location-request-ship").click(); }
}
