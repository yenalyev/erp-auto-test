package com.erp.tests.functional.shift;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.PlanningShiftSyncFixture;
import com.erp.models.request.ShiftRequest;
import com.erp.models.response.ShiftResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalTime;

import static com.erp.fixtures.PlanningShiftSyncFixture.TODAY_INITIAL;
import static com.erp.fixtures.PlanningShiftSyncFixture.TODAY_UPDATED;

@Epic("Production")
@Feature("Production shift synchronization")
public class PlanningShiftSyncApiTest extends BaseFunctionalTest {
    private PlanningShiftSyncFixture fixture;

    @BeforeMethod(alwaysRun = true)
    public void prepareShifts() {
        fixture = new PlanningShiftSyncFixture(testContext, apiExecutor);
        fixture.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupShifts() {
        if (fixture != null) {
            fixture.cleanup();
        }
    }

    @Test
    @TestCaseId("TC-SHIFT-SYNC-API-001")
    @Description("Коли планування доступне, PUT довідника з валідними name, description, timeStart, timeEnd та workerQty відхиляється для планової й неперенесеної змін. Повторний GET підтверджує незмінність обох джерел. Відомий ризик: у develop PUT може створити нову версію довідника.")
    public void dictionaryRejectsEditsForBothShiftSources() {
        var planning = fixture.planningShift();
        var before = fixture.dictionary();
        var managed = fixture.dictionaryShift(fixture.planningName());
        var legacy = fixture.publicShift();
        SoftAssertions.assertSoftly(softly -> {
            verifyEditRejected(softly, managed);
            verifyEditRejected(softly, legacy);
            softly.assertThat(fixture.dictionary()).containsExactlyInAnyOrderElementsOf(before);
            softly.assertThat(fixture.planningShift()).isEqualTo(planning);
        });
    }

    private void verifyEditRejected(SoftAssertions softly, ShiftResponse row) {
        Allure.step("Спробувати зберегти в довіднику зміну " + row.getName(), () -> {
            var request = ShiftRequest.builder().name(row.getName()).description("dictionary edit")
                    .timeStart(LocalTime.of(6, 20)).timeEnd(LocalTime.of(13, 50)).workerQty(7).build();
            var result = fixture.editDictionaryShift(row.getId(), request);
            Allure.addAttachment("Відповідь PUT для " + row.getName(),
                    "HTTP " + result.statusCode() + "\n" + result.asString());
            softly.assertThat(result.statusCode()).as("PUT /shifts для %s", row.getName())
                    .isIn(400, 403, 409, 422);
        });
    }

    @Test
    @TestCaseId("TC-SHIFT-SYNC-API-002")
    @Description("Зберегти різні години та staff schedule на сьогодні й завтра. Повторний GET /shifts має повертати час початку, час завершення та чисельність саме на сьогодні, також після зміни сьогоднішніх даних. Відомий ризик: довідник читає години шаблону та власний workerQty.")
    public void dictionaryReadsCurrentPlanningDayAfterChanges() {
        fixture.prepareDailySchedules();
        SoftAssertions.assertSoftly(softly -> {
            verifyDictionaryDay(softly, TODAY_INITIAL);
            fixture.updateToday();
            verifyDictionaryDay(softly, TODAY_UPDATED);
            softly.assertThat(fixture.dictionaryShift(fixture.publicShift().getName())).isEqualTo(fixture.publicShift());
        });
    }

    private void verifyDictionaryDay(SoftAssertions softly, PlanningShiftSyncFixture.DailyShift expected) {
        Allure.step("Звірити сьогоднішні години й чисельність у довіднику з плануванням", () -> {
            var row = fixture.dictionaryShift(fixture.planningName());
            Allure.addAttachment("Запис довідника", row.toString());
            softly.assertThat(row.getTimeStart()).as("Початок зміни").isEqualTo(expected.start());
            softly.assertThat(row.getTimeEnd()).as("Завершення зміни").isEqualTo(expected.end());
            softly.assertThat(row.getWorkerQty()).as("Працівників у зміні").isEqualTo(expected.staffCount());
        });
    }
}
