package com.erp.tests.framework;

import com.erp.data.factories.user.UserDataFactory;
import com.erp.models.response.UserModelResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UserProfileRequestContractTest {
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    public void fixtureCreateSendsRequiredProfileFields() {
        var body = mapper.valueToTree(UserDataFactory.createNamed("autotest-user", "Auto", "Test"));
        assertThat(body.path("businessUnit").asText()).isNotBlank();
        assertThat(body.path("notes").asText()).isNotBlank();
        assertThat(body.path("username").asText()).isEqualTo("autotest-user");
    }

    @Test
    public void profileUpdateAndDeactivationPreserveExistingDetails() throws Exception {
        var existing = mapper.readValue(
                "{\"username\":\"autotest-user\",\"businessUnit\":\"Склад А\",\"notes\":\"Примітка\",\"enabled\":true}",
                UserModelResponse.class);
        var update = UserDataFactory.fromExisting(existing).toBuilder().firstName("Updated").build();
        var deactivation = UserDataFactory.deactivated(existing);
        for (var request : java.util.List.of(update, deactivation)) {
            var body = mapper.valueToTree(request);
            assertThat(body.path("businessUnit").asText()).isEqualTo("Склад А");
            assertThat(body.path("notes").asText()).isEqualTo("Примітка");
        }
        assertThat(update.isEnabled()).isTrue();
        assertThat(deactivation.isEnabled()).isFalse();
    }

    @Test
    public void olderTestProfileGetsRequiredDetailsOnUpdate() {
        var existing = UserModelResponse.builder().username("autotest-legacy").notes(" ").enabled(true).build();
        var body = mapper.valueToTree(UserDataFactory.fromExisting(existing));
        assertThat(body.path("businessUnit").asText()).isNotBlank();
        assertThat(body.path("notes").asText()).isNotBlank();
    }
}
