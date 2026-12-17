# alternative-batches-dev-20261027-attempt2

ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.

## TC-PROD-ALT-DAY-UI-003 — FAIL

`eitherGroupChangesAutomaticBatch`

```text

Multiple Failures (3 failures)
-- failure 1 --
[First group changes the batch] 
Expecting actual:
  "27.10.2026-6123-2"
not to be equal to:
  "27.10.2026-6123-2"
at ProductionAlternativeBatchUiTest.lambda$eitherGroupChangesAutomaticBatch$0(ProductionAlternativeBatchUiTest.java:105)
-- failure 2 --
[Second group changes the batch] 
Expecting actual:
  "27.10.2026-6123-2"
not to be equal to:
  "27.10.2026-6123-2"
at ProductionAlternativeBatchUiTest.lambda$eitherGroupChangesAutomaticBatch$0(ProductionAlternativeBatchUiTest.java:106)
-- failure 3 --
[Returning first group changes the batch] 
Expecting actual:
  "27.10.2026-6123-2"
not to be equal to:
  "27.10.2026-6123-2"
at ProductionAlternativeBatchUiTest.lambda$eitherGroupChangesAutomaticBatch$0(ProductionAlternativeBatchUiTest.java:107)
```

- [TC-PROD-ALT-DAY-UI-003 — first group — selected alternative and batch number](alternative-batches-dev-20261027-attempt2-evidence/e2e55a46-86bc-450b-a99c-daa14e7600c4-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — first group — batch comparison](alternative-batches-dev-20261027-attempt2-evidence/167bfcd2-0f5d-4541-bb2e-a065bf36ed49-attachment.txt)
- [TC-PROD-ALT-DAY-UI-003 — second group — selected alternative and batch number](alternative-batches-dev-20261027-attempt2-evidence/fa3d80e2-f9d4-42fb-8018-b3deba055065-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — second group — batch comparison](alternative-batches-dev-20261027-attempt2-evidence/a6b977fd-05a3-45d0-bb14-3f189c5675d6-attachment.txt)
- [TC-PROD-ALT-DAY-UI-003 — back to A/B — selected alternative and batch number](alternative-batches-dev-20261027-attempt2-evidence/7c0614eb-f93b-46ec-bd0e-51288dcdf46b-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — back to A/B — batch comparison](alternative-batches-dev-20261027-attempt2-evidence/4fdf3277-96fd-4430-8fb6-9e29ef547e63-attachment.txt)
- [TC-PROD-ALT-DAY-UI-003 - failure](alternative-batches-dev-20261027-attempt2-evidence/59792a7e-7cfb-434d-9c86-c32c04293240-attachment.png)

## TC-PROD-ALT-DAY-API-002 — PASS

`conflictingBulkIsAtomic`


## TC-PROD-ALT-DAY-API-003 — PASS

`foreignLocationIsForbidden`


## TC-PROD-ALT-DAY-API-001 — PASS

`differentRecipesAndRepeatOnSameDay`


## TC-PROD-ALT-DAY-UI-001 — PASS

`changingAlternativeChangesAutomaticBatch`

- [TC-PROD-ALT-DAY-UI-001 — selected alternative and batch number](alternative-batches-dev-20261027-attempt2-evidence/aa027fe0-c8df-4d96-9f14-5d87ba430c9d-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 — batch comparison](alternative-batches-dev-20261027-attempt2-evidence/3c418805-2fae-4fe8-b59f-4edda1399d11-attachment.txt)
- [TC-PROD-ALT-DAY-UI-001 - final state](alternative-batches-dev-20261027-attempt2-evidence/1b2a202e-ac36-4f25-98fe-399ee74dbc87-attachment.png)

## TC-PROD-ALT-DAY-UI-002 — FAIL

`secondProductionAllowsAnotherAlternative`

```text
class java.util.LinkedHashMap cannot be cast to class java.util.List (java.util.LinkedHashMap and java.util.List are in module java.base of loader 'bootstrap')
```

- [TC-PROD-ALT-DAY-UI-002 - failure](alternative-batches-dev-20261027-attempt2-evidence/670caa94-659d-4ce5-baa1-04016e261323-attachment.png)

## Підсумок

{'FAIL': 2, 'PASS': 4}

Configuration failures: 0.

- [Alternative batch cleanup](alternative-batches-dev-20261027-attempt2-evidence/cfeaac7b-4b45-49f3-afbd-891266d237dc-attachment.txt)
- [Alternative batch cleanup](alternative-batches-dev-20261027-attempt2-evidence/012c4e4c-1c57-4a36-be6d-1d1a830a23c0-attachment.txt)
## TCM import

```json
{
  "projectId": 1,
  "featureId": 118,
  "environment": "dev",
  "remoteRunId": "alternative-batches-dev-20261027-attempt2",
  "runName": "Виготовлення за день: альтернативні групи та автоматична партія",
  "suite": "production-alternative-batches",
  "buildName": "Maven / erp-auto-test",
  "results": [
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-003",
      "status": "FAIL",
      "durationMs": 20540,
      "executedAt": "2026-10-27T15:35:04",
      "errorMessage": "\r\nMultiple Failures (3 failures)\r\n-- failure 1 --\r\n[First group changes the batch] \r\nExpecting actual:\r\n  \"27.10.2026-6123-2\"\r\nnot to be equal to:\r\n  \"27.10.2026-6123-2\"\r\nat ProductionAlternativeBatchUiTest.lambda$eitherGroupChangesAutomaticBatch$0(ProductionAlternativeBatchUiTest.java:105)\r\n-- failure 2 --\r\n[Second group changes the batch] \r\nExpecting actual:\r\n  \"27.10.2026-6123-2\"\r\nnot to be equal to:\r\n  \"27.10.2026-6123-2\"\r\nat ProductionAlternativeBatchUiTest.lambda$eitherGroupChangesAutomaticBatch$0(ProductionAlternativeBatchUiTest.java:106)\r\n-- failure 3 --\r\n[Returning first group changes the batch] \r\nExpecting actual:\r\n  \"27.10.2026-6123-2\"\r\nnot to be equal to:\r\n  \"27.10.2026-6123-2\"\r\nat ProductionAlternativeBatchUiTest.lambda$eitherGroupChangesAutomaticBatch$0(ProductionAlternativeBatchUiTest.java:107)"
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-002",
      "status": "PASS",
      "durationMs": 16113,
      "executedAt": "2026-10-27T15:33:03",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-003",
      "status": "PASS",
      "durationMs": 11212,
      "executedAt": "2026-10-27T15:33:48",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-001",
      "status": "PASS",
      "durationMs": 24374,
      "executedAt": "2026-10-27T15:33:21",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-001",
      "status": "PASS",
      "durationMs": 18820,
      "executedAt": "2026-10-27T15:34:44",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-002",
      "status": "FAIL",
      "durationMs": 8810,
      "executedAt": "2026-10-27T15:35:27",
      "errorMessage": "class java.util.LinkedHashMap cannot be cast to class java.util.List (java.util.LinkedHashMap and java.util.List are in module java.base of loader 'bootstrap')"
    }
  ]
}
```
