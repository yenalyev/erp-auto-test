package com.erp.tests.functional.production;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.production.ProductionDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionRawBatchFixture;
import com.erp.models.request.ManufacturingListRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.time.LocalDate;
import java.util.*;

import static org.assertj.core.api.Assertions.*;

@Epic("Production")
@Feature("One raw material batch per finished product batch")
public class ProductionRawBatchValidationApiTest extends BaseFunctionalTest {
    private ProductionRawBatchFixture f;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareRawBatchRule() {
        f = new ProductionRawBatchFixture(testContext, apiExecutor);
        f.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupRecords() { if (f != null) f.cleanupProductions(); }

    @AfterClass(alwaysRun = true)
    public void cleanupFixture() { if (f != null) f.cleanup(); }

    @Test @TestCaseId("TC-PRB-API-001")
    @Description("Нова готова партія та повторний випуск з тим самим UUID сировини дозволені; inspector містить лише A.")
    public void sameRawBatchCanBeUsedAcrossProductionRecords() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        var before = f.snapshot(null);
        f.create(batch, f.getBatchA().getBatchUuid());
        f.create(batch, f.getBatchA().getBatchUuid());
        f.assertRawIngredients(batch, Set.of(f.getBatchA().getBatchNumber()));
        var after = f.snapshot(batch);
        assertThat(after.journal()).isEqualTo(before.journal() + 2);
        assertThat(after.stock().get(f.getProductId()) - before.stock().get(f.getProductId())).isCloseTo(2, within(.001));
        assertThat(after.stock().get(f.getRawId()) - before.stock().get(f.getRawId())).isCloseTo(-20, within(.001));
    }

