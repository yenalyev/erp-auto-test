package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.EquipmentCommentFixture;
import com.erp.models.response.EquipmentResponse;
import com.erp.models.response.EquipmentHistoryResponse;
import com.erp.pages.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;
import java.net.URI;
import java.util.*;
import java.util.regex.Pattern;
import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Equipment") @Feature("REQ-EQU-COMMENT")
public class EquipmentCommentUiTest extends BaseUITest {
    private EquipmentCommentFixture fixture;
    @BeforeMethod(alwaysRun = true)
    public void prepareComments(java.lang.reflect.Method test) {
        fixture = new EquipmentCommentFixture(testContext, apiExecutor); fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        // Start in the receiving workspace so the journal does not carry sender filters over.
        injectWorkspaceView(UserRole.ADMIN, test.getName().equals("receiveOffersOptionalComment")
                ? fixture.target : fixture.source);
    }
    @AfterMethod(alwaysRun = true)
    public void cleanupComments() { if (fixture != null) fixture.cleanup(); }

    @Test @TestCaseId("TC-EQC-UI-001")
    @Description("Real UI Списати opens a reason form with placeholder Вкажіть причину, explicitly accepted on 2026-10-29; cancel and empty/whitespace submit leave item/history unchanged.")
    public void writeOffRequiresReasonAndCanBeCancelled() {
        var item = fixture.create("required"); var before = fixture.history(item.getId());
        open(item); button("Списати").click();
        attachScreenshot("TC-EQC-UI-001 — причина списання після дії");
        Locator reason = page.getByTestId("equipment-status-comment");
        assertThat(reason).isVisible();
        var softly = new SoftAssertions();
        softly.assertThat(reason.getAttribute("placeholder")).isEqualTo("Вкажіть причину");
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        Locator form = reason.locator("xpath=ancestor::*[@role='dialog'][1]");
        Locator submit = form.getByTestId("equipment-status-confirm");
        if (submit.isEnabled()) submit.click();
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        reason.fill("   "); if (submit.isEnabled()) submit.click();
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        form.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
        assertThat(fixture.history(item.getId())).usingRecursiveComparison().isEqualTo(before);
        softly.assertAll();
    }

