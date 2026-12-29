package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ShiftFixture;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.models.request.ManufacturingRunRequest;
import com.erp.models.response.DefectResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.DefectFormPage;
import com.erp.pages.ProductionAnalyticsPage;
import com.erp.pages.ProductionCreateFormPage;
import com.erp.pages.ProductionUpdateFormPage;
import com.erp.pages.TechnologicalMapFormPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import io.restassured.builder.ResponseBuilder;
import org.testng.annotations.*;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Technological Maps") @Feature("REQ-MFG-MULTI-OUTPUT") @Issue("CPMA-568")
@BrowserTimezone(BrowserTimezone.KYIV)
public class TechMapMultiOutputUiTest extends BaseUITest {
    private TechMapMultiOutputFixture data;
    private Long actualOutputShiftId;

    @BeforeMethod(alwaysRun = true)
    public void arrangeOwnResources() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor); data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.location.getId());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupOwnArtifacts() {
        if (data == null) return;
        try {
            if (actualOutputShiftId != null) {
                data.cleanupProductions();
                var shifts = new ShiftFixture(testContext, apiExecutor);
                long location = data.location.getId();
                var deleted = shifts.deleteRaw(UserRole.ADMIN, actualOutputShiftId, location);
                if (deleted.statusCode() == 400) {
                    assertThat(deleted.jsonPath().getList("errors[0].messages", String.class))
                            .containsExactly("Зміну не можна видалити якщо вона остання");
                    assertThat(shifts.getAll(UserRole.ADMIN, location)).extracting(shift -> shift.getId())
                            .containsExactly(actualOutputShiftId);
                    Allure.addAttachment("Остання зміна на тестовій локації",
                            "shift=" + actualOutputShiftId + ", location=" + location + ", локація архівується");
                } else {
                    assertThat(deleted.statusCode()).as(deleted.asString()).isIn(200, 204);
                    assertThat(shifts.getAll(UserRole.ADMIN, location)).noneMatch(shift -> shift.getId().equals(actualOutputShiftId));
                }
            }
        } finally {
            actualOutputShiftId = null;
            data.cleanup();
        }
    }

    @Test @TestCaseId("TC-MFG-ADJ-UI-001") @Issue("CPMA-1212")
    @Description("У формі техкарти дозволити фактичний випуск лише для брухту. Виготовити 3 заготовки і 0.18 кг брухту з 1 м труби. Повторно відкрити виготовлення, змінити запуски, залишити введену кількість і звірити payload та залишки.")
    public void enterActualScrapInManufacturingForms() throws Exception {
        data.pipeCuttingRequest(true);
        new TechnologicalMapsListPage(page).openForStorage(data.location.getId());
        var map = new TechnologicalMapFormPage(page).openCreate().selectType(TechnologicalMapFormPage.TYPE_PRODUCTION)
                .fillName(data.marker + "-pipe-cutting-ui").selectBoundLocation(data.location.getName())
                .selectInputResource(0, data.raw.getName()).fillInputAmount(0, "1")
                .selectOutputResource(0, data.first.getName()).fillOutputAmount(0, "3")
                .clickAddOutputRow().selectOutputResource(1, data.second.getName()).fillOutputAmount(1, "0.25");
        var toggle = page.getByTestId("technological-map-output-row-1-adjustable");
        toggle.click();
        var confirmation = page.getByTestId("technological-map-output-adjustable-dialog");
        assertThat(confirmation).containsText(data.second.getName().trim());
        map.attachScreenshot("CPMA-1212 — підтвердження фактичного виходу брухту");
        confirmation.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Дозволити")).click();
        assertThat(toggle).isChecked();
        var mapResponse = apiResponse(page.waitForResponse(value -> value.request().method().equals("POST")
                && value.url().endsWith("/api/v1/technological-maps"), map::submit));
        data.trackMap(mapResponse);
        assertThat(mapResponse.statusCode()).as(mapResponse.asString()).isEqualTo(200);
        data.source = mapResponse.as(TechnologicalMapResponse.class);
        var savedMap = data.maps.getById(UserRole.ADMIN, data.source.getId(), data.location.getId());
        assertThat(savedMap.getOutput()).filteredOn(row -> row.getResource().getId().equals(data.second.getId()))
                .singleElement().satisfies(row -> assertThat(row.getAdjustableAmount()).isTrue());

        data.seedStock();
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var shifts = new ShiftFixture(testContext, apiExecutor);
        long location = data.location.getId();
        actualOutputShiftId = shifts.create(UserRole.ADMIN, location, shifts.uniqueRequest(data.marker + "-shift-")).getId();
        var form = new ProductionCreateFormPage(page).open().ensureShiftSelected()
                .selectProduct(data.first.getName()).selectTechMap(data.source.getName()).fillRuns("1");
        String scrapField = "input[data-testid^='production-create-'][data-testid$='-output-" + data.second.getId();
        var scrap = page.locator(scrapField + "-total']");
        assertThat(scrap).hasValue("0.25");
        assertAmount(form.outputAmount(data.first.getId()), 3);
        scrap.fill("0.18");
        assertThat(form.outputBatch(data.first.getId())).hasValue(Pattern.compile("\\S+"));
        assertThat(page.locator(scrapField + "-batch-number']")).hasValue(Pattern.compile("\\S+"));
        form.attachScreenshot("CPMA-1212 — 3 заготовки та 0.18 кг брухту до збереження");
        var post = form.submitAndCapture();
        var created = apiResponse(post);
        data.trackProductions(created, location);
        assertThat(created.statusCode()).as(created.asString()).isEqualTo(200);
        assertActualOutputPayload(post, "0.18");
        long id = created.jsonPath().getLong("[0].id");
        data.assertPipeCutting(id, 1, new BigDecimal("0.18"), true);
        data.assertPipeStock(before, 1, 0.18);
        page.waitForCondition(form::isOnProductionJournal);

        var edit = new ProductionUpdateFormPage(page).open(id, location);
        var actual = page.getByTestId("production-update-output-" + data.second.getId() + "-total");
        assertThat(actual).hasValue("0.18");
        edit.fillRuns("2");
        assertThat(actual).hasValue("0.18");
        assertAmount(edit.outputAmount(data.first.getId()), 6);
        edit.attachScreenshot("CPMA-1212 — після двох запусків фактичний брухт лишився 0.18 кг");
        var put = edit.saveAndCapture(id, location);
        assertThat(put.status()).as(put.text()).isEqualTo(200);
        assertActualOutputPayload(put, "0.18");
        data.assertPipeCutting(id, 2, new BigDecimal("0.18"), true);
        data.assertPipeStock(before, 2, 0.18);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        data.assertSiblingUnchanged();
    }

    private void assertActualOutputPayload(Response response, String expected) throws Exception {
        var outputs = new ObjectMapper().readTree(response.request().postData()).at("/items/0/outputs");
        Allure.addAttachment("UI payload, виходи", outputs.toPrettyString());
        assertThat(outputs).hasSize(2);
        boolean found = false;
        for (var output : outputs) {
            if (output.path("resourceId").asLong() == data.second.getId()) {
                assertThat(output.path("totalAmount").decimalValue()).isEqualByComparingTo(expected);
                found = true;
            } else {
                assertThat(output.path("resourceId").asLong()).isEqualTo(data.first.getId());
                assertThat(output.has("totalAmount")).isFalse();
            }
        }
        assertThat(found).isTrue();
    }

    @Test @TestCaseId("TC-TM-MO-UI-008")
    @Description("Реальна форма: додати 10 виходів із різними дробовими межами ваги, перевірити помилку десятого рядка та вихід загальної ваги за суму меж; зберегти та заново відкрити всі 10 значень. API лише для arrange/readback.")
    public void createAndReopenTenDifferentOutputWeights() {
        var resources = data.outputResources(10);
        new TechnologicalMapsListPage(page).openForStorage(data.location.getId());
        var form = new TechnologicalMapFormPage(page).openCreate().selectType(TechnologicalMapFormPage.TYPE_PRODUCTION)
                .fillName(data.marker + "-ui-ten-weights").selectBoundLocation(data.location.getName())
                .selectInputResource(0, data.raw.getName()).fillInputAmount(0, "1");
        for (int i = 0; i < resources.size(); i++) {
            if (i > 0) form.clickAddOutputRow();
            form.selectOutputResource(i, resources.get(i).getName()).fillOutputAmount(i, "1");
            page.getByTestId("technological-map-output-row-" + i + "-min-weight").fill((i + 1) * 100 + ".25");
            page.getByTestId("technological-map-output-row-" + i + "-max-weight").fill((i + 1) * 100 + ".75");
        }
        // Sum of the ten ranges is 5502.5..5507.5 grams.
        var input = page.getByTestId("technological-map-input-row-0-weight");
        input.fill("5505");
        var error = page.getByTestId("technological-map-output-weight-error");
        assertThat(error).hasCount(0);
        input.fill("5507.51");
        assertThat(error).containsText("Вага всіх компонентів");
        form.attachScreenshot("TC-TM-MO-UI-008 — сума 10 виходів, перевищення на 0.01 г");
        input.fill("5505");
        var lastMin = page.getByTestId("technological-map-output-row-9-min-weight");
        lastMin.fill("1001");
        assertThat(error).isVisible();
        form.attachScreenshot("TC-TM-MO-UI-008 — помилка ваги в десятому виході");
        lastMin.fill("1000.25");
        assertThat(error).hasCount(0);
        form.attachScreenshot("TC-TM-MO-UI-008 — 10 різних ваг перед збереженням");
        var response = page.waitForResponse(value -> value.request().method().equals("POST")
                && value.url().endsWith("/api/v1/technological-maps"), form::submit);
        var raw = apiResponse(response);
        data.trackMap(raw);
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var created = raw.as(TechnologicalMapResponse.class);
        var saved = data.maps.getById(UserRole.ADMIN, created.getId(), data.location.getId());
        assertThat(saved.getOutput()).hasSize(10);
        form.openUpdate(created.getId(), data.location.getId());
        for (int i = 0; i < resources.size(); i++) {
            long resourceId = resources.get(i).getId();
            var row = saved.getOutput().stream().filter(r -> r.getResource().getId().equals(resourceId)).findFirst().orElseThrow();
            assertThat(row.getWeightSpec().getMinWeight()).isEqualByComparingTo((i + 1) * 100 + ".25");
            assertThat(row.getWeightSpec().getMaxWeight()).isEqualByComparingTo((i + 1) * 100 + ".75");
            assertThat(form.outputRow(i)).containsText(resources.get(i).getName().trim());
            assertThat(page.getByTestId("technological-map-output-row-" + i + "-min-weight")).hasValue((i + 1) * 100 + ".25");
            assertThat(page.getByTestId("technological-map-output-row-" + i + "-max-weight")).hasValue((i + 1) * 100 + ".75");
        }
        form.attachScreenshot("TC-TM-MO-UI-008 — 10 ваг після повторного відкриття");
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-UI-009")
    @Description("Погоджено: межі ваги на одну штуку. Відкрити карту з 10 виходами, змінити всі норми з 1 на 3 й вагу входу з 6300 на 18900 г. Правильна сума виходів 18000..19800 г, форма не має показувати помилку балансу. Відомий дефект: dev показує помилку, бо сума не враховує норми.")
    public void tenOutputFormBalanceUsesPerItemWeightsAndAmounts() {
        var resources = data.outputResources(10);
        var outputs = resources.stream().map(resource -> {
            var row = new com.erp.models.request.ResourceUsageRequest(resource.getId(), 1.0);
            row.setWeightSpec(com.erp.models.request.WeightSpec.builder().minWeight(BigDecimal.valueOf(600))
                    .maxWeight(BigDecimal.valueOf(660)).build());
            return row;
        }).toList();
        var request = data.mapRequest("ui-per-item-weight", data.raw, outputs);
        request.getInput().getFirst().setWeightSpec(com.erp.models.request.WeightSpec.builder().weight(BigDecimal.valueOf(6300)).build());
        var saved = data.create(request);
        var form = new TechnologicalMapFormPage(page).openUpdate(saved.getId(), data.location.getId());
        for (int i = 0; i < outputs.size(); i++) form.fillOutputAmount(i, "3");
        page.getByTestId("technological-map-input-row-0-weight").fill("18900");
        form.attachScreenshot("TC-TM-MO-UI-009 — 10 виходів по 3 шт, 600–660 г на штуку");
        assertThat(page.getByTestId("technological-map-output-weight-error")).hasCount(0);
        data.assertSiblingUnchanged();
    }

    @Test @TestCaseId("TC-TM-MO-UI-001")
    @Description("Реальні UI-дії: створити карту, додати другий вихід кнопкою Додати, вибрати A/B і норми 2/3, зберегти. Перевірити payload, GET і повторне відкриття форми. API використовується лише для arrange/verification.")
    public void createAndReopenTwoOutputs() {
        new TechnologicalMapsListPage(page).openForStorage(data.location.getId());
        var form = new TechnologicalMapFormPage(page).openCreate().selectType(TechnologicalMapFormPage.TYPE_PRODUCTION)
                .fillName(data.marker + "-ui-two").selectBoundLocation(data.location.getName())
                .selectInputResource(0, data.raw.getName()).fillInputAmount(0, "1")
                .selectOutputResource(0, data.first.getName()).fillOutputAmount(0, "2")
                .clickAddOutputRow().selectOutputResource(1, data.second.getName()).fillOutputAmount(1, "3");
        form.attachScreenshot("TC-TM-MO-UI-001 — два виходи перед збереженням");
        var response = page.waitForResponse(value -> value.request().method().equals("POST")
                && value.url().endsWith("/api/v1/technological-maps"), form::submit);
        // Read accepted responses before assertions so unexpected outcomes remain owned.
        var raw = new io.restassured.builder.ResponseBuilder().setStatusCode(response.status())
                .setBody(response.text()).setContentType("application/json").build();
        data.trackMap(raw);
        Allure.addAttachment("UI create response", response.text());
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var created = raw.as(TechnologicalMapResponse.class);
        var saved = data.maps.getById(UserRole.ADMIN, created.getId(), data.location.getId());
        assertThat(saved.getOutput()).extracting(row -> row.getResource().getId())
                .containsExactlyInAnyOrder(data.first.getId(), data.second.getId());
        assertThat(saved.getOutput()).extracting(row -> row.getAmount()).containsExactlyInAnyOrder(2.0, 3.0);
        form.openUpdate(created.getId(), data.location.getId());
        form.attachScreenshot("TC-TM-MO-UI-001 — обидва виходи після повторного відкриття");
        assertThat(form.outputRow(0)).containsText(data.first.getName().trim());
        assertThat(form.outputRow(1)).containsText(data.second.getName().trim());
        assertThat(form.outputRow(0).locator("input[type=number]").first()).hasValue("2");
        assertThat(form.outputRow(1).locator("input[type=number]").first()).hasValue("3");
        data.assertSiblingUnchanged();
    }

    @Test(priority = -2) @TestCaseId("TC-TM-MO-UI-002")
    @Description("Виготовлення з форми. Три запуски і ручний вибір вхідної партії. На формі A=6, B=9, окремі автонумери. POST, журнал і склад підтверджують той самий результат.")
    public void createProductionWithTwoOutputBatches() throws Exception {
        data.ensureSource();
        data.seedStock();
        String selectedName = data.marker + "-selected";
        data.receiveRawBatch(11, selectedName);
        data.setManualRawBatchSelection(true);
        var selected = data.rawBatch(selectedName);
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var shifts = new ShiftFixture(testContext, apiExecutor);
        // A shift is mandatory in the create UI and is scoped to this archived fixture location.
        shifts.create(UserRole.ADMIN, data.location.getId(), shifts.uniqueRequest(data.marker + "-shift-"));

        ProductionCreateFormPage form = new ProductionCreateFormPage(page).open()
                .ensureShiftSelected().selectProduct(data.first.getName()).selectTechMap(data.source.getName()).fillRuns("3");
        page.waitForCondition(() -> form.hasRawInputBatchOption(data.raw.getName(), selected.getBatchUuid()));
        form.selectRawInputBatch(data.raw.getName(), selected.getBatchUuid());
        assertAmount(form.outputAmount(data.first.getId()), 6);
        assertAmount(form.outputAmount(data.second.getId()), 9);
        Locator first = form.outputBatch(data.first.getId());
        Locator second = form.outputBatch(data.second.getId());
        assertThat(first).hasValue(Pattern.compile(".+"));
        assertThat(second).hasValue(Pattern.compile(".+"));
        String batchA = first.inputValue();
        String batchB = second.inputValue();
        assertThat(batchA).isNotEqualTo(batchB);
        form.attachScreenshot("TC-TM-MO-UI-002 — два вироби та вибрана партія листа");

        Response response = form.submitAndCapture();
        var raw = apiResponse(response);
        data.trackProductions(raw, data.location.getId());
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        long id = raw.jsonPath().getLong("[0].id");
        assertThat(new ObjectMapper().readTree(response.request().postData())
                .at("/items/0/inputs/0/batchUuid").asText()).isEqualTo(selected.getBatchUuid().toString());

        var draft = data.request("ui-create", 3).items().getFirst();
        var outputs = List.of(new ManufacturingRunRequest.Output(data.first.getId(), batchA),
                new ManufacturingRunRequest.Output(data.second.getId(), batchB));
        data.assertSaved(id, new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(
                draft.techMapId(), draft.amountOfTechMapRuns(), draft.date(), outputs, draft.inputs(), draft.alternativeInputs()))));
        data.assertDelta(before, 3);
        assertThat(data.rawBatch(selectedName).getAmount()).isEqualTo(8.0);
        assertThat(data.rawBatch(data.marker + "-raw").getAmount()).isEqualTo(30.0);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
        page.waitForCondition(form::isOnProductionJournal);
        Locator row = page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(batchA));
        assertThat(row).containsText(batchB);
        assertThat(row).containsText(data.first.getName().trim());
        assertThat(row).containsText(data.second.getName().trim());
    }

    @Test @TestCaseId("TC-TM-MO-UI-003")
    @Description("Редагування виготовлення через форму 2 → 3 → 1. Обидва номери партій доступні для читання, кількості та залишки перераховуються, UUID зберігаються.")
    public void editProductionKeepsBothOutputBatches() {
        var seeded = seedProduction(2);
        var batches = seeded.request().items().getFirst().outputs();
        var identities = batches.stream().map(output -> data.batch(output).getBatchUuid()).toList();
        for (int runs : List.of(3, 1)) {
            var form = new ProductionUpdateFormPage(page).open(seeded.id(), data.location.getId()).fillRuns("" + runs);
            for (var output : batches) {
                Locator amount = form.outputAmount(output.resourceId());
                assertAmount(amount, runs * (output.resourceId().equals(data.first.getId()) ? 2 : 3));
                assertThat(amount.locator("xpath=..")).containsText("Партія " + output.batchNumber());
                assertThat(page.locator("input:not(:disabled):not([readonly])[value='" + output.batchNumber() + "']")).hasCount(0);
            }
            form.attachScreenshot("TC-TM-MO-UI-003 — обидві партії після зміни запусків на " + runs);
            var response = form.saveAndCapture(seeded.id(), data.location.getId());
            assertThat(response.status()).as(response.text()).isEqualTo(200);
            var original = seeded.request().items().getFirst();
            data.assertSaved(seeded.id(), new ManufacturingRunRequest(null, List.of(new ManufacturingRunRequest.Item(
                    original.techMapId(), BigDecimal.valueOf(runs), original.date(), batches,
                    original.inputs(), original.alternativeInputs()))));
            data.assertDelta(seeded.stock(), runs);
            assertThat(batches.stream().map(output -> data.batch(output).getBatchUuid()).toList()).isEqualTo(identities);
        }
    }

    @Test @TestCaseId("TC-TM-MO-UI-004")
    @Description("Брак виробництва через форму для A і B. Вибраний рядок показує свою партію й кількість. POST списує одну одиницю тільки з цієї партії.")
    public void createDefectForEachOutputInForm() {
        var seeded = seedProduction(3);
        var outputs = seeded.request().items().getFirst().outputs();
        for (var output : outputs) {
            boolean first = output.resourceId().equals(data.first.getId());
            var other = outputs.stream().filter(value -> !value.equals(output)).findFirst().orElseThrow();
            int quantity = first ? 6 : 9;
            double otherQuantity = data.batch(other).getAmount();
            var before = data.stock(data.location.getId());
            String name = first ? data.first.getName() : data.second.getName();
            var form = new DefectFormPage(page).open().selectType(DefectFormPage.TYPE_PRODUCTION)
                    .selectResourceByName(name);
            Locator row = form.productionSourceRow(output.batchNumber());
            assertThat(row).containsText(name.trim());
            assertThat(row.getByRole(AriaRole.CELL).filter(new Locator.FilterOptions()
                    .setHasText(Pattern.compile("^" + quantity + "\\s")))).hasCount(1);
            assertThat(form.productionSourceRow(other.batchNumber())).hasCount(0);
            row.click();
            form.fillAmount("1").fillDescription(data.marker + "-ui-defect");
            form.attachScreenshot("TC-TM-MO-UI-004 — брак для " + name);
            var response = form.createAndCapture();
            var raw = apiResponse(response);
            data.trackDefect(raw);
            assertThat(response.status()).as(response.text()).isEqualTo(200);
            var saved = raw.as(DefectResponse.class);
            assertThat(saved.getProductionProcessId()).isEqualTo(seeded.id());
            assertThat(saved.getResource().getId()).isEqualTo(output.resourceId());
            assertThat(data.defectJournalIds()).contains(saved.getId());
            assertThat(data.batch(output).getAmount()).isEqualTo(quantity - 1.0);
            assertThat(data.batch(other).getAmount()).isEqualTo(otherQuantity);
            data.deleteDefect(saved.getId());
            assertThat(data.stock(data.location.getId()).amounts()).isEqualTo(before.amounts());
            assertThat(data.batch(output).getAmount()).isEqualTo((double) quantity);
        }
    }

    @Test(priority = -1) @TestCaseId("TC-TM-MO-UI-005")
    @Description("Реальний UI аналітики. Поденний обсяг 15; у статистиці рядки A=6 і B=9, витрати листа=3. Фільтр виробів B прибирає A.")
    public void analyticsShowsBothProductsAndSingleInput() {
        seedProduction(3);
        var analytics = new ProductionAnalyticsPage(page).open();
        page.waitForCondition(analytics::isDailyContentReady);
        assertThat(analytics.dailyMetricValueText("Обсяг, " + data.first.getUnit().getShortName())).isEqualTo("15");
        analytics.openStatisticsTab().openStatisticsProductionType(ProductionAnalyticsPage.TAB_BY_PRODUCTS);
        assertReportTableAmount(data.first.getName(), 6);
        assertReportTableAmount(data.second.getName(), 9);
        analytics.attachScreenshot("TC-TM-MO-UI-005 — статистика обох виходів");
        analytics.selectFilterOption("Вироби", data.second.getName());
        assertThat(reportTableRow(data.first.getName())).hasCount(0);
        assertReportTableAmount(data.second.getName(), 9);
        analytics.openExpenses(ProductionAnalyticsPage.TAB_ASSEMBLY);
        assertReportTableAmount(data.raw.getName(), 3);
    }

    @Test @TestCaseId("TC-TM-MO-UI-006")
    @Description("Вкладка Статистика експортує реальний Excel через кнопку. Звірити 6 A, 9 B, лист=3 та повторити з іншим періодом через календар.")
    public void downloadMultiOutputWorkbookFromUi() throws Exception {
        var seeded = seedProduction(3);
        var date = seeded.request().items().getFirst().date();
        var analytics = new ProductionAnalyticsPage(page).open().openStatisticsTab();
        analytics.periodPicker().setRange(date, date);
        analytics.attachScreenshot("TC-TM-MO-UI-006 — дата експорту Excel");
        var workbook = downloadWorkbook(analytics, date.toString());
        assertSheetAmounts(workbook.get("Виготовлення - За виробами"),
                Map.of(data.first.getName().trim(), 6, data.second.getName().trim(), 9));
        assertSheetAmounts(workbook.get("Виготовлення - Витрати"), Map.of(data.raw.getName().trim(), 3));
        var otherDay = date.minusDays(1);
        analytics.periodPicker().setRange(otherDay, otherDay);
        var empty = downloadWorkbook(analytics, otherDay.toString());
        assertSheetAmounts(empty.get("Виготовлення - За виробами"), Map.of());
        assertSheetAmounts(empty.get("Виготовлення - Витрати"), Map.of());
    }

    @Test @TestCaseId("TC-TM-MO-UI-007")
    @Description("Сторінка Денного звіту отримує дані власної локації, показує обидва продукти й залишок листа в категорії звіту.")
    public void dailyReportPageShowsBothOutputsAndStock() {
        data.useDailyReportStockCategory();
        seedProduction(3);
        page.navigate(ConfigProvider.getBaseUrl() + "/production-daily-report");
        var heading = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Денний звіт").setExact(true));
        assertThat(heading).isVisible();
        assertThat(heading.locator("+ div")).containsText(data.location.getName() + " · станом на");
        Locator produced = reportSection("Вироблено");
        assertReportItem(produced, data.first.getName(), 6);
        assertReportItem(produced, data.second.getName(), 9);
        Locator stocks = reportSection("На складі");
        assertReportItem(stocks, data.raw.getName(), 27);
        assertReportItem(stocks, data.first.getName(), 6);
        assertReportItem(stocks, data.second.getName(), 9);
        attachScreenshot("TC-TM-MO-UI-007 — Денний звіт обох виробів");
    }

    private SeededProduction seedProduction(int runs) {
        data.ensureSource();
        data.seedStock();
        var before = data.stock(data.location.getId());
        var request = data.request("ui-seed", runs);
        var response = data.post(request, UserRole.ADMIN, data.location.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        return new SeededProduction(response.jsonPath().getLong("[0].id"), request, before);
    }

    private record SeededProduction(long id, ManufacturingRunRequest request,
                                    com.erp.utils.helpers.ProductionStockAssertions.StockSnapshot stock) { }

    private static io.restassured.response.Response apiResponse(Response response) {
        return new ResponseBuilder().setStatusCode(response.status()).setBody(response.text())
                .setContentType("application/json").build();
    }

    private static void assertAmount(Locator amount, int expected) {
        assertThat(amount).hasText(Pattern.compile("^" + expected + "(?:\\s*[^\\s\\d.,].*)?$"));
    }

    private Locator reportTableRow(String name) {
        return page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(name.trim()));
    }

    private void assertReportTableAmount(String name, int amount) {
        assertAmount(reportTableRow(name).getByRole(AriaRole.CELL).last(), amount);
    }

    private Locator reportSection(String title) {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(title).setExact(true))
                .locator("xpath=..");
    }

    private static void assertReportItem(Locator section, String name, int amount) {
        Locator label = section.getByText(name.trim(), new Locator.GetByTextOptions().setExact(true));
        assertAmount(label.locator("xpath=following-sibling::*[1]"), amount);
    }

    private static Map<String, List<List<String>>> downloadWorkbook(ProductionAnalyticsPage analytics, String date) throws Exception {
        var download = analytics.exportStatisticsToExcel();
        try {
            assertThat(download.requestUrl()).contains("fromDate=" + date, "toDate=" + date);
            return XlsxWorkbookReader.sheets(Files.readAllBytes(download.path()));
        } finally {
            Files.deleteIfExists(download.path());
        }
    }

    private static void assertSheetAmounts(List<List<String>> rows, Map<String, Integer> expected) {
        assertThat(rows).isNotEmpty();
        int resource = XlsxWorkbookReader.columnIndex(rows.getFirst(), "Ресурс");
        int volume = XlsxWorkbookReader.columnIndex(rows.getFirst(), "Обсяг");
        var actual = new LinkedHashMap<String, Integer>();
        for (var row : rows.subList(1, rows.size())) {
            assertThat(actual.put(row.get(resource), new BigDecimal(row.get(volume).replace(',', '.')).intValueExact())).isNull();
        }
        assertThat(actual).isEqualTo(expected);
    }
}
