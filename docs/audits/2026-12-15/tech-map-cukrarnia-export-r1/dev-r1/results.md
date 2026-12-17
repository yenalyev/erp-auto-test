# tech-map-cukrarnia-export-dev-20261215-r1: фактичні результати

ERP dev; час Europe/Kyiv.

Результати: {'PASS': 8}. Configuration failures: 0.

[TestNG XML](surefire-reports/testng-results.xml) · [Maven log](maven.log)

## TC-TM-XLSX-API-001 — PASS

Час: 2026-12-15T13:08:23; тривалість: 9454 мс.

## TC-TM-XLSX-API-002 — PASS

Час: 2026-12-15T13:08:33; тривалість: 780 мс.

## TC-TM-XLSX-API-003 — PASS

Час: 2026-12-15T13:08:34; тривалість: 11641 мс.

## TC-TM-XLSX-API-004 — PASS

Час: 2026-12-15T13:08:45; тривалість: 14210 мс.

## TC-TM-XLSX-UI-003 — PASS

Час: 2026-12-15T13:09:26; тривалість: 19486 мс.

## TC-TM-XLSX-UI-002 — PASS

Час: 2026-12-15T13:09:46; тривалість: 7144 мс.

## TC-TM-XLSX-UI-001 — PASS

Час: 2026-12-15T13:09:53; тривалість: 12510 мс.

## TC-TM-XLSX-UI-004 — PASS

Час: 2026-12-15T13:10:06; тривалість: 19557 мс.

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
tm-xlsx-d300a8ed, locations=[16670, 16671, 16672, 16673, 16674], maps=[6158, 6159, 6160, 6161, 6162], resources=[18099, 18100, 18101, 18102, 18103]
```

### Підсумок cleanup

```text
tm-xlsx-d300a8ed, errors=[]
```

## Докази: [TC-TM-XLSX-UI-002] parentLocationDownloadsVisibleChildTechMap

![TC-TM-XLSX-UI-002 — карта дочірньої локації у списку](allure-results/ac4b2697-d53c-4f56-887e-2fa80cc7cec2-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16670&name=tm-xlsx-d300a8ed&productTerm=tm-xlsx-d300a8ed-product-_1797332958627_T3&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-002 - final state](allure-results/d1ad7a07-bcc2-438b-a6f2-b07c5ac5b4b3-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/eb27653e-f6fd-4c0b-9cab-f34a46172f47-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-alt-a-_1797332959350_T3 | шт | 0.25 | Вхід | Заміна сировини
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-alt-b-_1797332959794_T3 | шт | 0.75 | Вхід | Заміна сировини
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-003] dataExportUsesSameWorkbookContract

![TC-TM-XLSX-UI-003 — список для звірки двох експортів](allure-results/aef11b77-47c2-4f52-bd60-b24de81c4123-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16672&name=tm-xlsx-d300a8ed&productTerm=tm-xlsx-d300a8ed-product-_1797332958627_T3&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-003 — Технологічні карти в Експорті даних](allure-results/98a24c9b-54cb-4270-bbb8-4e83045e4091-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/export-technological-map → 200
```

![TC-TM-XLSX-UI-003 - final state](allure-results/07f58a0b-2cbb-43a9-8849-fc0997a483a6-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/b6fc9b20-1bb3-43cd-a478-e9caac2cdc79-attachment.xlsx)

[Оригінальний XLSX — Тех_карти](allure-results/cb125c91-38e1-4021-9541-2bae36159574-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6160 | tm-xlsx-d300a8ed-archived | Розбір | Архівна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6160 | tm-xlsx-d300a8ed-archived | Розбір | Архівна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 2 | Вихід | 
6159 | tm-xlsx-d300a8ed-control | Виготовлення | Активна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6159 | tm-xlsx-d300a8ed-control | Виготовлення | Активна | tm-xlsx-d300a8ed-control-_1797332958966_T3 | шт | 2 | Вихід | 
6161 | tm-xlsx-d300a8ed-cutting | Розкрій | Активна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6161 | tm-xlsx-d300a8ed-cutting | Розкрій | Активна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 2 | Вихід | 
6161 | tm-xlsx-d300a8ed-cutting | Розкрій | Активна | tm-xlsx-d300a8ed-control-_1797332958966_T3 | шт | 3 | Вихід | 
6162 | tm-xlsx-d300a8ed-outside | Виготовлення | Активна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6162 | tm-xlsx-d300a8ed-outside | Виготовлення | Активна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 2 | Вихід | 
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-alt-a-_1797332959350_T3 | шт | 0.25 | Вхід | Заміна сировини
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-alt-b-_1797332959794_T3 | шт | 0.75 | Вхід | Заміна сировини
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-004] archivedGroupDownloadsOnlyLatestVersionAfterUiEdit

