package com.erp.tests.functional.non_series_production;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.NonSeriesOutputFixture;
import com.erp.models.request.NonSeriesProductionRequest;
import com.erp.models.response.NonSeriesProductionResponse;
import com.erp.models.response.EquipmentSimpleResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.data.factories.non_series_production.NonSeriesProductionDataFactory;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Несерійне виробництво") @Feature("Місце збереження результату")
public class NonSeriesOutputApiTest extends BaseFunctionalTest {
    private NonSeriesOutputFixture data;
    private boolean ownerBound;
    private void prepare() { data = new NonSeriesOutputFixture(testContext, apiExecutor); data.prepare(); }
    @AfterMethod(alwaysRun = true) public void cleanupOutputs() {
        try { if (data != null) data.cleanup(); }
        finally { data = null; if (ownerBound) apiExecutor.restoreDefaultSessionForRole(UserRole.SECONDARY_LOCATION_OWNER); ownerBound = false; }
    }

    private void lifecycle(NonSeriesProductKind kind) {
        prepare();
        Allure.step("POST реального productKind payload → GET результату → DELETE → повернення сировини", () -> {
            var response = data.post(data.request(kind), UserRole.ADMIN); NonSeriesOutputFixture.ok(response);
            var created = response.as(NonSeriesProductionResponse.class);
            data.assertResult(created, kind, 14);
            data.delete(created.getId());
            assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(20);
            assertThat(data.stock(data.control.getId(), data.raw.getId())).isEqualTo(9);
            assertThat(data.equipment(data.a.getId()).jsonPath().getList("content")).isEmpty();
        });
    }
    @Test @TestCaseId("TC-NSP-OUT-API-001")
    @Description("productKind=STOCK + newProduct + amount=2 + resourceUsageList amount=3 per unit. GET ресурс/партія/stock=2, raw=14, без обладнання, DELETE raw=20; control=9.")
    public void stockOutput() { lifecycle(NonSeriesProductKind.STOCK); }
    @Test @TestCaseId("TC-NSP-OUT-API-002")
    @Description("productKind=EQUIPMENT + equipment model/category/serialNumbers + amount=2. GET два обладнання, raw=14, без output stock; DELETE прибирає обладнання і повертає сировину.")
    public void equipmentOutput() { lifecycle(NonSeriesProductKind.EQUIPMENT); }
    @Test @TestCaseId("TC-NSP-OUT-API-003")
    @Description("productKind=NONE + product name, без newProduct/productResourceId/equipment. GET зберігає запис, raw=14, без ресурсу/партії/обладнання; DELETE raw=20.")
    public void noneOutput() { lifecycle(NonSeriesProductKind.NONE); }

