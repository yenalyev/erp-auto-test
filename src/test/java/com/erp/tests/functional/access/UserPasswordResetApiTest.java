package com.erp.tests.functional.access;

import com.erp.annotations.TestCaseId;
import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.PasswordResetFixture;
import com.erp.models.access.GrantScopeKind;
import com.erp.pages.PasswordResetLoginPage;
import com.erp.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.*;

import static com.erp.pages.PasswordResetLoginPage.Outcome.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Administration")
@Feature("Скидання пароля")
@Test(groups = "password-reset")
public class UserPasswordResetApiTest extends BaseTest {
    private PasswordResetFixture fixture;

    @BeforeClass(alwaysRun = true)
    @Override public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new PasswordResetFixture(testContext, apiExecutor, getPlaywrightSessionProvider());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupResetUsers() {
        apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);
        if (fixture != null) fixture.cleanup();
    }

    @Test(groups = "password-reset-permissions") @TestCaseId("TC-USR-RESET-001")
    @Description("Клієнт надсилає POST /users/{id}/reset-password без body. 24 згенеровані паролі не містять l,I,1,O,0; профіль, grants і контрольний користувач незмінні. Вибірка не доводить алфавіт усіх майбутніх паролів.")
    public void generatedAlphabetAndIsolation() {
        var target = fixture.createAccount();
        var sibling = fixture.createAccount();
        fixture.access().ensureGrants(target.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        var before = fixture.profile(target);
        var grants = fixture.access().grants(target.id(), false);
        var other = fixture.profile(sibling);
        Allure.step("Перевірити алфавіт 24 результатів скидання без запису паролів у докази", () -> {
            for (int i = 0; i < 24; i++) {
                String password = fixture.reset(target).getPassword();
                assertThat(password.chars().noneMatch(c -> "lI1O0".indexOf(c) >= 0))
                        .as("Sample %s excludes ambiguous characters (value omitted)", i + 1).isTrue();
            }
        });
        assertThat(fixture.profile(target)).usingRecursiveComparison().isEqualTo(before);
        assertThat(fixture.access().grants(target.id(), false)).usingRecursiveComparison().isEqualTo(grants);
        assertThat(fixture.profile(sibling)).usingRecursiveComparison().isEqualTo(other);
        assertLogin(sibling, sibling.password(), AUTHENTICATED);
    }

    @Test @TestCaseId("TC-USR-RESET-002")
    @Description("POST reset без body; старий пароль відхилений; тимчасовий веде до UPDATE_PASSWORD, без ERP-сесії; mismatch відхилений. Після заміни новий працює, тимчасовий і старий — ні. Кожна спроба в новому browser context.")
    public void mandatoryChangeAndSingleUse() {
        var target = fixture.createAccount();
        String temporary = fixture.reset(target).getPassword();
        assertLogin(target, target.password(), REJECTED);
        String permanent = "Changed!Aa9" + UUID.randomUUID();
        Allure.step("Обов'язкова заміна й валідація підтвердження", () -> {
            try (var login = new PasswordResetLoginPage(getPlaywrightSessionProvider().getBrowser())) {
                assertThat(login.login(target.username(), temporary)).isEqualTo(CHANGE_REQUIRED);
                login.assertNoErpSession();
                login.attachScreenshot("TC-USR-RESET-002 — mandatory password change");
                login.changePassword(permanent, permanent + "different");
                login.assertMismatchRejected();
                login.changePassword(permanent, permanent);
                login.assertAuthenticatedAs(target.username());
            }
        });
        assertLogin(target, temporary, REJECTED);
        assertLogin(target, target.password(), REJECTED);
        assertLogin(target, permanent, AUTHENTICATED);
    }

    @Test @TestCaseId("TC-USR-RESET-003")
    public void secondResetInvalidatesFirstTemporaryPassword() {
        var target = fixture.createAccount();
        String first = fixture.reset(target).getPassword();
        String second = fixture.reset(target).getPassword();
        assertThat(!second.equals(first)).as("Consecutive resets generate different values").isTrue();
        assertLogin(target, first, REJECTED);
        assertLogin(target, second, CHANGE_REQUIRED);
    }

    @Test(groups = {"password-reset-permissions", "password-reset-authorization"}) @TestCaseId("TC-USR-RESET-004")
    @Description("Ізольований актор має лише users.read без user.update. Прямий POST повертає 403; ANONYMOUS — 401. Пароль і профіль цілі незмінні.")
    public void readOnlyAndAnonymousCannotReset() {
        var target = fixture.createAccount();
        var viewer = fixture.createAccount();
        var before = fixture.profile(target);
        fixture.access().ensureGrants(viewer.id(), List.of(), List.of("users.read"), GrantScopeKind.ALL, null);
        apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR, viewer.username(), viewer.password());
        Allure.step("Прямі запити без права зміни користувача", () -> {
            var denied = apiExecutor.execute(ApiEndpointDefinition.USER_POST_RESET_PASSWORD,
                    UserRole.DYNAMIC_GLOBAL_ACTOR, null, target.id());
            assertThat(denied.statusCode()).isEqualTo(403);
            assertThat(!denied.asString().contains("\"password\""))
                    .as("Denied response does not return credentials").isTrue();
            var anonymous = apiExecutor.execute(ApiEndpointDefinition.USER_POST_RESET_PASSWORD,
                    UserRole.ANONYMOUS, null, target.id());
            assertThat(anonymous.statusCode()).isEqualTo(401);
        });
        assertThat(fixture.profile(target)).usingRecursiveComparison().isEqualTo(before);
        assertLogin(target, target.password(), AUTHENTICATED);
    }

    @Test @TestCaseId("TC-USR-RESET-005")
    public void unknownUserDoesNotChangeExistingUser() {
        var control = fixture.createAccount();
        var before = fixture.profile(control);
        var response = apiExecutor.execute(ApiEndpointDefinition.USER_POST_RESET_PASSWORD,
                UserRole.ADMIN, null, UUID.randomUUID().toString());
        assertThat(response.statusCode()).as("Unknown user has a controlled client error").isBetween(400, 499);
        assertThat(response.jsonPath().getString("password")).isNull();
        assertThat(fixture.profile(control)).usingRecursiveComparison().isEqualTo(before);
        assertLogin(control, control.password(), AUTHENTICATED);
    }

    private record Attempt(long start, long end, io.restassured.response.Response response) { }

    @Test @TestCaseId("TC-USR-RESET-006")
    @Description("Два попередньо авторизовані клієнти скидають пароль однієї цілі через barrier. Інтервали HTTP перекриваються; рівно один із повернутих паролів придатний, контрольний профіль та пароль незмінні. Це не доказ перекриття транзакцій сервера.")
    public void concurrentResetsLeaveOneUsableCredential() throws Exception {
        var target = fixture.createAccount();
        var sibling = fixture.createAccount();
        var before = fixture.profile(target);
        var other = fixture.profile(sibling);
        var clients = List.of(new ApiExecutor(new SessionClient(), authService),
                new ApiExecutor(new SessionClient(), authService));
        for (var client : clients) {
            assertThat(client.execute(ApiEndpointDefinition.USER_GET_ME, UserRole.ADMIN).statusCode()).isEqualTo(200);
        }
        CyclicBarrier barrier = new CyclicBarrier(2);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        List<Attempt> attempts;
        try {
            var futures = clients.stream().map(client -> pool.submit(() -> {
                barrier.await(15, TimeUnit.SECONDS);
                long start = System.nanoTime();
                var response = client.execute(ApiEndpointDefinition.USER_POST_RESET_PASSWORD,
                        UserRole.ADMIN, null, target.id());
                return new Attempt(start, System.nanoTime(), response);
            })).toList();
            attempts = List.of(futures.get(0).get(90, TimeUnit.SECONDS), futures.get(1).get(90, TimeUnit.SECONDS));
        } finally {
            pool.shutdownNow();
            assertThat(pool.awaitTermination(90, TimeUnit.SECONDS)).as("HTTP workers stopped before cleanup").isTrue();
        }
        var a = attempts.get(0); var b = attempts.get(1);
        Allure.addAttachment("Concurrent HTTP intervals (monotonic ns)",
                a.start() + ".." + a.end() + " HTTP " + a.response().statusCode() + "\n"
                        + b.start() + ".." + b.end() + " HTTP " + b.response().statusCode());
        assertThat(Math.max(a.start(), b.start()) < Math.min(a.end(), b.end())).as("HTTP overlap").isTrue();
        for (var attempt : attempts) assertThat(attempt.response().statusCode()).isIn(200, 409);
        var passwords = attempts.stream().filter(attempt -> attempt.response().statusCode() == 200)
                .map(attempt -> attempt.response().jsonPath().getString("password")).toList();
        assertThat(passwords.isEmpty()).as("At least one reset succeeds").isFalse();
        assertThat(passwords.stream().allMatch(p -> p != null && !p.isBlank())).isTrue();
        assertThat(passwords.stream().distinct().count()).isEqualTo(passwords.size());
        int usable = 0;
        for (String password : passwords) {
            try (var login = new PasswordResetLoginPage(getPlaywrightSessionProvider().getBrowser())) {
                var outcome = login.login(target.username(), password);
                assertThat(outcome).isIn(REJECTED, CHANGE_REQUIRED);
                if (outcome == CHANGE_REQUIRED) { usable++; login.assertNoErpSession(); }
            }
        }
        assertThat(usable).as("Exactly one current temporary credential").isEqualTo(1);
        assertThat(fixture.profile(target)).usingRecursiveComparison().isEqualTo(before);
        assertThat(fixture.profile(sibling)).usingRecursiveComparison().isEqualTo(other);
        assertLogin(sibling, sibling.password(), AUTHENTICATED);
    }

    private void assertLogin(PasswordResetFixture.Account account, String password,
                             PasswordResetLoginPage.Outcome expected) {
        Allure.step("Нова сесія: очікуваний результат входу " + expected, () -> {
            try (var login = new PasswordResetLoginPage(getPlaywrightSessionProvider().getBrowser())) {
                assertThat(login.login(account.username(), password)).isEqualTo(expected);
                if (expected == AUTHENTICATED) login.assertAuthenticatedAs(account.username());
                if (expected == CHANGE_REQUIRED) login.assertNoErpSession();
            }
        });
    }
}
