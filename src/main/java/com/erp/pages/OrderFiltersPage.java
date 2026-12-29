package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import java.util.*;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Text search is a separate input, independent of resource autocomplete. */
public class OrderFiltersPage extends OrderListPage {
    private final Page browserPage;
    public OrderFiltersPage(Page page) { super(page); browserPage = page; }

    @Override public OrderFiltersPage open() { super.open(); return this; }
    private boolean isList(Response response) {
        return response.request().method().equals("GET") && response.url().matches(".*/orders\\?.*");
    }
    @Step("UI: ввести текст назви ресурсу «{text}»")
    public OrderFiltersPage search(String text) {
        Locator input = browserPage.getByTestId("order-list-filter-resource-search");
        assertThat(input).isVisible();
        browserPage.waitForResponse(this::isList, () -> input.fill(text));
        return this;
    }
    @Step("UI: вибрати батальйон одним кліком без вибору його дочірніх локацій")
    public Response selectBattalion(String name) {
        browserPage.getByRole(AriaRole.COMBOBOX)
                .filter(new Locator.FilterOptions().setHasText("Отримувачі")).click();
        browserPage.getByPlaceholder("Пошук...", new Page.GetByPlaceholderOptions().setExact(true)).fill(name);
        Locator option = browserPage.locator("[data-radix-popper-content-wrapper] button[type='button']")
                .filter(new Locator.FilterOptions().setHas(browserPage.getByText(name,
                        new Page.GetByTextOptions().setExact(true))));
        Response response = browserPage.waitForResponse(this::isList, option::click);
        browserPage.keyboard().press("Escape");
        return response;
    }
    public void assertRows(Collection<Long> present, Collection<Long> absent) {
        for (Long id : present) assertThat(browserPage.getByTestId("order-row-" + id)).isVisible();
        for (Long id : absent) assertThat(browserPage.getByTestId("order-row-" + id)).hasCount(0);
    }
    public void assertIdColumn(Collection<Long> ids) {
        assertThat(browserPage.getByText("ID", new Page.GetByTextOptions().setExact(true))).isVisible();
        for (Long id : ids) assertThat(browserPage.getByTestId("order-row-" + id)
                .getByText(String.valueOf(id), new Locator.GetByTextOptions().setExact(true))).isVisible();
    }
    public void assertTextSearchEmpty() {
        assertThat(browserPage.getByTestId("order-list-filter-resource-search")).hasValue("");
    }

    @Step("UI: reset усіх фільтрів і завершення debounce порожнього тексту")
    public void resetFiltersAndWait() {
        browserPage.waitForResponse(response -> isList(response) && !response.url().contains("resourceSearch="),
                () -> super.clearFilters());
    }

    public boolean hasCustomerFilterName() {
        Locator filter = browserPage.getByRole(AriaRole.COMBOBOX)
                .filter(new Locator.FilterOptions().setHasText("Отримувачі"));
        return filter.count() == 1 && filter.getByText("Отримувачі",
                new Locator.GetByTextOptions().setExact(true)).isVisible();
    }
}
