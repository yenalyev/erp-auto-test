package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.models.request.*;
import com.erp.models.response.*;
import com.erp.test_context.TestContext;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.erp.api.endpoints.ApiEndpointDefinition.*;
import static com.erp.enums.UserRole.ADMIN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

public final class ProductionShiftExportFixture {
    private final ApiExecutor api;
    private final TechMapMultiOutputFixture stock;
    private final DisassembleFixture disassemble;
    private final ShiftFixture shifts;
    private final List<Long> disassemblyIds = new ArrayList<>();
    private ShiftResponse shift;
    private TechnologicalMapResponse disassemblyMap;
    public final LocalDate date = LocalDate.now(ZoneId.of("Europe/Kyiv"));
    public ManufacturingItemResponse produced, producedWithoutShift, outsideProduction;
    public DisassembleItemResponse disassembled, disassembledWithoutShift, outsideDisassembly;
    public ShiftSnapshotRequest original;

    public ProductionShiftExportFixture(TestContext context, ApiExecutor api) {
        this.api = api;
        stock = new TechMapMultiOutputFixture(context, api);
        disassemble = new DisassembleFixture(context, api);
        shifts = new ShiftFixture(context, api);
    }

    public StorageResponse location() { return stock.location; }
    public String productionSearch() { return stock.first.getName(); }
    public String disassemblySearch() { return stock.raw.getName(); }
    public String category() { return stock.raw.getCategory().getName(); }
    public String productionMap() { return stock.source.getName(); }
    public String disassemblyMap() { return disassemblyMap.getName(); }

    @Step("Створити записи зі зміною, без зміни та поза періодом на власній локації")
    public void prepare() {
        stock.prepare();
        stock.ensureSource();
        stock.seedStock();
        disassemblyMap = stock.create(stock.sourceRequest().toBuilder()
                .name(stock.marker + "-disassemble").type("DISASSEMBLE").build());
        // The only shift on a location is protected from deletion and is retired with the location.
        shifts.create(ADMIN, location().getId(), shifts.uniqueRequest(stock.marker + "-control-shift-"));
        var request = shifts.uniqueRequest(stock.marker + "-shift-");
        shift = shifts.create(ADMIN, location().getId(), request);
        original = ShiftSnapshotRequest.builder().shiftId(shift.getId()).name(shift.getName())
                .workerQty(shift.getWorkerQty()).timeStart(shift.getTimeStart()).timeEnd(shift.getTimeEnd()).build();
        produced = manufacture("shift", date, original, 2);
        producedWithoutShift = manufacture("blank", date, null, 3);
        outsideProduction = manufacture("outside", date.minusDays(1), original, 4);
        disassembled = disassemble("shift", date, original, 2);
        disassembledWithoutShift = disassemble("blank", date, null, 3);
        outsideDisassembly = disassemble("outside", date.minusDays(1), original, 4);
        String notes = "Excel " + stock.marker + "\nДругий рядок";
        saveNotes(PRODUCTION_PATCH_NOTES, produced.getId(), notes);
        saveNotes(DISASSEMBLE_PATCH_NOTES, disassembled.getId(), notes);
        produced = getProduction(produced.getId());
        disassembled = getDisassembly(disassembled.getId());
        assertThat(produced.getNotes()).isEqualTo(notes);
        assertThat(disassembled.getNotes()).isEqualTo(notes);
        assertSavedShifts();

        Allure.step("Змінити і повторно прочитати назву та кількість працівників у довіднику", () -> {
            var changed = request.toBuilder().name(stock.marker + "-renamed").workerQty(9).build();
            shift = shifts.update(ADMIN, shift.getId(), location().getId(), changed);
            assertThat(shifts.getAll(ADMIN, location().getId())).filteredOn(s -> s.getId().equals(shift.getId()))
                    .singleElement().satisfies(current -> {
                        assertThat(current.getName()).isEqualTo(changed.getName());
                        assertThat(current.getWorkerQty()).isEqualTo(9);
                    });
        });
        assertSavedShifts();
    }

    private void saveNotes(ApiEndpointDefinition endpoint, long id, String notes) {
        assertThat(api.execute(endpoint, ADMIN, new UpdateNotesRequest(notes), id, location().getId()).statusCode())
                .isEqualTo(200);
    }

