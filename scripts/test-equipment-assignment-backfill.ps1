# TC-EQ-AH-MIG-001: run the shipped V228 script against disposable legacy rows.
param(
    [string]$BackendRepo = (Join-Path $PSScriptRoot '../../tk'),
    [string]$Revision = 'forgejo/develop'
)

$ErrorActionPreference = 'Stop'
# A Java child process on Windows can otherwise decode UTF-8 git blobs using the OEM code page.
[Console]::OutputEncoding = [Text.UTF8Encoding]::new($false)
$migration = git -C $BackendRepo show "${Revision}:src/main/resources/db/migration/V228__equipment_history_assignments.sql"
if ($LASTEXITCODE -ne 0) { throw "Cannot read V228 from $Revision" }
$fixture = Get-Content (Join-Path $PSScriptRoot 'equipment-assignment-backfill-fixture.sql') -Encoding UTF8
$verify = @'
SELECT 'missing' AS discrepancy, * FROM (
    SELECT * FROM expected_assignment_events EXCEPT ALL SELECT * FROM actual_assignment_events
) AS diff ORDER BY equipment_id, date_time;
SELECT 'surplus' AS discrepancy, * FROM (
    SELECT * FROM actual_assignment_events EXCEPT ALL SELECT * FROM expected_assignment_events
) AS diff ORDER BY equipment_id, date_time;
'@
$assert = @'
DO $$ BEGIN
    IF EXISTS (SELECT * FROM expected_assignment_events EXCEPT ALL SELECT * FROM first_assignment_events)
        OR EXISTS (SELECT * FROM first_assignment_events EXCEPT ALL SELECT * FROM expected_assignment_events)
        OR EXISTS (SELECT * FROM expected_assignment_events EXCEPT ALL SELECT * FROM actual_assignment_events)
        OR EXISTS (SELECT * FROM actual_assignment_events EXCEPT ALL SELECT * FROM expected_assignment_events)
        OR NOT EXISTS (SELECT 1 FROM equipment_operation_history
            WHERE equipment_id = 2 AND date_time = '2026-01-01 08:59:00+00' AND storage_id = 10
              AND operation = 'ADDED' AND message = 'Основний засіб INV-2 додано')
    THEN RAISE EXCEPTION 'CPMA-1235 migration did not preserve history exactly once'; END IF;
END $$;
'@

$originalEncoding = $OutputEncoding
try {
    $OutputEncoding = [Text.UTF8Encoding]::new($false)
    @($fixture; 'BEGIN;'; $migration; 'COMMIT;'; $verify;
        'CREATE TEMP TABLE first_assignment_events AS SELECT * FROM actual_assignment_events;';
        'BEGIN;'; $migration; 'COMMIT;'; $verify; $assert) |
        docker run --rm --network none --pull never -i postgres:17.0 bash -euc ('
            install -o postgres -g postgres -d /tmp/equipment-pg
            gosu postgres initdb -D /tmp/equipment-pg --no-locale --encoding=UTF8 --auth=trust >/dev/null
            gosu postgres pg_ctl -D /tmp/equipment-pg -o "-k /tmp -c listen_addresses=" -l /tmp/equipment-pg.log -w start >/dev/null
            psql -h /tmp -U postgres -X -v ON_ERROR_STOP=1
        '.Replace("`r", ""))
    $migrationExit = $LASTEXITCODE
} finally {
    $OutputEncoding = $originalEncoding
}
exit $migrationExit
