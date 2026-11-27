package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.PlanAnalyticsPage;
import com.erp.pages.components.DateRangePickerComponent;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.assertions.PlanAnalyticsUsageAssertions;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Analytics")
@Feature("Plan analytics usage split")
public class PlanAnalyticsUsageSplitUiTest extends BaseUITest {
    private static final ObjectMapper JSON = new ObjectMapper();

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        browserContext.addInitScript("localStorage.setItem('selectedStorageId','" + ConfigProvider.getPrimaryTestLocationId() + "');");
    }

    @Test
    @TestCaseId("TC-PLAN-ANL-SPLIT-UI-001")
    @Description("No mocked rows. Sidebar navigation, 3 months and both new sort headers through real UI. "
            + "Exact seven totals and table cells against each actual backend response, including zeros.")
    public void livePageShowsSplitAndRefreshesAfterUserActions() throws Exception {
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        var sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        var initial = page.waitForResponse(this::isRows, () -> sidebar.openCollapsibleItem(
                AppSidebarPage.GROUP_ANALYTICS, AppSidebarPage.NAV_PLAN_ANALYTICS));
        var analytics = new PlanAnalyticsPage(page).waitForLoaded();
        assertResponse(analytics, initial, "month");
        var quarter = page.waitForResponse(this::isRows, () -> analytics.periodPicker()
                .clickPreset(DateRangePickerComponent.PRESET_3_MONTHS));
        assertResponse(analytics, quarter, "three-months");
        for (String label : List.of("Використано ПМ", "Використано СБС")) {
            var sorted = page.waitForResponse(this::isRows, () -> page.locator("thead").getByRole(AriaRole.BUTTON,
                    new com.microsoft.playwright.Locator.GetByRoleOptions().setName(label).setExact(true)).click());
            assertThat(sorted.url()).contains(label.endsWith("ПМ") ? "usedPm" : "usedSbs");
            assertResponse(analytics, sorted, label);
        }
    }

    @Test
    @TestCaseId("TC-PLAN-ANL-SPLIT-UI-002")
    @Description("Controlled rows only for presentation boundaries. Select a real resource using UI, "
            + "then change periods to receive both-zero, PM-only, SBS-only and fractional values. No ERP writes.")
    public void controlledUsageValuesRenderWithoutMixing() throws Exception {
        var resource = new ResourceFixture(testContext, apiExecutor).getPage(UserRole.ADMIN, true, null).getFirst();
        AtomicReference<String> body = new AtomicReference<>();
        page.route("**/api/v1/analytics/plan/rows**", route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(200).setContentType("application/json").setBody(body.get())));
        var analytics = new PlanAnalyticsPage(page);
        int index = 0;
        for (var pair : List.of(List.of("0", "0"), List.of("7", "0"), List.of("0", "11"), List.of("1.23456", "2.34567"))) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("resourceId", resource.getId()); row.put("resourceName", resource.getName());
            row.put("resourceCategoryId", resource.getCategory().getId()); row.put("resourceCategoryName", resource.getCategory().getName());
            row.put("unit", resource.getUnit().getName());
            for (String key : PlanAnalyticsUsageAssertions.KEYS) row.put(key, BigDecimal.ZERO);
            row.put("stockTotal", BigDecimal.ONE); // keeps a real-shaped visible row for zero usage
            row.put("usedPm", new BigDecimal(pair.get(0))); row.put("usedSbs", new BigDecimal(pair.get(1)));
            row.put("used", new BigDecimal(pair.get(0)).add(new BigDecimal(pair.get(1))));
            Map<String, Object> total = new LinkedHashMap<>(); total.put("unit", row.get("unit"));
            for (String key : PlanAnalyticsUsageAssertions.KEYS) total.put(key, row.get(key));
            body.set(JSON.writeValueAsString(Map.of("content", List.of(row), "totals", List.of(total),
                    "page", Map.of("size", 20, "number", 0, "totalElements", 1, "totalPages", 1))));
            if (index++ == 0) analytics.open().clearCategories().selectResourceByName(resource.getName());
            else page.waitForResponse(this::isRows, analytics::previousPeriod);
            assertBody(analytics, JSON.readTree(body.get()), "controlled-" + index);
        }
    }

    private boolean isRows(Response response) { return response.url().contains("/api/v1/analytics/plan/rows"); }

    private void assertResponse(PlanAnalyticsPage analytics, Response response, String label) throws Exception {
        assertThat(response.status()).as(response.url()).isEqualTo(200);
        Allure.addAttachment("rows " + label, "application/json", response.text());
        assertBody(analytics, JSON.readTree(response.text()), label);
    }

    @Step("Звірити сім підсумків і кожну клітинку екрана: {label}")
    private void assertBody(PlanAnalyticsPage analytics, JsonNode body, String label) {
        page.waitForCondition(() -> analytics.hasTotals() && analytics.hasColumnHeaders()
                && analytics.dataRowCount() == body.path("content").size());
        // Wait for the response to reach React, including same-size sorted tables.
        page.waitForCondition(() -> {
            try { assertValues(analytics, body); return true; } catch (AssertionError | RuntimeException e) { return false; }
        });
        analytics.attachScreenshot("TC-PLAN-ANL-SPLIT-UI — " + label);
        var headers = page.locator("thead th, thead td").allInnerTexts().stream().map(String::trim).filter(s -> !s.isEmpty()).toList();
        assertThat(headers).containsExactlyElementsOf(PlanAnalyticsPage.COLUMN_HEADERS);
        assertThat(analytics.totalValues("Використано (всього)")).isNotEmpty();
        assertValues(analytics, body);
    }

    private void assertValues(PlanAnalyticsPage analytics, JsonNode body) {
        var shown = analytics.dataRowCells();
        assertThat(shown).hasSize(body.path("content").size());
        for (int i = 0; i < shown.size(); i++) {
            var row = body.path("content").get(i); var cells = shown.get(i);
            assertThat(cells).hasSize(11);
            assertThat(clean(cells.get(1))).isEqualTo(clean(row.path("resourceName").asText()));
            for (int metric = 0; metric < PlanAnalyticsUsageAssertions.KEYS.size(); metric++) {
                var value = row.get(PlanAnalyticsUsageAssertions.KEYS.get(metric));
                assertThat(value).isNotNull(); assertThat(value.isNumber()).isTrue();
                assertThat(clean(cells.get(metric + 4))).isEqualTo(formatted(value.decimalValue()));
            }
        }
        for (int metric = 0; metric < PlanAnalyticsUsageAssertions.KEYS.size(); metric++) {
            String key = PlanAnalyticsUsageAssertions.KEYS.get(metric);
            List<String> expected = new ArrayList<>();
            for (var total : body.path("totals")) {
                var value = total.get(key); assertThat(value).as(key).isNotNull(); assertThat(value.isNumber()).isTrue();
                if (value.decimalValue().signum() != 0) expected.add(formatted(value.decimalValue()) + clean(total.path("unit").asText("")));
            }
            if (expected.isEmpty()) expected.add("—");
            assertThat(analytics.totalValues(PlanAnalyticsPage.TOTAL_LABELS.get(metric)).stream().map(PlanAnalyticsUsageSplitUiTest::clean).toList())
                    .containsExactlyInAnyOrderElementsOf(expected);
        }
    }

    private static String formatted(BigDecimal value) {
        return value.signum() == 0 ? "—" : value.setScale(5, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
    }
    private static String clean(String value) { return value.replaceAll("[\\p{Z}\\s]", "").replace(',', '.'); }
}
