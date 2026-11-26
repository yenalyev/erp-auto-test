package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.RelocationState;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.InvoiceFixture;
import com.erp.fixtures.IsolatedRestrictedOwnerScope;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.StorageRegionResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.RelocationPage;
import com.erp.test_context.ContextKey;
import com.erp.tests.functional.storage.StorageRegionsAllureDescriptions;
import com.erp.utils.helpers.UiDownloadAssertions;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI-перевірка завантаження накладних з журналу «Видати/Отримати» для підрозділу
 * з {@code accessMode=REGIONS}.
 *
 * <p>TC-UI-REL-011/013 — API ({@link com.erp.tests.functional.storage.RelocationInvoiceVisibilityTest}).
 * Для UI-сценаріїв створюємо підрозділ у режимі REGIONS та його керівника.
 */
@Slf4j
@Epic("Relocation")
@Feature("Relocation UI")
@Story("Invoice download in visibility regions")
public class RelocationInvoiceVisibilityUiTest extends BaseUITest {

    private static final String SCENARIO_PREFIX = "ui-inv-vis-";
    private static final double SEND_AMOUNT = 1.0;
    private static final int INVOICE_MAX_ATTEMPTS = 5;
    private static final int JOURNAL_ROW_MAX_ATTEMPTS = 5;

    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private RelocationFixture relocationFixture;
    private InvoiceFixture invoiceFixture;
    private IsolatedRestrictedOwnerScope restrictedOwnerScope;

    private Long secondaryTestLocationId;

