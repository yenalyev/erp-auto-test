package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.util.StdConverter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TechnologicalMapRequest {
    private String name;
    private String type;
    @JsonSerialize(contentConverter = UsagePayloadConverter.class)
    private List<ResourceUsageRequest> input;
    @JsonSerialize(contentConverter = UsagePayloadConverter.class)
    private List<ResourceUsageRequest> output;
    private Set<Long> storageIds;

    @com.fasterxml.jackson.annotation.JsonInclude(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
    private String saveMode;
    @com.fasterxml.jackson.annotation.JsonInclude(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
    private String comment;

    @Builder.Default
    private List<TechnologicalMapAlternativeGroupRequest> groups = new ArrayList<>();

    // Send the tech map API's usage fields while existing builders can reuse resource usages.
    private record UsagePayload(Long resourceId, BigDecimal amount, WeightSpec weightSpec,
                                boolean adjustableAmount, Boolean removed) {
    }

    static class UsagePayloadConverter extends StdConverter<ResourceUsageRequest, UsagePayload> {
        @Override
        public UsagePayload convert(ResourceUsageRequest usage) {
            return new UsagePayload(usage.getResourceId(), usage.getAmount(), usage.getWeightSpec(),
                    Boolean.TRUE.equals(usage.getAdjustableAmount()), usage.getRemoved());
        }
    }
}
