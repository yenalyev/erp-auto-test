package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InvoiceImportFixture;
import com.erp.pages.*;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Переміщення") @Feature("Парсинг Excel накладних")
public class InvoiceImportUiTest extends BaseUITest {
    private InvoiceImportFixture data;
    @BeforeClass(alwaysRun=true) @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN),sessionCookieDomain());
    }
    private InvoiceImportPage arrange() {
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        data=new InvoiceImportFixture(testContext,apiExecutor); data.arrange();
        injectWorkspaceView(UserRole.ADMIN,data.recipient.getId());
        return new InvoiceImportPage(page).open();
    }
    @AfterMethod(alwaysRun=true) public void cleanupImport() {
        if(data!=null) { try { data.cleanup(); } finally { data=null; } }
    }

    @Test @TestCaseId("TC-REL-IP-UI-001")
    @Description("Справжнє UI завантаження, перевірка preview і cancel; до submit каталог, journal та залишки незмінні.")
    public void uploadPreviewAndCancel() {
        var ui=arrange();
        new RelocationCreateInputPage(page).fillInvoiceNumber("before-"+data.marker);
        ui.upload(data.workbook(false,false),"invoice.xlsx");
        assertThat(ui.dialog()).isVisible();
        assertThat(ui.field("number")).hasValue(data.marker);
        assertThat(ui.field("date")).hasText("05.11.2026");
        assertThat(ui.field("row-5")).containsText(data.resource.getName());
        assertThat(ui.field("row-5")).containsText("Знайдено");
        assertThat(ui.field("row-5-quantity")).hasValue("1234.5");
        assertThat(ui.field("row-5-total")).hasValue("3086.25");
        ui.attachScreenshot("TC-REL-IP-UI-001 — Excel preview");
        ui.field("cancel").click();
        assertThat(ui.dialog()).hasCount(0);
        assertThat(page.locator("input[value='before-"+data.marker+"']")).isVisible();
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-UI-002")
    @Description("Unknown блокує apply; видалення unknown і корекція quantity дозволяють перенесення до реальної форми, без remember/submit.")
    public void resolveRowsAndApplyToForm() {
        var ui=arrange(); ui.upload(data.workbook(false,true),"invoice.xlsx");
        assertThat(ui.dialog()).isVisible();
        ui.source(data.control.getName());
        assertThat(ui.field("unrecognized")).containsText("не число");
        assertThat(ui.field("row-7")).containsText("Не знайдено");
        assertThat(ui.field("apply")).isDisabled();
        ui.attachScreenshot("TC-REL-IP-UI-002 — unknown and unrecognized rows");
        ui.field("row-7-delete").click();
        ui.field("row-5-quantity").fill("0");
        assertThat(ui.field("apply")).isDisabled();
        ui.field("row-5-quantity").fill("1234.5");
        ui.field("remember").click();
        assertThat(ui.field("apply")).isEnabled();
        ui.field("apply").click();
        assertThat(ui.dialog()).hasCount(0);
        assertThat(page.getByPlaceholder("Кількість")).hasValue("1234.5");
        assertThat(page.getByTestId("relocation-item-0-paid-amount")).hasValue("3086.25");
        assertThat(page.locator("input[value='"+data.marker+"']")).isVisible();
        ui.attachScreenshot("TC-REL-IP-UI-002 — imported values in receive form");
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-UI-003")
    @Description("PDF та XLSX >25MiB через реальний file input: UI помилка, без invoice-parse запиту та змін ERP.")
    public void invalidUploadDoesNotCallParser() {
        var ui=arrange(); var calls=new AtomicInteger();
        page.onRequest(request->{ if(request.url().contains("/relocations/invoice-parse")) calls.incrementAndGet(); });
        ui.upload(new byte[]{1,2,3},"invoice.pdf");
        assertThat(page.getByText("Оберіть файл Excel (.xlsx або .xls)")).isVisible();
        ui.upload(new byte[25*1024*1024+1],"invoice.xlsx");
        assertThat(page.getByText("Файл занадто великий (макс. 25MB)")).isVisible();
        assertThat(ui.dialog()).hasCount(0);
        ui.attachScreenshot("TC-REL-IP-UI-003 — invalid file rejected locally");
        org.assertj.core.api.Assertions.assertThat(calls.get()).isZero();
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-UI-004")
    @Description("Реальний user flow: XLSX → SUGGESTED → ручний candidate → remember → apply → submit multipart з оригінальним файлом. GET journal та залишків, replay того самого файлу за збереженим alias. Cleanup видаляє отримання й власні mappings. Оригінальний XLSX завантажується зі списку документів отримання і звіряється побайтово.")
    public void rememberedMappingAndReceiptPersist() {
        var ui=arrange();
        long serviceId = data.createInvoiceService();
        String externalId = data.marker + "-A";
        String externalName = data.resource.getName() + " extra";
        byte[] bytes = data.workbook(false, false, externalName);
        ui.upload(bytes,"invoice.xlsx");
        assertThat(ui.dialog()).isVisible();
        ui.source(data.control.getName());
        assertThat(ui.field("row-5")).containsText("Є варіанти");
        ui.field("row-5-candidate-"+data.resource.getId()).click();
        assertThat(ui.field("row-5")).containsText("Зіставлено вручну");
        data.assertUnchanged();
        ui.field("remember").check();
        ui.attachScreenshot("TC-REL-IP-UI-004 — manual candidate and remember");
        ui.field("apply").click();
        assertThat(ui.dialog()).hasCount(0);
        // Remembering is observable before receipt submission and survives a new parse request.
        var mappings = data.mappings(data.resource.getId());
        org.assertj.core.api.Assertions.assertThat(mappings).singleElement().satisfies(mapping -> {
            org.assertj.core.api.Assertions.assertThat(mapping)
                    .containsEntry("source", "ACCOUNTING")
                    .containsEntry("externalId", externalId)
                    .containsEntry("externalName", externalName);
            var mappedResource = (Map<?, ?>) mapping.get("resource");
            org.assertj.core.api.Assertions.assertThat(((Number) mappedResource.get("id")).longValue())
                    .isEqualTo(data.resource.getId());
        });
        var mappedBaseline = data.snapshotWithAccountingMappings(Map.of(data.resource.getId(), mappings));
        var replay=apiExecutor.executeInvoiceParse(data.recipient.getId(),UserRole.ADMIN,bytes,"invoice.xlsx");
        org.assertj.core.api.Assertions.assertThat(replay.statusCode()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(replay.jsonPath().getString("lines[0].status")).isEqualTo("MATCHED");
        org.assertj.core.api.Assertions.assertThat(replay.jsonPath().getLong("lines[0].resourceId")).isEqualTo(data.resource.getId());
        data.assertUnchanged(mappedBaseline);
        page.getByTestId("relocation-input-invoice-service").click();
        page.getByTestId("relocation-input-invoice-service-" + serviceId).click();
        var received=page.waitForResponse(response -> response.request().method().equals("POST")
                        && response.url().contains("/relocations/receive"),
                () -> new RelocationCreateInputPage(page).submit());
        String body=received.text();
        Allure.addAttachment("UI receive response","application/json",body,".json");
        // Track every accepted result before asserting its data.
        if(received.ok()) {
            try { data.trackRelocation(new com.fasterxml.jackson.databind.ObjectMapper().readTree(body).path("id").asLong()); }
            catch(java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
        }
        org.assertj.core.api.Assertions.assertThat(received.status()).as(body).isBetween(200,299);
        long id;
        try { id=new com.fasterxml.jackson.databind.ObjectMapper().readTree(body).path("id").asLong(); }
        catch(java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
        var saved=data.savedRelocation(id);
        Allure.addAttachment("GET saved receipt","application/json",new com.google.gson.Gson().toJson(saved),".json");
        org.assertj.core.api.Assertions.assertThat(saved.get("invoiceNumber")).isEqualTo(data.marker);
        org.assertj.core.api.Assertions.assertThat(saved.get("date")).isEqualTo("2026-11-05");
        var original = downloadOriginal(saved, id, UserRole.ADMIN);
        org.assertj.core.api.Assertions.assertThat(original.statusCode()).isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(original.asByteArray()).containsExactly(bytes);
        List<Map<String,Object>> items=(List<Map<String,Object>>)saved.get("items");
        org.assertj.core.api.Assertions.assertThat(items).hasSize(1);
        org.assertj.core.api.Assertions.assertThat(new BigDecimal(items.getFirst().get("amount").toString())).isEqualByComparingTo("1234.5");
        List<Map<String,Object>> batches=(List<Map<String,Object>>)items.getFirst().get("batches");
        org.assertj.core.api.Assertions.assertThat(batches).hasSize(1);
        org.assertj.core.api.Assertions.assertThat(batches.getFirst().get("accResourceId")).isEqualTo(externalId);
        org.assertj.core.api.Assertions.assertThat(new BigDecimal(batches.getFirst().get("paidAmount").toString())).isEqualByComparingTo("3086.25");
        org.assertj.core.api.Assertions.assertThat(data.stock(data.recipient.getId(),data.resource.getId())).isEqualTo(1234.5);
        org.assertj.core.api.Assertions.assertThat(data.stock(data.recipient.getId(),data.sibling.getId())).isZero();
        org.assertj.core.api.Assertions.assertThat(data.stock(data.control.getId(),data.resource.getId())).isZero();
        ui.attachScreenshot("TC-REL-IP-UI-004 — receipt saved in journal");
    }

    private io.restassured.response.Response downloadOriginal(Map<String, Object> saved, long id, UserRole role) {
        var files = (List<?>) saved.get("files");
        org.assertj.core.api.Assertions.assertThat(files).hasSize(1);
        var file = (Map<?, ?>) files.getFirst();
        org.assertj.core.api.Assertions.assertThat(file.get("name").toString()).endsWith(".xlsx");
        return apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.RELOCATION_FILE_GET,
                role, null, id, ((Number) file.get("id")).longValue(), data.recipient.getId());
    }

    @Test @TestCaseId("TC-REL-IP-UI-005")
    public void unknownTemplateHasNoApplicableRows() {
        var ui=arrange(); ui.upload(data.unknownTemplate(),"unknown.xlsx");
        assertThat(ui.dialog()).isVisible();
        assertThat(ui.dialog()).containsText("Рядків для імпорту немає");
        assertThat(ui.field("unrecognized")).containsText(data.marker);
        assertThat(ui.field("apply")).isDisabled();
        ui.attachScreenshot("TC-REL-IP-UI-005 — unknown template preview");
        ui.field("cancel").click(); data.assertUnchanged();
    }

    @Test @TestCaseId("TC-REL-IP-UI-006")
    @Description("Керівник служби (штатний Керівник локації на динамічній SERVICE): XLSX import → apply → save без PDF/фото. Повторний GET і download мають зберегти оригінальні байти; контрольна локація й сусідній ресурс незмінні.")
    public void serviceHeadSavesReceiptWithOnlyImportedXlsx() {
        data = new InvoiceImportFixture(testContext, apiExecutor);
        data.arrangeService();
        data.bindOwner(getPlaywrightSessionProvider());
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(UserRole.DYNAMIC_LOCATION_OWNER), sessionCookieDomain());
        injectWorkspaceView(UserRole.DYNAMIC_LOCATION_OWNER, data.recipient.getId());
        var ui = new InvoiceImportPage(page).open();
        byte[] bytes = data.workbook(false, false);
        ui.upload(bytes, "original-invoice.xlsx");
        assertThat(ui.dialog()).isVisible();
        ui.source(data.control.getName());
        ui.field("remember").uncheck();
        ui.attachScreenshot("TC-REL-IP-UI-006 — service head XLSX preview");
        ui.field("apply").click();
        assertThat(ui.dialog()).hasCount(0);
        ui.attachScreenshot("TC-REL-IP-UI-006 — only imported XLSX before save");
        var received = page.waitForResponse(r -> r.request().method().equals("POST")
                && r.url().contains("/relocations/receive"), () -> new RelocationCreateInputPage(page).submit());
        String body = received.text();
        Allure.addAttachment("TC-REL-IP-UI-006 receive", "application/json", body, ".json");
        long id = 0;
        if (received.ok()) {
            try { id = new com.fasterxml.jackson.databind.ObjectMapper().readTree(body).path("id").asLong(); }
            catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); }
            data.trackRelocation(id);
        }
        org.assertj.core.api.Assertions.assertThat(received.status()).as(body).isBetween(200, 299);
        var saved = data.savedRelocation(id);
        Allure.addAttachment("TC-REL-IP-UI-006 persisted receipt", "application/json", new com.google.gson.Gson().toJson(saved), ".json");
        org.assertj.core.api.Assertions.assertThat(saved.get("invoiceNumber")).isEqualTo(data.marker);
        org.assertj.core.api.Assertions.assertThat(data.stock(data.recipient.getId(), data.resource.getId())).isEqualTo(1234.5);
        org.assertj.core.api.Assertions.assertThat(data.stock(data.recipient.getId(), data.sibling.getId())).isZero();
        org.assertj.core.api.Assertions.assertThat(data.stock(data.control.getId(), data.resource.getId())).isZero();
        var original = downloadOriginal(saved, id, UserRole.DYNAMIC_LOCATION_OWNER);
        ui.attachScreenshot("TC-REL-IP-UI-006 — service head saved receipt");
        org.assertj.core.api.Assertions.assertThat(original.statusCode()).as("Original XLSX download by service head").isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(original.asByteArray()).containsExactly(bytes);
    }
}
