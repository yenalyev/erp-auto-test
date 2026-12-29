package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.enums.RelocationState;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.models.request.EquipmentRelocationSendEditRequest;
import com.erp.models.response.EquipmentHistoryResponse;
import com.erp.fixtures.EquipmentFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.pages.EmployeeListPage;
import com.erp.pages.EquipmentCreatePage;
import com.erp.pages.EquipmentDetailDialog;
import com.erp.pages.EquipmentListPage;
import com.erp.pages.RelocationPage;
import com.erp.pages.RelocationUpdateOutputPage;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Equipment")
@Feature("REQ-EQU-004 Unit history dialog")
public class EquipmentUnitHistoryUiTest extends BaseUITest {

    private EquipmentFixture equipmentFixture;
    private RelocationFixture relocationFixture;
    private StorageFixture storageFixture;
    private long primaryTestLocationId;
    private long secondaryTestLocationId;
    private String primaryTestLocationName;
    private String secondaryTestLocationName;
    private String categoryName;
    private String supplierName;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        RelocationFixture relocationFixture = new RelocationFixture(testContext, apiExecutor);
        relocationFixture.prepareContext();
        this.relocationFixture = relocationFixture;
        equipmentFixture = new EquipmentFixture(testContext, apiExecutor);
        storageFixture = new StorageFixture(testContext, apiExecutor);
        equipmentFixture.prepareCategoryContext();
        primaryTestLocationId = ConfigProvider.getPrimaryTestLocationId();
        secondaryTestLocationId = ConfigProvider.getSecondaryTestLocationId();
        Long categoryId = testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID);
        Long supplierId = testContext.get(ContextKey.RELOCATION_SUPPLIER_ID);
        categoryName = equipmentFixture.resolveCategoryName(categoryId);
        supplierName = equipmentFixture.resolveSupplierName(supplierId);
        primaryTestLocationName = storageFixture.getById(UserRole.ADMIN, primaryTestLocationId).getName();
        secondaryTestLocationName = storageFixture.getById(UserRole.ADMIN, secondaryTestLocationId).getName();
    }

    @Test
    @TestCaseId("TC-UI-EQ-HIST-001")
    @Story("Unit history after create from supplier")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після UI-створення обладнання з постачальником діалог одиниці
            показує секцію «Історія» з операцією «Додано» або «Отримано».
            """)
    public void unitHistoryShowsAddedOrReceivedAfterCreate() {
        String name = uniqueEquipmentName();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        EquipmentListPage list = Allure.step("UI: створити обладнання з постачальником", () ->
                createEquipmentViaUi(name));

        Allure.parameter("equipmentName", name);

        EquipmentDetailDialog dialog = Allure.step("Відкрити діалог одиниці на /equipment", () ->
                list.openUnitDialog(name));

        Allure.step("Перевірити секцію «Історія»", () -> {
            dialog.attachScreenshot("TC-UI-EQ-HIST-001 — unit history after create");
            assertThat(dialog.isHistorySectionVisible())
                    .as("Секція «Історія» має бути видима")
                    .isTrue();
            assertThat(dialog.hasOperation(EquipmentDetailDialog.OP_ADDED)
                    || dialog.hasOperation(EquipmentDetailDialog.OP_RECEIVED))
                    .as("У «Історія» має бути «Додано» або «Отримано»")
                    .isTrue();
        });
    }

    @Test
    @TestCaseId("TC-UI-EQ-HIST-002")
    @Story("Unit history after send and FINISHED")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після UI send storage→storage і «Прийняти» (FINISHED) діалог одиниці
            на складі отримувача показує «Відправлено» та вхідну «Отримано» або «Додано».
            """)
    public void unitHistoryShowsSentAndReceivedAfterRelocation() {
        String name = uniqueEquipmentName();
        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        Allure.step("UI: створити обладнання і передати між створеними локаціями", () -> {
            createEquipmentViaUi(name);
            sendToOwner2(name);
        });

        Allure.parameter("equipmentName", name);

        reopenWithSession(UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocationId);
        Allure.step("UI: отримувач приймає видачу на «В дорозі»", () ->
                new RelocationPage(page).open().openInTransitTab().selectEquipmentType()
                        .openAcceptDialog(name).confirmAcceptDialog());

        EquipmentDetailDialog dialog = Allure.step("Відкрити діалог одиниці на складі отримувача", () ->
                new EquipmentListPage(page)
                        .openForStorage(secondaryTestLocationId)
                        .openUnitDialog(name));

        Allure.step("Перевірити типи операцій у «Історія»", () -> {
            dialog.attachScreenshot("TC-UI-EQ-HIST-002 — unit history after send+FINISHED");
            assertThat(dialog.isHistorySectionVisible()).isTrue();
            assertThat(dialog.hasOperation(EquipmentDetailDialog.OP_SENT))
                    .as("У «Історія» має бути «Відправлено»")
                    .isTrue();
            assertThat(dialog.hasOperation(EquipmentDetailDialog.OP_RECEIVED)
                    || dialog.hasOperation(EquipmentDetailDialog.OP_ADDED))
                    .as("У «Історія» має бути вхідна операція «Отримано» або «Додано»")
                    .isTrue();
        });
    }

    @Test
    @TestCaseId("TC-UI-EQ-HIST-003")
    @Story("Assignment history after assign")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після UI-закріплення обладнання за співробітником діалог показує
            операцію «Закріплено» з позивним у загальній історії (CPMA-1235).
            """)
    public void assignmentHistoryShowsEmployeeAfterAssign() {
        String callSign = "ui-eq-hist-emp-" + (System.currentTimeMillis() % 1_000_000);
        String name = uniqueEquipmentName();

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        Allure.step("UI: створити співробітника", () ->
                new EmployeeListPage(page)
                        .openForStorage(primaryTestLocationId)
                        .createEmployee(callSign, primaryTestLocationName));

        Allure.step("UI: створити обладнання", () -> createEquipmentViaUi(name));

        Allure.parameter("equipmentName", name);
        Allure.parameter("callSign", callSign);

        EquipmentDetailDialog dialog = Allure.step("Відкрити діалог і закріпити за співробітником", () -> {
            EquipmentDetailDialog opened = new EquipmentListPage(page)
                    .openForStorage(primaryTestLocationId)
                    .openUnitDialog(name);
            opened.assignTo(callSign);
            return opened;
        });

        Allure.step("Перевірити операцію закріплення та поточного співробітника", () -> {
            dialog.attachScreenshot("TC-UI-EQ-HIST-003 — assignment history");
            assertThat(dialog.isHistorySectionVisible())
                    .as("Загальна історія операцій має бути видима")
                    .isTrue();
            assertThat(dialog.operationContains(EquipmentDetailDialog.OP_ASSIGNED, callSign))
                    .as("Операція «Закріплено» має містити позивний співробітника")
                    .isTrue();
            assertThat(dialog.currentAssignee()).isEqualTo(callSign);
        });
    }

    @Test
    @TestCaseId("TC-UI-EQ-HIST-004")
    @Story("Unit history after return from assignee")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після UI-повернення закріпленого обладнання діалог одиниці показує «Повернено»
            у «Історія», зберігає операцію закріплення та більше не має поточного співробітника.
            """)
    public void unitHistoryShowsReturnedAfterAssignmentReturn() {
        String callSign = "ui-eq-hist-ret-" + (System.currentTimeMillis() % 1_000_000);
        String note = "ui-eq-hist-004-return";
        String name = uniqueEquipmentName();

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        Allure.step("UI: створити співробітника і обладнання", () -> {
            new EmployeeListPage(page)
                    .openForStorage(primaryTestLocationId)
                    .createEmployee(callSign, primaryTestLocationName);
            createEquipmentViaUi(name);
        });

        Allure.parameter("equipmentName", name);
        Allure.parameter("callSign", callSign);

        EquipmentDetailDialog dialog = Allure.step("UI: закріпити за співробітником і повернути", () -> {
            EquipmentDetailDialog opened = new EquipmentListPage(page)
                    .openForStorage(primaryTestLocationId)
                    .openUnitDialog(name);
            opened.assignTo(callSign);
            return opened.returnFromAssignee(note);
        });

        Allure.step("Перевірити «Повернено» в «Історія» і закриття закріплення", () -> {
            dialog.attachScreenshot("TC-UI-EQ-HIST-004 — returned from assignee");
            assertThat(dialog.hasOperation(EquipmentDetailDialog.OP_ASSIGNED))
                    .as("«Закріплено» має лишитися в «Історія»")
                    .isTrue();
            assertThat(dialog.hasOperation(EquipmentDetailDialog.OP_RETURNED))
                    .as("Після повернення в «Історія» має бути «Повернено»")
                    .isTrue();
            assertThat(dialog.operationContains(EquipmentDetailDialog.OP_ASSIGNED, callSign))
                    .as("Операція закріплення за співробітником має лишитися в історії")
                    .isTrue();
            assertThat(dialog.currentAssignee())
                    .as("Після повернення поточний співробітник відсутній").isIn("—", "Закріпити…");
        });
    }

    @Test
    @TestCaseId("TC-UI-EQ-HIST-005")
    @Story("Unit history shows edited send description")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після UI edit send (форма шле version з payload) унікальний опис видимий у діалозі одиниці.

            Відомий дефект: GET /equipment/{id}/history віддає i18n message, не description переміщення;
            updateSend історію не оновлює. Очікувана поведінка (REQ-EQU-004 AC-03): новий опис у «Історія».
            """)
    public void unitHistoryShowsEditedSendDescription() {
        String marker = "ui-eq-unit-edit-" + (System.currentTimeMillis() % 1_000_000);
        String name = uniqueEquipmentName();

        injectRoleSession(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId);
        page = browserContext.newPage();

        Allure.step("UI: створити обладнання і передати між створеними локаціями", () -> {
            createEquipmentViaUi(name);
            sendToOwner2(name);
        });

        Allure.parameter("equipmentName", name);
        Allure.parameter("editMarker", marker);

        Allure.step("UI: редагувати видачу на «В дорозі» — примітки з актуальним version", () -> {
            var relocation = relocationFixture.waitUntilInTransitReadyForEditByEquipment(
                    UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocationId, name);
            RelocationPage journal = new RelocationPage(page).open().openInTransitTab().selectEquipmentType();
            RelocationUpdateOutputPage form = journal.clickEditSendInRow(relocation.getId(), name);
            form.attachScreenshot("TC-UI-EQ-HIST-005 — edit send form");
            form.fillDescription(marker).submitVersionedEquipmentSend();
        });

        EquipmentDetailDialog dialog = Allure.step("Відкрити діалог одиниці (статус «В дорозі»)", () ->
                new EquipmentListPage(page)
                        .openForStorage(primaryTestLocationId)
                        .includeStatus("В дорозі")
                        .openUnitDialog(name));

        Allure.step("Перевірити оновлений опис у «Історія»", () -> {
            dialog.attachScreenshot("TC-UI-EQ-HIST-005 — edited description in unit history");
            assertThat(dialog.isHistorySectionVisible()).isTrue();
            assertThat(dialog.historyContains(marker))
                    .as("У «Історія» має бути оновлений опис переміщення")
                    .isTrue();
        });
    }

    @Test
    @TestCaseId("TC-UI-EQ-HIST-006")
    @Story("Cancelled send removes Відправлено from unit history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після скасування непідтвердженого передавання діалог одиниці не показує «Відправлено».
            «Додано» лишається.

            AC-04: скасоване передавання не лишає «Відправлено» в історії.
            """)
    public void cancelledSendRemovesSentFromUnitHistory() {
        var equipment = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocationId, testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID));
        String name = equipment.getName();
        var relocation = equipmentFixture.sendEquipment(
                UserRole.ADMIN, primaryTestLocationId, secondaryTestLocationId, equipment.getId());

        injectRoleSession(UserRole.ADMIN, primaryTestLocationId);
        page = browserContext.newPage();

        Allure.parameter("equipmentName", name);

        equipmentFixture.resolveEquipment(
                UserRole.ADMIN, relocation.getId(), primaryTestLocationId, RelocationState.RETURNED);

        EquipmentDetailDialog dialog = Allure.step("Відкрити діалог одиниці на /equipment", () ->
                new EquipmentListPage(page)
                        .openForStorage(primaryTestLocationId)
                        .openUnitDialog(name));

        Allure.step("Перевірити, що «Відправлено» немає, «Додано» є", () -> {
            dialog.attachScreenshot("TC-UI-EQ-HIST-006 — no sent entry after cancellation");
            assertThat(dialog.isHistorySectionVisible()).isTrue();
            assertThat(dialog.hasOperation(EquipmentDetailDialog.OP_ADDED)
                    || dialog.hasOperation(EquipmentDetailDialog.OP_RECEIVED))
                    .as("«Додано»/«Отримано» має лишитися")
                    .isTrue();
            assertThat(dialog.operationCount(EquipmentDetailDialog.OP_SENT))
                    .as("Після скасування відправлення «Відправлено» не має бути")
                    .isZero();
        });
    }

    @Test
    @TestCaseId("TC-UI-EQ-HIST-007")
    @Story("Edit send does not duplicate Відправлено in unit history")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Редагування не дублює «Відправлено», а після скасування діалог одиниці не показує це відправлення.

            AC-04: після редагування є лише один запис, після скасування — жодного.
            """)
    public void editSendDoesNotDuplicateSentInUnitHistory() {
        var equipment = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocationId, testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID));
        String name = equipment.getName();
        var relocation = equipmentFixture.sendEquipment(
                UserRole.ADMIN, primaryTestLocationId, secondaryTestLocationId, equipment.getId());

        injectRoleSession(UserRole.ADMIN, primaryTestLocationId);
        page = browserContext.newPage();

        Allure.parameter("equipmentName", name);

        EquipmentRelocationSendEditRequest edit = EquipmentRelocationSendEditRequest.builder()
                .toStorageId(secondaryTestLocationId)
                .equipmentIds(List.of(equipment.getId()))
                .date(LocalDate.now())
                .description("Змінений опис передавання")
                .build();
        equipmentFixture.editLatestEquipmentSend(UserRole.ADMIN, relocation, primaryTestLocationId, edit);
        List<EquipmentHistoryResponse> beforeCancel = apiExecutor.execute(
                ApiEndpointDefinition.EQUIPMENT_GET_UNIT_HISTORY, UserRole.ADMIN, null, equipment.getId())
                .jsonPath().getList("$", EquipmentHistoryResponse.class);
        assertThat(beforeCancel.stream().filter(item -> "SENT".equals(item.getOperation())).count())
                .as("Редагування не дублює відправлення в історії")
                .isEqualTo(1);
        equipmentFixture.resolveEquipment(
                UserRole.ADMIN, relocation.getId(), primaryTestLocationId, RelocationState.RETURNED);

        EquipmentDetailDialog dialog = Allure.step("Відкрити діалог одиниці на /equipment", () ->
                new EquipmentListPage(page)
                        .openForStorage(primaryTestLocationId)
                        .openUnitDialog(name));

        Allure.step("Перевірити, що «Відправлено» не задубльоване", () -> {
            dialog.attachScreenshot("TC-UI-EQ-HIST-007 — no sent entry after edited transfer cancellation");
            assertThat(dialog.isHistorySectionVisible()).isTrue();
            assertThat(dialog.operationCount(EquipmentDetailDialog.OP_SENT))
                    .as("Після скасування редагованого відправлення «Відправлено» не має бути")
                    .isZero();
        });
    }

    private String uniqueEquipmentName() {
        return "ui-eq-hist-" + (System.currentTimeMillis() % 1_000_000);
    }

    private EquipmentListPage createEquipmentViaUi(String name) {
        return new EquipmentCreatePage(page)
                .openForStorage(primaryTestLocationId)
                .ensureSupplier(supplierName)
                .fillItem(0, name, categoryName)
                .selectProvider(0, "МОУ")
                .submitAll(1);
    }

    private void sendToOwner2(String equipmentName) {
        new EquipmentListPage(page)
                .openForStorage(primaryTestLocationId)
                .selectGroupByName(equipmentName)
                .sendSelectedTo(secondaryTestLocationName);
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
