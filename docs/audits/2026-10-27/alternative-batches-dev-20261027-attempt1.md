# alternative-batches-dev-20261027-attempt1

ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.

## TC-PROD-ALT-DAY-UI-002 — FAIL

`secondProductionAllowsAnotherAlternative`

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\progress.js:75:26)
    at Frame.selectOption (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\frames.js:1193:23)
    at FrameDispatcher.selectOption (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\frameDispatcher.js:243:33)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("label").filter(new Locator.FilterOptions().setHasText("Тех. карта")).locator("xpath=following-sibling::select[1]").first()
-     - locator resolved to <select disabled class="↵          w-full px-2.5 py-1 h-8 rounded-[6px]  border border-gray-200↵          focus:ring-2 focus:ring-blue-500 outline-none transition-all↵          bg-gray-100 cursor-not-allowed opacity-80↵        ">…</select>
-   - attempting select option action
-     2 × waiting for element to be visible and enabled
-       - element is not enabled
-     - retrying select option action
-     - waiting 20ms
-     2 × waiting for element to be visible and enabled
-       - element is not enabled
-     - retrying select option action
-       - waiting 100ms
-     58 × waiting for element to be visible and enabled
-        - element is not enabled
-      - retrying select option action
-        - waiting 500ms

```

- [TC-PROD-ALT-DAY-UI-002 - failure](alternative-batches-dev-20261027-attempt1-evidence/c2f5a08a-4e40-4c4d-8d4a-632157915ebe-attachment.png)

## TC-PROD-ALT-DAY-API-001 — PASS

`differentRecipesAndRepeatOnSameDay`


## TC-PROD-ALT-DAY-API-002 — PASS

`conflictingBulkIsAtomic`


## TC-PROD-ALT-DAY-UI-003 — FAIL

`eitherGroupChangesAutomaticBatch`

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\progress.js:75:26)
    at Frame.selectOption (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\frames.js:1193:23)
    at FrameDispatcher.selectOption (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\frameDispatcher.js:243:33)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("label").filter(new Locator.FilterOptions().setHasText("Тех. карта")).locator("xpath=following-sibling::select[1]").first()
-     - locator resolved to <select disabled class="↵          w-full px-2.5 py-1 h-8 rounded-[6px]  border border-gray-200↵          focus:ring-2 focus:ring-blue-500 outline-none transition-all↵          bg-gray-100 cursor-not-allowed opacity-80↵        ">…</select>
-   - attempting select option action
-     2 × waiting for element to be visible and enabled
-       - element is not enabled
-     - retrying select option action
-     - waiting 20ms
-     2 × waiting for element to be visible and enabled
-       - element is not enabled
-     - retrying select option action
-       - waiting 100ms
-     59 × waiting for element to be visible and enabled
-        - element is not enabled
-      - retrying select option action
-        - waiting 500ms

```

- [TC-PROD-ALT-DAY-UI-003 - failure](alternative-batches-dev-20261027-attempt1-evidence/7b025765-fdd4-4974-ab06-a86c4d0eaea6-attachment.png)

## TC-PROD-ALT-DAY-UI-001 — FAIL

`changingAlternativeChangesAutomaticBatch`

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\progress.js:75:26)
    at Frame.selectOption (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\frames.js:1193:23)
    at FrameDispatcher.selectOption (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\frameDispatcher.js:243:33)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-7214393336053532900\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("label").filter(new Locator.FilterOptions().setHasText("Тех. карта")).locator("xpath=following-sibling::select[1]").first()
-     - locator resolved to <select disabled class="↵          w-full px-2.5 py-1 h-8 rounded-[6px]  border border-gray-200↵          focus:ring-2 focus:ring-blue-500 outline-none transition-all↵          bg-gray-100 cursor-not-allowed opacity-80↵        ">…</select>
-   - attempting select option action
-     2 × waiting for element to be visible and enabled
-       - element is not enabled
-     - retrying select option action
-     - waiting 20ms
-     2 × waiting for element to be visible and enabled
-       - element is not enabled
-     - retrying select option action
-       - waiting 100ms
-     59 × waiting for element to be visible and enabled
-        - element is not enabled
-      - retrying select option action
-        - waiting 500ms

