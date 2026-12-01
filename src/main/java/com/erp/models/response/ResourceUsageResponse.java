package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceUsageResponse {
    private ResourceResponse resource;
    private Double amount;
    private Double totalAmount;
    private Boolean adjustableAmount;
    private com.erp.models.request.WeightSpec weightSpec;
}
