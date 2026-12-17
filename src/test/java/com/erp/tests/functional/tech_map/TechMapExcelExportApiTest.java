package com.erp.tests.functional.tech_map;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapExcelFixture;
import com.erp.models.query.TechnologicalMapListQuery;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.TechMapExcelAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static com.erp.api.endpoints.ApiEndpointDefinition.EXPORT_FILTERED_TECH_MAPS_GET;
import static com.erp.api.endpoints.ApiEndpointDefinition.EXPORT_TECH_MAPS_GET;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("REQ-MFG-XLSX-TECH-MAPS")
public class TechMapExcelExportApiTest extends BaseFunctionalTest {
    private TechMapExcelFixture data;

    @BeforeClass(alwaysRun = true)
    public void arrangeExportData() {
        data = new TechMapExcelFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExportData() {
        if (data != null) data.cleanup();
    }

    @Test @TestCaseId("TC-TM-XLSX-API-001")
    public void exportsExactRowsForFiltersAndEmptyResult() {
        var filter = data.productionFilter();
        TechMapExcelAssertions.assertRows(export(filter), data.productionRows());
        var byIngredientAndTag = filter.toBuilder().productTerm(null).ingredientTerm(data.raw.getName())
                .tags(List.of(data.tag())).categoryIds(List.of(data.product.getCategory().getId())).build();
        TechMapExcelAssertions.assertRows(export(byIngredientAndTag), data.productionRows());
        TechMapExcelAssertions.assertRows(export(byIngredientAndTag.toBuilder()
                .ingredientTerm(data.marker + "-missing-ingredient").build()), List.of());
        Allure.step("Кожен додатковий фільтр окремо виключає карту без збігу", () -> {
            TechMapExcelAssertions.assertRows(export(filter.toBuilder()
                    .productTerm(data.marker + "-missing-product").build()), List.of());
            TechMapExcelAssertions.assertRows(export(filter.toBuilder()
                    .categoryIds(List.of(data.raw.getCategory().getId())).build()), List.of());
            TechMapExcelAssertions.assertRows(export(filter.toBuilder()
                    .tags(List.of("#" + data.marker + "-missing-tag")).build()), List.of());
        });
        TechMapExcelAssertions.assertRows(export(filter.toBuilder().name(data.archived.getName())
                .type("DISASSEMBLE").isActive(false).build()), data.archivedRows());
        TechMapExcelAssertions.assertRows(export(filter.toBuilder().type("CUTTING").build()), data.cuttingRows());
        TechMapExcelAssertions.assertRows(export(filter.toBuilder().name(data.marker + "-no-match").build()), List.of());
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-XLSX-API-002")
    public void parentLocationExportsSameMatchesAsList() {
        var filter = TechnologicalMapListQuery.builder().storageId(data.parent.getId())
                .isActive(true).type("PRODUCTION").build();
        var visibleIds = data.maps.listByQuery(UserRole.ADMIN, filter).stream()
                .map(TechnologicalMapResponse::getId).toList();
        Allure.addAttachment("GET списку для батьківської локації", "storageId=" + data.parent.getId()
                + ", child=" + data.work.getId() + ", visibleIds=" + visibleIds);
        assertThat(visibleIds).containsExactlyInAnyOrder(data.production.getId(), data.otherProduct.getId());
        TechMapExcelAssertions.assertRows(export(filter), data.activeProductionRows());
        TechMapExcelAssertions.assertRows(export(data.productionFilter().toBuilder()
                .storageId(data.parent.getId()).build()), data.productionRows());
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-XLSX-API-003")
    public void scopedReaderCanExportOwnLocationOnly() {
        data.bindReader(getPlaywrightSessionProvider());
        var reader = UserRole.DYNAMIC_LOCATION_OWNER;
        var filter = data.productionFilter();
        TechMapExcelAssertions.assertRows(workbook(request(reader, filter)), data.productionRows());

        var foreign = request(reader, filter.toBuilder().storageId(data.outside.getId()).build());
        assertThat(foreign.statusCode()).as("Чужа локація %s", data.outside.getId()).isEqualTo(403);
        assertThat(foreign.getHeader("Content-Disposition")).isNull();

        var global = apiExecutor.execute(EXPORT_TECH_MAPS_GET, reader);
        assertThat(global.statusCode()).as("Глобальний експорт без export-analytics.read").isEqualTo(403);
        assertThat(global.getHeader("Content-Disposition")).isNull();
    }

    @Test(priority = 1) @TestCaseId("TC-TM-XLSX-API-004")
    @io.qameta.allure.Description("Створити рецепт input=1.5/output=2; PUT зі збереженими storageIds/input/groups та output=4 створює нову версію. "
            + "Активний список/Excel містять тільки новий ID, архів порожній. Після DELETE актуальної версії архівний список має один рядок групи, "
            + "Excel — складові лише актуального ID, Архівна, output=4. Старий рецепт output=2 доступний через історію, без окремого рядка списку.")
    public void exportsOnlyLatestVersionOfArchivedGroup() {
        var original = data.createPreviousVersion();
        var latest = data.latestVersionOf(original);
        var active = data.productionFilter().toBuilder().name(original.getName()).build();
        var archived = active.toBuilder().isActive(false).build();
        Allure.step("Актуальна версія активна: один активний рядок, архів порожній", () -> {
            assertThat(data.maps.listByQuery(UserRole.ADMIN, active)).extracting(TechnologicalMapResponse::getId)
                    .containsExactly(latest.getId());
            TechMapExcelAssertions.assertRows(export(active), data.latestVersionRows(latest, "Активна"));
            assertThat(data.maps.listByQuery(UserRole.ADMIN, archived)).isEmpty();
            TechMapExcelAssertions.assertRows(export(archived), List.of());
        });
        data.archiveVersion(latest);
        Allure.step("Архівована група: один рядок актуальної версії та її склад у Excel", () -> {
            var listed = data.maps.listByQuery(UserRole.ADMIN, archived);
            Allure.addAttachment("GET архівних карт", "groupId=" + original.getGroupId() + ", oldId=" + original.getId()
                    + ", latestId=" + latest.getId() + ", visibleIds=" + listed.stream().map(TechnologicalMapResponse::getId).toList());
            assertThat(listed).extracting(TechnologicalMapResponse::getId).containsExactly(latest.getId());
            TechMapExcelAssertions.assertRows(export(archived), data.latestVersionRows(latest, "Архівна"));
            assertThat(data.maps.listByQuery(UserRole.ADMIN, active)).isEmpty();
            TechMapExcelAssertions.assertRows(export(active), List.of());
            assertThat(data.maps.getVersionsByGroupId(UserRole.ADMIN, original.getGroupId(), data.work.getId()))
                    .extracting(TechnologicalMapResponse::getId).containsExactly(latest.getId(), original.getId());
        });
        data.assertUnchanged();
    }

    private List<List<String>> export(TechnologicalMapListQuery filter) {
        return workbook(request(UserRole.ADMIN, filter));
    }

    @Step("GET фільтрованого експорту з локацією, типом і статусом")
    private Response request(UserRole role, TechnologicalMapListQuery filter) {
        var params = filter.toQueryParams();
        params.remove("page");
        params.remove("size");
        return apiExecutor.executeWithQueryParams(EXPORT_FILTERED_TECH_MAPS_GET, role, params);
    }

    private static List<List<String>> workbook(Response response) {
        assertThat(response.statusCode()).as("Статус Excel-експорту").isEqualTo(200);
        assertThat(response.getHeader("Content-Disposition")).contains("attachment", ".xlsx");
        return TechMapExcelAssertions.rows(response.asByteArray());
    }
}
