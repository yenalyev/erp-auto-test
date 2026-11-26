package com.erp.data.factories.relocation;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.UserRole;
import com.erp.models.request.RelocationInputRequest;
import com.erp.models.request.RelocationItemBatchRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.utils.config.RuntimeTestData;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;

/**
 * Seeds stock via {@code POST /api/v1/relocations/receive} (SUPPLIER → storage, AUTO_FINISHED).
 * Mirrors backend {@link org.pm.tk.service.impl.RelocationServiceImpl#receive}.
 */
@UtilityClass
@Slf4j
public class RelocationStockSeeder {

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
                .map(e -> toUsageRequest(e.getKey(), e.getValue()))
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
    }

    private static ResourceUsageRequest toUsageRequest(Long resourceId, Double amount) {
        BigDecimal qty = BigDecimal.valueOf(amount);
        String batchNumber = "seed-" + resourceId;
        return ResourceUsageRequest.builder()
                .resourceId(resourceId)
                .amount(qty)
                .batches(List.of(RelocationItemBatchRequest.builder()
                        .batchNumber(batchNumber)
                        .amount(qty)
                        .isProduced(false)
                        .build()))
                .build();
    }

    @Step("Отримати ID створеного для прогону постачальника")
    public static long resolveSupplierStorageId() {
        return RuntimeTestData.location(RuntimeTestData.Location.EXTERNAL_SUPPLIER);
    }
}
