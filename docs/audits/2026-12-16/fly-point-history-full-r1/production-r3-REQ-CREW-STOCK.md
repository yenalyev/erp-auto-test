# production r3-REQ-CREW-STOCK

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 671,
    "name": "AUTO Історія операцій точки — dev — fp-history-final-dev-20261216-r3-card [configuration FAIL: cleanupFlyPointsScenario]",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 111,
    "testPlanName": "AUTO TP REQ-CREW-STOCK",
    "startedAt": "2026-12-16T12:51:25.542577",
    "completedAt": "2026-12-16T12:51:25.688651",
    "createdAt": "2026-12-16T12:51:25.542698",
    "items": [
      {
        "id": 22259,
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
        "id": 22260,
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
    "runId": 671,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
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
