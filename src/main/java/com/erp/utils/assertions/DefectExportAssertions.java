package com.erp.utils.assertions;

import com.erp.models.response.DefectResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** Content contract uses the journal's essential columns; column order is irrelevant. */
public final class DefectExportAssertions {
    private DefectExportAssertions() {}
    public static final List<String> REQUIRED_HEADERS = List.of("Дата", "Ресурс", "Локація", "Брак", "Списано");
    private record Entry(LocalDate date, String resource, String storage, BigDecimal amount, BigDecimal written) {}

    public static void assertMatches(byte[] bytes, List<DefectResponse> expected) throws Exception {
        assertContent(bytes, expected, null, null, null);
    }

    /** Global export may contain unrelated records, but every row must respect the period. */
    public static void assertGlobalPeriod(byte[] bytes, List<DefectResponse> expected,
                                          Set<String> ownedResources, LocalDate start, LocalDate end) throws Exception {
        assertContent(bytes, expected, ownedResources, start, end);
    }

    private static void assertContent(byte[] bytes, List<DefectResponse> expected, Set<String> ownedResources,
                                       LocalDate start, LocalDate end) throws Exception {
        try (var workbook = new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            assertThat(workbook.getNumberOfSheets()).as("One defect sheet").isEqualTo(1);
            var sheet = workbook.getSheetAt(0);
            assertThat((Object) sheet.getRow(0)).as("Header exists even for an empty result").isNotNull();
            DataFormatter format = new DataFormatter(Locale.US);
            Map<String, Integer> headers = new LinkedHashMap<>();
            for (Cell cell : sheet.getRow(0)) {
                String label = format.formatCellValue(cell).trim();
                if (!label.isEmpty()) assertThat(headers.put(label, cell.getColumnIndex()))
                        .as("No duplicate header %s", label).isNull();
            }
            assertThat(headers.keySet()).containsAll(REQUIRED_HEADERS);
            List<Entry> actual = new ArrayList<>();
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                assertThat((Object) row).as("No missing data row %s", i + 1).isNotNull();
                Cell dateCell = row.getCell(headers.get("Дата"));
                assertThat(dateCell).isNotNull();
                LocalDate date = dateCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dateCell)
                        ? dateCell.getLocalDateTimeCellValue().toLocalDate()
                        : LocalDate.parse(format.formatCellValue(dateCell).trim(), DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                if (start != null) assertThat(date).as("Every global row respects startDate").isAfterOrEqualTo(start);
                if (end != null) assertThat(date).as("Every global row respects endDate").isBeforeOrEqualTo(end);
                String resource = format.formatCellValue(row.getCell(headers.get("Ресурс"))).trim();
                if (ownedResources == null || ownedResources.contains(resource)) {
                    actual.add(new Entry(date, resource,
                            format.formatCellValue(row.getCell(headers.get("Локація"))).trim(),
                            number(row.getCell(headers.get("Брак"))), number(row.getCell(headers.get("Списано")))));
                }
            }
            var wanted = expected.stream().map(d -> new Entry(d.getDate(), d.getResource().getName().trim(),
                    d.getStorage().getName().trim(), normalize(d.getAmount()),
                    normalize(d.getWriteOffAmount() == null ? BigDecimal.ZERO : d.getWriteOffAmount()))).toList();
            assertThat(actual).as("Exact exported rows, including duplicates and decimal quantities")
                    .containsExactlyInAnyOrderElementsOf(wanted);
        }
    }

    private static BigDecimal number(Cell cell) {
        assertThat(cell).as("Quantity cell exists").isNotNull();
        assertThat(cell.getCellType()).as("Excel quantity is numeric").isEqualTo(CellType.NUMERIC);
        return normalize(BigDecimal.valueOf(cell.getNumericCellValue()));
    }

    private static BigDecimal normalize(BigDecimal value) { return value.stripTrailingZeros(); }
}
