package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record SupplierInvoiceSuggestionResponse(List<Receipt> receipts) {

    public record Receipt(Long relocationId, LocalDate date, SimpleEntityResponse recipient, String invoiceNumber,
                          List<Entry> entries) {
    }

    public record Entry(String lineKey, SupplierInvoiceSuggestionBasis basis, SupplierInvoiceLineKind kind,
                        Long resourceId, Long equipmentModelId, String itemName, String unit, UUID batchId,
                        String batchName, String accResourceId, Long equipmentId, String serialNumber,
                        String inventoryNumber, boolean kit, BigDecimal available) {
    }
}
