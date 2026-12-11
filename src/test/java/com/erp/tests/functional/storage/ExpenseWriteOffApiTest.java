package com.erp.tests.functional.storage;

import com.erp.annotations.TestCaseId;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.*;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.XlsxWorkbookReader;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Inventory") @Feature("REQ-WMS-EXPENSE — Списання витрат")
public class ExpenseWriteOffApiTest extends BaseFunctionalTest {
    private ExpenseWriteOffFixture f;
    @BeforeClass(alwaysRun=true) public void prepareExpense() { f=new ExpenseWriteOffFixture(testContext,apiExecutor);f.prepare(); }
    @AfterClass(alwaysRun=true) public void cleanupExpense() { if(f!=null) f.cleanup(); }

    @Test @TestCaseId("TC-EXP-API-001")
    @Description("Client multipart request(date,storageId,description,workerQty,durationInHours,resources), JSON PUT snapshot. Repeated GET and exact A/control deltas; full-stock edit includes own previous debit.")
    public void lifecycleRoundTrip() {
        var body=f.body(2.5);body.put("resources",List.of(ExpenseWriteOffFixture.line(f.raw.getId(),2.5),ExpenseWriteOffFixture.line(f.second.getId(),1.25)));
        long id=f.create(body);
        try {
            Allure.step("Repeated GET preserves work and exact stock",()->{
                var r=f.get(id,f.a.getId());assertThat(r.statusCode()).isEqualTo(200);
                assertThat(r.jsonPath().getString("description")).isEqualTo(body.get("description"));
                assertThat(r.jsonPath().getString("date")).isEqualTo(ExpenseWriteOffFixture.today());
                assertThat(r.jsonPath().getInt("workerQty")).isEqualTo(3);
                assertThat(r.jsonPath().getDouble("durationInHours")).isEqualTo(.5);
                assertThat(r.jsonPath().getDouble("laborHours")).isEqualTo(1.5);
                assertThat(r.jsonPath().getString("createdBy")).isNotBlank();assertThat(r.jsonPath().getString("createdAt")).isNotBlank();
                assertThat(r.jsonPath().getList("resources.resourceId",Long.class)).containsExactlyInAnyOrder(f.raw.getId(),f.second.getId());f.assertStock(7.5,3.75);
            });
            var edit=f.body(10);edit.put("description",f.marker+" edited");
            assertThat(f.update(id,edit).statusCode()).isEqualTo(200);f.assertStock(0,5);
            assertThat(f.get(id,f.a.getId()).jsonPath().getString("description")).isEqualTo(edit.get("description"));
            assertThat(f.get(id,f.a.getId()).jsonPath().getString("updatedBy")).isNotBlank();
            edit.put("resources",List.of(ExpenseWriteOffFixture.line(f.raw.getId(),10.5)));
            assertThat(f.update(id,edit).statusCode()).isIn(400,409);f.assertStock(0,5);
        } finally { f.remove(id,f.a.getId()); }f.assertBaseline();
    }

    @Test @TestCaseId("TC-EXP-API-002")
    public void invalidRequestsAreAtomic() {
        List<Map<String,Object>> invalid=new ArrayList<>();
        for(String field:List.of("description","workerQty","durationInHours","resources")) { var b=f.body(1);b.remove(field);invalid.add(b); }
        for(Object value:List.of("","   ")) {var b=f.body(1);b.put("description",value);invalid.add(b);}
        for(double h:new double[]{0,-.5,.25}) {var b=f.body(1);b.put("durationInHours",h);invalid.add(b);}
        var noPeople=f.body(1);noPeople.put("workerQty",0);invalid.add(noPeople);
        var noLines=f.body(1);noLines.put("resources",List.of());invalid.add(noLines);
        for(double amount:new double[]{0,-1,10.5}) invalid.add(f.body(amount));
        var multi=f.body(1);multi.put("resources",List.of(ExpenseWriteOffFixture.line(f.raw.getId(),1),ExpenseWriteOffFixture.line(f.second.getId(),6)));invalid.add(multi);
        var before=f.ids(Map.of());var batches=f.batches();
        for(var body:invalid) Allure.step("Reject invalid request atomically: "+body,()->{
            var r=f.post(UserRole.ADMIN,body);assertThat(r.statusCode()).as(r.asString()).isIn(400,409);
            assertThat(r.jsonPath().getList("errors")).isNotEmpty();f.assertBaseline();assertThat(f.ids(Map.of())).containsExactlyElementsOf(before);assertThat(f.batches()).isEqualTo(batches);
        });
    }

