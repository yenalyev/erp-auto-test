package com.erp.tests.functional.tech_map;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.tech_map.TechnologicalMapDataFactory;
import com.erp.enums.DefectType;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.query.DefectQuery;
import com.erp.models.request.DefectRequest;
import com.erp.models.request.ManufacturingRunRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.request.WeightSpec;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.DefectResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.fasterxml.jackson.databind.JsonNode;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Technological Maps")
@Feature("REQ-MFG-MULTI-OUTPUT")
@Issue("CPMA-568")
public class TechMapMultiOutputApiTest extends BaseFunctionalTest {
    private TechMapMultiOutputFixture data;

    @BeforeMethod(alwaysRun = true)
    public void arrangeOwnLocations() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnArtifacts() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-MFG-ADJ-API-001") @Issue("CPMA-1212")
    @Description("1 м труби → 3 заготовки і фактичні 0.18 кг брухту. POST приймає outputs[].totalAmount для позначеного виходу. PUT із GET snapshot змінює запуски та фактичний брухт, зберігаючи партії і прапорець запису після зміни карти.")
    public void saveAndEditActualScrap() {
        data.source = data.create(data.pipeCuttingRequest(true));
        assertScrapFlagOnMap(true);
        data.seedStock();
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var original = data.pipeCuttingRun("actual", 1, new BigDecimal("0.18"));
        long id = createRecord(original);
        var snapshot = data.assertPipeCutting(id, 1, new BigDecimal("0.18"), true);
        var outputs = readOutputPairs(snapshot);
        assertThat(outputs).containsExactlyInAnyOrderElementsOf(original.items().getFirst().outputs().stream()
                .map(o -> new ManufacturingRunRequest.Output(o.resourceId(), o.batchNumber())).toList());
        var identities = outputs.stream().map(output -> data.batch(output).getBatchUuid()).toList();
        assertThat(identities).doesNotContainNull().doesNotHaveDuplicates();
        data.assertPipeStock(before, 1, 0.18);

        var update = TechnologicalMapDataFactory.fromExisting(data.source).saveMode("MINOR").build();
        update.getOutput().stream().filter(row -> row.getResourceId().equals(data.second.getId()))
                .findFirst().orElseThrow().setAdjustableAmount(false);
        var changed = Allure.step("Вимкнути ознаку для майбутніх записів", () -> apiExecutor.execute(
                ApiEndpointDefinition.TECH_MAP_UPDATE_NAME, UserRole.ADMIN, update, data.source.getId()));
        data.trackMap(changed);
        assertThat(changed.statusCode()).as(changed.asString()).isEqualTo(200);
        // An adjustable output is a structural change, even in MINOR mode.
        // Existing production records must still point at the original map.
        long revisionId = changed.jsonPath().getLong("id");
        assertThat(revisionId).isNotEqualTo(data.source.getId());
        var revision = data.maps.getById(UserRole.ADMIN, revisionId, data.location.getId());
        assertThat(revision.getGroupId()).isEqualTo(data.source.getGroupId());
        assertThat(revision.getVersion()).isEqualTo(data.source.getVersion() + 1);
        assertThat(revision.getOutput()).filteredOn(row -> row.getResource().getId().equals(data.second.getId()))
                .singleElement().satisfies(row -> {
                    assertThat(row.getAdjustableAmount()).isFalse();
                    assertThat(row.getAmount()).isEqualTo(0.25);
                });

        var editedOutputs = outputs.stream().map(output -> new ManufacturingRunRequest.Output(output.resourceId(),
                output.batchNumber(), output.resourceId().equals(data.second.getId()) ? new BigDecimal("0.18") : null)).toList();
        assertEditAccepted(id, snapshot, 2, editedOutputs);
        snapshot = data.assertPipeCutting(id, 2, new BigDecimal("0.18"), true);
        data.assertPipeStock(before, 2, 0.18);
        var correctedOutputs = editedOutputs.stream().map(output -> new ManufacturingRunRequest.Output(output.resourceId(),
                output.batchNumber(), output.totalAmount() == null ? null : new BigDecimal("0.32"))).toList();
        assertEditAccepted(id, snapshot, 2, correctedOutputs);
        var saved = data.assertPipeCutting(id, 2, new BigDecimal("0.32"), true);
        assertThat(readOutputPairs(saved)).containsExactlyInAnyOrderElementsOf(outputs);
        assertThat(outputs.stream().map(output -> data.batch(output).getBatchUuid()).toList()).isEqualTo(identities);
        data.assertPipeStock(before, 2, 0.32);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        data.assertSiblingUnchanged();
        data.cleanupProductions();
        assertThat(data.stock(data.location.getId())).isEqualTo(before);

        data.source = revision;
        long laterId = createRecord(data.pipeCuttingRun("after-flag-off", 1, null));
        data.assertPipeCutting(laterId, 1, new BigDecimal("0.25"), false);
        data.assertPipeStock(before, 1, 0.25);
        data.cleanupProductions();
        assertThat(data.stock(data.location.getId())).isEqualTo(before);
    }

    @Test @TestCaseId("TC-MFG-ADJ-API-002") @Issue("CPMA-1212")
    @Description("POST outputs[].totalAmount: відсутнє та від'ємне значення позначеного виходу дають 400 без запису, партії чи зміни залишків. Нуль зберігається з повною витратою труби та трьома заготовками.")
    public void validateActualScrapAndAcceptZero() {
        data.source = data.create(data.pipeCuttingRequest(true));
        data.seedStock();
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var journal = journalIds();
        for (var value : Arrays.asList(null, new BigDecimal("-0.01"))) {
            var request = data.pipeCuttingRun("invalid", 1, value);
            var rejected = data.post(request, UserRole.ADMIN, data.location.getId());
            assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(400);
            assertThat(rejected.asString()).contains("outputs[1].totalAmount");
            assertThat(data.stock(data.location.getId())).isEqualTo(before);
            assertThat(journalIds()).isEqualTo(journal);
            for (var output : request.items().getFirst().outputs()) {
                assertThat(data.producedBatches(output)).isEmpty();
            }
        }
        long id = createRecord(data.pipeCuttingRun("zero", 1, BigDecimal.ZERO));
        data.assertPipeCutting(id, 1, BigDecimal.ZERO, true);
        data.assertPipeStock(before, 1, 0);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
    }

    @Test @TestCaseId("TC-MFG-ADJ-API-003") @Issue("CPMA-1212")
    @Description("Власник динамічної робочої локації передає outputs[].totalAmount без ознаки у карті. Інша локація відмовляє, а своя зберігає нормативний вихід за запусками, попри передане значення.")
    public void fixedScrapAndLocationPermissions() {
        data.source = data.create(data.pipeCuttingRequest(false));
        data.seedStock();
        data.bindOwner(getPlaywrightSessionProvider());
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var request = data.pipeCuttingRun("fixed", 2, new BigDecimal("0.18"));
        var denied = data.post(request, UserRole.DYNAMIC_LOCATION_OWNER, data.control.getId());
        assertThat(denied.statusCode()).as(denied.asString()).isEqualTo(403);
        assertThat(data.stock(data.location.getId())).isEqualTo(before);
        assertThat(data.journalIds(data.control.getId())).isEmpty();
        var accepted = data.post(request, UserRole.DYNAMIC_LOCATION_OWNER, data.location.getId());
        assertThat(accepted.statusCode()).as(accepted.asString()).isEqualTo(200);
        data.assertPipeCutting(accepted.jsonPath().getList("id", Long.class).getFirst(), 2, new BigDecimal("0.50"), false);
        data.assertPipeStock(before, 2, 0.50);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
    }

