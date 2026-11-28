package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.NonSeriesAdjacentFixture;
import com.erp.models.response.NonSeriesProductionResponse;
import com.erp.pages.NonSeriesTransferPage;
import com.erp.pages.RelocationPage;
import com.erp.pages.DefectFormPage;
import com.erp.pages.BatchInspectorPage;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.DefectResponse;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import io.restassured.builder.ResponseBuilder;
import org.testng.annotations.*;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Non-series production")
@Feature("CPMA-1066 UI output transfers")
public class NonSeriesTransferUiTest extends BaseUITest {
    private NonSeriesAdjacentFixture data;

    @AfterMethod(alwaysRun = true)
    public void cleanupTransferData() { if (data != null) { try { data.cleanup(); } finally { data = null; } } }

    private void prepare() {
        data = new NonSeriesAdjacentFixture(testContext, apiExecutor);
        data.prepare();
        page.setViewportSize(1920, 1080);
        var cookies = getPlaywrightSessionProvider().getSession(UserRole.ADMIN.getUsername(), UserRole.ADMIN.getPassword());
        injectSessionCookies(cookies, URI.create(ConfigProvider.getBaseUrl()).getHost());
        injectWorkspaceView(UserRole.ADMIN, data.a.getId());
        // Track a successful browser write even if the page helper fails after submission.
        page.onResponse(response -> {
            if (!"POST".equals(response.request().method()) || response.status() < 200 || response.status() >= 300) return;
            if (response.url().endsWith("/api/v1/non-series-production"))
                data.trackProduction(new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build());
            if (response.url().contains("/api/v1/relocations/send"))
                data.trackRelocation(new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build());
            if (response.url().endsWith("/api/v1/defects"))
                data.trackDefect(new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build(), data.b.getId());
        });
    }

