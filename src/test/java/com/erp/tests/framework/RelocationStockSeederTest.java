package com.erp.tests.framework;

import com.erp.api.clients.ApiExecutor;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.UserRole;
import com.erp.models.request.RelocationInputRequest;
import io.restassured.builder.ResponseBuilder;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RelocationStockSeederTest {

    @Test
    public void stockOutsideReconciliationScopeNeedsOnlyTheReceipt() {
        ReceiptApi api = new ReceiptApi("{\"id\":42}", "RECONCILED");

        RelocationStockSeeder.receiveFromSupplier(api, UserRole.ADMIN, 5L, 8L, Map.of(12L, 2.25));

        assertThat(api.receipt.getSenderId()).isEqualTo(5L);
        assertThat(api.receipt.getRecipientId()).isEqualTo(8L);
        assertThat(api.document).isNull();
        assertThat(api.updates).isNull();
    }

    @Test
    public void requiredReconciliationConfirmsOnlyLinesFromTheNewReceipt() throws IOException {
        ReceiptApi api = new ReceiptApi("{\"id\":42,\"reconciliation\":{\"status\":\"NOT_RECONCILED\"}}",
                "RECONCILED");

        RelocationStockSeeder.receiveFromSupplier(api, UserRole.ADMIN, 5L, 8L, Map.of(12L, 2.25));

        assertThat(api.document).isEqualTo(Map.of("number", "erp-auto-test-seed-42",
                "documentDate", api.receipt.getDate().toString()));
        assertThat(ImageIO.read(new ByteArrayInputStream(api.attachment))).isNotNull();
        assertThat(api.updates).isEqualTo(Map.of("lines", List.of(Map.of(
                "batchId", "batch-42", "documentId", 2L, "documentAmount", new BigDecimal("2.25"),
                "confirmDiscrepancy", false, "version", 3L))));
    }

    @Test
    public void stillBlockedStockFailsInPreparation() {
        ReceiptApi api = new ReceiptApi("{\"id\":42,\"reconciliation\":{\"status\":\"NOT_RECONCILED\"}}",
                "PARTIALLY_RECONCILED");

        assertThatThrownBy(() -> RelocationStockSeeder.receiveFromSupplier(api, UserRole.ADMIN, 5L, 8L,
                Map.of(12L, 2.25))).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Seed receipt remains unreconciled: 42");
    }

    private static final class ReceiptApi extends ApiExecutor {
        private final String received;
        private final String finalStatus;
        private RelocationInputRequest receipt;
        private Object document;
        private byte[] attachment;
        private Object updates;

        private ReceiptApi(String received, String finalStatus) {
            super(null, null);
            this.received = received;
            this.finalStatus = finalStatus;
        }

        @Override
        public Response executeRelocationReceive(RelocationInputRequest request, UserRole role) {
            receipt = request;
            return json(received);
        }

        @Override
        public Response addReceiptReconciliationDocument(long relocationId, long storageId, Object request,
                                                           byte[] content) {
            assertThat(relocationId).isEqualTo(42);
            assertThat(storageId).isEqualTo(8);
            document = request;
            attachment = content;
            return json("""
                    {"documents":[{"id":2}],"lines":[
                      {"batchId":"batch-42","acceptedAmount":2.25,"version":3,"resourceId":12}
                    ]}
                    """);
        }

        @Override
        public Response updateReceiptReconciliationLines(long relocationId, long storageId, Object request) {
            assertThat(relocationId).isEqualTo(42);
            assertThat(storageId).isEqualTo(8);
            updates = request;
            return json("{\"status\":\"" + finalStatus + "\"}");
        }

        private static Response json(String response) {
            return new ResponseBuilder().setStatusCode(200).setContentType("application/json").setBody(response)
                    .build();
        }
    }
}
