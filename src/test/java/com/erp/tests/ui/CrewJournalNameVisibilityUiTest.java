package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture;
import com.erp.fixtures.CrewRegionFixture.CrewRegionScenario;
import com.erp.fixtures.IsolatedRestrictedOwnerScope;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.RelocationPage;
import com.erp.tests.functional.storage.StorageRegionsAllureDescriptions;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

/**
 * UI: назви екіпажів у журналі «Видано»/«Отримано» завжди реальні,
 * навіть коли CREW поза областями видимості REGIONS-користувача
 * ({@code StorageNamingService} — CREW не маскується як {@code _приховано_}).
 */
@Epic("Relocation")
@Feature("Crew journal names")
@Story("Crew names regardless of visibility scope")
public class CrewJournalNameVisibilityUiTest extends BaseUITest {

    private static final String HIDDEN_NAME = "_приховано_";
    private static final String SCENARIO_PREFIX = "ui-crew-jn-";
    private static final String RESOURCE_PREFIX = "ui-crew-jn-res-";
    private static final double SEND_AMOUNT = 5.0;

    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private CrewRegionFixture crewFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private IsolatedRestrictedOwnerScope isolatedOwnerScope;

    private Long secondaryTestLocationId;
    private String secondaryTestLocationName;
    private Long resourceId;

