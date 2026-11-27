ALTER TABLE inventory
    ADD COLUMN completed_by text null;
ALTER TABLE inventory
    ADD COLUMN completed_comment text null;


with by_storage_and_date
         AS (select distinct storage_id,
                             cast(created_at as date) as date_when,
                             created_by               as who,
                             comment
             from resource_operation_history
             where operation_source = 'INVENTORY'
               and comment is not null),
     inventory_with_comments
         AS (select i.id, a.who, a.comment
             from by_storage_and_date a
                      join inventory i
                           on a.date_when = CAST(i.closed_at as date)
                               and a.storage_id = i.storage_id)
update inventory
set completed_by      = (select inventory_with_comments.who
                         from inventory_with_comments
                         where inventory_with_comments.id = inventory.id
                         limit 1),
    completed_comment = (select inventory_with_comments.comment
                         from inventory_with_comments
                         where inventory_with_comments.id = inventory.id
                         limit 1)
where inventory.id in (select inventory_with_comments.id from inventory_with_comments);
