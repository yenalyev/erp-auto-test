# Actual results — reassembly-r1

```json
{
  "testng": {
    "ignored": "0",
    "total": "5",
    "passed": "3",
    "failed": "2",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
    [
      "cleanupDisassembly",
      "PASS"
    ],
    [
      "cleanupDisassembly",
      "PASS"
    ]
  ],
  "results": [
    {
      "testCaseId": "TC-RVW-DIS-UI-006",
      "status": "FAIL",
      "durationMs": 12649,
      "executedAt": "2026-12-18T12:42:46",
      "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\n[B=2] \nExpecting actual:\n  \"ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус\n18.12.2026rvw-dis-54b4dd2a-production-loc_1797590525676_T1rvw-dis-54b4dd2a-recipient-loc_1797590526049_T1\nrvw-dis-54b4dd2a-assembled-B_1797590542196_T1\n2 ШТ\n\nrvw-dis-54b4dd2a-original-A_1797590541851_T1\n≈ 1 шт\nЗ РОЗБОРУ\n↳ rvw-dis-54b4dd2a-P_1797590541148_T1\n4 шт\n↳ rvw-dis-54b4dd2a-Q_1797590541511_T1\n2 шт\n\n№200264\nВ ДОРОЗІ\"\nto contain:\n  \"≈ 1,33333\" \nat ResourceViewerDisassemblyUiTest.alternativeNumbersUiKeepsFractions(ResourceViewerDisassemblyUiTest.java:86)\n-- failure 2 --\n[B=4] \nExpecting actual:\n  \"ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус\n18.12.2026rvw-dis-54b4dd2a-production-loc_1797590525676_T1rvw-dis-54b4dd2a-recipient-loc_1797590526049_T1\nrvw-dis-54b4dd2a-assembled-B_1797590542196_T1\n4 ШТ\n\nrvw-dis-54b4dd2a-original-A_1797590541851_T1\n≈ 3 шт\nЗ РОЗБОРУ\n↳ rvw-dis-54b4dd2a-P_1797590541148_T1\n8 шт\n↳ rvw-dis-54b4dd2a-Q_1797590541511_T1\n4 шт\n\n№200265\nВ ДОРОЗІ\"\nto contain:\n  \"≈ 2,66667\" \nat ResourceViewerDisassemblyUiTest.alternativeNumbersUiKeepsFractions(ResourceViewerDisassemblyUiTest.java:86)"
    },
    {
      "testCaseId": "TC-RVW-DIS-UI-005",
      "status": "PASS",
      "durationMs": 14398,
      "executedAt": "2026-12-18T12:43:01",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-014",
      "status": "FAIL",
      "durationMs": 7572,
      "executedAt": "2026-12-18T12:41:21",
      "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\n[B=2 invoice=200224] \nexpected: 1.33333\n but was: 1\nat ResourceViewerDisassemblyApiTest.alternativeNumbersExportKeepsFractions(ResourceViewerDisassemblyApiTest.java:288)\n-- failure 2 --\n[B=4 invoice=200225] \nexpected: 2.66667\n but was: 3\nat ResourceViewerDisassemblyApiTest.alternativeNumbersExportKeepsFractions(ResourceViewerDisassemblyApiTest.java:288)"
    },
    {
      "testCaseId": "TC-RVW-DIS-API-013",
      "status": "PASS",
      "durationMs": 4999,
      "executedAt": "2026-12-18T12:41:29",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RVW-DIS-API-012",
      "status": "PASS",
      "durationMs": 7728,
      "executedAt": "2026-12-18T12:41:34",
      "errorMessage": null
    }
  ]
}
```
