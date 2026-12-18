package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.enums.StorageTechnologicalMapMode;
import com.erp.enums.UserRole;
import com.erp.enums.RelocationState;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.helpers.ProductionStockAssertions;
import com.erp.utils.helpers.RelocationStockAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import lombok.Getter;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/** All locations, batches and mutation targets belong to this fixture. */
@Getter
public final class ResourceViewerDisassemblyFixture {
    private final ApiExecutor api;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final TechnologicalMapFixture maps;
    private final ProductionFixture production;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final List<TechnologicalMapResponse> ownedMaps = new ArrayList<>();
    private final List<Long> productionIds = new ArrayList<>();
    private final List<Long> disassemblyIds = new ArrayList<>();
    private final List<RelocationResponse> movements = new ArrayList<>();
    private final String marker = "rvw-dis-" + UUID.randomUUID().toString().substring(0, 8);
    private StorageResponse sender, recipient, controlLocation;
    private ResourceResponse raw, part, whole, rebuilt, unrelated;
    private RelocationResponse recoveredMovement, rebuiltMovement, ordinaryMovement;
    private ResourceResponse nestedWhole, nestedMiddle, nestedLeaf;
    private RelocationResponse nestedSmall, nestedThird, nestedLarge, mixedMovement, mixedRebuiltMovement;
    private ResourceResponse reassemblyRaw, componentP, componentQ, originalA, assembledB;
    private final List<RelocationResponse> reassemblyMovements = new ArrayList<>();

    public ResourceViewerDisassemblyFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        production = new ProductionFixture(context, api, UserRole.ADMIN);
        maps = production.getTechMapFixture();
        relocations = new RelocationFixture(context, api);
        inventory = new InventoryFixture(context, api);
    }

    @Step("Власний ланцюг: raw 2 → part 1 → whole 1 → розбір part → rebuilt")
    public void arrange() {
        var parent = own(storages.createRootStorage(marker + "-parent"));
        sender = own(storages.createProductionStorage(parent.getId(), marker + "-production"));
        recipient = own(storages.createChildStorage(parent.getId(), marker + "-recipient"));
        controlLocation = own(storages.createChildStorage(parent.getId(), marker + "-control"));
        resources.fetchSharedUnit(0);
        resources.fetchSharedResourceCategory();
        raw = resource("raw"); part = resource("part"); whole = resource("whole");
        rebuilt = resource("rebuilt"); unrelated = resource("unrelated");
        maps.setMode(sender.getId(), StorageTechnologicalMapMode.EDIT_ALLOWED);
        var partMap = map("part", "PRODUCTION", raw, 2, part);
        var wholeMap = map("whole", "PRODUCTION", part, 1, whole);
        var disMap = map("disassemble", "DISASSEMBLE", whole, 1, part);
        var rebuiltMap = map("rebuilt", "PRODUCTION", part, 1, rebuilt);
        inventory.resetResourceStock(sender.getId(), raw.getId(), 40.0, UserRole.ADMIN);
        produce(partMap, 6, "initial-parts");
        produce(wholeMap, 6, "whole"); // consumes all original parts; reuse must consume recovered parts
        String recoveredBatch = marker + "-recovered";
        var request = DisassembleListRequest.builder().items(List.of(DisassembleItemRequest.builder()
                .disassembledItemId(whole.getId()).techMapId(disMap.getId()).amount(6.0)
                .date(LocalDate.now(ZoneId.of("Europe/Kyiv")))
                .inputs(List.of(new ResourceUsageRequest(whole.getId(), 1.0)))
                .outputs(List.of(new ProcessResourceOutputRequest(part.getId(), 1.0, 6.0, recoveredBatch)))
                .build())).build();
        var response = api.execute(ApiEndpointDefinition.DISASSEMBLE_POST_CREATE, UserRole.ADMIN, request, sender.getId());
        assertThat(response.statusCode()).as("Create owned disassembly").isEqualTo(200);
        disassemblyIds.addAll(response.jsonPath().getList("id", Long.class));
        assertThat(disassemblyIds).hasSize(1);
        recoveredMovement = send(part, recoveredBatch, 2, "recovered");
        String rebuiltBatch = produce(rebuiltMap, 2, "rebuilt");
        rebuiltMovement = send(rebuilt, rebuiltBatch, 1, "rebuilt");
        String ordinaryBatch = produce(partMap, 2, "ordinary");
        ordinaryMovement = send(part, ordinaryBatch, 1, "ordinary");
        Allure.addAttachment("Owned resource tracking IDs", "marker=" + marker + "; locations="
                + locations.stream().map(StorageResponse::getId).toList() + "; resources="
                + ownedResources.stream().map(ResourceResponse::getId).toList() + "; relocations="
                + movements.stream().map(RelocationResponse::getId).toList());
    }

    private TechnologicalMapResponse map(String suffix, String type, ResourceResponse input, double norm, ResourceResponse output) {
        var value = maps.createTechMapWithRequest(UserRole.ADMIN, TechnologicalMapRequest.builder()
                .name(marker + "-" + suffix).type(type).storageIds(Set.of(sender.getId()))
                .input(List.of(new ResourceUsageRequest(input.getId(), norm)))
                .output(List.of(new ResourceUsageRequest(output.getId(), 1.0))).build());
        ownedMaps.add(value); return value;
    }

    @Step("Два послідовні розбори 1 whole → 3 middle → 15 leaf; змішані партії")
    public void arrangeExtended() {
        nestedWhole = resource("nested-whole"); nestedMiddle = resource("nested-middle"); nestedLeaf = resource("nested-leaf");
        var source = map("nested-production", "PRODUCTION", nestedMiddle, 3, nestedWhole);
        var middleProduction = map("nested-middle-production", "PRODUCTION", nestedLeaf, 5, nestedMiddle);
        var leafProduction = map("nested-leaf-production", "PRODUCTION", raw, 0.4, nestedLeaf);
        var first = disassemblyMap("nested-first", nestedWhole, nestedMiddle, 3);
        var second = disassemblyMap("nested-second", nestedMiddle, nestedLeaf, 5);
        produce(leafProduction, 30, "nested-leaf-source");
        produce(middleProduction, 6, "nested-middle-source");
        produce(source, 2, "nested-source");
        disassemble(first, nestedWhole, nestedMiddle, 2, 3, "nested-middle");
        disassemble(second, nestedMiddle, nestedLeaf, 6, 5, "nested-leaf");
        nestedSmall = send(nestedLeaf, marker + "-nested-leaf", 1, "nested-small");
        nestedThird = send(nestedLeaf, marker + "-nested-leaf", 5, "nested-third");
        nestedLarge = send(nestedLeaf, marker + "-nested-leaf", 22.5, "nested-large");
        var recovered = ProductionStockAssertions.requireBatchUuid(api,sender.getId(),UserRole.ADMIN,part.getId(),marker+"-recovered",true);
        var ordinary = ProductionStockAssertions.requireBatchUuid(api,sender.getId(),UserRole.ADMIN,part.getId(),marker+"-ordinary",true);
        var body = RelocationDataFactory.buildSendWithBatches(sender.getId(),recipient.getId(),part.getId(),2,
                List.of(new RelocationItemBatchRequest(recovered,marker+"-recovered",java.math.BigDecimal.ONE,true,null,null),
                        new RelocationItemBatchRequest(ordinary,marker+"-ordinary",java.math.BigDecimal.ONE,true,null,null)))
                .toBuilder().description(marker+"-mixed").build();
        var response = api.execute(ApiEndpointDefinition.RELOCATION_POST_SEND_WITH_INVOICE,UserRole.ADMIN,body);
        assertThat(response.statusCode()).isIn(200,201);
        movements.add(response.as(RelocationResponse.class));
        mixedMovement = relocations.waitForInTransitWithInvoiceNumber(UserRole.ADMIN,sender.getId(),marker+"-mixed",45);
        // One recovered part remains. Produce one ordinary part: FIFO then consumes exactly one of each.
        produce(ownedMaps.get(0),1,"mixed-ordinary");
        produce(ownedMaps.get(3),2,"mixed-rebuilt");
        mixedRebuiltMovement = send(rebuilt,marker+"-mixed-rebuilt",2,"mixed-rebuilt");
        Allure.addAttachment("Owned resource tracking IDs", "marker="+marker+"; locations="+locations.stream().map(StorageResponse::getId).toList()
                +"; resources="+ownedResources.stream().map(ResourceResponse::getId).toList()+"; relocations="+movements.stream().map(RelocationResponse::getId).toList());
    }

    private TechnologicalMapResponse disassemblyMap(String suffix, ResourceResponse input, ResourceResponse output, double norm) {
        var value = maps.createTechMapWithRequest(UserRole.ADMIN,TechnologicalMapRequest.builder().name(marker+"-"+suffix)
                .type("DISASSEMBLE").storageIds(Set.of(sender.getId()))
                .input(List.of(new ResourceUsageRequest(input.getId(),1.0)))
                .output(List.of(new ResourceUsageRequest(output.getId(),norm))).build());
        ownedMaps.add(value); return value;
    }

    @Step("A=3P+2Q → розбір → B=2P+Q → передати B кількостями 2,4,3")
    public void arrangeReassembly() {
        reassemblyRaw=resource("reuse-raw");componentP=resource("P");componentQ=resource("Q");
        originalA=resource("original-A");assembledB=resource("assembled-B");
        var pMap=map("make-P","PRODUCTION",reassemblyRaw,2,componentP);
        var qMap=map("make-Q","PRODUCTION",reassemblyRaw,3,componentQ);
        var aMap=multiMap("make-A","PRODUCTION",List.of(new ResourceUsageRequest(componentP.getId(),3.0),
                new ResourceUsageRequest(componentQ.getId(),2.0)),List.of(new ResourceUsageRequest(originalA.getId(),1.0)));
        var apart=multiMap("apart-A","DISASSEMBLE",List.of(new ResourceUsageRequest(originalA.getId(),1.0)),
                List.of(new ResourceUsageRequest(componentP.getId(),3.0),new ResourceUsageRequest(componentQ.getId(),2.0)));
        var bMap=multiMap("make-B","PRODUCTION",List.of(new ResourceUsageRequest(componentP.getId(),2.0),
                new ResourceUsageRequest(componentQ.getId(),1.0)),List.of(new ResourceUsageRequest(assembledB.getId(),1.0)));
        inventory.resetResourceStock(sender.getId(),reassemblyRaw.getId(),100.0,UserRole.ADMIN);
        produce(pMap,18,"P-source");produce(qMap,12,"Q-source");produce(aMap,6,"A-source");
        var body=DisassembleListRequest.builder().items(List.of(DisassembleItemRequest.builder()
                .disassembledItemId(originalA.getId()).techMapId(apart.getId()).amount(6.0)
                .date(LocalDate.now(ZoneId.of("Europe/Kyiv")))
                .inputs(List.of(new ResourceUsageRequest(originalA.getId(),1.0)))
                .outputs(List.of(new ProcessResourceOutputRequest(componentP.getId(),3.0,18.0,marker+"-P-recovered"),
                        new ProcessResourceOutputRequest(componentQ.getId(),2.0,12.0,marker+"-Q-recovered"))).build())).build();
        var response=api.execute(ApiEndpointDefinition.DISASSEMBLE_POST_CREATE,UserRole.ADMIN,body,sender.getId());
        assertThat(response.statusCode()).isEqualTo(200);
        var ids=response.jsonPath().getList("id",Long.class);disassemblyIds.addAll(ids);assertThat(ids).hasSize(1);
        var saved=api.execute(ApiEndpointDefinition.DISASSEMBLE_GET_BY_ID,UserRole.ADMIN,null,ids.getFirst(),sender.getId());
        assertThat(saved.statusCode()).isEqualTo(200);
        Allure.addAttachment("Reassembly saved disassembly","application/json",saved.asPrettyString(),".json");
        produce(bMap,9,"B-from-recovered");
        for(int amount:new int[]{2,4,3}) reassemblyMovements.add(send(assembledB,marker+"-B-from-recovered",amount,"B-"+amount));
        Allure.addAttachment("Owned resource tracking IDs","marker="+marker+"; locations="+locations.stream().map(StorageResponse::getId).toList()
                +"; resources="+ownedResources.stream().map(ResourceResponse::getId).toList()+"; relocations="+movements.stream().map(RelocationResponse::getId).toList());
    }

    private TechnologicalMapResponse multiMap(String suffix,String type,List<ResourceUsageRequest> input,List<ResourceUsageRequest> output) {
        var value=maps.createTechMapWithRequest(UserRole.ADMIN,TechnologicalMapRequest.builder().name(marker+"-"+suffix)
                .type(type).storageIds(Set.of(sender.getId())).input(input).output(output).build());
        ownedMaps.add(value);return value;
    }

    private void disassemble(TechnologicalMapResponse map, ResourceResponse input, ResourceResponse output,
                             double amount, double norm, String batch) {
        var body = DisassembleListRequest.builder().items(List.of(DisassembleItemRequest.builder()
                .disassembledItemId(input.getId()).techMapId(map.getId()).amount(amount)
                .date(LocalDate.now(ZoneId.of("Europe/Kyiv")))
                .inputs(List.of(new ResourceUsageRequest(input.getId(),1.0)))
                .outputs(List.of(new ProcessResourceOutputRequest(output.getId(),norm,amount*norm,marker+"-"+batch))).build())).build();
        var response = api.execute(ApiEndpointDefinition.DISASSEMBLE_POST_CREATE,UserRole.ADMIN,body,sender.getId());
        assertThat(response.statusCode()).isEqualTo(200);
        disassemblyIds.addAll(response.jsonPath().getList("id",Long.class));
    }

    private String produce(TechnologicalMapResponse map, double amount, String suffix) {
        String batch = marker + "-" + suffix;
        var value = production.createAs(UserRole.ADMIN, sender.getId(), map, amount, batch);
        productionIds.add(value.getId()); return batch;
    }

    private RelocationResponse send(ResourceResponse product, String batch, double amount, String suffix) {
        var uuid = ProductionStockAssertions.requireBatchUuid(api, sender.getId(), UserRole.ADMIN, product.getId(), batch, true);
        String description = marker + "-" + suffix;
        var request = RelocationDataFactory.buildSendWithBatch(sender.getId(), recipient.getId(), product.getId(),
                amount, uuid, batch, true).toBuilder().description(description).build();
        var response = api.execute(ApiEndpointDefinition.RELOCATION_POST_SEND_WITH_INVOICE, UserRole.ADMIN, request);
        assertThat(response.statusCode()).as("Send own %s", suffix).isIn(200, 201);
        var created = response.as(RelocationResponse.class);
        movements.add(created);
        return relocations.waitForInTransitWithInvoiceNumber(UserRole.ADMIN, sender.getId(), description, 45);
    }

    public Map<String, Object> query(ResourceResponse target, RelocationResponse... selected) {
        return new HashMap<>(Map.of("resourceIds", List.of(target.getId()),
                "relocationIds", Arrays.stream(selected).map(RelocationResponse::getId).toList(), "size", 100));
    }

    @Step("Зберегти залишки всіх власних ресурсів і контрольних переміщень")
    public List<ProductionStockAssertions.StockSnapshot> snapshot() {
        Set<Long> ids = new HashSet<>(ownedResources.stream().map(ResourceResponse::getId).toList());
        return List.of(sender, recipient, controlLocation).stream().map(s ->
                ProductionStockAssertions.capture(api, s.getId(), UserRole.ADMIN, ids, marker)).toList();
    }

    @Step("Повторне читання не змінює залишки або контрольну накладну")
    public void assertUnchanged(List<ProductionStockAssertions.StockSnapshot> before) {
        var after = snapshot();
        for (int i = 0; i < before.size(); i++) for (var resource : ownedResources)
            RelocationStockAssertions.assertUnchanged(before.get(i), after.get(i),
                    List.of(sender, recipient, controlLocation).get(i).getId(), resource.getId(), marker);
        var read = relocations.findInTransitByDescription(UserRole.ADMIN, sender.getId(), ordinaryMovement.getDescription());
        assertThat(read.getItems()).usingRecursiveComparison().isEqualTo(ordinaryMovement.getItems());
        assertThat(read.getState()).isEqualTo(ordinaryMovement.getState());
    }

    @Step("Cleanup лише власних ID; перевірити архівацію повторним GET")
    public void cleanup() {
        var failures = new ArrayList<String>();
        // History is retained on archived, isolated locations, as in the invoice-viewer fixture.
        // Undoing a consumed production chain is a separate product operation.
        for (var movement : movements) attempt(() -> {
            var finished = relocations.resolve(UserRole.ADMIN, movement.getId(), recipient.getId(), RelocationState.FINISHED);
            assertThat(finished.getState()).isEqualTo(RelocationState.FINISHED);
        }, failures);
        for (var map : ownedMaps) attempt(() -> assertThat(maps.deactivateTechMap(UserRole.ADMIN, map.getId(), sender.getId()).statusCode()).isEqualTo(200), failures);
        for (var location : locations.reversed()) attempt(() -> {
            assertThat(storages.archiveStorage(UserRole.ADMIN, location.getId())).isTrue();
            assertThat(storages.getById(UserRole.ADMIN, location.getId()).getActive()).isFalse();
            storages.untrackForCleanup(location.getId());
            Allure.addAttachment("Archived owned location", location.getId().toString());
        }, failures);
        for (var resource : ownedResources) attempt(() -> {
            assertThat(resources.deactivate(UserRole.ADMIN, resource.getId()).statusCode()).isEqualTo(200);
            assertThat(resources.getById(UserRole.ADMIN, resource.getId()).getActive()).isFalse();
        }, failures);
        assertThat(failures).as("Resource Viewer disassembly cleanup").isEmpty();
    }

    private void attempt(Runnable action, List<String> failures) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { failures.add(e.toString()); }
    }
    private StorageResponse own(StorageResponse value) { locations.add(value); return value; }
    private ResourceResponse resource(String suffix) {
        var value = resources.createUniqueResource(marker + "-" + suffix);
        ownedResources.add(value); return value;
    }
}
