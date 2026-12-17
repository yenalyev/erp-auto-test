# alternative-batches-dev-20261027-attempt3

ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.

## TC-PROD-ALT-DAY-API-001 — PASS

`differentRecipesAndRepeatOnSameDay`


## TC-PROD-ALT-DAY-API-002 — PASS

`conflictingBulkIsAtomic`


## TC-PROD-ALT-DAY-UI-001 — PASS

`changingAlternativeChangesAutomaticBatch`

- [TC-PROD-ALT-DAY-UI-001 — recipe 0, group 0 available](alternative-batches-dev-20261027-attempt3-evidence/a3e52713-606a-4cf7-badf-f53460bf310d-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 — recipe 0, group 1 available](alternative-batches-dev-20261027-attempt3-evidence/7a9294fd-fc45-4244-98ca-eb52f839effe-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 — recipe 0, automatic batch 27.10.2026-6135-1](alternative-batches-dev-20261027-attempt3-evidence/3234a822-fea0-4f46-807c-8324eb38f028-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 — recipe 1, group 0 available](alternative-batches-dev-20261027-attempt3-evidence/93728514-1e8f-448a-8857-8a4e1e9406ac-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 — recipe 1, group 1 available](alternative-batches-dev-20261027-attempt3-evidence/f9294b55-174c-411e-a968-925e5402c0fe-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 — recipe 1, automatic batch 27.10.2026-6135-2](alternative-batches-dev-20261027-attempt3-evidence/a608238c-47af-4d80-a972-5f842b8439ae-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 - final state](alternative-batches-dev-20261027-attempt3-evidence/68a293a0-3bec-420e-850d-85220105e926-attachment.png)
- [TC-PROD-ALT-DAY-UI-001 — batch comparison](alternative-batches-dev-20261027-attempt3-evidence/7dd181f3-acf0-4f35-858d-b25197761304-attachment.txt)
- [TC-PROD-ALT-DAY-UI-001 — batch comparison](alternative-batches-dev-20261027-attempt3-evidence/12abde12-d1a5-4fe9-8d53-c3764ab71bba-attachment.txt)

## TC-PROD-ALT-DAY-UI-003 — FAIL

`eitherGroupChangesAutomaticBatch`

```text
[A new recipe must use a different automatic batch] 
Expecting
  ["27.10.2026-6135-3", "27.10.2026-6135-4"]
not to contain
  ["27.10.2026-6135-4"]
but found
  ["27.10.2026-6135-4"]

```

- [TC-PROD-ALT-DAY-UI-003 — recipe 0, group 0 available](alternative-batches-dev-20261027-attempt3-evidence/ba0b8efe-a351-49e6-b930-2ad81527516e-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 0, group 1 available](alternative-batches-dev-20261027-attempt3-evidence/4741bbdc-c47b-4b66-a66e-e2d6247956a9-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 0, automatic batch 27.10.2026-6135-3](alternative-batches-dev-20261027-attempt3-evidence/1200eb2b-2da3-459c-b8d8-60704860808f-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 1, group 0 available](alternative-batches-dev-20261027-attempt3-evidence/7f8342d4-5572-4476-ab7e-1cbb27b4f602-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 1, group 1 available](alternative-batches-dev-20261027-attempt3-evidence/14297662-1d02-4f0d-a3fb-0025e193ad78-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 1, automatic batch 27.10.2026-6135-4](alternative-batches-dev-20261027-attempt3-evidence/fa131400-d953-400d-a723-f38e942ce659-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 2, group 0 available](alternative-batches-dev-20261027-attempt3-evidence/6f0f885a-418f-479c-acfa-9ef02b65159c-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 2, group 1 available](alternative-batches-dev-20261027-attempt3-evidence/4939af5a-6bc2-4d89-8d00-90a47f11db32-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — recipe 2, automatic batch 27.10.2026-6135-4](alternative-batches-dev-20261027-attempt3-evidence/1e3e6af2-cba1-4ee1-b932-1c09c7fadbf5-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 - failure](alternative-batches-dev-20261027-attempt3-evidence/91212d09-77b6-40e3-8fea-0ac4cb127e48-attachment.png)
- [TC-PROD-ALT-DAY-UI-003 — batch comparison](alternative-batches-dev-20261027-attempt3-evidence/d535a1f4-cf3a-4502-aaaf-a591a4e52587-attachment.txt)
- [TC-PROD-ALT-DAY-UI-003 — batch comparison](alternative-batches-dev-20261027-attempt3-evidence/39971c82-0630-4a0c-a6b2-b5297c33b5db-attachment.txt)
- [TC-PROD-ALT-DAY-UI-003 — batch comparison](alternative-batches-dev-20261027-attempt3-evidence/c86773ec-a329-425b-8317-500c329c4072-attachment.txt)

