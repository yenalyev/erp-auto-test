# tech-map-archive-dev-01

Джерело: фактичний TestNG XML та Allure цього виконання.

| TC / конфігурація | Метод | Статус | ms |
|---|---|---|---|
| TC-TM-XLSX-API-001 | exportsExactRowsForFiltersAndEmptyResult | PASS | 8274 |
| TC-TM-XLSX-API-002 | parentLocationExportsSameMatchesAsList | PASS | 725 |
| TC-TM-XLSX-API-003 | scopedReaderCanExportOwnLocationOnly | PASS | 11007 |
| TC-TM-XLSX-API-004 | exportsArchivedVersionShownByList | FAIL | 3995 |
| TC-TM-XLSX-UI-003 | dataExportUsesSameWorkbookContract | PASS | 15148 |
| TC-TM-XLSX-UI-002 | parentLocationDownloadsVisibleChildTechMap | PASS | 6770 |
| TC-TM-XLSX-UI-001 | techMapsButtonDownloadsFilteredWorkbook | PASS | 9410 |
| TC-TM-XLSX-UI-004 | archivedPreviousVersionDownloadsAfterUiEdit | FAIL | 15014 |

## Configuration / cleanup

```json
[
  {
    "className": "com.erp.tests.functional.tech_map.TechMapExcelExportApiTest",
    "method": "cleanupExportData",
    "status": "FAIL",
    "error": "[Cleanup tm-xlsx-7a5775a0] \nExpecting empty but was: [\"java.lang.AssertionError: \nExpecting ArrayList:\n  [6085L]\nto contain:\n  [6084L]\nbut could not find the following element(s):\n  [6084L]\n\"]"
  },
  {
    "className": "com.erp.tests.ui.TechMapExcelExportUiTest",
    "method": "cleanupExportData",
    "status": "FAIL",
    "error": "[Cleanup tm-xlsx-7d9db1fa] \nExpecting empty but was: [\"java.lang.AssertionError: \nExpecting ArrayList:\n  [6092L]\nto contain:\n  [6091L]\nbut could not find the following element(s):\n  [6091L]\n\"]"
  }
]
```

## TC-TM-XLSX-API-004

```text
Expecting actual:
  []
to contain exactly (and in same order):
  [6084L]
but could not find the following elements:
  [6084L]
```

## TC-TM-XLSX-UI-004

```text
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"technological-map-row-6091\"]")
```

## TCM import payload

```json
{
  "projectId": 1,
  "remoteRunId": "tech-map-archive-dev-01",
  "runName": "tech-map-archive-dev-01",
  "environment": "dev",
  "suite": "tech-map-excel-export",
  "results": [
    {
      "testCaseId": "TC-TM-XLSX-API-001",
      "status": "PASS",
      "durationMs": 8274,
      "executedAt": "2026-12-12T16:53:23"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-002",
      "status": "PASS",
      "durationMs": 725,
      "executedAt": "2026-12-12T16:53:32"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-003",
      "status": "PASS",
      "durationMs": 11007,
      "executedAt": "2026-12-12T16:53:32"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-004",
      "status": "FAIL",
      "durationMs": 3995,
      "executedAt": "2026-12-12T16:53:43",
      "errorMessage": "Expecting actual:\n  []\nto contain exactly (and in same order):\n  [6084L]\nbut could not find the following elements:\n  [6084L]"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-003",
      "status": "PASS",
      "durationMs": 15148,
      "executedAt": "2026-12-12T16:54:12"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-002",
      "status": "PASS",
      "durationMs": 6770,
      "executedAt": "2026-12-12T16:54:27"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-001",
      "status": "PASS",
      "durationMs": 9410,
      "executedAt": "2026-12-12T16:54:34"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-004",
      "status": "FAIL",
      "durationMs": 15014,
      "executedAt": "2026-12-12T16:54:44",
      "errorMessage": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"technological-map-row-6091\\\"]\")"
    }
  ]
}
```

## Докази Allure

