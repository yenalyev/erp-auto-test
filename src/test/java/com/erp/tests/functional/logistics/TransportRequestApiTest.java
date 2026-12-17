package com.erp.tests.functional.logistics;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.fixtures.TransportRequestFixture;
import com.erp.models.request.ResourcePropertyRequest;
import com.erp.models.request.ResourceRequest;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.TransportRequestFixture.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Логістика") @Feature("Заявки на транспорт між локаціями")
public class TransportRequestApiTest extends BaseFunctionalTest {
    private TransportRequestFixture f;
    @Override protected boolean shouldInitializeDatabase(){return false;}
    @BeforeClass(alwaysRun=true) public void arrangeTransport(){f=new TransportRequestFixture(testContext,apiExecutor);f.recover(System.getProperty("transport.recovery.manifest"));f.prepare();}
    @AfterClass(alwaysRun=true) public void cleanupTransport(){if(f!=null)f.cleanup();}
    private static Map<String,Object> map(Object value){return (Map<String,Object>)value;}
    private static List<Map<String,Object>> list(Object value){return (List<Map<String,Object>>)value;}
    private static double number(Object value){return ((Number)value).doubleValue();}

    @Test @TestCaseId("TC-TR-API-001")
    @Description("Клієнтський POST from/to,loadingDate,loadingTime,cargo[type,resourceId,pallets[count,palletSizeId,piecesPerPallet,weightManual]],comment. 600×500г=300кг/палета. GET snapshot; усі scoped inventory та журнали до/після незмінні.")
    public void calculatedWeightPersistsWithoutInventoryEffects(){
        var before=f.stockSnapshot();var saved=f.create();var cargo=list(saved.get("cargo")).getFirst();
        var row=list(cargo.get("pallets")).getFirst();
        assertThat(number(row.get("unitWeightKg"))).isEqualTo(.5);
        assertThat(number(row.get("palletWeightKg"))).isEqualTo(300);
        assertThat(row.get("weightManual")).isEqualTo(false);
        assertThat(number(map(saved.get("totals")).get("weightKg"))).isEqualTo(600);
        assertThat(number(map(saved.get("totals")).get("pallets"))).isEqualTo(2);
        assertThat(saved.get("status")).isEqualTo("NEW");assertThat(saved.get("number").toString()).matches("ТР-\\d{4,}");
        assertThat(cargo.get("name")).isEqualTo(f.resource.getName());
        assertThat(f.stockSnapshot()).isEqualTo(before);
    }

    @Test @TestCaseId("TC-TR-API-002")
    @Description("POST без кожного обов'язкового поля, з порожнім вантажем і негативними характеристиками. Контракт вимагає loadingDate/time; не погоджувати пропуск із реалізацією. Перевірити відсутність phantom через my list.")
    public void requiredFieldsAndInvalidCargoAreRejected(){
        var failures=new ArrayList<String>();
        for(String field:List.of("from","to","loadingDate","loadingTime","cargo")){
            var before=f.query(LOGISTICS_MY,UserRole.ADMIN,Map.of("size",500));ok(before);
            var body=f.body();body.remove(field);
            var r=f.call(LOGISTICS_CREATE,UserRole.ADMIN,body);
            if(r.statusCode()==200)f.requestIds.add(r.jsonPath().getLong("id"));
            if(r.statusCode()!=400)failures.add(field+" -> HTTP "+r.statusCode());
            if(r.statusCode()==400){var after=f.query(LOGISTICS_MY,UserRole.ADMIN,Map.of("size",500));ok(after);assertThat((Object)after.jsonPath().get()).isEqualTo((Object)before.jsonPath().get());}
        }
        for(var cargo:List.of(List.of(),List.of(Map.of("type","OTHER","name",f.marker,"weightKg",-1)),
                List.of(Map.of("type","LONG","name",f.marker,"weightKg",10)),List.of(Map.of("type","BULK","name",f.marker,"weightKg",10)))){
            var body=f.body();body.put("cargo",cargo);var r=f.call(LOGISTICS_CREATE,UserRole.ADMIN,body);
            if(r.statusCode()==200)f.requestIds.add(r.jsonPath().getLong("id"));
            if(r.statusCode()!=400)failures.add(cargo+" -> HTTP "+r.statusCode());
        }
        assertThat(failures).as("Required fields and invalid cargo").isEmpty();
    }

