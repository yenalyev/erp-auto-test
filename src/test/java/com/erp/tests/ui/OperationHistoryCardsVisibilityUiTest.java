package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.BusinessRole;
import com.erp.enums.LocationProfile;
import com.erp.enums.UserRole;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.EquipmentFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.test_context.ContextKey;
import com.erp.fixtures.LocationProfileFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.OperationHistoryTabsPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI RBAC: summary cards on «Історія операцій» follow effective permissions
 * ({@code defect::view}, {@code production::view}, {@code relocation::view}, {@code inventory::view}).
 * Sidebar links also depend on the selected location's features.
 */
@Slf4j
@Epic("Operation History")
@Feature("Summary cards visibility by role")
public class OperationHistoryCardsVisibilityUiTest extends BaseUITest {

    private static final String NAV_DEFECT = "Брак";
    private static final String NAV_PRODUCTION = "Виробництво";
    private static final String NAV_RELOCATION = "Видати/Отримати";
    private static final String NAV_INVENTORY = "Залишки";

    private static final String CARD_RECEIVED = "Отримано";
    private static final String CARD_ISSUED = "Видано";
    private static final String CARD_PRODUCED = "Вироблено";
    private static final String CARD_USED = "Використано";
    private static final String CARD_EQUIPMENT_PRODUCED = "Виготовлено";
    private static final String CARD_INV_ADDED = "Додано (Інвентаризація)";
    private static final String CARD_INV_REMOVED = "Видалено (Інвентаризація)";
    private static final String CARD_DEFECT_ADDED = "Виявлено брак";
    private static final String CARD_DEFECT_REMOVED = "Списано брак";

