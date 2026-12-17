package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.KitReceiptFixture;
import com.erp.pages.KitReceiptPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("Отримання комплектів з шаблонами")
public class KitReceiptUiTest extends BaseUITest {
    private KitReceiptFixture d;
    @BeforeMethod(alwaysRun=true) public void arrange() {
        d=new KitReceiptFixture(testContext,apiExecutor);d.arrange();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN,d.recipient());
        page.onResponse(r->{
            if(!"POST".equals(r.request().method())||r.status()/100!=2)return;
            if(r.url().endsWith(ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath()))
                d.trackEquipmentReceipt(new io.restassured.builder.ResponseBuilder().setStatusCode(r.status()).setContentType("application/json").setBody(r.text()).build());
            if(r.url().endsWith(ApiEndpointDefinition.KIT_SPECIFICATION_CREATE_VERSION.getPath()))
                d.trackTemplate(new com.google.gson.Gson().fromJson(r.text(),com.google.gson.JsonObject.class).get("id").getAsLong());
        });
    }
    @AfterMethod(alwaysRun=true) public void cleanup() {if(d!=null)d.cleanup();}
    private io.restassured.response.Response template() {return d.template("template",List.of(d.specPart(1,"Антена",1),d.specPart(2,"Кабель",2)));}
    private KitReceiptPage open() {return new KitReceiptPage(page).open(d.catalog.control.getName());}

    @Test @TestCaseId("TC-KIT-RCV-UI-001")
    public void togglesFormAndKeepsBlocksIndependent() {
        var t=template();var ui=open().template(t.jsonPath().getLong("id"));
        ui.screenshot("TC-KIT-RCV-UI-001 — шаблон і початковий блок");
        assertThat(ui.field("-kit-count")).hasText("1");assertThat(ui.field("-name")).isDisabled();
        assertThat(ui.field("-name")).hasValue(t.jsonPath().getString("name"));
        ui.increase();assertThat(ui.field("-kit-count")).hasText("2");
        ui.partField(0,"remove").first().click();
        assertThat(ui.partField(0,"quantity")).hasCount(1);assertThat(ui.partField(1,"quantity")).hasCount(2);
        assertThat(ui.field("-kit-deviation")).containsText("Комплекти змінено по-різному");assertThat(ui.field("-kit-deviation-change")).isHidden();
        ui.block(0).getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName("Повернути Антена")).click();
        assertThat(ui.partField(0,"quantity")).hasCount(2);assertThat(ui.field("-kit-deviation")).isHidden();
        ui.partField(0,"name").first().fill(d.marker()+" інша модель");
        assertThat(ui.field("-kit-deviation")).isHidden();ui.screenshot("TC-KIT-RCV-UI-001 — незалежні блоки та повернення складової");d.isolation();
    }
    @Test @TestCaseId("TC-KIT-RCV-UI-002")
    @Description("AC4: за погодженим контрактом «Зберегти як шаблон» увімкнено за замовчуванням. Кнопка ручного створення не замінює цю поведінку.")
    public void plainKitDefaultsToSavingTemplate() {
        var ui=open();ui.field("-kit-template-none").click();
        ui.screenshot("TC-KIT-RCV-UI-002 — комплект без шаблону");
        assertThat(ui.defaultSaveTemplate()).isVisible();assertThat(ui.defaultSaveTemplate()).isChecked();
    }
    @Test @TestCaseId("TC-KIT-RCV-UI-003")
    public void receivesTwoKitsThroughUiAndReadsEveryUnit() {
        var t=template();var ui=open().template(t.jsonPath().getLong("id"));ui.increase();ui.provider();
        for(int i=0;i<2;i++)ui.block(i).locator("[data-testid$='-serial-number']").fill(d.marker()+"-KIT-"+i);
        ui.screenshot("TC-KIT-RCV-UI-003 — два комплекти перед збереженням");
        var r=page.waitForResponse(response->response.url().endsWith(ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath())&&"POST".equals(response.request().method()),()->ui.save().click());
        assertThat(r.status()).as(r.text()).isEqualTo(201);
        var received=new io.restassured.builder.ResponseBuilder().setContentType("application/json").setBody(r.text()).build();
        assertThat(received.jsonPath().getList("kits")).hasSize(2);
        for(int i=0;i<2;i++)d.assertKit(received.jsonPath().getLong("kits["+i+"].id"),3,null);
    }
    @Test @TestCaseId("TC-KIT-RCV-UI-004")
    public void createsEditsAndArchivesTemplateWithoutReceiving() {
        d.category();
        var ui=open();ui.field("-kit-template-create").click();
        page.locator("[data-testid^='equipment-kit-template-row-'][data-testid$='-remove']").last().click();
        page.getByTestId("equipment-kit-template-name").fill(d.marker()+" ui template");
        page.locator("[data-testid^='equipment-kit-template-row-'][data-testid$='-role']").fill("Антена");
        page.locator("[data-testid^='equipment-kit-template-row-'][data-testid$='-name']").fill(d.marker()+" Антена");
        page.locator("[data-testid^='equipment-kit-template-row-'][data-testid$='-category']").click();
        page.getByRole(AriaRole.OPTION,new Page.GetByRoleOptions().setName(d.marker()+" category").setExact(true)).click();
        ui.screenshot("TC-KIT-RCV-UI-004 — новий шаблон без отримання");
        var r=page.waitForResponse(response->response.url().endsWith(ApiEndpointDefinition.KIT_SPECIFICATION_CREATE_VERSION.getPath())&&response.request().method().equals("POST"),()->page.getByTestId("equipment-kit-template-save").click());
        assertThat(r.status()).as(r.text()).isEqualTo(200);
        long id=new com.google.gson.Gson().fromJson(r.text(),com.google.gson.JsonObject.class).get("id").getAsLong();
        ui.template(id);ui.field("-kit-template-edit").click();page.getByTestId("equipment-kit-template-name").fill(d.marker()+" ui renamed");
        page.getByTestId("equipment-kit-template-save").click();assertThat(page.getByTestId("equipment-kit-template-dialog")).isHidden();
        assertThat(ui.field("-kit-template-"+id)).containsText(d.marker()+" ui renamed");
        ui.field("-kit-template-edit").click();page.getByTestId("equipment-kit-template-archive").click();page.getByTestId("equipment-kit-template-archive").click();
        assertThat(page.getByTestId("equipment-kit-template-dialog")).isHidden();assertThat(ui.field("-kit-template-"+id)).isHidden();
        ui.screenshot("TC-KIT-RCV-UI-004 — архівний шаблон приховано");d.isolation();
    }
    @Test @TestCaseId("TC-KIT-RCV-UI-005")
    public void rejectsRepeatedManualInventoryAndShowsTemplateChoiceForUniformChanges() {
        var t=template();var ui=open().template(t.jsonPath().getLong("id"));ui.increase();ui.provider();
        for(int i=0;i<2;i++) {
            ui.block(i).locator("[data-testid$='-inventory-number']").fill(d.marker()+"-SAME");
            ui.partField(i,"remove").first().click();
        }
        ui.screenshot("TC-KIT-RCV-UI-005 — повторений номер та однакова зміна складу");
        assertThat(ui.field("-kit-deviation-change")).isVisible();assertThat(ui.field("-kit-deviation")).containsText("не змінюється");
        assertThat(ui.save()).isDisabled();assertThat(ui.block(0)).containsText("Повторюється в цьому отриманні");d.isolation();
    }
    @Test @TestCaseId("TC-KIT-RCV-UI-006")
    @Description("AC8: comma-separated serial chips with 1/2 and 2/2; duplicate within one nomenclature blocks save; after removal optional missing serial allows save. Same serial in different kits must allow save with warning.")
    public void serialDuplicateScopeIsOneNomenclatureOfOneKit() {
        var t=template();var ui=open().template(t.jsonPath().getLong("id"));ui.provider();
        var cable=ui.partField(0,"serial-input").nth(1);cable.fill("SHARED,SHARED");
        assertThat(ui.partField(0,"serial-counter").nth(0)).hasText("2/2");
        assertThat(ui.save()).isDisabled();ui.screenshot("TC-KIT-RCV-UI-006 — дубль всередині номенклатури");
        ui.block(0).locator("[data-testid$='-serial-chip-1-remove']").click();
        assertThat(ui.partField(0,"serial-counter").nth(0)).hasText("1/2");assertThat(ui.save()).isEnabled();
        ui.increase();ui.partField(1,"serial-input").nth(1).fill("SHARED");ui.partField(1,"serial-input").nth(1).press("Enter");
        ui.screenshot("TC-KIT-RCV-UI-006 — дозволений повтор у різних комплектах");
        assertThat(ui.save()).isEnabled();
    }
    @Test @TestCaseId("TC-KIT-RCV-UI-007")
    public void ordinaryEquipmentStillReceivesWithKitSwitchOff() {
        var form=new com.erp.pages.EquipmentCreatePage(page).openForStorage(null).ensureSupplier(d.catalog.control.getName());
        d.category(); // create the category before reloading its choices
        page.reload();form.waitForLoaded().ensureSupplier(d.catalog.control.getName());
        form.fillItem(0,d.marker()+" ordinary UI",d.marker()+" category").selectProvider(0,"Інше (волонтери, тощо)");
        assertThat(page.locator("[data-testid$='-kit-toggle']")).hasAttribute("aria-checked","false");
        assertThat(page.locator("[data-testid$='-kit-template-none']")).isHidden();
        form.attachScreenshot("TC-KIT-RCV-UI-007 — звичайне обладнання без комплекту");
        var r=page.waitForResponse(response->response.url().endsWith(ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath())&&"POST".equals(response.request().method()),()->form.saveButton(1).click());
        assertThat(r.status()).as(r.text()).isEqualTo(201);
        var saved=new io.restassured.builder.ResponseBuilder().setContentType("application/json").setBody(r.text()).build();
        assertThat(saved.jsonPath().getList("kits")).isEmpty();assertThat(saved.jsonPath().getList("equipments")).hasSize(1);
        long id=saved.jsonPath().getLong("equipments[0].id");
        var unit=com.erp.fixtures.SupplierInvoiceFlowFixture.ok(d.call(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID,null,id));
        assertThat(unit.jsonPath().getString("name")).isEqualTo(d.marker()+" ordinary UI");
        assertThat(unit.jsonPath().getLong("storage.id")).isEqualTo(d.recipient());assertThat(unit.jsonPath().getString("inventoryNumber")).isNotBlank();d.isolation();
    }
}
