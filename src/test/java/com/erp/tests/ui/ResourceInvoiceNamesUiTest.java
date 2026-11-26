package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceInvoiceNamesFixture;
import com.erp.pages.ResourceEditPage;
import com.erp.pages.ResourcesListPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Locator;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Master Data")
@Feature("Ресурси — назви з накладних")
public class ResourceInvoiceNamesUiTest extends BaseUITest {
    private ResourceInvoiceNamesFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void prepareInvoiceNames() {
        data = new ResourceInvoiceNamesFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.restricted.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInvoiceNames() { if (data != null) data.cleanup(); }

    private ResourcesListPage dictionary(String term) {
        page.navigate(ConfigProvider.getBaseUrl() + "/resources");
        return new ResourcesListPage(page).waitForLoaded().searchAndWait(term);
    }

    @Test
    @TestCaseId("TC-RES-INAMES-UI-001")
    @Description("Hover справжнього рядка: computed underline/dotted/offset як у Тех. карта виробництва; tooltip з усіма ACCOUNTING назвами. Ресурс без назв не має trigger.")
    public void namesHaveDottedUnderlineAndCompleteTooltip() {
        var list = dictionary(data.marker);
        Locator trigger = list.invoiceNamesTrigger(data.aliasOnly.getId());
        assertThat(trigger).isVisible();
        assertThat(trigger).hasCSS("text-decoration-line", "underline");
        assertThat(trigger).hasCSS("text-decoration-style", "dotted");
        assertThat(trigger).hasCSS("text-underline-offset", "3px");
        var tooltip = list.invoiceNamesTooltip(data.aliasOnly.getId());
        attachScreenshot("TC-RES-INAMES-UI-001 — назви у tooltip");
        for (String alias : data.aliases) assertThat(tooltip).containsText(alias);
        assertThat(tooltip).containsText("Назви в накладних");
        assertThat(tooltip).not().containsText(data.flightTerm);
        assertThat(list.invoiceNamesTrigger(data.plain.getId())).hasCount(0);
        assertThat(list.resourceRow(data.plain.getName()).locator("td").nth(1).locator("mark")).hasCount(1);
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-RES-INAMES-UI-002")
    @Description("Реальне поле пошуку: збіг лише в двох назвах накладних, один рядок без недоступного sibling; дрібний підпис і такі самі mark, як у назві ресурсу.")
    public void aliasOnlySearchShowsSmallHighlightedSubtitle() {
        String query = data.aliasTerm.toLowerCase(Locale.ROOT);
        var list = dictionary(query);
        assertThat(list.resourceRow(data.aliasOnly.getName())).isVisible();
        assertThat(list.resourceRow(data.hidden.getName())).hasCount(0);
        assertThat(page.locator("table tbody tr")).hasCount(1);
        Locator subtitle = list.invoiceMatch(data.aliasOnly.getId());
        assertThat(subtitle).isVisible();
        for (String alias : data.aliases) assertThat(subtitle).containsText(alias);
        assertThat(subtitle.locator("mark")).hasCount(2);
        var marks = subtitle.locator("mark").allTextContents();
        assertThat(marks).allSatisfy(text -> assertThat(text.toLowerCase(Locale.ROOT)).isEqualTo(query));
        String aliasMarkColor = subtitle.locator("mark").first().evaluate("e => getComputedStyle(e).backgroundColor").toString();
        double subtitleSize = ((Number) subtitle.evaluate("e => parseFloat(getComputedStyle(e).fontSize)")).doubleValue();
        double nameSize = ((Number) list.invoiceNamesTrigger(data.aliasOnly.getId())
                .evaluate("e => parseFloat(getComputedStyle(e).fontSize)")).doubleValue();
        assertThat(subtitleSize).isLessThan(nameSize);
        attachScreenshot("TC-RES-INAMES-UI-002 — пошук за назвою накладної");
        list.searchAndWait(data.bothTerm);
        Locator nameMark = list.invoiceNamesTrigger(data.both.getId()).locator("mark");
        assertThat(nameMark).hasCount(1);
        assertThat(nameMark.evaluate("e => getComputedStyle(e).backgroundColor")).isEqualTo(aliasMarkColor);
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-RES-INAMES-UI-003")
    @Description("Уточнення користувача 2026-11-25: лапки не обов'язкові. Підпис починається У накладній: і показує точні відповідні назви; наявність або відсутність лапок не визначає результат.")
    public void aliasSubtitleShowsMatchingInvoiceNames() {
        var list = dictionary(data.aliasTerm);
        var subtitle = list.invoiceMatch(data.aliasOnly.getId());
        assertThat(subtitle).isVisible();
        attachScreenshot("TC-RES-INAMES-UI-003 — формат підпису");
        String text = subtitle.innerText();
        Allure.addAttachment("Actual invoice-match text", text);
        assertThat(text).startsWith("У накладній: ");
        for (String alias : data.aliases) assertThat(text).contains(alias);
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-RES-INAMES-UI-004")
    @Description("Якщо назва сама містить пошук, підпис відсутній навіть за збігу alias. Name-only, очищення пошуку та відсутній збіг працюють без залишкового підпису.")
    public void canonicalNameMatchSuppressesInvoiceSubtitle() {
        var list = dictionary(data.bothTerm.toLowerCase(Locale.ROOT));
        assertThat(list.resourceRow(data.both.getName())).isVisible();
        assertThat(list.invoiceMatch(data.both.getId())).hasCount(0);
        assertThat(list.invoiceNamesTrigger(data.both.getId()).locator("mark")).hasCount(1);
        attachScreenshot("TC-RES-INAMES-UI-004 — збіг у назві без підпису");
        list.searchAndWait(data.plain.getName());
        assertThat(list.resourceRow(data.plain.getName())).isVisible();
        assertThat(list.invoiceMatch(data.plain.getId())).hasCount(0);
        list.searchAndWait("");
        assertThat(list.resourceRow(data.aliasOnly.getName())).isVisible();
        assertThat(list.invoiceMatch(data.aliasOnly.getId())).hasCount(0);
        list.searchAndWait(data.marker + "-missing");
        assertThat(list.isEmptyStateVisible()).isTrue();
        data.assertUnchanged();
    }

    @Test
    @TestCaseId("TC-RES-INAMES-UI-005")
    @Description("Перевірити назви в tooltip і відкрити цей ресурс через олівець /resources/update/:id. Усі назви накладних видимі після відкриття й після перезавантаження; сусід без назв не успадковує їх.")
    public void resourceCardDisplaysInvoiceNamesAfterReload() {
        var list = dictionary(data.aliasOnly.getName());
        Allure.step("Звірити всі назви накладних у довіднику", () -> {
            Locator tooltip = list.invoiceNamesTooltip(data.aliasOnly.getId());
            for (String alias : data.aliases) {
                assertThat(tooltip).containsText(alias);
            }
            attachScreenshot("TC-RES-INAMES-UI-005 — назви у tooltip перед відкриттям картки");
        });

        var softly = new SoftAssertions();
        String cardUrl = ConfigProvider.getBaseUrl() + "/resources/update/" + data.aliasOnly.getId();
        Allure.step("Відкрити картку олівцем і звірити назви", () -> {
            list.openResourceCard(data.aliasOnly.getId());
            assertThat(page).hasURL(cardUrl);
            assertCardInvoiceNames(softly, "після відкриття");
        });
        Allure.step("Перезавантажити картку і повторно звірити назви", () -> {
            page.reload();
            new ResourceEditPage(page).waitForLoaded();
            assertThat(page).hasURL(cardUrl);
            assertCardInvoiceNames(softly, "після перезавантаження");
        });
        Allure.step("Переконатися, що сусідня картка не показує чужі назви", () -> {
            new ResourceEditPage(page).open(data.plain.getId(), data.restricted.getId());
            for (String alias : data.aliases) {
                softly.assertThat(page.locator("main").getByText(alias,
                        new Locator.GetByTextOptions().setExact(true)).count()).isZero();
            }
        });
        data.assertUnchanged();
        softly.assertAll();
    }

    private void assertCardInvoiceNames(SoftAssertions softly, String phase) {
        Locator card = page.locator("main");
        for (String alias : data.aliases) {
            Locator name = card.getByText(alias, new Locator.GetByTextOptions().setExact(true));
            softly.assertThatCode(() -> assertThat(name).isVisible())
                    .as("Картка показує %s %s", alias, phase).doesNotThrowAnyException();
        }
        attachScreenshot("TC-RES-INAMES-UI-005 — картка " + phase);
        Allure.addAttachment("Текст картки " + phase, card.innerText());
    }
}
