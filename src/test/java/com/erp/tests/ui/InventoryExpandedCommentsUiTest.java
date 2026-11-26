package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.InventoryNameFilterPage;
import com.erp.pages.InventoryProcessesPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;
import java.util.stream.Collectors;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** REQ-INV-COMMENTS: real history rows; pointer stays outside the table throughout assertions. */
@Epic("Inventory")
@Feature("REQ-INV-COMMENTS")
public class InventoryExpandedCommentsUiTest extends ScopedInventoryHistoryUiTestBase {
    private StorageFixture storages;
    private InventoryFixture inventory;
    private StorageResponse storage;
    private final Map<String, InventoryProcessResponse> records = new LinkedHashMap<>();
    private Map<Long, InventoryProcessResponse> baseline;
    private final String marker = "inv-comments-" + UUID.randomUUID().toString().substring(0, 8);
    private final String longText = "Звірка залишків: акумулятори, кабелі та обладнання.\n".repeat(18) + "КІНЕЦЬ";

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        inventory = new InventoryFixture(testContext, apiExecutor);
        storage = storages.createUniqueStorage(marker + "-");
        create("complete", "Коротка причина", "Дозволено звірку", "Фактично перевірено");
        create("long", longText, longText, longText);
        create("empty", "Без коментаря проведення", null, null);
        create("manual", "Ручне закриття", "Дозволено вручну", null);
        create("rejected", "Повторний запит", "Відхилено: звірка вже проведена", null);
        baseline = history();
        org.assertj.core.api.Assertions.assertThat(baseline).hasSize(5);
        prepareHistoryViewer();
    }

    private void create(String key, String requested, String resolution, String completed) {
        String reason = marker + " " + key + "\n" + requested;
        var process = inventory.requestInventory(storage.getId(), UserRole.ADMIN, reason);
        if (key.equals("rejected")) {
            inventory.rejectInventory(storage.getId(), UserRole.ADMIN, resolution);
        } else {
            inventory.approveInventory(storage.getId(), UserRole.ADMIN, resolution);
            if (key.equals("manual")) inventory.closeSession(storage.getId());
            else {
                var body = InventoryDataFactory.seedAmounts(Map.of());
                body.setComment(completed);
                inventory.conductInventory(storage.getId(), UserRole.ADMIN, body);
            }
        }
        var saved = readProcess(process.getId());
        org.assertj.core.api.Assertions.assertThat(saved.getRequestedComment()).isEqualTo(reason);
        org.assertj.core.api.Assertions.assertThat(saved.getResolutionComment()).isEqualTo(resolution);
        org.assertj.core.api.Assertions.assertThat(saved.getCompletedComment()).isEqualTo(completed);
        org.assertj.core.api.Assertions.assertThat(saved.getState()).isEqualTo(key.equals("rejected") ? "REJECTED" : "CLOSED");
        if (key.equals("manual") || key.equals("rejected")) org.assertj.core.api.Assertions.assertThat(saved.getCompletedBy()).isNull();
        else org.assertj.core.api.Assertions.assertThat(saved.getCompletedBy()).isNotBlank();
        records.put(key, saved);
    }

    @AfterMethod(alwaysRun = true)
    public void historyIsReadOnly() {
        if (baseline != null) org.assertj.core.api.Assertions.assertThat(history()).isEqualTo(baseline);
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() {
        if (storage != null) {
            try { inventory.ensureClosed(storage.getId()); }
            finally { org.assertj.core.api.Assertions.assertThat(storages.archiveStorage(UserRole.ADMIN, storage.getId())).isTrue(); }
        }
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-001")
    @Description("Причина запиту, рішення і коментар проведення видимі у відповідних клітинках без hover; автори відповідають API.")
    public void completedCommentsAreVisibleWithoutHover() {
        open();
        expectRecord("complete");
        screenshot("001");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-002")
    @Description("Відхилений запит: причину запиту й відхилення видно без іконок; відсутні чужі дані проведення.")
    public void rejectedReasonIsVisibleWithoutHover() {
        open();
        expectRecord("rejected");
        assertThat(cell("rejected", "Закрито")).containsText("Відхилена");
        screenshot("002");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-003")
    @Description("Ручне закриття: причина й погодження розгорнуті; проведення не приписується адміністратору.")
    public void manualClosureShowsOnlyItsOwnComments() {
        open();
        expectRecord("manual");
        screenshot("003");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-004")
    @Description("Відсутні необов’язкові коментарі не показують null/undefined чи текст сусідніх записів; автор проведення збережений.")
    public void missingOptionalCommentsLeaveNoStaleText() {
        open();
        expectRecord("empty");
        assertThat(cell("empty", "Проведено користувачем")).hasText(records.get("empty").getCompletedBy());
        assertThat(row("empty")).not().containsText("null");
        assertThat(row("empty")).not().containsText("undefined");
        screenshot("004");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-005")
    @Description("Довгі багаторядкові українські коментарі показані повністю у трьох клітинках без line-clamp, обрізання чи tooltip.")
    public void longMultilineCommentsAreFullyExpanded() {
        open();
        expectRecord("long");
        for (String header : List.of("Запит створено", "Закрито", "Проведено користувачем")) {
            String expected = header.equals("Запит створено") ? records.get("long").getRequestedComment() : longText;
            Locator text = cell("long", header).getByText(expected, new Locator.GetByTextOptions().setExact(true));
            assertThat(text).isVisible();
            org.assertj.core.api.Assertions.assertThat(text.evaluate("el => { const s = getComputedStyle(el); return el.scrollHeight <= el.clientHeight + 1 && el.scrollWidth <= el.clientWidth + 1 && (!s.webkitLineClamp || s.webkitLineClamp === 'none') && ['pre-wrap','pre-line','break-spaces'].includes(s.whiteSpace); }"))
                    .as("Full wrapped comment in %s", header).isEqualTo(true);
        }
        screenshot("005");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-006")
    @Description("Після фільтра без збігів, очищення та reload усі коментарі лишаються у своїх записах і колонках без hover.")
    public void filteringAndReloadKeepCommentsWithTheirProcess() {
        open();
        var filter = new InventoryNameFilterPage(page);
        filter.search("missing-" + marker).expectProcesses();
        filter.search("").expectProcesses(ids());
        page.reload();
        new InventoryProcessesPage(page).waitForLoaded().showClosed();
        filter.expectProcesses(ids());
        page.mouse().move(0, 0);
        records.keySet().forEach(this::expectRecord);
        screenshot("006");
    }

    private void open() {
        enterHistoryWorkspace(storage.getId());
        new InventoryProcessesPage(page).open().showClosed();
        new InventoryNameFilterPage(page).expectProcesses(ids());
        page.mouse().move(0, 0);
    }

    private void expectRecord(String key) {
        var p = records.get(key);
        expectText(cell(key, "Запит створено"), p.getRequestedComment());
        assertThat(cell(key, "Запит створено")).containsText(p.getRequestedBy());
        expectText(cell(key, "Закрито"), p.getResolutionComment());
        if (p.getResolutionBy() != null) assertThat(cell(key, "Закрито")).containsText(p.getResolutionBy());
        expectText(cell(key, "Проведено користувачем"), p.getCompletedComment());
        assertThat(cell(key, "Проведено користувачем")).containsText(p.getCompletedBy() == null ? "—" : p.getCompletedBy());
        if (p.getCompletedBy() == null) assertThat(cell(key, "Проведено користувачем")).hasText("—");
        for (var other : records.entrySet()) if (!other.getKey().equals(key))
            assertThat(row(key)).not().containsText(marker + " " + other.getKey());
        assertThat(page.getByRole(AriaRole.TOOLTIP)).hasCount(0);
    }

    private void expectText(Locator cell, String value) {
        if (value != null && !value.isEmpty()) assertThat(cell.getByText(value, new Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    private Locator row(String key) { return page.getByTestId("inventory-process-row-" + records.get(key).getId()); }
    private Locator cell(String key, String header) {
        Locator row = row(key);
        int index = row.locator("xpath=ancestor::table").locator("thead th").allInnerTexts().stream().map(String::trim).toList().indexOf(header);
        if (index < 0) throw new AssertionError("History column missing: " + header);
        return row.locator("td").nth(index);
    }
    private Long[] ids() { return records.values().stream().map(InventoryProcessResponse::getId).toArray(Long[]::new); }
    private Map<Long, InventoryProcessResponse> history() {
        return records.values().stream().map(p -> readProcess(p.getId()))
                .collect(Collectors.toMap(InventoryProcessResponse::getId, p -> p));
    }
    private InventoryProcessResponse readProcess(long id) {
        return inventory.listInventoryProcesses(UserRole.ADMIN, Map.of("parentStorageId", storage.getId(), "size", 100, "page", 0))
                .stream().filter(p -> p.getId() == id).findFirst().orElseThrow(() -> new AssertionError("Missing own process " + id));
    }
    private void screenshot(String id) { new InventoryProcessesPage(page).attachScreenshot("TC-INV-COMMENTS-UI-" + id + " — no hover"); }
}
