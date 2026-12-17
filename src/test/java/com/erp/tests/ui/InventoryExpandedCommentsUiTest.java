package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.models.response.InventoryEventResponse;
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

import static com.erp.models.response.InventoryEventResponse.Type.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Real journal rows and the full inventory history card. */
@Epic("Inventory")
@Feature("REQ-INV-COMMENTS")
@BrowserTimezone(BrowserTimezone.KYIV)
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
        org.assertj.core.api.Assertions.assertThat(saved.lastEvent(key.equals("rejected") ? REJECTED : OPENED).comment()).isEqualTo(resolution);
        if (key.equals("manual") || key.equals("rejected")) {
            org.assertj.core.api.Assertions.assertThat(saved.getEvents()).noneMatch(event -> event.type() == COMPLETED);
        } else {
            org.assertj.core.api.Assertions.assertThat(saved.lastEvent(COMPLETED).comment()).isEqualTo(completed);
        }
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
            finally {
                org.assertj.core.api.Assertions.assertThat(storages.archiveStorage(UserRole.ADMIN, storage.getId())).isTrue();
                org.assertj.core.api.Assertions.assertThat(storages.getById(UserRole.ADMIN, storage.getId()).getActive()).isFalse();
                Allure.addAttachment("cleanup verified", "Archived location " + storage.getId());
            }
        }
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-001")
    @Description("Клік по рядку відкриває повну історію; автори, час і коментарі відповідають API.")
    public void completedCommentsAreVisibleWithoutHover() {
        open();
        expectRecord("complete");
        screenshot("001");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-002")
    @Description("Відхилений запит: причину запиту й відхилення видно в картці; відсутні чужі дані проведення.")
    public void rejectedReasonIsVisibleWithoutHover() {
        open();
        expectRecord("rejected");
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
        var history = page.getByTestId("inventory-process-row-" + records.get("empty").getId() + "-history");
        assertThat(history).not().containsText("null");
        assertThat(history).not().containsText("undefined");
        screenshot("004");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-005")
    @Description("Довгі багаторядкові українські коментарі показані повністю в картці без обрізання.")
    public void longMultilineCommentsAreFullyExpanded() {
        open();
        var history = openRecord("long");
        for (var event : List.of(REQUESTED, OPENED, COMPLETED)) {
            Locator text = history.locator("[data-type='" + event + "']").getByTestId("inventory-process-details-history-comment");
            assertThat(text).isVisible();
            org.assertj.core.api.Assertions.assertThat(text.evaluate("el => { const s = getComputedStyle(el); return el.scrollHeight <= el.clientHeight + 1 && el.scrollWidth <= el.clientWidth + 1 && (!s.webkitLineClamp || s.webkitLineClamp === 'none') && ['pre-wrap','pre-line','break-spaces'].includes(s.whiteSpace); }"))
                    .as("Full wrapped comment for %s", event).isEqualTo(true);
        }
        screenshot("005");
        page.keyboard().press("Escape");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-006")
    @Description("Після фільтра без збігів, очищення та reload усі коментарі лишаються у картках своїх записів.")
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
        page.setViewportSize(2048, 1080);
        enterHistoryWorkspace(storage.getId());
        new InventoryProcessesPage(page).open().showClosed();
        new InventoryNameFilterPage(page).expectProcesses(ids());
        page.mouse().move(0, 0);
    }

    private void expectRecord(String key) {
        openRecord(key);
        assertThat(page.getByRole(AriaRole.TOOLTIP)).hasCount(0);
        screenshot(key);
        page.keyboard().press("Escape");
        assertThat(page.getByTestId("inventory-process-details-dialog")).hasCount(0);
    }

    private Locator openRecord(String key) {
        var process = records.get(key);
        var header = page.locator("thead").getByText("Історія", new Locator.GetByTextOptions().setExact(true));
        assertThat(header).hasCount(1);
        header.scrollIntoViewIfNeeded();
        assertThat(header).isVisible();
        var history = new InventoryProcessesPage(page).openHistory(process.getId());
        var dialog = page.getByTestId("inventory-process-details-dialog");
        assertThat(dialog.getByRole(AriaRole.HEADING).first()).containsText("№" + process.getId());
        var uiEvents = history.getByTestId("inventory-process-details-history-event");
        assertThat(uiEvents).hasCount(process.getEvents().size());
        int index = 0;
        for (InventoryEventResponse event : process.getEvents()) {
            var uiEvent = uiEvents.nth(index++);
            assertThat(uiEvent).hasAttribute("data-type", event.type().name());
            assertThat(uiEvent).containsText(event.createdBy());
            String time = java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
                    .withZone(java.time.ZoneId.of("Europe/Kyiv")).format(event.createdAt());
            assertThat(uiEvent).containsText(time);
            var comment = uiEvent.getByTestId("inventory-process-details-history-comment");
            if (event.comment() == null) assertThat(comment).hasCount(0);
            else assertThat(comment).hasText(event.comment());
        }
        for (var other : records.keySet()) {
            if (!other.equals(key)) assertThat(history).not().containsText(marker + " " + other);
        }
        return history;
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
