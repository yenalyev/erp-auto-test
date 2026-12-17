package com.erp.utils.assertions;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public final class ResourceExportAssertions {
    public static final List<String> HEADERS = List.of("Ідентифікатор", "Назва", "Одиниця виміру", "Категорія",
            "Тип дії", "Тип носія", "Завод", "Вага, гр", "Постачальник", "Статус", "Відповідальна служба");

    private ResourceExportAssertions() {}

    public static List<List<String>> rows(byte[] bytes) throws IOException {
        try (var workbook = WorkbookFactory.create(new ByteArrayInputStream(bytes))) {
            assertThat(workbook.getNumberOfSheets()).isEqualTo(1);
            assertThat(workbook.getSheetName(0)).isEqualTo("Словник ресурсів");
            var result = new ArrayList<List<String>>();
            var formatter = new DataFormatter(java.util.Locale.ROOT);
            for (Row row : workbook.getSheetAt(0)) {
                var cells = new ArrayList<String>();
                for (int c = 0; c < row.getLastCellNum(); c++) {
                    cells.add(formatter.formatCellValue(row.getCell(c)));
                }
                result.add(cells);
            }
            assertThat(result).isNotEmpty();
            return result;
        }
    }

    public static void assertHeaders(byte[] bytes) throws IOException {
        assertThat(rows(bytes).getFirst()).as("Ідентифікатор must be the first column; legacy columns shift right")
                .containsExactlyElementsOf(HEADERS);
    }

    public static void assertResourceRows(byte[] bytes, List<List<String>> expected) throws IOException {
        var rows = rows(bytes);
        var headers = rows.getFirst();
        assertThat(headers).as("Resource identifier column must exist at index 0").startsWith("Ідентифікатор");
        var ids = new HashSet<String>();
        for (var row : rows.subList(1, rows.size())) {
            assertThat(row).hasSize(HEADERS.size());
            assertThat(row.getFirst()).as("Resource ID at Excel row %s", ids.size() + 2).matches("[1-9][0-9]*");
            assertThat(ids.add(row.getFirst())).as("No duplicated resource ID %s", row.getFirst()).isTrue();
        }
        for (var expectedRow : expected) {
            assertThat(rows.stream().filter(row -> row.getFirst().equals(expectedRow.getFirst())).toList())
                    .as("Resource %s: exact ID, metadata, empty properties and status", expectedRow.getFirst())
                    .containsExactly(expectedRow);
        }
    }

    public static void assertCompleteIds(byte[] bytes, Set<String> expectedIds) throws IOException {
        var actual = rows(bytes).stream().skip(1).map(List::getFirst).toList();
        assertThat(actual).as("Every resource is exported exactly once").doesNotHaveDuplicates();
        assertThat(actual).as("Exported IDs equal the complete control catalogue: no missing or extra IDs")
                .containsExactlyInAnyOrderElementsOf(expectedIds);
    }
}
