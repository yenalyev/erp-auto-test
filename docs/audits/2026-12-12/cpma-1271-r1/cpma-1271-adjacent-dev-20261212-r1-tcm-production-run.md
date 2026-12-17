# Production TCM — фактичний прогін та readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 572,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 572,
    "name": "AUTO Експорт назв з накладних в Excel — dev",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 45,
    "testPlanName": "AUTO TP REQ-REL-COL",
    "startedAt": "2026-12-12T07:21:46.089498",
    "completedAt": "2026-12-12T07:21:46.30767",
    "createdAt": "2026-12-12T07:21:46.089604",
    "items": [
      {
        "id": 21619,
        "testId": "TC-REL-COL-API-001",
        "title": "Назви та точний порядок колонок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-COL-API-001",
        "executedAt": "2026-12-12T07:21:46.127009"
      },
      {
        "id": 21620,
        "testId": "TC-REL-COL-API-002",
        "title": "Kind отримувача в кожному рядку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-COL-API-002",
        "executedAt": "2026-12-12T07:21:46.175683"
      },
      {
        "id": 21621,
        "testId": "TC-REL-COL-API-005",
        "title": "Регресія дублів і звірка обох вкладок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-COL-API-005",
        "executedAt": "2026-12-12T07:21:46.217002"
      },
      {
        "id": 21622,
        "testId": "TC-REL-COL-API-006",
        "title": "Включний період та виключення сусіднього дня",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-COL-API-006",
        "executedAt": "2026-12-12T07:21:46.267117"
      }
    ]
  },
  "cases": [
    {
      "id": 2083,
      "testId": "TC-REL-COL-API-001",
      "title": "Назви та точний порядок колонок",
      "description": "1. Експортувати поточний день як ADMIN.\n2. Відкрити аркуш Переміщення і порівняти всі заголовки.\nОчікування: Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; Java 21; Chrome для UI; read-only JDBC для груп. Власні локації й ресурси RelocationExportColumnsFixture.",
      "testData": "Базові 4 переміщення/8 позицій; матриця 4 групи × 3 kind, 12 переміщень/24 позиції. Кількості 3.75 (партії 1.25+2.5) та 4.75; дві однакові законні передачі.",
      "expectedResult": "Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку.",
      "tags": "export-analytics,relocation,excel,columns,duplicates,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:21:46.127009",
      "executionStatusComment": null,
      "acceptanceCriterionId": 849,
      "acId": "AC-01",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати поточний день як ADMIN.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Відкрити аркуш Переміщення і порівняти всі заголовки.",
          "expectedText": "Всі 20 актуальних колонок збережені й унікальні; нові групи та kind розташовані у погодженому порядку."
        }
      ],
      "createdAt": "2026-10-21T14:58:48.265488",
      "updatedAt": "2026-12-12T07:21:46.168769"
    },
    {
      "id": 2084,
      "testId": "TC-REL-COL-API-002",
      "title": "Kind отримувача в кожному рядку",
      "description": "1. Створити завершені передачі на LOCATION, FLY_POINT і CREW.\n2. Експортувати день і знайти позиції за власними відправниками, отримувачами й ресурсами.\nОчікування: Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; Java 21; Chrome для UI; read-only JDBC для груп. Власні локації й ресурси RelocationExportColumnsFixture.",
      "testData": "Базові 4 переміщення/8 позицій; матриця 4 групи × 3 kind, 12 переміщень/24 позиції. Кількості 3.75 (партії 1.25+2.5) та 4.75; дві однакові законні передачі.",
      "expectedResult": "Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації.",
      "tags": "export-analytics,relocation,excel,columns,duplicates,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:21:46.175683",
      "executionStatusComment": null,
      "acceptanceCriterionId": 850,
      "acId": "AC-02",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити завершені передачі на LOCATION, FLY_POINT і CREW.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Експортувати день і знайти позиції за власними відправниками, отримувачами й ресурсами.",
          "expectedText": "Тип отримувача дорівнює Локація, Точка вильоту або Екіпаж саме для відповідної локації."
        }
      ],
      "createdAt": "2026-10-21T14:58:50.200004",
      "updatedAt": "2026-12-12T07:21:46.210257"
    },
    {
      "id": 2087,
      "testId": "TC-REL-COL-API-005",
      "title": "Регресія дублів і звірка обох вкладок",
      "description": "1. Створити чотири завершені передачі, включно з двома однаковими за отримувачем і кількостями.\n2. Прочитати всі сторінки Видано й Отримано з size=2 та порівняти ID і позиції.\n3. Двічі експортувати той самий період; порівняти multisets позицій і кількості.\nОчікування: Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу.",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; Java 21; Chrome для UI; read-only JDBC для груп. Власні локації й ресурси RelocationExportColumnsFixture.",
      "testData": "Базові 4 переміщення/8 позицій; матриця 4 групи × 3 kind, 12 переміщень/24 позиції. Кількості 3.75 (партії 1.25+2.5) та 4.75; дві однакові законні передачі.",
      "expectedResult": "Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу.",
      "tags": "export-analytics,relocation,excel,columns,duplicates,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:21:46.217002",
      "executionStatusComment": null,
      "acceptanceCriterionId": 853,
      "acId": "AC-05",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чотири завершені передачі, включно з двома однаковими за отримувачем і кількостями.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати всі сторінки Видано й Отримано з size=2 та порівняти ID і позиції.",
          "expectedText": null
        },
        {
          "stepOrder": 3,
          "actionText": "Двічі експортувати той самий період; порівняти multisets позицій і кількості.",
          "expectedText": "Обидва Excel містять рівно 8 позицій; дві партії дають одну позицію 3.75; легітимні однакові передачі збережені, кількості й категорії відповідають журналу."
        }
      ],
      "createdAt": "2026-10-21T14:58:59.107591",
      "updatedAt": "2026-12-12T07:21:46.259848"
    },
    {
      "id": 2088,
      "testId": "TC-REL-COL-API-006",
      "title": "Включний період та виключення сусіднього дня",
      "description": "1. Експортувати start=end=сьогодні для чотирьох контрольних передач.\n2. Експортувати start=end=завтра.\nОчікування: Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; Java 21; Chrome для UI; read-only JDBC для груп. Власні локації й ресурси RelocationExportColumnsFixture.",
      "testData": "Базові 4 переміщення/8 позицій; матриця 4 групи × 3 kind, 12 переміщень/24 позиції. Кількості 3.75 (партії 1.25+2.5) та 4.75; дві однакові законні передачі.",
      "expectedResult": "Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений.",
      "tags": "export-analytics,relocation,excel,columns,duplicates,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-COL-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T07:21:46.267117",
      "executionStatusComment": null,
      "acceptanceCriterionId": 854,
      "acId": "AC-06",
      "featureDbId": 176,
      "featureId": "REQ-REL-COL",
      "featureTitle": "Експорт даних — Переміщення: порядок колонок, групи та kind",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати start=end=сьогодні для чотирьох контрольних передач.",
          "expectedText": null
        },
        {
          "stepOrder": 2,
          "actionText": "Експортувати start=end=завтра.",
          "expectedText": "Сьогодні є всі 8 позицій, завтра жодної контрольної позиції; порядок колонок збережений."
        }
      ],
      "createdAt": "2026-10-21T14:59:00.911355",
      "updatedAt": "2026-12-12T07:21:46.315625"
    }
  ],
  "readbackVerified": true
}
```
