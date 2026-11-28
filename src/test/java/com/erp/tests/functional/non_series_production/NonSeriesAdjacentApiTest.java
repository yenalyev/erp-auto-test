package com.erp.tests.functional.non_series_production;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.NonSeriesAdjacentFixture;
import com.erp.models.common.DefectWriteOffBatch;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;

import static com.erp.fixtures.NonSeriesAdjacentFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Epic("Non-series production")
@Feature("CPMA-1066: adjacent stock workflows")
public class NonSeriesAdjacentApiTest extends BaseFunctionalTest {
    private static final String REGULAR_ASSET_CATEGORY = "REGULAR";
    private static final String NON_SERIES_ASSET_CATEGORY = "NON_SERIES_PRODUCT";

    private NonSeriesAdjacentFixture data;
    private boolean ownerBound;

    private void prepare() {
        data = new NonSeriesAdjacentFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupAdjacentData() {
        try { if (data != null) data.cleanup(); }
        finally { data = null; if (ownerBound) apiExecutor.restoreDefaultSessionForRole(UserRole.SECONDARY_LOCATION_OWNER); ownerBound = false; }
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-ADJ-API-001")
    @Description("STORAGE defect: реальний NSP=10; POST 2 → PUT 3 → DELETE з batchUuid/isProduced=true як у DefectFormPage. GET браку, точні залишки/UUID, сировина та B/C незмінні.")
    public void storageDefectEditAndCancelRestoreOriginalBatch() {
        prepare();
        var response = data.createDefect(data.defectRequest(data.a.getId(), 2, null));
        ok(response);
        long id = response.as(DefectResponse.class).getId();
        assertDefect(id, data.a.getId(), 2, 0);
        data.assertStock(8, 0); data.assertMainBatch(data.a.getId(), 8);
        var update = apiExecutor.executeDefectUpdate(id, data.defectRequest(data.a.getId(), 3, null), UserRole.ADMIN);
        ok(update);
        assertDefect(id, data.a.getId(), 3, 0);
        data.assertStock(7, 0); data.assertMainBatch(data.a.getId(), 7);
        ok(data.deleteDefect(id, data.a.getId()));
        data.assertStock(10, 0); data.assertMainBatch(data.a.getId(), 10);
        assertThat(data.read()).isEqualTo(data.main);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-002")
    @Description("Передати/прийняти 6, брак2 саме доставленої NSP партії; списати1. Списання не віднімає справний stock удруге. Брак зі списанням не можна edit/delete. Скасувати списання, потім брак: той самий UUID повернуто.")
    public void receivedDefectWriteOffAndReversalPreserveConservation() {
        prepare();
        var move = data.transfer(6);
        var body = data.defectRequest(data.b.getId(), 2, move.getId());
        var response = data.createDefect(body); ok(response);
        long id = response.as(DefectResponse.class).getId();
        data.assertStock(4, 4); data.assertMainBatch(data.b.getId(), 4);
        var written = data.writeOff(DefectWriteOffRequest.builder().defectId(id).storageId(data.b.getId())
                .amount(BigDecimal.ONE).description(data.marker).batches(List.of(DefectWriteOffBatch.builder()
                        .batchUuid(data.main.getProductBatchUuid()).batchNumber(data.main.getProductBatchName())
                        .amount(BigDecimal.ONE).build())).build());
        ok(written);
        assertDefect(id, data.b.getId(), 1, 1);
        data.assertStock(4, 4);
        var before = data.stocks();
        rejected(apiExecutor.executeDefectUpdate(id, body, UserRole.ADMIN));
        rejected(data.deleteDefect(id, data.b.getId()));
        assertThat(data.stocks()).isEqualTo(before); assertDefect(id, data.b.getId(), 1, 1);
        data.cancelWriteOff(written.as(DefectWriteOffResponse.class).getId(), data.b.getId());
        assertDefect(id, data.b.getId(), 2, 0); data.assertStock(4, 4);
        ok(data.deleteDefect(id, data.b.getId()));
        data.assertStock(4, 6); data.assertMainBatch(data.b.getId(), 6);
        assertThat(data.read()).isEqualTo(data.main);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-003")
    @Description("Зберегти send6 без приймання. POST RELOCATION defect2 із доставленою партією відхиляється; snapshot запасів і виробництва незмінний. Після приймання той самий payload дозволений.")
    public void relocationDefectRequiresActualReceipt() {
        prepare();
        var sent = data.sendTo(data.a.getId(), data.b.getId(), data.main, 6);
        var body = data.defectRequest(data.b.getId(), 2, sent.getId());
        var before = data.stocks();
        rejected(data.createDefect(body));
        assertThat(data.stocks()).isEqualTo(before);
        data.accept(sent);
        ok(data.createDefect(body));
        data.assertStock(4, 4); data.assertMainBatch(data.b.getId(), 4);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-004")
    @Description("На B отримати main6 і sibling8 того самого NSP. Main5 передати B→C. Брак2 за початковим переміщенням відхилено: чужа достатня партія не заміщує доставлений UUID. Брак1 дозволено; sibling/сировина незмінні.")
    public void unrelatedBatchCannotCoverDepletedRelocation() {
        prepare();
        var sibling = data.create(data.existingRequest(8), UserRole.ADMIN);
        var incoming = data.transfer(6);
        data.accept(data.sendTo(data.a.getId(), data.b.getId(), sibling, 8));
        data.accept(data.sendTo(data.b.getId(), data.c.getId(), data.main, 5));
        var before = data.stocks();
        rejected(data.createDefect(data.defectRequest(data.b.getId(), 2, incoming.getId())));
        assertThat(data.stocks()).isEqualTo(before);
        data.assertBatch(data.b.getId(), sibling.getProductBatchUuid(), sibling.getProductBatchName(), data.productId(), 8);
        var allowed = data.createDefect(data.defectRequest(data.b.getId(), 1, incoming.getId())); ok(allowed);
        data.assertMainBatch(data.b.getId(), 0);
        data.assertBatch(data.b.getId(), sibling.getProductBatchUuid(), sibling.getProductBatchName(), data.productId(), 8);
        assertThat(data.stock(data.c.getId(), data.productId())).isEqualTo(5);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(64);
        assertThat(data.read()).isEqualTo(data.main);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-005")
    @Description("GET send snapshot/version → PUT без змін → 6→4→7. Перерахунок тільки A і тієї самої партії. Empty та11 відхилено без зміни history/stock; після accept B отримує7.")
    public void editingInTransitQuantityUsesOnlyDeltaAndSameBatch() {
        prepare();
        var move = data.current(data.sendTo(data.a.getId(), data.b.getId(), data.main, 6));
        ok(data.edit(move, data.editSnapshot(move)));
        data.assertStock(4, 0); data.assertMainBatch(data.a.getId(), 4);
        move = data.current(move); ok(data.edit(move, data.quantity(move, 4)));
        data.assertStock(6, 0); data.assertMainBatch(data.a.getId(), 6);
        move = data.current(move); ok(data.edit(move, data.quantity(move, 7)));
        data.assertStock(3, 0); data.assertMainBatch(data.a.getId(), 3);
        move = data.current(move);
        var before = data.stocks(); var history = data.history(data.a.getId());
        rejected(data.edit(move, data.editSnapshot(move).toBuilder().items(List.of()).build()));
        rejected(data.edit(move, data.quantity(move, 11)));
        assertThat(data.stocks()).isEqualTo(before);
        assertThat(data.history(data.a.getId())).usingRecursiveFieldByFieldElementComparator().containsExactlyElementsOf(history);
        var accepted = data.accept(move);
        assertThat(accepted.getItems().getFirst().getAmount()).isEqualByComparingTo("7");
        data.assertStock(3, 7); data.assertMainBatch(data.b.getId(), 7);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-006")
    @Description("Редагування змішаної видачі: NSP main4+raw3 → sibling NSP2+raw5. Повернення старого UUID і списання нового без другого списання сировини; metadata batches/record persisted GET.")
    public void mixedSendCanReplaceBatchAndResourceWithoutDoubleTaking() {
        prepare();
        var sibling = data.create(data.existingRequest(3), UserRole.ADMIN);
        var request = data.sendRequest(data.b.getId(), 4);
        var items = new ArrayList<>(request.getItems()); items.add(ResourceUsageRequest.builder().resourceId(data.raw.getId()).amount(BigDecimal.valueOf(3)).build());
        var sent = data.send(request.toBuilder().items(items).build(), UserRole.ADMIN); ok(sent);
        var move = data.current(sent.as(RelocationResponse.class));
        var body = data.editSnapshot(move);
        var replacement = ResourceUsageRequest.builder().resourceId(data.productId()).amount(BigDecimal.valueOf(2))
                .batches(List.of(RelocationItemBatchRequest.builder().batchUuid(sibling.getProductBatchUuid())
                        .batchNumber(sibling.getProductBatchName()).isProduced(true).amount(BigDecimal.valueOf(2)).build())).build();
        ok(data.edit(move, body.toBuilder().items(List.of(replacement,
                ResourceUsageRequest.builder().resourceId(data.raw.getId()).amount(BigDecimal.valueOf(5)).build())).build()));
        var current = data.current(move);
        assertThat(current.getItems()).hasSize(2);
        data.assertMainBatch(data.a.getId(), 10);
        data.assertBatch(data.a.getId(), sibling.getProductBatchUuid(), sibling.getProductBatchName(), data.productId(), 1);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(69);
        assertThat(data.stock(data.b.getId(), data.raw.getId())).isZero();
        assertThat(data.stock(data.c.getId(), data.productId())).isZero();
        data.accept(current);
        assertThat(data.stock(data.b.getId(), data.raw.getId())).isEqualTo(5);
        data.assertBatch(data.b.getId(), sibling.getProductBatchUuid(), sibling.getProductBatchName(), data.productId(), 2);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-007")
    @Description("GET draft send6 → redirect B→C; sender immutable. Зберегти snapshot → accept → replay PUT4: відмова не змінює завершений запис/кількість. UUID на C той самий, B=0.")
    public void redirectAndStaleEditAfterReceiptPreserveSettledDelivery() {
        prepare();
        var move = data.current(data.sendTo(data.a.getId(), data.b.getId(), data.main, 6));
        var before = data.stocks();
        rejected(data.edit(move, data.editSnapshot(move).toBuilder().senderId(data.b.getId()).build()));
        assertThat(data.stocks()).isEqualTo(before);
        ok(data.edit(move, data.editSnapshot(move).toBuilder().recipientId(data.c.getId()).build()));
        move = data.current(move);
        assertThat(move.getRecipient().getId()).isEqualTo(data.c.getId());
        var stale = data.quantity(move, 4);
        data.accept(move);
        before = data.stocks();
        rejected(data.edit(move, stale));
        assertThat(data.stocks()).isEqualTo(before);
        assertThat(data.stock(data.a.getId(), data.productId())).isEqualTo(4);
        assertThat(data.stock(data.b.getId(), data.productId())).isZero();
        assertThat(data.stock(data.c.getId(), data.productId())).isEqualTo(6);
        data.assertMainBatch(data.c.getId(), 6);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-008")
    @Description("Snapshot відкритої інвентаризації NSP10 → send4 → replay stale PUT. 412/modifiedResourceIds/current snapshot; жодного stock/history/закриття. Прийняти актуальні6 й зберегти: партія не створена повторно.")
    public void staleInventoryCannotRestoreIssuedNonSeriesOutput() {
        prepare();
        var process = data.openInventory(data.a.getId());
        var stale = data.inventorySnapshot(data.a.getId());
        data.sendTo(data.a.getId(), data.b.getId(), data.main, 4);
        assertInventoryConflict(data.a.getId(), stale, process.getId(), 6);
        ok(data.inventory.conductInventoryRaw(data.a.getId(), UserRole.ADMIN, data.inventorySnapshot(data.a.getId())));
        assertThat(data.inventory.requireInventoryProcess(process.getId(), UserRole.ADMIN).getState()).isEqualTo("CLOSED");
        data.assertStock(6, 0); data.assertMainBatch(data.a.getId(), 6);
        assertThat(data.history(data.a.getId())).noneMatch(r -> Set.of("ADDED_INV", "REMOVED_INV").contains(r.getResourceOperationType()));
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-009")
    @Description("B має NSP2, draft інвентаризації. Після draft прийнято ще3 того самого UUID. Replay tombstone removed=true, amount=0 зі старою version має412, актуальні5 збережено, процес OPEN, ніяких inventory history.")
    public void receivedNonSeriesOutputCannotBeDeletedByStaleInventoryRow() {
        prepare(); data.transfer(2);
        var process = data.openInventory(data.b.getId());
        var original = data.inventorySnapshot(data.b.getId());
        data.transfer(3);
        var stale = original.toBuilder().resources(original.getResources().stream()
                .map(r -> r.getResourceId().equals(data.productId()) ? r.toBuilder().removed(true).amount(BigDecimal.ZERO).build() : r).toList()).build();
        assertInventoryConflict(data.b.getId(), stale, process.getId(), 5);
        data.assertStock(5, 5); data.assertMainBatch(data.b.getId(), 5);
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-ADJ-API-010")
    @Description("Одночасні send7 і STORAGE defect7 з однієї NSP партії10: прогріта сесія, latch, перекриття. Один успіх, інший контрольований4xx, goodA=3 і відсутнє подвійне списання; усі успіхи tracked для rollback.")
    public void concurrentDefectAndSendCannotSpendSameOutputTwice() throws Exception {
        prepare();
        var send = data.sendRequest(data.b.getId(), 7);
        var defect = data.defectRequest(data.a.getId(), 7, null);
        var results = race(() -> data.send(send, UserRole.ADMIN), () -> data.createDefect(defect));
        Allure.addAttachment("Defect/send final stock", data.stocks().toString());
        data.assertStock(3, 0); data.assertMainBatch(data.a.getId(), 3);
        assertThat(data.read()).isEqualTo(data.main);
        assertThat(results.stream().filter(r -> r.statusCode() == 200).count()).isEqualTo(1);
        assertThat(results.stream().filter(r -> r.statusCode() != 200).toList()).allSatisfy(NonSeriesAdjacentApiTest::rejected);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-011")
    @Description("Два клієнти з одного GET send6: PUT4 проти accept. Після конкурентного завершення accepted amount=4 або6 за порядком транзакцій; A+B=10, CREATED відсутній, replay старого PUT відхилено.")
    public void concurrentReceiveAndEditKeepOneCoherentFinalQuantity() throws Exception {
        prepare();
        var move = data.current(data.sendTo(data.a.getId(), data.b.getId(), data.main, 6));
        var edit = data.quantity(move, 4);
        var results = race(() -> data.edit(move, edit), () -> {
            var response = data.moves.resolveRaw(UserRole.ADMIN, move.getId(), data.b.getId(), RelocationState.FINISHED);
            data.trackRelocation(response); return response;
        });
        assertThat(results).allSatisfy(r -> assertThat(r.statusCode()).as(r.asString()).isIn(200, 400, 409, 422));
        // A controlled lock conflict may require the receiver to reload and retry once.
        var pending = data.moves.findInTransitById(UserRole.ADMIN, data.a.getId(), move.getId());
        if (pending != null) data.accept(pending);
        else if (results.get(1).statusCode() == 200) data.trackRelocation(results.get(1));
        var received = data.stock(data.b.getId(), data.productId());
        assertThat(received).isIn(4.0, 6.0);
        data.assertStock(10 - received, received); data.assertMainBatch(data.b.getId(), received);
        rejected(data.edit(move, edit));
        assertThat(data.moves.findInTransitById(UserRole.ADMIN, data.a.getId(), move.getId())).isNull();
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-012")
    @Description("Інспектор реальної NSP партії після передачі4: UUID, nonSeries=true, source/date/unit/amount10, фактична сировина20, немає techMap, stock A6/B4 та рух4. Інша партія того самого ресурсу не домішана.")
    public void batchInspectorShowsNonSeriesProvenanceAndActualIngredients() {
        prepare();
        var sibling = data.create(data.existingRequest(2), UserRole.ADMIN);
        var move = data.transfer(4);
        var records = data.inventory.inspectBatch(data.main.getProductBatchName(), UserRole.ADMIN);
        assertThat(records).singleElement().satisfies(record -> {
            assertThat(record.getId()).isEqualTo(data.main.getProductBatchUuid());
            assertThat(record.getResource().getId()).isEqualTo(data.productId());
            assertThat(record.getProductions()).singleElement().satisfies(p -> {
                assertThat(p.getNonSeries()).isTrue(); assertThat(p.getId()).isEqualTo(data.main.getId());
                assertThat(p.getStorage().getId()).isEqualTo(data.a.getId());
                assertThat(p.getAmount()).isEqualByComparingTo("10");
                assertThat(p.getDate()).isEqualTo(data.main.getEnd()); assertThat(p.getTechMap()).isNull();
            });
            assertThat(record.getIngredients()).singleElement().satisfies(i -> {
                assertThat(i.getResource().getId()).isEqualTo(data.raw.getId());
                assertThat(i.getAmount()).isEqualByComparingTo("20"); assertThat(i.getBatchName()).isNotBlank();
            });
            assertThat(record.getStock()).hasSize(2);
            assertThat(record.getStock().stream().mapToDouble(s -> s.getAmount().doubleValue()).sum()).isEqualTo(10);
            assertThat(record.getMovements()).anySatisfy(m -> {
                assertThat(m.getRelocationId()).isEqualTo(move.getId()); assertThat(m.getAmount()).isEqualByComparingTo("4");
            });
        });
        data.assertBatch(data.a.getId(), sibling.getProductBatchUuid(), sibling.getProductBatchName(), data.productId(), 2);
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-ADJ-API-013")
    @Description("Відомий дефект: HTTP 400 замість 200. NSP10 → передати й прийняти4 → GET snapshot → клієнтський STOCK PUT з тим самим amount/usage/batchUuid і новим description. Очікується200 та повторний GET нового опису; виробництво крім опису, всі партії/stock/raw A/B/C і прийняте переміщення незмінні, у тому числі при відмові.")
    public void descriptionRemainsEditableAfterPartialTransfer() {
        prepare(); var move = data.transfer(4);
        data.assertStock(6, 4); data.assertMainBatch(data.a.getId(), 6); data.assertMainBatch(data.b.getId(), 4);
        assertDescriptionEditAllowed(null, move.getId());
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-ADJ-API-014")
    @Description("Відомий дефект: HTTP 400 замість 200. NSP10 → STORAGE defect2 → GET snapshot → клієнтський STOCK PUT з незмінними amount/usage/batchUuid та новим description. Очікується200 та повторний GET нового опису; виробництво крім опису, брак2, усі партії/stock/raw A/B/C незмінні, у тому числі при відмові.")
    public void descriptionRemainsEditableAfterDefect() {
        prepare(); var defect = data.createDefect(data.defectRequest(data.a.getId(), 2, null)); ok(defect);
        data.assertStock(8, 0); data.assertMainBatch(data.a.getId(), 8);
        assertDescriptionEditAllowed(defect.as(DefectResponse.class).getId(), null);
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-ADJ-API-021")
    @Description("Контроль без використання результату: клієнтський PUT зі snapshot GET змінює лише description, повтор того самого PUT і очищення опису дозволені. HTTP200, повторний GET, кількості/UUID/сировина та всі партії A/B/C незмінні.")
    public void descriptionEditReplayAndClearWithoutConsumption() {
        prepare(); data.assertStock(10, 0);
        var snapshot = data.read();
        var body = data.descriptionRequest(snapshot, data.marker + " Оновлено «опис» <>&");
        for (var request : List.of(body, body, body.toBuilder().description("").build())) {
            var stocks = data.stocks(); var batches = data.descriptionBatchSnapshot();
            var response = Allure.step("Зберегти лише опис і повторно прочитати стан", () -> descriptionUpdate(request));
            assertDescriptionState(snapshot, request.getDescription(), response, stocks, batches);
        }
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-ADJ-API-022")
    @Description("Сумісні конкурентні дії зі спільного snapshot NSP10: правка лише description і видача4. Прогріта сесія/barrier, підтверджене клієнтське перекриття, обидва HTTP200; приймання4, повторний GET опису, A6/B4/raw80, одна початкова партія і незмінний контроль C. Не доводить перекриття транзакцій БД.")
    public void concurrentDescriptionAndTransferPreserveBothChanges() throws Exception {
        prepare();
        var snapshot = data.read();
        var body = data.descriptionRequest(snapshot, data.marker + " concurrent transfer description");
        var send = data.sendRequest(data.b.getId(), 4);
        var results = race(() -> descriptionUpdate(body), () -> data.send(send, UserRole.ADMIN));
        if (results.get(1).statusCode() == 200) data.accept(results.get(1).as(RelocationResponse.class));
        data.assertStock(6, 4); data.assertMainBatch(data.a.getId(), 6); data.assertMainBatch(data.b.getId(), 4);
        assertSoftly(soft -> {
            soft.assertThat(results).allSatisfy(NonSeriesAdjacentFixture::ok);
            soft.assertThat(data.read()).usingRecursiveComparison().ignoringFields("description").isEqualTo(snapshot);
            soft.assertThat(data.read().getDescription()).isEqualTo(body.getDescription());
        });
    }

    @Test(groups = "nsp-description") @TestCaseId("TC-NSP-ADJ-API-023")
    @Description("Сумісні конкурентні дії зі спільного snapshot NSP10: правка лише description і STORAGE defect2. Прогріта сесія/barrier, підтверджене клієнтське перекриття, обидва HTTP200; GET опису/браку2, A8/B0/raw80, початковий UUID і незмінний контроль C. Не доводить перекриття транзакцій БД.")
    public void concurrentDescriptionAndDefectPreserveBothChanges() throws Exception {
        prepare();
        var snapshot = data.read();
        var body = data.descriptionRequest(snapshot, data.marker + " concurrent defect description");
        var defect = data.defectRequest(data.a.getId(), 2, null);
        var results = race(() -> descriptionUpdate(body), () -> data.createDefect(defect));
        if (results.get(1).statusCode() == 200)
            assertDefect(results.get(1).as(DefectResponse.class).getId(), data.a.getId(), 2, 0);
        data.assertStock(8, 0); data.assertMainBatch(data.a.getId(), 8);
        assertSoftly(soft -> {
            soft.assertThat(results).allSatisfy(NonSeriesAdjacentFixture::ok);
            soft.assertThat(data.read()).usingRecursiveComparison().ignoringFields("description").isEqualTo(snapshot);
            soft.assertThat(data.read().getDescription()).isEqualTo(body.getDescription());
        });
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-015")
    @Description("Погоджено 2026-10-29: NSP як вхід іншого NSP. POST newProduct amount2, usage main3/unit з конкретним batchUuid: main10→4, nested2; raw лишається80. Передати nested1, Inspector входу і viewer raw6 підтверджують вкладений рецепт.")
    public void nestedNonSeriesProductionUsesActualBatchAndTracesRawRecipe() {
        prepare();
        ok(apiExecutor.execute(ApiEndpointDefinition.RESOURCE_BATCH_SELECTION_PUT, UserRole.ADMIN,
                new ResourceBatchSelectionRequest(true), data.a.getId(), data.productId()));
        var nested = data.create(data.createRequest().toBuilder().amount(BigDecimal.valueOf(2))
                .newProduct(data.createRequest().getNewProduct().toBuilder().name(data.marker + "-nested").build())
                .resourceUsageList(List.of(NonSeriesProductionResourceUsageRequest.builder().resourceId(data.productId())
                        .amount(BigDecimal.valueOf(3)).batchUuid(data.main.getProductBatchUuid()).build())).build(), UserRole.ADMIN);
        data.assertStock(4, 0); data.assertMainBatch(data.a.getId(), 4);
        assertThat(data.stock(data.a.getId(), nested.getProductResource().getId())).isEqualTo(2);
        var sent = data.accept(data.sendTo(data.a.getId(), data.b.getId(), nested, 1));
        var record = data.inventory.inspectBatch(nested.getProductBatchName(), UserRole.ADMIN).getFirst();
        assertThat(record.getIngredients()).singleElement().satisfies(i -> {
            assertThat(i.getResource().getId()).isEqualTo(data.productId());
            assertThat(i.getBatchName()).isEqualTo(data.main.getProductBatchName());
            assertThat(i.getAmount()).isEqualByComparingTo("6");
        });
        assertViewerIngredient(sent.getId(), data.raw.getId(), 6);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(80);
        assertThat(data.stock(data.c.getId(), nested.getProductResource().getId())).isZero();
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-016")
    @Description("Погоджена заборона nonSeries в серійному контурі. Валідні за формою POST TM з nonSeries у input/output/alternative та production order output мають відмову саме на nonSeries resourceId. Прямий API, stock/production незмінні.")
    public void serialMapsAndProductionOrdersRejectNonSeriesResources() {
        prepare();
        var before = data.stocks();
        var template = TechnologicalMapRequest.builder().name(data.marker).type("PRODUCTION").storageIds(Set.of(data.a.getId()))
                .input(List.of(new ResourceUsageRequest(data.raw.getId(), 1.0)))
                .output(List.of(new ResourceUsageRequest(data.raw.getId(), 1.0))).build();
        var invalid = List.of(template.toBuilder().name(data.marker + "-input").input(List.of(new ResourceUsageRequest(data.productId(), 1.0))).build(),
                template.toBuilder().name(data.marker + "-output").output(List.of(new ResourceUsageRequest(data.productId(), 1.0))).build(),
                template.toBuilder().name(data.marker + "-alternative").input(List.of()).groups(List.of(TechnologicalMapAlternativeGroupRequest.builder()
                        .name("NSP alternative").alternativeResources(List.of(TechnologicalMapAlternativeGroupResourceRequest.builder()
                                .resourceId(data.productId()).amount(1.0).isDefault(true).build())).build())).build());
        for (var body : invalid) {
            var response = data.createTechMap(body); rejected(response);
            assertThat(response.asString().toLowerCase(Locale.ROOT)).as("Specific non-series validation").contains("несерійн");
            assertThat(data.stocks()).isEqualTo(before);
        }
        var order = data.createOrder(ProductionOrderRequest.builder().targetStorageId(data.a.getId())
                .targetDate(com.erp.fixtures.NonSeriesTransferFixture.today().plusDays(1)).description(data.marker)
                .output(List.of(ProductionOrderOutputRequest.builder().resourceId(data.productId()).amount(BigDecimal.ONE).build())).build());
        rejected(order);
        assertThat(order.asString().toLowerCase(Locale.ROOT)).contains("несерійн");
        assertThat(data.stocks()).isEqualTo(before); assertThat(data.read()).isEqualTo(data.main);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-017")
    @Description("Каталог list та autocomplete з однаковим власним пошуком. Без фільтра видно обидва ресурси. "
            + "assetCategory=REGULAR залишає лише сировину, NON_SERIES_PRODUCT лише несерійний виріб, "
            + "два значення повертають обидва. Залишки після читання незмінні.")
    public void resourceKindFiltersSeparateNonSeriesAndRegularProducts() {
        prepare();
        var before = data.stocks();
        var resourceIds = List.of(data.raw.getId(), data.productId());
        for (var endpoint : List.of(ApiEndpointDefinition.RESOURCE_AUTOCOMPLETE, ApiEndpointDefinition.RESOURCE_GET_ALL)) {
            String searchKey = endpoint == ApiEndpointDefinition.RESOURCE_AUTOCOMPLETE ? "search" : "name";
            Map<String, Object> params = new LinkedHashMap<>(Map.of(searchKey, data.marker, "size", 100));
            assertResourceIds(endpoint, params, resourceIds);
            params.put("assetCategory", REGULAR_ASSET_CATEGORY);
            assertResourceIds(endpoint, params, List.of(data.raw.getId()));
            params.put("assetCategory", NON_SERIES_ASSET_CATEGORY);
            assertResourceIds(endpoint, params, List.of(data.productId()));
            params.put("assetCategory", List.of(REGULAR_ASSET_CATEGORY, NON_SERIES_ASSET_CATEGORY));
            assertResourceIds(endpoint, params, resourceIds);
        }
        assertThat(data.stocks()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-018")
    @Description("Дві партії одного NSP з usage raw2 та raw5 на одиницю. Передати main4 і sibling1 окремо. Viewer з raw фільтром показує8 і5, total13; ізоляція рецептів, stock batches/raw незмінні читанням.")
    public void resourceViewerScalesExactRecipesWithoutMixingSiblingBatches() {
        prepare();
        var sibling = data.create(data.existingRequest(2).toBuilder().resourceUsageList(List.of(
                NonSeriesProductionResourceUsageRequest.builder().resourceId(data.raw.getId()).amount(BigDecimal.valueOf(5)).build())).build(), UserRole.ADMIN);
        var first = data.transfer(4);
        var second = data.accept(data.sendTo(data.a.getId(), data.b.getId(), sibling, 1));
        assertViewerIngredient(first.getId(), data.raw.getId(), 8);
        assertViewerIngredient(second.getId(), data.raw.getId(), 5);
        var viewer = viewer(data.raw.getId());
        assertThat(viewer.getSums().stream().filter(s -> s.getResourceId().equals(data.raw.getId()))
                .mapToDouble(s -> s.getAmount().doubleValue()).sum()).isEqualTo(13);
        assertThat(data.stock(data.a.getId(), data.raw.getId())).isEqualTo(70);
        data.assertMainBatch(data.a.getId(), 6); data.assertMainBatch(data.b.getId(), 4);
        data.assertBatch(data.a.getId(), sibling.getProductBatchUuid(), sibling.getProductBatchName(), data.productId(), 1);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-019")
    @Description("Фактичний XLSX після передачі6: збережений продукт10 та raw total20 не зменшуються через рух. Новий контракт не має колонки Статус. Перевірка workbook cells, не лише HTTP.")
    public void productionExcelPreservesOriginalOutputAndUsageAfterMovement() throws Exception {
        prepare(); data.transfer(6);
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.NON_SERIES_PRODUCTION_EXPORT, UserRole.ADMIN,
                Map.of("storageIds", List.of(data.a.getId()), "productSearch", data.main.getProduct()));
        ok(response);
        Allure.addAttachment("NSP adjacent actual export", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(response.asByteArray()), ".xlsx");
        try (var workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook(new java.io.ByteArrayInputStream(response.asByteArray()))) {
            var sheet = workbook.getSheetAt(0); var formatter = new org.apache.poi.ss.usermodel.DataFormatter();
            Map<String,Integer> columns = new LinkedHashMap<>();
            for (var cell : sheet.getRow(0)) columns.put(formatter.formatCellValue(cell), cell.getColumnIndex());
            assertThat(columns).doesNotContainKey("Статус").containsKeys("Продукт", "Об'єм", "Використана сировина", "Кількість на од.", "Кількість");
            var row = sheet.getRow(1);
            assertThat(formatter.formatCellValue(row.getCell(columns.get("Продукт")))).isEqualTo(data.main.getProduct());
            assertThat(row.getCell(columns.get("Об'єм")).getNumericCellValue()).isEqualTo(10);
            assertThat(formatter.formatCellValue(row.getCell(columns.get("Використана сировина")))).isEqualTo(data.raw.getName());
            assertThat(row.getCell(columns.get("Кількість на од.")).getNumericCellValue()).isEqualTo(2);
            assertThat(row.getCell(columns.get("Кількість")).getNumericCellValue()).isEqualTo(20);
        }
        data.assertStock(4, 6);
    }

    @Test @TestCaseId("TC-NSP-ADJ-API-020")
    @Description("Динамічні RESOURCES A/B/C, owner лише цих локацій. Створений NSP автоматично доступний A; після приймання доступний B; контрольнаC не отримує ресурс. Перевірка scoped resource list і unchanged stock.")
    public void limitedResourceScopesGainOutputOnlyAtProducerAndReceiver() {
        data = new NonSeriesAdjacentFixture(testContext, apiExecutor); data.prepare(StorageAccessMode.RESOURCES);
        var actor = data.users.createBusinessActor(getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(data.a, data.b, data.c));
        apiExecutor.setSessionForRole(UserRole.SECONDARY_LOCATION_OWNER, actor.username(), actor.password()); ownerBound = true;
        assertScopedProduct(data.a.getId(), true); assertScopedProduct(data.b.getId(), false); assertScopedProduct(data.c.getId(), false);
        data.transfer(4);
        assertScopedProduct(data.a.getId(), true); assertScopedProduct(data.b.getId(), true); assertScopedProduct(data.c.getId(), false);
        data.assertStock(6, 4);
    }

    private void assertScopedProduct(long location, boolean expected) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_GET_ALL, UserRole.SECONDARY_LOCATION_OWNER,
                Map.of("storageId", location, "name", data.marker, "assetCategory", NON_SERIES_ASSET_CATEGORY)); ok(response);
        assertThat(response.jsonPath().getList("content.id", Long.class).contains(data.productId())).isEqualTo(expected);
    }

    private void assertResourceIds(ApiEndpointDefinition endpoint, Map<String,Object> params, List<Long> expected) {
        var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ADMIN, params); ok(response);
        assertThat(response.jsonPath().getList(endpoint == ApiEndpointDefinition.RESOURCE_AUTOCOMPLETE ? "id" : "content.id", Long.class))
                .as("%s з assetCategory=%s", endpoint, params.get("assetCategory"))
                .containsExactlyInAnyOrderElementsOf(expected);
    }

    private PagedResourceRelocationViewerResponse viewer(long resource) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET, UserRole.ADMIN,
                Map.of("resourceIds", List.of(resource), "senderIds", List.of(data.a.getId()),
                        "receiverIds", List.of(data.b.getId()), "size", 100));
        ok(response); return response.as(PagedResourceRelocationViewerResponse.class);
    }

    private void assertViewerIngredient(long relocation, long resource, double total) {
        assertThat(viewer(resource).getContent()).anySatisfy(row -> {
            assertThat(row.getRelocationId()).isEqualTo(relocation);
            assertThat(row.getIngredients()).anySatisfy(i -> {
                assertThat(i.getResourceId()).isEqualTo(resource); assertThat(i.getTotallyUsage()).isEqualByComparingTo(BigDecimal.valueOf(total));
            });
        });
    }

    private Response descriptionUpdate(NonSeriesProductionRequest body) {
        Allure.addAttachment("Description-only PUT payload", body.toString());
        var response = apiExecutor.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_PUT_UPDATE,
                UserRole.ADMIN, body, data.main.getId());
        Allure.addAttachment("Description-only PUT outcome", response.statusCode() + " " + response.asString());
        return response;
    }

    private void assertDescriptionEditAllowed(Long defectId, Long moveId) {
        var snapshot = Allure.step("GET виробництва після використання результату", () -> data.read());
        var stocks = data.stocks(); var batches = data.descriptionBatchSnapshot();
        var defect = defectId == null ? null : data.defect(defectId, data.a.getId());
        var move = moveId == null ? null : data.settledRelocation(moveId);
        String description = data.marker + " edited description «опис» <>&";
        var response = Allure.step("PUT зі snapshot, змінити тільки description", () ->
                descriptionUpdate(data.descriptionRequest(snapshot, description)));
        // Read dependent entities even when PUT fails; a failing status must not hide collateral changes.
        if (defectId != null) assertThat(data.defect(defectId, data.a.getId())).isEqualTo(defect);
        if (moveId != null) assertThat(data.settledRelocation(moveId)).isEqualTo(move);
        assertDescriptionState(snapshot, description, response, stocks, batches);
    }

    private void assertDescriptionState(NonSeriesProductionResponse snapshot, String description, Response response,
                                        Map<String, Double> stocks, Map<String, List<StorageItemBatchResponse>> batches) {
        var persisted = data.read(); var after = data.stocks(); var afterBatches = data.descriptionBatchSnapshot();
        Allure.addAttachment("Description-only persisted production", persisted.toString());
        Allure.addAttachment("Description-only stocks before/after", stocks + "\n" + after);
        Allure.addAttachment("Description-only batches before/after", batches + "\n" + afterBatches);
        assertSoftly(soft -> {
            soft.assertThat(after).isEqualTo(stocks);
            soft.assertThat(afterBatches).isEqualTo(batches);
            soft.assertThat(persisted).usingRecursiveComparison().ignoringFields("description").isEqualTo(snapshot);
            soft.assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
            soft.assertThat(persisted.getDescription()).as("Persisted description after GET").isEqualTo(description);
        });
    }

    private void assertDefect(long id, long location, double remaining, double written) {
        var record = data.defect(id, location);
        assertThat(record.getResourceNonSeries()).isTrue();
        assertThat(record.getResource().getId()).isEqualTo(data.productId());
        assertThat(record.getAmount()).isEqualByComparingTo(BigDecimal.valueOf(remaining));
        assertThat(record.getWriteOffAmount()).isEqualByComparingTo(BigDecimal.valueOf(written));
        assertThat(record.getDefectBatches()).singleElement().satisfies(b -> assertThat(b.getBatchUuid()).isEqualTo(data.main.getProductBatchUuid()));
    }

    private void assertInventoryConflict(long location, InventoryRequest stale, long process, double expected) {
        var before = data.stocks(); var history = data.history(location);
        var response = data.inventory.conductInventoryRaw(location, UserRole.ADMIN, stale);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(412);
        assertThat(response.jsonPath().getList("modifiedResourceIds", Long.class)).containsExactly(data.productId());
        var current = response.jsonPath().getList("snapshot", StorageItemResponse.class);
        assertThat(current).anySatisfy(row -> {
            assertThat(row.getResource().getId()).isEqualTo(data.productId());
            assertThat(row.getAmount()).isEqualTo(expected); assertThat(row.getVersion()).isNotNull();
        });
        assertThat(data.stocks()).isEqualTo(before);
        assertThat(data.history(location)).usingRecursiveFieldByFieldElementComparator().containsExactlyElementsOf(history);
        assertThat(data.inventory.requireInventoryProcess(process, UserRole.ADMIN).getState()).isEqualTo("OPEN");
    }

    private static void rejected(Response response) {
        assertThat(response.statusCode()).as(response.asString()).isIn(400, 409, 422);
    }

    private record Timed(Response response, long start, long end) {}
    @SafeVarargs
    private final List<Response> race(Supplier<Response>... actions) throws Exception {
        ok(apiExecutor.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN));
        ExecutorService pool = Executors.newFixedThreadPool(actions.length);
        CountDownLatch ready = new CountDownLatch(actions.length), start = new CountDownLatch(1);
        List<Future<Timed>> futures = new ArrayList<>();
        try {
            for (var action : actions) futures.add(pool.submit(() -> {
                ready.countDown(); if (!start.await(20, TimeUnit.SECONDS)) throw new IllegalStateException("Barrier timeout");
                long began = System.nanoTime(); var response = action.get(); return new Timed(response, began, System.nanoTime());
            }));
            assertThat(ready.await(20, TimeUnit.SECONDS)).isTrue(); start.countDown();
            List<Timed> results = new ArrayList<>(); for (var f : futures) results.add(f.get(90, TimeUnit.SECONDS));
            Allure.addAttachment("Adjacent concurrent intervals", results.stream()
                    .map(r -> r.start + ".." + r.end + ": HTTP " + r.response.statusCode()).toList().toString());
            assertThat(results.stream().mapToLong(Timed::start).max().orElseThrow())
                    .isLessThan(results.stream().mapToLong(Timed::end).min().orElseThrow());
            return results.stream().map(Timed::response).toList();
        } finally { start.countDown(); pool.shutdownNow(); pool.awaitTermination(30, TimeUnit.SECONDS); }
    }
}
