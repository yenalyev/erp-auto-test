package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.UserRole;
import com.erp.enums.BusinessRole;
import com.erp.fixtures.RelocationBatchQuickFillFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation") @Feature("Batch quick fill — concurrent stock safety")
public class RelocationBatchQuickFillApiTest extends BaseFunctionalTest {
    private RelocationBatchQuickFillFixture f;
    private UserFixture users;
    private final List<ApiExecutor> raceClients = new ArrayList<>();
    private Map<UUID, Double> beforeBatches;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareQuickFill() {
        f = new RelocationBatchQuickFillFixture(testContext, apiExecutor); f.prepareQuickFill();
        users = new UserFixture(testContext, apiExecutor);
        Allure.step("Create two independent owners with access to the same sender and recipient", () -> {
            for (int i = 0; i < 2; i++) {
                var actor = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                        List.of(f.sender, f.recipient));
                var client = new ApiExecutor(sessionClient, authService);
                // Bind and warm both browser logins before entering worker threads.
                client.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
                raceClients.add(client);
            }
            assertThat(raceClients.get(0).usernameForRole(UserRole.DYNAMIC_LOCATION_OWNER))
                    .isNotEqualTo(raceClients.get(1).usernameForRole(UserRole.DYNAMIC_LOCATION_OWNER));
            assertThat(raceClients.get(0).sessionCookies(UserRole.DYNAMIC_LOCATION_OWNER)
                    .equals(raceClients.get(1).sessionCookies(UserRole.DYNAMIC_LOCATION_OWNER)))
                    .as("Distinct authenticated sessions (cookie values are not logged)").isFalse();
            Allure.addAttachment("Concurrent actors", "Two distinct users and sessions; both granted own sender/recipient only");
        });
    }
    @AfterClass(alwaysRun = true)
    public void cleanupQuickFill() {
        try { if (f != null) f.cleanupQuickFill(); }
        finally { if (users != null) users.deactivateTrackedUsers(); }
    }

    @Test(priority = 1) @TestCaseId("TC-REL-QF-API-001")
    @Description("Two independently authenticated location owners submit max-filled client payloads with the same batchUuid and amount 100; exactly one may debit it. "
            + "Client intervals must overlap; no claim of DB transaction overlap. "
            + "Історичний дефект CPMA-6677: конкурентний програш повертав HTTP 500 замість контрольованого 400/409/412; очікування не послаблюється.")
    public void concurrentMaximumCannotDoubleSpendBatch() throws Exception {
        var results = concurrent(body(0, 100), body(0, 100));
        verify(results, 15.75);
        assertThat(results.stream().filter(t -> t.response.statusCode() == 200).count()).isEqualTo(1);
        assertThat(results.stream().filter(t -> t.response.statusCode() != 200).toList())
                .singleElement().satisfies(t -> {
                    assertThat(t.response.statusCode()).as(t.response.asString()).isIn(400, 409, 412);
                    assertThat(t.response.asString()).isNotBlank().doesNotContain("Something went wrong")
                            .containsPattern("(?iu)(залиш|недостат|змін|конфлікт|insufficient|stock|batch|balance|changed|conflict|available|кільк|парті)");
                });
    }

    @Test(priority = 2) @TestCaseId("TC-REL-QF-API-002")
    @Description("Two compatible payloads debit the same 12.5-unit batch by 2.5 and 3.25 concurrently; both must persist without lost update or mixed batch identity.")
    public void compatibleConcurrentBatchIssuesBothPersist() throws Exception {
        double before = f.stock(f.sender, f.product);
        var results = concurrent(body(1, 2.5), body(1, 3.25));
        verify(results, before - 5.75);
        assertThat(results).allSatisfy(t -> assertThat(t.response.statusCode()).as(t.response.asString()).isEqualTo(200));
    }

    @Test(priority = 3) @TestCaseId("TC-REL-QF-API-003")
    public void batchPayloadHonorsCreatedLocationPermissions() {
        var outsider = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(f.control));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, outsider.username(), outsider.password());
        var request = body(2, 1);
        double before = f.stock(f.sender, f.product);
        var rejected = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, UserRole.DYNAMIC_LOCATION_OWNER, request);
        assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(403);
        assertThat(f.stock(f.sender, f.product)).isEqualTo(before); f.assertIsolation();
        var owner = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(f.sender, f.recipient));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, owner.username(), owner.password());
        var accepted = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, UserRole.DYNAMIC_LOCATION_OWNER, request);
        if (accepted.statusCode() == 200) f.trackSend(accepted.jsonPath().getLong("id"));
        assertThat(accepted.statusCode()).as(accepted.asString()).isEqualTo(200);
        var saved = f.saved(accepted.jsonPath().getLong("id"));
        assertThat(saved.getItems().getFirst().getBatches().getFirst().getBatchUuid()).isEqualTo(f.batches.get(2).getBatchUuid());
        assertThat(saved.getItems().getFirst().getAmount()).isEqualByComparingTo("1");
        assertThat(f.stock(f.sender, f.product)).isEqualTo(before - 1); f.assertIsolation();
    }

    private RelocationOutputRequest body(int index, double amount) {
        var b = f.batches.get(index);
        return RelocationDataFactory.buildSendWithBatch(f.sender.getId(), f.recipient.getId(), f.product.getId(),
                amount, b.getBatchUuid(), b.getBatchNumber(), Boolean.TRUE.equals(b.getIsProduced()))
                .toBuilder().description(f.marker + "-race-" + UUID.randomUUID())
                .sendingPersonName("Autotest").sendingPersonRank("Autotest").build();
    }

    private record Timed(Response response, RelocationOutputRequest request, long start, long end) { }
    private List<Timed> concurrent(RelocationOutputRequest one, RelocationOutputRequest two) throws Exception {
        beforeBatches = currentBatches();
        var barrier = new CyclicBarrier(2);
        try (var pool = Executors.newFixedThreadPool(2)) {
            List<Future<Timed>> futures = new ArrayList<>();
            var requests = List.of(one, two);
            for (int i = 0; i < requests.size(); i++) {
                var request = requests.get(i);
                var client = raceClients.get(i);
                futures.add(pool.submit(() -> {
                barrier.await(10, TimeUnit.SECONDS);
                long start = System.nanoTime();
                Response response = client.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, UserRole.DYNAMIC_LOCATION_OWNER, request);
                if (response.statusCode() == 200) f.trackSend(response.jsonPath().getLong("id"));
                return new Timed(response, request, start, System.nanoTime());
                }));
            }
            List<Timed> result = new ArrayList<>();
            for (var future : futures) result.add(future.get(60, TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent client intervals", result.stream().map(t ->
                    "startNs=" + t.start + ";endNs=" + t.end + ";HTTP=" + t.response.statusCode()
                            + ";body=" + t.response.asString()).toList().toString());
            assertThat(Math.max(result.get(0).start, result.get(1).start)).as("Overlapping client intervals")
                    .isLessThan(Math.min(result.get(0).end, result.get(1).end));
            return result;
        }
    }

    private void verify(List<Timed> results, double expected) {
        Map<UUID, Double> expectedBatches = new HashMap<>(beforeBatches);
        for (var t : results) if (t.response.statusCode() == 200) {
            var batchInput = t.request.getItems().getFirst().getBatches().getFirst();
            expectedBatches.compute(batchInput.getBatchUuid(), (id, amount) -> amount - batchInput.getAmount().doubleValue());
            var saved = f.saved(t.response.jsonPath().getLong("id"));
            assertThat(saved.getItems()).singleElement().satisfies(item -> {
                var input = t.request.getItems().getFirst();
                assertThat(item.getAmount()).isEqualByComparingTo(input.getAmount());
                assertThat(item.getBatches()).singleElement().satisfies(batch -> {
                    assertThat(batch.getBatchUuid()).isEqualTo(input.getBatches().getFirst().getBatchUuid());
                    assertThat(batch.getAmount()).isEqualByComparingTo(input.getAmount());
                });
            });
        }
        assertThat(f.stock(f.sender, f.product)).isEqualTo(expected);
        expectedBatches.values().removeIf(amount -> amount == 0.0);
        Map<UUID, Double> actualBatches = currentBatches();
        Allure.addAttachment("Concurrent batch GET verification", "before=" + beforeBatches
                + ";expected=" + expectedBatches + ";actual=" + actualBatches);
        assertThat(actualBatches).isEqualTo(expectedBatches);
        assertThat(f.stock(f.recipient, f.product)).isZero(); f.assertIsolation();
    }

    private Map<UUID, Double> currentBatches() {
        Map<UUID, Double> values = new HashMap<>();
        f.inventory.getBatchesByResource(f.sender.getId(), f.product.getId(), UserRole.ADMIN)
                .stream().filter(b -> b.getAmount() > 0).forEach(b -> values.put(b.getBatchUuid(), b.getAmount()));
        return values;
    }
}
