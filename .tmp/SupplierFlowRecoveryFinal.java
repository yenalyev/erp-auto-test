import com.erp.api.clients.*;import com.erp.enums.*;import com.erp.fixtures.*;import com.erp.models.request.*;import com.erp.utils.auth.*;import com.erp.utils.config.*;import com.erp.test_context.*;import java.nio.file.*;import java.util.*;import java.math.*;
import static com.erp.api.endpoints.ApiEndpointDefinition.*;import static org.assertj.core.api.Assertions.assertThat;
public class SupplierFlowRecoveryFinal {
 public static void main(String[] args)throws Exception {
  assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
  var mapper=new com.fasterxml.jackson.databind.ObjectMapper();var m=mapper.readTree(Path.of(args[0]).toFile());String marker=m.get("marker").asText();long recipient=m.get("recipientId").asLong(),supplier=m.get("supplierId").asLong(),parent=m.get("parentId").asLong(),receipt=m.get("receiptId").asLong(),invoice=m.get("invoiceId").asLong();
  var pw=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl());var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(pw);var api=new ApiExecutor(new SessionClient(),auth);var context=new GlobalTestContext();var inventory=new InventoryFixture(context,api);var evidence=new LinkedHashMap<String,Object>();var locations=List.of(parent,supplier,recipient);var resourceIds=new ArrayList<Long>();
  try {
   var inv=api.execute(SUPPLIER_INVOICE_GET,UserRole.ADMIN,null,invoice);assertThat(inv.jsonPath().getString("number")).isEqualTo(marker);assertThat(inv.jsonPath().getString("status")).isEqualTo("CANCELLED");assertThat(inv.jsonPath().getDouble("matched")).isZero();
   var docs=api.execute(SUPPLIER_RECEIPT_DOCUMENTS,UserRole.ADMIN,null,receipt);assertThat(docs.jsonPath().getLong("recipient.id")).isEqualTo(recipient);assertThat(docs.jsonPath().getLong("supplier.id")).isEqualTo(supplier);evidence.put("receiptBefore",docs.jsonPath().getMap(""));
   for(String k:List.of("supplier","recipient")){var s=api.execute(STORAGE_GET_BY_ID,UserRole.ADMIN,null,m.get(k+"Id").asLong());assertThat(s.jsonPath().getString("name")).isEqualTo(m.get(k+"Name").asText());assertThat(s.jsonPath().getLong("parent.id")).isEqualTo(parent);}
   for(long id:locations){var r=api.execute(STORAGE_GET_BY_ID,UserRole.ADMIN,null,id);if(!r.jsonPath().getBoolean("active"))assertThat(api.execute(STORAGE_PUT_UNARCHIVE,UserRole.ADMIN,null,id).statusCode()).isBetween(200,299);}
   var usages=new ArrayList<ResourceUsageRequest>();
   for(var item:m.get("items")) {
    long id=item.get("resource").get("id").asLong();resourceIds.add(id);var r=api.execute(RESOURCE_GET_BY_ID,UserRole.ADMIN,null,id);assertThat(r.jsonPath().getString("name")).startsWith(marker);if(!r.jsonPath().getBoolean("active"))assertThat(api.execute(RESOURCE_UNARCHIVE,UserRole.ADMIN,null,id).statusCode()).isBetween(200,299);
    assertThat(inventory.getResourceStock(recipient,id,UserRole.ADMIN)).isZero();var batches=new ArrayList<RelocationItemBatchRequest>();for(var b:item.get("batches")) batches.add(RelocationItemBatchRequest.builder().batchUuid(UUID.fromString(b.get("batchUuid").asText())).amount(new BigDecimal(b.get("amount").asText())).build());
    var row=inventory.findItemIncludingZero(recipient,id,UserRole.ADMIN);usages.add(ResourceUsageRequest.builder().resourceId(id).amount(new BigDecimal(item.get("amount").asText())).version(row==null?null:row.getVersion()).batches(batches).build());
   }
   inventory.ensureClosed(recipient);inventory.openSession(recipient);
   try {var restored=inventory.conductInventoryRaw(recipient,UserRole.ADMIN,InventoryRequest.builder().resources(usages).knownResourceIds(resourceIds).comment(marker+" restore own cleared receipt for cleanup").build());evidence.put("restoreOwnedBatch",Map.of("status",restored.statusCode(),"body",restored.asString()));assertThat(restored.statusCode()).isBetween(200,299);} finally {inventory.closeSession(recipient);}
   var deleted=api.executeRelocationDelete(receipt,recipient,UserRole.ADMIN);evidence.put("deleteReceipt",Map.of("status",deleted.statusCode(),"body",deleted.asString()));assertThat(deleted.statusCode()).isBetween(200,299);
   var journal=api.executeWithQueryParams(RELOCATION_GET_PAGE,UserRole.ADMIN,Map.of("receiverIds",recipient,"size",50));assertThat(journal.jsonPath().getList("content.id",Long.class)).doesNotContain(receipt);evidence.put("journalAfter",journal.jsonPath().getMap(""));
  } finally {
   inventory.clearStock(recipient);
   for(long id:resourceIds){api.execute(RESOURCE_DEACTIVATE,UserRole.ADMIN,null,id);var back=api.execute(RESOURCE_GET_BY_ID,UserRole.ADMIN,null,id);assertThat(back.jsonPath().getBoolean("active")).isFalse();evidence.put("resource"+id,back.jsonPath().getMap(""));}
   for(long id:List.of(recipient,supplier,parent)){api.execute(STORAGE_DELETE_DEACTIVATE,UserRole.ADMIN,null,id);var back=api.execute(STORAGE_GET_BY_ID,UserRole.ADMIN,null,id);assertThat(back.jsonPath().getBoolean("active")).isFalse();evidence.put("storage"+id,back.jsonPath().getMap(""));}
   Files.writeString(Path.of("docs/audits/2026-12-08/supplier-invoice-flow/adjacent-cleanup-final.md"),"# Owned cleanup final readback\n\n```json\n"+mapper.writerWithDefaultPrettyPrinter().writeValueAsString(evidence)+"\n```\n");pw.close();
  }
 }
}
