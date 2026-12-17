import com.erp.utils.config.ConfigProvider;
import com.erp.utils.assertions.ResourceExportAssertions;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;
import java.time.Instant;
import java.util.*;

/** Read-only diagnosis, no TestNG registration and no SUT modifications. */
public class ResourceExportPaginationProbe {
    private static final ObjectMapper JSON = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    private static final String COLUMNS = "r.id,r.asset_category,r.category_id,r.created_at,r.created_by,"
            + "(SELECT CASE WHEN COUNT(i.resource_id)>0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id=r.id) AS has_image,"
            + "r.is_active,r.name,r.non_series,r.notes,r.resource_faita_alias,%sr.tags,r.unit_id,r.updated_at,r.updated_by";

    public static void main(String[] args) throws Exception {
        boolean isolated = Boolean.getBoolean("resource.probe.isolated");
        System.setProperty("env", isolated ? "local-parallel" : "dev");
        String url = ConfigProvider.getDbUrl();
        if (isolated ? !url.equals("jdbc:postgresql://postgres:5432/tkdb")
                : !url.startsWith("jdbc:postgresql://candyshop-db.dev.cukerochka.sbs:5432/"))
            throw new IllegalStateException("Expected explicit ERP dev or isolated worker database endpoint");
        Properties props = new Properties();
        props.setProperty("user", ConfigProvider.getDbUsername());
        props.setProperty("password", ConfigProvider.getDbPassword());
        props.setProperty("connectTimeout", "12");
        props.setProperty("ApplicationName", "erp-auto-test-readonly-resource-export-diagnosis");
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("startedAtUtc", Instant.now().toString()); report.put("environment", isolated ? "local-isolated-dev-copy" : "dev");
        report.put("database", url);
        try (Connection connection = DriverManager.getConnection(url, props)) {
            connection.setReadOnly(true);
            connection.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
            connection.setAutoCommit(false);
            try (Statement statement = connection.createStatement()) {
                statement.execute("SET LOCAL statement_timeout='20s'");
                report.put("session", read(statement, "SELECT current_setting('transaction_read_only') AS read_only,"
                        + "current_setting('transaction_isolation') AS isolation,"
                        + "current_setting('server_version') AS server_version,"
                        + "current_setting('synchronize_seqscans') AS synchronize_seqscans,"
                        + "current_setting('random_page_cost') AS random_page_cost,"
                        + "current_setting('plan_cache_mode') AS plan_cache_mode"));
                report.put("primaryKey", read(statement, "SELECT pg_get_constraintdef(oid) AS definition FROM pg_constraint"
                        + " WHERE conrelid='resource'::regclass AND contype='p'"));
                report.put("tableCounts", read(statement, "SELECT count(*) AS rows,count(DISTINCT id) AS unique_ids FROM resource WHERE id>0"));
                report.put("columns", read(statement, "SELECT column_name,data_type FROM information_schema.columns"
                        + " WHERE table_schema='public' AND table_name='resource' ORDER BY ordinal_position"));
                report.put("migrations", read(statement, "SELECT version,description,success FROM flyway_schema_history"
                        + " WHERE version IN ('262','263') ORDER BY installed_rank"));
                if (args.length > 1 && "--inspect-statements".equals(args[1])) {
                    var extensions = read(statement, "SELECT extname FROM pg_extension WHERE extname='pg_stat_statements'");
                    report.put("statementStatisticsExtension", extensions);
                    if (!extensions.isEmpty()) report.put("resourceStatements", read(statement,
                            "SELECT calls,query FROM pg_stat_statements WHERE query ILIKE '%from resource r1_0 where r1_0.id>$1 offset $2 rows fetch first $3 rows only%'"
                            + " ORDER BY calls DESC LIMIT 20"));
                    connection.rollback();
                    Path destination = Path.of(args[0]); Files.createDirectories(destination.toAbsolutePath().getParent());
                    Files.writeString(destination, "# Resource statement inspection\n\n```json\n" + JSON.writeValueAsString(report) + "\n```\n");
                    System.out.println("Statement inspection completed: extensionPresent=" + !extensions.isEmpty());
                    return;
                }
                Set<Long> baseline = new LinkedHashSet<>();
                try (ResultSet rs = statement.executeQuery("SELECT id FROM resource WHERE id>0 ORDER BY id")) {
                    while (rs.next()) baseline.add(rs.getLong(1));
                }
                report.put("baselineIds", baseline);
                List<Map<String, Object>> variants = new ArrayList<>();
                boolean transition = args.length > 1 && "--plan-transition".equals(args[1]);
                boolean prepared = args.length > 1 && "--prepared".equals(args[1]);
                if (transition) {
                    variants.add(scanTransition(connection, false, baseline));
                    variants.add(scanTransition(connection, true, baseline));
                } else if (prepared) {
                    variants.add(scanPrepared(connection, "current_prepared_default", true, false, false, baseline));
                    variants.add(scanPrepared(connection, "legacy_prepared_default", false, false, false, baseline));
                    variants.add(scanPrepared(connection, "current_prepared_ordered_id", true, true, false, baseline));
                    variants.add(scanPrepared(connection, "current_prepare_threshold_zero", true, false, true, baseline));
                } else {
                    variants.add(scan(connection, "current_projection_unordered", true, false, baseline));
                    variants.add(scan(connection, "legacy_projection_unordered", false, false, baseline));
                    variants.add(scan(connection, "current_projection_ordered_id", true, true, baseline));
                }
                report.put("variants", variants);
            } finally { connection.rollback(); }
        }
        report.put("finishedAtUtc", Instant.now().toString());
        if (args.length > 2) {
            var comparisons = new ArrayList<Map<String, Object>>();
            var baselineIds = new LinkedHashSet<>((Set<Long>) report.get("baselineIds"));
            for (int i = 2; i < args.length; i++) {
                var workbook = Path.of(args[i]);
                var rows = ResourceExportAssertions.rows(Files.readAllBytes(workbook));
                var ids = rows.stream().skip(1).map(row -> Long.parseLong(row.getFirst())).toList();
                var unique = new LinkedHashSet<>(ids);
                var missing = new LinkedHashSet<>(baselineIds); missing.removeAll(unique);
                var extra = new LinkedHashSet<>(unique); extra.removeAll(baselineIds);
                var comparison = new LinkedHashMap<String, Object>();
                comparison.put("file", workbook.toString()); comparison.put("rows", ids.size());
                comparison.put("uniqueIds", unique.size()); comparison.put("missingIds", missing);
                comparison.put("unexpectedIds", extra);
                comparison.put("completeUniqueIds", ids.size()==unique.size() && missing.isEmpty() && extra.isEmpty());
                comparisons.add(comparison);
            }
            report.put("workbookComparisons", comparisons);
            report.put("workbookSnapshotCaveat", "HTTP download predates this SQL snapshot; exact set equality is checked, shared HTTP/SQL transaction is not claimed");
        }
        Path path = Path.of(args[0]); Files.createDirectories(path.toAbsolutePath().getParent());
        Files.writeString(path, "# Read-only resource pagination diagnosis\n\n```json\n" + JSON.writeValueAsString(report) + "\n```\n");
        System.out.println("Probe completed: " + path);
        for (Object value : (List<?>) report.get("variants")) {
            Map<?, ?> variant = (Map<?, ?>) value;
            System.out.println(variant.get("name") + " rows=" + variant.get("rows") + " unique=" + variant.get("uniqueIds")
                    + " duplicateIds=" + variant.get("duplicateIds") + " missing=" + variant.get("missingIdsCount"));
        }
        if (args.length > 1 && "--plan-transition".equals(args[1])) {
            var variants = (List<Map<String, Object>>) report.get("variants");
            var ordered = variants.get(1);
            if (!Boolean.TRUE.equals(ordered.get("completeUniqueIds"))
                    || !Boolean.TRUE.equals(ordered.get("bothPlanTypesUsed")))
                throw new AssertionError("ORDER BY id must preserve complete unique IDs across custom/generic plans");
        }
        if (report.containsKey("workbookComparisons")) {
            for (var comparison : (List<Map<String, Object>>)report.get("workbookComparisons"))
                if (!Boolean.TRUE.equals(comparison.get("completeUniqueIds")))
                    throw new AssertionError("Saved workbook differs from current database control: " + comparison.get("file"));
        }
    }

