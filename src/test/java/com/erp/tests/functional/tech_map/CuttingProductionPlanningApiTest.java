package com.erp.tests.functional.tech_map;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.EmployeeFixture;
import com.erp.fixtures.PlanningEquipmentFixture;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@Feature("REQ-MFG-CUTTING")
public class CuttingProductionPlanningApiTest extends BaseFunctionalTest {
    private static final UserRole ADMIN = UserRole.ADMIN;
    private TechMapMultiOutputFixture data;
    private PlanningEquipmentFixture equipment;
    private EmployeeFixture employees;
    private Long equipmentId, shiftId, employeeId, planId;
    private final List<Long> operations = new ArrayList<>();
    private boolean targetsSaved;
    private LocalDate monday;
    private YearMonth month;

    @Test @TestCaseId("TC-TM-CUT-API-004")
    public void operationPersistsOnlyMatchingActiveCuttingPatterns() {
        prepareLocations();
        prepareEquipment();
        var first = partMap("part-a", data.first.getId());
        var wrongPart = partMap("other-part", data.bridge.getId());
        var cutting = data.create(data.sourceRequest().toBuilder().type("CUTTING").build());
        var pattern = pattern(cutting);
        var saved = saveOperation(first, cutting);
        long operationId = id(saved);
        var snapshot = call(PLANNING_OPERATION_LIST, null, work()).jsonPath().getList("", Map.class);
        assertThat(snapshot).extracting(row -> number(row.get("id"))).containsExactly(operationId);
        var revision = operation(first, List.of(pattern));

        assertInvalidOperation(Map.of("id", operationId, "name", revision.get("name"),
                "techMapGroupId", first.getGroupId(), "operationType", "EQUIPMENT",
                "cuttingPatterns", List.of(pattern, pattern)));
        assertInvalidOperation(operation(wrongPart, List.of(pattern)));
        assertInvalidOperation(operation(first, List.of(pattern(data.sibling))));

        assertThat(call(PLANNING_OPERATION_LIST, null, work()).jsonPath().getList("", Map.class))
                .isEqualTo(snapshot);
        assertThat(call(PLANNING_OPERATION_LIST, null, data.control.getId()).jsonPath().getList("")).isEmpty();
    }

