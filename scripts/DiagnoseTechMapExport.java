import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.models.query.TechnologicalMapListQuery;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.pages.AppSidebarPage;
import com.erp.pages.TechnologicalMapsListPage;
import com.erp.test_context.GlobalTestContext;
import com.erp.utils.assertions.TechMapExcelAssertions;
import com.erp.utils.auth.AuthService;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.Cookie;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Read-only reproduction against a user-named existing workspace; no test data or cleanup sweep. */
class DiagnoseTechMapExport {
    public static void main(String[] args) throws Exception {
        assertThat(System.getProperty("env")).isEqualTo("dev");
        assertThat(ConfigProvider.getBackendUrl()).isEqualTo("https://dev.cukerochka.sbs/server");
        Path audit = Path.of(args[0]);
        Files.createDirectories(audit);
        String locationName = args.length > 1 ? args[1] : "Цукрарня";
        try (var provider = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(provider);
            var api = new ApiExecutor(new SessionClient(), auth);
            var context = new GlobalTestContext();
            var allLocations = new StorageFixture(context, api).getNames(UserRole.ADMIN, true, null);
            var candidates = allLocations.stream().filter(location -> location.getName().toLowerCase()
                    .contains("цук")).map(location -> location.getId() + ": " + location.getName()).toList();
            Files.writeString(audit.resolve("location-lookup.md"), "# Location lookup\n\nRequested: "
                    + locationName + "\n\nCandidates: " + candidates + "\n");
            var locations = allLocations.stream()
                    .filter(location -> locationName.equals(location.getName().trim())).toList();
            assertThat(locations).as("Exact existing workspace by name").hasSize(1);
            var root = locations.getFirst();
            var maps = new TechnologicalMapFixture(context, api);
            var filter = TechnologicalMapListQuery.builder().storageId(root.getId())
                    .isActive(true).type("PRODUCTION").build();
            var before = readAll(maps, filter);
            assertThat(before).as("Precondition: existing workspace has visible active production maps").isNotEmpty();
            try (var browserContext = provider.getBrowser().newContext(new Browser.NewContextOptions()
                    .setIgnoreHTTPSErrors(true).setAcceptDownloads(true))) {
                String domain = URI.create(ConfigProvider.getBaseUrl()).getHost();
                api.sessionCookies(UserRole.ADMIN).forEach((name, value) -> browserContext.addCookies(
                        List.of(new Cookie(name, value).setDomain(domain).setPath("/"))));
                Page page = browserContext.newPage();
                page.setDefaultTimeout(ConfigProvider.getUiTimeoutSeconds() * 1000);
                var list = new TechnologicalMapsListPage(page).open();
                var sidebar = new AppSidebarPage(page);
                // Start from All locations so selecting the requested workspace always triggers a list request.
                page.waitForResponse(response -> URI.create(response.url()).getPath()
                                .endsWith(ApiEndpointDefinition.TECH_MAP_GET_ALL.getPath())
                                && storageParams(response.url()).size() > 1 && response.status() == 200,
                        sidebar::selectAllLocations);
                list.waitForLoaded();
                var selected = page.waitForResponse(response -> URI.create(response.url()).getPath()
                                .endsWith(ApiEndpointDefinition.TECH_MAP_GET_ALL.getPath())
                                && storageParams(response.url()).equals(List.of("storageIds=" + root.getId()))
                                && response.status() == 200,
                        () -> sidebar.selectWorkspaceByName(root.getName().trim()));
                sidebar.waitForSelectedLocation(root.getName());
                list.waitForLoaded();
                page.screenshot(new Page.ScreenshotOptions().setPath(audit.resolve("before-export.png")).setFullPage(true));
                String url = page.url();
                var exportRequests = new ArrayList<String>();
                page.onRequest(request -> {
                    if (URI.create(request.url()).getPath().endsWith(
                            ApiEndpointDefinition.EXPORT_FILTERED_TECH_MAPS_GET.getPath())) exportRequests.add(request.url());
                });
                byte[] bytes = list.downloadExcel();
                Files.write(audit.resolve("cukrarnia.xlsx"), bytes);
                var rows = TechMapExcelAssertions.rows(bytes);
                var expectedIds = before.stream().map(map -> map.getId().toString()).distinct().sorted().toList();
                var actualIds = rows.stream().map(List::getFirst).distinct().sorted().toList();
                var after = readAll(maps, filter);
                var summary = new LinkedHashMap<String, Object>();
                summary.put("environment", "dev");
                summary.put("endpoint", ConfigProvider.getBackendUrl());
                summary.put("location", root.getName());
                summary.put("locationId", root.getId());
                summary.put("listRequest", selected.url());
                summary.put("exportRequests", exportRequests);
                summary.put("visibleFirstPageNames", list.getDisplayedTechMapNames());
                summary.put("listedMaps", before.size());
                summary.put("exportedMaps", actualIds.size());
                summary.put("xlsxRows", rows.size());
                summary.put("xlsxBytes", bytes.length);
                summary.put("expectedIds", expectedIds);
                summary.put("actualIds", actualIds);
                summary.put("missingIds", expectedIds.stream().filter(id -> !actualIds.contains(id)).toList());
                summary.put("unexpectedIds", actualIds.stream().filter(id -> !expectedIds.contains(id)).toList());
                summary.put("listUnchanged", before.equals(after));
                summary.put("urlUnchanged", url.equals(page.url()));
                Files.writeString(audit.resolve("evidence.md"), "# Read-only Цукрарня export\n\n```json\n"
                        + new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(summary)
                        + "\n```\n\n![Before export](before-export.png)\n\n[Original XLSX](cukrarnia.xlsx)\n");
                sidebar.waitForSelectedLocation(root.getName());
                assertThat(exportRequests).hasSize(1);
                assertThat(storageParams(exportRequests.getFirst())).containsExactly("storageIds=" + root.getId());
                assertThat(page.url()).isEqualTo(url);
                assertThat(after).containsExactlyElementsOf(before);
                assertThat(actualIds).as("Excel includes every map listed under Цукрарня").containsExactlyElementsOf(expectedIds);
                System.out.println("READ_ONLY_EXPORT_PASS maps=" + actualIds.size() + " rows=" + rows.size());
            }
        }
    }

    private static List<String> storageParams(String url) {
        String query = URI.create(url).getRawQuery();
        return query == null ? List.of() : java.util.Arrays.stream(query.split("&"))
                .filter(param -> param.startsWith("storageIds=")).toList();
    }

    private static List<TechnologicalMapResponse> readAll(TechnologicalMapFixture maps, TechnologicalMapListQuery filter) {
        var result = new ArrayList<TechnologicalMapResponse>();
        for (int page = 0; ; page++) {
            var response = maps.listRaw(UserRole.ADMIN, filter.toBuilder().page(page).build());
            assertThat(response.statusCode()).isEqualTo(200);
            List<TechnologicalMapResponse> batch = response.jsonPath().getList("content", TechnologicalMapResponse.class);
            result.addAll(batch);
            if (batch.size() < filter.getPageSize()) return result;
            assertThat(page).as("Pagination safety bound").isLessThan(1000);
        }
    }
}
