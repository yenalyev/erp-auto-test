package com.erp.utils.assertions;

import com.erp.api.endpoints.ApiEndpointDefinition;
import io.restassured.response.Response;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.assertj.core.api.SoftAssertions;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static io.restassured.path.json.config.JsonPathConfig.NumberReturnType.BIG_DECIMAL;
import static io.restassured.path.json.config.JsonPathConfig.jsonPathConfig;
import static org.assertj.core.api.Assertions.assertThat;

/** Numeric report snapshots; null SQL sums mean zero, missing fields are contract failures. */
public final class ForBossReportAssertions {
    public static final List<String> TOTAL_FIELDS = List.of("amunitionAmount", "stuffAmount",
            "initiatorCukrarniaAmount", "initiatorOtherAmount", "detonatorCukrarniaAmount",
            "detonatorOtherAmount", "vrAmount", "zapalAmount");
    public static final List<String> GROUP_FIELDS = List.of("pmAmount", "sbsAmount", "othersAmount");

    private ForBossReportAssertions() { }

    public static Map<String, BigDecimal> snapshot(ApiEndpointDefinition endpoint, Response response) {
        assertThat(response.statusCode()).as("%s: %s", endpoint, response.asString()).isEqualTo(200);
        var json = response.jsonPath().using(jsonPathConfig().numberReturnType(BIG_DECIMAL));
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        if (endpoint == FOR_BOSS_UNITS_GET || endpoint == FOR_BOSS_KIND_GET) {
            String key = endpoint == FOR_BOSS_UNITS_GET ? "unitName" : "kindName";
            String amount = endpoint == FOR_BOSS_UNITS_GET ? "ammoAmount" : "amount";
            List<Map<String, Object>> rows = json.getList("$");
            assertThat(rows).isNotNull();
            for (Map<String, Object> row : rows) {
                assertThat(row).containsKeys(key, amount);
                String label = Objects.toString(row.get(key), "<unspecified>");
                assertThat(result).as("Duplicate report row %s", label).doesNotContainKey(label);
                result.put(label, number(row.get(amount)));
            }
        } else {
            Map<String, Object> row = json.getMap("$");
            List<String> fields = endpoint == FOR_BOSS_TOTALS_GET ? TOTAL_FIELDS : GROUP_FIELDS;
            assertThat(row).containsKeys(fields.toArray(String[]::new));
            fields.forEach(field -> result.put(field, number(row.get(field))));
        }
        return result;
    }

    public static BigDecimal number(Object value) {
        return value == null ? BigDecimal.ZERO : new BigDecimal(value.toString());
    }

    /** Check every existing row/field as well as the fixture's expected contribution. */
    public static void assertDelta(Map<String, BigDecimal> before, Map<String, BigDecimal> after,
                                   Map<String, BigDecimal> expectedDelta) {
        Set<String> keys = new LinkedHashSet<>(before.keySet());
        keys.addAll(after.keySet());
        keys.addAll(expectedDelta.keySet());
        SoftAssertions softly = new SoftAssertions();
        for (String key : keys) {
            softly.assertThat(after.getOrDefault(key, BigDecimal.ZERO)
                            .subtract(before.getOrDefault(key, BigDecimal.ZERO)))
                    .as("%s: only FINISHED contributes; CANCELLED/CREATED/RETURNED/LOST contribute zero", key)
                    .isEqualByComparingTo(expectedDelta.getOrDefault(key, BigDecimal.ZERO));
        }
        softly.assertAll();
    }

    /** Read the four side-by-side export tables by their semantic headers, including totals. */
    public static Map<String, BigDecimal> excel(byte[] bytes) {
        try (XSSFWorkbook workbook = new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            assertThat(workbook.getNumberOfSheets()).isEqualTo(1);
            Sheet sheet = workbook.getSheet("Звіт по БЧ");
            assertThat(sheet).as("Boss report worksheet").isNotNull();
            DataFormatter formatter = new DataFormatter();
            FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
            Map<String, BigDecimal> result = new LinkedHashMap<>();
            Map<String, String> tables = Map.of("Підрозділ", "unit", "Група підрозділу", "group",
                    "Тип БЧ", "kind", "Тип виробів", "misc");
            Row headers = sheet.getRow(1);
            assertThat(headers).isNotNull();
            Set<String> found = new HashSet<>();
            for (Cell header : headers) {
                String table = tables.get(formatter.formatCellValue(header));
                if (table == null) continue;
                assertThat(found.add(table)).as("Unique Excel section %s", table).isTrue();
                int column = header.getColumnIndex();
                for (int r = 2; r <= sheet.getLastRowNum(); r++) {
                    Row row = sheet.getRow(r);
                    if (row == null) continue;
                    String label = formatter.formatCellValue(row.getCell(column)).trim();
                    if (label.isEmpty()) continue;
                    Cell value = row.getCell(column + 1);
                    assertThat(value).as("%s/%s numeric cell", table, label).isNotNull();
                    CellValue evaluated = evaluator.evaluate(value);
                    assertThat(evaluated.getCellType()).as("%s/%s", table, label).isEqualTo(CellType.NUMERIC);
                    String key = table + "/" + label;
                    assertThat(result).doesNotContainKey(key);
                    result.put(key, new BigDecimal(NumberToTextConverter.toText(evaluated.getNumberValue())));
                }
            }
            assertThat(found).containsExactlyInAnyOrder("unit", "group", "kind", "misc");
            return result;
        } catch (IOException e) {
            throw new IllegalArgumentException("Boss report must be a readable XLSX", e);
        }
    }
}
