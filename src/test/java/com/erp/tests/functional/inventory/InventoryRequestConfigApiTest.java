package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.tests.BaseTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("REQ-INV-REQUEST-RESOURCES")
public class InventoryRequestConfigApiTest extends BaseTest {
    @Test
    @TestCaseId("TC-INV-REMOVE-RES-API-002")
    @Description("Глобальний app-config не містить колишнього прапорця форми інвентаризації canSubmitResources.")
    public void inventoryResourceSelectionFlagIsAbsent() throws java.io.IOException {
        var response = Allure.step("GET глобального app-config як ADMIN", () ->
                apiExecutor.execute(ApiEndpointDefinition.APP_CONFIG_GET_ALL, UserRole.ADMIN));
        assertThat(response.statusCode()).isEqualTo(200);
        var config = new ObjectMapper().readTree(response.asString());
        assertThat(config.isArray()).as("app-config returns an array").isTrue();
        assertThat(config.size()).as("Global app-config entries").isPositive();
        var configNames = config.findValuesAsText("name");
        Allure.addAttachment("Inventory flag lookup", "canSubmitResources present: "
                + configNames.contains("canSubmitResources"));
        assertThat(configNames).as("Global app-config option names").doesNotContain("canSubmitResources");
    }
}
