# CPMA-6637 TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 239,
    "featureId": "REQ-EQU-SCAT",
    "title": "CPMA-6637: Категорії служби для позначеного майна",
    "description": "Внутрішній довідник служби, категоризація позначеного майна, UI/Excel та ізоляція доступу.",
    "documentation": "# CPMA-6637: Категорії служби для позначеного майна\n\nBusiness ID: `REQ-EQU-SCAT`. Джерело: наданий користувачем опис CPMA-6637, 17.12.2026.\n\nПовний повторний виклик test-feature 18.12.2026: первинний опис надано повторно, попередні уточнення та історію збережено. Останнє явне уточнення користувача: «розглядаємо тільки Керівник локації». Отже, роль служби у чинному scope — штатний Керівник локації, призначений на цю службу; інші типи співробітників виключено за вказівкою користувача. AC-14 перевіряється окремим ADMIN автотестом `TC-EQU-SCAT-UI-015`; рольовий `UI-009` пов’язаний із AC-11.\n\nСлужба має власний плоский довідник внутрішніх категорій. Назва обов’язкова й унікальна без урахування регістру в межах служби. Майно має не більше однієї категорії служби, лише якщо позначене цією службою. Загальна категорія майна, власність, позначка служби й право списання не змінюються від категоризації. У поточному scope керування доступне штатному Керівнику локації на своїй службі та адміністратору. Категорії чужої служби не показуються у власному UI, але керівник іншої служби або звичайної локації може читати їх через API з відповіддю 200.\n\n**Погоджена поведінка, уточнення користувача 18.12.2026:** читання довідника категорій служби A через API керівником служби B або іншої локації з кодом 200 **не є багом**. Попередній висновок «витік чужого довідника» відкликано. Дозвіл стосується читання; керування чужими категоріями та їх призначення залишаються забороненими. Історичні FAIL за попереднім очікуванням 403/404 зберігаються як результати старого контракту й не є актуальними дефектами.\n\nЯвне уточнення користувача 17.12.2026: майно, позначене як службове й приналежне до служби А, ця служба може категоризувати однією зі своїх створених і керованих категорій. Категорія Б не підходить для майна А; служба Б не категоризує майно з позначкою А. Приналежність у сценарії відтворена полем `service=A`; фізична локація майна є окремою сутністю. Це уточнення первинного правила, а не заміна очікувань реалізацією.\n\nРольовий ретест за запитом користувача: перевірити саме штатну роль «Керівник локації», призначену на локацію з ознакою SERVICE. Вона не еквівалентна штучному набору `equipment.read`/`equipment.service-request.decide` без ролі. Права визначаються фактичним role definition та effective permissions; їх не додають вручну для PASS. Цей ретест перевіряє керівника служби; первинне широке формулювання про будь-якого співробітника не змінюється і не вважається доведеним одним рольовим сценарієм.\n\nІсторичний рольовий ретест 17.12.2026 охоплював раніше заявлені проблеми чужого довідника, вітрини, Excel та переходу за кількістю. Роль призначалася окремо на службу B або звичайну локацію без grant на A; для користувацьких дій — лише на службу A. Після явного погодження 18.12.2026 API-читання чужого довідника виключене з дефектів і AC-13 уточнений; історичні результати за попереднім контрактом збережені.\n\n## Критерії приймання\n\n| AC | Контракт |\n|---|---|\n| AC-01 | Керівник локації, призначений на службу, створює категорію з новою назвою: вона збережена у списку з кількістю 0. Список має Назва / Одиниць майна / Створено / дії та пошук за назвою. |\n| AC-02 | Створення або перейменування на наявну назву без урахування регістру відхиляється з помилкою «Категорія «{назва}» вже існує у вашій службі». Порожня назва: «Вкажіть назву категорії». Скасування редагування не змінює назви. |\n| AC-03 | Однакова назва в різних службах дозволена; довідники незалежні. |\n| AC-04 | Перейменована категорія показує нову назву на всіх пов’язаних одиницях у вітрині. |\n| AC-05 | Видалення категорії з майном потребує діалогу з назвою й кількістю, попередження про зняття категорії та збереження майна й позначки. Після підтвердження категорія видалена, на майні «—», позначка служби збережена. |\n| AC-06 | Порожня категорія видаляється одразу, без діалогу підтвердження. |\n| AC-07 | Для 3 вибраних одиниць, 2 з яких позначені службою, масова категоризація змінює лише ці 2. До збереження показане попередження X/Y та інвентарні номери непозначених одиниць. |\n| AC-08 | «Не змінювати» є типовим вибором; збереження інших полів не змінює різні категорії вибраного майна. |\n| AC-09 | «Без категорії (прибрати)» очищає категорію всіх вибраних позначених службою одиниць; інші одиниці незмінні. |\n| AC-10 | «+ Нова категорія…» у масовому редагуванні створює категорію з тими самими валідаціями, одразу обирає її; збереження ставить її на вибране позначене майно. |\n| AC-11 | Вітрина «Майно служби» має колонку «Категорія служби» після «Категорії», бейдж або «—». Фільтр «Усі категорії служби» дозволяє категорію/«Без категорії служби», поєднується з іншими фільтрами. Кількість збігається з довідником; число у довіднику веде на вітрину з відповідним фільтром. |\n| AC-12 | Зняття позначки служби очищає категорію; повторне позначення не відновлює її. |\n| AC-13 | У власному UI керівник іншої служби або звичайної локації не бачить категорій служби A. Читання довідника A через API для цих керівників дозволене: 200 з категоріями A, це не дефект. Створення, перейменування, видалення та призначення чужих категорій відхиляються 403/404 без змін даних. |\n| AC-14 | Адміністратор у майні служби бачить колонку й фільтр «Категорія служби». |\n| AC-15 | Реальний Excel-експорт вітрини містить колонку «Категорія служби» та правильну категорію відповідного майна. |\n\n## Автоматизація й ризики\n\n`ServiceCategoryApiTest` перевіряє API, збереження, ізоляцію й права; `ServiceCategoryUiTest` — реальні UI дії та Excel через POI. Дані створюються ADMIN у динамічних локаціях, службах і контрольному дереві; доступ налаштовується scoped permission actors. Cleanup повторно читає категорії, обладнання, моделі, користувачів і архівовані локації.\n\nКонкурентний ризик: одночасне створення однакових назв із різним регістром; очікується рівно одна категорія, контрольована відмова іншого запиту. Дві різні назви мають зберегтись обидві. Перекриття HTTP інтервалів не доводить перекриття транзакцій БД. Перевірка не змінює складські залишки.\n\nПрочитана реалізація може відрізнятися від контракту. Це фіксується у результатах, без зміни очікувань під реалізацію. Детальний зв’язок AC → TC → метод → результат у звіті прогону.\n",
    "module": "EQU",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1328,
        "acId": "AC-01",
        "text": "Керівник локації, призначений на службу, створює категорію з новою назвою: вона збережена у списку з кількістю 0. Список має Назва / Одиниць майна / Створено / дії та пошук за назвою.",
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
          "TC-EQU-SCAT-UI-009",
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
        "text": "У власному UI керівник іншої служби або звичайної локації не бачить категорій служби A. Читання довідника A через API для цих керівників дозволене: 200 з категоріями A, це не дефект. Створення, перейменування, видалення та призначення чужих категорій відхиляються 403/404 без змін даних.",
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
          "TC-EQU-SCAT-UI-015"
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
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-02; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#concurrentUniqueNamesStayUniqueAndDistinctNamesPersist. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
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
      "executionStatusAt": "2026-12-18T10:58:57",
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
      "updatedAt": "2026-12-18T09:19:47.435897"
    },
    {
      "id": 3058,
      "testId": "TC-EQU-SCAT-API-009",
      "title": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-12; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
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
      "executionStatusAt": "2026-12-18T10:59:20",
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
      "updatedAt": "2026-12-18T09:19:47.895061"
    },
    {
      "id": 3036,
      "testId": "TC-EQU-SCAT-API-006",
      "title": "Керівник служби Б читає категорії А, але не змінює їх",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#foreignServiceHeadCanReadButCannotMutateCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий. Останнє явне рішення користувача 18.12.2026: GET чужого довідника керівником локації або служби з 200 не є багом. Очікування читання змінено за погодженим контрактом; історичні FAIL з очікуванням 403/404 не є актуальними дефектами. Заборона чужих мутацій збережена.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі B без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
      "testData": null,
      "expectedResult": "Читання довідника A повертає 200 та точні категорії A; дані не змінюються. Створення/перейменування/видалення/призначення чужих категорій та підміна ID відхиляються 403/404; категорії й обладнання незмінні.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:16:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1340,
      "acId": "AC-13",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати foreignServiceHeadCanReadButCannotMutateCategory",
          "expectedText": "Керівник служби Б читає категорії А, але не змінює їх"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.643326",
      "updatedAt": "2026-12-18T09:19:47.350262"
    },
    {
      "id": 3035,
      "testId": "TC-EQU-SCAT-API-005",
      "title": "Погоджене API читання категорій чужої служби керівником локації",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#locationHeadCanReadServiceCategoryDirectory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий. Останнє явне рішення користувача 18.12.2026: GET чужого довідника керівником локації або служби з 200 не є багом. Очікування читання змінено за погодженим контрактом; історичні FAIL з очікуванням 403/404 не є актуальними дефектами. Заборона чужих мутацій збережена.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на звичайній фізичній локації без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
      "testData": null,
      "expectedResult": "Читання довідника A повертає 200 та точні категорії A; дані не змінюються.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:17:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1340,
      "acId": "AC-13",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати locationHeadCanReadServiceCategoryDirectory",
          "expectedText": "Погоджене API читання категорій чужої служби керівником локації"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.59083",
      "updatedAt": "2026-12-18T09:19:47.031681"
    },
    {
      "id": 3061,
      "testId": "TC-EQU-SCAT-API-010",
      "title": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Два окремі користувачі зі штатною роллю Керівник локації лише на службі A або B, без ручних permission keys та без equipment.update на фізичній target. ADMIN готує й повторно читає власне динамічне майно; role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:09:42",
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
      "updatedAt": "2026-12-18T09:19:48.245237"
    },
    {
      "id": 3034,
      "testId": "TC-EQU-SCAT-API-003",
      "title": "Змішане призначення та очищення змінює лише позначені одиниці",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#mixedAssignAndClearOnlyTouchMarkedUnits. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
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
      "executionStatusAt": "2026-12-18T11:02:25",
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
      "updatedAt": "2026-12-18T09:19:46.429614"
    },
    {
      "id": 3031,
      "testId": "TC-EQU-SCAT-API-001",
      "title": "Обов’язкова назва, унікальність у службі та незалежність A/B",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-03; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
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
      "executionStatusAt": "2026-12-18T11:02:51",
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
      "updatedAt": "2026-12-18T09:19:46.215532"
    },
    {
      "id": 3033,
      "testId": "TC-EQU-SCAT-API-002",
      "title": "Перейменування/видалення зберігає позначку й інші бізнес-поля",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-04; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#renameAndDeleteKeepMarkAndNeighboringEquipment. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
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
      "executionStatusAt": "2026-12-18T11:03:08",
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
      "updatedAt": "2026-12-18T09:19:46.516324"
    },
    {
      "id": 3037,
      "testId": "TC-EQU-SCAT-API-007",
      "title": "Керівник локації (служби) підтримує власні категорії зі стандартною роллю",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-01; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#serviceLocationHeadCanMaintainOwnCategories. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Ретест на прямий запит користувача: Керівник локації (служби). API-007 історично отримав 403 для explicit read/decide актора БЕЗ цієї ролі; такий FAIL не підтверджує дефект керівника служби. UI-001 історично виконувався ADMIN. Історія збережена; новий прогін окремий. Інші співробітники виключені з поточного scope за уточненням користувача.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; штатна роль Керівник локації лише на власній динамічній службі A; без вручну доданих permission keys. Role definition, grant і effective permissions збережені; фізична target та служба B без equipment.update.",
      "testData": null,
      "expectedResult": "Керівник локації (служби) підтримує власні категорії зі стандартною роллю",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:03:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1328,
      "acId": "AC-01",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати serviceLocationHeadCanMaintainOwnCategories",
          "expectedText": "Керівник локації (служби) підтримує власні категорії зі стандартною роллю"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.734967",
      "updatedAt": "2026-12-18T09:19:47.342297"
    },
    {
      "id": 3032,
      "testId": "TC-EQU-SCAT-API-004",
      "title": "Зняття й повторна позначка не відновлює категорію",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-12; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#unmarkAndRemarkNeverRestoreCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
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
      "executionStatusAt": "2026-12-18T11:04:16",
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
      "updatedAt": "2026-12-18T09:19:46.540805"
    },
    {
      "id": 3089,
      "testId": "TC-EQU-SCAT-UI-015",
      "title": "ADMIN бачить колонку, бейдж і комбінує фільтри категорії служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-14; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#administratorSeesServiceCategoryColumnAndFilters. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN у workspace власної динамічної служби A з категоризованим і некатегоризованим позначеним майном; жодних фіксованих location ID.",
      "testData": null,
      "expectedResult": "ADMIN бачить колонку, бейдж і комбінує фільтри категорії служби",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SCAT-UI-015"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:04:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1341,
      "acId": "AC-14",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати administratorSeesServiceCategoryColumnAndFilters",
          "expectedText": "ADMIN бачить колонку, бейдж і комбінує фільтри категорії служби"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-18T08:55:51.462354",
      "updatedAt": "2026-12-18T09:19:51.351242"
    },
    {
      "id": 3039,
      "testId": "TC-EQU-SCAT-UI-002",
      "title": "UI порожня/дубльована назва, inline помилка та скасування",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-02; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#blankDuplicateRenameAndCancel. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:06:33",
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
      "updatedAt": "2026-12-18T09:19:48.411672"
    },
    {
      "id": 3047,
      "testId": "TC-EQU-SCAT-UI-010",
      "title": "Кількість у довіднику веде на відфільтровану вітрину",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-11; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#countLinkOpensServiceAssetsFilteredByCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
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
      "executionStatusAt": "2026-12-18T11:05:43",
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
      "updatedAt": "2026-12-18T09:19:50.427016"
    },
    {
      "id": 3040,
      "testId": "TC-EQU-SCAT-UI-001",
      "title": "UI створення, пошук, нульова кількість та повторне читання",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-01; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#createSearchAndZeroCount. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Ретест на прямий запит користувача: Керівник локації (служби). API-007 історично отримав 403 для explicit read/decide актора БЕЗ цієї ролі; такий FAIL не підтверджує дефект керівника служби. UI-001 історично виконувався ADMIN. Історія збережена; новий прогін окремий. Інші співробітники виключені з поточного scope за уточненням користувача.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; штатна роль Керівник локації лише на власній динамічній службі A; без вручну доданих permission keys. Role definition, grant і effective permissions збережені; фізична target та служба B без equipment.update.",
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
      "executionStatusAt": "2026-12-18T11:06:38",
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
      "updatedAt": "2026-12-18T09:19:48.294401"
    },
    {
      "id": 3043,
      "testId": "TC-EQU-SCAT-UI-005",
      "title": "Порожня категорія видаляється без підтвердження",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-06; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#deleteEmptyCategoryWithoutConfirmation. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:07:48",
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
      "updatedAt": "2026-12-18T09:19:49.115703"
    },
    {
      "id": 3042,
      "testId": "TC-EQU-SCAT-UI-004",
      "title": "Видалення використаної категорії з підтвердженням і скасуванням",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-05; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#deleteUsedCategoryWithConfirmation. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:08:35",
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
      "updatedAt": "2026-12-18T09:19:49.227815"
    },
    {
      "id": 3048,
      "testId": "TC-EQU-SCAT-UI-011",
      "title": "Excel вітрини містить категорію та правильне значення",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-15; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#downloadedExcelContainsServiceCategoryAndValue. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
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
      "executionStatusAt": "2026-12-18T11:08:20",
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
      "updatedAt": "2026-12-18T09:19:50.545608"
    },
    {
      "id": 3059,
      "testId": "TC-EQU-SCAT-UI-013",
      "title": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-10; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#inlineCategoryValidatesBlankDuplicateAndCancel. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:09:30",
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
      "updatedAt": "2026-12-18T09:19:51.146138"
    },
    {
      "id": 3045,
      "testId": "TC-EQU-SCAT-UI-008",
      "title": "Нова категорія у bulk одразу вибрана і зберігається на майні",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-10; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#inlineCreateSelectsAndAssignsCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:10:34",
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
      "updatedAt": "2026-12-18T09:19:50.194815"
    },
    {
      "id": 3046,
      "testId": "TC-EQU-SCAT-UI-007",
      "title": "Не змінювати та явне очищення категорій через UI",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-08; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#keepDefaultAndExplicitClear. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:11:34",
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
      "updatedAt": "2026-12-18T09:19:49.523766"
    },
    {
      "id": 3049,
      "testId": "TC-EQU-SCAT-UI-012",
      "title": "UI керівника локації приховує внутрішні категорії служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#locationEditorCannotSeePrivateServiceCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на звичайній фізичній локації без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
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
      "executionStatusAt": "2026-12-18T11:11:14",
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
      "updatedAt": "2026-12-18T09:19:51.192208"
    },
    {
      "id": 3044,
      "testId": "TC-EQU-SCAT-UI-006",
      "title": "Масове редагування 2 із 3 із попередженням до збереження",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#mixedBulkShowsWarningAndChangesOnlyTwo. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
      "executionStatusAt": "2026-12-18T11:12:42",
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
      "updatedAt": "2026-12-18T09:19:49.426718"
    },
    {
      "id": 3041,
      "testId": "TC-EQU-SCAT-UI-003",
      "title": "Перейменування через UI оновлює бейдж на майні служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-04; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#renameAppearsOnServiceAsset. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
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
      "executionStatusAt": "2026-12-18T11:12:37",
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
      "updatedAt": "2026-12-18T09:19:48.637174"
    },
    {
      "id": 3050,
      "testId": "TC-EQU-SCAT-UI-009",
      "title": "Колонка та фільтри категорії: керівник служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-11; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#serviceAssetsColumnAndCombinedCategoryFilters. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий. Чинний кейс перевіряє AC-11 під керівником служби. Історичний ADMIN результат збережений; актуальну незалежну перевірку ADMIN AC-14 виконує UI-015.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
      "testData": null,
      "expectedResult": "Колонка та фільтри категорії: керівник служби",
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
      "executionStatusAt": "2026-12-18T11:13:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1338,
      "acId": "AC-11",
      "featureDbId": 239,
      "featureId": "REQ-EQU-SCAT",
      "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані та виконати serviceAssetsColumnAndCombinedCategoryFilters",
          "expectedText": "Колонка та фільтри категорії: керівник служби"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:50:01.922817",
      "updatedAt": "2026-12-18T09:19:50.135563"
    },
    {
      "id": 3060,
      "testId": "TC-EQU-SCAT-UI-014",
      "title": "Довідник служби Б у UI не показує категорії А",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#serviceBDirectoryShowsOnlyOwnCategories. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі B без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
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
      "executionStatusAt": "2026-12-18T11:14:19",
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
      "updatedAt": "2026-12-18T09:19:51.311187"
    },
    {
      "id": 2913,
      "testId": "TC-EQU-SREQ-API-010",
      "title": "Локаційний редактор та інша служба не списують вільне або позначене майно",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://tcm.local/features/234\nПервинний зв’язок REQ-EQU-SREQ → AC-11 → TC-EQU-SREQ-API-010 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні target/control, служби A/B та майно. Керівник локації (чинна бізнес-роль) і служба B мають equipment.update/read на target. B має equipment.service.write-off лише на B; обидва не мають decide A та service.manage target. B не має equipment.write-off на target. Effective права перевірені GET.",
      "testData": null,
      "expectedResult": "Усі чотири PUT RETIRED (editor/B × free/marked A) повертають контрольовану відмову 400/403. Повторні GET майна і контролю не змінюються. Cleanup власних даних підтверджено GET.",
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
      "executionStatusAt": "2026-12-18T11:05:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1265,
      "acId": "AC-11",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Перевірити effective права обох акторів. Кожним виконати PUT /status {status:RETIRED,comment} для власних free та marked A одиниць.",
          "expectedText": "Усі чотири запити відхилено; однаковий payload для обох ролей."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторити GET кожної одиниці й контрольного майна. При неочікуваному RETIRED відновити ADMIN перед tracked cleanup.",
          "expectedText": "Відмови зберігають бізнес-дані; контроль незмінний; cleanup підтверджений."
        }
      ],
      "createdAt": "2026-12-16T13:12:33.475209",
      "updatedAt": "2026-12-18T09:17:54.6034"
    },
    {
      "id": 2924,
      "testId": "TC-EQU-SREQ-API-012",
      "title": "Позначене майно входить у лічильники й фільтри служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:07:57",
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
      "updatedAt": "2026-12-18T09:11:43.422169"
    },
    {
      "id": 2914,
      "testId": "TC-EQU-SREQ-API-011",
      "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:08:22",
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
      "updatedAt": "2026-12-18T09:11:43.366404"
    }
  ],
  "runs": {
    "cpma-6637-dev-20261218-r1": 789,
    "cpma-6637-role-regression-20261218-r1": 786,
    "cpma-6637-head-ui-20261218-r1": 788,
    "cpma-6637-api-read-contract-20261218-r1": 790,
    "cpma-6637-role-regression-20261218-r1-regression": 787
  },
  "latestStatuses": {
    "TC-EQU-SCAT-API-008": "PASS",
    "TC-EQU-SCAT-API-009": "PASS",
    "TC-EQU-SCAT-API-006": "PASS",
    "TC-EQU-SCAT-API-005": "PASS",
    "TC-EQU-SCAT-API-010": "PASS",
    "TC-EQU-SCAT-API-003": "PASS",
    "TC-EQU-SCAT-API-001": "PASS",
    "TC-EQU-SCAT-API-002": "PASS",
    "TC-EQU-SCAT-API-007": "PASS",
    "TC-EQU-SCAT-API-004": "PASS",
    "TC-EQU-SCAT-UI-015": "FAIL",
    "TC-EQU-SCAT-UI-002": "PASS",
    "TC-EQU-SCAT-UI-010": "FAIL",
    "TC-EQU-SCAT-UI-001": "PASS",
    "TC-EQU-SCAT-UI-005": "PASS",
    "TC-EQU-SCAT-UI-004": "PASS",
    "TC-EQU-SCAT-UI-011": "FAIL",
    "TC-EQU-SCAT-UI-013": "PASS",
    "TC-EQU-SCAT-UI-008": "PASS",
    "TC-EQU-SCAT-UI-007": "PASS",
    "TC-EQU-SCAT-UI-012": "PASS",
    "TC-EQU-SCAT-UI-006": "PASS",
    "TC-EQU-SCAT-UI-003": "FAIL",
    "TC-EQU-SCAT-UI-009": "FAIL",
    "TC-EQU-SCAT-UI-014": "PASS",
    "TC-EQU-SREQ-API-010": "PASS",
    "TC-EQU-SREQ-API-012": "PASS",
    "TC-EQU-SREQ-API-011": "PASS"
  },
  "readbackVerified": true
}
```
