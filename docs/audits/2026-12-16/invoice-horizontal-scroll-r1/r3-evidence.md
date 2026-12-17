# invoice-horizontal-scroll-dev-20261216-r3

TestNG: `{'ignored': '0', 'total': '2', 'passed': '1', 'failed': '1', 'skipped': '0'}`. Cases: `{'PASS': 1, 'FAIL': 1}`.

Configuration failures: 0.

| TC | Ширина | Стан | scrollWidth / clientWidth | Проблеми |
|---|---|---|---|---|
| TC-SIF-UI-019 | 1083 | initial bounds | 894 / 894 | 0 |
| TC-SIF-UI-019 | 1083 | footer bounds | 894 / 894 | 0 |
| TC-SIF-UI-019 | 768 | initial bounds | 766 / 766 | 0 |
| TC-SIF-UI-019 | 768 | footer bounds | 766 / 766 | 0 |
| TC-SIF-UI-019 | 1366 | initial bounds | 894 / 894 | 0 |
| TC-SIF-UI-019 | 1366 | footer bounds | 894 / 894 | 0 |

## TC-SIF-UI-019 — PASS

- [TC-SIF-UI-019 — 1083x834 before footer](r3/a23f2ca1-cc13-430d-afe8-522e5ad7728d-attachment.png)
- [TC-SIF-UI-019 — 1083x834 footer](r3/7be00a91-f5cd-47d0-84a3-655847c6c16f-attachment.png)
- [TC-SIF-UI-019 — 768x900 before footer](r3/acd401a5-6eec-4fa5-a68f-8263e28d3c8d-attachment.png)
- [TC-SIF-UI-019 — 768x900 footer](r3/3e0a0ae9-0462-4337-a549-e07785983c0c-attachment.png)
- [TC-SIF-UI-019 — 1366x900 before footer](r3/f22bd074-eb0c-4485-96c4-bacf5b4248b6-attachment.png)
- [TC-SIF-UI-019 — 1366x900 footer](r3/29caa6eb-1cf6-4daa-84d5-585fcf7d68fb-attachment.png)
- [TC-SIF-UI-019 - final state](r3/6ce2b0fd-d0eb-40c0-86a0-ce6ba7847300-attachment.png)
- [TC-SIF-UI-019 — 1083x834 initial bounds](r3/915dfc12-c630-470c-bab9-9b9b0fa70210-attachment.md)
- [TC-SIF-UI-019 — 1083x834 footer bounds](r3/3f53defe-cb97-4897-a8bf-504164408ddb-attachment.md)
- [TC-SIF-UI-019 — 768x900 initial bounds](r3/2d7ec106-4355-4c4e-90bc-9cc81a6a8fd6-attachment.md)
- [TC-SIF-UI-019 — 768x900 footer bounds](r3/400b993e-c2ed-478d-95a9-0043d11e451d-attachment.md)
- [TC-SIF-UI-019 — 1366x900 initial bounds](r3/f5a108c0-f4d7-456d-939c-1c76d8a9bb4d-attachment.md)
- [TC-SIF-UI-019 — 1366x900 footer bounds](r3/b0b07401-16ec-4876-949b-12ca1e13ea26-attachment.md)
- [Supplier flow cleanup](r3/dccd1cb5-9813-4bbc-a7cb-9b2e9f2cd899-attachment.md)
- [Cleanup resource 18521](r3/861e5808-a061-4d5e-8111-f75ce2f8d950-attachment.md)
- [Cleanup resource 18522](r3/890d996f-c525-48cb-9af8-c76af88009f0-attachment.md)
- [Cleanup resource 18523](r3/6499e9fa-4182-4012-bc84-b38b58c48b09-attachment.md)
- [Cleanup storage 17523](r3/5a81a3f8-c508-496e-9bd7-91859ca1e8be-attachment.md)
- [Cleanup storage 17524](r3/3d32fb2b-e061-4e7b-8764-e5048df7ccca-attachment.md)
- [Cleanup storage 17525](r3/5d162686-3aff-45fd-b5f3-b57217894fb3-attachment.md)