    @Test @TestCaseId("TC-MFG-ADJ-API-004") @Issue("CPMA-1212")
    @Description("Дві пари POST зі спільного snapshot і різними фактичними outputs[].totalAmount. Для сумісної пари контрольований 409 може вимагати одного повтору після GET; обидва результати мають зберегтися без дублювання. За нестачі труби зберігається один повний результат.")
    public void concurrentActualScrapStaysWithItsProduction() throws Exception {
        data.source = data.create(data.pipeCuttingRequest(true));
        data.seedStock();
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        for (int runs : List.of(1, 20)) {
            var totals = List.of(new BigDecimal("0.18"), new BigDecimal("0.31"));
            var requests = List.of(data.pipeCuttingRun("race-" + runs + "-first", runs, totals.getFirst()),
                    data.pipeCuttingRun("race-" + runs + "-second", runs, totals.getLast()));
            var outcomes = race(requests.getFirst(), requests.getLast());
            var savedIds = new ArrayList<Long>();
            var conflicts = new ArrayList<Integer>();
            BigDecimal stocked = BigDecimal.ZERO;
            for (int i = 0; i < outcomes.size(); i++) {
                var response = outcomes.get(i).response();
                if (response.statusCode() == 200) {
                    savedIds.add(assertConcurrentScrap(response, requests.get(i), runs, totals.get(i)));
                    stocked = stocked.add(totals.get(i));
                } else {
                    Allure.addAttachment("Concurrent POST HTTP " + response.statusCode(), response.asString());
                    if (runs == 1) {
                        assertThat(response.statusCode()).as(response.asString()).isEqualTo(409);
                        conflicts.add(i);
                    } else {
                        assertThat(response.statusCode()).as(response.asString()).isIn(400, 409);
                    }
                }
            }
            assertThat(savedIds).isNotEmpty().doesNotHaveDuplicates();
            assertThat(journalIds()).containsExactlyInAnyOrderElementsOf(savedIds);
            data.assertPipeStock(before, runs * savedIds.size(), stocked.doubleValue());
            for (int i : conflicts) {
                var replay = Allure.step("Один повтор після контрольованого конфлікту та звірки складу", () ->
                        data.post(requests.get(i), UserRole.ADMIN, data.location.getId()));
                assertThat(replay.statusCode()).as(replay.asString()).isEqualTo(200);
                savedIds.add(assertConcurrentScrap(replay, requests.get(i), runs, totals.get(i)));
                stocked = stocked.add(totals.get(i));
            }
            assertThat(savedIds).hasSize(runs == 1 ? 2 : 1).doesNotHaveDuplicates();
            assertThat(journalIds()).containsExactlyInAnyOrderElementsOf(savedIds);
            data.assertPipeStock(before, runs * savedIds.size(), stocked.doubleValue());
            assertThat(data.stock(data.control.getId())).isEqualTo(control);
            data.cleanupProductions();
            assertThat(data.stock(data.location.getId())).isEqualTo(before);
        }
    }

    private long assertConcurrentScrap(Response response, ManufacturingRunRequest request, int runs, BigDecimal scrap) {
        long id = response.jsonPath().getList("id", Long.class).getFirst();
        var saved = data.assertPipeCutting(id, runs, scrap, true);
        var outputs = request.items().getFirst().outputs();
        assertThat(saved.jsonPath().getList("outputs.batchNumber", String.class)).containsExactlyInAnyOrderElementsOf(
                outputs.stream().map(ManufacturingRunRequest.Output::batchNumber).toList());
        assertThat(data.batch(outputs.getFirst()).getAmount()).isEqualTo(3.0 * runs);
        assertThat(data.batch(outputs.getLast()).getAmount()).isEqualTo(scrap.doubleValue());
        return id;
    }

    private void assertScrapFlagOnMap(boolean expected) {
        var saved = data.maps.getById(UserRole.ADMIN, data.source.getId(), data.location.getId());
        assertThat(saved.getOutput()).filteredOn(row -> row.getResource().getId().equals(data.second.getId()))
                .singleElement().satisfies(row -> {
                    assertThat(row.getAdjustableAmount()).isEqualTo(expected);
                    assertThat(row.getAmount()).isEqualTo(0.25);
                });
    }

    private void assertEditAccepted(long id, Response snapshot, int runs, List<ManufacturingRunRequest.Output> outputs) {
        var response = Allure.step("Зберегти редагування виготовлення", () -> updateRecord(id, snapshot, runs, outputs));
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
    }

