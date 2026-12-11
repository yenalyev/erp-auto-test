# alternative-batches-dev-20261027-ui-race-attempt1

ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.

## TC-PROD-ALT-DAY-UI-004 — FAIL

`twoOpenFormsSaveDifferentRecipesConcurrently`

```text
Timeout 15000ms exceeded
```

- [TC-PROD-ALT-DAY-UI-004 — form A, shared automatic batch 27.10.2026-6168-1](alternative-batches-dev-20261027-ui-race-attempt1-evidence/68ccd4b6-a8cd-4f04-8963-8d38ab6a7300-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — form B, shared automatic batch 27.10.2026-6168-1](alternative-batches-dev-20261027-ui-race-attempt1-evidence/470dfb1a-f4f1-4a40-b49e-e0b3fc8c22d6-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 - failure](alternative-batches-dev-20261027-ui-race-attempt1-evidence/b15ad137-c546-4b1b-a2a1-ba7e6723b77a-attachment.png)

## Підсумок

{'FAIL': 1}

Configuration failures: 1.

- cleanupFixture: [Fixture cleanup] 
Expecting empty but was: ["receive 26572: Delete relocation failed: 400 {"errors":[{"field":"items[0].amount","messages":["Недостатньо залишку ресурсу 'alt-day-13725444-r0-_1793110449548_T3' у отримувача для скасування переміщення"]}]}",
    "receive 26574: Delete relocation failed: 400 {"errors":[{"field":"items[0].amount","messages":["Недостатньо залишку ресурсу 'alt-day-13725444-r1-_1793110449830_T3' у отримувача для скасування переміщення"]}]}",
    "receive 26577: Delete relocation failed: 400 {"errors":[{"field":"items[0].amount","messages":["Недостатньо залишку ресурсу 'alt-day-13725444-r3-_1793110450446_T3' у отримувача для скасування переміщення"]}]}"]

- [Alternative batch cleanup](alternative-batches-dev-20261027-ui-race-attempt1-evidence/1dcab454-359c-45b2-8159-c13d33914525-attachment.txt)
## TCM import

```json
{
  "projectId": 1,
  "featureId": 118,
  "environment": "dev",
  "remoteRunId": "alternative-batches-dev-20261027-ui-race-attempt1",
  "runName": "Виготовлення за день: альтернативні групи та автоматична партія",
  "suite": "UI race preparation -Dtest",
  "buildName": "Maven / erp-auto-test",
  "results": [
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-004",
      "status": "FAIL",
      "durationMs": 29796,
      "executedAt": "2026-10-27T16:14:29",
      "errorMessage": "Timeout 15000ms exceeded"
    }
  ]
}
```
