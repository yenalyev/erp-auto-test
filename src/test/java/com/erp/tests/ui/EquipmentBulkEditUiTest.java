package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.*;
import com.erp.fixtures.EquipmentBulkEditFixture;
import com.erp.pages.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.net.URI;
import java.util.*;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("CPMA-5854 Масове редагування майна")
public class EquipmentBulkEditUiTest extends BaseUITest {
    private EquipmentBulkEditFixture fixture;
    private EquipmentListPage list;
    private EquipmentBulkEditDialog dialog;

    @BeforeMethod(alwaysRun = true)
    public void arrange() {
        fixture = new EquipmentBulkEditFixture(testContext, apiExecutor); fixture.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, fixture.data.targetId);
        list = new EquipmentListPage(page); dialog = new EquipmentBulkEditDialog(page);
    }
    @AfterMethod(alwaysRun = true)
    public void cleanup() { if (fixture != null) fixture.cleanup(); }

    private void select(String suffix) { list.selectGroupByName(fixture.data.marker + "-" + suffix); }
    private List<Long> create(String suffix, int count, EquipmentProvider provider) {
        return fixture.create(suffix, count, provider, false);
    }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-UI-001")
    @Description("Ретест переповнення модалки: Chromium 1280×720, 10 позицій/11 одиниць, повна назва 126 символів. Ellipsis та межі всіх рядків, кількостей, бейджів і кнопок до/після Ще 7 позицій…, прокрутки й повторного відкриття. Скасування зберігає повні GET snapshots. Історичний дефект dev 11.12.2026: 1428/1441 проти 864 px; assert перевіряє очікувані межі.")
    public void groupedCountCollapsedListScrollAndReopen() {
        page.setViewportSize(1280, 720);
        List<Long> ids = new ArrayList<>(); List<String> names = new ArrayList<>();
        names.add(("А-" + "Довга назва майна ".repeat(8)).substring(0, 126 - fixture.data.marker.length() - 1).strip());
        String fullName = fixture.data.marker + "-" + names.getFirst();
        assertThat(fullName.length()).isBetween(120, 130);
        for (int i = 1; i < 10; i++) names.add("Позиція-" + i);
        for (int i = 0; i < names.size(); i++) ids.addAll(create(names.get(i), i == 0 ? 2 : 1, EquipmentProvider.GOVERNMENT));
        var before = fixture.snapshots(ids);
        list.open(); assertThat(dialog.trigger()).isHidden();
        names.forEach(this::select); list.filterBySearch(fixture.data.marker);
        assertThat(dialog.trigger()).hasText("Редагувати вибране (11)");
        var send = page.getByTestId("equipment-send-selected");
        assertThat(dialog.trigger().boundingBox().x).isGreaterThan(send.boundingBox().x);
        assertThat(dialog.trigger().locator("svg.lucide-pencil")).hasCount(1);
        assertThat((String) dialog.trigger().evaluate("e => getComputedStyle(e).borderTopStyle")).isEqualTo("solid");
        dialog.open();
        assertThat(dialog.root()).containsText("Зміни застосуються до 11 одиниць майна");
        assertThat(dialog.root()).containsText("10 позицій · 11 од.");
        assertThat(dialog.root().locator("li")).hasCount(3);
        assertThat(dialog.root().locator("li").first()).containsText("2 од.");
        var name = dialog.root().locator("li span[title]").first();
        assertThat(name).hasAttribute("title", fullName);
        assertThat(name).hasText(fullName);
        assertThat(name.evaluate("e => getComputedStyle(e).textOverflow")).isEqualTo("ellipsis");
        assertThat(name.evaluate("e => getComputedStyle(e).overflowX")).isEqualTo("hidden");
        assertThat(name.evaluate("e => getComputedStyle(e).whiteSpace")).isEqualTo("nowrap");
        assertThat((Boolean) name.evaluate("e => e.scrollWidth > e.clientWidth")).isTrue();
        var layout = new org.assertj.core.api.SoftAssertions();
        Allure.addAttachment("TC-EQU-BULK-UI-001 — long name", "length=" + fullName.length() + "\n" + fullName);
        dialog.assertHorizontalBounds(layout, "collapsed");
        attachScreenshot("TC-EQU-BULK-UI-001 — collapsed selection");
        assertThat(dialog.toggle()).hasText("Ще 7 позицій…"); dialog.toggle().click();
        assertThat(dialog.root().locator("li")).hasCount(10); assertThat(dialog.toggle()).hasText("Згорнути");
        dialog.assertHorizontalBounds(layout, "expanded");
        attachScreenshot("TC-EQU-BULK-UI-001 — expanded selection");
        Locator ul = dialog.root().locator("ul");
        assertThat(((Number) ul.evaluate("e => e.clientHeight")).intValue()).isLessThanOrEqualTo(197);
        assertThat((Boolean) ul.evaluate("e => e.scrollHeight > e.clientHeight")).isTrue();
        ul.hover(); page.mouse().wheel(0, 600);
        page.waitForCondition(() -> ((Number) ul.evaluate("e => e.scrollTop")).intValue() > 0);
        attachScreenshot("TC-EQU-BULK-UI-001 — expanded scrolled selection");
        dialog.assertHorizontalBounds(layout, "expanded-scrolled");
        dialog.cancel(); dialog.open(); assertThat(dialog.root().locator("li")).hasCount(3);
        dialog.assertHorizontalBounds(layout, "reopened");
        attachScreenshot("TC-EQU-BULK-UI-001 — reopened selection");
        dialog.cancel(); fixture.assertUnchanged(before); layout.assertAll();
    }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-UI-002")
    @Description("Однакові джерела: усі 6 бейджів актуального довідника, включно з погодженим 16.12 Особисте; попередній вибір, ✓ і темний бейдж з кількістю; один radio, disabled Save до зміни/після повернення. До 3 позицій без toggle. Скасування не змінює дані.")
    public void commonProviderPrefillAndDirtyState() {
        var ids = create("same", 2, EquipmentProvider.GOVERNMENT);
        var before = fixture.snapshots(ids); list.open(); select("same"); dialog.open();
        attachScreenshot("TC-EQU-BULK-UI-002 — shared provider");
        assertThat(dialog.root().locator("li")).hasCount(1); assertThat(dialog.toggle()).isHidden();
        assertThat(dialog.root()).containsText("Зараз у всіх: МОУ");
        assertThat(dialog.badge("government")).hasAttribute("aria-checked", "true");
        assertThat(dialog.badge("government")).containsText("2 од.");
        assertThat(dialog.badge("government").locator("svg")).hasCount(1);
        assertThat(dialog.badge("government").evaluate("e => getComputedStyle(e).backgroundColor"))
                .isNotEqualTo(dialog.badge("volunteer").evaluate("e => getComputedStyle(e).backgroundColor"));
        assertThat(dialog.submit()).isDisabled(); dialog.badge("volunteer").click();
        assertThat(dialog.root().locator("[role=radio][aria-checked=true]")).hasCount(1);
        assertThat(dialog.submit()).isEnabled(); dialog.badge("government").click();
        assertThat(dialog.submit()).isDisabled();
        Allure.step("Перевірити повний довідник і взаємовиключний вибір кожного джерела", () -> {
            assertThat(dialog.root().locator("[role=radio]")).hasCount(6);
            for (var option : Map.of("marikeit", "МАРІКЕЙТ", "bgv", "БГВ", "arsenal", "АРСЕНАЛ",
                    "volunteer", "Інше (волонтери, тощо)", "personal", "Особисте").entrySet()) {
                assertThat(dialog.badge(option.getKey())).hasText(option.getValue());
                dialog.badge(option.getKey()).click();
                assertThat(dialog.badge(option.getKey())).hasAttribute("aria-checked", "true");
                assertThat(dialog.badge(option.getKey()).locator("svg")).hasCount(1);
                assertThat(dialog.root().locator("[role=radio][aria-checked=true]")).hasCount(1);
                assertThat(dialog.submit()).isEnabled();
            }
            attachScreenshot("TC-EQU-BULK-UI-002 — all dictionary providers");
            dialog.badge("government").click(); assertThat(dialog.submit()).isDisabled();
        });
        dialog.cancel(); fixture.assertUnchanged(before);
        var extra = new ArrayList<>(create("same-b", 1, EquipmentProvider.GOVERNMENT));
        extra.addAll(create("same-c", 1, EquipmentProvider.GOVERNMENT));
        var extraBefore = fixture.snapshots(extra);
        list.open(); select("same"); select("same-b"); select("same-c"); dialog.open();
        assertThat(dialog.root().locator("li")).hasCount(3); assertThat(dialog.toggle()).isHidden();
        dialog.cancel(); fixture.assertUnchanged(before); fixture.assertUnchanged(extraBefore);
        list.open(); select("same-b"); assertThat(dialog.trigger()).hasText("Редагувати вибране (1)");
        dialog.open(); assertThat(dialog.root().locator("li")).hasCount(1); dialog.cancel();
        fixture.assertUnchanged(extraBefore);
    }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-UI-003")
    @Description("Ретест скидання DESC після масового редагування: 2+1 одиниці з різними джерелами, пошук, реальний клік Назва DESC, PUT {ids,provider:VOLUNTEER}. Очікується незмінний sort=name,DESC,ignorecase в кожному reload, порядок mixed-b → mixed-a, збережений пошук і workspace, toast та очищений вибір. Повторні GET перевіряють зміну лише provider й незмінний контроль. Історичний дефект dev 11.12.2026: reload надсилав name,ASC; assert перевіряє очікувану поведінку.")
    public void mixedProvidersSaveAndPreserveFiltersAndSort() {
        var ids = new ArrayList<>(create("mixed-a", 2, EquipmentProvider.GOVERNMENT));
        ids.addAll(create("mixed-b", 1, EquipmentProvider.VOLUNTEER));
        var control = fixture.snapshots(create("control", 1, EquipmentProvider.GOVERNMENT));
        var before = fixture.snapshots(ids); list.open(); select("mixed-a"); select("mixed-b");
        list.filterBySearch(fixture.data.marker + "-mixed");
        List<String> queries = new ArrayList<>();
        page.onRequest(r -> { if (r.method().equals("GET") && r.url().contains("/equipment/grouped")) queries.add(
                java.net.URLDecoder.decode(URI.create(r.url()).getRawQuery(), java.nio.charset.StandardCharsets.UTF_8)); });
        Allure.addAttachment("TC-EQU-BULK-UI-003 — table headers", page.locator("thead").allTextContents().toString());
        var header = page.locator("[data-slot='table-head']").filter(new Locator.FilterOptions().setHasText("Назва")).first();
        var sortButton = header.locator("button");
        Allure.step("Установити Назва DESC реальним кліком і перевірити початковий порядок", () -> {
            page.waitForResponse(r -> r.request().method().equals("GET") && r.url().contains("/equipment/grouped"),
                    () -> { if (sortButton.count() > 0) sortButton.first().click(); else header.click(); });
            list.waitForTableSettled();
        });
        assertThat(queries).isNotEmpty(); String query = queries.getLast();
        assertThat(query).contains("sort=name,DESC,ignorecase");
        Locator rows = page.locator("[data-slot='table-container']").first().locator("tbody tr")
                .filter(new Locator.FilterOptions().setHasText(fixture.data.marker + "-mixed"));
        assertThat(rows).hasCount(2);
        assertThat(rows.first()).containsText(fixture.data.marker + "-mixed-b");
        assertThat(rows.last()).containsText(fixture.data.marker + "-mixed-a");
        assertThat(dialog.trigger()).hasText("Редагувати вибране (3)");
        attachScreenshot("TC-EQU-BULK-UI-003 — name DESC before save");
        dialog.open(); attachScreenshot("TC-EQU-BULK-UI-003 — mixed sources");
        assertThat(dialog.root().locator("[role=radio][aria-checked=true]")).hasCount(0);
        assertThat(dialog.root()).containsText("Зараз джерела різні. Виберіть одне, щоб застосувати до всіх.");
        assertThat(dialog.badge("government")).containsText("2 од.");
        assertThat(dialog.badge("volunteer")).containsText("1 од.");
        assertThat(dialog.submit()).isDisabled(); dialog.badge("volunteer").click();
        int beforeSave = queries.size();
        var reload = Allure.step("Зберегти джерело і дочекатися відповіді оновлення таблиці", () ->
                page.waitForResponse(r -> r.request().method().equals("GET") && r.url().contains("/equipment/grouped"), () -> {
                    var response = page.waitForResponse(r -> r.request().method().equals("PUT")
                            && r.url().endsWith("/equipment/provider"), () -> dialog.submit().click());
                    Allure.addAttachment("TC-EQU-BULK-UI-003 — provider PUT payload", response.request().postData());
                    Allure.addAttachment("TC-EQU-BULK-UI-003 — provider PUT response", response.text());
                    assertThat(response.status()).isEqualTo(200);
                    assertThat(response.text()).contains("\"updated\":3");
                }));
        assertThat(reload.status()).isEqualTo(200); reload.finished();
        assertThat(dialog.root()).isHidden(); assertThat(dialog.trigger()).isHidden();
        assertThat(page.getByText("Оновлено 3 одиниці майна", new Page.GetByTextOptions().setExact(true))).isVisible();
        list.waitForTableSettled();
        fixture.assertProviderOnly(before, "VOLUNTEER"); fixture.assertUnchanged(control);
        attachScreenshot("TC-EQU-BULK-UI-003 — saved selection cleared");
        Allure.addAttachment("TC-EQU-BULK-UI-003 — grouped queries before and after save",
                "before=" + query + "\nafter=" + queries.subList(beforeSave, queries.size()));
        Allure.addAttachment("TC-EQU-BULK-UI-003 — saved table rows", rows.allTextContents().toString());
        Allure.step("Перевірити збережені фільтри, DESC у всіх reload і порядок рядків", () -> {
            var checks = new org.assertj.core.api.SoftAssertions();
            checks.assertThat(page.getByPlaceholder("Пошук за назвою, інв.№, S/N").inputValue())
                    .as("Пошук збережений").isEqualTo(fixture.data.marker + "-mixed");
            checks.assertThat(queries.subList(beforeSave, queries.size())).as("Кожне перечитування зберігає весь query")
                    .isNotEmpty().allSatisfy(actual -> assertThat(actual).isEqualTo(query));
            var names = rows.allTextContents();
            checks.assertThat(names).hasSize(2);
            if (names.size() == 2) {
                checks.assertThat(names.getFirst()).as("Перший рядок DESC").contains(fixture.data.marker + "-mixed-b");
                checks.assertThat(names.getLast()).as("Останній рядок DESC").contains(fixture.data.marker + "-mixed-a");
            }
            checks.assertAll();
        });
    }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-UI-004")
    @Description("Контрольована HTTP 500 на PUT (UI error handling, не доказ rollback сервера): модалка та radio збережені, помилка у вікні, snapshots незмінні; після зняття fault реальний повтор успішний.")
    public void rejectedSaveKeepsDialogSelectionAndSupportsRetry() {
        var ids = create("failure", 2, EquipmentProvider.GOVERNMENT);
        var before = fixture.snapshots(ids); list.open(); select("failure"); dialog.open();
        dialog.badge("volunteer").click();
        page.route("**/equipment/provider", r -> r.fulfill(new Route.FulfillOptions().setStatus(500)
                .setContentType("application/json").setBody("{\"message\":\"CPMA-5854 controlled failure\"}")));
        dialog.submit().click();
        assertThat(page.getByTestId("equipment-bulk-provider-error")).isVisible();
        assertThat(dialog.root()).isVisible(); assertThat(dialog.badge("volunteer")).hasAttribute("aria-checked", "true");
        assertThat(dialog.submit()).isEnabled(); attachScreenshot("TC-EQU-BULK-UI-004 — inline save error");
        fixture.assertUnchanged(before); page.unroute("**/equipment/provider");
        dialog.submit().click(); assertThat(dialog.root()).isHidden();
        fixture.assertProviderOnly(before, "VOLUNTEER");
    }

    @Test(groups = "equipment-bulk-edit") @TestCaseId("TC-EQU-BULK-UI-005")
    @Description("Читач власної LOCATION без equipment.update бачить майно, але не кнопку масового редагування. ADMIN snapshots незмінні.")
    public void readerCannotSeeBulkEditAction() {
        var ids = create("reader", 1, EquipmentProvider.GOVERNMENT); var before = fixture.snapshots(ids);
        var reader = fixture.bindActor(getPlaywrightSessionProvider(), false);
        browserContext.clearCookies(); injectSessionCookies(apiExecutor.sessionCookies(reader), sessionCookieDomain());
        injectWorkspaceView(reader, fixture.data.targetId); list.open();
        list.filterBySearch(fixture.data.marker); assertThat(list.isEquipmentNameVisible(fixture.data.marker + "-reader")).isTrue();
        assertThat(dialog.trigger()).isHidden(); attachScreenshot("TC-EQU-BULK-UI-005 — reader workspace");
        fixture.assertUnchanged(before);
    }
}