    private ManufacturingItemResponse manufacture(String suffix, LocalDate day, ShiftSnapshotRequest snapshot, int runs) {
        var item = stock.request(suffix, runs).items().getFirst();
        var dated = new ManufacturingRunRequest.Item(item.techMapId(), BigDecimal.valueOf(runs), day,
                item.outputs(), item.inputs(), item.alternativeInputs());
        var response = stock.post(new ManufacturingRunRequest(snapshot, List.of(dated)), ADMIN, location().getId());
        assertThat(response.statusCode()).as("Create production %s", suffix).isEqualTo(200);
        var ids = response.jsonPath().getList("id", Long.class);
        assertThat(ids).hasSize(1);
        var saved = getProduction(ids.getFirst());
        assertThat(saved.getOutputs()).hasSize(2);
        return saved;
    }

    private DisassembleItemResponse disassemble(String suffix, LocalDate day, ShiftSnapshotRequest snapshot, int runs) {
        var outputs = disassemblyMap.getOutput().stream().map(line -> new ProcessResourceOutputRequest(
                line.getResource().getId(), line.getAmount(), runs * line.getAmount(),
                stock.marker + "-dis-" + suffix + "-" + line.getResource().getId())).toList();
        var item = DisassembleItemRequest.builder().techMapId(disassemblyMap.getId())
                .disassembledItemId(stock.raw.getId())
                .date(day).amount((double) runs).outputs(outputs)
                .inputs(List.of(new ResourceUsageRequest(stock.raw.getId(), 1.0))).build();
        var response = api.execute(DISASSEMBLE_POST_CREATE, ADMIN,
                DisassembleListRequest.builder().shift(snapshot).items(List.of(item)).build(), location().getId());
        assertThat(response.statusCode()).as("Create disassembly %s", suffix).isEqualTo(200);
        var ids = response.jsonPath().getList("id", Long.class);
        disassemblyIds.addAll(ids);
        assertThat(ids).hasSize(1);
        var saved = getDisassembly(ids.getFirst());
        assertThat(saved.getOutputs()).hasSize(2);
        return saved;
    }

    @Step("Повторний GET підтверджує збережену зміну та відсутність зміни в контрольних записах")
    public void assertSavedShifts() {
        assertOriginal(getProduction(produced.getId()).getShift());
        assertOriginal(getDisassembly(disassembled.getId()).getShift());
        assertThat(getProduction(producedWithoutShift.getId()).getShift()).isNull();
        assertThat(getDisassembly(disassembledWithoutShift.getId()).getShift()).isNull();
    }

    private void assertOriginal(ShiftSnapshotResponse saved) {
        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo(original.getName());
        assertThat(saved.getWorkerQty()).isEqualTo(original.getWorkerQty());
    }

    public ManufacturingItemResponse getProduction(long id) {
        var response = api.execute(PRODUCTION_GET_BY_ID, ADMIN, null, id, location().getId());
        assertThat(response.statusCode()).isEqualTo(200);
        return response.as(ManufacturingItemResponse.class);
    }

    private DisassembleItemResponse getDisassembly(long id) {
        return disassemble.getById(ADMIN, id, location().getId());
    }

    public List<Object> snapshot() {
        return List.of(getProduction(produced.getId()), getProduction(producedWithoutShift.getId()),
                getProduction(outsideProduction.getId()), getDisassembly(disassembled.getId()),
                getDisassembly(disassembledWithoutShift.getId()), getDisassembly(outsideDisassembly.getId()),
                stock.stock(location().getId()));
    }

    @Step("Прибрати власні записи, зміну, техкарти, залишки і локації")
    public void cleanup() {
        assertSoftly(softly -> {
            for (long id : disassemblyIds.reversed()) {
                softly.assertThatCode(() -> {
                    long locationId = location().getId();
                    assertThat(disassemble.deleteRaw(ADMIN, id, locationId).statusCode()).isIn(200, 204);
                    assertThat(api.execute(DISASSEMBLE_GET_BY_ID, ADMIN, null, id, locationId).statusCode())
                            .isEqualTo(404);
                }).as("Delete owned disassembly %s", id).doesNotThrowAnyException();
            }
            // Release both process types' references before removing the dictionary shift.
            softly.assertThatCode(stock::cleanupProductions).doesNotThrowAnyException();
            if (shift != null) softly.assertThatCode(() -> {
                assertThat(shifts.deleteRaw(ADMIN, shift.getId(), location().getId()).statusCode()).isIn(200, 204);
                assertThat(shifts.getAll(ADMIN, location().getId())).noneMatch(s -> s.getId().equals(shift.getId()));
            }).as("Delete own shift %s", shift.getId()).doesNotThrowAnyException();
            softly.assertThatCode(stock::cleanup).doesNotThrowAnyException();
        });
    }
}
