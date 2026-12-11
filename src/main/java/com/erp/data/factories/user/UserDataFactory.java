package com.erp.data.factories.user;

import com.erp.models.request.UserRequest;
import com.erp.models.response.UserModelResponse;

public final class UserDataFactory {
    public static final String TEST_BUSINESS_UNIT = "Автотест ERP";
    public static final String TEST_NOTES = "Користувач для автоматизованого тесту ERP";

    private UserDataFactory() {
    }

    public static UserRequest createRandom(String prefix) {
        return createNamed(prefix + System.currentTimeMillis(), "Auto", "Test");
    }

    public static UserRequest createNamed(String username, String firstName, String lastName) {
        return testProfile(username).firstName(firstName).lastName(lastName).build();
    }

    public static UserRequest.UserRequestBuilder testProfile(String username) {
        return UserRequest.builder()
                .username(username)
                .firstName("Auto")
                .lastName("Test")
                .rank("")
                .businessUnit(TEST_BUSINESS_UNIT)
                .notes(TEST_NOTES);
    }

    public static UserRequest fromExisting(UserModelResponse existing) {
        return UserRequest.builder()
                .username(existing.getUsername())
                .firstName(existing.getFirstName())
                .lastName(existing.getLastName())
                .rank(existing.getRank() != null ? existing.getRank() : "")
                .businessUnit(defaultIfBlank(existing.getBusinessUnit(), TEST_BUSINESS_UNIT))
                .notes(defaultIfBlank(existing.getNotes(), TEST_NOTES))
                .enabled(existing.isEnabled())
                .build();
    }

    // Profiles created before the extra fields were introduced can still have no details.
    private static String defaultIfBlank(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }

    public static UserRequest deactivated(UserModelResponse existing) {
        return fromExisting(existing).toBuilder()
                .enabled(false)
                .build();
    }
}
