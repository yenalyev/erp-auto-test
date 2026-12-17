package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Integration")
@Feature("Словники Файти — ким використано")
public class FaitaMappingUsageApiTest extends BaseFunctionalTest {
    private static final long UNKNOWN_ID = Long.MAX_VALUE;

    @Test
    @TestCaseId("TC-FMAP-API-013")
    public void returnsNoUsageForUnknownSources() {
        for (var endpoint : List.of(FAITA_MAPPING_UNMAPPED_AMMO_UNITS, FAITA_MAPPING_UNMAPPED_INITIATOR_UNITS)) {
            Allure.step(endpoint.name(), () -> {
                var response = apiExecutor.execute(endpoint, UserRole.ADMIN, null, UNKNOWN_ID);
                assertThat(response.statusCode()).as("GET %s", endpoint.getPath()).isEqualTo(200);
                assertThat(response.jsonPath().getList("$")).isEmpty();
            });
        }
        Allure.step("Пошук за синтетичною назвою", () -> {
            var response = apiExecutor.executeWithQueryParams(FAITA_MAPPING_UNMAPPED_PART_UNITS, UserRole.ADMIN,
                    Map.of("name", "QA + " + UUID.randomUUID()));
            assertThat(response.statusCode()).isEqualTo(200);
            assertThat(response.jsonPath().getList("$")).isEmpty();
        });
        for (var endpoint : List.of(FAITA_MAPPING_AMMO_ALIAS_UNITS, FAITA_MAPPING_INITIATOR_ALIAS_UNITS)) {
            Allure.step(endpoint.name(), () -> {
                var response = apiExecutor.execute(endpoint, UserRole.ADMIN, null, UNKNOWN_ID);
                assertThat(response.statusCode()).as("GET %s", endpoint.getPath()).isEqualTo(400);
            });
        }
    }

    @Test
    @TestCaseId("TC-FMAP-API-014")
    public void requiresAuthenticationForUsageEndpoints() {
        for (var endpoint : List.of(FAITA_MAPPING_AMMO_ALIAS_UNITS, FAITA_MAPPING_INITIATOR_ALIAS_UNITS,
                FAITA_MAPPING_UNMAPPED_AMMO_UNITS, FAITA_MAPPING_UNMAPPED_INITIATOR_UNITS)) {
            Allure.step(endpoint.name(), () -> {
                var response = apiExecutor.execute(endpoint, UserRole.ANONYMOUS, null, UNKNOWN_ID);
                assertThat(response.statusCode()).as("GET %s", endpoint.getPath()).isEqualTo(401);
            });
        }
        Allure.step("Пошук за назвою без сесії", () -> {
            var response = apiExecutor.executeWithQueryParams(FAITA_MAPPING_UNMAPPED_PART_UNITS, UserRole.ANONYMOUS,
                    Map.of("name", "QA + " + UUID.randomUUID()));
            assertThat(response.statusCode()).isEqualTo(401);
        });
    }
}
