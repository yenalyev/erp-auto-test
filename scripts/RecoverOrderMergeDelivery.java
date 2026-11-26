import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.request.OrderCommentRequest;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recover only exact owned artifacts after an interrupted delivery cleanup. */
public class RecoverOrderMergeDelivery {
 public static void main(String[] args) throws Exception {
  assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
  var json=new ObjectMapper();var manifest=json.readTree(Path.of(args[0]).toFile());
  assertThat(manifest.path("environment").asText()).isEqualTo("dev");
  String marker=manifest.path("marker").asText();assertThat(marker).matches("order-merge-[a-f0-9-]{36}");
  var actions=new ArrayList<String>();
  try(var provider=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
   var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(provider);
   var api=new ApiExecutor(new SessionClient(),auth);var ctx=new GlobalTestContext();
   var storages=new StorageFixture(ctx,api);var resources=new ResourceFixture(ctx,api);var inventory=new InventoryFixture(ctx,api);var orders=new OrderFixture(ctx,api);
   var ids=new ArrayList<Long>();
   for(var l:manifest.path("locations")) {
    long id=l.path("id").asLong();String name=l.path("name").asText();assertThat(name).startsWith(marker);
    var actual=storages.getById(UserRole.ADMIN,id);assertThat(actual.getName()).isEqualTo(name);ids.add(id);
    if(!Boolean.TRUE.equals(actual.getActive())) {var r=api.execute(ApiEndpointDefinition.STORAGE_PUT_UNARCHIVE,UserRole.ADMIN,null,id);assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);actions.add("unarchived owned location "+id);}
   }
   for(var n:manifest.path("deliveryOrderIds")) {
    long id=n.asLong();var r=api.execute(ApiEndpointDefinition.ORDER_GET_BY_ID,UserRole.ADMIN,null,id);assertThat(r.statusCode()).isEqualTo(200);assertThat(ids).contains(r.jsonPath().getLong("storage.id"));
    var p=api.execute(ApiEndpointDefinition.ORDER_GET_PARCELS,UserRole.ADMIN,null,id);assertThat(p.statusCode()).isEqualTo(200);
    for(var parcel:p.jsonPath().getList("",Map.class)) {
     if("AT_POINT".equals(parcel.get("position"))) {
      var done=api.execute(ApiEndpointDefinition.PARCEL_POST_DELIVER,UserRole.ADMIN,null,parcel.get("token"));assertThat(done.statusCode()).as(done.asString()).isEqualTo(200);assertThat(done.jsonPath().getString("position")).isEqualTo("DELIVERED");actions.add("delivered owned order "+id);
     }
    }
    assertThat(orders.getById(UserRole.ADMIN,id).getState()).isEqualTo(OrderState.DONE);
   }
   for(var n:manifest.path("orders")) {
    var o=orders.getById(UserRole.ADMIN,n.asLong());assertThat(ids).contains(o.getStorage().getId());
    if(!Set.of(OrderState.DONE,OrderState.MERGED,OrderState.CANCELLED).contains(o.getState())) {
     var r=api.execute(ApiEndpointDefinition.ORDER_PUT_CANCEL,UserRole.ADMIN,new OrderCommentRequest(marker+" recovery cleanup"),o.getId(),o.getStorage().getId());assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);
    }
    assertThat(orders.getBookings(UserRole.ADMIN,n.asLong())).noneMatch(b->b.getState()==BookingState.ACTIVE);
   }
   for(long id:ids) {
    for(var resource:manifest.path("resources")) {
     long rid=resource.path("id").asLong();var rs=resources.getById(UserRole.ADMIN,rid);assertThat(rs.getName()).isEqualTo(resource.path("name").asText());assertThat(rs.getName()).startsWith(marker);
     boolean hasStock=inventory.listItems(id,UserRole.ADMIN).stream().anyMatch(i->i.getResource().getId().equals(rid)&&i.getAmount()!=null&&i.getAmount()>0);
     if(hasStock){inventory.resetResourceStock(id,rid,0,UserRole.ADMIN);actions.add("zeroed own resource "+rid+" on "+id);}
    }
    assertThat(inventory.listItems(id,UserRole.ADMIN)).allSatisfy(i->assertThat(i.getAmount()==null||i.getAmount()==0.0).isTrue());
   }
   for(var n:manifest.path("resources")) {
    long id=n.path("id").asLong();if(Boolean.TRUE.equals(resources.getById(UserRole.ADMIN,id).getActive()))assertThat(resources.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);
    assertThat(resources.getById(UserRole.ADMIN,id).getActive()).isFalse();
   }
   Collections.reverse(ids);for(long id:ids){assertThat(storages.deactivate(UserRole.ADMIN,id).statusCode()).isEqualTo(200);assertThat(storages.getById(UserRole.ADMIN,id).getActive()).isFalse();}
  }
  json.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[1]).toFile(),Map.of("manifest",args[0],"environment","dev","marker",marker,"actions",actions,"recovered",true));
  System.out.println("Recovered own delivery cleanup");
 }
}
