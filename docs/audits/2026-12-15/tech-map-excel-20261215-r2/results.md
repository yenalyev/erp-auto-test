# tech-map-excel-20261215-r2: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'PASS': 8}. Configuration failures: 0.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-TM-XLSX-API-001 — PASS

Час: 2026-12-15T11:27:43; тривалість: 8023 мс.

## TC-TM-XLSX-API-002 — PASS

Час: 2026-12-15T11:27:51; тривалість: 781 мс.

## TC-TM-XLSX-API-003 — PASS

Час: 2026-12-15T11:27:52; тривалість: 10800 мс.

## TC-TM-XLSX-API-004 — PASS

Час: 2026-12-15T11:28:02; тривалість: 12220 мс.

## TC-TM-XLSX-UI-003 — PASS

Час: 2026-12-15T11:28:39; тривалість: 16667 мс.

## TC-TM-XLSX-UI-002 — PASS

Час: 2026-12-15T11:28:56; тривалість: 7802 мс.

## TC-TM-XLSX-UI-001 — PASS

Час: 2026-12-15T11:29:04; тривалість: 8846 мс.

## TC-TM-XLSX-UI-004 — PASS

Час: 2026-12-15T11:29:13; тривалість: 15844 мс.

## Конфігурація та cleanup

```json
{
  "configurationFailures": [],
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

## Докази: [TC-TM-XLSX-UI-003] dataExportUsesSameWorkbookContract

![TC-TM-XLSX-UI-003 — список для звірки двох експортів](allure-results/6d073045-a174-4085-bae9-6338ffba927d-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16553&name=tm-xlsx-48bf778e&productTerm=tm-xlsx-48bf778e-product-_1797326912261_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](allure-results/60558d3e-2b7b-4230-97ed-6a2882336ab4-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```

![TC-TM-XLSX-UI-003 - final state](allure-results/6751ec46-5adc-4bf8-964e-6d2d2ad7a69a-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/439cb21b-d74f-4615-9831-8ef49f997ddc-attachment.xlsx)

