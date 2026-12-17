package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record SupplierInvoiceCandidateResponse(
        Long relocationId,
        UUID batchId,
        String batchName,
        Long equipmentId,
        String inventoryNumber,
        String serialNumber,
        SimpleEntityResponse recipient,
        LocalDate date,
        String invoiceNumber,
        boolean docsRequired,
        BigDecimal received,
        BigDecimal covered,
        BigDecimal onLine,
        BigDecimal available
) {
}
