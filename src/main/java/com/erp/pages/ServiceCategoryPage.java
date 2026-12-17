package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ServiceCategoryPage extends BasePage {
    public ServiceCategoryPage(Page page){super(page);}
    @Step("CPMA-6637 UI: відкрити довідник категорій служби")
    public void open(){navigateTo(ConfigProvider.getBaseUrl()+"/equipment-categories","Категорії служби");assertThat(page.getByTestId("service-category-search")).isVisible();}
    public Locator row(long id){return page.getByTestId("service-category-row-"+id);}
    public void add(String name){page.getByTestId("service-category-add").click();page.getByTestId("service-category-new-name").fill(name);page.getByTestId("service-category-new-save").click();}
    public void rename(long id,String name,boolean save){
        page.getByTestId("service-category-row-"+id+"-rename").click();
        page.getByTestId("service-category-row-"+id+"-edit-name").fill(name);
        page.getByTestId("service-category-row-"+id+"-edit-"+(save?"save":"cancel")).click();
    }
    public void delete(long id){page.getByTestId("service-category-row-"+id+"-delete").click();}
    public void categoryChoice(String value){page.getByTestId("equipment-bulk-service-category").click();page.getByTestId("equipment-bulk-service-category-"+value).click();}
    public void assets(){new EquipmentResponsibilityPage(page).openAssets();}
    public Locator categoryHeader(){return page.getByRole(AriaRole.COLUMNHEADER,new Page.GetByRoleOptions().setName("Категорія служби").setExact(true));}
    public Locator categoryFilter(){return page.getByRole(AriaRole.COMBOBOX).filter(new Locator.FilterOptions().setHasText("Усі категорії служби"));}
}
