package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WeightSpec {
    private BigDecimal weight;
    private BigDecimal allowedDiff;
    private BigDecimal minWeight;
    private BigDecimal maxWeight;
}
