package com.erp.models.request;

/** Request for PUT /storages/{storageId}/batch-selection-resources/{resourceId}. */
public record ResourceBatchSelectionRequest(boolean enabled, boolean includeChildren) {
    public ResourceBatchSelectionRequest(boolean enabled) {
        this(enabled, false);
    }
}
