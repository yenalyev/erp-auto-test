package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.enums.StorageRelation;
import com.erp.models.request.RelocationInputEditRequest;
import com.erp.models.request.RelocationInputRequest;
import com.erp.models.request.RelocationOutputEditRequest;
import com.erp.models.response.PagedRelocationResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.StorageResponse;
import com.erp.test_context.ContextKey;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.RelocationBatchAssertions;
import com.erp.utils.helpers.RelocationStockAssertions;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Relocation")
@Feature("Resource Relocations")
public class RelocationTest extends BaseFunctionalTest {

    private RelocationFixture fixture;
    private StorageFixture storageFixture;
    private Long primaryTestLocation;
    private Long secondaryTestLocation;
    private Long supplierId;
    private Long unitStorageId;
    private Long resourceId;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void setupRelocationTests() {
        fixture = new RelocationFixture(testContext, apiExecutor);
        storageFixture = new StorageFixture(testContext, apiExecutor);
        fixture.prepareContext();
        primaryTestLocation = ConfigProvider.getPrimaryTestLocationId();
        secondaryTestLocation = ConfigProvider.getSecondaryTestLocationId();
        supplierId = testContext.get(ContextKey.RELOCATION_SUPPLIER_ID);
        unitStorageId = testContext.get(ContextKey.RELOCATION_UNIT_STORAGE_ID);
        resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
        SchemaRegistry.logSchemaCoverage();
    }

    @BeforeMethod
    public void ensureStock() {
        fixture.ensureStock(primaryTestLocation, resourceId, 200.0);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupRelationTestStorages() {
        archiveRelationTestStorages();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupRelationTestStoragesAfterClass() {
        archiveRelationTestStorages();
    }

    private void archiveRelationTestStorages() {
        if (TestArtifactCleanup.shouldSkipApiCleanup()) {
            log.warn("Staging mode — skipping storage cleanup (-Dstaging.cleanup=false)");
            storageFixture.clearTrackedStorages();
            return;
        }
        storageFixture.deactivateTrackedStorages(UserRole.ADMIN);
    }

    // --- A: List / filters ---

    @Test(priority = 1)
    @TestCaseId("TC-REL-001")
    @Story("List relocations")
    @Severity(SeverityLevel.NORMAL)
    public void testGetRelocationsBySenderIds() {
        Response response = Allure.step("GET relocations by senderIds", () ->
                apiExecutor.executeWithQueryParams(
                        ApiEndpointDefinition.RELOCATION_GET_PAGE,
                        UserRole.PRIMARY_LOCATION_OWNER,
                        Map.of("senderIds", primaryTestLocation, "size", 10)));
        assertThat(response.statusCode()).isEqualTo(200);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_GET_PAGE);
        PagedRelocationResponse page = response.as(PagedRelocationResponse.class);
        assertThat(page.getContent()).isNotNull();
    }

    @Test(priority = 2)
    @TestCaseId("TC-REL-002")
    @Story("List relocations")
    public void testGetRelocationsByReceiverIds() {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RELOCATION_GET_PAGE,
                UserRole.PRIMARY_LOCATION_OWNER,
                Map.of("receiverIds", primaryTestLocation, "size", 10));
        assertThat(response.statusCode()).isEqualTo(200);
    }

