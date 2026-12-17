# Read-only dev diagnosis

```json
{
  "capturedAtUtc" : "2026-12-15T08:41:02.329675700Z",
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
  "ownedData" : [ {
    "pointId" : 16520,
    "resourceId" : 18052,
    "operations" : [ {
      "id" : 285900,
      "operation_id" : 32910,
      "operation" : "ADDED",
      "date_time" : "2026-12-13 00:00:00.0",
      "created_at" : "2026-12-15 10:36:56.788753",
      "amount" : 10.00000,
      "balance_after" : 10.00000
    }, {
      "id" : 285906,
      "operation_id" : 32913,
      "operation" : "ADDED",
      "date_time" : "2026-12-14 00:00:00.0",
      "created_at" : "2026-12-15 10:36:59.18404",
      "amount" : 5.00000,
      "balance_after" : 22.00000
    }, {
      "id" : 285902,
      "operation_id" : 32911,
      "operation" : "ADDED",
      "date_time" : "2026-12-15 00:00:00.0",
      "created_at" : "2026-12-15 10:36:57.411937",
      "amount" : 7.00000,
      "balance_after" : 17.00000
    }, {
      "id" : 285987,
      "operation_id" : 16520,
      "operation" : "REMOVED_INV",
      "date_time" : "2026-12-15 10:38:56.379773",
      "created_at" : "2026-12-15 10:38:56.384285",
      "amount" : 22.00000,
      "balance_after" : 0.00000
    } ],
    "corrections" : [ {
      "id" : 5670,
      "business_day" : "2026-12-13",
      "from_date" : "2026-12-14",
      "to_date" : "2026-12-15",
      "delta" : 10.00000,
      "occurred_at" : "2026-12-13 00:00:00.0",
      "posted_at" : "2026-12-15 10:36:56.757557"
    }, {
      "id" : 5676,
      "business_day" : "2026-12-14",
      "from_date" : "2026-12-15",
      "to_date" : "2026-12-15",
      "delta" : 5.00000,
      "occurred_at" : "2026-12-14 00:00:00.0",
      "posted_at" : "2026-12-15 10:36:59.152774"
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
      "balance_start" : 10.00000
    }, {
      "day" : "2026-12-15",
      "balance_start" : 15.00000
    } ]
  }, {
    "pointId" : 16520,
    "resourceId" : 18055,
    "operations" : [ {
      "id" : 285919,
      "operation_id" : 32920,
      "operation" : "ADDED",
      "date_time" : "2026-12-12 00:00:00.0",
      "created_at" : "2026-12-15 10:37:14.796382",
      "amount" : 15.00000,
      "balance_after" : 15.00000
    }, {
      "id" : 285921,
      "operation_id" : 32921,
      "operation" : "ADDED",
      "date_time" : "2026-12-13 00:00:00.0",
      "created_at" : "2026-12-15 10:37:15.250127",
      "amount" : 20.00000,
      "balance_after" : 35.00000
    }, {
      "id" : 285922,
      "operation_id" : 32922,
      "operation" : "REMOVED",
      "date_time" : "2026-12-13 00:00:00.0",
      "created_at" : "2026-12-15 10:37:15.685736",
      "amount" : 7.00000,
      "balance_after" : 28.00000
    }, {
      "id" : 285924,
      "operation_id" : 32923,
      "operation" : "REMOVED",
      "date_time" : "2026-12-14 00:00:00.0",
      "created_at" : "2026-12-15 10:37:16.490404",
      "amount" : 3.00000,
      "balance_after" : 25.00000
    }, {
      "id" : 285983,
      "operation_id" : 16520,
      "operation" : "REMOVED_INV",
      "date_time" : "2026-12-15 10:38:56.33963",
      "created_at" : "2026-12-15 10:38:56.383962",
      "amount" : 25.00000,
      "balance_after" : 0.00000
    } ],
    "corrections" : [ {
      "id" : 5689,
      "business_day" : "2026-12-12",
      "from_date" : "2026-12-13",
      "to_date" : "2026-12-15",
      "delta" : 15.00000,
      "occurred_at" : "2026-12-12 00:00:00.0",
      "posted_at" : "2026-12-15 10:37:14.770694"
    }, {
      "id" : 5691,
      "business_day" : "2026-12-13",
      "from_date" : "2026-12-14",
      "to_date" : "2026-12-15",
      "delta" : 20.00000,
      "occurred_at" : "2026-12-13 00:00:00.0",
      "posted_at" : "2026-12-15 10:37:15.228413"
    }, {
      "id" : 5692,
      "business_day" : "2026-12-13",
      "from_date" : "2026-12-14",
      "to_date" : "2026-12-15",
      "delta" : -7.00000,
      "occurred_at" : "2026-12-13 00:00:00.0",
      "posted_at" : "2026-12-15 10:37:15.671865"
    }, {
      "id" : 5694,
      "business_day" : "2026-12-14",
      "from_date" : "2026-12-15",
      "to_date" : "2026-12-15",
      "delta" : -3.00000,
      "occurred_at" : "2026-12-14 00:00:00.0",
      "posted_at" : "2026-12-15 10:37:16.477746"
    } ],
    "dailyBalances" : [ {
      "day" : "2026-12-11",
      "balance_start" : null
    }, {
      "day" : "2026-12-12",
      "balance_start" : null
    }, {
      "day" : "2026-12-13",
      "balance_start" : 15.00000
    }, {
      "day" : "2026-12-14",
      "balance_start" : 28.00000
    }, {
      "day" : "2026-12-15",
      "balance_start" : 25.00000
    } ]
  } ],
  "delayedApiReadback" : [ {
    "pointId" : 16520,
    "body" : {
      "content" : [ {
        "date" : "2026-12-15",
        "resource" : {
          "id" : 18052,
          "name" : "fp-history-backdate-_1797323815649_T1"
        },
        "unit" : "шт",
        "totalIn" : 7.0,
        "totalOut" : 22.0,
        "balanceStart" : 15.0,
        "balanceEnd" : 0.0,
        "operations" : [ {
          "id" : 285987,
          "dateTime" : "2026-12-15T08:38:56.379773Z",
          "resource" : {
            "id" : 18052,
            "name" : "fp-history-backdate-_1797323815649_T1"
          },
          "unit" : "шт",
          "operation" : "REMOVED_INV",
          "operationSource" : "INVENTORY",
          "operationId" : 16520,
          "otherStorage" : null,
          "amount" : 22.0,
          "direction" : "OUT",
          "balanceAfter" : 0.0,
          "comment" : null
        }, {
          "id" : 285902,
          "dateTime" : "2026-12-14T22:00:00Z",
          "resource" : {
            "id" : 18052,
            "name" : "fp-history-backdate-_1797323815649_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32911,
          "otherStorage" : {
            "id" : 16522,
            "name" : "fp-history-supplier--loc_1797323804645_T1"
          },
          "amount" : 7.0,
          "direction" : "IN",
          "balanceAfter" : 22.0,
          "comment" : "erp-auto-test external receive"
        } ]
      }, {
        "date" : "2026-12-14",
        "resource" : {
          "id" : 18052,
          "name" : "fp-history-backdate-_1797323815649_T1"
        },
        "unit" : "шт",
        "totalIn" : 5.0,
        "totalOut" : 0,
        "balanceStart" : 10.0,
        "balanceEnd" : 15.0,
        "operations" : [ {
          "id" : 285906,
          "dateTime" : "2026-12-13T22:00:00Z",
          "resource" : {
            "id" : 18052,
            "name" : "fp-history-backdate-_1797323815649_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32913,
          "otherStorage" : {
            "id" : 16522,
            "name" : "fp-history-supplier--loc_1797323804645_T1"
          },
          "amount" : 5.0,
          "direction" : "IN",
          "balanceAfter" : 15.0,
          "comment" : "erp-auto-test external receive"
        } ]
      }, {
        "date" : "2026-12-13",
        "resource" : {
          "id" : 18052,
          "name" : "fp-history-backdate-_1797323815649_T1"
        },
        "unit" : "шт",
        "totalIn" : 10.0,
        "totalOut" : 0,
        "balanceStart" : null,
        "balanceEnd" : 10.0,
        "operations" : [ {
          "id" : 285900,
          "dateTime" : "2026-12-12T22:00:00Z",
          "resource" : {
            "id" : 18052,
            "name" : "fp-history-backdate-_1797323815649_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32910,
          "otherStorage" : {
            "id" : 16522,
            "name" : "fp-history-supplier--loc_1797323804645_T1"
          },
          "amount" : 10.0,
          "direction" : "IN",
          "balanceAfter" : 10.0,
          "comment" : "erp-auto-test external receive"
        } ]
      } ],
      "page" : {
        "size" : 100,
        "number" : 0,
        "totalElements" : 3,
        "totalPages" : 1
      }
    },
    "resourceId" : 18052,
    "status" : 200
  }, {
    "pointId" : 16520,
    "body" : {
      "content" : [ {
        "date" : "2026-12-15",
        "resource" : {
          "id" : 18055,
          "name" : "fp-history-daily-balance-_1797323833140_T1"
        },
        "unit" : "шт",
        "totalIn" : 0,
        "totalOut" : 25.0,
        "balanceStart" : 25.0,
        "balanceEnd" : 0.0,
        "operations" : [ {
          "id" : 285983,
          "dateTime" : "2026-12-15T08:38:56.339630Z",
          "resource" : {
            "id" : 18055,
            "name" : "fp-history-daily-balance-_1797323833140_T1"
          },
          "unit" : "шт",
          "operation" : "REMOVED_INV",
          "operationSource" : "INVENTORY",
          "operationId" : 16520,
          "otherStorage" : null,
          "amount" : 25.0,
          "direction" : "OUT",
          "balanceAfter" : 0.0,
          "comment" : null
        } ]
      }, {
        "date" : "2026-12-14",
        "resource" : {
          "id" : 18055,
          "name" : "fp-history-daily-balance-_1797323833140_T1"
        },
        "unit" : "шт",
        "totalIn" : 0,
        "totalOut" : 3.0,
        "balanceStart" : 28.0,
        "balanceEnd" : 25.0,
        "operations" : [ {
          "id" : 285924,
          "dateTime" : "2026-12-13T22:00:00Z",
          "resource" : {
            "id" : 18055,
            "name" : "fp-history-daily-balance-_1797323833140_T1"
          },
          "unit" : "шт",
          "operation" : "REMOVED",
          "operationSource" : "RELOCATION",
          "operationId" : 32923,
          "otherStorage" : {
            "id" : 16521,
            "name" : "fp-history-control--loc_1797323803859_T1"
          },
          "amount" : 3.0,
          "direction" : "OUT",
          "balanceAfter" : 25.0,
          "comment" : "fp-daily-18055"
        } ]
      }, {
        "date" : "2026-12-13",
        "resource" : {
          "id" : 18055,
          "name" : "fp-history-daily-balance-_1797323833140_T1"
        },
        "unit" : "шт",
        "totalIn" : 20.0,
        "totalOut" : 7.0,
        "balanceStart" : 15.0,
        "balanceEnd" : 28.0,
        "operations" : [ {
          "id" : 285922,
          "dateTime" : "2026-12-12T22:00:00Z",
          "resource" : {
            "id" : 18055,
            "name" : "fp-history-daily-balance-_1797323833140_T1"
          },
          "unit" : "шт",
          "operation" : "REMOVED",
          "operationSource" : "RELOCATION",
          "operationId" : 32922,
          "otherStorage" : {
            "id" : 16521,
            "name" : "fp-history-control--loc_1797323803859_T1"
          },
          "amount" : 7.0,
          "direction" : "OUT",
          "balanceAfter" : 28.0,
          "comment" : "fp-daily-18055"
        }, {
          "id" : 285921,
          "dateTime" : "2026-12-12T22:00:00Z",
          "resource" : {
            "id" : 18055,
            "name" : "fp-history-daily-balance-_1797323833140_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32921,
          "otherStorage" : {
            "id" : 16522,
            "name" : "fp-history-supplier--loc_1797323804645_T1"
          },
          "amount" : 20.0,
          "direction" : "IN",
          "balanceAfter" : 35.0,
          "comment" : "erp-auto-test external receive"
        } ]
      }, {
        "date" : "2026-12-12",
        "resource" : {
          "id" : 18055,
          "name" : "fp-history-daily-balance-_1797323833140_T1"
        },
        "unit" : "шт",
        "totalIn" : 15.0,
        "totalOut" : 0,
        "balanceStart" : null,
        "balanceEnd" : 15.0,
        "operations" : [ {
          "id" : 285919,
          "dateTime" : "2026-12-11T22:00:00Z",
          "resource" : {
            "id" : 18055,
            "name" : "fp-history-daily-balance-_1797323833140_T1"
          },
          "unit" : "шт",
          "operation" : "ADDED",
          "operationSource" : "RELOCATION",
          "operationId" : 32920,
          "otherStorage" : {
            "id" : 16522,
            "name" : "fp-history-supplier--loc_1797323804645_T1"
          },
          "amount" : 15.0,
          "direction" : "IN",
          "balanceAfter" : 15.0,
          "comment" : "erp-auto-test external receive"
        } ]
      } ],
      "page" : {
        "size" : 100,
        "number" : 0,
        "totalElements" : 4,
        "totalPages" : 1
      }
    },
    "resourceId" : 18055,
    "status" : 200
  } ]
}
```
