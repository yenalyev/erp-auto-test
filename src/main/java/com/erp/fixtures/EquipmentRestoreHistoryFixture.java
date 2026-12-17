package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.EquipmentHistoryResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;

/** Reuses the owned equipment lifecycle and verified cleanup of the comment fixture. */
public class EquipmentRestoreHistoryFixture extends EquipmentCommentFixture {
    public EquipmentRestoreHistoryFixture(TestContext context, ApiExecutor executor) { super(context, executor); }

    public Long rootId() {
        return new StorageFixture(testContext, apiExecutor).getById(UserRole.ADMIN, source).getParent().getId();
    }

    @Step("Повторно прочитати повний стан і закриття закріплення {id}")
    public Map<String, Object> detail(Long id) {
        var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id);
        validateSuccess(response, "Read assignment detail");
        Allure.addAttachment("Equipment " + id + " assignment detail", "application/json", response.asString(), ".json");
        return response.jsonPath().getMap(".");
    }

    @Step("Прочитати Історію операцій обладнання локації {storage}")
    public List<EquipmentHistoryResponse> operations(Long storage) {
        var today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY, UserRole.ADMIN,
                Map.of("parentStorageId", storage, "fromDate", today.minusDays(1).toString(), "toDate", today.plusDays(1).toString()));
        validateSuccess(response, "Read location equipment history");
        Allure.addAttachment("Location " + storage + " equipment history", "application/json", response.asString(), ".json");
        return response.jsonPath().getList(".", EquipmentHistoryResponse.class);
    }
}
