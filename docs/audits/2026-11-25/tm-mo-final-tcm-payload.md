# CPMA-568 | Фінальний прогін dev для TCM

Підготовано для production TCM та stage TCM. Payload містить ідентифікатори дев’яти кейсів, статуси й тривалість. Перед імпортом потрібно додати два нові критерії та кейси у відповідній вимозі. [Джерело TestNG](../../../target/tm-mo-final/surefire/testng-results.xml) · [Локальний контракт](../../REQ-MFG-MULTI-OUTPUT.md).

```json
{
  "remoteRunId": "tm-mo-20261125-final",
  "runName": "CPMA-568: two equal outputs",
  "environment": "dev",
  "suite": "tech-map-multi-output",
  "destinations": [
    {
      "url": "http://tcm.local",
      "projectId": 1,
      "featureId": 202
    },
    {
      "url": "http://localhost:18100",
      "projectId": 1,
      "featureId": 200
    }
  ],
  "results": [
    {
      "testCaseId": "TC-TM-MO-API-005",
      "status": "PASS",
      "durationMs": 14322
    },
    {
      "testCaseId": "TC-TM-MO-API-008",
      "status": "PASS",
      "durationMs": 20988
    },
    {
      "testCaseId": "TC-TM-MO-API-007",
      "status": "PASS",
      "durationMs": 12779
    },
    {
      "testCaseId": "TC-TM-MO-API-006",
      "status": "PASS",
      "durationMs": 18489
    },
    {
      "testCaseId": "TC-TM-MO-API-004",
      "status": "PASS",
      "durationMs": 8008
    },
    {
      "testCaseId": "TC-TM-MO-API-003",
      "status": "PASS",
      "durationMs": 12596
    },
    {
      "testCaseId": "TC-TM-MO-API-001",
      "status": "PASS",
      "durationMs": 2886
    },
    {
      "testCaseId": "TC-TM-MO-API-002",
      "status": "PASS",
      "durationMs": 3663
    },
    {
      "testCaseId": "TC-TM-MO-UI-001",
      "status": "PASS",
      "durationMs": 33957
    }
  ]
}
```
