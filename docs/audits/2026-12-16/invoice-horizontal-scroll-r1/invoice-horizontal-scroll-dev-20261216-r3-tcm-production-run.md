# Verified TCM run

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 668,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 668,
    "name": "AUTO invoice-horizontal-scroll-dev-20261216-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-16T12:48:40.393218",
    "completedAt": "2026-12-16T12:48:40.535047",
    "createdAt": "2026-12-16T12:48:40.393334",
    "items": [
      {
        "id": 22236,
        "testId": "TC-SIF-UI-019",
        "title": "Форма з надходження без горизонтального скролу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-019",
        "executedAt": "2026-12-16T14:42:23"
      },
      {
        "id": 22237,
        "testId": "TC-SIF-UI-020",
        "title": "Довга назва й кілька позицій без обрізання форми",
        "status": "FAIL",
        "actualResult": "ENV/AUTH: failure screenshot shows Keycloak login; layout assertions were not reached. Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-supplier\\\"]\")\n-     - locator resolved to <input value=\"\" type=\"text\" role=\"combobox\" autocorrect=\"off\" data-list-empty=\"\" autocomplete=\"off\" spellcheck=\"false\" id=\"base-ui-_r_1t_\" autocapitalize=\"none\" aria-expanded=\"false\" aria-haspopup=\"listbox\" aria-autocomplete=\"list\" data-slot=\"input-group-control\" placeholder=\"Пошук постачальника...\" data-testid=\"supplier-invoice-form-supplier\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 ari…/>\n-   - attempting click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is visible, enabled and stable\n-     - scrolling into view if needed\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-020",
        "executedAt": "2026-12-16T14:41:16"
      }
    ]
  },
  "cases": [
    {
      "id": 2899,
      "testId": "TC-SIF-UI-019",
      "title": "Форма з надходження без горизонтального скролу",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#receiptInvoiceDialogFitsWithoutHorizontalScroll",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Chromium; ADMIN; динамічні parent/supplier/recipient/service та ресурси. Tracked cleanup навіть після FAIL; GET active=false. Перегони не потрібні: вимога про геометрію UI.",
      "testData": null,
      "expectedResult": "scrollWidth≤clientWidth (допуск округлення 1 px); усі поля/кнопки в горизонтальних межах діалогу й viewport; вкладених горизонтальних скролів немає. Вертикальна прокрутка дозволена. Нова накладна не створена, надходження/контрольна накладна незмінні; stock=5, контрольні залишки=0.",
      "tags": "supplier-invoice,layout,horizontal-scroll,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-019"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:42:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1254,
      "acId": "AC-12",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний постачальник із контролем документів; ресурс із довгою назвою як на скріншоті, з маркером прогону; надходження 5 без накладної; контрольна чернетка. Контроль → відфільтрувати постачальника → Внести накладну з цього надходження; заповнити номер і службу. На 1083×834, 768×900, 1366×900 зняти геометрію та скріншоти форми й футера; Скасувати; GET.",
          "expectedText": "scrollWidth≤clientWidth (допуск округлення 1 px); усі поля/кнопки в горизонтальних межах діалогу й viewport; вкладених горизонтальних скролів немає. Вертикальна прокрутка дозволена. Нова накладна не створена, надходження/контрольна накладна незмінні; stock=5, контрольні залишки=0."
        }
      ],
      "createdAt": "2026-12-16T12:35:35.64092",
      "updatedAt": "2026-12-16T12:48:40.484768"
    },
    {
      "id": 2900,
      "testId": "TC-SIF-UI-020",
      "title": "Довга назва й кілька позицій без обрізання форми",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#longNamesAndMultiplePositionsFitInvoiceDialog",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Chromium; ADMIN; динамічні parent/supplier/recipient/service та ресурси. Tracked cleanup навіть після FAIL; GET active=false. Перегони не потрібні: вимога про геометрію UI.",
      "testData": null,
      "expectedResult": "Немає горизонтального переповнення чи обрізаних полів/кнопок, включно з футером; після видалення рядка назва першого збережена у формі; після скасування немає нових моделей/накладних, каталог і запаси незмінні.",
      "tags": "supplier-invoice,layout,horizontal-scroll,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-020"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:41:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1254,
      "acId": "AC-12",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реєстр → Нова накладна; власний постачальник/служба; Майно → довга нова назва → Створити модель. Довга назва документа; додати другу позицію. Геометрія/скріншоти на 1083×834, 768×900, 1366×900; видалити другу позицію; Скасувати; повторний GET реєстру, каталогу й запасів.",
          "expectedText": "Немає горизонтального переповнення чи обрізаних полів/кнопок, включно з футером; після видалення рядка назва першого збережена у формі; після скасування немає нових моделей/накладних, каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-16T12:36:17.261741",
      "updatedAt": "2026-12-16T12:48:40.54416"
    }
  ],
  "readbackVerified": true
}
```
