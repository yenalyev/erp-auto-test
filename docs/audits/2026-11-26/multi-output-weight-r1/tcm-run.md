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
      "runId": 390,
      "matched": 25,
      "created": 25,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "results": [
      {
        "testCaseId": "TC-TM-MO-API-009",
        "status": "PASS",
        "durationMs": 14307,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-005",
        "status": "PASS",
        "durationMs": 17355,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-010",
        "status": "PASS",
        "durationMs": 5891,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-008",
        "status": "PASS",
        "durationMs": 20067,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-007",
        "status": "PASS",
        "durationMs": 12829,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-006",
        "status": "PASS",
        "durationMs": 16375,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-004",
        "status": "PASS",
        "durationMs": 7949,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-003",
        "status": "PASS",
        "durationMs": 11188,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-014",
        "status": "PASS",
        "durationMs": 20825,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-001",
        "status": "PASS",
        "durationMs": 2327,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-011",
        "status": "PASS",
        "durationMs": 10574,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-002",
        "status": "PASS",
        "durationMs": 2738,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-016",
        "status": "FAIL",
        "durationMs": 3985,
        "errorMessage": "Multiple Failures (9 failures)\n-- failure 1 --\n[Output 2, amount=2, per-item grams] \nexpected: 1010L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 2 --\n[Output 3, amount=3, per-item grams] \nexpected: 1515L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 3 --\n[Output 4, amount=4, per-item grams] \nexpected: 2020L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 4 --\n[Output 5, amount=5, per-item grams] \nexpected: 2525L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 5 --\n[Output 6, amount=6, per-item grams] \nexpected: 3030L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 6 --\n[Output 7, amount=7, per-item grams] \nexpected: 3535L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 7 --\n[Output 8, amount=8, per-item grams] \nexpected: 4040L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 8 --\n[Output 9, amount=9, per-item grams] \nexpected: 4545L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 9 --\n[Output 10, amount=10, per-item grams] \nexpected: 5050L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)"
      },
      {
        "testCaseId": "TC-TM-MO-API-015",
        "status": "FAIL",
        "durationMs": 3444,
        "errorMessage": "[Create map: {\"errors\":[{\"field\":\"input\",\"messages\":[\"Сума ваг вхідних ресурсів (38,555) більша за максимальну вагу виходу (5,517.5)\"]}]}] \nexpected: 200\n but was: 400"
      },
      {
        "testCaseId": "TC-TM-MO-API-012",
        "status": "PASS",
        "durationMs": 6314,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-013",
        "status": "PASS",
        "durationMs": 10596,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-002",
        "status": "PASS",
        "durationMs": 9019,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-005",
        "status": "PASS",
        "durationMs": 7705,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-008",
        "status": "PASS",
        "durationMs": 48821,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-001",
        "status": "PASS",
        "durationMs": 19502,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-004",
        "status": "FAIL",
        "durationMs": 20967,
        "errorMessage": "Remote host terminated the handshake"
      },
      {
        "testCaseId": "TC-TM-MO-UI-007",
        "status": "PASS",
        "durationMs": 7080,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-006",
        "status": "PASS",
        "durationMs": 9445,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-003",
        "status": "PASS",
        "durationMs": 14209,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-009",
        "status": "FAIL",
        "durationMs": 17250,
        "errorMessage": "Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"technological-map-output-weight-error\\\"]\")\n    8 × locator resolved to 1 element\n      - unexpected value \"1\""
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
      "runId": 488,
      "matched": 25,
      "created": 25,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "results": [
      {
        "testCaseId": "TC-TM-MO-API-009",
        "status": "PASS",
        "durationMs": 14307,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-005",
        "status": "PASS",
        "durationMs": 17355,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-010",
        "status": "PASS",
        "durationMs": 5891,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-008",
        "status": "PASS",
        "durationMs": 20067,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-007",
        "status": "PASS",
        "durationMs": 12829,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-006",
        "status": "PASS",
        "durationMs": 16375,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-004",
        "status": "PASS",
        "durationMs": 7949,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-003",
        "status": "PASS",
        "durationMs": 11188,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-014",
        "status": "PASS",
        "durationMs": 20825,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-001",
        "status": "PASS",
        "durationMs": 2327,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-011",
        "status": "PASS",
        "durationMs": 10574,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-002",
        "status": "PASS",
        "durationMs": 2738,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-016",
        "status": "FAIL",
        "durationMs": 3985,
        "errorMessage": "Multiple Failures (9 failures)\n-- failure 1 --\n[Output 2, amount=2, per-item grams] \nexpected: 1010L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 2 --\n[Output 3, amount=3, per-item grams] \nexpected: 1515L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 3 --\n[Output 4, amount=4, per-item grams] \nexpected: 2020L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 4 --\n[Output 5, amount=5, per-item grams] \nexpected: 2525L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 5 --\n[Output 6, amount=6, per-item grams] \nexpected: 3030L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 6 --\n[Output 7, amount=7, per-item grams] \nexpected: 3535L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 7 --\n[Output 8, amount=8, per-item grams] \nexpected: 4040L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 8 --\n[Output 9, amount=9, per-item grams] \nexpected: 4545L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)\n-- failure 9 --\n[Output 10, amount=10, per-item grams] \nexpected: 5050L\n but was: 505L\nat TechMapMultiOutputApiTest.tenOutputUnitWeightsAreNotDividedByQuantities(TechMapMultiOutputApiTest.java:222)"
      },
      {
        "testCaseId": "TC-TM-MO-API-015",
        "status": "FAIL",
        "durationMs": 3444,
        "errorMessage": "[Create map: {\"errors\":[{\"field\":\"input\",\"messages\":[\"Сума ваг вхідних ресурсів (38,555) більша за максимальну вагу виходу (5,517.5)\"]}]}] \nexpected: 200\n but was: 400"
      },
      {
        "testCaseId": "TC-TM-MO-API-012",
        "status": "PASS",
        "durationMs": 6314,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-API-013",
        "status": "PASS",
        "durationMs": 10596,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-002",
        "status": "PASS",
        "durationMs": 9019,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-005",
        "status": "PASS",
        "durationMs": 7705,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-008",
        "status": "PASS",
        "durationMs": 48821,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-001",
        "status": "PASS",
        "durationMs": 19502,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-004",
        "status": "FAIL",
        "durationMs": 20967,
        "errorMessage": "Remote host terminated the handshake"
      },
      {
        "testCaseId": "TC-TM-MO-UI-007",
        "status": "PASS",
        "durationMs": 7080,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-006",
        "status": "PASS",
        "durationMs": 9445,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-003",
        "status": "PASS",
        "durationMs": 14209,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TM-MO-UI-009",
        "status": "FAIL",
        "durationMs": 17250,
        "errorMessage": "Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"technological-map-output-weight-error\\\"]\")\n    8 × locator resolved to 1 element\n      - unexpected value \"1\""
      }
    ],
    "verified": true
  }
}
```
