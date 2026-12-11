# stage-before

```json
{
  "feature": {
    "id": 193,
    "featureId": "REQ-ENTITY-CHANGE",
    "title": "Запити на створення та редагування ресурсів і техкарт",
    "description": "Погоджений бізнес-контракт, включно з блокуванням чинної версії та режимами АБО/І/порядок.",
    "documentation": "# REQ-ENTITY-CHANGE — Запити на створення та редагування\n\nДжерело: опис користувача та уточнення від 24.11.2026. ERP: dev.\nСутності: ресурс і технологічна карта. Реалізація не змінює цей контракт.\n\n## Критерії приймання\n\n- **AC-01. Новий об’єкт.** Після подання запиту новий об’єкт уже існує у стані «Не затверджено». Він недоступний для вибору в операціях. Погодження робить його доступним; відмова видаляє новий об’єкт.\n- **AC-02. Очікування редагування.** Запит зберігає чинні дані й запропоновані зміни окремо. Об’єкт має стан «Не затверджено» та повністю недоступний для операцій до рішення, включно з чинною версією. Це явно підтверджено користувачем.\n- **AC-03. Рішення про редагування.** Погодження застосовує запропоновані зміни; відмова з обов’язковою причиною відновлює попередні дані та стан. Сусідні об’єкти не змінюються.\n- **AC-04. Причина та порівняння.** Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.\n- **AC-05. Відповідальні й доступ.** Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.\n- **AC-06. Налаштування.** Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.\n- **AC-07. АБО.** Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.\n- **AC-08. І.** До погодження всіх учасників об’єкт залишається незатвердженим; одна відмова завершує весь запит та відновлює попередній стан / видаляє новий об’єкт.\n- **AC-09. Порядок.** Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.\n- **AC-10. Атомарність.** Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.\n\n## Межі та питання\n\nНе погоджено: цільовий стан при погодженні редагування архівного об’єкта; зміна маршруту для відкритого запиту; самопогодження автора. Ці очікування не вигадуються.\n\nПлан автоматизації: `EntityChangeRequestApiTest` (API, повторне GET, ізоляція, конкурентні рішення), `EntityChangeRequestUiTest` (реальні дії на екрані порівняння). AC-06…09 потребують фактичного API/екрана налаштувань. За його відсутності кейси мають DRAFT та явну причину незавершеної автоматизації; це не виконане покриття і не фінальний manual-сценарій.\n\n## AC-11 — Клікабельний рядок запиту на ресурси\n\nЗапити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.\n",
    "module": "ENTITY",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 967,
        "acId": "AC-01",
        "text": "AC-01. Новий об’єкт. Після подання запиту новий об’єкт уже існує у стані «Не затверджено». Він недоступний для вибору в операціях. Погодження робить його доступним; відмова видаляє новий об’єкт.",
        "featureDbId": 193,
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
        "id": 968,
        "acId": "AC-02",
        "text": "AC-02. Очікування редагування. Запит зберігає чинні дані й запропоновані зміни окремо. Об’єкт має стан «Не затверджено» та повністю недоступний для операцій до рішення, включно з чинною версією. Це явно підтверджено користувачем.",
        "featureDbId": 193,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-004",
          "TC-ECR-TM-004"
        ]
      },
      {
        "id": 969,
        "acId": "AC-03",
        "text": "AC-03. Рішення про редагування. Погодження застосовує запропоновані зміни; відмова з обов’язковою причиною відновлює попередні дані та стан. Сусідні об’єкти не змінюються.",
        "featureDbId": 193,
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
        "id": 970,
        "acId": "AC-04",
        "text": "AC-04. Причина та порівняння. Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.",
        "featureDbId": 193,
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
        "id": 971,
        "acId": "AC-05",
        "text": "AC-05. Відповідальні й доступ. Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.",
        "featureDbId": 193,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-009",
          "TC-ECR-ROUTE-005",
          "TC-ECR-TM-009"
        ]
      },
      {
        "id": 972,
        "acId": "AC-06",
        "text": "AC-06. Налаштування. Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.",
        "featureDbId": 193,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-001"
        ]
      },
      {
        "id": 973,
        "acId": "AC-07",
        "text": "AC-07. АБО. Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.",
        "featureDbId": 193,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-002"
        ]
      },
      {
        "id": 974,
        "acId": "AC-08",
        "text": "AC-08. І. До погодження всіх учасників об’єкт залишається незатвердженим; одна відмова завершує весь запит та відновлює попередній стан / видаляє новий об’єкт.",
        "featureDbId": 193,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-003"
        ]
      },
      {
        "id": 975,
        "acId": "AC-09",
        "text": "AC-09. Порядок. Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.",
        "featureDbId": 193,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-ROUTE-004"
        ]
      },
      {
        "id": 976,
        "acId": "AC-10",
        "text": "AC-10. Атомарність. Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.",
        "featureDbId": 193,
        "featureId": "REQ-ENTITY-CHANGE",
        "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
        "testIds": [
          "TC-ECR-RES-008",
          "TC-ECR-TM-008"
        ]
      },
      {
        "id": 1040,
        "acId": "AC-11",
        "text": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
        "featureDbId": 193,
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
      "id": 2348,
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
      "id": 2349,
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
      "id": 2350,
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
      "id": 2351,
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
      "id": 2352,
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
      "id": 2353,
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
      "id": 2354,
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
      "id": 2355,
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
      "id": 2356,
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
      "id": 2357,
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
      "id": 2480,
      "testId": "TC-ECR-RES-UI-002",
      "title": "Відкриті запити: кожна комірка та вільне місце рядка",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-11",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2481,
      "testId": "TC-ECR-RES-UI-003",
      "title": "Закриті запити: кожна комірка та вільне місце рядка",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-11",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2482,
      "testId": "TC-ECR-RES-UI-004",
      "title": "Два сусідні запити: правильний запис та посилання ресурсу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-11",
      "featureId": "REQ-ENTITY-CHANGE"
    },
    {
      "id": 2368,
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
      "id": 2369,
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
      "id": 2370,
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
      "id": 2371,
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
      "id": 2372,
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
      "id": 2358,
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
      "id": 2359,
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
      "id": 2360,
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
      "id": 2361,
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
      "id": 2362,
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
      "id": 2363,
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
      "id": 2364,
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
      "id": 2365,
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
      "id": 2366,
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
      "id": 2367,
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
