package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.erp.enums.EquipmentProvider;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Item DTO for equipment create/update.
 * Batch create wraps items in {@link EquipmentCreateRequest}; invoice/storage
 * batch fields live on the wrapper for {@code POST /api/v1/equipment}.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class EquipmentRequest {
    private String name;
    private String inventoryNumber;
    private String serialNumber;
    private String description;
    private Long categoryId;
    /** Used on PUT update; ignored by backend create items (batch wrapper owns storageId). */
    private Long storageId;
    private Long senderStorageId;
    private String invoiceNumber;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String accResourceId;
    private Boolean isPaidByCash;
    private BigDecimal paidAmount;
    private Long assigneeId;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private EquipmentProvider provider;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Integer count;
    @Builder.Default
    private Map<String, String> parameters = new HashMap<>();
}
