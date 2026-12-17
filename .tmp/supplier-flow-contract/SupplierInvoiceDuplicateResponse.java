package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;

import java.time.LocalDate;
import java.util.List;

public record SupplierInvoiceDuplicateResponse(boolean exists, Long id, String number, List<Found> invoices) {

    public static final SupplierInvoiceDuplicateResponse NONE =
            new SupplierInvoiceDuplicateResponse(false, null, null, List.of());

    public record Found(Long id, String number, LocalDate documentDate, SupplierInvoiceStatus status) {
    }
}
