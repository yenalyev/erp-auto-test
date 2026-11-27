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
public class TechnologicalMapAlternativeGroupResourceResponse {
    private com.erp.models.request.WeightSpec weightSpec;
    private Long id;
    private ResourceResponse resource;
    private Double amount;
    private Boolean isDefault;
}
