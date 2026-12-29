package com.erp.tests.functional.relocation;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.RelocationFiltersFixture;
import com.erp.models.response.RelocationResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.assertions.RelocationEquipmentExportAssertions;
import com.erp.utils.helpers.PollUtils;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Relocation")
@Feature("REQ-REL-FILTERS — фільтри Видано/Отримано")
@Severity(SeverityLevel.CRITICAL)
public class RelocationFiltersApiTest extends BaseFunctionalTest {
    private RelocationFiltersFixture data;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrange() {
        data = new RelocationFiltersFixture(testContext, apiExecutor);
        data.prepare();
        data.prepareEquipment();
    }

    @AfterClass(alwaysRun = true)
    public void cleanup() { if (data != null) data.cleanup(); }

    @DataProvider(name = "tabs")
    public Object[][] tabs() { return new Object[][] {{"active"}, {"sent"}, {"received"}, {"lost"}}; }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-API-001")
    @Description("Клієнт RelocationListFilterBar: fromIds/toIds, type=RESOURCE, category, "
            + "startDate/endDate; вкладки задають states. Категорія має звужувати items змішаного вантажу.")
    public void categoryTrimsMixedCargo(String tab) {
        Map<String, Object> query = data.query(tab);
        assertRows(query, data.expectedIds(tab), List.of(data.first, data.sameCategory, data.otherCategory));
        query.put("category", data.categoryA);
        assertRows(query, data.expectedIds(tab), List.of(data.first, data.sameCategory));
        query.put("category", data.categoryB);
        assertRows(query, data.expectedIds(tab), List.of(data.otherCategory));
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-API-002")
    public void productsUseOrAndIntersectCategory(String tab) {
        Map<String, Object> query = data.query(tab);
        query.put("productIds", List.of(data.first.getId()));
        assertRows(query, data.expectedIds(tab), List.of(data.first));
        query.put("productIds", List.of(data.first.getId(), data.otherCategory.getId()));
        assertRows(query, data.expectedIds(tab), List.of(data.first, data.otherCategory));
        query.put("category", data.categoryA);
        assertRows(query, data.expectedIds(tab), List.of(data.first));
        query.put("productIds", List.of(data.otherCategory.getId()));
        assertRows(query, List.of(), List.of());
        query.remove("productIds");
        query.remove("category");
        assertRows(query, data.expectedIds(tab), List.of(data.first, data.sameCategory, data.otherCategory));
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-API-003")
    public void locationParentsAndBothDirectionsAreAnd(String tab) {
        Map<String, Object> query = data.query(tab);
        query.put("toIds", List.of(data.toParent.getId()));
        query.put("productIds", List.of(data.first.getId()));
        List<Long> expected = new ArrayList<>(data.expectedIds(tab));
        // The finished control goes to a sibling under the same parent.
        if (tab.equals("sent") || tab.equals("received")) {
            expected.add(data.siblingRelocationId);
            assertThat(expected).hasSize(data.expectedIds(tab).size() + 1);
        }
        assertRows(query, expected, List.of(data.first));
        query.put("fromIds", List.of(data.alternateParent.getId()));
        assertRows(query, List.of(), List.of());
        query.put("fromIds", List.of(data.fromParent.getId(), data.alternateParent.getId()));
        query.put("toIds", List.of(data.destination.getId()));
        assertRows(query, data.expectedIds(tab), List.of(data.first));
        query.put("toIds", List.of(data.source.getId()));
        assertRows(query, List.of(), List.of());
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-API-004")
    public void shippingDateBoundsAreInclusive(String tab) {
        Map<String, Object> query = data.query(tab);
        query.put("productIds", List.of(data.first.getId()));
        if (!data.expectedIds(tab).isEmpty()) {
            Map<String, Object> restoredScope = new LinkedHashMap<>(query);
            restoredScope.remove("startDate");
            restoredScope.remove("endDate");
            PollUtils.waitUntil(
                    () -> data.rows(restoredScope).stream().map(RelocationResponse::getId).toList(),
                    ids -> ids.containsAll(data.expectedIds(tab)), 10_000,
                    "Restore the fixture's journal scope before checking dates: " + tab);
        }
        query.put("fromIds", List.of(data.source.getId()));
        assertRows(query, data.expectedIds(tab), List.of(data.first));
        query.put("startDate", data.today.plusDays(1).toString());
        query.put("endDate", data.today.plusDays(1).toString());
        assertRows(query, List.of(), List.of());
        query.put("startDate", data.today.minusDays(2).toString());
        query.put("endDate", data.today.minusDays(2).toString());
        if (tab.equals("sent") || tab.equals("received")) {
            List<RelocationResponse> old = data.rows(query);
            assertThat(old).hasSize(1);
            assertThat(old.getFirst().getId()).isEqualTo(data.oldRelocationId);
            assertThat(old.getFirst().getDate()).isEqualTo(data.today.minusDays(2));
            assertThat(old.getFirst().getItems()).extracting(i -> i.getResource().getId())
                    .containsExactly(data.first.getId());
        } else assertRows(query, List.of(), List.of());
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-API-005")
    @Description("Регресія Excel обладнання: повний і відфільтрований вантаж збігається зі списком, "
            + "включно із серійними й інвентарними номерами; size=1 не обрізає експорт.")
    public void equipmentTypeAndModelTrimMixedEquipment(String tab) {
        Map<String, Object> query = data.query(tab);
        query.put("type", "EQUIPMENT");
        List<RelocationResponse> all = data.rows(query);
        assertThat(all).extracting(RelocationResponse::getId)
                .containsExactlyInAnyOrderElementsOf(data.expectedEquipmentIds(tab));
        assertThat(all).allSatisfy(row -> {
            assertThat(row.getItems()).isEmpty();
            assertThat(row.getEquipmentItems()).extracting(e -> e.getName())
                    .containsExactlyInAnyOrder(data.modelNameA, data.modelNameB);
        });
        assertEquipmentExcel(query);
        query.put("equipmentModelIds", List.of(data.modelA));
        List<RelocationResponse> narrowed = data.rows(query);
        assertThat(narrowed).extracting(RelocationResponse::getId)
                .containsExactlyInAnyOrderElementsOf(data.expectedEquipmentIds(tab));
        assertThat(narrowed).allSatisfy(row -> assertThat(row.getEquipmentItems())
                .extracting(e -> e.getName()).containsExactly(data.modelNameA));
        assertEquipmentExcel(query);
        query.put("size", 1);
        assertEquipmentExcel(query);
        query.remove("size");
        query.put("equipmentModelIds", List.of(data.modelB));
        List<RelocationResponse> modelB = data.rows(query);
        assertThat(modelB).extracting(RelocationResponse::getId)
                .containsExactlyInAnyOrderElementsOf(data.expectedEquipmentIds(tab));
        assertThat(modelB).allSatisfy(row -> assertThat(row.getEquipmentItems())
                .extracting(e -> e.getName()).containsExactly(data.modelNameB));
        assertEquipmentExcel(query);
        query.put("type", "RESOURCE");
        query.remove("equipmentModelIds");
        assertRows(query, data.expectedIds(tab), List.of(data.first, data.sameCategory, data.otherCategory));
    }

    @Test(dataProvider = "tabs")
    @TestCaseId("TC-REL-FLT-API-006")
    public void excelUsesFullFilteredItemSetAndEmptyResult(String tab) {
        Map<String, Object> query = data.query(tab);
        query.put("category", data.categoryA);
        assertResourceExcel(query, Map.of(data.first.getName(), data.expectedIds(tab).size(),
                data.sameCategory.getName(), data.expectedIds(tab).size()));
        query.put("productIds", List.of(data.first.getId()));
        query.put("size", 1); // Excel must not truncate the filtered result to the UI page.
        assertResourceExcel(query, Map.of(data.first.getName(), data.expectedIds(tab).size()));
        query.put("productIds", List.of(data.otherCategory.getId()));
        assertResourceExcel(query, Map.of());
    }

    @Test
    @TestCaseId("TC-REL-FLT-API-007")
    public void senderSubtreeFollowsReparentedLocation() {
        verifyReparent(true);
    }

    @Test
    @TestCaseId("TC-REL-FLT-API-008")
    public void recipientSubtreeFollowsReparentedLocation() {
        verifyReparent(false);
    }

    private void verifyReparent(boolean sender) {
        Long id = sender ? data.source.getId() : data.destination.getId();
        Long original = sender ? data.fromParent.getId() : data.toParent.getId();
        String key = sender ? "fromIds" : "toIds";
        try {
            for (String tab : List.of("active", "sent", "received", "lost")) {
                Map<String, Object> query = data.query(tab);
                query.put("productIds", List.of(data.first.getId()));
                assertRows(query, data.expectedIds(tab), List.of(data.first));
            }
            data.storages.reparent(UserRole.ADMIN, id, data.alternateParent.getId());
            assertThat(data.storages.getById(UserRole.ADMIN, id).getParent().getId())
                    .isEqualTo(data.alternateParent.getId());
            for (String tab : List.of("active", "sent", "received", "lost")) {
                Map<String, Object> query = data.query(tab);
                query.put("productIds", List.of(data.first.getId()));
                if (!sender) query.put(key, List.of(original));
                List<Long> remaining = !sender && (tab.equals("sent") || tab.equals("received"))
                        ? List.of(data.siblingRelocationId) : List.of();
                try {
                    assertRows(query, remaining, remaining.isEmpty() ? List.of() : List.of(data.first));
                } catch (AssertionError mismatch) {
                    // AC-06 applies to the first read. Diagnose cache lag without replacing that result.
                    long start = System.nanoTime();
                    try {
                        PollUtils.waitUntil(() -> data.rows(query).stream().map(RelocationResponse::getId).sorted().toList(),
                                ids -> ids.equals(remaining.stream().sorted().toList()), 5000, "Old parent after move");
                        Allure.addAttachment("Hierarchy convergence after stale read",
                                tab + " ms=" + (System.nanoTime() - start) / 1_000_000);
                    } catch (RuntimeException | AssertionError probe) {
                        mismatch.addSuppressed(probe);
                    }
                    throw mismatch;
                }
                assertResourceExcel(query, remaining.isEmpty() ? Map.of() : Map.of(data.first.getName(), 1));
                query.put(key, List.of(data.alternateParent.getId()));
                assertRows(query, data.expectedIds(tab), List.of(data.first));
                assertResourceExcel(query, Map.of(data.first.getName(), data.expectedIds(tab).size()));
            }
            assertThat(data.storages.getById(UserRole.ADMIN, data.sibling.getId()).getParent().getId())
                    .isEqualTo(data.toParent.getId());
        } finally { data.storages.reparent(UserRole.ADMIN, id, original); }
    }

    @Test
    @TestCaseId("TC-REL-FLT-API-009")
    public void resourceRenameKeepsIdentityAndRefreshesListAndExcel() {
        String original = data.first.getName();
        String renamed = data.marker + "-renamed";
        try {
            data.updateFirst(renamed, data.categoryA);
            assertThat(data.resources.autocomplete(UserRole.ADMIN, renamed, true))
                    .extracting(ResourceResponse::getId).contains(data.first.getId());
            assertThat(data.resources.autocomplete(UserRole.ADMIN, original, true))
                    .extracting(ResourceResponse::getId).doesNotContain(data.first.getId());
            for (String tab : List.of("active", "sent", "received", "lost")) {
                Map<String, Object> query = data.query(tab);
                query.put("productIds", List.of(data.first.getId()));
                List<RelocationResponse> rows = data.rows(query);
                assertThat(rows).extracting(RelocationResponse::getId)
                        .containsExactlyInAnyOrderElementsOf(data.expectedIds(tab));
                assertThat(rows).allSatisfy(row -> assertThat(row.getItems())
                        .extracting(i -> i.getResource().getName()).containsExactly(renamed));
                assertResourceExcel(query, Map.of(renamed, data.expectedIds(tab).size()));
            }
            assertSiblingUnchanged();
        } finally { data.updateFirst(original, data.categoryA); }
    }

    @Test
    @TestCaseId("TC-REL-FLT-API-010")
    public void resourceCategoryChangeMovesOnlyMatchingItemAcrossAllTabs() {
        try {
            data.updateFirst(data.first.getName(), data.categoryB);
            for (String tab : List.of("active", "sent", "received", "lost")) {
                Map<String, Object> query = data.query(tab);
                query.put("category", data.categoryA);
                assertRows(query, data.expectedIds(tab), List.of(data.sameCategory));
                assertResourceExcel(query, Map.of(data.sameCategory.getName(), data.expectedIds(tab).size()));
                query.put("category", data.categoryB);
                assertRows(query, data.expectedIds(tab), List.of(data.first, data.otherCategory));
                assertResourceExcel(query, Map.of(data.first.getName(), data.expectedIds(tab).size(),
                        data.otherCategory.getName(), data.expectedIds(tab).size()));
                query.put("category", data.categoryA);
                query.put("productIds", List.of(data.first.getId()));
                assertRows(query, List.of(), List.of());
            }
            assertSiblingUnchanged();
        } finally { data.updateFirst(data.first.getName(), data.categoryA); }
    }

    private void assertSiblingUnchanged() {
        ResourceResponse sibling = data.resources.getById(UserRole.ADMIN, data.sameCategory.getId());
        assertThat(sibling.getName()).isEqualTo(data.sameCategory.getName());
        assertThat(sibling.getCategory().getId()).isEqualTo(data.categoryA);
    }

    private void assertRows(Map<String, Object> query, List<Long> ids, List<ResourceResponse> resources) {
        List<RelocationResponse> rows = data.rows(query);
        assertThat(rows).as("Filtered relocation IDs: %s", query).extracting(RelocationResponse::getId)
                .containsExactlyInAnyOrderElementsOf(ids);
        assertThat(rows).allSatisfy(row -> {
            assertThat(row.getEquipmentItems()).isEmpty();
            assertThat(row.getItems()).as("Trimmed cargo for relocation %s", row.getId())
                    .extracting(i -> i.getResource().getId())
                    .containsExactlyInAnyOrderElementsOf(resources.stream().map(ResourceResponse::getId).toList());
            row.getItems().forEach(item -> assertThat(item.getAmount()).isEqualByComparingTo(
                    item.getResource().getId().equals(data.first.getId()) ? "2"
                            : item.getResource().getId().equals(data.sameCategory.getId()) ? "3" : "5"));
        });
    }

    private void assertResourceExcel(Map<String, Object> query, Map<String, Integer> expected) {
        List<List<String>> workbook = data.excel(query);
        List<String> headers = workbook.stream().filter(row -> row.contains("Кількість") && row.contains("Назва"))
                .findFirst().orElseThrow(() -> new AssertionError("Missing XLSX resource headers: " + workbook));
        int nameColumn = headers.indexOf("Назва");
        int amountColumn = headers.indexOf("Кількість");
        List<List<String>> rows = workbook.stream().skip(workbook.indexOf(headers) + 1L)
                .filter(row -> row.size() > nameColumn && !row.get(nameColumn).isBlank()).toList();
        Map<String, Long> counts = rows.stream().collect(Collectors.groupingBy(
                row -> row.get(nameColumn), Collectors.counting()));
        assertThat(counts).as("Exact XLSX cargo: %s", query).isEqualTo(expected.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().longValue())));
        for (List<String> row : rows) {
            String name = row.get(nameColumn);
            String amount = name.equals(data.sameCategory.getName()) ? "3"
                    : name.equals(data.otherCategory.getName()) ? "5" : "2";
            assertThat(new BigDecimal(row.get(amountColumn).replace(",", "."))).isEqualByComparingTo(amount);
        }
    }

    private void assertEquipmentExcel(Map<String, Object> query) {
        List<List<String>> workbook = data.excel(query);
        Map<String, Object> fullQuery = new LinkedHashMap<>(query);
        fullQuery.remove("size");
        RelocationEquipmentExportAssertions.assertMatches(workbook, data.rows(fullQuery));
    }
}
