# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 313,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 313,
    "name": "AUTO receipt-documents-final-03",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 66,
    "testPlanName": "AUTO TP REQ-REL-DOCS",
    "startedAt": "2026-12-15T15:49:04.853991",
    "completedAt": "2026-12-15T15:49:05.32573",
    "createdAt": "2026-12-15T15:49:04.856222",
    "items": [
      {
        "id": 18035,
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
        "id": 18036,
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
        "id": 18037,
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
        "id": 18038,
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
        "id": 18039,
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
      "id": 1814,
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
      "acceptanceCriterionId": 781,
      "acId": "AC-09",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API два файли й sibling; UI edit → remove → chooser нового → submit → reload/GET.",
          "expectedText": "Старий файл видалений, новий і решта збережені; sibling і stock незмінні."
        }
      ],
      "createdAt": "2026-12-15T15:25:39.722793",
      "updatedAt": "2026-12-15T15:49:05.273834"
    },
    {
      "id": 1813,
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
      "acceptanceCriterionId": 779,
      "acId": "AC-07",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PDF і XLSX; журнал → скрепка → синя назва PDF, download кожного, ZIP; клік назви XLSX.",
          "expectedText": "Кількість, заголовок/підзаголовок, нова вкладка для назв PDF і XLSX за вимогою користувача, точні окремі файли й ZIP."
        }
      ],
      "createdAt": "2026-12-15T15:25:35.501158",
      "updatedAt": "2026-12-15T15:49:05.206152"
    },
    {
      "id": 1810,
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
      "acceptanceCriterionId": 776,
      "acId": "AC-04",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити редагування валідного receipt; chooser 30+21 МБ; перевірити помилку й кольори; прибрати 21.",
          "expectedText": "Червоний лише overflow файл, червоний counter 51, disabled submit; після remove enabled."
        }
      ],
      "createdAt": "2026-12-15T15:25:22.88702",
      "updatedAt": "2026-12-15T15:49:05.128918"
    },
    {
      "id": 1816,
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
      "acceptanceCriterionId": 780,
      "acId": "AC-08",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Read-only DB: receipt created/updated до V251, file size NULL; журнал історичної локації; скрепка download.",
          "expectedText": "Назва мігрованого файлу видима у tooltip; UI download дорівнює API байтам, файл непорожній; жодних змін історичних даних."
        }
      ],
      "createdAt": "2026-12-15T15:25:48.201195",
      "updatedAt": "2026-12-15T15:49:05.337111"
    },
    {
      "id": 1815,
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
      "acceptanceCriterionId": 778,
      "acId": "AC-06",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Збережені 30 МБ; два прогріті barrier append по 11 МБ; повторний GET.",
          "expectedText": "HTTP overlap>0; рівно один успіх, збережено 41 МБ та два файли; stock незмінний."
        }
      ],
      "createdAt": "2026-12-15T15:25:43.939497",
      "updatedAt": "2026-12-15T15:49:05.052648"
    }
  ],
  "readbackVerified": true
}
```
