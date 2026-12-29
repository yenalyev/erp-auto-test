package com.erp.tests.functional.equipment;

import com.erp.annotations.TestCaseId;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

/** Disposable PostgreSQL only; deliberately has no BaseTest or ERP connection. */
@Epic("Equipment")
@Feature("CPMA-1235 Equipment assignment history migrations")
public class EquipmentAssignmentMigrationTest {
    @Test(groups = "equipment-responsibility-migration")
    @TestCaseId("TC-EQU-RESP-MIG-001")
    @Feature("REQ-EQU-RESP")
    @Description("Apply unmodified Forgejo V268 twice to a synthetic pre-feature PostgreSQL snapshot. "
            + "All legacy current_assignee_id/status/location/service values and history survive; the new FK is nullable and singular. Disposable container, no ERP DB.")
    public void responsibleMigrationPreservesLegacyTemporaryUse() throws Exception {
        Allure.step("V268 зберігає legacy тимчасове використання та додає незалежного відповідального", () ->
                runMigration("test-equipment-responsibility-migration.ps1"));
    }
    @Test(groups = "equipment-assignment-migration")
    @TestCaseId("TC-EQ-AH-MIG-001")
    @Description("Run unmodified V228 twice against synthetic legacy assignments; preserve all events exactly once. "
            + "Known defect at c81ebdd: an assignment six seconds after the previous one is missing; expected eight events, actual seven.")
    public void backfillPreservesEveryAssignmentExactlyOnce() throws Exception {
        Allure.step("Перенести legacy події двічі й звірити очікуваний набір", () ->
                runMigration("test-equipment-assignment-backfill.ps1"));
    }

    @Test(groups = "equipment-assignment-migration")
    @TestCaseId("TC-EQ-AH-MIG-002")
    @Description("V228 then snapshot then V249 twice in PostgreSQL 17 without network or volumes. "
            + "The old table must be absent and unified history, equipment and employees unchanged. "
            + "Does not prove V228 completeness or the production rollout prerequisite.")
    public void dropPreservesUnifiedHistoryAndSiblings() throws Exception {
        Allure.step("Видалити deprecated таблицю двічі й звірити snapshot", () ->
                runMigration("test-equipment-assignment-drop.ps1"));
    }

    private void runMigration(String script) throws Exception {
        String revision = System.getProperty("equipment.migration.revision", "forgejo/develop");
        Path backend = Path.of(System.getProperty("equipment.backend.repo", "../tk")).toAbsolutePath().normalize();
        String workerResults = System.getProperty("equipment.migration.results");
        if (workerResults != null) {
            // Only the runner host can launch the disposable PostgreSQL container.
            Path reports = Path.of(workerResults);
            String output = Files.readString(reports.resolve(script + ".log"), StandardCharsets.UTF_8);
            Allure.addAttachment(script + " output", "text/plain", output, ".txt");
            String source = Files.readString(reports.resolve("revision")).strip();
            assertThat(source).isEqualTo(revision);
            int exit = Integer.parseInt(Files.readString(reports.resolve(script + ".exit")).strip());
            assertThat(exit).as("%s at %s%n%s", script, revision, output).isZero();
            return;
        }
        Path output = Files.createTempFile("equipment-assignment-migration-", ".log");
        Process process = null;
        try {
            Allure.addAttachment("Migration source", "backend=" + backend + "; revision=" + revision);
            process = new ProcessBuilder(System.getProperty("equipment.migration.shell", "pwsh"), "-NoProfile", "-File",
                    Path.of("scripts", script).toAbsolutePath().toString(),
                    "-BackendRepo", backend.toString(), "-Revision", revision)
                    .redirectErrorStream(true).redirectOutput(output.toFile()).start();
            boolean finished = process.waitFor(120, TimeUnit.SECONDS);
            if (!finished) {
                process.destroyForcibly();
                process.waitFor(10, TimeUnit.SECONDS);
            }
            String log = new String(Files.readAllBytes(output), StandardCharsets.UTF_8);
            Allure.addAttachment(script + " output", "text/plain", log, ".txt");
            assertThat(finished).as("Migration runner finished within 120 seconds").isTrue();
            assertThat(process.exitValue()).as("%s at %s%n%s", script, revision, log).isZero();
        } finally {
            if (process != null && process.isAlive()) process.destroyForcibly();
            Files.deleteIfExists(output);
        }
    }
}