```

- [TC-PROD-ALT-DAY-UI-001 - failure](alternative-batches-dev-20261027-attempt1-evidence/95bf127d-ace6-4b04-b325-f6653efbe0b7-attachment.png)

## TC-PROD-ALT-DAY-API-003 — PASS

`foreignLocationIsForbidden`


## Підсумок

{'FAIL': 3, 'PASS': 3}

Configuration failures: 2.

- cleanupFixture: [Fixture cleanup] 
Expecting empty but was: ["resource 6097: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6098: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6099: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6100: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6101: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6102: 
Expecting actual:
  400
to be between:
  [200, 299]
"]

- cleanupFixture: [Fixture cleanup] 
Expecting empty but was: ["resource 6104: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6105: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6106: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6107: 
Expecting actual:
  400
to be between:
  [200, 299]
",
    "resource 6108: 
Expecting actual:
  400
to be between:
  [200, 299]
"]

- [Alternative batch cleanup](alternative-batches-dev-20261027-attempt1-evidence/0f5f42c9-a78c-480c-aaff-d5f8fa423a54-attachment.txt)
- [Alternative batch cleanup](alternative-batches-dev-20261027-attempt1-evidence/8ac5296b-b8bf-42db-bb60-13a068d5888d-attachment.txt)
## TCM import

```json
{
  "projectId": 1,
  "featureId": 118,
  "environment": "dev",
  "remoteRunId": "alternative-batches-dev-20261027-attempt1",
  "runName": "Виготовлення за день: альтернативні групи та автоматична партія",
  "suite": "production-alternative-batches",
  "buildName": "Maven / erp-auto-test",
  "results": [
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-002",
      "status": "FAIL",
      "durationMs": 37811,
      "executedAt": "2026-10-27T15:29:43",
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\progress.js:75:26)\n    at Frame.selectOption (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\frames.js:1193:23)\n    at FrameDispatcher.selectOption (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\frameDispatcher.js:243:33)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"label\").filter(new Locator.FilterOptions().setHasText(\"Тех. карта\")).locator(\"xpath=following-sibling::select[1]\").first()\n-     - locator resolved to <select disabled class=\"↵          w-full px-2.5 py-1 h-8 rounded-[6px]  border border-gray-200↵          focus:ring-2 focus:ring-blue-500 outline-none transition-all↵          bg-gray-100 cursor-not-allowed opacity-80↵        \">…</select>\n-   - attempting select option action\n-     2 × waiting for element to be visible and enabled\n-       - element is not enabled\n-     - retrying select option action\n-     - waiting 20ms\n-     2 × waiting for element to be visible and enabled\n-       - element is not enabled\n-     - retrying select option action\n-       - waiting 100ms\n-     58 × waiting for element to be visible and enabled\n-        - element is not enabled\n-      - retrying select option action\n-        - waiting 500ms\n"
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-001",
      "status": "PASS",
      "durationMs": 28778,
      "executedAt": "2026-10-27T15:27:06",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-002",
      "status": "PASS",
      "durationMs": 17369,
      "executedAt": "2026-10-27T15:26:47",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-003",
      "status": "FAIL",
      "durationMs": 33102,
      "executedAt": "2026-10-27T15:29:09",
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\progress.js:75:26)\n    at Frame.selectOption (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\frames.js:1193:23)\n    at FrameDispatcher.selectOption (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\frameDispatcher.js:243:33)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"label\").filter(new Locator.FilterOptions().setHasText(\"Тех. карта\")).locator(\"xpath=following-sibling::select[1]\").first()\n-     - locator resolved to <select disabled class=\"↵          w-full px-2.5 py-1 h-8 rounded-[6px]  border border-gray-200↵          focus:ring-2 focus:ring-blue-500 outline-none transition-all↵          bg-gray-100 cursor-not-allowed opacity-80↵        \">…</select>\n-   - attempting select option action\n-     2 × waiting for element to be visible and enabled\n-       - element is not enabled\n-     - retrying select option action\n-     - waiting 20ms\n-     2 × waiting for element to be visible and enabled\n-       - element is not enabled\n-     - retrying select option action\n-       - waiting 100ms\n-     59 × waiting for element to be visible and enabled\n-        - element is not enabled\n-      - retrying select option action\n-        - waiting 500ms\n"
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-001",
      "status": "FAIL",
      "durationMs": 34133,
      "executedAt": "2026-10-27T15:28:35",
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\progress.js:75:26)\n    at Frame.selectOption (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\frames.js:1193:23)\n    at FrameDispatcher.selectOption (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\frameDispatcher.js:243:33)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7214393336053532900\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"label\").filter(new Locator.FilterOptions().setHasText(\"Тех. карта\")).locator(\"xpath=following-sibling::select[1]\").first()\n-     - locator resolved to <select disabled class=\"↵          w-full px-2.5 py-1 h-8 rounded-[6px]  border border-gray-200↵          focus:ring-2 focus:ring-blue-500 outline-none transition-all↵          bg-gray-100 cursor-not-allowed opacity-80↵        \">…</select>\n-   - attempting select option action\n-     2 × waiting for element to be visible and enabled\n-       - element is not enabled\n-     - retrying select option action\n-     - waiting 20ms\n-     2 × waiting for element to be visible and enabled\n-       - element is not enabled\n-     - retrying select option action\n-       - waiting 100ms\n-     59 × waiting for element to be visible and enabled\n-        - element is not enabled\n-      - retrying select option action\n-        - waiting 500ms\n"
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-003",
      "status": "PASS",
      "durationMs": 15243,
      "executedAt": "2026-10-27T15:27:40",
      "errorMessage": null
    }
  ]
}
```
