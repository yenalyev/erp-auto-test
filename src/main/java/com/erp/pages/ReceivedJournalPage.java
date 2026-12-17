package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

/** Read-only receipt journal checks; real navigation and document actions. */
public class ReceivedJournalPage extends BasePage {
    public ReceivedJournalPage(Page page) { super(page); }

    @Step("Відкрити журнал Отримано на ширині {width}")
    public ReceivedJournalPage open(int width) {
        page.setViewportSize(width, 1000);
        new RelocationFiltersPage(page).open("received");
        return this;
    }

    public Locator row(long id) { return page.getByTestId("relocation-row-" + id); }
    public Locator details(long id) { return page.getByTestId("relocation-row-" + id + "-details"); }
    public Locator documentLink(long receipt, long invoice) {
        return page.getByTestId("relocation-row-" + receipt + "-document-" + invoice);
    }

    @Step("Розгорнути приховані поля надходження {id}, якщо вони є")
    public void expand(long id) {
        Locator toggle = page.getByTestId("relocation-row-" + id + "-expand");
        if (toggle.count() > 0 && toggle.isVisible() && !"true".equals(toggle.getAttribute("aria-expanded"))) {
            toggle.click();
            details(id).waitFor();
        }
    }

    @Step("Відкрити меню документів надходження {id}")
    public void openDocumentsMenu(long id) {
        page.getByTestId("relocation-row-" + id + "-documents-menu").click();
        page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Деталі").setExact(true)).waitFor();
    }
}