    @Test @TestCaseId("TC-TM-CUT-API-005")
    public void solvesSharedCuttingDemandOnceAndExportsBothParts() throws Exception {
        prepareLocations();
        prepareEquipment();
        prepareCalendar();
        var first = partMap("part-a", data.first.getId());
        var second = partMap("part-b", data.second.getId());
        var cutting = data.create(data.sourceRequest().toBuilder().type("CUTTING").build());
        saveOperation(first, cutting);
        saveOperation(second, cutting);
        saveTargets();
        var before = data.stock(work());
        var control = data.stock(data.control.getId());
        var plan = call(PLANNING_PLAN_CREATE, Map.of("date", monday.toString(), "periodType", "WEEK",
                "overrides", List.of(demand(data.first.getId(), 4), demand(data.second.getId(), 6))), work());
        planId = id(plan);
        assertThat(plan.jsonPath().getList("input.requirements", Map.class))
                .extracting(row -> number(row.get("techMapId")), row -> number(row.get("mandatoryBatches")))
                .containsExactly(tuple(cutting.getId(), 2L));
        assertThat(plan.jsonPath().getList("input.shortages", Map.class))
                .extracting(row -> number(row.get("resourceId")), row -> decimal(row.get("missing")))
                .containsExactly(tuple(data.raw.getId(), new BigDecimal("2")));

        startConcurrentSolve();
        var solved = awaitSolve();
        assertThat(solved.jsonPath().getString("status")).as(solved.asString()).isEqualTo("SOLVED");
        Allure.addAttachment("План розкрою після розрахунку", "application/json", solved.asString(), ".json");
        var tasks = solved.jsonPath().getList("tasks", Map.class);
        assertThat(tasks).isNotEmpty().allSatisfy(task -> {
            assertThat(task).containsEntry("techMapType", "CUTTING").containsEntry("techMapName", cutting.getName());
            assertThat(number(task.get("techMapId"))).isEqualTo(cutting.getId());
            assertThat(number(task.get("equipmentId"))).isEqualTo(equipmentId);
        });
        assertThat(tasks.stream().mapToLong(task -> number(task.get("batches"))).sum()).isEqualTo(2);
        var outputs = solved.jsonPath().getList("tasks.outputs.flatten()", Map.class);
        assertOutput(outputs, data.first.getId(), "4");
        assertOutput(outputs, data.second.getId(), "6");
        assertThat(outputs).extracting(row -> number(row.get("resourceId")))
                .containsOnly(data.first.getId(), data.second.getId());

        var exported = call(PLANNING_PLAN_EXPORT, null, planId, work());
        byte[] bookBytes = exported.asByteArray();
        Allure.addAttachment("Excel плану розкрою", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bookBytes), ".xlsx");
        var workbook = XlsxWorkbookReader.sheets(bookBytes);
        assertThat(workbook).containsKeys("По обладнанню", "По персоналу", "Потреба в постачанні");
        var equipmentRows = workbook.get("По обладнанню");
        assertThat(equipmentRows).anySatisfy(row -> assertThat(row).contains(cutting.getName(), data.first.getName().trim()))
                .anySatisfy(row -> assertThat(row).contains(cutting.getName(), data.second.getName().trim()));
        var staffRows = workbook.get("По персоналу");
        int product = staffRows.getFirst().indexOf("Продукт");
        int amount = staffRows.getFirst().indexOf("Кількість");
        assertThat(staffRows.subList(1, staffRows.size())).extracting(row -> row.get(product), row -> row.get(amount))
                .containsExactlyInAnyOrder(tuple(data.first.getName().trim(), "4"), tuple(data.second.getName().trim(), "6"));
        var supply = workbook.get("Потреба в постачанні");
        int resource = supply.getFirst().indexOf("Ресурс");
        int required = supply.getFirst().indexOf("Потрібно поставити");
        assertThat(supply.subList(1, supply.size())).extracting(row -> row.get(resource), row -> row.get(required))
                .containsExactly(tuple(data.raw.getName().trim(), "2"));
        assertThat(data.stock(work())).isEqualTo(before);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
    }

    @Step("Створити окремі робочу, контрольну та батьківську локації")
    private void prepareLocations() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
        equipment = new PlanningEquipmentFixture(testContext, apiExecutor, work());
        employees = new EmployeeFixture(testContext, apiExecutor);
    }

    private void prepareEquipment() {
        equipmentId = equipment.create(data.marker);
    }

    @Step("Підготувати зміну, календар і власного співробітника")
    private void prepareCalendar() {
        monday = LocalDate.now(ZoneId.of("Europe/Kyiv")).with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        if (!YearMonth.from(monday).equals(YearMonth.from(monday.plusDays(4)))) monday = monday.plusWeeks(1);
        month = YearMonth.from(monday);
        var hours = Map.of("fromTime", "08:00:00", "toTime", "16:00:00");
        shiftId = id(call(PLANNING_SHIFT_SAVE, Map.of("name", data.marker + "-shift", "shiftHours", hours,
                "dayOfWeeks", List.of(), "shiftBreaks", List.of()), work()));
        var schedule = IntStream.range(0, 5).mapToObj(day -> {
            var date = monday.plusDays(day).toString();
            return Map.of("shiftDate", date, "shiftId", shiftId, "shiftBreaks", List.of(),
                    "shiftHours", List.of(Map.of("shiftKey", date, "fromTime", "08:00:00", "toTime", "16:00:00")));
        }).toList();
        call(PLANNING_SHIFT_SCHEDULE_SAVE, schedule, work(), month.toString());
        employeeId = employees.createEmployee(ADMIN, work(), data.marker + "-staff").getId();
        call(PLANNING_SHIFT_ASSIGN, Map.of("capacity", 1, "staffAssignments", List.of(
                Map.of("staffId", employeeId, "assignmentStrategy", Map.of("type", "FULL_TIME")))), shiftId, work());
    }

    @Step("Зберегти місячні цілі двох деталей на тестовій локації")
    private void saveTargets() {
        call(PLANNING_TARGET_SAVE, Map.of("targets", List.of(target(data.first.getId()), target(data.second.getId()))),
                work(), month.toString());
        targetsSaved = true;
    }

    private Map<String, Object> target(long resourceId) {
        return Map.of("resourceId", resourceId, "amount", 40, "minBatch", 1, "priority", 1,
                "overProductionMode", "DISALLOWED");
    }

    private Map<String, Object> demand(long resourceId, int quantity) {
        return Map.of("month", month.toString(), "resourceId", resourceId, "required", quantity);
    }

    private TechnologicalMapResponse partMap(String name, long id) {
        return data.create(data.mapRequest(name, data.raw, List.of(new ResourceUsageRequest(id, 1.0))));
    }

    private Map<String, Object> pattern(TechnologicalMapResponse cutting) {
        return Map.of("techMapGroupId", cutting.getGroupId(), "equipments",
                List.of(Map.of("equipmentId", equipmentId, "batchesPerHour", 4)));
    }

    private Map<String, Object> operation(TechnologicalMapResponse part, List<Map<String, Object>> patterns) {
        return Map.of("name", part.getName(), "techMapGroupId", part.getGroupId(),
                "operationType", "EQUIPMENT", "cuttingPatterns", patterns);
    }

    private Response saveOperation(TechnologicalMapResponse part, TechnologicalMapResponse cutting) {
        var response = call(PLANNING_OPERATION_SAVE, operation(part, List.of(pattern(cutting))), work());
        operations.add(id(response));
        assertThat(response.jsonPath().getList("cuttingPatterns.techMapGroupId", String.class))
                .containsExactly(cutting.getGroupId());
        assertThat(response.jsonPath().getList("cuttingPatterns[0].equipments.equipmentId", Long.class))
                .containsExactly(equipmentId);
        assertThat(response.jsonPath().getList("cuttingPatterns[0].equipments.batchesPerHour", Integer.class))
                .containsExactly(4);
        return response;
    }

    private void assertInvalidOperation(Map<String, Object> request) {
        var response = apiExecutor.execute(PLANNING_OPERATION_SAVE, ADMIN, request, work());
        if (response.statusCode() >= 200 && response.statusCode() < 300 && !operations.contains(id(response))) {
            operations.add(id(response));
        }
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
        assertThat(response.jsonPath().getList("errors.field", String.class))
                .as(response.asString()).contains("cuttingPatterns");
    }

    private record SolveAttempt(long started, long finished, Response response) {}

    @Step("Одночасно запустити solver для одного плану і звірити відмову дубля")
    private void startConcurrentSolve() throws Exception {
        call(PLANNING_PLAN_READ, null, planId, work());
        var gate = new CyclicBarrier(2);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var first = pool.submit(() -> solve(gate));
            var second = pool.submit(() -> solve(gate));
            var a = first.get(45, TimeUnit.SECONDS);
            var b = second.get(45, TimeUnit.SECONDS);
            Allure.addAttachment("Перекриття запусків solver", "A=" + a.started() + ".." + a.finished()
                    + " HTTP " + a.response().statusCode() + ", B=" + b.started() + ".." + b.finished()
                    + " HTTP " + b.response().statusCode());
            assertThat(Math.max(a.started(), b.started())).isLessThan(Math.min(a.finished(), b.finished()));
            assertThat(List.of(a.response().statusCode(), b.response().statusCode()))
                    .as("A=%s B=%s", a.response().asString(), b.response().asString())
                    .containsExactlyInAnyOrder(200, 400);
            var refused = a.response().statusCode() == 400 ? a.response() : b.response();
            assertThat(refused.jsonPath().getList("errors.field", String.class)).contains("status");
        }
    }

    private SolveAttempt solve(CyclicBarrier gate) {
        try {
            gate.await(10, TimeUnit.SECONDS);
        } catch (Exception error) {
            throw new IllegalStateException("Concurrent solve did not start", error);
        }
        long started = System.nanoTime();
        var response = apiExecutor.executeWithQueryParams(PLANNING_PLAN_SOLVE, ADMIN,
                Map.of("ignoreRawStock", true, "timeLimitSeconds", 8), planId, work());
        return new SolveAttempt(started, System.nanoTime(), response);
    }

    private Response awaitSolve() throws InterruptedException {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(45);
        Response latest = call(PLANNING_PLAN_READ, null, planId, work());
        while ("SOLVING".equals(latest.jsonPath().getString("status")) && System.nanoTime() < deadline) {
            Thread.sleep(500);
            latest = call(PLANNING_PLAN_READ, null, planId, work());
        }
        return latest;
    }

    private void assertOutput(List<Map> outputs, long resourceId, String amount) {
        var total = outputs.stream().filter(row -> number(row.get("resourceId")) == resourceId)
                .map(row -> decimal(row.get("amount"))).reduce(BigDecimal.ZERO, BigDecimal::add);
        assertThat(total).as("Output resource %s", resourceId).isEqualByComparingTo(amount);
    }

    private Response call(ApiEndpointDefinition endpoint, Object body, Object... path) {
        var response = apiExecutor.execute(endpoint, ADMIN, body, path);
        assertThat(response.statusCode()).as("%s: %s", endpoint,
                response.statusCode() >= 300 ? response.asString() : "").isBetween(200, 299);
        return response;
    }

    private long work() {
        return data.location.getId();
    }

    private static long id(Response response) {
        return response.jsonPath().getLong("id");
    }

    private static long number(Object value) {
        return ((Number) value).longValue();
    }

    private static BigDecimal decimal(Object value) {
        return new BigDecimal(value.toString()).stripTrailingZeros();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (data == null) return;
        var failures = new ArrayList<String>();
        if (planId != null) attempt(failures, () -> {
            if ("SOLVING".equals(call(PLANNING_PLAN_READ, null, planId, work()).jsonPath().getString("status"))) {
                call(PLANNING_PLAN_CANCEL, null, planId, work());
                assertThat(awaitSolve().jsonPath().getString("status")).isNotEqualTo("SOLVING");
            }
            call(PLANNING_PLAN_DELETE, null, planId, work());
            assertThat(call(PLANNING_PLAN_READ, null, planId, work()).jsonPath().getString("status"))
                    .isEqualTo("DELETED");
        });
        for (long operation : operations) {
            attempt(failures, () -> call(PLANNING_OPERATION_DELETE, null, operation, work()));
        }
        if (!operations.isEmpty()) attempt(failures, () ->
                assertThat(call(PLANNING_OPERATION_LIST, null, work()).jsonPath().getList("id", Long.class)).isEmpty());
        if (targetsSaved) attempt(failures, () -> call(PLANNING_TARGET_SAVE, Map.of("targets", List.of()),
                work(), month.toString()));
        if (shiftId != null) attempt(failures, () -> {
            call(PLANNING_SHIFT_DELETE, Map.of("lastDate", monday.minusDays(1).toString()), shiftId, work());
            var shifts = call(PLANNING_SHIFT_LIST, null, work()).jsonPath().getList("", Map.class);
            assertThat(shifts).filteredOn(row -> number(row.get("id")) == shiftId).singleElement()
                    .satisfies(row -> assertThat(row).containsEntry("status", "DELETED"));
        });
        if (employeeId != null) attempt(failures, () -> {
            assertThat(employees.deleteRaw(ADMIN, employeeId).statusCode()).isIn(200, 204);
            assertThat(employees.getEmployees(ADMIN, work())).noneMatch(employee -> employee.getId().equals(employeeId));
        });
        if (equipment != null) attempt(failures, equipment::cleanup);
        attempt(failures, data::cleanup);
        Allure.addAttachment("Очищення планування", "location=" + (data.location == null ? null : work())
                + " plan=" + planId + " operations=" + operations + " equipment=" + equipmentId
                + " shift=" + shiftId + " employee=" + employeeId + " failures=" + failures);
        data = null;
        equipment = null;
        equipmentId = shiftId = employeeId = planId = null;
        operations.clear();
        targetsSaved = false;
        assertThat(failures).isEmpty();
    }

    private static void attempt(List<String> failures, Cleanup cleanup) {
        try {
            cleanup.run();
        } catch (Exception | AssertionError error) {
            failures.add(error.toString());
        }
    }

    @FunctionalInterface
    private interface Cleanup {
        void run() throws Exception;
    }
}
