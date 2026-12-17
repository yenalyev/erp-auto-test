package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record ReceiptDocumentsDetailResponse(
        Long relocationId,
        SimpleEntityResponse supplier,
        SimpleEntityResponse recipient,
        LocalDate date,
        String invoiceNumber,
        ReceiptDocumentsResponse summary,
        List<Line> lines,
        List<OpenInvoice> openInvoices
) {

    public record Line(
            SupplierInvoiceLineKind kind,
            UUID batchId,
            String batchName,
            Long equipmentId,
            String inventoryNumber,
            Long resourceId,
            Long equipmentModelId,
            String itemName,
            String unit,
            BigDecimal received,
            BigDecimal covered,
            List<LineLink> links,
            String serialNumber,
            String accResourceId,
            Kit kit
    ) {
    }

    public record Kit(String templateName, Long templateVersion, List<KitPart> parts) {
    }

    public record KitPart(String role, String name, Long equipmentId, String inventoryNumber, String serialNumber,
                          Long pendingPartId, boolean received, Instant receivedAt, boolean cancelled) {
    }

    public record LineLink(Long matchId, Long invoiceId, Long invoiceLineId, String number,
                           SupplierInvoiceStatus status, BigDecimal amount) {
    }

    public record OpenInvoice(Long invoiceId, String number, LocalDate documentDate, List<OpenLine> lines) {
    }

    public record OpenLine(Long lineId, SupplierInvoiceLineKind kind, Long resourceId, Long equipmentModelId,
                           String itemName, BigDecimal declared, BigDecimal matched) {
    }
}
