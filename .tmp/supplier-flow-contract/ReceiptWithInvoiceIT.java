package org.pm.tk.controller.supplierinvoice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pm.tk.access.catalog.PermissionCatalog;
import org.pm.tk.dto.kit.KitSpecificationRequest;
import org.pm.tk.dto.kit.KitSpecificationResponse;
import org.pm.tk.dto.request.EquipmentKitRequest;
import org.pm.tk.dto.request.EquipmentKitUngroupRequest;
import org.pm.tk.dto.request.EquipmentReceiptRequest;
import org.pm.tk.dto.request.EquipmentReceiptRequest.Kit;
import org.pm.tk.dto.request.EquipmentReceiptRequest.KitCard;
import org.pm.tk.dto.request.EquipmentReceiptRequest.Part;
import org.pm.tk.dto.request.EquipmentReceiptRequest.TemplateAction;
import org.pm.tk.dto.request.KitPendingPartReceiveRequest;
import org.pm.tk.dto.request.RelocationInputRequest;
import org.pm.tk.dto.request.ResourceUsageRequest;
import org.pm.tk.dto.response.EquipmentReceiptResponse;
import org.pm.tk.dto.supplierinvoice.ReceiptDocumentStatus;
import org.pm.tk.dto.supplierinvoice.ReceiptInvoiceRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceAttention;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceResponse;
import org.pm.tk.entity.EquipmentCategory;
import org.pm.tk.entity.EquipmentProvider;
import org.pm.tk.entity.Storage;
import org.pm.tk.entity.equipment.EquipmentKitSpecification.EquipmentItemFilter;
import org.pm.tk.entity.equipment.EquipmentKitSpecification.KitItemScope;
import org.pm.tk.entity.equipment.EquipmentKitSpecification.KitItemSpecification;
import org.pm.tk.entity.equipment.EquipmentKitSpecification.KitItemType;
import org.pm.tk.entity.resource.Resource;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceAction;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;
import org.pm.tk.testing.IntegrationTest;
import org.pm.tk.testing.TestUsers;
import org.pm.tk.testing.api.EquipmentKitsApi;
import org.pm.tk.testing.api.EquipmentReceiptsApi;
import org.pm.tk.testing.api.KitSpecificationsApi;
import org.pm.tk.testing.api.ReceiptDocumentsApi;
import org.pm.tk.testing.api.RelocationsApi;
import org.pm.tk.testing.api.SupplierInvoicesApi;
import org.pm.tk.testing.fixture.Db;
import org.pm.tk.testing.fixture.Equipments;
import org.pm.tk.testing.fixture.Resources;
import org.pm.tk.testing.fixture.Storages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.pm.tk.testing.fixture.Relocations.line;
import static org.pm.tk.testing.fixture.Relocations.newBatch;
import static org.pm.tk.testing.fixture.SupplierInvoices.invoice;
import static org.pm.tk.testing.fixture.SupplierInvoices.resourceLine;
import static org.pm.tk.testing.fixture.SupplierInvoices.unknownLine;
import static org.pm.tk.testing.fixture.SupplierInvoices.withSerials;
import static org.pm.tk.utils.DateTimeUtil.todayInDefaultZone;

@IntegrationTest
class ReceiptWithInvoiceIT {

    private static final String TEMPLATE = "Комплект діагностики D-120";
    private static final String PENDING_OUTSIDE_TEMPLATE =
            "Очікувати можна лише складову з шаблону комплекту. Прийміть її зараз або приберіть";

    @Autowired
    SupplierInvoicesApi invoicesApi;
    @Autowired
    RelocationsApi relocationsApi;
    @Autowired
    EquipmentReceiptsApi equipmentReceipts;
    @Autowired
    EquipmentKitsApi kits;
    @Autowired
    KitSpecificationsApi specifications;
    @Autowired
    ReceiptDocumentsApi receiptDocuments;
    @Autowired
    Storages storages;
    @Autowired
    Resources resources;
    @Autowired
    Equipments equipments;
    @Autowired
    Db db;
    @Autowired
    TestUsers users;

    private Storage supplier;
    private Storage service;
    private Storage warehouse;
    private Resource cable;

    @BeforeEach
    void setUp() {
        supplier = storages.newSupplier();
        service = storages.newService();
        warehouse = storages.newWarehouse();
        cable = resources.newResource();
    }

