# TCM run readback — http://localhost:18100

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "run": {
    "id": 452,
    "name": "AUTO CPMA-1277 UI — cpma-1277-ui-lifecycle-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 29,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-18T08:11:11.141868",
    "completedAt": "2026-12-18T08:11:11.247406",
    "createdAt": "2026-12-18T08:11:11.141986",
    "items": [
      {
        "id": 18828,
        "testId": "TC-DIS-COMP-UI-001",
        "title": "UI: кожна складова розбору отримує окрему збережену партію",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-001",
        "executedAt": "2026-12-18T10:06:41"
      },
      {
        "id": 18829,
        "testId": "TC-DIS-COMP-UI-002",
        "title": "UI: редагування розбору зберігає партії та точно перераховує залишки",
        "status": "FAIL",
        "actualResult": "AUTOMATION DEFECT: stock helper truncated long resource names to 24 characters, matching multiple owned resources. UI screenshots show correct stock; mutation/UUID/API checks preceding this UI lookup passed. Fixed by exact full-name row lookup in r2. Original failure:\nError {\n  message='Error: strict mode violation: locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).filter(new Locator.FilterOptions().setHasText(\"dis-components-fb4dd41c-\")) resolved to 4 elements:\n    1) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-control-_1797581195612_T1 7 шт\"))\n    2) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-first\"))\n    3) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-input\"))\n    4) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-second-_1797581195237_T1 5.25 шт\"))\n\n  name='Error\n  stack='Error: Error: strict mode violation: locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).filter(new Locator.FilterOptions().setHasText(\"dis-components-fb4dd41c-\")) resolved to 4 elements:\n    1) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-control-_1797581195612_T1 7 шт\"))\n    2) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-first\"))\n    3) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-input\"))\n    4) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-second-_1797581195237_T1 5.25 шт\"))\n\n    at CRExecutionContext.evaluateWithArguments (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\chromium\\crExecutionContext.js:79:33)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async evaluateExpression (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\javascript.js:229:12)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\frames.js:645:22\n    at async Frame.retryWithProgressAndTimeouts (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\frames.js:934:24)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\frames.js:630:14\n    at async ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\progress.js:79:22)\n    at async FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:85)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\dispatchers\\dispatcher.js:96:14)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).filter(new Locator.FilterOptions().setHasText(\"dis-components-fb4dd41c-\")) to be visible",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-002",
        "executedAt": "2026-12-18T10:07:36"
      },
      {
        "id": 18830,
        "testId": "TC-DIS-COMP-UI-003",
        "title": "UI: видалення відредагованого розбору відновлює залишки; cancel не змінює партії",
        "status": "FAIL",
        "actualResult": "AUTOMATION DEFECT: stock helper truncated long resource names to 24 characters, matching multiple owned resources. UI screenshots show correct stock; mutation/UUID/API checks preceding this UI lookup passed. Fixed by exact full-name row lookup in r2. Original failure:\nError {\n  message='Error: strict mode violation: locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).filter(new Locator.FilterOptions().setHasText(\"dis-components-fb4dd41c-\")) resolved to 2 elements:\n    1) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-control-_1797581195612_T1 7 шт\"))\n    2) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-input\"))\n\n  name='Error\n  stack='Error: Error: strict mode violation: locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).filter(new Locator.FilterOptions().setHasText(\"dis-components-fb4dd41c-\")) resolved to 2 elements:\n    1) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-control-_1797581195612_T1 7 шт\"))\n    2) <tr data-slot=\"table-row\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50\">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(\"dis-components-fb4dd41c-input\"))\n\n    at CRExecutionContext.evaluateWithArguments (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\chromium\\crExecutionContext.js:79:33)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async evaluateExpression (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\javascript.js:229:12)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\frames.js:645:22\n    at async Frame.retryWithProgressAndTimeouts (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\frames.js:934:24)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\frames.js:630:14\n    at async ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\progress.js:79:22)\n    at async FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:85)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18390200537015930717\\package\\lib\\server\\dispatchers\\dispatcher.js:96:14)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).filter(new Locator.FilterOptions().setHasText(\"dis-components-fb4dd41c-\")) to be visible",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-003",
        "executedAt": "2026-12-18T10:07:02"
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
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 2027,
      "testId": "TC-DIS-COMP-UI-002",
      "title": "UI: редагування розбору зберігає партії та точно перераховує залишки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 2028,
      "testId": "TC-DIS-COMP-UI-003",
      "title": "UI: видалення відредагованого розбору відновлює залишки; cancel не змінює партії",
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
