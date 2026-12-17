package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.InventoryNameFilterFixture;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.InventoryProcessExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.io.*;
import java.time.*;
import java.util.*;
import static com.erp.models.response.InventoryEventResponse.Type.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-INV-EXPORT")
@Story("Інвентаризація — експорт в Excel")
public class InventoryProcessExportApiTest extends BaseFunctionalTest {
    private InventoryNameFilterFixture data;
    private List<InventoryProcessResponse> snapshot;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        assertThat(InventoryProcessExportAssertions.COMMENT).hasSize(1000);
        data = new InventoryNameFilterFixture(testContext, apiExecutor, InventoryProcessExportAssertions.COMMENT);
        data.arrange();
        snapshot = data.processes(Map.of());
        assertThat(snapshot.stream().filter(p -> p.getId().equals(data.mixed.getId())).findFirst().orElseThrow()
                .lastEvent(COMPLETED).comment()).isEqualTo(InventoryProcessExportAssertions.COMMENT);
    }
    @AfterMethod(alwaysRun = true)
    public void unchanged() { if (data != null) data.assertUnchanged(); }
    @AfterClass(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-INV-EXPORT-API-001")
    @Description("16 колонок, історія подій, автори, коментарі й дати за часом Києва, числові залишки та дельти; 1000 символів і формулоподібний текст збережені буквально.")
    public void completeWorkbookPreservesMetadataAndMergedDifferences() throws IOException {
        excel(Map.of(), snapshot);
    }

    @Test @TestCaseId("TC-INV-EXPORT-API-002")
    @Description("Окремі CLOSED та REJECTED: ручне закриття й відхилення без даних проведення, без diff — один рядок із порожніми ресурсом і різницею.")
    public void closedAndRejectedSelectionsPreserveEmptyCompletionFields() throws IOException {
        for (String state : List.of("CLOSED", "REJECTED")) {
            excel(Map.of("states", List.of(state)), snapshot.stream().filter(p -> state.equals(p.getState())).toList());
        }
    }

    @Test @TestCaseId("TC-INV-EXPORT-API-003")
    @Description("Включні межі дати запиту Kyiv, автор запиту та AND; сусідні дати й невідомий автор дають книгу тільки із заголовками.")
    public void dateBoundsAndRequesterIntersectWithoutStaleResults() throws IOException {
        var day = snapshot.getFirst().getRequestedAt().atZone(ZoneId.of("Europe/Kyiv")).toLocalDate();
        var selected = snapshot.stream().filter(p -> p.getRequestedAt().atZone(ZoneId.of("Europe/Kyiv"))
                .toLocalDate().equals(day)).toList();
        excel(Map.of("fromDate", day.toString(), "toDate", day.toString(), "requestedBy", snapshot.getFirst().getRequestedBy()), selected);
        excel(Map.of("fromDate", day.plusDays(1).toString()), List.of());
        excel(Map.of("toDate", day.minusDays(1).toString()), List.of());
        excel(Map.of("fromDate", day.toString(), "toDate", day.toString(), "requestedBy", "missing-" + data.marker), List.of());
    }

    @Test @TestCaseId("TC-INV-EXPORT-API-004")
    @Description("Поточна сторінка таблиці не обмежує Excel: size=1/page=1 не гублять інвентаризації; стабільний порядок requestedAt DESC, id DESC та повторний експорт.")
    public void tablePaginationDoesNotTruncateExportAndOrderIsStable() throws IOException {
        assertThat(data.list(Map.of("size", 1, "page", 1)).jsonPath().getList("content")).hasSize(1);
        excel(Map.of("size", 1, "page", 1, "sort", "id,asc"), snapshot);
        excel(Map.of(), snapshot);
    }

    @Test @TestCaseId("TC-INV-EXPORT-API-005")
    @Description("Назва AND категорія: лише відповідний diff; книга без збігів; очищення відновлює повну книгу й merged regions.")
    public void resourceCategoryEmptyAndResetRebuildRowsAndMerges() throws IOException {
        var filters = Map.<String, Object>of("resourceName", data.alpha.getName(), "categoryIds", List.of(data.alpha.getCategory().getId()));
        var filtered = snapshot.stream().filter(p -> p.getId().equals(data.mixed.getId())).map(p -> p.toBuilder()
                .diff(p.getDiff().deepCopy()).build()).toList();
        var diff = com.fasterxml.jackson.databind.node.JsonNodeFactory.instance.arrayNode();
        for (var item : filtered.getFirst().getDiff()) if (item.path("resourceId").asLong() == data.alpha.getId()) diff.add(item);
        filtered.getFirst().setDiff(diff);
        excel(filters, filtered);
        excel(Map.of("resourceName", "missing-" + data.marker), List.of());
        excel(Map.of(), snapshot);
    }

    private void excel(Map<String, ?> filters, List<InventoryProcessResponse> expected) throws IOException {
        var bytes = data.export(filters).asByteArray();
        Allure.addAttachment("Inventory history Excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), ".xlsx");
        InventoryProcessExportAssertions.assertWorkbook(bytes, expected);
    }
}
