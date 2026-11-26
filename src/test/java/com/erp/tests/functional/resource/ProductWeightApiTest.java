package com.erp.tests.functional.resource;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.ProductWeightFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import org.assertj.core.api.SoftAssertions;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Ресурси та залишки")
@Feature("Вага виробів")
public class ProductWeightApiTest extends BaseFunctionalTest {
    private ProductWeightFixture data;

    private void arrange(String property) {
        data = new ProductWeightFixture(testContext, apiExecutor);
        data.arrange(property);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupWeightData() { if (data != null) { try { data.cleanup(); } finally { data = null; } } }

    @Test @TestCaseId("TC-RES-WEIGHT-API-001")
    @Description("PRODUCTION output weightSpec={minWeight:1480,maxWeight:1500}, amount=1; "
            + "resource property=777. GET resources includeFields=productWeight, multi-location і hierarchy inventory: "
            + "1490 TECH_MAP; пріоритет над властивістю. Sibling/input та фізичні кількості незмінні.")
    public void averageAndPriorityAreConsistentAcrossCatalogAndInventory() {
        arrange("777");
        data.map("1480", "1500");
        data.stock();
        expectEverywhere(1490L, "TECH_MAP");
    }

    @Test @TestCaseId("TC-RES-WEIGHT-API-002")
    @Description("Arrange карта 1000 г; mutate нова карта 1480–1500 г; replay GET того самого ресурсу. "
            + "Кожна карта має output amount=1. Остання карта із вагою перемагає, сусіди незмінні.")
    public void latestWeightedProductionMapWins() {
        arrange("777");
        data.map("1000", "1000");
        expect(data.listed(data.product.getId()), 1000L, "TECH_MAP");
        data.map("1480", "1500");
        expect(data.listed(data.product.getId()), 1490L, "TECH_MAP");
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-RES-WEIGHT-API-003")
    @Description("Погоджено: остання карта ІЗ ВАГОЮ. Arrange 1480–1500 г та property=777; mutate нова "
            + "PRODUCTION карта без weightSpec; replay каталог і обидва inventory endpoints: 1490 TECH_MAP.")
    public void newerMapWithoutWeightDoesNotHideEarlierWeightedMap() {
        arrange("777");
        data.map("1480", "1500");
        data.map(null, null);
        data.stock();
        expectEverywhere(1490L, "TECH_MAP");
    }

    @Test @TestCaseId("TC-RES-WEIGHT-API-004")
    @Description("Ресурс property Вага, г=777: без карт і після створення PRODUCTION output без ваги "
            + "повертає 777 PROPERTY; каталог, multi-location та hierarchy, sibling/input і кількості незмінні.")
    public void propertyFallbackWorksWithoutMapAndWithWeightlessMap() {
        arrange("777");
        expect(data.listed(data.product.getId()), 777L, "PROPERTY");
        data.map(null, null);
        data.stock();
        expectEverywhere(777L, "PROPERTY");
    }

    @Test @TestCaseId("TC-RES-WEIGHT-API-005")
    @Description("Ресурс без властивості та без ваги PRODUCTION output не отримує вигадану вагу; "
            + "input карти не успадковує вагу output. Обидва inventory endpoints, каталог та ізоляція.")
    public void missingWeightStaysAbsent() {
        arrange(null);
        data.map(null, null);
        data.stock();
        expectEverywhere(null, null);
    }

    private void expectEverywhere(Long grams, String source) {
        SoftAssertions softly = new SoftAssertions();
        check(softly, data.listed(data.product.getId()), grams, source, "catalog");
        for (boolean hierarchy : new boolean[]{false, true}) {
            var rows = data.stockRows(hierarchy);
            var row = rows.stream().filter(r -> r.getResource().getId().equals(data.product.getId())).findFirst();
            assertThat(row).as("product present in inventory hierarchy=%s", hierarchy).isPresent();
            check(softly, row.orElseThrow().getResource(), grams, source, "inventory hierarchy=" + hierarchy);
        }
        data.assertUnchanged();
        softly.assertAll();
    }

    private static void check(SoftAssertions softly, ResourceResponse resource, Long grams, String source, String label) {
        softly.assertThat(resource.getProductWeight()).as(label + " grams").isEqualTo(grams);
        softly.assertThat(resource.getProductWeightSource()).as(label + " source").isEqualTo(source);
    }

    private static void expect(ResourceResponse resource, Long grams, String source) {
        assertThat(resource.getProductWeight()).isEqualTo(grams);
        assertThat(resource.getProductWeightSource()).isEqualTo(source);
    }
}
