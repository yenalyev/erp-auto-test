package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.enums.BusinessRole;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.models.request.InventoryRequest;
import com.erp.models.response.StorageItemResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AccessForbiddenPage;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.pages.InventoryEditPage;
import com.erp.pages.InventoryProcessesPage;
import com.erp.pages.OperationHistoryTabsPage;
import com.erp.pages.UnitManagementPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.InventoryStockUiVerification;
import com.erp.utils.helpers.PollUtils;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.erp.utils.helpers.XlsxContentAssertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.SkipException;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static com.erp.models.response.InventoryEventResponse.Type.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

@Slf4j
@Epic("Inventory")
@Feature("REQ-WMS Manual Coverage UI")
public class InventoryUiTest extends BaseUITest {

    private static final double BASE_RESOURCE_MINIMUM_STOCK = 50.0;

    private InventoryFixture inventoryFixture;
    private RelocationFixture relocationFixture;
    private ResourceFixture resourceFixture;
    private StorageFixture storageFixture;
    private UserFixture userFixture;
    private UserFixture.BusinessActor ownerActor;
    private long storageId;
    private Long resourceId;
    private String resourceName;
    private final List<Long> resourcesToCleanup = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        resourceFixture = new ResourceFixture(testContext, apiExecutor);
        storageFixture = new StorageFixture(testContext, apiExecutor);
        userFixture = new UserFixture(testContext, apiExecutor);
        StorageResponse storage = storageFixture.createChildStorage(
                ConfigProvider.getPrimaryTestLocationId(), "inv-ui-");
        storageId = storage.getId();
        resourceFixture.fetchSharedUnit(3);
        resourceFixture.fetchSharedResourceCategory();
        ResourceResponse resource = resourceFixture.createUniqueResource("inv-ui-base-");
        resourceId = resource.getId();
        ownerActor = userFixture.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(storage));
        apiExecutor.setSessionForRole(UserRole.PRIMARY_LOCATION_OWNER, ownerActor.username(), ownerActor.password());
        replenishBaseStockIfNeeded();

        StorageItemResponse item = inventoryFixture.requireItemForResourceWithRetry(
                storageId, resourceId, UserRole.ADMIN, 15_000);
        resourceId = item.getResource().getId();
        resourceName = item.getResource().getName().trim().replaceAll("\\s+", " ");
    }

    @BeforeMethod(alwaysRun = true)
    public void prepareUiSession() {
        if (resourceId == null || ownerActor == null) {
            throw new SkipException("Inventory UI class fixture setup did not complete");
        }
        resourcesToCleanup.clear();
        inventoryFixture.ensureClosed(storageId);
        replenishBaseStockIfNeeded();
        injectRoleSession(UserRole.ADMIN, storageId);
    }

    @AfterMethod(alwaysRun = true)
    public void teardownInventoryUi() {
        if (resourceId == null) {
            return;
        }
        cleanupTrackedStorageResources();
        inventoryFixture.ensureClosed(storageId);
        replenishBaseStockIfNeeded();
    }

    private void replenishBaseStockIfNeeded() {
        if (inventoryFixture.getResourceStock(storageId, resourceId, UserRole.ADMIN) < BASE_RESOURCE_MINIMUM_STOCK) {
            inventoryFixture.resetResourceStock(storageId, resourceId, BASE_RESOURCE_MINIMUM_STOCK, UserRole.ADMIN);
            PollUtils.waitUntilTrue(
                    () -> inventoryFixture.getResourceStock(storageId, resourceId, UserRole.ADMIN)
                            >= BASE_RESOURCE_MINIMUM_STOCK,
                    15_000,
                    "Baseline inventory stock on storage " + storageId);
        }
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInventoryClassArtifacts() {
        if (inventoryFixture != null && resourceId != null && storageId > 0) {
            try {
                inventoryFixture.removeResourceFromStorage(storageId, resourceId, UserRole.ADMIN);
            } catch (RuntimeException cleanupError) {
                log.warn("Inventory UI resource {} stock cleanup failed", resourceId, cleanupError);
            }
        }
        if (storageFixture != null) {
            storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
        }
        if (resourceFixture != null && resourceId != null) {
            try {
                var response = resourceFixture.deactivate(UserRole.ADMIN, resourceId);
                if (response.statusCode() < 200 || response.statusCode() >= 300) {
                    log.warn("Inventory UI resource {} cleanup returned HTTP {}: {}",
                            resourceId, response.statusCode(), response.asString());
                }
            } catch (RuntimeException cleanupError) {
                log.warn("Inventory UI resource {} cleanup failed", resourceId, cleanupError);
            }
        }
        if (apiExecutor != null) {
            apiExecutor.restoreDefaultSessionForRole(UserRole.PRIMARY_LOCATION_OWNER);
        }
        if (userFixture != null) {
            userFixture.deactivateTrackedUsers();
        }
    }

    private void trackStorageResourceForCleanup(Long addedResourceId) {
        if (addedResourceId != null
                && !addedResourceId.equals(resourceId)
                && !resourcesToCleanup.contains(addedResourceId)) {
            resourcesToCleanup.add(addedResourceId);
        }
    }

    private void cleanupTrackedStorageResources() {
        for (Long addedResourceId : resourcesToCleanup) {
            try {
                inventoryFixture.removeResourceFromStorage(storageId, addedResourceId, UserRole.ADMIN);
            } catch (Exception e) {
                log.warn("UI inventory cleanup failed for resource {}: {}", addedResourceId, e.getMessage());
            }
            try {
                var response = resourceFixture.deactivate(UserRole.ADMIN, addedResourceId);
                if (response.statusCode() < 200 || response.statusCode() >= 300) {
                    log.warn("UI inventory resource {} deactivation returned HTTP {}: {}",
                            addedResourceId, response.statusCode(), response.asString());
                }
            } catch (RuntimeException e) {
                log.warn("UI inventory resource {} deactivation failed", addedResourceId, e);
            }
        }
        resourcesToCleanup.clear();
    }

    // --- Inventory request workflow ---

    @Test(priority = 10)
    @TestCaseId("TC-INV-PROC-UI-001")
    @Story("Owner requests inventory with a mandatory reason")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Керівник локації відкриває «Залишки», створює запит і обов'язково вказує причину.
            Після submit кнопка показує, що запит розглядається.
            """)
    public void ownerRequestsInventoryWithReasonUi() {
        Allure.parameter("storageId", storageId);
        Allure.parameter("role", UserRole.PRIMARY_LOCATION_OWNER.name());
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
        page = browserContext.newPage();

        UnitManagementPage stock = Allure.step("Відкрити «Залишки» керівником локації", () -> {
            UnitManagementPage pageObj = new UnitManagementPage(page).openForStorage(storageId);
            pageObj.attachScreenshot("TC-INV-PROC-UI-001 — stock page initial");
            return pageObj;
        });

        Allure.step("Перевірити mandatory reason і надіслати запит", () -> {
            assertThat(stock.isInventoryRequestButtonVisible()).isTrue();
            stock.openInventoryRequestDialog();
            stock.fillInventoryRequestComment("Розбіжність фактичного залишку");
            assertThat(stock.isInventoryRequestSubmitEnabled())
                    .as("Submit без причини має бути disabled")
                    .isFalse();
            stock.selectInventoryRequestReason("PARTIAL_RECOUNT");
            stock.fillInventoryRequestComment("   ");
            assertThat(stock.isInventoryRequestSubmitEnabled())
                    .as("UI не надсилає коментар з одних пробілів")
                    .isFalse();
            stock.submitInventoryRequest("Розбіжність фактичного залишку");
            assertThat(stock.isInventoryRequestPendingVisible()).isTrue();
            assertThat(inventoryFixture.getInventoryState(storageId, UserRole.PRIMARY_LOCATION_OWNER).getState())
                    .isEqualTo("REQUESTED");
            stock.attachScreenshot("TC-INV-PROC-UI-001 — request pending");
        });
    }

    @Test(priority = 11)
    @TestCaseId("TC-INV-PROC-UI-009")
    @Story("Admin cannot submit an inventory request without a reason")
    @Severity(SeverityLevel.CRITICAL)
    public void adminCannotRequestInventoryWithoutReasonUi() {
        UnitManagementPage stock = new UnitManagementPage(page).openForStorage(storageId);
        stock.openInventoryRequestDialog();

        assertThat(stock.isInventoryRequestSubmitEnabled()).isFalse();
        stock.fillInventoryRequestComment("   ");
        assertThat(stock.isInventoryRequestSubmitEnabled()).isFalse();
        assertThat(inventoryFixture.getInventoryState(storageId, UserRole.ADMIN).getState())
                .isNotEqualTo("REQUESTED");
    }

    @Test(priority = 20)
    @TestCaseId({"TC-INV-PROC-UI-002", "TC-WMS-003-001"})
    @Story("Admin approves request from inventory sidebar page")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Запит owner відображається адміністратору на сторінці «Інвентаризація».
            Адміністратор дозволяє проведення, після чого стан локації OPEN.
            """)
    public void adminApprovesInventoryRequestUi() {
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                storageId, UserRole.PRIMARY_LOCATION_OWNER, "Планова звірка через UI");
        Allure.parameter("storageId", storageId);

        InventoryProcessesPage processes = Allure.step("Відкрити вкладку запитів", () -> {
            InventoryProcessesPage pageObj = new InventoryProcessesPage(page).open();
            assertThat(pageObj.isRequestRowVisible(requested.getId())).isTrue();
            pageObj.attachScreenshot("TC-INV-PROC-UI-002 — request row");
            return pageObj;
        });

        Allure.step("Погодити запит", () -> {
            processes.approve(requested.getId(), "Погоджено через UI");
            assertThat(inventoryFixture.getInventoryState(storageId, UserRole.ADMIN).getState())
                    .isEqualTo("OPEN");
            processes.attachScreenshot("TC-INV-PROC-UI-002 — request approved");
        });
    }

    @Test(priority = 21)
    @TestCaseId("TC-INV-PROC-UI-005")
    @Story("Admin sees request details in the current inventory tabs")
    @Severity(SeverityLevel.CRITICAL)
    public void adminInventoryRequestPageShowsRequiredDetailsUi() {
        String reason = "Контроль залишків після зміни";
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                storageId, UserRole.PRIMARY_LOCATION_OWNER, reason);
        String locationName = storageFixture.getById(UserRole.ADMIN, storageId).getName();

        InventoryProcessesPage processes = new InventoryProcessesPage(page).open();
        String row = processes.processRowText(requested.getId());
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(page.locator("a[href='/inventory-processes']").count())
                .as("У сайдбарі адміністратора є вкладка «Інвентаризація»")
                .isPositive();
        softly.assertThat(processes.requestedTabText()).isEqualTo("Запити");
        softly.assertThat(processes.openTabText()).isEqualTo("Відкриті");
        softly.assertThat(processes.closedTabText()).isEqualTo("Закриті");
        softly.assertThat(row).contains(reason, requested.getRequestedBy(), locationName);
        softly.assertThat(row).containsPattern("\\d{2}\\.\\d{2}\\.\\d{4}");
        processes.expectRequestedActions(requested.getId());
        processes.attachScreenshot("TC-INV-PROC-UI-005 — admin request and tabs");
        softly.assertAll();
    }

    @DataProvider(name = "closedHistoryComments")
    public Object[][] closedHistoryComments() {
        return new Object[][] {
                {"Звірено залишки\nДругий рядок: <b>текст</b> & 'лапки'"},
                {"я".repeat(1000)},
                {""}
        };
    }

    @Test(priority = 22, dataProvider = "closedHistoryComments")
    @TestCaseId({"TC-INV-PROC-UI-006", "TC-INV-CLOSED-UI-001"})
    @Story("Completed inventory shows changed resource and delta in closed history")
    @Severity(SeverityLevel.CRITICAL)
    public void adminCompletedInventoryHistoryShowsResultUi(String comment) {
        page.setViewportSize(2048, 1080);
        String reason = "Звірка фактичного залишку";
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                storageId, UserRole.PRIMARY_LOCATION_OWNER, reason);
        String locationName = storageFixture.getById(UserRole.ADMIN, storageId).getName();
        InventoryProcessResponse opened = inventoryFixture.approveInventory(
                storageId, UserRole.ADMIN, "Дозволено");
        double before = inventoryFixture.getResourceStock(storageId, resourceId, UserRole.ADMIN);
        double after = before + 3.0;
        UnitManagementPage stock = new UnitManagementPage(page).openForStorage(storageId);
        String returnUrl = page.url();
        stock.clickConductInventory();
        InventoryEditPage form = new InventoryEditPage(page).waitForLoaded();
        form.updateAmountForResource(resourceName, String.valueOf((int) after)).fillComment(comment);
        form.attachScreenshot("TC-INV-CLOSED-UI-001 — completion comment before save");
        form.saveChanges();
        page.waitForURL(url -> url.equals(returnUrl));

        InventoryProcessesPage processes = new InventoryProcessesPage(page).open().showClosed();
        String row = processes.processRowText(requested.getId());
        assertThat(row).contains(requested.getRequestedBy(), locationName);
        processes.expectRequestComment(requested.getId(), reason);
        assertThat(processes.resolutionCellText(requested.getId())).contains(opened.getResolutionBy());
        assertThat(processes.compactHistory(requested.getId()).innerText()).contains("Дозволено");
        if (!comment.isEmpty()) assertThat(processes.compactHistory(requested.getId()).innerText()).contains(comment);
        String expectedCell = UserRole.ADMIN.getUsername();
        assertThat(processes.completionCellText(requested.getId())).isEqualTo(expectedCell);
        assertThat(processes.completionCellText(requested.getId())).doesNotContain(reason, "Дозволено");
        InventoryProcessResponse completed = inventoryFixture.requireInventoryProcess(requested.getId(), UserRole.ADMIN);
        assertThat(completed.lastEvent(COMPLETED).comment()).isEqualTo(comment.isEmpty() ? null : comment);
        assertThat(completed.getCompletedBy()).isEqualTo(UserRole.ADMIN.getUsername());
        assertThat(java.util.regex.Pattern.compile("\\d{2}\\.\\d{2}\\.\\d{4}")
                .matcher(row).results().count()).isGreaterThanOrEqualTo(2);
        assertThat(processes.resultCellText(requested.getId()))
                .contains(resourceName, "+3");
        processes.attachScreenshot("TC-INV-PROC-UI-006 — inline delta");
        page.reload();
        processes.waitForLoaded().showClosed();
        assertThat(processes.completionCellText(requested.getId())).isEqualTo(expectedCell);
        assertThat(processes.resultCellText(requested.getId())).contains(resourceName, "+3");
    }

    @Test(priority = 23)
    @TestCaseId("TC-INV-PROC-UI-008")
    @Story("Admin can open a request without a decision comment")
    @Severity(SeverityLevel.NORMAL)
    public void adminOpensInventoryWithoutDecisionCommentUi() {
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                storageId, UserRole.PRIMARY_LOCATION_OWNER, "Звірка без коментаря рішення");

        new InventoryProcessesPage(page).open().approve(requested.getId(), "");

        InventoryProcessResponse opened = inventoryFixture.requireInventoryProcess(
                requested.getId(), UserRole.ADMIN);
        assertThat(opened.getState()).isEqualTo("OPEN");
        assertThat(opened.lastEvent(OPENED).comment()).isNull();
    }

    @Test(priority = 30)
    @TestCaseId("TC-INV-PROC-UI-003")
    @Story("Rejected request shows a hint and allows a new request")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після відхилення owner бачить звичайну кнопку нового запиту й жовту підказку.
            Наведення на підказку показує пояснення адміністратора; новий запит можна надіслати.
            """)
    public void ownerSeesRejectedInventoryRequestUi() {
        inventoryFixture.requestInventory(storageId, UserRole.PRIMARY_LOCATION_OWNER, "Позапланова звірка");
        inventoryFixture.rejectInventory(storageId, UserRole.ADMIN, "Перевірку відкладено");

        UnitManagementPage stock = Allure.step("Відкрити «Залишки» після відхилення", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page);
            var response = page.waitForResponse(reply -> "GET".equals(reply.request().method())
                            && URI.create(reply.url()).getPath().endsWith("/storages/" + storageId + "/inventory/state"),
                    () -> pageObj.openForStorage(storageId));
            assertThat(response.status()).as("Inventory state for location %s", storageId).isEqualTo(200);
            pageObj.waitForInventoryTableSettled().expectRejectedInventoryRequest();
            pageObj.attachScreenshot("TC-INV-PROC-UI-003 — rejected request");
            return pageObj;
        });

        assertThat(stock.rejectedInventoryHintText()).contains("Перевірку відкладено");
        stock.openInventoryRequestDialog().selectInventoryRequestReason("PARTIAL_RECOUNT")
                .submitInventoryRequest("Повторна звірка");
        assertThat(inventoryFixture.getInventoryState(storageId, UserRole.PRIMARY_LOCATION_OWNER).getState())
                .isEqualTo("REQUESTED");
    }

    @Test(priority = 31)
    @TestCaseId("TC-INV-PROC-UI-007")
    @Story("Rejected request remains visible in the closed admin tab")
    @Severity(SeverityLevel.NORMAL)
    public void adminClosedInventoryTabIncludesRejectedRequestUi() {
        page.setViewportSize(2048, 1080);
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                storageId, UserRole.PRIMARY_LOCATION_OWNER, "Звірка для відхилення");
        inventoryFixture.rejectInventory(storageId, UserRole.ADMIN, "Проведення відкладено");

        InventoryProcessesPage processes = new InventoryProcessesPage(page).open().showClosed();
        assertThat(processes.processRowText(requested.getId())).contains("Відхилена");
        processes.expectRequestComment(requested.getId(), "Звірка для відхилення");
        assertThat(processes.compactHistory(requested.getId()).innerText()).contains("Проведення відкладено");
        assertThat(processes.completionCellText(requested.getId())).isEqualTo("—");
        processes.attachScreenshot("TC-INV-PROC-UI-007 — rejected process has no completion comment");
    }

    @Test(priority = 32)
    @TestCaseId("TC-INV-CLOSED-UI-002")
    @Story("Manual closure has no completion author or comment")
    @Severity(SeverityLevel.NORMAL)
    public void manuallyClosedInventoryHasNoCompletionCommentUi() {
        page.setViewportSize(2048, 1080);
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                storageId, UserRole.PRIMARY_LOCATION_OWNER, "Ручне закриття без проведення");
        inventoryFixture.approveInventory(storageId, UserRole.ADMIN, "Погоджено без проведення");
        inventoryFixture.closeSession(storageId);
        InventoryProcessesPage processes = new InventoryProcessesPage(page).open().showClosed();
        assertThat(processes.processRowText(requested.getId())).contains("Закрита");
        assertThat(processes.completionCellText(requested.getId())).isEqualTo("—");
        processes.expectRequestComment(requested.getId(), "Ручне закриття без проведення");
        processes.attachScreenshot("TC-INV-CLOSED-UI-002 — manually closed process");
    }

    @Test(priority = 40)
    @TestCaseId({"TC-INV-PROC-UI-004", "TC-WMS-003-004"})
    @Story("All locations mode does not allow inventory request")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Admin обирає «Всі локації» і відкриває «Залишки».
            Очікується: запит можна створити лише для конкретної локації.
            """)
    public void allLocationsDisablesSessionButtonUi() {
        Allure.step("Відкрити агрегований перегляд «Всі локації»", () -> {
            injectAllLocationsSession(UserRole.ADMIN);
            page = browserContext.newPage();
            UnitManagementPage stock = new UnitManagementPage(page).openForAllLocations().waitForLoaded();
            assertThat(stock.isInventoryRequestButtonVisible())
                    .as("Запит потребує конкретної локації")
                    .isFalse();
            stock.attachScreenshot("TC-INV-PROC-UI-004 — all locations");
        });
    }

    @Test(priority = 50)
    @TestCaseId("TC-WMS-003-005")
    @Story("Owner conduct button active when session open")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після відкриття сесії адміністратором керівник створеної локації бачить активну кнопку «Інвентаризація»
            і може перейти на форму проведення.
            """)
    public void ownerConductButtonActiveUi() {
        inventoryFixture.openSession(storageId);

        UnitManagementPage stock = Allure.step("Керівник створеної локації відкриває «Залишки»", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            return new UnitManagementPage(page).openForStorage(storageId);
        });

        Allure.step("Перевірити активну кнопку проведення та перехід на форму", () -> {
            stock.waitForConductButtonEnabled();
            assertThat(stock.isConductInventoryButtonEnabled()).isTrue();
            String buttonText = stock.conductInventoryButtonText();
            stock.attachScreenshot("TC-WMS-003-005 — conduct button enabled");
            stock.clickConductInventory();
            new InventoryEditPage(page).waitForLoaded();
            new InventoryEditPage(page).attachScreenshot("TC-WMS-003-005 — inventory form");
            assertThat(buttonText).isEqualTo("Інвентаризація");
        });
    }

    // --- REQ-WMS-003 conduct ---

    @Test(priority = 60)
    @TestCaseId("TC-WMS-003-006")
    @Story("Owner updates amount UI")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Owner проводить інвентаризацію: змінює кількість ресурсу на формі та зберігає.
            Очікується: нова кількість відображається в таблиці «Залишки».
            """)
    public void ownerUpdatesAmountUi() {
        inventoryFixture.openSession(storageId);
        double before = inventoryFixture.getResourceStock(storageId, resourceId, UserRole.PRIMARY_LOCATION_OWNER);
        double target = before + 5.0;
        Allure.parameter("resourceName", resourceName);
        Allure.parameter("targetAmount", target);

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
        page = browserContext.newPage();

        Allure.step("Відкрити форму проведення інвентаризації", () -> {
            new UnitManagementPage(page).openForStorage(storageId).clickConductInventory();
            new InventoryEditPage(page).waitForLoaded()
                    .attachScreenshot("TC-WMS-003-006 — form before save");
        });

        UnitManagementPage stockAfterSave = Allure.step("Змінити кількість і зберегти", () -> {
            new InventoryEditPage(page)
                    .updateAmountForResource(resourceName, String.valueOf((int) target))
                    .save();
            UnitManagementPage stock = new UnitManagementPage(page).waitForLoaded();
            stock.attachScreenshot("TC-WMS-003-006 — stock after save");
            return stock;
        });

        InventoryStockUiVerification.assertResourceAmountOnPage(
                stockAfterSave, resourceName, target,
                "Перевірити кількість у таблиці «Залишки»");
    }

    @Test(priority = 70)
    @TestCaseId("TC-WMS-003-007")
    @Story("Admin updates amount UI")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin проводить інвентаризацію: зменшує кількість ресурсу на формі та зберігає.
            Очікується: нова кількість відображається в таблиці «Залишки».
            """)
    public void adminUpdatesAmountUi() {
        inventoryFixture.openSession(storageId);
        double before = inventoryFixture.getResourceStock(storageId, resourceId, UserRole.ADMIN);
        double target = Math.max(1, before - 2);
        Allure.parameter("resourceName", resourceName);
        Allure.parameter("targetAmount", target);

        Allure.step("Відкрити форму проведення інвентаризації", () -> {
            new UnitManagementPage(page).openForStorage(storageId).clickConductInventory();
            new InventoryEditPage(page).waitForLoaded()
                    .attachScreenshot("TC-WMS-003-007 — form before save");
        });

        UnitManagementPage stockAfterSave = Allure.step("Зменшити кількість і зберегти", () -> {
            new InventoryEditPage(page)
                    .updateAmountForResource(resourceName, String.valueOf((int) target))
                    .save();
            UnitManagementPage stock = new UnitManagementPage(page).waitForLoaded();
            stock.attachScreenshot("TC-WMS-003-007 — stock after save");
            return stock;
        });

        InventoryStockUiVerification.assertResourceAmountOnPage(
                stockAfterSave, resourceName, target,
                "Перевірити кількість у таблиці «Залишки»");
    }

    @Test(priority = 80)
    @TestCaseId("TC-WMS-003-008")
    @Story("Conduct blocked when session closed UI")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            При закритій сесії кнопка «Інвентаризація» недоступна;
            прямий перехід на форму не дозволяє зберегти зміни.
            """)
    public void conductBlockedWhenClosedUi() {
        injectRoleSession(UserRole.ADMIN, storageId);
        page = browserContext.newPage();

        Allure.step("Переконатися, що проведення недоступне з «Залишків»", () -> {
            UnitManagementPage stock = new UnitManagementPage(page).openForStorage(storageId);
            assertThat(stock.isConductInventoryButtonEnabled()).isFalse();
            stock.attachScreenshot("TC-WMS-003-008 — conduct disabled");
        });

        List<StorageItemResponse> before = inventoryFixture.listItems(storageId, UserRole.ADMIN);
        Allure.step("Спроба зберегти зміни на формі при закритій сесії", () -> {
            InventoryEditPage edit = new InventoryEditPage(page).open(storageId);
            edit.updateAmountForResource(resourceName, "99");
            assertThat(edit.saveChangesRaw().status()).as("Closed process must reject inventory PUT").isEqualTo(403);
            edit.waitForSaveError();
            edit.attachScreenshot("TC-WMS-003-008 — save rejected with visible error");
        });
        assertThat(inventoryFixture.listItems(storageId, UserRole.ADMIN))
                .as("Rejected UI save must leave all stock unchanged")
                .usingRecursiveComparison().isEqualTo(before);
    }

    @Test(priority = 90)
    @TestCaseId("TC-WMS-003-009")
    @Story("Add new resource UI")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin додає на склад ресурс, якого раніше не було, через форму інвентаризації
            (autocomplete «Оберіть ресурс»). Ресурси, що вже є на формі/складі, не показуються
            в autocomplete. Очікується: 5 од. у таблиці «Залишки».
            """)
    public void addNewResourceUi() {
        inventoryFixture.openSession(storageId);
        ResourceResponse newRes = inventoryFixture.createUniqueCatalogResourceAbsentFromStorage(
                storageId, UserRole.ADMIN, "InvUI_");
        trackStorageResourceForCleanup(newRes.getId());
        String newResourceName = newRes.getName().trim().replaceAll("\\s+", " ");
        Allure.parameter("newResourceName", newResourceName);
        Allure.parameter("existingResourceName", resourceName);

        Allure.step("Переконатися, що ресурсу ще немає у таблиці «Залишки»", () -> {
            UnitManagementPage stock = new UnitManagementPage(page).openForStorage(storageId).waitForLoaded();
            stock.search(newResourceName);
            assertThat(stock.isResourceVisibleInTable(newResourceName))
                    .as("Новий ресурс не повинен бути в таблиці до проведення інвентаризації")
                    .isFalse();
            stock.attachScreenshot("TC-WMS-003-009 — resource absent before add");
        });

        Allure.step("Відкрити форму та додати новий ресурс через UI", () -> {
            new UnitManagementPage(page).clickConductInventory();
            InventoryEditPage edit = new InventoryEditPage(page).waitForLoaded();
            edit.attachScreenshot("TC-WMS-003-009 — form before add");

            assertThat(edit.isAddResourceOptionVisible(resourceName))
                    .as("Ресурс, який уже є на складі, не повинен з'являтися в autocomplete «Оберіть ресурс»")
                    .isFalse();
            edit.closeAddResourceAutocomplete();

            assertThat(edit.isAddResourceOptionVisible(newResourceName))
                    .as("Новий ресурс має бути доступний у autocomplete")
                    .isTrue();
            edit.closeAddResourceAutocomplete();

            edit.addResource(newResourceName, "5");
            edit.attachScreenshot("TC-WMS-003-009 — form after add");
            assertThat(edit.isResourceListed(newResourceName))
                    .as("Ресурс має з'явитися на формі інвентаризації після «Додати»")
                    .isTrue();
            assertThat(edit.getResourceAmountInputValue(newResourceName))
                    .as("Кількість на формі має бути 5")
                    .isEqualTo("5");
            edit.save();
        });

        Allure.step("Перевірити новий ресурс у таблиці «Залишки»", () -> {
            UnitManagementPage stock = new UnitManagementPage(page)
                    .waitForLoaded()
                    .refreshInventoryTable();
            InventoryStockUiVerification.assertResourceAmountOnPage(
                    stock, newResourceName, 5.0,
                    "Новий ресурс має з'явитися в таблиці з кількістю 5 од.");
            stock.attachScreenshot("TC-WMS-003-009 — stock after save");
        });
    }

    @Test(priority = 100)
    @TestCaseId("TC-WMS-003-010")
    @Story("Remove resource UI")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin видаляє рядок ресурсу на формі інвентаризації та зберігає.
            Очікується: ресурс відсутній або має 0 од. у «Залишках».
            """)
    public void removeResourceUi() {
        inventoryFixture.openSession(storageId);

        Allure.step("Видалити ресурс на формі інвентаризації", () -> {
            new UnitManagementPage(page).openForStorage(storageId).clickConductInventory();
            InventoryEditPage edit = new InventoryEditPage(page).waitForLoaded();
            edit.attachScreenshot("TC-WMS-003-010 — form before remove");
            edit.removeResource(resourceName).save();
        });

        UnitManagementPage stock = Allure.step("Перевірити «Залишки» після видалення", () -> {
            UnitManagementPage pageObj = new UnitManagementPage(page).waitForLoaded();
            pageObj.attachScreenshot("TC-WMS-003-010 — stock after remove");
            return pageObj;
        });

        InventoryStockUiVerification.assertResourceNotVisibleOrZero(
                stock, resourceName,
                "Ресурс має бути відсутній або з нульовою кількістю");
    }

    @Test(priority = 105)
    @TestCaseId("TC-WMS-003-019")
    @Story("Quick resource search on inventory form")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin на формі проведення інвентаризації шукає ресурси за частиною назви.
            Очікується: пошук нечутливий до регістру, показує лише відповідні рядки,
            для відсутнього збігу відображається порожній стан, а очищення повертає всі рядки.
            """)
    public void quickSearchFiltersInventoryResourcesUi() {
        ResourceResponse additional = inventoryFixture.createUniqueCatalogResourceAbsentFromStorage(
                storageId, UserRole.ADMIN, "qsr-contrast-");
        trackStorageResourceForCleanup(additional.getId());
        relocationFixture.ensureStock(storageId, additional.getId(), 2.0);
        inventoryFixture.requireItemForResourceWithRetry(
                storageId, additional.getId(), UserRole.ADMIN, 15_000);
        List<StorageItemResponse> visibleItems = inventoryFixture.listItems(storageId, UserRole.ADMIN).stream()
                .filter(item -> item.getResource() != null)
                .filter(item -> item.getResource().getName() != null
                        && !item.getResource().getName().isBlank())
                .filter(item -> item.getAmount() != null && item.getAmount() > 0)
                .toList();
        StorageItemResponse betaItem = visibleItems.stream()
                .filter(item -> Pattern.compile("\\p{Ll}{3,}")
                        .matcher(item.getResource().getName()).find())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Inventory needs a resource name with letters to verify case-insensitive search"));
        String betaName = betaItem.getResource().getName().trim().replaceAll("\\s+", " ");
        Matcher searchFragment = Pattern.compile("\\p{Ll}{3,}").matcher(betaName);
        if (!searchFragment.find()) {
            throw new IllegalStateException("Cannot extract a case-sensitive search fragment from " + betaName);
        }
        String matchedWord = searchFragment.group();
        String searchQuery = matchedWord.substring(0, Math.min(matchedWord.length(), 8))
                .toUpperCase(Locale.ROOT);
        StorageItemResponse alphaItem = visibleItems.stream()
                .filter(item -> !item.getResource().getId().equals(betaItem.getResource().getId()))
                .filter(item -> !item.getResource().getName().toLowerCase(Locale.ROOT)
                        .contains(searchQuery.toLowerCase(Locale.ROOT)))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Inventory needs two distinct visible resources to verify filtering"));
        String alphaName = alphaItem.getResource().getName().trim().replaceAll("\\s+", " ");
        Allure.parameter("alphaResource", alphaName);
        Allure.parameter("betaResource", betaName);
        Allure.parameter("search", searchQuery);

        inventoryFixture.openSession(storageId);
        InventoryEditPage edit = Allure.step("Відкрити форму проведення інвентаризації", () -> {
            InventoryEditPage pageObj = new InventoryEditPage(page).open(storageId);
            assertThat(pageObj.isResourceSearchVisible())
                    .as("Поле швидкого пошуку «Назва…» має бути видимим")
                    .isTrue();
            assertThat(pageObj.isResourceListed(alphaName)).isTrue();
            assertThat(pageObj.isResourceListed(betaName)).isTrue();
            pageObj.attachScreenshot("TC-WMS-003-019 — search field visible");
            return pageObj;
        });

        Allure.step("Відфільтрувати рядки частиною назви без урахування регістру", () -> {
            edit.searchResources(searchQuery);
            assertThat(edit.isResourceListed(betaName))
                    .as("Пошук має показати ресурс Beta")
                    .isTrue();
            assertThat(edit.isResourceListed(alphaName))
                    .as("Пошук має приховати ресурс Alpha")
                    .isFalse();
            edit.attachScreenshot("TC-WMS-003-019 — matching resource filtered");
        });

        Allure.step("Показати порожній стан для запиту без збігів", () -> {
            edit.searchResources("missing-inventory-resource-" + System.currentTimeMillis());
            assertThat(edit.isNoSearchResultsVisible())
                    .as("Для відсутнього ресурсу має відображатися «Нічого не знайдено»")
                    .isTrue();
            edit.attachScreenshot("TC-WMS-003-019 — no search results");
        });

        Allure.step("Очистити пошук і повернути повний список без втрати змін", () -> {
            edit.clearResourceSearch();
            assertThat(edit.isResourceListed(alphaName)).isTrue();
            assertThat(edit.isResourceListed(betaName)).isTrue();
            edit.attachScreenshot("TC-WMS-003-019 — search cleared");
        });
    }

    // --- REQ-WMS-007 stock ---

    @Test(priority = 110)
    @TestCaseId("TC-WMS-007-001")
    @Story("Owner and Admin access stock page")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Адміністратор і керівник створеної локації можуть відкрити сторінку «Залишки» без помилки доступу;
            таблиця з заголовками та рядками відображається.
            """)
    public void rolesAccessStockPageUi() {
        Allure.step("Admin відкриває «Залишки»", () -> {
            UnitManagementPage adminStock = new UnitManagementPage(page).openForStorage(storageId).waitForLoaded();
            adminStock.attachScreenshot("TC-WMS-007-001 — admin stock page");
            adminStock.assertTableHeadersVisible();
            adminStock.assertHasStockRows();
        });

        Allure.step("Керівник створеної локації відкриває «Залишки»", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage ownerStock = new UnitManagementPage(page).openForStorage(storageId).waitForLoaded();
            ownerStock.attachScreenshot("TC-WMS-007-001 — owner stock page");
            ownerStock.assertTableHeadersVisible();
            ownerStock.assertHasStockRows();
        });
    }

    @Test(priority = 120)
    @TestCaseId("TC-WMS-007-002")
    @Story("View stock UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Керівник створеної локації переглядає залишки на обраній локації: ресурс з ненульовою кількістю
            відображається в таблиці після пошуку за назвою.
            """)
    public void viewStockUi() {
        Allure.parameter("storageId", storageId);
        Allure.parameter("resourceId", resourceId);
        Allure.parameter("resourceName", resourceName);

        UnitManagementPage stock = Allure.step("Керівник створеної локації відкриває «Залишки»", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page).openForStorage(storageId).waitForLoaded();
            pageObj.attachScreenshot("TC-WMS-007-002 — stock initial");
            pageObj.assertHasStockRows();
            return pageObj;
        });

        Allure.step("Знайти опорний ресурс у таблиці", () -> {
            stock.attachScreenshot("TC-WMS-007-002 — before search");
            stock.searchAndWaitForResource(resourceName, resourceName);
            InventoryStockUiVerification.assertResourceVisible(
                    stock, resourceName, "Ресурс має бути видимий у таблиці");
            InventoryStockUiVerification.assertResourceAmountGreaterThan(
                    stock, resourceName, 0, "Кількість ресурсу має бути > 0");
            stock.attachScreenshot("TC-WMS-007-002 — resource row visible");
        });
    }

    @Test(priority = 130)
    @TestCaseId("TC-WMS-007-003")
    @Story("Search filter UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Керівник створеної локації фільтрує таблицю «Залишки» за повною назвою ресурсу.
            Очікується: у результаті лишається відповідний рядок.
            """)
    public void searchFilterUi() {
        Allure.parameter("storageId", storageId);
        Allure.parameter("resourceId", resourceId);
        Allure.parameter("resourceName", resourceName);

        UnitManagementPage stock = Allure.step("Відкрити «Залишки»", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page).openForStorage(storageId).waitForLoaded();
            pageObj.attachScreenshot("TC-WMS-007-003 — before search");
            pageObj.assertHasStockRows();
            return pageObj;
        });

        Allure.step("Застосувати пошук за назвою ресурсу", () -> {
            stock.attachScreenshot("TC-WMS-007-003 — before filter");
            stock.searchAndWaitForResource(resourceName, resourceName);
            InventoryStockUiVerification.assertResourceVisible(
                    stock, resourceName, "Фільтр має показати опорний ресурс");
            stock.attachScreenshot("TC-WMS-007-003 — filtered table");
        });
    }

    @Test(priority = 140)
    @TestCaseId("TC-WMS-007-004")
    @Story("All locations aggregate UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Admin у режимі «Всі локації» бачить агреговану таблицю з колонкою «Всього»
            і окремими колонками доступних локацій.
            """)
    public void allLocationsAggregateUi() {
        Allure.step("Відкрити агреговані залишки", () -> {
            injectAllLocationsSession(UserRole.ADMIN);
            page = browserContext.newPage();
            UnitManagementPage stock = new UnitManagementPage(page).openForAllLocations()
                    .waitForInventoryTableSettled()
                    .searchAndWaitForResource(resourceName, resourceName);
            assertThat(stock.isAllLocationsTableVisible()).isTrue();
            assertThat(stock.getLocationColumnHeaders()).isNotEmpty();
            stock.attachScreenshot("TC-WMS-007-004 — all locations table");
        });
    }

    @Test(priority = 150)
    @TestCaseId("TC-WMS-007-005")
    @Story("Batch dialog UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Керівник створеної локації клікає по кількості ресурсу з amount > 0 і бачить modal «Партії ресурсу».
            """)
    public void batchDialogUi() {
        UnitManagementPage stock = Allure.step("Знайти ресурс у таблиці", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page).openForStorage(storageId);
            pageObj.searchAndWaitForResource(resourceName, resourceName);
            pageObj.attachScreenshot("TC-WMS-007-005 — before batch click");
            return pageObj;
        });

        Allure.step("Відкрити діалог партій", () -> {
            stock.clickResourceAmountLink(resourceName);
            assertThat(stock.isBatchDialogVisible()).isTrue();
            stock.attachScreenshot("TC-WMS-007-005 — batch dialog");
        });
    }

    /** «<Назва>\\t<Кількість>\\t<од. вимір.>» — handleCopyTable у InventoryPage.tsx. */
    private static final Pattern CLIPBOARD_LINE_FORMAT =
            Pattern.compile("^(?<name>.+)\\t(?<amount>-?\\d+(?:\\.\\d+)?)\\t(?<unit>\\S+)$");

    @Test(priority = 155)
    @TestCaseId("TC-WMS-007-009")
    @Story("Copy remainders to clipboard UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Керівник створеної локації на сторінці «Залишки» (/inventory) для конкретної локації натискає
            «Скопіювати». Arrange: унікальний ресурс із залишком на локації.
            Очікується:
            1) кнопка активна, фідбек «Скопійовано»;
            2) кожен рядок буфера TSV «<Назва>\\t<Кількість>\\t<од. вимір.>» —
               кількість окремо від «шт»/кг (сортування в таблиці по числу);
            3) кількість рядків буфера = кількість видимих рядків таблиці;
            4) після пошуку за унікальним ресурсом кожен рядок буфера відповідає залишкам
               локації з API (назва, кількість, од. вимір.).""")
    public void copyRemaindersToClipboardUi() {
        ResourceResponse uniqueResource = inventoryFixture.createUniqueCatalogResourceAbsentFromStorage(
                storageId, UserRole.ADMIN, "InvCopy_");
        trackStorageResourceForCleanup(uniqueResource.getId());
        double stockAmount = 50.0;
        relocationFixture.ensureStock(storageId, uniqueResource.getId(), stockAmount);
        StorageItemResponse seededItem = inventoryFixture.requireItemForResource(
                storageId, uniqueResource.getId(), UserRole.ADMIN);
        String seededName = seededItem.getResource().getName();

        Allure.parameter("resourceName", seededName);
        Allure.parameter("seededAmount", seededItem.getAmount());
        Allure.parameter("seededUnit", seededItem.getResource().getUnit().getShortName());

        UnitManagementPage stock = Allure.step("Керівник створеної локації відкриває «Залишки» локації", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page)
                    .openForStorage(storageId)
                    .waitForLoaded()
                    .assertHasStockRows();
            pageObj.attachScreenshot("TC-WMS-007-009 — stock before copy");
            return pageObj;
        });

        Allure.step("Скопіювати залишки сторінки — формат і кількість рядків", () -> {
            assertThat(stock.isCopyButtonVisible())
                    .as("Кнопка «Скопіювати» має бути видима на конкретній локації")
                    .isTrue();
            assertThat(stock.isCopyButtonEnabled())
                    .as("Кнопка «Скопіювати» має бути активна, коли є рядки залишків")
                    .isTrue();

            stock.installClipboardCapture()
                    .clickCopyRemainders()
                    .waitForCopiedFeedback();

            List<String> clipboardLines = readClipboardLines(stock);
            assertThat(clipboardLines)
                    .as("Буфер не повинен бути порожнім")
                    .isNotEmpty();
            assertThat(clipboardLines)
                    .as("Кількість рядків буфера має збігатися з видимими рядками таблиці")
                    .hasSize(stock.stockRowCount());
            assertThat(clipboardLines)
                    .as("Кожен рядок буфера: «<Назва>\\t<Кількість>\\t<од. вимір.»")
                    .allMatch(line -> CLIPBOARD_LINE_FORMAT.matcher(line).matches());

            stock.attachScreenshot("TC-WMS-007-009 — after page copy");
        });

        Allure.step("Пошук унікального ресурсу — буфер = залишки локації з API", () -> {
            List<StorageItemResponse> searchedItems = inventoryFixture.listItems(
                    storageId, UserRole.PRIMARY_LOCATION_OWNER, Map.of("searchTerm", seededName));
            assertThat(searchedItems)
                    .as("API searchTerm=%s має повернути залишок на локації", seededName)
                    .isNotEmpty();

            stock.searchAndWaitForResource(seededName, seededName)
                    .installClipboardCapture()
                    .clickCopyRemainders()
                    .waitForCopiedFeedback();

            List<String> clipboardLines = readClipboardLines(stock);
            assertThat(clipboardLines)
                    .as("Після пошуку буфер не повинен бути порожнім")
                    .isNotEmpty();
            assertThat(clipboardLines)
                    .as("Кількість рядків буфера = видимі рядки після пошуку")
                    .hasSize(stock.stockRowCount());

            assertClipboardMatchesLocationStock(clipboardLines, searchedItems);

            Matcher seededLine = clipboardLines.stream()
                    .map(CLIPBOARD_LINE_FORMAT::matcher)
                    .filter(Matcher::matches)
                    .filter(m -> seededName.equals(m.group("name")))
                    .findFirst()
                    .orElseThrow(() -> new AssertionError(
                            "Немає рядка унікального ресурсу в буфері: " + clipboardLines));
            assertThat(Double.parseDouble(seededLine.group("amount")))
                    .as("Кількість у буфері = залишок локації з API")
                    .isCloseTo(seededItem.getAmount(), within(0.0001));
            assertThat(seededLine.group("unit"))
                    .as("Од. вимір. у буфері = API локації")
                    .isEqualTo(seededItem.getResource().getUnit().getShortName());

            stock.attachScreenshot("TC-WMS-007-009 — after search copy");
        });
    }

    private static List<String> readClipboardLines(UnitManagementPage stock) {
        return stock.getCapturedClipboardText().lines()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .toList();
    }

    /**
     * Verifies each clipboard line has format {@code name\\tamount\\tunit} and matches a location
     * inventory row (same name, amount, unit short name).
     */
    private static void assertClipboardMatchesLocationStock(List<String> clipboardLines,
                                                            List<StorageItemResponse> locationItems) {
        Map<String, StorageItemResponse> byName = locationItems.stream()
                .filter(item -> item.getResource() != null && item.getResource().getName() != null)
                .collect(Collectors.toMap(
                        item -> item.getResource().getName(),
                        Function.identity(),
                        (left, right) -> left));

        for (String line : clipboardLines) {
            Matcher matcher = CLIPBOARD_LINE_FORMAT.matcher(line);
            assertThat(matcher.matches())
                    .as("Рядок буфера має формат «<Назва>\\t<Кількість>\\t<од. вимір.»: [%s]", line)
                    .isTrue();

            String name = matcher.group("name");
            double amount = Double.parseDouble(matcher.group("amount"));
            String unit = matcher.group("unit");

            StorageItemResponse item = byName.get(name);
            assertThat(item)
                    .as("Ресурс «%s» з буфера має бути серед залишків локації", name)
                    .isNotNull();
            assertThat(item.getAmount())
                    .as("Кількість «%s» у буфері має збігатися з API локації", name)
                    .isCloseTo(amount, within(0.0001));
            assertThat(item.getResource().getUnit())
                    .as("Од. вимір. ресурсу «%s» має бути в API", name)
                    .isNotNull();
            assertThat(item.getResource().getUnit().getShortName())
                    .as("Од. вимір. «%s» у буфері має збігатися з API локації", name)
                    .isEqualTo(unit);
        }
    }

    @Test(priority = 160)
    @TestCaseId("TC-WMS-007-006")
    @Story("Export remainders UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Керівник створеної локації на сторінці «Залишки» (/inventory) натискає «Експорт в Excel»
            для обраної локації. Очікується: завантаження непорожнього XLSX (ZIP magic).
            Ім'я файлу через Playwright suggestedFilename не assertиться — для кириличних
            blob-download Chromium часто повертає літерал «download».
            """)
    public void exportRemaindersUi() {
        UnitManagementPage stock = Allure.step("Керівник створеної локації відкриває «Залишки»", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page).openForStorage(storageId).waitForLoaded();
            pageObj.attachScreenshot("TC-WMS-007-006 — stock page");
            return pageObj;
        });

        Allure.step("Перевірити кнопку «Експорт в Excel» і завантажити файл", () -> {
            assertThat(stock.isExportToExcelButtonVisible())
                    .as("Кнопка «Експорт в Excel» має бути видимою")
                    .isTrue();
            assertThat(stock.isExportToExcelButtonEnabled())
                    .as("Кнопка «Експорт в Excel» має бути активною для конкретної локації")
                    .isTrue();

            UnitManagementPage.ExportDownloadResult download = stock.clickExportToExcelAndDownload();
            Allure.parameter("downloadFileName", download.suggestedFilename());
            Allure.parameter("downloadSizeBytes", download.sizeBytes());

            // Playwright suggestedFilename() often returns "download" for Cyrillic <a download> blob names
            // (UI uses «залишки.xlsx»). Assert payload instead.
            UiDownloadAssertions.assertNonEmptyXlsx(
                    download.path(),
                    download.sizeBytes(),
                    "Експорт залишків Excel з UI");
            stock.attachScreenshot("TC-WMS-007-006 — export downloaded");
        });
    }

    @Test(priority = 162)
    @TestCaseId("TC-WMS-007-021")
    @Story("Export remainders UI with and without zero stock")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Керівник створеної локації на /inventory: тогл «Показувати нульові залишки» керує Excel.
            Arrange: унікальний ресурс з залишком і унікальний вичерпаний (amount=0).
            Тогл off → таблиця і XLSX без нуля; on → обидва в таблиці і в файлі.
            """)
    public void exportExcelWithAndWithoutZeroStockUi() {
        String prefix = "InvExpZUi_" + Long.toString(System.currentTimeMillis(), 36) + "_";
        ResourceResponse plus = inventoryFixture.createUniqueCatalogResourceAbsentFromStorage(
                storageId, UserRole.ADMIN, prefix + "p_");
        trackStorageResourceForCleanup(plus.getId());
        ResourceResponse zero = inventoryFixture.createUniqueCatalogResourceAbsentFromStorage(
                storageId, UserRole.ADMIN, prefix + "z_");
        trackStorageResourceForCleanup(zero.getId());

        inventoryFixture.resetResourceStock(storageId, plus.getId(), 7.0, UserRole.ADMIN);
        inventoryFixture.resetResourceStock(storageId, zero.getId(), 3.0, UserRole.ADMIN);
        inventoryFixture.requireItemForResourceWithRetry(
                storageId, plus.getId(), UserRole.ADMIN, 15_000);
        inventoryFixture.depleteToZero(storageId, zero.getId());

        String plusName = plus.getName();
        String zeroName = zero.getName();
        Allure.parameter("plusResource", plusName);
        Allure.parameter("zeroResource", zeroName);

        UnitManagementPage stock = Allure.step("Керівник створеної локації відкриває «Залишки» і шукає префікс", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page)
                    .openForStorage(storageId)
                    .waitForLoaded()
                    .setShowZeroStock(false)
                    .searchAndWaitForResource(prefix, plusName);
            pageObj.waitForResourceAbsentFromTable(zeroName);
            pageObj.attachScreenshot("TC-WMS-007-021 — zeros hidden");
            return pageObj;
        });

        Allure.step("Експорт без нулів", () -> {
            assertThat(stock.isShowZeroStockOn()).isFalse();
            UnitManagementPage.ExportDownloadResult download = stock.clickExportToExcelAndDownload();
            UiDownloadAssertions.assertNonEmptyXlsx(
                    download.path(), download.sizeBytes(), "Export without zero stock");
            assertThat(XlsxContentAssertions.zipContainsText(download.path(), plusName))
                    .as("XLSX без нулів містить ресурс з залишком")
                    .isTrue();
            assertThat(XlsxContentAssertions.zipContainsText(download.path(), zeroName))
                    .as("XLSX без нулів не містить вичерпаний ресурс")
                    .isFalse();
        });

        Allure.step("Тогл нулів і експорт з нулями", () -> {
            stock.setShowZeroStock(true)
                    .searchAndWaitForResource(prefix, plusName)
                    .waitForResourceInTable(zeroName);
            stock.attachScreenshot("TC-WMS-007-021 — zeros visible");

            UnitManagementPage.ExportDownloadResult download = stock.clickExportToExcelAndDownload();
            UiDownloadAssertions.assertNonEmptyXlsx(
                    download.path(), download.sizeBytes(), "Export with zero stock");
            assertThat(XlsxContentAssertions.zipContainsText(download.path(), plusName))
                    .as("XLSX з нулями містить ресурс з залишком")
                    .isTrue();
            assertThat(XlsxContentAssertions.zipContainsText(download.path(), zeroName))
                    .as("XLSX з нулями містить вичерпаний ресурс")
                    .isTrue();
            stock.attachScreenshot("TC-WMS-007-021 — export with zeros");
        });
    }

    @Test(priority = 165)
    @TestCaseId("TC-WMS-007-008")
    @Story("Export analytics admin-only UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Сторінка «Експорт даних» (/export-analytics) доступна лише Admin:
            пункт sidebar видимий для Admin, прихований для керівника створеної локації;
            Керівник створеної локації при прямому переході не може виконати експорт (403 → toast помилки).
            """)
    public void exportAnalyticsAdminOnlyUi() {
        Allure.step("Admin бачить «Експорт даних» у sidebar і відкриває сторінку", () -> {
            injectRoleSession(UserRole.ADMIN, storageId);
            page = browserContext.newPage();
            ExportAnalyticsPage exportPage = new ExportAnalyticsPage(page).open();
            assertThat(exportPage.isSidebarLinkVisible())
                    .as("Admin має бачити пункт sidebar «Експорт даних»")
                    .isTrue();
            assertThat(exportPage.isLoaded())
                    .as("Admin має відкривати /export-analytics")
                    .isTrue();
            exportPage.attachScreenshot("TC-WMS-007-008 — admin export analytics");
        });

        Allure.step("Керівник створеної локації не має доступу до /export-analytics", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            ExportAnalyticsPage exportPage = new ExportAnalyticsPage(page).navigateWithoutAccessCheck();

            assertThat(exportPage.isSidebarLinkVisible())
                    .as("Керівник створеної локації не бачить пункт «Експорт даних»")
                    .isFalse();

            AccessForbiddenPage forbidden = new AccessForbiddenPage(page);
            page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
            if (forbidden.isForbiddenMessageVisible()) {
                forbidden.attachScreenshot("TC-WMS-007-008 — owner route forbidden");
            } else if (exportPage.isLoaded()) {
                exportPage.selectRemaindersExport().clickExport();
                exportPage.assertExportErrorToast();
                exportPage.attachScreenshot("TC-WMS-007-008 — owner export denied");
            } else if (!page.url().contains("/export-analytics")) {
                exportPage.attachScreenshot("TC-WMS-007-008 — owner redirected away from export");
            } else {
                throw new AssertionError(
                        "Очікувана відмова для керівника створеної локації — RouteGuard 403, перенаправлення або помилка API на сторінці експорту");
            }
        });
    }

    @Test(priority = 170)
    @TestCaseId("TC-WMS-007-007")
    @Story("Operation history after inventory UI")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Після проведення інвентаризації (setup через API) керівник створеної локації відкриває «Історія операцій»
            і бачить у таблиці ресурсів запис «Додано(Інв.)» із кількістю 2 та коментарем проведеної інвентаризації.
            """)
    public void operationHistoryAfterInventoryUi() {
        String comment = "Звірка історії " + UUID.randomUUID();
        Allure.step("Підготувати запис інвентаризації (API setup)", () -> {
            inventoryFixture.openSession(storageId);
            double before = inventoryFixture.getResourceStock(storageId, resourceId, UserRole.ADMIN);
            InventoryRequest request = InventoryDataFactory.mergeWithExisting(
                    inventoryFixture.listItems(storageId, UserRole.ADMIN),
                    Map.of(resourceId, before + 2.0), comment);
            inventoryFixture.conductInventory(storageId, UserRole.ADMIN, request);
            Allure.parameter("resourceName", resourceName);
            Allure.parameter("inventoryComment", comment);
        });

        Allure.step("Знайти у журналі рядок проведеної інвентаризації", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            OperationHistoryTabsPage history = new OperationHistoryTabsPage(page)
                    .open().select(OperationHistoryTabsPage.RESOURCES);
            Locator operation = history.resourceRow(resourceName)
                    .filter(new Locator.FilterOptions().setHas(page.getByRole(AriaRole.CELL,
                            new Page.GetByRoleOptions().setName(comment).setExact(true))))
                    .filter(new Locator.FilterOptions().setHas(page.getByRole(AriaRole.CELL,
                            new Page.GetByRoleOptions().setName("Додано(Інв.)").setExact(true))));
            PlaywrightAssertions.assertThat(operation).hasCount(1);
            PlaywrightAssertions.assertThat(operation.getByRole(AriaRole.CELL,
                    new Locator.GetByRoleOptions().setName(Pattern.compile("^2(?:\\s+.+)?$"))))
                    .isVisible();
            history.attachScreenshot("TC-WMS-007-007 — inventory history");
        });
    }

    @Test(priority = 180)
    @TestCaseId("TC-WMS-007-018")
    @Story("Inventory tag chips OR filter UI")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Керівник створеної локації на «Залишках» (/inventory) обирає два інфочіпи тегів ресурсів.
            Таблиця показує union (OR): ресурси A і B, без C. Зняття чіпа A лишає лише B.
            Cross-check: GET /storages/inventory?parentStorageId=&tags=A,B.
            """)
    public void tagChipsTwoSelectedUseOrLogicUi() {
        InventoryFixture.TagOrFilterSeed seed =
                inventoryFixture.seedTagOrFilterResources(storageId, relocationFixture);
        trackStorageResourceForCleanup(seed.resourceA().getId());
        trackStorageResourceForCleanup(seed.resourceB().getId());
        trackStorageResourceForCleanup(seed.resourceC().getId());

        String nameA = seed.resourceA().getName().trim().replaceAll("\\s+", " ");
        String nameB = seed.resourceB().getName().trim().replaceAll("\\s+", " ");
        String nameC = seed.resourceC().getName().trim().replaceAll("\\s+", " ");
        Allure.parameter("tagA", seed.tagA());
        Allure.parameter("tagB", seed.tagB());
        Allure.parameter("resourceA", nameA);
        Allure.parameter("resourceB", nameB);
        Allure.parameter("resourceC", nameC);

        Allure.step("Перевірити API union для динамічних тегів", () -> {
            var union = inventoryFixture.listHierarchyByTags(
                    storageId, UserRole.PRIMARY_LOCATION_OWNER, List.of(seed.tagA(), seed.tagB()));
            assertThat(union.stream().filter(row -> row.getResource() != null)
                    .map(row -> row.getResource().getId()).toList())
                    .contains(seed.resourceA().getId(), seed.resourceB().getId())
                    .doesNotContain(seed.resourceC().getId());
        });

        UnitManagementPage stock = Allure.step("Відкрити «Залишки» і дочекатися інфочіпів", () -> {
            injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, storageId);
            page = browserContext.newPage();
            UnitManagementPage pageObj = new UnitManagementPage(page).openForStorage(storageId).waitForLoaded();
            pageObj.waitForTagBadge(seed.tagA()).waitForTagBadge(seed.tagB());
            pageObj.attachScreenshot("TC-WMS-007-018 — chips visible");
            return pageObj;
        });

        Allure.step("Обрати обидва інфочіпи — таблиця OR (A і B, без C)", () -> {
            stock.clickTagFilterBadge(seed.tagA());
            assertThat(stock.isTagBadgeSelected(seed.tagA()))
                    .as("Чіп %s має бути обраним", seed.tagA())
                    .isTrue();
            stock.clickTagFilterBadge(seed.tagB());
            assertThat(stock.isTagBadgeSelected(seed.tagB()))
                    .as("Чіп %s має бути обраним", seed.tagB())
                    .isTrue();
            PollUtils.waitUntilTrue(
                    () -> stock.isResourceVisibleInTable(nameA)
                            && stock.isResourceVisibleInTable(nameB),
                    15_000,
                    "Both tagged resources in inventory table");
            stock.attachScreenshot("TC-WMS-007-018 — two chips selected");
            InventoryStockUiVerification.assertResourceVisible(
                    stock, nameA, "Після двох чіпів ресурс A має бути видимий");
            InventoryStockUiVerification.assertResourceVisible(
                    stock, nameB, "Після двох чіпів ресурс B має бути видимий");
            InventoryStockUiVerification.assertResourceNotVisible(
                    stock, nameC, "Після двох чіпів ресурс C не повинен відображатися");
        });

        Allure.step("Зняти чіп A — лишається лише B", () -> {
            stock.clickTagFilterBadge(seed.tagA());
            assertThat(stock.isTagBadgeSelected(seed.tagA()))
                    .as("Чіп %s має бути знятий", seed.tagA())
                    .isFalse();
            assertThat(stock.isTagBadgeSelected(seed.tagB()))
                    .as("Чіп %s лишається обраним", seed.tagB())
                    .isTrue();
            stock.attachScreenshot("TC-WMS-007-018 — chip A deselected");
            InventoryStockUiVerification.assertResourceVisible(
                    stock, nameB, "Після зняття чіпа A ресурс B має лишитися");
            InventoryStockUiVerification.assertResourceNotVisible(
                    stock, nameA, "Після зняття чіпа A ресурс A не повинен відображатися");
            InventoryStockUiVerification.assertResourceNotVisible(
                    stock, nameC, "Ресурс C і далі відсутній");
        });

        Allure.step("Cross-check API hierarchy GET tags=A,B", () -> {
            var union = inventoryFixture.listHierarchyByTags(
                    storageId, UserRole.PRIMARY_LOCATION_OWNER, List.of(seed.tagA(), seed.tagB()));
            assertThat(union.stream().anyMatch(row -> row.getResource() != null
                    && seed.resourceA().getId().equals(row.getResource().getId())))
                    .as("API union містить A")
                    .isTrue();
            assertThat(union.stream().anyMatch(row -> row.getResource() != null
                    && seed.resourceB().getId().equals(row.getResource().getId())))
                    .as("API union містить B")
                    .isTrue();
            assertThat(union.stream().anyMatch(row -> row.getResource() != null
                    && seed.resourceC().getId().equals(row.getResource().getId())))
                    .as("API union не містить C")
                    .isFalse();
        });
    }

    private void injectRoleSession(UserRole role, long selectedStorageId) {
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        injectWorkspaceView(role, selectedStorageId);
    }

    private void injectAllLocationsSession(UserRole role) {
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        injectAllLocationsView(role);
    }
}
