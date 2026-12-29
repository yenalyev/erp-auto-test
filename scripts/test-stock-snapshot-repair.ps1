# TC-REM-DATE-MIG-001. Run the original SQL only in an ephemeral, disconnected PostgreSQL.
param([string]$BackendRepo = (Join-Path $PSScriptRoot '../../tk'), [string]$Revision = 'forgejo/develop')
$ErrorActionPreference = 'Stop'
$sha = git -C $BackendRepo rev-parse --verify "$Revision^{commit}"
if ($LASTEXITCODE -ne 0) { throw "Cannot resolve $Revision" }
function Read-StockMigration([string]$Name) {
    $sql = git -C $BackendRepo show "${sha}:src/main/resources/db/migration/$Name.sql"
    if ($LASTEXITCODE -ne 0) { throw "Cannot read $Name" }
    "BEGIN;"
    $sql
    "COMMIT;"
}
$scriptSql = @(
@'
SET TIME ZONE 'Europe/Kyiv';
CREATE TABLE flyway_schema_history(version text,installed_on timestamptz);
INSERT INTO flyway_schema_history VALUES ('238','2026-12-01');
CREATE TABLE storage(id bigint primary key, relation text, kind text default 'LOCATION', parent_id bigint);
INSERT INTO storage(id,relation) VALUES (1,'INTERNAL'),(2,'EXTERNAL');
CREATE TABLE storage_item(storage_id bigint,resource_id bigint,amount numeric);
INSERT INTO storage_item VALUES (1,1,15033),(1,2,27),(1,3,14),(1,4,16);
CREATE TABLE storage_item_a(storage_id bigint,resource_id bigint,amount numeric,from_date date,to_date date);
INSERT INTO storage_item_a VALUES
 (1,1,11886,'2026-11-01','2026-11-01'),(1,1,15033,'2026-11-02','2099-12-31'),
 (1,2,20,'2026-11-01','2026-11-03'),(1,2,27,'2026-11-04','2099-12-31'),
 (1,3,10,'2026-11-01','2026-11-02'),(1,3,14,'2026-11-03','2099-12-31'),
 (1,4,10,'2026-11-01','2026-11-01'),(1,4,14,'2026-11-02','2026-11-03'),(1,4,16,'2026-11-04','2099-12-31');
CREATE TABLE relocation(id bigint,created_at timestamptz);
INSERT INTO relocation VALUES (1,'2026-10-31'),(2,'2026-11-03'),(3,'2026-11-02');
CREATE TABLE resource_operation_history(storage_id bigint,resource_id bigint,operation text,amount numeric,
 date_time timestamptz,created_at timestamptz,operation_id bigint,operation_source text default 'RELOCATION');
INSERT INTO resource_operation_history(storage_id,resource_id,operation,amount,date_time,created_at,operation_id) VALUES
 (1,1,'REMOVED',47034,'2026-10-31 23:59:59','2026-11-03',1),
 (1,1,'ADDED',3147,'2026-11-01 00:00','2026-11-01',4),
 (1,2,'ADDED',7,'2026-10-31','2026-11-03',2),
 (2,2,'REMOVED',7,'2026-10-31','2026-11-03',2),
 (1,3,'ADDED',4,'2026-10-31','2026-11-03',3),
 -- Same posting second, different windows. Only the first correction needs shortening.
 (1,4,'ADDED',4,'2026-10-31','2026-11-03',3),
 (1,4,'ADDED',2,'2026-11-01','2026-11-03',2);
CREATE TEMP TABLE original_stock AS TABLE storage_item;
CREATE TEMP TABLE original_snapshots AS TABLE storage_item_a;
'@
Read-StockMigration 'V238__storage_item_a_correction'
Read-StockMigration 'V248__incident_write_off_keeps_stock'
Read-StockMigration 'V257__backfill_stock_snapshot_corrections'
@'
-- Model the worker for this fixture only: posting times are well before the nightly snapshot.
UPDATE storage_item_a_correction SET business_day=occurred_at::date,from_date=occurred_at::date+1,to_date=posted_at::date;
CREATE TEMP TABLE good AS SELECT * FROM storage_item_a_correction WHERE storage_id=1 AND resource_id=2;
DO $$ BEGIN
 IF (SELECT count(*) FROM good)<>1 OR stock_balance_at(1,1,'2026-11-01') IS DISTINCT FROM -35148
 OR stock_balance_at(1,2,'2026-11-01') IS DISTINCT FROM 27
 OR stock_balance_at(2,2,'2026-11-01') IS DISTINCT FROM -7
 OR stock_balance_at(1,3,'2026-11-03') IS DISTINCT FROM 18
 THEN RAISE EXCEPTION 'V257 reproduction failed'; END IF;
END $$;
'@
Read-StockMigration 'V282__repair_stock_snapshot_corrections'
"SELECT stock_balance_at(1,4,'2026-11-02') AS after_v282;"
Read-StockMigration 'V283__shorten_remaining_stock_snapshot_corrections'
"SELECT stock_balance_at(1,4,'2026-11-02') AS after_v283;"
@'
DO $$ BEGIN
 IF EXISTS (TABLE original_stock EXCEPT ALL TABLE storage_item) OR EXISTS (TABLE storage_item EXCEPT ALL TABLE original_stock)
 OR EXISTS (TABLE original_snapshots EXCEPT ALL TABLE storage_item_a) OR EXISTS (TABLE storage_item_a EXCEPT ALL TABLE original_snapshots)
 OR EXISTS (TABLE good EXCEPT ALL TABLE storage_item_a_correction)
 THEN RAISE EXCEPTION 'Current stock, snapshot or valid correction changed'; END IF;
 IF EXISTS (SELECT 1 FROM storage_item i CROSS JOIN generate_series(date '2026-11-01',date '2026-11-04','1 day') d
   WHERE stock_balance_at(i.storage_id,i.resource_id,d::date) IS DISTINCT FROM i.amount - coalesce(
    (SELECT sum(CASE WHEN operation='ADDED' THEN amount ELSE -amount END)
     FROM resource_operation_history h WHERE h.storage_id=i.storage_id AND h.resource_id=i.resource_id AND h.date_time>=d),0))
 THEN RAISE EXCEPTION 'Incorrect opening stock or shortened interval'; END IF;
 IF EXISTS (SELECT FROM storage_item_a_correction WHERE storage_id=2) THEN RAISE EXCEPTION 'EXTERNAL survived'; END IF;
END $$;
INSERT INTO resource_operation_history(storage_id,resource_id,operation,amount,date_time,created_at,operation_id)
 VALUES (2,9,'REMOVED',2,'2026-11-04',now(),9);
UPDATE resource_operation_history SET amount=3 WHERE operation_id=9;
DELETE FROM resource_operation_history WHERE operation_id=9;
DO $$ BEGIN
 IF EXISTS (SELECT FROM storage_item_a_correction WHERE storage_id=2) THEN RAISE EXCEPTION 'EXTERNAL queued'; END IF;
END $$;
SELECT 'TC-REM-DATE-MIG-001 PASS' AS result,stock_balance_at(1,1,'2026-11-01') AS repaired,
 stock_balance_at(1,2,'2026-11-01') AS preserved,stock_balance_at(1,3,'2026-11-03') AS shortened;
'@
)
Write-Output "Backend $sha"
$previousEncoding = $OutputEncoding
try {
    $OutputEncoding = [Text.UTF8Encoding]::new($false)
    $scriptSql | docker run --rm --network none --pull never -i postgres:17.0 bash -euc ('
        install -o postgres -g postgres -d /tmp/stock-pg
        gosu postgres initdb -D /tmp/stock-pg --no-locale --encoding=UTF8 --auth=trust >/dev/null
        gosu postgres pg_ctl -D /tmp/stock-pg -o "-k /tmp -c listen_addresses=" -l /tmp/stock.log -w start >/dev/null
        psql -h /tmp -U postgres -X -v ON_ERROR_STOP=1
    '.Replace("`r",""))
    if ($LASTEXITCODE -ne 0) { throw 'Stock migration check failed' }
} finally {
    $OutputEncoding = $previousEncoding
}
