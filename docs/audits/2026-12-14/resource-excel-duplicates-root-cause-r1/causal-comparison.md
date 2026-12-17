# Causal comparison assertions

```json
{
  "databaseRows": 17402,
  "databaseUniqueIds": 17402,
  "variants": [
    {
      "name": "current_prepared_default",
      "rows": 17402,
      "uniqueIds": 16931,
      "duplicateIds": 471,
      "missingIdsCount": 471,
      "prepareThreshold": 5
    },
    {
      "name": "legacy_prepared_default",
      "rows": 17402,
      "uniqueIds": 16931,
      "duplicateIds": 471,
      "missingIdsCount": 471,
      "prepareThreshold": 5
    },
    {
      "name": "current_prepared_ordered_id",
      "rows": 17402,
      "uniqueIds": 17402,
      "duplicateIds": 0,
      "missingIdsCount": 0,
      "prepareThreshold": 5
    },
    {
      "name": "current_prepare_threshold_zero",
      "rows": 17402,
      "uniqueIds": 17402,
      "duplicateIds": 0,
      "missingIdsCount": 0,
      "prepareThreshold": 0
    }
  ],
  "legacyAndCurrentDuplicatePositionsEqual": true,
  "legacyAndCurrentMissingIdsEqual": true,
  "savedWorkbookDuplicatePositionsEqual": true,
  "savedWorkbookCompletePagesCompared": 34,
  "savedWorkbookAllComparedPageSequencesEqual": true,
  "duplicate6346": [
    3822,
    5760
  ],
  "missingIdExamples": [
    405,
    810,
    873,
    1172,
    1981,
    2047,
    2091,
    2235,
    2471,
    2494,
    2717,
    2783,
    2792,
    2873,
    2898,
    3134,
    3178,
    3179,
    3298,
    3442
  ],
  "readOnly": "on",
  "isolation": "repeatable read"
}
```
