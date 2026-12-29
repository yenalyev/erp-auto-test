# TC-EQ-AH-MIG-002: V249 removes only the deprecated table after V228.
# This checks a disposable database, not the production release prerequisite.
param(
    [string]$BackendRepo = (Join-Path $PSScriptRoot '../../tk'),
    [string]$Revision = 'forgejo/develop'
)

$ErrorActionPreference = 'Stop'
# A Java child process on Windows can otherwise decode UTF-8 git blobs using the OEM code page.
[Console]::OutputEncoding = [Text.UTF8Encoding]::new($false)
$backfill = git -C $BackendRepo show "${Revision}:src/main/resources/db/migration/V228__equipment_history_assignments.sql"
if ($LASTEXITCODE -ne 0) { throw "Cannot read V228 from $Revision" }
$drop = git -C $BackendRepo show "${Revision}:src/main/resources/db/migration/V249__drop_equipment_assignment.sql"
if ($LASTEXITCODE -ne 0) { throw "Cannot read V249 from $Revision" }
$fixture = Get-Content (Join-Path $PSScriptRoot 'equipment-assignment-backfill-fixture.sql') -Encoding UTF8
$snapshot = @'
-- The expected view depends on the legacy table only in this test fixture.
-- Snapshot actual history separately: passing DROP must not hide a backfill failure.
DROP VIEW expected_assignment_events;
CREATE TEMP TABLE history_before_drop AS TABLE equipment_operation_history;
CREATE TEMP TABLE employees_before_drop AS TABLE employee;
CREATE TEMP TABLE equipment_before_drop AS TABLE equipment;
'@
$assert = @'
DO $$ BEGIN
    IF to_regclass('equipment_assignment') IS NOT NULL THEN
        RAISE EXCEPTION 'V249 left the deprecated assignment table';
    END IF;
    IF EXISTS (SELECT * FROM history_before_drop EXCEPT ALL SELECT * FROM equipment_operation_history)
       OR EXISTS (SELECT * FROM equipment_operation_history EXCEPT ALL SELECT * FROM history_before_drop)
       OR EXISTS (SELECT * FROM employees_before_drop EXCEPT ALL SELECT * FROM employee)
       OR EXISTS (SELECT * FROM employee EXCEPT ALL SELECT * FROM employees_before_drop)
       OR EXISTS (SELECT * FROM equipment_before_drop EXCEPT ALL SELECT * FROM equipment)
       OR EXISTS (SELECT * FROM equipment EXCEPT ALL SELECT * FROM equipment_before_drop)
    THEN RAISE EXCEPTION 'V249 changed unified history, equipment or employees'; END IF;
END $$;
SELECT 'TC-EQ-AH-MIG-002 PASS: legacy table absent; unified history and siblings unchanged' AS result;
'@
$originalEncoding = $OutputEncoding
try {
    $OutputEncoding = [Text.UTF8Encoding]::new($false)
    @($fixture; 'BEGIN;'; $backfill; 'COMMIT;'; $snapshot;
        'BEGIN;'; $drop; 'COMMIT;'; $assert;
        'BEGIN;'; $drop; 'COMMIT;'; $assert) |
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