## TC-PROD-ALT-DAY-API-003 — PASS

`foreignLocationIsForbidden`


## TC-PROD-ALT-DAY-UI-002 — FAIL

`secondProductionAllowsAnotherAlternative`

```text
[A new recipe must use a different automatic batch] 
Expecting
  ["27.10.2026-6135-5"]
not to contain
  ["27.10.2026-6135-5"]
but found
  ["27.10.2026-6135-5"]

```

- [TC-PROD-ALT-DAY-UI-002 — recipe 0, group 0 available](alternative-batches-dev-20261027-attempt3-evidence/1974cf71-e838-4b80-aa0b-bf9b316aa062-attachment.png)
- [TC-PROD-ALT-DAY-UI-002 — recipe 0, group 1 available](alternative-batches-dev-20261027-attempt3-evidence/46c780c8-bee8-493b-a02e-aaf99198636e-attachment.png)
- [TC-PROD-ALT-DAY-UI-002 — recipe 0, automatic batch 27.10.2026-6135-5](alternative-batches-dev-20261027-attempt3-evidence/5e473a32-5166-4540-8b8f-71a05796b75d-attachment.png)
- [TC-PROD-ALT-DAY-UI-002 — recipe 1, group 0 available](alternative-batches-dev-20261027-attempt3-evidence/4f225ad1-fcce-4612-91d3-e18c07d07158-attachment.png)
- [TC-PROD-ALT-DAY-UI-002 — recipe 1, group 1 available](alternative-batches-dev-20261027-attempt3-evidence/8b3026fc-0cf1-4eea-aeaf-d04fa1eace3e-attachment.png)
- [TC-PROD-ALT-DAY-UI-002 — recipe 1, automatic batch 27.10.2026-6135-5](alternative-batches-dev-20261027-attempt3-evidence/86191344-da76-46c6-a03e-53b808454302-attachment.png)
- [TC-PROD-ALT-DAY-UI-002 - failure](alternative-batches-dev-20261027-attempt3-evidence/85921eea-8ddf-4bd7-a278-ccaa937d0e5c-attachment.png)
- [TC-PROD-ALT-DAY-UI-002 — batch comparison](alternative-batches-dev-20261027-attempt3-evidence/b557e812-f663-4e77-acf2-f5a9614f6a9b-attachment.txt)
- [TC-PROD-ALT-DAY-UI-002 — batch comparison](alternative-batches-dev-20261027-attempt3-evidence/28ecc041-0b53-4f9e-818c-ffeb6d7584b5-attachment.txt)

## Підсумок

{'PASS': 4, 'FAIL': 2}

Configuration failures: 0.

- [Alternative batch cleanup](alternative-batches-dev-20261027-attempt3-evidence/90de45a0-093d-4f61-bb2d-27e9d98d960d-attachment.txt)
- [Alternative batch cleanup](alternative-batches-dev-20261027-attempt3-evidence/2fa9e99d-7b8b-45f1-9494-e75786f3f96a-attachment.txt)
## TCM import

```json
{
  "projectId": 1,
  "featureId": 118,
  "environment": "dev",
  "remoteRunId": "alternative-batches-dev-20261027-attempt3",
  "runName": "Виготовлення за день: альтернативні групи та автоматична партія",
  "suite": "production-alternative-batches",
  "buildName": "Maven / erp-auto-test",
  "results": [
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-001",
      "status": "PASS",
      "durationMs": 21023,
      "executedAt": "2026-10-27T15:41:28",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-002",
      "status": "PASS",
      "durationMs": 13831,
      "executedAt": "2026-10-27T15:41:13",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-001",
      "status": "PASS",
      "durationMs": 35230,
      "executedAt": "2026-10-27T15:42:48",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-003",
      "status": "FAIL",
      "durationMs": 43775,
      "executedAt": "2026-10-27T15:43:26",
      "errorMessage": "[A new recipe must use a different automatic batch] \r\nExpecting\r\n  [\"27.10.2026-6135-3\", \"27.10.2026-6135-4\"]\r\nnot to contain\r\n  [\"27.10.2026-6135-4\"]\r\nbut found\r\n  [\"27.10.2026-6135-4\"]\r\n"
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-003",
      "status": "PASS",
      "durationMs": 11529,
      "executedAt": "2026-10-27T15:41:52",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-002",
      "status": "FAIL",
      "durationMs": 27460,
      "executedAt": "2026-10-27T15:44:12",
      "errorMessage": "[A new recipe must use a different automatic batch] \r\nExpecting\r\n  [\"27.10.2026-6135-5\"]\r\nnot to contain\r\n  [\"27.10.2026-6135-5\"]\r\nbut found\r\n  [\"27.10.2026-6135-5\"]\r\n"
    }
  ]
}
```
