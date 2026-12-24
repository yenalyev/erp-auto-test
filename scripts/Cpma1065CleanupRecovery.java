import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.RelocationResponse;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Cleanup only exact successful POST response IDs/names in the preserved ownership manifest. */
public class Cpma1065CleanupRecovery {
 public static void main(String[] args) throws Exception {
  assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
  var manifest=new ObjectMapper().readTree(Files.readString(Path.of(args[0])));
  var evidence=new StringBuilder("# Exact r2/r3 ownership cleanup and readback\n\n");
  var errors=new ArrayList<String>();
  try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
   var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(browser);
   var api=new ApiExecutor(new SessionClient(),auth);var context=new GlobalTestContext();
   var storages=new StorageFixture(context,api);var resources=new ResourceFixture(context,api);
   var inventory=new InventoryFixture(context,api);var relocations=new RelocationFixture(context,api);
   var maps=new TechnologicalMapFixture(context,api);
   var owned=new HashMap<Long,JsonNode>();
   for(var item:manifest.get("locations")) {
    long id=item.get("id").asLong();owned.put(id,item);
    assertThat(storages.getById(UserRole.ADMIN,id).getName()).isEqualTo(item.get("name").asText());
   }
   for(var item:manifest.get("resources"))
    assertThat(resources.getById(UserRole.ADMIN,item.get("id").asLong()).getName()).isEqualTo(item.get("name").asText());
   var movementIds=new ArrayList<Long>();
   for(var item:manifest.get("movements")) movementIds.add(item.get("id").asLong());
   var journal=api.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,UserRole.ADMIN,Map.of("ids",movementIds,"size",100));
   assertThat(journal.statusCode()).isEqualTo(200);
   var states=new HashMap<Long,String>();
   for(var row:new ObjectMapper().readTree(journal.asString()).path("content")) states.put(row.get("id").asLong(),row.path("state").asText());
   for(var item:manifest.get("movements")) attempt(()->{
    long id=item.get("id").asLong(),recipient=item.path("recipient").path("id").asLong();
    assertThat(states).containsKey(id);
    var state=states.get(id);
    if(state.equals("CREATED")) {
     assertThat(owned).containsKey(recipient);
     assertThat(relocations.resolve(UserRole.ADMIN,id,recipient,RelocationState.FINISHED).getState()).isEqualTo(RelocationState.FINISHED);
     state="FINISHED";
    }
    assertThat(state).isIn("FINISHED","AUTO_FINISHED","RETURNED");
    evidence.append("- Movement ").append(id).append(": ").append(state).append(" confirmed by exact IDs journal.\n");
   },errors);
   for(var item:manifest.get("maps")) attempt(()->{
    long id=item.get("id").asLong(),sender=item.path("storages").get(0).get("id").asLong();
    assertThat(owned).containsKey(sender);
    var saved=api.execute(ApiEndpointDefinition.TECH_MAP_GET_BY_ID,UserRole.ADMIN,null,id,sender);
    assertThat(saved.statusCode()).isEqualTo(200);
    assertThat(saved.jsonPath().getString("name")).isEqualTo(item.get("name").asText());
    var active=maps.getActiveTechMapsByName(sender,UserRole.ADMIN,item.get("name").asText());
    if(active.stream().anyMatch(m->m.getId()==id)) assertThat(maps.deactivateTechMap(UserRole.ADMIN,id,sender).statusCode()).isEqualTo(200);
    assertThat(maps.getActiveTechMapsByName(sender,UserRole.ADMIN,item.get("name").asText())).noneMatch(m->m.getId()==id);
    evidence.append("- Map ").append(id).append(": absent from active list after cleanup.\n");
   },errors);
   var ordered=new ArrayList<>(owned.keySet());ordered.sort(Comparator.comparingInt((Long id)->depth(id,owned)).reversed());
   for(long id:ordered) attempt(()->{
    if(Boolean.TRUE.equals(storages.getById(UserRole.ADMIN,id).getActive())) {
     inventory.clearStock(id);
     var response=storages.deactivate(UserRole.ADMIN,id);
     assertThat(response.statusCode()).as("archive %s: %s",id,response.asString()).isIn(200,204);
    }
    assertThat(storages.getById(UserRole.ADMIN,id).getActive()).isFalse();
    evidence.append("- Location ").append(id).append(": active=false confirmed by GET.\n");
   },errors);
   for(var item:manifest.get("resources")) attempt(()->{
    long id=item.get("id").asLong();
    if(Boolean.TRUE.equals(resources.getById(UserRole.ADMIN,id).getActive())) {
     var response=resources.deactivate(UserRole.ADMIN,id);
     assertThat(response.statusCode()).as("deactivate %s: %s",id,response.asString()).isEqualTo(200);
    }
    assertThat(resources.getById(UserRole.ADMIN,id).getActive()).isFalse();
    evidence.append("- Resource ").append(id).append(": active=false confirmed by GET.\n");
   },errors);
  }
  evidence.append("\nErrors: ").append(errors).append("\n");
  Files.writeString(Path.of(args[1]),evidence.toString());
  assertThat(errors).as("Cleanup errors; see readback report").isEmpty();
 }
 static int depth(long id,Map<Long,JsonNode> owned) {
  var value=owned.get(id);if(value==null)return 0;
  long parent=value.path("parent").path("id").asLong();return parent==0?0:1+depth(parent,owned);
 }
 static void attempt(Runnable action,List<String> errors) {
  try{action.run();}catch(RuntimeException|AssertionError e){errors.add(e.toString());}
 }
}
