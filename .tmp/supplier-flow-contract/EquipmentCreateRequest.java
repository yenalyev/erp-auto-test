package org.pm.tk.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentCreateRequest {
    private Long storageId;
    private Long senderStorageId;
    private String invoiceNumber;
    private String description;
    private Boolean isPaidByCash;
    private BigDecimal paidAmount;
    private List<EquipmentRequest> items;
}
