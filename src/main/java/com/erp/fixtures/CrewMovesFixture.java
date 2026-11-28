package com.erp.fixtures;

import com.erp.models.response.StorageResponse;
import com.erp.data.factories.storage.StorageDataFactory;
import com.erp.enums.LocationFeature;
import com.erp.enums.UserRole;
import com.erp.utils.config.ConfigProvider;
import com.erp.utils.helpers.DatabaseHelper;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.Set;

/** Deterministic history fixture for test-owned storages on dev and isolated local workers. */
public final class CrewMovesFixture implements AutoCloseable {
    private final DatabaseHelper database;
    private Connection connection;
    private final StorageFixture storages;
    private final List<StorageResponse> crews = new ArrayList<>();
    public StorageResponse root, subUnit, pointA, pointB, crewA, crewB;
    public final LocalDate first = LocalDate.now().minusDays(30);
    public final LocalDate middle = first.plusDays(10);
    public final LocalDate latest = first.plusDays(20);

    public CrewMovesFixture(DatabaseHelper database, StorageFixture storages) {
        if (!"dev".equals(System.getProperty("env")) && !ConfigProvider.isIsolatedLocalWorker()) {
            throw new IllegalStateException("Synthetic crew history requires dev or an isolated local worker");
        }
        this.database = database;
        this.storages = storages;
    }

    public void prepare(long parentId) throws SQLException {
        // Acquire before any owned artifacts are created. Keep the connection for this scenario.
        connection = database.getValidatedConnection();
        root = storages.createStorage(StorageDataFactory.unitStorage(parentId, "moves-root-")
                .features(Set.of(LocationFeature.CREWS, LocationFeature.RELOCATIONS, LocationFeature.ORDERS)).build());
        subUnit = storages.createUnitStorage(root.getId(), "moves-sub-unit-");
        pointA = storages.createFlyPointStorage(subUnit.getId(), "moves-point-a-");
        pointB = storages.createFlyPointStorage(subUnit.getId(), "moves-point-b-");
        crewA = storages.createCrewStorage(pointA.getId(), "moves-a-");
        crews.add(crewA);
        crewB = storages.createCrewStorage(pointB.getId(), "moves-b-");
        crews.add(crewB);
        registerTeam(crewA);
        registerTeam(crewB);
        for (StorageResponse crew : crews) deleteSnapshots(connection, crew.getId());
        // Same-parent snapshots (e.g. rename) must merge, while A -> B -> A remains three periods.
        snapshot(crewA, pointA, first, first.plusDays(5));
        snapshot(crewA, pointA, first.plusDays(5), middle);
        snapshot(crewA, pointB, middle, latest);
        snapshot(crewA, pointA, latest, LocalDate.of(2099, 12, 31));
        snapshot(crewB, pointB, latest, LocalDate.of(2099, 12, 31));
    }

    Connection scenarioConnection() {
        return connection;
    }

    private void registerTeam(StorageResponse crew) throws SQLException {
        int teamId = -1 - (UUID.randomUUID().hashCode() & 0x3fffffff);
        try (PreparedStatement ps = connection.prepareStatement("""
                INSERT INTO crew.team (team_id, team_name, team_status, unit_id, unit_name,
                    team_storage_id, unit_storage_id, hierarchy_managed_until)
                VALUES (?, ?, 'ACTIVE', ?, ?, ?, ?, ?)
                """)) {
            ps.setInt(1, teamId);
            ps.setString(2, crew.getName());
            ps.setInt(3, teamId);
            ps.setString(4, root.getName());
            ps.setLong(5, crew.getId());
            ps.setLong(6, root.getId());
            ps.setObject(7, first.plusDays(5));
            ps.executeUpdate();
        }
    }

    private void snapshot(StorageResponse crew, StorageResponse parent, LocalDate from, LocalDate to)
            throws SQLException {
        snapshot(crew, parent, from.atStartOfDay(), to.atStartOfDay());
    }

    private void snapshot(StorageResponse crew, StorageResponse parent, LocalDateTime from, LocalDateTime to)
            throws SQLException {
        try (PreparedStatement ps = connection.prepareStatement("""
                INSERT INTO storage_a (id, from_date, to_date, name, type, parent_id, relation)
                VALUES (?, ?, ?, ?, 4, ?, 'INTERNAL')
                """)) {
            ps.setLong(1, crew.getId());
            ps.setTimestamp(2, Timestamp.valueOf(from));
            ps.setTimestamp(3, Timestamp.valueOf(to));
            ps.setString(4, crew.getName());
            ps.setLong(5, parent.getId());
            ps.executeUpdate();
        }
    }

    public record Period(StorageResponse parent, LocalDateTime from, LocalDateTime to) {}

