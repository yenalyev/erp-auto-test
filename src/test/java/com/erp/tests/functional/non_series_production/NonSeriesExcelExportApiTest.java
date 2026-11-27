package com.erp.tests.functional.non_series_production;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.NonSeriesProductionStatus;
import com.erp.enums.UserRole;
import com.erp.fixtures.NonSeriesResourceFilterFixture;
import com.erp.models.query.NonSeriesProductionQuery;
import com.erp.models.response.NonSeriesProductionResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.NonSeriesExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Non-Series Production")
@Feature("Несерійне виробництво — експорт в Excel")
@Severity(SeverityLevel.CRITICAL)
public class NonSeriesExcelExportApiTest extends BaseFunctionalTest {
    private NonSeriesResourceFilterFixture fixture;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareExportData() {
        fixture = new NonSeriesResourceFilterFixture(testContext, apiExecutor);
        fixture.prepareExport();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExportData() { if (fixture != null) fixture.cleanup(); }

    @Test @TestCaseId("TC-NSP-XLSX-API-001")
    @Description("AC-01,06. GET export як UI: storageIds без бізнес-фільтрів. Усі п'ять виробів, "
            + "включно з виробом без сировини; точні поля, числові комірки та всі матеріали.")
    public void exportsUnfilteredSelectionAndWorkbookFields() throws Exception {
        verify(fixture.query(null), fixture.alpha, fixture.both, fixture.decoy, fixture.noResources, fixture.older);
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-002")
    @Description("AC-01. productSearch у export/list: точна назва, підрядок, інший регістр і кирилиця; "
            + "явний очікуваний виріб, контроль виключення інших записів.")
    public void filtersByProduct() throws Exception {
        for (String term : List.of(fixture.alpha.getProduct(), "альфа", "АЛЬФА")) {
            verify(fixture.query(null).toBuilder().productSearch(term).build(), fixture.alpha);
        }
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-003")
    @Description("AC-06. Погоджено 29.10.2026: статус більше не потрібен. Без statuses експортуються всі записи, десять актуальних колонок без Статус.")
    public void exportsRecordsWithoutLegacyStatus() throws Exception {
        verify(fixture.query(null), fixture.alpha, fixture.both, fixture.decoy, fixture.noResources, fixture.older);
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-004")
    @Description("AC-01. Період за датою початку: включні межі, лише startDate або endDate, "
            + "одноденний історичний період. Поза періодом записи відсутні в list і Excel.")
    public void filtersByInclusiveDateRange() throws Exception {
        var query = fixture.query(null);
        verify(query.toBuilder().startDate(fixture.today).endDate(fixture.today).build(),
                fixture.alpha, fixture.both, fixture.decoy, fixture.noResources);
        verify(query.toBuilder().startDate(fixture.today).build(),
                fixture.alpha, fixture.both, fixture.decoy, fixture.noResources);
        verify(query.toBuilder().endDate(fixture.today.minusDays(1)).build(), fixture.older);
        verify(query.toBuilder().startDate(fixture.today.minusDays(10)).endDate(fixture.today.minusDays(10)).build(), fixture.older);
        verify(query.toBuilder().startDate(fixture.today.minusDays(10)).endDate(fixture.today).build(),
                fixture.alpha, fixture.both, fixture.decoy, fixture.noResources, fixture.older);
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-005")
    @Description("AC-01,02,06. resourceSearch знаходить лише фактично використаний матеріал; виріб зі збігом тільки в назві виключено. AND назви, матеріалу й дат; усі матеріали виробу збережено.")
    public void intersectsAllFiltersAndKeepsAllMaterials() throws Exception {
        verify(fixture.query(fixture.materialTerm), fixture.alpha, fixture.both, fixture.older);
        verify(fixture.query(fixture.materialTerm.toUpperCase(Locale.ROOT)), fixture.alpha, fixture.both, fixture.older);
        verify(fixture.query(fixture.materialTerm).toBuilder().productSearch(fixture.both.getProduct())
                .startDate(fixture.today).endDate(fixture.today).build(), fixture.both);
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-006")
    @Description("AC-03,04. Порожня вибірка має тільки заголовки. Після вилучення або заміни "
            + "productSearch export відразу відповідає новим умовам; без старих фільтрів.")
    public void handlesNoMatchesAndChangedFilters() throws Exception {
        verify(fixture.query(null).toBuilder().productSearch(fixture.marker + "-missing").build());
        verify(fixture.query(fixture.materialTerm).toBuilder().productSearch(fixture.decoy.getProduct()).build());
        verify(fixture.query(null).toBuilder().productSearch(fixture.alpha.getProduct()).build(), fixture.alpha);
        verify(fixture.query(null).toBuilder().productSearch(fixture.both.getProduct()).build(), fixture.both);
        verify(fixture.query(null), fixture.alpha, fixture.both, fixture.decoy, fixture.noResources, fixture.older);
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-007")
    @Description("AC-05,07. list size=1 містить одну з п'яти операцій, export навіть з page=1&size=1 "
            + "містить усі. Дві локації перевіряються окремо й разом; записи й залишки обох локацій незмінні.")
    public void exportsAllPagesAndScopesLocationsWithoutMutations() throws Exception {
        var before = fixture.inventorySnapshot(fixture.storageId);
        var otherBefore = fixture.inventorySnapshot(fixture.otherStorageId);
        var recordsBefore = fixture.list(fixture.query(null));
        var otherQuery = fixture.query(null).toBuilder().storageId(fixture.otherStorageId).build();
        var otherRecordsBefore = fixture.list(otherQuery);
        var query = fixture.query(null).toBuilder().pageSize(1).page(1).build();
        assertThat(fixture.list(query)).hasSize(1);
        var params = new LinkedHashMap<>(query.toListQueryParams());
        var all = List.of(fixture.alpha, fixture.both, fixture.decoy, fixture.noResources, fixture.older);
        NonSeriesExportAssertions.assertMatches(export(params), all);
        verify(fixture.query(null).toBuilder().storageId(fixture.otherStorageId).build(), fixture.elsewhere);
        params = new LinkedHashMap<>(fixture.query(null).toTotalQueryParams());
        params.put("storageIds", List.of(fixture.storageId, fixture.otherStorageId));
        var bothLocations = new ArrayList<>(all);
        bothLocations.add(fixture.elsewhere);
        NonSeriesExportAssertions.assertMatches(export(params), bothLocations);
        fixture.expect(fixture.query(null), 28, all.toArray(NonSeriesProductionResponse[]::new));
        fixture.expect(fixture.query(null).toBuilder().storageId(fixture.otherStorageId).build(), 13, fixture.elsewhere);
        assertThat(fixture.inventorySnapshot(fixture.storageId)).isEqualTo(before);
        assertThat(fixture.inventorySnapshot(fixture.otherStorageId)).isEqualTo(otherBefore);
        assertThat(fixture.list(fixture.query(null))).containsExactlyInAnyOrderElementsOf(recordsBefore);
        assertThat(fixture.list(otherQuery)).containsExactlyInAnyOrderElementsOf(otherRecordsBefore);
    }

    private void verify(NonSeriesProductionQuery query, NonSeriesProductionResponse... expected) throws Exception {
        var list = fixture.list(query);
        assertThat(list).extracting(NonSeriesProductionResponse::getId).containsExactlyInAnyOrderElementsOf(
                Arrays.stream(expected).map(NonSeriesProductionResponse::getId).toList());
        NonSeriesExportAssertions.assertMatches(export(query.toTotalQueryParams()), list);
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-008")
    @Description("AC-08. UI GET export зі storageIds. Перейменована колонка містить збережені 1.25, 0.125, 2.5 на одиницю для кожного матеріалу; виріб без сировини має порожні комірки.")
    public void exportsPerUnitQuantityColumn() throws Exception {
        NonSeriesExportAssertions.assertPerUnitQuantities(export(fixture.query(null).toTotalQueryParams()),
                List.of(fixture.alpha, fixture.both, fixture.decoy, fixture.noResources, fixture.older));
    }

    @Test(priority = 50) @TestCaseId("TC-NSP-XLSX-API-009")
    @Description("AC-09. Реальний POST із amount=3.5 та resourceUsageList.amount=1.25; GET export з productSearch. Кількість має дорівнювати 4.375. Також кілька матеріалів, об'єм 1 і відсутня сировина.")
    public void exportsCalculatedTotalQuantity() throws Exception {
        for (double volume : List.of(3.5, 1.0)) {
            var record = fixture.create(fixture.storageId, fixture.marker + " fraction " + volume, volume,
                    NonSeriesProductionStatus.IN_PROGRESS, fixture.today,
                    com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory.usage(fixture.materialA.getId(), 1.25));
            NonSeriesExportAssertions.assertTotalQuantities(export(fixture.query(null).toBuilder()
                    .productSearch(record.getProduct()).build().toTotalQueryParams()), List.of(record));
        }
        NonSeriesExportAssertions.assertTotalQuantities(export(fixture.query(null).toBuilder()
                .productSearch(fixture.both.getProduct()).build().toTotalQueryParams()), List.of(fixture.both));
        NonSeriesExportAssertions.assertTotalQuantities(export(fixture.query(null).toBuilder()
                .productSearch(fixture.noResources.getProduct()).build().toTotalQueryParams()), List.of(fixture.noResources));
    }

    @Test @TestCaseId("TC-NSP-XLSX-API-010")
    @Description("AC-10. GET export: різні українські описи з <>&, лапками та переносом рядка; порожній опис; багаторядковий блок матеріалів та виріб без сировини. Null перевіряється незалежно API-011. Порівняння без trim опису.")
    public void exportsDescriptionsIncludingEmptyValues() throws Exception {
        NonSeriesExportAssertions.assertDescriptions(export(fixture.query(null).toTotalQueryParams()),
                List.of(fixture.alpha, fixture.both, fixture.decoy, fixture.noResources, fixture.older));
    }

    @Test(priority = 60) @TestCaseId("TC-NSP-XLSX-API-011")
    @Description("AC-10. POST productKind=STOCK і newProduct як поточний UI, але description=null; "
            + "очікується HTTP 200, збереження без опису й порожня комірка Опис. "
            + "Перевірити повторний GET, приріст готового виробу на 1 і незмінність сусідніх записів та контрольної локації. "
            + "Історичний дефект dev 29.10.2026: HTTP 500 замість 200; assert очікування збережено.")
    public void createsNullDescriptionAndExportsBlank() throws Exception {
        var recordsBefore = fixture.list(fixture.query(null));
        var inventoryBefore = fixture.inventorySnapshot(fixture.storageId);
        var controlQuery = fixture.query(null).toBuilder().storageId(fixture.otherStorageId).build();
        var controlRecordsBefore = fixture.list(controlQuery);
        var controlInventoryBefore = fixture.inventorySnapshot(fixture.otherStorageId);
        var record = Allure.step("Створити ізольований запис із nullable description=null", () ->
                fixture.createWithDescription(fixture.storageId, fixture.marker + " null description", 1,
                        NonSeriesProductionStatus.IN_PROGRESS, fixture.today, null));
        Allure.step("Звірити збережений запис і точну зміну залишків без впливу на сусідів", () -> {
            assertThat(record.getDescription()).isNullOrEmpty();
            assertThat(record.getWorkerQty()).isEqualTo(2);
            assertThat(record.getStorage().getId()).isEqualTo(fixture.storageId);
            assertThat(record.getResourceUsageList()).isEmpty();
            var recordsAfter = fixture.list(fixture.query(null));
            assertThat(recordsAfter).filteredOn(r -> !r.getId().equals(record.getId()))
                    .containsExactlyInAnyOrderElementsOf(recordsBefore);
            assertThat(recordsAfter).filteredOn(r -> r.getId().equals(record.getId())).hasSize(1);
            var inventoryAfter = new LinkedHashMap<>(fixture.inventorySnapshot(fixture.storageId));
            assertThat(record.getProductResource()).isNotNull();
            assertThat(inventoryAfter.remove(record.getProductResource().getId())).isEqualTo(1.0);
            assertThat(inventoryAfter).isEqualTo(inventoryBefore);
            assertThat(fixture.list(controlQuery)).containsExactlyInAnyOrderElementsOf(controlRecordsBefore);
            assertThat(fixture.inventorySnapshot(fixture.otherStorageId)).isEqualTo(controlInventoryBefore);
        });
        NonSeriesExportAssertions.assertDescriptions(export(fixture.query(null).toBuilder()
                .productSearch(record.getProduct()).build().toTotalQueryParams()), List.of(record));
    }

    private byte[] export(Map<String, Object> params) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.NON_SERIES_PRODUCTION_EXPORT, UserRole.ADMIN, params);
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.header("Content-Disposition")).containsIgnoringCase("attachment").contains(".xlsx");
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("Несерійне виробництво.xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), ".xlsx");
        return bytes;
    }
}
