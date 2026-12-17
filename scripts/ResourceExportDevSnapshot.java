import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.sql.*;
import java.util.*;

/** Read-only dev dump for an explicitly requested isolated resource-export retest. */
public class ResourceExportDevSnapshot {
    public static void main(String[] args) throws Exception {
        System.setProperty("env", "dev");
        String url = ConfigProvider.getDbUrl();
        String expected = "jdbc:postgresql://candyshop-db.dev.cukerochka.sbs:5432/";
        if (!url.startsWith(expected)) throw new IllegalStateException("Explicit dev DB endpoint required");
        var output = Path.of(args[0]).toAbsolutePath();
        Files.createDirectories(output);
        var evidence = new LinkedHashMap<String,Object>();
        evidence.put("source", url); evidence.put("capturedAt", java.time.Instant.now().toString());
        try (var connection = DriverManager.getConnection(url, ConfigProvider.getDbUsername(), ConfigProvider.getDbPassword())) {
            connection.setReadOnly(true);
            try (var statement = connection.createStatement()) {
                try (var rs = statement.executeQuery("SELECT count(*),count(DISTINCT id),pg_database_size(current_database()) FROM resource WHERE id>0")) {
                    rs.next(); evidence.put("resourceRowsBeforeDump",rs.getLong(1)); evidence.put("uniqueIdsBeforeDump",rs.getLong(2));
                    evidence.put("databaseBytes", rs.getLong(3));
                }
                try (var rs = statement.executeQuery("SELECT version FROM flyway_schema_history WHERE success AND version IS NOT NULL ORDER BY installed_rank DESC LIMIT 1")) {
                    rs.next(); evidence.put("schemaVersion",rs.getString(1));
                }
            }
        }
        var pb = new ProcessBuilder("docker", "run", "--rm", "--env", "PGPASSWORD", "--env", "PGHOST",
                "--env", "PGPORT", "--env", "PGUSER", "--env", "PGDATABASE", "postgres:17",
                "pg_dump", "--format=custom", "--no-owner", "--no-acl");
        pb.environment().put("PGPASSWORD",ConfigProvider.getDbPassword());
        // Docker DNS need not inherit the host's VPN resolver.
        pb.environment().put("PGHOST",java.net.InetAddress.getByName("candyshop-db.dev.cukerochka.sbs").getHostAddress());
        pb.environment().put("PGPORT","5432"); pb.environment().put("PGUSER",ConfigProvider.getDbUsername());
        pb.environment().put("PGDATABASE",url.substring(expected.length()).split("\\?")[0]);
        pb.redirectOutput(output.resolve("dev.dump").toFile());
        pb.redirectError(output.resolve("pg-dump.log").toFile());
        int code = pb.start().waitFor();
        if(code != 0) throw new IllegalStateException("Read-only pg_dump failed; inspect pg-dump.log");
        evidence.put("dumpBytes",Files.size(output.resolve("dev.dump")));
        try (var input = Files.newInputStream(output.resolve("dev.dump"))) {
            var digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] buffer = new byte[1024*1024]; int n;
            while((n=input.read(buffer))!=-1) digest.update(buffer,0,n);
            evidence.put("seedSha256",HexFormat.of().formatHex(digest.digest()));
        }
        Files.writeString(output.resolve("snapshot.md"),"# Dev database snapshot\n\n```json\n"
                + new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(evidence)+"\n```\n");
        System.out.println("Dev snapshot captured: " + evidence);
    }
}
