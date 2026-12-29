package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.fixtures.ProductionAlternativeBatchFixture;
import com.erp.models.request.AlternativeInputRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.BatchInspectionResponse;
import com.erp.pages.ProductionCreateFormPage;
import com.erp.pages.ProductionPage;
import com.erp.pages.BatchInspectorPage;
import com.erp.enums.UserRole;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.options.Cookie;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.Response;
import io.restassured.path.json.JsonPath;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("Automatic batch for alternative recipes")
@BrowserTimezone(BrowserTimezone.KYIV)
public class ProductionAlternativeBatchUiTest extends BaseUITest {
    private ProductionAlternativeBatchFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new ProductionAlternativeBatchFixture(testContext, apiExecutor);
        data.prepare(getPlaywrightSessionProvider());
    }

    @BeforeMethod(alwaysRun = true)
    public void useIsolatedOwner() {
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(data.actor.username(), data.actor.password()), sessionCookieDomain());
        injectWorkspaceView(data.actor.username(), data.storage.getId());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupRecords() { if (data != null) data.cleanupProductions(); }

    @AfterClass(alwaysRun = true)
    public void cleanupFixture() { if (data != null) data.cleanup(); }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-UI-001")
    @Description("Зберегти A/A, знову відкрити форму й зберегти B/A за ту саму дату. Обидва номери автоматичні та різні; ручний номер не вводиться.")
    public void changingAlternativeChangesAutomaticBatch() {
        runRecipes("TC-PROD-ALT-DAY-UI-001", List.of(new boolean[]{false, false}, new boolean[]{true, false}));
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-UI-002")
    @Description("Зберегти A/A, повторно відкрити форму та зберегти A/B. Перевірити нову автоматичну партію, обидва GET, точне списання й ізоляцію.")
    public void secondProductionAllowsAnotherAlternative() {
        runRecipes("TC-PROD-ALT-DAY-UI-002", List.of(new boolean[]{false, false}, new boolean[]{false, true}));
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-UI-003")
    @Description("Чотири збереження за одну дату: A/A → B/A → B/B → A/B. Форма кожного разу генерує іншу партію. Формат суфікса й зміна номера до першого збереження не регламентовані.")
    public void eitherGroupChangesAutomaticBatch() {
        runRecipes("TC-PROD-ALT-DAY-UI-003", List.of(new boolean[]{false, false}, new boolean[]{true, false},
                new boolean[]{true, true}, new boolean[]{false, true}));
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-UI-004")
    @Description("Дві вкладки з однаковим автоматичним номером партії й рецептами A/A та B/A надсилають оригінальні UI POST через route gate. Після 400 користувач скасовує відхилену форму, відкриває нову через журнал і зберігає відхилений рецепт під іншим автоматичним номером. Перевіряються перекриття, UI-відмова, обидва записи/партії, точне сумарне списання й інспектор.")
    public void twoOpenFormsSaveDifferentRecipesConcurrently() {
        final String testId = "TC-PROD-ALT-DAY-UI-004";
        String savePath = ApiEndpointDefinition.PRODUCTION_POST_CREATE.getPath(String.valueOf(data.storage.getId()));
        // Playwright forwards Pattern.source to JavaScript: Java-only \Q...\E quoting must not be used.
        Pattern saveUrl = Pattern.compile(".*" + savePath + "(?:\\?.*)?$");
        Page secondPage = browserContext.newPage();
        List<BrowserSave> attempts = List.of(new BrowserSave(0, page), new BrowserSave(1, secondPage));
        Set<Route> released = Collections.newSetFromMap(new IdentityHashMap<>());
        Set<Response> tracked = Collections.newSetFromMap(new IdentityHashMap<>());
        try {
            var before = data.snapshot(data.storage.getId());
            var control = data.snapshot(data.control.getId());
            ProductionCreateFormPage firstForm = open(page);
            ProductionCreateFormPage secondForm = open(secondPage);
            firstForm.selectAlternativeResource(data.map.getGroups().getFirst().getName(),
                    data.choice(0, false).getResource().getName().trim());
            secondForm.selectAlternativeResource(data.map.getGroups().getFirst().getName(),
                    data.choice(0, true).getResource().getName().trim());
            firstForm.waitUntilSubmitEnabled();
            secondForm.waitUntilSubmitEnabled();
            page.waitForCondition(() -> !firstForm.getBatchNumber().isBlank()
                            && firstForm.getBatchNumber().equals(secondForm.getBatchNumber()),
                    new Page.WaitForConditionOptions().setTimeout(15000));
            String sharedBatch = firstForm.getBatchNumber();
            assertThat(firstForm.getDate()).isEqualTo(data.date.toString());
            assertThat(secondForm.getDate()).isEqualTo(data.date.toString());
            firstForm.attachScreenshot(testId + " — form A, shared batch " + sharedBatch);
            secondForm.attachScreenshot(testId + " — form B, shared batch " + sharedBatch);

            for (var attempt : attempts) {
                attempt.tab.onResponse(response -> {
                    if (isCreateResponse(response, savePath)) {
                        attempt.responses.add(response);
                        attempt.responseNanos.add(System.nanoTime());
                    }
                });
                attempt.tab.route(saveUrl, route -> {
                    if ("POST".equals(route.request().method())) {
                        attempt.routes.add(route);
                        attempt.payloads.add(route.request().postData());
                    } else {
                        route.resume();
                    }
                });
            }

            Allure.step("Натиснути Save в обох UI-формах; затримати обидва оригінальні POST", () -> {
                firstForm.submit();
                page.waitForCondition(() -> !attempts.getFirst().routes.isEmpty()
                                || !attempts.getFirst().responses.isEmpty(),
                        new Page.WaitForConditionOptions().setTimeout(10000));
                assertThat(attempts.getFirst().routes).as("First original POST is held before the second click").hasSize(1);
                secondForm.submit();
                page.waitForCondition(() -> attempts.stream().allMatch(a -> !a.routes.isEmpty()),
                        new Page.WaitForConditionOptions().setTimeout(15000));
            });
            for (var attempt : attempts) {
                assertThat(attempt.routes).as("Exactly one UI Save per tab").hasSize(1);
                assertBrowserPayload(attempt, sharedBatch);
            }
            Allure.step("Випустити browser POST поруч після спільного бар’єра", () -> {
                for (var attempt : attempts) {
                    Route route = attempt.routes.getFirst();
                    attempt.releaseNanos = System.nanoTime();
                    released.add(route);
                    route.resume();
                }
            });
            page.waitForCondition(() -> attempts.stream().allMatch(a -> !a.responses.isEmpty()),
                    new Page.WaitForConditionOptions().setTimeout(30000));
            trackBrowserResponses(attempts, tracked);

            long origin = attempts.stream().mapToLong(a -> a.releaseNanos).min().orElseThrow();
            StringBuilder evidence = new StringBuilder("Shared batch=" + sharedBatch
                    + "\nOriginal browser POSTs, initiated by UI clicks. Routing only gates transmission.\n"
                    + "Times: release boundary to response headers; DB transaction overlap is not measured.\n");
            for (var attempt : attempts) {
                Response response = attempt.responses.getFirst();
                response.finished();
                var timing = response.request().timing();
                assertThat(timing.requestStart).as("Chromium network requestStart is available").isGreaterThanOrEqualTo(0);
                assertThat(timing.responseStart).as("Chromium network responseStart is available").isGreaterThanOrEqualTo(0);
                attempt.networkStartMillis = timing.startTime + timing.requestStart;
                attempt.networkHeadersMillis = timing.startTime + timing.responseStart;
                evidence.append("tab=").append(attempt.slot).append(", releaseMs=")
                        .append((attempt.releaseNanos - origin) / 1_000_000.0).append(", responseMs=")
                        .append((attempt.responseNanos.getFirst() - origin) / 1_000_000.0)
                        .append(", HTTP=").append(attempt.responses.getFirst().status()).append("\n")
                        .append("Chromium network startMs=").append(attempt.networkStartMillis)
                        .append(", headersMs=").append(attempt.networkHeadersMillis).append("\n")
                        .append("UI payload=").append(attempt.payloads.getFirst()).append("\n")
                        .append("Server response=").append(attempt.responses.getFirst().text()).append("\n");
            }
            Allure.addAttachment("Concurrent UI production requests and overlap", evidence.toString());
            firstForm.attachScreenshot(testId + " — first tab after concurrent Save");
            secondForm.attachScreenshot(testId + " — second tab after concurrent Save");

            assertThat(attempts).allSatisfy(a -> assertThat(a.responses).hasSize(1));
            assertThat(attempts.stream().mapToLong(a -> a.releaseNanos).max().orElseThrow())
                    .as("Both browser POSTs were released before either response arrived")
                    .isLessThan(attempts.stream().mapToLong(a -> a.responseNanos.getFirst()).min().orElseThrow());
            assertThat(attempts.stream().mapToDouble(a -> a.networkStartMillis).max().orElseThrow())
                    .as("Chromium confirms actual network request overlap, excluding time held at the route gate")
                    .isLessThan(attempts.stream().mapToDouble(a -> a.networkHeadersMillis).min().orElseThrow());
            assertThat(attempts.stream().filter(a -> a.responses.getFirst().status() == 200).count())
                    .as("Different recipes cannot both enter the shared batch").isEqualTo(1);
            BrowserSave winner = attempts.stream().filter(a -> a.responses.getFirst().status() == 200).findFirst().orElseThrow();
            BrowserSave loser = attempts.stream().filter(a -> a.slot != winner.slot).findFirst().orElseThrow();
            assertThat(loser.responses.getFirst().status()).as("Exercise recovery specifically after the planned HTTP 400").isEqualTo(400);
            winner.tab.waitForURL(url -> url.endsWith("/production"));
            Pattern conflictMessage = Pattern.compile("Одна партія виробів повинна робитися за одним рецептом");
            loser.tab.waitForCondition(() -> loser.tab.getByText(conflictMessage).count() > 0
                            && loser.tab.getByText(conflictMessage).first().isVisible(),
                    new Page.WaitForConditionOptions().setTimeout(10000));
            assertThat(loser.tab.url()).contains("createProduction");
            new ProductionCreateFormPage(winner.tab).attachScreenshot(testId + " — winner in production journal");
            new ProductionCreateFormPage(loser.tab).attachScreenshot(testId + " — visible conflict on losing form");

            var records = JsonPath.from(winner.responses.getFirst().text()).getList("", ManufacturingItemResponse.class);
            assertThat(records).hasSize(1);
            data.assertSaved(records.getFirst().getId(), sharedBatch, winner.slot == 1, false);
            data.assertBatchAmount(sharedBatch, 1);
            var afterRace = data.snapshot(data.storage.getId());
            data.assertDelta(before, afterRace, winner.slot == 1, false);
            assertThat(data.snapshot(data.control.getId())).isEqualTo(control);

            // The barrier belongs only to the simultaneous submissions. The retry is a normal UI Save.
            for (var attempt : attempts) attempt.tab.unroute(saveUrl);
            new ProductionCreateFormPage(loser.tab).cancel();
            new ProductionPage(loser.tab).waitForLoaded().clickManufacturing();
            var retryForm = new ProductionCreateFormPage(loser.tab).waitForLoaded().ensureShiftSelected()
                    .selectProduct(data.productName()).selectTechMap(data.map.getName());
            assertThat(retryForm.getDate()).isEqualTo(data.date.toString());
            for (int group = 0; group < 2; group++) {
                String groupName = data.map.getGroups().get(group).getName();
                assertThat(retryForm.isAlternativeSelectionDisabled(groupName)).as("Fresh form permits the rejected alternative").isFalse();
                retryForm.selectAlternativeResource(groupName, data.choice(group, group == 0 && loser.slot == 1)
                        .getResource().getName().trim());
            }
            loser.tab.waitForCondition(() -> !retryForm.getBatchNumber().isBlank()
                            && !retryForm.getBatchNumber().equals(sharedBatch),
                    new Page.WaitForConditionOptions().setTimeout(15000));
            String retryBatch = retryForm.getBatchNumber();
            retryForm.attachScreenshot(testId + " — reopened after 400, fresh automatic batch " + retryBatch);
            assertThat(retryBatch).isNotBlank().isNotEqualTo(sharedBatch);
            assertThat(data.snapshot(data.storage.getId())).as("Reopening and selecting another recipe do not write stock").isEqualTo(afterRace);

            var retried = save(loser.tab, retryForm, loser.slot == 1, false);
            assertThat(retried.getId()).isNotEqualTo(records.getFirst().getId());
            var afterRetry = data.snapshot(data.storage.getId());
            data.assertDelta(afterRace, afterRetry, loser.slot == 1, false);
            assertThat(afterRetry.journal()).as("Only the race winner and the successful retry were created").isEqualTo(before.journal() + 2);
            data.assertBatchAmount(sharedBatch, 1);
            data.assertBatchAmount(retryBatch, 1);
            assertThat(data.assertSaved(records.getFirst().getId(), sharedBatch, winner.slot == 1, false))
                    .as("The original winner remains unchanged").isEqualTo(records.getFirst());
            assertThat(data.assertSaved(retried.getId(), retryBatch, loser.slot == 1, false)).isEqualTo(retried);
            assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
            assertThat(winner.responses).hasSize(1);
            assertThat(loser.responses).extracting(Response::status).containsExactly(400, 200);
            Allure.addAttachment("UI recovery after planned 400", "Winner recipe slot=" + winner.slot
                    + ", rejected/retried recipe slot=" + loser.slot + ", original batch=" + sharedBatch
                    + ", new automatic batch=" + retryBatch + ", winner productionId=" + records.getFirst().getId()
                    + ", retry productionId=" + retried.getId() + "\nLosing tab HTTP statuses=[400, 200]"
                    + "\nBefore race=" + before + "\nAfter race=" + afterRace + "\nAfter successful retry=" + afterRetry
                    + "\nExact per-resource deltas verified: one effect per successful production; no effect from 400.");
            retryForm.attachScreenshot(testId + " — successful retry in journal");
            try (var inspectorContext = adminInspectorContext()) {
                Page inspectorTab = inspectorContext.newPage();
                assertBatchInspection(inspectorTab, records.getFirst(), winner.slot == 1, false,
                        testId + " — ADMIN original winner after retry", false);
                assertBatchInspection(inspectorTab, retried, loser.slot == 1, false,
                        testId + " — ADMIN retried alternative after 400", false);
            }
        } finally {
            try {
                for (var attempt : attempts) {
                    for (Route route : attempt.routes) {
                        if (!released.contains(route)) route.abort();
                    }
                }
                trackBrowserResponses(attempts, tracked);
            } finally {
                secondPage.close();
            }
        }
    }

    private static final class BrowserSave {
        final int slot;
        final Page tab;
        final List<Route> routes = new ArrayList<>();
        final List<String> payloads = new ArrayList<>();
        final List<Response> responses = new ArrayList<>();
        final List<Long> responseNanos = new ArrayList<>();
        long releaseNanos;
        double networkStartMillis;
        double networkHeadersMillis;

        BrowserSave(int slot, Page tab) { this.slot = slot; this.tab = tab; }
    }

    @Test
    @TestCaseId("TC-PROD-ALT-DAY-UI-005")
    @Description("Через UI виготовити A/A і B/A за одну дату у різні автоматичні партії. Реальним пошуком інспектора перевірити власні production ID, рецепт, кількості/FIFO/походження та залишок без домішки сусідніх альтернатив; повторити після reload.")
    public void batchInspectorSeparatesAlternativeRecipes() {
        var records = runRecipes("TC-PROD-ALT-DAY-UI-005", List.of(new boolean[]{false, false}, new boolean[]{true, false}));
        var own = data.snapshot(data.storage.getId());
        var control = data.snapshot(data.control.getId());
        try (var inspectorContext = adminInspectorContext()) {
            Page inspectorTab = inspectorContext.newPage();
            try {
                assertBatchInspection(inspectorTab, records.getFirst(), false, false, "TC-PROD-ALT-DAY-UI-005 — ADMIN A/A", false);
                assertBatchInspection(inspectorTab, records.getLast(), true, false, "TC-PROD-ALT-DAY-UI-005 — ADMIN B/A", false);
                assertBatchInspection(inspectorTab, records.getLast(), true, false, "TC-PROD-ALT-DAY-UI-005 — ADMIN B/A after reload", true);
            } finally {
                new BatchInspectorPage(inspectorTab).attachScreenshot("TC-PROD-ALT-DAY-UI-005 — ADMIN inspector final state");
            }
        }
        assertThat(data.snapshot(data.storage.getId())).isEqualTo(own);
        assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
    }

    private BrowserContext adminInspectorContext() {
        var context = getPlaywrightSessionProvider().getBrowser().newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true));
        for (var entry : cachedSessionCookies(UserRole.ADMIN).entrySet()) {
            context.addCookies(List.of(new Cookie(entry.getKey(), entry.getValue()).setDomain(sessionCookieDomain()).setPath("/")));
        }
        String username = ConfigProvider.getAdminUsername().replace("\\", "\\\\").replace("'", "\\'");
        context.addInitScript("localStorage.setItem('selectedStorageId', '" + data.storage.getId() + "');"
                + "localStorage.setItem('selectedStorageId:" + username + "', '" + data.storage.getId() + "');");
        return context;
    }

    @Step("Перевірити інспектор партії через реальний UI пошук або reload")
    private void assertBatchInspection(Page target, ManufacturingItemResponse record, boolean first, boolean second,
                                       String label, boolean reload) {
        String batch = record.getBatchNumber();
        var inspector = new BatchInspectorPage(target);
        Response response = target.waitForResponse(r -> r.request().method().equals("GET")
                        && r.url().contains("/api/v1/batches/inspect"),
                new Page.WaitForResponseOptions().setTimeout(30000),
                () -> { if (reload) target.reload(); else inspector.open().search(batch); });
        assertThat(response.status()).as("Real inspector search response").isEqualTo(200);
        target.waitForCondition(() -> inspector.hasInspection(batch), new Page.WaitForConditionOptions().setTimeout(15000));
        inspector.attachScreenshot(label + " — batch inspector result");
        var all = JsonPath.from(response.text()).getList("", BatchInspectionResponse.class);
        assertThat(all).hasSize(1);
        var inspection = all.getFirst();
        assertThat(inspection.getName()).isEqualTo(batch);
        assertThat(inspection.getResource().getId()).isEqualTo(data.productId());
        assertThat(inspection.getProductions()).hasSize(1).allSatisfy(production -> {
            assertThat(production.getId()).isEqualTo(record.getId());
            assertThat(production.getStorage().getId()).isEqualTo(data.storage.getId());
            assertThat(production.getTechMap().getId()).isEqualTo(data.map.getId());
            assertThat(production.getAmount()).isEqualByComparingTo("1");
        });
        Map<Long, Double> expected = new LinkedHashMap<>();
        data.map.getInput().forEach(input -> expected.put(input.getResource().getId(), input.getAmount()));
        data.selections(first, second).forEach(input -> expected.put(input.getResourceId(), input.getAmount()));
        assertThat(inspection.getIngredients()).hasSize(expected.size());
        assertThat(inspection.getIngredients()).extracting(i -> i.getResource().getId())
                .containsExactlyInAnyOrderElementsOf(expected.keySet());
        var rows = inspector.sectionRows(batch, "З чого зроблено");
        assertThat(rows).hasSize(expected.size());
        for (var ingredient : inspection.getIngredients()) {
            Long resourceId = ingredient.getResource().getId();
            String rawBatch = data.marker + "-raw-" + resourceId + "-" + data.storage.getId();
            assertThat(ingredient.getProductionId()).isEqualTo(record.getId());
            assertThat(ingredient.getAmount()).isEqualByComparingTo(java.math.BigDecimal.valueOf(expected.get(resourceId)));
            assertThat(ingredient.getSelection()).isEqualTo("FIFO");
            assertThat(ingredient.getBatchName()).isEqualTo(rawBatch);
            String amount = java.math.BigDecimal.valueOf(expected.get(resourceId)).stripTrailingZeros().toPlainString();
            assertThat(rows).anySatisfy(row -> assertThat(row).contains(ingredient.getResource().getName(), rawBatch, "FIFO")
                    .matches(".*\\s" + amount.replace(".", "[.,]") + "\\s+" + Pattern.quote(ingredient.getUnit())));
        }
        assertThat(inspection.getStock()).hasSize(1).allSatisfy(stock -> {
            assertThat(stock.getStorage().getId()).isEqualTo(data.storage.getId());
            assertThat(stock.getAmount()).isEqualByComparingTo("1");
        });
        assertThat(inspection.getMovements()).isEmpty();
        assertThat(inspector.definitionValue(batch, "Продукт")).contains(data.productName());
        assertThat(inspector.definitionValue(batch, "Технологічна карта")).contains(data.map.getName());
        assertThat(inspector.sectionRows(batch, "Виробництво")).hasSize(1)
                .allSatisfy(row -> assertThat(row).contains(data.storage.getName(), data.productName(), data.map.getName()));
        assertThat(inspector.sectionRows(batch, "Залишок зараз")).hasSize(1)
                .allSatisfy(row -> assertThat(row).contains(data.storage.getName()).matches(".*\\s1\\s+.*"));
        assertThat(inspector.sectionShowsNoData(batch, "Рух по складах")).isTrue();
        Allure.addAttachment("Batch inspector actual response", response.text());
    }

    private boolean isCreateResponse(Response response, String savePath) {
        return "POST".equals(response.request().method())
                && java.net.URI.create(response.url()).getPath().endsWith(savePath);
    }

    private void assertBrowserPayload(BrowserSave attempt, String batch) {
        JsonPath body = JsonPath.from(attempt.payloads.getFirst());
        assertThat(body.getList("items")).hasSize(1);
        assertThat(body.getList("items[0].outputs")).hasSize(1);
        assertThat(body.getLong("items[0].outputs[0].resourceId")).isEqualTo(data.productId());
        assertThat(body.getString("items[0].outputs[0].batchNumber")).isEqualTo(batch);
        assertThat(body.getLong("items[0].techMapId")).isEqualTo(data.map.getId());
        assertThat(body.getString("items[0].date")).isEqualTo(data.date.toString());
        var actual = body.getList("items[0].alternativeInputs", AlternativeInputRequest.class);
        assertThat(actual).hasSize(2);
        for (var expected : data.selections(attempt.slot == 1, false)) {
            assertThat(actual).anySatisfy(selection -> {
                assertThat(selection.getGroupId()).isEqualTo(expected.getGroupId());
                assertThat(selection.getResourceId()).isEqualTo(expected.getResourceId());
            });
        }
    }

    private void trackBrowserResponses(List<BrowserSave> attempts, Set<Response> tracked) {
        for (var attempt : attempts) {
            for (Response response : attempt.responses) {
                if (response.status() == 200 && tracked.add(response)) {
                    data.track(JsonPath.from(response.text()).getList("", ManufacturingItemResponse.class), data.storage.getId());
                }
            }
        }
    }

    @Step("Повторні виготовлення за одну дату без ручного введення партії")
    private List<ManufacturingItemResponse> runRecipes(String testId, List<boolean[]> recipes) {
        var control = data.snapshot(data.control.getId());
        List<ManufacturingItemResponse> saved = new ArrayList<>();
        List<String> batches = new ArrayList<>();
        for (int index = 0; index < recipes.size(); index++) {
            boolean[] recipe = recipes.get(index);
            var before = data.snapshot(data.storage.getId());
            var form = open();
            assertThat(form.getDate()).isEqualTo(data.date.toString());
            for (int group = 0; group < 2; group++) {
                String name = data.map.getGroups().get(group).getName();
                form.attachScreenshot(testId + " — recipe " + index + ", group " + group + " available");
                assertThat(form.isAlternativeSelectionDisabled(name)).as("Another recipe can be selected").isFalse();
                form.selectAlternativeResource(name, data.choice(group, recipe[group]).getResource().getName().trim());
            }
            // Number suggestion is asynchronous on dev. A stale intermediate value is not a defect;
            // the final assertion still fails if the form cannot suggest a fresh number in time.
            try {
                page.waitForCondition(() -> !form.getBatchNumber().isBlank() && !batches.contains(form.getBatchNumber()),
                        new Page.WaitForConditionOptions().setTimeout(15000));
            } catch (com.microsoft.playwright.TimeoutError suggestionTimeout) {
                Allure.addAttachment("Batch suggestion timeout", "Last value=" + form.getBatchNumber() + ", saved=" + batches);
            }
            String batch = form.getBatchNumber();
            form.attachScreenshot(testId + " — recipe " + index + ", automatic batch " + batch);
            Allure.addAttachment(testId + " — batch comparison", "previous=" + batches + ", actual=" + batch);
            assertThat(batch).as("Suggested batch is ready before save").isNotBlank();
            assertThat(batches).as("A new recipe must use a different automatic batch").doesNotContain(batch);
            var created = save(form, recipe[0], recipe[1]);
            saved.add(created);
            batches.add(batch);
            data.assertDelta(before, data.snapshot(data.storage.getId()), recipe[0], recipe[1]);
            data.assertBatchAmount(batch, 1);
            for (int prior = 0; prior < saved.size(); prior++) {
                var original = saved.get(prior);
                boolean[] originalRecipe = recipes.get(prior);
                assertThat(data.assertSaved(original.getId(), original.getBatchNumber(), originalRecipe[0], originalRecipe[1]))
                        .as("Previously saved production remains unchanged").isEqualTo(original);
            }
            assertThat(data.snapshot(data.control.getId())).isEqualTo(control);
        }
        return saved;
    }

    private ProductionCreateFormPage open() {
        return open(page);
    }

    private ProductionCreateFormPage open(Page target) {
        var form = new ProductionCreateFormPage(target).open().ensureShiftSelected()
                .selectProduct(data.productName()).selectTechMap(data.map.getName());
        target.waitForCondition(() -> !form.getBatchNumber().isBlank() && form.isAlternativeResourcesSectionVisible(),
                new Page.WaitForConditionOptions().setTimeout(15000));
        return form;
    }

    @Step("Зберегти UI-форму та перевірити повторним GET")
    private ManufacturingItemResponse save(ProductionCreateFormPage form, boolean first, boolean second) {
        return save(page, form, first, second);
    }

    private ManufacturingItemResponse save(Page target, ProductionCreateFormPage form, boolean first, boolean second) {
        String batch = form.getBatchNumber();
        form.waitUntilSubmitEnabled();
        var response = target.waitForResponse(r -> "POST".equals(r.request().method())
                        && java.net.URI.create(r.url()).getPath().endsWith("/api/v1/productions/" + data.storage.getId()),
                new Page.WaitForResponseOptions().setTimeout(30000), form::submit);
        Allure.addAttachment("Production save request", response.request().postData());
        Allure.addAttachment("Production save response", response.text());
        assertThat(response.status()).as("UI production POST: %s", response.text()).isEqualTo(200);
        assertThat(response.text().stripLeading()).as("Create returns an array of saved records").startsWith("[");
        var items = io.restassured.path.json.JsonPath.from(response.text()).getList("", ManufacturingItemResponse.class);
        data.track(items, data.storage.getId());
        assertThat(items).hasSize(1);
        target.waitForURL(url -> url.endsWith("/production"));
        return data.assertSaved(items.getFirst().getId(), batch, first, second);
    }
}
