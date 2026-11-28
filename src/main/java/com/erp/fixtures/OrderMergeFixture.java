package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.order.OrderDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.*;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.erp.validators.SchemaRegistry;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.assertj.core.api.SoftAssertions;
import com.erp.utils.config.LocalFixtureEnvironment;

import java.math.BigDecimal;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Own requester locations, separate gathering handler, destinations and resources. No stand owner IDs. */
public class OrderMergeFixture extends BaseFixture {
    public final String marker = "order-merge-" + UUID.randomUUID();
    public final ApiExecutor api;
    public final UserFixture users;
    public final OrderFixture orders;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final InventoryFixture inventory;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> ownResources = new ArrayList<>();
    private final Set<Long> ownOrders = Collections.synchronizedSet(new LinkedHashSet<>());
    private final Set<Long> cleanedOrders = new HashSet<>();
    private final List<UserFixture.BusinessActor> actors = new ArrayList<>();
    private final Map<Long,String> deliveryParcels = new LinkedHashMap<>();
    public StorageResponse root, a, b, fly1, fly2, gathering;
    public ResourceResponse r1, r2;
    public UserFixture.BusinessActor manager, head, reader, handlerHead;
    private boolean gatheringStockSeeded;
    public static final UserRole MANAGER = UserRole.ORDER_ADMIN;
    public static final UserRole HEAD = UserRole.ORDER_GATHERER;
    public static final UserRole READER = UserRole.DYNAMIC_GLOBAL_ACTOR;
    public OrderResponse first, second, control;
    public List<OrderCommentResponse> sourceComments;
    public List<OrderResponse> before;
    private Map<Long,List<StorageItemResponse>> stockBefore;

    public OrderMergeFixture(TestContext context, ApiExecutor api) {
        super(context, api); this.api = api;
        users = new UserFixture(context,api); orders = new OrderFixture(context,api);
        storages = new StorageFixture(context,api); resources = new ResourceFixture(context,api);
        inventory = new InventoryFixture(context,api);
    }
    private StorageResponse own(StorageResponse s) { locations.add(s); manifest(); return s; }

    @Step("Власні локації/ресурси та справжні ролі адміністратора замовлень, керівника orderHub і читача")
    public void prepare(PlaywrightSessionProvider provider) {
        assertThat(LocalFixtureEnvironment.allows("dev"))
                .as("Order merge fixture requires dev or an isolated local worker").isTrue();
        root=own(storages.createRootStorage(marker+"-root-"));
        a=own(storages.createStorage(StorageDataFactory.childStorage(root.getId(),marker+"-requester-A-")
                .features(Set.of(LocationFeature.RELOCATIONS,LocationFeature.EQUIPMENT,LocationFeature.ORDERS,LocationFeature.ORDER_HUB)).orderHub(true).build()));
        b=own(storages.createStorage(StorageDataFactory.childStorage(root.getId(),marker+"-requester-B-")
                .features(Set.of(LocationFeature.RELOCATIONS,LocationFeature.EQUIPMENT,LocationFeature.ORDERS)).build()));
        fly1=own(storages.createFlyPointStorage(a.getId(),marker+"-point1-"));
        fly2=own(storages.createFlyPointStorage(a.getId(),marker+"-point2-"));
        resources.fetchSharedUnit(1); resources.fetchSharedResourceCategory();
        r1=resources.createUniqueResource(marker+"-r1-");ownResources.add(r1);manifest();
        r2=resources.createUniqueResource(marker+"-r2-");ownResources.add(r2);manifest();
        manager=users.createBusinessActor(provider,BusinessRole.ORDER_ADMIN,List.of(a,b)); actors.add(manager);manifest();
        head=users.createBusinessActor(provider,BusinessRole.BUSINESS_UNIT_OWNER,List.of(a));actors.add(head);manifest();
        reader=users.createPermissionActor(provider,List.of(),List.of("order.read"));actors.add(reader);manifest();
        bind(MANAGER,manager);bind(HEAD,head);bind(READER,reader);
        assertThat(storages.getById(UserRole.ADMIN,a.getId()).getFeatures()).contains(LocationFeature.ORDER_HUB,LocationFeature.ORDERS);
    }
    private void bind(UserRole slot,UserFixture.BusinessActor actor) { api.setSessionForRole(slot,actor.username(),actor.password()); }

