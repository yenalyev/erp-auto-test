package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationFiltersFixture;
import com.erp.models.response.RelocationResponse;
import com.erp.pages.RelocationFiltersPage;
import com.erp.pages.RelocationRecordCountPage;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Переміщення")
@Feature("REQ-REL-RECORD-COUNT — Записів у Видати/Отримати")
@BrowserTimezone(BrowserTimezone.KYIV)
public class RelocationRecordCountUiTest extends BaseUITest {
    private RelocationFiltersFixture data;
    private final Map<String, List<RelocationResponse>> before = new LinkedHashMap<>();
    private final Map<String, Double> stocks = new LinkedHashMap<>();

    @BeforeClass(alwaysRun = true) @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new RelocationFiltersFixture(testContext, apiExecutor);
        data.prepareRecordCount();
        for (String tab : List.of("sent", "active", "lost")) before.put(tab, data.rows(data.query(tab)));
        snapshotStock(stocks);
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.source.getId());
        Allure.addAttachment("Owned count fixture", "source=" + data.source.getId() + "; recipient="
                + data.destination.getId() + "; sibling=" + data.sibling.getId() + "; history=" + data.expectedIds("sent"));
    }

    @AfterClass(alwaysRun = true)
    public void cleanupCountData() {
        if (data == null) return;
        try {
            if (!before.isEmpty() && !stocks.isEmpty()) {
                for (var entry : before.entrySet()) assertThat(data.rows(data.query(entry.getKey())))
                        .as("Read-only journal preserves %s", entry.getKey()).usingRecursiveComparison().isEqualTo(entry.getValue());
                Map<String, Double> after = new LinkedHashMap<>();
                snapshotStock(after);
                assertThat(after).as("Source, recipient and control stock unchanged").isEqualTo(stocks);
            }
        } finally {
            data.cleanup();
            for (var location : Arrays.asList(data.source, data.destination, data.sibling,
                    data.fromParent, data.toParent, data.alternateParent)) {
                if (location != null) assertThat(data.storages.getById(UserRole.ADMIN, location.getId()).getActive())
                        .as("GET archived location %s", location.getId()).isFalse();
            }
        }
    }

    private void snapshotStock(Map<String, Double> target) {
        for (var location : List.of(data.source, data.destination, data.sibling))
            for (var resource : List.of(data.first, data.sameCategory, data.otherCategory))
                target.put(location.getId() + ":" + resource.getId(),
                        data.relocations.getResourceStock(location.getId(), resource.getId(), UserRole.ADMIN));
    }

    @DataProvider(name = "countTabs")
    public Object[][] countTabs() { return new Object[][] {{"sent"}, {"received"}, {"active"}, {"lost"}}; }

    @Test(dataProvider = "countTabs") @TestCaseId("TC-REL-COUNT-UI-001")
    @Description("Реальні чотири вкладки: Записів рахує переміщення, а не три позиції або суму 10 у кожному. Дата й одержувач виключають контрольні записи.")
    public void countsMovementsAcrossTabs(String tab) {
        scoped(tab);
        int expected = data.expectedIds(tab).size();
        var ui = new RelocationRecordCountPage(page);
        ui.evidence("TC-REL-COUNT-UI-001-" + tab);
        ui.expectCount(expected);
        ui.expectRows(data.marker, expected);
        page.setViewportSize(375, 812);
        ui.expectCount(expected);
        ui.evidence("TC-REL-COUNT-UI-001-" + tab + "-mobile");
        assertThat(data.rows(data.query(tab)).stream().map(RelocationResponse::getId).toList())
                .containsExactlyInAnyOrderElementsOf(data.expectedIds(tab));
    }

    @Test @TestCaseId("TC-REL-COUNT-UI-002")
    @Description("Видано: дата відправки, статус, категорія AND виріб; порожня вибірка 0, скидання повертає 26. Дії здійснюються через справжні UI controls.")
    public void filtersUpdateCountAndEmptySelectionShowsZero() {
        var filters = scoped("sent");
        var ui = new RelocationRecordCountPage(page);
        ui.expectCount(26);
        filters.dates(data.today.minusDays(2), data.today.minusDays(2)); ui.expectCount(1);
        filters.dates(data.today, data.today); ui.expectCount(26);
        filters.historyStatus("Повернено"); ui.expectCount(1);
        filters.historyStatus("Завершено"); ui.expectCount(25);
        filters.historyStatus("Усі"); ui.expectCount(26);
        filters.category(data.marker + "-category-B", data.categoryB); ui.expectCount(26);
        filters.product(data.first.getName(), data.first.getId()); ui.expectCount(0);
        ui.expectRows(data.marker, 0);
        ui.evidence("TC-REL-COUNT-UI-002-empty");
        filters.clearCategory(); ui.expectCount(26);
        filters.dates(data.today.plusDays(5), data.today.plusDays(5)); ui.expectCount(0);
        filters.dates(data.today, data.today); ui.expectCount(26);
        ui.evidence("TC-REL-COUNT-UI-002-restored");
    }

    @Test @TestCaseId("TC-REL-COUNT-UI-003")
    @Description("26 реальних переміщень: UI size=25, наступна сторінка з одним рядком, size=100, reload. Записів завжди 26; API size=1 також totalElements=26.")
    public void countCoversAllPagesAndSurvivesReload() {
        scoped("sent");
        var ui = new RelocationRecordCountPage(page);
        ui.expectCount(26);
        ui.pageSize(25); ui.expectRows(data.marker, 25); ui.expectCount(26);
        ui.next(); ui.expectRows(data.marker, 1); ui.expectCount(26);
        ui.evidence("TC-REL-COUNT-UI-003-second-page");
        ui.pageSize(100); ui.expectRows(data.marker, 26); ui.expectCount(26);
        var query = new LinkedHashMap<String, Object>(data.query("sent"));
        query.put("size", 1);
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE, UserRole.ADMIN, query);
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getInt("page.totalElements")).isEqualTo(26);
        assertThat(response.jsonPath().getList("content")).hasSize(1);
        page.reload();
        scoped("sent"); ui.expectCount(26); ui.expectRows(data.marker, 26);
        ui.evidence("TC-REL-COUNT-UI-003-reload");
    }

    private RelocationFiltersPage scoped(String tab) {
        page.setViewportSize(1920, 1080);
        var filters = new RelocationFiltersPage(page).open(tab);
        filters.replaceLocation("Від кого", data.fromParent.getName(), data.fromParent.getId());
        filters.replaceLocation("Кому", data.destination.getName(), data.destination.getId());
        filters.dates(data.today, data.today);
        return filters;
    }
}
