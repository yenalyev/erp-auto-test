import com.erp.api.clients.*;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.erp.utils.auth.*;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.util.*;

/** Bounded read-only search for usable historical test data; missing blobs are recorded separately. */
class LegacyAvailability {
    public static void main(String[] args) throws Exception {
        System.setProperty("env", "dev");
        var db = new DatabaseHelper();var rows = new ArrayList<Map<String,Object>>();
        try {
            var connection=db.getConnection();connection.setReadOnly(true);
            try(var statement=connection.createStatement();var result=statement.executeQuery("""
                SELECT d.id,d.storage_id,d.attachment->>'filename',r.name
                FROM defect d JOIN storage s ON s.id=d.storage_id JOIN resource r ON r.id=d.resource_id
                CROSS JOIN flyway_schema_history h
                WHERE h.version='252' AND h.success=true AND d.attachment IS NOT NULL AND s.is_active=true
                  AND d.created_at<h.installed_on AND d.updated_at<h.installed_on
                ORDER BY d.id DESC LIMIT 20
                """)) {
                while(result.next())rows.add(new LinkedHashMap<>(Map.of("id",result.getLong(1),"storageId",result.getLong(2),
                        "filename",result.getString(3),"resourceName",result.getString(4))));
            }
        } finally {db.closeConnection();}
        try(var browser=new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth=new AuthService(ConfigProvider.getBackendUrl());auth.setPlaywrightSessionProvider(browser);
            var api=new ApiExecutor(new SessionClient(),auth);
            for(var row:rows) {
                var response=api.execute(ApiEndpointDefinition.DEFECT_ATTACHMENT_GET,UserRole.ADMIN,null,row.get("id"),row.get("filename"));
                row.put("httpStatus",response.statusCode());System.out.println("id="+row.get("id")+", fileStatus="+response.statusCode());
            }
        }
        Files.writeString(Path.of(args[0]),new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(rows));
    }
}
