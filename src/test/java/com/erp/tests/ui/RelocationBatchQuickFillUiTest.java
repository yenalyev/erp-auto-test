package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationBatchQuickFillFixture;
import com.erp.models.response.RelocationResponse;
import com.erp.pages.RelocationCreateOutputPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.math.BigDecimal;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Batch quick fill — CPMA-6644")
public class RelocationBatchQuickFillUiTest extends BaseUITest {
    private RelocationBatchQuickFillFixture f;
    private UUID a, b, c;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        f = new RelocationBatchQuickFillFixture(testContext, apiExecutor);
        f.prepareQuickFill();
        a = f.batches.get(0).getBatchUuid(); b = f.batches.get(1).getBatchUuid(); c = f.batches.get(2).getBatchUuid();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, f.sender.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupQuickFill() { if (f != null) f.cleanupQuickFill(); }

    @Test(priority = 1) @TestCaseId("TC-REL-QF-UI-001")
    @Description("Real click on max fills only the selected batch, including fractional 12.5; repeated click is idempotent. No POST or stock mutation before confirmation.")
    public void maximumFillsOnlyTargetBatchAndRecalculatesTotal() {
        var form = open().toggleBatch(0, a).toggleBatch(0, b);
        form.batchAmount(0, a).fill("2.25");
        Allure.step("Click fractional batch maximum twice", () -> form.fillBatchMaximum(0, b).fillBatchMaximum(0, b));
        form.attachScreenshot("TC-REL-QF-UI-001 — fractional maximum");
        assertThat(form.batchAmount(0, b).inputValue()).isEqualTo("12.5");
        assertThat(form.batchAmount(0, a).inputValue()).isEqualTo("2.25");
        total(form, "14.75");
        form.batchAmount(0, b).fill("1");
        form.fillBatchMaximum(0, b);
        assertThat(form.batchAmount(0, b).inputValue()).isEqualTo("12.5");
        assertDraftStock();
    }

    @Test(priority = 2) @TestCaseId("TC-REL-QF-UI-002")
    @Description("Selecting B fills empty A; selecting C fills empty A/B but leaves newly selected C empty. Manual zero and fractional input survive; deselection never fills other fields.")
    public void nextBatchFillsOnlyPreviousEmptyValues() {
        var form = open().toggleBatch(0, a);
        assertThat(form.batchAmount(0, a).inputValue()).isEmpty();
        form.toggleBatch(0, b);
        assertThat(form.batchAmount(0, a).inputValue()).isEqualTo("100");
        assertThat(form.batchAmount(0, b).inputValue()).isEmpty();
        form.batchAmount(0, a).fill("");
        form.toggleBatch(0, c);
        form.attachScreenshot("TC-REL-QF-UI-002 — two empty predecessors filled");
        assertThat(form.batchAmount(0, a).inputValue()).isEqualTo("100");
        assertThat(form.batchAmount(0, b).inputValue()).isEqualTo("12.5");
        assertThat(form.batchAmount(0, c).inputValue()).isEmpty();
        total(form, "112.5");
        form.batchAmount(0, a).fill("0"); form.batchAmount(0, b).fill("1.25");
        form.toggleBatch(0, c).toggleBatch(0, c);
        assertThat(form.batchAmount(0, a).inputValue()).isEqualTo("0");
        assertThat(form.batchAmount(0, b).inputValue()).isEqualTo("1.25");
        form.batchAmount(0, a).fill("");
        form.toggleBatch(0, b);
        assertThat(form.batchAmount(0, a).inputValue()).isEmpty();
        form.toggleBatch(0, b);
        assertThat(form.batchAmount(0, a).inputValue()).isEqualTo("100");
        assertDraftStock();
    }

