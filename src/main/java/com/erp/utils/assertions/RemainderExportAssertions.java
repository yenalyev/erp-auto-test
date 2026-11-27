package com.erp.utils.assertions;

import com.erp.utils.helpers.XlsxWorkbookReader;
import org.assertj.core.api.SoftAssertions;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Semantic, row-scoped checks for /export-analytics/export-remainder (not /inventory). */
public final class RemainderExportAssertions {
    public static final List<String> LEGACY_HEADERS = List.of(
            "Склад", "Назва", "Кількість", "Од. виміру", "Тип БЧ", "Готове/Переробка", "Категорія");

    private RemainderExportAssertions() { }

    public record ExpectedRow(String storage, String resource, String kind, String affiliation,
                              BigDecimal amount, String unit, String category) { }

    public static List<List<String>> rows(byte[] bytes) {
        var sheets = XlsxWorkbookReader.sheets(bytes);
        assertThat(sheets.keySet()).contains("Залишок");
        var rows = sheets.get("Залишок");
        assertThat(rows).as("Аркуш містить рядок заголовків").isNotEmpty();
        assertThat(rows.getFirst()).as("Старі та нові колонки, без дублів")
                .containsAll(LEGACY_HEADERS).contains("Тип локації", "Приналежність").doesNotHaveDuplicates();
        return rows;
    }

    public static void assertMatches(byte[] bytes, List<ExpectedRow> expected) {
        var rows = rows(bytes);
        var headers = rows.getFirst();
        // Use raw numeric cells: formatted quantities depend on the machine's decimal separator.
        var amounts = XlsxWorkbookReader.numericColumnValues(bytes, "Залишок", "Кількість");
        assertThat(amounts).as("Числова кількість у кожному рядку залишку").hasSize(rows.size() - 1);
        var resourceNames = expected.stream().map(ExpectedRow::resource).collect(java.util.stream.Collectors.toSet());
        assertThat(rows.stream().skip(1).filter(row -> resourceNames.contains(cell(row, headers, "Назва"))).count())
                .as("Точна кількість рядків власних ресурсів без зайвих локацій").isEqualTo(expected.size());
        var softly = new SoftAssertions();
        for (var item : expected) {
            var matching = rows.stream().skip(1).filter(row ->
                    item.storage().equals(cell(row, headers, "Склад"))
                            && item.resource().equals(cell(row, headers, "Назва"))).toList();
            assertThat(matching).as("Один рядок для %s / %s", item.storage(), item.resource()).hasSize(1);
            var row = matching.getFirst();
            softly.assertThat(cell(row, headers, "Тип локації")).as("kind: %s", item.storage())
                    .isEqualTo(item.kind());
            if (item.affiliation() != null) {
                softly.assertThat(cell(row, headers, "Приналежність")).as("Приналежність: %s", item.storage())
                        .isEqualTo(item.affiliation());
            } else {
                softly.assertThat(cell(row, headers, "Приналежність")).as("Відома приналежність")
                        .isIn("ПМ без Цукрарня", "СБС без ПМ", "Цукрарня", "Інші");
            }
            softly.assertThat(amounts.get(rows.indexOf(row) - 1))
                    .as("Кількість: %s", item.storage()).isEqualByComparingTo(item.amount());
            softly.assertThat(cell(row, headers, "Од. виміру")).isEqualTo(item.unit());
            softly.assertThat(cell(row, headers, "Категорія")).isEqualTo(item.category());
        }
        softly.assertAll();
    }

    private static String cell(List<String> row, List<String> headers, String header) {
        int index = headers.indexOf(header);
        assertThat(row.size()).as("Комірка %s існує", header).isGreaterThan(index);
        return row.get(index);
    }
}
