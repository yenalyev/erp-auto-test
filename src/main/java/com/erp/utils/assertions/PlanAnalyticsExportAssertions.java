package com.erp.utils.assertions;

import com.erp.utils.helpers.XlsxWorkbookReader;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/** Compares native XLSX cells with the complete /analytics/plan/rows selection. */
public final class PlanAnalyticsExportAssertions {
    public static final List<String> KEYS = PlanAnalyticsUsageAssertions.KEYS;
    public static final List<String> LABELS = List.of("Вироблено", "Відвантажено", "Використано (всього)",
            "Використано ПМ", "Використано СБС",
            "Залишок усього", "Залишок (Цукрарня)");
    public static final List<String> HEADERS = List.of("Ресурс", "Категорія", "Од.", "Вироблено",
            "Відвантажено", "Використано", "Використано ПМ", "Використано СБС", "Залишок усього", "Залишок (Цукрарня)");

    private PlanAnalyticsExportAssertions() { }

    public record UsageAudit(List<Map<String,Object>> rows,List<Map<String,Object>> totals) { }

    /** Primary-source audit: catalog contains all resource IDs/labels and raw usage, not API values.
     * Only nonzero primary usage is mandatory in the export; unrelated zero-usage stock activity
     * may change the visible catalog. Existing assertMatches still verifies all seven metrics. */
    public static UsageAudit assertUsageMatches(byte[] bytes,List<Map<String,Object>> catalog) throws Exception {
        assertThat(XlsxWorkbookReader.sheetNames(bytes)).containsExactly("Підсумки","Ресурси");
        assertThat(XlsxWorkbookReader.hiddenSheetNames(bytes)).isEmpty();
        var sheets=XlsxWorkbookReader.sheets(bytes);
        assertThat(sheets.get("Ресурси").getFirst()).containsExactlyElementsOf(HEADERS);
        Set<Long> consumed=new HashSet<>();Map<Long,Map<String,Object>> unique=new LinkedHashMap<>();
        catalog.forEach(r->unique.put(((Number)r.get("resourceId")).longValue(),r));
        Map<String,Map<String,BigDecimal>> expectedTotals=new LinkedHashMap<>();
        for(var row:unique.values())for(String key:List.of("used","usedPm","usedSbs"))
            expectedTotals.computeIfAbsent(text(row.get("unit")),ignored->new LinkedHashMap<>())
                    .merge(key,new BigDecimal(row.get(key).toString()),BigDecimal::add);
        List<Map<String,Object>> actualRows=new ArrayList<>(),actualTotals=new ArrayList<>();
        try(var workbook=new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            var resources=workbook.getSheet("Ресурси");
            for(int i=1;i<=resources.getLastRowNum();i++) {
                var shown=sheets.get("Ресурси").get(i);assertThat(shown).hasSize(HEADERS.size());
                String name=shown.get(0),category=shown.get(1),unit=shown.get(2);
                Map<String,BigDecimal> usage=new LinkedHashMap<>();
                usage.put("used",number(resources.getRow(i).getCell(5),name+"/used"));
                usage.put("usedPm",number(resources.getRow(i).getCell(6),name+"/usedPm"));
                usage.put("usedSbs",number(resources.getRow(i).getCell(7),name+"/usedSbs"));
                var match=catalog.stream().filter(r->!consumed.contains(((Number)r.get("resourceId")).longValue()))
                        .filter(r->text(r.get("resourceName")).equals(name)&&text(r.get("resourceCategoryName")).equals(category)&&text(r.get("unit")).equals(unit))
                        .filter(r->usage.entrySet().stream().allMatch(e->e.getValue().compareTo(new BigDecimal(r.get(e.getKey()).toString()))==0)).findFirst();
                assertThat(match).as("Excel row matches raw FAITA usage and catalog: %s/%s/%s",name,category,unit).isPresent();
                long id=((Number)match.orElseThrow().get("resourceId")).longValue();consumed.add(id);
                Map<String,Object> audit=new LinkedHashMap<>();audit.put("resourceId",id);audit.put("unit",unit);audit.putAll(usage);actualRows.add(audit);
            }
            for(var e:unique.entrySet())if(new BigDecimal(e.getValue().get("usedPm").toString()).signum()!=0||new BigDecimal(e.getValue().get("usedSbs").toString()).signum()!=0)
                assertThat(consumed).as("Every nonzero primary-usage resource is exported: "+e.getKey()).contains(e.getKey());
            var summary=sheets.get("Підсумки");assertThat(summary).hasSize(KEYS.size()+1);
            assertThat(summary.getFirst().getFirst()).isEqualTo("В загальному");
            var units=summary.getFirst().subList(1,summary.getFirst().size());assertThat(units).doesNotHaveDuplicates();
            for(int metric=0;metric<KEYS.size();metric++)assertThat(summary.get(metric+1).getFirst()).isEqualTo(LABELS.get(metric));
            var totals=workbook.getSheet("Підсумки");
            for(int col=1;col<=units.size();col++) {
                String unit=units.get(col-1);var expected=expectedTotals.getOrDefault(unit,Map.of());Map<String,Object> audit=new LinkedHashMap<>();audit.put("unit",unit);
                for(String key:List.of("used","usedPm","usedSbs")) {
                    var value=number(totals.getRow(KEYS.indexOf(key)+1).getCell(col),unit+"/"+key);
                    assertThat(value).as("Raw FAITA total %s/%s",unit,key).isEqualByComparingTo(expected.getOrDefault(key,BigDecimal.ZERO));
                    BigDecimal rowSum=actualRows.stream().filter(r->unit.equals(r.get("unit"))).map(r->(BigDecimal)r.get(key)).reduce(BigDecimal.ZERO,BigDecimal::add);
                    assertThat(value).as("Excel rows sum %s/%s",unit,key).isEqualByComparingTo(rowSum);audit.put(key,value);
                }
                actualTotals.add(audit);
            }
            for(var row:actualRows)assertThat(units).as("Summary includes each exported resource unit").contains(row.get("unit").toString());
            expectedTotals.forEach((unit,v)->{if(v.values().stream().anyMatch(n->n.signum()!=0))assertThat(units).as("Summary includes every primary-usage unit").contains(unit);});
        }
        return new UsageAudit(actualRows,actualTotals);
    }

