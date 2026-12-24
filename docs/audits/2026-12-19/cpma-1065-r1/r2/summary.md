# Execution summary

```json
{
  "results": [
    {
      "testCaseId": "TC-UI-RVW-BOM-001",
      "status": "FAIL",
      "durationMs": 10960,
      "errorMessage": "Error {\n  message='value: expected string, got undefined\n  name='Error\n  stack='Error: value: expected string, got undefined\n    at tString (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\protocol\\validatorPrimitives.js:58:9)\n    at C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\protocol\\validatorPrimitives.js:107:21\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\server\\dispatchers\\dispatcher.js:281:21)\n    at transport.onmessage (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\cli\\driver.js:52:57)\n    at Immediate._onImmediate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\protocol\\transport.js:77:34)\n    at process.processImmediate (node:internal/timers:491:21)\n}",
      "executedAt": "2026-12-19T11:47:19 EET"
    },
    {
      "testCaseId": "TC-RVW-BOM-001",
      "status": "PASS",
      "durationMs": 4286,
      "errorMessage": null,
      "executedAt": "2026-12-19T11:46:11 EET"
    },
    {
      "testCaseId": "TC-RVW-BOM-002",
      "status": "FAIL",
      "durationMs": 4877,
      "errorMessage": "[sum for resourceId=19064] \nExpecting actual:\n  0.0\nto be close to:\n  8.0\nby less than 0.001 but difference was 8.0.\n(a difference of exactly 0.001 being considered valid)",
      "executedAt": "2026-12-19T11:46:16 EET"
    },
    {
      "testCaseId": "TC-RVW-BOM-031",
      "status": "FAIL",
      "durationMs": 14173,
      "errorMessage": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting empty but was: [ResourceRelocationSumViewerResponse(resourceId=19068, resourceName=CPMA1065-2b20ebd5-unrelated_1797673584433_T1, shortName=шт, amount=0, groupedFrom=[])]\nat InventoryBomFallbackFixture.assertViewer(InventoryBomFallbackFixture.java:100)",
      "executedAt": "2026-12-19T11:46:21 EET"
    },
    {
      "testCaseId": "TC-RVW-BOM-038",
      "status": "SKIPPED",
      "durationMs": 7,
      "errorMessage": "TC-RVW-BOM-038: контроль −3 дні потребує БД (use.database=true)",
      "executedAt": "2026-12-19T11:46:46 EET"
    }
  ],
  "configurationFailures": []
}
```
