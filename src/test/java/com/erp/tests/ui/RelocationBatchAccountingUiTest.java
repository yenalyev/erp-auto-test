package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.FaitaResourceFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.RelocationCreateInputPage;
import com.erp.pages.RelocationPage;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Receive form batch accounting")
public class RelocationBatchAccountingUiTest extends BaseUITest {

    private final List<Long> reconciliationIds = new ArrayList<>();

    private FaitaResourceFixture reconciliationFixture;
    private UserFixture users;
    private long storageId;
    private String resourceName;
    private String secondResourceName;
    private String supplierName;
    private String accountingName;
    private String secondAccountingName;
    private String normalizedAccountingName;
    private String sharedAccountingName;
    private String normalizedSharedAccountingName;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        RelocationFixture relocationFixture = new RelocationFixture(testContext, apiExecutor);
        reconciliationFixture = new FaitaResourceFixture(testContext, apiExecutor);
        ResourceFixture resourceFixture = new ResourceFixture(testContext, apiExecutor);
        relocationFixture.prepareContext();

        storageId = ConfigProvider.getPrimaryTestLocationId();
        StorageFixture storageFixture = new StorageFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        UserFixture.BusinessActor actor = users.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(storageFixture.getById(UserRole.ADMIN, storageId)),
                List.of("location.read", "resource.read", "inventory.read",
                        "relocation.read", "relocation.create"));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
        List<ResourceResponse> resources = resourceFixture.autocompleteForStorage(
                UserRole.DYNAMIC_LOCATION_OWNER, storageId, "", false);
        assertThat(resources)
                .as("Тестовий склад має повертати хоча б один ресурс в autocomplete")
                .isNotEmpty();
        ResourceResponse resource = resources.getFirst();
        resourceName = resource.getName();
        ResourceResponse secondResource = resources.stream()
                .filter(candidate -> !candidate.getId().equals(resource.getId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "Для перевірки дубля назви між ресурсами потрібні два доступні ресурси"));
        secondResourceName = secondResource.getName();
        supplierName = storageFixture
                .getById(UserRole.ADMIN, testContext.get(ContextKey.RELOCATION_SUPPLIER_ID))
                .getName();
        accountingName = "UI бухгалтерська назва "
                + UUID.randomUUID().toString().substring(0, 8);
        String accountingId = reconciliationFixture.newExternalId("ui-acc-");
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                accountingId, accountingName, resource.getId()));
        secondAccountingName = "UI інша бухгалтерська назва "
                + UUID.randomUUID().toString().substring(0, 8);
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                reconciliationFixture.newExternalId("ui-acc-second-"),
                secondAccountingName, resource.getId()));
        normalizedAccountingName = "  " + accountingName.toUpperCase(java.util.Locale.ROOT) + "  ";
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                reconciliationFixture.newExternalId("ui-acc-normalized-"),
                normalizedAccountingName, resource.getId()));
        sharedAccountingName = "UI спільна бухгалтерська назва "
                + UUID.randomUUID().toString().substring(0, 8);
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                reconciliationFixture.newExternalId("ui-acc-shared-"),
                sharedAccountingName, resource.getId(), secondResource.getId()));
        normalizedSharedAccountingName = "  "
                + sharedAccountingName.toUpperCase(java.util.Locale.ROOT) + "  ";
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                reconciliationFixture.newExternalId("ui-acc-shared-normalized-"),
                normalizedSharedAccountingName, secondResource.getId()));

        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()),
                sessionCookieDomain());
        injectWorkspaceView(actor.username(), storageId);
    }

    @AfterClass(alwaysRun = true)
    public void deleteAccountingData() {
        if (reconciliationFixture != null) {
            reconciliationFixture.deleteReconciliationsQuietly(reconciliationIds);
        }
        apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
        if (users != null) {
            users.deactivateTrackedUsers();
        }
    }

    @Test(priority = 10)
    @TestCaseId("TC-REL-ACC-UI-001")
    @Story("The row amount retains more than two decimal places")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Порожня сума допустима. Поле показує введені 1.234 і дозволяє підтвердити форму.")
    public void rowAmountKeepsThreeDecimalPlaces() {
        RelocationCreateInputPage form = openReceiveForm()
                .selectSourceByName(supplierName)
                .selectResourceByName(resourceName)
                .fillQuantity(0, "1");

        assertThat(form.isPaidAmountVisible(0)).isTrue();
        assertThat(form.isAccountingSelectVisible(0)).isTrue();
        assertThat(form.isSubmitEnabled())
                .as("Порожня сума є допустимою")
                .isTrue();
        form.fillPaidAmount(0, "1.23");
        assertThat(form.isSubmitEnabled())
                .as("Два десяткові знаки є допустимими")
                .isTrue();
        form.fillPaidAmount(0, "1.234");
        assertThat(form.paidAmountValue(0))
                .as("Поле зберігає введені десяткові знаки")
                .isEqualTo("1.234");
        assertThat(form.isSubmitEnabled())
                .as("Форму з 1.234 можна підтвердити")
                .isTrue();
        form.attachScreenshot("TC-REL-ACC-UI-001 — accounting fields");
    }

    @Test(priority = 20)
    @TestCaseId("TC-REL-ACC-UI-002")
    @Story("The receive form accepts both accounting rows with matching names")
    @Severity(SeverityLevel.CRITICAL)
    public void sameResourceAllowsIdenticalAccountingNames() {
        assertDuplicateRowsAllowed(accountingName, resourceName, accountingName);
    }

    @Test(priority = 21)
    @TestCaseId("TC-REL-ACC-UI-003")
    @Story("The receive form accepts both accounting rows with matching names")
    @Severity(SeverityLevel.CRITICAL)
    public void sameResourceAllowsNormalizedMatchingAccountingNames() {
        assertDuplicateRowsAllowed(accountingName, resourceName, normalizedAccountingName);
    }

    @Test(priority = 22)
    @TestCaseId("TC-REL-ACC-004")
    @Story("The receive form accepts both accounting rows with matching names")
    @Severity(SeverityLevel.CRITICAL)
    public void differentResourcesAllowIdenticalAccountingNames() {
        assertDuplicateRowsAllowed(sharedAccountingName, secondResourceName, sharedAccountingName);
    }

    @Test(priority = 23)
    @TestCaseId("TC-REL-ACC-004")
    @Story("The receive form accepts both accounting rows with matching names")
    @Severity(SeverityLevel.CRITICAL)
    public void differentResourcesAllowNormalizedMatchingAccountingNames() {
        assertDuplicateRowsAllowed(sharedAccountingName, secondResourceName, normalizedSharedAccountingName);
    }

    @Test(priority = 30)
    @TestCaseId("TC-REL-ACC-UI-004")
    @Story("Receive form hides the paid total field while all amounts are empty")
    @Severity(SeverityLevel.CRITICAL)
    public void totalCostIsHiddenWhenAllAmountsAreEmpty() {
        RelocationCreateInputPage form = openReceiveForm()
                .selectSourceByName(supplierName)
                .selectResourceByName(0, resourceName)
                .fillQuantity(0, "10")
                .selectAccountingName(0, accountingName)
                .clickAddPosition()
                .selectResourceByName(1, resourceName)
                .fillQuantity(1, "2")
                .selectAccountingName(1, secondAccountingName);

        assertThat(form.isPaidTotalVisible())
                .as("Підсумок прихований, поки всі суми порожні")
                .isFalse();
        assertThat(form.isPaidTotalLabelVisible()).isFalse();
        assertThat(form.isSubmitEnabled())
                .as("Обидві порожні суми є допустимими")
                .isTrue();
    }

    @Test(priority = 31)
    @TestCaseId("TC-REL-ACC-UI-004")
    @Story("Explicit zero shows the paid total field")
    @Severity(SeverityLevel.CRITICAL)
    public void explicitZeroShowsTotalCost() {
        RelocationCreateInputPage form = openReceiveForm()
                .selectSourceByName(supplierName)
                .selectResourceByName(resourceName)
                .fillQuantity(0, "10")
                .fillPaidAmount(0, "0.00");

        assertThat(form.isPaidTotalVisible())
                .as("Введене 0.00 є сумою і має показувати підсумок")
                .isTrue();
        assertThat(form.isPaidTotalLabelVisible()).isTrue();
        assertThat(form.paidTotalValue()).isEqualTo("0.00");
        form.fillPaidAmount(0, "");
        assertThat(form.isPaidTotalVisible())
                .as("Після очищення єдиної суми поле зникає")
                .isFalse();
        assertThat(form.isPaidTotalLabelVisible()).isFalse();
    }

    @Test(priority = 32)
    @TestCaseId({"TC-REL-ACC-010", "TC-REL-ACC-UI-004"})
    @Story("Total cost sums entered full costs and ignores empty amounts")
    @Severity(SeverityLevel.CRITICAL)
    public void totalCostSumsFullAmountsWithoutMultiplyingByQuantity() {
        RelocationCreateInputPage form = openReceiveForm()
                .selectSourceByName(supplierName)
                .selectResourceByName(0, resourceName)
                .fillQuantity(0, "10")
                .selectAccountingName(0, accountingName)
                .fillPaidAmount(0, "1200.10")
                .clickAddPosition()
                .selectResourceByName(1, resourceName)
                .fillQuantity(1, "2")
                .selectAccountingName(1, secondAccountingName)
                .fillPaidAmount(1, "300.20");

        assertThat(form.isPaidTotalVisible())
                .as("Підсумок двох заповнених сум має бути видимим")
                .isTrue();
        assertThat(form.paidTotalValue())
                .as("1200.10 + 300.20 = 1500.30; кількості 10 і 2 не змінюють суму")
                .isEqualTo("1500.30");

        form.attachScreenshot("TC-REL-ACC-UI-004 — sum of full costs");
    }

    @Test(priority = 33)
    @TestCaseId("TC-REL-ACC-UI-004")
    @Story("Empty amounts do not change paid total")
    @Severity(SeverityLevel.CRITICAL)
    public void emptyAmountIsIgnoredInTotalCost() {
        RelocationCreateInputPage form = openReceiveForm()
                .selectSourceByName(supplierName)
                .selectResourceByName(0, resourceName)
                .fillQuantity(0, "10")
                .selectAccountingName(0, accountingName)
                .fillPaidAmount(0, "1200.10")
                .clickAddPosition()
                .selectResourceByName(1, resourceName)
                .fillQuantity(1, "2")
                .selectAccountingName(1, secondAccountingName);

        assertThat(form.paidAmountValue(1)).isEmpty();
        assertThat(form.isPaidTotalVisible())
                .as("Порожній другий рядок не приховує введену суму")
                .isTrue();
        assertThat(form.paidTotalValue())
                .as("Порожній другий рядок не додається до підсумку")
                .isEqualTo("1200.10");
        form.attachScreenshot("TC-REL-ACC-UI-004 — empty amount ignored");
    }

    @Test(priority = 34)
    @TestCaseId("TC-REL-ACC-UI-004")
    @Story("Total cost always shows two decimal places")
    @Severity(SeverityLevel.CRITICAL)
    public void totalCostFormatsWholeAmountWithTwoDecimalPlaces() {
        RelocationCreateInputPage form = openReceiveForm()
                .selectSourceByName(supplierName)
                .selectResourceByName(resourceName)
                .fillQuantity(0, "3")
                .fillPaidAmount(0, "7");

        assertThat(form.isPaidTotalVisible()).isTrue();
        assertThat(form.paidTotalValue())
                .as("Повна вартість 7 при кількості 3 має відображатися як 7.00")
                .isEqualTo("7.00");
    }

    @Test(priority = 40)
    @TestCaseId("TC-REL-ACC-020")
    @Story("Accounting controls use Ukrainian labels and stable decimal format")
    public void accountingLabelsAndDecimalInputFormatAreLocalized() {
        RelocationCreateInputPage form = openReceiveForm()
                .selectResourceByName(resourceName)
                .fillQuantity(0, "1")
                .fillPaidAmount(0, "1234.50");

        assertThat(form.paidAmountPlaceholder(0)).isEqualTo("Сума");
        assertThat(form.paidAmountValue(0)).isEqualTo("1234.50");
        form.openAccountingSelect(0);
        assertThat(form.isAccountingSearchPlaceholderVisible())
                .as("Поле вибору бухгалтерської назви має український placeholder")
                .isTrue();
        form.attachScreenshot("TC-REL-ACC-020 — localized accounting controls");
    }

    private void assertDuplicateRowsAllowed(String firstName, String secondResource, String secondName) {
        RelocationCreateInputPage form = openReceiveForm()
                .selectSourceByName(supplierName)
                .selectResourceByName(0, resourceName)
                .fillQuantity(0, "2")
                .selectAccountingName(0, firstName)
                .clickAddPosition()
                .selectResourceByName(1, secondResource)
                .fillQuantity(1, "3")
                .selectAccountingNameExact(1, secondName);

        form.attachScreenshot("Два рядки з однаковою бухгалтерською назвою");
        assertThat(form.productRowCount()).isEqualTo(2);
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(form.isDuplicateAccountingErrorVisible())
                    .as("Збіг бухгалтерської назви не є помилкою").isFalse();
            softly.assertThat(form.isSubmitEnabled())
                    .as("Обидва рядки можна підтвердити").isTrue();
        });
    }

    private RelocationCreateInputPage openReceiveForm() {
        return new RelocationPage(page).open().clickReceive();
    }
}
