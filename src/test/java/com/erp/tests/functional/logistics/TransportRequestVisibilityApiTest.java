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
        assertThat(f.cargo(f.restricted,null,f.marker,0,20)).contains(f.allowedResource.getId(),f.revocableResource.getId()).doesNotContain(f.hiddenResource.getId());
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
        for(var role:List.of(f.full,UserRole.ADMIN)){
            assertThat(f.tree(role)).contains(f.home.getId(),f.visible.getId(),f.hidden.getId(),f.external.getId());
            assertThat(f.flat(role,f.marker)).contains(f.home.getId(),f.visible.getId(),f.hidden.getId(),f.external.getId());
            assertThat(f.cargo(role,f.fullHome.getId(),f.marker,0,20)).contains(f.allowedResource.getId(),f.revocableResource.getId(),f.hiddenResource.getId());
        }
    }
}
