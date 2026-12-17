package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceRequest {
    private String name;
    private Long measurementUnitId;
    private Long categoryId;
    @Builder.Default
    private List<ResourcePropertyRequest> properties = new ArrayList<>();
    private String notes;
    private Boolean removeImage;
    private String responsibleUnit;
}
