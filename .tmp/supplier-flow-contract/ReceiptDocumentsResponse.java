package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;

import java.math.BigDecimal;
import java.util.List;

public record ReceiptDocumentsResponse(
        ReceiptDocumentStatus status,
        boolean docsRequired,
        BigDecimal covered,
        BigDecimal received,
        List<Link> links
) {

    public record Link(Long invoiceId, String number, SupplierInvoiceStatus status, BigDecimal amount) {
    }
}
