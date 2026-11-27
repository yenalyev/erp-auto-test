package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.FaitaExpenseMappingFixture.Kind;
import com.erp.pages.FaitaExpenseMappingPage;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

import static com.erp.api.endpoints.ApiEndpointDefinition.FAITA_MAPPING_AMMO_GET;
import static com.erp.api.endpoints.ApiEndpointDefinition.FAITA_MAPPING_INITIATORS_GET;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Integration")
@Feature("Словники Файти — швидкі опції співставлення")
public class FaitaMappingQuickOptionsUiTest extends BaseUITest {
    private static final long UNMAPPED_ID = 101;
    private static final long MAPPED_SOURCE_ID = 102;
    private static final long ALIAS_ID = 201;
    private static final long ORIGINAL_RESOURCE_ID = 301;
    private static final String ORIGINAL_RESOURCE = "Початковий тестовий ресурс";
    // Playwright applies this pattern in JavaScript, where Java's Pattern.quote syntax is unavailable.
    private static final Pattern MAPPING_ROUTE = Pattern.compile(".*(?:"
            + FAITA_MAPPING_AMMO_GET.getPath() + "|"
            + FAITA_MAPPING_INITIATORS_GET.getPath() + ")(?:[/?].*)?$");
    private final ObjectMapper json = new ObjectMapper();

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void authenticateAdmin() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @Test
    @TestCaseId("TC-FMAP-UI-026")
    public void selectUnknownResource() {
        verifyOption("TC-FMAP-UI-026", "Невідомий ресурс з ЖБД");
    }

    @Test
    @TestCaseId("TC-FMAP-UI-027")
    public void selectUnknownWarhead() {
        verifyOption("TC-FMAP-UI-027", "Невідоме БЧ з ЖБД");
    }

    @Test
    @TestCaseId("TC-FMAP-UI-028")
    public void selectUnknownInitiator() {
        verifyOption("TC-FMAP-UI-028", "Невідомий ініціатор з ЖБД");
    }

    private void verifyOption(String testId, String label) {
        String marker = "ui-faita-quick-" + UUID.randomUUID();
        List<Request> interceptedWrites = new ArrayList<>();
        // Use deployed UI and app config with synthetic mapping rows. No mapping mutations reach the server.
        page.route(MAPPING_ROUTE, route -> handleMapping(route, marker, interceptedWrites));
        var dictionary = new FaitaExpenseMappingPage(page).open();
        long resourceId = configuredResourceId(label);

        for (Kind kind : Kind.values()) {
            dictionary.tab(kind);
            Allure.step(tabName(kind) + " — створення", () -> {
                dictionary.unmatched(true);
                dictionary.openCreate(UNMAPPED_ID, marker + "-new", kind);
                verifySelection(dictionary, kind, false, testId, label, resourceId, interceptedWrites);
                dictionary.openCreate(UNMAPPED_ID, marker + "-new", kind);
                dictionary.cancelCreation();
            });
            Allure.step(tabName(kind) + " — редагування", () -> {
                dictionary.unmatched(false);
                assertThat(dictionary.sourceRow(MAPPED_SOURCE_ID)).containsText(marker + "-mapped");
                dictionary.openEdit(0);
                verifySelection(dictionary, kind, true, testId, label, resourceId, interceptedWrites);
                dictionary.openEdit(0);
                assertThat(resourceField()).hasText(ORIGINAL_RESOURCE);
                dictionary.cancelCreation();
            });
        }
    }

    private void verifySelection(FaitaExpenseMappingPage dictionary, Kind kind, boolean edit, String testId,
                                 String label, long resourceId, List<Request> interceptedWrites) throws Exception {
        Locator dialog = page.getByRole(AriaRole.DIALOG);
        Locator option = dialog.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(label).setExact(true));
        Locator save = dialog.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Зберегти").setExact(true));
        if (edit) {
            assertThat(resourceField()).hasText(ORIGINAL_RESOURCE);
        }
        int writesBefore = interceptedWrites.size();
        String evidencePrefix = testId + " — " + tabName(kind) + " — " + (edit ? "редагування" : "створення");
        dictionary.attachScreenshot(evidencePrefix + " — опції у формі");
        assertThat(option).isVisible();
        option.click();
        assertThat(resourceField()).hasText(label);
        assertThat(save).isEnabled();
        dictionary.attachScreenshot(evidencePrefix + " — вибрано " + label);
        org.assertj.core.api.Assertions.assertThat(interceptedWrites).hasSize(writesBefore);

