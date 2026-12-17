package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentCommentFixture;
import com.erp.models.response.EquipmentResponse;
import com.erp.pages.*;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment")
@Feature("Обладнання → Майно")
public class EquipmentTerminologyUiTest extends BaseUITest {
    private EquipmentCommentFixture fixture;
    private EquipmentResponse available, assigned, control;
    private List<String> writes;
    private final Map<Long, Map<String, Object>> snapshots = new LinkedHashMap<>();

    @BeforeClass(alwaysRun = true)
    public void prepareOwnedWorkspace() {
        fixture = new EquipmentCommentFixture(testContext, apiExecutor);
        fixture.prepare();
        available = fixture.create("available");
        assigned = fixture.create("assigned");
        control = fixture.create("control");
        assertThat(fixture.assign(assigned.getId(), fixture.marker).statusCode()).isEqualTo(200);
        assigned = fixture.item(assigned.getId());
        available = fixture.item(available.getId());
        control = fixture.item(control.getId());
        for (var item : List.of(available, assigned, control)) {
            snapshots.put(item.getId(), readItem(item.getId()));
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void authenticateInOwnedWorkspace() {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.source);
        writes = new ArrayList<>();
        page.onRequest(request -> {
            if (List.of("POST", "PUT", "PATCH", "DELETE").contains(request.method())
                    && request.url().matches(".*/server/api/v1/(equipment(?:/.*)?|equipment-models(?:/.*)?|equipment-categories(?:/.*)?|relocations(?:/.*)?|resources(?:/.*)?|storages(?:/.*)?|employees(?:/.*)?)(?:\\?.*)?")) {
                writes.add(request.method() + " " + request.url().split("\\?")[0]);
            }
        });
    }

    @AfterMethod(alwaysRun = true)
    public void verifyNoBusinessMutation() {
        if (writes != null) assertThat(writes).as("Перегляд і скасування не записують бізнес-дані").isEmpty();
        if (available == null || assigned == null || control == null) return;
        Allure.step("GET: основні та контрольна одиниці зберігають дані", () -> {
            for (var item : List.of(available, assigned, control)) {
                assertThat(readItem(item.getId())).isEqualTo(snapshots.get(item.getId()));
            }
        });
    }

    @AfterClass(alwaysRun = true)
    public void cleanupOwnedWorkspace() {
        if (fixture != null) fixture.cleanup();
    }

    private EquipmentListPage openList() {
        return new EquipmentListPage(page).open();
    }

    private Map<String, Object> readItem(Long id) {
        var response = apiExecutor.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID, UserRole.ADMIN, null, id);
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getMap("$");
    }

    private void captureAndCheckCopy(String id) {
        attachScreenshot(id + " — фактичний текст");
        String visible = (String) page.locator("main").evaluate("""
                root => {
                  const walker = document.createTreeWalker(root, NodeFilter.SHOW_TEXT);
                  const texts = [];
                  while (walker.nextNode()) {
                    const node = walker.currentNode, parent = node.parentElement;
                    if (!parent || parent.closest('select, option, tbody, [role="option"], input, textarea')) continue;
                    if (!parent.getClientRects().length || getComputedStyle(parent).visibility === 'hidden') continue;
                    if (node.textContent.trim()) texts.push(node.textContent.trim());
                  }
                  return texts.join('\\n');
                }
                """);
        Allure.addAttachment(id + " — видимий текст", visible);
        assertThat(visible).doesNotContainPattern("(?iu)обладнан[\\p{L}]*");
    }

