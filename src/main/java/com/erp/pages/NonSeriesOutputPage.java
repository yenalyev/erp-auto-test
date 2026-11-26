package com.erp.pages;

import com.erp.enums.NonSeriesProductKind;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

public class NonSeriesOutputPage extends BasePage {
    private static final Map<NonSeriesProductKind, String> LABELS = Map.of(
            NonSeriesProductKind.STOCK, "Створити і зберегти в залишки",
            NonSeriesProductKind.EQUIPMENT, "Створити і зберегти в обладнання",
            NonSeriesProductKind.NONE, "Не зберігати в залишки");
    public NonSeriesOutputPage(Page page) { super(page); }

    @Step("Відкрити справжню форму несерійного виробництва")
    public NonSeriesOutputPage open() {
        page.navigate(ConfigProvider.getBaseUrl() + NonSeriesProductionListPage.PATH_CREATE);
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Створення виробу")).waitFor();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти виріб")).waitFor();
        return this;
    }

    private Locator details() {
        return page.locator("[data-slot='card']").filter(new Locator.FilterOptions()
                .setHas(page.getByText("Деталі", new Page.GetByTextOptions().setExact(true))));
    }

    private Locator radio(NonSeriesProductKind kind) { return details().getByRole(AriaRole.RADIO, new Locator.GetByRoleOptions().setName(LABELS.get(kind)).setExact(true)); }

    @Step("Обрати місце збереження: {kind}")
    public NonSeriesOutputPage select(NonSeriesProductKind kind) { radio(kind).click(); return this; }

    public void assertOptions() {
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(details()).hasCount(1);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(details()).isVisible();
        var group = details().getByRole(AriaRole.RADIOGROUP);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(group).hasCount(1);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(group.getByRole(AriaRole.RADIO)).hasCount(3);
        for (var kind : NonSeriesProductKind.values()) {
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(radio(kind)).isVisible();
            select(kind);
            for (var other : NonSeriesProductKind.values())
                assertThat(radio(other).getAttribute("aria-checked")).as("Вибір %s: %s", kind, other).isEqualTo(String.valueOf(kind == other));
        }
    }

    public NonSeriesOutputPage product(NonSeriesProductKind kind, String name, String category, String marker) {
        select(kind);
        page.locator("input[type='number']").first().fill("2");
        if (kind == NonSeriesProductKind.NONE) page.getByPlaceholder("Назва виробу", new Page.GetByPlaceholderOptions().setExact(true)).fill(name);
        if (kind == NonSeriesProductKind.STOCK) {
            page.getByText("Оберіть несерійний виріб...", new Page.GetByTextOptions().setExact(true)).click();
            page.getByPlaceholder("Пошук...", new Page.GetByPlaceholderOptions().setExact(true)).fill(name);
            page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(name)).click();
        }
        if (kind == NonSeriesProductKind.EQUIPMENT) {
            page.getByPlaceholder("Оберіть категорію...", new Page.GetByPlaceholderOptions().setExact(true)).fill(category);
            page.locator("[data-slot='combobox-item']").filter(new Locator.FilterOptions().setHasText(category)).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Нова модель").setExact(true)).click();
            page.getByPlaceholder("Назва нової моделі...").fill(name);
            page.getByPlaceholder("Одиниця 1", new Page.GetByPlaceholderOptions().setExact(true)).fill(marker + "-1");
            page.getByPlaceholder("Одиниця 2", new Page.GetByPlaceholderOptions().setExact(true)).fill(marker + "-2");
        }
        return this;
    }

    public NonSeriesOutputPage raw(String name) {
        new NonSeriesProductionFormPage(page).addResourceUsage(name, 3);
        return this;
    }

    @Step("Зберегти виріб реальним натисканням кнопки")
    public Response save() {
        return page.waitForResponse(r -> r.url().endsWith("/api/v1/non-series-production") && "POST".equals(r.request().method()),
                () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти виріб")).click());
    }
}
