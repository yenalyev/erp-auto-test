package com.erp.utils.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "classpath:config/${env}.properties",
        "classpath:config/default.properties"
})
public interface TestConfig extends Config {

    @Key("fight.integration.enabled")
    @DefaultValue("true")
    boolean fightIntegrationEnabled();

    @Key("faita.integration.enabled")
    @DefaultValue("true")
    boolean faitaIntegrationEnabled();


    // Frontend SPA URL (UI tests)
    @Key("base.url")
    @DefaultValue("http://localhost:8080")
    String baseUrl();

    /** Backend root for OAuth login and REST API (e.g. https://host/server on dev). Falls back to base.url. */
    @Key("backend.url")
    @DefaultValue("")
    String backendUrl();

    // Keycloak Authentication
    @Key("auth.keycloak.url")
    @DefaultValue("http://localhost:8180")
    String keycloakUrl();

    @Key("auth.keycloak.realm")
    @DefaultValue("erp-realm")
    String keycloakRealm();

    @Key("auth.keycloak.client.id")
    @DefaultValue("erp-client")
    String keycloakClientId();

    @Key("auth.keycloak.client.secret")
    @DefaultValue("")
    String keycloakClientSecret();

    // Database Configuration
    @Key("db.url")
    @DefaultValue("jdbc:postgresql://localhost:5432/erp_db")
    String dbUrl();

    @Key("db.username")
    @DefaultValue("postgres")
    String dbUsername();

    @Key("db.password")
    @DefaultValue("postgres")
    String dbPassword();

    // Other Settings
    @Key("use.database")
    @DefaultValue("false")
    boolean useDatabase();

    @Key("logging.verbose")
    @DefaultValue("true")
    boolean verboseLogging();

    @Key("api.timeout")
    @DefaultValue("30")
    int timeout();

    /** Max wait (seconds) for Playwright actions and UI element visibility. */
    @Key("ui.timeout")
    @DefaultValue("30")
    int uiTimeout();

    // User Credentials
    @Key("user.admin.username")
    @DefaultValue("admin")
    String adminUsername();

    @Key("user.admin.password")
    @DefaultValue("")
    String adminPassword();

    // Google Sheets
    @Key("google.sheets.spreadsheet.id")
    @DefaultValue("")
    String googleSheetsSpreadsheetId();

    @Key("google.sheets.enabled")
    @DefaultValue("false")
    boolean googleSheetsEnabled();

    // TCM integration
    @Key("tcm.enabled")
    @DefaultValue("false")
    boolean tcmEnabled();

    @Key("tcm.base.url")
    @DefaultValue("https://tcm.lab")
    String tcmBaseUrl();

    @Key("tcm.api.token")
    @DefaultValue("")
    String tcmApiToken();

    @Key("tcm.test.plan.id")
    @DefaultValue("0")
    long tcmTestPlanId();

    // SSH Tunnel Configuration
    @Key("ssh.enabled")
    @DefaultValue("false")
    boolean sshEnabled();

    @Key("ssh.host")
    @DefaultValue("")
    String sshHost();

    @Key("ssh.port")
    @DefaultValue("22")
    int sshPort();

    @Key("ssh.username")
    @DefaultValue("")
    String sshUsername();

    /** Absolute path to the private key file on the dev machine (e.g. C:/Users/me/.ssh/id_rsa). */
    @Key("ssh.key.path")
    @DefaultValue("")
    String sshKeyPath();

    /** SSH password — alternative to {@link #sshKeyPath()}. Use one of them. */
    @Key("ssh.password")
    @DefaultValue("")
    String sshPassword();

    /** Hostname of the PostgreSQL server as seen from the SSH server (usually localhost). */
    @Key("ssh.remote.db.host")
    @DefaultValue("localhost")
    String sshRemoteDbHost();

    @Key("ssh.remote.db.port")
    @DefaultValue("5432")
    int sshRemoteDbPort();

    /** Local port that the SSH tunnel will bind to on the dev machine. */
    @Key("ssh.local.port")
    @DefaultValue("5433")
    int sshLocalPort();

    // Bot integrations (whatsapp-bot, delivery-bot) — OAuth2 client_credentials
    @Key("bot.api.tests.enabled")
    @DefaultValue("true")
    boolean botApiTestsEnabled();

    @Key("bot.oauth.token.url")
    @DefaultValue("")
    String botOAuthTokenUrl();

    @Key("bot.oauth.client.id")
    @DefaultValue("inventory-bot")
    String botOAuthClientId();

    @Key("bot.oauth.client.secret")
    @DefaultValue("")
    String botOAuthClientSecret();

    /** OAuth2 grant_type ({@code GRANT_TYPE} in .env); same default as whatsapp-bot. */
    @Key("bot.oauth.grant.type")
    @DefaultValue("client_credentials")
    String botOAuthGrantType();

    /** Connect timeout for bot OAuth2 and internal API (seconds). */
    @Key("bot.api.timeout.connect.seconds")
    @DefaultValue("5")
    int botApiTimeoutConnectSeconds();

    /** Read timeout for bot OAuth2 and internal API (seconds). */
    @Key("bot.api.timeout.read.seconds")
    @DefaultValue("60")
    int botApiTimeoutReadSeconds();

    /** Max decoded response body size for bot internal API GET (bytes). */
    @Key("bot.api.max.response.bytes")
    @DefaultValue("67108864")
    long botApiMaxResponseBytes();

    /** Max wall-clock time (seconds) for bot-facing API responses. */
    @Key("bot.api.max.response.seconds")
    @DefaultValue("30")
    int botApiMaxResponseSeconds();

    /** Full URL for whatsapp-bot sync ({@code GET_DATA_URL} in .env). */
    @Key("bot.whatsapp.data.url")
    @DefaultValue("")
    String botWhatsappDataUrl();

    /** Full URL for delivery-bot sync ({@code GET_RELOCATIONS_DATA_URL} in .env). */
    @Key("bot.delivery.data.url")
    @DefaultValue("")
    String botDeliveryDataUrl();

    /** Full URL for delivery-bot location structure ({@code GET_STRUCTURE_DATA_URL} in .env). */
    @Key("bot.delivery.structure.url")
    @DefaultValue("")
    String botDeliveryStructureUrl();
}
