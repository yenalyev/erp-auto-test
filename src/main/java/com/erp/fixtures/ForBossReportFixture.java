package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.data.LocationProfileCatalog;
import com.erp.data.factories.ResourceDataFactory;
import com.erp.data.factories.inventory.InventoryDataFactory;
import com.erp.data.factories.relocation.RelocationDataFactory;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.RelocationState;
import com.erp.enums.UserRole;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.ContextKey;
import com.erp.test_context.TestContext;
import com.erp.utils.assertions.ForBossReportAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.YearMonth;
import java.util.*;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.enums.RelocationState.*;
import static org.assertj.core.api.Assertions.assertThat;

/** Owned source in the Cukrarnia tree, mixed cargo and suppliers, recipients outside it. */
public class ForBossReportFixture extends BaseFixture {
    public static final List<ApiEndpointDefinition> REPORTS = List.of(FOR_BOSS_TOTALS_GET, FOR_BOSS_AMMO_GET,
            FOR_BOSS_INITIATORS_GET, FOR_BOSS_UNITS_GET, FOR_BOSS_KIND_GET);
    public final String marker = "boss-" + UUID.randomUUID().toString().substring(0, 8);
    public final LocalDate today = LocalDate.now(ZoneId.of("Europe/Kyiv"));
    public final String month = YearMonth.from(today).toString();
    public final String previousMonth = YearMonth.from(today).minusMonths(1).toString();
    private final StorageFixture storages;
    private final ResourceFixture resources;
    private final RelocationFixture relocations;
    private final InventoryFixture inventory;
    private final IncidentFixture incidents;
    private final StorageRegionFixture regions;
    private final List<ResourceResponse> ownedResources = new ArrayList<>();
    private final List<RelocationResponse> owned = new ArrayList<>();
    private final Map<List<String>, Map<ApiEndpointDefinition, Map<String, BigDecimal>>> before = new HashMap<>();
    private final Map<List<String>, Map<String, BigDecimal>> excelBefore = new HashMap<>();
    public StorageResponse source, destination, cancelledOnlyDestination;
    private StorageResponse outsideParent;
    private ResourceResponse ammo, initiator, stuffA, stuffB, excludedMou, excludedOther;
    private Long lostId;

    public ForBossReportFixture(TestContext context, ApiExecutor executor) {
        super(context, executor);
        storages = new StorageFixture(context, executor);
        resources = new ResourceFixture(context, executor);
        relocations = new RelocationFixture(context, executor);
        inventory = new InventoryFixture(context, executor);
        incidents = new IncidentFixture(context, executor);
        regions = new StorageRegionFixture(context, executor);
    }

    public List<String> months(boolean multiple) {
        return multiple ? List.of(previousMonth, month) : List.of(month);
    }

    @Step("Arrange admin: розхідники двох категорій, постачальники, статуси та два місяці")
    public void prepare() {
        resources.fetchSharedUnit(1);
        Long root = LocationProfileCatalog.parentPool("TSUK_PARENT_UNITS").candidates().getFirst();
        outsideParent = storages.resolveSupplierParent();
        source = storages.createChildStorage(root, marker + "-source-");
        destination = storages.createChildStorage(outsideParent.getId(), marker + "-finished-");
        cancelledOnlyDestination = storages.createChildStorage(outsideParent.getId(), marker + "-cancelled-only-");
        // Category IDs are the report's business contract (ForBossAmmoRepository: 6=БЧ, 26=ініціатори).
        ammo = resource("ammo", 6L, true);
        initiator = resource("initiator", 26L, false);
        Response categoriesResponse = apiExecutor.execute(RESOURCE_CATEGORY_GET_ALL, UserRole.ADMIN, null);
        validateSuccess(categoriesResponse, "Read consumable categories");
        List<Long> categories = categoriesResponse.jsonPath().getList("$", ResourceCategoryResponse.class)
                .stream().map(ResourceCategoryResponse::getId)
                .filter(id -> !Set.of(2L, 6L, 26L, 8L, 4L, 5L).contains(id)).sorted().toList();
        assertThat(categories).as("Two eligible consumable categories").hasSizeGreaterThanOrEqualTo(2);
        stuffA = resource("stuff-a", categories.get(0), false);
        stuffB = resource("stuff-b", categories.get(1), false);
        excludedMou = resource("stuff-mou", categories.get(0), false, "МОУ");
        excludedOther = resource("stuff-other", categories.get(1), false, "Інші");
        seedOwnedStock();

        for (boolean multiple : List.of(false, true)) {
            List<String> months = months(multiple);
            Map<ApiEndpointDefinition, Map<String, BigDecimal>> snapshots = new EnumMap<>(ApiEndpointDefinition.class);
            for (ApiEndpointDefinition endpoint : REPORTS) snapshots.put(endpoint, report(endpoint, months));
            before.put(months, snapshots);
            // Independent API oracle: a broken export must fail its tests, not block all arrange.
            excelBefore.put(months, expectedExcel(snapshots));
        }

        send(destination, today, 1, FINISHED);
        send(cancelledOnlyDestination, today, 2, CANCELLED);
        send(destination, today, 3, CREATED);
        send(destination, today, 4, RETURNED);
        send(destination, today, 5, LOST);
        send(destination, today.withDayOfMonth(1).minusMonths(1), 7, FINISHED);
        Allure.addAttachment("Owned boss-report relocation IDs and verified states", owned.toString());
    }

