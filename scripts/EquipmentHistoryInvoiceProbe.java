import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.InvoiceFixture;
import com.erp.models.request.*;
import com.erp.models.response.EquipmentResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** One diagnostic against the exact own transfer from the second run; never a synthetic PASS. */
public class EquipmentHistoryInvoiceProbe {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            var unit = api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, 2375L).as(EquipmentResponse.class);
            assertThat(unit.getName()).isEqualTo("erp-test-equipment-350249");
            assertThat(unit.getInventoryNumber()).isEqualTo("INV-ERP-350249");
            var source = api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID, UserRole.ADMIN, null, 5637L);
            assertThat(source.jsonPath().getString("name")).isEqualTo("hist-tabs-access-a--loc_1793184348659_T1");
            var invoices = new InvoiceFixture(new GlobalTestContext(), api);
            var request = InvoiceDataRequest.builder().operationDate(LocalDate.now()).operationType("Видача")
                    .sendName("Own equipment export test source").receiveName("Own equipment export test target")
                    .sendingPersonName("Test").receivingPersonName("Test")
                    .items(List.of(InvoiceItemRequest.builder().name(unit.getName()).unit("шт").category("II")
                            .priceForItem(BigDecimal.ZERO).totalAmount(1).build())).build();
            var response = invoices.generateRaw(UserRole.ADMIN, 5637L, 26807L, request);
            var report = new LinkedHashMap<String, Object>();
            report.put("environment", "dev"); report.put("relocationId", 26807L);
            report.put("status", response.statusCode()); report.put("bytes", response.asByteArray().length);
            report.put("contentType", Objects.toString(response.getContentType(), ""));
            if (response.statusCode() >= 400) report.put("error", response.asString().substring(0, Math.min(1600, response.asString().length())));
            report.put("invoiceExistsAfter", invoices.invoiceExists(UserRole.ADMIN, 26807L, 5637L));
            new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(Path.of(args[0]).toFile(), report);
            System.out.println("Own invoice diagnostic status=" + response.statusCode());
        }
    }
}
