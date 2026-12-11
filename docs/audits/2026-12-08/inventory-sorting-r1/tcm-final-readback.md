# tcm-final-readback

```json
{
  "production": {
    "endpoint": "http://tcm.local",
    "feature": {
      "id": 62,
      "featureId": "REQ-WMS-007",
      "title": "Залишки",
      "description": "Перегляд і пошук залишків на складах, партії ресурсів, інвентаризація та експорт даних.",
      "documentation": "# Залишки\n\nКористувач переглядає ресурси на вибраному складі, у всіх доступних локаціях або в ієрархії складів. Для пошуку потрібного ресурсу можна застосувати назву, категорію та теги. Для ресурсу з залишком доступна деталізація партій; у дереві складів вона охоплює батьківський і дочірні склади та показує склад кожної партії.\n\nУ таблиці відображаються загальний залишок, бронювання та доступна кількість. Операції інвентаризації потрапляють до історії. Дії з проведення інвентаризації та налаштування сповіщень доступні лише там, де це дозволено для типу складу.\n\nКористувач може експортувати залишки в Excel або скопіювати видимі рядки для вставлення в таблицю. Правила нульових залишків і копіювання описані в REQ-WMS-007-EXPORT-COPY. Складські колонки Excel, підсумки й фільтри описані в REQ-WMS-007-EXCEL.\n\n## Залишок за партіями\n\nЗапас ресурсу обліковується за ресурсом і номером партії. Якщо для ресурсу є додатний залишок, кількість у таблиці «Залишки» можна відкрити як посилання. У вікні партій користувач бачить назву ресурсу, дату виготовлення, номер і залишок кожної партії, загальну кількість та кнопку «Закрити». Партії з нульовим залишком у списку не показуються.\n\nКоли вибрано батьківський склад з дочірніми складами, список охоплює партії всієї вибраної ієрархії та показує склад кожної партії без дублювання.\n\n## Пов'язані перевірки\n\n- AC-01…AC-08: доступ, перегляд, фільтри, партії, експорт і історія інвентаризації.\n- AC-09…AC-10: ієрархія складів і доступність дій інвентаризації.\n- AC-11: вибір кількох тегів.\n- AC-12: партії ресурсу в ієрархії складів.\n\n## Локація без дочірніх структур\n\nЯкщо вибрана локація не має активних дочірніх структур, її залишок відображається один раз: дубльована колонка локації поруч із «Всього» прихована. Правило охоплює додатні й нульові залишки та пошук; відкриття партій зберігається. Для батьківської локації зберігається розподіл за локаціями, зокрема за наявності порожньої дитини. Після архівації останньої дитини застосовується відображення без дублювання.\n\nAC-13 → TC-INV-LEAF-UI-001…004 → InventoryLeafStockUiTest; docs/REQ-WMS-007-leaf-stock.md. Старий AC-09 описує перемикач ієрархії; його уточнення поза scope цього improvement.\n\n\n## Сортування Ресурс і Всього — 2026-12-08\n\nAC-14: На сторінці «Залишки» колонки «Ресурс» і «Всього» підтримують сортування в обох напрямках. Назви сортуються як текст, значення «Всього» — як числа; сортування не змінює залишки й працює разом із пошуком.\nAC-15: При відкритті сторінки «Залишки» за замовчуванням ресурси відсортовані за колонкою «Ресурс» A–Z. Попередження про низький залишок не порушують алфавітний порядок.\nAC-16: Перший клік на колонку «Всього» після відкриття сторінки «Залишки» сортує за спаданням (DESC), від більшого числового значення до меншого.",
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
          "id": 1171,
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
          "id": 1172,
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
        "id": 2726,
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
            "actionText": "Відкрити власну target локацію без кліків сортування.",
            "expectedText": "Рядки A/M/Z, попри попередження Z; кількості 2.5/100/10."
          },
          {
            "stepOrder": 2,
            "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
            "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
          }
        ],
        "createdAt": "2026-12-08T12:43:50.434039",
        "updatedAt": "2026-12-08T12:55:20.172409"
      },
      {
        "id": 2727,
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
            "expectedText": "Точний порядок A/M/Z та Z/M/A; target і control незмінні."
          },
          {
            "stepOrder": 2,
            "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
            "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
          }
        ],
        "createdAt": "2026-12-08T12:43:50.765848",
        "updatedAt": "2026-12-08T12:55:20.23598"
      },
      {
        "id": 2728,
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
            "expectedText": "Запит total,desc; рядки M/Z/A з кількостями 100/10/2.5."
          },
          {
            "stepOrder": 2,
            "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
            "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
          }
        ],
        "createdAt": "2026-12-08T12:43:51.07921",
        "updatedAt": "2026-12-08T12:55:20.293143"
      },
      {
        "id": 2729,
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
            "expectedText": "ASC 2.5/10/100; DESC 100/10/2.5; пошук дає M=100, очищення зберігає DESC; control Z=99."
          },
          {
            "stepOrder": 2,
            "actionText": "Прочитати target і control через API; виконати tracked cleanup.",
            "expectedText": "Залишки незмінні; власні локації та ресурси active=false."
          }
        ],
        "createdAt": "2026-12-08T12:43:51.380777",
        "updatedAt": "2026-12-08T12:55:20.356911"
      }
    ],
    "verified": true
  },
  "stage": {
    "endpoint": "http://localhost:18100",
    "feature": {
      "id": 62,
      "featureId": "REQ-WMS-007",
      "title": "Залишки",
      "description": "",
      "documentation": "@Owner @Admin можуть експортувати залишки по локації в ексель\n\n## Сортування Ресурс і Всього — 2026-12-08\n\nAC-14: На сторінці «Залишки» колонки «Ресурс» і «Всього» підтримують сортування в обох напрямках. Назви сортуються як текст, значення «Всього» — як числа; сортування не змінює залишки й працює разом із пошуком.\nAC-15: При відкритті сторінки «Залишки» за замовчуванням ресурси відсортовані за колонкою «Ресурс» A–Z. Попередження про низький залишок не порушують алфавітний порядок.\nAC-16: Перший клік на колонку «Всього» після відкриття сторінки «Залишки» сортує за спаданням (DESC), від більшого числового значення до меншого.\n## Локація без дочірніх структур — AC-13\n\n# REQ-WMS-007 — запаси локації без дочірніх структур\n\nДжерело: запит користувача 2026-10-29 «Якщо у локації немає дочірніх структур — не дублювати залишки» та скріншот таблиці `/inventory`.\n\n## Контракт\n\n- **AC-13:** Для вибраної локації без активних дочірніх структур залишок ресурсу відображається один раз: колонка локації, що повторює «Всього», прихована. Правило діє для додатних і нульових залишків та після пошуку. Деталізація партій залишається доступною для додатного залишку. Для батьківської локації зберігається розподіл за локаціями, навіть якщо дитина ще не має запасів; після архівації останньої дитини застосовується відображення без дублювання.\n\nЦе доповнення до REQ-WMS-007. Наявний AC-09 у TCM згадує старий перемикач ієрархії; поточна реалізація завжди використовує hierarchy GET. Суперечність не змінює погодженого AC-13 і не виправляється переписуванням AC-09.\n\n## Перевірки\n\nУсі кейси: `InventoryLeafStockUiTest`, suite `inventory-leaf-stock`; ADMIN, усі локації створені динамічно. API використовується лише для підготовки, контролю запасів і cleanup. UI дії виконуються справжнім браузером без mock відповідей.\n\n### TC-INV-LEAF-UI-001 — Додатний залишок leaf та партії [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#leafShowsOneQuantityAndBatches`.\n\n1. Створити leaf із запасом 7.25 і контрольну локацію із запасом 99 того самого унікального ресурсу.\n2. Відкрити `/inventory` для leaf, перевірити 7.25, відкрити партії та закрити діалог.\n3. Перевірити відсутність дубльованої колонки локації та незмінність запасів обох локацій.\n\nОчікування: один показник 7.25, лише власна партія, запаси не змінені.\n\n### TC-INV-LEAF-UI-002 — Нульовий залишок leaf після пошуку [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#zeroLeafDoesNotDuplicateQuantity`.\n\n1. Створити ізольовані дані, зберегти нульовий залишок цільового ресурсу інвентаризацією.\n2. Повторно відкрити таблицю, увімкнути показ нульових залишків, знайти унікальну назву ресурсу.\n3. Перевірити нуль, відсутність дубльованої колонки та запас контрольної локації 99.\n\nОчікування: нуль відображено один раз; контрольний запас не змінений.\n\n### TC-INV-LEAF-UI-003 — Порожня дитина зберігає колонки батьківської локації [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#emptyChildPreservesParentBreakdown`.\n\n1. Відкрити leaf із запасом 7.25.\n2. Створити порожню дочірню локацію, перезавантажити екран батька.\n3. Перевірити підсумок 7.25 і наявність колонки власної локації, незмінність запасів.\n\nОчікування: наявність дитини зберігає розподіл навіть за однакових власного і сумарного залишків.\n\n### TC-INV-LEAF-UI-004 — Дочірній запас і перехід після архівації [AC-13]\n\nАвтотест: `InventoryLeafStockUiTest#parentBreakdownThenArchivedChildReturnsToLeaf`.\n\n1. Для leaf із запасом 7.25 додати дитину із запасом 3.5, перезавантажити екран.\n2. Перевірити підсумок 10.75 і власні колонки 7.25 та 3.5, ізоляцію контрольної локації 99.\n3. Архівувати власну дитину з cleanup її запасів, підтвердити active=false через GET, перезавантажити батька.\n\nОчікування: після архівації останньої дитини залишається один показник 7.25 без дубля.\n\n## Межі й ризики\n\nЗміна стосується відображення, не алгоритму мутації запасів. Конкурентних записів у сценарії немає; спеціальний race-тест для цього improvement не потрібний. Підготовка й cleanup виконуються послідовно на власних даних. Перевіряються фізичні запаси цілі, дитини та контрольної локації.\n\nЕкспорт, бронювання, глобальна матриця RBAC і режим «Всі локації» не змінюються запитом і не входять до нового AC. Права ADMIN забезпечують доступ до власних створених локацій; наявні RBAC-тести залишаються окремою регресією.\n\nCleanup завжди викликається після методу, архівує власні локації та ресурс; стан кожної локації перевіряється повторним GET. Загальний orphan sweep вимкнений для цього запуску.\n",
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
        "executionStatus": "FAIL",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-08T14:53:41",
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
        "updatedAt": "2026-12-08T12:55:25.282144"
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-08T14:53:58",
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
        "updatedAt": "2026-12-08T12:55:25.305332"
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
        "executionStatus": "FAIL",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-08T14:53:47",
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
        "updatedAt": "2026-12-08T12:55:25.326624"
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-08T14:54:07",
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
        "updatedAt": "2026-12-08T12:55:25.351194"
      }
    ],
    "verified": true
  }
}
```
