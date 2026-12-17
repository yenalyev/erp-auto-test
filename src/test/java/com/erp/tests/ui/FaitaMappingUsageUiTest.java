package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.FaitaExpenseMappingFixture.Kind;
import com.erp.pages.FaitaExpenseMappingPage;
import com.erp.utils.helpers.AllureScreenshots;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Integration")
@Feature("Словники Файти — ким використано")
@BrowserTimezone(BrowserTimezone.KYIV)
public class FaitaMappingUsageUiTest extends BaseUITest {
    private static final Pattern MAPPING_ROUTE =
            Pattern.compile(".*/api/v1/faita-mapping/(?:ammunition|initiators)(?:[/?].*)?$");
    private static final int USED_ID = 700001;
    private static final int EMPTY_ID = 700002;
    private static final int UNAVAILABLE_ID = 700003;
    private static final String USED = "Тестовий виріб QA-A";
    private static final String EMPTY = "Тестовий виріб QA-B";
    private static final String UNAVAILABLE = "Тестовий виріб QA-C";
    private final ObjectMapper json = new ObjectMapper();

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void authenticateAdmin() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @Test
    @TestCaseId("TC-FMAP-UI-029")
    @Description("У кожній вкладці й режимі перевіряє заголовок попапа, порядок колонок, значення й відсутні поля.")
    public void showsUsagePopoverStructureOnBothTabs() {
        var dictionary = openWithSyntheticData();
        for (Kind kind : Kind.values()) {
            dictionary.tab(kind);
            for (boolean unmapped : List.of(false, true)) {
                String mode = modeLabel(kind, unmapped);
                Allure.step(mode, () -> {
                    dictionary.unmatched(unmapped);
                    var list = openUsage(dictionary, USED, usagePath(kind, unmapped, USED_ID));
                    assertThat(list.getByText("Підрозділи, що використовували",
                            new Locator.GetByTextOptions().setExact(true))).isVisible();
                    assertThat(list.locator("thead th")).hasText(
                            new String[]{"Батальйон", "Підрозділ", "Подій", "Остання"});
                    assertThat(list.locator("tbody td")).hasText(
                            new String[]{"Група QA", "Команда QA-1", "2", "30.11.2026 16:45",
                                    "", "Не вказано", "1", ""});
                    AllureScreenshots.attachPng("Структура попапа — " + mode, list.screenshot());
                    closeUsage(list);
                });
            }
        }
    }

    @Test
    @TestCaseId("TC-FMAP-UI-030")
    public void showsUsageForSelectedRowAndHandlesMissingData() {
        var dictionary = openWithSyntheticData();
        for (Kind kind : Kind.values()) {
            dictionary.tab(kind);
            for (boolean unmapped : List.of(false, true)) {
                String mode = modeLabel(kind, unmapped);
                Allure.step(mode, () -> {
                    dictionary.unmatched(unmapped);
                    var usedList = openUsage(dictionary, USED, usagePath(kind, unmapped, USED_ID));
                    assertThat(usedList.locator("tbody tr")).hasCount(2);
                    closeUsage(usedList);

                    var emptyList = openUsage(dictionary, EMPTY, usagePath(kind, unmapped, EMPTY_ID));
                    assertThat(emptyList.getByText("Немає даних",
                            new Locator.GetByTextOptions().setExact(true))).isVisible();
                    assertThat(emptyList.locator("tbody td")).hasCount(0);
                    AllureScreenshots.attachPng("Порожній список — " + mode, emptyList.screenshot());
                    closeUsage(emptyList);

                    var errorList = openUsage(dictionary, UNAVAILABLE, usagePath(kind, unmapped, UNAVAILABLE_ID));
                    assertThat(errorList.getByText("Не вдалося завантажити",
                            new Locator.GetByTextOptions().setExact(true))).isVisible();
                    assertThat(errorList.locator("tbody td")).hasCount(0);
                    AllureScreenshots.attachPng("Помилка завантаження — " + mode, errorList.screenshot());
                    closeUsage(errorList);
                });
            }
        }
    }

