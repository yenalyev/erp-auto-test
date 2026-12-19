package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.NonSeriesStockOptionsFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.NonSeriesProductionFormPage;
import com.erp.pages.NonSeriesProductionListPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Non-Series Production")
@Feature("Збережена сировина та додатні залишки для додавання")
public class NonSeriesStockOptionsUiTest extends BaseUITest {
    private NonSeriesStockOptionsFixture fixture;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareOptionsData() {
        fixture = new NonSeriesStockOptionsFixture(testContext, apiExecutor);
        fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.location.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupOptionsData() { if (fixture != null) fixture.cleanup(); }

    private NonSeriesProductionFormPage openCreate() {
        return new NonSeriesProductionListPage(page).open().clickNewItem();
    }

    private NonSeriesProductionFormPage openEdit(long id) {
        page.navigate(com.erp.utils.config.ConfigProvider.getBaseUrl()
                + "/non-series-production/update/" + id);
        return new NonSeriesProductionFormPage(page).waitForLoaded();
    }

    @Test
    @TestCaseId("TC-NSP-STOCK-UI-001")
    @Description("Реальний Новий виріб → Додати: 3 і 0.25 доступні, складський рядок 0, "
            + "ресурс лише іншої локації та ресурс лише каталогу відсутні. Пошук не повертає нульовий рядок.")
    public void listsOnlyNonZeroLocalStockIncludingFractions() {
        var before = fixture.snapshot(fixture.location.getId());
        var control = fixture.snapshot(fixture.control.getId());
        var form = openCreate().openResourceOptions();
        form.attachScreenshot("TC-NSP-STOCK-UI-001 — усі варіанти сировини");
        var checks = new org.assertj.core.api.SoftAssertions();
        checks.check(() -> form.assertResourceOptions(List.of(fixture.positive.getName(), fixture.fractional.getName())));
        form.searchResourceOptions(fixture.zero.getName());
        form.attachScreenshot("TC-NSP-STOCK-UI-001 — пошук нульового залишку");
        checks.check(() -> form.assertResourceOptions(List.of()));
        assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(before);
        assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(control);
        checks.assertAll();
    }

    @Test
    @TestCaseId("TC-NSP-STOCK-UI-002")
    @Description("Arrange zero=0 → mutate через інвентаризацію 0.5 → повторно відкрити створення → "
            + "mutate 0 → знову відкрити. Пошук показує актуальний стан; сусідній ресурс і локація незмінні.")
    public void reopeningReflectsStockTransitions() {
        var control = fixture.snapshot(fixture.control.getId());
        var before = fixture.snapshot(fixture.location.getId());
        fixture.set(fixture.location.getId(), fixture.zero, 0.5);
        try {
            var form = openCreate().openResourceOptions().searchResourceOptions(fixture.zero.getName());
            form.attachScreenshot("TC-NSP-STOCK-UI-002 — поповнення 0.5");
            form.assertResourceOptions(List.of(fixture.zero.getName()));
        } finally {
            fixture.set(fixture.location.getId(), fixture.zero, 0);
        }
        var form = openCreate().openResourceOptions().searchResourceOptions(fixture.zero.getName());
        form.attachScreenshot("TC-NSP-STOCK-UI-002 — повторне відкриття після обнулення");
        assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(before);
        assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(control);
        form.assertResourceOptions(List.of());
    }

    @Test
    @TestCaseId("TC-NSP-STOCK-UI-003")
    @Description("UI workspace: контрольна локація із zero=7 та elsewhere=5 → порожня локація. "
            + "Список використовує тільки поточну локацію; порожній список не підтягує весь каталог.")
    public void switchingLocationsDoesNotLeakOptionsIntoEmptyLocation() {
        var before = fixture.snapshot(fixture.control.getId());
        new NonSeriesProductionListPage(page).open();
        var sidebar = new AppSidebarPage(page).waitForSidebarLoaded();
        sidebar.selectWorkspaceByName(fixture.control.getName());
        var form = new NonSeriesProductionListPage(page).waitForLoaded().clickNewItem().openResourceOptions();
        form.attachScreenshot("TC-NSP-STOCK-UI-003 — контрольна локація");
        form.assertResourceOptions(List.of(fixture.zero.getName(), fixture.elsewhere.getName()));
        new NonSeriesProductionListPage(page).open();
        new AppSidebarPage(page).waitForSidebarLoaded().selectWorkspaceByName(fixture.empty.getName());
        form = new NonSeriesProductionListPage(page).waitForLoaded().clickNewItem().openResourceOptions();
        form.attachScreenshot("TC-NSP-STOCK-UI-003 — порожня локація");
        form.assertResourceOptions(List.of());
        assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(before);
        assertThat(fixture.snapshot(fixture.empty.getId())).isEmpty();
    }

    @Test
    @TestCaseId("TC-NSP-STOCK-UI-004")
    @Description("Погоджено користувачем 17.12.2026: редагування показує ВСЮ раніше використану сировину. "
            + "Два збережені рядки: витрачено 3 при поточному 0 і витрачено 0.125 при поточному 0.125. "
            + "Доступно відповідно 3 та 0.25. Зміна лише опису зберігає обидва рядки й запаси. "
            + "Відомий дефект dev: повністю витрачений ресурс показано порожнім combobox.")
    public void editKeepsPreviouslyConsumedMaterialAtZeroStock() {
        long id = fixture.consumeMixedStock(0.125);
        try {
            var before = fixture.snapshot(fixture.location.getId());
            var control = fixture.snapshot(fixture.control.getId());
            var form = openEdit(id);
            form.attachScreenshot("TC-NSP-STOCK-UI-004 — уся збережена сировина: нульовий і додатний залишок");
            form.assertUsedResourceRows(Map.of(fixture.positive.getName(), 3.0, fixture.fractional.getName(), 0.125));
            assertThat(form.getDisplayedAvailableQuantity(fixture.positive.getName())).isEqualTo(3);
            assertThat(form.getDisplayedAvailableQuantity(fixture.fractional.getName())).isEqualTo(0.25);
            String description = fixture.marker + " updated";
            form.fillDescription(description).saveProduct();
            var saved = fixture.assertUsage(id, Map.of(fixture.positive.getId(), 3.0, fixture.fractional.getId(), 0.125));
            assertThat(saved.getDescription()).isEqualTo(description);
            assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(before);
            assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(control);
        } finally {
            fixture.deleteProductions();
        }
    }

    @Test
    @TestCaseId("TC-NSP-STOCK-UI-005")
    @Description("Редагування → Додати: лише поточні додатні залишки, включно з дробовими. "
            + "Раніше використаний ресурс із поточним 0, ресурс лише іншої локації та лише каталогу "
            + "відсутні в повному списку й пошуку. Вибрати новий локальний ресурс, зберегти; "
            + "GET підтверджує три рядки й точне списання тільки нового ресурсу.")
    public void editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage() {
        var original = fixture.snapshot(fixture.location.getId());
        var control = fixture.snapshot(fixture.control.getId());
        long id = fixture.consumeMixedStock(0.125);
        try {
            fixture.set(fixture.location.getId(), fixture.zero, 0.5);
            var before = fixture.snapshot(fixture.location.getId());
            var form = openEdit(id).openResourceOptions();
            form.attachScreenshot("TC-NSP-STOCK-UI-005 — новий рядок: лише локальні додатні залишки");
            var checks = new org.assertj.core.api.SoftAssertions();
            checks.check(() -> form.assertResourceOptions(List.of(fixture.fractional.getName(), fixture.zero.getName())));
            for (var excluded : List.of(fixture.positive, fixture.elsewhere, fixture.catalogOnly)) {
                form.searchResourceOptions(excluded.getName());
                form.attachScreenshot("TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу " + excluded.getName());
                checks.check(() -> form.assertResourceOptions(List.of()));
            }
            form.searchResourceOptions(fixture.zero.getName());
            form.assertResourceOptions(List.of(fixture.zero.getName()));
            form.selectResourceOption(fixture.zero.getName()).setUsageAmountInLastRow(0.25);
            form.attachScreenshot("TC-NSP-STOCK-UI-005 — додано нову сировину перед збереженням");
            assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(before);
            form.saveProduct();
            fixture.assertUsage(id, Map.of(fixture.positive.getId(), 3.0,
                    fixture.fractional.getId(), 0.125, fixture.zero.getId(), 0.25));
            var expected = new java.util.LinkedHashMap<>(before);
            expected.put(fixture.zero.getId(), 0.25);
            assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(expected);
            assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(control);
            checks.assertAll();
        } finally {
            fixture.deleteProductions();
            fixture.set(fixture.location.getId(), fixture.zero, 0);
        }
        assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(original);
    }

    @Test
    @TestCaseId("TC-NSP-STOCK-UI-006")
    @Description("Після повної витрати двох збережених ресурсів stock=0 для обох. "
            + "Редагування → Додати має порожній список і пошук; раніше використані ресурси "
            + "не стають кандидатами для нового рядка. Перегляд не змінює склад виробу чи запаси.")
    public void editHasNoAddOptionsWhenAllLocalStockIsConsumed() {
        long id = fixture.consumeMixedStock(0.25);
        try {
            var before = fixture.snapshot(fixture.location.getId());
            var control = fixture.snapshot(fixture.control.getId());
            assertThat(before.values()).allSatisfy(amount -> assertThat(amount).isZero());
            var form = openEdit(id).openResourceOptions();
            form.attachScreenshot("TC-NSP-STOCK-UI-006 — жодного додатного залишку для додавання");
            var checks = new org.assertj.core.api.SoftAssertions();
            checks.check(() -> form.assertResourceOptions(List.of()));
            for (var resource : List.of(fixture.positive, fixture.fractional, fixture.zero)) {
                form.searchResourceOptions(resource.getName());
                form.attachScreenshot("TC-NSP-STOCK-UI-006 — пошук нульового ресурсу " + resource.getName());
                checks.check(() -> form.assertResourceOptions(List.of()));
            }
            fixture.assertUsage(id, Map.of(fixture.positive.getId(), 3.0, fixture.fractional.getId(), 0.25));
            assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(before);
            assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(control);
            checks.assertAll();
        } finally {
            fixture.deleteProductions();
        }
    }

    @Test
    @TestCaseId("TC-NSP-STOCK-UI-007")
    @Description("Межа загальної витрати у реальній формі: ресурс A — поточний 0 + раніше 3; "
            + "ресурс B — поточний 0.125 + раніше 0.125. Точно 3 та 0.25 дозволено, "
            + "3.001 та 0.251 заблоковано. Зміни полів без save не змінюють рецепт і запаси.")
    public void editValidatesCurrentStockPlusPreviouslyConsumedQuantity() {
        long id = fixture.consumeMixedStock(0.125);
        try {
            var before = fixture.snapshot(fixture.location.getId());
            var control = fixture.snapshot(fixture.control.getId());
            var form = openEdit(id);
            form.changeUsageAmount(0.125, 0.25).assertUsageAllowed(true);
            form.attachScreenshot("TC-NSP-STOCK-UI-007 — межа 0.125 + 0.125 дозволена");
            form.changeUsageAmount(0.25, 0.251).assertUsageAllowed(false);
            form.attachScreenshot("TC-NSP-STOCK-UI-007 — перевищення 0.25 заблоковано");
            form.changeUsageAmount(0.251, 0.125).assertUsageAllowed(true);
            form.changeUsageAmount(3, 3.001).assertUsageAllowed(false);
            form.attachScreenshot("TC-NSP-STOCK-UI-007 — перевищення 0 + 3 заблоковано");
            form.changeUsageAmount(3.001, 3).assertUsageAllowed(true);
            form.attachScreenshot("TC-NSP-STOCK-UI-007 — збережені 3 при поточному 0 дозволені");
            fixture.assertUsage(id, Map.of(fixture.positive.getId(), 3.0, fixture.fractional.getId(), 0.125));
            assertThat(fixture.snapshot(fixture.location.getId())).isEqualTo(before);
            assertThat(fixture.snapshot(fixture.control.getId())).isEqualTo(control);
        } finally {
            fixture.deleteProductions();
        }
    }
}
