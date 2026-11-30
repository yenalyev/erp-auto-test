package com.erp.tests.framework;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentFixture;
import com.erp.models.request.EquipmentCreateRequest;
import com.erp.models.response.EquipmentCreateResponse;
import com.erp.models.response.EquipmentResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.GlobalTestContext;
import io.restassured.builder.ResponseBuilder;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class EquipmentCreateContractTest {
    private static final String UNITS = "[{\"id\":11,\"name\":\"first\"},{\"id\":12,\"name\":\"second\"}]";

    @DataProvider
    public Object[][] kitSpecifications() {
        return new Object[][] {
                {"[]"},
                {"[{\"id\":31,\"version\":2,\"equipmentModelId\":41,\"stats\":null}]"}
        };
    }

    @Test(dataProvider = "kitSpecifications")
    public void groupFixtureReadsUnitsFromTheCreationEnvelope(String kits) {
        var response = response("{\"equipments\":" + UNITS + ",\"kitSpecifications\":" + kits + "}");
        var created = fixture(response).createEquipmentGroup(UserRole.ADMIN, 1L, 2L,
                "group", List.of("INV-1", "INV-2"));

        assertThat(created).extracting(EquipmentResponse::getId).containsExactly(11L, 12L);
        assertThat(created).extracting(EquipmentResponse::getName).containsExactly("first", "second");
    }

    @Test
    public void singleFixtureReadsTheCreatedUnit() {
        var response = response("{\"equipments\":[{\"id\":11,\"name\":\"unit\"}],\"kitSpecifications\":[]}");
        var created = fixture(response).createEquipmentOnStorage(UserRole.ADMIN, 1L, 2L);
        assertThat(created.getId()).isEqualTo(11L);
        assertThat(created.getName()).isEqualTo("unit");
    }

    @Test
    public void endpointMappingPreservesKitSpecifications() {
        var payload = response("{\"equipments\":" + UNITS + ",\"kitSpecifications\":["
                + "{\"id\":31,\"version\":2,\"equipmentModelId\":41,\"stats\":null}]}");
        var created = payload.as(EquipmentCreateResponse.class);
        assertThat(ApiEndpointDefinition.EQUIPMENT_POST_CREATE.getResponseClass())
                .isEqualTo(EquipmentCreateResponse.class);
        assertThat(created.getKitSpecifications()).singleElement().satisfies(kit -> {
            assertThat(kit.path("id").asLong()).isEqualTo(31L);
            assertThat(kit.path("version").asLong()).isEqualTo(2L);
            assertThat(kit.path("equipmentModelId").asLong()).isEqualTo(41L);
            assertThat(kit.path("stats").isNull()).isTrue();
        });
    }

    @Test
    public void groupFixtureStillChecksTheRequestedCount() {
        var response = response("{\"equipments\":[{\"id\":11}],\"kitSpecifications\":[]}");
        assertThatThrownBy(() -> fixture(response).createEquipmentGroup(
                UserRole.ADMIN, 1L, 2L, "group", List.of("INV-1", "INV-2")))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("expected 2 items, got 1");
    }

    @DataProvider
    public Object[][] invalidEnvelopes() {
        return new Object[][] {
                {UNITS},
                {"{\"kitSpecifications\":[]}"},
                {"{\"equipments\":[],\"kitSpecifications\":[]}"},
                {"{\"equipments\":null,\"kitSpecifications\":[]}"},
                {"{\"equipments\":[{}],\"kitSpecifications\":[]}"},
                {"{\"equipments\":" + UNITS + "}"},
                {"{\"equipments\":" + UNITS + ",\"kitSpecifications\":null}"},
                {"{\"equipments\":" + UNITS + ",\"kitSpecifications\":{}}"},
                {"{\"equipments\":" + UNITS + ",\"kitSpecifications\":[{\"id\":31}]}"}
        };
    }

    @Test(dataProvider = "invalidEnvelopes")
    public void rejectsMalformedCreationResponses(String body) {
        assertThatThrownBy(() -> EquipmentFixture.createdEquipment(response(body)))
                .isInstanceOf(AssertionError.class);
    }

    private EquipmentFixture fixture(Response response) {
        var context = new GlobalTestContext();
        context.set(ContextKey.EQUIPMENT_SUPPLIER_ID, 3L);
        var api = new ApiExecutor(null, null) {
            @Override
            public Response executeEquipmentCreate(EquipmentCreateRequest request, UserRole role) {
                return response;
            }
        };
        return new EquipmentFixture(context, api);
    }

    private Response response(String body) {
        return new ResponseBuilder().setStatusCode(201).setContentType("application/json").setBody(body).build();
    }
}
