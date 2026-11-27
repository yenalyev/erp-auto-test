package com.erp.data.factories.relocation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.models.request.RelocationInputRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.utils.config.RuntimeTestData;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Base64;
import java.util.List;
import java.util.Map;

/**
 * Seeds stock via {@code POST /api/v1/relocations/receive} (SUPPLIER → storage, AUTO_FINISHED).
 * Mirrors backend {@link org.pm.tk.service.impl.RelocationServiceImpl#receive}.
 */
@UtilityClass
@Slf4j
public class RelocationStockSeeder {

    private static final byte[] TEST_DOCUMENT = Base64.getDecoder().decode(
            "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAAC0lEQVR4nGNgAAIAAAUAAXpeqz8AAAAASUVORK5CYII=");

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record ReceiptLine(String batchId, BigDecimal acceptedAmount, long version) {
    }

    @Step("Receive resources from SUPPLIER into storage {recipientStorageId}")
    public static void receiveFromSupplier(ApiExecutor apiExecutor,
                                           UserRole role,
                                           Long recipientStorageId,
                                           Map<Long, Double> amountsByResourceId) {
        Long supplierId = resolveSupplierStorageId();

        receiveFromSupplier(apiExecutor, role, supplierId, recipientStorageId, amountsByResourceId);
    }

    /** Explicit source for scenarios whose external and internal locations are all isolated. */
    public static void receiveFromSupplier(ApiExecutor apiExecutor,
                                           UserRole role,
                                           Long supplierId,
                                           Long recipientStorageId,
                                           Map<Long, Double> amountsByResourceId) {

        List<ResourceUsageRequest> items = amountsByResourceId.entrySet().stream()
                .map(entry -> RelocationDataFactory.usageForExternalBatch(
                        entry.getKey(), entry.getValue(), RelocationDataFactory.uniqueBatchNumber(), false))
                .toList();

        RelocationInputRequest request = RelocationInputRequest.builder()
                .senderId(supplierId)
                .recipientId(recipientStorageId)
                .description("erp-auto-test: seed stock via relocation receive")
                .invoiceNumber("erp-auto-test-seed")
                .date(LocalDate.now(ZoneOffset.UTC))
                .items(items)
                .build();

        log.info("Seeding stock via relocation receive: storage={}, resources={}", recipientStorageId, amountsByResourceId);
        Response response = apiExecutor.executeRelocationReceive(request, role);
        int status = response.statusCode();
        log.info("Relocation receive completed with status {}", status);
        if (status < 200 || status >= 300) {
            throw new IllegalStateException(
                    "Relocation receive failed (status=" + status + "): " + response.getBody().asString());
        }
        if (response.asString().isBlank()) {
            return;
        }
        String reconciliation = response.jsonPath().getString("reconciliation.status");
        if ("NOT_RECONCILED".equals(reconciliation) || "PARTIALLY_RECONCILED".equals(reconciliation)) {
            reconcileSeededReceipt(apiExecutor, response.jsonPath().getLong("id"), recipientStorageId,
                    request.getDate());
        }
    }

    private void reconcileSeededReceipt(ApiExecutor apiExecutor, long relocationId, long storageId, LocalDate date) {
        Response document = apiExecutor.addReceiptReconciliationDocument(relocationId, storageId,
                Map.of("number", "erp-auto-test-seed-" + relocationId, "documentDate", date.toString()),
                TEST_DOCUMENT);
        requireSuccess(document, "Attach test receipt document", relocationId);
        List<Long> documents = document.jsonPath().getList("documents.id", Long.class);
        List<ReceiptLine> lines = document.jsonPath().getList("lines", ReceiptLine.class);
        if (documents.size() != 1 || lines.isEmpty()) {
            throw new IllegalStateException("Unexpected reconciliation data for seed receipt " + relocationId);
        }

        List<Map<String, Object>> updates = lines.stream()
                .map(line -> Map.<String, Object>of("batchId", line.batchId(), "documentId", documents.getFirst(),
                        "documentAmount", line.acceptedAmount(), "confirmDiscrepancy", false,
                        "version", line.version()))
                .toList();
        Response reconciled = apiExecutor.updateReceiptReconciliationLines(relocationId, storageId,
                Map.of("lines", updates));
        requireSuccess(reconciled, "Reconcile seed receipt", relocationId);
        if (!"RECONCILED".equals(reconciled.jsonPath().getString("status"))) {
            throw new IllegalStateException("Seed receipt remains unreconciled: " + relocationId);
        }
    }

    private void requireSuccess(Response response, String action, long relocationId) {
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IllegalStateException(action + " failed for seed receipt " + relocationId + " (status="
                    + response.statusCode() + "): " + response.getBody().asString());
        }
    }

    @Step("Отримати ID створеного для прогону постачальника")
    public static long resolveSupplierStorageId() {
        return RuntimeTestData.location(RuntimeTestData.Location.EXTERNAL_SUPPLIER);
    }
}