    @Test
    @TestCaseId("TC-UI-HIST-CARD-001")
    @Story("Owner sees all permission-gated summary cards")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            динамічний PRIMARY_LOCATION_OWNER має sidebar «Виробництво», «Брак», «Видати/Отримати»,
            «Залишки». На «Історія операцій» (/history) видимі картки:
            «Отримано», «Видано», «Вироблено», «Використано»,
            «Додано (Інвентаризація)», «Видалено (Інвентаризація)»,
            «Виявлено брак», «Списано брак». На вкладці «Обладнання» є картка «Виготовлено».
            non-series-production поза scope — картки виробництва залежать лише від production::view.
            """)
    public void ownerSeesDefectAndProductionCards() {
        assertCardsVisibilityForRole(
                UserRole.PRIMARY_LOCATION_OWNER,
                ConfigProvider.getPrimaryTestLocationId(),
                true,
                true,
                true,
                true);
    }

    @Test
    @TestCaseId("TC-UI-HIST-CARD-002")
    @Story("Battalion location head with crew read sees permitted summary cards")
    @Severity(SeverityLevel.NORMAL)
    @Description("""
            Ізольований керівник дочірньої локації батальйону має додаткову роль
            «Екіпажі: перегляд» на батальйоні. Вкладка «Виробництво» прихована,
            бо дочірня локація не має функції PRODUCE. Роль «Керівник локації» має
            права production::view та defect::view, тому на «Історія операцій» (/history)
            картки виробництва, обладнання, браку, переміщень та інвентаризації видимі.
            non-series-production поза scope.
            """)
    public void crewReaderLocationOwnerSeesPermittedCards() {
        LocationProfileFixture locations = new LocationProfileFixture(testContext, apiExecutor);
        UserFixture users = new UserFixture(testContext, apiExecutor);
        try {
            LocationProfileFixture.LocationSet locationSet = locations.create(
                    LocationProfile.BATTALION_WARENHAUSE_UNIT, 1);
            StorageResponse battalion = locationSet.parent();
            StorageResponse warehouse = locationSet.locations().getFirst();
            UserFixture.BusinessActor actor = users.createBusinessActor(
                    getPlaywrightSessionProvider(), BusinessRole.BUSINESS_UNIT_OWNER, List.of(warehouse));
            new AccessFixture(testContext, apiExecutor).ensureGrants(
                    actor.userId(), List.of(UserFixture.CREW_READ_ROLE_NAME), List.of(),
                    GrantScopeKind.LOCATION, battalion.getId());

            assertCardsVisibilityForUser(actor.username(), actor.password(), warehouse.getId(),
                    true, false, true, true, true);
        } finally {
            users.deactivateTrackedUsers();
            locations.cleanup();
        }
    }

    private void assertCardsVisibilityForRole(
            UserRole role,
            long storageId,
            boolean expectDefectAccess,
            boolean expectProductionAccess,
            boolean expectRelocationAccess,
            boolean expectInventoryAccess) {
        assertCardsVisibilityForUser(role.getUsername(), role.getPassword(), storageId,
                expectDefectAccess, expectProductionAccess, expectProductionAccess, expectRelocationAccess,
                expectInventoryAccess);
    }

    private void assertCardsVisibilityForUser(
            String username,
            String password,
            long storageId,
            boolean expectDefectAccess,
            boolean expectProductionNav,
            boolean expectProductionCards,
            boolean expectRelocationAccess,
            boolean expectInventoryAccess) {
        Allure.parameter("User", username);
        Allure.parameter("storageId", storageId);
        Allure.parameter("expectDefectAccess", expectDefectAccess);
        Allure.parameter("expectProductionNav", expectProductionNav);
        Allure.parameter("expectProductionCards", expectProductionCards);
        Allure.parameter("expectRelocationAccess", expectRelocationAccess);
        Allure.parameter("expectInventoryAccess", expectInventoryAccess);

        // Both tabs hide all summary cards until they have an operation in the selected period.
        ResourceFixture resources = new ResourceFixture(testContext, apiExecutor);
        resources.fetchSharedUnit(3);
        resources.fetchSharedResourceCategory();
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, RelocationStockSeeder.resolveSupplierStorageId());
        RelocationFixture moves = new RelocationFixture(testContext, apiExecutor);
        EquipmentFixture equipment = new EquipmentFixture(testContext, apiExecutor);
        equipment.prepareCategoryContext();
        var resource = resources.createUniqueResource("ui-hist-cards-");
        long resourceId = resource.getId();
        try {
            var receipt = moves.createExternalReceive(UserRole.ADMIN, storageId, resourceId, 1.0,
                    RelocationDataFactory.uniqueBatchNumber());
            try {
                var unit = equipment.createEquipmentOnStorage(UserRole.ADMIN, storageId,
                        testContext.get(ContextKey.EQUIPMENT_CATEGORY_ID));
                Long receiptId = equipment.findEquipmentReceiveRelocationId(UserRole.ADMIN, storageId, unit.getId());
                assertThat(receiptId).as("Отримання майна для історії").isNotNull();
                try {
                    verifyCards(username, password, storageId, resource.getName(), expectDefectAccess, expectProductionNav,
                            expectProductionCards, expectRelocationAccess, expectInventoryAccess);
                } finally {
                    equipment.deleteRelocation(UserRole.ADMIN, receiptId, storageId);
                }
            } finally {
                moves.deleteRelocation(UserRole.ADMIN, receipt.getId(), storageId);
                new InventoryFixture(testContext, apiExecutor).removeResourceFromStorage(storageId, resourceId, UserRole.ADMIN);
            }
        } finally {
            assertThat(resources.deactivate(UserRole.ADMIN, resourceId).statusCode()).isBetween(200, 299);
        }
    }

    private void verifyCards(String username, String password, long storageId, String resourceName,
                             boolean expectDefectAccess,
                             boolean expectProductionNav, boolean expectProductionCards,
                             boolean expectRelocationAccess, boolean expectInventoryAccess) {
        injectUserSession(username, password, storageId);
        page.close();
        page = browserContext.newPage();

        Allure.step("Відкрити «Історія операцій»", () -> new OperationHistoryTabsPage(page).open());

        AppSidebarPage sidebar = new AppSidebarPage(page);

        Allure.step("Перевірити sidebar-вкладки (передумова ролі в Keycloak)", () -> {
            assertNav(sidebar, NAV_PRODUCTION, expectProductionNav, username);
            assertNav(sidebar, NAV_RELOCATION, expectRelocationAccess, username);
            assertNav(sidebar, NAV_INVENTORY, expectInventoryAccess, username);
            assertDefectNav(sidebar, expectDefectAccess, username);
        });

        OperationHistoryTabsPage historyAfterNav = new OperationHistoryTabsPage(page);
        var history = page.waitForResponse(
                response -> "GET".equals(response.request().method())
                        && response.url().contains("/statistics/resource-operation-history"),
                () -> historyAfterNav.open().select(OperationHistoryTabsPage.RESOURCES));
        assertThat(history.status()).as("Історія ресурсів для локації %s", storageId).isEqualTo(200);
        assertThat(history.text().contains(resourceName.trim()))
                .as("Створене надходження відсутнє у відповіді історії локації %s, запит %s", storageId,
                        java.net.URI.create(history.url()).getQuery())
                .isTrue();

        Allure.step("Перевірити видимість summary-карток", () -> {
            assertCard(historyAfterNav, CARD_RECEIVED, expectRelocationAccess);
            assertCard(historyAfterNav, CARD_ISSUED, expectRelocationAccess);
            assertCard(historyAfterNav, CARD_PRODUCED, expectProductionCards);
            assertCard(historyAfterNav, CARD_USED, expectProductionCards);
            assertCard(historyAfterNav, CARD_INV_ADDED, expectInventoryAccess);
            assertCard(historyAfterNav, CARD_INV_REMOVED, expectInventoryAccess);
            assertCard(historyAfterNav, CARD_DEFECT_ADDED, expectDefectAccess);
            assertCard(historyAfterNav, CARD_DEFECT_REMOVED, expectDefectAccess);
        });
        historyAfterNav.attachScreenshot("Історія операцій — ресурсні картки");

        Allure.step("Перевірити підсумок виготовленого обладнання на окремій вкладці", () -> {
            historyAfterNav.select(OperationHistoryTabsPage.EQUIPMENT);
            assertCard(historyAfterNav, CARD_EQUIPMENT_PRODUCED, true);
            historyAfterNav.attachScreenshot("Історія операцій — картка виготовлення обладнання");
        });
    }

    private static void assertNav(AppSidebarPage sidebar, String label, boolean expected, String username) {
        assertThat(sidebar.isNavItemVisible(label))
                .as("Sidebar «%s» для %s", label, username)
                .isEqualTo(expected);
    }

    /** «Брак» is a direct sidebar link in the current navigation. */
    private static void assertDefectNav(AppSidebarPage sidebar, boolean expected, String username) {
        assertThat(sidebar.isNavItemVisible(NAV_DEFECT))
                .as("Sidebar «Брак» для %s", username)
                .isEqualTo(expected);
    }

    private static void assertCard(OperationHistoryTabsPage history, String cardTitle, boolean expected) {
        var card = com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(history.summaryCard(cardTitle));
        if (expected) {
            card.isVisible();
        } else {
            card.hasCount(0);
        }
    }

    private void injectUserSession(String username, String password, long selectedStorageId) {
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(username, password);
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        browserContext.addInitScript(
                "localStorage.setItem('selectedStorageId', '" + selectedStorageId + "');"
                        + "localStorage.setItem('selectedStorageId:" + username
                        + "', '" + selectedStorageId + "');");
    }
}
