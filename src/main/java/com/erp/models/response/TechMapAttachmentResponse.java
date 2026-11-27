package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TechMapAttachmentResponse {
    private String id;
    private String technologicalMapGroupId;
    private String fileName;
    private String comment;
    private String state;
    private String createdBy;
    private String createdAt;
    private String updatedBy;
    private String updatedAt;
}
