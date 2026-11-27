package com.erp.tests.functional.order;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.order.OrderDataFactory;
import com.erp.enums.BookingState;
import com.erp.enums.OrderState;
import com.erp.enums.RelocationState;
import com.erp.models.request.BookingRequest;
import com.erp.models.request.RelocationOutputRequest;
import com.erp.models.response.BookingResponse;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.OrderAvailabilityResponse;
import com.erp.models.response.OrderResponse;
import com.erp.models.response.SimpleEntityResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.MultiLocationStorageItemResponse;
import com.erp.models.response.StorageAmountResponse;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.RelocationStockAssertions;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.Test;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Orders")
@Feature("REQ-ORD Order booking and fulfillment")
public class OrderBookingApiTest extends OrderApiTestBase {

    @Override
    protected int requiredResourceCount() {
        return 3;
    }

    @Test(priority = 6)
    @TestCaseId("TC-WMS-007-026")
    @Story("Excel залишків показує бронь і дробові кількості за складами")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Для ресурсу з дробовими залишками на двох складах після бронювання "
            + "аркуш «По складах» показує загальний залишок, суму броні та залишок кожного складу числами.")
    public void inventoryExportShowsFractionalStockAndBookingByStorage() throws IOException {
        OrderResponse order = prepareManagedInProgress(1.25);
        resetGatheringOnHandKeepingOrders(7.5);
        inventoryFixture.resetResourceStock(requesterStorageId, resourceId, 2.5, MANAGER);
        BookingResponse booking = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, 1.25);
        assertThat(booking.getState()).isEqualTo(BookingState.ACTIVE);

        Response inventory = inventoryFixture.getMultiLocationInventory(
                MANAGER, gatheringStorageId + "," + requesterStorageId);
        assertThat(inventory.statusCode()).isEqualTo(200);
        List<MultiLocationStorageItemResponse> items = inventory.jsonPath()
                .getList("content", MultiLocationStorageItemResponse.class);
        MultiLocationStorageItemResponse item = items.stream()
                .filter(row -> row.getResource() != null && resourceId.equals(row.getResource().getId()))
                .findFirst().orElseThrow();
        StorageAmountResponse gathering = item.getLocations().stream()
                .filter(location -> gatheringStorageId.equals(location.getStorage().getId()))
                .findFirst().orElseThrow();
        StorageAmountResponse requester = item.getLocations().stream()
                .filter(location -> requesterStorageId.equals(location.getStorage().getId()))
                .findFirst().orElseThrow();
        assertThat(gathering.getAmount()).isEqualTo(7.5);
        assertThat(requester.getAmount()).isEqualTo(2.5);
        assertThat(gathering.getBookedAmount()).isEqualTo(1.25);
        assertThat(requester.getBookedAmount() == null ? 0.0 : requester.getBookedAmount()).isZero();

        Response export = inventoryFixture.exportRemaindersByLocations(
                MANAGER, List.of(gatheringStorageId, requesterStorageId),
                Map.of("searchTerm", resourceName));
        assertThat(export.statusCode()).isEqualTo(200);
        byte[] xlsx = export.asByteArray();
        assertThat(XlsxWorkbookReader.sheetNames(xlsx)).contains("Залишок", "По складах");
        try (XSSFWorkbook workbook = new XSSFWorkbook(new ByteArrayInputStream(xlsx))) {
            Sheet sheet = workbook.getSheet("По складах");
            DataFormatter formatter = new DataFormatter();
            Row header = sheet.getRow(0);
            List<String> headings = java.util.stream.IntStream.range(0, header.getLastCellNum())
                    .mapToObj(index -> formatter.formatCellValue(header.getCell(index)).trim())
                    .toList();
            List<Row> resourceRows = java.util.stream.IntStream.rangeClosed(1, sheet.getLastRowNum())
                    .mapToObj(sheet::getRow)
                    .filter(java.util.Objects::nonNull)
                    .filter(row -> resourceName.equals(formatter.formatCellValue(row.getCell(0))))
                    .toList();
            assertThat(resourceRows).hasSize(1);
            Row row = resourceRows.getFirst();
            assertNumericAmount(row.getCell(XlsxWorkbookReader.columnIndex(headings, "Залишок")), 10.0);
            assertNumericAmount(row.getCell(XlsxWorkbookReader.columnIndex(headings, "Заброньовано")), 1.25);
            assertNumericAmount(row.getCell(XlsxWorkbookReader.columnIndex(headings, gathering.getStorage().getName())), 7.5);
            assertNumericAmount(row.getCell(XlsxWorkbookReader.columnIndex(headings, requester.getStorage().getName())), 2.5);
        }
    }

    private static void assertNumericAmount(Cell cell, double expected) {
        assertThat(cell).isNotNull();
        assertThat(cell.getCellType()).isEqualTo(CellType.NUMERIC);
        assertThat(cell.getNumericCellValue()).isEqualTo(expected);
    }

    @Test(priority = 5)
    @TestCaseId("TC-ORD-090")
    @Story("Happy path fulfillment")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin POST /relocations/send + orderId: A рівно qty лінії. \
            Заявка Виконано вже на send; relocation CREATED; зі збору списано. \
            requester PUT /relocations/{id}/resolve FINISHED («Прийняти») — залишок на підрозділі.""")
    public void testHappyPathBookingAndShip() {
        double qty = DEFAULT_ORDER_QTY;
        Set<Long> tracked = trackedResource();

        OrderResponse order = prepareManagedInProgress();
        BookingResponse booking = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, qty);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState())
                .as("повне бронювання автоматично переводить замовлення у готовність")
                .isEqualTo(OrderState.READY_TO_DELIVER);
        orderFixture.setPrepared(MANAGER, order.getId(), booking.getId(), true);

        ProductionStockAssertions.StockSnapshot gatheringBefore = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ДО send");
        ProductionStockAssertions.StockSnapshot requesterBefore = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ДО send");

        RelocationResponse shipment = orderFixture.shipOrder(
                MANAGER, order.getId(), gatheringStorageId, requesterStorageId, resourceId, qty);

        assertThat(shipment.getOrderId()).isEqualTo(order.getId());
        assertThat(shipment.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);
        assertThat(orderFixture.getBookings(MANAGER, order.getId()))
                .anyMatch(b -> b.getState() == BookingState.FULFILLED);

        ProductionStockAssertions.StockSnapshot gatheringAfterSend = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ПІСЛЯ send");
        ProductionStockAssertions.StockSnapshot requesterAfterSend = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ send до Прийняти");
        RelocationStockAssertions.assertDebitedFromSender(
                gatheringBefore, gatheringAfterSend, gatheringStorageId, resourceId, qty, "send: збір");
        RelocationStockAssertions.assertUnchanged(
                requesterBefore, requesterAfterSend, requesterStorageId, resourceId,
                "send: на requester ще немає — чекаємо Прийняти");

        RelocationResponse received = relocationFixture.resolve(
                REQUESTER, shipment.getId(), requesterStorageId, RelocationState.FINISHED);
        assertThat(received.getState()).isEqualTo(RelocationState.FINISHED);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);

        ProductionStockAssertions.StockSnapshot requesterAfterReceive = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ Прийняти");
        RelocationStockAssertions.assertStockDelta(
                requesterBefore, requesterAfterReceive, requesterStorageId,
                Map.of(resourceId, qty),
                "Прийняти: зарахування на підрозділ");
    }

    @Test(priority = 10)
    @TestCaseId("TC-ORD-060")
    @Story("Gathering storage")
    @Severity(SeverityLevel.CRITICAL)
    public void testSetGatheringStorage() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);
        order = orderFixture.takeToWork(MANAGER, order.getId(), requesterStorageId);
        Long gatheringId = orderFixture.resolveGatheringStorageId(MANAGER, order.getId(), requesterStorageId);
        relocationFixture.ensureStock(gatheringId, resourceId, DEFAULT_SEED_STOCK);

        OrderResponse withGathering = orderFixture.setGathering(
                MANAGER, order.getId(), requesterStorageId, gatheringId);

        assertThat(withGathering.getGatheringStorage()).isNotNull();
        assertThat(withGathering.getGatheringStorage().getId()).isEqualTo(gatheringId);
        gatheringStorageId = gatheringId;
    }

    @Test(priority = 10)
    @TestCaseId("TC-ORD-061")
    @Story("Gathering candidates")
    @Description("Candidates: активні STORAGE/PRODUCTION, без requester.")
    public void testGatheringCandidatesExcludeRequester() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);
        order = orderFixture.takeToWork(MANAGER, order.getId(), requesterStorageId);
        List<SimpleEntityResponse> candidates = orderFixture.getGatheringLocations(
                MANAGER, order.getId(), requesterStorageId);
        assertThat(candidates).isNotEmpty();
        assertThat(candidates.stream().map(SimpleEntityResponse::getId))
                .doesNotContain(requesterStorageId);
    }

    @Test(priority = 11)
    @TestCaseId("TC-ORD-062")
    @Story("Gathering coverage")
    @Description("Coverage availability math: locations мають amount для лінії заявки.")
    public void testGatheringCoverageAvailabilityMath() {
        OrderResponse order = prepareManagedInProgress();
        List<OrderAvailabilityResponse> availability = orderFixture.getAvailability(
                MANAGER, order.getId(), requesterStorageId);
        OrderAvailabilityResponse line = availability.stream()
                .filter(a -> resourceId.equals(a.getResourceId()))
                .findFirst()
                .orElseThrow();
        assertThat(line.getLocations()).isNotEmpty();
        assertThat(line.getLocations())
                .anyMatch(loc -> loc.getAmount() != null && loc.getAmount().doubleValue() > 0);
    }

    @Test(priority = 12)
    @TestCaseId("TC-ORD-065")
    @Story("Gathering validation")
    @Description("sameAsRequester / non-capable gathering → 400.")
    public void testSetGatheringSameAsRequesterReturns400() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);
        order = orderFixture.takeToWork(MANAGER, order.getId(), requesterStorageId);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_GATHERING_STORAGE,
                MANAGER,
                OrderDataFactory.buildGatheringStorageRequest(requesterStorageId),
                order.getId(),
                requesterStorageId);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test(priority = 11)
    @TestCaseId("TC-ORD-063")
    @Story("Gathering storage")
    @Severity(SeverityLevel.CRITICAL)
    public void testChangeGatheringBlockedWithActiveBooking() {
        StorageFixture storageFixture = new StorageFixture(testContext, apiExecutor);
        Long rootId = ConfigProvider.getOrderAvailabilityRootStorageId();
        if (rootId <= 0) {
            rootId = gatheringStorageId;
        }
        StorageResponse alternateGathering = storageFixture.createOrderHubStorage(rootId, "ord-gath-block-");

        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_GATHERING_STORAGE,
                MANAGER,
                OrderDataFactory.buildGatheringStorageRequest(alternateGathering.getId()),
                order.getId(),
                requesterStorageId);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test(priority = 12)
    @TestCaseId("TC-ORD-064")
    @Story("Gathering storage")
    public void testChangeGatheringAllowedAfterRelease() {
        StorageFixture storageFixture = new StorageFixture(testContext, apiExecutor);
        Long rootId = ConfigProvider.getOrderAvailabilityRootStorageId();
        if (rootId <= 0) {
            rootId = gatheringStorageId;
        }
        StorageResponse alternateGathering = storageFixture.createOrderHubStorage(rootId, "ord-gath-change-");
        relocationFixture.ensureStock(alternateGathering.getId(), resourceId, DEFAULT_SEED_STOCK);

        OrderResponse order = prepareManagedInProgress();
        BookingResponse booking = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        orderFixture.releaseBooking(MANAGER, order.getId(), booking.getId(), requesterStorageId);

        OrderResponse updated = orderFixture.setGathering(
                MANAGER, order.getId(), requesterStorageId, alternateGathering.getId());
        assertThat(updated.getGatheringStorage()).isNotNull();
        assertThat(updated.getGatheringStorage().getId()).isEqualTo(alternateGathering.getId());
    }

    @Test(priority = 20)
    @TestCaseId("TC-ORD-070")
    @Story("Book resource")
    @Severity(SeverityLevel.CRITICAL)
    public void testBookResourceActive() {
        OrderResponse order = prepareManagedInProgress();

        BookingResponse booking = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        assertThat(booking.getId()).isNotNull();
        assertThat(booking.getState()).isEqualTo(BookingState.ACTIVE);
        assertThat(booking.getAmount()).isEqualByComparingTo(BigDecimal.valueOf(DEFAULT_ORDER_QTY));
    }

    @Test(priority = 21)
    @TestCaseId("TC-ORD-071")
    @Story("Book resource")
    public void testMergeBookTwiceIntoOneHold() {
        OrderResponse order = prepareManagedInProgress();

        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, 2.0);
        BookingResponse merged = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, 3.0);

        assertThat(merged.getAmount()).isEqualByComparingTo(BigDecimal.valueOf(DEFAULT_ORDER_QTY));
        List<BookingResponse> bookings = orderFixture.getBookings(MANAGER, order.getId());
        assertThat(bookings.stream().filter(b -> b.getState() == BookingState.ACTIVE)).hasSize(1);
    }

    @Test(priority = 22)
    @TestCaseId("TC-ORD-072")
    @Story("Book validation")
    @Severity(SeverityLevel.CRITICAL)
    public void testBookInsufficientStockReturns400() {
        OrderResponse order = prepareManagedInProgress();
        resetGatheringOnHandKeepingOrders(3.0);

        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_POST_BOOKING,
                MANAGER,
                OrderDataFactory.buildBookingRequest(resourceId, DEFAULT_ORDER_QTY),
                order.getId(),
                requesterStorageId);
        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(response.body().asString()).containsAnyOf("вільного залишку", "Недостатньо");
    }

    @Test(priority = 23)
    @TestCaseId("TC-ORD-073")
    @Story("Book validation")
    public void testBookExceedsLineQuantityReturns400() {
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, 4.0);

        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_POST_BOOKING,
                MANAGER,
                OrderDataFactory.buildBookingRequest(resourceId, 4.0),
                order.getId(),
                requesterStorageId);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test(priority = 24)
    @TestCaseId("TC-ORD-074")
    @Story("Book validation")
    public void testBookWithoutGatheringReturns400() {
        OrderResponse order = orderFixture.createOrder(REQUESTER);
        order = orderFixture.takeToWork(MANAGER, order.getId(), requesterStorageId);

        BookingRequest request = OrderDataFactory.buildBookingRequest(resourceId, DEFAULT_ORDER_QTY);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_POST_BOOKING,
                MANAGER,
                request,
                order.getId(),
                requesterStorageId);
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test(priority = 25)
    @TestCaseId("TC-ORD-075")
    @Story("Release booking")
    @Severity(SeverityLevel.CRITICAL)
    public void testReleaseThenBookAgain() {
        OrderResponse order = prepareManagedInProgress();
        BookingResponse first = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        orderFixture.releaseBooking(MANAGER, order.getId(), first.getId(), requesterStorageId);

        BookingResponse second = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, 4.0);
        assertThat(second.getState()).isEqualTo(BookingState.ACTIVE);

        List<BookingResponse> bookings = orderFixture.getBookings(MANAGER, order.getId());
        assertThat(bookings.stream().filter(b -> b.getState() == BookingState.RELEASED)).hasSize(1);
        assertThat(bookings.stream().filter(b -> b.getState() == BookingState.ACTIVE)).hasSize(1);
    }

    @Test(priority = 30)
    @TestCaseId("TC-ORD-080")
    @Story("Prepared flag")
    @Severity(SeverityLevel.CRITICAL)
    public void testSetPreparedOnBooking() {
        OrderResponse order = prepareManagedInProgress();
        BookingResponse booking = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        BookingResponse prepared = orderFixture.setPrepared(
                MANAGER, order.getId(), booking.getId(), true);

        assertThat(prepared.isPrepared()).isTrue();
        assertThat(prepared.getPreparedAt()).isNotNull();
    }

    @Test(priority = 31)
    @TestCaseId("TC-ORD-081")
    @Story("Prepared flag")
    public void testSetAllPrepared() {
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        List<BookingResponse> prepared = orderFixture.setAllPrepared(MANAGER, order.getId(), true);

        assertThat(prepared).isNotEmpty();
        assertThat(prepared).allMatch(BookingResponse::isPrepared);
    }

    @Test(priority = 32)
    @TestCaseId("TC-ORD-082")
    @Story("Prepared flag")
    @Description("Prepare на RELEASED броні → 400.")
    public void testPrepareReleasedBookingReturns400() {
        OrderResponse order = prepareManagedInProgress();
        BookingResponse booking = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        orderFixture.releaseBooking(MANAGER, order.getId(), booking.getId(), requesterStorageId);
        Response response = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_PUT_BOOKING_PREPARED,
                MANAGER,
                OrderDataFactory.buildPreparedRequest(true),
                order.getId(),
                booking.getId());
        assertThat(response.statusCode()).isEqualTo(400);
    }

    @Test(priority = 33)
    @TestCaseId("TC-ORD-083")
    @Story("Prepared RBAC")
    @Description("Prepare дозволений з update на gathering (без manage на requester).")
    public void testGathererCanPrepareWithoutManage() {
        OrderResponse order = prepareManagedInProgress();
        BookingResponse booking = orderFixture.book(
                MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        BookingResponse prepared = orderFixture.setPrepared(
                GATHERER, order.getId(), booking.getId(), true);
        assertThat(prepared.isPrepared()).isTrue();
    }

    @Test(priority = 32)
    @TestCaseId("TC-ORD-084")
    @Story("Ship without prepared")
    public void testShipWithoutPreparedAllowed() {
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState())
                .isEqualTo(OrderState.READY_TO_DELIVER);

        RelocationResponse shipment = orderFixture.shipOrder(
                MANAGER, order.getId(), gatheringStorageId, requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        assertThat(shipment.getOrderId()).isEqualTo(order.getId());
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);
    }

    @Test(priority = 40)
    @TestCaseId("TC-ORD-091")
    @Story("Relocation link")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin POST /relocations/send + orderId: у відповіді relocation.orderId = id заявки. \
            UI-бейдж «Створено на основі замовлення №N» — OrderBookingUiTest.""")
    public void testShipSetsRelocationOrderId() {
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        RelocationResponse shipment = orderFixture.shipOrder(
                MANAGER, order.getId(), gatheringStorageId, requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        assertThat(shipment.getOrderId()).isEqualTo(order.getId());
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);
    }

    @Test(priority = 41)
    @TestCaseId("TC-ORD-093")
    @Story("Partial order shipment")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Заявка A=5, заброньовано лише A=2. До ручного «Готово до доставки» send → 400. \
            Після PUT /ready-to-deliver комірник може відправити A=2: заявка DONE, \
            бронь FULFILLED, зі збору списано 2; на отримувачі до «Прийняти» без змін.""")
    public void testPartialShipmentAllowedOnlyAfterReadyToDeliver() {
        double partialQty = 2.0;
        Set<Long> tracked = trackedResource();
        if (sharedResources != null && sharedResources.size() >= 2) {
            tracked = Set.of(resourceId, secondResourceId());
        }

        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, partialQty);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState())
                .isEqualTo(OrderState.IN_PROGRESS);

        ProductionStockAssertions.StockSnapshot gatheringBefore = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ДО partial send");
        ProductionStockAssertions.StockSnapshot requesterBefore = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ДО partial send");

        RelocationOutputRequest partialSend = OrderDataFactory.buildShipRequest(
                order.getId(), gatheringStorageId, requesterStorageId, resourceId, partialQty);
        Response notReady = apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_POST_SEND, MANAGER, partialSend);
        assertThat(notReady.statusCode()).isEqualTo(400);
        assertThat(notReady.body().asString()).contains("готов");

        OrderResponse ready = orderFixture.markReadyToDeliver(
                MANAGER, order.getId(), requesterStorageId);
        assertThat(ready.getState()).isEqualTo(OrderState.READY_TO_DELIVER);

        Response response = apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_POST_SEND, MANAGER, partialSend);
        assertThat(response.statusCode()).as("body=%s", response.body().asString()).isEqualTo(200);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);
        assertThat(orderFixture.getBookings(MANAGER, order.getId()))
                .anyMatch(booking -> booking.getState() == BookingState.FULFILLED);

        ProductionStockAssertions.StockSnapshot gatheringAfter = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ПІСЛЯ partial send");
        ProductionStockAssertions.StockSnapshot requesterAfter = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ partial send");
        Map<Long, Double> gatheringDelta = new LinkedHashMap<>();
        gatheringDelta.put(resourceId, -partialQty);
        Map<Long, Double> requesterDelta = new LinkedHashMap<>();
        requesterDelta.put(resourceId, 0.0);
        if (tracked.size() > 1) {
            gatheringDelta.put(secondResourceId(), 0.0);
            requesterDelta.put(secondResourceId(), 0.0);
        }
        RelocationStockAssertions.assertStockDelta(
                gatheringBefore, gatheringAfter, gatheringStorageId, gatheringDelta,
                "partial send: списання фактично відправленої кількості");
        RelocationStockAssertions.assertStockDelta(
                requesterBefore, requesterAfter, requesterStorageId, requesterDelta,
                "partial send: на requester ще немає — чекаємо Прийняти");
    }

    @Test(priority = 42)
    @TestCaseId("TC-ORD-094")
    @Story("Ship validation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin POST /relocations/send + orderId з підставленими локаціями. \
            UI на видачі за заявкою блокує from/to; цей тест б’є API: \
            з requester на requester і з gatherer на gatherer. Очікування: 400 з текстами \
            «локації збору» / «локації-замовнику», заявка «Готово до доставки», бронь ACTIVE, \
            залишки на зборі й на requester без змін.""")
    public void testShipWrongSenderOrRecipientReturns400() {
        Set<Long> tracked = trackedResource();
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        ProductionStockAssertions.StockSnapshot gatheringBefore = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ДО wrong from/to");
        ProductionStockAssertions.StockSnapshot requesterBefore = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ДО wrong from/to");

        RelocationOutputRequest wrongSender = OrderDataFactory.buildShipRequest(
                order.getId(), requesterStorageId, requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        Response wrongSenderResponse = apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_POST_SEND, MANAGER, wrongSender);
        assertThat(wrongSenderResponse.statusCode()).isEqualTo(400);
        assertThat(wrongSenderResponse.body().asString()).contains("локації збору");
        assertOrderStillOpenWithActiveBooking(order.getId());

        RelocationOutputRequest wrongRecipient = RelocationOutputRequest.builder()
                .orderId(order.getId())
                .senderId(gatheringStorageId)
                .recipientId(gatheringStorageId)
                .description("wrong-recipient")
                .date(java.time.LocalDate.now())
                .items(List.of(com.erp.models.request.ResourceUsageRequest.builder()
                        .resourceId(resourceId)
                        .amount(BigDecimal.valueOf(DEFAULT_ORDER_QTY))
                        .build()))
                .sendingPersonName("Sender")
                .sendingPersonRank("Rank")
                .receivingPersonName("Receiver")
                .receivingPersonRank("Rank")
                .build();
        Response wrongRecipientResponse = apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_POST_SEND, MANAGER, wrongRecipient);
        assertThat(wrongRecipientResponse.statusCode()).isEqualTo(400);
        assertThat(wrongRecipientResponse.body().asString()).contains("локації-замовнику");
        assertOrderStillOpenWithActiveBooking(order.getId());

        ProductionStockAssertions.StockSnapshot gatheringAfter = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ПІСЛЯ wrong from/to");
        ProductionStockAssertions.StockSnapshot requesterAfter = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ wrong from/to");
        RelocationStockAssertions.assertUnchanged(
                gatheringBefore, gatheringAfter, gatheringStorageId, resourceId,
                "wrong from/to: збір без змін");
        RelocationStockAssertions.assertUnchanged(
                requesterBefore, requesterAfter, requesterStorageId, resourceId,
                "wrong from/to: requester без змін");
    }

    @Test(priority = 43)
    @TestCaseId("TC-ORD-092")
    @Story("Ship overship and extra resources")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin POST /relocations/send + orderId: A більше qty лінії + extra B. \
            Заявка Виконано вже на send; relocation CREATED; зі збору списано. \
            requester PUT /relocations/{id}/resolve FINISHED («Прийняти» на /relocations) — \
            залишок з’являється на підрозділі. Сусідній C без дельти.""")
    public void testShipOvershipAndExtraResourceAllowed() {
        if (sharedResources == null || sharedResources.size() < 3) {
            throw new SkipException(
                    "Need ≥3 resources in requester UNIT grant; have "
                            + (sharedResources == null ? 0 : sharedResources.size()));
        }
        Long extraResourceId = secondResourceId();
        Long siblingResourceId = sharedResources.get(2).getId();
        double overshipQty = DEFAULT_ORDER_QTY + 3.0;
        double extraQty = 2.0;
        Set<Long> tracked = Set.of(resourceId, extraResourceId, siblingResourceId);

        relocationFixture.ensureStock(gatheringStorageId, extraResourceId, DEFAULT_SEED_STOCK);
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        ProductionStockAssertions.StockSnapshot gatheringBefore = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ДО send");
        ProductionStockAssertions.StockSnapshot requesterBefore = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ДО send");

        Map<Long, Double> shipItems = new LinkedHashMap<>();
        shipItems.put(resourceId, overshipQty);
        shipItems.put(extraResourceId, extraQty);
        RelocationOutputRequest request = OrderDataFactory.buildShipMultiItemRequest(
                order.getId(), gatheringStorageId, requesterStorageId, shipItems);
        Response response = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, MANAGER, request);
        assertThat(response.statusCode()).isEqualTo(200);

        RelocationResponse shipment = response.as(RelocationResponse.class);
        assertThat(shipment.getOrderId()).isEqualTo(order.getId());
        assertThat(shipment.getState()).isEqualTo(RelocationState.CREATED);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);
        assertThat(orderFixture.getBookings(MANAGER, order.getId()))
                .anyMatch(booking -> booking.getState() == BookingState.FULFILLED);

        ProductionStockAssertions.StockSnapshot gatheringAfterSend = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ПІСЛЯ send");
        ProductionStockAssertions.StockSnapshot requesterAfterSend = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ send до Прийняти");
        RelocationStockAssertions.assertStockDelta(
                gatheringBefore, gatheringAfterSend, gatheringStorageId,
                Map.of(resourceId, -overshipQty, extraResourceId, -extraQty, siblingResourceId, 0.0),
                "send: списання зі збору");
        RelocationStockAssertions.assertStockDelta(
                requesterBefore, requesterAfterSend, requesterStorageId,
                Map.of(resourceId, 0.0, extraResourceId, 0.0, siblingResourceId, 0.0),
                "send: на requester ще немає — чекаємо Прийняти");

        RelocationResponse received = relocationFixture.resolve(
                REQUESTER, shipment.getId(), requesterStorageId, RelocationState.FINISHED);
        assertThat(received.getState()).isEqualTo(RelocationState.FINISHED);
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);

        ProductionStockAssertions.StockSnapshot requesterAfterReceive = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ Прийняти");
        RelocationStockAssertions.assertStockDelta(
                requesterBefore, requesterAfterReceive, requesterStorageId,
                Map.of(resourceId, overshipQty, extraResourceId, extraQty, siblingResourceId, 0.0),
                "Прийняти: зарахування на підрозділ");
    }

    @Test(priority = 44)
    @TestCaseId("TC-ORD-095")
    @Story("Ship rollback")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Admin POST /relocations/send + orderId: A покриває заявку + extra B без залишку на зборі. \
            UI B без стоку в списку немає; цей тест б’є API без batches. \
            fulfill() встигає DONE, apply() падає, транзакція відкочує. \
            Очікування: 400, заявка «Готово до доставки», бронь ACTIVE, збір і requester без змін.""")
    public void testShipFailsAfterFulfillLeavesOrderOpen() {
        if (sharedResources == null || sharedResources.size() < 2) {
            throw new SkipException(
                    "Need ≥2 resources in requester UNIT grant; have "
                            + (sharedResources == null ? 0 : sharedResources.size()));
        }
        Long extraResourceId = secondResourceId();
        Set<Long> tracked = Set.of(resourceId, extraResourceId);

        inventoryFixture.removeResourceFromStorage(gatheringStorageId, extraResourceId, MANAGER);
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        ProductionStockAssertions.StockSnapshot gatheringBefore = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ДО failed ship");
        ProductionStockAssertions.StockSnapshot requesterBefore = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ДО failed ship");

        Map<Long, Double> shipItems = new LinkedHashMap<>();
        shipItems.put(resourceId, DEFAULT_ORDER_QTY);
        shipItems.put(extraResourceId, 1.0);
        RelocationOutputRequest request = OrderDataFactory.buildShipMultiItemRequest(
                order.getId(), gatheringStorageId, requesterStorageId, shipItems);
        Response response = apiExecutor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND, MANAGER, request);
        assertThat(response.statusCode()).isEqualTo(400);
        assertOrderStillOpenWithActiveBooking(order.getId());

        ProductionStockAssertions.StockSnapshot gatheringAfter = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ПІСЛЯ failed ship");
        ProductionStockAssertions.StockSnapshot requesterAfter = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ failed ship");
        RelocationStockAssertions.assertUnchanged(
                gatheringBefore, gatheringAfter, gatheringStorageId, resourceId,
                "rollback: замовлений ресурс на зборі");
        RelocationStockAssertions.assertUnchanged(
                gatheringBefore, gatheringAfter, gatheringStorageId, extraResourceId,
                "rollback: зайвий ресурс на зборі");
        RelocationStockAssertions.assertUnchanged(
                requesterBefore, requesterAfter, requesterStorageId, resourceId,
                "rollback: requester A без змін");
        RelocationStockAssertions.assertUnchanged(
                requesterBefore, requesterAfter, requesterStorageId, extraResourceId,
                "rollback: requester B без змін");
    }

    @Test(priority = 45)
    @TestCaseId("TC-ORD-096")
    @Story("Fulfill RBAC")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            alkatras GET заявки requester → 403/404. requester POST send+orderId без relocation::create \
            на локації збору → 403: \
            заявка «Готово до доставки», бронь ACTIVE, збір і requester без дельти. \
            Admin send → Виконано, relocation.orderId проставлений.""")
    public void testFulfillDeniedForUnitOwnerAllowedForAdmin() {
        Set<Long> tracked = trackedResource();
        OrderResponse order = prepareManagedInProgress();
        orderFixture.book(MANAGER, order.getId(), requesterStorageId, resourceId, DEFAULT_ORDER_QTY);

        Response outsiderGet = apiExecutor.execute(
                ApiEndpointDefinition.ORDER_GET_BY_ID, OUTSIDER, null, order.getId());
        assertThat(outsiderGet.statusCode()).isIn(403, 404);

        ProductionStockAssertions.StockSnapshot gatheringBefore = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ДО requester ship");
        ProductionStockAssertions.StockSnapshot requesterBefore = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ДО requester ship");

        RelocationOutputRequest ship = OrderDataFactory.buildShipRequest(
                order.getId(), gatheringStorageId, requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        Response unitOwnerDenied = apiExecutor.execute(
                ApiEndpointDefinition.RELOCATION_POST_SEND, REQUESTER, ship);
        assertThat(unitOwnerDenied.statusCode()).isEqualTo(403);
        assertOrderStillOpenWithActiveBooking(order.getId());

        ProductionStockAssertions.StockSnapshot afterDeniedGathering = RelocationStockAssertions.capture(
                apiExecutor, gatheringStorageId, MANAGER, tracked, "gathering ПІСЛЯ requester 403");
        ProductionStockAssertions.StockSnapshot afterDeniedRequester = RelocationStockAssertions.capture(
                apiExecutor, requesterStorageId, MANAGER, tracked, "requester ПІСЛЯ requester 403");
        RelocationStockAssertions.assertUnchanged(
                gatheringBefore, afterDeniedGathering, gatheringStorageId, resourceId,
                "requester без manage не списав збір");
        RelocationStockAssertions.assertUnchanged(
                requesterBefore, afterDeniedRequester, requesterStorageId, resourceId,
                "requester без manage не зарахував собі");

        RelocationResponse shipment = orderFixture.shipOrder(
                MANAGER, order.getId(), gatheringStorageId, requesterStorageId, resourceId, DEFAULT_ORDER_QTY);
        assertThat(shipment.getOrderId()).isEqualTo(order.getId());
        assertThat(orderFixture.getById(REQUESTER, order.getId()).getState()).isEqualTo(OrderState.DONE);
    }

    private void assertOrderStillOpenWithActiveBooking(Long orderId) {
        assertThat(orderFixture.getById(REQUESTER, orderId).getState())
                .isEqualTo(OrderState.READY_TO_DELIVER);
        assertThat(orderFixture.getBookings(MANAGER, orderId))
                .anyMatch(booking -> booking.getState() == BookingState.ACTIVE);
        assertThat(orderFixture.getBookings(MANAGER, orderId))
                .noneMatch(booking -> booking.getState() == BookingState.FULFILLED);
    }
}