    /** History-query seam only: never claim these synthetic snapshots prove source ingestion. */
    public void replaceHistory(StorageResponse crew, List<Period> periods) throws SQLException {
        requireOwned(crew.getId());
        if (periods.isEmpty() || periods.stream().anyMatch(p -> !p.from().isBefore(p.to())))
            throw new IllegalArgumentException("Non-empty chronological periods required");
        deleteSnapshots(connection, crew.getId());
        for (Period period : periods) snapshot(crew, period.parent(), period.from(), period.to());
    }

    public void setManagedUntil(long crewId, LocalDate date) throws SQLException {
        requireOwned(crewId);
        try (var ps = connection.prepareStatement("UPDATE crew.team SET hierarchy_managed_until = ? WHERE team_storage_id = ?")) {
            ps.setObject(1, date); ps.setLong(2, crewId);
            if (ps.executeUpdate() != 1) throw new IllegalStateException("Missing owned team");
        }
    }

    public LocalDate databaseToday() throws SQLException {
        try (var ps = connection.prepareStatement("SELECT current_date"); var rs = ps.executeQuery()) {
            rs.next(); return rs.getObject(1, LocalDate.class);
        }
    }

    public void useDefaultManagedUntil(long crewId) throws SQLException {
        requireOwned(crewId);
        try (var ps = connection.prepareStatement("UPDATE crew.team SET hierarchy_managed_until = DEFAULT WHERE team_storage_id = ?")) {
            ps.setLong(1, crewId); ps.executeUpdate();
        }
    }

    public void removeTeamMapping(long crewId) throws SQLException {
        requireOwned(crewId);
        try (var ps = connection.prepareStatement("DELETE FROM crew.team WHERE team_storage_id = ? AND team_id < 0")) {
            ps.setLong(1, crewId); ps.executeUpdate();
        }
    }

    private void requireOwned(long crewId) {
        if (crews.stream().noneMatch(c -> c.getId() == crewId)) throw new IllegalArgumentException("Unowned crew");
    }

    private void deleteSnapshots(Connection db, long id) throws SQLException {
        try (PreparedStatement ps = db.prepareStatement("DELETE FROM storage_a WHERE id = ?")) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    public LocalDate managedUntil(long crewId) throws SQLException {
        requireOwned(crewId);
        try (PreparedStatement ps = connection.prepareStatement(
                "SELECT hierarchy_managed_until FROM crew.team WHERE team_storage_id = ?")) {
            ps.setLong(1, crewId);
            try (var rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalStateException("Missing fixture team");
                return rs.getObject(1, LocalDate.class);
            }
        }
    }

    @Override
    public void close() throws SQLException {
        SQLException failure = null;
        Connection cleanupConnection = null;
        List<StorageResponse> cleanupCrews = crews;
        if (!crews.isEmpty()) {
            try {
                // Pin the connection for this independent cleanup sequence.
                cleanupConnection = database.getValidatedConnection();
            } catch (SQLException | RuntimeException e) {
                cleanupCrews = List.of();
                failure = new SQLException("Cannot connect to clean up owned crew history "
                        + crews.stream().map(StorageResponse::getId).toList(), e);
            }
        }
        for (StorageResponse crew : cleanupCrews) {
            try {
                try (PreparedStatement ps = cleanupConnection.prepareStatement(
                        "DELETE FROM crew.team WHERE team_storage_id = ? AND team_name = ? AND team_id < 0")) {
                    ps.setLong(1, crew.getId());
                    ps.setString(2, crew.getName());
                    ps.executeUpdate();
                }
                deleteSnapshots(cleanupConnection, crew.getId());
            } catch (SQLException e) {
                if (failure == null) failure = e; else failure.addSuppressed(e);
            }
        }
        // This fixture owns a nested tree. Archive children first rather than relying on
        // the unordered generic cleanup set (which otherwise leaves active parent units).
        List<StorageResponse> owned = new ArrayList<>(crews);
        java.util.Collections.reverse(owned);
        for (StorageResponse node : new StorageResponse[] {pointB, pointA, subUnit, root})
            if (node != null) owned.add(node);
        for (StorageResponse node : owned) {
            if (storages.archiveStorage(UserRole.ADMIN, node.getId())) storages.untrackForCleanup(node.getId());
        }
        // Archiving may itself create an audit snapshot; delete only these owned crew IDs.
        for (StorageResponse crew : cleanupCrews) {
            try { deleteSnapshots(cleanupConnection, crew.getId()); }
            catch (SQLException e) { if (failure == null) failure = e; else failure.addSuppressed(e); }
        }
        if (failure != null) throw failure;
    }
}
