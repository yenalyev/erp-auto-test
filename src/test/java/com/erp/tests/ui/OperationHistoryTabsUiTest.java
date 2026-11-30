package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.OperationHistoryTabsPage;
import com.erp.pages.components.DateRangePickerComponent;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.BusinessCalendar;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static com.erp.pages.OperationHistoryTabsPage.*;
import static org.assertj.core.api.Assertions.assertThat;

/**
        REQ-OPER-HIST-TABS. Реальний /history, без route mocks. API використовується тільки
        для ізольованих даних (отримання ресурсів та обладнання від постачальника).
        Локальний tk-ui може відставати від dev; перевіряється справжній розгорнутий UI.
        Асерт перевіряє очікувані таби; їх відсутність є FAIL, подальші кроки не виконуються.
        Default «Ресурси», збереження пошуку/періоду й ARIA-клавіатура — зафіксовані
        припущення UX для цієї вимоги, а не підтверджений контракт старої сторінки.
 */
@Epic("Operation History")
@Feature("Ресурси та Обладнання — окремі таби")
@Severity(SeverityLevel.CRITICAL)
@BrowserTimezone(BrowserTimezone.KYIV)
public class OperationHistoryTabsUiTest extends BaseUITest {
    private StorageFixture storages;
    private ResourceFixture resources;
    private EquipmentFixture equipment;
    private RelocationFixture relocations;
    private StorageResponse storage;
    private final List<ResourceResponse> createdResources = new ArrayList<>();
    private final List<Long> receivedRelocations = new ArrayList<>();
    private EquipmentResponse unit;
    private Long equipmentReceiveId;

