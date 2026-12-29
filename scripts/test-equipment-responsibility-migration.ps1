param([string]$BackendRepo=(Join-Path $PSScriptRoot '../../tk'),[string]$Revision='forgejo/develop')
$ErrorActionPreference='Stop'
# A Java child process on Windows can otherwise decode UTF-8 git blobs using the OEM code page.
[Console]::OutputEncoding = [Text.UTF8Encoding]::new($false)
$migration=git -C $BackendRepo show "${Revision}:src/main/resources/db/migration/V268__equipment_responsible_person.sql"
if($LASTEXITCODE -ne 0){throw 'Cannot read unmodified V268'}
$fixture=@'
CREATE TABLE employee(id BIGINT PRIMARY KEY, call_sign TEXT);
CREATE TABLE equipment(id BIGINT PRIMARY KEY, current_assignee_id BIGINT REFERENCES employee(id), status TEXT, storage_id BIGINT, service_id BIGINT);
CREATE TABLE equipment_operation_history(id BIGINT PRIMARY KEY, equipment_id BIGINT, context JSONB);
INSERT INTO employee VALUES (11,'legacy person'),(12,'responsible person');
INSERT INTO equipment VALUES (21,11,'ASSIGNED',31,41),(22,NULL,'AVAILABLE',32,NULL);
INSERT INTO equipment_operation_history VALUES (51,21,'{"assignee":{"id":11}}');
CREATE TEMP TABLE legacy_equipment AS TABLE equipment;
CREATE TEMP TABLE legacy_history AS TABLE equipment_operation_history;
CREATE TEMP TABLE legacy_employees AS TABLE employee;
'@
$assert=@'
DO $$ BEGIN
 IF EXISTS (SELECT * FROM legacy_equipment EXCEPT ALL SELECT id,current_assignee_id,status,storage_id,service_id FROM equipment)
 OR EXISTS (SELECT id,current_assignee_id,status,storage_id,service_id FROM equipment EXCEPT ALL SELECT * FROM legacy_equipment)
 OR EXISTS (SELECT * FROM legacy_history EXCEPT ALL SELECT * FROM equipment_operation_history)
 OR EXISTS (SELECT * FROM equipment_operation_history EXCEPT ALL SELECT * FROM legacy_history)
 OR EXISTS (SELECT * FROM legacy_employees EXCEPT ALL SELECT * FROM employee)
 OR EXISTS (SELECT * FROM employee EXCEPT ALL SELECT * FROM legacy_employees)
 THEN RAISE EXCEPTION 'V268 changed legacy data'; END IF;
END $$;
'@
$independence=@'
DO $$ BEGIN
 IF EXISTS(SELECT 1 FROM equipment WHERE responsible_person_id IS NOT NULL) THEN RAISE EXCEPTION 'New responsible must default to null'; END IF;
END $$;
UPDATE equipment SET responsible_person_id=12 WHERE id=21;
DO $$ BEGIN
 IF (SELECT responsible_person_id FROM equipment WHERE id=21)<>12 THEN RAISE EXCEPTION 'Responsible not saved'; END IF;
 BEGIN
  UPDATE equipment SET responsible_person_id=999 WHERE id=22;
  RAISE EXCEPTION 'Invalid employee FK accepted';
 EXCEPTION WHEN foreign_key_violation THEN NULL;
 END;
END $$;
UPDATE equipment SET responsible_person_id=NULL WHERE id=21;
SELECT 'TC-EQU-RESP-MIG-001 PASS: V268 twice preserves legacy temporary use and independent nullable FK';
'@
$savedEncoding=$OutputEncoding
try {
 $OutputEncoding=[Text.UTF8Encoding]::new($false)
 @($fixture;'BEGIN;';$migration;'COMMIT;';$assert;'BEGIN;';$migration;'COMMIT;';$assert;$independence;$assert) |
 docker run --rm --network none --pull never -i postgres:17.0 bash -euc ('
 install -o postgres -g postgres -d /tmp/responsibility-pg
 gosu postgres initdb -D /tmp/responsibility-pg --no-locale --encoding=UTF8 --auth=trust >/dev/null
 gosu postgres pg_ctl -D /tmp/responsibility-pg -o "-k /tmp -c listen_addresses=" -l /tmp/responsibility-pg.log -w start >/dev/null
 psql -h /tmp -U postgres -X -v ON_ERROR_STOP=1
 '.Replace("`r", ""))
 $code=$LASTEXITCODE
} finally {$OutputEncoding=$savedEncoding}
exit $code
