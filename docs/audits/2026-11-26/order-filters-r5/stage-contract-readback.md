# stage-contract-readback

```json
{
  "feature": {
    "id": 202,
    "featureId": "REQ-ORD-FILTERS",
    "title": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
    "description": "Контракт користувача 25.11.2026 з уточненням 26.11.2026: колонка ID, текстовий пошук, фільтр Отримувачі — батальйон із дочірніми локаціями.",
    "documentation": "# REQ-ORD-FILTERS — Сторінка замовлень: фільтри\n\nДжерело: запит користувача 25.11.2026. ERP-середовище: dev.\n\nУточнення користувача 26.11.2026: погоджена назва фільтра — **«Отримувачі»**. Це явна зміна очікуваного підпису з «Замовник»; вибір батальйону, включення нащадків та ізоляція зберігають попередній контракт.\n\n## Критерії приймання\n\n- **AC-01:** Таблиця замовлень має колонку ID з фактичним ідентифікатором кожного замовлення, зокрема після фільтрації.\n- **AC-02:** Окреме текстове поле шукає замовлення за назвою ресурсу. Пошук знаходить частину назви без залежності від регістру; відсутній збіг дає порожній список; очищення і reset відновлюють вибірку.\n- **AC-03:** Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів.\n- **AC-04:** Фільтри не розширюють права читання: запит із чужими ID не розкриває замовлень чужого батальйону.\n\n## Автотести\n\nВиконуваний клас `OrderFiltersTest` у `order-filters`, `orders`, `ui`, `regression`.\n\n- **TC-ORD-FLT-UI-001 [AC-01]:** `OrderFiltersTest#idColumnMatchesPersistedOrders` — точні ID до та після фільтрації.\n- **TC-ORD-UI-002 [AC-02]:** `OrderFiltersTest#resourceTextSearchAndReset` — текстове поле, частина назви, інший регістр, no-match, очищення та reset. Збережено наявний TC ID; стару слабку реалізацію прибрано.\n- **TC-ORD-032 [AC-02]:** `OrderFiltersTest#apiResourceSearchReturnsExactOrders` — точні результати API, контрольний ресурс, no-match і порожній пошук. Збережено наявний TC ID.\n- **TC-ORD-FLT-UI-002 [AC-03]:** `OrderFiltersTest#battalionAutomaticallyIncludesDescendants` — вибір батальйону в UI, фактичні storageIds, дочірня локація та онук, контрольний батальйон.\n- **TC-ORD-FLT-UI-003 [AC-03]:** `OrderFiltersTest#customerAndResourceFiltersIntersect` — поєднання, порожня вибірка та збереження вибраного замовника.\n- **TC-ORD-FLT-UI-004 [AC-03]:** `OrderFiltersTest#customerFilterHasRequestedName` — видимий контрол із точною погодженою назвою «Отримувачі».\n- **TC-ORD-FLT-API-001 [AC-04]:** `OrderFiltersTest#apiFiltersCannotExposeForeignBattalion` — динамічний керівник лише власного батальйону, API-запит із чужим ID.\n\n## Межі й ризики\n\nФільтрування читає дані, не змінює залишків чи унікальних номерів; конкурентний сценарій не потрібен. Ізольовані батальйони, parent, child, grandchild та ресурси створюються через ADMIN; рольова перевірка використовує нового керівника з grant лише на власний батальйон. Cleanup скасовує власні замовлення, вимикає користувача та архівує власні ресурси й локації з повторними GET.\n\nНові бізнес-очікування щодо сортування ID, збереження фільтрів між сесіями та конкретного розміщення контролів не вводяться. Наявність назви «Отримувачі» і склад списку оцінюються окремо в доказах: поведінка дерева сама по собі не доводить повне покриття AC-03.\n\nДо запуску всі сценарії заплановані. Фактичні результати та обмеження: `docs/audits/2026-11-25/order-filters-r1/`.\n\nІсторичний прогін до уточнення назви: [r4](audits/2026-11-26/order-filters-r4/report.md), 6 PASS / 1 FAIL / 0 SKIP. FAIL відповідав тодішньому очікуванню «Замовник»; історію не переписано.\n\nРетест погодженої назви та суміжної регресії: [r5](audits/2026-11-26/order-filters-r5/report.md). Фактичний висновок зберігається в окремому звіті після виконання.\n",
    "module": "ORD",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-ORD-FULFILL",
    "acceptanceCriteria": [
      {
        "id": 1041,
        "acId": "AC-01",
        "text": "Таблиця замовлень має колонку ID з фактичним ідентифікатором кожного замовлення, зокрема після фільтрації.",
        "featureDbId": 202,
        "featureId": "REQ-ORD-FILTERS",
        "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
        "testIds": [
          "TC-ORD-FLT-UI-001"
        ]
      },
      {
        "id": 1042,
        "acId": "AC-02",
        "text": "Окреме текстове поле шукає замовлення за назвою ресурсу. Пошук знаходить частину назви без залежності від регістру; відсутній збіг дає порожній список; очищення і reset відновлюють вибірку.",
        "featureDbId": 202,
        "featureId": "REQ-ORD-FILTERS",
        "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
        "testIds": [
          "TC-ORD-032",
          "TC-ORD-UI-002"
        ]
      },
      {
        "id": 1043,
        "acId": "AC-03",
        "text": "Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів.",
        "featureDbId": 202,
        "featureId": "REQ-ORD-FILTERS",
        "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
        "testIds": [
          "TC-ORD-FLT-UI-002",
          "TC-ORD-FLT-UI-003",
          "TC-ORD-FLT-UI-004"
        ]
      },
      {
        "id": 1044,
        "acId": "AC-04",
        "text": "Фільтри не розширюють права читання: запит із чужими ID не розкриває замовлень чужого батальйону.",
        "featureDbId": 202,
        "featureId": "REQ-ORD-FILTERS",
        "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
        "testIds": [
          "TC-ORD-FLT-API-001"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2483,
      "testId": "TC-ORD-FLT-UI-001",
      "title": "Колонка ID відповідає збереженим замовленням",
      "description": "- **TC-ORD-FLT-UI-001 [AC-01]:** `OrderFiltersTest#idColumnMatchesPersistedOrders` — точні ID до та після фільтрації.\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#idColumnMatchesPersistedOrders",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.",
      "testData": null,
      "expectedResult": "Таблиця замовлень має колонку ID з фактичним ідентифікатором кожного замовлення, зокрема після фільтрації.",
      "tags": "orders,filters,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ORD-FLT-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-26T09:05:28",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1041,
      "acId": "AC-01",
      "featureDbId": 202,
      "featureId": "REQ-ORD-FILTERS",
      "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовану ієрархію та контрольні замовлення.",
          "expectedText": "Усі створені ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-FLT-UI-001 [AC-01]:** `OrderFiltersTest#idColumnMatchesPersistedOrders` — точні ID до та після фільтрації.",
          "expectedText": "Таблиця замовлень має колонку ID з фактичним ідентифікатором кожного замовлення, зокрема після фільтрації."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.",
          "expectedText": "Повторні GET підтверджують CANCELLED / inactive."
        }
      ],
      "createdAt": "2026-11-25T15:40:15.745745",
      "updatedAt": "2026-11-26T08:01:35.335319"
    },
    {
      "id": 989,
      "testId": "TC-ORD-UI-002",
      "title": "Текстовий пошук назви ресурсу, відсутній збіг та reset",
      "description": "- **TC-ORD-UI-002 [AC-02]:** `OrderFiltersTest#resourceTextSearchAndReset` — текстове поле, частина назви, інший регістр, no-match, очищення та reset. Збережено наявний TC ID; стару слабку реалізацію прибрано.\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#resourceTextSearchAndReset",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.",
      "testData": null,
      "expectedResult": "Окреме текстове поле шукає замовлення за назвою ресурсу. Пошук знаходить частину назви без залежності від регістру; відсутній збіг дає порожній список; очищення і reset відновлюють вибірку.",
      "tags": "orders,filters,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ORD-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-26T09:05:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1042,
      "acId": "AC-02",
      "featureDbId": 202,
      "featureId": "REQ-ORD-FILTERS",
      "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовану ієрархію та контрольні замовлення.",
          "expectedText": "Усі створені ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-UI-002 [AC-02]:** `OrderFiltersTest#resourceTextSearchAndReset` — текстове поле, частина назви, інший регістр, no-match, очищення та reset. Збережено наявний TC ID; стару слабку реалізацію прибрано.",
          "expectedText": "Окреме текстове поле шукає замовлення за назвою ресурсу. Пошук знаходить частину назви без залежності від регістру; відсутній збіг дає порожній список; очищення і reset відновлюють вибірку."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.",
          "expectedText": "Повторні GET підтверджують CANCELLED / inactive."
        }
      ],
      "createdAt": "2026-08-01T10:32:42.151145",
      "updatedAt": "2026-11-26T08:01:42.528848"
    },
    {
      "id": 932,
      "testId": "TC-ORD-032",
      "title": "API resourceSearch: точна вибірка і контрольний ресурс",
      "description": "- **TC-ORD-032 [AC-02]:** `OrderFiltersTest#apiResourceSearchReturnsExactOrders` — точні результати API, контрольний ресурс, no-match і порожній пошук. Збережено наявний TC ID.\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#apiResourceSearchReturnsExactOrders",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.",
      "testData": null,
      "expectedResult": "Окреме текстове поле шукає замовлення за назвою ресурсу. Пошук знаходить частину назви без залежності від регістру; відсутній збіг дає порожній список; очищення і reset відновлюють вибірку.",
      "tags": "orders,filters,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ORD-032"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-26T09:05:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1042,
      "acId": "AC-02",
      "featureDbId": 202,
      "featureId": "REQ-ORD-FILTERS",
      "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовану ієрархію та контрольні замовлення.",
          "expectedText": "Усі створені ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-032 [AC-02]:** `OrderFiltersTest#apiResourceSearchReturnsExactOrders` — точні результати API, контрольний ресурс, no-match і порожній пошук. Збережено наявний TC ID.",
          "expectedText": "Окреме текстове поле шукає замовлення за назвою ресурсу. Пошук знаходить частину назви без залежності від регістру; відсутній збіг дає порожній список; очищення і reset відновлюють вибірку."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.",
          "expectedText": "Повторні GET підтверджують CANCELLED / inactive."
        }
      ],
      "createdAt": "2026-08-01T10:32:38.880897",
      "updatedAt": "2026-11-26T08:01:49.641589"
    },
    {
      "id": 2484,
      "testId": "TC-ORD-FLT-UI-002",
      "title": "Вибір батальйону одразу включає дочірні локації",
      "description": "- **TC-ORD-FLT-UI-002 [AC-03]:** `OrderFiltersTest#battalionAutomaticallyIncludesDescendants` — вибір батальйону в UI, фактичні storageIds, дочірня локація та онук, контрольний батальйон.\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#battalionAutomaticallyIncludesDescendants",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.",
      "testData": null,
      "expectedResult": "Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів.",
      "tags": "orders,filters,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ORD-FLT-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-26T09:05:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1043,
      "acId": "AC-03",
      "featureDbId": 202,
      "featureId": "REQ-ORD-FILTERS",
      "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовану ієрархію та контрольні замовлення.",
          "expectedText": "Усі створені ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-FLT-UI-002 [AC-03]:** `OrderFiltersTest#battalionAutomaticallyIncludesDescendants` — вибір батальйону в UI, фактичні storageIds, дочірня локація та онук, контрольний батальйон.",
          "expectedText": "Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.",
          "expectedText": "Повторні GET підтверджують CANCELLED / inactive."
        }
      ],
      "createdAt": "2026-11-25T15:40:36.512871",
      "updatedAt": "2026-11-26T08:01:56.874107"
    },
    {
      "id": 2485,
      "testId": "TC-ORD-FLT-UI-003",
      "title": "Отримувачі і текст назви ресурсу працюють разом",
      "description": "- **TC-ORD-FLT-UI-003 [AC-03]:** `OrderFiltersTest#customerAndResourceFiltersIntersect` — поєднання, порожня вибірка та збереження вибраного замовника.\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#customerAndResourceFiltersIntersect",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.",
      "testData": null,
      "expectedResult": "Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів.",
      "tags": "orders,filters,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ORD-FLT-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-26T09:05:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1043,
      "acId": "AC-03",
      "featureDbId": 202,
      "featureId": "REQ-ORD-FILTERS",
      "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовану ієрархію та контрольні замовлення.",
          "expectedText": "Усі створені ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-FLT-UI-003 [AC-03]:** `OrderFiltersTest#customerAndResourceFiltersIntersect` — поєднання, порожня вибірка та збереження вибраного замовника.",
          "expectedText": "Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.",
          "expectedText": "Повторні GET підтверджують CANCELLED / inactive."
        }
      ],
      "createdAt": "2026-11-25T15:40:43.134798",
      "updatedAt": "2026-11-26T08:02:03.871361"
    },
    {
      "id": 2487,
      "testId": "TC-ORD-FLT-UI-004",
      "title": "Фільтр позначено погодженою назвою Отримувачі",
      "description": "- **TC-ORD-FLT-UI-004 [AC-03]:** `OrderFiltersTest#customerFilterHasRequestedName` — видимий контрол із точною погодженою назвою «Отримувачі».\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#customerFilterHasRequestedName",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.",
      "testData": null,
      "expectedResult": "Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів.",
      "tags": "orders,filters,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ORD-FLT-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-26T09:05:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1043,
      "acId": "AC-03",
      "featureDbId": 202,
      "featureId": "REQ-ORD-FILTERS",
      "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовану ієрархію та контрольні замовлення.",
          "expectedText": "Усі створені ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-FLT-UI-004 [AC-03]:** `OrderFiltersTest#customerFilterHasRequestedName` — видимий контрол із точною погодженою назвою «Отримувачі».",
          "expectedText": "Фільтр «Отримувачі» дозволяє вибрати батальйон і одразу включає всі його дочірні локації на всіх рівнях. Замовлення іншого батальйону виключені. Разом із назвою ресурсу застосовується перетин фільтрів."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.",
          "expectedText": "Повторні GET підтверджують CANCELLED / inactive."
        }
      ],
      "createdAt": "2026-11-25T15:44:09.943974",
      "updatedAt": "2026-11-26T08:02:10.638499"
    },
    {
      "id": 2486,
      "testId": "TC-ORD-FLT-API-001",
      "title": "Фільтри не розкривають чужий батальйон",
      "description": "- **TC-ORD-FLT-API-001 [AC-04]:** `OrderFiltersTest#apiFiltersCannotExposeForeignBattalion` — динамічний керівник лише власного батальйону, API-запит із чужим ID.\nКод: src/test/java/com/erp/tests/ui/OrderFiltersTest.java#apiFiltersCannotExposeForeignBattalion",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Динамічні parent, батальйони A/B, child, grandchild, два ресурси. ADMIN arrange; новий scoped керівник для RBAC.",
      "testData": null,
      "expectedResult": "Фільтри не розширюють права читання: запит із чужими ID не розкриває замовлень чужого батальйону.",
      "tags": "orders,filters,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ORD-FLT-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-26T09:05:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1044,
      "acId": "AC-04",
      "featureDbId": 202,
      "featureId": "REQ-ORD-FILTERS",
      "featureTitle": "Сторінка замовлень — ID, назва ресурсу та Отримувачі",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовану ієрархію та контрольні замовлення.",
          "expectedText": "Усі створені ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-FLT-API-001 [AC-04]:** `OrderFiltersTest#apiFiltersCannotExposeForeignBattalion` — динамічний керівник лише власного батальйону, API-запит із чужим ID.",
          "expectedText": "Фільтри не розширюють права читання: запит із чужими ID не розкриває замовлень чужого батальйону."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, вимкнути актора, архівувати власні ресурси й локації.",
          "expectedText": "Повторні GET підтверджують CANCELLED / inactive."
        }
      ],
      "createdAt": "2026-11-25T15:40:49.68441",
      "updatedAt": "2026-11-26T08:02:17.332362"
    }
  ],
  "searches": {
    "TC-ORD-FLT": [
      {
        "id": 2486,
        "testId": "TC-ORD-FLT-API-001",
        "title": "Фільтри не розкривають чужий батальйон",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-04",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 2483,
        "testId": "TC-ORD-FLT-UI-001",
        "title": "Колонка ID відповідає збереженим замовленням",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-01",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 2484,
        "testId": "TC-ORD-FLT-UI-002",
        "title": "Вибір батальйону одразу включає дочірні локації",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 2485,
        "testId": "TC-ORD-FLT-UI-003",
        "title": "Замовник і текст назви ресурсу працюють разом",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 2487,
        "testId": "TC-ORD-FLT-UI-004",
        "title": "Фільтр позначено назвою Замовник",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "FAIL",
        "acId": "AC-03",
        "featureId": "REQ-ORD-FILTERS"
      }
    ],
    "TC-ORD-UI-002": [
      {
        "id": 989,
        "testId": "TC-ORD-UI-002",
        "title": "Текстовий пошук назви ресурсу, відсутній збіг та reset",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-02",
        "featureId": "REQ-ORD-FILTERS"
      }
    ],
    "TC-ORD-032": [
      {
        "id": 932,
        "testId": "TC-ORD-032",
        "title": "API resourceSearch: точна вибірка і контрольний ресурс",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-02",
        "featureId": "REQ-ORD-FILTERS"
      }
    ]
  },
  "verified": true
}
```