    @Step("Поповнити запас тестового складу інвентаризацією")
    private void seedOwnedStock() {
        Map<Long, Double> amounts = new LinkedHashMap<>();
        ownedResources.forEach(resource -> amounts.put(resource.getId(), 1000.0));
        inventory.openSession(source.getId());
        try {
            inventory.conductInventory(source.getId(), UserRole.ADMIN, InventoryDataFactory.seedAmounts(amounts));
        } finally {
            inventory.closeSession(source.getId());
        }
    }

    private ResourceResponse resource(String suffix, Long category, boolean withKind) {
        return resource(suffix, category, withKind, "ПМ Цукрарня");
    }

    private ResourceResponse resource(String suffix, Long category, boolean withKind, String supplier) {
        List<ResourcePropertyRequest> properties = new ArrayList<>();
        properties.add(ResourcePropertyRequest.builder().name("Постачальник").value(supplier).build());
        if (withKind) properties.add(ResourcePropertyRequest.builder().name("Тип дії").value(marker).build());
        ResourceRequest request = ResourceDataFactory.uniqueResource(marker + "-" + suffix,
                testContext.get(ContextKey.SHARED_UNIT_ID), category).toBuilder().properties(properties).build();
        Response response = apiExecutor.execute(RESOURCE_CREATE, UserRole.ADMIN, request);
        validateSuccess(response, "Create owned boss-report resource");
        ResourceResponse resource = response.as(ResourceResponse.class);
        ownedResources.add(resource);
        return resource;
    }

    private void send(StorageResponse recipient, LocalDate date, int factor, RelocationState target) {
        Response response = relocations.sendRaw(UserRole.ADMIN, RelocationDataFactory.buildSendMultiItem(
                source.getId(), recipient.getId(), List.of(RelocationDataFactory.usage(ammo.getId(), 3 * factor),
                        RelocationDataFactory.usage(initiator.getId(), 5 * factor),
                        RelocationDataFactory.usage(stuffA.getId(), 7.25 * factor),
                        RelocationDataFactory.usage(stuffB.getId(), 11.5 * factor),
                        RelocationDataFactory.usage(excludedMou.getId(), 13 * factor),
                        RelocationDataFactory.usage(excludedOther.getId(), 17 * factor)), marker + "-" + target)
                .toBuilder().date(date).build());
        validateSuccess(response, "Send " + target);
        RelocationResponse row = response.as(RelocationResponse.class);
        owned.add(row);
        assertThat(row.getState()).isEqualTo(CREATED);
        if (target == LOST) {
            incidents.createIncident(UserRole.ADMIN, row, marker + "-lost");
            lostId = row.getId();
            row.setState(LOST);
        } else if (target != CREATED) {
            if (target == RETURNED) resolve(row, CANCELLED);
            resolve(row, target);
        }
        Response stored = apiExecutor.executeWithQueryParams(RELOCATION_GET_PAGE, UserRole.ADMIN,
                Map.of("fromIds", List.of(source.getId()), "toIds", List.of(recipient.getId()),
                        "states", List.of(target.name()), "size", 100));
        validateSuccess(stored, "Verify persisted relocation state");
        List<RelocationResponse> matches = stored.jsonPath().getList("content", RelocationResponse.class)
                .stream().filter(r -> row.getId().equals(r.getId())).toList();
        assertThat(matches).as("Persisted relocation %s", row.getId()).hasSize(1);
        assertThat(matches.getFirst().getState()).isEqualTo(target);
    }

