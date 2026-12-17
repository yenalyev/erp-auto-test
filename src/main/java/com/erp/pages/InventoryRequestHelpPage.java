package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Request dialog on the real inventory list, including inline or explicitly opened help. */
public class InventoryRequestHelpPage extends BasePage {
    public InventoryRequestHelpPage(Page page) { super(page); }

    @Step("UI: Залишки → Запросити інвентаризацію")
    public InventoryRequestHelpPage open() {
        navigateTo(ConfigProvider.getBaseUrl() + "/inventory", "Залишки");
        page.getByTestId("inventory-request-open").click();
        assertThat(dialog()).isVisible();
        return this;
    }

    @Step("UI: відкрити довідку в модалці, якщо вона згорнута")
    public void revealHelp() {
        Locator help = dialog().getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
                .setName(Pattern.compile("довід|підказ|допомог|як заповнити", Pattern.CASE_INSENSITIVE)));
        if (help.count() == 1 && help.isVisible()) help.click();
    }

    public Locator dialog() { return page.getByTestId("inventory-request-dialog"); }
    public Locator comment() { return page.getByTestId("inventory-request-comment"); }
    public Locator submit() { return page.getByTestId("inventory-request-submit"); }
    public Locator reason() { return page.getByTestId("inventory-request-reason"); }
    public Locator reasonOption(String code) { return page.getByTestId("inventory-request-reason-" + code); }
    public void chooseReason(String code) {
        reason().click();
        reasonOption(code).click();
    }
    public void cancel() { page.getByTestId("inventory-request-cancel").click(); }

    @Step("UI: перевірити відсутність кнопки й редактора ресурсів")
    public void expectNoResourceSelection() {
        assertThat(dialog().getByTestId("inventory-request-specify-resources")).hasCount(0);
        assertThat(dialog().getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Вказати ресурси").setExact(true))).hasCount(0);
        assertThat(dialog().getByTestId("inventory-request-changes")).hasCount(0);
    }

    @Step("UI: зберегти видимий текст і скріншот довідки")
    public String visibleHelp(String testId) {
        revealHelp();
        attachScreenshot(testId + " — request dialog");
        // innerText excludes CSS-hidden help; tolerate only layout whitespace changes.
        String text = dialog().innerText().replaceAll("\\s+", " ").trim();
        Allure.addAttachment(testId + " — visible text", "text/plain", text);
        return text;
    }

    @Step("UI: явно надіслати запит інвентаризації")
    public Response send() {
        Response response = page.waitForResponse(r -> r.url().endsWith("/storages/inventory")
                && r.request().method().equals("POST") && r.ok(), () -> submit().click());
        assertThat(dialog()).isHidden();
        assertThat(page.getByTestId("inventory-request-pending")).isVisible();
        return response;
    }
}
