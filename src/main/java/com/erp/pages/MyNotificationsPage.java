package com.erp.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.net.URI;

/** Personal notification settings opened from the sidebar user menu. */
public class MyNotificationsPage extends BasePage {

    public static final String MENU_ITEM = "Мої сповіщення";

    public MyNotificationsPage(Page page) {
        super(page);
    }

    public MyNotificationsPage waitForLoaded() {
        page.getByText(MENU_ITEM, new Page.GetByTextOptions().setExact(true)).last()
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(uiTimeoutMs()));
        return this;
    }

    public boolean isNotificationVisible(String description) {
        Locator text = page.getByText(description, new Page.GetByTextOptions().setExact(true));
        try {
            text.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(uiTimeoutMs()));
            return true;
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    public boolean isNotificationEnabled(String description) {
        return Boolean.parseBoolean(webPushControlForDescription(description).getAttribute("aria-checked"));
    }

    public MyNotificationsPage setNotificationEnabled(String description, boolean enabled) {
        Locator control = webPushControlForDescription(description);
        PlaywrightAssertions.assertThat(control).isEnabled();
        if (isNotificationEnabled(description) != enabled) {
            control.click();
        }
        PlaywrightAssertions.assertThat(control).hasAttribute("aria-checked", String.valueOf(enabled));
        return this;
    }

    public Response subscribeWebPush(String templateCode) {
        Locator control = webPushControl(templateCode);
        PlaywrightAssertions.assertThat(control).isEnabled();
        PlaywrightAssertions.assertThat(control).hasAttribute("aria-checked", "false");
        return page.waitForResponse(
                response -> response.request().method().equals("POST")
                        && URI.create(response.url()).getPath().endsWith("/api/v1/notifications/my"),
                control::click);
    }

    public void expectWebPushEnabled(String templateCode) {
        PlaywrightAssertions.assertThat(webPushControl(templateCode)).hasAttribute("aria-checked", "true");
    }

    public MyNotificationsPage selectLocation(String description, String locationName) {
        Locator row = notificationRow(description);
        row.locator("[cmdk-input]").click();
        page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName(locationName).setExact(true)).click();
        return this;
    }

    public void removeSelectedLocation(String description, String locationName) {
        notificationRow(description).getByText(locationName, new Locator.GetByTextOptions().setExact(true))
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove").setExact(true)).click();
    }

    public boolean isLocationSelected(String description, String locationName) {
        return notificationRow(description)
                .getByText(locationName, new Locator.GetByTextOptions().setExact(true))
                .count() > 0;
    }

    private Locator notificationRow(String description) {
        return page.getByText(description, new Page.GetByTextOptions().setExact(true))
                .locator("xpath=ancestor::tr[1]");
    }

    private Locator webPushControlForDescription(String description) {
        return notificationRow(description).locator("[data-testid^='my-notifications-web-push-toggle-']");
    }

    private Locator webPushControl(String templateCode) {
        return page.getByTestId("my-notifications-web-push-toggle-" + templateCode);
    }
}
