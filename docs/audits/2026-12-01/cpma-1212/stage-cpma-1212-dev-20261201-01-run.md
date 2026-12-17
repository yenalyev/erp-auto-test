# Звірка TCM

~~~json
{
  "featureDbId": 120,
  "runId": 134,
  "results": [
    {
      "testCaseId": "TC-MFG-ADJ-API-004",
      "status": "FAIL",
      "durationMs": 6076,
      "errorMessage": "Два клієнтські запити перекрилися та отримали 200 і 409. Початковий тест вимагав два 200. Ретест 02 перевірив захист від часткового збереження та один успішний повтор після контрольованого 409.\nTestNG: Expected size: 2 but was: 1 in:\n[17159L]"
    },
    {
      "testCaseId": "TC-MFG-ADJ-API-003",
      "status": "PASS",
      "durationMs": 17350,
      "errorMessage": null
    },
    {
      "testCaseId": "TC-MFG-ADJ-API-001",
      "status": "PASS",
      "durationMs": 8685,
      "errorMessage": null
    },
    {
      "testCaseId": "TC-MFG-ADJ-API-002",
      "status": "PASS",
      "durationMs": 7183,
      "errorMessage": null
    },
    {
      "testCaseId": "TC-MFG-ADJ-UI-001",
      "status": "FAIL",
      "durationMs": 47806,
      "errorMessage": "Натискання до завершення підстановки автопартій не надіслало POST. Видалення останньої зміни повернуло 400 і перекрило первинний тайм-аут.\nTestNG: Expecting actual:\n  400\nto be in:\n  [200, 204]"
    }
  ],
  "endpoint": "http://localhost:18100"
}
~~~
