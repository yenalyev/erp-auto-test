package com.erp.tests.functional.analytics;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.ForBossReportFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;

@Epic("Аналітика")
@Feature("Звіт для Шефа — тільки завершені переміщення")
@Story("Адміністратор: скасовані переміщення не впливають на звіт")
@Severity(SeverityLevel.CRITICAL)
public class ForBossReportApiTest extends BaseFunctionalTest {
    private static final String SCENARIO = "Клієнт forBossApi надсилає GET з months=[YYYY-MM], без фільтра статусів. "
        + "Створюємо під admin БЧ та ініціатори Постачальник=ПМ Цукрарня, відправник у дереві Цукрарні, "
        + "одержувачі поза ним. Початковий запас готуємо інвентаризацією складу відправника. "
        + "FINISHED: 3 БЧ + 5 ініціаторів у поточному місяці; "
        + "21 + 35 у попередньому. CANCELLED: 6 + 10, CREATED: 9 + 15, RETURNED: 12 + 20, LOST: 15 + 25. "
        + "Перевіряємо точну різницю до/після для всіх рядків; сторонні показники незмінні. "
        + "Розхідники двох категорій: 7.25 + 11.5 у поточному місяці, 50.75 + 80.5 у попередньому; "
        + "ресурси постачальників МОУ=13 та Інші=17 (× factor) виключені. "
        + "Excel: Розхідники=18.75/150, Сумарно інших виробів=23.75/190, включно з розхідниками. "
        + "Регресії: тільки FINISHED; формула Excel має включати рядок Розхідники.";
    private ForBossReportFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        data = new ForBossReportFixture(testContext, apiExecutor);
        data.prepare();
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @DataProvider(name = "months")
    public Object[][] months() { return new Object[][] {{false}, {true}}; }

    @Test(dataProvider = "months")
    @TestCaseId("TC-BOSS-API-001")
    @Description(SCENARIO)
    public void totalsExcludeUnfinishedAndCancelled(boolean multiple) {
        data.assertReport(FOR_BOSS_TOTALS_GET, multiple);
    }

    @Test(dataProvider = "months")
    @TestCaseId("TC-BOSS-API-002")
    @Description(SCENARIO)
    public void ammunitionGroupsExcludeUnfinishedAndCancelled(boolean multiple) {
        data.assertReport(FOR_BOSS_AMMO_GET, multiple);
    }

    @Test(dataProvider = "months")
    @TestCaseId("TC-BOSS-API-003")
    @Description(SCENARIO)
    public void initiatorGroupsExcludeUnfinishedAndCancelled(boolean multiple) {
        data.assertReport(FOR_BOSS_INITIATORS_GET, multiple);
    }

    @Test(dataProvider = "months")
    @TestCaseId("TC-BOSS-API-004")
    @Description(SCENARIO)
    public void unitsCountOnlyFinishedAndOmitCancelledOnlyRecipient(boolean multiple) {
        data.assertReport(FOR_BOSS_UNITS_GET, multiple);
    }

    @Test(dataProvider = "months")
    @TestCaseId("TC-BOSS-API-005")
    @Description(SCENARIO)
    public void kindsCountOnlyFinished(boolean multiple) {
        data.assertReport(FOR_BOSS_KIND_GET, multiple);
    }

    @Test(dataProvider = "months")
    @TestCaseId("TC-BOSS-API-006")
    @Description(SCENARIO)
    public void excelCountsOnlyFinishedInEverySection(boolean multiple) {
        data.assertExcel(data.export(data.months(multiple)), multiple);
    }
}
