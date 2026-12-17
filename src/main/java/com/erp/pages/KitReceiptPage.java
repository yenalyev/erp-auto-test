package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

public class KitReceiptPage extends BasePage {
    private String prefix;
    public KitReceiptPage(Page page) { super(page); }
    @Step("Відкрити отримання та увімкнути «Це комплект»")
    public KitReceiptPage open(String supplier) {
        new EquipmentCreatePage(page).openForStorage(null).ensureSupplier(supplier);
        var toggle=page.locator("[data-testid$='-kit-toggle']").first();
        prefix=toggle.getAttribute("data-testid").replace("-kit-toggle","");toggle.click();return this;
    }
    public Locator field(String suffix) { return page.getByTestId(prefix+suffix); }
    public Locator block(int index) {
        return page.locator("[data-testid^='"+prefix+"-kit-block-'][data-testid$='-inventory-number']").nth(index).locator("xpath=ancestor::div[@data-testid][1]");
    }
    public Locator partField(int block,String suffix) { return block(block).locator("[data-testid$='-"+suffix+"']"); }
    public KitReceiptPage template(long id) {field("-kit-template-"+id).click();return this;}
    public KitReceiptPage increase() {field("-kit-count-inc").click();return this;}
    public Locator save() {return new EquipmentCreatePage(page).saveButton(1);}
    public void provider() {new EquipmentCreatePage(page).selectProvider(0,"Інше (волонтери, тощо)");}
    public void screenshot(String text) {attachScreenshot(text);}
    public Locator defaultSaveTemplate() {return page.getByRole(AriaRole.CHECKBOX,new Page.GetByRoleOptions().setName("Зберегти як шаблон"));}
}
