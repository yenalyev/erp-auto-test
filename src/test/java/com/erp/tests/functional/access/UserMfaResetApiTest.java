package com.erp.tests.functional.access;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.PasswordResetFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.pages.MfaLoginPage;
import com.erp.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Administration")
@Feature("Скинути 2FA")
@Test(groups = "mfa-reset")
public class UserMfaResetApiTest extends BaseTest {
    private PasswordResetFixture fixture;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new PasswordResetFixture(testContext, apiExecutor, getPlaywrightSessionProvider());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupMfaUsers() {
        apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);
        try { if (fixture != null) fixture.cleanup(); }
        finally { MfaLoginPage.clearUsedCodeState(); }
    }

    @Test @TestCaseId("TC-USR-2FA-001")
    @Description("POST reset-mfa без body двічі для користувача без TOTP. Не змінює профіль, grants або контрольний профіль. Не є доказом видалення налаштованого TOTP чи контракту входу без OTP.")
    public void repeatedResetWithoutOtpPreservesProfilesAndCredentials() {
        var target = fixture.createAccount();
        var control = fixture.createAccount();
        fixture.access().ensureGrants(target.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        var before = fixture.profile(target);
        var sibling = fixture.profile(control);
        var grants = fixture.access().grants(target.id(), false);
        Allure.step("Двічі скинути 2FA без налаштованого OTP", () -> {
            for (int i = 0; i < 2; i++) {
                var response = apiExecutor.execute(ApiEndpointDefinition.USER_POST_RESET_MFA, UserRole.ADMIN, null, target.id());
                assertThat(response.statusCode()).isEqualTo(200);
                assertThat(response.asString()).isBlank();
            }
        });
        assertThat(fixture.profile(target)).usingRecursiveComparison().isEqualTo(before);
        assertThat(fixture.profile(control)).usingRecursiveComparison().isEqualTo(sibling);
        assertThat(fixture.access().grants(target.id(), false)).usingRecursiveComparison().isEqualTo(grants);
    }

    @Test @TestCaseId("TC-USR-2FA-002")
    public void readOnlyAndAnonymousResetAreDenied() {
        var target = fixture.createAccount();
        var viewer = fixture.createAccount();
        fixture.access().ensureGrants(viewer.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        String secret;
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(target.username(), target.password(), true);
            secret = login.enrollmentSecret();
            login.submitEnrollment(secret);
            login.assertAuthenticatedAs(target.username());
        }
        var before = fixture.profile(target);
        var grants = fixture.access().grants(target.id(), false);
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, viewer.username(), viewer.password());
        Allure.step("Без users.update прямий API відхиляє reset; анонімний запит теж відхилено", () -> {
            assertThat(apiExecutor.execute(ApiEndpointDefinition.USER_POST_RESET_MFA,
                    UserRole.DYNAMIC_GLOBAL_ACTOR, null, target.id()).statusCode()).isEqualTo(403);
            assertThat(apiExecutor.execute(ApiEndpointDefinition.USER_POST_RESET_MFA,
                    UserRole.ANONYMOUS, null, target.id()).statusCode()).isEqualTo(401);
        });
        assertThat(fixture.profile(target)).usingRecursiveComparison().isEqualTo(before);
        assertThat(fixture.access().grants(target.id(), false)).usingRecursiveComparison().isEqualTo(grants);
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(target.username(), target.password(), false);
            assertThat(login.otpRequired()).as("Denied reset preserves configured 2FA").isTrue();
            login.submitOtp(secret);
            login.assertAuthenticatedAs(target.username());
        }
    }

    @Test @TestCaseId("TC-USR-2FA-003")
    public void unknownUserReturnsControlledError() {
        var target = fixture.createAccount();
        var before = fixture.profile(target);
        var response = apiExecutor.execute(ApiEndpointDefinition.USER_POST_RESET_MFA,
                UserRole.ADMIN, null, UUID.randomUUID().toString());
        assertThat(response.statusCode()).as("Unknown ID is a controlled client error").isBetween(400, 499);
        assertThat(fixture.profile(target)).usingRecursiveComparison().isEqualTo(before);
    }

    private record Attempt(Instant startedAt, Instant completedAt, long start, long end, int status) { }

    @Test @TestCaseId("TC-USR-2FA-004")
    @Description("Два прогріті API клієнти через barrier скидають той самий TOTP. Перекриття HTTP, лише успіх/контрольований конфлікт, наступний вхід вимагає enrollment, контрольний профіль незмінний. Перекриття транзакцій сервера цим не доведено.")
    public void concurrentResetsKeepMandatoryEnrollment() throws Exception {
        var target = fixture.createAccount();
        var control = fixture.createAccount();
        fixture.access().ensureGrants(target.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        fixture.access().ensureGrants(control.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(target.username(), target.password(), true);
            login.submitEnrollment(login.enrollmentSecret());
            login.assertAuthenticatedAs(target.username());
        }
        var before = fixture.profile(target);
        var other = fixture.profile(control);
        var targetGrants = fixture.access().grants(target.id(), false);
        var controlGrants = fixture.access().grants(control.id(), false);
        var clients = List.of(new ApiExecutor(new SessionClient(), authService), new ApiExecutor(new SessionClient(), authService));
        for (var client : clients) {
            assertThat(client.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN).statusCode()).isEqualTo(200);
        }
        var barrier = new CyclicBarrier(2);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        List<Attempt> attempts;
        try {
            var futures = clients.stream().map(client -> pool.submit(() -> {
                barrier.await(15, TimeUnit.SECONDS);
                Instant startedAt = Instant.now();
                long start = System.nanoTime();
                int status = client.execute(ApiEndpointDefinition.USER_POST_RESET_MFA, UserRole.ADMIN, null, target.id()).statusCode();
                long end = System.nanoTime();
                return new Attempt(startedAt, Instant.now(), start, end, status);
            })).toList();
            attempts = List.of(futures.get(0).get(90, TimeUnit.SECONDS), futures.get(1).get(90, TimeUnit.SECONDS));
        } finally {
            pool.shutdownNow();
            assertThat(pool.awaitTermination(90, TimeUnit.SECONDS)).as("Workers stopped before cleanup").isTrue();
        }
        var a = attempts.get(0); var b = attempts.get(1);
        Allure.addAttachment("Concurrent reset HTTP intervals (UTC and monotonic ns)", a.toString() + "\n" + b);
        assertThat(Math.max(a.start(), b.start()) < Math.min(a.end(), b.end())).as("HTTP requests overlap").isTrue();
        // Inspect persisted security state even if a response exposed an uncontrolled server error.
        try (var login = new MfaLoginPage(getPlaywrightSessionProvider().getBrowser())) {
            login.login(target.username(), target.password(), false);
            assertThat(login.configurationRequired()).as("Concurrent reset preserves mandatory setup").isTrue();
            login.assertNoErpSession();
        }
        assertThat(fixture.profile(target)).usingRecursiveComparison().ignoringFields("lastActivityAt").isEqualTo(before);
        assertThat(fixture.profile(control)).usingRecursiveComparison().isEqualTo(other);
        assertThat(fixture.access().grants(target.id(), false)).usingRecursiveComparison().isEqualTo(targetGrants);
        assertThat(fixture.access().grants(control.id(), false)).usingRecursiveComparison().isEqualTo(controlGrants);
        for (var attempt : attempts) assertThat(attempt.status())
                .as("Concurrent reset must succeed or return a controlled conflict; attempts: %s", attempts)
                .isIn(200, 409);
        assertThat(attempts.stream().anyMatch(attempt -> attempt.status() == 200))
                .as("At least one concurrent reset succeeds").isTrue();
    }
}
