package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.PlanningShiftSyncFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static com.erp.fixtures.PlanningShiftSyncFixture.TODAY_INITIAL;
import static com.erp.fixtures.PlanningShiftSyncFixture.TODAY_UPDATED;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Production")
@Feature("Production shift synchronization")
public class PlanningShiftSyncUiTest extends BaseUITest {
    private PlanningShiftSyncFixture fixture;

    @BeforeMethod(alwaysRun = true)
    public void prepareShifts() {
        fixture = new PlanningShiftSyncFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.storageId());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupShifts() {
        if (fixture != null) {
            fixture.cleanup();
        }
    }

    @Test
    @TestCaseId("TC-SHIFT-SYNC-UI-001")
    @Description("Адміністратор відкриває вкладку «Виробнича зміна» за доступного планування. Планова й неперенесена зміни видимі, а їхні дії редагування відсутні або недоступні. Відомий ризик: UI блокує дію лише для джерела PLANNING.")
    public void bothShiftSourcesAreReadOnlyInProductionTab() {
        openShifts();
        var managed = shiftRow(fixture.planningName());
        var legacy = shiftRow(fixture.publicShift().getName());
        attachScreenshot("TC-SHIFT-SYNC-UI-001 — дії планової та неперенесеної змін");
        SoftAssertions.assertSoftly(softly -> {
            verifyEditUnavailable(softly, managed, fixture.planningName());
            verifyEditUnavailable(softly, legacy, fixture.publicShift().getName());
        });
    }

    @Test
    @TestCaseId("TC-SHIFT-SYNC-UI-002")
    @Description("Після відкриття та перезавантаження /shifts рядок планової зміни показує години й чисельність календаря на сьогодні. Повторити перевірку після зміни сьогоднішніх даних із відмінним розкладом на завтра.")
    public void productionTabDisplaysCurrentPlanningDayAfterReload() {
        fixture.prepareDailySchedules();
        openShifts();
        SoftAssertions.assertSoftly(softly -> {
            verifyDisplayedDay(softly, TODAY_INITIAL, "після першого відкриття");
            fixture.updateToday();
            awaitDictionary(() -> page.reload());
            verifyDisplayedDay(softly, TODAY_UPDATED, "після зміни в плануванні й перезавантаження");
        });
    }

    private void openShifts() {
        page.navigate(ConfigProvider.getBaseUrl() + "/production");
        var sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.openGroup(AppSidebarPage.GROUP_PRODUCTION);
        awaitDictionary(() -> sidebar.openPageTab(AppSidebarPage.TAB_SHIFTS));
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*/shifts(?:[?#].*)?$"));
    }

    private void awaitDictionary(Runnable action) {
        var response = page.waitForResponse(reply -> "GET".equals(reply.request().method())
                && java.net.URI.create(reply.url()).getPath().endsWith("/api/v1/shifts/" + fixture.storageId()), action);
        org.assertj.core.api.Assertions.assertThat(response.status()).as("GET %s", response.url()).isEqualTo(200);
    }

    private Locator shiftRow(String name) {
        var row = page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions()
                .setHas(page.getByText(name, new com.microsoft.playwright.Page.GetByTextOptions().setExact(true))));
        assertThat(row).isVisible();
        return row;
    }

    private void verifyEditUnavailable(SoftAssertions softly, Locator row, String name) {
        Allure.step("Перевірити доступність редагування зміни " + name, () -> {
            var actions = row.locator("button[data-testid$='-edit'], button[title='Редагувати'], "
                    + "button[aria-label='Редагувати']");
            softly.assertThat(actions.all().stream().anyMatch(
                            button -> button.isVisible() && button.isEnabled()))
                    .as("Доступна дія редагування для %s", name).isFalse();
        });
    }

    private void verifyDisplayedDay(SoftAssertions softly, PlanningShiftSyncFixture.DailyShift values, String phase) {
        Allure.step("Звірити години й чисельність " + phase, () -> {
            var cells = shiftRow(fixture.planningName()).getByRole(AriaRole.CELL);
            attachScreenshot("TC-SHIFT-SYNC-UI-002 — " + phase);
            softly.assertThat(List.of(cells.nth(2).innerText(), cells.nth(3).innerText(), cells.nth(4).innerText()))
                    .as("Початок, завершення та кількість працівників %s", phase)
                    .containsExactly(values.start().toString(), values.end().toString(),
                            String.valueOf(values.staffCount()));
        });
    }
}
