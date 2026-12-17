package org.pm.tk.dto.supplierinvoice;

import org.pm.tk.dto.response.SimpleEntityResponse;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record UncoveredReceiptRow(
        Long relocationId,
        LocalDate date,
        SimpleEntityResponse supplier,
        SimpleEntityResponse recipient,
        UUID batchId,
        String batchName,
        Long equipmentId,
        String inventoryNumber,
        String itemName,
        String unit,
        BigDecimal received,
        BigDecimal uncovered,
        long ageDays
) {
}
