package com.erp.tests.framework;

import com.erp.utils.assertions.LowValueWriteOffExportAssertions;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
import java.io.ByteArrayOutputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Rejects data leakage, duplicates and changed decimal quantities. No ERP access. */
public class LowValueWriteOffExportContractTest {
    private static final String REASON = "Зношення";
    private static final String NOTES = "Пошкоджене пакування";
    private static final List<Map<String, Object>> EXPECTED = List.of(Map.of(
            "date", "2026-10-28", "storage", Map.of("name", "A"), "createdBy", "Actor", "reason", REASON, "comment", NOTES,
            "assets", List.of(Map.of("resource", Map.of("name", "Тканина"), "amount", 1.25, "unit", Map.of("shortName", "шт")))));

    private byte[] workbook(String resource, double amount, int count, boolean textAmount) throws Exception {
        return workbook(resource, amount, count, textAmount, sheet -> {});
    }

    private byte[] workbook(String resource, double amount, int count, boolean textAmount, Consumer<Sheet> customize)
            throws Exception {
        try (var book = new XSSFWorkbook(); var out = new ByteArrayOutputStream()) {
            var sheet = book.createSheet("МШП");
            var header = sheet.createRow(0);
            String[] columns = {"Дата", "Локація", "Ресурс", "Кількість", "Од. вимір", "Створив", "Причина списання", "Примітки"};
            for (int i = 0; i < columns.length; i++) header.createCell(i).setCellValue(columns[i]);
            for (int i = 1; i <= count; i++) {
                var row = sheet.createRow(i);
                String[] values = {"28.10.2026", "A", resource, "", "шт", "Actor", REASON, NOTES};
                for (int j = 0; j < values.length; j++) row.createCell(j).setCellValue(values[j]);
                if (textAmount) row.getCell(3).setCellValue(Double.toString(amount));
                else row.getCell(3).setCellValue(amount);
            }
            customize.accept(sheet);
            book.write(out);
            return out.toByteArray();
        }
    }
    @Test public void acceptsExactDecimalAndEmptyWorkbooks() throws Exception {
        LowValueWriteOffExportAssertions.assertMatches(workbook("Тканина", 1.25, 1, false), EXPECTED);
        LowValueWriteOffExportAssertions.assertMatches(workbook("", 0, 0, false), List.of());
    }
    @Test public void rejectsWrongDecimalAndForeignResource() throws Exception {
        byte[] wrong = workbook("Тканина", 1.26, 1, false), leaked = workbook("Сторонній", 1.25, 1, false);
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(wrong, EXPECTED)).isInstanceOf(AssertionError.class);
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(leaked, EXPECTED)).isInstanceOf(AssertionError.class);
    }
    @Test public void rejectsMissingAndDuplicateOperations() throws Exception {
        byte[] duplicate = workbook("Тканина", 1.25, 2, false), missing = workbook("", 0, 0, false);
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(duplicate, EXPECTED)).isInstanceOf(AssertionError.class);
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(missing, EXPECTED)).isInstanceOf(AssertionError.class);
    }
    @Test public void rejectsTextInsteadOfNumericAmount() throws Exception {
        byte[] bytes = workbook("Тканина", 1.25, 1, true);
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(bytes, EXPECTED)).isInstanceOf(AssertionError.class);
    }

    @Test public void requiresExactColumnNamesAndOrder() throws Exception {
        byte[] legacy = workbook("Тканина", 1.25, 1, false, sheet ->
                sheet.getRow(0).getCell(7).setCellValue("Коментар"));
        byte[] reordered = workbook("Тканина", 1.25, 1, false, sheet -> {
            sheet.getRow(0).getCell(6).setCellValue("Примітки");
            sheet.getRow(0).getCell(7).setCellValue("Причина списання");
        });
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(legacy, EXPECTED)).isInstanceOf(AssertionError.class);
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(reordered, EXPECTED)).isInstanceOf(AssertionError.class);
    }

    @Test public void comparesReasonAndOptionalNotesIndependently() throws Exception {
        byte[] swapped = workbook("Тканина", 1.25, 1, false, sheet -> {
            sheet.getRow(1).getCell(6).setCellValue(NOTES);
            sheet.getRow(1).getCell(7).setCellValue(REASON);
        });
        assertThatThrownBy(() -> LowValueWriteOffExportAssertions.assertMatches(swapped, EXPECTED)).isInstanceOf(AssertionError.class);

        byte[] absent = workbook("Тканина", 1.25, 1, false, sheet -> sheet.getRow(1).getCell(7).setBlank());
        var expectedWithoutNotes = new LinkedHashMap<>(EXPECTED.getFirst());
        expectedWithoutNotes.remove("comment");
        LowValueWriteOffExportAssertions.assertMatches(absent, List.of(expectedWithoutNotes));
    }
}
