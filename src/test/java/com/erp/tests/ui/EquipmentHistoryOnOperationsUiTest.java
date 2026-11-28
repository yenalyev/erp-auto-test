package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.EquipmentStatus;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.response.InventorySessionStatus;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.UserMeResponse;
import com.erp.pages.OperationHistoryTabsPage;
import com.erp.pages.RelocationPage;
import com.erp.pages.RelocationUpdateOutputPage;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.URI;

import static com.erp.pages.OperationHistoryTabsPage.EQUIPMENT;
import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Operation History")
@Feature("Equipment operations on /history")
public class EquipmentHistoryOnOperationsUiTest extends BaseUITest {

    private static final String SENT = "Відправлено";
    private static final String RECEIVED = "Отримано";
    private static final String ADDED = "Додано";

    private EquipmentFixture equipmentFixture;
    private RelocationFixture relocationFixture;
    private InventoryFixture inventoryFixture;
    private long primaryTestLocationId;
    private long secondaryTestLocationId;
    private Long categoryId;
    private Boolean equipmentInventoryWasOpen;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        equipmentFixture = new EquipmentFixture(testContext, apiExecutor);
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        equipmentFixture.prepareCategoryContext();
        primaryTestLocationId = ConfigProvider.getPrimaryTestLocationId();
        secondaryTestLocationId = ConfigProvider.getSecondaryTestLocationId();
        categoryId = testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID);
    }

    @BeforeMethod(alwaysRun = true)
    public void snapshotEquipmentInventoryStatus() {
        InventorySessionStatus status = inventoryFixture.getEquipmentStatus(primaryTestLocationId, UserRole.ADMIN);
        equipmentInventoryWasOpen = Boolean.TRUE.equals(status.getOpen());
    }

    @AfterMethod(alwaysRun = true)
    public void restoreEquipmentInventoryStatus() {
        if (equipmentInventoryWasOpen == null) {
            return;
        }
        try {
            if (equipmentInventoryWasOpen) {
                inventoryFixture.openEquipmentSession(primaryTestLocationId);
            } else {
                inventoryFixture.ensureEquipmentClosed(primaryTestLocationId);
            }
        } catch (RuntimeException e) {
            log.warn("Could not restore equipment inventory session on storage {}: {}",
                    primaryTestLocationId, e.getMessage());
        }
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-001")
    @Story("Sent equipment card on operation history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після передачі між створеними локаціями відправник відкриває вкладку «Обладнання»
            в історії операцій. Назва одиниці видима в картці «Відправлено» та разом із інв.№ у рядку.
            """)
    public void sentEquipmentShowsOnOperationHistory() {
        EquipmentResponse equipment = Allure.step("API: створити обладнання на складі відправника й видати створеному отримувачу", () -> {
            EquipmentResponse created = equipmentFixture.createEquipmentOnStorage(
                    UserRole.ADMIN, primaryTestLocationId, categoryId);
            equipmentFixture.sendEquipment(
                    UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId, secondaryTestLocationId, created.getId());
            return created;
        });

        Allure.parameter("equipmentName", equipment.getName());
        Allure.parameter("inventoryNumber", equipment.getInventoryNumber());

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        OperationHistoryTabsPage historyPage = openEquipmentHistory("склад відправника");

        Allure.step("Перевірити картку «Відправлено» та таблицю обладнання", () -> {
            historyPage.attachScreenshot("TC-UI-HIST-EQ-001 — sent equipment on /history");
            assertEquipmentSummary(historyPage, equipment, SENT);
            PlaywrightAssertions.assertThat(equipmentOperationRow(historyPage, equipment, SENT))
                    .containsText(equipment.getInventoryNumber());
        });
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-002")
    @Story("Received equipment card after FINISHED")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після FINISHED отримувач відкриває вкладку «Обладнання» в історії операцій.
            Назва одиниці видима в картці «Отримано» та разом із інв.№ у рядку.
            """)
    public void receivedEquipmentShowsOnOperationHistory() {
        EquipmentResponse equipment = Allure.step(
                "API: створити обладнання та підтвердити видачу між створеними локаціями", () -> {
                    EquipmentResponse created = equipmentFixture.createEquipmentOnStorage(
                            UserRole.ADMIN, primaryTestLocationId, categoryId);
                    RelocationResponse relocation = equipmentFixture.sendEquipment(
                            UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId, secondaryTestLocationId, created.getId());
                    equipmentFixture.resolveEquipment(
                            UserRole.SECONDARY_LOCATION_OWNER, relocation.getId(), secondaryTestLocationId, RelocationState.FINISHED);
                    EquipmentStatus status = equipmentFixture.getEquipmentStatus(
                            UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId, created.getId());
                    assertThat(status).isEqualTo(EquipmentStatus.AVAILABLE);
                    return created;
                });

        Allure.parameter("equipmentName", equipment.getName());
        Allure.parameter("inventoryNumber", equipment.getInventoryNumber());

        injectRoleSession(UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId);
        page = browserContext.newPage();

        OperationHistoryTabsPage historyPage = openEquipmentHistory("склад отримувача");

        Allure.step("Перевірити картку «Отримано» та таблицю обладнання", () -> {
            historyPage.attachScreenshot("TC-UI-HIST-EQ-002 — received equipment on /history");
            assertEquipmentSummary(historyPage, equipment, RECEIVED);
            PlaywrightAssertions.assertThat(equipmentOperationRow(historyPage, equipment, RECEIVED))
                    .containsText(equipment.getInventoryNumber());
        });
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-003")
    @Story("Inventory ADDED equipment on equipment history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Інвентаризаційне додавання без постачальника (ADDED) відображається в картці
            «Додано» та в таблиці на вкладці «Обладнання» в історії операцій.
            """)
    public void inventoryAddedEquipmentShowsOnOperationHistory() {
        inventoryFixture.openEquipmentSession(primaryTestLocationId);
        EquipmentResponse equipment = Allure.step(
                "API: створити обладнання без постачальника при відкритій сесії", () ->
                        equipmentFixture.createEquipmentWithoutSupplier(
                                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId, categoryId));

        Allure.parameter("equipmentName", equipment.getName());
        Allure.parameter("inventoryNumber", equipment.getInventoryNumber());

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        OperationHistoryTabsPage historyPage = openEquipmentHistory("склад інвентаризації");

        Allure.step("Перевірити картку «Додано» та таблицю обладнання", () -> {
            historyPage.attachScreenshot("TC-UI-HIST-EQ-003 — inventory ADDED on /history");
            assertEquipmentSummary(historyPage, equipment, ADDED);
            PlaywrightAssertions.assertThat(equipmentOperationRow(historyPage, equipment, ADDED)).isVisible();
        });
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-004")
    @Story("Cancelled equipment relocation removed from /history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після send рядок «Відправлено» є в «Історія операцій»;
            після скасування відправником у журналі (UI RETURNED з версією форми) рядок зникає.

            Підтверджене правило (REQ-OPER-HIST AC-11): після UI RETURNED рядка SENT немає.
            """)
    public void cancelledEquipmentRelocationRemovedFromOperationHistory() {
        EquipmentResponse equipment = Allure.step("API: створити обладнання на складі відправника й видати створеному отримувачу", () -> {
            EquipmentResponse created = equipmentFixture.createEquipmentOnStorage(
                    UserRole.ADMIN, primaryTestLocationId, categoryId);
            equipmentFixture.sendEquipment(
                    UserRole.ADMIN, primaryTestLocationId, secondaryTestLocationId, created.getId());
            return created;
        });

        Allure.parameter("equipmentName", equipment.getName());
        Allure.parameter("inventoryNumber", equipment.getInventoryNumber());

        injectRoleSession(UserRole.ADMIN, primaryTestLocationId);
        page = browserContext.newPage();

        OperationHistoryTabsPage historyPage = openEquipmentHistory("склад відправника");

        Allure.step("Перевірити, що після send є рядок «Відправлено»", () -> {
            historyPage.attachScreenshot("TC-UI-HIST-EQ-004 — SENT before cancel");
            PlaywrightAssertions.assertThat(equipmentOperationRow(historyPage, equipment, SENT)).isVisible();
        });

        Allure.step("UI: скасувати відправлення на «В дорозі» (Повернено)", () -> {
            RelocationPage journal = new RelocationPage(page).open().openInTransitTab().selectEquipmentType();
            journal.attachScreenshot("TC-UI-HIST-EQ-004 — in transit before cancel");
            journal.cancelInTransitAsSender(equipment.getName(), "ui-eq-hist-004-cancel");
        });

        Allure.step("Оновити /history і перевірити, що рядок «Відправлено» зник", () -> {
            OperationHistoryTabsPage afterCancel = openEquipmentHistory("склад відправника");
            afterCancel.attachScreenshot("TC-UI-HIST-EQ-004 — SENT removed after UI cancel");
            PlaywrightAssertions.assertThat(equipmentOperationRow(afterCancel, equipment, SENT)).hasCount(0);
        });
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-005")
    @Story("Edited equipment send description visible on /history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після UI edit send (форма шле version) унікальний опис видимий в «Історія операцій».

            Відомий дефект: EquipmentHistoryResponse.message — i18n-шаблон equipment.history.sent,
            не relocation.description; updateSend не синхронізує опис у history.
            Очікувана поведінка (REQ-OPER-HIST AC-12): новий опис видимий на /history.
            """)
    public void editedEquipmentSendShowsUpdatedDescriptionOnOperationHistory() {
        String marker = "ui-eq-hist-edit-" + (System.currentTimeMillis() % 1_000_000);
        record EquipmentSend(EquipmentResponse equipment, long relocationId) {}
        EquipmentSend send = Allure.step("API: створити обладнання й видати його іншій тестовій локації", () -> {
            EquipmentResponse created = equipmentFixture.createEquipmentOnStorage(
                    UserRole.ADMIN, primaryTestLocationId, categoryId);
            RelocationResponse sent = equipmentFixture.sendEquipment(
                    UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId, secondaryTestLocationId, created.getId());
            relocationFixture.waitUntilInTransitReadyForEdit(
                    UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId, sent.getId());
            return new EquipmentSend(created, sent.getId());
        });
        EquipmentResponse equipment = send.equipment();

        Allure.parameter("equipmentName", equipment.getName());
        Allure.parameter("editMarker", marker);

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        Allure.step("UI: редагувати видачу на «В дорозі» — примітки з актуальним version", () -> {
            RelocationPage journal = new RelocationPage(page).open().openInTransitTab().selectEquipmentType();
            RelocationUpdateOutputPage form = journal.clickEditSendInRow(send.relocationId(), equipment.getName());
            form.attachScreenshot("TC-UI-HIST-EQ-005 — edit send form");
            form.fillDescription(marker).submitVersionedEquipmentSend();
        });

        OperationHistoryTabsPage historyPage = openEquipmentHistory("склад відправника");

        Allure.step("Перевірити оновлений опис у історії обладнання", () -> {
            historyPage.attachScreenshot("TC-UI-HIST-EQ-005 — edited description on /history");
            PlaywrightAssertions.assertThat(equipmentOperationRow(historyPage, equipment, SENT)).containsText(marker);
        });
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-006")
    @Story("Deleted supplier receive removes unit from /history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після створення обладнання від стороннього постачальника рядок є в «Історія операцій»;
            після UI-видалення цього отримання запис зникає.
            """)
    public void deletedSupplierReceiveRemovesEquipmentFromOperationHistory() {
        EquipmentResponse equipment = Allure.step(
                "API: оформити надходження обладнання від стороннього постачальника на створений склад", () ->
                        equipmentFixture.createEquipmentOnStorage(
                                UserRole.ADMIN, primaryTestLocationId, categoryId));

        Allure.parameter("equipmentName", equipment.getName());
        Allure.parameter("inventoryNumber", equipment.getInventoryNumber());

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        OperationHistoryTabsPage historyPage = openEquipmentHistory("склад отримувача");

        Allure.step("Перевірити, що після отримання від постачальника одиниця є в історії", () -> {
            historyPage.attachScreenshot("TC-UI-HIST-EQ-006 — receive before delete");
            PlaywrightAssertions.assertThat(equipmentRow(historyPage, equipment)).isVisible();
        });

        Allure.step("UI: Admin видаляє отримання на табі «Отримано»", () -> {
            reopenWithSession(UserRole.ADMIN, primaryTestLocationId);
            RelocationPage journal = new RelocationPage(page).open().openReceivedTab().selectEquipmentType();
            journal.attachScreenshot("TC-UI-HIST-EQ-006 — received tab before delete");
            journal.deleteRowAndConfirm(equipment.getName());
        });

        Allure.step("Оновити /history і перевірити, що запис зник", () -> {
            reopenWithSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
            OperationHistoryTabsPage afterDelete = openEquipmentHistory("склад отримувача");
            afterDelete.attachScreenshot("TC-UI-HIST-EQ-006 — receive removed after UI delete");
            PlaywrightAssertions.assertThat(equipmentRow(afterDelete, equipment)).hasCount(0);
        });
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-007")
    @Story("In-transit equipment shipment cannot be deleted")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Відправлення обладнання в дорозі видно в «Історії операцій».
            Спроба видалення відхиляється; чинний рядок «Відправлено» залишається.
            """)
    public void inTransitEquipmentSendCannotBeDeletedAndRemainsInHistory() {
        long[] relocationId = new long[1];
        EquipmentResponse equipment = Allure.step("Створити обладнання і відправити його на інший склад", () -> {
            EquipmentResponse created = equipmentFixture.createEquipmentOnStorage(
                    UserRole.ADMIN, primaryTestLocationId, categoryId);
            RelocationResponse sent = equipmentFixture.sendEquipment(
                    UserRole.ADMIN, primaryTestLocationId, secondaryTestLocationId, created.getId());
            relocationId[0] = sent.getId();
            assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);
            return created;
        });

        injectRoleSession(UserRole.ADMIN, primaryTestLocationId);
        page = browserContext.newPage();
        OperationHistoryTabsPage historyPage = openEquipmentHistory("склад відправника");

        Allure.step("Перевірити, що відправлення є в історії операцій", () -> {
            PlaywrightAssertions.assertThat(equipmentOperationRow(historyPage, equipment, SENT)).isVisible();
        });

        Allure.step("Спробувати видалити обладнання, яке ще в дорозі", () -> {
            var response = equipmentFixture.deleteRelocationRaw(
                    UserRole.ADMIN, relocationId[0], primaryTestLocationId);
            assertThat(response.statusCode())
                    .as("Відправлення обладнання в дорозі не можна видалити")
                    .isEqualTo(400);
            assertThat(response.jsonPath().getString("errors[0].field"))
                    .as("Відмова стосується стану переміщення")
                    .isEqualTo("state");
        });

        Allure.step("Перевірити, що чинне відправлення залишилося в історії", () -> {
            OperationHistoryTabsPage afterRejectedDelete = openEquipmentHistory("склад відправника");
            afterRejectedDelete.attachScreenshot("TC-UI-HIST-EQ-007 — in-transit send remains after rejected delete");
            PlaywrightAssertions.assertThat(equipmentOperationRow(afterRejectedDelete, equipment, SENT)).isVisible();
        });
    }

    @Test
    @TestCaseId("TC-UI-HIST-EQ-008")
    @Story("Multi-location owner sees equipment history only for permitted locations")
    @Severity(SeverityLevel.BLOCKER)
    @Description("""
            Ephemeral owner має доступ до двох STORAGE-локацій A і B та відкриває
            «Історія операцій» у режимі «Всі локації».
            Обладнання з A і B має бути присутнє у відповіді API та таблиці;
            обладнання зі сторонньої локації C не повинно потрапляти ні в payload,
            ні в UI.
            """)
    public void multiLocationOwnerAllLocationsShowsEquipmentOnlyFromAllowedStorages() {
        StorageFixture storageFixture = new StorageFixture(testContext, apiExecutor);
        UserFixture userFixture = new UserFixture(testContext, apiExecutor);

        try {
            StorageResponse storageA = storageFixture.createUniqueStorage("hist-eq-mloc-a-");
            StorageResponse storageB = storageFixture.createUniqueStorage("hist-eq-mloc-b-");
            long forbiddenStorageId = primaryTestLocationId;

            EquipmentResponse equipmentA = Allure.step("API: створити обладнання на дозволеній локації A", () ->
                    equipmentFixture.createEquipmentOnStorage(
                            UserRole.ADMIN, storageA.getId(), categoryId));
            EquipmentResponse equipmentB = Allure.step("API: створити обладнання на дозволеній локації B", () ->
                    equipmentFixture.createEquipmentOnStorage(
                            UserRole.ADMIN, storageB.getId(), categoryId));
            EquipmentResponse forbiddenEquipment = Allure.step(
                    "API: створити контрольне обладнання на сторонній локації C", () ->
                            equipmentFixture.createEquipmentOnStorage(
                                    UserRole.ADMIN, forbiddenStorageId, categoryId));

            UserFixture.RestrictedOwnerUser owner = userFixture.createMultiLocationOwner(
                    getPlaywrightSessionProvider(),
                    java.util.List.of(storageA, storageB));
            apiExecutor.setSessionForRole(UserRole.ISOLATED_LOCATION_OWNER, owner.username(), owner.password());

            UserMeResponse me = userFixture.getMe(UserRole.ISOLATED_LOCATION_OWNER);
            assertThat(me.getAllowedStorageIds())
                    .as("Multi-location owner має доступ до обох ізольованих локацій")
                    .contains(storageA.getId(), storageB.getId());
            assertThat(me.getAllowedStorageIds())
                    .as("Стороння локація не повинна входити в allowedStorageIds")
                    .doesNotContain(forbiddenStorageId);

            Allure.parameter("ownerUsername", owner.username());
            Allure.parameter("allowedStorageA", storageA.getId());
            Allure.parameter("allowedStorageB", storageB.getId());
            Allure.parameter("forbiddenStorageC", forbiddenStorageId);
            Allure.parameter("equipmentA", equipmentA.getInventoryNumber());
            Allure.parameter("equipmentB", equipmentB.getInventoryNumber());
            Allure.parameter("forbiddenEquipment", forbiddenEquipment.getInventoryNumber());

            injectSessionCookies(
                    getPlaywrightSessionProvider().getSession(
                            owner.username(), owner.password()),
                    sessionCookieDomain());
            injectWorkspaceView(owner.username(), "all");

            OperationHistoryTabsPage historyPage = new OperationHistoryTabsPage(page);
            Response equipmentHistoryResponse = openEquipmentHistory(historyPage, "усі доступні локації");

            String payload = equipmentHistoryResponse.text();
            Allure.addAttachment("GET equipment history — all locations", "application/json", payload);

            Allure.step("Перевірити location scope у відповіді API", () -> {
                assertThat(payload)
                        .as("API history має містити обладнання з дозволеної локації A")
                        .contains(equipmentA.getInventoryNumber());
                assertThat(payload)
                        .as("API history має містити обладнання з дозволеної локації B")
                        .contains(equipmentB.getInventoryNumber());
                assertThat(payload)
                        .as("API history не повинна розкривати обладнання зі сторонньої локації C")
                        .doesNotContain(forbiddenEquipment.getInventoryNumber());
            });

            Allure.step("Перевірити location scope у таблиці обладнання", () -> {
                historyPage.attachScreenshot("TC-UI-HIST-EQ-008 — multi-owner all locations");
                PlaywrightAssertions.assertThat(historyPage.equipmentRow(equipmentA.getInventoryNumber())).isVisible();
                PlaywrightAssertions.assertThat(historyPage.equipmentRow(equipmentB.getInventoryNumber())).isVisible();
                PlaywrightAssertions.assertThat(equipmentRow(historyPage, forbiddenEquipment)).hasCount(0);
            });
        } finally {
            try {
                apiExecutor.restoreDefaultSessionForRole(UserRole.ISOLATED_LOCATION_OWNER);
            } catch (RuntimeException e) {
                log.warn("Could not evict ephemeral multi-owner session: {}", e.getMessage());
            }
            try {
                userFixture.deactivateTrackedUsers();
            } finally {
                storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
            }
        }
    }

    private OperationHistoryTabsPage openEquipmentHistory(String workspace) {
        var historyPage = new OperationHistoryTabsPage(page);
        openEquipmentHistory(historyPage, workspace);
        return historyPage;
    }

    private Response openEquipmentHistory(OperationHistoryTabsPage historyPage, String workspace) {
        return Allure.step("Відкрити вкладку «Обладнання» в історії операцій — " + workspace, () -> {
            Response response = page.waitForResponse(
                    reply -> "GET".equals(reply.request().method())
                            && URI.create(reply.url()).getPath().endsWith("/api/v1/equipment/history"),
                    () -> historyPage.open().select(EQUIPMENT));
            assertThat(response.status()).as("HTTP GET %s", response.url()).isEqualTo(200);
            historyPage.waitForEquipmentHistory();
            return response;
        });
    }

    private void assertEquipmentSummary(OperationHistoryTabsPage historyPage, EquipmentResponse equipment, String label) {
        PlaywrightAssertions.assertThat(historyPage.summaryCard(label)).containsText(equipment.getName());
    }

    private Locator equipmentRow(OperationHistoryTabsPage historyPage, EquipmentResponse equipment) {
        return historyPage.equipmentRow(equipment.getName()).or(historyPage.equipmentRow(equipment.getInventoryNumber()));
    }

    private Locator equipmentOperationRow(OperationHistoryTabsPage historyPage, EquipmentResponse equipment, String label) {
        return equipmentRow(historyPage, equipment).filter(new Locator.FilterOptions()
                .setHas(page.getByText(label, new Page.GetByTextOptions().setExact(true))));
    }

    private void reopenWithSession(UserRole role, long selectedStorageId) {
        injectRoleSession(role, selectedStorageId);
        if (page != null && !page.isClosed()) {
            page.close();
        }
        page = browserContext.newPage();
    }

    private void injectRoleSession(UserRole role, long selectedStorageId) {
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        injectWorkspaceView(role, selectedStorageId);
    }
}
