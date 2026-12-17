# Initial TCM snapshot

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 163,
    "featureId": "REQ-NSP-STOCK-OPTIONS",
    "title": "Несерійне виробництво: лише ненульові залишки сировини",
    "description": "Погоджена вимога користувача 17.12.2026: список ресурсів на формі створення містить лише ненульові залишки.",
    "documentation": "# REQ-NSP-STOCK-OPTIONS — сировина з ненульовими залишками\n\nПогоджено користувачем 17.12.2026: на формі створення несерійного виробництва\nсписок ресурсів має містити лише записи з ненульовими залишками.\nБатьківська вимога: REQ-NON-SER-MAN. ERP: dev.\n\n## Критерії приймання\n\n- AC-01: у списку сировини створення доступні ресурси з додатним залишком\n  поточної локації, зокрема дробовим 0.25. Нульовий складський рядок\n  відсутній у повному списку та пошуку. Для валідних невід'ємних запасів\n  ненульовий залишок означає >0; негативний запас не створюємо штучно.\n- AC-02: залишок іншої локації не робить ресурс доступним у поточній;\n  ресурс лише каталогу відсутній. Порожня локація має порожній список.\n  Перегляд/пошук не змінюють запаси.\n- AC-03: після зміни залишку 0 → 0.5 → 0 повторне відкриття створення\n  відповідно додає та прибирає ресурс. Інші ресурси й контрольна локація незмінні.\n- AC-04 (суміжна регресія чинної вимоги): редагування зберігає раніше\n  використану сировину при нульовому поточному залишку; доступно = поточний\n  залишок + використано на цей виріб. Правка лише опису не списує запаси повторно.\n\n## Автоматизація\n\n| AC | TC | Метод |\n|---|---|---|\n| 01,02 | TC-NSP-STOCK-API-001 | NonSeriesStockOptionsApiTest#formSourceKeepsExactLocalQuantitiesAndIsolation |\n| 01,02 | TC-NSP-STOCK-UI-001 | NonSeriesStockOptionsUiTest#listsOnlyNonZeroLocalStockIncludingFractions |\n| 03 | TC-NSP-STOCK-UI-002 | NonSeriesStockOptionsUiTest#reopeningReflectsStockTransitions |\n| 02 | TC-NSP-STOCK-UI-003 | NonSeriesStockOptionsUiTest#switchingLocationsDoesNotLeakOptionsIntoEmptyLocation |\n| 04 | TC-NSP-STOCK-UI-004 | NonSeriesStockOptionsUiTest#editKeepsPreviouslyConsumedMaterialAtZeroStock |\n\nПідтримуваний suite: `non-series-stock-options`; класи також у\n`non-series-production`, `ui` (UI-клас), `regression`.\nADMIN; власні root/main/control/empty локації, 5 власних ресурсів.\nСпільні unit/category тільки читаються. Інвентаризація створює контрольні\nзапаси; усі змінені ID належать цьому прогону. Cleanup: видалення власного\nвиробництва, обнулення/видалення власних складських рядків, архівація\nресурсів і локацій з повторним GET active=false.\n\nФільтр виконує лише читання, не змінює резерви чи баланс, не генерує номерів.\nПерегони списання та server-side overdraw не змінюються цією фічею;\nокремий конкурентний сценарій тут не потрібен. Актуальність після мутації\nперевіряється повторним відкриттям; live-оновлення вже відкритого dropdown\nі повна RBAC-матриця не є новими вимогами цього запиту.\n\nBackend-контракт `InventoryController#getStorageItems` фільтрує amount>0;\nfrontend читає `/storages/{id}/storage-item`. Тести перевіряють фактичний UI,\nа не вважають наявність коду доказом розгортання.\n",
    "module": "NSP",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-NON-SER-MAN",
    "acceptanceCriteria": [
      {
        "id": 814,
        "acId": "AC-01",
        "text": "На створенні доступні лише додатні залишки поточної локації, включно з 0.25. Нульовий складський рядок відсутній у повному списку й пошуку.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-API-001",
          "TC-NSP-STOCK-UI-001"
        ]
      },
      {
        "id": 815,
        "acId": "AC-02",
        "text": "Інші локації й ресурс лише каталогу не підмішуються; порожня локація має порожній список. Перегляд не змінює залишки.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-UI-003"
        ]
      },
      {
        "id": 816,
        "acId": "AC-03",
        "text": "Після переходів 0 → 0.5 → 0 повторне відкриття відповідно додає та прибирає ресурс; сусідні ресурси й контрольна локація незмінні.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-UI-002"
        ]
      },
      {
        "id": 817,
        "acId": "AC-04",
        "text": "Суміжна регресія: редагування зберігає раніше витрачену сировину при поточному залишку 0; доступно=поточний залишок+витрачено. Правка опису не змінює запасів.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-UI-004"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1884,
      "testId": "TC-NSP-STOCK-API-001",
      "title": "Точні залишки та ізоляція джерела форми",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-NSP-STOCK-OPTIONS"
    },
    {
      "id": 1885,
      "testId": "TC-NSP-STOCK-UI-001",
      "title": "Створення: додатні, дробові та нульові залишки у списку й пошуку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-NSP-STOCK-OPTIONS"
    },
    {
      "id": 1886,
      "testId": "TC-NSP-STOCK-UI-002",
      "title": "Повторне відкриття після переходів 0 → 0.5 → 0",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-NSP-STOCK-OPTIONS"
    },
    {
      "id": 1887,
      "testId": "TC-NSP-STOCK-UI-003",
      "title": "Зміна workspace та порожня локація",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-NSP-STOCK-OPTIONS"
    },
    {
      "id": 1888,
      "testId": "TC-NSP-STOCK-UI-004",
      "title": "Редагування після повної витрати сировини",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-04",
      "featureId": "REQ-NSP-STOCK-OPTIONS"
    }
  ]
}
```
