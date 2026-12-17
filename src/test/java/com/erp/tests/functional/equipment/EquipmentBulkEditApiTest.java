package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.enums.*;
import com.erp.fixtures.EquipmentBulkEditFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("CPMA-5854 Масове редагування майна")
public class EquipmentBulkEditApiTest extends BaseFunctionalTest {
    private EquipmentBulkEditFixture fixture;
    @Override protected boolean shouldInitializeDatabase() { return false; }

    @BeforeMethod(alwaysRun = true)
    public void arrange() {
        fixture = new EquipmentBulkEditFixture(testContext, apiExecutor); fixture.prepare();
    }
    @AfterMethod(alwaysRun = true)
    public void cleanup() { if (fixture != null) fixture.cleanup(); }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-API-001")
    @Description("UI payload PUT {ids,provider}: змішані джерела та згруповані одиниці. Повний GET кожного ID: лише provider змінено, контрольні одиниці обох локацій незмінні; повторний PUT, одиничний вибір і всі п'ять джерел актуального довідника.")
    public void changesOnlyProviderForEverySelectedUnit() {
        var ids = new ArrayList<>(fixture.create("group", 2, EquipmentProvider.GOVERNMENT, false));
        ids.addAll(fixture.create("other", 1, EquipmentProvider.VOLUNTEER, false));
        var controls = new ArrayList<>(fixture.create("same-location-control", 1, EquipmentProvider.GOVERNMENT, false));
        controls.addAll(fixture.create("other-location-control", 1, EquipmentProvider.VOLUNTEER, true));
        var before = fixture.snapshots(ids); var control = fixture.snapshots(controls);
        var response = fixture.update(ids, "VOLUNTEER", UserRole.ADMIN);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertThat(response.jsonPath().getInt("updated")).isEqualTo(3);
        fixture.assertProviderOnly(before, "VOLUNTEER"); fixture.assertUnchanged(control);
        var saved = fixture.snapshots(ids);
        assertThat(fixture.update(ids, "VOLUNTEER", UserRole.ADMIN).statusCode()).isEqualTo(200);
        fixture.assertUnchanged(saved);
        assertThat(fixture.update(List.of(ids.getFirst()), "GOVERNMENT", UserRole.ADMIN).statusCode()).isEqualTo(200);
        fixture.assertProviderOnly(Map.of(ids.getFirst(), saved.get(ids.getFirst())), "GOVERNMENT");
        fixture.assertUnchanged(Map.of(ids.get(1), saved.get(ids.get(1)), ids.get(2), saved.get(ids.get(2))));
        fixture.assertUnchanged(control);
        for (String provider : List.of("MARIKEIT", "BGV", "ARSENAL")) {
            Allure.step("Зберегти джерело довідника " + provider + " для всієї партії", () -> {
                var current = fixture.snapshots(ids);
                var updated = fixture.update(ids, provider, UserRole.ADMIN);
                assertThat(updated.statusCode()).as(updated.asString()).isEqualTo(200);
                assertThat(updated.jsonPath().getInt("updated")).isEqualTo(ids.size());
                fixture.assertProviderOnly(current, provider);
                fixture.assertUnchanged(control);
            });
        }
    }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-API-002")
    @Description("Валідна одиниця першою + невідомий ID останнім; невалідне/відсутнє джерело та порожній вибір. Кожна відмова перевіряє GET усіх даних без часткового запису.")
    public void invalidRequestChangesNoUnits() {
        var ids = fixture.create("rollback", 2, EquipmentProvider.GOVERNMENT, false);
        var controls = fixture.create("control", 1, EquipmentProvider.VOLUNTEER, true);
        var before = fixture.snapshots(Stream.concat(ids.stream(), controls.stream()).toList());
        for (var provider : Arrays.asList("UNKNOWN_PROVIDER", null)) {
            assertThat(fixture.update(ids, provider, UserRole.ADMIN).statusCode()).isEqualTo(400);
            fixture.assertUnchanged(before);
        }
        assertThat(fixture.update(List.of(), "VOLUNTEER", UserRole.ADMIN).statusCode()).isEqualTo(400);
        var missing = fixture.update(List.of(ids.getFirst(), Long.MAX_VALUE), "VOLUNTEER", UserRole.ADMIN);
        assertThat(missing.statusCode()).as(missing.asString()).isEqualTo(404);
        fixture.assertUnchanged(before);
    }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-API-003")
    @Description("Редактор лише створеної LOCATION успішно змінює власну одиницю; контроль іншої локації незмінний. Змішаний власний/чужий вибір відхиляється атомарно. Читач не може виконати прямий PUT. Повторні GET перевіряють кожен крок.")
    public void scopedPermissionsRejectEntireMixedSelection() {
        var own = fixture.create("allowed", 1, EquipmentProvider.GOVERNMENT, false);
        var other = fixture.create("forbidden", 1, EquipmentProvider.VOLUNTEER, true);
        var ownBefore = fixture.snapshots(own);
        var otherBefore = fixture.snapshots(other);
        var editor = fixture.bindActor(getPlaywrightSessionProvider(), true);
        Allure.step("Scoped редактор змінює лише власну одиницю", () -> {
            var saved = fixture.update(own, "VOLUNTEER", editor);
            assertThat(saved.statusCode()).as(saved.asString()).isEqualTo(200);
            assertThat(saved.jsonPath().getInt("updated")).isEqualTo(1);
            fixture.assertProviderOnly(ownBefore, "VOLUNTEER");
            fixture.assertUnchanged(otherBefore);
        });
        var before = fixture.snapshots(List.of(own.getFirst(), other.getFirst()));
        var response = fixture.update(List.of(own.getFirst(), other.getFirst()), "GOVERNMENT", editor);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
        assertThat(response.asString()).contains((String) before.get(other.getFirst()).get("inventoryNumber"));
        fixture.assertUnchanged(before);
        var reader = fixture.bindActor(getPlaywrightSessionProvider(), false);
        assertThat(fixture.update(own, "GOVERNMENT", reader).statusCode()).isEqualTo(403);
        fixture.assertUnchanged(before);
    }

