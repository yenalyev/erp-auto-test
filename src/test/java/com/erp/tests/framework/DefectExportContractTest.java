package com.erp.tests.framework;

import com.erp.models.response.DefectResponse;
import com.erp.models.response.SimpleEntityResponse;
import com.erp.utils.assertions.DefectExportAssertions;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Protects the XLSX oracle against false passes from stale, duplicate or unfiltered rows. */
public class DefectExportContractTest {
    private static final LocalDate DAY = LocalDate.of(2026, 10, 23);

    private DefectResponse defect() {
        return DefectResponse.builder().date(DAY).amount(new BigDecimal("3.25"))
                .writeOffAmount(new BigDecimal("1.25"))
                .resource(SimpleEntityResponse.builder().name("Контроль").build())
                .storage(SimpleEntityResponse.builder().name("Цех").build()).build();
    }

    private byte[] workbook(String mutation) throws Exception {
        try (var book = new XSSFWorkbook(); var bytes = new ByteArrayOutputStream()) {
            var sheet = book.createSheet("Брак");
            var header = sheet.createRow(0);
            for (int i = 0; i < DefectExportAssertions.REQUIRED_HEADERS.size(); i++) {
                header.createCell(i).setCellValue(DefectExportAssertions.REQUIRED_HEADERS.get(i));
            }
            int rows = mutation.equals("empty") ? 0 : mutation.equals("duplicate") ? 2 : 1;
            for (int i = 1; i <= rows; i++) {
                var row = sheet.createRow(i);
                row.createCell(0).setCellValue(mutation.equals("outside period") ? "22.10.2026" : "23.10.2026");
                row.createCell(1).setCellValue(mutation.equals("foreign") ? "Інший ресурс" : "Контроль");
                row.createCell(2).setCellValue("Цех");
                if (mutation.equals("text quantity")) row.createCell(3).setCellValue("3.25");
                else row.createCell(3).setCellValue(mutation.equals("original quantity") ? 4.5 : 3.25);
                row.createCell(4).setCellValue(1.25);
            }
            if (mutation.equals("missing header")) header.removeCell(header.getCell(4));
            book.write(bytes);
            return bytes.toByteArray();
        }
    }

    @Test public void acceptsDecimalsAndHeaderOnlyEmptyResult() throws Exception {
        DefectExportAssertions.assertMatches(workbook("valid"), List.of(defect()));
        DefectExportAssertions.assertMatches(workbook("empty"), List.of());
    }

    @Test public void rejectsMissingDuplicateForeignOrStaleRows() throws Exception {
        for (String mutation : List.of("empty", "duplicate", "foreign", "original quantity", "missing header", "text quantity")) {
            byte[] bytes = workbook(mutation);
            assertThatThrownBy(() -> DefectExportAssertions.assertMatches(bytes, List.of(defect())))
                    .as(mutation).isInstanceOf(AssertionError.class);
        }
    }

    @Test public void rejectsUnfilteredRowsInEmptyExport() throws Exception {
        byte[] bytes = workbook("valid");
        assertThatThrownBy(() -> DefectExportAssertions.assertMatches(bytes, List.of())).isInstanceOf(AssertionError.class);
    }

    @Test public void rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned() throws Exception {
        byte[] bytes = workbook("outside period");
        assertThatThrownBy(() -> DefectExportAssertions.assertGlobalPeriod(bytes, List.of(),
                Set.of("Інший власний ресурс"), DAY, DAY)).isInstanceOf(AssertionError.class);
    }

    @Test public void acceptsGlobalExportAndChecksOwnedSubset() throws Exception {
        DefectExportAssertions.assertGlobalPeriod(workbook("valid"), List.of(defect()), Set.of("Контроль"), DAY, DAY);
        DefectExportAssertions.assertGlobalPeriod(workbook("foreign"), List.of(), Set.of("Контроль"), DAY, DAY);
    }
}
