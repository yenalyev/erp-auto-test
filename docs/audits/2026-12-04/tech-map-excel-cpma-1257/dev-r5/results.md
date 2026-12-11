# TestNG і Allure — dev-r5

total=6, passed=3, failed=3, skipped=0

- `exportsExactRowsForFiltersAndEmptyResult` — **PASS** (7476 мс).
- `parentLocationExportsSameMatchesAsList` — **FAIL** (749 мс).
- `scopedReaderCanExportOwnLocationOnly` — **PASS** (16143 мс).
- `dataExportUsesSameWorkbookContract` — **PASS** (16544 мс).
- `parentLocationDownloadsVisibleChildTechMap` — **FAIL** (8756 мс).
- `techMapsButtonDownloadsFilteredWorkbook` — **FAIL** (33766 мс).

## Конфігурація та cleanup

- `cleanupExportData` — **PASS** × 2.

## TC-TM-XLSX-UI-001 — BROKEN

```text
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-16105721546840774490\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16105721546840774490\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16105721546840774490\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-16105721546840774490\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-16105721546840774490\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"technological-maps-filter-categories-item-1\"]")
```

- [TC-TM-XLSX-UI-001 - failure](TC-TM-XLSX-UI-001-1.png)

## TC-TM-XLSX-API-003 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-raw-_1796387157928_T1 | шт | 1.5 | Вхід | 
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-alt-a-_1796387158973_T1 | шт | 0.25 | Вхід | Заміна сировини
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-alt-b-_1796387159320_T1 | шт | 0.75 | Вхід | Заміна сировини
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-product-_1796387158296_T1 | шт | 2 | Вихід |
```

## TC-TM-XLSX-API-002 — FAILED

```text
Expecting actual:
  []
