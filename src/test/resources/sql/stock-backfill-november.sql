-- Reconstruct candidates from the ledger, including corrections already deleted by the repair.
-- A backdated operation contributes to the opening balance only on the following Kyiv day.
with cutoff as (
    select installed_on from flyway_schema_history where version = '238' and success
), owners as materialized (
    select s.id, case when s.kind = 'CREW' and p.kind = 'FLY_POINT' then p.id else s.id end as owner_id
    from storage s left join storage p on p.id = s.parent_id
), ledger as (
    select o.owner_id, h.resource_id, h.date_time, h.amount, h.operation,
           -- Reconstruct the historical V257 input with the sign mapping in force after V248.
           case when operation in ('ADDED', 'PRODUCED', 'ADDED_INV', 'ADDED_DEFECT') then amount
                when operation in ('REMOVED', 'USED', 'REMOVED_INV', 'REMOVED_DEFECT',
                                   'INCIDENT_WRITE_OFF_INV', 'LOW_VALUE_WRITE_OFF') then -amount
                else 0 end as backfill_delta
    from resource_operation_history h join owners o on o.id = h.storage_id cross join cutoff c
    where h.date_time >= timestamptz '2026-11-01 00:00 Europe/Kyiv'
       or (h.created_at >= timestamptz '2026-11-02 00:00 Europe/Kyiv' and h.created_at < c.installed_on)
), totals as (
    select owner_id, resource_id,
           sum(backfill_delta) filter (where date_time < timestamptz '2026-11-01 00:00 Europe/Kyiv') as backfill,
           -- Physical stock: a defect takes stock once. Writing it off changes only the defect register.
           coalesce(sum(case when operation in ('ADDED', 'PRODUCED', 'ADDED_INV') then amount
                             when operation in ('REMOVED', 'USED', 'REMOVED_INV', 'ADDED_DEFECT',
                                                'INCIDENT_WRITE_OFF_INV', 'LOW_VALUE_WRITE_OFF') then -amount
                             else 0 end)
                    filter (where date_time >= timestamptz '2026-11-01 00:00 Europe/Kyiv'), 0) as moved
    from ledger group by owner_id, resource_id
), snapshots as (
    -- Overlapping legacy intervals exist. Keep one candidate per key, but check XLSX multiplicity separately.
    select storage_id, resource_id, sum(amount) as amount
    from storage_item_a where date '2026-11-01' between from_date and to_date
    group by storage_id, resource_id
), recent as (
    select storage_id, resource_id, sum(delta) as delta
    from storage_item_a_correction cross join cutoff
    where posted_at >= installed_on and date '2026-11-01' between from_date and to_date
    group by storage_id, resource_id
)
select s.id, r.id, s.name, r.name, coalesce(i.amount, 0) as current_amount, t.moved,
       coalesce(a.amount, 0) + coalesce(k.delta, 0) as before_backfill, t.backfill
from totals t
join storage s on s.id = t.owner_id and s.relation = 'INTERNAL'
join resource r on r.id = t.resource_id
left join storage_item i on i.storage_id = s.id and i.resource_id = r.id
left join snapshots a on a.storage_id = s.id and a.resource_id = r.id
left join recent k on k.storage_id = s.id and k.resource_id = r.id
where t.backfill <> 0
order by s.id, r.id