    @Test
    void receiptFromAnExcelInvoiceEntersMatchesAndClosesItInOneSave() {
        var response = relocationsApi.receive(receipt("10", 0, null,
                newInvoice("ЕКС-1050", resourceLine(cable, "10"))));

        SupplierInvoiceResponse invoice = invoicesApi.get(response.getSupplierInvoiceId());
        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        assertThat(invoice.lines().getFirst().matched()).isEqualByComparingTo("10");
        assertThat(invoice.sourceReceipt().relocationId()).isEqualTo(response.getId());
        assertThat(receiptDocuments.get(response.getId()).summary().status()).isEqualTo(ReceiptDocumentStatus.COVERED);
    }

    @Test
    void lineNobodyIdentifiedTakesTheResourceReceivedForIt() {
        var response = relocationsApi.receive(receipt("5", 0, null,
                newInvoice("ЕКС-1051", withSerials(unknownLine("Кабель живлення ПВС", "5"), "K-1"))));

        SupplierInvoiceResponse invoice = invoicesApi.get(response.getSupplierInvoiceId());
        assertThat(invoice.lines().getFirst().kind()).isEqualTo(SupplierInvoiceLineKind.RESOURCE);
        assertThat(invoice.lines().getFirst().accResourceId()).isEqualTo("Кабель живлення ПВС");
        assertThat(invoice.lines().getFirst().units()).isEmpty();
        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        assertThat(invoicesApi.history(invoice.id())).extracting(event -> event.action())
                .contains(SupplierInvoiceAction.LINE_ITEM_CHANGED);
    }

