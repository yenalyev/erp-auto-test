# CPMA-6637 TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 239,
    "featureId": "REQ-EQU-SCAT",
    "title": "CPMA-6637: Категорії служби для позначеного майна",
    "description": "Внутрішній довідник служби, категоризація позначеного майна, UI/Excel та ізоляція доступу.",
    "documentation": "# CPMA-6637: Категорії служби для позначеного майна\n\nBusiness ID: `REQ-EQU-SCAT`. Джерело: наданий користувачем опис CPMA-6637, 17.12.2026.\n\nСлужба має власний плоский довідник внутрішніх категорій. Назва обов’язкова й унікальна без урахування регістру в межах служби. Майно має не більше однієї категорії служби, лише якщо позначене цією службою. Загальна категорія майна, власність, позначка служби й право списання не змінюються від категоризації. Доступ мають будь-які співробітники відповідної служби й адміністратор; сторонні служби й керівники локацій не бачать категорій через UI або API.\n\nЯвне уточнення користувача 17.12.2026: майно, позначене як службове й приналежне до служби А, ця служба може категоризувати однією зі своїх створених і керованих категорій. Категорія Б не підходить для майна А; служба Б не категоризує майно з позначкою А. Приналежність у сценарії відтворена полем `service=A`; фізична локація майна є окремою сутністю. Це уточнення первинного правила, а не заміна очікувань реалізацією.\n\n## Критерії приймання\n\n| AC | Контракт |\n|---|---|\n| AC-01 | Співробітник служби створює категорію з новою назвою: вона збережена у списку з кількістю 0. Список має Назва / Одиниць майна / Створено / дії та пошук за назвою. |\n| AC-02 | Створення або перейменування на наявну назву без урахування регістру відхиляється з помилкою «Категорія «{назва}» вже існує у вашій службі». Порожня назва: «Вкажіть назву категорії». Скасування редагування не змінює назви. |\n| AC-03 | Однакова назва в різних службах дозволена; довідники незалежні. |\n| AC-04 | Перейменована категорія показує нову назву на всіх пов’язаних одиницях у вітрині. |\n| AC-05 | Видалення категорії з майном потребує діалогу з назвою й кількістю, попередження про зняття категорії та збереження майна й позначки. Після підтвердження категорія видалена, на майні «—», позначка служби збережена. |\n| AC-06 | Порожня категорія видаляється одразу, без діалогу підтвердження. |\n| AC-07 | Для 3 вибраних одиниць, 2 з яких позначені службою, масова категоризація змінює лише ці 2. До збереження показане попередження X/Y та інвентарні номери непозначених одиниць. |\n| AC-08 | «Не змінювати» є типовим вибором; збереження інших полів не змінює різні категорії вибраного майна. |\n| AC-09 | «Без категорії (прибрати)» очищає категорію всіх вибраних позначених службою одиниць; інші одиниці незмінні. |\n| AC-10 | «+ Нова категорія…» у масовому редагуванні створює категорію з тими самими валідаціями, одразу обирає її; збереження ставить її на вибране позначене майно. |\n| AC-11 | Вітрина «Майно служби» має колонку «Категорія служби» після «Категорії», бейдж або «—». Фільтр «Усі категорії служби» дозволяє категорію/«Без категорії служби», поєднується з іншими фільтрами. Кількість збігається з довідником; число у довіднику веде на вітрину з відповідним фільтром. |\n| AC-12 | Зняття позначки служби очищає категорію; повторне позначення не відновлює її. |\n| AC-13 | Стороння служба або керівник локації не бачать категорій служби A в UI; API відповідає 403/404. Доступ до фізичного майна не відкриває внутрішній довідник іншої служби. |\n| AC-14 | Адміністратор у майні служби бачить колонку й фільтр «Категорія служби». |\n| AC-15 | Реальний Excel-експорт вітрини містить колонку «Категорія служби» та правильну категорію відповідного майна. |\n\n## Автоматизація й ризики\n\n`ServiceCategoryApiTest` перевіряє API, збереження, ізоляцію й права; `ServiceCategoryUiTest` — реальні UI дії та Excel через POI. Дані створюються ADMIN у динамічних локаціях, службах і контрольному дереві; доступ налаштовується scoped permission actors. Cleanup повторно читає категорії, обладнання, моделі, користувачів і архівовані локації.\n\nКонкурентний ризик: одночасне створення однакових назв із різним регістром; очікується рівно одна категорія, контрольована відмова іншого запиту. Дві різні назви мають зберегтись обидві. Перекриття HTTP інтервалів не доводить перекриття транзакцій БД. Перевірка не змінює складські залишки.\n\nПрочитана реалізація може відрізнятися від контракту. Це фіксується у результатах, без зміни очікувань під реалізацію. Детальний зв’язок AC → TC → метод → результат у звіті прогону.\n",
    "module": "EQU",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1328,
        "acId": "AC-01",
        "text": "Співробітник служби створює категорію з новою назвою: вона збережена у списку з кількістю 0. Список має Назва / Одиниць майна / Створено / дії та пошук за назвою.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-API-007",
          "TC-EQU-SCAT-UI-001"
        ]
      },
      {
        "id": 1329,
        "acId": "AC-02",
        "text": "Створення або перейменування на наявну назву без урахування регістру відхиляється з помилкою «Категорія «{назва}» вже існує у вашій службі». Порожня назва: «Вкажіть назву категорії». Скасування редагування не змінює назви.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-API-008",
          "TC-EQU-SCAT-UI-002"
        ]
      },
      {
        "id": 1330,
        "acId": "AC-03",
        "text": "Однакова назва в різних службах дозволена; довідники незалежні.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-API-001"
        ]
      },
      {
        "id": 1331,
        "acId": "AC-04",
        "text": "Перейменована категорія показує нову назву на всіх пов’язаних одиницях у вітрині.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-API-002",
          "TC-EQU-SCAT-UI-003"
        ]
      },
      {
        "id": 1332,
        "acId": "AC-05",
        "text": "Видалення категорії з майном потребує діалогу з назвою й кількістю, попередження про зняття категорії та збереження майна й позначки. Після підтвердження категорія видалена, на майні «—», позначка служби збережена.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-UI-004"
        ]
      },
      {
        "id": 1333,
        "acId": "AC-06",
        "text": "Порожня категорія видаляється одразу, без діалогу підтвердження.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-UI-005"
        ]
      },
      {
        "id": 1334,
        "acId": "AC-07",
        "text": "Для 3 вибраних одиниць, 2 з яких позначені службою, масова категоризація змінює лише ці 2. До збереження показане попередження X/Y та інвентарні номери непозначених одиниць.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-API-003",
          "TC-EQU-SCAT-API-010",
          "TC-EQU-SCAT-UI-006"
        ]
      },
      {
        "id": 1335,
        "acId": "AC-08",
        "text": "«Не змінювати» є типовим вибором; збереження інших полів не змінює різні категорії вибраного майна.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-UI-007"
        ]
      },
      {
        "id": 1336,
        "acId": "AC-09",
        "text": "«Без категорії (прибрати)» очищає категорію всіх вибраних позначених службою одиниць; інші одиниці незмінні.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": []
      },
      {
        "id": 1337,
        "acId": "AC-10",
        "text": "«+ Нова категорія…» у масовому редагуванні створює категорію з тими самими валідаціями, одразу обирає її; збереження ставить її на вибране позначене майно.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-UI-008",
          "TC-EQU-SCAT-UI-013"
        ]
      },
      {
        "id": 1338,
        "acId": "AC-11",
        "text": "Вітрина «Майно служби» має колонку «Категорія служби» після «Категорії», бейдж або «—». Фільтр «Усі категорії служби» дозволяє категорію/«Без категорії служби», поєднується з іншими фільтрами. Кількість збігається з довідником; число у довіднику веде на вітрину з відповідним фільтром.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-UI-010"
        ]
      },
      {
        "id": 1339,
        "acId": "AC-12",
        "text": "Зняття позначки служби очищає категорію; повторне позначення не відновлює її.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-API-004",
          "TC-EQU-SCAT-API-009"
        ]
      },
      {
        "id": 1340,
        "acId": "AC-13",
        "text": "Стороння служба або керівник локації не бачать категорій служби A в UI; API відповідає 403/404. Доступ до фізичного майна не відкриває внутрішній довідник іншої служби.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-API-005",
          "TC-EQU-SCAT-API-006",
          "TC-EQU-SCAT-UI-012",
          "TC-EQU-SCAT-UI-014"
        ]
      },
      {
        "id": 1341,
        "acId": "AC-14",
        "text": "Адміністратор у майні служби бачить колонку й фільтр «Категорія служби».",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-UI-009"
        ]
      },
      {
        "id": 1342,
        "acId": "AC-15",
        "text": "Реальний Excel-експорт вітрини містить колонку «Категорія служби» та правильну категорію відповідного майна.",
        "featureDbId": 239,
        "featureId": "REQ-EQU-SCAT",
        "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
        "testIds": [
          "TC-EQU-SCAT-UI-011"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 3038,
      "testId": "TC-EQU-SCAT-API-008",
      "title": "Конкурентна унікальність назв і збереження сумісних створень",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-02; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#concurrentUniqueNamesStayUniqueAndDistinctNamesPersist. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Конкурентна унікальність назв і збереження сумісних створень",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:52:41",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1329,
      "acId": "AC-02",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати concurrentUniqueNamesStayUniqueAndDistinctNamesPersist",
          "expectedText": "Конкурентна унікальність назв і збереження сумісних створень"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.911978",
      "updatedAt": "2026-12-17T15:18:28.222465"
    },
    {
      "id": 3036,
      "testId": "TC-EQU-SCAT-API-006",
      "title": "Співробітник Б не читає й не змінює категорії А",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#foreignServiceCannotReadOrMutateCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Співробітник Б не читає й не змінює категорії А",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:53:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1340,
      "acId": "AC-13",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати foreignServiceCannotReadOrMutateCategory",
          "expectedText": "Співробітник Б не читає й не змінює категорії А"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.643326",
      "updatedAt": "2026-12-17T15:18:28.131463"
    },
    {
      "id": 3035,
      "testId": "TC-EQU-SCAT-API-005",
      "title": "Керівник локації не читає довідник чужої служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#locationEditorCannotReadServiceCategoryDirectory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Керівник локації не читає довідник чужої служби",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:53:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1340,
      "acId": "AC-13",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати locationEditorCannotReadServiceCategoryDirectory",
          "expectedText": "Керівник локації не читає довідник чужої служби"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.59083",
      "updatedAt": "2026-12-17T15:18:28.226818"
    },
    {
      "id": 3034,
      "testId": "TC-EQU-SCAT-API-003",
      "title": "Змішане призначення та очищення змінює лише позначені одиниці",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#mixedAssignAndClearOnlyTouchMarkedUnits. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Змішане призначення та очищення змінює лише позначені одиниці",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:54:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1334,
      "acId": "AC-07",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати mixedAssignAndClearOnlyTouchMarkedUnits",
          "expectedText": "Змішане призначення та очищення змінює лише позначені одиниці"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.116791",
      "updatedAt": "2026-12-17T15:18:27.310449"
    },
    {
      "id": 3031,
      "testId": "TC-EQU-SCAT-API-001",
      "title": "Обов’язкова назва, унікальність у службі та незалежність A/B",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-03; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Обов’язкова назва, унікальність у службі та незалежність A/B",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:54:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1330,
      "acId": "AC-03",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices",
          "expectedText": "Обов’язкова назва, унікальність у службі та незалежність A/B"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:58.920559",
      "updatedAt": "2026-12-17T15:18:27.346121"
    },
    {
      "id": 3033,
      "testId": "TC-EQU-SCAT-API-002",
      "title": "Перейменування/видалення зберігає позначку й інші бізнес-поля",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-04; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#renameAndDeleteKeepMarkAndNeighboringEquipment. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Перейменування/видалення зберігає позначку й інші бізнес-поля",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:54:54",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1331,
      "acId": "AC-04",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати renameAndDeleteKeepMarkAndNeighboringEquipment",
          "expectedText": "Перейменування/видалення зберігає позначку й інші бізнес-поля"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.016292",
      "updatedAt": "2026-12-17T15:18:27.240258"
    },
    {
      "id": 3037,
      "testId": "TC-EQU-SCAT-API-007",
      "title": "Звичайний співробітник служби підтримує власні категорії",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-01; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Звичайний співробітник служби підтримує власні категорії",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:55:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1328,
      "acId": "AC-01",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate",
          "expectedText": "Звичайний співробітник служби підтримує власні категорії"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.734967",
      "updatedAt": "2026-12-17T15:18:28.160109"
    },
    {
      "id": 3032,
      "testId": "TC-EQU-SCAT-API-004",
      "title": "Зняття й повторна позначка не відновлює категорію",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-12; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#unmarkAndRemarkNeverRestoreCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Зняття й повторна позначка не відновлює категорію",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:55:44",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1339,
      "acId": "AC-12",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати unmarkAndRemarkNeverRestoreCategory",
          "expectedText": "Зняття й повторна позначка не відновлює категорію"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:58.932285",
      "updatedAt": "2026-12-17T15:18:27.243396"
    },
    {
      "id": 3039,
      "testId": "TC-EQU-SCAT-UI-002",
      "title": "UI порожня/дубльована назва, inline помилка та скасування",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-02; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#blankDuplicateRenameAndCancel. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "UI порожня/дубльована назва, inline помилка та скасування",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:56:09",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1329,
      "acId": "AC-02",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати blankDuplicateRenameAndCancel",
          "expectedText": "UI порожня/дубльована назва, inline помилка та скасування"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:00.449259",
      "updatedAt": "2026-12-17T15:18:29.054304"
    },
    {
      "id": 3047,
      "testId": "TC-EQU-SCAT-UI-010",
      "title": "Кількість у довіднику веде на відфільтровану вітрину",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-11; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#countLinkOpensServiceAssetsFilteredByCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Кількість у довіднику веде на відфільтровану вітрину",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:56:31",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1338,
      "acId": "AC-11",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати countLinkOpensServiceAssetsFilteredByCategory",
          "expectedText": "Кількість у довіднику веде на відфільтровану вітрину"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.891218",
      "updatedAt": "2026-12-17T15:18:30.90981"
    },
    {
      "id": 3040,
      "testId": "TC-EQU-SCAT-UI-001",
      "title": "UI створення, пошук, нульова кількість та повторне читання",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-01; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#createSearchAndZeroCount. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "UI створення, пошук, нульова кількість та повторне читання",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:56:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1328,
      "acId": "AC-01",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати createSearchAndZeroCount",
          "expectedText": "UI створення, пошук, нульова кількість та повторне читання"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:00.449238",
      "updatedAt": "2026-12-17T15:18:29.059136"
    },
    {
      "id": 3043,
      "testId": "TC-EQU-SCAT-UI-005",
      "title": "Порожня категорія видаляється без підтвердження",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-06; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#deleteEmptyCategoryWithoutConfirmation. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Порожня категорія видаляється без підтвердження",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:57:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1333,
      "acId": "AC-06",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати deleteEmptyCategoryWithoutConfirmation",
          "expectedText": "Порожня категорія видаляється без підтвердження"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.222954",
      "updatedAt": "2026-12-17T15:18:30.020548"
    },
    {
      "id": 3042,
      "testId": "TC-EQU-SCAT-UI-004",
      "title": "Видалення використаної категорії з підтвердженням і скасуванням",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-05; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#deleteUsedCategoryWithConfirmation. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Видалення використаної категорії з підтвердженням і скасуванням",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:03:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1332,
      "acId": "AC-05",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати deleteUsedCategoryWithConfirmation",
          "expectedText": "Видалення використаної категорії з підтвердженням і скасуванням"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:00.546523",
      "updatedAt": "2026-12-17T15:18:30.065551"
    },
    {
      "id": 3048,
      "testId": "TC-EQU-SCAT-UI-011",
      "title": "Excel вітрини містить категорію та правильне значення",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-15; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#downloadedExcelContainsServiceCategoryAndValue. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Excel вітрини містить категорію та правильне значення",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-011"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:58:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1342,
      "acId": "AC-15",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати downloadedExcelContainsServiceCategoryAndValue",
          "expectedText": "Excel вітрини містить категорію та правильне значення"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.91079",
      "updatedAt": "2026-12-17T15:18:31.737579"
    },
    {
      "id": 3045,
      "testId": "TC-EQU-SCAT-UI-008",
      "title": "Нова категорія у bulk одразу вибрана і зберігається на майні",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-10; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#inlineCreateSelectsAndAssignsCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Нова категорія у bulk одразу вибрана і зберігається на майні",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:59:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1337,
      "acId": "AC-10",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати inlineCreateSelectsAndAssignsCategory",
          "expectedText": "Нова категорія у bulk одразу вибрана і зберігається на майні"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.238467",
      "updatedAt": "2026-12-17T15:18:30.857757"
    },
    {
      "id": 3046,
      "testId": "TC-EQU-SCAT-UI-007",
      "title": "Не змінювати та явне очищення категорій через UI",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-08; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#keepDefaultAndExplicitClear. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Не змінювати та явне очищення категорій через UI",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:00:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1335,
      "acId": "AC-08",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати keepDefaultAndExplicitClear",
          "expectedText": "Не змінювати та явне очищення категорій через UI"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.304842",
      "updatedAt": "2026-12-17T15:18:30.828464"
    },
    {
      "id": 3049,
      "testId": "TC-EQU-SCAT-UI-012",
      "title": "UI керівника локації приховує внутрішні категорії служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#locationEditorCannotSeePrivateServiceCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "UI керівника локації приховує внутрішні категорії служби",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-012"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:00:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1340,
      "acId": "AC-13",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати locationEditorCannotSeePrivateServiceCategory",
          "expectedText": "UI керівника локації приховує внутрішні категорії служби"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.919002",
      "updatedAt": "2026-12-17T15:18:31.750464"
    },
    {
      "id": 3044,
      "testId": "TC-EQU-SCAT-UI-006",
      "title": "Масове редагування 2 із 3 із попередженням до збереження",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#mixedBulkShowsWarningAndChangesOnlyTwo. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Масове редагування 2 із 3 із попередженням до збереження",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:12:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1334,
      "acId": "AC-07",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати mixedBulkShowsWarningAndChangesOnlyTwo",
          "expectedText": "Масове редагування 2 із 3 із попередженням до збереження"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.225273",
      "updatedAt": "2026-12-17T15:18:30.012176"
    },
    {
      "id": 3041,
      "testId": "TC-EQU-SCAT-UI-003",
      "title": "Перейменування через UI оновлює бейдж на майні служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-04; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#renameAppearsOnServiceAsset. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Перейменування через UI оновлює бейдж на майні служби",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:02:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1331,
      "acId": "AC-04",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати renameAppearsOnServiceAsset",
          "expectedText": "Перейменування через UI оновлює бейдж на майні служби"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:00.511295",
      "updatedAt": "2026-12-17T15:18:29.894874"
    },
    {
      "id": 3050,
      "testId": "TC-EQU-SCAT-UI-009",
      "title": "Колонка та комбіновані фільтри категорії у вітрині ADMIN",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-14; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#serviceAssetsColumnAndCombinedCategoryFilters. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Колонка та комбіновані фільтри категорії у вітрині ADMIN",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:02:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1341,
      "acId": "AC-14",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати serviceAssetsColumnAndCombinedCategoryFilters",
          "expectedText": "Колонка та комбіновані фільтри категорії у вітрині ADMIN"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.922817",
      "updatedAt": "2026-12-17T15:18:30.853373"
    },
    {
      "id": 3058,
      "testId": "TC-EQU-SCAT-API-009",
      "title": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-12; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:01:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1339,
      "acId": "AC-12",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory",
          "expectedText": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:55:21.119864",
      "updatedAt": "2026-12-17T15:18:29.112908"
    },
    {
      "id": 3059,
      "testId": "TC-EQU-SCAT-UI-013",
      "title": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-10; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#inlineCategoryValidatesBlankDuplicateAndCancel. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-013"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:02:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1337,
      "acId": "AC-10",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати inlineCategoryValidatesBlankDuplicateAndCancel",
          "expectedText": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:55:23.822592",
      "updatedAt": "2026-12-17T15:18:31.81195"
    },
    {
      "id": 3060,
      "testId": "TC-EQU-SCAT-UI-014",
      "title": "Довідник служби Б у UI не показує категорії А",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#serviceBDirectoryShowsOnlyOwnCategories. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Довідник служби Б у UI не показує категорії А",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-014"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:02:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1340,
      "acId": "AC-13",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати serviceBDirectoryShowsOnlyOwnCategories",
          "expectedText": "Довідник служби Б у UI не показує категорії А"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:55:23.847216",
      "updatedAt": "2026-12-17T15:18:31.821347"
    },
    {
      "id": 2913,
      "testId": "TC-EQU-SREQ-API-010",
      "title": "Локаційний редактор не списує вільне та позначене майно",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://tcm.local/features/234\nПервинний зв’язок REQ-EQU-SREQ → AC-11 → TC-EQU-SREQ-API-010 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Локаційний редактор, який не є службою-власником позначки, отримує контрольовану відмову на RETIRED як для free, так і для marked. Дані не змінюються. Лише власні несподівано списані одиниці відновлюються ADMIN перед cleanup.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:59:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1265,
      "acId": "AC-11",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Локаційний editor з equipment.update на власній target не є службою. Не може списати вільне та позначене службою A майно. Реальний PUT /status {status:RETIRED,comment}. Soft asserts з GET: очікувані відмови не змінюють майно. Якщо продукт прийняв, ADMIN відновлює тільки власну одиницю перед receipt cleanup.",
          "expectedText": "Локаційний редактор, який не є службою-власником позначки, отримує контрольовану відмову на RETIRED як для free, так і для marked. Дані не змінюються. Лише власні несподівано списані одиниці відновлюються ADMIN перед cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:33.475209",
      "updatedAt": "2026-12-17T15:08:04.037973"
    },
    {
      "id": 2924,
      "testId": "TC-EQU-SREQ-API-012",
      "title": "Позначене майно входить у лічильники й фільтри служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T16:59:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позначити майно двох власних локацій службою A. GET service dashboard overview: total=2, кожна локація count=1; assets і storage filter повертають тільки відповідні ID. Служба B має 0; непозначений контроль незмінний. Перевіряє включення позначеного майна в counters/де майно/фільтри; власне майно на службі окремо не створюється.",
          "expectedText": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:24:33.930612",
      "updatedAt": "2026-12-17T15:08:04.16206"
    },
    {
      "id": 2914,
      "testId": "TC-EQU-SREQ-API-011",
      "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "B без manage не знімає A. A з належними правами на фізичну локацію успішно знімає власну позначку; одиниця вільна для A/B, інші бізнес-поля й контроль незмінні. Це сценарій ролей, не повна перевірка заборони делегованому адміністратору B.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-011"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:00:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позначити одиницю A на фізичній target. B має decide B і update/read на target, але effective equipment.service.manage=false: multipart edit serviceId=null відхилено, GET незмінний. A має decide A та update/read/service.manage на target, effective права підтверджені API: той самий multipart edit успішний. GET лише service=null, фізичні поля й контроль незмінні, free A/B містять одиницю. Старий 400 A без manage — помилка передумови. Не перевіряє B з делегованим адміністративним manage.",
          "expectedText": "B без manage не знімає A. A з належними правами на фізичну локацію успішно знімає власну позначку; одиниця вільна для A/B, інші бізнес-поля й контроль незмінні. Це сценарій ролей, не повна перевірка заборони делегованому адміністратору B."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:33.772915",
      "updatedAt": "2026-12-17T15:08:04.101965"
    },
    {
      "id": 3061,
      "testId": "TC-EQU-SCAT-API-010",
      "title": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
      "testData": null,
      "expectedResult": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SCAT-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:20:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1334,
      "acId": "AC-07",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate",
          "expectedText": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T15:18:28.912016",
      "updatedAt": "2026-12-17T15:22:00.406492"
    }
  ],
  "runs": {
    "cpma-6637-dev-r1": 746,
    "cpma-6637-supplement-r1": 747,
    "cpma-6637-bulk-r2": 752,
    "cpma-6637-confirm-r2": 755,
    "cpma-6637-bulk-r3": 756,
    "cpma-6637-service-ownership-r1": 757,
    "cpma-6637-supplement-r1-regression": 751
  },
  "latestStatuses": {
    "TC-EQU-SCAT-API-008": "PASS",
    "TC-EQU-SCAT-API-006": "FAIL",
    "TC-EQU-SCAT-API-005": "FAIL",
    "TC-EQU-SCAT-API-003": "PASS",
    "TC-EQU-SCAT-API-001": "PASS",
    "TC-EQU-SCAT-API-002": "PASS",
    "TC-EQU-SCAT-API-007": "FAIL",
    "TC-EQU-SCAT-API-004": "PASS",
    "TC-EQU-SCAT-UI-002": "PASS",
    "TC-EQU-SCAT-UI-010": "FAIL",
    "TC-EQU-SCAT-UI-001": "PASS",
    "TC-EQU-SCAT-UI-005": "PASS",
    "TC-EQU-SCAT-UI-004": "PASS",
    "TC-EQU-SCAT-UI-011": "FAIL",
    "TC-EQU-SCAT-UI-008": "PASS",
    "TC-EQU-SCAT-UI-007": "PASS",
    "TC-EQU-SCAT-UI-012": "PASS",
    "TC-EQU-SCAT-UI-006": "PASS",
    "TC-EQU-SCAT-UI-003": "FAIL",
    "TC-EQU-SCAT-UI-009": "FAIL",
    "TC-EQU-SCAT-API-009": "PASS",
    "TC-EQU-SCAT-UI-013": "PASS",
    "TC-EQU-SCAT-UI-014": "PASS",
    "TC-EQU-SREQ-API-010": "PASS",
    "TC-EQU-SREQ-API-012": "PASS",
    "TC-EQU-SREQ-API-011": "PASS",
    "TC-EQU-SCAT-API-010": "PASS"
  },
  "readbackVerified": true
}
```
