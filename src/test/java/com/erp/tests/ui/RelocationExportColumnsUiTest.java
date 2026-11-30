package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationExportColumnsFixture;
import com.erp.pages.ExportAnalyticsPage;
import com.erp.pages.RelocationFiltersPage;
import com.erp.pages.RelocationPage;
import com.erp.pages.components.DateRangePickerComponent;
import com.erp.utils.assertions.RelocationExportColumnsAssertions;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Експорт даних")
@Feature("Переміщення — порядок колонок, групи та kind")
@BrowserTimezone(BrowserTimezone.KYIV)
public class RelocationExportColumnsUiTest extends BaseUITest {
    private RelocationExportColumnsFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        data = new RelocationExportColumnsFixture(testContext, apiExecutor);
        data.arrangeKinds();
    }

    @Test(priority = 1)
    @TestCaseId("TC-REL-COL-UI-001")
    public void globalExportDownloadsCorrectColumnsAndAllKinds() throws Exception {
        var exportPage = new ExportAnalyticsPage(page).open().selectRelocationsExport();
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .selectPreset(DateRangePickerComponent.PRESET_1_DAY);
        var today = data.today;
        var bytes = exportPage.downloadRelocationsWorkbook(today, today);
        RelocationExportColumnsAssertions.assertKinds(bytes, data);
        RelocationExportColumnsAssertions.assertJournalMatches(bytes, data, data.journalOracle());
        exportPage.attachScreenshot("Переміщення — фактичне завантаження Excel");
    }

    @Test(priority = 2)
    @TestCaseId("TC-REL-COL-UI-002")
    public void sentAndReceivedScreensMatchExportedResourceAmounts() throws Exception {
        // Two identical transfers appear as two journal entries and four Excel resource positions.
        var transfers = data.transfers();
        var transfer = transfers.getFirst();
        var sentFilters = new RelocationFiltersPage(page).open("sent");
        sentFilters.replaceLocation("Від кого", transfer.sender().getName(), transfer.sender().getId());
        var sent = new RelocationPage(page);
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .selectPreset(DateRangePickerComponent.PRESET_1_DAY);
        sent.waitForJournalDataSettled();
        assertThat(transfers).hasSize(4);
        assertVisibleTransfers(sent, transfers);
        sent.attachScreenshot("Видано — чотири окремі переміщення");
        var receivedFilters = new RelocationFiltersPage(page).open("received");
        receivedFilters.replaceLocation("Кому", transfer.recipient().getName(), transfer.recipient().getId());
        var received = new RelocationPage(page);
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .selectPreset(DateRangePickerComponent.PRESET_1_DAY);
        received.waitForJournalDataSettled();
        var receivedTransfers = transfers.stream()
                .filter(entry -> entry.recipient().getId().equals(transfer.recipient().getId())).toList();
        assertThat(receivedTransfers).hasSize(2);
        assertVisibleTransfers(received, receivedTransfers);
        received.attachScreenshot("Отримано — два переміщення з однаковими позиціями");
        var exportPage = new ExportAnalyticsPage(page).open().selectRelocationsExport();
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .selectPreset(DateRangePickerComponent.PRESET_1_DAY);
        var today = data.today;
        RelocationExportColumnsAssertions.assertJournalMatches(exportPage.downloadRelocationsWorkbook(today, today),
                data, data.journalOracle());
    }

    private void assertVisibleTransfers(RelocationPage journal, List<RelocationExportColumnsFixture.Transfer> transfers) {
        var rows = page.getByRole(AriaRole.TABPANEL).locator("tbody tr[data-testid^='relocation-row-']");
        page.waitForCondition(() -> rows.count() == transfers.size());
        for (var transfer : transfers) {
            long id = transfer.relocation().getId();
            var row = rows.and(page.getByTestId("relocation-row-" + id));
            PlaywrightAssertions.assertThat(row).containsText(transfer.sender().getName());
            PlaywrightAssertions.assertThat(row).containsText(transfer.recipient().getName());
            for (var product : data.products()) {
                double expected = product.getId().equals(data.products().getFirst().getId()) ? 3.75 : 4.75;
                assertThat(journal.getResourceAmountInRow(id, product.getName())).isEqualTo(expected);
            }
        }
    }

    @Test(priority = 3)
    @TestCaseId("TC-REL-COL-UI-003")
    public void globalCheckboxDefaultsOffAndSwitchesBatchRowsWithoutLosingQuantities() throws Exception {
        var exportPage = new ExportAnalyticsPage(page).open().selectRelocationsExport();
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .selectPreset(DateRangePickerComponent.PRESET_1_DAY);
        var checkbox = page.getByTestId("export-analytics-include-batches");
        checkbox.waitFor();
        var softly = new org.assertj.core.api.SoftAssertions();
        softly.assertThat(exportPage.relocationBatchesCheckbox().count()).as("Точний підпис Включити партії та техкарти").isEqualTo(1);
        softly.assertThat(checkbox.isChecked()).as("Default checkbox state").isFalse();
        var today = data.today;
        java.util.Map<String, java.math.BigDecimal> aggregate = null;
        for (boolean batches : java.util.List.of(false, true, false)) {
            checkbox.setChecked(batches);
            exportPage.attachScreenshot("TC-REL-COL-UI-003 — include_batches=" + batches);
            var rows = com.erp.utils.helpers.XlsxWorkbookReader.firstSheet(exportPage.downloadRelocationsWorkbook(today, today, batches));
            var header = rows.getFirst();
            softly.assertThat(header).as("Exact headers for batches=%s", batches)
                    .containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(batches, true));
            var ids = data.transfers().stream().map(t -> String.valueOf(t.relocation().getId())).toList();
            var own = rows.stream().skip(1).filter(r -> ids.contains(r.getFirst())).toList();
            softly.assertThat(own).hasSize(batches ? 12 : 8);
            var totals = new java.util.TreeMap<String, java.math.BigDecimal>();
            var batchAmounts = new java.util.TreeMap<String, java.math.BigDecimal>();
            for (var row : own) {
                var product = row.get(header.indexOf("Назва"));
                var amount = new java.math.BigDecimal(row.get(header.indexOf("Кількість")).replace(',', '.'));
                totals.merge(row.getFirst() + ":" + product, amount, java.math.BigDecimal::add);
                if (batches) {
                    String batch = row.get(header.indexOf("Партія"));
                    softly.assertThat(batchAmounts.put(row.getFirst() + ":" + product + ":" + batch, amount))
                            .as("No duplicate batch rows in export").isNull();
                    softly.assertThat(row.get(header.indexOf("Тех карта"))).isBlank();
                    softly.assertThat(amount).isIn(new java.math.BigDecimal("1.25"),new java.math.BigDecimal("2.5"),new java.math.BigDecimal("4.75"));
                }
            }
            softly.assertThat(totals).hasSize(8);
            for (var transfer : data.transfers()) for (var product : data.products()) {
                var expected = product.getId().equals(data.products().getFirst().getId()) ? "3.75" : "4.75";
                softly.assertThat(totals.get(transfer.relocation().getId() + ":" + product.getName())).isEqualByComparingTo(expected);
                if (batches) {
                    var expectedBatches = data.expectedBatchAmounts(transfer.relocation().getId(), product.getName());
                    String prefix = transfer.relocation().getId() + ":" + product.getName() + ":";
                    var actualBatches = new java.util.TreeMap<String, java.math.BigDecimal>();
                    batchAmounts.forEach((key, value) -> {
                        if (key.startsWith(prefix)) actualBatches.put(key.substring(prefix.length()), value);
                    });
                    softly.assertThat(actualBatches.keySet()).as("Exact batch numbers for %s", prefix)
                            .containsExactlyInAnyOrderElementsOf(expectedBatches.keySet());
                    expectedBatches.forEach((batch, amount) -> softly.assertThat(actualBatches.get(batch))
                            .as("Batch quantity for %s%s", prefix, batch).isEqualByComparingTo(amount));
                }
            }
            if (aggregate == null) aggregate = totals;
            else softly.assertThat(totals).as("Quantities survive mode change").isEqualTo(aggregate);
        }
        softly.assertAll();
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }
}
