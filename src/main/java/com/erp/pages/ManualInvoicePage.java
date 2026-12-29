package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Pattern;

public final class ManualInvoicePage extends BasePage {
    private static final String API = "/api/v1/relocation-invoices";
    public static final String NAV_LABEL = "Генерація накладних";

    public ManualInvoicePage(Page page) {
        super(page);
    }

    @Step("Відкрити «Генерація накладних» із сайдбару")
    public void openFromSidebar() {
        page.navigate(ConfigProvider.getBaseUrl());
        // The home route redirects after the sidebar mounts. Wait for the landing page first.
        page.locator("main h1").first().waitFor();
        navLink().click();
        page.waitForURL("**/relocation-invoices**");
        createButton().waitFor();
    }

    public Locator navLink() {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(NAV_LABEL).setExact(true));
    }

    public Locator createButton() { return page.getByTestId("relocation-invoices-create"); }

    public Locator field(String name) { return page.getByTestId("relocation-invoice-form-" + name); }

    public Locator dialogField(String name) { return page.getByTestId("relocation-invoice-return-dialog-" + name); }

    public Locator journalFilter(String name) { return page.getByTestId("relocation-invoices-filter-" + name); }

    public Locator action(long id, String name) { return page.getByTestId("relocation-invoice-row-" + id + "-" + name); }

    public Locator row(long id) { return page.getByTestId("relocation-invoice-row-" + id); }

    public Locator firstAmount() { return page.getByTestId(Pattern.compile("relocation-invoice-form-row-\\d+-amount")).first(); }

    public Locator formRows() { return page.getByTestId(Pattern.compile("^relocation-invoice-form-row-\\d+$")); }

    @Step("Видалити рядок ресурсу {index} через кнопку у формі")
    public void removeRow(int index) {
        formRows().nth(index).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Видалити рядок").setExact(true)).click();
    }

    @Step("Обрати {date} у календарі поля {name}")
    public void selectDate(String name, LocalDate date, String screenshotLabel) {
        field(name).click();
        Locator calendar = page.locator("[data-radix-popper-content-wrapper] [data-slot='calendar']");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(calendar).hasCount(1);
        Locator dropdowns = calendar.locator("select");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(dropdowns).hasCount(2);
        dropdowns.nth(1).selectOption(String.valueOf(date.getYear()));
        dropdowns.nth(0).selectOption(String.valueOf(date.getMonthValue() - 1));
        Locator day = calendar.locator("button[data-day='" + date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                + "'], button[data-day='" + date.getDayOfMonth() + "." + date.getMonthValue() + "." + date.getYear() + "']").first();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(day).isVisible();
        attachScreenshot(screenshotLabel);
        day.click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(calendar).hasCount(0);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(field(name))
                .hasText(date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));
    }

    @Step("Вибрати ресурс із запасу і вказати кількість")
    public void chooseFirstResource(long resourceId, String amount) {
        page.getByTestId(Pattern.compile("relocation-invoice-form-row-\\d+-resource")).first().click();
        page.getByTestId(Pattern.compile("relocation-invoice-form-row-\\d+-resource-option-" + resourceId)).click();
        firstAmount().fill(amount);
    }

    public Response submitNew(String action) {
        return page.waitForResponse(response -> response.url().endsWith(API) && response.request().method().equals("POST"),
                () -> field(action).click());
    }

    @Step("Зберегти редагування накладної {id}")
    public Response saveEdit(long id, boolean generated) {
        return page.waitForResponse(response -> response.url().endsWith(API + "/" + id)
                        && response.request().method().equals("PUT"),
                () -> field(generated ? "save" : "save-draft").click());
    }

    public Response waitForDocument(long id, boolean returned) {
        String action = returned ? "print-return" : "print";
        String path = API + "/" + id + (returned ? "/return/pdf" : "/pdf");
        return page.waitForResponse(response -> response.url().contains(path + "?"), () -> action(id, action).click());
    }

    @Step("Перемкнути журнал на сортування від ранньої дати до пізньої")
    public boolean sortDateAscending() {
        Locator date = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Дата").setExact(true));
        for (int click = 0; click < 2; click++) {
            Response list = page.waitForResponse(response -> response.url().contains(API + "?")
                    && response.request().method().equals("GET"), date::click);
            if (URLDecoder.decode(list.url(), StandardCharsets.UTF_8).toUpperCase(Locale.ROOT).contains("DATE,ASC")) {
                return list.status() == 200;
            }
        }
        return false;
    }
}
