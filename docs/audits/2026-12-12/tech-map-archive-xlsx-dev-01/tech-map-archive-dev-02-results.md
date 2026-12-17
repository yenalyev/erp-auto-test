# tech-map-archive-dev-02

Джерело: фактичний TestNG XML та Allure цього виконання.

| TC / конфігурація | Метод | Статус | ms |
|---|---|---|---|
| TC-TM-XLSX-API-001 | exportsExactRowsForFiltersAndEmptyResult | PASS | 14006 |
| TC-TM-XLSX-API-002 | parentLocationExportsSameMatchesAsList | PASS | 1061 |
| TC-TM-XLSX-API-003 | scopedReaderCanExportOwnLocationOnly | PASS | 22897 |
| TC-TM-XLSX-API-004 | exportsArchivedVersionShownByList | FAIL | 11818 |
| TC-TM-XLSX-UI-003 | dataExportUsesSameWorkbookContract | PASS | 34910 |
| TC-TM-XLSX-UI-002 | parentLocationDownloadsVisibleChildTechMap | PASS | 8178 |
| TC-TM-XLSX-UI-001 | techMapsButtonDownloadsFilteredWorkbook | PASS | 10496 |
| TC-TM-XLSX-UI-004 | archivedPreviousVersionDownloadsAfterUiEdit | FAIL | 38944 |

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

## TC-TM-XLSX-API-004

```text
Multiple Failures (2 failures)
-- failure 1 --
[Попередня версія в архівному списку] 
Expecting actual:
  []
to contain exactly (and in same order):
  [6098L]
but could not find the following elements:
  [6098L]
at TechMapExcelExportApiTest.exportsArchivedVersionShownByList(TechMapExcelExportApiTest.java:90)
-- failure 2 --
[Початковий ID, Архівна та вихід 2 в Excel] 
Expecting actual:
  []
to contain exactly in any order:
  [["6098",
    "tm-xlsx-015db428-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-015db428-raw-_1797087471981_T3",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["6098",
    "tm-xlsx-015db428-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-015db428-product-_1797087473436_T3",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["6098",
    "tm-xlsx-015db428-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-015db428-raw-_1797087471981_T3",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["6098",
    "tm-xlsx-015db428-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-015db428-product-_1797087473436_T3",
    "шт",
    "2",
    "Вихід",
    ""]]
at TechMapExcelExportApiTest.exportsArchivedVersionShownByList(TechMapExcelExportApiTest.java:94)
```

## TC-TM-XLSX-UI-004

```text
Multiple Failures (3 failures)
-- failure 1 --
[Попередній ID 6105 в архівному списку] 
Expecting value to be true but was false
at TechMapExcelExportUiTest.archivedPreviousVersionDownloadsAfterUiEdit(TechMapExcelExportUiTest.java:104)
-- failure 2 --
Expecting actual:
  []
to contain exactly (and in same order):
  ["tm-xlsx-8b79a71f-ui-history"]
but could not find the following elements:
  ["tm-xlsx-8b79a71f-ui-history"]
at TechMapExcelExportUiTest.archivedPreviousVersionDownloadsAfterUiEdit(TechMapExcelExportUiTest.java:105)
-- failure 3 --
[Початковий ID, Архівна та вихід 2 в Excel] 
Expecting actual:
  []
to contain exactly in any order:
  [["6105",
    "tm-xlsx-8b79a71f-ui-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-8b79a71f-raw-_1797087620748_T3",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["6105",
    "tm-xlsx-8b79a71f-ui-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-8b79a71f-product-_1797087622617_T3",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["6105",
    "tm-xlsx-8b79a71f-ui-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-8b79a71f-raw-_1797087620748_T3",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["6105",
    "tm-xlsx-8b79a71f-ui-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-8b79a71f-product-_1797087622617_T3",
    "шт",
    "2",
    "Вихід",
    ""]]
at TechMapExcelExportUiTest.archivedPreviousVersionDownloadsAfterUiEdit(TechMapExcelExportUiTest.java:111)
```

## TCM import payload

