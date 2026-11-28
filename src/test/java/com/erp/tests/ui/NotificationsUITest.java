package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.notification.NotificationDataFactory;
import com.erp.enums.UserRole;
import com.erp.fixtures.NotificationFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.NotificationRecipientResponse;
import com.erp.models.response.UserModelResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.NotificationsPage;
import com.erp.pages.ProductionPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Response;
import io.qameta.allure.*;
import io.restassured.path.json.JsonPath;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Notifications")
@Feature("REQ-NOTIF UI")
public class NotificationsUITest extends BaseUITest {

    private NotificationFixture fixture;
    private UserFixture recipientUsers;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new NotificationFixture(testContext, apiExecutor);
        recipientUsers = new UserFixture(testContext, apiExecutor);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupRecipients() {
        if (TestArtifactCleanup.shouldSkipApiCleanup()) {
            return;
        }
        try {
            if (fixture != null) {
                fixture.disableTrackedRecipients(UserRole.ADMIN);
            }
        } finally {
            if (recipientUsers != null) {
                recipientUsers.deactivateTrackedUsers();
            }
        }
    }

    @Test(priority = 1)
    @TestCaseId("TC-NOTIF-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN: /notifications — заголовок і 4 вкладки")
    public void notificationsLandingTabs() {
        prepareAdminSession();
        NotificationsPage notifications = new NotificationsPage(page).open();

        assertThat(notifications.isPageLoaded()).isTrue();
        assertThat(notifications.areTabsVisible()).isTrue();
        assertThat(page.url()).contains(NotificationsPage.LIST_PATH);
        notifications.attachScreenshot("TC-NOTIF-UI-001 — landing tabs");
    }

    @Test(priority = 2)
    @TestCaseId("TC-NOTIF-UI-002")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN створює отримувача WhatsApp для створеного користувача і перевіряє його в UI та API.")
    public void createRecipientViaDialog() {
        UserModelResponse user = recipientUsers.createTestUser("notif-ui-recipient-");
        String createdCaption = NotificationDataFactory.uniqueCaption();
        String phone = NotificationDataFactory.randomPhone();

        prepareAdminSession();
        NotificationsPage notifications = new NotificationsPage(page).open()
                .openRecipientsTab()
                .openCreateRecipientDialog()
                .selectRecipientUser(user.getId(), user.getUsername())
                .fillRecipientForm(createdCaption, phone);
        Response saved = notifications.saveRecipientDialog();
        assertThat(saved.status()).as("POST notification recipient").isBetween(200, 299);
        int recipientId = JsonPath.from(saved.text()).getInt("id");
        fixture.trackRecipient(recipientId);

        JsonPath request = JsonPath.from(saved.request().postData());
        assertThat(request.getString("userId")).isEqualTo(user.getId());
        assertThat(request.getString("caption")).isEqualTo(createdCaption);
        assertThat(request.getString("addressInfo")).isEqualTo(phone);
        assertThat(request.getString("type")).isEqualTo(NotificationDataFactory.TYPE_WHATSAPP);
        assertThat(request.getString("state")).isEqualTo(NotificationDataFactory.STATE_ACTIVE);
        NotificationRecipientResponse created = fixture.getRecipientById(UserRole.ADMIN, recipientId);
        assertThat(created.getId()).isEqualTo(recipientId);
        assertThat(created.getUserId()).isEqualTo(user.getId());
        assertThat(created.getCaption()).isEqualTo(createdCaption);
        assertThat(created.getType()).isEqualTo(NotificationDataFactory.TYPE_WHATSAPP);
        assertThat(created.getState()).isEqualTo(NotificationDataFactory.STATE_ACTIVE);
        notifications.expectRecipientInTable(recipientId, createdCaption);

        notifications.attachScreenshot("TC-NOTIF-UI-002 — recipient created");
    }

    @Test(priority = 3)
    @TestCaseId("TC-NOTIF-UI-003")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: вкладка Шаблони не порожня")
    public void templatesTabHasSeededRows() {
        prepareAdminSession();
        NotificationsPage notifications = new NotificationsPage(page).open()
                .openTemplatesTab();

        assertThat(notifications.hasTemplateRows()).isTrue();
        notifications.attachScreenshot("TC-NOTIF-UI-003 — templates");
    }

    @Test(priority = 4)
    @TestCaseId("TC-NOTIF-UI-004")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN: журнал показує колонки Статус і Спроба")
    public void journalTabRendersColumns() {
        prepareAdminSession();
        NotificationsPage notifications = new NotificationsPage(page).open()
                .openLogTab();

        notifications.expectLogColumns();
        notifications.attachScreenshot("TC-NOTIF-UI-004 — journal");
    }

    @Test(priority = 5)
    @TestCaseId("TC-NOTIF-UI-001")
    @Severity(SeverityLevel.NORMAL)
    @Description("ADMIN відкриває /notifications через «Доступ» → «Сповіщення» в бічному меню.")
    public void sidebarNavigatesToNotifications() {
        prepareAdminSession();
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        new ProductionPage(page).waitForLoaded();
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openCollapsiblePath(AppSidebarPage.GROUP_ACCESS, NotificationsPage.LIST_PATH);

        NotificationsPage notifications = new NotificationsPage(page).waitForLoaded();
        assertThat(URI.create(page.url()).getPath()).isEqualTo(NotificationsPage.LIST_PATH);
        assertThat(notifications.isPageLoaded()).isTrue();
        notifications.attachScreenshot("TC-NOTIF-UI-001 — sidebar");
    }

    private void prepareAdminSession() {
        injectAllLocationsView(UserRole.ADMIN);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }
}
