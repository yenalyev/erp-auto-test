package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DisassembleListRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private ShiftSnapshotRequest shift;

    @Builder.Default
    private List<DisassembleItemRequest> items = new ArrayList<>();
}