    private Locator heading(String title) {
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(title).setExact(true));
    }

    @Test @TestCaseId("TC-EQU-NAME-UI-001")
    @Description("Реальний перехід через Майно в меню; вкладка Майно і дія Додати майно, маршрут /equipment.")
    public void sidebarAndListUsePropertyNameAndKeepRoute() {
        Allure.step("Відкрити Майно через бічне меню", () -> {
            page.navigate(ConfigProvider.getBaseUrl() + "/resources");
            new AppSidebarPage(page).waitForSidebarLoaded().openGroup("Майно");
            assertThat(page).hasURL(Pattern.compile(".*/equipment(?:\\?.*)?$"));
            assertThat(page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Майно").setExact(true))).isVisible();
            assertThat(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Додати майно").setExact(true))).isVisible();
            captureAndCheckCopy("TC-EQU-NAME-UI-001");
        });
    }

    @Test @TestCaseId("TC-EQU-NAME-UI-002")
    @Description("Реальне відкриття форми, повна підказка, додавання другої позиції і скасування без POST.")
    public void createFormAdviceAndCancellationUsePropertyName() {
        openList();
        Allure.step("Відкрити додавання реальним натисканням і прочитати розгорнуту підказку", () -> {
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Додати майно").setExact(true)).click();
            assertThat(heading("Нове майно")).isVisible();
            assertThat(page).hasURL(Pattern.compile(".*/equipment/create(?:\\?.*)?$"));
            var hint = new EquipmentKindHintSection(page, 0);
            hint.expand();
            for (String text : List.of(EquipmentKindHintSection.INTRO, EquipmentKindHintSection.GLASSES,
                    EquipmentKindHintSection.LAPTOP, EquipmentKindHintSection.CONTACT)) {
                assertThat(hint.text(text)).isVisible();
            }
            new EquipmentCreatePage(page).addAnotherItem();
            assertThat(new EquipmentCreatePage(page).positionCount()).isEqualTo(2);
            captureAndCheckCopy("TC-EQU-NAME-UI-002");
            new EquipmentCreatePage(page).cancel();
            assertThat(page).hasURL(Pattern.compile(".*/equipment(?:\\?.*)?$"));
        });
    }

    @Test @TestCaseId("TC-EQU-NAME-UI-003")
    @Description("Перехід через Категорії майна до /equipment-categories без старої назви в інтерфейсі.")
    public void categoriesTabUsesPropertyName() {
        openList();
        Allure.step("Перейти до Категорій майна штатною вкладкою", () -> {
            new AppSidebarPage(page).openPageTab("Категорії майна");
            assertThat(page).hasURL(Pattern.compile(".*/equipment-categories(?:\\?.*)?$"));
            assertThat(page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Категорії майна").setExact(true))).isVisible();
            captureAndCheckCopy("TC-EQU-NAME-UI-003");
        });
    }

    @Test @TestCaseId("TC-EQU-NAME-UI-004")
    @Description("Погоджено 08.12.2026: Майно в бічному меню → Моделі майна відкриває /equipment-models; у ресурсних довідниках ця вкладка не потрібна.")
    public void propertyGroupModelsTabKeepsModelRoute() {
        page.navigate(ConfigProvider.getBaseUrl() + "/resources");
        Allure.step("Відкрити Майно через меню та перейти до Моделей майна", () -> {
            new AppSidebarPage(page).waitForSidebarLoaded().openGroup("Майно").openPageTab("Моделі майна");
            assertThat(page).hasURL(Pattern.compile(".*/equipment-models(?:\\?.*)?$"));
            assertThat(page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Моделі майна").setExact(true))).isVisible();
            assertThat(page.getByTestId("equipment-models-filter-name")).isVisible();
            captureAndCheckCopy("TC-EQU-NAME-UI-004");
        });
    }

    @Test @TestCaseId("TC-EQU-NAME-UI-005")
    @Description("Вкладка Майно в історії операцій показує власне отримання з незмінною одиницею.")
    public void operationHistoryUsesPropertyTabAndPreservesData() {
        var history = new OperationHistoryTabsPage(page).open();
        Allure.step("В історії операцій відкрити Майно і знайти власне отримання", () -> {
            history.select("Майно").waitForEquipmentHistory();
            assertThat(history.equipmentRow(available.getName())).isVisible();
            captureAndCheckCopy("TC-EQU-NAME-UI-005");
        });
    }

    @Test @TestCaseId("TC-EQU-NAME-UI-006")
    @Description("Закріпити майно, Передати майно, Повернути майно: відкриття і скасування без записів, GET основних і контрольної одиниці.")
    public void assignmentSendAndReturnDialogsUsePropertyNameWithoutSaving() {
        var list = openList();
        Allure.step("Відкрити закріплення й скасувати його", () -> {
            list.openUnitDialog(available.getName(), available.getInventoryNumber());
            page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                    new Locator.GetByRoleOptions().setName("Закріпити за користувачем").setExact(true)).click();
            assertThat(heading("Закріпити майно")).isVisible();
            attachScreenshot("TC-EQU-NAME-UI-006 — Закріпити майно");
            cancelModal("Закріпити майно");
            closeDetails();
        });
        Allure.step("Відкрити передавання вибраної одиниці й скасувати його", () -> {
            list.selectGroupByName(available.getName()).clickSendSelected();
            assertThat(heading("Передати майно")).isVisible();
            attachScreenshot("TC-EQU-NAME-UI-006 — Передати майно");
            cancelModal("Передати майно");
        });
        Allure.step("Відкрити повернення закріпленої одиниці й скасувати його", () -> {
            list.openUnitDialog(assigned.getName(), assigned.getInventoryNumber());
            page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                    new Locator.GetByRoleOptions().setName("Повернути").setExact(true)).click();
            assertThat(heading("Повернути майно")).isVisible();
            attachScreenshot("TC-EQU-NAME-UI-006 — Повернути майно");
            cancelModal("Повернути майно");
            closeDetails();
        });
    }

    private void cancelModal(String title) {
        page.getByRole(AriaRole.DIALOG).filter(new Locator.FilterOptions().setHas(heading(title)))
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Скасувати").setExact(true)).click();
        assertThat(heading(title)).isHidden();
    }

    private void closeDetails() {
        page.getByRole(AriaRole.DIALOG).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Close").setExact(true)).click();
        assertThat(page.getByRole(AriaRole.DIALOG)).hasCount(0);
    }

    @Test @TestCaseId("TC-EQU-NAME-UI-007")
    @Description("Реальний UI-експорт історії Майна: прочитати XLSX, перевірити власне отримання та назву колонки Майно.")
    public void historyExportUsesPropertyColumnAndPreservesOwnRecord() throws Exception {
        var history = new OperationHistoryTabsPage(page).open().select("Майно").waitForEquipmentHistory();
        assertThat(history.equipmentRow(available.getName())).isVisible();
        attachScreenshot("TC-EQU-NAME-UI-007 — перед експортом");
        var download = page.waitForDownload(() -> page.getByTestId("operation-history-equipment-export").click());
        byte[] bytes;
        try (var stream = download.createReadStream()) { bytes = stream.readAllBytes(); }
        Allure.addAttachment("TC-EQU-NAME-UI-007 — фактичний XLSX", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), ".xlsx");
        var rows = com.erp.utils.helpers.XlsxWorkbookReader.firstSheet(bytes);
        Allure.addAttachment("TC-EQU-NAME-UI-007 — рядки XLSX", rows.toString());
        assertThat(rows.stream().flatMap(List::stream)).contains(available.getName());
        assertThat(rows.getFirst()).as("Системний заголовок XLSX").contains("Майно").doesNotContain("Обладнання");
    }
}
