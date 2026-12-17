# production-contract-verified

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 62,
    "featureId": "REQ-WMS-007",
    "title": "Залишки",
    "description": "Перегляд і пошук залишків на складах, партії ресурсів, інвентаризація та експорт даних.",
    "documentation": "# Залишки\n\nКористувач переглядає ресурси на вибраному складі, у всіх доступних локаціях або в ієрархії складів. Для пошуку потрібного ресурсу можна застосувати назву, категорію та теги. Для ресурсу з залишком доступна деталізація партій; у дереві складів вона охоплює батьківський і дочірні склади та показує склад кожної партії.\n\nУ таблиці відображаються загальний залишок, бронювання та доступна кількість. Операції інвентаризації потрапляють до історії. Дії з проведення інвентаризації та налаштування сповіщень доступні лише там, де це дозволено для типу складу.\n\nКористувач може експортувати залишки в Excel або скопіювати видимі рядки для вставлення в таблицю. Правила нульових залишків і копіювання описані в REQ-WMS-007-EXPORT-COPY. Складські колонки Excel, підсумки й фільтри описані в REQ-WMS-007-EXCEL.\n\n## Залишок за партіями\n\nЗапас ресурсу обліковується за ресурсом і номером партії. Якщо для ресурсу є додатний залишок, кількість у таблиці «Залишки» можна відкрити як посилання. У вікні партій користувач бачить назву ресурсу, дату виготовлення, номер і залишок кожної партії, загальну кількість та кнопку «Закрити». Партії з нульовим залишком у списку не показуються.\n\nКоли вибрано батьківський склад з дочірніми складами, список охоплює партії всієї вибраної ієрархії та показує склад кожної партії без дублювання.\n\n## Пов'язані перевірки\n\n- AC-01…AC-08: доступ, перегляд, фільтри, партії, експорт і історія інвентаризації.\n- AC-09…AC-10: ієрархія складів і доступність дій інвентаризації.\n- AC-11: вибір кількох тегів.\n- AC-12: партії ресурсу в ієрархії складів.\n\n## Локація без дочірніх структур\n\nЯкщо вибрана локація не має активних дочірніх структур, її залишок відображається один раз: дубльована колонка локації поруч із «Всього» прихована. Правило охоплює додатні й нульові залишки та пошук; відкриття партій зберігається. Для батьківської локації зберігається розподіл за локаціями, зокрема за наявності порожньої дитини. Після архівації останньої дитини застосовується відображення без дублювання.\n\nAC-13 → TC-INV-LEAF-UI-001…004 → InventoryLeafStockUiTest; docs/REQ-WMS-007-leaf-stock.md. Старий AC-09 описує перемикач ієрархії; його уточнення поза scope цього improvement.\n\n\n## Сортування Ресурс і Всього — 2026-12-08\n\nAC-14: При кастомному сортуванні на сторінці «Залишки» колонки «Ресурс» і «Всього» сортують увесь список в обох напрямках без пріоритету алертів. Назви сортуються як текст, «Всього» — як число; сортування працює разом із пошуком і не змінює залишки.\nAC-15: За замовчуванням на сторінці «Залишки» алерти мають пріоритет: спочатку «0 / відсутній», потім «менше норми», потім звичайні ресурси; усередині кожної групи діє «Ресурс» A–Z. Пріоритет алертів застосовується лише до дефолтного сортування.\nAC-16: Перший клік «Всього» після відкриття сторінки задає кастомне сортування DESC для всього списку, від більшого числового значення до меншого, без пріоритету алертів.",
    "module": "WMS",
    "priority": "MEDIUM",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-WMS",
    "acceptanceCriteria": [
      {
        "id": 142,
        "acId": "AC-01",
        "text": "Керівник локації, адміністратор і користувач із правом аудиту можуть відкрити сторінку «Залишки».",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-001",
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
        "text": "Керівник локації та адміністратор можуть переглянути залишки ресурсів на обраній локації.",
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
        "text": "У режимі «Всі локації» адміністратор бачить зведені залишки по доступних йому складах.",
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
        "text": "Керівник локації та адміністратор можуть завантажити залишки обраної локації у файлі Excel.",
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
        "text": "У режимі «По всій ієрархії» залишки охоплюють обрану локацію та її підпорядковані локації з розподілом кількості за кожною. Без цього режиму показано залишок лише обраної локації. Для зовнішньої локації також застосовується перегляд її ієрархії.",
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
        "text": "Якщо для локації інвентаризація не підтримується, дії «Провести інвентаризацію» та «Налаштувати сповіщення» недоступні. Це стосується, зокрема, зовнішніх локацій і екіпажів, прикріплених до точки вильоту.",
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
        "id": 645,
        "acId": "AC-12",
        "text": "Коли користувач переглядає партії ресурсу для батьківського складу, перелік охоплює партії цього складу та всіх його дочірніх складів. Кожна партія показує свій склад, номер і кількість без дублювання.",
        "featureDbId": 62,
        "featureId": "REQ-WMS-007",
        "featureTitle": "Залишки",
        "testIds": [
          "TC-WMS-007-022"
        ]
      },
      {
        "id": 970,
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
      },
      {
        "id": 1170,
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
        "id": 1171,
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
        "id": 1172,
        "acId": "AC-16",
        "text": "Перший клік «Всього» після відкриття сторінки задає кастомне сортування DESC для всього списку, від більшого числового значення до меншого, без пріоритету алертів.",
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
      "id": 2726,
      "testId": "TC-INV-SORT-UI-001",
      "title": "Дефолт: нульові та низькі алерти вище; A–Z усередині груп",
      "description": "InventorySortingUiTest#defaultResourceAscending; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і шість ресурсів через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5/M=100 без алертів; N=4/Z=10 нижче порога 20; B=0/Y=0 з алертом; control Z=99; унікальний маркер.",
      "expectedResult": "Точний порядок B/Y (0), N/Z (менше норми), A/M (без алертів); A–Z усередині груп; бейджі відповідають станам.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T14:53:41",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1171,
      "acId": "AC-15",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити target без кліків; showZeroStock=false.",
          "expectedText": "Точний порядок B/Y (0), N/Z (менше норми), A/M (без алертів); A–Z усередині груп; бейджі відповідають станам."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:43:50.434039",
      "updatedAt": "2026-12-08T14:50:06.105628"
    },
    {
      "id": 2727,
      "testId": "TC-INV-SORT-UI-002",
      "title": "Кастомний Ресурс ASC/DESC без пріоритету алертів",
      "description": "InventorySortingUiTest#resourceBothDirections; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і шість ресурсів через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5/M=100 без алертів; N=4/Z=10 нижче порога 20; B=0/Y=0 з алертом; control Z=99; унікальний маркер.",
      "expectedResult": "Увесь список A/B/M/N/Y/Z та Z/Y/N/M/B/A незалежно від алертів; target і control незмінні.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T14:53:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1170,
      "acId": "AC-14",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Кліками заголовка обрати name,asc та name,desc.",
          "expectedText": "Увесь список A/B/M/N/Y/Z та Z/Y/N/M/B/A незалежно від алертів; target і control незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:43:50.765848",
      "updatedAt": "2026-12-08T14:50:06.482582"
    },
    {
      "id": 2728,
      "testId": "TC-INV-SORT-UI-003",
      "title": "Перший клік Всього: DESC без пріоритету алертів",
      "description": "InventorySortingUiTest#firstTotalClickDescending; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і шість ресурсів через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5/M=100 без алертів; N=4/Z=10 нижче порога 20; B=0/Y=0 з алертом; control Z=99; унікальний маркер.",
      "expectedResult": "Запит total,desc; числовий порядок 100/10/4/2.5/0/0, алерти не підняті вгору; порядок рівних нулів не визначено.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T14:53:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1172,
      "acId": "AC-16",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Після свіжого відкриття натиснути Всього рівно один раз.",
          "expectedText": "Запит total,desc; числовий порядок 100/10/4/2.5/0/0, алерти не підняті вгору; порядок рівних нулів не визначено."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:43:51.07921",
      "updatedAt": "2026-12-08T14:50:06.909503"
    },
    {
      "id": 2729,
      "testId": "TC-INV-SORT-UI-004",
      "title": "Кастомний Всього ASC/DESC, алерти й пошук",
      "description": "InventorySortingUiTest#totalBothDirectionsAndSearch; src/test/java/com/erp/tests/ui/InventorySortingUiTest.java; suite inventory-sorting.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/target/control/supplier і шість ресурсів через InventorySortingFixture; cleanup із повторним GET.",
      "testData": "A=2.5/M=100 без алертів; N=4/Z=10 нижче порога 20; B=0/Y=0 з алертом; control Z=99; унікальний маркер.",
      "expectedResult": "ASC 0/0/2.5/4/10/100; DESC 100/10/4/2.5/0/0; пріоритету алертів немає. Пошук M=100; очищення зберігає DESC; control Z=99.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-08T14:54:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1170,
      "acId": "AC-14",
      "featureDbId": 62,
      "featureId": "REQ-WMS-007",
      "featureTitle": "Залишки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Обрати total,asc, потім total,desc; знайти M; очистити пошук.",
          "expectedText": "ASC 0/0/2.5/4/10/100; DESC 100/10/4/2.5/0/0; пріоритету алертів немає. Пошук M=100; очищення зберігає DESC; control Z=99."
        },
        {
          "stepOrder": 2,
          "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
          "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
        }
      ],
      "createdAt": "2026-12-08T12:43:51.380777",
      "updatedAt": "2026-12-08T14:50:07.246919"
    }
  ],
  "readbackVerified": true
}
```
