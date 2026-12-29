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
    public Locator assetHeaders() {
        return page.getByRole(AriaRole.TABLE).locator("thead th");
    }
    public Locator assetHeader(String title) {
        return assetHeaders().filter(new Locator.FilterOptions().setHasText(title));
    }
    public Locator field(Locator dialog,String label){return dialog.getByText(label,new Locator.GetByTextOptions().setExact(true));}
    public Locator filter(String kind){return page.getByTestId("service-assets-filter-"+kind);}
    @Step("UI фільтр {kind}: {text}")
    public void chooseFilter(String kind,String text){
        if (filter(kind).isVisible()) {
            filter(kind).click();
        } else {
            filter("add").click();
            filter("add-" + kind).click();
        }
        page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName(text).setExact(true)).click();
    }
    public Download download(){return page.waitForDownload(()->page.getByTestId("service-assets-export").click());}
}
