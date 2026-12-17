package org.pm.tk.controller.supplierinvoice;

import org.pm.tk.entity.EquipmentProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pm.tk.dto.request.EquipmentCreateRequest;
import org.pm.tk.dto.request.EquipmentRequest;
import org.pm.tk.dto.request.RelocationInputRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceAttention;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineItemRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceMatchRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceOperation;
import org.pm.tk.dto.supplierinvoice.SupplierInvoicePositionsRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceResponse;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceSuggestionBasis;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceSuggestionRequest;
import org.pm.tk.entity.EquipmentCategory;
import org.pm.tk.entity.EquipmentModel;
import org.pm.tk.entity.Storage;
import org.pm.tk.entity.resource.Resource;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceAction;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;
import org.pm.tk.testing.IntegrationTest;
import org.pm.tk.testing.api.EquipmentApi;
import org.pm.tk.testing.api.RelocationsApi;
import org.pm.tk.testing.api.SupplierInvoicesApi;
import org.pm.tk.testing.fixture.Equipments;
import org.pm.tk.testing.fixture.Resources;
import org.pm.tk.testing.fixture.Storages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.pm.tk.testing.fixture.Relocations.line;
import static org.pm.tk.testing.fixture.Relocations.newBatch;
import static org.pm.tk.testing.fixture.SupplierInvoices.equipmentLine;
import static org.pm.tk.testing.fixture.SupplierInvoices.invoice;
import static org.pm.tk.testing.fixture.SupplierInvoices.resourceLine;
import static org.pm.tk.testing.fixture.SupplierInvoices.unknownLine;
import static org.pm.tk.testing.fixture.SupplierInvoices.withSerials;
import static org.pm.tk.utils.DateTimeUtil.todayInDefaultZone;

@IntegrationTest
class SupplierInvoiceFlowIT {

    @Autowired
    SupplierInvoicesApi invoicesApi;
    @Autowired
    RelocationsApi relocationsApi;
    @Autowired
    EquipmentApi equipmentApi;
    @Autowired
    Storages storages;
    @Autowired
    Resources resources;
    @Autowired
    Equipments equipments;

    private Storage supplier;
    private Storage service;
    private Storage warehouse;
    private Resource cable;
    private EquipmentCategory tools;
    private EquipmentModel analyzer;

    @BeforeEach
    void setUp() {
        supplier = storages.newSupplier();
        service = storages.newService();
        warehouse = storages.newWarehouse();
        cable = resources.newResource();
        tools = equipments.newCategory();
        analyzer = equipments.newModel("Аналізатор X1203 " + System.nanoTime());
    }

    @Test
    void unidentifiedLineKeepsItsDocumentNameUntilIdentified() {
        SupplierInvoiceResponse invoice = entered("НП-1047", unknownLine("Кабель живлення ПВС", "10"));
        SupplierInvoiceResponse.Line line = invoice.lines().getFirst();
        assertThat(line.kind()).isEqualTo(SupplierInvoiceLineKind.UNKNOWN);
        assertThat(line.itemName()).isEqualTo("Кабель живлення ПВС");
        assertThat(invoice.review().attention()).extracting(SupplierInvoiceResponse.Attention::kind)
                .containsExactly(SupplierInvoiceAttention.NEEDS_IDENTIFICATION);
        assertThat(invoicesApi.list(uri -> uri.queryParam("search", "НП-1047")).content())
                .singleElement()
                .satisfies(item -> assertThat(item.attention()).isEqualTo(SupplierInvoiceAttention.NEEDS_IDENTIFICATION));

        SupplierInvoiceResponse identified = invoicesApi.identify(invoice.id(), line.id(),
                new SupplierInvoiceLineItemRequest(SupplierInvoiceLineKind.RESOURCE, cable.getId(), null));

        assertThat(identified.lines().getFirst().kind()).isEqualTo(SupplierInvoiceLineKind.RESOURCE);
        assertThat(identified.lines().getFirst().accResourceId()).isEqualTo("Кабель живлення ПВС");
        assertThat(invoicesApi.history(invoice.id())).first()
                .satisfies(event -> assertThat(event.action()).isEqualTo(SupplierInvoiceAction.LINE_ITEM_CHANGED));
    }

    @Test
    void lineIdentifiedAsAResourceDropsItsSerialNumbers() {
        SupplierInvoiceResponse invoice = entered("НП-1048", withSerials(unknownLine("Кабель живлення ПВС", "2"), "K-1"));
        Long lineId = invoice.lines().getFirst().id();

        SupplierInvoiceResponse identified = invoicesApi.identify(invoice.id(), lineId,
                new SupplierInvoiceLineItemRequest(SupplierInvoiceLineKind.RESOURCE, cable.getId(), null));

        assertThat(identified.lines().getFirst().units()).isEmpty();
    }

