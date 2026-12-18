package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderRequest {
    private Long storageId;
    private Long destinationFlyPointId;
    private String rota;
    private LocalDate needBy;
    @Builder.Default
    private List<OrderLineRequest> lines = new ArrayList<>();
}
