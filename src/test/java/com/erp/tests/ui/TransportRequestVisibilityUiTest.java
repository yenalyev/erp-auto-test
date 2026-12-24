package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.TransportRequestVisibilityFixture;
import com.erp.pages.TransportRequestsPage;
import io.qameta.allure.*;
import org.testng.annotations.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Логістика") @Feature("Видимість селекторів заявок на транспорт")
public class TransportRequestVisibilityUiTest extends BaseUITest {
    private TransportRequestVisibilityFixture f;
    private TransportRequestsPage ui;
    @BeforeClass(alwaysRun=true) public void arrangeVisibilityUi(){f=new TransportRequestVisibilityFixture(testContext,apiExecutor);f.prepare(getPlaywrightSessionProvider());}
    @AfterClass(alwaysRun=true) public void cleanupVisibilityUi(){if(f!=null)f.cleanup();}
    @BeforeMethod(alwaysRun=true) public void visibilitySession(){
        injectSessionCookies(cachedSessionCookies(f.restricted),sessionCookieDomain());injectWorkspaceView(f.restricted,f.home.getId());ui=new TransportRequestsPage(page);
    }
    private void checkLocation(String side,String tc){
        ui.create();ui.pick(side,f.visible.getId(),f.visible.getName());
        assertThat(ui.testId("logistics-place-"+side+"-trigger")).containsText(f.visible.getName());
        ui.searchPlace(side,f.hidden.getId(),f.hidden.getName());
        ui.attachScreenshot(tc+" — outside-region location search");
        assertThat(ui.testId("logistics-place-"+side+"-option-"+f.hidden.getId())).hasCount(0);
        page.keyboard().press("Escape");
        assertThat(ui.testId("logistics-place-"+side+"-trigger")).containsText(f.visible.getName());
    }
    @Test @TestCaseId("TC-TR-VIS-UI-001")
    @Description("Isolated REGIONS owner in own workspace: real Звідки search and selection of region-visible control; exact-name search for outside location must offer no entity option. Known global tree defect; screenshot before expected assertion.")
    public void fromPickerHidesOutsideRegionLocation(){checkLocation("from","TC-TR-VIS-UI-001");}
    @Test @TestCaseId("TC-TR-VIS-UI-002")
    @Description("Isolated REGIONS owner: real Куди search/select of allowed location followed by outside-region exact name; hidden location option must be absent, selection remains unchanged.")
    public void toPickerHidesOutsideRegionLocation(){checkLocation("to","TC-TR-VIS-UI-002");}
    @Test @TestCaseId("TC-TR-VIS-UI-003")
    @Description("Pick own REGIONS departure, select region-permitted cargo through real GET q/storageId/page, then type exact hidden resource name. Wait for response and DOM; hidden entity option absent. A free-text fallback is allowed by AC-04, but must not disclose hidden resourceId.")
    public void cargoPickerHidesOutsideRegionResource(){
        ui.create();ui.pick("from",f.home.getId(),f.home.getName());
        ui.searchCargo(f.allowedResource.getName());ui.cargoOption(f.allowedResource.getId()).click();
        assertThat(ui.cargo("name")).hasValue(f.allowedResource.getName());
        ui.searchCargo(f.hiddenResource.getName());ui.attachScreenshot("TC-TR-VIS-UI-003 — hidden resource search after allowed selection");
        assertThat(ui.cargoOption(f.hiddenResource.getId())).hasCount(0);
    }
    @Test @TestCaseId("TC-TR-VIS-UI-004")
    @Description("Arrange resource allowed through RESOURCES region; open real cargo search and prove option. Remove only its region entry via ADMIN; reload, reselect same own departure and repeat exact search. Revoked option absent; independent allowed sibling selectable. Restore owned grant in finally; known global cargo dictionary defect.")
    public void cargoPickerRefreshesAfterResourceRevocation(){
        ui.create();ui.pick("from",f.home.getId(),f.home.getName());
        ui.searchCargo(f.revocableResource.getName());assertThat(ui.cargoOption(f.revocableResource.getId())).isVisible();
        ui.attachScreenshot("TC-TR-VIS-UI-004 — resource initially allowed");f.revokeResource(true);
        try {
            org.assertj.core.api.Assertions.assertThat(f.resources.autocompleteForStorage(f.restricted,f.home.getId(),f.revocableResource.getName(),false)).isEmpty();
            page.reload();ui.pick("from",f.home.getId(),f.home.getName());
            ui.searchCargo(f.revocableResource.getName());ui.attachScreenshot("TC-TR-VIS-UI-004 — same search after resource revocation");
            boolean absent=ui.cargoOption(f.revocableResource.getId()).count()==0;
            ui.searchCargo(f.allowedResource.getName());ui.cargoOption(f.allowedResource.getId()).click();
            assertThat(ui.cargo("name")).hasValue(f.allowedResource.getName());
            org.assertj.core.api.Assertions.assertThat(absent).as("Revoked resource must disappear from cargo suggestions").isTrue();
        } finally {f.revokeResource(false);}
    }