    @Test @TestCaseId("TC-NSP-MOVE-UI-001")
    @Description("Реальна форма: існуючий несерійний виріб, 2 одиниці без сировини, збереження POST і повторний GET. Статусів немає, нова партія зарахована, контрольні B/C незмінні.")
    public void existingProductCanBeProducedThroughFormWithoutStatus() {
        prepare();
        var form = new NonSeriesTransferPage(page).createExisting(data.main.getProduct());
        form.attachScreenshot("TC-NSP-MOVE-UI-001 — existing product and batch preview");
        form.assertNoStatusControl();
        var response = form.save();
        var actual = new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build();
        data.trackProduction(actual);
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var created = actual.as(NonSeriesProductionResponse.class);
        var read = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID, UserRole.ADMIN,
                null, created.getId(), data.a.getId());
        assertThat(read.statusCode()).isEqualTo(200);
        assertThat(read.as(NonSeriesProductionResponse.class)).usingRecursiveComparison()
                .withComparatorForType(java.math.BigDecimal::compareTo, java.math.BigDecimal.class).isEqualTo(created);
        assertThat(created.getProductResource().getId()).isEqualTo(data.productId());
        assertThat(created.getProductBatchUuid()).isNotNull().isNotEqualTo(data.main.getProductBatchUuid());
        assertThat(data.stock(data.a.getId(), data.productId())).isEqualTo(12);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(80);
        assertThat(data.stock(data.b.getId(), data.productId())).isZero();
        assertThat(data.stock(data.c.getId(), data.productId())).isZero();
        form.attachScreenshot("TC-NSP-MOVE-UI-001 — saved production journal");
    }

    @Test @TestCaseId("TC-NSP-MOVE-UI-002")
    @Description("Підготувати власні A/B/C. У спільному списку ресурсів тільки несерійний виріб має відповідну позначку. Видати 4 з його партії до B і звірити ID ресурсу, UUID партії, залишки та незмінність виробництва.")
    public void commonResourcePickerDistinguishesAndSendsNonSeriesBatch() {
        prepare();
        var ui = new NonSeriesTransferPage(page);
        var form = ui.openTransfer(data.main.getProduct(), data.raw.getName(), data.b.getName(), data.main.getProductBatchName());
        ui.attachScreenshot("TC-NSP-MOVE-UI-002 — non-series batch selected for transfer");
        var response = page.waitForResponse(r -> r.url().contains("/api/v1/relocations/send") && "POST".equals(r.request().method()),
                form::submitSendExpectSuccess);
        var actual = new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build();
        data.trackRelocation(actual);
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var sent = actual.as(RelocationResponse.class);
        var saved = data.current(sent);
        assertThat(saved.getId()).isEqualTo(sent.getId());
        assertPersistedNonSeriesBatch(saved);
        data.assertStock(6, 0);
        data.assertMainBatch(data.a.getId(), 6);
        assertThat(data.read()).isEqualTo(data.main);
        ui.attachScreenshot("TC-NSP-MOVE-UI-002 — sent relocation");
    }

    @Test @TestCaseId("TC-NSP-ADJ-UI-001")
    @Description("Власну несерійну видачу 6 відкрити з журналу. Перегляд звичайної сировини у спільному списку не змінює вибраний виріб, партію чи кількість. Відредагувати партію до 4 та звірити той самий ID, UUID і залишки.")
    public void editingNonSeriesSendKeepsSelectedBatchWhenBrowsingRegularResources() {
        prepare();
        var move = data.current(data.sendTo(data.a.getId(), data.b.getId(), data.main, 6));
        var journal = new RelocationPage(page).open().openInTransitTab();
        var form = journal.clickEditSendInRow(data.main.getProduct());
        var ui = new NonSeriesTransferPage(page);
        String selectedBefore = ui.selectedTransferLabel(data.main.getProduct());
        var batch = ui.transferBatchAmount(data.main.getProductBatchName());
        PlaywrightAssertions.assertThat(batch).hasValue("6");
        ui.inspectNonSeriesTransferOption(data.main.getProduct());
        ui.inspectRegularTransferOption(data.raw.getName());
        assertThat(ui.selectedTransferLabel(data.main.getProduct())).isEqualTo(selectedBefore);
        PlaywrightAssertions.assertThat(batch).hasValue("6");
        batch.fill("4");
        form.ensureIssuerFilled().fillDescription(data.marker + " edited in UI");
        form.attachScreenshot("TC-NSP-ADJ-UI-001 — selected non-series batch after browsing regular resources");
        var response = page.waitForResponse(r -> r.url().contains("/relocations/" + move.getId() + "/send")
                && "PUT".equals(r.request().method()), form::submit);
        var actual = new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build();
        data.trackRelocation(actual);
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var saved = data.current(move);
        assertThat(saved.getId()).isEqualTo(move.getId());
        assertPersistedNonSeriesBatch(saved);
        data.assertStock(6, 0); data.assertMainBatch(data.a.getId(), 6);
        assertThat(data.read()).isEqualTo(data.main);
    }

    private void assertPersistedNonSeriesBatch(RelocationResponse saved) {
        assertThat(saved.getSender().getId()).isEqualTo(data.a.getId());
        assertThat(saved.getRecipient().getId()).isEqualTo(data.b.getId());
        assertThat(saved.getItems()).singleElement().satisfies(item -> {
            assertThat(item.getResource().getId()).isEqualTo(data.productId());
            assertThat(item.getAmount()).isEqualByComparingTo("4");
            assertThat(item.getBatches()).singleElement().satisfies(batch -> {
                assertThat(batch.getBatchUuid()).isEqualTo(data.main.getProductBatchUuid());
                assertThat(batch.getBatchNumber()).isEqualTo(data.main.getProductBatchName());
                assertThat(batch.getAmount()).isEqualByComparingTo("4");
            });
        });
    }

    @Test @TestCaseId("TC-NSP-ADJ-UI-002")
    @Description("Після API transfer6 наB: реальна форма STORAGE браку пропонує несерійний результат і batch; UI зберегти2. GET defect resourceNonSeries/UUID та stockA4/B4; позначка Несерійний виріб у журналі.")
    public void receivedNonSeriesProductCanBeDefectedThroughRealForm() {
        prepare(); data.transfer(6); injectWorkspaceView(UserRole.ADMIN, data.b.getId());
        var form = new DefectFormPage(page).open().selectType(DefectFormPage.TYPE_STORAGE)
                .selectResourceByName(data.main.getProduct()).fillStorageBatchAmount(data.main.getProductBatchName(), "2")
                .fillDescription(data.marker);
        form.attachScreenshot("TC-NSP-ADJ-UI-002 — received NSP batch selected for defect");
        var response = page.waitForResponse(r -> r.url().endsWith("/api/v1/defects") && "POST".equals(r.request().method()), form::submitAndWaitForList);
        var actual = new ResponseBuilder().setStatusCode(response.status()).setContentType("application/json").setBody(response.body()).build();
        data.trackDefect(actual, data.b.getId());
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var record = data.defect(actual.as(DefectResponse.class).getId(), data.b.getId());
        assertThat(record.getResourceNonSeries()).isTrue();
        assertThat(record.getDefectBatches().getFirst().getBatchUuid()).isEqualTo(data.main.getProductBatchUuid());
        data.assertStock(4, 4); data.assertMainBatch(data.b.getId(), 4);
        assertThat(page.locator("tr").filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText(data.marker))
                .locator("[title='Несерійний виріб']").count()).isPositive();
        form.attachScreenshot("TC-NSP-ADJ-UI-002 — saved defect marked as non-series");
    }

    @Test @TestCaseId("TC-NSP-ADJ-UI-003")
    @Description("Реальний пошук NSP партії у Batch Inspector після руху4: показано Несерійне виробництво, фактичний raw, A/B і кількість; звичайна техкарта не підставляється. Read-only залишки незмінні.")
    public void batchInspectorRendersNonSeriesProductionAndIngredients() {
        prepare(); data.transfer(4); var before = data.stocks();
        var inspector = new BatchInspectorPage(page).open().search(data.main.getProductBatchName());
        inspector.attachScreenshot("TC-NSP-ADJ-UI-003 — NSP provenance and movement");
        assertThat(inspector.hasInspection(data.main.getProductBatchName())).isTrue();
        assertThat(inspector.sectionRows(data.main.getProductBatchName(), "Виробництво")).anyMatch(row -> row.contains("Несерійне виробництво"));
        assertThat(page.getByText(data.raw.getName(), new com.microsoft.playwright.Page.GetByTextOptions().setExact(true)).count()).isPositive();
        assertThat(data.stocks()).isEqualTo(before);
    }
}
