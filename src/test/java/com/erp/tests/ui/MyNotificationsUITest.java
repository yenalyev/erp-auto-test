package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.notification.NotificationDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.UserRole;
import com.erp.fixtures.NotificationFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.StorageResponse;
import com.erp.pages.MyNotificationsPage;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ProductionPage;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.PollUtils;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Notifications")
@Feature("REQ-NOTIF My notifications UI")
public class MyNotificationsUITest extends BaseUITest {

    private static final UserRole ORDER_ADMIN = UserRole.ORDER_ADMIN;
    private static final UserRole PRODUCTION_ORDER_ADMIN = UserRole.ADMIN;

    private NotificationFixture notifications;
    private UserFixture users;
    private UserFixture.BusinessActor orderAdmin;
    private Long storageId;
    private Integer adminRecipientToRestore;
    private Optional<List<Long>> originalAdminSubscription = Optional.empty();

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void setupActors() {
        notifications = new NotificationFixture(testContext, apiExecutor);
        users = new UserFixture(testContext, apiExecutor);
        StorageResponse storage = new StorageFixture(testContext, apiExecutor)
                .getById(UserRole.ADMIN, ConfigProvider.getPrimaryTestLocationId());
        storageId = storage.getId();

        UserFixture.BusinessActor actor = users.createBusinessActor(
                getPlaywrightSessionProvider(), BusinessRole.ORDER_ADMIN, List.of(storage));
        apiExecutor.setSessionForRole(ORDER_ADMIN, actor.username(), actor.password());
        orderAdmin = actor;
    }

    @AfterClass(alwaysRun = true)
    public void cleanupActors() {
        try {
            restoreAdminSubscription();
        } finally {
            unsubscribeQuietly(ORDER_ADMIN, NotificationDataFactory.TEMPLATE_ORDER_CREATED);
            apiExecutor.restoreDefaultSessionForRole(ORDER_ADMIN);
            apiExecutor.evictSessionForRole(PRODUCTION_ORDER_ADMIN);
            if (users != null) {
                users.deactivateTrackedUsers();
            }
        }
    }

    @Test(priority = 1)
    @TestCaseId(value = "TC-NOTIF-UI-020", roles = BusinessRole.ORDER_ADMIN)
    @Severity(SeverityLevel.CRITICAL)
    @Description("Адміністратор замовлень вмикає «Нове замовлення» у вкладці «Мої сповіщення».")
    public void orderAdminSubscribesToNewOrdersInUi() {
        loginAs(ORDER_ADMIN);
        int recipientId = waitForWebPushRecipient(ORDER_ADMIN);
        String template = NotificationDataFactory.TEMPLATE_ORDER_CREATED;
        if (webPushSubscriptionLocations(ORDER_ADMIN, template).isPresent()) {
            removeWebPushSubscription(ORDER_ADMIN, template, recipientId);
        }
        MyNotificationsPage pageObject = openMyNotifications();

        assertThat(pageObject.isNotificationVisible("Нове замовлення")).isTrue();
        subscribeToWebPush(pageObject, ORDER_ADMIN, NotificationDataFactory.TEMPLATE_ORDER_CREATED, recipientId);
        pageObject.attachScreenshot("TC-NOTIF-UI-020 — Нове замовлення enabled");
    }

