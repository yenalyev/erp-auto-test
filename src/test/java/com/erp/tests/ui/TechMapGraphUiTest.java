package com.erp.tests.ui;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechMapGraphFixture;
import com.erp.pages.TechMapGraphPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.erp.models.response.TechnologicalMapResponse;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.*;
import org.testng.annotations.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Epic("Technological Maps")
@Feature("REQ-MFG-GRAPH")
public class TechMapGraphUiTest extends BaseUITest {
    private TechMapGraphFixture data;

    @BeforeClass(alwaysRun = true)
    public void seedGraph() { data = new TechMapGraphFixture(testContext, apiExecutor); data.prepare(); }

    @BeforeMethod(alwaysRun = true)
    public void loginGraphAdmin() {
        browserContext.clearCookies();
        injectSessionCookies(cachedSessionCookies(UserRole.ADMIN), sessionCookieDomain());
        injectWorkspaceView(UserRole.ADMIN, data.location.getId());
    }

    @AfterClass(alwaysRun = true)
    public void cleanupGraph() { if (data != null) data.cleanup(); }

    @Test @TestCaseId("TC-TM-GRAPH-UI-001")
    @Description("AC-01: вибрати власну локацію, знайти активну карту за повною назвою й відкрити її граф кнопкою рядка. Відомий дефект: кнопка графа відсутня в рядку; доступ через історію версій не замінює цей flow.")
    public void everyListedMapHasGraphAction() {
        var list = new TechnologicalMapsListPage(page).openForStorage(data.location.getId());
        try {
            for (var map : new TechnologicalMapResponse[]{data.root, data.middle, data.sibling, data.grouped}) {
                Allure.step("Знайти техкарту за повною назвою: " + map.getName(), () -> { list.filterByName(map.getName()); });
                var row = page.locator("table tbody tr").filter(new Locator.FilterOptions()
                        .setHas(page.getByText(map.getName(), new Page.GetByTextOptions().setExact(true))));
                assertThat(row).isVisible();
                list.attachScreenshot("TC-TM-GRAPH-UI-001 — знайдена карта " + map.getName());
                Allure.addAttachment("TC-TM-GRAPH-UI-001 — доступні дії рядка " + map.getId(),
                        "text/plain", row.getByRole(AriaRole.BUTTON).all().stream()
                                .map(action -> "title=" + action.getAttribute("title")
                                        + "; text=" + action.innerText()
                                        + "; testid=" + action.getAttribute("data-testid"))
                                .collect(java.util.stream.Collectors.joining("\n")));
                var button = row.getByTestId("tech-map-graph-open-" + map.getId());
                assertThat(button).isVisible();
                Allure.step("Відкрити граф кнопкою знайденого рядка", () -> { button.click(); });
                var graph = new TechMapGraphPage(page);
                assertThat(graph.dialog()).isVisible();
                assertThat(graph.dialog().getByRole(AriaRole.HEADING)).hasText(map.getName());
                assertThat(graph.nodes().first()).isVisible();
                graph.attachScreenshot("TC-TM-GRAPH-UI-001 — граф вибраної карти " + map.getName());
                graph.close();
            }
        } finally {
            data.assertUnchanged();
        }
    }

