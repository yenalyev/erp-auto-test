# ui-retest-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "2",
    "passed": "1",
    "failed": "1",
    "skipped": "0"
  },
  "testsByStatus": {
    "FAIL": 1,
    "PASS": 1
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 944,
      "startedAt": "2026-11-25T09:46:50 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 3487,
      "startedAt": "2026-11-25T09:47:14 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 25596,
      "startedAt": "2026-11-25T09:47:17 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "createFiltersStockAndComment",
      "status": "FAIL",
      "durationMs": 52082,
      "startedAt": "2026-11-25T09:45:57 EET",
      "error": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-sources-7481-other-cancel\\\"]\")\n-     - locator resolved to <button type=\"button\" data-size=\"icon\" data-slot=\"button\" data-variant=\"ghost\" data-testid=\"location-request-sources-7481-other-cancel\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-']…>…</button>\n-   - attempting click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is not stable\n-   - retrying click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is visible, enabled and stable\n-     - scrolling into view if needed\n-     - done scrolling\n-     - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-   - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is visible, enabled and stable\n-       - scrolling into view if needed\n-       - done scrolling\n-       - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-     - retrying click action\n-       - waiting 100ms\n-     56 × waiting for element to be visible, enabled and stable\n-        - element is visible, enabled and stable\n-        - scrolling into view if needed\n-        - done scrolling\n-        - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-      - retrying click action\n-        - waiting 500ms\n\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionInternalRequestUiTest",
      "method": "incomingRequestOpensShipmentWithSavedLines",
      "status": "PASS",
      "durationMs": 22615,
      "startedAt": "2026-11-25T09:46:51 EET",
      "error": null
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BIR-UI-004] incomingRequestOpensShipmentWithSavedLines",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.incomingRequestOpensShipmentWithSavedLines",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-UI-001] createFiltersStockAndComment",
      "fullName": "com.erp.tests.ui.BattalionInternalRequestUiTest.createFiltersStockAndComment",
      "status": "broken",
      "details": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-sources-7481-other-cancel\\\"]\")\n-     - locator resolved to <button type=\"button\" data-size=\"icon\" data-slot=\"button\" data-variant=\"ghost\" data-testid=\"location-request-sources-7481-other-cancel\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-']…>…</button>\n-   - attempting click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is not stable\n-   - retrying click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is visible, enabled and stable\n-     - scrolling into view if needed\n-     - done scrolling\n-     - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-   - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is visible, enabled and stable\n-       - scrolling into view if needed\n-       - done scrolling\n-       - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-     - retrying click action\n-       - waiting 100ms\n-     56 × waiting for element to be visible, enabled and stable\n-        - element is visible, enabled and stable\n-        - scrolling into view if needed\n-        - done scrolling\n-        - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-      - retrying click action\n-        - waiting 500ms\n"
    }
  ],
  "screenshots": [
    {
      "name": "TC-BIR-UI-004 — вхідний запит і дія відправлення",
      "file": "ui-retest\\screenshots\\4eba6321-535d-43c2-841d-31c204cb8354-attachment.png"
    },
    {
      "name": "TC-BIR-UI-004 — форма переміщення зі збереженими рядками",
      "file": "ui-retest\\screenshots\\5f1cfbe6-2fb9-42f7-883c-2ee4377725a1-attachment.png"
    },
    {
      "name": "TC-BIR-UI-004 - final state",
      "file": "ui-retest\\screenshots\\7dae4c06-3137-453c-8b93-f5848ed5684e-attachment.png"
    },
    {
      "name": "TC-BIR-UI-001 — відбір за категорією",
      "file": "ui-retest\\screenshots\\70625852-0892-4f06-ad36-73ec0eec4428-attachment.png"
    },
    {
      "name": "TC-BIR-UI-001 - failure",
      "file": "ui-retest\\screenshots\\4b6c09e5-1e9f-44f2-a840-a22e1a8c96bc-attachment.png"
    }
  ],
  "concurrencyEvidence": [],
  "featureHttpEvidence": [
    {
      "test": "[TC-BIR-UI-004] incomingRequestOpensShipmentWithSavedLines",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":34,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7809,\"name\":\"bir-3bd96a4b-requester-loc_1795592697942_T3\"},\"supplierStorage\":{\"id\":7810,\"name\":\"bir-3bd96a4b-supplier-loc_1795592698535_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-8cc677a2ea1e\",\"createdAt\":\"2026-11-25T07:47:06.363767440Z\",\"updatedAt\":\"2026-11-25T07:47:06.363767440Z\",\"lines\":[{\"id\":35,\"resource\":{\"id\":7481,\"name\":\"bir-3bd96a4b-resource_1795592702688_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.0,\"sentAmount\":null}],\"comments\":[{\"id\":71,\"authorName\":\"Autotest PDF\",\"text\":\"bir-3bd96a4b-initial-comment\",\"createdAt\":\"2026-11-25T07:47:06.366765269Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-UI-004] incomingRequestOpensShipmentWithSavedLines",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/34",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":34,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7809,\"name\":\"bir-3bd96a4b-requester-loc_1795592697942_T3\"},\"supplierStorage\":{\"id\":7810,\"name\":\"bir-3bd96a4b-supplier-loc_1795592698535_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-8cc677a2ea1e\",\"createdAt\":\"2026-11-25T07:47:06.363767Z\",\"updatedAt\":\"2026-11-25T07:47:06.363767Z\",\"lines\":[{\"id\":35,\"resource\":{\"id\":7481,\"name\":\"bir-3bd96a4b-resource_1795592702688_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":71,\"authorName\":\"Autotest PDF\",\"text\":\"bir-3bd96a4b-initial-comment\",\"createdAt\":\"2026-11-25T07:47:06.366765Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/34",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":34,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7809,\"name\":\"bir-3bd96a4b-requester-loc_1795592697942_T3\"},\"supplierStorage\":{\"id\":7810,\"name\":\"bir-3bd96a4b-supplier-loc_1795592698535_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-8cc677a2ea1e\",\"createdAt\":\"2026-11-25T07:47:06.363767Z\",\"updatedAt\":\"2026-11-25T07:47:06.363767Z\",\"lines\":[{\"id\":35,\"resource\":{\"id\":7481,\"name\":\"bir-3bd96a4b-resource_1795592702688_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":71,\"authorName\":\"Autotest PDF\",\"text\":\"bir-3bd96a4b-initial-comment\",\"createdAt\":\"2026-11-25T07:47:06.366765Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/34/cancel?storageId=7809",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":34,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7809,\"name\":\"bir-3bd96a4b-requester-loc_1795592697942_T3\"},\"supplierStorage\":{\"id\":7810,\"name\":\"bir-3bd96a4b-supplier-loc_1795592698535_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-8cc677a2ea1e\",\"createdAt\":\"2026-11-25T07:47:06.363767Z\",\"updatedAt\":\"2026-11-25T07:47:15.002284187Z\",\"lines\":[{\"id\":35,\"resource\":{\"id\":7481,\"name\":\"bir-3bd96a4b-resource_1795592702688_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":72,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:47:15.000053687Z\",\"unread\":false},{\"id\":71,\"authorName\":\"Autotest PDF\",\"text\":\"bir-3bd96a4b-initial-comment\",\"createdAt\":\"2026-11-25T07:47:06.366765Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/34",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":34,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7809,\"name\":\"bir-3bd96a4b-requester-loc_1795592697942_T3\"},\"supplierStorage\":{\"id\":7810,\"name\":\"bir-3bd96a4b-supplier-loc_1795592698535_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-8cc677a2ea1e\",\"createdAt\":\"2026-11-25T07:47:06.363767Z\",\"updatedAt\":\"2026-11-25T07:47:15.002284Z\",\"lines\":[{\"id\":35,\"resource\":{\"id\":7481,\"name\":\"bir-3bd96a4b-resource_1795592702688_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":null}],\"comments\":[{\"id\":72,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:47:15.000054Z\",\"unread\":false},{\"id\":71,\"authorName\":\"Autotest PDF\",\"text\":\"bir-3bd96a4b-initial-comment\",\"createdAt\":\"2026-11-25T07:47:06.366765Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    }
  ],
  "archivedOwnedEntities": [
    {
      "id": 7812,
      "name": "bir-3bd96a4b-foreign-loc_1795592699680_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7812"
    },
    {
      "id": 7811,
      "name": "bir-3bd96a4b-other-battalion-loc_1795592699103_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7811"
    },
    {
      "id": 7810,
      "name": "bir-3bd96a4b-supplier-loc_1795592698535_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7810"
    },
    {
      "id": 7809,
      "name": "bir-3bd96a4b-requester-loc_1795592697942_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7809"
    },
    {
      "id": 7808,
      "name": "bir-3bd96a4b-battalion-loc_1795592696855_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7808"
    },
    {
      "id": 7807,
      "name": "bir-3bd96a4b-parent-loc_1795592683440_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7807"
    },
    {
      "id": 7481,
      "name": "bir-3bd96a4b-resource_1795592702688_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7481"
    },
    {
      "id": 7482,
      "name": "bir-3bd96a4b-control_1795592703015_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7482"
    }
  ]
}
```
