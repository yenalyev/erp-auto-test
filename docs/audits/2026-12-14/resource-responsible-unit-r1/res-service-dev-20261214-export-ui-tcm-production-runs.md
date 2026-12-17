# TCM actual run readback

```json
[
  {
    "endpoint": "http://tcm.local",
    "feature": "REQ-RES-EXPORT-ID",
    "imported": {
      "runId": 585,
      "matched": 1,
      "created": 1,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "run": {
      "id": 585,
      "name": "AUTO CPMA-1298 ресурси та суміжні сценарії dev",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 61,
      "testPlanName": "AUTO TP REQ-RES-EXPORT-ID",
      "startedAt": "2026-12-14T11:32:31.909533",
      "completedAt": "2026-12-14T11:32:32.000653",
      "createdAt": "2026-12-14T11:32:31.909633",
      "items": [
        {
          "id": 21705,
          "testId": "TC-RES-XLS-ID-UI-001",
          "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-UI-001",
          "executedAt": "2026-12-14T13:31:22"
        }
      ]
    },
    "cases": [
      {
        "id": 2253,
        "testId": "TC-RES-XLS-ID-UI-001",
        "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
        "description": "ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn\nADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
        "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
        "expectedResult": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні.",
        "tags": "resources,excel,id,automated,dev",
        "author": "ai-mcp",
        "jiraIssueKey": null,
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RES-XLS-ID-UI-001"
        ],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:31:22",
        "executionStatusComment": null,
        "acceptanceCriterionId": 928,
        "acId": "AC-01",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "ADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.",
            "expectedText": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні."
          }
        ],
        "createdAt": "2026-10-28T09:39:35.939005",
        "updatedAt": "2026-12-14T11:32:32.00753"
      }
    ],
    "readbackVerified": true
  }
]
```
