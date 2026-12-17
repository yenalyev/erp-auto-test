import com.erp.utils.config.ConfigProvider;
import com.erp.utils.auth.AuthService;
import com.erp.utils.auth.PlaywrightSessionProvider;
import com.erp.api.clients.ApiExecutor;
import com.erp.api.clients.SessionClient;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.time.Instant;
import java.util.*;

/** Read-only diagnosis of explicitly supplied test-owned point/resource IDs; no TestNG execution. */
public class FlyPointDailyBalanceProbe {
    public static void main(String[] args) throws Exception {
        if (!"dev".equals(System.getProperty("env"))
                || !"https://dev.cukerochka.sbs".equals(ConfigProvider.getBaseUrl())
                || !ConfigProvider.getDbUrl().contains("candyshop-db.dev.cukerochka.sbs"))
            throw new IllegalStateException("Expected ERP dev endpoints");
        long point = Long.parseLong(args[1]);
        var report = new LinkedHashMap<String, Object>();
        report.put("capturedAtUtc", Instant.now().toString());
        report.put("environment", "dev");
        var properties = new Properties();
        properties.setProperty("user", ConfigProvider.getDbUsername());
        properties.setProperty("password", ConfigProvider.getDbPassword());
        properties.setProperty("connectTimeout", "12");
        try (var connection = DriverManager.getConnection(ConfigProvider.getDbUrl(), properties)) {
            connection.setReadOnly(true);
            connection.setAutoCommit(false);
            report.put("readOnly", connection.isReadOnly());
            try (var st = connection.createStatement()) { st.execute("SET LOCAL statement_timeout='15s'"); }
            report.put("migrations", read(connection, "SELECT version, description, installed_on, success "
                    + "FROM flyway_schema_history WHERE version IN ('238','254','256','257') ORDER BY installed_rank"));
            report.put("deployedBalanceFunction", read(connection,
                    "SELECT pg_get_functiondef('stock_balance_at(bigint,bigint,date)'::regprocedure) AS definition"));
            var owned = new ArrayList<Object>();
            for (int i = 2; i < args.length; i++) {
                long resource = Long.parseLong(args[i]);
                var row = new LinkedHashMap<String,Object>();
                row.put("pointId", point); row.put("resourceId", resource);
                row.put("operations", read(connection, "SELECT id,operation_id,operation,date_time,created_at,amount,balance_after "
                        + "FROM resource_operation_history WHERE storage_id=? AND resource_id=? ORDER BY date_time,id", point,resource));
                row.put("corrections", read(connection, "SELECT id,business_day,from_date,to_date,delta,occurred_at,posted_at "
                        + "FROM storage_item_a_correction WHERE storage_id=? AND resource_id=? ORDER BY id", point,resource));
                row.put("snapshots", read(connection, "SELECT id,from_date,to_date,amount "
                        + "FROM storage_item_a WHERE storage_id=? AND resource_id=? ORDER BY from_date,to_date", point,resource));
                row.put("pendingCorrections", read(connection, "SELECT count(*) AS pending "
                        + "FROM storage_item_a_correction WHERE storage_id=? AND resource_id=? AND from_date IS NULL", point,resource));
                row.put("balanceBranches", read(connection, """
                        WITH history AS (
                            SELECT h.*, (h.date_time AT TIME ZONE 'Europe/Kyiv')::date AS day
                            FROM resource_operation_history h WHERE h.storage_id=? AND h.resource_id=?
                        ), values_at_day AS (
                            SELECT id,operation_id,operation,day,date_time,created_at,amount,
                                   balance_after AS stored_balance_after,
                                   stock_balance_at(storage_id,resource_id,day) AS opening,
                                   SUM(stock_operation_sign(operation)*amount)
                                       OVER(PARTITION BY day ORDER BY date_time,id) AS day_delta
                            FROM history
                        ) SELECT *, opening+day_delta AS recalculated,
                                    COALESCE(opening+day_delta,stored_balance_after) AS first_two_api_branches
                          FROM values_at_day ORDER BY date_time,id
                        """, point,resource));
                row.put("dailyBalances", read(connection, "SELECT d::date AS day,stock_balance_at(?, ?, d::date) AS balance_start "
                        + "FROM generate_series((now() AT TIME ZONE 'Europe/Kyiv')::date - 4, "
                        + "(now() AT TIME ZONE 'Europe/Kyiv')::date, interval '1 day') d", point,resource));
                owned.add(row);
            }
            report.put("ownedData", owned);
            connection.rollback();
        }
        var apiReadback = new ArrayList<Object>();
        try (var browser = new PlaywrightSessionProvider(ConfigProvider.getBackendUrl())) {
            var auth = new AuthService(ConfigProvider.getBackendUrl());
            auth.setPlaywrightSessionProvider(browser);
            var api = new ApiExecutor(new SessionClient(), auth);
            for (int i=2;i<args.length;i++) {
                long resource = Long.parseLong(args[i]);
                var response = api.executeWithQueryParams(ApiEndpointDefinition.FLY_POINT_GET_OPERATION_HISTORY,
                        UserRole.ADMIN, Map.of("resourceIds",resource,"size",100),point);
                apiReadback.add(Map.of("pointId",point,"resourceId",resource,"status",response.statusCode(),
                        "body",new ObjectMapper().readTree(response.asString())));
            }
        }
        report.put("delayedApiReadback", apiReadback);
        var json = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT).writeValueAsString(report);
        Files.writeString(Path.of(args[0]), "# Read-only dev diagnosis\n\n```json\n" + json + "\n```\n");
        System.out.println("Read-only evidence saved: " + args[0]);
    }

    private static List<Map<String,Object>> read(Connection c, String sql, Object... params) throws Exception {
        try (var st = c.prepareStatement(sql)) {
            for (int i=0;i<params.length;i++) st.setObject(i+1,params[i]);
            try (var rs=st.executeQuery()) {
                var rows=new ArrayList<Map<String,Object>>();
                while(rs.next()) {
                    var row=new LinkedHashMap<String,Object>();
                    for(int i=1;i<=rs.getMetaData().getColumnCount();i++) {
                        Object value=rs.getObject(i);
                        row.put(rs.getMetaData().getColumnLabel(i), value instanceof java.util.Date ? value.toString() : value);
                    }
                    rows.add(row);
                }
                return rows;
            }
        }
    }
}
