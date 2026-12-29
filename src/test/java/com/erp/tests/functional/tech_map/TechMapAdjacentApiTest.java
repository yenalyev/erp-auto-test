package com.erp.tests.functional.tech_map;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.PlanNeededResourcesFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceCalculatorFixture;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.request.DecompositionRequest;
import com.erp.models.request.GlobalPlanRequest;
import com.erp.models.request.ManufacturingRunRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.DecompositionResponse;
import com.erp.models.response.GlobalPlanResponse;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.PlanNeededResourcesResponse;
import com.erp.models.response.TechnologicalMapResourceUsageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static com.erp.data.factories.global_plan.GlobalPlanDataFactory.assignment;
import static com.erp.data.factories.global_plan.GlobalPlanDataFactory.block;
import static com.erp.data.factories.global_plan.GlobalPlanDataFactory.item;

@Feature("CPMA-568 adjacent flows")
public class TechMapAdjacentApiTest extends BaseFunctionalTest {
    private TechMapMultiOutputFixture data;

    @BeforeMethod(alwaysRun = true)
    public void prepareOwnLocations() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnLocations() {
        if (data != null) data.cleanup();
    }

    @Test @TestCaseId("TC-TM-ADJ-API-001")
    @Description("Три виходи 2/3/4; перестановка з одночасною зміною норми B зберігає відповідність ресурсів. Попередня версія й сусідня карта зберігаються.")
    public void threeOutputsRemainLinkedToTheirResourcesWhenReordered() {
        var outputA = new ResourceUsageRequest(data.first.getId(), 2.0);
        var outputB = new ResourceUsageRequest(data.second.getId(), 3.0);
        var outputC = new ResourceUsageRequest(data.bridge.getId(), 4.0);
        var original = data.create(data.mapRequest("three-outputs", data.raw, List.of(outputA, outputB, outputC)));
        var change = TechnologicalMapDataFactory.fromExisting(original).saveMode("MINOR").build();
        change.setOutput(List.of(outputC, outputA, new ResourceUsageRequest(data.second.getId(), 5.0)));
        var updated = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_UPDATE_NAME, UserRole.ADMIN, change, original.getId());
        data.trackMap(updated);
        assertThat(updated.statusCode()).as(updated.asString()).isEqualTo(200);
        var revised = updated.as(TechnologicalMapResponse.class);
        assertThat(revised.getVersion()).isEqualTo(original.getVersion() + 1);
        assertThat(revised.getGroupId()).isEqualTo(original.getGroupId());
        assertThat(data.maps.getById(UserRole.ADMIN, revised.getId(), data.location.getId()).getOutput())
                .extracting(row -> row.getResource().getId(), row -> row.getAmount())
                .containsExactlyInAnyOrder(tuple(data.first.getId(), 2.0), tuple(data.second.getId(), 5.0),
                        tuple(data.bridge.getId(), 4.0));
        assertThat(data.maps.getById(UserRole.ADMIN, original.getId(), data.location.getId()).getOutput())
                .extracting(row -> row.getResource().getId(), row -> row.getAmount())
                .containsExactlyInAnyOrder(tuple(data.first.getId(), 2.0), tuple(data.second.getId(), 3.0),
                        tuple(data.bridge.getId(), 4.0));
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-ADJ-API-002")
    @Description("Видалення виготовлення з двома виходами повертає точні залишки. Прямий GET видаленого ID відповідає контрольованим 4xx.")
    public void readDeletedProductionReturnsControlledClientError() {
        data.ensureSource();
        data.seedStock();
        var before = data.stock(data.location.getId());
        var request = data.request("deleted-read", 3);
        var created = data.post(request, UserRole.ADMIN, data.location.getId());
        assertThat(created.statusCode()).as(created.asString()).isEqualTo(200);
        long id = created.jsonPath().getLong("[0].id");
        data.assertSaved(id, request);
        data.cleanupProductions();
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        var read = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID,
                UserRole.ADMIN, null, id, data.location.getId());
        Allure.addAttachment("GET after production deletion", "HTTP " + read.statusCode() + "\n" + read.asString());
        assertThat(read.statusCode()).as("Видалений запис повертає 4xx. id=%s storage=%s", id, data.location.getId())
                .isBetween(400, 499);
    }

    @Test @TestCaseId("TC-TM-ADJ-API-003")
    @Description("Локальний план A=6, B=6 ділить три запуски між двома цілями. Після двох запусків залишкова потреба 1 лист, після третього відсутня. Весь план лишається 3.")
    public void localPlanSharesRunsAndCreditsBothProducedAmounts() {
        data.ensureSource();
        data.seedStock();
        var needs = new PlanNeededResourcesFixture(testContext, apiExecutor);
        long storage = data.location.getId();
        var plan = needs.createCurrentMonthPlan(storage, List.of(
                new ResourceUsageRequest(data.first.getId(), 6.0), new ResourceUsageRequest(data.second.getId(), 6.0)));
        try {
            var full = needs.currentMonth().toBuilder().includeStock(false).includeProduced(false).build();
            var remaining = full.toBuilder().includeProduced(true).build();
            assertRawNeeded(needs.requestNeeded(UserRole.ADMIN, storage, full), 3.0);
            var first = data.post(data.request("plan-two", 2), UserRole.ADMIN, storage);
            assertThat(first.statusCode()).as(first.asString()).isEqualTo(200);
            assertRawNeeded(needs.requestNeeded(UserRole.ADMIN, storage, remaining), 1.0);
            assertRawNeeded(needs.requestNeeded(UserRole.ADMIN, storage, full), 3.0);
            var last = data.post(data.request("plan-one", 1), UserRole.ADMIN, storage);
            assertThat(last.statusCode()).as(last.asString()).isEqualTo(200);
            var after = needs.requestNeeded(UserRole.ADMIN, storage, remaining);
            assertThat(after.getNeededResources()).noneMatch(row -> row.getResource().getId().equals(data.raw.getId())
                    && row.getNeeded() != null && row.getNeeded() > 0.0);
            assertThat(data.stock(storage).amounts()).containsAllEntriesOf(Map.of(
                    data.raw.getId(), 27.0, data.first.getId(), 6.0, data.second.getId(), 9.0));
        } finally {
            data.maps.deleteLocationPlan(plan.getId());
            assertThat(data.maps.getLocationPlans(storage)).noneMatch(saved -> saved.getId().equals(plan.getId()));
        }
    }

    private void assertRawNeeded(PlanNeededResourcesResponse response, double expected) {
        Allure.addAttachment("Plan raw requirement", response.toString());
        assertThat(response.getNeededResources()).filteredOn(row -> row.getResource().getId().equals(data.raw.getId()))
                .singleElement().satisfies(raw -> assertThat(raw.getNeeded()).isEqualTo(expected));
    }

    @Test @TestCaseId("TC-TM-ADJ-API-007")
    @Description("Калькулятор показує обидва виходи й одну потребу в листах. У вкладеній карті він знаходить рецепт за другим виходом і використовує норму саме цього виробу.")
    public void resourceCalculatorExpandsSecondOutputUsingItsOwnRate() {
        data.ensureSource();
        var next = data.mapRequest("consume-second-output", data.second,
                List.of(new ResourceUsageRequest(data.bridge.getId(), 1.0)));
        next.setInput(List.of(new ResourceUsageRequest(data.second.getId(), 3.0)));
        var downstream = data.create(next);
        var calculator = new ResourceCalculatorFixture(testContext, apiExecutor);
        long storage = data.location.getId();

        Allure.step("Три запуски дають A=6 і B=9 та потребують 3 листи", () -> {
            var root = calculator.calculate(UserRole.ADMIN, storage, data.source.getId(), "3");
            assertThat(root.getOutputs())
                    .extracting(row -> row.resource().getId(), TechnologicalMapResourceUsageResponse.Output::amount)
                    .containsExactlyInAnyOrder(tuple(data.first.getId(), 6.0), tuple(data.second.getId(), 9.0));
            assertThat(root.getComponents()).singleElement().satisfies(sheet -> {
                assertThat(sheet.getResource().getId()).isEqualTo(data.raw.getId());
                assertThat(sheet.getAmount()).isEqualTo(3.0);
            });
        });

        Allure.step("Для 2 одиниць C потрібно 6 B, тобто 2 запуски спільної карти й 2 листи", () -> {
            var root = calculator.calculate(UserRole.ADMIN, storage, downstream.getId(), "2");
            assertThat(root.getComponents()).singleElement().satisfies(secondOutput -> {
                assertThat(secondOutput.getResource().getId()).isEqualTo(data.second.getId());
                assertThat(secondOutput.getAmount()).isEqualTo(6.0);
                assertThat(secondOutput.getSelectedTmId()).isEqualTo(data.source.getId());
                assertThat(secondOutput.getComponents()).singleElement().satisfies(sheet -> {
                    assertThat(sheet.getResource().getId()).isEqualTo(data.raw.getId());
                    assertThat(sheet.getAmount()).isEqualTo(2.0);
                });
            });
        });
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-ADJ-API-004")
    @Description("Звичайна карта: одна партія A, три запуски дають A=6, списують 3 листи. Редагування дає A=4, UUID збережено. Зайвий B відхиляється; видалення відновлює запаси.")
    public void singleOutputMapPreservesProductionLifecycle() {
        var map = data.create(data.mapRequest("single-output", data.raw,
                List.of(new ResourceUsageRequest(data.first.getId(), 2.0))));
        assertThat(data.maps.getById(UserRole.ADMIN, map.getId(), data.location.getId()).getOutput())
                .extracting(row -> row.getResource().getId(), row -> row.getAmount())
                .containsExactly(tuple(data.first.getId(), 2.0));
        data.seedStock();
        long storage = data.location.getId();
        var before = data.stock(storage);
        var control = data.stock(data.control.getId());
        var output = new ManufacturingRunRequest.Output(data.first.getId(), data.marker + "-single");
        var date = java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"));
        var inputs = List.of(new ResourceUsageRequest(data.raw.getId(), 1.0));
        var request = new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(map.getId(),
                BigDecimal.valueOf(3), date, List.of(output), inputs, List.of())));
        var saved = data.post(request, UserRole.ADMIN, storage);
        assertThat(saved.statusCode()).as(saved.asString()).isEqualTo(200);
        long id = saved.jsonPath().getLong("[0].id");
        var snapshot = assertSingleProduction(id, output, 6.0);
        var batchUuid = data.batch(output).getBatchUuid();
        assertThat(batchUuid).isNotNull();
        assertThat(data.stock(storage).amounts()).containsAllEntriesOf(Map.of(data.raw.getId(), 27.0,
                data.first.getId(), 6.0, data.second.getId(), 0.0));

        var invalid = new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(map.getId(),
                BigDecimal.ONE, date, List.of(output, new ManufacturingRunRequest.Output(data.second.getId(),
                        data.marker + "-extra")), inputs, List.of())));
        var afterCreate = data.stock(storage).amounts();
        assertThat(data.post(invalid, UserRole.ADMIN, storage).statusCode()).isEqualTo(400);
        assertThat(data.stock(storage).amounts()).isEqualTo(afterCreate);
        assertThat(data.journalIds(storage)).containsExactly(id);

        var updateInputs = snapshot.jsonPath().getList("input.resource.id", Long.class).stream()
                .map(resourceId -> new ManufacturingRunRequest.EditInput(resourceId, null)).toList();
        var edit = new ManufacturingRunRequest.Update(null, List.of(new ManufacturingRunRequest.EditItem(
                String.valueOf(id), String.valueOf(map.getId()), BigDecimal.valueOf(2), date, null,
                List.of(output), updateInputs)));
        var edited = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_PUT_UPDATE, UserRole.ADMIN, edit, id, storage);
        assertThat(edited.statusCode()).as(edited.asString()).isEqualTo(200);
        assertSingleProduction(id, output, 4.0);
        assertThat(data.batch(output).getBatchUuid()).isEqualTo(batchUuid);
        assertThat(data.stock(storage).amounts()).containsAllEntriesOf(Map.of(data.raw.getId(), 28.0,
                data.first.getId(), 4.0, data.second.getId(), 0.0));
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        data.cleanupProductions();
        assertThat(data.stock(storage).amounts()).isEqualTo(before.amounts());
    }

    private io.restassured.response.Response assertSingleProduction(long id, ManufacturingRunRequest.Output expected, double amount) {
        var response = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN, null,
                id, data.location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var record = response.as(ManufacturingItemResponse.class);
        assertThat(record.getOutputs()).singleElement().satisfies(output -> {
            assertThat(output.resource().getId()).isEqualTo(expected.resourceId());
            assertThat(output.amount()).isEqualTo(2.0);
            assertThat(output.totalAmount()).isEqualTo(amount);
            assertThat(output.batchNumber()).isEqualTo(expected.batchNumber());
        });
        assertThat(data.batch(expected).getAmount()).isEqualTo(amount);
        return response;
    }

    @Test @TestCaseId("TC-TM-ADJ-API-005")
    @Description("Глобальний план призначає одну карту для A=6 і B=9. Потреба листа становить 3, а локальний план містить обидва вироби.")
    public void globalPlanGeneratesBothOutputsWithOneRawRequirement() {
        data.ensureSource();
        long storage = data.location.getId();
        var all = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_ALL, UserRole.ADMIN);
        assertThat(all.statusCode()).as(all.asString()).isEqualTo(200);
        var periods = DatabaseIntegrityValidator.extractList(all, GlobalPlanResponse.class).stream()
                .map(row -> YearMonth.of(row.getYear(), row.getMonth())).toList();
        var period = YearMonth.now(ZoneId.of("Europe/Kyiv")).plusMonths(24);
        while (periods.contains(period)) period = period.plusMonths(1);
        var created = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_POST_CREATE, UserRole.ADMIN,
                GlobalPlanRequest.builder().description(data.marker).month(period.getMonthValue()).year(period.getYear())
                        .output(List.of(new ResourceUsageRequest(data.first.getId(), 6.0),
                                new ResourceUsageRequest(data.second.getId(), 9.0))).build());
        assertThat(created.statusCode()).as(created.asString()).isEqualTo(200);
        long planId = created.as(GlobalPlanResponse.class).getId();
        try {
            var request = DecompositionRequest.builder().blocks(List.of(block(
                    item(data.first.getId(), assignment(storage, data.source.getId(), "6")),
                    item(data.second.getId(), assignment(storage, data.source.getId(), "9"))))).build();
            var response = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_DECOMPOSE, UserRole.ADMIN, request, planId);
            Allure.addAttachment("Global plan decomposition", "application/json", response.asString());
            assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
            var result = response.as(DecompositionResponse.class);
            assertThat(result.isComplete()).isTrue();
            assertThat(result.getRequirements().getRawMaterials()).filteredOn(row -> row.getResource().getId().equals(data.raw.getId()))
                    .singleElement().satisfies(row -> assertThat(row.getRequiredAmount()).isEqualTo(3.0));
            var generated = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GENERATE, UserRole.ADMIN,
                    Map.of("blocks", request.getBlocks(), "takeGenerated", List.of()), planId);
            Allure.addAttachment("Generated global plan", "application/json", generated.asString());
            assertThat(generated.statusCode()).as(generated.asString()).isEqualTo(200);
            assertThat(data.maps.getLocationPlans(storage)).singleElement().satisfies(plan ->
                    assertThat(plan.getOutput()).extracting(row -> row.getResource().getId(), row -> row.getAmount())
                            .containsExactlyInAnyOrder(tuple(data.first.getId(), 6.0), tuple(data.second.getId(), 9.0)));
            assertThat(data.maps.getLocationPlans(data.control.getId())).isEmpty();
        } finally {
            var deleted = apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_DELETE, UserRole.ADMIN, null, planId);
            for (var plan : data.maps.getLocationPlans(storage)) data.maps.deleteLocationPlan(plan.getId());
            assertThat(deleted.statusCode()).as(deleted.asString()).isIn(200, 204);
            assertThat(apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID, UserRole.ADMIN, null, planId)
                    .statusCode()).isEqualTo(404);
            assertThat(data.maps.getLocationPlans(storage)).isEmpty();
        }
    }

    @Test(priority = 10) @TestCaseId("TC-TM-ADJ-API-006")
    @Description("Незалежні видачі A і B в дорозі зберігають UUID і змінюють лише залишок відповідного виробу. Скасування й повернення відновлюють запаси.")
    public void bothProducedBatchesStayDistinctInPendingTransfers() {
        data.ensureSource();
        data.seedStock();
        long sender = data.location.getId();
        long receiver = data.control.getId();
        var request = data.request("movement", 3);
        var produced = data.post(request, UserRole.ADMIN, sender);
        assertThat(produced.statusCode()).as(produced.asString()).isEqualTo(200);
        data.assertSaved(produced.jsonPath().getLong("[0].id"), request);
        var outputs = request.items().getFirst().outputs();
        var relocations = new RelocationFixture(testContext, apiExecutor);
        var sentIds = new ArrayList<Long>();
        var startingStock = data.stock(sender);
        var before = startingStock;
        var control = data.stock(receiver);
        try {
            for (var output : outputs) {
                long resource = output.resourceId();
                double amount = resource == data.first.getId() ? 2.0 : 3.0;
                var uuid = data.batch(output).getBatchUuid();
                var move = relocations.createSendWithBatch(UserRole.ADMIN, sender, receiver, resource,
                        amount, output.batchNumber(), true);
                sentIds.add(move.getId());
                assertThat(move.getState()).isEqualTo(RelocationState.CREATED);
                assertThat(move.getItems()).singleElement().satisfies(item -> {
                    assertThat(item.getResource().getId()).isEqualTo(resource);
                    assertThat(item.getBatches()).singleElement().satisfies(batch -> {
                        assertThat(batch.getBatchUuid()).isEqualTo(uuid);
                        assertThat(batch.getBatchNumber()).isEqualTo(output.batchNumber());
                        assertThat(batch.getAmount()).isEqualByComparingTo(BigDecimal.valueOf(amount));
                    });
                });
                var after = data.stock(sender);
                for (long id : before.amounts().keySet()) {
                    assertThat(after.amountOf(id)).as("Sender stock resource %s", id)
                            .isEqualTo(before.amountOf(id) - (id == resource ? amount : 0));
                }
                before = after;
            }
            assertThat(data.stock(receiver).amounts()).isEqualTo(control.amounts());
        } finally {
            Collections.reverse(sentIds);
            for (long id : sentIds) {
                relocations.resolve(UserRole.ADMIN, id, receiver, RelocationState.CANCELLED);
                relocations.resolve(UserRole.ADMIN, id, sender, RelocationState.RETURNED);
            }
            assertThat(data.stock(sender).amounts()).isEqualTo(startingStock.amounts());
            assertThat(data.stock(receiver).amounts()).isEqualTo(control.amounts());
        }
    }
}
