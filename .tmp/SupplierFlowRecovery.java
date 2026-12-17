import com.erp.api.clients.*;
import com.erp.api.endpoints.*;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.utils.auth.*;
import com.erp.utils.config.*;
import com.erp.test_context.*;
import java.nio.file.*;
import java.util.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static org.assertj.core.api.Assertions.assertThat;
public class SupplierFlowRecovery {
 public static void main(String[] args) throws Exception {
  assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
  var mapper=new com.fasterxml.jackson.databind.ObjectMapper();var m=mapper.readTree(Path.of(args[0]).toFile());
  String marker=m.get("marker").asText();long invoice=m.get("invoiceId").asLong(),receipt=m.get("receiptId").asLong(),supplier=m.get("supplierId").asLong(),recipient=m.get("recipientId").asLong();
  var provider=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl());var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(provider);
  var api=new ApiExecutor(new SessionClient(),auth);var evidence=new LinkedHashMap<String,Object>();
  try {
   var inv=api.execute(SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,invoice);assertThat(inv.statusCode()).isEqualTo(200);
   assertThat(inv.jsonPath().getString("number")).isEqualTo(marker);assertThat(inv.jsonPath().getLong("supplier.id")).isEqualTo(supplier);
   assertThat(inv.jsonPath().getLong("sourceReceipt.relocationId")).isEqualTo(receipt);
   for(String kind:List.of("recipient","supplier")) {long id=m.get(kind+"Id").asLong();var r=api.execute(STORAGE_GET_BY_ID,UserRole.ADMIN,null,id);assertThat(r.jsonPath().getString("name")).isEqualTo(m.get(kind+"Name").asText());assertThat(r.jsonPath().getLong("parent.id")).isEqualTo(m.get("parentId").asLong());evidence.put(kind+"Before",r.jsonPath().getMap(""));}
   if("CLOSED".equals(inv.jsonPath().getString("status")))assertThat(api.execute(SUPPLIER_INVOICE_REOPEN,UserRole.ADMIN,Map.of("reason",marker+" cleanup recovery"),invoice).statusCode()).isBetween(200,299);
   assertThat(api.execute(SUPPLIER_INVOICE_CANCEL,UserRole.ADMIN,null,invoice).statusCode()).isBetween(200,299);
   var cancelled=api.execute(SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,invoice);assertThat(cancelled.jsonPath().getDouble("matched")).isZero();evidence.put("cancelledInvoice",cancelled.jsonPath().getMap(""));
   var deleted=api.executeRelocationDelete(receipt,recipient,UserRole.ADMIN);evidence.put("deleteReceipt",Map.of("status",deleted.statusCode(),"body",deleted.asString()));
   for(var resource:m.get("resourceIds")) {long id=resource.asLong();var r=api.execute(RESOURCE_GET_BY_ID,UserRole.ADMIN,null,id);assertThat(r.jsonPath().getString("name")).startsWith(marker);var archive=api.execute(RESOURCE_DEACTIVATE,UserRole.ADMIN,null,id);evidence.put("archiveResource"+id,Map.of("status",archive.statusCode(),"body",archive.asString()));}
  } finally {
   Files.writeString(Path.of("docs/audits/2026-12-08/supplier-invoice-flow/adjacent-cleanup-recovery.md"),"# Owned cleanup recovery\n\n```json\n"+mapper.writerWithDefaultPrettyPrinter().writeValueAsString(evidence)+"\n```\n");provider.close();
  }
 }
}

