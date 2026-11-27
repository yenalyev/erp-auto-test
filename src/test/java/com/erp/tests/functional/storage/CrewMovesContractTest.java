package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

/** Read-only deployed API contracts; no JDBC and no existing crew is acknowledged. */
@Epic("Crews")
@Feature("Crew movement history")
public class CrewMovesContractTest extends BaseFunctionalTest {
    @Test @TestCaseId("TC-CMOV-API-009")
    @Description("Read-only deployed API: GET /crews/moves exposes the documented row fields and page metadata. Empty history is valid; creation is tested separately with owned data.")
    public void historyExposesTypedPageContract() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_MOVES,
                UserRole.ADMIN, Map.of("parentStorageId", ConfigProvider.getPrimaryTestLocationId(), "size", 20));
        assertThat(response.statusCode()).isEqualTo(200);
        response.then().body(matchesJsonSchemaInClasspath("schemas/crews/crew-moves-page-schema.json"));
        assertThat(response.jsonPath().getInt("page.number")).isZero();
        assertThat(response.jsonPath().getInt("page.size")).isEqualTo(20);
    }

    @Test @TestCaseId("TC-CMOV-API-010")
    @Description("Read-only deployed API: counter equals false processed periods across every history page within the same parentStorageId; traversed row count matches totalElements.")
    public void pendingCounterAgreesWithPaginatedHistory() {
        long pending = 0;
        long seen = 0;
        long expectedTotal = -1;
        boolean completed = false;
        for (int index = 0; index < 1000; index++) {
            var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_MOVES,
                    UserRole.ADMIN, Map.of("parentStorageId", ConfigProvider.getPrimaryTestLocationId(), "page", index, "size", 100));
            assertThat(response.statusCode()).isEqualTo(200);
            List<Map<String, Object>> rows = response.jsonPath().getList("content");
            assertThat(rows).isNotNull();
            if (index == 0) expectedTotal = response.jsonPath().getLong("page.totalElements");
            seen += rows.size();
            for (var row : rows) {
                if (Boolean.FALSE.equals(row.get("processed"))) pending++;
            }
            if (index + 1 >= response.jsonPath().getInt("page.totalPages")) { completed = true; break; }
        }
        assertThat(completed).as("all history pages traversed").isTrue();
        assertThat(seen).as("complete paginated history").isEqualTo(expectedTotal);
        var counter = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_UNPROCESSED_MOVES_COUNT,
                UserRole.ADMIN, Map.of("parentStorageId", ConfigProvider.getPrimaryTestLocationId()));
        assertThat(counter.statusCode()).isEqualTo(200);
        assertThat(Long.parseLong(counter.asString())).isEqualTo(pending);
    }

    @Test @TestCaseId("TC-CMOV-API-011")
    @Description("Read-only deployed API: malformed fromDate/toDate and processed query parameters return 400, not a successful unfiltered page or server error.")
    public void invalidFiltersAreRejected() {
        for (var filter : List.of(Map.of("fromDate", "invalid"), Map.of("toDate", "invalid"), Map.of("processed", "invalid"))) {
            var query = new java.util.HashMap<String, Object>(filter);
            query.put("parentStorageId", ConfigProvider.getPrimaryTestLocationId());
            assertThat(apiExecutor.executeWithQueryParams(ApiEndpointDefinition.CREW_GET_MOVES,
                    UserRole.ADMIN, query).statusCode()).as("filter %s", filter).isEqualTo(400);
        }
    }
}
