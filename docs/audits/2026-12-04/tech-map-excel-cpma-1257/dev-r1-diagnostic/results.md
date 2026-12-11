# TestNG і Allure — dev-r1-diagnostic

total=6, passed=0, failed=6, skipped=0

- `exportsExactRowsForFiltersAndEmptyResult` — **FAIL** (2279 мс).
- `parentLocationExportsSameMatchesAsList` — **FAIL** (817 мс).
- `scopedReaderCanExportOwnLocationOnly` — **FAIL** (12572 мс).
- `dataExportUsesSameWorkbookContract` — **FAIL** (22316 мс).
- `parentLocationDownloadsVisibleChildTechMap` — **FAIL** (65543 мс).
- `techMapsButtonDownloadsFilteredWorkbook` — **FAIL** (31019 мс).

## Конфігурація та cleanup

- `cleanupExportData` — **PASS** × 2.

## TC-TM-XLSX-API-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-product-_1796386478704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-product-_1796386478704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```


**GET списку для батьківської локації**

```text
storageId=14981, child=14982, visibleIds=[5913]
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-001 — FAILED

```text
Expecting actual:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1,5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0,25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0,75",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-product-_1796386478704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
to contain exactly in any order:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-product-_1796386478704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
elements not found:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"]]
and elements not expected:
  [["
```


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-raw-_1796386478282_T1 | шт | 1,5 | Вхід | 
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1 | шт | 0,25 | Вхід | Заміна сировини
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1 | шт | 0,75 | Вхід | Заміна сировини
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-product-_1796386478704_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-003 — FAILED

```text
Expecting actual:
  [["5920",
    "tm-xlsx-1d916d2a-archived",
    "Розбір",
    "Архівна",
    "tm-xlsx-1d916d2a-raw-_1796386517167_T1",
    "шт",
    "1,5",
    "Вхід",
    ""],
    ["5920",
    "tm-xlsx-1d916d2a-archived",
    "Розбір",
    "Архівна",
    "tm-xlsx-1d916d2a-product-_1796386517485_T1",
    "шт",
    "2",
    "Вихід",
    ""],
    ["5919",
    "tm-xlsx-1d916d2a-control",
    "Виготовлення",
    "Активна",
    "tm-xlsx-1d916d2a-raw-_1796386517167_T1",
    "шт",
    "1,5",
    "Вхід",
    ""],
    ["5919",
    "tm-xlsx-1d916d2a-control",
    "Виготовлення",
    "Активна",
    "tm-xlsx-1d916d2a-control-_1796386517819_T1",
    "шт",
    "2",
    "Вихід",
    ""],
    ["5921",
    "tm-xlsx-1d916d2a-cutting",
    "Розкрій",
    "Активна",
    "tm-xlsx-1d916d2a-raw-_1796386517167_T1",
    "шт",
    "1,5",
    "Вхід",
    ""],
    ["5921",
    "tm-xlsx-1d916d2a-cutting",
    "Розкрій",
    "Активна",
    "tm-xlsx-1d916d2a-product-_1796386517485_T1",
    "шт",
    "2",
    "Вихід",
    ""],
    ["5921",
    "tm-xlsx-1d916d2a-cutting",
    "Розкрій",
    "Активна",
    "tm-xlsx-1d916d2a-control-_1796386517819_T1",
    "шт",
    "3",
    "Вихід",
    ""],
    ["5922",
    "tm-xlsx-1d916d2a-outside",
    "Виготовлення",
    "Активна",
    "tm-xlsx-1d916d2a-raw-_1796386517167_T1",
    "шт",
    "1,5",
    "Вхід",
    ""],
    ["5922",
    "tm-xlsx-1d916d2a-outside",
    "Виготовлення",
    "Активна",
    "tm-xlsx-1d916d2a-product-_1796386517485_T1",
    "шт",
    "2",
    "Вихід",
    ""],
    ["5918",
    "tm-xlsx-1d916d2a-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-1d916d2a-raw-_1796386517167_T1",
    "шт",
    "1,5",
    "Вхід",
    ""],
    ["5918",
    "tm-xlsx-1d916d2a-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-1d916d2a-alt-a-_1796386518145_T1",
    "шт",
    "0,25",
    "Вхід",
    "Заміна сировини"],
    ["5918",
    "tm-xlsx-1d916d2a-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-1d916d2a-alt-b-_1796386518485_T1",
    "шт",
    "0,75",
    "Вхід",
    "Заміна сировини"],
    ["5918",
    "tm
```


**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps → 200
```

**Запит експорту**

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5920 | tm-xlsx-1d916d2a-archived | Розбір | Архівна | tm-xlsx-1d916d2a-raw-_1796386517167_T1 | шт | 1,5 | Вхід | 
5920 | tm-xlsx-1d916d2a-archived | Розбір | Архівна | tm-xlsx-1d916d2a-product-_1796386517485_T1 | шт | 2 | Вихід | 
5919 | tm-xlsx-1d916d2a-control | Виготовлення | Активна | tm-xlsx-1d916d2a-raw-_1796386517167_T1 | шт | 1,5 | Вхід | 
5919 | tm-xlsx-1d916d2a-control | Виготовлення | Активна | tm-xlsx-1d916d2a-control-_1796386517819_T1 | шт | 2 | Вихід | 
5921 | tm-xlsx-1d916d2a-cutting | Розкрій | Активна | tm-xlsx-1d916d2a-raw-_1796386517167_T1 | шт | 1,5 | Вхід | 
5921 | tm-xlsx-1d916d2a-cutting | Розкрій | Активна | tm-xlsx-1d916d2a-product-_1796386517485_T1 | шт | 2 | Вихід | 
5921 | tm-xlsx-1d916d2a-cutting | Розкрій | Активна | tm-xlsx-1d916d2a-control-_1796386517819_T1 | шт | 3 | Вихід | 
5922 | tm-xlsx-1d916d2a-outside | Виготовлення | Активна | tm-xlsx-1d916d2a-raw-_1796386517167_T1 | шт | 1,5 | Вхід | 
5922 | tm-xlsx-1d916d2a-outside | Виготовлення | Активна | tm-xlsx-1d916d2a-product-_1796386517485_T1 | шт | 2 | Вихід | 
5918 | tm-xlsx-1d916d2a-production | Виготовлення | Активна | tm-xlsx-1d916d2a-raw-_1796386517167_T1 | шт | 1,5 | Вхід | 
5918 | tm-xlsx-1d916d2a-production | Виготовлення | Активна | tm-xlsx-1d916d2a-alt-a-_1796386518145_T1 | шт | 0,25 | Вхід | Заміна сировини
5918 | tm-xlsx-1d916d2a-production | Виготовлення | Активна | tm-xlsx-1d916d2a-alt-b-_1796386518485_T1 | шт | 0,75 | Вхід | Заміна сировини
5918 | tm-xlsx-1d916d2a-production | Виготовлення | Активна | tm-xlsx-1d916d2a-product-_1796386517485_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-002 — BROKEN

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\progress.js:75:26)
    at Frame.fill (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\frames.js:1071:23)
    at FrameDispatcher.fill (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\dispatchers\frameDispatcher.js:171:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByPlaceholder("Введіть назву техкарти...")
```


## TC-TM-XLSX-API-003 — FAILED

```text
Expecting actual:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1,5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0,25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0,75",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-product-_1796386478704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
to contain exactly in any order:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-product-_1796386478704_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
elements not found:
  [["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-raw-_1796386478282_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5913",
    "tm-xlsx-bf0f3bb6-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"]]
and elements not expected:
  [["
```


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-raw-_1796386478282_T1 | шт | 1,5 | Вхід | 
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-alt-a-_1796386479432_T1 | шт | 0,25 | Вхід | Заміна сировини
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-alt-b-_1796386479859_T1 | шт | 0,75 | Вхід | Заміна сировини
5913 | tm-xlsx-bf0f3bb6-production | Виготовлення | Активна | tm-xlsx-bf0f3bb6-product-_1796386478704_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-UI-001 — BROKEN

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-2689910853966486636\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Перегляд тех. карт")) to be visible
```


## ID тестових даних і підсумок cleanup

```text
tm-xlsx-1d916d2a, errors=[]
tm-xlsx-1d916d2a, locations=[14985, 14986, 14987, 14988], maps=[5918, 5919, 5920, 5921, 5922], resources=[17174, 17175, 17176, 17177, 17178]
tm-xlsx-bf0f3bb6, errors=[]
tm-xlsx-bf0f3bb6, locations=[14981, 14982, 14983, 14984], maps=[5913, 5914, 5915, 5916, 5917], resources=[17169, 17170, 17171, 17172, 17173]
```
