package com.erp.utils.assertions;

import com.erp.models.response.EquipmentHistoryResponse;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public final class EquipmentRestoreHistoryAssertions {
    private EquipmentRestoreHistoryAssertions() { }

    public static List<EquipmentHistoryResponse> added(List<EquipmentHistoryResponse> before, List<EquipmentHistoryResponse> after) {
        return after.stream().filter(row -> !before.contains(row)).toList();
    }

    public static EquipmentHistoryResponse assertOneRestore(List<EquipmentHistoryResponse> before,
            List<EquipmentHistoryResponse> after, Long item, Long storage, String comment) {
        assertThat(after).as("Previous history is preserved").containsAll(before).hasSize(before.size() + 1);
        var rows = added(before, after);
        assertThat(rows).as("Exactly one persisted restore event").hasSize(1);
        var row = rows.getFirst();
        assertThat(row.getEquipment().getId()).isEqualTo(item);
        assertThat(row.getStorage().getId()).isEqualTo(storage);
        assertThat(row.getDateTime()).isNotNull();
        assertThat(row.getOperation()).isNotBlank().isNotIn("WRITE_OFF", "REPAIRED", "RETURNED");
        assertThat(row.getMessage()).as("Message identifies restoration, not initial receipt")
                .isNotBlank().containsPattern("(?iu)(списан|віднов|восстанов|restor)");
        assertThat(before.stream().filter(h -> "WRITE_OFF".equals(h.getOperation())).map(EquipmentHistoryResponse::getMessage))
                .doesNotContain(row.getMessage());
        if (comment == null) assertThat(row.getComment()).isNullOrEmpty();
        else assertThat(row.getComment()).isEqualTo(comment);
        return row;
    }
}
