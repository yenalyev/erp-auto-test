# cpma-1257-dev-20261211-r1-blocked: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'SKIPPED': 7}. Configuration failures: 6.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-TM-XLSX-API-001 — SKIPPED

Час: 2026-12-11T13:32:18; тривалість: 0 мс.

```text
No such host is known (dev.cukerochka.sbs)
```

## TC-TM-XLSX-API-002 — SKIPPED

Час: 2026-12-11T13:32:18; тривалість: 0 мс.

```text
No such host is known (dev.cukerochka.sbs)
```

## TC-TM-XLSX-API-003 — SKIPPED

Час: 2026-12-11T13:32:18; тривалість: 1 мс.

```text
No such host is known (dev.cukerochka.sbs)
```

## TC-TM-XLSX-API-004 — SKIPPED

Час: 2026-12-11T13:32:18; тривалість: 0 мс.

```text
No such host is known (dev.cukerochka.sbs)
```

## TC-TM-XLSX-UI-003 — SKIPPED

Час: 2026-12-11T13:32:19; тривалість: 0 мс.

```text
PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium
```

## TC-TM-XLSX-UI-002 — SKIPPED

Час: 2026-12-11T13:32:19; тривалість: 1 мс.

```text
PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium
```

## TC-TM-XLSX-UI-001 — SKIPPED

Час: 2026-12-11T13:32:19; тривалість: 0 мс.

```text
PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium
```

## Конфігурація та cleanup

```json
{
  "configurationFailures": [
    {
      "method": "arrangeExportData",
      "status": "FAIL",
      "errorMessage": "No such host is known (dev.cukerochka.sbs)"
    },
    {
      "method": "baseTestClassSetup",
      "status": "FAIL",
      "errorMessage": "PlaywrightSessionProvider is not initialised. Make sure Chromium is installed: mvn exec:java@install-chromium"
    },
    {
      "method": "arrangeExportData",
      "status": "FAIL",
      "errorMessage": "dev.cukerochka.sbs"
    },
    {
      "method": "testSetup",
      "status": "FAIL",
      "errorMessage": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "method": "testSetup",
      "status": "FAIL",
      "errorMessage": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "method": "testSetup",
      "status": "FAIL",
      "errorMessage": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    }
  ],
  "cleanupMethods": [
    {
      "method": "cleanupExportData",
      "status": "PASS",
      "errorMessage": null
    },
    {
      "method": "cleanupExportData",
      "status": "PASS",
      "errorMessage": null
    }
  ]
}
```

## Докази: com.erp.tests.ui.TechMapExcelExportUiTest

### Підсумок cleanup

```text
tm-xlsx-7f8af9b2, errors=[]
```

## Докази: com.erp.tests.functional.tech_map.TechMapExcelExportApiTest

### Підсумок cleanup

```text
tm-xlsx-69bcb460, errors=[]
```
