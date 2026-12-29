package com.erp.utils.assertions;

import com.erp.fixtures.ProductionShiftExportFixture;
import com.erp.models.response.DisassembleItemResponse;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.ShiftSnapshotResponse;
import io.qameta.allure.Allure;
import org.apache.poi.ss.usermodel.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public final class ProductionShiftExportAssertions {
    private static final String SHIFT = "Зміна";
    private static final String WORKERS = "К-сть працівників";

    private ProductionShiftExportAssertions() {}

    public enum SheetKind {
        PRODUCTION("Виробництво", List.of("Локація", "Дата", "Продукт", "Категорія продукту",
                "Об'єм", "Тех. карта", "Партія", "Примітки", SHIFT, WORKERS)),
        DISASSEMBLY("Розбирання", PRODUCTION.columns),
        PRODUCED("Вироблено", List.of("Майстерня", "Дата Вироблено", "Назва БЧ Вироблено", "Категорія",
                "Кількість Вироблено", "Тех. карта", "Партія", "Примітка", SHIFT, WORKERS)),
        DISASSEMBLED("Розібрано", List.of("Майстерня", "Дата Розбору", "ID Розбору",
                "Назва Ресурсу Розбору", "Кількість Розібрано", "Назва Вихідного Ресурсу",
                "Кількість Вихідного Ресурсу", SHIFT, WORKERS));

        public final String title;
        final List<String> columns;

        SheetKind(String title, List<String> columns) {
            this.title = title;
            this.columns = columns;
        }

        boolean isJournal() {
            return this == PRODUCTION || this == DISASSEMBLY;
        }
    }

    public static void verify(byte[] bytes, ProductionShiftExportFixture data, SheetKind... kinds) throws IOException {
        try (var workbook = WorkbookFactory.create(new ByteArrayInputStream(bytes))) {
            for (var kind : kinds) {
                Allure.step("Перевірити колонки, історичну зміну та точні рядки аркуша «" + kind.title + "»",
                        () -> verifySheet(workbook, kind, data));
            }
        }
    }

    private static void verifySheet(Workbook workbook, SheetKind kind, ProductionShiftExportFixture data) {
        var sheet = workbook.getSheet(kind.title);
        assertThat(sheet).as("XLSX sheet %s", kind.title).isNotNull();
        var formatter = new DataFormatter(Locale.US);
        var headers = new LinkedHashMap<String, Integer>();
        for (Cell cell : sheet.getRow(0)) {
            String header = formatter.formatCellValue(cell);
            assertThat(headers.put(header, cell.getColumnIndex())).as("Unique header %s", header).isNull();
        }
        assertThat(headers.keySet()).as("Headers in %s", kind.title).containsAll(kind.columns);
        if (kind == SheetKind.PRODUCED) {
            assertThat(headers).containsKeys("Одиниця виміру", "Належність Вироблено", "Тип БЧ Вироблено", "готове");
        } else if (kind == SheetKind.DISASSEMBLED) {
            assertThat(headers).containsKeys("Одиниця виміру", "Одиниця Виміру Вихідного Ресурсу");
        }

        List<List<String>> actual = new ArrayList<>();
        for (int index = 1; index <= sheet.getLastRowNum(); index++) {
            Row row = sheet.getRow(index);
            if (row == null || (!kind.isJournal() && !data.location().getName()
                    .equals(formatter.formatCellValue(row.getCell(headers.get("Майстерня")))))) {
                continue;
            }
            Cell workers = row.getCell(headers.get(WORKERS), Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
            if (workers != null) {
                assertThat(workers.getCellType()).as("Worker count type in row %s", index + 1).isEqualTo(CellType.NUMERIC);
            }
            actual.add(kind.columns.stream().map(column -> formatter.formatCellValue(row.getCell(headers.get(column))))
                    .toList());
        }
        Allure.addAttachment("Рядки тестової локації — " + kind.title, actual.toString());
        assertThat(actual).as("Exact rows for %s, including zero rows outside the selected period", kind.title)
                .containsExactlyInAnyOrderElementsOf(expectedRows(kind, data));
    }

    private static List<List<String>> expectedRows(SheetKind kind, ProductionShiftExportFixture data) {
        String date = data.date.format(DateTimeFormatter.ofPattern(kind.isJournal() ? "dd.MM.yyyy" : "dd-MM-yyyy"));
        if (kind == SheetKind.PRODUCTION || kind == SheetKind.PRODUCED) {
            return Stream.of(data.produced, data.producedWithoutShift)
                    .flatMap(record -> record.getOutputs().stream()
                            .map(output -> productionRow(record, output, date, data))).toList();
        }
        return Stream.of(data.disassembled, data.disassembledWithoutShift)
                .flatMap(record -> disassemblyRows(kind, record, date, data)).toList();
    }

    private static List<String> productionRow(ManufacturingItemResponse record,
                                              ManufacturingItemResponse.Output output,
                                              String date, ProductionShiftExportFixture data) {
        return withShift(List.of(record.getStorage().getName(), date, output.resource().getName(),
                data.category(), number(output.totalAmount()), data.productionMap(),
                output.batchNumber(), Objects.requireNonNullElse(record.getNotes(), "")), record.getShift());
    }

    private static Stream<List<String>> disassemblyRows(SheetKind kind, DisassembleItemResponse record, String date,
                                                         ProductionShiftExportFixture data) {
        String location = record.getStorage().getName();
        String item = record.getItemForDisassemble().getName();
        String amount = number(record.getAmount());
        if (kind == SheetKind.DISASSEMBLY) {
            String batches = record.getOutputs().stream().map(output -> output.getBatchNumber())
                    .distinct().collect(java.util.stream.Collectors.joining(", "));
            return Stream.of(withShift(List.of(location, date, item, data.category(), amount,
                    data.disassemblyMap(), batches, Objects.requireNonNullElse(record.getNotes(), "")),
                    record.getShift()));
        }
        return record.getOutputs().stream().map(output -> withShift(List.of(location, date, record.getId().toString(),
                item, amount, output.getResource().getName(), number(output.getTotalAmount())), record.getShift()));
    }

    private static List<String> withShift(List<String> columns, ShiftSnapshotResponse shift) {
        var row = new ArrayList<>(columns);
        row.add(shift == null ? "" : shift.getName());
        row.add(shift == null ? "" : shift.getWorkerQty().toString());
        return row;
    }

    private static String number(Number value) {
        return new java.math.BigDecimal(value.toString()).stripTrailingZeros().toPlainString();
    }
}