    private void resolve(RelocationResponse row, RelocationState state) {
        RelocationResponse saved = relocations.resolve(UserRole.ADMIN, row.getId(),
                state == RETURNED ? source.getId() : row.getRecipient().getId(), state, marker, today);
        assertThat(saved.getState()).isEqualTo(state);
        row.setState(state);
    }

    @Step("Admin: прочитати {endpoint}, місяці {months}")
    public Map<String, BigDecimal> report(ApiEndpointDefinition endpoint, List<String> months) {
        return ForBossReportAssertions.snapshot(endpoint, apiExecutor.executeWithQueryParams(
                endpoint, UserRole.ADMIN, Map.of("months", months)));
    }

    public byte[] export(List<String> months) {
        Response response = apiExecutor.executeWithQueryParams(FOR_BOSS_EXPORT_GET,
                UserRole.ADMIN, Map.of("months", months));
        assertThat(response.statusCode()).as("Boss XLSX: %s", response.asString()).isEqualTo(200);
        byte[] bytes = response.asByteArray();
        Allure.addAttachment("Boss report " + months, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new java.io.ByteArrayInputStream(bytes), "xlsx");
        return bytes;
    }

    public Map<String, BigDecimal> baseline(ApiEndpointDefinition endpoint, List<String> months) {
        return before.get(months).get(endpoint);
    }

