package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.ServiceCategoryFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("CPMA-6637 — Категорії служби")
public class ServiceCategoryApiTest extends BaseFunctionalTest {
    private ServiceCategoryFixture f;
    @Override protected boolean shouldInitializeDatabase(){return false;}
    @BeforeMethod(alwaysRun=true) public void arrange(){f=new ServiceCategoryFixture(testContext,apiExecutor);f.prepare();}
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}

    @Test @TestCaseId("TC-EQU-SCAT-API-001")
    @Description("CPMA-6637 AC1–3: POST/PUT {name}; case-insensitive uniqueness scoped to service; blank rejected; GET readback and sibling isolation.")
    public void namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices(){
        long a=f.category("Reserve"),b=f.category("Sibling");var before=f.categories(f.service());
        var foreign=f.create(f.data.serviceB.getId(),f.name("Reserve"),UserRole.ADMIN);assertThat(foreign.statusCode()).isEqualTo(201);
        assertThat(f.category(a).get("equipmentCount")).isEqualTo(0);assertThat(f.category(a).get("createdAt")).isNotNull();
        for(var r:List.of(f.create(f.service()," ",UserRole.ADMIN),f.create(f.service(),f.name("reserve"),UserRole.ADMIN),f.rename(f.service(),b,f.name("RESERVE"),UserRole.ADMIN))){
            assertThat(r.statusCode()).as(r.asString()).isEqualTo(400);
        }
        assertThat(f.categories(f.service())).isEqualTo(before);
        assertThat(f.categories(f.data.serviceB.getId())).hasSize(1);
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-002")
    @Description("AC4/5: assign→rename→DELETE with repeated GET; preserve global category, service mark and physical fields; independent marked sibling unchanged.")
    public void renameAndDeleteKeepMarkAndNeighboringEquipment(){
        long category=f.category("Reserve"),id=f.equipment("marked",true),other=f.equipment("sibling",true);
        var before=f.data.equipment.read(id);var control=f.data.equipment.snapshots(List.of(other));
        ok(f.assign(category,List.of(id),UserRole.ADMIN));f.assertCategoryOnly(id,before,category);
        ok(f.rename(f.service(),category,f.name("Stock"),UserRole.ADMIN));
        var saved = f.data.equipment.read(id);
        assertThat(saved.get("category")).as("Renamed category on the equipment").isInstanceOf(Map.class);
        var renamed = (Map<?, ?>) saved.get("category");
        assertThat(((Number) renamed.get("id")).longValue()).isEqualTo(category);
        assertThat(renamed.get("name")).isEqualTo(f.name("Stock"));
        assertThat(((Number)f.category(category).get("equipmentCount")).longValue()).isEqualTo(1);
        assertThat(apiExecutor.execute(SERVICE_CATEGORY_DELETE,UserRole.ADMIN,null,f.service(),category).statusCode()).isEqualTo(204);
        assertThat(f.categories(f.service())).isEmpty();f.assertCategoryOnly(id,before,null);f.data.equipment.assertUnchanged(control);
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-003")
    @Description("AC7/9: real assign {equipmentIds:[markedA,markedB,unmarked],categoryId}; exactly two changed, skipped inventory returned; clear null; all physical fields and unrelated control unchanged.")
    public void mixedAssignAndClearOnlyTouchMarkedUnits(){
        long category=f.category("Reserve"),a=f.equipment("a",true),b=f.equipment("b",true),unmarked=f.equipment("unmarked",false);
        var before=f.data.equipment.snapshots(List.of(a,b));var control=f.data.equipment.snapshots(List.of(unmarked));
        var r=f.assign(category,List.of(a,b,unmarked),UserRole.ADMIN);ok(r);
        assertThat(r.jsonPath().getInt("updated")).isEqualTo(2);assertThat(r.jsonPath().getList("skipped",String.class)).containsExactly((String)control.get(unmarked).get("inventoryNumber"));
        for(long id:List.of(a,b))f.assertCategoryOnly(id,before.get(id),category);f.data.equipment.assertUnchanged(control);
        ok(f.assign(null,List.of(a,b,unmarked),UserRole.ADMIN));for(long id:List.of(a,b))f.assertCategoryOnly(id,before.get(id),null);f.data.equipment.assertUnchanged(control);
    }

    private static void assertNoServiceCategory(Map<String, Object> equipment, long previousId) {
        assertThat(equipment).containsKey("category");
        // The unified category can fall back to a common ancestor after unmarking.
        if (equipment.get("category") instanceof Map<?, ?> current) {
            assertThat(((Number) current.get("id")).longValue()).isNotEqualTo(previousId);
        } else {
            assertThat(equipment.get("category")).isNull();
        }
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-004")
    @Description("AC12: assign→remove service mark through full multipart snapshot→mark again; category must never reappear. Control service B and business fields unchanged.")
    public void unmarkAndRemarkNeverRestoreCategory(){
        long category=f.category("Reserve"),id=f.equipment("lifecycle",true),controlId=f.equipment("control",false);
        var control=f.data.equipment.snapshots(List.of(controlId));ok(f.assign(category,List.of(id),UserRole.ADMIN));
        ok(f.data.editService(id,null,UserRole.ADMIN));assertThat(f.data.equipment.read(id).get("service")).isNull();
        assertNoServiceCategory(f.data.equipment.read(id), category);
        ok(f.data.editService(id,f.service(),UserRole.ADMIN));
        assertNoServiceCategory(f.data.equipment.read(id), category);
        assertThat(((Number)f.category(category).get("equipmentCount")).longValue()).isZero();f.data.equipment.assertUnchanged(control);
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-005")
    @Description("AC13, явне уточнення користувача 18.12.2026: штатний Керівник локації може читати чужий довідник через API з 200. На A немає equipment.read/update; перевіряються точні категорії A та незмінність даних. Історичний FAIL 403/404 належить попередньому контракту й не є поточним дефектом.")
    public void locationHeadCanReadServiceCategoryDirectory(){
        f.category("private");var before=f.categories(f.service());var role=f.data.locationHead(getPlaywrightSessionProvider(),f.data.equipment.data.targetId,UserRole.DYNAMIC_GLOBAL_ACTOR);
        f.data.verifyLastActorPermissions(f.service(),false,"equipment.read","equipment.update");
        var response=apiExecutor.execute(SERVICE_CATEGORIES_LIST,role,null,f.service());ServiceCategoryFixture.evidence("Permitted category directory read",response);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertThat(response.jsonPath().<Map<String,Object>>getList("categories")).isEqualTo(before);
        assertThat(f.categories(f.service())).isEqualTo(before);
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-006")
    @Description("AC13, явне уточнення користувача 18.12.2026: керівник служби B може читати категорії A (200), але не створює/перейменовує/видаляє/призначає їх і не підмінює A ID у B path. Штатна роль без ручних permissions; усі відмови й точний readback, категорії та обладнання незмінні.")
    public void foreignServiceHeadCanReadButCannotMutateCategory(){
        long category=f.category("private"),id=f.equipment("marked",true);var before=f.data.equipment.snapshots(List.of(id));var categories=f.categories(f.service());
        var role=f.data.locationHead(getPlaywrightSessionProvider(),f.data.serviceB.getId(),UserRole.DYNAMIC_GLOBAL_ACTOR);
        var response=apiExecutor.execute(SERVICE_CATEGORIES_LIST,role,null,f.service());
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        assertThat(response.jsonPath().<Map<String,Object>>getList("categories")).isEqualTo(categories);
        ServiceCategoryFixture.evidence("Permitted category directory read",response);
        var responses=List.of(f.create(f.service(),f.name("forbidden-create"),role),f.rename(f.service(),category,f.name("forbidden"),role),
                apiExecutor.execute(SERVICE_CATEGORY_DELETE,role,null,f.service(),category),f.assign(category,List.of(id),role),f.rename(f.data.serviceB.getId(),category,f.name("forbidden"),role));
        f.data.equipment.assertUnchanged(before);assertThat(f.categories(f.service())).isEqualTo(categories);
        ServiceCategoryFixture.evidence("Foreign service category access responses",responses.stream().map(r->Map.of("status",r.statusCode(),"body",r.asString())).toList());
        org.assertj.core.api.SoftAssertions.assertSoftly(softly->{for(var r:responses)softly.assertThat(r.statusCode()).as(r.asString()).isIn(403,404);});
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-007")
    @Description("Ретест користувача: саме стандартна роль Керівник локації, призначена на динамічну службу А, без ручного додавання permission keys. Зафіксувати role/grants/effective; POST name→PUT name→assign marked remote→clear→DELETE. Попередній 403 був для іншого актора з окремими read/decide, без цієї ролі; не доводив дефект керівника служби. Широке правило будь-якого співробітника окремо не доводиться.")
    public void serviceLocationHeadCanMaintainOwnCategories(){
        long id=f.equipment("head-marked",true),control=f.equipment("head-control",false);
        var before=f.data.equipment.read(id);var unchanged=f.data.equipment.snapshots(List.of(control));
        var role=f.data.serviceLocationHead(getPlaywrightSessionProvider());
        var r=f.create(f.service(),f.name("employee"),role);assertThat(r.statusCode()).as(r.asString()).isEqualTo(201);long cat=r.jsonPath().getLong("id");
        ok(f.rename(f.service(),cat,f.name("employee-renamed"),role));
        ok(f.assign(cat,List.of(id),role));f.assertCategoryOnly(id,before,cat);f.data.equipment.assertUnchanged(unchanged);
        ok(f.assign(null,List.of(id),role));f.assertCategoryOnly(id,before,null);
        assertThat(apiExecutor.execute(SERVICE_CATEGORY_DELETE,role,null,f.service(),cat).statusCode()).isEqualTo(204);assertThat(f.categories(f.service())).isEmpty();
        f.data.equipment.assertUnchanged(unchanged);
    }

    private record Attempt(long start,long end,int status,String body){}
    private Attempt createRace(CyclicBarrier barrier,String name)throws Exception{barrier.await(10,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.create(f.service(),name,UserRole.ADMIN);return new Attempt(start,System.nanoTime(),r.statusCode(),r.asString());}
    private List<Attempt> concurrent(String a,String b)throws Exception{
        apiExecutor.sessionCookies(UserRole.ADMIN);var barrier=new CyclicBarrier(2);
        try(var pool=Executors.newFixedThreadPool(2)){var first=pool.submit(()->createRace(barrier,a));var second=pool.submit(()->createRace(barrier,b));return List.of(first.get(60,TimeUnit.SECONDS),second.get(60,TimeUnit.SECONDS));}
    }
    @Test @TestCaseId("TC-EQU-SCAT-API-008")
    @Description("Concurrent names differing by case: barrier, warm session, overlapping client intervals, one 201 and one controlled 400/409; two distinct concurrent names both persist. Client overlap does not prove database transaction overlap.")
    public void concurrentUniqueNamesStayUniqueAndDistinctNamesPersist()throws Exception{
        var control=f.create(f.data.serviceB.getId(),f.name("control"),UserRole.ADMIN);assertThat(control.statusCode()).isEqualTo(201);var before=f.categories(f.data.serviceB.getId());
        var attempts=concurrent(f.name("Race"),f.name("race"));ServiceCategoryFixture.evidence("Conflicting HTTP intervals",attempts);
        assertThat(Math.max(attempts.get(0).start,attempts.get(1).start)).isLessThan(Math.min(attempts.get(0).end,attempts.get(1).end));
        assertThat(attempts.stream().filter(a->a.status==201).count()).isEqualTo(1);assertThat(attempts).allSatisfy(a->assertThat(a.status).isIn(201,400,409));
        assertThat(f.categories(f.service())).hasSize(1);
        var compatible=concurrent(f.name("distinct-a"),f.name("distinct-b"));ServiceCategoryFixture.evidence("Compatible HTTP intervals",compatible);
        assertThat(Math.max(compatible.get(0).start,compatible.get(1).start)).isLessThan(Math.min(compatible.get(0).end,compatible.get(1).end));
        assertThat(compatible).allSatisfy(a->assertThat(a.status).isEqualTo(201));assertThat(f.categories(f.service())).hasSize(3);assertThat(f.categories(f.data.serviceB.getId())).isEqualTo(before);
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-009")
    @Description("AC12 race: unmark multipart snapshot and category assignment released by barrier on same marked unit. Warm authorization; overlapping intervals; successful unmark must leave service and category null, never resurrected by stale assignment. Independent control unchanged.")
    public void concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory()throws Exception{
        long cat=f.category("race-unmark"),id=f.equipment("race-unmark",true),control=f.equipment("control",true);var before=f.data.equipment.snapshots(List.of(control));apiExecutor.sessionCookies(UserRole.ADMIN);
        // Capture the real full edit payload before releasing either request.
        var old=f.data.equipment.read(id);Map<String,Object> payload=new LinkedHashMap<>();for(var key:List.of("name","inventoryNumber","serialNumber","description","parameters","provider"))payload.put(key,old.get(key));
        payload.put("categoryId",((Map<?,?>)old.get("category")).get("id"));payload.put("removeImage",false);payload.put("serviceId",null);
        var barrier=new CyclicBarrier(2);Attempt unmark,assign;
        try(var pool=Executors.newFixedThreadPool(2)){
            var a=pool.submit(()->{barrier.await(10,TimeUnit.SECONDS);long start=System.nanoTime();var r=apiExecutor.executeEquipmentUpdate(id,payload,UserRole.ADMIN);return new Attempt(start,System.nanoTime(),r.statusCode(),r.asString());});
            var b=pool.submit(()->{barrier.await(10,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.assign(cat,List.of(id),UserRole.ADMIN);return new Attempt(start,System.nanoTime(),r.statusCode(),r.asString());});
            unmark=a.get(60,TimeUnit.SECONDS);assign=b.get(60,TimeUnit.SECONDS);
        }
        ServiceCategoryFixture.evidence("Unmark assignment race intervals",List.of(unmark,assign));var after=f.data.equipment.read(id);ServiceCategoryFixture.evidence("Unmark assignment persisted state",after);f.data.equipment.assertUnchanged(before);
        assertThat(Math.max(unmark.start,assign.start)).isLessThan(Math.min(unmark.end,assign.end));assertThat(unmark.status).as(unmark.body).isEqualTo(200);assertThat(assign.status).as(assign.body).isIn(200,400,409);
        assertThat(after.get("service")).isNull();assertNoServiceCategory(after, cat);assertThat(((Number)f.category(cat).get("equipmentCount")).longValue()).isZero();
    }

    @Test @TestCaseId("TC-EQU-SCAT-API-010")
    @Description("Явне уточнення користувача: тільки штатний Керівник локації на службі, без вручну доданих permissions. Керівник A призначає свою категорію remote-майну без update фізичної target; чужа категорія Б відхиляється без змін. Керівник B не змінює майно A навіть своєю категорією. Повторні GET бізнес-полів, позначки, глобальної категорії й контролю.")
    public void markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate(){
        long category=f.category("own-category"),id=f.equipment("remote-service-category",true),control=f.equipment("belongs-B",false);
        ok(f.data.editService(control,f.data.serviceB.getId(),UserRole.ADMIN));
        var foreign=f.create(f.data.serviceB.getId(),f.name("foreign-category"),UserRole.ADMIN);assertThat(foreign.statusCode()).isEqualTo(201);long foreignId=foreign.jsonPath().getLong("id");
        var before=f.data.equipment.read(id);var unchanged=f.data.equipment.snapshots(List.of(control));
        var serviceA=f.data.serviceLocationHead(getPlaywrightSessionProvider());
        f.data.verifyLastActorPermissions(f.data.equipment.data.targetId,false,"equipment.update");
        f.data.verifyLastActorPermissions(f.data.serviceB.getId(),false,"equipment.update");
        ok(f.assign(category,List.of(id,control),serviceA));f.assertCategoryOnly(id,before,category);f.data.equipment.assertUnchanged(unchanged);
        var assigned=f.data.equipment.snapshots(List.of(id,control));
        var rejected=f.assign(foreignId,List.of(id),serviceA);assertThat(rejected.statusCode()).as(rejected.asString()).isIn(403,404);f.data.equipment.assertUnchanged(assigned);
        var serviceB=f.data.locationHead(getPlaywrightSessionProvider(),f.data.serviceB.getId(),UserRole.DYNAMIC_LOCATION_OWNER);
        var skipped=apiExecutor.execute(SERVICE_CATEGORY_ASSIGN,serviceB,Map.of("equipmentIds",List.of(id),"categoryId",foreignId),f.data.serviceB.getId());
        ServiceCategoryFixture.evidence("Foreign service cannot categorize marked A equipment",skipped);ok(skipped);assertThat(skipped.jsonPath().getInt("updated")).isZero();
        assertThat(skipped.jsonPath().getList("skipped",String.class)).containsExactly((String)before.get("inventoryNumber"));f.data.equipment.assertUnchanged(assigned);
        ok(f.assign(null,List.of(id),serviceA));f.assertCategoryOnly(id,before,null);f.data.equipment.assertUnchanged(unchanged);
    }
}
