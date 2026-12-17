package com.erp.utils.assertions;

import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;

public final class TechMapExcelAssertions {
    private static final List<String> HEADERS = List.of("ID", "Назва", "Тип", "Статус", "Ресурс",
            "Од. виміру", "Кількість", "Вхід/Вихід", "Група альтернатив");

    private TechMapExcelAssertions() {}

    @Step("Прочитати аркуш Тех_карти та перевірити дев'ять заголовків")
    public static List<List<String>> rows(byte[] bytes) {
        Allure.addAttachment("Оригінальний XLSX — Тех_карти",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), ".xlsx");
        var sheets = XlsxWorkbookReader.sheets(bytes, Locale.ROOT);
        assertThat(sheets.keySet()).containsExactly("Тех_карти");
        var rows = sheets.get("Тех_карти");
        assertThat(rows).isNotEmpty();
        assertThat(rows.getFirst()).containsExactlyElementsOf(HEADERS);
        return rows.subList(1, rows.size()).stream().map(TechMapExcelAssertions::withBlankGroup).toList();
    }

    @Step("Звірити всі рядки XLSX, включно з альтернативами та кількістю")
    public static void assertRows(List<List<String>> actual, List<List<String>> expected) {
        Allure.addAttachment("XLSX — Тех_карти", String.join(" | ", HEADERS) + "\n"
                + String.join("\n", actual.stream().map(row -> String.join(" | ", row)).toList()));
        assertThat(actual).containsExactlyInAnyOrderElementsOf(expected);
    }

    private static List<String> withBlankGroup(List<String> row) {
        if (row.size() != HEADERS.size() - 1) {
            return row;
        }
        List<String> padded = new ArrayList<>(row);
        padded.add("");
        return padded;
    }
}
