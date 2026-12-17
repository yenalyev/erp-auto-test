package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.models.access.GrantScopeKind;
import com.erp.fixtures.AccessFixture;
import com.erp.fixtures.InventoryRevertFixture;
import com.erp.fixtures.UserFixture;
import com.erp.pages.InventoryEditPage;
import com.erp.pages.InventoryProcessesPage;
import com.erp.pages.UnitManagementPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static com.erp.models.response.InventoryEventResponse.Type.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Feature("REQ-INV-COMMENTS")
public class InventoryEventUiTest extends BaseUITest {
    private InventoryRevertFixture data;
    private UserFixture users;

    @BeforeMethod(alwaysRun = true)
    public void arrange() {
        data = new InventoryRevertFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        try {
            if (data != null) data.cleanup();
        } finally {
            if (users != null) {
                users.deactivateTrackedUsers();
                users = null;
            }
        }
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-007")
    public void stockOpensTheSameCardForPendingRejectedAndLastInventory() {
        asStockkeeper();
        long id = requestInventory();
        openStock().attachScreenshot("Pending request before opening the card");
        openStockCard("inventory-request-pending", "inventory-request-pending", id,
                data.marker + " request");

        data.inventory.rejectInventory(data.source.getId(), UserRole.ADMIN, data.marker + " reject");
        openStock();
        openStockCard("inventory-request-rejected-hint", "inventory-request-rejected", id,
                data.marker + " request", data.marker + " reject");

        var completed = data.count();
        openStock();
        openStockCard("inventory-request-last-hint", "inventory-request-last", completed.getId(),
                "Розбіжності", data.surplus.getName(), data.marker + " approval", data.marker + " completed");
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-008")
    public void stockkeeperSeesOpeningCommentOnStockAndCountPages() {
        asStockkeeper();
        var request = data.inventory.requestInventory(data.source.getId(), UserRole.ADMIN, data.marker + " request");
        String comment = data.marker + " дозвіл на звірку\nПерерахувати акумулятори";
        data.inventory.approveInventory(data.source.getId(), UserRole.ADMIN, comment);
        var stock = openStock();
        expectOpenBanner(comment);
        stock.attachScreenshot("Admin opening comment on stock");
        stock.clickConductInventory();
        var count = new InventoryEditPage(page).waitForLoaded();
        expectOpenBanner(comment);
        count.attachScreenshot("Admin opening comment on count page");
        var saved = data.read(request.getId());
        org.assertj.core.api.Assertions.assertThat(saved.lastEvent(OPENED).comment()).isEqualTo(comment);
        data.assertControl();
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-009")
    public void actionDialogsShowEarlierEventsAboveCommentAndCloseAcceptsEmptyComment() {
        asAdmin();
        var journal = new InventoryProcessesPage(page);
        for (String closeComment : List.of(data.marker + " close", "")) {
            long id = data.inventory.requestInventory(data.source.getId(), UserRole.ADMIN, data.marker + " request").getId();
            journal.open().showRequested();
            action(id, "open", "inventory-process-open", data.marker + " request");
            page.getByTestId("inventory-process-open-comment").fill(data.marker + " open");
            submit("inventory-process-open-submit", "PUT", "/storages/inventory");

            page.getByTestId("inventory-processes-tab-open").click();
            action(id, "close", "inventory-process-close", data.marker + " request", data.marker + " open");
            if (!closeComment.isEmpty()) page.getByTestId("inventory-process-close-comment").fill(closeComment);
            submit("inventory-process-close-submit", "DELETE", "/storages/inventory/" + id);
            var saved = data.read(id);
            org.assertj.core.api.Assertions.assertThat(saved.lastEvent(CLOSED).comment())
                    .isEqualTo(closeComment.isEmpty() ? null : closeComment);
            org.assertj.core.api.Assertions.assertThat(saved.lastEvent(OPENED).comment()).isEqualTo(data.marker + " open");
        }
        data.assertControl();
    }

    @Test
    @TestCaseId("TC-INV-COMMENTS-UI-010")
    public void rejectAndRevertDialogsRetainTheHistory() {
        asAdmin();
        var journal = new InventoryProcessesPage(page);
        long rejectId = requestInventory();
        journal.open().showRequested();
        var row = page.getByTestId("inventory-process-row-" + rejectId);
        assertThat(row.getByTestId("inventory-process-row-" + rejectId + "-open")).isVisible();
        assertThat(row.getByTestId("inventory-process-row-" + rejectId + "-apply")).hasCount(0);
        assertThat(page.getByRole(AriaRole.COLUMNHEADER,
                new Page.GetByRoleOptions().setName("Зміни ресурсів").setExact(true))).hasCount(0);
        openJournalCard(rejectId);
        var details = page.getByTestId("inventory-process-details-dialog");
        assertThat(details.getByTestId("inventory-process-details-history")).containsText(data.marker + " request");
        assertThat(details.getByText("Запитані зміни", new Locator.GetByTextOptions().setExact(true))).hasCount(0);
        journal.attachScreenshot("TC-INV-COMMENTS-UI-010 — картка запиту");
        page.keyboard().press("Escape");
        page.getByTestId("inventory-process-row-" + rejectId + "-menu").click();
        assertThat(page.getByTestId("inventory-process-row-" + rejectId + "-edit")).hasCount(0);
        action(rejectId, "reject", "inventory-process-reject", data.marker + " request");
        page.getByTestId("inventory-process-reject-comment").fill(data.marker + " reject");
        submit("inventory-process-reject-submit", "DELETE", "/storages/inventory");
        org.assertj.core.api.Assertions.assertThat(data.read(rejectId).lastEvent(REJECTED).comment())
                .isEqualTo(data.marker + " reject");

        var completed = data.count();
        journal.open().showClosed();
        action(completed.getId(), "revert", "inventory-process-revert", data.marker + " approval", data.marker + " completed");
        var response = journal.revertComment(data.marker + " revert").confirmRevert();
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        data.assertRequested(data.marker + " revert");
        journal.showRequested();
        openJournalCard(completed.getId());
        var full = page.getByTestId("inventory-process-details-history");
        assertThat(full).containsText(data.marker + " approval");
        assertThat(full).containsText(data.marker + " completed");
        assertThat(full).containsText(data.marker + " revert");
        journal.attachScreenshot("History after UI revert");
        data.assertControl();
    }

    private long requestInventory() {
        return data.inventory.requestInventory(data.source.getId(), UserRole.ADMIN, data.marker + " request").getId();
    }

    private void asAdmin() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.source.getId());
    }

    private void asStockkeeper() {
        users = new UserFixture(testContext, apiExecutor);
        var actor = users.createPermissionActor(getPlaywrightSessionProvider(), List.of(), List.of());
        var access = new AccessFixture(testContext, apiExecutor);
        access.ensureGrants(actor.userId(), List.of(),
                List.of("location.read", "inventory.read", "inventory.adjust"),
                GrantScopeKind.LOCATION, data.source.getId());
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.read",
                data.source.getId())).isTrue();
        org.assertj.core.api.Assertions.assertThat(access.hasEffectivePermission(actor.userId(), "inventory.read",
                data.control.getId())).isFalse();
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), data.source.getId());
    }

    private UnitManagementPage openStock() {
        return new UnitManagementPage(page).openForStorage(data.source.getId()).waitForLoaded();
    }

    private void openStockCard(String trigger, String card, long id, String... expected) {
        Allure.step("Відкрити картку зі сторінки «Залишки»", () -> {
            page.getByTestId(trigger).click();
            var dialog = page.getByTestId(card + "-dialog");
            assertThat(dialog.getByRole(AriaRole.HEADING).first()).containsText("№" + id);
            for (String text : expected) assertThat(dialog).containsText(text);
            new UnitManagementPage(page).attachScreenshot(card);
            page.keyboard().press("Escape");
            assertThat(dialog).hasCount(0);
        });
    }

    private void expectOpenBanner(String comment) {
        var banner = page.getByTestId("inventory-open-banner");
        assertThat(banner).isVisible();
        org.assertj.core.api.Assertions.assertThat(banner.getAttribute("class")).contains("bg-blue-");
        assertThat(banner.getByTestId("inventory-open-banner-comment")).hasText(comment);
        assertThat(banner).containsText(UserRole.ADMIN.getUsername());
    }

    private void openJournalCard(long id) {
        page.getByTestId("inventory-process-row-" + id).getByRole(AriaRole.CELL).first().click();
    }

    private void action(long id, String action, String prefix, String... historyText) {
        page.getByTestId("inventory-process-row-" + id + "-" + action).click();
        Locator history = page.getByTestId(prefix + "-history");
        Locator comment = page.getByTestId(prefix + "-comment");
        assertThat(history).isVisible();
        for (String expected : historyText) assertThat(history).containsText(expected);
        org.assertj.core.api.Assertions.assertThat(history.boundingBox().y).isLessThan(comment.boundingBox().y);
        new InventoryProcessesPage(page).attachScreenshot("History above comment in " + action);
    }

    private void submit(String button, String method, String endpoint) {
        var response = page.waitForResponse(r -> r.request().method().equals(method) && r.url().endsWith(endpoint),
                () -> page.getByTestId(button).click());
        org.assertj.core.api.Assertions.assertThat(response.status()).isEqualTo(200);
        assertThat(page.getByRole(AriaRole.ALERTDIALOG)).hasCount(0);
    }
}
