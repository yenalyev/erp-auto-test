package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ForBossReportFixture;
import com.erp.pages.ForBossReportPage;
import com.erp.utils.assertions.ForBossReportAssertions;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;

@Epic("Аналітика")
@Feature("Звіт для Шефа — тільки завершені переміщення")
@Story("Адміністратор: екран і Excel")
@Severity(SeverityLevel.CRITICAL)
public class ForBossReportUiTest extends BaseUITest {
    private ForBossReportFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new ForBossReportFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupBossData() { if (data != null) data.cleanup(); }

    @Test
    @TestCaseId("TC-BOSS-UI-001")
    @Description("Адмін відкриває /analytics/zvit-dlia-shefa за поточний місяць. "
            + "У власних даних FINISHED=3 БЧ/5 ініціаторів, CANCELLED=6/10, CREATED=9/15, "
            + "RETURNED=12/20, LOST=15/25; FINISHED попереднього місяця=21/35. "
            + "Перевіряємо показники на екрані відносно API snapshot до arrange, унікальний тип дії=3. "
            + "Розхідники: внесок 7.25+11.5=18.75; UI округлює загальний показник до цілого; "
            + "МОУ=13 та Інші=17 виключені. "
            + "Клієнт надсилає GET months=[YYYY-MM], без states.")
    public void adminSeesOnlyFinishedAmounts() {
        ForBossReportPage report = new ForBossReportPage(page).open(data.month);
        report.attachScreenshot("TC-BOSS-UI-001 — mixed relocation statuses, admin report");
        SoftAssertions softly = new SoftAssertions();
        Map<String, BigDecimal> totals = data.baseline(FOR_BOSS_TOTALS_GET, data.months(false));
        Map<String, BigDecimal> delta = data.expectedDelta(FOR_BOSS_TOTALS_GET, false);
        for (String field : ForBossReportAssertions.TOTAL_FIELDS) {
            softly.assertThat(report.total(field)).as("UI total %s", field)
                    .isEqualByComparingTo(totals.get(field).add(delta.getOrDefault(field, BigDecimal.ZERO))
                            .setScale(0, java.math.RoundingMode.HALF_UP));
        }
        for (String group : ForBossReportAssertions.GROUP_FIELDS) {
            BigDecimal ammoDelta = data.expectedDelta(FOR_BOSS_AMMO_GET, false).getOrDefault(group, BigDecimal.ZERO);
            BigDecimal initiatorDelta = data.expectedDelta(FOR_BOSS_INITIATORS_GET, false)
                    .getOrDefault(group, BigDecimal.ZERO);
            softly.assertThat(report.ammunitionGroup(group)).as("UI ammunition %s", group)
                    .isEqualByComparingTo(data.baseline(FOR_BOSS_AMMO_GET, data.months(false)).get(group)
                            .add(ammoDelta).setScale(0, java.math.RoundingMode.HALF_UP));
            softly.assertThat(report.initiatorGroup(group)).as("UI initiators %s", group)
                    .isEqualByComparingTo(data.baseline(FOR_BOSS_INITIATORS_GET, data.months(false)).get(group)
                            .add(initiatorDelta).setScale(0, java.math.RoundingMode.HALF_UP));
        }
        softly.assertThat(report.kindAmount(data.marker)).as("UI unique ammunition kind").isEqualByComparingTo("3");
        softly.assertAll();
    }

    @Test
    @TestCaseId("TC-BOSS-UI-002")
    @Description("Адмін відкриває звіт за поточний місяць та натискає «Експорт в Excel». "
            + "Клієнт GET export?months=YYYY-MM. У всіх чотирьох секціях XLSX і підсумках "
            + "враховані тільки 3 завершені БЧ, 5 ініціаторів та 18.75 розхідників двох категорій. "
            + "Сумарно інших виробів=23.75 включно з розхідниками; МОУ/Інші та попередній місяць виключені; "
            + "одержувача лише скасованої видачі немає.")
    public void adminDownloadsExcelWithOnlyFinishedAmounts() throws IOException {
        ForBossReportPage report = new ForBossReportPage(page).open(data.month);
        report.attachScreenshot("TC-BOSS-UI-002 — admin Excel export");
        data.assertExcel(report.downloadExcel(), false);
    }
}