    @Test @TestCaseId("TC-TR-VIS-UI-005")
    @Description("Вписати приховані назви з нуля у Звідки/Куди/вантаж. Власний текст не блокується exactMatch; адреса/одиниця/вага/залишок не підставляються; реальний submit, GET IDs=null, edit reload зберігає текст.")
    public void hiddenNamesCanBeTypedWithoutBindingAndReopened(){
        var effects=f.effects();ui.create();
        ui.searchPlace("from",f.hidden.getId(),f.hidden.getName());ui.attachScreenshot("TC-TR-VIS-UI-005 — custom choice for hidden from name");
        assertThat(ui.testId("logistics-place-from-type")).isVisible();ui.testId("logistics-place-from-type").click();
        assertThat(ui.testId("logistics-form-from-address")).hasValue("");ui.testId("logistics-form-from-address").fill(f.marker+" typed from");
        ui.typedPlace("to",f.external.getName());assertThat(ui.testId("logistics-form-to-address")).hasValue("");ui.testId("logistics-form-to-address").fill(f.marker+" typed to");
        ui.searchCargo(f.hiddenResource.getName());page.keyboard().press("Tab");
        assertThat(ui.cargo("unit")).hasCount(0);ui.cargo("type-OTHER").click();assertThat(ui.cargo("weight")).hasValue("");
        ui.cargo("weight").fill("12.5");ui.today();ui.attachScreenshot("TC-TR-VIS-UI-005 — independent custom fields");
        long id=ui.submitVisibility(f);var saved=f.read(id);
        org.assertj.core.api.Assertions.assertThat(saved.get("fromStorageId")).isNull();org.assertj.core.api.Assertions.assertThat(saved.get("toStorageId")).isNull();
        var cargo=((java.util.List<java.util.Map<String,Object>>)saved.get("cargo")).getFirst();org.assertj.core.api.Assertions.assertThat(cargo.get("resourceId")).isNull();
        page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()+"/logistics/my-requests/"+id+"/edit");
        assertThat(ui.testId("logistics-place-from-trigger")).containsText(f.hidden.getName());assertThat(ui.testId("logistics-form-to-address")).hasValue(f.marker+" typed to");assertThat(ui.cargo("name")).hasValue(f.hiddenResource.getName());
        page.reload();assertThat(ui.cargo("name")).hasValue(f.hiddenResource.getName());ui.attachScreenshot("TC-TR-VIS-UI-005 — persisted custom edit reload");
        org.assertj.core.api.Assertions.assertThat(f.read(id)).isEqualTo(saved);org.assertj.core.api.Assertions.assertThat(f.effects()).isEqualTo(effects);
    }
    @Test @TestCaseId("TC-TR-VIS-UI-006")
    @Description("Довідникові та змішані значення: реальний pick from/to/resource, submit і edit; другий запит має текстовий to/cargo. Без створення довідників/залишків/переміщень.")
    public void dictionaryAndMixedFieldsSubmitAndReopen(){
        var effects=f.effects();
        for(boolean dictionary:java.util.List.of(true,false)){
            ui.create();ui.pick("from",f.home.getId(),f.home.getName());
            if(dictionary)ui.pick("to",f.visible.getId(),f.visible.getName());else ui.typedPlace("to",f.marker+" unique typed to");
            if(dictionary){ui.searchCargo(f.allowedResource.getName());ui.cargoOption(f.allowedResource.getId()).click();}
            else {ui.cargo("name").fill(f.marker+" unique typed cargo");page.keyboard().press("Tab");}
            ui.cargo("type-OTHER").click();ui.cargo("weight").fill("12.5");ui.today();ui.attachScreenshot("TC-TR-VIS-UI-006 — filled dictionary="+dictionary);
            long id=ui.submitVisibility(f);var saved=f.read(id);var cargo=((java.util.List<java.util.Map<String,Object>>)saved.get("cargo")).getFirst();
            org.assertj.core.api.Assertions.assertThat(((Number)saved.get("fromStorageId")).longValue()).isEqualTo(f.home.getId());
            if(dictionary)org.assertj.core.api.Assertions.assertThat(((Number)cargo.get("resourceId")).longValue()).isEqualTo(f.allowedResource.getId());
            else {org.assertj.core.api.Assertions.assertThat(saved.get("toStorageId")).isNull();org.assertj.core.api.Assertions.assertThat(cargo.get("resourceId")).isNull();}
            page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()+"/logistics/my-requests/"+id+"/edit");assertThat(ui.cargo("name")).hasValue(cargo.get("name").toString());ui.attachScreenshot("TC-TR-VIS-UI-006 — reopened");
            org.assertj.core.api.Assertions.assertThat(f.read(id)).isEqualTo(saved);
        }
        org.assertj.core.api.Assertions.assertThat(f.effects()).isEqualTo(effects);
    }
    @Test @TestCaseId("TC-TR-VIS-UI-007")
    @Description("До вибору from контекстом cargo є поточна home; після вибору visible контекст змінюється. Реальні autocomplete responses не містять прихованих ресурсу/атрибутів.")
    public void cargoUsesWorkspaceThenSelectedDeparture(){
        ui.create();var first=ui.searchCargo(f.marker);
        ui.attachScreenshot("TC-TR-VIS-UI-007 — workspace cargo before departure");
        var expected=f.resources.autocompleteForStorage(f.restricted,f.home.getId(),f.marker,false).stream().map(com.erp.models.response.ResourceResponse::getId).toList();
        try {
            var mapper=new com.fasterxml.jackson.databind.ObjectMapper();var ids=new java.util.ArrayList<Long>();
            for(var row:mapper.readTree(first.text()))ids.add(row.get("resourceId").asLong());
            var softly=new org.assertj.core.api.SoftAssertions();
            softly.assertThat(ids).containsExactlyInAnyOrderElementsOf(expected).doesNotContain(f.hiddenResource.getId());
            page.keyboard().press("Tab");ui.pick("from",f.visible.getId(),f.visible.getName());
            var next=ui.searchCargo(f.marker);org.assertj.core.api.Assertions.assertThat(next.url()).contains("storageId="+f.visible.getId());
            ui.attachScreenshot("TC-TR-VIS-UI-007 — selected departure context");
            var selected=new java.util.ArrayList<Long>();for(var row:mapper.readTree(next.text()))selected.add(row.get("resourceId").asLong());
            var selectedExpected=f.resources.autocompleteForStorage(f.restricted,f.visible.getId(),f.marker,false).stream().map(com.erp.models.response.ResourceResponse::getId).toList();
            softly.assertThat(selected).containsExactlyInAnyOrderElementsOf(selectedExpected);softly.assertAll();
        }catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new IllegalStateException(e);}
    }
    @Test @TestCaseId("TC-TR-VIS-UI-008")
    @Description("Реальний location picker до/після відкликання, page reload; відкликана option зникає, але кастомний текст тієї самої назви дозволений без автопідстановки. Restore регіону finally.")
    public void locationRevocationKeepsCustomInputAvailable(){
        ui.create();ui.pick("to",f.visible.getId(),f.visible.getName());f.revokeLocation(true);
        try {
            page.reload();ui.searchPlace("to",f.visible.getId(),f.visible.getName());ui.attachScreenshot("TC-TR-VIS-UI-008 — revoked location exact name");
            assertThat(ui.testId("logistics-place-to-option-"+f.visible.getId())).hasCount(0);assertThat(ui.testId("logistics-place-to-type")).isVisible();
            ui.testId("logistics-place-to-type").click();assertThat(ui.testId("logistics-place-to-trigger")).containsText(f.visible.getName());assertThat(ui.testId("logistics-form-to-address")).hasValue("");
        }finally{f.revokeLocation(false);}
    }
}
