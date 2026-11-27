package com.erp.tests.functional.production;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.ProductionAlternativeBatchFixture;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.request.ManufacturingListRequest;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.utils.helpers.ProductionStockAssertions;
import io.restassured.response.Response;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("Same-day production with alternative recipes")
public class ProductionAlternativeBatchApiTest extends BaseFunctionalTest {
    private ProductionAlternativeBatchFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareAlternativeRecipes() {
        data = new ProductionAlternativeBatchFixture(testContext, apiExecutor);
        data.prepare(getPlaywrightSessionProvider());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupRecords() { if (data != null) data.cleanupProductions(); }

    @AfterClass(alwaysRun = true)
    public void cleanupFixture() { if (data != null) data.cleanup(); }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-API-001")
    @Description("Реальний клієнтський POST: inputs + alternativeInputs(groupId, resourceId, amount), shift snapshot, одна дата. API приймає різні номери; автоматичний вибір номера перевіряє UI.")
    public void differentRecipesAndRepeatOnSameDay() {
        String batchA = data.marker + "-A", batchB = data.marker + "-B";
        var control = data.snapshot(data.control.getId());
        var before = data.snapshot(data.storage.getId());
        var first = create(batchA, false, false);
        var firstSaved = data.assertSaved(first.getId(), batchA, false, false);
        var afterFirst = data.snapshot(data.storage.getId());
        data.assertDelta(before, afterFirst, false, false);
        var second = create(batchB, true, false);
        data.assertSaved(second.getId(), batchB, true, false);
        var afterSecond = data.snapshot(data.storage.getId());
        data.assertDelta(afterFirst, afterSecond, true, false);
        assertThat(data.assertSaved(first.getId(), batchA, false, false)).isEqualTo(firstSaved);
        var repeated = create(batchA, false, false);
        data.assertSaved(repeated.getId(), batchA, false, false);
        data.assertDelta(afterSecond, data.snapshot(data.storage.getId()), false, false);
        data.assertBatchAmount(batchA, 2);
        data.assertBatchAmount(batchB, 1);
        assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-API-002")
    @Description("Arrange A; replay bulk як клієнт: валідний item у новій партії + несумісний alternativeInputs у партії A. Очікується атомарна відмова обох.")
    public void conflictingBulkIsAtomic() {
        String batch = data.marker + "-conflict";
        var first = create(batch, false, false);
        var saved = data.assertSaved(first.getId(), batch, false, false);
        var before = data.snapshot(data.storage.getId());
        var control = data.snapshot(data.control.getId());
        var bulk = data.request(data.marker + "-valid", false, false);
        bulk.setItems(List.of(bulk.getItems().getFirst(), data.request(batch, true, true).getItems().getFirst()));
        var response = data.post(bulk, data.storage.getId());
        Allure.addAttachment("Conflicting bulk validation", response.asString());
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(data.snapshot(data.storage.getId())).isEqualTo(before);
        assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
        assertThat(data.assertSaved(first.getId(), batch, false, false)).isEqualTo(saved);
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-API-003")
    @Description("Керівник має права лише на створену work-локацію; прямий POST на control не повинен змінювати жоден склад чи журнал.")
    public void foreignLocationIsForbidden() {
        var own = data.snapshot(data.storage.getId());
        var control = data.snapshot(data.control.getId());
        var request = data.request(data.marker + "-forbidden", true, true);
        request.setShift(null);
        assertThat(data.post(request, data.control.getId()).statusCode()).isEqualTo(403);
        assertThat(data.snapshot(data.storage.getId())).isEqualTo(own);
        assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-API-004")
    @Description("Два snapshot з одним batchNumber і різними alternativeInputs. Прогріта сесія; barrier; HTTP-інтервали мають перекриватися. До 3 раундів, зупинка на першому порушенні; усі 200 відстежуються до assert.")
    public void concurrentDifferentRecipesCannotShareBatch() throws Exception {
        for (int round = 0; round < 3; round++) {
            String batch = data.marker + "-race-conflict-" + round;
            var before = data.snapshot(data.storage.getId());
            var control = data.snapshot(data.control.getId());
            var outcomes = race(data.request(batch, false, false), data.request(batch, true, true));
            assertThat(outcomes.stream().filter(result -> result.response().statusCode() == 200).count())
                    .as("Exactly one recipe may claim the same batch").isEqualTo(1);
            var winner = outcomes.stream().filter(result -> result.response().statusCode() == 200).findFirst().orElseThrow();
            var loser = outcomes.stream().filter(result -> result.slot() != winner.slot()).findFirst().orElseThrow();
            assertThat(loser.response().statusCode()).as("Controlled conflict, never 500").isIn(400, 409);
            assertThat(loser.response().asString()).isNotBlank();
            var created = winner.response().jsonPath().getList("", ManufacturingItemResponse.class).getFirst();
            boolean alternatives = winner.slot() == 1;
            data.assertSaved(created.getId(), batch, alternatives, alternatives);
            data.assertDelta(before, data.snapshot(data.storage.getId()), alternatives, alternatives);
            data.assertBatchAmount(batch, 1);
            assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
        }
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-API-005")
    @Description("Два сумісні запити з одним номером і recipe snapshot одночасно. До 3 раундів. Обидва мають зберегтися; партія=2, журнал +2, точне подвійне списання без lost update.")
    public void concurrentSameRecipeDoesNotLoseStock() throws Exception {
        for (int round = 0; round < 3; round++) {
            String batch = data.marker + "-race-same-" + round;
            var before = data.snapshot(data.storage.getId());
            var control = data.snapshot(data.control.getId());
            var outcomes = race(data.request(batch, false, false), data.request(batch, false, false));
            assertThat(outcomes).allSatisfy(result -> assertThat(result.response().statusCode())
                    .as("Concurrent compatible save: %s", result.response().asString()).isEqualTo(200));
            List<Long> ids = new ArrayList<>();
            for (var outcome : outcomes) {
                var created = outcome.response().jsonPath().getList("", ManufacturingItemResponse.class).getFirst();
                ids.add(created.getId());
                data.assertSaved(created.getId(), batch, false, false);
            }
            assertThat(ids).doesNotHaveDuplicates();
            var after = data.snapshot(data.storage.getId());
            Map<Long, Double> delta = new LinkedHashMap<>();
            data.resourceIds().forEach(id -> delta.put(id, 0.0));
            data.map.getInput().forEach(input -> delta.merge(input.getResource().getId(), -2 * input.getAmount(), Double::sum));
            data.selections(false, false).forEach(input -> delta.merge(input.getResourceId(), -2 * input.getAmount(), Double::sum));
            delta.put(data.productId(), 2.0);
            ProductionStockAssertions.assertDelta(before.stock(), after.stock(), delta, data.productId());
            assertThat(after.journal()).isEqualTo(before.journal() + 2);
            data.assertBatchAmount(batch, 2);
            assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
        }
    }

    private record ConcurrentResult(int slot, long startNanos, long endNanos, Response response) { }

    @Step("Одночасно виконати два реальні POST зі спільного snapshot")
    private List<ConcurrentResult> race(ManufacturingListRequest first, ManufacturingListRequest second) throws Exception {
        var workers = Executors.newFixedThreadPool(2);
        var ready = new CountDownLatch(2);
        var release = new CountDownLatch(1);
        List<Future<ConcurrentResult>> futures = new ArrayList<>();
        List<ConcurrentResult> outcomes = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        try {
            var requests = List.of(first, second);
            for (int index = 0; index < requests.size(); index++) {
                int slot = index;
                futures.add(workers.submit(() -> {
                    ready.countDown();
                    if (!release.await(10, TimeUnit.SECONDS)) throw new IllegalStateException("Concurrent start gate timed out");
                    long start = System.nanoTime();
                    // Authentication was warmed by fixture.prepare; no browser calls on worker threads.
                    Response response = apiExecutor.execute(ApiEndpointDefinition.PRODUCTION_POST_CREATE,
                            ProductionAlternativeBatchFixture.ACTOR, requests.get(slot), String.valueOf(data.storage.getId()));
                    return new ConcurrentResult(slot, start, System.nanoTime(), response);
                }));
            }
            assertThat(ready.await(10, TimeUnit.SECONDS)).as("Both clients reached the start barrier").isTrue();
            release.countDown();
            for (var future : futures) {
                try { outcomes.add(future.get(90, TimeUnit.SECONDS)); }
                catch (Exception error) { errors.add(error.toString()); }
            }
        } finally {
            release.countDown();
            workers.shutdownNow();
        }
        // Track every accepted request before asserting the business invariant, including a broken race.
        for (var outcome : outcomes) {
            if (outcome.response().statusCode() == 200) {
                data.track(outcome.response().jsonPath().getList("", ManufacturingItemResponse.class), data.storage.getId());
            }
        }
        assertThat(errors).as("Concurrent HTTP execution").isEmpty();
        assertThat(outcomes).hasSize(2);
        StringBuilder evidence = new StringBuilder("Times are monotonic client timestamps; they do not prove DB transaction overlap.\n");
        long origin = outcomes.stream().mapToLong(ConcurrentResult::startNanos).min().orElseThrow();
        for (var outcome : outcomes) {
            evidence.append("client=").append(outcome.slot()).append(", startMs=")
                    .append((outcome.startNanos() - origin) / 1_000_000.0).append(", endMs=")
                    .append((outcome.endNanos() - origin) / 1_000_000.0).append(", HTTP=")
                    .append(outcome.response().statusCode()).append("\n").append(outcome.response().asString()).append("\n");
        }
        Allure.addAttachment("Concurrent production responses and overlap", evidence.toString());
        assertThat(outcomes.stream().mapToLong(ConcurrentResult::startNanos).max().orElseThrow())
                .as("HTTP request intervals overlap")
                .isLessThan(outcomes.stream().mapToLong(ConcurrentResult::endNanos).min().orElseThrow());
        return outcomes;
    }

    private ManufacturingItemResponse create(String batch, boolean first, boolean second) {
        var response = data.post(data.request(batch, first, second), data.storage.getId());
        assertThat(response.statusCode()).as("Create same-day production: %s", response.asString()).isEqualTo(200);
        return response.jsonPath().getList("", ManufacturingItemResponse.class).getFirst();
    }
}
