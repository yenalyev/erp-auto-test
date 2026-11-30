package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.models.request.ManufacturingListRequest;
import com.erp.models.request.ShiftSnapshotRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.ShiftResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.restassured.response.Response;
import lombok.Getter;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Reuses isolated stock and cleanup; grants only the two requested business personas. */
@Getter
public class ProductionEmptyInputsFixture {
    private final ProductionRawBatchFixture data;
    private final ApiExecutor api;
    private final UserFixture users;
    private final ShiftFixture shifts;
    private final StorageFixture storages;
    private final Map<BusinessRole, UserFixture.BusinessActor> actors = new EnumMap<>(BusinessRole.class);
    private ShiftResponse shift;
    private boolean firstInputAdjustable;

    public ProductionEmptyInputsFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        data = new ProductionRawBatchFixture(context, api);
        users = new UserFixture(context, api);
        shifts = new ShiftFixture(context, api);
        storages = new StorageFixture(context, api);
    }

    public void prepare(PlaywrightSessionProvider playwright) {
        prepare(playwright, false);
    }

    public void prepare(PlaywrightSessionProvider playwright, boolean firstInputAdjustable) {
        this.firstInputAdjustable = firstInputAdjustable;
        data.prepare(firstInputAdjustable);
        data.setManual(data.getRawId(), false);
        shift = shifts.create(UserRole.ADMIN, data.getStorageId(), shifts.uniqueRequest("empty-inputs-"));
        var storage = storages.getById(UserRole.ADMIN, data.getStorageId());
        for (BusinessRole role : List.of(BusinessRole.BUSINESS_UNIT_OWNER, BusinessRole.CREW_INVENTORY_OPERATOR)) {
            actors.put(role, users.createBusinessActor(playwright, role, List.of(storage)));
        }
    }

    public UserFixture.BusinessActor activate(BusinessRole role) {
        var actor = actors.get(role);
        api.setSessionForRole(UserRole.PRIMARY_LOCATION_OWNER, actor.username(), actor.password());
        return actor;
    }

    public ManufacturingListRequest request() {
        var request = data.request(com.erp.data.factories.production.ProductionDataFactory.uniqueBatchNumber(), null, 1);
        if (firstInputAdjustable) {
            var input = request.getItems().getFirst().getInputs().getFirst();
            input.setTotalAmount(input.getAmount());
        }
        request.setShift(ShiftSnapshotRequest.builder().shiftId(shift.getId()).name(shift.getName())
                .workerQty(shift.getWorkerQty()).timeStart(shift.getTimeStart()).timeEnd(shift.getTimeEnd()).build());
        return request;
    }

    public Response post(Object body) {
        Response response = api.execute(ApiEndpointDefinition.PRODUCTION_POST_CREATE, UserRole.PRIMARY_LOCATION_OWNER,
                body, String.valueOf(data.getStorageId()));
        if (response.statusCode() == 200) data.track(response.jsonPath().getList("", ManufacturingItemResponse.class));
        return response;
    }

    public void cleanup() {
        try {
            if (shift != null) {
                var remaining = shifts.getAll(UserRole.ADMIN, data.getStorageId());
                if (remaining.size() > 1) {
                    assertThat(shifts.deleteRaw(UserRole.ADMIN, shift.getId(), data.getStorageId()).statusCode()).isBetween(200, 299);
                } else {
                    // Product forbids deleting the final shift. It remains scoped to the archived test location.
                    assertThat(remaining).extracting(ShiftResponse::getId).containsExactly(shift.getId());
                    io.qameta.allure.Allure.addAttachment("Cleanup: final shift retained on archived location",
                            "storageId=" + data.getStorageId() + ", shiftId=" + shift.getId());
                }
            }
        } finally {
            try { users.deactivateTrackedUsers(); }
            finally {
                try { data.cleanup(); }
                finally { api.restoreDefaultSessionForRole(UserRole.PRIMARY_LOCATION_OWNER); }
            }
        }
    }
}
