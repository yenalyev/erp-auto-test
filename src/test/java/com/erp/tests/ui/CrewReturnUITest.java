package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.fixtures.TestArtifactRegistry;
import com.erp.models.query.RelocationJournalQuery;
import io.qameta.allure.Allure;
import org.assertj.core.api.SoftAssertions;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.CrewRegionFixture;
import com.erp.fixtures.CrewRegionFixture.CrewRegionScenario;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.RelocationCreateInputCrewPage;
import com.erp.pages.RelocationPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.RelocationStockAssertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.Set;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI happy path повернення залишків (CPMA-647): «Отримати з точки вильоту».
 */
@Slf4j
@Epic("Relocation")
@Feature("Crew Return UI")
public class CrewReturnUITest extends BaseUITest {

    private static final String RESOURCE_PREFIX = "ui-crew-ret-";
    private static final double ISSUE_AMOUNT = 12.0;
    private static final double RETURN_AMOUNT = 5.0;
    private static final UserRole STOCK_READER = UserRole.ADMIN;

    private CrewRegionFixture crewFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private UserFixture users;

    private CrewRegionScenario unattachedScenario;
    private CrewRegionScenario attachedScenario;
    private UserFixture.BusinessActor returnActor;
    private long memberStorageId;
    private Long resourceId;
    private String resourceName;
    private List<Long> baselineStorageIds = List.of();

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        baselineStorageIds = apiExecutor.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.STORAGE);
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        crewFixture = new CrewRegionFixture(testContext, apiExecutor, storageFixture, regionFixture);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);

        users = new UserFixture(testContext, apiExecutor);
        StorageResponse root = storageFixture.createRootStorage("ui-ret-root-");
        StorageResponse warehouse = storageFixture.createChildStorage(root.getId(), "ui-ret-warehouse-");
        StorageResponse supplier = storageFixture.createExternalChildStorage(root.getId(), "ui-ret-supplier-");
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();

        memberStorageId = warehouse.getId();
        unattachedScenario = crewFixture.prepareReturnScenario(warehouse, false, "ui-ret-u-");
        attachedScenario = crewFixture.prepareReturnScenario(warehouse, true, "ui-ret-a-");
        returnActor = users.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.UNIT_KOMIRNIK,
                List.of(warehouse, unattachedScenario.unit(), unattachedScenario.crew(),
                        attachedScenario.unit(), attachedScenario.flyPoint(), attachedScenario.crew()));

        ResourceResponse resource = resourceFixture.createUniqueResource(RESOURCE_PREFIX);
        resourceId = resource.getId();
        resourceName = resource.getName().trim();
        RelocationStockSeeder.receiveFromSupplier(apiExecutor, UserRole.ADMIN, supplier.getId(),
                memberStorageId, Map.of(resourceId, 100.0));
    }

    @AfterClass(alwaysRun = true)
    public void cleanupCrewReturnArtifacts() {
        if (users != null) users.deactivateTrackedUsers();
        List<Long> locationIds = apiExecutor.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.STORAGE)
                .stream().filter(id -> !baselineStorageIds.contains(id)).toList();
        List<Long> regionIds = apiExecutor.getArtifactRegistry().pendingIds(TestArtifactRegistry.Kind.REGION);
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
        SoftAssertions cleanup = new SoftAssertions();
        for (Long id : locationIds) {
            cleanup.assertThat(storageFixture.getById(UserRole.ADMIN, id).getActive())
                    .as("Cleanup GET storage %s active=false", id).isFalse();
        }
        for (Long id : regionIds) {
            var response = apiExecutor.execute(ApiEndpointDefinition.STORAGE_REGION_GET_BY_ID,
                    UserRole.ADMIN, null, id.toString());
            cleanup.assertThat(response.statusCode()).as("Cleanup GET deleted region %s", id).isIn(400, 404);
        }
        if (resourceId != null) {
            cleanup.assertThat(resourceFixture.deactivate(UserRole.ADMIN, resourceId).statusCode()).isEqualTo(200);
            cleanup.assertThat(resourceFixture.getById(UserRole.ADMIN, resourceId).getActive()).isFalse();
        }
        cleanup.assertAll();
    }

    @BeforeMethod(alwaysRun = true)
    public void prepareUiSession() {
        injectReturnSession();
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-CREW-RET-001")
    @Story("Receive from crew button")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Комірник на member storage з CREWS — кнопка «Отримати з точки вильоту» видима")
    public void receiveFromCrewButtonVisible() {
        RelocationPage relocationPage = new RelocationPage(page).open();
        assertThat(relocationPage.isReceiveFromCrewButtonVisible())
                .as("Кнопка «Отримати з точки вильоту» має бути видимою")
                .isTrue();
        relocationPage.attachScreenshot("TC-UI-CREW-RET-001 — journal CTA");
    }

    @Test(priority = 20)
    @TestCaseId("TC-UI-CREW-RET-002")
    @Story("Happy path unattached crew return")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            API: видача на unattached CREW FINISHED.
            UI: Отримати з точки вильоту → неприкріплені екіпажі → CREW → ресурс → кількість → Підтвердити.
            Очікування: вкладка «Отримано» + marker; CREW −N; warehouse +N.
            """)
    public void happyPathUnattachedCrewReturn() {
        String marker = "TC-UI-CREW-RET-002-" + System.currentTimeMillis();
        Long crewId = unattachedScenario.crew().getId();

        relocationFixture.createSendAndFinishBySender(
                UserRole.ADMIN, memberStorageId, crewId, resourceId, ISSUE_AMOUNT);
        injectReturnSession();

        ProductionStockAssertions.StockSnapshot beforeCrew = RelocationStockAssertions.capture(
                apiExecutor, crewId, STOCK_READER, Set.of(resourceId), "crew before UI return");
        ProductionStockAssertions.StockSnapshot beforeWarehouse = RelocationStockAssertions.capture(
                apiExecutor, memberStorageId, UserRole.ADMIN, Set.of(resourceId), "warehouse before UI return");
        ProductionStockAssertions.StockSnapshot beforeOtherSource = RelocationStockAssertions.capture(
                apiExecutor, attachedScenario.flyPoint().getId(), STOCK_READER, Set.of(resourceId),
                "independent fly point before unattached return");

        RelocationPage relocationPage = new RelocationPage(page).open();
        RelocationCreateInputCrewPage form = relocationPage.clickReceiveFromCrew();

        form.selectUnitByName("Не прив’язані до точки вильоту")
                .selectCrewByName(unattachedScenario.crew().getName())
                .selectResourceByName(resourceName)
                .fillQuantity(String.valueOf((int) RETURN_AMOUNT))
                .fillDescription(marker);

        assertThat(form.isSubmitDisabled()).isFalse();
        form.attachScreenshot("TC-UI-CREW-RET-002 — form before submit");
        form.submitAndWaitForJournal();
        Allure.step("GET: повернення збережене без готівкової оплати", () -> {
            var saved = relocationFixture.findHistoryByDescription(UserRole.ADMIN, memberStorageId,
                    RelocationJournalQuery.Perspective.RECEIVED, marker);
            assertThat(saved).isNotNull();
            assertThat(saved.getDescription()).isEqualTo(marker);
            assertThat(saved.getRecipient().getId()).isEqualTo(memberStorageId);
            assertThat(saved.getSender().getId()).isEqualTo(crewId);
            assertThat(saved.getIsPaidByCash()).isFalse();
            assertThat(saved.getItems()).anySatisfy(item -> {
                assertThat(item.getResource().getId()).isEqualTo(resourceId);
                assertThat(item.getAmount()).isEqualByComparingTo(java.math.BigDecimal.valueOf(RETURN_AMOUNT));
            });
        });

        relocationPage.openReceivedTab();
        assertThat(relocationPage.isRowWithTextVisible(marker))
                .as("Після повернення рядок з marker у вкладці «Отримано»")
                .isTrue();
        relocationPage.attachScreenshot("TC-UI-CREW-RET-002 — received tab");

        ProductionStockAssertions.StockSnapshot afterCrew = RelocationStockAssertions.capture(
                apiExecutor, crewId, STOCK_READER, Set.of(resourceId), "crew after UI return");
        ProductionStockAssertions.StockSnapshot afterWarehouse = RelocationStockAssertions.capture(
                apiExecutor, memberStorageId, UserRole.ADMIN, Set.of(resourceId), "warehouse after UI return");

        RelocationStockAssertions.assertDebitedFromSender(
                beforeCrew, afterCrew, crewId, resourceId, RETURN_AMOUNT,
                "UI unattached — списання з CREW");
        RelocationStockAssertions.assertCreditedToRecipient(
                beforeWarehouse, afterWarehouse, memberStorageId, resourceId, RETURN_AMOUNT,
                "UI unattached — зарахування на склад");
        RelocationStockAssertions.assertUnchanged(beforeOtherSource,
                RelocationStockAssertions.capture(apiExecutor, attachedScenario.flyPoint().getId(),
                        STOCK_READER, Set.of(resourceId), "independent fly point after unattached return"),
                attachedScenario.flyPoint().getId(), resourceId, "Сусіднє джерело не змінене");
    }

    @Test(priority = 30)
    @TestCaseId("TC-UI-CREW-RET-003")
    @Story("Happy path attached crew return via fly point")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            API: видача на attached CREW → stock на FLY_POINT.
            UI: «Отримати з точки вильоту» з вибором FLY_POINT як відправника.
            Очікування: «Отримано»; FLY_POINT −N; warehouse +N; CREW ≈ 0.
            """)
    public void happyPathAttachedCrewReturnDebitsFlyPoint() {
        String marker = "TC-UI-CREW-RET-003-" + System.currentTimeMillis();
        Long crewId = attachedScenario.crew().getId();
        Long flyPointId = attachedScenario.flyPoint().getId();

        relocationFixture.createSendAndFinishBySender(
                UserRole.ADMIN, memberStorageId, crewId, resourceId, ISSUE_AMOUNT);
        injectReturnSession();

        ProductionStockAssertions.StockSnapshot beforeFp = RelocationStockAssertions.capture(
                apiExecutor, flyPointId, STOCK_READER, Set.of(resourceId), "fp before UI return");
        ProductionStockAssertions.StockSnapshot beforeCrew = RelocationStockAssertions.capture(
                apiExecutor, crewId, STOCK_READER, Set.of(resourceId), "crew before UI return");
        ProductionStockAssertions.StockSnapshot beforeWarehouse = RelocationStockAssertions.capture(
                apiExecutor, memberStorageId, UserRole.ADMIN, Set.of(resourceId), "warehouse before UI return");

        assertThat(beforeFp.amountOf(resourceId))
                .as("після auto-forward stock на FLY_POINT")
                .isGreaterThanOrEqualTo(ISSUE_AMOUNT);
        assertThat(beforeCrew.amountOf(resourceId))
                .as("attached CREW ≈ 0 перед поверненням")
                .isLessThan(0.01);

        RelocationPage relocationPage = new RelocationPage(page).open();
        RelocationCreateInputCrewPage form = relocationPage.clickReceiveFromCrew();

        form.selectUnitByName(attachedScenario.flyPoint().getName())
                .selectResourceByName(resourceName)
                .fillQuantity(String.valueOf((int) RETURN_AMOUNT))
                .fillDescription(marker);

        assertThat(form.isSubmitDisabled()).isFalse();
        form.attachScreenshot("TC-UI-CREW-RET-003 — form before submit");
        form.submitAndWaitForJournal();
        Allure.step("GET: повернення збережене без готівкової оплати", () -> {
            var saved = relocationFixture.findHistoryByDescription(UserRole.ADMIN, memberStorageId,
                    RelocationJournalQuery.Perspective.RECEIVED, marker);
            assertThat(saved).isNotNull();
            assertThat(saved.getDescription()).isEqualTo(marker);
            assertThat(saved.getRecipient().getId()).isEqualTo(memberStorageId);
            assertThat(saved.getSender().getId()).isEqualTo(flyPointId);
            assertThat(saved.getIsPaidByCash()).isFalse();
            assertThat(saved.getItems()).anySatisfy(item -> {
                assertThat(item.getResource().getId()).isEqualTo(resourceId);
                assertThat(item.getAmount()).isEqualByComparingTo(java.math.BigDecimal.valueOf(RETURN_AMOUNT));
            });
        });

        relocationPage.openReceivedTab();
        assertThat(relocationPage.isRowWithTextVisible(marker))
                .as("Після повернення рядок з marker у вкладці «Отримано»")
                .isTrue();
        relocationPage.attachScreenshot("TC-UI-CREW-RET-003 — received tab");

        ProductionStockAssertions.StockSnapshot afterFp = RelocationStockAssertions.capture(
                apiExecutor, flyPointId, STOCK_READER, Set.of(resourceId), "fp after UI return");
        ProductionStockAssertions.StockSnapshot afterCrew = RelocationStockAssertions.capture(
                apiExecutor, crewId, STOCK_READER, Set.of(resourceId), "crew after UI return");
        ProductionStockAssertions.StockSnapshot afterWarehouse = RelocationStockAssertions.capture(
                apiExecutor, memberStorageId, UserRole.ADMIN, Set.of(resourceId), "warehouse after UI return");

        RelocationStockAssertions.assertDebitedFromSender(
                beforeFp, afterFp, flyPointId, resourceId, RETURN_AMOUNT,
                "UI attached — списання з FLY_POINT");
        RelocationStockAssertions.assertUnchanged(
                beforeCrew, afterCrew, crewId, resourceId,
                "UI attached — CREW знову ≈ 0");
        RelocationStockAssertions.assertCreditedToRecipient(
                beforeWarehouse, afterWarehouse, memberStorageId, resourceId, RETURN_AMOUNT,
                "UI attached — зарахування на склад");
    }

    @Test(priority = 40)
    @TestCaseId("TC-UI-CREW-RET-004")
    @Story("Search fly points in crew return")
    @Severity(SeverityLevel.CRITICAL)
    @Description("У формі отримання пошук фільтрує дві створені точки вильоту. Перевіряємо "
            + "порожній результат, очищення пошуку й вибір знайденої точки.")
    public void searchFlyPointByTextInCrewReturn() {
        StorageResponse otherPoint = storageFixture.createFlyPointStorage(
                attachedScenario.unit().getId(), "ui-ret-search-other-");
        String otherName = otherPoint.getName();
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

        new RelocationCreateInputCrewPage(page).open();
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
        String uniquePart = "ui-ret-a-fp-";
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
    @TestCaseId("TC-UI-CREW-RET-005")
    @Story("Форма без оплати готівкою")
    @Severity(SeverityLevel.NORMAL)
    @Description("AC-25: у порожній формі немає checkbox/label Оплата готівкою; desktop/mobile і reload. Відомий ризик: origin/develop досі рендерить control; assert очікує його відсутність.")
    public void cashPaymentAbsentOnEmptyForm() {
        SoftAssertions softly = new SoftAssertions();
        for (int width : List.of(1440, 390)) {
            page.setViewportSize(width, 900);
            RelocationCreateInputCrewPage form = new RelocationPage(page).open().clickReceiveFromCrew();
            assertThat(form.isSubmitDisabled()).as("Порожня форма не підтверджується").isTrue();
            assertCashPaymentAbsent(form, softly, "TC-UI-CREW-RET-005", width + " initial");
            page.reload();
            form.waitForLoaded();
            assertCashPaymentAbsent(form, softly, "TC-UI-CREW-RET-005", width + " reload");
        }
        softly.assertAll();
    }

    @Test(priority = 60)
    @TestCaseId("TC-UI-CREW-RET-006")
    @Story("Форма без оплати готівкою")
    @Severity(SeverityLevel.NORMAL)
    @Description("AC-25: після вибору неприкріпленого екіпажу, ресурсу, кількості й приміток немає checkbox/label Оплата готівкою на desktop/mobile. POST не виконується.")
    public void cashPaymentAbsentForUnattachedCrew() {
        assertCashPaymentAbsentOnFilledForm(false, "TC-UI-CREW-RET-006");
    }

    @Test(priority = 70)
    @TestCaseId("TC-UI-CREW-RET-007")
    @Story("Форма без оплати готівкою")
    @Severity(SeverityLevel.NORMAL)
    @Description("AC-25: після вибору точки вильоту, ресурсу, кількості й приміток немає checkbox/label Оплата готівкою на desktop/mobile. POST не виконується.")
    public void cashPaymentAbsentForFlyPoint() {
        assertCashPaymentAbsentOnFilledForm(true, "TC-UI-CREW-RET-007");
    }

    private void assertCashPaymentAbsentOnFilledForm(boolean attached, String testId) {
        CrewRegionScenario scenario = attached ? attachedScenario : unattachedScenario;
        relocationFixture.createSendAndFinishBySender(UserRole.ADMIN, memberStorageId,
                scenario.crew().getId(), resourceId, ISSUE_AMOUNT);
        SoftAssertions softly = new SoftAssertions();
        for (int width : List.of(1440, 390)) {
            page.setViewportSize(width, 900);
            RelocationCreateInputCrewPage form = new RelocationCreateInputCrewPage(page).open();
            if (attached) {
                form.selectUnitByName(scenario.flyPoint().getName());
            } else {
                form.selectUnitByName("Не прив’язані до точки вильоту")
                        .selectCrewByName(scenario.crew().getName());
            }
            form.selectResourceByName(resourceName).fillQuantity("1").fillDescription(testId);
            assertThat(form.isSubmitDisabled()).as("Валідна форма може бути підтверджена").isFalse();
            assertCashPaymentAbsent(form, softly, testId, width + " filled");
        }
        softly.assertAll();
    }

    private void assertCashPaymentAbsent(RelocationCreateInputCrewPage form, SoftAssertions softly,
                                         String testId, String state) {
        Allure.step("Перевірити відсутність Оплата готівкою: " + state, () -> {
            form.attachScreenshot(testId + " — " + state);
            softly.assertThat(form.cashPaymentCheckbox().count()).as(state + " checkbox absent from DOM").isZero();
            softly.assertThat(form.cashPaymentLabel().count()).as(state + " label absent from DOM").isZero();
        });
    }

    private void injectReturnSession() {
        Map<String, String> cookies = authService.getSessionForUser(returnActor.username(), returnActor.password());
        String domain = ConfigProvider.getBaseUrl().replaceFirst("https?://", "").split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(returnActor.username(), memberStorageId);
    }
}
