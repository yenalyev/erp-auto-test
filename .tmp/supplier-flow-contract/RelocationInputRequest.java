package org.pm.tk.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.pm.tk.dto.supplierinvoice.ReceiptInvoiceRequest;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class RelocationInputRequest extends RelocationRequest {
    private String invoiceNumber;
    private Boolean isPaidByCash;
    private BigDecimal paidAmount;
    private ReceiptInvoiceRequest supplierInvoice;
}
