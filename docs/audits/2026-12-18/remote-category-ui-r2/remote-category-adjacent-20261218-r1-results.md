# Execution evidence

```json
{
  "label": "remote-category-adjacent-20261218-r1",
  "source": "target\\remote-category-adjacent-20261218-r1",
  "totals": {
    "ignored": "0",
    "total": "2",
    "passed": "0",
    "failed": "0",
    "skipped": "2"
  },
  "configurationFailures": [
    {
      "name": "arrange",
      "status": "FAIL",
      "message": "Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\""
    },
    {
      "name": "cleanup",
      "status": "FAIL",
      "message": "Service request cleanup failed"
    },
    {
      "name": "arrange",
      "status": "FAIL",
      "message": "Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\""
    },
    {
      "name": "cleanup",
      "status": "FAIL",
      "message": "Service request cleanup failed"
    }
  ],
  "cleanup": [
    {
      "name": "cleanup",
      "status": "FAIL",
      "message": "Service request cleanup failed"
    },
    {
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "FAIL",
      "message": "Service request cleanup failed"
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "SKIPPED",
      "durationMs": 12,
      "executedAt": "2026-12-18T12:59:44",
      "errorMessage": "INFRASTRUCTURE BLOCKED: sandbox DNS ERR_NAME_NOT_RESOLVED before arrange data creation; configuration and cleanup errors are not product failures.\nError {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n",
      "name": "[TC-EQU-SREQ-API-012] markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "allureStatus": "skipped",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "SKIPPED",
      "durationMs": 1511,
      "executedAt": "2026-12-18T12:59:46",
      "errorMessage": "INFRASTRUCTURE BLOCKED: sandbox DNS ERR_NAME_NOT_RESOLVED before arrange data creation; configuration and cleanup errors are not product failures.\nError {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{aeac031c-687a-4e3b-a3b4-289ddf4c5538}\\Temp\\playwright-java-16834903742500993203\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n",
      "name": "[TC-EQU-SREQ-UI-015] acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "allureStatus": "skipped",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-015 - failure",
          "path": "screenshots/remote-category-adjacent-20261218-r1/90eed3e4-b40f-437d-a4ea-3ef521367397-attachment.png"
        }
      ],
      "attachments": []
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[], errors=1"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-627cf237, locations=[], deleted equipment=[], retained retired history=[], errors=1"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[], errors=1"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ef946a08, locations=[], deleted equipment=[], retained retired history=[], errors=1"
    }
  ]
}
```
