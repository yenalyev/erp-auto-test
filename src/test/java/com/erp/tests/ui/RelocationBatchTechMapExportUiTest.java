package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.fixtures.InventoryFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.data.factories.relocation.RelocationStockSeeder;
import com.erp.models.response.RelocationResponse;
import com.erp.pages.RelocationPage;
import com.erp.pages.components.DateRangePickerComponent;
import com.erp.test_context.ContextKey;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.erp.utils.assertions.RelocationExportColumnsAssertions;
import com.erp.pages.LogisticsExportPage;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("Excel export from received and sent relocation tabs")
@BrowserTimezone(BrowserTimezone.KYIV)
public class RelocationBatchTechMapExportUiTest extends BaseUITest {
    private RelocationFixture relocations;
    private ResourceFixture ownedResources;
    private InventoryFixture ownedInventory;
    private StorageFixture ownedStorages;
    private StorageRegionFixture ownedRegions;
    private long ownedResourceId;
    private long ownedRecipientId;
    private RelocationResponse receive;
    private RelocationResponse send;
    private long storageId;
    private long parentId;
    private String batchNumber;
    private final List<String> exportRequests = new CopyOnWriteArrayList<>();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void testSetup() {
        super.testSetup();
        exportRequests.clear();
        page.onRequest(request -> {
            if (request.url().contains("export")) {
                exportRequests.add(request.url());
            }
        });
    }

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        ownedResources = new ResourceFixture(testContext, apiExecutor);
        ownedInventory = new InventoryFixture(testContext, apiExecutor);
        ownedStorages = new StorageFixture(testContext, apiExecutor);
        ownedRegions = new StorageRegionFixture(testContext, apiExecutor);
        parentId = ownedStorages.createRootStorage("rel-xls-ui-root-").getId();
        storageId = ownedStorages.createChildStorage(parentId, "rel-xls-ui-sender-").getId();
        ownedResources.fetchSharedUnit(1);
        ownedResources.fetchSharedResourceCategory();
        ownedResourceId = ownedResources.createUniqueResource("REL-XLS-UI-").getId();
        ownedRecipientId = ownedStorages.createExternalChildStorage(storageId, "rel-xls-ui-recipient-").getId();
        testContext.set(ContextKey.RELOCATION_SUPPLIER_ID, RelocationStockSeeder.resolveSupplierStorageId());
        relocations = new RelocationFixture(testContext, apiExecutor);
        batchNumber = "REL-XLS-UI-" + java.util.UUID.randomUUID();
        var today = com.erp.utils.helpers.BusinessCalendar.today();
        receive = relocations.createExternalReceive(UserRole.ADMIN, storageId,
                ownedResourceId, 4.0, batchNumber, false, today);
        send = relocations.createSendWithBatch(UserRole.ADMIN, storageId,
                ownedRecipientId, ownedResourceId,
                2.0, batchNumber, false, today);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, storageId);
    }

    @Test(priority = 10)
    @TestCaseId("TC-REL-XLS-005")
    @Severity(SeverityLevel.CRITICAL)
    public void receiveJournalDownloadsWorkbookWithBatchColumn() throws IOException {
        RelocationPage journal = new RelocationPage(page).open().openReceivedTab();
        selectCurrentDay();
        verifyMenuAndDownloads(journal, receive.getId(), "4", "TC-REL-XLS-005");
    }

    @Test(priority = 20)
    @TestCaseId("TC-REL-XLS-006")
    @Severity(SeverityLevel.CRITICAL)
    public void sentHistoryDownloadsWorkbookWithBatchColumn() throws IOException {
        RelocationPage journal = new RelocationPage(page).open().openSentTab();
        selectCurrentDay();
        verifyMenuAndDownloads(journal, send.getId(), "2", "TC-REL-XLS-006");
    }

    private void verifyMenuAndDownloads(RelocationPage journal, long id, String amount, String caseId) throws IOException {
        journal.attachScreenshot(caseId + " — журнал за сьогодні");
        var aggregate = Allure.step("Завантажити без деталізації", journal::exportToExcel);
        UiDownloadAssertions.assertNonEmptyXlsx(aggregate.path(), aggregate.sizeBytes(), "Default relocation Excel");
        byte[] bytes = Files.readAllBytes(aggregate.path());
        Allure.addAttachment(caseId + " — агрегований файл", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), "xlsx");
        var rows = XlsxWorkbookReader.firstSheet(bytes);
        var header = rows.stream().filter(r -> r.contains("Кількість")).findFirst().orElseThrow();
        assertThat(header).containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(false, false));
        var own = rows.stream().filter(r -> r.getFirst().equals(String.valueOf(id))).toList();
        assertThat(own).hasSize(1);
        assertThat(new BigDecimal(own.getFirst().get(header.indexOf("Кількість")))).isEqualByComparingTo(amount);
        journal.attachScreenshot(caseId + " — перед попартійним експортом");
        var detailed = Allure.step("Завантажити через Попартійно", journal::exportByBatches);
        journal.attachScreenshot(caseId + " — попартійний файл завантажено");
        assertWorkbookContainsBatch(detailed.path(), detailed.sizeBytes(), id, amount);
        assertThat(exportRequests).anyMatch(url -> url.contains("include_batches=false"));
        assertThat(exportRequests).anyMatch(url -> url.contains("include_batches=true"));
    }

    @Test(priority = 30)
    @TestCaseId("TC-REL-XLS-009")
    public void logisticsDownloadsSameBaseFormat() throws IOException {
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        var logistics = new LogisticsExportPage(page).open();
        if (send.getState() != com.erp.enums.RelocationState.CREATED && send.getState() != com.erp.enums.RelocationState.CANCELLED) {
            logistics.openHistory();
        }
        selectCurrentDay();
        logistics.attachScreenshot("TC-REL-XLS-009 — Логістика за сьогодні");
        var rows = XlsxWorkbookReader.firstSheet(logistics.downloadWorkbook());
        var header = rows.stream().filter(r -> r.contains("Кількість")).findFirst().orElseThrow();
        var own = rows.stream().skip(1).filter(r -> r.getFirst().equals(String.valueOf(send.getId()))).toList();
        assertThat(own).hasSize(1);
        assertThat(new BigDecimal(own.getFirst().get(header.indexOf("Кількість")))).isEqualByComparingTo("2");
        assertThat(header).containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(false, false));
    }

    private void selectCurrentDay() {
        new DateRangePickerComponent(page, ConfigProvider.getUiTimeoutSeconds() * 1000)
                .selectPreset(DateRangePickerComponent.PRESET_1_DAY);
    }

    private void assertWorkbookContainsBatch(Path path, long size, long relocationId,
                                             String expectedAmount) throws IOException {
        UiDownloadAssertions.assertNonEmptyXlsx(path, size, "Relocation batch Excel");
        var sheets = XlsxWorkbookReader.sheets(Files.readAllBytes(path));
        Allure.addAttachment("Relocation detailed Excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(Files.readAllBytes(path)), "xlsx");
        assertThat(sheets.values().stream().flatMap(List::stream)
                .anyMatch(row -> row.contains("Партія") && row.contains("Тех карта")))
                .as("Workbook has both new columns; export requests %s; first rows %s",
                        exportRequests,
                        sheets.values().stream().flatMap(List::stream).limit(3).toList())
                .isTrue();
        List<List<String>> matchingRows = sheets.values().stream()
                .flatMap(List::stream)
                .filter(row -> row.contains(String.valueOf(relocationId)) && row.contains(batchNumber))
                .toList();
        assertThat(matchingRows)
                .as("Relocation %s with batch %s in sheets %s; requests %s; first rows: %s",
                        relocationId, batchNumber, sheets.keySet(), exportRequests,
                        sheets.values().stream().flatMap(List::stream).limit(8).toList())
                .hasSize(1);
        assertThat(exportRequests).anyMatch(url -> url.contains("/api/v1/relocations/export"));
        List<String> header = sheets.values().stream().flatMap(List::stream)
                .filter(row -> row.contains("Партія") && row.contains("Кількість"))
                .findFirst().orElseThrow();
        assertThat(header).containsExactlyElementsOf(RelocationExportColumnsAssertions.headers(true, false));
        assertThat(matchingRows.getFirst().get(header.indexOf("Тех карта"))).isIn("", "-");
        String quantity = matchingRows.getFirst().get(XlsxWorkbookReader.columnIndex(header, "Кількість"));
        assertThat(new BigDecimal(quantity)).isEqualByComparingTo(expectedAmount);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupExportScenario() {
        var errors = new java.util.ArrayList<Throwable>();
        Allure.addAttachment("Retained completed UI history", "receive=" + (receive == null ? null : receive.getId())
                + "; send=" + (send == null ? null : send.getId()));
        if (ownedResourceId != 0 && ownedInventory != null) {
            for (long location : new long[]{storageId, ownedRecipientId}) {
                if (location == 0) continue;
                try { ownedInventory.removeResourceFromStorage(location, ownedResourceId, UserRole.ADMIN); }
                catch (Throwable error) { errors.add(error); }
            }
            try {
                assertThat(ownedResources.deactivate(UserRole.ADMIN, ownedResourceId).statusCode()).isBetween(200, 299);
                assertThat(apiExecutor.execute(com.erp.api.endpoints.ApiEndpointDefinition.RESOURCE_GET_BY_ID,
                        UserRole.ADMIN, String.valueOf(ownedResourceId)).as(com.erp.models.response.ResourceResponse.class).getActive()).isFalse();
            } catch (Throwable error) { errors.add(error); }
        }
        try {
            TestArtifactCleanup.cleanupRegionsAndStorages(ownedRegions, ownedStorages);
            for (long id : new long[]{parentId, storageId, ownedRecipientId})
                if (id != 0) assertThat(ownedStorages.getById(UserRole.ADMIN, id).getActive()).isFalse();
        } catch (Throwable error) { errors.add(error); }
        if (!errors.isEmpty()) {
            var failure = new AssertionError("Relocation UI export cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }
}
