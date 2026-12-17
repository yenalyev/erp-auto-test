# tech-map-excel-20261215-r1: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'PASS': 8}. Configuration failures: 0.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-TM-XLSX-API-001 — PASS

Час: 2026-12-15T11:23:25; тривалість: 7966 мс.

## TC-TM-XLSX-API-002 — PASS

Час: 2026-12-15T11:23:33; тривалість: 746 мс.

## TC-TM-XLSX-API-003 — PASS

Час: 2026-12-15T11:23:34; тривалість: 10475 мс.

## TC-TM-XLSX-API-004 — PASS

Час: 2026-12-15T11:23:45; тривалість: 14984 мс.

## TC-TM-XLSX-UI-003 — PASS

Час: 2026-12-15T11:24:34; тривалість: 18509 мс.

## TC-TM-XLSX-UI-002 — PASS

Час: 2026-12-15T11:24:53; тривалість: 7853 мс.

## TC-TM-XLSX-UI-001 — PASS

Час: 2026-12-15T11:25:01; тривалість: 8930 мс.

## TC-TM-XLSX-UI-004 — PASS

Час: 2026-12-15T11:25:10; тривалість: 17594 мс.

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

## Докази: com.erp.tests.ui.TechMapExcelExportUiTest

### Власні тестові дані

```text
tm-xlsx-2f3f52d6, locations=[16544, 16545, 16546, 16547], maps=[6130, 6131, 6132, 6133, 6134], resources=[18072, 18073, 18074, 18075, 18076]
```

### Підсумок cleanup

```text
tm-xlsx-2f3f52d6, errors=[]
```

## Докази: [TC-TM-XLSX-API-003] scopedReaderCanExportOwnLocationOnly

[Оригінальний XLSX — Тех_карти](allure-results/b1a3bfbb-d8b9-4850-996a-2c53e8e90053-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-a-_1797326597673_T1 | шт | 0.25 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-b-_1797326598031_T1 | шт | 0.75 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-002] parentLocationDownloadsVisibleChildTechMap

![TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](allure-results/c4eb7ef7-c765-4f27-992a-da480266f85d-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16544&name=tm-xlsx-2f3f52d6&productTerm=tm-xlsx-2f3f52d6-product-_1797326664687_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-002 - final state](allure-results/64e70bde-6908-4caf-8e69-2a8f2d6912bb-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/88c3b759-5948-4a6a-a646-0027159bb054-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-alt-a-_1797326665646_T1 | шт | 0.25 | Вхід | Заміна сировини
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-alt-b-_1797326666132_T1 | шт | 0.75 | Вхід | Заміна сировини
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-004] archivedGroupDownloadsOnlyLatestVersionAfterUiEdit

![TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії](allure-results/2198a22e-b036-41fe-ba84-cec3103b4821-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16545&name=tm-xlsx-2f3f52d6-ui-history&productTerm=&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — архів порожній поки актуальна версія активна](allure-results/dca0ac49-98a9-454a-90f0-47abf73a92b4-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16545&name=tm-xlsx-2f3f52d6-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — один архівний рядок групи перед Excel](allure-results/98aa77b0-0ead-4693-bae5-e50f23667d39-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16545&name=tm-xlsx-2f3f52d6-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 - final state](allure-results/8e73a68a-e1fc-474e-8a6a-8ce6d811b308-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/468d540e-3207-431c-8797-818ebdca1994-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6136 | tm-xlsx-2f3f52d6-ui-history | Виготовлення | Активна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6136 | tm-xlsx-2f3f52d6-ui-history | Виготовлення | Активна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/5ecd4447-2eb7-4345-9521-c741d202476f-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/dea1416f-49ac-4ea2-89c6-d931045f2bd9-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6136 | tm-xlsx-2f3f52d6-ui-history | Виготовлення | Архівна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6136 | tm-xlsx-2f3f52d6-ui-history | Виготовлення | Архівна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 4 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-001] techMapsButtonDownloadsFilteredWorkbook

![TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](allure-results/e5382ec3-1137-4d39-996b-1fd4040bffc5-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16545&name=tm-xlsx-2f3f52d6&productTerm=tm-xlsx-2f3f52d6-product-_1797326664687_T1&ingredientTerm=tm-xlsx-2f3f52d6-raw-_1797326663753_T1&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-2f3f52d6&categoryIds=281 → 200
```

![TC-TM-XLSX-UI-001 - final state](allure-results/e595be95-124c-458e-bf9a-6a4b6fa0829b-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/69a96d0e-001d-42a6-968c-8c69c78f5542-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-alt-a-_1797326665646_T1 | шт | 0.25 | Вхід | Заміна сировини
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-alt-b-_1797326666132_T1 | шт | 0.75 | Вхід | Заміна сировини
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 2 | Вихід | 
```

## Докази: com.erp.tests.functional.tech_map.TechMapExcelExportApiTest

### Власні тестові дані

```text
tm-xlsx-71e3c9c9, locations=[16540, 16541, 16542, 16543], maps=[6123, 6124, 6125, 6126, 6127], resources=[18067, 18068, 18069, 18070, 18071]
```

### Підсумок cleanup

```text
tm-xlsx-71e3c9c9, errors=[]
```

## Докази: [TC-TM-XLSX-UI-003] dataExportUsesSameWorkbookContract

![TC-TM-XLSX-UI-003 — список для звірки двох експортів](allure-results/173da17f-81e7-4d0c-b8ab-c1485587a186-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16545&name=tm-xlsx-2f3f52d6&productTerm=tm-xlsx-2f3f52d6-product-_1797326664687_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](allure-results/c503fc67-03d3-441d-9091-ee4bb15283c9-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```

![TC-TM-XLSX-UI-003 - final state](allure-results/3a2b10e9-a5a7-4db6-af11-3d4c2b72e0e0-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/1137ea61-2f05-4be5-b5c2-f17866bdb697-attachment.xlsx)

[Оригінальний XLSX — Тех_карти](allure-results/d62298c2-cad2-492d-9568-263cb4c46832-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6132 | tm-xlsx-2f3f52d6-archived | Розбір | Архівна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6132 | tm-xlsx-2f3f52d6-archived | Розбір | Архівна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 2 | Вихід | 
6131 | tm-xlsx-2f3f52d6-control | Виготовлення | Активна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6131 | tm-xlsx-2f3f52d6-control | Виготовлення | Активна | tm-xlsx-2f3f52d6-control-_1797326665168_T1 | шт | 2 | Вихід | 
6133 | tm-xlsx-2f3f52d6-cutting | Розкрій | Активна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6133 | tm-xlsx-2f3f52d6-cutting | Розкрій | Активна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 2 | Вихід | 
6133 | tm-xlsx-2f3f52d6-cutting | Розкрій | Активна | tm-xlsx-2f3f52d6-control-_1797326665168_T1 | шт | 3 | Вихід | 
6134 | tm-xlsx-2f3f52d6-outside | Виготовлення | Активна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6134 | tm-xlsx-2f3f52d6-outside | Виготовлення | Активна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 2 | Вихід | 
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-raw-_1797326663753_T1 | шт | 1.5 | Вхід | 
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-alt-a-_1797326665646_T1 | шт | 0.25 | Вхід | Заміна сировини
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-alt-b-_1797326666132_T1 | шт | 0.75 | Вхід | Заміна сировини
6130 | tm-xlsx-2f3f52d6-production | Виготовлення | Активна | tm-xlsx-2f3f52d6-product-_1797326664687_T1 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-004] exportsOnlyLatestVersionOfArchivedGroup

[Оригінальний XLSX — Тех_карти](allure-results/afaa1dd6-7942-4371-af8e-eae8da7b3f37-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6129 | tm-xlsx-71e3c9c9-history | Виготовлення | Активна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6129 | tm-xlsx-71e3c9c9-history | Виготовлення | Активна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/2b1a1a39-3a0c-4340-97d8-7e4708f59e10-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

### GET архівних карт

```text
groupId=bcb6c584-134f-439d-8e20-ffeee70d8828, oldId=6128, latestId=6129, visibleIds=[6129]
```

[Оригінальний XLSX — Тех_карти](allure-results/51b8acff-7f03-4636-ac47-1587820f6b75-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6129 | tm-xlsx-71e3c9c9-history | Виготовлення | Архівна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6129 | tm-xlsx-71e3c9c9-history | Виготовлення | Архівна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/2ef7696a-531c-4560-a3d9-860527973937-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-API-001] exportsExactRowsForFiltersAndEmptyResult

[Оригінальний XLSX — Тех_карти](allure-results/e9b05f3e-a6c2-42d3-9745-0e463861005c-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-a-_1797326597673_T1 | шт | 0.25 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-b-_1797326598031_T1 | шт | 0.75 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/f59cde26-eb25-4bc9-a3f2-cd9e244e3948-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-a-_1797326597673_T1 | шт | 0.25 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-b-_1797326598031_T1 | шт | 0.75 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/a3966915-add9-4dfd-ae52-df3b53bf448a-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/85556d35-01e1-40ec-b9b1-a7387d08a871-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6125 | tm-xlsx-71e3c9c9-archived | Розбір | Архівна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6125 | tm-xlsx-71e3c9c9-archived | Розбір | Архівна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/296e9021-c914-434f-aefd-ac275e75a125-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6126 | tm-xlsx-71e3c9c9-cutting | Розкрій | Активна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6126 | tm-xlsx-71e3c9c9-cutting | Розкрій | Активна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 2 | Вихід | 
6126 | tm-xlsx-71e3c9c9-cutting | Розкрій | Активна | tm-xlsx-71e3c9c9-control-_1797326597332_T1 | шт | 3 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/1d2b5ee7-d694-41e4-a4bf-2e8dfa33863e-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-API-002] parentLocationExportsSameMatchesAsList

### GET списку для батьківської локації

```text
storageId=16540, child=16541, visibleIds=[6123]
```

[Оригінальний XLSX — Тех_карти](allure-results/ff14003c-414a-4224-bc82-a0ea0d931c8f-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-raw-_1797326596099_T1 | шт | 1.5 | Вхід | 
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-a-_1797326597673_T1 | шт | 0.25 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-alt-b-_1797326598031_T1 | шт | 0.75 | Вхід | Заміна сировини
6123 | tm-xlsx-71e3c9c9-production | Виготовлення | Активна | tm-xlsx-71e3c9c9-product-_1797326597020_T1 | шт | 2 | Вихід | 
```
