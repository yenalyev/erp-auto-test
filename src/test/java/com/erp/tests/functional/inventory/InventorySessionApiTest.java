package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.models.response.InventoryStateResponse;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static com.erp.models.response.InventoryEventResponse.Type.*;
import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Inventory")
@Feature("REQ-WMS-003 Inventory request workflow")
public class InventorySessionApiTest extends InventoryApiTestBase {

    @Test(priority = 10)
    @TestCaseId("TC-INV-PROC-001")
    @Story("Location owner requests inventory with a reason")
    @Severity(SeverityLevel.CRITICAL)
    public void ownerRequestsInventoryWithReason() {
        String reason = "Розбіжність фактичного та облікового залишку";
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                primaryTestLocationId,
                UserRole.PRIMARY_LOCATION_OWNER,
                reason);

        assertThat(requested.getId()).isNotNull();
        assertThat(requested.getStorage()).isNotNull();
        assertThat(requested.getStorage().getId()).isEqualTo(primaryTestLocationId);
        assertThat(requested.getRequestedAt()).isNotNull();
        assertThat(requested.getRequestedBy()).isNotBlank();

        Response getResponse = apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_INVENTORY_STATUS_GET,
                UserRole.PRIMARY_LOCATION_OWNER,
                String.valueOf(primaryTestLocationId));
        assertThat(getResponse.statusCode()).isEqualTo(200);
        SchemaRegistry.validateIfSuccess(getResponse, ApiEndpointDefinition.STORAGE_INVENTORY_STATUS_GET);
        InventoryStateResponse state = getResponse.as(InventoryStateResponse.class);
        assertThat(state.getState()).isEqualTo("REQUESTED");

        InventoryProcessResponse history = inventoryFixture.requireInventoryProcess(
                requested.getId(), UserRole.ADMIN);
        assertThat(history.getState()).isEqualTo("REQUESTED");
        assertThat(history.getRequestedComment()).isEqualTo(reason);
    }

    @Test(priority = 20)
    @TestCaseId("TC-INV-PROC-002")
    @Story("Admin approves a pending inventory request")
    @Severity(SeverityLevel.CRITICAL)
    public void adminApprovesInventoryRequest() {
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                primaryTestLocationId,
                UserRole.PRIMARY_LOCATION_OWNER,
                "Планова звірка залишків");

        InventoryProcessResponse opened = inventoryFixture.approveInventory(
                primaryTestLocationId,
                UserRole.ADMIN,
                "Погоджено адміністратором");

        assertThat(opened.getId()).isEqualTo(requested.getId());
        assertThat(opened.getOpenedAt()).isNotNull();
        assertThat(opened.getResolutionBy()).isNotBlank();
        assertThat(opened.lastEvent(OPENED).comment()).isEqualTo("Погоджено адміністратором");
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER).getState())
                .isEqualTo("OPEN");
    }

    @Test(priority = 25)
    @TestCaseId("TC-WMS-003-002")
    @Story("Admin closes an open inventory session")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Адміністратор закриває відкриту сесію інвентаризації обраної локації.")
    public void adminClosesInventorySession() {
        inventoryFixture.openSession(primaryTestLocationId);
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState())
                .isEqualTo("OPEN");

        inventoryFixture.closeSession(primaryTestLocationId);

        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState())
                .isEqualTo("CLOSED");
    }

    @Test(priority = 30)
    @TestCaseId("TC-INV-PROC-003")
    @Story("Admin rejects a pending inventory request with an explanation")
    @Severity(SeverityLevel.CRITICAL)
    public void adminRejectsInventoryRequestWithExplanation() {
        InventoryProcessResponse requested = inventoryFixture.requestInventory(
                primaryTestLocationId,
                UserRole.PRIMARY_LOCATION_OWNER,
                "Позапланова перевірка");
        String explanation = "Спочатку завершіть активне переміщення";

        InventoryProcessResponse rejected = inventoryFixture.rejectInventory(
                primaryTestLocationId,
                UserRole.ADMIN,
                explanation);

        assertThat(rejected.getId()).isEqualTo(requested.getId());
        assertThat(rejected.getState()).isEqualTo("REJECTED");
        assertThat(rejected.getResolutionBy()).isNotBlank();
        assertThat(rejected.lastEvent(REJECTED).comment()).isEqualTo(explanation);
        InventoryStateResponse state = inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.PRIMARY_LOCATION_OWNER);
        assertThat(state.getState()).isEqualTo("REJECTED");
        assertThat(state.getEvents().getLast().comment()).isEqualTo(explanation);
    }

    @Test(priority = 40)
    @TestCaseId({"TC-INV-PROC-004", "TC-WMS-003-003"})
    @Story("Location owner cannot approve a request")
    @Severity(SeverityLevel.CRITICAL)
    public void ownerCannotApproveInventoryRequest() {
        inventoryFixture.requestInventory(
                primaryTestLocationId,
                UserRole.PRIMARY_LOCATION_OWNER,
                "Контрольна звірка");

        Response response = inventoryFixture.approveInventoryRaw(
                primaryTestLocationId,
                UserRole.PRIMARY_LOCATION_OWNER,
                "Самостійне погодження");
        assertThat(response.statusCode()).isEqualTo(403);
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState())
                .isEqualTo("REQUESTED");

        InventoryProcessResponse opened = inventoryFixture.approveInventory(
                primaryTestLocationId, UserRole.ADMIN, "Погоджено адміністратором");
        Response closeByOwner = apiExecutor.execute(
                ApiEndpointDefinition.STORAGE_INVENTORY_CLOSE_DELETE,
                UserRole.PRIMARY_LOCATION_OWNER,
                null,
                String.valueOf(opened.getId()));
        assertThat(closeByOwner.statusCode()).isEqualTo(403);
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState())
                .isEqualTo("OPEN");
    }

    @DataProvider(name = "invalidInventoryRequestComments")
    public Object[][] invalidInventoryRequestComments() {
        return new Object[][]{{null}, {""}, {"   "}};
    }

    @Test(priority = 50, dataProvider = "invalidInventoryRequestComments")
    @TestCaseId("TC-INV-PROC-005")
    @Story("API rejects an empty inventory request comment from owner")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Запит без причини (null, порожній рядок або пробіли) має отримати 400. Відомий дефект dev: API зараз приймає такий comment.")
    public void apiRejectsEmptyOwnerRequestComment(String comment) {
        String stateBefore = inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState();
        Response response = inventoryFixture.requestInventoryRaw(
                primaryTestLocationId,
                UserRole.PRIMARY_LOCATION_OWNER,
                comment);

        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState())
                .isEqualTo(stateBefore);
    }

    @Test(priority = 51, dataProvider = "invalidInventoryRequestComments")
    @TestCaseId("TC-INV-PROC-008")
    @Story("API rejects an empty inventory request comment from admin")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Вимога непорожньої причини поширюється і на запит адміністратора. Відомий дефект dev: API зараз приймає порожній comment.")
    public void apiRejectsEmptyAdminRequestComment(String comment) {
        String stateBefore = inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState();
        Response response = inventoryFixture.requestInventoryRaw(
                primaryTestLocationId,
                UserRole.ADMIN,
                comment);

        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(inventoryFixture.getInventoryState(primaryTestLocationId, UserRole.ADMIN).getState())
                .isEqualTo(stateBefore);
    }
}
