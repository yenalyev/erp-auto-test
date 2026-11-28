package com.erp.tests.framework;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapCukrarniaEditFixture;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.models.request.*;
import com.erp.models.response.ResourceResponse;
import com.erp.test_context.ContextKey;
import com.erp.test_context.GlobalTestContext;
import com.erp.validators.SchemaRegistry;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.restassured.builder.ResponseBuilder;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Local contract regression: mutation references differ from populated read resources. */
public class TechMapUpdateContractTest {
    private final ObjectMapper mapper = new ObjectMapper();
    private static final String BODY = """
            {"id":9,"name":"map","type":"PRODUCTION","version":2,
             "groupId":"e614e4ed-3826-4e31-8931-a0c8682acd6a","dateTime":"2026-10-27T08:00:00Z",
             "storages":[{"id":7,"name":"location"}],
             "input":[{"resource":{"id":1,"name":null,"unit":null},"amount":1}],
             "output":[{"resource":{"id":2,"name":null,"unit":null},"amount":1}],
             "groups":[{"id":4,"name":"alternatives","alternativeResources":[
               {"id":5,"resource":{"id":3,"name":null,"unit":null},"amount":2,"isDefault":true}]}]}
            """;

    @Test
    public void updateAcceptsResourceReferences() {
        SchemaRegistry.validateIfSuccess(response(BODY), ApiEndpointDefinition.TECH_MAP_UPDATE_NAME);
        assertThat(ApiEndpointDefinition.TECH_MAP_UPDATE_NAME.getSchemaPath())
                .endsWith("technological-map-update-response-schema.json");
    }

    @Test
    public void readsStillRequirePopulatedMetadata() {
        assertThatThrownBy(() -> SchemaRegistry.validateIfSuccess(response(BODY), ApiEndpointDefinition.TECH_MAP_GET_BY_ID))
                .isInstanceOf(AssertionError.class);
        assertThat(ApiEndpointDefinition.TECH_MAP_GET_BY_ID.getSchemaPath())
                .endsWith("technological-map-response-schema.json");
    }

    @DataProvider(name = "invalidMutations")
    public Object[][] invalidMutations() {
        return new Object[][]{{"resourceId"}, {"amount"}, {"defaultFlag"}, {"version"}};
    }

