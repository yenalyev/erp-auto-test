package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.RelocationState;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture;
import com.erp.fixtures.CrewRegionFixture.CrewRegionScenario;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.*;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Relocation")
@Feature("Crew Issuance UI")
public class CrewIssuanceUITest extends BaseUITest {

    private static final String RESOURCE_PREFIX = "ui-crew-";
    private static final double ISSUE_AMOUNT = 10.0;
    private static final String ISSUER_NAME = "UI Тест Видав";
    private static final String ISSUER_RANK = "Сержант";

    private UserFixture users;
    private UserFixture.BusinessActor issuer;
    private CrewRegionFixture crewFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;

    private CrewRegionScenario flatScenario;
    private CrewRegionScenario hierarchyScenario;
    private CrewRegionScenario attachedScenario;
    private long memberStorageId;
    private long unitStorageId;
    private Long resourceId;
    private String resourceName;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        crewFixture = new CrewRegionFixture(testContext, apiExecutor, storageFixture, regionFixture);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);

        storageFixture.prepareContext();
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();
        relocationFixture.prepareContext();

        memberStorageId = ConfigProvider.getPrimaryTestLocationId();
        unitStorageId = ConfigProvider.getUnitStorageId();
        flatScenario = crewFixture.prepareSingleCrewScenario("ui-crew-flat-");
        hierarchyScenario = crewFixture.prepareHierarchyScenario("ui-crew-hier-");
        attachedScenario = crewFixture.prepareAttachedCrewScenario("ui-crew-label-");

        users = new UserFixture(testContext, apiExecutor);
        issuer = users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(storageFixture.getById(UserRole.ADMIN, memberStorageId)));
        AccessFixture access = new AccessFixture(testContext, apiExecutor);
        for (CrewRegionScenario scenario : List.of(flatScenario, hierarchyScenario, attachedScenario)) {
            access.ensureGrants(issuer.userId(), List.of(UserFixture.CREW_READ_ROLE_NAME), List.of(),
                    GrantScopeKind.SUBTREE, scenario.unit().getId());
        }

        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX);
        resourceId = resource.getId();
        resourceName = resource.getName().trim();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupCrewIssuanceArtifacts() {
        if (users != null) users.deactivateTrackedUsers();
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @BeforeMethod
    public void prepareUiSession() {
        relocationFixture.ensureStock(memberStorageId, resourceId, 100.0);
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, memberStorageId);
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-CREW-001")
    @Story("Issue to crew button visibility")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Керівник локації-учасника з правом перегляду екіпажів у підрозділі бачить кнопку «Видати на екіпаж».")
    public void testIssueToCrewButtonVisible() {
        // Creation options depend on crews.read, separate from the location owner role.
        // Record the owner-only response before checking the same issuer as the submit flow.
        var ownerOptions = page.waitForResponse(r -> r.url().contains("/relocations/creation-options"),
                () -> new RelocationPage(page).open());
        Allure.addAttachment("Owner-only creation options", ownerOptions.status() + " " + ownerOptions.text());
        RelocationPage relocationPage = openIssuerJournal();
        PlaywrightAssertions.assertThat(page.getByTestId("relocation-create-more")).isVisible();
        assertThat(relocationPage.isIssueToCrewButtonVisible())
                .as("Кнопка «Видати на екіпаж» має бути видимою")
                .isTrue();
        relocationPage.attachScreenshot("TC-UI-CREW-001 — journal with crew button");
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-CREW-002")
    @Story("Happy path crew issuance")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Плоска ієрархія: підрозділ → екіпаж → ресурс → submit → «В дорозі»; приймання через API (ADMIN) → «Видано» у відправника")
    public void testHappyPathCrewIssuance() {
        RelocationPage relocationPage = new RelocationPage(page);
        String marker = "TC-UI-CREW-002-" + System.currentTimeMillis();
        RelocationCreateOutputCrewPage crewForm = openIssuanceForm();

        crewForm.selectUnitByName(flatScenario.unit().getName())
                .selectCrewByName(flatScenario.crew().getName())
                .selectResourceByName(resourceName)
                .fillQuantity(String.valueOf((int) ISSUE_AMOUNT))
                .fillIssuer(ISSUER_NAME, ISSUER_RANK)
                .fillDescription(marker);

        assertThat(crewForm.isSubmitDisabled()).isFalse();
        crewForm.attachScreenshot("TC-UI-CREW-002 — crew form before submit");
        crewForm.submitAndWaitForJournal();

        String crewName = flatScenario.crew().getName();
        relocationPage.openInTransitTab();
        assertThat(relocationPage.isRowWithTextVisible(marker))
                .as("Після submit видача на CREW у вкладці «В дорозі»")
                .isTrue();
        relocationPage.attachScreenshot("TC-UI-CREW-002 — in transit after send");

        RelocationResponse inTransit = relocationFixture.findInTransitByDescription(
                UserRole.PRIMARY_LOCATION_OWNER, memberStorageId, marker);
        assertThat(inTransit).isNotNull();
        // Acceptance belongs to the receiving crew. The sender stays signed in for both UI checks.
        relocationFixture.resolve(
                UserRole.ADMIN, inTransit.getId(), flatScenario.crew().getId(), RelocationState.FINISHED);

        page.reload();
        relocationPage.waitForLoaded();
        relocationPage.openSentTab();

        PlaywrightAssertions.assertThat(page.getByTestId("relocation-row-" + inTransit.getId()))
                .containsText(resourceName);
        assertThat(relocationPage.getDisplayedJournalRows())
                .as("У «Видано» колонка «До» має містити назву екіпажу, не «_приховано_»")
                .anySatisfy(row -> {
                    assertThat(row.getRecipientName()).isEqualTo(crewName);
                    assertThat(row.getRecipientName()).isNotEqualTo("_приховано_");
                });
        relocationPage.attachScreenshot("TC-UI-CREW-002 — sent tab with crew name");
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-CREW-003")
    @Story("All locations guard")
    @Severity(SeverityLevel.NORMAL)
    @Description("«Всі локації» — кнопка «Видати на екіпаж» прихована")
    public void testIssueToCrewHiddenForAllLocations() {
        browserContext.clearCookies();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, memberStorageId);
        injectAllLocationsView(UserRole.PRIMARY_LOCATION_OWNER);

        RelocationPage relocationPage = new RelocationPage(page);
        page.navigate(ConfigProvider.getBaseUrl() + RelocationPage.PATH);
        relocationPage.waitForLoaded();

        assertThat(relocationPage.isIssueToCrewButtonVisible())
                .as("У режимі «Всі локації» кнопка не повинна відображатися")
                .isFalse();
        relocationPage.attachScreenshot("TC-UI-CREW-003 — all locations, no crew button");
    }

    @Test(priority = 40)
    @TestCaseId("TC-UI-CREW-005")
    @Story("Parent unit → crew cascade")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Обрати батьківський UNIT-A → екіпаж не порожній")
    public void testParentUnitPopulatesCrewCombobox() {
        RelocationCreateOutputCrewPage crewForm = openIssuanceForm();

        crewForm.selectUnitByName(hierarchyScenario.unit().getName());
        assertThat(crewForm.isCrewComboboxEmpty())
                .as("Після вибору батьківського підрозділу екіпаж не повинен бути порожнім")
                .isFalse();
        crewForm.attachScreenshot("TC-UI-CREW-005 — crew combobox populated");
    }

    @Test(priority = 45)
    @TestCaseId("TC-UI-CREW-026")
    @Story("Fly point in product list label")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Після вибору attached CREW заголовок показує «Список продукції — (точка вильоту - {назва})»")
    public void testProductListLabelShowsFlyPointForAttachedCrew() {
        RelocationCreateOutputCrewPage crewForm = openIssuanceForm()
                .selectUnitByName(attachedScenario.unit().getName())
                .selectCrewByName(attachedScenario.crew().getName());

        String expected = "Список продукції — (точка вильоту - "
                + attachedScenario.flyPoint().getName() + ")";
        crewForm.attachScreenshot("TC-UI-CREW-026 — attached crew fly point label");
        assertThat(crewForm.getProductListLabel())
                .as("Заголовок списку продукції для екіпажу з точкою вильоту")
                .isEqualTo(expected);
    }

    @Test(priority = 46)
    @TestCaseId("TC-UI-CREW-027")
    @Story("No fly point in product list label")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Після вибору unattached CREW заголовок показує «Список продукції — (точки вильоту немає)»")
    public void testProductListLabelShowsNoFlyPointForUnattachedCrew() {
        RelocationCreateOutputCrewPage crewForm = openIssuanceForm()
                .selectUnitByName(flatScenario.unit().getName())
                .selectCrewByName(flatScenario.crew().getName());

        crewForm.attachScreenshot("TC-UI-CREW-027 — unattached crew label");
        assertThat(crewForm.getProductListLabel())
                .as("Заголовок списку продукції для екіпажу без точки вильоту")
                .isEqualTo("Список продукції — (точки вильоту немає)");
    }

    @Test(priority = 47)
    @TestCaseId("TC-UI-CREW-028")
    @Story("Product list label follows crew selection")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Після зміни attached CREW на unattached заголовок оновлюється і не містить стару точку вильоту")
    public void testProductListLabelUpdatesWhenCrewChanges() {
        RelocationCreateOutputCrewPage crewForm = openIssuanceForm()
                .selectUnitByName(attachedScenario.unit().getName())
                .selectCrewByName(attachedScenario.crew().getName());

        assertThat(crewForm.getProductListLabel())
                .contains(attachedScenario.flyPoint().getName());

        crewForm.selectUnitByName(flatScenario.unit().getName())
                .selectCrewByName(flatScenario.crew().getName());

        crewForm.attachScreenshot("TC-UI-CREW-028 — label after crew change");
        assertThat(crewForm.getProductListLabel())
                .as("Після зміни екіпажу заголовок не повинен містити стару точку")
                .isEqualTo("Список продукції — (точки вильоту немає)")
                .doesNotContain(attachedScenario.flyPoint().getName());
    }

    @Test(priority = 49)
    @TestCaseId("TC-UI-CREW-029")
    @Story("Search fly points in crew issuance")
    @Severity(SeverityLevel.CRITICAL)
    @Description("У формі видачі пошук фільтрує дві створені точки вильоту. Очищення відновлює "
            + "обидва варіанти, знайдену точку можна обрати.")
    public void testFlyPointTextSearchInCrewIssuance() {
        StorageResponse otherPoint = storageFixture.createFlyPointStorage(
                attachedScenario.unit().getId(), "ui-crew-search-other-");
        String otherName = otherPoint.getName();

        // Serve the two test-owned points in the client-side search fixture.
        String units = """
                [{"id":%d,"name":"%s","kind":"LOCATION","children":[
                  {"id":%d,"name":"%s","kind":"FLY_POINT","children":[]},
                  {"id":%d,"name":"%s","kind":"FLY_POINT","children":[]}
                ]}]
                """.formatted(attachedScenario.unit().getId(), attachedScenario.unit().getName(),
                attachedScenario.flyPoint().getId(), attachedScenario.flyPoint().getName(),
                otherPoint.getId(), otherName);
        page.route("**/api/v1/storages/names/crew-units**", route -> route.fulfill(
                new Route.FulfillOptions().setContentType("application/json").setBody(units)));

        new RelocationCreateOutputCrewPage(page).open();
        Locator trigger = page.locator("form button[role='combobox']").first();
        trigger.click();
        Locator popup = page.locator("[data-radix-popper-content-wrapper]");
        Locator target = popup.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(attachedScenario.flyPoint().getName()).setExact(true));
        Locator other = popup.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(otherName).setExact(true));
        PlaywrightAssertions.assertThat(target).isVisible();
        PlaywrightAssertions.assertThat(other).isVisible();

        Locator search = popup.locator("[data-testid='hierarchical-storage-select-search']");
        PlaywrightAssertions.assertThat(search).hasCount(1);
        String name = attachedScenario.flyPoint().getName();
        String uniquePart = "ui-crew-label-fp-";
        search.fill(uniquePart);
        PlaywrightAssertions.assertThat(target).isVisible();
        PlaywrightAssertions.assertThat(other).isHidden();

        search.fill("no-such-fly-point-" + System.nanoTime());
        PlaywrightAssertions.assertThat(target).isHidden();
        PlaywrightAssertions.assertThat(other).isHidden();
        PlaywrightAssertions.assertThat(popup.getByText("Нічого не знайдено")).isVisible();

        search.clear();
        PlaywrightAssertions.assertThat(target).isVisible();
        PlaywrightAssertions.assertThat(other).isVisible();
        search.fill(uniquePart);
        target.click();
        PlaywrightAssertions.assertThat(trigger).containsText(name);
    }

    @Test(priority = 50)
    @TestCaseId("TC-UI-CREW-006")
    @Story("No CREWS membership")
    @Severity(SeverityLevel.NORMAL)
    @Description("Керівник створеної локації поза областю CREWS не бачить кнопку «Видати на екіпаж».")
    public void testIssueToCrewHiddenWithoutCrewsMembership() {
        long secondaryTestLocationId = ConfigProvider.getSecondaryTestLocationId();
        injectRoleSession(UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId);

        RelocationPage relocationPage = new RelocationPage(page).open();
        assertThat(relocationPage.isIssueToCrewButtonVisible()).isFalse();
        relocationPage.attachScreenshot("TC-UI-CREW-006 — location outside the CREWS region");
    }

    @Test(priority = 60)
    @TestCaseId("TC-UI-CREW-007")
    @Story("Stock validation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Кількість > stock → submit disabled; допустима кількість → submit enabled")
    public void testStockValidationBlocksExcessiveAmount() {
        RelocationCreateOutputCrewPage crewForm = openIssuanceForm();

        crewForm.selectUnitByName(flatScenario.unit().getName())
                .selectCrewByName(flatScenario.crew().getName())
                .selectResourceByName(resourceName)
                .fillIssuer(ISSUER_NAME, ISSUER_RANK);

        crewForm.fillQuantity("999999");
        assertThat(crewForm.isSubmitDisabled())
                .as("Перевищення stock має блокувати submit")
                .isTrue();
        crewForm.attachScreenshot("TC-UI-CREW-007 — excessive quantity blocked");

        crewForm.fillQuantity(String.valueOf((int) ISSUE_AMOUNT));
        assertThat(crewForm.isSubmitDisabled()).isFalse();
        crewForm.attachScreenshot("TC-UI-CREW-007 — valid quantity enabled");
    }

    @Test(priority = 70)
    @TestCaseId("TC-UI-CREW-009")
    @Story("Operation history «Видано»")
    @Severity(SeverityLevel.NORMAL)
    @Description("API setup createSend → UI /history картка «Видано» delta")
    public void testIssuedSummaryCardAfterCrewSend() {
        relocationFixture.seedCrewStock(
                UserRole.PRIMARY_LOCATION_OWNER,
                memberStorageId,
                flatScenario.crew().getId(),
                resourceId,
                ISSUE_AMOUNT);

        OperationHistoryPage historyPage = new OperationHistoryPage(page).open();
        assertThat(historyPage.isSummaryCardVisible("Видано")).isTrue();

        double amount = historyPage.getSummaryCardAmountForResource("Видано", resourceName);
        assertThat(amount).isGreaterThanOrEqualTo(ISSUE_AMOUNT - 0.01);
        historyPage.attachScreenshot("TC-UI-CREW-009 — issued summary card");
    }

    private RelocationPage openIssuerJournal() {
        page.context().clearCookies();
        injectSessionCookies(authService.getSessionForUser(issuer.username(), issuer.password()), sessionCookieDomain());
        injectWorkspaceView(issuer.username(), memberStorageId);
        return new RelocationPage(page).open();
    }

    private RelocationCreateOutputCrewPage openIssuanceForm() {
        return openIssuerJournal().clickIssueToCrew();
    }

    private void injectRoleSession(UserRole role, long selectedStorageId) {
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(role.getUsername(), role.getPassword());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(role, selectedStorageId);
    }
}
