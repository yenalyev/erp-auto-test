package org.pm.tk.dto.supplierinvoice;

import lombok.Builder;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLine;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;

import java.math.BigDecimal;
import java.util.List;

@Builder(toBuilder = true)
public record SupplierInvoiceLineRequest(
        Long id,
        SupplierInvoiceLineKind kind,
        Long resourceId,
        Long equipmentModelId,
        String accResourceId,
        BigDecimal amount,
        BigDecimal unitPrice,
        List<Unit> units
) {

    public record Unit(String serialNumber, String inventoryNumber) {
    }

    public static SupplierInvoiceLineRequest of(SupplierInvoiceLine line) {
        return new SupplierInvoiceLineRequest(line.getId(), line.getKind(),
                line.getResource() == null ? null : line.getResource().getId(),
                line.getEquipmentModel() == null ? null : line.getEquipmentModel().getId(),
                line.getAccResourceId(), line.getAmount(), line.getUnitPrice(),
                line.getUnits().stream()
                        .map(unit -> new Unit(unit.getSerialNumber(), unit.getInventoryNumber()))
                        .toList());
    }

    public List<Unit> unitList() {
        return units == null ? List.of() : units;
    }
}
