# TCM contract readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 196,
    "featureId": "REQ-ENTITY-CHANGE",
    "title": "Запити на створення та редагування ресурсів і техкарт",
    "description": "Погоджений бізнес-контракт, включно з блокуванням чинної версії та режимами АБО/І/порядок.",
    "documentation": "# REQ-ENTITY-CHANGE — Запити на створення та редагування\n\nДжерело: опис користувача та уточнення від 24.11.2026. ERP: dev.\nСутності: ресурс і технологічна карта. Реалізація не змінює цей контракт.\n\nПовторна перевірка за тим самим описом користувача: 07.12.2026. Очікування\nAC-01…10 збережено; AC-11 залишається погодженою суміжною регресією.\n\n## Критерії приймання\n\n- **AC-01. Новий об’єкт.** Після подання запиту новий об’єкт уже існує у стані «Не затверджено». Він недоступний для вибору в операціях. Погодження робить його доступним; відмова видаляє новий об’єкт.\n- **AC-02. Очікування редагування.** Запит зберігає чинні дані й запропоновані зміни окремо. Об’єкт має стан «Не затверджено» та повністю недоступний для операцій до рішення, включно з чинною версією. Це явно підтверджено користувачем.\n- **AC-03. Рішення про редагування.** Погодження застосовує запропоновані зміни; відмова з обов’язковою причиною відновлює попередні дані та стан. Сусідні об’єкти не змінюються.\n- **AC-04. Причина та порівняння.** Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.\n- **AC-05. Відповідальні й доступ.** Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.\n- **AC-06. Налаштування.** Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.\n- **AC-07. АБО.** Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.\n- **AC-08. І.** До погодження всіх учасників об’єкт залишається незатвердженим; одна відмова завершує весь запит та відновлює попередній стан / видаляє новий об’єкт.\n- **AC-09. Порядок.** Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.\n- **AC-10. Атомарність.** Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.\n- **AC-11. Клікабельний рядок запиту на ресурси.** У `/resource-requests` клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог. Уточнення користувача від 25.11.2026; покриття — [REQ-RESOURCE-REQUEST-ROW](REQ-RESOURCE-REQUEST-ROW.md).\n\n## Межі та питання\n\nНе погоджено: цільовий стан при погодженні редагування архівного об’єкта; зміна маршруту для відкритого запиту; самопогодження автора. Ці очікування не вигадуються.\n\nПлан автоматизації: `EntityChangeRequestApiTest` (API, повторне GET, ізоляція, конкурентні рішення), `EntityChangeRequestUiTest` (реальні дії на екрані порівняння). AC-06…09 потребують фактичного API/екрана налаштувань. За його відсутності кейси мають DRAFT та явну причину незавершеної автоматизації; це не виконане покриття і не фінальний manual-сценарій.\n\nДодаткове покриття AC-05: `TC-ECR-RES-010` / `TC-ECR-TM-010` →\n`EntityChangeRequestApiTest#resourceScopedReaderCannotDecide` /\n`#techMapScopedReaderCannotDecide`. Окремі виконання для LOCATION та SUBTREE:\nчитання власного запиту і списку; заборона чужого GET, чужого й змішаного\nсписків та APPLY/REJECT обох запитів. Актор має лише scoped `resource.suggest`\nабо `tech-map.suggest` (пакет читання/створення запитів) на динамічну\nлокацію без прав рішення; після відмов повторно читаються обидва запити, обидва джерела та\nконтрольні сусіди. Це не доводить призначення погоджувачів або доставку\nсповіщень. `TC-ECR-RES/TM-007` також перевіряє null-причину відмови та\nнезмінність повного snapshot запиту після кожного невалідного рішення.\n",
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
        "text": "AC-11. Клікабельний рядок запиту на ресурси. У `/resource-requests` клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог. Уточнення користувача від 25.11.2026; покриття — [REQ-RESOURCE-REQUEST-ROW](REQ-RESOURCE-REQUEST-ROW.md).",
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
  "cases": [
    {
      "id": 2416,
      "testId": "TC-ECR-RES-001",
      "title": "Ресурс: Новий об’єкт існує до рішення і недоступний для операцій",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2417,
      "testId": "TC-ECR-RES-002",
      "title": "Ресурс: Відмова видаляє новий об’єкт",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2418,
      "testId": "TC-ECR-RES-003",
      "title": "Ресурс: Погодження створення з повторним читанням та ізоляцією",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2419,
      "testId": "TC-ECR-RES-004",
      "title": "Ресурс: Чинні дані збережено, об’єкт недоступний до рішення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-02",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2420,
      "testId": "TC-ECR-RES-005",
      "title": "Ресурс: Відмова з причиною відновлює попередній стан",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2421,
      "testId": "TC-ECR-RES-006",
      "title": "Ресурс: Погодження застосовує точну пропозицію і не змінює сусіда",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2422,
      "testId": "TC-ECR-RES-007",
      "title": "Ресурс: Порожні причини редагування та відмови не приймаються",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2423,
      "testId": "TC-ECR-RES-008",
      "title": "Ресурс: Одночасні погодження і відмова: один фінальний результат",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2424,
      "testId": "TC-ECR-RES-009",
      "title": "Ресурс: Анонімний користувач не читає й не погоджує запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2672,
      "testId": "TC-ECR-RES-010",
      "title": "Ресурс: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2425,
      "testId": "TC-ECR-RES-UI-001",
      "title": "Ресурс: порівняння, причина та відмова реальними UI-діями",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2550,
      "testId": "TC-ECR-RES-UI-002",
      "title": "Відкриті запити: кожна комірка та вільне місце рядка",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2551,
      "testId": "TC-ECR-RES-UI-003",
      "title": "Закриті запити: кожна комірка та вільне місце рядка",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2552,
      "testId": "TC-ECR-RES-UI-004",
      "title": "Два сусідні запити: правильний запис та посилання ресурсу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2436,
      "testId": "TC-ECR-ROUTE-001",
      "title": "Налаштування об’єкта, погоджувачів та режиму",
      "status": "DRAFT",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-06",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2437,
      "testId": "TC-ECR-ROUTE-002",
      "title": "АБО: один погоджувач завершує запит",
      "status": "DRAFT",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-07",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2438,
      "testId": "TC-ECR-ROUTE-003",
      "title": "І: усі погодження або одна остаточна відмова",
      "status": "DRAFT",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-08",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2439,
      "testId": "TC-ECR-ROUTE-004",
      "title": "Послідовний маршрут і відмова на кожному кроці",
      "status": "DRAFT",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-09",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2440,
      "testId": "TC-ECR-ROUTE-005",
      "title": "Сповіщення, призначені погоджувачі та ізоляція локацій",
      "status": "DRAFT",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2426,
      "testId": "TC-ECR-TM-001",
      "title": "Техкарта: Новий об’єкт існує до рішення і недоступний для операцій",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2427,
      "testId": "TC-ECR-TM-002",
      "title": "Техкарта: Відмова видаляє новий об’єкт",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2428,
      "testId": "TC-ECR-TM-003",
      "title": "Техкарта: Погодження створення з повторним читанням та ізоляцією",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2429,
      "testId": "TC-ECR-TM-004",
      "title": "Техкарта: Чинні дані збережено, об’єкт недоступний до рішення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-02",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2430,
      "testId": "TC-ECR-TM-005",
      "title": "Техкарта: Відмова з причиною відновлює попередній стан",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2431,
      "testId": "TC-ECR-TM-006",
      "title": "Техкарта: Погодження застосовує точну пропозицію і не змінює сусіда",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2432,
      "testId": "TC-ECR-TM-007",
      "title": "Техкарта: Порожні причини редагування та відмови не приймаються",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2433,
      "testId": "TC-ECR-TM-008",
      "title": "Техкарта: Одночасні погодження і відмова: один фінальний результат",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2434,
      "testId": "TC-ECR-TM-009",
      "title": "Техкарта: Анонімний користувач не читає й не погоджує запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2673,
      "testId": "TC-ECR-TM-010",
      "title": "Техкарта: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2435,
      "testId": "TC-ECR-TM-UI-001",
      "title": "Техкарта: порівняння, причина та відмова реальними UI-діями",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-ENTITY-CHANGE"
    }
  ]
}
```
