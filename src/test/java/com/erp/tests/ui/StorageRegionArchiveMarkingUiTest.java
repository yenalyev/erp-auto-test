package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RegionArchiveMarkingFixture;
import com.erp.pages.RegionArchiveMarkingPage;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Master Data") @Feature("Storage regions") @Story("Archive marking")
public class StorageRegionArchiveMarkingUiTest extends BaseUITest {
    private RegionArchiveMarkingFixture fixture;
    @BeforeMethod(alwaysRun = true)
    public void prepareMarking() {
        fixture = new RegionArchiveMarkingFixture(testContext, apiExecutor);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectAllLocationsView(UserRole.ADMIN);
    }
    @AfterMethod(alwaysRun = true)
    public void cleanupMarking() { if (fixture != null) fixture.cleanup(); }

    private void syncUiSession() {
        // API arrange can refresh an expired session; use its current cookies before UI navigation.
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @Test @TestCaseId("TC-RAM-UI-001")
    @Description("Погоджене правило: архівна локація приглушена без перекреслення, бейдж Неактивна. KEEP_ALL, UI фільтр/reset/reload та активний контроль.")
    public void archivedLocationsAreMarked() { verifyArchived("locations", "TC-RAM-UI-001"); }
    @Test @TestCaseId("TC-RAM-UI-002")
    @Description("Учасники є локаціями: реальний клік вкладки, фільтр/reset/reload; приглушена назва без перекреслення та бейдж Неактивна.")
    public void archivedMembersAreMarked() { verifyArchived("members", "TC-RAM-UI-002"); }
    @Test @TestCaseId("TC-RAM-UI-003")
    @Description("Погоджено 25.11.2026: RESOURCES регіон, archive, GET; архівний ресурс приглушений без перекреслення з бейджем Неактивний; активний контроль без маркування, UI пошук/reset/reload.")
    public void archivedResourcesAreMarked() { verifyArchived("resources", "TC-RAM-UI-003"); }

    private void verifyArchived(String type, String tc) {
        var s = fixture.arrange(type);
        var view = new RegionArchiveMarkingPage(page); var softly = new SoftAssertions();
        syncUiSession(); view.open(s); view.attachScreenshot(tc + " — два активні записи до архівації");
        view.checkAppearance(softly, s.type(), s.targetName(), false, "active target before archive");
        view.checkAppearance(softly, s.type(), s.controlName(), false, "active control before archive");
        fixture.setActive(s, false);
        syncUiSession(); view.open(s); view.attachScreenshot(tc + " — архівний та активний записи");
        view.checkAppearance(softly, s.type(), s.targetName(), true, "initial");
        view.checkAppearance(softly, s.type(), s.controlName(), false, "control");
        view.filter(s); view.attachScreenshot(tc + " — пошук архівного запису");
        view.checkAppearance(softly, s.type(), s.targetName(), true, "filtered");
        view.reset(s); view.checkAppearance(softly, s.type(), s.targetName(), true, "reset");
        view.reload(s); view.checkAppearance(softly, s.type(), s.targetName(), true, "reload");
        view.checkAppearance(softly, s.type(), s.controlName(), false, "control after reload");
        view.attachScreenshot(tc + " — архівний та активний записи після reload");
        assertThat(fixture.ids(s)).containsExactlyInAnyOrder(s.target(), s.control());
        fixture.assertActive(s, s.target(), false); fixture.assertActive(s, s.control(), true);
        softly.assertAll();
    }
    @DataProvider public Object[][] lists() { return new Object[][]{{"locations"}, {"members"}, {"resources"}}; }
    @Test(dataProvider="lists") @TestCaseId("TC-RAM-UI-004")
    public void restorationKeepsMembershipAndActiveAppearance(String type) {
        var s = fixture.arrange(type); var before = fixture.rows(s);
        var view = new RegionArchiveMarkingPage(page); var softly = new SoftAssertions();
        syncUiSession(); view.open(s); view.checkAppearance(softly, s.type(), s.targetName(), false, "before archive");
        fixture.setActive(s, false); fixture.setActive(s, true);
        assertThat(fixture.rows(s)).containsExactlyInAnyOrderElementsOf(before);
        syncUiSession(); view.reload(s); view.attachScreenshot("TC-RAM-UI-004 — " + type + " після відновлення");
        view.checkAppearance(softly, s.type(), s.targetName(), false, "restored");
        view.checkAppearance(softly, s.type(), s.controlName(), false, "unchanged control"); softly.assertAll();
    }
    @Test(dataProvider="lists") @TestCaseId("TC-RAM-UI-005")
    public void archivedRowsRemainRemovable(String type) {
        var s = fixture.arrange(type); fixture.setActive(s, false); var before = fixture.rows(s);
        var view = new RegionArchiveMarkingPage(page); syncUiSession(); view.open(s);
        view.attachScreenshot("TC-RAM-UI-005 — " + type + " перед вилученням"); view.remove(s);
        assertThat(fixture.ids(s)).containsExactly(s.control());
        String key = type.equals("resources") ? "resourceId" : "storageId";
        assertThat(fixture.rows(s)).isEqualTo(before.stream().filter(x -> ((Number)x.get(key)).longValue()==s.control()).toList());
        fixture.assertActive(s, s.target(), false); fixture.assertActive(s, s.control(), true);
        view.attachScreenshot("TC-RAM-UI-005 — " + type + " контроль збережено");
    }
}
