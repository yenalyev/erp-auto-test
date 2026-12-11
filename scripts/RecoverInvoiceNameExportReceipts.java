import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.*;
import com.erp.fixtures.EquipmentFixture;
import com.erp.models.request.EquipmentStatusUpdateRequest;
import com.erp.models.response.EquipmentResponse;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Recovery of explicit IDs from this task's failed arrange; never sweeps other data. */
public class RecoverInvoiceNameExportReceipts {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        var rows=new ArrayList<String>();
        try (var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(browser);
            var api=new ApiExecutor(new SessionClient(),auth);
            var fixture=new EquipmentFixture(new com.erp.test_context.GlobalTestContext(),api);
            var manifest=new com.fasterxml.jackson.databind.ObjectMapper().readTree(Files.readString(Path.of(args[0])));
            for(var record:manifest) {
                long id=record.get("id").asLong(),source=record.get("source").asLong(),model=record.get("model").asLong(),category=record.get("category").asLong();
                String name=record.get("name").asText();
                assertThat(name).matches("eqcomment-[0-9a-f]{8} iex-[0-9a-f]{8} unit 0");
                var response=api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID,UserRole.ADMIN,null,id);
                assertThat(response.statusCode()).isEqualTo(200);
                var item=response.as(EquipmentResponse.class);assertThat(item.getName()).isEqualTo(name);assertThat(item.getStorage().getId()).isEqualTo(source);
                var receipt=fixture.findEquipmentReceive(UserRole.ADMIN,source,id);
                assertThat(receipt.getEquipmentItems()).hasSize(1);
                assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_PUT_STATUS,UserRole.ADMIN,
                        EquipmentStatusUpdateRequest.builder().status(EquipmentStatus.RETIRED).comment("invoice export r1 recovery").build(),id).statusCode()).isEqualTo(200);
                fixture.deleteRelocation(UserRole.ADMIN,receipt.getId(),source);
                assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_GET_BY_ID,UserRole.ADMIN,null,id).statusCode()).isEqualTo(404);
                assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_MODEL_ARCHIVE,UserRole.ADMIN,null,model).statusCode()).isEqualTo(204);
                assertThat(api.execute(ApiEndpointDefinition.EQUIPMENT_CATEGORY_DELETE,UserRole.ADMIN,null,category).statusCode()).isBetween(200,299);
                assertThat(api.execute(ApiEndpointDefinition.STORAGE_GET_BY_ID,UserRole.ADMIN,null,source).jsonPath().getBoolean("active")).isFalse();
                rows.add("- Equipment "+id+" (`"+name+"`): receipt "+receipt.getId()+" deleted, GET 404; model "+model+" archived; category "+category+" deleted; source "+source+" active=false.");
            }
        }
        Files.writeString(Path.of(args[1]),"# Recovery cleanup readback\n\nERP dev; only exact task-owned IDs.\n\n"+String.join("\n",rows)+"\n");
        System.out.println("Recovered records: "+rows.size());
    }
}
