package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;

import java.math.BigDecimal;
import java.util.List;

public record SupplierInvoiceSuggestionRequest(Long supplierId, List<Line> lines) {

    public record Line(String key, Long lineId, SupplierInvoiceLineKind kind, Long resourceId, Long equipmentModelId,
                       String accResourceId, BigDecimal outstanding, List<SupplierInvoiceLineRequest.Unit> units) {

        public List<SupplierInvoiceLineRequest.Unit> unitList() {
            return units == null ? List.of() : units;
        }
    }

    public List<Line> lineList() {
        return lines == null ? List.of() : lines;
    }
}
