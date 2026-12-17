package com.erp.tests.functional.production;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.fixtures.ProductionShiftExportFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.ProductionShiftExportAssertions;
import com.erp.utils.assertions.ProductionShiftExportAssertions.SheetKind;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.enums.UserRole.ADMIN;
import static com.erp.utils.assertions.ProductionShiftExportAssertions.SheetKind.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("Зміна та працівники в Excel виробництва й розбирання")
public class ProductionShiftExportApiTest extends BaseFunctionalTest {
    private static final String SNAPSHOT_FLOW = "POST приймає shift та items із двома виходами. "
            + "Після зміни довідника експорт відтворює фільтри клієнта. "
            + "Аркуш звіряється зі збереженими записами. Записи й залишки перевіряються після експорту. ";
    private ProductionShiftExportFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepare() {
        data = new ProductionShiftExportFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        if (data != null) data.cleanup();
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-API-001")
    @Description(SNAPSHOT_FLOW + "GET production зі storageIds, product, startDate та endDate.")
    public void productionJournalExportsHistoricalShift() throws Exception {
        export(EXPORT_PRODUCTION_GET, journalQuery(data.productionSearch()), PRODUCTION);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-API-002")
    @Description(SNAPSHOT_FLOW + "GET disassemble зі storageIds, product, startDate та endDate.")
    public void disassemblyJournalExportsHistoricalShift() throws Exception {
        export(EXPORT_DISASSEMBLE_GET, journalQuery(data.disassemblySearch()), DISASSEMBLY);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-API-003")
    @Description(SNAPSHOT_FLOW + "GET export-production зі start та end. Один рядок для кожного виходу.")
    public void producedAnalyticsRepeatsShiftForEveryOutput() throws Exception {
        export(EXPORT_ANALYTICS_PRODUCTION_GET, analyticsQuery(), PRODUCED);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-API-004")
    @Description(SNAPSHOT_FLOW + "GET export-disassemble зі start та end. Один рядок для кожного компонента.")
    public void disassembledAnalyticsRepeatsShiftForEveryOutput() throws Exception {
        export(EXPORT_ANALYTICS_DISASSEMBLE_GET, analyticsQuery(), DISASSEMBLED);
    }

    @Test @TestCaseId("TC-MFG-XLSX-SHIFT-API-005")
    @Description(SNAPSHOT_FLOW + "GET export-all зі start та end. Перевірка обох аркушів.")
    public void fullAnalyticsExportHasBothShiftAwareSheets() throws Exception {
        export(EXPORT_ANALYTICS_ALL_GET, analyticsQuery(), PRODUCED, DISASSEMBLED);
    }

    private Map<String, ?> journalQuery(String product) {
        return Map.of("storageIds", List.of(data.location().getId()), "product", product,
                "startDate", data.date.toString(), "endDate", data.date.toString());
    }

    private Map<String, ?> analyticsQuery() {
        return Map.of("start", data.date.toString(), "end", data.date.toString());
    }

    private void export(ApiEndpointDefinition endpoint, Map<String, ?> query, SheetKind... sheets) throws Exception {
        var before = data.snapshot();
        byte[] bytes = Allure.step("Виконати GET " + endpoint.name() + " з фільтрами клієнта", () -> {
            var response = apiExecutor.executeWithQueryParams(endpoint, ADMIN, query);
            assertThat(response.statusCode()).as(endpoint.name()).isEqualTo(200);
            assertThat(response.header("Content-Disposition")).contains("attachment", ".xlsx");
            return response.asByteArray();
        });
        Allure.addAttachment(endpoint.name(), "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), ".xlsx");
        try {
            ProductionShiftExportAssertions.verify(bytes, data, sheets);
        } finally {
            assertThat(data.snapshot()).as("Export preserves records and stock").isEqualTo(before);
        }
    }
}
