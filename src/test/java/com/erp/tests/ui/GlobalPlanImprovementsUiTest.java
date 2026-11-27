package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.GlobalPlanImprovementsFixture;
import com.erp.models.response.GlobalPlanResponse;
import com.erp.pages.PlanExecutionPage;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production Planning")
@Feature("Глобальні плани — покращення")
public class GlobalPlanImprovementsUiTest extends BaseUITest {
    private static final ObjectMapper JSON = new ObjectMapper();
    private GlobalPlanImprovementsFixture fixture;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new GlobalPlanImprovementsFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN.getUsername(), fixture.getStorageId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() { if (fixture != null) fixture.cleanup(); }

    @Test
    @TestCaseId("TC-GP-PREV-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Реальний GET analytics/plan/rows у /view: майбутній жовтневий план показує останній "
            + "завершений місяць відносно дати перегляду. На 28.10.2026 це вересень 2026, "
            + "а не майбутній вересень року плану. Уточнення користувача від 28.10.2026.")
    public void futureOctoberPlanUsesLatestCompletedMonth() throws Exception { assertLatestCompletedMonth(10); }

    @Test
    @TestCaseId("TC-GP-PREV-UI-002")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Майбутній січневий план також показує останній завершений фактичний місяць "
            + "відносно дати перегляду. На 28.10.2026 це вересень 2026, а не майбутній грудень 2027. "
            + "Реальні UI та API без моків; уточнення користувача від 28.10.2026.")
    public void futureJanuaryPlanUsesLatestCompletedMonth() throws Exception { assertLatestCompletedMonth(1); }

    private void assertLatestCompletedMonth(int month) throws Exception {
        YearMonth viewingMonth = YearMonth.now(ZoneId.of("Europe/Kyiv"));
        YearMonth previous = viewingMonth.minusMonths(1);
        GlobalPlanResponse plan = fixture.createGlobalPlan(month);
        assertThat(YearMonth.of(plan.getYear(), plan.getMonth())).isAfter(viewingMonth);
        Response rows = page.waitForResponse(r -> r.url().contains("/analytics/plan/rows")
                && "GET".equals(r.request().method()), () -> page.navigate(ConfigProvider.getBaseUrl()
                + "/global-plans/" + plan.getId() + "/view"));
        assertThat(rows.status()).isEqualTo(200);
        Locator output = page.getByTestId("global-plan-output-row-" + fixture.getA().getId());
        output.waitFor();
        page.getByText("Аналітика за період:", new Page.GetByTextOptions().setExact(true)).waitFor();
        // Wait for the analytics result to replace skeletons before taking evidence.
        page.waitForCondition(() -> output.getByText("Вироблено", new Locator.GetByTextOptions().setExact(true)).count() == 1);
        attachScreenshot("TC-GP-PREV-UI-00" + (month == 10 ? "1" : "2") + " — перегляд плану й аналітика");
        Allure.addAttachment("Період плану та фактичний analytics request", "text/plain",
                "plan=" + plan.getMonth() + "/" + plan.getYear() + "\nviewingMonth=" + viewingMonth
                        + "\nexpectedPeriod=" + previous + "\n" + rows.url() + "\n" + rows.text());
        Map<String, String> query = query(rows.url());
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(query.get("fromDate")).as("Початок останнього завершеного місяця на дату перегляду")
                .isEqualTo(previous.atDay(1).toString());
        softly.assertThat(query.get("toDate")).as("Кінець останнього завершеного місяця на дату перегляду")
                .isEqualTo(previous.atEndOfMonth().toString());
        List<String> ids = Arrays.stream(query.getOrDefault("resourceIds", "").split(",")).toList();
        softly.assertThat(ids).containsExactly(fixture.getA().getId().toString());
        JsonNode body = JSON.readTree(rows.text());
        JsonNode metric = null;
        for (JsonNode row : body.path("content")) {
            if (row.path("resourceId").asLong() == fixture.getA().getId()) metric = row;
        }
        String[] labels = {"Вироблено", "Відвантажено", "Використано"};
        String[] fields = {"produced", "relocated", "used"};
        for (int i = 0; i < labels.length; i++) {
            double amount = metric == null ? 0 : metric.path(fields[i]).asDouble();
            String expected = amount == 0 ? "—" : String.valueOf(amount).replaceAll("\\.0$", "").replace('.', ',');
            Locator tile = output.getByText(labels[i], new Locator.GetByTextOptions().setExact(true)).locator("..");
            softly.assertThat(tile.locator("p").last().innerText().trim()).as(labels[i]).isEqualTo(expected);
        }
        softly.assertAll();
    }

    @Test
    @TestCaseId("TC-PLN-SELECT-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Без моків: чекбокс A у Виконанні → Потрібні ресурси для обраних → додати B "
            + "у мультивиборі → скинути вибір. Потреби shared=20→32→46; onlyB=20 тільки з B; "
            + "перевірка resourceIds у фактичному POST та незмінності сусіднього плану.")
    public void userSelectsOneThenMultipleProductsAndResetsCalculation() throws Exception {
        PlanExecutionPage execution = new PlanExecutionPage(page).open();
        Response one = page.waitForResponse(this::neededResponse,
                () -> page.getByTestId("plan-execution-row-" + fixture.getA().getId() + "-select").click());
        assertSelected(one, Set.of(fixture.getA().getId()));
        page.getByTestId("plan-execution-selection-open-needed").click();
        page.waitForCondition(() -> execution.isNeededRowVisible(fixture.getShared().getName())
                && execution.getNeededAmount(fixture.getShared().getName()) == 20);
        assertThat(execution.isNeededRowVisible(fixture.getOnlyB().getName())).isFalse();
        attachScreenshot("TC-PLN-SELECT-UI-001 — лише A: 20");

        Locator input = page.getByTestId("plan-needed-products").getByRole(AriaRole.COMBOBOX);
        input.fill(fixture.getB().getName());
        Response multiple = page.waitForResponse(this::neededResponse, () -> page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName(fixture.getB().getName()).setExact(true)).click());
        page.getByText("Продукція плану", new Page.GetByTextOptions().setExact(true)).click();
        assertSelected(multiple, Set.of(fixture.getA().getId(), fixture.getB().getId()));
        page.waitForCondition(() -> execution.getNeededAmount(fixture.getShared().getName()) == 32);
        assertThat(execution.getNeededAmount(fixture.getOnlyB().getName())).isEqualTo(20);
        attachScreenshot("TC-PLN-SELECT-UI-001 — A+B: 32 та 20");
        page.getByTestId("plan-needed-products-clear").click();
        page.waitForCondition(() -> execution.getNeededAmount(fixture.getShared().getName()) == 46);
        assertThat(execution.getNeededAmount(fixture.getOnlyB().getName())).isEqualTo(20);
        assertThat(page.getByTestId("plan-needed-products-clear").count()).isZero();
        attachScreenshot("TC-PLN-SELECT-UI-001 — весь план: 46 та 20");
        fixture.assertUnchanged();
    }

    private boolean neededResponse(Response r) {
        return r.url().contains("/statistics/needed-resources") && "POST".equals(r.request().method());
    }

    private void assertSelected(Response response, Set<Long> expected) throws Exception {
        assertThat(response.status()).isEqualTo(200);
        JsonNode body = JSON.readTree(response.request().postData());
        Set<Long> actual = new HashSet<>();
        body.path("resourceIds").forEach(id -> actual.add(id.asLong()));
        assertThat(actual).isEqualTo(expected);
        assertThat(query(response.url()).get("storageId")).isEqualTo(fixture.getStorageId().toString());
        Allure.addAttachment("Фактичний POST needed-resources", "application/json", response.request().postData()
                + "\n" + response.text());
    }

    private static Map<String, String> query(String url) {
        Map<String, String> result = new LinkedHashMap<>();
        for (String part : URI.create(url).getRawQuery().split("&")) {
            String[] pair = part.split("=", 2);
            String key = URLDecoder.decode(pair[0], StandardCharsets.UTF_8).replace("[]", "");
            String value = pair.length == 2 ? URLDecoder.decode(pair[1], StandardCharsets.UTF_8) : "";
            result.merge(key, value, (a, b) -> a + "," + b);
        }
        return result;
    }
}
