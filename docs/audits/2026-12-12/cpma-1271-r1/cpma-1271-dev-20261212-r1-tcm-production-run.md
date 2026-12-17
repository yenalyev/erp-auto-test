# Production TCM — фактичний прогін та readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 571,
    "matched": 7,
    "created": 7,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 571,
    "name": "AUTO Експорт назв з накладних в Excel — dev",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 113,
    "testPlanName": "AUTO TP REQ-INVNAME-EXPORT",
    "startedAt": "2026-12-12T07:19:26.973562",
    "completedAt": "2026-12-12T07:19:27.313861",
    "createdAt": "2026-12-12T07:19:26.973719",
    "items": [
      {
        "id": 21612,
        "testId": "TC-INVNAME-EXP-API-001",
        "title": "Обидва API експорту переміщень зберігають назви отримань та порожні значення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INVNAME-EXP-API-001",
        "executedAt": "2026-12-12T07:19:27.023636"
      },
      {
        "id": 21613,
        "testId": "TC-INVNAME-EXP-API-002",
        "title": "Експорт майна зберігає назву за інвентарним номером",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INVNAME-EXP-API-002",
        "executedAt": "2026-12-12T07:19:27.072594"
      },
      {
        "id": 21614,
        "testId": "TC-INVNAME-EXP-API-003",
        "title": "Фільтр локації та anonymous не розкривають назви накладних",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INVNAME-EXP-API-003",
        "executedAt": "2026-12-12T07:19:27.114"
      },
      {
        "id": 21615,
        "testId": "TC-INVNAME-EXP-UI-001",
        "title": "Видати/Отримати завантажує назви отримань у XLSX",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INVNAME-EXP-UI-001",
        "executedAt": "2026-12-12T07:19:27.15862"
      },
      {
        "id": 21616,
        "testId": "TC-INVNAME-EXP-UI-002",
        "title": "Експорт даних завантажує назви у звичайному і попартійному XLSX",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INVNAME-EXP-UI-002",
        "executedAt": "2026-12-12T07:19:27.197161"
      },
      {
        "id": 21617,
        "testId": "TC-INVNAME-EXP-UI-003",
        "title": "Експорт списку майна включає назву в накладній",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INVNAME-EXP-UI-003",
        "executedAt": "2026-12-12T07:19:27.241712"
      },
      {
        "id": 21618,
        "testId": "TC-INVNAME-EXP-UI-004",
        "title": "Перейменоване поле отримання зберігає введену назву",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INVNAME-EXP-UI-004",
        "executedAt": "2026-12-12T07:19:27.283088"
      }
    ]
  },
  "cases": [
    {
      "id": 2683,
      "testId": "TC-INVNAME-EXP-API-002",
      "title": "Експорт майна зберігає назву за інвентарним номером",
      "description": "src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java#equipmentExportKeepsNamesPerInventoryNumber",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "expectedResult": "Колонка Назва в накладній; кожен інвентарний номер має свою назву або порожню клітинку.",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-INVNAME-EXP-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:19:27.072594",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1151,
      "acId": "AC-03",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Отримати три одиниці з різними/порожньою accResourceId; GET equipment XLSX власної локації.",
          "expectedText": "Колонка Назва в накладній; кожен інвентарний номер має свою назву або порожню клітинку."
        }
      ],
      "createdAt": "2026-12-07T14:33:57.995239",
      "updatedAt": "2026-12-12T07:19:27.10923"
    },
    {
      "id": 2682,
      "testId": "TC-INVNAME-EXP-API-001",
      "title": "Обидва API експорту переміщень зберігають назви отримань та порожні значення",
      "description": "src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java#resourceExportsKeepReceiptNamesAndBlankValues",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "expectedResult": "Рівно одна колонка Назва в накладній; точні А/Б/порожньо за ID; кількості 1/2/3.",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-INVNAME-EXP-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:19:27.023636",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1149,
      "acId": "AC-01",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити три отримання одного ресурсу з назвами А, Б і без назви. GET партій; GET обох XLSX endpoints з include_batches=false і true.",
          "expectedText": "Рівно одна колонка Назва в накладній; точні А/Б/порожньо за ID; кількості 1/2/3."
        }
      ],
      "createdAt": "2026-12-07T14:33:57.778213",
      "updatedAt": "2026-12-12T07:19:27.065973"
    },
    {
      "id": 2684,
      "testId": "TC-INVNAME-EXP-API-003",
      "title": "Фільтр локації та anonymous не розкривають назви накладних",
      "description": "src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java#scopedAndAnonymousExportsDoNotLeakInvoiceNames",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "expectedResult": "Файл контрольної локації без записів; anonymous 401/403; вихідні назви й дані незмінні.",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-INVNAME-EXP-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:19:27.114",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1152,
      "acId": "AC-04",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати переміщення й майно контрольної локації; anonymous перевірити для журналу, глобального експорту переміщень і майна; GET вихідних даних.",
          "expectedText": "Файл контрольної локації без записів; anonymous 401/403; вихідні назви й дані незмінні."
        }
      ],
      "createdAt": "2026-12-07T14:33:58.197836",
      "updatedAt": "2026-12-12T07:19:27.153635"
    },
    {
      "id": 2687,
      "testId": "TC-INVNAME-EXP-UI-003",
      "title": "Експорт списку майна включає назву в накладній",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#equipmentListDownloadsInvoiceNames",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "expectedResult": "Завантажений XLSX має рівно одну колонку Назва в накладній і точні значення за інвентарним номером.",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:19:27.241712",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1151,
      "acId": "AC-03",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити список майна власної локації та натиснути Експорт в Excel.",
          "expectedText": "Завантажений XLSX має рівно одну колонку Назва в накладній і точні значення за інвентарним номером."
        }
      ],
      "createdAt": "2026-12-07T14:33:58.780532",
      "updatedAt": "2026-12-12T07:19:27.278538"
    },
    {
      "id": 2686,
      "testId": "TC-INVNAME-EXP-UI-002",
      "title": "Експорт даних завантажує назви у звичайному і попартійному XLSX",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#globalExportDownloadsInvoiceNames",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "expectedResult": "У кожному файлі назва відповідає своєму отриманню/партії; відсутня назва порожня.",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:19:27.197161",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1149,
      "acId": "AC-01",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експорт даних → Переміщення → сьогодні → завантажити; увімкнути партії і повторити.",
          "expectedText": "У кожному файлі назва відповідає своєму отриманню/партії; відсутня назва порожня."
        }
      ],
      "createdAt": "2026-12-07T14:33:58.566175",
      "updatedAt": "2026-12-12T07:19:27.237933"
    },
    {
      "id": 2685,
      "testId": "TC-INVNAME-EXP-UI-001",
      "title": "Видати/Отримати завантажує назви отримань у XLSX",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#receivedJournalDownloadsInvoiceNames",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "expectedResult": "Обидва завантажені XLSX мають правильні назви А/Б/порожньо за ID та кількості; повторний GET без змін.",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:19:27.15862",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1149,
      "acId": "AC-01",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власна локація; Видати/Отримати → Отримано → сьогодні → Експорт в Excel; повторити через меню По партійно.",
          "expectedText": "Обидва завантажені XLSX мають правильні назви А/Б/порожньо за ID та кількості; повторний GET без змін."
        }
      ],
      "createdAt": "2026-12-07T14:33:58.376217",
      "updatedAt": "2026-12-12T07:19:27.191545"
    },
    {
      "id": 2688,
      "testId": "TC-INVNAME-EXP-UI-004",
      "title": "Перейменоване поле отримання зберігає введену назву",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#renamedReceiptFieldSavesEnteredInvoiceName",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "expectedResult": "Підпис Назва в накладній; старого підпису немає; збережена назва точно збігається в XLSX, контрольні одиниці незмінні.",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:19:27.283088",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1150,
      "acId": "AC-02",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити Нове майно; перевірити підпис; ввести Unicode назву, зберегти через UI; GET отримання, reload, експорт.",
          "expectedText": "Підпис Назва в накладній; старого підпису немає; збережена назва точно збігається в XLSX, контрольні одиниці незмінні."
        }
      ],
      "createdAt": "2026-12-07T14:33:58.950414",
      "updatedAt": "2026-12-12T07:19:27.320777"
    }
  ],
  "readbackVerified": true
}
```