    @Test
    void goodsReceivedAgainstAnEnteredInvoiceCloseItWhenAllArrived() {
        SupplierInvoiceResponse entered = invoicesApi.create(invoice(supplier, "НП-1049", service,
                resourceLine(cable, "8")).enter(true).build());
        Long lineId = entered.lines().getFirst().id();
        var byInvoice = new ReceiptInvoiceRequest(entered.id(), null, null, null, null);

        relocationsApi.receive(receipt("3", null, lineId, byInvoice));
        assertThat(invoicesApi.get(entered.id()).status()).isEqualTo(SupplierInvoiceStatus.ENTERED);
        assertThat(invoicesApi.get(entered.id()).lines().getFirst().matched()).isEqualByComparingTo("3");

        relocationsApi.receive(receipt("5", null, lineId, byInvoice));
        assertThat(invoicesApi.get(entered.id()).status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
    }

    @Test
    void draftWithTheSameNumberAndDateIsEnteredInsteadOfADuplicate() {
        SupplierInvoiceResponse draft = invoicesApi.create(invoice(supplier, "НП-77", service,
                resourceLine(cable, "2")).build());

        var response = relocationsApi.receive(receipt("2", 0, null, newInvoice("нп-77", resourceLine(cable, "2"))));

        assertThat(response.getSupplierInvoiceId()).isEqualTo(draft.id());
        assertThat(invoicesApi.get(draft.id()).status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
    }

    @Test
    void receiptRefusesANumberTheSupplierUsedOnAnotherDate() {
        invoicesApi.create(invoice(supplier, "НП-79", service, resourceLine(cable, "2"))
                .documentDate(todayInDefaultZone().minusDays(2)).build());

        assertThat(relocationsApi.tryReceive(receipt("2", 0, null, newInvoice("нп-79", resourceLine(cable, "2"))))
                .expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Накладна з цим номером і постачальником уже існує: НП-79");
    }

    @Test
    void draftWithoutLinesIsNotEnteredFromAReceipt() {
        SupplierInvoiceResponse draft = invoicesApi.create(invoice(supplier, "НП-78", service).build());

        assertThat(relocationsApi.tryReceive(receipt("2", 0, null, newInvoice("НП-78", resourceLine(cable, "2"))))
                .expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Чернетка з цим номером і датою не має позицій. Додайте позиції в чернетку або змініть номер");
        assertThat(invoicesApi.get(draft.id()).status()).isEqualTo(SupplierInvoiceStatus.DRAFT);
    }

    @Test
    void ungroupedKitNoLongerWaitsForItsMissingPart() {
        var received = receiveKitWithAMissingPart().answer();
        var kit = received.kits().getFirst();

        kits.ungroup(kit.getId(), new EquipmentKitUngroupRequest(null, List.of()));

        assertThat(kits.get(kit.getId()).getPendingParts()).isEmpty();
        assertThat(invoicesApi.get(received.supplierInvoiceId()).review().incompleteKits()).isEmpty();
        assertThat(kits.tryReceivePendingPart(kit.getId(), kit.getPendingParts().getFirst().id(),
                        new KitPendingPartReceiveRequest(null, null, "PSU-1", null, null))
                .expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Комплект розформовано або списано: складову до нього прийняти не можна");
    }

    @Test
    void kitThatStopsWaitingForItsPartLetsItsInvoiceClose() {
        var received = receiveKitWithAMissingPart().answer();
        var kit = received.kits().getFirst();

        var cancelled = kits.cancelPendingPart(kit.getId(), kit.getPendingParts().getFirst().id());

        assertThat(cancelled.getPendingParts()).isEmpty();
        assertThat(invoicesApi.get(received.supplierInvoiceId()).status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        assertThat(invoicesApi.history(received.supplierInvoiceId())).extracting(event -> event.action())
                .contains(SupplierInvoiceAction.PART_CANCELLED);
        assertThat(receiptDocuments.get(receiptOf(received)).lines().getFirst().kit().parts())
                .extracting(part -> part.role() + ":" + part.received() + ":" + part.cancelled())
                .containsExactly("Модуль:true:false", "Блок живлення:false:true");
    }

    @Test
    void partWithASerialAnotherUnitHasIsRefusedOnTheSerialField() {
        equipments.newEquipment(warehouse, unit -> unit.serialNumber("PSU-TAKEN"));
        var kit = receiveKitWithAMissingPart().answer().kits().getFirst();

        assertThat(kits.tryReceivePendingPart(kit.getId(), kit.getPendingParts().getFirst().id(),
                        new KitPendingPartReceiveRequest(null, null, " PSU-TAKEN ", null, null))
                .expect(HttpStatus.BAD_REQUEST).errors())
                .containsEntry("serialNumber", List.of("Серійний номер «PSU-TAKEN» вже існує"));
        assertThat(kits.get(kit.getId()).getPendingParts()).singleElement()
                .satisfies(part -> assertThat(part.receivedRelocationId()).isNull());
    }

    @Test
    void receivingAPartNeedsTheRightToCreateEquipment() {
        var kit = receiveKitWithAMissingPart().answer().kits().getFirst();
        var editor = users.create()
                .withPermission(PermissionCatalog.EQUIPMENT_READ, warehouse)
                .withPermission("equipment.update", warehouse);

        kits.as(editor).tryReceivePendingPart(kit.getId(), kit.getPendingParts().getFirst().id(),
                new KitPendingPartReceiveRequest(null, null, "PSU-1", null, null)).expect(HttpStatus.FORBIDDEN);
    }

    @Test
    void partWithItsOwnReceiptLineIsNotListedInTheKitAgain() {
        Long receipt = receiptOf(receiveKitWithAMissingPart().answer());
        db.sql().update("UPDATE relocation_item SET in_kit_id = NULL WHERE relocation_id = ? AND in_kit_id IS NOT NULL",
                receipt);

        var lines = receiptDocuments.get(receipt).lines();

        assertThat(lines).hasSize(2);
        assertThat(lines).filteredOn(line -> line.kit() != null).singleElement()
                .satisfies(line -> assertThat(line.kit().parts()).extracting(part -> part.role())
                        .containsExactly("Блок живлення"));
    }

    @Test
    void kitEditThatFillsThePlaceOfAPartStopsWaitingForIt() {
        var received = receiveKitWithAMissingPart().answer();
        var kit = received.kits().getFirst();
        Long module = kit.getItems().getFirst().equipment().getFirst().getId();
        Long spare = equipments.newEquipment(warehouse).getId();

        var edited = kits.update(kit.getId(), new EquipmentKitRequest(null, null, null, null, null, null, List.of(
                new EquipmentKitRequest.Part(module, "Модуль"),
                new EquipmentKitRequest.Part(spare, "Блок живлення")), List.of(), null, EquipmentProvider.FUND));

        assertThat(edited.isComplete()).isTrue();
        assertThat(edited.getPendingParts()).isEmpty();
        SupplierInvoiceResponse invoice = invoicesApi.get(received.supplierInvoiceId());
        assertThat(invoice.review().incompleteKits()).isEmpty();
        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        assertThat(invoicesApi.history(invoice.id())).extracting(event -> event.action())
                .contains(SupplierInvoiceAction.PART_CANCELLED);
        assertThat(kits.tryReceivePendingPart(kit.getId(), kit.getPendingParts().getFirst().id(),
                        new KitPendingPartReceiveRequest(null, null, "PSU-1", null, null))
                .expect(HttpStatus.BAD_REQUEST).errorMessages())
                .containsExactly("Цю складову вже прийнято");
    }

    @Test
    void partMayWaitOnlyInAKitMadeFromATemplate() {
        EquipmentCategory category = equipments.newCategory();
        var card = new KitCard(null, null, "Комплект без шаблону " + System.nanoTime(), null, null, null, null,
                List.of(new Kit(null, null, List.of(
                        new Part("Модуль", "Модуль D-120", category.getId(), null, 1, List.of(), List.of(), true),
                        new Part("Блок живлення", "Блок живлення D-120", category.getId(), null, 1, List.of(),
                                List.of(), false)))), null, EquipmentProvider.FUND);

        assertThat(equipmentReceipts.tryReceive(kitReceipt(card)).expect(HttpStatus.BAD_REQUEST).errors())
                .containsEntry("kits[0].kits[0].parts[1].received", List.of(PENDING_OUTSIDE_TEMPLATE));
    }

    @Test
    void partOutsideTheTemplateMayNotWait() {
        EquipmentCategory category = equipments.newCategory();
        KitSpecificationResponse template = specifications.createVersion(new KitSpecificationRequest(null,
                TEMPLATE + " " + System.nanoTime(), List.of(item(1, "Модуль", "Модуль D-120"))));
        var card = new KitCard(template.id(), template.version(), null, null, null, TemplateAction.KEEP, null,
                List.of(new Kit(null, null, List.of(
                        new Part("Модуль", "Модуль D-120", category.getId(), null, 1, List.of(), List.of(), true),
                        new Part("Антена", "Антена D-120", category.getId(), null, 1, List.of(), List.of(),
                                false)))), null, EquipmentProvider.FUND);

        assertThat(equipmentReceipts.tryReceive(kitReceipt(card)).expect(HttpStatus.BAD_REQUEST).errors())
                .containsEntry("kits[0].kits[0].parts[1].received", List.of(PENDING_OUTSIDE_TEMPLATE));
    }

    private EquipmentReceiptRequest kitReceipt(KitCard card) {
        return new EquipmentReceiptRequest(warehouse.getId(), supplier.getId(), null, null, null, null, List.of(),
                List.of(card), null);
    }

    @Test
    void kitWithAMissingPartKeepsItsInvoiceOpenUntilThePartIsReceived() {
        KitReceipt receipt = receiveKitWithAMissingPart();
        var answer = receipt.answer();
        KitSpecificationResponse template = receipt.template();

        var received = answer.kits().getFirst();
        assertThat(received.isComplete()).isFalse();
        assertThat(received.getPendingParts()).singleElement()
                .satisfies(part -> assertThat(part.role()).isEqualTo("Блок живлення"));
        SupplierInvoiceResponse invoice = invoicesApi.get(answer.supplierInvoiceId());
        assertThat(invoice.status()).isEqualTo(SupplierInvoiceStatus.ENTERED);
        assertThat(invoice.lines().getFirst().matched()).isEqualByComparingTo("1");
        assertThat(invoice.review().attention()).extracting(SupplierInvoiceResponse.Attention::kind)
                .containsExactly(SupplierInvoiceAttention.KIT_INCOMPLETE);
        assertThat(invoice.review().incompleteKits()).singleElement()
                .satisfies(issue -> assertThat(issue.missingParts()).containsExactly("Блок живлення"));
        Long receiptId = invoice.lines().getFirst().matches().getFirst().relocationId();
        var detail = receiptDocuments.get(receiptId);
        assertThat(detail.summary().status()).isEqualTo(ReceiptDocumentStatus.COVERED);
        assertThat(detail.lines()).singleElement().satisfies(line -> {
            assertThat(line.accResourceId()).isEqualTo("Комплект діагностики D-120");
            assertThat(line.kit().templateVersion()).isEqualTo(template.version());
            assertThat(line.kit().parts()).extracting(part -> part.role() + ":" + part.received())
                    .containsExactly("Модуль:true", "Блок живлення:false");
        });

        var completed = kits.receivePendingPart(received.getId(), received.getPendingParts().getFirst().id(),
                new KitPendingPartReceiveRequest(null, null, "PSU-1", null, null));

        assertThat(completed.isComplete()).isTrue();
        assertThat(completed.getItems()).flatExtracting(item -> item.equipment())
                .extracting(unit -> unit.getProvider()).containsOnly(EquipmentProvider.FUND);
        assertThat(receiptDocuments.get(completed.getPendingParts().getFirst().receivedRelocationId()).summary()
                .status()).isEqualTo(ReceiptDocumentStatus.OPTIONAL);
        assertThat(completed.getItems()).extracting(item -> item.name() + ":" + item.equipment().size())
                .containsExactly("Модуль:1", "Блок живлення:1");
        assertThat(invoicesApi.get(invoice.id()).status()).isEqualTo(SupplierInvoiceStatus.CLOSED);
        assertThat(invoicesApi.history(invoice.id())).extracting(event -> event.action())
                .contains(SupplierInvoiceAction.PART_RECEIVED);
    }

    private Long receiptOf(EquipmentReceiptResponse answer) {
        return invoicesApi.get(answer.supplierInvoiceId()).lines().getFirst().matches().getFirst().relocationId();
    }

    private record KitReceipt(EquipmentReceiptResponse answer, KitSpecificationResponse template) {
    }

    private KitReceipt receiveKitWithAMissingPart() {
        EquipmentCategory category = equipments.newCategory();
        KitSpecificationResponse template = specifications.createVersion(new KitSpecificationRequest(null,
                TEMPLATE + " " + System.nanoTime(), List.of(item(1, "Модуль", "Модуль D-120"),
                item(2, "Блок живлення", "Блок живлення D-120"))));
        var kit = new Kit(null, "D120-042", List.of(
                new Part("Модуль", "Модуль D-120", category.getId(), null, 1, List.of(), List.of("M-1"), true),
                new Part("Блок живлення", "Блок живлення D-120", category.getId(), null, 1, List.of(), List.of(),
                        false)),
                "Комплект діагностики D-120", null, 0);
        var card = new KitCard(template.id(), template.version(), null, null, null, TemplateAction.KEEP, null,
                List.of(kit), null, EquipmentProvider.FUND);
        var invoiceRequest = new ReceiptInvoiceRequest(null, "ЕКС-ОБЛ-1", todayInDefaultZone(), Set.of(service.getId()),
                List.of(SupplierInvoiceLineRequest.builder().kind(SupplierInvoiceLineKind.EQUIPMENT)
                        .equipmentModelId(template.equipmentModelId()).amount(BigDecimal.ONE)
                        .units(List.of(new SupplierInvoiceLineRequest.Unit("D120-042", null))).build()));

        var answer = equipmentReceipts.receive(new EquipmentReceiptRequest(warehouse.getId(), supplier.getId(),
                "ЕКС-ОБЛ-1", null, null, null, List.of(), List.of(card), invoiceRequest));
        return new KitReceipt(answer, template);
    }

    private ReceiptInvoiceRequest newInvoice(String number, SupplierInvoiceLineRequest... lines) {
        return new ReceiptInvoiceRequest(null, number, todayInDefaultZone(), Set.of(service.getId()), List.of(lines));
    }

    private RelocationInputRequest receipt(String amount, Integer lineIndex, Long lineId,
                                           ReceiptInvoiceRequest supplierInvoice) {
        ResourceUsageRequest item = line(cable, amount, newBatch(null, amount)).toBuilder()
                .invoiceLineIndex(lineIndex)
                .invoiceLineId(lineId)
                .build();
        return RelocationInputRequest.builder()
                .items(List.of(item))
                .senderId(supplier.getId())
                .recipientId(warehouse.getId())
                .date(todayInDefaultZone())
                .supplierInvoice(supplierInvoice)
                .build();
    }

    private static KitItemSpecification item(int position, String role, String defaultName) {
        return new KitItemSpecification(position, 1, KitItemType.EQUIPMENT, KitItemScope.ASSET, role,
                new EquipmentItemFilter(null, null), defaultName);
    }
}
