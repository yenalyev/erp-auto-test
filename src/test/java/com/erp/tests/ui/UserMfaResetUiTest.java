package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.PasswordResetFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.pages.MfaLoginPage;
import com.erp.pages.UsersAdminPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Administration")
@Feature("Скинути 2FA")
@Test(groups = "mfa-reset")
public class UserMfaResetUiTest extends BaseUITest {
    private PasswordResetFixture fixture;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new PasswordResetFixture(testContext, apiExecutor, getPlaywrightSessionProvider());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupMfaUsers() {
        try { if (fixture != null) fixture.cleanup(); }
        finally { MfaLoginPage.clearUsedCodeState(); }
    }

    private UsersAdminPage adminProfile(PasswordResetFixture.Account account) {
        injectAllLocationsView(UserRole.ADMIN);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        return new UsersAdminPage(page).openUser(account.id(), account.username());
    }

    private String enroll(PasswordResetFixture.Account account) {
        return Allure.step("Налаштувати TOTP ізольованого користувача через browser OAuth", () -> {
            try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
                login.login(account.username(), account.password(), true);
                String secret = login.enrollmentSecret();
                login.submitEnrollment(secret);
                login.assertAuthenticatedAs(account.username());
                return secret;
            }
        });
    }

    @Test @TestCaseId("TC-UI-USR-2FA-001")
    @Description("Вимога користувача: точний напис Скинути 2FA на вкладці Профіль для адміністратора з правом керування користувачами.")
    public void profileShowsRequested2faButtonLabel() {
        var target = fixture.createAccount();
        UsersAdminPage users = adminProfile(target);
        users.attachScreenshot("TC-UI-USR-2FA-001 — profile reset button");
        assertThat(users.isMfaResetButtonVisible()).isTrue();
        assertThat(users.mfaResetButtonText()).isEqualTo("Скинути 2FA");
    }

    @Test @TestCaseId("TC-UI-USR-2FA-002")
    @Description("Реальні кліки підтвердження над користувачем із TOTP. POST reset-mfa без body; наступний вхід вимагає нового налаштування до доступу ERP. Старий TOTP відхилено після нового enrollment; пароль, профіль, grants і контрольний користувач збережено.")
    public void resetRequiresNewAuthenticatorAndPreservesAccess() {
        var target = fixture.createAccount();
        var control = fixture.createAccount();
        fixture.access().ensureGrants(target.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        String oldSecret = enroll(target);
        String controlSecret = enroll(control);
        var before = fixture.profile(target);
        var other = fixture.profile(control);
        var grants = fixture.access().grants(target.id(), false);
        UsersAdminPage users = adminProfile(target);
        users.requestMfaReset();
        assertThat(users.mfaResetConfirmationText()).contains(target.username());
        users.attachScreenshot("TC-UI-USR-2FA-002 — confirmation for target");
        var response = users.confirmMfaReset(target.id());
        assertThat(response.status()).as("Browser POST reset-mfa").isEqualTo(200);
        assertThat(response.request().postData() == null || response.request().postData().isBlank()).isTrue();
        users.waitForMfaResetSuccess();
        users.attachScreenshot("TC-UI-USR-2FA-002 — reset success");
        String newSecret;
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(target.username(), target.password(), false);
            assertThat(login.configurationRequired()).as("Reset mandates new 2FA setup").isTrue();
            assertThat(login.otpRequired()).as("Old authenticator is no longer requested").isFalse();
            login.assertNoErpSession();
            login.attachScreenshot("TC-UI-USR-2FA-002 — mandatory setup, secret masked");
            newSecret = login.enrollmentSecret();
            assertThat(!newSecret.equals(oldSecret)).as("New secret differs, values omitted").isTrue();
            login.submitEnrollment(newSecret);
            login.assertAuthenticatedAs(target.username());
        }
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(target.username(), target.password(), false);
            assertThat(login.otpRequired()).isTrue();
            login.submitOtp(oldSecret);
            login.assertOtpRejected();
            login.submitOtp(newSecret);
            login.assertAuthenticatedAs(target.username());
        }
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(control.username(), control.password(), false);
            assertThat(login.otpRequired()).as("Control authenticator remains configured").isTrue();
            login.submitOtp(controlSecret);
            login.assertAuthenticatedAs(control.username());
        }
        assertThat(fixture.profile(target)).usingRecursiveComparison().ignoringFields("lastActivityAt").isEqualTo(before);
        assertThat(fixture.profile(control)).usingRecursiveComparison().ignoringFields("lastActivityAt").isEqualTo(other);
        assertThat(fixture.access().grants(target.id(), false)).usingRecursiveComparison().isEqualTo(grants);
    }

    @Test @TestCaseId("TC-UI-USR-2FA-003")
    public void cancellationKeepsExistingAuthenticator() {
        var target = fixture.createAccount();
        String secret = enroll(target);
        var before = fixture.profile(target);
        UsersAdminPage users = adminProfile(target);
        AtomicInteger requests = new AtomicInteger();
        String path = ApiEndpointDefinition.USER_POST_RESET_MFA.getPath(target.id());
        page.onRequest(request -> {
            if (request.method().equals("POST") && request.url().endsWith(path)) requests.incrementAndGet();
        });
        users.requestMfaReset();
        users.attachScreenshot("TC-UI-USR-2FA-003 — cancellation available");
        users.cancelMfaReset();
        page.reload();
        users.waitForUserDetailLoaded(target.username());
        assertThat(requests.get()).as("Cancel sends no reset request").isZero();
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(target.username(), target.password(), false);
            assertThat(login.otpRequired()).isTrue();
            login.submitOtp(secret);
            login.assertAuthenticatedAs(target.username());
        }
        assertThat(fixture.profile(target)).usingRecursiveComparison().ignoringFields("lastActivityAt").isEqualTo(before);
    }

    @Test @TestCaseId("TC-UI-USR-2FA-004")
    public void readOnlyUserCannotSeeResetButton() {
        var viewer = fixture.createAccount();
        var target = fixture.createAccount();
        fixture.access().ensureGrants(viewer.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        injectWorkspaceView(viewer.username(), "all");
        injectSessionCookies(getPlaywrightSessionProvider().getSession(viewer.username(), viewer.password()), sessionCookieDomain());
        UsersAdminPage users = new UsersAdminPage(page).openUser(target.id(), target.username());
        users.attachScreenshot("TC-UI-USR-2FA-004 — read-only profile");
        assertThat(users.isMfaResetButtonVisible()).isFalse();
    }
}
