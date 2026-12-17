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
public class ResourceResponse {
        private Long id;
        private String name;
        private Boolean active;
        private Boolean nonSeries;
        private MeasurementUnitResponse unit;
        private SimpleEntityResponse category;
        private String imagePath;
        private Long productWeight;
        private String productWeightSource;
        private String responsibleUnit;
}
