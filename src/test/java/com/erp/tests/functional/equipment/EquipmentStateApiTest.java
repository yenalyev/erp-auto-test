package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import com.erp.enums.UserRole;
import com.erp.fixtures.EquipmentStateFixture;
import com.erp.tests.functional.BaseFunctionalTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
import java.util.*;
import java.util.concurrent.*;
import static com.erp.fixtures.EquipmentServiceRequestFixture.ok;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Equipment") @Feature("CPMA-1290 — Стани майна служби")
public class EquipmentStateApiTest extends BaseFunctionalTest {
    private EquipmentStateFixture f;
    @BeforeMethod(alwaysRun=true) public void arrange(){f=new EquipmentStateFixture(testContext,apiExecutor);f.prepare();}
    @AfterMethod(alwaysRun=true) public void cleanup(){if(f!=null)f.cleanup();}
    private void state(long id,String expected){assertThat(f.read(id).get("state")).as("Persisted business state %s",id).isEqualTo(expected);}

    @Test @TestCaseId("TC-EQS-API-001")
    @Description("AC01/04: real send/receive snapshots, computed states, exact state filters, route endpoints and unchanged sibling.")
    public void stockTransitReceiptAndIssuedFilters(){
        long id=f.create("flow"),control=f.create("control");var before=f.read(control);
        f.stock(id);state(id,"IN_STOCK");assertThat(f.filtered("IN_STOCK")).containsExactly(id);
        assertThat(f.assets("STOCK")).containsExactly(id);
        long move=f.send(id,f.service(),f.target());state(id,"IN_TRANSIT");
        var route=(Map<?,?>)f.read(id).get("route");
        assertThat(((Map<?,?>)route.get("from")).get("id").toString()).isEqualTo(""+f.service());
        assertThat(((Map<?,?>)route.get("to")).get("id").toString()).isEqualTo(""+f.target());
        assertThat(f.filtered("IN_STOCK")).doesNotContain(id);assertThat(f.filtered("ISSUED")).doesNotContain(id);
        assertThat(f.filtered("IN_TRANSIT")).containsExactly(id);
        f.receive(move,f.service(),f.target());state(id,"ISSUED");assertThat(f.read(id).get("route")).isNull();
        assertThat(f.filtered("ISSUED")).containsExactlyInAnyOrder(id,control);assertThat(f.assets("ISSUED")).contains(id,control);
        assertThat(f.read(control)).isEqualTo(before);
    }
    @DataProvider public Object[][] places(){return new Object[][]{{false},{true}};}
    @Test(dataProvider="places") @TestCaseId("TC-EQS-API-002")
    public void repairRetireAndRestoreKeepPlace(boolean atService){
        long id=f.create("lifecycle"),control=f.create("control");var before=f.read(control);
        if(atService)f.stock(id);var initial=f.read(id);String available=atService?"IN_STOCK":"ISSUED";
        for(String target:List.of("IN_REPAIR","AVAILABLE","RETIRED","AVAILABLE")){
            Allure.step("Transition to "+target,()->f.status(id,target));state(id,"AVAILABLE".equals(target)?available:target);
            assertThat(f.read(id).get("storage")).isEqualTo(initial.get("storage"));
            assertThat(f.read(id).get("service")).isEqualTo(initial.get("service"));
            assertThat(f.filtered("AVAILABLE".equals(target)?available:target)).contains(id);
            assertThat(f.read(control)).isEqualTo(before);
        }
    }
    @Test @TestCaseId("TC-EQS-API-003")
    public void kitRepairRequiresTakingPartOut(){
        long part=f.create("part"),other=f.create("other"),control=f.create("control"),kit=f.kit(List.of(part,other));
        var before=f.read(control);var kitBefore=f.read(kit);var partBefore=f.read(part);var history=f.history(part);
        assertThat(f.status(part,"IN_REPAIR",UserRole.ADMIN).statusCode()).isEqualTo(400);
        assertThat(f.read(part)).isEqualTo(partBefore);assertThat(f.read(kit)).isEqualTo(kitBefore);assertThat(f.history(part)).isEqualTo(history);
        f.status(kit,"IN_REPAIR");for(long id:List.of(kit,part,other))state(id,"IN_REPAIR");
        f.status(kit,"AVAILABLE");for(long id:List.of(kit,part,other))state(id,"ISSUED");
        f.takeOut(kit,part);assertThat(f.read(part).get("kitId")).isNull();f.status(part,"IN_REPAIR");
        state(part,"IN_REPAIR");state(kit,"ISSUED");state(other,"ISSUED");
        assertThat(f.read(control)).isEqualTo(before);
    }
    @Test @TestCaseId("TC-EQS-API-004")
    public void anonymousCannotChangeState(){
        long id=f.create("anonymous"),control=f.create("control");var before=f.read(id);var sibling=f.read(control);var history=f.history(id);
        assertThat(f.status(id,"IN_REPAIR",UserRole.ANONYMOUS).statusCode()).isIn(401,403);
        assertThat(f.read(id)).isEqualTo(before);assertThat(f.read(control)).isEqualTo(sibling);assertThat(f.history(id)).isEqualTo(history);
        var actor=f.data.actor(getPlaywrightSessionProvider(),f.source(),true,UserRole.DYNAMIC_LOCATION_OWNER);
        f.data.verifyLastActorPermissions(f.source(),false,"equipment.update");
        assertThat(f.status(id,"IN_REPAIR",actor).statusCode()).isEqualTo(403);
        assertThat(f.read(id)).isEqualTo(before);assertThat(f.read(control)).isEqualTo(sibling);assertThat(f.history(id)).isEqualTo(history);
    }
    @Test @TestCaseId("TC-EQS-API-005")
    @Description("Two warm clients from the same kit snapshot; barrier and timing prove client overlap only. Included part repair is forbidden, whole kit repair succeeds; all included units have one state.")
    public void concurrentKitAndPartRepairStayUniform() throws Exception {
        long part=f.create("race-part"),other=f.create("race-other"),control=f.create("control"),kit=f.kit(List.of(part,other));
        var sibling=f.read(control);state(kit,"ISSUED");state(part,"ISSUED");
        var barrier=new CyclicBarrier(2);long[][] times=new long[2][2];List<Integer> statuses;
        try(var pool=Executors.newFixedThreadPool(2)){
            List<Future<Integer>> futures=new ArrayList<>();long[] ids={kit,part};
            for(int i=0;i<2;i++){int n=i;futures.add(pool.submit(()->{barrier.await(15,TimeUnit.SECONDS);times[n][0]=System.nanoTime();
                try{return f.status(ids[n],"IN_REPAIR",UserRole.ADMIN).statusCode();}finally{times[n][1]=System.nanoTime();}}));}
            statuses=List.of(futures.get(0).get(60,TimeUnit.SECONDS),futures.get(1).get(60,TimeUnit.SECONDS));
        }
        Allure.addAttachment("Concurrent kit repair intervals and statuses",Arrays.deepToString(times)+"; "+statuses);
        assertThat(Math.max(times[0][0],times[1][0])).isLessThan(Math.min(times[0][1],times[1][1]));
        assertThat(statuses).containsExactly(200,400);for(long id:List.of(kit,part,other))state(id,"IN_REPAIR");
        assertThat(f.read(control)).isEqualTo(sibling);
    }
}
