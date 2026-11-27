package com.erp.tests.framework;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.models.request.ManufacturingItemRequest;
import com.erp.models.request.ProcessResourceOutputRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.validators.SchemaRegistry;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.builder.ResponseBuilder;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductionRunContractTest {
    private final ObjectMapper json = new ObjectMapper().findAndRegisterModules();

    @Test
    public void existingSingleOutputRequestUsesCurrentWireFields() throws Exception {
        var request = ManufacturingItemRequest.builder().techMapId(10L).productId(20L).amount(3.0)
                .batchNumber("initial").date(LocalDate.of(2026, 11, 25))
                .outputs(List.of(ProcessResourceOutputRequest.builder().resourceId(20L).amount(2.0).totalAmount(6.0).build()))
                .build();
        request.setBatchNumber("replacement");
        var wire = json.readTree(json.writeValueAsBytes(request));
        assertThat(wire.has("productId") || wire.has("batchNumber") || wire.has("amount")).isFalse();
        assertThat(wire.path("amountOfTechMapRuns").asDouble()).isEqualTo(3.0);
        assertThat(wire.path("date").asText()).isEqualTo("2026-11-25");
        assertThat(wire.path("outputs")).isEqualTo(json.readTree("[{\"resourceId\":20,\"batchNumber\":\"replacement\"}]"));
    }

    @Test
    public void outputProjectionPreservesRunCountForExistingSingleOutputChecks() throws Exception {
        String output = "{\"resource\":{\"id\":20,\"name\":\"A\"},\"amount\":2,\"totalAmount\":6,\"batchNumber\":\"A-1\"}";
        String single = "{\"id\":30,\"outputs\":[" + output + "]}";
        SchemaRegistry.validateIfSuccess(new ResponseBuilder().setStatusCode(200).setContentType("application/json")
                .setBody(single).build(), ApiEndpointDefinition.PRODUCTION_GET_BY_ID);
        var record = json.readValue(single, ManufacturingItemResponse.class);
        assertThat(record.getProduct().getId()).isEqualTo(20L);
        assertThat(record.getBatchNumber()).isEqualTo("A-1");
        assertThat(record.getAmount()).isEqualTo(3.0);
        String second = "{\"resource\":{\"id\":21,\"name\":\"B\"},\"amount\":3,\"totalAmount\":9,\"batchNumber\":\"B-1\"}";
        var multiple = json.readValue("{\"id\":30,\"outputs\":[" + output + "," + second + "]}", ManufacturingItemResponse.class);
        assertThat(multiple.getOutputs()).hasSize(2);
        assertThat(multiple.getProduct()).isNull();
        assertThat(multiple.getBatchNumber()).isNull();
    }
}
