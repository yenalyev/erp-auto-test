package org.pm.tk.testing.fixture;

import org.pm.tk.dto.supplierinvoice.SupplierInvoiceLineRequest;
import org.pm.tk.dto.supplierinvoice.SupplierInvoiceRequest;
import org.pm.tk.entity.EquipmentModel;
import org.pm.tk.entity.Storage;
import org.pm.tk.entity.resource.Resource;
import org.pm.tk.entity.supplierinvoice.SupplierInvoiceLineKind;
import org.pm.tk.utils.DateTimeUtil;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class SupplierInvoices {

    private SupplierInvoices() {
    }

    public static SupplierInvoiceRequest.SupplierInvoiceRequestBuilder invoice(Storage supplier, String number,
                                                                               List<Storage> services,
                                                                               SupplierInvoiceLineRequest... lines) {
        return SupplierInvoiceRequest.builder()
                .supplierId(supplier.getId())
                .number(number)
                .documentDate(DateTimeUtil.todayInDefaultZone())
                .serviceIds(services.stream().map(Storage::getId).collect(Collectors.toSet()))
                .lines(Arrays.asList(lines));
    }

    public static SupplierInvoiceRequest.SupplierInvoiceRequestBuilder invoice(Storage supplier, String number,
                                                                               Storage service,
                                                                               SupplierInvoiceLineRequest... lines) {
        return invoice(supplier, number, List.of(service), lines);
    }

    public static SupplierInvoiceLineRequest resourceLine(Resource resource, String amount) {
        return SupplierInvoiceLineRequest.builder()
                .kind(SupplierInvoiceLineKind.RESOURCE)
                .resourceId(resource.getId())
                .amount(new BigDecimal(amount))
                .build();
    }

    public static SupplierInvoiceLineRequest equipmentLine(EquipmentModel model, String amount) {
        return SupplierInvoiceLineRequest.builder()
                .kind(SupplierInvoiceLineKind.EQUIPMENT)
                .equipmentModelId(model.getId())
                .amount(new BigDecimal(amount))
                .build();
    }

    public static SupplierInvoiceLineRequest unknownLine(String documentName, String amount) {
        return SupplierInvoiceLineRequest.builder()
                .kind(SupplierInvoiceLineKind.UNKNOWN)
                .accResourceId(documentName)
                .amount(new BigDecimal(amount))
                .build();
    }

    public static SupplierInvoiceLineRequest withSerials(SupplierInvoiceLineRequest line, String... serials) {
        return line.toBuilder()
                .units(Arrays.stream(serials).map(serial -> new SupplierInvoiceLineRequest.Unit(serial, null)).toList())
                .build();
    }

    public static Set<Long> ids(Storage... storages) {
        return Arrays.stream(storages).map(Storage::getId).collect(Collectors.toSet());
    }
}
