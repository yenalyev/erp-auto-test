package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.entity.supplierinvoice.SupplierInvoiceAction;

import java.time.Instant;
import java.util.Map;

public record SupplierInvoiceEventResponse(
        Long id,
        Instant at,
        String by,
        SupplierInvoiceAction action,
        Map<String, Object> details,
        String reason
) {
}
