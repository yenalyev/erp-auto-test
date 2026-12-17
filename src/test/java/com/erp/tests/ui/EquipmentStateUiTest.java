package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentStateFixture;
import com.erp.pages.EquipmentStatePage;
import com.microsoft.playwright.*;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Equipment") @Feature("CPMA-1290 — Стани майна служби")
public class EquipmentStateUiTest extends BaseUITest {
    private EquipmentStateFixture f;
    private EquipmentStatePage list;
    @BeforeMethod(alwaysRun=true) public void arrange(){
        f=new EquipmentStateFixture(testContext,apiExecutor);f.prepare();list=new EquipmentStatePage(page);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());injectWorkspaceView(UserRole.ADMIN,"all");
    }
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}
    private String inventory(long id){return (String)f.read(id).get("inventoryNumber");}
    @Test @TestCaseId("TC-EQS-UI-001")
    @Description("Real UI state filter for all four requested labels, exact row badges and reload persistence; API setup uses own locations only.")
    public void stateLabelsAndFiltersPersist(){
        long stock=f.create("stock"),issued=f.create("issued"),repair=f.create("repair"),retired=f.create("retired");
        f.stock(stock);f.status(repair,"IN_REPAIR");f.status(retired,"RETIRED");
        var initial=Map.of(stock,f.read(stock),issued,f.read(issued),repair,f.read(repair),retired,f.read(retired));
        var labels=new LinkedHashMap<Long,String>();labels.put(stock,"На складі");labels.put(issued,"Видано");labels.put(repair,"В ремонті");labels.put(retired,"Списано");
        list.open(f.marker());
        for(var entry:labels.entrySet()){
            list.onlyState(entry.getValue());list.assertState(inventory(entry.getKey()),entry.getValue());
            for(long other:labels.keySet())if(other!=entry.getKey())assertThat(list.row(inventory(other))).isHidden();
            attachScreenshot("TC-EQS-UI-001 — "+entry.getValue());
            page.reload();list.assertState(inventory(entry.getKey()),entry.getValue());
        }
        initial.forEach((id,before)->org.assertj.core.api.Assertions.assertThat(f.read(id)).isEqualTo(before));
    }
    @Test @TestCaseId("TC-EQS-UI-002")
    public void transitLocationShowsRouteThenRecipient(){
        long id=f.create("route"),control=f.create("control");var before=f.read(control);f.stock(id);
        long move=f.send(id,f.service(),f.target());String inv=inventory(id);
        var route=(Map<?,?>)f.read(id).get("route");String from=(String)((Map<?,?>)route.get("from")).get("name");String to=(String)((Map<?,?>)route.get("to")).get("name");
        list.open(f.marker());list.onlyState("В дорозі");list.assertState(inv,"В дорозі");
        assertThat(list.row(inv).getByText(from+" → "+to,new Locator.GetByTextOptions().setExact(true))).isVisible();
        attachScreenshot("TC-EQS-UI-002 — маршрут у колонці Локація");
        page.reload();assertThat(list.row(inv)).containsText(from+" → "+to);
        f.receive(move,f.service(),f.target());page.reload();list.onlyState("Видано");list.assertState(inv,"Видано");
        assertThat(list.row(inv).getByText(to,new Locator.GetByTextOptions().setExact(true))).isVisible();
        assertThat(list.row(inv)).not().containsText("→");attachScreenshot("TC-EQS-UI-002 — прийнято на локації");
        org.assertj.core.api.Assertions.assertThat(f.read(control)).isEqualTo(before);
    }
}
