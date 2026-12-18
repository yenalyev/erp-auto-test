package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProcessResourceOutputRequest {
    private Long resourceId;
    private Double amount;
    private Double totalAmount;
    @com.fasterxml.jackson.annotation.JsonInclude(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
    private String batchNumber;

    public ProcessResourceOutputRequest(Long resourceId, Double amount, Double totalAmount) {
        this(resourceId, amount, totalAmount, null);
    }
}
