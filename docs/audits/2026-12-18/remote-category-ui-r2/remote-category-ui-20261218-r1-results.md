# Execution evidence

```json
{
  "label": "remote-category-ui-20261218-r1",
  "source": "target\\remote-category-ui-20261218-r1",
  "totals": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "0",
    "skipped": "1"
  },
  "configurationFailures": [
    {
      "name": "arrange",
      "status": "FAIL",
      "message": "Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{cc691a28-52fa-4c4b-bdb6-97c1a8e6780b}\\Temp\\playwright-java-4642266815985342020\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{cc691a28-52fa-4c4b-bdb6-97c1a8e6780b}\\Temp\\playwright-java-4642266815985342020\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\""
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
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-UI-016",
      "status": "SKIPPED",
      "durationMs": 1122,
      "executedAt": "2026-12-18T12:59:19",
      "errorMessage": "INFRASTRUCTURE BLOCKED: sandbox DNS ERR_NAME_NOT_RESOLVED before arrange data creation; configuration and cleanup errors are not product failures.\nError {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{cc691a28-52fa-4c4b-bdb6-97c1a8e6780b}\\Temp\\playwright-java-4642266815985342020\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{cc691a28-52fa-4c4b-bdb6-97c1a8e6780b}\\Temp\\playwright-java-4642266815985342020\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n",
      "name": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "allureStatus": "skipped",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-016 - failure",
          "path": "screenshots/remote-category-ui-20261218-r1/c806c263-121f-43d4-8c37-97d6cc9fb039-attachment.png"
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
      "content": "marker=eqqty-9e70c63e, locations=[], deleted equipment=[], retained retired history=[], errors=1"
    }
  ]
}
```
