package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.OrderMergeFixture;
import com.erp.models.response.OrderResponse;
import com.erp.pages.*;
import com.microsoft.playwright.*;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.fixtures.OrderMergeFixture.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Orders") @Feature("Об'єднання активних замовлень")
public class OrderMergeTest extends BaseUITest {
    private OrderMergeFixture d;
    private boolean contextReady;
    @BeforeClass(alwaysRun=true,dependsOnMethods="baseTestClassSetup") public void prepareMergeContext() { d=new OrderMergeFixture(testContext,apiExecutor);d.prepare(getPlaywrightSessionProvider());contextReady=true; }
    @BeforeMethod(alwaysRun=true) public void arrangeMerge() { if(!contextReady)throw new org.testng.SkipException("See prepareMergeContext failure");d.arrange(); }
    @AfterMethod(alwaysRun=true) public void cleanupMergeOrders() { if(contextReady)d.cleanupOrders(); }
    @AfterClass(alwaysRun=true) public void cleanupMergeContext() { if(d!=null)d.cleanup(); }

    @Test @TestCaseId("TC-ORD-MERGE-API-001")
    @Description("ordersApi.merge sends {storageId,orderIds}. Real order-admin merges two NEW orders, sums decimal lines, inherits every comment once; GET verifies destination, sources terminal, control and stock unchanged. Replay of consumed IDs rejected without phantom order.")
    public void adminMergesQuantitiesAndCommentsAndRejectsReplay() {
        var response=d.merge(MANAGER);ok(response);d.assertMerged(response.jsonPath().getLong("id"));
        d.snapshot();var replay=d.merge(MANAGER);assertThat(replay.statusCode()).as(replay.asString()).isIn(400,409);d.assertUnchanged();
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-002")
    @Description("Confirmed handler is gatheringStorage. Sources belong to requester A, assigned IN_PROGRESS to separate owned gathering H. HEAD has only Керівник локації on H, no grant on A. Real body still storageId=A. Expected200 even if deployed permissions deny.")
    public void handlerLocationHeadCanMerge() {
        d.prepareHandlerOrders(getPlaywrightSessionProvider(),true);
        var response=d.merge(HEAD);if(response.statusCode()!=200)d.assertUnchanged();ok(response);d.assertMerged(response.jsonPath().getLong("id"));
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-003")
    @Description("Different requester A/B are rejected server-side with400 even when actor may manage both. Exact states/lines/comments/count/stock unchanged.")
    public void differentRequestersAreRejectedAtomically() {
        // Both destinations are absent, so only the requester differs; the point guard cannot mask this check.
        var local=d.create(d.a,null,Map.of(d.r1.getId(),5.0));
        var other=d.create(d.b,null,Map.of(d.r1.getId(),9.0));d.snapshot();
        var r=d.merge(MANAGER,d.a.getId(),List.of(local.getId(),other.getId()));assertThat(r.statusCode()).as(r.asString()).isEqualTo(400);d.assertUnchanged();
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-004")
    @Description("Count guards cannot be bypassed: zero IDs, one ID and duplicate same ID. Each request must fail400 without mutation or phantom order.")
    public void fewerThanTwoDistinctOrdersAreRejected() {
        for(var ids:List.of(List.<Long>of(),List.of(d.first.getId()),List.of(d.first.getId(),d.first.getId()))) {
            var r=d.merge(MANAGER,d.a.getId(),ids);assertThat(r.statusCode()).as(r.asString()).isEqualTo(400);d.assertUnchanged();
        }
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-005")
    @Description("Fresh actor has only order.read. GET succeeds, merge direct POST denied403, all owned orders/comments/count/stock unchanged.")
    public void readOnlyActorCannotMerge() {
        ok(apiExecutor.execute(ApiEndpointDefinition.ORDER_GET_BY_ID,READER,null,d.first.getId()));
        var r=d.merge(READER);assertThat(r.statusCode()).as(r.asString()).isEqualTo(403);d.assertUnchanged();
    }
    private record Timed(Response response,long start,long end) { }
    private List<Timed> concurrent(List<Long> left,List<Long> right) throws Exception {
        ok(apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME,MANAGER));
        var ready=new CountDownLatch(2);var go=new CountDownLatch(1);var pool=Executors.newFixedThreadPool(2);
        try {
            var tasks=new ArrayList<Future<Timed>>();
            for(var ids:List.of(left,right))tasks.add(pool.submit(()->{ready.countDown();if(!go.await(15,TimeUnit.SECONDS))throw new IllegalStateException("Barrier timeout");long start=System.nanoTime();var r=d.merge(MANAGER,d.a.getId(),ids);return new Timed(r,start,System.nanoTime());}));
            assertThat(ready.await(15,TimeUnit.SECONDS)).isTrue();go.countDown();var result=new ArrayList<Timed>();for(var task:tasks)result.add(task.get(90,TimeUnit.SECONDS));
            Allure.addAttachment("Merge concurrent intervals",result.stream().map(t->t.start+".."+t.end+" HTTP="+t.response.statusCode()).toList().toString());
            assertThat(result.stream().mapToLong(Timed::start).max().orElseThrow()).isLessThan(result.stream().mapToLong(Timed::end).min().orElseThrow());return result;
        }finally{go.countDown();pool.shutdownNow();pool.awaitTermination(30,TimeUnit.SECONDS);}
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-006")
    @Description("Conflicting race: two real merge POSTs from same source snapshot, warmed auth/barrier/client overlap. Exactly one200 and other400/409; no500 or second merged copy. Final quantities/comments/control/stock verified.")
    public void concurrentSameSourcesCreateOneMergedOrder() throws Exception {
        var ids=List.of(d.first.getId(),d.second.getId());var result=concurrent(ids,ids);
        // Preserve persisted results even when the uniqueness assertion detects a duplicate.
        for(var timed:result)if(timed.response.statusCode()==200) {
            long id=timed.response.jsonPath().getLong("id");
            Allure.addAttachment("Concurrent persisted order "+id,d.read(id).toString());
            Allure.addAttachment("Concurrent persisted comments "+id,d.orders.getComments(UserRole.ADMIN,id).toString());
        }
        Allure.addAttachment("Concurrent own-location orders",d.list().toString());
        d.assertStockUnchanged();
        assertThat(result.stream().filter(t->t.response.statusCode()==200).toList()).hasSize(1);
        assertThat(result).allSatisfy(t->assertThat(t.response.statusCode()).as(t.response.asString()).isIn(200,400,409));
        d.assertMerged(result.stream().filter(t->t.response.statusCode()==200).findFirst().orElseThrow().response.jsonPath().getLong("id"));
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-007")
    @Description("Compatible race: disjoint pairs of own orders merge at once. Both200 with distinct new IDs, no mixed resources/quantities, sources terminal, exactly2 new records, unchanged stock/control.")
    public void concurrentDisjointPairsRemainIsolated() throws Exception {
        var third=d.create(d.a,d.fly1,Map.of(d.r1.getId(),8.0));var fourth=d.create(d.a,d.fly1,Map.of(d.r1.getId(),9.0));d.snapshot();
        var result=concurrent(List.of(d.first.getId(),d.second.getId()),List.of(third.getId(),fourth.getId()));
        result.forEach(t->ok(t.response));long one=result.get(0).response.jsonPath().getLong("id"),two=result.get(1).response.jsonPath().getLong("id");assertThat(one).isNotEqualTo(two);
        OrderMergeFixture.assertLines(d.read(one),Map.of(d.r1.getId(),4.0,d.r2.getId(),7.5));OrderMergeFixture.assertLines(d.read(two),Map.of(d.r1.getId(),17.0));
        for(var o:List.of(d.first,d.second,third,fourth))assertThat(d.read(o.getId()).getState()).isIn(OrderState.MERGED,OrderState.CANCELLED,OrderState.DONE);
        assertThat(d.list()).hasSize(d.before.size()+2);
        // GET derives unreadCommentsCount=0 while POST may omit it; compare the business control state.
        assertThat(d.read(d.control.getId())).usingRecursiveComparison().ignoringFields("unreadCommentsCount").isEqualTo(d.control);
        d.assertStockUnchanged();
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-008")
    @Description("Same requester but two different owned destination fly points: server400, no orders/comments/count/stock changes. One-point constraint independent of requester check.")
    public void differentDestinationsAreRejectedAtomically() {
        var other=d.create(d.a,d.fly2,Map.of(d.r1.getId(),8.0));d.snapshot();
        var r=d.merge(MANAGER,d.a.getId(),List.of(d.first.getId(),other.getId()));assertThat(r.statusCode()).as(r.asString()).isEqualTo(400);d.assertUnchanged();
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-009")
    @Description("Explicit user clarification: active states before delivery are mergeable, including IN_PROGRESS. Take both orders to work, then same real merge body expected200; do not change expected to deployed NEW-only validation.")
    public void inProgressOrdersCanBeMerged() {
        d.inProgress(d.first);d.inProgress(d.second);d.snapshot();var r=d.merge(MANAGER);ok(r);d.assertMerged(r.jsonPath().getLong("id"));
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-010")
    @Description("Explicit clarification includes READY_TO_DELIVER. Arrange via real take-work/gathering/book/ready on owned locations, merge expected200; exact on-hand stock/control preserved. No fake state injection.")
    public void readyOrdersCanBeMerged() {
        d.ready(d.first);d.ready(d.second);d.snapshot();var r=d.merge(MANAGER);ok(r);d.assertMerged(r.jsonPath().getLong("id"));
    }
    @Test @TestCaseId("TC-ORD-MERGE-API-011")
    @Description("Requester A is distinct from confirmed gathering handler H. HEAD has only the requester A role, no grant on H. Both IN_PROGRESS sources are assigned H. Direct merge must be403 without orders/comments/count/stock mutation.")
    public void handlerHeadCannotMergeOutsideGrantedLocation() {
        d.prepareHandlerOrders(getPlaywrightSessionProvider(),false);
        var response=d.merge(HEAD);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(403);d.assertUnchanged();
    }
    private OrderMergePage openAs(com.erp.fixtures.UserFixture.BusinessActor actor,Object location) {
        injectSessionCookies(authService.getSessionForUser(actor.username(),actor.password()),sessionCookieDomain());injectWorkspaceView(actor.username(),location);
        page.setViewportSize(1920,1200);return new OrderMergePage(page).open();
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-008")
    @Description("23.11 clarification: merging forbidden after delivery begins. Real READY/pack/receive at owned intermediate B produces IN_DELIVERY. API merge400/409 leaves sources, parcel, control and stock unchanged. UI row visible but not selectable; NEW sibling remains selectable. Cleanup delivers only own parcel and resets own stock.")
    public void deliveryStartedCannotMergeThroughApiOrUi() {
        d.inDelivery(d.first);d.snapshot();var before=d.parcels(d.first.getId());
        var response=d.merge(MANAGER);assertThat(response.statusCode()).as(response.asString()).isIn(400,409);
        d.assertUnchanged();assertDeliveryParcelsUnchanged(before);
        var journal=openAs(d.manager,d.a.getId());attachScreenshot("TC-ORD-MERGE-UI-008 — delivery started, selection forbidden");
        assertThat(journal.row(d.first.getId())).isVisible();assertThat(journal.selection(d.first.getId())).hasCount(0);
        journal.select(d.second.getId());assertThat(journal.mergeButton()).isDisabled();
        d.assertUnchanged();assertDeliveryParcelsUnchanged(before);
    }

    private void assertDeliveryParcelsUnchanged(List<Map<String, Object>> before) {
        var after = d.parcels(d.first.getId());
        assertThat(parcelRecords(after)).as("Persisted parcel data").isEqualTo(parcelRecords(before));
        assertThat(after.stream().map(parcel -> parcel.get("token")).toList()
                .equals(before.stream().map(parcel -> parcel.get("token")).toList()))
                .as("Parcel pickup codes remain unchanged").isTrue();
    }

    private static List<Map<String, Object>> parcelRecords(List<Map<String, Object>> parcels) {
        return parcels.stream().<Map<String, Object>>map(parcel -> {
            var record = new LinkedHashMap<>(parcel);
            // The response calculates receiving options from shared, live location data.
            record.remove("receivableStorages");
            record.remove("token");
            return record;
        }).toList();
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-001")
    @Description("Actual UI: left checkbox; disabled at0/1, exact hover tooltip, enabled at2, disabled after deselection; help accessed by user and concise merge steps mention same location, comments. No API substitutes for UI assertions.")
    public void selectionThresholdTooltipAndHelp() {
        var journal=openAs(d.manager,d.a.getId());attachScreenshot("TC-ORD-MERGE-UI-001 — no selection before hover");journal.assertDisabledTooltip();
        journal.select(d.first.getId());journal.assertDisabledTooltip();journal.select(d.second.getId());assertThat(journal.mergeButton()).isEnabled();journal.selection(d.second.getId()).uncheck();journal.assertDisabledTooltip();
        assertThat(journal.row(d.first.getId()).locator("td").first().getByRole(com.microsoft.playwright.options.AriaRole.CHECKBOX)).isVisible();
        attachScreenshot("TC-ORD-MERGE-UI-001 — one selected and tooltip");journal.openHelp();
        for(String text:List.of("Об'єднання замовлень","коментарі","однієї локації"))assertThat(journal.help()).containsText(text);
        attachScreenshot("TC-ORD-MERGE-UI-001 — user help");journal.closeHelp();d.assertUnchanged();
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-002")
    @Description("UI selects same requester/point sources, confirms, observes real POST with storageId/orderIds, opens merged details, comments visible. GET and re-open verify exact persisted sums/comments and isolation.")
    public void uiMergePersistsCommentsAndQuantities() {
        long id = mergeThroughJournal("TC-ORD-MERGE-UI-002");
        new OrderListPage(page).openDeepLink(id);
        assertThat(page.getByText(d.sourceComments.getFirst().getText(),new Page.GetByTextOptions().setExact(true))).isVisible();attachScreenshot("TC-ORD-MERGE-UI-002 — persisted merged order and inherited comment");
    }

    @Step("Об'єднати два замовлення через журнал і перевірити збережений результат")
    private long mergeThroughJournal(String caseId) {
        var journal = openAs(d.manager, d.a.getId());
        assertThat(journal.row(d.first.getId())).isVisible();
        assertThat(journal.row(d.second.getId())).isVisible();
        attachScreenshot(caseId + " — source rows");
        journal.select(d.first.getId()).select(d.second.getId());
        assertThat(journal.mergeButton()).isEnabled();
        journal.requestMerge();
        attachScreenshot(caseId + " — confirmation");

        var response = page.waitForResponse(
                candidate -> candidate.request().method().equals("POST") && candidate.url().endsWith("/orders/merge"),
                journal::confirm);
        var result = new io.restassured.builder.ResponseBuilder()
                .setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build();
        d.track(result);
        ok(result);
        var requestBody = io.restassured.path.json.JsonPath.from(response.request().postData());
        assertThat(requestBody.getLong("storageId")).isEqualTo(d.a.getId());
        assertThat(requestBody.getList("orderIds", Long.class)).containsExactlyInAnyOrder(d.first.getId(), d.second.getId());
        long mergedId = result.jsonPath().getLong("id");
        d.assertMerged(mergedId);
        return mergedId;
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-003")
    @Description("Select different requester rows in all-locations UI. Click merge displays understandable error, never sends merge POST and leaves all records/stock unchanged.")
    public void uiDifferentRequestersShowErrorWithoutMutation() {
        var other=d.create(d.b,null,Map.of(d.r1.getId(),9.0));d.snapshot();var journal=openAs(d.manager,"all");var requests=new ArrayList<String>();
        page.onRequest(r->{if(r.method().equals("POST")&&r.url().endsWith("/orders/merge"))requests.add(r.postData());});
        journal.select(d.first.getId()).select(other.getId());journal.requestMerge();assertThat(page.getByText("Можна об'єднати лише замовлення однієї локації-замовника",new Page.GetByTextOptions().setExact(true))).isVisible();attachScreenshot("TC-ORD-MERGE-UI-003 — mixed requester error");assertThat(requests).isEmpty();d.assertUnchanged();
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-004")
    @Description("Confirmed handler is the assigned gathering H, separate from requester A. Actor has only HEAD on H. Actual workspace H must list both assigned IN_PROGRESS orders and expose merge controls, without granting requester A rights or order-admin.")
    public void handlerHeadSeesMergeControls() {
        var actor=d.prepareHandlerOrders(getPlaywrightSessionProvider(),true);
        var journal=openAs(actor,d.gathering.getId());attachScreenshot("TC-ORD-MERGE-UI-004 — assigned gathering head controls");
        assertThat(journal.row(d.first.getId())).isVisible();assertThat(journal.row(d.second.getId())).isVisible();
        assertThat(journal.mergeButton()).isVisible();journal.select(d.first.getId()).select(d.second.getId());assertThat(journal.mergeButton()).isEnabled();d.assertUnchanged();
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-005")
    @Description("The order administrator selects and merges two IN_PROGRESS orders in the journal. The merge succeeds and the result persists with summed quantities and inherited comments.")
    public void inProgressRowsRemainSelectable() {
        d.inProgress(d.first);
        d.inProgress(d.second);
        d.snapshot();
        mergeThroughJournal("TC-ORD-MERGE-UI-005");
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-006")
    @Description("The order administrator selects and merges two READY_TO_DELIVER orders in the journal after real booking and readiness. The result persists with summed quantities and inherited comments.")
    public void readyRowsRemainSelectable() {
        d.ready(d.first);
        d.ready(d.second);
        d.snapshot();
        mergeThroughJournal("TC-ORD-MERGE-UI-006");
    }
    @Test @TestCaseId("TC-ORD-MERGE-UI-007")
    @Description("Merge help names both authorized roles and covers New, In Progress and Ready to Deliver.")
    public void helpDoesNotExcludeAuthorizedHandlerHead() {
        var journal = openAs(d.manager, d.a.getId());
        journal.openHelp();
        attachScreenshot("TC-ORD-MERGE-UI-007 — merge roles and states");
        var mergeHeading = journal.help().getByText("Об'єднання замовлень", new Locator.GetByTextOptions().setExact(true));
        var mergeSection = mergeHeading.locator("xpath=..");
        String mergeInstructions = mergeSection.innerText().toLowerCase(Locale.ROOT);
        String selectionInstruction = mergeSection.getByRole(com.microsoft.playwright.options.AriaRole.LISTITEM)
                .first().innerText().toLowerCase(Locale.ROOT);
        var relatedNotes = journal.help().innerText().toLowerCase(Locale.ROOT).replace('’', '\'').lines()
                .filter(line -> line.contains("об'єдн")).toList();
        String mergeGuidance = mergeInstructions + "\n" + String.join("\n", relatedNotes);
        Allure.addAttachment("Merge help instructions and relevant guidance", mergeInstructions + "\n\n" + mergeGuidance);

        org.assertj.core.api.SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(selectionInstruction).as("Стани в інструкції з вибору замовлень")
                    .contains("нове", "в роботі", "готово до доставки");
            softly.assertThat(mergeGuidance).as("Ролі в описі об'єднання")
                    .containsPattern("адміністратор(?:а|у|ом)?\\s+замовлень")
                    .containsPattern("керівник(?:а|у|ом)?\\s+(?:призначеної\\s+)?локації\\s+(?:збору|обробника)")
                    .doesNotContain("бачить лише адміністратор замовлень");
        });
    }
}
