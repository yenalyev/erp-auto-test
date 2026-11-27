package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionRawBatchFixture;
import com.erp.fixtures.ShiftFixture;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.pages.ProductionCreateFormPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Production")
@Feature("One raw material batch per finished product batch UI")
public class ProductionRawBatchValidationUiTest extends BaseUITest {
    private ProductionRawBatchFixture f;
    private ShiftFixture shifts;
    private Long shiftId;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        f = new ProductionRawBatchFixture(testContext, apiExecutor);
        f.prepare();
        shifts = new ShiftFixture(testContext, apiExecutor);
        shiftId = shifts.create(UserRole.ADMIN, f.getStorageId(), shifts.uniqueRequest("raw-rule-ui-")).getId();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupRecords() { if (f != null) f.cleanupProductions(); }

    @AfterClass(alwaysRun = true)
    public void cleanupFixture() {
        try {
            if (shiftId != null) shifts.deleteRaw(UserRole.ADMIN, shiftId, f.getStorageId());
        } finally { if (f != null) f.cleanup(); }
    }

    private ProductionCreateFormPage openForm(String batch) {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, f.getStorageId());
        ProductionCreateFormPage form = new ProductionCreateFormPage(page).open()
                .selectProduct(f.getTechMap().getOutput().getFirst().getResource().getName())
                .selectTechMap(f.getTechMap().getName()).fillAmount("1");
        var lookup = page.waitForResponse(r -> r.request().method().equals("GET") && r.url().contains("/batch-recipe")
                        && r.url().contains(batch), () -> form.fillBatchNumber(batch));
        assertThat(lookup.status()).as("Batch recipe lookup").isEqualTo(200);
        page.waitForCondition(() -> form.hasRawInputBatchOption("", f.getBatchA().getBatchUuid()),
                new Page.WaitForConditionOptions().setTimeout(30_000));
        form.ensureShiftSelected();
        return form;
    }

    private void save(ProductionCreateFormPage form) {
        var response = form.submitAndCapture();
        trackResponse(response);
        assertThat(response.status()).as(response.text()).isEqualTo(200);
        page.waitForCondition(form::isOnProductionJournal);
    }

    private void trackResponse(com.microsoft.playwright.Response response) {
        if (response.status() == 200) {
            try {
                f.track(new com.fasterxml.jackson.databind.ObjectMapper().findAndRegisterModules()
                        .readValue(response.body(), new com.fasterxml.jackson.core.type.TypeReference<List<ManufacturingItemResponse>>() {}));
            } catch (java.io.IOException e) { throw new IllegalStateException("Cannot track UI production response", e); }
        }
    }

    @Test @TestCaseId("TC-PRB-UI-001")
    public void newFinishedBatchRequiresRawSelectionAndSavesSelectedBatch() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        var form = openForm(batch);
        assertThat(form.isSubmitEnabled()).as("Raw batch must be selected").isFalse();
        form.selectRawInputBatch("", f.getBatchB().getBatchUuid());
        form.attachScreenshot("TC-PRB-UI-001 — selected raw B");
        save(form);
        f.assertRawIngredients(batch, Set.of(f.getBatchB().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-UI-002")
    public void existingFinishedBatchAllowsItsOriginalRawBatch() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        f.create(batch, f.getBatchA().getBatchUuid());
        var form = openForm(batch);
        Locator picker = rawPicker();
        if (!f.getBatchA().getBatchUuid().toString().equals(picker.inputValue())) {
            form.selectRawInputBatch("", f.getBatchA().getBatchUuid());
        }
        form.attachScreenshot("TC-PRB-UI-002 — same raw batch");
        save(form);
        assertThat(f.inspect(batch).getProductions()).hasSize(2);
        f.assertRawIngredients(batch, Set.of(f.getBatchA().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-UI-003")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Погоджено 20.10.2026: UI може відправити конфліктний POST; потрібні HTTP 400, пояснення у формі й незмінність журналу/залишків/складу партії.")
    public void conflictingRawBatchIsRejectedWithoutChangingData() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        f.create(batch, f.getBatchA().getBatchUuid());
        var before = f.snapshot(batch);
        var form = openForm(batch);
        Locator picker = rawPicker();
        Locator b = picker.locator("option[value='" + f.getBatchB().getBatchUuid() + "']");
        if (picker.isEnabled() && b.count() > 0 && b.isEnabled()) {
            form.selectRawInputBatch("", f.getBatchB().getBatchUuid());
            form.attachScreenshot("TC-PRB-UI-003 — conflicting selection");
            if (form.isSubmitEnabled()) {
                var response = form.submitAndCapture();
                trackResponse(response); // Also clean up a wrongly accepted request before failing.
                Allure.addAttachment("Conflicting UI POST body", "application/json", response.request().postData());
                Allure.addAttachment("Conflicting UI HTTP status", String.valueOf(response.status()));
                Allure.addAttachment("Conflicting UI response body", "application/json", response.text());
                assertThat(response.status()).as("Backend must reject the conflicting raw batch").isEqualTo(400);
                try {
                    var errorBody = new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.body());
                    assertThat(errorBody.path("errors").findValuesAsText("field"))
                            .anyMatch(field -> field.contains("batchUuid"));
                } catch (java.io.IOException e) { throw new IllegalStateException("Invalid validation response", e); }
                assertThat(page.url()).contains(ProductionCreateFormPage.PATH);
                assertThat(form.getBatchNumber()).isEqualTo(batch);
            }
            Locator conflict = page.locator("p").filter(new Locator.FilterOptions().setHasText(batch))
                    .filter(new Locator.FilterOptions().setHasText(f.getBatchA().getBatchNumber()));
            page.waitForCondition(() -> conflict.count() > 0 && conflict.first().isVisible());
            form.attachScreenshot("TC-PRB-UI-003 — conflict explained, no data saved");
        } else {
            assertThat(picker.inputValue()).as("Locked picker must retain A").isEqualTo(f.getBatchA().getBatchUuid().toString());
            form.attachScreenshot("TC-PRB-UI-003 — raw batch locked");
        }
        assertThat(f.snapshot(batch)).isEqualTo(before);
        f.assertRawIngredients(batch, Set.of(f.getBatchA().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-UI-004")
    public void newFinishedBatchCanUseDifferentRawBatchAfterExistingBatchLookup() {
        String oldBatch = ProductionDataFactory.uniqueBatchNumber(), newBatch = ProductionDataFactory.uniqueBatchNumber();
        f.create(oldBatch, f.getBatchA().getBatchUuid());
        var form = openForm(oldBatch);
        page.waitForResponse(r -> r.url().contains("/batch-recipe") && r.url().contains(newBatch),
                () -> form.fillBatchNumber(newBatch));
        page.waitForCondition(() -> form.hasRawInputBatchOption("", f.getBatchB().getBatchUuid()) && rawPicker().isEnabled());
        form.selectRawInputBatch("", f.getBatchB().getBatchUuid());
        form.attachScreenshot("TC-PRB-UI-004 — new finished batch unlocks B");
        save(form);
        f.assertRawIngredients(oldBatch, Set.of(f.getBatchA().getBatchNumber()));
        f.assertRawIngredients(newBatch, Set.of(f.getBatchB().getBatchNumber()));
    }

    private Locator rawPicker() {
        return page.locator("select").filter(new Locator.FilterOptions()
                .setHas(page.locator("option[value='" + f.getBatchA().getBatchUuid() + "']"))).first();
    }
}
