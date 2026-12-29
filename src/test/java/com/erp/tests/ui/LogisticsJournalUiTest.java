package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.models.response.StorageResponse;
import com.erp.pages.LogisticsPage;
import com.erp.pages.RelocationPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;

/** UI behavior of /logistics with mocked journal rows referencing test-owned locations. */
@Epic("Relocation")
@Feature("Logistics journal — filters and export")
public class LogisticsJournalUiTest extends BaseUITest {

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final String PRODUCT = "Тестовий кабель логістики";
    private static final String OTHER_PRODUCT = "Тестовий акумулятор логістики";
    private static final String UNUSED_PRODUCT = "Тестовий виріб без переміщень";
    private static final int PRODUCT_ID = 501;
    private static final int OTHER_PRODUCT_ID = 502;
    private static final int UNUSED_PRODUCT_ID = 503;
    private static final String ACTIVE_AC = "logistics-active-A-C";
    private static final String ACTIVE_AD = "logistics-active-A-D";
    private static final String ACTIVE_BC = "logistics-active-B-C";
    private static final String CANCELLED = "logistics-cancelled-A-C";
    private static final String FINISHED = "logistics-finished-A-C";
    private static final String AUTO_FINISHED = "logistics-auto-finished-B-D";
    private static final String RETURNED = "logistics-returned-B-C";
    private static final String LOST = "logistics-lost-A-C";

