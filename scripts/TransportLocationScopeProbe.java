import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.fixtures.*;
import com.erp.models.response.StorageResponse;
import com.erp.pages.TransportRequestsPage;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Cookie;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Diagnostic only: records actual scope without deciding the disputed business expectation.
 * Kept outside runnable regression classes until the logistics visibility contract is agreed. */
public class TransportLocationScopeProbe {
    static final ObjectMapper JSON = new ObjectMapper().findAndRegisterModules();
    static final Map<String,Object> proof = new LinkedHashMap<>();
    static Path audit;
    static void save() throws Exception {
        Files.writeString(audit.resolve("observations.md"), "# Dev: transport location scope observations\n\n"
            + "Diagnostic observations; no product AC PASS is inferred.\n\n```json\n"
            + JSON.writerWithDefaultPrettyPrinter().writeValueAsString(proof) + "\n```\n");
    }
    static void flatten(JsonNode nodes, Set<Long> result) {
        for (var node:nodes) {
            if(node.has("id")) result.add(node.get("id").asLong());
            if(node.has("locations")) flatten(node.get("locations"),result);
            if(node.has("children")) flatten(node.get("children"),result);
        }
    }
    public static void main(String[] args) throws Exception {
        audit=Path.of(args[0]); Files.createDirectories(audit);
        assertThat(ConfigProvider.getBaseUrl()).isEqualTo("https://dev.cukerochka.sbs");
        proof.put("endpoint",ConfigProvider.getBackendUrl());
        String marker="tr-scope-"+UUID.randomUUID().toString().substring(0,8);proof.put("marker",marker);
        try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(browser);
            var api=new ApiExecutor(new SessionClient(),auth);var context=new GlobalTestContext();
            var storages=new StorageFixture(context,api);var regions=new StorageRegionFixture(context,api);
            var users=new UserFixture(context,api);var owned=new ArrayList<StorageResponse>();
            var regionIds=new ArrayList<Long>();var actorIds=new ArrayList<String>();
            try {
                var parent=storages.createRootStorage(marker+"-parent");owned.add(parent);
                var home=storages.createStorage(StorageDataFactory.restrictedStorage(parent.getId(),marker+"-home").build());owned.add(home);
                var shared=storages.createRootStorage(marker+"-visible");owned.add(shared);
                var hidden=storages.createRootStorage(marker+"-hidden");owned.add(hidden);
                var external=storages.createSupplierStorage(marker+"-external");owned.add(external);
                proof.put("locations",owned.stream().map(s->Map.of("id",s.getId(),"name",s.getName())).toList());save();
                var actor=users.createRestrictedOwner(browser,home);actorIds.add(actor.userId());
                proof.put("actorId",actor.userId());save();
                api.setSessionForRole(UserRole.SECONDARY_LOCATION_OWNER,actor.username(),actor.password());
                var role=UserRole.SECONDARY_LOCATION_OWNER;
                var before=storages.getNamesInStorageContext(role,home.getId(),true).stream().map(StorageResponse::getId).toList();
                proof.put("scopedBeforeRegion",before);save();
                assertThat(before).contains(home.getId()).doesNotContain(shared.getId(),hidden.getId(),external.getId());
                var region=regions.createRegion(shared,StorageAccessMode.FULL_ACCESS,marker+"-region");regionIds.add(region.getId());
                proof.put("regionId",region.getId());save();
                regions.addRegionLocations(region.getId(),shared.getId());regions.addRegionMembers(region.getId(),home.getId());
                var after=storages.getNamesInStorageContext(role,home.getId(),true).stream().map(StorageResponse::getId).toList();
                proof.put("scopedWithRegion",after);save();
                assertThat(after).contains(home.getId(),shared.getId()).doesNotContain(hidden.getId(),external.getId());
                var flat=api.executeWithQueryParams(ApiEndpointDefinition.LOGISTICS_LOCATIONS,role,Map.of("q",marker,"size",100));
                proof.put("flatStatus",flat.statusCode());assertThat(flat.statusCode()).isEqualTo(200);
                proof.put("flatOwnedIds",flat.jsonPath().getList("id",Long.class));save();
                var tree=api.execute(ApiEndpointDefinition.LOGISTICS_LOCATION_TREE,role);
                proof.put("treeStatus",tree.statusCode());save();assertThat(tree.statusCode()).isEqualTo(200);
                var ids=new HashSet<Long>();flatten(JSON.readTree(tree.asString()),ids);
                proof.put("treeOwnedIds",owned.stream().map(StorageResponse::getId).filter(ids::contains).toList());save();
                try(var bc=browser.getBrowser().newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true))) {
                    String domain=java.net.URI.create(ConfigProvider.getBaseUrl()).getHost();
                    for(var c:api.sessionCookies(role).entrySet())bc.addCookies(List.of(new Cookie(c.getKey(),c.getValue()).setDomain(domain).setPath("/")));
                    bc.addInitScript("localStorage.setItem('selectedStorageId', '"+home.getId()+"');localStorage.setItem('selectedStorageId:"+actor.username()+"', '"+home.getId()+"');");
                    var page=bc.newPage();page.setDefaultTimeout(20000);var ui=new TransportRequestsPage(page);
                    ui.create();
                    for(String side:List.of("from","to")) {
                        ui.testId("logistics-place-"+side+"-trigger").click();
                        ui.testId("logistics-place-"+side+"-search").fill(hidden.getName());
                        // Both deployed variants (remote autocomplete and local tree search) settle via DOM.
                        page.waitForCondition(()->ui.testId("logistics-place-"+side+"-option-"+hidden.getId()).count()>0
                            || page.getByText("У довідниках такого немає.",new Page.GetByTextOptions().setExact(true)).count()>0);
                        page.screenshot(new Page.ScreenshotOptions().setPath(audit.resolve(side+"-hidden-location.png")).setFullPage(true));
                        boolean offered=ui.testId("logistics-place-"+side+"-option-"+hidden.getId()).count()>0;
                        proof.put(side+"HiddenOffered",offered);save();
                        if(offered) {
                            ui.testId("logistics-place-"+side+"-option-"+hidden.getId()).click();
                            proof.put(side+"SelectedText",ui.testId("logistics-place-"+side+"-trigger").innerText());
                        } else page.keyboard().press("Escape");
                        save();
                    }
                    page.screenshot(new Page.ScreenshotOptions().setPath(audit.resolve("selected-places.png")).setFullPage(true));
                }
                proof.put("diagnosticCompleted",true);save();
            } catch(Throwable e) {proof.put("error",e.toString());save();throw e;}
            finally {
                var errors=new ArrayList<String>();
                api.restoreDefaultSessionForRole(UserRole.SECONDARY_LOCATION_OWNER);
                try {users.deactivateTrackedUsers();for(var id:actorIds)assertThat(users.getUser(UserRole.ADMIN,id).isEnabled()).isFalse();}
                catch(Throwable e){errors.add("users: "+e);}
                try {TestArtifactCleanup.cleanupRegionsAndStorages(regions,storages);}
                catch(Throwable e){errors.add("cleanup: "+e);}
                for(var s:owned)try {assertThat(storages.getById(UserRole.ADMIN,s.getId()).getActive()).isFalse();}
                catch(Throwable e){errors.add("location "+s.getId()+": "+e);}
                for(var id:regionIds)try {assertThat(api.execute(ApiEndpointDefinition.STORAGE_REGION_GET_BY_ID,UserRole.ADMIN,null,id).statusCode()).isEqualTo(404);}
                catch(Throwable e){errors.add("region "+id+": "+e);}
                proof.put("cleanupErrors",errors);proof.put("cleanupVerified",errors.isEmpty());save();
                assertThat(errors).isEmpty();
            }
        }
    }
}
