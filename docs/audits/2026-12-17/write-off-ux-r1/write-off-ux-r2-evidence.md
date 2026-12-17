# write-off-ux-r2

Generated TestNG/Allure proof. ERP dev.

Tests: PASS 5; FAIL 5; SKIP 0.

| Class / method | Result | Evidence |
|---|---|---|
| WriteOffUxUiTest#expenseFiltersSummaryAndExcel | FAIL | [TC-WOUX-UI-002 - failure](write-off-ux-r2/5f6ba4cc-6efe-4145-b15b-444c2898801d-attachment.png) |
| WriteOffUxUiTest#fullTextTooltips | PASS | [TC-WOUX-UI-004 — full expense description](write-off-ux-r2/4b98b4a7-f867-473a-8e86-2ad746b32790-attachment.png); [TC-WOUX-UI-004 — full MShP reason](write-off-ux-r2/78451cfe-8f66-4f9e-834f-09fb63d3af25-attachment.png); [TC-WOUX-UI-004 — full MShP comment](write-off-ux-r2/99db1d58-53ed-4b6b-9eb7-d2c8eb0cf00a-attachment.png); [TC-WOUX-UI-004 - final state](write-off-ux-r2/af655f71-429c-48b7-9abd-098591f5dbf5-attachment.png) |
| WriteOffUxUiTest#narrowFilterLayout | FAIL | [TC-WOUX-UI-005 - failure](write-off-ux-r2/c7c15c17-b26d-4151-aa23-abfd152a6310-attachment.png) |
| WriteOffUxUiTest#reasonFiltersSummaryAndExcel | FAIL | [TC-WOUX-UI-003 - failure](write-off-ux-r2/c57b5b22-f2ad-4a16-9fc8-2514d1f8369d-attachment.png) |
| WriteOffUxUiTest#sharedControlsAndCreation | FAIL | [TC-WOUX-UI-001 - failure](write-off-ux-r2/d7014d2f-a09c-4281-84d2-2cf00c7e4918-attachment.png) |
| ExpenseWriteOffUiTest#descriptionFiltersAndExcel | PASS | [TC-EXP-UI-004 — combined filter and summary](write-off-ux-r2/4bbbdcdf-61b9-4e10-aaa2-8db4edf790cc-attachment.png); [TC-EXP-UI-004 — MShP description filter after completed navigation](write-off-ux-r2/130f46e0-1106-4148-98ff-1183f3da6513-attachment.png); [TC-EXP-UI-004 - final state](write-off-ux-r2/d2cc131a-5e3b-48d8-aff0-3058fdec61ea-attachment.png) |
| ExpenseWriteOffUiTest#fullDescriptionTooltip | PASS | [TC-EXP-UI-007 — full description on hover](write-off-ux-r2/5d776680-f417-4ae2-8a29-6415bcbaa5e8-attachment.png); [TC-EXP-UI-007 - final state](write-off-ux-r2/826380e3-e7ff-49a5-8e79-3fbefc9af9e5-attachment.png) |
| ExpenseWriteOffUiTest#deniedUserCannotOpenExpense | FAIL | [TC-EXP-UI-006 - failure](write-off-ux-r2/3cbf3213-8e09-4f1a-a2cf-5787e289ae56-attachment.png) |
| LowValueWriteOffExportUiTest#exportsCategoriesAndLocations | PASS | [TC-MSHP-XLSX-UI-003 — категорія та всі локації](write-off-ux-r2/f69e5c82-fbb2-4a94-945f-6a28a03d3b89-attachment.png); [TC-MSHP-XLSX-UI-003 — категорія та локація A](write-off-ux-r2/d9566636-9dad-4797-b71f-28e9486e2741-attachment.png); [TC-MSHP-XLSX-UI-003 — категорія та локація B](write-off-ux-r2/fcc43ca7-0c8f-4feb-aeb9-a0812bc368f3-attachment.png); [TC-MSHP-XLSX-UI-003 — контрольна категорія](write-off-ux-r2/7a8442e2-29b8-4eab-b0b1-59b72d7a4831-attachment.png); [TC-MSHP-XLSX-UI-003 - final state](write-off-ux-r2/355713bf-a9ca-4491-8b06-375c6db940ae-attachment.png); [Списання малоцінки.xlsx](write-off-ux-r2/c6c873f5-1c1f-4752-baee-a2f9ea276458-attachment.xlsx); [Списання малоцінки.xlsx](write-off-ux-r2/dabc9b86-9afd-494d-af06-78eaba70c1fe-attachment.xlsx); [Списання малоцінки.xlsx](write-off-ux-r2/5216b5e4-094a-4142-8bfe-4b2a4be3ebb8-attachment.xlsx); [Списання малоцінки.xlsx](write-off-ux-r2/f64e82ae-08a1-40ca-8166-33afd67a92d7-attachment.xlsx) |
| LowValueWriteOffExportUiTest#enforcesHistoryReadPermission | PASS | [TC-MSHP-XLSX-UI-008 — користувачу без права заборонено](write-off-ux-r2/92a3ca5a-8f24-4722-9ab1-f53be7112933-attachment.png); [TC-MSHP-XLSX-UI-008 — Бухгалтер читає історію](write-off-ux-r2/ff318f5a-f529-4e83-8b0f-bb9c1f72340a-attachment.png); [TC-MSHP-XLSX-UI-008 - final state](write-off-ux-r2/2ff9486c-1583-42ad-be4b-d4c02395f04c-attachment.png); [Списання малоцінки.xlsx](write-off-ux-r2/4158ce01-776e-4a85-80f5-21d8f7250a5e-attachment.xlsx) |

## expenseFiltersSummaryAndExcel

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"expense-write-offs-filter-categories-item-1\"]")
```


## narrowFilterLayout

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-18321790757146380751\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("[data-sidebar='sidebar']").getByRole(AriaRole.COMBOBOX).first()
```


## reasonFiltersSummaryAndExcel

```text
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("[data-radix-popper-content-wrapper] [data-slot='calendar']").first().locator("button[data-day='17.12.2026'], button[data-day='17.12.2026']").first()
```


## sharedControlsAndCreation

```text
Expecting actual:
  ["Пошук за описом ", "Назва ресурсу ", "Категорії ", "Період "]
to contain exactly (and in same order):
  ["Пошук за описом", "Назва ресурсу", "Категорії", "Період"]
but some elements were not found:
  ["Пошук за описом", "Назва ресурсу", "Категорії", "Період"]
and others were not expected:
  ["Пошук за описом ", "Назва ресурсу ", "Категорії ", "Період "]
```


## deniedUserCannotOpenExpense

```text
com/erp/models/response/UserModelResponse$UserModelResponseBuilder
```


## Configuration and cleanup

```json
[
  [
    "cleanup",
    "PASS"
  ],
  [
    "cleanupExpense",
    "PASS"
  ],
  [
    "cleanupExportData",
    "PASS"
  ]
]
```
