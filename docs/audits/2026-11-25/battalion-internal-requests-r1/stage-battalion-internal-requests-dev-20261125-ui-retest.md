# stage-battalion-internal-requests-dev-20261125-ui-retest

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-dev-20261125-ui-retest",
    "runName": "battalion-internal-requests-dev-20261125-ui-retest",
    "environment": "dev",
    "suite": "battalion-internal-requests",
    "featureId": 199,
    "results": [
      {
        "testCaseId": "TC-BIR-UI-001",
        "status": "FAIL",
        "durationMs": 52082,
        "executedAt": "2026-11-25T09:45:57",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-sources-7481-other-cancel\\\"]\")\n-     - locator resolved to <button type=\"button\" data-size=\"icon\" data-slot=\"button\" data-variant=\"ghost\" data-testid=\"location-request-sources-7481-other-cancel\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-']…>…</button>\n-   - attempting click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is not stable\n-   - retrying click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is visible, enabled and stable\n-     - scrolling into view if needed\n-     - done scrolling\n-     - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-   - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is visible, enabled and stable\n-       - scrolling into view if needed\n-       - done scrolling\n-       - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-     - retrying click action\n-       - waiting 100ms\n-     56 × waiting for element to be visible, enabled and stable\n-        - element is visible, enabled and stable\n-        - scrolling into view if needed\n-        - done scrolling\n-        - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-      - retrying click action\n-        - waiting 500ms\n\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-004",
        "status": "PASS",
        "durationMs": 22615,
        "executedAt": "2026-11-25T09:46:51",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 465,
      "name": "AUTO battalion-internal-requests-dev-20261125-ui-retest",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 105,
      "testPlanName": "AUTO TP REQ-BAT-INTERNAL-REQUESTS",
      "startedAt": "2026-11-25T07:49:06.297014",
      "completedAt": "2026-11-25T07:49:06.426285",
      "createdAt": "2026-11-25T07:49:06.297179",
      "items": [
        {
          "id": 22490,
          "testId": "TC-BIR-UI-001",
          "title": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4324972333372511057\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-sources-7481-other-cancel\\\"]\")\n-     - locator resolved to <button type=\"button\" data-size=\"icon\" data-slot=\"button\" data-variant=\"ghost\" data-testid=\"location-request-sources-7481-other-cancel\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-']…>…</button>\n-   - attempting click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is not stable\n-   - retrying click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is visible, enabled and stable\n-     - scrolling into view if needed\n-     - done scrolling\n-     - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-   - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is visible, enabled and stable\n-       - scrolling into view if needed\n-       - done scrolling\n-       - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-     - retrying click action\n-       - waiting 100ms\n-     56 × waiting for element to be visible, enabled and stable\n-        - element is visible, enabled and stable\n-        - scrolling into view if needed\n-        - done scrolling\n-        - <div data-slot=\"alert-dialog-header\" class=\"grid grid-rows-[auto_1fr] place-items-center gap-1.5 text-center has-data-[slot=alert-dialog-media]:grid-rows-[auto_auto_1fr] has-data-[slot=alert-dialog-media]:gap-x-4 sm:group-data-[size=default]/alert-dialog-content:place-items-start sm:group-data-[size=default]/alert-dialog-content:text-left sm:group-data-[size=default]/alert-dialog-content:has-data-[slot=alert-dialog-media]:grid-rows-[auto_1fr]\">…</div> from <div tabindex=\"-1\" id=\"radix-_r_14_\" data-state=\"open\" role=\"alertdialog\" data-size=\"default\" aria-labelledby=\"radix-_r_15_\" aria-describedby=\"radix-_r_16_\" data-slot=\"alert-dialog-content\" class=\"data-open:animate-in data-closed:animate-out data-closed:fade-out-0 data-open:fade-in-0 data-closed:zoom-out-95 data-open:zoom-in-95 bg-background ring-foreground/10 gap-4 rounded-xl p-4 ring-1 duration-100 data-[size=default]:max-w-xs data-[size=sm]:max-w-xs data-[size=default]:sm:max-w-sm group/alert-di…>…</div> subtree intercepts pointer events\n-      - retrying click action\n-        - waiting 500ms\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-001",
          "executedAt": "2026-11-25T09:45:57"
        },
        {
          "id": 22491,
          "testId": "TC-BIR-UI-004",
          "title": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-004",
          "executedAt": "2026-11-25T09:46:51"
        }
      ]
    },
    "importResponse": {
      "runId": 465,
      "matched": 2,
      "created": 2,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-BIR-UI-001",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BIR-UI-004",
        "executionStatus": "PASS"
      }
    ]
  },
  "configurationFailures": []
}
```