    private FaitaExpenseMappingPage openWithSyntheticData() {
        // Exercise deployed UI with test-only rows and usage. No mapping request reaches ERP.
        page.route(MAPPING_ROUTE, this::handleMapping);
        return new FaitaExpenseMappingPage(page).openFromSidebar();
    }

    private Locator openUsage(FaitaExpenseMappingPage dictionary, String name, String expectedPath) {
        var button = row(dictionary, name).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Підрозділи").setExact(true));
        assertThat(button).isVisible();
        page.waitForResponse(response -> response.request().method().equals("GET")
                && URI.create(response.url()).getPath().endsWith(expectedPath), button::click);
        return page.getByTestId(button.getAttribute("data-testid") + "-list");
    }

    private Locator row(FaitaExpenseMappingPage dictionary, String name) {
        return dictionary.dataRows().filter(new Locator.FilterOptions().setHasText(name));
    }

    private void closeUsage(Locator list) {
        page.keyboard().press("Escape");
        assertThat(list).isHidden();
    }

    private String usagePath(Kind kind, boolean unmapped, int id) {
        return "/api/v1/faita-mapping/" + (kind == Kind.AMMO ? "ammunition" : "initiators")
                + (unmapped ? "/unmapped/" : "/") + id + "/units";
    }

    private String modeLabel(Kind kind, boolean unmapped) {
        return (kind == Kind.AMMO ? "Амуніція" : "Ініціатори")
                + " / " + (unmapped ? "Неспівставлені" : "Співставлені");
    }

    private void handleMapping(Route route) {
        if (!route.request().method().equals("GET")) {
            route.abort();
            return;
        }
        String path = URI.create(route.request().url()).getPath();
        if (path.endsWith("/units")) {
            if (path.endsWith("/" + UNAVAILABLE_ID + "/units")) {
                route.fulfill(new Route.FulfillOptions().setStatus(503).setBody("Service unavailable"));
                return;
            }
            var usage = json.createArrayNode();
            if (path.endsWith("/" + USED_ID + "/units")) {
                usage.addObject().put("structUnitName", "Група QA").put("unitName", "Команда QA-1")
                        .put("usageCount", 2).put("latestDatetime", "2026-11-30T14:45:00Z");
                usage.addObject().putNull("structUnitName").putNull("unitName")
                        .put("usageCount", 1).putNull("latestDatetime");
            }
            fulfill(route, usage.toString());
        } else if (path.endsWith("/amount")) {
            fulfill(route, "{\"amount\":3}");
        } else {
            boolean ammo = path.contains("/ammunition");
            boolean unmapped = path.endsWith("/unmapped");
            var result = json.createObjectNode();
            result.putArray("content").add(dictionaryRow(ammo, unmapped, USED_ID, USED))
                    .add(dictionaryRow(ammo, unmapped, EMPTY_ID, EMPTY))
                    .add(dictionaryRow(ammo, unmapped, UNAVAILABLE_ID, UNAVAILABLE));
            result.putObject("page").put("number", 0).put("size", 20).put("totalElements", 3).put("totalPages", 1);
            fulfill(route, result.toString());
        }
    }

    private ObjectNode dictionaryRow(boolean ammo, boolean unmapped, int id, String name) {
        var row = json.createObjectNode().put("name", name);
        if (unmapped) {
            row.put(ammo ? "ammunitionId" : "initiatorId", id).putNull("latestDatetime");
        } else {
            row.put("id", id).put("multiplier", 1).put("matchByName", false);
            row.putObject("resource").put("id", id).put("name", "Ресурс QA");
            row.putObject(ammo ? "faitaAmmunition" : "faitaInitiator").put("id", id).put("name", name);
        }
        return row;
    }

    private void fulfill(Route route, String body) {
        route.fulfill(new Route.FulfillOptions().setContentType("application/json").setBody(body));
    }
}
