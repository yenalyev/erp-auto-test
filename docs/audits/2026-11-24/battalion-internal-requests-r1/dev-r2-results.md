# dev-r2-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "14",
    "passed": "0",
    "failed": "0",
    "skipped": "14"
  },
  "testsByStatus": {
    "SKIP": 14
  },
  "configurationFailures": [
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "prepareScenario",
      "status": "FAIL",
      "durationMs": 11141788,
      "startedAt": "2026-11-24T17:56:49 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 4043,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              \nMultiple Failures (16 failures)\n-- failure 1 --\n[Archive 7747] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 2 --Location cleanup 7747\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 3 --\n[Archive 7746] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 4 --Location cleanup 7746\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 5 --\n[Archive 7745] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 6 --Location cleanup 7745\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 7 --\n[Archive 7744] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 8 --Location cleanup 7744\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 9 --\n[Archive 7743] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 10 --Location cleanup 7743\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 11 --\n[Archive 7742] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 12 --Location cleanup 7742\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 13 --Resource cleanup 7466\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:277)\n-- failure 14 --Resource cleanup 7467\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:277)\n-- failure 15 --Category cleanup 158: dev.cukerochka.sbs\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:281)\n-- failure 16 --Category cleanup 159: dev.cukerochka.sbs\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:281)\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "prepareScenario",
      "status": "FAIL",
      "durationMs": 12773,
      "startedAt": "2026-11-24T21:02:40 EET",
      "error": "\n              Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    }
  ],
  "cleanup": [
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 2578,
      "startedAt": "2026-11-24T21:02:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 2,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 3,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "cleanupScenario",
      "status": "FAIL",
      "durationMs": 4043,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              \nMultiple Failures (16 failures)\n-- failure 1 --\n[Archive 7747] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 2 --Location cleanup 7747\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 3 --\n[Archive 7746] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 4 --Location cleanup 7746\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 5 --\n[Archive 7745] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 6 --Location cleanup 7745\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 7 --\n[Archive 7744] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 8 --Location cleanup 7744\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 9 --\n[Archive 7743] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 10 --Location cleanup 7743\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 11 --\n[Archive 7742] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\n-- failure 12 --Location cleanup 7742\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\n-- failure 13 --Resource cleanup 7466\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:277)\n-- failure 14 --Resource cleanup 7467\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:277)\n-- failure 15 --Category cleanup 158: dev.cukerochka.sbs\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:281)\n-- failure 16 --Category cleanup 159: dev.cukerochka.sbs\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:281)\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:53 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 2,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "commentsAndListsPersist",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:33 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "concurrentCompatibleRequestsKeepDistinctIds",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "concurrentShipmentsCannotOverspendStock",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "creationPermissionIsScoped",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "declineNeedsReasonAndResponderPermission",
      "status": "SKIP",
      "durationMs": 2,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "invalidAndStaleAmountsAreAtomic",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "shipAndReceiveChangeOnlyParticipantStock",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "stockIsVisibleWithoutSupplierInventoryGrant",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "suppliersAndSourcesStayInBattalion",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:36 EET",
      "error": "\n              No such host is known (dev.cukerochka.sbs)\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "createFiltersStockAndComment",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:53 EET",
      "error": "\n              Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "formRejectsAmountAboveSupplierStock",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:53 EET",
      "error": "\n              Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "incomingRequestCanBeDeclinedWithReason",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": "\n              Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "incomingRequestOpensShipmentWithSavedLines",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": "\n              Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "requestOnlyPermissionsOpenRequestsTab",
      "status": "SKIP",
      "durationMs": 0,
      "startedAt": "2026-11-24T21:02:54 EET",
      "error": "\n              Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n\n            "
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BIR-UI-005] requestOnlyPermissionsOpenRequestsTab",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.requestOnlyPermissionsOpenRequestsTab",
      "status": "skipped",
      "details": "Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
    },
    {
      "name": "[TC-BIR-API-004] commentsAndListsPersist",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.commentsAndListsPersist",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.suppliersAndSourcesStayInBattalion",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "[TC-BIR-UI-004] incomingRequestOpensShipmentWithSavedLines",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.incomingRequestOpensShipmentWithSavedLines",
      "status": "skipped",
      "details": "Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
    },
    {
      "name": "[TC-BIR-API-003] stockIsVisibleWithoutSupplierInventoryGrant",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.stockIsVisibleWithoutSupplierInventoryGrant",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "prepareScenario",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.prepareScenario",
      "status": "broken",
      "details": "Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
    },
    {
      "name": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.concurrentShipmentsCannotOverspendStock",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "cleanupScenario",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.cleanupScenario",
      "status": "failed",
      "details": "\r\nMultiple Failures (16 failures)\r\n-- failure 1 --\r\n[Archive 7747] \r\nExpecting value to be true but was false\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\r\n-- failure 2 --Location cleanup 7747\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\r\n-- failure 3 --\r\n[Archive 7746] \r\nExpecting value to be true but was false\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\r\n-- failure 4 --Location cleanup 7746\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\r\n-- failure 5 --\r\n[Archive 7745] \r\nExpecting value to be true but was false\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\r\n-- failure 6 --Location cleanup 7745\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\r\n-- failure 7 --\r\n[Archive 7744] \r\nExpecting value to be true but was false\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\r\n-- failure 8 --Location cleanup 7744\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\r\n-- failure 9 --\r\n[Archive 7743] \r\nExpecting value to be true but was false\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\r\n-- failure 10 --Location cleanup 7743\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\r\n-- failure 11 --\r\n[Archive 7742] \r\nExpecting value to be true but was false\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:265)\r\n-- failure 12 --Location cleanup 7742\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:267)\r\n-- failure 13 --Resource cleanup 7466\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:277)\r\n-- failure 14 --Resource cleanup 7467\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:277)\r\n-- failure 15 --Category cleanup 158: dev.cukerochka.sbs\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:281)\r\n-- failure 16 --Category cleanup 159: dev.cukerochka.sbs\r\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:281)"
    },
    {
      "name": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.concurrentCompatibleRequestsKeepDistinctIds",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "[TC-BIR-UI-002] formRejectsAmountAboveSupplierStock",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.formRejectsAmountAboveSupplierStock",
      "status": "skipped",
      "details": "Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
    },
    {
      "name": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.declineNeedsReasonAndResponderPermission",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "prepareScenario",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.prepareScenario",
      "status": "broken",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "[TC-BIR-UI-003] incomingRequestCanBeDeclinedWithReason",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.incomingRequestCanBeDeclinedWithReason",
      "status": "skipped",
      "details": "Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
    },
    {
      "name": "[TC-BIR-UI-001] createFiltersStockAndComment",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.createFiltersStockAndComment",
      "status": "skipped",
      "details": "Error {\n  message='net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n  name='Error\n  stack='Error: net::ERR_CONNECTION_REFUSED at https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\n    at FrameSession._navigate (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\chromium\\crPage.js:496:35)\n    at async Frame._gotoAction (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14546437397524964186\\package\\lib\\server\\frames.js:539:28)\n}\nCall log:\n-   - navigating to \"https://dev.cukerochka.sbs/server/login?redirectUri=https%3A%2F%2Fdev.cukerochka.sbs\", waiting until \"domcontentloaded\"\n"
    },
    {
      "name": "[TC-BIR-API-001] creationPermissionIsScoped",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.creationPermissionIsScoped",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "[TC-BIR-API-007] shipAndReceiveChangeOnlyParticipantStock",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.shipAndReceiveChangeOnlyParticipantStock",
      "status": "skipped",
      "details": "No such host is known (dev.cukerochka.sbs)"
    }
  ],
  "screenshots": [
    {
      "name": "TC-BIR-UI-005 - failure",
      "file": "dev-r2\\screenshots\\31881e89-d151-4386-98ff-e23c59bd4489-attachment.png"
    },
    {
      "name": "TC-BIR-UI-004 - failure",
      "file": "dev-r2\\screenshots\\6fb414c5-db19-4ff1-89d4-f652b7503774-attachment.png"
    },
    {
      "name": "TC-BIR-UI-002 - failure",
      "file": "dev-r2\\screenshots\\e7667643-968e-4a46-8bed-00a069505cf7-attachment.png"
    },
    {
      "name": "TC-BIR-UI-003 - failure",
      "file": "dev-r2\\screenshots\\9649e96d-320a-41f9-8f48-a45da6e01c1d-attachment.png"
    },
    {
      "name": "TC-BIR-UI-001 - failure",
      "file": "dev-r2\\screenshots\\1de94577-d2ef-4c53-89b1-635e9a324364-attachment.png"
    }
  ]
}
```
