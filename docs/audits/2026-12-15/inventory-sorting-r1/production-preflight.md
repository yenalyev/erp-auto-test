# production-preflight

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
      "id": 2358,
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
      "id": 2359,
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
      "id": 2360,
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
      "id": 2361,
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
      "id": 2726,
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
      "id": 2727,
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
      "id": 2728,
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
      "id": 2729,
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
      "title": "Лише адміністратор може експортувати залишки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 900,
      "testId": "TC-WMS-007-010",
      "title": "Залишки дочірніх складів видно в залишках батьківської локації",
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
      "title": "Залишки окремого складу не включають дочірні склади",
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
      "title": "Залишки ієрархії враховують фільтри та права доступу",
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
      "title": "Перегляд залишків по всій ієрархії локацій",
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
      "title": "Для зовнішнього постачальника інвентаризація недоступна",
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
      "title": "Для зовнішнього постачальника неможливо провести інвентаризацію",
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
      "title": "Експорт залишків для поточної локації та всієї ієрархії",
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
    },
    {
      "id": 1522,
      "testId": "TC-WMS-007-022",
      "title": "Партії ресурсу з батьківського та дочірніх складів",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-12",
      "featureId": "REQ-WMS-007"
    }
  ]
}
```
