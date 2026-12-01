package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Current multi-output client payload; legacy productId/amount are not sent. */
public record ManufacturingRunRequest(ShiftSnapshotRequest shift, List<Item> items) {
    public record Item(Long techMapId, BigDecimal amountOfTechMapRuns, LocalDate date,
                       List<Output> outputs, List<ResourceUsageRequest> inputs,
                       List<AlternativeInputRequest> alternativeInputs) { }
    public record Output(Long resourceId, String batchNumber,
                         @JsonInclude(JsonInclude.Include.NON_NULL) BigDecimal totalAmount) {
        public Output(Long resourceId, String batchNumber) {
            this(resourceId, batchNumber, null);
        }
    }
    public record EditInput(Long resourceId,
                            @JsonInclude(JsonInclude.Include.NON_NULL) BigDecimal totalAmount) { }
    public record Update(ShiftSnapshotRequest shift, List<EditItem> items) { }
    public record EditItem(String id, String techMapId, BigDecimal amountOfTechMapRuns, LocalDate date,
                           java.time.LocalTime time, List<Output> outputs, List<EditInput> inputs) { }
}
