package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceTrackerActorScope;
import com.erp.fixtures.ResourceViewerInvoiceFixture;
import com.erp.pages.ResourceRelocationViewerPage;
import com.erp.utils.config.ConfigProvider;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Resource Viewer")
@Feature("CPMA-6658: invoice search UI")
public class ResourceViewerInvoiceUiTest extends BaseUITest {
    private ResourceViewerInvoiceFixture fixture;
    private ResourceTrackerActorScope actorScope;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        fixture = new ResourceViewerInvoiceFixture(testContext, apiExecutor);
        fixture.arrange();
        actorScope = new ResourceTrackerActorScope(testContext, apiExecutor, getPlaywrightSessionProvider(), fixture.getSender());
        var actor = actorScope.acquire();
        injectSessionCookies(getPlaywrightSessionProvider().getSession(actor.username(), actor.password()),
                URI.create(ConfigProvider.getBaseUrl()).getHost());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupInvoices() {
        try { if (fixture != null) fixture.cleanup(); }
        finally { if (actorScope != null) actorScope.release(); }
    }

    @Test
    @TestCaseId("TC-RVW-INV-UI-001")
    @Description("Real UI: resource selection → invoice dialog → lookup → search; assert relocationIds request, visible BOM and sum. Reset exits invoice mode.")
    public void searchByInvoiceShowsSelectedBomAndCanReset() {
        var before = fixture.snapshot();
        var viewer = new ResourceRelocationViewerPage(page).open().clearFilters()
                .selectResource(fixture.getIngredient().getName()).openInvoiceSearch()
                .addInvoice(fixture.getFirst().getInvoiceNumber());
        viewer.attachScreenshot("TC-RVW-INV-UI-001 — invoice selected");
        assertThat(viewer.canApplyInvoices()).isTrue();
        var request = page.waitForRequest(r -> r.url().contains("/resources-viewer/relocations"), viewer::applyInvoices);
        String url = URLDecoder.decode(request.url(), StandardCharsets.UTF_8);
        assertThat(url).contains("relocationIds=" + fixture.getFirst().getId());
        assertThat(page.locator("table")).containsText(fixture.getProduct().getName());
        assertThat(page.locator("table")).containsText(fixture.getIngredient().getName());
        page.waitForCondition(() -> Double.valueOf(4).equals(viewer.summaryAmountForResource(fixture.getIngredient().getName())));
        viewer.attachScreenshot("TC-RVW-INV-UI-001 — invoice BOM raw=4");
        viewer.resetInvoices();
        assertThat(page.getByTestId("resource-viewer-invoice-search-open")).hasText("Пошук по накладних");
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-INV-UI-002")
    @Description("Real lookup of unknown number disables search; removing it restores search. Adding an already selected number never duplicates it.")
    public void unknownInvoiceBlocksSearchAndDuplicateDoesNotAddRow() {
        var before = fixture.snapshot();
        String number = fixture.getFirst().getInvoiceNumber();
        String missing = "missing-" + System.nanoTime();
        var viewer = new ResourceRelocationViewerPage(page).open().clearFilters()
                .selectResource(fixture.getIngredient().getName()).openInvoiceSearch().addInvoice(number);
        page.getByTestId("resource-viewer-invoice-search-input").fill(number);
        page.getByTestId("resource-viewer-invoice-search-add").click();
        assertThat(viewer.invoiceRowCount(number)).isEqualTo(1);
        viewer.addInvoice(missing);
        page.waitForCondition(() -> viewer.hasMissingInvoice(missing));
        viewer.attachScreenshot("TC-RVW-INV-UI-002 — missing invoice blocks search");
        assertThat(viewer.canApplyInvoices()).isFalse();
        viewer.removeInvoice(missing);
        assertThat(page.getByTestId("resource-viewer-invoice-search-submit")).isEnabled();
        viewer.attachScreenshot("TC-RVW-INV-UI-002 — invalid invoice removed");
        fixture.assertUnchanged(before);
    }
}