    @Step("Два нові замовлення однієї точки, коментарі та незачеплений контрольний запис")
    public void arrange() {
        // Role tests bind HEAD to the separate gathering location; reset before requester comments.
        bind(HEAD,head);
        first=create(a,fly1,Map.of(r1.getId(),1.25,r2.getId(),3.0));
        second=create(a,fly1,Map.of(r1.getId(),2.75,r2.getId(),4.5));
        control=create(a,fly1,Map.of(r2.getId(),11.0));
        comment(first,marker+" перший\nДоставити обережно <текст>",UserRole.ADMIN);
        comment(second,marker+" другий — примітка №2",HEAD);
        sourceComments=new ArrayList<>(orders.getComments(UserRole.ADMIN,first.getId()));
        sourceComments.addAll(orders.getComments(UserRole.ADMIN,second.getId()));
        snapshot();
    }
    public OrderResponse create(StorageResponse location,StorageResponse destination,Map<Long,Double> quantities) {
        var request=OrderDataFactory.buildMultiLineOrderRequest(location.getId(),quantities);
        request.setNeedBy(java.time.LocalDate.now(java.time.ZoneId.of("Europe/Kyiv")).plusDays(7));
        if(destination!=null)request.setDestinationFlyPointId(destination.getId());
        var response=api.execute(ApiEndpointDefinition.ORDER_POST_CREATE,UserRole.ADMIN,request);
        track(response);ok(response);SchemaRegistry.validateIfSuccess(response,ApiEndpointDefinition.ORDER_POST_CREATE);
        return response.as(OrderResponse.class);
    }
    private void comment(OrderResponse order,String text,UserRole role) {
        ok(api.execute(ApiEndpointDefinition.ORDER_POST_COMMENT,role,new OrderCommentRequest(text),order.getId()));
    }
    public void track(Response response) {
        if(response.statusCode()>=200&&response.statusCode()<300) { ownOrders.add(response.jsonPath().getLong("id"));manifest(); }
    }
    @Step("POST merge: точний клієнтський body storageId/orderIds")
    public Response merge(UserRole role,Long storageId,List<Long> ids) {
        var response=api.execute(ApiEndpointDefinition.ORDER_POST_MERGE,role,new OrderMergeRequest(storageId,ids));track(response);return response;
    }
    public Response merge(UserRole role) { return merge(role,a.getId(),List.of(first.getId(),second.getId())); }
    public OrderResponse read(long id) { var r=api.execute(ApiEndpointDefinition.ORDER_GET_BY_ID,UserRole.ADMIN,null,id);ok(r);return r.as(OrderResponse.class); }
    public List<OrderResponse> list() {
        var result=new ArrayList<OrderResponse>();
        for(var location:List.of(a,b)) {
            for(int pageNo=0;pageNo<100;pageNo++) {
                var response=api.executeWithQueryParams(ApiEndpointDefinition.ORDER_GET_PAGE,UserRole.ADMIN,Map.of("storageIds",location.getId(),"size",200,"page",pageNo));
                ok(response);var page=response.as(PagedOrderResponse.class);
                assertThat(page.getContent()).allSatisfy(o->assertThat(o.getStorage().getId()).isEqualTo(location.getId()));
                result.addAll(page.getContent());
                if(page.resolveTotalPages()==null||pageNo+1>=page.resolveTotalPages())break;
                assertThat(pageNo).as("Bounded own-location pagination").isLessThan(99);
            }
        }
        return result;
    }
    private Map<Long,List<StorageItemResponse>> stock() {
        var result=new LinkedHashMap<Long,List<StorageItemResponse>>();
        for(var l:locations)result.put(l.getId(),inventory.listItems(l.getId(),UserRole.ADMIN));return result;
    }
    public void snapshot() {
        before=list().stream().map(o->{var full=read(o.getId());full.setComments(orders.getComments(UserRole.ADMIN,o.getId()));return full;}).toList();
        stockBefore=stock();
    }
    private static List<String> comments(List<OrderCommentResponse> comments) {
        return comments.stream().map(c->c.getText()+"|"+c.getAuthorName()+"|"+c.getCreatedAt()).sorted().toList();
    }
    public void assertUnchanged() {
        assertThat(list()).extracting(OrderResponse::getId).containsExactlyInAnyOrderElementsOf(before.stream().map(OrderResponse::getId).toList());
        for(var old:before) {
            assertThat(read(old.getId())).usingRecursiveComparison().ignoringFields("unreadCommentsCount","comments").isEqualTo(old);
            assertThat(comments(orders.getComments(UserRole.ADMIN,old.getId()))).isEqualTo(comments(old.getComments()));
        }
        assertStockUnchanged();
    }
    public void assertStockUnchanged() { assertThat(stock()).usingRecursiveComparison().ignoringFieldsMatchingRegexes(".*\\.version").isEqualTo(stockBefore); }
    public static void assertLines(OrderResponse order,Map<Long,Double> expected) {
        var actual=new LinkedHashMap<Long,BigDecimal>();
        for(var line:order.getLines()) { assertThat(actual).doesNotContainKey(line.getResource().getId());actual.put(line.getResource().getId(),line.getQuantity()); }
        assertThat(actual.keySet()).containsExactlyInAnyOrderElementsOf(expected.keySet());
        expected.forEach((id,qty)->assertThat(actual.get(id)).isEqualByComparingTo(BigDecimal.valueOf(qty)));
    }
    @Step("GET: єдине нове замовлення, точні суми і коментарі; старі завершені, control/залишки незмінні")
    public void assertMerged(long newId) {
        var merged=read(newId); assertThat(newId).isNotIn(first.getId(),second.getId());
        assertThat(merged.getStorage().getId()).isEqualTo(a.getId());
        assertThat(merged.getDestination().getId()).isEqualTo(fly1.getId());
        assertLines(merged,Map.of(r1.getId(),4.0,r2.getId(),7.5));
        var inherited=comments(orders.getComments(UserRole.ADMIN,newId));
        for(String c:comments(sourceComments))assertThat(Collections.frequency(inherited,c)).as("Inherited comment exactly once").isEqualTo(1);
        for(var source:List.of(first,second))assertThat(read(source.getId()).getState()).isIn(OrderState.MERGED,OrderState.CANCELLED,OrderState.DONE);
        assertThat(read(control.getId())).usingRecursiveComparison().ignoringFields("unreadCommentsCount","comments").isEqualTo(control);
        assertThat(list()).hasSize(before.size()+1);assertStockUnchanged();
        Allure.addAttachment("Merged persisted order",merged.toString()+"\ncomments="+inherited);
    }
    public void inProgress(OrderResponse order) { orders.takeToWork(UserRole.ADMIN,order.getId(),order.getStorage().getId()); }

