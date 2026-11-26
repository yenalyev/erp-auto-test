package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.OrderFiltersFixture;
import com.erp.pages.OrderFiltersPage;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Orders") @Feature("Фільтри сторінки замовлень")
public class OrderFiltersTest extends BaseUITest {
    private OrderFiltersFixture data;
    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareFilters() {
        data = new OrderFiltersFixture(testContext, apiExecutor);
        data.prepare(getPlaywrightSessionProvider());
    }
    @BeforeMethod(alwaysRun = true)
    public void loginAdmin() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN.getUsername(), "all");
    }
    @AfterClass(alwaysRun = true)
    public void cleanupFilters() { if (data != null) data.cleanup(); }

    private OrderFiltersPage journal() {
        OrderFiltersPage journal = new OrderFiltersPage(page).open();
        journal.search(data.marker);
        journal.assertRows(data.allOrders(), List.of());
        return journal;
    }

    @Test @TestCaseId("TC-ORD-FLT-UI-001")
    @Description("Колонка ID відображає точні API ID кількох ізольованих замовлень, у тому числі після фільтрації.")
    public void idColumnMatchesPersistedOrders() {
        var journal = journal();
        journal.attachScreenshot("TC-ORD-FLT-UI-001 — ID before filtering");
        journal.assertIdColumn(data.allOrders());
        journal.selectBattalion(data.battalion.getName());
        journal.assertRows(data.targetOrders(), List.of(data.otherOrder.getId()));
        journal.assertIdColumn(data.targetOrders());
        journal.attachScreenshot("TC-ORD-FLT-UI-001 — ID after filtering");
    }

    @Test @TestCaseId("TC-ORD-UI-002")
    @Description("Реальне текстове поле: частина назви, інший регістр, no-match, очищення тексту; точні включення/виключення та reset усіх фільтрів.")
    public void resourceTextSearchAndReset() {
        var journal = journal();
        journal.search("ЦІЛЬ");
        journal.assertRows(data.targetOrders(), List.of(data.controlOrder.getId()));
        journal.attachScreenshot("TC-ORD-UI-002 — substring case-insensitive search");
        journal.search(data.marker + "-absent");
        journal.assertRows(List.of(), data.allOrders());
        assertThat(journal.hasEmptyState()).isTrue();
        journal.search(data.marker);
        journal.assertRows(data.allOrders(), List.of());
        journal.selectBattalion(data.battalion.getName());
        journal.resetFiltersAndWait();
        journal.assertTextSearchEmpty();
        // Narrow again by own marker; the foreign battalion must be restored by Reset.
        journal.search(data.marker);
        journal.assertRows(data.allOrders(), List.of());
        journal.attachScreenshot("TC-ORD-UI-002 — reset restores both battalions");
    }

    @Test @TestCaseId("TC-ORD-FLT-UI-002")
    @Description("Вибір батальйону включає його, двох різних дітей та grandchild; інший батальйон виключено. Перевіряється реальний UI-запит storageIds.")
    public void battalionAutomaticallyIncludesDescendants() {
        var journal = journal();
        var response = journal.selectBattalion(data.battalion.getName());
        var ids = Arrays.stream(URLDecoder.decode(response.url(), StandardCharsets.UTF_8).split("[?&]"))
                .filter(p -> p.startsWith("storageIds=") || p.startsWith("storageIds[]="))
                .flatMap(p -> Arrays.stream(p.substring(p.indexOf('=') + 1).split(",")))
                .map(Long::valueOf).toList();
        assertThat(ids).containsAll(data.subtree()).doesNotContain(data.other.getId());
        journal.assertRows(List.of(data.parentOrder.getId(), data.childOrder.getId(), data.siblingOrder.getId(), data.grandchildOrder.getId(), data.controlOrder.getId()), List.of(data.otherOrder.getId()));
        journal.attachScreenshot("TC-ORD-FLT-UI-002 — entire battalion subtree");
    }

    @Test @TestCaseId("TC-ORD-FLT-UI-003")
    @Description("Текст назви ресурсу та батальйон застосовуються разом; no-match не знімає вибраного замовника.")
    public void customerAndResourceFiltersIntersect() {
        var journal = journal();
        journal.selectBattalion(data.battalion.getName());
        journal.search(data.target.getName());
        journal.assertRows(data.targetOrders(), List.of(data.controlOrder.getId(), data.otherOrder.getId()));
        journal.search(data.marker + "-absent");
        journal.assertRows(List.of(), data.allOrders());
        journal.search(data.marker);
        journal.assertRows(data.targetOrders(), List.of(data.otherOrder.getId()));
        journal.attachScreenshot("TC-ORD-FLT-UI-003 — combined filters preserve customer");
    }

    @Test @TestCaseId("TC-ORD-FLT-UI-004")
    @Description("Уточнення користувача 26.11.2026: погоджена назва фільтра — Отримувачі. Перевірити видимий контрол із цією точною назвою; попередній дефект і прогін збережено в історії.")
    public void customerFilterHasRequestedName() {
        var journal = journal();
        journal.attachScreenshot("TC-ORD-FLT-UI-004 — customer filter name");
        assertThat(journal.hasCustomerFilterName()).as("Фільтр має бути позначено «Отримувачі»").isTrue();
    }

    @Test @TestCaseId("TC-ORD-032")
    @Description("API resourceSearch перевіряє точні ID: включення, контрольний ресурс, no-match, порожній рядок та інший регістр.")
    public void apiResourceSearchReturnsExactOrders() {
        assertThat(data.query(UserRole.ADMIN, data.subtree(), data.target.getName().toUpperCase(Locale.ROOT)))
                .containsExactlyInAnyOrderElementsOf(data.targetOrders());
        assertThat(data.query(UserRole.ADMIN, data.subtree(), data.marker + "-absent")).isEmpty();
        assertThat(data.query(UserRole.ADMIN, data.subtree(), ""))
                .containsExactlyInAnyOrder(data.parentOrder.getId(), data.childOrder.getId(), data.siblingOrder.getId(), data.grandchildOrder.getId(), data.controlOrder.getId());
    }

    @Test @TestCaseId("TC-ORD-FLT-API-001")
    @Description("Динамічний керівник має grant лише на створений батальйон; чужий storageIds разом із resourceSearch не розширює права.")
    public void apiFiltersCannotExposeForeignBattalion() {
        assertThat(data.query(OrderFiltersFixture.READER, List.of(data.battalion.getId()), data.marker)).contains(data.parentOrder.getId());
        var query = Map.<String,Object>of("storageIds", List.of(data.battalion.getId(),data.other.getId()), "resourceSearch", data.marker, "size", 100);
        var response = apiExecutor.executeWithQueryParams(com.erp.api.endpoints.ApiEndpointDefinition.ORDER_GET_PAGE, OrderFiltersFixture.READER, query);
        assertThat(response.statusCode()).isIn(200,403);
        if (response.statusCode() == 200) assertThat(response.as(com.erp.models.response.PagedOrderResponse.class).getContent())
                .extracting(com.erp.models.response.OrderResponse::getId).doesNotContain(data.otherOrder.getId());
        assertThat(data.query(UserRole.ADMIN, List.of(data.other.getId()), data.marker)).containsExactly(data.otherOrder.getId());
    }
}
