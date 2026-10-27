package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.*;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.*;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.pages.InventoryRequestHelpPage;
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
                {"Плановий перерахунок", "Перерахували склад або точку повністю"},
                {"Частковий переоблік", "Проведено переоблік ресурсу на складі"},
                {"Первинна інвентаризація", "Новий склад або точка, залишків у системі ще немає"},
                {"Необліковані ресурси", "Знайшли ресурс, який раніше не внесли"},
                {"Пересорт", "Переплутали ресурси при видачі, отриманні або обліку"},
                {"Неточність в техкарті", "Виробництво списало не ту кількість через неточну техкарту"},
                {"Виправлення помилки", "Попередня інвентаризація або переміщення внесені невірно"}
        };
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.dialog().locator("tbody tr")).hasCount(7);
        for (int i = 0; i < reasons.length; i++) {
            var row = page.getByTestId("inventory-request-reason-row-" + i);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(row).containsText(reasons[i][0]);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(row).containsText(reasons[i][1]);
        }
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue("");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-reason-example"))
                .hasText("Оберіть причину в таблиці, щоб побачити приклад.");
        form.cancel();
    }

    @Test(priority = 20) @TestCaseId("TC-INV-HELP-UI-002")
    @Description("Коротка інструкція запиту та чотири надані приклади за вибором причини. Заміна префікса зберігає чернетку; повторний клік не дублює причину.")
    public void helpShowsRequestGuidance() {
        var form = open();
        String text = form.visibleHelp("TC-INV-HELP-UI-002");
        var softly = new SoftAssertions();
        for (String rule : List.of("Вкажіть, що саме потрібно перерахувати і чому",
                "[Причина]. [Що зробити з ресурсом]. [Чому виникла розбіжність]. Перерахував [хто].",
                "Запит без причини буде відхилено.")) softly.assertThat(text).as("Request guidance: %s", rule).contains(rule);
        String[][] examples = {
                {"Плановий перерахунок", "Плановий перерахунок. Повний перерахунок складу Ромашка, залишки надав Вітя."},
                {"Необліковані ресурси", "Необліковані ресурси. Додати Ящик N — 200 шт. Приїхали разом зі шрапнеллю, не були внесені. Перерахував Пірнач."},
                {"Неточність в техкарті", "Неточність в техкарті. Додати Труба ПВХ 32 мм — 26 м. Виріб \"назва виробу\" виготовляли без труби, а техкарта її списувала. Перерахував Фуга."},
                {"Пересорт", "Пересорт. Списати 100 ЕДП (ЕД-8-Ж), додати 100 ЕДП (КД-8С). Списували не ті БЧ. Перерахувано на точці."}
        };
        checkExamples(form, "TC-INV-HELP-UI-002", examples);
        form.cancel();
        softly.assertAll();
    }

    private void checkExamples(InventoryRequestHelpPage form, String testId, String[][] examples) {
        String draft = "Перерахувати ресурс. Розбіжність під час звірки. Перерахував тестувальник.";
        form.comment().fill(draft);
        for (String[] example : examples) Allure.step("Вибрати причину «" + example[0] + "» і перевірити приклад", () -> {
            var choice = form.dialog().getByRole(com.microsoft.playwright.options.AriaRole.BUTTON,
                    new com.microsoft.playwright.Locator.GetByRoleOptions().setName(example[0]).setExact(true));
            choice.click();
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(example[0] + ". " + draft);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-reason-example"))
                    .containsText(example[1]);
            choice.click();
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(example[0] + ". " + draft);
            form.attachScreenshot(testId + " — " + example[0]);
        });
    }

    @Test(priority = 30) @TestCaseId("TC-INV-HELP-UI-003")
    @Description("Три додаткові приклади прийнятої реалізації: частковий, первинний переоблік і виправлення помилки.")
    public void helpShowsAdditionalReasonExamples() {
        var form = open();
        checkExamples(form, "TC-INV-HELP-UI-003", new String[][] {
                {"Частковий переоблік", "Частковий переоблік. Змінити залишок Болт М8 на 480 шт. Перерахували лише цей ресурс, в системі було 520. Перерахував Іван."},
                {"Первинна інвентаризація", "Первинна інвентаризація. Внести залишки по новому складу Липа. Залишків у системі ще немає. Перерахував Петро."},
                {"Виправлення помилки", "Виправлення помилки. Списати 50 шт. Ящик N, додати 50 шт. Ящик M. Минулу інвентаризацію внесли на інший ресурс. Перерахував Олег."}
        });
        form.cancel();
    }

    @Test(priority = 40) @TestCaseId("TC-INV-HELP-UI-004")
    public void typedReasonControlsExampleWithoutChangingDraft() {
        var form = open();
        String typed = "  пЛаНоВиЙ пЕрЕрАхУнОк.  Зберегти цей текст.";
        form.comment().fill(typed);
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-reason-row-0"))
                .hasAttribute("data-state", "selected");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-reason-example"))
                .containsText("Плановий перерахунок. Повний перерахунок складу Ромашка, залишки надав Вітя.");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(typed);
        form.attachScreenshot("TC-INV-HELP-UI-004 — typed reason recognized");
        for (String value : List.of("Невідома причина. Чернетка.", "")) {
            form.comment().fill(value);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-reason-example"))
                    .hasText("Оберіть причину в таблиці, щоб побачити приклад.");
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.dialog().locator("tbody tr[data-state='selected']")).hasCount(0);
            com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(value);
        }
        form.cancel();
    }

    @Test(priority = 50) @TestCaseId("TC-INV-HELP-UI-005")
    public void helpPreservesDraftAndCancelIsReadOnly() {
        var form = open();
        String draft = "Частковий переоблік. Повторно перерахувати ресурс. Звірка. Перерахував тестувальник.";
        form.comment().fill(draft);
        String help = form.visibleHelp("TC-INV-HELP-UI-005");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.comment()).hasValue(draft);
        form.cancel();
        assertThat(history(subject)).isEqualTo(historyBefore);
        assertThat(help).as("Help must actually be available, preserving draft alone is insufficient").contains("Плановий перерахунок");
    }

    @Test(priority = 60) @TestCaseId("TC-INV-HELP-UI-006")
    @Description("Реальні UI-дії: POST request {storageId, comment: trim(text)}. Повторний API GET і reload підтверджують єдиний запит; контрольна локація без змін.")
    public void requestValidationAndPersistence() {
        var form = open();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit()).isDisabled();
        form.comment().fill("   ");
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(form.submit()).isDisabled();
        assertThat(history(subject)).isEqualTo(historyBefore);
        String comment = "Плановий перерахунок. Повний перерахунок " + subject.getName() + ". Перерахував тестувальник.";
        form.comment().fill(" " + comment + " ");
        form.attachScreenshot("TC-INV-HELP-UI-006 — valid request");
        form.send();
        var saved = history(subject);
        assertThat(saved).hasSize(historyBefore.size() + 1);
        assertThat(saved).filteredOn(p -> comment.equals(p.getRequestedComment())).singleElement()
                .satisfies(p -> { assertThat(p.getStorage().getId()).isEqualTo(subject.getId()); assertThat(p.getState()).isEqualTo("REQUESTED"); });
        assertThat(inventory.getInventoryState(subject.getId(), UserRole.ADMIN).getState()).isEqualTo("REQUESTED");
        page.reload();
        com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat(page.getByTestId("inventory-request-pending")).isVisible();
        assertThat(history(subject)).isEqualTo(saved);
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
        if (storages == null) return;
        var softly = new SoftAssertions();
        for (var storage : owned.reversed()) {
            try {
                inventory.ensureClosed(storage.getId());
                assertThat(inventory.listItems(storage.getId(), UserRole.ADMIN)).isEmpty();
                assertThat(storages.deactivate(UserRole.ADMIN, storage.getId()).statusCode()).isEqualTo(200);
                softly.assertThat(storages.getById(UserRole.ADMIN, storage.getId()).getActive()).as("Archived %s", storage.getId()).isFalse();
                storages.untrackForCleanup(storage.getId());
            } catch (Exception | AssertionError error) { softly.fail("Cleanup " + storage.getId(), error); }
        }
        softly.assertAll();
    }
}

