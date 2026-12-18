package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.OrderRotaFixture;
import com.erp.models.response.OrderResponse;
import com.erp.pages.OrderRotaPage;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Orders") @Feature("Обов'язкова рота замовлення")
public class OrderRotaTest extends BaseUITest {
    private OrderRotaFixture data;
    private static final List<String> ROTAS = List.of("Рота 1", "Рота 2", "Рота 3", "Рота 4");
    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareRota() {
        data = new OrderRotaFixture(testContext, apiExecutor);
        data.prepare(getPlaywrightSessionProvider());
    }
    @AfterClass(alwaysRun = true)
    public void cleanupRota() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-ORD-ROTA-API-001")
    @Description("Клієнтський payload: storageId, rota, needBy, lines[{resourceId,quantity}]. Усі 4 роти на двох власних батальйонах; повторний GET та контрольний sibling.")
    public void allFourRotasPersistForBothBattalions() {
        var control = data.get(data.create(data.b.getId(), "Рота 2").getId());
        for (var location : List.of(data.a, data.b)) for (String rota : ROTAS) {
            Allure.step(location.getName() + ": " + rota, () -> {
                var order = data.create(location.getId(), rota);
                assertOrder(data.get(order.getId()), rota, location.getId());
                assertThat(data.get(control.getId())).usingRecursiveComparison().isEqualTo(control);
            });
        }
    }