    @Test(dataProvider = "invalidMutations")
    public void mutationStillRejectsBrokenBusinessFields(String field) throws Exception {
        ObjectNode body = (ObjectNode) mapper.readTree(BODY);
        switch (field) {
            case "resourceId" -> ((ObjectNode) body.at("/groups/0/alternativeResources/0/resource")).putNull("id");
            case "amount" -> ((ObjectNode) body.at("/output/0")).put("amount", "broken");
            case "defaultFlag" -> ((ObjectNode) body.at("/groups/0/alternativeResources/0")).remove("isDefault");
            case "version" -> body.put("version", 0);
            default -> throw new IllegalArgumentException(field);
        }
        assertThatThrownBy(() -> SchemaRegistry.validateIfSuccess(response(body.toString()), ApiEndpointDefinition.TECH_MAP_UPDATE_NAME))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    public void formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues() {
        var input = new ResourceUsageRequest(1L, 1.0);
        input.setAdjustableAmount(true);
        var request = TechnologicalMapRequest.builder().name("map").type("PRODUCTION").storageIds(Set.of(7L))
                .input(List.of(input)).output(List.of(new ResourceUsageRequest(2L, 1.0)))
                .groups(List.of(TechnologicalMapAlternativeGroupRequest.builder().id(99L).name("alternatives")
                        .alternativeResources(List.of(TechnologicalMapAlternativeGroupResourceRequest.builder()
                                .id(98L).resourceId(3L).amount(2.0).isDefault(true).build())).build())).build();
        var body = mapper.valueToTree(TechMapCukrarniaEditFixture.formPayload(request));
        assertThat(body.at("/groups/0").has("id")).isFalse();
        assertThat(body.at("/groups/0/alternativeResources/0").has("id")).isFalse();
        assertThat(body.at("/groups/0/alternativeResources/0/resourceId").asLong()).isEqualTo(3);
        assertThat(body.at("/groups/0/alternativeResources/0/amount").asDouble()).isEqualTo(2);
        assertThat(body.at("/groups/0/alternativeResources/0/isDefault").asBoolean()).isTrue();
        assertThat(body.at("/input/0").size()).isEqualTo(3);
        assertThat(body.at("/input/0/resourceId").asLong()).isEqualTo(1L);
        assertThat(body.at("/input/0/amount").asDouble()).isEqualTo(1.0);
        assertThat(body.at("/input/0/adjustableAmount").isBoolean()).isTrue();
        assertThat(body.at("/input/0/adjustableAmount").asBoolean()).isTrue();
        assertThat(body.at("/output/0/adjustableAmount").isBoolean()).isTrue();
        assertThat(body.at("/output/0/adjustableAmount").asBoolean()).isFalse();
        assertThat(body.at("/storageIds/0").asLong()).isEqualTo(7);
    }

    @Test
    public void mapRequestsSerializeUsageWithoutInventoryFields() {
        var ingredient = new ResourceUsageRequest(1L, 1.0);
        ingredient.setVersion(6L);
        ingredient.setWeightSpec(WeightSpec.builder().weight(java.math.BigDecimal.TEN).build());
        var product = new ResourceUsageRequest(2L, 1.0);
        product.setRemoved(true);
        var request = TechnologicalMapRequest.builder().input(List.of(ingredient)).output(List.of(product)).build();

        var body = mapper.valueToTree(request);

        for (String pointer : List.of("/input/0", "/output/0")) {
            var row = body.at(pointer);
            assertThat(row.has("batchUuid")).isFalse();
            assertThat(row.has("batches")).isFalse();
            assertThat(row.has("version")).isFalse();
            assertThat(row.get("amount").decimalValue()).isEqualByComparingTo("1");
            assertThat(row.get("adjustableAmount").asBoolean()).isFalse();
        }
        assertThat(body.at("/input/0/resourceId").asLong()).isEqualTo(1L);
        assertThat(body.at("/input/0/weightSpec/weight").asInt()).isEqualTo(10);
        assertThat(body.at("/input/0/removed").isNull()).isTrue();
        assertThat(body.at("/output/0/weightSpec").isNull()).isTrue();
        assertThat(body.at("/output/0/removed").asBoolean()).isTrue();
        assertThat(mapper.valueToTree(ingredient).get("version").asLong()).isEqualTo(6L);
    }

    @Test
    public void createForExplicitLocationEnablesAndBindsOnlyThatLocation() {
        var context = new GlobalTestContext();
        context.set(ContextKey.SHARED_AVAILABLE_RESOURCES, List.of(
                ResourceResponse.builder().id(1L).build(),
                ResourceResponse.builder().id(2L).build(),
                ResourceResponse.builder().id(3L).build()));
        var requests = new CreateRequests();

        fixture(context, requests).createTechMapAs(UserRole.ADMIN, 19L);

        assertThat(requests.editLocations).containsExactly(19L);
        assertThat(requests.createRequest.getStorageIds()).containsExactly(19L);
    }

    @Test
    public void createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest() {
        var requests = new CreateRequests();
        var request = TechnologicalMapRequest.builder().storageIds(Set.of()).build();

        fixture(new GlobalTestContext(), requests).createTechMapWithRequest(UserRole.ADMIN, request);

        assertThat(requests.editLocations).containsExactly(7L);
        assertThat(requests.createRequest.getStorageIds()).containsExactly(7L);
        assertThat(request.getStorageIds()).isEmpty();
    }

    private TechnologicalMapFixture fixture(GlobalTestContext context, ApiExecutor executor) {
        return new TechnologicalMapFixture(context, executor) {
            @Override public Long getPrimaryTestLocationId() { return 7L; }
        };
    }

    private class CreateRequests extends ApiExecutor {
        private final List<Long> editLocations = new ArrayList<>();
        private TechnologicalMapRequest createRequest;

        private CreateRequests() {
            super(null, null);
        }

        @Override
        public Response execute(ApiEndpointDefinition endpoint, UserRole role, Object body) {
            if (endpoint == ApiEndpointDefinition.TECH_MAP_MODE_UPDATE) {
                var mode = (StorageTechnologicalMapModeRequest) body;
                assertThat(mode.getMode()).isEqualTo(StorageTechnologicalMapMode.EDIT_ALLOWED);
                editLocations.add(mode.getStorageId());
                return response("{}");
            }
            assertThat(endpoint).isEqualTo(ApiEndpointDefinition.TECH_MAP_CREATE);
            createRequest = (TechnologicalMapRequest) body;
            assertThat(editLocations).containsExactlyInAnyOrderElementsOf(createRequest.getStorageIds());
            return response("{\"id\":9}");
        }
    }

    private Response response(String body) {
        return new ResponseBuilder().setStatusCode(200).setContentType("application/json").setBody(body).build();
    }

    @Test
    public void editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback() throws Exception {
        var tree = (ObjectNode) mapper.readTree(BODY);
        ((ObjectNode) tree.at("/input/0")).putObject("weightSpec").put("weight", 400).put("allowedDiff", 5);
        ((ObjectNode) tree.at("/output/0")).putObject("weightSpec").put("minWeight", 390).put("maxWeight", 410);
        ((ObjectNode) tree.at("/groups/0/alternativeResources/0")).putObject("weightSpec").put("weight", 10);
        var saved = new ObjectMapper().findAndRegisterModules()
                .treeToValue(tree, com.erp.models.response.TechnologicalMapResponse.class);
        var edit = com.erp.data.factories.tech_map.TechnologicalMapDataFactory.fromExisting(saved).build();
        var payload = mapper.valueToTree(edit);
        for (String pointer : List.of("/input/0/weightSpec/weight", "/input/0/weightSpec/allowedDiff",
                "/output/0/weightSpec/minWeight", "/output/0/weightSpec/maxWeight",
                "/groups/0/alternativeResources/0/weightSpec/weight")) {
            assertThat(payload.at(pointer).decimalValue()).as(pointer).isEqualByComparingTo(tree.at(pointer).decimalValue());
        }
        edit.getOutput().getFirst().getWeightSpec().setMaxWeight(java.math.BigDecimal.ONE);
        assertThat(saved.getOutput().getFirst().getWeightSpec().getMaxWeight()).isEqualByComparingTo("410");
    }
}
