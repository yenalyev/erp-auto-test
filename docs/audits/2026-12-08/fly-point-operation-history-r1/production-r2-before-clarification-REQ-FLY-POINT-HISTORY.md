# production r2-before-clarification-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 536,
    "name": "AUTO Історія операцій точки — dev — fp-history-dev-20261208-r2-before-clarification",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 110,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-08T15:20:21.000092",
    "completedAt": "2026-12-08T15:20:21.447606",
    "createdAt": "2026-12-08T15:20:21.00021",
    "items": [
      {
        "id": 21389,
        "testId": "TC-FP-HIST-API-001",
        "title": "Надходження, видача, надзвичайна подія та інвентаризація в історії точки",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Кожна зміна залишку записана один раз] \nExpected size: 4 but was: 5 in:\n[Operation[id=284491, operationId=15775, operation=REMOVED_INV, direction=OUT, amount=1.00000, balanceAfter=10.00000, otherStorage=null],\n    Operation[id=284490, operationId=32461, operation=INCIDENT_WRITE_OFF, direction=NONE, amount=3.00000, balanceAfter=11.00000, otherStorage=Reference[id=15776, name=fp-history-control--loc_1796742920344_T1]],\n    Operation[id=284489, operationId=32461, operation=REMOVED, direction=OUT, amount=3.00000, balanceAfter=11.00000, otherStorage=Reference[id=15776, name=fp-history-control--loc_1796742920344_T1]],\n    Operation[id=284487, operationId=32460, operation=REMOVED, direction=OUT, amount=6.00000, balanceAfter=14.00000, otherStorage=Reference[id=15776, name=fp-history-control--loc_1796742920344_T1]],\n    Operation[id=284486, operationId=32459, operation=ADDED, direction=IN, amount=20.00000, balanceAfter=20.00000, otherStorage=Reference[id=15777, name=fp-history-supplier--loc_1796742920743_T1]]]\nat FlyPointOperationHistoryApiTest.lambda$historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint$12(FlyPointOperationHistoryApiTest.java:119)\n-- failure 2 --\n[List check single element] (1 failure)\n-- failure 1 --\nexpected: \"OUT\"\n but was: \"NONE\"\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:416)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-001",
        "executedAt": "2026-12-08T17:15:42"
      },
      {
        "id": 21390,
        "testId": "TC-FP-HIST-API-002",
        "title": "Надходження заднім числом перераховує наступні залишки",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:427)\n-- failure 2 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:427)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-002",
        "executedAt": "2026-12-08T17:15:21"
      },
      {
        "id": 21391,
        "testId": "TC-FP-HIST-API-003",
        "title": "Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-003",
        "executedAt": "2026-12-08T17:15:35"
      },
      {
        "id": 21392,
        "testId": "TC-FP-HIST-API-004",
        "title": "Паралельні отримання зі спільним ресурсом і різними датами",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Залишок після операції 32468] \nexpected: 3\n but was: 13.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:419)\n-- failure 2 --\n[Залишок після операції 32466] \nexpected: 13\n but was: 10.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:419)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-004",
        "executedAt": "2026-12-08T17:16:09"
      },
      {
        "id": 21393,
        "testId": "TC-FP-HIST-API-005",
        "title": "Одночасна видача понад доступний залишок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-005",
        "executedAt": "2026-12-08T17:15:31"
      },
      {
        "id": 21394,
        "testId": "TC-FP-HIST-API-006",
        "title": "Ізоляція історії за правами локацій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-006",
        "executedAt": "2026-12-08T17:15:50"
      },
      {
        "id": 21395,
        "testId": "TC-FP-HIST-API-007",
        "title": "Списання малоцінного ресурсу та скасування в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-007",
        "executedAt": "2026-12-08T17:16:02"
      },
      {
        "id": 21396,
        "testId": "TC-FP-HIST-UI-002",
        "title": "Колонки операцій і сортування за операцією",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Колонки операцій] \nExpecting actual:\n  [\"Дата\",\n    \"Ресурс\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nto contain exactly (and in same order):\n  [\"Дата операції\",\n    \"Ресурс\",\n    \"Операція\",\n    \"Кількість по операції\",\n    \"Залишок після операції\"]\nbut some elements were not found:\n  [\"Дата операції\", \"Операція\", \"Кількість по операції\", \"Залишок після операції\"]\nand others were not expected:\n  [\"Дата\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:298)\n-- failure 2 --\n[Доступне UI-сортування за операцією] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:302)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-002",
        "executedAt": "2026-12-08T17:16:49"
      },
      {
        "id": 21397,
        "testId": "TC-FP-HIST-UI-003",
        "title": "Знаки, кольори, сортування, фільтри й залишок у UI",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Кнопка сортування «Дата»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:397)\n-- failure 2 --\n[Кнопка сортування «Ресурс»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:397)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-003",
        "executedAt": "2026-12-08T17:17:00"
      }
    ]
  },
  "importResponse": {
    "runId": 536,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-FP-HIST-API-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-FP-HIST-API-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-001",
      "executionStatus": "FAIL"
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
      "testId": "TC-FP-HIST-API-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-FP-HIST-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-FP-HIST-UI-003",
      "executionStatus": "FAIL"
    }
  ]
}
```
