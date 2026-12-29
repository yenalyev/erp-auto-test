package com.erp.tests.functional.tech_map;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapMultiOutputFixture;
import com.erp.fixtures.TechMapPdfFixture;
import com.erp.models.query.TechnologicalMapListQuery;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.request.TechnologicalMapAlternativeGroupRequest;
import com.erp.models.request.TechnologicalMapAlternativeGroupResourceRequest;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@Feature("REQ-MFG-CUTTING")
public class CuttingTechMapApiTest extends BaseFunctionalTest {
    private TechMapMultiOutputFixture data;

    @BeforeMethod(alwaysRun = true)
    public void prepare() {
        data = new TechMapMultiOutputFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (data != null) data.cleanup();
    }

    @Test @TestCaseId("TC-TM-CUT-API-001")
    public void persistsAndVersionsCuttingMapInItsLocation() {
        var request = cuttingRequest();
        var created = data.create(request);
        assertRecipe(read(created.getId()), 3);
        var update = request.toBuilder().saveMode("MINOR").output(List.of(new ResourceUsageRequest(data.first.getId(), 2.0),
                new ResourceUsageRequest(data.second.getId(), 4.0))).build();
        var response = data.maps.updateTechMap(UserRole.ADMIN, created.getId(), update);
        data.trackMap(response);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var revised = response.as(TechnologicalMapResponse.class);
        assertThat(revised.getId()).isNotEqualTo(created.getId());
        assertThat(revised.getGroupId()).isEqualTo(created.getGroupId());
        assertThat(revised.getVersion()).isGreaterThan(created.getVersion());
        assertRecipe(read(revised.getId()), 4);

        var versions = data.maps.getVersionsByGroupId(UserRole.ADMIN, created.getGroupId(), data.location.getId());
        assertThat(versions).extracting(TechnologicalMapResponse::getId)
                .containsExactlyInAnyOrder(created.getId(), revised.getId());
        assertRecipe(versions.stream().filter(map -> map.getId().equals(created.getId())).findFirst().orElseThrow(), 3);
        var query = TechnologicalMapListQuery.builder().storageId(data.location.getId())
                .name(data.marker).isActive(true).type("CUTTING").build();
        assertThat(data.maps.listByQuery(UserRole.ADMIN, query)).extracting(TechnologicalMapResponse::getId)
                .containsExactly(revised.getId());
        var foreign = query.toBuilder().storageId(data.control.getId()).build();
        assertThat(data.maps.listByQuery(UserRole.ADMIN, foreign)).isEmpty();
        assertThat(read(data.sibling.getId()).getType()).isEqualTo("PRODUCTION");
        data.bindOwner(getPlaywrightSessionProvider(), List.of(TechMapPdfFixture.READ));
        assertThat(data.maps.listByQuery(UserRole.DYNAMIC_LOCATION_OWNER, query))
                .extracting(TechnologicalMapResponse::getId).containsExactly(revised.getId());
        var denied = data.maps.listRaw(UserRole.DYNAMIC_LOCATION_OWNER, foreign);
        assertThat(denied.statusCode()).as(denied.asString()).isEqualTo(403);
    }

    @Test @TestCaseId("TC-TM-CUT-API-002")
    public void rejectsMissingAndMultipleInputsAndAlternativeGroups() {
        var valid = cuttingRequest();
        assertRejected(valid.toBuilder().input(List.of()).build(), "input");
        assertRejected(valid.toBuilder().input(List.of(new ResourceUsageRequest(data.raw.getId(), 1.0),
                new ResourceUsageRequest(data.unused.getId(), 1.0))).build(), "input");
        var alternative = TechnologicalMapAlternativeGroupRequest.builder().name(data.marker)
                .alternativeResources(List.of(TechnologicalMapAlternativeGroupResourceRequest.builder()
                        .resourceId(data.unused.getId()).amount(1.0).isDefault(true).build())).build();
        assertRejected(valid.toBuilder().groups(List.of(alternative)).build(), "groups");
        assertThat(data.maps.getTechMapsByName(data.location.getId(), UserRole.ADMIN, valid.getName())).isEmpty();
    }

    @Test @TestCaseId("TC-TM-CUT-API-003")
    public void rejectsDirectManufacturingWithoutStockChanges() {
        data.source = data.create(cuttingRequest());
        data.seedStock();
        var before = data.stock(data.location.getId());
        var control = data.stock(data.control.getId());
        var response = data.post(data.request("direct", 1), UserRole.ADMIN, data.location.getId());
        assertError(response, "technologicalMapId");
        assertThat(data.stock(data.location.getId())).isEqualTo(before);
        assertThat(data.stock(data.control.getId())).isEqualTo(control);
    }

    private TechnologicalMapRequest cuttingRequest() {
        return data.sourceRequest().toBuilder().type("CUTTING").name(data.marker + "-cutting").build();
    }

    private TechnologicalMapResponse read(long id) {
        return data.maps.getById(UserRole.ADMIN, id, data.location.getId());
    }

    @Step("Звірити тип, локацію та норми входу й обох виходів")
    private void assertRecipe(TechnologicalMapResponse saved, double secondAmount) {
        assertThat(saved.getType()).isEqualTo("CUTTING");
        assertThat(saved.getStorages()).extracting(storage -> storage.getId()).containsExactly(data.location.getId());
        assertThat(saved.getInput()).extracting(r -> r.getResource().getId(), r -> r.getAmount())
                .containsExactly(tuple(data.raw.getId(), 1.0));
        assertThat(saved.getOutput()).extracting(r -> r.getResource().getId(), r -> r.getAmount())
                .containsExactlyInAnyOrder(tuple(data.first.getId(), 2.0), tuple(data.second.getId(), secondAmount));
    }

    @Step("Перевірити помилку валідації поля {field} та відсутність запису")
    private void assertRejected(TechnologicalMapRequest request, String field) {
        var response = apiExecutor.execute(ApiEndpointDefinition.TECH_MAP_CREATE, UserRole.ADMIN, request);
        data.trackMap(response);
        assertError(response, field);
        assertThat(data.maps.getTechMapsByName(data.location.getId(), UserRole.ADMIN, request.getName())).isEmpty();
    }

    private static void assertError(Response response, String field) {
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(400);
        assertThat(response.jsonPath().getList("errors.field", String.class))
                .as(response.asString()).anyMatch(key -> key.contains(field));
    }
}
