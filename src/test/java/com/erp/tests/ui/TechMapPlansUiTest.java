package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.response.GlobalPlanResponse;
import com.erp.models.response.PlanResponse;
import com.erp.pages.GlobalPlanWizardPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@Feature("CPMA-568 — глобальні та виробничі плани")
public class TechMapPlansUiTest extends BaseUITest {
    private TechMapMultiOutputFixture data;
    private String globalDescription;

    @BeforeMethod(alwaysRun = true)
    public void setUpOwnMap() {
        globalDescription = null;
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
        data.ensureSource();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnPlans() {
        if (data == null) return;
        try {
            if (globalDescription != null) {
                for (var global : globalPlans().stream().filter(p -> globalDescription.equals(p.getDescription())).toList()) {
                    var deleted = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_DELETE, UserRole.ADMIN, null, global.getId());
                    assertThat(deleted.statusCode()).as(deleted.asString()).isIn(200, 204);
                    assertThat(apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID, UserRole.ADMIN, null,
                            global.getId()).statusCode()).isEqualTo(404);
                }
            }
            if (data.location != null) {
                long storage = data.location.getId();
                for (var plan : data.maps.getLocationPlans(storage)) {
                    assertThat(plan.getOutput()).extracting(row -> row.getResource().getId())
                            .isNotEmpty().containsOnly(data.first.getId(), data.second.getId());
                    data.maps.deleteLocationPlan(plan.getId());
                }
                assertThat(data.maps.getLocationPlans(storage)).isEmpty();
            }
        } finally {
            data.cleanup();
        }
    }

    @Test @TestCaseId("TC-TM-ADJ-UI-005")
    @Description("/global-plans: вибрати A=6 і B=9, призначити однакову карту, звірити потребу трьох листів і згенерований план локації з двома рядками.")
    public void globalPlanWizardGeneratesBothOutputsFromTheSameMap() {
        injectAllLocationsView(UserRole.ADMIN);
        var periods = globalPlans().stream().map(plan -> YearMonth.of(plan.getYear(), plan.getMonth())).toList();
        var current = YearMonth.now(ZoneId.of("Europe/Kyiv"));
        var period = current.plusMonths(6);
        while (periods.contains(period)) period = period.plusMonths(1);
        assertThat(period.getYear()).isLessThanOrEqualTo(current.getYear() + 1);
        globalDescription = data.marker + " global UI A+B";
        var wizard = new GlobalPlanWizardPage(page).openCreate().fillDescription(globalDescription)
                .selectPeriod(period.getMonthValue(), period.getYear())
                .fillOutputProduct(data.first.getName(), "6").addOutputProductOnCreate(data.second.getName(), "9")
                .submitCreatePlan().waitForDecompositionIdle();
        long id = wizard.extractPlanIdFromUrl();
        for (var output : new String[]{data.first.getName(), data.second.getName()}) {
            wizard.waitForResourceProductionSettled(output)
                    .verifyAssignedTechMap(output, data.location.getName(), data.source.getName());
        }
        wizard.waitForDistributeEnabled().clickDistributeToLocations();
        var needed = wizard.getRequirementAmount(data.raw.getName(), GlobalPlanWizardPage.RequirementSection.RAW_MATERIALS);
        assertThat(new BigDecimal(needed)).isEqualByComparingTo("3");
        wizard.attachScreenshot("Глобальний план A=6 і B=9: три листи у потребі");
        wizard.proceedFromRequirementsTab().generateLocationPlans();
        assertThat(data.maps.getLocationPlans(data.location.getId())).singleElement()
                .satisfies(plan -> assertOutputs(plan, 9.0));
        assertThat(data.maps.getLocationPlans(data.control.getId())).isEmpty();
        var saved = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID, UserRole.ADMIN, null, id);
        assertThat(saved.statusCode()).as(saved.asString()).isEqualTo(200);
        assertThat(saved.as(GlobalPlanResponse.class).getOutput()).extracting(row -> row.getResource().getId(), row -> row.getAmount())
                .containsExactlyInAnyOrder(tuple(data.first.getId(), 6.0), tuple(data.second.getId(), 9.0));
    }

    @Test @TestCaseId("TC-TM-ADJ-UI-006")
    @Description("/plans: створити виробничий план A=6 і B=9, змінити тільки ціль B на 12, перевірити обидва рядки в API й на вкладці виконання.")
    public void productionPlanFormSavesAndEditsBothOutputsIndependently() {
        long storage = data.location.getId();
        injectWorkspaceView(UserRole.ADMIN, storage);
        String base = ConfigProvider.getBaseUrl();
        page.navigate(base + "/plans/create");
        page.locator("form label").filter(new Locator.FilterOptions().setHasText("Опис плану"))
                .locator("xpath=following::input[1]")
                .fill(data.marker + " local UI A+B");
        chooseProduct(0, data.first.getName(), "6");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Додати виріб")).click();
        chooseProduct(1, data.second.getName(), "9");
        var created = page.waitForResponse(r -> r.url().endsWith("/api/v1/plans") && r.request().method().equals("POST"),
                this::savePlan);
        assertThat(created.status()).as(created.text()).isEqualTo(200);
        var stored = data.maps.getLocationPlans(storage);
        assertThat(stored).singleElement().satisfies(plan -> assertOutputs(plan, 9.0));
        long id = stored.getFirst().getId();
        page.waitForURL("**/plans");
        page.navigate(base + "/plans/edit/" + id);
        Locator products = page.getByPlaceholder("Оберіть зі списку...");
        assertThat(products).hasCount(2);
        String secondProduct = data.second.getName().trim() + " (";
        page.waitForCondition(() -> products.all().stream().anyMatch(product -> product.inputValue().startsWith(secondProduct)));
        int secondRow = products.first().inputValue().startsWith(secondProduct) ? 0 : 1;
        assertThat(products.nth(secondRow).inputValue()).startsWith(secondProduct);
        page.getByPlaceholder("Введіть кількість...").nth(secondRow).fill("12");
        var edited = page.waitForResponse(r -> r.url().endsWith("/api/v1/plans/" + id) && r.request().method().equals("PUT"),
                this::savePlan);
        assertThat(edited.status()).as(edited.text()).isEqualTo(200);
        assertThat(data.maps.getLocationPlans(storage)).singleElement().satisfies(plan -> {
            assertThat(plan.getId()).isEqualTo(id);
            assertOutputs(plan, 12.0);
        });
        page.waitForURL("**/plans");
        page.navigate(base + "/plans/" + id);
        assertThat(page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Виконання").setExact(true))).isVisible();
        var rows = page.getByRole(AriaRole.ROW);
        assertThat(rows.filter(new Locator.FilterOptions().setHasText(data.first.getName().trim()))).containsText("6");
        assertThat(rows.filter(new Locator.FilterOptions().setHasText(data.second.getName().trim()))).containsText("12");
        attachScreenshot("Виробничий план: незалежні цілі A=6 і B=12");
        assertThat(data.maps.getLocationPlans(data.control.getId())).isEmpty();
    }

    private void chooseProduct(int index, String product, String amount) {
        var combo = page.getByPlaceholder("Оберіть зі списку...").nth(index);
        combo.click();
        combo.fill(product.trim());
        page.locator("[data-slot='combobox-item']").filter(new Locator.FilterOptions().setHasText(product.trim())).click();
        page.getByPlaceholder("Введіть кількість...").nth(index).fill(amount);
    }

    private void savePlan() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти план").setExact(true)).click();
    }

    private void assertOutputs(PlanResponse plan, double secondAmount) {
        assertThat(plan.getOutput()).extracting(row -> row.getResource().getId(), row -> row.getAmount())
                .containsExactlyInAnyOrder(tuple(data.first.getId(), 6.0), tuple(data.second.getId(), secondAmount));
    }

    private List<GlobalPlanResponse> globalPlans() {
        var result = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_ALL, UserRole.ADMIN);
        assertThat(result.statusCode()).as(result.asString()).isEqualTo(200);
        return DatabaseIntegrityValidator.extractList(result, GlobalPlanResponse.class).stream().filter(Objects::nonNull).toList();
    }
}
