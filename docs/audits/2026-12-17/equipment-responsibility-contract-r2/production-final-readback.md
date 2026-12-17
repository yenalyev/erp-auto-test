# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 236,
    "featureId": "REQ-EQU-RESP",
    "title": "Відповідальний та тимчасове використання майна",
    "description": "Два незалежні поля, рольовий доступ та переміщення. Уточнення 17.12.2026: відповідальний зберігається при знятті служби, прихований у bulk керівника; запит нової особи виключено.",
    "documentation": "# REQ-EQU-RESP — Відповідальний та тимчасове використання майна\n\nДжерело: опис і останні явні уточнення користувача від 17.12.2026. Середовище перевірки ERP: dev.\n\nВідповідальний — довгострокове закріплення службою. Тимчасове використання — оперативна видача керівником локації. Обидва необов'язкові одиночні посилання на чинний довідник осіб. Старе «Закріплене за» перейменовується на «У тимчасовому використанні», дані зберігаються без змін. Тимчасове використання безстрокове.\n\nОстаннє уточнення ролей користувачем: **керівник локації** редагує тимчасове використання майна своєї локації; **керівник служби** редагує відповідального майна, позначеного його службою. Відсутність поля відповідального в bulk керівника локації є коректною. В API/UI тестах ці ролі відтворені ізольованими permission actors на створених локаціях і службі, без сторонніх прав на редагування другого поля.\n\n## Критерії приймання\n\n| AC | Погоджений контракт |\n|---|---|\n| AC-01 | Керівник служби в bulk призначає, змінює та прибирає відповідального лише майна, позначеного його службою. Варіанти: «Не змінювати», «Прибрати», особа. Запит нової особи виключено з обсягу рішенням користувача 17.12.2026. Стороннє майно незмінне; над кнопками «Відповідального буде змінено для X з Y одиниць». Форма відсіює сторонні ID до запиту; API може відхилити змішаний список цілком. |\n| AC-02 | Керівник служби не бачить поля тимчасового використання у своїй формі. Прямі зміни тимчасового використання від цього ізольованого рольового актора повертають 403 і нічого не змінюють. |\n| AC-03 | У bulk-формі керівника локації поле «Відповідальний» не показується: його задає служба. Це уточнення користувача 17.12.2026 замінює попереднє очікування read-only. Поле тимчасового використання має «Не змінювати», «Прибрати», особу; керівник змінює його лише на власній локації, включно з майном без служби. Адмін може змінювати обидва поля. |\n| AC-04 | Вітрина служби містить окремі колонки «Відповідальний» і «У тимчасовому використанні». Кожна фільтрується незалежно за особою та «Не призначено». Експорт в Excel містить обидві колонки з правильними значеннями. |\n| AC-05 | Майно в тимчасовому використанні не можна перемістити або списати. Комплект не можна перемістити, якщо хоча б один компонент у тимчасовому використанні. |\n| AC-06 | Після зняття тимчасового використання переміщення успішне; відповідальний зберігається. |\n| AC-07 | Зняття позначки служби зберігає відповідального та тимчасове використання без змін. Збереження відповідального — коректна поведінка за явним уточненням користувача 17.12.2026, яке замінює початкову вимогу очищення. |\n| AC-08 | Виключено з поточного обсягу рішенням користувача 17.12.2026: запит на нову особу вирішили не робити. Форма запиту, доставка керівнику та пункт «Потребує уваги» не є вимогами цієї фічі. Історичний AC збережений для простежуваності. |\n| AC-09 | Виключено з поточного обсягу разом із запитом нової особи рішенням користувача 17.12.2026. Обробка запиту, коментарі, сповіщення службі й закриття очікування не потрібні. Історичний AC збережений для простежуваності. |\n| AC-10 | Служба бачить для вибору активних осіб усіх локацій, біля ПІБ указана локація; самостійно не створює осіб у довіднику. Керівник локації й адмін створюють. |\n| AC-11 | Одночасне редагування відповідального та тимчасового використання не втрачає успішно збережених значень і не змінює контрольне майно. |\n| AC-12 | Перейменування legacy-поля зберігає поточні призначення та блокування; обидва поля незалежні й необов'язкові. |\n\n## Автоматизація та межі\n\nAPI: `EquipmentResponsibilityApiTest`, UI: `EquipmentResponsibilityUiTest`; міграція: `EquipmentAssignmentMigrationTest#responsibleMigrationPreservesLegacyTemporaryUse`. Suite `equipment-responsibility`, а також equipment/regression/ui за призначенням. Фікстура створює власні батьківські, робочі й контрольні локації, дві служби, людей і permission actors. Cleanup повторно читає майно, локації, людей і користувачів.\n\nКонкурентний ризик: обидві операції змінюють одну сутність обладнання. Перевірка запускає два HTTP-запити через barrier, зберігає інтервали та обидва остаточні значення. Перекриття HTTP не доводить перекриття транзакцій БД.\n\nV268 виконується двічі без змін на синтетичній legacy БД PostgreSQL: порівнюються current_assignee_id, status, storage_id, service_id, історія й працівники; нове поле перевіряється на nullable та FK. Це не перевірка розгортання production.\n\nБлокування комплекту з окремо виданим компонентом потребує окремого сценарію/даних. API-001 перевіряє збереження відфільтрованого payload; саму UI-фільтрацію та warning X/Y має перевірити UI-008 після доступності bulk-flow.\n\nКейси запиту нової особи UI-005/006/007 переведено в DEPRECATED зі збереженням історії. Це виключення з обсягу за рішенням користувача, а не відкладена автоматизація. UI-002 перевіряє відсутність відповідального; UI-009 окремо перевіряє редагування тимчасового використання. Попередні FAIL за вимогами, що змінені або виключені, не вважаються актуальними дефектами.\n",
    "module": "EQU",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1291,
        "acId": "AC-01",
        "text": "Керівник служби в bulk призначає, змінює та прибирає відповідального лише майна, позначеного його службою. Варіанти: «Не змінювати», «Прибрати», особа. Запит нової особи виключено з обсягу рішенням користувача 17.12.2026. Стороннє майно незмінне; над кнопками «Відповідального буде змінено для X з Y одиниць». Форма відсіює сторонні ID до запиту; API може відхилити змішаний список цілком.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-001",
          "TC-EQU-RESP-API-002",
          "TC-EQU-RESP-API-010",
          "TC-EQU-RESP-UI-001",
          "TC-EQU-RESP-UI-008"
        ]
      },
      {
        "id": 1292,
        "acId": "AC-02",
        "text": "Керівник служби не бачить поля тимчасового використання у своїй формі. Прямі зміни тимчасового використання від цього ізольованого рольового актора повертають 403 і нічого не змінюють.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-003"
        ]
      },
      {
        "id": 1293,
        "acId": "AC-03",
        "text": "У bulk-формі керівника локації поле «Відповідальний» не показується: його задає служба. Це уточнення користувача 17.12.2026 замінює попереднє очікування read-only. Поле тимчасового використання має «Не змінювати», «Прибрати», особу; керівник змінює його лише на власній локації, включно з майном без служби. Адмін може змінювати обидва поля.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-004",
          "TC-EQU-RESP-UI-002",
          "TC-EQU-RESP-UI-009"
        ]
      },
      {
        "id": 1294,
        "acId": "AC-04",
        "text": "Вітрина служби містить окремі колонки «Відповідальний» і «У тимчасовому використанні». Кожна фільтрується незалежно за особою та «Не призначено». Експорт в Excel містить обидві колонки з правильними значеннями.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-UI-003",
          "TC-EQU-RESP-UI-004"
        ]
      },
      {
        "id": 1295,
        "acId": "AC-05",
        "text": "Майно в тимчасовому використанні не можна перемістити або списати. Комплект не можна перемістити, якщо хоча б один компонент у тимчасовому використанні.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-011"
        ]
      },
      {
        "id": 1296,
        "acId": "AC-06",
        "text": "Після зняття тимчасового використання переміщення успішне; відповідальний зберігається.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-006"
        ]
      },
      {
        "id": 1297,
        "acId": "AC-07",
        "text": "Зняття позначки служби зберігає відповідального та тимчасове використання без змін. Збереження відповідального — коректна поведінка за явним уточненням користувача 17.12.2026, яке замінює початкову вимогу очищення.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-005"
        ]
      },
      {
        "id": 1298,
        "acId": "AC-08",
        "text": "Виключено з поточного обсягу рішенням користувача 17.12.2026: запит на нову особу вирішили не робити. Форма запиту, доставка керівнику та пункт «Потребує уваги» не є вимогами цієї фічі. Історичний AC збережений для простежуваності.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-UI-005",
          "TC-EQU-RESP-UI-006"
        ]
      },
      {
        "id": 1299,
        "acId": "AC-09",
        "text": "Виключено з поточного обсягу разом із запитом нової особи рішенням користувача 17.12.2026. Обробка запиту, коментарі, сповіщення службі й закриття очікування не потрібні. Історичний AC збережений для простежуваності.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-UI-007"
        ]
      },
      {
        "id": 1300,
        "acId": "AC-10",
        "text": "Служба бачить для вибору активних осіб усіх локацій, біля ПІБ указана локація; самостійно не створює осіб у довіднику. Керівник локації й адмін створюють.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-007",
          "TC-EQU-RESP-API-009"
        ]
      },
      {
        "id": 1301,
        "acId": "AC-11",
        "text": "Одночасне редагування відповідального та тимчасового використання не втрачає успішно збережених значень і не змінює контрольне майно.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-API-008"
        ]
      },
      {
        "id": 1302,
        "acId": "AC-12",
        "text": "Перейменування legacy-поля зберігає поточні призначення та блокування; обидва поля незалежні й необов'язкові.",
        "featureDbId": 236,
        "featureId": "REQ-EQU-RESP",
        "featureTitle": "Відповідальний та тимчасове використання майна",
        "testIds": [
          "TC-EQU-RESP-MIG-001"
        ]
      }
    ]
  },
  "cases": {
    "TC-EQU-RESP-UI-003": {
      "id": 2982,
      "testId": "TC-EQU-RESP-UI-003",
      "title": "Окремі колонки та незалежні UI-фільтри включно з Не призначено",
      "description": "REQ-EQU-RESP/AC-04; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#columnsAndIndependentUiFilters. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Окремі колонки та незалежні UI-фільтри включно з Не призначено",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-RESP-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:29:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1294,
      "acId": "AC-04",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати columnsAndIndependentUiFilters",
          "expectedText": "Окремі колонки та незалежні UI-фільтри включно з Не призначено"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:14.244054",
      "updatedAt": "2026-12-17T11:45:16.889711"
    },
    "TC-EQU-RESP-UI-004": {
      "id": 2983,
      "testId": "TC-EQU-RESP-UI-004",
      "title": "Завантажений Excel містить дві колонки з правильними людьми",
      "description": "REQ-EQU-RESP/AC-04; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#downloadedExcelContainsBothPeopleInTheirColumns. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Завантажений Excel містить дві колонки з правильними людьми",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-RESP-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:29:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1294,
      "acId": "AC-04",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати downloadedExcelContainsBothPeopleInTheirColumns",
          "expectedText": "Завантажений Excel містить дві колонки з правильними людьми"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:14.545908",
      "updatedAt": "2026-12-17T11:45:16.926891"
    },
    "TC-EQU-RESP-UI-002": {
      "id": 2981,
      "testId": "TC-EQU-RESP-UI-002",
      "title": "Bulk керівника не показує відповідального і не змінює збережене призначення",
      "description": "REQ-EQU-RESP/AC-03; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#ownerBulkOmitsResponsibleAndPreservesIt. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC. Уточнення користувача 17.12.2026 замінює попереднє очікування. Попередній FAIL збережений в історії та не вважається актуальним дефектом.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Bulk керівника не показує відповідального і не змінює збережене призначення",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-RESP-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T14:38:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1293,
      "acId": "AC-03",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати ownerBulkOmitsResponsibleAndPreservesIt",
          "expectedText": "Bulk керівника не показує відповідального і не змінює збережене призначення"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:13.939867",
      "updatedAt": "2026-12-17T12:41:17.208142"
    },
    "TC-EQU-RESP-UI-001": {
      "id": 2980,
      "testId": "TC-EQU-RESP-UI-001",
      "title": "Bulk служби має відповідального і приховує тимчасове використання",
      "description": "REQ-EQU-RESP/AC-01; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#serviceBulkHasResponsibleAndMixedWarning. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Bulk служби має відповідального і приховує тимчасове використання",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-RESP-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:38:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1291,
      "acId": "AC-01",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати serviceBulkHasResponsibleAndMixedWarning",
          "expectedText": "Bulk служби має відповідального і приховує тимчасове використання"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:13.635669",
      "updatedAt": "2026-12-17T11:42:20.405815"
    },
    "TC-EQU-RESP-API-007": {
      "id": 2978,
      "testId": "TC-EQU-RESP-API-007",
      "title": "Усі локації у довіднику та незалежні фільтри двох полів",
      "description": "REQ-EQU-RESP/AC-10; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#candidatesAndIndependentFilters. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Усі локації у довіднику та незалежні фільтри двох полів",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:25:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1300,
      "acId": "AC-10",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати candidatesAndIndependentFilters",
          "expectedText": "Усі локації у довіднику та незалежні фільтри двох полів"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:12.992537",
      "updatedAt": "2026-12-17T11:45:16.774306"
    },
    "TC-EQU-RESP-API-008": {
      "id": 2979,
      "testId": "TC-EQU-RESP-API-008",
      "title": "Конкурентні зміни двох полів не втрачають дані",
      "description": "REQ-EQU-RESP/AC-11; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#concurrentIndependentFieldsDoNotLoseUpdates. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Конкурентні зміни двох полів не втрачають дані",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:22:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1301,
      "acId": "AC-11",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати concurrentIndependentFieldsDoNotLoseUpdates",
          "expectedText": "Конкурентні зміни двох полів не втрачають дані"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:13.336658",
      "updatedAt": "2026-12-17T11:45:14.19605"
    },
    "TC-EQU-RESP-API-004": {
      "id": 2975,
      "testId": "TC-EQU-RESP-API-004",
      "title": "Керівник видає непозначене майно тільки своєї локації і не змінює відповідального",
      "description": "REQ-EQU-RESP/AC-03; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#locationOwnerCanUseUnmarkedButCannotChangeResponsible. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Керівник видає непозначене майно тільки своєї локації і не змінює відповідального",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:26:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1293,
      "acId": "AC-03",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати locationOwnerCanUseUnmarkedButCannotChangeResponsible",
          "expectedText": "Керівник видає непозначене майно тільки своєї локації і не змінює відповідального"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:12.034274",
      "updatedAt": "2026-12-17T11:45:16.736556"
    },
    "TC-EQU-RESP-API-001": {
      "id": 2972,
      "testId": "TC-EQU-RESP-API-001",
      "title": "Відфільтрований bulk payload змінює лише позначене службою майно",
      "description": "REQ-EQU-RESP/AC-01; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#filteredSelectionUpdatesOnlyMarkedAsset. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC. Уточнення користувача 17.12.2026: UI відсіює сторонні ID до запиту; API може відхилити змішаний список. Кейс перевіряє збереження відфільтрованого payload, не саму UI-фільтрацію. Історичний FAIL 404 належить попередньому непогодженому API-очікуванню, не є дефектом продукту.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Відфільтрований bulk payload змінює лише позначене службою майно",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:45:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1291,
      "acId": "AC-01",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати filteredSelectionUpdatesOnlyMarkedAsset",
          "expectedText": "Відфільтрований bulk payload змінює лише позначене службою майно"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:16:34.726184",
      "updatedAt": "2026-12-17T11:50:31.666717"
    },
    "TC-EQU-RESP-API-005": {
      "id": 2976,
      "testId": "TC-EQU-RESP-API-005",
      "title": "Зняття позначки служби зберігає обох осіб",
      "description": "REQ-EQU-RESP/AC-07; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#removingServicePreservesBothPeople. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC. Уточнення користувача 17.12.2026 замінює попереднє очікування. Попередній FAIL збережений в історії та не вважається актуальним дефектом.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Зняття позначки служби зберігає обох осіб",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T14:37:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1297,
      "acId": "AC-07",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати removingServicePreservesBothPeople",
          "expectedText": "Зняття позначки служби зберігає обох осіб"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:12.366969",
      "updatedAt": "2026-12-17T12:41:17.161595"
    },
    "TC-EQU-RESP-API-002": {
      "id": 2973,
      "testId": "TC-EQU-RESP-API-002",
      "title": "Поставити, замінити та зняти відповідального без зміни тимчасового використання",
      "description": "REQ-EQU-RESP/AC-01; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#responsibleLifecyclePreservesTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Поставити, замінити та зняти відповідального без зміни тимчасового використання",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:28:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1291,
      "acId": "AC-01",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати responsibleLifecyclePreservesTemporaryUse",
          "expectedText": "Поставити, замінити та зняти відповідального без зміни тимчасового використання"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:17:13.940244",
      "updatedAt": "2026-12-17T11:45:16.655311"
    },
    "TC-EQU-RESP-API-006": {
      "id": 2977,
      "testId": "TC-EQU-RESP-API-006",
      "title": "Повернення дозволяє переміщення зі збереженням відповідального",
      "description": "REQ-EQU-RESP/AC-06; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#returnAllowsRelocationAndKeepsResponsible. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Повернення дозволяє переміщення зі збереженням відповідального",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:25:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1296,
      "acId": "AC-06",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати returnAllowsRelocationAndKeepsResponsible",
          "expectedText": "Повернення дозволяє переміщення зі збереженням відповідального"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:12.664146",
      "updatedAt": "2026-12-17T11:45:14.121974"
    },
    "TC-EQU-RESP-API-003": {
      "id": 2974,
      "testId": "TC-EQU-RESP-API-003",
      "title": "Служба отримує 403 на видачу й повернення тимчасового використання",
      "description": "REQ-EQU-RESP/AC-02; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#serviceCannotAssignOrReturnTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Служба отримує 403 на видачу й повернення тимчасового використання",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:28:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1292,
      "acId": "AC-02",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати serviceCannotAssignOrReturnTemporaryUse",
          "expectedText": "Служба отримує 403 на видачу й повернення тимчасового використання"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:11.716628",
      "updatedAt": "2026-12-17T11:45:16.694988"
    },
    "TC-EQU-RESP-MIG-001": {
      "id": 3002,
      "testId": "TC-EQU-RESP-MIG-001",
      "title": "V268 зберігає legacy тимчасове використання та додає незалежне nullable FK",
      "description": "REQ-EQU-RESP/AC-12; src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#responsibleMigrationPreservesLegacyTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "V268 зберігає legacy тимчасове використання та додає незалежне nullable FK",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-MIG-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:23:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1302,
      "acId": "AC-12",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати responsibleMigrationPreservesLegacyTemporaryUse",
          "expectedText": "V268 зберігає legacy тимчасове використання та додає незалежне nullable FK"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:23:36.057068",
      "updatedAt": "2026-12-17T11:45:16.00957"
    },
    "TC-EQU-RESP-API-009": {
      "id": 3006,
      "testId": "TC-EQU-RESP-API-009",
      "title": "Лише керівник власної локації та адмін створюють осіб",
      "description": "REQ-EQU-RESP/AC-10; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#onlyOwnerAndAdminCreatePeople. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Лише керівник власної локації та адмін створюють осіб",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:30:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1300,
      "acId": "AC-10",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати onlyOwnerAndAdminCreatePeople",
          "expectedText": "Лише керівник власної локації та адмін створюють осіб"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:30:51.4699",
      "updatedAt": "2026-12-17T11:45:18.234844"
    },
    "TC-EQU-RESP-API-010": {
      "id": 3007,
      "testId": "TC-EQU-RESP-API-010",
      "title": "Служба не ставить відповідального непозначеному майну",
      "description": "REQ-EQU-RESP/AC-01; src/test/java/com/erp/tests/functional/equipment/EquipmentResponsibilityApiTest.java#serviceCannotSetResponsibleOnUnmarkedAsset. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Служба не ставить відповідального непозначеному майну",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-RESP-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:31:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1291,
      "acId": "AC-01",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати serviceCannotSetResponsibleOnUnmarkedAsset",
          "expectedText": "Служба не ставить відповідального непозначеному майну"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:30:51.792396",
      "updatedAt": "2026-12-17T11:45:18.285499"
    },
    "TC-EQU-RESP-UI-009": {
      "id": 3013,
      "testId": "TC-EQU-RESP-UI-009",
      "title": "Керівник через bulk видає та знімає тимчасове використання непозначеного майна",
      "description": "REQ-EQU-RESP/AC-03; src/test/java/com/erp/tests/ui/EquipmentResponsibilityUiTest.java#ownerBulkAssignsAndClearsTemporaryUse. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Керівник через bulk видає та знімає тимчасове використання непозначеного майна",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-RESP-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T14:37:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1293,
      "acId": "AC-03",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати ownerBulkAssignsAndClearsTemporaryUse",
          "expectedText": "Керівник через bulk видає та знімає тимчасове використання непозначеного майна"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T12:33:06.876993",
      "updatedAt": "2026-12-17T12:41:17.257649"
    }
  },
  "drafts": {
    "TC-EQU-RESP-API-011": {
      "id": 3011,
      "testId": "TC-EQU-RESP-API-011",
      "title": "Комплект з тимчасово виданим компонентом не переміщується",
      "description": "Запланована Java автоматизація: kitWithTemporarilyUsedPartCannotMove. Публічні API забороняють assign окремого компонента в комплекті та додавання вже виданого компонента. Потрібен погоджений відтворюваний arrange цього legacy-стану; прямі зміни ERP БД не використовуються. План Java: EquipmentResponsibilityApiTest.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
      "testData": null,
      "expectedResult": "Відмова без relocation і без змін комплекту, його компонентів та контролю.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": "Публічні API забороняють assign окремого компонента в комплекті та додавання вже виданого компонента. Потрібен погоджений відтворюваний arrange цього legacy-стану; прямі зміни ERP БД не використовуються. План Java: EquipmentResponsibilityApiTest.",
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1295,
      "acId": "AC-05",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власний комплект і стан з одним виданим компонентом; зберегти kit/parts/control snapshot; виконати реальний send комплекту.",
          "expectedText": "Відмова без relocation і без змін комплекту, його компонентів та контролю."
        }
      ],
      "createdAt": "2026-12-17T11:35:10.076005",
      "updatedAt": "2026-12-17T11:35:10.100453"
    },
    "TC-EQU-RESP-UI-008": {
      "id": 3012,
      "testId": "TC-EQU-RESP-UI-008",
      "title": "Змішана bulk-вибірка показує попередження X/Y і змінює лише дозволене майно",
      "description": "Запланована Java автоматизація: mixedBulkWarningAndEligibleSave. Поточна вітрина не дає такого bulk-flow. Користувач уточнив: форма відсіює сторонні ID. Очікується реалізація UI. План Java: EquipmentResponsibilityUiTest.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DRAFT",
      "testType": "UI",
      "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
      "testData": null,
      "expectedResult": "Над кнопками Відповідального буде змінено для 1 з 2 одиниць; своє майно змінене, стороннє незмінне.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": "Поточна вітрина не дає такого bulk-flow. Користувач уточнив: форма відсіює сторонні ID. Очікується реалізація UI. План Java: EquipmentResponsibilityUiTest.",
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1291,
      "acId": "AC-01",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Служба обирає своє позначене і стороннє майно; відкриває Редагувати вибране; встановлює особу і зберігає; повторні GET обох одиниць.",
          "expectedText": "Над кнопками Відповідального буде змінено для 1 з 2 одиниць; своє майно змінене, стороннє незмінне."
        }
      ],
      "createdAt": "2026-12-17T11:35:10.355956",
      "updatedAt": "2026-12-17T11:45:11.311976"
    }
  },
  "retired": {
    "TC-EQU-RESP-UI-005": {
      "id": 2984,
      "testId": "TC-EQU-RESP-UI-005",
      "title": "Служба відкриває форму запиту особи з трьома полями",
      "description": "Виключено з обсягу рішенням користувача 17.12.2026: запит на нову особу вирішили не робити. Історичні кроки, очікування та результати збережені; попередній FAIL не є актуальним дефектом.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DEPRECATED",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.",
      "testData": null,
      "expectedResult": "Служба відкриває форму запиту особи з трьома полями",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T13:37:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1298,
      "acId": "AC-08",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані фікстурою та виконати serviceCanOpenNewPersonRequestForm",
          "expectedText": "Служба відкриває форму запиту особи з трьома полями"
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Зміни відповідають контракту, контроль незмінний, створені локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T11:18:14.819573",
      "updatedAt": "2026-12-17T12:34:26.038825"
    },
    "TC-EQU-RESP-UI-006": {
      "id": 3009,
      "testId": "TC-EQU-RESP-UI-006",
      "title": "Запит особи доставляється лише керівнику вибраної локації та з’являється у Потребує уваги",
      "description": "Виключено з обсягу рішенням користувача 17.12.2026: запит на нову особу вирішили не робити. Історичні кроки, очікування та результати збережені; попередній FAIL не є актуальним дефектом.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DEPRECATED",
      "testType": "UI",
      "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
      "testData": null,
      "expectedResult": "Керівник Y отримує запит, X не отримує; служба бачить точний текст очікування. Запит не прив’язаний до майна.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": "Заблоковано відсутнім entrypoint запиту особи; спочатку UI-005. Потрібні API контракт і cleanup запитів.",
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1298,
      "acId": "AC-08",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити + Запит на нову особу; вибрати власну динамічну локацію Y, унікальне ПІБ і коментар; надіслати; перевірити дзвіночки керівника Y та контрольного X, блок Потребує уваги служби.",
          "expectedText": "Керівник Y отримує запит, X не отримує; служба бачить точний текст очікування. Запит не прив’язаний до майна."
        }
      ],
      "createdAt": "2026-12-17T11:35:09.408288",
      "updatedAt": "2026-12-17T12:34:26.550676"
    },
    "TC-EQU-RESP-UI-007": {
      "id": 3010,
      "testId": "TC-EQU-RESP-UI-007",
      "title": "Оброблено з коментарем сповіщає службу і прибирає очікування; особу можна призначити",
      "description": "Виключено з обсягу рішенням користувача 17.12.2026: запит на нову особу вирішили не робити. Історичні кроки, очікування та результати збережені; попередній FAIL не є актуальним дефектом.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "DEPRECATED",
      "testType": "UI",
      "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
      "testData": null,
      "expectedResult": "Коментар доставлений службі, очікування зникає; особу можна призначити. Статус Відхилено відсутній.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": "Залежить від UI-006, реалізації workflow й відомого cleanup-контракту. План Java: EquipmentResponsibilityUiTest; не вважається виконуваною автоматизацією.",
      "automation": false,
      "apiAutomationIds": [],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1299,
      "acId": "AC-09",
      "featureDbId": 236,
      "featureId": "REQ-EQU-RESP",
      "featureTitle": "Відповідальний та тимчасове використання майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати відкритий власний запит; керівник створює особу, пише коментар і натискає Оброблено. Служба читає сповіщення, Потребує уваги, призначає особу. Повторити обробку без створення з причиною у коментарі.",
          "expectedText": "Коментар доставлений службі, очікування зникає; особу можна призначити. Статус Відхилено відсутній."
        }
      ],
      "createdAt": "2026-12-17T11:35:09.723555",
      "updatedAt": "2026-12-17T12:34:27.042873"
    }
  },
  "counts": {
    "FAIL": 4,
    "PASS": 12
  },
  "readbackVerified": true
}
```
