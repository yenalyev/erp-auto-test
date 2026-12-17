# tech-map-cukrarnia-export-adjacent-dev-20261215-r1: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'PASS': 3, 'FAIL': 1}. Configuration failures: 0.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-RES-XLS-ID-API-003 — PASS

Час: 2026-12-15T13:13:37; тривалість: 1163 мс.

## TC-RES-XLS-ID-API-001 — PASS

Час: 2026-12-15T13:13:38; тривалість: 14842 мс.

## TC-RES-XLS-ID-API-002 — PASS

Час: 2026-12-15T13:13:53; тривалість: 14462 мс.

## TC-RES-XLS-ID-UI-001 — FAIL

Час: 2026-12-15T13:14:10; тривалість: 19759 мс.

```text
[No duplicated resource ID 6346] 
Expecting value to be true but was false
```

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

## Докази: [TC-RES-XLS-ID-API-002] idsMatchResourcesAndDoNotShiftMetadata

[resources.xlsx](allure-results/87726a23-4ca3-4d20-bce3-7d810fac12e0-attachment.xlsx)

## Докази: [TC-RES-XLS-ID-API-001] idIsFirstColumnAndLegacyHeadersArePreserved

[resources.xlsx](allure-results/e32cc503-f996-40aa-bd11-308547b8e3a8-attachment.xlsx)

## Докази: [TC-RES-XLS-ID-UI-001] resourcesDownloadHasIdAsFirstColumn

![TC-RES-XLS-ID-UI-001 — вибрано Ресурси (Довідник)](allure-results/61aa5580-b304-4edd-a568-4c542dbc988f-attachment.png)

[Ресурси_(Довідник)_2024-01-01_2026-12-15.xlsx](allure-results/faf0795a-f821-432e-9b28-aa839b55e9d8-attachment.xlsx)

![TC-RES-XLS-ID-UI-001 - failure](allure-results/af676e42-36ee-428f-a0bc-356be8504bd6-attachment.png)
