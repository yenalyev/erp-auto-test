# TCM import payload

```json
{
  "projectId": 1,
  "remoteRunId": "cpma-1259-dev-20261218-r2",
  "environment": "dev",
  "suite": "supplier-invoices",
  "runName": "CPMA-1259 — документообіг накладних — dev",
  "buildName": "cpma-1259-dev-20261218-r2",
  "results": [
    {
      "testCaseId": "TC-SIF-UI-006",
      "status": "PASS",
      "durationMs": 26507,
      "errorMessage": null,
      "executedAt": "2026-12-18T10:05:17"
    },
    {
      "testCaseId": "TC-SIF-UI-004",
      "status": "FAIL",
      "durationMs": 12381,
      "errorMessage": "Error {\n  message='Error: Not an input element\n  name='Error\n  stack='Error: Error: Not an input element\n    at CRExecutionContext.evaluateWithArguments (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\chromium\\crExecutionContext.js:79:33)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async evaluateExpression (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\javascript.js:229:12)\n    at async Frame._expectInternal (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1344:9)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1271:18\n    at async ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\progress.js:79:22)\n    at async Frame._expectImpl (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1270:31)\n    at async Frame.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1241:20)\n    at async FrameDispatcher.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\dispatchers\\frameDispatcher.js:281:20)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n}\nCall log:\n-   - Locator.expect with timeout 5000ms\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-create-invoice-date\\\"]\")",
      "executedAt": "2026-12-18T10:05:56"
    },
    {
      "testCaseId": "TC-SIF-UI-002",
      "status": "PASS",
      "durationMs": 17665,
      "errorMessage": null,
      "executedAt": "2026-12-18T10:06:21"
    }
  ]
}
```
