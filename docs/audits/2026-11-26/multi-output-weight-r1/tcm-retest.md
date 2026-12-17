# TCM: різна вага багатьох виходів

## production

http://tcm.local

```json
{
  "featureDbId": 202,
  "weightFeatureDbId": 194,
  "cases": [
    "TC-TM-MO-API-012",
    "TC-TM-MO-API-013",
    "TC-TM-MO-API-014",
    "TC-TM-MO-API-015",
    "TC-TM-MO-API-016",
    "TC-TM-MO-UI-008",
    "TC-TM-MO-UI-009"
  ],
  "verified": true,
  "run": {
    "imported": {
      "runId": 391,
      "matched": 1,
      "created": 1,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "results": [
      {
        "testCaseId": "TC-TM-MO-UI-004",
        "status": "PASS",
        "durationMs": 31316,
        "errorMessage": null
      }
    ],
    "verified": true
  }
}
```

## stage

http://localhost:18100

```json
{
  "featureDbId": 200,
  "weightFeatureDbId": 192,
  "cases": [
    "TC-TM-MO-API-012",
    "TC-TM-MO-API-013",
    "TC-TM-MO-API-014",
    "TC-TM-MO-API-015",
    "TC-TM-MO-API-016",
    "TC-TM-MO-UI-008",
    "TC-TM-MO-UI-009"
  ],
  "verified": true,
  "run": {
    "imported": {
      "runId": 489,
      "matched": 1,
      "created": 1,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "results": [
      {
        "testCaseId": "TC-TM-MO-UI-004",
        "status": "PASS",
        "durationMs": 31316,
        "errorMessage": null
      }
    ],
    "verified": true
  }
}
```
