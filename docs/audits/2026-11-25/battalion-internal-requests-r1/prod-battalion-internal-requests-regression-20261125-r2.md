# prod-battalion-internal-requests-regression-20261125-r2

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-regression-20261125-r2",
    "runName": "battalion-internal-requests-regression-20261125-r2",
    "environment": "dev",
    "suite": "battalion-relocation-access",
    "featureId": 31,
    "results": [
      {
        "testCaseId": "TC-BAT-REL-001",
        "status": "PASS",
        "durationMs": 43480,
        "executedAt": "2026-11-25T09:43:07",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BAT-REL-002",
        "status": "FAIL",
        "durationMs": 76672,
        "executedAt": "2026-11-25T09:44:28",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            "
      },
      {
        "testCaseId": "TC-BAT-REL-003",
        "status": "FAIL",
        "durationMs": 67943,
        "executedAt": "2026-11-25T09:41:30",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            "
      },
      {
        "testCaseId": "TC-BAT-REL-004",
        "status": "FAIL",
        "durationMs": 81820,
        "executedAt": "2026-11-25T09:39:38",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            "
      }
    ]
  },
  "verified": {
    "endpoint": "http://tcm.local",
    "run": {
      "id": 371,
      "name": "AUTO battalion-internal-requests-regression-20261125-r2",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 16,
      "testPlanName": "AUTO TP REQ-WMS-006",
      "startedAt": "2026-11-25T07:47:59.085718",
      "completedAt": "2026-11-25T07:47:59.365533",
      "createdAt": "2026-11-25T07:47:59.085966",
      "items": [
        {
          "id": 20392,
          "testId": "TC-BAT-REL-001",
          "title": "Комірник LOCATION лише на батальйоні не бачить переміщення дочірнього складу",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-001",
          "executedAt": "2026-11-25T09:43:07"
        },
        {
          "id": 20393,
          "testId": "TC-BAT-REL-002",
          "title": "Комірник SUBTREE LOCATION відкриває журнал батальйону з екіпажем і точкою",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-002",
          "executedAt": "2026-11-25T09:44:28"
        },
        {
          "id": 20394,
          "testId": "TC-BAT-REL-003",
          "title": "Комірник SUBTREE усіх типів відкриває журнал батальйону",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-003",
          "executedAt": "2026-11-25T09:41:30"
        },
        {
          "id": 20395,
          "testId": "TC-BAT-REL-004",
          "title": "LOCATION на батальйоні та окремий LOCATION на складі дозволяють обидва переміщення",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-004",
          "executedAt": "2026-11-25T09:39:38"
        }
      ]
    },
    "importResponse": {
      "runId": 371,
      "matched": 4,
      "created": 4,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-BAT-REL-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BAT-REL-002",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BAT-REL-003",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BAT-REL-004",
        "executionStatus": "FAIL"
      }
    ]
  },
  "configurationFailures": []
}
```
