import com.erp.utils.helpers.DatabaseHelper;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

/** Read-only verification of IDs and markers explicitly captured from this task's logs. */
public class FaitaCategoryCleanupAudit {
    public static void main(String[] args) throws Exception {
        if (!"dev".equals(System.getProperty("env")) || !"https://dev.cukerochka.sbs".equals(ConfigProvider.getBaseUrl()))
            throw new IllegalStateException("Requires verified dev configuration");
        Set<Long> ids = new TreeSet<>();
        Set<String> markers = new TreeSet<>();
        for (int i = 1; i < args.length; i++) {
            String log = Files.readString(Path.of(args[i]));
            Matcher resources = Pattern.compile("DELETE https://dev\\.cukerochka\\.sbs/server/api/v1/resources/(\\d+)").matcher(log);
            while (resources.find()) ids.add(Long.parseLong(resources.group(1)));
            Matcher aliases = Pattern.compile("ERP(fmap-[0-9a-f]{8})-[AB]-").matcher(log);
            while (aliases.find()) markers.add(aliases.group(1));
        }
        if (ids.isEmpty() || markers.size() != 2) throw new IllegalStateException("Missing owned cleanup manifest");
        DatabaseHelper helper = new DatabaseHelper();
        Map<String, Object> evidence = new LinkedHashMap<>();
        evidence.put("environment", "dev");
        evidence.put("ownedResourceIds", ids);
        evidence.put("ownedAliasMarkers", markers);
        try {
            var connection = helper.getConnection();
            connection.setReadOnly(true);
            connection.setAutoCommit(false);
            for (long id : ids) {
                try (var statement = connection.prepareStatement("SELECT is_active FROM public.resource WHERE id=?")) {
                    statement.setLong(1, id);
                    try (var rows = statement.executeQuery()) {
                        if (!rows.next() || rows.getBoolean(1)) throw new AssertionError("Owned resource cleanup not confirmed: " + id);
                    }
                }
            }
            for (String marker : markers) for (String kind : List.of("ammo", "initiators")) {
                try (var statement = connection.prepareStatement("SELECT count(*) FROM faita.resource_alias_with_" + kind + " WHERE name LIKE ?")) {
                    statement.setString(1, "%" + marker + "%");
                    try (var rows = statement.executeQuery()) {
                        rows.next();
                        if (rows.getLong(1) != 0) throw new AssertionError("Owned alias survived cleanup: " + marker);
                    }
                }
            }
            connection.rollback();
            evidence.put("allOwnedResourcesInactive", true);
            evidence.put("remainingOwnedAliases", 0);
            evidence.put("readOnly", true);
        } finally { helper.closeConnection(); }
        new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(Path.of(args[0]).toFile(), evidence);
        System.out.println("Verified inactive resources=" + ids.size() + "; owned aliases remaining=0");
    }
}
