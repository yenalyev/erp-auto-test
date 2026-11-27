package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.PasswordResetFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.pages.PasswordResetLoginPage;
import com.erp.pages.UsersAdminPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import static com.erp.pages.PasswordResetLoginPage.Outcome.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Administration")
@Feature("Скидання пароля")
@Test(groups = "password-reset")
public class UserPasswordResetUiTest extends BaseUITest {
    private PasswordResetFixture fixture;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new PasswordResetFixture(testContext, apiExecutor, getPlaywrightSessionProvider());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupResetUsers() { if (fixture != null) fixture.cleanup(); }

    private void adminSession() {
        injectAllLocationsView(UserRole.ADMIN);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @Test(groups = "password-reset-permissions") @TestCaseId("TC-UI-USR-RESET-001")
    @Description("Реальні UI-кліки: картка → Скинути пароль → підтвердження → результат. POST без body; пароль замасковано, показати/приховати; після закриття і reload секрет не відновлюється. Вхід отриманим паролем вимагає заміни, новий працює, тимчасовий відхилений.")
    public void resetFromUserFormAndCompleteFirstLogin() {
        var target = fixture.createAccount();
        adminSession();
        UsersAdminPage users = new UsersAdminPage(page).openUser(target.id(), target.username());
        users.attachScreenshot("TC-UI-USR-RESET-001 — reset button on user form");
        users.requestPasswordReset();
        users.attachScreenshot("TC-UI-USR-RESET-001 — confirmation");
        var response = users.confirmPasswordReset(target.id());
        assertThat(response.status()).as("Browser reset POST status").isEqualTo(200);
        assertThat(response.request().postData() == null || response.request().postData().isBlank())
                .as("Frontend sends reset with no body").isTrue();
        try {
            var json = new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.text());
            assertThat(json.path("userId").asText()).isEqualTo(target.id());
            assertThat(json.path("username").asText()).isEqualTo(target.username());
            String temporary = json.path("password").asText();
            assertThat(!temporary.isBlank()).as("Credential is present, value omitted").isTrue();
            users.waitForResetResult();
            assertThat(users.resetResultMatchesUsername(target.username())).isTrue();
            assertThat(users.isResetPasswordMasked()).isTrue();
            users.attachScreenshot("TC-UI-USR-RESET-001 — masked one-time result");
            assertThat(users.revealedResetPasswordMatches(temporary)).as("Reveal matches reset response").isTrue();
            assertThat(users.isResetPasswordMasked()).isTrue();
            users.closeResetResult();
            page.reload();
            users.waitForUserDetailLoaded(target.username());
            assertThat(page.getByTestId("user-reset-password-result-dialog").count()).isZero();
            users.attachScreenshot("TC-UI-USR-RESET-001 — closed result stays closed after reload");
            String permanent = "Changed!Aa9" + UUID.randomUUID();
            try (var login = new PasswordResetLoginPage(getPlaywrightSessionProvider().getBrowser())) {
                assertThat(login.login(target.username(), temporary)).isEqualTo(CHANGE_REQUIRED);
                login.assertNoErpSession();
                login.attachScreenshot("TC-UI-USR-RESET-001 — forced password change");
                login.changePassword(permanent, permanent);
                login.assertAuthenticatedAs(target.username());
            }
            try (var login = new PasswordResetLoginPage(getPlaywrightSessionProvider().getBrowser())) {
                assertThat(login.login(target.username(), temporary)).isEqualTo(REJECTED);
            }
            try (var login = new PasswordResetLoginPage(getPlaywrightSessionProvider().getBrowser())) {
                assertThat(login.login(target.username(), permanent)).isEqualTo(AUTHENTICATED);
                login.assertAuthenticatedAs(target.username());
            }
        } catch (java.io.IOException e) { throw new IllegalStateException("Invalid reset response JSON", e); }
    }

    @Test @TestCaseId("TC-UI-USR-RESET-002")
    public void cancelDoesNotSendResetOrChangePassword() {
        var target = fixture.createAccount();
        var before = fixture.profile(target);
        adminSession();
        AtomicInteger requests = new AtomicInteger();
        String path = com.erp.api.endpoints.ApiEndpointDefinition.USER_POST_RESET_PASSWORD.getPath(target.id());
        page.onRequest(request -> {
            if (request.method().equals("POST") && request.url().endsWith(path)) requests.incrementAndGet();
        });
        UsersAdminPage users = new UsersAdminPage(page).openUser(target.id(), target.username());
        users.requestPasswordReset();
        users.attachScreenshot("TC-UI-USR-RESET-002 — cancel available");
        users.cancelPasswordReset();
        page.reload();
        users.waitForUserDetailLoaded(target.username());
        assertThat(requests.get()).as("No reset request after cancellation").isZero();
        assertThat(fixture.profile(target)).usingRecursiveComparison().isEqualTo(before);
        try (var login = new PasswordResetLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            assertThat(login.login(target.username(), target.password())).isEqualTo(AUTHENTICATED);
            login.assertAuthenticatedAs(target.username());
        }
        users.attachScreenshot("TC-UI-USR-RESET-002 — cancellation preserved profile");
    }

    @Test(groups = "password-reset-permissions") @TestCaseId("TC-UI-USR-RESET-003")
    @Description("Ізольований користувач із users.read без user.update може відкрити профіль, але кнопки reset немає. Глобальне право не потребує фіксованих локацій.")
    public void readOnlyUserHasNoResetButton() {
        var viewer = fixture.createAccount();
        var target = fixture.createAccount();
        fixture.access().ensureGrants(viewer.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        injectWorkspaceView(viewer.username(), "all");
        injectSessionCookies(getPlaywrightSessionProvider().getSession(viewer.username(), viewer.password()),
                sessionCookieDomain());
        UsersAdminPage users = new UsersAdminPage(page).openUser(target.id(), target.username());
        users.attachScreenshot("TC-UI-USR-RESET-003 — read-only user form");
        assertThat(users.isResetButtonVisible()).isFalse();
    }
}
