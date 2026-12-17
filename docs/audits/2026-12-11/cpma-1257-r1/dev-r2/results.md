# cpma-1257-dev-20261211-r2: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'PASS': 6, 'FAIL': 1}. Configuration failures: 0.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-TM-XLSX-API-001 — PASS

Час: 2026-12-11T13:33:31; тривалість: 8484 мс.

## TC-TM-XLSX-API-002 — PASS

Час: 2026-12-11T13:33:39; тривалість: 768 мс.

## TC-TM-XLSX-API-003 — PASS

Час: 2026-12-11T13:33:40; тривалість: 10786 мс.

## TC-TM-XLSX-API-004 — FAIL

Час: 2026-12-11T13:33:51; тривалість: 1983 мс.

```text
Expecting actual:
  []
to contain exactly in any order:
  [["6069",
    "tm-xlsx-ded80d13-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-ded80d13-raw-_1796988800862_T3",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["6069",
    "tm-xlsx-ded80d13-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-ded80d13-product-_1796988801998_T3",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["6069",
    "tm-xlsx-ded80d13-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-ded80d13-raw-_1796988800862_T3",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["6069",
    "tm-xlsx-ded80d13-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-ded80d13-product-_1796988801998_T3",
    "шт",
    "2",
    "Вихід",
    ""]]
```

## TC-TM-XLSX-UI-003 — PASS

Час: 2026-12-11T13:34:18; тривалість: 14197 мс.

## TC-TM-XLSX-UI-002 — PASS

Час: 2026-12-11T13:34:33; тривалість: 7669 мс.

## TC-TM-XLSX-UI-001 — PASS

Час: 2026-12-11T13:34:40; тривалість: 8756 мс.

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

## Докази: [TC-TM-XLSX-UI-001] techMapsButtonDownloadsFilteredWorkbook

![TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](allure-results/83ad0a8b-e10d-429e-ac2e-d323a070647a-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15915&name=tm-xlsx-d43135d8&productTerm=tm-xlsx-d43135d8-product-_1796988851208_T3&ingredientTerm=tm-xlsx-d43135d8-raw-_1796988850563_T3&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-d43135d8&categoryIds=273 → 200
```

![TC-TM-XLSX-UI-001 - final state](allure-results/c3450c79-0f81-42e1-b943-738ed546cb6c-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/9c79f5d5-5c44-46d2-af86-23c5a76b3dc4-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-raw-_1796988850563_T3 | шт | 1.5 | Вхід | 
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-alt-a-_1796988851912_T3 | шт | 0.25 | Вхід | Заміна сировини
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-alt-b-_1796988852244_T3 | шт | 0.75 | Вхід | Заміна сировини
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-product-_1796988851208_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-001] exportsExactRowsForFiltersAndEmptyResult

[Оригінальний XLSX — Тех_карти](allure-results/a45fe49d-de8b-4b39-9b63-ee1ae080679a-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-raw-_1796988800862_T3 | шт | 1.5 | Вхід | 
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-a-_1796988802762_T3 | шт | 0.25 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-b-_1796988803136_T3 | шт | 0.75 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-product-_1796988801998_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/d1a72b1b-a242-4094-af34-a0db8eaebab7-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-raw-_1796988800862_T3 | шт | 1.5 | Вхід | 
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-a-_1796988802762_T3 | шт | 0.25 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-b-_1796988803136_T3 | шт | 0.75 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-product-_1796988801998_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/04e0b332-6a1a-46db-bce1-4a8f613605ef-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/ee519c4a-4b71-47cc-bd3e-c981afd1424e-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6066 | tm-xlsx-ded80d13-archived | Розбір | Архівна | tm-xlsx-ded80d13-raw-_1796988800862_T3 | шт | 1.5 | Вхід | 
6066 | tm-xlsx-ded80d13-archived | Розбір | Архівна | tm-xlsx-ded80d13-product-_1796988801998_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/e8bc989e-7202-42e2-a299-3f597a924574-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6067 | tm-xlsx-ded80d13-cutting | Розкрій | Активна | tm-xlsx-ded80d13-raw-_1796988800862_T3 | шт | 1.5 | Вхід | 
6067 | tm-xlsx-ded80d13-cutting | Розкрій | Активна | tm-xlsx-ded80d13-product-_1796988801998_T3 | шт | 2 | Вихід | 
6067 | tm-xlsx-ded80d13-cutting | Розкрій | Активна | tm-xlsx-ded80d13-control-_1796988802373_T3 | шт | 3 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/d090091d-7d69-4bee-a2e4-9e53ac8cc06d-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-API-002] parentLocationExportsSameMatchesAsList

### GET списку для батьківської локації

```text
storageId=15910, child=15911, visibleIds=[6064]
```

[Оригінальний XLSX — Тех_карти](allure-results/820779e3-e895-4319-9348-dbe60aefc0c1-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-raw-_1796988800862_T3 | шт | 1.5 | Вхід | 
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-a-_1796988802762_T3 | шт | 0.25 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-b-_1796988803136_T3 | шт | 0.75 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-product-_1796988801998_T3 | шт | 2 | Вихід | 
```

## Докази: com.erp.tests.functional.tech_map.TechMapExcelExportApiTest

### Власні тестові дані

```text
tm-xlsx-ded80d13, locations=[15910, 15911, 15912, 15913], maps=[6064, 6065, 6066, 6067, 6068], resources=[17833, 17834, 17835, 17836, 17837]
```

### Підсумок cleanup

```text
tm-xlsx-ded80d13, errors=[]
```

## Докази: [TC-TM-XLSX-API-004] exportsArchivedVersionShownByList

### GET архівних карт

```text
name=tm-xlsx-ded80d13-history, visibleIds=[6069]
```

[Оригінальний XLSX — Тех_карти](allure-results/48398284-4253-4edf-b693-8352165af6f8-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-UI-003] dataExportUsesSameWorkbookContract

![TC-TM-XLSX-UI-003 — список для звірки двох експортів](allure-results/30c3ff9e-5fd9-4b40-bb20-156b6edfee67-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15915&name=tm-xlsx-d43135d8&productTerm=tm-xlsx-d43135d8-product-_1796988851208_T3&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](allure-results/669fe885-dd1e-4020-9686-6b769347b251-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```

![TC-TM-XLSX-UI-003 - final state](allure-results/4c6a738f-bf42-4d95-983f-7b9ad44f0590-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/63f05430-bcba-4a1a-9ccd-5928b9604519-attachment.xlsx)

[Оригінальний XLSX — Тех_карти](allure-results/866d7f30-029c-404b-bea4-72257297cb4f-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6073 | tm-xlsx-d43135d8-archived | Розбір | Архівна | tm-xlsx-d43135d8-raw-_1796988850563_T3 | шт | 1.5 | Вхід | 
6073 | tm-xlsx-d43135d8-archived | Розбір | Архівна | tm-xlsx-d43135d8-product-_1796988851208_T3 | шт | 2 | Вихід | 
6072 | tm-xlsx-d43135d8-control | Виготовлення | Активна | tm-xlsx-d43135d8-raw-_1796988850563_T3 | шт | 1.5 | Вхід | 
6072 | tm-xlsx-d43135d8-control | Виготовлення | Активна | tm-xlsx-d43135d8-control-_1796988851553_T3 | шт | 2 | Вихід | 
6074 | tm-xlsx-d43135d8-cutting | Розкрій | Активна | tm-xlsx-d43135d8-raw-_1796988850563_T3 | шт | 1.5 | Вхід | 
6074 | tm-xlsx-d43135d8-cutting | Розкрій | Активна | tm-xlsx-d43135d8-product-_1796988851208_T3 | шт | 2 | Вихід | 
6074 | tm-xlsx-d43135d8-cutting | Розкрій | Активна | tm-xlsx-d43135d8-control-_1796988851553_T3 | шт | 3 | Вихід | 
6075 | tm-xlsx-d43135d8-outside | Виготовлення | Активна | tm-xlsx-d43135d8-raw-_1796988850563_T3 | шт | 1.5 | Вхід | 
6075 | tm-xlsx-d43135d8-outside | Виготовлення | Активна | tm-xlsx-d43135d8-product-_1796988851208_T3 | шт | 2 | Вихід | 
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-raw-_1796988850563_T3 | шт | 1.5 | Вхід | 
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-alt-a-_1796988851912_T3 | шт | 0.25 | Вхід | Заміна сировини
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-alt-b-_1796988852244_T3 | шт | 0.75 | Вхід | Заміна сировини
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-product-_1796988851208_T3 | шт | 2 | Вихід | 
```

## Докази: com.erp.tests.ui.TechMapExcelExportUiTest

### Власні тестові дані

```text
tm-xlsx-d43135d8, locations=[15914, 15915, 15916, 15917], maps=[6071, 6072, 6073, 6074, 6075], resources=[17838, 17839, 17840, 17841, 17842]
```

### Підсумок cleanup

```text
tm-xlsx-d43135d8, errors=[]
```

## Докази: [TC-TM-XLSX-UI-002] parentLocationDownloadsVisibleChildTechMap

![TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](allure-results/4ac5323d-7f7d-4c4e-89e7-214f6d96f0b1-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15914&name=tm-xlsx-d43135d8&productTerm=tm-xlsx-d43135d8-product-_1796988851208_T3&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-002 - final state](allure-results/92dfd172-2052-4ff5-8c63-05bfdab43916-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/ed0eb259-ea74-40f6-86c1-a514624cc339-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-raw-_1796988850563_T3 | шт | 1.5 | Вхід | 
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-alt-a-_1796988851912_T3 | шт | 0.25 | Вхід | Заміна сировини
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-alt-b-_1796988852244_T3 | шт | 0.75 | Вхід | Заміна сировини
6071 | tm-xlsx-d43135d8-production | Виготовлення | Активна | tm-xlsx-d43135d8-product-_1796988851208_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-003] scopedReaderCanExportOwnLocationOnly

[Оригінальний XLSX — Тех_карти](allure-results/8d3e59b2-b8fe-47ee-9889-163852cef3c2-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-raw-_1796988800862_T3 | шт | 1.5 | Вхід | 
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-a-_1796988802762_T3 | шт | 0.25 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-alt-b-_1796988803136_T3 | шт | 0.75 | Вхід | Заміна сировини
6064 | tm-xlsx-ded80d13-production | Виготовлення | Активна | tm-xlsx-ded80d13-product-_1796988801998_T3 | шт | 2 | Вихід | 
```
