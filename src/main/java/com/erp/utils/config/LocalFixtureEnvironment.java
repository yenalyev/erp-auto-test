package com.erp.utils.config;

import org.postgresql.Driver;
import org.postgresql.PGProperty;

import java.net.URI;
import java.util.Arrays;
import java.util.Locale;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Pattern;

public final class LocalFixtureEnvironment {

    private static final Set<String> LOCAL_HOSTS = Set.of("localhost", "localhost.",
            "::1", "[::1]", "0:0:0:0:0:0:0:1", "[0:0:0:0:0:0:0:1]", "host.docker.internal");
    private static final Pattern IPV4_LOOPBACK = Pattern.compile("127(?:\\.(?:[1-9]?\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}");

    private LocalFixtureEnvironment() {
    }

    public static boolean isIsolatedLocal() {
        String profile = System.getProperty("env", "");
        boolean parallelWorker = "local-parallel".equals(profile);
        if ((!parallelWorker && !"local".equals(profile)) || ConfigProvider.isSshEnabled()
                || !isLocalHttp(ConfigProvider.getBaseUrl())
                || !isLocalHttp(ConfigProvider.getBackendUrl())) {
            return false;
        }

        // The parallel runner gives each worker its own network and these internal aliases.
        if (parallelWorker
                && "http://keycloak:8090".equals(ConfigProvider.getKeycloakUrl())
                && "jdbc:postgresql://postgres:5432/tkdb".equals(ConfigProvider.getDbUrl())) {
            return ConfigProvider.useDatabase() && "tk_local".equals(ConfigProvider.getDbUsername());
        }

        Properties database = Driver.parseURL(ConfigProvider.getDbUrl(), null);
        return isLocalHttp(ConfigProvider.getKeycloakUrl())
                && database != null
                && Arrays.stream(PGProperty.PG_HOST.getOrDefault(database).split(",", -1))
                .allMatch(LocalFixtureEnvironment::isLocalHost)
                && PGProperty.SOCKET_FACTORY.getOrDefault(database) == null;
    }

    public static boolean allows(String... sharedEnvironments) {
        return Arrays.asList(sharedEnvironments).contains(System.getProperty("env")) || isIsolatedLocal();
    }

    private static boolean isLocalHttp(String url) {
        try {
            URI uri = URI.create(url);
            return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getUserInfo() == null && isLocalHost(uri.getHost());
        } catch (IllegalArgumentException invalidUrl) {
            return false;
        }
    }

    private static boolean isLocalHost(String host) {
        return host != null && (LOCAL_HOSTS.contains(host.toLowerCase(Locale.ROOT))
                || IPV4_LOOPBACK.matcher(host).matches());
    }
}
