package com.erp.tests.functional.analytics;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.PlanFaitaSourceFixture;
import com.erp.fixtures.PlanFaitaSourceFixture.*;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.PlanAnalyticsRowsSnapshot;
import com.erp.utils.assertions.PlanAnalyticsExportAssertions;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.time.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Analytics")
@Feature("Plan analytics — independent primary FAITA oracle")
public class PlanAnalyticsFaitaSourceApiTest extends BaseFunctionalTest {
    private PlanFaitaSourceFixture source;
    private static final ObjectMapper JSON=new ObjectMapper();

    @BeforeClass(alwaysRun=true,dependsOnMethods="baseTestClassSetup")
    public void openReadOnlySource() { source=new PlanFaitaSourceFixture(); }
    @AfterClass(alwaysRun=true)
    public void closeReadOnlySource() { if(source!=null) source.close(); }

    @DataProvider(name="periods")
    public Object[][] periods() {
        YearMonth m=YearMonth.from(LocalDate.now(ZoneId.of("Europe/Kyiv"))).minusMonths(1);
        return new Object[][] {{"month",m.atDay(1),m.atEndOfMonth()},{"three months",m.minusMonths(2).atDay(1),m.atEndOfMonth()}};
    }

    @DataProvider(name="excelPeriods")
    public Object[][] excelPeriods() throws Exception {
        String reference=System.getProperty("plan.analytics.faita.referenceEvidence");
        if(reference==null) return periods();
        Map<String,Object[]> periods=new LinkedHashMap<>();
        for(var entry:JSON.readTree(Path.of(reference).toFile()).path("primarySourceEvidence")) {
            if(!entry.path("label").asText().startsWith("FAITA primary summary")) continue;
            var data=entry.path("data");String from=data.path("from").asText(),to=data.path("to").asText();
            periods.put(from+"/"+to,new Object[]{data.path("period").asText(),LocalDate.parse(from),LocalDate.parse(to)});
        }
        assertThat(periods).as("Two source periods in reference evidence").hasSize(2);
        return periods.values().toArray(Object[][]::new);
    }

