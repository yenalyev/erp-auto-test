# TestNG і Allure — dev-r2-diagnostic

total=6, passed=1, failed=5, skipped=0

- `exportsExactRowsForFiltersAndEmptyResult` — **FAIL** (6263 мс).
- `parentLocationExportsSameMatchesAsList` — **FAIL** (918 мс).
- `scopedReaderCanExportOwnLocationOnly` — **PASS** (14132 мс).
- `dataExportUsesSameWorkbookContract` — **FAIL** (33257 мс).
- `parentLocationDownloadsVisibleChildTechMap` — **FAIL** (69741 мс).
- `techMapsButtonDownloadsFilteredWorkbook` — **FAIL** (30667 мс).

## Конфігурація та cleanup

- `cleanupExportData` — **PASS** × 2.

## TC-TM-XLSX-API-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-raw-_1796386717574_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-alt-a-_1796386718697_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-alt-b-_1796386719063_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-product-_1796386717949_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-raw-_1796386717574_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-alt-a-_1796386718697_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-alt-b-_1796386719063_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5923",
    "tm-xlsx-ca0a3066-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-ca0a3066-product-_1796386717949_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```


**GET списку для батьківської локації**

```text
storageId=14989, child=14990, visibleIds=[5923]
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-UI-001 — BROKEN

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Перегляд тех. карт")) to be visible
```


## TC-TM-XLSX-API-001 — FAILED

