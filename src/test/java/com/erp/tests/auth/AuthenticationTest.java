package com.erp.tests.auth;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.fixtures.UserFixture;
import com.erp.tests.BaseTest;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@Epic("Authentication & Authorization")
@Feature("User Authentication")
public class AuthenticationTest extends BaseTest {

    @Test(priority = 1)
    @TestCaseId("TC-AUTH-001")
    @Story("REQ-AUTH-001: Successful Login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Remote: Playwright session (JSESSIONID). Local/Testcontainers: Keycloak JWT.")
    public void testSuccessfulLogin() {
        String username = ConfigProvider.getAuthUsername();
        String password = ConfigProvider.getAuthPassword();
        log.info("🔐 Testing login for user: {}", username);

        if (getPlaywrightSessionProvider() != null) {
            Map<String, String> cookies = authService.getSessionForUser(username, password);
            assertThat(cookies)
                    .as("Session cookies after login")
                    .isNotEmpty();
            assertThat(cookies)
                    .as("JSESSIONID after OAuth2 browser flow")
                    .containsKey("JSESSIONID");
            assertThat(cookies.get("JSESSIONID"))
                    .as("JSESSIONID value")
                    .isNotBlank();
            Allure.parameter("Auth mode", "session");
            Allure.parameter("Username", username);
            log.info("✅ Session login successful");
            return;
        }

        String token = getAuthToken();
        assertThat(token)
                .as("JWT token should not be null")
                .isNotNull();
        assertThat(token)
                .as("JWT should start with eyJ")
                .startsWith("eyJ");
        assertThat(token.split("\\."))
                .as("JWT should have 3 parts")
                .hasSize(3);

        Allure.parameter("Auth mode", "JWT");
        Allure.parameter("Username", username);
        log.info("✅ JWT login successful");
    }

    @Test(priority = 2)
    @TestCaseId("TC-AUTH-002")
    @Story("REQ-AUTH-002: Failed Login - Invalid Credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Create a fresh user through the admin API, verify that login rejects a generated wrong password, then deactivate the user.")
    public void testFailedLoginInvalidPassword() {
        UserFixture users = new UserFixture(testContext, apiExecutor);
        log.info("🔐 Testing login with invalid password");

        try {
            String username = users.createTestUser("auth-invalid-password").getUsername();
            assertLoginWithWrongCredentialsRejected(username, "Wrong-password-" + UUID.randomUUID());
        } finally {
            users.deactivateTrackedUsers();
        }
    }

    @Test(priority = 3)
    @TestCaseId("TC-AUTH-003")
    @Story("REQ-AUTH-002: Failed Login - Invalid Credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Generate a unique username without creating an account and verify that its login attempt is rejected.")
    public void testFailedLoginNonExistentUser() {
        log.info("🔐 Testing login with non-existent user");
        assertLoginWithWrongCredentialsRejected(
                "autotest-absent-" + UUID.randomUUID(), "Wrong-password-" + UUID.randomUUID());
    }

    private void assertLoginWithWrongCredentialsRejected(String username, String password) {
        try {
            if (getPlaywrightSessionProvider() != null) {
                authService.getSessionForUser(username, password);
            } else {
                authService.getAccessToken(username, password);
            }
            assertThat(false).as("Should throw exception for invalid credentials").isTrue();
        } catch (RuntimeException e) {
            assertLoginRejected(e);
            log.info("✅ Invalid credentials correctly rejected");
        }
    }

    /** Playwright rejects via /users/me 401; Keycloak token grant uses "authentication failed". */
    private static void assertLoginRejected(RuntimeException e) {
        String message = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
        assertThat(message)
                .as("Expected login rejection, got: %s", e.getMessage())
                .satisfiesAnyOf(
                        m -> assertThat(m).contains("authentication failed"),
                        m -> assertThat(m).contains("failed api check"),
                        m -> assertThat(m).contains("keycloak login failed"),
                        m -> assertThat(m).contains("status 401"));
    }

    @Test(priority = 4)
    @TestCaseId("TC-AUTH-004")
    @Story("REQ-AUTH-005: All Endpoints Require Authentication")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify GET /api/v1/users/me returns 401 when no session cookie or Bearer token")
    public void testEndpointWithoutToken() {
        log.info("🔒 Testing /users/me without authentication");

        Response response = given()
                .baseUri(ConfigProvider.getBackendUrl())
                .contentType("application/json")
                .when()
                .get(ApiEndpointDefinition.USER_GET_ME.getPath())
                .then()
                .extract()
                .response();

        assertThat(response.statusCode())
                .as("Unauthenticated request to /users/me should return 401")
                .isEqualTo(401);

        log.info("✅ Unauthenticated request correctly rejected with 401");
    }

    @Test(priority = 5)
    @TestCaseId("TC-AUTH-005")
    @Story("REQ-AUTH-005: All Endpoints Require Authentication")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify GET /api/v1/users/me returns 401 when invalid Bearer token provided")
    public void testEndpointWithInvalidToken() {
        String invalidToken = "invalid.jwt.token";
        log.info("🔒 Testing /users/me with invalid Bearer token");

        Response response = given()
                .baseUri(ConfigProvider.getBackendUrl())
                .header("Authorization", "Bearer " + invalidToken)
                .contentType("application/json")
                .when()
                .get(ApiEndpointDefinition.USER_GET_ME.getPath())
                .then()
                .extract()
                .response();

        assertThat(response.statusCode())
                .as("Invalid Bearer token on /users/me should return 401")
                .isEqualTo(401);

        log.info("✅ Invalid token correctly rejected with 401");
    }

    @Test(priority = 6)
    @TestCaseId("TC-AUTH-006")
    @Story("REQ-AUTH-005: All Endpoints Require Authentication")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Після browser OAuth (Playwright на remote; RestAssured form flow локально)
            cookie-сесія JSESSIONID приймається GET /api/v1/users/me без Authorization: Bearer.
            """)
    public void testEndpointWithValidSession() {
        String username = ConfigProvider.getAuthUsername();
        String password = ConfigProvider.getAuthPassword();
        log.info("🌐 Browser OAuth → session cookies, then GET /users/me without Bearer");

        Map<String, String> sessionCookies = getPlaywrightSessionProvider() != null
                ? authService.getSessionForUser(username, password)
                : authService.loginViaBrowserFlow(
                        username, password, ApiEndpointDefinition.USER_GET_ME.getPath());

        assertThat(sessionCookies)
                .as("JSESSIONID після browser OAuth")
                .containsKey("JSESSIONID");
        assertThat(sessionCookies.get("JSESSIONID"))
                .as("JSESSIONID value")
                .isNotBlank();

        Response response = given()
                .baseUri(ConfigProvider.getBackendUrl())
                .auth().none()
                .cookies(sessionCookies)
                .contentType("application/json")
                .when()
                .get(ApiEndpointDefinition.USER_GET_ME.getPath())
                .then()
                .extract()
                .response();

        assertThat(response.statusCode())
                .as("Authenticated session should return 200 from /users/me; body=%s", response.asString())
                .isEqualTo(200);
        assertThat(response.jsonPath().getString("username"))
                .as("Profile username")
                .isEqualTo(username);

        log.info("✅ Valid cookie session accepted — /users/me status={}", response.statusCode());
    }
}
