# region-archive-marking-dev-r1-results

```json
{
  "payload": {
    "remoteRunId": "region-archive-marking-dev-r1",
    "environment": "dev",
    "suite": "region-archive-marking",
    "runName": "Архівні записи регіонів — dev — region-archive-marking-dev-r1",
    "results": [
      {
        "testCaseId": "TC-RAM-UI-001",
        "status": "FAIL",
        "durationMs": 18028,
        "executedAt": "2026-11-24T16:48:05",
        "errorMessage": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
      },
      {
        "testCaseId": "TC-RAM-UI-002",
        "status": "FAIL",
        "durationMs": 7969,
        "executedAt": "2026-11-24T16:48:29",
        "errorMessage": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
      },
      {
        "testCaseId": "TC-RAM-UI-003",
        "status": "FAIL",
        "durationMs": 9107,
        "executedAt": "2026-11-24T16:48:42",
        "errorMessage": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
      },
      {
        "testCaseId": "TC-RAM-UI-004",
        "status": "FAIL",
        "durationMs": 56037,
        "executedAt": "2026-11-24T16:49:41",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(Pattern.compile(\"^Локації\"))).or(getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(Pattern.compile(\"^Локації\")))).first()\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fstorage-regions%2F173\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=norwx4KggU5dyb4-O_mWgezovvT76bc24_9SlBbXjAQ%3D&…\"\n\n            \n\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            \n\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
      },
      {
        "testCaseId": "TC-RAM-UI-005",
        "status": "PASS",
        "durationMs": 32827,
        "executedAt": "2026-11-24T16:48:55",
        "errorMessage": null
      }
    ]
  },
  "instances": [
    {
      "testId": "TC-RAM-UI-001",
      "method": "archivedLocationsAreMarked",
      "status": "FAIL",
      "parameters": [],
      "error": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
    },
    {
      "testId": "TC-RAM-UI-002",
      "method": "archivedMembersAreMarked",
      "status": "FAIL",
      "parameters": [],
      "error": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
    },
    {
      "testId": "TC-RAM-UI-003",
      "method": "archivedResourcesAreMarked",
      "status": "FAIL",
      "parameters": [],
      "error": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
    },
    {
      "testId": "TC-RAM-UI-004",
      "method": "restorationKeepsMembershipAndActiveAppearance",
      "status": "FAIL",
      "parameters": [
        "\n                locations\n              "
      ],
      "error": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(Pattern.compile(\"^Локації\"))).or(getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(Pattern.compile(\"^Локації\")))).first()\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fstorage-regions%2F173\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=norwx4KggU5dyb4-O_mWgezovvT76bc24_9SlBbXjAQ%3D&…\"\n\n            "
    },
    {
      "testId": "TC-RAM-UI-004",
      "method": "restorationKeepsMembershipAndActiveAppearance",
      "status": "FAIL",
      "parameters": [
        "\n                members\n              "
      ],
      "error": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
    },
    {
      "testId": "TC-RAM-UI-004",
      "method": "restorationKeepsMembershipAndActiveAppearance",
      "status": "FAIL",
      "parameters": [
        "\n                resources\n              "
      ],
      "error": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            "
    },
    {
      "testId": "TC-RAM-UI-005",
      "method": "archivedRowsRemainRemovable",
      "status": "PASS",
      "parameters": [
        "\n                locations\n              "
      ],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-005",
      "method": "archivedRowsRemainRemovable",
      "status": "PASS",
      "parameters": [
        "\n                members\n              "
      ],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-005",
      "method": "archivedRowsRemainRemovable",
      "status": "PASS",
      "parameters": [
        "\n                resources\n              "
      ],
      "error": null
    }
  ],
  "configurationFailures": []
}
```