    @BeforeMethod(alwaysRun = true)
    public void prepareTabsSession() {
        storages = new StorageFixture(testContext, apiExecutor);
        resources = new ResourceFixture(testContext, apiExecutor);
        equipment = new EquipmentFixture(testContext, apiExecutor);
        relocations = new RelocationFixture(testContext, apiExecutor);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-001")
    @Story("Два таби та початковий вибір")
    @Description("Очікуються два таби, default Ресурси та одна активна панель; реальний dev UI без моків.")
    public void resourcesSelectedByDefault() {
        OperationHistoryTabsPage history = openWithTabs("TC-HIST-TABS-UI-001");
        selected(history, RESOURCES, EQUIPMENT);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.equipmentTable()).hasCount(0);
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-002")
    @Story("Ресурсні операції не змішуються з обладнанням")
    @Description("Власні API-отримання ресурсів по 3 та обладнання. Очікується ресурсна панель без обладнання; відсутні таби є FAIL.")
    public void resourcesTabContainsOnlyResourceHistory() {
        OperationHistoryTabsPage history = openSeeded("TC-HIST-TABS-UI-002");
        history.select(RESOURCES);
        history.attachScreenshot("TC-HIST-TABS-UI-002 — ресурси");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(firstResource()))
                .containsText("Отримано");
        assertThat(history.resourceRow(firstResource()).locator("td").nth(3).innerText().trim())
                .matches("3(?:[.,]0+)?(?:\\s.*)?");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.equipmentTable()).hasCount(0);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.activePanel()).not().containsText(unit.getName());
        assertThat(history.visibleCardTitles().allTextContents()).contains("Отримано");
        assertThat(history.visibleCardTitles().allTextContents()).noneMatch(s -> s.contains("Обладнання"));
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-003")
    @Story("Таб обладнання відокремлює таблицю та картки")
    @Description("API arrange через EquipmentFixture.createEquipmentOnStorage. Очікується обладнання без ресурсів; відсутні таби є FAIL.")
    public void equipmentTabContainsOnlyEquipmentHistory() {
        OperationHistoryTabsPage history = openSeeded("TC-HIST-TABS-UI-003");
        history.select(EQUIPMENT);
        history.attachScreenshot("TC-HIST-TABS-UI-003 — обладнання");
        Allure.addAttachment("Equipment panel DOM", "text/html", page.content(), ".html");
        selected(history, EQUIPMENT, RESOURCES);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.equipmentRow(unit.getName()))
                .containsText("Додано");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceTable()).hasCount(0);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.activePanel()).not().containsText(firstResource());
        assertThat(history.visibleCardTitles().allTextContents()).contains("Отримано", "Додано", "Виготовлено");
        assertThat(history.visibleCardTitles().allTextContents()).doesNotContain("Видано", "Використано");
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-004")
    @Story("Повторне перемикання не втрачає і не дублює рядки")
    @Description("Три UI-цикли між табами, порівняння обох таблиць зі snapshot без дублів.")
    public void repeatedSwitchPreservesBothTables() {
        OperationHistoryTabsPage history = openSeeded("TC-HIST-TABS-UI-004");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(firstResource())).hasCount(1);
        List<String> resourceSnapshot = history.resourceRows();
        history.select(EQUIPMENT);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.equipmentRow(unit.getName())).hasCount(1);
        List<String> equipmentSnapshot = history.equipmentRows();
        for (int i = 0; i < 3; i++) {
            history.select(RESOURCES);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(firstResource())).hasCount(1);
            assertThat(history.resourceRows()).containsExactlyElementsOf(resourceSnapshot);
            history.select(EQUIPMENT);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.equipmentRow(unit.getName())).hasCount(1);
            assertThat(history.equipmentRows()).containsExactlyElementsOf(equipmentSnapshot);
        }
        history.attachScreenshot("TC-HIST-TABS-UI-004 — три цикли перемикання");
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-005")
    @Story("Пошук ресурсів після повернення з обладнання")
    @Description("Пошук одного з двох власних ресурсів, round trip, очищення. Збереження пошуку — UX-припущення; відсутні таби є FAIL.")
    public void resourceSearchSurvivesTabRoundTrip() {
        OperationHistoryTabsPage history = openSeeded("TC-HIST-TABS-UI-005");
        history.search().fill(firstResource());
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(firstResource())).hasCount(1);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(secondResource())).hasCount(0);
        history.select(EQUIPMENT).select(RESOURCES);
        history.attachScreenshot("TC-HIST-TABS-UI-005 — пошук після повернення");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.search()).hasValue(firstResource());
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(firstResource())).hasCount(1);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(secondResource())).hasCount(0);
        history.search().fill("");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(secondResource())).hasCount(1);
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-006")
    @Story("Період зберігається між табами")
    @Description("Реальний DateRangePicker 7 днів, запити обох історій, round trip. Спільний період — UX-припущення; відсутні таби є FAIL.")
    public void periodSurvivesTabRoundTrip() {
        OperationHistoryTabsPage history = openSeeded("TC-HIST-TABS-UI-006");
        DateRangePickerComponent dates = new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000);
        List<String> historyResponses = new ArrayList<>();
        java.util.function.Consumer<com.microsoft.playwright.Response> listener = response -> {
            if (response.ok() && "GET".equals(response.request().method())
                    && (response.url().contains("/statistics/resource-operation-history")
                    || response.url().contains("/equipment/history"))) historyResponses.add(response.url());
        };
        page.onResponse(listener);
        dates.selectPreset(DateRangePickerComponent.PRESET_7_DAYS);
        String range = dates.getTriggerText();
        String start = queryValue("startDate");
        String end = queryValue("endDate");
        assertThat(start).isNotBlank();
        assertThat(end).isNotBlank();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(firstResource())).hasCount(1);
        history.select(EQUIPMENT);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.equipmentRow(unit.getName())).hasCount(1);
        try {
            page.waitForCondition(() -> historyResponses.stream().anyMatch(url -> matchesPeriod(url,
                    "/statistics/resource-operation-history", "from", "to", start, end))
                    && historyResponses.stream().anyMatch(url -> matchesPeriod(url,
                    "/equipment/history", "fromDate", "toDate", start, end)));
            Allure.addAttachment("History requests for selected period", String.join("\n", historyResponses));
        } finally {
            page.offResponse(listener);
        }
        assertThat(dates.getTriggerText()).isEqualTo(range);
        assertThat(queryValue("startDate")).isEqualTo(start);
        assertThat(queryValue("endDate")).isEqualTo(end);
        history.select(RESOURCES);
        assertThat(dates.getTriggerText()).isEqualTo(range);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceRow(firstResource())).hasCount(1);
        history.attachScreenshot("TC-HIST-TABS-UI-006 — період після перемикання");
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-007")
    @Story("Порожня історія має окремий стан у кожному табі")
    @Description("Власна локація без операцій, окремий empty state в кожній панелі.")
    public void emptyLocationHasIndependentEmptyPanels() {
        OperationHistoryTabsPage history = openWithTabs("TC-HIST-TABS-UI-007");
        storage = storages.createUniqueStorage("history-tabs-empty-");
        injectWorkspaceView(UserRole.ADMIN, storage.getId());
        history.open();
        selected(history, RESOURCES, EQUIPMENT);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.emptyMessage()).isVisible();
        history.select(EQUIPMENT);
        selected(history, EQUIPMENT, RESOURCES);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.emptyMessage()).isVisible();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.resourceTable()).hasCount(0);
        history.select(RESOURCES);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.emptyMessage()).isVisible();
        history.attachScreenshot("TC-HIST-TABS-UI-007 — порожні таби");
    }

    @Test
    @TestCaseId("TC-HIST-TABS-UI-008")
    @Story("Клавіатурне перемикання та ARIA-зв'язки")
    @Description("ArrowRight/ArrowLeft + Enter, focus, aria-selected, aria-controls. ARIA Tabs — UX-припущення; відсутні таби є FAIL.")
    public void keyboardNavigationSelectsAssociatedPanel() {
        OperationHistoryTabsPage history = openWithTabs("TC-HIST-TABS-UI-008");
        history.tab(RESOURCES).focus();
        history.tab(RESOURCES).press("ArrowRight");
        // Supports both automatic and manual activation tab patterns.
        history.tab(EQUIPMENT).press("Enter");
        selected(history, EQUIPMENT, RESOURCES);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.tab(EQUIPMENT)).isFocused();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.activePanel())
                .hasAttribute("id", history.tab(EQUIPMENT).getAttribute("aria-controls"));
        history.tab(EQUIPMENT).press("ArrowLeft");
        history.tab(RESOURCES).press("Enter");
        selected(history, RESOURCES, EQUIPMENT);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.tab(RESOURCES)).isFocused();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.activePanel())
                .hasAttribute("id", history.tab(RESOURCES).getAttribute("aria-controls"));
        history.attachScreenshot("TC-HIST-TABS-UI-008 — клавіатура");
    }

    private OperationHistoryTabsPage openWithTabs(String id) {
        OperationHistoryTabsPage history = new OperationHistoryTabsPage(page).open();
        history.attachScreenshot(id + " — сторінка перед перевіркою табів");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.tab(RESOURCES)).isVisible();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.tab(EQUIPMENT)).isVisible();
        return history;
    }

    private void selected(OperationHistoryTabsPage history, String active, String inactive) {
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.tab(active)).hasAttribute("aria-selected", "true");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.tab(inactive)).hasAttribute("aria-selected", "false");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.activePanel()).hasCount(1);
    }

    private OperationHistoryTabsPage openSeeded(String id) {
        OperationHistoryTabsPage history = openWithTabs(id);
        storage = storages.createUniqueStorage("history-tabs-");
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        long supplierId = RelocationStockSeeder.resolveSupplierStorageId();
        var today = BusinessCalendar.today();
        for (String prefix : List.of("hist-tabs-alpha-", "hist-tabs-beta-")) {
            ResourceResponse resource = resources.createUniqueResource(prefix);
            createdResources.add(resource);
            var response = apiExecutor.executeRelocationReceive(RelocationDataFactory.buildReceiveRequest(
                    supplierId, storage.getId(), resource.getId(), 3.0,
                    RelocationDataFactory.uniqueBatchNumber()).toBuilder().date(today).build(), UserRole.ADMIN);
            assertThat(response.statusCode()).isBetween(200, 299);
            receivedRelocations.add(response.as(RelocationResponse.class).getId());
        }
        equipment.prepareCategoryContext();
        unit = equipment.createEquipmentOnStorage(UserRole.ADMIN, storage.getId(),
                testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID));
        equipmentReceiveId = equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, storage.getId(), unit.getId());
        assertThat(equipmentReceiveId).as("Отримання обладнання має бути відоме для cleanup").isNotNull();
        injectWorkspaceView(UserRole.ADMIN, storage.getId());
        history.open();
        return history;
    }

    private String firstResource() { return createdResources.getFirst().getName(); }
    private String secondResource() { return createdResources.get(1).getName(); }
    private String queryValue(String key) {
        return (String) page.evaluate("key => new URL(location.href).searchParams.get(key)", key);
    }

    private boolean matchesPeriod(String url, String path, String fromKey, String toKey, String start, String end) {
        if (!url.contains(path)) return false;
        java.util.Map<String, String> params = new java.util.HashMap<>();
        for (String entry : java.net.URI.create(url).getRawQuery().split("&")) {
            String[] pair = entry.split("=", 2);
            if (pair.length == 2) params.put(pair[0], java.net.URLDecoder.decode(pair[1], java.nio.charset.StandardCharsets.UTF_8));
        }
        return start.equals(params.get(fromKey)) && end.equals(params.get(toKey));
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupTabsData() {
        List<String> errors = new ArrayList<>();
        if (unit != null && equipmentReceiveId == null && storage != null) {
            try { equipmentReceiveId = equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, storage.getId(), unit.getId()); }
            catch (RuntimeException e) { errors.add("equipment lookup: " + e.getMessage()); }
        }
        if (equipmentReceiveId != null) {
            try { equipment.deleteRelocation(UserRole.ADMIN, equipmentReceiveId, storage.getId()); }
            catch (RuntimeException e) { errors.add("equipment receive: " + e.getMessage()); }
        }
        for (Long relocationId : receivedRelocations) {
            try { relocations.deleteRelocation(UserRole.ADMIN, relocationId, storage.getId()); }
            catch (RuntimeException e) { errors.add("resource receive " + relocationId + ": " + e.getMessage()); }
        }
        for (ResourceResponse resource : createdResources) {
            try { new InventoryFixture(testContext, apiExecutor).removeResourceFromStorage(storage.getId(), resource.getId(), UserRole.ADMIN); }
            catch (RuntimeException | AssertionError e) { errors.add("inventory row " + resource.getId() + ": " + e.getMessage()); }
            try {
                assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isBetween(200, 299);
                assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
            }
            catch (RuntimeException | AssertionError e) { errors.add("resource " + resource.getId() + ": " + e.getMessage()); }
        }
        try {
            if (storages != null) storages.deactivateTrackedStorages(UserRole.ADMIN);
            if (storage != null) assertThat(storages.getById(UserRole.ADMIN, storage.getId()).getActive()).isFalse();
        }
        catch (RuntimeException | AssertionError e) { errors.add("storage: " + e.getMessage()); }
        Allure.addAttachment("History tabs cleanup", errors.isEmpty() ? "No pending artifacts" : String.join("\n", errors));
        receivedRelocations.clear();
        createdResources.clear();
        storage = null;
        unit = null;
        equipmentReceiveId = null;
        assertThat(errors).as("Cleanup усіх створених даних").isEmpty();
    }
}
