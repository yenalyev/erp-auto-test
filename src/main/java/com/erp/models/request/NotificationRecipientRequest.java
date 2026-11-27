package com.erp.models.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class NotificationRecipientRequest {
    private Integer id;
    /** WHATSAPP | WEB_PUSH */
    private String type;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String userId;
    private String caption;
    private String addressInfo;
    /** ACTIVE | DISABLED */
    private String state;
}
