package com.erp.utils.assertions;

import com.erp.models.response.DisassembleItemResponse;
import io.qameta.allure.Step;
import org.apache.poi.ss.usermodel.*;

import java.io.ByteArrayInputStream;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Required business columns; optional additional columns do not invalidate the export. */
public final class DisassembleExportAssertions {
    private DisassembleExportAssertions() {}

    @Step("Перевірити дані Розбору у завантаженому Excel")
    public static void assertRecords(byte[] bytes, List<DisassembleItemResponse> expected, String categoryName) throws Exception {
        try (var workbook = WorkbookFactory.create(new ByteArrayInputStream(bytes))) {
            assertThat(workbook.getNumberOfSheets()).isEqualTo(1);
            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter format = new DataFormatter(Locale.US);
            Map<String, Integer> columns = new LinkedHashMap<>();
            assertThat(sheet.getRow(0)).as("Export header").isNotNull();
            for (Cell cell : sheet.getRow(0)) {
                String title = format.formatCellValue(cell).trim();
                assertThat(columns.put(title, cell.getColumnIndex())).as("Unique header %s", title).isNull();
            }
            assertThat(columns.keySet()).contains(
                    "Дата", "Локація", "Продукт", "Категорія продукту", "Об'єм", "Примітки");
            List<List<Object>> actualRows = new ArrayList<>();
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                assertThat(row).as("Export row %s", i + 1).isNotNull();
                Cell amount = row.getCell(columns.get("Об'єм"));
                assertThat(amount).as("Amount cell").isNotNull();
                assertThat(amount.getCellType()).as("Numeric amount").isEqualTo(CellType.NUMERIC);
                Cell dateCell = row.getCell(columns.get("Дата"));
                String date = format.formatCellValue(dateCell).trim();
                if (dateCell != null && dateCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dateCell)) {
                    date = dateCell.getLocalDateTimeCellValue().toLocalDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                }
                actualRows.add(List.of(date, text(row, columns, "Локація", format),
                        text(row, columns, "Продукт", format), text(row, columns, "Категорія продукту", format),
                        amount.getNumericCellValue(), text(row, columns, "Примітки", format)));
            }
            List<List<Object>> expectedRows = expected.stream().map(record -> List.<Object>of(
                    record.getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")),
                    record.getStorage().getName().trim(), record.getItemForDisassemble().getName().trim(),
                    categoryName.trim(), record.getAmount(), Objects.requireNonNullElse(record.getNotes(), "").trim())).toList();
            assertThat(actualRows).as("Exact disassembly data; no extra, duplicated or foreign-location records")
                    .containsExactlyInAnyOrderElementsOf(expectedRows);
        }
    }

    private static String text(Row row, Map<String, Integer> columns, String title, DataFormatter format) {
        return format.formatCellValue(row.getCell(columns.get(title))).trim();
    }
}
