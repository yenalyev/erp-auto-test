import com.erp.tests.BaseTest;
import com.erp.enums.UserRole;
import com.erp.fixtures.TechnologicalMapFixture;
import com.erp.fixtures.StorageFixture;
import com.erp.fixtures.ResourceFixture;
import com.erp.models.query.TechnologicalMapListQuery;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.assertj.core.api.Assertions.assertThat;

// Recovery/check of exact IDs created by tech-map-archive-dev-01, from its saved evidence.
public class TechMapArchiveCleanupCheck extends BaseTest {
    public static void main(String[] args) throws Exception {
        var check = new TechMapArchiveCleanupCheck();
        check.globalSetup();
        try {
            check.baseTestClassSetup();
            check.verify();
        } finally { check.globalTeardown(); }
    }

    private void verify() throws Exception {
        var maps = new TechnologicalMapFixture(testContext, apiExecutor);
        var storages = new StorageFixture(testContext, apiExecutor);
        var resources = new ResourceFixture(testContext, apiExecutor);
        var report = new StringBuilder("# Initial run cleanup recheck\n\nERP dev; only IDs from saved run evidence.\n\n");
        long[][] historical = {{6084, 16219}, {6091, 16223}};
        for (long[] owned : historical) {
            var map = maps.getById(UserRole.ADMIN, owned[0], owned[1]);
            assertThat(map.getName()).startsWith(owned[0] == 6084 ? "tm-xlsx-7a5775a0-" : "tm-xlsx-7d9db1fa-");
            assertThat(map.getOutput().getFirst().getAmount()).isEqualTo(2.0);
            assertThat(maps.deactivateTechMap(UserRole.ADMIN, owned[0], owned[1]).statusCode()).isIn(200, 204);
            assertThat(maps.getById(UserRole.ADMIN, owned[0], owned[1]))
                    .usingRecursiveComparison().isEqualTo(map);
            assertThat(maps.getVersionsByGroupId(UserRole.ADMIN, map.getGroupId(), owned[1]))
                    .extracting(com.erp.models.response.TechnologicalMapResponse::getId).contains(owned[0]);
            assertThat(maps.listByQuery(UserRole.ADMIN, TechnologicalMapListQuery.builder().storageId(owned[1])
                    .name(map.getName()).type("PRODUCTION").isActive(true).build()))
                    .extracting(com.erp.models.response.TechnologicalMapResponse::getId).doesNotContain(owned[0]);
            report.append("- Historical map ").append(owned[0]).append(": explicit deactivate PASS; GET recipe=2 unchanged, versions GET contains ID, active list excludes ID.\n");
        }
        for (long id = 16218; id <= 16225; id++) {
            assertThat(storages.getById(UserRole.ADMIN, id).getActive()).isFalse();
            report.append("- Storage ").append(id).append(": GET active=false.\n");
        }
        for (long id = 17929; id <= 17938; id++) {
            assertThat(resources.getById(UserRole.ADMIN, id).getActive()).isFalse();
            report.append("- Resource ").append(id).append(": GET active=false.\n");
        }
        report.append("\nAll assertions PASS. GET tech-map DTO exposes no active flag; historical status checked by explicit deactivate plus versions/active-list GET.\n");
        Files.writeString(Path.of("docs/audits/2026-12-12/tech-map-archive-xlsx-dev-01/initial-cleanup-recheck.md"), report);
    }
}