to contain exactly in any order:
  [["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-raw-_1796387157928_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-alt-a-_1796387158973_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-alt-b-_1796387159320_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-product-_1796387158296_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-raw-_1796387157928_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-alt-a-_1796387158973_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-alt-b-_1796387159320_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5953",
    "tm-xlsx-322ee7c7-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-322ee7c7-product-_1796387158296_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```


**GET списку для батьківської локації**

```text
storageId=15013, child=15014, visibleIds=[5953]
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
  [["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-raw-_1796387211042_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-alt-a-_1796387212438_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-alt-b-_1796387212928_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-product-_1796387211498_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
but could not find the following elements:
  [["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-raw-_1796387211042_T1",
    "шт",
    "1.5",
    "Вхід",
    ""],
    ["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-alt-a-_1796387212438_T1",
    "шт",
    "0.25",
    "Вхід",
    "Заміна сировини"],
    ["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-alt-b-_1796387212928_T1",
    "шт",
    "0.75",
    "Вхід",
    "Заміна сировини"],
    ["5958",
    "tm-xlsx-3703cd31-production",
    "Виготовлення",
    "Активна",
    "tm-xlsx-3703cd31-product-_1796387211498_T1",
    "шт",
    "2",
    "Вихід",
    ""]]
```

- [TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](TC-TM-XLSX-UI-002-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15017&name=tm-xlsx-3703cd31&productTerm=tm-xlsx-3703cd31-product-_1796387211498_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```
- [TC-TM-XLSX-UI-002 - failure](TC-TM-XLSX-UI-002-2.png)

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-API-001 — PASSED


**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-raw-_1796387157928_T1 | шт | 1.5 | Вхід | 
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-alt-a-_1796387158973_T1 | шт | 0.25 | Вхід | Заміна сировини
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-alt-b-_1796387159320_T1 | шт | 0.75 | Вхід | Заміна сировини
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-product-_1796387158296_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-raw-_1796387157928_T1 | шт | 1.5 | Вхід | 
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-alt-a-_1796387158973_T1 | шт | 0.25 | Вхід | Заміна сировини
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-alt-b-_1796387159320_T1 | шт | 0.75 | Вхід | Заміна сировини
5953 | tm-xlsx-322ee7c7-production | Виготовлення | Активна | tm-xlsx-322ee7c7-product-_1796387158296_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5955 | tm-xlsx-322ee7c7-archived | Розбір | Архівна | tm-xlsx-322ee7c7-raw-_1796387157928_T1 | шт | 1.5 | Вхід | 
5955 | tm-xlsx-322ee7c7-archived | Розбір | Архівна | tm-xlsx-322ee7c7-product-_1796387158296_T1 | шт | 2 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
5956 | tm-xlsx-322ee7c7-cutting | Розкрій | Активна | tm-xlsx-322ee7c7-raw-_1796387157928_T1 | шт | 1.5 | Вхід | 
5956 | tm-xlsx-322ee7c7-cutting | Розкрій | Активна | tm-xlsx-322ee7c7-product-_1796387158296_T1 | шт | 2 | Вихід | 
5956 | tm-xlsx-322ee7c7-cutting | Розкрій | Активна | tm-xlsx-322ee7c7-control-_1796387158628_T1 | шт | 3 | Вихід |
```

**XLSX — Тех_карти**

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
```

## TC-TM-XLSX-UI-003 — PASSED

- [TC-TM-XLSX-UI-003 — список для звірки двох експортів](TC-TM-XLSX-UI-003-1.png)

**Запит експорту**

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=15018&name=tm-xlsx-3703cd31&productTerm=tm-xlsx-3703cd31-product-_1796387211498_T1&ingredientTerm=&isActive=true&type=PRODUCTION → 200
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
5960 | tm-xlsx-3703cd31-archived | Розбір | Архівна | tm-xlsx-3703cd31-raw-_1796387211042_T1 | шт | 1.5 | Вхід | 
5960 | tm-xlsx-3703cd31-archived | Розбір | Архівна | tm-xlsx-3703cd31-product-_1796387211498_T1 | шт | 2 | Вихід | 
5959 | tm-xlsx-3703cd31-control | Виготовлення | Активна | tm-xlsx-3703cd31-raw-_1796387211042_T1 | шт | 1.5 | Вхід | 
5959 | tm-xlsx-3703cd31-control | Виготовлення | Активна | tm-xlsx-3703cd31-control-_1796387211968_T1 | шт | 2 | Вихід | 
5961 | tm-xlsx-3703cd31-cutting | Розкрій | Активна | tm-xlsx-3703cd31-raw-_1796387211042_T1 | шт | 1.5 | Вхід | 
5961 | tm-xlsx-3703cd31-cutting | Розкрій | Активна | tm-xlsx-3703cd31-product-_1796387211498_T1 | шт | 2 | Вихід | 
5961 | tm-xlsx-3703cd31-cutting | Розкрій | Активна | tm-xlsx-3703cd31-control-_1796387211968_T1 | шт | 3 | Вихід | 
5962 | tm-xlsx-3703cd31-outside | Виготовлення | Активна | tm-xlsx-3703cd31-raw-_1796387211042_T1 | шт | 1.5 | Вхід | 
5962 | tm-xlsx-3703cd31-outside | Виготовлення | Активна | tm-xlsx-3703cd31-product-_1796387211498_T1 | шт | 2 | Вихід | 
5958 | tm-xlsx-3703cd31-production | Виготовлення | Активна | tm-xlsx-3703cd31-raw-_1796387211042_T1 | шт | 1.5 | Вхід | 
5958 | tm-xlsx-3703cd31-production | Виготовлення | Активна | tm-xlsx-3703cd31-alt-a-_1796387212438_T1 | шт | 0.25 | Вхід | Заміна сировини
5958 | tm-xlsx-3703cd31-production | Виготовлення | Активна | tm-xlsx-3703cd31-alt-b-_1796387212928_T1 | шт | 0.75 | Вхід | Заміна сировини
5958 | tm-xlsx-3703cd31-production | Виготовлення | Активна | tm-xlsx-3703cd31-product-_1796387211498_T1 | шт | 2 | Вихід |
```

## ID тестових даних і підсумок cleanup

```text
tm-xlsx-322ee7c7, errors=[]
tm-xlsx-322ee7c7, locations=[15013, 15014, 15015, 15016], maps=[5953, 5954, 5955, 5956, 5957], resources=[17213, 17214, 17215, 17216, 17217]
tm-xlsx-3703cd31, errors=[]
tm-xlsx-3703cd31, locations=[15017, 15018, 15019, 15020], maps=[5958, 5959, 5960, 5961, 5962], resources=[17218, 17219, 17220, 17221, 17222]
```
