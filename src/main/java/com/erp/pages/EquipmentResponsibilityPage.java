package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EquipmentResponsibilityPage extends BasePage {
    public EquipmentResponsibilityPage(Page page){super(page);}
    @Step("Відкрити майно служби у власному workspace")
    public void openAssets(){
        navigateTo(ConfigProvider.getBaseUrl()+"/equipment/service/assets","Майно служби");
        assertThat(page.getByTestId("service-assets-filter-search")).isVisible();
        page.getByTestId("service-assets-count").waitFor(new Locator.WaitForOptions().setTimeout(30000));
        assertThat(page.getByRole(AriaRole.TABLE)).isVisible();
    }
    public Locator field(Locator dialog,String label){return dialog.getByText(label,new Locator.GetByTextOptions().setExact(true));}
    public Locator filter(String kind){return page.getByTestId("service-assets-filter-"+kind);}
    @Step("UI фільтр {kind}: {text}")
    public void chooseFilter(String kind,String text){
        filter(kind).click();page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName(text).setExact(true)).click();
    }
    public Download download(){return page.waitForDownload(()->page.getByTestId("service-assets-export").click());}
}
