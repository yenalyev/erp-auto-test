package org.pm.tk.dto.supplierinvoice;

import lombok.Builder;

import java.time.LocalDate;
import java.util.Collection;

@Builder
public record DocumentsControlFilter(
        Collection<Long> supplierIds,
        Collection<Long> locationIds,
        Collection<Long> serviceIds,
        LocalDate dateFrom,
        LocalDate dateTo
) {
}
