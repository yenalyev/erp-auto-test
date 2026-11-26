package com.erp.tests.functional.production;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionEmptyInputsFixture;
import com.erp.models.request.ManufacturingListRequest;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@Epic("Production") @Feature("Production empty inputs validation")
public class ProductionEmptyInputsApiTest extends BaseFunctionalTest {
    private ProductionEmptyInputsFixture f;
    private final ObjectMapper mapper = new ObjectMapper().findAndRegisterModules();

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepare() {
        f = new ProductionEmptyInputsFixture(testContext, apiExecutor);
        f.prepare(getPlaywrightSessionProvider());
    }
    @AfterMethod(alwaysRun = true) public void cleanupRecords() { if (f != null) f.getData().cleanupProductions(); }
    @AfterClass(alwaysRun = true) public void cleanup() { if (f != null) f.cleanup(); }

    @DataProvider public Object[][] roles() {
        return new Object[][]{{BusinessRole.BUSINESS_UNIT_OWNER}, {BusinessRole.CREW_INVENTORY_OPERATOR}};
    }
    @DataProvider public Object[][] emptyCollections() { return variants("empty", "null", "omitted"); }
    @DataProvider public Object[][] emptyRows() { return variants("empty-row", "resource-null", "amount-null", "amount-zero", "amount-negative"); }
    private Object[][] variants(String... values) {
        return java.util.Arrays.stream(roles()).flatMap(row -> java.util.Arrays.stream(values)
                .map(value -> new Object[]{row[0], value})).toArray(Object[][]::new);
    }

    @Test(dataProvider = "emptyCollections") @TestCaseId("TC-PROD-EMPTY-API-001")
    @Description("POST як у useProductionCreate: shift + items з outputs та inputs. Для карти з двома обов'язковими компонентами inputs=[]/null/відсутнє поле мають дати 400 без випуску без сировини. Відомий дефект dev 21.10.2026: null та відсутнє поле повертають 500 замість очікуваних 400; тест лишається червоним до виправлення продукту.")
    public void emptyInputsAreRejected(BusinessRole role, String variant) {
        f.activate(role);
        ObjectNode body = mapper.valueToTree(f.request());
        ObjectNode item = (ObjectNode) body.withArray("items").get(0);
        switch (variant) {
            case "empty" -> item.putArray("inputs");
            case "null" -> item.putNull("inputs");
            case "omitted" -> item.remove("inputs");
            default -> throw new IllegalArgumentException(variant);
        }
        rejectWithoutEffects(body, "inputs");
    }

    @Test(dataProvider = "emptyRows") @TestCaseId("TC-PROD-EMPTY-API-002")
    @Description("Прямий POST перевіряє порожній рядок inputs, відсутній resourceId/amount, 0 та від'ємний amount. Валідні shift, outputs і решта сировини збережені.")
    public void emptyInputFieldsAreRejected(BusinessRole role, String variant) {
        f.activate(role);
        ObjectNode body = mapper.valueToTree(f.request());
        ObjectNode input = (ObjectNode) body.withArray("items").get(0).withArray("inputs").get(0);
        switch (variant) {
            case "empty-row" -> input.removeAll();
            case "resource-null" -> input.putNull("resourceId");
            case "amount-null" -> input.putNull("amount");
            case "amount-zero" -> input.put("amount", 0);
            case "amount-negative" -> input.put("amount", -1);
            default -> throw new IllegalArgumentException(variant);
        }
        rejectWithoutEffects(body, "inputs");
    }

    @Test(dataProvider = "roles") @TestCaseId("TC-PROD-EMPTY-API-003")
    @Description("POST містить лише один із двох компонентів техкарти. Неповний список не повинен обходити списання другого компонента. Відомий дефект dev 21.10.2026: HTTP 200, створюється продукція й списується лише передана сировина замість очікуваних HTTP 400 та незмінних запасів.")
    public void missingRequiredComponentIsRejected(BusinessRole role) {
        f.activate(role);
        var request = f.request();
        request.getItems().getFirst().getInputs().removeLast();
        rejectWithoutEffects(request, "inputs");
    }

    @Test(dataProvider = "roles") @TestCaseId("TC-PROD-EMPTY-API-004")
    @Description("Bulk POST: валідний item + item з inputs=[]. Помилка другого має відкотити також перший запис, готові партії і списання.")
    public void invalidBulkItemRollsBackValidItem(BusinessRole role) {
        f.activate(role);
        var request = f.request();
        var invalid = f.request().getItems().getFirst();
        invalid.setInputs(List.of());
        request.setItems(List.of(request.getItems().getFirst(), invalid));
        rejectWithoutEffects(request, "inputs");
    }

