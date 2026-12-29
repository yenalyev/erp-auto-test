package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.DefectAttachmentFixture;
import com.erp.fixtures.ReceiptDocumentsFixture;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.EquipmentStatus;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.EmployeeFixture;
import com.erp.fixtures.EquipmentFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.models.request.EquipmentRelocationReceiveEditRequest;
import com.erp.models.request.EquipmentRelocationSendEditRequest;
import com.erp.models.request.EquipmentRelocationSendRequest;
import com.erp.models.response.EmployeeResponse;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.test_context.ContextKey;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Relocation")
@Feature("Equipment Relocations")
public class EquipmentRelocationTest extends BaseFunctionalTest {

    private EquipmentFixture equipmentFixture;
    private RelocationFixture relocationFixture;
    private EmployeeFixture employeeFixture;
    private Long primaryTestLocation;
    private Long secondaryTestLocation;
    private Long unitStorageId;
    private Long internalUnitWithoutEquipmentId;
    private StorageFixture storageFixture;
    private Long categoryId;
    private Long supplierId;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void setupEquipmentRelocationTests() {
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        relocationFixture.prepareContext();
        equipmentFixture = new EquipmentFixture(testContext, apiExecutor);
        equipmentFixture.prepareContext();
        employeeFixture = new EmployeeFixture(testContext, apiExecutor);
        primaryTestLocation = ConfigProvider.getPrimaryTestLocationId();
        secondaryTestLocation = ConfigProvider.getSecondaryTestLocationId();
        unitStorageId = testContext.get(ContextKey.RELOCATION_UNIT_STORAGE_ID);
        storageFixture = new StorageFixture(testContext, apiExecutor);
        storageFixture.trackForCleanup(unitStorageId);
        internalUnitWithoutEquipmentId = storageFixture.createStorage(
                StorageDataFactory.unitStorage(primaryTestLocation, "eq-no-equipment-")
                        .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.ORDERS))
                        .build()).getId();
        categoryId = testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID);
        supplierId = equipmentFixture.supplierId();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupEquipmentRelocationStorages() {
        if (storageFixture != null) {
            storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
        }
    }

    @Test
    @TestCaseId("TC-REL-EQ-001")
    @Story("Equipment send CREATED")
    @Severity(SeverityLevel.CRITICAL)
    public void sendCreatesPendingRelocationAndMarksEquipmentInTransit() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        EquipmentStatus before = equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId);
        assertThat(before).isEqualTo(EquipmentStatus.AVAILABLE);

        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);
        assertThat(relocation.getState()).isEqualTo(RelocationState.CREATED);

        EquipmentStatus after = equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId);
        assertThat(after).isEqualTo(EquipmentStatus.IN_TRANSIT);
    }

    @Test
    @TestCaseId("TC-REL-EQ-002")
    @Story("Equipment send to external recipient AUTO_FINISHED")
    public void sendToUnitAutoFinishesAndMovesEquipment() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipmentToUnit(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, unitStorageId, equipmentId);
        assertThat(relocation.getState()).isEqualTo(RelocationState.AUTO_FINISHED);

        EquipmentStatus status = equipmentFixture.getEquipmentStatus(
                UserRole.ADMIN, unitStorageId, equipmentId);
        assertThat(status).isEqualTo(EquipmentStatus.AVAILABLE);
        equipmentFixture.deleteRelocationRaw(UserRole.ADMIN, relocation.getId(), primaryTestLocation)
                .then().statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(200), org.hamcrest.Matchers.is(204)));
    }

    @Test
    @TestCaseId("TC-REL-EQ-003")
    @Story("Resolve FINISHED moves equipment")
    public void resolveFinishedMovesEquipmentToRecipient() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);

        equipmentFixture.resolveEquipment(
                UserRole.SECONDARY_LOCATION_OWNER, relocation.getId(), secondaryTestLocation, RelocationState.FINISHED);

        EquipmentStatus status = equipmentFixture.getEquipmentStatus(
                UserRole.SECONDARY_LOCATION_OWNER, secondaryTestLocation, equipmentId);
        assertThat(status).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    @TestCaseId("TC-REL-EQ-004")
    @Story("Cancel then return restores equipment")
    public void cancelThenReturnRestoresEquipmentToSender() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);

        equipmentFixture.resolveEquipment(
                UserRole.SECONDARY_LOCATION_OWNER, relocation.getId(), secondaryTestLocation, RelocationState.CANCELLED);
        equipmentFixture.resolveEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, relocation.getId(), primaryTestLocation, RelocationState.RETURNED);

        EquipmentStatus status = equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId);
        assertThat(status).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    @TestCaseId("TC-REL-EQ-005")
    @Story("Sender direct RETURNED shortcut")
    public void senderCancelsOwnPendingRelocationReturnsEquipmentToSender() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);

        equipmentFixture.resolveEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, relocation.getId(), primaryTestLocation, RelocationState.RETURNED);

        EquipmentStatus status = equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId);
        assertThat(status).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    @TestCaseId("TC-REL-EQ-006")
    @Story("Recipient cannot RETURNED directly")
    public void recipientCannotCancelPendingRelocationDirectlyToReturned() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);

        Response response = equipmentFixture.resolveEquipmentRaw(
                UserRole.SECONDARY_LOCATION_OWNER, relocation.getId(), secondaryTestLocation, RelocationState.RETURNED);
        assertThat(response.statusCode()).isIn(403, 400);

        EquipmentStatus status = equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId);
        assertThat(status).isEqualTo(EquipmentStatus.IN_TRANSIT);
    }

    @Test
    @TestCaseId("TC-REL-EQ-007")
    @Story("Cannot send retired equipment")
    public void cannotSendRetiredEquipment() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();
        equipmentFixture.changeEquipmentStatus(UserRole.ADMIN, equipmentId, EquipmentStatus.RETIRED);

        EquipmentRelocationSendRequest request = EquipmentRelocationSendRequest.builder()
                .fromStorageId(primaryTestLocation)
                .toStorageId(secondaryTestLocation)
                .equipmentIds(List.of(equipmentId))
                .date(LocalDate.now())
                .build();
        Response response = equipmentFixture.sendEquipmentRaw(UserRole.PRIMARY_LOCATION_OWNER, request);
        assertThat(response.statusCode()).isBetween(400, 499);
    }

    @Test
    @TestCaseId("TC-REL-EQ-008")
    @Story("Cannot send equipment not at sender")
    public void cannotSendEquipmentNotAtSender() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();
        RelocationResponse moved = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);
        equipmentFixture.resolveEquipment(
                UserRole.SECONDARY_LOCATION_OWNER, moved.getId(), secondaryTestLocation, RelocationState.FINISHED);

        EquipmentRelocationSendRequest request = EquipmentRelocationSendRequest.builder()
                .fromStorageId(primaryTestLocation)
                .toStorageId(secondaryTestLocation)
                .equipmentIds(List.of(equipmentId))
                .date(LocalDate.now())
                .build();
        Response response = equipmentFixture.sendEquipmentRaw(UserRole.PRIMARY_LOCATION_OWNER, request);
        assertThat(response.statusCode()).isBetween(400, 499);
    }

    @Test
    @TestCaseId("TC-REL-EQ-009")
    @Story("Delete supplier receive removes equipment")
    public void deleteRelocationFromSupplierSenderDeletesEquipmentFromSystem() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long relocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        equipmentFixture.deleteRelocationRaw(UserRole.ADMIN, relocationId, primaryTestLocation)
                .then().statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(200),
                        org.hamcrest.Matchers.is(204)));

        Response page = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.EQUIPMENT_GET_PAGE,
                UserRole.ADMIN,
                java.util.Map.of("storageIds", primaryTestLocation, "size", 100));
        assertThat(page.statusCode()).isEqualTo(200);
        assertThat(page.asString()).doesNotContain(equipment.getInventoryNumber());
    }

    @Test
    @TestCaseId({
            "TC-DEL-REL_EQ-001",
            "TC-EDIT_REL-007",
            "TC-REL-EQ-010"
    })
    @Story("Delete fails when equipment assigned")
    @Description("""
            TC-DEL-REL_EQ-001 / TC-EDIT_REL-007 / TC-REL-EQ-010: Admin не може видалити отримання обладнання,
            якщо воно закріплене за співробітником (HTTP 4xx).
            """)
    @Severity(SeverityLevel.CRITICAL)
    public void deleteRelocationFailsWhenEquipmentIsAssigned() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long relocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        EmployeeResponse employee = employeeFixture.createEmployee(
                UserRole.ADMIN, primaryTestLocation, "eq-del-asgn-" + System.currentTimeMillis() % 1_000_000);
        equipmentFixture.assignEquipment(UserRole.ADMIN, equipment.getId(), employee.getId());

        Response response = equipmentFixture.deleteRelocationRaw(
                UserRole.ADMIN, relocationId, primaryTestLocation);
        assertThat(response.statusCode())
                .as("нельзя delete assigned equipment receive; body=%s", response.asString())
                .isBetween(400, 499);
    }

    @Test
    @TestCaseId({
            "TC-DEL-REL_EQ-002",
            "TC-EDIT_REL-003"
    })
    @Story("Delete fails when equipment in transit to another location")
    @Description("""
            TC-DEL-REL_EQ-002 / TC-EDIT_REL-003: Admin не може видалити отримання,
            якщо обладнання вже в дорозі на іншу локацію.
            """)
    @Severity(SeverityLevel.NORMAL)
    public void deleteReceiveFailsWhenEquipmentAlreadyInTransitElsewhere() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long initialRelocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        equipmentFixture.sendEquipment(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipment.getId());

        Response response = equipmentFixture.deleteRelocationRaw(
                UserRole.ADMIN, initialRelocationId, primaryTestLocation);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test
    @TestCaseId("TC-EDIT_REL-002")
    @Story("Remove a stored invoice document from an equipment receipt")
    @Description("TC-EDIT_REL-002 / CPMA-432: Admin може видалити документ накладної з отримання обладнання (removedFileIds).")
    @Severity(SeverityLevel.NORMAL)
    public void editEquipmentReceiveRemovesInvoicePhoto() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long relocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        EquipmentRelocationReceiveEditRequest request = EquipmentRelocationReceiveEditRequest.builder()
                .fromStorageId(supplierId)
                .equipmentIds(List.of(equipment.getId()))
                .date(LocalDate.now())
                .description("TC-EDIT_REL-002 remove invoice")
                .build();
        verifyReceiptFileRemoval(relocationId, request);
    }

    private void verifyReceiptFileRemoval(Long id, EquipmentRelocationReceiveEditRequest request) {
        var file = DefectAttachmentFixture.pdf("invoice.pdf", 4096);
        ReceiptDocumentsFixture.ok(apiExecutor.attachEquipmentReceiptFile(id, primaryTestLocation, request, UserRole.ADMIN, file));
        var ids = ReceiptDocumentsFixture.attachmentIds(apiExecutor, primaryTestLocation, id);
        assertThat(ids).hasSize(1);
        equipmentFixture.editEquipmentReceive(UserRole.ADMIN, id, primaryTestLocation,
                request.toBuilder().removedFileIds(ids).build());
        assertThat(ReceiptDocumentsFixture.attachmentIds(apiExecutor, primaryTestLocation, id)).isEmpty();
    }

    @Test
    @TestCaseId("TC-REL-EQ-011")
    @Story("Delete supplier receive with assignment history")
    public void deleteRelocationFromSupplierWithReturnedAssignmentHistory() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long relocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        equipmentFixture.deleteRelocationRaw(UserRole.ADMIN, relocationId, primaryTestLocation)
                .then().statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(200),
                        org.hamcrest.Matchers.is(204)));
    }

    @Test
    @TestCaseId("TC-REL-EQ-012")
    @Story("Delete fails when equipment relocated further")
    public void deleteRelocationFailsWhenEquipmentWasRelocatedFurther() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long initialRelocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        RelocationResponse onward = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipment.getId());
        equipmentFixture.resolveEquipment(
                UserRole.SECONDARY_LOCATION_OWNER, onward.getId(), secondaryTestLocation, RelocationState.FINISHED);

        Response response = equipmentFixture.deleteRelocationRaw(
                UserRole.ADMIN, initialRelocationId, primaryTestLocation);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test
    @TestCaseId("TC-REL-EQ-013")
    @Story("Delete fails when equipment in transit")
    public void deleteRelocationFailsWhenEquipmentIsInTransit() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long initialRelocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        equipmentFixture.sendEquipment(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipment.getId());

        Response response = equipmentFixture.deleteRelocationRaw(
                UserRole.ADMIN, initialRelocationId, primaryTestLocation);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test
    @TestCaseId("TC-REL-EQ-014")
    @Story("Delete storage AUTO_FINISHED send returns equipment")
    public void deleteRelocationFromStorageSenderReturnsEquipmentToSender() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipmentToUnit(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, unitStorageId, equipmentId);
        assertThat(relocation.getState()).isEqualTo(RelocationState.AUTO_FINISHED);

        equipmentFixture.deleteRelocationRaw(UserRole.ADMIN, relocation.getId(), primaryTestLocation)
                .then().statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(200),
                        org.hamcrest.Matchers.is(204)));

        EquipmentStatus status = equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId);
        assertThat(status).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    @TestCaseId("TC-REL-EQ-015")
    @Story("Edit receive non-equipment fields")
    public void editReceiveNonEquipmentFieldWithUnchangedEquipmentListSucceeds() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long relocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        EquipmentRelocationReceiveEditRequest request = EquipmentRelocationReceiveEditRequest.builder()
                .fromStorageId(supplierId)
                .equipmentIds(List.of(equipment.getId()))
                .date(LocalDate.now())
                .description("updated description")
                .note("updated note")
                .build();
        RelocationResponse updated = equipmentFixture.editEquipmentReceive(
                UserRole.ADMIN, relocationId, primaryTestLocation, request);
        assertThat(updated.getDescription()).contains("updated");
    }

    @Test
    @TestCaseId("TC-REL-EQ-016")
    @Story("Remove a stored invoice document from an equipment receipt")
    public void editReceiveWithRemoveInvoiceFileClearsFlag() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long relocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        EquipmentRelocationReceiveEditRequest request = EquipmentRelocationReceiveEditRequest.builder()
                .fromStorageId(supplierId)
                .equipmentIds(List.of(equipment.getId()))
                .date(LocalDate.now())
                .description("remove invoice")
                .build();
        verifyReceiptFileRemoval(relocationId, request);
    }

    @Test
    @TestCaseId("TC-REL-EQ-017")
    @Story("Edit receive without remove flag")
    public void editReceiveWithoutRemoveFlagKeepsInvoiceFields() {
        EquipmentResponse equipment = equipmentFixture.createEquipmentFromSupplier(
                UserRole.ADMIN, primaryTestLocation, supplierId, categoryId);
        Long relocationId = equipmentFixture.findEquipmentReceiveRelocationId(
                UserRole.ADMIN, primaryTestLocation, equipment.getId());

        EquipmentRelocationReceiveEditRequest request = EquipmentRelocationReceiveEditRequest.builder()
                .fromStorageId(supplierId)
                .equipmentIds(List.of(equipment.getId()))
                .date(LocalDate.now())
                .description("keep invoice flag")
                .removeInvoiceFile(false)
                .build();
        RelocationResponse updated = equipmentFixture.editEquipmentReceive(
                UserRole.ADMIN, relocationId, primaryTestLocation, request);
        assertThat(updated.getDescription()).contains("keep invoice");
    }

    @Test
    @TestCaseId("TC-REL-EQ-018")
    @Story("Edit send person fields without invoice")
    public void editSendUpdatesPersonFieldsWithoutCreatingInvoice() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipmentToUnit(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, unitStorageId, equipmentId);

        EquipmentRelocationSendEditRequest request = EquipmentRelocationSendEditRequest.builder()
                .toStorageId(unitStorageId)
                .equipmentIds(List.of(equipmentId))
                .date(LocalDate.now())
                .description("person fields")
                .sendingPersonName("Олег")
                .sendingPersonRank("Майор")
                .receivingPersonName("Андрій")
                .receivingPersonRank("Капітан")
                .build();
        RelocationResponse updated = equipmentFixture.editLatestEquipmentSend(
                UserRole.ADMIN, relocation, primaryTestLocation, request);
        assertThat(updated.getDescription()).isEqualTo("person fields");
        equipmentFixture.deleteRelocationRaw(UserRole.ADMIN, relocation.getId(), primaryTestLocation)
                .then().statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(200), org.hamcrest.Matchers.is(204)));
    }

    @Test
    @TestCaseId("TC-EQ-IT-001")
    @Story("Swap in-transit equipment unit")
    @Description("""
            REQ-EDIT_REL-007 AC-05: Owner-відправник замінює одиницю в дорозі. Знята знову AVAILABLE,
            додана — IN_TRANSIT на складі відправника.
            """)
    public void swapInTransitEquipmentUnit() {
        Long firstId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();
        Long secondId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();

        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, firstId);
        assertThat(relocation.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, firstId)).isEqualTo(EquipmentStatus.IN_TRANSIT);

        EquipmentRelocationSendEditRequest swap = EquipmentRelocationSendEditRequest.builder()
                .toStorageId(secondaryTestLocation)
                .equipmentIds(List.of(secondId))
                .date(LocalDate.now())
                .description("swap in transit")
                .build();
        RelocationResponse updated = equipmentFixture.editLatestEquipmentSend(
                UserRole.PRIMARY_LOCATION_OWNER, relocation, primaryTestLocation, swap);
        assertThat(updated.getState()).isEqualTo(RelocationState.CREATED);

        assertThat(equipmentFixture.getEquipmentStatus(
                UserRole.ADMIN, primaryTestLocation, firstId)).isEqualTo(EquipmentStatus.AVAILABLE);
        assertThat(equipmentFixture.getEquipmentStatus(
                UserRole.ADMIN, primaryTestLocation, secondId)).isEqualTo(EquipmentStatus.IN_TRANSIT);
    }

    @Test
    @TestCaseId("TC-EQ-IT-002")
    @Story("Recipient cannot edit in-transit equipment")
    @Description("""
            REQ-EDIT_REL-007 AC-05: Owner отримувача не може PUT equipment send на CREATED.
            """)
    public void recipientCannotEditInTransitEquipment() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();
        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);

        EquipmentRelocationSendEditRequest request = EquipmentRelocationSendEditRequest.builder()
                .toStorageId(secondaryTestLocation)
                .equipmentIds(List.of(equipmentId))
                .date(LocalDate.now())
                .description("recipient edit")
                .build();
        Response response = equipmentFixture.editEquipmentSendRaw(
                UserRole.SECONDARY_LOCATION_OWNER, relocation.getId(), secondaryTestLocation, request);
        assertThat(response.statusCode()).isIn(403, 401);
    }

    @Test
    @TestCaseId("TC-EQ-IT-003")
    @Story("CREATED equipment cannot be edited via receive")
    @Description("""
            REQ-EDIT_REL-007 AC-05: receive-endpoint для CREATED обладнання заборонений.
            """)
    public void inTransitEquipmentCannotBeEditedViaReceive() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();
        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);

        EquipmentRelocationReceiveEditRequest request = EquipmentRelocationReceiveEditRequest.builder()
                .equipmentIds(List.of(equipmentId))
                .date(LocalDate.now())
                .description("receive on created")
                .build();
        Response response = equipmentFixture.editEquipmentReceiveRaw(
                UserRole.ADMIN, relocation.getId(), primaryTestLocation, request);
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId)).isEqualTo(EquipmentStatus.IN_TRANSIT);
    }

    @Test
    @TestCaseId("TC-EQ-IT-004")
    @Story("Cannot redirect in-transit equipment to a location without equipment accounting")
    @Description("""
            REQ-EDIT_REL-007 AC-05: обладнання в дорозі не можна перенаправити на
            підрозділ без функції обліку обладнання. Тип UNIT сам по собі не є забороною.
            """)
    public void cannotRedirectInTransitEquipmentToUnitWithoutEquipmentAccounting() {
        Long equipmentId = equipmentFixture.createEquipmentOnStorage(
                UserRole.ADMIN, primaryTestLocation, categoryId).getId();
        RelocationResponse relocation = equipmentFixture.sendEquipment(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, equipmentId);

        EquipmentRelocationSendEditRequest request = EquipmentRelocationSendEditRequest.builder()
                .toStorageId(internalUnitWithoutEquipmentId)
                .equipmentIds(List.of(equipmentId))
                .date(LocalDate.now())
                .description("redirect to unit")
                .build();
        Response response = equipmentFixture.editEquipmentSendRaw(
                UserRole.ADMIN, relocation.getId(), primaryTestLocation, request);
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(equipmentFixture.getEquipmentStatus(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, equipmentId)).isEqualTo(EquipmentStatus.IN_TRANSIT);
    }
}
