package org.pm.tk.dto.supplierinvoice;

import java.math.BigDecimal;

public record UncoveredStockResponse(Long storageId, Long resourceId, BigDecimal amount) {
}
