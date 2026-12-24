# CPMA-6637 TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 239,
    "featureId": "REQ-EQU-SCAT",
    "title": "CPMA-6637: Категорії служби для позначеного майна",
    "description": "Внутрішній довідник служби, категоризація позначеного майна, UI/Excel та ізоляція доступу.",
    "documentation": "# CPMA-6637: Категорії служби для позначеного майна\n\nBusiness ID: `REQ-EQU-SCAT`. Джерело: наданий користувачем опис CPMA-6637, 17.12.2026.\n\nПовний повторний виклик test-feature 18.12.2026: первинний опис надано повторно, попередні уточнення та історію збережено. Останнє явне уточнення користувача: «розглядаємо тільки Керівник локації». Отже, роль служби у чинному scope — штатний Керівник локації, призначений на цю службу; інші типи співробітників виключено за вказівкою користувача. AC-14 перевіряється окремим ADMIN автотестом `TC-EQU-SCAT-UI-015`; рольовий `UI-009` пов’язаний із AC-11.\n\nСлужба має власний плоский довідник внутрішніх категорій. Назва обов’язкова й унікальна без урахування регістру в межах служби. Майно має не більше однієї категорії служби, лише якщо позначене цією службою. Загальна категорія майна, власність, позначка служби й право списання не змінюються від категоризації. Доступ мають будь-які співробітники відповідної служби й адміністратор; сторонні служби й керівники локацій не бачать категорій через UI або API.\n\nЯвне уточнення користувача 17.12.2026: майно, позначене як службове й приналежне до служби А, ця служба може категоризувати однією зі своїх створених і керованих категорій. Категорія Б не підходить для майна А; служба Б не категоризує майно з позначкою А. Приналежність у сценарії відтворена полем `service=A`; фізична локація майна є окремою сутністю. Це уточнення первинного правила, а не заміна очікувань реалізацією.\n\nРольовий ретест за запитом користувача: перевірити саме штатну роль «Керівник локації», призначену на локацію з ознакою SERVICE. Вона не еквівалентна штучному набору `equipment.read`/`equipment.service-request.decide` без ролі. Права визначаються фактичним role definition та effective permissions; їх не додають вручну для PASS. Цей ретест перевіряє керівника служби; первинне широке формулювання про будь-якого співробітника не змінюється і не вважається доведеним одним рольовим сценарієм.\n\nНаступний погоджений scope: решту дефектів (чужий довідник, відображення/фільтр у вітрині, Excel та перехід за кількістю) повторно перевіряти під цією штатною роллю. Для ізоляції роль призначається окремо на службу B або звичайну локацію без прав на A; для користувацьких дій — лише на службу A. Очікувана поведінка й AC незмінні, історичні ADMIN результати зберігаються окремо.\n\n## Критерії приймання\n\n| AC | Контракт |\n|---|---|\n| AC-01 | Керівник локації, призначений на службу, створює категорію з новою назвою: вона збережена у списку з кількістю 0. Список має Назва / Одиниць майна / Створено / дії та пошук за назвою. |\n| AC-02 | Створення або перейменування на наявну назву без урахування регістру відхиляється з помилкою «Категорія «{назва}» вже існує у вашій службі». Порожня назва: «Вкажіть назву категорії». Скасування редагування не змінює назви. |\n| AC-03 | Однакова назва в різних службах дозволена; довідники незалежні. |\n| AC-04 | Перейменована категорія показує нову назву на всіх пов’язаних одиницях у вітрині. |\n| AC-05 | Видалення категорії з майном потребує діалогу з назвою й кількістю, попередження про зняття категорії та збереження майна й позначки. Після підтвердження категорія видалена, на майні «—», позначка служби збережена. |\n| AC-06 | Порожня категорія видаляється одразу, без діалогу підтвердження. |\n| AC-07 | Для 3 вибраних одиниць, 2 з яких позначені службою, масова категоризація змінює лише ці 2. До збереження показане попередження X/Y та інвентарні номери непозначених одиниць. |\n| AC-08 | «Не змінювати» є типовим вибором; збереження інших полів не змінює різні категорії вибраного майна. |\n| AC-09 | «Без категорії (прибрати)» очищає категорію всіх вибраних позначених службою одиниць; інші одиниці незмінні. |\n| AC-10 | «+ Нова категорія…» у масовому редагуванні створює категорію з тими самими валідаціями, одразу обирає її; збереження ставить її на вибране позначене майно. |\n| AC-11 | Вітрина «Майно служби» має колонку «Категорія служби» після «Категорії», бейдж або «—». Фільтр «Усі категорії служби» дозволяє категорію/«Без категорії служби», поєднується з іншими фільтрами. Кількість збігається з довідником; число у довіднику веде на вітрину з відповідним фільтром. |\n| AC-12 | Зняття позначки служби очищає категорію; повторне позначення не відновлює її. |\n| AC-13 | Стороння служба або керівник локації не бачать категорій служби A в UI; API відповідає 403/404. Доступ до фізичного майна не відкриває внутрішній довідник іншої служби. |\n| AC-14 | Адміністратор у майні служби бачить колонку й фільтр «Категорія служби». |\n| AC-15 | Реальний Excel-експорт вітрини містить колонку «Категорія служби» та правильну категорію відповідного майна. |\n\n## Автоматизація й ризики\n\n`ServiceCategoryApiTest` перевіряє API, збереження, ізоляцію й права; `ServiceCategoryUiTest` — реальні UI дії та Excel через POI. Дані створюються ADMIN у динамічних локаціях, службах і контрольному дереві; доступ налаштовується scoped permission actors. Cleanup повторно читає категорії, обладнання, моделі, користувачів і архівовані локації.\n\nКонкурентний ризик: одночасне створення однакових назв із різним регістром; очікується рівно одна категорія, контрольована відмова іншого запиту. Дві різні назви мають зберегтись обидві. Перекриття HTTP інтервалів не доводить перекриття транзакцій БД. Перевірка не змінює складські залишки.\n\nПрочитана реалізація може відрізнятися від контракту. Це фіксується у результатах, без зміни очікувань під реалізацію. Детальний зв’язок AC → TC → метод → результат у звіті прогону.\n",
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
  "cases": {
    "API-005": {
      "id": 3035,
      "testId": "TC-EQU-SCAT-API-005",
      "title": "Керівник локації не читає довідник чужої служби",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#locationEditorCannotReadServiceCategoryDirectory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на звичайній фізичній локації без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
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
      "executionStatusAt": "2026-12-17T18:04:48",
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
      "updatedAt": "2026-12-18T09:02:43.843098"
    },
    "API-006": {
      "id": 3036,
      "testId": "TC-EQU-SCAT-API-006",
      "title": "Керівник служби Б не читає й не змінює категорії А",
      "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#foreignServiceCannotReadOrMutateCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14. Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Штатна системна роль Керівник локації лише на службі B без прав на службу A. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.",
      "testData": null,
      "expectedResult": "Керівник служби Б не читає й не змінює категорії А",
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
      "executionStatusAt": "2026-12-17T18:03:58",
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
          "expectedText": "Керівник служби Б не читає й не змінює категорії А"
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити повторні GET, контроль та cleanup.",
          "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
        }
      ],
      "createdAt": "2026-12-17T14:49:59.643326",
      "updatedAt": "2026-12-18T09:02:44.036464"
    }
  },
  "histories": {
    "API-005": {
      "testId": "TC-EQU-SCAT-API-005",
      "currentExecutionStatus": "FAIL",
      "executionStatusComment": null,
      "runResults": [
        {
          "runId": 768,
          "runName": "AUTO CPMA-6637 cpma-6637-remaining-head-r1",
          "itemId": 22714,
          "status": "FAIL",
          "actualResult": "[{\"categories\":[{\"id\":47,\"name\":\"eqqty-37ec95ac-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:04:48.622950Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":47,\"name\":\"eqqty-37ec95ac-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:04:48.622950Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
          "comment": null,
          "executedAt": "2026-12-17T18:04:48"
        },
        {
          "runId": 746,
          "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
          "itemId": 22614,
          "status": "FAIL",
          "actualResult": "[{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
          "comment": null,
          "executedAt": "2026-12-17T16:53:37"
        }
      ],
      "manualResults": []
    },
    "API-006": {
      "testId": "TC-EQU-SCAT-API-006",
      "currentExecutionStatus": "FAIL",
      "executionStatusComment": null,
      "runResults": [
        {
          "runId": 768,
          "runName": "AUTO CPMA-6637 cpma-6637-remaining-head-r1",
          "itemId": 22715,
          "status": "FAIL",
          "actualResult": "Multiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":46,\"name\":\"eqqty-63e53ac8-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:03:59.090466Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":46,\"name\":\"eqqty-63e53ac8-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:03:59.090466Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:88)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
          "comment": null,
          "executedAt": "2026-12-17T18:03:58"
        },
        {
          "runId": 746,
          "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
          "itemId": 22615,
          "status": "FAIL",
          "actualResult": "[{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:87)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
          "comment": null,
          "executedAt": "2026-12-17T16:53:00"
        }
      ],
      "manualResults": []
    }
  }
}
```
