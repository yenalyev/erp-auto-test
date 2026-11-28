package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/** Spring Data PagedModel for the delivery bot's internal relocation export. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record PagedRelocationInternalResponse(List<RelocationInternalResponse> content, PageMetadata page) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record PageMetadata(Long size, Long number, Long totalElements, Long totalPages) {}
}
