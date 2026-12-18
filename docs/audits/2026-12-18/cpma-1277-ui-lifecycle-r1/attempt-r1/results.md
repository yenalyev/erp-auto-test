# UI execution — cpma-1277-ui-lifecycle-dev-r1

TestNG: `{'passed': '1', 'failed': '2', 'skipped': '0'}`.

Configuration: `[('globalSetup', 'PASS'), ('baseTestClassSetup', 'PASS'), ('arrange', 'PASS'), ('testSetup', 'PASS'), ('cleanupMethodRecords', 'PASS'), ('uiTestTeardown', 'PASS'), ('testTeardown', 'PASS'), ('testSetup', 'PASS'), ('cleanupMethodRecords', 'PASS'), ('uiTestTeardown', 'PASS'), ('testTeardown', 'PASS'), ('testSetup', 'PASS'), ('cleanupMethodRecords', 'PASS'), ('uiTestTeardown', 'PASS'), ('testTeardown', 'PASS'), ('cleanup', 'PASS'), ('classTeardown', 'PASS'), ('globalTeardown', 'PASS')]`.

## TC-DIS-COMP-UI-001 — PASS

## TC-DIS-COMP-UI-003 — FAIL

```text
Error {
  message='Error: strict mode violation: locator("table").filter(new Locator.FilterOptions().setHas(locator("thead th").filter(new Locator.FilterOptions().setHasText("Ресурс")))).locator("tbody tr").filter(new Locator.FilterOptions().setHas(locator("td:nth-child(2)"))).filter(new Locator.FilterOptions().setHasText("dis-components-fb4dd41c-")) resolved to 2 elements:
    1) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-control-_1797581195612_T1 7 шт"))
    2) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-input"))

  name='Error
  stack='Error: Error: strict mode violation: locator("table").filter(new Locator.FilterOptions().setHas(locator("thead th").filter(new Locator.FilterOptions().setHasText("Ресурс")))).locator("tbody tr").filter(new Locator.FilterOptions().setHas(locator("td:nth-child(2)"))).filter(new Locator.FilterOptions().setHasText("dis-components-fb4dd41c-")) resolved to 2 elements:
    1) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-control-_1797581195612_T1 7 шт"))
    2) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-input"))

    at CRExecutionContext.evaluateWithArguments (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\chromium\crExecutionContext.js:79:33)
    at async LongStandingScope._race (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\utils\manualPromise.js:96:14)
    at async evaluateExpression (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\javascript.js:229:12)
    at async C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\frames.js:645:22
    at async Frame.retryWithProgressAndTimeouts (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\frames.js:934:24)
    at async C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\frames.js:630:14
    at async ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\progress.js:79:22)
    at async FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\dispatchers\frameDispatcher.js:107:85)
    at async LongStandingScope._race (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\utils\manualPromise.js:96:14)
    at async FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\dispatchers\dispatcher.js:96:14)
}
Call log:
-   - waiting for locator("table").filter(new Locator.FilterOptions().setHas(locator("thead th").filter(new Locator.FilterOptions().setHasText("Ресурс")))).locator("tbody tr").filter(new Locator.FilterOptions().setHas(locator("td:nth-child(2)"))).filter(new Locator.FilterOptions().setHasText("dis-components-fb4dd41c-")) to be visible
```

## TC-DIS-COMP-UI-002 — FAIL

```text
Error {
  message='Error: strict mode violation: locator("table").filter(new Locator.FilterOptions().setHas(locator("thead th").filter(new Locator.FilterOptions().setHasText("Ресурс")))).locator("tbody tr").filter(new Locator.FilterOptions().setHas(locator("td:nth-child(2)"))).filter(new Locator.FilterOptions().setHasText("dis-components-fb4dd41c-")) resolved to 4 elements:
    1) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-control-_1797581195612_T1 7 шт"))
    2) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-first"))
    3) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-input"))
    4) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-second-_1797581195237_T1 5.25 шт"))

  name='Error
  stack='Error: Error: strict mode violation: locator("table").filter(new Locator.FilterOptions().setHas(locator("thead th").filter(new Locator.FilterOptions().setHasText("Ресурс")))).locator("tbody tr").filter(new Locator.FilterOptions().setHas(locator("td:nth-child(2)"))).filter(new Locator.FilterOptions().setHasText("dis-components-fb4dd41c-")) resolved to 4 elements:
    1) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-control-_1797581195612_T1 7 шт"))
    2) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-first"))
    3) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-white">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-input"))
    4) <tr data-slot="table-row" class="data-[state=selected]:bg-muted border-b transition-colors hover:bg-blue-50 bg-gray-50">…</tr> aka getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("dis-components-fb4dd41c-second-_1797581195237_T1 5.25 шт"))

    at CRExecutionContext.evaluateWithArguments (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\chromium\crExecutionContext.js:79:33)
    at async LongStandingScope._race (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\utils\manualPromise.js:96:14)
    at async evaluateExpression (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\javascript.js:229:12)
    at async C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\frames.js:645:22
    at async Frame.retryWithProgressAndTimeouts (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\frames.js:934:24)
    at async C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\frames.js:630:14
    at async ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\progress.js:79:22)
    at async FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\dispatchers\frameDispatcher.js:107:85)
    at async LongStandingScope._race (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\utils\manualPromise.js:96:14)
    at async FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-18390200537015930717\package\lib\server\dispatchers\dispatcher.js:96:14)
}
Call log:
-   - waiting for locator("table").filter(new Locator.FilterOptions().setHas(locator("thead th").filter(new Locator.FilterOptions().setHasText("Ресурс")))).locator("tbody tr").filter(new Locator.FilterOptions().setHas(locator("td:nth-child(2)"))).filter(new Locator.FilterOptions().setHasText("dis-components-fb4dd41c-")) to be visible
```

[Screenshots and evidence](evidence.md)

Framework: `{'passed': '193', 'failed': '0', 'skipped': '0'}`.

RegressionSuiteCompletenessTest: `[('allRunnableErpTestsAreRegisteredInRegressionSuite', 'PASS')]`.
