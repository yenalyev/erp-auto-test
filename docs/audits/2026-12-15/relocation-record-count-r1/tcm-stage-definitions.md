# TCM verified definitions

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 155,
    "featureId": "REQ-REL-RECORD-COUNT",
    "title": "Записів на сторінці Видати/Отримати",
    "description": "Кількість переміщень з урахуванням періоду й фільтрів; запит користувача 2026-12-15.",
    "documentation": "# REQ-REL-RECORD-COUNT — «Записів» на сторінці «Видати/Отримати»\n\nДжерело: запит користувача й зображення від 2026-12-15. Потрібно розуміти,\nскільки переміщень відвантажено з Цукрарні за обраний період.\nЗображення є прикладом розміщення, а його назви локацій та дати не є тестовими константами.\n\n## Контракт\n\n- **AC-01** На сторінці «Видати/Отримати» біля підсумків відображається «Записів: N» — кількість переміщень у поточній вибірці. Ресурсні позиції та їх кількості не збільшують N. Наявні підсумки «Всього» збережені.\n- **AC-02** Лічильник відповідає поточним фільтрам списку, зокрема відправнику, одержувачу, даті відправки та статусу. Для порожньої вибірки N=0; скидання фільтра відновлює відповідне значення.\n- **AC-03** N враховує всі сторінки відфільтрованого списку. Перехід між сторінками та зміна розміру сторінки не змінюють N; після повторного відкриття з тими самими фільтрами значення відновлюється.\n\nЗастосування спільної панелі до вкладок «В дорозі», «Отримано», «Видано»,\n«Втрачено» — перевірка суміжної регресії. «Запити» та «Комплекти для видачі»\nне є списками переміщень і не входять до цього контракту.\nЗміни формату Excel, окремий новий permission та операції зміни залишків не запитувалися.\nПеревірка race condition для відображення кількості не потрібна: новий UI не змінює спільного стану.\n\n## Покриття\n\n| AC | TC | Автотест |\n|---|---|---|\n| AC-01 | TC-REL-COUNT-UI-001 | RelocationRecordCountUiTest.countsMovementsAcrossTabs — чотири вкладки, 1920/375 px, три позиції в переміщенні |\n| AC-02 | TC-REL-COUNT-UI-002 | RelocationRecordCountUiTest.filtersUpdateCountAndEmptySelectionShowsZero — період, статуси, категорія AND виріб, 0 і відновлення |\n| AC-03 | TC-REL-COUNT-UI-003 | RelocationRecordCountUiTest.countCoversAllPagesAndSurvivesReload — 26 записів, сторінки 25+1, API size=1, reload |\n\nТести: `src/test/java/com/erp/tests/ui/RelocationRecordCountUiTest.java`.\nSuite: `mvn test -Denv=dev -Dsuite=relocation-record-count`.\nВласні динамічні root/child/control локації, ресурси та категорії; ADMIN для arrange.\nCleanup завершує активні переміщення, прибирає власний stock, архівує локації й ресурси,\nвидаляє власні категорії. Незмінна історія FINISHED/RETURNED зберігається на архівних локаціях.\n",
    "module": "REL",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 747,
        "acId": "AC-01",
        "text": "На сторінці «Видати/Отримати» біля підсумків відображається «Записів: N» — кількість переміщень у поточній вибірці. Ресурсні позиції та їх кількості не збільшують N. Наявні підсумки «Всього» збережені.",
        "featureDbId": 155,
        "featureId": "REQ-REL-RECORD-COUNT",
        "featureTitle": "Записів на сторінці Видати/Отримати",
        "testIds": [
          "TC-REL-COUNT-UI-001"
        ]
      },
      {
        "id": 748,
        "acId": "AC-02",
        "text": "Лічильник відповідає поточним фільтрам списку, зокрема відправнику, одержувачу, даті відправки та статусу. Для порожньої вибірки N=0; скидання фільтра відновлює відповідне значення.",
        "featureDbId": 155,
        "featureId": "REQ-REL-RECORD-COUNT",
        "featureTitle": "Записів на сторінці Видати/Отримати",
        "testIds": [
          "TC-REL-COUNT-UI-002"
        ]
      },
      {
        "id": 749,
        "acId": "AC-03",
        "text": "N враховує всі сторінки відфільтрованого списку. Перехід між сторінками та зміна розміру сторінки не змінюють N; після повторного відкриття з тими самими фільтрами значення відновлюється.",
        "featureDbId": 155,
        "featureId": "REQ-REL-RECORD-COUNT",
        "featureTitle": "Записів на сторінці Видати/Отримати",
        "testIds": [
          "TC-REL-COUNT-UI-003"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1733,
      "testId": "TC-REL-COUNT-UI-001",
      "title": "Кількість переміщень поруч із підсумками",
      "description": "src/test/java/com/erp/tests/ui/RelocationRecordCountUiTest.java#countsMovementsAcrossTabs",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; динамічні власні root/child/control локації, категорії, три ресурси; 26 переміщень історії сьогодні та контрольні записи.",
      "testData": null,
      "expectedResult": "Видано/Отримано 26, В дорозі 2, Втрачено 1; кількість не множиться на 3 позиції або 10 одиниць; Всього збережено.",
      "tags": "relocations,record-count,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-COUNT-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 747,
      "acId": "AC-01",
      "featureDbId": 155,
      "featureId": "REQ-REL-RECORD-COUNT",
      "featureTitle": "Записів на сторінці Видати/Отримати",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити чотири вкладки; UI обрати власного відправника, одержувача й сьогодні; перевірити 1920 і 375 px.",
          "expectedText": "Видано/Отримано 26, В дорозі 2, Втрачено 1; кількість не множиться на 3 позиції або 10 одиниць; Всього збережено."
        }
      ],
      "createdAt": "2026-12-15T12:00:04.287863",
      "updatedAt": "2026-12-15T12:00:04.339424"
    },
    {
      "id": 1734,
      "testId": "TC-REL-COUNT-UI-002",
      "title": "Фільтри, порожня вибірка й відновлення кількості",
      "description": "src/test/java/com/erp/tests/ui/RelocationRecordCountUiTest.java#filtersUpdateCountAndEmptySelectionShowsZero",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; динамічні власні root/child/control локації, категорії, три ресурси; 26 переміщень історії сьогодні та контрольні записи.",
      "testData": null,
      "expectedResult": "Кількість відповідає вибірці на кожному кроці; несумісні категорія/виріб та порожній період дають 0; відновлення дає 26.",
      "tags": "relocations,record-count,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-COUNT-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 748,
      "acId": "AC-02",
      "featureDbId": 155,
      "featureId": "REQ-REL-RECORD-COUNT",
      "featureTitle": "Записів на сторінці Видати/Отримати",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Видано: сьогодні 26; позавчора 1; Повернено 1; Завершено 25; категорія B; виріб A; очистити категорію; майбутній день; повернути сьогодні.",
          "expectedText": "Кількість відповідає вибірці на кожному кроці; несумісні категорія/виріб та порожній період дають 0; відновлення дає 26."
        }
      ],
      "createdAt": "2026-12-15T12:00:08.525077",
      "updatedAt": "2026-12-15T12:00:08.552245"
    },
    {
      "id": 1735,
      "testId": "TC-REL-COUNT-UI-003",
      "title": "Повна кількість при пагінації та повторному відкритті",
      "description": "src/test/java/com/erp/tests/ui/RelocationRecordCountUiTest.java#countCoversAllPagesAndSurvivesReload",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; динамічні власні root/child/control локації, категорії, три ресурси; 26 переміщень історії сьогодні та контрольні записи.",
      "testData": null,
      "expectedResult": "Рядків 25+1, потім 26; Записів завжди 26; API totalElements=26 з одним content; після reload 26.",
      "tags": "relocations,record-count,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-COUNT-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 749,
      "acId": "AC-03",
      "featureDbId": 155,
      "featureId": "REQ-REL-RECORD-COUNT",
      "featureTitle": "Записів на сторінці Видати/Отримати",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "26 переміщень: UI size=25, наступна сторінка, size=100; API size=1; reload і ті самі фільтри.",
          "expectedText": "Рядків 25+1, потім 26; Записів завжди 26; API totalElements=26 з одним content; після reload 26."
        }
      ],
      "createdAt": "2026-12-15T12:00:12.752313",
      "updatedAt": "2026-12-15T12:00:12.788152"
    }
  ],
  "report": {
    "baseUrl": "http://localhost:18100",
    "feature": {
      "created": true,
      "updated": false
    },
    "acceptanceCriteria": {
      "created": [
        "AC-01",
        "AC-02",
        "AC-03"
      ],
      "updated": []
    },
    "testCases": {
      "created": [
        "TC-REL-COUNT-UI-001",
        "TC-REL-COUNT-UI-002",
        "TC-REL-COUNT-UI-003"
      ],
      "updated": []
    },
    "verification": {
      "featureId": "REQ-REL-RECORD-COUNT",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 2231,
      "documentationSha256": "72c7a73b5f4fe1095cd1a067adefb2be77c48b9bb39661e0671fc160cbf9bd5f",
      "sourceDocumentationSha256": "72c7a73b5f4fe1095cd1a067adefb2be77c48b9bb39661e0671fc160cbf9bd5f",
      "requiredAcPresent": true,
      "managedAcCount": 3,
      "managedCaseCount": 3,
      "automatedCaseCount": 3,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-REL-COUNT-UI-001": {
          "featureId": "REQ-REL-RECORD-COUNT",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-COUNT-UI-001"
          ],
          "stepCount": 1
        },
        "TC-REL-COUNT-UI-002": {
          "featureId": "REQ-REL-RECORD-COUNT",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-COUNT-UI-002"
          ],
          "stepCount": 1
        },
        "TC-REL-COUNT-UI-003": {
          "featureId": "REQ-REL-RECORD-COUNT",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-COUNT-UI-003"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "verified": true
}
```
