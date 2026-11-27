package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.IsolatedRestrictedOwnerScope;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.StorageRegionResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.RelocationCreateOutputPage;
import com.erp.pages.RelocationPage;
import com.erp.tests.functional.storage.StorageRegionsAllureDescriptions;
import io.qameta.allure.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI-перевірка dropdown «Кому відправляю»: список отримувачів має відповідати
 * {@code GET /storages/names?isActive=true} з урахуванням областей видимості поточного підрозділу.
 * <p>Дзеркало API-сценарію {@code TC-STR-REG-034}: member у кількох областях з однією спільною
 * локацією — локація з'являється в селекторі рівно один раз.
 */
@Epic("Relocation")
@Feature("Relocation UI")
@Story("Send form recipient selector")
public class RelocationSendRecipientUiTest extends BaseUITest {

    private static final String SCENARIO_PREFIX = "ui-rel-vis-";

    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private IsolatedRestrictedOwnerScope restrictedOwnerScope;

    private Long senderStorageId;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        restrictedOwnerScope = new IsolatedRestrictedOwnerScope(storageFixture, new UserFixture(testContext, apiExecutor),
                apiExecutor, getPlaywrightSessionProvider());
        senderStorageId = restrictedOwnerScope.acquire();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupRestrictedOwner() {
        if (restrictedOwnerScope != null) restrictedOwnerScope.release();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupVisibilityScenario() {
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @Test
    @TestCaseId("TC-UI-REL-010")
    @Severity(SeverityLevel.CRITICAL)
    @Description(StorageRegionsAllureDescriptions.TC_UI_REL_010)
    public void sendFormRecipientListMatchesVisibilityRegions() {
        VisibilityScenario scenario = prepareThreeRegionsSharedLocationScenario();
        injectRestrictedOwnerSession();

        List<StorageResponse> apiNames = Allure.step(
                "API: GET /storages/names?isActive=true як керівник створеної локації",
                () -> storageFixture.getNames(UserRole.SECONDARY_LOCATION_OWNER, true, null));

        Allure.step("Assert API: union областей видимості без дублікатів id", () -> {
            List<Long> ids = apiNames.stream().map(StorageResponse::getId).toList();
            assertThat(ids).contains(scenario.sharedLocation().getId());
            assertThat(ids.stream().filter(id -> id.equals(scenario.sharedLocation().getId())).count())
                    .as("Спільна локація з кількох областей — один запис у /names (TC-STR-REG-034)")
                    .isEqualTo(1);
            assertThat(new HashSet<>(ids))
                    .as("Жодного дубліката storage.id у /storages/names?isActive=true")
                    .hasSize(ids.size());
        });

        Set<String> expectedRecipientNames = expectedSendFormRecipientNames(apiNames, senderStorageId);
        assertThat(expectedRecipientNames)
                .as("Спільна локація видима керівнику створеної локації через області")
                .contains(scenario.sharedLocation().getName());

        RelocationCreateOutputPage sendForm = Allure.step(
                "UI: журнал → Видати → форма «Видача»",
                () -> new RelocationPage(page).open().clickSend());
        sendForm.attachScreenshot("TC-UI-REL-010 — send form");

        List<String> visibleOptions = Allure.step(
                "UI: опції dropdown «Кому відправляю»",
                () -> sendForm.openRecipientDropdown().collectRecipientOptionLabels());
        sendForm.attachScreenshot("TC-UI-REL-010 — dropdown open");

        Allure.step("Assert UI: видимі опції ⊆ дозволених з API (області видимості)", () -> {
            assertThat(visibleOptions).isNotEmpty();
            assertThat(new HashSet<>(visibleOptions))
                    .as("UI не дублює label серед видимих опцій")
                    .hasSize(visibleOptions.size());
            assertThat(visibleOptions)
                    .as("Кожна опція UI має бути з /storages/names після фільтра форми видачі")
                    .allMatch(expectedRecipientNames::contains);
        });

        Allure.step("Assert UI: спільна локація з 3 областей — рівно 1 раз у пошуку", () -> {
            List<String> sharedMatches = sendForm.searchAndCollectRecipientOptions(
                    scenario.sharedLocation().getName());
            sendForm.attachScreenshot("TC-UI-REL-010 — search shared location");

            assertThat(sharedMatches)
                    .as("Локація «%s» має з'явитись у dropdown рівно один раз",
                            scenario.sharedLocation().getName())
                    .containsExactly(scenario.sharedLocation().getName());
        });

        Allure.step("UI: обрати спільну локацію як отримувача", () -> {
            sendForm.selectRecipientByLabel(scenario.sharedLocation().getName());
            sendForm.attachScreenshot("TC-UI-REL-010 — recipient selected");
            assertThat(sendForm.getSelectedRecipientLabel())
                    .contains(scenario.sharedLocation().getName());
        });
    }

    private VisibilityScenario prepareThreeRegionsSharedLocationScenario() {
        StorageResponse sharedLocation = storageFixture.createUniqueStorage(SCENARIO_PREFIX + "loc-");
        StorageResponse recipient1 = storageFixture.createUniqueStorage(SCENARIO_PREFIX + "r1-");
        StorageResponse recipient2 = storageFixture.createUniqueStorage(SCENARIO_PREFIX + "r2-");
        StorageResponse recipient3 = storageFixture.createUniqueStorage(SCENARIO_PREFIX + "r3-");

        StorageRegionResponse region1 = regionFixture.createRegion(
                recipient1, StorageAccessMode.FULL_ACCESS, SCENARIO_PREFIX + "reg1-");
        StorageRegionResponse region2 = regionFixture.createRegion(
                recipient2, StorageAccessMode.FULL_ACCESS, SCENARIO_PREFIX + "reg2-");
        StorageRegionResponse region3 = regionFixture.createRegion(
                recipient3, StorageAccessMode.FULL_ACCESS, SCENARIO_PREFIX + "reg3-");

        regionFixture.addRegionLocations(region1.getId(), sharedLocation.getId());
        regionFixture.addRegionLocations(region2.getId(), sharedLocation.getId());
        regionFixture.addRegionLocations(region3.getId(), sharedLocation.getId());
        regionFixture.addRegionMembers(region1.getId(), senderStorageId);
        regionFixture.addRegionMembers(region2.getId(), senderStorageId);
        regionFixture.addRegionMembers(region3.getId(), senderStorageId);

        return new VisibilityScenario(sharedLocation);
    }

    /**
     * Фільтр як у {@code useRelocationCreateOutput.ts}: без поточного sender.
     * Дедуплікація за id — очікувана поведінка після union областей видимості.
     */
    private static Set<String> expectedSendFormRecipientNames(
            List<StorageResponse> apiNames, long senderStorageId) {
        Map<Long, String> uniqueById = new LinkedHashMap<>();
        for (StorageResponse storage : apiNames) {
            if (storage.getId() == null || storage.getId().equals(senderStorageId)) {
                continue;
            }
            uniqueById.putIfAbsent(storage.getId(), storage.getName());
        }
        return new HashSet<>(uniqueById.values());
    }

    private void injectRestrictedOwnerSession() {
        UserRole owner = UserRole.SECONDARY_LOCATION_OWNER;
        apiExecutor.evictSessionForRole(owner);
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(owner), sessionCookieDomain());
        injectWorkspaceView(owner, senderStorageId);
    }

    private record VisibilityScenario(StorageResponse sharedLocation) {
    }
}
