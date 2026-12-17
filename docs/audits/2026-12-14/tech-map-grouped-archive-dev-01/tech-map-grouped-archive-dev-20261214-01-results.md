# tech-map-grouped-archive-dev-20261214-01

Джерело: фактичний TestNG XML та Allure цього виконання.

| TC / конфігурація | Метод | Статус | ms |
|---|---|---|---|
| TC-TM-XLSX-API-001 | exportsExactRowsForFiltersAndEmptyResult | PASS | 7336 |
| TC-TM-XLSX-API-002 | parentLocationExportsSameMatchesAsList | PASS | 798 |
| TC-TM-XLSX-API-003 | scopedReaderCanExportOwnLocationOnly | PASS | 10588 |
| TC-TM-XLSX-API-004 | exportsOnlyLatestVersionOfArchivedGroup | PASS | 12641 |
| TC-TM-XLSX-UI-003 | dataExportUsesSameWorkbookContract | PASS | 14495 |
| TC-TM-XLSX-UI-002 | parentLocationDownloadsVisibleChildTechMap | PASS | 7375 |
| TC-TM-XLSX-UI-001 | techMapsButtonDownloadsFilteredWorkbook | PASS | 8012 |
| TC-TM-XLSX-UI-004 | archivedGroupDownloadsOnlyLatestVersionAfterUiEdit | PASS | 15672 |

## Configuration / cleanup

```json
[
  {
    "className": "com.erp.tests.functional.tech_map.TechMapExcelExportApiTest",
    "method": "cleanupExportData",
    "status": "PASS",
    "error": ""
  },
  {
    "className": "com.erp.tests.ui.TechMapExcelExportUiTest",
    "method": "cleanupExportData",
    "status": "PASS",
    "error": ""
  }
]
```

## TCM import payload

```json
{
  "projectId": 1,
  "remoteRunId": "tech-map-grouped-archive-dev-20261214-01",
  "runName": "tech-map-grouped-archive-dev-20261214-01",
  "environment": "dev",
  "suite": "tech-map-excel-export",
  "results": [
    {
      "testCaseId": "TC-TM-XLSX-API-001",
      "status": "PASS",
      "durationMs": 7336,
      "executedAt": "2026-12-14T10:54:15"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-002",
      "status": "PASS",
      "durationMs": 798,
      "executedAt": "2026-12-14T10:54:22"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-003",
      "status": "PASS",
      "durationMs": 10588,
      "executedAt": "2026-12-14T10:54:23"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-004",
      "status": "PASS",
      "durationMs": 12641,
      "executedAt": "2026-12-14T10:54:34"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-003",
      "status": "PASS",
      "durationMs": 14495,
      "executedAt": "2026-12-14T10:55:11"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-002",
      "status": "PASS",
      "durationMs": 7375,
      "executedAt": "2026-12-14T10:55:26"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-001",
      "status": "PASS",
      "durationMs": 8012,
      "executedAt": "2026-12-14T10:55:33"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-004",
      "status": "PASS",
      "durationMs": 15672,
      "executedAt": "2026-12-14T10:55:42"
    }
  ]
}
```

## Докази Allure

- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/f5569002-e87f-4d6a-85ca-e2dabd32bb1c-attachment.xlsx) — 2 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/e3597db3-a2fc-4188-b36d-dc311afd4cdc-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/d9db4333-d118-4108-b7a2-0b08d970cebc-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/5c09ed8f-2852-4bc5-b26c-fe85947f4da7-attachment.txt)
- [GET архівних карт](tech-map-grouped-archive-dev-20261214-01-evidence/3b4f05d1-09c7-471d-a0a1-3f7cc32fd1cd-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/0b6de92d-d417-48fb-ae95-518b183bb196-attachment.xlsx) — 2 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/96c9e84f-423c-4e7a-9ca9-dd1654bdd2bb-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/21865115-ea5b-4960-a230-66a9e38d47f4-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/0f61067a-7a03-4642-bc34-2ebc99a1bf00-attachment.txt)
- [GET списку для батьківської локації](tech-map-grouped-archive-dev-20261214-01-evidence/329d424d-5bd1-4573-8d1a-5d984cf3713f-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/2550cddb-7b91-4497-9ea2-254c8d29f383-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/25abeb89-24aa-47d2-b158-234ba828215f-attachment.txt)
- [TC-TM-XLSX-UI-003 — список для звірки двох експортів](tech-map-grouped-archive-dev-20261214-01-evidence/19a26c18-7e83-4bb9-b230-1ad6ab170e70-attachment.png)
- [Запит експорту](tech-map-grouped-archive-dev-20261214-01-evidence/be5b47fe-0583-4e46-bbc2-1f67bfe60a47-attachment.txt)
- [TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](tech-map-grouped-archive-dev-20261214-01-evidence/7c60dc06-28d0-458f-8e80-0854d8132009-attachment.png)
- [Запит експорту](tech-map-grouped-archive-dev-20261214-01-evidence/c93caf82-d69f-4adf-8941-13d6ab8750ba-attachment.txt)
- [TC-TM-XLSX-UI-003 - final state](tech-map-grouped-archive-dev-20261214-01-evidence/184d6d3e-bcab-426e-a406-a226b71f3e00-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/ed4616b3-d882-48e4-beb1-6d3e8914776f-attachment.xlsx) — 4 рядків даних
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/c9c0a9c9-578a-4b47-ac03-7b93027e29cb-attachment.xlsx) — 17428 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/608c9e10-56da-448c-bc2a-56fa1b664cde-attachment.txt)
- [TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](tech-map-grouped-archive-dev-20261214-01-evidence/25b6c388-b016-4692-8217-f00c112e8727-attachment.png)
- [Запит експорту](tech-map-grouped-archive-dev-20261214-01-evidence/c4744a72-be95-4fa8-beec-e622ff6062ad-attachment.txt)
- [TC-TM-XLSX-UI-001 - final state](tech-map-grouped-archive-dev-20261214-01-evidence/35d22c35-25cf-4356-8cc2-53321c3bb257-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/0bf52552-5f8d-4a45-b68e-84aced181a67-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/68cc4413-93af-4834-b0fe-25a41804b68f-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/57a53ff5-b348-43bf-b21f-c875013fbcca-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/4f85e885-44a9-4f90-8023-b46ead579e4c-attachment.txt)
- [Власні тестові дані](tech-map-grouped-archive-dev-20261214-01-evidence/b35ab319-7e09-45a4-ba4a-7c7185874482-attachment.txt)
- [Підсумок cleanup](tech-map-grouped-archive-dev-20261214-01-evidence/9c53f56a-10c2-4e18-abae-7ba62caa7193-attachment.txt)
- [Власні тестові дані](tech-map-grouped-archive-dev-20261214-01-evidence/c9388a87-7b8f-4493-887c-616c4aae323a-attachment.txt)
- [Підсумок cleanup](tech-map-grouped-archive-dev-20261214-01-evidence/b90f9da7-70fe-48ff-967e-041976626a76-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/ce704b7d-25e9-4b35-b313-3c882861f14b-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/c5b1b7c8-2fe5-4935-a3f6-72a8a1f85e52-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/192c95df-8891-4671-a240-a41d490110f5-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/6d303385-ac86-41cd-90fa-b33e85a315c1-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/bde5e515-735f-4b64-a2c3-ad3357f753b3-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/482b8db0-691c-4076-bc30-95551d1796ea-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/c0153cf1-25cb-4657-b3f0-4d5e77ec342e-attachment.xlsx) — 2 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/22faa0ae-f7a3-4d31-9fca-88f8d41b17fd-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/fda84dfe-d968-470f-a6e2-a1b1cda428df-attachment.xlsx) — 3 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/ad319dac-660f-4240-af61-85ef3112ba73-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/3ff12234-0c5a-40cd-b67f-5732f0476c7c-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/5a010549-d464-427b-9c47-2ef4d8d20be1-attachment.txt)
- [TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії](tech-map-grouped-archive-dev-20261214-01-evidence/5e353d8a-83f8-40ef-a3f1-62304322644c-attachment.png)
- [Запит експорту](tech-map-grouped-archive-dev-20261214-01-evidence/e57a0137-2617-43c2-a9c5-afd3f252eaff-attachment.txt)
- [TC-TM-XLSX-UI-004 — архів порожній поки актуальна версія активна](tech-map-grouped-archive-dev-20261214-01-evidence/202461e3-ac5e-4bfe-af99-2289d981e997-attachment.png)
- [Запит експорту](tech-map-grouped-archive-dev-20261214-01-evidence/09f58c41-f0d0-4c9d-b02f-5d01ebce6f53-attachment.txt)
- [TC-TM-XLSX-UI-004 — один архівний рядок групи перед Excel](tech-map-grouped-archive-dev-20261214-01-evidence/6465bb45-2d92-4793-9093-369ecb24bfd7-attachment.png)
- [Запит експорту](tech-map-grouped-archive-dev-20261214-01-evidence/41a07f2a-c744-4333-be59-92b1f3048731-attachment.txt)
- [TC-TM-XLSX-UI-004 - final state](tech-map-grouped-archive-dev-20261214-01-evidence/51f6d391-d5fc-4672-a0b9-294cd765b5a1-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/9092de8b-52a3-4303-ad57-b9c2e45486c0-attachment.xlsx) — 2 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/4db97ecc-ead7-4d64-b362-f3140e26a4ed-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/b09a54ed-8363-4d6c-b08f-75dc2eb9a98c-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/ca928be3-f462-48db-919e-a44242aeec7b-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/3165f9bf-6465-4dfe-953c-843e2f6dcb53-attachment.xlsx) — 2 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/7665049b-702a-4173-8a2d-fc0f6c6c6410-attachment.txt)
- [TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](tech-map-grouped-archive-dev-20261214-01-evidence/e75a1d91-981e-45dd-a6f1-97b76b54c2c2-attachment.png)
- [Запит експорту](tech-map-grouped-archive-dev-20261214-01-evidence/334706e4-5bd0-4367-92bd-139305c8fbbb-attachment.txt)
- [TC-TM-XLSX-UI-002 - final state](tech-map-grouped-archive-dev-20261214-01-evidence/d1bd4f95-8e66-42ef-9856-0b87caed063b-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/2a350a23-5cee-4d11-83b7-6e820bcff9ed-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-grouped-archive-dev-20261214-01-evidence/f0abd042-55b9-42de-86d3-3402883eb9dc-attachment.txt)
