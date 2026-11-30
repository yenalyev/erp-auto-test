package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.ShiftFixture;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.request.ManufacturingRunRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.ResourceHistoryGroupResponse;
import com.erp.models.response.ResourceHistoryResponse;
import com.erp.pages.OperationHistoryPage;
import com.erp.pages.ProductionCreateFormPage;
import com.erp.pages.ProductionUpdateFormPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.restassured.builder.ResponseBuilder;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("CPMA-568 adjacent UI flows")
@BrowserTimezone(BrowserTimezone.KYIV)
public class TechMapAdjacentUiTest extends BaseUITest {
    private TechMapMultiOutputFixture data;

    @BeforeMethod(alwaysRun = true)
    public void prepareOwnLocations() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.location.getId());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnLocations() {
        if (data != null) data.cleanup();
    }

    @Test @TestCaseId("TC-TM-ADJ-UI-001")
    @Description("Історія операцій після трьох запусків: окремі рядки PRODUCED A=6 і B=9, один USED лист=3. Картки і таблиця збігаються з API; контрольна локація порожня.")
    public void operationHistoryShowsEachOutputAndOneInputDebit() {
        data.ensureSource();
        data.seedStock();
        var request = data.request("history", 3);
        var response = data.post(request, UserRole.ADMIN, data.location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        data.assertSaved(response.jsonPath().getLong("[0].id"), request);
        LocalDate date = request.items().getFirst().date();
        var rows = historyRows(data.location.getId(), date);
        assertOperation(rows, "PRODUCED", data.first.getId(), 6.0);
        assertOperation(rows, "PRODUCED", data.second.getId(), 9.0);
        assertOperation(rows, "USED", data.raw.getId(), 3.0);
        assertThat(historyRows(data.control.getId(), date)).isEmpty();

        var history = new OperationHistoryPage(page).open();
        assertThat(history.getSummaryCardAmountForResource("Вироблено", data.first.getName().trim())).isEqualTo(6.0);
        assertThat(history.getSummaryCardAmountForResource("Вироблено", data.second.getName().trim())).isEqualTo(9.0);
        assertThat(history.getSummaryCardAmountForResource("Використано", data.raw.getName().trim())).isEqualTo(3.0);
        assertThat(history.tableHasResourceOperation(data.first.getName(), "Вироблено")).isTrue();
        assertThat(history.tableHasResourceOperation(data.second.getName(), "Вироблено")).isTrue();
        assertThat(history.tableHasResourceOperation(data.raw.getName(), "Використано")).isTrue();
        history.attachScreenshot("TC-TM-ADJ-UI-001 — два виходи та одне списання в історії");
    }

    @Test @TestCaseId("TC-TM-ADJ-UI-002")
    @Description("Звичайна карта з нормою 1: увести кількість 6, зберегти єдину партію, змінити на 4 і звірити партію та залишки.")
    public void singleOutputFormKeepsSingleBatchAndQuantityField() {
        checkSingleOutputForm(1.0, false);
    }

    @Test @TestCaseId("TC-TM-ADJ-UI-004")
    @Description("Звичайна карта з нормою 2: форма приймає 3 запуски, показує 6 виробів однією партією, після зміни на 2 — 4 вироби з тією самою партією.")
    public void singleOutputFormWithTwoUnitsPerRunUsesRuns() {
        checkSingleOutputForm(2.0, true);
    }

    private void checkSingleOutputForm(double unitsPerRun, boolean usesRuns) {
        var map = data.create(data.mapRequest("ordinary", data.raw,
                List.of(new ResourceUsageRequest(data.first.getId(), unitsPerRun))));
        data.seedStock();
        var before = data.stock(data.location.getId());
        var shifts = new ShiftFixture(testContext, apiExecutor);
        shifts.create(UserRole.ADMIN, data.location.getId(), shifts.uniqueRequest(data.marker + "-shift-"));
        var form = new ProductionCreateFormPage(page).open().ensureShiftSelected()
                .selectProduct(data.first.getName()).selectTechMap(map.getName());
        assertThat(page.locator("input[data-testid^='production-create-'][data-testid$='-runs']"))
                .hasCount(usesRuns ? 1 : 0);
        if (usesRuns) {
            form.fillRuns("3");
            assertThat(form.outputAmount(data.first.getId())).containsText("6");
            assertThat(form.outputAmount(data.second.getId())).hasCount(0);
        } else {
            form.fillAmount("6");
        }
        form.waitUntilSubmitEnabled();
        page.waitForCondition(() -> !form.getBatchNumber().isBlank());
        String number = form.getBatchNumber();
        assertThat(number).isNotBlank();
        form.attachScreenshot("Звичайне виготовлення: норма " + unitsPerRun + ", одна партія");
        var saved = form.submitAndCapture();
        var raw = new ResponseBuilder().setStatusCode(saved.status()).setBody(saved.text())
                .setContentType("application/json").build();
        data.trackProductions(raw, data.location.getId());
        assertThat(saved.status()).as(saved.text()).isEqualTo(200);
        long id = raw.jsonPath().getLong("[0].id");
        var batch = new ManufacturingRunRequest.Output(data.first.getId(), number);
        assertStoredAndStock(id, batch, 6.0, 30.0 - 6.0 / unitsPerRun);
        var uuid = data.batch(batch).getBatchUuid();
        assertThat(uuid).isNotNull();
        page.waitForCondition(form::isOnProductionJournal);
        assertThat(page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(number)))
                .containsText(data.first.getName().trim());

        var edit = new ProductionUpdateFormPage(page).open(id, data.location.getId());
        if (usesRuns) {
            assertThat(page.getByText("Партія " + number, new Page.GetByTextOptions().setExact(true)))
                    .isVisible();
            assertThat(edit.outputAmount(data.first.getId())).containsText("6");
            edit.fillRuns("2");
            assertThat(edit.outputAmount(data.first.getId())).containsText("4");
        } else {
            assertThat(edit.isBatchNumberDisabled()).isTrue();
            assertThat(edit.getBatchNumber()).isEqualTo(number);
            edit.fillAmount("4");
        }
        var edited = edit.saveAndCapture(id, data.location.getId());
        assertThat(edited.status()).as(edited.text()).isEqualTo(200);
        assertStoredAndStock(id, batch, 4.0, 30.0 - 4.0 / unitsPerRun);
        assertThat(data.batch(batch).getBatchUuid()).isEqualTo(uuid);
        data.cleanupProductions();
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
    }

    private List<ResourceHistoryResponse> historyRows(long storage, LocalDate date) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_OPERATION_HISTORY_GET,
                UserRole.ADMIN, Map.of("storageIds", storage, "from", date.toString(), "to", date.plusDays(1).toString()));
        Allure.addAttachment("Resource operation history at " + storage, "application/json", response.asString());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        return response.as(ResourceHistoryGroupResponse.class).getOperationHistoryList();
    }

    @Test @TestCaseId("TC-TM-ADJ-UI-003")
    @Description("CPMA-1230: кінцеві техкарти для листа знаходяться через B. Обидві активні карти видно по разу, архівна й чужа не потрапляють у список.")
    public void planningResourceShowsFinalMapsThroughSecondOutput() {
        data.ensureSource();
        var finalOutput = List.of(new ResourceUsageRequest(data.bridge.getId(), 1.0));
        var first = data.create(data.mapRequest("final-through-B-first", data.second, finalOutput));
        var second = data.create(data.mapRequest("final-through-B-second", data.second, finalOutput));
        long storage = data.location.getId();
        var configured = apiExecutor.execute(ApiEndpointDefinition.PLANNING_RESOURCE_FINISHED_PRODUCTS_UPDATE,
                UserRole.ADMIN, Map.of("resourceIds", List.of(data.bridge.getId())), storage);
        assertThat(configured.statusCode()).as(configured.asString()).isEqualTo(200);
        try {
            var control = apiExecutor.execute(ApiEndpointDefinition.PLANNING_RESOURCE_LIST,
                    UserRole.ADMIN, null, data.control.getId());
            assertThat(control.statusCode()).as(control.asString()).isEqualTo(200);
            assertThat(control.jsonPath().getList("id", Long.class)).doesNotContain(data.raw.getId(), data.second.getId());
            page.navigate(ConfigProvider.getBaseUrl() + "/planning/resources");
            page.getByTestId("planning-resources-row-" + data.raw.getId()).click();
            var maps = page.getByTestId("planning-resource-details-final-techmaps");
            assertThat(maps.locator("li")).hasCount(2);
            assertThat(maps.getByText(first.getName(), new Locator.GetByTextOptions().setExact(true))).hasCount(1);
            assertThat(maps.getByText(second.getName(), new Locator.GetByTextOptions().setExact(true))).hasCount(1);
            assertThat(maps).not().containsText(data.sibling.getName());
            attachScreenshot("TC-TM-ADJ-UI-003 — кінцеві техкарти через вихід B");

            var archived = data.maps.deactivateTechMap(UserRole.ADMIN, second.getId(), storage);
            assertThat(archived.statusCode()).as(archived.asString()).isIn(200, 204);
            var current = apiExecutor.execute(ApiEndpointDefinition.PLANNING_RESOURCE_LIST,
                    UserRole.ADMIN, null, storage);
            assertThat(current.statusCode()).as(current.asString()).isEqualTo(200);
            Allure.addAttachment("Planning resources after archive", "application/json", current.asString());
            assertThat(current.jsonPath().getList("find { it.id == " + data.raw.getId() + " }.finalTechMaps.id", Long.class))
                    .containsExactly(first.getId());
            page.navigate("about:blank");
            page.navigate(ConfigProvider.getBaseUrl() + "/planning/resources");
            page.getByTestId("planning-resources-row-" + data.raw.getId()).click();
            assertThat(maps.locator("li")).hasCount(1);
            assertThat(maps.getByText(first.getName(), new Locator.GetByTextOptions().setExact(true))).hasCount(1);
        } finally {
            var reset = apiExecutor.execute(ApiEndpointDefinition.PLANNING_RESOURCE_FINISHED_PRODUCTS_UPDATE,
                    UserRole.ADMIN, Map.of("resourceIds", List.of()), storage);
            assertThat(reset.statusCode()).as(reset.asString()).isEqualTo(200);
        }
    }

    private static void assertOperation(List<ResourceHistoryResponse> rows, String type, long resource, double amount) {
        assertThat(rows).filteredOn(row -> row.getResource() != null && row.getResource().getId() == resource
                && type.equals(row.getResourceOperationType())).singleElement()
                .satisfies(row -> assertThat(row.getAmount()).isEqualTo(amount));
    }

    private void assertStoredAndStock(long id, ManufacturingRunRequest.Output batch, double amount, double raw) {
        var response = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN, null,
                id, data.location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertThat(response.as(ManufacturingItemResponse.class).getOutputs()).singleElement().satisfies(output -> {
            assertThat(output.resource().getId()).isEqualTo(batch.resourceId());
            assertThat(output.totalAmount()).isEqualTo(amount);
            assertThat(output.batchNumber()).isEqualTo(batch.batchNumber());
        });
        var stock = data.stock(data.location.getId());
        assertThat(stock.amountOf(data.raw.getId())).isEqualTo(raw);
        assertThat(stock.amountOf(data.first.getId())).isEqualTo(amount);
        assertThat(stock.amountOf(data.second.getId())).isZero();
    }
}