    @Test @TestCaseId("TC-TR-API-003")
    @Description("Ручні 250кг з weightManual=true, зміна pieces 600→800 з GET version. Вага незмінна. Replay weightManual=false повертає 400кг. Контрольний request незмінний.")
    public void manualWeightSurvivesPiecesChangeAndResetRecalculates(){
        var control=f.create();var body=f.body();body.put("cargo",List.of(f.pallet(true,600,250)));
        var saved=f.create(body,UserRole.ADMIN);body.put("version",saved.get("version"));body.put("cargo",List.of(f.pallet(true,800,250)));
        ok(f.call(LOGISTICS_UPDATE,UserRole.ADMIN,body,id(saved)));saved=f.read(id(saved));
        var row=list(list(saved.get("cargo")).getFirst().get("pallets")).getFirst();
        assertThat(number(row.get("palletWeightKg"))).isEqualTo(250);assertThat(row.get("weightManual")).isEqualTo(true);
        body.put("version",saved.get("version"));body.put("cargo",List.of(f.pallet(false,800,250)));
        ok(f.call(LOGISTICS_UPDATE,UserRole.ADMIN,body,id(saved)));row=list(list(f.read(id(saved)).get("cargo")).getFirst().get("pallets")).getFirst();
        assertThat(number(row.get("palletWeightKg"))).isEqualTo(400);assertThat(row.get("weightManual")).isEqualTo(false);
        assertThat(f.read(id(control))).isEqualTo(control);
    }

    @Test @TestCaseId("TC-TR-API-004")
    @Description("Текстові місця/адреси, вантаж усіх типів; optional dimensions. GET точних сум ваги, палет, об'єму, найбільшої довжини. Довгомір із lengthCm у dims відхиляється.")
    public void typedPlacesMixedCargoAndDimensionsPersist(){
        var body=f.body();body.put("from",Map.of("name",f.marker+" typed A","address","Адреса А"));body.put("to",Map.of("name",f.marker+" typed B","address","Адреса Б"));
        var dims=Map.of("widthCm",20,"heightCm",30);
        body.put("cargo",List.of(Map.of("type","OTHER","name",f.marker,"weightKg",15.5,"dims",Map.of("lengthCm",10,"widthCm",20,"heightCm",30)),
                Map.of("type","LONG","name","Труби","weightKg",100,"lengthM",6,"dims",dims),
                Map.of("type","BULK","name","Пісок","weightKg",200,"volumeM3",2),f.pallet(false,600,0)));
        var saved=f.create(body,UserRole.ADMIN);assertThat(map(saved.get("from")).get("address")).isEqualTo("Адреса А");assertThat(saved.get("fromStorageId")).isNull();
        var totals=map(saved.get("totals"));assertThat(number(totals.get("weightKg"))).isEqualTo(915.5);
        assertThat(number(totals.get("volumeM3"))).isEqualTo(2);assertThat(number(totals.get("maxLengthM"))).isEqualTo(6);
        assertThat(list(saved.get("cargo"))).hasSize(4);assertThat(map(list(saved.get("cargo")).get(1).get("dims"))).containsAllEntriesOf(dims);
        body.put("cargo",List.of(Map.of("type","LONG","name","Труби","weightKg",100,"lengthM",6,"dims",Map.of("lengthCm",10,"widthCm",20,"heightCm",30))));
        assertThat(f.call(LOGISTICS_CREATE,UserRole.ADMIN,body).statusCode()).isEqualTo(400);assertThat(f.read(id(saved))).isEqualTo(saved);
    }

