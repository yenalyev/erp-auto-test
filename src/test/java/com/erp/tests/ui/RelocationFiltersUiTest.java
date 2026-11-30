package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationFiltersFixture;
import com.erp.models.response.ResourceResponse;
import com.erp.pages.RelocationFiltersPage;
import com.erp.utils.helpers.XlsxWorkbookReader;
import com.erp.utils.assertions.RelocationEquipmentExportAssertions;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("REQ-REL-FILTERS — спільна панель фільтрів")
@Severity(SeverityLevel.CRITICAL)
@BrowserTimezone(BrowserTimezone.KYIV)
public class RelocationFiltersUiTest extends BaseUITest {
    private RelocationFiltersFixture data;

    @BeforeClass(alwaysRun = true)
    @Override
    public void baseTestClassSetup() {
        super.baseTestClassSetup();
        data = new RelocationFiltersFixture(testContext, apiExecutor);
        data.prepare();
        data.prepareEquipment();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.source.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupFilterData() { if (data != null) data.cleanup(); }

    @DataProvider(name = "tabs")
    public Object[][] tabs() { return new Object[][] {{"active"}, {"sent"}, {"received"}, {"lost"}}; }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-UI-001")
    @Description("На кожній вкладці UI обирає parent відправника, одержувача й дату. "
            + "Категорія прибирає сторонні позиції змішаного переміщення; Excel збігається з екраном.")
    public void sharedFiltersAndCategoryTrimTableAndDownload(String tab) {
        // The full journal table shows all three fixture positions without expanding a row.
        page.setViewportSize(1920, 1080);
        RelocationFiltersPage journal = scopedExact(tab);
        journal.assertDefaultResourceMode();
        journal.category(data.marker + "-category-A", data.categoryA);
        int count = data.expectedIds(tab).size();
        assertCargo(journal, count, count, 0, count);
        journal.attachScreenshot("TC-REL-FLT-UI-001 — " + tab + " category trims mixed cargo");
        assertWorkbook(journal.export(), Map.of(data.first.getName(), count, data.sameCategory.getName(), count));
        journal.clearCategory();
        assertCargo(journal, count, count, count, count);
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-UI-002")
    public void productAndCategoryIntersectionAndEmptyExport(String tab) {
        RelocationFiltersPage journal = scopedExact(tab);
        journal.product(data.first.getName(), data.first.getId());
        int count = data.expectedIds(tab).size();
        assertCargo(journal, count, 0, 0, count);
        assertWorkbook(journal.export(), Map.of(data.first.getName(), count));
        journal.category(data.marker + "-category-B", data.categoryB);
        assertCargo(journal, 0, 0, 0, 0);
        journal.attachScreenshot("TC-REL-FLT-UI-002 — " + tab + " empty intersection");
        assertWorkbook(journal.export(), Map.of());
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-UI-003")
    public void toggleSwitchesFieldsAndExcludesInactiveFilterParameters(String tab) {
        RelocationFiltersPage journal = scopedExact(tab);
        journal.category(data.marker + "-category-A", data.categoryA);
        journal.product(data.first.getName(), data.first.getId());
        journal.type("EQUIPMENT");
        assertThat(journal.hasField("Категорія")).isFalse();
        assertThat(journal.hasField("Виріб")).isFalse();
        assertThat(journal.hasField("Обладнання")).isTrue();
        journal.equipment(data.modelNameA, data.modelA);
        int count = data.expectedEquipmentIds(tab).size();
        Map<String, Integer> equipment = new LinkedHashMap<>(resourceNames(0, 0, 0));
        equipment.put(data.modelNameA, count);
        equipment.put(data.modelNameB, 0);
        journal.assertCargo(data.marker, equipment, count);
        journal.attachScreenshot("TC-REL-FLT-UI-003 — " + tab + " equipment model");
        List<List<String>> workbook = XlsxWorkbookReader.firstSheet(journal.export());
        Map<String, Object> query = data.query(tab);
        query.put("type", "EQUIPMENT");
        query.put("equipmentModelIds", List.of(data.modelA));
        RelocationEquipmentExportAssertions.assertMatches(workbook, data.rows(query));
        journal.type("RESOURCE");
        assertThat(journal.hasField("Категорія")).isTrue();
        assertThat(journal.hasField("Виріб")).isTrue();
        int resourceCount = data.expectedIds(tab).size();
        assertCargo(journal, resourceCount, 0, 0, resourceCount);
        assertWorkbook(journal.export(), Map.of(data.first.getName(), resourceCount));
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-UI-004")
    public void shippingDateChangesResultAndExport(String tab) {
        RelocationFiltersPage journal = scopedExact(tab);
        journal.product(data.first.getName(), data.first.getId());
        journal.dates(data.today.minusDays(2), data.today.minusDays(2));
        int count = tab.equals("sent") || tab.equals("received") ? 1 : 0;
        assertCargo(journal, count, 0, 0, count);
        journal.attachScreenshot("TC-REL-FLT-UI-004 — " + tab + " shipping date, not receipt date");
        assertWorkbook(journal.export(), count == 0 ? Map.of() : Map.of(data.first.getName(), 1));
        journal.dates(data.today, data.today);
        count = data.expectedIds(tab).size();
        assertCargo(journal, count, 0, 0, count);
    }

    @Test
    @TestCaseId("TC-REL-FLT-UI-005")
    @Description("Відкрити журнал; змінити parent створеної локації; перезавантажити сторінку. "
            + "Нове дерево й повторно застосовані фільтри використовують актуальну структуру.")
    public void refreshedLocationTreeFollowsReparentingBothSides() {
        page.setViewportSize(1920, 1080);
        for (boolean sender : List.of(true, false)) {
            Long location = sender ? data.source.getId() : data.destination.getId();
            Long oldParent = sender ? data.fromParent.getId() : data.toParent.getId();
            RelocationFiltersPage journal = scopedExact("active");
            assertCargo(journal, 2, 2, 2, 2);
            try {
                data.storages.reparent(UserRole.ADMIN, location, data.alternateParent.getId());
                journal = new RelocationFiltersPage(page).open("active");
                journal.replaceLocation("Від кого", sender ? data.alternateParent.getName() : data.fromParent.getName(),
                        sender ? data.alternateParent.getId() : data.fromParent.getId());
                journal.replaceLocation("Кому", sender ? data.destination.getName() : data.alternateParent.getName(),
                        sender ? data.destination.getId() : data.alternateParent.getId());
                journal.dates(data.today, data.today);
                assertCargo(journal, 2, 2, 2, 2);
                journal.attachScreenshot("TC-REL-FLT-UI-005 — refreshed " + (sender ? "sender" : "recipient") + " tree");
                assertWorkbook(journal.export(), Map.of(data.first.getName(), 2, data.sameCategory.getName(), 2,
                        data.otherCategory.getName(), 2));
            } finally { data.storages.reparent(UserRole.ADMIN, location, oldParent); }
        }
    }

    @Test
    @TestCaseId("TC-REL-FLT-UI-006")
    public void refreshedProductSearchUsesRenamedResource() {
        scoped("sent");
        String original = data.first.getName();
        String renamed = data.marker + "-renamed";
        try {
            data.updateFirst(renamed, data.categoryA);
            RelocationFiltersPage journal = scoped("sent");
            journal.product(renamed, data.first.getId());
            journal.assertCargo(data.marker, Map.of(renamed, 2, original, 0,
                    data.sameCategory.getName(), 0, data.otherCategory.getName(), 0), 2);
            journal.attachScreenshot("TC-REL-FLT-UI-006 — current resource name");
            assertWorkbook(journal.export(), Map.of(renamed, 2));
        } finally { data.updateFirst(original, data.categoryA); }
    }

    @Test
    @TestCaseId("TC-REL-FLT-UI-007")
    public void reopeningJournalUsesCurrentResourceCategory() {
        RelocationFiltersPage journal = scoped("sent");
        journal.category(data.marker + "-category-A", data.categoryA);
        assertCargo(journal, 2, 2, 0, 2);
        try {
            data.updateFirst(data.first.getName(), data.categoryB);
            journal = scoped("sent");
            journal.category(data.marker + "-category-A", data.categoryA);
            assertCargo(journal, 0, 2, 0, 2);
            assertWorkbook(journal.export(), Map.of(data.sameCategory.getName(), 2));
            journal.category(data.marker + "-category-B", data.categoryB);
            assertCargo(journal, 2, 0, 2, 2);
            journal.attachScreenshot("TC-REL-FLT-UI-007 — category changed after movement");
            assertWorkbook(journal.export(), Map.of(data.first.getName(), 2, data.otherCategory.getName(), 2));
            ResourceResponse unchanged = data.resources.getById(UserRole.ADMIN, data.sameCategory.getId());
            assertThat(unchanged.getCategory().getId()).isEqualTo(data.categoryA);
        } finally { data.updateFirst(data.first.getName(), data.categoryA); }
    }

    private RelocationFiltersPage scoped(String tab) {
        RelocationFiltersPage journal = new RelocationFiltersPage(page).open(tab);
        journal.location("Від кого", data.fromParent.getName(), data.fromParent.getId());
        journal.location("Кому", data.destination.getName(), data.destination.getId());
        journal.dates(data.today, data.today);
        return journal;
    }

    private RelocationFiltersPage scopedExact(String tab) {
        RelocationFiltersPage journal = new RelocationFiltersPage(page).open(tab);
        journal.replaceLocation("Від кого", data.fromParent.getName(), data.fromParent.getId());
        journal.replaceLocation("Кому", data.destination.getName(), data.destination.getId());
        journal.dates(data.today, data.today);
        return journal;
    }

    private Map<String, Integer> resourceNames(int first, int same, int other) {
        return Map.of(data.first.getName(), first, data.sameCategory.getName(), same, data.otherCategory.getName(), other);
    }

    private void assertCargo(RelocationFiltersPage journal, int first, int same, int other, int rows) {
        journal.assertCargo(data.marker, resourceNames(first, same, other), rows);
    }

    private void assertWorkbook(byte[] bytes, Map<String, Integer> expected) {
        List<List<String>> workbook = XlsxWorkbookReader.firstSheet(bytes);
        List<String> header = workbook.stream().filter(row -> row.contains("Назва") && row.contains("Кількість"))
                .findFirst().orElseThrow(() -> new AssertionError("XLSX header absent: " + workbook));
        int name = header.indexOf("Назва");
        Map<String, Integer> actual = new LinkedHashMap<>();
        workbook.stream().skip(workbook.indexOf(header) + 1L)
                .filter(row -> row.size() > name && !row.get(name).isBlank())
                .forEach(row -> actual.merge(row.get(name), 1, Integer::sum));
        assertThat(actual).as("Downloaded Excel contains exactly the visible cargo across all pages")
                .isEqualTo(expected);
    }
}