    @Test @TestCaseId("TC-EQC-UI-002")
    @Description("Enter Unicode reason via real UI; submit; GET and reopen unit history show exact saved text, sibling unchanged.")
    public void writeOffReasonSurvivesReload() {
        var item = fixture.create("persist"); var sibling = fixture.create("control");
        var before = fixture.history(sibling.getId()); String text = fixture.marker + " Причина: несправність №5 ✓";
        open(item); button("Списати").click();
        attachScreenshot("TC-EQC-UI-002 — форма списання");
        Locator reason = page.getByTestId("equipment-status-comment");
        assertThat(reason).isVisible(); reason.fill(text);
        Locator form = reason.locator("xpath=ancestor::*[@role='dialog'][1]");
        var response = page.waitForResponse(r -> r.url().endsWith("/" + item.getId() + "/status") && r.request().method().equals("PUT"),
                () -> form.getByTestId("equipment-status-confirm").click());
        assertThat(response.status()).isEqualTo(200);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.RETIRED);
        assertThat(fixture.history(item.getId())).anySatisfy(h -> assertThat(h.getComment()).isEqualTo(text));
        page.reload();
        new EquipmentDetailDialog(page).waitForOpen();
        assertThat(page.getByRole(AriaRole.DIALOG).getByText(text, new Locator.GetByTextOptions().setExact(true))).isVisible();
        attachScreenshot("TC-EQC-UI-002 — збережена причина після reload");
        assertThat(fixture.item(sibling.getId())).usingRecursiveComparison().isEqualTo(sibling);
        assertThat(fixture.history(sibling.getId())).usingRecursiveComparison().isEqualTo(before);
    }

    @DataProvider public Object[][] statusActions() {
        return new Object[][] {{"У ремонт", EquipmentStatus.AVAILABLE}, {"Повернути з ремонту", EquipmentStatus.IN_REPAIR},
                {"Зняти зі списання", EquipmentStatus.RETIRED}};
    }
    @Test(dataProvider = "statusActions") @TestCaseId("TC-EQC-UI-003")
    @Description("Repair, restore and undo write-off expose an optional editable comment through real UI; cancel preserves snapshot.")
    public void otherStatusActionsOfferOptionalComment(String action, EquipmentStatus initial) {
        var item = fixture.create("status");
        if (initial != EquipmentStatus.AVAILABLE) assertThat(fixture.status(item.getId(), initial, "setup reason").statusCode()).isEqualTo(200);
        var before = fixture.history(item.getId());
        var list = new EquipmentListPage(page).openForStorage(fixture.source);
        if (initial == EquipmentStatus.RETIRED) list.includeStatus("Списано");
        list.openUnitDialog(item.getName());
        button(action).click(); attachScreenshot("TC-EQC-UI-003 — " + action);
        Locator input = page.getByRole(AriaRole.DIALOG).locator("textarea").last();
        assertThat(input).isVisible();
        assertThat(input).not().hasAttribute("required", "");
        input.fill(fixture.marker + " optional comment");
        Locator form = input.locator("xpath=ancestor::*[@role='dialog'][1]");
        form.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(initial);
        assertThat(fixture.history(item.getId())).usingRecursiveComparison().isEqualTo(before);
        for (String text : List.of("", fixture.marker + " Коментар зміни статусу ✓")) {
            var next = fixture.create(text.isEmpty() ? "status-submit-blank" : "status-submit-comment");
            if (initial != EquipmentStatus.AVAILABLE)
                assertThat(fixture.status(next.getId(), initial, "setup reason").statusCode()).isEqualTo(200);
            var snapshot = fixture.history(next.getId());
            var nextList = new EquipmentListPage(page).openForStorage(fixture.source);
            if (initial == EquipmentStatus.RETIRED) nextList.includeStatus("Списано");
            nextList.openUnitDialog(next.getName()); button(action).click();
            page.getByTestId("equipment-status-comment").fill(text);
            var response = page.waitForResponse(r -> r.url().endsWith("/" + next.getId() + "/status") && r.request().method().equals("PUT"),
                    () -> page.getByTestId("equipment-status-confirm").click());
            assertThat(response.status()).isEqualTo(200);
            assertThat(fixture.item(next.getId()).getStatus()).isEqualTo(
                    initial == EquipmentStatus.AVAILABLE ? EquipmentStatus.IN_REPAIR : EquipmentStatus.AVAILABLE);
            if (!text.isEmpty()) assertThat(fixture.history(next.getId()).stream()
                    .filter(h -> snapshot.stream().noneMatch(old -> Objects.equals(old.getDateTime(), h.getDateTime())
                            && Objects.equals(old.getOperation(), h.getOperation()))).toList())
                    .anySatisfy(h -> assertThat(h.getComment()).isEqualTo(text));
            attachScreenshot("TC-EQC-UI-003 — " + action + (text.isEmpty() ? " без коментаря" : " з коментарем"));
        }
    }

    @Test @TestCaseId("TC-EQC-UI-004")
    @Description("Real assignment/return forms contain optional note; return accepts entered text; repeat GET confirms operation history.")
    public void assignmentAndReturnExposeOptionalComments() {
        var item = fixture.create("assignment");
        var dialog = open(item);
        button("Закріпити за користувачем").click();
        Locator note = page.getByPlaceholder("Примітка (необовʼязково)", new Page.GetByPlaceholderOptions().setExact(true));
        assertThat(note).isVisible(); note.fill("" );
        attachScreenshot("TC-EQC-UI-004 — опціональний коментар закріплення");
        page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
        dialog.assignTo(fixture.employeeName);
        String text = fixture.marker + " Стан при поверненні ✓";
        // Let Playwright wait for the modal animation/actionability rather than forcing a click.
        page.getByTestId("equipment-detail-return").click();
        Locator returnDialog = page.getByRole(AriaRole.DIALOG).filter(new Locator.FilterOptions().setHas(
                page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Повернути майно").setExact(true))));
        returnDialog.locator("textarea").fill(text);
        var returned = page.waitForResponse(r -> r.url().contains("/assignments/return") && r.request().method().equals("PUT"),
                () -> returnDialog.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Повернути").setExact(true)).click());
        assertThat(returned.status()).isEqualTo(200);
        attachScreenshot("TC-EQC-UI-004 — повернення обладнання");
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        assertThat(fixture.history(item.getId())).anySatisfy(h -> {
            assertThat(h.getOperation()).isEqualTo("RETURNED"); assertThat(h.getComment()).isEqualTo(text);
        });
    }

    @Test @TestCaseId("TC-EQC-UI-005")
    @Description("Equipment initial receipt UI offers an optional receipt note; cancel preserves a control; UI submit with and without a note, then read the saved receipt and ADDED event.")
    public void receiptOffersOptionalComment() {
        var control = fixture.create("control");
        var before = fixture.history(control.getId());
        new EquipmentCreatePage(page).openForStorage(fixture.source).ensureSupplier(fixture.supplierName);
        attachScreenshot("TC-EQC-UI-005 — форма надходження");
        Locator comment = page.getByTestId("equipment-create-receipt-note");
        assertThat(comment).isVisible();
        comment.fill(fixture.marker + " Отримано без пошкоджень");
        attachScreenshot("TC-EQC-UI-005 — коментар надходження");
        page.getByTestId("equipment-create-back").click();
        assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        assertThat(fixture.history(control.getId())).usingRecursiveComparison().isEqualTo(before);
        for (String text : List.of("", fixture.marker + " Отримано без пошкоджень")) {
            String name = fixture.marker + " ui-receipt-" + UUID.randomUUID();
            var create = new EquipmentCreatePage(page).openForStorage(fixture.source)
                    .ensureSupplier(fixture.supplierName).fillItem(0, name, fixture.marker).selectProvider(0, "МОУ");
            comment.fill(text);
            attachScreenshot("TC-EQC-UI-005 — надходження перед збереженням");
            var response = page.waitForResponse(r -> URI.create(r.url()).getPath().endsWith("/api/v1/equipment/receipts")
                            && r.request().method().equals("POST"),
                    () -> create.submitAll(1));
            assertThat(response.status()).isEqualTo(201);
            try {
                var payload = new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.body());
                var items = payload.path("equipments");
                assertThat(items.isArray()).isTrue();
                for (var node : items) {
                    assertThat(node.path("id").isIntegralNumber()).isTrue();
                    fixture.trackItem(node.get("id").asLong());
                }
                assertThat(items.size()).isEqualTo(1);
                Long id = items.get(0).get("id").asLong();
                assertThat(fixture.item(id).getStorage().getId()).isEqualTo(fixture.source);
                var receipt = fixture.receiptForItem(id);
                assertThat(receipt.getState()).isEqualTo(RelocationState.AUTO_FINISHED);
                assertThat(receipt.getSender().getId()).isEqualTo(fixture.supplier);
                assertThat(receipt.getDescription()).isEqualTo(text.isEmpty() ? null : text);
                assertThat(fixture.history(id)).anySatisfy(entry -> assertThat(entry.getOperation()).isEqualTo("ADDED"));
            } catch (java.io.IOException e) { throw new IllegalStateException(e); }
        }
    }

    @DataProvider public Object[][] relocationCommentModes() { return new Object[][] {{false}, {true}}; }

    @Test(dataProvider = "relocationCommentModes") @TestCaseId("TC-EQC-UI-006")
    @Description("Real equipment send dialog submits both blank and supplied description; GET confirms the SENT row and status, supplied text is exact, sibling unchanged.")
    public void sendPersistsOptionalComment(boolean withComment) {
        var item = fixture.create("send"); var sibling = fixture.create("control"); var before = fixture.history(sibling.getId());
        List<Long> ids = new ArrayList<>();
        page.onResponse(r -> { if (r.url().contains("/relocations/equipment/send") && r.request().method().equals("POST") && r.ok()) {
            try { Long id = new com.fasterxml.jackson.databind.ObjectMapper().readTree(r.body()).get("id").asLong();
                ids.add(id); fixture.trackSend(id, item.getId()); } catch (java.io.IOException e) { throw new IllegalStateException(e); }
        }});
        var send = new EquipmentListPage(page).openForStorage(fixture.source).selectGroupByName(item.getName()).clickSendSelected();
        String text = withComment ? fixture.marker + " Передача №7 ✓" : "";
        page.locator("#send-description").fill(text);
        send.ensureIssuerFilled();
        Locator recipient = page.getByRole(AriaRole.DIALOG).locator("[data-slot='input-group-control']").first();
        recipient.fill(fixture.targetName);
        page.locator("[data-slot='combobox-item']").filter(new Locator.FilterOptions().setHasText(fixture.targetName)).first().click();
        page.locator("#send-description").click();
        attachScreenshot("TC-EQC-UI-006 — коментар передачі");
        send.confirmSend(); assertThat(ids).hasSize(1);
        assertThat(fixture.item(item.getId()).getStatus()).isEqualTo(EquipmentStatus.IN_TRANSIT);
        assertThat(fixture.history(item.getId())).anySatisfy(h -> {
            assertThat(h.getOperation()).isEqualTo("SENT");
            if (withComment) assertThat(h.getComment()).isEqualTo(text);
            else assertThat(h.getComment()).isNullOrEmpty();
        });
        assertThat(fixture.item(sibling.getId())).usingRecursiveComparison().isEqualTo(sibling);
        assertThat(fixture.history(sibling.getId())).usingRecursiveComparison().isEqualTo(before);
    }

    @Test(dataProvider = "relocationCommentModes") @TestCaseId("TC-EQC-UI-007")
    @Description("Recipient submits the real receive dialog with blank and supplied comments. User-approved contract 2026-10-29: RECEIVED displays send + space + receive, or send alone when receive is blank.")
    public void receiveOffersOptionalComment(boolean withComment) {
        var item = fixture.create("receive-ui"); fixture.send(item.getId(), "setup send");
        var journal = new RelocationPage(page).open();
        journal.openInTransitTab();
        journal.selectEquipmentType();
        journal.filterByEquipment(item.getName()).openAcceptDialog(item.getName());
        attachScreenshot("TC-EQC-UI-007 — форма приймання обладнання");
        Locator dialog = page.getByTestId("relocation-receive-dialog");
        dialog.getByTestId("relocation-receive-comment-toggle").click();
        Locator comment = dialog.getByTestId("relocation-receive-comment");
        assertThat(comment).isVisible();
        String text = withComment ? fixture.marker + " Прийнято без пошкоджень ✓" : "";
        String expectedComment = withComment ? "setup send " + text : "setup send";
        comment.fill(text); journal.confirmAcceptDialog();
        assertThat(fixture.item(item.getId()).getStorage().getId()).isEqualTo(fixture.target);
        assertThat(fixture.globalHistory(fixture.target)).anySatisfy(h -> {
            assertThat(h.getEquipment().getId()).isEqualTo(item.getId());
            assertThat(h.getOperation()).isEqualTo("RECEIVED");
            assertThat(h.getComment()).isEqualTo(expectedComment);
        });
    }

    @DataProvider public Object[][] historyOperations() {
        Object[][] operations = new Object[][] {{"ADDED", "Додано"}, {"ASSIGNED", "Закріплено"}, {"RETURNED", "Повернено"},
                {"BROKEN", "Пошкоджено"}, {"REPAIRED", "Відремонтовано"}, {"WRITE_OFF", "Списано"},
                {"RESTORED", "Додано"}, {"SENT", "Відправлено"}, {"RECEIVED", "Отримано"}};
        String selected = System.getProperty("equipment.history.operations");
        if (selected == null) return operations;
        var names = Set.of(selected.split(","));
        return Arrays.stream(operations).filter(row -> names.contains(row[0])).toArray(Object[][]::new);
    }

    @Test(dataProvider = "historyOperations") @TestCaseId("TC-EQC-UI-008")
    @Description("Nine operations: real client payload and both API/UI histories, reopen/reload. User-approved 2026-10-29 amendment: RECEIVED displays send comment + space + receive comment; previous rows stay unchanged. Other operations retain their own exact comments.")
    public void operationCommentAppearsInBothHistories(String operation, String label) {
        var control = fixture.create("dual-control");
        var controlHistory = fixture.history(control.getId());
        String text = fixture.marker + " коментар " + operation + " №29 ✓";
        String previous = fixture.marker + " попередня операція";
        EquipmentResponse item;
        Long pendingSend = null;
        List<EquipmentHistoryResponse> before;
        List<EquipmentHistoryResponse> globalBefore;
        if (operation.equals("ADDED")) {
            globalBefore = ownedGlobalHistory();
            before = List.of(); item = fixture.receive(fixture.marker + " dual-added", text);
        } else {
            item = fixture.create("dual-" + operation);
            switch (operation) {
                case "RETURNED" -> assertThat(fixture.assign(item.getId(), previous).statusCode()).isEqualTo(200);
                case "REPAIRED" -> assertThat(fixture.status(item.getId(), EquipmentStatus.IN_REPAIR, previous).statusCode()).isEqualTo(200);
                case "RESTORED" -> assertThat(fixture.status(item.getId(), EquipmentStatus.RETIRED, previous).statusCode()).isEqualTo(200);
                case "RECEIVED" -> {
                    pendingSend = fixture.send(item.getId(), previous);
                    fixture.readSendReadyForReceipt(pendingSend);
                }
                default -> { }
            }
            before = fixture.history(item.getId());
            globalBefore = ownedGlobalHistory();
            switch (operation) {
                case "ASSIGNED" -> assertThat(fixture.assign(item.getId(), text).statusCode()).isEqualTo(200);
                case "RETURNED" -> assertThat(fixture.returnItem(item.getId(), text).statusCode()).isEqualTo(200);
                case "BROKEN" -> assertThat(fixture.status(item.getId(), EquipmentStatus.IN_REPAIR, text).statusCode()).isEqualTo(200);
                case "REPAIRED", "RESTORED" -> assertThat(fixture.status(item.getId(), EquipmentStatus.AVAILABLE, text).statusCode()).isEqualTo(200);
                case "WRITE_OFF" -> assertThat(fixture.status(item.getId(), EquipmentStatus.RETIRED, text).statusCode()).isEqualTo(200);
                case "SENT" -> fixture.send(item.getId(), text);
                case "RECEIVED" -> fixture.resolve(pendingSend, text);
                default -> throw new IllegalArgumentException(operation);
            }
        }
        var current = fixture.item(item.getId());
        String expectedComment = operation.equals("RECEIVED") ? previous + " " + text : text;
        var unit = fixture.history(item.getId());
        var today = java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv"));
        var globalResponse = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EQUIPMENT_GET_HISTORY,
                UserRole.ADMIN, Map.of("parentStorageId", current.getStorage().getId(),
                        "fromDate", today.minusDays(1).toString(), "toDate", today.plusDays(1).toString()));
        assertThat(globalResponse.statusCode()).isEqualTo(200);
        Allure.addAttachment("Equipment " + item.getId() + " global history", "application/json", globalResponse.asString(), ".json");
        var globalAll = globalResponse.jsonPath().getList(".", EquipmentHistoryResponse.class);
        var global = globalAll.stream()
                .filter(h -> h.getEquipment().getId().equals(item.getId())).toList();
        String wireOperation = operation.equals("RESTORED") ? "ADDED" : operation;
        var unitNew = newOperationRows(unit, before, wireOperation);
        var globalNew = newOperationRows(global, before, wireOperation);
        var soft = new SoftAssertions();
        if (operation.equals("RECEIVED")) {
            soft.assertThat(current.getStatus()).as("Received equipment inventory status")
                    .isEqualTo(EquipmentStatus.AVAILABLE);
            soft.assertThat(current.getStorage().getId()).as("Received equipment inventory location")
                    .isEqualTo(fixture.target);
        }
        soft.assertThat(unitNew).as("%s: unit API operation and exact comment", operation).hasSize(1)
                .allSatisfy(h -> assertThat(h.getComment()).isEqualTo(expectedComment));
        soft.assertThat(globalNew).as("%s: operation-history API operation and exact comment", operation).hasSize(1)
                .allSatisfy(h -> assertThat(h.getComment()).isEqualTo(expectedComment));
        for (var old : before) soft.assertThat(unit).as("Previous operation unchanged: %s", old.getOperation())
                .anySatisfy(h -> assertThat(h).usingRecursiveComparison().isEqualTo(old));
        var globalAfter = ownedGlobalHistory();
        for (var old : globalBefore) soft.assertThat(globalAfter).as("Previous global operation unchanged: %s", old.getOperation())
                .anySatisfy(h -> assertThat(h).usingRecursiveComparison().isEqualTo(old));

        boolean unitInitial = unitHistoryComment(current, label, expectedComment, unit.size());
        attachScreenshot("TC-EQC-UI-008 — " + operation + " історія одиниці");
        page.reload();
        boolean unitReload = unitHistoryComment(current, label, expectedComment, unit.size());
        attachScreenshot("TC-EQC-UI-008 — " + operation + " історія одиниці після reload");
        boolean globalInitial = operationHistoryComment(current, label, expectedComment, globalAll.size());
        attachScreenshot("TC-EQC-UI-008 — " + operation + " Історія операцій");
        page.reload();
        boolean globalReload = operationHistoryComment(current, label, expectedComment, globalAll.size());
        attachScreenshot("TC-EQC-UI-008 — " + operation + " Історія операцій після reload");
        soft.assertThat(unitInitial).as("%s: unit UI exact comment cell", operation).isTrue();
        soft.assertThat(unitReload).as("%s: unit UI comment after reload", operation).isTrue();
        soft.assertThat(globalInitial).as("%s: operation-history UI exact comment cell", operation).isTrue();
        soft.assertThat(globalReload).as("%s: operation-history UI comment after reload", operation).isTrue();
        soft.assertThat(fixture.history(item.getId())).as("Unit history after reopening both pages")
                .usingRecursiveComparison().ignoringFieldsMatchingRegexes(".*invoiceNumber").isEqualTo(unit);
        soft.assertThat(fixture.globalHistory(current.getStorage().getId())).as("Global history after reloading both pages")
                .usingRecursiveComparison().ignoringFieldsMatchingRegexes(".*invoiceNumber").isEqualTo(globalAll);
        soft.assertThat(fixture.item(control.getId())).usingRecursiveComparison().isEqualTo(control);
        soft.assertThat(fixture.history(control.getId())).usingRecursiveComparison().isEqualTo(controlHistory);
        Allure.addAttachment("Equipment dual history observation", "operation=" + operation + "; expected=" + expectedComment
                + "; unitNew=" + unitNew + "; globalNew=" + globalNew + "; unitUI=" + unitInitial
                + "; unitReload=" + unitReload + "; globalUI=" + globalInitial + "; globalReload=" + globalReload);
        soft.assertAll();
    }

    private List<EquipmentHistoryResponse> newOperationRows(List<EquipmentHistoryResponse> rows,
            List<EquipmentHistoryResponse> before, String operation) {
        return rows.stream().filter(h -> operation.equals(h.getOperation()))
                .filter(h -> before.stream().noneMatch(old -> Objects.equals(old.getDateTime(), h.getDateTime())
                        && Objects.equals(old.getOperation(), h.getOperation()))).toList();
    }

    private List<EquipmentHistoryResponse> ownedGlobalHistory() {
        var rows = new ArrayList<>(fixture.globalHistory(fixture.source));
        rows.addAll(fixture.globalHistory(fixture.target));
        return rows;
    }

    private boolean unitHistoryComment(EquipmentResponse item, String label, String text, int expectedRows) {
        var list = new EquipmentListPage(page).openForStorage(fixture.source);
        if (item.getStorage().getId().equals(fixture.target)) new AppSidebarPage(page).selectWorkspaceByName(fixture.targetName);
        if (item.getStatus() == EquipmentStatus.RETIRED) list.includeStatus("Списано");
        if (item.getStatus() == EquipmentStatus.IN_TRANSIT) list.includeStatus("В дорозі");
        list.openUnitDialog(item.getName());
        Locator table = new EquipmentRestoreHistoryPage(page).unitTable();
        waitForHistoryRows(table, expectedRows);
        return hasExactOperationComment(table, null, label, text);
    }

    private boolean operationHistoryComment(EquipmentResponse item, String label, String text, int expectedRows) {
        new OperationHistoryPage(page).open();
        if (item.getStorage().getId().equals(fixture.target)) {
            new AppSidebarPage(page).selectWorkspaceByName(fixture.targetName);
        }
        var tabs = new OperationHistoryTabsPage(page).select(OperationHistoryTabsPage.EQUIPMENT);
        tabs.equipmentTable().or(tabs.emptyMessage()).first().waitFor();
        if (expectedRows > 0) waitForHistoryRows(tabs.equipmentTable(), expectedRows);
        return hasExactOperationComment(tabs.equipmentTable(), item.getName(), label, text);
    }

    private void waitForHistoryRows(Locator table, int expectedRows) {
        Allure.addAttachment("Equipment history table before wait", "tables=" + table.count() + "; expectedRows=" + expectedRows
                + "; candidates=" + page.getByRole(AriaRole.DIALOG).locator("table").count());
        assertThat(historyRows(table)).hasCount(expectedRows, new LocatorAssertions.HasCountOptions().setTimeout(15_000));
        if (table.count() == 1) table.scrollIntoViewIfNeeded();
    }

    private boolean hasExactOperationComment(Locator table, String name, String label, String text) {
        if (table.count() == 0) return false;
        Allure.addAttachment("Equipment rendered " + (name == null ? "unit" : "global") + " history", table.innerHTML());
        Locator rows = historyRows(table);
        for (int index = 0; index < rows.count(); index++) {
            Locator row = rows.nth(index); Locator cells = row.locator("td");
            if ((name == null || cells.first().innerText().contains(name))
                    && row.getByText(label, new Locator.GetByTextOptions().setExact(true)).count() > 0
                    && cells.last().getByText(text, new Locator.GetByTextOptions().setExact(true)).count() > 0) return true;
        }
        return false;
    }

    private Locator historyRows(Locator table) {
        return table.locator("tbody tr").filter(new Locator.FilterOptions()
                .setHas(page.getByTestId("equipment-history-message")));
    }

    private EquipmentDetailDialog open(EquipmentResponse item) {
        return new EquipmentListPage(page).openForStorage(fixture.source).openUnitDialog(item.getName());
    }
    private Locator button(String name) {
        var options = new Locator.GetByRoleOptions();
        if ("У ремонт".equals(name)) {
            options.setName(Pattern.compile("^[УВ] ремонт$"));
        } else {
            options.setName(name).setExact(true);
        }
        return page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON, options);
    }
}
