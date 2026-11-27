package com.erp.tests.functional.change_request;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.EntityChangeRequestFixture;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Catalog")
@Feature("REQ-ENTITY-CHANGE — Запити на створення та редагування")
public class EntityChangeRequestApiTest extends BaseFunctionalTest {
    private EntityChangeRequestFixture data;

    @BeforeMethod(alwaysRun = true)
    @Description("Клієнтський payload: resource multipart JSON request; tech map JSON з повним proposed snapshot. Відомі розбіжності коду: CREATE не створює об’єкт до рішення, UPDATE не блокує чинну версію. Assert перевіряє погоджений контракт.")
    public void arrange(Method method) {
        data = new EntityChangeRequestFixture(testContext, apiExecutor, method.getName().startsWith("resource"));
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-ECR-RES-001") public void resourcePendingCreate() { pendingCreate(); }
    @Test @TestCaseId("TC-ECR-TM-001") public void techMapPendingCreate() { pendingCreate(); }
    @Test @TestCaseId("TC-ECR-RES-002") public void resourceRejectCreate() { rejectCreate(); }
    @Test @TestCaseId("TC-ECR-TM-002") public void techMapRejectCreate() { rejectCreate(); }
    @Test @TestCaseId("TC-ECR-RES-003") public void resourceApplyCreate() { applyCreate(); }
    @Test @TestCaseId("TC-ECR-TM-003") public void techMapApplyCreate() { applyCreate(); }
    @Test @TestCaseId("TC-ECR-RES-004") public void resourcePendingUpdate() { pendingUpdate(); }
    @Test @TestCaseId("TC-ECR-TM-004") public void techMapPendingUpdate() { pendingUpdate(); }
    @Test @TestCaseId("TC-ECR-RES-005") public void resourceRejectUpdate() { rejectUpdate(); }
    @Test @TestCaseId("TC-ECR-TM-005") public void techMapRejectUpdate() { rejectUpdate(); }
    @Test @TestCaseId("TC-ECR-RES-006") public void resourceApplyUpdate() { applyUpdate(); }
    @Test @TestCaseId("TC-ECR-TM-006") public void techMapApplyUpdate() { applyUpdate(); }
    @Test @TestCaseId("TC-ECR-RES-007") public void resourceRequiredReasons() { requiredReasons(); }
    @Test @TestCaseId("TC-ECR-TM-007") public void techMapRequiredReasons() { requiredReasons(); }
    @Test @TestCaseId("TC-ECR-RES-008") public void resourceConcurrentDecision() throws Exception { concurrentDecision(); }
    @Test @TestCaseId("TC-ECR-TM-008") public void techMapConcurrentDecision() throws Exception { concurrentDecision(); }
    @Test @TestCaseId("TC-ECR-RES-009") public void resourceAnonymousAccess() { anonymousAccess(); }
    @Test @TestCaseId("TC-ECR-TM-009") public void techMapAnonymousAccess() { anonymousAccess(); }

    @Step("Новий об’єкт існує в системі та не вибирається до рішення")
    private void pendingCreate() {
        long id = data.create(false);
        Response request = data.read(id);
        assertThat(request.jsonPath().getString("status")).isEqualTo("NEW");
        assertThat(request.jsonPath().getString("reason")).isEqualTo(data.marker + " reason");
        data.assertSiblingUnchanged();
        List<Long> catalogIds = proposedCatalogIds(request);
        assertThat(catalogIds).as("AC-01: новий об’єкт знайдено повторним GET каталогу, а не лише у proposal").hasSize(1);
        Number entityId = request.jsonPath().get(data.entityIdField());
        assertThat(entityId).as("AC-01: новий об’єкт уже існує до рішення; proposal не замінює об’єкт").isNotNull();
        EntityChangeRequestFixture.success(data.rawEntity(entityId.longValue()));
        assertThat(data.selectableIds()).doesNotContain(entityId.longValue());
    }

    @Step("Відмова видаляє новий об’єкт, а контрольний каталог незмінний")
    private void rejectCreate() {
        long id = data.create(false);
        Response before = data.read(id);
        List<Long> pendingIds = proposedCatalogIds(before);
        EntityChangeRequestFixture.success(data.decide(id, false, data.marker + " rejected"));
        Response after = data.read(id);
        assertThat(after.jsonPath().getString("status")).isEqualTo("REJECTED");
        assertThat(after.jsonPath().getString("decisionComment")).isEqualTo(data.marker + " rejected");
        data.assertSiblingUnchanged();
        assertThat(pendingIds).as("AC-01: перед відмовою був саме новий об’єкт у каталозі").hasSize(1);
        assertThat(data.rawEntity(pendingIds.getFirst()).statusCode()).isEqualTo(404);
    }

    @Step("Погодження створення з повторним GET та захистом від повторного застосування")
    private void applyCreate() {
        long id = data.create(false);
        String name = data.read(id).jsonPath().getString("proposed.name");
        EntityChangeRequestFixture.success(data.decide(id, true, "approved"));
        Response after = data.read(id);
        assertThat(after.jsonPath().getString("status")).isEqualTo("APPLIED");
        long created = ((Number) after.jsonPath().get(data.entityIdField())).longValue();
        Response entity = data.rawEntity(created);
        EntityChangeRequestFixture.success(entity);
        assertThat(entity.jsonPath().getString("name")).isEqualTo(name);
        assertThat(data.selectableIds()).contains(created);
        assertThat(data.decide(id, true, "replay").statusCode()).isEqualTo(409);
        assertThat(data.read(id).asString()).isEqualTo(after.asString());
        data.assertSiblingUnchanged();
    }

    @Step("Редагування зберігає snapshot і блокує чинну версію до рішення")
    private void pendingUpdate() {
        long id = data.create(true);
        Response request = data.read(id);
        assertThat(request.jsonPath().getString("base.name")).isEqualTo(data.sourceName());
        assertThat(request.jsonPath().getString("proposed.name")).startsWith(data.marker + "-proposed");
        assertThat(request.jsonPath().getList(data.resource ? "changedFields" : "changedSections", String.class)).contains("name");
        assertThat(request.jsonPath().getString("authorName")).isNotBlank();
        data.assertSourceFieldsUnchanged();
        data.assertSiblingUnchanged();
        assertThat(data.selectableIds()).as("AC-02: чинна версія також недоступна до рішення").doesNotContain(data.sourceId());
    }

    @Step("Відмова з причиною відновлює попередню доступність і дані")
    private void rejectUpdate() {
        long id = data.create(true);
        EntityChangeRequestFixture.success(data.decide(id, false, "Причина відмови " + data.marker));
        Response after = data.read(id);
        assertThat(after.jsonPath().getString("status")).isEqualTo("REJECTED");
        assertThat(after.jsonPath().getString("decisionComment")).isEqualTo("Причина відмови " + data.marker);
        data.assertSourceFieldsUnchanged();
        assertThat(data.selectableIds()).contains(data.sourceId());
        data.assertSiblingUnchanged();
        assertThat(data.decide(id, true, "late approval").statusCode()).isEqualTo(409);
        assertThat(data.read(id).asString()).isEqualTo(after.asString());
    }

    @Step("Погодження застосовує точні зміни, контрольна сутність незмінна")
    private void applyUpdate() {
        long id = data.create(true);
        Response before = data.read(id);
        String name = before.jsonPath().getString("proposed.name");
        EntityChangeRequestFixture.success(data.decide(id, true, "Погоджено"));
        Response after = data.read(id);
        assertThat(after.jsonPath().getString("status")).isEqualTo("APPLIED");
        long applied = ((Number) after.jsonPath().get(data.entityIdField())).longValue();
        Response entity = data.rawEntity(applied);
        EntityChangeRequestFixture.success(entity);
        assertThat(entity.jsonPath().getString("name")).isEqualTo(name);
        if (data.resource) {
            assertThat(entity.jsonPath().getLong("unit.id")).isEqualTo(data.sourceResource.getUnit().getId());
            assertThat(entity.jsonPath().getLong("category.id")).isEqualTo(data.sourceResource.getCategory().getId());
        } else assertThat(entity.as(TechnologicalMapResponse.class)).usingRecursiveComparison().ignoringFields("name").isEqualTo(data.sourceMap);
        assertThat(data.selectableIds()).contains(applied);
        data.assertSiblingUnchanged();
    }

    @Step("Порожні причини не створюють запит і не змінюють об’єкт")
    private void requiredReasons() {
        List<Long> beforeIds = requestIds();
        for (String reason : new String[]{null, "", "   "}) {
            assertThat(data.submit(data.payload(true, reason)).statusCode()).isEqualTo(400);
            assertThat(requestIds()).containsExactlyInAnyOrderElementsOf(beforeIds);
            data.assertSourceFieldsUnchanged();
        }
        long id = data.create(true);
        for (String comment : List.of("", "   ")) {
            assertThat(data.decide(id, false, comment).statusCode()).isEqualTo(400);
            assertThat(data.read(id).jsonPath().getString("status")).isEqualTo("NEW");
        }
        data.assertSourceFieldsUnchanged();
        data.assertSiblingUnchanged();
    }

    private List<Long> requestIds() {
        Response response = apiExecutor.executeWithQueryParams(data.endpoint("LIST"), UserRole.ADMIN,
                Map.of("storageIds", data.location.getId(), "size", 100));
        EntityChangeRequestFixture.success(response);
        return response.jsonPath().getList("content.id", Long.class);
    }

    /** A null request reference alone does not establish that the proposed object is absent. */
    private List<Long> proposedCatalogIds(Response request) {
        String name = request.jsonPath().getString("proposed.name");
        Map<String, Object> params = new LinkedHashMap<>();
        params.put("name", name);
        params.put("size", 100);
        if (!data.resource) params.put("storageIds", data.location.getId());
        Response catalog = apiExecutor.executeWithQueryParams(data.resource ? ApiEndpointDefinition.RESOURCE_GET_ALL
                : ApiEndpointDefinition.TECH_MAP_GET_ALL, UserRole.ADMIN, params);
        EntityChangeRequestFixture.success(catalog);
        List<Map<String, Object>> entries = catalog.jsonPath().getList("content");
        return entries.stream().filter(row -> name.equals(row.get("name")))
                .map(row -> ((Number) row.get("id")).longValue()).toList();
    }

    @Step("Анонімний доступ відхиляється без зміни запиту")
    private void anonymousAccess() {
        long id = data.create(true);
        Response before = data.read(id);
        for (String op : List.of("GET", "APPLY", "REJECT")) {
            Response response = apiExecutor.execute(data.endpoint(op), UserRole.ANONYMOUS,
                    op.equals("GET") ? null : Map.of("comment", "unauthorized"), id);
            assertThat(response.statusCode()).as("Anonymous %s", op).isIn(401, 403);
        }
        assertThat(data.read(id).asString()).isEqualTo(before.asString());
        data.assertSourceFieldsUnchanged();
        data.assertSiblingUnchanged();
    }

    @Step("Barrier: два погодження і відмова одного snapshot виконуються конкурентно")
    private void concurrentDecision() throws Exception {
        long id = data.create(true);
        Response snapshot = data.read(id); // warms the cached ADMIN session before threads
        String expectedName = snapshot.jsonPath().getString("proposed.name");
        CountDownLatch ready = new CountDownLatch(3), start = new CountDownLatch(1);
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            List<Future<Decision>> futures = new ArrayList<>();
            for (boolean apply : new boolean[]{true, true, false}) futures.add(pool.submit(() -> {
                ready.countDown();
                if (!start.await(15, TimeUnit.SECONDS)) throw new IllegalStateException("Barrier timeout");
                long begin = System.nanoTime();
                Response response = data.decide(id, apply, "concurrent " + apply);
                return new Decision(apply, response.statusCode(), begin, System.nanoTime());
            }));
            assertThat(ready.await(15, TimeUnit.SECONDS)).isTrue();
            start.countDown();
            List<Decision> outcomes = new ArrayList<>();
            for (Future<Decision> future : futures) outcomes.add(future.get(60, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent client intervals (monotonic ns)", outcomes.toString());
            // Read and track every successful result before asserting; cleanup must cover unexpected successes.
            Response finalState = data.read(id);
            List<Long> ids = data.selectableIds();
            data.assertSiblingUnchanged();
            assertThat(outcomes.stream().mapToLong(Decision::begin).max().orElseThrow())
                    .as("Client intervals overlap; this does not establish DB transaction overlap")
                    .isLessThan(outcomes.stream().mapToLong(Decision::end).min().orElseThrow());
            assertThat(outcomes.stream().filter(o -> o.status == 200).count()).as("Exactly one terminal decision").isEqualTo(1);
            assertThat(outcomes.stream().map(Decision::status).toList()).containsOnly(200, 409);
            Decision winner = outcomes.stream().filter(o -> o.status == 200).findFirst().orElseThrow();
            assertThat(finalState.jsonPath().getString("status")).isEqualTo(winner.apply ? "APPLIED" : "REJECTED");
            if (winner.apply) {
                long created = ((Number) finalState.jsonPath().get(data.entityIdField())).longValue();
                assertThat(data.rawEntity(created).jsonPath().getString("name")).isEqualTo(expectedName);
                assertThat(ids).contains(created);
            }
            // Only owned proposal-name rows count; no assertion over the shared catalog.
            if (data.resource) {
                Response list = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.ADMIN,
                        Map.of("name", expectedName, "size", 100));
                EntityChangeRequestFixture.success(list);
                assertThat(list.jsonPath().getList("content.name", String.class).stream().filter(expectedName::equals).count())
                        .isEqualTo(winner.apply ? 1 : 0);
            } else {
                assertThat(new com.erp.fixtures.TechnologicalMapFixture(testContext, apiExecutor).listByQuery(UserRole.ADMIN,
                        com.erp.models.query.TechnologicalMapListQuery.forStorage(data.location.getId()).toBuilder().name(expectedName).build()))
                        .hasSize(winner.apply ? 1 : 0);
            }
        }
    }

    private record Decision(boolean apply, int status, long begin, long end) {}
}
