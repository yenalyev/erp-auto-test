package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.UserRole;
import com.erp.fixtures.IsolatedRestrictedOwnerScope;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.StorageRegionFixture;
import com.erp.fixtures.TestArtifactCleanup;
import com.erp.fixtures.UserFixture;
import com.erp.models.response.StorageResponse;
import com.erp.pages.RelocationFiltersPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.assertj.core.api.SoftAssertions;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("REQ-REL-FILTERS — область видимості фільтрів локацій")
public class RelocationFilterVisibilityUiTest extends BaseUITest {
    private StorageFixture storages;
    private StorageRegionFixture regions;
    private IsolatedRestrictedOwnerScope ownerScope;
    private StorageResponse workspace;
    private StorageResponse visible;
    private StorageResponse outsider;
    private StorageResponse aliasAnchor;
    private StorageResponse aliasMember;
    private String regionAlias;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        storages = new StorageFixture(testContext, apiExecutor);
        regions = new StorageRegionFixture(testContext, apiExecutor);
        ownerScope = new IsolatedRestrictedOwnerScope(storages,
                new UserFixture(testContext, apiExecutor), apiExecutor, getPlaywrightSessionProvider());
        Long workspaceId = ownerScope.acquire();
        workspace = storages.getById(UserRole.ADMIN, workspaceId);
        long parentId = storages.resolveParentUnit().getId();
        visible = storages.createStorage(StorageDataFactory.childStorage(parentId, "rel-filter-visible-").build());
        outsider = storages.createStorage(StorageDataFactory.childStorage(parentId, "rel-filter-outsider-").build());
        var region = regions.createRegion(visible, StorageAccessMode.FULL_ACCESS, "rel-filter-region-");
        regions.addRegionLocations(region.getId(), visible.getId());
        regions.addRegionMembers(region.getId(), workspaceId);

        assertThat(storages.getNamesInStorageContext(UserRole.SECONDARY_LOCATION_OWNER, workspaceId, true))
                .as("Fixture: visible is granted; outsider is outside the workspace visibility scope")
                .extracting(StorageResponse::getId).contains(visible.getId()).doesNotContain(outsider.getId());

