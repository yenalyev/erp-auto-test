-- REQ-ORD: scope for order gathering / availability (staging/dev).
-- Supply the generated gathering location with psql -v storage_id=<generated-id>.
-- No environment-specific location is used by default.
\if :{?storage_id}
\else
\echo 'Required psql variable: storage_id (generated test gathering location)'
\quit 1
\endif
-- Unique global row: (name, username IS NULL).

UPDATE app_config
SET value = jsonb_build_array(jsonb_build_object('name', 'storageId', 'values', jsonb_build_array(:'storage_id')))
WHERE name = 'order_availability_root_storage'
  AND username IS NULL;

INSERT INTO app_config (name, value, username)
SELECT 'order_availability_root_storage',
       jsonb_build_array(jsonb_build_object('name', 'storageId', 'values', jsonb_build_array(:'storage_id'))),
       NULL
WHERE NOT EXISTS (
    SELECT 1
    FROM app_config
    WHERE name = 'order_availability_root_storage'
      AND username IS NULL
);

-- CPMA-711: gathering candidates require is_order_hub = true
UPDATE storage
SET is_order_hub = true
WHERE id = :'storage_id'::bigint
  AND is_order_hub = false;

SELECT name, value
FROM app_config
WHERE name = 'order_availability_root_storage'
  AND username IS NULL;

SELECT id, name, is_order_hub
FROM storage
WHERE id = :'storage_id'::bigint;
