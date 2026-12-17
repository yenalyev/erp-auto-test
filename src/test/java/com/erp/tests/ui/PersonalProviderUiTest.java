package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.PersonalProviderFixture;
import com.erp.pages.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static com.erp.fixtures.SupplierInvoiceFlowFixture.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("REQ-EQU-PERSONAL — Особисте")
public class PersonalProviderUiTest extends BaseUITest {
    private PersonalProviderFixture d;
    @BeforeMethod(alwaysRun=true) public void arrange() {
        d=new PersonalProviderFixture(testContext,apiExecutor);d.arrange();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN,d.recipient());
        page.onResponse(r->{if("POST".equals(r.request().method())&&r.status()/100==2&&r.url().endsWith(ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath()))d.trackEquipmentReceipt(response(r));});
    }
    @AfterMethod(alwaysRun=true) public void cleanup() {if(d!=null)d.cleanup();}
    private io.restassured.response.Response response(com.microsoft.playwright.Response r) {
        return new io.restassured.builder.ResponseBuilder().setStatusCode(r.status()).setContentType("application/json").setBody(r.text()).build();
    }
    private com.microsoft.playwright.Response save(EquipmentCreatePage form,int count) {
        return page.waitForResponse(r->r.url().endsWith(ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath())&&"POST".equals(r.request().method()),()->form.saveButton(count).click());
    }
    @Test @TestCaseId("TC-EQU-PERSONAL-UI-001")
    public void selectsPersonalIndependentlyAndPersistsAfterReload() {
        var form=new EquipmentCreatePage(page).openForStorage(null).ensureSupplier(d.catalog.control.getName());
        for(String label:List.of("МОУ","МАРІКЕЙТ","БГВ","АРСЕНАЛ","Інше (волонтери, тощо)","Особисте"))assertThat(form.provider(0,label)).isVisible();
        form.fillItem(0,d.marker()+"-ui-personal",d.marker()+" category");
        assertThat(form.saveButton(1)).isDisabled();
        Allure.step("Обрати Особисте, переключити на МОУ та повернути Особисте",()->{
            form.selectProvider(0,"Особисте");assertThat(form.provider(0,"Особисте")).hasAttribute("aria-checked","true");
            form.selectProvider(0,"МОУ");assertThat(form.provider(0,"Особисте")).hasAttribute("aria-checked","false");
            form.selectProvider(0,"Особисте");assertThat(form.selectedProviders(0)).hasCount(1);
        });
        form.addAnotherItem().fillItem(1,d.marker()+"-ui-government",d.marker()+" category").selectProvider(1,"МОУ");
        assertThat(form.provider(0,"Особисте")).hasAttribute("aria-checked","true");assertThat(form.provider(1,"Особисте")).hasAttribute("aria-checked","false");
        form.attachScreenshot("TC-EQU-PERSONAL-UI-001 — Особисте та МОУ в незалежних позиціях");
        var r=save(form,2);assertThat(r.status()).as(r.text()).isEqualTo(201);
        d.assertUnits(response(r),Map.of(d.marker()+"-ui-personal","PERSONAL",d.marker()+"-ui-government","GOVERNMENT"),2);
        page.waitForURL(url->url.endsWith("/equipment"));page.reload();
        new EquipmentListPage(page).waitForLoaded().openUnitDialog(d.marker()+"-ui-personal");
        assertThat(page.getByRole(AriaRole.DIALOG).getByText("Особисте",new Locator.GetByTextOptions().setExact(true))).isVisible();
        form.attachScreenshot("TC-EQU-PERSONAL-UI-001 — Особисте в картці після reload");d.assertIsolation();
    }
    @Test @TestCaseId("TC-EQU-PERSONAL-UI-002")
    public void receivesPersonalKitAndAllParts() {
        var template=d.template("personal-template",List.of(d.specPart(1,"Антена",1),d.specPart(2,"Кабель",2)));
        var kit=new KitReceiptPage(page).open(d.catalog.control.getName()).template(template.jsonPath().getLong("id"));
        var form=new EquipmentCreatePage(page);form.selectProvider(0,"Особисте");
        assertThat(form.provider(0,"Особисте")).hasAttribute("aria-checked","true");
        kit.screenshot("TC-EQU-PERSONAL-UI-002 — Особисте для комплекту перед отриманням");
        var r=save(form,1);assertThat(r.status()).as(r.text()).isEqualTo(201);
        long id=response(r).jsonPath().getLong("kits[0].id");d.assertKit(id,3,null);
        var saved=d.savedKit(id);assertThat(saved.jsonPath().getString("provider")).isEqualTo("PERSONAL");
        for(var part:d.units(saved))assertThat(d.unit(number(part.get("id"))).jsonPath().getString("provider")).isEqualTo("PERSONAL");
        d.assertIsolation();
    }
}
