package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.ReceivedDateFixture;
import com.erp.models.response.RelocationResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.RelocationCreateInputPage;
import com.erp.pages.RelocationPage;
import com.erp.tests.support.ReceivedDateJournalLookup;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Receipt amount decimal separators")
public class RelocationAmountSeparatorsUiTest extends BaseUITest {
    private ReceivedDateFixture fixture;
    private final List<Long> receiptIds = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new ReceivedDateFixture(testContext, apiExecutor);
        fixture.prepareOwned();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.recipient.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupAmounts() {
        if (fixture == null) return;
        List<Throwable> errors = new ArrayList<>();
        for (Long id : receiptIds) {
            try { fixture.deleteRelocation(UserRole.ADMIN, id, fixture.recipient.getId()); }
            catch (Exception | AssertionError error) { errors.add(error); }
        }
        try { fixture.cleanupOwned(); }
        catch (Exception | AssertionError error) { errors.add(error); }
        if (!errors.isEmpty()) {
            AssertionError error = new AssertionError("Amount scenario cleanup failed");
            errors.forEach(error::addSuppressed);
            throw error;
        }
    }

    @DataProvider
    public Object[][] amounts() {
        return new Object[][]{{"1234.56"}, {"0.01"}, {"0.00"}};
    }

    @Test(dataProvider = "amounts")
    @TestCaseId("TC-REL-AMOUNT-UI-001")
    public void typeDot(String value) { saveAmount(value, false, "TC-REL-AMOUNT-UI-001"); }

    @Test(dataProvider = "amounts")
    @TestCaseId("TC-REL-AMOUNT-UI-002")
    public void typeComma(String value) { saveAmount(value.replace('.', ','), false, "TC-REL-AMOUNT-UI-002"); }

    @Test(dataProvider = "amounts")
    @TestCaseId("TC-REL-AMOUNT-UI-003")
    public void pasteDot(String value) { saveAmount(value, true, "TC-REL-AMOUNT-UI-003"); }

    @Test(dataProvider = "amounts")
    @TestCaseId("TC-REL-AMOUNT-UI-004")
    public void pasteComma(String value) { saveAmount(value.replace('.', ','), true, "TC-REL-AMOUNT-UI-004"); }

    @Description("UI receive sends numeric paidAmount and items[].batches[].paidAmount. "
            + "Type each character or use real Ctrl+C/Ctrl+V; reread saved receipt and check stock isolation.")
    private void saveAmount(String input, boolean paste, String testId) {
        String marker = fixture.marker + "-amount-" + UUID.randomUUID();
        double before = fixture.stock(fixture.recipient, fixture.product);
        RelocationCreateInputPage form = openForm().fillDescription(marker);
        Allure.step("Ввести суму " + input + (paste ? " через буфер обміну" : " посимвольно"), () -> {
            if (paste) form.pastePaidAmount(0, input, true);
            else form.typePaidAmount(0, input);
        });
        form.attachScreenshot(testId + " — entered " + input);
        BigDecimal expected = decimal(input);
        assertThat(decimal(form.paidAmountValue(0))).as("Поле зберігає значення введеної суми").isEqualByComparingTo(expected);
        assertThat(decimal(form.paidTotalValue())).as("Повна сума не множиться на кількість 3").isEqualByComparingTo(expected);
        assertThat(form.isSubmitEnabled()).isTrue();
        var response = page.waitForResponse(r -> r.request().method().equals("POST")
                && r.url().endsWith(ApiEndpointDefinition.RELOCATION_POST_RECEIVE.getPath()), form::submit);
        if (response.ok()) receiptIds.add(io.restassured.path.json.JsonPath.from(response.text()).getLong("id"));
        assertThat(response.status()).as("Збереження отримання").isEqualTo(200);
        page.waitForURL("**/relocations");
        Allure.step("Повторний GET: сума документа, партії та ізольовані залишки", () -> {
            RelocationResponse saved = ReceivedDateJournalLookup.byDescription(fixture, UserRole.ADMIN,
                    fixture.recipient.getId(), fixture.product.getId(), marker);
            assertThat(saved).isNotNull();
            assertThat(saved.getPaidAmount()).isEqualByComparingTo(expected);
            assertThat(saved.getItems()).hasSize(1);
            var item = saved.getItems().getFirst();
            assertThat(item.getResource().getId()).isEqualTo(fixture.product.getId());
            assertThat(item.getAmount()).isEqualByComparingTo("3");
            assertThat(item.getBatches()).hasSize(1);
            assertThat(item.getBatches().getFirst().getPaidAmount()).isEqualByComparingTo(expected);
            assertThat(fixture.stock(fixture.recipient, fixture.product)).isEqualTo(before + 3);
            assertIsolation();
            Allure.addAttachment("Saved receipt", saved.toString());
        });
        form.attachScreenshot(testId + " — saved and reread");
    }

