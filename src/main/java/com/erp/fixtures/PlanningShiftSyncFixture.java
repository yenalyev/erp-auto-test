package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.models.request.ShiftRequest;
import com.erp.models.response.ShiftResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.enums.UserRole.ADMIN;
import static org.assertj.core.api.Assertions.assertThat;

public class PlanningShiftSyncFixture extends BaseFixture {
    public static final DailyShift TODAY_INITIAL = new DailyShift(LocalTime.of(9, 15), LocalTime.of(15, 45), 1);
    public static final DailyShift TODAY_UPDATED = new DailyShift(LocalTime.of(10, 20), LocalTime.of(14, 35), 2);
    public static final DailyShift TOMORROW = new DailyShift(LocalTime.of(12, 10), LocalTime.of(20, 40), 1);

    private final StorageFixture storages;
    private final ShiftFixture shifts;
    private final EmployeeFixture employees;
    private final LocalDate today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
    private final List<Long> staffIds = new ArrayList<>();
    private Long parentId;
    private Long storageId;
    private Long planningId;
    private ShiftResponse publicShift;
    private String planningName;

    public PlanningShiftSyncFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        shifts = new ShiftFixture(context, executor);
        employees = new EmployeeFixture(context, executor);
    }

    @Step("Створити локацію, планову зміну й окрему зміну старого довідника")
    public void prepare() {
        parentId = storages.createRootStorage("shift-sync-parent").getId();
        storageId = storages.createProductionStorage(parentId, "shift-sync-production").getId();
        Allure.addAttachment("Локації сценарію", "parentId=" + parentId + ", storageId=" + storageId);
        publicShift = shifts.create(ADMIN, storageId, shifts.uniqueRequest("shift-sync-public-"));
        planningName = "shift-sync-planning-" + storageId;
        var body = Map.of("name", planningName, "shiftHours", Map.of("fromTime", "07:00", "toTime", "19:00"),
                "dayOfWeeks", List.of(), "shiftBreaks", List.of());
        planningId = call(PLANNING_SHIFT_SAVE, body, storageId).jsonPath().getLong("id");
        assertThat(planningId).isPositive();
    }

    @Step("Зберегти й повторно прочитати різні години та персонал на сьогодні і завтра")
    public void prepareDailySchedules() {
        for (int index = 1; index <= 2; index++) {
            var employee = employees.createEmployeeRaw(ADMIN, storageId, "shift-sync-" + storageId + "-" + index);
            validateSuccess(employee, "create isolated staff");
            staffIds.add(employee.jsonPath().getLong("id"));
        }
        saveShiftHours(today, TODAY_INITIAL);
        saveShiftHours(today.plusDays(1), TOMORROW);
        saveStaffCalendar(YearMonth.from(today), TODAY_INITIAL);
        if (!YearMonth.from(today).equals(YearMonth.from(today.plusDays(1)))) {
            saveStaffCalendar(YearMonth.from(today.plusDays(1)), TODAY_INITIAL);
        }
        verifyPlanningDay(today, TODAY_INITIAL);
        verifyPlanningDay(today.plusDays(1), TOMORROW);
    }

    @Step("Змінити лише сьогоднішні години та персонал і повторно прочитати обидва дні")
    public void updateToday() {
        saveShiftHours(today, TODAY_UPDATED);
        saveStaffCalendar(YearMonth.from(today), TODAY_UPDATED);
        verifyPlanningDay(today, TODAY_UPDATED);
        verifyPlanningDay(today.plusDays(1), TOMORROW);
    }

    private void saveShiftHours(LocalDate date, DailyShift values) {
        var schedule = Map.of("shiftId", planningId, "shiftDate", date.toString(), "shiftBreaks", List.of(),
                "shiftHours", List.of(Map.of("shiftKey", date.toString(), "fromTime", values.start().toString(),
                        "toTime", values.end().toString())));
        call(PLANNING_SHIFT_SCHEDULE_SAVE, List.of(schedule), storageId, YearMonth.from(date));
    }

    private void saveStaffCalendar(YearMonth month, DailyShift todayValues) {
        var staff = staffIds.stream().map(id -> {
            var assignments = new ArrayList<Map<String, Object>>();
            addAssignment(assignments, month, id, today, todayValues);
            addAssignment(assignments, month, id, today.plusDays(1), TOMORROW);
            return Map.of("staffId", id, "assignments", assignments);
        }).toList();
        call(PLANNING_STAFF_SCHEDULE_SAVE, staff, storageId, month);
    }

    private void addAssignment(List<Map<String, Object>> assignments, YearMonth month, long id, LocalDate date,
                               DailyShift values) {
        if (YearMonth.from(date).equals(month) && staffIds.subList(0, values.staffCount()).contains(id)) {
            assignments.add(Map.of("date", date.toString(), "shiftKey", date.toString(), "shiftId", planningId,
                    "fromTime", values.start().toString(), "toTime", values.end().toString()));
        }
    }

    private void verifyPlanningDay(LocalDate date, DailyShift expected) {
        var data = call(PLANNING_SHIFT_DAY, null, planningId, storageId, date).jsonPath();
        assertThat(data.getString("shiftKey")).isEqualTo(date.toString());
        assertThat(data.getList("hours")).hasSize(1);
        assertThat(LocalTime.parse(data.getString("hours[0].fromTime"))).isEqualTo(expected.start());
        assertThat(LocalTime.parse(data.getString("hours[0].toTime"))).isEqualTo(expected.end());
        assertThat(data.getList("staff.staffId", Long.class))
                .containsExactlyInAnyOrderElementsOf(staffIds.subList(0, expected.staffCount()));
    }

    public long storageId() {
        return storageId;
    }

    public String planningName() {
        return planningName;
    }

    public ShiftResponse publicShift() {
        return publicShift;
    }

    public List<ShiftResponse> dictionary() {
        return shifts.getAll(ADMIN, storageId);
    }

    public ShiftResponse dictionaryShift(String name) {
        var matches = dictionary().stream().filter(shift -> shift.getName().equals(name)).toList();
        assertThat(matches).as("Зміна «%s» у довіднику", name).hasSize(1);
        return matches.getFirst();
    }

    public Map<String, Object> planningShift() {
        return planningList().stream().filter(shift -> ((Number) shift.get("id")).longValue() == planningId)
                .findFirst().orElseThrow();
    }

    public Response editDictionaryShift(long id, ShiftRequest request) {
        return apiExecutor.execute(SHIFT_PUT_UPDATE, ADMIN, request, id, storageId);
    }

    @Step("Прибрати створені планову зміну й персонал та перевірити архівацію локацій")
    public void cleanup() {
        SoftAssertions.assertSoftly(softly -> {
            if (planningId != null) {
                softly.assertThatCode(() -> {
                    call(PLANNING_SHIFT_DELETE, Map.of("lastDate", today.minusDays(1).toString()), planningId, storageId);
                    assertThat(planningShift()).containsEntry("status", "DELETED");
                }).as("Cleanup планової зміни %s", planningId).doesNotThrowAnyException();
            }
            if (publicShift != null) {
                softly.assertThatCode(() -> {
                    // A rejected edit preserves this ID. If ERP accepts an edit, clean up its latest version.
                    dictionary().stream().filter(shift -> shift.getName().equals(publicShift.getName()))
                            .findFirst().ifPresent(shift -> validateSuccess(
                                    shifts.deleteRaw(ADMIN, shift.getId(), storageId), "delete isolated public shift"));
                    assertThat(dictionary()).extracting(ShiftResponse::getName).doesNotContain(publicShift.getName());
                }).as("Cleanup зміни довідника %s", publicShift.getId()).doesNotThrowAnyException();
            }
            for (long staffId : staffIds) {
                softly.assertThatCode(() -> validateSuccess(employees.deleteRaw(ADMIN, staffId),
                        "delete isolated staff " + staffId)).doesNotThrowAnyException();
            }
            if (!staffIds.isEmpty()) {
                softly.assertThatCode(() -> assertThat(employees.getEmployees(ADMIN, storageId))
                        .noneMatch(employee -> staffIds.contains(employee.getId()))).doesNotThrowAnyException();
            }
            archive(softly, storageId);
            archive(softly, parentId);
        });
    }

    private void archive(SoftAssertions softly, Long id) {
        if (id != null) {
            softly.assertThatCode(() -> {
                assertThat(storages.archiveStorage(ADMIN, id)).isTrue();
                assertThat(storages.getById(ADMIN, id).getActive()).isFalse();
                Allure.addAttachment("Архівована локація", "storageId=" + id + ", active=false");
            }).as("Архівація локації %s", id).doesNotThrowAnyException();
        }
    }

    private List<Map<String, Object>> planningList() {
        return call(PLANNING_SHIFT_LIST, null, storageId).jsonPath().get("$");
    }

    private Response call(ApiEndpointDefinition endpoint, Object body, Object... path) {
        Response response = apiExecutor.execute(endpoint, ADMIN, body, path);
        validateSuccess(response, endpoint.name());
        return response;
    }

    public record DailyShift(LocalTime start, LocalTime end, int staffCount) {
    }
}