    @Test(priority = 3) @TestCaseId("TC-REL-QF-UI-003")
    public void collapseRemovalAndOverLimitPreserveValues() {
        var form = open().toggleBatch(0, a).fillBatchMaximum(0, a).toggleBatch(0, b);
        form.batchAmount(0, b).fill("1.5");
        form.toggleAvailableBatches(0).toggleAvailableBatches(0);
        assertThat(form.batchAmount(0, a).inputValue()).isEqualTo("100");
        form.toggleBatch(0, a);
        total(form, "1.5");
        form.attachScreenshot("TC-REL-QF-UI-003 — deselection recalculates total");
        assertThat(form.batchAmount(0, a).count()).isZero();
        assertThat(form.batchAmount(0, b).inputValue()).isEqualTo("1.5");
        form.batchAmount(0, b).fill("13");
        assertThat(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Підтвердити")).isEnabled()).isFalse();
        form.fillBatchMaximum(0, b);
        total(form, "12.5");
        assertDraftStock();
    }

    @Test(priority = 4) @TestCaseId("TC-REL-QF-UI-004")
    @Description("UI sends items[].amount=sum(batches[].amount) with original batchUuid/isProduced. Reread saved send, exact batch deltas and untouched sibling stocks.")
    public void confirmedQuickFillPersistsExactBatchesAndStock() {
        var form = open().toggleBatch(0, a).toggleBatch(0, b).fillBatchMaximum(0, b);
        total(form, "112.5");
        form.fillInvoiceIssuerDefaults();
        form.attachScreenshot("TC-REL-QF-UI-004 — before real confirmation");
        var response = page.waitForResponse(r -> r.request().method().equals("POST")
                && r.url().split("\\?")[0].endsWith(ApiEndpointDefinition.RELOCATION_POST_SEND.getPath().split("\\?")[0]),
                () -> page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Підтвердити")).click());
        if (response.ok()) f.trackSend(io.restassured.path.json.JsonPath.from(response.text()).getLong("id"));
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        var sent = io.restassured.path.json.JsonPath.from(response.text()).getObject("", RelocationResponse.class);
        Allure.step("Reread saved quantities, batch identity and scoped stocks", () -> {
            var saved = f.saved(sent.getId());
            assertThat(saved.getItems()).hasSize(1);
            var item = saved.getItems().getFirst();
            assertThat(item.getAmount()).isEqualByComparingTo("112.5");
            assertThat(item.getBatches()).hasSize(2);
            assertThat(item.getBatches()).anySatisfy(v -> {
                assertThat(v.getBatchUuid()).isEqualTo(a); assertThat(v.getAmount()).isEqualByComparingTo("100");
            }).anySatisfy(v -> {
                assertThat(v.getBatchUuid()).isEqualTo(b); assertThat(v.getAmount()).isEqualByComparingTo("12.5");
            });
            assertThat(f.stock(f.sender, f.product)).isEqualTo(3.25);
            var remaining = f.inventory.getBatchesByResource(f.sender.getId(), f.product.getId(), UserRole.ADMIN);
            assertThat(remaining.stream().filter(v -> v.getAmount() > 0).toList()).singleElement().satisfies(v -> {
                assertThat(v.getBatchUuid()).isEqualTo(c); assertThat(v.getAmount()).isEqualTo(3.25);
            });
            assertThat(f.stock(f.recipient, f.product)).isZero();
            f.assertIsolation();
            Allure.addAttachment("Saved quick-fill send", saved.toString());
        });
    }

    private RelocationCreateOutputPage open() {
        var form = new RelocationCreateOutputPage(page);
        form.navigateTo(ConfigProvider.getBaseUrl() + RelocationCreateOutputPage.PATH, "Видача ресурсів");
        form.waitForLoaded().selectRecipientByLabel(f.recipient.getName()).selectOutputResourceByName(f.product.getName());
        form.waitForAvailableBatchChips(0);
        return form;
    }
    private void total(RelocationCreateOutputPage form, String expected) {
        assertThat(new BigDecimal(form.getOutputQuantityValue(0))).isEqualByComparingTo(expected);
    }
    private void assertDraftStock() {
        assertThat(f.stock(f.sender, f.product)).isEqualTo(115.75);
        assertThat(f.stock(f.recipient, f.product)).isZero(); f.assertIsolation();
    }
}