    @Test(dataProvider="excelPeriods")
    @TestCaseId("TC-PLAN-ANL-XLSX-API-005")
    @Description("REQ-PLAN-ANL-EXCEL AC-05. Real GET export with all categoryIds and page=1/size=1, then without selection. "
            + "Every numeric usedPm/usedSbs/used cell and per-unit total matches raw FAITA. Resource identity comes "
            + "from primary DB dictionaries, not analytics API. Primary signatures must remain stable and match "
            + "referenceEvidence when supplied. No import/refresh/DML.")
    public void excelUsageMatchesRawFaita(String period,LocalDate from,LocalDate to) throws Exception {
        var snapshot=source.capture(from,to);evidence(snapshot,period);assertCoverage(snapshot);
        assertHistoricalSource(snapshot,period);
        Map<String,Object> dates=new LinkedHashMap<>();dates.put("fromDate",from.toString());dates.put("toDate",to.toString());
        Map<String,Object> selection=new LinkedHashMap<>(dates);
        selection.put("categoryIds",snapshot.resources().values().stream().map(ResourceInfo::categoryId).distinct().toList());
        Map<String,byte[]> files=new LinkedHashMap<>();Map<String,Map<String,Object>> requests=new LinkedHashMap<>();
        for(String variant:List.of("all categories; export page=1 size=1","without selection")) {
            Allure.step("Download real Excel — "+period+" — "+variant);
            var params=new LinkedHashMap<>(variant.equals("without selection")?dates:selection);
            if(!variant.equals("without selection")){params.put("page",1);params.put("size",1);}
            var response=apiExecutor.executeWithQueryParams(ApiEndpointDefinition.PLAN_ANALYTIC_EXPORT_GET,UserRole.ADMIN,params);
            assertThat(response.statusCode()).as("Real plan/export "+variant).isEqualTo(200);
            assertThat(response.getHeader("Content-Disposition")).contains("attachment").containsIgnoringCase(".xlsx");
            byte[] bytes=response.asByteArray();files.put(variant,bytes);requests.put(variant,params);
            Allure.addAttachment("FAITA Excel — "+period+" — "+variant,"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",new java.io.ByteArrayInputStream(bytes),".xlsx");
        }
        var after=source.capture(from,to);
        json("FAITA source stability — Excel "+period,Map.of("before",snapshot.sourceSignature(),"after",after.sourceSignature(),"beforeEvents",snapshot.rawEvents(),"afterEvents",after.rawEvents()));
        assertThat(after.sourceSignature()).as("Primary FAITA unchanged across both Excel exports").isEqualTo(snapshot.sourceSignature());
        var raw=byResource(snapshot);
        List<Map<String,Object>> catalog=new ArrayList<>();
        for(var captured:List.of(snapshot,after))captured.resources().forEach((id,info)->{
            var label=captured.labels().get(id);Map<String,Object> row=new LinkedHashMap<>();
            row.put("resourceId",id);row.put("resourceName",Objects.toString(label.name(),""));
            row.put("resourceCategoryName",Objects.toString(label.category(),""));row.put("unit",Objects.toString(info.unit(),""));
            putUsage(row,raw.getOrDefault(id,Map.of()));catalog.add(row);
        });
        for(var entry:files.entrySet()) {
            String variant=entry.getKey();byte[] bytes=entry.getValue();
            var actual=PlanAnalyticsExportAssertions.assertUsageMatches(bytes,catalog);
            json("FAITA primary vs Excel — "+period+" — "+variant,Map.of("exportFilters",requests.get(variant),
                    "rows",actual.rows().size(),"units",actual.totals().size(),"sourceSignature",snapshot.sourceSignature(),
                    "expectedByResource",raw,"catalog",catalog,"actualUsage",actual.rows(),"actualTotals",actual.totals(),
                    "xlsxSha256",HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)),"mismatchCount",0));
            Allure.step("PASS: every Excel usage cell and per-unit total matches raw FAITA — "+variant);
        }
    }

    private static void putUsage(Map<String,Object> target,Map<String,BigDecimal> values) {
        BigDecimal pm=values.getOrDefault("PM",BigDecimal.ZERO),sbs=values.getOrDefault("SBS",BigDecimal.ZERO);
        target.put("usedPm",pm);target.put("usedSbs",sbs);target.put("used",pm.add(sbs));
    }

    private static void assertHistoricalSource(Snapshot snapshot,String period) throws Exception {
        String reference=System.getProperty("plan.analytics.faita.referenceEvidence");if(reference==null)return;
        Set<String> signatures=new HashSet<>();
        for(var entry:JSON.readTree(Path.of(reference).toFile()).path("primarySourceEvidence")) {
            var data=entry.path("data");
            if(entry.path("label").asText().startsWith("FAITA primary summary")&&data.path("from").asText().equals(snapshot.from())&&data.path("to").asText().equals(snapshot.to()))
                signatures.add(data.path("sourceSignature").asText());
        }
        json("FAITA historical source — "+period,Map.of("reference",reference,"from",snapshot.from(),"to",snapshot.to(),"referenceSignatures",signatures,"currentSignature",snapshot.sourceSignature()));
        assertThat(signatures).as("Current source is exactly the previously audited dataset").containsExactly(snapshot.sourceSignature());
    }

    @Test(dataProvider="periods")
    @TestCaseId("TC-PLAN-ANL-FAITA-API-001")
    @Description("Read-only primary ammo_agg_v3 + mapping dictionaries, independently reconstructed in Java. "
            + "Compare daily/storage/resource/kind amounts to mapped ammo view; no view is used to compute expected values.")
    public void rawEventsMatchMappedAmmoUsage(String period,LocalDate from,LocalDate to) throws Exception {
        var snapshot=source.capture(from,to); evidence(snapshot,period);
        assertCoverage(snapshot);
        assertLayer(snapshot.primaryMapped(),snapshot.ammoView(),"primary events → mapped ammo view");
    }

    @Test(dataProvider="periods")
    @TestCaseId("TC-PLAN-ANL-FAITA-API-002")
    @Description("Classify raw unit_name aliases with PM priority and direct-child SBS roots from current config. "
            + "Compare each day/storage/resource/group amount against the daily materialization, including OTHER.")
    public void rawEventsMatchDailyGroupMaterialization(String period,LocalDate from,LocalDate to) throws Exception {
        var snapshot=source.capture(from,to); evidence(snapshot,period);
        assertCoverage(snapshot);
        assertLayer(snapshot.primaryDaily(),snapshot.dailyView(),"primary events → PM/SBS/OTHER daily view");
    }

    @Test(dataProvider="periods")
    @TestCaseId("TC-PLAN-ANL-FAITA-API-003")
    @Description("Real GET plan/rows with all categoryIds and fromDate/toDate. Every usage field and per-unit total "
            + "is checked against raw events, independently of analytics views. Re-read source signature after API; no DML/refresh.")
    public void apiRowsAndTotalsMatchRawFaita(String period,LocalDate from,LocalDate to) throws Exception {
        var snapshot=source.capture(from,to); evidence(snapshot,period);assertCoverage(snapshot);
        Map<String,Object> filters=new LinkedHashMap<>();filters.put("fromDate",from.toString());filters.put("toDate",to.toString());
        filters.put("categoryIds",snapshot.resources().values().stream().map(ResourceInfo::categoryId).distinct().toList());
        var actual=PlanAnalyticsRowsSnapshot.load(apiExecutor,filters,2000);
        var after=source.capture(from,to);
        json("FAITA source stability — "+period,Map.of("before",snapshot.sourceSignature(),"after",after.sourceSignature(),"beforeEvents",snapshot.rawEvents(),"afterEvents",after.rawEvents()));
        assertThat(after.sourceSignature()).as("Primary events/mappings/classification remained stable across API requests").isEqualTo(snapshot.sourceSignature());
        Map<Long,Map<String,BigDecimal>> expected=byResource(snapshot);
        Map<String,Map<String,BigDecimal>> totals=new LinkedHashMap<>();
        for(var item:expected.entrySet()) {
            String unit=Objects.toString(snapshot.resources().get(item.getKey()).unit(),"");
            var sum=totals.computeIfAbsent(unit,ignored->new HashMap<>());
            for(String group:List.of("PM","SBS")) sum.merge(group,item.getValue().getOrDefault(group,BigDecimal.ZERO),BigDecimal::add);
        }
        List<String> mismatches=new ArrayList<>();Set<Long> present=new HashSet<>();
        for(var row:actual.rows()) {
            long id=((Number)row.get("resourceId")).longValue();present.add(id);
            var values=expected.getOrDefault(id,Map.of());
            BigDecimal pm=values.getOrDefault("PM",BigDecimal.ZERO),sbs=values.getOrDefault("SBS",BigDecimal.ZERO);
            compare(mismatches,"row "+id+" usedPm",pm,row.get("usedPm"));
            compare(mismatches,"row "+id+" usedSbs",sbs,row.get("usedSbs"));
            compare(mismatches,"row "+id+" used (OTHER excluded)",pm.add(sbs),row.get("used"));
        }
        for(var item:expected.entrySet()) {
            var v=item.getValue();BigDecimal used=v.getOrDefault("PM",BigDecimal.ZERO).add(v.getOrDefault("SBS",BigDecimal.ZERO));
            if(used.signum()!=0&&!present.contains(item.getKey())) mismatches.add("Missing raw-usage resource "+item.getKey()+" expected="+used);
        }
        Set<String> units=new HashSet<>();
        for(var total:actual.totals()) {
            String unit=Objects.toString(total.get("unit"),"");units.add(unit);var v=totals.getOrDefault(unit,Map.of());
            BigDecimal pm=v.getOrDefault("PM",BigDecimal.ZERO),sbs=v.getOrDefault("SBS",BigDecimal.ZERO);
            compare(mismatches,"totals "+unit+" usedPm",pm,total.get("usedPm"));
            compare(mismatches,"totals "+unit+" usedSbs",sbs,total.get("usedSbs"));
            compare(mismatches,"totals "+unit+" used",pm.add(sbs),total.get("used"));
        }
        for(var item:totals.entrySet()) if(item.getValue().values().stream().anyMatch(v->v.signum()!=0)&&!units.contains(item.getKey())) mismatches.add("Missing raw-usage unit "+item.getKey());
        json("FAITA primary vs API — "+period,Map.of("filters",filters,"rows",actual.rows().size(),"units",actual.totals().size(),
                "expectedByResource",expected,"expectedByUnit",totals,"actualUsage",actual.rows().stream().map(row->{
                    Map<String,Object> v=new LinkedHashMap<>();for(String k:List.of("resourceId","unit","used","usedPm","usedSbs"))v.put(k,row.get(k));return v;
                }).toList(),"actualTotals",actual.totals(),"mismatchCount",mismatches.size(),"mismatches",mismatches.stream().limit(50).toList()));
        assertThat(mismatches).as("Every row and per-unit usage total matches independent raw FAITA events").isEmpty();
    }

    private static void assertCoverage(Snapshot s) {
        assertThat(s.readOnly()).isEqualTo("on");assertThat(s.rawEvents()).isPositive();
        // Both periods are mandatory. The last month is included in the three-month sample.
        // A month with no composites still needs the full raw/API/export comparison.
        if (!YearMonth.from(LocalDate.parse(s.from())).equals(YearMonth.from(LocalDate.parse(s.to())))) {
            assertThat(s.compositeEvents()).as("Composite events in the three-month sample").isPositive();
        } else if (s.compositeEvents() == 0) {
            Allure.step("No composite events in this month. Coverage checked in the three-month sample.");
        }
        assertThat(s.nonUnitMultiplierEvents()).as("Real non-unit multipliers").isPositive();
        assertThat(s.kyivShiftedEvents()).as("Real events crossing the UTC/Kyiv date boundary").isPositive();
        var groups=new HashMap<String,BigDecimal>();s.primaryDaily().forEach((k,v)->groups.merge(k.group(),v,BigDecimal::add));
        for(String group:List.of("PM","SBS","OTHER")) assertThat(groups.getOrDefault(group,BigDecimal.ZERO)).as("Nonzero raw coverage for "+group).isPositive();
    }

    private static Map<Long,Map<String,BigDecimal>> byResource(Snapshot s) {
        Map<Long,Map<String,BigDecimal>> result=new TreeMap<>();
        s.primaryDaily().forEach((k,v)->result.computeIfAbsent(k.resourceId(),ignored->new HashMap<>()).merge(k.group(),v,BigDecimal::add));
        return result;
    }

    @Step("Звірити незалежний еталон та матеріалізований шар: {label}")
    private static <K> void assertLayer(Map<K,BigDecimal> expected,Map<K,BigDecimal> actual,String label) throws Exception {
        Set<K> keys=new HashSet<>(expected.keySet());keys.addAll(actual.keySet());List<String> differences=new ArrayList<>();
        for(K key:keys) if(!expected.containsKey(key)||!actual.containsKey(key)||expected.get(key).compareTo(actual.get(key))!=0)
            differences.add(key+" expected="+expected.get(key)+" actual="+actual.get(key));
        json("FAITA layer diff — "+label,Map.of("expectedGroups",expected.size(),"actualGroups",actual.size(),"differenceCount",differences.size(),"differences",differences.stream().limit(50).toList()));
        assertThat(differences).as(label).isEmpty();
    }

    private static void compare(List<String> differences,String label,BigDecimal expected,Object actual) {
        if(!(actual instanceof Number)||expected.compareTo(new BigDecimal(actual.toString()))!=0) differences.add(label+" expected="+expected+" actual="+actual);
    }

    private static void evidence(Snapshot s,String period) throws Exception {
        Map<String,Object> summary=new LinkedHashMap<>();summary.put("period",period);summary.put("from",s.from());summary.put("to",s.to());summary.put("capturedAt",s.capturedAt());summary.put("readOnly",s.readOnly());
        summary.put("sourceSignature",s.sourceSignature());summary.put("rawEvents",s.rawEvents());summary.put("compositeEvents",s.compositeEvents());summary.put("nonUnitMultiplierEvents",s.nonUnitMultiplierEvents());summary.put("kyivShiftedEvents",s.kyivShiftedEvents());summary.put("nullQuantities",s.nullQuantities());summary.put("pmRoots",s.pmRoots());summary.put("sbsRoots",s.sbsRoots());
        summary.put("primaryMappedGroups",s.primaryMapped().size());summary.put("ammoViewGroups",s.ammoView().size());summary.put("primaryDailyGroups",s.primaryDaily().size());summary.put("dailyViewGroups",s.dailyView().size());summary.put("examples",s.examples());
        Map<String,BigDecimal> groups=new TreeMap<>();s.primaryDaily().forEach((k,v)->groups.merge(k.group(),v,BigDecimal::add));summary.put("groupAmounts",groups);
        json("FAITA primary summary — "+period,summary);
    }
    private static void json(String label,Object data) throws Exception {Allure.addAttachment(label,"application/json",JSON.writerWithDefaultPrettyPrinter().writeValueAsString(data));}
}