    private record Attempt(long start, long end, int status, String provider) { }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-API-004")
    @Description("Два прогріті клієнти одночасно надсилають один snapshot ID: однакові та конфліктні provider. Фінальна партія має єдине джерело успішного запиту, без змішаних результатів і змін контролю. HTTP overlap не доводить overlap транзакцій БД.")
    public void concurrentBatchesPreserveAtomicProvider() throws Exception {
        var ids = fixture.create("race", 3, EquipmentProvider.GOVERNMENT, false);
        var control = fixture.snapshots(fixture.create("race-control", 1, EquipmentProvider.GOVERNMENT, true));
        var before = fixture.snapshots(ids);
        apiExecutor.sessionCookies(UserRole.ADMIN);
        for (String second : List.of("VOLUNTEER", "GOVERNMENT")) {
            var barrier = new CyclicBarrier(2);
            List<Attempt> attempts;
            try (var workers = Executors.newFixedThreadPool(2)) {
                var a = workers.submit(() -> atBarrier(barrier, ids, "VOLUNTEER"));
                var b = workers.submit(() -> atBarrier(barrier, ids, second));
                attempts = List.of(a.get(60, TimeUnit.SECONDS), b.get(60, TimeUnit.SECONDS));
            }
            Allure.addAttachment("Client HTTP intervals", attempts.toString());
            assertThat(Math.max(attempts.get(0).start, attempts.get(1).start))
                    .isLessThan(Math.min(attempts.get(0).end, attempts.get(1).end));
            assertThat(attempts).allSatisfy(a -> assertThat(a.status).isIn(200, 409));
            var successful = attempts.stream().filter(a -> a.status == 200).map(Attempt::provider).toList();
            assertThat(successful).isNotEmpty();
            String finalProvider = (String) fixture.read(ids.getFirst()).get("provider");
            assertThat(successful).contains(finalProvider);
            fixture.assertProviderOnly(before, finalProvider); fixture.assertUnchanged(control);
        }
    }

    private Attempt atBarrier(CyclicBarrier barrier, List<Long> ids, String provider) throws Exception {
        barrier.await(10, TimeUnit.SECONDS); long start = System.nanoTime();
        var response = fixture.update(ids, provider, UserRole.ADMIN);
        return new Attempt(start, System.nanoTime(), response.statusCode(), provider);
    }
}
