package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ProductionResponsiveFixture;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.ProductionPage;
import com.erp.pages.ProductionResponsivePage;
import com.microsoft.playwright.Locator;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Виробництво")
@Feature("CPMA-1263 — журнал без горизонтальної прокрутки")
@BrowserTimezone(BrowserTimezone.KYIV)
public class ProductionResponsiveUiTest extends BaseUITest {
    private static final String GROUP = "production-responsive";
    private static final String PRODUCTION = "TC-MFG-RESP-UI-001";
    private static final String DISASSEMBLE = "TC-MFG-RESP-UI-002";
    private static final String NON_SERIES = "TC-MFG-RESP-UI-003";
    private static final DateTimeFormatter UI_DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private ProductionResponsiveFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new ProductionResponsiveFixture(testContext, apiExecutor);
        data.prepare();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.storageId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupResponsiveData() {
        if (data != null) data.cleanup();
    }

    @Test(groups = GROUP)
    @TestCaseId(PRODUCTION)
    @Description("Серійний запис переходить від окремих колонок до згрупованого рядка й картки. "
            + "Регресія CPMA-1263: на 768–769 CSS px панель дій має вміщатися у вікно.")
    public void productionAdaptsWithoutHorizontalScroll() {
        var record = data.productionRecord();
        var journal = openJournal();
        var row = journal.record("production", record.getId(), record.getBatchNumber());
        String shift = record.getShift() == null ? "Зміна не вказана" : record.getShift().getName();
        verifyJournal(journal, row, PRODUCTION,
                new Columns(List.of("Локація", "Зміна", "Номер партії"), List.of("Локація Зміна"),
                        List.of("Зміна", "Номер партії")),
                List.of(record.getProduct().getName(), record.getBatchNumber(), record.getStorage().getName(),
                        record.getTechnologicalMap().getName(), shift, UI_DATE.format(record.getDate())),
                List.of(List.of(record.getProduct().getName(), record.getBatchNumber()),
                        List.of(record.getStorage().getName(), shift)),
                "/production/update/" + record.getId() + "?storageId=" + data.storageId(),
                data::assertProductionUnchanged);
    }

    @Test(groups = GROUP)
    @TestCaseId(DISASSEMBLE)
    @Description("Обрати «Розбір» і перевірити групування полів та перехід до картки без горизонтальної прокрутки. "
            + "Регресія CPMA-1263: на 768–769 CSS px панель дій має вміщатися у вікно.")
    public void disassembleAdaptsWithoutHorizontalScroll() {
        var record = data.createDisassemble();
        var journal = openJournal();
        journal.selectDisassemble();
        String outputBatch = record.getOutputs().getFirst().getBatchNumber();
        assertThat(outputBatch).isNotBlank();
        var row = journal.record("disassemble", record.getId(), outputBatch);
        String shift = record.getShift() == null ? "Зміна не вказана" : record.getShift().getName();
        verifyJournal(journal, row, DISASSEMBLE,
                new Columns(List.of("Локація", "Зміна", "Номер партії"), List.of("Локація Зміна"),
                        List.of("Зміна", "Номер партії")),
                List.of(record.getItemForDisassemble().getName(), outputBatch, record.getStorage().getName(),
                        record.getTechnologicalMap().getName(), shift, UI_DATE.format(record.getDate())),
                List.of(List.of(record.getItemForDisassemble().getName(), outputBatch),
                        List.of(record.getStorage().getName(), shift)),
                "/updateDisassemble/" + record.getId() + "?storageId=" + data.storageId(),
                () -> data.assertUnchanged(record));
    }

