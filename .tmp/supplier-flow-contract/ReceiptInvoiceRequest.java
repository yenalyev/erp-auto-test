package org.pm.tk.dto.supplierinvoice;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public record ReceiptInvoiceRequest(Long invoiceId, String number, LocalDate documentDate, Set<Long> serviceIds,
                                    List<SupplierInvoiceLineRequest> lines) {

    public List<SupplierInvoiceLineRequest> lineList() {
        return lines == null ? List.of() : lines;
    }

    public record ItemRef(Long lineId, Integer lineIndex, Long resourceId, Long equipmentModelId) {
    }
}
