package com.erp.utils.assertions;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.*;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/** Match row keys and numeric cell types; no searching ZIP text for unrelated quantities. */
public final class InventoryExcelAssertions {
    private InventoryExcelAssertions() { }
    public record Stock(String storage, String resource, double amount, double booked, String unit, String category) { }

    public static void assertWorkbook(byte[] bytes, List<Stock> expected) throws IOException {
        try (var book = new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            assertThat(IntStream.range(0, book.getNumberOfSheets()).mapToObj(book::getSheetName).toList())
                    .containsExactly("Залишок", "По складах");
            var detail = book.getSheetAt(0);
            assertThat(texts(detail.getRow(0))).containsExactly(
                    "Склад", "Назва", "Кількість", "Заброньовано", "Од. виміру", "Категорія");
            assertThat(detail.getLastRowNum()).as("Exact detail row count").isEqualTo(expected.size());
            for (var stock : expected) {
                var matches = rows(detail).stream().filter(row -> stock.storage.equals(text(row, 0))
                        && stock.resource.equals(text(row, 1))).toList();
                assertThat(matches).as("Detail %s / %s", stock.storage, stock.resource).hasSize(1);
                var row = matches.getFirst();
                numeric(row, 2, stock.amount);
                if (stock.booked != 0) numeric(row, 3, stock.booked);
                else assertThat(text(row, 3)).isIn("", "0");
                assertThat(text(row, 4)).isEqualTo(stock.unit);
                assertThat(text(row, 5)).isEqualTo(stock.category);
            }
            var pivot = book.getSheetAt(1);
            var header = texts(pivot.getRow(0));
            var storageNames = expected.stream().map(Stock::storage).distinct().sorted().toList();
            var headings = new ArrayList<>(List.of("Назва", "Залишок", "Заброньовано", "Одиниця Виміру", "Категорія"));
            headings.addAll(storageNames);
            assertThat(header).containsExactlyElementsOf(headings);
            var resourceNames = expected.stream().map(Stock::resource).distinct().toList();
            assertThat(pivot.getLastRowNum()).as("Exact aggregate row count").isEqualTo(resourceNames.size());
            for (var name : resourceNames) {
                var matches = rows(pivot).stream().filter(row -> name.equals(text(row, 0))).toList();
                assertThat(matches).as("One aggregate row for %s", name).hasSize(1);
                var row = matches.getFirst();
                var stocks = expected.stream().filter(stock -> name.equals(stock.resource)).toList();
                numeric(row, 1, stocks.stream().mapToDouble(Stock::amount).sum());
                numeric(row, 2, stocks.stream().mapToDouble(Stock::booked).sum());
                assertThat(text(row, 3)).isEqualTo(stocks.getFirst().unit);
                assertThat(text(row, 4)).isEqualTo(stocks.getFirst().category);
                for (var storage : storageNames) {
                    var stock = stocks.stream().filter(item -> storage.equals(item.storage)).findFirst();
                    int column = header.indexOf(storage);
                    if (stock.isPresent()) numeric(row, column, stock.get().amount);
                    else assertThat(text(row, column)).as("Absent stock is blank").isEmpty();
                }
            }
        }
    }

    private static List<Row> rows(Sheet sheet) {
        return IntStream.rangeClosed(1, sheet.getLastRowNum()).mapToObj(sheet::getRow)
                .filter(Objects::nonNull).toList();
    }
    private static List<String> texts(Row row) {
        return IntStream.range(0, row.getLastCellNum()).mapToObj(column -> text(row, column)).toList();
    }
    private static String text(Row row, int column) {
        return new DataFormatter().formatCellValue(row.getCell(column));
    }
    private static void numeric(Row row, int column, double expected) {
        var cell = row.getCell(column);
        assertThat(cell).as("Numeric row=%s col=%s", row.getRowNum(), column).isNotNull();
        assertThat(cell.getCellType()).isEqualTo(CellType.NUMERIC);
        assertThat(cell.getNumericCellValue()).isCloseTo(expected, within(0.00000001));
    }
}
