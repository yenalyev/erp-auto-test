package org.pm.tk.dto.supplierinvoice;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record SupplierInvoiceMatchRequest(List<Entry> matches, String accResourceId, boolean enter) {

    public record Entry(Long relocationId, UUID batchId, Long equipmentId, BigDecimal amount) {
    }
}
