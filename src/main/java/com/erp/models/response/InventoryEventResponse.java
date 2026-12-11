package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record InventoryEventResponse(Long id, Type type, Instant createdAt, String createdBy,
                                     String comment, List<Change> changes) {
    public enum Type {
        REQUESTED, CHANGES_EDITED, OPENED, REJECTED, APPLIED, COMPLETED, CLOSED, REVERTED
    }

    public record Change(Long resourceId, String resourceName, String unit, Amount before, Amount after) {}

    public record Amount(BigDecimal delta, Boolean newBatch) {}
}
