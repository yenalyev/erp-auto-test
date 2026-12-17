# battalion-regression-r1-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "4",
    "passed": "0",
    "failed": "1",
    "skipped": "3"
  },
  "testsByStatus": {
    "FAIL": 1,
    "SKIP": 3
  },
  "configurationFailures": [
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 4592,
      "startedAt": "2026-11-25T09:33:38 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 2298,
      "startedAt": "2026-11-25T09:33:43 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 2117,
      "startedAt": "2026-11-25T09:33:49 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    }
  ],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 4592,
      "startedAt": "2026-11-25T09:33:38 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 2298,
      "startedAt": "2026-11-25T09:33:43 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 2117,
      "startedAt": "2026-11-25T09:33:49 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 26885,
      "startedAt": "2026-11-25T09:34:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "retryCleanup",
      "status": "PASS",
      "durationMs": 3,
      "startedAt": "2026-11-25T09:34:28 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperExplicitChildLocationOpensBattalion",
      "status": "FAIL",
      "durationMs": 44474113,
      "startedAt": "2026-11-24T21:12:23 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperFullSubtreeOpensBattalion",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-25T09:33:43 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperLocationOpensBattalion",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-25T09:33:49 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperLocationSubtreeOpensBattalion",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-25T09:34:01 EET",
      "error": "\n              Connection refused: getsockopt\n            "
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperFullSubtreeOpensBattalion",
      "status": "skipped",
      "details": "Connection refused: getsockopt"
    },
    {
      "name": "cleanupScenario",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.cleanupScenario",
      "status": "broken",
      "details": "Connection refused: getsockopt"
    },
    {
      "name": "cleanupScenario",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.cleanupScenario",
      "status": "broken",
      "details": "Connection refused: getsockopt"
    },
    {
      "name": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperLocationSubtreeOpensBattalion",
      "status": "skipped",
      "details": "Connection refused: getsockopt"
    },
    {
      "name": "cleanupScenario",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.cleanupScenario",
      "status": "broken",
      "details": "Connection refused: getsockopt"
    },
    {
      "name": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperExplicitChildLocationOpensBattalion",
      "status": "broken",
      "details": "Connection refused: getsockopt"
    },
    {
      "name": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperLocationOpensBattalion",
      "status": "skipped",
      "details": "Connection refused: getsockopt"
    }
  ],
  "screenshots": [
    {
      "name": "TC-BAT-REL-003 - failure",
      "file": "battalion-regression-r1\\screenshots\\572187c4-9493-48d6-b388-941df93c0358-attachment.png"
    },
    {
      "name": "TC-BAT-REL-002 - failure",
      "file": "battalion-regression-r1\\screenshots\\9d3ab33a-e8d0-47fc-beb1-379d96876ebc-attachment.png"
    },
    {
      "name": "TC-BAT-REL-004 - failure",
      "file": "battalion-regression-r1\\screenshots\\b27e063e-c9f4-4afe-a5fc-cea4003c6b92-attachment.png"
    },
    {
      "name": "TC-BAT-REL-001 - failure",
      "file": "battalion-regression-r1\\screenshots\\ae2d79dd-76ea-47f0-839c-7483fd03bbdd-attachment.png"
    }
  ],
  "concurrencyEvidence": [],
  "featureHttpEvidence": []
}
```
