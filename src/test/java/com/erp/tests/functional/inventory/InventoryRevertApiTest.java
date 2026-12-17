package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.access.GrantScopeKind;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;

import static com.erp.models.response.InventoryEventResponse.Type.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-INV-REVERT")
public class InventoryRevertApiTest extends BaseFunctionalTest {
    private InventoryRevertFixture data;
    private UserFixture users;

    @BeforeMethod(alwaysRun = true)
    public void prepareOwnedScenario() {
        data = new InventoryRevertFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnedScenario() {
        try { if (data != null) data.cleanup(); }
        finally { if (users != null) users.deactivateTrackedUsers(); }
    }

    @Test
    @TestCaseId("TC-INV-REVERT-API-001")
    @Description("UI snapshot із version/knownResourceIds та removed=true для B; POST revert {comment}; GET точних кількостей, партій, історії та control.")
    public void restoresStockBatchesAndOnlyItsHistory() {
        data.count();
        assertThat(data.revert("Звірку проведено помилково").statusCode()).isEqualTo(200);
        data.assertRestored();
        data.assertRequested("Звірку проведено помилково");
    }

    @Test
    @TestCaseId("TC-INV-REVERT-API-002")
    public void sameRequestCanBeCountedAndRevertedAgain() {
        data.count();
        assertThat(data.revert("  Повторний підрахунок  ").statusCode()).isEqualTo(200);
        data.assertRequested("Повторний підрахунок");
        data.assertRestored();
        var opened = data.inventory.approveInventory(data.source.getId(), UserRole.ADMIN, "recount");
        assertThat(opened.getId()).isEqualTo(data.process.getId());
        data.inventory.conductInventory(data.source.getId(), UserRole.ADMIN, data.request(Map.of(
                data.surplus.getId(), 12.0, data.shortage.getId(), 5.0, data.sibling.getId(), 7.0), false));
        assertThat(data.read(data.process.getId()).getState()).isEqualTo("CLOSED");
        assertThat(data.stock(data.source.getId())).containsEntry(data.surplus.getId(), 12.0);
        assertThat(data.revert(null).statusCode()).isEqualTo(200);
        data.assertRestored(); data.assertRequested(null);
        assertThat(data.revert(null).statusCode()).isEqualTo(409);
        data.assertRestored();
    }

    @DataProvider(name = "uncounted")
    public Object[][] uncounted() { return new Object[][]{{"REQUESTED"}, {"OPEN"}, {"REJECTED"}, {"CLOSED"}}; }

    @Test(dataProvider = "uncounted")
    @TestCaseId("TC-INV-REVERT-API-003")
    public void rejectsUncountedStates(String state) {
        var requested = data.inventory.requestInventory(data.source.getId(), UserRole.ADMIN, data.marker);
        if (state.equals("OPEN") || state.equals("CLOSED")) data.inventory.openSession(data.source.getId());
        if (state.equals("CLOSED")) data.inventory.closeSession(data.source.getId());
        if (state.equals("REJECTED")) data.inventory.rejectInventory(data.source.getId(), UserRole.ADMIN, "rejected");
        var before = data.read(requested.getId());
        assertThat(data.revert(data.source.getId(), requested.getId(), UserRole.ADMIN, null).statusCode()).isEqualTo(409);
        assertThat(data.read(requested.getId())).isEqualTo(before);
        data.assertRestored();
    }

    @Test
    @TestCaseId("TC-INV-REVERT-API-004")
    public void rejectsPreviousAndMismatchedLocation() {
        data.count();
        var before = data.read(data.process.getId());
        var stock = data.stock(data.source.getId()); var batches = data.batches(); var history = data.historyIds();
        assertThat(data.revert(data.control.getId(), data.process.getId(), UserRole.ADMIN, null).statusCode()).isEqualTo(404);
        data.inventory.requestInventory(data.source.getId(), UserRole.ADMIN, data.marker + " newer");
        assertThat(data.revert(null).statusCode()).isEqualTo(409);
        assertThat(data.read(data.process.getId())).isEqualTo(before);
        assertThat(data.stock(data.source.getId())).isEqualTo(stock);
        assertThat(data.batches()).isEqualTo(batches); assertThat(data.historyIds()).isEqualTo(history);
        data.assertControl();
    }

    @Test
    @TestCaseId("TC-INV-REVERT-API-005")
    public void requiresAdjustOnExactLocation() {
        data.count();
        users = new UserFixture(testContext, apiExecutor);
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(actor.userId(), List.of(), List.of("inventory.status", "inventory.read"),
                GrantScopeKind.LOCATION, data.source.getId());
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
        var before = data.read(data.process.getId()); var stock = data.stock(data.source.getId());
        assertThat(data.revert(data.source.getId(), data.process.getId(), UserRole.DYNAMIC_LOCATION_OWNER, null).statusCode()).isEqualTo(403);
        assertThat(data.read(data.process.getId())).isEqualTo(before);
        assertThat(data.stock(data.source.getId())).isEqualTo(stock);
        access.ensureGrants(actor.userId(), List.of(), List.of("inventory.adjust"), GrantScopeKind.LOCATION, data.source.getId());
        var control = data.processes(data.control.getId()).getLast();
        assertThat(data.revert(data.control.getId(), control.getId(), UserRole.DYNAMIC_LOCATION_OWNER, null).statusCode()).isEqualTo(403);
        assertThat(data.revert(data.source.getId(), data.process.getId(), UserRole.DYNAMIC_LOCATION_OWNER, null).statusCode()).isEqualTo(200);
        data.assertRestored(); data.assertRequested(null);
        assertThat(data.read(data.process.getId()).lastEvent(REVERTED).createdBy()).isEqualTo(actor.username());
    }

    private record Timed(long start, long end, int status) {}

    @Test
    @TestCaseId("TC-INV-REVERT-API-006")
    @Description("Два POST {comment} з одного CLOSED snapshot; прогріта ADMIN сесія; latch; клієнтське перекриття не доводить перекриття транзакцій БД. "
            + "Відомий дефект (dev, 26.11.2026): обидва POST повертають 200, B=8 після подвійного відкату +3. "
            + "Очікується рівно один 200, другий 409 і B=5. Докази: docs/audits/2026-11-26/inventory-revert-r1/report.md.")
    public void concurrentRevertAppliesExactlyOnce() throws Exception {
        // Shortage-only reversal adds stock: a duplicated rollback cannot be hidden by
        // a negative-stock check on an unrelated surplus or newly added resource.
        data.count(Map.of(data.surplus.getId(), 10.0, data.shortage.getId(), 2.0,
                data.sibling.getId(), 7.0), false);
        data.inventory.getInventoryState(data.source.getId(), UserRole.ADMIN); // Warm session before worker threads.
        var ready = new CountDownLatch(2); var start = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(2)) {
            Callable<Timed> action = () -> {
                ready.countDown();
                if (!start.await(15, TimeUnit.SECONDS)) throw new IllegalStateException("Barrier timeout");
                long began = System.nanoTime();
                Response response = data.revert("concurrent");
                return new Timed(began, System.nanoTime(), response.statusCode());
            };
            var a = pool.submit(action); var b = pool.submit(action);
            assertThat(ready.await(15, TimeUnit.SECONDS)).isTrue(); start.countDown();
            var first = a.get(60, TimeUnit.SECONDS); var second = b.get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Client request intervals (monotonic ns)", first + "\n" + second);
            assertThat(Math.max(first.start(), second.start())).isLessThan(Math.min(first.end(), second.end()));
            var statuses = List.of(first.status(), second.status());
            // Verify persisted data even if status validation will fail.
            data.assertRestored(); data.assertRequested("concurrent");
            assertThat(statuses).containsExactlyInAnyOrder(200, 409);
        }
    }

