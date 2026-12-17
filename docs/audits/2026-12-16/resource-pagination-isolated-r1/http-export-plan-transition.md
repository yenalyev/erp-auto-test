# Actual HTTP export plans in a single Repeatable Read transaction

```json
{
  "exports": [
    {
      "backendPidVirtualTransaction": "353:10/123",
      "pages": 36,
      "customPages": 5,
      "genericPages": 31,
      "exportedRows": 17677,
      "planTypes": [
        "custom",
        "custom",
        "custom",
        "custom",
        "custom",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic"
      ],
      "plans": [
        {
          "planType": "custom",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 0.29,
            "Total Cost": 2798.24,
            "Plan Rows": 500,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 98907.82,
                "Plan Rows": 17675,
                "Plan Width": 173,
                "Actual Rows": 500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > '0'::bigint)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "custom",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 2798.24,
            "Total Cost": 5596.19,
            "Plan Rows": 500,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 98907.82,
                "Plan Rows": 17675,
                "Plan Width": 173,
                "Actual Rows": 1000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > '0'::bigint)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 1000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 1000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "custom",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 5596.19,
            "Total Cost": 8394.14,
            "Plan Rows": 500,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 98907.82,
                "Plan Rows": 17675,
                "Plan Width": 173,
                "Actual Rows": 1500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > '0'::bigint)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 1500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 1500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "custom",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 8394.14,
            "Total Cost": 11192.09,
            "Plan Rows": 500,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 98907.82,
                "Plan Rows": 17675,
                "Plan Width": 173,
                "Actual Rows": 2000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > '0'::bigint)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 2000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 2000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "custom",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 11192.09,
            "Total Cost": 13990.04,
            "Plan Rows": 500,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 98907.82,
                "Plan Rows": 17675,
                "Plan Width": 173,
                "Actual Rows": 2500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > '0'::bigint)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 2500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 2500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 3000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 3000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 3000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 3500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 3500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 3500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 4000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 4000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 4000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 4500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 4500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 4500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 5000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 5000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 5000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 5500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 5500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 5500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 6000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 6000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 6000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 6500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 6500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 6500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 7000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 7000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 7000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 7500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 7500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 7500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 8000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 8000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 8000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 8500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 8500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 8500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 9000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 9000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 9000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 9500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 9500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 9500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 10000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 10000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 10000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 10500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 10500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 10500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 11000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 11000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 11000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 11500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 11500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 11500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 12000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 12000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 12000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 12500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 12500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 12500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 13000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 13000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 13000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 13500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 13500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 13500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 14000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 14000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 14000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 14500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 14500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 14500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 15000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 15000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 15000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 15500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 15500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 15500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 16000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 16000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 16000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 16500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 16500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 16500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 177,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17677,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17677,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17677,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 177
        }
      ]
    },
    {
      "backendPidVirtualTransaction": "353:10/142",
      "pages": 36,
      "customPages": 0,
      "genericPages": 36,
      "exportedRows": 17677,
      "planTypes": [
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic"
      ],
      "plans": [
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 1000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 1000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 1000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 1500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 1500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 1500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 2000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 2000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 2000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 2500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 2500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 2500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 3000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 3000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 3000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 3500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 3500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 3500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 4000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 4000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 4000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 4500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 4500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 4500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 5000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 5000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 5000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 5500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 5500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 5500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 6000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 6000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 6000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 6500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 6500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 6500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 7000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 7000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 7000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 7500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 7500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 7500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 8000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 8000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 8000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 8500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 8500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 8500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 9000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 9000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 9000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 9500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 9500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 9500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 10000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 10000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 10000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 10500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 10500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 10500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 11000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 11000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 11000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 11500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 11500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 11500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 12000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 12000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 12000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 12500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 12500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 12500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 13000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 13000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 13000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 13500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 13500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 13500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 14000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 14000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 14000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 14500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 14500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 14500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 15000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 15000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 15000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 15500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 15500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 15500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 16000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 16000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 16000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 16500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 16500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 16500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 177,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17677,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17677,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17677,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 177
        }
      ]
    },
    {
      "backendPidVirtualTransaction": "353:10/219",
      "pages": 36,
      "customPages": 0,
      "genericPages": 36,
      "exportedRows": 17679,
      "planTypes": [
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic",
        "generic"
      ],
      "plans": [
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 1000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 1000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 1000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 1500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 1500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 1500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 2000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 2000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 2000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 2500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 2500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 2500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 3000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 3000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 3000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 3500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 3500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 3500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 4000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 4000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 4000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 4500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 4500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 4500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 5000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 5000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 5000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 5500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 5500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 5500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 6000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 6000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 6000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 6500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 6500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 6500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 7000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 7000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 7000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 7500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 7500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 7500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 8000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 8000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 8000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 8500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 8500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 8500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 9000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 9000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 9000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 9500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 9500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 9500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 10000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 10000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 10000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 10500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 10500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 10500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 11000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 11000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 11000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 11500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 11500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 11500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 12000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 12000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 12000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 12500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 12500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 12500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 13000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 13000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 13000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 13500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 13500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 13500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 14000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 14000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 14000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 14500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 14500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 14500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 15000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 15000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 15000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 15500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 15500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 15500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 16000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 16000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 16000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 16500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 16500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 16500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17000,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17000,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17000,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 500,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17500,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17500,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17500,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 500
        },
        {
          "planType": "generic",
          "query": "select r1_0.id,r1_0.is_active,r1_0.asset_category,r1_0.category_id,r1_0.created_at,r1_0.created_by,(SELECT CASE WHEN COUNT(i.resource_id) > 0 THEN true ELSE false END FROM resource_image i WHERE i.resource_id = r1_0.id),r1_0.name,r1_0.non_series,r1_0.notes,r1_0.resource_faita_alias,r1_0.responsible_unit,r1_0.tags,r1_0.unit_id,r1_0.updated_at,r1_0.updated_by from resource r1_0 where r1_0.id>$1 order by r1_0.id offset $2 rows fetch first $3 rows only",
          "plan": {
            "Node Type": "Limit",
            "Parallel Aware": false,
            "Async Capable": false,
            "Startup Cost": 3308.51,
            "Total Cost": 6616.73,
            "Plan Rows": 589,
            "Plan Width": 173,
            "Actual Rows": 179,
            "Actual Loops": 1,
            "Output": [
              "r1_0.id",
              "r1_0.is_active",
              "r1_0.asset_category",
              "r1_0.category_id",
              "r1_0.created_at",
              "r1_0.created_by",
              "((SubPlan 1))",
              "r1_0.name",
              "r1_0.non_series",
              "r1_0.notes",
              "r1_0.resource_faita_alias",
              "r1_0.responsible_unit",
              "r1_0.tags",
              "r1_0.unit_id",
              "r1_0.updated_at",
              "r1_0.updated_by"
            ],
            "Plans": [
              {
                "Node Type": "Index Scan",
                "Parent Relationship": "Outer",
                "Parallel Aware": false,
                "Async Capable": false,
                "Scan Direction": "Forward",
                "Index Name": "resource_pkey",
                "Relation Name": "resource",
                "Schema": "public",
                "Alias": "r1_0",
                "Startup Cost": 0.29,
                "Total Cost": 33093.74,
                "Plan Rows": 5892,
                "Plan Width": 173,
                "Actual Rows": 17679,
                "Actual Loops": 1,
                "Output": [
                  "r1_0.id",
                  "r1_0.is_active",
                  "r1_0.asset_category",
                  "r1_0.category_id",
                  "r1_0.created_at",
                  "r1_0.created_by",
                  "(SubPlan 1)",
                  "r1_0.name",
                  "r1_0.non_series",
                  "r1_0.notes",
                  "r1_0.resource_faita_alias",
                  "r1_0.responsible_unit",
                  "r1_0.tags",
                  "r1_0.unit_id",
                  "r1_0.updated_at",
                  "r1_0.updated_by"
                ],
                "Index Cond": "(r1_0.id > $1)",
                "Rows Removed by Index Recheck": 0,
                "Plans": [
                  {
                    "Node Type": "Aggregate",
                    "Strategy": "Plain",
                    "Partial Mode": "Simple",
                    "Parent Relationship": "SubPlan",
                    "Subplan Name": "SubPlan 1",
                    "Parallel Aware": false,
                    "Async Capable": false,
                    "Startup Cost": 5.53,
                    "Total Cost": 5.54,
                    "Plan Rows": 1,
                    "Plan Width": 1,
                    "Actual Rows": 1,
                    "Actual Loops": 17679,
                    "Output": [
                      "CASE WHEN (count(i.resource_id) > 0) THEN true ELSE false END"
                    ],
                    "Plans": [
                      {
                        "Node Type": "Seq Scan",
                        "Parent Relationship": "Outer",
                        "Parallel Aware": false,
                        "Async Capable": false,
                        "Relation Name": "resource_image",
                        "Schema": "public",
                        "Alias": "i",
                        "Startup Cost": 0.0,
                        "Total Cost": 5.53,
                        "Plan Rows": 1,
                        "Plan Width": 8,
                        "Actual Rows": 0,
                        "Actual Loops": 17679,
                        "Output": [
                          "i.resource_id",
                          "i.content_type",
                          "i.data"
                        ],
                        "Filter": "(i.resource_id = r1_0.id)",
                        "Rows Removed by Filter": 282
                      }
                    ]
                  }
                ]
              }
            ]
          },
          "actualRows": 179
        }
      ]
    }
  ],
  "sameTransactionCustomToGenericObserved": true,
  "transitionTransactions": [
    "353:10/123"
  ]
}
```
