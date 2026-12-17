package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public record SupplierInvoiceResponse(
        Long id,
        SimpleEntityResponse supplier,
        String number,
        LocalDate documentDate,
        SupplierInvoiceStatus status,
        String comment,
        List<SimpleEntityResponse> services,
        List<Line> lines,
        List<File> files,
        BigDecimal declared,
        BigDecimal matched,
        String unit,
        boolean awaitingGoods,
        Instant closedAt,
        String closedBy,
        Instant cancelledAt,
        String cancelledBy,
        Instant createdAt,
        String createdBy,
        Long version,
        Set<SupplierInvoiceOperation> operations,
        String closeBlockedBy,
        boolean reopened,
        SourceReceipt sourceReceipt,
        Review review
) {

    public record SourceReceipt(Long relocationId, LocalDate date, ReceiptDocumentStatus documentStatus) {
    }

    public record Review(boolean ready, List<Attention> attention, List<KitIssue> incompleteKits) {
    }

    public record Attention(SupplierInvoiceAttention kind, List<Long> lineIds) {
    }

    public record KitIssue(Long relocationId, Long kitId, String inventoryNumber, String serialNumber,
                           List<String> missingParts) {
    }


    public record Line(
            Long id,
            int position,
            SupplierInvoiceLineKind kind,
            Long resourceId,
            Long equipmentModelId,
            String itemName,
            String unit,
            String accResourceId,
            BigDecimal amount,
            BigDecimal unitPrice,
            BigDecimal matched,
            List<SupplierInvoiceMatchResponse> matches,
            List<Unit> units
    ) {
    }

    public record Unit(String serialNumber, String inventoryNumber, Long matchedEquipmentId) {
    }

    public record File(Long id, String name, String contentType, Instant createdAt, String createdBy) {
    }
}
