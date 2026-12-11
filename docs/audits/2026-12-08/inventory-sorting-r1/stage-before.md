# stage-before

```json
{
  "feature": {
    "id": 62,
    "featureId": "REQ-WMS-007",
    "title": "Залишки",
    "description": "",
    "documentation": "@Owner @Admin можуть експортувати залишки по локації в ексель",
    "module": "WMS",
    "priority": "MEDIUM",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-WMS",
    "acceptanceCriteria": [
      {
        "id": 142,
        "acId": "AC-01",
        "text": " @Owner  @Admin  @Audit мають доступ до сторінки \"Залишки\"",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-001",
          "TC-WMS-007-009",
          "TC-WMS-007-019"
        ]
      },
      {
        "id": 143,
        "acId": "AC-02",
        "text": "Фільтри на сторінці Залишки: Назва ресурсу, Категорія. Логіка роботи - перетин (логічне і)",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-003"
        ]
      },
      {
        "id": 168,
        "acId": "AC-03",
        "text": "@Owner @Admin можуть переглядати залишки на обраній локації (GET /storages/{id}/inventory, таблиця на /unit-management).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-002"
        ]
      },
      {
        "id": 169,
        "acId": "AC-04",
        "text": "Залишки можна фільтрувати за назвою ресурсу та категорією.",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": []
      },
      {
        "id": 170,
        "acId": "AC-05",
        "text": " @Admin  У режимі «Всі локації» відображається агрегований перегляд залишків по кількох складах (GET /storages/inventory?locations=…).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-004"
        ]
      },
      {
        "id": 171,
        "acId": "AC-06",
        "text": "Для ресурсу з amount > 0 можна відкрити деталізацію партій (діалог партій на «Залишках»).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-005"
        ]
      },
      {
        "id": 172,
        "acId": "AC-07",
        "text": " @Owner @Admin можуть експортувати залишки локації в Excel (GET /export-analytics/export-remainder).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-006",
          "TC-WMS-007-008",
          "TC-WMS-007-016",
          "TC-WMS-007-017"
        ]
      },
      {
        "id": 173,
        "acId": "AC-08",
        "text": "Операції інвентаризації фіксуються в історії операцій (operation source = INVENTORY).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-007"
        ]
      },
      {
        "id": 372,
        "acId": "AC-09",
        "text": "Режим «По всій ієрархії» (або EXTERNAL) показує залишки parent + descendants через GET /api/v1/storages/inventory?parentStorageId= з breakdown по локаціях subtree (locations[]). Без чекбокса — лише обраний node (GET /storages/{id}/inventory).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-010",
          "TC-WMS-007-011",
          "TC-WMS-007-012",
          "TC-WMS-007-013"
        ]
      },
      {
        "id": 373,
        "acId": "AC-10",
        "text": "GET /storages/{id}/inventory/status повертає supported (замість hasCrews). При supported=false UI блокує «Провести інвентаризацію» / «Налаштувати сповіщення» (EXTERNAL або CREW під FLY_POINT).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-014",
          "TC-WMS-007-015"
        ]
      },
      {
        "id": 409,
        "acId": "AC-11",
        "text": "На сторінці «Залишки» (/inventory) інфочіпи тегів ресурсів: вибір двох і більше чіпів показує ресурси за логікою OR (union: є хоча б один обраний тег). Не плутати з AC-02 (перетин AND назва ∩ категорія).",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-018"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 245,
      "testId": "TC-WMS-007-001",
      "title": "Доступ до сторінки «Залишки»",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 246,
      "testId": "TC-WMS-007-002",
      "title": "Перегляд залишків на обраній локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 247,
      "testId": "TC-WMS-007-003",
      "title": "Фільтр за назвою ресурсу та категорією (логічне AND)",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 248,
      "testId": "TC-WMS-007-004",
      "title": "Режим «Всі локації» — агрегований перегляд",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 249,
      "testId": "TC-WMS-007-005",
      "title": "Деталізація партій ресурсу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 250,
      "testId": "TC-WMS-007-006",
      "title": "Експорт залишків локації в Excel",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 251,
      "testId": "TC-WMS-007-007",
      "title": "Інвентаризація відображається в історії операцій",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-08",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 354,
      "testId": "TC-WMS-007-008",
      "title": "UI — «Експорт даних» лише для Admin",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 745,
      "testId": "TC-WMS-007-009",
      "title": "Owner 1 на сторінці «Залишки» (/inventory) для конкретної локації натискає «Скопіювати»",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 900,
      "testId": "TC-WMS-007-010",
      "title": "API — hierarchy inventory: parent + child у locations[]",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-09",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 899,
      "testId": "TC-WMS-007-011",
      "title": "API — single-GET parent ≠ hierarchy (child-only stock)",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-09",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 901,
      "testId": "TC-WMS-007-012",
      "title": "API — hierarchy filters + RBAC на parent",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 902,
      "testId": "TC-WMS-007-013",
      "title": "UI — чекбокс «По всій ієрархії» вмикає multi-table",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-09",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 905,
      "testId": "TC-WMS-007-014",
      "title": "API — EXTERNAL inventory status supported=false",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 904,
      "testId": "TC-WMS-007-015",
      "title": "UI — EXTERNAL: forced hierarchy і blocked conduct",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-10",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1013,
      "testId": "TC-WMS-007-016",
      "title": "Експорт залишків parent не включає subtree",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 907,
      "testId": "TC-WMS-007-017",
      "title": "UI — експорт Excel з/без «По всій ієрархії»",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-07",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1046,
      "testId": "TC-WMS-007-018",
      "title": "Інфочіпи тегів на «Залишках»: вибір двох чіпів — логіка OR",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-11",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1099,
      "testId": "TC-WMS-007-019",
      "title": "Multi-location owner — «Всі локації» — експорт залишків в Excel",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-WMS-007"
    }
  ]
}
```
