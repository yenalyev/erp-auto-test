# tech-map-cukrarnia-export-dev-20261215-r2: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'PASS': 8}. Configuration failures: 0.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-TM-XLSX-API-001 — PASS

Час: 2026-12-15T13:13:07; тривалість: 11762 мс.

## TC-TM-XLSX-API-002 — PASS

Час: 2026-12-15T13:13:19; тривалість: 5358 мс.

## TC-TM-XLSX-API-003 — PASS

Час: 2026-12-15T13:13:24; тривалість: 11526 мс.

## TC-TM-XLSX-API-004 — PASS

Час: 2026-12-15T13:13:35; тривалість: 12642 мс.

## TC-TM-XLSX-UI-003 — PASS

Час: 2026-12-15T13:14:21; тривалість: 20529 мс.

## TC-TM-XLSX-UI-002 — PASS

Час: 2026-12-15T13:14:42; тривалість: 13337 мс.

## TC-TM-XLSX-UI-001 — PASS

Час: 2026-12-15T13:14:55; тривалість: 14641 мс.

## TC-TM-XLSX-UI-004 — PASS

Час: 2026-12-15T13:15:10; тривалість: 22113 мс.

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

## Докази: [TC-TM-XLSX-UI-004] archivedGroupDownloadsOnlyLatestVersionAfterUiEdit

![TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії](allure-results/338cb5a7-d342-4497-b693-aa798cb64c2b-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16682&name=tm-xlsx-9ff5ab4c-ui-history&productTerm=&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — архів порожній поки актуальна версія активна](allure-results/ff2bcd5d-1efd-4117-bc8b-2bd8a3d3c910-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16682&name=tm-xlsx-9ff5ab4c-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — один архівний рядок групи перед Excel](allure-results/acc4cf2b-f7ea-4f2a-af19-844b50d93ee5-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16682&name=tm-xlsx-9ff5ab4c-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 - final state](allure-results/acf13c8c-12ca-45b6-8a00-f05a98a86608-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/2908bb21-addd-4ca5-acaf-87e6a6034454-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6178 | tm-xlsx-9ff5ab4c-ui-history | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6178 | tm-xlsx-9ff5ab4c-ui-history | Виготовлення | Активна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/5bd02662-3668-4ff5-8838-2f58576b0e30-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/9d2678f6-7fcb-4283-b3c8-5b06801aeabe-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6178 | tm-xlsx-9ff5ab4c-ui-history | Виготовлення | Архівна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6178 | tm-xlsx-9ff5ab4c-ui-history | Виготовлення | Архівна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 4 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-002] parentLocationExportsSameMatchesAsList

### GET списку для батьківської локації

```text
storageId=16675, child=16677, visibleIds=[6166, 6165]
```

[Оригінальний XLSX — Тех_карти](allure-results/ab8ca9aa-9c4a-4e6d-b196-86f75d0db72c-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6166 | tm-xlsx-6a12e856-control | Виготовлення | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6166 | tm-xlsx-6a12e856-control | Виготовлення | Активна | tm-xlsx-6a12e856-control-_1797333176837_T3 | шт | 2 | Вихід | 
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-a-_1797333177225_T3 | шт | 0.25 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-b-_1797333177606_T3 | шт | 0.75 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/c82688c1-0ef6-40b4-a779-7c53eb553105-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-a-_1797333177225_T3 | шт | 0.25 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-b-_1797333177606_T3 | шт | 0.75 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-001] techMapsButtonDownloadsFilteredWorkbook

![TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](allure-results/90589a45-84e1-4953-abfa-9aff7aafa1d7-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16682&name=tm-xlsx-9ff5ab4c&productTerm=tm-xlsx-9ff5ab4c-product-_1797333251823_T3&ingredientTerm=tm-xlsx-9ff5ab4c-raw-_1797333250957_T3&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-9ff5ab4c&categoryIds=287 → 200
```

![TC-TM-XLSX-UI-001 — фільтр без збігів перед експортом](allure-results/2071e248-40f2-4d0c-8b94-1d85109c5d51-attachment.png)

![TC-TM-XLSX-UI-001 - final state](allure-results/410cd703-21e9-433a-a511-4cb4ff057d60-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/47ed684a-bd91-490c-a3f6-41ec1e5967bc-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-a-_1797333252716_T3 | шт | 0.25 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-b-_1797333253149_T3 | шт | 0.75 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 2 | Вихід | 
```

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16682&name=tm-xlsx-9ff5ab4c-no-match&productTerm=tm-xlsx-9ff5ab4c-product-_1797333251823_T3&ingredientTerm=tm-xlsx-9ff5ab4c-raw-_1797333250957_T3&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-9ff5ab4c&categoryIds=287 → 200
```

[Оригінальний XLSX — Тех_карти](allure-results/02d8c5f4-979d-471f-8118-98714592cefb-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: com.erp.tests.functional.tech_map.TechMapExcelExportApiTest

### Власні тестові дані

```text
tm-xlsx-6a12e856, locations=[16675, 16676, 16677, 16678, 16679], maps=[6165, 6166, 6167, 6168, 6169], resources=[18104, 18105, 18106, 18107, 18108]
```

### Підсумок cleanup

```text
tm-xlsx-6a12e856, errors=[]
```

## Докази: [TC-TM-XLSX-API-004] exportsOnlyLatestVersionOfArchivedGroup

[Оригінальний XLSX — Тех_карти](allure-results/fb019c9f-4287-4c84-ab5e-7c4e0cccb877-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6171 | tm-xlsx-6a12e856-history | Виготовлення | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6171 | tm-xlsx-6a12e856-history | Виготовлення | Активна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/a2cea4fb-0589-4141-8844-3049f9de0ec6-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

### GET архівних карт

```text
groupId=7fb9615c-85eb-44fe-837a-1f39cd0c58ae, oldId=6170, latestId=6171, visibleIds=[6171]
```

[Оригінальний XLSX — Тех_карти](allure-results/d62c9e91-6c1b-4534-b8c2-b731fa6d1c1c-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6171 | tm-xlsx-6a12e856-history | Виготовлення | Архівна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6171 | tm-xlsx-6a12e856-history | Виготовлення | Архівна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/5c42a50a-8b00-409b-9856-bfdb18517e44-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-API-003] scopedReaderCanExportOwnLocationOnly

[Оригінальний XLSX — Тех_карти](allure-results/1e0ecf7e-12a4-4840-87e8-3b233e98e0ec-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-a-_1797333177225_T3 | шт | 0.25 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-b-_1797333177606_T3 | шт | 0.75 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-002] parentLocationDownloadsVisibleChildTechMap

![TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](allure-results/9cc05a07-4b45-4e73-ad28-14d0ba51e956-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16680&name=&productTerm=&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16680&name=tm-xlsx-9ff5ab4c&productTerm=tm-xlsx-9ff5ab4c-product-_1797333251823_T3&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-002 - final state](allure-results/a6467a4e-7e9b-4aa6-b27f-0c059530766e-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/d2c9be7f-51bd-4e75-92ee-9c0de4b918a6-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6173 | tm-xlsx-9ff5ab4c-control | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6173 | tm-xlsx-9ff5ab4c-control | Виготовлення | Активна | tm-xlsx-9ff5ab4c-control-_1797333252272_T3 | шт | 2 | Вихід | 
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-a-_1797333252716_T3 | шт | 0.25 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-b-_1797333253149_T3 | шт | 0.75 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/c23d5569-6d32-4603-9108-cad950c9c9f8-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-a-_1797333252716_T3 | шт | 0.25 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-b-_1797333253149_T3 | шт | 0.75 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-003] dataExportUsesSameWorkbookContract

![TC-TM-XLSX-UI-003 — список для звірки двох експортів](allure-results/272e45e8-fc03-488b-817d-e9a0b1c15a88-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16682&name=tm-xlsx-9ff5ab4c&productTerm=tm-xlsx-9ff5ab4c-product-_1797333251823_T3&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](allure-results/c109bcf7-f71e-40d0-8063-920c4cb63f72-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```

![TC-TM-XLSX-UI-003 - final state](allure-results/49dadf4a-d065-4a89-8457-a6267b7cff35-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/c736b2e2-c64f-4c24-af38-4f6d072b10b9-attachment.xlsx)

[Оригінальний XLSX — Тех_карти](allure-results/4f782acf-a0d0-44b4-bafc-e5551a497fc8-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6174 | tm-xlsx-9ff5ab4c-archived | Розбір | Архівна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6174 | tm-xlsx-9ff5ab4c-archived | Розбір | Архівна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 2 | Вихід | 
6173 | tm-xlsx-9ff5ab4c-control | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6173 | tm-xlsx-9ff5ab4c-control | Виготовлення | Активна | tm-xlsx-9ff5ab4c-control-_1797333252272_T3 | шт | 2 | Вихід | 
6175 | tm-xlsx-9ff5ab4c-cutting | Розкрій | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6175 | tm-xlsx-9ff5ab4c-cutting | Розкрій | Активна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 2 | Вихід | 
6175 | tm-xlsx-9ff5ab4c-cutting | Розкрій | Активна | tm-xlsx-9ff5ab4c-control-_1797333252272_T3 | шт | 3 | Вихід | 
6176 | tm-xlsx-9ff5ab4c-outside | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6176 | tm-xlsx-9ff5ab4c-outside | Виготовлення | Активна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 2 | Вихід | 
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-raw-_1797333250957_T3 | шт | 1.5 | Вхід | 
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-a-_1797333252716_T3 | шт | 0.25 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-alt-b-_1797333253149_T3 | шт | 0.75 | Вхід | Заміна сировини
6172 | tm-xlsx-9ff5ab4c-production | Виготовлення | Активна | tm-xlsx-9ff5ab4c-product-_1797333251823_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-001] exportsExactRowsForFiltersAndEmptyResult

[Оригінальний XLSX — Тех_карти](allure-results/0b8bc7be-7aff-4486-88aa-bd12430926aa-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-a-_1797333177225_T3 | шт | 0.25 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-b-_1797333177606_T3 | шт | 0.75 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/6e96c40e-f189-4fb6-9ab0-4a65a45f3386-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-a-_1797333177225_T3 | шт | 0.25 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-alt-b-_1797333177606_T3 | шт | 0.75 | Вхід | Заміна сировини
6165 | tm-xlsx-6a12e856-production | Виготовлення | Активна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/d1b6e17d-7142-462f-988c-ebf9662a4a8e-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/d49ca9a0-4fd5-4f05-bc3b-70fbf8fa07ee-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/69d9ba02-63b6-45f2-94d2-440d064cf5d9-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/e1a7f000-cc3e-4bcf-9435-78c17bee737a-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/449a544d-2b20-4c39-acc1-c17f89a81835-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6167 | tm-xlsx-6a12e856-archived | Розбір | Архівна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6167 | tm-xlsx-6a12e856-archived | Розбір | Архівна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/19f08b5c-5219-489c-8231-c93b78315465-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6168 | tm-xlsx-6a12e856-cutting | Розкрій | Активна | tm-xlsx-6a12e856-raw-_1797333174949_T3 | шт | 1.5 | Вхід | 
6168 | tm-xlsx-6a12e856-cutting | Розкрій | Активна | tm-xlsx-6a12e856-product-_1797333176456_T3 | шт | 2 | Вихід | 
6168 | tm-xlsx-6a12e856-cutting | Розкрій | Активна | tm-xlsx-6a12e856-control-_1797333176837_T3 | шт | 3 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/f030ae65-aabf-484f-82e6-392207120a7a-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: com.erp.tests.ui.TechMapExcelExportUiTest

### Власні тестові дані

```text
tm-xlsx-9ff5ab4c, locations=[16680, 16681, 16682, 16683, 16684], maps=[6172, 6173, 6174, 6175, 6176], resources=[18111, 18112, 18114, 18115, 18117]
```

### Підсумок cleanup

```text
tm-xlsx-9ff5ab4c, errors=[]
```
