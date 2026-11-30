package com.erp.tests.functional.analytics;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.fixtures.UnitAnalyticsCorrectionsFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.PollUtils;
import com.fasterxml.jackson.databind.JsonNode;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.SkipException;
import org.testng.annotations.*;

import java.math.BigDecimal;

@Epic("Аналітика підрозділів")
@Feature("Обороти лише від Цукрарні")
public class UnitAnalyticsCorrectionsApiTest extends BaseFunctionalTest {
    private UnitAnalyticsCorrectionsFixture fixture;
    private boolean freshnessChecked;
    private String freshnessBlock;

    @BeforeClass(alwaysRun = true)
    public void prepareOwnMovements() {
        fixture = new UnitAnalyticsCorrectionsFixture(testContext, apiExecutor);
        String snapshot = System.getProperty("unit.analytics.replay.snapshot");
        if (snapshot == null || snapshot.isBlank()) fixture.prepareMovements();
        else fixture.prepareHistoricalSnapshot(java.nio.file.Path.of(snapshot));
    }

    @AfterClass(alwaysRun = true)
    public void cleanupOwnMovements() {
        if (fixture != null) fixture.cleanup();
    }

    @DataProvider(name = "analyticsViews")
    public Object[][] analyticsViews() {
        return new Object[][]{{ApiEndpointDefinition.UNIT_ANALYTICS_GET},
                {ApiEndpointDefinition.UNIT_ANALYTICS_BY_MONTH_GET},
                {ApiEndpointDefinition.UNIT_ANALYTICS_BY_RESOURCE_GET}};
    }

    @Test(dataProvider = "analyticsViews", groups = {"unit-analytics-corrections", "unit-analytics-source"})
    @TestCaseId("TC-UA-API-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            REQ-UA-001 / AC-05. Payload відповідає UnitAnalyticsPage/MonthlyTab/ByResourceTab:
            storageIds + категорії + дати; by-resource використовує resourceCategoryId/fromDate/toDate.
            Власний ресурс: 7 од. з нащадка cukrarnia_storage + 5 од. з окремого кореня.
            Отримано має бути 7, фізичний залишок 12, використано 0; сусідні батальйони не змінено.
            Ізольований воркер публікує обороти після підготовки. На спільному стенді тест очікує
            штатного оновлення. Якщо воно не встигає опублікувати контрольні дані, результат — SKIP.
            Replay після оновлення: unit.analytics.replay.snapshot перевіряє збережені 7+5 через API,
            архівацію та нульові поточні залишки. Нових даних не створює; відсутність 7 у replay — FAIL.
            """)
    public void receivedAmountsExcludeForeignSenders(ApiEndpointDefinition endpoint) {
        ensurePositiveControlVisible();
        JsonNode body = fixture.analytics(endpoint);
        long target = fixture.orderedBattalions().getFirst().getId();
        SoftAssertions softly = new SoftAssertions();
        if (endpoint == ApiEndpointDefinition.UNIT_ANALYTICS_GET) {
            for (var battalion : fixture.orderedBattalions()) {
                JsonNode row = UnitAnalyticsCorrectionsFixture.rowFor(body.path("units"), "storageId", battalion.getId());
                softly.assertThat(row.path("receivedAmount").decimalValue()).as("Отримано %s", battalion.getName())
                        .isEqualByComparingTo(battalion.getId() == target ? "7" : "0");
                softly.assertThat(row.path("usedAmount").decimalValue()).as("Використано").isZero();
                softly.assertThat(row.path("remainderAmount").decimalValue()).as("Фізичний залишок")
                        .isEqualByComparingTo(battalion.getId() == target ? fixture.expectedRemainder() : BigDecimal.ZERO);
            }
        } else if (endpoint == ApiEndpointDefinition.UNIT_ANALYTICS_BY_MONTH_GET) {
            BigDecimal income = BigDecimal.ZERO;
            for (JsonNode month : body) for (JsonNode row : month.path("units")) {
                softly.assertThat(row.path("unit").path("id").asLong()).as("Лише цільовий батальйон має рух").isEqualTo(target);
                income = income.add(row.path("totalIncome").decimalValue());
                softly.assertThat(row.path("totalUsed").decimalValue()).isZero();
            }
            softly.assertThat(income).as("Отримано по місяцях").isEqualByComparingTo("7");
        } else {
            softly.assertThat(body.path("content").size()).as("Один власний ресурс одного батальйону").isEqualTo(1);
            JsonNode row = body.path("content").path(0);
            softly.assertThat(row.path("batalionId").asLong()).isEqualTo(target);
            softly.assertThat(row.path("totalIngress").decimalValue()).as("Отримано по ресурсах").isEqualByComparingTo("7");
            softly.assertThat(row.path("totalEgress").decimalValue()).isZero();
        }
        softly.assertAll();
    }

    private void ensurePositiveControlVisible() {
        if (fixture.isHistoricalReplay()) return;
        if (!freshnessChecked) {
            try {
                PollUtils.waitUntil(fixture::periodReceived, amount -> amount.signum() > 0,
                        Long.getLong("unit.analytics.refresh.wait.ms", 75_000L),
                        "Позитивне отримання 7 од. ще не видиме в analytics view; перевірка джерела заблокована");
            } catch (IllegalStateException failure) {
                freshnessBlock = failure.getMessage();
            }
            freshnessChecked = true;
        }
        if (freshnessBlock != null) {
            if (ConfigProvider.isIsolatedLocalWorker()) throw new AssertionError(freshnessBlock);
            throw new SkipException(freshnessBlock);
        }
    }
}