    /** Session-local plan choice only; both scans and the baseline share one read-only snapshot. */
    private static Map<String, Object> scanTransition(Connection connection, boolean ordered,
                                                      Set<Long> baseline) throws Exception {
        var result = new LinkedHashMap<String, Object>();
        String name = ordered ? "ordered_transition" : "unordered_transition";
        String query = "SELECT " + COLUMNS.formatted("r.responsible_unit,")
                + " FROM resource r WHERE r.id>$1" + (ordered ? " ORDER BY r.id" : "")
                + " OFFSET $2 ROWS FETCH FIRST $3 ROWS ONLY";
        result.put("name", name); result.put("sqlTemplate", query);
        var sequence = new ArrayList<Long>();
        var pages = new ArrayList<Map<String, Object>>();
        try (Statement statement = connection.createStatement()) {
            statement.execute("PREPARE " + name + "(bigint,integer,integer) AS " + query);
            try {
                for (int page = 0; page < 1000; page++) {
                    statement.execute("SET LOCAL plan_cache_mode=" + (page < 9 ? "force_custom_plan" : "force_generic_plan"));
                    String execution = "EXECUTE " + name + "(0," + (page * 500) + ",500)";
                    String plan;
                    try (var rs = statement.executeQuery("EXPLAIN (FORMAT JSON) " + execution)) {
                        rs.next(); plan = rs.getString(1);
                    }
                    var ids = new ArrayList<Long>();
                    try (var rs = statement.executeQuery(execution)) {
                        while (rs.next()) ids.add(rs.getLong("id"));
                    }
                    sequence.addAll(ids);
                    var info = new LinkedHashMap<String, Object>();
                    info.put("page", page); info.put("size", ids.size());
                    info.put("requestedPlan", page < 9 ? "custom" : "generic");
                    info.put("plan", JSON.readTree(plan));
                    pages.add(info);
                    if (ids.size() < 500) break;
                    if (page == 999) throw new IllegalStateException("Pagination guard exceeded");
                }
                var counters = read(statement, "SELECT custom_plans,generic_plans FROM pg_prepared_statements WHERE name='" + name + "'");
                result.put("planCounters", counters);
                result.put("bothPlanTypesUsed", !counters.isEmpty()
                        && ((Number)counters.getFirst().get("custom_plans")).longValue() > 0
                        && ((Number)counters.getFirst().get("generic_plans")).longValue() > 0);
            } finally {
                statement.execute("DEALLOCATE " + name);
                statement.execute("SET LOCAL plan_cache_mode=auto");
            }
        }
        var unique = new LinkedHashSet<>(sequence);
        var missing = new LinkedHashSet<>(baseline); missing.removeAll(unique);
        var unexpected = new LinkedHashSet<>(unique); unexpected.removeAll(baseline);
        result.put("rows", sequence.size()); result.put("uniqueIds", unique.size());
        result.put("duplicateIds", sequence.size() - unique.size());
        result.put("missingIdsCount", missing.size()); result.put("missingIds", missing);
        result.put("unexpectedIds", unexpected); result.put("pages", pages);
        result.put("completeUniqueIds", sequence.size() == unique.size() && missing.isEmpty() && unexpected.isEmpty());
        System.out.println(name + " rows=" + sequence.size() + " duplicateExtraRows=" + (sequence.size()-unique.size())
                + " missing=" + missing.size());
        return result;
    }

