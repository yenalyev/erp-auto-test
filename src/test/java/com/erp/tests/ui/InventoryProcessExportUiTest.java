package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.InventoryNameFilterFixture;
import com.erp.models.response.InventoryProcessResponse;
import com.erp.pages.InventoryNameFilterPage;
import com.erp.pages.InventoryProcessesPage;
import com.erp.utils.assertions.InventoryProcessExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.io.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory") @Feature("REQ-INV-EXPORT")
@Story("Інвентаризація — кнопка Excel у браузері")
@BrowserTimezone(BrowserTimezone.KYIV)
public class InventoryProcessExportUiTest extends ScopedInventoryHistoryUiTestBase {
    private InventoryNameFilterFixture data;
    private List<InventoryProcessResponse> snapshot;
    @BeforeClass(alwaysRun = true) @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        assertThat(InventoryProcessExportAssertions.COMMENT).hasSize(1000);
        data = new InventoryNameFilterFixture(testContext, apiExecutor, InventoryProcessExportAssertions.COMMENT);
        data.arrange();
        snapshot = data.processes(Map.of());
        prepareHistoryViewer();
    }
    @AfterMethod(alwaysRun = true)
    public void unchanged() { if (data != null) data.assertUnchanged(); }
    @AfterClass(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-INV-EXPORT-UI-001")
    @Description("Справжня кнопка Excel у Закритих: точні 4 процеси/6 рядків, метадані, коментар 1000 символів, дати та merges; повтор після reload.")
    public void downloadFullHistoryAndRepeatAfterReload() throws IOException {
        var history = open();
        excel(history, "", snapshot);
        page.reload();
        new InventoryProcessesPage(page).open().showClosed();
        history = new InventoryNameFilterPage(page).expectProcesses(ids());
        excel(history, "", snapshot);
        history.attachScreenshot("Inventory history Excel after reload");
    }

    @Test @TestCaseId("TC-INV-EXPORT-UI-002")
    @Description("Справжні файли після пошуку без збігів, одного ресурсу та очищення: актуальні metadata/diff і відновлені merged regions.")
    public void emptyFilteredAndResetDownloadsMatchCurrentTable() throws IOException {
        var history = open();
        String missing = "missing-" + data.marker;
        history.search(missing).expectProcesses();
        excel(history, missing, List.of());
        history.search(data.alpha.getName()).expectProcesses(data.mixed.getId());
        var filtered = data.processes(Map.of("resourceName", data.alpha.getName()));
        assertThat(filtered).hasSize(1);
        InventoryNameFilterFixture.assertDiff(filtered.getFirst(), Map.of(data.alpha.getId(), 2.25));
        excel(history, data.alpha.getName(), filtered);
        history.search("").expectProcesses(ids());
        excel(history, "", snapshot);
        history.attachScreenshot("Inventory history restored before Excel export");
    }

    private Long[] ids() { return snapshot.stream().map(InventoryProcessResponse::getId).toArray(Long[]::new); }
    private InventoryNameFilterPage open() {
        enterHistoryWorkspace(data.storage.getId());
        new InventoryProcessesPage(page).open().showClosed();
        return new InventoryNameFilterPage(page).expectProcesses(ids());
    }
    private void excel(InventoryNameFilterPage history, String search, List<InventoryProcessResponse> expected) throws IOException {
        var bytes = history.download(search);
        Allure.addAttachment("Browser inventory history Excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new ByteArrayInputStream(bytes), ".xlsx");
        InventoryProcessExportAssertions.assertWorkbook(bytes, expected);
    }
}