    @Step("Підготувати READY_TO_DELIVER штатними take-work/gathering/booking/ready")
    public void ready(OrderResponse order) {
        inProgress(order);
        ensureGathering(order);
        if(!gatheringStockSeeded) {
            gatheringStockSeeded = true;
            // Use an inventory adjustment on the owned location so setup creates no supplier invoice to reconcile.
            inventory.resetResourceStock(gathering.getId(), r1.getId(), 30.0, UserRole.ADMIN);
        }
        orders.setGathering(UserRole.ADMIN,order.getId(),order.getStorage().getId(),gathering.getId());
        orders.book(UserRole.ADMIN,order.getId(),order.getStorage().getId(),r1.getId(),1.0);
        orders.markReadyToDeliver(UserRole.ADMIN,order.getId(),order.getStorage().getId());
        assertThat(read(order.getId()).getState()).isEqualTo(OrderState.READY_TO_DELIVER);
    }
    private void ensureGathering(OrderResponse order) {
        if(gathering==null) {
            var candidates=orders.getGatheringLocations(UserRole.ADMIN,order.getId(),order.getStorage().getId());
            var anchor=candidates.stream().filter(candidate->!StorageDataFactory.isAutotestUniqueName(candidate.getName())).findFirst();
            assertThat(anchor).as("Stable read-only availability anchor; never nest under another test run").isPresent();
            // Existing candidate is only a read-only ancestry anchor. All stock and mutations are on owned descendants.
            var parent=own(storages.createChildStorage(anchor.orElseThrow().getId(),marker+"-ready-parent-"));
            gathering=own(storages.createStorage(StorageDataFactory.childStorage(parent.getId(),marker+"-gathering-H-")
                    .features(Set.of(LocationFeature.RELOCATIONS,LocationFeature.EQUIPMENT,
                            LocationFeature.ORDERS,LocationFeature.ORDER_HUB)).orderHub(true).build()));
            assertThat(storages.getById(UserRole.ADMIN,gathering.getId()).getFeatures())
                    .contains(LocationFeature.ORDERS,LocationFeature.ORDER_HUB);
        }
    }
    @Step("Локація-обробник — окрема Локація збору; HEAD grant лише на обробнику або лише на замовнику")
    public UserFixture.BusinessActor prepareHandlerOrders(PlaywrightSessionProvider provider,boolean onGathering) {
        for(var source:List.of(first,second)) {
            inProgress(source);ensureGathering(source);
            orders.setGathering(UserRole.ADMIN,source.getId(),a.getId(),gathering.getId());
            var persisted=read(source.getId());
            assertThat(persisted.getState()).isEqualTo(OrderState.IN_PROGRESS);
            assertThat(persisted.getStorage().getId()).isEqualTo(a.getId());
            assertThat(persisted.getGatheringStorage().getId()).isEqualTo(gathering.getId()).isNotEqualTo(a.getId());
        }
        if(onGathering&&handlerHead==null) {
            handlerHead=users.createBusinessActor(provider,BusinessRole.BUSINESS_UNIT_OWNER,List.of(gathering));
            actors.add(handlerHead);manifest();
        }
        var actor=onGathering?handlerHead:head;bind(HEAD,actor);
        assertThat(actor.storageIds()).containsExactly(onGathering?gathering.getId():a.getId());
        sourceComments=new ArrayList<>(orders.getComments(UserRole.ADMIN,first.getId()));
        sourceComments.addAll(orders.getComments(UserRole.ADMIN,second.getId()));
        snapshot();
        Allure.addAttachment("Requester versus gathering handler",Map.of("requesterId",a.getId(),
                "gatheringId",gathering.getId(),"headLocationIds",actor.storageIds(),
                "sourceOrderIds",List.of(first.getId(),second.getId())).toString());
        Allure.addAttachment("Scoped head effective permissions",users.getMe(HEAD).toString());
        return actor;
    }
    private synchronized void manifest() {
        try {
            var path=Path.of(System.getProperty("test.output.directory","target"),marker+"-owned.json");Files.createDirectories(path.getParent());
            new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(path.toFile(),Map.of("marker",marker,"environment",System.getProperty("env","dev"),
                    "locations",locations.stream().map(l->Map.of("id",l.getId(),"name",l.getName())).toList(),
                    "resources",ownResources.stream().map(r->Map.of("id",r.getId(),"name",r.getName())).toList(),
                    "orders",List.copyOf(ownOrders),"users",actors.stream().map(UserFixture.BusinessActor::userId).toList(),
                    "deliveryOrderIds",List.copyOf(deliveryParcels.keySet())));
        }catch(Exception e){throw new IllegalStateException("Own merge manifest",e);}
    }
    @Step("Прибрати активні власні замовлення після кожного тесту, перевірити відсутність активних броней")
    public void cleanupOrders() {
        if(a==null||b==null||ownOrders.isEmpty())return;
        var soft=new SoftAssertions();
        for(var entry:deliveryParcels.entrySet())soft.check(()->{
            var parcels=parcels(entry.getKey());
            var parcel=parcels.stream().filter(p->entry.getValue().equals(p.get("token"))).findFirst().orElseThrow();
            if("AT_POINT".equals(parcel.get("position"))) {
                // FLY_POINT cannot use receive (LOCATION-only); current holder completes via deliver.
                ok(api.execute(ApiEndpointDefinition.PARCEL_POST_DELIVER,UserRole.ADMIN,null,entry.getValue()));
                assertThat(read(entry.getKey()).getState()).isEqualTo(OrderState.DONE);
                assertThat(parcels(entry.getKey())).anySatisfy(p->{assertThat(p.get("token")).isEqualTo(entry.getValue());assertThat(p.get("position")).isEqualTo("DELIVERED");});
            }
        });
        for(var order:list())soft.check(()->{
            assertThat(ownOrders).as("Never mutate an unknown order").contains(order.getId());
            if(cleanedOrders.contains(order.getId()))return;
            if(!Set.of(OrderState.MERGED,OrderState.CANCELLED,OrderState.DONE).contains(order.getState())) {
                ok(api.execute(ApiEndpointDefinition.ORDER_PUT_CANCEL,UserRole.ADMIN,new OrderCommentRequest(marker+" cleanup"),order.getId(),order.getStorage().getId()));
            }
            assertThat(read(order.getId()).getState()).isIn(OrderState.MERGED,OrderState.CANCELLED,OrderState.DONE);
            assertThat(orders.getBookings(UserRole.ADMIN,order.getId())).noneMatch(x->x.getState()==BookingState.ACTIVE);
            cleanedOrders.add(order.getId());
        });manifest();soft.assertAll();
    }
    @Step("Cleanup власних actor/resource/location з повторними GET; історичні MERGED/CANCELLED збережені")
    public void cleanup() {
        var soft=new SoftAssertions();soft.check(this::cleanupOrders);soft.check(users::deactivateTrackedUsers);
        for(var actor:actors)soft.check(()->assertThat(users.getUser(UserRole.ADMIN,actor.userId()).isEnabled()).isFalse());
        for(var slot:List.of(MANAGER,HEAD,READER))api.restoreDefaultSessionForRole(slot);
        if(gatheringStockSeeded)soft.check(()->inventory.resetResourceStock(gathering.getId(),r1.getId(),0,UserRole.ADMIN));
        if(!deliveryParcels.isEmpty())soft.check(()->inventory.resetResourceStock(fly1.getId(),r1.getId(),0,UserRole.ADMIN));
        for(var r:ownResources)soft.check(()->{assertThat(resources.deactivate(UserRole.ADMIN,r.getId()).statusCode()).isBetween(200,299);assertThat(resources.getById(UserRole.ADMIN,r.getId()).getActive()).isFalse();});
        for(var l:locations.reversed())soft.check(()->{assertThat(storages.archiveStorage(UserRole.ADMIN,l.getId())).isTrue();assertThat(storages.getById(UserRole.ADMIN,l.getId()).getActive()).isFalse();storages.untrackForCleanup(l.getId());});
        manifest();soft.assertAll();
    }
    @Step("Штатний початок доставки: READY → pack(boxCount=1) → receive на власній проміжній B")
    public void inDelivery(OrderResponse order) {
        ready(order);
        var packed=api.execute(ApiEndpointDefinition.ORDER_POST_PARCEL,UserRole.ADMIN,Map.of("boxCount",1),order.getId());
        ok(packed);String token=packed.jsonPath().getString("token");deliveryParcels.put(order.getId(),token);manifest();
        receiveParcel(token,b.getId(),"AT_HUB");
        assertThat(read(order.getId()).getState()).isEqualTo(OrderState.IN_DELIVERY);
    }
    private void receiveParcel(String token,Long location,String expectedPosition) {
        ok(api.execute(ApiEndpointDefinition.PARCEL_POST_RECEIVE,UserRole.ADMIN,
                Map.of("boxCount",1,"storageId",location,"expectedPosition",expectedPosition),token));
    }
    public List<Map<String,Object>> parcels(long orderId) {
        var response=api.execute(ApiEndpointDefinition.ORDER_GET_PARCELS,UserRole.ADMIN,null,orderId);ok(response);
        return response.jsonPath().getList("");
    }
    public static void ok(Response r){assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);}
}