    @Test @TestCaseId("TC-TR-API-005")
    @Description("Нова зовнішня адреса зберігається без дубля при whitespace/case; вибір наступною заявкою. PUT/DELETE адреси та зміна resource ваги не переписують поданий snapshot. Internal typed address ігнорується.")
    public void addressesAndResourceChangesDoNotRewriteSubmittedSnapshot(){
        var address=f.marker+" Address 1";var body=f.body();body.put("from",Map.of("storageId",f.external.getId(),"address",address));
        var saved=f.create(body,UserRole.ADMIN);long addressId=((Number)map(saved.get("from")).get("addressId")).longValue();
        body.put("from",Map.of("storageId",f.external.getId(),"address","  "+address.toUpperCase()+"  "));f.create(body,UserRole.ADMIN);
        assertThat(f.addresses()).hasSize(1);body.put("from",Map.of("storageId",f.external.getId(),"addressId",addressId));
        assertThat(map(f.create(body,UserRole.ADMIN).get("from")).get("address")).isEqualTo(address);
        ok(f.call(LOGISTICS_ADDRESS_UPDATE,UserRole.ADMIN,Map.of("address",f.marker+" changed"),f.external.getId(),addressId));
        var originalLocation=f.storages.getById(UserRole.ADMIN,f.external.getId());
        var resourceBody=ResourceRequest.builder().name(f.resource.getName()+" changed").measurementUnitId(f.resource.getUnit().getId())
                .categoryId(f.resource.getCategory().getId()).properties(List.of(ResourcePropertyRequest.builder().name("Вага, г").value("900").build())).build();
        try {
            ok(f.call(RESOURCE_UPDATE_NAME,UserRole.ADMIN,resourceBody,f.resource.getId()));
            var options=f.query(LOGISTICS_CARGO_OPTIONS,UserRole.ADMIN,Map.of("q",resourceBody.getName()));ok(options);
            assertThat(options.jsonPath().getDouble("[0].unitWeightKg")).isEqualTo(.9);
            ok(f.storages.update(UserRole.ADMIN,f.external.getId(),StorageDataFactory.updateFromExisting(originalLocation,b->b.name(f.marker+" renamed location"))));
            assertThat(f.storages.getById(UserRole.ADMIN,f.external.getId()).getName()).isEqualTo(f.marker+" renamed location");
            assertThat(f.read(id(saved))).isEqualTo(saved);
            assertThat(f.call(LOGISTICS_ADDRESS_DELETE,UserRole.ADMIN,null,f.external.getId(),addressId).statusCode()).isBetween(200,299);
            assertThat(f.addresses()).isEmpty();assertThat(f.read(id(saved))).isEqualTo(saved);
        } finally {
            resourceBody.setName(f.resource.getName());resourceBody.setProperties(List.of(ResourcePropertyRequest.builder().name("Вага, г").value("500").build()));ok(f.call(RESOURCE_UPDATE_NAME,UserRole.ADMIN,resourceBody,f.resource.getId()));
            ok(f.storages.update(UserRole.ADMIN,f.external.getId(),StorageDataFactory.updateFromExisting(originalLocation,b->b.name(originalLocation.getName()))));
        }
        var internal=f.body();internal.put("from",Map.of("storageId",f.from.getId(),"address","Cannot override"));
        assertThat(map(f.create(internal,UserRole.ADMIN).get("from")).get("address")).isNull();
    }

