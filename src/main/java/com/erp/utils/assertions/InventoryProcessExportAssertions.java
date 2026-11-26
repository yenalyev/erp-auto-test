package com.erp.utils.assertions;

import com.erp.models.response.InventoryProcessResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/** Validates the complete inventory history workbook against an independent API snapshot. */
public final class InventoryProcessExportAssertions {
    private InventoryProcessExportAssertions() { }
    public static final String COMMENT = "=SUM(1,2)\nПеревірено: Ґ, Є, Ї; <склад> & \"ресурс\" "
            + "я".repeat(950); // Exactly the supported 1000-character boundary.
    private static final List<String> HEADERS = List.of("№", "Організм", "Статус", "Причина", "Запит створено",
            "Запит створив", "Коментар до запиту", "Розпочато", "Закрито", "Рішення ухвалив",
            "Коментар до рішення", "Інвентаризацію виконав", "Коментар до виконання", "Ресурс",
            "Залишок до", "Залишок після", "Різниця");

    public static void assertWorkbook(byte[] bytes, List<InventoryProcessResponse> processes) throws IOException {
        var differences = new ArrayList<InventoryProcessExcelAssertions.Difference>();
        for (var process : processes) {
            if (resourceDifferences(process).isEmpty()) {
                differences.add(new InventoryProcessExcelAssertions.Difference(process.getId(), "", null));
            } else for (var diff : resourceDifferences(process)) {
                differences.add(new InventoryProcessExcelAssertions.Difference(process.getId(),
                        diff.path("resourceName").asText(), diff.path("diffAmount").asDouble()));
            }
        }
        InventoryProcessExcelAssertions.assertWorkbook(bytes, differences);
        try (var book = new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            var sheet = book.getSheetAt(0);
            var formatter = new DataFormatter();
            assertThat(sheet.getRow(0).getLastCellNum()).isEqualTo((short) HEADERS.size());
            for (int col = 0; col < HEADERS.size(); col++) {
                assertThat(formatter.formatCellValue(sheet.getRow(0).getCell(col))).isEqualTo(HEADERS.get(col));
            }
            var ordered = processes.stream().sorted(Comparator.comparing(InventoryProcessResponse::getRequestedAt)
                    .thenComparing(InventoryProcessResponse::getId).reversed()).toList();
            var expectedMerges = new ArrayList<String>();
            int rowIndex = 1;
            for (var process : ordered) {
                var row = sheet.getRow(rowIndex);
                assertThat((long) row.getCell(0).getNumericCellValue()).isEqualTo(process.getId());
                var values = List.of(text(process.getStorage().getName()), state(process.getState()),
                        reason(process.getReason()),
                        date(process.getRequestedAt()), text(process.getRequestedBy()), text(process.getRequestedComment()),
                        date(process.getOpenedAt()), date(process.getClosedAt()), text(process.getResolutionBy()),
                        text(process.getResolutionComment()), text(process.getCompletedBy()), text(process.getCompletedComment()));
                int resourceColumn = InventoryProcessExcelAssertions.RESOURCE_COLUMN;
                for (int col = 1; col < resourceColumn; col++) {
                    assertThat(row.getCell(col).getCellType()).as("Process %s column %s", process.getId(), col)
                            .isEqualTo(CellType.STRING);
                    assertThat(row.getCell(col).getStringCellValue()).isEqualTo(values.get(col - 1));
                }
                var details = resourceDifferences(process);
                int rows = Math.max(1, details.size());
                for (int offset = 0; offset < rows; offset++) {
                    var detail = sheet.getRow(rowIndex + offset);
                    String resource = formatter.formatCellValue(detail.getCell(resourceColumn));
                    var diff = details.stream().filter(item -> item.path("resourceName").asText().equals(resource))
                            .findFirst().orElse(null);
                    assertStock(detail.getCell(resourceColumn + 1), diff, "beforeAmount");
                    assertStock(detail.getCell(resourceColumn + 2), diff, "afterAmount");
                }
                if (rows > 1) for (int col = 0; col < resourceColumn; col++) {
                    expectedMerges.add(new CellRangeAddress(rowIndex, rowIndex + rows - 1, col, col).formatAsString());
                }
                rowIndex += rows;
            }
            assertThat(sheet.getLastRowNum()).isEqualTo(rowIndex - 1);
            assertThat(sheet.getMergedRegions().stream().map(CellRangeAddress::formatAsString).toList())
                    .containsExactlyInAnyOrderElementsOf(expectedMerges);
            for (var row : sheet) for (var cell : row) {
                assertThat(cell.getCellType()).as("No executable formula in exported user text").isNotEqualTo(CellType.FORMULA);
            }
        }
    }

    private static String text(String value) { return value == null ? "" : value; }
    private static void assertStock(Cell cell, com.fasterxml.jackson.databind.JsonNode diff, String field) {
        if (diff == null || !diff.hasNonNull(field)) {
            assertThat(cell == null || cell.getCellType() == CellType.BLANK).as(field).isTrue();
            return;
        }
        assertThat(cell).as(field).isNotNull();
        assertThat(cell.getCellType()).as(field).isEqualTo(CellType.NUMERIC);
        assertThat(cell.getNumericCellValue()).as(field).isCloseTo(diff.get(field).asDouble(), within(0.000001));
    }

    private static String reason(String value) {
        if (value == null) return "";
        return switch (value) {
            case "PLANNED_RECOUNT" -> "Плановий перерахунок";
            case "PARTIAL_RECOUNT" -> "Частковий переоблік";
            case "INITIAL_INVENTORY" -> "Первинна інвентаризація";
            case "UNRECORDED_RESOURCES" -> "Необліковані ресурси";
            case "MIXED_UP_RESOURCES" -> "Пересорт";
            case "TECH_MAP_INACCURACY" -> "Неточність в техкарті";
            case "ERROR_CORRECTION" -> "Виправлення помилки";
            default -> throw new AssertionError("Unknown inventory reason: " + value);
        };
    }
    private static List<com.fasterxml.jackson.databind.JsonNode> resourceDifferences(InventoryProcessResponse process) {
        var rows = new ArrayList<com.fasterxml.jackson.databind.JsonNode>();
        // The list API represents a LEFT JOIN without differences as one object with null resource fields.
        if (process.getDiff() != null) for (var row : process.getDiff()) {
            if (row.hasNonNull("resourceId")) rows.add(row);
        }
        return rows;
    }
    private static String date(Instant value) {
        return value == null ? "" : DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
                .format(value.atZone(ZoneId.of("Europe/Kyiv")));
    }
    private static String state(String value) {
        return switch (value) {
            case "CLOSED" -> "Закрита";
            case "REJECTED" -> "Відхилена";
            case "REQUESTED" -> "Запит";
            case "OPEN" -> "Відкрита";
            default -> throw new AssertionError("Unknown inventory state: " + value);
        };
    }
}