![TC-TM-XLSX-UI-004 — вихід 4 перед збереженням нової версії](allure-results/aac0a83d-8c37-4839-8c3a-3f4d79e82fe6-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16672&name=tm-xlsx-d300a8ed-ui-history&productTerm=&ingredientTerm=&isActive=true&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — архів порожній поки актуальна версія активна](allure-results/f33dafb1-cbab-4441-8f89-386bae2886ff-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16672&name=tm-xlsx-d300a8ed-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 — один архівний рядок групи перед Excel](allure-results/8a6ef562-63da-4b82-b4a3-bdad44178f61-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16672&name=tm-xlsx-d300a8ed-ui-history&productTerm=&ingredientTerm=&isActive=false&type=PRODUCTION → 200
```

![TC-TM-XLSX-UI-004 - final state](allure-results/0cf329ab-c793-4341-8f27-9ef5424a0ea6-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/8e9aa8db-2f67-4579-974c-7b0cfcfd40e9-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6164 | tm-xlsx-d300a8ed-ui-history | Виготовлення | Активна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6164 | tm-xlsx-d300a8ed-ui-history | Виготовлення | Активна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/e8f2941b-39f0-4d2e-95dc-b8373c176b4d-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/ebc5348a-8dff-440a-8b77-bb28981d081d-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6164 | tm-xlsx-d300a8ed-ui-history | Виготовлення | Архівна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6164 | tm-xlsx-d300a8ed-ui-history | Виготовлення | Архівна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 4 | Вихід | 
```

## Докази: [TC-TM-XLSX-UI-001] techMapsButtonDownloadsFilteredWorkbook

![TC-TM-XLSX-UI-001 — фільтри списку й кнопка Excel](allure-results/39d7b2c5-25db-4e97-914e-d70ef2005033-attachment.png)

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16672&name=tm-xlsx-d300a8ed&productTerm=tm-xlsx-d300a8ed-product-_1797332958627_T3&ingredientTerm=tm-xlsx-d300a8ed-raw-_1797332957982_T3&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-d300a8ed&categoryIds=285 → 200
```

![TC-TM-XLSX-UI-001 — фільтр без збігів перед експортом](allure-results/e86c6b8b-c1b9-48ff-a92a-155c6cf57eab-attachment.png)

![TC-TM-XLSX-UI-001 - final state](allure-results/37927a3d-462c-4f36-9c78-965dcfcbd3a9-attachment.png)

[Оригінальний XLSX — Тех_карти](allure-results/67eaa4b3-84cd-4454-9638-b106a55ef640-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-raw-_1797332957982_T3 | шт | 1.5 | Вхід | 
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-alt-a-_1797332959350_T3 | шт | 0.25 | Вхід | Заміна сировини
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-alt-b-_1797332959794_T3 | шт | 0.75 | Вхід | Заміна сировини
6158 | tm-xlsx-d300a8ed-production | Виготовлення | Активна | tm-xlsx-d300a8ed-product-_1797332958627_T3 | шт | 2 | Вихід | 
```

### Запит експорту

```text
GET /server/api/v1/export-analytics/technological-maps?storageIds=16672&name=tm-xlsx-d300a8ed-no-match&productTerm=tm-xlsx-d300a8ed-product-_1797332958627_T3&ingredientTerm=tm-xlsx-d300a8ed-raw-_1797332957982_T3&isActive=true&type=PRODUCTION&tags=%23tm-xlsx-d300a8ed&categoryIds=285 → 200
```

[Оригінальний XLSX — Тех_карти](allure-results/f6b292fe-ad62-4765-9e9e-86b3103e3095-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: [TC-TM-XLSX-API-003] scopedReaderCanExportOwnLocationOnly

[Оригінальний XLSX — Тех_карти](allure-results/bbbb1518-e9ce-4f0d-8211-f8669876c4d6-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-a-_1797332895468_T3 | шт | 0.25 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-b-_1797332895850_T3 | шт | 0.75 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-001] exportsExactRowsForFiltersAndEmptyResult

[Оригінальний XLSX — Тех_карти](allure-results/17d580f2-3463-4963-b10b-9902f8eabcda-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-a-_1797332895468_T3 | шт | 0.25 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-b-_1797332895850_T3 | шт | 0.75 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/17e17a6e-87c4-4fe1-ade3-55298d58f130-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-a-_1797332895468_T3 | шт | 0.25 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-b-_1797332895850_T3 | шт | 0.75 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/7adfd4d9-cc09-4054-b619-0e4023a3dec8-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/fa088a12-8e00-4477-8a37-2fdb4988534b-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/c45c473e-0328-4c22-bd94-faa3f422b892-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/4744fb9c-6d23-4272-9c60-5c9c0783a04e-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

[Оригінальний XLSX — Тех_карти](allure-results/2faab650-dea6-447d-9f8d-24f32bc53fd2-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6153 | tm-xlsx-98f2d8b8-archived | Розбір | Архівна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6153 | tm-xlsx-98f2d8b8-archived | Розбір | Архівна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 2 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/eb427788-cd2b-4d73-9353-828791bc2e3b-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6154 | tm-xlsx-98f2d8b8-cutting | Розкрій | Активна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6154 | tm-xlsx-98f2d8b8-cutting | Розкрій | Активна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 2 | Вихід | 
6154 | tm-xlsx-98f2d8b8-cutting | Розкрій | Активна | tm-xlsx-98f2d8b8-control-_1797332895098_T3 | шт | 3 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/7e979c75-6fd7-4ad8-94ef-a21ac2348ab5-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

## Докази: com.erp.tests.functional.tech_map.TechMapExcelExportApiTest

### Власні тестові дані

```text
tm-xlsx-98f2d8b8, locations=[16665, 16666, 16667, 16668, 16669], maps=[6151, 6152, 6153, 6154, 6155], resources=[18094, 18095, 18096, 18097, 18098]
```

### Підсумок cleanup

```text
tm-xlsx-98f2d8b8, errors=[]
```

## Докази: [TC-TM-XLSX-API-002] parentLocationExportsSameMatchesAsList

### GET списку для батьківської локації

```text
storageId=16665, child=16667, visibleIds=[6151]
```

[Оригінальний XLSX — Тех_карти](allure-results/36af4200-c887-4396-a109-749badd5ce03-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-a-_1797332895468_T3 | шт | 0.25 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-alt-b-_1797332895850_T3 | шт | 0.75 | Вхід | Заміна сировини
6151 | tm-xlsx-98f2d8b8-production | Виготовлення | Активна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 2 | Вихід | 
```

## Докази: [TC-TM-XLSX-API-004] exportsOnlyLatestVersionOfArchivedGroup

[Оригінальний XLSX — Тех_карти](allure-results/571b9ae3-39ab-4675-ad94-6060376b4e1f-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6157 | tm-xlsx-98f2d8b8-history | Виготовлення | Активна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6157 | tm-xlsx-98f2d8b8-history | Виготовлення | Активна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/bad1c942-2069-44c3-807a-19b024e5322e-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```

### GET архівних карт

```text
groupId=c4529bd5-49c3-4d15-a9c6-b043be23acf2, oldId=6156, latestId=6157, visibleIds=[6157]
```

[Оригінальний XLSX — Тех_карти](allure-results/b62a576c-a8c3-4aa4-a046-737dc9d0b8fb-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив
6157 | tm-xlsx-98f2d8b8-history | Виготовлення | Архівна | tm-xlsx-98f2d8b8-raw-_1797332893693_T3 | шт | 1.5 | Вхід | 
6157 | tm-xlsx-98f2d8b8-history | Виготовлення | Архівна | tm-xlsx-98f2d8b8-product-_1797332894711_T3 | шт | 4 | Вихід | 
```

[Оригінальний XLSX — Тех_карти](allure-results/7fa068b1-16f6-4913-a424-594f00ca2814-attachment.xlsx)

### XLSX — Тех_карти

```text
ID | Назва | Тип | Статус | Ресурс | Од. виміру | Кількість | Вхід/Вихід | Група альтернатив

```
