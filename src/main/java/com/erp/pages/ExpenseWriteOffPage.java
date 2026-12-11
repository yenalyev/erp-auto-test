package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ExpenseWriteOffPage extends BasePage {
    public ExpenseWriteOffPage(Page page) { super(page); }
    @Step("Open expense journal") public ExpenseWriteOffPage open() {page.navigate(ConfigProvider.getBaseUrl()+"/expense-write-offs");return this;}
    public Locator submit() {return page.getByTestId("expense-write-off-form-submit");}
    public Locator description() {return page.getByTestId("expense-write-off-form-description");}
    public Locator hours() {return page.getByTestId("expense-write-off-form-hours");}
    public Locator workers() {return page.getByTestId("expense-write-off-form-workers");}
    public Locator amount() {return page.locator("input[data-testid^='expense-write-off-form-row-'][data-testid$='-amount']").first();}
    @Step("Select material {name} in real combobox") public void material(String name) {
        var input=page.locator("input[data-testid^='expense-write-off-form-row-'][data-testid$='-resource']").first();
        input.fill(name);page.getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(name)).first().click();
    }
    @Step("Filter journal description {text}") public void filter(String text) {
        page.getByTestId("expense-write-offs-filter-description").fill(text);
    }
    public void createForm() {page.getByTestId("expense-write-offs-create").click();assertThat(submit()).isVisible();}
    public Locator row(long id) {return page.getByTestId("expense-write-off-row-"+id);}
    public Response save(String method) {
        return page.waitForResponse(r->r.request().method().equals(method)&&r.url().contains("/api/v1/expense-write-offs"),()->submit().click());
    }
    public void edit(long id) {page.getByTestId("expense-write-off-row-"+id+"-edit").click();assertThat(submit()).isVisible();}
    public Response delete(long id) {
        page.getByTestId("expense-write-off-row-"+id+"-delete").click();
        return page.waitForResponse(r->r.request().method().equals("DELETE")&&r.url().contains("/expense-write-offs/"+id),
                ()->page.getByTestId("expense-write-offs-delete-confirm").click());
    }
}
