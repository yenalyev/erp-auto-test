# cpma-1257-adjacent-dev-20261211-r1: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'PASS': 4}. Configuration failures: 0.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-RES-XLS-ID-API-003 — PASS

Час: 2026-12-11T13:35:11; тривалість: 1079 мс.

## TC-RES-XLS-ID-API-001 — PASS

Час: 2026-12-11T13:35:12; тривалість: 14431 мс.

## TC-RES-XLS-ID-API-002 — PASS

Час: 2026-12-11T13:35:27; тривалість: 12410 мс.

## TC-RES-XLS-ID-UI-001 — PASS

Час: 2026-12-11T13:35:41; тривалість: 17084 мс.

## Конфігурація та cleanup

```json
{
  "configurationFailures": [],
  "cleanupMethods": [
    {
      "method": "cleanupExportResources",
      "status": "PASS",
      "errorMessage": null
    },
    {
      "method": "cleanupExportResources",
      "status": "PASS",
      "errorMessage": null
    }
  ]
}
```

## Докази: [TC-RES-XLS-ID-UI-001] resourcesDownloadHasIdAsFirstColumn

![TC-RES-XLS-ID-UI-001 — вибрано Ресурси (Довідник)](allure-results/688e1a3d-5539-44e6-bb75-633b6ec0aeda-attachment.png)

[Ресурси_(Довідник)_2024-01-01_2026-12-11.xlsx](allure-results/a8d6cd7b-3057-42fc-9b2a-da8ab5073fad-attachment.xlsx)

![TC-RES-XLS-ID-UI-001 - final state](allure-results/6f72d08c-22c7-4d27-b314-63ddee6125d7-attachment.png)

## Докази: [TC-RES-XLS-ID-API-001] idIsFirstColumnAndLegacyHeadersArePreserved

[resources.xlsx](allure-results/ffb86e11-67d1-45b9-9385-204cf9d10ce2-attachment.xlsx)

## Докази: [TC-RES-XLS-ID-API-002] idsMatchResourcesAndDoNotShiftMetadata

[resources.xlsx](allure-results/ff2cebb4-a273-41fd-bccd-4d5268dbce5c-attachment.xlsx)
