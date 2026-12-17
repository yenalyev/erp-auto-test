# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 312,
    "matched": 6,
    "created": 6,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 312,
    "name": "AUTO receipt-documents-corrected-02",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 66,
    "testPlanName": "AUTO TP REQ-REL-DOCS",
    "startedAt": "2026-12-15T15:40:21.487144",
    "completedAt": "2026-12-15T15:40:21.671312",
    "createdAt": "2026-12-15T15:40:21.487263",
    "items": [
      {
        "id": 18029,
        "testId": "TC-REL-DOCS-API-001",
        "title": "П’ять файлів зберігаються з точним вмістом",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-001",
        "executedAt": "2026-12-15T17:36:01"
      },
      {
        "id": 18030,
        "testId": "TC-REL-DOCS-API-004",
        "title": "Редагування враховує збережені й видалені файли",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-004",
        "executedAt": "2026-12-15T17:35:49"
      },
      {
        "id": 18031,
        "testId": "TC-REL-DOCS-API-007",
        "title": "Конкурентне додавання не обходить п’ять файлів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-007",
        "executedAt": "2026-12-15T17:35:37"
      },
      {
        "id": 18032,
        "testId": "TC-REL-DOCS-UI-006",
        "title": "Реальне UI створення всіх форматів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-006",
        "executedAt": "2026-12-15T17:36:38"
      },
      {
        "id": 18033,
        "testId": "TC-REL-DOCS-UI-008",
        "title": "Попап, нова вкладка та окремі/ZIP download",
        "status": "FAIL",
        "actualResult": "TEST ERROR: вкладка спочатку about:blank до завершення async fetch; виправлено на очікування URL blob.\n\r\nExpecting actual:\r\n  \"about:blank\"\r\nto start with:\r\n  \"blob:\"\r\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-008",
        "executedAt": "2026-12-15T17:36:31"
      },
      {
        "id": 18034,
        "testId": "TC-REL-DOCS-UI-009",
        "title": "UI видаляє й додає збережені документи",
        "status": "FAIL",
        "actualResult": "TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-009",
        "executedAt": "2026-12-15T17:36:46"
      }
    ]
  },
  "cases": [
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
      "expectedResult": "Кількість, заголовок/підзаголовок, нова вкладка, точні файли й ZIP.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:36:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 779,
      "acId": "AC-07",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два файли; журнал → скрепка → синя назва, download кожного, ZIP.",
          "expectedText": "Кількість, заголовок/підзаголовок, нова вкладка, точні файли й ZIP."
        }
      ],
      "createdAt": "2026-12-15T15:25:35.501158",
      "updatedAt": "2026-12-15T15:40:18.102888"
    },
    {
      "id": 1798,
      "testId": "TC-REL-DOCS-API-001",
      "title": "П’ять файлів зберігаються з точним вмістом",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#fiveFilesRoundTrip",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "П’ять оригінальних назв і точні байти; ZIP має лише ці файли; stock +1, контроль 0.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:36:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 773,
      "acId": "AC-01",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart request + files: PDF, PNG, JPG, XLSX і PDF; GET; download кожного та ZIP.",
          "expectedText": "П’ять оригінальних назв і точні байти; ZIP має лише ці файли; stock +1, контроль 0."
        }
      ],
      "createdAt": "2026-12-15T15:24:31.935327",
      "updatedAt": "2026-12-15T15:40:21.526795"
    },
    {
      "id": 1811,
      "testId": "TC-REL-DOCS-UI-006",
      "title": "Реальне UI створення всіх форматів",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#uiCreatePersistsSupportedFormats",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Усі чотири файли з точними байтами збережено; stock +1, контроль 0.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 773,
      "acId": "AC-01",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Заповнити форму і chooser PDF/PNG/JPG/XLSX; submit; GET/download.",
          "expectedText": "Усі чотири файли з точними байтами збережено; stock +1, контроль 0."
        }
      ],
      "createdAt": "2026-12-15T15:25:27.079238",
      "updatedAt": "2026-12-15T15:40:18.039801"
    },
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:26",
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
      "updatedAt": "2026-12-15T15:40:18.135357"
    },
    {
      "id": 1804,
      "testId": "TC-REL-DOCS-API-007",
      "title": "Конкурентне додавання не обходить п’ять файлів",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#concurrentEditsPreserveLimit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Клієнтський overlap>0; рівно один конфліктний успіх, інший 400/409; фінальні п’ять, точний переможець; сумісні обидва успішні.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:35:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 778,
      "acId": "AC-06",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти: barrier append до receipt із чотирма файлами; потім append до різних receipt.",
          "expectedText": "Клієнтський overlap>0; рівно один конфліктний успіх, інший 400/409; фінальні п’ять, точний переможець; сумісні обидва успішні."
        }
      ],
      "createdAt": "2026-12-15T15:24:57.566265",
      "updatedAt": "2026-12-15T15:40:21.581915"
    },
    {
      "id": 1801,
      "testId": "TC-REL-DOCS-API-004",
      "title": "Редагування враховує збережені й видалені файли",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#editRespectsCountAndRemovals",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Шостий відхилено; заміна дозволена; старий file ID недоступний; sibling і stock незмінні.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:35:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 781,
      "acId": "AC-09",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "П’ять файлів; додати шостий; видалити один + додати новий; GET обох отримань.",
          "expectedText": "Шостий відхилено; заміна дозволена; старий file ID недоступний; sibling і stock незмінні."
        }
      ],
      "createdAt": "2026-12-15T15:24:44.791721",
      "updatedAt": "2026-12-15T15:40:21.552107"
    }
  ],
  "readbackVerified": true
}
```