    @Test(priority = 2)
    @TestCaseId("TC-NOTIF-UI-021")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Глобальний Admin вмикає «Нове виробниче замовлення» у вкладці «Мої сповіщення». " +
            "Примітка: окремої ролі адміністратора виробничих замовлень наразі немає; " +
            "після її появи сценарій має бути переведений на permission-based роль з production-order.manage.")
    public void productionAdminSubscribesToNewProductionOrdersInUi() {
        loginAs(PRODUCTION_ORDER_ADMIN);
        String templateCode = NotificationDataFactory.TEMPLATE_PRODUCTION_ORDER_CREATED;
        int recipientId = waitForWebPushRecipient(PRODUCTION_ORDER_ADMIN);
        originalAdminSubscription = webPushSubscriptionLocations(PRODUCTION_ORDER_ADMIN, templateCode);
        adminRecipientToRestore = recipientId;
        if (originalAdminSubscription.isPresent()) {
            removeWebPushSubscription(PRODUCTION_ORDER_ADMIN, templateCode, recipientId);
        }
        MyNotificationsPage pageObject = openMyNotifications();

        assertThat(pageObject.isNotificationVisible("Нове виробниче замовлення")).isTrue();
        assertThat(pageObject.isNotificationVisible("Нове завдання на переміщення")).isTrue();
        assertThat(pageObject.isNotificationVisible("Замовлення переміщення")).isFalse();
        subscribeToWebPush(pageObject, PRODUCTION_ORDER_ADMIN, templateCode, recipientId);
        pageObject.attachScreenshot("TC-NOTIF-UI-021 — Нове виробниче замовлення enabled");
    }

    private void loginAs(UserRole role) {
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        injectWorkspaceView(role, storageId);
    }

    private MyNotificationsPage openMyNotifications() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        new ProductionPage(page).waitForLoaded();
        new AppSidebarPage(page).waitForSidebarLoaded().openUserMenu();
        page.getByRole(
                        AriaRole.MENUITEM,
                        new com.microsoft.playwright.Page.GetByRoleOptions()
                                .setName(MyNotificationsPage.MENU_ITEM))
                .click();
        return new MyNotificationsPage(page).waitForLoaded();
    }

    private void unsubscribeQuietly(UserRole role, String templateCode) {
        if (notifications == null || orderAdmin == null) {
            return;
        }
        try {
            notifications.unsubscribeMy(role, templateCode);
        } catch (Exception ignored) {
            // Dynamic user cleanup below is authoritative.
        }
    }

    private int waitForWebPushRecipient(UserRole role) {
        return PollUtils.waitUntil(() -> notifications.getMyConfiguration(role).getRecipients().stream()
                        .filter(recipient -> NotificationDataFactory.TYPE_WEB_PUSH.equals(recipient.type()))
                        .map(recipient -> recipient.recipientId())
                        .filter(Objects::nonNull)
                        .findFirst().orElse(null),
                Objects::nonNull, 20_000, "WEB_PUSH recipient for " + role);
    }

    private void subscribeToWebPush(
            MyNotificationsPage settings, UserRole role, String templateCode, int recipientId) {
        Response saved = settings.subscribeWebPush(templateCode);
        assertThat(saved.status()).as("POST web subscription for %s", templateCode).isBetween(200, 299);
        JsonPath request = JsonPath.from(saved.request().postData());
        assertThat(request.getInt("recipientId")).isEqualTo(recipientId);
        assertThat(request.getString("templateCode")).isEqualTo(templateCode);
        settings.expectWebPushEnabled(templateCode);
        assertThat(webPushSubscriptionLocations(role, templateCode))
                .as("Persisted WEB_PUSH subscription for %s", templateCode).isPresent();
    }

    private Optional<List<Long>> webPushSubscriptionLocations(UserRole role, String templateCode) {
        var response = apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_MY_GET, role);
        assertThat(response.statusCode()).as("GET notification configuration for %s", role).isEqualTo(200);
        JsonPath configuration = response.jsonPath()
                .param("channel", NotificationDataFactory.TYPE_WEB_PUSH)
                .param("code", templateCode);
        String subscription = "subscriptions.find { it.type == channel && it.templateCode == code }";
        if (configuration.get(subscription) == null) {
            return Optional.empty();
        }
        return Optional.of(configuration.getList(subscription + ".storages.id", Long.class));
    }

    private void removeWebPushSubscription(UserRole role, String templateCode, int recipientId) {
        var removed = apiExecutor.execute(ApiEndpointDefinition.NOTIFICATION_MY_UNSUBSCRIBE,
                role, NotificationDataFactory.removeSubscription(recipientId, templateCode));
        assertThat(removed.statusCode()).as("Remove WEB_PUSH subscription for %s", templateCode)
                .isBetween(200, 299);
    }

    private void restoreAdminSubscription() {
        if (adminRecipientToRestore == null) {
            return;
        }
        String templateCode = NotificationDataFactory.TEMPLATE_PRODUCTION_ORDER_CREATED;
        if (originalAdminSubscription.isPresent()) {
            var restored = notifications.subscribeMyRaw(PRODUCTION_ORDER_ADMIN, NotificationDataFactory.subscription(
                    adminRecipientToRestore, templateCode, originalAdminSubscription.orElseThrow()));
            assertThat(restored.statusCode()).as("Restore admin WEB_PUSH subscription").isBetween(200, 299);
        } else if (webPushSubscriptionLocations(PRODUCTION_ORDER_ADMIN, templateCode).isPresent()) {
            removeWebPushSubscription(PRODUCTION_ORDER_ADMIN, templateCode, adminRecipientToRestore);
        }
        assertThat(webPushSubscriptionLocations(PRODUCTION_ORDER_ADMIN, templateCode))
                .as("Original Admin WEB_PUSH storage scope restored").isEqualTo(originalAdminSubscription);
    }
}
