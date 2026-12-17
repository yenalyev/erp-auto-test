package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;

public record SupplierInvoiceLineItemRequest(SupplierInvoiceLineKind kind, Long resourceId, Long equipmentModelId) {
}
