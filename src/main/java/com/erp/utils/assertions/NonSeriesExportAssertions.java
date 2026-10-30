package com.erp.utils.assertions;

import com.erp.enums.NonSeriesProductionStatus;
import com.erp.models.response.NonSeriesProductionResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import io.qameta.allure.Step;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Reads merged production blocks without counting material rows as separate products. */
public final class NonSeriesExportAssertions {
    private NonSeriesExportAssertions() {}

    public static final List<String> HEADERS = List.of("Дата", "Продукт", "Локація/Організм", "Об'єм",
            "Використана сировина", "Кількість", "Од. вимір", "Люди", "Статус");

    public static void assertMatches(byte[] bytes, List<NonSeriesProductionResponse> expected) throws Exception {
        try (var workbook = new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            assertThat(workbook.getNumberOfSheets()).isEqualTo(1);
            Sheet sheet = workbook.getSheetAt(0);
            assertThat(sheet.getSheetName()).isEqualTo("Несерійне виробництво");
            DataFormatter format = new DataFormatter(Locale.US);
            assertThat(sheet.getRow(0).getLastCellNum()).isEqualTo((short) HEADERS.size());
            for (int col = 0; col < HEADERS.size(); col++) {
                assertThat(text(sheet.getRow(0), col, format)).isEqualTo(HEADERS.get(col));
            }
            Map<String, NonSeriesProductionResponse> byProduct = new LinkedHashMap<>();
            for (var product : expected) {
                assertThat(byProduct.put(product.getProduct(), product)).as("Unique fixture product").isNull();
            }
            List<String> actualProducts = new ArrayList<>();
            int rowIndex = 1;
            while (rowIndex <= sheet.getLastRowNum()) {
                Row row = sheet.getRow(rowIndex);
                String name = text(row, 1, format);
                actualProducts.add(name);
                assertThat(byProduct).as("Unexpected production at Excel row %s", rowIndex + 1).containsKey(name);
                var product = byProduct.get(name);
                assertThat(text(row, 0, format)).isEqualTo(product.getStart().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));
                assertThat(text(row, 2, format)).isEqualTo(product.getStorage().getName());
                number(row, 3, product.getAmount());
                number(row, 7, BigDecimal.valueOf(product.getWorkerQty()));
                assertThat(text(row, 8, format)).isEqualTo(product.getStatus() == NonSeriesProductionStatus.DONE
                        ? "Завершено" : "В роботі");
                var usages = product.getResourceUsageList();
                Map<String, BigDecimal> actualMaterials = new LinkedHashMap<>();
                for (int i = 0; i < usages.size(); i++) {
                    Row materialRow = sheet.getRow(rowIndex + i);
                    String materialName = text(materialRow, 4, format);
                    var usage = usages.stream().filter(u -> u.getResource().getName().equals(materialName))
                            .findFirst().orElseThrow(() -> new AssertionError("Unexpected material " + materialName));
                    assertThat(actualMaterials.put(materialName, usage.getAmount())).as("No duplicate material").isNull();
                    number(materialRow, 5, usage.getAmount());
                    assertThat(text(materialRow, 6, format)).isEqualTo(usage.getUnit().getShortName());
                    if (i > 0) {
                        for (int col : List.of(0, 1, 2, 3, 7, 8)) {
                            assertThat(text(materialRow, col, format)).as("Production values appear once").isEmpty();
                        }
                    }
                }
                assertThat(actualMaterials.keySet()).containsExactlyInAnyOrderElementsOf(
                        usages.stream().map(u -> u.getResource().getName()).toList());
                if (usages.isEmpty()) {
                    for (int col : List.of(4, 5, 6)) assertThat(text(row, col, format)).isEmpty();
                }
                rowIndex += Math.max(1, usages.size());
            }
            assertThat(actualProducts).containsExactlyInAnyOrderElementsOf(byProduct.keySet());
            assertThat(sheet.getLastRowNum()).isEqualTo(expected.stream()
                    .mapToInt(p -> Math.max(1, p.getResourceUsageList().size())).sum());
        }
    }

    @Step("Перевірити описи виробів у файлі Excel")
    public static void assertDescriptions(byte[] bytes, List<NonSeriesProductionResponse> expected) throws Exception {
        assertFields(bytes, expected, Set.of("Опис"));
    }

    private static void assertFields(byte[] bytes, List<NonSeriesProductionResponse> expected, Set<String> fields) throws Exception {
        try (var workbook = new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            assertThat(workbook.getNumberOfSheets()).isEqualTo(1);
            Sheet sheet = workbook.getSheetAt(0);
            assertThat(sheet.getSheetName()).isEqualTo("Несерійне виробництво");
            DataFormatter format = new DataFormatter(Locale.US);
            Map<String, Integer> columns = new LinkedHashMap<>();
            for (Cell cell : sheet.getRow(0)) {
                String title = format.formatCellValue(cell).trim();
                assertThat(columns.put(title, cell.getColumnIndex())).as("Unique header %s", title).isNull();
            }
            assertThat(columns.keySet()).as("Required Excel columns").containsAll(fields);
            assertThat(columns.keySet()).contains("Продукт", "Використана сировина");
            if (fields.size() == HEADERS.size()) assertThat(columns.keySet()).containsExactlyInAnyOrderElementsOf(HEADERS);
            Map<String, NonSeriesProductionResponse> byProduct = new LinkedHashMap<>();
            for (var product : expected) {
                assertThat(byProduct.put(product.getProduct(), product)).as("Unique fixture product").isNull();
            }
            List<String> actualProducts = new ArrayList<>();
            int rowIndex = 1;
            while (rowIndex <= sheet.getLastRowNum()) {
                Row row = sheet.getRow(rowIndex);
                String name = text(row, columns.get("Продукт"), format);
                actualProducts.add(name);
                assertThat(byProduct).as("Unexpected production at Excel row %s", rowIndex + 1).containsKey(name);
                var product = byProduct.get(name);
                if (fields.contains("Дата")) {
                    assertThat(text(row, columns.get("Дата"), format)).isEqualTo(product.getStart().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));
                    assertThat(text(row, columns.get("Локація/Організм"), format)).isEqualTo(product.getStorage().getName());
                    number(row, columns.get("Об'єм"), product.getAmount());
                    number(row, columns.get("Люди"), BigDecimal.valueOf(product.getWorkerQty()));
                }
                if (fields.contains("Опис")) {
                    assertThat(format.formatCellValue(row.getCell(columns.get("Опис"))))
                            .as("Description of %s", name).isEqualTo(Objects.requireNonNullElse(product.getDescription(), ""));
                }
                var usages = product.getResourceUsageList();
                Map<String, BigDecimal> actualMaterials = new LinkedHashMap<>();
                for (int i = 0; i < usages.size(); i++) {
                    Row materialRow = sheet.getRow(rowIndex + i);
                    String materialName = text(materialRow, columns.get("Використана сировина"), format);
                    var usage = usages.stream().filter(u -> u.getResource().getName().equals(materialName))
                            .findFirst().orElseThrow(() -> new AssertionError("Unexpected material " + materialName));
                    assertThat(actualMaterials.put(materialName, usage.getAmount())).as("No duplicate material").isNull();
                    if (fields.contains("Кількість на од.")) number(materialRow, columns.get("Кількість на од."), usage.getAmount());
                    if (fields.contains("Кількість")) number(materialRow, columns.get("Кількість"), usage.getAmount().multiply(product.getAmount()));
                    if (fields.contains("Од. вимір")) assertThat(text(materialRow, columns.get("Од. вимір"), format)).isEqualTo(usage.getUnit().getShortName());
                    if (i > 0) {
                        for (String title : List.of("Дата", "Продукт", "Локація/Організм", "Об'єм", "Люди", "Опис")) {
                            if (fields.contains(title)) assertThat(text(materialRow, columns.get(title), format))
                                    .as("Production values appear once: %s", title).isEmpty();
                        }
                    }
                }
                assertThat(actualMaterials.keySet()).containsExactlyInAnyOrderElementsOf(
                        usages.stream().map(u -> u.getResource().getName()).toList());
                if (usages.isEmpty()) {
                    for (String title : List.of("Використана сировина", "Кількість на од.", "Кількість", "Од. вимір")) {
                        if (fields.contains(title)) assertThat(text(row, columns.get(title), format)).isEmpty();
                    }
                }
                rowIndex += Math.max(1, usages.size());
            }
            assertThat(actualProducts).containsExactlyInAnyOrderElementsOf(byProduct.keySet());
            assertThat(sheet.getLastRowNum()).isEqualTo(expected.stream()
                    .mapToInt(p -> Math.max(1, p.getResourceUsageList().size())).sum());
        }
    }

    private static String text(Row row, int col, DataFormatter format) {
        assertThat(row).as("Workbook row exists").isNotNull();
        return format.formatCellValue(row.getCell(col)).trim();
    }

    private static void number(Row row, int col, BigDecimal expected) {
        Cell cell = row.getCell(col);
        assertThat(cell).as("Numeric cell %s", col).isNotNull();
        assertThat(cell.getCellType()).isEqualTo(CellType.NUMERIC);
        assertThat(BigDecimal.valueOf(cell.getNumericCellValue())).isEqualByComparingTo(expected);
    }
}
