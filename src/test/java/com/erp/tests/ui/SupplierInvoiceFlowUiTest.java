package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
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
@BrowserTimezone(BrowserTimezone.KYIV)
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

    @Test(groups="supplier-invoice-layout") @TestCaseId("TC-SIF-UI-019")
    @Description("AC-12: Контроль -> own uncovered receipt -> Внести накладну. At 1083x834 (reported viewport), 768x900 and 1366x900 the dialog has no horizontal overflow and all controls including footer fit. Vertical scrolling remains allowed. Cancel preserves receipt, stock and control invoice. Expected layout stays asserted even if deployed UI overflows.")
    public void receiptInvoiceDialogFitsWithoutHorizontalScroll() {
        var ui=arrange();
        d.catalog.resource=d.catalog.createResource(d.marker()+" 3D, Блок керування Аналакі-2, блок запобіжників");
        var supplier=d.catalog.control;
        var settings=new LinkedHashMap<String,Object>(Map.of("name",supplier.getName(),"kind",supplier.getKind(),
                "features",supplier.getFeatures(),"relation",supplier.getRelation(),"accessMode",supplier.getAccessMode(),
                "orderHub",false,"productionGroup",false,"docsTracking",true,"docsTrackingFrom",d.today));
        if(supplier.getParent()!=null) settings.put("parentId",supplier.getParent().getId());
        ok(d.call(com.erp.api.endpoints.ApiEndpointDefinition.STORAGE_PUT_UPDATE,settings,d.supplier()));
        long receipt=d.receive(5);
        long control=d.create(d.request(d.marker()+"-layout-control",false,List.of(d.line(1))));
        var before=d.get(control).jsonPath().getMap("");
        var documents=d.documents(receipt).jsonPath().getMap("");
        var invoices=d.invoiceIds();
        page.setViewportSize(1083,834);
        page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()+"/supplier-documents/control");
        page.getByTestId("documents-control-filter-supplier").click();
        page.getByTestId("documents-control-filter-supplier-search").fill(supplier.getName());
        page.waitForResponse(r->r.url().contains("/control/uncovered-receipts")&&r.url().contains("supplierIds="+d.supplier()),
                ()->page.getByTestId("documents-control-filter-supplier-option-"+d.supplier()).click());
        page.keyboard().press("Escape");
        page.locator("[data-testid^='documents-control-receipt-row-"+receipt+"-'][data-testid$='-enter']").click();
        assertThat(ui.field("form-dialog")).containsText("Надходження");
        ui.field("form-number").fill(d.marker()+"-layout-receipt");
        ui.selectOnlyService(d.service);
        assertThat(ui.field("form-line-0-amount")).hasValue("5");
        var layout=new org.assertj.core.api.SoftAssertions();
        checkInvoiceDialogWidths(ui,"TC-SIF-UI-019",layout);
        ui.field("form-cancel").click();
        assertThat(ui.field("form-dialog")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(d.invoiceIds()).containsExactlyInAnyOrderElementsOf(invoices);
        org.assertj.core.api.Assertions.assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(before);
        org.assertj.core.api.Assertions.assertThat(d.documents(receipt).jsonPath().getMap("")).isEqualTo(documents);
        org.assertj.core.api.Assertions.assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(5);
        d.isolation();layout.assertAll();
    }

    @Test(groups="supplier-invoice-layout") @TestCaseId("TC-SIF-UI-020")
    @Description("AC-12 regression: registry -> create -> long equipment model name -> add/remove row -> resize 1083/768/1366 -> cancel. No horizontal scrolling or clipped controls at any width, including the footer. No model, invoice or stock mutation after cancelling.")
    public void longNamesAndMultiplePositionsFitInvoiceDialog() {
        var ui=arrange().registry();
        var invoices=d.invoiceIds();
        startUnknownDraft(ui,"-layout-long");
        String model=d.marker()+" Блок керування обладнанням з довгою назвою та додатковими характеристиками для перевірки ширини";
        ui.field("form-line-0-kind").click();ui.field("form-line-0-kind-equipment").click();
        ui.createModel("form-line-0",model);
        ui.field("form-line-0-accounting").fill(model+" — назва постачальника");
        ui.field("form-add-line").click();
        assertThat(ui.field("form-line-1")).isVisible();
        var layout=new org.assertj.core.api.SoftAssertions();
        checkInvoiceDialogWidths(ui,"TC-SIF-UI-020",layout);
        ui.field("form-line-1-remove").click();
        assertThat(ui.field("form-line-1")).hasCount(0);
        assertThat(ui.field("form-line-0-accounting")).hasValue(model+" — назва постачальника");
        ui.field("form-cancel").click();assertThat(ui.field("form-dialog")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(d.modelsNamed(model)).isEmpty();
        org.assertj.core.api.Assertions.assertThat(d.invoiceIds()).containsExactlyInAnyOrderElementsOf(invoices);
        d.catalog.assertUnchanged();d.isolation();layout.assertAll();
    }

    private void checkInvoiceDialogWidths(SupplierInvoiceFlowPage ui,String testId,org.assertj.core.api.SoftAssertions checks) {
        for(int[] size:List.of(new int[]{1083,834},new int[]{768,900},new int[]{1366,900})) {
            String label=testId+" — "+size[0]+"x"+size[1];
            page.setViewportSize(size[0],size[1]);
            ui.attachScreenshot(label+" before footer");
            checks.assertThat(ui.horizontalLayoutProblems(label+" initial bounds")).as(label+" initial layout").isEmpty();
            ui.field("form-enter").scrollIntoViewIfNeeded();
            ui.attachScreenshot(label+" footer");
            checks.assertThat(ui.horizontalLayoutProblems(label+" footer bounds")).as(label+" footer layout").isEmpty();
        }
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-UI-015")
    @Description("AC-11 real user flow: registry -> new invoice -> equipment -> search -> Create model -> badge -> attach scan -> enter -> registry/card/editor. Before save no model; API readback and reopened UI must retain model ID/name, document name and serial.")
    public void newModelCanBeCreatedAndReopenedThroughInvoiceUi() {
        var ui=arrange().registry();startUnknownDraft(ui,"-new-model-ui");
        String name=d.marker()+" Новий прилад",document=d.marker()+" назва постачальника",serial=d.marker()+"-UI-SN";
        ui.field("form-line-0-kind").click();ui.field("form-line-0-kind-equipment").click();
        ui.createModel("form-line-0",name);ui.field("form-line-0-accounting").fill(document);
        ui.field("form-line-0-serials").fill(serial);ui.field("form-line-0-amount").fill("2");
        org.assertj.core.api.Assertions.assertThat(d.modelsNamed(name)).isEmpty();
        ui.attachScreenshot("TC-SIF-UI-015 — new model selected before persistence");
        ui.field("form-file-input").setInputFiles(new FilePayload("invoice.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", d.catalog.workbook(false, false)));
        var response=page.waitForResponse(r->r.request().method().equals("POST")&&r.url().endsWith("/supplier-invoices"),
                ()->ui.field("form-enter").click());
        Allure.addAttachment("Create model UI response","application/json",response.text(),".json");
        if(response.status()/100==2) d.track(readId(response.text()));
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        long id=readId(response.text());assertThat(ui.field("form-dialog")).hasCount(0);
        var saved=d.get(id);org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("status")).isEqualTo("ENTERED");
        assertUiModelSaved(id,name);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].accResourceId")).isEqualTo(document);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].units[0].serialNumber")).isEqualTo(serial);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getDouble("lines[0].amount")).isEqualTo(2);
        ui.registry();ui.field("list-search").fill(d.marker()+"-new-model-ui");ui.field("row-"+id+"-open").click();
        assertThat(ui.field("line-"+d.lineId(id))).containsText(name);assertThat(ui.field("line-"+d.lineId(id))).containsText(document);
        ui.attachScreenshot("TC-SIF-UI-015 — persisted model on reopened invoice");
        ui.field("edit").click();assertThat(ui.field("form-line-0-item")).containsText(name);
        assertThat(ui.field("form-line-0-accounting")).hasValue(document);assertThat(ui.field("form-line-0-serials")).hasValue(serial);
        ui.attachScreenshot("TC-SIF-UI-015 — model and document data in reopened editor");d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-UI-016")
    @Description("AC-11: selecting a new model only changes local form state; cancel leaves catalogue and invoice registry unchanged. Existing model search remains selectable, has no Create option for exact match and saves the same model ID.")
    public void cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable() {
        var ui=arrange();String existing=d.marker()+" Existing model",cancelled=d.marker()+" Cancelled model";
        long control=d.create(d.request(d.marker()+"-existing-control",false,List.of(d.newModelLine(existing,1))));
        var before=d.get(control).jsonPath().getMap("");var ids=d.invoiceIds();
        ui.registry();startUnknownDraft(ui,"-cancel-model");
        ui.field("form-line-0-kind").click();ui.field("form-line-0-kind-equipment").click();ui.createModel("form-line-0",cancelled);
        ui.attachScreenshot("TC-SIF-UI-016 — pending model before cancel");
        org.assertj.core.api.Assertions.assertThat(d.modelsNamed(cancelled)).isEmpty();
        ui.field("form-cancel").click();assertThat(ui.field("form-dialog")).hasCount(0);
        org.assertj.core.api.Assertions.assertThat(d.modelsNamed(cancelled)).isEmpty();
        org.assertj.core.api.Assertions.assertThat(d.invoiceIds()).containsExactlyInAnyOrderElementsOf(ids);
        startUnknownDraft(ui,"-select-existing");ui.field("form-line-0-kind").click();ui.field("form-line-0-kind-equipment").click();
        ui.selectModel("form-line-0",existing);ui.attachScreenshot("TC-SIF-UI-016 — existing model selected without duplicate");
        long id=saveFieldsDraft(ui);ui.card(id);assertThat(ui.field("line-"+d.lineId(id))).containsText(existing);
        assertUiModelSaved(id,existing);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("DRAFT");
        org.assertj.core.api.Assertions.assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(before);
        org.assertj.core.api.Assertions.assertThat(d.modelsNamed(cancelled)).isEmpty();d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-new-model") @TestCaseId("TC-SIF-UI-017")
    @Description("AC-11 real edit: UNKNOWN invoice with sibling -> edit equipment -> Create model -> save/reopen. API GET checks model, accounting name and stable IDs/sibling. Known dev API defect: this valid change returns HTTP 500 instead of saving; retain the expected successful UI save assertion.")
    public void editNewModelThroughInvoiceUi() {
        var ui=arrange();String document=d.marker()+" original document";
        var unknown=new LinkedHashMap<String,Object>(Map.of("kind","UNKNOWN","accResourceId",document,"amount",1));
        long id=d.create(d.request(d.marker()+"-ui-model-edit",false,List.of(unknown,d.line(d.catalog.sibling.getId(),2))));
        long line=d.lineId(id);var sibling=d.get(id).jsonPath().getMap("lines[1]");String edited=d.marker()+" UI edited model";
        ui.card(id);ui.field("edit").click();ui.field("form-line-0-kind").click();ui.field("form-line-0-kind-equipment").click();
        ui.createModel("form-line-0",edited);ui.attachScreenshot("TC-SIF-UI-017 — new model in invoice editor");
        saveEditedInvoice(ui,id);page.reload();assertThat(ui.field("line-"+line)).containsText(edited);assertUiModelSaved(id,edited);
        org.assertj.core.api.Assertions.assertThat(d.lineId(id)).isEqualTo(line);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getMap("lines[1]")).isEqualTo(sibling);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getString("lines[0].accResourceId")).isEqualTo(document);
        assertThat(ui.field("line-"+line)).containsText(document);
        ui.attachScreenshot("TC-SIF-UI-017 — saved model and accounting name after reload");
        ui.field("edit").click();
        assertThat(ui.field("form-line-0-item")).containsText(edited);
        assertThat(ui.field("form-line-0-accounting")).hasValue(document);
        assertThat(ui.field("form-line-1-item")).containsText(d.catalog.sibling.getName());
        assertThat(ui.field("form-line-1-amount")).hasValue("2");
        ui.attachScreenshot("TC-SIF-UI-017 — reopened editor retains model and sibling");
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups={"supplier-invoice-new-model","supplier-invoice-model-identify"}) @TestCaseId("TC-SIF-UI-018")
    @Description("AC-11 independent real identification flow: UNKNOWN -> Identify -> equipment -> search -> Create model -> submit/reload. Verify model ID, original document name, stable row ID and unchanged control invoice; independent of the known edit defect.")
    public void identifyNewModelThroughInvoiceUi() {
        var ui=arrange();long id=d.create(d.request(d.marker()+"-ui-identify-control",false,List.of(d.line(1))));
        var control=d.get(id).jsonPath().getMap("");String document=d.marker()+" original document";
        var unknown=new LinkedHashMap<String,Object>(Map.of("kind","UNKNOWN","accResourceId",document,"amount",1));
        long other=d.create(d.request(d.marker()+"-ui-model-identify",false,List.of(unknown)));
        long otherLine=d.lineId(other);String identified=d.marker()+" UI identified model";
        ui.card(other);ui.field("line-"+otherLine+"-identify").click();
        ui.field("identify-kind").click();ui.field("identify-kind-equipment").click();ui.createModel("identify",identified);
        ui.attachScreenshot("TC-SIF-UI-018 — new model during identification");
        var response=page.waitForResponse(r->r.request().method().equals("PUT")&&r.url().contains("/supplier-invoices/"+other+"/lines/")&&r.url().endsWith("/item"),
                ()->ui.field("identify-submit").click());
        Allure.addAttachment("Identify model UI response","application/json",response.text(),".json");
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        assertThat(ui.field("identify-dialog")).hasCount(0);page.reload();
        assertThat(ui.field("line-"+otherLine)).containsText(identified);assertUiModelSaved(other,identified);
        org.assertj.core.api.Assertions.assertThat(d.lineId(other)).isEqualTo(otherLine);
        org.assertj.core.api.Assertions.assertThat(d.get(other).jsonPath().getString("lines[0].accResourceId")).isEqualTo(document);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getMap("")).isEqualTo(control);
        ui.attachScreenshot("TC-SIF-UI-018 — identified model after reload");d.catalog.assertUnchanged();d.isolation();
    }

    private void assertUiModelSaved(long id,String name) {
        var models=d.modelsNamed(name);org.assertj.core.api.Assertions.assertThat(models).hasSize(1);
        var saved=d.get(id);
        org.assertj.core.api.Assertions.assertThat(models.getFirst().get("status")).isEqualTo("ACTIVE");
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getLong("lines[0].equipmentModelId")).isEqualTo(number(models.getFirst().get("id")));
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].itemName")).isEqualTo(name);
    }

    @Test(groups={"supplier-invoice-fields","supplier-invoice-manual-sum-edit"}) @TestCaseId("TC-SIF-UI-009")
    @Description("AC-10.3/4/5, 2026-12-14: real form overrides automatic 20.50 with 99.99, changes quantity and price, saves, reopens editor, changes both again, saves and verifies API/card. Client sends manualSum, never computed sum.")
    public void manualSumCanBeEnteredAndSurvivesSaveAndReopen() {
        var ui=arrange().registry();startUnknownDraft(ui,"-manual-ui");
        ui.field("form-line-0-nomenclature-code").fill("00070196896");
        ui.field("form-line-0-document-unit").fill("ящ.");ui.field("form-line-0-grade").fill("ІІ / А");
        ui.field("form-line-0-amount").fill("2");ui.field("form-line-0-price").fill("10.25");
        ui.attachScreenshot("TC-SIF-UI-009 — all fields before manual sum entry");
        assertThat(ui.editableSum("form-line-0")).hasCount(1);
        assertThat(ui.editableSum("form-line-0")).isEditable();
        ui.editableSum("form-line-0").fill("99.99");
        ui.field("form-line-0-amount").fill("3");ui.field("form-line-0-price").fill("5");
        assertThat(ui.editableSum("form-line-0")).hasValue("99.99");
        long id=saveFieldsDraft(ui);var saved=d.get(id);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getDouble("lines[0].sum")).isEqualTo(99.99);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getDouble("lines[0].manualSum")).isEqualTo(99.99);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].nomenclatureCode")).isEqualTo("00070196896");
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].documentUnit")).isEqualTo("ящ.");
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].grade")).isEqualTo("ІІ / А");
        ui.registry();ui.field("list-search").fill(d.marker()+"-manual-ui");ui.field("row-"+id+"-open").click();
        assertThat(ui.field("line-"+d.lineId(id)).getByRole(com.microsoft.playwright.options.AriaRole.CELL).nth(5)).hasText("99,99");
        ui.attachScreenshot("TC-SIF-UI-009 — manually entered sum after reopening");
        ui.field("edit").click();assertThat(ui.editableSum("form-line-0")).hasValue("99.99");
        ui.field("form-line-0-amount").fill("4");ui.field("form-line-0-price").fill("7");
        assertThat(ui.editableSum("form-line-0")).hasValue("99.99");saveEditedInvoice(ui,id);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getDouble("lines[0].sum")).isEqualTo(99.99);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getDouble("lines[0].amount")).isEqualTo(4);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getDouble("lines[0].unitPrice")).isEqualTo(7);
        ui.attachScreenshot("TC-SIF-UI-009 — manual priority after persisted replay");d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups={"supplier-invoice-manual-sum","supplier-invoice-manual-sum-edit"}) @TestCaseId("TC-SIF-UI-012")
    @Description("AC-10.1/4/5: create manual 99.99 without unitPrice using real UI, reopen card/editor, mutate amount and manual sum to 88.88, save and reopen; API price must remain null.")
    public void manualSumWithoutPricePersistsAcrossUiCreateAndEdit() {
        var ui=arrange().registry();startUnknownDraft(ui,"-manual-no-price");
        assertThat(ui.field("form-line-0-price")).hasValue("");
        assertThat(ui.editableSum("form-line-0")).isEditable();ui.editableSum("form-line-0").fill("99.99");
        ui.attachScreenshot("TC-SIF-UI-012 — manual sum without price before create");
        long id=saveFieldsDraft(ui);assertMoneyWithoutPrice(id,99.99);
        ui.card(id);assertCardMoney(ui,id,"99,99","—");ui.field("edit").click();
        assertThat(ui.editableSum("form-line-0")).hasValue("99.99");assertThat(ui.field("form-line-0-price")).hasValue("");
        ui.field("form-line-0-amount").fill("3");assertThat(ui.editableSum("form-line-0")).hasValue("99.99");
        ui.field("form-line-0-price").fill("10.25");assertThat(ui.editableSum("form-line-0")).hasValue("99.99");
        ui.attachScreenshot("TC-SIF-UI-012 — first price entry preserves manual 99.99");
        ui.field("form-line-0-price").fill("");assertThat(ui.editableSum("form-line-0")).hasValue("99.99");
        ui.editableSum("form-line-0").fill("88.88");
        ui.attachScreenshot("TC-SIF-UI-012 — edit manual sum with price still empty");saveEditedInvoice(ui,id);
        assertMoneyWithoutPrice(id,88.88);
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getDouble("lines[0].amount")).isEqualTo(3);
        page.reload();assertCardMoney(ui,id,"88,88","—");ui.field("edit").click();
        assertThat(ui.editableSum("form-line-0")).hasValue("88.88");assertThat(ui.field("form-line-0-price")).hasValue("");
        ui.attachScreenshot("TC-SIF-UI-012 — reopened edit preserves empty price and manual sum");
        d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups="supplier-invoice-manual-sum") @TestCaseId("TC-SIF-UI-013")
    @Description("AC-10.2: no manual entry, real amount 2 -> 3 and price=10.25; displayed auto sum 20.50 -> 30.75. Save/reopen and amount=4 must produce 41.00 without persisted manual override.")
    public void automaticSumRecalculatesThroughUiAndAfterReopen() {
        var ui=arrange().registry();startUnknownDraft(ui,"-auto-sum");
        ui.field("form-line-0-amount").fill("2");ui.field("form-line-0-price").fill("10.25");
        assertAutomaticPreview(ui,"20,50");ui.field("form-line-0-amount").fill("3");assertAutomaticPreview(ui,"30,75");
        ui.attachScreenshot("TC-SIF-UI-013 — automatic sum after quantity change");
        long id=saveFieldsDraft(ui);assertAutomaticApi(id,30.75);ui.card(id);assertCardMoney(ui,id,"30,75","10,25");
        ui.field("edit").click();assertAutomaticPreview(ui,"30,75");
        ui.field("form-line-0-amount").fill("4");assertAutomaticPreview(ui,"41,00");
        ui.attachScreenshot("TC-SIF-UI-013 — automatic mode retained after reopen");saveEditedInvoice(ui,id);
        assertAutomaticApi(id,41);page.reload();assertCardMoney(ui,id,"41,00","10,25");d.catalog.assertUnchanged();d.isolation();
    }

    @Test(groups={"supplier-invoice-manual-sum","supplier-invoice-manual-sum-edit"}) @TestCaseId("TC-SIF-UI-014")
    @Description("AC-10.1/5 edit reopened invoice from receipt: actual positions dialog edits manualSum=99.99 without a price; card/reopened dialog/API verify persistence and sibling invoice isolation.")
    public void positionsDialogSavesManualSumWithoutPrice() {
        var ui=arrange();
        long control=d.create(d.request(d.marker()+"-position-control-ui",false,List.of(d.line(d.catalog.sibling.getId(),1))));
        var sibling=d.get(control).jsonPath().getMap("");long receipt=d.receive(2);
        var request=d.request(d.marker()+"-position-sum-ui",true,List.of(d.line(2)));request.put("sourceRelocationId",receipt);
        long id=d.create(request),line=d.lineId(id);
        ui.card(id);ui.reopen(d.marker()+" редагування ручної суми");ui.field("edit-lines").click();
        assertThat(ui.editableSum("positions-line-"+line)).isEditable();ui.editableSum("positions-line-"+line).fill("99.99");
        ui.attachScreenshot("TC-SIF-UI-014 — entered line sum edited without price");
        var response=page.waitForResponse(r->r.request().method().equals("PUT")&&r.url().endsWith("/supplier-invoices/"+id+"/positions"),
                ()->ui.field("positions-save").click());
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        assertThat(ui.field("positions-dialog")).hasCount(0);assertMoneyWithoutPrice(id,99.99);
        page.reload();assertCardMoney(ui,id,"99,99","—");ui.field("edit-lines").click();
        assertThat(ui.editableSum("positions-line-"+line)).hasValue("99.99");
        org.assertj.core.api.Assertions.assertThat(d.get(control).jsonPath().getMap("")).isEqualTo(sibling);
        org.assertj.core.api.Assertions.assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(2);
        org.assertj.core.api.Assertions.assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(2);
        ui.attachScreenshot("TC-SIF-UI-014 — reopened positions retains manual sum");d.isolation();
    }

    @Step("UI save edited invoice, wait for successful response and editor close")
    private void saveEditedInvoice(SupplierInvoiceFlowPage ui,long id) {
        var response=page.waitForResponse(r->r.request().method().equals("PUT")&&r.url().endsWith("/supplier-invoices/"+id),
                ()->ui.field("form-save").click());
        Allure.addAttachment("Edited invoice UI response","application/json",response.text(),".json");
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        assertThat(ui.field("form-dialog")).hasCount(0);
    }
    private void assertMoneyWithoutPrice(long id,double sum) {
        var saved=d.get(id);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getDouble("lines[0].sum")).isEqualTo(sum);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getDouble("lines[0].manualSum")).isEqualTo(sum);
        org.assertj.core.api.Assertions.assertThat((Object)saved.jsonPath().get("lines[0].unitPrice")).isNull();
    }
    private void assertAutomaticApi(long id,double sum) {
        var saved=d.get(id);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getDouble("lines[0].sum")).isEqualTo(sum);
        org.assertj.core.api.Assertions.assertThat((Object)saved.jsonPath().get("lines[0].manualSum")).isNull();
    }
    private void assertCardMoney(SupplierInvoiceFlowPage ui,long id,String sum,String price) {
        var cells=ui.field("line-"+d.lineId(id)).getByRole(com.microsoft.playwright.options.AriaRole.CELL);
        assertThat(cells.nth(4)).hasText(price);assertThat(cells.nth(5)).hasText(sum);
    }
    private void assertAutomaticPreview(SupplierInvoiceFlowPage ui,String sum) {
        assertThat(ui.editableSum("form-line-0")).hasValue("");
        assertThat(ui.editableSum("form-line-0")).hasAttribute("placeholder",sum);
    }

    @Test(groups="supplier-invoice-fields") @TestCaseId("TC-SIF-UI-010")
    public void documentFieldsRenderAndCanBeEditedThroughPositionsDialog() {
        var ui=arrange();var line=d.line(2);
        line.putAll(Map.of("nomenclatureCode","00070196896","documentUnit","ящ.","grade","ІІ / А","unitPrice",10.25));
        long sibling=d.create(d.request(d.marker()+"-card-control",false,List.of(d.line(d.catalog.sibling.getId(),1))));
        var siblingBefore=d.get(sibling).jsonPath().getMap("");
        long receipt=d.receive(2);var request=d.request(d.marker()+"-card-fields",true,List.of(line));
        request.put("sourceRelocationId",receipt);long id=d.create(request);long lineId=d.lineId(id);
        ui.card(id);var cells=ui.field("line-"+lineId).getByRole(com.microsoft.playwright.options.AriaRole.CELL);
        assertThat(cells.nth(1)).hasText("00070196896");assertThat(cells.nth(2)).hasText("ящ.");
        assertThat(cells.nth(3)).hasText("ІІ / А");assertThat(cells.nth(4)).hasText("10,25");
        assertThat(ui.field("line-"+lineId).locator("xpath=ancestor::table").locator("thead th").nth(5)).containsText("Сума");
        ui.attachScreenshot("TC-SIF-UI-010 — document columns before editing");
        ui.reopen(d.marker()+" уточнити реквізити");ui.field("edit-lines").click();
        assertThat(ui.field("positions-line-"+lineId+"-nomenclature-code")).hasValue("00070196896");
        ui.field("positions-line-"+lineId+"-nomenclature-code").fill("00000002");
        ui.field("positions-line-"+lineId+"-document-unit").fill("компл.");ui.field("positions-line-"+lineId+"-grade").fill("");
        ui.attachScreenshot("TC-SIF-UI-010 — document fields edited through UI");
        var response=page.waitForResponse(r->r.request().method().equals("PUT")&&r.url().endsWith("/supplier-invoices/"+id+"/positions"),
                ()->ui.field("positions-save").click());
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        assertThat(ui.field("positions-dialog")).hasCount(0);page.reload();
        assertThat(cells.nth(1)).hasText("00000002");assertThat(cells.nth(2)).hasText("компл.");
        assertThat(cells.nth(3)).hasText("—");assertThat(cells.nth(4)).hasText("10,25");
        var saved=d.get(id);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].nomenclatureCode")).isEqualTo("00000002");
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].documentUnit")).isEqualTo("компл.");
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("lines[0].grade")).isNull();
        org.assertj.core.api.Assertions.assertThat(d.get(sibling).jsonPath().getMap("")).isEqualTo(siblingBefore);
        org.assertj.core.api.Assertions.assertThat(d.documents(receipt).jsonPath().getDouble("lines[0].covered")).isEqualTo(2);
        org.assertj.core.api.Assertions.assertThat(d.catalog.stock(d.recipient(),d.catalog.resource.getId())).isEqualTo(2);
        ui.attachScreenshot("TC-SIF-UI-010 — persisted document fields after reload");d.isolation();
    }

    @Test(groups="supplier-invoice-fields") @TestCaseId("TC-SIF-UI-011")
    public void blankOptionalDocumentFieldsCanBeSavedThroughUi() {
        var ui=arrange().registry();startUnknownDraft(ui,"-blank-ui");
        for(String suffix:List.of("nomenclature-code","document-unit","grade","price"))
            assertThat(ui.field("form-line-0-"+suffix)).hasValue("");
        ui.attachScreenshot("TC-SIF-UI-011 — optional fields left blank");long id=saveFieldsDraft(ui);
        var saved=d.get(id);
        for(String field:List.of("nomenclatureCode","documentUnit","grade","unitPrice"))
            org.assertj.core.api.Assertions.assertThat((Object)saved.jsonPath().get("lines[0]."+field)).as(field).isNull();
        ui.card(id);var cells=ui.field("line-"+d.lineId(id)).getByRole(com.microsoft.playwright.options.AriaRole.CELL);
        for(int i=1;i<=4;i++) assertThat(cells.nth(i)).hasText("—");
        ui.attachScreenshot("TC-SIF-UI-011 — reopened invoice with empty optional fields");d.catalog.assertUnchanged();d.isolation();
    }

    private void startUnknownDraft(SupplierInvoiceFlowPage ui,String suffix) {
        ui.field("list-create").click();ui.chooseSupplier(d.catalog.control.getName(),d.supplier());
        ui.field("form-number").fill(d.marker()+suffix);ui.selectOnlyService(d.service);
        ui.field("form-line-0-kind").click();ui.field("form-line-0-kind-unknown").click();
        ui.field("form-line-0-document-name").fill(d.marker()+" документарна назва");ui.field("form-line-0-amount").fill("1");
    }
    private long saveFieldsDraft(SupplierInvoiceFlowPage ui) {
        var response=page.waitForResponse(r->r.request().method().equals("POST")&&r.url().endsWith("/supplier-invoices"),
                ()->ui.field("form-save-draft").click());
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        long id=readId(response.text());d.track(id);return id;
    }
    @Test(groups="supplier-invoice-adjacent") @TestCaseId("TC-SIF-UI-001")
    public void draftCreatedThroughUiReopensFromRegistry() {
        var ui=arrange().registry(); ui.field("list-create").click();
        ui.chooseSupplier(d.catalog.control.getName(),d.supplier());
        ui.field("form-number").fill(d.marker()+"-ui-draft");
        ui.selectOnlyService(d.service);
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
    @Test(groups="supplier-invoice-preview") @TestCaseId("TC-SIF-UI-002")
    public void excelPreviewAndReceiveSaveInvoiceTogether() {
        arrange();var ui=new InvoiceImportPage(page).open();ui.upload(d.catalog.workbook(false,false),"invoice.xlsx");
        assertThat(ui.dialog()).isVisible();ui.source(d.catalog.control.getName());
        assertThat(ui.field("date")).hasText("05.11.2026");
        assertThat(ui.field("number")).hasValue(d.marker());
        assertThat(ui.field("row-5-quantity")).hasValue("1234.5");
        ui.attachScreenshot("TC-SIF-UI-002 — Excel preview");ui.field("apply").click();
        assertThat(page.getByTestId("relocation-input-invoice")).isVisible();
        assertThat(page.getByTestId("relocation-input-invoice-date")).hasText("05.11.2026");
        page.getByTestId("relocation-input-invoice-service").click();
        page.getByTestId("relocation-input-invoice-service-"+d.service).click();
        // Current date for both receipt and document; Excel's historical date is still asserted in preview.
        ui.setInvoiceDate(java.time.LocalDate.parse(d.today));
        ui.attachScreenshot("TC-SIF-UI-002 — imported invoice in receive form");
        var r=page.waitForResponse(x->x.request().method().equals("POST")&&x.url().contains("/relocations/receive"),
                ()->page.getByTestId("relocation-input-submit").click());
        org.assertj.core.api.Assertions.assertThat(r.status()).as(r.text()).isBetween(200,299);
        long receipt=readId(r.text());d.catalog.trackRelocation(receipt);
        Long invoice=new com.google.gson.Gson().fromJson(r.text(),com.google.gson.JsonObject.class).get("supplierInvoiceId").getAsLong();d.track(invoice);
        var saved=d.get(invoice);
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("number")).isEqualTo(d.marker());
        org.assertj.core.api.Assertions.assertThat(saved.jsonPath().getString("documentDate")).isEqualTo(d.today);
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

    @Test(groups={"supplier-invoice-preview","supplier-invoice-equipment-preview"}) @TestCaseId("TC-SIF-UI-004")
    public void equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation() {
        var ui=arrange();String name=d.marker()+" прилад";
        d.equipmentReceipt(List.of(Map.of("name",name,"categoryId",d.category(),"serialNumber",d.marker()+"-seed","provider","VOLUNTEER")),List.of(),null);
        page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()+"/equipment/create");
        assertThat(page.getByTestId("equipment-create-import")).isVisible();
        page.getByTestId("equipment-create-import-file").setInputFiles(new FilePayload("equipment.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",d.equipmentWorkbook(name)));
        assertThat(page.getByTestId("equipment-create-import-notice")).isVisible();
        assertThat(page.getByTestId("equipment-create-invoice-number")).hasValue(d.marker()+"-ui-equipment");
        assertThat(page.getByTestId("equipment-create-invoice-date")).hasText(
                java.time.LocalDate.parse(d.today).format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")));
        assertThat(page.locator("input[id^='accounting-name-']")).hasCount(2);
        for(int i=0;i<2;i++) assertThat(page.locator("input[id^='accounting-name-']").nth(i)).hasValue(name);
        assertThat(page.locator("input[value='"+d.marker()+"-S1']")).isVisible();
        assertThat(page.locator("input[value='"+d.marker()+"-S2']")).isVisible();
        ui.attachScreenshot("TC-SIF-UI-004 — equipment Excel preview before confirmation");
        page.getByTestId("equipment-create-invoice-service").click();
        page.getByTestId("equipment-create-invoice-service-"+d.service).click();
        var providers=page.locator("[data-testid^='equipment-create-item-'][data-testid$='-provider-volunteer']");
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
    @Test(groups="supplier-invoice-preview") @TestCaseId("TC-SIF-UI-006")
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
        assertThat(ui.field("preview-dialog")).isVisible();
        assertThat(ui.field("preview-dialog")).containsText(number);
        assertThat(ui.field("preview-dialog")).containsText(supplier.getName());
        assertThat(ui.field("preview-line-"+d.lineId(id))).containsText(d.catalog.resource.getName());
        assertThat(ui.field("preview-open")).hasAttribute("href","/supplier-invoices/"+id);
        ui.attachScreenshot("TC-SIF-UI-006 — loaded duplicate preview from control entry");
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
    @Test(groups={"supplier-invoice-kits","supplier-invoice-kits-ui","supplier-invoice-plain-kit-ui"})
    @TestCaseId("TC-SIF-UI-021")
    @Description("AC-05. Імпорт Excel на один комплект у формі нового майна. Без шаблону, KEEP, "
            +"модуль received=true, блок живлення received=false. Прийняти блок через надходження "
            +"та перевірити автоматичне закриття цієї накладної після повторного відкриття.")
    public void receivePlainKitAndCompleteInvoiceThroughUi() {
        completePlainKitThroughUi("TC-SIF-UI-021");
    }

    @Test(groups={"supplier-invoice-kits","supplier-invoice-kits-ui","supplier-invoice-plain-kit-ui","supplier-invoice-late-date"})
    @TestCaseId("TC-SIF-UI-022")
    @Description("AC-05. Після приймання пізньої складової повторно відкрити документи надходження. "
            +"Відомий дефект dev — між днем і місяцем відображаються час та Z. "
            +"Очікується дата з форми у форматі ДД.ММ.РРРР у рядку прийнятого блока живлення.")
    public void lateKitPartReceiptDateHasCalendarFormat() {
        var completed=completePlainKitThroughUi("TC-SIF-UI-022");
        Allure.step("Звірити дату в рядку пізньої складової за її серійним номером",()-> {
            var details=completed.line().getByText("S/N "+d.marker()+"-LATE");
            assertThat(details).hasCount(1);
            String text=details.innerText().strip();
            String actual=text.substring(text.lastIndexOf('·')+1).strip();
            String expected=completed.formDate();
            Allure.addAttachment("Late part date","Дата у формі — "+expected+"\nРядок — "+text+"\nДата у складі — "+actual);
            org.assertj.core.api.Assertions.assertThat(expected).as("Дата у формі приймання").matches("\\d{2}\\.\\d{2}\\.\\d{4}");
            org.assertj.core.api.Assertions.assertThat(actual)
                    .as("Дата приймання блока живлення %s-LATE (ДД.ММ.РРРР)",d.marker()).isEqualTo(expected);
        });
    }

    private record CompletedKit(com.microsoft.playwright.Locator line,String formDate) {}

    private CompletedKit completePlainKitThroughUi(String testId) {
        var ui=arrange();
        String name=d.marker()+" комплект",serial=d.marker()+"-KIT",number=d.marker()+"-ui-equipment";
        long category=d.category();
        var form=new KitReceiptPage(page).importPlainKit(d.equipmentWorkbook(name,List.of(serial)),number,d.service,name,serial);
        form.agreedParts(d.marker(),category);
        form.screenshot(testId+" — без шаблону, одна з двох складових прийнята");
        var response=page.waitForResponse(r->"POST".equals(r.request().method())
                        && r.url().endsWith(ApiEndpointDefinition.EQUIPMENT_POST_RECEIPTS.getPath()),
                ()->page.getByTestId("equipment-create-submit").click());
        var receipt=new io.restassured.builder.ResponseBuilder().setStatusCode(response.status())
                .setContentType("application/json").setBody(response.text()).build();
        d.trackEquipmentReceipt(receipt);
        Allure.addAttachment("UI receipt HTTP",Integer.toString(response.status()));
        Allure.addAttachment("Equipment receipt","application/json",response.text(),".json");
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isEqualTo(201);
        var data=receipt.jsonPath();
        org.assertj.core.api.Assertions.assertThat(data.getList("kits")).hasSize(1);
        long invoice=data.getLong("supplierInvoiceId"),kit=data.getLong("kits[0].id");
        org.assertj.core.api.Assertions.assertThat(data.getString("kits[0].serialNumber")).isEqualTo(serial);
        long module=data.getLong("kits[0].outOfSpecificationEquipment[0].id");
        assertPlainKit(invoice,kit,module,false);

        ui.card(invoice);
        var heading=page.getByRole(com.microsoft.playwright.options.AriaRole.HEADING)
                .filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(number));
        assertThat(heading).containsText("Внесено");
        assertThat(ui.field("review-KIT_INCOMPLETE")).isVisible();
        ui.attachScreenshot(testId+" — відкрита накладна, неповний комплект");
        ui.field("source-receipt").click();
        var line=page.getByTestId("receipt-documents-line-"+kit);
        assertThat(line).containsText(d.marker()+"-MODULE");
        assertThat(line).containsText("Блок живлення");
        assertThat(line).containsText("Очікується");
        ui.attachScreenshot(testId+" — погоджений склад до доукомплектування");
        var accept=page.getByTestId("receipt-documents-line-"+kit+"-receive-part");
        accept.click();
        String formDate=page.getByTestId("kit-pending-part-date").innerText().strip();
        receiveLatePart(ui,kit,testId);
        assertThat(page.getByTestId("kit-pending-part-dialog")).isHidden();
        ui.card(invoice);
        assertThat(heading).containsText("Закрито");
        assertThat(ui.field("review-KIT_INCOMPLETE")).isHidden();
        ui.attachScreenshot(testId+" — накладна автоматично закрита");
        ui.field("source-receipt").click();
        assertThat(line).containsText(d.marker()+"-MODULE");
        assertThat(line).containsText(d.marker()+"-LATE");
        assertThat(line.getByText("Прийнято",new com.microsoft.playwright.Locator.GetByTextOptions().setExact(true))).hasCount(2);
        assertThat(accept).isHidden();
        ui.attachScreenshot(testId+" — обидві складові прийнято до того самого комплекту");
        assertPlainKit(invoice,kit,module,true);
        d.isolation();
        return new CompletedKit(line,formDate);
    }

    @Step("Звірити склад комплекту, початковий модуль і прив’язку накладної через GET")
    private void assertPlainKit(long invoice,long kit,long module,boolean complete) {
        var saved=ok(d.call(ApiEndpointDefinition.EQUIPMENT_KIT_GET_BY_ID,null,kit)).jsonPath();
        org.assertj.core.api.Assertions.assertThat(saved.getLong("id")).isEqualTo(kit);
        org.assertj.core.api.Assertions.assertThat(saved.getMap("specification")).isNull();
        org.assertj.core.api.Assertions.assertThat(saved.getBoolean("complete")).isEqualTo(complete);
        var units=saved.<Map<String,Object>>getList("outOfSpecificationEquipment");
        org.assertj.core.api.Assertions.assertThat(units).hasSize(complete?2:1).anySatisfy(u->
                org.assertj.core.api.Assertions.assertThat(u).containsEntry("kitItemName","Модуль")
                        .containsEntry("serialNumber",d.marker()+"-MODULE").satisfies(m->
                                org.assertj.core.api.Assertions.assertThat(number(m.get("id"))).isEqualTo(module)));
        if(complete) {
            org.assertj.core.api.Assertions.assertThat(units).anySatisfy(u->org.assertj.core.api.Assertions.assertThat(u)
                    .containsEntry("kitItemName","Блок живлення").containsEntry("serialNumber",d.marker()+"-LATE"));
        } else {
            org.assertj.core.api.Assertions.assertThat(saved.getList("pendingParts.role",String.class))
                    .containsExactly("Блок живлення");
        }
        var document=d.get(invoice).jsonPath();
        org.assertj.core.api.Assertions.assertThat(document.getString("status")).isEqualTo(complete?"CLOSED":"ENTERED");
        org.assertj.core.api.Assertions.assertThat(document.getList("lines[0].matches.equipmentId",Long.class)).containsExactly(kit);
    }

    @Test(groups={"supplier-invoice-kits","supplier-invoice-kits-ui"}) @TestCaseId("TC-SIF-UI-008")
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
                "templateAction","KEEP","provider","VOLUNTEER","kits",List.of(kit));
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
        assertThat(dialog).isVisible();accept.click();
        receiveLatePart(ui,kitId,"TC-SIF-UI-008");
        org.assertj.core.api.Assertions.assertThat(d.get(id).jsonPath().getString("status")).isEqualTo("CLOSED");
        assertThat(dialog).isVisible();d.isolation();
    }

    @Step("Ввести серійний номер і підтвердити приймання пізньої складової")
    private void receiveLatePart(SupplierInvoiceFlowPage ui,long kitId,String testId) {
        page.getByTestId("kit-pending-part-serial").fill(d.marker()+"-LATE");
        ui.attachScreenshot(testId+" — підтвердження приймання складової");
        var response=page.waitForResponse(r->r.request().method().equals("POST")&&r.url().contains("/pending-parts/")&&r.url().endsWith("/receive"),
                ()->page.getByTestId("kit-pending-part-submit").click());
        Allure.addAttachment("UI late kit part response","application/json",response.text(),".json");
        Allure.addAttachment("UI late part HTTP",Integer.toString(response.status()));
        org.assertj.core.api.Assertions.assertThat(response.status()).as(response.text()).isBetween(200,299);
        var saved=new com.google.gson.Gson().fromJson(response.text(),Map.class);d.trackKitParts(saved);
        org.assertj.core.api.Assertions.assertThat(((Number)saved.get("id")).longValue()).isEqualTo(kitId);
    }
}
