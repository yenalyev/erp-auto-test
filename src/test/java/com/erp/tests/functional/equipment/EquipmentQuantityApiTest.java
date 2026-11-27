package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.EquipmentQuantityFixture;
import com.erp.models.request.EquipmentCreateRequest;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.response.EquipmentSimpleResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment")
@Feature("REQ-EQU-002 — Кількість обладнання")
public class EquipmentQuantityApiTest extends BaseFunctionalTest {
    private EquipmentQuantityFixture fixture;

    @BeforeClass(alwaysRun = true)
    public void prepareQuantityLocations() {
        fixture = new EquipmentQuantityFixture(testContext, apiExecutor);
        fixture.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanQuantityLocations() {
        if (fixture != null) {
            fixture.cleanup();
        }
    }

    @Test
    @TestCaseId("TC-EQU-QTY-API-001")
    @Description("POST multipart як у формі: items[0].count=3, serialNumber та inventoryNumber порожні. Повторно прочитати всі одиниці та отримання.")
    public void createsExactlyTheRequestedUnits() {
        var item = fixture.item("batch").count(3).build();
        var beforeStock = fixture.stock(fixture.targetId);
        var beforeReceipts = receiptIds(fixture.targetId);
        var control = fixture.stock(fixture.controlId);

        var created = fixture.assertCreated(fixture.create(fixture.request(fixture.targetId, item)),
                item, fixture.targetId, 3);
        fixture.assertGeneratedNumbers(created);
        assertReceiptDelta(beforeReceipts, created);
        assertStockDelta(beforeStock, created);
        assertThat(fixture.stock(fixture.controlId)).containsExactlyElementsOf(control);
    }

    @DataProvider
    public Object[][] invalidCounts() {
        return new Object[][]{{"zero", 0, ""}, {"negative", -1, ""}, {"serial", 2, "SN-"}};
    }

    @Test(dataProvider = "invalidCounts")
    @TestCaseId("TC-EQU-QTY-API-002")
    @Description("Multipart із count=0, count=-1 або count=2 із серійним номером. Валідна сусідня позиція у тому самому запиті перевіряє атомарність.")
    public void rejectsInvalidCountWithoutCreatingEquipment(String suffix, int count, String serialPrefix) {
        var before = fixture.stock(fixture.targetId);
        var control = fixture.stock(fixture.controlId);
        var receipts = receiptIds(fixture.targetId);
        var valid = fixture.item(suffix + "-valid").count(1).build();
        var invalid = fixture.item(suffix).count(count)
                .serialNumber(serialPrefix.isEmpty() ? "" : serialPrefix + fixture.marker).build();

        var rejected = Allure.step("Надіслати валідну та невалідну позиції одним запитом", () ->
                fixture.create(fixture.request(fixture.targetId, valid, invalid)));

        assertThat(fixture.stock(fixture.targetId)).containsExactlyElementsOf(before);
        assertThat(fixture.stock(fixture.controlId)).containsExactlyElementsOf(control);
        assertThat(receiptIds(fixture.targetId)).containsExactlyElementsOf(receipts);
        assertThat(rejected.statusCode()).as(rejected.asString()).isEqualTo(400);
        assertThat(rejected.asString()).contains("count");
    }

    @Test
    @TestCaseId("TC-EQU-QTY-API-003")
    @Description("Два клієнти одночасно надсилають multipart з count=2 без серійних та інвентарних номерів на одну локацію. Обидва отримання зберігаються з чотирма унікальними номерами.")
    public void generatesDistinctNumbersAcrossConcurrentBatches() throws Exception {
        var first = fixture.item("concurrent-a").count(2).build();
        var second = fixture.item("concurrent-b").count(2).build();
        var before = fixture.stock(fixture.targetId);
        var receipts = receiptIds(fixture.targetId);
        var control = fixture.stock(fixture.controlId);
        var start = new CyclicBarrier(2);
        var firstRequest = fixture.request(fixture.targetId, first);
        var secondRequest = fixture.request(fixture.targetId, second);

        try (var workers = Executors.newFixedThreadPool(2)) {
            var firstTask = workers.submit(() -> postAtBarrier(start, firstRequest));
            var secondTask = workers.submit(() -> postAtBarrier(start, secondRequest));
            var a = firstTask.get(60, TimeUnit.SECONDS);
            var b = secondTask.get(60, TimeUnit.SECONDS);
            Allure.addAttachment("Client HTTP intervals", "first=" + a.started() + " to " + a.finished()
                    + ", second=" + b.started() + " to " + b.finished());
            assertThat(a.started()).isBefore(b.finished());
            assertThat(b.started()).isBefore(a.finished());
            var itemsA = fixture.assertCreated(a.response(), first, fixture.targetId, 2);
            var itemsB = fixture.assertCreated(b.response(), second, fixture.targetId, 2);
            var all = Stream.concat(itemsA.stream(), itemsB.stream()).toList();
            fixture.assertGeneratedNumbers(all);
            assertReceiptDelta(receipts, itemsA, itemsB);
            assertStockDelta(before, all);
            assertThat(fixture.stock(fixture.controlId)).containsExactlyElementsOf(control);
        }
    }

    private TimedPost postAtBarrier(CyclicBarrier barrier, EquipmentCreateRequest request) throws Exception {
        barrier.await(10, TimeUnit.SECONDS);
        var started = Instant.now();
        var response = fixture.create(request);
        return new TimedPost(response, started, Instant.now());
    }

    private record TimedPost(Response response, Instant started, Instant finished) {}

    private List<Long> receiptIds(Long storage) {
        return fixture.receipts(storage).stream().map(RelocationResponse::getId).sorted().toList();
    }

    @SafeVarargs
    private final void assertReceiptDelta(List<Long> before, List<EquipmentResponse>... batches) {
        var added = fixture.receipts(fixture.targetId).stream()
                .filter(receipt -> !before.contains(receipt.getId())).toList();
        assertThat(added).hasSize(batches.length);
        for (var batch : batches) {
            var ids = batch.stream().map(EquipmentResponse::getId).sorted().toList();
            assertThat(added).anySatisfy(receipt -> {
                assertThat(receipt.getSender().getId()).isEqualTo(fixture.supplierId);
                assertThat(receipt.getRecipient().getId()).isEqualTo(fixture.targetId);
                assertThat(receipt.getEquipmentItems().stream().map(EquipmentSimpleResponse::getId).sorted().toList())
                        .containsExactlyElementsOf(ids);
            });
        }
    }

    private void assertStockDelta(List<EquipmentSimpleResponse> before, List<EquipmentResponse> added) {
        var after = fixture.stock(fixture.targetId);
        assertThat(after).containsAll(before).hasSize(before.size() + added.size());
        assertThat(after.stream().filter(item -> !before.contains(item)).map(EquipmentSimpleResponse::getId).toList())
                .containsExactlyInAnyOrderElementsOf(added.stream().map(EquipmentResponse::getId).toList());
    }
}
