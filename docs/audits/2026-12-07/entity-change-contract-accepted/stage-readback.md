# TCM: accepted contract verified

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 140,
    "featureId": "REQ-ENTITY-CHANGE",
    "title": "Запити на створення та редагування ресурсів і техкарт",
    "description": "Редакція 07.12.2026: CREATE створює об’єкт після погодження; UPDATE зберігає доступність чинної версії. Режими АБО/І/порядок залишаються вимогами.",
    "documentation": "# REQ-ENTITY-CHANGE — Запити на створення та редагування\n\nДжерело: опис користувача, уточнення від 24.11.2026 та нове погодження від 07.12.2026. ERP: dev.\nСутності: ресурс і технологічна карта. Реалізація не змінює цей контракт.\n\nПісля розбору результатів 07.12.2026 користувач погодив фактичну поведінку\nCREATE/UPDATE як норму. Ця редакція замінює попередні очікування щодо\nстворення об’єкта до рішення та блокування чинної версії. AC-11 залишається\nпогодженою суміжною регресією.\n\n## Критерії приймання\n\n- **AC-01. Новий об’єкт.** Подання CREATE створює запит із запропонованими даними у статусі NEW. До погодження каталожний ресурс або техкарта не створюється, посилання resourceId/techMapId у CREATE-запиті відсутнє (null), запропонований об’єкт недоступний для вибору. Погодження створює об’єкт, записує його ID у запит, завершує запит як APPLIED та робить об’єкт доступним за звичайними правилами. Відмова з причиною завершує запит як REJECTED; об’єкт не створюється, видалення каталожного об’єкта не потрібне. Контрольні об’єкти незмінні.\n- **AC-02. Очікування редагування.** UPDATE-запит у статусі NEW зберігає чинні дані й запропоновані зміни окремо. До рішення чинний об’єкт зберігає свої дані, стан і доступність; активний ресурс залишається в autocomplete, активна техкарта — в активному списку. Сам запит не блокує чинну версію для вибору й операцій. Права та звичайні обмеження операцій зберігаються; запропоновані зміни до погодження не застосовуються.\n- **AC-03. Рішення про редагування.** Погодження застосовує запропоновані зміни та завершує запит як APPLIED. Відмова з обов’язковою причиною завершує запит як REJECTED, залишаючи чинні дані, стан і доступність об’єкта без змін; відновлення після тимчасового блокування не потрібне. Сусідні об’єкти не змінюються.\n- **AC-04. Причина та порівняння.** Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.\n- **AC-05. Відповідальні й доступ.** Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.\n- **AC-06. Налаштування.** Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.\n- **AC-07. АБО.** Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.\n- **AC-08. І.** До погодження всіх учасників запит очікує рішення: для CREATE каталожний об’єкт ще не створений, для UPDATE чинна версія зберігає дані, стан і доступність. Після всіх погоджень створення або зміни застосовуються один раз. Одна відмова завершує весь запит; CREATE не створює об’єкта, UPDATE залишає чинний об’єкт без змін.\n- **AC-09. Порядок.** Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.\n- **AC-10. Атомарність.** Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.\n- **AC-11. Клікабельний рядок запиту на ресурси.** У `/resource-requests` клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог. Уточнення користувача від 25.11.2026; покриття — [REQ-RESOURCE-REQUEST-ROW](REQ-RESOURCE-REQUEST-ROW.md).\n\n## Межі та питання\n\nСтатус очікування погодження належить запиту. Окремий третій стан\n«Не затверджено» для каталожного об’єкта та блокування чинної версії\nцією редакцією не вимагаються.\n\nНе погоджено: цільовий стан при погодженні редагування архівного об’єкта; зміна маршруту для відкритого запиту; самопогодження автора. Ці очікування не вигадуються.\n\nПлан автоматизації: `EntityChangeRequestApiTest` (API, повторне GET, ізоляція, конкурентні рішення), `EntityChangeRequestUiTest` (реальні дії на екрані порівняння). AC-06…09 потребують фактичного API/екрана налаштувань. За його відсутності кейси мають DRAFT та явну причину незавершеної автоматизації; це не виконане покриття і не фінальний manual-сценарій.\n\nДодаткове покриття AC-05: `TC-ECR-RES-010` / `TC-ECR-TM-010` →\n`EntityChangeRequestApiTest#resourceScopedReaderCannotDecide` /\n`#techMapScopedReaderCannotDecide`. Окремі виконання для LOCATION та SUBTREE:\nчитання власного запиту і списку; заборона чужого GET, чужого й змішаного\nсписків та APPLY/REJECT обох запитів. Актор має лише scoped `resource.suggest`\nабо `tech-map.suggest` (пакет читання/створення запитів) на динамічну\nлокацію без прав рішення; після відмов повторно читаються обидва запити, обидва джерела та\nконтрольні сусіди. Це не доводить призначення погоджувачів або доставку\nсповіщень. `TC-ECR-RES/TM-007` також перевіряє null-причину відмови та\nнезмінність повного snapshot запиту після кожного невалідного рішення.\n\n## Історія погодження та результати\n\n- До уточнення 07.12.2026 AC-01 вимагав існування нового об’єкта до рішення,\n  AC-02 — блокування чинної версії, AC-03/08 — пов’язане відновлення або видалення.\n- 07.12.2026 після детального розбору шести FAIL користувач повідомив:\n  «вважаємо за норму цю поведінку - внеси зміни в документацію».\n  Погоджено створення каталожного об’єкта після рішення та збереження\n  доступності чинної версії під час очікування редагування.\n- Історичні FAIL `TC-ECR-RES/TM-001,002,004` залишаються результатами\n  виконання за попереднім контрактом. Описані ними дві розбіжності більше\n  не кваліфікуються як дефекти за новою редакцією. Новий PASS цим не заявляється.\n- Цей запит обмежений документацією: Java-асерти цих шести кейсів ще\n  перевіряють попередній контракт і потребують окремого оновлення та ретесту.\n  Наявні automation links не доводять покриття нових очікувань.\n- [Рішення про зміну контракту](audits/2026-12-07/entity-change-contract-accepted/decision.md),\n  [історичний прогін](audits/2026-12-07/entity-change-20261207-r1/report.md).\n\n## AC-11 — Клікабельний рядок запиту на ресурси\n\nЗапити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.\n",
    "module": "ENTITY",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 644,
        "acId": "AC-01",
        "text": "AC-01. Новий об’єкт. Подання CREATE створює запит із запропонованими даними у статусі NEW. До погодження каталожний ресурс або техкарта не створюється, посилання resourceId/techMapId у CREATE-запиті відсутнє (null), запропонований об’єкт недоступний для вибору. Погодження створює об’єкт, записує його ID у запит, завершує запит як APPLIED та робить об’єкт доступним за звичайними правилами. Відмова з причиною завершує запит як REJECTED; об’єкт не створюється, видалення каталожного об’єкта не потрібне. Контрольні об’єкти незмінні.",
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
        "text": "AC-02. Очікування редагування. UPDATE-запит у статусі NEW зберігає чинні дані й запропоновані зміни окремо. До рішення чинний об’єкт зберігає свої дані, стан і доступність; активний ресурс залишається в autocomplete, активна техкарта — в активному списку. Сам запит не блокує чинну версію для вибору й операцій. Права та звичайні обмеження операцій зберігаються; запропоновані зміни до погодження не застосовуються.",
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
        "text": "AC-03. Рішення про редагування. Погодження застосовує запропоновані зміни та завершує запит як APPLIED. Відмова з обов’язковою причиною завершує запит як REJECTED, залишаючи чинні дані, стан і доступність об’єкта без змін; відновлення після тимчасового блокування не потрібне. Сусідні об’єкти не змінюються.",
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
        "text": "AC-08. І. До погодження всіх учасників запит очікує рішення: для CREATE каталожний об’єкт ще не створений, для UPDATE чинна версія зберігає дані, стан і доступність. Після всіх погоджень створення або зміни застосовуються один раз. Одна відмова завершує весь запит; CREATE не створює об’єкта, UPDATE залишає чинний об’єкт без змін.",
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
  "cases": [
    {
      "id": 1526,
      "testId": "TC-ECR-RES-001",
      "title": "Ресурс: До погодження існує лише CREATE-запит, каталожний об’єкт не створений",
      "description": "Автотест: EntityChangeRequestApiTest.resourcePendingCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC. Редакція контракту від 07.12.2026 погоджена користувачем. Java-асерт цього методу ще перевіряє попередній контракт; потрібні окреме оновлення та ретест. Історичний FAIL не переписується на PASS і більше не є доказом дефекту за новою редакцією.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "CREATE-запит NEW зберігає proposal; resourceId/techMapId=null. Точний пошук каталогу до рішення повертає 0 об’єктів; контрольний об’єкт незмінний.",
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
          "actionText": "Ресурс: До погодження існує лише CREATE-запит, каталожний об’єкт не створений",
          "expectedText": "CREATE-запит NEW зберігає proposal; resourceId/techMapId=null. Точний пошук каталогу до рішення повертає 0 об’єктів; контрольний об’єкт незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати запит, точний каталог і контрольний об’єкт; виконати cleanup власних даних.",
          "expectedText": "Нова редакція AC виконана, контрольні дані незмінні, cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:11:40.067447",
      "updatedAt": "2026-12-07T10:14:30.866268"
    },
    {
      "id": 1527,
      "testId": "TC-ECR-RES-002",
      "title": "Ресурс: Відмова завершує CREATE-запит без створення каталожного об’єкта",
      "description": "Автотест: EntityChangeRequestApiTest.resourceRejectCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC. Редакція контракту від 07.12.2026 погоджена користувачем. Java-асерт цього методу ще перевіряє попередній контракт; потрібні окреме оновлення та ретест. Історичний FAIL не переписується на PASS і більше не є доказом дефекту за новою редакцією.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "До відмови каталожний об’єкт відсутній. Відмова з причиною повертає REJECTED; причина збережена, об’єкт відсутній і після рішення, контрольний об’єкт незмінний.",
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
          "actionText": "Ресурс: Відмова завершує CREATE-запит без створення каталожного об’єкта",
          "expectedText": "До відмови каталожний об’єкт відсутній. Відмова з причиною повертає REJECTED; причина збережена, об’єкт відсутній і після рішення, контрольний об’єкт незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати запит, точний каталог і контрольний об’єкт; виконати cleanup власних даних.",
          "expectedText": "Нова редакція AC виконана, контрольні дані незмінні, cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:11:46.346842",
      "updatedAt": "2026-12-07T10:14:35.0632"
    },
    {
      "id": 1528,
      "testId": "TC-ECR-RES-003",
      "title": "Ресурс: Погодження створює об’єкт із повторним читанням та ізоляцією",
      "description": "Автотест: EntityChangeRequestApiTest.resourceApplyCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Погодження створює об’єкт із повторним читанням та ізоляцією. Збереження перевірено GET; сторонні сутності незмінні.",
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
          "actionText": "Ресурс: Погодження створює об’єкт із повторним читанням та ізоляцією",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:11:52.580178",
      "updatedAt": "2026-12-07T10:14:39.231614"
    },
    {
      "id": 1529,
      "testId": "TC-ECR-RES-004",
      "title": "Ресурс: Чинні дані, стан і доступність збережено до рішення",
      "description": "Автотест: EntityChangeRequestApiTest.resourcePendingUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC. Редакція контракту від 07.12.2026 погоджена користувачем. Java-асерт цього методу ще перевіряє попередній контракт; потрібні окреме оновлення та ретест. Історичний FAIL не переписується на PASS і більше не є доказом дефекту за новою редакцією.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "UPDATE-запит NEW містить окремі base/proposed, автора й diff. Чинні дані та стан незмінні; ID активного ресурсу присутній в autocomplete, ID активної техкарти — в активному списку. Контрольний об’єкт незмінний.",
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
          "actionText": "Ресурс: Чинні дані, стан і доступність збережено до рішення",
          "expectedText": "UPDATE-запит NEW містить окремі base/proposed, автора й diff. Чинні дані та стан незмінні; ID активного ресурсу присутній в autocomplete, ID активної техкарти — в активному списку. Контрольний об’єкт незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати запит, точний каталог і контрольний об’єкт; виконати cleanup власних даних.",
          "expectedText": "Нова редакція AC виконана, контрольні дані незмінні, cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:11:58.785336",
      "updatedAt": "2026-12-07T10:14:43.388552"
    },
    {
      "id": 1530,
      "testId": "TC-ECR-RES-005",
      "title": "Ресурс: Відмова з причиною залишає чинні дані, стан і доступність без змін",
      "description": "Автотест: EntityChangeRequestApiTest.resourceRejectUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Ресурс: Відмова з причиною залишає чинні дані, стан і доступність без змін. Збереження перевірено GET; сторонні сутності незмінні.",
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
          "actionText": "Ресурс: Відмова з причиною залишає чинні дані, стан і доступність без змін",
          "expectedText": "Виконано погоджений AC-03"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:05.065771",
      "updatedAt": "2026-12-07T10:14:47.568304"
    },
    {
      "id": 1537,
      "testId": "TC-ECR-TM-001",
      "title": "Техкарта: До погодження існує лише CREATE-запит, каталожний об’єкт не створений",
      "description": "Автотест: EntityChangeRequestApiTest.techMapPendingCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC. Редакція контракту від 07.12.2026 погоджена користувачем. Java-асерт цього методу ще перевіряє попередній контракт; потрібні окреме оновлення та ретест. Історичний FAIL не переписується на PASS і більше не є доказом дефекту за новою редакцією.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "CREATE-запит NEW зберігає proposal; resourceId/techMapId=null. Точний пошук каталогу до рішення повертає 0 об’єктів; контрольний об’єкт незмінний.",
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
          "actionText": "Техкарта: До погодження існує лише CREATE-запит, каталожний об’єкт не створений",
          "expectedText": "CREATE-запит NEW зберігає proposal; resourceId/techMapId=null. Точний пошук каталогу до рішення повертає 0 об’єктів; контрольний об’єкт незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати запит, точний каталог і контрольний об’єкт; виконати cleanup власних даних.",
          "expectedText": "Нова редакція AC виконана, контрольні дані незмінні, cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:49.154784",
      "updatedAt": "2026-12-07T10:14:51.731262"
    },
    {
      "id": 1538,
      "testId": "TC-ECR-TM-002",
      "title": "Техкарта: Відмова завершує CREATE-запит без створення каталожного об’єкта",
      "description": "Автотест: EntityChangeRequestApiTest.techMapRejectCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC. Редакція контракту від 07.12.2026 погоджена користувачем. Java-асерт цього методу ще перевіряє попередній контракт; потрібні окреме оновлення та ретест. Історичний FAIL не переписується на PASS і більше не є доказом дефекту за новою редакцією.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "До відмови каталожний об’єкт відсутній. Відмова з причиною повертає REJECTED; причина збережена, об’єкт відсутній і після рішення, контрольний об’єкт незмінний.",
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
          "actionText": "Техкарта: Відмова завершує CREATE-запит без створення каталожного об’єкта",
          "expectedText": "До відмови каталожний об’єкт відсутній. Відмова з причиною повертає REJECTED; причина збережена, об’єкт відсутній і після рішення, контрольний об’єкт незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати запит, точний каталог і контрольний об’єкт; виконати cleanup власних даних.",
          "expectedText": "Нова редакція AC виконана, контрольні дані незмінні, cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:12:55.434726",
      "updatedAt": "2026-12-07T10:14:55.881195"
    },
    {
      "id": 1539,
      "testId": "TC-ECR-TM-003",
      "title": "Техкарта: Погодження створює об’єкт із повторним читанням та ізоляцією",
      "description": "Автотест: EntityChangeRequestApiTest.techMapApplyCreate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Погодження створює об’єкт із повторним читанням та ізоляцією. Збереження перевірено GET; сторонні сутності незмінні.",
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
          "actionText": "Техкарта: Погодження створює об’єкт із повторним читанням та ізоляцією",
          "expectedText": "Виконано погоджений AC-01"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:01.675468",
      "updatedAt": "2026-12-07T10:15:00.059925"
    },
    {
      "id": 1540,
      "testId": "TC-ECR-TM-004",
      "title": "Техкарта: Чинні дані, стан і доступність збережено до рішення",
      "description": "Автотест: EntityChangeRequestApiTest.techMapPendingUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC. Редакція контракту від 07.12.2026 погоджена користувачем. Java-асерт цього методу ще перевіряє попередній контракт; потрібні окреме оновлення та ретест. Історичний FAIL не переписується на PASS і більше не є доказом дефекту за новою редакцією.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "UPDATE-запит NEW містить окремі base/proposed, автора й diff. Чинні дані та стан незмінні; ID активного ресурсу присутній в autocomplete, ID активної техкарти — в активному списку. Контрольний об’єкт незмінний.",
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
          "actionText": "Техкарта: Чинні дані, стан і доступність збережено до рішення",
          "expectedText": "UPDATE-запит NEW містить окремі base/proposed, автора й diff. Чинні дані та стан незмінні; ID активного ресурсу присутній в autocomplete, ID активної техкарти — в активному списку. Контрольний об’єкт незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати запит, точний каталог і контрольний об’єкт; виконати cleanup власних даних.",
          "expectedText": "Нова редакція AC виконана, контрольні дані незмінні, cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:07.982188",
      "updatedAt": "2026-12-07T10:15:04.217679"
    },
    {
      "id": 1541,
      "testId": "TC-ECR-TM-005",
      "title": "Техкарта: Відмова з причиною залишає чинні дані, стан і доступність без змін",
      "description": "Автотест: EntityChangeRequestApiTest.techMapRejectUpdate. Очікування — погоджені AC у docs/REQ-ENTITY-CHANGE.md; прогін не є повним покриттям AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, дані з маркером прогону; ERP dev. ADMIN готує дані.",
      "testData": null,
      "expectedResult": "Техкарта: Відмова з причиною залишає чинні дані, стан і доступність без змін. Збереження перевірено GET; сторонні сутності незмінні.",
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
          "actionText": "Техкарта: Відмова з причиною залишає чинні дані, стан і доступність без змін",
          "expectedText": "Виконано погоджений AC-03"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати сутність/запит і контрольний об’єкт; виконати cleanup.",
          "expectedText": "Точний погоджений результат, ізоляція, архівація власних даних підтверджена GET."
        }
      ],
      "createdAt": "2026-12-07T09:13:14.31908",
      "updatedAt": "2026-12-07T10:15:08.371552"
    }
  ],
  "runsUnchanged": [
    {
      "id": 185,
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
      "id": 186,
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
      "id": 187,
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
      "id": 188,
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
