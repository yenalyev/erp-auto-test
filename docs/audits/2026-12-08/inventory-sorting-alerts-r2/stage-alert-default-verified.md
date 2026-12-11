# stage-alert-default-verified

```json
{
  "feature": {
    "id": 103,
    "featureId": "REQ-ALERT",
    "title": "Сповіщення по залишках",
    "description": "Поріг мінімального запасу: підсвітка червоним/жовтим і підняття рядка вгору попри сортування за назвою.",
    "documentation": "# REQ-ALERT — Сповіщення по залишках\n\nМінімальний розмір запасу на локації. Коли залишок досягає порогу або падає нижче, запис на **Залишках** підсвічується (червоний / жовтий) і **підноситься вгору**, ігноруючи дефолтне сортування за назвою ресурсу.\n\n## Налаштування порогу\n\n- UI: `/inventory` → «Налаштувати сповіщення» → `/alerts/{storageId}`.\n- API: `POST /api/v1/alerts`, `PUT /api/v1/alerts/{id}`, `GET` за складом.\n- `resourceAlerts[].value` = мінімальний розмір запасу (`alertLimit` у відповіді залишків).\n\n## Розрахунок weight (`StorageItemService`)\n\n|Умова|вага (`weight`)|UI-бейдж|Колір|\n|---|---|---|---|\n|`amount <= 0`|100|`відсутній`|червоний (`destructive`)|\n|`0 < amount <= alertLimit`|60|`менше норми`|жовтий (`warning`)|\n|`amount > alertLimit`|40|`достатньо`|зелений (`green`)|\n|немає сповіщення для ресурсу|0|—|—|\n\nНа UI біля локації також показ `(мін. {alertLimit} {unit})`.\n\n## Сортування (пін-то-топ)\n\n- `GET /api/v1/storages/{id}/inventory` за замовчуванням: `weight DESC`, потім назва ресурсу. Тривожні рядки (100 → 60 → 40 → 0) йдуть вище звичайного алфавітного порядку.\n- Сторінка «Залишки» (`/inventory`) тягне hierarchy `GET /storages/inventory?parentStorageId=` (у UI часто є `sort=name,asc`). **Очікування продукту:** вага залишається першим ключем, назва — другим. Червоні/жовті рядки мають бути вгорі навіть якщо їхні назви алфавітно пізніші.\n\n## Не плутати з chatbot\n\nШаблони `stock_red` / `stock_yellow` (WhatsApp, журнал) — це **REQ-NOTIF**. Ця фіча — лише підсвітка й порядок рядків на Залишках.\n",
    "module": "ALERT",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-WMS",
    "acceptanceCriteria": [
      {
        "id": 408,
        "acId": "AC-01",
        "text": "Admin створює/оновлює/читає сповіщення про поріг залишку на локації (CRUD); snapshot restore після тесту. Підсвітка й сортування — AC-02…AC-04.",
        "featureDbId": 103,
        "featureId": "REQ-ALERT",
        "featureTitle": "Сповіщення по залишках",
        "testIds": [
          "TC-ALERT-001"
        ]
      },
      {
        "id": 451,
        "acId": "AC-02",
        "text": "Після збереження порогу на ресурс GET залишків повертає weight=100 (залишок≤0), 60 (0<amount≤поріг), 40 (amount>поріг) і alertLimit; без сповіщення weight=0.",
        "featureDbId": 103,
        "featureId": "REQ-ALERT",
        "featureTitle": "Сповіщення по залишках",
        "testIds": [
          "TC-ALERT-002"
        ]
      },
      {
        "id": 452,
        "acId": "AC-03",
        "text": "У дефолтному порядку сторінки «Залишки» ресурси «відсутній» і «менше норми» мають пріоритет; усередині груп назви йдуть A–Z. При кастомному сортуванні за «Ресурс» або «Всього» пріоритету алертів немає (REQ-WMS-007/AC-14–16; уточнення користувача 2026-12-08). Legacy API без явного sort зберігає окрему перевірку пріоритету алертів TC-ALERT-003.",
        "featureDbId": 103,
        "featureId": "REQ-ALERT",
        "featureTitle": "Сповіщення по залишках",
        "testIds": [
          "TC-ALERT-003",
          "TC-UI-ALERT-002"
        ]
      },
      {
        "id": 453,
        "acId": "AC-04",
        "text": "На /inventory у колонці «Локація»: бейдж «відсутній» (червоний / destructive), «менше норми» (жовтий / warning), «достатньо» (зелений) і підпис «(мін. N од.)». Порядок рядків — AC-03 / TC-UI-ALERT-002.",
        "featureDbId": 103,
        "featureId": "REQ-ALERT",
        "featureTitle": "Сповіщення по залишках",
        "testIds": [
          "TC-UI-ALERT-001"
        ]
      },
      {
        "id": 458,
        "acId": "AC-05",
        "text": "Для кожного типу локації з інвентарем (STORAGE, UNIT, PRODUCTION, CREW, FLY_POINT): GET alerts і /alerts/{id} показують збережені пороги; на /inventory рядки з налаштованим алертом ідуть вище рядків без алерту (попри сортування за назвою), з бейджем порогу і «(мін. N)». UNIT не має окремого винятку.",
        "featureDbId": 103,
        "featureId": "REQ-ALERT",
        "featureTitle": "Сповіщення по залишках",
        "testIds": [
          "TC-ALERT-004",
          "TC-UI-ALERT-003"
        ]
      }
    ]
  },
  "case": {
    "id": 1178,
    "testId": "TC-UI-ALERT-002",
    "title": "Дефолт Залишків: тривожні рядки вище за звичайні",
    "description": "AlertStockHighlightUiTest#alertedRowsPinnedAboveNameSort; дефолтний перегляд після пошуку без кліків заголовків. Кастомне сортування без пріоритету алертів перевіряють TC-INV-SORT-UI-002/004.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": null,
    "testData": null,
    "expectedResult": "За відсутності кастомного сортування red і yellow вище green і plain; це правило не застосовується після кліку заголовка сортування.",
    "tags": null,
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-UI-ALERT-002"
    ],
    "parameterized": false,
    "executionStatus": "NOT_RUN",
    "executionStatusSource": "AUTO",
    "executionStatusAt": null,
    "executionStatusComment": null,
    "acceptanceCriterionId": 452,
    "acId": "AC-03",
    "featureDbId": 103,
    "featureId": "REQ-ALERT",
    "featureTitle": "Сповіщення по залишках",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Відкрити /inventory на ізольованому складі, пошук за унікальним префіксом",
        "expectedText": "4 рядки видимі"
      },
      {
        "stepOrder": 2,
        "actionText": "Порівняти порядок рядків з алфавітним (aaa-ok перший за назвою)",
        "expectedText": "red і yellow вище green і plain"
      }
    ],
    "createdAt": "2026-09-05T12:22:45.709039",
    "updatedAt": "2026-12-08T14:50:57.706456"
  },
  "readbackVerified": true
}
```