    @Test(dataProvider = "roles") @TestCaseId("TC-PROD-EMPTY-API-005")
    @Description("Контроль доступу обох персон: валідний клієнтський POST, GET і точні дельти сировини/продукту. Перевірка не може бути зеленою лише через 403 у негативних кейсах.")
    public void validInputsConsumeEveryComponent(BusinessRole role) {
        f.activate(role);
        var request = f.request();
        var before = f.getData().snapshot(null);
        Response response = f.post(request);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var created = response.jsonPath().getList("", ManufacturingItemResponse.class).getFirst();
        var stored = f.getData().getProduction().getById(UserRole.PRIMARY_LOCATION_OWNER, created.getId(), f.getData().getStorageId());
        assertThat(stored.getAmount()).isEqualTo(1.0);
        var after = f.getData().snapshot(null);
        assertThat(after.journal()).isEqualTo(before.journal() + 1);
        assertThat(after.stock().get(f.getData().getProductId()) - before.stock().get(f.getData().getProductId())).isCloseTo(1, within(.001));
        request.getItems().getFirst().getInputs().forEach(input -> assertThat(
                after.stock().get(input.getResourceId()) - before.stock().get(input.getResourceId()))
                .isCloseTo(-input.getAmount().doubleValue(), within(.001)));
    }

    @Test(dataProvider = "roles") @TestCaseId("TC-PROD-EMPTY-API-006")
    @Description("PUT відтворює useProductionUpdate: поле inputs відсутнє; редагування зберігає раніше записану сировину, перераховує її на нову кількість. Валідація create не повинна зламати update.")
    public void editWithoutResendingInputsPreservesConsumption(BusinessRole role) {
        f.activate(role);
        var original = f.request();
        Response createdResponse = f.post(original);
        assertThat(createdResponse.statusCode()).as(createdResponse.asString()).isEqualTo(200);
        var created = createdResponse.jsonPath().getList("", ManufacturingItemResponse.class).getFirst();
        var before = f.getData().snapshot(null);
        var update = f.request();
        var item = update.getItems().getFirst();
        item.setBatchNumber(original.getItems().getFirst().getBatchNumber());
        item.setAmount(2.0);
        item.getOutputs().getFirst().setTotalAmount(2.0);
        ObjectNode body = mapper.valueToTree(update);
        ((ObjectNode) body.withArray("items").get(0)).remove("inputs");
        Response response = apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.PRODUCTION_PUT_UPDATE,
                UserRole.PRIMARY_LOCATION_OWNER, body, created.getId(), f.getData().getStorageId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var stored = f.getData().getProduction().getById(UserRole.PRIMARY_LOCATION_OWNER, created.getId(), f.getData().getStorageId());
        assertThat(stored.getAmount()).isEqualTo(2.0);
        var after = f.getData().snapshot(null);
        assertThat(after.journal()).isEqualTo(before.journal());
        assertThat(after.stock().get(f.getData().getProductId()) - before.stock().get(f.getData().getProductId())).isCloseTo(1, within(.001));
        original.getItems().getFirst().getInputs().forEach(input -> assertThat(
                after.stock().get(input.getResourceId()) - before.stock().get(input.getResourceId()))
                .isCloseTo(-input.getAmount().doubleValue(), within(.001)));
    }

    private void rejectWithoutEffects(Object body, String field) {
        var before = f.getData().snapshot(null);
        Response response = f.post(body);
        var after = f.getData().snapshot(null);
        Allure.addAttachment("Validation response", "application/json", response.asString());
        org.assertj.core.api.SoftAssertions softly = new org.assertj.core.api.SoftAssertions();
        softly.assertThat(response.statusCode()).as("Validation HTTP status: %s", response.asString()).isEqualTo(400);
        softly.assertThat(after).as("Journal, raw/finished stocks and all batch quantities must be unchanged").isEqualTo(before);
        if (response.statusCode() == 400) {
            softly.assertThat(response.jsonPath().getList("errors.field", String.class)).as("Field-level validation")
                    .anyMatch(value -> value.contains(field));
            softly.assertThat(response.jsonPath().getList("errors.messages")).isNotEmpty();
        }
        softly.assertAll();
    }
}
