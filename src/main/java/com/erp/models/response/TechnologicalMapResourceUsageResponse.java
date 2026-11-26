package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TechnologicalMapResourceUsageResponse {
    private Long id;
    private String name;
    private Double amount;
    private String unit;
    @Builder.Default
    private List<Output> outputs = new ArrayList<>();
    @Builder.Default
    private List<SimpleEntityResponse> storages = new ArrayList<>();
    @Builder.Default
    private List<TechnologicalMapComponentResponse> components = new ArrayList<>();

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Output(SimpleEntityResponse resource, String unit, Double amount) { }

    public Double getAmount() {
        if (amount != null) return amount;
        return outputs != null && outputs.size() == 1 ? outputs.getFirst().amount() : null;
    }
}