    @Test(groups = GROUP)
    @TestCaseId(NON_SERIES)
    @Description("Несерійний запис із довгою назвою зберігає опис, кількість людей і сировину в компактному рядку та картці без горизонтальної прокрутки.")
    public void nonSeriesAdaptsWithoutHorizontalScroll() {
        var record = data.createNonSeries();
        var journal = openJournal();
        new AppSidebarPage(page).openPageTab("Несерійне виробництво");
        var row = journal.record("non-series-production", record.getId(), record.getProduct());
        verifyJournal(journal, row, NON_SERIES,
                new Columns(List.of("Локація", "Люди", "Опис"), List.of("Локація Люди", "Продукт Опис"),
                        List.of("Люди", "Опис")),
                List.of(record.getProduct(), record.getStorage().getName(), record.getDescription(),
                        record.getWorkerQty().toString(), record.getAmount().stripTrailingZeros().toPlainString(),
                        record.getResourceUsageList().getFirst().getResource().getName(), UI_DATE.format(record.getStart())),
                List.of(List.of(record.getProduct(), record.getDescription()),
                        List.of(record.getStorage().getName(), "Люди: " + record.getWorkerQty())),
                "/non-series-production/update/" + record.getId(), () -> data.assertUnchanged(record));
    }

    private ProductionResponsivePage openJournal() {
        var journal = new ProductionResponsivePage(page);
        journal.resize(2048);
        new ProductionPage(page).open();
        return journal;
    }

    private void verifyJournal(ProductionResponsivePage journal, Locator row, String testId,
                               Columns columns, List<String> recordValues, List<List<String>> stackedValues,
                               String editPath, Runnable assertUnchanged) {
        row.waitFor();
        SoftAssertions.assertSoftly(softly -> {
            for (int width : List.of(2048, 1920, 1919, 1440, 1024, 1023, 769, 768, 767, 375, 2048, 375)) {
                Allure.step("Перевірити запис і доступну ширину на " + width + " CSS px", () -> {
                    journal.resize(width);
                    assertThat(row.count()).as("Один власний запис на ширині %s", width).isOne();
                    var headers = journal.headers(row);
                    var overflow = journal.horizontalOverflow(row);
                    Allure.addAttachment("Ширина, заголовки та переповнення",
                            "width=" + width + "; headers=" + headers + "; overflow=" + overflow
                                    + "; navigation=" + journal.navigationScrollWidth());
                    journal.attachScreenshot(testId + " — " + width + " CSS px");
                    softly.assertThat(overflow).as("Горизонтальне переповнення на %s px", width).isEmpty();
                    softly.assertThat(row.innerText()).as("Дані запису на %s px", width)
                            .contains(recordValues.toArray(String[]::new));
                    softly.assertThat(journal.editLink(row).isVisible()).as("Редагувати на %s px", width).isTrue();
                    softly.assertThat(journal.deleteButton(row).isEnabled()).as("Видалити на %s px", width).isTrue();
                    if (width == 2048) {
                        softly.assertThat(headers).as("Окремі колонки на %s px", width)
                                .containsAll(columns.full());
                    } else if (width == 1440) {
                        softly.assertThat(headers).as("Згруповані колонки на %s px", width)
                                .containsAll(columns.compact()).doesNotContainAnyElementsOf(columns.compactHidden());
                        for (var values : stackedValues) {
                            var inOrder = Pattern.compile(Pattern.quote(values.getFirst()) + ".*" +
                                    Pattern.quote(values.getLast()), Pattern.DOTALL);
                            softly.assertThat(row.locator("td").allInnerTexts())
                                    .as("Значення розміщені в одній клітинці: %s", values)
                                    .anyMatch(inOrder.asPredicate());
                        }
                    } else if (width < 1024) {
                        softly.assertThat(headers).as("Картка на %s px", width).isEmpty();
                    }
                });
            }
            Allure.step("Відкрити редагування власного запису на 375 CSS px", () -> {
                var edit = journal.editLink(row);
                softly.assertThat(edit.getAttribute("href")).isEqualTo(editPath);
                edit.click();
                softly.assertThat(page.url()).endsWith(editPath);
                journal.attachScreenshot(testId + " — відкрито редагування");
            });
            Allure.step("Повторний API GET підтверджує незмінність запису", () ->
                    softly.assertThatCode(assertUnchanged::run).doesNotThrowAnyException());
        });
    }

    private record Columns(List<String> full, List<String> compact, List<String> compactHidden) { }
}
