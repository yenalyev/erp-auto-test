package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Resource proposals journal; row selectors verified against Forgejo develop. */
public class ResourceRequestListPage extends BasePage {
    public ResourceRequestListPage(Page page) { super(page); }

    @Step("Відкрити список запитів на ресурси: closed={closed}")
    public ResourceRequestListPage open(boolean closed) {
        navigateTo(ConfigProvider.getBaseUrl() + "/resource-requests?tab=" + (closed ? "closed" : "open"),
                "Запити на ресурси");
        assertThat(page.getByTestId("resource-requests-tab-" + (closed ? "closed" : "open")))
                .hasAttribute("data-state", "active");
        return this;
    }

    public Locator row(long id) { return page.getByTestId("resource-requests-row-" + id); }

    public int cellCount(long id) {
        assertThat(row(id)).isVisible();
        return row(id).getByRole(AriaRole.CELL).count();
    }

    @Step("Клікнути комірку {column} запиту #{id}; padding={padding}")
    public Response clickCell(long id, int column, boolean padding) {
        Locator cell = row(id).getByRole(AriaRole.CELL).nth(column);
        return page.waitForResponse(r -> r.request().method().equals("GET")
                        && r.url().endsWith("/api/v1/resource-change-requests/" + id),
                () -> {
                    if (padding) cell.click(new Locator.ClickOptions().setPosition(2, 2));
                    else cell.click();
                });
    }

    @Step("Клікнути чинне посилання ресурсу у запиті #{id}")
    public Response clickResourceLink(long id) {
        return page.waitForResponse(r -> r.request().method().equals("GET")
                        && r.url().endsWith("/api/v1/resource-change-requests/" + id),
                () -> page.getByTestId("resource-requests-row-" + id + "-open").click());
    }

    public void assertDetails(long id, String reason, String proposedName) {
        assertThat(page).hasURL(ConfigProvider.getBaseUrl() + "/resource-requests/" + id);
        assertThat(page.getByTestId("resource-request-reason")).hasText(reason);
        assertThat(page.locator("[data-testid='resource-request-changes'], [data-testid='resource-request-proposed']"))
                .containsText(proposedName);
    }

    @Step("Повернутись зі сторінки перегляду до списку запитів")
    public void backToList(long id) {
        page.goBack();
        assertThat(row(id)).isVisible();
    }
}
