package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record SupplierInvoiceListItemResponse(
        Long id,
        String number,
        LocalDate documentDate,
        SimpleEntityResponse supplier,
        List<SimpleEntityResponse> services,
        SupplierInvoiceStatus status,
        int lineCount,
        int matchedLineCount,
        BigDecimal declared,
        BigDecimal matched,
        String unit,
        boolean awaitingGoods,
        SupplierInvoiceAttention attention
) {
}