    @Test @TestCaseId("TC-ORD-ROTA-API-002")
    public void invalidCreateDoesNotCreateOrders() {
        var before = data.ids(data.a.getId());
        var softly = new SoftAssertions();
        for (String rota : Arrays.asList(null, "", "   ", "Рота 0", "Рота 5", "довільна рота")) {
            Allure.step("Reject rota=" + rota, () -> {
                var response = apiExecutor.execute(ApiEndpointDefinition.ORDER_POST_CREATE, UserRole.ADMIN, data.request(data.a.getId(), rota));
                if (response.statusCode() == 200) data.track(response.jsonPath().getLong("id"));
                softly.assertThat(response.statusCode()).as("Invalid rota=%s: %s", rota, response.asString()).isEqualTo(400);
                softly.assertThat(response.asString()).contains("rota");
            });
        }
        // Map deliberately omits the property, independently of Jackson null inclusion.
        var missing = Map.of("storageId", data.a.getId(), "needBy", com.erp.data.factories.order.OrderDataFactory.defaultNeedBy().toString(),
                "lines", List.of(Map.of("resourceId", data.resource.getId(), "quantity", 2)));
        var response = apiExecutor.execute(ApiEndpointDefinition.ORDER_POST_CREATE, UserRole.ADMIN, missing);
        if (response.statusCode() == 200) data.track(response.jsonPath().getLong("id"));
        softly.assertThat(response.statusCode()).as("Omitted rota: %s", response.asString()).isEqualTo(400);
        softly.assertThat(response.asString()).contains("rota");
        softly.assertThat(data.ids(data.a.getId())).containsExactlyInAnyOrderElementsOf(before);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-ORD-ROTA-API-003")
    public void editPersistsAndRejectsInvalidRota() {
        var order = data.create(data.a.getId(), "Рота 1");
        var control = data.get(data.create(data.a.getId(), "Рота 2").getId());
        var response = apiExecutor.execute(ApiEndpointDefinition.ORDER_PUT_UPDATE, UserRole.ADMIN,
                data.request(data.a.getId(), "Рота 4"), order.getId());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var saved = data.get(order.getId()); assertOrder(saved, "Рота 4", data.a.getId());
        var softly = new SoftAssertions();
        for (String invalid : Arrays.asList(null, "", "  ", "Рота 5")) {
            var rejected = apiExecutor.execute(ApiEndpointDefinition.ORDER_PUT_UPDATE, UserRole.ADMIN,
                    data.request(data.a.getId(), invalid), order.getId());
            softly.assertThat(rejected.statusCode()).as("Invalid update %s: %s", invalid, rejected.asString()).isEqualTo(400);
            softly.assertThat(rejected.asString()).contains("rota");
            softly.assertThat(data.get(order.getId())).usingRecursiveComparison().isEqualTo(saved);
        }
        softly.assertThat(data.get(control.getId())).usingRecursiveComparison().isEqualTo(control);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-ORD-ROTA-API-004")
    public void rotaDoesNotBypassBattalionPermissions() {
        var own = data.orders.createOrder(OrderRotaFixture.AUTHOR, data.request(data.a.getId(), "Рота 1"));
        assertOrder(data.get(own.getId()), "Рота 1", data.a.getId());
        var foreign = data.get(data.create(data.b.getId(), "Рота 2").getId());
        var before = data.ids(data.b.getId());
        var create = apiExecutor.execute(ApiEndpointDefinition.ORDER_POST_CREATE, OrderRotaFixture.AUTHOR, data.request(data.b.getId(), "Рота 4"));
        if (create.statusCode() == 200) data.track(create.jsonPath().getLong("id"));
        var update = apiExecutor.execute(ApiEndpointDefinition.ORDER_PUT_UPDATE, OrderRotaFixture.AUTHOR,
                data.request(data.b.getId(), "Рота 4"), foreign.getId());
        var softly = new SoftAssertions();
        softly.assertThat(create.statusCode()).as(create.asString()).isEqualTo(403);
        softly.assertThat(update.statusCode()).as(update.asString()).isEqualTo(403);
        softly.assertThat(data.ids(data.b.getId())).containsExactlyInAnyOrderElementsOf(before);
        softly.assertThat(data.get(foreign.getId())).usingRecursiveComparison().isEqualTo(foreign);
        softly.assertAll();
    }

    private OrderRotaPage createForm(Long location) {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, location);
        var form = new OrderRotaPage(page);
        form.open().clickCreateOrder();
        return form;
    }
    @Test @TestCaseId("TC-ORD-ROTA-UI-001")
    public void sameRequiredOptionsForBothBattalions() {
        for (var location : List.of(data.a, data.b)) {
            var form = createForm(location.getId());
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("order-create-rota")).hasText("Оберіть роту");
            form.chooseTodayAsCreateNeedBy().fillCreateResourceLine(data.resource.getName(), "2");
            var posts = new AtomicInteger();
            java.util.function.Consumer<com.microsoft.playwright.Request> listener = r -> {
                if (r.url().endsWith("/orders") && r.method().equals("POST")) posts.incrementAndGet();
            };
            page.onRequest(listener);
            try {
                form.submitCreateDialog();
                com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.locator("p").filter(new com.microsoft.playwright.Locator.FilterOptions().setHasText("Оберіть роту"))).isVisible();
                form.attachScreenshot("TC-ORD-ROTA-UI-001 — required rota " + location.getId());
                assertThat(posts.get()).isZero();
            } finally { page.offRequest(listener); }
            form.assertOptions("order-create-rota");
            form.choose("order-create-rota", "Рота 1");
            page.reload();
        }
    }

    @Test @TestCaseId("TC-ORD-ROTA-UI-002")
    public void uiCreateEditAndReopen() {
        var form = createForm(data.a.getId());
        form.choose("order-create-rota", "Рота 3");
        form.chooseTodayAsCreateNeedBy().fillCreateResourceLine(data.resource.getName(), "2");
        form.attachScreenshot("TC-ORD-ROTA-UI-002 — create rota 3");
        // Track response immediately, even if the following dialog assertion fails.
        page.onResponse(r -> {
            if (r.url().endsWith("/orders") && r.request().method().equals("POST") && r.status() == 200) {
                var idMatcher = java.util.regex.Pattern.compile("\"id\"\\s*:\\s*(\\d+)").matcher(r.text());
                if (idMatcher.find()) data.track(Long.parseLong(idMatcher.group(1)));
            }
        });
        long id = form.submitCreateDialogAndGetOrderId(); data.track(id);
        assertOrder(data.get(id), "Рота 3", data.a.getId());
        page.getByTestId("order-detail-edit").click();
        form.assertOptions("order-detail-edit-rota");
        form.choose("order-detail-edit-rota", "Рота 4"); form.saveEdit();
        assertOrder(data.get(id), "Рота 4", data.a.getId());
        form.openDeepLink(id);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("order-detail-rota")).hasText("Рота 4");
        form.attachScreenshot("TC-ORD-ROTA-UI-002 — reopened rota 4");
    }
    private void assertOrder(OrderResponse value, String rota, Long location) {
        assertThat(value.getRota()).isEqualTo(rota);
        assertThat(value.getStorage().getId()).isEqualTo(location);
        assertThat(value.getLines()).hasSize(1);
        assertThat(value.getLines().getFirst().getResource().getId()).isEqualTo(data.resource.getId());
        assertThat(value.getLines().getFirst().getQuantity()).isEqualByComparingTo("2");
    }
}
