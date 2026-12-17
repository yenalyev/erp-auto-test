# Первинна помилка підготовки сценарію

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 333,
    "name": "AUTO Історія точки — помилка початкової підготовки сценарію екіпажу",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 44,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-16T10:38:56.802862",
    "completedAt": "2026-12-16T10:38:56.855231",
    "createdAt": "2026-12-16T10:38:56.803049",
    "items": [
      {
        "id": 18139,
        "testId": "TC-FP-HIST-API-015",
        "title": "Списання Файти від прикріпленого екіпажу входить у повну денну історію точки",
        "status": "FAIL",
        "actualResult": "TEST_SETUP_INVALID: початкова спроба звичайної видачі від екіпажу з нульовим власним запасом; перевірка історії не виконана. Виправлений сценарій використовує штатне списання Файти з запасу точки. Це не доказ дефекту історії. \n              Fixture setup critical failure: Send relocation (status=400, body={\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для fp-history-crew-daily-_1797416998578_T1\"]}]}, request=Request method: POST Request URI: https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false Proxy: <none> Request params: <none> Query params: <none> Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: { \"description\": \"Іграшки, Для автомобілів & Прикраси\", \"items\": [ { \"resourceId\": 18356, \"amount\": 7.0, \"batchUuid\": null, \"version\": null, \"batches\": [ ] } ], \"senderId\": 17189, \"recipientId\": 17186, \"date\": \"2026-12-16\", \"sendingPersonName\": \"Test Sender\", \"sendingPersonRank\": \"Сержант\", \"receivingPersonName\": \"Test Receiver\", \"receivingPersonRank\": \"Лейтенант\" })\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-015",
        "executedAt": "2026-12-16T12:29:56"
      }
    ]
  },
  "importResponse": {
    "runId": 333,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-FP-HIST-API-015",
      "executionStatus": "FAIL"
    }
  ]
}
```
