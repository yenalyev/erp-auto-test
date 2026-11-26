package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManufacturingItemRequest {
    @JsonIgnore
    private Long productId;
    private Long techMapId;
    @JsonProperty("amountOfTechMapRuns")
    private Double amount;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDate date;
    @JsonIgnore
    private String batchNumber;
    private LocalTime time;

    @Builder.Default
    @JsonIgnore
    private List<ProcessResourceOutputRequest> outputs = new ArrayList<>();

    @Builder.Default
    private List<ResourceUsageRequest> inputs = new ArrayList<>();

    @Builder.Default
    private List<AlternativeInputRequest> alternativeInputs = new ArrayList<>();

    /** Existing fixtures model one output. The wire payload identifies that output and its batch explicitly. */
    @JsonProperty("outputs")
    public List<ManufacturingRunRequest.Output> wireOutputs() {
        if (outputs == null) return null;
        return outputs.stream().map(output -> new ManufacturingRunRequest.Output(output.getResourceId(), batchNumber)).toList();
    }
}