    private CrewRegionScenario crewScenario;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        crewFixture = new CrewRegionFixture(testContext, apiExecutor, storageFixture, regionFixture);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);

        relocationFixture.prepareContext();
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();

        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX);
        resourceId = resource.getId();

        isolatedOwnerScope = new IsolatedRestrictedOwnerScope(
                storageFixture,
                new UserFixture(testContext, apiExecutor),
                apiExecutor,
                getPlaywrightSessionProvider());
        secondaryTestLocationId = isolatedOwnerScope.acquire();
        secondaryTestLocationName = storageFixture.getById(UserRole.ADMIN, secondaryTestLocationId).getName();
        regionFixture.purgeViewerVisibilityScope(UserRole.ADMIN, secondaryTestLocationId, storageFixture);
    }

    @AfterClass(alwaysRun = true)
    public void releaseIsolatedOwner() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
        if (isolatedOwnerScope != null) {
            isolatedOwnerScope.release();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupScenarioArtifacts() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
        crewScenario = null;
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-CREW-012")
    @Severity(SeverityLevel.CRITICAL)
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_012)
    public void sentTabShowsCrewNameOutsideVisibilityScope() {
        crewScenario = crewFixture.prepareSingleCrewScenario(SCENARIO_PREFIX + "sent-");
        String crewName = crewScenario.crew().getName();
        String marker = "TC-UI-CREW-012-" + System.currentTimeMillis();

        long relocationId = Allure.step("API: підготувати залишок на створеній локації поза областю та підтвердити видачу екіпажу відправником", () -> {
            RelocationStockSeeder.receiveFromSupplier(
                    apiExecutor, UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId, Map.of(resourceId, 50.0));
            RelocationResponse sent = relocationFixture.createSendWithDescription(
                    UserRole.ADMIN,
                    secondaryTestLocationId,
                    crewScenario.crew().getId(),
                    resourceId,
                    SEND_AMOUNT,
                    marker);
            assertThat(sent.getRecipient()).isNotNull();
            assertThat(sent.getRecipient().getId()).isEqualTo(crewScenario.crew().getId());
            assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);
            RelocationResponse finished = relocationFixture.resolve(
                    UserRole.ADMIN, sent.getId(), secondaryTestLocationId, RelocationState.FINISHED);
            assertThat(finished.getState()).isEqualTo(RelocationState.FINISHED);
            return finished.getId();
        });

        RelocationPage journal = Allure.step(
                "UI: журнал → «Видано»",
                () -> openJournalAsOwner2().openSentTab().waitForJournalDataSettled());

        var row = page.getByTestId("relocation-row-" + relocationId);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(row).isVisible();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(row).containsText(crewName);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(row).not().containsText(HIDDEN_NAME);

        journal.attachScreenshot("TC-UI-CREW-012 — Видано crew name");
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-CREW-013")
    @Severity(SeverityLevel.CRITICAL)
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_013)
    public void receivedTabShowsCrewNameOutsideVisibilityScope() {
        crewScenario = crewFixture.prepareSingleCrewScenario(SCENARIO_PREFIX + "recv-");
        String crewName = crewScenario.crew().getName();
        String marker = "TC-UI-CREW-013-" + System.currentTimeMillis();

        Allure.step("API: підготувати залишок на екіпажі та підтвердити переміщення до створеної локації", () -> {
            relocationFixture.ensureStock(crewScenario.memberStorageId(), resourceId, 100.0);
            relocationFixture.createSendAndFinishBySender(
                    UserRole.ADMIN,
                    crewScenario.memberStorageId(),
                    crewScenario.crew().getId(),
                    resourceId,
                    SEND_AMOUNT);

            RelocationResponse inTransit = relocationFixture.createSendWithDescription(
                    UserRole.ADMIN,
                    crewScenario.crew().getId(),
                    secondaryTestLocationId,
                    resourceId,
                    SEND_AMOUNT,
                    marker);
            relocationFixture.resolve(
                    UserRole.SECONDARY_LOCATION_OWNER, inTransit.getId(), secondaryTestLocationId, RelocationState.FINISHED, marker);
        });

        RelocationPage journal = Allure.step(
                "UI: журнал → «Отримано»",
                () -> openJournalAsOwner2().openReceivedTab().waitForJournalDataSettled());

        assertThat(journal.isRowWithTextVisible(marker))
                .as("Рядок з маркером «%s» має бути у «Отримано»", marker)
                .isTrue();
        assertThat(journal.isRowWithTextVisible(crewName))
                .as("Назва екіпажу видима у «Отримано»")
                .isTrue();

        assertThat(journal.getDisplayedJournalRows())
                .as("Колонка «Від»: реальна назва екіпажу поза областю видимості")
                .anySatisfy(row -> {
                    assertThat(row.getSenderName()).isEqualTo(crewName);
                    assertThat(row.getSenderName()).isNotEqualTo(HIDDEN_NAME);
                });

        journal.attachScreenshot("TC-UI-CREW-013 — Отримано crew name");
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-CREW-014")
    @Severity(SeverityLevel.NORMAL)
    @Description(StorageRegionsAllureDescriptions.TC_UI_CREW_014)
    public void receivedTabHidesNonCrewOutsiderName() {
        StorageResponse outsider = storageFixture.createUniqueStorage(SCENARIO_PREFIX + "out-");
        String marker = "TC-UI-CREW-014-" + System.currentTimeMillis();

        Long relocationId = Allure.step("API: підтвердити переміщення зі сторонньої локації до створеного отримувача", () -> {
            RelocationStockSeeder.receiveFromSupplier(
                    apiExecutor, UserRole.ADMIN, outsider.getId(), Map.of(resourceId, 50.0));
            RelocationResponse inTransit = relocationFixture.createSendWithDescription(
                    UserRole.ADMIN,
                    outsider.getId(),
                    secondaryTestLocationId,
                    resourceId,
                    SEND_AMOUNT,
                    marker);
            relocationFixture.resolve(
                    UserRole.SECONDARY_LOCATION_OWNER, inTransit.getId(), secondaryTestLocationId, RelocationState.FINISHED, marker);
            return inTransit.getId();
        });

        String apiSenderName = Allure.step("API: перевірити sender.name у журналі ізольованого отримувача", () -> {
            List<RelocationResponse> apiRows = relocationFixture.getJournalPage(
                    RelocationJournalQuery.receivedHistoryUi(secondaryTestLocationId)
                            .toBuilder()
                            .pageSize(50)
                            .build(),
                    UserRole.SECONDARY_LOCATION_OWNER);
            return apiRows.stream()
                    .filter(row -> relocationId.equals(row.getId())
                            && row.getDescription() != null && row.getDescription().contains(marker))
                    .findFirst()
                    .map(row -> row.getSender() != null ? row.getSender().getName() : "SENDER_NULL")
                    .orElse("ROW_MISSING");
        });
        Allure.parameter("apiSenderName", apiSenderName);
        Allure.parameter("outsiderName", outsider.getName());

        RelocationPage journal = Allure.step("UI: журнал → «Отримано»", () -> {
            RelocationPage journalPage = openJournalAsOwner2();
            Locator received = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Отримано").setExact(true));
            received.click();
            PlaywrightAssertions.assertThat(received).hasAttribute("aria-selected", "true");
            return journalPage;
        });
        Locator row = page.getByRole(AriaRole.TABPANEL).getByTestId("relocation-row-" + relocationId);
        PlaywrightAssertions.assertThat(row).isVisible();
        String visibleSenderName = senderField(row).innerText().trim();
        journal.attachScreenshot("TC-UI-CREW-014 — Отримано outsider");

        assertSoftly(softly -> {
            softly.assertThat(apiSenderName)
                    .as("API GET /relocations sender.name для non-CREW outsider поза REGIONS scope")
                    .isEqualTo(HIDDEN_NAME);
            softly.assertThat(visibleSenderName)
                    .as("Поле «Від» саме тестового переміщення %s", relocationId)
                    .isEqualTo(HIDDEN_NAME);
            softly.assertThat(row.innerText())
                    .as("Реальне ім'я outsider не показується в тестовому переміщенні %s", relocationId)
                    .doesNotContain(outsider.getName());
        });
    }

    private Locator senderField(Locator row) {
        Locator cardSender = row.locator("dt").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Від$")))
                .locator("xpath=following-sibling::dd[1]");
        if (cardSender.count() > 0) return cardSender;

        List<String> headers = row.locator("xpath=ancestor::table[1]").locator("thead th")
                .allInnerTexts().stream().map(String::trim).toList();
        int senderColumn = headers.indexOf("Від");
        if (senderColumn >= 0) return row.locator("td").nth(senderColumn);

        int routeColumn = headers.indexOf("Маршрут");
        assertThat(routeColumn).as("Заголовок «Від» або «Маршрут» у таблиці переміщень: %s", headers)
                .isGreaterThanOrEqualTo(0);
        return row.locator("td").nth(routeColumn).locator(":scope > div > div").first();
    }

    private RelocationPage openJournalAsOwner2() {
        injectOwner2Session(secondaryTestLocationId);
        RelocationPage journal = new RelocationPage(page).open();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        if (sidebar.isWorkspaceSelectorVisible()) {
            sidebar.selectWorkspaceByName(secondaryTestLocationName);
        }
        return journal;
    }

    private void injectOwner2Session(long selectedStorageId) {
        UserFixture.RestrictedOwnerUser owner = isolatedOwnerScope.boundOwner(UserRole.SECONDARY_LOCATION_OWNER);
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(owner.username(), owner.password());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(owner.username(), selectedStorageId);
    }
}
