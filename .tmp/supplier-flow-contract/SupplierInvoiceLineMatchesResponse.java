package org.pm.tk.dto.supplierinvoice;

import java.math.BigDecimal;
import java.util.List;

public record SupplierInvoiceLineMatchesResponse(
        Long invoiceId,
        Long lineId,
        BigDecimal declared,
        BigDecimal matched,
        List<SupplierInvoiceMatchResponse> matches
) {
}