## TC-SIF-UI-020 — FAIL

```
ENV/AUTH: failure screenshot shows Keycloak login; layout assertions were not reached. Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-4241360664701623326\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-form-supplier\"]")
-     - locator resolved to <input value="" type="text" role="combobox" autocorrect="off" data-list-empty="" autocomplete="off" spellcheck="false" id="base-ui-_r_1t_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" data-slot="input-group-control" placeholder="Пошук постачальника..." data-testid="supplier-invoice-form-supplier" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 ari…/>
-   - attempting click action
-     - waiting for element to be visible, enabled and stable
-     - element is visible, enabled and stable
-     - scrolling into view if needed

```

- [TC-SIF-UI-020 - failure](r3/c5950eaf-cab7-4a41-a29d-73aab9c944d5-attachment.png)
- [Supplier flow cleanup](r3/8403c176-a087-411c-9ab7-2ec663829076-attachment.md)
- [Cleanup resource 18518](r3/a09dbd88-a9d4-4537-b3e4-c85615fe6e29-attachment.md)
- [Cleanup resource 18519](r3/5b2124b0-962d-48f7-afe7-884d5eb5fc7f-attachment.md)
- [Cleanup storage 17516](r3/404a685c-4708-4ca2-81bd-1b4f988cac72-attachment.md)
- [Cleanup storage 17517](r3/6dda68fd-8227-4cc4-8097-f7f56287e0a0-attachment.md)
- [Cleanup storage 17518](r3/a54476bd-c8d8-4622-b692-c7d46dd87f41-attachment.md)

## Configuration / cleanup / geometry readback

