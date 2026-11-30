package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.BattalionInternalRequestFixture;
import com.erp.fixtures.UserFixture;
import com.erp.pages.BattalionInternalRequestPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;

import static com.erp.fixtures.BattalionInternalRequestFixture.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Внутрішні запити батальйонів — UI")
public class BattalionInternalRequestUiTest extends BaseUITest {
    private BattalionInternalRequestFixture f;

    @BeforeClass(alwaysRun = true)
    public void prepareScenario() {
        f = new BattalionInternalRequestFixture(testContext, apiExecutor);
        f.prepare(getPlaywrightSessionProvider());
        f.requesterUiAccess(true);
    }

    @AfterMethod(alwaysRun = true)
    public void closeScenarioRequests() { if (f != null) f.closeRequests(); }

    @AfterClass(alwaysRun = true)
    public void cleanupScenario() { if (f != null) f.cleanup(); }

    private BattalionInternalRequestPage as(UserFixture.BusinessActor actor, long storageId, boolean incoming) {
        browserContext.clearCookies();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        return new BattalionInternalRequestPage(page).open(storageId, incoming);
    }

    @Test @TestCaseId("TC-BIR-UI-001")
    @Description("Real category selection, resource autocomplete, quantity, source allocation, per-supplier note and POST /batch. API prepares data only; UI performs creation and GET verifies persistence.")
    public void createFiltersStockAndComment() {
        f.resetStock();
        Map<String, Double> before = f.stock();
        var view = as(f.requesterActor, f.requester.getId(), false);
        view.create();
        view.category(f.category.getId());
        // Search the common run marker: category must eliminate our control resource.
        Response filtered = page.waitForResponse(r -> r.url().contains("/resources/autocomplete")
                && r.request().method().equals("GET") && r.url().contains("category"), () -> view.searchResource(f.marker));
        assertThat(filtered.status()).isEqualTo(200);
        assertThat(view.resourceOption(f.resource.getName())).isVisible();
        assertThat(view.resourceOption(f.control.getName())).hasCount(0);
        view.attachScreenshot("TC-BIR-UI-001 — відбір за категорією");
        view.resource(f.resource.getName(), 4);
        assertThat(view.ownStock(f.resource.getId())).hasValue(java.util.regex.Pattern.compile("^3(?:\\s.*)?$"));
        assertThat(view.sources(f.resource.getId())).hasValue(java.util.regex.Pattern.compile("^10(?:\\s.*)?$"));
        view.next();
        assertThat(view.supplierRow(f.resource.getId(), f.supplier.getId())).containsText(f.supplier.getName());
        assertThat(view.supplierRow(f.resource.getId(), f.foreign.getId())).hasCount(0);
        String other = "location-request-sources-" + f.resource.getId() + "-other";
        page.getByTestId("location-request-sources-" + f.resource.getId() + "-add-other").click();
        page.getByTestId(other).click();
        assertThat(page.getByTestId(other + "-" + f.battalion.getId())).isVisible();
        assertThat(page.getByTestId(other + "-" + f.foreign.getId())).hasCount(0);
        assertThat(page.getByTestId(other + "-" + f.otherBattalion.getId())).hasCount(0);
        page.getByTestId(other + "-cancel").click();
        view.note(f.supplier.getId(), f.marker + "-ui-comment");
        view.attachScreenshot("TC-BIR-UI-001 — залишки, постачальник і коментар");
        Response created = page.waitForResponse(r -> r.url().contains("/location-requests/batch")
                && r.request().method().equals("POST"), () -> view.submit().click());
        assertThat(created.status()).isBetween(200, 299);
        long id = new io.restassured.path.json.JsonPath(created.text()).getLong("[0].id");
        f.trackRequest(id);
        var saved = f.get(REQUESTER, id); success(saved);
        assertThat(saved.jsonPath().getDouble("lines[0].requestedAmount")).isEqualTo(4);
        assertThat(saved.jsonPath().getLong("supplierStorage.id")).isEqualTo(f.supplier.getId());
        assertThat(saved.jsonPath().getList("comments.text", String.class)).contains(f.marker + "-ui-comment");
        assertThat(f.stock()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-BIR-UI-002")
    public void formWarnsButAllowsAmountAboveSupplierStock() {
        f.resetStock();
        Set<Long> before = f.ids(f.requester.getId());
        Map<String, Double> stock = f.stock();
        var view = as(f.requesterActor, f.requester.getId(), false);
        view.create();
        view.resource(f.resource.getName(), 11);
        view.next();
        view.amount(f.resource.getId(), f.supplier.getId()).fill("11");
        assertThat(view.supplierRow(f.resource.getId(), f.supplier.getId()))
                .containsText("більше, ніж вільно");
        assertThat(view.submit()).isEnabled();
        view.attachScreenshot("TC-BIR-UI-002 — запит 11 при залишку 10");
        Response response = page.waitForResponse(r -> r.url().contains("/location-requests/batch")
                && r.request().method().equals("POST"), () -> view.submit().click());
        assertThat(response.status()).isBetween(200, 299);
        List<Number> createdIds = new io.restassured.path.json.JsonPath(response.text()).getList("id");
        createdIds.forEach(id -> f.trackRequest(id.longValue()));
        assertThat(createdIds).hasSize(1);
        long id = createdIds.getFirst().longValue();
        var saved = f.get(REQUESTER, id);
        success(saved);
        assertThat(saved.jsonPath().getDouble("lines[0].requestedAmount")).isEqualTo(11);
        assertThat(saved.jsonPath().getLong("supplierStorage.id")).isEqualTo(f.supplier.getId());
        Set<Long> expectedIds = new HashSet<>(before);
        expectedIds.add(id);
        assertThat(f.ids(f.requester.getId())).isEqualTo(expectedIds);
        assertThat(f.stock()).isEqualTo(stock);
        assertThat(view.dialog()).isHidden();
    }

    @Test @TestCaseId("TC-BIR-UI-003")
    public void incomingRequestCanBeDeclinedWithReason() {
        f.resetStock();
        long id = f.create(2);
        Map<String, Double> before = f.stock();
        var view = as(f.responderActor, f.supplier.getId(), true);
        view.detail(id); view.decline();
        assertThat(view.declineSubmit()).isDisabled();
        view.reason(f.marker + "-ui-reason");
        view.attachScreenshot("TC-BIR-UI-003 — відхилення з причиною");
        Response response = page.waitForResponse(r -> r.url().contains("/location-requests/" + id + "/decline")
                && r.request().method().equals("PUT"), () -> view.declineSubmit().click());
        assertThat(response.status()).isBetween(200, 299);
        var saved = f.get(REQUESTER, id); success(saved);
        assertThat(saved.jsonPath().getString("state")).isEqualTo("DECLINED");
        assertThat(saved.jsonPath().getString("declineReason")).isEqualTo(f.marker + "-ui-reason");
        assertThat(f.stock()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-BIR-UI-004")
    public void incomingRequestOpensShipmentWithSavedLines() {
        f.resetStock();
        long id = f.create(4);
        Map<String, Double> before = f.stock();
        var view = as(f.responderActor, f.supplier.getId(), true);
        view.detail(id);
        view.attachScreenshot("TC-BIR-UI-004 — вхідний запит і дія відправлення");
        view.ship();
        page.waitForURL(url -> url.contains("/relocation/create-output") && url.contains("locationRequestId=" + id));
        assertThat(page.getByText(f.resource.getName(), new Page.GetByTextOptions().setExact(true)).first()).isVisible();
        assertThat(page.getByRole(AriaRole.SPINBUTTON).first()).hasValue("4");
        view.attachScreenshot("TC-BIR-UI-004 — форма переміщення зі збереженими рядками");
        assertThat(f.get(REQUESTER, id).jsonPath().getString("state")).isEqualTo("NEW");
        assertThat(f.stock()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-BIR-UI-005")
    @Description("Only LOCATION-scoped location-request.read/create, no relocation.read: the agreed requirement says users granted request access can see their requests. Preserve a failing assertion if the merged relocation route returns 403.")
    public void requestOnlyPermissionsOpenRequestsTab() {
        f.requesterUiAccess(false);
        try {
            var outgoing = f.list(REQUESTER, f.requester.getId(), "OUTGOING");
            assertThat(outgoing.statusCode())
                    .as("Request-only actor can list outgoing requests at the created location %s", f.requester.getId())
                    .isEqualTo(200);
            var view = as(f.requesterActor, f.requester.getId(), false);
            view.attachScreenshot("TC-BIR-UI-005 — доступ лише за правами запитів");
            assertThat(page.getByTestId("location-request-create")).isVisible();
        } finally { f.requesterUiAccess(true); }
    }
}