    private StorageFixture storages;
    private StorageResponse firstSender;
    private StorageResponse secondSender;
    private StorageResponse firstRecipient;
    private StorageResponse secondRecipient;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        StorageResponse parent = storages.createRootStorage("ui-logistics-root");
        firstSender = storages.createChildStorage(parent.getId(), "ui-logistics-sender-a");
        secondSender = storages.createChildStorage(parent.getId(), "ui-logistics-sender-b");
        firstRecipient = storages.createChildStorage(parent.getId(), "ui-logistics-recipient-a");
        secondRecipient = storages.createChildStorage(parent.getId(), "ui-logistics-recipient-b");
    }

    @AfterClass(alwaysRun = true)
    public void cleanupJournalLocations() {
        if (storages != null) storages.deactivateTrackedStorages(UserRole.ADMIN);
    }

    @Test
    @TestCaseId("TC-LOG-UI-004")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Створений логіст бачить CREATED/CANCELLED у дорозі та завершені й повернені переміщення в історії.")
    public void logistSeesBothGlobalTabs() {
        loginAndMock(UserRole.LOGIST);
        assertTabsAndStates(new LogisticsPage(page).open());
    }

    @Test
    @TestCaseId("TC-LOG-UI-005")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN sees the same two logistics tabs and state split")
    public void adminSeesBothGlobalTabs() {
        loginAndMock(UserRole.ADMIN);
        assertTabsAndStates(new LogisticsPage(page).open());
    }

    @Test
    @TestCaseId("TC-LOG-UI-006")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Створений логіст комбінує відправника й отримувача з тестових локацій через AND. Очищення відновлює всі рядки.")
    public void logistFiltersByBothLocations() {
        loginAndMock(UserRole.LOGIST);
        LogisticsPage journal = new LogisticsPage(page).open();
        Response sender = waitForJournal(() -> journal.selectLocation("Відправник", firstSender.getName()));
        assertThat(query(sender.url())).containsEntry("fromIds", List.of(firstSender.getId().toString()));
        Response receiver = waitForJournal(() -> journal.selectLocation("Отримувач", firstRecipient.getName()));
        assertThat(query(receiver.url()))
                .containsEntry("fromIds", List.of(firstSender.getId().toString()))
                .containsEntry("toIds", List.of(firstRecipient.getId().toString()));
        waitForRow(journal, ACTIVE_AC);
        assertThat(journal.hasRowContaining("LOG-2")).isFalse();
        assertThat(journal.hasRowContaining("LOG-3")).isFalse();

        Response cleared = waitForJournal(journal::clearFilters);
        assertThat(query(cleared.url())).doesNotContainKeys("fromIds", "toIds");
        waitForRow(journal, ACTIVE_BC);
    }

    @Test
    @TestCaseId("TC-LOG-UI-007")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN selects a product found through autocomplete; Reset removes productIds")
    public void adminSearchesAndClearsProductName() {
        loginAndMock(UserRole.ADMIN);
        LogisticsPage journal = new LogisticsPage(page).open();
        Response searched = waitForJournal(() -> journal.selectProduct(PRODUCT));
        assertThat(query(searched.url())).containsEntry("productIds", List.of(String.valueOf(PRODUCT_ID)));
        waitForRow(journal, ACTIVE_AC);
        assertThat(journal.hasRowContaining("LOG-2")).isFalse();

        waitForJournal(journal::clearFilters);
        Response empty = waitForJournal(() -> journal.selectProduct(UNUSED_PRODUCT));
        assertThat(query(empty.url())).containsEntry("productIds", List.of(String.valueOf(UNUSED_PRODUCT_ID)));
        page.getByTestId("logistics-list-empty").waitFor();

        Response cleared = waitForJournal(journal::clearFilters);
        assertThat(query(cleared.url())).doesNotContainKey("productIds");
        waitForRow(journal, ACTIVE_AD);
    }

    @Test
    @TestCaseId("TC-LOG-UI-008")
    @Severity(SeverityLevel.NORMAL)
    @Description("Для створеного логіста вибір стовпців зберігається окремо у двох таблицях.")
    public void logistControlsColumns() {
        loginAndMock(UserRole.LOGIST);
        LogisticsPage journal = new LogisticsPage(page).open();
        assertThat(journal.hasHeader("Примітки")).isTrue();
        journal.setColumnVisible("Примітки", false);
        assertThat(journal.hasHeader("Примітки")).isFalse();

        journal.openHistory();
        assertThat(journal.hasHeader("Примітки")).isTrue();
        assertThat(journal.hasHeader("Отримано")).isFalse();
        journal.setColumnVisible("Отримано", true);
        assertThat(journal.hasHeader("Отримано")).isTrue();

        journal.openActive();
        assertThat(journal.hasHeader("Примітки")).isFalse();
    }

    @Test
    @TestCaseId("TC-LOG-UI-009")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Експорт створеного логіста передає стани поточної вкладки й фільтри за створеними локаціями.")
    public void logistExportsBothTabs() {
        assertExports(UserRole.LOGIST);
    }

    @Test
    @TestCaseId("TC-LOG-UI-010")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN export passes current tab states and location filters")
    public void adminExportsBothTabs() {
        assertExports(UserRole.ADMIN);
    }

    @Test
    @TestCaseId("TC-LOG-UI-011")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN sorting is sent to the backend; column visibility persists after reload")
    public void adminSortsAndPersistsColumns() {
        loginAndMock(UserRole.ADMIN);
        LogisticsPage journal = new LogisticsPage(page).open();
        String firstSort = query(waitForDateSort(journal, null).url()).get("sort").getFirst();
        assertThat(firstSort).isIn("dateTime,ASC", "dateTime,DESC");
        String reverseSort = firstSort.endsWith("ASC") ? "dateTime,DESC" : "dateTime,ASC";
        assertThat(query(waitForDateSort(journal, reverseSort).url()).get("sort")).containsExactly(reverseSort);
        journal.setColumnVisible("Примітки", false);
        page.reload();
        journal.waitForLoaded();
        assertThat(journal.hasHeader("Примітки")).isFalse();
    }

    @Test
    @TestCaseId("TC-LOG-UI-012")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Mocked read-only journal: totals are grouped by unit across all filtered relocations; active and history use their own states")
    public void logisticsTotalsFollowTabsAndFilters() {
        loginAndMock(UserRole.ADMIN);
        Response active = waitForTotals(() -> new LogisticsPage(page).open());
        assertThat(query(active.url()).get("states")).containsExactly("CREATED", "CANCELLED");
        assertTotal("шт", "4");
        assertTotal("кг", "6");

        LogisticsPage journal = new LogisticsPage(page);
        Response filtered = waitForTotals(() -> journal.selectLocation("Від кого", firstSender.getName()));
        assertThat(query(filtered.url()).get("fromIds")).containsExactly(firstSender.getId().toString());
        assertTotal("шт", "1");
        assertTotal("кг", "6");

        Response narrowed = waitForTotals(() -> journal.selectLocation("Кому", firstRecipient.getName()));
        assertThat(query(narrowed.url()))
                .containsEntry("fromIds", List.of(firstSender.getId().toString()))
                .containsEntry("toIds", List.of(firstRecipient.getId().toString()));
        assertTotal("шт", "1");
        assertTotal("кг", "4");

        Response history = waitForTotals(journal::openHistory);
        assertThat(query(history.url()).get("states"))
                .containsExactly("RETURNED", "FINISHED", "AUTO_FINISHED");
        assertThat(query(history.url()).get("fromIds")).containsExactly(firstSender.getId().toString());
        assertThat(query(history.url()).get("toIds")).containsExactly(firstRecipient.getId().toString());
        assertTotal("шт", "5");
        assertThat(page.locator("span[title='кг']").count()).isZero();
        journal.attachScreenshot("TC-LOG-UI-012 — filtered history totals");
    }

    @Test
    @TestCaseId("TC-LOG-UI-013")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Mocked read-only journal: /relocations totals use the active, received and sent tab states and render separate units")
    public void relocationTotalsFollowTabs() {
        loginAndMock(UserRole.ADMIN);
        Response active = waitForTotals(() -> new RelocationPage(page).open());
        assertGlobalTotalsRequest(active, List.of("CREATED", "CANCELLED"));
        assertTotal("шт", "4");
        assertTotal("кг", "6");

        RelocationPage journal = new RelocationPage(page);
        Response received = waitForTotals(journal::openReceivedTab);
        var historyStates = List.of("RETURNED", "FINISHED", "AUTO_FINISHED");
        assertGlobalTotalsRequest(received, historyStates);
        assertTotal("шт", "12");
        assertTotal("кг", "6");

        Response sent = waitForTotals(journal::openSentTab);
        assertGlobalTotalsRequest(sent, historyStates);
        assertTotal("шт", "12");
        assertTotal("кг", "6");
        journal.attachScreenshot("TC-LOG-UI-013 — sent totals by unit");
    }

    private void assertGlobalTotalsRequest(Response response, List<String> states) {
        assertThat(response.status()).isEqualTo(200);
        assertThat(query(response.url()))
                .containsEntry("states", states)
                .doesNotContainKeys("fromIds", "toIds", "senderIds", "receiverIds");
    }

    private void assertTabsAndStates(LogisticsPage journal) {
        waitForRow(journal, ACTIVE_AC);
        assertThat(journal.hasRowContaining("LOG-3")).isTrue();
        assertThat(journal.hasRowContaining("LOG-4")).isTrue();
        assertThat(journal.hasRowContaining("LOG-5")).isFalse();
        assertThat(journal.hasRowContaining("LOG-8")).isFalse();
        assertThat(journal.hasHeader("Від")).isTrue();
        assertThat(journal.hasHeader("До")).isTrue();

        journal.openHistory();
        waitForRow(journal, FINISHED);
        assertThat(journal.hasRowContaining("LOG-6")).isTrue();
        assertThat(journal.hasRowContaining("LOG-7")).isTrue();
        assertThat(journal.hasRowContaining("LOG-1")).isFalse();
        assertThat(journal.hasRowContaining("LOG-8")).isFalse();
        assertThat(journal.hasHeader("Статус")).isTrue();
    }

    private void assertExports(UserRole role) {
        AtomicReference<String> exportUrl = new AtomicReference<>();
        loginAndMock(role);
        page.onRequest(request -> {
            if (request.url().contains("/api/v1/relocations/export")) {
                exportUrl.set(request.url());
            }
        });
        LogisticsPage journal = new LogisticsPage(page).open();
        waitForJournal(() -> journal.selectLocation("Відправник", firstSender.getName()));
        waitForJournal(() -> journal.selectLocation("Отримувач", firstRecipient.getName()));

        LogisticsPage.ExportedFile active = journal.export();
        UiDownloadAssertions.assertXlsxSuggestedName(active.filename());
        assertThat(active.sizeBytes()).isGreaterThan(0);
        assertThat(query(exportUrl.get()))
                .containsEntry("states", List.of("CREATED", "CANCELLED"))
                .containsEntry("fromIds", List.of(firstSender.getId().toString()))
                .containsEntry("toIds", List.of(firstRecipient.getId().toString()));

        journal.openHistory();
        LogisticsPage.ExportedFile history = journal.export();
        UiDownloadAssertions.assertXlsxSuggestedName(history.filename());
        assertThat(history.sizeBytes()).isGreaterThan(0);
        assertThat(query(exportUrl.get()))
                .containsEntry("states", List.of("RETURNED", "FINISHED", "AUTO_FINISHED"))
                .containsEntry("fromIds", List.of(firstSender.getId().toString()))
                .containsEntry("toIds", List.of(firstRecipient.getId().toString()));
    }

    private void loginAndMock(UserRole role) {
        page.setViewportSize(2048, 1080);
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        injectAllLocationsView(role);
        page.addInitScript("""
                if (!sessionStorage.getItem('logistics-test-initialized')) {
                    localStorage.setItem('pageSize_logistics-relocations-active', '25');
                    localStorage.setItem('pageSize_logistics-relocations-history', '25');
                    localStorage.removeItem('hiddenColumns_logistics-relocations-active');
                    localStorage.removeItem('hiddenColumns_logistics-relocations-history');
                    localStorage.removeItem('sorting_logistics-relocations-active');
                    localStorage.removeItem('sorting_logistics-relocations-history');
                    localStorage.removeItem('date-range-picker:default-preset:logistics');
                    sessionStorage.setItem('logistics-test-initialized', '1');
                }
                """);
        String locations = json(List.of(storage(firstSender), storage(secondSender),
                storage(firstRecipient), storage(secondRecipient)));
        page.route("**/api/v1/storages/names*", route -> route.fulfill(new Route.FulfillOptions()
                .setContentType("application/json")
                .setBody(locations)));
        page.route("**/api/v1/storages/hierarchy*", route -> route.fulfill(new Route.FulfillOptions()
                .setContentType("application/json")
                .setBody(locations)));
        page.route("**/api/v1/relocations?**", this::fulfillJournal);
        page.route("**/api/v1/relocations/totals?**", this::fulfillTotals);
        page.route("**/api/v1/resources/autocomplete?**", route -> {
            String term = query(route.request().url()).getOrDefault("search", List.of("")).getFirst();
            var products = Map.of(PRODUCT, PRODUCT_ID, OTHER_PRODUCT, OTHER_PRODUCT_ID, UNUSED_PRODUCT, UNUSED_PRODUCT_ID);
            var matches = products.entrySet().stream()
                    .filter(product -> product.getKey().contains(term))
                    .map(product -> Map.of("name", product.getKey(), "id", product.getValue())).toList();
            route.fulfill(new Route.FulfillOptions().setContentType("application/json").setBody(json(matches)));
        });
        page.route("**/api/v1/relocations/export?**", route -> route.fulfill(
                new Route.FulfillOptions()
                        .setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
                        .setBodyBytes(workbookBytes())));
    }

    private void fulfillJournal(Route route) {
        Map<String, List<String>> params = query(route.request().url());
        List<Map<String, Object>> matches = matchingRows(params);
        matches.forEach(row -> row.remove("testProductId"));
        route.fulfill(new Route.FulfillOptions().setContentType("application/json")
                .setBody(json(Map.of("content", matches,
                         "page", Map.of("size", 25, "number", 0, "totalElements", matches.size(),
                                "totalPages", 1)))));
    }

    private void fulfillTotals(Route route) {
        Map<String, List<String>> params = query(route.request().url());
        List<Map<String, Object>> matches = matchingRows(params);
        Map<String, Integer> units = new LinkedHashMap<>();
        for (Map<String, Object> row : matches) {
            @SuppressWarnings("unchecked")
            Map<String, Object> item = ((List<Map<String, Object>>) row.get("items")).getFirst();
            @SuppressWarnings("unchecked")
            Map<String, Object> resource = (Map<String, Object>) item.get("resource");
            @SuppressWarnings("unchecked")
            String unit = (String) ((Map<String, Object>) resource.get("unit")).get("shortName");
            units.merge(unit, ((Number) item.get("amount")).intValue(), Integer::sum);
        }
        List<Map<String, Object>> totals = units.entrySet().stream()
                .map(entry -> Map.<String, Object>of("unit", entry.getKey(), "amount", entry.getValue()))
                .toList();
        route.fulfill(new Route.FulfillOptions().setContentType("application/json")
                .setBody(json(Map.of("units", totals, "equipmentCount", 0))));
    }

    private List<Map<String, Object>> matchingRows(Map<String, List<String>> params) {
        List<Map<String, Object>> matches = new ArrayList<>(sampleRows());
        List<String> states = params.get("states");
        if (states != null) matches.removeIf(row -> !states.contains(row.get("state")));
        List<String> senders = params.getOrDefault("fromIds", params.get("senderIds"));
        if (senders != null) matches.removeIf(row -> !senders.contains(String.valueOf(locationId(row, "sender"))));
        List<String> receivers = params.getOrDefault("toIds", params.get("receiverIds"));
        if (receivers != null) matches.removeIf(row -> !receivers.contains(String.valueOf(locationId(row, "recipient"))));
        List<String> products = params.get("productIds");
        if (products != null) matches.removeIf(row -> !products.contains(row.get("testProductId").toString()));
        return matches;
    }

    private List<Map<String, Object>> sampleRows() {
        String today = LocalDate.now(ZoneId.of("Europe/Kyiv")).toString();
        return List.of(
                row(1, "CREATED", firstSender, firstRecipient, ACTIVE_AC, PRODUCT, today),
                row(2, "CREATED", firstSender, secondRecipient, ACTIVE_AD, OTHER_PRODUCT, today),
                row(3, "CREATED", secondSender, firstRecipient, ACTIVE_BC, PRODUCT, today),
                row(4, "CANCELLED", firstSender, firstRecipient, CANCELLED, PRODUCT, today),
                row(5, "FINISHED", firstSender, firstRecipient, FINISHED, PRODUCT, today),
                row(6, "AUTO_FINISHED", secondSender, secondRecipient, AUTO_FINISHED, OTHER_PRODUCT, today),
                row(7, "RETURNED", secondSender, firstRecipient, RETURNED, PRODUCT, today),
                row(8, "LOST", firstSender, firstRecipient, LOST, PRODUCT, today));
    }

    private static Map<String, Object> row(long id, String state, StorageResponse sender,
                                            StorageResponse recipient, String marker,
                                            String product, String date) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", id);
        row.put("state", state);
        row.put("type", "RESOURCE");
        row.put("description", marker);
        row.put("invoiceNumber", "LOG-" + id);
        row.put("sender", storage(sender));
        row.put("recipient", storage(recipient));
        int productId = PRODUCT.equals(product) ? PRODUCT_ID : OTHER_PRODUCT_ID;
        row.put("items", List.of(Map.of("resource", Map.of("id", productId, "name", product,
                "unit", Map.of("shortName", id % 2 == 0 ? "кг" : "шт")),
                "amount", id, "batches", List.of())));
        row.put("equipmentItems", List.of());
        row.put("date", date + "T12:00:00Z");
        row.put("receivedAt", date + "T13:00:00Z");
        row.put("canGenerateInvoice", false);
        // ReceiptDocumentsButton reads files.length even for a transfer without documents.
        row.put("files", List.of());
        row.put("version", 0);
        row.put("createdAt", date + "T12:00:00Z");
        row.put("updatedAt", date + "T13:00:00Z");
        row.put("isPaidByCash", false);
        row.put("paidAmount", 0);
        row.put("testProductId", productId);
        return row;
    }

    private static Map<String, Object> storage(StorageResponse location) {
        return Map.of("id", location.getId(), "name", location.getName(), "kind", "STORAGE");
    }

    @SuppressWarnings("unchecked")
    private static long locationId(Map<String, Object> row, String side) {
        return ((Number) ((Map<String, Object>) row.get(side)).get("id")).longValue();
    }

    private static byte[] workbookBytes() {
        try (XSSFWorkbook book = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            book.createSheet("Переміщення").createRow(0).createCell(0).setCellValue("Тестовий експорт");
            book.write(out);
            return out.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot create mock Excel export", e);
        }
    }

    private static String json(Object value) {
        try {
            return JSON.writeValueAsString(value);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize logistics fixture", e);
        }
    }

    private static Map<String, List<String>> query(String url) {
        Map<String, List<String>> params = new LinkedHashMap<>();
        String raw = URI.create(url).getRawQuery();
        if (raw == null || raw.isBlank()) return params;
        for (String pair : raw.split("&")) {
            String[] parts = pair.split("=", 2);
            String key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
            String value = parts.length == 2 ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8) : "";
            params.computeIfAbsent(key, ignored -> new ArrayList<>()).add(value);
        }
        return params;
    }

    private Response waitForJournal(Runnable action) {
        return page.waitForResponse(response -> response.url().contains("/api/v1/relocations?")
                && "GET".equals(response.request().method()), action);
    }

    private Response waitForDateSort(LogisticsPage journal, String expectedSort) {
        return page.waitForResponse(response -> {
            if (!URI.create(response.url()).getPath().equals("/api/v1/relocations")
                    || !"GET".equals(response.request().method()) || response.status() != 200) {
                return false;
            }
            return query(response.url()).getOrDefault("sort", List.of()).stream()
                    .anyMatch(sort -> expectedSort == null ? sort.startsWith("dateTime,") : sort.equals(expectedSort));
        }, () -> journal.sortBy("Надіслано"));
    }

    private Response waitForTotals(Runnable action) {
        return page.waitForResponse(response -> response.url().contains("/api/v1/relocations/totals?")
                && "GET".equals(response.request().method()), action);
    }

    private void assertTotal(String unit, String amount) {
        String selector = "span[title='" + unit + "'] > span:first-child";
        page.waitForCondition(() -> page.locator(selector).count() > 0
                        && page.locator(selector).first().innerText().trim().equals(amount),
                new com.microsoft.playwright.Page.WaitForConditionOptions()
                        .setTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000L));
        assertThat(page.locator(selector).first().innerText().trim()).isEqualTo(amount);
    }

    private void waitForRow(LogisticsPage journal, String marker) {
        String invoice = sampleRows().stream().filter(row -> marker.equals(row.get("description")))
                .map(row -> (String) row.get("invoiceNumber")).findFirst().orElseThrow();
        page.waitForCondition(() -> journal.hasRowContaining(invoice),
                new com.microsoft.playwright.Page.WaitForConditionOptions()
                        .setTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000L));
    }
}
