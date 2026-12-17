# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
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
      "id": 2737,
      "testId": "TC-MAN-INV-API-007",
      "title": "Редагування згенерованої накладної оновлює обидва PDF",
      "description": "src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java#generatedEditKeepsNumberAndRegeneratesBothDocuments",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.",
      "testData": null,
      "expectedResult": "Той самий id, GENERATED і номер; нові реквізити/рядок у GET та PDF; старих даних немає; запас і сусід незмінні.",
      "tags": "manual-invoice,editing,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-MAN-INV-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1176,
      "acId": "AC-10",
      "featureDbId": 212,
      "featureId": "REQ-REL-MANUAL-INVOICE",
      "featureTitle": "Генерація накладних без переміщення",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Згенерувати з поверненням; зберегти PDF; PUT нових дат, осіб, іншого ресурсу й 3.625; GET накладної, журналу, обох PDF і сусіда.",
          "expectedText": "Той самий id, GENERATED і номер; нові реквізити/рядок у GET та PDF; старих даних немає; запас і сусід незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:54:40.279166",
      "updatedAt": "2026-12-11T13:54:40.31577"
    },
    {
      "id": 2738,
      "testId": "TC-MAN-INV-API-008",
      "title": "Редагування вимикає та повторно додає зворотню накладну",
      "description": "src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java#generatedEditRemovesAndRecreatesReturnDocument",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.",
      "testData": null,
      "expectedResult": "Повернення очищено, PDF 404; повторне ввімкнення створює новий PDF під тим самим номером -П; номер видачі й запас незмінні.",
      "tags": "manual-invoice,editing,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-MAN-INV-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1176,
      "acId": "AC-10",
      "featureDbId": 212,
      "featureId": "REQ-REL-MANUAL-INVOICE",
      "featureTitle": "Генерація накладних без переміщення",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GENERATED з поверненням → PUT returnRequired=false → GET і return/pdf → PUT true з новою особою → GET обох документів.",
          "expectedText": "Повернення очищено, PDF 404; повторне ввімкнення створює новий PDF під тим самим номером -П; номер видачі й запас незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:54:54.2336",
      "updatedAt": "2026-12-11T13:54:54.268755"
    },
    {
      "id": 2739,
      "testId": "TC-MAN-INV-API-009",
      "title": "Невалідне редагування не змінює дані чи документи",
      "description": "src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java#invalidEditsPreserveSnapshotDocumentsAndSibling",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.",
      "testData": null,
      "expectedResult": "Невалідні PUT 400, snapshot/PDF/сусід/запас незмінні; рівно 8 збережено без нового номера.",
      "tags": "manual-invoice,editing,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-MAN-INV-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1177,
      "acId": "AC-11",
      "featureDbId": 212,
      "featureId": "REQ-REL-MANUAL-INVOICE",
      "featureTitle": "Генерація накладних без переміщення",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зберегти GENERATED snapshot і PDF; PUT: понад запас, нуль, порожні й дубльовані рядки, null дата, особа 256; повторити GET/PDF після кожного; PUT рівно запас.",
          "expectedText": "Невалідні PUT 400, snapshot/PDF/сусід/запас незмінні; рівно 8 збережено без нового номера."
        }
      ],
      "createdAt": "2026-12-11T13:55:08.15391",
      "updatedAt": "2026-12-11T13:55:08.183363"
    },
    {
      "id": 2740,
      "testId": "TC-MAN-INV-API-010",
      "title": "Редагування ізольовано правами локації",
      "description": "src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java#editingCannotCrossAssignedLocationScope",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.",
      "testData": null,
      "expectedResult": "Власна зміна збережена; чужий id 403/404, чужий scope 403; чужий документ, сусід та запаси незмінні.",
      "tags": "manual-invoice,editing,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-MAN-INV-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1177,
      "acId": "AC-11",
      "featureDbId": 212,
      "featureId": "REQ-REL-MANUAL-INVOICE",
      "featureTitle": "Генерація накладних без переміщення",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створений actor з read/update на власну локацію оновлює власний DRAFT; PUT чужого id зі своїм storageId; PUT чужого storageId; ADMIN GET обох.",
          "expectedText": "Власна зміна збережена; чужий id 403/404, чужий scope 403; чужий документ, сусід та запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:55:22.062093",
      "updatedAt": "2026-12-11T13:55:22.090373"
    },
    {
      "id": 2741,
      "testId": "TC-MAN-INV-API-011",
      "title": "Конкурентні редагування зберігають цілісний snapshot і PDF",
      "description": "src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java#concurrentEditsKeepOneCompleteSnapshotAndMatchingDocuments",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.",
      "testData": null,
      "expectedResult": "HTTP overlap>0; різні id успішні незалежно; для одного id 200 або контрольований 409, хоча б один 200; snapshot і PDF одного успішного payload, номери/сусід/запаси незмінні.",
      "tags": "manual-invoice,editing,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-MAN-INV-API-011"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1178,
      "acId": "AC-12",
      "featureDbId": 212,
      "featureId": "REQ-REL-MANUAL-INVOICE",
      "featureTitle": "Генерація накладних без переміщення",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Згенерувати два документи; прогріти auth/GET; barrier PUT різних id, потім barrier PUT одного id з двох payload; зберегти інтервали; GET і обидва PDF.",
          "expectedText": "HTTP overlap>0; різні id успішні незалежно; для одного id 200 або контрольований 409, хоча б один 200; snapshot і PDF одного успішного payload, номери/сусід/запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:55:36.024618",
      "updatedAt": "2026-12-11T13:55:36.054906"
    },
    {
      "id": 2742,
      "testId": "TC-MAN-INV-UI-006",
      "title": "Редагування GENERATED із журналу, скасування й повторне відкриття",
      "description": "src/test/java/com/erp/tests/ui/ManualInvoiceUiTest.java#generatedInvoiceCanBeEditedAndCancelledWithoutChangingNumber",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.",
      "testData": null,
      "expectedResult": "Форма заповнена snapshot; Save disabled понад запас; cancel без змін; один PUT, той самий id/номер/GENERATED; нові дані після reload; список id/сусід/запаси незмінні.",
      "tags": "manual-invoice,editing,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-MAN-INV-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1175,
      "acId": "AC-09",
      "featureDbId": 212,
      "featureId": "REQ-REL-MANUAL-INVOICE",
      "featureTitle": "Генерація накладних без переміщення",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Журнал → редагувати GENERATED → змінити issuer/amount понад запас → cancel; повторити, змінити issuer/return/resource/amount → Save → GET → reload → edit.",
          "expectedText": "Форма заповнена snapshot; Save disabled понад запас; cancel без змін; один PUT, той самий id/номер/GENERATED; нові дані після reload; список id/сусід/запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:55:49.966083",
      "updatedAt": "2026-12-11T13:55:49.994591"
    },
    {
      "id": 2743,
      "testId": "TC-MAN-INV-UI-007",
      "title": "Редагування DRAFT замінює й додає рядки без дубля",
      "description": "src/test/java/com/erp/tests/ui/ManualInvoiceUiTest.java#draftEditReplacesAndAddsResourcesWithoutCreatingAnotherInvoice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; власні root/issuing/control/supplier, ресурси й запаси. Actor та його права створюються в тесті.",
      "testData": null,
      "expectedResult": "Той самий DRAFT id без номера; рівно два нові ресурси з кількостями 2.5/4.75, старий відсутній; після reload два рядки; сусід і запаси незмінні.",
      "tags": "manual-invoice,editing,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-MAN-INV-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1175,
      "acId": "AC-09",
      "featureDbId": 212,
      "featureId": "REQ-REL-MANUAL-INVOICE",
      "featureTitle": "Генерація накладних без переміщення",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Журнал → редагувати DRAFT → змінити issuer, замінити ресурс, додати другий рядок → Save → GET → reload → edit.",
          "expectedText": "Той самий DRAFT id без номера; рівно два нові ресурси з кількостями 2.5/4.75, старий відсутній; після reload два рядки; сусід і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:56:03.904545",
      "updatedAt": "2026-12-11T13:56:03.93239"
    }
  ],
  "readbackVerified": true
}
```