```json
{
  "configurationFailures": [],
  "cleanup": [
    {
      "testId": "TC-SIF-UI-019",
      "label": "Supplier flow cleanup",
      "value": "invoices=[250]; service=17526; errors=0"
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "Cleanup resource 18521",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "Cleanup resource 18522",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "Cleanup resource 18523",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "Cleanup storage 17523",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "Cleanup storage 17524",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "Cleanup storage 17525",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-020",
      "label": "Supplier flow cleanup",
      "value": "invoices=[]; service=17519; errors=0"
    },
    {
      "testId": "TC-SIF-UI-020",
      "label": "Cleanup resource 18518",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-020",
      "label": "Cleanup resource 18519",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-020",
      "label": "Cleanup storage 17516",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-020",
      "label": "Cleanup storage 17517",
      "value": "active=false"
    },
    {
      "testId": "TC-SIF-UI-020",
      "label": "Cleanup storage 17518",
      "value": "active=false"
    }
  ],
  "tests": [
    {
      "testId": "TC-SIF-UI-019",
      "status": "PASS",
      "error": "",
      "evidence": [
        "[TC-SIF-UI-019 — 1083x834 before footer](r3/a23f2ca1-cc13-430d-afe8-522e5ad7728d-attachment.png)",
        "[TC-SIF-UI-019 — 1083x834 footer](r3/7be00a91-f5cd-47d0-84a3-655847c6c16f-attachment.png)",
        "[TC-SIF-UI-019 — 768x900 before footer](r3/acd401a5-6eec-4fa5-a68f-8263e28d3c8d-attachment.png)",
        "[TC-SIF-UI-019 — 768x900 footer](r3/3e0a0ae9-0462-4337-a549-e07785983c0c-attachment.png)",
        "[TC-SIF-UI-019 — 1366x900 before footer](r3/f22bd074-eb0c-4485-96c4-bacf5b4248b6-attachment.png)",
        "[TC-SIF-UI-019 — 1366x900 footer](r3/29caa6eb-1cf6-4daa-84d5-585fcf7d68fb-attachment.png)",
        "[TC-SIF-UI-019 - final state](r3/6ce2b0fd-d0eb-40c0-86a0-ce6ba7847300-attachment.png)",
        "[TC-SIF-UI-019 — 1083x834 initial bounds](r3/915dfc12-c630-470c-bab9-9b9b0fa70210-attachment.md)",
        "[TC-SIF-UI-019 — 1083x834 footer bounds](r3/3f53defe-cb97-4897-a8bf-504164408ddb-attachment.md)",
        "[TC-SIF-UI-019 — 768x900 initial bounds](r3/2d7ec106-4355-4c4e-90bc-9cc81a6a8fd6-attachment.md)",
        "[TC-SIF-UI-019 — 768x900 footer bounds](r3/400b993e-c2ed-478d-95a9-0043d11e451d-attachment.md)",
        "[TC-SIF-UI-019 — 1366x900 initial bounds](r3/f5a108c0-f4d7-456d-939c-1c76d8a9bb4d-attachment.md)",
        "[TC-SIF-UI-019 — 1366x900 footer bounds](r3/b0b07401-16ec-4876-949b-12ca1e13ea26-attachment.md)",
        "[Supplier flow cleanup](r3/dccd1cb5-9813-4bbc-a7cb-9b2e9f2cd899-attachment.md)",
        "[Cleanup resource 18521](r3/861e5808-a061-4d5e-8111-f75ce2f8d950-attachment.md)",
        "[Cleanup resource 18522](r3/890d996f-c525-48cb-9af8-c76af88009f0-attachment.md)",
        "[Cleanup resource 18523](r3/6499e9fa-4182-4012-bc84-b38b58c48b09-attachment.md)",
        "[Cleanup storage 17523](r3/5a81a3f8-c508-496e-9bd7-91859ca1e8be-attachment.md)",
        "[Cleanup storage 17524](r3/3d32fb2b-e061-4e7b-8764-e5048df7ccca-attachment.md)",
        "[Cleanup storage 17525](r3/5d162686-3aff-45fd-b5f3-b57217894fb3-attachment.md)"
      ],
      "afterFixtures": [
        {
          "name": "uiTestTeardown",
          "status": "passed"
        },
        {
          "name": "cleanupFlow",
          "status": "passed"
        },
        {
          "name": "classTeardown",
          "status": "passed"
        },
        {
          "name": "testTeardown",
          "status": "passed"
        }
      ]
    },
    {
      "testId": "TC-SIF-UI-020",
      "status": "FAIL",
      "error": "ENV/AUTH: failure screenshot shows Keycloak login; layout assertions were not reached. Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4241360664701623326\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-supplier\\\"]\")\n-     - locator resolved to <input value=\"\" type=\"text\" role=\"combobox\" autocorrect=\"off\" data-list-empty=\"\" autocomplete=\"off\" spellcheck=\"false\" id=\"base-ui-_r_1t_\" autocapitalize=\"none\" aria-expanded=\"false\" aria-haspopup=\"listbox\" aria-autocomplete=\"list\" data-slot=\"input-group-control\" placeholder=\"Пошук постачальника...\" data-testid=\"supplier-invoice-form-supplier\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 ari…/>\n-   - attempting click action\n-     - waiting for element to be visible, enabled and stable\n-     - element is visible, enabled and stable\n-     - scrolling into view if needed\n",
      "evidence": [
        "[TC-SIF-UI-020 - failure](r3/c5950eaf-cab7-4a41-a29d-73aab9c944d5-attachment.png)",
        "[Supplier flow cleanup](r3/8403c176-a087-411c-9ab7-2ec663829076-attachment.md)",
        "[Cleanup resource 18518](r3/a09dbd88-a9d4-4537-b3e4-c85615fe6e29-attachment.md)",
        "[Cleanup resource 18519](r3/5b2124b0-962d-48f7-afe7-884d5eb5fc7f-attachment.md)",
        "[Cleanup storage 17516](r3/404a685c-4708-4ca2-81bd-1b4f988cac72-attachment.md)",
        "[Cleanup storage 17517](r3/6dda68fd-8227-4cc4-8097-f7f56287e0a0-attachment.md)",
        "[Cleanup storage 17518](r3/a54476bd-c8d8-4622-b692-c7d46dd87f41-attachment.md)"
      ],
      "afterFixtures": [
        {
          "name": "testTeardown",
          "status": "passed"
        },
        {
          "name": "classTeardown",
          "status": "passed"
        },
        {
          "name": "uiTestTeardown",
          "status": "passed"
        },
        {
          "name": "cleanupFlow",
          "status": "passed"
        }
      ]
    }
  ],
  "geometry": [
    {
      "testId": "TC-SIF-UI-019",
      "label": "TC-SIF-UI-019 — 1083x834 initial bounds",
      "viewport": 1083,
      "clientWidth": 894,
      "scrollWidth": 894,
      "scrollLeft": 0,
      "controls": [
        {
          "id": "supplier-invoice-form-excel",
          "left": 118.5,
          "right": 358.625,
          "width": 240.125
        },
        {
          "id": "supplier-invoice-form-supplier",
          "left": 119.5,
          "right": 936.296875,
          "width": 816.796875
        },
        {
          "id": "",
          "left": 936.296875,
          "right": 960.296875,
          "width": 24
        },
        {
          "id": "",
          "left": 93.5,
          "right": 94.5,
          "width": 1
        },
        {
          "id": "supplier-invoice-form-number",
          "left": 118.5,
          "right": 533.5,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-date",
          "left": 549.5,
          "right": 964.5,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-service-14895",
          "left": 118.5,
          "right": 134.5,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-15066",
          "left": 265.0625,
          "right": 281.0625,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-17526",
          "left": 398.953125,
          "right": 414.953125,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-comment",
          "left": 118.5,
          "right": 964.5,
          "width": 846
        },
        {
          "id": "supplier-invoice-form-add-files",
          "left": 118.5,
          "right": 394.796875,
          "width": 276.296875
        },
        {
          "id": "supplier-invoice-form-add-line",
          "left": 817.8125,
          "right": 964.5,
          "width": 146.6875
        },
        {
          "id": "supplier-invoice-form-line-0-kind",
          "left": 131.5,
          "right": 307.5,
          "width": 176
        },
        {
          "id": "IP47531fecd040 3D, Блок керування Аналакі-2, блок запобіжників",
          "left": 319.5,
          "right": 659.5,
          "width": 340
        },
        {
          "id": "supplier-invoice-form-line-0-amount",
          "left": 671.5,
          "right": 783.5,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-price",
          "left": 795.5,
          "right": 907.5,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-remove",
          "left": 919.5,
          "right": 951.5,
          "width": 32
        },
        {
          "id": "supplier-invoice-form-line-0-nomenclature-code",
          "left": 131.5,
          "right": 515.5,
          "width": 384
        },
        {
          "id": "supplier-invoice-form-line-0-document-unit",
          "left": 527.5,
          "right": 639.5,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-grade",
          "left": 651.5,
          "right": 795.5,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-sum",
          "left": 807.5,
          "right": 951.5,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-accounting",
          "left": 131.5,
          "right": 951.5,
          "width": 820
        },
        {
          "id": "supplier-invoice-form-search-receipts",
          "left": 118.5,
          "right": 296.59375,
          "width": 178.09375
        },
        {
          "id": "supplier-invoice-form-cancel",
          "left": 547.109375,
          "right": 642.21875,
          "width": 95.109375
        },
        {
          "id": "supplier-invoice-form-save-draft",
          "left": 650.21875,
          "right": 804.421875,
          "width": 154.203125
        },
        {
          "id": "supplier-invoice-form-enter",
          "left": 812.421875,
          "right": 964.5,
          "width": 152.078125
        },
        {
          "id": "Close",
          "left": 956.5,
          "right": 972.5,
          "width": 16
        }
      ],
      "issues": []
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "TC-SIF-UI-019 — 1083x834 footer bounds",
      "viewport": 1083,
      "clientWidth": 894,
      "scrollWidth": 894,
      "scrollLeft": 0,
      "controls": [
        {
          "id": "supplier-invoice-form-excel",
          "left": 118.5,
          "right": 358.625,
          "width": 240.125
        },
        {
          "id": "supplier-invoice-form-supplier",
          "left": 119.5,
          "right": 936.296875,
          "width": 816.796875
        },
        {
          "id": "",
          "left": 936.296875,
          "right": 960.296875,
          "width": 24
        },
        {
          "id": "",
          "left": 93.5,
          "right": 94.5,
          "width": 1
        },
        {
          "id": "supplier-invoice-form-number",
          "left": 118.5,
          "right": 533.5,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-date",
          "left": 549.5,
          "right": 964.5,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-service-14895",
          "left": 118.5,
          "right": 134.5,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-15066",
          "left": 265.0625,
          "right": 281.0625,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-17526",
          "left": 398.953125,
          "right": 414.953125,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-comment",
          "left": 118.5,
          "right": 964.5,
          "width": 846
        },
        {
          "id": "supplier-invoice-form-add-files",
          "left": 118.5,
          "right": 394.796875,
          "width": 276.296875
        },
        {
          "id": "supplier-invoice-form-add-line",
          "left": 817.8125,
          "right": 964.5,
          "width": 146.6875
        },
        {
          "id": "supplier-invoice-form-line-0-kind",
          "left": 131.5,
          "right": 307.5,
          "width": 176
        },
        {
          "id": "IP47531fecd040 3D, Блок керування Аналакі-2, блок запобіжників",
          "left": 319.5,
          "right": 659.5,
          "width": 340
        },
        {
          "id": "supplier-invoice-form-line-0-amount",
          "left": 671.5,
          "right": 783.5,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-price",
          "left": 795.5,
          "right": 907.5,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-remove",
          "left": 919.5,
          "right": 951.5,
          "width": 32
        },
        {
          "id": "supplier-invoice-form-line-0-nomenclature-code",
          "left": 131.5,
          "right": 515.5,
          "width": 384
        },
        {
          "id": "supplier-invoice-form-line-0-document-unit",
          "left": 527.5,
          "right": 639.5,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-grade",
          "left": 651.5,
          "right": 795.5,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-sum",
          "left": 807.5,
          "right": 951.5,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-accounting",
          "left": 131.5,
          "right": 951.5,
          "width": 820
        },
        {
          "id": "supplier-invoice-form-search-receipts",
          "left": 118.5,
          "right": 296.59375,
          "width": 178.09375
        },
        {
          "id": "supplier-invoice-form-cancel",
          "left": 547.109375,
          "right": 642.21875,
          "width": 95.109375
        },
        {
          "id": "supplier-invoice-form-save-draft",
          "left": 650.21875,
          "right": 804.421875,
          "width": 154.203125
        },
        {
          "id": "supplier-invoice-form-enter",
          "left": 812.421875,
          "right": 964.5,
          "width": 152.078125
        },
        {
          "id": "Close",
          "left": 956.5,
          "right": 972.5,
          "width": 16
        }
      ],
      "issues": []
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "TC-SIF-UI-019 — 768x900 initial bounds",
      "viewport": 768,
      "clientWidth": 766,
      "scrollWidth": 766,
      "scrollLeft": 0,
      "controls": [
        {
          "id": "supplier-invoice-form-excel",
          "left": 25,
          "right": 265.125,
          "width": 240.125
        },
        {
          "id": "supplier-invoice-form-supplier",
          "left": 26,
          "right": 714.796875,
          "width": 688.796875
        },
        {
          "id": "",
          "left": 714.796875,
          "right": 738.796875,
          "width": 24
        },
        {
          "id": "",
          "left": 0,
          "right": 1,
          "width": 1
        },
        {
          "id": "supplier-invoice-form-number",
          "left": 25,
          "right": 376,
          "width": 351
        },
        {
          "id": "supplier-invoice-form-date",
          "left": 392,
          "right": 743,
          "width": 351
        },
        {
          "id": "supplier-invoice-form-service-14895",
          "left": 25,
          "right": 41,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-15066",
          "left": 171.5625,
          "right": 187.5625,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-17526",
          "left": 305.453125,
          "right": 321.453125,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-comment",
          "left": 25,
          "right": 743,
          "width": 718
        },
        {
          "id": "supplier-invoice-form-add-files",
          "left": 25,
          "right": 301.296875,
          "width": 276.296875
        },
        {
          "id": "supplier-invoice-form-add-line",
          "left": 596.3125,
          "right": 743,
          "width": 146.6875
        },
        {
          "id": "supplier-invoice-form-line-0-kind",
          "left": 38,
          "right": 214,
          "width": 176
        },
        {
          "id": "IP47531fecd040 3D, Блок керування Аналакі-2, блок запобіжників",
          "left": 226,
          "right": 438,
          "width": 212
        },
        {
          "id": "supplier-invoice-form-line-0-amount",
          "left": 450,
          "right": 562,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-price",
          "left": 574,
          "right": 686,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-remove",
          "left": 698,
          "right": 730,
          "width": 32
        },
        {
          "id": "supplier-invoice-form-line-0-nomenclature-code",
          "left": 38,
          "right": 294,
          "width": 256
        },
        {
          "id": "supplier-invoice-form-line-0-document-unit",
          "left": 306,
          "right": 418,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-grade",
          "left": 430,
          "right": 574,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-sum",
          "left": 586,
          "right": 730,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-accounting",
          "left": 38,
          "right": 730,
          "width": 692
        },
        {
          "id": "supplier-invoice-form-search-receipts",
          "left": 25,
          "right": 203.09375,
          "width": 178.09375
        },
        {
          "id": "supplier-invoice-form-cancel",
          "left": 325.609375,
          "right": 420.71875,
          "width": 95.109375
        },
        {
          "id": "supplier-invoice-form-save-draft",
          "left": 428.71875,
          "right": 582.921875,
          "width": 154.203125
        },
        {
          "id": "supplier-invoice-form-enter",
          "left": 590.921875,
          "right": 743,
          "width": 152.078125
        },
        {
          "id": "Close",
          "left": 735,
          "right": 751,
          "width": 16
        }
      ],
      "issues": []
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "TC-SIF-UI-019 — 768x900 footer bounds",
      "viewport": 768,
      "clientWidth": 766,
      "scrollWidth": 766,
      "scrollLeft": 0,
      "controls": [
        {
          "id": "supplier-invoice-form-excel",
          "left": 25,
          "right": 265.125,
          "width": 240.125
        },
        {
          "id": "supplier-invoice-form-supplier",
          "left": 26,
          "right": 714.796875,
          "width": 688.796875
        },
        {
          "id": "",
          "left": 714.796875,
          "right": 738.796875,
          "width": 24
        },
        {
          "id": "",
          "left": 0,
          "right": 1,
          "width": 1
        },
        {
          "id": "supplier-invoice-form-number",
          "left": 25,
          "right": 376,
          "width": 351
        },
        {
          "id": "supplier-invoice-form-date",
          "left": 392,
          "right": 743,
          "width": 351
        },
        {
          "id": "supplier-invoice-form-service-14895",
          "left": 25,
          "right": 41,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-15066",
          "left": 171.5625,
          "right": 187.5625,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-17526",
          "left": 305.453125,
          "right": 321.453125,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-comment",
          "left": 25,
          "right": 743,
          "width": 718
        },
        {
          "id": "supplier-invoice-form-add-files",
          "left": 25,
          "right": 301.296875,
          "width": 276.296875
        },
        {
          "id": "supplier-invoice-form-add-line",
          "left": 596.3125,
          "right": 743,
          "width": 146.6875
        },
        {
          "id": "supplier-invoice-form-line-0-kind",
          "left": 38,
          "right": 214,
          "width": 176
        },
        {
          "id": "IP47531fecd040 3D, Блок керування Аналакі-2, блок запобіжників",
          "left": 226,
          "right": 438,
          "width": 212
        },
        {
          "id": "supplier-invoice-form-line-0-amount",
          "left": 450,
          "right": 562,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-price",
          "left": 574,
          "right": 686,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-remove",
          "left": 698,
          "right": 730,
          "width": 32
        },
        {
          "id": "supplier-invoice-form-line-0-nomenclature-code",
          "left": 38,
          "right": 294,
          "width": 256
        },
        {
          "id": "supplier-invoice-form-line-0-document-unit",
          "left": 306,
          "right": 418,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-grade",
          "left": 430,
          "right": 574,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-sum",
          "left": 586,
          "right": 730,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-accounting",
          "left": 38,
          "right": 730,
          "width": 692
        },
        {
          "id": "supplier-invoice-form-search-receipts",
          "left": 25,
          "right": 203.09375,
          "width": 178.09375
        },
        {
          "id": "supplier-invoice-form-cancel",
          "left": 325.609375,
          "right": 420.71875,
          "width": 95.109375
        },
        {
          "id": "supplier-invoice-form-save-draft",
          "left": 428.71875,
          "right": 582.921875,
          "width": 154.203125
        },
        {
          "id": "supplier-invoice-form-enter",
          "left": 590.921875,
          "right": 743,
          "width": 152.078125
        },
        {
          "id": "Close",
          "left": 735,
          "right": 751,
          "width": 16
        }
      ],
      "issues": []
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "TC-SIF-UI-019 — 1366x900 initial bounds",
      "viewport": 1366,
      "clientWidth": 894,
      "scrollWidth": 894,
      "scrollLeft": 0,
      "controls": [
        {
          "id": "supplier-invoice-form-excel",
          "left": 260,
          "right": 500.125,
          "width": 240.125
        },
        {
          "id": "supplier-invoice-form-supplier",
          "left": 261,
          "right": 1077.796875,
          "width": 816.796875
        },
        {
          "id": "",
          "left": 1077.796875,
          "right": 1101.796875,
          "width": 24
        },
        {
          "id": "",
          "left": 235,
          "right": 236,
          "width": 1
        },
        {
          "id": "supplier-invoice-form-number",
          "left": 260,
          "right": 675,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-date",
          "left": 691,
          "right": 1106,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-service-14895",
          "left": 260,
          "right": 276,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-15066",
          "left": 406.5625,
          "right": 422.5625,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-17526",
          "left": 540.453125,
          "right": 556.453125,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-comment",
          "left": 260,
          "right": 1106,
          "width": 846
        },
        {
          "id": "supplier-invoice-form-add-files",
          "left": 260,
          "right": 536.296875,
          "width": 276.296875
        },
        {
          "id": "supplier-invoice-form-add-line",
          "left": 959.3125,
          "right": 1106,
          "width": 146.6875
        },
        {
          "id": "supplier-invoice-form-line-0-kind",
          "left": 273,
          "right": 449,
          "width": 176
        },
        {
          "id": "IP47531fecd040 3D, Блок керування Аналакі-2, блок запобіжників",
          "left": 461,
          "right": 801,
          "width": 340
        },
        {
          "id": "supplier-invoice-form-line-0-amount",
          "left": 813,
          "right": 925,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-price",
          "left": 937,
          "right": 1049,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-remove",
          "left": 1061,
          "right": 1093,
          "width": 32
        },
        {
          "id": "supplier-invoice-form-line-0-nomenclature-code",
          "left": 273,
          "right": 657,
          "width": 384
        },
        {
          "id": "supplier-invoice-form-line-0-document-unit",
          "left": 669,
          "right": 781,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-grade",
          "left": 793,
          "right": 937,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-sum",
          "left": 949,
          "right": 1093,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-accounting",
          "left": 273,
          "right": 1093,
          "width": 820
        },
        {
          "id": "supplier-invoice-form-search-receipts",
          "left": 260,
          "right": 438.09375,
          "width": 178.09375
        },
        {
          "id": "supplier-invoice-form-cancel",
          "left": 688.609375,
          "right": 783.71875,
          "width": 95.109375
        },
        {
          "id": "supplier-invoice-form-save-draft",
          "left": 791.71875,
          "right": 945.921875,
          "width": 154.203125
        },
        {
          "id": "supplier-invoice-form-enter",
          "left": 953.921875,
          "right": 1106,
          "width": 152.078125
        },
        {
          "id": "Close",
          "left": 1098,
          "right": 1114,
          "width": 16
        }
      ],
      "issues": []
    },
    {
      "testId": "TC-SIF-UI-019",
      "label": "TC-SIF-UI-019 — 1366x900 footer bounds",
      "viewport": 1366,
      "clientWidth": 894,
      "scrollWidth": 894,
      "scrollLeft": 0,
      "controls": [
        {
          "id": "supplier-invoice-form-excel",
          "left": 260,
          "right": 500.125,
          "width": 240.125
        },
        {
          "id": "supplier-invoice-form-supplier",
          "left": 261,
          "right": 1077.796875,
          "width": 816.796875
        },
        {
          "id": "",
          "left": 1077.796875,
          "right": 1101.796875,
          "width": 24
        },
        {
          "id": "",
          "left": 235,
          "right": 236,
          "width": 1
        },
        {
          "id": "supplier-invoice-form-number",
          "left": 260,
          "right": 675,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-date",
          "left": 691,
          "right": 1106,
          "width": 415
        },
        {
          "id": "supplier-invoice-form-service-14895",
          "left": 260,
          "right": 276,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-15066",
          "left": 406.5625,
          "right": 422.5625,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-service-17526",
          "left": 540.453125,
          "right": 556.453125,
          "width": 16
        },
        {
          "id": "supplier-invoice-form-comment",
          "left": 260,
          "right": 1106,
          "width": 846
        },
        {
          "id": "supplier-invoice-form-add-files",
          "left": 260,
          "right": 536.296875,
          "width": 276.296875
        },
        {
          "id": "supplier-invoice-form-add-line",
          "left": 959.3125,
          "right": 1106,
          "width": 146.6875
        },
        {
          "id": "supplier-invoice-form-line-0-kind",
          "left": 273,
          "right": 449,
          "width": 176
        },
        {
          "id": "IP47531fecd040 3D, Блок керування Аналакі-2, блок запобіжників",
          "left": 461,
          "right": 801,
          "width": 340
        },
        {
          "id": "supplier-invoice-form-line-0-amount",
          "left": 813,
          "right": 925,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-price",
          "left": 937,
          "right": 1049,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-remove",
          "left": 1061,
          "right": 1093,
          "width": 32
        },
        {
          "id": "supplier-invoice-form-line-0-nomenclature-code",
          "left": 273,
          "right": 657,
          "width": 384
        },
        {
          "id": "supplier-invoice-form-line-0-document-unit",
          "left": 669,
          "right": 781,
          "width": 112
        },
        {
          "id": "supplier-invoice-form-line-0-grade",
          "left": 793,
          "right": 937,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-sum",
          "left": 949,
          "right": 1093,
          "width": 144
        },
        {
          "id": "supplier-invoice-form-line-0-accounting",
          "left": 273,
          "right": 1093,
          "width": 820
        },
        {
          "id": "supplier-invoice-form-search-receipts",
          "left": 260,
          "right": 438.09375,
          "width": 178.09375
        },
        {
          "id": "supplier-invoice-form-cancel",
          "left": 688.609375,
          "right": 783.71875,
          "width": 95.109375
        },
        {
          "id": "supplier-invoice-form-save-draft",
          "left": 791.71875,
          "right": 945.921875,
          "width": 154.203125
        },
        {
          "id": "supplier-invoice-form-enter",
          "left": 953.921875,
          "right": 1106,
          "width": 152.078125
        },
        {
          "id": "Close",
          "left": 1098,
          "right": 1114,
          "width": 16
        }
      ],
      "issues": []
    }
  ]
}
```
