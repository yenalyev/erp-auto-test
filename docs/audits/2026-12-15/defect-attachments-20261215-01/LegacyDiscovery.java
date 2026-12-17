import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;

/** Read-only discovery; a new record cannot substitute for the V252 migration. */
class LegacyDiscovery {
    public static void main(String[] args) throws Exception {
        System.setProperty("env", "dev");
        System.setProperty("db.url", "jdbc:postgresql://candyshop-db.dev.cukerochka.sbs:5432/cukerochka?connectTimeout=8&socketTimeout=15");
        var db = new DatabaseHelper();
        try {
            var connection = db.getConnection(); connection.setReadOnly(true);
            List<Map<String, Object>> migrations = new ArrayList<>(), rows = new ArrayList<>();
            try (var statement = connection.createStatement()) {
                statement.setQueryTimeout(15);
                try (var result = statement.executeQuery("SELECT version, script, installed_on, success FROM flyway_schema_history WHERE version='252'")) {
                    while (result.next()) migrations.add(Map.of("version", result.getString(1), "script", result.getString(2),
                            "installedOn", result.getString(3), "success", result.getBoolean(4)));
                }
                try (var result = statement.executeQuery("""
                    SELECT d.id,d.storage_id,d.resource_id,r.name,d.created_at,d.updated_at,
                           d.attachment::text,d.attachments::text
                    FROM defect d JOIN resource r ON r.id=d.resource_id
                    WHERE d.attachment IS NOT NULL
                    ORDER BY d.id LIMIT 30
                    """)) {
                    while (result.next()) {
                        var row = new LinkedHashMap<String,Object>();
                        row.put("id",result.getLong(1));row.put("storageId",result.getLong(2));row.put("resourceId",result.getLong(3));
                        row.put("resourceName",result.getString(4));row.put("createdAt",result.getString(5));row.put("updatedAt",result.getString(6));
                        row.put("legacyAttachment",new ObjectMapper().readTree(result.getString(7)));
                        row.put("attachments",new ObjectMapper().readTree(result.getString(8)));rows.add(row);
                    }
                }
            }
            Files.writeString(Path.of(args[0]),new ObjectMapper().writerWithDefaultPrettyPrinter()
                    .writeValueAsString(Map.of("migration",migrations,"legacyRows",rows)));
            System.out.println("Read-only discovery: migrations="+migrations.size()+", legacyRows="+rows.size());
        } finally { db.closeConnection(); }
    }
}
