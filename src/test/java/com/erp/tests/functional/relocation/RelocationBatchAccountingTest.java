package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.FaitaResourceFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.request.RelocationInputRequest;
import com.erp.models.request.RelocationInputEditRequest;
import com.erp.models.request.RelocationItemBatchRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.query.RelocationJournalQuery;
import com.erp.models.response.RelocationItemBatchResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.StorageItemResponse;
import com.erp.test_context.ContextKey;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Batch accounting name and cost")
@Slf4j
public class RelocationBatchAccountingTest extends BaseFunctionalTest {

    private final List<Long> reconciliationIds = new ArrayList<>();
    private final List<Long> relocationIds = new ArrayList<>();

    private RelocationFixture relocationFixture;
    private FaitaResourceFixture reconciliationFixture;
    private InventoryFixture inventoryFixture;
    private UserFixture users;
    private Long storageId;
    private Long supplierId;
    private Long resourceId;
    private Long secondResourceId;
    private String accountingIdA;
    private String accountingIdB;
    private String accountingNameB;
    private String normalizedAccountingId;
    private String sharedAccountingId;
    private String normalizedSharedAccountingId;
    private String spacedAccountingId;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareAccountingData() {
        relocationFixture = new RelocationFixture(testContext, apiExecutor);
        reconciliationFixture = new FaitaResourceFixture(testContext, apiExecutor);
        inventoryFixture = new InventoryFixture(testContext, apiExecutor);
        relocationFixture.prepareContext();

        storageId = ConfigProvider.getPrimaryTestLocationId();
        users = new UserFixture(testContext, apiExecutor);
        UserFixture.BusinessActor actor = users.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(new StorageFixture(testContext, apiExecutor).getById(UserRole.ADMIN, storageId)),
                List.of("location.read", "resource.read", "inventory.read",
                        "relocation.read", "relocation.create"));
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER, actor.username(), actor.password());
        supplierId = testContext.get(ContextKey.RELOCATION_SUPPLIER_ID);
        resourceId = testContext.get(ContextKey.RELOCATION_RESOURCE_ID);
        secondResourceId = relocationFixture.secondResourceId();

        String suffix = UUID.randomUUID().toString().substring(0, 8);
        accountingIdA = "acc-cable-a-" + suffix;
        accountingIdB = "acc-cable-b-" + suffix;
        accountingNameB = "Комплект кабельний " + suffix;
        normalizedAccountingId = "acc-cable-normalized-" + suffix;
        sharedAccountingId = "acc-shared-" + suffix;
        normalizedSharedAccountingId = "acc-shared-normalized-" + suffix;
        spacedAccountingId = "acc-spaced-" + suffix;

        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                accountingIdA, "Кабель силовий " + suffix, resourceId));
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                accountingIdB, accountingNameB, resourceId));
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                normalizedAccountingId, "  кАбЕлЬ СиЛоВиЙ " + suffix + "  ", resourceId));
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                sharedAccountingId, "Спільна бухгалтерська назва " + suffix,
                resourceId, secondResourceId));
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                normalizedSharedAccountingId, "  сПіЛьНа БуХгАлТеРсЬкА нАзВа " + suffix + "  ",
                secondResourceId));
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                spacedAccountingId, "  Назва з пробілами / №1 " + suffix + "  ", resourceId));
    }

    @AfterClass(alwaysRun = true)
    public void deleteAccountingData() {
        if (relocationFixture != null) {
            for (Long relocationId : relocationIds) {
                try {
                    relocationFixture.deleteRelocationRaw(UserRole.ADMIN, relocationId, storageId);
                } catch (Exception e) {
                    log.warn("Failed to delete test relocation id={}: {}", relocationId, e.getMessage());
                }
            }
        }
        if (reconciliationFixture != null) {
            reconciliationFixture.deleteReconciliationsQuietly(reconciliationIds);
        }
        apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_LOCATION_OWNER);
        if (users != null) {
            users.deactivateTrackedUsers();
        }
    }

    @Test(priority = 10)
    @TestCaseId({"TC-REL-ACC-001", "TC-REL-ACC-010"})
    @Story("Persist accounting attributes on a received batch")
    @Severity(SeverityLevel.BLOCKER)
    public void accountingNameAndFullCostArePersisted() {
        double stockBefore = stock(resourceId);
        BigDecimal paidAmount = new BigDecimal("1200.00");

        RelocationResponse created = receive(List.of(accountingUsage(
                resourceId, 10.0, accountingIdA, paidAmount)));

        RelocationItemBatchResponse batch = requireBatch(created, accountingIdA);
        assertThat(batch.getPaidAmount()).isEqualByComparingTo(paidAmount);
        assertThat(batch.getAmount()).isEqualByComparingTo("10.0");
        assertThat(batch.getBatchNumber()).isNotBlank();
        assertThat(stock(resourceId) - stockBefore).isEqualTo(10.0);
    }

    @Test(priority = 20)
    @TestCaseId("TC-REL-ACC-002")
    @Story("Two accounting rows for the same resource")
    @Severity(SeverityLevel.BLOCKER)
    public void sameResourceWithDifferentAccountingNamesCreatesSeparateBatches() {
        double stockBefore = stock(resourceId);

        RelocationResponse created = receive(List.of(
                accountingUsage(resourceId, 10.0, accountingIdA, new BigDecimal("1200.00")),
                accountingUsage(resourceId, 5.0, accountingIdB, new BigDecimal("900.00"))));

        assertThat(requireBatch(created, accountingIdA).getPaidAmount())
                .isEqualByComparingTo("1200.00");
        assertThat(requireBatch(created, accountingIdB).getPaidAmount())
                .isEqualByComparingTo("900.00");
        assertThat(allBatches(created).stream()
                .filter(batch -> accountingIdA.equals(batch.getAccResourceId())
                        || accountingIdB.equals(batch.getAccResourceId())))
                .hasSize(2);
        assertThat(stock(resourceId) - stockBefore).isEqualTo(15.0);
    }

    @Test(priority = 30)
    @TestCaseId("TC-REL-ACC-014")
    @Story("Names matching after trim and case folding can repeat")
    public void normalizedAccountingNamesSaveAsSeparateBatches() {
        assertSeparateReceivedRows(
                accountingUsage(resourceId, 2.0, accountingIdA, new BigDecimal("10.00")),
                accountingUsage(resourceId, 3.0, normalizedAccountingId, new BigDecimal("20.00")));
    }

    @Test(priority = 31)
    @TestCaseId("TC-REL-ACC-003")
    @Story("Identical names on the same resource can repeat")
    public void identicalAccountingNamesSaveAsSeparateBatches() {
        assertSeparateReceivedRows(
                accountingUsage(resourceId, 2.0, accountingIdA, new BigDecimal("10.00")),
                accountingUsage(resourceId, 3.0, accountingIdA, new BigDecimal("20.00")));
    }

    @Test(priority = 40)
    @TestCaseId("TC-REL-ACC-004")
    @Story("Identical names can repeat across different resources")
    public void identicalAccountingNameSavesAcrossResources() {
        assertSeparateReceivedRows(
                accountingUsage(resourceId, 2.0, sharedAccountingId, new BigDecimal("10.00")),
                accountingUsage(secondResourceId, 3.0, sharedAccountingId, new BigDecimal("20.00")));
    }

    @Test(priority = 41)
    @TestCaseId("TC-REL-ACC-004")
    @Story("Names matching after normalization can repeat across different resources")
    public void normalizedAccountingNameSavesAcrossResources() {
        assertSeparateReceivedRows(
                accountingUsage(resourceId, 2.0, sharedAccountingId, new BigDecimal("10.00")),
                accountingUsage(secondResourceId, 3.0, normalizedSharedAccountingId, new BigDecimal("20.00")));
    }

    @Test(priority = 50)
    @TestCaseId("TC-REL-ACC-006")
    @Story("Accounting fields are optional independently")
    public void accountingFieldsAreOptional() {
        RelocationResponse bothEmpty = receive(List.of(accountingUsage(
                resourceId, 1.0, null, null)));
        RelocationItemBatchResponse emptyBatch = allBatches(bothEmpty).getFirst();
        assertThat(emptyBatch.getAccResourceId()).isNull();
        assertThat(emptyBatch.getPaidAmount()).isNull();

        RelocationResponse nameOnly = receive(List.of(accountingUsage(
                resourceId, 1.0, accountingIdA, null)));
        RelocationItemBatchResponse nameOnlyBatch = requireBatch(nameOnly, accountingIdA);
        assertThat(nameOnlyBatch.getPaidAmount()).isNull();

        RelocationResponse costOnly = receive(List.of(accountingUsage(
                resourceId, 1.0, null, new BigDecimal("0.10"))));
        RelocationItemBatchResponse costOnlyBatch = allBatches(costOnly).getFirst();
        assertThat(costOnlyBatch.getAccResourceId()).isNull();
        assertThat(costOnlyBatch.getPaidAmount()).isEqualByComparingTo("0.10");
    }

    @Test(priority = 60)
    @TestCaseId("TC-REL-ACC-012")
    @Story("Zero is a valid full cost")
    public void zeroPaidAmountIsAccepted() {
        RelocationResponse created = receive(List.of(accountingUsage(
                resourceId, 1.0, accountingIdA, new BigDecimal("0.00"))));

        assertThat(requireBatch(created, accountingIdA).getPaidAmount())
                .isEqualByComparingTo("0.00");
    }

    @Test(priority = 61)
    @TestCaseId("TC-REL-ACC-012")
    @Story("Negative full cost is rejected")
    public void negativePaidAmountIsRejectedWithoutStockChange() {
        assertInvalidPaidAmount(new BigDecimal("-0.01"));
    }

    @Test(priority = 62)
    @TestCaseId("TC-REL-ACC-012")
    @Story("A full cost with more than two decimal places is preserved")
    public void fullCostWithThreeDecimalPlacesIsPreserved() {
        double stockBefore = stock(resourceId);
        RelocationResponse created = receive(List.of(accountingUsage(
                resourceId, 1.0, accountingIdA, new BigDecimal("1.234"))));
        RelocationItemBatchResponse batch = requireBatch(created, accountingIdA);
        assertThat(batch.getPaidAmount()).isEqualByComparingTo("1.234");
        assertThat(stock(resourceId) - stockBefore).isEqualTo(1.0);
    }

    @Test(priority = 70)
    @TestCaseId("TC-REL-ACC-005")
    @Story("An accounting name can repeat across separate receipts")
    public void sameResourceAndAccountingNameCanRepeatAcrossRelocations() {
        RelocationResponse first = receive(List.of(accountingUsage(
                resourceId, 1.0, accountingIdA, new BigDecimal("10.00"))));
        RelocationResponse second = receive(List.of(accountingUsage(
                resourceId, 1.0, accountingIdA, new BigDecimal("20.00"))));

        assertThat(second.getId()).isNotEqualTo(first.getId());
        assertThat(requireBatch(first, accountingIdA).getPaidAmount())
                .isEqualByComparingTo("10.00");
        assertThat(requireBatch(second, accountingIdA).getPaidAmount())
                .isEqualByComparingTo("20.00");
    }

    @Test(priority = 71)
    @TestCaseId("TC-REL-ACC-007")
    @Story("Two unnamed rows for one resource can be received")
    public void unnamedRowsSaveAsSeparateBatches() {
        assertSeparateReceivedRows(
                accountingUsage(resourceId, 2.0, null, null),
                accountingUsage(resourceId, 3.0, null, new BigDecimal("5.00")));
    }

    @Test(priority = 72)
    @TestCaseId("TC-REL-ACC-008")
    @Story("Deleting a multi-row accounting receive reverts every row")
    @Severity(SeverityLevel.CRITICAL)
    public void deletingAccountingReceiveRevertsAllRows() {
        double stockBefore = stock(resourceId);
        RelocationResponse created = receive(List.of(
                accountingUsage(resourceId, 2.0, accountingIdA, new BigDecimal("10.00")),
                accountingUsage(resourceId, 3.0, accountingIdB, new BigDecimal("20.00"))));
        assertThat(stock(resourceId) - stockBefore).isEqualTo(5.0);

        Response deleted = relocationFixture.deleteRelocationRaw(
                UserRole.ADMIN, created.getId(), storageId);
        assertThat(deleted.statusCode())
                .as("DELETE accounting relocation. Body: %s", deleted.getBody().asString())
                .isBetween(200, 299);
        relocationIds.remove(created.getId());

        assertThat(stock(resourceId)).isEqualTo(stockBefore);
    }

    @Test(priority = 73)
    @TestCaseId("TC-REL-ACC-009")
    @Story("One invalid row rejects the whole multi-resource receive")
    @Severity(SeverityLevel.BLOCKER)
    public void invalidSecondResourceRejectsWholeRequestAtomically() {
        double firstBefore = stock(resourceId);
        double secondBefore = stock(secondResourceId);
        RelocationInputRequest request = receiveRequest(List.of(
                accountingUsage(resourceId, 2.0, accountingIdA, new BigDecimal("10.00")),
                accountingUsage(secondResourceId, 3.0, sharedAccountingId, new BigDecimal("-0.01"))));

        Response response = apiExecutor.executeRelocationReceive(request, UserRole.DYNAMIC_LOCATION_OWNER);
        double firstAfterRequest = stock(resourceId);
        double secondAfterRequest = stock(secondResourceId);
        cleanupUnexpectedSuccess(response);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(response.statusCode())
                    .as("Невалідний другий рядок має відхилити весь запит HTTP 400. Body: %s",
                            response.getBody().asString())
                    .isEqualTo(400);
            softly.assertThat(firstAfterRequest).isEqualTo(firstBefore);
            softly.assertThat(secondAfterRequest).isEqualTo(secondBefore);
        });
    }

    @Test(priority = 74)
    @TestCaseId("TC-REL-ACC-011")
    @Story("Null, omitted fields and surrounding spaces remain compatible")
    @Description("JsonInclude.NON_NULL serializes the null DTO variant as an omitted field; a spaced externalName remains addressable by accResourceId.")
    public void nullOmittedAndSpacedAccountingValuesAreSupported() {
        RelocationResponse omitted = receive(List.of(accountingUsage(
                resourceId, 1.0, null, null)));
        RelocationItemBatchResponse omittedBatch = allBatches(omitted).getFirst();
        assertThat(omittedBatch.getAccResourceId()).isNull();
        assertThat(omittedBatch.getPaidAmount()).isNull();

        RelocationResponse spaced = receive(List.of(accountingUsage(
                resourceId, 1.0, spacedAccountingId, new BigDecimal("1.00"))));
        assertThat(requireBatch(spaced, spacedAccountingId).getPaidAmount())
                .isEqualByComparingTo("1.00");
    }

    @Test(priority = 75)
    @TestCaseId("TC-REL-ACC-013")
    @Story("Accounting name accepts long Unicode and special characters")
    public void longUnicodeAccountingNameCanBeUsedWithoutCorruption() {
        String externalId = reconciliationFixture.newExternalId("acc-long-");
        String externalName = "Бухгалтерська / Accounting №1 🙂 " + "ДовгаНазва".repeat(40);
        reconciliationIds.addAll(reconciliationFixture.createAccountingReconciliation(
                externalId, externalName, resourceId));

        RelocationResponse created = receive(List.of(accountingUsage(
                resourceId, 1.0, externalId, new BigDecimal("123.45"))));

        RelocationItemBatchResponse batch = requireBatch(created, externalId);
        assertThat(batch.getAccResourceId()).isEqualTo(externalId);
        assertThat(batch.getPaidAmount()).isEqualByComparingTo("123.45");
        assertThat(storedBatch(batch.getBatchUuid()).get("accResourceName"))
                .as("Long Unicode accounting name in the stored batch")
                .isEqualTo(externalName);
    }

    @Test(priority = 76)
    @TestCaseId("TC-REL-ACC-015")
    @Story("Item amount must equal the sum of batch amounts")
    @Severity(SeverityLevel.CRITICAL)
    public void inconsistentItemAndBatchAmountsAreRejectedWithoutStockChange() {
        double stockBefore = stock(resourceId);
        RelocationItemBatchRequest batch = RelocationDataFactory.accountingBatch(
                RelocationDataFactory.uniqueBatchNumber(),
                4.0,
                false,
                accountingIdA,
                new BigDecimal("10.00"));
        ResourceUsageRequest inconsistent = ResourceUsageRequest.builder()
                .resourceId(resourceId)
                .amount(new BigDecimal("10.0"))
                .batches(List.of(batch))
                .build();

        Response response = apiExecutor.executeRelocationReceive(
                receiveRequest(List.of(inconsistent)), UserRole.DYNAMIC_LOCATION_OWNER);
        double stockAfterRequest = stock(resourceId);
        cleanupUnexpectedSuccess(response);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(response.statusCode())
                    .as("item.amount != sum(batch.amount) має повертати 400. Body: %s",
                            response.getBody().asString())
                    .isEqualTo(400);
            softly.assertThat(stockAfterRequest).isEqualTo(stockBefore);
        });
    }

    @Test(priority = 77)
    @TestCaseId("TC-REL-ACC-016")
    @Story("Editing non-accounting fields preserves the accounting name in the stored batch")
    @Severity(SeverityLevel.CRITICAL)
    public void regularReceiveEditPreservesStoredAccountingName() {
        RelocationResponse created = receive(List.of(accountingUsage(
                resourceId, 2.0, accountingIdA, new BigDecimal("25.50"))));
        RelocationItemBatchResponse originalBatch = requireBatch(created, accountingIdA);
        String batchNumber = originalBatch.getBatchNumber();
        Map<String, Object> storedBeforeEdit = storedBatch(originalBatch.getBatchUuid());
        assertThat(storedBeforeEdit.get("accResourceName")).isNotNull();
        RelocationInputEditRequest edit = RelocationInputEditRequest.builder()
                .description("accounting attributes must survive description edit")
                .date(LocalDate.now())
                .items(List.of(RelocationDataFactory.usageWithBatch(
                        resourceId, 2.0, originalBatch.getBatchUuid(), batchNumber, false)))
                .build();

        RelocationResponse updated = relocationFixture.editExternalReceive(
                UserRole.ADMIN, created.getId(), storageId, edit);
        Map<String, Object> storedAfterEdit = storedBatch(originalBatch.getBatchUuid());

        assertThat(updated.getDescription()).isEqualTo(edit.getDescription());
        assertThat(storedAfterEdit.get("batchNumber")).isEqualTo(batchNumber);
        assertThat(storedAfterEdit.get("accResourceId")).isEqualTo(accountingIdA);
        assertThat(storedAfterEdit.get("accResourceName"))
                .isEqualTo(storedBeforeEdit.get("accResourceName"));
    }

    @Test(priority = 77)
    @TestCaseId("TC-REL-ACC-016A")
    @Story("Changing the accounting name on an existing receive updates the stored batch")
    @Severity(SeverityLevel.CRITICAL)
    public void editingReceiveChangesStoredAccountingName() {
        RelocationResponse created = receive(List.of(accountingUsage(
                resourceId, 2.0, accountingIdA, new BigDecimal("25.50"))));
        RelocationItemBatchResponse original = requireBatch(created, accountingIdA);
        Map<String, Object> before = storedBatch(original.getBatchUuid());
        ResourceUsageRequest renamed = ResourceUsageRequest.builder()
                .resourceId(resourceId)
                .amount(new BigDecimal("2.0"))
                .batches(List.of(RelocationItemBatchRequest.builder()
                        .batchUuid(original.getBatchUuid())
                        .batchNumber(original.getBatchNumber())
                        .amount(new BigDecimal("2.0"))
                        .isProduced(false)
                        .accResourceId(accountingIdB)
                        .paidAmount(new BigDecimal("25.50"))
                        .build()))
                .build();
        RelocationInputEditRequest edit = RelocationInputEditRequest.builder()
                .description("changed accounting name")
                .date(created.getDate())
                .items(List.of(renamed))
                .build();

        relocationFixture.editExternalReceive(UserRole.ADMIN, created.getId(), storageId, edit);
        Map<String, Object> after = storedBatch(original.getBatchUuid());

        assertThat(after.get("accResourceId")).isEqualTo(accountingIdB);
        assertThat(after.get("accResourceName")).isEqualTo(accountingNameB);
        assertThat(after.get("accResourceName")).isNotEqualTo(before.get("accResourceName"));
    }

    @Test(priority = 77)
    @TestCaseId("TC-REL-ACC-016B")
    @Story("Changing the receipt date on an existing receive updates the received journal")
    @Severity(SeverityLevel.CRITICAL)
    public void editingReceiveChangesReceiptDate() {
        ZoneId businessZone = ZoneId.of("Europe/Kyiv");
        LocalDate initialDate = LocalDate.now(businessZone).minusDays(2);
        LocalDate editedDate = initialDate.plusDays(1);
        RelocationInputRequest request = receiveRequest(List.of(accountingUsage(
                resourceId, 2.0, accountingIdA, new BigDecimal("25.50"))))
                .toBuilder().date(initialDate).build();
        Response createResponse = apiExecutor.executeRelocationReceive(request, UserRole.ADMIN);
        assertThat(createResponse.statusCode()).as(createResponse.asString()).isEqualTo(200);
        RelocationResponse created = createResponse.as(RelocationResponse.class);
        relocationIds.add(created.getId());
        RelocationItemBatchResponse original = requireBatch(created, accountingIdA);
        Map<String, Object> batchBefore = storedBatch(original.getBatchUuid());
        ResourceUsageRequest unchangedBatch = ResourceUsageRequest.builder()
                .resourceId(resourceId)
                .amount(original.getAmount())
                .batches(List.of(RelocationItemBatchRequest.builder()
                        .batchUuid(original.getBatchUuid())
                        .batchNumber(original.getBatchNumber())
                        .amount(original.getAmount())
                        .isProduced(original.getIsProduced())
                        .accResourceId(original.getAccResourceId())
                        .paidAmount(original.getPaidAmount())
                        .build()))
                .build();
        RelocationInputEditRequest edit = RelocationInputEditRequest.builder()
                .description("changed receipt date " + created.getId())
                .date(editedDate)
                .invoiceNumber(created.getInvoiceNumber())
                .isPaidByCash(created.getIsPaidByCash())
                .paidAmount(created.getPaidAmount())
                .items(List.of(unchangedBatch))
                .build();

        RelocationResponse updated = relocationFixture.editExternalReceive(
                UserRole.ADMIN, created.getId(), storageId, edit);
        RelocationResponse journal = relocationFixture.findHistoryByDescription(
                UserRole.ADMIN, storageId, RelocationJournalQuery.Perspective.RECEIVED,
                edit.getDescription());
        Map<String, Object> batchAfter = storedBatch(original.getBatchUuid());

        assertThat(journal).as("Edited receive in journal").isNotNull();
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(journal.getId()).as("Journal relocation ID").isEqualTo(created.getId());
            softly.assertThat(updated.getDate()).as("PUT date").isEqualTo(editedDate);
            softly.assertThat(journal.getDate()).as("Journal date").isEqualTo(editedDate);
            softly.assertThat(updated.getReceivedAt().atZone(businessZone).toLocalDate())
                    .as("PUT receivedAt").isEqualTo(editedDate);
            softly.assertThat(journal.getReceivedAt().atZone(businessZone).toLocalDate())
                    .as("Journal receivedAt").isEqualTo(editedDate);
            softly.assertThat(OffsetDateTime.parse((String) batchBefore.get("date"))
                            .atZoneSameInstant(businessZone).toLocalDate())
                    .as("Initial stored batch date in Europe/Kyiv").isEqualTo(initialDate);
            softly.assertThat(OffsetDateTime.parse((String) batchAfter.get("date"))
                            .atZoneSameInstant(businessZone).toLocalDate())
                    .as("Edited stored batch date in Europe/Kyiv").isEqualTo(editedDate);
        });
    }

    @Test(priority = 78)
    @TestCaseId("TC-REL-ACC-017")
    @Story("A user without rights to the recipient storage cannot create accounting receive")
    @Severity(SeverityLevel.BLOCKER)
    public void foreignStorageUserCannotCreateOrReadAccountingReceive() {
        double stockBefore = stock(resourceId);
        RelocationInputRequest request = receiveRequest(List.of(accountingUsage(
                resourceId, 1.0, accountingIdA, new BigDecimal("10.00"))));

        Response createResponse = apiExecutor.executeRelocationReceive(request, UserRole.SECONDARY_LOCATION_OWNER);
        Response journalResponse = relocationFixture.getJournalPageResponse(
                RelocationJournalQuery.receivedHistoryUi(storageId), UserRole.SECONDARY_LOCATION_OWNER);
        double stockAfterRequest = stock(resourceId);
        cleanupUnexpectedSuccess(createResponse);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(createResponse.statusCode())
                    .as("SECONDARY_LOCATION_OWNER не має створювати receive на складі динамічного актора. Body: %s",
                            createResponse.getBody().asString())
                    .isIn(401, 403);
            softly.assertThat(journalResponse.statusCode())
                    .as("Чужий журнал має бути заборонений або фільтрований")
                    .isIn(200, 401, 403);
            if (journalResponse.statusCode() == 200 && createResponse.statusCode() >= 200
                    && createResponse.statusCode() < 300) {
                Long createdId = createResponse.as(RelocationResponse.class).getId();
                softly.assertThat(journalResponse.getBody().asString())
                        .doesNotContain("\"id\":" + createdId);
            }
            softly.assertThat(stockAfterRequest).isEqualTo(stockBefore);
        });
    }

    @Test(priority = 79)
    @TestCaseId("TC-REL-ACC-018")
    @Story("Legacy receive without accounting attributes remains supported")
    public void legacyBatchWithoutAccountingFieldsStillWorks() {
        double stockBefore = stock(resourceId);
        ResourceUsageRequest legacy = RelocationDataFactory.usageForExternalBatch(
                resourceId, 2.0, RelocationDataFactory.uniqueBatchNumber(), false);

        RelocationResponse created = receive(List.of(legacy));
        RelocationItemBatchResponse batch = allBatches(created).getFirst();

        assertThat(batch.getAccResourceId()).isNull();
        assertThat(batch.getPaidAmount()).isNull();
        assertThat(stock(resourceId) - stockBefore).isEqualTo(2.0);
    }

    @Test(priority = 80)
    @TestCaseId("TC-REL-ACC-019")
    @Story("Accounting rows do not duplicate journal, inventory or exports")
    @Severity(SeverityLevel.CRITICAL)
    public void accountingRowsKeepJournalInventoryAndExportsConsistent() {
        double stockBefore = stock(resourceId);
        RelocationResponse created = receive(List.of(
                accountingUsage(resourceId, 2.0, accountingIdA, new BigDecimal("10.00")),
                accountingUsage(resourceId, 3.0, accountingIdB, new BigDecimal("20.00"))));

        RelocationJournalQuery query = RelocationJournalQuery.receivedHistoryUi(storageId)
                .toBuilder()
                .pageSize(100)
                .build();
        Response journalResponse = relocationFixture.getJournalPageResponse(query, UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(journalResponse.statusCode()).isEqualTo(200);
        List<RelocationResponse> journalRows = journalResponse.jsonPath()
                .getList("content", RelocationResponse.class);
        RelocationResponse journalRow = journalRows.stream()
                .filter(row -> created.getId().equals(row.getId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "Створене accounting receive відсутнє у журналі id=" + created.getId()));
        BigDecimal journalAmount = journalRow.getItems().stream()
                .filter(item -> item.getResource() != null
                        && resourceId.equals(item.getResource().getId()))
                .map(item -> item.getAmount() == null ? BigDecimal.ZERO : item.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        List<StorageItemResponse> inventoryRows = inventoryFixture.listItems(
                        storageId, UserRole.DYNAMIC_LOCATION_OWNER, Map.of("size", 1000, "page", 0))
                .stream()
                .filter(item -> item.getResource() != null
                        && resourceId.equals(item.getResource().getId()))
                .toList();
        Response relocationExport = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RELOCATION_GET_EXPORT,
                UserRole.DYNAMIC_LOCATION_OWNER,
                Map.of("receiverIds", storageId));
        Response inventoryExport = inventoryFixture.exportRemainders(storageId, UserRole.DYNAMIC_LOCATION_OWNER);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(journalAmount).isEqualByComparingTo("5.0");
            softly.assertThat(journalRow.getInvoiceNumber()).isEqualTo(created.getInvoiceNumber());
            softly.assertThat(inventoryRows).hasSize(1);
            softly.assertThat(stock(resourceId) - stockBefore).isEqualTo(5.0);
            softly.assertThat(relocationExport.statusCode()).isEqualTo(200);
            softly.assertThat(relocationExport.asByteArray().length).isPositive();
            softly.assertThat(inventoryExport.statusCode()).isEqualTo(200);
            softly.assertThat(inventoryExport.asByteArray().length).isPositive();
        });
    }

    private void assertSeparateReceivedRows(ResourceUsageRequest first, ResourceUsageRequest second) {
        Long firstResource = first.getResourceId();
        Long secondResource = second.getResourceId();
        double firstBefore = stock(firstResource);
        boolean sameResource = firstResource.equals(secondResource);
        double secondBefore = sameResource ? firstBefore : stock(secondResource);

        RelocationResponse created = receive(List.of(first, second));
        assertThat(allBatches(created)).hasSize(2);
        assertReceivedBatch(created, first);
        assertReceivedBatch(created, second);
        BigDecimal firstExpected = sameResource ? first.getAmount().add(second.getAmount()) : first.getAmount();
        assertThat(stock(firstResource) - firstBefore).isEqualTo(firstExpected.doubleValue());
        if (!sameResource) {
            assertThat(stock(secondResource) - secondBefore).isEqualTo(second.getAmount().doubleValue());
        }
    }

    private void assertReceivedBatch(RelocationResponse relocation, ResourceUsageRequest usage) {
        RelocationItemBatchRequest expected = usage.getBatches().getFirst();
        List<RelocationItemBatchResponse> matching = relocation.getItems().stream()
                .filter(item -> usage.getResourceId().equals(item.getResource().getId()))
                .flatMap(item -> item.getBatches().stream())
                .filter(batch -> expected.getBatchNumber().equals(batch.getBatchNumber()))
                .toList();
        assertThat(matching).singleElement().satisfies(batch -> {
            assertThat(batch.getAccResourceId()).isEqualTo(expected.getAccResourceId());
            assertThat(batch.getAmount()).isEqualByComparingTo(expected.getAmount());
            if (expected.getPaidAmount() == null) {
                assertThat(batch.getPaidAmount()).isNull();
            } else {
                assertThat(batch.getPaidAmount()).isEqualByComparingTo(expected.getPaidAmount());
            }
        });
    }

    private void assertInvalidPaidAmount(BigDecimal paidAmount) {
        double stockBefore = stock(resourceId);
        RelocationInputRequest request = receiveRequest(List.of(accountingUsage(
                resourceId, 1.0, accountingIdA, paidAmount)));

        Response response = apiExecutor.executeRelocationReceive(request, UserRole.DYNAMIC_LOCATION_OWNER);
        double stockAfterRequest = stock(resourceId);
        cleanupUnexpectedSuccess(response);

        assertThat(response.statusCode())
                .as("Некоректна paidAmount=%s має повертати 400. Body: %s",
                        paidAmount, response.getBody().asString())
                .isEqualTo(400);
        assertThat(response.getBody().asString())
                .as("Негативний тест не повинен проходити через невалідний sender fixture")
                .doesNotContain("\"field\":\"senderId\"");
        assertThat(stockAfterRequest).isEqualTo(stockBefore);
    }

    private RelocationResponse receive(List<ResourceUsageRequest> items) {
        Response response = apiExecutor.executeRelocationReceive(
                receiveRequest(items), UserRole.DYNAMIC_LOCATION_OWNER);
        assertThat(response.statusCode())
                .as("POST /relocations/receive. Body: %s", response.getBody().asString())
                .isEqualTo(200);
        RelocationResponse relocation = response.as(RelocationResponse.class);
        relocationIds.add(relocation.getId());
        return relocation;
    }

    private RelocationInputRequest receiveRequest(List<ResourceUsageRequest> items) {
        return RelocationDataFactory.buildReceiveRequest(
                supplierId,
                storageId,
                items,
                "erp-auto-test batch accounting " + UUID.randomUUID());
    }

    private ResourceUsageRequest accountingUsage(Long targetResourceId,
                                                  double amount,
                                                  String accResourceId,
                                                  BigDecimal paidAmount) {
        return RelocationDataFactory.usageWithAccountingBatch(
                targetResourceId,
                amount,
                RelocationDataFactory.uniqueBatchNumber() + "-" + UUID.randomUUID(),
                accResourceId,
                paidAmount);
    }

    private RelocationItemBatchResponse requireBatch(RelocationResponse relocation, String accResourceId) {
        return allBatches(relocation).stream()
                .filter(batch -> accResourceId.equals(batch.getAccResourceId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "Response не містить batch з accResourceId=" + accResourceId));
    }

    private Map<String, Object> storedBatch(UUID batchUuid) {
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.STORAGE_ITEM_BATCHES_GET_BY_RESOURCE,
                UserRole.ADMIN,
                Map.of("storageId", storageId, "resourceId", resourceId));
        assertThat(response.statusCode()).isEqualTo(200);
        List<Map<String, Object>> batches = response.jsonPath().getList("$");
        return batches.stream()
                .filter(batch -> batchUuid.toString().equals(batch.get("batchUuid")))
                .findFirst()
                .orElseThrow(() -> new AssertionError(
                        "Stored batch not found: " + batchUuid));
    }

    private List<RelocationItemBatchResponse> allBatches(RelocationResponse relocation) {
        return relocation.getItems().stream()
                .flatMap(item -> item.getBatches().stream())
                .toList();
    }

    private double stock(Long targetResourceId) {
        return relocationFixture.getResourceStock(storageId, targetResourceId, UserRole.DYNAMIC_LOCATION_OWNER);
    }

    private void cleanupUnexpectedSuccess(Response response) {
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            return;
        }
        RelocationResponse relocation = response.as(RelocationResponse.class);
        if (relocation.getId() == null) {
            return;
        }
        Response deleted = relocationFixture.deleteRelocationRaw(
                UserRole.ADMIN, relocation.getId(), storageId);
        if (deleted.statusCode() < 200 || deleted.statusCode() >= 300) {
            relocationIds.add(relocation.getId());
        }
    }
}
