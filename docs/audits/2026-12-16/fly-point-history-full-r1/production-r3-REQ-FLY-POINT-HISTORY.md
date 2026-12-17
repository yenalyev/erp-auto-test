# production r3-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 670,
    "name": "AUTO Історія операцій точки — dev — fp-history-final-dev-20261216-r3 [configuration FAIL: cleanupFlyPointsScenario]",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 110,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-16T12:51:22.602774",
    "completedAt": "2026-12-16T12:51:23.58233",
    "createdAt": "2026-12-16T12:51:22.602895",
    "items": [
      {
        "id": 22240,
        "testId": "TC-FP-HIST-API-001",
        "title": "Надходження, видача, надзвичайна подія та інвентаризація в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-001",
        "executedAt": "2026-12-16T14:38:12"
      },
      {
        "id": 22241,
        "testId": "TC-FP-HIST-API-002",
        "title": "Надходження заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-002",
        "executedAt": "2026-12-16T14:36:05"
      },
      {
        "id": 22242,
        "testId": "TC-FP-HIST-API-003",
        "title": "Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-003",
        "executedAt": "2026-12-16T14:38:03"
      },
      {
        "id": 22243,
        "testId": "TC-FP-HIST-API-004",
        "title": "Паралельні отримання зі спільним ресурсом і різними датами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-004",
        "executedAt": "2026-12-16T14:41:06"
      },
      {
        "id": 22244,
        "testId": "TC-FP-HIST-API-005",
        "title": "Одночасна видача понад доступний залишок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-005",
        "executedAt": "2026-12-16T14:37:09"
      },
      {
        "id": 22245,
        "testId": "TC-FP-HIST-API-006",
        "title": "Ізоляція історії за правами локацій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-006",
        "executedAt": "2026-12-16T14:38:25"
      },
      {
        "id": 22246,
        "testId": "TC-FP-HIST-API-007",
        "title": "Списання малоцінного ресурсу та скасування в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-007",
        "executedAt": "2026-12-16T14:38:38"
      },
      {
        "id": 22247,
        "testId": "TC-FP-HIST-API-008",
        "title": "Видача заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-008",
        "executedAt": "2026-12-16T14:35:14"
      },
      {
        "id": 22248,
        "testId": "TC-FP-HIST-API-009",
        "title": "Надзвичайна подія безпосередньо на точці та скасування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-009",
        "executedAt": "2026-12-16T14:38:18"
      },
      {
        "id": 22249,
        "testId": "TC-FP-HIST-API-010",
        "title": "Проведене списання Файти відображається в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-010",
        "executedAt": "2026-12-16T14:37:02"
      },
      {
        "id": 22250,
        "testId": "TC-FP-HIST-API-011",
        "title": "Денні залишки: формула 15+20−7=28 і перенесення на наступний день",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-011",
        "executedAt": "2026-12-16T14:37:12"
      },
      {
        "id": 22251,
        "testId": "TC-FP-HIST-API-012",
        "title": "Найраніше надходження заднім числом без знімка: послідовний контроль",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-012",
        "executedAt": "2026-12-16T14:40:05"
      },
      {
        "id": 22252,
        "testId": "TC-FP-HIST-API-013",
        "title": "Кілька рухів найранішого дня без знімка та приховані фільтром сусіди",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-013",
        "executedAt": "2026-12-16T14:38:45"
      },
      {
        "id": 22253,
        "testId": "TC-FP-HIST-API-014",
        "title": "Початковий знімок і кілька рухів найранішого дня з фільтрами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-014",
        "executedAt": "2026-12-16T14:39:07"
      },
      {
        "id": 22254,
        "testId": "TC-FP-HIST-API-015",
        "title": "Списання Файти від прикріпленого екіпажу входить у повну денну історію точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-015",
        "executedAt": "2026-12-16T14:33:59"
      },
      {
        "id": 22255,
        "testId": "TC-FP-HIST-UI-002",
        "title": "Денні колонки, поля відбору та розгорнута операція",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-002",
        "executedAt": "2026-12-16T14:43:43"
      },
      {
        "id": 22256,
        "testId": "TC-FP-HIST-UI-003",
        "title": "Знаки, кольори, фільтри, початковий порядок і залишок у UI",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-003",
        "executedAt": "2026-12-16T14:43:49"
      },
      {
        "id": 22257,
        "testId": "TC-FP-HIST-UI-004",
        "title": "Денний підсумок у вкладці історії узгоджений з деталями операцій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-004",
        "executedAt": "2026-12-16T14:44:41"
      },
      {
        "id": 22258,
        "testId": "TC-FP-HIST-UI-005",
        "title": "Найраніший день без знімка: деталі, денні кінці й UI-фільтри",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-005",
        "executedAt": "2026-12-16T14:45:14"
      }
    ]
  },
  "importResponse": {
    "runId": 670,
    "matched": 19,
    "created": 19,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-FP-HIST-API-015",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-010",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-011",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-013",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-014",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-012",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-005",
      "executionStatus": "PASS"
    }
  ],
  "configurationFailures": [
    {
      "method": "cleanupFlyPointsScenario",
      "message": "Multiple Failures (22 failures)\n-- failure 1 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 2 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 3 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 4 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 5 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 6 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 7 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 8 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 9 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 10 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 11 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 12 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 13 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 14 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 15 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 16 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 17 --\nExpecting value to be false but was true\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$1(FlyPointsUiTest.java:122)\n-- failure 18 --\nExpecting actual:\n  400\nto be in:\n  [200, 204]\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$2(FlyPointsUiTest.java:126)\n-- failure 19 --\nExpecting actual:\n  400\nto be in:\n  [200, 204]\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$2(FlyPointsUiTest.java:126)\n-- failure 20 --\nExpecting actual:\n  400\nto be in:\n  [200, 204]\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$2(FlyPointsUiTest.java:126)\n-- failure 21 --\nExpecting actual:\n  400\nto be in:\n  [200, 204]\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$2(FlyPointsUiTest.java:126)\n-- failure 22 --\nExpecting actual:\n  400\nto be in:\n  [200, 204]\nat FlyPointsUiTest.lambda$cleanupFlyPointsScenario$2(FlyPointsUiTest.java:126)"
    }
  ]
}
```
