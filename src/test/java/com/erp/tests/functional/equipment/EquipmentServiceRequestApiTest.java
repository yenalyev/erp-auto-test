package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentServiceRequestFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("Запит до служби на закріплення майна")
public class EquipmentServiceRequestApiTest extends BaseFunctionalTest {
    private EquipmentServiceRequestFixture f;
    @Override protected boolean shouldInitializeDatabase(){return false;}
    @BeforeMethod(alwaysRun=true) public void arrange(){f=new EquipmentServiceRequestFixture(testContext,apiExecutor);f.prepare();}
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}
    private long service(){return f.serviceA.getId();}
    private long request(Long equipment){
        var r=f.create(service(),List.of(equipment),UserRole.ADMIN);ok(r);return r.jsonPath().getLong("[0].id");
    }

    @Test @TestCaseId("TC-EQU-SREQ-API-001")
    @Description("Актуальна вимога, підтверджена користувачем 16.12.2026: окремий запит на кожну одиницю. Реальний POST {serviceId,comment,equipmentIds:[a,b,c]} створює три незалежні NEW з унікальними ID, власним equipmentId, спільною адресованою службою та коментарем. GET кожного request і незмінність майна/контролю.")
    public void threeUnitsCreateThreeIndependentRequests(){
        var ids=f.createEquipment("three",3,false);
        var control=f.equipment.snapshots(f.createEquipment("control",1,true));
        var before=f.equipment.snapshots(ids);
        var r=f.create(service(),ids,UserRole.ADMIN);ok(r);
        Allure.addAttachment("Persisted requests",f.list(service(),null).toString());
        f.equipment.assertUnchanged(before);f.equipment.assertUnchanged(control);
        var requestIds=r.jsonPath().getList("id",Long.class);
        assertThat(requestIds).hasSize(3).doesNotHaveDuplicates();
        var equipmentIds=new ArrayList<Long>();
        for(Long requestId:requestIds){
            var saved=f.read(requestId);assertThat(saved.get("status")).isEqualTo("NEW");
            assertThat(saved.get("comment")).isEqualTo(f.equipment.data.marker);
            assertThat(((Number)((Map<?,?>)saved.get("service")).get("id")).longValue()).isEqualTo(service());
            equipmentIds.add(((Number)((Map<?,?>)saved.get("equipment")).get("id")).longValue());
        }
        assertThat(equipmentIds).containsExactlyInAnyOrderElementsOf(ids);
        assertThat(f.list(service(),null)).hasSize(3);
    }

    @Test(groups={"equipment-service-rejection-contract","equipment-service-cancellation-contract"}) @TestCaseId("TC-EQU-SREQ-API-003")
    @Description("Arrange→cancel→replay→reject(reason)→preview→resend→accept; payload decisions {items:[{id,version,decision,reason}]} із GET snapshot. Повторні GET статусів, незмінність контролю, бізнес-полів та особистий Не моє.")
    public void cancelRejectResendAndAcceptPersist(){
        var id=f.createEquipment("lifecycle",1,false).getFirst();
        var control=f.equipment.snapshots(f.createEquipment("control",1,true));
        var before=f.equipment.read(id);long first=request(id);var snapshot=f.read(first);
        assertThat(snapshot.get("status")).isEqualTo("NEW");assertThat(snapshot.get("comment")).isEqualTo(f.equipment.data.marker);
        ok(f.cancel(snapshot,UserRole.ADMIN));assertThat(f.read(first).get("status")).isEqualTo("CANCELLED");
        assertThat(f.decide(List.of(f.decision(snapshot,"ACCEPTED",null)),UserRole.ADMIN).statusCode()).isIn(400,409);
        f.assertMarkOnly(id,before,null);
        long second=request(id);var secondSnapshot=f.read(second);
        var missingReason=f.decide(List.of(f.decision(secondSnapshot,"REJECTED","  ")),UserRole.ADMIN);
        assertThat(missingReason.statusCode()).isEqualTo(400);assertThat(f.read(second)).isEqualTo(secondSnapshot);
        ok(f.decide(List.of(f.decision(secondSnapshot,"REJECTED","Not our category")),UserRole.ADMIN));
        assertThat(f.read(second).get("reason")).isEqualTo("Not our category");
        assertThat(f.free(service(),"NOT_MINE")).contains(id);assertThat(f.free(f.serviceB.getId(),"FREE")).contains(id);
        var preview=f.preview(service(),List.of(id));ok(preview);
        assertThat(preview.jsonPath().getBoolean("[0].eligible")).isTrue();assertThat(preview.jsonPath().getBoolean("[0].rejectedBefore")).isTrue();
        long third=request(id);var thirdSnapshot=f.read(third);
        ok(f.decide(List.of(f.decision(thirdSnapshot,"ACCEPTED",null)),UserRole.ADMIN));
        assertThat(f.read(third).get("status")).isEqualTo("ACCEPTED");f.assertMarkOnly(id,before,service());
        assertThat(f.cancel(thirdSnapshot,UserRole.ADMIN).statusCode()).isIn(400,409);
        f.equipment.assertUnchanged(control);
    }

    @Test(groups="equipment-service-role-retest") @TestCaseId("TC-EQU-SREQ-API-004")
    @Description("Не моє і повернення ізольовані між A/B. Моє без запиту прибирає майно зі вільного списку обох служб, змінює лише службу. Повтор claim іншою службою контрольовано відхиляється. Контроль двох локацій незмінний.")
    public void notMineIsPrivateAndClaimChangesOnlyService(){
        var id=f.createEquipment("private",1,false).getFirst();
        var controls=f.equipment.snapshots(f.createEquipment("control",1,true));var before=f.equipment.read(id);
        assertThat(f.free(service(),"FREE")).contains(id);assertThat(f.free(f.serviceB.getId(),"FREE")).contains(id);
        ok(f.mark(EQUIPMENT_SERVICE_HIDE,service(),List.of(id),UserRole.ADMIN));
        assertThat(f.free(service(),"FREE")).doesNotContain(id);assertThat(f.free(service(),"NOT_MINE")).contains(id);
        assertThat(f.free(f.serviceB.getId(),"FREE")).contains(id);f.assertMarkOnly(id,before,null);
        ok(f.mark(EQUIPMENT_SERVICE_RESTORE,service(),List.of(id),UserRole.ADMIN));assertThat(f.free(service(),"FREE")).contains(id);
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(id),UserRole.ADMIN));f.assertMarkOnly(id,before,service());
        assertThat(f.free(service(),"ALL")).doesNotContain(id);assertThat(f.free(f.serviceB.getId(),"ALL")).doesNotContain(id);
        assertThat(f.mark(EQUIPMENT_SERVICE_CLAIM,f.serviceB.getId(),List.of(id),UserRole.ADMIN).statusCode()).isIn(400,409);
        f.assertMarkOnly(id,before,service());f.equipment.assertUnchanged(controls);
    }

    @Test(groups="equipment-service-contract-retest") @TestCaseId("TC-EQU-SREQ-API-005")
    @Description("Збережений preview→інша служба позначила одну одиницю→replay POST на дві одиниці. Жодного нового запиту/часткового запису. Застаріле рішення не переписує прийнятий стан; GET request/equipment/control.")
    public void stalePreviewAndDecisionCannotPartiallyPersist(){
        var ids=f.createEquipment("stale",2,false);var before=f.equipment.snapshots(ids);
        ok(f.preview(service(),ids));ok(f.mark(EQUIPMENT_SERVICE_CLAIM,f.serviceB.getId(),List.of(ids.get(1)),UserRole.ADMIN));
        assertThat(f.create(service(),ids,UserRole.ADMIN).statusCode()).isIn(400,409);
        assertThat(f.list(null,f.equipment.data.targetId)).isEmpty();
        f.assertMarkOnly(ids.getFirst(),before.get(ids.getFirst()),null);f.assertMarkOnly(ids.get(1),before.get(ids.get(1)),f.serviceB.getId());
        long req=request(ids.getFirst());var snapshot=f.read(req);
        ok(f.decide(List.of(f.decision(snapshot,"ACCEPTED",null)),UserRole.ADMIN));var persisted=f.read(req);
        assertThat(f.decide(List.of(f.decision(snapshot,"REJECTED","stale")),UserRole.ADMIN).statusCode()).isIn(400,409);
        assertThat(f.read(req)).isEqualTo(persisted);f.assertMarkOnly(ids.getFirst(),before.get(ids.getFirst()),service());
    }

    @Test(groups="equipment-service-role-retest") @TestCaseId("TC-EQU-SREQ-API-006")
    @Description("Два власні актори: creator тільки на target і decider тільки на A. Creator не створює запит із control та не приймає його; decider приймає A, не B. Anonymous не читає деталі. GET усіх сусідів та request після відмов.")
    public void scopedRolesCannotCrossLocationOrService(){
        var own=f.createEquipment("allowed",1,false).getFirst();var other=f.createEquipment("forbidden",1,true).getFirst();
        var before=f.equipment.snapshots(List.of(own,other));
        var creator=f.actor(getPlaywrightSessionProvider(),f.equipment.data.targetId,true,UserRole.DYNAMIC_LOCATION_OWNER);
        var denied=f.create(service(),List.of(own,other),creator);assertThat(denied.statusCode()).isEqualTo(403);
        f.equipment.assertUnchanged(before);assertThat(f.list(null,f.equipment.data.targetId)).isEmpty();
        var made=f.create(service(),List.of(own),creator);ok(made);long req=made.jsonPath().getLong("[0].id");var snapshot=f.read(req);
        var foreign=f.create(f.serviceB.getId(),List.of(other),UserRole.ADMIN);ok(foreign);
        long foreignId=foreign.jsonPath().getLong("[0].id");var foreignSnapshot=f.read(foreignId);
        assertThat(f.cancel(foreignSnapshot,creator).statusCode()).isEqualTo(403);
        assertThat(f.get(foreignId,creator).statusCode()).isEqualTo(403);
        assertThat(f.read(foreignId)).isEqualTo(foreignSnapshot);
        assertThat(f.decide(List.of(f.decision(snapshot,"ACCEPTED",null)),creator).statusCode()).isEqualTo(403);
        assertThat(f.get(req,UserRole.ANONYMOUS).statusCode()).isIn(401,403);
        var decider=f.actor(getPlaywrightSessionProvider(),service(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        assertThat(f.mark(EQUIPMENT_SERVICE_CLAIM,f.serviceB.getId(),List.of(other),decider).statusCode()).isEqualTo(403);
        assertThat(f.decide(List.of(f.decision(foreignSnapshot,"ACCEPTED",null)),decider).statusCode()).isEqualTo(403);
        assertThat(f.read(foreignId)).isEqualTo(foreignSnapshot);
        assertThat(f.read(req)).isEqualTo(snapshot);f.equipment.assertUnchanged(before);
        ok(f.decide(List.of(f.decision(snapshot,"ACCEPTED",null)),decider));f.assertMarkOnly(own,before.get(own),service());
        assertThat(f.read(foreignId)).isEqualTo(foreignSnapshot);
        f.equipment.assertUnchanged(Map.of(other,before.get(other)));
    }

    private record Attempt(long start,long end,int status,String body){}
    private Attempt race(CyclicBarrier barrier,boolean claim,Long service,List<Long> ids)throws Exception{
        barrier.await(10,TimeUnit.SECONDS);long start=System.nanoTime();
        var r=claim?f.mark(EQUIPMENT_SERVICE_CLAIM,service,ids,UserRole.ADMIN):f.create(service,ids,UserRole.ADMIN);
        return new Attempt(start,System.nanoTime(),r.statusCode(),r.asString());
    }
    @Test @TestCaseId("TC-EQU-SREQ-API-007")
    @Description("Реальні конкурентні HTTP через barrier з прогрітою сесією: create проти create і claim A проти B на один snapshot. Рівно один успіх; controlled loser; повторні GET одного активного запиту/служби і контролю. HTTP overlap не доводить overlap транзакцій БД.")
    public void concurrentRequestsAndClaimsHaveOneWinner()throws Exception{
        var control=f.equipment.snapshots(f.createEquipment("race-control",1,true));apiExecutor.sessionCookies(UserRole.ADMIN);
        for(boolean claim:List.of(false,true)){
            var ids=f.createEquipment(claim?"claim-race":"request-race",1,false);var before=f.equipment.read(ids.getFirst());
            var barrier=new CyclicBarrier(2);List<Attempt> attempts;
            try(var pool=Executors.newFixedThreadPool(2)){
                var a=pool.submit(()->race(barrier,claim,service(),ids));var b=pool.submit(()->race(barrier,claim,f.serviceB.getId(),ids));
                attempts=List.of(a.get(60,TimeUnit.SECONDS),b.get(60,TimeUnit.SECONDS));
            }
            Allure.addAttachment("Concurrent HTTP intervals and responses",attempts.toString());
            assertThat(Math.max(attempts.get(0).start,attempts.get(1).start)).isLessThan(Math.min(attempts.get(0).end,attempts.get(1).end));
            assertThat(attempts.stream().filter(a->a.status==200).count()).isEqualTo(1);
            assertThat(attempts).allSatisfy(a->assertThat(a.status).isIn(200,400,409));
            if(claim){var actual=f.equipment.read(ids.getFirst());long winner=((Number)((Map<?,?>)actual.get("service")).get("id")).longValue();
                assertThat(winner).isIn(service(),f.serviceB.getId());f.assertMarkOnly(ids.getFirst(),before,winner);
            }else{var saved=f.list(null,f.equipment.data.targetId);assertThat(saved).hasSize(1);assertThat(saved.getFirst().get("status")).isEqualTo("NEW");f.assertMarkOnly(ids.getFirst(),before,null);}
            f.equipment.assertUnchanged(control);
        }
    }

    @Test(groups="equipment-service-contract-retest") @TestCaseId("TC-EQU-SREQ-API-008")
    @Description("Моє на одиниці активного запиту приймає саме цей запит. Не моє на одиниці запиту відхиляється без причини; інша одиниця/запит незмінні; прийнятий request не скасовується.")
    public void claimAcceptsRequestAndHideCannotBypassRejectionReason(){
        var ids=f.createEquipment("claim-request",2,false);long a=request(ids.getFirst());long b=request(ids.get(1));
        var second=f.read(b);var before=f.equipment.snapshots(ids);
        assertThat(f.mark(EQUIPMENT_SERVICE_HIDE,service(),List.of(ids.getFirst()),UserRole.ADMIN).statusCode()).isEqualTo(400);
        assertThat(f.read(a).get("status")).isEqualTo("NEW");f.equipment.assertUnchanged(before);
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(ids.getFirst()),UserRole.ADMIN));
        assertThat(f.read(a).get("status")).isEqualTo("ACCEPTED");assertThat(f.read(a).get("canCancel")).isEqualTo(false);
        f.assertMarkOnly(ids.getFirst(),before.get(ids.getFirst()),service());assertThat(f.read(b)).isEqualTo(second);
        f.equipment.assertUnchanged(Map.of(ids.get(1),before.get(ids.get(1))));
    }

    @Test @TestCaseId("TC-EQU-SREQ-API-009")
    @Description("Два власні користувачі служби A мають decide/read у workspace. ADMIN надсилає новий запит. Обидва повинні отримати browser notification з request_id; підписка не вимагається контрактом. Readback після 15 с, незмінність майна. Перевіряє лише new-request частину сповіщень; подальші події окремо.")
    public void newRequestNotifiesEveryServiceWorkspaceUser(){
        var one=f.actor(getPlaywrightSessionProvider(),service(),false,UserRole.DYNAMIC_LOCATION_OWNER);
        var two=f.actor(getPlaywrightSessionProvider(),service(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        var notifications=new com.erp.fixtures.NotificationFixture(testContext,apiExecutor);
        long req=request(f.createEquipment("notification",1,false).getFirst());
        var observed=new ArrayList<com.erp.models.response.PushNotificationResponse>();
        long deadline=System.nanoTime()+TimeUnit.SECONDS.toNanos(15);
        do {
            observed.clear();observed.addAll(notifications.listBrowserNotifications(one).stream()
                    .filter(n->String.valueOf(req).equals(n.getParams().get("request_id"))).toList());
            if(!observed.isEmpty())break;
            try{Thread.sleep(500);}catch(InterruptedException e){Thread.currentThread().interrupt();throw new RuntimeException(e);}
        }while(System.nanoTime()<deadline);
        Allure.addAttachment("First workspace user's new-request notifications",observed.toString());
        var second=notifications.listBrowserNotifications(two).stream().filter(n->String.valueOf(req).equals(n.getParams().get("request_id"))).toList();
        Allure.addAttachment("Second workspace user's new-request notifications",second.toString());
        assertThat(observed).as("Новий запит сповіщає першого користувача служби").hasSize(1);
        assertThat(second).as("Новий запит сповіщає другого користувача служби").hasSize(1);
        assertThat(observed.getFirst().getLink()).contains("/equipment/service/requests");
    }

    @Test(groups="equipment-service-role-retest") @TestCaseId("TC-EQU-SREQ-API-010")
    @Description("Керівник локації з чинною бізнес-роллю та інша служба B мають equipment.update/read на фізичній target, але не decide A чи service.manage target. Обидва не можуть списати вільне або позначене A майно. Реальний PUT /status {status:RETIRED,comment}; effective права й повторні GET, незмінний контроль. Якщо продукт прийняв, ADMIN відновлює тільки власну одиницю перед receipt cleanup.")
    public void locationEditorCannotWriteOffFreeOrMarkedEquipment(){
        var role=f.locationHead(getPlaywrightSessionProvider(),f.equipment.data.targetId,UserRole.DYNAMIC_LOCATION_OWNER);
        f.grantLastActor(f.equipment.data.targetId,"equipment.update");
        f.verifyLastActorPermissions(f.equipment.data.targetId,false,"equipment.service.manage");
        f.verifyLastActorPermissions(service(),false,"equipment.service-request.decide");
        var otherService=f.actor(getPlaywrightSessionProvider(),f.serviceB.getId(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        f.grantLastActor(f.serviceB.getId(),"equipment.service.write-off");
        f.grantLastActor(f.equipment.data.targetId,"equipment.update","equipment.read");
        f.verifyLastActorPermissions(f.serviceB.getId(),true,"equipment.service-request.decide","equipment.service.write-off");
        f.verifyLastActorPermissions(service(),false,"equipment.service-request.decide");
        f.verifyLastActorPermissions(f.equipment.data.targetId,false,"equipment.service.manage");
        f.verifyLastActorPermissions(f.equipment.data.targetId,false,"equipment.write-off");
        var control=f.equipment.snapshots(f.createEquipment("writeoff-denied-control",1,true));
        var softly=new org.assertj.core.api.SoftAssertions();
        for(var actor:List.of(role,otherService))for(boolean marked:List.of(false,true)){
            long id=f.createEquipment(actor.name()+(marked?"-marked-retire":"-free-retire"),1,false).getFirst();
            if(marked)ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(id),UserRole.ADMIN));
            var before=f.equipment.read(id);
            try{
                var r=apiExecutor.execute(EQUIPMENT_PUT_STATUS,actor,Map.of("status","RETIRED","comment",f.equipment.data.marker),id);
                Allure.addAttachment("Write-off by unauthorized actor="+actor+", marked="+marked,"application/json",r.asString(),".json");
                softly.assertThat(r.statusCode()).as("Чужий actor=%s не списує marked=%s",actor,marked).isIn(400,403);
                softly.assertThat(f.equipment.read(id)).as("Відмова не змінює майно").isEqualTo(before);
                f.equipment.assertUnchanged(control);
            }finally{
                if("RETIRED".equals(f.equipment.read(id).get("status")))ok(apiExecutor.execute(EQUIPMENT_PUT_STATUS,UserRole.ADMIN,Map.of("status","AVAILABLE"),id));
            }
        }
        softly.assertAll();
    }

    @Test(groups="equipment-service-role-retest") @TestCaseId("TC-EQU-SREQ-API-011")
    @Description("Multipart edit зі snapshot, serviceId=null: B має update/read на фізичній target, але не equipment.service.manage, і отримує відмову без змін. A має decide у своїй службі та update/read/service.manage на target, знімає свою позначку. Effective права прочитані перед mutate. GET: лише service стає null, одиниця повертається до free A/B, контроль незмінний. Історичний 400 A без manage — помилка передумови тесту. Не доводить заборону B з делегованим manage.")
    public void onlyMarkingServiceCanRemoveItsMark(){
        long id=f.createEquipment("remove-mark",1,false).getFirst();var before=f.equipment.read(id);
        var control=f.equipment.snapshots(f.createEquipment("control",1,true));
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(id),UserRole.ADMIN));var marked=f.equipment.read(id);
        var other=f.actor(getPlaywrightSessionProvider(),f.serviceB.getId(),false,UserRole.DYNAMIC_LOCATION_OWNER);
        f.grantLastActor(f.equipment.data.targetId,"equipment.update","equipment.read");
        f.verifyLastActorPermissions(f.equipment.data.targetId,false,"equipment.service.manage");
        assertThat(f.editService(id,null,other).statusCode()).isIn(400,403);f.equipment.assertUnchanged(Map.of(id,marked));
        var own=f.actor(getPlaywrightSessionProvider(),service(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);
        f.grantLastActor(f.equipment.data.targetId,"equipment.update","equipment.read","equipment.service.manage");
        ok(f.editService(id,null,own));f.assertMarkOnly(id,before,null);f.equipment.assertUnchanged(control);
        assertThat(f.free(service(),"FREE")).contains(id);assertThat(f.free(f.serviceB.getId(),"FREE")).contains(id);
        try {Allure.addAttachment("Unmark role readback","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("before",marked,"after",f.equipment.read(id),"control",f.equipment.snapshots(control.keySet().stream().toList()))),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
    }

    @Test @TestCaseId("TC-EQU-SREQ-API-012")
    @Description("Позначити майно двох власних локацій службою A. GET service dashboard overview: total=2, кожна локація count=1; assets і storage filter повертають тільки відповідні ID. Служба B має 0; непозначений контроль незмінний. Перевіряє включення позначеного майна в counters/де майно/фільтри; власне майно на службі окремо не створюється.")
    public void markedEquipmentCountsInServiceDashboardAndLocationFilters(){
        long a=f.createEquipment("dashboard-a",1,false).getFirst(),b=f.createEquipment("dashboard-b",1,true).getFirst();
        var control=f.equipment.snapshots(f.createEquipment("dashboard-control",1,true));var before=f.equipment.snapshots(List.of(a,b));
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(a,b),UserRole.ADMIN));
        var overview=apiExecutor.execute(SERVICE_EQUIPMENT_OVERVIEW,UserRole.ADMIN,null,service());ok(overview);
        Allure.addAttachment("Service overview","application/json",overview.asString(),".json");
        assertThat(overview.jsonPath().getInt("total.assets")).isEqualTo(2);
        assertThat(overview.jsonPath().getList("locations.storage.id",Long.class)).containsExactlyInAnyOrder(f.equipment.data.targetId,f.equipment.data.controlId);
        assertThat(overview.jsonPath().getList("locations.count",Integer.class)).containsExactlyInAnyOrder(1,1);
        for(var pair:Map.of(f.equipment.data.targetId,a,f.equipment.data.controlId,b).entrySet()){
            var r=apiExecutor.executeWithQueryParams(SERVICE_EQUIPMENT_ASSETS,UserRole.ADMIN,
                    Map.of("storageId",pair.getKey(),"size",100),service());ok(r);
            Allure.addAttachment("Service assets by location","application/json",r.asString(),".json");
            assertThat(r.jsonPath().getList("content.id",Long.class)).containsExactly(pair.getValue());
        }
        var other=apiExecutor.execute(SERVICE_EQUIPMENT_OVERVIEW,UserRole.ADMIN,null,f.serviceB.getId());ok(other);
        assertThat(other.jsonPath().getInt("total.assets")).isZero();
        f.assertMarkOnly(a,before.get(a),service());f.assertMarkOnly(b,before.get(b),service());f.equipment.assertUnchanged(control);
    }

    @Test @TestCaseId("TC-EQU-SREQ-API-013")
    @Description("Сумісні конкурентні create зі спільною службою та різними одиницями. Прогріта сесія, barrier і HTTP overlap; обидва успішні, номери унікальні, GET кожного містить лише свій equipmentId, майно/контроль незмінні. Перевіряє shared numbering без змішування payload; overlap транзакцій БД не доводиться.")
    public void concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment()throws Exception{
        var ids=f.createEquipment("compatible-race",2,false);var before=f.equipment.snapshots(ids);
        var control=f.equipment.snapshots(f.createEquipment("compatible-control",1,true));apiExecutor.sessionCookies(UserRole.ADMIN);
        var barrier=new CyclicBarrier(2);List<Attempt> attempts;
        try(var pool=Executors.newFixedThreadPool(2)){
            var a=pool.submit(()->race(barrier,false,service(),List.of(ids.getFirst())));
            var b=pool.submit(()->race(barrier,false,service(),List.of(ids.get(1))));
            attempts=List.of(a.get(60,TimeUnit.SECONDS),b.get(60,TimeUnit.SECONDS));
        }
        Allure.addAttachment("Compatible concurrent intervals",attempts.toString());
        assertThat(Math.max(attempts.get(0).start,attempts.get(1).start)).isLessThan(Math.min(attempts.get(0).end,attempts.get(1).end));
        var requestIds=new ArrayList<Long>();
        for(int i=0;i<2;i++){
            assertThat(attempts.get(i).status).isEqualTo(200);
            long req=new io.restassured.path.json.JsonPath(attempts.get(i).body).getLong("[0].id");requestIds.add(req);
            var r=f.read(req);assertThat(((Number)((Map<?,?>)r.get("equipment")).get("id")).longValue()).isEqualTo(ids.get(i));
            assertThat(r.get("status")).isEqualTo("NEW");
        }
        assertThat(requestIds).doesNotHaveDuplicates();assertThat(f.list(service(),null)).hasSize(2);
        f.equipment.assertUnchanged(before);f.equipment.assertUnchanged(control);
    }

    @Test(groups="equipment-service-contract-retest") @TestCaseId("TC-EQU-SREQ-API-014")
    @Description("Уточнення користувача 17.12.2026: B позначає одиницю активного запиту A як Моє; статус A=SUPERSEDED, причина точно Прийнято службою <назва B>. Зберегти GET snapshot, replay застарілого ACCEPTED не змінює B/причину. Сусідній NEW, фізичні поля й контроль незмінні. Попередній REJECTED/null більше не є вимогою.")
    public void otherServiceClaimSupersedesRequestWithTakingServiceReason(){
        var ids=f.createEquipment("taken-by-other",2,false);long request=request(ids.getFirst());long sibling=request(ids.get(1));
        var snapshot=f.read(request);var siblingSnapshot=f.read(sibling);var before=f.equipment.snapshots(ids);
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,f.serviceB.getId(),List.of(ids.getFirst()),UserRole.ADMIN));
        var after=f.read(request);Allure.addAttachment("Request after another service claim",after.toString());
        assertThat(f.decide(List.of(f.decision(snapshot,"ACCEPTED",null)),UserRole.ADMIN).statusCode()).isIn(400,409);
        f.assertMarkOnly(ids.getFirst(),before.get(ids.getFirst()),f.serviceB.getId());assertThat(f.read(sibling)).isEqualTo(siblingSnapshot);
        f.equipment.assertUnchanged(Map.of(ids.get(1),before.get(ids.get(1))));
        assertThat(f.read(request)).as("Stale decision preserves closure and reason").isEqualTo(after);
        assertThat(after.get("status")).isEqualTo("SUPERSEDED");
        assertThat(after.get("reason")).isEqualTo("Прийнято службою "+f.serviceB.getName());
    }

    private UserRole locationActor(){return f.locationHead(getPlaywrightSessionProvider(),f.equipment.data.targetId,UserRole.DYNAMIC_LOCATION_OWNER);}
    private UserRole serviceActor(){return f.actor(getPlaywrightSessionProvider(),service(),false,UserRole.DYNAMIC_GLOBAL_ACTOR);}
    private long requestAs(long equipment,UserRole role){var r=f.create(service(),List.of(equipment),role);ok(r);return r.jsonPath().getLong("[0].id");}

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-API-015")
    @Description("Новий запит і скасування: справжня бізнес-роль Керівник локації на target, два користувачі A та ізольований B. Обидві події реально створюються незалежно від наявності попереднього сповіщення. Destructive browser pulls накопичуються 15 с; позитив обом A, відсутність ініціатору/B; GET CANCELLED та незмінність майна.")
    public void cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService(){
        var creator=locationActor();var a=serviceActor();var colleague=f.actor(getPlaywrightSessionProvider(),service(),false,UserRole.ORDER_SOURCE_KEEPER);
        var other=f.actor(getPlaywrightSessionProvider(),f.serviceB.getId(),false,UserRole.ORDER_ISOLATED_GATHERER);
        var probe=new com.erp.fixtures.EquipmentServiceNotificationProbe(apiExecutor,creator,a,colleague,other);
        long id=f.createEquipment("cancel-notifications",1,false).getFirst();var before=f.equipment.read(id);long req=requestAs(id,creator);
        var created=probe.observe("new",15);ok(f.cancel(f.read(req),creator));var cancelled=probe.observe("cancelled",15);
        assertThat(f.read(req).get("status")).isEqualTo("CANCELLED");f.assertMarkOnly(id,before,null);
        var softly=new org.assertj.core.api.SoftAssertions();
        for(var role:List.of(a,colleague)){
            com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,created,role,req,"просить закріпити майно за службою",true);
            com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,cancelled,role,req,"скасувала запит",true);
        }
        for(var role:List.of(creator,other)){
            com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,created,role,req,"",false);
            com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,cancelled,role,req,"",false);
        }
        softly.assertAll();
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-API-016")
    @Description("A окремо приймає один запит і відхиляє інший з причиною; третій NEW незмінний. Події рішення повинні надійти Керівнику локації з чинною бізнес-роллю, не ініціатору A та не B. Кожне вікно destructive pulls зберігається, відсутність new-request не блокує рішення. GET позначки/reason/контролю.")
    public void acceptAndRejectNotifyLocationAndPreserveSiblingRequests(){
        var creator=locationActor();var a=serviceActor();var other=f.actor(getPlaywrightSessionProvider(),f.serviceB.getId(),false,UserRole.ORDER_SOURCE_KEEPER);
        var probe=new com.erp.fixtures.EquipmentServiceNotificationProbe(apiExecutor,creator,a,other);
        var ids=f.createEquipment("decision-notifications",3,false);var before=f.equipment.snapshots(ids);
        var requests=ids.stream().map(id->requestAs(id,creator)).toList();var control=f.read(requests.get(2));probe.observe("drain initial request deliveries",2);
        ok(f.decide(List.of(f.decision(f.read(requests.get(0)),"ACCEPTED",null)),a));var accepted=probe.observe("accepted",15);
        ok(f.decide(List.of(f.decision(f.read(requests.get(1)),"REJECTED","not our service")),a));var rejected=probe.observe("rejected",15);
        assertThat(f.read(requests.get(0)).get("status")).isEqualTo("ACCEPTED");assertThat(f.read(requests.get(1)).get("reason")).isEqualTo("not our service");
        assertThat(f.read(requests.get(2))).isEqualTo(control);f.assertMarkOnly(ids.get(0),before.get(ids.get(0)),service());
        f.equipment.assertUnchanged(Map.of(ids.get(1),before.get(ids.get(1)),ids.get(2),before.get(ids.get(2))));
        var softly=new org.assertj.core.api.SoftAssertions();
        for(var pair:List.of(Map.entry(accepted,requests.get(0)),Map.entry(rejected,requests.get(1)))){
            String decisionText = pair.getValue().equals(requests.get(0))
                    ? "прийняла майно" : "відхилила запит: not our service";
            com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,pair.getKey(),creator,pair.getValue(),decisionText,true);
            for(var role:List.of(a,other))com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,pair.getKey(),role,pair.getValue(),"",false);
        }
        softly.assertAll();
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-API-017")
    @Description("Дії без запиту: Не моє/повернення/Моє/зняття власною службою не створюють сповіщень для creator/A/B. A має явний equipment.service.manage для реального multipart зняття (окремий відомий дефект без цього grant збережено). GET бізнес-полів і контролю; усі destructive pulls зберігаються.")
    public void directHideRestoreClaimAndUnmarkCreateNoNotifications(){
        var creator=locationActor();var a=serviceActor();f.grantLastActor(f.equipment.data.targetId,"equipment.update","equipment.read","equipment.service.manage");
        var other=f.actor(getPlaywrightSessionProvider(),f.serviceB.getId(),false,UserRole.ORDER_SOURCE_KEEPER);
        var probe=new com.erp.fixtures.EquipmentServiceNotificationProbe(apiExecutor,creator,a,other);
        long id=f.createEquipment("silent",1,false).getFirst();var before=f.equipment.read(id);
        var control=f.equipment.snapshots(f.createEquipment("silent-control",1,true));probe.observe("baseline",0);
        ok(f.mark(EQUIPMENT_SERVICE_HIDE,service(),List.of(id),a));var hidden=probe.observe("silent hide",5);
        ok(f.mark(EQUIPMENT_SERVICE_RESTORE,service(),List.of(id),a));var restored=probe.observe("silent restore",5);
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(id),a));var claimed=probe.observe("silent claim",5);f.assertMarkOnly(id,before,service());
        ok(f.editService(id,null,a));var unmarked=probe.observe("silent unmark",5);f.assertMarkOnly(id,before,null);f.equipment.assertUnchanged(control);
        var softly=new org.assertj.core.api.SoftAssertions();for(var event:List.of(hidden,restored,claimed,unmarked))event.forEach((role,items)->softly.assertThat(items).as("No notifications for %s",role).isEmpty());softly.assertAll();
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-API-018")
    @Description("Моє з активного запиту: A claim реального equipmentIds snapshot приймає тільки власний request. Керівник локації з чинною бізнес-роллю отримує спеціальне сповіщення про прийняття назви із запиту; A/B не отримують. Контрольний request NEW і майно незмінні. New-request не є передумовою перевірки цієї події.")
    public void claimFromRequestNotifiesLocationWithoutAffectingSibling(){
        var creator=locationActor();var a=serviceActor();var other=f.actor(getPlaywrightSessionProvider(),f.serviceB.getId(),false,UserRole.ORDER_SOURCE_KEEPER);
        var probe=new com.erp.fixtures.EquipmentServiceNotificationProbe(apiExecutor,creator,a,other);
        var ids=f.createEquipment("claim-notification",2,false);long req=requestAs(ids.get(0),creator),sibling=requestAs(ids.get(1),creator);
        var before=f.equipment.snapshots(ids);var control=f.read(sibling);probe.observe("initial requests",2);
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(ids.get(0)),a));var observed=probe.observe("claim from request",15);
        assertThat(f.read(req).get("status")).isEqualTo("ACCEPTED");assertThat(f.read(sibling)).isEqualTo(control);
        f.assertMarkOnly(ids.get(0),before.get(ids.get(0)),service());f.equipment.assertUnchanged(Map.of(ids.get(1),before.get(ids.get(1))));
        var softly=new org.assertj.core.api.SoftAssertions();
        com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,observed,creator,req,"прийняла",true);
        for(var role:List.of(a,other))com.erp.fixtures.EquipmentServiceNotificationProbe.delivery(softly,observed,role,req,"прийняла",false);softly.assertAll();
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-API-019")
    @Description("Контракт умовний: майно переміщено до B І B стала власником. Реальні send→GET version→FINISHED, зберегти стан після отримання; потім реальний multipart edit зі snapshot ставить власника B. A більше не обліковує одиницю, B обліковує; контроль A незмінний; старий актор A не може повернути свою позначку. Не стверджує, що саме отримання автоматично змінює власника. Незворотна історія retained, одиниця RETIRED, моделі/локації archived з GET.")
    public void transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA(){
        f.verifyRetainedCleanupManifest(System.getProperty("equipment.service.recovery.manifest"));
        long id=f.createEquipment("owner-moved",1,false).getFirst(),control=f.createEquipment("owner-control",1,false).getFirst();
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(id,control),UserRole.ADMIN));
        var original=f.equipment.read(id);var unchanged=f.equipment.snapshots(List.of(control));
        var oldServiceActor=serviceActor();f.grantLastActor(service(),"equipment.update");
        // The responsible service may change while the equipment stays on its current location.
        ok(f.editService(id,f.serviceB.getId(),UserRole.ADMIN));var sameLocationOwner=f.equipment.read(id);
        assertThat(((Number)((Map<?,?>)sameLocationOwner.get("service")).get("id")).longValue()).isEqualTo(f.serviceB.getId());
        for(var key:List.of("storage","currentAssignee","responsiblePerson","assignments","status","state","inventoryNumber","serialNumber","name","parameters","provider","description"))
            assertThat(sameLocationOwner.get(key)).as("Same-location service change preserves %s",key).isEqualTo(original.get(key));
        var sameA=apiExecutor.executeWithQueryParams(SERVICE_EQUIPMENT_ASSETS,UserRole.ADMIN,Map.of("size",100),service());ok(sameA);
        var sameB=apiExecutor.executeWithQueryParams(SERVICE_EQUIPMENT_ASSETS,UserRole.ADMIN,Map.of("size",100),f.serviceB.getId());ok(sameB);
        assertThat(sameA.jsonPath().getList("content.id",Long.class)).containsExactly(control);
        assertThat(sameB.jsonPath().getList("content.id",Long.class)).containsExactly(id);
        assertThat(f.editService(id,service(),oldServiceActor).statusCode()).isIn(400,403);
        assertThat(f.equipment.read(id)).isEqualTo(sameLocationOwner);f.equipment.assertUnchanged(unchanged);
        try{Allure.addAttachment("Same-location ownership snapshots","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("before",original,"afterOwnerChange",sameLocationOwner,"AAssets",sameA.jsonPath().getMap("$"),"BAssets",sameB.jsonPath().getMap("$"))),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        ok(f.editService(id,service(),UserRole.ADMIN));
        var sent=f.sendToService(id,f.equipment.data.targetId,f.serviceB.getId());long transfer=((Number)sent.get("id")).longValue();
        assertThat(f.equipment.read(id).get("status")).isEqualTo("IN_TRANSIT");
        f.receiveTransfer(transfer,f.equipment.data.targetId,f.serviceB.getId());var received=f.equipment.read(id);
        assertThat(((Number)((Map<?,?>)received.get("storage")).get("id")).longValue()).isEqualTo(f.serviceB.getId());
        assertThat(received.get("status")).isEqualTo("AVAILABLE");
        ok(f.editService(id,f.serviceB.getId(),UserRole.ADMIN));var newOwner=f.equipment.read(id);
        assertThat(((Number)((Map<?,?>)newOwner.get("service")).get("id")).longValue()).isEqualTo(f.serviceB.getId());
        for(var key:List.of("storage","currentAssignee","responsiblePerson","assignments","status","inventoryNumber","serialNumber","name","parameters","provider","description"))
            assertThat(newOwner.get(key)).as("Owner change preserves physical field %s",key).isEqualTo(received.get(key));
        var aAssets=apiExecutor.executeWithQueryParams(SERVICE_EQUIPMENT_ASSETS,UserRole.ADMIN,Map.of("size",100),service());ok(aAssets);
        var bAssets=apiExecutor.executeWithQueryParams(SERVICE_EQUIPMENT_ASSETS,UserRole.ADMIN,Map.of("size",100),f.serviceB.getId());ok(bAssets);
        assertThat(aAssets.jsonPath().getList("content.id",Long.class)).containsExactly(control);
        assertThat(bAssets.jsonPath().getList("content.id",Long.class)).containsExactly(id);
        var denied=f.editService(id,service(),oldServiceActor);assertThat(denied.statusCode()).isIn(400,403);
        assertThat(f.equipment.read(id)).isEqualTo(newOwner);f.equipment.assertUnchanged(unchanged);
        try{Allure.addAttachment("Transfer ownership snapshots","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(Map.of("before",original,"afterReceipt",received,"afterOwnerChange",newOwner,"AAssets",aAssets.jsonPath().getMap("$"),"BAssets",bAssets.jsonPath().getMap("$"))),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
    }

    @Test(groups={"equipment-service-completion","equipment-service-role-retest"}) @TestCaseId("TC-EQU-SREQ-API-020")
    @Description("ADMIN списує free; користувач A має equipment.service.write-off на A та equipment.update/read на фізичній target, effective права перевірені. Нове окреме право списання обов'язкове: decide/update не замінюють його. Реальний PUT RETIRED/comment і GET: змінюється лише status, позначка A та фізичні поля збережені, контроль незмінний. Перед cleanup ADMIN відновлює тільки власні одиниці й перевіряє AVAILABLE.")
    public void administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment(){
        var a=serviceActor();f.grantLastActor(service(),"equipment.service.write-off");
        f.verifyLastActorPermissions(service(),true,"equipment.service.write-off");
        f.verifyLastActorPermissions(f.equipment.data.targetId,false,"equipment.write-off");
        f.grantLastActor(f.equipment.data.targetId,"equipment.update","equipment.read");
        long free=f.createEquipment("admin-writeoff",1,false).getFirst(),marked=f.createEquipment("service-writeoff",1,false).getFirst();
        var control=f.equipment.snapshots(f.createEquipment("writeoff-control",1,true));ok(f.mark(EQUIPMENT_SERVICE_CLAIM,service(),List.of(marked),UserRole.ADMIN));
        var before=f.equipment.snapshots(List.of(free,marked));
        try{
            ok(apiExecutor.execute(EQUIPMENT_PUT_STATUS,UserRole.ADMIN,Map.of("status","RETIRED","comment",f.equipment.data.marker),free));
            assertThat(f.equipment.read(free).get("status")).isEqualTo("RETIRED");
            var r=apiExecutor.execute(EQUIPMENT_PUT_STATUS,a,Map.of("status","RETIRED","comment",f.equipment.data.marker),marked);
            Allure.addAttachment("Write-off by marking service","application/json",r.asString(),".json");
            f.equipment.assertUnchanged(control);ok(r);assertThat(f.equipment.read(marked).get("status")).isEqualTo("RETIRED");
            var after=f.equipment.snapshots(List.of(free,marked));
            for(long id:List.of(free,marked))for(var entry:before.get(id).entrySet())if(!Set.of("status","state").contains(entry.getKey()))
                assertThat(after.get(id).get(entry.getKey())).as("Write-off preserves %s of %s",entry.getKey(),id).isEqualTo(entry.getValue());
            try {Allure.addAttachment("Write-off role readback","application/json",new com.fasterxml.jackson.databind.ObjectMapper()
                    .writeValueAsString(Map.of("before",before,"after",after,"control",control)),".json");}
            catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        }finally{for(long id:List.of(free,marked))if("RETIRED".equals(f.equipment.read(id).get("status"))){
            ok(apiExecutor.execute(EQUIPMENT_PUT_STATUS,UserRole.ADMIN,Map.of("status","AVAILABLE"),id));
            assertThat(f.equipment.read(id).get("status")).isEqualTo("AVAILABLE");
        }}
    }

    @Test(groups="equipment-service-completion") @TestCaseId("TC-EQU-SREQ-API-021")
    @Description("Bulk mark snapshot [free, owned-by-B] від A: claim/hide повинні атомарно відхилятися без часткового запису. Повторні GET обох одиниць, приватні списки A/B і контроль; happy bulk дії окремо покриває реальний UI.")
    public void mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects(){
        long free=f.createEquipment("bulk-atomic-free",1,false).getFirst(),taken=f.createEquipment("bulk-atomic-taken",1,true).getFirst();
        ok(f.mark(EQUIPMENT_SERVICE_CLAIM,f.serviceB.getId(),List.of(taken),UserRole.ADMIN));var before=f.equipment.snapshots(List.of(free,taken));
        var aFree=f.free(service(),"FREE");var aHidden=f.free(service(),"NOT_MINE");
        for(var endpoint:List.of(EQUIPMENT_SERVICE_CLAIM,EQUIPMENT_SERVICE_HIDE)){
            assertThat(f.mark(endpoint,service(),List.of(free,taken),UserRole.ADMIN).statusCode()).isIn(400,409);
            f.equipment.assertUnchanged(before);assertThat(f.free(service(),"FREE")).isEqualTo(aFree);assertThat(f.free(service(),"NOT_MINE")).isEqualTo(aHidden);
        }
    }
}
