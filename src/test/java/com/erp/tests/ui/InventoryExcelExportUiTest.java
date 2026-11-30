package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.InventoryExcelFixture;
import com.erp.pages.UnitManagementPage;
import com.erp.utils.assertions.InventoryExcelAssertions;
import com.erp.utils.assertions.InventoryExcelAssertions.Stock;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.UiDownloadAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory")
@Feature("REQ-WMS-007-EXCEL")
@Story("Експорт актуальної вибірки через інтерфейс")
@Severity(SeverityLevel.CRITICAL)
public class InventoryExcelExportUiTest extends BaseUITest {
    private InventoryExcelFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new InventoryExcelFixture(testContext, apiExecutor, getPlaywrightSessionProvider());
        data.arrange();
    }

    @AfterMethod(alwaysRun = true)
    public void unchanged() { if (data != null && data.isReady()) data.assertUnchanged(); }

    @AfterClass(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @Test
    @TestCaseId("TC-INV-XLSX-UI-001")
    @Description("Справжня кнопка /inventory: пошук R → Excel; змінити пошук на B → новий Excel; очистити → повний Excel. Перевірка payload locations, searchTerm, showZeroStock та точних рядків обох аркушів, без foreign=99 і дочірнього складу.")
    public void searchChangesAndResetProduceFreshWorkbooks() throws IOException {
        var stock = open();
        searchAndWaitForInventory(data.shared.getName());
        stock.waitForResourceInTable(data.shared.getName());
        stock.waitForResourceAbsentFromTable(data.onlyA.getName());
        stock.waitForResourceAbsentFromTable(data.onlyB.getName());
        stock.attachScreenshot("TC-INV-XLSX-UI-001 — filtered inventory before export");
        download(stock, List.of(sharedA(), sharedB()), data.shared.getName());
        searchAndWaitForInventory(data.onlyB.getName());
        stock.waitForResourceInTable(data.onlyB.getName());
        stock.waitForResourceAbsentFromTable(data.shared.getName());
        download(stock, List.of(new Stock(data.b.getName(), data.onlyB.getName(), 11, 0,
                data.onlyB.getUnit().getShortName(), data.onlyB.getCategory().getName())), data.onlyB.getName());
        searchAndWaitForInventory("");
        stock.waitForResourceInTable(data.shared.getName());
        stock.waitForResourceInTable(data.onlyA.getName());
        download(stock, List.of(sharedA(), sharedB(),
                new Stock(data.a.getName(), data.onlyA.getName(), 7, 0,
                        data.onlyA.getUnit().getShortName(), data.onlyA.getCategory().getName()),
                new Stock(data.b.getName(), data.onlyB.getName(), 11, 0,
                        data.onlyB.getUnit().getShortName(), data.onlyB.getCategory().getName()),
                new Stock(data.a.getName(), data.otherCategory.getName(), 17, 0,
                        data.otherCategory.getUnit().getShortName(), data.otherCategory.getCategory().getName())), null);
    }

    private void searchAndWaitForInventory(String search) {
        var input = page.getByPlaceholder(Pattern.compile("^(Пошук\\.\\.\\.|Пошук по назві)$")).first();
        var response = page.waitForResponse(reply -> {
            URI uri = URI.create(reply.url());
            if (!"GET".equals(reply.request().method()) || !uri.getPath().endsWith("/api/v1/storages/inventory")) {
                return false;
            }
            String query = uri.getQuery();
            return search.equals(Arrays.stream(query == null ? new String[0] : query.split("&"))
                    .filter(value -> value.startsWith("searchTerm="))
                    .map(value -> value.substring("searchTerm=".length()))
                    .findFirst().orElse(""));
        }, () -> input.fill(search));
        assertThat(response.ok()).isTrue();
    }

    @Test
    @TestCaseId("TC-INV-XLSX-UI-002")
    @Description("UI search без збігів → валідний порожній XLSX; потім пошук вичерпаного ресурсу і showZeroStock on/off → числовий 0/порожня книга. Дані в книзі звіряються за ключами рядків.")
    public void emptyResultAndZeroToggleExportCurrentState() throws IOException {
        var stock = open();
        String noMatch = "no-match-" + data.tag;
        stock.search(noMatch);
        stock.attachScreenshot("TC-INV-XLSX-UI-002 — empty inventory");
        download(stock, List.of(), noMatch);
        stock.search(data.zero.getName());
        stock.setShowZeroStock(true);
        stock.waitForResourceInTable(data.zero.getName());
        download(stock, List.of(new Stock(data.a.getName(), data.zero.getName(), 0, 0,
                data.zero.getUnit().getShortName(), data.zero.getCategory().getName())), data.zero.getName());
        stock.setShowZeroStock(false);
        download(stock, List.of(), data.zero.getName());
    }

    private UnitManagementPage open() {
        var owner = data.owner.owner();
        var cookies = getPlaywrightSessionProvider().getSession(owner.username(), owner.password());
        injectSessionCookies(cookies, java.net.URI.create(ConfigProvider.getBaseUrl()).getHost());
        injectWorkspaceView(owner.username(), "all");
        return new UnitManagementPage(page).openForAllLocations().setShowZeroStock(false);
    }

    private Stock sharedA() { return new Stock(data.a.getName(), data.shared.getName(), 2.25, 0,
            data.shared.getUnit().getShortName(), data.shared.getCategory().getName()); }
    private Stock sharedB() { return new Stock(data.b.getName(), data.shared.getName(), 3.5, 0,
            data.shared.getUnit().getShortName(), data.shared.getCategory().getName()); }

    private void download(UnitManagementPage stock, List<Stock> expected, String search) throws IOException {
        var captured = page.waitForRequest(r -> r.url().contains("/export-analytics/inventory"), () -> {
            var download = stock.clickExportToExcelAndDownload();
            UiDownloadAssertions.assertXlsxSuggestedName(download.suggestedFilename());
            UiDownloadAssertions.assertNonEmptyXlsx(download.path(), download.sizeBytes(), "Inventory export");
            try {
                byte[] bytes = Files.readAllBytes(download.path());
                Allure.addAttachment("UI inventory Excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                        new java.io.ByteArrayInputStream(bytes), ".xlsx");
                InventoryExcelAssertions.assertWorkbook(bytes, expected);
            } catch (IOException error) { throw new java.io.UncheckedIOException(error); }
        });
        var query = java.net.URI.create(captured.url()).getRawQuery();
        String decoded = java.net.URLDecoder.decode(query, java.nio.charset.StandardCharsets.UTF_8);
        assertThat(decoded).contains("locations=", "showZeroStock=");
        assertThat(decoded).doesNotContain("parentStorageId=");
        if (search != null) assertThat(decoded).contains("searchTerm=" + search);
        else assertThat(decoded).doesNotContain("searchTerm=");
    }
}
