# alternative-batches-dev-20261027-retry-after-400

ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.

## TC-PROD-ALT-DAY-UI-004 — PASS

`twoOpenFormsSaveDifferentRecipesConcurrently`

- [TC-PROD-ALT-DAY-UI-004 — form A, shared automatic batch 27.10.2026-6193-1](alternative-batches-dev-20261027-retry-after-400-evidence/e7d97eb1-f08a-44ed-89b3-f88b1f584c1d-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — form B, shared automatic batch 27.10.2026-6193-1](alternative-batches-dev-20261027-retry-after-400-evidence/015b7c6c-bc48-4652-a416-1f17c98fe5d5-attachment.png)
- [Concurrent UI production requests and overlap](alternative-batches-dev-20261027-retry-after-400-evidence/98f01147-5efc-4d2a-a09e-8e8855c8544a-attachment.txt)
- [TC-PROD-ALT-DAY-UI-004 — first tab after concurrent Save](alternative-batches-dev-20261027-retry-after-400-evidence/b7ca04ca-3a57-4736-a52b-0c24d6ac981e-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — second tab after concurrent Save](alternative-batches-dev-20261027-retry-after-400-evidence/633be399-e9a6-469b-9abc-b2faaa6668a0-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — winner in production journal](alternative-batches-dev-20261027-retry-after-400-evidence/8f8ffd9f-5bdc-4dac-a3ba-d0613a9782b8-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — visible conflict on losing form](alternative-batches-dev-20261027-retry-after-400-evidence/cfc536eb-7d68-4ab2-b045-03a109f2b664-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — reopened after 400, fresh automatic batch 27.10.2026-6193-2](alternative-batches-dev-20261027-retry-after-400-evidence/3a19db29-d936-4fb8-b0ad-eb3ba7d79c16-attachment.png)
- [Production save request](alternative-batches-dev-20261027-retry-after-400-evidence/8369799d-94fa-48f9-81bd-6c3b6e518856-attachment.txt)
- [Production save response](alternative-batches-dev-20261027-retry-after-400-evidence/606b8a89-027d-47c4-9865-6a5421e97052-attachment.txt)
- [UI recovery after planned 400](alternative-batches-dev-20261027-retry-after-400-evidence/8c01de22-e6a3-49ce-a28d-2b1ae880d0c1-attachment.txt)
- [TC-PROD-ALT-DAY-UI-004 — successful retry in journal](alternative-batches-dev-20261027-retry-after-400-evidence/73566f01-f21c-4862-a073-8227832473ed-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — ADMIN original winner after retry — batch inspector result](alternative-batches-dev-20261027-retry-after-400-evidence/4e0f60eb-eb4e-4127-b48e-15b81463edaa-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — ADMIN retried alternative after 400 — batch inspector result](alternative-batches-dev-20261027-retry-after-400-evidence/d71a82f7-a86b-4be7-8b42-df0e35a65168-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 - final state](alternative-batches-dev-20261027-retry-after-400-evidence/ccec49d7-1e53-4080-953e-380fc7bce198-attachment.png)
- [Batch inspector actual response](alternative-batches-dev-20261027-retry-after-400-evidence/cab0a3d2-e6e6-45bf-bd08-7815265a4c08-attachment.txt)
- [Batch inspector actual response](alternative-batches-dev-20261027-retry-after-400-evidence/76162d95-4ce7-4e73-9721-e1e51c9578cf-attachment.txt)

## Підсумок

{'PASS': 1}

Configuration failures: 0.

- [Alternative batch cleanup](alternative-batches-dev-20261027-retry-after-400-evidence/928d614b-b5f7-4123-b32c-63cb3e4662bd-attachment.txt)
## TCM import

```json
{
  "projectId": 1,
  "featureId": 118,
  "environment": "dev",
  "remoteRunId": "alternative-batches-dev-20261027-retry-after-400",
  "runName": "Виготовлення за день: альтернативні групи та автоматична партія",
  "suite": "production-alternative-batches-ui-retry-after-400",
  "buildName": "Maven / erp-auto-test",
  "results": [
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-004",
      "status": "PASS",
      "durationMs": 40281,
      "executedAt": "2026-10-27T16:57:00",
      "errorMessage": null
    }
  ]
}
```
