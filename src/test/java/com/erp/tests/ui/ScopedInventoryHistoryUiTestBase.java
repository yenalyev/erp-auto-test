package com.erp.tests.ui;

import com.erp.fixtures.UserFixture;
import org.testng.annotations.AfterClass;

import java.util.List;

/** Allows closed-history tests to exercise the selected workspace with a read-only session. */
abstract class ScopedInventoryHistoryUiTestBase extends BaseUITest {
    private UserFixture users;
    private UserFixture.BusinessActor viewer;

    protected void prepareHistoryViewer() {
        users = new UserFixture(testContext, apiExecutor);
        viewer = users.createPermissionActor(getPlaywrightSessionProvider(),
                List.of("Адміністратор: перегляд"), List.of());
    }

    protected void enterHistoryWorkspace(long storageId) {
        injectSessionCookies(authService.getSessionForUser(viewer.username(), viewer.password()),
                sessionCookieDomain());
        injectWorkspaceView(viewer.username(), storageId);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupHistoryViewer() {
        if (users != null) {
            users.deactivateTrackedUsers();
        }
    }
}