    private Long scenarioSenderId;
    private Long scenarioRecipientId;
    private Long scenarioRelocationId;
    private String scenarioDescription;
    private boolean scenarioFinished;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        invoiceFixture = new InvoiceFixture(testContext, apiExecutor);
        relocationFixture.prepareContext();
        restrictedOwnerScope = new IsolatedRestrictedOwnerScope(storageFixture, new UserFixture(testContext, apiExecutor),
                apiExecutor, getPlaywrightSessionProvider());
        secondaryTestLocationId = restrictedOwnerScope.acquire();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupRestrictedOwner() {
        if (restrictedOwnerScope != null) restrictedOwnerScope.release();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupScenario() {
        cancelTrackedRelocationIfNeeded();
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
        resetScenarioState();
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-REL-014")
    @Severity(SeverityLevel.CRITICAL)
    @Description(StorageRegionsAllureDescriptions.TC_UI_REL_014)
    public void senderUnitCanDownloadInvoiceInTransitAndSentTabs() {
        InvoiceScenario scenario = prepareRegionsUnitSendScenario();

        injectRestrictedOwnerSession(secondaryTestLocationId);

        String invoiceNumber = Allure.step(
                "API: номер накладної після generateInvoice як керівник створеного підрозділу",
                () -> {
                    RelocationResponse inTransit = relocationFixture.waitForInTransitWithInvoiceNumberAttempts(
                            UserRole.SECONDARY_LOCATION_OWNER,
                            secondaryTestLocationId,
                            scenario.description(),
                            INVOICE_MAX_ATTEMPTS);
                    invoiceFixture.waitUntilExistsAttempts(
                            UserRole.SECONDARY_LOCATION_OWNER,
                            scenario.relocation().getId(),
                            secondaryTestLocationId,
                            INVOICE_MAX_ATTEMPTS);
                    assertThat(inTransit.getCanGenerateInvoice())
                            .as("canGenerateInvoice для UNIT sender")
                            .isTrue();
                    return inTransit.getInvoiceNumber();
                });

        RelocationPage journal = Allure.step(
                "UI: відкрити вкладку «В дорозі» у робочому просторі відправника",
                () -> new RelocationPage(page)
                        .open()
                        .openInTransitTab()
                        .waitForJournalDataSettled());

        assertUiInvoiceDownloadOnTab(
                journal,
                invoiceNumber,
                "В дорозі",
                "TC-UI-REL-014 — in transit");

        acceptRelocationAsRecipient(scenario, UserRole.ADMIN);

        Allure.step("API: переміщення в журналі «Видано» створеного підрозділу", () -> {
            RelocationResponse sentHistory = relocationFixture.waitForSentHistoryWithInvoiceNumberAttempts(
                    UserRole.SECONDARY_LOCATION_OWNER,
                    secondaryTestLocationId,
                    scenario.description(),
                    INVOICE_MAX_ATTEMPTS);
            assertThat(sentHistory.getState()).isEqualTo(RelocationState.FINISHED);
            assertThat(sentHistory.getInvoiceNumber()).isEqualTo(invoiceNumber);
            assertThat(sentHistory.getCanGenerateInvoice()).isTrue();
        });

        Allure.step("UI: перемкнути на вкладку «Видано»", () -> journal.openSentTab());

        assertUiInvoiceDownloadOnTab(
                journal,
                invoiceNumber,
                "Видано",
                "TC-UI-REL-014 — sent tab");
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-REL-012")
    @Severity(SeverityLevel.CRITICAL)
    @Description(StorageRegionsAllureDescriptions.TC_UI_REL_012)
    public void recipientCanDownloadInvoiceFromReceivedTab() {
        InvoiceScenario scenario = prepareRegionsReceiveScenario();

        relocationFixture.waitForInTransitWithInvoiceNumberAttempts(
                UserRole.SECONDARY_LOCATION_OWNER,
                scenario.recipientStorageId(),
                scenario.description(),
                INVOICE_MAX_ATTEMPTS);

        acceptRelocationAsRecipient(scenario, UserRole.SECONDARY_LOCATION_OWNER);

        RelocationResponse receivedHistory = Allure.step(
                "API: № накладної у журналі «Отримано» (scope отримувача)",
                () -> relocationFixture.waitForReceivedHistoryWithInvoiceNumberAttempts(
                        UserRole.SECONDARY_LOCATION_OWNER,
                        scenario.recipientStorageId(),
                        scenario.description(),
                        INVOICE_MAX_ATTEMPTS));

        assertThat(receivedHistory.getState()).isEqualTo(RelocationState.FINISHED);

        injectRestrictedOwnerSession(scenario.recipientStorageId());

        RelocationPage journal = Allure.step(
                "UI: журнал → вкладка «Отримано» (workspace = локація-отримувач)",
                () -> new RelocationPage(page).open().openReceivedTab().waitForJournalDataSettled());

        assertUiInvoiceDownloadOnTab(
                journal,
                receivedHistory.getInvoiceNumber(),
                "Отримано",
                "TC-UI-REL-012 — received tab");
    }

    /** Видача зі створеного підрозділу до створеного отримувача в області FULL_ACCESS. */
    private InvoiceScenario prepareRegionsUnitSendScenario() {
        StorageResponse regionAnchor = storageFixture.getById(UserRole.ADMIN, secondaryTestLocationId);
        StorageResponse recipientStorage = storageFixture.createUniqueStorage(SCENARIO_PREFIX + "to-");

        StorageRegionResponse region = regionFixture.createRegion(
                regionAnchor, StorageAccessMode.FULL_ACCESS, SCENARIO_PREFIX + "unit-");
        regionFixture.addRegionLocations(region.getId(), recipientStorage.getId());
        regionFixture.addRegionMembers(region.getId(), secondaryTestLocationId);
        apiExecutor.evictSessionForRole(UserRole.SECONDARY_LOCATION_OWNER);

        Long resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
        RelocationStockSeeder.receiveFromSupplier(
                apiExecutor, UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId, Map.of(resourceId, 50.0));

        scenarioDescription = SCENARIO_PREFIX + "unit-" + System.currentTimeMillis();
        scenarioSenderId = secondaryTestLocationId;
        scenarioRecipientId = recipientStorage.getId();
        scenarioFinished = false;

        RelocationResponse sent = relocationFixture.createSendWithInvoice(
                UserRole.SECONDARY_LOCATION_OWNER,
                secondaryTestLocationId,
                recipientStorage.getId(),
                resourceId,
                SEND_AMOUNT,
                scenarioDescription);
        scenarioRelocationId = sent.getId();

        return new InvoiceScenario(
                secondaryTestLocationId,
                recipientStorage,
                scenarioDescription,
                sent);
    }

    /** Видача з локації області до створеного підрозділу-отримувача в режимі REGIONS. */
    private InvoiceScenario prepareRegionsReceiveScenario() {
        StorageResponse recipientStorage = storageFixture.getById(UserRole.ADMIN, secondaryTestLocationId);
        StorageResponse senderInRegion = storageFixture.createUniqueStorage(SCENARIO_PREFIX + "from-");

        StorageRegionResponse region = regionFixture.createRegion(
                recipientStorage, StorageAccessMode.FULL_ACCESS, SCENARIO_PREFIX + "recv-reg-");
        regionFixture.addRegionLocations(region.getId(), senderInRegion.getId());
        regionFixture.addRegionMembers(region.getId(), secondaryTestLocationId);
        apiExecutor.evictSessionForRole(UserRole.SECONDARY_LOCATION_OWNER);

        Long resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
        RelocationStockSeeder.receiveFromSupplier(
                apiExecutor, UserRole.ADMIN, senderInRegion.getId(), Map.of(resourceId, 50.0));

        scenarioDescription = SCENARIO_PREFIX + "recv-" + System.currentTimeMillis();
        scenarioSenderId = senderInRegion.getId();
        scenarioRecipientId = secondaryTestLocationId;
        scenarioFinished = false;

        RelocationResponse sent = relocationFixture.createSendWithInvoice(
                UserRole.ADMIN,
                senderInRegion.getId(),
                secondaryTestLocationId,
                resourceId,
                SEND_AMOUNT,
                scenarioDescription);
        scenarioRelocationId = sent.getId();

        return new InvoiceScenario(
                senderInRegion.getId(),
                recipientStorage,
                scenarioDescription,
                sent);
    }

    private void acceptRelocationAsRecipient(InvoiceScenario scenario, UserRole role) {
        Allure.step("API: прийняття переміщення отримувачем (CREATED → FINISHED)", () -> {
            RelocationResponse accepted = relocationFixture.resolve(
                    role,
                    scenario.relocation().getId(),
                    scenario.recipientStorageId(),
                    RelocationState.FINISHED,
                    "TC-UI-REL invoice accept");
            assertThat(accepted.getState()).isEqualTo(RelocationState.FINISHED);
            scenarioFinished = true;
        });
    }

    private void assertUiInvoiceDownloadOnTab(
            RelocationPage journal,
            String invoiceNumber,
            String tabLabel,
            String screenshotPrefix) {
        Allure.step("UI («" + tabLabel + "»): рядок переміщення та посилання № " + invoiceNumber, () -> {
            awaitJournalRow(journal, invoiceNumber, tabLabel);
            assertThat(journal.isInvoiceLinkVisible(invoiceNumber))
                    .as("№ накладної «%s» — клікабельне посилання на вкладці «%s»", invoiceNumber, tabLabel)
                    .isTrue();
        });

        RelocationPage.InvoiceUiDownloadResult uiDownload = Allure.step(
                "UI («" + tabLabel + "»): клік по № накладної → Playwright download",
                () -> journal.clickInvoiceLinkAndWaitForDownload(invoiceNumber));
        journal.attachScreenshot(screenshotPrefix);

        Allure.step("UI («" + tabLabel + "»): assert файлу накладної", () -> {
            // Playwright suggestedFilename() often returns "download" for Cyrillic <a download> blob names.
            UiDownloadAssertions.assertNonEmptyOfficeOrPdf(
                    uiDownload.path(),
                    uiDownload.sizeBytes(),
                    "Файл накладної з UI (вкладка «" + tabLabel + "»)");
        });
    }

    private void awaitJournalRow(RelocationPage journal, String rowMarker, String tabLabel) {
        AssertionError last = null;
        for (int attempt = 1; attempt <= JOURNAL_ROW_MAX_ATTEMPTS; attempt++) {
            if (journal.isRowWithTextVisible(rowMarker)) {
                if (attempt > 1) {
                    journal.attachScreenshot("row found — «" + rowMarker + "» tab «" + tabLabel + "»");
                }
                return;
            }
            journal.attachScreenshot(
                    "await row attempt " + attempt + "/" + JOURNAL_ROW_MAX_ATTEMPTS
                            + " — marker «" + rowMarker + "» tab «" + tabLabel + "»");
            last = new AssertionError(
                    "Рядок «" + rowMarker + "» ще не видимий на вкладці «" + tabLabel + "» (спроба "
                            + attempt + "/" + JOURNAL_ROW_MAX_ATTEMPTS + ")");
            if (attempt < JOURNAL_ROW_MAX_ATTEMPTS) {
                page.reload();
                journal.waitForLoaded();
                reopenJournalTab(journal, tabLabel);
                page.waitForTimeout(2_000);
            }
        }
        journal.attachScreenshot("FAIL — row «" + rowMarker + "» not visible on tab «" + tabLabel + "»");
        throw last != null ? last : new AssertionError("Journal row not visible: " + rowMarker);
    }

    private void reopenJournalTab(RelocationPage journal, String tabLabel) {
        switch (tabLabel) {
            case "Видано" -> journal.openSentTab();
            case "Отримано" -> journal.openReceivedTab();
            default -> journal.openInTransitTab();
        }
    }

    private void cancelTrackedRelocationIfNeeded() {
        if (scenarioRelocationId == null || scenarioSenderId == null || scenarioFinished) {
            return;
        }
        try {
            relocationFixture.resolve(
                    UserRole.ADMIN,
                    scenarioRelocationId,
                    scenarioSenderId,
                    RelocationState.CANCELLED,
                    "invoice visibility UI cleanup");
        } catch (Exception e) {
            log.warn("Failed to cancel relocation {}: {}", scenarioRelocationId, e.getMessage());
        }
    }

    private void resetScenarioState() {
        scenarioSenderId = null;
        scenarioRecipientId = null;
        scenarioRelocationId = null;
        scenarioDescription = null;
        scenarioFinished = false;
    }

    private void injectRestrictedOwnerSession(long selectedStorageId) {
        UserRole owner = UserRole.SECONDARY_LOCATION_OWNER;
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(owner), sessionCookieDomain());
        injectWorkspaceView(owner, selectedStorageId);
    }

    private record InvoiceScenario(
            Long senderStorageId,
            StorageResponse recipientStorage,
            String description,
            RelocationResponse relocation) {

        Long recipientStorageId() {
            return recipientStorage.getId();
        }
    }
}

