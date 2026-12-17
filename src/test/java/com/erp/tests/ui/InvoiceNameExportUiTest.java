package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.InvoiceNameExportFixture;
import com.erp.models.response.EquipmentResponse;
import com.erp.pages.*;
import com.erp.pages.components.DateRangePickerComponent;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Експорт даних") @Feature("Назва в накладній у XLSX")
@BrowserTimezone(BrowserTimezone.KYIV)
public class InvoiceNameExportUiTest extends BaseUITest {
    private InvoiceNameExportFixture data;
    @BeforeClass(alwaysRun = true) public void arrangeInvoiceExport() {
        data = new InvoiceNameExportFixture(testContext, apiExecutor); data.prepare();
    }
    @BeforeMethod(alwaysRun = true) public void useOwnedWorkspace() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.equipment.source);
    }
    @AfterClass(alwaysRun = true) public void cleanupInvoiceExport() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-INVNAME-EXP-UI-001")
    @Description("Отримано: власна локація і сьогодні; звичайний XLSX та меню По партійно. Без назви клітинка порожня. Регресія історичного HTTP 500 у попартійному режимі: обидві дії мають завантажувати коректний XLSX.")
    public void receivedJournalDownloadsInvoiceNames() throws Exception {
        new RelocationFiltersPage(page).open("received");
        dates();
        attachScreenshot("TC-INVNAME-EXP-UI-001 — експорт отримань");
        data.assertResourceWorkbook(UiDownloadAssertions.downloadXlsx(page,
                page.getByTestId("relocation-export"), ApiEndpointDefinition.RELOCATION_GET_EXPORT));
        page.getByTestId("relocation-export-menu").click();
        attachScreenshot("TC-INVNAME-EXP-UI-001 — меню По партійно");
        try {
            data.assertResourceWorkbook(UiDownloadAssertions.downloadXlsx(page,
                    page.getByTestId("relocation-export-batches"), ApiEndpointDefinition.RELOCATION_GET_EXPORT));
        } finally { data.verifyPersisted(); }
    }

    @Test @TestCaseId("TC-INVNAME-EXP-UI-002")
    public void globalExportDownloadsInvoiceNames() throws Exception {
        var export = new ExportAnalyticsPage(page).open().selectRelocationsExport(); dates();
        attachScreenshot("TC-INVNAME-EXP-UI-002 — Експорт даних");
        data.assertResourceWorkbook(export.downloadRelocationsWorkbook(data.today, data.today));
        export.relocationBatchesCheckbox().check();
        attachScreenshot("TC-INVNAME-EXP-UI-002 — включити партії та техкарти");
        try {
            data.assertResourceWorkbook(export.downloadRelocationsWorkbook(data.today, data.today, true));
        } finally { data.verifyPersisted(); }
    }

    @Test @TestCaseId("TC-INVNAME-EXP-UI-003")
    public void equipmentListDownloadsInvoiceNames() throws Exception {
        new EquipmentListPage(page).open();
        attachScreenshot("TC-INVNAME-EXP-UI-003 — експорт майна");
        data.assertEquipmentWorkbook(UiDownloadAssertions.downloadXlsx(page,
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Експорт в Excel").setExact(true)),
                ApiEndpointDefinition.EXPORT_EQUIPMENT_GET));
        data.verifyPersisted();
    }

    @Test @TestCaseId("TC-INVNAME-EXP-UI-004")
    @Description("Реальна форма отримання: label Назва в накладній; ручне введення Unicode; submit через UI, GET отримання та експорт після reload. Контрольні одиниці незмінні.")
    public void renamedReceiptFieldSavesEnteredInvoiceName() throws Exception {
        var form = new EquipmentCreatePage(page).openForStorage(data.equipment.source);
        form.ensureSupplier(data.equipment.supplierName);
        form.fillItem(0, data.equipment.marker + " UI " + data.marker, data.equipment.marker);
        page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Інше (волонтери, тощо)").setExact(true)).click();
        var field = page.getByLabel("Назва в накладній", new Page.GetByLabelOptions().setExact(true));
        attachScreenshot("TC-INVNAME-EXP-UI-004 — підпис поля отримання");
        assertThat(field).isVisible();
        assertThat(page.getByText("Бухгалтерська назва", new Page.GetByTextOptions().setExact(true))).hasCount(0);
        String name = "UI назва «накладна» №7 ✓ " + data.marker;
        field.fill(name); form.inventoryNumber(0).fill("UI-" + data.marker);
        var response = page.waitForResponse(r -> r.request().method().equals("POST")
                        && r.url().matches(".*/api/v1/equipment(?:/receipts)?(?:\\?.*)?$"),
                () -> form.saveButton(1).click());
        assertThat(response.status()).as(response.text()).isBetween(200, 299);
        var json = new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.body());
        var units = json.has("equipments") ? json.get("equipments") : json.get("equipment");
        assertThat(units).as("Created units response: %s", json).isNotNull();
        for (var unit : units) data.equipment.trackItem(unit.get("id").asLong());
        page.waitForURL(url -> url.endsWith("/equipment")); page.reload();
        new EquipmentListPage(page).waitForLoaded();
        var created = data.equipment.item(units.get(0).get("id").asLong());
        var receipt = data.equipment.receiptForItem(created.getId());
        assertThat(receipt.getId()).isNotNull();
        var bytes = UiDownloadAssertions.downloadXlsx(page,
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Експорт в Excel").setExact(true)),
                ApiEndpointDefinition.EXPORT_EQUIPMENT_GET);
        var rows = com.erp.utils.helpers.XlsxWorkbookReader.firstSheet(bytes);
        Allure.addAttachment("UI receipt export", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", new java.io.ByteArrayInputStream(bytes), ".xlsx");
        int number = rows.getFirst().indexOf("Інв. №"), title = rows.getFirst().indexOf("Назва в накладній");
        assertThat(title).isNotNegative();
        var row = rows.stream().skip(1).filter(r -> r.size() > number && r.get(number).equals(created.getInventoryNumber())).toList();
        assertThat(row).hasSize(1); assertThat(row.getFirst().get(title)).isEqualTo(name);
        data.assertEquipmentWorkbook(bytes); data.verifyPersisted();
        attachScreenshot("TC-INVNAME-EXP-UI-004 — збережене майно після reload");
    }
    private void dates() {
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .selectPreset(DateRangePickerComponent.PRESET_1_DAY);
    }
}
