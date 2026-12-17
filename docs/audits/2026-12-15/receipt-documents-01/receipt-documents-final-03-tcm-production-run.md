# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 635,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 635,
    "name": "AUTO receipt-documents-final-03",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 126,
    "testPlanName": "AUTO TP REQ-REL-DOCS",
    "startedAt": "2026-12-15T15:49:00.606236",
    "completedAt": "2026-12-15T15:49:00.884546",
    "createdAt": "2026-12-15T15:49:00.606351",
    "items": [
      {
        "id": 22022,
        "testId": "TC-REL-DOCS-API-009",
        "title": "Конкурентне додавання не обходить 50 МБ",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-009",
        "executedAt": "2026-12-15T17:44:43"
      },
      {
        "id": 22023,
        "testId": "TC-REL-DOCS-UI-005",
        "title": "Червоні бейджі й блокування збереження понад 50",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-005",
        "executedAt": "2026-12-15T17:46:30"
      },
      {
        "id": 22024,
        "testId": "TC-REL-DOCS-UI-008",
        "title": "Попап, нова вкладка та окремі/ZIP download",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-008",
        "executedAt": "2026-12-15T17:46:36"
      },
      {
        "id": 22025,
        "testId": "TC-REL-DOCS-UI-009",
        "title": "UI видаляє й додає збережені документи",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-009",
        "executedAt": "2026-12-15T17:46:47"
      },
      {
        "id": 22026,
        "testId": "TC-REL-DOCS-UI-010",
        "title": "Справжній історичний файл після міграції",
        "status": "FAIL",
        "actualResult": "DATA AVAILABILITY / BLOCKED: усі 20 відібраних незмінених історичних файлів (created/updated до V251, size NULL) повернули 404; доступність фізичних об’єктів до міграції невідома. Причина не встановлена; це не доказ регресії саме V251. Фактичний TestNG статус FAIL збережений.\n[An actual pre-V251 file must be available for the UI migration check] \r\nExpecting actual not to be null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-010",
        "executedAt": "2026-12-15T17:46:18"
      }
    ]
  },
  "cases": [
    {
      "id": 2873,
      "testId": "TC-REL-DOCS-UI-009",
      "title": "UI видаляє й додає збережені документи",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#uiEditAddsAndRemoves",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Старий файл видалений, новий і решта збережені; sibling і stock незмінні.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:46:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1236,
      "acId": "AC-09",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API два файли й sibling; UI edit → remove → chooser нового → submit → reload/GET.",
          "expectedText": "Старий файл видалений, новий і решта збережені; sibling і stock незмінні."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.851311",
      "updatedAt": "2026-12-15T15:49:00.849432"
    },
    {
      "id": 2872,
      "testId": "TC-REL-DOCS-UI-008",
      "title": "Попап, нова вкладка та окремі/ZIP download",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#popupOpensAndDownloadsAll",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Кількість, заголовок/підзаголовок, нова вкладка для назв PDF і XLSX за вимогою користувача, точні окремі файли й ZIP.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:46:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1234,
      "acId": "AC-07",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PDF і XLSX; журнал → скрепка → синя назва PDF, download кожного, ZIP; клік назви XLSX.",
          "expectedText": "Кількість, заголовок/підзаголовок, нова вкладка для назв PDF і XLSX за вимогою користувача, точні окремі файли й ZIP."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.664346",
      "updatedAt": "2026-12-15T15:49:00.805108"
    },
    {
      "id": 2869,
      "testId": "TC-REL-DOCS-UI-005",
      "title": "Червоні бейджі й блокування збереження понад 50",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#overflowBlocksUntilRemoved",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Червоний лише overflow файл, червоний counter 51, disabled submit; після remove enabled.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:46:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1231,
      "acId": "AC-04",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити редагування валідного receipt; chooser 30+21 МБ; перевірити помилку й кольори; прибрати 21.",
          "expectedText": "Червоний лише overflow файл, червоний counter 51, disabled submit; після remove enabled."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.033267",
      "updatedAt": "2026-12-15T15:49:00.756616"
    },
    {
      "id": 2875,
      "testId": "TC-REL-DOCS-UI-010",
      "title": "Справжній історичний файл після міграції",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#actualPreMigrationReceiptDownloads",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Назва мігрованого файлу видима у tooltip; UI download дорівнює API байтам, файл непорожній; жодних змін історичних даних.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:46:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1235,
      "acId": "AC-08",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Read-only DB: receipt created/updated до V251, file size NULL; журнал історичної локації; скрепка download.",
          "expectedText": "Назва мігрованого файлу видима у tooltip; UI download дорівнює API байтам, файл непорожній; жодних змін історичних даних."
        }
      ],
      "createdAt": "2026-12-15T15:26:53.971144",
      "updatedAt": "2026-12-15T15:49:00.892259"
    },
    {
      "id": 2874,
      "testId": "TC-REL-DOCS-API-009",
      "title": "Конкурентне додавання не обходить 50 МБ",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#concurrentEditsPreserveTotalBytes",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "HTTP overlap>0; рівно один успіх, збережено 41 МБ та два файли; stock незмінний.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:44:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Збережені 30 МБ; два прогріті barrier append по 11 МБ; повторний GET.",
          "expectedText": "HTTP overlap>0; рівно один успіх, збережено 41 МБ та два файли; stock незмінний."
        }
      ],
      "createdAt": "2026-12-15T15:26:53.816534",
      "updatedAt": "2026-12-15T15:49:00.705602"
    }
  ],
  "readbackVerified": true
}
```
