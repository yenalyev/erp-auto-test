package com.erp.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.time.LocalDate;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceViewerInvoiceResponse {
    private Long relocationId;
    private String invoiceNumber;
    private SimpleEntityResponse sender;
    private SimpleEntityResponse recipient;
    private LocalDate date;
    private String state;
}