    @Test
    @TestCaseId("TC-INV-REVERT-API-007")
    public void usedSurplusRejectsEntireRollback() {
        data.count();
        // A real issue consumes stock without making a newer inventory process.
        var relocations = new RelocationFixture(testContext, apiExecutor);
        var issued = relocations.createSend(UserRole.ADMIN, data.source.getId(), data.control.getId(), data.surplus.getId(), 13.0);
        try {
            var before = data.read(data.process.getId()); var stock = data.stock(data.source.getId());
            var batches = data.batches(); var history = data.historyIds();
            assertThat(data.revert(null).statusCode()).isEqualTo(400);
            assertThat(data.read(data.process.getId())).isEqualTo(before);
            assertThat(data.stock(data.source.getId())).isEqualTo(stock);
            assertThat(data.batches()).isEqualTo(batches); assertThat(data.historyIds()).isEqualTo(history);
            assertThat(data.stock(data.control.getId())).containsEntry(data.surplus.getId(), 9.0);
        } finally {
            relocations.resolve(UserRole.ADMIN, issued.getId(), data.control.getId(), com.erp.enums.RelocationState.FINISHED);
        }
    }

    @Test
    @TestCaseId("TC-INV-REVERT-API-008")
    @Description("Сумісні паралельні дії: rollback нестачі B 5→2 повертає 3, видача списує 1. Два POST через barrier; кінцевий B=4, без lost update. "
            + "Відомий дефект (dev, 26.11.2026): rollback=200, сумісна видача=409 з повідомленням про конкурентну зміну, version=null. "
            + "За AC-05 очікуються два успішні запити та B=4. Докази: docs/audits/2026-11-26/inventory-revert-r1/report.md.")
    public void concurrentIssueAndRevertPreserveBothDeltas() throws Exception {
        data.count(Map.of(data.surplus.getId(), 10.0, data.shortage.getId(), 2.0,
                data.sibling.getId(), 7.0), false);
        var relocations = new RelocationFixture(testContext, apiExecutor);
        var payload = com.erp.data.factories.relocation.RelocationDataFactory.buildSendRequest(
                data.source.getId(), data.control.getId(), data.shortage.getId(), 1.0, data.marker + " compatible issue");
        data.inventory.getInventoryState(data.source.getId(), UserRole.ADMIN);
        var ready = new CountDownLatch(2); var start = new CountDownLatch(1);
        var issued = new java.util.concurrent.atomic.AtomicReference<Long>();
        try (var pool = Executors.newFixedThreadPool(2)) {
            var revert = pool.submit(() -> {
                ready.countDown();
                if (!start.await(15, TimeUnit.SECONDS)) throw new IllegalStateException("Barrier timeout");
                long began = System.nanoTime();
                var response = data.revert("compatible");
                return new Timed(began, System.nanoTime(), response.statusCode());
            });
            var issue = pool.submit(() -> {
                ready.countDown();
                if (!start.await(15, TimeUnit.SECONDS)) throw new IllegalStateException("Barrier timeout");
                long began = System.nanoTime();
                var response = relocations.sendRaw(UserRole.ADMIN, payload);
                long ended = System.nanoTime();
                if (response.statusCode() == 200) issued.set(response.jsonPath().getLong("id"));
                return new Timed(began, ended, response.statusCode());
            });
            assertThat(ready.await(15, TimeUnit.SECONDS)).isTrue(); start.countDown();
            var a = revert.get(60, TimeUnit.SECONDS); var b = issue.get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Client request intervals (monotonic ns)", a + "\n" + b);
            assertThat(Math.max(a.start(), b.start())).isLessThan(Math.min(a.end(), b.end()));
            assertThat(a.status()).isEqualTo(200); assertThat(b.status()).isEqualTo(200);
            var expected = new HashMap<>(data.baseline()); expected.put(data.shortage.getId(), 4.0);
            assertThat(data.stock(data.source.getId())).isEqualTo(expected);
            assertThat(data.inventory.getBatchesByResource(data.source.getId(), data.shortage.getId(), UserRole.ADMIN)
                    .stream().mapToDouble(row -> row.getAmount() == null ? 0 : row.getAmount()).sum()).isEqualTo(4.0);
            assertThat(data.historyIds()).noneSatisfy(row -> assertThat(row.getComment()).isEqualTo(data.marker + " completed"));
            data.assertRequested("compatible"); data.assertControl();
        } finally {
            if (issued.get() != null) {
                relocations.resolve(UserRole.ADMIN, issued.get(), data.control.getId(), com.erp.enums.RelocationState.FINISHED);
            }
        }
        // Completed internal relocations are retained; fixture cleanup zeros both owned locations.
        assertThat(data.stock(data.source.getId())).containsEntry(data.shortage.getId(), 4.0);
        assertThat(data.stock(data.control.getId())).containsEntry(data.surplus.getId(), 9.0)
                .containsEntry(data.shortage.getId(), 1.0);
    }
}
