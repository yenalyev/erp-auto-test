package com.erp.pages;

import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Page Object for admin notifications hub: /notifications.
 */
@Slf4j
public class NotificationsPage extends BasePage {

    public static final String LIST_PATH = "/notifications";
    public static final String PAGE_TITLE = "Сповіщення";
    public static final String TAB_RECIPIENTS = "Отримувачі";
    public static final String TAB_TEMPLATES = "Шаблони";
    public static final String TAB_SUBSCRIPTIONS = "Підписки";
    public static final String TAB_LOG = "Журнал сповіщень";
    public static final String NEW_RECIPIENT_BUTTON = "Новий отримувач";
    public static final String DIALOG_TITLE = "Новий отримувач";
    public static final String SAVE_BUTTON = "Зберегти";

    public NotificationsPage(Page page) {
        super(page);
    }

    public NotificationsPage open() {
        String url = ConfigProvider.getBaseUrl() + LIST_PATH;
        log.info("Opening notifications page: {}", url);
        navigateTo(url, "Сповіщення (/notifications)");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        return waitForLoaded();
    }

    public NotificationsPage waitForLoaded() {
        waitForPageReady();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_TITLE))
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        waitForLoadingFinished();
        return this;
    }

    public boolean isPageLoaded() {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(PAGE_TITLE)).isVisible();
    }

    public boolean areTabsVisible() {
        return isTabVisible(TAB_RECIPIENTS)
                && isTabVisible(TAB_TEMPLATES)
                && isTabVisible(TAB_SUBSCRIPTIONS)
                && isTabVisible(TAB_LOG);
    }

    public boolean isTabVisible(String name) {
        return page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(name)).isVisible();
    }

    public NotificationsPage openTab(String name) {
        page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(name)).click();
        waitForLoadingFinished();
        return this;
    }

    public NotificationsPage openRecipientsTab() {
        return openTab(TAB_RECIPIENTS);
    }

    public NotificationsPage openTemplatesTab() {
        return openTab(TAB_TEMPLATES);
    }

    public NotificationsPage openLogTab() {
        Response log = page.waitForResponse(
                response -> matchesEndpoint(response, "GET", "/api/v1/notifications"),
                () -> page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions()
                        .setName(TAB_LOG).setExact(true)).click());
        assertThat(log.status()).as("Notification journal GET").isEqualTo(200);
        return this;
    }

    public boolean isNewRecipientButtonVisible() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(NEW_RECIPIENT_BUTTON)).isVisible();
    }

    public NotificationsPage openCreateRecipientDialog() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(NEW_RECIPIENT_BUTTON)).click();
        recipientDialog().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(uiTimeoutMs()));
        return this;
    }

    public NotificationsPage fillRecipientForm(String caption, String addressInfo) {
        Locator dialog = recipientDialog();
        dialog.getByTestId("notification-recipient-caption").fill(caption);
        dialog.locator("label").filter(new Locator.FilterOptions().setHasText("Телефон"))
                .locator("..").locator("input")
                .fill(addressInfo);
        return this;
    }

    public NotificationsPage selectRecipientUser(String userId, String username) {
        Locator form = recipientDialog();
        PlaywrightAssertions.assertThat(form.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName(SAVE_BUTTON).setExact(true))).isDisabled();
        form.getByTestId("notification-recipient-user-select").click();
        Locator picker = page.getByTestId("user-select-dialog");
        picker.getByTestId("user-select-search").fill(username);
        Locator row = picker.getByTestId("user-select-row-" + userId);
        PlaywrightAssertions.assertThat(row.getByText(username,
                new Locator.GetByTextOptions().setExact(true))).isVisible();
        row.getByTestId("user-select-row-" + userId + "-pick").click();
        PlaywrightAssertions.assertThat(form.getByTestId("notification-recipient-user")).hasText(username);
        return this;
    }

    public Response saveRecipientDialog() {
        return page.waitForResponse(
                response -> matchesEndpoint(response, "POST", "/api/v1/notifications/recipients"),
                () -> recipientDialog().getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName(SAVE_BUTTON).setExact(true)).click());
    }

    public void expectRecipientInTable(int recipientId, String caption) {
        PlaywrightAssertions.assertThat(recipientDialog()).isHidden();
        page.getByTestId("notification-recipients-filter-name").fill(caption);
        Locator row = page.getByTestId("notification-recipient-row-" + recipientId);
        PlaywrightAssertions.assertThat(row.getByText(caption,
                new Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    public boolean hasTemplateRows() {
        Locator rows = page.locator("table tbody tr");
        return rows.count() > 0 && !page.getByTestId("notification-templates-empty").isVisible();
    }

    public void expectLogColumns() {
        Locator panel = page.locator("[role='tabpanel']:visible");
        Locator headers = panel.locator("table thead th");
        PlaywrightAssertions.assertThat(headers.filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("^Статус$")))).isVisible();
        PlaywrightAssertions.assertThat(headers.filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("^Спроба$")))).isVisible();
    }

    private Locator recipientDialog() {
        return page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName(DIALOG_TITLE).setExact(true));
    }

    private static boolean matchesEndpoint(Response response, String method, String path) {
        return method.equals(response.request().method()) && URI.create(response.url()).getPath().endsWith(path);
    }

    private void waitForPageReady() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        try {
            page.waitForLoadState(LoadState.NETWORKIDLE,
                    new Page.WaitForLoadStateOptions().setTimeout(uiTimeoutMs()));
        } catch (Exception e) {
            log.debug("NETWORKIDLE not reached: {}", e.getMessage());
        }
    }

    private void waitForLoadingFinished() {
        Locator loading = page.getByText("Завантаження...");
        if (loading.count() > 0 && loading.first().isVisible()) {
            loading.first().waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.HIDDEN)
                    .setTimeout(uiTimeoutMs()));
        }
    }
}