```json
{
  "projectId": 1,
  "remoteRunId": "tech-map-archive-dev-02",
  "runName": "tech-map-archive-dev-02",
  "environment": "dev",
  "suite": "tech-map-excel-export",
  "results": [
    {
      "testCaseId": "TC-TM-XLSX-API-001",
      "status": "PASS",
      "durationMs": 14006,
      "executedAt": "2026-12-12T16:58:08"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-002",
      "status": "PASS",
      "durationMs": 1061,
      "executedAt": "2026-12-12T16:58:22"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-003",
      "status": "PASS",
      "durationMs": 22897,
      "executedAt": "2026-12-12T16:58:23"
    },
    {
      "testCaseId": "TC-TM-XLSX-API-004",
      "status": "FAIL",
      "durationMs": 11818,
      "executedAt": "2026-12-12T16:58:46",
      "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\n[Попередня версія в архівному списку] \nExpecting actual:\n  []\nto contain exactly (and in same order):\n  [6098L]\nbut could not find the following elements:\n  [6098L]\nat TechMapExcelExportApiTest.exportsArchivedVersionShownByList(TechMapExcelExportApiTest.java:90)\n-- failure 2 --\n[Початковий ID, Архівна та вихід 2 в Excel] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [[\"6098\",\n    \"tm-xlsx-015db428-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-015db428-raw-_1797087471981_T3\",\n    \"шт\",\n    \"1.5\",\n    \"Вхід\",\n    \"\"],\n    [\"6098\",\n    \"tm-xlsx-015db428-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-015db428-product-_1797087473436_T3\",\n    \"шт\",\n    \"2\",\n    \"Вихід\",\n    \"\"]]\nbut could not find the following elements:\n  [[\"6098\",\n    \"tm-xlsx-015db428-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-015db428-raw-_1797087471981_T3\",\n    \"шт\",\n    \"1.5\",\n    \"Вхід\",\n    \"\"],\n    [\"6098\",\n    \"tm-xlsx-015db428-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-015db428-product-_1797087473436_T3\",\n    \"шт\",\n    \"2\",\n    \"Вихід\",\n    \"\"]]\nat TechMapExcelExportApiTest.exportsArchivedVersionShownByList(TechMapExcelExportApiTest.java:94)"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-003",
      "status": "PASS",
      "durationMs": 34910,
      "executedAt": "2026-12-12T17:00:35"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-002",
      "status": "PASS",
      "durationMs": 8178,
      "executedAt": "2026-12-12T17:01:10"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-001",
      "status": "PASS",
      "durationMs": 10496,
      "executedAt": "2026-12-12T17:01:19"
    },
    {
      "testCaseId": "TC-TM-XLSX-UI-004",
      "status": "FAIL",
      "durationMs": 38944,
      "executedAt": "2026-12-12T17:01:29",
      "errorMessage": "Multiple Failures (3 failures)\n-- failure 1 --\n[Попередній ID 6105 в архівному списку] \nExpecting value to be true but was false\nat TechMapExcelExportUiTest.archivedPreviousVersionDownloadsAfterUiEdit(TechMapExcelExportUiTest.java:104)\n-- failure 2 --\nExpecting actual:\n  []\nto contain exactly (and in same order):\n  [\"tm-xlsx-8b79a71f-ui-history\"]\nbut could not find the following elements:\n  [\"tm-xlsx-8b79a71f-ui-history\"]\nat TechMapExcelExportUiTest.archivedPreviousVersionDownloadsAfterUiEdit(TechMapExcelExportUiTest.java:105)\n-- failure 3 --\n[Початковий ID, Архівна та вихід 2 в Excel] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [[\"6105\",\n    \"tm-xlsx-8b79a71f-ui-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-8b79a71f-raw-_1797087620748_T3\",\n    \"шт\",\n    \"1.5\",\n    \"Вхід\",\n    \"\"],\n    [\"6105\",\n    \"tm-xlsx-8b79a71f-ui-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-8b79a71f-product-_1797087622617_T3\",\n    \"шт\",\n    \"2\",\n    \"Вихід\",\n    \"\"]]\nbut could not find the following elements:\n  [[\"6105\",\n    \"tm-xlsx-8b79a71f-ui-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-8b79a71f-raw-_1797087620748_T3\",\n    \"шт\",\n    \"1.5\",\n    \"Вхід\",\n    \"\"],\n    [\"6105\",\n    \"tm-xlsx-8b79a71f-ui-history\",\n    \"Виготовлення\",\n    \"Архівна\",\n    \"tm-xlsx-8b79a71f-product-_1797087622617_T3\",\n    \"шт\",\n    \"2\",\n    \"Вихід\",\n    \"\"]]\nat TechMapExcelExportUiTest.archivedPreviousVersionDownloadsAfterUiEdit(TechMapExcelExportUiTest.java:111)"
    }
  ]
}
```

## Докази Allure

