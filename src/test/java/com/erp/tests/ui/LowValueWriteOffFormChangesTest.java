package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.LowValueWriteOffFixture;
import com.erp.pages.LowValueWriteOffPage;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.util.*;
import java.util.concurrent.*;

import static com.erp.fixtures.LowValueWriteOffFixture.asset;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-MSHP — Зміни форми списання")
@BrowserTimezone(BrowserTimezone.KYIV)
public class LowValueWriteOffFormChangesTest extends BaseUITest {
    private LowValueWriteOffFixture data;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new LowValueWriteOffFixture(testContext, apiExecutor);
        // Deployed dev validation confirms the reason field, even though origin/develop lacks it.
        data.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupFormChanges() { if (data != null) data.cleanup(); }

    @DataProvider public Object[][] forms() { return new Object[][]{{false}, {true}}; }

    @Step("Відкрити реальну форму списання; edit={edit}")
    private LowValueWriteOffPage open(boolean edit) {
        page.setViewportSize(1600, 1100);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.a.getId());
        var form = new LowValueWriteOffPage(page);
        form.open(LowValueWriteOffPage.FORM + (edit ? "/" + data.journalA + "?storageId=" + data.a.getId() : ""));
        assertThat(form.submit()).isVisible();
        return form;
    }

    @Test(dataProvider = "forms") @TestCaseId("TC-MSHP-FORM-UI-001")
    @Description("Create/edit: real form contains no Видав, Прийняв, either Звання label, or editable party inputs. Screenshots before assertion.")
    public void removedPartyFieldsAreAbsent(boolean edit) {
        var form = open(edit);
        attachScreenshot("TC-MSHP-FORM-UI-001 — " + (edit ? "edit" : "create") + " party fields");
        form.assertRemovedPartyFields();
    }

    @Test(dataProvider = "forms") @TestCaseId("TC-MSHP-FORM-UI-002")
    @Description("Create/edit require a separate Причина списання. Empty and whitespace reason cannot submit or mutate stock/journal. No API reason property is invented; the input is located by its user-facing label.")
    public void reasonIsRequired(boolean edit) {
        var form = open(edit);
        attachScreenshot("TC-MSHP-FORM-UI-002 — " + (edit ? "edit" : "create") + " reason control");
        assertThat(form.reason()).isVisible();
        assertThat(page.locator("label").filter(new com.microsoft.playwright.Locator.FilterOptions()
                .setHasText(java.util.regex.Pattern.compile("^Причина списання\\s*\\*?$")))).isVisible();
        if (!edit) { form.selectResource(data.second.getName()); form.amount("1.5"); }
        var before = snapshot();
        var mutations = new ArrayList<String>();
        page.onRequest(request -> {
            if (request.url().contains("/low-value-resources") && Set.of("POST", "PUT").contains(request.method()))
                mutations.add(request.method());
        });
        for (String blank : List.of("", "   ")) {
            form.reason().fill(blank);
            attachScreenshot("TC-MSHP-FORM-UI-002 — blank reason validation");
            if (form.submit().isEnabled()) form.submit().click();
            assertThat(page.locator("form")).isVisible();
            assertThat(mutations).as("No mutation request with blank reason").isEmpty();
            assertThat(snapshot()).isEqualTo(before);
        }
        form.reason().fill("Зношення " + data.marker);
        assertThat(form.submit()).isEnabled();
    }

    @Test(dataProvider = "forms") @TestCaseId("TC-MSHP-FORM-UI-003")
    @Description("Create/edit show exact label Примітки associated with the comment textarea; Коментар is absent. Edit displays the persisted legacy comment as notes.")
    public void notesLabelReplacesComment(boolean edit) {
        var form = open(edit);
        attachScreenshot("TC-MSHP-FORM-UI-003 — " + (edit ? "edit" : "create") + " notes label");
        assertThat(form.notes()).isVisible();
        assertThat(page.locator("label").filter(new com.microsoft.playwright.Locator.FilterOptions()
                .setHasText(java.util.regex.Pattern.compile("^Коментар\\s*\\*?$")))).hasCount(0);
        if (edit) assertThat(form.notes()).hasValue(data.get(UserRole.ADMIN, data.journalA, data.a.getId()).jsonPath().getString("comment"));
    }

    @Test(dependsOnMethods = "reasonIsRequired") @TestCaseId("TC-MSHP-FORM-UI-004")
    @Description("After reason validation passes, create with reason+notes through real UI, GET exact values and stock; reopen/edit only metadata, GET again with unchanged stock. Reason wire field is discovered from actual UI payload rather than invented. Missing required reason control blocks this flow.")
    public void reasonAndNotesPersistThroughUi() {
        var form = open(false);
        String reason = "Зношення " + data.marker, notes = data.marker + " примітки\nДругий рядок";
        form.selectResource(data.second.getName()); form.amount("1.5");
        form.reason().fill(reason); form.notes().fill(notes);
        var requests = new ArrayList<Map<String, Object>>();
        page.onRequest(request -> {
            if (request.url().contains("/low-value-resources") && Set.of("POST", "PUT").contains(request.method()))
                requests.add(JsonPath.from(request.postData()).getMap(""));
        });
        attachScreenshot("TC-MSHP-FORM-UI-004 — reason and notes filled");
        long id = form.save(data.a.getId(), data);
        try {
            var saved = data.get(UserRole.ADMIN, id, data.a.getId());
            assertThat(saved.statusCode()).isEqualTo(200);
            assertThat(containsValue(saved.jsonPath().getMap(""), reason)).isTrue();
            assertThat(saved.jsonPath().getString("comment")).isEqualTo(notes);
            assertThat(requests).singleElement().satisfies(body -> assertThat(containsValue(body, reason)).isTrue());
            data.assertStock(data.a.getId(), data.second.getId(), 13.5);
            data.assertStock(data.b.getId(), data.low.getId(), 18);
            form.open(LowValueWriteOffPage.FORM + "/" + id + "?storageId=" + data.a.getId());
            assertThat(form.reason()).hasValue(reason); assertThat(form.notes()).hasValue(notes);
            String editedReason = reason + " оновлено", editedNotes = notes + " оновлено";
            form.reason().fill(editedReason); form.notes().fill(editedNotes);
            attachScreenshot("TC-MSHP-FORM-UI-004 — metadata edit");
            var result = page.waitForResponse(r -> r.request().method().equals("PUT")
                    && r.url().contains("/low-value-resources/" + id), () -> form.submit().click());
            assertThat(result.status()).isEqualTo(200);
            var reread = data.get(UserRole.ADMIN, id, data.a.getId());
            assertThat(containsValue(reread.jsonPath().getMap(""), editedReason)).isTrue();
            assertThat(reread.jsonPath().getString("comment")).isEqualTo(editedNotes);
            data.assertStock(data.a.getId(), data.second.getId(), 13.5);
            data.assertStock(data.b.getId(), data.low.getId(), 18);
        } finally { data.remove(id, data.a.getId()); }
        data.assertStock(data.a.getId(), data.second.getId(), 15);
    }

    private static boolean containsValue(Object value, String expected) {
        if (value instanceof Map<?, ?> map) return map.values().stream().anyMatch(v -> containsValue(v, expected));
        if (value instanceof Collection<?> list) return list.stream().anyMatch(v -> containsValue(v, expected));
        return expected.equals(value);
    }

    @Step("Підготувати поточний клієнтський payload без причини та учасників")
    private Map<String, Object> missingReasonBody() {
        var body = data.body(data.a.getId(), List.of(asset(data.second.getId(), 1)));
        body.remove("actors");
        body.remove("reason");
        return body;
    }

    @Step("GET точних залишків і журналів власної та контрольної локацій")
    private Map<String, Object> snapshot() {
        return Map.of("stockA", data.stock(data.a.getId(), data.second.getId()),
                "stockB", data.stock(data.b.getId(), data.low.getId()),
                "journalA", data.ids(Map.of("storageIds", data.a.getId())),
                "journalB", data.ids(Map.of("storageIds", data.b.getId())));
    }

    @DataProvider public Object[][] invalidReasons() { return new Object[][]{{"omitted"}, {"empty"}, {"spaces"}}; }

    @Test(dataProvider = "invalidReasons") @TestCaseId("TC-MSHP-FORM-API-001")
    @Description("Observed client payload storageId/date/comment/assets, no reason and no actors: expect400, no new operation or stock change. Any unexpected success is tracked and deleted before final assertion. No hypothetical reason property is sent.")
    public void missingReasonIsRejectedAtomically(String variant) {
        var before = snapshot();
        var body = missingReasonBody();
        if (!variant.equals("omitted")) body.put("reason", variant.equals("empty") ? "" : "   ");
        var response = data.post(UserRole.ADMIN, body);
        try {
            var after = snapshot();
            Allure.addAttachment("Missing reason response and state", response.asString() + "\nbefore=" + before + "\nafter=" + after);
            var softly = new SoftAssertions();
            softly.assertThat(response.statusCode()).as("A write-off without required reason must be rejected").isEqualTo(400);
            softly.assertThat(after).as("No stock/journal side effects").isEqualTo(before);
            softly.assertAll();
        } finally { if (response.statusCode() == 200) data.remove(response.jsonPath().getLong("id"), data.a.getId()); }
    }

    private record Timed(Response response, long start, long end) {}

    @DataProvider public Object[][] stockRaces() { return new Object[][]{{true}, {false}}; }

    @Test(dataProvider = "stockRaces") @TestCaseId("TC-MSHP-FORM-API-003")
    @Description("Confirmed deployed payload reason/comment/assets. Two compatible3+3 or conflicting10+10 debits from15, own A/control, barrier and proven client overlap. Successful GETs preserve distinct reason/comment, exact stock9 or5, control18. All accepted IDs tracked and cancelled. Compatible409 is retried only after GET shows no partial untracked operation.")
    public void concurrentValidReasonsPreserveBalances(boolean compatible) throws Exception {
        var beforeIds = data.ids(Map.of("storageIds", data.a.getId()));
        data.assertStock(data.a.getId(), data.second.getId(), 15);
        var bodies = new ArrayList<Map<String, Object>>();
        for (int i = 0; i < 2; i++) {
            var body = data.body(data.a.getId(), List.of(asset(data.second.getId(), compatible ? 3 : 10)));
            body.put("reason", data.marker + " зношення " + i); body.put("comment", data.marker + " race " + i);
            bodies.add(body);
        }
        assertThat(apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN).statusCode()).isEqualTo(200);
        var ready = new CountDownLatch(2); var start = new CountDownLatch(1);
        var pool = Executors.newFixedThreadPool(2); var futures = new ArrayList<Future<Timed>>();
        var results = new ArrayList<Timed>(); var accepted = new ArrayList<Long>();
        try {
            for (var body : bodies) futures.add(pool.submit(() -> {
                ready.countDown(); if (!start.await(15, TimeUnit.SECONDS)) throw new IllegalStateException("barrier timeout");
                long began = System.nanoTime(); var response = data.post(UserRole.ADMIN, body);
                return new Timed(response, began, System.nanoTime());
            }));
            assertThat(ready.await(15, TimeUnit.SECONDS)).isTrue(); start.countDown();
            for (var f : futures) results.add(f.get(90, TimeUnit.SECONDS));
            Allure.addAttachment("Valid reason concurrent intervals", "compatible=" + compatible + "; " + results.stream()
                    .map(r -> r.start + ".." + r.end + " HTTP=" + r.response.statusCode()).toList());
            assertThat(results.stream().mapToLong(Timed::start).max().orElseThrow())
                    .isLessThan(results.stream().mapToLong(Timed::end).min().orElseThrow());
            for (int i = 0; i < results.size(); i++) {
                var response = results.get(i).response;
                assertThat(response.statusCode()).as(response.asString()).isIn(200, 400, 409);
                if (compatible && response.statusCode() == 409) {
                    var current = new ArrayList<>(data.ids(Map.of("storageIds", data.a.getId()))); current.removeAll(beforeIds);
                    assertThat(current).hasSize((int) results.stream().filter(r -> r.response.statusCode() == 200).count());
                    data.assertStock(data.a.getId(), data.second.getId(), 15 - 3 * current.size());
                    response = data.post(UserRole.ADMIN, bodies.get(i));
                }
                if (compatible) assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
                if (response.statusCode() == 200) {
                    long id = response.jsonPath().getLong("id"); accepted.add(id);
                    var saved = data.get(UserRole.ADMIN, id, data.a.getId());
                    assertThat(saved.statusCode()).isEqualTo(200);
                    assertThat(saved.jsonPath().getString("reason")).isEqualTo(bodies.get(i).get("reason"));
                    assertThat(saved.jsonPath().getString("comment")).isEqualTo(bodies.get(i).get("comment"));
                    assertThat(saved.jsonPath().getDouble("assets[0].amount")).isEqualTo(compatible ? 3 : 10);
                }
            }
            assertThat(accepted).hasSize(compatible ? 2 : 1).doesNotHaveDuplicates();
            var newIds = new ArrayList<>(data.ids(Map.of("storageIds", data.a.getId()))); newIds.removeAll(beforeIds);
            assertThat(newIds).containsExactlyInAnyOrderElementsOf(accepted);
            data.assertStock(data.a.getId(), data.second.getId(), compatible ? 9 : 5);
            data.assertStock(data.b.getId(), data.low.getId(), 18);
            Allure.addAttachment("Valid reason concurrent persisted state", data.list(UserRole.ADMIN, Map.of("storageIds", data.a.getId())).asString());
        } finally {
            start.countDown(); pool.shutdownNow(); pool.awaitTermination(30, TimeUnit.SECONDS);
            // Includes successes not reached by assertions after an earlier unexpected response.
            var ids = new LinkedHashSet<>(accepted);
            for (var result : results) if (result.response.statusCode() == 200) ids.add(result.response.jsonPath().getLong("id"));
            for (long id : ids) data.remove(id, data.a.getId());
        }
        data.assertStock(data.a.getId(), data.second.getId(), 15);
    }

    @Test @TestCaseId("TC-MSHP-FORM-API-002")
    @Description("Two concurrent observed client payloads both omit required reason. Warm auth, barrier, proven client overlap, expected400/400 and identical journal/stock. Every unexpected accepted write is tracked before assertion and cleaned. This negative race does not claim valid-reason concurrent coverage.")
    public void concurrentMissingReasonsCannotDebitStock() throws Exception {
        var before = snapshot();
        var bodies = List.of(missingReasonBody(), missingReasonBody());
        apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN);
        var ready = new CountDownLatch(2); var start = new CountDownLatch(1);
        var pool = Executors.newFixedThreadPool(2);
        var futures = new ArrayList<Future<Timed>>();
        var results = new ArrayList<Timed>();
        try {
            for (var body : bodies) futures.add(pool.submit(() -> {
                ready.countDown(); if (!start.await(15, TimeUnit.SECONDS)) throw new IllegalStateException("barrier timeout");
                long began = System.nanoTime();
                var response = data.post(UserRole.ADMIN, body);
                return new Timed(response, began, System.nanoTime());
            }));
            assertThat(ready.await(15, TimeUnit.SECONDS)).isTrue(); start.countDown();
            for (var future : futures) results.add(future.get(90, TimeUnit.SECONDS));
            var after = snapshot();
            Allure.addAttachment("Missing reason concurrent intervals", results.stream().map(r -> r.start + ".." + r.end + " HTTP=" + r.response.statusCode()).toList().toString());
            Allure.addAttachment("Missing reason concurrent persisted state", "before=" + before + "\nafter=" + after);
            var softly = new SoftAssertions();
            softly.assertThat(results.stream().mapToLong(Timed::start).max().orElseThrow())
                    .isLessThan(results.stream().mapToLong(Timed::end).min().orElseThrow());
            softly.assertThat(results.stream().map(r -> r.response.statusCode()).toList()).containsExactly(400, 400);
            softly.assertThat(after).isEqualTo(before); softly.assertAll();
        } finally {
            start.countDown(); pool.shutdownNow(); pool.awaitTermination(30, TimeUnit.SECONDS);
            for (var result : results) if (result.response.statusCode() == 200)
                data.remove(result.response.jsonPath().getLong("id"), data.a.getId());
        }
    }
}