```text
Expecting actual:
  TechnologicalMapResponse(id=5923, name=tm-xlsx-ca0a3066-production, type=PRODUCTION, version=1, groupId=00bef18f-1540-4c17-8d6f-248a779a6e18, dateTime=2026-12-04T12:18:39.925638Z, storages=[SimpleEntityResponse(id=14990, name=tm-xlsx-ca0a3066-work-loc_1796386715265_T1, notes=#tm-xlsx-ca0a3066)], input=[ResourceUsageResponse(resource=ResourceResponse(id=17179, name=tm-xlsx-ca0a3066-raw-_1796386717574_T1, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=1.5, totalAmount=null, adjustableAmount=false, weightSpec=null)], output=[ResourceUsageResponse(resource=ResourceResponse(id=17180, name=tm-xlsx-ca0a3066-product-_1796386717949_T1, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=2.0, totalAmount=null, adjustableAmount=false, weightSpec=null)], groups=[TechnologicalMapAlternativeGroupResponse(id=946, name=Заміна сировини, alternativeResources=[TechnologicalMapAlternativeGroupResourceResponse(weightSpec=null, id=1920, resource=ResourceResponse(id=17182, name=tm-xlsx-ca0a3066-alt-a-_1796386718697_T1, active=null, nonSeries=null, unit=MeasurementUnitResponse(id=1, name=null, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), amount=0.25, isDefault=true), TechnologicalMapAlternativeGroupResourceResponse(weightSpec=null, id=1921, resource=ResourceResponse(id=17183, name=tm-xlsx-ca0a3066-alt-b-_1796386719063_T1, active=null, nonSeries=null, unit=MeasurementUnitResponse(id=1, name=null, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), amount=0.75, isDefault=false)])])
to be equal to:
  TechnologicalMapResponse(id=5923, name=tm-xlsx-ca0a3066-production, type=PRODUCTION, version=1, groupId=00bef18f-1540-4c17-8d6f-248a779a6e18, dateTime=2026-12-04T12:18:39.925638Z, storages=[SimpleEntityResponse(id=14990, name=tm-xlsx-ca0a
```


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-raw-_1796386717574_T1 | шт | 1.5 | Вхід | 
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-alt-a-_1796386718697_T1 | шт | 0.25 | Вхід | Заміна сировини
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-alt-b-_1796386719063_T1 | шт | 0.75 | Вхід | Заміна сировини
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-product-_1796386717949_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-raw-_1796386717574_T1 | шт | 1.5 | Вхід | 
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-alt-a-_1796386718697_T1 | шт | 0.25 | Вхід | Заміна сировини
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-alt-b-_1796386719063_T1 | шт | 0.75 | Вхід | Заміна сировини
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-product-_1796386717949_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5925 | tm-xlsx-ca0a3066-archived | Розбір | Архівна | tm-xlsx-ca0a3066-raw-_1796386717574_T1 | шт | 1.5 | Вхід | 
5925 | tm-xlsx-ca0a3066-archived | Розбір | Архівна | tm-xlsx-ca0a3066-product-_1796386717949_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5926 | tm-xlsx-ca0a3066-cutting | Розкрій | Активна | tm-xlsx-ca0a3066-raw-_1796386717574_T1 | шт | 1.5 | Вхід | 
5926 | tm-xlsx-ca0a3066-cutting | Розкрій | Активна | tm-xlsx-ca0a3066-product-_1796386717949_T1 | шт | 2 | Вихід | 
5926 | tm-xlsx-ca0a3066-cutting | Розкрій | Активна | tm-xlsx-ca0a3066-control-_1796386718315_T1 | шт | 3 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-UI-002 — BROKEN

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\progress.js:75:26)
    at Frame.fill (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\frames.js:1071:23)
    at FrameDispatcher.fill (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\dispatchers\frameDispatcher.js:171:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-8206150008171222092\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByPlaceholder("Введіть назву техкарти...")
```


## TC-TM-XLSX-UI-003 — FAILED

```text
Expecting actual:
  TechnologicalMapResponse(id=5928, name=tm-xlsx-439e624f-production, type=PRODUCTION, version=1, groupId=3acee875-f797-46c1-8675-c684731b023a, dateTime=2026-12-04T12:19:33.289024Z, storages=[SimpleEntityResponse(id=14994, name=tm-xlsx-439e624f-work-loc_1796386767019_T1, notes=#tm-xlsx-439e624f)], input=[ResourceUsageResponse(resource=ResourceResponse(id=17186, name=tm-xlsx-439e624f-raw-_1796386769703_T1, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=1.5, totalAmount=null, adjustableAmount=false, weightSpec=null)], output=[ResourceUsageResponse(resource=ResourceResponse(id=17187, name=tm-xlsx-439e624f-product-_1796386770304_T1, active=null, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=null, imagePath=null, productWeight=null, productWeightSource=null), amount=2.0, totalAmount=null, adjustableAmount=false, weightSpec=null)], groups=[TechnologicalMapAlternativeGroupResponse(id=947, name=Заміна сировини, alternativeResources=[TechnologicalMapAlternativeGroupResourceResponse(weightSpec=null, id=1922, resource=ResourceResponse(id=17189, name=tm-xlsx-439e624f-alt-a-_1796386771341_T1, active=null, nonSeries=null, unit=MeasurementUnitResponse(id=1, name=null, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), amount=0.25, isDefault=true), TechnologicalMapAlternativeGroupResourceResponse(weightSpec=null, id=1923, resource=ResourceResponse(id=17190, name=tm-xlsx-439e624f-alt-b-_1796386771846_T1, active=null, nonSeries=null, unit=MeasurementUnitResponse(id=1, name=null, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null, productWeight=null, productWeightSource=null), amount=0.75, isDefault=false)])])
to be equal to:
  TechnologicalMapResponse(id=5928, name=tm-xlsx-439e624f-production, type=PRODUCTION, version=1, groupId=3acee875-f797-46c1-8675-c684731b023a, dateTime=2026-12-04T12:19:33.289024Z, storages=[SimpleEntityResponse(id=14994, name=tm-xlsx-439e
```


**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=14994&name=tm-xlsx-439e624f&productTerm=tm-xlsx-439e624f-product-_1796386770304_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

**Запит експорту**

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```

## TC-TM-XLSX-API-003 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-raw-_1796386717574_T1 | шт | 1.5 | Вхід | 
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-alt-a-_1796386718697_T1 | шт | 0.25 | Вхід | Заміна сировини
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-alt-b-_1796386719063_T1 | шт | 0.75 | Вхід | Заміна сировини
5923 | tm-xlsx-ca0a3066-production | Виготовлення | Активна | tm-xlsx-ca0a3066-product-_1796386717949_T1 | шт | 2 | Вихід |
```

## ID тестових даних і підсумок cleanup

```text
tm-xlsx-439e624f, errors=[]
tm-xlsx-439e624f, locations=[14993, 14994, 14995, 14996], maps=[5928, 5929, 5930, 5931, 5932], resources=[17186, 17187, 17188, 17189, 17190]
tm-xlsx-ca0a3066, errors=[]
tm-xlsx-ca0a3066, locations=[14989, 14990, 14991, 14992], maps=[5923, 5924, 5925, 5926, 5927], resources=[17179, 17180, 17181, 17182, 17183]
```
