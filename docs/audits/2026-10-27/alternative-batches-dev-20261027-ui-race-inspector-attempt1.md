# alternative-batches-dev-20261027-ui-race-inspector-attempt1

ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.

## TC-PROD-ALT-DAY-UI-004 — FAIL

`twoOpenFormsSaveDifferentRecipesConcurrently`

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByLabel("Номер партії", new Page.GetByLabelOptions().setExact(true)) to be visible

```

- [TC-PROD-ALT-DAY-UI-004 — form A, shared automatic batch 27.10.2026-6181-3](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/84afcda0-807d-45ab-8c6d-ee052e511fff-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — form B, shared automatic batch 27.10.2026-6181-3](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/06679858-6407-43dd-8d85-c11564524fc1-attachment.png)
- [Concurrent UI production requests and overlap](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/f785e5a6-f44e-424a-99c1-2d7144536a22-attachment.txt)
- [TC-PROD-ALT-DAY-UI-004 — first tab after concurrent Save](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/83155a98-5507-4e67-8b43-6f2a87c1a762-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — second tab after concurrent Save](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/340ceec2-79f2-47d7-9d5b-e4f266d10f2b-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — winner in production journal](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/2ac89fd8-f9a6-470d-ac0b-09025bdc5477-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 — visible conflict on losing form](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/794ab142-43f4-486e-b88a-efe127bbc0f3-attachment.png)
- [TC-PROD-ALT-DAY-UI-004 - failure](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/68caae0f-ca3e-4b5a-9e12-2c7b2d6751f6-attachment.png)

## TC-PROD-ALT-DAY-UI-005 — FAIL

`batchInspectorSeparatesAlternativeRecipes`

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-3235136571770741829\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByLabel("Номер партії", new Page.GetByLabelOptions().setExact(true)) to be visible

```

- [TC-PROD-ALT-DAY-UI-005 — recipe 0, group 0 available](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/76d0cb5a-740b-46a7-8bb0-2d0e4cd494f9-attachment.png)
- [TC-PROD-ALT-DAY-UI-005 — recipe 0, group 1 available](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/a152fc79-656d-4974-88db-309356884059-attachment.png)
- [TC-PROD-ALT-DAY-UI-005 — recipe 0, automatic batch 27.10.2026-6181-1](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/f2eed2c4-21e1-4bd8-b058-8cd5b48c9766-attachment.png)
- [TC-PROD-ALT-DAY-UI-005 — recipe 1, group 0 available](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/5a32d27a-f20d-4c66-911e-79cc838922ba-attachment.png)
- [TC-PROD-ALT-DAY-UI-005 — recipe 1, group 1 available](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/5e7b5870-e7fe-46fe-95a3-94736c328cad-attachment.png)
- [TC-PROD-ALT-DAY-UI-005 — recipe 1, automatic batch 27.10.2026-6181-2](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/bd27f5d2-7e77-4c15-b54a-8589c141b46a-attachment.png)
- [TC-PROD-ALT-DAY-UI-005 - failure](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/758e9721-c59b-42b6-8760-2f1e157690ac-attachment.png)
- [TC-PROD-ALT-DAY-UI-005 — batch comparison](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/18e66285-9489-4ceb-a99e-e33e923c7d6c-attachment.txt)
- [TC-PROD-ALT-DAY-UI-005 — batch comparison](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/510ef958-a651-4daf-aa9e-8f4ccbe98f7c-attachment.txt)

## Підсумок

{'FAIL': 2}

Configuration failures: 0.

- [Alternative batch cleanup](alternative-batches-dev-20261027-ui-race-inspector-attempt1-evidence/126daaac-8a67-4d48-b13e-428d34ee5c20-attachment.txt)
## TCM import

```json
{
  "projectId": 1,
  "featureId": 118,
  "environment": "dev",
  "remoteRunId": "alternative-batches-dev-20261027-ui-race-inspector-attempt1",
  "runName": "Виготовлення за день: альтернативні групи та автоматична партія",
  "suite": "UI race and inspector -Dtest",
  "buildName": "Maven / erp-auto-test",
  "results": [
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-004",
      "status": "FAIL",
      "durationMs": 54469,
      "executedAt": "2026-10-27T16:25:07",
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByLabel(\"Номер партії\", new Page.GetByLabelOptions().setExact(true)) to be visible\n"
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-UI-005",
      "status": "FAIL",
      "durationMs": 69153,
      "executedAt": "2026-10-27T16:23:54",
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3235136571770741829\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByLabel(\"Номер партії\", new Page.GetByLabelOptions().setExact(true)) to be visible\n"
    }
  ]
}
```
