package com.erp.tests.ui;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.erp.annotations.TestCaseId;
import com.erp.enums.*;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.*;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.pages.InventoryRequestHelpPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.*;
import org.assertj.core.api.SoftAssertions;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-INV-HELP")
public class InventoryRequestHelpUiTest extends BaseUITest {
    private StorageFixture storages;
    private InventoryFixture inventory;
    private final List<StorageResponse> owned = new ArrayList<>();
    private StorageResponse subject, control;
    private InventoryStateResponse subjectBefore, controlBefore;
    private List<InventoryProcessResponse> historyBefore;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        inventory = new InventoryFixture(testContext, apiExecutor);
        var root = createRoot();
        subject = storages.createChildStorage(root.getId(), "inv-help-subject"); owned.add(subject);
        control = storages.createChildStorage(root.getId(), "inv-help-control"); owned.add(control);
        Allure.addAttachment("Owned locations", owned.stream().map(s -> s.getId()+" "+s.getName()).toList().toString());
    }

    private StorageResponse createRoot() {
        var root = storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName("inv-help-root"))
                .kind(StorageKind.LOCATION).features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT))
                .relation(StorageRelation.INTERNAL).accessMode(StorageAccessMode.FULL_ACCESS).build());
        owned.add(root);
        return root;
    }

    private InventoryRequestHelpPage open() {
        subjectBefore = inventory.getInventoryState(subject.getId(), UserRole.ADMIN);
        controlBefore = inventory.getInventoryState(control.getId(), UserRole.ADMIN);
        historyBefore = history(subject);
        assertThat(inventory.listItems(subject.getId(), UserRole.ADMIN)).isEmpty();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, subject.getId());
        return Allure.step("Відкрити запит у власному workspace", () -> new InventoryRequestHelpPage(page).open());
    }

    @Test(priority = 10) @TestCaseId("TC-INV-HELP-UI-001")
    @Description("Погоджена користувачем 27.10.2026 реалізація: сім пар причина/коли, короткі інструкції та inline приклад за вибором причини.")
    public void helpShowsReasons() {
        var form = open();
        form.visibleHelp("TC-INV-HELP-UI-001");
        String[][] reasons = {
                {"PLANNED_RECOUNT", "Плановий перерахунок", "Перерахували склад або точку повністю"},
                {"PARTIAL_RECOUNT", "Частковий переоблік", "Проведено переоблік ресурсу на складі"},
                {"INITIAL_INVENTORY", "Первинна інвентаризація", "Новий склад або точка, залишків у системі ще немає"},
                {"UNRECORDED_RESOURCES", "Необліковані ресурси", "Знайшли ресурс, який раніше не внесли"},
                {"MIXED_UP_RESOURCES", "Пересорт", "Переплутали ресурси при видачі, отриманні або обліку"},
                {"TECH_MAP_INACCURACY", "Неточність в техкарті", "Виробництво списало не ту кількість через неточну техкарту"},
                {"ERROR_CORRECTION", "Виправлення помилки", "Попередня інвентаризація або переміщення внесені невірно"}
        };
        form.reason().click();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(
                page.getByRole(com.microsoft.playwright.options.AriaRole.OPTION)).hasCount(reasons.length);
        for (String[] reason : reasons) {
            var option = form.reasonOption(reason[0]);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(option).containsText(reason[1]);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(option).containsText(reason[2]);
        }
        page.keyboard().press("Escape");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue("");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-reason-example"))
                .isHidden();
        form.cancel();
    }

    @Test(priority = 20) @TestCaseId("TC-INV-HELP-UI-002")
    @Description("Коротка інструкція запиту та чотири надані приклади за вибором причини. Зміна причини або її повторний вибір зберігають чернетку.")
    public void helpShowsRequestGuidance() {
        var form = open();
        String text = form.visibleHelp("TC-INV-HELP-UI-002");
        var softly = new SoftAssertions();
        for (String rule : List.of("Вкажіть, що саме потрібно перерахувати і чому",
                "[Причина]. [Що зробити з ресурсом]. [Чому виникла розбіжність]. Перерахував [хто].",
                "Запит без пояснення буде відхилено.")) softly.assertThat(text).as("Request guidance: %s", rule).contains(rule);
        String[][] examples = {
                {"PLANNED_RECOUNT", "Плановий перерахунок. Повний перерахунок складу Ромашка, залишки надав Вітя."},
                {"UNRECORDED_RESOURCES", "Необліковані ресурси. Додати Ящик N — 200 шт. Приїхали разом зі шрапнеллю, не були внесені. Перерахував Пірнач."},
                {"TECH_MAP_INACCURACY", "Неточність в техкарті. Додати Труба ПВХ 32 мм — 26 м. Виріб \"назва виробу\" виготовляли без труби, а техкарта її списувала. Перерахував Фуга."},
                {"MIXED_UP_RESOURCES", "Пересорт. Списати 100 ЕДП (ЕД-8-Ж), додати 100 ЕДП (КД-8С). Списували не ті БЧ. Перерахувано на точці."}
        };
        checkExamples(form, "TC-INV-HELP-UI-002", examples);
        form.cancel();
        softly.assertAll();
    }

    private void checkExamples(InventoryRequestHelpPage form, String testId, String[][] examples) {
        String draft = "Перерахувати ресурс. Розбіжність під час звірки. Перерахував тестувальник.";
        form.comment().fill(draft);
        for (String[] example : examples) Allure.step("Вибрати причину «" + example[0] + "» і перевірити приклад", () -> {
            form.chooseReason(example[0]);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(draft);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-reason-example"))
                    .containsText(example[1]);
            form.chooseReason(example[0]);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(draft);
            form.attachScreenshot(testId + " — " + example[0]);
        });
    }

    @Test(priority = 30) @TestCaseId("TC-INV-HELP-UI-003")
    @Description("Три додаткові приклади прийнятої реалізації: частковий, первинний переоблік і виправлення помилки.")
    public void helpShowsAdditionalReasonExamples() {
        var form = open();
        checkExamples(form, "TC-INV-HELP-UI-003", new String[][] {
                {"PARTIAL_RECOUNT", "Частковий переоблік. Змінити залишок Болт М8 на 480 шт. Перерахували лише цей ресурс, в системі було 520. Перерахував Іван."},
                {"INITIAL_INVENTORY", "Первинна інвентаризація. Внести залишки по новому складу Липа. Залишків у системі ще немає. Перерахував Петро."},
                {"ERROR_CORRECTION", "Виправлення помилки. Списати 50 шт. Ящик N, додати 50 шт. Ящик M. Минулу інвентаризацію внесли на інший ресурс. Перерахував Олег."}
        });
        form.cancel();
    }

    @Test(priority = 40) @TestCaseId("TC-INV-HELP-UI-004")
    @Description("Приклад залежить від обраної причини. Зміна вільного коментаря не скидає вибір.")
    public void selectedReasonControlsExampleWithoutChangingDraft() {
        var form = open();
        String typed = "  пЛаНоВиЙ пЕрЕрАхУнОк.  Зберегти цей текст.";
        form.comment().fill(typed);
        var example = page.getByTestId("inventory-request-reason-example");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(example).hasCount(0);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit()).isDisabled();
        form.chooseReason("PLANNED_RECOUNT");
        form.attachScreenshot("TC-INV-HELP-UI-004 — explicit reason selection");
        for (String value : List.of(typed, "Невідома причина. Чернетка.", "")) {
            if (!value.equals(typed)) form.comment().fill(value);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.reason())
                    .containsText("Плановий перерахунок");
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(example)
                    .containsText("Плановий перерахунок. Повний перерахунок складу Ромашка, залишки надав Вітя.");
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(value);
            var submit = com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit());
            if (value.isBlank()) submit.isDisabled();
            else submit.isEnabled();
        }
        form.cancel();
    }

    @Test(priority = 50) @TestCaseId("TC-INV-HELP-UI-005")
    public void helpPreservesDraftAndCancelIsReadOnly() {
        var form = open();
        String draft = "Частковий переоблік. Повторно перерахувати ресурс. Звірка. Перерахував тестувальник.";
        form.comment().fill(draft);
        form.chooseReason("PLANNED_RECOUNT");
        String help = form.visibleHelp("TC-INV-HELP-UI-005");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(draft);
        form.cancel();
        assertThat(history(subject)).isEqualTo(historyBefore);
        assertThat(help).contains("Приклад коментаря:", "Повний перерахунок складу Ромашка");
    }

    @Test(priority = 60) @TestCaseId("TC-INV-HELP-UI-006")
    @Description("Реальні UI-дії: POST request {storageId, reason, comment: trim(text)}. Повторний API GET і reload підтверджують єдиний запит; контрольна локація без змін.")
    public void requestValidationAndPersistence() throws java.io.IOException {
        var form = open();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit()).isDisabled();
        form.comment().fill("   ");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit()).isDisabled();
        assertThat(history(subject)).isEqualTo(historyBefore);
        String comment = "Плановий перерахунок. Повний перерахунок " + subject.getName() + ". Перерахував тестувальник.";
        form.comment().fill(" " + comment + " ");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit()).isDisabled();
        form.chooseReason("PLANNED_RECOUNT");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit()).isEnabled();
        form.attachScreenshot("TC-INV-HELP-UI-006 — valid request");
        var response = form.send();
        var mapper = new ObjectMapper();
        var expectedPayload = mapper.readTree(mapper.writeValueAsBytes(Map.of(
                "storageId", subject.getId(), "reason", "PLANNED_RECOUNT", "comment", comment)));
        assertThat(mapper.readTree(response.request().postData())).isEqualTo(expectedPayload);
        var saved = history(subject);
        assertThat(saved).hasSize(historyBefore.size() + 1);
        assertThat(saved).filteredOn(p -> comment.equals(p.getRequestedComment())).singleElement()
                .satisfies(p -> {
                    assertThat(p.getStorage().getId()).isEqualTo(subject.getId());
                    assertThat(p.getReason()).isEqualTo("PLANNED_RECOUNT");
                    assertThat(p.getState()).isEqualTo("REQUESTED");
                });
        assertThat(inventory.getInventoryState(subject.getId(), UserRole.ADMIN).getState()).isEqualTo("REQUESTED");
        page.reload();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-pending")).isVisible();
        assertThat(history(subject)).isEqualTo(saved);
    }

    @Test(priority = 55)
    @TestCaseId("TC-INV-REMOVE-RES-UI-001")
    @Description("Колишній devFlag:canSubmitResources=true у браузері не відновлює кнопку або редактор. Скасування без побічних дій.")
    public void requestFormHasNoResourceSelection() {
        page.addInitScript("localStorage.setItem('devFlag:canSubmitResources', 'true');");
        var form = open();
        assertThat(page.evaluate("localStorage.getItem('devFlag:canSubmitResources')")).isEqualTo("true");
        form.attachScreenshot("TC-INV-REMOVE-RES-UI-001 — порожня форма");
        form.expectNoResourceSelection();
        form.chooseReason("PARTIAL_RECOUNT");
        form.comment().fill("Частковий переоблік. Перерахувати залишок на " + subject.getName());
        form.attachScreenshot("TC-INV-REMOVE-RES-UI-001 — заповнена форма");
        form.expectNoResourceSelection();
        form.cancel();
    }

    private List<InventoryProcessResponse> history(StorageResponse storage) {
        return inventory.listInventoryProcesses(UserRole.ADMIN, Map.of("parentStorageId", storage.getId(), "size", 100, "page", 0));
    }

    @AfterMethod(alwaysRun = true)
    public void verifyIsolation(java.lang.reflect.Method method) {
        if (controlBefore == null) return;
        Allure.step("API: довідка не змінює залишки, стан і контрольну локацію", () -> {
            assertThat(inventory.listItems(subject.getId(), UserRole.ADMIN)).isEmpty();
            assertThat(inventory.listItems(control.getId(), UserRole.ADMIN)).isEmpty();
            assertThat(inventory.getInventoryState(control.getId(), UserRole.ADMIN)).isEqualTo(controlBefore);
            assertThat(history(control)).isEmpty();
            if (!method.getName().equals("requestValidationAndPersistence")) {
                assertThat(inventory.getInventoryState(subject.getId(), UserRole.ADMIN)).isEqualTo(subjectBefore);
                assertThat(history(subject)).isEqualTo(historyBefore);
            }
        });
    }

    @AfterClass(alwaysRun = true)
    public void cleanupOwnedLocations() {
        if (storages == null || ConfigProvider.isIsolatedLocalWorker()) return;
        var softly = new SoftAssertions();
        for (var storage : owned.reversed()) {
            try {
                inventory.ensureClosed(storage.getId());
                assertThat(inventory.listItems(storage.getId(), UserRole.ADMIN)).isEmpty();
                storages.archiveOwnedEmptyStorage(storage, owned);
            } catch (Exception | AssertionError error) { softly.fail("Cleanup " + storage.getId(), error); }
        }
        softly.assertAll();
    }
}

