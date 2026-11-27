import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery only of successful responses from the two exact interrupted markers. No sweep. */
public class NonSeriesAdjacentRecovery {
 public static void main(String[] args) throws Exception {
  assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
  var mapper=new ObjectMapper().findAndRegisterModules();
  Set<String> markers=Set.of("nsp-transfer-ea80b148-8fee-4488-b8e2-0e5c73bbd06d","nsp-transfer-81db58dd-1e57-4345-bae1-f2ea982491bf");
  Map<Long,String> locations=new LinkedHashMap<>(), resources=new LinkedHashMap<>();
  Map<Long,JsonNode> productions=new LinkedHashMap<>();
  Map<Long,RelocationResponse> transfers=new LinkedHashMap<>(), receipts=new LinkedHashMap<>();
  for(int i=0;i<args.length-1;i++) for(var item:mapper.readTree(Files.readString(Path.of(args[i])))) {
   String name=item.path("name").asText("");
   if(item.has("features")&&markers.stream().anyMatch(name::startsWith)) locations.put(item.path("id").asLong(),name);
   if(item.has("unit")&&markers.stream().anyMatch(name::startsWith)) resources.put(item.path("id").asLong(),name);
   if(item.hasNonNull("productResource")) {
    assertThat(markers.stream().anyMatch(item.path("product").asText()::startsWith)).isTrue();
    productions.put(item.path("id").asLong(),item);
    resources.put(item.path("productResource").path("id").asLong(),item.path("productResource").path("name").asText());
   }
   if(item.has("state")) {
    var r=mapper.treeToValue(item,RelocationResponse.class);
    if(r.getState()==RelocationState.AUTO_FINISHED) receipts.put(r.getId(),r);
    else if(!transfers.containsKey(r.getId())||r.getState()==RelocationState.FINISHED) transfers.put(r.getId(),r);
   }
  }
  assertThat(locations).hasSize(4); assertThat(productions).hasSize(1); assertThat(receipts).hasSize(1); assertThat(transfers).hasSize(1);
  List<Map<String,Object>> proof=new ArrayList<>();
  try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
   var auth=new AuthService(ConfigProvider.getBackendUrl()); auth.setPlaywrightSessionProvider(browser);
   var api=new ApiExecutor(new SessionClient(),auth); var context=new GlobalTestContext();
   var storage=new StorageFixture(context,api); var resource=new ResourceFixture(context,api);
   var inventory=new InventoryFixture(context,api); var moves=new RelocationFixture(context,api);
   for(var e:locations.entrySet()) {
    var current=storage.getById(UserRole.ADMIN,e.getKey());assertThat(current.getName()).isEqualTo(e.getValue());
    if(Boolean.TRUE.equals(current.getActive())) inventory.ensureClosed(e.getKey());
   }
   for(var e:resources.entrySet()) assertThat(resource.getById(UserRole.ADMIN,e.getKey()).getName()).isEqualTo(e.getValue());
   for(var transfer:transfers.values()) {
    var current=moves.findInTransitById(UserRole.ADMIN,transfer.getSender().getId(),transfer.getId());
    if(current!=null) {
     moves.resolve(UserRole.ADMIN,current.getId(),current.getRecipient().getId(),RelocationState.CANCELLED);
     moves.resolve(UserRole.ADMIN,current.getId(),current.getSender().getId(),RelocationState.RETURNED);
    } else for(var line:transfer.getItems()) for(var batch:line.getBatches()) {
     double atTarget=inventory.getResourceStock(transfer.getRecipient().getId(),line.getResource().getId(),UserRole.ADMIN);
     if(atTarget==0) continue; // a previously completed reverse is safe to read and skip
     assertThat(atTarget).isEqualTo(batch.getAmount().doubleValue());
     var sent=moves.sendRaw(UserRole.ADMIN,RelocationDataFactory.buildSendWithBatch(transfer.getRecipient().getId(),transfer.getSender().getId(),
       line.getResource().getId(),batch.getAmount().doubleValue(),batch.getBatchUuid(),batch.getBatchNumber(),Boolean.TRUE.equals(batch.getIsProduced())));
     assertThat(sent.statusCode()).as(sent.asString()).isEqualTo(200);
     moves.resolve(UserRole.ADMIN,sent.as(RelocationResponse.class).getId(),transfer.getSender().getId(),RelocationState.FINISHED);
    }
   }
   for(var p:productions.values()) {
    long id=p.path("id").asLong(), location=p.path("storage").path("id").asLong();
    var current=api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID,UserRole.ADMIN,null,id,location);
    assertThat(current.statusCode()).isIn(200,400,404);
    if(current.statusCode()==200) assertThat(api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_DELETE,UserRole.ADMIN,null,id,location).statusCode()).isEqualTo(200);
    assertThat(api.execute(ApiEndpointDefinition.NON_SERIES_PRODUCTION_GET_BY_ID,UserRole.ADMIN,null,id,location).statusCode()).isIn(400,404);
   }
   for(var receipt:receipts.values()) if(inventory.getResourceStock(receipt.getRecipient().getId(),receipt.getItems().getFirst().getResource().getId(),UserRole.ADMIN)>0)
    moves.deleteRelocation(UserRole.ADMIN,receipt.getId(),receipt.getRecipient().getId());
   for(long location:locations.keySet()) for(long id:resources.keySet()) {
    assertThat(inventory.getResourceStock(location,id,UserRole.ADMIN)).isZero();
    if(Boolean.TRUE.equals(storage.getById(UserRole.ADMIN,location).getActive()))inventory.removeResourceFromStorage(location,id,UserRole.ADMIN);
   }
   for(long id:resources.keySet()) {
    if(Boolean.TRUE.equals(resource.getById(UserRole.ADMIN,id).getActive()))assertThat(resource.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
    assertThat(resource.getById(UserRole.ADMIN,id).getActive()).isFalse();
   }
   for(long id:locations.keySet()) {
    if(Boolean.TRUE.equals(storage.getById(UserRole.ADMIN,id).getActive()))assertThat(storage.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
    assertThat(storage.getById(UserRole.ADMIN,id).getActive()).isFalse();
    proof.add(Map.of("location",id,"active",false,"ownStock",0));
   }
  }
  Files.writeString(Path.of(args[args.length-1]),"# Відновлення cleanup після dev502/503\n\nЛише два точні маркери з успішних відповідей. Інвентаризації закрито; доставлену партію повернено звичайною видачею; виробництво й надходження скасовано до видалення stock rows. Ресурси та чотири локації архівовано з повторним GET.\n\n```json\n"+mapper.writerWithDefaultPrettyPrinter().writeValueAsString(proof)+"\n```\n");
 }
}
