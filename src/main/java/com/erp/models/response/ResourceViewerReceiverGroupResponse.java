package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceViewerReceiverGroupResponse {
    private String name;
    private List<StorageHierarchyResponse> storages;
}
