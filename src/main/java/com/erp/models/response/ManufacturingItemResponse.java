package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManufacturingItemResponse {
    private Long id;
    private Double amount;
    private SimpleEntityResponse technologicalMap;
    private SimpleEntityResponse product;
    private SimpleEntityResponse storage;
    private List<ResourceUsageResponse> input;
    private LocalDate date;
    private String batchNumber;
    private LocalTime time;
    private ShiftSnapshotResponse shift;
    private String notes;
    private List<Output> outputs;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Output(SimpleEntityResponse resource, Double amount, Double totalAmount, String batchNumber) { }

    public SimpleEntityResponse getProduct() {
        return product != null ? product : singleOutput() == null ? null : singleOutput().resource();
    }

    public String getBatchNumber() {
        return batchNumber != null ? batchNumber : singleOutput() == null ? null : singleOutput().batchNumber();
    }

    /** Preserve the run count used by existing single-output fixtures. */
    public Double getAmount() {
        if (amount != null) return amount;
        Output output = singleOutput();
        if (output == null || output.amount() == null || output.amount() == 0 || output.totalAmount() == null) return null;
        return output.totalAmount() / output.amount();
    }

    private Output singleOutput() {
        return outputs != null && outputs.size() == 1 ? outputs.getFirst() : null;
    }
}
