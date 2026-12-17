# Read-only dev diagnosis

```json
{
  "capturedAtUtc" : "2026-12-15T10:19:00.871376300Z",
  "environment" : "dev",
  "readOnly" : true,
  "migrations" : [ {
    "version" : "238",
    "description" : "storage item a correction",
    "installed_on" : "2026-12-01 08:54:38.906115",
    "success" : true
  }, {
    "version" : "254",
    "description" : "supplier invoice line document fields",
    "installed_on" : "2026-12-10 14:44:21.040334",
    "success" : true
  }, {
    "version" : "256",
    "description" : "storage item a shift back one day",
    "installed_on" : "2026-12-11 11:40:58.634272",
    "success" : true
  }, {
    "version" : "257",
    "description" : "backfill stock snapshot corrections",
    "installed_on" : "2026-12-11 11:40:59.119493",
    "success" : true
  } ],
  "deployedBalanceFunction" : [ {
    "definition" : "CREATE OR REPLACE FUNCTION public.stock_balance_at(p_storage bigint, p_resource bigint, p_day date)\n RETURNS numeric\n LANGUAGE sql\n STABLE\nAS $function$\nSELECT CASE WHEN s.amount IS NULL AND k.n = 0 THEN NULL ELSE COALESCE(s.amount, 0) + k.delta END\nFROM (SELECT (SELECT a.amount\n              FROM storage_item_a a\n              WHERE a.storage_id = p_storage\n                AND a.resource_id = p_resource\n                AND p_day BETWEEN a.from_date AND a.to_date\n              ORDER BY a.to_date DESC\n              LIMIT 1) AS amount) s,\n     (SELECT COUNT(*) AS n, COALESCE(SUM(c.delta), 0) AS delta\n      FROM storage_item_a_correction c\n      WHERE c.storage_id = p_storage\n        AND c.resource_id = p_resource\n        AND c.from_date IS NOT NULL\n        AND p_day BETWEEN c.from_date AND c.to_date) k\n$function$\n"
  } ],
  "ownedData" : [ {
    "pointId" : 16658,
    "resourceId" : 18093,
    "operations" : [ {
      "id" : 286098,
      "operation_id" : 32970,
      "operation" : "ADDED",
      "date_time" : "2026-12-13 00:00:00.0",
      "created_at" : "2026-12-15 12:04:23.109463",
      "amount" : 3.00000,
      "balance_after" : 13.00000
    }, {
      "id" : 286094,
      "operation_id" : 32968,
      "operation" : "ADDED",
      "date_time" : "2026-12-14 00:00:00.0",
      "created_at" : "2026-12-15 12:04:20.66992",
      "amount" : 10.00000,
      "balance_after" : 10.00000
    }, {
      "id" : 286100,
      "operation_id" : 32971,
      "operation" : "ADDED",
      "date_time" : "2026-12-15 00:00:00.0",
      "created_at" : "2026-12-15 12:04:23.20065",
      "amount" : 5.00000,
      "balance_after" : 18.00000
    }, {
      "id" : 286102,
      "operation_id" : 16658,
      "operation" : "REMOVED_INV",
      "date_time" : "2026-12-15 12:09:28.475723",
      "created_at" : "2026-12-15 12:09:28.477786",
      "amount" : 18.00000,
      "balance_after" : 0.00000
    } ],
    "corrections" : [ {
      "id" : 5833,
      "business_day" : "2026-12-14",
      "from_date" : "2026-12-15",
      "to_date" : "2026-12-15",
      "delta" : 10.00000,
      "occurred_at" : "2026-12-14 00:00:00.0",
      "posted_at" : "2026-12-15 12:04:20.637177"
    }, {
      "id" : 5837,
      "business_day" : "2026-12-13",
      "from_date" : "2026-12-14",
      "to_date" : "2026-12-15",
      "delta" : 3.00000,
      "occurred_at" : "2026-12-13 00:00:00.0",
      "posted_at" : "2026-12-15 12:04:23.082234"
    } ],
    "snapshots" : [ ],
    "pendingCorrections" : [ {
      "pending" : 0
    } ],
    "balanceBranches" : [ {
      "id" : 286098,
      "operation_id" : 32970,
      "operation" : "ADDED",
      "day" : "2026-12-13",
      "date_time" : "2026-12-13 00:00:00.0",
      "created_at" : "2026-12-15 12:04:23.109463",
      "amount" : 3.00000,
      "stored_balance_after" : 13.00000,
      "opening" : null,
      "day_delta" : 3.00000,
      "recalculated" : null,
      "first_two_api_branches" : 13.00000
    }, {
      "id" : 286094,
      "operation_id" : 32968,
      "operation" : "ADDED",
      "day" : "2026-12-14",
      "date_time" : "2026-12-14 00:00:00.0",
      "created_at" : "2026-12-15 12:04:20.66992",
      "amount" : 10.00000,
      "stored_balance_after" : 10.00000,
      "opening" : 3.00000,
      "day_delta" : 10.00000,
      "recalculated" : 13.00000,
      "first_two_api_branches" : 13.00000
    }, {
      "id" : 286100,
      "operation_id" : 32971,
      "operation" : "ADDED",
      "day" : "2026-12-15",
      "date_time" : "2026-12-15 00:00:00.0",
      "created_at" : "2026-12-15 12:04:23.20065",
      "amount" : 5.00000,
      "stored_balance_after" : 18.00000,
      "opening" : 13.00000,
      "day_delta" : 5.00000,
      "recalculated" : 18.00000,
      "first_two_api_branches" : 18.00000
    }, {
      "id" : 286102,
      "operation_id" : 16658,
      "operation" : "REMOVED_INV",
      "day" : "2026-12-15",
      "date_time" : "2026-12-15 12:09:28.475723",
      "created_at" : "2026-12-15 12:09:28.477786",
      "amount" : 18.00000,
      "stored_balance_after" : 0.00000,
      "opening" : 13.00000,
      "day_delta" : -13.00000,
      "recalculated" : 0.00000,
      "first_two_api_branches" : 0.00000
    } ],
    "dailyBalances" : [ {
      "day" : "2026-12-11",
      "balance_start" : null
    }, {
      "day" : "2026-12-12",
      "balance_start" : null
    }, {
      "day" : "2026-12-13",
      "balance_start" : null
    }, {
      "day" : "2026-12-14",
      "balance_start" : 3.00000
    }, {
      "day" : "2026-12-15",
      "balance_start" : 13.00000
    } ]
  } ],
  "delayedApiReadback" : [ {
    "resourceId" : 18093,
    "status" : 200,
    "pointId" : 16658,
    "body" : {
      "content" : [ {
        "date" : "2026-12-15",
        "resource" : {
          "id" : 18093,
          "name" : "fp-history-race-_1797329059932_T1"
        },
        "unit" : "шт",
        "totalIn" : 5.0,
        "totalOut" : 18.0,
        "balanceStart" : 13.0,
        "balanceEnd" : 0.0,
        "operations" : [ {
          "id" : 286102,
          "dateTime" : "2026-12-15T10:09:28.475723Z",
          "resource" : {
            "id" : 18093,
            "name" : "fp-history-race-_1797329059932_T1"
          },
          "unit" : "шт",
          "operation" : "REMOVED_INV",
          "operationSource" : "INVENTORY",
          "operationId" : 16658,
          "otherStorage" : null,
          "amount" : 18.0,
          "direction" : "OUT",
          "balanceAfter" : 0.0,
          "comment" : null
        }, {
          "id" : 286100,
          "dateTime" : "2026-12-14T22:00:00Z",
          "resource" : {
            "id" : 18093,
            "name" : "fp-history-race-_1797329059932_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32971,
          "otherStorage" : {
            "id" : 16660,
            "name" : "fp-history-supplier--loc_1797329059110_T1"
          },
          "amount" : 5.0,
          "direction" : "IN",
          "balanceAfter" : 18.0,
          "comment" : "erp-auto-test external receive"
        } ]
      }, {
        "date" : "2026-12-14",
        "resource" : {
          "id" : 18093,
          "name" : "fp-history-race-_1797329059932_T1"
        },
        "unit" : "шт",
        "totalIn" : 10.0,
        "totalOut" : 0,
        "balanceStart" : 3.0,
        "balanceEnd" : 13.0,
        "operations" : [ {
          "id" : 286094,
          "dateTime" : "2026-12-13T22:00:00Z",
          "resource" : {
            "id" : 18093,
            "name" : "fp-history-race-_1797329059932_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32968,
          "otherStorage" : {
            "id" : 16660,
            "name" : "fp-history-supplier--loc_1797329059110_T1"
          },
          "amount" : 10.0,
          "direction" : "IN",
          "balanceAfter" : 13.0,
          "comment" : "erp-auto-test external receive"
        } ]
      }, {
        "date" : "2026-12-13",
        "resource" : {
          "id" : 18093,
          "name" : "fp-history-race-_1797329059932_T1"
        },
        "unit" : "шт",
        "totalIn" : 3.0,
        "totalOut" : 0,
        "balanceStart" : null,
        "balanceEnd" : 3.0,
        "operations" : [ {
          "id" : 286098,
          "dateTime" : "2026-12-12T22:00:00Z",
          "resource" : {
            "id" : 18093,
            "name" : "fp-history-race-_1797329059932_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32970,
          "otherStorage" : {
            "id" : 16660,
            "name" : "fp-history-supplier--loc_1797329059110_T1"
          },
          "amount" : 3.0,
          "direction" : "IN",
          "balanceAfter" : 13.0,
          "comment" : "erp-auto-test external receive"
        } ]
      } ],
      "page" : {
        "size" : 100,
        "number" : 0,
        "totalElements" : 3,
        "totalPages" : 1
      }
    }
  } ]
}
```