    @Test
    void unidentifiedLineNeedsTheNameFromTheDocument() {
        assertThat(invoicesApi.tryCreate(invoice(supplier, "НП-1", service, unknownLine(" ", "1")).build())
                .expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Для невідомої позиції вкажіть назву за документом");
    }

    @Test
    void changingTheItemOfALineDropsItsMatches() {
        Long receipt = receive("10");
        SupplierInvoiceResponse invoice = entered("НП-2", resourceLine(cable, "10"));
        Long lineId = invoice.lines().getFirst().id();
        var candidate = invoicesApi.candidates(invoice.id(), lineId).getFirst();
        invoicesApi.match(invoice.id(), lineId, new SupplierInvoiceMatchRequest.Entry(receipt, candidate.batchId(),
                null, new BigDecimal("10")));

        SupplierInvoiceResponse back = invoicesApi.identify(invoice.id(), lineId,
                new SupplierInvoiceLineItemRequest(SupplierInvoiceLineKind.UNKNOWN, null, null));

        assertThat(back.lines().getFirst().kind()).isEqualTo(SupplierInvoiceLineKind.UNKNOWN);
        assertThat(back.lines().getFirst().matched()).isEqualByComparingTo("0");
        assertThat(back.lines().getFirst().accResourceId()).isEqualTo(cable.getName());
    }

    @Test
    void invoiceEnteredFromAReceiptIsMatchedAndClosedAtOnce() {
        Long receipt = receive("10");

        SupplierInvoiceResponse invoice = fromReceipt(receipt, "ЕКС-1", resourceLine(cable, "10"));

        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        assertThat(invoice.lines().getFirst().matched()).isEqualByComparingTo("10");
        assertThat(invoice.sourceReceipt().relocationId()).isEqualTo(receipt);
        assertThat(invoicesApi.history(invoice.id())).first().satisfies(event -> {
            assertThat(event.action()).isEqualTo(SupplierInvoiceAction.CLOSED);
            assertThat(event.details()).containsEntry("auto", true);
        });
    }

    @Test
    void invoiceForMoreThanTheReceiptStaysEnteredWithTheRestToMatch() {
        Long receipt = receive("12");

        SupplierInvoiceResponse invoice = fromReceipt(receipt, "ЕКС-2", resourceLine(cable, "15"));

        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.ENTERED);
        assertThat(invoice.lines().getFirst().matched()).isEqualByComparingTo("12");
        assertThat(invoice.review().attention()).extracting(SupplierInvoiceResponse.Attention::kind)
                .containsExactly(SupplierInvoiceAttention.AWAITING_GOODS);
    }

    @Test
    void accountingNamesThatDifferAreLeftForTheUser() {
        Long receipt = relocationsApi.receive(RelocationInputRequest.builder()
                .items(List.of(line(cable, "5", newBatch(null, "5").toBuilder().accResourceId("Кабель ПВС 3х2.5").build())))
                .senderId(supplier.getId())
                .recipientId(warehouse.getId())
                .date(todayInDefaultZone())
                .build()).getId();

        SupplierInvoiceResponse invoice = fromReceipt(receipt, "ЕКС-3",
                resourceLine(cable, "5").toBuilder().accResourceId("Кабель ШВВП").build());

        assertThat(invoice.lines().getFirst().matched()).isEqualByComparingTo("0");
        assertThat(invoice.review().attention()).extracting(SupplierInvoiceResponse.Attention::kind)
                .containsExactly(SupplierInvoiceAttention.AWAITING_MATCH);
    }

