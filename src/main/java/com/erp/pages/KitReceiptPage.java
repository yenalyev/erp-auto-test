package com.erp.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.FilePayload;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class KitReceiptPage extends BasePage {
    private String prefix;
    public KitReceiptPage(Page page) { super(page); }
    @Step("Відкрити отримання та увімкнути «Це комплект»")
    public KitReceiptPage open(String supplier) {
        new EquipmentCreatePage(page).openForStorage(null).ensureSupplier(supplier);
        return selectKit();
    }
    private KitReceiptPage selectKit() {
        var toggle=page.locator("[data-testid$='-kit-toggle']").first();
        prefix=toggle.getAttribute("data-testid").replace("-kit-toggle","");toggle.click();return this;
    }
    @Step("Імпортувати накладну на одну одиницю майна й обрати комплект без шаблону")
    public KitReceiptPage importPlainKit(byte[] workbook, String invoiceNumber, long service, String name, String serial) {
        new EquipmentCreatePage(page).openForStorage(null);
        page.getByTestId("equipment-create-import-file").setInputFiles(new FilePayload("kit.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", workbook));
        assertThat(page.getByTestId("equipment-create-import-notice")).isVisible();
        assertThat(page.getByTestId("equipment-create-invoice-number")).hasValue(invoiceNumber);
        page.getByTestId("equipment-create-invoice-service").click();
        page.getByTestId("equipment-create-invoice-service-"+service).click();
        assertThat(page.locator("[data-testid$='-kit-toggle']")).hasCount(1);
        selectKit();
        field("-kit-template-none").click();
        assertThat(field("-kit-no-template")).isVisible();
        field("-name").fill(name);
        field("-provider-volunteer").click();
        block(0).locator("[data-testid$='-serial-number']").fill(serial);
        return this;
    }
    @Step("Додати модуль як прийнятий, а блок живлення залишити в очікуванні")
    public void agreedParts(String marker, long categoryId) {
        block(0).locator("[data-testid$='-add-part']").click();
        var roles=java.util.List.of("Модуль","Блок живлення");
        for(int i=0;i<roles.size();i++) {
            partField(0,"role").nth(i).fill(roles.get(i));
            partField(0,"name").nth(i).fill(marker+" "+roles.get(i));
            var category=partField(0,"category").nth(i);
            category.click();
            page.getByTestId(category.getAttribute("data-testid")+"-"+categoryId).click();
        }
        var serial=partField(0,"serial-input").first();
        serial.fill(marker+"-MODULE");
        serial.press("Enter");
        partField(0,"received").nth(1).uncheck();
        assertThat(partField(0,"received").first()).isChecked();
        assertThat(partField(0,"pending")).containsText("Очікується від постачальника");
        assertThat(page.getByTestId("equipment-create-submit")).isEnabled();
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