    private static Map<String, Object> scanPrepared(Connection connection, String name, boolean service,
                                                   boolean sorted, boolean disablePreparation, Set<Long> baseline) throws Exception {
        Map<String, Object> result = new LinkedHashMap<>();
        String select = "SELECT " + COLUMNS.formatted(service ? "r.responsible_unit," : "")
                + " FROM resource r WHERE r.id>?" + (sorted ? " ORDER BY r.id" : "")
                + " OFFSET ? ROWS FETCH FIRST ? ROWS ONLY";
        if (disablePreparation) select += " /* prepare_threshold_zero */";
        String serverSql = select.replace("r.id>?", "r.id>$1").replace("OFFSET ?", "OFFSET $2").replace("FIRST ?", "FIRST $3");
        result.put("name", name); result.put("sqlTemplate", select);
        List<Map<String, Object>> pages = new ArrayList<>();
        Map<Long, List<Integer>> positions = new LinkedHashMap<>();
        List<Long> sequence = new ArrayList<>();
        try (PreparedStatement st = connection.prepareStatement(select)) {
            var pg = st.unwrap(org.postgresql.PGStatement.class);
            if (disablePreparation) pg.setPrepareThreshold(0);
            result.put("prepareThreshold", pg.getPrepareThreshold());
            for (int page = 0; page < 1000; page++) {
                st.setLong(1, 0L); st.setInt(2, page * 500); st.setInt(3, 500);
                List<Long> ids = new ArrayList<>();
                try (ResultSet rs = st.executeQuery()) {
                    while (rs.next()) {
                        long id = rs.getLong("id"); ids.add(id); sequence.add(id);
                        positions.computeIfAbsent(id, ignored -> new ArrayList<>()).add(sequence.size() + 1);
                    }
                }
                Map<String, Object> info = new LinkedHashMap<>();
                info.put("page", page); info.put("offset", page * 500); info.put("size", ids.size());
                info.put("first20Ids", ids.stream().limit(20).toList());
                info.put("last5Ids", ids.subList(Math.max(0,ids.size()-5),ids.size()));
                info.put("sequenceSha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                        .digest(ids.toString().getBytes(StandardCharsets.UTF_8))));
                try (Statement metadata = connection.createStatement()) {
                    info.put("preparedStatements", read(metadata, "SELECT name,generic_plans,custom_plans FROM pg_prepared_statements"
                            + " WHERE statement='" + serverSql.replace("'", "''") + "'"));
                }
                pages.add(info);
                if (page % 5 == 0) { System.out.println(name + " page=" + page + " ids=" + ids.stream().limit(3).toList()
                        + " counters=" + info.get("preparedStatements")); System.out.flush(); }
                if (ids.size()<500) break;
            }
        }
        Map<Long,List<Integer>> duplicates = new LinkedHashMap<>();
        positions.forEach((id,rows) -> { if(rows.size()>1)duplicates.put(id,rows); });
        Set<Long> missing = new LinkedHashSet<>(baseline); missing.removeAll(positions.keySet());
        result.put("rows", sequence.size()); result.put("uniqueIds", positions.size()); result.put("duplicateIds", duplicates.size());
        result.put("duplicatePositionsExcelRows",duplicates); result.put("missingIdsCount",missing.size());result.put("missingIds",missing);
        result.put("pages",pages);
        try (Statement metadata = connection.createStatement();
             ResultSet rs = metadata.executeQuery("SELECT name FROM pg_prepared_statements WHERE statement='" + serverSql.replace("'", "''") + "'")) {
            if (rs.next()) {
                String statementName=rs.getString(1);
                try (Statement explain=connection.createStatement();ResultSet plan=explain.executeQuery("EXPLAIN (FORMAT JSON) EXECUTE \"" + statementName.replace("\"", "\"\"") + "\"(0,4500,500)")) {
                    plan.next();result.put("cachedPlanAfterScan",JSON.readTree(plan.getString(1)));
                }
            }
        }
        System.out.println(name + " completed: duplicateIds=" + duplicates.size() + " missing=" + missing.size());System.out.flush();
        return result;
    }

    private static Map<String, Object> scan(Connection connection, String name, boolean service,
                                           boolean sorted, Set<Long> baseline) throws Exception {
        Map<String, Object> result = new LinkedHashMap<>();
        String select = "SELECT " + COLUMNS.formatted(service ? "r.responsible_unit," : "")
                + " FROM resource r WHERE r.id>0" + (sorted ? " ORDER BY r.id" : "");
        result.put("name", name); result.put("sqlTemplate", select + " OFFSET ? ROWS FETCH FIRST 500 ROWS ONLY");
        List<Map<String, Object>> pages = new ArrayList<>();
        Map<Long, List<Integer>> positions = new LinkedHashMap<>();
        List<Long> sequence = new ArrayList<>();
        int page = 0;
        while (true) {
            String sql = select + " OFFSET " + (page * 500) + " ROWS FETCH FIRST 500 ROWS ONLY";
            String plan;
            try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery("EXPLAIN (FORMAT JSON) " + sql)) {
                rs.next(); plan = rs.getString(1);
            }
            List<Long> ids = new ArrayList<>();
            try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    long id = rs.getLong("id"); ids.add(id); sequence.add(id);
                    positions.computeIfAbsent(id, ignored -> new ArrayList<>()).add(sequence.size() + 1);
                }
            }
            Map<String, Object> info = new LinkedHashMap<>();
            info.put("page", page); info.put("offset", page * 500); info.put("size", ids.size());
            info.put("first20Ids", ids.stream().limit(20).toList());
            info.put("last5Ids", ids.subList(Math.max(0, ids.size()-5), ids.size()));
            info.put("sequenceSha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                    .digest(ids.toString().getBytes(StandardCharsets.UTF_8))));
            info.put("plan", JSON.readTree(plan)); pages.add(info);
            if (ids.size() < 500) break;
            if (++page > 1000) throw new IllegalStateException("Unexpected catalogue size");
        }
        Map<Long, List<Integer>> duplicates = new LinkedHashMap<>();
        positions.forEach((id, rows) -> { if (rows.size() > 1) duplicates.put(id, rows); });
        Set<Long> missing = new LinkedHashSet<>(baseline); missing.removeAll(positions.keySet());
        Set<Long> unexpected = new LinkedHashSet<>(positions.keySet()); unexpected.removeAll(baseline);
        result.put("rows", sequence.size()); result.put("uniqueIds", positions.size()); result.put("duplicateIds", duplicates.size());
        result.put("duplicatePositionsExcelRows", duplicates); result.put("missingIdsCount", missing.size()); result.put("missingIds", missing);
        result.put("unexpectedIds", unexpected); result.put("pages", pages);
        return result;
    }

    private static List<Map<String, Object>> read(Statement statement, String sql) throws Exception {
        List<Map<String, Object>> rows = new ArrayList<>();
        try (ResultSet rs = statement.executeQuery(sql)) {
            var meta = rs.getMetaData();
            while (rs.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                for (int c=1;c<=meta.getColumnCount();c++) row.put(meta.getColumnLabel(c),rs.getObject(c));
                rows.add(row);
            }
        }
        return rows;
    }
}
