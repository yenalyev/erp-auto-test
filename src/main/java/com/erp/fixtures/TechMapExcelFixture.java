package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.BusinessRole;
import com.erp.enums.LocationFeature;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.StorageKind;
import com.erp.enums.StorageRelation;
import com.erp.enums.UserRole;
import com.erp.models.query.TechnologicalMapListQuery;
import com.erp.models.request.ResourceCategoryRequest;
import com.erp.models.request.ResourceRequest;
import com.erp.models.request.ResourceUsageRequest;
import com.erp.models.request.StorageRequest;
import com.erp.models.request.TechnologicalMapAlternativeGroupRequest;
import com.erp.models.request.TechnologicalMapAlternativeGroupResourceRequest;
import com.erp.models.request.TechnologicalMapRequest;
import com.erp.models.response.ResourceResponse;
import com.erp.models.response.ResourceCategoryResponse;
import com.erp.models.response.StorageResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.test_context.TestContext;
import com.erp.test_context.ContextKey;
import com.erp.utils.auth.PlaywrightSessionProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

public class TechMapExcelFixture {
    private static final UserRole ADMIN = UserRole.ADMIN;
    private static final UserRole READER = UserRole.DYNAMIC_LOCATION_OWNER;
    private final ApiExecutor api;
    private final TestContext context;
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final UserFixture users;
    private final List<StorageResponse> locations = new ArrayList<>();
    private final List<ResourceResponse> createdResources = new ArrayList<>();
    private final List<TechnologicalMapResponse> createdMaps = new ArrayList<>();
    private final Set<Long> archivedMapIds = new HashSet<>();
    private final Set<Long> historicalMapIds = new HashSet<>();
    private boolean readerBound;

    public final TechnologicalMapFixture maps;
    public final String marker = "tm-xlsx-" + UUID.randomUUID().toString().substring(0, 8);
    public StorageResponse parent, work, outside;
    public ResourceResponse raw, product;
    public TechnologicalMapResponse production, otherProduct, archived, cutting, foreign;
    private ResourceResponse alternate, secondAlternate, otherOutput;
    private ResourceCategoryResponse productCategory;
    private Long sharedCategoryId;

    public TechMapExcelFixture(TestContext context, ApiExecutor api) {
        this.context = context;
        this.api = api;
        storages = new StorageFixture(context, api);
        resources = new ResourceFixture(context, api);
        users = new UserFixture(context, api);
        maps = new TechnologicalMapFixture(context, api);
    }

