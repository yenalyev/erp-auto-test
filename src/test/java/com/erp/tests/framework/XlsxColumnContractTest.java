package com.erp.tests.framework;

import com.erp.utils.helpers.XlsxWorkbookReader;
import com.erp.utils.assertions.ResourceExportAssertions;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.*;

public class XlsxColumnContractTest {
    @Test
    public void resourceExportRejectsDuplicateAcrossPageBoundaryEvenWhenCountIsCorrect() throws Exception {
        var ids = IntStream.rangeClosed(1, 501).mapToObj(Integer::toString).toList();
        var expected = Set.copyOf(ids);
        ResourceExportAssertions.assertCompleteIds(resourceWorkbook(ids), expected);
        var corrupt = new java.util.ArrayList<>(ids);
        corrupt.set(500, "1");
        assertThatThrownBy(() -> ResourceExportAssertions.assertCompleteIds(resourceWorkbook(corrupt), expected))
                .isInstanceOf(AssertionError.class).hasMessageContaining("exactly once");
        var uniqueButWrong = new java.util.ArrayList<>(ids);
        uniqueButWrong.set(500, "999");
        assertThatThrownBy(() -> ResourceExportAssertions.assertCompleteIds(resourceWorkbook(uniqueButWrong), expected))
                .isInstanceOf(AssertionError.class).hasMessageContaining("no missing or extra IDs");
    }

    private static byte[] resourceWorkbook(List<String> ids) throws Exception {
        try (var workbook = new XSSFWorkbook(); var out = new ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Словник ресурсів");
            sheet.createRow(0).createCell(0).setCellValue("Ідентифікатор");
            for (int i = 0; i < ids.size(); i++) sheet.createRow(i + 1).createCell(0).setCellValue(ids.get(i));
            workbook.write(out);
            return out.toByteArray();
        }
    }

    @Test
    public void numericCountCannotHideTextAmountInAnyRow() throws Exception {
        byte[] bytes = workbook(false);
        assertThat(XlsxWorkbookReader.numericColumnValues(bytes, "Production", "Count")).hasSize(2);
        assertThatThrownBy(() -> XlsxWorkbookReader.numericColumnValues(bytes, "Production", "Amount"))
                .isInstanceOf(AssertionError.class).hasMessageContaining("row 3");
    }

    @Test
    public void selectsNamedColumnAndChecksEveryAmount() throws Exception {
        var values = XlsxWorkbookReader.numericColumnValues(workbook(true), "Production", "Amount");
        assertThat(values).hasSize(2);
        assertThat(values.get(0)).isEqualByComparingTo("12.5");
        assertThat(values.get(1)).isEqualByComparingTo("3.25");
        assertThatThrownBy(() -> XlsxWorkbookReader.columnIndex(List.of("Amount", "Amount"), "Amount"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> XlsxWorkbookReader.columnIndex(List.of("Count"), "Amount"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered() throws Exception {
        byte[] bytes;
        try (var workbook = new XSSFWorkbook(); var out = new ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Office supplies");
            var header = sheet.createRow(0);
            header.createCell(0).setCellValue("Calendars");
            header.createCell(1).setCellValue("Plan");
            header.createCell(2).setCellValue("Notebooks");
            var spring = sheet.createRow(1);
            spring.createCell(0).setCellValue(31);
            spring.createCell(1).setCellValue("Spring");
            spring.createCell(2).setCellValue(17);
            var autumn = sheet.createRow(2);
            autumn.createCell(0).setCellValue(9);
            autumn.createCell(1).setCellValue("Autumn");
            autumn.createCell(2).setCellValue(0);
            workbook.write(out);
            bytes = out.toByteArray();
        }

        assertThat(XlsxWorkbookReader.numericColumnValues(bytes, "Office supplies", "Notebooks"))
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(BigDecimal.valueOf(17), BigDecimal.ZERO);
        assertThat(XlsxWorkbookReader.numericColumnValues(bytes, "Office supplies", "Calendars"))
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(BigDecimal.valueOf(31), BigDecimal.valueOf(9));
    }

    private static byte[] workbook(boolean numericAmount) throws Exception {
        try (var workbook = new XSSFWorkbook(); var out = new ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Production");
            var header = sheet.createRow(0);
            header.createCell(0).setCellValue("Count");
            header.createCell(1).setCellValue("Amount");
            var first = sheet.createRow(1);
            first.createCell(0).setCellValue(1);
            first.createCell(1).setCellValue(12.5);
            var second = sheet.createRow(2);
            second.createCell(0).setCellValue(2);
            if (numericAmount) second.createCell(1).setCellValue(3.25);
            else second.createCell(1).setCellValue("3.25");
            workbook.write(out);
            return out.toByteArray();
        }
    }
}
