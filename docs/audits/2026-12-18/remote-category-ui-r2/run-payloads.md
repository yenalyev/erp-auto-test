# TCM readback

```json
[
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "remote-category-ui-dev-20261218-remote-category-ui-20261218-r1",
    "runName": "Equipment service requests / remote-category-ui-20261218-r1",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-UI-016",
        "status": "SKIPPED",
        "durationMs": 1122,
        "executedAt": "2026-12-18T12:59:19",
        "errorMessage": "INFRASTRUCTURE BLOCKED: sandbox DNS ERR_NAME_NOT_RESOLVED before arrange data creation; configuration and cleanup errors are not product failures.\nError {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{cc691a28-52fa-4c4b-bdb6-97c1a8e6780b}\\Temp\\playwright-java-4642266815985342020\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{cc691a28-52fa-4c4b-bdb6-97c1a8e6780b}\\Temp\\playwright-java-4642266815985342020\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "remote-category-dev-3ac70b59559d2b58f1a60e446edff86c",
    "runName": "Equipment service requests / remote-category-adjacent-20261218-r1",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-012",
        "status": "SKIPPED",
        "durationMs": 12,
        "executedAt": "2026-12-18T12:59:44",
        "errorMessage": "INFRASTRUCTURE BLOCKED: sandbox DNS ERR_NAME_NOT_RESOLVED before arrange data creation; configuration and cleanup errors are not product failures.\nError {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-015",
        "status": "SKIPPED",
        "durationMs": 1511,
        "executedAt": "2026-12-18T12:59:46",
        "errorMessage": "INFRASTRUCTURE BLOCKED: sandbox DNS ERR_NAME_NOT_RESOLVED before arrange data creation; configuration and cleanup errors are not product failures.\nError {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "remote-category-ui-dev-20261218-remote-category-ui-20261218-r2",
    "runName": "Equipment service requests / remote-category-ui-20261218-r2",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-UI-016",
        "status": "FAIL",
        "durationMs": 71571,
        "executedAt": "2026-12-18T13:01:49",
        "errorMessage": "UI count is static: clicking two uncategorized units leaves category directory open, list wait times out. Product route blocker, not the previously observed storageIds filtering. Refined assertion/readback in r3.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByPlaceholder(\"Пошук за назвою, інв.№, S/N\") to be visible\n"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "remote-category-dev-b54d9c81dd5b0b1f4385d2a0d9d2fea2",
    "runName": "Equipment service requests / remote-category-adjacent-20261218-r2",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-012",
        "status": "PASS",
        "durationMs": 8747,
        "executedAt": "2026-12-18T13:01:34",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-015",
        "status": "FAIL",
        "durationMs": 60557,
        "executedAt": "2026-12-18T13:02:52",
        "errorMessage": "TEST/PRODUCT ROUTE MISMATCH: /equipment now opens service dashboard in service workspace. Legacy list helper times out before category selection; not proof of category API defect. API-012 independently executed. Category assignment part unverified.\nTimeout 30000ms exceeded"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "remote-category-ui-dev-20261218-remote-category-ui-20261218-r3",
    "runName": "Equipment service requests / remote-category-ui-20261218-r3",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-UI-016",
        "status": "FAIL",
        "durationMs": 43751,
        "executedAt": "2026-12-18T13:05:24",
        "errorMessage": "UI count does not navigate to selectable service equipment. Category/save/reopen after remote UI save not reached. See Remote category navigation readback and screenshots.\nPage URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\""
      }
    ]
  }
]
```
