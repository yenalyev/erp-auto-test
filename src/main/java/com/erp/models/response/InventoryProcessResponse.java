package com.erp.models.response;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InventoryProcessResponse {
    private Long id;
    private SimpleEntityResponse storage;
    private String state;
    private String reason;
    private Instant requestedAt;
    private String requestedBy;
    private String requestedComment;
    private Instant openedAt;
    private Instant closedAt;
    private String resolutionBy;
    private String completedBy;
    private JsonNode diff;
    private JsonNode requestedChanges;
    private List<InventoryEventResponse> events;

    public InventoryEventResponse lastEvent(InventoryEventResponse.Type type) {
        return events.reversed().stream().filter(event -> event.type() == type).findFirst()
                .orElseThrow(() -> new AssertionError("Inventory " + id + " lacks event " + type));
    }
}
