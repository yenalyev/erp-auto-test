# cpma-6682-dev-20261217-r1-evidence

```json
{
  "payload": {
    "remoteRunId": "cpma-6682-dev-20261217-r1",
    "environment": "dev",
    "suite": "transport-requests",
    "runName": "CPMA-6682 — cpma-6682-dev-20261217-r1",
    "results": [
      {
        "testCaseId": "TC-TR-UI-012",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-12-17T18:04:57",
        "errorMessage": "\n              Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
      },
      {
        "testCaseId": "TC-TR-UI-011",
        "status": "SKIPPED",
        "durationMs": 1,
        "executedAt": "2026-12-17T18:04:59",
        "errorMessage": "\n              Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
      },
      {
        "testCaseId": "TC-TR-UI-010",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-12-17T18:05:02",
        "errorMessage": "\n              Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
      }
    ]
  },
  "configuration": [
    {
      "method": "globalSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "baseTestClassSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "arrangeTransportUi",
      "status": "FAIL",
      "error": "\n              Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "session",
      "status": "FAIL",
      "error": "\n              Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "session",
      "status": "FAIL",
      "error": "\n              Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "session",
      "status": "FAIL",
      "error": "\n              Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_NAME_NOT_RESOLVED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Packages\\openai.codex_2p2nqsd0c76g0\\AC\\#!sandbox.{f7bd5cd4-7106-4e7d-a7c2-e70c88437cfb}\\Temp\\playwright-java-1968074387488335493\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "cleanupTransportUi",
      "status": "PASS",
      "error": null
    },
    {
      "method": "classTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "globalTeardown",
      "status": "PASS",
      "error": null
    }
  ],
  "attachments": [
    {
      "name": "TC-TR-UI-012 - failure",
      "path": "cpma-6682-dev-20261217-r1/69cfa909-6884-44ef-addb-c03958f974ea-attachment.png"
    },
    {
      "name": "TC-TR-UI-011 - failure",
      "path": "cpma-6682-dev-20261217-r1/f3d6b0fe-c86e-4284-bf20-3fcb4a8c9f70-attachment.png"
    },
    {
      "name": "TC-TR-UI-010 - failure",
      "path": "cpma-6682-dev-20261217-r1/02c7bdaf-88e5-4deb-969e-e92bc1122090-attachment.png"
    }
  ]
}
```
