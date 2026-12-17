package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.InvoiceNameExportFixture;
import com.erp.tests.BaseTest;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Експорт даних") @Feature("Назва в накладній у XLSX")
public class InvoiceNameExportApiTest extends BaseTest {
    private InvoiceNameExportFixture data;
    @BeforeClass(alwaysRun = true) public void arrangeInvoiceExport() {
        data = new InvoiceNameExportFixture(testContext, apiExecutor); data.prepare();
    }
    @AfterClass(alwaysRun = true) public void cleanupInvoiceExport() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-INVNAME-EXP-API-001")
    @Description("Реальний receive payload: items[].batches[].accResourceId; три отримання того самого ресурсу. Обидва export endpoints з include_batches=false/true. Регресія історичного HTTP 500 при відсутності назви рядка і партії: очікується HTTP 200 та XLSX з порожньою клітинкою.")
    public void resourceExportsKeepReceiptNamesAndBlankValues() {
        var softly = new org.assertj.core.api.SoftAssertions();
        for (boolean batches : List.of(false, true)) {
            var query = new LinkedHashMap<String,Object>();
            query.put("receiverIds", data.equipment.source); query.put("type", "RESOURCE");
            query.put("startDate", data.today.toString()); query.put("endDate", data.today.toString());
            query.put("include_batches", batches);
            softly.check(() -> checkResource(ApiEndpointDefinition.RELOCATION_GET_EXPORT, query));
            softly.check(() -> checkResource(ApiEndpointDefinition.EXPORT_RELOCATIONS_GET,
                    Map.of("start", data.today.toString(), "end", data.today.toString(), "include_batches", batches)));
        }
        data.verifyPersisted();
        softly.assertAll();
    }
    private void checkResource(ApiEndpointDefinition endpoint, Map<String,Object> query) {
        Allure.step("GET " + endpoint + " " + query, () -> {
            var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, query);
            Allure.addAttachment("Invoice export HTTP " + endpoint,
                    "GET " + endpoint.getPath() + " " + query + " → " + response.statusCode()
                            + "\nContent-Type: " + response.contentType()
                            + (response.statusCode() >= 400 ? "\n" + response.asString() : ""));
            assertThat(response.statusCode()).as("%s %s", endpoint, query).isEqualTo(200);
            data.assertResourceWorkbook(response.asByteArray());
        });
    }

    @Test @TestCaseId("TC-INVNAME-EXP-API-002")
    public void equipmentExportKeepsNamesPerInventoryNumber() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EXPORT_EQUIPMENT_GET, UserRole.ADMIN,
                Map.of("storageIds", data.equipment.source));
        assertThat(response.statusCode()).isEqualTo(200); data.assertEquipmentWorkbook(response.asByteArray());
        data.verifyPersisted();
    }

    @Test @TestCaseId("TC-INVNAME-EXP-API-003")
    public void scopedAndAnonymousExportsDoNotLeakInvoiceNames() {
        for (var endpoint : List.of(ApiEndpointDefinition.RELOCATION_GET_EXPORT, ApiEndpointDefinition.EXPORT_EQUIPMENT_GET)) {
            var query = endpoint == ApiEndpointDefinition.RELOCATION_GET_EXPORT
                    ? Map.<String,Object>of("receiverIds", data.equipment.target, "type", "RESOURCE")
                    : Map.<String,Object>of("storageIds", data.equipment.target);
            var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, query);
            assertThat(response.statusCode()).isEqualTo(200);
            var rows = XlsxWorkbookReader.firstSheet(response.asByteArray());
            assertThat(rows.stream().skip(1).filter(r -> r.stream().anyMatch(s -> !s.isBlank())).toList()).isEmpty();
            var anonymous = apiExecutor.executeWithQueryParams(endpoint, UserRole.ANONYMOUS, query);
            assertThat(anonymous.statusCode()).isIn(401, 403);
            assertThat(anonymous.asString()).doesNotContain(data.marker);
        }
        Allure.step("Anonymous не отримує глобальний експорт переміщень", () -> {
            var anonymous = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EXPORT_RELOCATIONS_GET,
                    UserRole.ANONYMOUS, Map.of("start", data.today.toString(), "end", data.today.toString()));
            assertThat(anonymous.statusCode()).isIn(401, 403);
            assertThat(anonymous.asString()).doesNotContain(data.marker);
        });
        data.verifyPersisted();
    }
}
