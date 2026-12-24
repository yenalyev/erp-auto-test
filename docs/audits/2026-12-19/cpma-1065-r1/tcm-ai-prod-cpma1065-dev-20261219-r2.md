# TCM readback

```json
{
  "id": 826,
  "name": "AUTO CPMA-1065 r2",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 141,
  "testPlanName": "AUTO TP REQ-RVW-BOM",
  "startedAt": "2026-12-19T09:50:32.098149",
  "completedAt": "2026-12-19T09:50:32.328297",
  "createdAt": "2026-12-19T09:50:32.09825",
  "items": [
    {
      "id": 23051,
      "testId": "TC-RVW-BOM-001",
      "title": "Пряме переміщення відстежуваного ресурсу",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-001",
      "executedAt": "2026-12-19T11:46:11"
    },
    {
      "id": 23052,
      "testId": "TC-RVW-BOM-002",
      "title": "Переміщення продукту власного виробництва",
      "status": "FAIL",
      "actualResult": "[sum for resourceId=19064] \nExpecting actual:\n  0.0\nto be close to:\n  8.0\nby less than 0.001 but difference was 8.0.\n(a difference of exactly 0.001 being considered valid)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-002",
      "executedAt": "2026-12-19T11:46:16"
    },
    {
      "id": 23053,
      "testId": "TC-RVW-BOM-031",
      "title": "Інвентаризаційна партія: техкарта раніше того самого дня",
      "status": "FAIL",
      "actualResult": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting empty but was: [ResourceRelocationSumViewerResponse(resourceId=19068, resourceName=CPMA1065-2b20ebd5-unrelated_1797673584433_T1, shortName=шт, amount=0, groupedFrom=[])]\nat InventoryBomFallbackFixture.assertViewer(InventoryBomFallbackFixture.java:100)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-031",
      "executedAt": "2026-12-19T11:46:21"
    },
    {
      "id": 23054,
      "testId": "TC-RVW-BOM-038",
      "title": "Інвентаризаційна партія: контроль техкарти на три дні раніше",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-038",
      "executedAt": "2026-12-19T11:46:46"
    },
    {
      "id": 23055,
      "testId": "TC-UI-RVW-BOM-001",
      "title": "UI: пошук B у видачі інвентаризаційної A з картою того самого дня",
      "status": "FAIL",
      "actualResult": "Error {\n  message='value: expected string, got undefined\n  name='Error\n  stack='Error: value: expected string, got undefined\n    at tString (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\protocol\\validatorPrimitives.js:58:9)\n    at C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\protocol\\validatorPrimitives.js:107:21\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\server\\dispatchers\\dispatcher.js:281:21)\n    at transport.onmessage (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\cli\\driver.js:52:57)\n    at Immediate._onImmediate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1287182015033243548\\package\\lib\\protocol\\transport.js:77:34)\n    at process.processImmediate (node:internal/timers:491:21)\n}",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-UI-RVW-BOM-001",
      "executedAt": "2026-12-19T11:47:19"
    }
  ]
}
```
