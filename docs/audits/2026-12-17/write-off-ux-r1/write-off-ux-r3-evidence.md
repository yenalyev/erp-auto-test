# write-off-ux-r3

Generated TestNG/Allure proof. ERP dev.

Tests: PASS 5; FAIL 5; SKIP 0.

| Class / method | Result | Evidence |
|---|---|---|
| WriteOffUxUiTest#expenseFiltersSummaryAndExcel | FAIL | [TC-WOUX-UI-002 - failure](write-off-ux-r3/ffd772b5-1deb-41f1-95e8-cdfc82ff0d57-attachment.png) |
| WriteOffUxUiTest#fullTextTooltips | FAIL | [TC-WOUX-UI-004 - failure](write-off-ux-r3/1bf45c06-23e2-4e50-96db-a7cee93233d8-attachment.png) |
| WriteOffUxUiTest#narrowFilterLayout | FAIL | [TC-WOUX-UI-005 - failure](write-off-ux-r3/ffa3eb63-e15d-4bd0-b59d-5281c91c077e-attachment.png) |
| WriteOffUxUiTest#reasonFiltersSummaryAndExcel | FAIL | [TC-WOUX-UI-003 - failure](write-off-ux-r3/95084439-cba5-4c7c-80a3-5e2eff2658d9-attachment.png) |
| WriteOffUxUiTest#sharedControlsAndCreation | FAIL | [TC-WOUX-UI-001 — reset tooltip true](write-off-ux-r3/6a636f92-909a-4eaf-8d08-b2b1cd106c57-attachment.png); [TC-WOUX-UI-001 - failure](write-off-ux-r3/27ba0df4-4b47-4a01-8fd7-fd3e979a8e7e-attachment.png) |
| ExpenseWriteOffUiTest#descriptionFiltersAndExcel | PASS | [TC-EXP-UI-004 — combined filter and summary](write-off-ux-r3/7bc13f2a-425e-4b0b-a5e1-68f7022c6cea-attachment.png); [TC-EXP-UI-004 — MShP description filter after completed navigation](write-off-ux-r3/e25db790-d87c-48c0-b816-6d72c2ca594d-attachment.png); [TC-EXP-UI-004 - final state](write-off-ux-r3/b9cab798-4073-4c69-9462-a5e87219017d-attachment.png) |
| ExpenseWriteOffUiTest#fullDescriptionTooltip | PASS | [TC-EXP-UI-007 — full description on hover](write-off-ux-r3/d4dd4a6c-140c-40fb-acd3-aef310394b3a-attachment.png); [TC-EXP-UI-007 - final state](write-off-ux-r3/d3c46874-eff6-446c-9299-6a13056a1f7e-attachment.png) |
| ExpenseWriteOffUiTest#deniedUserCannotOpenExpense | PASS | [TC-EXP-UI-006 — direct route denied](write-off-ux-r3/6a4ac8b0-0589-493b-adb1-d9da8640503e-attachment.png); [TC-EXP-UI-006 - final state](write-off-ux-r3/93287589-72ce-4438-95e0-1b5d0658f069-attachment.png) |
| LowValueWriteOffExportUiTest#exportsCategoriesAndLocations | PASS | [TC-MSHP-XLSX-UI-003 — категорія та всі локації](write-off-ux-r3/a0d7f8bb-4e15-4901-be1a-8382a0536e74-attachment.png); [TC-MSHP-XLSX-UI-003 — категорія та локація A](write-off-ux-r3/b3763a1a-1e0f-4efc-bb3d-14acde1efc90-attachment.png); [TC-MSHP-XLSX-UI-003 — категорія та локація B](write-off-ux-r3/10e23be9-e251-4126-b245-8bdb6405ff35-attachment.png); [TC-MSHP-XLSX-UI-003 — контрольна категорія](write-off-ux-r3/2aed7156-43b8-492d-90f6-6728f30f41f9-attachment.png); [TC-MSHP-XLSX-UI-003 - final state](write-off-ux-r3/60430703-e8ff-4257-bb76-4f67615fb885-attachment.png); [Списання малоцінки.xlsx](write-off-ux-r3/e7708ffb-fdf3-4ef6-abab-1f9a005db34a-attachment.xlsx); [Списання малоцінки.xlsx](write-off-ux-r3/3b15eae9-e376-49ed-9b73-5a1d5a725333-attachment.xlsx); [Списання малоцінки.xlsx](write-off-ux-r3/e44a5663-3839-4648-9700-288eef0195a6-attachment.xlsx); [Списання малоцінки.xlsx](write-off-ux-r3/7680b222-10c5-42f7-9768-19aa2760bc85-attachment.xlsx) |
| LowValueWriteOffExportUiTest#enforcesHistoryReadPermission | PASS | [TC-MSHP-XLSX-UI-008 — користувачу без права заборонено](write-off-ux-r3/5993012b-977d-4efc-9233-6d7773d3887f-attachment.png); [TC-MSHP-XLSX-UI-008 — Бухгалтер читає історію](write-off-ux-r3/36de332a-c234-4002-a238-a91f720e3da5-attachment.png); [TC-MSHP-XLSX-UI-008 - final state](write-off-ux-r3/47da8f79-8fe2-4d9e-b671-31fe61e0d444-attachment.png); [Списання малоцінки.xlsx](write-off-ux-r3/45e73bdd-77c2-45b3-9ea6-2d266786f713-attachment.xlsx) |

## expenseFiltersSummaryAndExcel

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-8781872524184100275\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-8781872524184100275\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-8781872524184100275\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-8781872524184100275\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-8781872524184100275\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"expense-write-offs-filter-categories-item-1\"]")
```


## fullTextTooltips

```text
Locator expected to contain regex: Списань:\s*1(?:\s|$)
Received: Списань: 1Позицій ресурсів: 1Людино-годин: 1.5 год

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"expense-write-offs-statistics\"]")
    9 × locator resolved to <div data-testid="expense-write-offs-statistics" class="mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground">…</div>
      - unexpected value "Списань: 1Позицій ресурсів: 1Людино-годин: 1.5 год"
```


## narrowFilterLayout

```text
Locator expected to contain regex: Списань:\s*0(?:\s|$)
Received: Списань: 0Позицій ресурсів: 0Людино-годин: 0 год

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"expense-write-offs-statistics\"]")
    2 × locator resolved to <div data-testid="expense-write-offs-statistics" class="mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground">…</div>
      - unexpected value "Списань: 2Позицій ресурсів: 2Людино-годин: 3 год"
    7 × locator resolved to <div data-testid="expense-write-offs-statistics" class="mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground">…</div>
      - unexpected value "Списань: 0Позицій ресурсів: 0Людино-годин: 0 год"
```


## reasonFiltersSummaryAndExcel

```text
Locator expected to contain regex: Списань:\s*1(?:\s|$)
Received: Списань: 1Позицій ресурсів: 1

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"low-value-write-off-statistics\"]")
    9 × locator resolved to <div data-testid="low-value-write-off-statistics" class="mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground">…</div>
      - unexpected value "Списань: 1Позицій ресурсів: 1"
```


## sharedControlsAndCreation

```text
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Люди · люд-год").setExact(true))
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