    @Test
    @TestCaseId("TC-REL-AMOUNT-UI-005")
    public void mixedSeparatorsRecalculateAndClearTotal() {
        RelocationCreateInputPage form = openForm();
        assertThat(form.isPaidTotalVisible()).isFalse();
        form.typePaidAmount(0, "1200,10").clickAddPosition()
                .selectResourceByName(1, fixture.untouchedProduct.getName()).fillQuantity(1, "2")
                .pastePaidAmount(1, "300.20", true);
        form.attachScreenshot("TC-REL-AMOUNT-UI-005 — mixed sum");
        assertThat(decimal(form.paidTotalValue())).isEqualByComparingTo("1500.30");
        form.fillPaidAmount(0, "");
        assertThat(decimal(form.paidTotalValue())).isEqualByComparingTo("300.20");
        form.fillPaidAmount(1, "");
        assertThat(form.isPaidTotalVisible()).isFalse();
        assertIsolation();
    }

    @Test
    @TestCaseId("TC-REL-AMOUNT-UI-006")
    public void pasteReplacesSelectionAndAppendsFraction() {
        RelocationCreateInputPage form = openForm().typePaidAmount(0, "999.99")
                .pastePaidAmount(0, "12,34", true);
        assertThat(decimal(form.paidAmountValue(0))).isEqualByComparingTo("12.34");
        form.typePaidAmount(0, "12").pastePaidAmount(0, ",34", false);
        form.attachScreenshot("TC-REL-AMOUNT-UI-006 — appended fraction");
        assertThat(decimal(form.paidAmountValue(0))).isEqualByComparingTo("12.34");
        assertThat(decimal(form.paidTotalValue())).isEqualByComparingTo("12.34");
        assertIsolation();
    }

    @Test
    @TestCaseId("TC-REL-AMOUNT-UI-007")
    public void invalidPastePreservesValidAmount() {
        RelocationCreateInputPage form = openForm().typePaidAmount(0, "12,34");
        form.pastePaidAmount(0, "abc", true);
        form.attachScreenshot("TC-REL-AMOUNT-UI-007 — invalid paste");
        assertThat(decimal(form.paidAmountValue(0))).isEqualByComparingTo("12.34");
        assertThat(decimal(form.paidTotalValue())).isEqualByComparingTo("12.34");
        assertIsolation();
    }

    private RelocationCreateInputPage openForm() {
        new RelocationPage(page).open();
        new AppSidebarPage(page).waitForSidebarLoaded().selectWorkspaceByName(fixture.recipient.getName());
        return new RelocationPage(page).open().clickReceive()
                .selectSourceByName(fixture.supplier.getName())
                .selectResourceByName(fixture.product.getName()).fillQuantity(0, "3");
    }

    private void assertIsolation() {
        assertThat(fixture.stock(fixture.control, fixture.product)).isEqualTo(7);
        assertThat(fixture.stock(fixture.sender, fixture.product)).isEqualTo(100);
        assertThat(fixture.stock(fixture.recipient, fixture.untouchedProduct)).isEqualTo(11);
    }

    private static BigDecimal decimal(String value) { return new BigDecimal(value.replace(',', '.')); }
}