    private Map<String, BigDecimal> expectedExcel(
            Map<ApiEndpointDefinition, Map<String, BigDecimal>> snapshots) {
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        Map<String, BigDecimal> units = snapshots.get(FOR_BOSS_UNITS_GET);
        units.forEach((name, amount) -> result.put("unit/" + name, amount));
        result.put("unit/Сумарно", units.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
        Map<String, BigDecimal> groups = snapshots.get(FOR_BOSS_AMMO_GET);
        result.put("group/ПМ", groups.get("pmAmount"));
        result.put("group/СБС", groups.get("sbsAmount"));
        result.put("group/Інші", groups.get("othersAmount"));
        snapshots.get(FOR_BOSS_KIND_GET).forEach((name, amount) -> {
            if (!name.equals("<unspecified>")) result.put("kind/" + name, amount);
        });
        Map<String, String> misc = new LinkedHashMap<>();
        misc.put("initiatorCukrarniaAmount", "Ініціатори (Цукрарня)");
        misc.put("initiatorOtherAmount", "Ініціатори (Інші)");
        misc.put("detonatorCukrarniaAmount", "Детонатори (Цукрарня)");
        misc.put("detonatorOtherAmount", "Детонатори (Інші)");
        misc.put("vrAmount", "Вибухові речовини, кг");
        misc.put("zapalAmount", "Запалювальна суміш");
        misc.put("stuffAmount", "Розхідники");
        Map<String, BigDecimal> totals = snapshots.get(FOR_BOSS_TOTALS_GET);
        misc.forEach((field, label) -> result.put("misc/" + label, totals.get(field)));
        // The fixed subtotal must include consumables, independently of the workbook formula.
        result.put("misc/Сумарно", misc.keySet().stream().map(totals::get)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        return result;
    }

    public Map<String, BigDecimal> expectedDelta(ApiEndpointDefinition endpoint, boolean multiple) {
        BigDecimal ammoAmount = BigDecimal.valueOf(multiple ? 24 : 3);
        BigDecimal initiatorAmount = BigDecimal.valueOf(multiple ? 40 : 5);
        return switch (endpoint) {
            case FOR_BOSS_TOTALS_GET -> Map.of("amunitionAmount", ammoAmount,
                    "initiatorCukrarniaAmount", initiatorAmount,
                    "stuffAmount", new BigDecimal(multiple ? "150" : "18.75"));
            case FOR_BOSS_AMMO_GET -> Map.of("othersAmount", ammoAmount);
            case FOR_BOSS_INITIATORS_GET -> Map.of("othersAmount", initiatorAmount);
            case FOR_BOSS_UNITS_GET -> Map.of(destination.getName(), ammoAmount);
            case FOR_BOSS_KIND_GET -> Map.of(marker, ammoAmount);
            default -> throw new IllegalArgumentException("Not a boss report: " + endpoint);
        };
    }

    public void assertReport(ApiEndpointDefinition endpoint, boolean multiple) {
        List<String> months = months(multiple);
        Map<String, BigDecimal> actual = report(endpoint, months);
        if (endpoint == FOR_BOSS_UNITS_GET) assertThat(actual).as("Cancelled-only recipient has no report row")
                .doesNotContainKey(cancelledOnlyDestination.getName());
        ForBossReportAssertions.assertDelta(baseline(endpoint, months), actual,
                expectedDelta(endpoint, multiple));
    }

    public void assertExcel(byte[] bytes, boolean multiple) {
        BigDecimal amount = BigDecimal.valueOf(multiple ? 24 : 3);
        Map<String, BigDecimal> actual = ForBossReportAssertions.excel(bytes);
        assertThat(actual).as("Cancelled-only recipient has no Excel row")
                .doesNotContainKey("unit/" + cancelledOnlyDestination.getName());
        ForBossReportAssertions.assertDelta(excelBefore.get(months(multiple)), actual,
                Map.of("unit/" + destination.getName(), amount, "unit/Сумарно", amount,
                        "group/Інші", amount, "kind/" + marker, amount,
                        "misc/Ініціатори (Цукрарня)", BigDecimal.valueOf(multiple ? 40 : 5),
                        "misc/Розхідники", new BigDecimal(multiple ? "150" : "18.75"),
                        "misc/Сумарно", new BigDecimal(multiple ? "190" : "23.75")));
    }

    @Step("Cleanup: прибрати внесок власних даних у звіт, залишки та активні операції")
    public void cleanup() {
        List<Throwable> errors = new ArrayList<>();
        // Report uses current hierarchy: move only our sender outside Cukrarnia before settling history.
        if (source != null && outsideParent != null) attempt(errors, () -> validateSuccess(storages.update(
                UserRole.ADMIN, source.getId(), StorageDataFactory.fromExisting(source)
                        .parentId(outsideParent.getId()).build()), "Remove fixture from report hierarchy"));
        if (lostId != null) attempt(errors, () -> {
            incidents.deleteIncident(UserRole.ADMIN, lostId);
            owned.stream().filter(r -> lostId.equals(r.getId())).forEach(r -> r.setState(CREATED));
        });
        for (RelocationResponse row : owned) attempt(errors, () -> {
            if (row.getState() == CREATED) resolve(row, FINISHED);
            else if (row.getState() == CANCELLED) resolve(row, RETURNED);
        });
        for (StorageResponse storage : Arrays.asList(source, destination, cancelledOnlyDestination)) {
            if (storage == null) continue;
            attempt(errors, () -> inventory.clearStock(storage.getId()));
        }
        for (ResourceResponse resource : ownedResources) attempt(errors, () ->
                validateSuccess(resources.deactivate(UserRole.ADMIN, resource.getId()), "Archive owned resource"));
        attempt(errors, () -> TestArtifactCleanup.cleanupRegionsAndStorages(regions, storages));
        Allure.addAttachment("Boss report retained immutable history",
                "FINISHED/RETURNED history cannot be deleted via API; owned sender moved outside report tree, "
                        + "stock cleared, resources and locations archived. IDs: "
                        + owned.stream().map(RelocationResponse::getId).toList());
        if (!errors.isEmpty()) {
            AssertionError failure = new AssertionError("Boss report fixture cleanup failed");
            errors.forEach(failure::addSuppressed);
            throw failure;
        }
    }

    private void attempt(List<Throwable> errors, Runnable action) {
        try { action.run(); } catch (RuntimeException | AssertionError e) { errors.add(e); }
    }
}
