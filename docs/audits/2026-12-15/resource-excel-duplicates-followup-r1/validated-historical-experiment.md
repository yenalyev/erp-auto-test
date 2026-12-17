# Validated historical SQL experiment

```json
{
  "source": "docs\\audits\\2026-12-14\\resource-excel-duplicates-root-cause-r1\\database-bound-predicate-probe.md",
  "historicalExperiment": true,
  "session": {
    "read_only": "on",
    "isolation": "repeatable read",
    "server_version": "17.5 (Debian 17.5-1.pgdg120+1)",
    "synchronize_seqscans": "on",
    "random_page_cost": "4",
    "plan_cache_mode": "auto"
  },
  "tableCounts": [
    {
      "rows": 17402,
      "unique_ids": 17402
    }
  ],
  "legacyCurrentDuplicatePositionsEqual": true,
  "legacyCurrentMissingEqual": true,
  "controls": [
    {
      "name": "current_prepared_default",
      "rows": 17402,
      "uniqueIds": 16931,
      "duplicateIds": 471,
      "missingIdsCount": 471
    },
    {
      "name": "legacy_prepared_default",
      "rows": 17402,
      "uniqueIds": 16931,
      "duplicateIds": 471,
      "missingIdsCount": 471
    },
    {
      "name": "current_prepared_ordered_id",
      "rows": 17402,
      "uniqueIds": 17402,
      "duplicateIds": 0,
      "missingIdsCount": 0
    },
    {
      "name": "current_prepare_threshold_zero",
      "rows": 17402,
      "uniqueIds": 17402,
      "duplicateIds": 0,
      "missingIdsCount": 0
    }
  ],
  "page8": [
    {
      "name": "S_1",
      "generic_plans": 0,
      "custom_plans": 5
    }
  ],
  "page9": [
    {
      "name": "S_1",
      "generic_plans": 1,
      "custom_plans": 5
    }
  ],
  "indexScanConfirmed": true,
  "verified": true
}
```