    @Step("Створити власні локації, ресурси та п'ять техкарт для експорту")
    public void prepare() {
        parent = track(storages.createStorage(StorageRequest.builder()
                .name(StorageDataFactory.uniqueName(marker + "-parent"))
                .kind(StorageKind.LOCATION).relation(StorageRelation.INTERNAL).accessMode(StorageAccessMode.FULL_ACCESS)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT, LocationFeature.PRODUCE)).build()));
        var branch = track(storages.createProductionStorage(parent.getId(), marker + "-branch"));
        work = track(storages.createProductionStorage(branch.getId(), marker + "-work"));
        var outsideParent = track(storages.createRootStorage(marker + "-outside-parent"));
        outside = track(storages.createProductionStorage(outsideParent.getId(), marker + "-outside"));
        resources.fetchSharedUnit(1);
        resources.fetchSharedResourceCategory();
        sharedCategoryId = context.get(ContextKey.SHARED_RESOURCE_CATEGORY_ID);
        raw = resource("raw");
        productCategory = createProductCategory();
        product = resources.createUniqueResource(marker + "-product-", productCategory.getId());
        createdResources.add(product);
        otherOutput = resource("control");
        alternate = resource("alt-a");
        secondAlternate = resource("alt-b");

        var group = TechnologicalMapAlternativeGroupRequest.builder().name("Заміна сировини")
                .alternativeResources(List.of(alternative(alternate, 0.25, true),
                        alternative(secondAlternate, 0.75, false))).build();
        production = create(request("production", "PRODUCTION", work, product).groups(List.of(group)).build());
        maps.updateNotes(ADMIN, production.getId(), work.getId(), tag());
        otherProduct = create(request("control", "PRODUCTION", work, otherOutput).build());
        archived = create(request("archived", "DISASSEMBLE", work, product).build());
        archive(archived);
        cutting = create(request("cutting", "CUTTING", work, product)
                .output(List.of(new ResourceUsageRequest(product.getId(), 2.0),
                        new ResourceUsageRequest(otherOutput.getId(), 3.0))).build());
        foreign = create(request("outside", "PRODUCTION", outside, product).build());
        createdMaps.replaceAll(map -> maps.getById(ADMIN, map.getId(), locationId(map)));
        Allure.addAttachment("Власні тестові дані", marker + ", locations=" + locations.stream()
                .map(StorageResponse::getId).toList() + ", maps=" + createdMaps.stream()
                .map(TechnologicalMapResponse::getId).toList() + ", resources=" + createdResources.stream()
                .map(ResourceResponse::getId).toList());
    }

    public List<List<String>> productionRows() {
        return List.of(row(production, "Виготовлення", "Активна", raw, "1.5", "Вхід", ""),
                row(production, "Виготовлення", "Активна", alternate, "0.25", "Вхід", "Заміна сировини"),
                row(production, "Виготовлення", "Активна", secondAlternate, "0.75", "Вхід", "Заміна сировини"),
                row(production, "Виготовлення", "Активна", product, "2", "Вихід", ""));
    }

    public List<List<String>> archivedRows() {
        return List.of(row(archived, "Розбір", "Архівна", raw, "1.5", "Вхід", ""),
                row(archived, "Розбір", "Архівна", product, "2", "Вихід", ""));
    }

    public List<List<String>> activeProductionRows() {
        var rows = new ArrayList<>(productionRows());
        rows.add(row(otherProduct, "Виготовлення", "Активна", raw, "1.5", "Вхід", ""));
        rows.add(row(otherProduct, "Виготовлення", "Активна", otherOutput, "2", "Вихід", ""));
        return rows;
    }

    public List<List<String>> cuttingRows() {
        return List.of(row(cutting, "Розкрій", "Активна", raw, "1.5", "Вхід", ""),
                row(cutting, "Розкрій", "Активна", product, "2", "Вихід", ""),
                row(cutting, "Розкрій", "Активна", otherOutput, "3", "Вихід", ""));
    }

    public List<List<String>> allRows() {
        var rows = new ArrayList<>(productionRows());
        rows.addAll(archivedRows());
        rows.addAll(cuttingRows());
        rows.addAll(List.of(row(otherProduct, "Виготовлення", "Активна", raw, "1.5", "Вхід", ""),
                row(otherProduct, "Виготовлення", "Активна", otherOutput, "2", "Вихід", ""),
                row(foreign, "Виготовлення", "Активна", raw, "1.5", "Вхід", ""),
                row(foreign, "Виготовлення", "Активна", product, "2", "Вихід", "")));
        return rows;
    }

    public TechnologicalMapListQuery productionFilter() {
        return TechnologicalMapListQuery.builder().storageId(work.getId()).name(marker)
                .productTerm(product.getName()).isActive(true).type("PRODUCTION").build();
    }

    public String tag() {
        return "#" + marker;
    }

    @Step("Створити нову версію карти зі зміненою кількістю виходу")
    public TechnologicalMapResponse createPreviousVersion() {
        var request = request("history", "PRODUCTION", work, product).build();
        var original = create(request);
        var revision = request.toBuilder().saveMode("MINOR").output(List.of(new ResourceUsageRequest(product.getId(), 4.0))).build();
        var response = maps.updateTechMap(ADMIN, original.getId(), revision);
        assertThat(response.statusCode()).as(response.asString()).isEqualTo(200);
        var revised = response.as(TechnologicalMapResponse.class);
        trackRevision(original, revised);
        return original;
    }

    @Step("Створити окрему карту для редагування через UI")
    public TechnologicalMapResponse createVersionCandidate() {
        return create(request("ui-history", "PRODUCTION", work, product).build());
    }

    @Step("Відстежити збережену версію та звірити обидва рецепти повторним GET")
    public void trackRevision(TechnologicalMapResponse original, TechnologicalMapResponse revised) {
        // Register before assertions so cleanup also covers a malformed successful response.
        createdMaps.add(revised);
        assertThat(revised.getId()).isNotEqualTo(original.getId());
        archivedMapIds.add(original.getId());
        historicalMapIds.add(original.getId());
        assertThat(revised.getGroupId()).isEqualTo(original.getGroupId());
        assertThat(revised.getVersion()).isGreaterThan(original.getVersion());
        var persistedOriginal = maps.getById(ADMIN, original.getId(), work.getId());
        var persistedRevision = maps.getById(ADMIN, revised.getId(), work.getId());
        assertThat(persistedOriginal.getInput()).usingRecursiveComparison().isEqualTo(original.getInput());
        assertThat(persistedOriginal.getOutput()).usingRecursiveComparison().isEqualTo(original.getOutput());
        assertThat(persistedRevision.getInput()).usingRecursiveComparison().isEqualTo(original.getInput());
        assertThat(persistedRevision.getOutput().getFirst().getAmount()).isEqualTo(4.0);
        for (var sibling : createdMaps) {
            if (!sibling.getId().equals(original.getId()) && !sibling.getId().equals(revised.getId())) {
                assertThat(maps.getById(ADMIN, sibling.getId(), locationId(sibling)))
                        .usingRecursiveComparison().ignoringCollectionOrder().isEqualTo(sibling);
            }
        }
        createdMaps.replaceAll(map -> map.getId().equals(original.getId()) ? persistedOriginal
                : map.getId().equals(revised.getId()) ? persistedRevision : map);
    }

    public TechnologicalMapResponse latestVersionOf(TechnologicalMapResponse original) {
        return createdMaps.stream().filter(map -> map.getGroupId().equals(original.getGroupId()))
                .max(java.util.Comparator.comparing(TechnologicalMapResponse::getVersion)).orElseThrow();
    }

    public List<List<String>> latestVersionRows(TechnologicalMapResponse latest, String status) {
        return List.of(row(latest, "Виготовлення", status, raw, "1.5", "Вхід", ""),
                row(latest, "Виготовлення", status, product, "4", "Вихід", ""));
    }

    @Step("Архівувати створену актуальну версію та звірити статус GET")
    public void archiveVersion(TechnologicalMapResponse latest) {
        assertOwned(latest);
        archive(latest);
        assertArchiveState(latest, true);
    }

    @Step("Відстежити архівацію власної версії через UI та звірити GET")
    public void trackArchivedVersion(TechnologicalMapResponse latest) {
        assertOwned(latest);
        archivedMapIds.add(latest.getId());
        assertArchiveState(latest, true);
    }

    private void assertOwned(TechnologicalMapResponse map) {
        assertThat(createdMaps).extracting(TechnologicalMapResponse::getId).contains(map.getId());
    }

    @Step("Надати читачу доступ до власної виробничої локації")
    public void bindReader(PlaywrightSessionProvider playwright) {
        var actor = users.createBusinessActor(playwright, BusinessRole.BUSINESS_UNIT_OWNER,
                List.of(work), List.of(TechMapPdfFixture.READ));
        readerBound = true;
        api.setSessionForRole(READER, actor.username(), actor.password());
    }

    @Step("Звірити картки повторним GET після експорту")
    public void assertUnchanged() {
        for (var map : createdMaps) {
            assertThat(maps.getById(ADMIN, map.getId(), locationId(map)))
                    .usingRecursiveComparison().ignoringCollectionOrder().isEqualTo(map);
            assertArchiveState(map, archivedMapIds.contains(map.getId()));
        }
    }

    @Step("Архівувати лише створені карти, ресурси та локації і звірити GET")
    public void cleanup() {
        List<String> errors = new ArrayList<>();
        createdMaps.reversed().forEach(map -> attempt(errors, () -> {
            if (!archivedMapIds.contains(map.getId()) || historicalMapIds.contains(map.getId())) {
                archive(map);
            }
            assertArchiveState(map, true);
        }));
        createdResources.forEach(resource -> attempt(errors, () -> {
            if (product != null && resource.getId().equals(product.getId())) {
                resources.update(ADMIN, resource.getId(), ResourceRequest.builder().name(resource.getName())
                        .measurementUnitId(resource.getUnit().getId()).categoryId(sharedCategoryId).build());
            }
            assertThat(resources.deactivate(ADMIN, resource.getId()).statusCode()).isIn(200, 204);
            assertThat(resources.getById(ADMIN, resource.getId()).getActive()).isFalse();
        }));
        if (productCategory != null) {
            attempt(errors, this::deleteProductCategory);
        }
        locations.reversed().forEach(location -> attempt(errors, () -> storages.archiveOwnedEmptyStorage(location, locations)));
        attempt(errors, users::deactivateTrackedUsers);
        if (readerBound) {
            attempt(errors, () -> api.restoreDefaultSessionForRole(READER));
        }
        Allure.addAttachment("Підсумок cleanup", marker + ", errors=" + errors);
        assertThat(errors).as("Cleanup %s", marker).isEmpty();
    }

    private void archive(TechnologicalMapResponse map) {
        var response = maps.deactivateTechMap(ADMIN, map.getId(), locationId(map));
        assertThat(response.statusCode()).as(response.asString()).isIn(200, 204);
        archivedMapIds.add(map.getId());
    }

    private void assertArchiveState(TechnologicalMapResponse map, boolean archivedState) {
        var query = TechnologicalMapListQuery.builder().storageId(locationId(map)).name(map.getName())
                .type(map.getType()).isActive(!archivedState).build();
        if (historicalMapIds.contains(map.getId()) && archivedState) {
            // Historical versions belong to the versions view, not separate list rows.
            assertThat(maps.getVersionsByGroupId(ADMIN, map.getGroupId(), locationId(map)))
                    .extracting(TechnologicalMapResponse::getId).contains(map.getId());
            assertThat(maps.listByQuery(ADMIN, query.toBuilder().isActive(true).build()))
                    .extracting(TechnologicalMapResponse::getId).doesNotContain(map.getId());
            return;
        }
        assertThat(maps.listByQuery(ADMIN, query)).extracting(TechnologicalMapResponse::getId)
                .contains(map.getId());
    }

    private static Long locationId(TechnologicalMapResponse map) {
        return map.getStorages().iterator().next().getId();
    }

    private StorageResponse track(StorageResponse storage) {
        locations.add(storage);
        return storage;
    }

    private ResourceResponse resource(String suffix) {
        var resource = resources.createUniqueResource(marker + "-" + suffix + "-");
        createdResources.add(resource);
        return resource;
    }

    private ResourceCategoryResponse createProductCategory() {
        var response = api.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_CREATE, ADMIN,
                ResourceCategoryRequest.builder().name(marker + "-product-category").build());
        assertThat(response.statusCode()).as(response.asString()).isIn(200, 201);
        return response.as(ResourceCategoryResponse.class);
    }

    private void deleteProductCategory() {
        var deletion = api.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_DELETE, ADMIN, null,
                productCategory.getId());
        assertThat(deletion.statusCode()).as(deletion.asString()).isIn(200, 204);
        var readback = api.execute(ApiEndpointDefinition.RESOURCE_CATEGORY_GET_ALL, ADMIN);
        assertThat(readback.statusCode()).isEqualTo(200);
        assertThat(readback.jsonPath().getList("id", Long.class)).doesNotContain(productCategory.getId());
    }

    private TechnologicalMapResponse create(TechnologicalMapRequest request) {
        var map = maps.createTechMapWithRequest(ADMIN, request);
        createdMaps.add(map);
        return map;
    }

    private TechnologicalMapRequest.TechnologicalMapRequestBuilder request(
            String suffix, String type, StorageResponse storage, ResourceResponse output) {
        return TechnologicalMapRequest.builder().name(marker + "-" + suffix).type(type)
                .storageIds(Set.of(storage.getId())).input(List.of(new ResourceUsageRequest(raw.getId(), 1.5)))
                .output(List.of(new ResourceUsageRequest(output.getId(), 2.0)));
    }

    private static TechnologicalMapAlternativeGroupResourceRequest alternative(ResourceResponse resource,
                                                                             double amount, boolean isDefault) {
        return TechnologicalMapAlternativeGroupResourceRequest.builder().resourceId(resource.getId())
                .amount(amount).isDefault(isDefault).build();
    }

    private static List<String> row(TechnologicalMapResponse map, String type, String status,
                                    ResourceResponse resource, String amount, String direction, String group) {
        return List.of(map.getId().toString(), map.getName(), type, status, resource.getName(),
                resource.getUnit().getShortName(), amount, direction, group);
    }

    private static void attempt(List<String> errors, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException | AssertionError failure) {
            errors.add(failure.toString());
        }
    }
}