        aliasAnchor = storages.createStorage(StorageDataFactory.childStorage(parentId, "rel-filter-anchor-").build());
        aliasMember = storages.createStorage(StorageDataFactory.childStorage(parentId, "rel-filter-masked-").build());
        var aliasRegion = regions.createRegion(aliasAnchor, StorageAccessMode.REGIONS, "rel-filter-alias-");
        regionAlias = aliasRegion.getName();
        regions.addRegionLocations(aliasRegion.getId(), aliasAnchor.getId(), aliasMember.getId());
        regions.addRegionMembers(aliasRegion.getId(), workspaceId);
        var scopedNames = storages.getNamesInStorageContext(UserRole.SECONDARY_LOCATION_OWNER, workspaceId, true);
        assertThat(scopedNames).extracting(StorageResponse::getName)
                .contains(regionAlias, visible.getName())
                .doesNotContain(aliasAnchor.getName(), aliasMember.getName(), outsider.getName());
        assertThat(scopedNames.stream().filter(location -> regionAlias.equals(location.getName())))
                .singleElement().extracting(StorageResponse::getId).isEqualTo(aliasAnchor.getId());
        var owner = ownerScope.boundOwner(UserRole.SECONDARY_LOCATION_OWNER);
        injectSessionCookies(getPlaywrightSessionProvider().getSession(owner.username(), owner.password()),
                sessionCookieDomain());
        injectWorkspaceView(owner.username(), workspaceId);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupVisibilityData() {
        try {
            if (regions != null && storages != null) TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages);
        } finally {
            if (ownerScope != null) ownerScope.release();
        }
    }

    @Test
    @TestCaseId("TC-REL-FLT-VIS-UI-001")
    @Description("Видано / Від кого: власна локація доступна; стороння відсутня у повному та частковому пошуку.")
    public void sentSenderExcludesOutsider() {
        assertVisibility("sent", "Від кого", workspace, "TC-REL-FLT-VIS-UI-001");
    }

    @Test
    @TestCaseId("TC-REL-FLT-VIS-UI-002")
    @Description("Отримано / Кому: власна локація доступна; стороння відсутня у повному та частковому пошуку.")
    public void receivedRecipientExcludesOutsider() {
        assertVisibility("received", "Кому", workspace, "TC-REL-FLT-VIS-UI-002");
    }

    @Test
    @TestCaseId("TC-REL-FLT-VIS-UI-003")
    @Description("Видано / Кому: локація з FULL_ACCESS-області доступна, outsider поза областю відсутній.")
    public void sentRecipientExcludesOutsider() {
        assertVisibility("sent", "Кому", visible, "TC-REL-FLT-VIS-UI-003");
    }

    @Test
    @TestCaseId("TC-REL-FLT-VIS-UI-004")
    @Description("Отримано / Від кого: локація з FULL_ACCESS-області доступна, outsider поза областю відсутній.")
    public void receivedSenderExcludesOutsider() {
        assertVisibility("received", "Від кого", visible, "TC-REL-FLT-VIS-UI-004");
    }

    @Test
    @TestCaseId("TC-REL-FLT-VIS-UI-005")
    @Description("Видано / Кому: REGIONS-область показує аліас замість реальних назв anchor і member. "
            + "У Від кого залишаються власні локації без аліасу зовнішньої області. "
            + "Відомий дефект dev 2026-10-19: аліас відсутній, показується реальна назва anchor; "
            + "очікується назва області з прихованими реальними назвами.")
    public void sentRecipientShowsRegionAliasAndHidesRealNames() {
        assertRegionAlias("sent", "Кому", "Від кого", "TC-REL-FLT-VIS-UI-005");
    }

    @Test
    @TestCaseId("TC-REL-FLT-VIS-UI-006")
    @Description("Отримано / Від кого: REGIONS-область показує аліас замість реальних назв anchor і member. "
            + "У Кому залишаються власні локації без аліасу зовнішньої області. "
            + "Відомий дефект dev 2026-10-19: аліас відсутній, показується реальна назва anchor; "
            + "очікується назва області з прихованими реальними назвами.")
    public void receivedSenderShowsRegionAliasAndHidesRealNames() {
        assertRegionAlias("received", "Від кого", "Кому", "TC-REL-FLT-VIS-UI-006");
    }

    private void assertRegionAlias(String tab, String counterpartyField, String ownField, String caseId) {
        RelocationFiltersPage journal = new RelocationFiltersPage(page).open(tab);
        SoftAssertions soft = new SoftAssertions();
        // Wait on the independent FULL_ACCESS control before testing a possibly missing alias.
        journal.searchLocationOptions(counterpartyField, visible.getName());
        journal.waitForLocationOption(visible.getName());
        var defaultOptions = journal.searchLocationOptions(counterpartyField, "");
        io.qameta.allure.Allure.addAttachment(caseId + " — назви у списку", String.join("\n", defaultOptions));
        soft.assertThat(defaultOptions)
                .as("Unfiltered counterparties show the region alias and FULL_ACCESS real name")
                .contains(regionAlias, visible.getName())
                .doesNotContain(aliasAnchor.getName(), aliasMember.getName(), outsider.getName());
        journal.attachScreenshot(caseId + " — початковий список області");
        var aliasOptions = journal.searchLocationOptions(counterpartyField, regionAlias);
        journal.attachScreenshot(caseId + " — пошук аліасу");
        soft.assertThat(aliasOptions).as("Exact alias search").contains(regionAlias);
        soft.assertThat(journal.searchLocationOptions(counterpartyField, "rel-filter-alias-"))
                .as("Partial alias search").contains(regionAlias);
        for (String hiddenName : new String[] {aliasAnchor.getName(), aliasMember.getName()}) {
            var realNameOptions = journal.searchLocationOptions(counterpartyField, hiddenName);
            io.qameta.allure.Allure.addAttachment(caseId + " — пошук " + hiddenName, String.join("\n", realNameOptions));
            journal.attachScreenshot(caseId + " — пошук реальної назви " + hiddenName);
            soft.assertThat(realNameOptions)
                    .as("Real location name is hidden by the region alias").doesNotContain(hiddenName);
        }
        soft.assertThat(journal.searchLocationOptions(counterpartyField, "rel-filter-anchor-"))
                .doesNotContain(aliasAnchor.getName());
        soft.assertThat(journal.searchLocationOptions(counterpartyField, "rel-filter-masked-"))
                .doesNotContain(aliasMember.getName());
        soft.assertThat(journal.searchLocationOptions(counterpartyField, regionAlias))
                .as("Repeated alias search").contains(regionAlias);
        soft.assertThat(journal.searchLocationOptions(counterpartyField, visible.getName()))
                .as("FULL_ACCESS positive control remains visible").contains(visible.getName());
        journal.closeLocationOptions();

        journal.searchLocationOptions(ownField, workspace.getName());
        journal.waitForLocationOption(workspace.getName());
        assertThat(journal.searchLocationOptions(ownField, workspace.getName())).contains(workspace.getName());
        assertThat(journal.searchLocationOptions(ownField, regionAlias)).doesNotContain(regionAlias);
        assertThat(journal.searchLocationOptions(ownField, aliasAnchor.getName())).doesNotContain(aliasAnchor.getName());
        assertThat(journal.searchLocationOptions(ownField, aliasMember.getName())).doesNotContain(aliasMember.getName());
        journal.attachScreenshot(caseId + " — власний напрямок не включає чужу область");
        journal.closeLocationOptions();
        soft.assertAll();
    }

    private void assertVisibility(String tab, String label, StorageResponse allowed, String caseId) {
        RelocationFiltersPage journal = new RelocationFiltersPage(page).open(tab);
        journal.searchLocationOptions(label, allowed.getName());
        journal.waitForLocationOption(allowed.getName());
        assertThat(journal.searchLocationOptions(label, allowed.getName()))
                .as("%s / %s: positive control", tab, label).contains(allowed.getName());
        journal.attachScreenshot(caseId + " — доступна локація");
        var exact = journal.searchLocationOptions(label, outsider.getName());
        journal.attachScreenshot(caseId + " — пошук сторонньої локації");
        assertThat(exact).as("%s / %s: outsider must be absent in exact search", tab, label)
                .doesNotContain(outsider.getName());
        assertThat(journal.searchLocationOptions(label, "rel-filter-outsider-"))
                .as("%s / %s: outsider must be absent in partial search", tab, label)
                .doesNotContain(outsider.getName());
        assertThat(journal.searchLocationOptions(label, allowed.getName()))
                .as("Changing search must preserve the positive control").contains(allowed.getName());
        journal.closeLocationOptions();
    }
}
