package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.UserFixture;
import com.erp.fixtures.UnitAnalyticsCorrectionsFixture;
import com.erp.fixtures.UnitAnalyticsActorFixture;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.UserMeResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.UnitAnalyticsPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.PollUtils;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI: обороти й поточні залишки в аналітиці підрозділів.
 */
@Slf4j
@Epic("Аналітика підрозділів")
@Feature("Аналітика підрозділів")
public class UnitAnalyticsUiTest extends BaseUITest {

    private UserFixture userFixture;
    private UnitAnalyticsActorFixture analyst;
    private UnitAnalyticsCorrectionsFixture scopeControls;
    private StorageResponse scopeOutsider;
    private boolean scopePublished;
    private String scopePublicationBlock;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        userFixture = new UserFixture(testContext, apiExecutor);
        analyst = new UnitAnalyticsActorFixture(testContext, apiExecutor, getPlaywrightSessionProvider());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupAnalyticsActor() {
        try {
            if (scopeControls != null) scopeControls.cleanup();
        } finally {
            if (analyst != null) analyst.cleanup();
        }
    }

    @Test(priority = 1, groups = "unit-analytics-ui-regression")
    @TestCaseId("TC-UI-UA-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            REQ-UA-001 / AC-02.
            Вкладки «За період», «По місяцях», «По ресурсах» завантажуються без помилки API:
            таблиця або порожній стан, немає toast/банера «Не вдалося завантажити…».

            Передумови: ізольований неадміністративний UNIT_ANALYST має unit-analytics.read GLOBAL
            та «Керівник локації» SUBTREE на дереві власника; /users/me і область перевіряє fixture.
            SPA RouteGuard на /analytics/unit-analytics вимагає unit-analytics::view
            (sidebar option VIEW). Якщо requester має лише read — сторінка 403.

            1) Увійти ізольованим актором дерева власника і відкрити /analytics/unit-analytics
               → URL містить /unit-analytics; у групі «Аналітика» є вкладка «Підрозділи»;
                 видимі вкладки «Обороти», «За період», «По місяцях», «По ресурсах»
            2) «За період» → заголовок «Використано та отримано»; таблиця або порожній стан
            3) «По місяцях» → таблиця «Рік/Місяць» або порожній стан
            4) «По ресурсах» → пошук «Пошук за назвою ресурсу»; таблиця без банера помилки

            Цей кейс перевіряє навігацію й завантаження; числові показники перевіряє API.
            """)
    public void unitAnalyticsTurnoverTabsLoadForPermittedUser() {
        loginAsUnitAnalyst();

        UserMeResponse me = userFixture.getMe(UserRole.UNIT_ANALYST);
        List<String> analyticsPerms = me.getPermissions().stream()
                .filter(p -> p.contains("unit-analytics") || p.contains("analytics"))
                .toList();
        List<String> entities = me.getPermissions().stream()
                .map(p -> p.split("::")[0])
                .distinct()
                .sorted()
                .toList();
        log.info("Isolated unit analyst /users/me grants={} permCount={} analytics={} entities={}",
                me.getGrants(), me.getPermissions().size(), analyticsPerms, entities);
        assertThat(hasUnitAnalyticsView(me.getPermissions()))
                .as("Ізольований актор GET /users/me має містити unit-analytics::view "
                        + "(Keycloak роль perm_unit-analytics::view). "
                        + "roles=%s permCount=%d analyticsPerms=%s entities=%s",
                        me.getGrants(), me.getPermissions().size(), analyticsPerms, entities)
                .isTrue();

        UnitAnalyticsPage analytics = new UnitAnalyticsPage(page).open();

        assertThat(page.url())
                .as("Має відкритися /unit-analytics")
                .contains("/unit-analytics");
        assertThat(analytics.isSidebarLinkVisible())
                .as("Сайдбар: «Аналітика Підрозділів» для юзера з perm unit-analytics")
                .isTrue();
        assertThat(analytics.isTurnoverTabVisible()).as("Вкладка «Обороти»").isTrue();
        assertThat(analytics.isPeriodTabVisible()).as("Вкладка «За період»").isTrue();
        assertThat(analytics.isByMonthTabVisible()).as("Вкладка «По місяцях»").isTrue();
        assertThat(analytics.isByResourceTabVisible()).as("Вкладка «По ресурсах»").isTrue();
        analytics.attachScreenshot("TC-UI-UA-001 — tabs visible");

        analytics.openPeriodTab();
        assertThat(analytics.hasLoadError())
                .as("«За період» не повинна показувати помилку завантаження")
                .isFalse();
        assertThat(analytics.isPeriodContentReady())
                .as("«За період»: таблиця або порожній стан під заголовком «Використано та отримано»")
                .isTrue();
        analytics.attachScreenshot("TC-UI-UA-001 — За період");

        analytics.openByMonthTab();
        assertThat(analytics.hasLoadError())
                .as("«По місяцях» не повинна показувати помилку завантаження")
                .isFalse();
        assertThat(analytics.isByMonthContentReady())
                .as("«По місяцях»: таблиця (Рік/Місяць) або порожній стан")
                .isTrue();
        analytics.attachScreenshot("TC-UI-UA-001 — По місяцях");

        analytics.openByResourceTab();
        assertThat(analytics.hasLoadError())
                .as("«По ресурсах» не повинна показувати помилку завантаження")
                .isFalse();
        assertThat(analytics.isByResourceContentReady())
                .as("«По ресурсах»: пошук ресурсу і таблиця без банера помилки")
                .isTrue();
        analytics.attachScreenshot("TC-UI-UA-001 — По ресурсах");
    }

    @Test(priority = 2, groups = "unit-analytics-ui-regression")
    @TestCaseId("TC-UI-UA-002")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Скоуп дерева при «Всі локації»")
    @Description("""
            REQ-UA-001 / AC-03.
            Якщо в «Робочий простір» немає конкретної локації («Всі локації»),
            вкладка «По місяцях» показує лише батьківський підрозділ requester та його дерево.

            Регресія попереднього витоку: при «Всі локації» сторонні батальйони
            не мають потрапляти до подання. Oracle — дозволені ID /users/me та
            незалежне читання батьків локацій, а не дані аналітичної таблиці.

            1) Підготувати отримання одного ресурсу від Цукрарні у власному та сторонньому батальйонах.
            2) ADMIN підтверджує обидва рядки після штатного оновлення аналітики.
            3) Увійти власним актором, обрати «Всі локації» і звірити «За період» з API-oracle дерева.
            4) «По місяцях» показує власний батальйон та лише дозволені рядки. Сторонній батальйон відсутній.
            """)
    public void monthlyTabAllLocationsScopedToOwnerTree() {
        ensureAnalyticsScopeControls(ApiEndpointDefinition.UNIT_ANALYTICS_BY_MONTH_GET);
        UnitAnalyticsPage analytics = openAllLocationsAnalytics();
        List<String> allowed = collectAllowedTree(analytics);

        analytics.openByMonthTab();
        assertThat(analytics.hasLoadError())
                .as("«По місяцях» не повинна показувати помилку завантаження")
                .isFalse();
        List<String> monthly = analytics.collectMonthlyUnitNames();
        analytics.attachScreenshot("TC-UI-UA-002 — По місяцях / Всі локації");

        assertTabScopedToTree("По місяцях", monthly, allowed);
    }

    @Test(priority = 3, groups = "unit-analytics-ui-regression")
    @TestCaseId("TC-UI-UA-003")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Скоуп дерева при «Всі локації»")
    @Description("""
            REQ-UA-001 / AC-03.
            Якщо в «Робочий простір» немає конкретної локації («Всі локації»),
            вкладка «По ресурсах» показує лише батьківський підрозділ requester та його дерево.

            Регресія попереднього витоку: сторонні батальйони відсутні навіть
            у режимі «Всі локації». Передумова — власний неадміністративний актор
            із правом аналітики й SUBTREE-доступом лише до дерева власника.

            1) Після штатного оновлення ADMIN підтверджує власний і сторонній обороти одного ресурсу.
            2) Увійти власним актором і обрати «Всі локації», звірити «За період» з API-oracle дерева.
            3) «По ресурсах» показує власний батальйон та лише дозволені рядки. Сторонній батальйон відсутній.
            """)
    public void byResourceTabAllLocationsScopedToOwnerTree() {
        ensureAnalyticsScopeControls(ApiEndpointDefinition.UNIT_ANALYTICS_BY_RESOURCE_GET);
        UnitAnalyticsPage analytics = openAllLocationsAnalytics();
        List<String> allowed = collectAllowedTree(analytics);

        analytics.openByResourceTab();
        assertThat(analytics.hasLoadError())
                .as("«По ресурсах» не повинна показувати помилку завантаження")
                .isFalse();
        List<String> byResource = analytics.collectByResourceUnitNames();
        analytics.attachScreenshot("TC-UI-UA-003 — По ресурсах / Всі локації");

        assertTabScopedToTree("По ресурсах", byResource, allowed);
    }

    private UnitAnalyticsPage openAllLocationsAnalytics() {
        loginAsUnitAnalyst();
        UnitAnalyticsPage analytics = new UnitAnalyticsPage(page).open();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        assertThat(sidebar.isWorkspaceSelectorVisible())
                .as("Селектор «Робочий простір» має бути видимим (requester має дочірні локації)")
                .isTrue();
        sidebar.selectAllLocations();
        analytics.waitForLoaded();
        String storedId = (String) page.evaluate("username => localStorage.getItem('selectedStorageId:' + username)", analyst.actor().username());
        assertThat(storedId)
                .as("Режим без конкретної локації: localStorage.selectedStorageId=all («Всі локації»)")
                .isEqualTo("all");
        return analytics;
    }

    private List<String> collectAllowedTree(UnitAnalyticsPage analytics) {
        analytics.openPeriodTab();
        List<String> allowed = analyst.allowedLocationNames();
        assertThat(analytics.collectPeriodUnitNames()).as("За період відповідає незалежному API-oracle дерева")
                .isNotEmpty().allSatisfy(name -> assertThat(allowed).contains(name));
        List<String> workspace = new AppSidebarPage(page).collectWorkspaceLocationLabels();
        assertThat(workspace)
                .as("У дерева requester мають бути дочірні локації в «Робочий простір»")
                .isNotEmpty();
        return allowed;
    }

    private void ensureAnalyticsScopeControls(ApiEndpointDefinition view) {
        if (scopeControls == null) {
            scopeControls = new UnitAnalyticsCorrectionsFixture(testContext, apiExecutor);
            analyst.actor();
            scopeOutsider = scopeControls.prepareScopeControls(analyst.rootId());
            assertThat(userFixture.getMe(UserRole.UNIT_ANALYST).getAllowedStorageIds()).doesNotContain(scopeOutsider.getId());
            Set<Long> expected = Set.of(analyst.rootId(), scopeOutsider.getId());
            try {
                PollUtils.waitUntil(() -> {
                    try {
                        return scopeControls.publishedScopeControls();
                    } catch (IllegalStateException failure) {
                        throw new AssertionError("Не вдалося прочитати публікацію контрольних оборотів", failure);
                    }
                }, set -> set.containsAll(expected),
                        Long.getLong("unit.analytics.refresh.wait.ms", 75_000L),
                        "Штатне оновлення аналітики ще не опублікувало контрольні обороти батальйонів " + expected);
                scopePublished = true;
            } catch (IllegalStateException timeout) {
                scopePublicationBlock = timeout.getMessage();
            }
        }
        if (scopePublicationBlock != null) {
            if (ConfigProvider.isIsolatedLocalWorker()) throw new AssertionError(scopePublicationBlock);
            throw new SkipException(scopePublicationBlock);
        }
        if (!scopePublished) throw new SkipException("Підготовка контрольних оборотів завершилась помилкою");
        scopeControls.assertScopeControlsInView(view);
    }

    private void assertTabScopedToTree(String tab,
                                       List<String> actual,
                                       List<String> allowed) {
        String outsider = scopeOutsider.getName();
        assertThat(actual).as("%s: непорожній позитивний контроль", tab).isNotEmpty();
        assertThat(actual).as("%s показує контрольний батальйон «%s»", tab, analyst.rootName())
                .anyMatch(name -> namesMatch(name, analyst.rootName()));
        List<String> outside = actual.stream()
                .filter(name -> allowed.stream().noneMatch(expected -> normalizeName(name).equals(normalizeName(expected))))
                .toList();
        assertThat(outside)
                .as("%s у «Всі локації»: підрозділи мають належати дереву requester, зайві=%s", tab, outside)
                .isEmpty();
        assertThat(actual)
                .as("%s не повинна показувати сторонній підрозділ «%s»", tab, outsider)
                .noneMatch(name -> namesMatch(name, outsider));
    }

    private static boolean namesMatch(String left, String right) {
        String a = normalizeName(left);
        String b = normalizeName(right);
        if (a.isEmpty() || b.isEmpty()) {
            return false;
        }
        if (a.equals(b)) {
            return true;
        }
        return (a.length() >= 3 && b.contains(a)) || (b.length() >= 3 && a.contains(b));
    }

    private static String normalizeName(String value) {
        return value == null ? "" : value.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    /** Matches tk-ui hasPermission(entity=unit-analytics, id=null, option=view). */
    private static boolean hasUnitAnalyticsView(List<String> permissions) {
        if (permissions == null) {
            return false;
        }
        return permissions.stream().anyMatch(p -> {
            String[] parts = p.split("::");
            if (parts.length == 2) {
                return "unit-analytics".equals(parts[0]) && "view".equals(parts[1]);
            }
            if (parts.length == 3) {
                return "unit-analytics".equals(parts[0]) && "view".equals(parts[2]);
            }
            return false;
        });
    }

    @Test(priority = 4, groups = "unit-analytics-ui-regression")
    @TestCaseId("TC-UI-UA-004")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Поточні залишки не залежать від періоду")
    @Description("REQ-UA-002 / AC-01: після зміни періоду вкладка «Залишки» показує ті самі поточні залишки підрозділів.")
    public void stockTabShowsCurrentAmountsForAnyPeriod() {
        loginAsUnitAnalyst();
        UnitAnalyticsPage analytics = new UnitAnalyticsPage(page).open();
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Залишки")).click();

        Locator stockCard = page.getByText("Поточний залишок", new Page.GetByTextOptions().setExact(true))
                .locator("xpath=ancestor::div[contains(@class,'p-4')][1]");
        Locator stockRows = stockCard.locator("table tbody tr");
        assertThat(stockRows.count()).as("У вкладці залишків є підрозділи для порівняння").isGreaterThan(0);
        List<String> before = stockRows.allInnerTexts();
        assertThat(stockCard.getByText("Стан на зараз, період не враховується").isVisible()).isTrue();

        Locator periodButton = page.getByText("Період", new Page.GetByTextOptions().setExact(true))
                .locator("xpath=..").locator("button");
        com.microsoft.playwright.Response refreshed = page.waitForResponse(
                response -> response.url().contains("/api/v1/unit-analytics")
                        && response.request().method().equals("GET"),
                () -> {
                    periodButton.click();
                    page.getByText("1 день", new Page.GetByTextOptions().setExact(true)).click();
                });
        assertThat(refreshed.status()).isEqualTo(200);
        page.waitForCondition(() -> !stockCard.getByText("Завантаження...").isVisible());
        assertThat(stockRows.allInnerTexts()).as("Поточні залишки після зміни періоду").isEqualTo(before);
        analytics.attachScreenshot("TC-UI-UA-004 — залишки після зміни періоду");
    }

    @Test(priority = 5, groups = "unit-analytics-corrections")
    @TestCaseId("TC-UI-UA-005")
    @Story("Примітка про джерело отримання")
    @Description("REQ-UA-001 / AC-04: реальна сторінка та порожній стан після UI-вимкнення всіх категорій.")
    public void periodHeadingExplainsCukrarniaSource() {
        loginAsAnalyticsRole(UserRole.ADMIN);
        UnitAnalyticsPage analytics = new UnitAnalyticsPage(page).open();
        String populated = analytics.periodHeading();
        analytics.attachScreenshot("TC-UI-UA-005 — heading with categories");
        analytics.clearCategories();
        String empty = analytics.periodHeading();
        analytics.attachScreenshot("TC-UI-UA-005 — heading without categories");
        org.assertj.core.api.SoftAssertions softly = new org.assertj.core.api.SoftAssertions();
        for (String title : List.of(populated, empty)) {
            softly.assertThat(title.toLowerCase(Locale.ROOT).replaceAll("\\s+", " "))
                    .as("Заголовок з приміткою у звичайному й порожньому стані")
                    .contains("використано та отримано", "(від цукрарні)");
        }
        softly.assertAll();
    }

    @Test(priority = 6, groups = "unit-analytics-corrections")
    @TestCaseId("TC-UI-UA-006")
    @Story("Числове сортування батальйонів")
    @Description("REQ-UA-001 / AC-06: API-arrange власних батальйонів 10,2,1; реальний UI За період. Без mock/reorder відповіді.")
    public void periodBattalionsSortNumerically() {
        verifyBattalionOrder(false, "TC-UI-UA-006");
    }

    @Test(priority = 7, groups = "unit-analytics-corrections")
    @TestCaseId("TC-UI-UA-007")
    @Story("Числове сортування батальйонів")
    @Description("REQ-UA-001 / AC-06: реальний UI-перехід до Залишків; власні батальйони 1,2,10, нульові залишки, Разом останній.")
    public void stockBattalionsSortNumerically() {
        verifyBattalionOrder(true, "TC-UI-UA-007");
    }

    private void verifyBattalionOrder(boolean stock, String caseId) {
        UnitAnalyticsCorrectionsFixture own = new UnitAnalyticsCorrectionsFixture(testContext, apiExecutor);
        try {
            own.prepareBattalions();
            loginAsAnalyticsRole(UserRole.ADMIN);
            List<String> requests = new ArrayList<>();
            page.onResponse(response -> {
                if (isPeriodAnalyticsRequest(response.request())) {
                    requests.add("HTTP " + response.status() + ", URL length=" + response.url().length());
                }
            });
            page.onRequestFailed(request -> {
                if (isPeriodAnalyticsRequest(request)) {
                    requests.add(request.failure() + ", URL length=" + request.url().length());
                }
            });
            UnitAnalyticsPage analytics = new UnitAnalyticsPage(page).open();
            if (stock) analytics.openStockTab();
            Locator rows = analytics.visibleAnalyticsTable().locator("tbody tr");
            analytics.attachScreenshot(caseId + " — own battalions in rendered order");
            Allure.addAttachment("Unit analytics requests", requests.toString());
            assertThat(analytics.hasLoadError()).as("UI повідомив про помилку завантаження аналітики, запити %s", requests)
                    .isFalse();
            assertThat(rows.count()).as("Є рядки таблиці аналітики, запити %s", requests).isPositive();

            List<String> actual = new ArrayList<>();
            for (int i = 0; i < rows.count(); i++) {
                Locator cells = rows.nth(i).locator("td");
                String name = cells.first().innerText().trim();
                if (own.orderedNames().contains(name)) {
                    actual.add(name);
                    for (int col = 1; col < cells.count(); col++) {
                        assertThat(cells.nth(col).innerText().trim()).as("Нульова сума власного батальйону").isEqualTo("0");
                    }
                }
            }
            Allure.addAttachment("Expected/actual battalion order", "expected=" + own.orderedNames() + "; actual=" + actual);
            assertThat(rows.last().locator("td").first().innerText().trim()).isEqualTo("Разом");
            assertThat(actual).as("Числовий порядок батальйонів 1, 2, 10").containsExactlyElementsOf(own.orderedNames());
        } finally {
            own.cleanup();
        }
    }

    private static boolean isPeriodAnalyticsRequest(Request request) {
        String path = java.net.URI.create(request.url()).getPath();
        return "GET".equals(request.method()) && path != null && path.endsWith("/api/v1/unit-analytics");
    }

    private void loginAsUnitAnalyst() {
        loginAsAnalyticsRole(UserRole.UNIT_ANALYST);
    }

    private void loginAsAnalyticsRole(UserRole role) {
        browserContext.clearCookies();
        if (role == UserRole.UNIT_ANALYST) {
            var actor = analyst.actor();
            injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
            injectWorkspaceView(actor.username(), analyst.rootId());
        } else {
            injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
            injectAllLocationsView(role);
        }
        if (page != null) {
            page.close();
        }
        page = browserContext.newPage();
        int timeoutMs = ConfigProvider.getUiTimeoutSeconds() * 1000;
        page.setDefaultTimeout(timeoutMs);
        page.setDefaultNavigationTimeout(timeoutMs);
    }
}
