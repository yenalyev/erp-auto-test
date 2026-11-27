package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Deployed order-list-* controls, reused by merge feature tests. */
public class OrderMergePage extends BasePage {
    public OrderMergePage(Page page) { super(page); }
    public OrderMergePage open() { new OrderListPage(page).open();return this; }
    public Locator mergeButton() { return page.getByTestId("order-list-merge"); }
    public Locator selection(long id) { return page.getByTestId("order-row-"+id+"-select"); }
    public Locator row(long id) { return page.getByTestId("order-row-"+id); }
    @Step("Вибрати замовлення {id} через чекбокс зліва")
    public OrderMergePage select(long id) { assertThat(selection(id)).isVisible();selection(id).check();return this; }
    public void assertDisabledTooltip() {
        assertThat(mergeButton()).isDisabled();
        page.mouse().move(5,5);
        mergeButton().hover(new Locator.HoverOptions().setForce(true));
        assertThat(page.getByRole(AriaRole.TOOLTIP)).containsText("Оберіть кілька замовлень для об'єднання");
    }
    @Step("Відкрити підтвердження об'єднання")
    public void requestMerge() { mergeButton().click(); }
    public void confirm() { page.getByTestId("order-list-merge-confirm").click(); }
    public void openHelp() {
        var desktop=page.getByTestId("order-list-help-open");
        if(desktop.isVisible())desktop.click();else page.getByTestId("order-list-help-open-header").click();
        assertThat(page.getByTestId("order-list-help-panel")).isVisible();
    }
    public Locator help() { return page.getByTestId("order-list-help-panel"); }
    public void closeHelp() { page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Закрити довідку")).click(); }
}
