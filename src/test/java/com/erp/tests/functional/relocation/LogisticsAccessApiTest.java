package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.RelocationResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.time.ZoneId;

import static org.assertj.core.api.Assertions.assertThat;

/** API contract used by the two lists and the export button on /logistics. */
@Epic("Relocation")
@Feature("Logistics journal — role access")
public class LogisticsAccessApiTest extends BaseFunctionalTest {

    private static final List<String> ACTIVE = List.of("CREATED", "CANCELLED");
    private static final List<String> HISTORY = List.of("RETURNED", "FINISHED", "AUTO_FINISHED");

    @Test
    @TestCaseId("TC-LOG-API-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("LOGIST reads the global active/history lists and exports without relocation::view")
    public void logistCanReadAndExportGlobalJournal() {
        assertGlobalReadAndExport(UserRole.LOGIST);
    }

    @Test
    @TestCaseId("TC-LOG-API-002")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN reads the same global logistics lists and exports")
    public void adminCanReadAndExportGlobalJournal() {
        assertGlobalReadAndExport(UserRole.ADMIN);
    }

    @Test
    @TestCaseId("TC-LOG-API-003")
    @Severity(SeverityLevel.CRITICAL)
    @Description("PRIMARY_LOCATION_OWNER cannot read or export the global journal without location scope")
    public void ordinaryUserCannotReadOrExportGlobalJournal() {
        assertThat(page(UserRole.PRIMARY_LOCATION_OWNER, ACTIVE, null).statusCode()).isEqualTo(403);
        Response export = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RELOCATION_GET_EXPORT,
                UserRole.PRIMARY_LOCATION_OWNER,
                Map.of("states", ACTIVE, "isOr", false));
        assertThat(export.statusCode()).isEqualTo(403);
    }

    @Test
    @TestCaseId("TC-LOG-API-004")
    @Severity(SeverityLevel.NORMAL)
    @Description("PRIMARY_LOCATION_OWNER still reads their own location's relocations through the scoped API")
    public void ordinaryUserRetainsScopedRelocationRead() {
        Response response = page(UserRole.PRIMARY_LOCATION_OWNER, ACTIVE, ConfigProvider.getPrimaryTestLocationId());
        assertThat(response.statusCode()).isEqualTo(200);
    }

    private void assertGlobalReadAndExport(UserRole role) {
        for (List<String> states : List.of(ACTIVE, HISTORY)) {
            Response list = page(role, states, null);
            assertThat(list.statusCode()).as("%s list %s", role, states).isEqualTo(200);
            List<RelocationResponse> relocations =
                    DatabaseIntegrityValidator.extractList(list, RelocationResponse.class);
            assertThat(relocations).allSatisfy(relocation ->
                    assertThat(states).contains(relocation.getState().name()));

            Response export = apiExecutor.executeWithQueryParams(
                    ApiEndpointDefinition.RELOCATION_GET_EXPORT,
                    role,
                    Map.of("states", states, "isOr", false,
                            "startDate", LocalDate.now(ZoneId.of("Europe/Kyiv")).toString(),
                            "endDate", LocalDate.now(ZoneId.of("Europe/Kyiv")).toString()));
            assertThat(export.statusCode()).as("%s export %s", role, states).isEqualTo(200);
            assertThat(export.asByteArray().length).isGreaterThan(0);
        }
    }

    private Response page(UserRole role, List<String> states, Long senderId) {
        java.util.Map<String, Object> query = new java.util.LinkedHashMap<>();
        query.put("states", states);
        query.put("page", 0);
        query.put("size", 10);
        query.put("isOr", false);
        if (senderId != null) {
            query.put("senderIds", List.of(senderId));
        }
        return apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RELOCATION_GET_PAGE, role, query);
    }
}
