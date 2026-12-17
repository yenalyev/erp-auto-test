package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.BusinessRole;
import com.erp.fixtures.BattalionLocationFilterFixture;
import com.erp.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory") @Feature("CPMA-5879 — battalion location filter")
public class BattalionLocationFilterApiTest extends BaseTest {
    private BattalionLocationFilterFixture data;

    @BeforeClass(alwaysRun = true)
    public void prepareFilter() {
        data = new BattalionLocationFilterFixture(testContext, apiExecutor);
        data.prepare();
        data.bindActor(data.users.createBusinessActor(getPlaywrightSessionProvider(),
                BusinessRole.BUSINESS_UNIT_OWNER, List.of(data.battalion)));
    }

    @AfterClass(alwaysRun = true)
    public void cleanupFilter() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-BAT-FILTER-API-001")
    @Description("Same GET /storages/inventory?locations as the UI; exact single point and combined points/warehouse stock, resourceIds and unchanged siblings.")
    public void singleAndCombinedLocationsHaveExactIsolatedStock() {
        data.assertSelection(Map.of(data.pointA.getId(), 7.0));
        data.assertSelection(Map.of(data.pointB.getId(), 13.0));
        data.assertSelection(Map.of(data.pointA.getId(), 7.0, data.pointB.getId(), 13.0, data.warehouse.getId(), 11.0));
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-BAT-FILTER-API-002")
    @Description("Non-admin with a subtree grant on the dynamic battalion cannot read outsider point; forbidden reads leave all fixture stock unchanged.")
    public void outsiderPointIsDeniedAndStocksAreUnchanged() {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.STORAGE_INVENTORY_MULTI_GET,
                BattalionLocationFilterFixture.ACTOR, Map.of("locations", data.outsider.getId(), "resourceIds", data.resource.getId()));
        Allure.addAttachment("Outsider response", "status=" + response.statusCode() + "\n" + response.asString());
        assertThat(response.statusCode()).isIn(403, 404);
        data.assertUnchanged();
    }
}
