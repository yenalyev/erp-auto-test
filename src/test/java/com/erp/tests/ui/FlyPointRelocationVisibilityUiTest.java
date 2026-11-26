package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.FlyPointRelocationVisibilityFixture;
import com.erp.fixtures.UserFixture.BusinessActor;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.StorageResponse;
import com.erp.pages.RelocationCreateOutputFlyPointPage;
import com.erp.pages.RelocationPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Epic("Relocation")
@Feature("Fly-point transfer visibility by initiating workspace")
@Severity(SeverityLevel.CRITICAL)
public class FlyPointRelocationVisibilityUiTest extends BaseUITest {
    private FlyPointRelocationVisibilityFixture data;
    private RelocationResponse activeA, activeB, historyA, historyB;

    @BeforeClass(alwaysRun = true)
    @Description("Deployed DEV UI POST /relocations/send: senderId, recipientId, initiatorStorageId, "
            + "date, items/batches and person fields. Same actor and points, different selected warehouses. "
            + "Expect visibility for the initiating warehouse and ancestors, with sibling isolation.")
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new FlyPointRelocationVisibilityFixture(testContext, apiExecutor);
        data.prepare(getPlaywrightSessionProvider());
        page = browserContext.newPage();
        page.setDefaultTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000);
        try {
            activeA = createFrom(data.warehouseA, "active-A");
            activeB = createFrom(data.warehouseB, "active-B");
            historyA = createFrom(data.warehouseA, "history-A");
            historyB = createFrom(data.warehouseB, "history-B");
            data.finish(historyA);
            data.finish(historyB);
        } finally {
            page.close();
            page = null;
        }
    }

    private RelocationResponse createFrom(StorageResponse workspace, String suffix) {
        login(data.creator, workspace);
        var form = new RelocationCreateOutputFlyPointPage(page).open()
                .selectSenderFlyPointByName(data.pointA.getName())
                .selectRecipientFlyPointByName(data.pointB.getName())
                .selectResourceByName(data.resource.getName()).fillQuantity("2")
                .fillIssuer("Autotest Visibility", "").fillDescription(data.marker + "-" + suffix);
        var response = form.submitAndGetResponse();
        assertThat(response.status()).as("Create from selected workspace %s", workspace.getId()).isEqualTo(200);
        RelocationResponse row;
        try { row = new com.fasterxml.jackson.databind.ObjectMapper()
                .findAndRegisterModules().readValue(response.body(), RelocationResponse.class); }
        catch (java.io.IOException error) { throw new IllegalStateException("Decode UI-created transfer", error); }
        data.owned.add(row);
        try {
            var request = new com.fasterxml.jackson.databind.ObjectMapper().readTree(response.request().postData());
            assertThat(request.path("initiatorStorageId").asLong()).as("Persist selected initiating workspace")
                    .isEqualTo(workspace.getId());
        } catch (java.io.IOException error) { throw new IllegalStateException("Decode UI request", error); }
        Allure.addAttachment("Created " + suffix + " in workspace " + workspace.getId(), "application/json",
                response.request().postData(), ".json");
        assertThat(row.getSender().getId()).isEqualTo(data.pointA.getId());
        assertThat(row.getRecipient().getId()).isEqualTo(data.pointB.getId());
        page.waitForURL(url -> URI.create(url).getPath().equals(RelocationPage.PATH));
        return row;
    }

    private void login(BusinessActor actor, StorageResponse workspace) {
        // One context and one init script per visit: workspace values cannot race old init scripts.
        if (page != null) page.close();
        if (browserContext != null) browserContext.close();
        browserContext = getPlaywrightSessionProvider().getBrowser().newContext(
                new com.microsoft.playwright.Browser.NewContextOptions()
                        .setIgnoreHTTPSErrors(true).setAcceptDownloads(true));
        page = browserContext.newPage();
        page.setDefaultTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000);
        injectSessionCookies(authService.getSessionForUser(actor.username(), actor.password()), sessionCookieDomain());
        injectWorkspaceView(actor.username(), workspace.getId());
    }

    @Test @TestCaseId("TC-FPV-001")
    public void creatorSeesOnlyTransfersInitiatedFromWarehouseA() {
        verify(data.creator, data.warehouseA, false, activeA);
    }

    @Test @TestCaseId("TC-FPV-002")
    public void anotherUserOfInitiatingWarehouseSeesTransfer() {
        verify(data.peer, data.warehouseA, false, activeA);
    }

    @Test @TestCaseId("TC-FPV-003")
    public void parentBattalionSeesBothWarehousesTransfersOnce() {
        verify(data.parent, data.battalion, false, activeA, activeB);
    }

    @Test @TestCaseId("TC-FPV-004")
    public void sameCreatorInSiblingWorkspaceSeesOnlySiblingTransfers() {
        verify(data.creator, data.warehouseB, false, activeB);
    }

    @Test @TestCaseId("TC-FPV-005")
    public void siblingUserWithAccessToBothPointsCannotSeeWarehouseATransfer() {
        verify(data.sibling, data.warehouseB, false, activeB);
    }

    @Test @TestCaseId("TC-FPV-006")
    public void unrelatedBattalionCannotSeeTransfers() {
        verify(data.outsider, data.otherBattalion, false);
    }

    @Test @TestCaseId("TC-FPV-007")
    public void finishedTransferRemainsVisibleToWarehousePeer() {
        verify(data.peer, data.warehouseA, true, historyA);
    }

    @Test @TestCaseId("TC-FPV-008")
    public void parentSeesFinishedTransfersWithoutDuplicates() {
        verify(data.parent, data.battalion, true, historyA, historyB);
    }

    @Test @TestCaseId("TC-FPV-009")
    public void finishedTransferRemainsIsolatedFromSibling() {
        verify(data.sibling, data.warehouseB, true, historyB);
    }

    @Test @TestCaseId("TC-FPV-010")
    public void reloadAndWorkspaceRoundTripPreserveVisibility() {
        verify(data.creator, data.warehouseA, false, activeA);
        verify(data.creator, data.warehouseB, false, activeB);
        verify(data.creator, data.warehouseA, false, activeA);
        var journal = new RelocationPage(page);
        page.reload();
        journal.waitForLoaded().waitForJournalDataSettled();
        assertThat(journal.rowsContainingText(activeA.getDescription())).hasCount(1);
        assertThat(journal.rowsContainingText(activeB.getDescription())).hasCount(0);
    }

    @Test @TestCaseId("TC-FPV-011")
    public void unrelatedBattalionCannotSeeFinishedTransfers() {
        verify(data.outsider, data.otherBattalion, true);
    }

    private void verify(BusinessActor actor, StorageResponse workspace, boolean history,
                        RelocationResponse... expected) {
        login(actor, workspace);
        var journal = new RelocationPage(page).open();
        if (history) journal.openSentTab();
        else journal.openInTransitTab();
        // The outer wait matches the filtered page, excluding totals/autocomplete responses.
        var response = page.waitForResponse(r -> isFilteredPage(r.url()),
                () -> journal.filterByProduct(data.resource.getName()));
        assertThat(response.status()).as("UI journal HTTP status").isEqualTo(200);
        journal.waitForJournalDataSettled();
        Map<String, Object> query = queryParams(response.url());
        data.bind(actor);
        var replay = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,
                UserRole.DYNAMIC_LOCATION_OWNER, query);
        assertThat(replay.statusCode()).as("Replay actual UI query").isEqualTo(200);
        List<RelocationResponse> actual = replay.jsonPath().getList("content", RelocationResponse.class);
        Set<Long> targetIds = new HashSet<>(List.of(activeA.getId(), activeB.getId(), historyA.getId(), historyB.getId()));
        List<RelocationResponse> transfers = actual.stream().filter(row -> targetIds.contains(row.getId())).toList();
        var expectedIds = Arrays.stream(expected).map(RelocationResponse::getId).toList();
        Allure.addAttachment("Workspace " + workspace.getId() + " actual UI query", query.toString());
        attachScreenshot("Scope " + workspace.getId() + (history ? " history" : " active"));
        assertSoftly(soft -> {
            soft.assertThat(transfers).extracting(RelocationResponse::getId)
                    .as("Exact API IDs for workspace %s and user %s", workspace.getId(), actor.username())
                    .containsExactlyInAnyOrderElementsOf(expectedIds);
            // The seed warehouse -> point receipt may also appear in the battalion history.
            // It is a different operation, not a transfer between our two points.
            soft.assertThat(actual.stream().filter(row -> !targetIds.contains(row.getId())).map(RelocationResponse::getId))
                    .as("Only the known stock-seed control may accompany the tested transfers")
                    .isSubsetOf(data.owned.getFirst().getId());
            soft.assertThat(replay.jsonPath().getLong("page.totalElements")).as("Full page total, no hidden extra pages")
                    .isEqualTo(actual.size());
            for (RelocationResponse row : List.of(activeA, activeB, historyA, historyB)) {
                long count = journal.rowsContainingText(row.getDescription()).count();
                soft.assertThat(count).as("UI transfer %s in workspace %s", row.getId(), workspace.getId())
                        .isEqualTo(expectedIds.contains(row.getId()) ? 1L : 0L);
            }
        });
    }

    private boolean isFilteredPage(String url) {
        URI uri = URI.create(url);
        if (!uri.getPath().endsWith(ApiEndpointDefinition.RELOCATION_GET_PAGE.getPath())) return false;
        var query = queryParams(url);
        return String.valueOf(query.getOrDefault("productIds", query.get("productIds[]")))
                .contains(String.valueOf(data.resource.getId()));
    }

    private Map<String, Object> queryParams(String url) {
        Map<String, Object> result = new LinkedHashMap<>();
        String raw = URI.create(url).getRawQuery();
        if (raw == null) return result;
        Map<String, List<String>> values = new LinkedHashMap<>();
        for (String pair : raw.split("&")) {
            String[] parts = pair.split("=", 2);
            String key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
            String value = URLDecoder.decode(parts.length > 1 ? parts[1] : "", StandardCharsets.UTF_8);
            values.computeIfAbsent(key, ignored -> new ArrayList<>()).add(value);
        }
        values.forEach((key, list) -> result.put(key, list.size() == 1 ? list.getFirst() : list));
        return result;
    }

    @AfterClass(alwaysRun = true)
    public void cleanupVisibilityScenario() {
        if (data != null) data.cleanup();
    }
}
