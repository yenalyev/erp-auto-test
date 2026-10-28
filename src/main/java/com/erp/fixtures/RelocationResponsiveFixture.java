package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** All locations, including the parent and supplier, belong to this execution. */
public class RelocationResponsiveFixture {
    private final ApiExecutor executor;
    private final TestContext context;
    private final StorageFixture storages;
    private final StorageRegionFixture regions;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    public final String marker = "rel-resp-" + UUID.randomUUID().toString().substring(0, 8);
    public final String note = marker + "\n" + "Довга примітка для адаптивного журналу, без втрати даних.\n".repeat(12) + "КІНЕЦЬ " + marker;
    public StorageResponse parent, sender, recipient, supplier;
    public final List<StorageResponse> locations = new ArrayList<>();
    public final List<ResourceResponse> products = new ArrayList<>();
    public final List<RelocationResponse> transfers = new ArrayList<>();
    public RelocationResponse rich, simple, history;

    public RelocationResponsiveFixture(TestContext context, ApiExecutor executor) {
        this.context=context; this.executor=executor;
        storages=new StorageFixture(context,executor); regions=new StorageRegionFixture(context,executor);
        resources=new ResourceFixture(context,executor); relocations=new RelocationFixture(context,executor);
        inventory=new InventoryFixture(context,executor);
    }

    @Step("API arrange: власні parent/sender/recipient/supplier, п'ять ресурсів та три накладні")
    public void prepare() {
        parent=storages.createRootStorage(marker+"-root");
        locations.add(parent);
        sender=storages.createChildStorage(parent.getId(),marker+"-sender"); locations.add(sender);
        recipient=storages.createChildStorage(parent.getId(),marker+"-recipient"); locations.add(recipient);
        supplier=storages.createExternalChildStorage(parent.getId(),marker+"-supplier"); locations.add(supplier);
        context.set(ContextKey.RELOCATION_SUPPLIER_ID,supplier.getId());
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        for (int i=0;i<5;i++) {
            var resource=resources.createUniqueResource(marker+"-resource-"+i+"-"); products.add(resource);
            relocations.seedBatchOnStorage(sender.getId(),resource.getId(),100,marker+"-batch-"+i);
        }
        rich=send(true,note); simple=send(false,null); history=send(true,note+"-history");
        relocations.resolve(UserRole.ADMIN,history.getId(),recipient.getId(),RelocationState.FINISHED);
        assertThat(saved(history.getId()).getState()).isEqualTo(RelocationState.FINISHED);
        Allure.addAttachment("Owned fixture IDs", "locations="+locations.stream().map(StorageResponse::getId).toList()
                +"; resources="+products.stream().map(ResourceResponse::getId).toList()
                +"; transfers="+transfers.stream().map(RelocationResponse::getId).toList());
    }

    @Step("API: власна тестова передача")
    public RelocationResponse send(boolean many,String description) {
        var items=(many?products:products.subList(0,1)).stream()
                .map(p->RelocationDataFactory.usage(p.getId(),1)).toList();
        var request=RelocationDataFactory.buildSendMultiItem(sender.getId(),recipient.getId(),items,description);
        var response=executor.execute(ApiEndpointDefinition.RELOCATION_POST_SEND_WITH_INVOICE,UserRole.ADMIN,request);
        assertThat(response.statusCode()).as("Видача з генерацією накладної").isBetween(200,299);
        var result=response.as(RelocationResponse.class);
        transfers.add(result);
        // Invoice generation is asynchronous; the persisted journal is the source of truth.
        for(int attempt=0;attempt<20 && (result.getInvoiceNumber()==null||result.getInvoiceNumber().isBlank());attempt++) {
            try { Thread.sleep(500); } catch(InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
            var saved=saved(result.getId()); result.setInvoiceNumber(saved.getInvoiceNumber());
        }
        assertThat(result.getInvoiceNumber()).as("Номер створеної накладної").isNotBlank();
        return result;
    }

    @Step("Повторний GET власного переміщення")
    public RelocationResponse saved(Long id) {
        var response=executor.executeWithQueryParams(ApiEndpointDefinition.RELOCATION_GET_PAGE,UserRole.ADMIN,
                Map.of("senderIds",List.of(sender.getId()),"size",100));
        assertThat(response.statusCode()).isEqualTo(200);
        return response.jsonPath().getList("content",RelocationResponse.class).stream()
                .filter(r->id.equals(r.getId())).findFirst().orElseThrow();
    }

    public double stock(StorageResponse location,int product) {
        return inventory.getResourceStock(location.getId(),products.get(product).getId(),UserRole.ADMIN);
    }

    @Step("Cleanup: власні передачі, залишки, ресурси та архівація всіх власних локацій з GET")
    public void cleanup() {
        List<Throwable> errors=new ArrayList<>();
        for (var transfer:transfers) attempt(errors,()-> {
            var current=saved(transfer.getId());
            if(current.getState()==RelocationState.CREATED) relocations.resolve(UserRole.ADMIN,current.getId(),recipient.getId(),RelocationState.FINISHED);
            else if(current.getState()==RelocationState.CANCELLED) relocations.resolve(UserRole.ADMIN,current.getId(),sender.getId(),RelocationState.RETURNED);
        });
        for(var product:products) {
            for(var location:Arrays.asList(sender,recipient)) if(location!=null)
                attempt(errors,()->inventory.removeResourceFromStorage(location.getId(),product.getId(),UserRole.ADMIN));
            attempt(errors,()->assertThat(resources.deactivate(UserRole.ADMIN,product.getId()).statusCode()).isBetween(200,299));
        }
        attempt(errors,()->TestArtifactCleanup.cleanupRegionsAndStorages(regions,storages));
        for(var location:locations) attempt(errors,()->assertThat(storages.getById(UserRole.ADMIN,location.getId()).getActive())
                .as("Архівована власна локація %s",location.getId()).isFalse());
        Allure.addAttachment("Cleanup verified", "locations="+locations.stream().map(StorageResponse::getId).toList()+"; errors="+errors.size()
                +"; historical relocation IDs="+transfers.stream().map(RelocationResponse::getId).toList());
        if(!errors.isEmpty()) { var failure=new AssertionError("Responsive fixture cleanup failed"); errors.forEach(failure::addSuppressed); throw failure; }
    }
    private static void attempt(List<Throwable> errors,Runnable action) { try { action.run(); } catch(Exception|AssertionError e) { errors.add(e); } }
}
