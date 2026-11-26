import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.*;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Read-only exact manifest verification; never scans or mutates stand-wide entities. */
public class VerifyOrderMergeCleanup {
    public static void main(String[] args) throws Exception {
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var json=new ObjectMapper();var proofs=new ArrayList<Map<String,Object>>();
        try(var provider=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(provider);
            var api=new ApiExecutor(new SessionClient(),auth);var context=new GlobalTestContext();
            var storages=new StorageFixture(context,api);var resources=new ResourceFixture(context,api);var users=new UserFixture(context,api);var orders=new OrderFixture(context,api);var inventory=new InventoryFixture(context,api);
            for(String manifestPath:Arrays.copyOfRange(args,1,args.length)) {
                var m=json.readTree(Path.of(manifestPath).toFile());String marker=m.path("marker").asText();
                assertThat(marker).matches("order-merge-[a-f0-9-]{36}");assertThat(m.path("environment").asText()).isEqualTo("dev");
                var ownIds=new LinkedHashSet<Long>();m.path("orders").elements().forEachRemaining(n->ownIds.add(n.asLong()));
                var locations=new LinkedHashSet<Long>();
                for(var l:m.path("locations")) {
                    assertThat(l.path("name").asText()).startsWith(marker);long id=l.path("id").asLong();locations.add(id);
                    var actual=storages.getById(UserRole.ADMIN,id);assertThat(actual.getName()).isEqualTo(l.path("name").asText());assertThat(actual.getActive()).isFalse();
                    assertThat(inventory.listItems(id,UserRole.ADMIN)).allSatisfy(item->assertThat(item.getAmount()==null||item.getAmount()==0.0).as("No stock remains on owned archived location "+id).isTrue());
                    for(int page=0;page<100;page++) {
                        var r=api.executeWithQueryParams(ApiEndpointDefinition.ORDER_GET_PAGE,UserRole.ADMIN,Map.of("storageIds",id,"size",200,"page",page));
                        assertThat(r.statusCode()).isEqualTo(200);var result=r.as(PagedOrderResponse.class);
                        // storageIds also matches gatheringStorage; exact ownership is checked by manifest ID.
                        for(var order:result.getContent()) {assertThat(ownIds).contains(order.getId());assertThat(order.getState()).isIn(OrderState.MERGED,OrderState.CANCELLED,OrderState.DONE);}
                        if(result.resolveTotalPages()==null||page+1>=result.resolveTotalPages())break;
                        assertThat(page).isLessThan(99);
                    }
                }
                var states=new LinkedHashMap<String,Integer>();
                for(long id:ownIds) {
                    var r=api.execute(ApiEndpointDefinition.ORDER_GET_BY_ID,UserRole.ADMIN,null,id);assertThat(r.statusCode()).isEqualTo(200);
                    var actual=r.as(OrderResponse.class);assertThat(locations).contains(actual.getStorage().getId());assertThat(actual.getState()).isIn(OrderState.MERGED,OrderState.CANCELLED,OrderState.DONE);
                    assertThat(orders.getBookings(UserRole.ADMIN,id)).noneMatch(b->b.getState()==BookingState.ACTIVE);states.merge(actual.getState().name(),1,Integer::sum);
                }
                for(var r:m.path("resources")) {assertThat(r.path("name").asText()).startsWith(marker);var actual=resources.getById(UserRole.ADMIN,r.path("id").asLong());assertThat(actual.getName()).isEqualTo(r.path("name").asText());assertThat(actual.getActive()).isFalse();}
                for(var user:m.path("users"))assertThat(users.getUser(UserRole.ADMIN,user.asText()).isEnabled()).isFalse();
                for(var deliveryOrder:m.path("deliveryOrderIds")) {
                    assertThat(ownIds).contains(deliveryOrder.asLong());
                    var response=api.execute(ApiEndpointDefinition.ORDER_GET_PARCELS,UserRole.ADMIN,null,deliveryOrder.asLong());
                    assertThat(response.statusCode()).isEqualTo(200);
                    assertThat(response.jsonPath().getList("position",String.class)).isNotEmpty().allMatch(position->Set.of("DELIVERED","RETURNED","VOIDED").contains(position));
                }
                proofs.add(Map.of("manifest",manifestPath,"marker",marker,"archivedLocations",locations.size(),"archivedResources",m.path("resources").size(),"disabledUsers",m.path("users").size(),"closedOrders",ownIds.size(),"states",states,"activeBookings",0,"inventoryZero",true,"verified",true));
            }
        }
        assertThat(proofs).isNotEmpty();json.writerWithDefaultPrettyPrinter().writeValue(Path.of(args[0]).toFile(),Map.of("environment","dev","readOnly",true,"proofs",proofs));
        System.out.println("Verified own order-merge manifests: "+proofs.size());
    }
}
