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
}
