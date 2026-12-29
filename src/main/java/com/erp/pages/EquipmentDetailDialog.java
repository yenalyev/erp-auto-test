package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.util.regex.Pattern;

/**
 * Detail dialog for a single equipment unit on {@code /equipment}:
 * Assignment and return events share the «Історія» table (CPMA-1235).
 */
@Slf4j
public class EquipmentDetailDialog extends BasePage {

    public static final String HISTORY_HEADING = "Історія";
    public static final String EMPTY_HISTORY = "Історії ще немає";

    public static final String OP_ADDED = "Додано";
    public static final String OP_RECEIVED = "Отримано";
    public static final String OP_SENT = "Відправлено";
    public static final String OP_ASSIGNED = "Закріплено";
    public static final String OP_RETURNED = "Повернено";

    private static final String RETURN_ACTION = "Повернути";
    private static final String RETURN_DIALOG_TITLE = "Повернути майно";
    private static final String ASSIGNEE_PICKER = "equipment-assign-person";

    public EquipmentDetailDialog(Page page) {
        super(page);
    }

    public EquipmentDetailDialog waitForOpen() {
        try {
            dialog().waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(uiTimeoutMs()));
        } catch (Exception e) {
            log.warn("No role=dialog yet, waiting for history heading: {}", e.getMessage());
        }
        historyLabel().first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isOpen() {
        return dialog().count() > 0 && dialog().isVisible();
    }

    public boolean isHistorySectionVisible() {
        Locator label = historyLabel();
        return label.count() > 0 && label.first().isVisible();
    }

    public Locator historyTable() {
        return historySection().getByRole(AriaRole.TABLE);
    }

    public Locator legacyAssignmentHistoryLabel() {
        return dialog().getByText("Історія закріплень", new Locator.GetByTextOptions().setExact(true));
    }

    public boolean hasOperation(String operationLabel) {
        return operationCount(operationLabel) > 0;
    }

    public int operationCount(String operationLabel) {
        return historySection()
                .getByText(operationLabel, new Locator.GetByTextOptions().setExact(true))
                .count();
    }

