# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "featureDbId": 212,
  "feature": {
    "id": 212,
    "featureId": "REQ-REL-MANUAL-INVOICE",
    "title": "Генерація накладних без переміщення",
    "description": "Самостійні накладні, опційні текстові поля осіб, чернетки, друк A4 та наскрізна нумерація.",
    "documentation": "# REQ-REL-MANUAL-INVOICE — Генерація накладних без переміщення\n\n## Критерії приймання\n\n- **AC-01. Опційні особи.** «Хто видав» і «Відповідальний» приймають довільний текст і можуть бути порожніми. Відповідальний у формі зворотньої накладної теж опційний. Новий документ типово підставляє поточного користувача, а зворотній — дату накладної та її видавця. Оператор може очистити обидва поля.\n- **AC-02. Залишки й статуси.** Накладна є документом. Збереження, генерація і додавання зворотньої не змінюють залишків. Чернетка не має номера. Система зберігає чернетку з перевищенням залишку, показує помилку в рядку та блокує генерацію. Кількість, що дорівнює залишку, допустима.\n- **AC-03. Зворотня накладна.** Для згенерованого документа без зворотньої в журналі доступна догенерація. Зворотня використовує номенклатуру первинного документа й отримує його номер із суфіксом `-П`.\n- **AC-04. Копіювання.** Дія «Копіювати» для чернетки або згенерованої накладної відкриває заповнену форму нового документа. Форма успадковує склад, ресурси, кількості й ознаку зворотньої накладної та підставляє сьогоднішню дату, поточного користувача й типові поля повернення з нових значень. Кількості перевіряються за актуальними залишками. «Зберегти чернетку» створює окремий запис зі статусом «Чернетка» і без номера. Якщо до збереження натиснути «Скасувати», журнал відкривається без нового запису. Зв’язок із джерелом не зберігається.\n- **AC-05. Друк.** Згенеровані документи можна відкрити з журналу. Обидві форми A4 містять номенклатуру, дату та відповідальну особу, якщо задана. У зворотній колонка кількості порожня. Чернетки не мають друкованих форм.\n- **AC-06. Журнал.** Є пошук за складом, видавцем, назвою ресурсу й діапазоном дат, очищення фільтрів і сортування дати. У рядку перелічено перші три ресурси з одиницями та кількістю. «Ще N позицій…» показує решту й дає змогу їх згорнути.\n- **AC-07. Нумерація.** Згенеровані документи отримують наскрізні номери `НК-0001`, `НК-0002` тощо. Одночасне створення різних документів дає різні номери. Подвійне надсилання для однієї чернетки створює один документ.\n- **AC-08. Доступ.** Створення накладної доступне на локаціях із увімкненою функцією «Генерація накладних» і відповідними правами. Список і читання обмежено дозволеним складом.\n- **AC-09. Редагування.** З журналу `/relocation-invoices` можна редагувати чернетки та згенеровані накладні. Форма відкриває збережені дату, видавця, рядки ресурсів і кількості та параметри повернення. Збереження оновлює той самий документ; статус і присвоєний номер не змінюються. Можна замінювати, додавати й видаляти рядки. «Скасувати» не зберігає змін. Після повторного відкриття видно збережені значення. Підтверджено користувачем 2026-12-11: обидва статуси, номер зберігається, обидва PDF оновлюються.\n- **AC-10. Документи після редагування.** Збереження згенерованої накладної оновлює PDF видачі та, коли ввімкнено повернення, зворотній PDF із новими датами, особами й ресурсами. Видача містить нові кількості, зворотня — без кількостей. Вимкнення повернення прибирає його реквізити й доступ до PDF; повторне ввімкнення створює актуальний документ із тим самим номером `-П`.\n- **AC-11. Валідація та ізоляція редагування.** Залишки та сусідні накладні незмінні. Згенерований документ не можна зберегти з кількістю понад актуальний запас; рівно запас допустимо. Нульова кількість, порожні чи дубльовані рядки, відсутня дата й надмірна довжина особи відхиляються без часткового збереження даних або PDF. Потрібне право update на локацію документа; підміна id чи storageId не дає редагувати чужу накладну.\n- **AC-12. Конкурентне збереження.** Одночасні редагування з одного snapshot не створюють дубль чи змішаний документ: збережені реквізити, рядки й обидва PDF відповідають одному успішному запиту, номер незмінний. Можлива контрольована відмова конфліктного запиту або цілісний останній успішний запис. Редагування різних накладних незалежні; запаси незмінні. Конкретний протокол version/conflict не заданий.\n\n## Автоматизація\n\n- `ManualInvoiceApiTest` — опційні поля й повторний GET, чернетка та PDF, права, перевірка запасів при генерації, догенерація, A4 і конкурентна нумерація.\n- `ManualInvoiceUiTest` — текстові поля форми, перевищення залишків, копіювання, догенерація й друк, пошук і розгортання рядків журналу.\n- `manual-invoice.xml` — підтримуваний сценарій API та UI. Класи також у `regression.xml`, `relocations.xml` та `ui.xml` відповідно до типу.\n\n## Редагування: автоматизація та межі\n\n- AC-09 → `TC-MAN-INV-UI-006/007`: редагування GENERATED/DRAFT з журналу, заміна й додавання ресурсів, збереження та повторне відкриття; скасування GENERATED.\n- AC-10 → `TC-MAN-INV-API-007/008`: нові реквізити, ресурс, кількість і дати в PDF; вимкнення/повторне ввімкнення повернення.\n- AC-11 → `TC-MAN-INV-API-009/010`: негативні payload, точний запас, незмінні PDF/sibling, права й чужі storageId. `TC-MAN-INV-UI-006` перевіряє блокування UI Save понад запас.\n- AC-12 → `TC-MAN-INV-API-011`: barrier, часові інтервали HTTP, різні та однаковий GENERATED id; повторні GET і перевірка вмісту обох PDF. Перекриття HTTP не доводить перекриття транзакцій БД.\n- Використовується наявний `ManualInvoiceFixture`: власні root/issuing/control/supplier локації, ресурси й запаси; ADMIN для arrange. Згенеровані документи зберігаються на архівованих власних локаціях, чернетки та посіви видаляються; архівація підтверджується GET.\n- Прогін `manual-invoice` також охоплює суміжні AC-01…08. Повна ERP-регресія, відмова сховища під час регенерації й повна матриця бізнес-ролей не входять у цей прогін. Неперевірені частини фіксуються у звіті.\n",
    "module": "REL",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-EDIT_REL",
    "acceptanceCriteria": [
      {
        "id": 1125,
        "acId": "AC-01",
        "text": "«Хто видав» і «Відповідальний» приймають довільний текст і можуть бути порожніми. Відповідальний у формі зворотньої накладної теж опційний. Новий документ типово підставляє поточного користувача, а зворотній — дату накладної та її видавця. Оператор може очистити обидва поля.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-001",
          "TC-MAN-INV-UI-001"
        ]
      },
      {
        "id": 1126,
        "acId": "AC-02",
        "text": "Накладна є документом. Збереження, генерація і додавання зворотньої не змінюють залишків. Чернетка не має номера. Система зберігає чернетку з перевищенням залишку, показує помилку в рядку та блокує генерацію. Кількість, що дорівнює залишку, допустима.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-004",
          "TC-MAN-INV-UI-002"
        ]
      },
      {
        "id": 1127,
        "acId": "AC-03",
        "text": "Для згенерованого документа без зворотньої в журналі доступна догенерація. Зворотня використовує номенклатуру первинного документа й отримує його номер із суфіксом `-П`.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-UI-004"
        ]
      },
      {
        "id": 1128,
        "acId": "AC-04",
        "text": "Дія «Копіювати» для чернетки або згенерованої накладної відкриває заповнену форму нового документа. Форма успадковує склад, ресурси, кількості й ознаку зворотньої накладної та підставляє сьогоднішню дату, поточного користувача й типові поля повернення з нових значень. Кількості перевіряються за актуальними залишками. «Зберегти чернетку» створює окремий запис зі статусом «Чернетка» і без номера. Якщо до збереження натиснути «Скасувати», журнал відкривається без нового запису. Зв’язок із джерелом не зберігається.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-UI-003"
        ]
      },
      {
        "id": 1129,
        "acId": "AC-05",
        "text": "Згенеровані документи можна відкрити з журналу. Обидві форми A4 містять номенклатуру, дату та відповідальну особу, якщо задана. У зворотній колонка кількості порожня. Чернетки не мають друкованих форм.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-005"
        ]
      },
      {
        "id": 1130,
        "acId": "AC-06",
        "text": "Є пошук за складом, видавцем, назвою ресурсу й діапазоном дат, очищення фільтрів і сортування дати. У рядку перелічено перші три ресурси з одиницями та кількістю. «Ще N позицій…» показує решту й дає змогу їх згорнути.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-002",
          "TC-MAN-INV-UI-005"
        ]
      },
      {
        "id": 1131,
        "acId": "AC-07",
        "text": "Згенеровані документи отримують наскрізні номери `НК-0001`, `НК-0002` тощо. Одночасне створення різних документів дає різні номери. Подвійне надсилання для однієї чернетки створює один документ.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-006"
        ]
      },
      {
        "id": 1132,
        "acId": "AC-08",
        "text": "Створення накладної доступне на локаціях із увімкненою функцією «Генерація накладних» і відповідними правами. Список і читання обмежено дозволеним складом.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-003"
        ]
      },
      {
        "id": 1175,
        "acId": "AC-09",
        "text": "З журналу `/relocation-invoices` можна редагувати чернетки та згенеровані накладні. Форма відкриває збережені дату, видавця, рядки ресурсів і кількості та параметри повернення. Збереження оновлює той самий документ; статус і присвоєний номер не змінюються. Можна замінювати, додавати й видаляти рядки. «Скасувати» не зберігає змін. Після повторного відкриття видно збережені значення. Підтверджено користувачем 2026-12-11: обидва статуси, номер зберігається, обидва PDF оновлюються.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-UI-006",
          "TC-MAN-INV-UI-007"
        ]
      },
      {
        "id": 1176,
        "acId": "AC-10",
        "text": "Збереження згенерованої накладної оновлює PDF видачі та, коли ввімкнено повернення, зворотній PDF із новими датами, особами й ресурсами. Видача містить нові кількості, зворотня — без кількостей. Вимкнення повернення прибирає його реквізити й доступ до PDF; повторне ввімкнення створює актуальний документ із тим самим номером `-П`.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-007",
          "TC-MAN-INV-API-008"
        ]
      },
      {
        "id": 1177,
        "acId": "AC-11",
        "text": "Залишки та сусідні накладні незмінні. Згенерований документ не можна зберегти з кількістю понад актуальний запас; рівно запас допустимо. Нульова кількість, порожні чи дубльовані рядки, відсутня дата й надмірна довжина особи відхиляються без часткового збереження даних або PDF. Потрібне право update на локацію документа; підміна id чи storageId не дає редагувати чужу накладну.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-009",
          "TC-MAN-INV-API-010"
        ]
      },
      {
        "id": 1178,
        "acId": "AC-12",
        "text": "Одночасні редагування з одного snapshot не створюють дубль чи змішаний документ: збережені реквізити, рядки й обидва PDF відповідають одному успішному запиту, номер незмінний. Можлива контрольована відмова конфліктного запиту або цілісний останній успішний запис. Редагування різних накладних незалежні; запаси незмінні. Конкретний протокол version/conflict не заданий.",
        "featureDbId": 212,
        "featureId": "REQ-REL-MANUAL-INVOICE",
        "featureTitle": "Генерація накладних без переміщення",
        "testIds": [
          "TC-MAN-INV-API-011"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2650,
      "testId": "TC-MAN-INV-API-001",
      "title": "Опційні поля приймають текст і очищаються",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2651,
      "testId": "TC-MAN-INV-API-002",
      "title": "Пошук чернетки за датою, ресурсом та видавцем",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2652,
      "testId": "TC-MAN-INV-API-003",
      "title": "Права й ізоляція накладних за локацією",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-08",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2653,
      "testId": "TC-MAN-INV-API-004",
      "title": "Генерація після виправлення перевищення запасу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2654,
      "testId": "TC-MAN-INV-API-005",
      "title": "Догенерація і перевірка обох A4",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2655,
      "testId": "TC-MAN-INV-API-006",
      "title": "Унікальні номери при одночасних запитах",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2737,
      "testId": "TC-MAN-INV-API-007",
      "title": "Редагування згенерованої накладної оновлює обидва PDF",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2738,
      "testId": "TC-MAN-INV-API-008",
      "title": "Редагування вимикає та повторно додає зворотню накладну",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2739,
      "testId": "TC-MAN-INV-API-009",
      "title": "Невалідне редагування не змінює дані чи документи",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2740,
      "testId": "TC-MAN-INV-API-010",
      "title": "Редагування ізольовано правами локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2741,
      "testId": "TC-MAN-INV-API-011",
      "title": "Конкурентні редагування зберігають цілісний snapshot і PDF",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-12",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2656,
      "testId": "TC-MAN-INV-UI-001",
      "title": "Довільний текст і порожні поля у формі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2657,
      "testId": "TC-MAN-INV-UI-002",
      "title": "Перевищення блокує генерацію й дозволяє чернетку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2658,
      "testId": "TC-MAN-INV-UI-003",
      "title": "Копіювання відкриває форму і створює чернетку після збереження",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2659,
      "testId": "TC-MAN-INV-UI-004",
      "title": "Догенерація із журналу з порожнім відповідальним",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2660,
      "testId": "TC-MAN-INV-UI-005",
      "title": "Пошук, сортування і розгортання ресурсів у журналі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2742,
      "testId": "TC-MAN-INV-UI-006",
      "title": "Редагування GENERATED із журналу, скасування й повторне відкриття",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    },
    {
      "id": 2743,
      "testId": "TC-MAN-INV-UI-007",
      "title": "Редагування DRAFT замінює й додає рядки без дубля",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-REL-MANUAL-INVOICE"
    }
  ],
  "latestExecution": {
    "TC-MAN-INV-UI-007": {
      "testCaseId": "TC-MAN-INV-UI-007",
      "status": "PASS",
      "durationMs": 10838,
      "executedAt": "2026-12-11T15:54:23",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-008": {
      "testCaseId": "TC-MAN-INV-API-008",
      "status": "PASS",
      "durationMs": 5618,
      "executedAt": "2026-12-11T15:57:58",
      "errorMessage": null,
      "sourceAttempt": "r2"
    },
    "TC-MAN-INV-UI-002": {
      "testCaseId": "TC-MAN-INV-UI-002",
      "status": "PASS",
      "durationMs": 6101,
      "executedAt": "2026-12-11T15:55:15",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-004": {
      "testCaseId": "TC-MAN-INV-API-004",
      "status": "PASS",
      "durationMs": 4958,
      "executedAt": "2026-12-11T15:52:59",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-002": {
      "testCaseId": "TC-MAN-INV-API-002",
      "status": "PASS",
      "durationMs": 3196,
      "executedAt": "2026-12-11T15:53:45",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-UI-003": {
      "testCaseId": "TC-MAN-INV-UI-003",
      "status": "PASS",
      "durationMs": 13950,
      "executedAt": "2026-12-11T15:54:09",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-UI-001": {
      "testCaseId": "TC-MAN-INV-UI-001",
      "status": "PASS",
      "durationMs": 7442,
      "executedAt": "2026-12-11T15:54:33",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-UI-004": {
      "testCaseId": "TC-MAN-INV-UI-004",
      "status": "PASS",
      "durationMs": 10515,
      "executedAt": "2026-12-11T15:54:41",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-005": {
      "testCaseId": "TC-MAN-INV-API-005",
      "status": "PASS",
      "durationMs": 4273,
      "executedAt": "2026-12-11T15:53:41",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-UI-006": {
      "testCaseId": "TC-MAN-INV-UI-006",
      "status": "PASS",
      "durationMs": 13397,
      "executedAt": "2026-12-11T15:54:52",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-009": {
      "testCaseId": "TC-MAN-INV-API-009",
      "status": "PASS",
      "durationMs": 22929,
      "executedAt": "2026-12-11T15:58:03",
      "errorMessage": null,
      "sourceAttempt": "r2"
    },
    "TC-MAN-INV-API-006": {
      "testCaseId": "TC-MAN-INV-API-006",
      "status": "PASS",
      "durationMs": 7963,
      "executedAt": "2026-12-11T15:52:37",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-UI-005": {
      "testCaseId": "TC-MAN-INV-UI-005",
      "status": "PASS",
      "durationMs": 9974,
      "executedAt": "2026-12-11T15:55:05",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-001": {
      "testCaseId": "TC-MAN-INV-API-001",
      "status": "PASS",
      "durationMs": 6283,
      "executedAt": "2026-12-11T15:52:45",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-011": {
      "testCaseId": "TC-MAN-INV-API-011",
      "status": "PASS",
      "durationMs": 12915,
      "executedAt": "2026-12-11T15:52:24",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-003": {
      "testCaseId": "TC-MAN-INV-API-003",
      "status": "PASS",
      "durationMs": 14737,
      "executedAt": "2026-12-11T15:53:26",
      "errorMessage": null,
      "sourceAttempt": "r1"
    },
    "TC-MAN-INV-API-007": {
      "testCaseId": "TC-MAN-INV-API-007",
      "status": "PASS",
      "durationMs": 7890,
      "executedAt": "2026-12-11T16:00:34",
      "errorMessage": null,
      "sourceAttempt": "r3"
    },
    "TC-MAN-INV-API-010": {
      "testCaseId": "TC-MAN-INV-API-010",
      "status": "PASS",
      "durationMs": 17774,
      "executedAt": "2026-12-11T15:57:34",
      "errorMessage": null,
      "sourceAttempt": "r2"
    }
  },
  "allLatestPass": true,
  "verified": true
}
```