- [TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](tech-map-archive-dev-01-evidence/f8e5a088-0baa-4060-aaf5-ce5af8894072-attachment.png)
- [Запит експорту](tech-map-archive-dev-01-evidence/8f9c976d-5673-47c1-9324-37c5d80a3c3f-attachment.txt)
- [TC-TM-XLSX-UI-002 - final state](tech-map-archive-dev-01-evidence/a600ce83-7149-478d-8c6c-a133c658b920-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/87ca36a2-6714-4874-85fa-60bf74a81f7a-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/d4d52bc0-58c7-4fe4-be1e-3bf6b4d347b7-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/a4b01834-10b2-4a3c-b4e6-c5d60150e074-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/a7ba3c9a-b083-4ad8-99f4-8b951aea67ae-attachment.txt)
- [Власні тестові дані](tech-map-archive-dev-01-evidence/12fe6c25-5414-4c40-9e74-4c5c3e365487-attachment.txt)
- [Підсумок cleanup](tech-map-archive-dev-01-evidence/1d55effd-095b-4bfe-a0f1-44a035732242-attachment.txt)
- [TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії](tech-map-archive-dev-01-evidence/9a344ed4-39f1-41e2-961c-ccdd2a064c34-attachment.png)
- [TC-TM-XLSX-UI-004 — архівний список перед Excel](tech-map-archive-dev-01-evidence/54f08c3c-c666-43fb-b85d-2072303a9dae-attachment.png)
- [TC-TM-XLSX-UI-004 - failure](tech-map-archive-dev-01-evidence/0defa79d-5f95-4e81-ac26-2ad829b8cced-attachment.png)
- [GET архівних карт](tech-map-archive-dev-01-evidence/929fbb1d-38fd-4400-a398-dd74fa1d3875-attachment.txt)
- [GET списку для батьківської локації](tech-map-archive-dev-01-evidence/6383076b-5538-4fd0-aefb-1002d87df112-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/55203d05-e097-4651-9332-20e2d68ca2b7-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/9ca9fbbe-0c33-4c68-bbf6-98e683f6efd3-attachment.txt)
- [Власні тестові дані](tech-map-archive-dev-01-evidence/b7df9678-253c-49ca-9ac1-7619f1cf6b25-attachment.txt)
- [Підсумок cleanup](tech-map-archive-dev-01-evidence/5d4e4dae-5741-4d84-8554-0e649ce4fe97-attachment.txt)
- [TC-TM-XLSX-UI-003 — список для звірки двох експортів](tech-map-archive-dev-01-evidence/2136281e-d25f-451f-863c-c79a7f016639-attachment.png)
- [Запит експорту](tech-map-archive-dev-01-evidence/da57e125-9211-417d-bff3-782ecd5585ad-attachment.txt)
- [TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](tech-map-archive-dev-01-evidence/8d9d3110-b508-4e6c-8465-35bb05fa2262-attachment.png)
- [Запит експорту](tech-map-archive-dev-01-evidence/f6a4ed33-430d-41c8-8611-68de5e719fcb-attachment.txt)
- [TC-TM-XLSX-UI-003 - final state](tech-map-archive-dev-01-evidence/cd8e3a85-7b78-48cb-8948-c9f6f5d6ecaf-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/212f920f-c7ca-46de-8efa-1098aa978a79-attachment.xlsx) — 4 рядків даних
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/ce4a8e09-f6a2-4a9e-bb1c-7908ea9fdc93-attachment.xlsx) — 17368 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/a5386fb3-4f11-4c5c-b33f-328d0df52ae0-attachment.txt)
- [TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](tech-map-archive-dev-01-evidence/c0b71805-2e10-4bd3-b596-fa4e9370046d-attachment.png)
- [Запит експорту](tech-map-archive-dev-01-evidence/3715f1ab-a59d-4408-ac83-6a54511ace54-attachment.txt)
- [TC-TM-XLSX-UI-001 - final state](tech-map-archive-dev-01-evidence/eb304778-4382-4b9f-9057-a4d0b93ea5fa-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/59dc460a-c6b0-46bf-8e5b-4c4f0e626ddd-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/01b0b823-ac09-4ff0-8196-665b12a4b724-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/d737e778-0f0f-4903-b1d3-8c055e33cdba-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/68f7f77e-d70f-450b-92c3-1bbaaff47936-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/b8035256-24b7-4dfd-8bfc-bae4f6e636b7-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/9be9146d-f3a3-45f7-ba06-d413a7e0027d-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/9a57de78-f51d-47c7-b601-29e21a7d2952-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/07553efa-dcf0-4e8c-99f3-1f457a001892-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/26a8cc62-1840-4890-be59-acb00846518a-attachment.xlsx) — 2 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/0262269f-0684-4f15-b624-89f6906c69dd-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/bca48def-90f1-4a63-b60a-9428401e90f0-attachment.xlsx) — 3 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/e7dbe868-12f0-470b-a437-2e0c7b0bce35-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-01-evidence/2d966a5f-3d67-4af1-80a4-6105a9339388-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-01-evidence/90a184df-a0c6-432a-90fd-94fe2d7fe501-attachment.txt)