    @Test @TestCaseId("TC-TM-MO-API-012")
    @Description("10 різних виходів із різними дробовими min/max, норма кожного 1. POST/GET; PUT повного snapshot із зворотним порядком та зміною ваги останнього ресурсу. Вага прив'язана до resourceId, сусідня карта та запаси незмінні.")
    public void tenOutputWeightsSurviveReorderAndEdit() {
        var request = manyWeightedOutputs();
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var saved = data.create(request);
        assertWeights(saved.getId(), request);
        var snapshot = TechnologicalMapDataFactory.fromExisting(saved).saveMode("MINOR").build();
        Collections.reverse(snapshot.getOutput());
        var changed = snapshot.getOutput().getFirst().getWeightSpec();
        changed.setMinWeight(changed.getMinWeight().add(new BigDecimal("0.25")));
        changed.setMaxWeight(changed.getMaxWeight().add(new BigDecimal("0.25")));
        var inputWeight = snapshot.getInput().getFirst().getWeightSpec();
        inputWeight.setWeight(inputWeight.getWeight().add(new BigDecimal("0.25")));
        var response = Allure.step("PUT: переставити 10 виходів і змінити вагу колишнього останнього", () ->
                apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_UPDATE_NAME, UserRole.ADMIN, snapshot, saved.getId()));
        data.trackMap(response);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertWeights(response.as(TechnologicalMapResponse.class).getId(), snapshot);
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-API-013")
    @Description("10 виходів: точні межі суми ваг приймаються, відхилення на 0.01 г за min/max відхиляються. Негативна та перевернута вага в десятому рядку, відсутня вага входу: POST/PUT →400, GET та склад незмінні.")
    public void tenthOutputAndSummedWeightValidationAreAtomic() {
        var request = manyWeightedOutputs();
        var min = request.getOutput().stream().map(r -> r.getWeightSpec().getMinWeight()).reduce(BigDecimal.ZERO, BigDecimal::add);
        var max = request.getOutput().stream().map(r -> r.getWeightSpec().getMaxWeight()).reduce(BigDecimal.ZERO, BigDecimal::add);
        request.getInput().getFirst().setWeightSpec(WeightSpec.builder().weight(min.add(max).divide(BigDecimal.TWO))
                .allowedDiff(max.subtract(min).divide(BigDecimal.TWO)).build());
        var saved = data.create(request);
        assertWeights(saved.getId(), request);
        var before = data.stock(data.location.getId());
        for (int variant = 0; variant < 5; variant++) {
            var invalid = TechnologicalMapDataFactory.fromExisting(saved).saveMode("MINOR").build();
            invalid.setName(data.marker + "-invalid-weight-" + variant);
            var last = invalid.getOutput().getLast().getWeightSpec();
            if (variant == 0) last.setMinWeight(new BigDecimal("-0.01"));
            if (variant == 1) last.setMinWeight(last.getMaxWeight().add(new BigDecimal("0.01")));
            if (variant == 2) invalid.getInput().getFirst().getWeightSpec().setWeight(
                    invalid.getInput().getFirst().getWeightSpec().getWeight().subtract(new BigDecimal("0.01")));
            if (variant == 3) invalid.getInput().getFirst().getWeightSpec().setWeight(
                    invalid.getInput().getFirst().getWeightSpec().getWeight().add(new BigDecimal("0.01")));
            if (variant == 4) invalid.getInput().getFirst().setWeightSpec(null);
            var create = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_CREATE, UserRole.ADMIN, invalid);
            data.trackMap(create);
            assertThat(create.statusCode()).as("POST variant %s: %s", variant, create.asString()).isEqualTo(400);
            assertThat(data.maps.getActiveTechMapsByName(data.location.getId(), UserRole.ADMIN, invalid.getName())).isEmpty();
            invalid.setName(saved.getName());
            var update = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_UPDATE_NAME, UserRole.ADMIN, invalid, saved.getId());
            data.trackMap(update);
            assertThat(update.statusCode()).as("PUT variant %s: %s", variant, update.asString()).isEqualTo(400);
            assertThat(data.maps.getById(UserRole.ADMIN, saved.getId(), data.location.getId()))
                    .usingRecursiveComparison().isEqualTo(saved);
        }
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-API-014")
    @Description("10 виходів із різними вагами та нормою 1: 3 запуски дають по 3 одиниці кожного ресурсу, 10 окремих партій, одноразове списання raw=3. Вага одиниці в каталозі береться зі свого output. DELETE відновлює залишки.")
    public void manufactureTenWeightedOutputsAndReverseStock() {
        var mapRequest = manyWeightedOutputs();
        data.source = data.create(mapRequest);
        data.seedStock();
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var outputs = mapRequest.getOutput().stream().map(row -> new ManufacturingRunRequest.Output(
                row.getResourceId(), data.marker + "-weighted-" + row.getResourceId())).toList();
        var request = new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(data.source.getId(),
                BigDecimal.valueOf(3), LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")), outputs,
                mapRequest.getInput(), List.of())));
        var response = data.post(request, UserRole.ADMIN, data.location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var id = response.jsonPath().getLong("[0].id");
        var persisted = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN, null, id, data.location.getId());
        assertThat(persisted.statusCode()).isEqualTo(200);
        assertThat(persisted.jsonPath().getList("outputs.resource.id", Long.class))
                .containsExactlyInAnyOrderElementsOf(outputs.stream().map(ManufacturingRunRequest.Output::resourceId).toList());
        assertThat(persisted.jsonPath().getList("outputs.totalAmount", Double.class)).containsOnly(3.0);
        var batchIds = outputs.stream().map(data::batch).map(batch -> {
            assertThat(batch.getAmount()).isEqualTo(3.0);
            return batch.getBatchUuid();
        }).toList();
        assertThat(batchIds).hasSize(10).doesNotContainNull().doesNotHaveDuplicates();
        var after = data.stock(data.location.getId());
        for (var output : outputs) assertThat(after.amountOf(output.resourceId())).isEqualTo(before.amountOf(output.resourceId()) + 3);
        assertThat(after.amountOf(data.raw.getId())).isEqualTo(before.amountOf(data.raw.getId()) - 3);
        assertThat(after.amountOf(data.unused.getId())).isEqualTo(before.amountOf(data.unused.getId()));
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        var catalog = data.weightedResources();
        var inventory = new com.erp.fixtures.InventoryFixture(testContext, apiExecutor);
        var surfaces = new LinkedHashMap<String, List<ResourceResponse>>();
        surfaces.put("catalog", catalog);
        for (boolean hierarchy : List.of(false, true)) {
            var rows = hierarchy ? inventory.getHierarchyInventory(data.location.getId(), UserRole.ADMIN)
                    : inventory.getMultiLocationInventory(UserRole.ADMIN, data.location.getId().toString());
            assertThat(rows.statusCode()).isEqualTo(200);
            surfaces.put("inventory hierarchy=" + hierarchy, rows.jsonPath()
                    .getList("content", com.erp.models.response.MultiLocationStorageItemResponse.class)
                    .stream().map(com.erp.models.response.MultiLocationStorageItemResponse::getResource).toList());
        }
        var softly = new org.assertj.core.api.SoftAssertions();
        for (var row : mapRequest.getOutput()) {
            long grams = row.getWeightSpec().getMinWeight().add(row.getWeightSpec().getMaxWeight()).divide(BigDecimal.TWO).longValueExact();
            for (var surface : surfaces.entrySet()) {
                var resource = surface.getValue().stream().filter(r -> r.getId().equals(row.getResourceId())).findFirst().orElseThrow();
                softly.assertThat(resource.getProductWeight()).as("%s grams for %s", surface.getKey(), row.getResourceId()).isEqualTo(grams);
                softly.assertThat(resource.getProductWeightSource()).as("%s source for %s", surface.getKey(), row.getResourceId()).isEqualTo("TECH_MAP");
            }
        }
        Allure.addAttachment("Ten weighted outputs persisted", persisted.asString());
        data.cleanupProductions();
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        data.assertSiblingUnchanged();
        softly.assertAll();
    }

    private TechnologicalMapRequest manyWeightedOutputs() {
        var resources = data.outputResources(10);
        var outputs = new ArrayList<ResourceUsageRequest>();
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < resources.size(); i++) {
            BigDecimal base = BigDecimal.valueOf((i + 1) * 100L);
            var row = new ResourceUsageRequest(resources.get(i).getId(), 1.0);
            row.setWeightSpec(WeightSpec.builder().minWeight(base.add(new BigDecimal("0.25")))
                    .maxWeight(base.add(new BigDecimal("1.75"))).build());
            total = total.add(base.add(BigDecimal.ONE));
            outputs.add(row);
        }
        var request = data.mapRequest("ten-weighted-outputs", data.raw, outputs);
        request.getInput().getFirst().setWeightSpec(WeightSpec.builder().weight(total).build());
        return request;
    }

    @Test @TestCaseId("TC-TM-MO-API-015")
    @Description("Погоджено 26.11: min/max задають вагу ОДНІЄЇ штуки. 10 виходів із нормами 1..10. Вага входу дорівнює сумі midpoint*amount, POST має приймати коректний масовий баланс. Відомий дефект: dev повертає 400 замість 200, бо валідатор підсумовує межі без множення на amount.")
    public void tenOutputWeightBalanceUsesEachQuantity() {
        var request = manyWeightedOutputs();
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < request.getOutput().size(); i++) {
            var row = request.getOutput().get(i);
            row.setAmount(BigDecimal.valueOf(i + 1));
            total = total.add(row.getWeightSpec().getMinWeight().add(row.getWeightSpec().getMaxWeight())
                    .divide(BigDecimal.TWO).multiply(row.getAmount()));
        }
        request.getInput().getFirst().getWeightSpec().setWeight(total);
        var saved = data.create(request);
        assertWeights(saved.getId(), request);
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-API-016")
    @Description("Погоджено: вага одиниці=(min+max)/2 без ділення на норму виходу. 10 виходів, норми 1..10, межі [10*i,1000*i], вхід 5000 г вкладається у правильні та поточні помилкові сумарні межі. Відомий дефект: dev повертає всім 505 г замість 505*i, помилково ділячи середнє на норму.")
    public void tenOutputUnitWeightsAreNotDividedByQuantities() {
        var request = manyWeightedOutputs();
        for (int i = 0; i < request.getOutput().size(); i++) {
            var row = request.getOutput().get(i);
            row.setAmount(BigDecimal.valueOf(i + 1));
            row.setWeightSpec(WeightSpec.builder().minWeight(BigDecimal.valueOf(10L * (i + 1)))
                    .maxWeight(BigDecimal.valueOf(1000L * (i + 1))).build());
        }
        request.getInput().getFirst().getWeightSpec().setWeight(BigDecimal.valueOf(5000));
        var before = data.stock(data.location.getId());
        var saved = data.create(request);
        assertWeights(saved.getId(), request);
        var catalog = data.weightedResources();
        var softly = new org.assertj.core.api.SoftAssertions();
        for (int i = 0; i < request.getOutput().size(); i++) {
            var row = request.getOutput().get(i);
            var resource = catalog.stream().filter(r -> r.getId().equals(row.getResourceId())).findFirst().orElseThrow();
            softly.assertThat(resource.getProductWeight()).as("Output %s, amount=%s, per-item grams", i + 1, row.getAmount())
                    .isEqualTo(505L * (i + 1));
        }
        Allure.addAttachment("Catalogue unit weights for norms 1..10", catalog.toString());
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        data.assertSiblingUnchanged();
        softly.assertAll();
    }

    private void assertWeights(long id, TechnologicalMapRequest expected) {
        var saved = data.maps.getById(UserRole.ADMIN, id, data.location.getId());
        assertThat(saved.getOutput()).hasSize(expected.getOutput().size());
        for (var row : expected.getOutput()) {
            var actual = saved.getOutput().stream().filter(r -> r.getResource().getId().equals(row.getResourceId())).findFirst().orElseThrow();
            assertThat(actual.getAmount()).isEqualTo(row.getAmount().doubleValue());
            assertThat(actual.getWeightSpec()).usingRecursiveComparison()
                    .withComparatorForType(BigDecimal::compareTo, BigDecimal.class).isEqualTo(row.getWeightSpec());
        }
        Allure.addAttachment("Weighted map readback " + id, saved.toString());
    }

    @Test @TestCaseId("TC-TM-MO-API-001")
    @Description("POST як форма: input[лист], output[A=2,B=3], storageIds власної локації. GET; PUT snapshot зі зміненою нормою B; GET нової та попередньої версій, незмінна сусідня карта.")
    public void persistAndVersionBothOutputs() {
        data.ensureSource();
        var saved = data.maps.getById(UserRole.ADMIN, data.source.getId(), data.location.getId());
        assertThat(saved.getOutput()).extracting(row -> row.getResource().getId())
                .containsExactlyInAnyOrder(data.first.getId(), data.second.getId());
        assertThat(saved.getOutput()).extracting(row -> row.getAmount()).containsExactlyInAnyOrder(2.0, 3.0);
        var request = TechnologicalMapDataFactory.fromExisting(saved).saveMode("MINOR").build();
        request.getOutput().stream().filter(row -> row.getResourceId().equals(data.second.getId()))
                .findFirst().orElseThrow().setAmount(java.math.BigDecimal.valueOf(4));
        var response = Allure.step("PUT збереженого snapshot зі зміною другого виходу", () -> apiExecutor.execute(
                ApiEndpointDefinition.TECH_MAP_UPDATE_NAME, UserRole.ADMIN, request, saved.getId()));
        data.trackMap(response);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var next = response.as(TechnologicalMapResponse.class);
        assertThat(next.getId()).isNotEqualTo(saved.getId());
        assertThat(next.getGroupId()).isEqualTo(saved.getGroupId());
        assertThat(next.getVersion()).isEqualTo(saved.getVersion() + 1);
        var reread = data.maps.getById(UserRole.ADMIN, next.getId(), data.location.getId());
        assertThat(reread.getOutput()).anySatisfy(row -> {
            assertThat(row.getResource().getId()).isEqualTo(data.second.getId());
            assertThat(row.getAmount()).isEqualTo(4.0);
        });
        assertThat(data.maps.getById(UserRole.ADMIN, saved.getId(), data.location.getId()))
                .usingRecursiveComparison().isEqualTo(saved);
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-API-002")
    @Description("POST і PUT відхиляють прямий цикл лист → A+лист і непрямий цикл через B у лист → A+B, B → C. Збережені карти та версії незмінні.")
    public void rejectCyclesThroughSecondOutput() {
        data.ensureSource();
        Allure.step("Відхилити прямий цикл через другий вихід під час створення й редагування", () -> {
            var outputs = List.of(new ResourceUsageRequest(data.first.getId(), 2.0),
                    new ResourceUsageRequest(data.raw.getId(), 1.0));
            var loop = data.mapRequest("direct-cycle", data.raw, outputs);
            var create = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_CREATE, UserRole.ADMIN, loop);
            data.trackMap(create);
            assertThat(create.statusCode()).as("POST direct cycle: %s", create.asString()).isEqualTo(400);
            assertThat(data.maps.getActiveTechMapsByName(data.location.getId(), UserRole.ADMIN, loop.getName())).isEmpty();

            var change = TechnologicalMapDataFactory.fromExisting(data.source).saveMode("MINOR").build();
            change.setOutput(outputs);
            var edit = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_UPDATE_NAME, UserRole.ADMIN, change, data.source.getId());
            data.trackMap(edit);
            assertThat(edit.statusCode()).as("PUT direct cycle: %s", edit.asString()).isEqualTo(400);
            assertThat(data.maps.getById(UserRole.ADMIN, data.source.getId(), data.location.getId()))
                    .usingRecursiveComparison().isEqualTo(data.source);
        });
        var step = data.create(data.mapRequest("B-to-C", data.second,
                List.of(new ResourceUsageRequest(data.bridge.getId(), 1.0))));
        var cyclic = data.mapRequest("C-to-sheet", data.bridge,
                List.of(new ResourceUsageRequest(data.raw.getId(), 1.0)));
        var rejected = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_CREATE, UserRole.ADMIN, cyclic);
        data.trackMap(rejected);
        assertThat(rejected.statusCode()).as("Cycle rejected: %s", rejected.asString()).isEqualTo(400);
        assertThat(rejected.asString()).containsIgnoringCase("цикл");
        assertThat(data.maps.getActiveTechMapsByName(data.location.getId(), UserRole.ADMIN, cyclic.getName())).isEmpty();
        var snapshot = TechnologicalMapDataFactory.fromExisting(step).saveMode("MINOR").build();
        snapshot.setOutput(List.of(new ResourceUsageRequest(data.raw.getId(), 1.0)));
        var update = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_UPDATE_NAME, UserRole.ADMIN, snapshot, step.getId());
        data.trackMap(update);
        assertThat(update.statusCode()).as("PUT cycle: %s", update.asString()).isEqualTo(400);
        assertThat(data.maps.getById(UserRole.ADMIN, step.getId(), data.location.getId()))
                .usingRecursiveComparison().isEqualTo(step);
        assertThat(data.maps.getById(UserRole.ADMIN, data.source.getId(), data.location.getId()))
                .usingRecursiveComparison().isEqualTo(data.source);
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-API-003")
    @Description("Реальний frontend payload: amountOfTechMapRuns=3, outputs[{A,batchA},{B,batchB}], inputs з нормою 1 і вибраним batchUuid. GET outputs і партій; raw −3 лише з вибраної партії, A +6, B +9; DELETE повертає початкові залишки.")
    public void manufactureBothOutputsAndReverseStock() {
        data.ensureSource(); data.seedStock();
        String unselectedNumber = data.marker + "-raw";
        String selectedNumber = data.marker + "-raw-selected";
        data.receiveRawBatch(11, selectedNumber);
        data.setManualRawBatchSelection(true);
        var selected = data.rawBatch(selectedNumber);
        var unselected = data.rawBatch(unselectedNumber);
        assertThat(selected.getAmount()).isEqualTo(11.0);
        assertThat(unselected.getAmount()).isEqualTo(30.0);
        assertThat(selected.getBatchUuid()).isNotNull().isNotEqualTo(unselected.getBatchUuid());
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var draft = data.request("three-runs", 3);
        var item = draft.items().getFirst();
        var input = item.inputs().getFirst().toBuilder().batchUuid(selected.getBatchUuid()).build();
        var selectedDraft = new ManufacturingRunRequest(draft.shift(), List.of(new ManufacturingRunRequest.Item(
                item.techMapId(), item.amountOfTechMapRuns(), item.date(), item.outputs(), List.of(input), item.alternativeInputs())));
        var request = data.withSuggestedBatches(selectedDraft);
        var response = data.post(request, UserRole.ADMIN, data.location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertThat(response.jsonPath().getList("id")).hasSize(1);
        data.assertSaved(((Number) response.jsonPath().getList("id").getFirst()).longValue(), request);
        data.assertDelta(before, 3);
        assertThat(data.rawBatch(selectedNumber).getAmount()).isEqualTo(8.0);
        assertThat(data.rawBatch(unselectedNumber).getAmount()).isEqualTo(30.0);
        assertThat(data.batch(request.items().getFirst().outputs().stream()
                .filter(output -> output.resourceId().equals(data.first.getId())).findFirst().orElseThrow()).getAmount()).isEqualTo(6.0);
        assertThat(data.batch(request.items().getFirst().outputs().stream()
                .filter(output -> output.resourceId().equals(data.second.getId())).findFirst().orElseThrow()).getAmount()).isEqualTo(9.0);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        data.cleanupProductions();
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        assertThat(data.rawBatch(selectedNumber).getAmount()).isEqualTo(11.0);
        assertThat(data.rawBatch(unselectedNumber).getAmount()).isEqualTo(30.0);
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-API-009")
    @Description("Статистика виробництва: A=6, B=9 з одного запису, витрати листа=3 один раз, timeline має обидва продукти. Фільтр B повертає лише B.")
    public void bothOutputsAppearInProductionAnalytics() {
        var run = createReportProduction();
        var filters = reportFilters(run.date(), run.date(), data.location.getId());
        var outputs = Map.of(data.first.getId(), 6, data.second.getId(), 9);
        var output = readReport(ApiEndpointDefinition.PRODUCTION_ASSEMBLY_OUTPUT_GET, filters);
        assertResourceAmounts(output, "totalAmount", outputs);
        for (JsonNode row : output) {
            assertSingleReportOperation(row, run.id(), outputs.get(row.path("resourceId").asLong()));
        }

        var input = readReport(ApiEndpointDefinition.PRODUCTION_ASSEMBLY_INPUT_GET, filters);
        assertResourceAmounts(input, "totalAmount", Map.of(data.raw.getId(), 3));
        var operation = assertSingleReportOperation(input.get(0), run.id(), 3);
        assertResourceAmounts(operation.path("products"), "amount", outputs);

        filters.put("resourceIds", List.of(data.first.getId(), data.second.getId()));
        var timeline = readReport(ApiEndpointDefinition.PRODUCTION_ASSEMBLY_TIMELINE_GET, filters);
        assertThat(timeline.size()).isEqualTo(1);
        var day = timeline.get(0);
        assertThat(day.path("date").asText()).isEqualTo(run.date().toString());
        assertResourceAmounts(day.path("resources"), "amount", outputs);
        assertThat(day.path("amounts").size()).isEqualTo(1);
        assertThat(day.path("amounts").get(0).path("amount").decimalValue()).isEqualByComparingTo("15");

        filters.put("resourceIds", List.of(data.second.getId()));
        assertResourceAmounts(readReport(ApiEndpointDefinition.PRODUCTION_ASSEMBLY_OUTPUT_GET, filters),
                "totalAmount", Map.of(data.second.getId(), 9));
        assertThat(readReport(ApiEndpointDefinition.PRODUCTION_ASSEMBLY_OUTPUT_GET,
                reportFilters(run.date(), run.date(), data.control.getId())).isEmpty()).isTrue();
    }

    @Test @TestCaseId("TC-TM-MO-API-010")
    @Description("Добовий звіт власної локації містить A=6, B=9 і точні залишки в категорії звіту, зокрема листів=27; сусідня локація порожня.")
    public void dailyReportIncludesBothOutputsAndStock() {
        data.useDailyReportStockCategory();
        createReportProduction();
        var report = readReport(ApiEndpointDefinition.PRODUCTION_DAILY_REPORT_GET,
                Map.of("parentStorageId", data.location.getId()));
        assertThat(report.path("storageId").asLong()).isEqualTo(data.location.getId());
        assertResourceAmounts(report.path("assemblyItems"), "amount", Map.of(data.first.getId(), 6, data.second.getId(), 9));
        assertResourceAmounts(report.path("stocks"), "amount", Map.of(data.raw.getId(), 27, data.first.getId(), 6,
                data.second.getId(), 9));
        var control = readReport(ApiEndpointDefinition.PRODUCTION_DAILY_REPORT_GET,
                Map.of("parentStorageId", data.control.getId()));
        assertResourceAmounts(control.path("assemblyItems"), "amount", Map.of());
    }

    @Test @TestCaseId("TC-TM-MO-API-011")
    @Description("Excel за датою запису: аркуш виробів A=6, B=9; витрати листа=3. Під час експорту за попередній день обидва аркуші містять лише заголовки.")
    public void productionWorkbookIncludesBothOutputsAndSingleRawDebit() {
        var run = createReportProduction();
        String products = "Виготовлення - За виробами";
        String expenses = "Виготовлення - Витрати";
        var workbook = exportReport(reportFilters(run.date(), run.date(), data.location.getId()));
        assertWorkbookAmounts(workbook.get(products), Map.of(data.first.getName(), 6, data.second.getName(), 9));
        assertWorkbookAmounts(workbook.get(expenses), Map.of(data.raw.getName(), 3));

        LocalDate otherDay = run.date().minusDays(1);
        var empty = exportReport(reportFilters(otherDay, otherDay, data.location.getId()));
        assertWorkbookAmounts(empty.get(products), Map.of());
        assertWorkbookAmounts(empty.get(expenses), Map.of());
    }

    private record ReportProduction(long id, LocalDate date) { }

    private ReportProduction createReportProduction() {
        data.ensureSource();
        data.seedStock();
        var before = data.stock(data.location.getId());
        var request = data.request("report", 3);
        var saved = data.post(request, UserRole.ADMIN, data.location.getId());
        assertThat(saved.statusCode()).as(saved.asString()).isEqualTo(200);
        long id = saved.jsonPath().getLong("[0].id");
        data.assertSaved(id, request);
        data.assertDelta(before, 3);
        return new ReportProduction(id, request.items().getFirst().date());
    }

    private Map<String, Object> reportFilters(LocalDate from, LocalDate to, long storageId) {
        return new LinkedHashMap<>(Map.of("parentStorageId", storageId, "storageIds", List.of(storageId),
                "fromDate", from.toString(), "toDate", to.toString()));
    }

    private JsonNode readReport(ApiEndpointDefinition endpoint, Map<String, Object> filters) {
        var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, filters);
        assertThat(response.statusCode()).as("%s: %s", endpoint, response.asString()).isEqualTo(200);
        Allure.addAttachment(endpoint.name(), "application/json", response.asString());
        return response.as(JsonNode.class);
    }

    private static void assertResourceAmounts(JsonNode rows, String amountField, Map<Long, Integer> expected) {
        assertThat(rows.isArray()).as("Report rows: %s", rows).isTrue();
        var actual = new LinkedHashMap<Long, BigDecimal>();
        for (JsonNode row : rows) {
            long id = row.path("resourceId").asLong();
            assertThat(row.path(amountField).isNumber()).as("Numeric %s: %s", amountField, row).isTrue();
            assertThat(actual.put(id, row.path(amountField).decimalValue())).as("Duplicate resource %s", id).isNull();
        }
        assertThat(actual.keySet()).isEqualTo(expected.keySet());
        expected.forEach((id, amount) -> assertThat(actual.get(id)).as("Amount for resource %s", id)
                .isEqualByComparingTo(BigDecimal.valueOf(amount)));
    }

    private JsonNode assertSingleReportOperation(JsonNode row, long id, int amount) {
        assertThat(row.path("count").asInt()).isEqualTo(1);
        var operations = row.path("operations");
        assertThat(operations.size()).isEqualTo(1);
        var operation = operations.get(0);
        assertThat(operation.path("productionProcessId").asLong()).isEqualTo(id);
        assertThat(operation.path("storageId").asLong()).isEqualTo(data.location.getId());
        assertThat(operation.path("totalAmount").isNumber()).isTrue();
        assertThat(operation.path("totalAmount").decimalValue()).isEqualByComparingTo(BigDecimal.valueOf(amount));
        return operation;
    }

    private Map<String, List<List<String>>> exportReport(Map<String, Object> filters) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.PRODUCTION_ANALYTIC_EXPORT_GET,
                UserRole.ADMIN, filters);
        assertThat(response.statusCode()).isEqualTo(200);
        var workbook = XlsxWorkbookReader.sheets(response.asByteArray());
        Allure.addAttachment("Production workbook rows", workbook.toString());
        return workbook;
    }

    private static void assertWorkbookAmounts(List<List<String>> rows, Map<String, Integer> expected) {
        assertThat(rows).isNotEmpty();
        var header = rows.getFirst();
        int resourceColumn = XlsxWorkbookReader.columnIndex(header, "Ресурс");
        int amountColumn = XlsxWorkbookReader.columnIndex(header, "Обсяг");
        var actual = new LinkedHashMap<String, BigDecimal>();
        for (var row : rows.subList(1, rows.size())) {
            String name = row.get(resourceColumn);
            var amount = new BigDecimal(row.get(amountColumn).replaceAll("[\\p{Z}\\s]", "").replace(',', '.'));
            assertThat(actual.put(name, amount)).as("Duplicate workbook row for %s", name).isNull();
        }
        assertThat(actual.keySet()).isEqualTo(expected.keySet());
        expected.forEach((name, amount) -> assertThat(actual.get(name)).as("Workbook volume for %s", name)
                .isEqualByComparingTo(BigDecimal.valueOf(amount)));
    }

    @Test @TestCaseId("TC-TM-MO-API-004")
    @Description("Зі збереженого snapshot: пропущений вихід B, дубль A, підмінений B, нуль запусків. Для кожного POST очікуємо validation 400; склад, партії та журнал не змінюються.")
    public void invalidOutputSetsAreAtomic() {
        data.ensureSource(); data.seedStock();
        var valid = data.request("invalid", 1);
        var item = valid.items().getFirst();
        var variants = List.of(List.of(item.outputs().getFirst()),
                List.of(item.outputs().getFirst(), item.outputs().getFirst()),
                List.of(item.outputs().getFirst(), new ManufacturingRunRequest.Output(data.unused.getId(), data.marker + "-unknown")));
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var journal = journalIds();
        for (var outputs : variants) {
            var invalid = new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(item.techMapId(),
                    item.amountOfTechMapRuns(), item.date(), outputs, item.inputs(), item.alternativeInputs())));
            assertThat(data.post(invalid, UserRole.ADMIN, data.location.getId()).statusCode()).isEqualTo(400);
            assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
            assertThat(journalIds()).isEqualTo(journal);
        }
        assertThat(data.post(data.request("zero", 0), UserRole.ADMIN, data.location.getId()).statusCode()).isEqualTo(400);
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        assertThat(journalIds()).isEqualTo(journal);
    }

    private List<Long> journalIds() {
        var response = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_ALL_BY_STORE_ID,
                UserRole.ADMIN, String.valueOf(data.location.getId()));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content.id", Long.class);
    }

    private record Outcome(long start, long end, Response response) { }

    @Test @TestCaseId("TC-TM-MO-API-005")
    @Description("Два сумісні запити зі спільного snapshot і партіями A/B. Latch запускає POST одночасно; фактичне клієнтське перекриття обов'язкове. GET обох записів; raw -2,A +4,B +6; контрольний склад незмінний. Перекриття транзакцій БД не доведене.")
    public void concurrentCompatibleProductionKeepsBothOutputs() throws Exception {
        data.ensureSource(); data.seedStock();
        var request = data.withSuggestedBatches(data.request("concurrent", 1));
        var secondRequest = data.withSuggestedBatches(data.request("concurrent", 1));
        assertThat(secondRequest.items().getFirst().outputs()).isEqualTo(request.items().getFirst().outputs());
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var outcomes = race(request, secondRequest);
        var ids = new ArrayList<Long>();
        for (var outcome : outcomes) {
            assertThat(outcome.response().statusCode()).as(outcome.response().asString()).isEqualTo(200);
            var id = ((Number) outcome.response().jsonPath().getList("id").getFirst()).longValue();
            ids.add(id);
            data.assertSaved(id, request);
        }
        assertThat(ids).doesNotHaveDuplicates();
        data.assertDelta(before, 2);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        data.cleanupProductions();
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());

        // The two competing requests need 40 sheets, but together have only 30.
        var first = data.request("conflict-1", 20);
        var second = data.request("conflict-2", 20);
        var competing = race(first, second);
        assertThat(competing).filteredOn(value -> value.response().statusCode() == 200).hasSize(1);
        for (int i = 0; i < competing.size(); i++) {
            var result = competing.get(i).response();
            if (result.statusCode() == 200) {
                data.assertSaved(((Number) result.jsonPath().getList("id").getFirst()).longValue(), i == 0 ? first : second);
            } else {
                assertThat(result.statusCode()).as(result.asString()).isIn(400, 409);
            }
        }
        assertThat(journalIds()).hasSize(1);
        data.assertDelta(before, 20);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
    }

    private List<Outcome> race(ManufacturingRunRequest request, ManufacturingRunRequest secondRequest) throws Exception {
        journalIds(); // Warm the ADMIN session before the barrier.
        var pool = Executors.newFixedThreadPool(2);
        var ready = new CountDownLatch(2);
        var start = new CountDownLatch(1);
        var futures = new ArrayList<Future<Outcome>>();
        try {
            for (var body : List.of(request, secondRequest)) futures.add(pool.submit(() -> {
                ready.countDown();
                if (!start.await(20, TimeUnit.SECONDS)) throw new IllegalStateException("Race barrier timed out");
                long begin = System.nanoTime();
                var response = data.post(body, UserRole.ADMIN, data.location.getId());
                return new Outcome(begin, System.nanoTime(), response);
            }));
            assertThat(ready.await(20, TimeUnit.SECONDS)).isTrue();
            start.countDown();
            var outcomes = new ArrayList<Outcome>();
            for (var future : futures) outcomes.add(future.get(90, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent POST timing", outcomes.stream()
                    .map(value -> value.start() + ".." + value.end() + " HTTP " + value.response().statusCode()).toList().toString());
            assertThat(Math.max(outcomes.get(0).start(), outcomes.get(1).start()))
                    .isLessThan(Math.min(outcomes.get(0).end(), outcomes.get(1).end()));
            return outcomes;
        } finally {
            start.countDown(); pool.shutdown();
            assertThat(pool.awaitTermination(100, TimeUnit.SECONDS)).as("All responses tracked before cleanup").isTrue();
        }
    }

    @Test @TestCaseId("TC-TM-MO-API-006")
    @Description("Динамічний BUSINESS_UNIT_OWNER має доступ тільки до створеної work-локації. POST виробництва на чужу control →403, на work →200 з обома виходами. Повторний GET та ізоляція залишків.")
    public void foreignLocationWriteIsForbidden() {
        data.ensureSource(); data.seedStock(); data.bindOwner(getPlaywrightSessionProvider());
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var request = data.request("owner", 1);
        assertThat(data.post(request, UserRole.DYNAMIC_LOCATION_OWNER, data.control.getId()).statusCode()).isEqualTo(403);
        assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
        var accepted = data.post(request, UserRole.DYNAMIC_LOCATION_OWNER, data.location.getId());
        assertThat(accepted.statusCode()).as(accepted.asString()).isEqualTo(200);
        data.assertSaved(((Number) accepted.jsonPath().getList("id").getFirst()).longValue(), request);
        data.assertDelta(before, 1);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
    }

    @Test @TestCaseId("TC-TM-MO-API-007")
    @Description("PUT payload форми редагування, зібраний із GET. Зміна запусків 2 → 3 → 1 перераховує обидва виходи та сировину, UUID партій сталі. Підміна номера другої партії відхиляється атомарно.")
    public void editRunsKeepsBothBatchIdentities() {
        data.ensureSource();
        data.seedStock();
        var baseline = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var original = data.withSuggestedBatches(data.request("edit", 2));
        long id = createRecord(original);
        data.assertSaved(id, original);
        var snapshot = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                null, id, data.location.getId());
        assertThat(snapshot.statusCode()).isEqualTo(200);
        var outputs = readOutputPairs(snapshot);
        var uuids = outputs.stream().map(output -> data.batch(output).getBatchUuid()).toList();
        var item = original.items().getFirst();
        for (int runs : List.of(3, 1)) {
            var response = updateRecord(id, snapshot, runs, outputs);
            assertThat(response.statusCode()).as("PUT at %s runs: %s", runs, response.asString()).isEqualTo(200);
            var expected = new ManufacturingRunRequest(original.shift(), List.of(new ManufacturingRunRequest.Item(
                    item.techMapId(), BigDecimal.valueOf(runs), item.date(), outputs, item.inputs(), item.alternativeInputs())));
            data.assertSaved(id, expected);
            data.assertDelta(baseline, runs);
            assertThat(outputs.stream().map(output -> data.batch(output).getBatchUuid()).toList()).isEqualTo(uuids);
        }
        var beforeReject = data.stock(data.location.getId());
        var invalidOutputs = outputs.stream().map(output -> output.resourceId().equals(data.second.getId())
                ? new ManufacturingRunRequest.Output(output.resourceId(), data.marker + "-renumbered") : output).toList();
        var rejected = updateRecord(id, snapshot, 4, invalidOutputs);
        assertThat(rejected.statusCode()).as(rejected.asString()).isIn(400, 409);
        var saved = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_GET_BY_ID, UserRole.ADMIN, null, id, data.location.getId());
        assertThat(saved.statusCode()).isEqualTo(200);
        assertThat(readOutputPairs(saved)).containsExactlyInAnyOrderElementsOf(outputs);
        assertThat(data.stock(data.location.getId())).isEqualTo(beforeReject);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        assertThat(journalIds()).containsExactly(id);
    }

    @Test @TestCaseId("TC-TM-MO-API-008")
    @Description("Для A і B відтворити пошук виготовлень та вже прив'язаних ID як форма браку. Створити брак кожного виробу: лише його партія і залишок зменшуються. Партії іншого виготовлення не змінюються. Надлишок B відхиляється навіть при достатньому запасі B з іншої партії.")
    public void defectUsesSelectedOutputBatchOnly() {
        data.ensureSource();
        data.seedStock();
        var produced = data.request("defect-target", 2);
        var other = data.request("defect-control", 1);
        long targetId = createRecord(produced);
        long controlId = createRecord(other);
        var item = produced.items().getFirst();
        var controlOutputs = other.items().getFirst().outputs();
        var before = data.stock(data.location.getId());
        var controlStock = data.stock(data.control.getId());
        var targetAmounts = item.outputs().stream().map(output -> data.batch(output).getAmount()).toList();
        var controlAmounts = controlOutputs.stream().map(output -> data.batch(output).getAmount()).toList();
        var defectJournal = data.defectJournalIds();
        var beyond = defectRequest(targetId, item, data.second.getId(), 7);
        var rejected = data.postDefect(beyond);
        assertThat(rejected.statusCode()).as(rejected.asString()).isIn(400, 409);
        assertThat(data.defectJournalIds()).isEqualTo(defectJournal);
        assertThat(data.stock(data.location.getId())).isEqualTo(before);

        for (int i = 0; i < item.outputs().size(); i++) {
            var output = item.outputs().get(i);
            var sibling = item.outputs().get(1 - i);
            var targetBatch = data.batch(output);
            String product = output.resourceId().equals(data.first.getId()) ? data.first.getName() : data.second.getName();
            var available = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.PRODUCTION_GET_JOURNAL_PAGE,
                    UserRole.ADMIN, Map.of("storageIds", data.location.getId(), "startDate", item.date().toString(),
                            "endDate", item.date().toString(), "product", product, "isProductStrictMatch", true,
                            "page", 0, "size", 50, "sort", "date,time,desc"));
            assertThat(available.statusCode()).as(available.asString()).isEqualTo(200);
            assertThat(available.jsonPath().getList("content.id", Long.class)).containsExactlyInAnyOrder(targetId, controlId);
            assertThat(linkedDefectProductions(output.resourceId(), item)).isEmpty();
            var defect = data.postDefect(defectRequest(targetId, item, output.resourceId(), 1));
            assertThat(defect.statusCode()).as(defect.asString()).isEqualTo(200);
            long defectId = defect.as(DefectResponse.class).getId();
            var read = apiExecutor.execute(ApiEndpointDefinition.DEFECT_GET_BY_ID, UserRole.ADMIN,
                    null, defectId, data.location.getId());
            assertThat(read.statusCode()).isEqualTo(200);
            var saved = read.as(DefectResponse.class);
            assertThat(saved.getProductionProcessId()).isEqualTo(targetId);
            assertThat(saved.getResource().getId()).isEqualTo(output.resourceId());
            assertThat(saved.getAmount()).isEqualByComparingTo(BigDecimal.ONE);
            assertThat(linkedDefectProductions(output.resourceId(), item)).containsExactly(targetId);
            assertThat(data.batch(output).getBatchUuid()).isEqualTo(targetBatch.getBatchUuid());
            assertThat(data.batch(output).getAmount()).isEqualTo(targetAmounts.get(i) - 1);
            assertThat(data.batch(sibling).getAmount()).isEqualTo(targetAmounts.get(1 - i));
            assertThat(controlOutputs.stream().map(line -> data.batch(line).getAmount()).toList()).isEqualTo(controlAmounts);
            var stock = data.stock(data.location.getId());
            assertThat(stock.amountOf(output.resourceId())).isEqualTo(before.amountOf(output.resourceId()) - 1);
            assertThat(stock.amountOf(sibling.resourceId())).isEqualTo(before.amountOf(sibling.resourceId()));
            assertThat(stock.amountOf(data.raw.getId())).isEqualTo(before.amountOf(data.raw.getId()));
            data.deleteDefect(defectId);
            assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
            assertThat(data.batch(output).getAmount()).isEqualTo(targetAmounts.get(i));
            assertThat(linkedDefectProductions(output.resourceId(), item)).isEmpty();
        }
        assertThat(data.stock(data.control.getId())).isEqualTo(controlStock);
        assertThat(journalIds()).containsExactlyInAnyOrder(targetId, controlId);
    }

    private long createRecord(ManufacturingRunRequest request) {
        var response = data.post(request, UserRole.ADMIN, data.location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        return response.jsonPath().getList("id", Long.class).getFirst();
    }

    private List<ManufacturingRunRequest.Output> readOutputPairs(Response response) {
        List<Long> ids = response.jsonPath().getList("outputs.resource.id", Long.class);
        List<String> batches = response.jsonPath().getList("outputs.batchNumber", String.class);
        assertThat(ids).hasSize(2);
        assertThat(batches).hasSize(2);
        return List.of(new ManufacturingRunRequest.Output(ids.get(0), batches.get(0)),
                new ManufacturingRunRequest.Output(ids.get(1), batches.get(1)));
    }

    private Response updateRecord(long id, Response snapshot, int runs, List<ManufacturingRunRequest.Output> outputs) {
        var inputs = snapshot.jsonPath().getList("input.findAll { it.groupId == null }.resource.id", Long.class)
                .stream().map(resourceId -> new ManufacturingRunRequest.EditInput(resourceId, null)).toList();
        var item = new ManufacturingRunRequest.EditItem(Long.toString(id), snapshot.jsonPath().getString("technologicalMap.id"),
                BigDecimal.valueOf(runs), LocalDate.parse(snapshot.jsonPath().getString("date").split("T")[0]), null, outputs, inputs);
        return apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_PUT_UPDATE, UserRole.ADMIN,
                new ManufacturingRunRequest.Update(null, List.of(item)), id, data.location.getId());
    }

    private DefectRequest defectRequest(long id, ManufacturingRunRequest.Item item, Long resourceId, int amount) {
        return DefectRequest.builder().type(DefectType.PRODUCTION).date(item.date()).storageId(data.location.getId())
                .resourceId(resourceId).productionProcessId(id).amount(BigDecimal.valueOf(amount))
                .description(data.marker + "-production-defect").build();
    }

    private List<Long> linkedDefectProductions(Long resourceId, ManufacturingRunRequest.Item item) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.DEFECT_GET_LINKED_PRODUCTION_IDS,
                UserRole.ADMIN, DefectQuery.builder().storageId(data.location.getId()).build()
                        .toLinkedQueryParams(resourceId, item.date()));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("", Long.class);
    }
}
