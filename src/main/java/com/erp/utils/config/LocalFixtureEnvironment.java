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
        if ("local-parallel".equals(profile)) {
            return ConfigProvider.isIsolatedLocalWorker();
        }
        if (!"local".equals(profile) || ConfigProvider.isSshEnabled()
                || !isLocalHttp(ConfigProvider.getBaseUrl())
                || !isLocalHttp(ConfigProvider.getBackendUrl())) {
            return false;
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
