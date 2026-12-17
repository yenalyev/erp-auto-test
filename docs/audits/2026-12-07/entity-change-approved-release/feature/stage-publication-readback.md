# TCM published framework run

```json
{
  "endpoint": "http://localhost:18100",
  "commit": "fae31ed3a09564f8445624a698c06e828a398eb8",
  "feature": {
    "id": 140,
    "featureId": "REQ-ENTITY-CHANGE",
    "title": "Запити на створення та редагування ресурсів і техкарт",
    "description": "Редакція 07.12.2026: CREATE створює об’єкт після погодження; UPDATE зберігає доступність чинної версії. Режими АБО/І/порядок залишаються вимогами.",
    "documentation": "# REQ-ENTITY-CHANGE — Запити на створення та редагування\n\nДжерело: опис користувача, уточнення від 24.11.2026 та нове погодження від 07.12.2026. ERP: dev.\nСутності: ресурс і технологічна карта. Реалізація не змінює цей контракт.\n\nПісля розбору результатів 07.12.2026 користувач погодив фактичну поведінку\nCREATE/UPDATE як норму. Ця редакція замінює попередні очікування щодо\nстворення об’єкта до рішення та блокування чинної версії. AC-11 залишається\nпогодженою суміжною регресією.\n\n## Критерії приймання\n\n- **AC-01. Новий об’єкт.** Подання CREATE створює запит із запропонованими даними у статусі NEW. До погодження каталожний ресурс або техкарта не створюється, посилання resourceId/techMapId у CREATE-запиті відсутнє (null), запропонований об’єкт недоступний для вибору. Погодження створює об’єкт, записує його ID у запит, завершує запит як APPLIED та робить об’єкт доступним за звичайними правилами. Відмова з причиною завершує запит як REJECTED; об’єкт не створюється, видалення каталожного об’єкта не потрібне. Контрольні об’єкти незмінні.\n- **AC-02. Очікування редагування.** UPDATE-запит у статусі NEW зберігає чинні дані й запропоновані зміни окремо. До рішення чинний об’єкт зберігає свої дані, стан і доступність; активний ресурс залишається в autocomplete, активна техкарта — в активному списку. Сам запит не блокує чинну версію для вибору й операцій. Права та звичайні обмеження операцій зберігаються; запропоновані зміни до погодження не застосовуються.\n- **AC-03. Рішення про редагування.** Погодження застосовує запропоновані зміни та завершує запит як APPLIED. Відмова з обов’язковою причиною завершує запит як REJECTED, залишаючи чинні дані, стан і доступність об’єкта без змін; відновлення після тимчасового блокування не потрібне. Сусідні об’єкти не змінюються.\n- **AC-04. Причина та порівняння.** Причина редагування обов’язкова, null/порожній/пробіли не приймаються. Відповідальний бачить автора, причину та докладне порівняння старих і нових значень. Причина відмови обов’язкова.\n- **AC-05. Відповідальні й доступ.** Запит надходить призначеним відповідальним. Непризначений користувач не погоджує/відхиляє запит; права та видимість локацій не обходяться прямим API. Анонімний користувач не читає й не змінює запити.\n- **AC-06. Налаштування.** Окремий адміністративний інтерфейс зберігає тип об’єкта (ресурс/техкарта), список погоджувачів та режим; повторне відкриття відтворює налаштування. Неадміністратор не змінює їх.\n- **AC-07. АБО.** Достатньо погодження будь-кого зі списку; об’єкт змінюється один раз.\n- **AC-08. І.** До погодження всіх учасників запит очікує рішення: для CREATE каталожний об’єкт ще не створений, для UPDATE чинна версія зберігає дані, стан і доступність. Після всіх погоджень створення або зміни застосовуються один раз. Одна відмова завершує весь запит; CREATE не створює об’єкта, UPDATE залишає чинний об’єкт без змін.\n- **AC-09. Порядок.** Погодження проходять у заданому порядку 1,2,3. Передчасне рішення наступного учасника не змінює стан. Одна відмова завершує весь запит.\n- **AC-10. Атомарність.** Конкурентні рішення та повторна відправка не створюють дублів, змішаних даних чи повторного застосування. Після завершення запиту результат не змінюється іншим рішенням. Конкурентне редагування перевіряється зі спільного snapshot.\n- **AC-11. Клікабельний рядок запиту на ресурси.** У `/resource-requests` клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог. Уточнення користувача від 25.11.2026; покриття — [AC-11 цієї фічі](http://localhost:18100/projects/1?feature=140).\n\n## Межі та питання\n\nСтатус очікування погодження належить запиту. Окремий третій стан\n«Не затверджено» для каталожного об’єкта та блокування чинної версії\nцією редакцією не вимагаються.\n\nНе погоджено: цільовий стан при погодженні редагування архівного об’єкта; зміна маршруту для відкритого запиту; самопогодження автора. Ці очікування не вигадуються.\n\nПлан автоматизації: `EntityChangeRequestApiTest` (API, повторне GET, ізоляція, конкурентні рішення), `EntityChangeRequestUiTest` (реальні дії на екрані порівняння). AC-06…09 потребують фактичного API/екрана налаштувань. За його відсутності кейси мають DRAFT та явну причину незавершеної автоматизації; це не виконане покриття і не фінальний manual-сценарій.\n\nДодаткове покриття AC-05: `TC-ECR-RES-010` / `TC-ECR-TM-010` →\n`EntityChangeRequestApiTest#resourceScopedReaderCannotDecide` /\n`#techMapScopedReaderCannotDecide`. Окремі виконання для LOCATION та SUBTREE:\nчитання власного запиту і списку; заборона чужого GET, чужого й змішаного\nсписків та APPLY/REJECT обох запитів. Актор має лише scoped `resource.suggest`\nабо `tech-map.suggest` (пакет читання/створення запитів) на динамічну\nлокацію без прав рішення; після відмов повторно читаються обидва запити, обидва джерела та\nконтрольні сусіди. Це не доводить призначення погоджувачів або доставку\nсповіщень. `TC-ECR-RES/TM-007` також перевіряє null-причину відмови та\nнезмінність повного snapshot запиту після кожного невалідного рішення.\n\n## Історія погодження та результати\n\n- До уточнення 07.12.2026 AC-01 вимагав існування нового об’єкта до рішення,\n  AC-02 — блокування чинної версії, AC-03/08 — пов’язане відновлення або видалення.\n- 07.12.2026 після детального розбору шести FAIL користувач повідомив:\n  «вважаємо за норму цю поведінку - внеси зміни в документацію».\n  Погоджено створення каталожного об’єкта після рішення та збереження\n  доступності чинної версії під час очікування редагування.\n- Історичні FAIL `TC-ECR-RES/TM-001,002,004` залишаються результатами\n  виконання за попереднім контрактом. Описані ними дві розбіжності більше\n  не кваліфікуються як дефекти за новою редакцією. Новий PASS цим не заявляється.\n- Після окремого запиту на публікацію у фреймворк асерти шести кейсів\n  RES/TM-001,002,004 узгоджено з редакцією 07.12.2026.\n  Новий dev-прогін: **30 PASS / 0 FAIL / 0 SKIP**, 25 унікальних TC;\n  configuration failures 0, cleanup 30 PASS. Framework: **220 PASS**.\n  Код: [fae31ed3](https://github.com/yenalyev/erp-auto-test/commit/fae31ed3a09564f8445624a698c06e828a398eb8).\n  Результати: [прогін 189](http://localhost:18100/test-runs/189).\n  Маршрути АБО/І/за порядком, призначення відповідальних і сповіщення\n  залишаються окремим невиконаним scope; повне покриття фічі не заявляється.\n- Історія до зміни контракту: [прогін 186](http://localhost:18100/test-runs/186). Статуси історичного виконання збережені.\n\n## AC-11 — Клікабельний рядок запиту на ресурси\n\nЗапити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.\n",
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
  "execution": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 189,
      "name": "AUTO Запити на створення/редагування — dev — entity-change-approved-dev-20261207-r1",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 45,
      "testPlanName": "AUTO TP REQ-ENTITY-CHANGE",
      "startedAt": "2026-12-07T10:38:05.032409",
      "completedAt": "2026-12-07T10:38:05.652112",
      "createdAt": "2026-12-07T10:38:05.03269",
      "items": [
        {
          "id": 17186,
          "testId": "TC-ECR-RES-001",
          "title": "Ресурс: До погодження існує лише CREATE-запит, каталожний об’єкт не створений",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-001",
          "executedAt": "2026-12-07T12:22:03"
        },
        {
          "id": 17187,
          "testId": "TC-ECR-RES-002",
          "title": "Ресурс: Відмова завершує CREATE-запит без створення каталожного об’єкта",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-002",
          "executedAt": "2026-12-07T12:22:20"
        },
        {
          "id": 17188,
          "testId": "TC-ECR-RES-003",
          "title": "Ресурс: Погодження створює об’єкт із повторним читанням та ізоляцією",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-003",
          "executedAt": "2026-12-07T12:21:37"
        },
        {
          "id": 17189,
          "testId": "TC-ECR-RES-004",
          "title": "Ресурс: Чинні дані, стан і доступність збережено до рішення",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-004",
          "executedAt": "2026-12-07T12:22:12"
        },
        {
          "id": 17190,
          "testId": "TC-ECR-RES-005",
          "title": "Ресурс: Відмова з причиною залишає чинні дані, стан і доступність без змін",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-005",
          "executedAt": "2026-12-07T12:22:29"
        },
        {
          "id": 17191,
          "testId": "TC-ECR-RES-006",
          "title": "Ресурс: Погодження застосовує точну пропозицію і не змінює сусіда",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-006",
          "executedAt": "2026-12-07T12:21:47"
        },
        {
          "id": 17192,
          "testId": "TC-ECR-RES-007",
          "title": "Ресурс: Порожні причини редагування та відмови не приймаються",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-007",
          "executedAt": "2026-12-07T12:22:37"
        },
        {
          "id": 17193,
          "testId": "TC-ECR-RES-008",
          "title": "Ресурс: Одночасні погодження і відмова: один фінальний результат",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-008",
          "executedAt": "2026-12-07T12:21:55"
        },
        {
          "id": 17194,
          "testId": "TC-ECR-RES-009",
          "title": "Ресурс: Анонімний користувач не читає й не погоджує запит",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-009",
          "executedAt": "2026-12-07T12:21:27"
        },
        {
          "id": 17195,
          "testId": "TC-ECR-RES-010",
          "title": "Ресурс: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-010",
          "executedAt": "2026-12-07T12:22:50"
        },
        {
          "id": 17196,
          "testId": "TC-ECR-RES-UI-001",
          "title": "Ресурс: порівняння, причина та відмова реальними UI-діями",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-UI-001",
          "executedAt": "2026-12-07T12:27:24"
        },
        {
          "id": 17197,
          "testId": "TC-ECR-RES-UI-002",
          "title": "Відкриті запити: кожна комірка та вільне місце рядка",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-UI-002",
          "executedAt": "2026-12-07T12:30:14"
        },
        {
          "id": 17198,
          "testId": "TC-ECR-RES-UI-003",
          "title": "Закриті запити: кожна комірка та вільне місце рядка",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-UI-003",
          "executedAt": "2026-12-07T12:28:17"
        },
        {
          "id": 17199,
          "testId": "TC-ECR-RES-UI-004",
          "title": "Два сусідні запити: правильний запис та посилання ресурсу",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-RES-UI-004",
          "executedAt": "2026-12-07T12:31:29"
        },
        {
          "id": 17200,
          "testId": "TC-ECR-TM-001",
          "title": "Техкарта: До погодження існує лише CREATE-запит, каталожний об’єкт не створений",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-001",
          "executedAt": "2026-12-07T12:24:53"
        },
        {
          "id": 17201,
          "testId": "TC-ECR-TM-002",
          "title": "Техкарта: Відмова завершує CREATE-запит без створення каталожного об’єкта",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-002",
          "executedAt": "2026-12-07T12:25:20"
        },
        {
          "id": 17202,
          "testId": "TC-ECR-TM-003",
          "title": "Техкарта: Погодження створює об’єкт із повторним читанням та ізоляцією",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-003",
          "executedAt": "2026-12-07T12:24:10"
        },
        {
          "id": 17203,
          "testId": "TC-ECR-TM-004",
          "title": "Техкарта: Чинні дані, стан і доступність збережено до рішення",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-004",
          "executedAt": "2026-12-07T12:25:06"
        },
        {
          "id": 17204,
          "testId": "TC-ECR-TM-005",
          "title": "Техкарта: Відмова з причиною залишає чинні дані, стан і доступність без змін",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-005",
          "executedAt": "2026-12-07T12:25:33"
        },
        {
          "id": 17205,
          "testId": "TC-ECR-TM-006",
          "title": "Техкарта: Погодження застосовує точну пропозицію і не змінює сусіда",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-006",
          "executedAt": "2026-12-07T12:24:26"
        },
        {
          "id": 17206,
          "testId": "TC-ECR-TM-007",
          "title": "Техкарта: Порожні причини редагування та відмови не приймаються",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-007",
          "executedAt": "2026-12-07T12:25:46"
        },
        {
          "id": 17207,
          "testId": "TC-ECR-TM-008",
          "title": "Техкарта: Одночасні погодження і відмова: один фінальний результат",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-008",
          "executedAt": "2026-12-07T12:24:40"
        },
        {
          "id": 17208,
          "testId": "TC-ECR-TM-009",
          "title": "Техкарта: Анонімний користувач не читає й не погоджує запит",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-009",
          "executedAt": "2026-12-07T12:23:54"
        },
        {
          "id": 17209,
          "testId": "TC-ECR-TM-010",
          "title": "Техкарта: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-010",
          "executedAt": "2026-12-07T12:26:04"
        },
        {
          "id": 17210,
          "testId": "TC-ECR-TM-UI-001",
          "title": "Техкарта: порівняння, причина та відмова реальними UI-діями",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ECR-TM-UI-001",
          "executedAt": "2026-12-07T12:27:44"
        }
      ]
    },
    "importResponse": {
      "runId": 189,
      "matched": 25,
      "created": 25,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-ECR-RES-009",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-006",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-008",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-005",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-007",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-010",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-009",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-006",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-008",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-005",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-007",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-010",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-UI-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-UI-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-UI-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-RES-UI-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ECR-TM-UI-001",
        "executionStatus": "PASS"
      }
    ]
  }
}
```
