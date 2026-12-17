# invoice-horizontal-scroll-dev-20261216-r1

TestNG: `{'ignored': '0', 'total': '7', 'passed': '0', 'failed': '0', 'skipped': '7'}`. Cases: `{'SKIPPED': 7}`.

Configuration failures: 12.

| TC | Ширина | Стан | scrollWidth / clientWidth | Проблеми |
|---|---|---|---|---|

## TC-SIF-UI-019 — SKIPPED

```
Cannot invoke "com.microsoft.playwright.BrowserContext.newPage()" because "this.browserContext" is null
```



## TC-SIF-API-008 — SKIPPED

```
No such host is known (dev.cukerochka.sbs)
```

- [Supplier flow cleanup](r1/91a828f8-d082-4607-9ae5-1b3e207da25c-attachment.md)

## TC-SIF-UI-001 — SKIPPED

```
PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium
```



## TC-SIF-API-007 — SKIPPED

```
Supplier invoice cleanup failed
```

- [Supplier flow cleanup](r1/3cbd8ca1-7d55-4162-bf69-a3102d7a298f-attachment.md)

## TC-SIF-API-001 — SKIPPED

```
Supplier invoice cleanup failed
```

- [Supplier flow cleanup](r1/5a2bbd64-4bf6-40ae-b1cc-0acd4de9ae64-attachment.md)

## TC-SIF-UI-020 — SKIPPED

```
PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium
```



## TC-SIF-API-003 — SKIPPED

```
No such host is known (dev.cukerochka.sbs)
```

- [Supplier flow cleanup](r1/d193b985-272d-452d-a9ff-a21132679c64-attachment.md)

## Configuration / cleanup / geometry readback

```json
{
  "configurationFailures": [
    {
      "name": "baseTestClassSetup",
      "status": "FAIL",
      "error": "PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "name": "arrangeInvoiceFlow",
      "status": "FAIL",
      "error": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "name": "cleanupInvoiceFlow",
      "status": "FAIL",
      "error": "Supplier invoice cleanup failed"
    },
    {
      "name": "arrangeInvoiceFlow",
      "status": "FAIL",
      "error": "dev.cukerochka.sbs"
    },
    {
      "name": "cleanupInvoiceFlow",
      "status": "FAIL",
      "error": "Supplier invoice cleanup failed"
    },
    {
      "name": "arrangeInvoiceFlow",
      "status": "FAIL",
      "error": "dev.cukerochka.sbs"
    },
    {
      "name": "cleanupInvoiceFlow",
      "status": "FAIL",
      "error": "Supplier invoice cleanup failed"
    },
    {
      "name": "arrangeInvoiceFlow",
      "status": "FAIL",
      "error": "dev.cukerochka.sbs"
    },
    {
      "name": "cleanupInvoiceFlow",
      "status": "FAIL",
      "error": "Supplier invoice cleanup failed"
    }
  ],
  "cleanup": [
    {
      "testId": "TC-SIF-API-008",
      "label": "Supplier flow cleanup",
      "value": "invoices=[]; service=null; errors=1"
    },
    {
      "testId": "TC-SIF-API-007",
      "label": "Supplier flow cleanup",
      "value": "invoices=[]; service=null; errors=1"
    },
    {
      "testId": "TC-SIF-API-001",
      "label": "Supplier flow cleanup",
      "value": "invoices=[]; service=null; errors=1"
    },
    {
      "testId": "TC-SIF-API-003",
      "label": "Supplier flow cleanup",
      "value": "invoices=[]; service=null; errors=1"
    }
  ],
  "tests": [
    {
      "testId": "TC-SIF-UI-019",
      "status": "SKIPPED",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null",
      "evidence": [],
      "afterFixtures": [
        {
          "name": "cleanupFlow",
          "status": "passed"
        },
        {
          "name": "testTeardown",
          "status": "passed"
        },
        {
          "name": "uiTestTeardown",
          "status": "passed"
        },
        {
          "name": "classTeardown",
          "status": "passed"
        }
      ]
    },
    {
      "testId": "TC-SIF-API-008",
      "status": "SKIPPED",
      "error": "No such host is known (dev.cukerochka.sbs)",
      "evidence": [
        "[Supplier flow cleanup](r1/91a828f8-d082-4607-9ae5-1b3e207da25c-attachment.md)"
      ],
      "afterFixtures": [
        {
          "name": "cleanupInvoiceFlow",
          "status": "failed"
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
      "testId": "TC-SIF-UI-001",
      "status": "SKIPPED",
      "error": "PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium",
      "evidence": [],
      "afterFixtures": [
        {
          "name": "cleanupFlow",
          "status": "passed"
        },
        {
          "name": "uiTestTeardown",
          "status": "passed"
        },
        {
          "name": "testTeardown",
          "status": "passed"
        },
        {
          "name": "classTeardown",
          "status": "passed"
        }
      ]
    },
    {
      "testId": "TC-SIF-API-007",
      "status": "SKIPPED",
      "error": "Supplier invoice cleanup failed",
      "evidence": [
        "[Supplier flow cleanup](r1/3cbd8ca1-7d55-4162-bf69-a3102d7a298f-attachment.md)"
      ],
      "afterFixtures": [
        {
          "name": "classTeardown",
          "status": "passed"
        },
        {
          "name": "cleanupInvoiceFlow",
          "status": "failed"
        },
        {
          "name": "testTeardown",
          "status": "passed"
        }
      ]
    },
    {
      "testId": "TC-SIF-API-001",
      "status": "SKIPPED",
      "error": "Supplier invoice cleanup failed",
      "evidence": [
        "[Supplier flow cleanup](r1/5a2bbd64-4bf6-40ae-b1cc-0acd4de9ae64-attachment.md)"
      ],
      "afterFixtures": [
        {
          "name": "cleanupInvoiceFlow",
          "status": "failed"
        },
        {
          "name": "testTeardown",
          "status": "passed"
        },
        {
          "name": "classTeardown",
          "status": "passed"
        }
      ]
    },
    {
      "testId": "TC-SIF-UI-020",
      "status": "SKIPPED",
      "error": "PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium",
      "evidence": [],
      "afterFixtures": [
        {
          "name": "testTeardown",
          "status": "passed"
        },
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
        }
      ]
    },
    {
      "testId": "TC-SIF-API-003",
      "status": "SKIPPED",
      "error": "No such host is known (dev.cukerochka.sbs)",
      "evidence": [
        "[Supplier flow cleanup](r1/d193b985-272d-452d-a9ff-a21132679c64-attachment.md)"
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
          "name": "cleanupInvoiceFlow",
          "status": "failed"
        }
      ]
    }
  ],
  "geometry": []
}
```
