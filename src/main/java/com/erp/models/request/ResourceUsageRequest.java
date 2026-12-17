package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceUsageRequest {
    private Long resourceId;
    private BigDecimal amount;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Boolean adjustableAmount;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private BigDecimal totalAmount;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private WeightSpec weightSpec;
    private UUID batchUuid;
    private Long version;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Long invoiceLineId;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Integer invoiceLineIndex;
    /** Inventory row explicitly removed by the user; retain its snapshot version for conflict detection. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Boolean removed;
    @Builder.Default
    private List<RelocationItemBatchRequest> batches = new ArrayList<>();

    public ResourceUsageRequest(Long resourceId, Double amount) {
        this.resourceId = resourceId;
        this.amount = amount == null ? null : BigDecimal.valueOf(amount);
    }
}
