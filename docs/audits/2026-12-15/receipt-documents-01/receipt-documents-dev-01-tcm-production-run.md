# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 633,
    "matched": 19,
    "created": 19,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 633,
    "name": "AUTO receipt-documents-dev-01",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 126,
    "testPlanName": "AUTO TP REQ-REL-DOCS",
    "startedAt": "2026-12-15T15:39:57.066428",
    "completedAt": "2026-12-15T15:39:57.934086",
    "createdAt": "2026-12-15T15:39:57.066521",
    "items": [
      {
        "id": 21997,
        "testId": "TC-REL-DOCS-API-001",
        "title": "П’ять файлів зберігаються з точним вмістом",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-001",
        "executedAt": "2026-12-15T17:31:09"
      },
      {
        "id": 21998,
        "testId": "TC-REL-DOCS-API-002",
        "title": "Шість файлів відхиляються атомарно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-002",
        "executedAt": "2026-12-15T17:31:19"
      },
      {
        "id": 21999,
        "testId": "TC-REL-DOCS-API-003",
        "title": "Межа 50 МБ та відсутність окремого ліміту",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-003",
        "executedAt": "2026-12-15T17:31:22"
      },
      {
        "id": 22000,
        "testId": "TC-REL-DOCS-API-004",
        "title": "Редагування враховує збережені й видалені файли",
        "status": "FAIL",
        "actualResult": "TEST ERROR: очікувався неузгоджений контрактом порядок збережених файлів; виправлено порівняння за назвою/ID з точним вмістом.\n\r\nExpecting actual:\r\n  [\"replacement.pdf\", \"акт-1.pdf\", \"акт-2.pdf\", \"акт-3.pdf\", \"акт-4.pdf\"]\r\nto contain exactly (and in same order):\r\n  [\"акт-1.pdf\", \"акт-2.pdf\", \"акт-3.pdf\", \"акт-4.pdf\", \"replacement.pdf\"]\r\nbut there were differences at these indexes:\r\n  - element at index 0: expected \"акт-1.pdf\" but was \"replacement.pdf\"\r\n  - element at index 1: expected \"акт-2.pdf\" but was \"акт-1.pdf\"\r\n  - element at index 2: expected \"акт-3.pdf\" but was \"акт-2.pdf\"\r\n  - element at index 3: expected \"акт-4.pdf\" but was \"акт-3.pdf\"\r\n  - element at index 4: expected \"replacement.pdf\" but was \"акт-4.pdf\"\r\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-004",
        "executedAt": "2026-12-15T17:28:59"
      },
      {
        "id": 22001,
        "testId": "TC-REL-DOCS-API-005",
        "title": "Сума розмірів враховує вже збережені файли",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-005",
        "executedAt": "2026-12-15T17:29:05"
      },
      {
        "id": 22002,
        "testId": "TC-REL-DOCS-API-006",
        "title": "Ізоляція завантаження й видалення файлів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-006",
        "executedAt": "2026-12-15T17:31:04"
      },
      {
        "id": 22003,
        "testId": "TC-REL-DOCS-API-007",
        "title": "Конкурентне додавання не обходить п’ять файлів",
        "status": "FAIL",
        "actualResult": "TEST ERROR: очікувався неузгоджений контрактом порядок збережених файлів; виправлено порівняння за назвою/ID з точним вмістом.\n\r\nExpecting actual:\r\n  [\"left.pdf\", \"акт-0.pdf\"]\r\nto contain exactly (and in same order):\r\n  [\"акт-0.pdf\", \"left.pdf\"]\r\nbut there were differences at these indexes:\r\n  - element at index 0: expected \"акт-0.pdf\" but was \"left.pdf\"\r\n  - element at index 1: expected \"left.pdf\" but was \"акт-0.pdf\"\r\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-007",
        "executedAt": "2026-12-15T17:27:38"
      },
      {
        "id": 22004,
        "testId": "TC-REL-DOCS-API-008",
        "title": "Сумісність старого multipart file",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-008",
        "executedAt": "2026-12-15T17:31:18"
      },
      {
        "id": 22005,
        "testId": "TC-REL-DOCS-API-009",
        "title": "Конкурентне додавання не обходить 50 МБ",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-API-009",
        "executedAt": "2026-12-15T17:27:46"
      },
      {
        "id": 22006,
        "testId": "TC-REL-DOCS-UI-001",
        "title": "Заголовок, лічильник, tooltip та checkbox",
        "status": "FAIL",
        "actualResult": "\r\nexpected: \"Разом: 0 з 50 МБ\"\r\n but was: \"Разом: 0 МБ з 50 МБ\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-001",
        "executedAt": "2026-12-15T17:36:45"
      },
      {
        "id": 22007,
        "testId": "TC-REL-DOCS-UI-002",
        "title": "Кілька виборів і видалення на межі п’яти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-002",
        "executedAt": "2026-12-15T17:37:05"
      },
      {
        "id": 22008,
        "testId": "TC-REL-DOCS-UI-003",
        "title": "Drag/drop не перевищує п’ять файлів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-003",
        "executedAt": "2026-12-15T17:36:42"
      },
      {
        "id": 22009,
        "testId": "TC-REL-DOCS-UI-004",
        "title": "Недозволений формат не додається",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-004",
        "executedAt": "2026-12-15T17:38:00"
      },
      {
        "id": 22010,
        "testId": "TC-REL-DOCS-UI-005",
        "title": "Червоні бейджі й блокування збереження понад 50",
        "status": "FAIL",
        "actualResult": "TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.\nLocator expected to be enabled\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"relocation-input-submit\\\"]\")\n    9 × locator resolved to <button disabled type=\"submit\" data-slot=\"button\" data-size=\"default\" data-variant=\"default\" data-testid=\"relocation-input-submit\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-'])]:si…>Підтвердити</button>\n      - unexpected value \"disabled\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-005",
        "executedAt": "2026-12-15T17:36:50"
      },
      {
        "id": 22011,
        "testId": "TC-REL-DOCS-UI-006",
        "title": "Реальне UI створення всіх форматів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-006",
        "executedAt": "2026-12-15T17:37:17"
      },
      {
        "id": 22012,
        "testId": "TC-REL-DOCS-UI-007",
        "title": "Один файл, порожній стан і завантаження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-007",
        "executedAt": "2026-12-15T17:37:08"
      },
      {
        "id": 22013,
        "testId": "TC-REL-DOCS-UI-008",
        "title": "Попап, нова вкладка та окремі/ZIP download",
        "status": "FAIL",
        "actualResult": "TEST ERROR: вкладка спочатку about:blank до завершення async fetch; виправлено на очікування URL blob.\n\r\nExpecting actual:\r\n  \"about:blank\"\r\nto start with:\r\n  \"blob:\"\r\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-008",
        "executedAt": "2026-12-15T17:36:59"
      },
      {
        "id": 22014,
        "testId": "TC-REL-DOCS-UI-009",
        "title": "UI видаляє й додає збережені документи",
        "status": "FAIL",
        "actualResult": "TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-009",
        "executedAt": "2026-12-15T17:37:26"
      },
      {
        "id": 22015,
        "testId": "TC-REL-DOCS-UI-010",
        "title": "Справжній історичний файл після міграції",
        "status": "FAIL",
        "actualResult": "DATA AVAILABILITY: справжній історичний запис 31993/file 1507 має мігровану назву в журналі, але storage download повертає 404. Наявність об’єкта до міграції невідома; причина не встановлена. Наступна перевірка обере незмінений історичний запис із доступним файлом і збереже всі probes.\n[{\"field\":null,\"messages\":[\"Файл не знайдено\"]}] \r\nExpecting actual:\r\n  404\r\nto be in:\r\n  [200, 201]\r\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-010",
        "executedAt": "2026-12-15T17:36:32"
      }
    ]
  },
  "cases": [
    {
      "id": 2866,
      "testId": "TC-REL-DOCS-UI-002",
      "title": "Кілька виборів і видалення на межі п’яти",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#sequentialSelectionsAndRemoval",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Зайвий файл не додано, повідомлення; усі файли видаляються, кнопка знов активна.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1229,
      "acId": "AC-02",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Chooser 2, потім ще 4; перевірити перші 5, disabled та помилку; прибрати кожен.",
          "expectedText": "Зайвий файл не додано, повідомлення; усі файли видаляються, кнопка знов активна."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.33395",
      "updatedAt": "2026-12-15T15:39:57.568955"
    },
    {
      "id": 2871,
      "testId": "TC-REL-DOCS-UI-007",
      "title": "Один файл, порожній стан і завантаження",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#singleDownloadAndEmptyState",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Сіре без документів; tooltip назви; одразу download точних байтів, без попапу.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1234,
      "acId": "AC-07",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Журнал власного receipt без файлів та з одним; клік скрепки.",
          "expectedText": "Сіре без документів; tooltip назви; одразу download точних байтів, без попапу."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.489242",
      "updatedAt": "2026-12-15T15:39:57.788036"
    },
    {
      "id": 2868,
      "testId": "TC-REL-DOCS-UI-004",
      "title": "Недозволений формат не додається",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#unsupportedFormatIsRejected",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Лише PDF, точний текст помилки з назвою TXT.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:38:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1232,
      "acId": "AC-05",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Chooser TXT разом із PDF.",
          "expectedText": "Лише PDF, точний текст помилки з назвою TXT."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.759423",
      "updatedAt": "2026-12-15T15:39:57.657655"
    },
    {
      "id": 2870,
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
      "acceptanceCriterionId": 1228,
      "acId": "AC-01",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Заповнити форму і chooser PDF/PNG/JPG/XLSX; submit; GET/download.",
          "expectedText": "Усі чотири файли з точними байтами збережено; stock +1, контроль 0."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.279498",
      "updatedAt": "2026-12-15T15:39:57.74213"
    },
    {
      "id": 2860,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:28:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1236,
      "acId": "AC-09",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "П’ять файлів; додати шостий; видалити один + додати новий; GET обох отримань.",
          "expectedText": "Шостий відхилено; заміна дозволена; старий file ID недоступний; sibling і stock незмінні."
        }
      ],
      "createdAt": "2026-12-15T15:20:47.893447",
      "updatedAt": "2026-12-15T15:39:57.272948"
    },
    {
      "id": 2859,
      "testId": "TC-REL-DOCS-API-003",
      "title": "Межа 50 МБ та відсутність окремого ліміту",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#sizeBoundaryAndNoPerFileLimit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Рівно 50 дозволено; більше відхилено без часткового receipt/stock.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Один PDF рівно 50 МіБ, GET/download; окремий POST 50 МіБ +1 байт.",
          "expectedText": "Рівно 50 дозволено; більше відхилено без часткового receipt/stock."
        }
      ],
      "createdAt": "2026-12-15T15:20:20.166201",
      "updatedAt": "2026-12-15T15:39:57.209746"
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
      "acceptanceCriterionId": 1234,
      "acId": "AC-07",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два файли; журнал → скрепка → синя назва, download кожного, ZIP.",
          "expectedText": "Кількість, заголовок/підзаголовок, нова вкладка, точні файли й ZIP."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.664346",
      "updatedAt": "2026-12-15T15:39:57.832438"
    },
    {
      "id": 2862,
      "testId": "TC-REL-DOCS-API-006",
      "title": "Ізоляція завантаження й видалення файлів",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#fileIdsAndScopeAreIsolated",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "403/404/400; жодних байтів чи змін збережених файлів.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1236,
      "acId": "AC-09",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підмінити file ID сусіднім отриманням, storageId контрольною локацією; removedFileIds чужого файлу.",
          "expectedText": "403/404/400; жодних байтів чи змін збережених файлів."
        }
      ],
      "createdAt": "2026-12-15T15:21:43.377373",
      "updatedAt": "2026-12-15T15:39:57.362553"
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
      "executionStatusAt": "2026-12-15T17:36:32",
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
      "updatedAt": "2026-12-15T15:39:57.94127"
    },
    {
      "id": 2864,
      "testId": "TC-REL-DOCS-API-008",
      "title": "Сумісність старого multipart file",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#legacyMultipartStillDownloads",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Файл у масиві files, точні назва/байти. Це не доказ історичної міграції.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1235,
      "acId": "AC-08",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "POST з одним файлом у part file; GET/download.",
          "expectedText": "Файл у масиві files, точні назва/байти. Це не доказ історичної міграції."
        }
      ],
      "createdAt": "2026-12-15T15:22:32.976232",
      "updatedAt": "2026-12-15T15:39:57.441183"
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:36:50",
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
      "updatedAt": "2026-12-15T15:39:57.698094"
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
      "executionStatusAt": "2026-12-15T17:27:46",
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
      "updatedAt": "2026-12-15T15:39:57.479269"
    },
    {
      "id": 2857,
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
      "executionStatusAt": "2026-12-15T17:31:09",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1228,
      "acId": "AC-01",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart request + files: PDF, PNG, JPG, XLSX і PDF; GET; download кожного та ZIP.",
          "expectedText": "П’ять оригінальних назв і точні байти; ZIP має лише ці файли; stock +1, контроль 0."
        }
      ],
      "createdAt": "2026-12-15T15:19:24.650989",
      "updatedAt": "2026-12-15T15:39:57.124832"
    },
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:26",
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
      "updatedAt": "2026-12-15T15:39:57.885819"
    },
    {
      "id": 2858,
      "testId": "TC-REL-DOCS-API-002",
      "title": "Шість файлів відхиляються атомарно",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#sixFilesRejectedAtomically",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "400; список і залишок не змінилися.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "POST з шістьма PDF; повторний GET scoped journal і stock.",
          "expectedText": "400; список і залишок не змінилися."
        }
      ],
      "createdAt": "2026-12-15T15:19:52.416858",
      "updatedAt": "2026-12-15T15:39:57.163916"
    },
    {
      "id": 2867,
      "testId": "TC-REL-DOCS-UI-003",
      "title": "Drag/drop не перевищує п’ять файлів",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#dropStopsAtFive",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "П’ять бейджів, disabled add, повідомлення; зайвий файл відсутній.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:36:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1229,
      "acId": "AC-02",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Drop п’яти, потім шостого.",
          "expectedText": "П’ять бейджів, disabled add, повідомлення; зайвий файл відсутній."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.541648",
      "updatedAt": "2026-12-15T15:39:57.610359"
    },
    {
      "id": 2861,
      "testId": "TC-REL-DOCS-API-005",
      "title": "Сума розмірів враховує вже збережені файли",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#editRespectsStoredBytes",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "51 МБ відхилено атомарно; після видалення заміна дозволена, точні байти.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:29:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Збережені 30 МБ; додати 21 МБ; потім видалити 30 МБ і додати 21 МБ.",
          "expectedText": "51 МБ відхилено атомарно; після видалення заміна дозволена, точні байти."
        }
      ],
      "createdAt": "2026-12-15T15:21:15.656288",
      "updatedAt": "2026-12-15T15:39:57.317793"
    },
    {
      "id": 2865,
      "testId": "TC-REL-DOCS-UI-001",
      "title": "Заголовок, лічильник, tooltip та checkbox",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#formLayoutAndLongName",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Документи; початковий лічильник; checkbox в одному рядку; tooltip повний, назва обрізається.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:36:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1230,
      "acId": "AC-03",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити реальну форму; довга назва через chooser.",
          "expectedText": "Документи; початковий лічильник; checkbox в одному рядку; tooltip повний, назва обрізається."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.166183",
      "updatedAt": "2026-12-15T15:39:57.521677"
    },
    {
      "id": 2863,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:27:38",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти: barrier append до receipt із чотирма файлами; потім append до різних receipt.",
          "expectedText": "Клієнтський overlap>0; рівно один конфліктний успіх, інший 400/409; фінальні п’ять, точний переможець; сумісні обидва успішні."
        }
      ],
      "createdAt": "2026-12-15T15:22:11.190857",
      "updatedAt": "2026-12-15T15:39:57.403726"
    }
  ],
  "readbackVerified": true
}
```
