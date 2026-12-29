package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.fixtures.ProductionEmptyInputsFixture;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.pages.ProductionCreateFormPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.*;

@Epic("Production") @Feature("Production empty inputs validation UI")
public class ProductionEmptyInputsUiTest extends BaseUITest {
    private ProductionEmptyInputsFixture f;

    @BeforeClass(alwaysRun = true) @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        f = new ProductionEmptyInputsFixture(testContext, apiExecutor);
        f.prepare(getPlaywrightSessionProvider());
    }
    @AfterMethod(alwaysRun = true) public void cleanupRecords() {
        if (f != null) {
            try { f.getData().cleanupProductions(); }
            finally { if (f.getData().getRawId() != null) f.getData().setManual(f.getData().getRawId(), false); }
        }
    }
    @AfterClass(alwaysRun = true) public void cleanup() { if (f != null) f.cleanup(); }
    @DataProvider public Object[][] roles() {
        return new Object[][]{{BusinessRole.BUSINESS_UNIT_OWNER}, {BusinessRole.CREW_INVENTORY_OPERATOR}};
    }

    private ProductionCreateFormPage openForm(BusinessRole role) {
        var actor = f.activate(role);
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), f.getData().getStorageId());
        return new ProductionCreateFormPage(page).open()
                .selectProduct(f.getData().getTechMap().getOutput().getFirst().getResource().getName())
                .selectTechMap(f.getData().getTechMap().getName()).fillAmount("1").ensureShiftSelected();
    }

    @Test(dataProvider = "roles") @TestCaseId("TC-PROD-EMPTY-UI-001")
    @Description("Порожні кількість і номер партії блокують запис. Дата обов’язкова, календар не дозволяє її очистити. Перевіряємо відсутність POST і змін складу.")
    public void blankRequiredFieldsPreventSubmission(BusinessRole role) {
        var form = openForm(role);
        form.waitUntilSubmitEnabled();
        var before = f.getData().snapshot(null);
        AtomicInteger posts = watchPosts();
        String date = form.getDate();
        form.fillAmount("");
        assertThat(form.isSubmitEnabled()).as("Empty amount").isFalse();
        form.attachScreenshot("Empty production amount — " + role);
        form.fillAmount("1").waitUntilSubmitEnabled();
        form.verifyDateCannotBeCleared();
        assertThat(form.getDate()).isEqualTo(date);
        // Hold the real suggestion until the empty field has been checked.
        String suggestions = "**/api/v1/productions/batch-number**";
        var pending = new java.util.ArrayList<com.microsoft.playwright.Route>();
        page.route(suggestions, pending::add);
        try {
            form.fillBatchNumber("");
            assertThat(form.getBatchNumber()).isEmpty();
            assertThat(!form.isSubmitEnabled() || Boolean.FALSE.equals(page.locator("form").first()
                    .evaluate("form => form.checkValidity()"))).as("Empty batch must be blocked").isTrue();
            if (form.isSubmitEnabled()) form.submit();
            form.attachScreenshot("Empty batch number — " + role);
        } finally {
            page.unroute(suggestions);
            pending.forEach(com.microsoft.playwright.Route::resume);
        }
        assertThat(posts.get()).as("No create request with empty required fields").isZero();
        assertThat(f.getData().snapshot(null)).isEqualTo(before);
        form.fillBatchNumber(com.erp.data.factories.production.ProductionDataFactory.uniqueBatchNumber()).waitUntilSubmitEnabled();
    }

    @Test(dataProvider = "roles") @TestCaseId("TC-PROD-EMPTY-UI-002")
    @Description("Для попартійної сировини порожній вибір партії блокує збереження; після вибору партії форма стає валідною. Журнал і запаси до збереження незмінні.")
    public void missingRawBatchPreventsSubmission(BusinessRole role) {
        f.getData().setManual(f.getData().getRawId(), true);
        var before = f.getData().snapshot(null);
        var form = openForm(role);
        AtomicInteger posts = watchPosts();
        page.waitForCondition(() -> form.hasRawInputBatchOption("", f.getData().getBatchA().getBatchUuid()),
                new Page.WaitForConditionOptions().setTimeout(30_000));
        assertThat(form.isSubmitEnabled()).as("Missing raw batch").isFalse();
        form.attachScreenshot("Missing raw batch — " + role);
        form.selectRawInputBatch("", f.getData().getBatchA().getBatchUuid()).waitUntilSubmitEnabled();
        assertThat(posts.get()).isZero();
        assertThat(f.getData().snapshot(null)).isEqualTo(before);
    }

    @Test(dataProvider = "roles") @TestCaseId("TC-PROD-EMPTY-UI-003")
    @Description("Валідна форма відправляє справжній POST із двома inputs; GET журналу й точні залишки підтверджують збереження для кожної ролі.")
    public void validFormSendsCompleteInputsAndConsumesStock(BusinessRole role) throws Exception {
        var form = openForm(role);
        form.waitUntilSubmitEnabled();
        var before = f.getData().snapshot(null);
        var response = form.submitAndCapture();
        ObjectMapper mapper = new ObjectMapper().findAndRegisterModules();
        if (response.status() == 200) f.getData().track(mapper.readValue(response.body(), new TypeReference<List<ManufacturingItemResponse>>() {}));
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var body = mapper.readTree(response.request().postData());
        var inputs = body.path("items").get(0).path("inputs");
        var recipe = f.getData().getTechMap().getInput();
        assertThat(inputs).extracting(input -> input.path("resourceId").asLong())
                .containsExactlyInAnyOrderElementsOf(recipe.stream().map(input -> input.getResource().getId()).toList());
        page.waitForCondition(form::isOnProductionJournal);
        form.attachScreenshot("Saved production — " + role);
        var after = f.getData().snapshot(null);
        assertThat(after.journal()).isEqualTo(before.journal() + 1);
        assertThat(after.stock().get(f.getData().getProductId()) - before.stock().get(f.getData().getProductId())).isCloseTo(1, within(.001));
        recipe.forEach(input -> {
            var resourceId = input.getResource().getId();
            assertThat(after.stock().get(resourceId) - before.stock().get(resourceId))
                    .isCloseTo(-input.getAmount(), within(.001));
        });
    }

    private AtomicInteger watchPosts() {
        AtomicInteger count = new AtomicInteger();
        page.onRequest(request -> {
            if (ProductionCreateFormPage.isCreateRequest(request)) count.incrementAndGet();
        });
        return count;
    }
}
