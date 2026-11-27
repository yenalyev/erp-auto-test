package com.erp.utils.assertions;

import com.erp.utils.helpers.PlanAnalyticsRowsSnapshot;
import io.qameta.allure.Step;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

/** Checks the public usage contract, without deriving expected splits from each other. */
public final class PlanAnalyticsUsageAssertions {
    public static final List<String> KEYS = List.of("produced", "relocated", "used", "usedPm", "usedSbs", "stockTotal", "stockInRoot");
    public static final List<String> USAGE_KEYS = List.of("used", "usedPm", "usedSbs");
    private PlanAnalyticsUsageAssertions() { }

    public static BigDecimal number(Map<String, Object> row, String key) {
        assertThat(row.get(key)).as("%s must be a JSON number: %s", key, row).isInstanceOf(Number.class);
        return new BigDecimal(row.get(key).toString());
    }

    @Step("Перевірити числові складові використання та їх суму")
    public static void split(Map<String, Object> row) {
        for (String key : KEYS) assertThat(number(row, key)).as(key).isGreaterThanOrEqualTo(BigDecimal.ZERO);
        assertThat(number(row, "used")).as("used = usedPm + usedSbs for %s", row.get("resourceId"))
                .isEqualByComparingTo(number(row, "usedPm").add(number(row, "usedSbs")));
    }

    @Step("Звірити підсумки зі всіма рядками окремо за одиницею")
    public static void totals(PlanAnalyticsRowsSnapshot snapshot) {
        Map<Object, Map<String, BigDecimal>> sums = new LinkedHashMap<>();
        for (var row : snapshot.rows()) {
            split(row);
            var unit = sums.computeIfAbsent(row.get("unit"), ignored -> new LinkedHashMap<>());
            for (String key : USAGE_KEYS) unit.merge(key, number(row, key), BigDecimal::add);
        }
        assertThat(snapshot.totals()).hasSize(sums.size());
        assertThat(snapshot.totals()).extracting(t -> t.get("unit")).doesNotHaveDuplicates();
        for (var total : snapshot.totals()) {
            split(total);
            assertThat(sums).containsKey(total.get("unit"));
            for (String key : USAGE_KEYS) assertThat(number(total, key)).as("totals[%s].%s", total.get("unit"), key)
                    .isEqualByComparingTo(sums.get(total.get("unit")).get(key));
        }
    }

    /** Usage is historical; unrelated live stock/production changes are outside this assertion. */
    public static List<Map<String, Object>> usageProjection(List<Map<String, Object>> rows) {
        return rows.stream().map(row -> {
            Map<String, Object> projected = new LinkedHashMap<>();
            if (row.containsKey("resourceId")) projected.put("resourceId", row.get("resourceId"));
            projected.put("unit", row.get("unit"));
            for (String key : USAGE_KEYS) projected.put(key, number(row, key).stripTrailingZeros());
            return projected;
        }).toList();
    }
}
