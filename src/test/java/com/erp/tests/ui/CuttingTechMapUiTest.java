package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.PlanningEquipmentFixture;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.TechnologicalMapFormPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Feature;
import io.restassured.builder.ResponseBuilder;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;

import static com.erp.api.endpoints.ApiEndpointDefinition.PLANNING_OPERATION_DELETE;
import static com.erp.api.endpoints.ApiEndpointDefinition.PLANNING_OPERATION_LIST;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@Feature("REQ-MFG-CUTTING")
public class CuttingTechMapUiTest extends BaseUITest {
    private TechMapMultiOutputFixture data;
    private PlanningEquipmentFixture equipment;
    private Long operationId;

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        try {
            if (operationId != null) {
                var deleted = apiExecutor.execute(PLANNING_OPERATION_DELETE, UserRole.ADMIN,
                        null, operationId, data.location.getId());
                assertThat(deleted.statusCode()).as(deleted.asString()).isBetween(200, 299);
                var active = apiExecutor.execute(PLANNING_OPERATION_LIST, UserRole.ADMIN, null, data.location.getId());
                assertThat(active.statusCode()).isEqualTo(200);
                assertThat(active.jsonPath().getList("id", Long.class)).doesNotContain(operationId);
            }
        } finally {
            try {
                if (equipment != null) equipment.cleanup();
            } finally {
                if (data != null) data.cleanup();
                operationId = null;
                equipment = null;
                data = null;
            }
        }
    }

    @Test @TestCaseId("TC-TM-CUT-UI-001")
    public void createsFiltersAndReopensCuttingMap() {
        prepareLocation();

        var list = new TechnologicalMapsListPage(page).openForStorage(data.location.getId());
        String name = data.marker + "-cutting-ui";
        var form = new TechnologicalMapFormPage(page).openCreate()
                .selectType(TechnologicalMapFormPage.TYPE_CUTTING)
                .fillName(name).selectBoundLocation(data.location.getName())
                .selectInputResource(0, data.raw.getName()).fillInputAmount(0, "1")
                .selectOutputResource(0, data.first.getName()).fillOutputAmount(0, "2")
                .clickAddOutputRow().selectOutputResource(1, data.second.getName()).fillOutputAmount(1, "3");
        assertThat(page.getByText("Вхідний ресурс (лист, кг)", new Page.GetByTextOptions().setExact(true))).isVisible();
        assertThat(page.getByTestId("technological-map-input-add")).hasCount(0);
        assertThat(form.isAlternativeGroupsSectionVisible()).isFalse();
        form.attachScreenshot("TC-TM-CUT-UI-001 — один вхід і два виходи");

        var saved = page.waitForResponse(r -> r.request().method().equals("POST")
                && r.url().endsWith("/api/v1/technological-maps"), form::submit);
        var response = new ResponseBuilder().setStatusCode(saved.status()).setContentType("application/json")
                .setBody(saved.text()).build();
        data.trackMap(response);
        assertThat(saved.ok()).as(saved.text()).isTrue();
        long id = response.as(TechnologicalMapResponse.class).getId();
        list.openForStorage(data.location.getId()).filterByName(data.marker);
        page.getByRole(AriaRole.COMBOBOX).filter(new Locator.FilterOptions().setHasText("Виробництво")).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions()
                .setName(TechnologicalMapFormPage.TYPE_CUTTING).setExact(true)).click();
        assertThat(page.getByTestId("technological-map-row-" + id)).containsText(name);
        assertThat(page.getByTestId("technological-map-row-" + id + "-type")).hasText(TechnologicalMapFormPage.TYPE_CUTTING);
        assertThat(page.getByTestId("technological-map-row-" + data.sibling.getId())).hasCount(0);
        list.attachScreenshot("TC-TM-CUT-UI-001 — фільтр карт розкрою");

        var reopened = list.editTechMap(id);
        assertThat(page.getByTestId("technological-map-input-row-0")).containsText(data.raw.getName().trim());
        assertThat(reopened.outputRow(0)).containsText(data.first.getName().trim());
        assertThat(reopened.outputRow(1)).containsText(data.second.getName().trim());
        var persisted = data.maps.getById(UserRole.ADMIN, id, data.location.getId());
        assertThat(persisted.getType()).isEqualTo("CUTTING");
        assertThat(persisted.getOutput()).extracting(r -> r.getResource().getId(), r -> r.getAmount())
                .containsExactlyInAnyOrder(tuple(data.first.getId(), 2.0), tuple(data.second.getId(), 3.0));
    }

    @Test @TestCaseId("TC-TM-CUT-UI-002")
    public void selectsCuttingPatternAndEquipmentInOperationWizard() {
        prepareLocation();
        long storageId = data.location.getId();
        equipment = new PlanningEquipmentFixture(testContext, apiExecutor, storageId);
        long equipmentId = equipment.create(data.marker);
        var production = data.create(data.mapRequest("part-a", data.raw,
                List.of(new ResourceUsageRequest(data.first.getId(), 1.0))));
        var cutting = data.create(data.sourceRequest().toBuilder().type("CUTTING").build());
        var unrelated = data.create(data.mapRequest("other-cutting", data.raw,
                List.of(new ResourceUsageRequest(data.second.getId(), 3.0))).toBuilder().type("CUTTING").build());

        page.navigate(ConfigProvider.getBaseUrl() + "/planning/operations/new");
        page.getByTestId("planning-operation-resource-search").fill(data.first.getName().trim());
        page.getByTestId("planning-operation-resource-" + data.first.getId()).click();
        page.getByTestId("planning-operation-next").click();
        assertThat(page.getByTestId("planning-operation-techmap-" + production.getId())).isVisible();
        assertThat(page.getByTestId("planning-operation-techmap-" + cutting.getId())).hasCount(0);
        assertThat(page.getByTestId("planning-equipment-import-disabled-hint")).hasCount(0);
        page.getByTestId("planning-operation-next").click();
        page.getByTestId("planning-operation-type-equipment").click();
        page.getByTestId("planning-operation-mode-patterns").click();
        assertThat(page.getByTestId("planning-operation-pattern-add-" + unrelated.getGroupId())).hasCount(0);
        page.getByTestId("planning-operation-pattern-add-" + cutting.getGroupId()).click();
        String prefix = "planning-operation-pattern-" + cutting.getGroupId() + "-equipment-" + equipmentId;
        page.getByTestId(prefix + "-check").click();
        page.getByTestId(prefix + "-rate").fill("4");
        page.getByTestId("planning-operation-next").click();
        var summary = page.getByTestId("planning-operation-summary-patterns");
        assertThat(summary).containsText(cutting.getName());
        assertThat(summary).containsText("4 листів / год");
        attachScreenshot("TC-TM-CUT-UI-002 — карта і швидкість у підсумку операції");

        var saved = page.waitForResponse(response -> response.request().method().equals("POST")
                && response.url().contains("/api/v1/planning/production-operations?"),
                () -> page.getByTestId("planning-operation-save").click());
        assertThat(saved.ok()).as(saved.text()).isTrue();
        operationId = new ResponseBuilder().setStatusCode(saved.status()).setContentType("application/json")
                .setBody(saved.text()).build().jsonPath().getLong("id");
        var fresh = apiExecutor.execute(PLANNING_OPERATION_LIST, UserRole.ADMIN, null, storageId);
        assertThat(fresh.statusCode()).isEqualTo(200);
        assertThat(fresh.jsonPath().getLong("[0].id")).isEqualTo(operationId);
        assertThat(fresh.jsonPath().getString("[0].cuttingPatterns[0].techMapGroupId")).isEqualTo(cutting.getGroupId());
        assertThat(fresh.jsonPath().getLong("[0].cuttingPatterns[0].equipments[0].equipmentId")).isEqualTo(equipmentId);
        assertThat(fresh.jsonPath().getInt("[0].cuttingPatterns[0].equipments[0].batchesPerHour")).isEqualTo(4);
    }

    private void prepareLocation() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.location.getId());
    }
}