    @Test @TestCaseId("TC-EXP-API-003")
    public void fifoRestoresOriginalBatches() {
        var before=f.batches();assertThat(before.values()).containsExactlyInAnyOrder(6d,4d);
        long id=f.create(f.body(7));
        try {
            var taken=f.get(id,f.a.getId()).jsonPath().getList("resources[0].batches",Map.class);
            assertThat(taken).hasSize(2);Map<String,Double> expected=new LinkedHashMap<>();
            before.forEach((uuid,amount)->expected.put(uuid,amount==6?6d:1d));
            for(var row:taken) {assertThat(row.get("selection")).isEqualTo("FIFO");assertThat(((Number)row.get("amount")).doubleValue()).isEqualTo(expected.get(row.get("batchUuid")));}
            f.assertStock(3,5);
        } finally {f.remove(id,f.a.getId());}assertThat(f.batches()).isEqualTo(before);f.assertBaseline();
    }

    @Test @TestCaseId("TC-EXP-API-004")
    public void combinedFiltersAndExport() {
        var body=f.body(2);body.put("description",f.marker+" needle");long id=f.create(body);
        var other=f.body(1);other.put("description",f.marker+" excluded");long sibling=f.create(other);
        try {
            Map<String,Object> filters=new LinkedHashMap<>(Map.of("description","needle","resourceName",f.raw.getName(),"categoryIds",f.raw.getCategory().getId(),"fromDate",ExpenseWriteOffFixture.today(),"toDate",ExpenseWriteOffFixture.today()));
            assertThat(f.ids(filters)).containsExactly(id);var r=f.list(filters);
            assertThat(r.jsonPath().getLong("statistics.writeOffEventsAmount")).isEqualTo(1);
            assertThat(r.jsonPath().getLong("statistics.resourcesAmount")).isEqualTo(1);
            assertThat(r.jsonPath().getDouble("statistics.laborHours")).isEqualTo(1.5);
            filters.put("description",f.marker);filters.put("size",1);filters.put("page",0);var first=f.ids(filters);filters.put("page",1);var second=f.ids(filters);
            assertThat(first).hasSize(1);assertThat(second).hasSize(1);assertThat(first).doesNotContainAnyElementsOf(second);
            assertThat(new HashSet<>(List.of(first.getFirst(),second.getFirst()))).containsExactlyInAnyOrder(id,sibling);
            filters.remove("size");filters.remove("page");filters.put("description","needle");filters.put("parentStorageId",f.a.getId());
            var excel=apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EXPENSE_WRITE_OFF_EXPORT,UserRole.ADMIN,filters);
            assertThat(excel.statusCode()).isEqualTo(200);var rows=XlsxWorkbookReader.sheets(excel.asByteArray(),Locale.ROOT).values().iterator().next();assertThat(rows).hasSize(2);
            assertThat(rows.get(1)).contains(String.valueOf(id),f.a.getName(),f.marker+" needle",f.raw.getName(),"2","1.5");
            assertThat(rows.toString()).doesNotContain(f.marker+" excluded");
            filters.put("description","missing-"+f.marker);assertThat(f.ids(filters)).isEmpty();
            assertThat(f.list(filters).jsonPath().getDouble("statistics.laborHours")).isZero();f.assertStock(7,5);
        } finally {f.remove(id,f.a.getId());f.remove(sibling,f.a.getId());}f.assertBaseline();
    }

    @Test @TestCaseId("TC-EXP-API-005")
    public void locationAndPermissionIsolation() {
        long id=f.create(f.body(1));UserFixture users=new UserFixture(testContext,apiExecutor);
        try {
            assertThat(f.get(id,f.b.getId()).statusCode()).isIn(403,404);assertThat(f.delete(id,f.b.getId()).statusCode()).isIn(403,404);
            var wrong=f.body(1);wrong.put("storageId",f.b.getId());assertThat(f.update(id,wrong).statusCode()).isIn(403,404);
            var actor=users.createPermissionActor(getPlaywrightSessionProvider(),List.of(),List.of());
            new AccessFixture(testContext,apiExecutor).ensureGrants(actor.userId(),List.of(),List.of("location.read","inventory.read","resource.read"),com.erp.models.access.GrantScopeKind.LOCATION,f.a.getId());
            apiExecutor.setSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR,actor.username(),actor.password());
            assertThat(new AccessFixture(testContext,apiExecutor).hasEffectivePermission(actor.userId(),"expense-write-off.read",f.a.getId())).isFalse();
            assertThat(apiExecutor.executeWithQueryParams(ApiEndpointDefinition.EXPENSE_WRITE_OFF_GET,UserRole.DYNAMIC_GLOBAL_ACTOR,Map.of("storageId",f.a.getId()),id).statusCode()).isEqualTo(403);
            assertThat(f.post(UserRole.DYNAMIC_GLOBAL_ACTOR,f.body(1)).statusCode()).isEqualTo(403);f.assertStock(9,5);
        } finally {apiExecutor.restoreDefaultSessionForRole(UserRole.DYNAMIC_GLOBAL_ACTOR);users.deactivateTrackedUsers();f.remove(id,f.a.getId());}f.assertBaseline();
    }

    private record Window(long start,long end,int status,Long id) {}
    @Test @TestCaseId("TC-EXP-API-007")
    @Description("Concurrent PUTs replay one initial write-off snapshot. Final GET must be one whole request and stock=10-final amount. Concurrent DELETE must restore exactly once; warmed auth and barrier, measured client overlap.")
    public void concurrentEditsAndDeletes() throws Exception {
        long id=f.create(f.body(1));apiExecutor.sessionCookies(UserRole.ADMIN);
        try {
            var one=f.body(2);one.put("description",f.marker+" edit-one");
            var two=f.body(7);two.put("description",f.marker+" edit-two");
            var edits=race(()->f.update(id,one),()->f.update(id,two));
            assertThat(edits).allSatisfy(w->assertThat(w.status).isIn(200,409));assertThat(edits.stream().filter(w->w.status==200).count()).isGreaterThanOrEqualTo(1);
            var saved=f.get(id,f.a.getId());assertThat(saved.statusCode()).isEqualTo(200);
            double amount=saved.jsonPath().getDouble("resources[0].amount");assertThat(amount).isIn(2d,7d);
            assertThat(saved.jsonPath().getString("description")).isEqualTo(amount==2?one.get("description"):two.get("description"));
            f.assertStock(10-amount,5);
            var deletes=race(()->f.delete(id,f.a.getId()),()->f.delete(id,f.a.getId()));
            assertThat(deletes).allSatisfy(w->assertThat(w.status).isIn(200,204,404,409));
            f.verifyDeleted(id,f.a.getId());f.assertBaseline();
        } finally {if(f.get(id,f.a.getId()).statusCode()==200) f.remove(id,f.a.getId());}
    }
    private List<Window> race(Callable<Response> one,Callable<Response> two) throws Exception {
        var pool=Executors.newFixedThreadPool(2);var barrier=new CyclicBarrier(2);
        try {
            List<Future<Window>> pending=new ArrayList<>();
            for(var action:List.of(one,two)) pending.add(pool.submit(()->{
                barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();var r=action.call();return new Window(start,System.nanoTime(),r.statusCode(),null);
            }));
            List<Window> windows=new ArrayList<>();for(var call:pending) windows.add(call.get(60,TimeUnit.SECONDS));
            Allure.addAttachment("Concurrent client windows",windows.toString());
            assertThat(Math.max(windows.get(0).start,windows.get(1).start)).isLessThan(Math.min(windows.get(0).end,windows.get(1).end));return windows;
        } finally {pool.shutdown();assertThat(pool.awaitTermination(70,TimeUnit.SECONDS)).isTrue();}
    }
    @Test @TestCaseId("TC-EXP-API-006")
    @Description("Two warmed clients released by barrier from the same stock snapshot; actual client overlap recorded. Does not prove DB transaction overlap. Compatible and conflicting creates; all accepted IDs tracked for cleanup.")
    public void concurrentConflictingAndCompatibleCreates() throws Exception {
        apiExecutor.sessionCookies(UserRole.ADMIN);
        for(double amount:new double[]{2,7}) {
            var beforeIds=f.ids(Map.of());var one=f.body(amount);var two=f.body(amount);two.put("description",f.marker+" concurrent-two");
            var pool=Executors.newFixedThreadPool(2);var barrier=new CyclicBarrier(2);List<Window> windows=new ArrayList<>();
            try {
                List<Future<Window>> calls=new ArrayList<>();for(var payload:List.of(one,two)) calls.add(pool.submit(()->{
                    barrier.await(15,TimeUnit.SECONDS);long start=System.nanoTime();var r=f.post(UserRole.ADMIN,payload);long end=System.nanoTime();
                    return new Window(start,end,r.statusCode(),r.statusCode()==200?r.jsonPath().getLong("id"):null);
                }));
                for(var call:calls) windows.add(call.get(60,TimeUnit.SECONDS));
                Allure.addAttachment("Concurrent client windows",windows.toString());
                assertThat(Math.max(windows.get(0).start,windows.get(1).start)).isLessThan(Math.min(windows.get(0).end,windows.get(1).end));
                var accepted=windows.stream().filter(w->w.status==200).toList();assertThat(accepted).hasSize(amount==2?2:1);
                assertThat(windows).allSatisfy(w->assertThat(w.status).isIn(200,400,409));
                assertThat(accepted.stream().map(Window::id).toList()).doesNotHaveDuplicates();
                for(var w:accepted) {var r=f.get(w.id,f.a.getId());assertThat(r.statusCode()).isEqualTo(200);assertThat(r.jsonPath().getDouble("resources[0].amount")).isEqualTo(amount);}
                f.assertStock(10-amount*accepted.size(),5);
                var after=f.ids(Map.of());assertThat(after).containsAll(beforeIds).hasSize(beforeIds.size()+accepted.size());
            } finally {
                pool.shutdown();assertThat(pool.awaitTermination(70,TimeUnit.SECONDS)).isTrue();
                for(long id:f.ids(Map.of())) if(!beforeIds.contains(id)) f.remove(id,f.a.getId());
            }f.assertBaseline();
        }
    }
}
