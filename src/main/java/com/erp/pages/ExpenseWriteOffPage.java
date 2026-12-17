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
        page.waitForResponse(r->r.request().method().equals("GET")&&r.url().contains("/api/v1/expense-write-offs?")
                        &&java.net.URLDecoder.decode(r.url(),java.nio.charset.StandardCharsets.UTF_8).contains("description="+text),
                ()->page.getByTestId("expense-write-offs-filter-description").fill(text));
    }
    public void createForm() {page.getByTestId("expense-write-offs-create").click();assertThat(submit()).isVisible();}
    public Locator row(long id) {return page.getByTestId("expense-write-off-row-"+id);}
    public Locator descriptionCell(long id) {return page.getByTestId("expense-write-off-row-"+id+"-description");}
    public Locator descriptionTooltip() {return page.locator("[data-slot='tooltip-content']:visible");}
    private void movePointerTo(Locator target) {
        assertThat(target).isVisible();target.scrollIntoViewIfNeeded();var bounds=target.boundingBox();
        // Radix tracks pointer transit between trigger and popup. A physical path emits the
        // subsequent pointermove needed to leave its grace area; a one-event jump may not.
        page.mouse().move(bounds.x+bounds.width/2,bounds.y+bounds.height/2,new Mouse.MoveOptions().setSteps(10));
    }
    @Step("Hover expense description {id}") public void hoverDescription(long id) {
        movePointerTo(page.getByTestId("expense-write-offs-create"));movePointerTo(descriptionCell(id));
        try {assertThat(descriptionTooltip()).isVisible();}
        catch(AssertionError failure) {
            attachScreenshot("Expense "+id+" — description hovered but tooltip missing");
            io.qameta.allure.Allure.addAttachment("Description hover DOM evidence","application/json",
                    (String)descriptionCell(id).evaluate("e => JSON.stringify({trigger:e.outerHTML,hovered:e.matches(':hover'),tooltips:[...document.querySelectorAll('[role=tooltip],[data-slot=tooltip-content]')].map(t=>({html:t.outerHTML,visibility:getComputedStyle(t).visibility,display:getComputedStyle(t).display}))})"),".json");
            throw failure;
        }
    }
    @Step("Move pointer away from description") public void leaveDescription() {
        movePointerTo(page.getByTestId("expense-write-offs-create"));
        assertThat(descriptionTooltip()).hasCount(0);
    }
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
