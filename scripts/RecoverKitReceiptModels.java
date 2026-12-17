import com.erp.api.clients.*;
import com.erp.enums.UserRole;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import java.nio.file.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Archive only exact zero-equipment model IDs recorded in this task's template responses. */
public class RecoverKitReceiptModels {
 public static void main(String[] args)throws Exception {
  assertThat(System.getProperty("env")).isEqualTo("dev");
  assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
  var manifest=new com.fasterxml.jackson.databind.ObjectMapper().readTree(Files.readString(Path.of(args[0])));
  String marker=manifest.path("marker").asText();assertThat(marker).matches("IP[0-9a-f]{12}");var lines=new ArrayList<String>();
  try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
   var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(browser);var api=new ApiExecutor(new SessionClient(),auth);
   for(var node:manifest.path("models")) {
    long id=node.path("id").asLong();String name=node.path("name").asText();assertThat(name.toLowerCase(Locale.ROOT)).startsWith(marker.toLowerCase(Locale.ROOT));
    var query=Map.<String,Object>of("modelName",name,"size",100);
    var response=api.executeWithQueryParams(EQUIPMENT_MODELS_GET_PAGE,UserRole.ADMIN,query);assertThat(response.statusCode()).isEqualTo(200);
    var rows=response.jsonPath().<Map<String,Object>>getList("content");var model=rows.stream().filter(m->((Number)m.get("id")).longValue()==id).findFirst().orElseThrow();
    assertThat(model.get("name")).isEqualTo(name);assertThat(((Number)model.get("equipmentCount")).longValue()).isZero();
    if(args.length>2 && "--verify-only".equals(args[2]))assertThat(model.get("status")).isEqualTo("ARCHIVED");
    else if("ACTIVE".equals(model.get("status")))assertThat(api.execute(EQUIPMENT_MODEL_ARCHIVE,UserRole.ADMIN,null,id).statusCode()).isEqualTo(204);
    var saved=api.executeWithQueryParams(EQUIPMENT_MODELS_GET_PAGE,UserRole.ADMIN,Map.of("modelName",name,"size",100,"status","ARCHIVED"));
    assertThat(saved.jsonPath().<Map<String,Object>>getList("content")).anySatisfy(m->{assertThat(((Number)m.get("id")).longValue()).isEqualTo(id);assertThat(m.get("status")).isEqualTo("ARCHIVED");});
    lines.add("- Model "+id+" `"+name+"`: equipmentCount=0; archived; GET status=ARCHIVED.");
   }
  }
  Files.writeString(Path.of(args[1]),"# Model cleanup readback\n\nERP dev. Explicit IDs from template responses; location IDs are not used.\n\n"+String.join("\n",lines)+"\n");
 }
}
