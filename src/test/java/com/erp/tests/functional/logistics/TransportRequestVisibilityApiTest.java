package com.erp.tests.functional.logistics;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.TransportRequestVisibilityFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Логістика") @Feature("Видимість селекторів заявок на транспорт")
public class TransportRequestVisibilityApiTest extends BaseFunctionalTest {
    private TransportRequestVisibilityFixture f;
    @Override protected boolean shouldInitializeDatabase(){return false;}
    @BeforeClass(alwaysRun=true) public void arrangeVisibility(){f=new TransportRequestVisibilityFixture(testContext,apiExecutor);f.prepare(getPlaywrightSessionProvider());}
    @AfterClass(alwaysRun=true) public void cleanupVisibility(){if(f!=null)f.cleanup();}

    @Test @TestCaseId("TC-TR-VIS-API-001")
    @Description("GET logistics/locations/tree as isolated REGIONS owner: own/region location included, outside location/external excluded. Known defect: global tree ignores regions; assert agreed AC-19.")
    public void locationTreeHonorsRegions(){
        assertThat(f.tree(f.restricted)).contains(f.home.getId(),f.visible.getId()).doesNotContain(f.hidden.getId(),f.external.getId());
    }
    @Test @TestCaseId("TC-TR-VIS-API-002")
    @Description("Real location search q+size: positive visible name, run marker and exact hidden name; name search must never bypass region scope. Known global-query defect.")
    public void locationSearchHonorsRegions(){
        var softly=new SoftAssertions();
        softly.assertThat(f.flat(f.restricted,f.marker)).contains(f.home.getId(),f.visible.getId()).doesNotContain(f.hidden.getId(),f.external.getId());
        softly.assertThat(f.flat(f.restricted,f.visible.getName())).contains(f.visible.getId());
        softly.assertThat(f.flat(f.restricted,f.hidden.getName())).isEmpty();softly.assertAll();
    }
    @Test @TestCaseId("TC-TR-VIS-API-003")
    @Description("GET cargo-options with actual departure storageId, q,page,size; visible stock resource and resource-region dictionary item included, hidden excluded. Replay size=1 across full owned marker pagination, exact hidden q too; no weakened assertion for global dictionary defect.")
    public void cargoSearchAndPaginationHonorResourceRegions(){
        var softly=new SoftAssertions();
        softly.assertThat(f.cargo(f.restricted,f.home.getId(),f.marker,0,20))
                .contains(f.allowedResource.getId(),f.revocableResource.getId()).doesNotContain(f.hiddenResource.getId());
        var pages=new ArrayList<Long>();
        for(int p=0;p<5;p++){var ids=f.cargo(f.restricted,f.home.getId(),f.marker,p,1);pages.addAll(ids);if(ids.isEmpty())break;}
        softly.assertThat(pages).contains(f.allowedResource.getId(),f.revocableResource.getId()).doesNotContain(f.hiddenResource.getId()).doesNotHaveDuplicates();
        softly.assertThat(f.cargo(f.restricted,f.home.getId(),f.hiddenResource.getName(),0,20)).isEmpty();softly.assertAll();
    }
    @Test @TestCaseId("TC-TR-VIS-API-004")
    @Description("Client opens Що веземо before departure selection: cargo-options omits storageId; the single-location actor still cannot see resources outside their resource regions.")
    public void cargoWithoutDepartureHonorsActorScope(){
        var response=f.query(LOGISTICS_CARGO_OPTIONS,f.restricted,Map.of("q",f.marker,"size",20));
        assertThat(response.statusCode()).isEqualTo(200);
        var softly=new SoftAssertions();
        softly.assertThat(response.jsonPath().getList("resourceId",Long.class)).contains(f.allowedResource.getId(),f.revocableResource.getId()).doesNotContain(f.hiddenResource.getId());
        var rows=response.jsonPath().getList("",Map.class);
        var allowed=rows.stream().filter(row->((Number)row.get("resourceId")).longValue()==f.allowedResource.getId()).findFirst().orElseThrow();
        softly.assertThat(allowed.get("stockAmount")).as("Before departure, current home stock is 9").isNotNull();
        if(allowed.get("stockAmount") instanceof Number n)softly.assertThat(n.doubleValue()).isEqualTo(9.0);
        softly.assertAll();
    }
    @Test @TestCaseId("TC-TR-VIS-API-005")
    @Description("Forge storageId=owned outside location in GET cargo-options, where ADMIN seeded hidden resource stock=7. Scoped API must deny 400/403 or return no outside data; global create permission must not disclose the stock.")
    public void hiddenLocationStockCannotBeReadThroughCargoOptions(){
        var r=f.query(LOGISTICS_CARGO_OPTIONS,f.restricted,Map.of("storageId",f.hidden.getId(),"q",f.hiddenResource.getName(),"size",20));
        assertThat(r.statusCode()).as(r.asString()).isIn(200,400,403);
        if(r.statusCode()==200)assertThat(r.jsonPath().getList("resourceId",Long.class)).doesNotContain(f.hiddenResource.getId());
    }
    @Test @TestCaseId("TC-TR-VIS-API-006")
    @Description("Arrange resource visible via RESOURCES region, save exact q/storageId/page request, remove only this resource from region, replay same GET. Revoked resource disappears; allowed sibling remains and hidden resource remains absent. Restore owned region in finally.")
    public void revokedResourceDisappearsOnRepeatedSearch(){
        var query=f.revocableResource.getName();
        assertThat(f.cargo(f.restricted,f.home.getId(),query,0,20)).contains(f.revocableResource.getId());
        f.revokeResource(true);
        try {
            assertThat(f.resources.autocompleteForStorage(f.restricted,f.home.getId(),query,false)).isEmpty();
            var softly=new SoftAssertions();
            softly.assertThat(f.cargo(f.restricted,f.home.getId(),query,0,20)).isEmpty();
            softly.assertThat(f.cargo(f.restricted,f.home.getId(),f.marker,0,20)).contains(f.allowedResource.getId()).doesNotContain(f.revocableResource.getId(),f.hiddenResource.getId());
            softly.assertAll();
        } finally {f.revokeResource(false);}
    }
    @Test @TestCaseId("TC-TR-VIS-API-007")
    @Description("Read-only selector isolation: snapshot own request IDs and all owned/control stock; replay tree, location search and cargo-options queries; exact request set and stock quantities remain unchanged. Visibility assertions are covered independently, so a leak does not prevent checking isolation.")
    public void selectorReadsDoNotChangeRequestsOrInventory(){
        var stock=f.stock();var before=f.mine();
        for(int i=0;i<2;i++){f.tree(f.restricted);f.flat(f.restricted,f.marker);f.cargo(f.restricted,f.home.getId(),f.marker,0,20);}
        assertThat(f.mine()).containsExactlyInAnyOrderElementsOf(before);assertThat(f.stock()).isEqualTo(stock);
    }
    @Test @TestCaseId("TC-TR-VIS-API-008")
    @Description("Adjacent regression: FULL_ACCESS owner and ADMIN retain all eligible owned locations/resources in tree,flat and departure cargo searches. Resources and location IDs are dynamically created; no configured owner dependencies.")
    public void fullAccessAndAdminRetainEligibleOptions(){
        var softly=new SoftAssertions();
        for(var role:List.of(f.full,UserRole.ADMIN)){
            var ordinary=f.storages.getNamesInStorageContext(role,f.fullHome.getId(),true).stream().map(com.erp.models.response.StorageResponse::getId).toList();
            softly.assertThat(ordinary).as("Canonical FULL_ACCESS location selector %s",role).contains(f.home.getId(),f.visible.getId(),f.hidden.getId(),f.external.getId());
            softly.assertThat(f.tree(role)).as("Logistics tree %s",role).contains(f.home.getId(),f.visible.getId(),f.hidden.getId(),f.external.getId());
            softly.assertThat(f.flat(role,f.marker)).contains(f.home.getId(),f.visible.getId(),f.hidden.getId(),f.external.getId());
            softly.assertThat(f.cargo(role,f.fullHome.getId(),f.marker,0,20)).contains(f.allowedResource.getId(),f.revocableResource.getId(),f.hiddenResource.getId());
        }
        softly.assertAll();
    }
    @Test @TestCaseId("TC-TR-VIS-API-009")
    @Description("Кастомні назви збігаються з прихованими локаціями/ресурсом; dictionary/custom/mixed POST як клієнт; repeated GET зберігає тексти без IDs та атрибутів; каталог, залишки й переміщення незмінні.")
    public void customHiddenNamesAndMixedRequestsPersistWithoutBinding(){
        var effects=f.effects();
        for(var flags:List.of(new boolean[]{false,false,false},new boolean[]{true,true,true},new boolean[]{true,false,false},new boolean[]{false,true,true})){
            var saved=f.submit(f.body(flags[0],flags[1],flags[2]));
            assertThat(f.read(((Number)saved.get("id")).longValue())).isEqualTo(saved);
            if(flags[0])assertThat(((Number)saved.get("fromStorageId")).longValue()).isEqualTo(f.home.getId());else assertThat(saved.get("fromStorageId")).isNull();
            if(flags[1])assertThat(((Number)saved.get("toStorageId")).longValue()).isEqualTo(f.visible.getId());else assertThat(saved.get("toStorageId")).isNull();
            var cargo=((List<Map<String,Object>>)saved.get("cargo")).getFirst();
            if(flags[2])assertThat(((Number)cargo.get("resourceId")).longValue()).isEqualTo(f.allowedResource.getId());
            else {assertThat(cargo.get("resourceId")).isNull();assertThat(cargo.get("name")).isEqualTo(f.hiddenResource.getName());}
            if(!flags[0])assertThat((Map<String,Object>)saved.get("from")).containsEntry("name",f.hidden.getName()).containsEntry("address",f.marker+" typed from").containsEntry("addressId",null);
            if(!flags[1])assertThat((Map<String,Object>)saved.get("to")).containsEntry("name",f.external.getName()).containsEntry("address",f.marker+" typed to").containsEntry("addressId",null);
        }
        assertThat(f.effects()).isEqualTo(effects);
    }
    @Test @TestCaseId("TC-TR-VIS-API-010")
    @Description("Текстові поля не скасовують required route/date/time/cargo і характеристики ваги/довжини; кожен відхилений POST не додає заявку. Неочікувано прийняті IDs tracked для cleanup.")
    public void customPayloadRetainsValidation(){
        var softly=new SoftAssertions();
        for(var field:List.of("from","to","loadingDate","loadingTime","cargo")){
            var before=f.mine();var body=f.body(false,false,false);body.remove(field);var response=f.call(LOGISTICS_CREATE,f.restricted,body);
            if(response.statusCode()==200)f.requestIds.add(response.jsonPath().getLong("id"));
            softly.assertThat(response.statusCode()).as("missing %s",field).isEqualTo(400);
            if(response.statusCode()==400)softly.assertThat(f.mine()).containsExactlyInAnyOrderElementsOf(before);
        }
        for(var cargo:List.of(Map.of("type","OTHER","name",f.marker,"weightKg",-1),Map.of("type","LONG","name",f.marker,"weightKg",5))){
            var body=f.body(false,false,false);body.put("cargo",List.of(cargo));var response=f.call(LOGISTICS_CREATE,f.restricted,body);
            if(response.statusCode()==200)f.requestIds.add(response.jsonPath().getLong("id"));softly.assertThat(response.statusCode()).as(cargo.toString()).isEqualTo(400);
        }
        softly.assertAll();
    }
    @Test @TestCaseId("TC-TR-VIS-API-011")
    @Description("Збережені GET tree/search повторюються після видалення location із власного регіону; прихована зникає, але точний кастомний текст зберігається без ID; restore у finally.")
    public void revokedLocationDisappearsButCustomTextStillSaves(){
        assertThat(f.flat(f.restricted,f.visible.getName())).contains(f.visible.getId());f.revokeLocation(true);
        try {
            var softly=new SoftAssertions();softly.assertThat(f.tree(f.restricted)).doesNotContain(f.visible.getId());
            softly.assertThat(f.flat(f.restricted,f.visible.getName())).isEmpty();
            var body=f.body(true,false,false);body.put("to",Map.of("name",f.visible.getName(),"address",f.marker+" private"));
            var saved=f.submit(body);softly.assertThat(saved.get("toStorageId")).isNull();
            softly.assertThat((Map<String,Object>)saved.get("to")).containsEntry("name",f.visible.getName());softly.assertAll();
        } finally {f.revokeLocation(false);}
    }
    @Test @TestCaseId("TC-TR-VIS-API-012")
    @Description("Keyset location q/after/size=1 проходить всю власну вибірку: тільки доступні IDs; пошук дозволеного alias працює, прихований alias і адреса не розкриваються.")
    public void locationPaginationAndAliasesHonorRegions(){
        var pages=new ArrayList<Long>();String after="";
        for(int p=0;p<10;p++){
            var response=f.query(LOGISTICS_LOCATIONS,f.restricted,Map.of("q",f.marker,"size",1,"after",after));assertThat(response.statusCode()).isEqualTo(200);
            var rows=response.jsonPath().getList("",Map.class);if(rows.isEmpty())break;var row=rows.getFirst();pages.add(((Number)row.get("id")).longValue());after=row.get("name").toString();
        }
        var softly=new SoftAssertions();softly.assertThat(pages).contains(f.home.getId(),f.visible.getId()).doesNotContain(f.hidden.getId(),f.external.getId()).doesNotHaveDuplicates();
        softly.assertThat(f.flat(f.restricted,f.visible.getAlias())).contains(f.visible.getId());
        softly.assertThat(f.flat(f.restricted,f.hidden.getAlias())).isEmpty();
        f.prepareAlias();
        var tree=f.call(LOGISTICS_LOCATION_TREE,f.restricted,null);assertThat(tree.statusCode()).isEqualTo(200);
        softly.assertThat(tree.asString()).contains(f.visible.getAlias(),f.aliasRegion.getName()).doesNotContain(f.aliasAnchor.getName(),f.aliasInside.getName());
        softly.assertThat(f.flat(f.restricted,f.aliasRegion.getName())).contains(f.aliasAnchor.getId());softly.assertAll();
    }
}
