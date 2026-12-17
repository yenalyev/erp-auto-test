# TCM before contract amendment

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 196,
    "featureId": "REQ-ENTITY-CHANGE",
    "title": "Запити на створення та редагування ресурсів і техкарт",
    "description": "Погоджений бізнес-контракт, включно з блокуванням чинної версії та режимами АБО/І/порядок.",
    "documentation": "# REQ-ENTITY-CHANGE — Запити на створення та редагування\n\nДжерело: опис користувача та уточнення від 24.11.2026. ERP: dev.\nСутності: ресурс і технологічна карта. Реалізація не змінює цей контракт.\n\nПовторна перевірка за тим самим описом користувача: 07.12.2026. Очікування\nAC-01…10 збережено; AC-11 залишається погодженою суміжною регресією.\n\n## Критерії приймання\n\n- **AC-01. Новий об’єкт.** Після подання запиту новий об’єкт уже існує у стані «Не затверджено». Він недоступний для вибору в операціях. Погодження робить його доступним; відмова видаляє новий об’єкт.\n- **AC-02. Очікування редагування.** Запит зберігає чинні дані й запропоновані зміни окремо. Об’єкт має стан «Не затверджено» та повністю недоступний для операцій до рішення, включно з чинною версією. Це явно підтверджено користувачем.\n- **AC-03. Рішення про редагування.** Погодження застосовує запропоновані зміни; відмова з обов’язковою причиною відновлює попередні дані та стан. Сусідні об’єкти не змінюються.\n- **AC-04. Причина та порівняння.** Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.\n- **AC-05. Відповідальні й доступ.** Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.\n- **AC-06. Налаштування.** Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.\n- **AC-07. АБО.** Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.\n- **AC-08. І.** До погодження всіх учасників об’єкт залишається незатвердженим; одна відмова завершує весь запит та відновлює попередній стан / видаляє новий об’єкт.\n- **AC-09. Порядок.** Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.\n- **AC-10. Атомарність.** Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.\n- **AC-11. Клікабельний рядок запиту на ресурси.** У `/resource-requests` клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог. Уточнення користувача від 25.11.2026; покриття — [REQ-RESOURCE-REQUEST-ROW](REQ-RESOURCE-REQUEST-ROW.md).\n\n## Межі та питання\n\nНе погоджено: цільовий стан при погодженні редагування архівного об’єкта; зміна маршруту для відкритого запиту; самопогодження автора. Ці очікування не вигадуються.\n\nПлан автоматизації: `EntityChangeRequestApiTest` (API, повторне GET, ізоляція, конкурентні рішення), `EntityChangeRequestUiTest` (реальні дії на екрані порівняння). AC-06…09 потребують фактичного API/екрана налаштувань. За його відсутності кейси мають DRAFT та явну причину незавершеної автоматизації; це не виконане покриття і не фінальний manual-сценарій.\n\nДодаткове покриття AC-05: `TC-ECR-RES-010` / `TC-ECR-TM-010` →\n`EntityChangeRequestApiTest#resourceScopedReaderCannotDecide` /\n`#techMapScopedReaderCannotDecide`. Окремі виконання для LOCATION та SUBTREE:\nчитання власного запиту і списку; заборона чужого GET, чужого й змішаного\nсписків та APPLY/REJECT обох запитів. Актор має лише scoped `resource.suggest`\nабо `tech-map.suggest` (пакет читання/створення запитів) на динамічну\nлокацію без прав рішення; після відмов повторно читаються обидва запити, обидва джерела та\nконтрольні сусіди. Це не доводить призначення погоджувачів або доставку\nсповіщень. `TC-ECR-RES/TM-007` також перевіряє null-причину відмови та\nнезмінність повного snapshot запиту після кожного невалідного рішення.\n\n## AC-11 — Клікабельний рядок запиту на ресурси\n\nЗапити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.\n",
    "module": "ENTITY",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 993,
        "acId": "AC-01",
        "text": "AC-01. Новий об’єкт. Після подання запиту новий об’єкт уже існує у стані «Не затверджено». Він недоступний для вибору в операціях. Погодження робить його доступним; відмова видаляє новий об’єкт.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-001",
          "TC-ECR-RES-002",
          "TC-ECR-RES-003",
          "TC-ECR-TM-001",
          "TC-ECR-TM-002",
          "TC-ECR-TM-003"
        ]
      },
      {
        "id": 994,
        "acId": "AC-02",
        "text": "AC-02. Очікування редагування. Запит зберігає чинні дані й запропоновані зміни окремо. Об’єкт має стан «Не затверджено» та повністю недоступний для операцій до рішення, включно з чинною версією. Це явно підтверджено користувачем.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-004",
          "TC-ECR-TM-004"
        ]
      },
      {
        "id": 995,
        "acId": "AC-03",
        "text": "AC-03. Рішення про редагування. Погодження застосовує запропоновані зміни; відмова з обов’язковою причиною відновлює попередні дані та стан. Сусідні об’єкти не змінюються.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-005",
          "TC-ECR-RES-006",
          "TC-ECR-TM-005",
          "TC-ECR-TM-006"
        ]
      },
      {
        "id": 996,
        "acId": "AC-04",
        "text": "AC-04. Причина та порівняння. Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-007",
          "TC-ECR-RES-UI-001",
          "TC-ECR-TM-007",
          "TC-ECR-TM-UI-001"
        ]
      },
      {
        "id": 997,
        "acId": "AC-05",
        "text": "AC-05. Відповідальні й доступ. Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-009",
          "TC-ECR-RES-010",
          "TC-ECR-ROUTE-005",
          "TC-ECR-TM-009",
          "TC-ECR-TM-010"
        ]
      },
      {
        "id": 998,
        "acId": "AC-06",
        "text": "AC-06. Налаштування. Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-001"
        ]
      },
      {
        "id": 999,
        "acId": "AC-07",
        "text": "AC-07. АБО. Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-002"
        ]
      },
      {
        "id": 1000,
        "acId": "AC-08",
        "text": "AC-08. І. До погодження всіх учасників об’єкт залишається незатвердженим; одна відмова завершує весь запит та відновлює попередній стан / видаляє новий об’єкт.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-003"
        ]
      },
      {
        "id": 1001,
        "acId": "AC-09",
        "text": "AC-09. Порядок. Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-004"
        ]
      },
      {
        "id": 1002,
        "acId": "AC-10",
        "text": "AC-10. Атомарність. Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-008",
          "TC-ECR-TM-008"
        ]
      },
      {
        "id": 1066,
        "acId": "AC-11",
        "text": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
        "featureDbId": 196,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-UI-002",
          "TC-ECR-RES-UI-003",
          "TC-ECR-RES-UI-004"
        ]
      }
    ]
  },
  "cases": {
    "TC-ECR-RES-001": {
      "id": 2416,
      "testId": "TC-ECR-RES-001",
      "title": "Ресурс: Новий об’єкт існує до рішення і недоступний для операцій",
      "description": "Автотест: EntityChangeRequestApiTest.resourcePendingCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Новий об’єкт існує до рішення і недоступний для операцій. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:14:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Новий об’єкт існує до рішення і недоступний для операцій",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:12.26067",
      "updatedAt": "2026-12-07T09:25:39.503897"
    },
    "TC-ECR-RES-002": {
      "id": 2417,
      "testId": "TC-ECR-RES-002",
      "title": "Ресурс: Відмова видаляє новий об’єкт",
      "description": "Автотест: EntityChangeRequestApiTest.resourceRejectCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Відмова видаляє новий об’єкт. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:14:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Відмова видаляє новий об’єкт",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:12.509057",
      "updatedAt": "2026-12-07T09:25:39.561048"
    },
    "TC-ECR-RES-003": {
      "id": 2418,
      "testId": "TC-ECR-RES-003",
      "title": "Ресурс: Погодження створення з повторним читанням та ізоляцією",
      "description": "Автотест: EntityChangeRequestApiTest.resourceApplyCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Погодження створення з повторним читанням та ізоляцією. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:13:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Погодження створення з повторним читанням та ізоляцією",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:12.736461",
      "updatedAt": "2026-12-07T09:25:39.613977"
    },
    "TC-ECR-RES-004": {
      "id": 2419,
      "testId": "TC-ECR-RES-004",
      "title": "Ресурс: Чинні дані збережено, об’єкт недоступний до рішення",
      "description": "Автотест: EntityChangeRequestApiTest.resourcePendingUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Чинні дані збережено, об’єкт недоступний до рішення. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:14:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 994,
      "acId": "AC-02",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Чинні дані збережено, об’єкт недоступний до рішення",
          "expectedText": "Виконано погоджений AC-02"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:12.982427",
      "updatedAt": "2026-12-07T09:25:39.660233"
    },
    "TC-ECR-RES-005": {
      "id": 2420,
      "testId": "TC-ECR-RES-005",
      "title": "Ресурс: Відмова з причиною відновлює попередній стан",
      "description": "Автотест: EntityChangeRequestApiTest.resourceRejectUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Відмова з причиною відновлює попередній стан. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:14:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 995,
      "acId": "AC-03",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Відмова з причиною відновлює попередній стан",
          "expectedText": "Виконано погоджений AC-03"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:13.277931",
      "updatedAt": "2026-12-07T09:25:39.706531"
    },
    "TC-ECR-TM-001": {
      "id": 2426,
      "testId": "TC-ECR-TM-001",
      "title": "Техкарта: Новий об’єкт існує до рішення і недоступний для операцій",
      "description": "Автотест: EntityChangeRequestApiTest.techMapPendingCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Новий об’єкт існує до рішення і недоступний для операцій. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:16:44",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Новий об’єкт існує до рішення і недоступний для операцій",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:14.85194",
      "updatedAt": "2026-12-07T09:25:40.176016"
    },
    "TC-ECR-TM-002": {
      "id": 2427,
      "testId": "TC-ECR-TM-002",
      "title": "Техкарта: Відмова видаляє новий об’єкт",
      "description": "Автотест: EntityChangeRequestApiTest.techMapRejectCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Відмова видаляє новий об’єкт. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:17:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Відмова видаляє новий об’єкт",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:15.091755",
      "updatedAt": "2026-12-07T09:25:40.220743"
    },
    "TC-ECR-TM-003": {
      "id": 2428,
      "testId": "TC-ECR-TM-003",
      "title": "Техкарта: Погодження створення з повторним читанням та ізоляцією",
      "description": "Автотест: EntityChangeRequestApiTest.techMapApplyCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Погодження створення з повторним читанням та ізоляцією. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:16:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Погодження створення з повторним читанням та ізоляцією",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:15.42162",
      "updatedAt": "2026-12-07T09:25:40.270845"
    },
    "TC-ECR-TM-004": {
      "id": 2429,
      "testId": "TC-ECR-TM-004",
      "title": "Техкарта: Чинні дані збережено, об’єкт недоступний до рішення",
      "description": "Автотест: EntityChangeRequestApiTest.techMapPendingUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Чинні дані збережено, об’єкт недоступний до рішення. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:16:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 994,
      "acId": "AC-02",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Чинні дані збережено, об’єкт недоступний до рішення",
          "expectedText": "Виконано погоджений AC-02"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:15.677762",
      "updatedAt": "2026-12-07T09:25:40.317351"
    },
    "TC-ECR-TM-005": {
      "id": 2430,
      "testId": "TC-ECR-TM-005",
      "title": "Техкарта: Відмова з причиною відновлює попередній стан",
      "description": "Автотест: EntityChangeRequestApiTest.techMapRejectUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Відмова з причиною відновлює попередній стан. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:17:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 995,
      "acId": "AC-03",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Відмова з причиною відновлює попередній стан",
          "expectedText": "Виконано погоджений AC-03"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-11-24T07:53:15.95531",
      "updatedAt": "2026-12-07T09:25:40.370228"
    }
  },
  "runs": [
    {
      "id": 490,
      "remoteRunId": null,
      "environment": "dev",
      "items": [
        {
          "testId": "TC-ECR-RES-001",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-002",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-003",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-004",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-005",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-006",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-007",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-008",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-009",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-UI-001",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-UI-002",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-UI-003",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-RES-UI-004",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-001",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-002",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-003",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-004",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-005",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-006",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-007",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-008",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-009",
          "status": "SKIPPED"
        },
        {
          "testId": "TC-ECR-TM-UI-001",
          "status": "SKIPPED"
        }
      ]
    },
    {
      "id": 491,
      "remoteRunId": null,
      "environment": "dev",
      "items": [
        {
          "testId": "TC-ECR-RES-001",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-RES-002",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-RES-003",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-004",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-RES-005",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-006",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-007",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-008",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-009",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-010",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-RES-UI-001",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-UI-002",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-UI-003",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-RES-UI-004",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-001",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-TM-002",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-TM-003",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-004",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-TM-005",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-006",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-007",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-008",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-009",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-010",
          "status": "FAIL"
        },
        {
          "testId": "TC-ECR-TM-UI-001",
          "status": "PASS"
        }
      ]
    },
    {
      "id": 492,
      "remoteRunId": null,
      "environment": "dev",
      "items": [
        {
          "testId": "TC-ECR-RES-010",
          "status": "PASS"
        },
        {
          "testId": "TC-ECR-TM-010",
          "status": "FAIL"
        }
      ]
    },
    {
      "id": 493,
      "remoteRunId": null,
      "environment": "dev",
      "items": [
        {
          "testId": "TC-ECR-TM-010",
          "status": "PASS"
        }
      ]
    }
  ]
}
```
