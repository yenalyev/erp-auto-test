package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OrderRotaPage extends OrderListPage {
    private final Page browserPage;
    public OrderRotaPage(Page page) { super(page); browserPage = page; }
    @Step("UI: перевірити точний перелік рот")
    public void assertOptions(String testId) {
        assertThat(browserPage.getByTestId(testId)).isVisible();
        browserPage.getByTestId(testId).click();
        assertThat(browserPage.getByRole(AriaRole.OPTION)).hasText(new String[]{"Рота 1", "Рота 2", "Рота 3", "Рота 4"});
        attachScreenshot("TC-ORD-ROTA — exact four options " + testId);
        // Leave the popup open: Escape also dismisses the surrounding order dialog.
    }
    @Step("UI: вибрати {rota}")
    public void choose(String testId, String rota) {
        if (!"true".equals(browserPage.getByTestId(testId).getAttribute("aria-expanded")))
            browserPage.getByTestId(testId).click();
        browserPage.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(rota).setExact(true)).click();
        assertThat(browserPage.getByTestId(testId)).hasText(rota);
    }
    @Step("UI: зберегти нову роту")
    public void saveEdit() {
        var response = browserPage.waitForResponse(r -> r.url().matches(".*/orders/\\d+") && r.request().method().equals("PUT"),
                () -> browserPage.getByTestId("order-detail-edit-save").click());
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
    }
}
