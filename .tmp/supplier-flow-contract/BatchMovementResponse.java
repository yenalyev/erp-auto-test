package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record BatchMovementResponse(
        UUID batchId,
        String batchName,
        SimpleEntityResponse resource,
        String unit,
        boolean shared,
        BigDecimal received,
        BigDecimal covered,
        BigDecimal inSystem,
        List<Receipt> receipts,
        List<Row> rows
) {

    public record Receipt(Long relocationId, Instant date, SimpleEntityResponse supplier,
                          SimpleEntityResponse recipient, String invoiceNumber, BigDecimal amount,
                          BigDecimal covered, List<ReceiptDocumentsResponse.Link> invoices) {
    }

    public record Row(String kind, Long refId, Instant date, SimpleEntityResponse location,
                      SimpleEntityResponse target, BigDecimal amount, String note) {
    }
}
