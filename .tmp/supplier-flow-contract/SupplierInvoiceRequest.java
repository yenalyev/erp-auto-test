package org.pm.tk.dto.supplierinvoice;

import lombok.Builder;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Builder(toBuilder = true)
public record SupplierInvoiceRequest(
        Long supplierId,
        String number,
        LocalDate documentDate,
        String comment,
        Set<Long> serviceIds,
        List<SupplierInvoiceLineRequest> lines,
        Long sourceRelocationId,
        boolean enter,
        Long version
) {
}
