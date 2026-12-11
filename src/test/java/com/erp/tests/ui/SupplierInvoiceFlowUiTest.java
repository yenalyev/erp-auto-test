package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.SupplierInvoiceFlowFixture;
import com.erp.pages.*;
import com.microsoft.playwright.options.FilePayload;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.erp.fixtures.SupplierInvoiceFlowFixture.*;

@Epic("Документи постачальника") @Feature("Документообіг накладних")
public class SupplierInvoiceFlowUiTest extends BaseUITest {
    private SupplierInvoiceFlowFixture d;
    @BeforeClass(alwaysRun=true) @Override public void baseTestClassSetup() {
        super.baseTestClassSetup(); injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
    }
    private SupplierInvoiceFlowPage arrange() {
        d=new SupplierInvoiceFlowFixture(testContext,apiExecutor);d.arrange();
        // API retry refreshes an expired OAuth session; copy the current cookie into this UI context.
        ok(apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.USER_GET_ME,UserRole.ADMIN));
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN,d.recipient()); return new SupplierInvoiceFlowPage(page);
    }
    @AfterMethod(alwaysRun=true) public void cleanupFlow() { if(d!=null) { try { d.cleanup(); } finally {d=null;} } }
    @Test @TestCaseId("TC-SIF-UI-001")
    public void draftCreatedThroughUiReopensFromRegistry() {
        var ui=arrange().registry(); ui.field("list-create").click();
        ui.chooseSupplier(d.catalog.control.getName(),d.supplier());
        ui.field("form-number").fill(d.marker()+"-ui-draft");
        ui.field("form-service-"+d.service).click();
        ui.field("form-line-0-kind").click();ui.field("form-line-0-kind-unknown").click();
        String name=d.marker()+" оригінал №1";ui.field("form-line-0-document-name").fill(name);
        ui.field("form-line-0-amount").fill("2");
        ui.attachScreenshot("TC-SIF-UI-001 — draft before saving");
        var r=page.waitForResponse(x->x.request().method().equals("POST")&&x.url().endsWith("/supplier-invoices"),
                ()->ui.field("form-save-draft").click());
        org.assertj.core.api.Assertions.assertThat(r.status()).as(r.text()).isBetween(200,299);
        long id=readId(r.text());d.track(id);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("DRAFT");
        ui.registry();ui.field("list-search").fill(d.marker()+"-ui-draft");
        assertThat(ui.field("row-"+id+"-open")).hasText("Відкрити накладну");
        ui.field("row-"+id+"-open").click();
        assertThat(page.getByText(name,new com.microsoft.playwright.Page.GetByTextOptions().setExact(true))).isVisible();
        ui.attachScreenshot("TC-SIF-UI-001 — reopened draft from registry");d.isolation();
    }
    @Test @TestCaseId("TC-SIF-UI-002")
    public void excelPreviewAndReceiveSaveInvoiceTogether() {
        arrange();var ui=new InvoiceImportPage(page).open();ui.upload(d.catalog.workbook(false,false),"invoice.xlsx");
        assertThat(ui.dialog()).isVisible();ui.source(d.catalog.control.getName());
        assertThat(ui.field("row-5-quantity")).hasValue("1234.5");
        ui.attachScreenshot("TC-SIF-UI-002 — Excel preview");ui.field("apply").click();
        assertThat(page.getByTestId("relocation-input-invoice")).isVisible();
        page.getByTestId("relocation-input-invoice-service").click();
        page.getByTestId("relocation-input-invoice-service-"+d.service).click();
        // Current date for both receipt and document; Excel's historical date is still asserted in preview.
        page.getByTestId("relocation-input-invoice-date").fill(d.today);
        ui.attachScreenshot("TC-SIF-UI-002 — imported invoice in receive form");
        var r=page.waitForResponse(x->x.request().method().equals("POST")&&x.url().contains("/relocations/receive"),
                ()->page.getByTestId("relocation-input-submit").click());
        org.assertj.core.api.Assertions.assertThat(r.status()).as(r.text()).isBetween(200,299);
        long receipt=readId(r.text());d.catalog.trackRelocation(receipt);
        Long invoice=new com.google.gson.Gson().fromJson(r.text(),com.google.gson.JsonObject.class).get("supplierInvoiceId").getAsLong();d.track(invoice);
        var saved=d.get(invoice);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("status")).isEqualTo("CLOSED");
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].accResourceId")).isEqualTo(d.catalog.resource.getName());
        org.assertj.core.api.Assertions.assertThat(d.documents(receipt).jsonPath().getString("summary.status")).isEqualTo("COVERED");d.isolation();
    }
    @Test @TestCaseId("TC-SIF-UI-003")
    public void reopenedCardSupportsAddingAndRemovingPositions() {
        var ui=arrange();long receipt=d.receive(4);var body=d.request(d.marker()+"-ui-edit",true,List.of(d.line(4)));
        body.put("sourceRelocationId",receipt);long id=d.create(body);long old=d.lineId(id);
        ui.card(id);ui.reopen(d.marker()+" виправлення");
        assertThat(ui.field("add-line")).hasText("Додати позицію");
        ui.field("add-line").click();ui.field("positions-new-0-kind").click();ui.field("positions-new-0-kind-unknown").click();
        ui.field("positions-new-0-document-name").fill(d.marker()+" додано");ui.field("positions-new-0-amount").fill("1");
        ui.attachScreenshot("TC-SIF-UI-003 — adding to reopened invoice");ui.field("positions-save").click();
        assertThat(ui.field("positions-dialog")).hasCount(0);
        ui.field("edit-lines").click();ui.field("positions-line-"+old+"-remove").click();
        assertThat(ui.field("positions-released")).containsText("знову будуть доступні");
        ui.attachScreenshot("TC-SIF-UI-003 — deleted matched position releases quantity");ui.field("positions-save").click();
        assertThat(ui.field("positions-dialog")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getDouble("matched")).isZero();
        org.assertj.core.api.Assertions.assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isZero();d.isolation();
    }
    private static long readId(String body) { return new com.google.gson.Gson().fromJson(body,com.google.gson.JsonObject.class).get("id").getAsLong(); }

    @Test @TestCaseId("TC-SIF-UI-004")
    public void equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation() {
        var ui=arrange();String name=d.marker()+" прилад";
        d.equipmentReceipt(List.of(Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-seed","provider","FUND")),List.of(),null);
        page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()+"/equipment/create");
        assertThat(page.getByTestId("equipment-create-import")).isVisible();
        page.getByTestId("equipment-create-import-file").setInputFiles(new FilePayload("equipment.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",d.equipmentWorkbook(name)));
        assertThat(page.getByTestId("equipment-create-import-notice")).isVisible();
        assertThat(page.getByTestId("equipment-create-invoice-number")).hasValue(d.marker()+"-ui-equipment");
        assertThat(page.locator("input[id^='accounting-name-']")).hasCount(2);
        for(int i=0;i<2;i++) assertThat(page.locator("input[id^='accounting-name-']").nth(i)).hasValue(name);
        assertThat(page.locator("input[value='"+d.marker()+"-S1']")).isVisible();
        assertThat(page.locator("input[value='"+d.marker()+"-S2']")).isVisible();
        ui.attachScreenshot("TC-SIF-UI-004 — equipment Excel preview before confirmation");
        page.getByTestId("equipment-create-invoice-service").click();
        page.getByTestId("equipment-create-invoice-service-"+d.service).click();
        var providers=page.locator("[data-testid^='equipment-create-item-'][data-testid$='-provider-fund']");
        org.assertj.core.api.Assertions.assertThat(providers.count()).isEqualTo(2);
        for(int i=0;i<2;i++) providers.nth(i).click();
        var r=page.waitForResponse(x->x.request().method().equals("POST")&&x.url().contains("/equipment/receipts"),
                ()->page.getByTestId("equipment-create-submit").click());
        Allure.addAttachment("Equipment UI receive response","application/json",r.text(),".json");
        org.assertj.core.api.Assertions.assertThat(r.status()).as(r.text()).isBetween(200,299);
        var json=new com.google.gson.Gson().fromJson(r.text(),com.google.gson.JsonObject.class);
        long invoice=json.get("supplierInvoiceId").getAsLong();d.track(invoice);
        json.getAsJsonArray("equipments").forEach(e->d.trackEquipment(e.getAsJsonObject().get("id").getAsLong()));
        var saved=d.get(invoice);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("status")).isEqualTo("CLOSED");
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getList("lines[0].units.serialNumber")).containsExactlyInAnyOrder(d.marker()+"-S1",d.marker()+"-S2");d.isolation();
    }
    @Test @TestCaseId("TC-SIF-UI-005")
    public void receivingFromInvoicePrefillsOnlyOutstandingQuantity() {
        var ui=arrange();long id=d.create(d.request(d.marker()+"-remaining",true,List.of(d.line(8))));
        ok(d.receiveRaw(3,Map.of("invoiceId",id),d.lineId(id),null,1));
        ui.card(id);ui.field("receive-resources").click();
        assertThat(page.getByTestId("relocation-input-invoice-number")).hasValue(d.marker()+"-remaining");
        assertThat(page.getByPlaceholder("Кількість")).hasValue("5");
        assertThat(page.getByTestId("relocation-input-source")).hasValue(d.catalog.control.getName());
        ui.attachScreenshot("TC-SIF-UI-005 — remaining quantity and invoice header");
        var r=page.waitForResponse(x->x.request().method().equals("POST")&&x.url().contains("/relocations/receive"),
                ()->page.getByTestId("relocation-input-submit").click());
        org.assertj.core.api.Assertions.assertThat(r.status()).as(r.text()).isBetween(200,299);
        d.catalog.trackRelocation(readId(r.text()));
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("CLOSED");d.isolation();
    }
    @Test @TestCaseId("TC-SIF-UI-006")
    public void controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview() {
        var ui=arrange();
        var supplier=d.catalog.control;
        var settings=new LinkedHashMap<String,Object>(Map.of("name",supplier.getName(),"kind",supplier.getKind(),
                "features",supplier.getFeatures(),"relation",supplier.getRelation(),"accessMode",supplier.getAccessMode(),
                "orderHub",false,"productionGroup",false,"docsTracking",true,"docsTrackingFrom",d.today));
        if(supplier.getParent()!=null) settings.put("parentId",supplier.getParent().getId());
        ok(d.call(com.erp.api.endpoints.ApiEndpointDefinition.STORAGE_PUT_UPDATE,settings,d.supplier()));
        long receipt=d.receive(2);
        String number=d.marker()+"-duplicate-ui";
        var invoice=d.request(number,false,List.of(d.line(2)));invoice.put("documentDate",java.time.LocalDate.parse(d.today).minusDays(3).toString());
        long id=d.create(invoice);
        page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()+"/supplier-documents/control");
        page.getByTestId("documents-control-filter-supplier").click();
        page.getByTestId("documents-control-filter-supplier-search").fill(supplier.getName());
        page.waitForResponse(r->r.url().contains("/control/uncovered-receipts")&&r.url().contains("supplierIds="+d.supplier()),
                ()->page.getByTestId("documents-control-filter-supplier-option-"+d.supplier()).click());
        page.keyboard().press("Escape");
        ui.attachScreenshot("TC-SIF-UI-006 — filtered own receipt before opening");
        var details=page.waitForResponse(r->r.url().matches(".*/relocations/\\d+/documents"),
                ()->page.locator("[data-testid^='documents-control-receipt-row-"+receipt+"-'][data-testid$='-enter']").click());
        Allure.addAttachment("Control receipt details response","application/json",details.text(),".json");
        org.assertj.core.api.Assertions.assertThat(details.url()).endsWith("/relocations/"+receipt+"/documents");
        assertThat(ui.field("form-dialog")).isVisible();ui.field("form-number").fill(number);
        assertThat(ui.field("form-receipt-duplicates")).containsText("уже існує");
        assertThat(ui.field("form-enter")).isDisabled();
        ui.field("form-duplicate-preview-"+id).click();
        assertThat(ui.field("preview-dialog")).isVisible();ui.attachScreenshot("TC-SIF-UI-006 — duplicate preview from control entry");
        ui.field("preview-back").click();
        assertThat(ui.field("form-dialog")).isVisible();assertThat(ui.field("form-number")).hasValue(number);
        ui.field("form-cancel").click();
        page.getByTestId("documents-control-receipt-"+receipt).click();
        assertThat(page.getByTestId("receipt-documents-dialog")).isVisible();
        assertThat(page.getByTestId("receipt-documents-to-enter")).hasText("Внести накладну");
        ui.attachScreenshot("TC-SIF-UI-006 — receipt documents popup");
        org.assertj.core.api.Assertions.assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isZero();d.isolation();
    }
    @Test @TestCaseId("TC-SIF-UI-007")
    public void registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow() {
        var ui=arrange();long draft=d.create(d.request(d.marker()+"-draft-status",false,List.of(d.line(1))));
        long entered=d.create(d.request(d.marker()+"-entered-status",true,List.of(Map.of("kind","UNKNOWN","accResourceId",d.marker()+" невідомо","amount",1))));
        long receipt=d.receive(1);var request=d.request(d.marker()+"-closed-status",true,List.of(d.line(1)));request.put("sourceRelocationId",receipt);long closed=d.create(request);
        long cancelled=d.create(d.request(d.marker()+"-cancelled-status",true,List.of(d.line(1))));
        ok(d.call(com.erp.api.endpoints.ApiEndpointDefinition.SUPPLIER_INVOICE_CANCEL,null,cancelled));
        ui.registry();ui.field("list-search").fill(d.marker());
        Map<Long,String> statuses=Map.of(draft,"Чернетка",entered,"Внесено",closed,"Закрито",cancelled,"Скасовано");
        statuses.forEach((id,label)-> {
            var action=ui.field("row-"+id+"-open");assertThat(action).hasText("Відкрити накладну");
            assertThat(page.getByRole(com.microsoft.playwright.options.AriaRole.ROW).filter(new com.microsoft.playwright.Locator.FilterOptions().setHas(action))).containsText(label);
        });
        assertThat(page.getByRole(com.microsoft.playwright.options.AriaRole.ROW).filter(new com.microsoft.playwright.Locator.FilterOptions().setHas(ui.field("row-"+entered+"-open")))).containsText("Потрібна ідентифікація");
        ui.attachScreenshot("TC-SIF-UI-007 — four statuses and attention reason");d.isolation();
    }
    @Test @TestCaseId("TC-SIF-UI-008")
    @Description("Реальний UI: склад комплекту в попапі надходження → пізня складова → cancel повертає до поточної дії → submit додає її до того самого комплекту й закриває накладну.")
    public void kitCompositionPopupReturnsAndLatePartClosesInvoice() {
        var ui=arrange();
        var templateItems=new ArrayList<Map<String,Object>>();
        for(int i=0;i<2;i++) templateItems.add(Map.of("position",i+1,"quantity",1,"itemType","EQUIPMENT","itemScope","ASSET",
                "name",i==0?"Модуль":"Живлення","defaultName",d.marker()+(i==0?" Модуль":" Живлення"),"itemFilter",Map.of("type","EQUIPMENT")));
        var template=d.template(Map.of("name",d.marker()+" ui kit","items",templateItems));
        long category=d.category();
        var parts=List.of(Map.of("role","Модуль","name",d.marker()+" Модуль","categoryId",category,"parameters",Map.of(),
                "quantity",1,"inventoryNumbers",List.of(),"serialNumbers",List.of(d.marker()+"-M"),"received",true),
                Map.of("role","Живлення","name",d.marker()+" Живлення","categoryId",category,"parameters",Map.of(),
                        "quantity",1,"inventoryNumbers",List.of(),"serialNumbers",List.of(),"received",false));
        var kit=Map.of("serialNumber",d.marker()+"-KIT","invoiceLineIndex",0,"parts",parts);
        var card=Map.<String,Object>of("specificationId",template.jsonPath().getLong("id"),"specificationVersion",template.jsonPath().getLong("version"),
                "templateAction","KEEP","provider","FUND","kits",List.of(kit));
        var invoice=d.receiptInvoice(d.marker()+"-ui-kit",List.of(Map.of("kind","EQUIPMENT","equipmentModelId",template.jsonPath().getLong("equipmentModelId"),"amount",1)));
        var received=d.equipmentReceipt(List.of(),List.of(card),invoice);
        long id=received.jsonPath().getLong("supplierInvoiceId"),kitId=received.jsonPath().getLong("kits[0].id");
        ui.card(id);assertThat(ui.field("review-KIT_INCOMPLETE")).isVisible();
        ui.field("source-receipt").click();var dialog=page.getByTestId("receipt-documents-dialog");
        assertThat(dialog).containsText(d.marker()+" Модуль");
        assertThat(dialog).containsText("Живлення");assertThat(dialog).containsText("Очікується");
        ui.attachScreenshot("TC-SIF-UI-008 — frozen kit composition in receipt popup");
        var accept=dialog.locator("[data-testid$='-receive-part']");accept.click();
        assertThat(page.getByTestId("kit-pending-part-dialog")).isVisible();page.getByTestId("kit-pending-part-cancel").click();
        assertThat(dialog).isVisible();accept.click();page.getByTestId("kit-pending-part-serial").fill(d.marker()+"-LATE");
        ui.attachScreenshot("TC-SIF-UI-008 — late part confirmation");
        var response=page.waitForResponse(r->r.request().method().equals("POST")&&r.url().contains("/pending-parts/")&&r.url().endsWith("/receive"),
                ()->page.getByTestId("kit-pending-part-submit").click());
        Allure.addAttachment("UI late kit part response","application/json",response.text(),".json");
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        var saved=new com.google.gson.Gson().fromJson(response.text(),Map.class);d.trackKitParts(saved);
        org.assertj.core.api.Assertions.assertThat(((Number)saved.get("id")).longValue()).isEqualTo(kitId);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(dialog).isVisible();d.isolation();
    }
}
