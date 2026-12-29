# Stage TCM · архів імпортованих результатів

Усі пакети вже імпортовано. [Підтвердження та ідентифікатори прогонів](stage-repair.md).

Проєкт 1, REQ-REM-DATE, feature 231. Перечитати вимогу й кейси перед записом. Використовувати бізнес-ключі AC і TC з [перевіреного переліку](prod-actual.md), без числових ID production. Для імпорту прогонів підставити featureId stage. Не повторювати вже збережені remoteRunId.

## migration

```json
{
  "remoteRunId": "v257-pg17-20261229-r1",
  "runName": "V257 → V282/V283 · PostgreSQL 17",
  "environment": "local",
  "suite": "stock-snapshot-repair",
  "results": [
    {
      "testCaseId": "TC-REM-DATE-MIG-001",
      "status": "PASS",
      "executedAt": "2026-12-29T11:33:50",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\migration.md"
    }
  ]
}
```

## dev2

```json
{
  "remoteRunId": "stock-v257-20261229-dev2",
  "runName": "V257 · історія й експорт",
  "environment": "dev",
  "suite": "remainder-export-date",
  "results": [
    {
      "testCaseId": "TC-REM-DATE-UI-003",
      "status": "PASS",
      "durationMs": 3129,
      "executedAt": "2026-12-29T11:38:44",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-007",
      "status": "FAIL",
      "durationMs": 466,
      "executedAt": "2026-12-29T11:38:47",
      "errorMessage": "Тестова передумова: три пари мають перекриття інтервалів. Повторна звірка у dev3.",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-002",
      "status": "PASS",
      "durationMs": 3810,
      "executedAt": "2026-12-29T11:38:48",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-008",
      "status": "FAIL",
      "durationMs": 12909,
      "executedAt": "2026-12-29T11:38:52",
      "errorMessage": "Тестова передумова: три пари мають перекриття інтервалів. Повторна звірка у dev3.",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-005",
      "status": "PASS",
      "durationMs": 10335,
      "executedAt": "2026-12-29T11:39:06",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-001",
      "status": "PASS",
      "durationMs": 3457,
      "executedAt": "2026-12-29T11:39:17",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-004",
      "status": "PASS",
      "durationMs": 9941,
      "executedAt": "2026-12-29T11:39:21",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-006",
      "status": "PASS",
      "durationMs": 10684,
      "executedAt": "2026-12-29T11:39:32",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-006",
      "status": "FAIL",
      "durationMs": 1299,
      "executedAt": "2026-12-29T11:37:32",
      "errorMessage": "Тестова передумова: три пари мають перекриття інтервалів. Повторна звірка у dev3.",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-003",
      "status": "PASS",
      "durationMs": 4908,
      "executedAt": "2026-12-29T11:37:33",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-007",
      "status": "FAIL",
      "durationMs": 469,
      "executedAt": "2026-12-29T11:37:38",
      "errorMessage": "Тестова передумова: три пари мають перекриття інтервалів. Повторна звірка у dev3.",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-004",
      "status": "PASS",
      "durationMs": 19402,
      "executedAt": "2026-12-29T11:37:39",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-001",
      "status": "PASS",
      "durationMs": 32469,
      "executedAt": "2026-12-29T11:37:58",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-002",
      "status": "FAIL",
      "durationMs": 1222,
      "executedAt": "2026-12-29T11:38:42",
      "errorMessage": "HTTP 500 замість 400 для 2026-02-30, 01.09.2026, not-a-date, 2026-09-01T00:00:00Z.",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-005",
      "status": "FAIL",
      "durationMs": 445,
      "executedAt": "2026-12-29T11:38:43",
      "errorMessage": "Тестова передумова: три пари мають перекриття інтервалів. Повторна звірка у dev3.",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev2.md"
    }
  ]
}
```

## dev3

```json
{
  "remoteRunId": "stock-v257-20261229-dev3",
  "runName": "V257 · повторна звірка після агрегації інтервалів",
  "environment": "dev",
  "suite": "remainder-export-date",
  "results": [
    {
      "testCaseId": "TC-REM-DATE-UI-007",
      "status": "PASS",
      "durationMs": 5225,
      "executedAt": "2026-12-29T11:40:57",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev3.md"
    },
    {
      "testCaseId": "TC-REM-DATE-UI-008",
      "status": "PASS",
      "durationMs": 5150,
      "executedAt": "2026-12-29T11:41:02",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev3.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-006",
      "status": "FAIL",
      "durationMs": 23490,
      "executedAt": "2026-12-29T11:40:29",
      "errorMessage": "Розбіжності кількостей або дублікати. docs\\audits\\2026-12-29\\stock-v257-r1\\dev3.md",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev3.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-007",
      "status": "PASS",
      "durationMs": 2852,
      "executedAt": "2026-12-29T11:40:53",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev3.md"
    },
    {
      "testCaseId": "TC-REM-DATE-API-005",
      "status": "PASS",
      "durationMs": 1232,
      "executedAt": "2026-12-29T11:40:55",
      "errorMessage": null,
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\dev3.md"
    }
  ]
}
```

## migration2

```json
{
  "remoteRunId": "v257-pg17-20261229-r2",
  "runName": "V257 → V282/V283 · одночасні поправки · PostgreSQL 17",
  "environment": "local",
  "suite": "stock-snapshot-repair",
  "results": [
    {
      "testCaseId": "TC-REM-DATE-MIG-001",
      "status": "PASS",
      "executedAt": "2026-12-29T11:42:38",
      "comment": "docs\\audits\\2026-12-29\\stock-v257-r1\\migration2.md"
    }
  ]
}
```
