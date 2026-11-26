package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.GlobalPlanSelectiveFixture;
import com.erp.models.response.PlanResponse;
import com.erp.pages.GlobalPlanWizardPage;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;

import static com.erp.fixtures.GlobalPlanSelectiveFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Production Planning") @Feature("Global plan — selective regeneration")
public class GlobalPlanSelectiveRegenerationTest extends BaseUITest {
    private GlobalPlanSelectiveFixture data;
    @BeforeMethod(alwaysRun = true) public void prepareSelective() { data = new GlobalPlanSelectiveFixture(testContext, apiExecutor); data.prepare(); }
    @AfterMethod(alwaysRun = true) public void cleanupSelective() { if (data != null) { try { data.cleanup(); } finally { data = null; } } }

    @Test @TestCaseId("TC-GP-SELECT-API-001")
    @Description("Arrange generate+persisted assignments, manually add/remove/change B; structural P map version+1 requires S20→30 on A. Preview is read-only, generate uses saved replay blocks/takeGenerated=[]; exact B/control preserved, repeat is idempotent.")
    public void unaffectedManualChangesSurviveRecalculationAndReplay() {
        data.changeMap();
        var preview = data.preview(); ok(preview);
        Allure.addAttachment("Selective preview", preview.asString());
        assertThat(preview.jsonPath().getList("locations.storage.id", Long.class)).contains(data.a.getId());
        data.assertUnchangedAll();
        ok(data.generate(data.recalculated, List.of(), UserRole.ADMIN)); data.assertUpdated(data.planB);
        var a = data.locationPlan(data.a);
        ok(data.generate(data.recalculated, List.of(), UserRole.ADMIN)); data.assertUpdated(data.planB);
        assertThat(data.locationPlan(data.a)).usingRecursiveComparison().isEqualTo(a);
    }

    @Test @TestCaseId("TC-GP-SELECT-API-002")
    @Description("On affected A manually set S27, then structural map gives S30. Explicit real-client takeGenerated [{storageId:A,resourceId:S}] accepts only that override; unrelated B's added/removed/edited resources and control remain exact.")
    public void explicitConflictChoiceUpdatesAffectedLocationOnly() {
        ok(data.update(data.planA.getId(), data.affectedConflictBody())); data.planA = data.readPlan(data.planA.getId());
        data.changeMap();
        var preview = data.preview(); ok(preview); Allure.addAttachment("Explicit conflict preview", preview.asString());
        assertThat(preview.jsonPath().getList("locations.lines.change").toString()).contains("CONFLICT");
       data.assertUnchangedAll();
        ok(data.generate(data.recalculated, List.of(Map.of("storageId", data.a.getId(), "resourceId", data.semi.getId())), UserRole.ADMIN));
        data.assertUpdated(data.planB);
    }

    @Test @TestCaseId("TC-GP-SELECT-API-003")
    @Description("Replay original persisted snapshot after tech-map structural edit: controlled400 before reassignment; local plans and persisted map references remain unchanged. This guards the original stale-map flow without empty assignments.")
    public void staleSnapshotDoesNotDestroyManualPlans() {
        data.changeMap();
        var response = data.generate(data.savedSnapshot, List.of(), UserRole.ADMIN);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
        data.assertUnchangedAll();
        assertThat(GlobalPlanSelectiveFixture.mapIds(data.readGlobal().getDecomposition())).contains(data.productMap.getId()).doesNotContain(data.newProductMap.getId());
    }

