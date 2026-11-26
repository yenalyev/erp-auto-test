package com.erp.tests.framework;

import com.erp.utils.assertions.ForBossReportAssertions;
import io.restassured.builder.ResponseBuilder;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.*;

/** Local safeguards against false green status-regression results; no ERP or auth. */
public class ForBossReportContractTest {
    @Test
    public void deltaRejectsCancelledContributionAndChangesToUnrelatedGroups() {
        Map<String, BigDecimal> baseline = Map.of("othersAmount", new BigDecimal("100"),
                "pmAmount", new BigDecimal("20"));
        Map<String, BigDecimal> expected = Map.of("othersAmount", new BigDecimal("3"));
        ForBossReportAssertions.assertDelta(baseline,
                Map.of("othersAmount", new BigDecimal("103"), "pmAmount", new BigDecimal("20")), expected);
        assertThatThrownBy(() -> ForBossReportAssertions.assertDelta(baseline,
                Map.of("othersAmount", new BigDecimal("109"), "pmAmount", new BigDecimal("20")), expected))
                .isInstanceOf(AssertionError.class).hasMessageContaining("othersAmount");
        assertThatThrownBy(() -> ForBossReportAssertions.assertDelta(baseline,
                Map.of("othersAmount", new BigDecimal("103"), "pmAmount", new BigDecimal("26")), expected))
                .isInstanceOf(AssertionError.class).hasMessageContaining("pmAmount");
    }

    @Test
    public void snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero() {
        var missing = new ResponseBuilder().setStatusCode(200).setContentType("application/json")
                .setBody("{\"pmAmount\":0,\"sbsAmount\":0}").build();
        assertThatThrownBy(() -> ForBossReportAssertions.snapshot(FOR_BOSS_AMMO_GET, missing))
                .isInstanceOf(AssertionError.class).hasMessageContaining("othersAmount");
        var duplicate = new ResponseBuilder().setStatusCode(200).setContentType("application/json")
                .setBody("[{\"unitName\":\"owned\",\"ammoAmount\":3},{\"unitName\":\"owned\",\"ammoAmount\":6}]")
                .build();
        assertThatThrownBy(() -> ForBossReportAssertions.snapshot(FOR_BOSS_UNITS_GET, duplicate))
                .isInstanceOf(AssertionError.class).hasMessageContaining("Duplicate report row");
    }

    @Test
    public void excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas() throws Exception {
        byte[] bytes;
        try (var workbook = new XSSFWorkbook(); var out = new ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Звіт по БЧ");
            var headers = sheet.createRow(1);
            String[] labels = {"Підрозділ", "Група підрозділу", "Тип БЧ", "Тип виробів"};
            var data = sheet.createRow(2);
            for (int i = 0; i < labels.length; i++) {
                headers.createCell(i * 3).setCellValue(labels[i]);
                data.createCell(i * 3).setCellValue("owned");
                data.createCell(i * 3 + 1).setCellValue(3);
            }
            var cancelled = sheet.createRow(3);
            cancelled.createCell(0).setCellValue("cancelled-only");
            cancelled.createCell(1).setCellValue(6);
            var total = sheet.createRow(5);
            total.createCell(0).setCellValue("Сумарно");
            total.createCell(1).setCellFormula("SUM(B3:B4)");
            workbook.write(out);
            bytes = out.toByteArray();
        }
        Map<String, BigDecimal> actual = ForBossReportAssertions.excel(bytes);
        assertThat(actual.get("unit/Сумарно")).isEqualByComparingTo("9");
        assertThat(actual).containsKeys("group/owned", "kind/owned", "misc/owned");
        assertThatThrownBy(() -> ForBossReportAssertions.assertDelta(Map.of(), actual,
                Map.of("unit/owned", new BigDecimal("3"), "unit/Сумарно", new BigDecimal("3"),
                        "group/owned", new BigDecimal("3"), "kind/owned", new BigDecimal("3"),
                        "misc/owned", new BigDecimal("3"))))
                .isInstanceOf(AssertionError.class).hasMessageContaining("cancelled-only").hasMessageContaining("Сумарно");
    }
}
