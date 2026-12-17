# Final environment classification

```json
[
  {
    "endpoint": "http://tcm.local",
    "runId": 635,
    "beforeRun": {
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
    "afterRun": {
      "id": 635,
      "name": "AUTO receipt-documents-final-03",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 126,
      "testPlanName": "AUTO TP REQ-REL-DOCS",
      "startedAt": "2026-12-15T15:49:00.606236",
      "completedAt": "2026-12-16T07:48:41.795855",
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
          "status": "BLOCKED",
          "actualResult": "Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі. Початковий технічний FAIL збережено. Уточнено класифікацію того самого виконання, не створено новий прогін.\n[An actual pre-V251 file must be available for the UI migration check] \r\nExpecting actual not to be null",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-REL-DOCS-UI-010",
          "executedAt": "2026-12-15T17:46:18"
        }
      ]
    },
    "cases": {
      "TC-REL-DOCS-API-001": {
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
        "executionStatusAt": "2026-12-15T17:36:01",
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
        "updatedAt": "2026-12-16T07:48:34.324066"
      },
      "TC-REL-DOCS-API-002": {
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
        "updatedAt": "2026-12-16T07:48:34.533828"
      },
      "TC-REL-DOCS-API-003": {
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
        "updatedAt": "2026-12-16T07:48:34.767954"
      },
      "TC-REL-DOCS-API-004": {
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-15T17:35:49",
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
        "updatedAt": "2026-12-16T07:48:35.017054"
      },
      "TC-REL-DOCS-API-005": {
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
        "updatedAt": "2026-12-16T07:48:35.215125"
      },
      "TC-REL-DOCS-API-006": {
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
        "updatedAt": "2026-12-16T07:48:35.464525"
      },
      "TC-REL-DOCS-API-007": {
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-15T17:35:37",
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
        "updatedAt": "2026-12-16T07:48:35.714857"
      },
      "TC-REL-DOCS-API-008": {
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
        "updatedAt": "2026-12-16T07:48:35.989712"
      },
      "TC-REL-DOCS-UI-001": {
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
        "expectedResult": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається.",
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-15T17:58:32",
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
            "expectedText": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається."
          }
        ],
        "createdAt": "2026-12-15T15:22:33.166183",
        "updatedAt": "2026-12-16T07:48:36.229219"
      },
      "TC-REL-DOCS-UI-002": {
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
        "updatedAt": "2026-12-16T07:48:36.476216"
      },
      "TC-REL-DOCS-UI-003": {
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
        "updatedAt": "2026-12-16T07:48:36.714636"
      },
      "TC-REL-DOCS-UI-004": {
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
        "updatedAt": "2026-12-16T07:48:36.937064"
      },
      "TC-REL-DOCS-UI-005": {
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
        "updatedAt": "2026-12-16T07:48:37.176597"
      },
      "TC-REL-DOCS-UI-006": {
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
        "updatedAt": "2026-12-16T07:48:37.39741"
      },
      "TC-REL-DOCS-UI-007": {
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
        "updatedAt": "2026-12-16T07:48:37.633992"
      },
      "TC-REL-DOCS-UI-008": {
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
        "expectedResult": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP.",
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
        "executionStatusAt": "2026-12-15T18:03:35",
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
            "expectedText": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP."
          }
        ],
        "createdAt": "2026-12-15T15:22:34.664346",
        "updatedAt": "2026-12-16T07:48:37.856867"
      },
      "TC-REL-DOCS-UI-009": {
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
        "updatedAt": "2026-12-16T07:48:38.083371"
      },
      "TC-REL-DOCS-API-009": {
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
        "updatedAt": "2026-12-16T07:48:38.303545"
      },
      "TC-REL-DOCS-UI-010": {
        "id": 2875,
        "testId": "TC-REL-DOCS-UI-010",
        "title": "Справжній історичний файл після міграції",
        "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#actualPreMigrationReceiptDownloads",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET. Потрібен доступний фізичний файл історичного отримання до V251. Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі.",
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
        "executionStatus": "BLOCKED",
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
        "updatedAt": "2026-12-16T07:48:41.805003"
      }
    },
    "verified": true,
    "rawTestNgStatus": "FAIL",
    "classification": "BLOCKED",
    "reason": "Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі.",
    "newExecutionCreated": false
  },
  {
    "endpoint": "http://localhost:18100",
    "runId": 313,
    "beforeRun": {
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
    "afterRun": {
      "id": 313,
      "name": "AUTO receipt-documents-final-03",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 66,
      "testPlanName": "AUTO TP REQ-REL-DOCS",
      "startedAt": "2026-12-15T15:49:04.853991",
      "completedAt": "2026-12-16T07:48:52.027895",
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
          "status": "BLOCKED",
          "actualResult": "Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі. Початковий технічний FAIL збережено. Уточнено класифікацію того самого виконання, не створено новий прогін.\n[An actual pre-V251 file must be available for the UI migration check] \r\nExpecting actual not to be null",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-REL-DOCS-UI-010",
          "executedAt": "2026-12-15T17:46:18"
        }
      ]
    },
    "cases": {
      "TC-REL-DOCS-API-001": {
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
        "updatedAt": "2026-12-16T07:48:47.09264"
      },
      "TC-REL-DOCS-API-002": {
        "id": 1799,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "POST з шістьма PDF; повторний GET scoped journal і stock.",
            "expectedText": "400; список і залишок не змінилися."
          }
        ],
        "createdAt": "2026-12-15T15:24:36.271804",
        "updatedAt": "2026-12-16T07:48:47.198127"
      },
      "TC-REL-DOCS-API-003": {
        "id": 1800,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Один PDF рівно 50 МіБ, GET/download; окремий POST 50 МіБ +1 байт.",
            "expectedText": "Рівно 50 дозволено; більше відхилено без часткового receipt/stock."
          }
        ],
        "createdAt": "2026-12-15T15:24:40.548489",
        "updatedAt": "2026-12-16T07:48:47.289636"
      },
      "TC-REL-DOCS-API-004": {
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
        "updatedAt": "2026-12-16T07:48:47.374612"
      },
      "TC-REL-DOCS-API-005": {
        "id": 1802,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Збережені 30 МБ; додати 21 МБ; потім видалити 30 МБ і додати 21 МБ.",
            "expectedText": "51 МБ відхилено атомарно; після видалення заміна дозволена, точні байти."
          }
        ],
        "createdAt": "2026-12-15T15:24:49.107026",
        "updatedAt": "2026-12-16T07:48:47.457957"
      },
      "TC-REL-DOCS-API-006": {
        "id": 1803,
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
        "acceptanceCriterionId": 781,
        "acId": "AC-09",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Підмінити file ID сусіднім отриманням, storageId контрольною локацією; removedFileIds чужого файлу.",
            "expectedText": "403/404/400; жодних байтів чи змін збережених файлів."
          }
        ],
        "createdAt": "2026-12-15T15:24:53.32556",
        "updatedAt": "2026-12-16T07:48:47.533428"
      },
      "TC-REL-DOCS-API-007": {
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
        "updatedAt": "2026-12-16T07:48:47.617001"
      },
      "TC-REL-DOCS-API-008": {
        "id": 1805,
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
        "acceptanceCriterionId": 780,
        "acId": "AC-08",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "POST з одним файлом у part file; GET/download.",
            "expectedText": "Файл у масиві files, точні назва/байти. Це не доказ історичної міграції."
          }
        ],
        "createdAt": "2026-12-15T15:25:01.785795",
        "updatedAt": "2026-12-16T07:48:47.709113"
      },
      "TC-REL-DOCS-UI-001": {
        "id": 1806,
        "testId": "TC-REL-DOCS-UI-001",
        "title": "Заголовок, лічильник, tooltip та checkbox",
        "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#formLayoutAndLongName",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
        "testData": null,
        "expectedResult": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається.",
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-15T17:58:32",
        "executionStatusComment": null,
        "acceptanceCriterionId": 775,
        "acId": "AC-03",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Відкрити реальну форму; довга назва через chooser.",
            "expectedText": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається."
          }
        ],
        "createdAt": "2026-12-15T15:25:06.012206",
        "updatedAt": "2026-12-16T07:48:47.796811"
      },
      "TC-REL-DOCS-UI-002": {
        "id": 1807,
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
        "acceptanceCriterionId": 774,
        "acId": "AC-02",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Chooser 2, потім ще 4; перевірити перші 5, disabled та помилку; прибрати кожен.",
            "expectedText": "Зайвий файл не додано, повідомлення; усі файли видаляються, кнопка знов активна."
          }
        ],
        "createdAt": "2026-12-15T15:25:10.209708",
        "updatedAt": "2026-12-16T07:48:47.887761"
      },
      "TC-REL-DOCS-UI-003": {
        "id": 1808,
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
        "acceptanceCriterionId": 774,
        "acId": "AC-02",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Drop п’яти, потім шостого.",
            "expectedText": "П’ять бейджів, disabled add, повідомлення; зайвий файл відсутній."
          }
        ],
        "createdAt": "2026-12-15T15:25:14.408484",
        "updatedAt": "2026-12-16T07:48:47.985649"
      },
      "TC-REL-DOCS-UI-004": {
        "id": 1809,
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
        "acceptanceCriterionId": 777,
        "acId": "AC-05",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Chooser TXT разом із PDF.",
            "expectedText": "Лише PDF, точний текст помилки з назвою TXT."
          }
        ],
        "createdAt": "2026-12-15T15:25:18.685115",
        "updatedAt": "2026-12-16T07:48:48.065205"
      },
      "TC-REL-DOCS-UI-005": {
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
        "updatedAt": "2026-12-16T07:48:48.155996"
      },
      "TC-REL-DOCS-UI-006": {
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
        "updatedAt": "2026-12-16T07:48:48.236997"
      },
      "TC-REL-DOCS-UI-007": {
        "id": 1812,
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
        "acceptanceCriterionId": 779,
        "acId": "AC-07",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Журнал власного receipt без файлів та з одним; клік скрепки.",
            "expectedText": "Сіре без документів; tooltip назви; одразу download точних байтів, без попапу."
          }
        ],
        "createdAt": "2026-12-15T15:25:31.289047",
        "updatedAt": "2026-12-16T07:48:48.321576"
      },
      "TC-REL-DOCS-UI-008": {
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
        "expectedResult": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP.",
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
        "executionStatusAt": "2026-12-15T18:03:35",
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
            "expectedText": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP."
          }
        ],
        "createdAt": "2026-12-15T15:25:35.501158",
        "updatedAt": "2026-12-16T07:48:48.406333"
      },
      "TC-REL-DOCS-UI-009": {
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
        "updatedAt": "2026-12-16T07:48:48.493974"
      },
      "TC-REL-DOCS-API-009": {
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
        "updatedAt": "2026-12-16T07:48:48.582646"
      },
      "TC-REL-DOCS-UI-010": {
        "id": 1816,
        "testId": "TC-REL-DOCS-UI-010",
        "title": "Справжній історичний файл після міграції",
        "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#actualPreMigrationReceiptDownloads",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET. Потрібен доступний фізичний файл історичного отримання до V251. Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі.",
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
        "executionStatus": "BLOCKED",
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
        "updatedAt": "2026-12-16T07:48:52.032621"
      }
    },
    "verified": true,
    "rawTestNgStatus": "FAIL",
    "classification": "BLOCKED",
    "reason": "Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі.",
    "newExecutionCreated": false
  }
]
```