        Request request = page.waitForRequest(
                candidate -> !candidate.method().equals("GET") && MAPPING_ROUTE.matcher(candidate.url()).matches(),
                save::click);
        var expected = json.createObjectNode().put("resourceId", resourceId);
        if (!edit) {
            expected.put(kind == Kind.AMMO ? "ammunitionId" : "initiatorId", UNMAPPED_ID);
        }
        if (kind == Kind.AMMO) {
            expected.put("multiplier", edit ? 2 : 1).put("matchByName", edit);
        }
        String expectedPath = listEndpoint(kind).getPath() + (edit ? "/" + ALIAS_ID : "");
        org.assertj.core.api.Assertions.assertThat(URI.create(request.url()).getPath()).endsWith(expectedPath);
        org.assertj.core.api.Assertions.assertThat(request.method()).isEqualTo(edit ? "PUT" : "POST");
        // Parse both bodies so equal JSON numbers compare equally for Java int and long inputs.
        org.assertj.core.api.Assertions.assertThat(json.readTree(request.postData()))
                .isEqualTo(json.readTree(expected.toString()));
        assertThat(save).isEnabled(); // The intercepted request must have finished before closing the dialog.
        org.assertj.core.api.Assertions.assertThat(interceptedWrites).hasSize(writesBefore + 1);
        dictionary.cancelCreation();
    }

    private Locator resourceField() {
        return page.getByRole(AriaRole.DIALOG).locator("button[role='combobox']");
    }

    private long configuredResourceId(String label) {
        var response = apiExecutor.execute(ApiEndpointDefinition.APP_CONFIG_GET_ALL, UserRole.ADMIN);
        org.assertj.core.api.Assertions.assertThat(response.statusCode()).as("GET app-config").isEqualTo(200);
        List<Long> matchingIds = new ArrayList<>();
        for (JsonNode entry : response.as(JsonNode.class)) {
            if (!entry.path("name").asText().equals("faita_quick_resources")) {
                continue;
            }
            for (JsonNode option : entry.path("value")) {
                if (option.path("name").asText().equals(label)) {
                    matchingIds.add(option.path("values").path(0).asLong());
                }
            }
        }
        org.assertj.core.api.Assertions.assertThat(matchingIds)
                .as("Налаштований ID швидкої опції «%s»", label)
                .singleElement().satisfies(id -> org.assertj.core.api.Assertions.assertThat(id).isPositive());
        long resourceId = matchingIds.getFirst();
        var resource = apiExecutor.execute(ApiEndpointDefinition.RESOURCE_GET_BY_ID, UserRole.ADMIN, null, resourceId);
        org.assertj.core.api.Assertions.assertThat(resource.statusCode()).as("GET quick option resource").isEqualTo(200);
        org.assertj.core.api.Assertions.assertThat(resource.jsonPath().getString("name")).isEqualTo(label);
        return resourceId;
    }

    private void handleMapping(Route route, String marker, List<Request> interceptedWrites) {
        Request request = route.request();
        if (!request.method().equals("GET")) {
            interceptedWrites.add(request);
            route.abort();
            return;
        }
        String path = URI.create(request.url()).getPath();
        if (path.endsWith("/unmapped/amount")) {
            fulfillJson(route, json.createObjectNode().put("amount", 1));
            return;
        }
        boolean ammo = path.contains(FAITA_MAPPING_AMMO_GET.getPath());
        var row = json.createObjectNode();
        if (path.endsWith("/unmapped")) {
            row.put(ammo ? "ammunitionId" : "initiatorId", UNMAPPED_ID)
                    .put("name", marker + "-new").putNull("latestDatetime");
        } else {
            row.put("id", ALIAS_ID).put("name", marker + "-mapped");
            row.putObject("resource").put("id", ORIGINAL_RESOURCE_ID).put("name", ORIGINAL_RESOURCE);
            row.putObject(ammo ? "faitaAmmunition" : "faitaInitiator")
                    .put("id", MAPPED_SOURCE_ID).put("name", marker + "-mapped");
            if (ammo) {
                row.put("multiplier", 2).put("matchByName", true);
            }
        }
        var result = json.createObjectNode();
        result.putArray("content").add(row);
        result.putObject("page").put("number", 0).put("size", 20).put("totalElements", 1).put("totalPages", 1);
        fulfillJson(route, result);
    }

    private void fulfillJson(Route route, JsonNode result) {
        route.fulfill(new Route.FulfillOptions().setContentType("application/json").setBody(result.toString()));
    }

    private ApiEndpointDefinition listEndpoint(Kind kind) {
        return kind == Kind.AMMO ? FAITA_MAPPING_AMMO_GET : FAITA_MAPPING_INITIATORS_GET;
    }

    private String tabName(Kind kind) {
        return kind == Kind.AMMO ? "Амуніція" : "Ініціатори";
    }
}