    @Test
    void receiptNumberBlocksAnInvoiceOfAnyDate() {
        invoicesApi.create(invoice(supplier, "ЕКС-4", service, resourceLine(cable, "1"))
                .documentDate(todayInDefaultZone().minusDays(3)).build());
        Long receipt = receive("1");

        assertThat(invoicesApi.tryCreate(invoice(supplier, " екс-4 ", service, resourceLine(cable, "1"))
                        .sourceRelocationId(receipt).enter(true).build(), 0)
                .expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Накладна з цим номером і постачальником уже існує: ЕКС-4");
        assertThat(invoicesApi.duplicateAnyDate(supplier.getId(), "екс-4").invoices()).singleElement()
                .satisfies(found -> assertThat(found.documentDate()).isEqualTo(todayInDefaultZone().minusDays(3)));
    }

    @Test
    void serialNumbersOnTheLinePickTheirUnitsOnly() {
        receiveUnits("SN-1", "SN-2");
        Long receipt = invoicesApi.suggestions(new SupplierInvoiceSuggestionRequest(supplier.getId(), List.of(
                new SupplierInvoiceSuggestionRequest.Line("x", null, SupplierInvoiceLineKind.EQUIPMENT, null,
                        analyzer.getId(), null, BigDecimal.ONE, List.of())))).receipts().getFirst().relocationId();

        SupplierInvoiceResponse invoice = fromReceipt(receipt, "ЕКС-5",
                withSerials(equipmentLine(analyzer, "1"), "sn–2"));

        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        assertThat(invoice.lines().getFirst().units()).singleElement()
                .satisfies(unit -> assertThat(unit.matchedEquipmentId()).isNotNull());
        assertThat(invoice.lines().getFirst().matches()).singleElement()
                .satisfies(match -> assertThat(match.inventoryNumber()).isNotNull());
    }

    @Test
    void serialNumberOfAnotherModelIsAConflict() {
        receiveUnits("SN-9");
        EquipmentModel other = equipments.newModel("Інша модель " + System.nanoTime());

        var receipts = invoicesApi.suggestions(new SupplierInvoiceSuggestionRequest(supplier.getId(), List.of(
                new SupplierInvoiceSuggestionRequest.Line("a", null, SupplierInvoiceLineKind.EQUIPMENT, null,
                        other.getId(), null, BigDecimal.ONE, List.of(new SupplierInvoiceLineRequest.Unit("SN-9", null))),
                new SupplierInvoiceSuggestionRequest.Line("b", null, SupplierInvoiceLineKind.UNKNOWN, null, null,
                        analyzer.getName(), BigDecimal.ONE, List.of())))).receipts();

        assertThat(receipts).singleElement().satisfies(receipt -> assertThat(receipt.entries())
                .extracting(entry -> entry.lineKey() + ":" + entry.basis())
                .containsExactlyInAnyOrder("a:" + SupplierInvoiceSuggestionBasis.CONFLICT,
                        "b:" + SupplierInvoiceSuggestionBasis.NAME));
    }

    @Test
    void numbersAndNamesAreFoundWhateverTheirDashesAndSpaces() {
        receiveUnits("SN–7");
        EquipmentModel other = equipments.newModel("Інша модель " + System.nanoTime());

        var receipts = invoicesApi.suggestions(new SupplierInvoiceSuggestionRequest(supplier.getId(), List.of(
                new SupplierInvoiceSuggestionRequest.Line("a", null, SupplierInvoiceLineKind.EQUIPMENT, null,
                        other.getId(), null, BigDecimal.ONE, List.of(new SupplierInvoiceLineRequest.Unit("sn-7", null))),
                new SupplierInvoiceSuggestionRequest.Line("b", null, SupplierInvoiceLineKind.UNKNOWN, null, null,
                        " " + analyzer.getName().replace(" ", "  ") + " ", BigDecimal.ONE, List.of())))).receipts();

        assertThat(receipts).singleElement().satisfies(receipt -> assertThat(receipt.entries())
                .extracting(entry -> entry.lineKey() + ":" + entry.basis())
                .containsExactlyInAnyOrder("a:" + SupplierInvoiceSuggestionBasis.CONFLICT,
                        "b:" + SupplierInvoiceSuggestionBasis.NAME));
    }

    @Test
    void invoiceWithMatchesIsEditedOnlyAfterAReopen() {
        Long receipt = receive("4");
        SupplierInvoiceResponse invoice = fromReceipt(receipt, "ЕКС-6", resourceLine(cable, "4"));
        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        SupplierInvoiceResponse reopened = invoicesApi.reopen(invoice.id(), "Постачальник додав позицію");
        assertThat(reopened.operations()).contains(SupplierInvoiceOperation.EDIT_LINES)
                .doesNotContain(SupplierInvoiceOperation.EDIT);
        assertThat(invoicesApi.tryUpdate(invoice.id(), invoice(supplier, "ЕКС-6", service, resourceLine(cable, "4"))
                .version(reopened.version()).build()).expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Накладну із зіставленнями редагувати не можна. Зніміть зіставлення або перевідкрийте накладну");

        SupplierInvoiceResponse edited = invoicesApi.positions(invoice.id(), new SupplierInvoicePositionsRequest(
                reopened.version(), List.of(resourceLine(cable, "2"))));

        assertThat(edited.lines()).singleElement().satisfies(line -> {
            assertThat(line.amount()).isEqualByComparingTo("2");
            assertThat(line.matched()).isEqualByComparingTo("0");
        });
        assertThat(invoicesApi.history(invoice.id())).extracting(event -> event.action())
                .contains(SupplierInvoiceAction.LINE_ADDED, SupplierInvoiceAction.LINE_REMOVED);
        assertThat(invoicesApi.history(invoice.id()).stream()
                .filter(event -> event.action() == SupplierInvoiceAction.LINE_REMOVED).findFirst().orElseThrow()
                .details()).containsEntry("released", "4");
    }

    @Test
    void registryWaitsForGoodsWhenOnlyAFullyMatchedLineHasReceipts() {
        Long receipt = receive("4");
        SupplierInvoiceResponse invoice = fromReceipt(receipt, "ЕКС-10", resourceLine(cable, "4"));
        SupplierInvoiceResponse reopened = invoicesApi.reopen(invoice.id(), "Постачальник додав позицію");
        invoicesApi.positions(invoice.id(), new SupplierInvoicePositionsRequest(reopened.version(), List.of(
                SupplierInvoiceLineRequest.builder().id(reopened.lines().getFirst().id())
                        .kind(SupplierInvoiceLineKind.RESOURCE).amount(new BigDecimal("4")).build(),
                resourceLine(resources.newResource(), "2"))));

        assertThat(invoicesApi.list(uri -> uri.queryParam("search", "ЕКС-10")).content()).singleElement()
                .satisfies(item -> assertThat(item.attention()).isEqualTo(SupplierInvoiceAttention.AWAITING_GOODS));
    }

    @Test
    void positionsAreEditedOnlyOnAReopenedInvoice() {
        SupplierInvoiceResponse invoice = entered("ЕКС-7", resourceLine(cable, "1"));

        assertThat(invoicesApi.tryPositions(invoice.id(), new SupplierInvoicePositionsRequest(invoice.version(),
                List.of(resourceLine(cable, "2")))).expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Позиції можна редагувати лише в перевідкритій накладній");
    }

    @Test
    void matchingADraftEntersIt() {
        Long receipt = receive("3");
        SupplierInvoiceResponse draft = invoicesApi.create(invoice(supplier, "ЕКС-8", service, resourceLine(cable, "3"))
                .build());
        invoicesApi.addScan(draft.id());
        Long lineId = draft.lines().getFirst().id();
        var candidate = invoicesApi.candidates(draft.id(), lineId).getFirst();

        invoicesApi.tryMatch(draft.id(), lineId, new SupplierInvoiceMatchRequest(List.of(
                        new SupplierInvoiceMatchRequest.Entry(receipt, candidate.batchId(), null, new BigDecimal("3"))),
                null, true)).expect(HttpStatus.OK);

        assertThat(invoicesApi.get(draft.id()).status()).isEqualTo(SupplierInvoiceStatus.ENTERED);
    }

    @Test
    void unitMayCarryItsSerialAsTheInventoryNumber() {
        SupplierInvoiceResponse invoice = invoicesApi.create(invoice(supplier, "ЕКС-11", service,
                equipmentLine(analyzer, "1").toBuilder()
                        .units(List.of(new SupplierInvoiceLineRequest.Unit("SN-001", "SN-001"))).build()).build());

        assertThat(invoice.lines().getFirst().units()).singleElement()
                .satisfies(unit -> assertThat(unit.inventoryNumber()).isEqualTo("SN-001"));
    }

    @Test
    void serialNumbersCannotRepeatInOneInvoice() {
        assertThat(invoicesApi.tryCreate(invoice(supplier, "ЕКС-9", service,
                        withSerials(equipmentLine(analyzer, "1"), "A-1"),
                        withSerials(equipmentLine(analyzer, "1"), "a-1")).build())
                .expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("У накладній повторюється номер a-1");
    }

    private SupplierInvoiceResponse entered(String number, SupplierInvoiceLineRequest... lines) {
        return invoicesApi.create(invoice(supplier, number, service, lines).enter(true).build());
    }

    private SupplierInvoiceResponse fromReceipt(Long receipt, String number, SupplierInvoiceLineRequest... lines) {
        return invoicesApi.tryCreate(invoice(supplier, number, service, lines)
                .sourceRelocationId(receipt).enter(true).build(), 0).ok(SupplierInvoiceResponse.class);
    }

    private Long receive(String amount) {
        return relocationsApi.receive(RelocationInputRequest.builder()
                .items(List.of(line(cable, amount, newBatch(null, amount))))
                .senderId(supplier.getId())
                .recipientId(warehouse.getId())
                .date(todayInDefaultZone())
                .build()).getId();
    }

    private void receiveUnits(String... serials) {
        equipmentApi.create(EquipmentCreateRequest.builder()
                .storageId(warehouse.getId())
                .senderStorageId(supplier.getId())
                .items(Arrays.stream(serials)
                        .map(serial -> EquipmentRequest.builder().provider(EquipmentProvider.FUND).name(analyzer.getName()).serialNumber(serial)
                                .categoryId(tools.getId()).build())
                        .toList())
                .build());
    }
}