[Оригінальний XLSX — Тех_карти](allure-results/2b68892e-0847-43c1-86a2-c1aa001cf1b3-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6146 | tm-xlsx-48bf778e-archived | Розбір | Архівна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6146 | tm-xlsx-48bf778e-archived | Розбір | Архівна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 2 | Вихід | 
6145 | tm-xlsx-48bf778e-control | Виготовлення | Активна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6145 | tm-xlsx-48bf778e-control | Виготовлення | Активна | tm-xlsx-48bf778e-control-_1797326912659_T1 | шт | 2 | Вихід | 
6147 | tm-xlsx-48bf778e-cutting | Розкрій | Активна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6147 | tm-xlsx-48bf778e-cutting | Розкрій | Активна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 2 | Вихід | 
6147 | tm-xlsx-48bf778e-cutting | Розкрій | Активна | tm-xlsx-48bf778e-control-_1797326912659_T1 | шт | 3 | Вихід | 
6148 | tm-xlsx-48bf778e-outside | Виготовлення | Активна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6148 | tm-xlsx-48bf778e-outside | Виготовлення | Активна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 2 | Вихід | 
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-alt-a-_1797326913057_T1 | шт | 0.25 | Вхід | Заміна сировини
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-alt-b-_1797326913412_T1 | шт | 0.75 | Вхід | Заміна сировини
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 2 | Вихід | 
```

## Докази: com.erp.tests.ui.TechMapExcelExportUiTest

### Власні тестові дані

```text
tm-xlsx-48bf778e, locations=[16552, 16553, 16554, 16555], maps=[6144, 6145, 6146, 6147, 6148], resources=[18082, 18083, 18084, 18085, 18086]
```

### Підсумок cleanup

```text
tm-xlsx-48bf778e, errors=[]
```

## Докази: [TC-TM-XLSX-API-003] scopedReaderCanExportOwnLocationOnly

[Оригінальний XLSX — Тех_карти](allure-results/c13fb14c-b43a-4557-8420-88dd16ac55bf-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-a-_1797326855573_T1 | шт | 0.25 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-b-_1797326855914_T1 | шт | 0.75 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-004] archivedGroupDownloadsOnlyLatestVersionAfterUiEdit

![TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії](allure-results/06720105-24cf-4f3b-ad47-497196dd7671-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16553&name=tm-xlsx-48bf778e-ui-history&productTerm=&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — архів порожній поки актуальна версія активна](allure-results/533501d2-22b8-4ab7-9bad-8d0717a28d4b-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16553&name=tm-xlsx-48bf778e-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — один архівний рядок групи перед Excel](allure-results/e0207e01-4865-473c-bb49-919adbf644d0-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16553&name=tm-xlsx-48bf778e-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 - final state](allure-results/bd0392e0-63e1-48c5-9f81-60824fb85590-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/55f953ef-5a83-40c0-a2c9-06e2829c0daa-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6150 | tm-xlsx-48bf778e-ui-history | Виготовлення | Активна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6150 | tm-xlsx-48bf778e-ui-history | Виготовлення | Активна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/d7f6e1d8-1d20-4cd8-9b2f-d7388b0b97a0-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/9f0ac881-1190-4502-bf82-9bc0d2c78aa8-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6150 | tm-xlsx-48bf778e-ui-history | Виготовлення | Архівна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6150 | tm-xlsx-48bf778e-ui-history | Виготовлення | Архівна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 4 | Вихід | 
```

## Докази: com.erp.tests.functional.tech_map.TechMapExcelExportApiTest

### Власні тестові дані

```text
tm-xlsx-499010f7, locations=[16548, 16549, 16550, 16551], maps=[6137, 6138, 6139, 6140, 6141], resources=[18077, 18078, 18079, 18080, 18081]
```

### Підсумок cleanup

```text
tm-xlsx-499010f7, errors=[]
```

## Докази: [TC-TM-XLSX-API-001] exportsExactRowsForFiltersAndEmptyResult

[Оригінальний XLSX — Тех_карти](allure-results/34b15be3-9883-4cf0-8aa9-2b0b6b0bb047-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-a-_1797326855573_T1 | шт | 0.25 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-b-_1797326855914_T1 | шт | 0.75 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/1126fefe-6a26-4012-8ea5-f80f2e354f48-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-a-_1797326855573_T1 | шт | 0.25 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-b-_1797326855914_T1 | шт | 0.75 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/7ac00c89-1633-4c79-b93c-0e7733368c4f-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/c8b4625d-f9c0-430d-8072-1f325bea14d1-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/2fb9e988-6237-4580-bbb3-77e4958e5153-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/311ec254-f99c-483f-9c8f-5cbc3a06f610-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/8cbb8102-0af6-46f5-94c5-ba92b5de420f-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6139 | tm-xlsx-499010f7-archived | Розбір | Архівна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6139 | tm-xlsx-499010f7-archived | Розбір | Архівна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/b4d3393b-05a0-45fe-891b-b2d1c4fc49da-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6140 | tm-xlsx-499010f7-cutting | Розкрій | Активна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6140 | tm-xlsx-499010f7-cutting | Розкрій | Активна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 2 | Вихід | 
6140 | tm-xlsx-499010f7-cutting | Розкрій | Активна | tm-xlsx-499010f7-control-_1797326855217_T1 | шт | 3 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/f5417361-6e1a-41ca-a97d-613ee1b1b627-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-API-002] parentLocationExportsSameMatchesAsList

### GET списку для батьківської локації

```text
storageId=16548, child=16549, visibleIds=[6137]
```

[Оригінальний XLSX — Тех_карти](allure-results/ce5fe72c-927e-4644-86f3-d162ac72942f-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-a-_1797326855573_T1 | шт | 0.25 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-alt-b-_1797326855914_T1 | шт | 0.75 | Вхід | Заміна сировини
6137 | tm-xlsx-499010f7-production | Виготовлення | Активна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-001] techMapsButtonDownloadsFilteredWorkbook

![TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](allure-results/afe6ef49-4b35-4f4f-96a5-42632797e83d-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16553&name=tm-xlsx-48bf778e&productTerm=tm-xlsx-48bf778e-product-_1797326912261_T1&ingredientTerm=tm-xlsx-48bf778e-raw-_1797326911529_T1&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-48bf778e&categoryIds=283 → 200
```

![TC-TM-XLSX-UI-001 — фільтр без збігів перед експортом](allure-results/eb818730-70e3-47e6-9cf0-d6ea37647ea1-attachment.png)

![TC-TM-XLSX-UI-001 - final state](allure-results/0a543894-e77b-4997-a781-3fb6d578e640-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/3c3012b4-280c-4fcb-a70d-0d4c668ddc96-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-alt-a-_1797326913057_T1 | шт | 0.25 | Вхід | Заміна сировини
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-alt-b-_1797326913412_T1 | шт | 0.75 | Вхід | Заміна сировини
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 2 | Вихід | 
```

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16553&name=tm-xlsx-48bf778e-no-match&productTerm=tm-xlsx-48bf778e-product-_1797326912261_T1&ingredientTerm=tm-xlsx-48bf778e-raw-_1797326911529_T1&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-48bf778e&categoryIds=283 → 200
```

[Оригінальний XLSX — Тех_карти](allure-results/0511c061-8e14-45ac-a470-b0c737cfba70-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-UI-002] parentLocationDownloadsVisibleChildTechMap

![TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](allure-results/c4b007ed-a9b5-4bda-9bf4-08f2572df30a-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16552&name=tm-xlsx-48bf778e&productTerm=tm-xlsx-48bf778e-product-_1797326912261_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-002 - final state](allure-results/8ffc759a-afeb-4791-be07-8599c0e632a1-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/26e7439c-df48-4f10-9786-897bc21e6ca6-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-raw-_1797326911529_T1 | шт | 1.5 | Вхід | 
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-alt-a-_1797326913057_T1 | шт | 0.25 | Вхід | Заміна сировини
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-alt-b-_1797326913412_T1 | шт | 0.75 | Вхід | Заміна сировини
6144 | tm-xlsx-48bf778e-production | Виготовлення | Активна | tm-xlsx-48bf778e-product-_1797326912261_T1 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-004] exportsOnlyLatestVersionOfArchivedGroup

[Оригінальний XLSX — Тех_карти](allure-results/145e42f4-cbe8-427b-8475-5dfd36681f36-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6143 | tm-xlsx-499010f7-history | Виготовлення | Активна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6143 | tm-xlsx-499010f7-history | Виготовлення | Активна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/5e603a89-d2c0-4a30-9f78-d7d374c3b28b-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

### GET архівних карт

```text
groupId=b2e0e82c-1c5e-45d0-8077-825f468735c8, oldId=6142, latestId=6143, visibleIds=[6143]
```

[Оригінальний XLSX — Тех_карти](allure-results/c8913465-20d3-4df4-bf29-bbaa7561e030-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6143 | tm-xlsx-499010f7-history | Виготовлення | Архівна | tm-xlsx-499010f7-raw-_1797326853972_T1 | шт | 1.5 | Вхід | 
6143 | tm-xlsx-499010f7-history | Виготовлення | Архівна | tm-xlsx-499010f7-product-_1797326854870_T1 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/31119c7d-8363-4d96-9c91-36754110b9e2-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```
