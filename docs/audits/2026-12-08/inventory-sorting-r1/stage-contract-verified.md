# stage-contract-verified

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 62,
    "featureId": "REQ-WMS-007",
    "title": "Залишки",
    "description": "",
    "documentation": "@Owner @Admin можуть експортувати залишки по локації в ексель\n\n## Сортування Ресурс і Всього — 2026-12-08\n\nAC-14: На сторінці «Залишки» колонки «Ресурс» і «Всього» підтримують сортування в обох напрямках. Назви сортуються як текст, значення «Всього» — як числа; сортування не змінює залишки й працює разом із пошуком.\nAC-15: При відкритті сторінки «Залишки» за замовчуванням ресурси відсортовані за колонкою «Ресурс» A–Z. Попередження про низький залишок не порушують алфавітний порядок.\nAC-16: Перший клік на колонку «Всього» після відкриття сторінки «Залишки» сортує за спаданням (DESC), від більшого числового значення до меншого.",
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
      },
      {
        "id": 718,
        "acId": "AC-14",
        "text": "На сторінці «Залишки» колонки «Ресурс» і «Всього» підтримують сортування в обох напрямках. Назви сортуються як текст, значення «Всього» — як числа; сортування не змінює залишки й працює разом із пошуком.",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-INV-SORT-UI-002",
          "TC-INV-SORT-UI-004"
        ]
      },
      {
        "id": 719,
        "acId": "AC-15",
        "text": "При відкритті сторінки «Залишки» за замовчуванням ресурси відсортовані за колонкою «Ресурс» A–Z. Попередження про низький залишок не порушують алфавітний порядок.",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-INV-SORT-UI-001"
        ]
      },
      {
        "id": 720,
        "acId": "AC-16",
        "text": "Перший клік на колонку «Всього» після відкриття сторінки «Залишки» сортує за спаданням (DESC), від більшого числового значення до меншого.",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-INV-SORT-UI-003"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1669,
      "testId": "TC-INV-SORT-UI-001",
      "title": "Початковий порядок Ресурс A–Z, включно з попередженням",
      "description": "InventorySortingUiTest#defaultResourceAscending; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і три ресурси через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5, M=100, Z=10; Z alert limit=20; контрольна локація Z=99; унікальний маркер.",
      "expectedResult": "Рядки A/M/Z, попри попередження Z; кількості 2.5/100/10.",
      "tags": "inventory,sorting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INV-SORT-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 719,
      "acId": "AC-15",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити власну target локацію без кліків сортування.",
          "expectedText": "Рядки A/M/Z, попри попередження Z; кількості 2.5/100/10."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:44:08.83462",
      "updatedAt": "2026-12-08T12:44:08.860192"
    },
    {
      "id": 1670,
      "testId": "TC-INV-SORT-UI-002",
      "title": "Ресурс: обидва напрямки сортування",
      "description": "InventorySortingUiTest#resourceBothDirections; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і три ресурси через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5, M=100, Z=10; Z alert limit=20; контрольна локація Z=99; унікальний маркер.",
      "expectedResult": "Точний порядок A/M/Z та Z/M/A; target і control незмінні.",
      "tags": "inventory,sorting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INV-SORT-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 718,
      "acId": "AC-14",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Кліками заголовка обрати name,asc та name,desc.",
          "expectedText": "Точний порядок A/M/Z та Z/M/A; target і control незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:44:15.088024",
      "updatedAt": "2026-12-08T12:44:15.114986"
    },
    {
      "id": 1671,
      "testId": "TC-INV-SORT-UI-003",
      "title": "Всього: перший клік задає DESC",
      "description": "InventorySortingUiTest#firstTotalClickDescending; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і три ресурси через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5, M=100, Z=10; Z alert limit=20; контрольна локація Z=99; унікальний маркер.",
      "expectedResult": "Запит total,desc; рядки M/Z/A з кількостями 100/10/2.5.",
      "tags": "inventory,sorting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INV-SORT-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 720,
      "acId": "AC-16",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Після свіжого відкриття натиснути Всього рівно один раз.",
          "expectedText": "Запит total,desc; рядки M/Z/A з кількостями 100/10/2.5."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:44:21.299172",
      "updatedAt": "2026-12-08T12:44:21.317417"
    },
    {
      "id": 1672,
      "testId": "TC-INV-SORT-UI-004",
      "title": "Всього: числове ASC/DESC і пошук",
      "description": "InventorySortingUiTest#totalBothDirectionsAndSearch; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і три ресурси через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5, M=100, Z=10; Z alert limit=20; контрольна локація Z=99; унікальний маркер.",
      "expectedResult": "ASC 2.5/10/100; DESC 100/10/2.5; пошук дає M=100, очищення зберігає DESC; control Z=99.",
      "tags": "inventory,sorting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INV-SORT-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 718,
      "acId": "AC-14",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Обрати total,asc, потім total,desc; знайти M; очистити пошук.",
          "expectedText": "ASC 2.5/10/100; DESC 100/10/2.5; пошук дає M=100, очищення зберігає DESC; control Z=99."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:44:27.5108",
      "updatedAt": "2026-12-08T12:44:27.52594"
    }
  ],
  "readbackVerified": true
}
```