    @Test @TestCaseId("TC-TM-GRAPH-UI-002")
    @Description("AC-02 незалежно від дефекту входу зі списку: реальний граф з історії версій. Точний ланцюжок A→B→C→raw, незалежні ресурси відсутні, повторне відкриття та незмінність карт.")
    public void versionsGraphShowsRecursiveNodesAndEdges() {
        var graph = new TechMapGraphPage(page).openVersionsGraph(data.root);
        graph.attachScreenshot("TC-TM-GRAPH-UI-002 — вкладений граф");
        graph.assertNodes(data.product, data.middleProduct, data.bottomProduct, data.raw);
        assertThat(graph.edges()).hasCount(3);
        String a = data.product.getId().toString();
        String b = "root/" + data.middleProduct.getId();
        String c = b + "/" + data.bottomProduct.getId();
        graph.assertEdge(b, a); graph.assertEdge(c, b); graph.assertEdge(c + "/" + data.raw.getId(), c);
        graph.close();
        page.getByTestId("tech-map-graph-open-" + data.root.getId()).click();
        graph.assertNodes(data.product, data.middleProduct, data.bottomProduct, data.raw);
        graph.close();
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-GRAPH-UI-003")
    public void terminalResourceAndDifferentRootStayIsolated() {
        var graph = new TechMapGraphPage(page).openVersionsGraph(data.bottom);
        graph.attachScreenshot("TC-TM-GRAPH-UI-003 — сировина без техкарти");
        graph.assertNodes(data.bottomProduct, data.raw);
        assertThat(graph.edges()).hasCount(1);
        String c = data.bottomProduct.getId().toString();
        graph.assertEdge("root/" + data.raw.getId(), c);
        graph.close();
        graph.openVersionsGraph(data.sibling);
        graph.attachScreenshot("TC-TM-GRAPH-UI-003 — інша вибрана карта");
        graph.assertNodes(data.otherProduct, data.otherRaw);
        assertThat(graph.edges()).hasCount(1);
        String other = data.otherProduct.getId().toString();
        graph.assertEdge("root/" + data.otherRaw.getId(), other);
        graph.close();
        data.assertUnchanged();
    }

    @Test @TestCaseId("TC-TM-GRAPH-UI-006")
    @Description("CPMA-1237: кнопка в рядку відкриває обидва рівнозначні виходи з окремими нормами, спільними входами й вкладеною гілкою. Повторне відкриття зберігає їх, незалежна карта ізольована.")
    public void listedMultiOutputGraphShowsSharedRecipe() {
        var map = data.createMultiOutputGraph(2);
        var graph = new TechMapGraphPage(page);
        try {
            graph.openGraphFromList(map, data.location.getId());
            assertMultiOutputGraph(graph, map, 2, "TC-TM-GRAPH-UI-006");
            graph.close();
            page.getByTestId("tech-map-graph-open-" + map.getId()).click();
            assertMultiOutputGraph(graph, map, 2, "TC-TM-GRAPH-UI-006 — повторне відкриття");
            graph.close();

            graph.openGraphFromList(data.sibling, data.location.getId());
            graph.attachScreenshot("TC-TM-GRAPH-UI-006 — незалежна одновихідна карта");
            graph.assertNodes(data.otherProduct, data.otherRaw);
            assertThat(graph.edges()).hasCount(1);
            graph.close();
        } finally {
            data.assertUnchanged();
        }
    }

    @Test @TestCaseId("TC-TM-GRAPH-UI-007")
    @Description("CPMA-1237: граф з історії версій показує всі десять виходів, окремі норми й зв’язки з єдиним спільним рецептом. Відомий дефект: легенда перекриває назву верхнього виходу після відкриття.")
    public void versionsGraphShowsAllTenOutputs() {
        var map = data.createMultiOutputGraph(10);
        try {
            var graph = new TechMapGraphPage(page).openVersionsGraph(map);
            assertMultiOutputGraph(graph, map, 10, "TC-TM-GRAPH-UI-007");
            graph.attachScreenshot("TC-TM-GRAPH-UI-007 — розміщення легенди після завантаження графа");
            graph.assertOutputLabelsClearOfLegend(map);
            graph.close();
        } finally {
            data.assertUnchanged();
        }
    }

    private void assertMultiOutputGraph(TechMapGraphPage graph, TechnologicalMapResponse map, int count,
                                        String label) {
        graph.attachScreenshot(label + " — граф техкарти");
        graph.attachStructure(label);

        // Shared nodes: direct raw input, one alternative group, its two members, C, and nested raw.
        assertThat(graph.nodes()).hasCount(count + 6);
        assertThat(graph.edges()).hasCount(count * 2 + 2);
        String raw = "root/" + data.raw.getId();
        String group = "root/g" + map.getGroups().getFirst().getId();
        String middle = group + "/" + data.middleProduct.getId();
        String bottom = middle + "/" + data.bottomProduct.getId();
        String nestedRaw = bottom + "/" + data.raw.getId();

        graph.assertResourceAmount(raw, data.raw, "2");
        graph.assertResourceAmount(middle, data.middleProduct, "1");
        graph.assertResourceAmount(group + "/" + data.alternative.getId(), data.alternative, "1");
        graph.assertResourceAmount(bottom, data.bottomProduct, "2");
        graph.assertResourceAmount(nestedRaw, data.raw, "2");
        graph.assertEdge(bottom, middle);
        graph.assertEdge(nestedRaw, bottom);
        for (var output : map.getOutput()) {
            var resource = output.getResource();
            String id = resource.getId().toString();
            String amount = java.math.BigDecimal.valueOf(output.getAmount()).stripTrailingZeros().toPlainString();
            graph.assertResourceAmount(id, resource, amount);
            graph.assertEdge(raw, id);
            graph.assertEdge(group, id);
        }
    }

    @Test @TestCaseId("TC-TM-GRAPH-UI-004")
    @Description("Список → пошук P → історія версій → граф. Шість ресурсних вузлів, контейнер групи B(default)/X та чотири ребра. Вкладена гілка B→C→R зберігається.")
    public void defaultAlternativeGraphExpandsNestedRecipe() {
        try {
            var graph = new TechMapGraphPage(page).openVersionsGraphFromList(data.grouped, data.location.getId());
            graph.attachScreenshot("TC-TM-GRAPH-UI-004 — граф default альтернативи");
            graph.attachStructure("TC-TM-GRAPH-UI-004");
            // Raw occurs both as a fixed input of the root and as a leaf below B → C.
            // Both alternatives are visible; the default additionally expands into C → raw.
            graph.assertNodes(data.altProduct, data.raw, data.middleProduct, data.alternative,
                    data.bottomProduct, data.raw);
            assertThat(graph.nodes()).hasCount(7);
            assertThat(graph.edges()).hasCount(4);
            String root = data.altProduct.getId().toString();
            String group = "root/g" + data.grouped.getGroups().getFirst().getId();
            String b = group + "/" + data.middleProduct.getId();
            String c = b + "/" + data.bottomProduct.getId();
            assertThat(graph.dialog().locator(".react-flow__node-resource[data-id='" + group + "/"
                    + data.alternative.getId() + "']")).isVisible();
            graph.assertEdge("root/" + data.raw.getId(), root);
            graph.assertEdge(group, root);
            graph.assertEdge(c, b);
            graph.assertEdge(c + "/" + data.raw.getId(), c);
            graph.close();
        } finally {
            data.assertUnchanged();
        }
    }

    @Test @TestCaseId("TC-TM-GRAPH-UI-005")
    @Description("AC-03 уточнений користувачем 29.10.2026 скріншотом очікуваного вигляду: дві групи мають різні видимі кольори, рамки default/non-default збігаються з легендою; default має *. Звичайні вузли, повторне відкриття й інша карта; GET незмінності навіть при FAIL.")
    public void alternativeGroupColorsMatchLegend() {
        data.preparePalette();
        try {
            var graph = new TechMapGraphPage(page).openVersionsGraph(data.palette);
            String root = data.paletteProduct.getId().toString();
            graph.attachScreenshot("TC-TM-GRAPH-UI-005 — дві групи й легенда");
            graph.attachStructure("TC-TM-GRAPH-UI-005");
            var first = graph.legendColor(data.marker + "-first");
            var second = graph.legendColor(data.marker + "-second");
            org.assertj.core.api.Assertions.assertThat(first).as("Different groups use distinct colors").isNotEqualTo(second);
            Allure.step("Default/non-default рамки обох груп відповідають легенді", () -> {
                graph.assertAlternativeBorder(root + "/" + data.middleProduct.getId(), data.middleProduct, first, true);
                graph.assertAlternativeBorder(root + "/" + data.alternative.getId(), data.alternative, first, true);
                graph.assertAlternativeBorder(root + "/" + data.otherProduct.getId(), data.otherProduct, second, true);
                graph.assertAlternativeBorder(root + "/" + data.otherRaw.getId(), data.otherRaw, second, true);
                graph.assertDefaultMarker(root + "/" + data.middleProduct.getId(), true);
                graph.assertDefaultMarker(root + "/" + data.otherProduct.getId(), true);
                graph.assertDefaultMarker(root + "/" + data.alternative.getId(), false);
                graph.assertDefaultMarker(root + "/" + data.otherRaw.getId(), false);
                graph.assertAlternativeBorder(root, data.paletteProduct, first, false);
                graph.assertAlternativeBorder(root + "/" + data.raw.getId(), data.raw, second, false);
            });
            graph.close();
            graph.openVersionsGraph(data.sibling);
            graph.attachScreenshot("TC-TM-GRAPH-UI-005 — звичайна незалежна карта");
            String other = data.otherProduct.getId().toString();
            graph.assertAlternativeBorder(other, data.otherProduct, second, false);
            graph.assertAlternativeBorder(other + "/" + data.otherRaw.getId(), data.otherRaw, second, false);
            graph.close();
            graph.openVersionsGraph(data.palette);
            graph.attachScreenshot("TC-TM-GRAPH-UI-005 — повторне відкриття");
            org.assertj.core.api.Assertions.assertThat(graph.legendColor(data.marker + "-first")).isEqualTo(first);
            org.assertj.core.api.Assertions.assertThat(graph.legendColor(data.marker + "-second")).isEqualTo(second);
            graph.assertAlternativeBorder(root + "/" + data.middleProduct.getId(), data.middleProduct, first, true);
            graph.assertAlternativeBorder(root + "/" + data.otherRaw.getId(), data.otherRaw, second, true);
            graph.close();
        } finally {
            data.assertUnchanged();
        }
    }
}
