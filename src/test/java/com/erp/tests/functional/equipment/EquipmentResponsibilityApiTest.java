package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentResponsibilityFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("REQ-EQU-RESP — відповідальний та тимчасове використання")
public class EquipmentResponsibilityApiTest extends BaseFunctionalTest {
    private EquipmentResponsibilityFixture f;
    @Override protected boolean shouldInitializeDatabase(){return false;}
    @BeforeMethod(alwaysRun=true) public void arrange(){f=new EquipmentResponsibilityFixture(testContext,apiExecutor);f.prepare();}
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}

    @Test @TestCaseId("TC-EQU-RESP-API-009")
    @Description("Employee POST {callSign,storageIds}: служба не створює особу, owner створює на своїй і не на контрольній локації. ADMIN створює arrange. Повторний GET довідника, ізоляція й tracked cleanup кожного фактично створеного ID.")
    public void onlyOwnerAndAdminCreatePeople(){
        var before=f.people(f.data.equipment.data.targetId);var outside=f.people(f.data.equipment.data.controlId);
        var service=f.serviceActor(getPlaywrightSessionProvider());
        var denied=f.createPerson("service-forbidden",f.data.equipment.data.targetId,service);
        assertThat(f.people(f.data.equipment.data.targetId)).containsExactlyInAnyOrderElementsOf(before);assertThat(denied.statusCode()).isEqualTo(403);
        var owner=f.ownerActor(getPlaywrightSessionProvider());
        var created=f.createPerson("owner-created",f.data.equipment.data.targetId,owner);assertThat(created.statusCode()).isEqualTo(201);long person=created.jsonPath().getLong("id");
        assertThat(f.people(f.data.equipment.data.targetId)).hasSize(before.size()+1).anySatisfy(p->assertThat(p.getId()).isEqualTo(person));
        denied=f.createPerson("owner-outside",f.data.equipment.data.controlId,owner);assertThat(denied.statusCode()).isEqualTo(403);
        assertThat(f.people(f.data.equipment.data.controlId)).containsExactlyInAnyOrderElementsOf(outside);
    }

    @Test @TestCaseId("TC-EQU-RESP-API-010")
    @Description("Служба пробує поставити відповідального окремому непозначеному майну. Запит відхилено, повні GET майна/контролю незмінні. Не визначає політику часткового прийняття змішаного списку.")
    public void serviceCannotSetResponsibleOnUnmarkedAsset(){
        long free=f.create("not-marked",false),control=f.create("control",true);var before=f.data.equipment.snapshots(List.of(free,control));
        var service=f.serviceActor(getPlaywrightSessionProvider());var r=f.responsible(List.of(free),f.remotePerson,service);
        f.data.equipment.assertUnchanged(before);assertThat(r.statusCode()).isIn(403,404);
    }

    @Test @TestCaseId("TC-EQU-RESP-API-001")
    @Description("Уточнення користувача 17.12.2026: UI відсіює сторонні ID до API; змішаний raw body може бути відхилений. Від selection [marked,unmarked] будуємо дозволений client payload {assetIds:[marked],employeeId}; 200, GET зміненої одиниці й незмінних unmarked/control. UI warning перевіряється окремо, не підмінюється API-тестом.")
    public void filteredSelectionUpdatesOnlyMarkedAsset(){
        long own=f.create("marked",true), free=f.create("unmarked",false), control=f.create("control",true);
        var unchanged=f.data.equipment.snapshots(List.of(free,control));
        var role=f.serviceActor(getPlaywrightSessionProvider());
        var selected=List.of(own,free);
        var eligible=selected.stream().filter(id->{
            var service=f.read(id).get("service");
            return service instanceof Map<?,?> s && ((Number)s.get("id")).longValue()==f.data.serviceA.getId();
        }).toList();
        assertThat(eligible).containsExactly(own);
        var r=f.responsible(eligible,f.remotePerson,role);
        f.data.equipment.assertUnchanged(unchanged);
        ok(r);f.assertPerson(own,"responsiblePerson",f.remotePerson);f.assertPerson(own,"currentAssignee",null);
    }

    @Test @TestCaseId("TC-EQU-RESP-API-002")
    @Description("Служба set→replace→clear відповідального з двох локацій. Тимчасове використання та контроль незмінні; кожна зміна підтверджена GET.")
    public void responsibleLifecyclePreservesTemporaryUse(){
        long id=f.create("lifecycle",true),control=f.create("control",true);var before=f.data.equipment.snapshots(List.of(control));
        ok(f.assign(id,UserRole.ADMIN));var assignment=f.read(id).get("currentAssignee");
        var role=f.serviceActor(getPlaywrightSessionProvider());
        for(Long person:Arrays.asList(f.remotePerson,f.localPerson,null)){
            ok(f.responsible(List.of(id),person,role));f.assertPerson(id,"responsiblePerson",person);
            assertThat(f.read(id).get("currentAssignee")).isEqualTo(assignment);f.data.equipment.assertUnchanged(before);
        }
    }

    @Test @TestCaseId("TC-EQU-RESP-API-003")
    @Description("Служба без equipment-assignment.update: прямі POST {assigneeId,note} і PUT return {note} дають рівно 403. Незмінний повний snapshot після обох відмов.")
    public void serviceCannotAssignOrReturnTemporaryUse(){
        long id=f.create("service-denied",true);var role=f.serviceActor(getPlaywrightSessionProvider());var before=f.read(id);
        var denied=f.assign(id,role);assertThat(f.read(id)).isEqualTo(before);assertThat(denied.statusCode()).isEqualTo(403);
        ok(f.assign(id,UserRole.ADMIN));before=f.read(id);
        denied=f.returnItem(id,role);assertThat(f.read(id)).isEqualTo(before);assertThat(denied.statusCode()).isEqualTo(403);
    }

    @Test @TestCaseId("TC-EQU-RESP-API-004")
    @Description("Керівник лише власної динамічної локації може видати/повернути майно без позначки; не може змінити відповідального або видати контрольної локації. GET після кожної дії.")
    public void locationOwnerCanUseUnmarkedButCannotChangeResponsible(){
        long own=f.create("owner-free",false),marked=f.create("owner-marked",true);
        long other=f.data.createEquipment("outside",1,true).getFirst();
        var before=f.data.equipment.snapshots(List.of(marked,other));var role=f.ownerActor(getPlaywrightSessionProvider());
        ok(f.assign(own,role));f.assertPerson(own,"currentAssignee",f.localPerson);f.assertPerson(own,"responsiblePerson",null);
        var denied=f.responsible(List.of(marked),f.localPerson,role);assertThat(denied.statusCode()).isEqualTo(403);
        denied=f.assign(other,role);assertThat(denied.statusCode()).isEqualTo(403);f.data.equipment.assertUnchanged(before);
        ok(f.returnItem(own,role));f.assertPerson(own,"currentAssignee",null);assertThat(f.read(own).get("status")).isEqualTo("AVAILABLE");
    }

    @Test @TestCaseId("TC-EQU-RESP-API-005")
    @Description("Уточнення користувача 17.12.2026: зняття позначки служби зберігає відповідального. Multipart edit зі snapshot з serviceId=null після встановлення обох осіб; GET підтверджує незмінність обох осіб, бізнес-полів та контролю.")
    public void removingServicePreservesBothPeople(){
        long id=f.create("unmark",true),control=f.create("control",true);ok(f.responsible(List.of(id),f.remotePerson,UserRole.ADMIN));ok(f.assign(id,UserRole.ADMIN));
        var before=f.read(id);var neighbor=f.data.equipment.snapshots(List.of(control));ok(f.data.editService(id,null,UserRole.ADMIN));
        assertThat(f.read(id).get("service")).isNull();assertThat(f.read(id).get("currentAssignee")).isEqualTo(before.get("currentAssignee"));
        f.data.equipment.assertUnchanged(neighbor);f.assertPerson(id,"responsiblePerson",f.remotePerson);
        var after=f.read(id);
        for(String field:List.of("responsiblePerson","currentAssignee","status","storage","provider"))
            assertThat(after.get(field)).as("Unmark preserves %s",field).isEqualTo(before.get(field));
    }

    @Test @TestCaseId("TC-EQU-RESP-API-006")
    @Description("POST send з реальним client payload: тимчасове використання блокує переміщення і списання. Return→send→receive; відповідальний лишається на новій локації. GET та контроль.")
    public void returnAllowsRelocationAndKeepsResponsible(){
        long id=f.create("transfer",true),control=f.create("control",true);ok(f.responsible(List.of(id),f.remotePerson,UserRole.ADMIN));ok(f.assign(id,UserRole.ADMIN));
        var before=f.read(id);var neighbor=f.data.equipment.snapshots(List.of(control));
        var body=com.erp.models.request.EquipmentRelocationSendRequest.builder().fromStorageId(f.data.equipment.data.targetId)
                .toStorageId(f.data.equipment.data.controlId).equipmentIds(List.of(id)).date(java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")))
                .description(f.data.equipment.data.marker).sendingPersonName("Autotest").sendingPersonRank("Сержант")
                .receivingPersonName("Autotest receiver").receivingPersonRank("Лейтенант").build();
        var blocked=apiExecutor.execute(EQUIPMENT_RELOCATION_POST_SEND,UserRole.ADMIN,body);
        // Track an unexpected success before asserting so cleanup also owns defect-side effects.
        if(blocked.statusCode()>=200&&blocked.statusCode()<300)f.data.trackOwnedTransfer(blocked.jsonPath().getLong("id"),f.data.equipment.data.targetId,f.data.equipment.data.controlId,id);
        EquipmentResponsibilityFixture.evidence("Blocked movement",blocked);
        assertThat(blocked.statusCode()).isEqualTo(400);assertThat(f.read(id)).isEqualTo(before);
        blocked=apiExecutor.execute(EQUIPMENT_PUT_STATUS,UserRole.ADMIN,Map.of("status","RETIRED","comment",f.data.equipment.data.marker),id);
        assertThat(blocked.statusCode()).isEqualTo(400);assertThat(f.read(id)).isEqualTo(before);
        ok(f.returnItem(id,UserRole.ADMIN));
        var sent=f.data.sendToService(id,f.data.equipment.data.targetId,f.data.equipment.data.controlId);
        f.data.receiveTransfer(((Number)sent.get("id")).longValue(),f.data.equipment.data.targetId,f.data.equipment.data.controlId);
        assertThat(((Number)((Map<?,?>)f.read(id).get("storage")).get("id")).longValue()).isEqualTo(f.data.equipment.data.controlId);
        f.assertPerson(id,"responsiblePerson",f.remotePerson);f.assertPerson(id,"currentAssignee",null);f.data.equipment.assertUnchanged(neighbor);
    }

    @Test @TestCaseId("TC-EQU-RESP-API-007")
    @Description("Служба бачить активних працівників усіх локацій з ID локації. noResponsible/unassigned і responsibleId/assigneeId незалежно фільтрують дві одиниці.")
    public void candidatesAndIndependentFilters(){
        long assigned=f.create("filter-assigned",true),empty=f.create("filter-empty",true);ok(f.responsible(List.of(assigned),f.remotePerson,UserRole.ADMIN));ok(f.assign(assigned,UserRole.ADMIN));
        var role=f.serviceActor(getPlaywrightSessionProvider());
        var candidates=apiExecutor.executeWithQueryParams(SERVICE_RESPONSIBLE_CANDIDATES,role,Map.of("name",f.data.equipment.data.marker,"size",100),f.data.serviceA.getId());ok(candidates);
        EquipmentResponsibilityFixture.evidence("Candidates with locations",candidates);
        List<Map<String,Object>> people=candidates.jsonPath().getList("content");
        assertThat(people).anySatisfy(p->{assertThat(((Number)p.get("id")).longValue()).isEqualTo(f.remotePerson);assertThat(p.get("storages").toString()).contains(f.data.equipment.data.controlId.toString());});
        for(var filter:List.of(Map.<String,Object>of("responsibleId",f.remotePerson),Map.<String,Object>of("assigneeId",f.localPerson),Map.<String,Object>of("noResponsible",true),Map.<String,Object>of("unassigned",true))){
            var r=apiExecutor.executeWithQueryParams(SERVICE_EQUIPMENT_ASSETS,role,filter,f.data.serviceA.getId());ok(r);EquipmentResponsibilityFixture.evidence("Filtered assets "+filter,r);
            assertThat(r.jsonPath().getList("content.id",Long.class)).containsExactly(filter.containsKey("noResponsible")||filter.containsKey("unassigned")?empty:assigned);
        }
    }

    private record Attempt(long start,long end,int status){}
    @Test @TestCaseId("TC-EQU-RESP-API-008")
    @Description("Два payload від одного AVAILABLE snapshot: responsible та assignment через barrier, прогріті сесії; overlap HTTP, незалежне збереження обох полів і контроль. Не доводить overlap транзакцій БД.")
    public void concurrentIndependentFieldsDoNotLoseUpdates()throws Exception{
        long id=f.create("race",true),control=f.create("control",true);var before=f.data.equipment.snapshots(List.of(control));apiExecutor.sessionCookies(UserRole.ADMIN);
        var barrier=new CyclicBarrier(2);var pool=Executors.newFixedThreadPool(2);
        try{
            Callable<Attempt> responsible=()->{barrier.await(10,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.responsible(List.of(id),f.remotePerson,UserRole.ADMIN);return new Attempt(start,System.nanoTime(),r.statusCode());};
            Callable<Attempt> temporary=()->{barrier.await(10,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.assign(id,UserRole.ADMIN);return new Attempt(start,System.nanoTime(),r.statusCode());};
            var a=pool.submit(responsible);var b=pool.submit(temporary);var ra=a.get(45,TimeUnit.SECONDS);var rb=b.get(45,TimeUnit.SECONDS);
            Allure.addAttachment("Concurrent HTTP intervals",ra+"\n"+rb);
            assertThat(Math.max(ra.start,rb.start)).isLessThan(Math.min(ra.end,rb.end));
            f.data.equipment.assertUnchanged(before);assertThat(ra.status).isEqualTo(200);assertThat(rb.status).isEqualTo(200);
            f.assertPerson(id,"responsiblePerson",f.remotePerson);f.assertPerson(id,"currentAssignee",f.localPerson);
        }finally{pool.shutdownNow();assertThat(pool.awaitTermination(10,TimeUnit.SECONDS)).isTrue();}
    }
}