    @Test @TestCaseId("TC-TR-API-006")
    @Description("Keeper створює NEW, manager accept→complete та accept→cancel; keeper відхилення без reason не може обійти й після NEW не редагує. Own-only видимість і заборона manage у creator. Усі ролі на динамічних даних.")
    public void rolesLifecycleAndDeclineReasonAreEnforced(){
        var keeper=f.actor(getPlaywrightSessionProvider(),false,UserRole.DYNAMIC_LOCATION_OWNER);
        var other=f.actor(getPlaywrightSessionProvider(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        var manager=f.actor(getPlaywrightSessionProvider(),true,UserRole.ORDER_ADMIN);
        var s=f.create(f.body(),keeper);long request=id(s);
        assertThat(f.call(LOGISTICS_GET,other,null,request).statusCode()).isIn(403,404);
        var mine=f.query(LOGISTICS_MY,other,Map.of("size",500));ok(mine);assertThat(mine.jsonPath().getList("content.id",Long.class)).doesNotContain(request);
        assertThat(f.call(LOGISTICS_LIST,keeper,null).statusCode()).isEqualTo(403);
        assertThat(f.decide(LOGISTICS_ACCEPT,s,keeper).statusCode()).isEqualTo(403);
        assertThat(f.call(LOGISTICS_GET,UserRole.ANONYMOUS,null,request).statusCode()).isIn(401,403);
        assertThat(f.call(LOGISTICS_DECLINE,manager,Map.of("version",s.get("version"),"reason","  "),request).statusCode()).isEqualTo(400);
        assertThat(f.read(request)).isEqualTo(s);
        ok(f.call(LOGISTICS_DECLINE,manager,Map.of("version",s.get("version"),"reason",f.marker+" reason"),request));
        var declined=f.read(request,keeper);assertThat(declined.get("declineReason")).isEqualTo(f.marker+" reason");
        assertLocked(declined,keeper);
        for(var action:List.of(LOGISTICS_COMPLETE,LOGISTICS_CANCEL)){
            var fresh=f.create(f.body(),keeper);ok(f.decide(LOGISTICS_ACCEPT,fresh,manager));fresh=f.read(id(fresh));
            assertThat(fresh.get("status")).isEqualTo("IN_WORK");assertLocked(fresh,keeper);
            ok(f.decide(action,fresh,manager));var terminal=f.read(id(fresh));
            assertThat(terminal.get("status")).isEqualTo(action==LOGISTICS_COMPLETE?"DONE":"CANCELLED");assertLocked(terminal,keeper);
        }
        var cancelled=f.create(f.body(),keeper);ok(f.decide(LOGISTICS_CANCEL,cancelled,keeper));assertLocked(f.read(id(cancelled)),keeper);
    }
    private void assertLocked(Map<String,Object> saved,UserRole keeper){
        var body=f.body();body.put("version",saved.get("version"));body.put("comment",f.marker+" forbidden");
        assertThat(f.call(LOGISTICS_UPDATE,keeper,body,id(saved)).statusCode()).isIn(400,409);
        assertThat(f.read(id(saved))).isEqualTo(saved);
    }

    @Test @TestCaseId("TC-TR-API-007")
    @Description("Arrange snapshot→update comment with version→replay accept/decline/cancel old version. Кожне рішення 409, GET не змінено. Sibling request незмінний.")
    public void staleDecisionsCannotOverwriteEditedRequest(){
        var control=f.create();var saved=f.create();var body=f.body();body.put("version",saved.get("version"));body.put("comment",f.marker+" edited");
        ok(f.call(LOGISTICS_UPDATE,UserRole.ADMIN,body,id(saved)));var updated=f.read(id(saved));
        for(var action:List.of(LOGISTICS_ACCEPT,LOGISTICS_DECLINE,LOGISTICS_CANCEL)){
            assertThat(f.call(action,UserRole.ADMIN,Map.of("version",saved.get("version"),"reason","stale"),id(saved)).statusCode()).isEqualTo(409);
            assertThat(f.read(id(saved))).isEqualTo(updated);
        }
        assertThat(f.read(id(control))).isEqualTo(control);
    }

    private record Attempt(long start,long end,int status,String body){}
    private record CreationAttempt(long start,long end,io.restassured.response.Response response){}
    @Test @TestCaseId("TC-TR-API-008")
    @Description("Два клієнти зі спільним snapshot, warmed session, barrier: update проти accept. Рівно один 200 та один 409, HTTP intervals overlap, GET без lost update/змішаного запису. Client overlap не доводить DB overlap.")
    public void concurrentEditAndDecisionHaveOneWinner()throws Exception{
        var control=f.create();var original=f.create();var body=f.body();body.put("version",original.get("version"));body.put("comment",f.marker+" raced");
        apiExecutor.sessionCookies(UserRole.ADMIN);var barrier=new CyclicBarrier(2);List<Attempt> attempts;
        try(var pool=Executors.newFixedThreadPool(2)){
            var edit=pool.submit(()->{barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.call(LOGISTICS_UPDATE,UserRole.ADMIN,body,id(original));return new Attempt(start,System.nanoTime(),r.statusCode(),r.asString());});
            var decision=pool.submit(()->{barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.decide(LOGISTICS_ACCEPT,original,UserRole.ADMIN);return new Attempt(start,System.nanoTime(),r.statusCode(),r.asString());});
            attempts=List.of(edit.get(60,TimeUnit.SECONDS),decision.get(60,TimeUnit.SECONDS));
        }
        evidence("Concurrent HTTP intervals",attempts);assertThat(Math.max(attempts.get(0).start,attempts.get(1).start)).isLessThan(Math.min(attempts.get(0).end,attempts.get(1).end));
        assertThat(attempts.stream().map(Attempt::status).toList()).containsExactlyInAnyOrder(200,409);
        var saved=f.read(id(original));assertThat(saved.get("status")).isEqualTo(attempts.get(0).status==200?"NEW":"IN_WORK");
        assertThat(saved.get("comment")).isEqualTo(attempts.get(0).status==200?f.marker+" raced":f.marker);
        assertThat(f.read(id(control))).isEqualTo(control);
    }

    @Test @TestCaseId("TC-TR-API-009")
    @Description("Concurrent creates: сумісні заявки з barrier зберігають унікальні номери та власні snapshots. Не впливають на inventory/relocations.")
    public void concurrentCreatesHaveUniqueNumbersAndNoStockEffects()throws Exception{
        var before=f.stockSnapshot();apiExecutor.sessionCookies(UserRole.ADMIN);var barrier=new CyclicBarrier(2);
        var external=f.newExternal("race-address");var body=f.body();body.put("from",Map.of("storageId",external.getId(),"address",f.marker+" shared race address"));
        List<CreationAttempt> attempts;
        try(var pool=Executors.newFixedThreadPool(2)){
            Callable<CreationAttempt> create=()->{barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.call(LOGISTICS_CREATE,UserRole.ADMIN,body);return new CreationAttempt(start,System.nanoTime(),r);};
            var a=pool.submit(create);var b=pool.submit(create);attempts=List.of(a.get(60,TimeUnit.SECONDS),b.get(60,TimeUnit.SECONDS));
        }
        var successfulIds=attempts.stream().filter(a->a.response.statusCode()==200).map(a->a.response.jsonPath().getLong("id")).toList();
        f.requestIds.addAll(successfulIds);
        evidence("Compatible create HTTP intervals and outcomes",attempts.stream().map(a->Map.of("start",a.start,"end",a.end,"status",a.response.statusCode(),"body",a.response.asString())).toList());
        var persisted=f.query(LOGISTICS_LIST,UserRole.ADMIN,Map.of("fromStorageId",external.getId(),"size",500));ok(persisted);
        var actualIds=persisted.jsonPath().getList("content.id",Long.class);
        // Track unexpected persisted successes as well, before any invariant assertion fails.
        for(long request:actualIds)if(!f.requestIds.contains(request))f.requestIds.add(request);
        List<Map<String,Object>> saved=actualIds.stream().map(f::read).toList();
        evidence("Concurrent create persisted state",saved);
        assertThat(Math.max(attempts.get(0).start,attempts.get(1).start)).isLessThan(Math.min(attempts.get(0).end,attempts.get(1).end));
        assertThat(f.addresses(external.getId())).hasSize(1);
        assertThat(actualIds).containsExactlyInAnyOrderElementsOf(successfulIds);
        assertThat(saved.stream().map(s->s.get("number")).toList()).doesNotHaveDuplicates();
        assertThat(saved.stream().map(TransportRequestFixture::id).toList()).doesNotHaveDuplicates();
        for(var s:saved)assertThat(f.read(id(s))).isEqualTo(s);assertThat(f.stockSnapshot()).isEqualTo(before);
        assertThat(attempts.stream().map(a->a.response.statusCode()).toList()).as("Both independent valid submissions must succeed and reuse one address").containsExactly(200,200);
    }

    @Test @TestCaseId("TC-TR-API-010")
    @Description("Ізольований from/to фільтр, loadingBefore включно, cargoTypes, сортування nearest first, counters/totals і групування палет. Stock/catalog cargo options не змінюють залишки.")
    public void managerFiltersCountersGroupingAndCargoOptions(){
        var body=f.body();body.put("loadingDate",java.time.LocalDate.now().plusDays(4).toString());
        var cargo=f.pallet(true,600,700);cargo.put("pallets",List.of(f.row(f.palletSize,2,600,700,true),f.row(f.palletSize,2,600,700,true),
                f.row(f.alternateSize,1,600,700,true),f.row(f.palletSize,1,600,600,true)));body.put("cargo",List.of(cargo));
        var later=f.create(body,UserRole.ADMIN);body.put("loadingDate",java.time.LocalDate.now().plusDays(3).toString());var earlier=f.create(body,UserRole.ADMIN);
        var query=new LinkedHashMap<String,Object>(Map.of("fromStorageId",f.from.getId(),"toStorageId",f.to.getId(),"statuses","NEW","cargoTypes","PALLET","size",500));
        var r=f.query(LOGISTICS_LIST,UserRole.ADMIN,query);ok(r);var rows=r.jsonPath().getList("content",Map.class);
        var target=rows.stream().filter(x->id(x)==id(later)).findFirst().orElseThrow();
        assertThat(list(target.get("palletGroups"))).hasSize(3);
        assertThat(list(target.get("palletGroups")).stream().map(x->number(x.get("count"))).toList()).containsExactlyInAnyOrder(4.,1.,1.);
        assertThat(target.toString()).doesNotContain(f.resource.getName());
        var dates=rows.stream().map(x->x.get("loadingDate").toString()).toList();assertThat(dates).isSorted();
        query.put("loadingBefore",earlier.get("loadingDate"));r=f.query(LOGISTICS_LIST,UserRole.ADMIN,query);ok(r);
        assertThat(r.jsonPath().getList("content.id",Long.class)).contains(id(earlier)).doesNotContain(id(later));
        var counters=f.query(LOGISTICS_COUNTERS,UserRole.ADMIN,Map.of("fromStorageId",f.from.getId()));ok(counters);
        assertThat(counters.jsonPath().getLong("NEW")).isGreaterThanOrEqualTo(2);
        var totals=f.query(LOGISTICS_TOTALS,UserRole.ADMIN,Map.of("fromStorageId",f.from.getId(),"statuses","NEW"));ok(totals);
        assertThat(totals.jsonPath().getDouble("weightKg")).isGreaterThanOrEqualTo(8200);
        query.put("fromStorageId",f.control.getId());r=f.query(LOGISTICS_LIST,UserRole.ADMIN,query);ok(r);assertThat(r.jsonPath().getList("content")).isEmpty();
        var options=f.query(LOGISTICS_CARGO_OPTIONS,UserRole.ADMIN,Map.of("storageId",f.from.getId(),"q",f.resource.getName()));ok(options);
        assertThat(options.jsonPath().getList("resourceId",Long.class)).contains(f.resource.getId());
    }
}
