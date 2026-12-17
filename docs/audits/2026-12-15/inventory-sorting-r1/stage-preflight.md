# stage-preflight

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 62,
    "featureId": "REQ-WMS-007",
    "title": "Залишки",
    "description": "",
    "documentation": "@Owner @Admin можуть експортувати залишки по локації в ексель\n\n## Сортування Ресурс і Всього — 2026-12-08\n\nAC-14: При кастомному сортуванні на сторінці «Залишки» колонки «Ресурс» і «Всього» сортують увесь список в обох напрямках без пріоритету алертів. Назви сортуються як текст, «Всього» — як число; сортування працює разом із пошуком і не змінює залишки.\nAC-15: За замовчуванням на сторінці «Залишки» алерти мають пріоритет: спочатку «0 / відсутній», потім «менше норми», потім звичайні ресурси; усередині кожної групи діє «Ресурс» A–Z. Пріоритет алертів застосовується лише до дефолтного сортування.\nAC-16: Перший клік «Всього» після відкриття сторінки задає кастомне сортування DESC для всього списку, від більшого числового значення до меншого, без пріоритету алертів.\n## Локація без дочірніх структур — AC-13\n\n# REQ-WMS-007 — запаси локації без дочірніх структур\n\nДжерело: запит користувача 2026-10-29 «Якщо у локації немає дочірніх структур — не дублювати залишки» та скріншот таблиці `/inventory`.\n\n## Контракт\n\n- **AC-13:** Для вибраної локації без активних дочірніх структур залишок ресурсу відображається один раз: колонка локації, що повторює «Всього», прихована. Правило діє для додатних і нульових залишків та після пошуку. Деталізація партій залишається доступною для додатного залишку. Для батьківської локації зберігається розподіл за локаціями, навіть якщо дитина ще не має запасів; після архівації останньої дитини застосовується відображення без дублювання.\n\nЦе доповнення до REQ-WMS-007. Наявний AC-09 у TCM згадує старий перемикач ієрархії; поточна реалізація завжди використовує hierarchy GET. Суперечність не змінює погодженого AC-13 і не виправляється переписуванням AC-09.\n\n## Перевірки\n\nУсі кейси: `InventoryLeafStockUiTest`, suite `inventory-leaf-stock`; ADMIN, усі локації створені динамічно. API використовується лише для підготовки, контролю запасів і cleanup. UI дії виконуються справжнім браузером без mock відповідей.\n\n### TC-INV-LEAF-UI-001 — Додатний залишок leaf та партії [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#leafShowsOneQuantityAndBatches`.\n\n1. Створити leaf із запасом 7.25 і контрольну локацію із запасом 99 того самого унікального ресурсу.\n2. Відкрити `/inventory` для leaf, перевірити 7.25, відкрити партії та закрити діалог.\n3. Перевірити відсутність дубльованої колонки локації та незмінність запасів обох локацій.\n\nОчікування: один показник 7.25, лише власна партія, запаси не змінені.\n\n### TC-INV-LEAF-UI-002 — Нульовий залишок leaf після пошуку [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#zeroLeafDoesNotDuplicateQuantity`.\n\n1. Створити ізольовані дані, зберегти нульовий залишок цільового ресурсу інвентаризацією.\n2. Повторно відкрити таблицю, увімкнути показ нульових залишків, знайти унікальну назву ресурсу.\n3. Перевірити нуль, відсутність дубльованої колонки та запас контрольної локації 99.\n\nОчікування: нуль відображено один раз; контрольний запас не змінений.\n\n### TC-INV-LEAF-UI-003 — Порожня дитина зберігає колонки батьківської локації [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#emptyChildPreservesParentBreakdown`.\n\n1. Відкрити leaf із запасом 7.25.\n2. Створити порожню дочірню локацію, перезавантажити екран батька.\n3. Перевірити підсумок 7.25 і наявність колонки власної локації, незмінність запасів.\n\nОчікування: наявність дитини зберігає розподіл навіть за однакових власного і сумарного залишків.\n\n### TC-INV-LEAF-UI-004 — Дочірній запас і перехід після архівації [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#parentBreakdownThenArchivedChildReturnsToLeaf`.\n\n1. Для leaf із запасом 7.25 додати дитину із запасом 3.5, перезавантажити екран.\n2. Перевірити підсумок 10.75 і власні колонки 7.25 та 3.5, ізоляцію контрольної локації 99.\n3. Архівувати власну дитину з cleanup її запасів, підтвердити active=false через GET, перезавантажити батька.\n\nОчікування: після архівації останньої дитини залишається один показник 7.25 без дубля.\n\n## Межі й ризики\n\nЗміна стосується відображення, не алгоритму мутації запасів. Конкурентних записів у сценарії немає; спеціальний race-тест для цього improvement не потрібний. Підготовка й cleanup виконуються послідовно на власних даних. Перевіряються фізичні запаси цілі, дитини та контрольної локації.\n\nЕкспорт, бронювання, глобальна матриця RBAC і режим «Всі локації» не змінюються запитом і не входять до нового AC. Права ADMIN забезпечують доступ до власних створених локацій; наявні RBAC-тести залишаються окремою регресією.\n\nCleanup завжди викликається після методу, архівує власні локації та ресурс; стан кожної локації перевіряється повторним GET. Загальний orphan sweep вимкнений для цього запуску.\n",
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
        "text": "При кастомному сортуванні на сторінці «Залишки» колонки «Ресурс» і «Всього» сортують увесь список в обох напрямках без пріоритету алертів. Назви сортуються як текст, «Всього» — як число; сортування працює разом із пошуком і не змінює залишки.",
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
        "text": "За замовчуванням на сторінці «Залишки» алерти мають пріоритет: спочатку «0 / відсутній», потім «менше норми», потім звичайні ресурси; усередині кожної групи діє «Ресурс» A–Z. Пріоритет алертів застосовується лише до дефолтного сортування.",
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
        "text": "Перший клік «Всього» після відкриття сторінки задає кастомне сортування DESC для всього списку, від більшого числового значення до меншого, без пріоритету алертів.",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-INV-SORT-UI-003"
        ]
      },
      {
        "id": 721,
        "acId": "AC-13",
        "text": "Для вибраної локації без активних дочірніх структур залишок ресурсу відображається один раз: колонка локації, що повторює «Всього», прихована. Правило діє для додатних і нульових залишків та після пошуку. Деталізація партій залишається доступною для додатного залишку. Для батьківської локації зберігається розподіл за локаціями, навіть якщо дитина ще не має запасів; після архівації останньої дитини застосовується відображення без дублювання.",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-INV-LEAF-UI-001",
          "TC-INV-LEAF-UI-002",
          "TC-INV-LEAF-UI-003",
          "TC-INV-LEAF-UI-004"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1673,
      "testId": "TC-INV-LEAF-UI-001",
      "title": "Додатний залишок leaf та партії",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-13",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1674,
      "testId": "TC-INV-LEAF-UI-002",
      "title": "Нульовий залишок leaf після пошуку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-13",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1675,
      "testId": "TC-INV-LEAF-UI-003",
      "title": "Порожня дитина зберігає колонки батьківської локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-13",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1676,
      "testId": "TC-INV-LEAF-UI-004",
      "title": "Дочірній запас і перехід після архівації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-13",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1669,
      "testId": "TC-INV-SORT-UI-001",
      "title": "Дефолт: нульові та низькі алерти вище; A–Z усередині груп",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-15",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1670,
      "testId": "TC-INV-SORT-UI-002",
      "title": "Кастомний Ресурс ASC/DESC без пріоритету алертів",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-14",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1671,
      "testId": "TC-INV-SORT-UI-003",
      "title": "Перший клік Всього: DESC без пріоритету алертів",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-16",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 1672,
      "testId": "TC-INV-SORT-UI-004",
      "title": "Кастомний Всього ASC/DESC, алерти й пошук",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-14",
      "featureId": "REQ-WMS-007"
    },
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
