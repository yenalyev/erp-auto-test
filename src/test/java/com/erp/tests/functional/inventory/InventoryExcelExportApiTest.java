package com.erp.tests.functional.inventory;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.InventoryExcelFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.InventoryExcelAssertions;
import com.erp.utils.assertions.InventoryExcelAssertions.Stock;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-WMS-007-EXCEL")
@Story("Інвентаризація — експорт в Excel")
@Severity(SeverityLevel.CRITICAL)
public class InventoryExcelExportApiTest extends BaseFunctionalTest {
    private InventoryExcelFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        data = new InventoryExcelFixture(testContext, apiExecutor, getPlaywrightSessionProvider());
        data.arrange();
    }

    @AfterMethod(alwaysRun = true)
    public void unchanged() { if (data != null && data.owner != null) data.assertUnchanged(); }

    @AfterClass(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @Test
    @TestCaseId("TC-INV-XLSX-API-001")
    @Description("UI handleExport: GET /export-analytics/inventory?locations=A,B. Дробові валові залишки, точні рядки, Unicode, порожні комірки, числові типи та відсутність дочірнього/чужого складів.")
    public void explicitLocationsHaveExactRowsAndNumericTotals() throws IOException {
        verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId(), data.b.getId()), null), selected());
    }

    @Test
    @TestCaseId("TC-INV-XLSX-API-002")
    @Description("UI handleExport: ADMIN parentStorageId=A включає доступний дочірній склад. locations=A включає тільки A. Owner з LOCATION-grants на A/B не отримує доступ до child. Порожній склад не додає колонку.")
    public void hierarchyAndExplicitLocationHaveDifferentScopes() throws IOException {
        var a = atA();
        var hierarchy = new ArrayList<>(a);
        hierarchy.add(stock(data.child, data.shared, 1.75));
        verify(data.inventory.exportRemaindersHierarchy(UserRole.ADMIN, data.a.getId(), null), hierarchy);
        verify(data.inventory.exportRemaindersByLocations(UserRole.ADMIN,
                List.of(data.a.getId()), null), a);
        verify(data.inventory.exportRemaindersHierarchy(InventoryExcelFixture.OWNER, data.a.getId(), null), a);
    }

    @Test
    @TestCaseId("TC-INV-XLSX-API-003")
    @Description("GET /export-analytics/inventory з пошуком, categories, resourceIds, tags, suppliers (один/два значення OR) і їх перетином. Кожна книга перевіряється на точний склад рядків обох аркушів.")
    public void filtersAndTheirIntersectionApplyToBothSheets() throws IOException {
        var shared = List.of(stock(data.a, data.shared, 2.25), stock(data.b, data.shared, 3.5));
        for (var filters : List.<Map<String, Object>>of(
                Map.of("searchTerm", data.shared.getName()),
                Map.of("resourceIds", List.of(data.shared.getId())),
                Map.of("tags", List.of(data.tag)),
                Map.of("suppliers", List.of("МОУ")),
                Map.of("searchTerm", data.shared.getName(), "categories", List.of(data.shared.getCategory().getId()),
                        "resourceIds", List.of(data.shared.getId()), "tags", List.of(data.tag),
                        "suppliers", List.of("МОУ")))) {
            verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                    List.of(data.a.getId(), data.b.getId()), filters), shared);
        }
        verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId(), data.b.getId()), Map.of("suppliers", List.of("МОУ", "Інші"))),
                List.of(stock(data.a, data.shared, 2.25), stock(data.b, data.shared, 3.5), stock(data.a, data.onlyA, 7)));
        verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId(), data.b.getId()),
                Map.of("categories", List.of(data.otherCategory.getCategory().getId()))),
                List.of(stock(data.a, data.otherCategory, 17)));
    }

    @Test
    @TestCaseId("TC-INV-XLSX-API-004")
    @Description("UI showZeroStock false/default/true: zero StorageItem має числовий 0 в обох аркушах тільки при true. Повторний false виключає нуль.")
    public void zeroStockToggleCanBeRepeated() throws IOException {
        for (boolean show : List.of(false, true, false)) {
            verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                    List.of(data.a.getId()), Map.of("resourceIds", List.of(data.zero.getId()), "showZeroStock", show)),
                    show ? List.of(stock(data.a, data.zero, 0)) : List.of());
        }
        verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId()), Map.of("resourceIds", List.of(data.zero.getId()))), List.of());
    }

    @Test
    @TestCaseId("TC-INV-XLSX-API-005")
    @Description("Пошук без збігів повертає валідну книгу з двома аркушами й тільки заголовками. Очищення фільтра повертає точний початковий набір.")
    public void emptySearchThenResetDoesNotReusePreviousExport() throws IOException {
        verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId(), data.b.getId()), Map.of("searchTerm", "no-match-" + data.tag)), List.of());
        verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId(), data.b.getId()), null), selected());
    }

    @Test
    @TestCaseId("TC-INV-XLSX-API-006")
    @Description("Прямий GET locations=A,foreign не обходить RBAC: 403 без XLSX. Позитивний контроль locations=A,B повертає лише власні залишки; stocks усіх локацій незмінні.")
    public void forbiddenLocationRejectsWholeExplicitExport() throws IOException {
        Response denied = data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId(), data.foreign.getId()), null);
        assertThat(denied.statusCode()).isEqualTo(403);
        assertThat(denied.header("Content-Disposition")).isNull();
        verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                List.of(data.a.getId(), data.b.getId()), null), selected());
    }

    @Test
    @TestCaseId("TC-WMS-007-026")
    @Description("Два власні склади з дробовим R=2.25/3.5 та бронюванням 0.5/1.25: XLSX має валовий залишок 5.75 і бронь 1.75. Бронювання створені реальним lifecycle замовлень та зняті у finally.")
    public void fractionalStockAndActiveBookingsRemainSeparate() throws IOException {
        List<Long> orders = new ArrayList<>();
        List<Long> requesters = new ArrayList<>();
        try {
            book(data.a, data.b, 0.5, orders, requesters);
            book(data.b, data.a, 1.25, orders, requesters);
            verify(data.inventory.exportRemaindersByLocations(InventoryExcelFixture.OWNER,
                    List.of(data.a.getId(), data.b.getId()), Map.of("resourceIds", List.of(data.shared.getId()))),
                    List.of(new Stock(data.a.getName(), data.shared.getName(), 2.25, 0.5,
                                    data.shared.getUnit().getShortName(), data.shared.getCategory().getName()),
                            new Stock(data.b.getName(), data.shared.getName(), 3.5, 1.25,
                                    data.shared.getUnit().getShortName(), data.shared.getCategory().getName())));
        } finally {
            for (int i = 0; i < orders.size(); i++) data.orders.cancel(UserRole.ADMIN, orders.get(i), requesters.get(i));
        }
    }

    private void book(StorageResponse source, StorageResponse requester, double amount,
                      List<Long> orders, List<Long> requesters) {
        data.storages.ensureOrderHub(UserRole.ADMIN, source.getId());
        var order = data.orders.createOrder(UserRole.ADMIN, requester.getId(), data.shared.getId(), amount + 1);
        orders.add(order.getId());
        requesters.add(requester.getId());
        data.orders.takeToWork(UserRole.ADMIN, order.getId(), requester.getId());
        data.orders.setGathering(UserRole.ADMIN, order.getId(), requester.getId(), source.getId());
        data.orders.book(UserRole.ADMIN, order.getId(), requester.getId(), data.shared.getId(), amount);
    }

    private List<Stock> atA() {
        return List.of(stock(data.a, data.shared, 2.25), stock(data.a, data.onlyA, 7), stock(data.a, data.otherCategory, 17));
    }
    private List<Stock> selected() {
        var rows = new ArrayList<>(atA());
        rows.add(stock(data.b, data.shared, 3.5));
        rows.add(stock(data.b, data.onlyB, 11));
        return rows;
    }
    private Stock stock(StorageResponse storage, ResourceResponse resource, double amount) {
        return new Stock(storage.getName(), resource.getName(), amount, 0,
                resource.getUnit().getShortName(), resource.getCategory().getName());
    }
    private void verify(Response response, List<Stock> expected) throws IOException {
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.header("Content-Disposition")).contains("attachment", ".xlsx");
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("Inventory Excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), ".xlsx");
        InventoryExcelAssertions.assertWorkbook(bytes, expected);
    }
}
