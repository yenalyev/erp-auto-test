package org.pm.tk.dto.supplierinvoice;

import java.util.List;

public record SupplierInvoicePositionsRequest(Long version, List<SupplierInvoiceLineRequest> lines) {
}
