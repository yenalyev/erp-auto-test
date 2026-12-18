package com.erp.tests.functional.resource_viewer;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.ResourceTrackerActorScope;
import com.erp.fixtures.ResourceViewerDisassemblyFixture;
import com.erp.models.response.PagedResourceRelocationViewerResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.RelocationResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.*;
import org.testng.annotations.*;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Resource Viewer")
@Feature("Відстеження ресурсів після розбору")
public class ResourceViewerDisassemblyApiTest extends BaseFunctionalTest {
    private ResourceViewerDisassemblyFixture fixture;
    private ResourceTrackerActorScope actor;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void arrangeDisassembly() {
        fixture = new ResourceViewerDisassemblyFixture(testContext, apiExecutor);
        fixture.arrange();
        if (!Boolean.getBoolean("rvw.reassembly.only")) fixture.arrangeExtended();
        fixture.arrangeReassembly();
        actor = new ResourceTrackerActorScope(testContext, apiExecutor, getPlaywrightSessionProvider(), fixture.getSender());
        actor.acquire();
    }

    @AfterClass(alwaysRun = true)
    public void cleanupDisassembly() {
        try { if (fixture != null) fixture.cleanup(); }
        finally { if (actor != null) actor.release(); }
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-001")
    @Description("Real viewer resourceIds + relocationIds: move two parts from a disassembly output batch. Read again after another batch query; no duplicated rows or stock changes.")
    public void recoveredPartsRemainTrackableAndIsolated() {
        var before = fixture.snapshot();
        Allure.step("Відновлена складова: 2 одиниці, один рядок і точна сума", () ->
                assertPart(fixture.getRecoveredMovement().getId(), 2));
        Allure.step("Звичайна партія того ж ресурсу: 1, без домішування розбору", () ->
                assertPart(fixture.getOrdinaryMovement().getId(), 1));
        Allure.step("Повтор першого пошуку після контрольної партії", () ->
                assertPart(fixture.getRecoveredMovement().getId(), 2));
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-002")
    @Description("An unrelated resource target must not return a moved recovered component. Replay the valid target afterwards; control movement and all own stocks stay unchanged.")
    public void unrelatedTargetDoesNotLeakRecoveredParts() {
        var before = fixture.snapshot();
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER, fixture.query(fixture.getUnrelated(), fixture.getRecoveredMovement()));
        assertThat(response.statusCode()).isEqualTo(200);
        var result = response.as(PagedResourceRelocationViewerResponse.class);
        assertThat(result.getContent()).isEmpty();
        assertThat(result.getSums()).allSatisfy(s -> assertThat(s.getAmount()).isEqualByComparingTo(BigDecimal.ZERO));
        assertPart(fixture.getRecoveredMovement().getId(), 2);
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-003")
    @Description("GET export with the same selected recovered batch movement and tracked component as journal; inspect actual workbook invoice, product, ingredient, amount and absence of ordinary invoice.")
    public void exportContainsRecoveredComponentAndExactAmount() {
        var before = fixture.snapshot();
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_EXPORT,
                UserRole.RESOURCE_VIEWER, fixture.query(fixture.getPart(), fixture.getRecoveredMovement()));
        assertThat(response.statusCode()).isEqualTo(200);
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("TC-RVW-DIS-API-003 — recovered.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", new java.io.ByteArrayInputStream(bytes), ".xlsx");
        assertWorkbook(XlsxWorkbookReader.firstSheet(bytes), fixture);
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-004")
    public void anonymousCannotReadRecoveredComponent() {
        var before = fixture.snapshot();
        for (var endpoint : List.of(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET, ApiEndpointDefinition.RESOURCE_VIEWER_EXPORT)) {
            var response = apiExecutor.executeWithQueryParams(endpoint, UserRole.ANONYMOUS,
                    fixture.query(fixture.getPart(), fixture.getRecoveredMovement()));
            assertThat(response.statusCode()).as("Anonymous %s", endpoint).isIn(401, 403);
        }
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-005")
    @Description("Approved full ancestry: raw 2 → part 1 → whole 1 → recovered part; direct move of 2 counts raw=4, reuse into rebuilt then move 1 counts raw=2. Ordinary production stays raw=2. Replay first to isolate BOM cache.")
    public void rawMaterialsSurviveDisassemblyAndReuse() {
        var before = fixture.snapshot();
        assertOrigin(fixture.getRaw(), fixture.getRecoveredMovement(), "4", false);
        assertOrigin(fixture.getRaw(), fixture.getRebuiltMovement(), "2", false);
        assertOrigin(fixture.getRaw(), fixture.getOrdinaryMovement(), "2", false);
        assertOrigin(fixture.getRaw(), fixture.getRecoveredMovement(), "4", false);
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-006")
    @Description("Search original disassembled whole: recovered movement counts 2 wholes with 2 used parts; rebuilt movement counts 1 whole with 1 used part. Ordinary part batch has no whole ancestry.")
    public void originalItemIsFoundThroughRecoveredAndReusedParts() {
        var before = fixture.snapshot();
        assertOrigin(fixture.getWhole(), fixture.getRecoveredMovement(), "2", true);
        assertOrigin(fixture.getWhole(), fixture.getRebuiltMovement(), "1", true);
        var ordinary = query(fixture.getWhole(), fixture.getOrdinaryMovement());
        assertThat(ordinary.jsonPath().getList("content")).isEmpty();
        assertThat(ordinary.jsonPath().getList("sums.amount", BigDecimal.class)).allSatisfy(a -> assertThat(a).isEqualByComparingTo("0"));
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-007")
    @Description("Two selected moves across recovered/rebuilt paths, size=1, page 0 then 1: raw total 4+2=6 independent of page; both physical movements exactly once; original-whole total=3, unrelated ordinary batch excluded.")
    public void ancestryTotalsStayExactAcrossPagesAndPaths() {
        var before = fixture.snapshot();
        var params = fixture.query(fixture.getRaw(), fixture.getRecoveredMovement(), fixture.getRebuiltMovement());
        params.put("size", 1);
        var ids = new java.util.HashSet<Long>();
        for (int page = 0; page < 2; page++) {
            params.put("page", page);
            var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                    UserRole.RESOURCE_VIEWER, params);
            assertThat(response.statusCode()).isEqualTo(200);
            var result = response.as(PagedResourceRelocationViewerResponse.class);
            assertThat(result.getContent()).hasSize(1);
            assertThat(ids.add(result.getContent().getFirst().getRelocationId())).isTrue();
            assertThat(result.getPage().getTotalElements()).isEqualTo(2);
            assertThat(result.getSums()).singleElement().satisfies(sum -> {
                assertThat(sum.getResourceId()).isEqualTo(fixture.getRaw().getId());
                assertThat(sum.getAmount()).isEqualByComparingTo("6");
            });
        }
        assertThat(ids).containsExactlyInAnyOrder(fixture.getRecoveredMovement().getId(), fixture.getRebuiltMovement().getId());
        var whole = query(fixture.getWhole(), fixture.getRecoveredMovement(), fixture.getRebuiltMovement());
        assertThat(whole.jsonPath().getList("sums.amount", BigDecimal.class)).singleElement()
                .satisfies(amount -> assertThat(amount).isEqualByComparingTo("3"));
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-008")
    @Description("Two disassemblies: whole → 3 middle → 15 leaf. Move 1 leaf: whole=1/15, middle=1/5, raw=2/5. Nested parts must retain middle=1/5 then leaf=1 and both ancestor names.")
    public void traceTwoDisassembliesWithNestedParts() {
        var before = fixture.snapshot();
        var response = query(fixture.getNestedWhole(),fixture.getNestedSmall());
        assertPreciseAmount(response,fixture.getNestedWhole(),BigDecimal.ONE.divide(new BigDecimal("15"),java.math.MathContext.DECIMAL128));
        assertThat(response.jsonPath().getList("content[0].disassembledFrom",String.class))
                .containsExactlyInAnyOrder(fixture.getNestedWhole().getName(),fixture.getNestedMiddle().getName());
        assertThat(response.jsonPath().getLong("content[0].ingredients[0].parts[0].resourceId")).isEqualTo(fixture.getNestedMiddle().getId());
        assertThat(response.jsonPath().getObject("content[0].ingredients[0].parts[0].amount",BigDecimal.class)).isEqualByComparingTo("0.2");
        assertThat(response.jsonPath().getLong("content[0].ingredients[0].parts[0].parts[0].resourceId")).isEqualTo(fixture.getNestedLeaf().getId());
        assertThat(response.jsonPath().getObject("content[0].ingredients[0].parts[0].parts[0].amount",BigDecimal.class)).isEqualByComparingTo("1");
        assertPreciseAmount(query(fixture.getNestedMiddle(),fixture.getNestedSmall()),fixture.getNestedMiddle(),new BigDecimal("0.2"));
        assertPreciseAmount(query(fixture.getRaw(),fixture.getNestedSmall()),fixture.getRaw(),new BigDecimal("0.4"));
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-009")
    @Description("One movement selects 1 recovered + 1 ordinary part by UUID; another contains a product made from those mixed origins. Whole counts only recovered share=1, raw counts both shares=4; replay ordinary must not acquire whole ancestry.")
    public void mixedBatchesKeepOnlyTheirOwnAncestry() {
        var before = fixture.snapshot();
        for (var movement : List.of(fixture.getMixedMovement(),fixture.getMixedRebuiltMovement())) {
            assertPreciseAmount(query(fixture.getWhole(),movement),fixture.getWhole(),BigDecimal.ONE);
            assertPreciseAmount(query(fixture.getRaw(),movement),fixture.getRaw(),new BigDecimal("4"));
        }
        var mixed = query(fixture.getWhole(),fixture.getMixedMovement());
        assertThat(mixed.jsonPath().getObject("content[0].amount",BigDecimal.class)).isEqualByComparingTo("1");
        assertThat(mixed.jsonPath().getObject("content[0].itemAmount",BigDecimal.class)).isEqualByComparingTo("2");
        assertThat(query(fixture.getWhole(),fixture.getOrdinaryMovement()).jsonPath().getList("content")).isEmpty();
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-010")
    @Description("Non-terminating fractions survive two disassemblies: leaf 1 gives whole 1/15, leaf 5 gives 1/3; combined sum=0.4. Moving 22.5 gives 1.5, never integer rounding. Repeat queries and require stock isolation.")
    public void fractionalAmountsRemainPreciseInRowsAndSums() {
        var before = fixture.snapshot();
        assertPreciseAmount(query(fixture.getNestedWhole(),fixture.getNestedThird()),fixture.getNestedWhole(),BigDecimal.ONE.divide(new BigDecimal("3"),java.math.MathContext.DECIMAL128));
        assertPreciseAmount(query(fixture.getNestedWhole(),fixture.getNestedLarge()),fixture.getNestedWhole(),new BigDecimal("1.5"));
        var both = query(fixture.getNestedWhole(),fixture.getNestedSmall(),fixture.getNestedThird());
        assertThat(both.jsonPath().getList("content")).hasSize(2);
        assertThat(both.jsonPath().getObject("sums[0].amount",BigDecimal.class)).isCloseTo(new BigDecimal("0.4"),org.assertj.core.data.Offset.offset(new BigDecimal("0.000000000001")));
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-011")
    @Description("Accepted rounding: XLSX ancestors below one keep five decimals; amounts at least one use HALF_UP to integer. Compare with exact API decimals, including the near-1.5 boundary; used nested parts remain present.")
    public void exportRoundsAncestorAmounts() {
        var before = fixture.snapshot();
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_EXPORT,UserRole.RESOURCE_VIEWER,
                fixture.query(fixture.getNestedWhole(),fixture.getNestedSmall(),fixture.getNestedThird(),fixture.getNestedLarge()));
        assertThat(response.statusCode()).isEqualTo(200);
        byte[] bytes=response.asByteArray();
        Allure.addAttachment("TC-RVW-DIS-API-011 — fractional.xlsx","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",new java.io.ByteArrayInputStream(bytes),".xlsx");
        var rows=XlsxWorkbookReader.firstSheet(bytes);assertThat(rows).hasSize(4);var headers=rows.getFirst();
        var expected = new java.util.HashMap<String,BigDecimal>();
        for (var movement : List.of(fixture.getNestedSmall(),fixture.getNestedThird(),fixture.getNestedLarge())) {
            var exact = query(fixture.getNestedWhole(),movement).jsonPath()
                    .using(new io.restassured.path.json.config.JsonPathConfig().numberReturnType(
                            io.restassured.path.json.config.JsonPathConfig.NumberReturnType.BIG_DECIMAL))
                    .getObject("content[0].ingredients[0].totallyUsage",BigDecimal.class);
            // Keep the stored decimal at a half boundary; display rounding must not round it twice.
            expected.put(movement.getInvoiceNumber(),exact.setScale(exact.compareTo(BigDecimal.ONE)<0?5:0,java.math.RoundingMode.HALF_UP));
        }
        for(var row:rows.subList(1,rows.size())) {
            assertThat(row.get(headers.indexOf("Складові"))).isEqualTo(fixture.getNestedWhole().getName());
            var value=new BigDecimal(row.get(headers.indexOf("Кількість")).replace(',','.'));
            var expectedAmount = expected.get(row.get(headers.indexOf("Номер накладної")));
            assertThat(value).isEqualByComparingTo(expectedAmount);
            assertThat(row.get(headers.indexOf("Використані частини"))).contains(fixture.getNestedMiddle().getName(),fixture.getNestedLeaf().getName());
        }
        fixture.assertUnchanged(before);
    }

    private void assertPreciseAmount(io.restassured.response.Response response,ResourceResponse target,BigDecimal amount) {
        var value=response.as(PagedResourceRelocationViewerResponse.class);
        assertThat(value.getContent()).singleElement().satisfies(row -> assertThat(row.getIngredients()).singleElement().satisfies(i -> {
            assertThat(i.getResourceId()).isEqualTo(target.getId());
            assertThat(i.getTotallyUsage()).isCloseTo(amount,org.assertj.core.data.Offset.offset(new BigDecimal("0.000000000001")));
        }));
        assertThat(value.getSums()).singleElement().satisfies(s -> {
            assertThat(s.getResourceId()).isEqualTo(target.getId());
            assertThat(s.getAmount()).isCloseTo(amount,org.assertj.core.data.Offset.offset(new BigDecimal("0.000000000001")));
        });
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-012")
    @Description("Real constituent lineage: raw→P/Q→A(3P+2Q)→disassemble→B(2P+Q)→send 2,4,3 B. Each moved B must explode to its recovered P/Q and their raw, with no unrelated components.")
    public void differentProductRetainsRecoveredConstituents() {
        var before=fixture.snapshot();
        int[] amounts={2,4,3};
        for(int i=0;i<amounts.length;i++) {
            var movement=fixture.getReassemblyMovements().get(i);int n=amounts[i];
            for(var target:java.util.Map.of(fixture.getComponentP(),2*n,fixture.getComponentQ(),n,fixture.getReassemblyRaw(),7*n).entrySet()) {
                var response=query(target.getKey(),movement);
                assertPreciseAmount(response,target.getKey(),BigDecimal.valueOf(target.getValue()));
                assertThat(response.jsonPath().getLong("content[0].relocationId")).isEqualTo(movement.getId());
                assertThat(response.jsonPath().getLong("content[0].product.id")).isEqualTo(fixture.getAssembledB().getId());
            }
            assertThat(query(fixture.getUnrelated(),movement).jsonPath().getList("content")).isEmpty();
        }
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-013")
    @Description("Different integer shipment amounts 2,4,3 yield original A equivalents max(P/3,Q/2)=4/3,8/3,2. API must retain precision and report used P=4,8,6 and Q=2,4,3. No missing-raw inference is made from rounded displays.")
    public void alternativeNumbersSeparatePrecisionFromDisplay() {
        var before=fixture.snapshot();int[] amounts={2,4,3};
        for(int i=0;i<amounts.length;i++) {
            int n=amounts[i];var response=query(fixture.getOriginalA(),fixture.getReassemblyMovements().get(i));
            assertPreciseAmount(response,fixture.getOriginalA(),BigDecimal.valueOf(2L*n).divide(BigDecimal.valueOf(3),java.math.MathContext.DECIMAL128));
            var parts=response.jsonPath().getList("content[0].ingredients[0].parts",java.util.Map.class);
            assertThat(parts).hasSize(2);
            for(var part:parts) {
                long id=((Number)part.get("resourceId")).longValue();
                assertThat(id).isIn(fixture.getComponentP().getId(),fixture.getComponentQ().getId());
                assertThat(new BigDecimal(part.get("amount").toString())).isEqualByComparingTo(BigDecimal.valueOf(id==fixture.getComponentP().getId()?2L*n:n));
            }
        }
        fixture.assertUnchanged(before);
    }

    @Test
    @TestCaseId("TC-RVW-DIS-API-014")
    @Description("Accepted export rounding for original A equivalents 4/3,8/3,2: cells must be 1,3,2. API precision is checked separately; preserve invoice and stock isolation assertions.")
    public void alternativeNumbersExportUsesAcceptedRounding() {
        var before=fixture.snapshot();
        var response=apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_EXPORT,UserRole.RESOURCE_VIEWER,
                fixture.query(fixture.getOriginalA(),fixture.getReassemblyMovements().toArray(RelocationResponse[]::new)));
        assertThat(response.statusCode()).isEqualTo(200);byte[] bytes=response.asByteArray();
        Allure.addAttachment("TC-RVW-DIS-API-014 — alternative-numbers.xlsx","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",new java.io.ByteArrayInputStream(bytes),".xlsx");
        var rows=XlsxWorkbookReader.firstSheet(bytes);assertThat(rows).hasSize(4);var headers=rows.getFirst();
        var softly=new org.assertj.core.api.SoftAssertions();int[] amounts={2,4,3};int[] displayed={1,3,2};
        for(int i=0;i<amounts.length;i++) {
            var number=fixture.getReassemblyMovements().get(i).getInvoiceNumber();
            var matches=rows.subList(1,rows.size()).stream().filter(r->number.equals(r.get(headers.indexOf("Номер накладної")))).toList();
            assertThat(matches).hasSize(1);var row=matches.getFirst();
            var expected=BigDecimal.valueOf(displayed[i]);
            softly.assertThat(new BigDecimal(row.get(headers.indexOf("Кількість")).replace(',','.'))).as("B=%s invoice=%s",amounts[i],number).isEqualByComparingTo(expected);
        }
        fixture.assertUnchanged(before);softly.assertAll();
    }

    @Step("Прочитати відстеження походження {target.name}")
    private io.restassured.response.Response query(ResourceResponse target, RelocationResponse... movements) {
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER, fixture.query(target, movements));
        assertThat(response.statusCode()).isEqualTo(200);
        Allure.addAttachment("Ancestry response", "application/json", response.asPrettyString(), ".json");
        return response;
    }

    private void assertOrigin(ResourceResponse target, RelocationResponse movement, String amount, boolean parts) {
        var response = query(target, movement);
        var result = response.as(PagedResourceRelocationViewerResponse.class);
        assertThat(result.getContent()).singleElement().satisfies(row -> {
            assertThat(row.getRelocationId()).isEqualTo(movement.getId());
            assertThat(row.getIngredients()).singleElement().satisfies(ingredient -> {
                assertThat(ingredient.getResourceId()).isEqualTo(target.getId());
                assertThat(ingredient.getTotallyUsage()).isEqualByComparingTo(amount);
            });
        });
        assertThat(result.getSums()).singleElement().satisfies(sum -> {
            assertThat(sum.getResourceId()).isEqualTo(target.getId());
            assertThat(sum.getAmount()).isEqualByComparingTo(amount);
        });
        if (parts) {
            assertThat(response.jsonPath().getList("content[0].disassembledFrom", String.class)).containsExactly(fixture.getWhole().getName());
            assertThat(response.jsonPath().getList("content[0].ingredients[0].parts.resourceId", Long.class)).containsExactly(fixture.getPart().getId());
            assertThat(response.jsonPath().getList("content[0].ingredients[0].parts.amount", BigDecimal.class)).singleElement()
                    .satisfies(a -> assertThat(a).isEqualByComparingTo(amount));
        }
    }

    private void assertPart(Long relocationId, int amount) {
        var params = fixture.query(fixture.getPart(), fixture.getRecoveredMovement());
        params.put("relocationIds", List.of(relocationId));
        var response = apiExecutor.executeWithQueryParams(ApiEndpointDefinition.RESOURCE_VIEWER_RELOCATIONS_GET,
                UserRole.RESOURCE_VIEWER, params);
        assertThat(response.statusCode()).isEqualTo(200);
        var result = response.as(PagedResourceRelocationViewerResponse.class);
        assertThat(result.getContent()).singleElement().satisfies(row -> {
            assertThat(row.getRelocationId()).isEqualTo(relocationId);
            assertThat(row.getProduct().getId()).isEqualTo(fixture.getPart().getId());
            assertThat(row.getAmount()).isEqualByComparingTo(BigDecimal.valueOf(amount));
            assertThat(row.getIngredients()).singleElement().satisfies(ingredient -> {
                assertThat(ingredient.getResourceId()).isEqualTo(fixture.getPart().getId());
                assertThat(ingredient.getUsage()).isEqualByComparingTo("1");
                assertThat(ingredient.getTotallyUsage()).isEqualByComparingTo(BigDecimal.valueOf(amount));
            });
        });
        assertThat(result.getPage().getTotalElements()).isEqualTo(1);
        assertThat(result.getSums()).singleElement().satisfies(sum -> {
            assertThat(sum.getResourceId()).isEqualTo(fixture.getPart().getId());
            assertThat(sum.getAmount()).isEqualByComparingTo(BigDecimal.valueOf(amount));
        });
    }

    public static void assertWorkbook(List<List<String>> rows, ResourceViewerDisassemblyFixture fixture) {
        assertThat(rows).hasSize(2);
        var headers = rows.getFirst(); var row = rows.get(1);
        assertThat(row.get(headers.indexOf("Номер накладної"))).isEqualTo(fixture.getRecoveredMovement().getInvoiceNumber());
        assertThat(row.get(headers.indexOf("Виріб"))).isEqualTo(fixture.getPart().getName());
        assertThat(row.get(headers.indexOf("Складові"))).isEqualTo(fixture.getPart().getName());
        assertThat(new BigDecimal(row.get(headers.indexOf("Кількість")).replace(',', '.'))).isEqualByComparingTo("2");
    }
}
