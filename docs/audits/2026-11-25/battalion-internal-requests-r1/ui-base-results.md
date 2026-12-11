# ui-base-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "5",
    "passed": "1",
    "failed": "4",
    "skipped": "0"
  },
  "testsByStatus": {
    "FAIL": 4,
    "PASS": 1
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 877,
      "startedAt": "2026-11-25T09:39:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 3092,
      "startedAt": "2026-11-25T09:40:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1083,
      "startedAt": "2026-11-25T09:40:39 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 907,
      "startedAt": "2026-11-25T09:41:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-25T09:41:48 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 22878,
      "startedAt": "2026-11-25T09:41:48 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "createFiltersStockAndComment",
      "status": "FAIL",
      "durationMs": 27941,
      "startedAt": "2026-11-25T09:39:27 EET",
      "error": "\n              Locator expected to contain text: 3\nReceived: \n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-create-stock-requester-7475\\\"]\")\n    3 × locator resolved to <input readonly value=\"\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/80 fi…/>\n      - unexpected value \"\"\n    6 × locator resolved to <input readonly value=\"3 шт\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/8…/>\n      - unexpected value \"\"\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "formRejectsAmountAboveSupplierStock",
      "status": "FAIL",
      "durationMs": 18508,
      "startedAt": "2026-11-25T09:39:57 EET",
      "error": "\n              [Cannot save above supplier stock: [{\"id\":31,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:15.566171251Z\",\"updatedAt\":\"2026-11-25T07:40:15.566171251Z\",\"lines\":[{\"id\":32,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":11,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":0,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "incomingRequestCanBeDeclinedWithReason",
      "status": "PASS",
      "durationMs": 20080,
      "startedAt": "2026-11-25T09:40:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "incomingRequestOpensShipmentWithSavedLines",
      "status": "FAIL",
      "durationMs": 24723,
      "startedAt": "2026-11-25T09:40:40 EET",
      "error": "\n              Locator expected to have value: 4\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByPlaceholder(\"Кількість\").first()\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "requestOnlyPermissionsOpenRequestsTab",
      "status": "FAIL",
      "durationMs": 40719,
      "startedAt": "2026-11-25T09:41:07 EET",
      "error": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            "
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BIR-UI-003] incomingRequestCanBeDeclinedWithReason",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.incomingRequestCanBeDeclinedWithReason",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-UI-001] createFiltersStockAndComment",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.createFiltersStockAndComment",
      "status": "failed",
      "details": "Locator expected to contain text: 3\nReceived: \n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-create-stock-requester-7475\\\"]\")\n    3 × locator resolved to <input readonly value=\"\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/80 fi…/>\n      - unexpected value \"\"\n    6 × locator resolved to <input readonly value=\"3 шт\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/8…/>\n      - unexpected value \"\""
    },
    {
      "name": "[TC-BIR-UI-005] requestOnlyPermissionsOpenRequestsTab",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.requestOnlyPermissionsOpenRequestsTab",
      "status": "broken",
      "details": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n"
    },
    {
      "name": "[TC-BIR-UI-004] incomingRequestOpensShipmentWithSavedLines",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.incomingRequestOpensShipmentWithSavedLines",
      "status": "failed",
      "details": "Locator expected to have value: 4\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByPlaceholder(\"Кількість\").first()"
    },
    {
      "name": "[TC-BIR-UI-002] formRejectsAmountAboveSupplierStock",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.formRejectsAmountAboveSupplierStock",
      "status": "failed",
      "details": "[Cannot save above supplier stock: [{\"id\":31,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:15.566171251Z\",\"updatedAt\":\"2026-11-25T07:40:15.566171251Z\",\"lines\":[{\"id\":32,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":11,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":0,\"unreadCommentsCount\":0}]] \r\nexpected: 400\r\n but was: 200"
    }
  ],
  "screenshots": [
    {
      "name": "TC-BIR-UI-003 — відхилення з причиною",
      "file": "ui-base\\screenshots\\87f81d6f-3f97-4c48-a30c-185eb8d2289a-attachment.png"
    },
    {
      "name": "TC-BIR-UI-003 - final state",
      "file": "ui-base\\screenshots\\647232c8-6ef4-4f4e-bc9b-795910f34d9a-attachment.png"
    },
    {
      "name": "TC-BIR-UI-001 — відбір за категорією",
      "file": "ui-base\\screenshots\\91d4b11a-b6fa-4e77-b1eb-c080976713ed-attachment.png"
    },
    {
      "name": "TC-BIR-UI-001 - failure",
      "file": "ui-base\\screenshots\\69ac9829-9332-4278-a8af-8d63206ae911-attachment.png"
    },
    {
      "name": "TC-BIR-UI-005 - failure",
      "file": "ui-base\\screenshots\\5f50fca9-9976-4090-af60-82f4f7b47951-attachment.png"
    },
    {
      "name": "TC-BIR-UI-004 — вхідний запит і дія відправлення",
      "file": "ui-base\\screenshots\\919081b1-7d92-4890-86d2-3431c38347b1-attachment.png"
    },
    {
      "name": "TC-BIR-UI-004 - failure",
      "file": "ui-base\\screenshots\\132b523d-8ea6-4c49-a4d8-1bad520fc51e-attachment.png"
    },
    {
      "name": "TC-BIR-UI-002 — запит 11 при залишку 10",
      "file": "ui-base\\screenshots\\83acb706-ad63-4fb7-b4c6-d874a60560ba-attachment.png"
    },
    {
      "name": "TC-BIR-UI-002 - failure",
      "file": "ui-base\\screenshots\\75eddb51-7237-4dbc-9c1b-0fc85d73a3aa-attachment.png"
    }
  ],
  "concurrencyEvidence": [],
  "featureHttpEvidence": [
    {
      "test": "[TC-BIR-UI-003] incomingRequestCanBeDeclinedWithReason",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":32,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:33.228828660Z\",\"updatedAt\":\"2026-11-25T07:40:33.228828660Z\",\"lines\":[{\"id\":33,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.0,\"sentAmount\":null}],\"comments\":[{\"id\":66,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:33.230894298Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-UI-003] incomingRequestCanBeDeclinedWithReason",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/32",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":32,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":\"bir-5f6a298a-ui-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":true,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:33.228829Z\",\"updatedAt\":\"2026-11-25T07:40:38.185791Z\",\"lines\":[{\"id\":33,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":67,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-ui-reason\",\"createdAt\":\"2026-11-25T07:40:38.183356Z\",\"unread\":true},{\"id\":66,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:33.230894Z\",\"unread\":false}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "[TC-BIR-UI-004] incomingRequestOpensShipmentWithSavedLines",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":33,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:55.399323172Z\",\"updatedAt\":\"2026-11-25T07:40:55.399323172Z\",\"lines\":[{\"id\":34,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.0,\"sentAmount\":null}],\"comments\":[{\"id\":69,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:55.401875879Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-UI-002] formRejectsAmountAboveSupplierStock",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?size=100&page=0&direction=OUTGOING&storageIds=7775",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[],\"page\":{\"size\":100,\"number\":0,\"totalElements\":0,\"totalPages\":0}}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/31",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":31,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:15.566171Z\",\"updatedAt\":\"2026-11-25T07:40:15.566171Z\",\"lines\":[{\"id\":32,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":0,\"unreadCommentsCount\":0}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/31/cancel?storageId=7775",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":31,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:15.566171Z\",\"updatedAt\":\"2026-11-25T07:40:16.749282287Z\",\"lines\":[{\"id\":32,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[{\"id\":65,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:40:16.746924191Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/31",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":31,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:15.566171Z\",\"updatedAt\":\"2026-11-25T07:40:16.749282Z\",\"lines\":[{\"id\":32,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[{\"id\":65,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:40:16.746924Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/33",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":33,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:55.399323Z\",\"updatedAt\":\"2026-11-25T07:40:55.399323Z\",\"lines\":[{\"id\":34,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":69,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:55.401876Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/33/cancel?storageId=7775",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":33,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:55.399323Z\",\"updatedAt\":\"2026-11-25T07:41:06.693786987Z\",\"lines\":[{\"id\":34,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":70,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:41:06.691838319Z\",\"unread\":false},{\"id\":69,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:55.401876Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/33",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":33,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:55.399323Z\",\"updatedAt\":\"2026-11-25T07:41:06.693787Z\",\"lines\":[{\"id\":34,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":70,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:41:06.691838Z\",\"unread\":false},{\"id\":69,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:55.401876Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/32",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":32,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":\"bir-5f6a298a-ui-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":true,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:33.228829Z\",\"updatedAt\":\"2026-11-25T07:40:38.185791Z\",\"lines\":[{\"id\":33,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":67,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-ui-reason\",\"createdAt\":\"2026-11-25T07:40:38.183356Z\",\"unread\":true},{\"id\":66,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:33.230894Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/32/close?storageId=7775",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":32,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":\"bir-5f6a298a-ui-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:33.228829Z\",\"updatedAt\":\"2026-11-25T07:40:40.432547922Z\",\"lines\":[{\"id\":33,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":68,\"authorName\":\"Система\",\"text\":\"Запитувач закрив запит без дозапиту\",\"createdAt\":\"2026-11-25T07:40:40.429274797Z\",\"unread\":false},{\"id\":67,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-ui-reason\",\"createdAt\":\"2026-11-25T07:40:38.183356Z\",\"unread\":true},{\"id\":66,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:33.230894Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/32",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":32,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":\"bir-5f6a298a-ui-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:33.228829Z\",\"updatedAt\":\"2026-11-25T07:40:40.432548Z\",\"lines\":[{\"id\":33,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":68,\"authorName\":\"Система\",\"text\":\"Запитувач закрив запит без дозапиту\",\"createdAt\":\"2026-11-25T07:40:40.429275Z\",\"unread\":false},{\"id\":67,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-ui-reason\",\"createdAt\":\"2026-11-25T07:40:38.183356Z\",\"unread\":true},{\"id\":66,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5f6a298a-initial-comment\",\"createdAt\":\"2026-11-25T07:40:33.230894Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    }
  ],
  "archivedOwnedEntities": [
    {
      "id": 7778,
      "name": "bir-5f6a298a-foreign-loc_1795592306839_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7778"
    },
    {
      "id": 7777,
      "name": "bir-5f6a298a-other-battalion-loc_1795592306412_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7777"
    },
    {
      "id": 7776,
      "name": "bir-5f6a298a-supplier-loc_1795592305975_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7776"
    },
    {
      "id": 7775,
      "name": "bir-5f6a298a-requester-loc_1795592305544_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7775"
    },
    {
      "id": 7774,
      "name": "bir-5f6a298a-battalion-loc_1795592304236_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7774"
    },
    {
      "id": 7773,
      "name": "bir-5f6a298a-parent-loc_1795592288685_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7773"
    },
    {
      "id": 7475,
      "name": "bir-5f6a298a-resource_1795592310104_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7475"
    },
    {
      "id": 7476,
      "name": "bir-5f6a298a-control_1795592310474_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7476"
    }
  ]
}
```
