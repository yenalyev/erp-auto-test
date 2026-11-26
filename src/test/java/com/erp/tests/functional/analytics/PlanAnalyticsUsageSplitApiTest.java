package com.erp.tests.functional.analytics;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.PlanAnalyticsRowsSnapshot;
import com.erp.utils.assertions.PlanAnalyticsUsageAssertions;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import static com.erp.utils.assertions.PlanAnalyticsUsageAssertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Analytics")
@Feature("Plan analytics usage split")
public class PlanAnalyticsUsageSplitApiTest extends BaseFunctionalTest {
    private Map<String, Object> selection;
    private PlanAnalyticsRowsSnapshot baseline;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void readCatalogSelection() {
        var categories = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, UserRole.ADMIN);
        assertThat(categories.statusCode()).isEqualTo(200);
        List<Long> ids = categories.jsonPath().getList("id", Long.class);
        assertThat(ids).isNotEmpty();
        var month = YearMonth.from(LocalDate.now(ZoneId.of("Europe/Kyiv"))).minusMonths(1);
        selection = new LinkedHashMap<>(Map.of("categoryIds", ids, "fromDate", month.atDay(1).toString(),
                "toDate", month.atEndOfMonth().toString(), "sort", "resourceName,asc"));
        baseline = load(selection, 100);
        assertThat(baseline.rows()).as("Reference catalog with analytics activity").isNotEmpty();
    }

    @Test
    @TestCaseId("TC-PLAN-ANL-SPLIT-API-001")
    @Description("GET rows with all categoryIds and previous full month; all pages and per-unit totals. "
            + "Read-only real ERP. Validates fields before checking nonzero data prerequisites. "
            + "Source FAITA classification itself requires an independent source oracle.")
    public void allRowsAndUnitTotalsSplitUsage() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.PLAN_ANALYTIC_ROWS_GET, UserRole.ADMIN, selection);
        assertThat(response.statusCode()).isEqualTo(200);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.PLAN_ANALYTIC_ROWS_GET);
        totals(baseline);
        for (String key : List.of("usedPm", "usedSbs")) {
            if (baseline.rows().stream().noneMatch(r -> number(r, key).signum() > 0))
                throw new SkipException("Missing imported positive " + key + " data; numeric/sum contract checked, positive source coverage blocked");
        }
        Allure.addAttachment("Usage coverage", "text/plain", "rows=" + baseline.rows().size()
                + ", units=" + baseline.totals().size() + ", PM and SBS positive");
    }

    @Test
    @TestCaseId("TC-PLAN-ANL-SPLIT-API-002")
    @Description("Select one active row, retain its category and period; no sibling IDs. "
            + "Sort usedPm/usedSbs ASC and DESC with page size 1, compare usage and per-unit totals.")
    public void selectionPaginationAndSortingPreserveSplit() {
        var expected = baseline.rows().stream().max(Comparator.comparing(r -> number(r, "used"))).orElseThrow();
        var one = new LinkedHashMap<>(selection);
        one.put("resourceIds", List.of(expected.get("resourceId")));
        var filtered = load(one, 7);
        assertThat(usageProjection(filtered.rows())).containsExactlyElementsOf(usageProjection(List.of(expected)));
        totals(filtered);
        var sampleIds = java.util.stream.Stream.concat(
                baseline.rows().stream().sorted(Comparator.comparing(r -> number(r, "usedPm"), Comparator.reverseOrder())).limit(2),
                java.util.stream.Stream.concat(
                        baseline.rows().stream().sorted(Comparator.comparing(r -> number(r, "usedSbs"), Comparator.reverseOrder())).limit(2),
                        baseline.rows().stream().min(Comparator.comparing(r -> number(r, "used"))).stream()))
                .map(r -> r.get("resourceId")).distinct().toList();
        var sampleParams = new LinkedHashMap<>(selection);
        sampleParams.put("resourceIds", sampleIds);
        var sample = load(sampleParams, 100);
        assertThat(sample.rows()).hasSizeGreaterThan(1);
        totals(sample);
        for (String key : List.of("usedPm", "usedSbs")) for (String direction : List.of("asc", "desc")) {
            var params = new LinkedHashMap<>(sampleParams);
            params.put("sort", List.of(key + "," + direction, "resourceName,asc"));
            var sorted = load(params, 1);
            assertThat(usageProjection(sorted.rows())).containsExactlyInAnyOrderElementsOf(usageProjection(sample.rows()));
            assertThat(usageProjection(sorted.totals())).containsExactlyInAnyOrderElementsOf(usageProjection(sample.totals()));
            Comparator<BigDecimal> order = direction.equals("asc") ? Comparator.naturalOrder() : Comparator.reverseOrder();
            assertThat(sorted.rows().stream().map(r -> number(r, key)).toList()).as(key + " " + direction).isSortedAccordingTo(order);
        }
        // Re-read the same unfiltered selection: narrowing the report must not change neighbors.
        assertThat(usageProjection(load(selection, 100).rows())).containsExactlyElementsOf(usageProjection(baseline.rows()));
    }

    @Test
    @TestCaseId("TC-PLAN-ANL-SPLIT-API-003")
    @Description("Same category selection for month/3 months; future dates must have zero usage. "
            + "No selection and unknown supplier yield no phantom rows/totals; anonymous cannot read the new fields.")
    public void periodZeroUsageEmptySelectionAndAnonymousAccess() {
        var quarterParams = new LinkedHashMap<>(selection);
        quarterParams.put("fromDate", LocalDate.parse(selection.get("fromDate").toString()).minusMonths(2).toString());
        var quarter = load(quarterParams, 100);
        totals(quarter);
        for (var month : baseline.rows()) {
            var longer = quarter.rows().stream().filter(r -> r.get("resourceId").equals(month.get("resourceId"))).findFirst().orElseThrow();
            for (String key : List.of("used", "usedPm", "usedSbs")) assertThat(number(longer, key)).as(key)
                    .isGreaterThanOrEqualTo(number(month, key));
        }
        var future = new LinkedHashMap<>(selection);
        future.put("fromDate", "2090-01-01"); future.put("toDate", "2090-01-31");
        var zero = load(future, 100);
        assertThat(zero.rows()).as("Stock keeps rows visible even without future usage").isNotEmpty();
        totals(zero);
        for (var row : zero.rows()) for (String key : List.of("used", "usedPm", "usedSbs")) assertThat(number(row, key)).isZero();
        var empty = new LinkedHashMap<>(selection); empty.remove("categoryIds");
        assertEmpty(load(empty, 20));
        empty.putAll(selection); empty.put("supplier", "autotest-missing-supplier-" + System.nanoTime());
        assertEmpty(load(empty, 20));
        var anonymous = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.PLAN_ANALYTIC_ROWS_GET, UserRole.ANONYMOUS, selection);
        assertThat(anonymous.statusCode()).isIn(401, 403);
    }

    private void assertEmpty(PlanAnalyticsRowsSnapshot snapshot) {
        assertThat(snapshot.rows()).isEmpty(); assertThat(snapshot.totals()).isEmpty();
    }

    @Step("Завантажити повну вибірку аналітики, розмір сторінки {size}")
    private PlanAnalyticsRowsSnapshot load(Map<String, Object> params, int size) {
        var probe = new LinkedHashMap<>(params); probe.put("size", size);
        Response response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.PLAN_ANALYTIC_ROWS_GET, UserRole.ADMIN, probe);
        assertThat(response.statusCode()).isEqualTo(200);
        return PlanAnalyticsRowsSnapshot.load(apiExecutor, params, size);
    }
}
