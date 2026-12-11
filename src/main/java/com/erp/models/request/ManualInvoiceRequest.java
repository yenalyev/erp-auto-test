package com.erp.models.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ManualInvoiceRequest(long storageId, LocalDate date, String issuedBy, boolean returnRequired,
                                   LocalDate returnDate, String returnResponsible, List<Item> items) {
    public record Item(long resourceId, BigDecimal amount) {}

    public record Return(LocalDate returnDate, String returnResponsible) {}
}
