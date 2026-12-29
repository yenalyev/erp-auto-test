package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.enums.EquipmentProvider;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.models.request.EquipmentCreateRequest;
import com.erp.models.request.EquipmentRequest;
import com.erp.models.response.InventorySessionStatus;
import com.erp.test_context.ContextKey;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Створення обладнання без постачальника залежить від сесії
 * {@code /equipment-inventory/status} (не material inventory).
 */
@Slf4j
@Epic("Equipment")
@Feature("REQ-EQU-001 Equipment inventory")
public class EquipmentInventoryCreateTest extends BaseFunctionalTest {

    private InventoryFixture inventoryFixture;
    private Long storageId;
    private Long categoryId;
    private Boolean equipmentInventoryWasOpen;

    @BeforeClass(alwaysRun = true)
    public void setupEquipmentInventoryCreateTests() {
        EquipmentFixture equipmentFixture = new EquipmentFixture(testContext, apiExecutor);
        equipmentFixture.prepareCategoryContext();
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        storageId = ConfigProvider.getPrimaryTestLocationId();
        categoryId = testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID);
        assertThat(storageId).as("generated inventory location id").isNotNull();
        assertThat(categoryId).as("equipment category id").isNotNull();
    }

    @BeforeMethod(alwaysRun = true)
    public void snapshotEquipmentInventoryStatus() {
        InventorySessionStatus status = inventoryFixture.getEquipmentStatus(storageId, UserRole.ADMIN);
        equipmentInventoryWasOpen = Boolean.TRUE.equals(status.getOpen());
    }

    @AfterMethod(alwaysRun = true)
    public void restoreEquipmentInventoryStatus() {
        if (equipmentInventoryWasOpen == null) {
            return;
        }
        if (equipmentInventoryWasOpen) {
            inventoryFixture.openEquipmentSession(storageId);
        } else {
            inventoryFixture.ensureEquipmentClosed(storageId);
        }
    }

    @Test(priority = 10)
    @TestCaseId({
            "TC-EQU-001",
            "TC-EQU-004"
    })
    @Story("Owner can create equipment without supplier when inventory open")
    @Description("""
            Preconditions: Admin відкриває сесію інвентаризації обладнання на локації Owner 1.
            Client payload: POST /api/v1/equipment multipart без senderStorageId
            (storageId + items[name, serialNumber, categoryId, provider=VOLUNTEER]).
            Очікування: HTTP 2xx, обладнання створене
            (REQ-EQU-001 AC-03 / TC-EQU-004).
            """)
    @Severity(SeverityLevel.NORMAL)
    public void ownerCanCreateWithoutSupplierWhenEquipmentInventoryOpen() {
        Allure.step("Admin відкриває сесію інвентаризації обладнання", () ->
                inventoryFixture.openEquipmentSession(storageId));

        String suffix = String.valueOf(System.currentTimeMillis() % 1_000_000);
        EquipmentCreateRequest request = EquipmentCreateRequest.builder()
                .storageId(storageId)
                .items(List.of(EquipmentRequest.builder()
                        .name("erp-invopen-" + suffix)
                        .serialNumber("SN-INVOPEN-" + suffix)
                        .categoryId(categoryId)
                        .provider(EquipmentProvider.VOLUNTEER)
                        .build()))
                .build();

        Response response = Allure.step(
                "Owner POST обладнання без постачальника при відкритій сесії", () ->
                        apiExecutor.executeEquipmentCreate(request, UserRole.PRIMARY_LOCATION_OWNER));

        assertThat(response.statusCode())
                .as("create without supplier allowed when equipment inventory open; body=%s",
                        response.asString())
                .isBetween(200, 299);
        assertThat(EquipmentFixture.createdEquipment(response))
                .as("response should contain created equipment")
                .hasSize(1);
    }

    @Test(priority = 20)
    @TestCaseId("TC-EQU-003")
    @Story("Owner cannot create equipment without supplier when inventory closed")
    @Description("""
            Preconditions: Admin закриває сесію інвентаризації обладнання на локації Owner 1.
            Client payload: POST /api/v1/equipment multipart без senderStorageId
            (storageId + items[name, serialNumber, categoryId, provider=VOLUNTEER]).
            Очікування: HTTP 400, поле senderStorageId обов'язкове, поки сесія закрита
            (REQ-EQU-001 AC-04 / TC-EQU-003).
            """)
    @Severity(SeverityLevel.NORMAL)
    public void ownerCannotCreateWithoutSupplierWhenEquipmentInventoryClosed() {
        Allure.step("Admin закриває сесію інвентаризації обладнання", () ->
                inventoryFixture.ensureEquipmentClosed(storageId));

        String suffix = String.valueOf(System.currentTimeMillis() % 1_000_000);
        EquipmentCreateRequest request = EquipmentCreateRequest.builder()
                .storageId(storageId)
                .items(List.of(EquipmentRequest.builder()
                        .name("erp-nosup-" + suffix)
                        .serialNumber("SN-NOSUP-" + suffix)
                        .categoryId(categoryId)
                        .provider(EquipmentProvider.VOLUNTEER)
                        .build()))
                .build();

        Response response = Allure.step(
                "Owner POST обладнання без постачальника при закритій сесії", () ->
                        apiExecutor.executeEquipmentCreate(request, UserRole.PRIMARY_LOCATION_OWNER));

        assertThat(response.statusCode())
                .as("create without supplier rejected when equipment inventory closed; body=%s",
                        response.asString())
                .isEqualTo(400);
        assertThat(response.asString())
                .as("validation should mention senderStorageId")
                .containsIgnoringCase("senderStorageId");
    }

    @Test(priority = 30)
    @TestCaseId("TC-EQU-002")
    @Story("Owner cannot open/close equipment inventory session")
    @Description("Owner/Audit без admin: PUT .../equipment-inventory/status → 403.")
    @Severity(SeverityLevel.CRITICAL)
    public void ownerCannotOpenOrCloseEquipmentInventorySession() {
        Response openDenied = inventoryFixture.putEquipmentStatus(storageId, UserRole.PRIMARY_LOCATION_OWNER, true);
        assertThat(openDenied.statusCode())
                .as("Owner open equipment inventory; body=%s", openDenied.asString())
                .isEqualTo(403);

        Response closeDenied = inventoryFixture.putEquipmentStatus(storageId, UserRole.PRIMARY_LOCATION_OWNER, false);
        assertThat(closeDenied.statusCode())
                .as("Owner close equipment inventory; body=%s", closeDenied.asString())
                .isEqualTo(403);
    }

    @Test(priority = 40)
    @TestCaseId("TC-EQU-005")
    @Story("Admin open/close equipment inventory session")
    @Description("Admin PUT .../equipment-inventory/status open=true then false.")
    @Severity(SeverityLevel.CRITICAL)
    public void adminCanOpenAndCloseEquipmentInventorySession() {
        inventoryFixture.ensureEquipmentClosed(storageId);
        inventoryFixture.openEquipmentSession(storageId);
        assertThat(inventoryFixture.getEquipmentStatus(storageId, UserRole.ADMIN).getOpen()).isTrue();

        inventoryFixture.closeEquipmentSession(storageId);
        assertThat(inventoryFixture.getEquipmentStatus(storageId, UserRole.ADMIN).getOpen()).isFalse();
    }
}
