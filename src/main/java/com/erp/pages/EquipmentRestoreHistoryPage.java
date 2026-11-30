package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

/** Restore action and the actual operation-history table, excluding assignment history. */
public class EquipmentRestoreHistoryPage extends BasePage {
    public EquipmentRestoreHistoryPage(Page page) { super(page); }

    @Step("Відкрити форму повернення зі списання")
    public void beginRestore() {
        page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Зняти зі списання").setExact(true)).click();
        page.getByTestId("equipment-status-comment").waitFor();
    }

    @Step("Скасувати повернення зі списання")
    public void cancelRestore() {
        page.getByTestId("equipment-status-comment").locator("xpath=ancestor::*[@role='dialog'][1]")
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
    }

    @Step("Підтвердити повернення зі списання через UI")
    public Response confirmRestore(Long item, String comment) {
        page.getByTestId("equipment-status-comment").fill(comment);
        return page.waitForResponse(r -> r.url().endsWith("/" + item + "/status") && r.request().method().equals("PUT"),
                () -> page.getByTestId("equipment-status-confirm").click());
    }

    public Locator unitTable() {
        return page.getByRole(AriaRole.DIALOG).locator("table").filter(new Locator.FilterOptions()
                .setHas(page.locator("thead th").filter(new Locator.FilterOptions().setHasText(
                        java.util.regex.Pattern.compile("^Повідомлення$")))));
    }

    public Locator row(Locator table, String inventoryNumber, String comment) {
        return table.locator("tbody tr").filter(new Locator.FilterOptions().setHasText(inventoryNumber))
                .filter(new Locator.FilterOptions().setHas(
                        page.getByText(comment, new Page.GetByTextOptions().setExact(true))));
    }
}