- [Власні тестові дані](tech-map-archive-dev-02-evidence/cd84effa-479f-4e54-b959-93e90a25e1c6-attachment.txt)
- [Підсумок cleanup](tech-map-archive-dev-02-evidence/862207a7-a4a0-4803-816d-979188fac5e0-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/22151349-dfb7-4354-8399-17290da4d7c9-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/5527e0a1-622c-450d-94fa-d5fe23bfbd4c-attachment.txt)
- [TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](tech-map-archive-dev-02-evidence/c4654851-4cbd-46a2-8da8-dcba1b786a2b-attachment.png)
- [Запит експорту](tech-map-archive-dev-02-evidence/e362c591-81e8-45c3-b64a-dde77e8a3d83-attachment.txt)
- [TC-TM-XLSX-UI-001 - final state](tech-map-archive-dev-02-evidence/a1d8d50e-6ea3-4835-befb-dfa1c43301cf-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/2cb37c38-f0fc-4dbc-ad48-8173f56c1975-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/061d62a0-9e1b-4a6e-a105-c0354b243d10-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/81ad0bf4-74fa-4981-83b4-5ca439dd0ef6-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/1a3b9f77-b7b2-4d6c-a6c7-afa539def66c-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/34ca2167-1ba3-40ab-9145-2e86158802d0-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/0ddb50e0-26f9-4c98-8f9d-90961afa91c9-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/861680be-58f2-4d3e-8e22-e71402f7cb3f-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/f06715ce-3991-49c5-bf7d-0a8b7f3fb23e-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/7d28305a-e782-422e-8208-dad0d655e95b-attachment.xlsx) — 2 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/42468672-c61f-44ad-9233-cc340b7d9e11-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/1eb6beda-3b4d-410c-9ca9-6dec85cd4492-attachment.xlsx) — 3 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/47b860a5-fa3b-4155-996a-e1a074ad6b8c-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/cd62a629-9e20-470d-bf3c-8c899eff5828-attachment.xlsx) — 0 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/dabdcc66-19ba-4b70-b103-952fde25ea0e-attachment.txt)
- [TC-TM-XLSX-UI-003 — список для звірки двох експортів](tech-map-archive-dev-02-evidence/a03f2028-ad51-465b-aa61-3dbf35b4cc35-attachment.png)
- [Запит експорту](tech-map-archive-dev-02-evidence/e533c285-bab8-433f-bcfe-188d6a6080f8-attachment.txt)
- [TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](tech-map-archive-dev-02-evidence/f29a6cd4-0bfb-44e8-ab84-6a1eb828ce9e-attachment.png)
- [Запит експорту](tech-map-archive-dev-02-evidence/a4376f30-fc8e-414a-ab7e-0bf7257dd732-attachment.txt)
- [TC-TM-XLSX-UI-003 - final state](tech-map-archive-dev-02-evidence/7c5ac24d-f03b-4697-b884-36bd040a054b-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/cf26e134-b256-4265-9bdf-088198b36560-attachment.xlsx) — 4 рядків даних
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/13031e2a-683a-41ec-9402-d5753c9b0b7d-attachment.xlsx) — 17398 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/6ba13f82-1229-47ca-9041-4eed05212d3c-attachment.txt)
- [Власні тестові дані](tech-map-archive-dev-02-evidence/bf7a5432-e999-480f-bd30-b39364295586-attachment.txt)
- [Підсумок cleanup](tech-map-archive-dev-02-evidence/a061b24b-8009-41f8-a71e-8f4ad0a612fb-attachment.txt)
- [GET архівних карт](tech-map-archive-dev-02-evidence/b0870a5a-4d99-4c7d-8528-9575695176b9-attachment.txt)
- [Архівний XLSX — фактичні рядки](tech-map-archive-dev-02-evidence/8ecf643d-9aef-42f7-9171-01b4c34440ca-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/44100770-9c8c-4985-9d8c-4ccc597a0872-attachment.xlsx) — 0 рядків даних
- [TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](tech-map-archive-dev-02-evidence/09881bb6-00bf-402a-befa-6e28bda14dc3-attachment.png)
- [Запит експорту](tech-map-archive-dev-02-evidence/3a9d1d3b-5840-40b8-847e-1237533c181a-attachment.txt)
- [TC-TM-XLSX-UI-002 - final state](tech-map-archive-dev-02-evidence/4ff400f4-051d-4f8b-a15e-a9d7b021e196-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/65476b7a-113c-406b-911d-f9eed53d69ea-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/4f5aaf5b-059f-4265-b200-762e61ed0d7a-attachment.txt)
- [GET списку для батьківської локації](tech-map-archive-dev-02-evidence/4d17e7ab-6782-45b0-8a28-8845f0fad879-attachment.txt)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/b2595642-b7a6-49e3-b3ce-cd303e499635-attachment.xlsx) — 4 рядків даних
- [XLSX — Тех_карти](tech-map-archive-dev-02-evidence/fab83601-fd07-4ac9-be99-d39293e8a436-attachment.txt)
- [TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії](tech-map-archive-dev-02-evidence/40e492c2-04fa-48f4-9b2f-4e707d16afb1-attachment.png)
- [TC-TM-XLSX-UI-004 — архівний список перед Excel](tech-map-archive-dev-02-evidence/f8a2d943-d3ad-4bfc-9cca-bd01ed889301-attachment.png)
- [Запит експорту](tech-map-archive-dev-02-evidence/16c523dc-3ee6-47a5-96fe-dae321d91c4f-attachment.txt)
- [Архівний XLSX — фактичні рядки](tech-map-archive-dev-02-evidence/2310c494-19c0-4d65-8647-49ef8d304db7-attachment.txt)
- [TC-TM-XLSX-UI-004 - failure](tech-map-archive-dev-02-evidence/f2679eb9-b5a0-404e-b3ad-f7a8f9c2bac7-attachment.png)
- [Оригінальний XLSX — Тех_карти](tech-map-archive-dev-02-evidence/9aa14720-a74c-4a02-b632-48275cb4ee76-attachment.xlsx) — 0 рядків даних
