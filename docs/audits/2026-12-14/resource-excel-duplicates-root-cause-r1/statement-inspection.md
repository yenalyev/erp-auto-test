# Resource statement inspection

```json
{
  "startedAtUtc" : "2026-12-14T12:47:38.566652500Z",
  "environment" : "dev",
  "database" : "candyshop-db.dev.cukerochka.sbs:5432/cukerochka",
  "session" : [ {
    "read_only" : "on",
    "isolation" : "repeatable read",
    "server_version" : "17.5 (Debian 17.5-1.pgdg120+1)",
    "synchronize_seqscans" : "on",
    "random_page_cost" : "4",
    "plan_cache_mode" : "auto"
  } ],
  "primaryKey" : [ {
    "definition" : "PRIMARY KEY (id)"
  } ],
  "tableCounts" : [ {
    "rows" : 17402,
    "unique_ids" : 17402
  } ],
  "columns" : [ {
    "column_name" : "id",
    "data_type" : "bigint"
  }, {
    "column_name" : "created_at",
    "data_type" : "timestamp with time zone"
  }, {
    "column_name" : "created_by",
    "data_type" : "character varying"
  }, {
    "column_name" : "updated_at",
    "data_type" : "timestamp with time zone"
  }, {
    "column_name" : "updated_by",
    "data_type" : "character varying"
  }, {
    "column_name" : "is_active",
    "data_type" : "boolean"
  }, {
    "column_name" : "name",
    "data_type" : "character varying"
  }, {
    "column_name" : "category_id",
    "data_type" : "bigint"
  }, {
    "column_name" : "unit_id",
    "data_type" : "bigint"
  }, {
    "column_name" : "notes",
    "data_type" : "text"
  }, {
    "column_name" : "tags",
    "data_type" : "ARRAY"
  }, {
    "column_name" : "resource_faita_alias",
    "data_type" : "character varying"
  }, {
    "column_name" : "asset_category",
    "data_type" : "text"
  }, {
    "column_name" : "non_series",
    "data_type" : "boolean"
  }, {
    "column_name" : "responsible_unit",
    "data_type" : "text"
  } ],
  "migrations" : [ {
    "version" : "262",
    "description" : "supplier invoice line manual sum",
    "success" : true
  }, {
    "version" : "263",
    "description" : "add column responsible unit to resource",
    "success" : true
  } ],
  "statementStatisticsExtension" : [ {
    "extname" : "pg_stat_statements"
  } ],
  "resourceStatements" : [ {
    "calls" : 4749,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $6 THEN $7 ELSE $8 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 and r1_0.is_active=$2 and r1_0.non_series=$3 order by r1_0.name offset $4 rows fetch first $5 rows only"
  }, {
    "calls" : 4696,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $4 THEN $5 ELSE $6 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.name offset $2 rows fetch first $3 rows only"
  }, {
    "calls" : 3576,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $4 THEN $5 ELSE $6 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.name offset $2 rows fetch first $3 rows only"
  }, {
    "calls" : 3232,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $7 THEN $8 ELSE $9 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 and r1_0.is_active=$2 and r1_0.asset_category in ($3,$4) order by r1_0.name offset $5 rows fetch first $6 rows only"
  }, {
    "calls" : 2062,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $5 THEN $6 ELSE $7 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 and r1_0.is_active=$2 order by r1_0.name offset $3 rows fetch first $4 rows only"
  }, {
    "calls" : 1693,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $5 THEN $6 ELSE $7 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 and r1_0.is_active=$2 order by r1_0.name offset $3 rows fetch first $4 rows only"
  }, {
    "calls" : 1240,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $4 THEN $5 ELSE $6 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.name offset $2 rows fetch first $3 rows only"
  }, {
    "calls" : 977,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $4 THEN $5 ELSE $6 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.name offset $2 rows fetch first $3 rows only"
  }, {
    "calls" : 750,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $5 THEN $6 ELSE $7 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 and r1_0.is_active=$2 order by r1_0.name offset $3 rows fetch first $4 rows only"
  }, {
    "calls" : 731,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $4 THEN $5 ELSE $6 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.name offset $2 rows fetch first $3 rows only"
  }, {
    "calls" : 688,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $5 THEN $6 ELSE $7 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 and r1_0.is_active=$2 order by r1_0.name offset $3 rows fetch first $4 rows only"
  }, {
    "calls" : 541,
    "query" : "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > $5 THEN $6 ELSE $7 END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.notes,r1_0.resource_faita_alias,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 and r1_0.is_active=$2 order by r1_0.name offset $3 rows fetch first $4 rows only"
  } ]
}
```
