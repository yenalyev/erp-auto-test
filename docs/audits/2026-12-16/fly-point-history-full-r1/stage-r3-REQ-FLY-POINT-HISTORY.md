# stage r3-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 344,
    "name": "AUTO Історія операцій точки — dev — fp-history-final-dev-20261216-r3 [configuration FAIL: cleanupFlyPointsScenario]",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 44,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-16T12:51:30.417414",
    "completedAt": "2026-12-16T12:51:30.942971",
    "createdAt": "2026-12-16T12:51:30.417674",
    "items": [
      {
        "id": 18253,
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
        "id": 18254,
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
        "id": 18255,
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
        "id": 18256,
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
        "id": 18257,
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
        "id": 18258,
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
        "id": 18259,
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
        "id": 18260,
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
        "id": 18261,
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
        "id": 18262,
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
        "id": 18263,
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
        "id": 18264,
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
        "id": 18265,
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
        "id": 18266,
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
        "id": 18267,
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
        "id": 18268,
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
        "id": 18269,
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
        "id": 18270,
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
        "id": 18271,
        "testId": "TC-FP-HIST-UI-005",
        "title": "Найраніший день без знімка: деталі, денні кінці й UI-фільтри",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-005",
        "executedAt": "2026-12-16T14:45:14"
      },
      {
        "id": 18272,
        "testId": "TC-UI-FLY-POINTS-005",
        "title": "Картка точки відкриває її дані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-FLY-POINTS-005",
        "executedAt": "2026-12-16T14:46:14"
      },
      {
        "id": 18273,
        "testId": "TC-UI-FLY-POINTS-006",
        "title": "Таблиця залишків вибраної точки після переходу з історії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-FLY-POINTS-006",
        "executedAt": "2026-12-16T14:46:18"
      }
    ]
  },
  "importResponse": {
    "runId": 344,
    "matched": 21,
    "created": 21,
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
    },
    {
      "testId": "TC-UI-FLY-POINTS-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-UI-FLY-POINTS-006",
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
