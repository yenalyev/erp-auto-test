package com.erp.tests.functional.non_series_production;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.NonSeriesStockOptionsFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Non-Series Production")
@Feature("Джерело залишків форми створення")
public class NonSeriesStockOptionsApiTest extends BaseFunctionalTest {
    private NonSeriesStockOptionsFixture fixture;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareStockData() {
        fixture = new NonSeriesStockOptionsFixture(testContext, apiExecutor);
        fixture.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupStockData() { if (fixture != null) fixture.cleanup(); }

    @Test
    @TestCaseId("TC-NSP-STOCK-API-001")
    @Description("Як у frontend: GET /storages/{id}/storage-item. Точні додатні кількості 3, 0.25, "
            + "ізоляція контрольної й порожньої локацій, без дублів та змін запасів. "
            + "Відсів нульових записів є вимогою UI; цей тест не нав'язує його спільному API.")
    public void formSourceKeepsExactLocalQuantitiesAndIsolation() {
        var before = fixture.snapshot(fixture.location.getId());
        var control = fixture.snapshot(fixture.control.getId());
        assertThat(fixture.formSource(fixture.location.getId()))
                .containsEntry(fixture.positive.getId(), 3.0)
                .containsEntry(fixture.fractional.getId(), 0.25)
                .doesNotContainKeys(fixture.elsewhere.getId(), fixture.catalogOnly.getId());
        assertThat(fixture.formSource(fixture.control.getId()))
                .containsEntry(fixture.zero.getId(), 7.0).containsEntry(fixture.elsewhere.getId(), 5.0)
                .doesNotContainKeys(fixture.positive.getId(), fixture.fractional.getId());
        assertThat(fixture.formSource(fixture.empty.getId())).isEmpty();
        assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(before);
        assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(control);
    }
}
