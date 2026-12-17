package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record OpenInvoiceLineRow(
        Long invoiceId,
        String number,
        LocalDate documentDate,
        SimpleEntityResponse supplier,
        List<SimpleEntityResponse> services,
        Long lineId,
        SupplierInvoiceLineKind kind,
        String itemName,
        String unit,
        BigDecimal declared,
        BigDecimal matched,
        BigDecimal expected,
        long ageDays
) {
}
