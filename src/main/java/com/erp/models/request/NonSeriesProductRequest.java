package com.erp.models.request;

import lombok.*;

/** Product typed in the CPMA-1066 production form. */
@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class NonSeriesProductRequest {
    private String name;
    private Long measurementUnitId;
    private Long categoryId;
}
