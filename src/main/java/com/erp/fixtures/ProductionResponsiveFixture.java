package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.enums.NonSeriesProductionStatus;
import com.erp.enums.UserRole;
import com.erp.models.response.DisassembleItemResponse;
import com.erp.models.response.ManufacturingItemResponse;
import com.erp.models.response.NonSeriesProductionResponse;
import com.erp.models.response.TechnologicalMapResponse;
import com.erp.test_context.TestContext;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductionResponsiveFixture {
    private final ProductionLocationColumnFixture journal;
    private final DisassembleFixture disassemble;
    private final NonSeriesProductionFixture nonSeries;
    private TechnologicalMapResponse disassembleMap;
    private DisassembleItemResponse disassembleRecord;
    private NonSeriesProductionResponse nonSeriesRecord;

    public ProductionResponsiveFixture(TestContext context, ApiExecutor api) {
        journal = new ProductionLocationColumnFixture(context, api);
        disassemble = new DisassembleFixture(context, api);
        nonSeries = new NonSeriesProductionFixture(context, api);
    }

    public void prepare() {
        journal.prepareSingleLocation();
    }

    public long storageId() {
        return journal.getLocations().getFirst().getId();
    }

    public ManufacturingItemResponse productionRecord() {
        return journal.getRecords().getFirst();
    }

    @Step("Створити запис розбору для власної локації")
    public DisassembleItemResponse createDisassemble() {
        var resources = journal.getCatalog();
        disassembleMap = disassemble.createDisassembleTechMapAs(UserRole.ADMIN, storageId(),
                List.of(resources.get(0), resources.get(1)));
        disassembleRecord = disassemble.createAs(UserRole.ADMIN, storageId(), disassembleMap, 1, 1,
                        journal.getMarker() + "-disassemble").jsonPath()
                .getList("", DisassembleItemResponse.class).getFirst();
        return disassemble.getById(UserRole.ADMIN, disassembleRecord.getId(), storageId());
    }

    @Step("Створити несерійний запис із довгою назвою для власної локації")
    public NonSeriesProductionResponse createNonSeries() {
        long resourceId = journal.getCatalog().get(1).getId();
        nonSeriesRecord = nonSeries.createAs(UserRole.ADMIN, storageId(), NonSeriesProductionStatus.DONE,
                journal.getMarker() + "-" + "ДовгаНазваВиробу".repeat(6), 3, resourceId, 1);
        return nonSeries.getById(UserRole.ADMIN, nonSeriesRecord.getId(), storageId());
    }

    public void assertUnchanged(DisassembleItemResponse expected) {
        assertThat(disassemble.getById(UserRole.ADMIN, expected.getId(), storageId()))
                .usingRecursiveComparison().isEqualTo(expected);
    }

    public void assertUnchanged(NonSeriesProductionResponse expected) {
        assertThat(nonSeries.getById(UserRole.ADMIN, expected.getId(), storageId()))
                .usingRecursiveComparison().isEqualTo(expected);
    }

    public void assertProductionUnchanged() {
        journal.assertRecordsUnchanged();
    }

    @Step("Видалити власні записи й перевірити архівацію тестового набору")
    public void cleanup() {
        SoftAssertions.assertSoftly(softly -> {
            if (nonSeriesRecord != null) softly.assertThatCode(() ->
                    nonSeries.deleteAs(UserRole.ADMIN, nonSeriesRecord.getId(), storageId())).doesNotThrowAnyException();
            if (disassembleRecord != null) softly.assertThatCode(() -> assertThat(disassemble
                    .deleteRaw(UserRole.ADMIN, disassembleRecord.getId(), storageId()).statusCode()).isIn(200, 204))
                    .doesNotThrowAnyException();
            if (disassembleMap != null) softly.assertThatCode(() -> {
                var maps = journal.getProduction().getTechMapFixture();
                assertThat(maps.deactivateTechMap(UserRole.ADMIN, disassembleMap.getId(), storageId()).statusCode())
                        .isBetween(200, 299);
                assertThat(maps.getActiveTechMapsByName(storageId(), UserRole.ADMIN, disassembleMap.getName()))
                        .extracting(TechnologicalMapResponse::getId).doesNotContain(disassembleMap.getId());
            }).doesNotThrowAnyException();
            softly.assertThatCode(journal::cleanup).doesNotThrowAnyException();
        });
    }
}
