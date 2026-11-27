package com.erp.models.request;

import lombok.*;
import java.util.*;

@Data @Builder(toBuilder = true) @NoArgsConstructor @AllArgsConstructor
public class NonSeriesEquipmentRequest {
    private String modelName;
    private Long categoryId;
    @Builder.Default private Map<String, String> parameters = new HashMap<>();
    @Builder.Default private List<String> serialNumbers = new ArrayList<>();
}