    public boolean operationContains(String operationLabel, String text) {
        return historySection().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHas(page.getByText(operationLabel,
                        new Page.GetByTextOptions().setExact(true))))
                .filter(new Locator.FilterOptions().setHasText(text)).count() > 0;
    }

    public String currentAssignee() {
        Locator field = dialog().locator("dl > div").filter(new Locator.FilterOptions().setHas(
                page.getByText("Закріплене за:", new Page.GetByTextOptions().setExact(true))))
                .locator("dd");
        Locator name = field.locator("span.break-words");
        return name.isVisible() ? name.innerText().strip() : field.innerText().strip();
    }

    public boolean historyContains(String text) {
        return dialog().getByText(text).count() > 0
                || dialog().innerText().contains(text);
    }

    public boolean historyLooksEmpty() {
        return dialog().getByText(EMPTY_HISTORY).count() > 0;
    }

    public EquipmentDetailDialog assignTo(String callSign) {
        dialog().getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName("Закріпити за користувачем"))
                .click();
        Locator assignDialog = page.getByRole(AriaRole.DIALOG)
                .filter(new Locator.FilterOptions().setHas(
                        page.getByRole(AriaRole.HEADING,
                                new Page.GetByRoleOptions().setName("Закріпити майно"))));
        assignDialog.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        assignDialog.getByTestId(ASSIGNEE_PICKER).click();
        // The search input and existing employees are rendered in the PersonPicker portal.
        page.getByTestId(ASSIGNEE_PICKER + "-search").fill(callSign);
        page.getByTestId(Pattern.compile("^" + ASSIGNEE_PICKER + "-option-"))
                .and(page.getByRole(AriaRole.OPTION,
                        new Page.GetByRoleOptions().setName(callSign).setExact(true)))
                .click();
        Locator confirm = assignDialog.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Закріпити").setExact(true));
        page.waitForCondition(confirm::isEnabled, new Page.WaitForConditionOptions().setTimeout(uiTimeoutMs()));
        var response = page.waitForResponse(
                r -> r.url().contains("/assignments")
                        && "POST".equals(r.request().method()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                confirm::click);
        if (response.status() < 200 || response.status() >= 300) {
            attachScreenshot("POST assign failed — status " + response.status());
            throw new IllegalStateException(
                    "POST /equipment/{id}/assignments failed with status " + response.status());
        }
        // Radix hides the parent dialog from the a11y tree while the assign dialog is open, so
        // getByRole(DIALOG) resolves to the overlay and the history card looks absent. Wait for the
        // overlay to detach and the operation history to refresh.
        assignDialog.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(uiTimeoutMs()));
        waitForConditionTolerant(() -> operationContains(OP_ASSIGNED, callSign),
                "assignment operation for " + callSign);
        return this;
    }

    /** Returns the unit from its current assignee via «Повернути» in the unit dialog. */
    public EquipmentDetailDialog returnFromAssignee(String note) {
        dialog().getByTestId("equipment-detail-return").click();
        Locator returnDialog = page.getByRole(AriaRole.DIALOG)
                .filter(new Locator.FilterOptions().setHas(
                        page.getByRole(AriaRole.HEADING,
                                new Page.GetByRoleOptions().setName(RETURN_DIALOG_TITLE))));
        returnDialog.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        returnDialog.getByPlaceholder("Примітка", new Locator.GetByPlaceholderOptions().setExact(false))
                .first()
                .fill(note);
        Locator confirm = returnDialog.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(RETURN_ACTION).setExact(true));
        var response = page.waitForResponse(
                r -> r.url().contains("/assignments/return")
                        && "PUT".equals(r.request().method()),
                new Page.WaitForResponseOptions().setTimeout(uiTimeoutMs()),
                confirm::click);
        if (response.status() < 200 || response.status() >= 300) {
            attachScreenshot("PUT return failed — status " + response.status());
            throw new IllegalStateException(
                    "PUT /equipment/{id}/assignments/return failed with status " + response.status());
        }
        returnDialog.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(uiTimeoutMs()));
        waitForConditionTolerant(() -> hasOperation(OP_RETURNED), "«Повернено» row in unit history");
        return this;
    }

    /**
     * The unit dialog renders nested dialogs («Закріпити майно», «Повернути», image zoom) as
     * siblings in the portal, so {@code getByRole(DIALOG).first()} can resolve to a child dialog and
     * hide the history card. Prefer the one that actually owns «Історія».
     */
    private Locator dialog() {
        Locator dialogs = page.getByRole(AriaRole.DIALOG);
        if (dialogs.count() == 0) {
            return page.locator("body");
        }
        Locator detail = dialogs.filter(new Locator.FilterOptions().setHas(
                page.getByText(HISTORY_HEADING, new Page.GetByTextOptions().setExact(true))));
        if (detail.count() > 0) {
            return detail.first();
        }
        return dialogs.first();
    }

    private Locator historyLabel() {
        Locator heading = dialog().getByRole(AriaRole.HEADING,
                new Locator.GetByRoleOptions().setName(HISTORY_HEADING).setExact(true));
        if (heading.count() > 0) {
            return heading;
        }
        return dialog().getByText(HISTORY_HEADING, new Locator.GetByTextOptions().setExact(true));
    }

    private Locator historySection() {
        return cardAround(historyLabel());
    }

    /**
     * Scope history lookups to the card so current unit details cannot satisfy an event assertion.
     */
    private Locator cardAround(Locator heading) {
        if (heading.count() == 0) {
            return dialog();
        }
        Locator card = heading.first().locator(
                "xpath=ancestor::*[@data-slot='card'][1] | ancestor::section[1]");
        return card.count() > 0 ? card.first() : dialog();
    }
}
