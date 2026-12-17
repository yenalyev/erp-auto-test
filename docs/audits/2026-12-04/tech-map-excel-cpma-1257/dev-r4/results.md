# TestNG і Allure — dev-r4

total=6, passed=3, failed=3, skipped=0

- `exportsExactRowsForFiltersAndEmptyResult` — **PASS** (7397 мс).
- `parentLocationExportsSameMatchesAsList` — **FAIL** (754 мс).
- `scopedReaderCanExportOwnLocationOnly` — **PASS** (12721 мс).
- `dataExportUsesSameWorkbookContract` — **PASS** (16528 мс).
- `parentLocationDownloadsVisibleChildTechMap` — **FAIL** (9403 мс).
- `techMapsButtonDownloadsFilteredWorkbook` — **FAIL** (1689 мс).

## Конфігурація та cleanup

- `cleanupExportData` — **PASS** × 2.

## TC-TM-XLSX-API-001 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-raw-_1796386998896_T1 | шт | 1.5 | Вхід | 
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-alt-a-_1796386999946_T1 | шт | 0.25 | Вхід | Заміна сировини
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-alt-b-_1796387000278_T1 | шт | 0.75 | Вхід | Заміна сировини
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-product-_1796386999249_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-raw-_1796386998896_T1 | шт | 1.5 | Вхід | 
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-alt-a-_1796386999946_T1 | шт | 0.25 | Вхід | Заміна сировини
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-alt-b-_1796387000278_T1 | шт | 0.75 | Вхід | Заміна сировини
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-product-_1796386999249_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5945 | tm-xlsx-c179db2d-archived | Розбір | Архівна | tm-xlsx-c179db2d-raw-_1796386998896_T1 | шт | 1.5 | Вхід | 
5945 | tm-xlsx-c179db2d-archived | Розбір | Архівна | tm-xlsx-c179db2d-product-_1796386999249_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5946 | tm-xlsx-c179db2d-cutting | Розкрій | Активна | tm-xlsx-c179db2d-raw-_1796386998896_T1 | шт | 1.5 | Вхід | 
5946 | tm-xlsx-c179db2d-cutting | Розкрій | Активна | tm-xlsx-c179db2d-product-_1796386999249_T1 | шт | 2 | Вихід | 
5946 | tm-xlsx-c179db2d-cutting | Розкрій | Активна | tm-xlsx-c179db2d-control-_1796386999603_T1 | шт | 3 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-003 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-raw-_1796386998896_T1 | шт | 1.5 | Вхід | 
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-alt-a-_1796386999946_T1 | шт | 0.25 | Вхід | Заміна сировини
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-alt-b-_1796387000278_T1 | шт | 0.75 | Вхід | Заміна сировини
5943 | tm-xlsx-c179db2d-production | Виготовлення | Активна | tm-xlsx-c179db2d-product-_1796386999249_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-raw-_1796387042522_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-alt-a-_1796387043642_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-alt-b-_1796387044086_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-product-_1796387042865_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-raw-_1796387042522_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-alt-a-_1796387043642_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-alt-b-_1796387044086_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5948",
    "tm-xlsx-dd5886f4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-dd5886f4-product-_1796387042865_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```

- [TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](TC-TM-XLSX-UI-002-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15009&name=tm-xlsx-dd5886f4&productTerm=tm-xlsx-dd5886f4-product-_1796387042865_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```
- [TC-TM-XLSX-UI-002 - failure](TC-TM-XLSX-UI-002-2.png)

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-UI-003 — PASSED

- [TC-TM-XLSX-UI-003 — список для звірки двох експортів](TC-TM-XLSX-UI-003-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15010&name=tm-xlsx-dd5886f4&productTerm=tm-xlsx-dd5886f4-product-_1796387042865_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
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
5950 | tm-xlsx-dd5886f4-archived | Розбір | Архівна | tm-xlsx-dd5886f4-raw-_1796387042522_T1 | шт | 1.5 | Вхід | 
5950 | tm-xlsx-dd5886f4-archived | Розбір | Архівна | tm-xlsx-dd5886f4-product-_1796387042865_T1 | шт | 2 | Вихід | 
5949 | tm-xlsx-dd5886f4-control | Виготовлення | Активна | tm-xlsx-dd5886f4-raw-_1796387042522_T1 | шт | 1.5 | Вхід | 
5949 | tm-xlsx-dd5886f4-control | Виготовлення | Активна | tm-xlsx-dd5886f4-control-_1796387043309_T1 | шт | 2 | Вихід | 
5951 | tm-xlsx-dd5886f4-cutting | Розкрій | Активна | tm-xlsx-dd5886f4-raw-_1796387042522_T1 | шт | 1.5 | Вхід | 
5951 | tm-xlsx-dd5886f4-cutting | Розкрій | Активна | tm-xlsx-dd5886f4-product-_1796387042865_T1 | шт | 2 | Вихід | 
5951 | tm-xlsx-dd5886f4-cutting | Розкрій | Активна | tm-xlsx-dd5886f4-control-_1796387043309_T1 | шт | 3 | Вихід | 
5952 | tm-xlsx-dd5886f4-outside | Виготовлення | Активна | tm-xlsx-dd5886f4-raw-_1796387042522_T1 | шт | 1.5 | Вхід | 
5952 | tm-xlsx-dd5886f4-outside | Виготовлення | Активна | tm-xlsx-dd5886f4-product-_1796387042865_T1 | шт | 2 | Вихід | 
5948 | tm-xlsx-dd5886f4-production | Виготовлення | Активна | tm-xlsx-dd5886f4-raw-_1796387042522_T1 | шт | 1.5 | Вхід | 
5948 | tm-xlsx-dd5886f4-production | Виготовлення | Активна | tm-xlsx-dd5886f4-alt-a-_1796387043642_T1 | шт | 0.25 | Вхід | Заміна сировини
5948 | tm-xlsx-dd5886f4-production | Виготовлення | Активна | tm-xlsx-dd5886f4-alt-b-_1796387044086_T1 | шт | 0.75 | Вхід | Заміна сировини
5948 | tm-xlsx-dd5886f4-production | Виготовлення | Активна | tm-xlsx-dd5886f4-product-_1796387042865_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-001 — FAILED

```text
expected: "tm-xlsx-dd5886f4-work-loc_1796387040878_T1"
 but was: "Завантаження…"
```

- [TC-TM-XLSX-UI-001 - failure](TC-TM-XLSX-UI-001-1.png)

## TC-TM-XLSX-API-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-raw-_1796386998896_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-alt-a-_1796386999946_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-alt-b-_1796387000278_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-product-_1796386999249_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-raw-_1796386998896_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-alt-a-_1796386999946_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-alt-b-_1796387000278_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5943",
    "tm-xlsx-c179db2d-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-c179db2d-product-_1796386999249_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```


**GET списку для батьківської локації**

```text
storageId=15005, child=15006, visibleIds=[5943]
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## ID тестових даних і підсумок cleanup

```text
tm-xlsx-c179db2d, errors=[]
tm-xlsx-c179db2d, locations=[15005, 15006, 15007, 15008], maps=[5943, 5944, 5945, 5946, 5947], resources=[17203, 17204, 17205, 17206, 17207]
tm-xlsx-dd5886f4, errors=[]
tm-xlsx-dd5886f4, locations=[15009, 15010, 15011, 15012], maps=[5948, 5949, 5950, 5951, 5952], resources=[17208, 17209, 17210, 17211, 17212]
```
