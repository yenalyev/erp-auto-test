package org.pm.tk.dto.supplierinvoice;

import java.time.LocalDate;

public record TrackedSupplierResponse(Long id, String name, LocalDate docsTrackingFrom, boolean docsWriteOffUncovered) {
}
