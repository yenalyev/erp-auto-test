import com.erp.utils.helpers.DatabaseHelper;
import com.erp.utils.config.ConfigProvider;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.sql.*;
import java.util.*;

/** Read-only discovery of deployed FAITA contracts; no event payloads or credentials are exported. */
public class PlanFaitaSchemaAudit {
    public static void main(String[] args) throws Exception {
        if (!"dev".equals(System.getProperty("env")) || !"https://dev.cukerochka.sbs".equals(ConfigProvider.getBaseUrl()))
            throw new IllegalStateException("Requires ERP dev config");
        DatabaseHelper helper = new DatabaseHelper();
        Map<String,Object> report = new LinkedHashMap<>();
        Map<String,String> queries = new LinkedHashMap<>();
        queries.put("identity", "SELECT current_database() AS database, current_setting('transaction_read_only') AS read_only, current_setting('TimeZone') AS timezone, now()::text AS captured_at");
        queries.put("columns", "SELECT table_schema,table_name,column_name,data_type FROM information_schema.columns WHERE (table_schema='faita' AND table_name IN ('ammo_agg_v3','ammunition','resource_alias_with_ammo','resource_alias_with_initiators','storage_alias')) OR (table_schema='public' AND table_name='business_unit_filter') ORDER BY table_schema,table_name,ordinal_position");
        queries.put("viewDefinitions", "SELECT schemaname,matviewname,definition FROM pg_matviews WHERE (schemaname='faita' AND matviewname='vw_ammo_usage') OR (schemaname='analytics' AND matviewname='vw_faita_by_day') ORDER BY schemaname");
        queries.put("filters", "SELECT name,include_ids,exclude_ids,usage_type FROM business_unit_filter WHERE name IN ('ПМ 414','СБС без ПМ 414')");
        queries.put("sourceCounts", "SELECT count(*) AS events, min(event_date_time)::text AS first_event,max(event_date_time)::text AS last_event FROM faita.ammo_agg_v3 WHERE event_date_time >= '2026-06-30' AND event_date_time < '2026-10-02'");
        try {
            Connection c=helper.getConnection();
            c.setReadOnly(true); c.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ); c.setAutoCommit(false);
            for(var q:queries.entrySet()) try(Statement s=c.createStatement()) {
                s.setQueryTimeout(60);
                try(ResultSet rs=s.executeQuery(q.getValue())) {
                    List<Map<String,Object>> rows=new ArrayList<>();
                    var md=rs.getMetaData();
                    while(rs.next()) { Map<String,Object> row=new LinkedHashMap<>(); for(int i=1;i<=md.getColumnCount();i++) row.put(md.getColumnLabel(i),rs.getObject(i)); rows.add(row); }
                    report.put(q.getKey(),rows);
                }
            }
            c.rollback();
        } finally { helper.closeConnection(); }
        Path out=Path.of(args[0]); Files.createDirectories(out.getParent());
        new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(out.toFile(),report);
        System.out.println("Read-only schema audit saved: "+out);
    }
}
