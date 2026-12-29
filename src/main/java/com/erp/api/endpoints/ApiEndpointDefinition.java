package com.erp.api.endpoints;

import com.erp.api.types.TypeReference;
import com.erp.models.request.*;
import com.erp.models.response.*;
import io.restassured.http.Method;
import lombok.Getter;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 🎯 Central registry for ALL API endpoints
 * <p>
 * Features:
 * - Dynamic path variables support
 * - Request/Response class mapping with full generic support
 * - Schema validation
 * - Operation discriminator for duplicate paths
 * <p>
 * Uses TypeReference for type-safe generic handling
 */
@Getter
public enum ApiEndpointDefinition {

    LOGISTICS_LOCATIONS("/api/v1/logistics/locations", Method.GET, null, "Search transport locations", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    LOGISTICS_LOCATION_TREE("/api/v1/logistics/locations/tree", Method.GET, null, "Transport location picker tree", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    LOGISTICS_CREATE("/api/v1/logistics/requests", Method.POST, null, "Create transport request", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_LIST("/api/v1/logistics/requests", Method.GET, null, "Transport manager journal", null, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_MY("/api/v1/logistics/requests/my", Method.GET, null, "Own transport requests", null, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_COUNTERS("/api/v1/logistics/requests/counters", Method.GET, null, "Transport counters", null, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_TOTALS("/api/v1/logistics/requests/totals", Method.GET, null, "Transport totals", null, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_GET("/api/v1/logistics/requests/{id}", Method.GET, null, "Read transport snapshot", null, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_UPDATE("/api/v1/logistics/requests/{id}", Method.PUT, null, "Edit new transport request", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_ACCEPT("/api/v1/logistics/requests/{id}/accept", Method.PUT, null, "Accept transport request", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_DECLINE("/api/v1/logistics/requests/{id}/decline", Method.PUT, null, "Decline transport request", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_CANCEL("/api/v1/logistics/requests/{id}/cancel", Method.PUT, null, "Cancel transport request", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_COMPLETE("/api/v1/logistics/requests/{id}/complete", Method.PUT, null, "Complete transport request", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_PALLET_SIZES("/api/v1/logistics/pallet-sizes", Method.GET, null, "Pallet-size dictionary", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    LOGISTICS_CARGO_OPTIONS("/api/v1/logistics/cargo-options", Method.GET, null, "Cargo stock and catalog options", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    LOGISTICS_ADDRESSES("/api/v1/logistics/storages/{storageId}/addresses", Method.GET, null, "External addresses", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    LOGISTICS_ADDRESS_CREATE("/api/v1/logistics/storages/{storageId}/addresses", Method.POST, null, "Save external address", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_ADDRESS_UPDATE("/api/v1/logistics/storages/{storageId}/addresses/{id}", Method.PUT, null, "Edit external address", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    LOGISTICS_ADDRESS_DELETE("/api/v1/logistics/storages/{storageId}/addresses/{id}", Method.DELETE, null, "Deactivate external address", null, null, null),

    SERVICE_ASSETS_RESPONSIBLE("/api/v1/service-dashboards/{serviceId}/assets/responsible/by-ids", Method.PUT, null,
            "Set responsible person on selected service assets", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SERVICE_RESPONSIBLE_CANDIDATES("/api/v1/service-dashboards/{serviceId}/responsible-candidates", Method.GET, null,
            "Responsible candidates from all locations", null, new TypeReference<Map<String,Object>>() {}, null),
    SERVICE_ASSETS_EXPORT("/api/v1/service-dashboards/{serviceId}/assets/export", Method.GET, null,
            "Export both assignment fields", null, null, null),

    EQUIPMENT_SERVICE_PREVIEW("/api/v1/equipment-service-requests/preview", Method.POST, null, "Preview eligible equipment", new TypeReference<Map<String,Object>>() {}, new TypeReference<List<Map<String,Object>>>() {}, null),
    EQUIPMENT_SERVICE_CREATE("/api/v1/equipment-service-requests", Method.POST, null, "Request service marking", new TypeReference<Map<String,Object>>() {}, new TypeReference<List<Map<String,Object>>>() {}, null),
    EQUIPMENT_SERVICE_LIST("/api/v1/equipment-service-requests", Method.GET, null, "List service requests", null, new TypeReference<Map<String,Object>>() {}, null),
    EQUIPMENT_SERVICE_GET("/api/v1/equipment-service-requests/{id}", Method.GET, null, "Read service request", null, new TypeReference<Map<String,Object>>() {}, null),
    EQUIPMENT_SERVICE_DECIDE("/api/v1/equipment-service-requests/decisions", Method.PUT, null, "Decide service requests", new TypeReference<Map<String,Object>>() {}, new TypeReference<List<Map<String,Object>>>() {}, null),
    EQUIPMENT_SERVICE_CANCEL("/api/v1/equipment-service-requests/cancel", Method.PUT, null, "Cancel service requests", new TypeReference<Map<String,Object>>() {}, new TypeReference<List<Map<String,Object>>>() {}, null),
    EQUIPMENT_SERVICE_FREE("/api/v1/equipment-service-requests/free-equipment", Method.GET, null, "Free equipment of all locations", null, new TypeReference<Map<String,Object>>() {}, null),
    EQUIPMENT_SERVICE_HIDE("/api/v1/equipment-service-requests/not-mine", Method.POST, null, "Mark not mine", new TypeReference<Map<String,Object>>() {}, null, null),
    EQUIPMENT_SERVICE_RESTORE("/api/v1/equipment-service-requests/not-mine/remove", Method.POST, null, "Restore not mine", new TypeReference<Map<String,Object>>() {}, null, null),
    EQUIPMENT_SERVICE_CLAIM("/api/v1/equipment-service-requests/claim", Method.POST, null, "Claim free equipment", new TypeReference<Map<String,Object>>() {}, null, null),
    SERVICE_CATEGORIES_LIST("/api/v1/services/{serviceId}/categories", Method.GET, null, "Read categories owned by service", null, new TypeReference<Map<String,Object>>() {}, null),
    SERVICE_CATEGORY_CREATE("/api/v1/services/{serviceId}/categories", Method.POST, null, "Create service category", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SERVICE_CATEGORY_UPDATE("/api/v1/services/{serviceId}/categories/{id}", Method.PUT, null, "Rename service category", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SERVICE_CATEGORY_DELETE("/api/v1/services/{serviceId}/categories/{id}", Method.DELETE, null, "Delete owned service category", null, null, null),
    SERVICE_CATEGORY_ASSIGN("/api/v1/services/{serviceId}/categories/equipment", Method.PUT, null, "Assign service category to marked equipment", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    EQUIPMENT_UPDATE("/api/v1/equipment/{id}", Method.PUT, null, "Edit equipment multipart", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SERVICE_EQUIPMENT_OVERVIEW("/api/v1/service-dashboards/{serviceId}/overview", Method.GET, null, "Service asset counters and locations", null, new TypeReference<Map<String,Object>>() {}, null),
    SERVICE_EQUIPMENT_ASSETS("/api/v1/service-dashboards/{serviceId}/assets", Method.GET, null, "Own and marked service assets", null, new TypeReference<Map<String,Object>>() {}, null),

    SUPPLIER_INVOICE_LIST("/api/v1/supplier-invoices", Method.GET, null, "Supplier invoice registry", null, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_CREATE("/api/v1/supplier-invoices", Method.POST, null, "Create supplier invoice multipart", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_GET("/api/v1/supplier-invoices/{id}", Method.GET, null, "Read supplier invoice", null, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_UPDATE("/api/v1/supplier-invoices/{id}", Method.PUT, null, "Edit supplier invoice", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_DELETE("/api/v1/supplier-invoices/{id}", Method.DELETE, null, "Delete draft", null, null, null),
    SUPPLIER_INVOICE_DUPLICATE("/api/v1/supplier-invoices/duplicate", Method.GET, null, "Find duplicate supplier and number", null, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_ENTER("/api/v1/supplier-invoices/{id}/enter", Method.POST, null, "Enter draft", null, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_CLOSE("/api/v1/supplier-invoices/{id}/close", Method.POST, null, "Close invoice", null, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_REOPEN("/api/v1/supplier-invoices/{id}/reopen", Method.POST, null, "Reopen with reason", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_CANCEL("/api/v1/supplier-invoices/{id}/cancel", Method.POST, null, "Cancel invoice", null, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_POSITIONS("/api/v1/supplier-invoices/{id}/positions", Method.PUT, null, "Edit reopened positions", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_IDENTIFY("/api/v1/supplier-invoices/{id}/lines/{lineId}/item", Method.PUT, null, "Identify original document line", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_CANDIDATES("/api/v1/supplier-invoices/{id}/lines/{lineId}/candidates", Method.GET, null, "Uncovered receipt candidates", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    SUPPLIER_INVOICE_MATCH("/api/v1/supplier-invoices/{id}/lines/{lineId}/matches", Method.PUT, null, "Match invoice line", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_UNLINK("/api/v1/supplier-invoices/{id}/matches/{matchId}", Method.DELETE, null, "Release matched amount", null, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_INVOICE_HISTORY("/api/v1/supplier-invoices/{id}/history", Method.GET, null, "Invoice audit events", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    SUPPLIER_INVOICE_SUGGESTIONS("/api/v1/supplier-invoices/suggestions", Method.POST, null, "Suggest same supplier receipts", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    SUPPLIER_RECEIPT_DOCUMENTS("/api/v1/relocations/{id}/documents", Method.GET, null, "Receipt coverage and invoice links", null, new TypeReference<Map<String,Object>>() {}, null),
    KIT_SPECIFICATION_CREATE_VERSION("/api/v1/equipment/kits/specifications", Method.POST, null, "Save kit template version", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    KIT_SPECIFICATION_VERSION("/api/v1/equipment/kits/specifications/{id}/versions/{version}", Method.GET, null, "Read kit template version", null, new TypeReference<Map<String,Object>>() {}, null),
    KIT_SPECIFICATION_ARCHIVE("/api/v1/equipment/kits/specifications/archive", Method.POST, null, "Archive owned kit template", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),
    KIT_RECEIVE_PENDING_PART("/api/v1/equipment/kits/{id}/pending-parts/{partId}/receive", Method.POST, null, "Receive pending part into the same kit", new TypeReference<Map<String,Object>>() {}, new TypeReference<Map<String,Object>>() {}, null),

    EXPENSE_WRITE_OFF_LIST("/api/v1/expense-write-offs", Method.GET, null,
            "Expense write-off journal and filtered totals", null, new TypeReference<Map<String, Object>>() {}, null),
    EXPENSE_WRITE_OFF_CREATE("/api/v1/expense-write-offs", Method.POST, null,
            "Create expense write-off (multipart request + files)", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    EXPENSE_WRITE_OFF_GET("/api/v1/expense-write-offs/{id}", Method.GET, null,
            "Read expense write-off in location", null, new TypeReference<Map<String, Object>>() {}, null),
    EXPENSE_WRITE_OFF_UPDATE("/api/v1/expense-write-offs/{id}", Method.PUT, null,
            "Replace expense write-off and stock movement", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    EXPENSE_WRITE_OFF_DELETE("/api/v1/expense-write-offs/{id}", Method.DELETE, null,
            "Delete expense write-off and restore stock", null, null, null),
    EXPENSE_WRITE_OFF_EXPORT("/api/v1/expense-write-offs/export", Method.GET, null,
            "Export filtered expense write-offs", null, null, null),
    EXPENSE_WRITE_OFF_FILE("/api/v1/expense-write-offs/{id}/files/{fileId}", Method.GET, null,
            "Read expense attachment", null, null, null),

    LOCATION_REQUEST_GROUPS("/api/v1/location-requests/groups", Method.GET, null,
            "Internal request groups", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    LOCATION_REQUEST_SUPPLIERS("/api/v1/location-requests/suppliers", Method.GET, null,
            "Suppliers within requester group", null, new TypeReference<List<SimpleEntityResponse>>() {}, null),
    LOCATION_REQUEST_SOURCES("/api/v1/location-requests/sources", Method.GET, null,
            "Requester stock and supplier free stock", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    LOCATION_REQUEST_LIST("/api/v1/location-requests", Method.GET, null,
            "Scoped incoming/outgoing requests", null, new TypeReference<Map<String, Object>>() {}, null),
    LOCATION_REQUEST_CREATE_BATCH("/api/v1/location-requests/batch", Method.POST, null,
            "Atomic batch of internal requests", new TypeReference<Map<String, Object>>() {}, new TypeReference<List<Map<String, Object>>>() {}, null),
    LOCATION_REQUEST_GET("/api/v1/location-requests/{id}", Method.GET, null,
            "Persisted internal request", null, new TypeReference<Map<String, Object>>() {}, null),
    LOCATION_REQUEST_CANCEL("/api/v1/location-requests/{id}/cancel?storageId={storageId}", Method.PUT, null,
            "Cancel owned internal request", null, new TypeReference<Map<String, Object>>() {}, null),
    LOCATION_REQUEST_CLOSE("/api/v1/location-requests/{id}/close?storageId={storageId}", Method.PUT, null,
            "Close declined internal request", null, new TypeReference<Map<String, Object>>() {}, null),
    LOCATION_REQUEST_DECLINE("/api/v1/location-requests/{id}/decline?storageId={storageId}", Method.PUT, null,
            "Decline internal request with reason", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    LOCATION_REQUEST_COMMENTS("/api/v1/location-requests/{id}/comments", Method.GET, null,
            "Read internal request comments", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    LOCATION_REQUEST_ADD_COMMENT("/api/v1/location-requests/{id}/comments", Method.POST, null,
            "Comment on internal request", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),

    RESOURCE_CHANGE_CREATE("/api/v1/resource-change-requests", Method.POST, null,
            "Propose resource via multipart JSON request", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    RESOURCE_CHANGE_LIST("/api/v1/resource-change-requests", Method.GET, null,
            "List resource proposals", null, new TypeReference<Map<String, Object>>() {}, null),
    RESOURCE_CHANGE_GET("/api/v1/resource-change-requests/{id}", Method.GET, null,
            "Read resource proposal and snapshots", null, new TypeReference<Map<String, Object>>() {}, null),
    RESOURCE_CHANGE_APPLY("/api/v1/resource-change-requests/{id}/apply", Method.POST, null,
            "Approve resource proposal", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    RESOURCE_CHANGE_REJECT("/api/v1/resource-change-requests/{id}/reject", Method.POST, null,
            "Reject resource proposal", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    RESOURCE_CHANGE_CANCEL("/api/v1/resource-change-requests/{id}/cancel", Method.PUT, null,
            "Cancel owned resource proposal", null, new TypeReference<Map<String, Object>>() {}, null),
    TECH_MAP_CHANGE_CREATE("/api/v1/tech-map-change-requests", Method.POST, null,
            "Propose tech map using full form snapshot", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    TECH_MAP_CHANGE_LIST("/api/v1/tech-map-change-requests", Method.GET, null,
            "List tech map proposals", null, new TypeReference<Map<String, Object>>() {}, null),
    TECH_MAP_CHANGE_GET("/api/v1/tech-map-change-requests/{id}", Method.GET, null,
            "Read tech map proposal and snapshots", null, new TypeReference<Map<String, Object>>() {}, null),
    TECH_MAP_CHANGE_APPLY("/api/v1/tech-map-change-requests/{id}/apply", Method.POST, null,
            "Approve tech map proposal", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    TECH_MAP_CHANGE_REJECT("/api/v1/tech-map-change-requests/{id}/reject", Method.POST, null,
            "Reject tech map proposal", new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    TECH_MAP_CHANGE_CANCEL("/api/v1/tech-map-change-requests/{id}/cancel", Method.PUT, null,
            "Cancel owned tech map proposal", null, new TypeReference<Map<String, Object>>() {}, null),

    LOW_VALUE_WRITE_OFF_CREATE("/api/v1/storages/inventory/low-value-resources/write-off", Method.POST,
            null, "Write off low-value resources", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    LOW_VALUE_WRITE_OFF_LIST("/api/v1/storages/inventory/low-value-resources", Method.GET,
            null, "Low-value write-off history", null, new TypeReference<Map<String, Object>>() {}, null),
    LOW_VALUE_WRITE_OFF_EXPORT("/api/v1/storages/inventory/low-value-resources/export", Method.GET,
            null, "Export filtered low-value write-off history as XLSX", null, new TypeReference<byte[]>() {}, null),
    LOW_VALUE_WRITE_OFF_GET("/api/v1/storages/inventory/low-value-resources/{id}?storageId={storageId}", Method.GET,
            null, "Get low-value write-off", null, new TypeReference<Map<String, Object>>() {}, null),
    LOW_VALUE_WRITE_OFF_UPDATE("/api/v1/storages/inventory/low-value-resources/{id}", Method.PUT,
            null, "Update low-value write-off", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    LOW_VALUE_WRITE_OFF_DELETE("/api/v1/storages/inventory/low-value-resources/{id}?storageId={storageId}", Method.DELETE,
            null, "Cancel low-value write-off and restore stock", null, null, null),
    LOW_VALUE_STORAGE_ITEMS("/api/v1/storages/{id}/storage-item", Method.GET,
            null, "Available low-value resources", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    STORAGE_INVENTORY_ITEM_BY_RESOURCE("/api/v1/storages/{id}/inventory?resourceId={resourceId}", Method.GET,
            null, "Exact inventory item including zero stock", null, new TypeReference<StorageItemResponse>() {}, null),

    // Movement document flow: ledger entries, receipts and commercial documents.
    VIRTUAL_STORAGE_LIST("/api/v1/virtual-storage", Method.GET, null,
            "List ledger entries", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    VIRTUAL_STORAGE_CREATE("/api/v1/virtual-storage", Method.POST, null,
            "Track ledger resource", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    VIRTUAL_STORAGE_ARCHIVE("/api/v1/virtual-storage/{id}/archive", Method.POST, null,
            "Archive ledger entry", null, new TypeReference<Map<String, Object>>() {}, null),
    VIRTUAL_RECEIPT_CREATE("/api/v1/virtual-storage/{id}/receipts", Method.POST, null,
            "Add ledger receipt", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    VIRTUAL_RECEIPT_DELETE("/api/v1/virtual-storage/{id}/receipts/{receiptId}", Method.DELETE,
            null, "Delete ledger receipt", null, null, null),
    COMMERCIAL_DOCUMENT_LIST("/api/v1/virtual-storage/commercial-documents", Method.GET,
            null, "List commercial documents", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    COMMERCIAL_DOCUMENT_CREATE("/api/v1/virtual-storage/commercial-documents", Method.POST,
            null, "Create commercial document (multipart request + files)",
            new TypeReference<Map<String, Object>>() {}, new TypeReference<Map<String, Object>>() {}, null),
    COMMERCIAL_DOCUMENT_DELETE("/api/v1/virtual-storage/commercial-documents/{id}", Method.DELETE,
            null, "Delete commercial document", null, null, null),
    COMMERCIAL_DOCUMENT_UNCOVERED_RECEIPTS(
            "/api/v1/virtual-storage/commercial-documents/uncovered-receipts", Method.GET,
            null, "List uncovered receipts", null, new TypeReference<List<Map<String, Object>>>() {}, null),

    PLANNING_RESOURCE_LIST("/api/v1/planning/resources?storageId={storageId}", Method.GET, null,
            "List resources and their final tech maps", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_RESOURCE_FINISHED_PRODUCTS_UPDATE("/api/v1/planning/resources/finished-products?storageId={storageId}",
            Method.PUT, null, "Set finished products for a location", new TypeReference<Map<String, Object>>() {},
            new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_OPERATION_LIST("/api/v1/planning/production-operations?storageId={storageId}", Method.GET, null,
            "List active planning operations", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_OPERATION_SAVE("/api/v1/planning/production-operations?storageId={storageId}", Method.POST, null,
            "Save a planning operation version", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    PLANNING_OPERATION_DELETE("/api/v1/planning/production-operations/{id}?storageId={storageId}", Method.DELETE,
            null, "Delete a planning operation", null, null, null),
    PLANNING_EQUIPMENT_CONFIGURE("/api/v1/planning/equipment/configurations?storageId={storageId}", Method.POST,
            null, "Save planning equipment configurations", new TypeReference<List<Map<String, Object>>>() {},
            new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_EQUIPMENT_CONFIGURATION_DELETE(
            "/api/v1/planning/equipment/{id}/configurations?storageId={storageId}", Method.DELETE,
            null, "Delete planning equipment configuration", null, null, null),
    PLANNING_SHIFT_LIST("/api/v1/planning/shifts?storageId={storageId}", Method.GET, null,
            "List active planning shifts", null, new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_SHIFT_DAY("/api/v1/planning/shifts/{id}/day?storageId={storageId}&shiftKey={date}", Method.GET,
            null, "Read planning shift hours and staff for a date", null,
            new TypeReference<Map<String, Object>>() {}, null),
    PLANNING_SHIFT_SAVE("/api/v1/planning/shifts?storageId={storageId}", Method.POST, null,
            "Save a planning shift", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    PLANNING_SHIFT_DELETE("/api/v1/planning/shifts/{id}?storageId={storageId}", Method.DELETE,
            null, "Delete a planning shift", new TypeReference<Map<String, Object>>() {}, null, null),
    PLANNING_SHIFT_ASSIGN("/api/v1/planning/shifts/{id}/assignment?storageId={storageId}", Method.POST,
            null, "Save planning shift staff assignments", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    PLANNING_SHIFT_SCHEDULE_SAVE("/api/v1/planning/shifts/schedules?storageId={storageId}&month={month}",
            Method.POST, null, "Save the month shift schedule", new TypeReference<List<Map<String, Object>>>() {},
            new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_STAFF_SCHEDULE_SAVE("/api/v1/planning/staff/schedules?storageId={storageId}&month={month}",
            Method.POST, null, "Save staff schedules for the month", new TypeReference<List<Map<String, Object>>>() {},
            new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_TARGET_SAVE("/api/v1/planning/production-target-metrics?storageId={storageId}&month={month}",
            Method.POST, null, "Save monthly planning targets", new TypeReference<Map<String, Object>>() {},
            new TypeReference<List<Map<String, Object>>>() {}, null),
    PLANNING_PLAN_CREATE("/api/v1/planning/plans?storageId={storageId}", Method.POST, null,
            "Create a production schedule plan", new TypeReference<Map<String, Object>>() {},
            new TypeReference<Map<String, Object>>() {}, null),
    PLANNING_PLAN_READ("/api/v1/planning/plans/{id}?storageId={storageId}", Method.GET, null,
            "Read the latest version of a production schedule plan", null,
            new TypeReference<Map<String, Object>>() {}, null),
    PLANNING_PLAN_SOLVE("/api/v1/planning/plans/{id}/solve?storageId={storageId}", Method.POST, null,
            "Start solving a production schedule plan", null, new TypeReference<Map<String, Object>>() {}, null),
    PLANNING_PLAN_CANCEL("/api/v1/planning/plans/{id}/cancel?storageId={storageId}", Method.POST, null,
            "Cancel an active production schedule solve", null, null, null),
    PLANNING_PLAN_EXPORT("/api/v1/planning/plans/{id}/export?storageId={storageId}", Method.GET, null,
            "Export the production schedule to Excel", null, null, null),
    PLANNING_PLAN_DELETE("/api/v1/planning/plans/{id}?storageId={storageId}", Method.DELETE, null,
            "Delete a production schedule plan", null, null, null),

    // ========================================
    // ORDER ENDPOINTS
    // ========================================

    ORDER_GET_PAGE(
            "/api/v1/orders",
            Method.GET,
            "schemas/orders/order-paged-list-schema.json",
            "Get orders page",
            null,
            new TypeReference<PagedOrderResponse>() {},
            null
    ),

    ORDER_GET_BY_ID(
            "/api/v1/orders/{id}",
            Method.GET,
            "schemas/orders/order-response-schema.json",
            "Get order by id",
            null,
            new TypeReference<OrderResponse>() {},
            null
    ),

    ORDER_POST_CREATE(
            "/api/v1/orders",
            Method.POST,
            "schemas/orders/order-response-schema.json",
            "Create order",
            new TypeReference<OrderRequest>() {},
            new TypeReference<OrderResponse>() {},
            "CREATE_ORDER"
    ),

    ORDER_POST_PARCEL("/api/v1/orders/{id}/parcel", Method.POST, null,
            "Pack owned order for delivery", new TypeReference<Map<String,Object>>() {},
            new TypeReference<Map<String,Object>>() {}, null),
    ORDER_GET_PARCELS("/api/v1/orders/{id}/parcels", Method.GET, null,
            "Read order parcels", null, new TypeReference<List<Map<String,Object>>>() {}, null),
    PARCEL_POST_RECEIVE("/api/v1/parcels/by-token/{token}/receive", Method.POST, null,
            "Receive parcel at owned location", new TypeReference<Map<String,Object>>() {},
            new TypeReference<Map<String,Object>>() {}, null),
    PARCEL_POST_DELIVER("/api/v1/parcels/by-token/{token}/deliver", Method.POST, null,
            "Complete own parcel delivery", null, new TypeReference<Map<String,Object>>() {}, null),
    ORDER_POST_MERGE(
            "/api/v1/orders/merge", Method.POST,
            "schemas/orders/order-response-schema.json", "Merge orders for one requester and destination",
            new TypeReference<OrderMergeRequest>() {}, new TypeReference<OrderResponse>() {}, null
    ),

    ORDER_PUT_UPDATE(
            "/api/v1/orders/{id}",
            Method.PUT,
            "schemas/orders/order-response-schema.json",
            "Update order",
            new TypeReference<OrderRequest>() {},
            new TypeReference<OrderResponse>() {},
            "UPDATE_ORDER"
    ),

    ORDER_PUT_CANCEL(
            "/api/v1/orders/{id}/cancel?storageId={storageId}",
            Method.PUT,
            "schemas/orders/order-response-schema.json",
            "Cancel order",
            null,
            new TypeReference<OrderResponse>() {},
            null
    ),

    ORDER_PUT_TAKE_TO_WORK(
            "/api/v1/orders/{id}/take-to-work?storageId={storageId}",
            Method.PUT,
            "schemas/orders/order-response-schema.json",
            "Take order to work",
            null,
            new TypeReference<OrderResponse>() {},
            null
    ),

    ORDER_PUT_READY_TO_DELIVER(
            "/api/v1/orders/{id}/ready-to-deliver?storageId={storageId}",
            Method.PUT,
            "schemas/orders/order-response-schema.json",
            "Mark order ready to deliver",
            null,
            new TypeReference<OrderResponse>() {},
            null
    ),

    ORDER_PUT_MARK_DONE(
            "/api/v1/orders/{id}/mark-done?storageId={storageId}",
            Method.PUT,
            "schemas/orders/order-response-schema.json",
            "Mark order done",
            null,
            new TypeReference<OrderResponse>() {},
            null
    ),

    ORDER_GET_AVAILABILITY(
            "/api/v1/orders/{id}/availability?storageId={storageId}",
            Method.GET,
            null,
            "Get order resource availability",
            null,
            new TypeReference<List<OrderAvailabilityResponse>>() {},
            null
    ),

    ORDER_GET_GATHERING_LOCATIONS(
            "/api/v1/orders/{id}/gathering-locations?storageId={storageId}",
            Method.GET,
            null,
            "Get gathering location candidates",
            null,
            new TypeReference<List<SimpleEntityResponse>>() {},
            null
    ),

    ORDER_PUT_GATHERING_STORAGE(
            "/api/v1/orders/{id}/gathering-storage?storageId={storageId}",
            Method.PUT,
            "schemas/orders/order-response-schema.json",
            "Set order gathering storage",
            new TypeReference<GatheringStorageRequest>() {},
            new TypeReference<OrderResponse>() {},
            null
    ),

    ORDER_GET_BOOKINGS(
            "/api/v1/orders/{id}/bookings",
            Method.GET,
            "schemas/orders/booking-response-list-schema.json",
            "Get order bookings",
            null,
            new TypeReference<List<BookingResponse>>() {},
            null
    ),

    ORDER_POST_BOOKING(
            "/api/v1/orders/{id}/bookings?storageId={storageId}",
            Method.POST,
            "schemas/orders/booking-response-schema.json",
            "Book resource for order",
            new TypeReference<BookingRequest>() {},
            new TypeReference<BookingResponse>() {},
            "CREATE_ORDER_BOOKING"
    ),

    ORDER_DELETE_BOOKING(
            "/api/v1/orders/{id}/bookings/{bookingId}?storageId={storageId}",
            Method.DELETE,
            null,
            "Release order booking",
            null,
            new TypeReference<Void>() {},
            null
    ),

    ORDER_PUT_BOOKING_PREPARED(
            "/api/v1/orders/{id}/bookings/{bookingId}/prepared",
            Method.PUT,
            "schemas/orders/booking-response-schema.json",
            "Set booking prepared flag",
            new TypeReference<PreparedRequest>() {},
            new TypeReference<BookingResponse>() {},
            null
    ),

    ORDER_PUT_BOOKINGS_PREPARED(
            "/api/v1/orders/{id}/bookings/prepared",
            Method.PUT,
            "schemas/orders/booking-response-list-schema.json",
            "Set prepared for all order bookings",
            new TypeReference<PreparedRequest>() {},
            new TypeReference<List<BookingResponse>>() {},
            null
    ),

    ORDER_GET_COMMENTS(
            "/api/v1/orders/{id}/comments",
            Method.GET,
            null,
            "Get order comments",
            null,
            new TypeReference<List<OrderCommentResponse>>() {},
            null
    ),

    ORDER_POST_COMMENT(
            "/api/v1/orders/{id}/comments",
            Method.POST,
            null,
            "Add order comment",
            new TypeReference<OrderCommentRequest>() {},
            new TypeReference<OrderCommentResponse>() {},
            "CREATE_ORDER_COMMENT"
    ),

    ORDER_POST_COMMENTS_READ(
            "/api/v1/orders/{id}/comments/read",
            Method.POST,
            null,
            "Mark order comments read",
            null,
            new TypeReference<Void>() {},
            null
    ),

    ORDER_GET_LINKED_PRODUCTION_ORDERS(
            "/api/v1/orders/{id}/production-orders",
            Method.GET,
            null,
            "Get production orders linked to an order",
            null,
            null,
            null
    ),

    ORDER_GET_ATTACHABLE_PRODUCTION_ORDERS(
            "/api/v1/orders/{id}/attachable-production-orders?storageId={storageId}",
            Method.GET,
            null,
            "Get production orders that can cover an order shortfall",
            null,
            null,
            null
    ),

    ORDER_GET_SHORTFALL(
            "/api/v1/orders/{id}/shortfall?storageId={storageId}",
            Method.GET,
            null,
            "Get uncovered order quantities",
            null,
            null,
            null
    ),

    ORDER_GET_RELOCATION_TASKS(
            "/api/v1/orders/{id}/relocation-tasks",
            Method.GET,
            null,
            "Get relocation tasks linked to an order",
            null,
            new TypeReference<List<OrderRelocationTaskResponse>>() {},
            null
    ),

    ORDER_POST_RELOCATION_TASK(
            "/api/v1/orders/{id}/relocation-tasks?storageId={storageId}",
            Method.POST,
            null,
            "Create an order relocation task",
            new TypeReference<OrderRelocationTaskRequest>() {},
            new TypeReference<OrderRelocationTaskResponse>() {},
            "CREATE_ORDER_RELOCATION_TASK"
    ),

    ORDER_PUT_CANCEL_RELOCATION_TASK(
            "/api/v1/orders/{id}/relocation-tasks/{taskId}/cancel?storageId={storageId}",
            Method.PUT,
            null,
            "Cancel an order relocation task",
            null,
            new TypeReference<OrderRelocationTaskResponse>() {},
            null
    ),

    ORDER_GET_RELOCATION_TASKS_BY_STORAGES(
            "/api/v1/orders/relocation-tasks",
            Method.GET,
            null,
            "Get active order relocation tasks for source storages",
            null,
            new TypeReference<List<OrderRelocationTaskResponse>>() {},
            null
    ),

    ORDER_GET_RELOCATION_TASKS_ACTIVE_COUNT(
            "/api/v1/orders/relocation-tasks/active-count",
            Method.GET,
            null,
            "Count active order relocation tasks for source storages",
            null,
            new TypeReference<Long>() {},
            null
    ),

    // ========================================
    // NOTIFICATION ENDPOINTS
    // ========================================

    NOTIFICATION_GET_PAGE(
            "/api/v1/notifications",
            Method.GET,
            null,
            "Get notifications page",
            null,
            new TypeReference<PagedNotificationResponse>() {},
            null
    ),

    NOTIFICATION_TEMPLATE_GET_ALL(
            "/api/v1/notifications/templates",
            Method.GET,
            null,
            "Get all notification templates",
            null,
            new TypeReference<List<NotificationTemplateResponse>>() {},
            null
    ),

    NOTIFICATION_RECIPIENT_GET_ALL(
            "/api/v1/notifications/recipients",
            Method.GET,
            null,
            "Get all notification recipients",
            null,
            new TypeReference<List<NotificationRecipientResponse>>() {},
            null
    ),

    NOTIFICATION_RECIPIENT_GET_BY_ID(
            "/api/v1/notifications/recipients/{id}",
            Method.GET,
            null,
            "Get notification recipient by id",
            null,
            new TypeReference<NotificationRecipientResponse>() {},
            null
    ),

    NOTIFICATION_RECIPIENT_CREATE(
            "/api/v1/notifications/recipients",
            Method.POST,
            null,
            "Create notification recipient",
            new TypeReference<NotificationRecipientRequest>() {},
            new TypeReference<NotificationRecipientResponse>() {},
            "CREATE_NOTIFICATION_RECIPIENT"
    ),

    NOTIFICATION_RECIPIENT_UPDATE(
            "/api/v1/notifications/recipients/{id}",
            Method.PUT,
            null,
            "Update notification recipient",
            new TypeReference<NotificationRecipientRequest>() {},
            new TypeReference<NotificationRecipientResponse>() {},
            "UPDATE_NOTIFICATION_RECIPIENT"
    ),

    NOTIFICATION_SUBSCRIPTION_GET_PAGE(
            "/api/v1/notifications/subscriptions",
            Method.GET,
            null,
            "Get notification subscriptions page",
            null,
            new TypeReference<PagedNotificationSubscriptionResponse>() {},
            null
    ),

    NOTIFICATION_SUBSCRIPTION_SAVE(
            "/api/v1/notifications/subscriptions",
            Method.POST,
            null,
            "Save notification subscription",
            new TypeReference<NotificationSubscriptionRequest>() {},
            new TypeReference<NotificationSubscriptionResponse>() {},
            "SAVE_NOTIFICATION_SUBSCRIPTION"
    ),

    NOTIFICATION_SUBSCRIPTION_DELETE(
            "/api/v1/notifications/subscriptions",
            Method.DELETE,
            null,
            "Remove notification subscription",
            new TypeReference<RemoveNotificationSubscriptionRequest>() {},
            new TypeReference<Void>() {},
            "DELETE_NOTIFICATION_SUBSCRIPTION"
    ),

    NOTIFICATION_BROWSER_GET(
            "/api/v1/notifications/browser-notifications",
            Method.GET,
            null,
            "Get pending browser push notifications",
            null,
            new TypeReference<List<PushNotificationResponse>>() {},
            null
    ),

    NOTIFICATION_MY_GET(
            "/api/v1/notifications/my",
            Method.GET,
            null,
            "Get current user notification configuration",
            null,
            new TypeReference<UserNotificationConfigResponse>() {},
            null
    ),

    NOTIFICATION_MY_SUBSCRIBE(
            "/api/v1/notifications/my",
            Method.POST,
            null,
            "Subscribe current user to a notification template",
            new TypeReference<NotificationSubscriptionRequest>() {},
            new TypeReference<Void>() {},
            "SUBSCRIBE_MY_NOTIFICATION"
    ),

    NOTIFICATION_MY_UNSUBSCRIBE(
            "/api/v1/notifications/my",
            Method.DELETE,
            null,
            "Unsubscribe current user from a notification template",
            new TypeReference<RemoveNotificationSubscriptionRequest>() {},
            new TypeReference<Void>() {},
            "UNSUBSCRIBE_MY_NOTIFICATION"
    ),

    // ========================================
    // RESOURCE USER BUNDLES
    // ========================================

    RESOURCE_USER_BUNDLES_GET(
            "/api/v1/resources/user-bundles?storageId={storageId}",
            Method.GET,
            null,
            "Get user resource bundles",
            null,
            new TypeReference<List<ResourceBundleResponse>>() {},
            null
    ),

    RESOURCE_USER_BUNDLES_POST(
            "/api/v1/resources/user-bundles",
            Method.POST,
            null,
            "Save user resource bundle",
            new TypeReference<Map<String, Object>>() {},
            new TypeReference<Void>() {},
            "SAVE_RESOURCE_USER_BUNDLE"
    ),

    RESOURCE_USER_BUNDLES_DELETE(
            "/api/v1/resources/user-bundles",
            Method.DELETE,
            null,
            "Delete user resource bundle",
            new TypeReference<Map<String, Object>>() {},
            new TypeReference<Void>() {},
            "DELETE_RESOURCE_USER_BUNDLE"
    ),

    // ========================================
    // RESOURCE ENDPOINTS
    // ========================================

    RESOURCE_BATCH_SELECTION_GET(
            "/api/v1/storages/{storageId}/batch-selection-resources",
            Method.GET,
            null,
            "Get resources requiring manual batch selection at a location",
            null,
            new TypeReference<List<Long>>() {},
            null
    ),

    RESOURCE_BATCH_SELECTION_PUT(
            "/api/v1/storages/{storageId}/batch-selection-resources/{resourceId}",
            Method.PUT,
            null,
            "Set manual batch selection for a resource at a location",
            new TypeReference<ResourceBatchSelectionRequest>() {},
            new TypeReference<Void>() {},
            "UPDATE_RESOURCE_BATCH_SELECTION"
    ),

    RESOURCE_GET_ALL(
            "/api/v1/resources",
            Method.GET,
            "schemas/resource-page-schema.json",
            "Get all resources - ",
            null,  // no request body
            new TypeReference<List<ResourceResponse>>() {},  // ✅ Type-safe List
            null
    ),

    RESOURCE_GET_PAGE(
            "/api/v1/resources?size={size}",
            Method.GET,
            "schemas/resource-list-schema.json",
            "Get resources page (limited size)",
            null,
            new TypeReference<List<ResourceResponse>>() {},
            null
    ),

    RESOURCE_CREATE(
            "/api/v1/resources",
            Method.POST,
            "schemas/resource-response-schema.json",
            "Create new resource",
            new TypeReference<ResourceRequest>() {},
            new TypeReference<ResourceResponse>() {},
            "CREATE"
    ),

    RESOURCE_UPDATE_NAME(
            "/api/v1/resources/{id}",
            Method.PUT,
            "schemas/resource-response-schema.json",
            "Update resource name",
            new TypeReference<ResourceRequest>() {},
            new TypeReference<ResourceResponse>() {},
            "UPDATE_NAME"
    ),

    RESOURCE_UPDATE_UNIT(
            "/api/v1/resources/{id}",
            Method.PUT,
            "schemas/resource-response-schema.json",
            "Update resource measurement unit",
            new TypeReference<ResourceRequest>() {},
            new TypeReference<ResourceResponse>() {},
            "UPDATE_UNIT"
    ),

    RESOURCE_UPDATE_NOTES(
            "/api/v1/resources/{id}/notes",
            Method.PATCH,
            "schemas/resource-response-schema.json",
            "Update resource notes (extracts #tags into resource.tags)",
            new TypeReference<UpdateNotesRequest>() {},
            new TypeReference<ResourceResponse>() {},
            "PATCH_RESOURCE_NOTES"
    ),

    RESOURCE_CATEGORY_GET_ALL(
            "/api/v1/resources/categories",
            Method.GET,
            null,
            "Get all resource categories",
            null,
            new TypeReference<List<ResourceCategoryResponse>>() {},
            null
    ),

    APP_CONFIG_GET_ALL(
            "/api/v1/app-config",
            Method.GET,
            null,
            "Get application configuration",
            null,
            new TypeReference<List<Object>>() {},
            null
    ),

    STORAGE_FAVOURITE_RESOURCES_GET(
            "/api/v1/storages/{storageId}/favourite-resources",
            Method.GET,
            null,
            "Get favourite resources for storage",
            null,
            new TypeReference<List<FavouriteResourceResponse>>() {},
            null
    ),

    STORAGE_FAVOURITE_RESOURCES_PUT(
            "/api/v1/storages/{storageId}/favourite-resources",
            Method.PUT,
            null,
            "Save favourite resources for storage",
            new TypeReference<SaveFavouriteResourcesRequest>() {},
            new TypeReference<List<FavouriteResourceResponse>>() {},
            null
    ),

    APP_CONFIG_PRODUCTION_PROCESS_TAGS_GET(
            "/api/v1/app-config/production-process-tags?storageId={storageId}",
            Method.GET,
            null,
            "Get production process tag catalog for storage",
            null,
            new TypeReference<List<String>>() {},
            null
    ),

    APP_CONFIG_TECHNOLOGICAL_MAP_TAGS_GET(
            "/api/v1/app-config/technological-map-tags?storageId={storageId}",
            Method.GET,
            null,
            "Get technological map tag catalog for storage",
            null,
            new TypeReference<List<String>>() {},
            null
    ),

    RESOURCE_GET_BY_ID(
            "/api/v1/resources/{id}",
            Method.GET,
            "schemas/resource-response-schema.json",
            "Get resource by id",
            null,
            new TypeReference<ResourceResponse>() {},
            null
    ),

    RESOURCE_AUTOCOMPLETE(
            "/api/v1/resources/autocomplete",
            Method.GET,
            null,
            "Autocomplete resources",
            null,
            new TypeReference<List<ResourceResponse>>() {},
            null
    ),

    RESOURCE_GET_AVAILABLE_CATEGORIES(
            "/api/v1/resources/available-categories",
            Method.GET,
            null,
            "Get resource categories available for a storage",
            null,
            new TypeReference<List<ResourceCategoryResponse>>() {},
            null
    ),

    /**
     * Catalog for «Керувати обраними» on Plan Execution: PRODUCTION tech-map outputs
     * for {@code storageId}, filtered by resource {@code isActive} (UI: Активні / Архівні).
     */
    RESOURCE_WITH_TECHNOLOGICAL_MAP(
            "/api/v1/resources/with-technological-map",
            Method.GET,
            null,
            "Get production tech-map output resources for storage",
            null,
            new TypeReference<List<ResourceResponse>>() {},
            null
    ),

    RESOURCE_UPLOAD_IMAGE(
            "/api/v1/resources/{id}/image",
            Method.POST,
            null,
            "Upload resource photo (multipart file)",
            null,
            null,
            "UPLOAD_IMAGE"
    ),

    RESOURCE_GET_IMAGE(
            "/api/v1/resources/{id}/image",
            Method.GET,
            null,
            "Stream resource photo",
            null,
            null,
            null
    ),

    RESOURCE_DEACTIVATE(
            "/api/v1/resources/{id}",
            Method.DELETE,
            null,
            "Deactivate (soft delete) resource",
            null,
            null,
            "DEACTIVATE"
    ),

    RESOURCE_UNARCHIVE(
            "/api/v1/resources/unarchive/{id}",
            Method.PUT,
            null,
            "Reactivate (unarchive) resource",
            null,
            null,
            "UNARCHIVE"
    ),

    RESOURCE_PRICE_GET_PAGE(
            "/api/v1/resources-price",
            Method.GET,
            null,
            "Get resource prices page",
            null,
            new TypeReference<List<ResourcePriceResponse>>() {},
            null
    ),

    RESOURCE_PRICE_PUT_UPDATE(
            "/api/v1/resources-price",
            Method.PUT,
            null,
            "Update resource price",
            new TypeReference<ResourcePriceUpdateRequest>() {},
            new TypeReference<ResourcePriceResponse>() {},
            "UPDATE_RESOURCE_PRICE"
    ),

    ALERT_POST_CREATE(
            "/api/v1/alerts",
            Method.POST,
            null,
            "Create storage alert",
            new TypeReference<StorageAlertRequest>() {},
            new TypeReference<StorageAlertResponse>() {},
            "CREATE_ALERT"
    ),

    ALERT_GET_BY_STORAGE(
            "/api/v1/alerts/storage/{storageId}",
            Method.GET,
            null,
            "Get storage alert by storage id",
            null,
            new TypeReference<StorageAlertResponse>() {},
            null
    ),

    ALERT_PUT_UPDATE(
            "/api/v1/alerts/{id}",
            Method.PUT,
            null,
            "Update storage alert",
            new TypeReference<StorageAlertRequest>() {},
            new TypeReference<StorageAlertResponse>() {},
            "UPDATE_ALERT"
    ),

    ALERT_DELETE(
            "/api/v1/alerts/{id}",
            Method.DELETE,
            null,
            "Delete storage alert",
            null,
            null,
            "DELETE_ALERT"
    ),

    ALERT_GET_BY_ID(
            "/api/v1/alerts/{id}",
            Method.GET,
            null,
            "Get storage alert by id",
            null,
            new TypeReference<StorageAlertResponse>() {},
            null
    ),

    // ========================================
    // MEASUREMENT UNIT ENDPOINTS
    // ========================================
    MEASUREMENT_UNIT_GET_ALL(
            "/api/v1/measurement-unit",
            Method.GET,
            "schemas/measurement-unit-list-schema.json",
            "Get all measurement units",
            null,
            new TypeReference<List<MeasurementUnitResponse>>() {},
            null
    ),

    MEASUREMENT_UNIT_POST_CREATE(
            "/api/v1/measurement-unit",
            Method.POST,
            "schemas/measurement-unit-schema.json",
            "Create measurement unit",
            new TypeReference<MeasurementUnitResponse>() {},
            new TypeReference<MeasurementUnitResponse>() {},
            "CREATE_MEASUREMENT_UNIT"
    ),

    MEASUREMENT_UNIT_POST_CREATE_INVALID_NAME(
            "/api/v1/measurement-unit",
            Method.POST,
            "schemas/measurement-unit-schema.json",
            "Create measurement unit",
            new TypeReference<MeasurementUnitResponse>() {},
            new TypeReference<MeasurementUnitResponse>() {},
            "CREATE_MEASUREMENT_UNIT"
    ),


    // ========================================
    // TECHNOLOGICAL MAP ENDPOINTS
    // ========================================

    TECH_MAP_GET_ALL(
            "/api/v1/technological-maps",
            Method.GET,
            "schemas/technological-maps/technological-map-response-list-schema.json",
            "Get all technological maps",
            null,
            new TypeReference<List<TechnologicalMapResponse>>() {},  // ✅ Type-safe List
            null
    ),

    TECH_MAP_GET_BY_STORAGE(
            "/api/v1/technological-maps?storageIds={storageId}&size=100",
            Method.GET,
            "schemas/technological-maps/technological-map-response-list-schema.json",
            "Get technological maps filtered by storage",
            null,
            new TypeReference<List<TechnologicalMapResponse>>() {},
            null
    ),

    TECH_MAP_GET_BY_STORAGE_AND_NAME(
            "/api/v1/technological-maps?storageIds={storageId}&name={name}&size=10",
            Method.GET,
            "schemas/technological-maps/technological-map-response-list-schema.json",
            "Get technological maps filtered by storage and name",
            null,
            new TypeReference<List<TechnologicalMapResponse>>() {},
            null
    ),

    TECH_MAP_CREATE(
            "/api/v1/technological-maps",
            Method.POST,
            "schemas/technological-maps/technological-map-response-schema.json",
            "Create technological map",
            new TypeReference<TechnologicalMapRequest>() {},
            new TypeReference<TechnologicalMapResponse>() {},
            "CREATE_TECH_MAP"
    ),

    TECH_MAP_UPDATE_NAME(
            "/api/v1/technological-maps/{id}",
            Method.PUT,
            "schemas/technological-maps/technological-map-update-response-schema.json",
            "Update technological map (resource references; read display metadata via GET)",
            new TypeReference<TechnologicalMapRequest>() {},
            new TypeReference<TechnologicalMapResponse>() {},
            "UPDATE_TECH_MAP_NAME"
    ),

    TECH_MAP_DEACTIVATE(
            "/api/v1/technological-maps/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Deactivate (archive) technological map",
            null,
            null,
            null
    ),

    TECH_MAP_GET_ACTIVE_BY_STORAGE_AND_NAME(
            "/api/v1/technological-maps?storageIds={storageId}&name={name}&isActive=true&size=10",
            Method.GET,
            "schemas/technological-maps/technological-map-response-list-schema.json",
            "Get active technological maps filtered by storage and name",
            null,
            new TypeReference<List<TechnologicalMapResponse>>() {},
            null
    ),

    TECH_MAP_MODE_GET(
            "/api/v1/technological-maps/mode?storageId={storageId}",
            Method.GET,
            "schemas/technological-maps/storage-technological-map-mode-response-schema.json",
            "Get technological map edit mode for storage",
            null,
            new TypeReference<StorageTechnologicalMapModeResponse>() {},
            null
    ),

    TECH_MAP_MODE_UPDATE(
            "/api/v1/technological-maps/mode",
            Method.PUT,
            "schemas/technological-maps/storage-technological-map-mode-response-schema.json",
            "Update technological map edit mode for storage",
            new TypeReference<StorageTechnologicalMapModeRequest>() {},
            new TypeReference<StorageTechnologicalMapModeResponse>() {},
            null
    ),

    TECH_MAP_GET_BY_ID(
            "/api/v1/technological-maps/{id}?storageId={storageId}",
            Method.GET,
            "schemas/technological-maps/technological-map-response-schema.json",
            "Get technological map by id and storage",
            null,
            new TypeReference<TechnologicalMapResponse>() {},
            null
    ),

    TECH_MAP_CHAIN(
            "/api/v1/technological-maps/{id}/chain", Method.GET,
            "schemas/technological-maps/technological-map-chain-response-schema.json",
            "Get recursive technological map chain", null,
            new TypeReference<com.erp.models.response.TechnologicalMapChainResponse>() {}, null
    ),

    TECH_MAP_GET_LIVE_GLOBAL_PLANS(
            "/api/v1/technological-maps/{id}/global-plans",
            Method.GET,
            null,
            "Get current and future global plans that reference a technological map",
            null,
            new TypeReference<List<GlobalPlanRefResponse>>() {},
            null
    ),

    TECH_MAP_ATTACHMENT_LIST(
            "/api/v1/technological-maps/groups/{groupId}/attachments", Method.GET, null,
            "List attachments shared by all tech map versions", null,
            new TypeReference<List<com.erp.models.response.TechMapAttachmentResponse>>() {}, null
    ),
    TECH_MAP_ATTACHMENT_CREATE(
            "/api/v1/technological-maps/attachments", Method.POST, null,
            "Upload tech map attachment (JSON request and binary file parts)", null,
            new TypeReference<com.erp.models.response.TechMapAttachmentResponse>() {}, null
    ),
    TECH_MAP_ATTACHMENT_FILE(
            "/api/v1/technological-maps/attachments/{id}/file", Method.GET, null,
            "Download original tech map attachment", null, new TypeReference<byte[]>() {}, null
    ),
    TECH_MAP_ATTACHMENT_DELETE(
            "/api/v1/technological-maps/attachments/{id}", Method.DELETE, null,
            "Delete tech map attachment", null, null, null
    ),

    TECH_MAP_GET_VERSIONS(
            "/api/v1/technological-maps/versions/{groupId}?storageId={storageId}",
            Method.GET,
            "schemas/technological-maps/technological-map-response-list-schema.json",
            "Get all versions of a technological map group",
            null,
            new TypeReference<List<TechnologicalMapResponse>>() {},
            null
    ),

    TECH_MAP_PATCH_NOTES(
            "/api/v1/technological-maps/{id}/notes?storageId={storageId}",
            Method.PATCH,
            "schemas/technological-maps/technological-map-response-schema.json",
            "Update technological map notes for storage link",
            new TypeReference<UpdateNotesRequest>() {},
            new TypeReference<TechnologicalMapResponse>() {},
            "PATCH_TECH_MAP_NOTES"
    ),

    TECH_MAP_TAG_STATISTICS_GET(
            "/api/v1/technological-maps/tag-statistics",
            Method.GET,
            null,
            "Get technological map tag statistics",
            null,
            new TypeReference<List<ProductionProcessTagStatisticResponse>>() {},
            null
    ),

    TECH_MAP_CALCULATE_RESOURCE_USAGE(
            "/api/v1/technological-maps/calculate-resource-usage",
            Method.GET,
            "schemas/technological-maps/calculate-resource-usage-response-schema.json",
            "Calculate tech-map resource usage tree",
            null,
            new TypeReference<List<TechnologicalMapResourceUsageResponse>>() {},
            null
    ),

    TECH_MAP_EXPORT_RESOURCE_USAGE(
            "/api/v1/technological-maps/calculate-resource-usage/export",
            Method.POST,
            null,
            "Export tech-map resource usage summary as xlsx",
            new TypeReference<TechnologicalMapUsageExportRequest>() {},
            null,
            null
    ),

    // ========================================
    // STORAGE ENDPOINTS
    // ========================================

    STORAGE_GET_ALL(
            "/api/v1/storages",
            Method.GET,
            "schemas/storages/storage-paged-list-schema.json",
            "Get all storages (paged)",
            null,
            new TypeReference<List<StorageResponse>>() {},
            null
    ),

    STORAGE_GET_SUPPLIER(
            "/api/v1/storages/suppliers",
            Method.GET,
            "schemas/storages/storage-names-list-schema.json",
            "List active suppliers",
            null,
            new TypeReference<List<SimpleEntityResponse>>() {},
            null
    ),

    STORAGE_GET_BY_ID(
            "/api/v1/storages/{id}",
            Method.GET,
            "schemas/storages/storage-response-schema.json",
            "Get storage by id",
            null,
            new TypeReference<StorageResponse>() {},
            null
    ),

    STORAGE_GET_NAMES(
            "/api/v1/storages/names",
            Method.GET,
            "schemas/storages/storage-names-list-schema.json",
            "Get storage names list",
            null,
            new TypeReference<List<StorageResponse>>() {},
            null
    ),

    /**
     * tk-ui send form uses {@code GET /storages/{selectedStorageId}/names} so REGIONS
     * scoping follows the selected workspace, not JWT isAdmin / unscoped /names.
     */
    STORAGE_GET_NAMES_FOR_STORAGE(
            "/api/v1/storages/{storageId}/names",
            Method.GET,
            "schemas/storages/storage-names-list-schema.json",
            "Get storage names in selected-storage visibility context",
            null,
            new TypeReference<List<StorageResponse>>() {},
            null
    ),

    STORAGE_GET_MY_UNITS(
            "/api/v1/storages/names/my-units",
            Method.GET,
            "schemas/storages/storage-names-list-schema.json",
            "Get internal units for current user",
            null,
            new TypeReference<List<StorageResponse>>() {},
            null
    ),

    STORAGE_GET_CREW_UNITS(
            "/api/v1/storages/names/crew-units?storageId={id}",
            Method.GET,
            "schemas/storages/storage-hierarchy-list-schema.json",
            "Get hierarchical units that have crews for member storage",
            null,
            new TypeReference<List<StorageHierarchyResponse>>() {},
            null
    ),

    STORAGE_GET_CREW_NAMES(
            "/api/v1/storages/names/crews?parentId={id}",
            Method.GET,
            "schemas/storages/storage-names-list-schema.json",
            "Get crew names by parent unit",
            null,
            new TypeReference<List<StorageResponse>>() {},
            null
    ),

    CREW_GET_RESOURCE_STOCKS(
            "/api/v1/crews/stocks",
            Method.GET,
            null,
            "Get crew analytics resource stocks (category breakdown)",
            null,
            new TypeReference<List<CrewResourceCategoryStockResponse>>() {},
            null
    ),

    CREW_GET_RELOCATIONS(
            "/api/v1/crews/relocations",
            Method.GET,
            null,
            "Get crew relocation income journal",
            null,
            null,
            null
    ),

    CREW_GET_MOVES(
            "/api/v1/crews/moves", Method.GET,
            "schemas/crews/crew-moves-page-schema.json", "Crew position history", null, null, null
    ),

    CREW_GET_UNPROCESSED_MOVES_COUNT(
            "/api/v1/crews/moves/unprocessed-count", Method.GET,
            null, "Count unprocessed crew periods", null, new TypeReference<Long>() {}, null
    ),

    CREW_PUT_MANAGED_UNTIL(
            "/api/v1/crews/{crewId}/managed-until", Method.PUT,
            null, "Ignore crew position changes through date",
            new TypeReference<Map<String, Object>>() {}, null, "MANAGE_CREW_MOVES"
    ),

    CREW_GET_LOCATIONS(
            "/api/v1/crews/locations",
            Method.GET,
            null,
            "Get crew analytics location roots for CREWS region member",
            null,
            new TypeReference<List<SimpleEntityResponse>>() {},
            null
    ),

    CREW_GET_HIERARCHY(
            "/api/v1/crews/hierarchy",
            Method.GET,
            null,
            "Get crew analytics unit hierarchy under parentId",
            null,
            new TypeReference<List<StorageHierarchyResponse>>() {},
            null
    ),

    FLY_POINT_GET_ALL(
            "/api/v1/fly-points",
            Method.GET,
            null,
            "List fly points in selected battalions",
            null,
            new TypeReference<List<Map<String, Object>>>() {},
            null
    ),

    FLY_POINT_GET_STOCKS(
            "/api/v1/fly-points/stocks",
            Method.GET,
            "schemas/fly-points/unit-fly-point-resource-stock-list-schema.json",
            "Get fly-point dashboard resource stocks by parent unit",
            null,
            new TypeReference<List<UnitFlyPointResourceStockResponse>>() {},
            null
    ),

    FLY_POINT_GET_SHORT_STATS(
            "/api/v1/fly-points/short-stats",
            Method.GET,
            "schemas/fly-points/unit-short-stats-list-schema.json",
            "Get fly-point dashboard ammunition short stats by parent unit",
            null,
            new TypeReference<List<UnitShortStatsResponse>>() {},
            null
    ),

    FLY_POINT_GET_CLOSE_PREREQUISITES(
            "/api/v1/fly-points/{id}/close-prerequisites",
            Method.GET,
            null,
            "Get fly-point archive blockers and sibling points",
            null,
            new TypeReference<Map<String, Object>>() {},
            null
    ),

    FLY_POINT_GET_OPERATION_HISTORY(
            "/api/v1/fly-points/{id}/operation-history",
            Method.GET,
            null,
            "Get resource operation history for the selected fly point",
            null,
            new TypeReference<Map<String, Object>>() {},
            null
    ),

    STORAGE_POST_CREATE(
            "/api/v1/storages",
            Method.POST,
            "schemas/storages/storage-response-schema.json",
            "Create new storage",
            new TypeReference<StorageRequest>() {},
            new TypeReference<StorageResponse>() {},
            "CREATE_STORAGE"
    ),

    STORAGE_PUT_UPDATE(
            "/api/v1/storages/{id}",
            Method.PUT,
            "schemas/storages/storage-response-schema.json",
            "Update storage",
            new TypeReference<StorageRequest>() {},
            new TypeReference<StorageResponse>() {},
            "UPDATE_STORAGE"
    ),

    STORAGE_DELETE_DEACTIVATE(
            "/api/v1/storages/{id}",
            Method.DELETE,
            null,
            "Deactivate (archive) storage",
            null,
            null,
            "DEACTIVATE"
    ),

    STORAGE_GET_REGION_MEMBERSHIPS(
            "/api/v1/storages/{id}/regions", Method.GET,
            null, "All region roles of a location", null,
            new TypeReference<Object>() {}, "STORAGE_REGION_MEMBERSHIPS"
    ),

    STORAGE_REGION_GET_ENROLLMENT_HISTORY(
            "/api/v1/storages/regions/{id}/enrollment-history", Method.GET,
            null, "Region enrollment history", null,
            new TypeReference<Object>() {}, "REGION_ENROLLMENT_HISTORY"
    ),

    STORAGE_PUT_UNARCHIVE(
            "/api/v1/storages/unarchive/{id}",
            Method.PUT,
            null,
            "Reactivate (unarchive) storage",
            null,
            null,
            "UNARCHIVE"
    ),

    // ========================================
    // STORAGE REGION (visibility area) ENDPOINTS
    // ========================================

    STORAGE_REGION_GET_ALL(
            "/api/v1/storages/regions",
            Method.GET,
            "schemas/storages/storage-region-paged-list-schema.json",
            "Get storage visibility regions (paged)",
            null,
            new TypeReference<List<StorageRegionResponse>>() {},
            null
    ),

    STORAGE_REGION_POST_CREATE(
            "/api/v1/storages/regions",
            Method.POST,
            "schemas/storages/storage-region-response-schema.json",
            "Create storage visibility region",
            new TypeReference<StorageRegionRequest>() {},
            new TypeReference<StorageRegionResponse>() {},
            "CREATE_REGION"
    ),

    STORAGE_REGION_GET_BY_ID(
            "/api/v1/storages/regions/{regionId}",
            Method.GET,
            "schemas/storages/storage-region-response-schema.json",
            "Get storage visibility region by id",
            null,
            new TypeReference<StorageRegionResponse>() {},
            null
    ),

    STORAGE_REGION_PUT_UPDATE(
            "/api/v1/storages/regions/{regionId}",
            Method.PUT,
            "schemas/storages/storage-region-response-schema.json",
            "Update storage visibility region",
            new TypeReference<StorageRegionRequest>() {},
            new TypeReference<StorageRegionResponse>() {},
            "UPDATE_REGION"
    ),

    STORAGE_REGION_DELETE(
            "/api/v1/storages/regions/{regionId}",
            Method.DELETE,
            null,
            "Delete storage visibility region",
            null,
            null,
            "DELETE_REGION"
    ),

    STORAGE_REGION_GET_LOCATIONS(
            "/api/v1/storages/regions/{regionId}/locations",
            Method.GET,
            "schemas/storages/storage-region-location-paged-list-schema.json",
            "Get locations in visibility region",
            null,
            new TypeReference<List<StorageRegionLocationResponse>>() {},
            null
    ),

    STORAGE_REGION_PUT_ADD_LOCATIONS(
            "/api/v1/storages/regions/{regionId}/locations",
            Method.PUT,
            "schemas/storages/storage-region-response-schema.json",
            "Add locations to visibility region",
            null,
            new TypeReference<StorageRegionResponse>() {},
            "ADD_REGION_LOCATIONS"
    ),

    STORAGE_REGION_DELETE_LOCATIONS(
            "/api/v1/storages/regions/{regionId}/locations",
            Method.DELETE,
            "schemas/storages/storage-region-response-schema.json",
            "Remove locations from visibility region",
            null,
            new TypeReference<StorageRegionResponse>() {},
            "REMOVE_REGION_LOCATIONS"
    ),

    STORAGE_REGION_GET_MEMBERS(
            "/api/v1/storages/regions/{regionId}/members",
            Method.GET,
            "schemas/storages/storage-region-location-paged-list-schema.json",
            "Get members of visibility region",
            null,
            new TypeReference<List<StorageRegionMemberResponse>>() {},
            null
    ),

    STORAGE_REGION_PUT_ADD_MEMBERS(
            "/api/v1/storages/regions/{regionId}/members",
            Method.PUT,
            "schemas/storages/storage-region-response-schema.json",
            "Add members to visibility region",
            null,
            new TypeReference<StorageRegionResponse>() {},
            "ADD_REGION_MEMBERS"
    ),

    STORAGE_REGION_DELETE_MEMBERS(
            "/api/v1/storages/regions/{regionId}/members",
            Method.DELETE,
            "schemas/storages/storage-region-response-schema.json",
            "Remove members from visibility region",
            null,
            new TypeReference<StorageRegionResponse>() {},
            "REMOVE_REGION_MEMBERS"
    ),

    STORAGE_REGION_GET_RESOURCES(
            "/api/v1/storages/regions/{regionId}/resources",
            Method.GET,
            "schemas/storages/storage-region-resource-paged-list-schema.json",
            "Get resources in visibility region",
            null,
            new TypeReference<List<StorageRegionResourceResponse>>() {},
            null
    ),

    STORAGE_REGION_PUT_ADD_RESOURCES(
            "/api/v1/storages/regions/{regionId}/resources",
            Method.PUT,
            "schemas/storages/storage-region-response-schema.json",
            "Add resources to visibility region",
            null,
            new TypeReference<StorageRegionResponse>() {},
            "ADD_REGION_RESOURCES"
    ),

    STORAGE_REGION_DELETE_RESOURCES(
            "/api/v1/storages/regions/{regionId}/resources",
            Method.DELETE,
            "schemas/storages/storage-region-response-schema.json",
            "Remove resources from visibility region",
            null,
            new TypeReference<StorageRegionResponse>() {},
            "REMOVE_REGION_RESOURCES"
    ),

    STORAGE_GET_LOCATION_LINKS(
            "/api/v1/storages/{storageId}/locations",
            Method.GET,
            "schemas/storages/storage-location-link-paged-list-schema.json",
            "Get explicit and regional location links for storage",
            null,
            new TypeReference<List<StorageLocationLinkResponse>>() {},
            null
    ),

    STORAGE_PUT_ADD_LOCATION_LINKS(
            "/api/v1/storages/{storageId}/locations",
            Method.PUT,
            null,
            "Grant explicit location visibility to storage",
            null,
            null,
            "ADD_STORAGE_LOCATION_LINKS"
    ),

    STORAGE_DELETE_LOCATION_LINKS(
            "/api/v1/storages/{storageId}/locations",
            Method.DELETE,
            null,
            "Revoke explicit location visibility from storage",
            null,
            null,
            "REMOVE_STORAGE_LOCATION_LINKS"
    ),

    STORAGE_GET_LOCATION_SUGGEST(
            "/api/v1/storages/locations/suggest",
            Method.GET,
            "schemas/storages/storage-location-suggest-paged-list-schema.json",
            "Suggest storages and regions for visibility linking",
            null,
            new TypeReference<List<StorageLocationSuggestionResponse>>() {},
            null
    ),

    // ========================================
    // STATISTIC ENDPOINTS
    // ========================================

    STATISTIC_GET_PLAN(
            "/api/v1/statistics/plan?storageId={id}",
            Method.GET,
            "schemas/statistics/plan-statistics-response-schema.json",
            "Get statistic plan",
            null,
            new TypeReference<PlanStatisticsResponse>() {},
            null
    ),

    STATISTIC_POST_NEEDED_RESOURCES(
            "/api/v1/statistics/needed-resources?storageId={id}",
            Method.POST,
            "schemas/statistics/needed-resources-response-schema.json",
            "Get needed resources for plan execution",
            new TypeReference<ExecutionFilterRequest>() {},
            new TypeReference<PlanNeededResourcesResponse>() {},
            null
    ),

    // ========================================
    // PLAN ENDPOINTS
    // ========================================

    PLAN_GET_ALL(
            "/api/v1/plans?storageId={id}",
            Method.GET,
            "schemas/plans/plan-response-list-schema.json",
            "Get all plans",
            null,
            new TypeReference<List<PlanResponse>>() {},
            null
    ),

    /** Admin «Всі локації» on /plans — no storageId filter. */
    PLAN_GET_ALL_ADMIN(
            "/api/v1/plans",
            Method.GET,
            "schemas/plans/plan-response-list-schema.json",
            "Get all plans across locations (admin)",
            null,
            new TypeReference<List<PlanResponse>>() {},
            null
    ),

    PLAN_POST_CREATE(
            "/api/v1/plans",
            Method.POST,
            "schemas/plans/plan-response-schema.json",
            "Create plan",
            new TypeReference<PlanRequest>() {},
            new TypeReference<PlanResponse>() {},
            "CREATE_PLAN"
    ),

    PLAN_PUT_UPDATE(
            "/api/v1/plans/{id}",
            Method.PUT,
            "schemas/plans/plan-response-schema.json",
            "Update plan",
            new TypeReference<PlanRequest>() {},
            new TypeReference<PlanResponse>() {},
            "UPDATE_PLAN"
    ),

    PLAN_GET_BY_ID(
            "/api/v1/plans/{id}",
            Method.GET,
            "schemas/plans/plan-response-schema.json",
            "Get plan by id",
            null,
            new TypeReference<PlanResponse>() {},
            null
    ),

    PLAN_DELETE(
            "/api/v1/plans/{id}",
            Method.DELETE,
            null,
            "Delete plan",
            null,
            null,
            null
    ),

    // ========================================
    // GLOBAL PLAN ENDPOINTS
    // ========================================

    GLOBAL_PLAN_GET_ALL(
            "/api/v1/global-plans",
            Method.GET,
            "schemas/global-plans/global-plan-list-schema.json",
            "Get all global plans",
            null,
            new TypeReference<List<GlobalPlanResponse>>() {},
            null
    ),

    GLOBAL_PLAN_GET_BY_ID(
            "/api/v1/global-plans/{id}",
            Method.GET,
            "schemas/global-plans/global-plan-response-schema.json",
            "Get global plan by id",
            null,
            new TypeReference<GlobalPlanResponse>() {},
            null
    ),

    GLOBAL_PLAN_POST_CREATE(
            "/api/v1/global-plans",
            Method.POST,
            "schemas/global-plans/global-plan-response-schema.json",
            "Create global plan",
            new TypeReference<GlobalPlanRequest>() {},
            new TypeReference<GlobalPlanResponse>() {},
            "CREATE_GLOBAL_PLAN"
    ),

    GLOBAL_PLAN_PUT_UPDATE(
            "/api/v1/global-plans/{id}",
            Method.PUT,
            "schemas/global-plans/global-plan-response-schema.json",
            "Update global plan",
            new TypeReference<GlobalPlanRequest>() {},
            new TypeReference<GlobalPlanResponse>() {},
            "UPDATE_GLOBAL_PLAN"
    ),

    GLOBAL_PLAN_DELETE(
            "/api/v1/global-plans/{id}",
            Method.DELETE,
            null,
            "Delete global plan",
            null,
            null,
            null
    ),

    GLOBAL_PLAN_DECOMPOSE(
            "/api/v1/global-plans/{id}/decompose",
            Method.POST,
            "schemas/global-plans/decomposition-response-schema.json",
            "Decompose global plan",
            new TypeReference<DecompositionRequest>() {},
            new TypeReference<DecompositionResponse>() {},
            null
    ),

    GLOBAL_PLAN_GENERATE_PREVIEW(
            "/api/v1/global-plans/{id}/generate/preview",
            Method.POST,
            null,
            "Preview selective global-plan generation without mutations",
            new TypeReference<DecompositionRequest>() {},
            new TypeReference<Map<String, Object>>() {},
            null
    ),

    GLOBAL_PLAN_GENERATE(
            "/api/v1/global-plans/{id}/generate",
            Method.POST,
            "schemas/global-plans/generation-response-schema.json",
            "Generate per-location plans from global plan",
            new TypeReference<DecompositionRequest>() {},
            new TypeReference<GenerationResponse>() {},
            null
    ),

    GLOBAL_PLAN_REQUIREMENTS_EXPORT(
            "/api/v1/global-plans/requirements/export",
            Method.POST,
            null,
            "Export global plan requirements to Excel",
            new TypeReference<RequirementsExportRequest>() {},
            null,
            null
    ),

    // ========================================
    // PRODUCTION ENDPOINTS
    // ========================================

    PRODUCTION_GET_JOURNAL_PAGE(
            "/api/v1/productions",
            Method.GET,
            "schemas/productions/production-response-list-schema.json",
            "Get production journal page (UI-aligned filters and sort)",
            null,
            new TypeReference<List<ManufacturingItemResponse>>() {},
            null
    ),

    PRODUCTION_GET_ALL_BY_STORE_ID(
            "/api/v1/productions?storageIds={id}&size=500",
            Method.GET,
            "schemas/productions/production-response-list-schema.json",
            "Get all production by store",
            null,
            new TypeReference<List<ManufacturingItemResponse>>() {},
            null
    ),

    PRODUCTION_GET_PAGE_BY_STORE_ID(
            "/api/v1/productions?storageIds={id}&size=1",
            Method.GET,
            "schemas/productions/production-response-list-schema.json",
            "Get production page metadata (total count)",
            null,
            new TypeReference<List<ManufacturingItemResponse>>() {},
            null
    ),

    PRODUCTION_GET_BY_ID(
            "/api/v1/productions/{id}?storageId={storageId}",
            Method.GET,
            "schemas/productions/manufacturing-item-response-schema.json",
            "Get production by id",
            null,
            new TypeReference<ManufacturingItemResponse>() {},
            null
    ),

    RESOURCE_CATEGORY_CREATE(
            "/api/v1/resources/categories",
            Method.POST,
            null,
            "Create resource category",
            new TypeReference<ResourceCategoryRequest>() {},
            new TypeReference<ResourceCategoryResponse>() {},
            "CREATE_RESOURCE_CATEGORY"
    ),

    RESOURCE_CATEGORY_UPDATE(
            "/api/v1/resources/categories/{id}",
            Method.PUT,
            null,
            "Update resource category",
            new TypeReference<ResourceCategoryRequest>() {},
            new TypeReference<ResourceCategoryResponse>() {},
            "UPDATE_RESOURCE_CATEGORY"
    ),

    RESOURCE_CATEGORY_DELETE(
            "/api/v1/resources/categories/{id}",
            Method.DELETE,
            null,
            "Delete resource category",
            null,
            null,
            "DELETE_RESOURCE_CATEGORY"
    ),

    STATISTIC_POST_EXECUTION(
            "/api/v1/statistics/execution?storageId={id}",
            Method.POST,
            "schemas/statistics/plan-execution-response-schema.json",
            "Get plan execution",
            new TypeReference<ExecutionFilterRequest>() {},
            new TypeReference<PlanExecutionResponse>() {},
            null
    ),

    STATISTIC_POST_EXECUTION_EXPORT(
            "/api/v1/statistics/execution-export?storageId={id}",
            Method.POST,
            null,
            "Export plan execution to XLSX",
            new TypeReference<ExecutionFilterRequest>() {},
            null,
            null
    ),

    PRODUCTION_GET_BATCH_RECIPE(
            "/api/v1/productions/batch-recipe?storageId={storageId}&productId={productId}&batchNumber={batchNumber}",
            Method.GET,
            null,
            "Get recipe fixed by a production batch",
            null,
            new TypeReference<BatchRecipeResponse>() {},
            null
    ),

    PRODUCTION_SUGGEST_BATCH_NUMBERS(
            "/api/v1/productions/batch-number?storageId={storageId}",
            Method.POST,
            null,
            "Suggest a batch number for every output of the recipe",
            new TypeReference<ManufacturingRunRequest.Item>() {},
            null,
            null
    ),

    PRODUCTION_POST_CREATE(
            "/api/v1/productions/{storageId}",
            Method.POST,
            "schemas/productions/production-create-response-schema.json",
            "Create production",
            new TypeReference<ManufacturingListRequest>() {},
            new TypeReference<List<ManufacturingItemResponse>>() {},
            "CREATE_PRODUCTIONS"
    ),

    PRODUCTION_PUT_UPDATE(
            "/api/v1/productions/{id}/{storageId}",
            Method.PUT,
            "schemas/productions/manufacturing-item-response-schema.json",
            "Update production",
            new TypeReference<ManufacturingListRequest>() {},
            new TypeReference<ManufacturingItemResponse>() {},
            "UPDATE_PRODUCTION"
    ),

    PRODUCTION_DELETE(
            "/api/v1/productions/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete production",
            null,
            null,
            "DELETE_PRODUCTION"
    ),

    PRODUCTION_PATCH_NOTES(
            "/api/v1/productions/{id}/notes?storageId={storageId}",
            Method.PATCH,
            "schemas/productions/manufacturing-item-response-schema.json",
            "Update production notes",
            new TypeReference<UpdateNotesRequest>() {},
            new TypeReference<ManufacturingItemResponse>() {},
            "PATCH_PRODUCTION_NOTES"
    ),

    PRODUCTION_TAG_STATISTICS_GET(
            "/api/v1/productions/tag-statistics",
            Method.GET,
            null,
            "Get production process tag statistics",
            null,
            new TypeReference<List<ProductionProcessTagStatisticResponse>>() {},
            null
    ),

    PRODUCTION_DAILY_REPORT_GET(
            "/api/v1/productions/daily-report",
            Method.GET,
            null,
            "Get production daily report for parent storage",
            null,
            null,
            null
    ),

    ASSEMBLY_READINESS_GET_BY_STORAGE(
            "/api/v1/assembly-readiness/{storageId}",
            Method.GET,
            "schemas/assembly-readiness/assembly-readiness-response-list-schema.json",
            "Get assembly readiness rows for storage (ready-to-kit finished products)",
            null,
            new TypeReference<List<AssemblyReadinessResponse>>() {},
            null
    ),

    // ========================================
    // DISASSEMBLE ENDPOINTS
    // ========================================

    DISASSEMBLE_GET_PAGE(
            "/api/v1/disassemble",
            Method.GET,
            null,
            "Get disassemble journal page",
            null,
            null,
            null
    ),

    DISASSEMBLE_POST_CREATE(
            "/api/v1/disassemble/{storageId}",
            Method.POST,
            null,
            "Create disassemble",
            new TypeReference<DisassembleListRequest>() {},
            new TypeReference<List<DisassembleItemResponse>>() {},
            "CREATE_DISASSEMBLE"
    ),

    DISASSEMBLE_GET_BY_ID(
            "/api/v1/disassemble/{id}?storageId={storageId}",
            Method.GET,
            null,
            "Get disassemble by id",
            null,
            new TypeReference<DisassembleItemResponse>() {},
            null
    ),

    DISASSEMBLE_PUT_UPDATE(
            "/api/v1/disassemble/{id}/{storageId}",
            Method.PUT,
            null,
            "Update disassemble",
            new TypeReference<DisassembleListRequest>() {},
            new TypeReference<DisassembleItemResponse>() {},
            "UPDATE_DISASSEMBLE"
    ),

    DISASSEMBLE_DELETE(
            "/api/v1/disassemble/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete disassemble",
            null,
            null,
            "DELETE_DISASSEMBLE"
    ),

    // ========================================
    // NON-SERIES PRODUCTION ENDPOINTS
    // ========================================

    NON_SERIES_PRODUCTION_GET_ALL(
            "/api/v1/non-series-production",
            Method.GET,
            "schemas/non-series-production/non-series-production-response-list-schema.json",
            "Get all non-series production by store",
            null,
            new TypeReference<List<NonSeriesProductionResponse>>() {},
            null
    ),

    NON_SERIES_PRODUCTION_EXPORT(
            "/api/v1/non-series-production/export",
            Method.GET,
            null,
            "Export non-series production with journal filters",
            null,
            null,
            null
    ),

    NON_SERIES_PRODUCTION_GET_TOTAL(
            "/api/v1/non-series-production/total",
            Method.GET,
            "schemas/non-series-production/non-series-production-total-response-schema.json",
            "Get non-series production total amount",
            null,
            new TypeReference<NonSeriesProductionTotalResponse>() {},
            null
    ),

    NON_SERIES_PRODUCTION_GET_BY_ID(
            "/api/v1/non-series-production/{id}?storageId={storageId}",
            Method.GET,
            "schemas/non-series-production/non-series-production-response-schema.json",
            "Get non-series production by id",
            null,
            new TypeReference<NonSeriesProductionResponse>() {},
            null
    ),

    NON_SERIES_PRODUCTION_POST_CREATE(
            "/api/v1/non-series-production",
            Method.POST,
            "schemas/non-series-production/non-series-production-response-schema.json",
            "Create non-series production",
            new TypeReference<NonSeriesProductionRequest>() {},
            new TypeReference<NonSeriesProductionResponse>() {},
            "CREATE_NON_SERIES_PRODUCTION"
    ),

    NON_SERIES_PRODUCTION_PUT_UPDATE(
            "/api/v1/non-series-production/{id}",
            Method.PUT,
            "schemas/non-series-production/non-series-production-response-schema.json",
            "Update non-series production",
            new TypeReference<NonSeriesProductionRequest>() {},
            new TypeReference<NonSeriesProductionResponse>() {},
            "UPDATE_NON_SERIES_PRODUCTION"
    ),

    NON_SERIES_PRODUCTION_DELETE(
            "/api/v1/non-series-production/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete non-series production",
            null,
            null,
            "DELETE_NON_SERIES_PRODUCTION"
    ),

    // ========================================
    // PROJECT PRODUCTION ENDPOINTS
    // ========================================

    PROJECT_PRODUCTION_GET_PAGE(
            "/api/v1/project-production?storageIds={storageId}&size=200",
            Method.GET,
            "schemas/project-production/project-production-response-list-schema.json",
            "Get project production page filtered by storage",
            null,
            new TypeReference<List<ProjectProductionResponse>>() {},
            null
    ),

    PROJECT_PRODUCTION_GET_BY_ID(
            "/api/v1/project-production/{id}?storageId={storageId}",
            Method.GET,
            "schemas/project-production/project-production-response-schema.json",
            "Get project production by id",
            null,
            new TypeReference<ProjectProductionResponse>() {},
            null
    ),

    /** Multipart POST — part {@code request} (JSON). Use {@code ApiExecutor#executeProjectProductionCreate}. */
    PROJECT_PRODUCTION_POST_CREATE(
            "/api/v1/project-production",
            Method.POST,
            "schemas/project-production/project-production-response-schema.json",
            "Create project production",
            new TypeReference<ProjectProductionRequest>() {},
            new TypeReference<ProjectProductionResponse>() {},
            "CREATE_PROJECT_PRODUCTION"
    ),

    PROJECT_PRODUCTION_PUT_UPDATE(
            "/api/v1/project-production/{id}",
            Method.PUT,
            "schemas/project-production/project-production-response-schema.json",
            "Update project production",
            new TypeReference<ProjectProductionRequest>() {},
            new TypeReference<ProjectProductionResponse>() {},
            "UPDATE_PROJECT_PRODUCTION"
    ),

    /** Optional body: {@code List<ResourceToRollbackRequest>} — resources to return to stock. */
    PROJECT_PRODUCTION_DELETE(
            "/api/v1/project-production/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete project production",
            new TypeReference<List<ResourceToRollbackRequest>>() {},
            null,
            "DELETE_PROJECT_PRODUCTION"
    ),

    PROJECT_PRODUCTION_STAGE_POST_ADD(
            "/api/v1/project-production/{productionId}/stage?storageId={storageId}",
            Method.POST,
            "schemas/project-production/project-production-stage-response-schema.json",
            "Add stage to project production",
            new TypeReference<ProjectProductionStageRequest>() {},
            new TypeReference<ProjectProductionStageResponse>() {},
            "ADD_PROJECT_PRODUCTION_STAGE"
    ),

    PROJECT_PRODUCTION_STAGE_PUT_UPDATE(
            "/api/v1/project-production/{productionId}/stage/{stageId}?storageId={storageId}",
            Method.PUT,
            "schemas/project-production/project-production-stage-response-schema.json",
            "Update project production stage",
            new TypeReference<ProjectProductionStageRequest>() {},
            new TypeReference<ProjectProductionStageResponse>() {},
            "UPDATE_PROJECT_PRODUCTION_STAGE"
    ),

    PROJECT_PRODUCTION_STAGE_DELETE(
            "/api/v1/project-production/{productionId}/stage/{stageId}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete project production stage",
            null,
            null,
            "DELETE_PROJECT_PRODUCTION_STAGE"
    ),

    PROJECT_PRODUCTION_FINISH(
            "/api/v1/project-production/{productionId}/finish-project?storageId={storageId}",
            Method.PUT,
            null,
            "Finish project production",
            null,
            null,
            "FINISH_PROJECT_PRODUCTION"
    ),

    PROJECT_PRODUCTION_CANCEL_FINISHED(
            "/api/v1/project-production/{productionId}/cancel-finished-project?storageId={storageId}",
            Method.PUT,
            null,
            "Cancel finished project production",
            null,
            null,
            "CANCEL_FINISHED_PROJECT_PRODUCTION"
    ),

    PROJECT_PRODUCTION_RESOURCES_GET(
            "/api/v1/project-production/{productionId}/resources?storageId={storageId}",
            Method.GET,
            "schemas/project-production/project-production-resources-response-schema.json",
            "Get aggregated stage resources for project production",
            null,
            new TypeReference<ProjectProductionResourcesResponse>() {},
            null
    ),

    PROJECT_PRODUCTION_CREATE_TEMPLATE(
            "/api/v1/project-production/{productionId}/create-template?storageId={storageId}&name={name}",
            Method.POST,
            "schemas/project-production/project-production-template-response-schema.json",
            "Create template from existing project production",
            null,
            new TypeReference<ProjectProductionTemplateResponse>() {},
            "CREATE_PROJECT_PRODUCTION_TEMPLATE_FROM_PRODUCTION"
    ),

    PROJECT_PRODUCTION_EQUIPMENT_CATEGORIES_GET(
            "/api/v1/project-production/equipment-categories",
            Method.GET,
            null,
            "Get equipment categories available to project production",
            null,
            new TypeReference<List<EquipmentCategoryResponse>>() {},
            null
    ),

    PROJECT_PRODUCTION_EQUIPMENT_MODELS_GET(
            "/api/v1/project-production/equipment-models",
            Method.GET,
            null,
            "Get equipment models available to project production",
            null,
            new TypeReference<List<SimpleEntityResponse>>() {},
            null
    ),

    PROJECT_PRODUCTION_EQUIPMENTS_GET(
            "/api/v1/project-production/equipments?storageId={storageId}&categoryId={categoryId}&modelId={modelId}",
            Method.GET,
            null,
            "Get available equipment for modification",
            null,
            new TypeReference<List<ProjectProductionEquipmentResponse>>() {},
            null
    ),

    PROJECT_PRODUCTION_PARAMETERS_GET(
            "/api/v1/project-production/parameters?storageId={storageId}&equipmentId={equipmentId}",
            Method.GET,
            null,
            "Get parameters of equipment selected for modification",
            null,
            new TypeReference<List<ProjectProductionParameterResponse>>() {},
            null
    ),

    // ========================================
    // PROJECT PRODUCTION TEMPLATE ENDPOINTS
    // ========================================

    PROJECT_PRODUCTION_TEMPLATE_GET_PAGE(
            "/api/v1/project-production-template?storageIds={storageId}&size=200",
            Method.GET,
            "schemas/project-production/project-production-template-response-list-schema.json",
            "Get project production template page filtered by storage",
            null,
            new TypeReference<List<ProjectProductionTemplateResponse>>() {},
            null
    ),

    PROJECT_PRODUCTION_TEMPLATE_GET_BY_ID(
            "/api/v1/project-production-template/{id}?storageId={storageId}",
            Method.GET,
            "schemas/project-production/project-production-template-response-schema.json",
            "Get project production template by id",
            null,
            new TypeReference<ProjectProductionTemplateResponse>() {},
            null
    ),

    PROJECT_PRODUCTION_TEMPLATE_POST_CREATE(
            "/api/v1/project-production-template",
            Method.POST,
            "schemas/project-production/project-production-template-response-schema.json",
            "Create project production template",
            new TypeReference<ProjectProductionTemplateRequest>() {},
            new TypeReference<ProjectProductionTemplateResponse>() {},
            "CREATE_PROJECT_PRODUCTION_TEMPLATE"
    ),

    PROJECT_PRODUCTION_TEMPLATE_PUT_UPDATE(
            "/api/v1/project-production-template/{id}",
            Method.PUT,
            "schemas/project-production/project-production-template-response-schema.json",
            "Update project production template",
            new TypeReference<ProjectProductionTemplateRequest>() {},
            new TypeReference<ProjectProductionTemplateResponse>() {},
            "UPDATE_PROJECT_PRODUCTION_TEMPLATE"
    ),

    PROJECT_PRODUCTION_TEMPLATE_DELETE(
            "/api/v1/project-production-template/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete project production template",
            null,
            null,
            "DELETE_PROJECT_PRODUCTION_TEMPLATE"
    ),

    PROJECT_PRODUCTION_TEMPLATE_STAGE_POST_ADD(
            "/api/v1/project-production-template/{templateId}/stage?storageId={storageId}",
            Method.POST,
            "schemas/project-production/project-production-stage-template-response-schema.json",
            "Add stage to project production template",
            new TypeReference<ProjectProductionStageRequest>() {},
            new TypeReference<ProjectProductionStageTemplateResponse>() {},
            "ADD_PROJECT_PRODUCTION_TEMPLATE_STAGE"
    ),

    PROJECT_PRODUCTION_TEMPLATE_STAGE_PUT_UPDATE(
            "/api/v1/project-production-template/{templateId}/stage/{stageId}?storageId={storageId}",
            Method.PUT,
            "schemas/project-production/project-production-stage-template-response-schema.json",
            "Update project production template stage",
            new TypeReference<ProjectProductionStageRequest>() {},
            new TypeReference<ProjectProductionStageTemplateResponse>() {},
            "UPDATE_PROJECT_PRODUCTION_TEMPLATE_STAGE"
    ),

    PROJECT_PRODUCTION_TEMPLATE_STAGE_DELETE(
            "/api/v1/project-production-template/{templateId}/stage/{stageId}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete project production template stage",
            null,
            null,
            "DELETE_PROJECT_PRODUCTION_TEMPLATE_STAGE"
    ),

    PROJECT_PRODUCTION_TEMPLATE_CREATE_PRODUCTION(
            "/api/v1/project-production-template/{id}/create-production?storageId={storageId}",
            Method.POST,
            "schemas/project-production/project-production-response-schema.json",
            "Create project production from template",
            null,
            new TypeReference<ProjectProductionResponse>() {},
            "CREATE_PROJECT_PRODUCTION_FROM_TEMPLATE"
    ),

    // ========================================
    // INVENTORY ENDPOINTS
    // ========================================

    STORAGE_INVENTORY_GET(
            "/api/v1/storages/{id}/inventory?size=500",
            Method.GET,
            "schemas/inventory/storage-inventory-list-schema.json",
            "Get storage inventory",
            null,
            new TypeReference<List<StorageItemResponse>>() {},
            null
    ),

    STORAGE_INVENTORY_STOCK_HISTORY(
            "/api/v1/storages/{id}/inventory/history", Method.GET, null,
            "Opening stock intervals and corrections", null, new TypeReference<List<Map<String, Object>>>() {}, null),

    STORAGE_INVENTORY_GET_TRACKED(
            "/api/v1/storages/{id}/inventory?size=50",
            Method.GET,
            "schemas/inventory/storage-inventory-list-schema.json",
            "Get storage inventory (limited page for stock checks)",
            null,
            new TypeReference<List<StorageItemResponse>>() {},
            null
    ),

    STORAGE_INVENTORY_PUT(
            "/api/v1/storages/{id}/inventory",
            Method.PUT,
            "schemas/storages/storage-response-schema.json",
            "Update storage inventory",
            new TypeReference<InventoryRequest>() {},
            new TypeReference<StorageResponse>() {},
            "UPDATE_INVENTORY"
    ),

    STORAGE_INVENTORY_BATCHES_GET(
            "/api/v1/storages/{id}/inventory/{storageItemId}/batches?isProduced=true",
            Method.GET,
            "schemas/inventory/storage-item-batch-list-schema.json",
            "Get storage item produced batches",
            null,
            new TypeReference<List<StorageItemBatchResponse>>() {},
            null
    ),

    STORAGE_INVENTORY_BATCHES_GET_NON_PRODUCED(
            "/api/v1/storages/{id}/inventory/{storageItemId}/batches?isProduced=false",
            Method.GET,
            "schemas/inventory/storage-item-batch-list-schema.json",
            "Get storage item non-produced batches",
            null,
            new TypeReference<List<StorageItemBatchResponse>>() {},
            null
    ),

    STORAGE_ITEM_BATCHES_GET_BY_RESOURCE(
            "/api/v1/storage-items/batches",
            Method.GET,
            "schemas/inventory/storage-item-batch-list-schema.json",
            "Get storage item batches by storageId + resourceId (exact lookup, no storageItemId scan)",
            null,
            new TypeReference<List<StorageItemBatchResponse>>() {},
            null
    ),

    BATCH_INSPECT_GET(
            "/api/v1/batches/inspect",
            Method.GET,
            "schemas/batches/batch-inspection-response-list-schema.json",
            "Inspect batches by exact batch name",
            null,
            new TypeReference<List<BatchInspectionResponse>>() {},
            null
    ),

    STORAGE_INVENTORY_STATUS_GET(
            "/api/v1/storages/{id}/inventory/state",
            Method.GET,
            "schemas/inventory/inventory-state-response-schema.json",
            "Get material inventory process state",
            null,
            new TypeReference<InventoryStateResponse>() {},
            null
    ),

    STORAGE_INVENTORY_REQUEST_POST(
            "/api/v1/storages/inventory",
            Method.POST,
            "schemas/inventory/inventory-process-response-schema.json",
            "Request material inventory process",
            new TypeReference<InventoryProcessRequest>() {},
            new TypeReference<InventoryProcessResponse>() {},
            "REQUEST_INVENTORY_SESSION"
    ),

    STORAGE_INVENTORY_STATUS_PUT(
            "/api/v1/storages/inventory",
            Method.PUT,
            "schemas/inventory/inventory-process-response-schema.json",
            "Approve and open material inventory process",
            new TypeReference<InventoryProcessRequest>() {},
            new TypeReference<InventoryProcessResponse>() {},
            "OPEN_INVENTORY_SESSION"
    ),

    STORAGE_INVENTORY_REQUESTED_CHANGES_PUT(
            "/api/v1/storages/{id}/inventory/requested-changes",
            Method.PUT,
            "schemas/inventory/inventory-process-response-schema.json",
            "Edit requested material inventory changes",
            new TypeReference<Map<String, Object>>() {},
            new TypeReference<InventoryProcessResponse>() {},
            null
    ),

    STORAGE_INVENTORY_APPLY_CHANGES_PUT(
            "/api/v1/storages/inventory/changes",
            Method.PUT,
            "schemas/inventory/inventory-process-response-schema.json",
            "Apply requested material inventory changes",
            new TypeReference<InventoryProcessRequest>() {},
            new TypeReference<InventoryProcessResponse>() {},
            null
    ),

    STORAGE_INVENTORY_REJECT_DELETE(
            "/api/v1/storages/inventory",
            Method.DELETE,
            "schemas/inventory/inventory-process-response-schema.json",
            "Reject material inventory request",
            new TypeReference<InventoryProcessRequest>() {},
            new TypeReference<InventoryProcessResponse>() {},
            "REJECT_INVENTORY_SESSION"
    ),

    STORAGE_INVENTORY_CLOSE_DELETE(
            "/api/v1/storages/inventory/{id}",
            Method.DELETE,
            "schemas/inventory/inventory-process-response-schema.json",
            "Close material inventory process",
            new TypeReference<Map<String, String>>() {},
            new TypeReference<InventoryProcessResponse>() {},
            "CLOSE_INVENTORY_SESSION"
    ),

    STORAGE_INVENTORY_REVERT_POST(
            "/api/v1/storages/{storageId}/inventory/{id}/revert",
            Method.POST,
            "schemas/inventory/inventory-process-response-schema.json",
            "Revert completed inventory and restore its stock changes",
            new TypeReference<Map<String, String>>() {},
            new TypeReference<InventoryProcessResponse>() {},
            null
    ),

    STORAGE_INVENTORY_PROCESSES_GET(
            "/api/v1/storages/inventory/processes",
            Method.GET,
            null,
            "List material inventory processes",
            null,
            new TypeReference<List<InventoryProcessResponse>>() {},
            null
    ),

    STORAGE_INVENTORY_PROCESSES_EXPORT_GET(
            "/api/v1/storages/inventory/processes/export",
            Method.GET,
            null,
            "Export filtered inventory process differences to XLSX",
            null,
            null,
            null
    ),

    STORAGE_EQUIPMENT_INVENTORY_STATUS_GET(
            "/api/v1/storages/{id}/equipment-inventory/status",
            Method.GET,
            "schemas/inventory/inventory-session-status-schema.json",
            "Get equipment inventory session status",
            null,
            new TypeReference<InventorySessionStatus>() {},
            null
    ),

    STORAGE_EQUIPMENT_INVENTORY_STATUS_PUT(
            "/api/v1/storages/{id}/equipment-inventory/status",
            Method.PUT,
            "schemas/inventory/inventory-session-status-schema.json",
            "Open or close equipment inventory session",
            new TypeReference<InventorySessionStatus>() {},
            new TypeReference<InventorySessionStatus>() {},
            "OPEN_EQUIPMENT_INVENTORY_SESSION"
    ),

    STORAGE_INVENTORY_MULTI_GET(
            "/api/v1/storages/inventory",
            Method.GET,
            "schemas/inventory/multi-location-inventory-list-schema.json",
            "Get multi-location inventory page (supports exact locations + resourceIds filter)",
            null,
            new TypeReference<List<MultiLocationStorageItemResponse>>() {},
            null
    ),

    STORAGE_INVENTORY_HIERARCHY_GET(
            "/api/v1/storages/inventory",
            Method.GET,
            "schemas/inventory/multi-location-inventory-list-schema.json",
            "Get hierarchy inventory page (?parentStorageId=)",
            null,
            new TypeReference<List<MultiLocationStorageItemResponse>>() {},
            "HIERARCHY_INVENTORY"
    ),

    STORAGE_INVENTORY_TAG_STATISTICS_GET(
            "/api/v1/storages/inventory/tag-statistics",
            Method.GET,
            null,
            "Get inventory resource tag statistics",
            null,
            new TypeReference<List<ProductionProcessTagStatisticResponse>>() {},
            null
    ),

    EXPORT_DISASSEMBLE_GET(
            "/api/v1/export-analytics/disassemble", Method.GET,
            null, "Export filtered disassembly journal XLSX", null, null, null
    ),

    EXPORT_PRODUCTION_GET(
            "/api/v1/export-analytics/production", Method.GET,
            null, "Export filtered production journal XLSX", null, null, null
    ),

    EXPORT_ANALYTICS_PRODUCTION_GET(
            "/api/v1/export-analytics/export-production", Method.GET,
            null, "Export produced resources XLSX", null, null, null
    ),

    EXPORT_ANALYTICS_DISASSEMBLE_GET(
            "/api/v1/export-analytics/export-disassemble", Method.GET,
            null, "Export disassembled resources XLSX", null, null, null
    ),

    EXPORT_ANALYTICS_ALL_GET(
            "/api/v1/export-analytics/export-all", Method.GET,
            null, "Export all analytics worksheets XLSX", null, null, null
    ),

    DISASSEMBLE_PATCH_NOTES(
            "/api/v1/disassemble/{id}/notes?storageId={storageId}", Method.PATCH,
            null, "Update disassembly notes",
            new TypeReference<UpdateNotesRequest>() {},
            new TypeReference<DisassembleItemResponse>() {}, "PATCH_DISASSEMBLE_NOTES"
    ),

    EXPORT_TECH_MAPS_GET("/api/v1/export-analytics/export-technological-map", Method.GET,
            null, "Export all technological maps XLSX", null, null, null),

    EXPORT_FILTERED_TECH_MAPS_GET("/api/v1/export-analytics/technological-maps", Method.GET,
            null, "Export filtered technological maps XLSX", null, null, null),

    EXPORT_RESOURCES_GET(
            "/api/v1/export-analytics/export-resource", Method.GET,
            null, "Export resource dictionary XLSX", null, null, null
    ),

    EXPORT_RELOCATIONS_GET(
            "/api/v1/export-analytics/export-relocation",
            Method.GET,
            null,
            "Export data: global relocation journal XLSX (start/end)",
            null,
            null,
            null
    ),

    EXPORT_REMAINDER_GET(
            "/api/v1/export-analytics/export-remainder",
            Method.GET,
            null,
            "Export storage remainders XLSX",
            null,
            null,
            null
    ),

    EXPORT_INVENTORY_HIERARCHY_GET(
            "/api/v1/export-analytics/inventory",
            Method.GET,
            null,
            "Export inventory remainders XLSX (hierarchy / all-locations when parentStorageId omitted)",
            null,
            null,
            null
    ),

    EXPORT_CREW_STOCKS(
            "/api/v1/export-analytics/crew-stocks",
            Method.GET,
            null,
            "Export crew stocks XLSX",
            null,
            null,
            null
    ),

    INVENTORY_WRITE_OFF_GET_PAGE(
            "/api/v1/storages/inventory/write-off",
            Method.GET,
            null,
            "Get inventory write-off reconciliation page",
            null,
            null,
            null
    ),

    INVENTORY_WRITE_OFF_PUT_COMPLETE(
            "/api/v1/storages/inventory/write-off/complete",
            Method.PUT,
            null,
            "Complete inventory write-off reconciliation",
            null,
            null,
            null
    ),

    INVENTORY_WRITE_OFF_PUT_REJECT(
            "/api/v1/storages/inventory/write-off/reject",
            Method.PUT,
            null,
            "Reject inventory write-off reconciliation",
            null,
            null,
            null
    ),

    INVENTORY_WRITE_OFF_GET_SHORT_STATS(
            "/api/v1/storages/inventory/write-off/short-stats",
            Method.GET,
            null,
            "Get inventory write-off short stats",
            null,
            null,
            null
    ),

    // ========================================
    // FAITA / RESOURCE RECONCILIATION ENDPOINTS
    // ========================================

    FAITA_DEV_LOG_POST(
            "/api/v1/integrations/faita/log",
            Method.POST,
            null,
            "Create a controlled FAITA flight log entry on non-production environments",
            null,
            null,
            null
    ),

    FAITA_DEV_SYNC_TEAMS_POST(
            "/api/v1/integrations/faita/syncTeams",
            Method.POST,
            null,
            "Run FAITA crew synchronization on non-production environments",
            null,
            null,
            null
    ),

    FAITA_RESOURCES_GET(
            "/api/v1/integrations/faita/resources",
            Method.GET,
            null,
            "List FAITA resources with reconciliations and implicit resources",
            null,
            new TypeReference<List<FaitaResourceResponse>>() {},
            null
    ),

    FAITA_IMPLICIT_RESOURCES_PUT(
            "/api/v1/integrations/faita/resources/{externalId}/implicit-resources",
            Method.PUT,
            null,
            "Save additional (implicit) resources for a FAITA product",
            new TypeReference<SaveImplicitResourcesRequest>() {},
            new TypeReference<FaitaResourceResponse>() {},
            null
    ),

    RESOURCE_RECONCILIATION_GET_PAGE(
            "/api/v1/resources/reconciliations",
            Method.GET,
            null,
            "Get resource reconciliation page (FLIGHT ↔ ERP)",
            null,
            new TypeReference<PagedResourceReconciliationResponse>() {},
            null
    ),

    RESOURCE_RECONCILIATION_GET_FOR_RESOURCE(
            "/api/v1/resources/reconciliations/{resourceId}?source={source}",
            Method.GET, null, "Read mappings for one resource and source",
            null, new TypeReference<List<ResourceReconciliationResponse>>() {}, null
    ),

    RESOURCE_RECONCILIATION_CREATE(
            "/api/v1/resources/reconciliations",
            Method.POST,
            null,
            "Create FLIGHT resource reconciliation",
            new TypeReference<ResourceReconciliationRequest>() {},
            new TypeReference<List<ResourceReconciliationResponse>>() {},
            "CREATE"
    ),

    RESOURCE_RECONCILIATION_DELETE_BY_ID(
            "/api/v1/resources/reconciliations/{id}",
            Method.DELETE,
            null,
            "Delete resource reconciliation by id",
            null,
            null,
            null
    ),

    RESOURCE_OPERATION_HISTORY_EXPORT_GET(
            "/api/v1/export-analytics/export-operation-history",
            Method.GET,
            null,
            "Export resource operation history XLSX for explicit storage/start/end filters",
            null,
            null,
            null
    ),

    RESOURCE_OPERATION_HISTORY_GET(
            "/api/v1/statistics/resource-operation-history",
            Method.GET,
            null,
            "Get resource operation history",
            null,
            null,
            null
    ),

    // ========================================
    // RESOURCE VIEWER ENDPOINTS
    // ========================================
    RESOURCE_VIEWER_LIST_NAMES_GET(
            "/api/v1/resources-viewer/list/names", Method.GET, null,
            "Get named tracking resource lists", null,
            new TypeReference<List<SimpleEntityResponse>>() {}, null
    ),
    RESOURCE_VIEWER_LIST_GET(
            "/api/v1/resources-viewer/list/{id}", Method.GET, null,
            "Get named tracking resource list", null, null, null
    ),
    RESOURCE_VIEWER_LIST_CREATE(
            "/api/v1/resources-viewer/list", Method.POST, null,
            "Create named tracking resource list", null, null, null
    ),
    RESOURCE_VIEWER_LIST_UPDATE(
            "/api/v1/resources-viewer/list/{id}", Method.PUT, null,
            "Update named tracking resource list", null, null, null
    ),
    RESOURCE_VIEWER_LIST_DELETE(
            "/api/v1/resources-viewer/list/{id}", Method.DELETE, null,
            "Delete named tracking resource list", null, null, null
    ),
    RESOURCE_VIEWER_INVOICE_NUMBERS_GET(
            "/api/v1/resources-viewer/invoice-numbers", Method.GET, null,
            "Find resource viewer invoice numbers", null,
            new TypeReference<List<String>>() {}, null
    ),
    RESOURCE_VIEWER_INVOICES_GET(
            "/api/v1/resources-viewer/invoices", Method.GET, null,
            "Find resource relocations by exact invoice number", null,
            new TypeReference<List<ResourceViewerInvoiceResponse>>() {}, null
    ),
    RESOURCE_VIEWER_RECEIVERS_GET(
            "/api/v1/resources-viewer/receivers", Method.GET, null,
            "Get receiver hierarchy grouped by reporting units", null,
            new TypeReference<List<ResourceViewerReceiverGroupResponse>>() {}, null
    ),

    /**
     * Journal page + aggregated {@code sums} in one response.
     * Separate {@code /relocations/sum} was removed from the backend — clients read {@code sums}
     * from this payload (see tk-ui ResourceRelocationViewPage).
     */
    RESOURCE_VIEWER_RELOCATIONS_GET(
            "/api/v1/resources-viewer/relocations",
            Method.GET,
            "schemas/resource-viewer/resource-relocation-viewer-page-schema.json",
            "Get resource viewer relocation journal page (content + sums)",
            null,
            new TypeReference<PagedResourceRelocationViewerResponse>() {},
            null
    ),

    RESOURCE_VIEWER_EXPORT(
            "/api/v1/resources-viewer/export",
            Method.GET,
            null,
            "Export resource viewer relocation journal to Excel",
            null,
            new TypeReference<byte[]>() {},
            null
    ),

    // ========================================
    // RELOCATION ENDPOINTS
    // ========================================
    RELOCATION_GET_PAGE(
            "/api/v1/relocations",
            Method.GET,
            "schemas/relocations/relocation-paged-list-schema.json",
            "Get relocations page",
            null,
            new TypeReference<PagedRelocationResponse>() {},
            null
    ),

    RELOCATION_GET_TOTALS(
            "/api/v1/relocations/totals",
            Method.GET,
            "schemas/relocations/relocation-totals-response-schema.json",
            "Get filtered relocation totals by measurement unit",
            null,
            new TypeReference<Map<String, Object>>() {},
            null
    ),

    /** @deprecated use {@link #RELOCATION_GET_PAGE} */
    @Deprecated
    RELOCATION_GET_ALL_BY_STORE_ID(
            "/api/v1/relocations",
            Method.GET,
            "schemas/relocations/relocation-paged-list-schema.json",
            "Get relocations page (legacy alias)",
            null,
            new TypeReference<PagedRelocationResponse>() {},
            null
    ),

    RELOCATION_INVOICE_PARSE(
            "/api/v1/relocations/invoice-parse?recipientId={recipientId}",
            Method.POST, null, "Parse Excel invoice without saving a relocation",
            null, new TypeReference<Map<String, Object>>() {}, null
    ),

    RELOCATION_GET_CREATION_OPTIONS(
            "/api/v1/relocations/creation-options?storageId={id}",
            Method.GET,
            "schemas/relocations/relocation-creation-options-schema.json",
            "Get relocation creation options",
            null,
            new TypeReference<RelocationCreationOptionsResponse>() {},
            null
    ),

    EXPORT_EQUIPMENT_GET("/api/v1/export-analytics/equipment", Method.GET, null,
            "Export equipment to Excel", null, new TypeReference<byte[]>() {}, null),
    EQUIPMENT_POST_RECEIPTS("/api/v1/equipment/receipts", Method.POST, null,
            "Receive equipment through the current UI delivery endpoint",
            new TypeReference<EquipmentCreateRequest>() {}, new TypeReference<EquipmentCreateResponse>() {}, null),

    RELOCATION_GET_EXPORT(
            "/api/v1/relocations/export",
            Method.GET,
            null,
            "Export relocations to Excel",
            null,
            new TypeReference<byte[]>() {},
            null
    ),

    RELOCATION_POST_SEND(
            "/api/v1/relocations/send?generateInvoice=false",
            Method.POST,
            "schemas/relocations/relocation-response-schema.json",
            "Send resources (storage → storage/UNIT)",
            new TypeReference<RelocationOutputRequest>() {},
            new TypeReference<RelocationResponse>() {},
            "CREATE_RELOCATIONS"
    ),

    RELOCATION_POST_SEND_WITH_INVOICE(
            "/api/v1/relocations/send?generateInvoice=true",
            Method.POST,
            "schemas/relocations/relocation-response-schema.json",
            "Send resources with async invoice generation",
            new TypeReference<RelocationOutputRequest>() {},
            new TypeReference<RelocationResponse>() {},
            "CREATE_RELOCATIONS"
    ),

    MANUAL_INVOICE_LIST("/api/v1/relocation-invoices", Method.GET, null,
            "List standalone invoices", null, null, null),
    MANUAL_INVOICE_CREATE("/api/v1/relocation-invoices", Method.POST,
            "schemas/invoices/manual-invoice-response-schema.json", "Create invoice draft", null, null, null),
    MANUAL_INVOICE_GET("/api/v1/relocation-invoices/{id}?storageId={storageId}", Method.GET,
            "schemas/invoices/manual-invoice-response-schema.json", "Get standalone invoice", null, null, null),
    MANUAL_INVOICE_UPDATE("/api/v1/relocation-invoices/{id}", Method.PUT,
            "schemas/invoices/manual-invoice-response-schema.json", "Update invoice draft", null, null, null),
    MANUAL_INVOICE_DELETE("/api/v1/relocation-invoices/{id}?storageId={storageId}", Method.DELETE, null,
            "Delete invoice draft", null, null, null),
    MANUAL_INVOICE_GENERATE("/api/v1/relocation-invoices/{id}/generate?storageId={storageId}", Method.POST,
            "schemas/invoices/manual-invoice-response-schema.json", "Generate standalone invoice", null, null, null),
    MANUAL_INVOICE_RETURN("/api/v1/relocation-invoices/{id}/return?storageId={storageId}", Method.POST,
            "schemas/invoices/manual-invoice-response-schema.json", "Generate return invoice", null, null, null),
    MANUAL_INVOICE_PDF("/api/v1/relocation-invoices/{id}/pdf?storageId={storageId}", Method.GET, null,
            "Download standalone invoice PDF", null, null, null),
    MANUAL_INVOICE_RETURN_PDF("/api/v1/relocation-invoices/{id}/return/pdf?storageId={storageId}", Method.GET, null,
            "Download return invoice PDF", null, null, null),

    INVOICE_GET_EXISTS(
            "/api/v1/invoice/{id}/exists",
            Method.GET,
            null,
            "Check whether invoice file exists for relocation",
            null,
            new TypeReference<java.util.Map<String, Boolean>>() {},
            null
    ),

    INVOICE_GET_EXTERNAL_DOWNLOAD(
            "/api/v1/invoice/{id}/external-invoice?storageId={storageId}",
            Method.GET, null, "Download original attachment from an external receipt",
            null, new TypeReference<byte[]>() {}, null
    ),

    INVOICE_GET_DOWNLOAD(
            "/api/v1/invoice/{id}",
            Method.GET,
            null,
            "Download generated invoice file",
            null,
            new TypeReference<byte[]>() {},
            null
    ),

    INVOICE_POST_GENERATE(
            "/api/v1/invoice/generate/{storageId}/{relocationId}",
            Method.POST,
            null,
            "Generate invoice PDF for relocation",
            new TypeReference<InvoiceDataRequest>() {},
            null,
            "GENERATE_INVOICE"
    ),

    /** @deprecated use {@link #RELOCATION_POST_SEND} */
    @Deprecated
    RELOCATION_POST_CREATE_BY_STORE_ID(
            "/api/v1/relocations/send?generateInvoice=false",
            Method.POST,
            "schemas/relocations/relocation-response-schema.json",
            "Send resources (legacy alias)",
            new TypeReference<RelocationOutputRequest>() {},
            new TypeReference<RelocationResponse>() {},
            "CREATE_RELOCATIONS"
    ),

    RELOCATION_FILE_GET("/api/v1/relocations/{id}/files/{fileId}?storageId={storageId}",
            Method.GET, null, "Download receipt document", null, new TypeReference<byte[]>() {}, null),
    RELOCATION_FILES_ZIP("/api/v1/relocations/{id}/files/zip?storageId={storageId}",
            Method.GET, null, "Download all receipt documents", null, new TypeReference<byte[]>() {}, null),

    RELOCATION_POST_RECEIVE(
            "/api/v1/relocations/receive",
            Method.POST,
            "schemas/relocations/relocation-response-schema.json",
            "Receive resources (SUPPLIER→storage or CREW→storage return, AUTO_FINISHED)",
            new TypeReference<RelocationInputRequest>() {},
            new TypeReference<RelocationResponse>() {},
            null
    ),

    RELOCATION_PUT_RESOLVE(
            "/api/v1/relocations/{id}/resolve?storageId={storageId}",
            Method.PUT,
            "schemas/relocations/relocation-response-schema.json",
            "Resolve relocation state",
            new TypeReference<RelocationUpdateRequest>() {},
            new TypeReference<RelocationResponse>() {},
            null
    ),

    RELOCATION_PUT_UPDATE_SEND(
            "/api/v1/relocations/{id}/send?storageId={storageId}",
            Method.PUT,
            "schemas/relocations/relocation-response-schema.json",
            "Edit outbound relocation (CREATED in-transit or AUTO_FINISHED)",
            new TypeReference<RelocationOutputEditRequest>() {},
            new TypeReference<RelocationResponse>() {},
            null
    ),

    RELOCATION_PUT_UPDATE_RECEIVE(
            "/api/v1/relocations/{id}/receive?storageId={storageId}",
            Method.PUT,
            "schemas/relocations/relocation-response-schema.json",
            "Edit inbound relocation (AUTO_FINISHED)",
            new TypeReference<RelocationInputEditRequest>() {},
            new TypeReference<RelocationResponse>() {},
            null
    ),

    RELOCATION_DELETE(
            "/api/v1/relocations/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete AUTO_FINISHED relocation",
            null,
            new TypeReference<Void>() {},
            null
    ),

    // ========================================
    // INCIDENT ENDPOINTS (надзвичайна подія)
    // ========================================
    INCIDENT_POST_CREATE(
            "/api/v1/incidents/relocations",
            Method.POST,
            null,
            "Create relocation incident (full cargo loss)",
            new TypeReference<RelocationIncidentRequest>() {},
            new TypeReference<Void>() {},
            null
    ),

    INCIDENT_STORAGE_CREATE(
            "/api/v1/incidents/storages", Method.POST, null,
            "Create an incident at a fly point",
            new TypeReference<Map<String, Object>>() {}, new TypeReference<Void>() {}, null
    ),
    INCIDENT_STORAGE_LIST(
            "/api/v1/incidents/storages/{id}", Method.GET, null,
            "List incidents at a fly point",
            null, new TypeReference<List<Map<String, Object>>>() {}, null
    ),
    INCIDENT_STORAGE_DELETE(
            "/api/v1/incidents/{id}", Method.DELETE, null,
            "Cancel a storage incident", null, new TypeReference<Void>() {}, null
    ),

    INCIDENT_GET_BY_RELOCATION(
            "/api/v1/incidents/relocations/{id}",
            Method.GET,
            "schemas/incidents/relocation-incident-response-schema.json",
            "Get incident by relocation id",
            null,
            new TypeReference<RelocationIncidentResponse>() {},
            null
    ),

    INCIDENT_DELETE_BY_RELOCATION(
            "/api/v1/incidents/relocations/{id}",
            Method.DELETE,
            null,
            "Delete incident by relocation id",
            null,
            new TypeReference<Void>() {},
            null
    ),

    // ========================================
    // EQUIPMENT RELOCATION ENDPOINTS
    // ========================================
    EQUIPMENT_RELOCATION_POST_SEND(
            "/api/v1/relocations/equipment/send",
            Method.POST,
            "schemas/relocations/relocation-response-schema.json",
            "Send equipment relocation",
            new TypeReference<EquipmentRelocationSendRequest>() {},
            new TypeReference<RelocationResponse>() {},
            null
    ),

    EQUIPMENT_RELOCATION_PUT_UPDATE_SEND(
            "/api/v1/relocations/equipment/{id}/send?storageId={storageId}",
            Method.PUT,
            "schemas/relocations/relocation-response-schema.json",
            "Edit equipment outbound relocation",
            new TypeReference<EquipmentRelocationSendEditRequest>() {},
            new TypeReference<RelocationResponse>() {},
            null
    ),

    EQUIPMENT_RELOCATION_PUT_UPDATE_RECEIVE(
            "/api/v1/relocations/equipment/{id}/receive?storageId={storageId}",
            Method.PUT,
            "schemas/relocations/relocation-response-schema.json",
            "Edit equipment inbound relocation",
            new TypeReference<EquipmentRelocationReceiveEditRequest>() {},
            new TypeReference<RelocationResponse>() {},
            null
    ),

    // ========================================
    // EQUIPMENT ENDPOINTS
    // ========================================
    EQUIPMENT_GET_PAGE(
            "/api/v1/equipment",
            Method.GET,
            "schemas/equipment/equipment-page-schema.json",
            "Get equipment page",
            null,
            new TypeReference<PagedEquipmentResponse>() {},
            null
    ),

    EQUIPMENT_MODEL_ARCHIVE(
            "/api/v1/equipment/models/{id}/archive", Method.PUT, null,
            "Archive equipment model", null, new TypeReference<Void>() {}, null
    ),

    EQUIPMENT_SUGGESTIONS(
            "/api/v1/equipment/suggestions", Method.GET, null,
            "Suggest active equipment models", null, new TypeReference<List<Map<String, Object>>>() {}, null
    ),

    EQUIPMENT_MODELS_GET_PAGE(
            "/api/v1/equipment/models",
            Method.GET,
            "schemas/equipment/equipment-model-page-schema.json",
            "Get equipment model dictionary",
            null,
            new TypeReference<EquipmentModelPageResponse>() {},
            null
    ),

    EQUIPMENT_UPDATE_PROVIDER(
            "/api/v1/equipment/provider", Method.PUT, null,
            "Atomically update selected equipment supply source", null,
            new TypeReference<Map<String, Object>>() {}, null
    ),

    EQUIPMENT_GET_BY_ID(
            "/api/v1/equipment/{id}",
            Method.GET,
            "schemas/equipment/equipment-response-schema.json",
            "Get equipment by id",
            null,
            new TypeReference<EquipmentResponse>() {},
            null
    ),

    EQUIPMENT_KIT_CREATE(
            "/api/v1/equipment/kits", Method.POST, null,
            "Create equipment kit", null, new TypeReference<Map<String, Object>>() {}, null
    ),

    EQUIPMENT_KIT_GET_BY_ID(
            "/api/v1/equipment/kits/{id}", Method.GET, null,
            "Get equipment kit by id", null, new TypeReference<Map<String, Object>>() {}, null
    ),

    EQUIPMENT_KIT_UNGROUP(
            "/api/v1/equipment/kits/{id}/ungroup", Method.POST, null,
            "Ungroup equipment kit", null, new TypeReference<Map<String, Object>>() {}, null
    ),

    EQUIPMENT_KIT_TAKE_OUT(
            "/api/v1/equipment/kits/{id}/take-out", Method.POST, null,
            "Take owned parts out of equipment kit", null, new TypeReference<Map<String, Object>>() {}, null
    ),

    EQUIPMENT_CATEGORY_GET_ALL(
            "/api/v1/equipment-categories",
            Method.GET,
            "schemas/equipment/equipment-category-list-schema.json",
            "Get equipment categories",
            null,
            new TypeReference<List<EquipmentCategoryResponse>>() {},
            null
    ),

    EQUIPMENT_CATEGORY_GET_BY_ID(
            "/api/v1/equipment-categories/{id}",
            Method.GET,
            null,
            "Get equipment category by id",
            null,
            new TypeReference<EquipmentCategoryResponse>() {},
            null
    ),

    EQUIPMENT_CATEGORY_POST_CREATE(
            "/api/v1/equipment-categories",
            Method.POST,
            null,
            "Create equipment category",
            new TypeReference<EquipmentCategoryRequest>() {},
            new TypeReference<EquipmentCategoryResponse>() {},
            "CREATE_EQUIPMENT_CATEGORY"
    ),

    EQUIPMENT_CATEGORY_PUT_UPDATE(
            "/api/v1/equipment-categories/{id}",
            Method.PUT,
            null,
            "Update equipment category",
            new TypeReference<EquipmentCategoryRequest>() {},
            new TypeReference<EquipmentCategoryResponse>() {},
            "UPDATE_EQUIPMENT_CATEGORY"
    ),

    EQUIPMENT_CATEGORY_DELETE(
            "/api/v1/equipment-categories/{id}",
            Method.DELETE,
            null,
            "Delete equipment category",
            null,
            null,
            "DELETE_EQUIPMENT_CATEGORY"
    ),

    EQUIPMENT_POST_CREATE(
            "/api/v1/equipment",
            Method.POST,
            "schemas/equipment/equipment-create-list-schema.json",
            "Create equipment",
            new TypeReference<EquipmentCreateRequest>() {},
            new TypeReference<EquipmentCreateResponse>() {},
            null
    ),

    EQUIPMENT_PUT_STATUS(
            "/api/v1/equipment/{id}/status",
            Method.PUT,
            "schemas/equipment/equipment-response-schema.json",
            "Change equipment status",
            new TypeReference<EquipmentStatusUpdateRequest>() {},
            new TypeReference<EquipmentResponse>() {},
            null
    ),

    EQUIPMENT_GET_GROUPED(
            "/api/v1/equipment/grouped",
            Method.GET,
            "schemas/equipment/equipment-grouped-page-schema.json",
            "Get grouped equipment page",
            null,
            new TypeReference<PagedEquipmentGroupResponse>() {},
            null
    ),

    EQUIPMENT_POST_ASSIGNMENT(
            "/api/v1/equipment/{id}/assignments",
            Method.POST,
            "schemas/equipment/equipment-response-schema.json",
            "Assign equipment to employee",
            new TypeReference<EquipmentAssignmentRequest>() {},
            new TypeReference<EquipmentResponse>() {},
            null
    ),

    EQUIPMENT_GET_HISTORY(
            "/api/v1/equipment/history",
            Method.GET,
            null,
            "Get equipment operation history for a storage and period",
            null,
            null,
            null
    ),

    EQUIPMENT_HISTORY_EXPORT_GET(
            "/api/v1/equipment/history/export",
            Method.GET,
            null,
            "Export equipment history XLSX for parentStorageId/fromDate/toDate",
            null,
            null,
            null
    ),

    EQUIPMENT_GET_UNIT_HISTORY(
            "/api/v1/equipment/{id}/history",
            Method.GET,
            null,
            "Get operation and assignment history for one equipment unit",
            null,
            new TypeReference<List<EquipmentHistoryResponse>>() {},
            null
    ),

    // ========================================
    // EMPLOYEE ENDPOINTS
    // ========================================
    EMPLOYEE_GET_PAGE(
            "/api/v1/employees",
            Method.GET,
            "schemas/employee/employee-page-schema.json",
            "Get employees page",
            null,
            new TypeReference<PagedEmployeeResponse>() {},
            null
    ),

    EMPLOYEE_POST_CREATE(
            "/api/v1/employees",
            Method.POST,
            "schemas/employee/employee-response-schema.json",
            "Create employee",
            new TypeReference<EmployeeRequest>() {},
            new TypeReference<EmployeeResponse>() {},
            "CREATE"
    ),

    EMPLOYEE_PUT_UPDATE(
            "/api/v1/employees/{id}",
            Method.PUT,
            "schemas/employee/employee-response-schema.json",
            "Update employee",
            new TypeReference<EmployeeRequest>() {},
            new TypeReference<EmployeeResponse>() {},
            "UPDATE_EMPLOYEE"
    ),

    EMPLOYEE_DELETE(
            "/api/v1/employees/{id}",
            Method.DELETE,
            null,
            "Soft-delete employee",
            null,
            null,
            "DELETE_EMPLOYEE"
    ),

    // ========================================
    // SHIFT ENDPOINTS
    // ========================================
    SHIFT_GET_ALL(
            "/api/v1/shifts/{storageId}",
            Method.GET,
            null,
            "Get shifts for storage",
            null,
            new TypeReference<List<ShiftResponse>>() {},
            null
    ),

    SHIFT_GET_BY_ID(
            "/api/v1/shifts/{id}/{storageId}",
            Method.GET,
            null,
            "Get shift by id",
            null,
            new TypeReference<ShiftResponse>() {},
            null
    ),

    SHIFT_POST_CREATE(
            "/api/v1/shifts/{storageId}",
            Method.POST,
            null,
            "Create shift",
            new TypeReference<ShiftRequest>() {},
            new TypeReference<ShiftResponse>() {},
            "CREATE_SHIFT"
    ),

    SHIFT_PUT_UPDATE(
            "/api/v1/shifts/{id}/{storageId}",
            Method.PUT,
            null,
            "Update shift",
            new TypeReference<ShiftRequest>() {},
            new TypeReference<ShiftResponse>() {},
            "UPDATE_SHIFT"
    ),

    SHIFT_DELETE(
            "/api/v1/shifts/{id}/{storageId}",
            Method.DELETE,
            null,
            "Delete shift",
            null,
            null,
            "DELETE_SHIFT"
    ),

    // ========================================
    // PRODUCTION ORDER ENDPOINTS
    // ========================================
    PRODUCTION_ORDER_GET_PAGE(
            "/api/v1/production-orders",
            Method.GET,
            null,
            "Get production orders page",
            null,
            null,
            null
    ),

    PRODUCTION_ORDER_GET_BY_ID(
            "/api/v1/production-orders/{id}",
            Method.GET,
            null,
            "Get production order by id",
            null,
            new TypeReference<ProductionOrderResponse>() {},
            null
    ),

    PRODUCTION_ORDER_POST_CREATE(
            "/api/v1/production-orders",
            Method.POST,
            null,
            "Create production order",
            new TypeReference<ProductionOrderRequest>() {},
            new TypeReference<ProductionOrderResponse>() {},
            "CREATE_PRODUCTION_ORDER"
    ),

    PRODUCTION_ORDER_PUT_UPDATE(
            "/api/v1/production-orders/{id}",
            Method.PUT,
            null,
            "Update production order",
            new TypeReference<ProductionOrderRequest>() {},
            new TypeReference<ProductionOrderResponse>() {},
            "UPDATE_PRODUCTION_ORDER"
    ),

    PRODUCTION_ORDER_DELETE(
            "/api/v1/production-orders/{id}",
            Method.DELETE,
            null,
            "Delete production order",
            null,
            null,
            "DELETE_PRODUCTION_ORDER"
    ),

    PRODUCTION_ORDER_PUT_CANCEL(
            "/api/v1/production-orders/{id}/cancel",
            Method.PUT,
            null,
            "Cancel production order",
            null,
            new TypeReference<ProductionOrderResponse>() {},
            null
    ),

    PRODUCTION_ORDER_GET_HOLDS(
            "/api/v1/production-orders/{id}/holds",
            Method.GET,
            null,
            "Get production order holds",
            null,
            null,
            null
    ),

    PRODUCTION_ORDER_GET_TASKS(
            "/api/v1/production-orders/{id}/tasks",
            Method.GET,
            null,
            "Get production order tasks",
            null,
            null,
            null
    ),

    PRODUCTION_ORDER_GET_TARGET_LOCATIONS(
            "/api/v1/production-orders/target-locations",
            Method.GET,
            null,
            "Get production order target locations",
            null,
            new TypeReference<List<SimpleEntityResponse>>() {},
            null
    ),

    PRODUCTION_ORDER_GET_LINKABLE_ORDERS(
            "/api/v1/production-orders/linkable-orders",
            Method.GET,
            null,
            "Get warehouse orders linkable to a production order",
            null,
            null,
            null
    ),

    PRODUCTION_ORDER_POST_DECOMPOSE(
            "/api/v1/production-orders/{id}/decompose",
            Method.POST,
            null,
            "Decompose production order",
            new TypeReference<DecompositionRequest>() {},
            new TypeReference<DecompositionResponse>() {},
            null
    ),

    PRODUCTION_ORDER_POST_GENERATE(
            "/api/v1/production-orders/{id}/generate",
            Method.POST,
            null,
            "Generate production order tasks",
            new TypeReference<DecompositionRequest>() {},
            null,
            "GENERATE_PRODUCTION_ORDER"
    ),

    PRODUCTION_ORDER_SEND_DELEGATIONS(
            "/api/v1/production-orders/{id}/delegations", Method.POST, null,
            "Send production group requests", new TypeReference<DecompositionRequest>() {}, null, null
    ),
    PRODUCTION_ORDER_GET_DELEGATIONS(
            "/api/v1/production-orders/{id}/delegations", Method.GET, null,
            "Get production group requests", null, null, null
    ),
    PRODUCTION_DELEGATION_QUEUE(
            "/api/v1/production-order-delegations", Method.GET, null,
            "Get caller production group queue", null, null, null
    ),
    PRODUCTION_DELEGATION_GET_PLAN(
            "/api/v1/production-order-delegations/{id}/plan", Method.GET, null,
            "Get group request plan", null, null, null
    ),
    PRODUCTION_DELEGATION_DECOMPOSE(
            "/api/v1/production-order-delegations/{id}/decompose", Method.POST, null,
            "Decompose group request", new TypeReference<DecompositionRequest>() {}, null, null
    ),
    PRODUCTION_DELEGATION_ANSWER(
            "/api/v1/production-order-delegations/{id}/plan", Method.PUT, null,
            "Answer group request", new TypeReference<java.util.Map<String, Object>>() {}, null, null
    ),

    PRODUCTION_ORDER_GET_LINKED_ORDERS(
            "/api/v1/production-orders/{id}/orders",
            Method.GET,
            null,
            "Get warehouse orders linked to a production order",
            null,
            null,
            null
    ),

    PRODUCTION_ORDER_POST_LINK_ORDER(
            "/api/v1/production-orders/{id}/orders",
            Method.POST,
            null,
            "Link warehouse order to a production order",
            new TypeReference<ProductionOrderLinkRequest>() {},
            null,
            "LINK_PRODUCTION_ORDER"
    ),

    PRODUCTION_ORDER_DELETE_UNLINK_ORDER(
            "/api/v1/production-orders/{id}/orders/{orderId}",
            Method.DELETE,
            null,
            "Unlink warehouse order from a production order",
            null,
            null,
            "UNLINK_PRODUCTION_ORDER"
    ),

    // ========================================
    // ANALYTICS / AUDIT ENDPOINTS
    // ========================================
    FOR_BOSS_TOTALS_GET(
            "/api/v1/analytics/dashboards/for-boss/totals", Method.GET,
            null, "Boss report totals", null, null, null
    ),
    FOR_BOSS_AMMO_GET(
            "/api/v1/analytics/dashboards/for-boss/aggregated-ammo", Method.GET,
            null, "Boss report ammunition by recipient group", null, null, null
    ),
    FOR_BOSS_INITIATORS_GET(
            "/api/v1/analytics/dashboards/for-boss/aggregated-initiators", Method.GET,
            null, "Boss report initiators by recipient group", null, null, null
    ),
    FAITA_MAPPING_AMMO_GET("/api/v1/faita-mapping/ammunition", Method.GET,
            null, "FAITA ammunition aliases", null, null, null),
    FAITA_MAPPING_INITIATORS_GET("/api/v1/faita-mapping/initiators", Method.GET,
            null, "FAITA initiator aliases", null, null, null),
    FAITA_MAPPING_AMMO_UNMAPPED_GET("/api/v1/faita-mapping/ammunition/unmapped", Method.GET,
            null, "FAITA ammunition without usable mappings", null, null, null),
    FAITA_MAPPING_INITIATORS_UNMAPPED_GET("/api/v1/faita-mapping/initiators/unmapped", Method.GET,
            null, "FAITA initiators without usable mappings", null, null, null),
    FAITA_MAPPING_AMMO_ALIAS_UNITS("/api/v1/faita-mapping/ammunition/{id}/units", Method.GET,
            null, "Usage for a FAITA ammunition alias", null, null, null),
    FAITA_MAPPING_INITIATOR_ALIAS_UNITS("/api/v1/faita-mapping/initiators/{id}/units", Method.GET,
            null, "Usage for a FAITA initiator alias", null, null, null),
    FAITA_MAPPING_UNMAPPED_AMMO_UNITS("/api/v1/faita-mapping/ammunition/unmapped/{id}/units", Method.GET,
            null, "Usage for unmapped FAITA ammunition", null, null, null),
    FAITA_MAPPING_UNMAPPED_INITIATOR_UNITS("/api/v1/faita-mapping/initiators/unmapped/{id}/units", Method.GET,
            null, "Usage for an unmapped FAITA initiator", null, null, null),
    FAITA_MAPPING_UNMAPPED_PART_UNITS("/api/v1/faita-mapping/ammunition/unmapped/by-name/units", Method.GET,
            null, "Usage for an unmapped FAITA part by name", null, null, null),
    FAITA_MAPPING_AMMO_UPDATE("/api/v1/faita-mapping/ammunition/{id}", Method.PUT,
            null, "Update FAITA ammunition alias", null, null, null),
    FAITA_MAPPING_INITIATORS_UPDATE("/api/v1/faita-mapping/initiators/{id}", Method.PUT,
            null, "Update FAITA initiator alias", null, null, null),
    FAITA_MAPPING_AMMO_CREATE("/api/v1/faita-mapping/ammunition", Method.POST,
            null, "Create FAITA ammunition alias", null, null, null),
    FAITA_MAPPING_INITIATORS_CREATE("/api/v1/faita-mapping/initiators", Method.POST,
            null, "Create FAITA initiator alias", null, null, null),
    FAITA_MAPPING_AMMO_DELETE("/api/v1/faita-mapping/ammunition/{id}", Method.DELETE,
            null, "Delete FAITA ammunition alias", null, null, null),
    FAITA_MAPPING_INITIATORS_DELETE("/api/v1/faita-mapping/initiators/{id}", Method.DELETE,
            null, "Delete FAITA initiator alias", null, null, null),

    FOR_BOSS_UNITS_GET(
            "/api/v1/analytics/dashboards/for-boss/aggregated-ammo-by-units", Method.GET,
            null, "Boss report ammunition by unit", null, null, null
    ),
    FOR_BOSS_KIND_GET(
            "/api/v1/analytics/dashboards/for-boss/aggregated-ammo-by-kind", Method.GET,
            null, "Boss report ammunition by kind", null, null, null
    ),
    FOR_BOSS_EXPORT_GET(
            "/api/v1/analytics/dashboards/for-boss/export", Method.GET,
            null, "Boss report Excel export", null, null, null
    ),

    PRODUCTION_ANALYTIC_EXPORT_GET(
            "/api/v1/production/analytic/export",
            Method.GET,
            null,
            "Export production analytics workbook",
            null,
            null,
            null
    ),

    PRODUCTION_ASSEMBLY_TIMELINE_GET(
            "/api/v1/production/analytic/assembly/timeline", Method.GET,
            null, "Get serial production timeline by date and resource", null, null, null
    ),

    PRODUCTION_ASSEMBLY_OUTPUT_GET(
            "/api/v1/production/analytic/assembly/output", Method.GET,
            null, "Get serial production totals by output resource", null, null, null
    ),

    PRODUCTION_ASSEMBLY_INPUT_GET(
            "/api/v1/production/analytic/assembly/input", Method.GET,
            null, "Get serial production totals by consumed resource", null, null, null
    ),

    UNIT_ANALYTICS_GET(
            "/api/v1/unit-analytics",
            Method.GET,
            null,
            "Get unit analytics",
            null,
            null,
            null
    ),

    UNIT_ANALYTICS_BY_MONTH_GET(
            "/api/v1/unit-analytics/by-month", Method.GET, null,
            "Get unit analytics by month", null, null, null
    ),

    UNIT_ANALYTICS_BY_RESOURCE_GET(
            "/api/v1/unit-analytics/by-resource", Method.GET, null,
            "Get unit analytics by resource", null, null, null
    ),

    AUDIT_LOG_GET_PAGE(
            "/api/v1/audit-log",
            Method.GET,
            null,
            "Get audit log page",
            null,
            null,
            null
    ),

    ANALYTICS_SESSIONS_GET(
            "/api/v1/analytics/sessions",
            Method.GET,
            null,
            "Get user session analytics",
            null,
            null,
            null
    ),

    PLAN_ANALYTIC_ROWS_GET(
            "/api/v1/analytics/plan/rows",
            Method.GET,
            "schemas/plan-analytic/plan-analytic-page-schema.json",
            "Plan analytics rows: produced / relocated / used / stock for a resource or category selection",
            null,
            null,
            null
    ),

    PLAN_ANALYTIC_EXPORT_GET(
            "/api/v1/analytics/plan/export",
            Method.GET,
            null,
            "Plan analytics XLSX: totals and all filtered resources",
            null,
            null,
            null
    ),

    PLAN_ANALYTIC_STOCK_GET(
            "/api/v1/analytics/plan/stock/{resourceId}",
            Method.GET,
            "schemas/plan-analytic/plan-analytic-stock-schema.json",
            "Plan analytics stock locations for a resource (Цукрарня vs other PM storages)",
            null,
            null,
            null
    ),

    // ========================================
    // DEFECT ENDPOINTS ("Брак")
    // ========================================
    DEFECT_GET_PAGE(
            "/api/v1/defects",
            Method.GET,
            "schemas/defect/defect-paged-list-schema.json",
            "Get defects page (filtered by storageIds, resourceSearch, dates, types)",
            null,
            null,
            null
    ),

    DEFECT_GET_BY_ID(
            "/api/v1/defects/{id}?storageId={storageId}",
            Method.GET,
            "schemas/defect/defect-response-schema.json",
            "Get defect by id",
            null,
            new TypeReference<DefectResponse>() {},
            null
    ),

    DEFECT_GET_LINKED_PRODUCTION_IDS(
            "/api/v1/defects/linked-production-ids",
            Method.GET,
            null,
            "Get production process ids available for production defects",
            null,
            new TypeReference<List<Long>>() {},
            null
    ),

    DEFECT_GET_LINKED_RELOCATION_IDS(
            "/api/v1/defects/linked-relocation-ids",
            Method.GET,
            null,
            "Get relocation ids available for relocation defects",
            null,
            new TypeReference<List<Long>>() {},
            null
    ),

    DEFECT_ATTACHMENT_GET(
            "/api/v1/defects/{id}/attachments/{fileName}", Method.GET, null,
            "Download defect attachment", null, null, null
    ),

    DEFECT_POST_CREATE(
            "/api/v1/defects",
            Method.POST,
            "schemas/defect/defect-response-schema.json",
            "Create defect",
            new TypeReference<DefectRequest>() {},
            new TypeReference<DefectResponse>() {},
            "CREATE_DEFECT"
    ),

    DEFECT_PUT_UPDATE(
            "/api/v1/defects/{id}",
            Method.PUT,
            "schemas/defect/defect-response-schema.json",
            "Update defect",
            new TypeReference<DefectRequest>() {},
            new TypeReference<DefectResponse>() {},
            "UPDATE_DEFECT"
    ),

    DEFECT_DELETE(
            "/api/v1/defects/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Delete defect (restores remaining amount to stock)",
            null,
            new TypeReference<Void>() {},
            null
    ),

    DEFECT_POST_WRITE_OFF(
            "/api/v1/defects/write-off",
            Method.POST,
            "schemas/defect/defect-write-off-response-schema.json",
            "Write off defect ('Списати')",
            new TypeReference<DefectWriteOffRequest>() {},
            new TypeReference<DefectWriteOffResponse>() {},
            "CREATE_DEFECT_WRITE_OFF"
    ),

    DEFECT_GET_WRITE_OFFS(
            "/api/v1/defects/write-off/{defectId}?storageId={storageId}",
            Method.GET,
            null,
            "Get write-offs for a defect",
            null,
            new TypeReference<List<DefectWriteOffResponse>>() {},
            null
    ),

    DEFECT_DELETE_WRITE_OFF(
            "/api/v1/defects/write-off/{id}?storageId={storageId}",
            Method.DELETE,
            null,
            "Cancel (delete) a defect write-off",
            null,
            new TypeReference<Void>() {},
            null
    ),

    // ========================================
    // USER MANAGEMENT ENDPOINTS
    // ========================================

    USER_GET_ME(
            "/api/v1/users/me",
            Method.GET,
            "schemas/users/user-me-response-schema.json",
            "Get current authenticated user profile",
            null,
            new TypeReference<UserMeResponse>() {},
            null
    ),

    USER_GET_PAGE(
            "/api/v1/users",
            Method.GET,
            "schemas/users/user-page-schema.json",
            "Get paginated users list",
            null,
            new TypeReference<PagedUserResponse>() {},
            null
    ),

    USER_GET_BY_ID(
            "/api/v1/users/{id}",
            Method.GET,
            "schemas/users/user-response-schema.json",
            "Get user by Keycloak id",
            null,
            new TypeReference<UserModelResponse>() {},
            null
    ),

    USER_POST_CREATE(
            "/api/v1/users",
            Method.POST,
            "schemas/users/one-time-credentials-schema.json",
            "Create Keycloak user",
            new TypeReference<UserRequest>() {},
            new TypeReference<OneTimeUserCredentialsResponse>() {},
            "CREATE"
    ),

    USER_POST_RESET_MFA(
            "/api/v1/users/{id}/reset-mfa",
            Method.POST,
            null,
            "Reset user two-factor authentication",
            null,
            null,
            "RESET_MFA"
    ),

    USER_POST_RESET_PASSWORD(
            "/api/v1/users/{id}/reset-password",
            Method.POST,
            "schemas/users/one-time-credentials-schema.json",
            "Reset user password to a temporary credential",
            null,
            new TypeReference<OneTimeUserCredentialsResponse>() {},
            "RESET_PASSWORD"
    ),

    USER_PUT_UPDATE(
            "/api/v1/users/{id}",
            Method.PUT,
            "schemas/users/user-response-schema.json",
            "Update Keycloak user",
            new TypeReference<UserRequest>() {},
            new TypeReference<UserModelResponse>() {},
            "UPDATE"
    ),

    // ========================================
    // ACCESS MANAGEMENT ENDPOINTS (DB-backed roles and grants)
    // ========================================

    ACCESS_GET_CATALOG(
            "/api/v1/access/catalog",
            Method.GET,
            "schemas/access/permission-list-schema.json",
            "Get canonical permission catalog",
            null,
            new TypeReference<List<AccessPermissionResponse>>() {},
            null
    ),

    EQUIPMENT_PUT_ASSIGNMENT_RETURN(
            "/api/v1/equipment/{id}/assignments/return",
            Method.PUT,
            "schemas/equipment/equipment-response-schema.json",
            "Return assigned equipment",
            null,
            new TypeReference<EquipmentResponse>() {},
            null
    ),

    ACCESS_GET_ROLES(
            "/api/v1/access/roles",
            Method.GET,
            "schemas/access/role-list-schema.json",
            "Get access roles",
            null,
            new TypeReference<List<AccessRoleResponse>>() {},
            null
    ),

    ACCESS_GET_ROLE(
            "/api/v1/access/roles/{id}",
            Method.GET,
            "schemas/access/role-response-schema.json",
            "Get access role",
            null,
            new TypeReference<AccessRoleResponse>() {},
            null
    ),

    ACCESS_POST_ROLE(
            "/api/v1/access/roles",
            Method.POST,
            "schemas/access/role-response-schema.json",
            "Create custom access role",
            new TypeReference<AccessRoleRequest>() {},
            new TypeReference<AccessRoleResponse>() {},
            "CREATE_ACCESS_ROLE"
    ),

    ACCESS_PUT_ROLE(
            "/api/v1/access/roles/{id}",
            Method.PUT,
            "schemas/access/role-response-schema.json",
            "Update custom access role",
            new TypeReference<AccessRoleRequest>() {},
            new TypeReference<AccessRoleResponse>() {},
            "UPDATE_ACCESS_ROLE"
    ),

    ACCESS_POST_CLONE_ROLE(
            "/api/v1/access/roles/{id}/clone",
            Method.POST,
            "schemas/access/role-response-schema.json",
            "Clone access role",
            new TypeReference<AccessRoleCloneRequest>() {},
            new TypeReference<AccessRoleResponse>() {},
            "CLONE_ACCESS_ROLE"
    ),

    ACCESS_DELETE_ROLE(
            "/api/v1/access/roles/{id}",
            Method.DELETE,
            null,
            "Delete custom access role",
            null,
            new TypeReference<Void>() {},
            "DELETE_ACCESS_ROLE"
    ),

    ACCESS_GET_ROLE_HOLDERS(
            "/api/v1/access/roles/{id}/holders",
            Method.GET,
            "schemas/access/grant-list-schema.json",
            "Get active holders of an access role",
            null,
            new TypeReference<List<AccessGrantResponse>>() {},
            null
    ),

    ACCESS_GET_USER_GRANTS(
            "/api/v1/access/users/{id}/grants",
            Method.GET,
            "schemas/access/grant-list-schema.json",
            "Get user access grants",
            null,
            new TypeReference<List<AccessGrantResponse>>() {},
            null
    ),

    ACCESS_POST_USER_GRANTS(
            "/api/v1/access/users/{id}/grants",
            Method.POST,
            "schemas/access/grant-list-schema.json",
            "Grant roles or permissions to user",
            new TypeReference<AccessGrantRequest>() {},
            new TypeReference<List<AccessGrantResponse>>() {},
            "GRANT_ACCESS"
    ),

    ACCESS_PUT_GRANT_SCOPE(
            "/api/v1/access/grants/{id}",
            Method.PUT,
            "schemas/access/grant-response-schema.json",
            "Change access grant scope",
            new TypeReference<AccessGrantScopeRequest>() {},
            new TypeReference<AccessGrantResponse>() {},
            "CHANGE_ACCESS_SCOPE"
    ),

    ACCESS_POST_REVOKE_GRANT(
            "/api/v1/access/grants/{id}/revoke",
            Method.POST,
            "schemas/access/grant-response-schema.json",
            "Revoke access grant",
            new TypeReference<AccessRevokeRequest>() {},
            new TypeReference<AccessGrantResponse>() {},
            "REVOKE_ACCESS"
    ),

    ACCESS_GET_USER_EFFECTIVE(
            "/api/v1/access/users/{id}/effective",
            Method.GET,
            "schemas/access/effective-list-schema.json",
            "Get effective permissions for user",
            null,
            new TypeReference<List<EffectivePermissionResponse>>() {},
            null
    ),

    ACCESS_GET_STORAGE_HOLDERS(
            "/api/v1/access/storages/{id}/holders",
            Method.GET,
            "schemas/access/grant-list-schema.json",
            "Get access grants covering storage",
            null,
            new TypeReference<List<AccessGrantResponse>>() {},
            null
    ),

    // ========================================
    // INTERNAL API (whatsapp-bot, delivery-bot)
    // ========================================

    INTERNAL_STORAGE_GET_ALL(
            "/api/v1/internal/storages",
            Method.GET,
            null,
            "Internal storages export for whatsapp-bot inventory sync",
            null,
            new TypeReference<List<StorageInternalResponse>>() {},
            null
    ),

    INTERNAL_STORAGE_GET_STRUCTURE(
            "/api/v1/internal/storages/structure",
            Method.GET,
            "schemas/storages/storage-structure-internal-list-schema.json",
            "Internal flat storage structure for delivery-bot location hierarchy",
            null,
            new TypeReference<List<StorageViewInternalResponse>>() {},
            null
    ),

    INTERNAL_RELOCATION_GET_ALL(
            "/api/v1/internal/relocations",
            Method.GET,
            null,
            "Paged internal relocations export for delivery-bot sync",
            null,
            new TypeReference<PagedRelocationInternalResponse>() {},
            null
    );


    // ========================================
    // Fields
    // ========================================

    private final String pathTemplate;
    private final Method httpMethod;
    private final String schemaPath;
    private final String description;
    private final TypeReference<?> requestType;   // ✅ Full generic support
    private final TypeReference<?> responseType;  // ✅ Full generic support
    private final String operation;

    ApiEndpointDefinition(String pathTemplate, Method httpMethod, String schemaPath,
                          String description, TypeReference<?> requestType,
                          TypeReference<?> responseType, String operation) {
        this.pathTemplate = pathTemplate;
        this.httpMethod = httpMethod;
        this.schemaPath = schemaPath;
        this.description = description;
        this.requestType = requestType;
        this.responseType = responseType;
        this.operation = operation;
    }

    // ============================================
    // 🔧 Path Building Methods
    // ============================================

    public String getPathTemplate() {
        return pathTemplate;
    }

    /**
     * ✅ Build path with dynamic parameters
     */
    public String getPath(Object... params) {
        if (params == null || params.length == 0) {
            return pathTemplate;
        }

        String result = pathTemplate;
        int paramIndex = 0;

        while (result.contains("{") && paramIndex < params.length) {
            int start = result.indexOf("{");
            int end = result.indexOf("}", start);

            if (start != -1 && end != -1) {
                String placeholder = result.substring(start, end + 1);
                result = result.replace(placeholder, String.valueOf(params[paramIndex]));
                paramIndex++;
            } else {
                break;
            }
        }

        return result;
    }

    public boolean hasPathVariables() {
        return pathTemplate.contains("{");
    }

    public int getPathVariablesCount() {
        int count = 0;
        String temp = pathTemplate;
        while (temp.contains("{")) {
            count++;
            temp = temp.substring(temp.indexOf("}") + 1);
        }
        return count;
    }

    // ============================================
    // 🎯 Type-related Methods
    // ============================================

    /**
     * Get request class (raw type)
     */
    public Class<?> getRequestClass() {
        return requestType != null ? requestType.getRawType() : null;
    }

    /**
     * Get response class (raw type)
     */
    public Class<?> getResponseClass() {
        return responseType != null ? responseType.getRawType() : null;
    }

    /**
     * Get full request Type (with generics)
     */
    public Type getRequestFullType() {
        return requestType != null ? requestType.getType() : null;
    }

    /**
     * Get full response Type (with generics)
     */
    public Type getResponseFullType() {
        return responseType != null ? responseType.getType() : null;
    }

    /**
     * ✅ Check if response is a collection
     */
    public boolean isCollectionResponse() {
        return responseType != null && responseType.isCollection();
    }

    /**
     * ✅ Get element type for collection responses
     * <p>
     * For List<ResourceResponse> returns ResourceResponse.class
     */
    public Class<?> getResponseElementType() {
        if (responseType != null) {
            return responseType.getElementType();
        }
        return null;
    }

    /**
     * Get response type description (human-readable)
     */
    public String getResponseTypeDescription() {
        return responseType != null ? responseType.getTypeDescription() : "void";
    }

    /**
     * Get request type description (human-readable)
     */
    public String getRequestTypeDescription() {
        return requestType != null ? requestType.getTypeDescription() : "none";
    }

    // ============================================
    // 🔍 Search Methods
    // ============================================

    public static ApiEndpointDefinition findByName(String name) {
        try {
            return ApiEndpointDefinition.valueOf(name);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unknown endpoint: " + name + ". Available: " +
                            Arrays.toString(ApiEndpointDefinition.values())
            );
        }
    }

    public static Optional<ApiEndpointDefinition> findByPathAndMethod(String pathTemplate, Method method) {
        long count = Arrays.stream(values())
                .filter(e -> e.getPathTemplate().equals(pathTemplate) && e.getHttpMethod() == method)
                .count();

        if (count > 1) {
            return Optional.empty();
        }

        return Arrays.stream(values())
                .filter(e -> e.getPathTemplate().equals(pathTemplate) && e.getHttpMethod() == method)
                .findFirst();
    }

    public static ApiEndpointDefinition findByPathMethodAndOperation(
            String pathTemplate, Method method, String operation) {
        return Arrays.stream(values())
                .filter(e -> e.getPathTemplate().equals(pathTemplate)
                        && e.getHttpMethod() == method
                        && operation.equals(e.getOperation()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        String.format("No endpoint found for %s %s [%s]", method, pathTemplate, operation)
                ));
    }

    /**
     * ✅ Find endpoint by request class
     */
    public static Optional<ApiEndpointDefinition> findByRequestClass(Class<?> requestClass) {
        return Arrays.stream(values())
                .filter(e -> e.requestType != null &&
                        requestClass.equals(e.requestType.getRawType()))
                .findFirst();
    }

    // ============================================
    // 🎯 Utility Methods
    // ============================================

    public boolean requiresBody() {
        return requestType != null &&
                requestType.getRawType() != null &&
                requestType.getRawType() != Void.class;
    }

    public boolean hasSchema() {
        return schemaPath != null;
    }

    public String getUniqueKey() {
        String key = httpMethod.name() + ":" + pathTemplate;
        if (operation != null) {
            key += ":" + operation;
        }
        return key;
    }

    @Override
    public String toString() {
        return String.format("%s %s [%s] → %s",
                httpMethod,
                pathTemplate,
                operation != null ? operation : "default",
                getResponseTypeDescription()
        );
    }
}