    @Test @TestCaseId("TC-PRB-API-002")
    @Severity(SeverityLevel.BLOCKER)
    @Description("POST не може додати B до готової партії з A; журнал, усі залишки й інгредієнти незмінні.")
    public void differentRawBatchIsRejectedAcrossRequests() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        f.create(batch, f.getBatchA().getBatchUuid());
        var before = f.snapshot(batch);
        Response response = f.post(f.request(batch, f.getBatchB().getBatchUuid(), 1));
        assertThat(f.snapshot(batch)).as("Rejected POST must be atomic").isEqualTo(before);
        assertBatchValidation(response);
    }

    @Test @TestCaseId("TC-PRB-API-003")
    @Severity(SeverityLevel.BLOCKER)
    public void conflictingBulkItemsAreRejectedAtomically() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        var a = f.request(batch, f.getBatchA().getBatchUuid(), 1);
        var b = f.request(batch, f.getBatchB().getBatchUuid(), 1);
        var before = f.snapshot(null);
        Response response = f.post(ManufacturingListRequest.builder()
                .items(List.of(a.getItems().getFirst(), b.getItems().getFirst())).build());
        assertThat(f.snapshot(null)).as("No partial bulk persistence").isEqualTo(before);
        assertBatchValidation(response);
    }

    @Test @TestCaseId("TC-PRB-API-004")
    public void matchingBulkItemsAreAllowed() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        var a = f.request(batch, f.getBatchA().getBatchUuid(), 1);
        var b = f.request(batch, f.getBatchA().getBatchUuid(), 1);
        var before = f.snapshot(null);
        Response response = f.post(ManufacturingListRequest.builder()
                .items(List.of(a.getItems().getFirst(), b.getItems().getFirst())).build());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertThat(f.snapshot(batch).journal()).isEqualTo(before.journal() + 2);
        f.assertRawIngredients(batch, Set.of(f.getBatchA().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-API-005")
    public void differentFinishedBatchesCanUseDifferentRawBatches() {
        String a = ProductionDataFactory.uniqueBatchNumber(), b = ProductionDataFactory.uniqueBatchNumber();
        f.create(a, f.getBatchA().getBatchUuid());
        f.create(b, f.getBatchB().getBatchUuid());
        f.assertRawIngredients(a, Set.of(f.getBatchA().getBatchNumber()));
        f.assertRawIngredients(b, Set.of(f.getBatchB().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-API-006")
    @Description("Обмеження окреме для кожного resourceId: два різні ресурси можуть мати власні партії.")
    public void twoManualResourcesCanEachUseOneBatch() {
        f.setManual(f.getFifoId(), true);
        try {
            String batch = ProductionDataFactory.uniqueBatchNumber();
            var request = f.request(batch, f.getBatchA().getBatchUuid(), 1);
            f.pick(request, f.getFifoId(), f.getSecondRawBatch().getBatchUuid());
            assertThat(f.post(request).statusCode()).isEqualTo(200);
            assertThat(f.post(request).statusCode()).isEqualTo(200);
            assertThat(f.inspect(batch).getIngredients().stream().filter(i -> "MANUAL".equals(i.getSelection()))
                    .map(i -> i.getResource().getId()).distinct().toList()).containsExactlyInAnyOrder(f.getRawId(), f.getFifoId());
        } finally { f.setManual(f.getFifoId(), false); }
    }

    @Test @TestCaseId("TC-PRB-API-007")
    public void fifoMayCrossRawBatchBoundary() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        // Initial FIFO stock is 100. Two releases need 150: the second necessarily crosses its boundary.
        assertThat(f.post(f.request(batch, f.getBatchA().getBatchUuid(), 15)).statusCode()).isEqualTo(200);
        assertThat(f.post(f.request(batch, f.getBatchA().getBatchUuid(), 15)).statusCode()).isEqualTo(200);
        assertThat(f.inspect(batch).getIngredients().stream()
                .filter(i -> f.getFifoId().equals(i.getResource().getId()) && "FIFO".equals(i.getSelection()))
                .map(i -> i.getBatchName()).distinct().count()).isGreaterThanOrEqualTo(2);
        f.assertRawIngredients(batch, Set.of(f.getBatchA().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-API-008")
    public void missingRawUuidCannotBypassValidation() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        f.create(batch, f.getBatchA().getBatchUuid());
        var before = f.snapshot(batch);
        Response response = f.post(f.request(batch, null, 1));
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(response.jsonPath().getList("errors.field", String.class)).anyMatch(field -> field.contains("batchUuid"));
        assertThat(f.snapshot(batch)).isEqualTo(before);
    }

    @Test @TestCaseId("TC-PRB-API-009")
    @Description("PUT змінює кількість/дату, зберігає UUID A і не конфліктує із сусіднім записом тієї самої партії.")
    public void amountAndDateEditPreservesRawBatch() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        var stored = f.create(batch, f.getBatchA().getBatchUuid());
        f.create(batch, f.getBatchA().getBatchUuid());
        var request = f.request(batch, f.getBatchA().getBatchUuid(), 2);
        request.getItems().getFirst().setDate(LocalDate.now().minusDays(1));
        var before = f.snapshot(batch);
        Response response = f.getProduction().updateRaw(UserRole.ADMIN, stored.getId(), f.getStorageId(), request);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var edited = response.as(ManufacturingItemResponse.class);
        assertThat(edited.getAmount()).isEqualTo(2.0);
        assertThat(edited.getDate()).isEqualTo(request.getItems().getFirst().getDate());
        var after = f.snapshot(batch);
        assertThat(after.journal()).isEqualTo(before.journal());
        assertThat(after.stock().get(f.getRawId()) - before.stock().get(f.getRawId())).isCloseTo(-10, within(.001));
        f.assertRawIngredients(batch, Set.of(f.getBatchA().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-API-010")
    @Severity(SeverityLevel.BLOCKER)
    @Description("PUT із B у партії з A повинен відхилятися або зберігати A (якщо API не редагує inputs); змішування заборонене.")
    public void editCannotIntroduceAnotherRawBatch() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        var stored = f.create(batch, f.getBatchA().getBatchUuid());
        f.create(batch, f.getBatchA().getBatchUuid());
        var before = f.snapshot(batch);
        Response response = f.getProduction().updateRaw(UserRole.ADMIN, stored.getId(), f.getStorageId(),
                f.request(batch, f.getBatchB().getBatchUuid(), 1));
        assertThat(response.statusCode()).isIn(200, 400);
        assertThat(f.snapshot(batch)).as("PUT must not replace the stored A with B").isEqualTo(before);
        if (response.statusCode() == 400) assertBatchValidation(response);
        f.assertRawIngredients(batch, Set.of(f.getBatchA().getBatchNumber()));
    }

    @Test @TestCaseId("TC-PRB-API-011")
    public void unknownOrWrongResourceUuidIsRejectedWithoutEffects() {
        String batch = ProductionDataFactory.uniqueBatchNumber();
        for (UUID uuid : List.of(UUID.randomUUID(), f.getSecondRawBatch().getBatchUuid())) {
            var before = f.snapshot(null);
            Response response = f.post(f.request(batch, uuid, 1));
            assertThat(response.statusCode()).isEqualTo(400);
            assertThat(response.jsonPath().getList("errors.field", String.class)).anyMatch(field -> field.contains("batchUuid"));
            assertThat(f.snapshot(null)).isEqualTo(before);
        }
    }

    @Test @TestCaseId("TC-PRB-API-012")
    public void changingSecondManualResourceIsAlsoRejected() {
        f.setManual(f.getFifoId(), true);
        try {
            String batch = ProductionDataFactory.uniqueBatchNumber();
            var first = f.request(batch, f.getBatchA().getBatchUuid(), 1);
            f.pick(first, f.getFifoId(), f.getSecondRawBatch().getBatchUuid());
            assertThat(f.post(first).statusCode()).isEqualTo(200);
            var second = f.request(batch, f.getBatchA().getBatchUuid(), 1);
            f.pick(second, f.getFifoId(), f.getFifoTail().getBatchUuid());
            var before = f.snapshot(batch);
            Response response = f.post(second);
            assertThat(f.snapshot(batch)).isEqualTo(before);
            assertBatchValidation(response);
        } finally { f.setManual(f.getFifoId(), false); }
    }

    @Test @TestCaseId("TC-PRB-API-013")
    public void conflictingItemRollsBackUnrelatedValidBulkItem() {
        String existing = ProductionDataFactory.uniqueBatchNumber(), fresh = ProductionDataFactory.uniqueBatchNumber();
        f.create(existing, f.getBatchA().getBatchUuid());
        var valid = f.request(fresh, f.getBatchB().getBatchUuid(), 1);
        var invalid = f.request(existing, f.getBatchB().getBatchUuid(), 1);
        var before = f.snapshot(existing);
        Response response = f.post(ManufacturingListRequest.builder()
                .items(List.of(valid.getItems().getFirst(), invalid.getItems().getFirst())).build());
        assertThat(f.snapshot(existing)).as("Valid item must roll back with conflicting item").isEqualTo(before);
        assertBatchValidation(response);
    }

    public static void assertBatchValidation(Response response) {
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
        List<Map<String, Object>> errors = response.jsonPath().getList("errors");
        assertThat(errors).isNotEmpty().anySatisfy(error -> {
            assertThat(String.valueOf(error.get("field"))).containsIgnoringCase("batch");
            assertThat(String.valueOf(error.get("messages"))).containsIgnoringCase("парт");
        });
    }
}