    public static void assertMatches(byte[] bytes, List<Map<String, Object>> rows,
                                     List<Map<String, Object>> totals) throws Exception {
        assertThat(XlsxWorkbookReader.sheetNames(bytes)).containsExactly("Підсумки", "Ресурси");
        assertThat(XlsxWorkbookReader.hiddenSheetNames(bytes)).isEmpty();
        var sheets = XlsxWorkbookReader.sheets(bytes);
        var resources = sheets.get("Ресурси");
        assertThat(resources.getFirst()).containsExactlyElementsOf(HEADERS);
        assertThat(resources.size() - 1).as("Кількість ресурсів у файлі дорівнює повній відфільтрованій вибірці")
                .isEqualTo(rows.size());
        assertThat(resources.subList(1, resources.size())).extracting(row -> row.getFirst())
                .containsExactlyInAnyOrderElementsOf(rows.stream().map(row -> text(row.get("resourceName"))).toList());
        var summary = sheets.get("Підсумки");
        assertThat(summary).hasSize(KEYS.size() + 1);
        assertThat(summary.getFirst().getFirst()).isEqualTo("В загальному");
        assertThat(summary.getFirst().subList(1, summary.getFirst().size()))
                .containsExactlyInAnyOrderElementsOf(totals.stream().map(total -> text(total.get("unit"))).toList());
        try (var workbook = new XSSFWorkbook(new ByteArrayInputStream(bytes))) {
            var resourceSheet = workbook.getSheet("Ресурси");
            List<List<Object>> actualRows = new ArrayList<>();
            for (int index = 1; index < resources.size(); index++) {
                var shown = resources.get(index);
                assertThat(shown).hasSize(HEADERS.size());
                List<Object> values = new ArrayList<>(shown.subList(0, 3));
                for (int metric = 0; metric < KEYS.size(); metric++) {
                    values.add(number(resourceSheet.getRow(index).getCell(metric + 3),
                            shown.getFirst() + "/" + KEYS.get(metric)).stripTrailingZeros());
                }
                actualRows.add(values);
            }
            List<List<Object>> expectedRows = rows.stream().map(row -> {
                List<Object> values = new ArrayList<>(List.of(text(row.get("resourceName")),
                        text(row.get("resourceCategoryName")), text(row.get("unit"))));
                for (String key : KEYS) values.add(new BigDecimal(row.get(key).toString()).stripTrailingZeros());
                return values;
            }).toList();
            assertThat(actualRows).as("Кожен ресурс і всі п'ять показників; порядок довільний, кратність збережена")
                    .containsExactlyInAnyOrderElementsOf(expectedRows);
            var totalSheet = workbook.getSheet("Підсумки");
            for (int metric = 0; metric < KEYS.size(); metric++) {
                assertThat(summary.get(metric + 1).getFirst()).isEqualTo(LABELS.get(metric));
                assertThat(summary.get(metric + 1)).hasSize(totals.size() + 1);
                for (var total : totals) {
                    int column = summary.getFirst().indexOf(text(total.get("unit")));
                    assertNumber(totalSheet.getRow(metric + 1).getCell(column), total.get(KEYS.get(metric)),
                            "Підсумки/" + total.get("unit") + "/" + KEYS.get(metric));
                }
            }
        }
    }

    private static void assertNumber(Cell cell, Object expected, String label) {
        assertThat(number(cell, label)).as(label).isEqualByComparingTo(new BigDecimal(expected.toString()));
    }

    private static BigDecimal number(Cell cell, String label) {
        assertThat(cell).as(label).isNotNull();
        assertThat(cell.getCellType()).as(label + " — числова комірка").isEqualTo(CellType.NUMERIC);
        return BigDecimal.valueOf(cell.getNumericCellValue());
    }

    private static String text(Object value) { return value == null ? "" : value.toString().trim(); }
}