    @Test(priority = 3)
    @TestCaseId("TC-REL-005")
    @Story("Creation options")
    public void testGetCreationOptions() {
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_GET_CREATION_OPTIONS,
                UserRole.PRIMARY_LOCATION_OWNER,
                String.valueOf(primaryTestLocation));
        assertThat(response.statusCode()).isEqualTo(200);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.RELOCATION_GET_CREATION_OPTIONS);
    }

    // --- B: Send ---

    @Test(priority = 10)
    @TestCaseId({"TC-REL-010", "TC-WMS-001-001"})
    @Story("Send storage to storage")
    @Severity(SeverityLevel.CRITICAL)
    public void testSendStorageToStorage() {
        double amount = 5.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);

        ProductionStockAssertions.StockSnapshot senderBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "відправник ДО send");
        ProductionStockAssertions.StockSnapshot recipientBefore = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocation, UserRole.SECONDARY_LOCATION_OWNER, tracked, "отримувач ДО send");

        RelocationResponse created = Allure.step("POST send", () ->
                fixture.createSend(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, amount));

        assertThat(created.getState()).isEqualTo(RelocationState.CREATED);

        ProductionStockAssertions.StockSnapshot senderAfter = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "відправник ПІСЛЯ send");
        ProductionStockAssertions.StockSnapshot recipientAfter = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocation, UserRole.SECONDARY_LOCATION_OWNER, tracked, "отримувач ПІСЛЯ send");

        RelocationStockAssertions.assertDebitedFromSender(
                senderBefore, senderAfter, primaryTestLocation, resourceId, amount, "CREATED send");
        RelocationStockAssertions.assertUnchanged(
                recipientBefore, recipientAfter, secondaryTestLocation, resourceId, "recipient waits resolve");
    }

    @Test(priority = 15)
    @TestCaseId("TC-WMS-001-002")
    @Story("Cannot issue resources to the same storage")
    @Description("""
            Склад не може видати ресурс самому собі. Сервер має відхилити
            таку видачу, а залишок складу має лишитися незмінним.
            """)
    @Severity(SeverityLevel.CRITICAL)
    public void testSendToSameStorageRejected() {
        Set<Long> tracked = fixture.trackedResource(resourceId);
        ProductionStockAssertions.StockSnapshot before = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО видачі самому собі");

        Response response = fixture.sendRaw(UserRole.PRIMARY_LOCATION_OWNER,
                RelocationDataFactory.buildSendRequest(
                        primaryTestLocation, primaryTestLocation, resourceId, 1.0));
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            RelocationResponse unexpected = response.as(RelocationResponse.class);
            if (unexpected.getId() != null) {
                fixture.resolve(UserRole.PRIMARY_LOCATION_OWNER, unexpected.getId(), primaryTestLocation,
                        RelocationState.CANCELLED);
                fixture.resolve(UserRole.PRIMARY_LOCATION_OWNER, unexpected.getId(), primaryTestLocation,
                        RelocationState.RETURNED);
            }
        }
        assertThat(response.statusCode())
                .as("Видача на той самий склад має бути заборонена")
                .isEqualTo(400);

        ProductionStockAssertions.StockSnapshot after = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ відхиленої видачі");
        RelocationStockAssertions.assertUnchanged(
                before, after, primaryTestLocation, resourceId, "видача самому собі");
    }

    @Test(priority = 16)
    @TestCaseId("TC-WMS-001-004")
    @Story("Issue requires positive quantity")
    @Description("""
            Видача нульової або від’ємної кількості ресурсу відхиляється.
            Залишки відправника та отримувача після кожної спроби незмінні.
            """)
    @Severity(SeverityLevel.CRITICAL)
    public void testSendRejectsNonPositiveQuantity() {
        Set<Long> tracked = fixture.trackedResource(resourceId);
        ProductionStockAssertions.StockSnapshot senderBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "відправник ДО");
        ProductionStockAssertions.StockSnapshot recipientBefore = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocation, UserRole.SECONDARY_LOCATION_OWNER, tracked, "отримувач ДО");

        for (double amount : new double[]{0.0, -1.0}) {
            Response response = fixture.sendRaw(UserRole.PRIMARY_LOCATION_OWNER,
                    RelocationDataFactory.buildSendRequest(
                            primaryTestLocation, secondaryTestLocation, resourceId, amount));
            assertThat(response.statusCode())
                    .as("Кількість %.0f не можна видати", amount)
                    .isEqualTo(400);

            ProductionStockAssertions.StockSnapshot senderAfter = RelocationStockAssertions.capture(
                    apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "відправник ПІСЛЯ " + amount);
            ProductionStockAssertions.StockSnapshot recipientAfter = RelocationStockAssertions.capture(
                    apiExecutor, secondaryTestLocation, UserRole.SECONDARY_LOCATION_OWNER, tracked, "отримувач ПІСЛЯ " + amount);
            RelocationStockAssertions.assertUnchanged(
                    senderBefore, senderAfter, primaryTestLocation, resourceId,
                    "відхилена видача " + amount);
            RelocationStockAssertions.assertUnchanged(
                    recipientBefore, recipientAfter, secondaryTestLocation, resourceId,
                    "відхилена видача " + amount);
        }
    }

    @Test(priority = 11)
    @TestCaseId("TC-REL-011")
    @Story("Send with named batch")
    public void testSendWithNamedBatch() {
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        double seedAmount = 20.0;
        double sendAmount = 5.0;

        fixture.seedBatchOnStorage(primaryTestLocation, resourceId, seedAmount, batchNumber);
        Set<Long> tracked = fixture.trackedResource(resourceId);

        ProductionStockAssertions.StockSnapshot senderBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО send");
        RelocationBatchAssertions.BatchSnapshot batchBefore = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, resourceId, batchNumber, false, "ДО send");

        RelocationResponse created = fixture.createSendWithBatch(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId,
                sendAmount, batchNumber, false);
        assertThat(created.getState()).isEqualTo(RelocationState.CREATED);

        ProductionStockAssertions.StockSnapshot senderAfter = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ send");
        RelocationBatchAssertions.BatchSnapshot batchAfter = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, resourceId, batchNumber, false, "ПІСЛЯ send");

        RelocationStockAssertions.assertDebitedFromSender(
                senderBefore, senderAfter, primaryTestLocation, resourceId, sendAmount, "named batch send");
        RelocationBatchAssertions.assertBatchDebited(
                batchBefore, batchAfter, sendAmount, "named batch debit");
    }

    @Test(priority = 12)
    @TestCaseId("TC-REL-013")
    @Story("Send to UNIT")
    public void testSendToUnitAutoFinished() {
        double amount = 10.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);
        ProductionStockAssertions.StockSnapshot before = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО send→UNIT");

        RelocationResponse created = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, unitStorageId, resourceId, amount);
        assertThat(created.getState()).isEqualTo(RelocationState.AUTO_FINISHED);

        ProductionStockAssertions.StockSnapshot after = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ send→UNIT");
        RelocationStockAssertions.assertDebitedFromSender(
                before, after, primaryTestLocation, resourceId, amount, "AUTO_FINISHED to UNIT");
    }

    // --- C: External receive ---

    @Test(priority = 20)
    @TestCaseId({"TC-REL-020", "TC-WMS-002-001"})
    @Story("External receive")
    @Severity(SeverityLevel.CRITICAL)
    public void testExternalReceive() {
        double amount = 15.0;
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        Set<Long> tracked = fixture.trackedResource(resourceId);

        ProductionStockAssertions.StockSnapshot before = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО receive");

        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, amount, batchNumber);
        assertThat(created.getState()).isEqualTo(RelocationState.AUTO_FINISHED);

        ProductionStockAssertions.StockSnapshot after = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ receive");
        RelocationStockAssertions.assertCreditedToRecipient(
                before, after, primaryTestLocation, resourceId, amount, "SUPPLIER→storage");
    }

    @Test(priority = 21)
    @TestCaseId({"TC-REL-021", "TC-WMS-002-002"})
    @Story("Receive creates batch")
    public void testReceiveCreatesBatch() {
        double amount = 12.0;
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        RelocationBatchAssertions.BatchSnapshot before = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, resourceId, batchNumber, false, "ДО receive");

        fixture.createExternalReceive(UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, amount, batchNumber);

        RelocationBatchAssertions.BatchSnapshot after = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, resourceId, batchNumber, false, "ПІСЛЯ receive");
        RelocationBatchAssertions.assertBatchCredited(before, after, amount, "new batch on receive");
    }

    @Test(priority = 23)
    @TestCaseId("TC-WMS-002-003")
    @Story("Receive requires positive quantity")
    @Description("""
            Отримання від зовнішнього постачальника з нульовою або від’ємною
            кількістю відхиляється. Залишок складу після кожної спроби не змінюється.
            """)
    @Severity(SeverityLevel.CRITICAL)
    public void testExternalReceiveRejectsNonPositiveQuantity() {
        Set<Long> tracked = fixture.trackedResource(resourceId);
        ProductionStockAssertions.StockSnapshot before = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО некоректного отримання");

        for (double amount : new double[]{0.0, -1.0}) {
            RelocationInputRequest request = RelocationDataFactory.buildReceiveRequest(
                    supplierId, primaryTestLocation, resourceId, amount,
                    RelocationDataFactory.uniqueBatchNumber());
            Response response = apiExecutor.executeRelocationReceive(request, UserRole.PRIMARY_LOCATION_OWNER);
            assertThat(response.statusCode())
                    .as("Кількість %.0f не можна прийняти", amount)
                    .isEqualTo(400);

            ProductionStockAssertions.StockSnapshot after = RelocationStockAssertions.capture(
                    apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked,
                    "ПІСЛЯ відхиленого отримання " + amount);
            RelocationStockAssertions.assertUnchanged(
                    before, after, primaryTestLocation, resourceId,
                    "зовнішнє отримання з кількістю " + amount);
        }
    }

    @Test(priority = 22)
    @TestCaseId("TC-REL-022")
    @Story("Receive negative")
    public void testReceiveFromInternalStorageRejected() {
        RelocationInputRequest request = RelocationDataFactory.buildReceiveRequest(
                secondaryTestLocation, primaryTestLocation, resourceId, 5.0, RelocationDataFactory.uniqueBatchNumber());
        Set<Long> tracked = fixture.trackedResource(resourceId);
        ProductionStockAssertions.StockSnapshot before = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО invalid receive");

        Response response = apiExecutor.executeRelocationReceive(request, UserRole.PRIMARY_LOCATION_OWNER);
        assertThat(response.statusCode()).isEqualTo(400);

        ProductionStockAssertions.StockSnapshot after = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ invalid receive");
        RelocationStockAssertions.assertUnchanged(
                before, after, primaryTestLocation, resourceId, "invalid receive from internal storage");
    }

    // --- D: Resolve ---

    @Test(priority = 30)
    @TestCaseId("TC-REL-030")
    @Story("Resolve FINISHED")
    @Severity(SeverityLevel.CRITICAL)
    public void testResolveFinished() {
        double amount = 7.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);

        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, amount);
        ProductionStockAssertions.StockSnapshot recipientBefore = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocation, UserRole.SECONDARY_LOCATION_OWNER, tracked, "отримувач ДО resolve");

        RelocationResponse resolved = fixture.resolve(
                UserRole.SECONDARY_LOCATION_OWNER, sent.getId(), secondaryTestLocation, RelocationState.FINISHED);
        assertThat(resolved.getState()).isEqualTo(RelocationState.FINISHED);

        ProductionStockAssertions.StockSnapshot recipientAfter = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocation, UserRole.SECONDARY_LOCATION_OWNER, tracked, "отримувач ПІСЛЯ resolve");
        RelocationStockAssertions.assertCreditedToRecipient(
                recipientBefore, recipientAfter, secondaryTestLocation, resourceId, amount, "FINISHED resolve");
    }

    // --- F: Edit external receive ---

    @Test(priority = 50)
    @TestCaseId("TC-REL-050")
    @Story("Edit external receive")
    public void testEditExternalReceiveReducesAmount() {
        double initial = 15.0;
        double edited = 10.0;
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        Set<Long> tracked = fixture.trackedResource(resourceId);

        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, initial, batchNumber);

        ProductionStockAssertions.StockSnapshot stockBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО edit receive");
        RelocationBatchAssertions.BatchSnapshot batchBefore = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, resourceId, batchNumber, false, "ДО edit");

        RelocationInputEditRequest edit = RelocationDataFactory.buildReceiveEditRequest(
                resourceId, edited, batchNumber, "updated by ADMIN");
        fixture.editExternalReceive(UserRole.ADMIN, created.getId(), primaryTestLocation, edit);

        ProductionStockAssertions.StockSnapshot stockAfter = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ edit receive");
        RelocationBatchAssertions.BatchSnapshot batchAfter = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, resourceId, batchNumber, false, "ПІСЛЯ edit");

        RelocationStockAssertions.assertDebitedFromSender(
                stockBefore, stockAfter, primaryTestLocation, resourceId, initial - edited, "edit reduce amount");
        RelocationBatchAssertions.assertBatchDebited(
                batchBefore, batchAfter, initial - edited, "batch reduced on edit");
    }

    // --- H: Admin external edit/delete ---

    @Test(priority = 54)
    @TestCaseId("TC-REL-054")
    @Story("Admin edit external receive")
    @Severity(SeverityLevel.CRITICAL)
    public void testAdminEditExternalReceive() {
        double initial = 20.0;
        double edited = 12.0;
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        Set<Long> tracked = fixture.trackedResource(resourceId);

        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, initial, batchNumber);

        ProductionStockAssertions.StockSnapshot stockBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.ADMIN, tracked, "ДО admin edit");
        RelocationBatchAssertions.BatchSnapshot batchBefore = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.ADMIN, resourceId, batchNumber, false, "ДО admin edit");

        RelocationInputEditRequest edit = RelocationDataFactory.buildReceiveEditRequest(
                resourceId, edited, batchNumber, "admin updated description");
        RelocationResponse updated = fixture.editExternalReceive(
                UserRole.ADMIN, created.getId(), primaryTestLocation, edit);
        assertThat(updated.getDescription()).contains("admin updated");

        ProductionStockAssertions.StockSnapshot stockAfter = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.ADMIN, tracked, "ПІСЛЯ admin edit");
        RelocationBatchAssertions.BatchSnapshot batchAfter = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.ADMIN, resourceId, batchNumber, false, "ПІСЛЯ admin edit");

        RelocationStockAssertions.assertDebitedFromSender(
                stockBefore, stockAfter, primaryTestLocation, resourceId, initial - edited, "admin edit −8");
        RelocationBatchAssertions.assertBatchDebited(
                batchBefore, batchAfter, initial - edited, "admin batch edit");
    }

    @Test(priority = 55)
    @TestCaseId("TC-REL-055")
    @Story("Admin edit invoice fields")
    public void testAdminEditInvoiceFields() {
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, 10.0, batchNumber);

        RelocationInputEditRequest edit = RelocationInputEditRequest.builder()
                .description("invoice update")
                .date(java.time.LocalDate.now())
                .items(RelocationDataFactory.buildReceiveEditRequest(
                        resourceId, 10.0, batchNumber, "x").getItems())
                .invoiceNumber("ADMIN-INV-001")
                .isPaidByCash(true)
                .paidAmount(BigDecimal.valueOf(500))
                .build();

        RelocationResponse updated = fixture.editExternalReceive(
                UserRole.ADMIN, created.getId(), primaryTestLocation, edit);
        assertThat(updated.getInvoiceNumber()).isEqualTo("ADMIN-INV-001");
        assertThat(updated.getIsPaidByCash()).isTrue();
    }

    @Test(priority = 57)
    @TestCaseId("TC-REL-057")
    @Story("Admin delete external receive")
    @Severity(SeverityLevel.CRITICAL)
    public void testAdminDeleteExternalReceive() {
        double amount = 15.0;
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        Set<Long> tracked = fixture.trackedResource(resourceId);

        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, amount, batchNumber);

        ProductionStockAssertions.StockSnapshot stockBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.ADMIN, tracked, "ДО admin delete");
        RelocationBatchAssertions.BatchSnapshot batchBefore = RelocationBatchAssertions.captureBatch(
                apiExecutor, primaryTestLocation, UserRole.ADMIN, resourceId, batchNumber, false, "ДО admin delete");

        fixture.deleteRelocation(UserRole.ADMIN, created.getId(), primaryTestLocation);

        ProductionStockAssertions.StockSnapshot stockAfter = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.ADMIN, tracked, "ПІСЛЯ admin delete");
        RelocationStockAssertions.assertDebitedFromSender(
                stockBefore, stockAfter, primaryTestLocation, resourceId, amount, "full revert on delete");
        RelocationBatchAssertions.assertBatchDebited(
                batchBefore,
                RelocationBatchAssertions.captureBatch(
                        apiExecutor, primaryTestLocation, UserRole.ADMIN, resourceId, batchNumber, false, "ПІСЛЯ delete"),
                amount, "batch reverted");
    }

    @Test(priority = 59)
    @TestCaseId("TC-REL-059")
    @Story("RBAC negative")
    public void testOwner2CannotEditExternalReceive() {
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, 10.0, batchNumber);

        RelocationInputEditRequest edit = RelocationDataFactory.buildReceiveEditRequest(
                resourceId, 8.0, batchNumber, "forbidden");
        Response owner2Response = apiExecutor.executeRelocationUpdateReceive(
                created.getId(), primaryTestLocation, edit, UserRole.SECONDARY_LOCATION_OWNER);
        assertThat(owner2Response.statusCode()).isIn(403, 401);
    }

    // --- E: Edit send ---

    @Test(priority = 40)
    @TestCaseId("TC-REL-040")
    @Story("Edit send reduce amount")
    public void testEditSendReduceAmount() {
        double initial = 15.0;
        double edited = 10.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);

        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, unitStorageId, resourceId, initial);
        assertThat(sent.getState()).isEqualTo(RelocationState.AUTO_FINISHED);

        ProductionStockAssertions.StockSnapshot before = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО edit send");

        RelocationOutputEditRequest edit = RelocationDataFactory.buildSendEditRequest(
                resourceId, edited, "reduced send");
        fixture.editSend(UserRole.ADMIN, sent.getId(), primaryTestLocation, edit);

        ProductionStockAssertions.StockSnapshot after = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ edit send");
        RelocationStockAssertions.assertCreditedToRecipient(
                before, after, primaryTestLocation, resourceId, initial - edited, "revert delta on send edit");
    }

    @Test(priority = 70)
    @TestCaseId("TC-REL-070")
    @Story("Edit in-transit send reduce amount")
    @Description("""
            REQ-EDIT_REL-007 AC-02: Owner-відправник зменшує кількість видачі в дорозі.
            Різниця повертається на склад відправника; у отримувача залишок 0.
            """)
    public void testEditInTransitReduceAmount() {
        double initial = 8.0;
        double edited = 3.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);

        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, initial);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);

        ProductionStockAssertions.StockSnapshot senderBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО edit in-transit");
        ProductionStockAssertions.StockSnapshot recipientBefore = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocation, UserRole.ADMIN, tracked, "ДО edit in-transit recipient");

        RelocationOutputEditRequest edit = RelocationDataFactory.buildSendEditRequest(
                resourceId, edited, "reduced in transit");
        RelocationResponse updated = fixture.editSend(UserRole.PRIMARY_LOCATION_OWNER, sent.getId(), primaryTestLocation, edit);
        assertThat(updated.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(updated.getItems().getFirst().getAmount())
                .isEqualByComparingTo(BigDecimal.valueOf(edited));

        ProductionStockAssertions.StockSnapshot senderAfter = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ edit in-transit");
        RelocationStockAssertions.assertCreditedToRecipient(
                senderBefore, senderAfter, primaryTestLocation, resourceId, initial - edited,
                "delta returns to sender");
        RelocationStockAssertions.assertUnchanged(
                recipientBefore,
                RelocationStockAssertions.capture(
                        apiExecutor, secondaryTestLocation, UserRole.ADMIN, tracked, "ПІСЛЯ edit in-transit recipient"),
                secondaryTestLocation, resourceId, "recipient still has nothing in transit");
    }

    @Test(priority = 71)
    @TestCaseId("TC-REL-071")
    @Story("Edit in-transit send increase amount")
    @Description("""
            REQ-EDIT_REL-007 AC-02: Owner-відправник збільшує кількість видачі в дорозі.
            Додаткові одиниці списуються зі складу відправника; отримувач до прийняття без зміни.
            """)
    public void testEditInTransitIncreaseAmount() {
        double initial = 8.0;
        double edited = 10.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);

        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, initial);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);

        ProductionStockAssertions.StockSnapshot senderBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО increase in-transit");

        RelocationResponse updated = fixture.editSend(
                UserRole.PRIMARY_LOCATION_OWNER, sent.getId(), primaryTestLocation,
                RelocationDataFactory.buildSendEditRequest(resourceId, edited, "increased in transit"));
        assertThat(updated.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(updated.getItems().getFirst().getAmount())
                .isEqualByComparingTo(BigDecimal.valueOf(edited));

        RelocationStockAssertions.assertDebitedFromSender(
                senderBefore,
                RelocationStockAssertions.capture(
                        apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ increase in-transit"),
                primaryTestLocation, resourceId, edited - initial, "extra units taken from sender");
    }

    @Test(priority = 72)
    @TestCaseId("TC-REL-072")
    @Story("Edit send after recipient accepted")
    @Description("""
            REQ-EDIT_REL-007 AC-01: після FINISHED PUT send більше не приймається.
            Замінює застарілий TC-REL-041 (там заборона була на CREATED).
            """)
    public void testEditSendAfterFinishedReturns400() {
        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, 5.0);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);
        fixture.resolve(UserRole.SECONDARY_LOCATION_OWNER, sent.getId(), secondaryTestLocation, RelocationState.FINISHED);

        RelocationOutputEditRequest edit = RelocationDataFactory.buildSendEditRequest(
                resourceId, 3.0, "after accept");
        Response response = fixture.editSendRaw(UserRole.ADMIN, sent.getId(), primaryTestLocation, edit);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test(priority = 73)
    @TestCaseId("TC-REL-073")
    @Story("Owner sender can edit in-transit; recipient Owner cannot")
    @Description("""
            REQ-EDIT_REL-007 AC-01: Owner-відправник зберігає правку зі свого складу.
            Owner-отримувач — 403. Admin може з локації отримувача.
            """)
    public void testRecipientCannotEditInTransitButAdminCan() {
        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, 8.0);

        RelocationOutputEditRequest ownerEdit = RelocationDataFactory.buildSendEditRequest(
                resourceId, 3.0, "edited by owner sender");
        RelocationResponse byOwner = fixture.editSend(
                UserRole.PRIMARY_LOCATION_OWNER, sent.getId(), primaryTestLocation, ownerEdit);
        assertThat(byOwner.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(byOwner.getDescription()).isEqualTo("edited by owner sender");
        assertThat(byOwner.getItems().getFirst().getAmount())
                .isEqualByComparingTo(BigDecimal.valueOf(3.0));

        RelocationOutputEditRequest recipientEdit = RelocationDataFactory.buildSendEditRequest(
                resourceId, 1.0, "updated by recipient");
        Response recipientResponse = fixture.editSendRaw(
                UserRole.SECONDARY_LOCATION_OWNER, sent.getId(), secondaryTestLocation, recipientEdit);
        assertThat(recipientResponse.statusCode()).isIn(403, 401);

        RelocationResponse byAdmin = fixture.editSend(
                UserRole.ADMIN, sent.getId(), secondaryTestLocation, recipientEdit);
        assertThat(byAdmin.getDescription()).isEqualTo("updated by recipient");
        assertThat(byAdmin.getState()).isEqualTo(RelocationState.CREATED);
    }

    @Test(priority = 74)
    @TestCaseId("TC-REL-074")
    @Story("Stale version rejected with 409")
    @Description("""
            REQ-EDIT_REL-007 AC-04: PUT send зі застарілим version на CREATED дає 409.
            Актуальний version проходить.
            """)
    public void testEditInTransitStaleVersionReturns409() {
        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, 10.0);
        assertThat(sent.getVersion())
                .as("create send must return optimistic-lock version")
                .isNotNull();

        RelocationOutputEditRequest stale = RelocationDataFactory.buildSendEditRequest(
                resourceId, 4.0, "stale version").toBuilder()
                .version(sent.getVersion() + 1)
                .build();
        Response staleResponse = fixture.editSendRaw(
                UserRole.ADMIN, sent.getId(), primaryTestLocation, stale);
        assertThat(staleResponse.statusCode()).isEqualTo(409);

        RelocationOutputEditRequest current = stale.toBuilder()
                .version(sent.getVersion())
                .build();
        RelocationResponse updated = fixture.editSend(
                UserRole.ADMIN, sent.getId(), primaryTestLocation, current);
        assertThat(updated.getItems().getFirst().getAmount())
                .isEqualByComparingTo(BigDecimal.valueOf(4.0));
        assertThat(updated.getState()).isEqualTo(RelocationState.CREATED);
    }

    @Test(priority = 82)
    @TestCaseId("TC-REL-082")
    @Story("Recipient accepts edited in-transit quantity")
    @Description("""
            REQ-EDIT_REL-007 AC-02: після правки 8→3 отримувач приймає вже 3 од.
            """)
    public void testRecipientAcceptsEditedInTransitQuantity() {
        double initial = 8.0;
        double edited = 3.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);

        ProductionStockAssertions.StockSnapshot senderBeforeSend = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО send");
        ProductionStockAssertions.StockSnapshot recipientBeforeSend = RelocationStockAssertions.capture(
                apiExecutor, secondaryTestLocation, UserRole.ADMIN, tracked, "ДО send recipient");

        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, initial);
        fixture.editSend(UserRole.PRIMARY_LOCATION_OWNER, sent.getId(), primaryTestLocation,
                RelocationDataFactory.buildSendEditRequest(resourceId, edited, "then accept"));
        RelocationResponse finished = fixture.resolve(
                UserRole.SECONDARY_LOCATION_OWNER, sent.getId(), secondaryTestLocation, RelocationState.FINISHED);
        assertThat(finished.getState()).isEqualTo(RelocationState.FINISHED);

        RelocationStockAssertions.assertDebitedFromSender(
                senderBeforeSend,
                RelocationStockAssertions.capture(
                        apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ accept"),
                primaryTestLocation, resourceId, edited, "net debit is edited amount");
        RelocationStockAssertions.assertCreditedToRecipient(
                recipientBeforeSend,
                RelocationStockAssertions.capture(
                        apiExecutor, secondaryTestLocation, UserRole.ADMIN, tracked, "ПІСЛЯ accept recipient"),
                secondaryTestLocation, resourceId, edited, "recipient credited edited amount");
    }

    // --- G: Delete ---

    @Test(priority = 60)
    @TestCaseId("TC-REL-060")
    @Story("Delete AUTO_FINISHED")
    public void testDeleteAutoFinishedReceive() {
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, 10.0, batchNumber);
        fixture.deleteRelocation(UserRole.ADMIN, created.getId(), primaryTestLocation);
    }

    @Test(priority = 60)
    @TestCaseId("TC-REL-060b")
    @Story("RBAC negative delete")
    public void readerCannotDeleteRelocation() {
        String batchNumber = RelocationDataFactory.uniqueBatchNumber();
        RelocationResponse created = fixture.createExternalReceive(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, resourceId, 10.0, batchNumber);
        UserFixture users = new UserFixture(testContext, apiExecutor);
        UserRole reader = UserRole.DYNAMIC_GLOBAL_ACTOR;
        try {
            var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(),
                    List.of("location.read", "relocation.read"));
            AccessFixture access = new AccessFixture(testContext, apiExecutor);
            assertThat(access.hasEffectivePermission(actor.userId(), "relocation.read", primaryTestLocation)).isTrue();
            assertThat(access.hasEffectivePermission(actor.userId(), "relocation.delete", primaryTestLocation)).isFalse();
            apiExecutor.setSessionForRole(reader, actor.username(), actor.password());
            Response response = fixture.deleteRelocationRaw(reader, created.getId(), primaryTestLocation);
            assertThat(response.statusCode()).isEqualTo(403);
        } finally {
            apiExecutor.restoreDefaultSessionForRole(reader);
            users.deactivateTrackedUsers();
        }
    }

    @Test(priority = 61)
    @TestCaseId("TC-REL-061")
    @Story("Delete wrong state")
    public void testDeleteCreatedReturns400() {
        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, secondaryTestLocation, resourceId, 5.0);
        Response response = apiExecutor.executeRelocationDelete(
                sent.getId(), primaryTestLocation, UserRole.ADMIN);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    // --- F: Storage relation cross-cutting ---

    @Test(priority = 70)
    @TestCaseId("TC-REL-REL-001")
    @Story("Send to EXTERNAL storage")
    @Description("""
            Що перевіряємо: send на EXTERNAL recipient завершується AUTO_FINISHED без зарахування залишку.
            Тестові дані: відправник primaryTestLocation (INTERNAL), нова EXTERNAL child type=STORAGE (rel-ext-),
            resourceId з fixture, amount=4, stock попередньо seed на owner1.
            Очікування: state=AUTO_FINISHED, sender −4, EXTERNAL recipient stock без змін.
            """)
    public void testSendToExternalStorageAutoFinished() {
        StorageResponse parent = storageFixture.resolveParentUnit();
        StorageResponse externalRecipient = storageFixture.createExternalChildStorage(parent.getId(), "rel-ext-");
        assertThat(externalRecipient.getRelation()).isEqualTo(StorageRelation.EXTERNAL.name());

        double amount = 4.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);

        ProductionStockAssertions.StockSnapshot senderBefore = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ДО send→EXTERNAL");
        ProductionStockAssertions.StockSnapshot recipientBefore = RelocationStockAssertions.capture(
                apiExecutor, externalRecipient.getId(), UserRole.ADMIN, tracked, "EXTERNAL ДО send");

        RelocationResponse sent = fixture.createSend(
                UserRole.PRIMARY_LOCATION_OWNER, primaryTestLocation, externalRecipient.getId(), resourceId, amount);

        assertThat(sent.getState()).isEqualTo(RelocationState.AUTO_FINISHED);

        ProductionStockAssertions.StockSnapshot senderAfter = RelocationStockAssertions.capture(
                apiExecutor, primaryTestLocation, UserRole.PRIMARY_LOCATION_OWNER, tracked, "ПІСЛЯ send→EXTERNAL");
        ProductionStockAssertions.StockSnapshot recipientAfter = RelocationStockAssertions.capture(
                apiExecutor, externalRecipient.getId(), UserRole.ADMIN, tracked, "EXTERNAL ПІСЛЯ send");

        RelocationStockAssertions.assertDebitedFromSender(
                senderBefore, senderAfter, primaryTestLocation, resourceId, amount, "send→EXTERNAL");
        RelocationStockAssertions.assertUnchanged(
                recipientBefore, recipientAfter, externalRecipient.getId(), resourceId,
                "EXTERNAL recipient");
    }

    @Test(priority = 71)
    @TestCaseId("TC-REL-REL-002")
    @Story("Send between new INTERNAL storages")
    @Description("""
            Що перевіряємо: INTERNAL→INTERNAL send лишається CREATED до resolve (регресія основного flow).
            Тестові дані: дві нові INTERNAL child type=STORAGE (rel-int-snd-/rel-int-rcv-),
            seed receive 18 од. на sender, send amount=3, resolve FINISHED на recipient.
            Очікування: CREATED після send, +3 на recipient після resolve.
            """)
    public void testSendBetweenNewInternalStoragesCreatedUntilResolve() {
        StorageResponse parent = storageFixture.resolveParentUnit();
        StorageResponse sender = storageFixture.createChildStorage(parent.getId(), "rel-int-snd-");
        StorageResponse recipient = storageFixture.createChildStorage(parent.getId(), "rel-int-rcv-");

        double amount = 3.0;
        Set<Long> tracked = fixture.trackedResource(resourceId);
        String batch = RelocationDataFactory.uniqueBatchNumber();
        fixture.createExternalReceive(
                UserRole.ADMIN, sender.getId(), resourceId, amount + 15, batch);

        RelocationResponse sent = fixture.createSend(
                UserRole.ADMIN, sender.getId(), recipient.getId(), resourceId, amount);
        assertThat(sent.getState()).isEqualTo(RelocationState.CREATED);

        ProductionStockAssertions.StockSnapshot recipientBefore = RelocationStockAssertions.capture(
                apiExecutor, recipient.getId(), UserRole.ADMIN, tracked, "отримувач ДО resolve");
        fixture.resolve(UserRole.ADMIN, sent.getId(), recipient.getId(), RelocationState.FINISHED);
        ProductionStockAssertions.StockSnapshot recipientAfter = RelocationStockAssertions.capture(
                apiExecutor, recipient.getId(), UserRole.ADMIN, tracked, "отримувач ПІСЛЯ resolve");

        RelocationStockAssertions.assertCreditedToRecipient(
                recipientBefore, recipientAfter, recipient.getId(), resourceId, amount,
                "INTERNAL→INTERNAL after resolve");
    }
}
