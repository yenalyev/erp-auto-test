# TestNG і Allure — dev-final

total=7, passed=4, failed=3, skipped=0

- `exportsExactRowsForFiltersAndEmptyResult` — **PASS** (6884 мс).
- `parentLocationExportsSameMatchesAsList` — **FAIL** (771 мс).
- `scopedReaderCanExportOwnLocationOnly` — **PASS** (13070 мс).
- `exportsArchivedVersionShownByList` — **FAIL** (1950 мс).
- `dataExportUsesSameWorkbookContract` — **PASS** (14792 мс).
- `parentLocationDownloadsVisibleChildTechMap` — **FAIL** (8140 мс).
- `techMapsButtonDownloadsFilteredWorkbook` — **PASS** (8686 мс).

## Конфігурація та cleanup

- `cleanupExportData` — **PASS** × 2.

## TC-TM-XLSX-UI-003 — PASSED

- [TC-TM-XLSX-UI-003 — список для звірки двох експортів](TC-TM-XLSX-UI-003-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15026&name=tm-xlsx-f46093de&productTerm=tm-xlsx-f46093de-product-_1796387492704_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```
- [TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](TC-TM-XLSX-UI-003-2.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```
- [TC-TM-XLSX-UI-003 - final state](TC-TM-XLSX-UI-003-3.png)

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5972 | tm-xlsx-f46093de-archived | Розбір | Архівна | tm-xlsx-f46093de-raw-_1796387491938_T1 | шт | 1.5 | Вхід | 
5972 | tm-xlsx-f46093de-archived | Розбір | Архівна | tm-xlsx-f46093de-product-_1796387492704_T1 | шт | 2 | Вихід | 
5971 | tm-xlsx-f46093de-control | Виготовлення | Активна | tm-xlsx-f46093de-raw-_1796387491938_T1 | шт | 1.5 | Вхід | 
5971 | tm-xlsx-f46093de-control | Виготовлення | Активна | tm-xlsx-f46093de-control-_1796387493155_T1 | шт | 2 | Вихід | 
5973 | tm-xlsx-f46093de-cutting | Розкрій | Активна | tm-xlsx-f46093de-raw-_1796387491938_T1 | шт | 1.5 | Вхід | 
5973 | tm-xlsx-f46093de-cutting | Розкрій | Активна | tm-xlsx-f46093de-product-_1796387492704_T1 | шт | 2 | Вихід | 
5973 | tm-xlsx-f46093de-cutting | Розкрій | Активна | tm-xlsx-f46093de-control-_1796387493155_T1 | шт | 3 | Вихід | 
5974 | tm-xlsx-f46093de-outside | Виготовлення | Активна | tm-xlsx-f46093de-raw-_1796387491938_T1 | шт | 1.5 | Вхід | 
5974 | tm-xlsx-f46093de-outside | Виготовлення | Активна | tm-xlsx-f46093de-product-_1796387492704_T1 | шт | 2 | Вихід | 
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-raw-_1796387491938_T1 | шт | 1.5 | Вхід | 
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-alt-a-_1796387493496_T1 | шт | 0.25 | Вхід | Заміна сировини
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-alt-b-_1796387493938_T1 | шт | 0.75 | Вхід | Заміна сировини
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-product-_1796387492704_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-raw-_1796387491938_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-alt-a-_1796387493496_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-alt-b-_1796387493938_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-product-_1796387492704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-raw-_1796387491938_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-alt-a-_1796387493496_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-alt-b-_1796387493938_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5970",
    "tm-xlsx-f46093de-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-f46093de-product-_1796387492704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```

- [TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](TC-TM-XLSX-UI-002-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15025&name=tm-xlsx-f46093de&productTerm=tm-xlsx-f46093de-product-_1796387492704_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```
- [TC-TM-XLSX-UI-002 - failure](TC-TM-XLSX-UI-002-2.png)

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-004 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5968",
    "tm-xlsx-4355d167-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-4355d167-raw-_1796387444509_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5968",
    "tm-xlsx-4355d167-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-4355d167-product-_1796387445340_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5968",
    "tm-xlsx-4355d167-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-4355d167-raw-_1796387444509_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5968",
    "tm-xlsx-4355d167-history",
    "Виготовлення",
    "Архівна",
    "tm-xlsx-4355d167-product-_1796387445340_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```


**GET архівних карт**

```text
name=tm-xlsx-4355d167-history, visibleIds=[5968]
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-003 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-raw-_1796387444509_T1 | шт | 1.5 | Вхід | 
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-alt-a-_1796387446040_T1 | шт | 0.25 | Вхід | Заміна сировини
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-alt-b-_1796387446390_T1 | шт | 0.75 | Вхід | Заміна сировини
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-product-_1796387445340_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-001 — PASSED

- [TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](TC-TM-XLSX-UI-001-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15026&name=tm-xlsx-f46093de&productTerm=tm-xlsx-f46093de-product-_1796387492704_T1&ingredientTerm=tm-xlsx-f46093de-raw-_1796387491938_T1&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-f46093de&categoryIds=271 → 200
```
- [TC-TM-XLSX-UI-001 - final state](TC-TM-XLSX-UI-001-2.png)

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-raw-_1796387491938_T1 | шт | 1.5 | Вхід | 
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-alt-a-_1796387493496_T1 | шт | 0.25 | Вхід | Заміна сировини
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-alt-b-_1796387493938_T1 | шт | 0.75 | Вхід | Заміна сировини
5970 | tm-xlsx-f46093de-production | Виготовлення | Активна | tm-xlsx-f46093de-product-_1796387492704_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-API-001 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-raw-_1796387444509_T1 | шт | 1.5 | Вхід | 
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-alt-a-_1796387446040_T1 | шт | 0.25 | Вхід | Заміна сировини
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-alt-b-_1796387446390_T1 | шт | 0.75 | Вхід | Заміна сировини
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-product-_1796387445340_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-raw-_1796387444509_T1 | шт | 1.5 | Вхід | 
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-alt-a-_1796387446040_T1 | шт | 0.25 | Вхід | Заміна сировини
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-alt-b-_1796387446390_T1 | шт | 0.75 | Вхід | Заміна сировини
5963 | tm-xlsx-4355d167-production | Виготовлення | Активна | tm-xlsx-4355d167-product-_1796387445340_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5965 | tm-xlsx-4355d167-archived | Розбір | Архівна | tm-xlsx-4355d167-raw-_1796387444509_T1 | шт | 1.5 | Вхід | 
5965 | tm-xlsx-4355d167-archived | Розбір | Архівна | tm-xlsx-4355d167-product-_1796387445340_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5966 | tm-xlsx-4355d167-cutting | Розкрій | Активна | tm-xlsx-4355d167-raw-_1796387444509_T1 | шт | 1.5 | Вхід | 
5966 | tm-xlsx-4355d167-cutting | Розкрій | Активна | tm-xlsx-4355d167-product-_1796387445340_T1 | шт | 2 | Вихід | 
5966 | tm-xlsx-4355d167-cutting | Розкрій | Активна | tm-xlsx-4355d167-control-_1796387445702_T1 | шт | 3 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-raw-_1796387444509_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-alt-a-_1796387446040_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-alt-b-_1796387446390_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-product-_1796387445340_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-raw-_1796387444509_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-alt-a-_1796387446040_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-alt-b-_1796387446390_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5963",
    "tm-xlsx-4355d167-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-4355d167-product-_1796387445340_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```


**GET списку для батьківської локації**

```text
storageId=15021, child=15022, visibleIds=[5963]
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## ID тестових даних і підсумок cleanup

```text
tm-xlsx-4355d167, errors=[]
tm-xlsx-4355d167, locations=[15021, 15022, 15023, 15024], maps=[5963, 5964, 5965, 5966, 5967], resources=[17223, 17224, 17225, 17226, 17227]
tm-xlsx-f46093de, errors=[]
tm-xlsx-f46093de, locations=[15025, 15026, 15027, 15028], maps=[5970, 5971, 5972, 5973, 5974], resources=[17228, 17229, 17230, 17231, 17232]
```
