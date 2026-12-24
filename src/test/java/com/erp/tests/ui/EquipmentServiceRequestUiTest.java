package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentServiceRequestFixture;
import com.erp.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("Запит до служби на закріплення майна")
public class EquipmentServiceRequestUiTest extends BaseUITest {
    private EquipmentServiceRequestFixture f;
    private EquipmentListPage list;
    private EquipmentBulkEditDialog dialog;
    private EquipmentServiceRequestPage servicePage;
    @BeforeMethod(alwaysRun=true) public void arrange(){
        f=new EquipmentServiceRequestFixture(testContext,apiExecutor);f.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN,f.equipment.data.targetId);
        list=new EquipmentListPage(page);dialog=new EquipmentBulkEditDialog(page);servicePage=new EquipmentServiceRequestPage(page);
    }
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}
    private void select(String suffix){list.selectGroupByName(f.equipment.data.marker+"-"+suffix);}

    @Test @TestCaseId("TC-EQU-SREQ-UI-001")
    @Description("Оновлена користувачем вимога: реальні UI вибір 3 одиниць→Редагувати вибране→служба+коментар→Зберегти без переходу. Очікуються 3 незалежні запити, кожна одиниця має власний badge з номером та службою. GET усіх request, незмінність бізнес-полів і контролю.")
    public void bulkEditCreatesIndependentRequestsWithoutNavigation(){
        var ids=f.createEquipment("three",3,false);var before=f.equipment.snapshots(ids);var control=f.equipment.snapshots(f.createEquipment("control",1,true));
        list.open();select("three");String url=page.url();dialog.open();
        assertThat(page.getByTestId("equipment-bulk-service")).containsText("Не змінювати");
        servicePage.chooseService(f.serviceA.getId(),f.equipment.data.marker);
        attachScreenshot("TC-EQU-SREQ-UI-001 — service and three selected units");
        dialog.submit().click();assertThat(dialog.root()).isHidden();assertThat(page.url()).isEqualTo(url);
        var requests=f.list(f.serviceA.getId(),null);Allure.addAttachment("Persisted bulk requests",requests.toString());
        f.equipment.assertUnchanged(control);
        assertThat(requests).hasSize(3);
        assertThat(requests.stream().map(r->((Number)r.get("id")).longValue()).toList()).doesNotHaveDuplicates();
        String name=f.equipment.data.marker+"-three";
        list.expandGroup(name);
        for(var request:requests){
            long requestId=((Number)request.get("id")).longValue();long equipmentId=((Number)((Map<?,?>)request.get("equipment")).get("id")).longValue();
            assertThat(ids).contains(equipmentId);assertThat(request.get("status")).isEqualTo("NEW");
            assertThat(request.get("comment")).isEqualTo(f.equipment.data.marker);
            assertThat(page.getByTestId("equipment-row-"+equipmentId+"-request")).containsText("Запит №"+requestId+" · "+f.serviceA.getName()+" · новий");
        }
        attachScreenshot("TC-EQU-SREQ-UI-001 — independent request badges");
        for(Long equipment:ids)f.assertMarkOnly(equipment,before.get(equipment),null);
    }

    @Test @TestCaseId("TC-EQU-SREQ-UI-002")
    @Description("Змішаний UI вибір: free + already marked + active request. Preview виключає зайві; після відправлення новий запит лише на free. Усі неeligible: служба disabled. Default Не змінювати зберігає provider без створення запитів.")
    public void eligibilityAndNoChangePreserveExistingRequests(){
        var free=f.createEquipment("free",1,false).getFirst();var marked=f.createEquipment("marked",1,false).getFirst();
        var pending=f.createEquipment("pending",1,false).getFirst();
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,f.serviceA.getId(),List.of(marked),UserRole.ADMIN));
        ok(f.create(f.serviceA.getId(),List.of(pending),UserRole.ADMIN));
        var markedSnapshot=f.equipment.read(marked);var pendingSnapshot=f.equipment.read(pending);
        list.open();select("free");select("marked");select("pending");dialog.open();
        servicePage.chooseService(f.serviceB.getId(),"eligible only");
        assertThat(page.getByTestId("equipment-bulk-service-skipped")).containsText("у запит не увійде");
        attachScreenshot("TC-EQU-SREQ-UI-002 — eligible and skipped equipment");
        dialog.submit().click();assertThat(dialog.root()).isHidden();
        var made=f.list(f.serviceB.getId(),null);assertThat(made).hasSize(1);
        assertThat(((Number)((Map<?,?>)made.getFirst().get("equipment")).get("id")).longValue()).isEqualTo(free);
        f.equipment.assertUnchanged(Map.of(marked,markedSnapshot,pending,pendingSnapshot));
        select("free");select("marked");select("pending");dialog.open();
        assertThat(page.getByTestId("equipment-bulk-service")).isDisabled();
        assertThat(dialog.root()).containsText("Усе вибране майно вже має службу або чекає відповіді на інший запит.");
        var before=f.list(null,f.equipment.data.targetId);
        var beforeProvider=f.equipment.snapshots(List.of(free,marked,pending));
        dialog.badge("volunteer").click();dialog.submit().click();
        assertThat(dialog.root()).isHidden();assertThat(f.list(null,f.equipment.data.targetId)).isEqualTo(before);
        f.equipment.assertProviderOnly(beforeProvider,"VOLUNTEER");
    }

    @Test(groups="equipment-service-marking-retest") @TestCaseId("TC-EQU-SREQ-UI-003")
    @Description("Служба A: UI пошук→Не моє→приховані→Повернути в список→Моє+підтвердження. GET підтверджує особисту ізоляцію A/B і незмінність локації/відповідального/стану/контролю. API лише arrange та readback.")
    public void freeEquipmentHideRestoreAndClaimThroughUi(){
        long id=f.createEquipment("free-ui",1,false).getFirst();var before=f.equipment.read(id);
        var control=f.equipment.snapshots(f.createEquipment("control",1,true));
        var actor=f.actor(getPlaywrightSessionProvider(),f.serviceA.getId(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        injectSessionCookies(apiExecutor.sessionCookies(actor),sessionCookieDomain());injectWorkspaceView(actor,f.serviceA.getId());
        servicePage.openFree(f.equipment.data.marker+"-free-ui");
        assertThat(servicePage.row(id)).isVisible();servicePage.action(id,"not-mine");assertThat(servicePage.row(id)).isHidden();
        assertThat(f.free(f.serviceB.getId(),"FREE")).contains(id);servicePage.notMine();assertThat(servicePage.row(id)).isVisible();
        attachScreenshot("TC-EQU-SREQ-UI-003 — private not mine");servicePage.action(id,"restore");servicePage.free();
        assertThat(servicePage.row(id)).isVisible();servicePage.action(id,"claim");
        attachScreenshot("TC-EQU-SREQ-UI-003 — claim confirmation");servicePage.confirmClaim();assertThat(servicePage.row(id)).isHidden();
        f.assertMarkOnly(id,before,f.serviceA.getId());f.equipment.assertUnchanged(control);
    }

    @Test(groups="equipment-service-marking-retest") @TestCaseId("TC-EQU-SREQ-UI-004")
    @Description("Уточнення користувача: категорії майна з категоріями служби не порівнюються. Попередня відмова показує окреме попередження без блокування; реальний повторний UI-запит зберігається NEW. Категорійний профіль не є передумовою й не перевіряється.")
    public void previousRejectionWarningDoesNotBlockResend(){
        long id=f.createEquipment("warnings",1,false).getFirst();var made=f.create(f.serviceA.getId(),List.of(id),UserRole.ADMIN);ok(made);
        long old=made.jsonPath().getLong("[0].id");ok(f.decide(List.of(f.decision(f.read(old),"REJECTED","not our responsibility")),UserRole.ADMIN));
        list.open();select("warnings");dialog.open();servicePage.chooseService(f.serviceA.getId(),"resend");
        attachScreenshot("TC-EQU-SREQ-UI-004 — previous rejection warning permits resend");
        assertThat(dialog.root()).containsText("раніше відмовилась від цього майна");
        assertThat(dialog.root()).containsText("Запит можна надіслати повторно.");
        assertThat(dialog.submit()).isEnabled();dialog.submit().click();assertThat(dialog.root()).isHidden();
        var requests=f.list(f.serviceA.getId(),null);assertThat(requests).hasSize(2);
        assertThat(requests.stream().filter(r->"NEW".equals(r.get("status"))).count()).isEqualTo(1);
    }

    @Test(groups="equipment-service-cancellation-contract") @TestCaseId("TC-EQU-SREQ-UI-005")
    @Description("Уточнення користувача 17.12.2026: скасованому запиту достатньо статусу Скасовано та недоступних рішень; окреме пояснення не потрібне. Реальні UI badge→confirmation→CANCELLED; GET canDecide/canCancel=false, майно без служби. Відкрити той самий запит у просторі служби: статус видимий, прийняти/відхилити приховані або disabled; повторний GET і контроль незмінні.")
    public void cancelledRequestShowsCancelledStatusAndNoDecisions(){
        long id=f.createEquipment("cancel-ui",1,false).getFirst();var before=f.equipment.read(id);
        var control=f.equipment.snapshots(f.createEquipment("cancel-control",1,true));
        var made=f.create(f.serviceA.getId(),List.of(id),UserRole.ADMIN);ok(made);long req=made.jsonPath().getLong("[0].id");
        list.open();list.filterBySearch(f.equipment.data.marker+"-cancel-ui");
        page.getByTestId("equipment-row-"+id+"-request-cancel").click();
        page.getByTestId("equipment-request-cancel-confirm").click();
        page.waitForCondition(()->"CANCELLED".equals(f.read(req).get("status")));
        var cancelled=f.read(req);assertThat(cancelled.get("canDecide")).isEqualTo(false);assertThat(cancelled.get("canCancel")).isEqualTo(false);
        f.assertMarkOnly(id,before,null);
        injectWorkspaceView(UserRole.ADMIN,f.serviceA.getId());servicePage.openRequest(req,f.serviceA.getId(),true);
        var dialog=page.getByTestId("service-request-dialog");
        assertThat(dialog.getByText("Скасовано",new com.microsoft.playwright.Locator.GetByTextOptions().setExact(true))).isVisible();
        for(var testId:List.of("service-request-accept","service-request-reject")){
            var action=dialog.getByTestId(testId);
            if(action.isVisible())assertThat(action).isDisabled();else assertThat(action).isHidden();
        }
        attachScreenshot("TC-EQU-SREQ-UI-005 — cancelled request read only");
        assertThat(f.read(req)).isEqualTo(cancelled);f.assertMarkOnly(id,before,null);f.equipment.assertUnchanged(control);
    }

    @Test(groups="equipment-service-rejection-contract") @TestCaseId("TC-EQU-SREQ-UI-006")
    @Description("Уточнення користувача 17.12.2026: для порожньої причини достатньо disabled кнопки, текст валідації не потрібен. Реальні UI Відхилити→empty/whitespace disabled, GET request/equipment незмінні→valid reason enabled→submit. GET REJECTED/reason/особистий Не моє, таблиця локації містить причину, контроль незмінний. Спільне збереження не вимагається.")
    public void rejectionRequiresReasonAndLocationShowsIt(){
        long id=f.createEquipment("reject-ui",1,false).getFirst();var before=f.equipment.read(id);
        var control=f.equipment.snapshots(f.createEquipment("reject-control",1,true));
        var made=f.create(f.serviceA.getId(),List.of(id),UserRole.ADMIN);ok(made);long req=made.jsonPath().getLong("[0].id");
        injectWorkspaceView(UserRole.ADMIN,f.serviceA.getId());servicePage.openRequest(req,f.serviceA.getId(),true);
        var pending=f.read(req);var awaitingEquipment=f.equipment.snapshots(List.of(id));
        page.getByTestId("service-request-reject").click();assertThat(page.getByTestId("service-request-reject-submit")).isDisabled();
        attachScreenshot("TC-EQU-SREQ-UI-006 — missing rejection reason");
        page.getByTestId("service-request-reject-reason").fill("   ");assertThat(page.getByTestId("service-request-reject-submit")).isDisabled();
        assertThat(f.read(req)).isEqualTo(pending);f.equipment.assertUnchanged(awaitingEquipment);f.equipment.assertUnchanged(control);
        page.getByTestId("service-request-reject-reason").fill("Not our equipment");assertThat(page.getByTestId("service-request-reject-submit")).isEnabled();
        page.getByTestId("service-request-reject-submit").click();
        page.waitForCondition(()->"REJECTED".equals(f.read(req).get("status")));
        assertThat(f.read(req).get("reason")).isEqualTo("Not our equipment");f.assertMarkOnly(id,before,null);
        assertThat(f.free(f.serviceA.getId(),"NOT_MINE")).contains(id);
        injectWorkspaceView(UserRole.ADMIN,f.equipment.data.targetId);list.open();list.filterBySearch(f.equipment.data.marker+"-reject-ui");
        assertThat(page.getByTestId("equipment-row-"+id+"-rejection")).containsText("Відхилила "+f.serviceA.getName()+": «Not our equipment»");
        attachScreenshot("TC-EQU-SREQ-UI-006 — persisted rejection on location");
        f.equipment.assertUnchanged(control);
    }

    @Test(groups="equipment-service-contract-retest") @TestCaseId("TC-EQU-SREQ-UI-007")
    @Description("Уточнення користувача 17.12.2026: для похідного state=ISSUED у таблиці локації коректний напис Видано. Arrange request/accept через API, реальні UI навігація/пошук і screenshot; GET підтверджує service A, незмінні фізичну локацію, відповідального, status AVAILABLE та state ISSUED. Старе очікування На локації скасоване користувачем.")
    public void markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel(){
        long id=f.createEquipment("location-status",1,false).getFirst();var before=f.equipment.read(id);
        assertThat(before.get("state")).isEqualTo("ISSUED");assertThat(before.get("status")).isEqualTo("AVAILABLE");
        var made=f.create(f.serviceA.getId(),List.of(id),UserRole.ADMIN);ok(made);long req=made.jsonPath().getLong("[0].id");
        ok(f.decide(List.of(f.decision(f.read(req),"ACCEPTED",null)),UserRole.ADMIN));
        list.open();list.filterBySearch(f.equipment.data.marker+"-location-status");
        var row=page.getByRole(com.microsoft.playwright.options.AriaRole.ROW)
                .filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(f.equipment.data.marker+"-location-status")).first();
        assertThat(row).containsText(f.serviceA.getName());
        attachScreenshot("TC-EQU-SREQ-UI-007 — marked equipment status on location");
        f.assertMarkOnly(id,before,f.serviceA.getId());
        assertThat(row.getByText("Видано",new com.microsoft.playwright.Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    private void serviceWorkspace() { injectWorkspaceView(UserRole.ADMIN,f.serviceA.getId()); }
    private long newRequest(long equipment){var r=f.create(f.serviceA.getId(),List.of(equipment),UserRole.ADMIN);ok(r);return r.jsonPath().getLong("[0].id");}

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-UI-008")
    @Description("Реальні free-equipment фільтри: пошук назви, інвентарного та S/N; власні target/control і дві категорії. Комбінації location+category, порожній перетин, reset. Перевіряються точні DOM ID, а не лише count; жодні дані не мутують.")
    public void freeFiltersSearchLocationCategoryAndResetShowExactIds(){
        Long otherCategory=f.extraCategory();
        long a=f.createEquipment("filters-a",1,false).getFirst();
        long b=f.createEquipment("filters-b",1,true).getFirst();
        String serial="SREQ-"+f.equipment.data.marker;
        long c=f.createEquipment("filters-c",1,false,otherCategory,serial).getFirst();
        var before=f.equipment.snapshots(List.of(a,b,c));serviceWorkspace();servicePage.openFree(f.equipment.data.marker);
        servicePage.assertFreeRows(List.of(a,b,c));
        servicePage.facet("free-equipment-filter-location",f.equipment.data.targetId);servicePage.assertFreeRows(List.of(a,c));
        servicePage.facet("free-equipment-filter-category",otherCategory);servicePage.assertFreeRows(List.of(c));
        attachScreenshot("TC-EQU-SREQ-UI-008 — combined location and category");
        servicePage.facet("free-equipment-filter-location",f.equipment.data.targetId);
        servicePage.facet("free-equipment-filter-location",f.equipment.data.controlId);servicePage.assertFreeRows(List.of());
        page.getByTestId("free-equipment-filter-reset").click();
        page.getByTestId("free-equipment-search").fill((String)before.get(a).get("inventoryNumber"));servicePage.assertFreeRows(List.of(a));
        page.getByTestId("free-equipment-search").fill(serial);servicePage.assertFreeRows(List.of(c));
        page.getByTestId("free-equipment-search").fill(f.equipment.data.marker+"-filters-b");servicePage.assertFreeRows(List.of(b));
        attachScreenshot("TC-EQU-SREQ-UI-008 — search after reset");f.equipment.assertUnchanged(before);
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-UI-009")
    @Description("UI масові Не моє→повернути→Моє на target/control. Збільшення особистого лічильника на 2, напівпрозорість прихованих рядків, незмінність B і невибраного контролю. Вибір через checkbox; реальні POST без підміни, GET точних ID та бізнес-полів.")
    public void bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService(){
        long a=f.createEquipment("bulk-a",1,false).getFirst(),b=f.createEquipment("bulk-b",1,true).getFirst();
        long control=f.createEquipment("bulk-control",1,false).getFirst();var before=f.equipment.snapshots(List.of(a,b,control));
        serviceWorkspace();servicePage.openFree(f.equipment.data.marker);servicePage.assertFreeRows(List.of(a,b,control));
        page.waitForCondition(()->!page.getByTestId("free-equipment-view-not-mine").innerText().replaceAll("\\D","").isEmpty());
        int hiddenBefore=Integer.parseInt(page.getByTestId("free-equipment-view-not-mine").innerText().replaceAll("\\D",""));
        servicePage.selectFree(a);servicePage.selectFree(b);page.getByTestId("free-equipment-not-mine-selected").click();
        servicePage.assertFreeRows(List.of(control));
        assertThat(page.getByTestId("free-equipment-view-not-mine")).containsText(String.valueOf(hiddenBefore+2));
        assertThat(f.free(f.serviceB.getId(),"FREE")).contains(a,b,control);
        servicePage.notMine();servicePage.assertFreeRows(List.of(a,b));
        for(long id:List.of(a,b))assertThat(Double.parseDouble((String)page.getByTestId("free-equipment-row-"+id).evaluate("e=>getComputedStyle(e).opacity"))).isLessThan(1.0);
        attachScreenshot("TC-EQU-SREQ-UI-009 — private hidden count and opacity");
        page.getByTestId("free-equipment-select-all").check();page.getByTestId("free-equipment-restore-selected").click();
        servicePage.assertFreeRows(List.of());servicePage.free();servicePage.assertFreeRows(List.of(a,b,control));
        servicePage.selectFree(a);servicePage.selectFree(b);page.getByTestId("free-equipment-claim-selected").click();
        attachScreenshot("TC-EQU-SREQ-UI-009 — bulk claim confirmation");servicePage.confirmClaim();servicePage.assertFreeRows(List.of(control));
        f.assertMarkOnly(a,before.get(a),f.serviceA.getId());f.assertMarkOnly(b,before.get(b),f.serviceA.getId());
        f.equipment.assertUnchanged(Map.of(control,before.get(control)));assertThat(f.free(f.serviceB.getId(),"FREE")).doesNotContain(a,b).contains(control);
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-UI-010")
    @Description("Запити UI Нові/Розглянуті/Усі: 4 NEW і контрольні ACCEPTED/REJECTED/CANCELLED. Масово прийняти 2, відхилити решту 2 з причиною; точні ID усіх вкладок і GET кожного статусу. Окремі рішення не змінюють сусідні запити; жодних агрегатних статусів не очікується.")
    public void requestTabsAndBulkDecisionsPreserveIndependentStatuses(){
        var ids=f.createEquipment("request-bulk",7,false);var requests=ids.stream().map(this::newRequest).toList();
        ok(f.decide(List.of(f.decision(f.read(requests.get(4)),"ACCEPTED",null),f.decision(f.read(requests.get(5)),"REJECTED","control rejection")),UserRole.ADMIN));
        ok(f.cancel(f.read(requests.get(6)),UserRole.ADMIN));var unchanged=List.of(f.read(requests.get(4)),f.read(requests.get(5)),f.read(requests.get(6)));
        serviceWorkspace();servicePage.openRequests();servicePage.assertRequestRows(requests.subList(0,4));
        servicePage.selectRequest(requests.get(0));servicePage.selectRequest(requests.get(1));page.getByTestId("service-requests-accept-selected").click();
        servicePage.assertRequestRows(requests.subList(2,4));
        for(int i=0;i<2;i++)assertThat(f.read(requests.get(i)).get("status")).isEqualTo("ACCEPTED");
        servicePage.requestTab("done");servicePage.assertRequestRows(List.of(requests.get(0),requests.get(1),requests.get(4),requests.get(5)));
        servicePage.requestTab("all");servicePage.assertRequestRows(requests);servicePage.requestTab("new");
        page.getByTestId("service-requests-select-all").check();page.getByTestId("service-requests-reject-selected").click();
        assertThat(page.getByTestId("service-request-reject-submit")).isDisabled();
        page.getByTestId("service-request-reject-reason").fill("batch rejection");
        attachScreenshot("TC-EQU-SREQ-UI-010 — bulk independent rejection");page.getByTestId("service-request-reject-submit").click();
        servicePage.assertRequestRows(List.of());servicePage.requestTab("done");servicePage.assertRequestRows(requests.subList(0,6));
        for(int i=2;i<4;i++){assertThat(f.read(requests.get(i)).get("status")).isEqualTo("REJECTED");assertThat(f.read(requests.get(i)).get("reason")).isEqualTo("batch rejection");}
        assertThat(List.of(f.read(requests.get(4)),f.read(requests.get(5)),f.read(requests.get(6)))).isEqualTo(unchanged);
        servicePage.requestTab("all");servicePage.assertRequestRows(requests);
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-UI-011")
    @Description("У вільному майні свого запиту немає Не моє, натомість Відхилити в запиті реально відкриває саме його картку. Причина введена й збережена через UI; GET=REJECTED, особисте приховування й сусідня вільна одиниця незмінна.")
    public void rejectInRequestOpensCorrectRequestAndPersistsReason(){
        long id=f.createEquipment("reject-navigation",1,false).getFirst(),control=f.createEquipment("reject-control",1,true).getFirst();
        long req=newRequest(id);var before=f.equipment.snapshots(List.of(id,control));
        serviceWorkspace();servicePage.openFree(f.equipment.data.marker);servicePage.assertFreeRows(List.of(id,control));
        assertThat(page.getByTestId("free-equipment-row-"+id+"-not-mine")).isHidden();servicePage.action(id,"reject-in-request");
        assertThat(page.getByTestId("service-request-dialog")).containsText("Запит №"+req);
        attachScreenshot("TC-EQU-SREQ-UI-011 — request opened by row action");
        page.getByTestId("service-request-reject").click();page.getByTestId("service-request-reject-reason").fill("from free equipment");
        page.getByTestId("service-request-reject-submit").click();page.waitForCondition(()->"REJECTED".equals(f.read(req).get("status")));
        assertThat(f.read(req).get("reason")).isEqualTo("from free equipment");assertThat(f.free(f.serviceA.getId(),"NOT_MINE")).contains(id).doesNotContain(control);f.equipment.assertUnchanged(before);
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-UI-012")
    @Description("Майно служби: власна одиниця на A разом з двома позначеними на target/control. UI вкладки all/stock/issued/repair, location/category/model/search/reset, точні DOM ID, власне+позначене=3. Непозначений контроль не з'являється, бізнес-поля незмінні.")
    public void serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations(){
        long own=f.createOwnServiceEquipment("assets-own",f.serviceA.getId());ok(f.editService(own,f.serviceA.getId(),UserRole.ADMIN));
        Long otherCategory=f.extraCategory();
        long a=f.createEquipment("assets-a",1,false).getFirst(),b=f.createEquipment("assets-b",1,true,otherCategory,"").getFirst();
        long control=f.createEquipment("assets-control",1,false).getFirst();ok(f.mark(EQUIPMENT_SERVICE_CLAIM,f.serviceA.getId(),List.of(a,b),UserRole.ADMIN));
        var before=f.equipment.snapshots(List.of(own,a,b,control));
        serviceWorkspace();servicePage.openAssets();servicePage.assertAssetRows(List.of(own,a,b));
        page.getByTestId("service-assets-tab-stock").click();servicePage.assertAssetRows(List.of(own));
        page.getByTestId("service-assets-tab-issued").click();servicePage.assertAssetRows(List.of(a,b));
        page.getByTestId("service-assets-tab-repair").click();servicePage.assertAssetRows(List.of());
        page.getByTestId("service-assets-tab-all").click();servicePage.assertAssetRows(List.of(own,a,b));
        servicePage.assetFilter("service-assets-filter-storage",String.valueOf(f.equipment.data.targetId));servicePage.assertAssetRows(List.of(a));
        page.getByTestId("service-assets-filter-reset").click();servicePage.assertAssetRows(List.of(own,a,b));
        servicePage.assetFilter("service-assets-filter-type","categoryId:"+f.equipment.data.categoryId);servicePage.assertAssetRows(List.of(own,a));
        page.getByTestId("service-assets-filter-type-clear").click();
        servicePage.assetFilter("service-assets-filter-type","modelId:"+before.get(b).get("modelId"));servicePage.assertAssetRows(List.of(b));
        attachScreenshot("TC-EQU-SREQ-UI-012 — own and marked model filter");
        page.getByTestId("service-assets-filter-reset").click();page.getByTestId("service-assets-filter-search").fill((String)before.get(a).get("inventoryNumber"));
        servicePage.assertAssetRows(List.of(a));page.getByTestId("service-assets-filter-reset").click();servicePage.assertAssetRows(List.of(own,a,b));f.equipment.assertUnchanged(before);
    }

    @Test(groups={"equipment-service-completion","equipment-service-dashboard-contract"}) @TestCaseId("TC-EQU-SREQ-UI-013")
    @Description("Уточнення користувача 17.12.2026: у Потребує уваги достатній єдиний блок Нові запити на майно: N з переходом Розглянути до списку; індивідуальні картки не потрібні. Два власні NEW: count=2, реальні переходи кнопкою Запити й посиланням блоку відкривають точні ID. Screenshot лише після завантаження блоку. Повторні GET requests/equipment незмінні.")
    public void dashboardAggregateNewRequestBlockOpensExactRequestList(){
        var ids=f.createEquipment("attention",2,false);var requests=ids.stream().map(this::newRequest).toList();
        var before=f.equipment.snapshots(ids);var requestSnapshots=requests.stream().map(f::read).toList();
        serviceWorkspace();servicePage.openDashboard();assertThat(page.getByTestId("service-dashboard-requests")).containsText("2");
        page.getByTestId("service-dashboard-requests").click();servicePage.assertRequestRows(requests);
        servicePage.openDashboard();var block=page.getByTestId("service-dashboard-attention-requests");
        assertThat(block).isVisible();assertThat(block).containsText("Нові запити на майно: 2");
        var review=block.getByTestId("service-dashboard-attention-requests-open");
        assertThat(review).hasText("Розглянути");assertThat(review).hasAttribute("href","/equipment/service/requests");
        attachScreenshot("TC-EQU-SREQ-UI-013 — aggregate new request block");
        review.click();servicePage.assertRequestRows(requests);
        attachScreenshot("TC-EQU-SREQ-UI-013 — aggregate block opened exact request list");
        assertThat(requests.stream().map(f::read).toList()).isEqualTo(requestSnapshots);f.equipment.assertUnchanged(before);
    }

    @Test(groups="equipment-service-marking-retest") @TestCaseId("TC-EQU-SREQ-UI-015")
    @Description("Служба A не має фізично власного майна: UI прийняття requested і Моє для direct на target/control без update цих локацій. Категорія створюється через UI довідника; API тим самим scoped actor призначає її двом позначеним віддаленим одиницям. GET categoryCount=2, фізичні поля/control/B незмінні. UI-призначення віддаленому майну перевіряє окремий UI-016.")
    public void acceptClaimAndRemoteServiceCategoryHaveNoCategoryProfileBlocker(){
        long general=f.extraCategory();
        long requested=f.createEquipment("mark-request",1,false).getFirst();
        long direct=f.createEquipment("mark-direct",1,true,general,"").getFirst();
        var control=f.equipment.snapshots(f.createEquipment("category-control",1,false));
        var before=f.equipment.snapshots(List.of(requested,direct));long req=newRequest(requested);
        var actor=f.actor(getPlaywrightSessionProvider(),f.serviceA.getId(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        f.grantLastActor(f.serviceA.getId(),"equipment.update","equipment.read");
        f.verifyLastActorPermissions(f.equipment.data.targetId,false,"equipment.update");
        f.verifyLastActorPermissions(f.equipment.data.controlId,false,"equipment.update");
        injectSessionCookies(apiExecutor.sessionCookies(actor),sessionCookieDomain());injectWorkspaceView(actor,f.serviceA.getId());
        servicePage.openRequest(req,f.serviceA.getId(),true);page.getByTestId("service-request-accept").click();
        page.waitForCondition(()->"ACCEPTED".equals(f.read(req).get("status")));f.assertMarkOnly(requested,before.get(requested),f.serviceA.getId());
        servicePage.openFree(f.equipment.data.marker);servicePage.action(direct,"claim");servicePage.confirmClaim();
        assertThat(servicePage.row(direct)).isHidden();f.assertMarkOnly(direct,before.get(direct),f.serviceA.getId());
        for(long id:List.of(requested,direct))assertThat(((Number)((Map<?,?>)before.get(id).get("storage")).get("id")).longValue()).isNotEqualTo(f.serviceA.getId());
        assertThat(f.equipment.data.stock(f.serviceA.getId())).isEmpty();
        f.trackOwnServiceCategories(f.serviceA.getId());
        servicePage.createServiceCategory(f.equipment.data.marker+"-remote-classification");
        attachScreenshot("TC-EQU-SREQ-UI-015 — category created for remote-only service");
        var createdCategories=(List<?>)f.serviceCategories(f.serviceA.getId()).get("categories");
        assertThat(createdCategories).hasSize(1);
        long categoryId=((Number)((Map<?,?>)createdCategories.getFirst()).get("id")).longValue();
        var assigned=f.assignServiceCategory(f.serviceA.getId(),categoryId,List.of(requested,direct),actor);ok(assigned);
        assertThat(assigned.jsonPath().getInt("updated")).isEqualTo(2);assertThat(assigned.jsonPath().getList("skipped")).isEmpty();
        var after=f.equipment.snapshots(List.of(requested,direct));
        for(long id:List.of(requested,direct)){
            assertThat(((Number)((Map<?,?>)after.get(id).get("service")).get("id")).longValue()).isEqualTo(f.serviceA.getId());
            assertThat(((Number)((Map<?,?>)after.get(id).get("serviceCategory")).get("id")).longValue()).isEqualTo(categoryId);
            for(var entry:before.get(id).entrySet())if(!Set.of("service","serviceCategory").contains(entry.getKey()))
                assertThat(after.get(id).get(entry.getKey())).as("Mark/category preserves %s of %s",entry.getKey(),id).isEqualTo(entry.getValue());
        }
        var categories=f.serviceCategories(f.serviceA.getId());var rows=(List<?>)categories.get("categories");assertThat(rows).hasSize(1);
        assertThat(((Number)((Map<?,?>)rows.getFirst()).get("equipmentCount")).intValue()).isEqualTo(2);
        assertThat((List<?>)f.serviceCategories(f.serviceB.getId()).get("categories")).isEmpty();
        f.equipment.assertUnchanged(control);assertThat(f.read(req).get("status")).isEqualTo("ACCEPTED");assertThat(f.list(f.serviceA.getId(),null)).hasSize(1);
        try{Allure.addAttachment("Service marking and category readback","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("before",before,"after",after,"categories",categories,"request",f.read(req),"control",control)),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        attachScreenshot("TC-EQU-SREQ-UI-015 — service classification saved");
    }

    @Test(groups="equipment-service-remote-category-ui") @TestCaseId("TC-EQU-SREQ-UI-016")
    @Description("Керівник служби A: штатна роль Керівник локації лише на A, без ручних permission grants. Лише позначені remote на target/control, stock A порожній. Effective read/update на A, не update на фізичних локаціях. UI створення категорії → assets → count 2 без категорії → список. UI-016 перевіряє саме перехід з count; пряме UI-призначення окремо перевіряє UI-017. API assign відсутній; блокер переходу дає FAIL.")
    public void remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate(){
        long remote=f.createEquipment("remote-ui-category",1,false).getFirst();
        long otherRemote=f.createEquipment("other-remote-ui-category",1,true).getFirst();
        ok(f.editService(remote,f.serviceA.getId(),UserRole.ADMIN));ok(f.editService(otherRemote,f.serviceA.getId(),UserRole.ADMIN));
        var before=f.equipment.snapshots(List.of(remote,otherRemote));var control=f.equipment.snapshots(f.createEquipment("untouched-ui-category",1,false));
        long foreign=f.createEquipment("foreign-ui-category",1,true).getFirst();ok(f.editService(foreign,f.serviceB.getId(),UserRole.ADMIN));
        var foreignBefore=f.equipment.snapshots(List.of(foreign));
        for(long id:List.of(remote,otherRemote))assertThat(((Number)((Map<?,?>)before.get(id).get("storage")).get("id")).longValue()).isNotEqualTo(f.serviceA.getId());
        assertThat(f.equipment.data.stock(f.serviceA.getId())).isEmpty();
        var actor=f.serviceLocationHead(getPlaywrightSessionProvider());
        f.verifyLastActorPermissions(f.serviceA.getId(),true,"equipment.read","equipment.update");
        f.verifyLastActorPermissions(f.equipment.data.targetId,false,"equipment.update");
        f.verifyLastActorPermissions(f.equipment.data.controlId,false,"equipment.update");
        injectSessionCookies(apiExecutor.sessionCookies(actor),sessionCookieDomain());injectWorkspaceView(actor,f.serviceA.getId());
        var uiRequests=new ArrayList<Map<String,String>>();
        page.onRequest(request->{if(request.url().contains("/categories/equipment")||request.url().contains("/equipment/grouped"))
            uiRequests.add(Map.of("method",request.method(),"url",request.url(),"body",Objects.toString(request.postData(),"")));});
        f.trackOwnServiceCategories(f.serviceA.getId());String categoryName=f.equipment.data.marker+"-remote-ui-classification";
        servicePage.createServiceCategory(categoryName);
        var categories=f.serviceCategories(f.serviceA.getId());var categoryRows=(List<?>)categories.get("categories");assertThat(categoryRows).hasSize(1);
        long categoryId=((Number)((Map<?,?>)categoryRows.getFirst()).get("id")).longValue();
        assertThat(page.getByTestId("service-category-without-equipment")).containsText("2");
        attachScreenshot("TC-EQU-SREQ-UI-016 — category created and two units without category");
        servicePage.openAssets();servicePage.assertAssetRows(List.of(remote,otherRemote));
        attachScreenshot("TC-EQU-SREQ-UI-016 — remote unit is visible in service assets");
        page.getByTestId("service-assets-row-"+remote+"-open").click();
        var detail=page.getByRole(com.microsoft.playwright.options.AriaRole.DIALOG)
                .filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(f.equipment.data.marker+"-remote-ui-category"));
        assertThat(detail).isVisible();assertThat(detail).containsText((String)before.get(remote).get("inventoryNumber"));
        boolean detailEditVisible=page.getByTestId("equipment-detail-edit").isVisible();
        attachScreenshot("TC-EQU-SREQ-UI-016 — remote detail and available actions");
        page.keyboard().press("Escape");assertThat(detail).isHidden();
        servicePage.openCategories();
        Allure.step("Open uncategorized service equipment through its real UI count", () -> {
            page.getByTestId("service-category-without-equipment").click();
            f.equipment.assertUnchanged(before);f.equipment.assertUnchanged(control);f.equipment.assertUnchanged(foreignBefore);
            try{Allure.addAttachment("Remote category navigation readback","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                    .writeValueAsString(Map.of("urlAfterClick",page.url(),"serviceId",f.serviceA.getId(),
                            "physicalLocationIds",List.of(f.equipment.data.targetId,f.equipment.data.controlId),"remoteId",remote,"otherRemoteId",otherRemote,
                            "categoryList",categories,"before",before,"afterClick",f.equipment.snapshots(List.of(remote,otherRemote)),
                            "uiRequests",uiRequests)),".json");}
            catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
            attachScreenshot("TC-EQU-SREQ-UI-016 — uncategorized count navigation");
            // The count must open the service equipment list; a static count cannot provide category assignment.
            assertThat(page).hasURL(java.util.regex.Pattern.compile(".*/equipment(?:/service/assets)?(?:\\?.*)?$"));
        });
        list.waitForLoaded();
        boolean remoteVisible=list.isEquipmentNameVisible(f.equipment.data.marker+"-remote-ui-category");
        boolean otherRemoteVisible=list.isEquipmentNameVisible(f.equipment.data.marker+"-other-remote-ui-category");
        String listUrl=page.url();var after=f.equipment.snapshots(List.of(remote,otherRemote));
        f.equipment.assertUnchanged(before);f.equipment.assertUnchanged(control);f.equipment.assertUnchanged(foreignBefore);
        try{Allure.addAttachment("Remote service category UI evidence","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("serviceId",f.serviceA.getId(),"physicalLocationIds",List.of(f.equipment.data.targetId,f.equipment.data.controlId),
                        "categoryId",categoryId,"categoryList",categories,"remoteId",remote,"otherRemoteId",otherRemote,
                        "ui",Map.of("linkedListUrl",listUrl,"remoteVisible",remoteVisible,"otherRemoteVisible",otherRemoteVisible,"remoteDetailEditVisible",detailEditVisible),
                        "before",before,"afterBeforeAssignment",after,"uiRequests",uiRequests)),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        attachScreenshot("TC-EQU-SREQ-UI-016 — actual uncategorized equipment link destination");
        assertThat(remoteVisible).as("Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації").isTrue();
        assertThat(otherRemoteVisible).as("Друга позначена віддалена одиниця входить до фільтра A").isTrue();
        assertThat(list.isEquipmentNameVisible(f.equipment.data.marker+"-foreign-ui-category")).isFalse();
        assertThat(list.isEquipmentNameVisible(f.equipment.data.marker+"-untouched-ui-category")).isFalse();
        list.selectGroupByName(f.equipment.data.marker+"-remote-ui-category");dialog.open();
        page.getByTestId("equipment-bulk-service-category").click();page.getByTestId("equipment-bulk-service-category-"+categoryId).click();
        attachScreenshot("TC-EQU-SREQ-UI-016 — remote service category selected");dialog.submit().click();assertThat(dialog.root()).isHidden();
        var saved=f.equipment.read(remote);assertThat(((Number)((Map<?,?>)saved.get("serviceCategory")).get("id")).longValue()).isEqualTo(categoryId);
        for(var entry:before.get(remote).entrySet())if(!"serviceCategory".equals(entry.getKey()))assertThat(saved.get(entry.getKey())).as("Preserve %s",entry.getKey()).isEqualTo(entry.getValue());
        f.equipment.assertUnchanged(Map.of(otherRemote,before.get(otherRemote)));f.equipment.assertUnchanged(control);f.equipment.assertUnchanged(foreignBefore);
        assertThat((List<?>)f.serviceCategories(f.serviceB.getId()).get("categories")).isEmpty();
        attachScreenshot("TC-EQU-SREQ-UI-016 — remote category persisted");
    }

    @Test(groups="equipment-service-direct-category-ui") @TestCaseId("TC-EQU-SREQ-UI-017")
    @Description("Керівник служби: штатна роль Керівник локації scoped на службу A, без ручних permission grants. Лише позначені remote на L1/L2, stock A порожній. UI довідник створення категорії → безпосередньо Майно служби → картка remote → Редагувати → Категорія служби → save. GET і повторне відкриття форми; фізичні поля, інша remote, B/unmarked незмінні. Лічильник Не вказано і API assign не використовуються.")
    public void serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets(){
        long remote=f.createEquipment("direct-assets-category",1,false).getFirst();
        long other=f.createEquipment("direct-assets-other",1,true).getFirst();
        long foreign=f.createEquipment("direct-assets-foreign",1,true).getFirst();
        long free=f.createEquipment("direct-assets-free",1,false).getFirst();
        ok(f.editService(remote,f.serviceA.getId(),UserRole.ADMIN));ok(f.editService(other,f.serviceA.getId(),UserRole.ADMIN));
        ok(f.editService(foreign,f.serviceB.getId(),UserRole.ADMIN));
        var before=f.equipment.snapshots(List.of(remote,other,foreign,free));
        var uiMutations=new ArrayList<Map<String,Object>>();
        page.onResponse(response->{if((response.url().contains("/equipment/"+remote)||response.url().contains("/categories/equipment"))&&!"GET".equals(response.request().method()))
            uiMutations.add(Map.of("method",response.request().method(),"url",response.url(),"status",response.status(),"body",Objects.toString(response.request().postData(),"")));});
        assertThat(f.equipment.data.stock(f.serviceA.getId())).isEmpty();
        var actor=f.serviceLocationHead(getPlaywrightSessionProvider());
        f.verifyLastActorPermissions(f.serviceA.getId(),true,"equipment.read","equipment.update");
        for(long location:List.of(f.equipment.data.targetId,f.equipment.data.controlId))f.verifyLastActorPermissions(location,false,"equipment.update");
        injectSessionCookies(apiExecutor.sessionCookies(actor),sessionCookieDomain());injectWorkspaceView(actor,f.serviceA.getId());
        f.trackOwnServiceCategories(f.serviceA.getId());String name=f.equipment.data.marker+"-direct-assets-classification";
        servicePage.createServiceCategory(name);
        var categories=(List<?>)f.serviceCategories(f.serviceA.getId()).get("categories");assertThat(categories).hasSize(1);
        long category=((Number)((Map<?,?>)categories.getFirst()).get("id")).longValue();
        servicePage.openAssets();servicePage.assertAssetRows(List.of(remote,other));
        page.getByTestId("service-assets-row-"+remote).click();
        assertThat(page.getByTestId("service-assets-card")).isVisible();
        var more=page.getByTestId("service-assets-card-more");if(more.isVisible())more.click();
        var edit=page.getByTestId("service-assets-card-edit");
        try{Allure.addAttachment("Direct assets category evidence","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("serviceId",f.serviceA.getId(),"remoteId",remote,"categoryId",category,"url",page.url(),
                        "editVisible",edit.isVisible(),"before",before,"afterBeforeEdit",f.equipment.snapshots(before.keySet()))),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        attachScreenshot("TC-EQU-SREQ-UI-017 — service head remote asset actions");
        assertThat(edit).isVisible();assertThat(edit).isEnabled();edit.click();
        var form=page.getByRole(com.microsoft.playwright.options.AriaRole.DIALOG,new com.microsoft.playwright.Page.GetByRoleOptions().setName("Редагування майна"));
        var choice=page.getByTestId("equipment-form-service-category");assertThat(choice).isEnabled();choice.click();
        page.getByTestId("equipment-form-service-category-"+category).click();
        attachScreenshot("TC-EQU-SREQ-UI-017 — remote service category selected");
        // A selection can submit and close the form before the explicit save click is scheduled.
        // Only persisted GET below proves success; a disappearing form by itself is insufficient.
        try{if(form.isVisible())page.getByTestId("equipment-form-submit").click(new com.microsoft.playwright.Locator.ClickOptions().setTimeout(3000));}
        catch(com.microsoft.playwright.TimeoutError e){if(form.isVisible())throw e;}
        assertThat(form).isHidden();
        var saved=f.equipment.read(remote);
        try{Allure.addAttachment("Direct assets save readback","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("uiMutations",uiMutations,"before",before,"after",saved,"expectedCategoryId",category)),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        assertThat(saved.get("serviceCategory")).as("UI selection/save must persist the selected service category").isNotNull();
        assertThat(((Number)((Map<?,?>)saved.get("serviceCategory")).get("id")).longValue()).isEqualTo(category);
        for(var entry:before.get(remote).entrySet())if(!"serviceCategory".equals(entry.getKey()))assertThat(saved.get(entry.getKey())).as("Preserve %s",entry.getKey()).isEqualTo(entry.getValue());
        f.equipment.assertUnchanged(Map.of(other,before.get(other),foreign,before.get(foreign),free,before.get(free)));
        servicePage.openAssets();page.getByTestId("service-assets-row-"+remote).click();
        assertThat(page.getByTestId("service-assets-card")).isVisible();
        if(more.isVisible())more.click();edit.click();assertThat(choice).containsText(name);
        attachScreenshot("TC-EQU-SREQ-UI-017 — remote category persisted after reopening");
        Allure.addAttachment("Direct assets category persisted","application/json",saved.toString(),".json");
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-UI-014")
    @Description("Реальні сповіщення колеги A2 у дзвіночку: new-request має вести до своєї картки й прибиратись після переходу. Друге new-request після рішення A1 повинно стати неактуальним у A2. Жодних mock/ін'єкцій сповіщень; якщо new-request не доставлено, рішення все одно зберігаються, а залежні переходи позначаються недосяжними у доказі й тест FAIL.")
    public void realBellNavigationAndColleagueInvalidationRequireActualDeliveries(){
        var actor=f.actor(getPlaywrightSessionProvider(),f.serviceA.getId(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        var colleague=f.actor(getPlaywrightSessionProvider(),f.serviceA.getId(),false,UserRole.ORDER_SOURCE_KEEPER);
        var identity=apiExecutor.execute(USER_GET_ME,colleague);ok(identity);
        boolean subscribed=identity.jsonPath().getBoolean("subscribedToNotifications");
        var pollResponses=new ArrayList<Map<String,Object>>();
        page.onResponse(response->{
            if(response.url().contains("/notifications/browser-notifications"))try{
                pollResponses.add(Map.of("url",response.url(),"status",response.status(),"body",response.text()));
            }catch(RuntimeException unavailable){pollResponses.add(Map.of("error",unavailable.getClass().getSimpleName()));}
        });
        injectSessionCookies(apiExecutor.sessionCookies(colleague),sessionCookieDomain());injectWorkspaceView(colleague,f.serviceA.getId());
        servicePage.openRequests();servicePage.assertRequestRows(List.of());
        var ids=f.createEquipment("bell-navigation",2,false);long first=newRequest(ids.get(0)),second=newRequest(ids.get(1));
        var bell=new NotificationBellPage(page);bell.openBell();
        // Two 15-second UI poll periods plus asynchronous delivery; do not confuse a short wait with no delivery.
        try{page.waitForCondition(()->bell.hasNotificationContaining("Запит №"+first)&&bell.hasNotificationContaining("Запит №"+second),
                new com.microsoft.playwright.Page.WaitForConditionOptions().setTimeout(45000));}
        catch(com.microsoft.playwright.TimeoutError missing){/* Preserve the actual inbox below. */}
        boolean delivered=bell.hasNotificationContaining("Запит №"+first);
        boolean secondDelivered=bell.hasNotificationContaining("Запит №"+second);
        try{Allure.addAttachment("Bell polling evidence","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("subscribedToNotifications",subscribed,"waitMs",45000,"firstRequest",first,
                        "secondRequest",second,"pollResponses",pollResponses)),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        if(!delivered||!secondDelivered){
            var pending=apiExecutor.execute(NOTIFICATION_BROWSER_GET,colleague);ok(pending);
            Allure.addAttachment("Bell delivery diagnostic after UI timeout","application/json",pending.asString(),".json");
        }
        attachScreenshot("TC-EQU-SREQ-UI-014 — actual notification inbox before decisions");
        var softly=new org.assertj.core.api.SoftAssertions();
        softly.assertThat(delivered).as("Реальна доставка потрібна для перевірки переходу").isTrue();
        softly.assertThat(secondDelivered).as("Колега має початкове сповіщення для інвалідації").isTrue();
        if(delivered){
            bell.clickGoOnNotificationContaining("Запит №"+first);
            assertThat(page.getByTestId("service-request-dialog")).containsText("Запит №"+first);
            page.keyboard().press("Escape");assertThat(page.getByTestId("service-request-dialog")).isHidden();
            bell.openBell();softly.assertThat(bell.hasNotificationContaining("Запит №"+first)).as("Перехід позначає прочитаним").isFalse();
        }
        ok(f.decide(List.of(f.decision(f.read(first),"ACCEPTED",null),f.decision(f.read(second),"ACCEPTED",null)),actor));
        page.reload();bell.openBell();
        var staleAction=page.locator("[data-radix-popper-content-wrapper] li")
                .filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText("Запит №"+second))
                .getByRole(com.microsoft.playwright.options.AriaRole.BUTTON,new com.microsoft.playwright.Locator.GetByRoleOptions().setName("Перейти"));
        if(secondDelivered)softly.assertThat(staleAction.count()).as("Вирішений запит більше не має актуальної дії").isZero();
        Allure.addAttachment("Bell dependency evidence","firstDelivered="+delivered+", secondDelivered="+secondDelivered+", decisions persisted=ACCEPTED; missing delivery blocks real navigation/invalidation checks");
        attachScreenshot("TC-EQU-SREQ-UI-014 — colleague inbox after decisions");
        assertThat(f.read(second).get("status")).isEqualTo("ACCEPTED");softly.assertAll();
    }
}
