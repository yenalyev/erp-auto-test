# TCM readback

```json
{
  "endpoint": "http://tcm.local",
  "result": {
    "baseUrl": "http://tcm.local",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04"
      ]
    },
    "testCases": {
      "created": [],
      "updated": [
        "TC-INVNAME-EXP-API-001",
        "TC-INVNAME-EXP-API-002",
        "TC-INVNAME-EXP-API-003",
        "TC-INVNAME-EXP-UI-001",
        "TC-INVNAME-EXP-UI-002",
        "TC-INVNAME-EXP-UI-003",
        "TC-INVNAME-EXP-UI-004"
      ]
    },
    "verification": {
      "featureId": "REQ-INVNAME-EXPORT",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 2471,
      "documentationSha256": "c7333b71c9187ff36823bd8205935c63a774699dd08381d365bad25866c38d1d",
      "sourceDocumentationSha256": "c7333b71c9187ff36823bd8205935c63a774699dd08381d365bad25866c38d1d",
      "requiredAcPresent": true,
      "managedAcCount": 4,
      "managedCaseCount": 7,
      "automatedCaseCount": 7,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-INVNAME-EXP-API-001": {
          "featureId": "REQ-INVNAME-EXPORT",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-INVNAME-EXP-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-INVNAME-EXP-API-002": {
          "featureId": "REQ-INVNAME-EXPORT",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-INVNAME-EXP-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-INVNAME-EXP-API-003": {
          "featureId": "REQ-INVNAME-EXPORT",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-INVNAME-EXP-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-INVNAME-EXP-UI-001": {
          "featureId": "REQ-INVNAME-EXPORT",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-INVNAME-EXP-UI-001"
          ],
          "stepCount": 1
        },
        "TC-INVNAME-EXP-UI-002": {
          "featureId": "REQ-INVNAME-EXPORT",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-INVNAME-EXP-UI-002"
          ],
          "stepCount": 1
        },
        "TC-INVNAME-EXP-UI-003": {
          "featureId": "REQ-INVNAME-EXPORT",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-INVNAME-EXP-UI-003"
          ],
          "stepCount": 1
        },
        "TC-INVNAME-EXP-UI-004": {
          "featureId": "REQ-INVNAME-EXPORT",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-INVNAME-EXP-UI-004"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "feature": {
    "id": 216,
    "featureId": "REQ-INVNAME-EXPORT",
    "title": "Експорт назв з накладних в Excel",
    "description": "Контракт користувача 2026-12-07: назва у переміщеннях з обох сторінок, новий підпис поля отримання майна та назва в експорті майна.",
    "documentation": "# REQ-INVNAME-EXPORT — Експорт назв з накладних в Excel\n\nКонтракт користувача від 2026-12-07. ERP-середовище перевірки: dev.\n\n- AC-01: XLSX переміщень зі сторінок «Видати/Отримати» та «Експорт даних» містить колонку «Назва в накладній» та назву, внесену при отриманні ресурсу. За відсутності назви клітинка порожня. Значення відповідає конкретному отриманню/партії, а не довільному alias ресурсу. Перевіряються звичайний і попартійний режими без зміни кількостей.\n- AC-02: У формі отримання обладнання (поточна назва розділу «Майно») поле «Бухгалтерська назва» перейменовано на «Назва в накладній». Введене значення зберігається та потрапляє в експорт після повторного читання/reload.\n- AC-03: XLSX експорту обладнання містить колонку «Назва в накладній». Значення, внесене при отриманні, відповідає конкретному інвентарному номеру; без назви клітинка порожня.\n- AC-04: Суміжна регресія: фільтр локації не включає контрольну локацію; anonymous не отримує файл; читання/експорт не змінюють отримання, назви або кількості.\n\nДані ізольовані: динамічні батьківська, робоча, контрольна локації та постачальник; ADMIN; той самий ресурс у трьох отриманнях із різними ACCOUNTING назвами та без назви; три одиниці майна з різними/порожньою назвою. Unicode та спецсимволи звіряються точно.\n\nРизик конкурентності: зміна додає читання/серіалізацію та підпис поля, не змінює алгоритм залишків, резервування чи нумерації. Окремий race-сценарій для цієї зміни не потрібний; підготовка отримань послідовна.\n\nПопереднє обмеження REQ-EDIT_REL-008/AC-05 «поки не відображаються … в експорті» замінене цією явною вимогою для назви в XLSX переміщень; інші частини AC не змінюються.\n\n## Покриття\n\n- AC-01 → TC-INVNAME-EXP-API-001 → InvoiceNameExportApiTest#resourceExportsKeepReceiptNamesAndBlankValues; TC-INVNAME-EXP-UI-001 → InvoiceNameExportUiTest#receivedJournalDownloadsInvoiceNames; TC-INVNAME-EXP-UI-002 → InvoiceNameExportUiTest#globalExportDownloadsInvoiceNames.\n- AC-02 → TC-INVNAME-EXP-UI-004 → InvoiceNameExportUiTest#renamedReceiptFieldSavesEnteredInvoiceName.\n- AC-03 → TC-INVNAME-EXP-API-002 → InvoiceNameExportApiTest#equipmentExportKeepsNamesPerInventoryNumber; TC-INVNAME-EXP-UI-003 → InvoiceNameExportUiTest#equipmentListDownloadsInvoiceNames.\n- AC-04 → TC-INVNAME-EXP-API-003 → InvoiceNameExportApiTest#scopedAndAnonymousExportsDoNotLeakInvoiceNames; повторні GET у fixture.\n\nДо запуску всі результати заплановані. Фактичний статус і докази — у звіті конкретного прогону.\n",
    "module": "INVNAME",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1149,
        "acId": "AC-01",
        "text": "XLSX переміщень з Видати/Отримати і Експорт даних містить Назва в накладній: значення, внесене при отриманні ресурсу; без назви клітинка порожня. Назви відповідають отриманню/партії у звичайному й попартійному режимах; кількості збережені.",
        "featureDbId": 216,
        "featureId": "REQ-INVNAME-EXPORT",
        "featureTitle": "Експорт назв з накладних в Excel",
        "testIds": [
          "TC-INVNAME-EXP-API-001",
          "TC-INVNAME-EXP-UI-001",
          "TC-INVNAME-EXP-UI-002"
        ]
      },
      {
        "id": 1150,
        "acId": "AC-02",
        "text": "У формі отримання обладнання/майна Бухгалтерська назва перейменовано на Назва в накладній. Введене значення зберігається після submit та повторного читання/reload.",
        "featureDbId": 216,
        "featureId": "REQ-INVNAME-EXPORT",
        "featureTitle": "Експорт назв з накладних в Excel",
        "testIds": [
          "TC-INVNAME-EXP-UI-004"
        ]
      },
      {
        "id": 1151,
        "acId": "AC-03",
        "text": "XLSX експорту обладнання/майна містить Назва в накладній: значення з отримання саме цієї одиниці; без назви порожньо; інвентарні номери не змішуються.",
        "featureDbId": 216,
        "featureId": "REQ-INVNAME-EXPORT",
        "featureTitle": "Експорт назв з накладних в Excel",
        "testIds": [
          "TC-INVNAME-EXP-API-002",
          "TC-INVNAME-EXP-UI-003"
        ]
      },
      {
        "id": 1152,
        "acId": "AC-04",
        "text": "Експорт зберігає фільтр локації і заборону anonymous; читання не змінює дані отримань, назви і кількості.",
        "featureDbId": 216,
        "featureId": "REQ-INVNAME-EXPORT",
        "featureTitle": "Експорт назв з накладних в Excel",
        "testIds": [
          "TC-INVNAME-EXP-API-003"
        ]
      }
    ]
  },
  "cases": [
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
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:45:59.142691",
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
      "updatedAt": "2026-12-07T14:49:44.565263"
    },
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
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:45:59.189874",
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
      "updatedAt": "2026-12-07T14:49:44.825783"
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
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:45:59.232318",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1152,
      "acId": "AC-04",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати переміщення й майно контрольної локації; повторити anonymous; GET вихідних даних.",
          "expectedText": "Файл контрольної локації без записів; anonymous 401/403; вихідні назви й дані незмінні."
        }
      ],
      "createdAt": "2026-12-07T14:33:58.197836",
      "updatedAt": "2026-12-07T14:49:45.064641"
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
      "expectedResult": "Фактично завантажений XLSX має правильні назви А/Б/порожньо за ID та кількості.",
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
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:45:59.274602",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1149,
      "acId": "AC-01",
      "featureDbId": 216,
      "featureId": "REQ-INVNAME-EXPORT",
      "featureTitle": "Експорт назв з накладних в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власна локація; Видати/Отримати → Отримано → сьогодні → Експорт в Excel (звичайне завантаження).",
          "expectedText": "Фактично завантажений XLSX має правильні назви А/Б/порожньо за ID та кількості."
        }
      ],
      "createdAt": "2026-12-07T14:33:58.376217",
      "updatedAt": "2026-12-07T14:49:45.291228"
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
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:45:59.321639",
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
      "updatedAt": "2026-12-07T14:49:45.5591"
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
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:45:59.365342",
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
      "updatedAt": "2026-12-07T14:49:45.770237"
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
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T14:45:59.405934",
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
      "updatedAt": "2026-12-07T14:49:46.02819"
    }
  ],
  "readbackVerified": true
}
```
