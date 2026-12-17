package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageProviderFixture;
import com.erp.pages.StorageProviderPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Master Data") @Feature("Локації — джерело постачання")
public class StorageProviderUiTest extends BaseUITest {
    private StorageProviderFixture data;

    @BeforeMethod(alwaysRun = true)
    public void arrangeProviderUi() {
        data = new StorageProviderFixture(testContext, apiExecutor); data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.target.getId());
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupProviderUi() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-LOC-PROVIDER-UI-001")
    public void adminEditsAndClearsWithReload() {
        long id = data.target.getId(); var before = data.payload(id); before.remove("provider");
        var form = new StorageProviderPage(page).open(id); form.expectValue("Не обрано");
        for (String provider : new String[]{"GOVERNMENT", "ARSENAL", ""}) {
            String label = switch (provider) { case "GOVERNMENT" -> "МОУ"; case "ARSENAL" -> "АРСЕНАЛ"; default -> "Не обрано"; };
            if (provider.isEmpty()) form.clear(); else form.choose(provider);
            form.expectValue(label);
            form.attachScreenshot("TC-LOC-PROVIDER-UI-001 — selected " + label);
            form.save(id);
            assertThat(data.raw(id).get("provider")).isEqualTo(provider.isEmpty() ? null : provider);
            form.open(id); form.expectValue(label); page.reload(); form.expectValue(label);
            form.attachScreenshot("TC-LOC-PROVIDER-UI-001 — persisted after reload " + label);
            var unchanged = data.payload(id); unchanged.remove("provider"); assertThat(unchanged).isEqualTo(before);
            data.assertIsolation();
        }
    }

    @Test @TestCaseId("TC-LOC-PROVIDER-UI-002")
    public void cancelDoesNotPersistProvider() {
        long id = data.target.getId(); data.set(id, "GOVERNMENT"); var before = data.raw(id);
        var form = new StorageProviderPage(page).open(id); form.expectValue("МОУ");
        form.choose("ARSENAL"); form.expectValue("АРСЕНАЛ");
        form.attachScreenshot("TC-LOC-PROVIDER-UI-002 — unsaved ARSENAL");
        form.cancel(); form.open(id); form.expectValue("МОУ");
        form.attachScreenshot("TC-LOC-PROVIDER-UI-002 — cancel restored МОУ");
        assertThat(data.raw(id)).isEqualTo(before); data.assertIsolation();
    }
}
