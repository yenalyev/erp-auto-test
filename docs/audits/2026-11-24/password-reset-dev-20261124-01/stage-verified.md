# Дані TCM

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 196,
    "featureId": "REQ-ADM-USERS-RESET",
    "title": "Скинути пароль на формі користувача",
    "description": "Одноразовий тимчасовий пароль без l,I,1,O,0 та обов'язкова заміна після входу.",
    "documentation": "# REQ-ADM-USERS-RESET — «Скинути пароль» на формі користувача\n\nДжерело: запит користувача 24.11.2026. Середовище перевірки ERP: **dev**,\n`https://dev.cukerochka.sbs`, backend `/server`. Production ERP не тестується.\n\n## Бізнес-контракт\n\n- AC-01: На картці наявного користувача доступна дія «Скинути пароль» для\n  актора з правом зміни користувачів. Підтвердження виконує скидання;\n  скасування не надсилає запит і залишає поточний пароль чинним.\n- AC-02: Скидання повертає тимчасовий пароль для вибраного користувача.\n  Згенерований пароль непорожній і не містить жодного символу `l`, `I`, `1`, `O`, `0`.\n- AC-03: Поточний пароль після скидання не працює. Вхід тимчасовим паролем\n  примусово відкриває встановлення власного пароля до доступу в ERP.\n  Невідповідне підтвердження не завершує заміну. Після успішної заміни\n  працює новий пароль, старий і тимчасовий відхиляються в нових сесіях.\n- AC-04: Повторне скидання анулює попередній тимчасовий пароль. Конкурентні\n  скидання залишають рівно один чинний тимчасовий пароль; контрольний\n  користувач незмінний. Допускається контрольована відмова конфліктного запиту.\n- AC-05: Актор без права зміни користувачів і неавторизований клієнт не\n  можуть скинути пароль прямим API; у читача кнопка відсутня. Відхилена\n  операція не змінює поточний пароль. Невідомий ID дає контрольовану\n  клієнтську помилку без зміни наявного профілю.\n- AC-06: Скидання не змінює профіль, права та іншого користувача.\n  UI показує логін і тимчасовий пароль із маскуванням та перемикачем\n  видимості. Після закриття й перезавантаження діалог із секретом не відновлюється.\n\nПраво `user.update` взято з чинного frontend `CanUpdate(USER)`; для читача\nвикористовується canonical `users.read`. Каталог dev позначає керування\nкористувачами як `users.manage`; frontend перевіряє legacy-проєкцію `user::update`. Вихідний запит не задає довжину,\nскладність або строк дії: окремих assert для них немає. Одноразовість\nтрактується як непридатність тимчасового пароля після обов'язкової заміни;\nпокинута форма заміни сама по собі не вважається завершеним входом.\n\n## Покриття й запуск\n\nЗапланований зв'язок до прогону:\n\n- AC-01 → TC-UI-USR-RESET-001 / 002 → `UserPasswordResetUiTest.resetFromUserFormAndCompleteFirstLogin` / `cancelDoesNotSendResetOrChangePassword`.\n- AC-02 → TC-USR-RESET-001 → `UserPasswordResetApiTest.generatedAlphabetAndIsolation` (24 генерації; вибірка не доводить повний алфавіт генератора).\n- AC-03 → TC-USR-RESET-002 / TC-UI-USR-RESET-001 → `mandatoryChangeAndSingleUse` / реальний UI flow.\n- AC-04 → TC-USR-RESET-003 / 006 → `secondResetInvalidatesFirstTemporaryPassword` / `concurrentResetsLeaveOneUsableCredential`.\n- AC-05 → TC-USR-RESET-004 / 005 / TC-UI-USR-RESET-003 → `readOnlyAndAnonymousCannotReset` / `unknownUserDoesNotChangeExistingUser` / `readOnlyUserHasNoResetButton`.\n- AC-06 → TC-USR-RESET-001 / 006 / TC-UI-USR-RESET-001 → повторні GET профілів/grants та UI результат.\n\nКонкурентне редагування одного credential має ризик залишити кілька чинних\nрезультатів або втратити required action. Два прогріті клієнти стартують\nчерез barrier; HTTP-інтервали зберігаються в Allure. Це не доказ перекриття\nсерверних транзакцій. Контрольний користувач перевіряється окремо.\n\nТести використовують лише створені у прогоні глобальні профілі та grants;\nлокації для глобального user-admin контракту не потрібні. Cleanup деактивує\nстворені профілі, відкликає grants і підтверджує результат повторними GET.\nПаролі не записуються в діагностику або скріншоти відкритого секрету.\n\nПідтримуваний suite: `mvn test -Denv=dev -Dsuite=users`. Він включає API/UI\nскидання й регресію відкриття/редагування профілю, списку та sidebar.\nКласи додано також до `regression.xml`, API — `functional.xml`, UI — `ui.xml`.\nДодатково обов'язковий `mvn test -Dsuite=framework`.\n\nФактичні результати, обмеження, SUT SHA та синхронізація TCM зберігаються\nокремо в `docs/audits/2026-11-24/password-reset-dev-20261124-01/`.\n",
    "module": "ADM",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-ADM-USERS",
    "acceptanceCriteria": [
      {
        "id": 990,
        "acId": "AC-01",
        "text": "На картці наявного користувача актор із правом зміни користувачів може підтвердити скидання пароля. Скасування не виконує запит і залишає пароль чинним.",
        "featureDbId": 196,
        "featureId": "REQ-ADM-USERS-RESET",
        "featureTitle": "Скинути пароль на формі користувача",
        "testIds": [
          "TC-UI-USR-RESET-001",
          "TC-UI-USR-RESET-002"
        ]
      },
      {
        "id": 991,
        "acId": "AC-02",
        "text": "Скидання повертає непорожній тимчасовий пароль для вибраного користувача без символів l, I, 1, O, 0.",
        "featureDbId": 196,
        "featureId": "REQ-ADM-USERS-RESET",
        "featureTitle": "Скинути пароль на формі користувача",
        "testIds": [
          "TC-USR-RESET-001"
        ]
      },
      {
        "id": 992,
        "acId": "AC-03",
        "text": "Після скидання старий пароль не працює. Тимчасовий пароль примусово веде до заміни до доступу в ERP. Невідповідне підтвердження відхиляється. Після заміни новий пароль працює, старий і тимчасовий — ні.",
        "featureDbId": 196,
        "featureId": "REQ-ADM-USERS-RESET",
        "featureTitle": "Скинути пароль на формі користувача",
        "testIds": [
          "TC-USR-RESET-002"
        ]
      },
      {
        "id": 993,
        "acId": "AC-04",
        "text": "Повторне скидання анулює попередній тимчасовий пароль. Конкурентні скидання залишають рівно один чинний тимчасовий пароль без зміни контрольного користувача; конфлікт може отримати контрольовану відмову.",
        "featureDbId": 196,
        "featureId": "REQ-ADM-USERS-RESET",
        "featureTitle": "Скинути пароль на формі користувача",
        "testIds": [
          "TC-USR-RESET-003",
          "TC-USR-RESET-006"
        ]
      },
      {
        "id": 994,
        "acId": "AC-05",
        "text": "Без права зміни користувачів кнопку не видно і прямий API заборонено; анонімний запит відхилено. Відмова не змінює пароль. Невідомий ID дає контрольовану клієнтську помилку без впливу на наявні профілі.",
        "featureDbId": 196,
        "featureId": "REQ-ADM-USERS-RESET",
        "featureTitle": "Скинути пароль на формі користувача",
        "testIds": [
          "TC-UI-USR-RESET-003",
          "TC-USR-RESET-004",
          "TC-USR-RESET-005"
        ]
      },
      {
        "id": 995,
        "acId": "AC-06",
        "text": "Скидання не змінює профіль, права та іншого користувача. UI показує логін і маскований тимчасовий пароль із показом/приховуванням. Закритий діалог із секретом не відновлюється після reload.",
        "featureDbId": 196,
        "featureId": "REQ-ADM-USERS-RESET",
        "featureTitle": "Скинути пароль на формі користувача",
        "testIds": []
      }
    ]
  },
  "cases": {
    "TC-USR-RESET-001": {
      "id": 2391,
      "testId": "TC-USR-RESET-001",
      "title": "Алфавіт тимчасового пароля та ізоляція профілю і grants",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserPasswordResetApiTest.java#generatedAlphabetAndIsolation. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "Кожний пароль непорожній і без l,I,1,O,0; профілі, grants і контрольний пароль незмінні. Вибірка не доводить всі майбутні генерації.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-RESET-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T15:06:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 991,
      "acId": "AC-02",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ціль і контрольний профіль із постійними паролями; надати цілі users.read; зберегти профілі та grants. Виконати 24 POST reset-password без body; звірити ID/логін і кожний пароль, повторні GET і вхід контрольного користувача.",
          "expectedText": "Кожний пароль непорожній і без l,I,1,O,0; профілі, grants і контрольний пароль незмінні. Вибірка не доводить всі майбутні генерації."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:08.756806",
      "updatedAt": "2026-11-24T13:10:53.978305"
    },
    "TC-USR-RESET-002": {
      "id": 2392,
      "testId": "TC-USR-RESET-002",
      "title": "Обов'язкова заміна й одноразовість тимчасового пароля",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserPasswordResetApiTest.java#mandatoryChangeAndSingleUse. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "Старий і спожитий тимчасовий паролі відхилені; до заміни ERP me=401; mismatch відхилений; новий пароль дає me=200 для цілі.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-RESET-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T14:59:48",
      "executionStatusComment": null,
      "acceptanceCriterionId": 992,
      "acId": "AC-03",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Скинути пароль через POST без body; спробувати старий. У новій сесії ввійти тимчасовим, перевірити UPDATE_PASSWORD і недоступність ERP, відхилення mismatch; встановити власний. У нових сесіях повторити старий/тимчасовий/новий.",
          "expectedText": "Старий і спожитий тимчасовий паролі відхилені; до заміни ERP me=401; mismatch відхилений; новий пароль дає me=200 для цілі."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:13.313317",
      "updatedAt": "2026-11-24T13:10:58.491901"
    },
    "TC-USR-RESET-003": {
      "id": 2393,
      "testId": "TC-USR-RESET-003",
      "title": "Повторне скидання анулює попередній тимчасовий пароль",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserPasswordResetApiTest.java#secondResetInvalidatesFirstTemporaryPassword. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "Паролі різні; перший відхилений, другий вимагає обов'язкової заміни без ERP-сесії.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-RESET-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T15:00:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-04",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Двічі скинути пароль одного ізольованого користувача; в окремих browser contexts спробувати обидва результати.",
          "expectedText": "Паролі різні; перший відхилений, другий вимагає обов'язкової заміни без ERP-сесії."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:17.743305",
      "updatedAt": "2026-11-24T13:11:02.978117"
    },
    "TC-USR-RESET-004": {
      "id": 2394,
      "testId": "TC-USR-RESET-004",
      "title": "API забороняє reset читачеві й анонімному клієнту",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserPasswordResetApiTest.java#readOnlyAndAnonymousCannotReset. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "Читач отримує 403 без пароля, анонімний — 401; профіль і пароль цілі незмінні.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-RESET-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T15:07:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 994,
      "acId": "AC-05",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ціль і актора тільки з users.read; надіслати POST як читач і ANONYMOUS; повторити GET профілю й вхід поточним паролем цілі.",
          "expectedText": "Читач отримує 403 без пароля, анонімний — 401; профіль і пароль цілі незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:22.263866",
      "updatedAt": "2026-11-24T13:11:07.444863"
    },
    "TC-USR-RESET-005": {
      "id": 2395,
      "testId": "TC-USR-RESET-005",
      "title": "Невідомий користувач не змінює наявний профіль",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserPasswordResetApiTest.java#unknownUserDoesNotChangeExistingUser. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "Контрольований HTTP 4xx без credentials; контрольний профіль і пароль незмінні.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-RESET-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T15:00:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 994,
      "acId": "AC-05",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зберегти контрольний профіль; як ADMIN надіслати reset на випадковий UUID, перечитати профіль і ввійти чинним паролем.",
          "expectedText": "Контрольований HTTP 4xx без credentials; контрольний профіль і пароль незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:26.733729",
      "updatedAt": "2026-11-24T13:11:11.933154"
    },
    "TC-USR-RESET-006": {
      "id": 2396,
      "testId": "TC-USR-RESET-006",
      "title": "Конкурентні скидання залишають один чинний пароль",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserPasswordResetApiTest.java#concurrentResetsLeaveOneUsableCredential. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "HTTP-інтервали перекриваються; щонайменше один успіх і лише контрольовані конфлікти; рівно один повернутий credential веде до UPDATE_PASSWORD. ERP до заміни недоступна, профілі й контрольний пароль незмінні.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-RESET-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T14:59:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 993,
      "acId": "AC-04",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ціль і контроль; прогріти два незалежні API-клієнти. Випустити reset запити з barrier; зберегти початок/кінець. Перевірити кожний успішний credential новою сесією; перечитати обидва профілі й перевірити пароль контролю.",
          "expectedText": "HTTP-інтервали перекриваються; щонайменше один успіх і лише контрольовані конфлікти; рівно один повернутий credential веде до UPDATE_PASSWORD. ERP до заміни недоступна, профілі й контрольний пароль незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:31.343963",
      "updatedAt": "2026-11-24T13:11:16.436666"
    },
    "TC-UI-USR-RESET-001": {
      "id": 2397,
      "testId": "TC-UI-USR-RESET-001",
      "title": "Скидання з форми користувача та перший вхід",
      "description": "Автотест: src/test/java/com/erp/tests/ui/UserPasswordResetUiTest.java#resetFromUserFormAndCompleteFirstLogin. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "POST=200, credentials цілі; пароль масковано, перемикач відповідає результату; закритий секрет не відновлюється. Вхід вимагає заміни до ERP; потім тимчасовий відхилений, новий працює.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-USR-RESET-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T15:07:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 990,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Як ADMIN відкрити створену картку, натиснути Скинути пароль і підтвердити. Перевірити POST без body, логін, маскування й показ/приховування. Закрити та reload. Увійти отриманим паролем, встановити свій і перевірити тимчасовий/новий у нових сесіях.",
          "expectedText": "POST=200, credentials цілі; пароль масковано, перемикач відповідає результату; закритий секрет не відновлюється. Вхід вимагає заміни до ERP; потім тимчасовий відхилений, новий працює."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:35.88364",
      "updatedAt": "2026-11-24T13:11:20.970305"
    },
    "TC-UI-USR-RESET-002": {
      "id": 2398,
      "testId": "TC-UI-USR-RESET-002",
      "title": "Скасування reset зберігає поточний пароль",
      "description": "Автотест: src/test/java/com/erp/tests/ui/UserPasswordResetUiTest.java#cancelDoesNotSendResetOrChangePassword. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "Reset POST не відправлено; профіль незмінний і поточний пароль працює.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-USR-RESET-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T15:00:50",
      "executionStatusComment": null,
      "acceptanceCriterionId": 990,
      "acId": "AC-01",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити створену картку як ADMIN, відкрити підтвердження і скасувати. Перезавантажити; перевірити перехоплені запити, профіль і вхід старим паролем.",
          "expectedText": "Reset POST не відправлено; профіль незмінний і поточний пароль працює."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:40.457662",
      "updatedAt": "2026-11-24T13:11:25.640253"
    },
    "TC-UI-USR-RESET-003": {
      "id": 2399,
      "testId": "TC-UI-USR-RESET-003",
      "title": "Читач users.read не бачить кнопку reset",
      "description": "Автотест: src/test/java/com/erp/tests/ui/UserPasswordResetUiTest.java#readOnlyUserHasNoResetButton. Scope ERP: dev; credentials не зберігати в доказах.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; browser OAuth доступний; лише створені сценарієм профілі. Локації для глобального user-admin контракту не потрібні.",
      "testData": "Унікальний маркер прогону; випадкові паролі тільки в пам'яті; cleanup деактивація з повторним GET і перевіркою відкликаних grants.",
      "expectedResult": "Картка доступна для читання, кнопка Скинути пароль відсутня.",
      "tags": "password-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-USR-RESET-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T15:07:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 994,
      "acId": "AC-05",
      "featureDbId": 196,
      "featureId": "REQ-ADM-USERS-RESET",
      "featureTitle": "Скинути пароль на формі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити читача лише з users.read, увійти ним і відкрити картку іншого ізольованого користувача.",
          "expectedText": "Картка доступна для читання, кнопка Скинути пароль відсутня."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup: деактивувати створені профілі, відкликати grants; перевірити повторним GET.",
          "expectedText": "Створені профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-11-24T12:56:44.969914",
      "updatedAt": "2026-11-24T13:11:30.175548"
    }
  },
  "verified": true
}
```
