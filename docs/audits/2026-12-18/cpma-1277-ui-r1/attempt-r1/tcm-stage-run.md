# TCM run readback — http://localhost:18100

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "run": {
    "id": 441,
    "name": "AUTO CPMA-1277 UI — cpma-1277-ui-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 29,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-18T07:30:32.352811",
    "completedAt": "2026-12-18T07:30:32.412822",
    "createdAt": "2026-12-18T07:30:32.35304",
    "items": [
      {
        "id": 18735,
        "testId": "TC-DIS-COMP-UI-001",
        "title": "UI: кожна складова розбору отримує окрему збережену партію",
        "status": "FAIL",
        "actualResult": "AUTOMATION DEFECT, fixed in r2: journal CTA is a LINK, while r1 searched BUTTON. UI create was not reached. Cleanup r1 also incorrectly expected deletion of the last shift; ERP correctly rejects it. Own locations/resources were archived with GET verification. Original failure:\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-9770770841251106055\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-9770770841251106055\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-9770770841251106055\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-9770770841251106055\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-9770770841251106055\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Розбір\").setExact(true))",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-001",
        "executedAt": "2026-12-18T09:26:20"
      }
    ]
  },
  "cases": [
    {
      "id": 2013,
      "testId": "TC-DIS-COMP-UI-001",
      "title": "UI: кожна складова розбору отримує окрему збережену партію",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    }
  ]
}
```
