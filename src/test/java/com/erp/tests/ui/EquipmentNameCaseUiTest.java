package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.EquipmentProvider;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentBulkEditFixture;
import com.erp.pages.EquipmentEditDialog;
import com.erp.pages.EquipmentListPage;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Майно")
@Feature("CPMA-6748 Регістр назви майна")
public class EquipmentNameCaseUiTest extends BaseUITest {
    private EquipmentBulkEditFixture fixture;

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (fixture != null) fixture.cleanup();
    }

    @Test
    @Story("Точна назва після оновлення сторінки")
    @Severity(SeverityLevel.CRITICAL)
    @TestCaseId("TC-EQU-CASE-UI-001")
    @Description("Картка → Редагувати → змінити тільки name → Зберегти (multipart PUT request). " +
            "Раніше після reload лишались DELTA та PHILIPS. Очікуються Delta та Philips у списку й GET.")
    public void reloadShowsEnteredNames() {
        fixture = new EquipmentBulkEditFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.data.targetId);
        String prefix = fixture.data.marker + "-";
        long delta = create("DELTA");
        long philips = create("PHILIPS");
        var control = fixture.snapshots(List.of(create("CONTROL")));
        var list = new EquipmentListPage(page).openForStorage(fixture.data.targetId);
        edit(list, delta, prefix + "DELTA", prefix + "Delta");
        assertThat(fixture.read(philips)).containsEntry("name", prefix + "PHILIPS");
        edit(list, philips, prefix + "PHILIPS", prefix + "Philips");
        Allure.step("Оновити сторінку й звірити обидва рядки та GET за ID", () -> {
            list.filterBySearch(fixture.data.marker);
            page.reload();
            list.waitForLoaded();
            assertThat(list.groupNameLabel(prefix + "CONTROL")).isVisible();
            list.attachScreenshot("TC-EQU-CASE-UI-001 — обидві назви після reload");
            assertThat(list.groupNameLabel(prefix + "Delta")).isVisible();
            assertThat(list.groupNameLabel(prefix + "Philips")).isVisible();
            assertThat(fixture.read(delta)).containsEntry("name", prefix + "Delta");
            assertThat(fixture.read(philips)).containsEntry("name", prefix + "Philips");
            fixture.assertUnchanged(control);
        });
    }

    private long create(String suffix) {
        return fixture.create(suffix, 1, EquipmentProvider.GOVERNMENT, false).getFirst();
    }

    private void edit(EquipmentListPage list, long id, String oldName, String newName) {
        list.openUnitDialog(oldName);
        var editor = new EquipmentEditDialog(page);
        editor.changeName(oldName, newName);
        editor.attachScreenshot("TC-EQU-CASE-UI-001 — перед збереженням " + newName);
        editor.save(id);
    }
}
