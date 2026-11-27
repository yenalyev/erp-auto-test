package com.erp.fixtures;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.UUID;

/** Owned source replicas for DEV sync E2E. Requires writable imported planning tables. */
public final class CrewMovesSourceFixture implements AutoCloseable {
    private final Connection db;
    private final CrewMovesFixture history;
    public final String marker = "cmov-" + UUID.randomUUID().toString().substring(0, 12);
    public final int teamId;
    public final long eventId;
    private boolean sourceEnabled;
    private boolean flightSeeded;

    public CrewMovesSourceFixture(CrewMovesFixture history) throws SQLException {
        this.db = history.scenarioConnection();
        this.history = history;
        try (var ps = db.prepareStatement("SELECT team_id FROM crew.team WHERE team_storage_id = ?")) {
            ps.setLong(1, history.crewA.getId());
            try (var rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalStateException("Missing owned crew");
                teamId = rs.getInt(1);
            }
        }
        eventId = -Math.abs(UUID.randomUUID().getMostSignificantBits() % 1_000_000_000_000L) - 1;
    }

    public void preparePlanning() throws SQLException {
        // Every source key is private; no existing external crew or schedule is changed.
        sourceEnabled = true;
        execute("INSERT INTO crew.unit (unit_id, unit_name, storage_id, sync_enabled) VALUES (?, ?, ?, true)",
                teamId, history.root.getName(), history.root.getId());
        execute("INSERT INTO crew.sub_unit (commander_index, sub_unit_name, sub_unit_storage_id) VALUES (?, ?, ?)",
                teamId, history.subUnit.getName(), history.subUnit.getId());
        execute("""
                INSERT INTO imp.vw_cs_teams (team_id, team_name, team_code, status, unit_id, commander_index)
                VALUES (?, ?, ?, 'ACTIVE', ?, ?)
                """, teamId, history.crewA.getName(), marker, teamId, teamId);
        execute("""
                UPDATE crew.team SET sub_unit_storage_id = ?, fly_point_name = ?, fly_point_id = ?
                WHERE team_id = ? AND team_storage_id = ?
                """, history.subUnit.getId(), history.pointA.getName(), history.pointA.getId(), teamId, history.crewA.getId());
        execute("""
                INSERT INTO imp.vw_cs_watch_schedule (row_id, watch_date, team_code, position_name)
                VALUES (?, current_date, ?, ?)
                """, teamId, marker, history.pointA.getName());
    }

    public void changePlanningToPointB() throws SQLException {
        changePlanningTo(history.pointB.getName());
    }

    public void changePlanningTo(String pointName) throws SQLException {
        execute("UPDATE imp.vw_cs_watch_schedule SET position_name = ? WHERE row_id = ? AND team_code = ?",
                pointName, teamId, marker);
    }

    public void prepareFlightAtPointB() throws SQLException {
        prepareFlightAt(history.pointB.getName());
    }

    public void prepareFlightAt(String pointName) throws SQLException {
        flightSeeded = true;
        // Seam after Fight import, with an unmapped ammunition ID: a PENDING write-off cannot debit stock.
        execute("""
                INSERT INTO crew.team_flight_log (event_id, updated_at, flight_timestamp, unit_name,
                    sub_unit_name, team_id, team_name, ammunition_id, ammunition_name, amount,
                    comment, status, fly_point_name)
                VALUES (?, current_timestamp, current_timestamp, ?, ?, ?, ?, ?, ?, 1, ?, 'NEW', ?)
                """, eventId, history.root.getName(), history.subUnit.getName(), teamId,
                history.crewA.getName(), teamId, marker, marker, pointName);
    }

    public String flightStatus() throws SQLException {
        try (var ps = db.prepareStatement("SELECT status FROM crew.team_flight_log WHERE event_id = ? AND comment = ?")) {
            ps.setLong(1, eventId); ps.setString(2, marker);
            try (var rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalStateException("Missing owned flight");
                return rs.getString(1);
            }
        }
    }

    private void execute(String sql, Object... values) throws SQLException {
        try (var ps = db.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++) ps.setObject(i + 1, values[i]);
            ps.executeUpdate();
        }
    }

    @Override public void close() throws SQLException {
        if (flightSeeded) {
            // Preserve evidence if a supposedly unmapped test resource was resolved unexpectedly.
            try (var ps = db.prepareStatement("""
                    SELECT count(*) FROM storage_item_write_off
                    WHERE source = 'FLIGHT' AND source_id = ? AND operation_comment = ? AND status <> 'PENDING'
                    """)) {
                ps.setString(1, Long.toString(eventId)); ps.setString(2, marker);
                try (var rs = ps.executeQuery()) {
                    rs.next();
                    if (rs.getLong(1) != 0) throw new IllegalStateException("Owned flight affected stock; preserved: " + marker);
                }
            }
            execute("DELETE FROM crew.team_flight_log WHERE event_id = ? AND team_id = ? AND comment = ?", eventId, teamId, marker);
            execute("""
                    DELETE FROM storage_item_write_off WHERE source = 'FLIGHT' AND source_id = ?
                    AND operation_comment = ? AND status = 'PENDING'
                    """, Long.toString(eventId), marker);
        }
        if (sourceEnabled) {
            execute("DELETE FROM imp.vw_cs_watch_schedule WHERE row_id = ? AND team_code = ?", teamId, marker);
            execute("DELETE FROM imp.vw_cs_teams WHERE team_id = ? AND team_code = ?", teamId, marker);
            execute("DELETE FROM crew.sub_unit WHERE commander_index = ? AND sub_unit_storage_id = ?", teamId, history.subUnit.getId());
            execute("DELETE FROM crew.unit WHERE unit_id = ? AND storage_id = ?", teamId, history.root.getId());
        }
    }
}
