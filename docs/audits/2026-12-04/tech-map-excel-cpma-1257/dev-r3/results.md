# TestNG і Allure — dev-r3

total=6, passed=1, failed=5, skipped=0

- `exportsExactRowsForFiltersAndEmptyResult` — **FAIL** (6491 мс).
- `parentLocationExportsSameMatchesAsList` — **FAIL** (901 мс).
- `scopedReaderCanExportOwnLocationOnly` — **PASS** (14382 мс).
- `dataExportUsesSameWorkbookContract` — **FAIL** (1739 мс).
- `parentLocationDownloadsVisibleChildTechMap` — **FAIL** (8775 мс).
- `techMapsButtonDownloadsFilteredWorkbook` — **FAIL** (1569 мс).

## Конфігурація та cleanup

- `cleanupExportData` — **PASS** × 2.

## TC-TM-XLSX-UI-003 — FAILED

```text
expected: "tm-xlsx-33c626d4-work-loc_1796386957476_T1"
 but was: "Завантаження…"
```

- [TC-TM-XLSX-UI-003 - failure](TC-TM-XLSX-UI-003-1.png)

## TC-TM-XLSX-API-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-raw-_1796386910898_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-alt-a-_1796386912097_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-alt-b-_1796386912469_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-product-_1796386911283_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-raw-_1796386910898_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-alt-a-_1796386912097_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-alt-b-_1796386912469_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5933",
    "tm-xlsx-e3a10621-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-e3a10621-product-_1796386911283_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```


**GET списку для батьківської локації**

```text
storageId=14997, child=14998, visibleIds=[5933]
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-001 — FAILED

```text
Expecting actual:
  TechnologicalMapResponse(id=5933, name=tm-xlsx-e3a10621-production, type=PRODUCTION, version=1, groupId=a9e867fd-5e5a-4db5-b828-a492b6345347, dateTime=2026-12-04T12:21:53.480175Z, storages=[SimpleEntityResponse(id=14998, name=tm-xlsx-e3a10621-work-loc_1796386908007_T1, notes=#tm-xlsx-e3a10621)], input=[ResourceUsageResponse(resource=ResourceResponse(id=17193, name=tm-xlsx-e3a10621-raw-_1796386910898_T1, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=1.5, totalAmount=null, adjustableAmount=false, weightSpec=null)], output=[ResourceUsageResponse(resource=ResourceResponse(id=17194, name=tm-xlsx-e3a10621-product-_1796386911283_T1, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=2.0, totalAmount=null, adjustableAmount=false, weightSpec=null)], groups=[TechnologicalMapAlternativeGroupResponse(id=948, name=Заміна сировини, alternativeResources=[TechnologicalMapAlternativeGroupResourceResponse(weightSpec=null, id=1924, resource=ResourceResponse(id=17196, name=tm-xlsx-e3a10621-alt-a-_1796386912097_T1, active=null, nonSeries=null, unit=MeasurementUnitResponse(id=1, name=null, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), amount=0.25, isDefault=true), TechnologicalMapAlternativeGroupResourceResponse(weightSpec=null, id=1925, resource=ResourceResponse(id=17197, name=tm-xlsx-e3a10621-alt-b-_1796386912469_T1, active=null, nonSeries=null, unit=MeasurementUnitResponse(id=1, name=null, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), amount=0.75, isDefault=false)])])
to be equal to:
  TechnologicalMapResponse(id=5933, name=tm-xlsx-e3a10621-production, type=PRODUCTION, version=1, groupId=a9e867fd-5e5a-4db5-b828-a492b6345347, dateTime=2026-12-04T12:21:53.480175Z, storages=[SimpleEntityResponse(id=14998, name=tm-xlsx-e3a1
```


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-raw-_1796386910898_T1 | шт | 1.5 | Вхід | 
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-alt-a-_1796386912097_T1 | шт | 0.25 | Вхід | Заміна сировини
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-alt-b-_1796386912469_T1 | шт | 0.75 | Вхід | Заміна сировини
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-product-_1796386911283_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-raw-_1796386910898_T1 | шт | 1.5 | Вхід | 
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-alt-a-_1796386912097_T1 | шт | 0.25 | Вхід | Заміна сировини
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-alt-b-_1796386912469_T1 | шт | 0.75 | Вхід | Заміна сировини
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-product-_1796386911283_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5935 | tm-xlsx-e3a10621-archived | Розбір | Архівна | tm-xlsx-e3a10621-raw-_1796386910898_T1 | шт | 1.5 | Вхід | 
5935 | tm-xlsx-e3a10621-archived | Розбір | Архівна | tm-xlsx-e3a10621-product-_1796386911283_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5936 | tm-xlsx-e3a10621-cutting | Розкрій | Активна | tm-xlsx-e3a10621-raw-_1796386910898_T1 | шт | 1.5 | Вхід | 
5936 | tm-xlsx-e3a10621-cutting | Розкрій | Активна | tm-xlsx-e3a10621-product-_1796386911283_T1 | шт | 2 | Вихід | 
5936 | tm-xlsx-e3a10621-cutting | Розкрій | Активна | tm-xlsx-e3a10621-control-_1796386911651_T1 | шт | 3 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-UI-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-raw-_1796386959496_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-alt-a-_1796386960737_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-alt-b-_1796386961072_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-product-_1796386959952_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-raw-_1796386959496_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-alt-a-_1796386960737_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-alt-b-_1796386961072_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5938",
    "tm-xlsx-33c626d4-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-33c626d4-product-_1796386959952_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```

- [TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](TC-TM-XLSX-UI-002-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15001&name=tm-xlsx-33c626d4&productTerm=tm-xlsx-33c626d4-product-_1796386959952_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```
- [TC-TM-XLSX-UI-002 - failure](TC-TM-XLSX-UI-002-2.png)

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-003 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-raw-_1796386910898_T1 | шт | 1.5 | Вхід | 
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-alt-a-_1796386912097_T1 | шт | 0.25 | Вхід | Заміна сировини
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-alt-b-_1796386912469_T1 | шт | 0.75 | Вхід | Заміна сировини
5933 | tm-xlsx-e3a10621-production | Виготовлення | Активна | tm-xlsx-e3a10621-product-_1796386911283_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-001 — FAILED

```text
expected: "tm-xlsx-33c626d4-work-loc_1796386957476_T1"
 but was: "Завантаження…"
```

- [TC-TM-XLSX-UI-001 - failure](TC-TM-XLSX-UI-001-1.png)

## ID тестових даних і підсумок cleanup

```text
tm-xlsx-33c626d4, errors=[]
tm-xlsx-33c626d4, locations=[15001, 15002, 15003, 15004], maps=[5938, 5939, 5940, 5941, 5942], resources=[17198, 17199, 17200, 17201, 17202]
tm-xlsx-e3a10621, errors=[]
tm-xlsx-e3a10621, locations=[14997, 14998, 14999, 15000], maps=[5933, 5934, 5935, 5936, 5937], resources=[17193, 17194, 17195, 17196, 17197]
```
