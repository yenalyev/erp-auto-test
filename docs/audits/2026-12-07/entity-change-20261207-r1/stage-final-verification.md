# Фінальна перевірка TCM

```json
{
  "endpoint": "http://localhost:18100",
  "featureDbId": 140,
  "criteria": 11,
  "cases": 30,
  "automatedActive": 25,
  "routingDraft": 5,
  "verified": true,
  "feature": {
    "id": 140,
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
        "id": 644,
        "acId": "AC-01",
        "text": "AC-01. Новий об’єкт. Після подання запиту новий об’єкт уже існує у стані «Не затверджено». Він недоступний для вибору в операціях. Погодження робить його доступним; відмова видаляє новий об’єкт.",
        "featureDbId": 140,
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
        "id": 645,
        "acId": "AC-02",
        "text": "AC-02. Очікування редагування. Запит зберігає чинні дані й запропоновані зміни окремо. Об’єкт має стан «Не затверджено» та повністю недоступний для операцій до рішення, включно з чинною версією. Це явно підтверджено користувачем.",
        "featureDbId": 140,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-004",
          "TC-ECR-TM-004"
        ]
      },
      {
        "id": 646,
        "acId": "AC-03",
        "text": "AC-03. Рішення про редагування. Погодження застосовує запропоновані зміни; відмова з обов’язковою причиною відновлює попередні дані та стан. Сусідні об’єкти не змінюються.",
        "featureDbId": 140,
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
        "id": 647,
        "acId": "AC-04",
        "text": "AC-04. Причина та порівняння. Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.",
        "featureDbId": 140,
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
        "id": 648,
        "acId": "AC-05",
        "text": "AC-05. Відповідальні й доступ. Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.",
        "featureDbId": 140,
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
        "id": 649,
        "acId": "AC-06",
        "text": "AC-06. Налаштування. Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.",
        "featureDbId": 140,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-001"
        ]
      },
      {
        "id": 650,
        "acId": "AC-07",
        "text": "AC-07. АБО. Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.",
        "featureDbId": 140,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-002"
        ]
      },
      {
        "id": 651,
        "acId": "AC-08",
        "text": "AC-08. І. До погодження всіх учасників об’єкт залишається незатвердженим; одна відмова завершує весь запит та відновлює попередній стан / видаляє новий об’єкт.",
        "featureDbId": 140,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-003"
        ]
      },
      {
        "id": 652,
        "acId": "AC-09",
        "text": "AC-09. Порядок. Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.",
        "featureDbId": 140,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-004"
        ]
      },
      {
        "id": 653,
        "acId": "AC-10",
        "text": "AC-10. Атомарність. Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.",
        "featureDbId": 140,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-008",
          "TC-ECR-TM-008"
        ]
      },
      {
        "id": 654,
        "acId": "AC-11",
        "text": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
        "featureDbId": 140,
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
  "testCases": [
    {
      "id": 1526,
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
      "acceptanceCriterionId": 644,
      "acId": "AC-01",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:11:40.067447",
      "updatedAt": "2026-12-07T09:25:46.996809"
    },
    {
      "id": 1527,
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
      "acceptanceCriterionId": 644,
      "acId": "AC-01",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:11:46.346842",
      "updatedAt": "2026-12-07T09:25:47.023991"
    },
    {
      "id": 1528,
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
      "acceptanceCriterionId": 644,
      "acId": "AC-01",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:11:52.580178",
      "updatedAt": "2026-12-07T09:25:47.046839"
    },
    {
      "id": 1529,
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
      "acceptanceCriterionId": 645,
      "acId": "AC-02",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:11:58.785336",
      "updatedAt": "2026-12-07T09:25:47.069717"
    },
    {
      "id": 1530,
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
      "acceptanceCriterionId": 646,
      "acId": "AC-03",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:12:05.065771",
      "updatedAt": "2026-12-07T09:25:47.093893"
    },
    {
      "id": 1531,
      "testId": "TC-ECR-RES-006",
      "title": "Ресурс: Погодження застосовує точну пропозицію і не змінює сусіда",
      "description": "Автотест: EntityChangeRequestApiTest.resourceApplyUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Погодження застосовує точну пропозицію і не змінює сусіда. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:13:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 646,
      "acId": "AC-03",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Погодження застосовує точну пропозицію і не змінює сусіда",
          "expectedText": "Виконано погоджений AC-03"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:11.370513",
      "updatedAt": "2026-12-07T09:25:47.118288"
    },
    {
      "id": 1532,
      "testId": "TC-ECR-RES-007",
      "title": "Ресурс: Порожні причини редагування та відмови не приймаються",
      "description": "Автотест: EntityChangeRequestApiTest.resourceRequiredReasons. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Порожні причини редагування та відмови не приймаються. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:14:46",
      "executionStatusComment": null,
      "acceptanceCriterionId": 647,
      "acId": "AC-04",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Порожні причини редагування та відмови не приймаються",
          "expectedText": "Виконано погоджений AC-04"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:17.619089",
      "updatedAt": "2026-12-07T09:25:47.141834"
    },
    {
      "id": 1533,
      "testId": "TC-ECR-RES-008",
      "title": "Ресурс: Одночасні погодження і відмова: один фінальний результат",
      "description": "Автотест: EntityChangeRequestApiTest.resourceConcurrentDecision. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Одночасні погодження і відмова: один фінальний результат. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:14:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 653,
      "acId": "AC-10",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Одночасні погодження і відмова: один фінальний результат",
          "expectedText": "Виконано погоджений AC-10"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:23.879385",
      "updatedAt": "2026-12-07T09:25:47.165716"
    },
    {
      "id": 1534,
      "testId": "TC-ECR-RES-009",
      "title": "Ресурс: Анонімний користувач не читає й не погоджує запит",
      "description": "Автотест: EntityChangeRequestApiTest.resourceAnonymousAccess. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Анонімний користувач не читає й не погоджує запит. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:13:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 648,
      "acId": "AC-05",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: Анонімний користувач не читає й не погоджує запит",
          "expectedText": "Виконано погоджений AC-05"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:30.289557",
      "updatedAt": "2026-12-07T09:25:47.189523"
    },
    {
      "id": 1535,
      "testId": "TC-ECR-RES-010",
      "title": "Ресурс: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
      "description": "Автотест: EntityChangeRequestApiTest.resourceScopedReaderCannotDecide. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Дві незалежні динамічні батьківські/дочірні локації. ADMIN готує два запити. Новий актор має лише resource.suggest або tech-map.suggest (read/create запитів): LOCATION дочірньої або SUBTREE батьківської локації; resource.manage/tech-map.update/tech-map.edit-locked відсутні.",
      "testData": null,
      "expectedResult": "Власні GET/list — 200; чужі GET/list, змішаний список та APPLY/REJECT власного і чужого запитів — 403. Обидва запити, джерела й контрольні сусіди незмінні. Власні користувач і локації деактивовані з повторним GET.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-RES-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:18:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 648,
      "acId": "AC-05",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Виконати окремо для LOCATION і SUBTREE: створити незалежні запити, видати scoped suggest без прав рішення, прогріти сесію читача.",
          "expectedText": "Ефективні права підтверджено; власний запит і список читаються, чужі та змішаний список повертають 403."
        },
        {
          "stepOrder": 2,
          "actionText": "Тим самим читачем відправити валідні APPLY/REJECT для обох запитів; повторно прочитати всі дані як ADMIN; cleanup.",
          "expectedText": "Усі рішення — 403; snapshot обох запитів, джерел і сусідів не змінено; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:36.61357",
      "updatedAt": "2026-12-07T09:27:01.055228"
    },
    {
      "id": 1536,
      "testId": "TC-ECR-RES-UI-001",
      "title": "Ресурс: порівняння, причина та відмова реальними UI-діями",
      "description": "Автотест: EntityChangeRequestUiTest.resourceComparisonAndRejection. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: порівняння, причина та відмова реальними UI-діями. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-RES-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:19:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 647,
      "acId": "AC-04",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Ресурс: порівняння, причина та відмова реальними UI-діями",
          "expectedText": "Виконано погоджений AC-04"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:42.882337",
      "updatedAt": "2026-12-07T09:25:47.238527"
    },
    {
      "id": 1553,
      "testId": "TC-ECR-RES-UI-002",
      "title": "Відкриті запити: кожна комірка та вільне місце рядка",
      "description": "ResourceRequestRowUiTest#resourceOpenRequestWholeRowOpensDetails; AC-11. docs/REQ-RESOURCE-REQUEST-ROW.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні батьківська і дочірня локації, ресурс та запити з маркером ecr-.",
      "testData": null,
      "expectedResult": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
      "tags": "resource-requests,row-click,ui,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-RES-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:22:25",
      "executionStatusComment": null,
      "acceptanceCriterionId": 654,
      "acId": "AC-11",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкриті запити: кожна комірка та вільне місце рядка: справжній клік Playwright, без прямого відкриття detail URL.",
          "expectedText": "URL містить ID вибраного запиту; завантажені причина та дані саме цього запису."
        },
        {
          "stepOrder": 2,
          "actionText": "Повернутися до списку; повторити для кожної комірки/вільного місця; перечитати запити і каталог API.",
          "expectedText": "Навігація стабільна, стан і дані незмінні; cleanup власних даних підтверджений GET."
        }
      ],
      "createdAt": "2026-12-07T09:22:29.664339",
      "updatedAt": "2026-12-07T09:25:47.261319"
    },
    {
      "id": 1554,
      "testId": "TC-ECR-RES-UI-003",
      "title": "Закриті запити: кожна комірка та вільне місце рядка",
      "description": "ResourceRequestRowUiTest#resourceClosedRequestWholeRowOpensDetails; AC-11. docs/REQ-RESOURCE-REQUEST-ROW.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні батьківська і дочірня локації, ресурс та запити з маркером ecr-.",
      "testData": null,
      "expectedResult": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
      "tags": "resource-requests,row-click,ui,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-RES-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:20:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 654,
      "acId": "AC-11",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Закриті запити: кожна комірка та вільне місце рядка: справжній клік Playwright, без прямого відкриття detail URL.",
          "expectedText": "URL містить ID вибраного запиту; завантажені причина та дані саме цього запису."
        },
        {
          "stepOrder": 2,
          "actionText": "Повернутися до списку; повторити для кожної комірки/вільного місця; перечитати запити і каталог API.",
          "expectedText": "Навігація стабільна, стан і дані незмінні; cleanup власних даних підтверджений GET."
        }
      ],
      "createdAt": "2026-12-07T09:22:35.88187",
      "updatedAt": "2026-12-07T09:25:47.283882"
    },
    {
      "id": 1555,
      "testId": "TC-ECR-RES-UI-004",
      "title": "Два сусідні запити: правильний запис та посилання ресурсу",
      "description": "ResourceRequestRowUiTest#resourceRowSelectsCorrectRequestAndLinkStillWorks; AC-11. docs/REQ-RESOURCE-REQUEST-ROW.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні батьківська і дочірня локації, ресурс та запити з маркером ecr-.",
      "testData": null,
      "expectedResult": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
      "tags": "resource-requests,row-click,ui,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-RES-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:23:41",
      "executionStatusComment": null,
      "acceptanceCriterionId": 654,
      "acId": "AC-11",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два сусідні запити: правильний запис та посилання ресурсу: справжній клік Playwright, без прямого відкриття detail URL.",
          "expectedText": "URL містить ID вибраного запиту; завантажені причина та дані саме цього запису."
        },
        {
          "stepOrder": 2,
          "actionText": "Повернутися до списку; повторити для кожної комірки/вільного місця; перечитати запити і каталог API.",
          "expectedText": "Навігація стабільна, стан і дані незмінні; cleanup власних даних підтверджений GET."
        }
      ],
      "createdAt": "2026-12-07T09:22:42.082034",
      "updatedAt": "2026-12-07T09:25:47.305898"
    },
    {
      "id": 1548,
      "testId": "TC-ECR-ROUTE-001",
      "title": "Налаштування об’єкта, погоджувачів та режиму",
      "description": "План Java/API/UI: EntityChangeRequestRoutingTest; контракт endpoint налаштувань не знайдено. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Налаштування об’єкта, погоджувачів та режиму. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automation-pending",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 649,
      "acId": "AC-06",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Налаштування об’єкта, погоджувачів та режиму",
          "expectedText": "Виконано погоджений AC-06"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:57.897458",
      "updatedAt": "2026-12-07T09:20:18.868056"
    },
    {
      "id": 1549,
      "testId": "TC-ECR-ROUTE-002",
      "title": "АБО: один погоджувач завершує запит",
      "description": "План Java/API/UI: EntityChangeRequestRoutingTest; контракт endpoint налаштувань не знайдено. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "АБО: один погоджувач завершує запит. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automation-pending",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 650,
      "acId": "AC-07",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "АБО: один погоджувач завершує запит",
          "expectedText": "Виконано погоджений AC-07"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:14:04.156171",
      "updatedAt": "2026-12-07T09:20:25.059641"
    },
    {
      "id": 1550,
      "testId": "TC-ECR-ROUTE-003",
      "title": "І: усі погодження або одна остаточна відмова",
      "description": "План Java/API/UI: EntityChangeRequestRoutingTest; контракт endpoint налаштувань не знайдено. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "І: усі погодження або одна остаточна відмова. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automation-pending",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 651,
      "acId": "AC-08",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "І: усі погодження або одна остаточна відмова",
          "expectedText": "Виконано погоджений AC-08"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:14:10.426118",
      "updatedAt": "2026-12-07T09:20:31.289534"
    },
    {
      "id": 1551,
      "testId": "TC-ECR-ROUTE-004",
      "title": "Послідовний маршрут і відмова на кожному кроці",
      "description": "План Java/API/UI: EntityChangeRequestRoutingTest; контракт endpoint налаштувань не знайдено. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Послідовний маршрут і відмова на кожному кроці. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automation-pending",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 652,
      "acId": "AC-09",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Послідовний маршрут і відмова на кожному кроці",
          "expectedText": "Виконано погоджений AC-09"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:14:16.698916",
      "updatedAt": "2026-12-07T09:20:37.534953"
    },
    {
      "id": 1552,
      "testId": "TC-ECR-ROUTE-005",
      "title": "Сповіщення, призначені погоджувачі та ізоляція локацій",
      "description": "План Java/API/UI: EntityChangeRequestRoutingTest; контракт endpoint налаштувань не знайдено. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Сповіщення, призначені погоджувачі та ізоляція локацій. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automation-pending",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 648,
      "acId": "AC-05",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Сповіщення, призначені погоджувачі та ізоляція локацій",
          "expectedText": "Виконано погоджений AC-05"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:14:22.952594",
      "updatedAt": "2026-12-07T09:20:43.781022"
    },
    {
      "id": 1537,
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
      "acceptanceCriterionId": 644,
      "acId": "AC-01",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:12:49.154784",
      "updatedAt": "2026-12-07T09:25:47.332802"
    },
    {
      "id": 1538,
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
      "acceptanceCriterionId": 644,
      "acId": "AC-01",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:12:55.434726",
      "updatedAt": "2026-12-07T09:25:47.355854"
    },
    {
      "id": 1539,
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
      "acceptanceCriterionId": 644,
      "acId": "AC-01",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:13:01.675468",
      "updatedAt": "2026-12-07T09:25:47.377606"
    },
    {
      "id": 1540,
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
      "acceptanceCriterionId": 645,
      "acId": "AC-02",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:13:07.982188",
      "updatedAt": "2026-12-07T09:25:47.400617"
    },
    {
      "id": 1541,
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
      "acceptanceCriterionId": 646,
      "acId": "AC-03",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:13:14.31908",
      "updatedAt": "2026-12-07T09:25:47.423985"
    },
    {
      "id": 1542,
      "testId": "TC-ECR-TM-006",
      "title": "Техкарта: Погодження застосовує точну пропозицію і не змінює сусіда",
      "description": "Автотест: EntityChangeRequestApiTest.techMapApplyUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Погодження застосовує точну пропозицію і не змінює сусіда. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:16:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 646,
      "acId": "AC-03",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Погодження застосовує точну пропозицію і не змінює сусіда",
          "expectedText": "Виконано погоджений AC-03"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:20.53125",
      "updatedAt": "2026-12-07T09:25:47.44546"
    },
    {
      "id": 1543,
      "testId": "TC-ECR-TM-007",
      "title": "Техкарта: Порожні причини редагування та відмови не приймаються",
      "description": "Автотест: EntityChangeRequestApiTest.techMapRequiredReasons. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Порожні причини редагування та відмови не приймаються. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:17:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 647,
      "acId": "AC-04",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Порожні причини редагування та відмови не приймаються",
          "expectedText": "Виконано погоджений AC-04"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:26.766965",
      "updatedAt": "2026-12-07T09:25:47.46908"
    },
    {
      "id": 1544,
      "testId": "TC-ECR-TM-008",
      "title": "Техкарта: Одночасні погодження і відмова: один фінальний результат",
      "description": "Автотест: EntityChangeRequestApiTest.techMapConcurrentDecision. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Одночасні погодження і відмова: один фінальний результат. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:16:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 653,
      "acId": "AC-10",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Одночасні погодження і відмова: один фінальний результат",
          "expectedText": "Виконано погоджений AC-10"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:32.981709",
      "updatedAt": "2026-12-07T09:25:47.492532"
    },
    {
      "id": 1545,
      "testId": "TC-ECR-TM-009",
      "title": "Техкарта: Анонімний користувач не читає й не погоджує запит",
      "description": "Автотест: EntityChangeRequestApiTest.techMapAnonymousAccess. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Анонімний користувач не читає й не погоджує запит. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:15:44",
      "executionStatusComment": null,
      "acceptanceCriterionId": 648,
      "acId": "AC-05",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: Анонімний користувач не читає й не погоджує запит",
          "expectedText": "Виконано погоджений AC-05"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:39.197345",
      "updatedAt": "2026-12-07T09:25:47.513574"
    },
    {
      "id": 1546,
      "testId": "TC-ECR-TM-010",
      "title": "Техкарта: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
      "description": "Автотест: EntityChangeRequestApiTest.techMapScopedReaderCannotDecide. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Дві незалежні динамічні батьківські/дочірні локації. ADMIN готує два запити. Новий актор має лише resource.suggest або tech-map.suggest (read/create запитів): LOCATION дочірньої або SUBTREE батьківської локації; resource.manage/tech-map.update/tech-map.edit-locked відсутні.",
      "testData": null,
      "expectedResult": "Власні GET/list — 200; чужі GET/list, змішаний список та APPLY/REJECT власного і чужого запитів — 403. Обидва запити, джерела й контрольні сусіди незмінні. Власні користувач і локації деактивовані з повторним GET.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ECR-TM-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:22:27",
      "executionStatusComment": null,
      "acceptanceCriterionId": 648,
      "acId": "AC-05",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Виконати окремо для LOCATION і SUBTREE: створити незалежні запити, видати scoped suggest без прав рішення, прогріти сесію читача.",
          "expectedText": "Ефективні права підтверджено; власний запит і список читаються, чужі та змішаний список повертають 403."
        },
        {
          "stepOrder": 2,
          "actionText": "Тим самим читачем відправити валідні APPLY/REJECT для обох запитів; повторно прочитати всі дані як ADMIN; cleanup.",
          "expectedText": "Усі рішення — 403; snapshot обох запитів, джерел і сусідів не змінено; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:45.42857",
      "updatedAt": "2026-12-07T09:27:15.46176"
    },
    {
      "id": 1547,
      "testId": "TC-ECR-TM-UI-001",
      "title": "Техкарта: порівняння, причина та відмова реальними UI-діями",
      "description": "Автотест: EntityChangeRequestUiTest.techMapComparisonAndRejection. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: порівняння, причина та відмова реальними UI-діями. Збереження перевірено GET; сторонні сутності незмінні.",
      "tags": "entity-change,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-TM-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-07T11:19:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 647,
      "acId": "AC-04",
      "featureDbId": 140,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Техкарта: порівняння, причина та відмова реальними UI-діями",
          "expectedText": "Виконано погоджений AC-04"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:51.646656",
      "updatedAt": "2026-12-07T09:25:47.562587"
    }
  ]
}
```