    @Test @TestCaseId("TC-GP-SELECT-API-004")
    @Description("Створений користувач має global-plan.read. Прямий запит генерації повертає 403. Локальні плани та ручний план B зберігаються.")
    public void readerCannotRegeneratePlans() {
        data.changeMap();
        var actor = data.users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of("global-plan.read"));
        var slot = UserRole.DYNAMIC_GLOBAL_ACTOR;
        try {
            apiExecutor.setSessionForRole(slot, actor.username(), actor.password());
            assertThat(apiExecutor.execute(ApiEndpointDefinition.GLOBAL_PLAN_GET_BY_ID, slot, null, data.gp.getId()).statusCode()).isEqualTo(200);
            var denied = data.generate(data.recalculated, List.of(), slot);
            assertThat(denied.statusCode()).as(denied.asString()).isEqualTo(403);
            data.assertUnchangedAll();
        } finally {
            apiExecutor.restoreDefaultSessionForRole(slot); data.users.deactivateTrackedUsers();
            assertThat(data.users.getUser(UserRole.ADMIN, actor.userId()).isEnabled()).isFalse();
        }
    }

    private record Timed(Response response, long start, long end) {}

    @Test @TestCaseId("TC-GP-SELECT-API-005")
    @Description("Compatible race: regenerate A and concurrently edit unaffected B T101/M8 from the same starting snapshot. Warm session, barrier, proven client overlap. Controlled409 retried only after GET. Both logical changes survive, B ID stable, control untouched.")
    public void concurrentUnrelatedManualEditIsPreserved() throws Exception { race(true); }
    @Test @TestCaseId("TC-GP-SELECT-API-006")
    @Description("Two simultaneous regenerations from the same persisted replay must not duplicate location plans or wipe manual B. 200/409 only; controlled409 reread/retry once. Final A S30, exact B/control, one plan per location, current map snapshot.")
    public void concurrentRegenerationReplayIsIdempotent() throws Exception { race(false); }

    private void race(boolean manualEdit) throws Exception {
        data.changeMap();
        var edit = data.manualBody(101, 8);
        ok(apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN));
        var ready = new CountDownLatch(2); var start = new CountDownLatch(1);
        var pool = Executors.newFixedThreadPool(2); var futures = new ArrayList<Future<Timed>>();
        try {
            for (int i = 0; i < 2; i++) {
                final boolean doEdit = manualEdit && i == 1;
                futures.add(pool.submit(() -> {
                    ready.countDown(); if (!start.await(15, TimeUnit.SECONDS)) throw new IllegalStateException("barrier timeout");
                    long began = System.nanoTime();
                    var response = doEdit ? data.update(data.planB.getId(), edit) : data.generate(data.recalculated, List.of(), UserRole.ADMIN);
                    return new Timed(response, began, System.nanoTime());
                }));
            }
            assertThat(ready.await(15, TimeUnit.SECONDS)).isTrue(); start.countDown();
            var results = new ArrayList<Timed>(); for (var f : futures) results.add(f.get(90, TimeUnit.SECONDS));
            Allure.addAttachment("Selective regeneration concurrent intervals", "manualEdit=" + manualEdit + "; " + results.stream().map(r -> r.start + ".." + r.end + " HTTP=" + r.response.statusCode()).toList());
            assertThat(results.stream().mapToLong(Timed::start).max().orElseThrow()).isLessThan(results.stream().mapToLong(Timed::end).min().orElseThrow());
            for (int i = 0; i < 2; i++) {
                var response = results.get(i).response;
                assertThat(response.statusCode()).as(response.asString()).isIn(200,409);
                if (response.statusCode() == 409) {
                    Allure.addAttachment("State before controlled retry", "B=" + data.readPlan(data.planB.getId()) + "; GP=" + data.readGlobal());
                    response = manualEdit && i == 1 ? data.update(data.planB.getId(), edit) : data.generate(data.recalculated, List.of(), UserRole.ADMIN);
                    ok(response);
                }
            }
            PlanResponse expectedB = data.planB;
            if (manualEdit) {
                expectedB = data.readPlan(data.planB.getId());
                assertThat(expectedB.getDescription()).isEqualTo(edit.getDescription());
                GlobalPlanSelectiveFixture.assertOutput(expectedB, Map.of(data.t.getId(),101.0,data.v.getId(),7.0,data.manual.getId(),8.0));
            }
            data.assertUpdated(expectedB);
            assertThat(data.plans(data.a)).hasSize(1);
        } finally { start.countDown(); pool.shutdownNow(); pool.awaitTermination(30, TimeUnit.SECONDS); }
    }

    private GlobalPlanWizardPage openRecalculation() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain()); injectAllLocationsView(UserRole.ADMIN);
        page.setViewportSize(1920, 1200);
        var wizard = new GlobalPlanWizardPage(page).openById(data.gp.getId()).openProductionTab().waitForDecompositionIdle();
        wizard.assignProduction(data.product.getName(), List.of(new GlobalPlanWizardPage.ProductionAssignment(data.a.getName(), data.newProductMap.getName(), "10")));
        wizard.assignProduction(data.semi.getName(), List.of(new GlobalPlanWizardPage.ProductionAssignment(data.a.getName(), data.semiMap.getName(), "30")));
        wizard.waitForDistributeEnabled().clickDistributeToLocations().proceedFromRequirementsTab();
        return wizard;
    }

    @Test @TestCaseId("TC-GP-SELECT-UI-001")
    @Description("Full UI re-open/reassign after real map version edit, open generation preview and cancel: no generate POST, no local-plan or snapshot mutation; unaffected manual B remains exact. API only arranges and reads evidence.")
    public void previewCancellationPreservesAllManualPlans() {
        data.changeMap(); openRecalculation();
        var mutations = new ArrayList<String>();
        page.onRequest(r -> { if (r.method().equals("POST") && r.url().endsWith("/global-plans/" + data.gp.getId() + "/generate")) mutations.add(r.postData()); });
        page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Створити плани по локаціям")).click();
        assertThat(page.getByTestId("generation-preview-dialog")).isVisible();
        attachScreenshot("TC-GP-SELECT-UI-001 — changed-location preview before cancel");
        page.getByTestId("generation-preview-cancel").click();
        assertThat(page.getByTestId("generation-preview-dialog")).hasCount(0);
        data.assertUnchangedAll(); assertThat(mutations).isEmpty();
        assertThat(GlobalPlanSelectiveFixture.mapIds(data.readGlobal().getDecomposition())).contains(data.productMap.getId());
    }

    @Test @TestCaseId("TC-GP-SELECT-UI-002")
    @Description("Affected A has manual S27 versus generated S30. Through actual wizard reassign map, preview the conflict, explicitly choose Нове for A/S, confirm real generate POST. GET A30, exact B add/delete/quantity and control untouched. Reopen verifies saved new assignment.")
    public void explicitUiChoicePreservesOtherLocations() {
        ok(data.update(data.planA.getId(), data.affectedConflictBody())); data.planA = data.readPlan(data.planA.getId());
        data.changeMap(); openRecalculation();
        page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Створити плани по локаціям")).click();
        assertThat(page.getByTestId("generation-preview-dialog")).isVisible();
        String row = "generation-preview-row-" + data.a.getId() + "-" + data.semi.getId();
        assertThat(page.getByTestId(row)).isVisible();
        page.getByTestId(row + "-take").click();
        attachScreenshot("TC-GP-SELECT-UI-002 — explicit affected resource choice");
        var response = page.waitForResponse(r -> r.request().method().equals("POST")
                && r.url().endsWith("/global-plans/" + data.gp.getId() + "/generate"), () -> page.getByTestId("generation-preview-confirm").click());
        var body = new io.restassured.builder.ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build();
        data.trackGeneration(body); ok(body);
        var choices = io.restassured.path.json.JsonPath.from(response.request().postData()).getList("takeGenerated");
        assertThat(choices).hasSize(1);
        data.assertUpdated(data.planB);
        attachScreenshot("TC-GP-SELECT-UI-002 — selectively regenerated plans");
    }
}