    @Test @TestCaseId("TC-NSP-OUT-API-004")
    @Description("Порожня назва NONE, відсутня категорія EQUIPMENT та overdraw кожного режиму: 400 без виробництва, phantom stock/обладнання чи зміни сировини/контрольної локації.")
    public void invalidOutputIsAtomic() {
        prepare();
        var invalid = new ArrayList<NonSeriesProductionRequest>();
        invalid.add(data.request(NonSeriesProductKind.NONE).toBuilder().product(" ").build());
        var equipment = data.request(NonSeriesProductKind.EQUIPMENT);
        invalid.add(equipment.toBuilder().equipment(equipment.getEquipment().toBuilder().categoryId(null).build()).build());
        for (var kind : NonSeriesProductKind.values()) invalid.add(data.request(kind).toBuilder()
                .resourceUsageList(List.of(NonSeriesProductionDataFactory.usage(data.raw.getId(), 11))).build());
        for (var body : invalid) {
            var response = data.post(body, UserRole.ADMIN);
            assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
            assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(20);
            assertThat(data.stock(data.control.getId(), data.raw.getId())).isEqualTo(9);
            assertThat(data.equipment(data.a.getId()).jsonPath().getList("content")).isEmpty();
            var journal = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_ALL, UserRole.ADMIN,
                    Map.of("storageIds", List.of(data.a.getId()), "size", 100));
            NonSeriesOutputFixture.ok(journal); assertThat(journal.jsonPath().getList("content")).isEmpty();
        }
    }

    @Test @TestCaseId("TC-NSP-OUT-API-005")
    @Description("Два payload зі спільного raw=20: NONE та EQUIPMENT по 14 витрати. Прогріта сесія, barrier, перекриття, рівно один успіх, інший 400/409, точний залишок=6, GET кожного успішного запису.")
    public void conflictingOutputs() throws Exception { raceOutputs(false); }
    @Test @TestCaseId("TC-NSP-OUT-API-006")
    @Description("Два EQUIPMENT payload з raw=20, по 6 витрати і різними serialNumbers. Перекриття запитів; 409 повторюється лише після GET. raw=8, чотири різні inventoryNumber, два збережені записи, control=9. Відомий дефект dev 2026-10-29: один із двох одночасних запитів з тією самою новою моделлю повертає500 Something went wrong замість успіху або контрольованого конфлікту з безпечним повтором. Причина сервера не підтверджена.")
    public void compatibleOutputs() throws Exception { raceOutputs(true); }

    private record Timed(Response response, long start, long end) {}
    private void raceOutputs(boolean compatible) throws Exception {
        prepare();
        var left = data.request(compatible ? NonSeriesProductKind.EQUIPMENT : NonSeriesProductKind.NONE);
        var right = data.request(NonSeriesProductKind.EQUIPMENT);
        right.setEquipment(right.getEquipment().toBuilder().serialNumbers(List.of(data.marker + "-3", data.marker + "-4")).build());
        if (!compatible) for (var body : List.of(left, right)) body.setResourceUsageList(
                List.of(NonSeriesProductionDataFactory.usage(data.raw.getId(), 7)));
        Allure.step("Спільний початковий snapshot: нової моделі немає, сировина 20/9, контроль порожній", () -> {
            assertThat(data.models()).isEmpty();
            assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(20);
            assertThat(data.stock(data.control.getId(), data.raw.getId())).isEqualTo(9);
            assertThat(data.journal(data.a.getId()).jsonPath().getList("content")).isEmpty();
            assertThat(data.journal(data.control.getId()).jsonPath().getList("content")).isEmpty();
            assertThat(data.equipment(data.control.getId()).jsonPath().getList("content")).isEmpty();
            if (compatible) {
                assertThat(left.getEquipment().getModelName()).isEqualTo(right.getEquipment().getModelName());
                assertThat(left.getEquipment().getCategoryId()).isEqualTo(right.getEquipment().getCategoryId());
                assertThat(left.getEquipment().getSerialNumbers()).doesNotContainAnyElementsOf(right.getEquipment().getSerialNumbers());
            }
        });
        NonSeriesOutputFixture.ok(apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN));
        var ready = new CountDownLatch(2); var start = new CountDownLatch(1);
        var pool = Executors.newFixedThreadPool(2);
        var futures = new ArrayList<Future<Timed>>();
        var bodies = List.of(left, right);
        try {
            for (var body : bodies) futures.add(pool.submit(() -> {
                ready.countDown(); if (!start.await(20, TimeUnit.SECONDS)) throw new IllegalStateException("barrier");
                long began = System.nanoTime(); var response = data.post(body, UserRole.ADMIN);
                return new Timed(response, began, System.nanoTime());
            }));
            assertThat(ready.await(20, TimeUnit.SECONDS)).isTrue(); start.countDown();
            var results = new ArrayList<Timed>(); for (var f : futures) results.add(f.get(90, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent output intervals", results.stream().map(r -> r.start + ".." + r.end + " HTTP=" + r.response.statusCode()).toList().toString());
            var journal = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_ALL, UserRole.ADMIN,
                    Map.of("storageIds", List.of(data.a.getId()), "size", 100));
            NonSeriesOutputFixture.ok(journal);
            Allure.addAttachment("Concurrent output persisted state before assertions", "raw=" + data.stock(data.a.getId(), data.raw.getId())
                    + "; controlRaw=" + data.stock(data.control.getId(), data.raw.getId())
                    + "; productions=" + journal.asString() + "; equipment=" + data.equipment(data.a.getId()).asString());
            assertThat(results.stream().mapToLong(Timed::start).max().orElseThrow()).isLessThan(results.stream().mapToLong(Timed::end).min().orElseThrow());
            var accepted = new ArrayList<NonSeriesProductionResponse>();
            for (int i = 0; i < results.size(); i++) {
                var response = results.get(i).response;
                assertThat(response.statusCode()).as(response.asString()).isIn(200, 400, 409);
                if (compatible && response.statusCode() == 409) {
                    // Read back first: retry only a rejected operation with no persisted equipment.
                    data.journal(data.a.getId());
                    assertThat(data.equipment(data.a.getId()).jsonPath().getList("content.serialNumber", String.class))
                            .doesNotContainAnyElementsOf(bodies.get(i).getEquipment().getSerialNumbers());
                    assertThat(data.stock(data.a.getId(), data.raw.getId())).isGreaterThanOrEqualTo(6);
                    response = data.post(bodies.get(i), UserRole.ADMIN);
                }
                if (compatible) NonSeriesOutputFixture.ok(response);
                if (response.statusCode() == 200) accepted.add(response.as(NonSeriesProductionResponse.class));
            }
            assertThat(accepted).hasSize(compatible ? 2 : 1);
            assertThat(data.journal(data.a.getId()).jsonPath().getList("content.id", Long.class))
                    .containsExactlyInAnyOrderElementsOf(accepted.stream().map(NonSeriesProductionResponse::getId).toList());
            for (var saved : accepted) {
                var read = data.read(saved.getId());
                assertThat(read.getProductKind()).isEqualTo(saved.getProductKind());
                assertThat(read.getAmount()).isEqualByComparingTo("2");
                assertThat(read.getEquipment()).hasSize(saved.getProductKind() == NonSeriesProductKind.EQUIPMENT ? 2 : 0);
                assertThat(read.getResourceUsageList()).singleElement().satisfies(usage -> {
                    assertThat(usage.getResource().getId()).isEqualTo(data.raw.getId());
                    assertThat(usage.getAmount()).isEqualByComparingTo(compatible ? "3" : "7");
                });
            }
            assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(compatible ? 8 : 6);
            assertThat(data.stock(data.control.getId(), data.raw.getId())).isEqualTo(9);
            assertThat(data.journal(data.control.getId()).jsonPath().getList("content")).isEmpty();
            assertThat(data.equipment(data.control.getId()).jsonPath().getList("content")).isEmpty();
            var items = data.equipment(data.a.getId()).jsonPath().getList("content.inventoryNumber", String.class);
            assertThat(items).hasSize(compatible ? 4 : accepted.getFirst().getEquipment().size()).doesNotHaveDuplicates().doesNotContainNull();
            var savedEquipment = accepted.stream().flatMap(record -> data.read(record.getId()).getEquipment().stream()).toList();
            assertThat(data.equipment(data.a.getId()).jsonPath().getList("content.id", Long.class))
                    .containsExactlyInAnyOrderElementsOf(savedEquipment.stream().map(EquipmentSimpleResponse::getId).toList());
            if (compatible) {
                var expectedSerials = bodies.stream().flatMap(body -> body.getEquipment().getSerialNumbers().stream()).toList();
                assertThat(savedEquipment).extracting(EquipmentSimpleResponse::getSerialNumber)
                        .containsExactlyInAnyOrderElementsOf(expectedSerials);
                assertThat(data.equipment(data.a.getId()).jsonPath().getList("content.serialNumber", String.class))
                        .containsExactlyInAnyOrderElementsOf(expectedSerials);
                assertThat(savedEquipment).allSatisfy(item -> {
                    assertThat(item.getCategory().getId()).isEqualTo(data.category.getId());
                    assertThat(item.getStorage().getId()).isEqualTo(data.a.getId());
                });
                assertThat(data.models()).singleElement().satisfies(model ->
                        assertThat(model.getEquipmentCount()).isEqualTo(4L));
            }
        } finally { start.countDown(); pool.shutdownNow(); pool.awaitTermination(30, TimeUnit.SECONDS); }
    }

    @Test @TestCaseId("TC-NSP-OUT-API-007")
    @Description("Динамічний керівник має лише A. Для кожного режиму POST storageId=control → 403 і незмінний control; POST NONE A успішний, сировина списана тільки A.")
    public void outputScope() {
        prepare();
        var actor = data.users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(data.a));
        apiExecutor.setSessionForRole(UserRole.SECONDARY_LOCATION_OWNER, actor.username(), actor.password()); ownerBound = true;
        assertThat(data.users.getMe(UserRole.SECONDARY_LOCATION_OWNER).getAllowedStorageIds()).contains(data.a.getId()).doesNotContain(data.control.getId());
        for (var kind : NonSeriesProductKind.values()) {
            var result = data.post(data.request(kind).toBuilder().storageId(data.control.getId()).build(), UserRole.SECONDARY_LOCATION_OWNER);
            assertThat(result.statusCode()).as(result.asString()).isEqualTo(403);
            assertThat(data.stock(data.control.getId(), data.raw.getId())).isEqualTo(9);
            assertThat(data.equipment(data.control.getId()).jsonPath().getList("content")).isEmpty();
        }
        var result = data.post(data.request(NonSeriesProductKind.NONE), UserRole.SECONDARY_LOCATION_OWNER);
        NonSeriesOutputFixture.ok(result); data.assertResult(result.as(NonSeriesProductionResponse.class), NonSeriesProductKind.NONE, 14);
    }
}
