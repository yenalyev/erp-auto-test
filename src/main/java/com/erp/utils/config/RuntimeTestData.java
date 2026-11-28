package com.erp.utils.config;

import com.erp.enums.UserRole;

import java.util.EnumMap;
import java.util.Objects;

/** Lazily provisions and caches the actors and locations owned by the current run. */
public final class RuntimeTestData {
    public enum Location {
        PRIMARY_TEST_LOCATION,
        SECONDARY_TEST_LOCATION,
        ISOLATED_TEST_LOCATION,
        UNIT,
        REQUESTER,
        GATHERING,
        EXTERNAL_SUPPLIER,
        MIXED_FULL_ACCESS,
        MIXED_READ_ONLY,
        CUKRARNIA_ROOT,
        ORDER_AVAILABILITY_ROOT
    }

    public record Credentials(String username, String password) {
        public Credentials {
            if (username == null || username.isBlank() || password == null || password.isBlank()) {
                throw new IllegalArgumentException("Runtime credentials must be non-empty");
            }
        }

        @Override
        public String toString() { return "Credentials[username=" + username + ", password=***]"; }
    }

    public interface Provisioner {
        long createLocation(Location location);
        Credentials createUser(UserRole role);
    }

    private static volatile RuntimeTestData current;
    private final Provisioner provisioner;
    private final EnumMap<Location, Long> locations = new EnumMap<>(Location.class);
    private final EnumMap<UserRole, Credentials> users = new EnumMap<>(UserRole.class);

    private RuntimeTestData(Provisioner provisioner) {
        this.provisioner = Objects.requireNonNull(provisioner);
    }

    public static synchronized void initialize(Provisioner provisioner) {
        if (current != null) throw new IllegalStateException("Runtime test data is already initialized");
        current = new RuntimeTestData(provisioner);
    }

    public static synchronized void reset() { current = null; }

    private static RuntimeTestData requireCurrent() {
        RuntimeTestData data = current;
        if (data == null) throw new IllegalStateException(
                "Runtime test data is unavailable. Initialize it with an admin-backed fixture before use.");
        return data;
    }

    public static long location(Location location) { return requireCurrent().resolveLocation(location); }
    public static Credentials user(UserRole role) { return requireCurrent().resolveUser(role); }

    // Creation can recursively resolve other slots; avoid Map.computeIfAbsent during recursion.
    private synchronized long resolveLocation(Location location) {
        Long id = locations.get(location);
        if (id == null) {
            id = provisioner.createLocation(location);
            if (id <= 0) throw new IllegalStateException("Invalid generated location ID for " + location);
            locations.put(location, id);
        }
        return id;
    }

    private synchronized Credentials resolveUser(UserRole role) {
        Credentials credentials = users.get(role);
        if (credentials == null) {
            credentials = Objects.requireNonNull(provisioner.createUser(role));
            users.put(role, credentials);
        }
        return credentials;
    }
}
