package org.pm.tk.dto.request;

import org.pm.tk.dto.supplierinvoice.ReceiptInvoiceRequest;

import org.pm.tk.entity.EquipmentProvider;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A delivery of equipment: the shared header (location, supplier, invoice) with single units and kits. Everything is
 * created in one transaction, or nothing is.
 * <p>
 * Images are sent as the multipart parts {@code image_<i>} for {@code items[i]} and {@code kit_image_<j>} for
 * {@code kits[j]}; the invoice file as {@code file}.
 */
public record EquipmentReceiptRequest(
        Long storageId,
        Long senderStorageId,
        String invoiceNumber,
        String description,
        Boolean isPaidByCash,
        BigDecimal paidAmount,
        List<EquipmentRequest> items,
        List<KitCard> kits,
        ReceiptInvoiceRequest supplierInvoice
) {

    public enum TemplateAction {
        /** The template stays as it is. */
        KEEP,
        /** The template gets a new version with the composition of the kits. */
        UPDATE,
        /** The composition of the kits is saved as a new template. */
        NEW
    }

    /**
     * One card of the form: {@code kits.size()} kits that share the template and the choice about it. With a
     * {@code specificationId} the kits are made from the latest version of that template, whose name they take.
     * Without it {@code name} is the name of the kits, which then have no template. {@code serviceId} is the owning
     * service of the kits and their parts: null or equal to {@code storageId}.
     */
    public record KitCard(
            Long specificationId,
            Long specificationVersion,
            String name,
            String description,
            Long assigneeId,
            TemplateAction templateAction,
            String newTemplateName,
            List<Kit> kits,
            Long serviceId,
            EquipmentProvider provider
    ) {
        public List<Kit> kitList() {
            return kits == null ? List.of() : kits;
        }

        public TemplateAction action() {
            return templateAction == null ? TemplateAction.KEEP : templateAction;
        }
    }

    /** A blank {@code inventoryNumber} is generated as KIT-YYYY-NNNN. */
    public record Kit(
            String inventoryNumber,
            String serialNumber,
            List<Part> parts,
            String accResourceId,
            Long invoiceLineId,
            Integer invoiceLineIndex
    ) {
        public Kit(String inventoryNumber, String serialNumber, List<Part> parts) {
            this(inventoryNumber, serialNumber, parts, null, null, null);
        }

        public List<Part> partList() {
            return parts == null ? List.of() : parts;
        }
    }

    /**
     * {@code quantity} separate units named {@code name}; with {@code received} false the supplier has not delivered
     * them yet and they wait as pending parts of the kit. {@code role} is the item of the template the part fills
     * ("Антена"); a role the template does not have puts the part outside the template. The number lists have at
     * most {@code quantity} values: a missing or blank inventory number is generated, a missing serial number is
     * left empty.
     */
    public record Part(
            String role,
            String name,
            Long categoryId,
            Map<String, String> parameters,
            Integer quantity,
            List<String> inventoryNumbers,
            List<String> serialNumbers,
            Boolean received
    ) {
        public Part(String role, String name, Long categoryId, Map<String, String> parameters, Integer quantity,
                    List<String> inventoryNumbers, List<String> serialNumbers) {
            this(role, name, categoryId, parameters, quantity, inventoryNumbers, serialNumbers, null);
        }

        public boolean isReceived() {
            return !Boolean.FALSE.equals(received);
        }

        public int count() {
            return quantity == null ? 0 : quantity;
        }

        public List<String> inventoryNumberList() {
            return inventoryNumbers == null ? List.of() : inventoryNumbers;
        }

        public List<String> serialNumberList() {
            return serialNumbers == null ? List.of() : serialNumbers;
        }
    }

    public List<EquipmentRequest> itemList() {
        return items == null ? List.of() : items;
    }

    public List<KitCard> kitList() {
        return kits == null ? List.of() : kits;
    }

    public List<ReceiptInvoiceRequest.ItemRef> invoiceLineRefs() {
        var refs = new ArrayList<ReceiptInvoiceRequest.ItemRef>();
        itemList().forEach(item -> refs.add(new ReceiptInvoiceRequest.ItemRef(item.getInvoiceLineId(),
                item.getInvoiceLineIndex(), null, null)));
        kitList().forEach(card -> card.kitList().forEach(kit -> refs.add(new ReceiptInvoiceRequest.ItemRef(
                kit.invoiceLineId(), kit.invoiceLineIndex(), null, null))));
        return refs;
    }

    /** The header as the request of the single-unit flow, which the relocation and the item checks take. */
    public EquipmentCreateRequest header() {
        return EquipmentCreateRequest.builder()
                .storageId(storageId)
                .senderStorageId(senderStorageId)
                .invoiceNumber(invoiceNumber)
                .description(description)
                .isPaidByCash(isPaidByCash)
                .paidAmount(paidAmount)
                .items(itemList())
                .build();
    }
}
