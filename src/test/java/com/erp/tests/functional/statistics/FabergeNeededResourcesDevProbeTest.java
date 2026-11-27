package com.erp.tests.functional.statistics;

import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.PlanNeededResourcesFixture;
import com.erp.models.request.ExecutionFilterRequest;
import com.erp.models.response.NeededResourcePathStepResponse;
import com.erp.models.response.NeededResourceResponse;
import com.erp.models.response.NeededResourceSourceResponse;
import com.erp.models.response.PlanNeededResourcesResponse;
import com.erp.models.response.PlanResponse;
import com.erp.models.response.ResourceResponse;
import com.erp.tests.functional.BaseFunctionalTest;
import com.erp.utils.helpers.DatabaseIntegrityValidator;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class FabergeNeededResourcesDevProbeTest extends BaseFunctionalTest {

    private PlanNeededResourcesFixture fixture;

    @BeforeClass(alwaysRun = true, dependsOnMethods = "baseTestClassSetup")
    public void setup() {
        fixture = new PlanNeededResourcesFixture(testContext, apiExecutor);
    }

    @Test
    @Description("Read-only diagnostic for a resource selected by -Dprobe.resource.name. Discover location IDs from existing API plans for that resource.")
    public void probeFabergeCorpusOnDev() {
        String resourceName = System.getProperty("probe.resource.name");
        if (resourceName == null || resourceName.isBlank()) {
            throw new SkipException("Supply -Dprobe.resource.name for this read-only diagnostic");
        }
        ResourceResponse product = findResources(resourceName).stream()
                .filter(r -> resourceName.equalsIgnoreCase(r.getName()))
                .findFirst()
                .orElseThrow(() -> new SkipException("Requested resource " + resourceName + " not found"));

        ExecutionFilterRequest filter = ExecutionFilterRequest.builder()
                .month(YearMonth.now().getMonthValue())
                .year(YearMonth.now().getYear())
                .includeStock(true)
                .includeProduced(false)
                .build();
        log.info("Selected product id={} name={}", product.getId(), product.getName());

        List<PlanResponse> allPlans = findAllPlansWithProduct(product.getId(), filter.getMonth(), filter.getYear());
        if (allPlans.isEmpty()) {
            throw new SkipException("No existing location plans for resource " + resourceName);
        }

        for (PlanResponse plan : allPlans) {
            Long storageId = plan.getStorage() != null ? plan.getStorage().getId() : null;
            if (storageId == null) {
                log.warn("Plan id={} has no storage", plan.getId());
                continue;
            }
            ExecutionFilterRequest planFilter = filter.toBuilder()
                    .month(plan.getMonth())
                    .year(plan.getYear())
                    .build();
            log.info("Probing plan period {}/{} on storageId={}", planFilter.getYear(), planFilter.getMonth(), storageId);
            probeStorage(storageId, planFilter, plan);
        }

    }

    private List<PlanResponse> findAllPlansWithProduct(Long productId, int month, int year) {
        Response response = apiExecutor.execute(ApiEndpointDefinition.PLAN_GET_ALL_ADMIN, UserRole.ADMIN);
        if (response.statusCode() != 200) {
            log.warn("PLAN_GET_ALL_ADMIN -> {}", response.statusCode());
            return List.of();
        }
        List<PlanResponse> plans = DatabaseIntegrityValidator.extractList(response, PlanResponse.class);
        log.info("Total plans from admin API: {}", plans.size());

        List<PlanResponse> monthMatch = plans.stream()
                .filter(p -> p.getMonth() == month && p.getYear() == year)
                .filter(p -> p.getOutput() != null && p.getOutput().stream()
                        .anyMatch(o -> o.getResource() != null && productId.equals(o.getResource().getId())))
                .toList();

        if (!monthMatch.isEmpty()) {
            return monthMatch;
        }

        List<PlanResponse> anyMonth = plans.stream()
                .filter(p -> p.getOutput() != null && p.getOutput().stream()
                        .anyMatch(o -> o.getResource() != null && productId.equals(o.getResource().getId())))
                .toList();
        log.info("Plans with product id={} any month: {}", productId,
                anyMonth.stream()
                        .map(p -> p.getYear() + "/" + p.getMonth() + " storage="
                                + (p.getStorage() != null ? p.getStorage().getId() : "?"))
                        .toList());

        return anyMonth;
    }

    private void probeStorage(long storageId, ExecutionFilterRequest filter, PlanResponse plan) {
        log.info("storageId={} planId={} outputs={}",
                storageId,
                plan.getId(),
                plan.getOutput().stream()
                        .map(o -> (o.getResource() != null ? o.getResource().getName() : "?") + "=" + o.getAmount())
                        .toList());
        PlanNeededResourcesResponse body;
        try {
            body = fixture.requestNeeded(UserRole.ADMIN, storageId, filter);
        } catch (Exception e) {
            log.warn("storageId={} needed-resources failed: {}", storageId, e.getMessage());
            return;
        }

        log.info("=== storageId={} needed rows={} ===", storageId, body.getNeededResources().size());

        body.getNeededResources().stream()
                .filter(row -> row.getSources() != null && row.getSources().size() >= 2)
                .forEach(row -> {
                    log.warn("Multi-source row: {}", row.getResource().getName());
                    logRow(row);
                });

        body.getNeededResources().forEach(this::logRow);
    }

    private List<ResourceResponse> findResources(String search) {
        Map<String, Object> params = new HashMap<>();
        params.put("search", search);
        params.put("size", 50);
        Response response = apiExecutor.executeWithQueryParams(
                ApiEndpointDefinition.RESOURCE_AUTOCOMPLETE, UserRole.ADMIN, params);
        if (response.statusCode() != 200) {
            log.warn("autocomplete '{}' -> {}", search, response.statusCode());
            return List.of();
        }
        return DatabaseIntegrityValidator.extractList(response, ResourceResponse.class);
    }

    private void logRow(NeededResourceResponse row) {
        String name = row.getResource() != null ? row.getResource().getName() : "?";
        double sourceSum = row.getSources() == null ? 0
                : row.getSources().stream().mapToDouble(s -> s.getAmount() != null ? s.getAmount() : 0).sum();
        log.info("ROW {} produced={} needed={} inStock={} shortage={} sources={} sourceSum={}",
                name, row.isProduced(), row.getNeeded(), row.getInStock(), row.getShortage(),
                row.getSources() != null ? row.getSources().size() : 0, sourceSum);
        if (row.getSources() != null) {
            for (NeededResourceSourceResponse source : row.getSources()) {
                log.info("  amount={} path={}", source.getAmount(), formatPath(source));
            }
        }
    }

    private static List<String> pathNames(NeededResourceSourceResponse source) {
        if (source.getPath() == null) {
            return List.of();
        }
        return source.getPath().stream()
                .map(NeededResourcePathStepResponse::getName)
                .collect(Collectors.toList());
    }

    private static String formatPath(NeededResourceSourceResponse source) {
        return String.join(" → ", pathNames(source));
    }
}
