package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record SupplierInvoiceMatchResponse(
        Long id,
        Long lineId,
        Long relocationId,
        SimpleEntityResponse recipient,
        LocalDate date,
        UUID batchId,
        String batchName,
        Long equipmentId,
        String inventoryNumber,
        BigDecimal amount,
        BigDecimal receiptReceived,
        BigDecimal receiptCovered
) {
}
