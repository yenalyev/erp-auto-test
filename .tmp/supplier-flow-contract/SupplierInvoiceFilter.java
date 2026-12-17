package org.pm.tk.dto.supplierinvoice;

import lombok.Builder;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;

import java.time.LocalDate;
import java.util.Collection;

@Builder
public record SupplierInvoiceFilter(
        String search,
        Collection<SupplierInvoiceStatus> statuses,
        Collection<Long> supplierIds,
        Collection<Long> serviceIds,
        LocalDate dateFrom,
        LocalDate dateTo
) {
}
