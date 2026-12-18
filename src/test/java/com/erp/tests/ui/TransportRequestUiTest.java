package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TransportRequestFixture;
import com.erp.pages.TransportRequestsPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.TransportRequestFixture.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Логістика") @Feature("Заявки на транспорт між локаціями")
public class TransportRequestUiTest extends BaseUITest {
    private TransportRequestFixture f;
    private TransportRequestsPage ui;
    private UserRole filterManager;
    @BeforeClass(alwaysRun=true) public void arrangeTransportUi(){f=new TransportRequestFixture(testContext,apiExecutor);f.prepare();}
    @AfterClass(alwaysRun=true) public void cleanupTransportUi(){if(f!=null)f.cleanup();}
    @BeforeMethod(alwaysRun=true) public void session(){injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());if(f!=null&&f.from!=null)injectWorkspaceView(UserRole.ADMIN,f.from.getId());ui=new TransportRequestsPage(page);}

    @Test @TestCaseId("TC-TR-UI-001")
    @Description("Порожня форма: submit, підсвітка всіх mandatory полів, відсутність POST; screenshot до assert. Дата/час є обов'язковими за погодженим AC.")
    public void missingFieldsAreHighlightedWithoutSubmitting(){
        ui.create();var posts=new ArrayList<String>();page.onRequest(r->{if(r.method().equals("POST")&&r.url().endsWith(LOGISTICS_CREATE.getPath()))posts.add(r.url());});
        ui.testId("logistics-form-submit").click();ui.attachScreenshot("TC-TR-UI-001 — required field errors");
        assertThat(ui.testId("logistics-form-from-place-error")).isVisible();assertThat(ui.testId("logistics-form-to-place-error")).isVisible();
        org.assertj.core.api.Assertions.assertThat(posts).isEmpty();
        assertThat(ui.testId("logistics-form-date")).hasAttribute("aria-invalid","true");
        assertThat(ui.testId("logistics-form-time-hour")).hasAttribute("aria-invalid","true");
    }

    @Test @TestCaseId("TC-TR-UI-002")
    @Description("Реальні input: ресурс 500г, 600 шт→300кг, ручна вага250, pieces800 не змінює; reset→400. Збереження реальним submit і повторний GET.")
    public void palletWeightManualOverrideResetAndSave(){
        ui.create();ui.basic(f);assertThat(ui.pallet("weight")).hasValue("300");
        ui.pallet("weight").fill("250");ui.pallet("pieces").fill("800");assertThat(ui.pallet("weight")).hasValue("250");
        ui.attachScreenshot("TC-TR-UI-002 — manual weight survives pieces");ui.pallet("reset").click();assertThat(ui.pallet("weight")).hasValue("400");
        long id=ui.submit(f);var saved=f.read(id);var cargo=(Map<?,?>)((List<?>)saved.get("cargo")).getFirst();var row=(Map<?,?>)((List<?>)cargo.get("pallets")).getFirst();
        org.assertj.core.api.Assertions.assertThat(((Number)row.get("palletWeightKg")).doubleValue()).isEqualTo(400);org.assertj.core.api.Assertions.assertThat(row.get("weightManual")).isEqualTo(false);
        ui.attachScreenshot("TC-TR-UI-002 — saved own request");
    }

    @Test @TestCaseId("TC-TR-UI-003")
    @Description("Вписати обидва місця/адреси й вантаж без довідника, тип OTHER, зберегти; GET snapshot точних текстів/ваги. UI date dd.MM.yyyy.")
    public void typedPlacesAndCargoSubmitAndDatesUseDayFirst(){
        ui.create();ui.typedPlace("from",f.marker+" typed from");ui.testId("logistics-form-from-address").fill("Адреса А");
        ui.typedPlace("to",f.marker+" typed to");ui.testId("logistics-form-to-address").fill("Адреса Б");ui.today();
        assertThat(ui.testId("logistics-form-date")).containsText(java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
        ui.cargo("name").fill(f.marker+" typed cargo");page.keyboard().press("Tab");ui.cargo("type-OTHER").click();ui.cargo("weight").fill("15.5");
        ui.attachScreenshot("TC-TR-UI-003 — typed form and date");long id=ui.submit(f);var saved=f.read(id);
        org.assertj.core.api.Assertions.assertThat(((Map<?,?>)saved.get("from")).get("name")).isEqualTo(f.marker+" typed from");
        org.assertj.core.api.Assertions.assertThat(((Map<?,?>)saved.get("to")).get("address")).isEqualTo("Адреса Б");
        org.assertj.core.api.Assertions.assertThat(saved.get("fromStorageId")).isNull();
        assertThat(page.locator("[data-testid='logistics-my-row-"+id+"']:visible")).containsText(java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
    }

    @Test @TestCaseId("TC-TR-UI-004")
    @Description("Internal address disabled; зовнішня нова адреса з UI submit доступна в наступній формі й підставляється як єдина. Не створювати дубль.")
    public void internalAddressLockedAndExternalAddressReused(){
        ui.create();ui.basic(f);assertThat(ui.testId("logistics-form-from-address")).isDisabled();
        ui.pick("from",f.external.getId(),f.external.getName());ui.testId("logistics-form-from-address").fill(f.marker+" external address");
        ui.attachScreenshot("TC-TR-UI-004 — new external address");long id=ui.submit(f);
        org.assertj.core.api.Assertions.assertThat(f.addresses()).hasSize(1);
        ui.create();ui.pick("from",f.external.getId(),f.external.getName());assertThat(ui.testId("logistics-form-from-address")).hasValue(f.marker+" external address");
        ui.attachScreenshot("TC-TR-UI-004 — saved address auto selected");
        org.assertj.core.api.Assertions.assertThat(((Map<?,?>)f.read(id).get("from")).get("address")).isEqualTo(f.marker+" external address");
    }

    @Test @TestCaseId("TC-TR-UI-005")
    @Description("Journal: own location filter, table hides cargo names; separate pallet groups for size/weight, details full cargo, actions above fold. Tablet 744px no horizontal overflow, fields/main buttons >=44px.")
    public void managerGroupsDetailsAndTabletLayout(){
        var body=f.body();var cargo=f.pallet(true,600,700);cargo.put("pallets",List.of(f.row(f.palletSize,4,600,700,true),f.row(f.alternateSize,1,600,700,true),f.row(f.palletSize,1,600,600,true)));body.put("cargo",List.of(cargo));var saved=f.create(body,UserRole.ADMIN);
        page.setViewportSize(1280,900);ui.manager();ui.filterFrom(f.from.getName());
        var row=page.locator("[data-testid='logistics-row-"+id(saved)+"']:visible");assertThat(row).isVisible();assertThat(row).not().containsText(f.resource.getName());
        assertThat(row).containsText("700");assertThat(row).containsText("600");ui.select(id(saved));
        assertThat(page.locator("[data-testid='logistics-details']:visible")).containsText(f.resource.getName());
        ui.attachScreenshot("TC-TR-UI-005 — groups and complete details");
        var accept=ui.testId("logistics-accept");org.assertj.core.api.Assertions.assertThat(accept.boundingBox().y+accept.boundingBox().height).isLessThanOrEqualTo(900);
        page.setViewportSize(744,1024);ui.create();ui.basic(f);ui.attachScreenshot("TC-TR-UI-005 — tablet 744px form");
        org.assertj.core.api.Assertions.assertThat((Boolean)page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth")).isTrue();
        for(var control:List.of(ui.testId("logistics-form-submit"),ui.testId("logistics-form-date"),ui.testId("logistics-form-time-hour"),ui.pallet("pieces"),ui.pallet("weight")))
            org.assertj.core.api.Assertions.assertThat(control.boundingBox().height).as(control.getAttribute("data-testid")).isGreaterThanOrEqualTo(44);
        ui.manager();ui.filterFrom(f.from.getName());ui.select(id(saved));ui.attachScreenshot("TC-TR-UI-005 — tablet manager controls");
        org.assertj.core.api.Assertions.assertThat((Boolean)page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth")).isTrue();
        for(var control:List.of(ui.testId("logistics-filter-from"),ui.testId("logistics-filter-to"),ui.testId("logistics-filter-type"),ui.testId("logistics-filter-before"),ui.testId("logistics-accept"),ui.testId("logistics-decline")))
            org.assertj.core.api.Assertions.assertThat(control.boundingBox().height).as(control.getAttribute("data-testid")).isGreaterThanOrEqualTo(44);
    }

    @Test @TestCaseId("TC-TR-UI-006")
    @Description("Manager відкрив snapshot; автор змінює заявку API із version; manager реально натискає accept. UI пропонує Переглянути оновлену, рішення не збережено; review оновлює деталі.")
    public void staleManagerDecisionOffersUpdatedRequest(){
        var saved=f.create();page.setViewportSize(1280,900);ui.manager();ui.filterFrom(f.from.getName());ui.select(id(saved));
        var body=f.body();body.put("version",saved.get("version"));body.put("comment",f.marker+" changed while viewing");ok(f.call(LOGISTICS_UPDATE,UserRole.ADMIN,body,id(saved)));
        ui.testId("logistics-accept").click();assertThat(ui.testId("logistics-outdated-review")).isVisible();ui.attachScreenshot("TC-TR-UI-006 — conflict and review action");
        org.assertj.core.api.Assertions.assertThat(f.read(id(saved)).get("status")).isEqualTo("NEW");
        ui.testId("logistics-outdated-review").click();assertThat(ui.testId("logistics-details-comment")).containsText("changed while viewing");
    }

    @Test @TestCaseId("TC-TR-UI-007")
    @Description("Decline dialog missing reason blocked; submit reason, own declined tab shows it. My NEW cancel requires confirmation; cancel dialog dismissal leaves persisted NEW.")
    public void declineReasonVisibleAndCancellationRequiresConfirmation(){
        var saved=f.create();page.setViewportSize(1280,900);ui.manager();ui.filterFrom(f.from.getName());ui.select(id(saved));ui.testId("logistics-decline").click();ui.testId("logistics-decline-confirm").click();
        assertThat(ui.testId("logistics-decline-reason-error")).isVisible();org.assertj.core.api.Assertions.assertThat(f.read(id(saved)).get("status")).isEqualTo("NEW");
        ui.testId("logistics-decline-reason").fill(f.marker+" declined reason");ui.testId("logistics-decline-confirm").click();
        ui.mine();ui.testId("logistics-my-tab-declined").click();assertThat(page.locator("[data-testid='logistics-my-row-"+id(saved)+"-reason']:visible")).containsText(f.marker+" declined reason");ui.attachScreenshot("TC-TR-UI-007 — keeper sees decline reason");
        var fresh=f.create();ui.mine();ui.testId("logistics-my-tab-new").click();page.locator("[data-testid='logistics-my-row-"+id(fresh)+"-cancel']:visible").click();
        assertThat(page.getByRole(AriaRole.ALERTDIALOG)).isVisible();org.assertj.core.api.Assertions.assertThat(f.read(id(fresh)).get("status")).isEqualTo("NEW");
        ui.attachScreenshot("TC-TR-UI-007 — cancellation confirmation");page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Залишити").setExact(true)).click();org.assertj.core.api.Assertions.assertThat(f.read(id(fresh)).get("status")).isEqualTo("NEW");
        page.locator("[data-testid='logistics-my-row-"+id(fresh)+"-cancel']:visible").click();
        page.waitForResponse(r->r.url().contains(LOGISTICS_CANCEL.getPath(id(fresh)))&&r.request().method().equals("PUT"),()->ui.testId("logistics-my-cancel-confirm").click());
        org.assertj.core.api.Assertions.assertThat(f.read(id(fresh)).get("status")).isEqualTo("CANCELLED");
        var accepted=f.create();ok(f.decide(LOGISTICS_ACCEPT,accepted,UserRole.ADMIN));
        for(var locked:List.of(saved,fresh,accepted)){
            page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()+"/logistics/my-requests/"+id(locked)+"/edit");
            assertThat(ui.testId("logistics-form-load-error")).containsText("Змінити можна лише нову заявку");
        }
        ui.attachScreenshot("TC-TR-UI-007 — non-new edit route blocked");
    }

    @Test @TestCaseId("TC-TR-UI-008")
    @Description("Діалог габаритів через піктограму: палета Д×Ш×В, LONG лише Ш×В, збереження кількох вантажів і repeated GET точних dims та totals.")
    public void dimensionsDialogPersistsPalletAndLongCargo(){
        ui.create();ui.basic(f);ui.pallet("dims").click();
        ui.testId("logistics-dims-lengthCm").fill("120");ui.testId("logistics-dims-widthCm").fill("90");ui.testId("logistics-dims-heightCm").fill("150");ui.testId("logistics-dims-save").click();
        ui.testId("logistics-form-cargo-add").click();
        page.locator("[data-testid^='logistics-cargo-'][data-testid$='-name']").last().fill(f.marker+" long");page.keyboard().press("Tab");
        page.locator("[data-testid^='logistics-cargo-'][data-testid$='-type-LONG']").last().click();
        page.locator("[data-testid^='logistics-cargo-'][data-testid$='-length']").last().fill("6");
        page.locator("[data-testid^='logistics-cargo-'][data-testid$='-weight']").last().fill("100");
        page.locator("[data-testid^='logistics-cargo-'][data-testid$='-dims']").last().click();
        assertThat(ui.testId("logistics-dims-lengthCm")).hasCount(0);ui.testId("logistics-dims-widthCm").fill("20");ui.testId("logistics-dims-heightCm").fill("30");
        ui.attachScreenshot("TC-TR-UI-008 — long cargo width and height only");ui.testId("logistics-dims-save").click();
        long id=ui.submit(f);var saved=f.read(id);var cargo=(List<Map<String,Object>>)saved.get("cargo");
        org.assertj.core.api.Assertions.assertThat(cargo).hasSize(2);
        var pallet=(Map<?,?>)((List<?>)cargo.getFirst().get("pallets")).getFirst();
        org.assertj.core.api.Assertions.assertThat(((Number)((Map<?,?>)pallet.get("dims")).get("heightCm")).doubleValue()).isEqualTo(150);
        org.assertj.core.api.Assertions.assertThat(((Number)((Map<?,?>)cargo.get(1).get("dims")).get("widthCm")).doubleValue()).isEqualTo(20);
        org.assertj.core.api.Assertions.assertThat(((Number)((Map<?,?>)saved.get("totals")).get("weightKg")).doubleValue()).isEqualTo(400);
    }

    @Test @TestCaseId("TC-TR-UI-009")
    @Description("Реальні UI дії у діалозі зовнішньої локації: додати дві адреси, зберегти, змінити одну, прибрати другу, повторно відкрити та звірити API. Існуючий snapshot не переписується.")
    public void multipleExternalAddressesCanBeManagedInDialog(){
        var external=f.newExternal("address-dialog");ui.create();ui.pick("from",external.getId(),external.getName());ui.testId("logistics-form-from-edit-addresses").click();
        assertThat(ui.testId("logistics-addresses-name")).isDisabled();
        for(String address:List.of(f.marker+" first",f.marker+" second")){
            ui.testId("storage-address-add").click();page.locator("[data-testid^='storage-address-input-']").last().fill(address);
        }
        ui.attachScreenshot("TC-TR-UI-009 — two external addresses");ui.testId("logistics-addresses-save").click();assertThat(ui.testId("logistics-addresses-dialog")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(f.addresses(external.getId())).hasSize(2);
        var body=f.body();body.put("from",Map.of("storageId",external.getId(),"addressId",id(f.addresses(external.getId()).getFirst())));var saved=f.create(body,UserRole.ADMIN);
        ui.testId("logistics-form-from-edit-addresses").click();page.locator("[data-testid^='storage-address-input-']").first().fill(f.marker+" changed");page.locator("[data-testid^='storage-address-remove-']").last().click();ui.testId("logistics-addresses-save").click();assertThat(ui.testId("logistics-addresses-dialog")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(f.addresses(external.getId())).hasSize(1);
        org.assertj.core.api.Assertions.assertThat(f.addresses(external.getId()).getFirst().get("address")).isEqualTo(f.marker+" changed");
        ui.testId("logistics-form-from-edit-addresses").click();assertThat(page.locator("[data-testid^='storage-address-input-']")).hasCount(1);assertThat(page.locator("[data-testid^='storage-address-input-']")).hasValue(f.marker+" changed");ui.attachScreenshot("TC-TR-UI-009 — saved edit and removal");
        org.assertj.core.api.Assertions.assertThat(f.read(id(saved))).isEqualTo(saved);
    }

    @Test @TestCaseId("TC-TR-UI-010")
    @Description("Реальні фільтри журналу from/to/type/loadingBefore, вкладки та counters; контрольна заявка з іншого from виключена. Дата межі включена; nearest first підтверджено API окремо.")
    public void managerFiltersAndStatusCountersFollowUiActions(){
        var body=f.body();body.put("loadingDate",java.time.LocalDate.now().toString());var pallet=f.create(body,UserRole.ADMIN);
        body.put("loadingDate",java.time.LocalDate.now().plusDays(3).toString());body.put("cargo",List.of(Map.of("type","OTHER","name",f.marker+" filter other","weightKg",10)));var other=f.create(body,UserRole.ADMIN);
        body.put("from",place(f.control.getId()));var control=f.create(body,UserRole.ADMIN);
        page.setViewportSize(1280,900);ui.manager();ui.filterFrom(f.from.getName());
        ui.testId("logistics-filter-to").click();ui.testId("logistics-filter-to-search").fill(f.to.getName());ui.testId("logistics-filter-to-option-"+f.to.getId()).click();page.keyboard().press("Escape");
        ui.testId("logistics-filter-type").click();ui.testId("logistics-filter-type-option-OTHER").click();page.keyboard().press("Escape");
        assertThat(page.locator("[data-testid='logistics-row-"+id(other)+"']:visible")).isVisible();
        assertThat(ui.testId("logistics-row-"+id(pallet))).hasCount(0);assertThat(ui.testId("logistics-row-"+id(control))).hasCount(0);
        assertThat(ui.testId("logistics-tab-new-count")).containsText("1");ui.attachScreenshot("TC-TR-UI-010 — from to and cargo type");
        ui.testId("logistics-filter-before").click();ui.testId("logistics-filter-before-today").click();
        assertThat(ui.testId("logistics-row-"+id(other))).hasCount(0);assertThat(ui.testId("logistics-tab-new-count")).containsText("0");
        ui.testId("logistics-filter-type").click();ui.testId("logistics-filter-type-option-OTHER").click();page.keyboard().press("Escape");
        assertThat(page.locator("[data-testid='logistics-row-"+id(pallet)+"']:visible")).isVisible();
        assertThat(ui.testId("logistics-row-"+id(other))).hasCount(0);ui.attachScreenshot("TC-TR-UI-010 — inclusive loading day");
        for(String status:List.of("in_work","declined","done")){ui.testId("logistics-tab-"+status).click();assertThat(ui.testId("logistics-tab-"+status)).hasAttribute("aria-selected","true");}
    }

    @Test @TestCaseId("TC-TR-UI-011")
    @Description("CPMA-6682: керівник логістики шукає повну назву активної локації поза першими 100 у Звідки, обирає її й бачить лише відповідну заявку. API q знаходить локацію; перевіряються пошук без збігів, скидання та незмінність заявок.")
    public void managerCanFilterLocationBeyondFirstHundred(){
        verifyLateLocationFilter("from", "TC-TR-UI-011");
    }

    @Test @TestCaseId("TC-TR-UI-012")
    @Description("CPMA-6682 регресія Куди: керівник логістики знаходить активну локацію поза першими 100, обирає й фільтрує заявку призначення. Контрольна заявка виключена; пошук без збігів і скидання не змінюють збережені заявки.")
    public void managerCanFilterDestinationBeyondFirstHundred(){
        verifyLateLocationFilter("to", "TC-TR-UI-012");
    }

    private void verifyLateLocationFilter(String side, String testId){
        if(filterManager==null)filterManager=f.actor(getPlaywrightSessionProvider(),true,UserRole.DYNAMIC_GLOBAL_ACTOR);
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(filterManager),sessionCookieDomain());
        var late=f.newRoot("яяя-"+f.marker+"-late-"+side);
        var body=f.body();body.put(side,place(late.getId()));var saved=f.create(body,UserRole.ADMIN);
        var control=f.create();
        var search=f.query(LOGISTICS_LOCATIONS,filterManager,Map.of("q",late.getName(),"size",100));ok(search);
        org.assertj.core.api.Assertions.assertThat(search.jsonPath().getList("id",Long.class)).contains(late.getId());
        var preload=f.query(LOGISTICS_LOCATIONS,filterManager,Map.of("size",100));ok(preload);
        org.assertj.core.api.Assertions.assertThat(preload.jsonPath().getList("id",Long.class)).hasSize(100);
        org.assertj.core.api.Assertions.assertThat(preload.jsonPath().getList("id",Long.class)).doesNotContain(late.getId());
        var query=f.query(LOGISTICS_LIST,filterManager,Map.of(side+"StorageId",late.getId(),"statuses","NEW","size",100));ok(query);
        org.assertj.core.api.Assertions.assertThat(query.jsonPath().getList("content.id",Long.class)).containsExactly(id(saved));
        var requests=new ArrayList<Map<String,Object>>();
        page.onRequest(r->{if(r.url().contains(LOGISTICS_LOCATIONS.getPath()))requests.add(Map.of("method",r.method(),"url",r.url()));});
        page.setViewportSize(1280,900);ui.manager();
        ui.searchManagerLocation(side,"no-match-"+f.marker);
        assertThat(page.getByText("Не знайдено",new Page.GetByTextOptions().setExact(true))).isVisible();
        ui.attachScreenshot(testId+" — nonexistent location has no matches");
        page.keyboard().press("Escape");
        ui.searchManagerLocation(side,late.getName());
        try {
            assertThat(ui.testId("logistics-filter-"+side+"-option-"+late.getId())).isVisible();
        } finally {
            ui.attachScreenshot(testId+" — exact location search beyond first 100");
            evidence(testId+" — actual browser location requests",requests);
        }
        ui.testId("logistics-filter-"+side+"-option-"+late.getId()).click();page.keyboard().press("Escape");
        assertThat(page.locator("[data-testid='logistics-row-"+id(saved)+"']:visible")).isVisible();
        assertThat(ui.testId("logistics-row-"+id(control))).hasCount(0);
        assertThat(ui.testId("logistics-filter-count")).hasText("Заявок: 1");
        ui.attachScreenshot(testId+" — selected location excludes control request");
        ui.searchManagerLocation(side,"no-match-"+f.marker);
        page.keyboard().press("Escape");
        // Search text alone must not clear or change the applied location.
        assertThat(page.locator("[data-testid='logistics-row-"+id(saved)+"']:visible")).isVisible();
        assertThat(ui.testId("logistics-row-"+id(control))).hasCount(0);
        ui.testId("logistics-filter-reset").click();
        assertThat(ui.testId("logistics-filter-reset")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(page.url()).doesNotContain(side+"=");
        ui.searchManagerLocation(side,late.getName());
        assertThat(ui.testId("logistics-filter-"+side+"-option-"+late.getId())).isVisible();
        ui.attachScreenshot(testId+" — location remains searchable after reset");
        org.assertj.core.api.Assertions.assertThat(f.read(id(saved))).isEqualTo(saved);
        org.assertj.core.api.Assertions.assertThat(f.read(id(control))).isEqualTo(control);
    }
}
