package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class EquipmentCreateResponse {
    private List<EquipmentResponse> equipments;
    private List<JsonNode> kitSpecifications;
}
