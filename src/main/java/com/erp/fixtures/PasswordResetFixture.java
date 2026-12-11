package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.user.UserDataFactory;
import com.erp.enums.UserRole;
import com.erp.models.request.UserRequest;
import com.erp.models.response.OneTimeUserCredentialsResponse;
import com.erp.models.response.UserModelResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.validators.SchemaRegistry;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/** Global user administration needs no location fixtures or configured location IDs. */
public final class PasswordResetFixture {
    private final ApiExecutor executor;
    private final UserFixture users;
    private final AccessFixture access;
    private final PlaywrightSessionProvider browser;
    private final List<String> ids = new ArrayList<>();

    public PasswordResetFixture(TestContext context, ApiExecutor executor, PlaywrightSessionProvider browser) {
        this.executor = executor;
        this.users = new UserFixture(context, executor);
        this.access = new AccessFixture(context, executor);
        this.browser = browser;
    }

    public record Account(String id, String username, String password) {
        @Override public String toString() { return "Account[id=" + id + ", username=" + username + "]"; }
    }

    public Account createAccount() {
        return Allure.step("Створити ізольованого користувача й встановити початковий пароль", () -> {
            String marker = UUID.randomUUID().toString().replace("-", "");
            String username = "autotest-reset-" + marker.substring(0, 16);
            UserRequest request = UserDataFactory.testProfile(username).firstName("Reset").lastName("Autotest").build();
            Response response = executor.execute(ApiEndpointDefinition.USER_POST_CREATE, UserRole.ADMIN, request);
            assertThat(response.statusCode()).as("Create isolated user").isEqualTo(200);
            OneTimeUserCredentialsResponse credentials = response.as(OneTimeUserCredentialsResponse.class);
            String id = credentials.getUserId();
            assertThat(id).isNotBlank();
            users.trackForCleanup(id);
            ids.add(id);
            SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.USER_POST_CREATE);
            String permanent = "Reset!Aa9" + marker;
            browser.bootstrapPermanentPassword(username, credentials.getPassword(), permanent);
            return new Account(id, username, permanent);
        });
    }

    public UserModelResponse profile(Account account) { return users.getUser(UserRole.ADMIN, account.id()); }
    public AccessFixture access() { return access; }

    public OneTimeUserCredentialsResponse reset(Account account) {
        Response response = executor.execute(ApiEndpointDefinition.USER_POST_RESET_PASSWORD,
                UserRole.ADMIN, null, account.id());
        assertThat(response.statusCode()).as("Reset password HTTP status").isEqualTo(200);
        SchemaRegistry.validateIfSuccess(response, ApiEndpointDefinition.USER_POST_RESET_PASSWORD);
        OneTimeUserCredentialsResponse credentials = response.as(OneTimeUserCredentialsResponse.class);
        assertThat(credentials.getUserId()).isEqualTo(account.id());
        assertThat(credentials.getUsername()).isEqualTo(account.username());
        assertThat(credentials.getPassword() != null && !credentials.getPassword().isBlank())
                .as("Generated password is nonempty (value omitted)").isTrue();
        return credentials;
    }

    public void cleanup() {
        Allure.step("Cleanup: деактивувати лише створені профілі й перевірити повторним GET", () -> {
            users.deactivateTrackedUsers();
            for (String id : ids) {
                assertThat(users.getUser(UserRole.ADMIN, id).isEnabled()).as("User %s disabled", id).isFalse();
                assertThat(access.grants(id, false)).as("User %s has no active grants", id).isEmpty();
            }
            ids.clear();
        });
    }
}
