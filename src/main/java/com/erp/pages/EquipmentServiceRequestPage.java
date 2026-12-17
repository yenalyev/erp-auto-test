package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import io.qameta.allure.Step;
import com.microsoft.playwright.options.AriaRole;
import java.util.List;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EquipmentServiceRequestPage extends BasePage {
    public EquipmentServiceRequestPage(Page page){super(page);}
    @Step("UI: обрати службу {serviceId} і коментар у масовому редагуванні")
    public void chooseService(long serviceId,String comment){
        page.getByTestId("equipment-bulk-service").click();
        page.getByTestId("equipment-bulk-service-"+serviceId).click();
        page.getByTestId("equipment-bulk-service-comment").fill(comment);
    }
    @Step("UI: відкрити Вільне майно та знайти власний маркер")
    public void openFree(String marker){
        navigateTo(ConfigProvider.getBaseUrl()+"/equipment/service/free","Вільне майно");
        assertThat(page.getByTestId("free-equipment-search")).isVisible();
        page.getByTestId("free-equipment-search").fill(marker);
    }
    public Locator row(long id){return page.getByTestId("free-equipment-row-"+id+"-select").locator("xpath=ancestor::tr");}
    @Step("UI: дія {action} для власного майна {id}")
    public void action(long id,String action){page.getByTestId("free-equipment-row-"+id+"-"+action).click();}
    public void notMine(){page.getByTestId("free-equipment-view-not-mine").click();}
    public void free(){page.getByTestId("free-equipment-view-free").click();}
    public void confirmClaim(){page.getByTestId("free-equipment-claim-confirm").click();}
    public void openRequest(long id,long storage,boolean serviceView){
        navigateTo(ConfigProvider.getBaseUrl()+(serviceView?"/equipment/service/requests":"/equipment")
                +"?request="+id+"&storageId="+storage,"Розгляд запиту");
        assertThat(page.getByTestId("service-request-dialog")).isVisible();
    }
    @Step("UI: застосувати {prefix}={id}")
    public void facet(String prefix,long id) {
        page.getByTestId(prefix).click();
        page.getByTestId(prefix+"-option-"+id).click();
        page.keyboard().press("Escape");
    }
    public void assertFreeRows(List<Long> ids) {
        assertThat(page.getByTestId(Pattern.compile("free-equipment-row-\\d+$"))).hasCount(ids.size());
        for(long id:ids)assertThat(page.getByTestId("free-equipment-row-"+id)).isVisible();
    }
    public void selectFree(long id) { page.getByTestId("free-equipment-row-"+id+"-select").check(); }
    public void selectRequest(long id) { page.getByTestId("service-requests-row-"+id+"-select").check(); }
    public void openRequests() { navigateTo(ConfigProvider.getBaseUrl()+"/equipment/service/requests","Запити до служби"); }
    public void requestTab(String tab){page.getByTestId("service-requests-tab-"+tab).click();}
    public void assertRequestRows(List<Long> ids) {
        assertThat(page.getByTestId(Pattern.compile("service-requests-row-\\d+$"))).hasCount(ids.size());
        for(long id:ids)assertThat(page.getByTestId("service-requests-row-"+id)).isVisible();
    }
    public void openAssets(){navigateTo(ConfigProvider.getBaseUrl()+"/equipment/service/assets","Майно служби");}
    public void assertAssetRows(List<Long> ids){
        assertThat(page.getByTestId(Pattern.compile("service-assets-row-\\d+$"))).hasCount(ids.size());
        for(long id:ids)assertThat(page.getByTestId("service-assets-row-"+id)).isVisible();
    }
    @Step("UI: обрати {prefix}={value}")
    public void assetFilter(String prefix,String value){
        page.getByTestId(prefix).click();page.getByTestId(prefix+"-"+value).click();
    }
    public void openDashboard(){navigateTo(ConfigProvider.getBaseUrl()+"/equipment/service","Огляд служби");}
    public void openCategories(){navigateTo(ConfigProvider.getBaseUrl()+"/equipment-categories","Категорії служби");}
    @Step("UI: створити категорію служби {name} у довіднику")
    public void createServiceCategory(String name){
        openCategories();page.getByTestId("service-category-add").click();
        page.getByTestId("service-category-new-name").fill(name);page.getByTestId("service-category-new-save").click();
        assertThat(page.getByTestId("service-category-new-row")).isHidden();
        assertThat(page.getByTestId(Pattern.compile("service-category-row-\\d+$"))).containsText(new String[]{name});
    }
    @Step("UI: створити власну категорію служби у bulk edit")
    public void createBulkServiceCategory(String name){
        page.getByTestId("equipment-bulk-service-category").click();page.getByTestId("equipment-bulk-service-category-new").click();
        page.getByTestId("equipment-bulk-service-category-new-name").fill(name);page.getByTestId("equipment-bulk-service-category-new-save").click();
        assertThat(page.getByTestId("equipment-bulk-service-category")).containsText(name);
    }
}
