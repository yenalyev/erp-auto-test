package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EquipmentStatePage extends BasePage {
    public EquipmentStatePage(Page page){super(page);}
    public void open(String marker){new EquipmentListPage(page).open().filterBySearch(marker);}
    public Locator row(String inventory){
        return page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHas(
                page.getByText(inventory,new Page.GetByTextOptions().setExact(true))));
    }
    @Step("UI: залишити лише стан {label} у фільтрі")
    public void onlyState(String label){
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName(Pattern.compile("^Статус"))).click();
        var reset=page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName("Скинути").setExact(true));
        if(reset.isVisible())reset.click();
        page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName(label).setExact(true)).click();
        page.keyboard().press("Escape");
    }
    @Step("UI: стан одиниці {inventory} — {label}")
    public void assertState(String inventory,String label){
        assertThat(row(inventory)).isVisible();assertThat(row(inventory).getByText(label,new Locator.GetByTextOptions().setExact(true))).isVisible();
    }
}
