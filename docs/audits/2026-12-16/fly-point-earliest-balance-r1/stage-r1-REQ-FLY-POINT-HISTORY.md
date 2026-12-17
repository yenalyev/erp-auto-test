# stage r1-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 328,
    "name": "AUTO Історія операцій точки — dev — fp-earliest-dev-20261216-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 44,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-16T10:06:35.065757",
    "completedAt": "2026-12-16T10:06:36.163155",
    "createdAt": "2026-12-16T10:06:35.066125",
    "items": [
      {
        "id": 18084,
        "testId": "TC-FP-HIST-API-001",
        "title": "Надходження, видача, надзвичайна подія та інвентаризація в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-001",
        "executedAt": "2026-12-16T11:56:09"
      },
      {
        "id": 18085,
        "testId": "TC-FP-HIST-API-002",
        "title": "Надходження заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-002",
        "executedAt": "2026-12-16T11:54:05"
      },
      {
        "id": 18086,
        "testId": "TC-FP-HIST-API-003",
        "title": "Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-003",
        "executedAt": "2026-12-16T11:56:03"
      },
      {
        "id": 18087,
        "testId": "TC-FP-HIST-API-004",
        "title": "Паралельні отримання зі спільним ресурсом і різними датами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-004",
        "executedAt": "2026-12-16T11:59:05"
      },
      {
        "id": 18088,
        "testId": "TC-FP-HIST-API-005",
        "title": "Одночасна видача понад доступний залишок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-005",
        "executedAt": "2026-12-16T11:55:10"
      },
      {
        "id": 18089,
        "testId": "TC-FP-HIST-API-006",
        "title": "Ізоляція історії за правами локацій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-006",
        "executedAt": "2026-12-16T11:56:21"
      },
      {
        "id": 18090,
        "testId": "TC-FP-HIST-API-007",
        "title": "Списання малоцінного ресурсу та скасування в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-007",
        "executedAt": "2026-12-16T11:56:32"
      },
      {
        "id": 18091,
        "testId": "TC-FP-HIST-API-008",
        "title": "Видача заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-008",
        "executedAt": "2026-12-16T11:52:59"
      },
      {
        "id": 18092,
        "testId": "TC-FP-HIST-API-009",
        "title": "Надзвичайна подія безпосередньо на точці та скасування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-009",
        "executedAt": "2026-12-16T11:56:16"
      },
      {
        "id": 18093,
        "testId": "TC-FP-HIST-API-010",
        "title": "Проведене списання Файти відображається в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-010",
        "executedAt": "2026-12-16T11:55:03"
      },
      {
        "id": 18094,
        "testId": "TC-FP-HIST-API-011",
        "title": "Денні залишки: формула 15+20−7=28 і перенесення на наступний день",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-011",
        "executedAt": "2026-12-16T11:55:14"
      },
      {
        "id": 18095,
        "testId": "TC-FP-HIST-API-012",
        "title": "Найраніше надходження заднім числом без знімка: послідовний контроль",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-012",
        "executedAt": "2026-12-16T11:58:04"
      },
      {
        "id": 18096,
        "testId": "TC-FP-HIST-API-013",
        "title": "Кілька рухів найранішого дня без знімка та приховані фільтром сусіди",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-013",
        "executedAt": "2026-12-16T11:56:37"
      },
      {
        "id": 18097,
        "testId": "TC-FP-HIST-API-014",
        "title": "Початковий знімок і кілька рухів найранішого дня з фільтрами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-014",
        "executedAt": "2026-12-16T11:57:05"
      },
      {
        "id": 18098,
        "testId": "TC-FP-HIST-UI-002",
        "title": "Колонки операцій і сортування за операцією",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Колонки операцій] \nExpecting actual:\n  [\"Дата\",\n    \"Ресурс\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nto contain exactly (and in same order):\n  [\"Дата операції\",\n    \"Ресурс\",\n    \"Операція\",\n    \"Кількість по операції\",\n    \"Залишок після операції\"]\nbut some elements were not found:\n  [\"Дата операції\", \"Операція\", \"Кількість по операції\", \"Залишок після операції\"]\nand others were not expected:\n  [\"Дата\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:306)\n-- failure 2 --\n[Доступне UI-сортування за операцією] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:310)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-002",
        "executedAt": "2026-12-16T12:01:00"
      },
      {
        "id": 18099,
        "testId": "TC-FP-HIST-UI-003",
        "title": "Знаки, кольори, сортування, фільтри й залишок у UI",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Кнопка сортування «Дата»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:405)\n-- failure 2 --\n[Кнопка сортування «Ресурс»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:405)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-003",
        "executedAt": "2026-12-16T12:01:09"
      },
      {
        "id": 18100,
        "testId": "TC-FP-HIST-UI-004",
        "title": "Денний підсумок у вкладці історії узгоджений з деталями операцій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-004",
        "executedAt": "2026-12-16T12:01:48"
      },
      {
        "id": 18101,
        "testId": "TC-FP-HIST-UI-005",
        "title": "Найраніший день без знімка: деталі, денні кінці й UI-фільтри",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-005",
        "executedAt": "2026-12-16T12:02:14"
      },
      {
        "id": 18102,
        "testId": "TC-UI-FLY-POINTS-005",
        "title": "Картка точки відкриває її дані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-FLY-POINTS-005",
        "executedAt": "2026-12-16T12:03:14"
      },
      {
        "id": 18103,
        "testId": "TC-UI-FLY-POINTS-006",
        "title": "Таблиця залишків вибраної точки після переходу з історії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-FLY-POINTS-006",
        "executedAt": "2026-12-16T12:03:20"
      }
    ]
  },
  "importResponse": {
    "runId": 328,
    "matched": 20,
    "created": 20,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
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
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-FP-HIST-UI-003",
      "executionStatus": "FAIL"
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
  ]
}
```
