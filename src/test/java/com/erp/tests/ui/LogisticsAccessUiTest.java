package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.pages.AccessForbiddenPage;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.LogisticsPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Logistics journal — UI role access")
public class LogisticsAccessUiTest extends BaseUITest {

    @Test
    @TestCaseId("TC-LOG-UI-001")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Створений логіст бачить меню логістики й обидві вкладки журналу для перегляду.")
    public void logistOpensLogistics() {
        login(UserRole.LOGIST);
        page.setViewportSize(2048, 1080);
        LogisticsPage journal = new LogisticsPage(page).open();
        assertThat(new AppSidebarPage(page).waitForSidebarLoaded().isNavItemVisible("Логістика"))
                .isTrue();
        assertReadOnlyJournal(journal);
    }

    @Test
    @TestCaseId("TC-LOG-UI-002")
    @Severity(SeverityLevel.CRITICAL)
    @Description("ADMIN sees the logistics menu and the same global read-only journal")
    public void adminOpensLogistics() {
        login(UserRole.ADMIN);
        page.setViewportSize(2048, 1080);
        LogisticsPage journal = new LogisticsPage(page).open();
        assertThat(new AppSidebarPage(page).waitForSidebarLoaded().isNavItemVisible("Логістика"))
                .isTrue();
        assertReadOnlyJournal(journal);
    }

    @Test
    @TestCaseId("TC-LOG-UI-003")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Керівник створеної локації без права логістики не бачить меню й отримує відмову при відкритті /logistics.")
    public void ordinaryUserCannotOpenLogistics() {
        login(UserRole.PRIMARY_LOCATION_OWNER);
        page.navigate(ConfigProvider.getBaseUrl() + "/relocations");
        AppSidebarPage sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        assertThat(sidebar.isNavItemVisible("Логістика")).isFalse();
        AccessForbiddenPage forbidden = new AccessForbiddenPage(page).open(LogisticsPage.PATH);
        assertThat(forbidden.isForbiddenMessageVisible()).isTrue();
    }

    private void login(UserRole role) {
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(role), sessionCookieDomain());
        page.addInitScript("localStorage.setItem('selectedStorageId', '" + role.getStoreId() + "');");
    }

    private void assertReadOnlyJournal(LogisticsPage journal) {
        assertThat(journal.hasTab("В дорозі")).isTrue();
        assertThat(journal.hasTab("Історія переміщень")).isTrue();
        assertThat(journal.hasTab("Видано")).isFalse();
        assertThat(journal.hasTab("Отримано")).isFalse();
        assertThat(journal.hasHeader("Від")).isTrue();
        assertThat(journal.hasHeader("До")).isTrue();
        assertThat(journal.hasHeader("Ресурси")).isTrue();
        assertThat(page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON,
                new com.microsoft.playwright.Page.GetByRoleOptions().setName("Прийняти")).count())
                .isZero();
        journal.openHistory();
        assertThat(journal.hasHeader("Статус")).isTrue();
        assertThat(journal.hasHeader("Оплата")).isTrue();
    }
}
