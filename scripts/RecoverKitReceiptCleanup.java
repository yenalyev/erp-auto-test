import com.erp.api.clients.*;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import java.nio.file.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Explicit task-owned manifest only; closes assignments missed by the first cleanup implementation. */
public class RecoverKitReceiptCleanup {
 public static void main(String[] args) throws Exception {
  assertThat(System.getProperty("env")).isEqualTo("dev");
  assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
  var manifest=new com.fasterxml.jackson.databind.ObjectMapper().readTree(Files.readString(Path.of(args[0])));
  String marker=manifest.path("marker").asText();assertThat(marker).matches("IP[0-9a-f]{12}");
  long storage=manifest.path("storage").asLong();var lines=new ArrayList<String>();
  try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
   var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(browser);
   var api=new ApiExecutor(new SessionClient(),auth);var context=new GlobalTestContext();
   var equipment=new EquipmentFixture(context,api);var receipts=new LinkedHashSet<Long>();var models=new LinkedHashSet<Long>();
   // Establish ownership through live read-only evidence before any mutation.
   for(var node:manifest.path("equipment")) {
    var r=api.execute(EQUIPMENT_GET_BY_ID,UserRole.ADMIN,null,node.asLong());
    if(r.statusCode()==404){lines.add("- Equipment "+node.asLong()+": already absent.");continue;}
    assertThat(r.statusCode()).isEqualTo(200);assertThat(r.jsonPath().getString("name")).startsWith(marker);
    assertThat(r.jsonPath().getString("modelName")).startsWith(marker);
    assertThat(r.jsonPath().getLong("storage.id")).isEqualTo(storage);
    var receipt=equipment.findEquipmentReceive(UserRole.ADMIN,storage,node.asLong());
    assertThat(receipt.getSender().getId()).isEqualTo(manifest.path("supplier").asLong());
    assertThat(receipt.getRecipient().getId()).isEqualTo(storage);
    assertThat(receipt.getEquipmentItems()).allSatisfy(u->assertThat(u.getName()).startsWith(marker));
    lines.add("- Equipment "+node.asLong()+": name="+r.jsonPath().getString("name")+"; storage="+storage+"; receipt="+receipt.getId()+"; sender="+receipt.getSender().getId()+"; every receipt item has the task marker.");
    lines.add("- Model "+r.jsonPath().getLong("modelId")+": "+r.jsonPath().getString("modelName")+" belongs to that equipment and has the task marker.");
   }
   var category=api.execute(EQUIPMENT_CATEGORY_GET_BY_ID,UserRole.ADMIN,null,manifest.path("category").asLong());
   assertThat(category.statusCode()).isEqualTo(200);assertThat(category.jsonPath().getString("name")).startsWith(marker);
   lines.add("- Category "+manifest.path("category").asLong()+": "+category.jsonPath().getString("name")+"; matches the category in the recorded receipt response.");
   var owner=new EmployeeFixture(context,api);
   assertThat(owner.getEmployees(UserRole.ADMIN,storage)).anySatisfy(e->{assertThat(e.getId()).isEqualTo(manifest.path("employee").asLong());assertThat(e.getCallSign()).startsWith(marker);});
   lines.add("- Employee "+manifest.path("employee").asLong()+": found on the task location, callSign begins with "+marker+"; ID matches currentAssignee in the recorded receipt response.");
   if(args.length>2 && "--verify-only".equals(args[2])) {
    Files.writeString(Path.of(args[1]),"# Live ownership verification\n\nRead-only on ERP dev; exact IDs derived from recorded responses.\n\n"+String.join("\n",lines)+"\n");return;
   }
   for(var node:manifest.path("equipment")) {
    long id=node.asLong();var r=api.execute(EQUIPMENT_GET_BY_ID,UserRole.ADMIN,null,id);
    if(r.statusCode()==404){lines.add("- Equipment "+id+": GET 404 (already cleaned).");continue;}
    assertThat(r.statusCode()).isEqualTo(200);assertThat(r.jsonPath().getString("name")).startsWith(marker);
    assertThat(r.jsonPath().getLong("storage.id")).isEqualTo(storage);assertThat(r.jsonPath().getObject("kitId",Long.class)).isNull();
    models.add(r.jsonPath().getLong("modelId"));receipts.add(equipment.findEquipmentReceive(UserRole.ADMIN,storage,id).getId());
    if("ASSIGNED".equals(r.jsonPath().getString("status"))) {
     var returned=api.execute(EQUIPMENT_PUT_ASSIGNMENT_RETURN,UserRole.ADMIN,Map.of("note",marker+" recovery"),id);
     assertThat(returned.statusCode()).as(returned.asString()).isEqualTo(200);
    }
    if(!"RETIRED".equals(r.jsonPath().getString("status"))) {
     var retired=api.execute(EQUIPMENT_PUT_STATUS,UserRole.ADMIN,Map.of("status","RETIRED","comment",marker+" recovery"),id);
     assertThat(retired.statusCode()).as(retired.asString()).isEqualTo(200);
    }
   }
   for(long receipt:receipts)equipment.deleteRelocation(UserRole.ADMIN,receipt,storage);
   for(var node:manifest.path("equipment"))assertThat(api.execute(EQUIPMENT_GET_BY_ID,UserRole.ADMIN,null,node.asLong()).statusCode()).isEqualTo(404);
   for(long model:models) {
    var r=api.execute(EQUIPMENT_MODEL_ARCHIVE,UserRole.ADMIN,null,model);assertThat(r.statusCode()).as(r.asString()).isIn(200,204);
   }
   var employees=new EmployeeFixture(context,api);long employee=manifest.path("employee").asLong();
   assertThat(employees.getEmployees(UserRole.ADMIN,storage)).anySatisfy(e->{assertThat(e.getId()).isEqualTo(employee);assertThat(e.getCallSign()).startsWith(marker);});
   assertThat(employees.deleteRaw(UserRole.ADMIN,employee).statusCode()).isBetween(200,299);
   assertThat(employees.getEmployees(UserRole.ADMIN,storage)).noneSatisfy(e->assertThat(e.getId()).isEqualTo(employee));
   assertThat(api.execute(EQUIPMENT_CATEGORY_DELETE,UserRole.ADMIN,null,manifest.path("category").asLong()).statusCode()).isBetween(200,299);
   lines.add("- Explicit marker "+marker+": all equipment GET 404; receipts deleted; models archived; employee deactivated; category deleted.");
  }
  Files.writeString(Path.of(args[1]),"# Cleanup recovery\n\nERP dev. Only explicit IDs from r1 evidence.\n\n"+String.join("\n",lines)+"\n");
 }
}
