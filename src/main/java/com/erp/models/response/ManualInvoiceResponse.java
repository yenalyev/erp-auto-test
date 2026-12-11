package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ManualInvoiceResponse(long id, String number, String status, String date, SimpleEntityResponse storage,
                                    String issuedBy, boolean returnRequired, String returnDate,
                                    String returnResponsible, String returnNumber, List<Item> items) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Item(long resourceId, String name, BigDecimal amount, String unit) {}
}
