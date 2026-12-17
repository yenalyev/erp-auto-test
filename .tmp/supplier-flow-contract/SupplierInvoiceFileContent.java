package org.pm.tk.dto.supplierinvoice;

import org.springframework.core.io.Resource;

public record SupplierInvoiceFileContent(Resource resource, String originalName, String contentType) {
}
