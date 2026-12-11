# region-archive-marking-dev-r1-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 455,
    "name": "AUTO Архівні записи регіонів — dev — region-archive-marking-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 104,
    "testPlanName": "AUTO TP REQ-REGION-ARCHIVE-MARKING",
    "startedAt": "2026-11-24T14:56:57.680018",
    "completedAt": "2026-11-24T14:56:58.091772",
    "createdAt": "2026-11-24T14:56:57.680299",
    "items": [
      {
        "id": 22412,
        "testId": "TC-RAM-UI-001",
        "title": "власний FULL_ACCESS регіон, архівна та активна локації",
        "status": "FAIL",
        "actualResult": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-001",
        "executedAt": "2026-11-24T16:48:05"
      },
      {
        "id": 22413,
        "testId": "TC-RAM-UI-002",
        "title": "той самий контракт на вкладці учасників",
        "status": "FAIL",
        "actualResult": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-002",
        "executedAt": "2026-11-24T16:48:29"
      },
      {
        "id": 22414,
        "testId": "TC-RAM-UI-003",
        "title": "власний RESOURCES регіон, архівний і активний ресурси",
        "status": "FAIL",
        "actualResult": "\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-003",
        "executedAt": "2026-11-24T16:48:42"
      },
      {
        "id": 22415,
        "testId": "TC-RAM-UI-004",
        "title": "три варіанти locations/members/resources",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13216631681080015929\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName(Pattern.compile(\"^Локації\"))).or(getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(Pattern.compile(\"^Локації\")))).first()\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fstorage-regions%2F173\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=norwx4KggU5dyb4-O_mWgezovvT76bc24_9SlBbXjAQ%3D&…\"\n\n            \n\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            \n\n              Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported.\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-004",
        "executedAt": "2026-11-24T16:49:41"
      },
      {
        "id": 22416,
        "testId": "TC-RAM-UI-005",
        "title": "три варіанти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-005",
        "executedAt": "2026-11-24T16:48:55"
      }
    ]
  },
  "importResponse": {
    "runId": 455,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-RAM-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-RAM-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-RAM-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-RAM-UI-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-RAM-UI-005",
      "executionStatus": "PASS"
    }
  ]
}
```
