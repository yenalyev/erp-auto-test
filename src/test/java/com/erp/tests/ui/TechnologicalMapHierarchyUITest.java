package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TechnologicalMapHierarchyFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.models.response.StorageResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.erp.utils.config.ConfigProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * TC-MFG-035 UI: selecting a STORAGE or PRODUCTION parent lists the entire subtree
 * (including maps on locations without access); selecting leaf A lists only A's map.
 */
@Slf4j
@Epic("Technological Maps")
@Feature("REQ-MFG-001-03 Tech map list hierarchy UI")
public class TechnologicalMapHierarchyUITest extends BaseUITest {

    private StorageFixture storageFixture;
    private StorageRegionFixture regionFixture;
    private TechnologicalMapHierarchyFixture hierarchyFixture;
    private TechnologicalMapHierarchyFixture.Seed seed;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storageFixture = new StorageFixture(testContext, apiExecutor);
        regionFixture = new StorageRegionFixture(testContext, apiExecutor);
        hierarchyFixture = new TechnologicalMapHierarchyFixture(
                testContext, apiExecutor, storageFixture, regionFixture, getPlaywrightSessionProvider());
        seed = hierarchyFixture.acquireAndSeed();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupHierarchyStoragesAfterMethod() {
        if (hierarchyFixture != null) {
            hierarchyFixture.deactivateCreatedMaps();
        }
        TestArtifactCleanup.cleanupRegionsAndStorages(regionFixture, storageFixture);
    }

    @AfterClass(alwaysRun = true)
    public void releaseIsolatedHierarchy() {
        if (hierarchyFixture != null) {
            hierarchyFixture.release();
        }
    }

    @Test(priority = 10)
    @TestCaseId("TC-UI-MFG-035")
    @Story("Workspace STORAGE/PRODUCTION parent shows entire subtree tech maps")
    @Severity(SeverityLevel.CRITICAL)
    @Description("""
            Isolated REGIONS owner bound to STORAGE parent P (not UNIT).
            Open /technological-maps with selectedStorageId = STORAGE P, then PRODUCTION P
            (both are explicit workspace targets; PRODUCTION P is a granted sibling of STORAGE P).
            Each table contains TM-P, TM-A, TM-B (no location access) and TM-C; not TM-X or the other branch.
            Switch to STORAGE A → only TM-A.
            """)
    public void parentWorkspaceShowsEntireSubtreeMaps() {
        TechnologicalMapHierarchyFixture.Branch storage = seed.getStorageParent();
        TechnologicalMapHierarchyFixture.Branch production = seed.getProductionParent();

        injectIsolatedOwnerSession(storage.getParent().getId());
        page = browserContext.newPage();

        page.navigate(ConfigProvider.getBaseUrl() + TechnologicalMapsListPage.PATH);
        TechnologicalMapsListPage listPage = new TechnologicalMapsListPage(page).waitForLoaded();
        waitForMap(storage.getMapParent().getName());
        assertParentTable("STORAGE", listPage.getDisplayedTechMapNames(), storage, production);
        listPage.attachScreenshot("TC-MFG-035 — STORAGE parent P subtree");

        selectWorkspace(listPage, production.getParent(), production.getMapParent().getName());
        assertParentTable("PRODUCTION", listPage.getDisplayedTechMapNames(), production, storage);
        listPage.attachScreenshot("TC-MFG-035 — PRODUCTION parent P subtree");

        selectWorkspace(listPage, storage.getStorageA(), storage.getMapA().getName());
        List<String> leafNames = listPage.getDisplayedTechMapNames();
        assertThat(leafNames)
                .as("Leaf A table must contain TM-A and not expand the tree")
                .anyMatch(name -> name.contains(storage.getMapA().getName()))
                .noneMatch(name -> name.contains(storage.getMapParent().getName()))
                .noneMatch(name -> name.contains(storage.getMapB().getName()))
                .noneMatch(name -> name.contains(storage.getMapC().getName()))
                .noneMatch(name -> name.contains(seed.getMapX().getName()));
        listPage.attachScreenshot("TC-MFG-035 — leaf A only");
    }

    private void selectWorkspace(TechnologicalMapsListPage listPage, StorageResponse location, String expectedMap) {
        var response = page.waitForResponse(reply -> {
            URI uri = URI.create(reply.url());
            return "GET".equals(reply.request().method())
                    && uri.getPath().endsWith("/api/v1/technological-maps")
                    && Arrays.asList(Objects.toString(uri.getQuery(), "").split("&"))
                            .contains("storageIds=" + location.getId());
        }, () -> new AppSidebarPage(page).selectWorkspaceByName(location.getName()));
        assertThat(response.status()).as("Tech-map list for workspace %s", location.getId()).isEqualTo(200);
        listPage.waitForLoaded();
        waitForMap(expectedMap);
    }

    private void waitForMap(String name) {
        PlaywrightAssertions.assertThat(page.getByText(name, new Page.GetByTextOptions().setExact(true))).isVisible();
    }

    private void assertParentTable(
            String parentType,
            List<String> names,
            TechnologicalMapHierarchyFixture.Branch branch,
            TechnologicalMapHierarchyFixture.Branch other) {
        assertThat(names)
                .as("%s parent P table must include TM-P, TM-A, TM-B (no access) and TM-C", parentType)
                .anyMatch(name -> name.contains(branch.getMapParent().getName()))
                .anyMatch(name -> name.contains(branch.getMapA().getName()))
                .anyMatch(name -> name.contains(branch.getMapB().getName()))
                .anyMatch(name -> name.contains(branch.getMapC().getName()));
        assertThat(names)
                .as("%s parent P table must not include TM-X or the other parent branch", parentType)
                .noneMatch(name -> name.contains(seed.getMapX().getName()))
                .noneMatch(name -> name.contains(other.getMapParent().getName()))
                .noneMatch(name -> name.contains(other.getMapA().getName()))
                .noneMatch(name -> name.contains(other.getMapB().getName()))
                .noneMatch(name -> name.contains(other.getMapC().getName()));
    }

    private void injectIsolatedOwnerSession(long selectedStorageId) {
        Map<String, String> cookies = getPlaywrightSessionProvider()
                .getSession(seed.getOwner().username(), seed.getOwner().password());
        String domain = ConfigProvider.getBaseUrl()
                .replaceFirst("https?://", "")
                .split("/")[0];
        injectSessionCookies(cookies, domain);
        injectWorkspaceView(seed.getOwner().username(), selectedStorageId);
    }
}
