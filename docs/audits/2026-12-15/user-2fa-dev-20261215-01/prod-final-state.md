# Final TCM readback

```json
{
  "endpoint": "http://tcm.local",
  "verified": true,
  "feature": {
    "id": 218,
    "featureId": "REQ-ADM-USERS-2FA",
    "title": "Скинути 2FA у профілі користувача",
    "description": "Адміністратор із правом керування користувачами скидає 2FA; наступний вхід вимагає повторного налаштування.",
    "documentation": "# REQ-ADM-USERS-2FA — Скинути 2FA\n\nДжерело: запит користувача 2026-12-07, «Доступ → Користувачі → деталі користувача → Профіль», кнопка «Скинути 2FA».\nУточнення в чаті: доступ має адміністратор із правом керування користувачами; після скидання при наступному вході потрібно налаштувати 2FA знову.\n\n- **AC-01.** Адміністратор із правом керування користувачами бачить на профілі наявного користувача кнопку з написом «Скинути 2FA».\n- **AC-02.** Підтверджене скидання налаштованої 2FA стосується вибраного користувача. Наступний вхід вимагає нового налаштування автентифікатора до доступу в ERP. Після нового налаштування старий TOTP не підходить, новий дозволяє вхід із незміненим паролем. Профіль, grants і автентифікатор іншого користувача незмінні.\n- **AC-03.** Користувач без права керування користувачами не бачить кнопку; прямий API-запит заборонено. Анонімний API-запит відхилено. Відмова зберігає налаштовану 2FA цілі.\n- **AC-04.** Скасування реалізованого діалогу не надсилає reset-запит і зберігає чинний автентифікатор. Невідомий ID дає контрольовану клієнтську помилку без зміни наявного профілю. Повторне скидання користувача без OTP не змінює профіль, grants та іншого користувача.\n- **AC-05.** Два одночасні скидання налаштованої 2FA повертають успіх або контрольований конфлікт (200/409), щонайменше одне успішне; HTTP 500 неприпустимий навіть після зміни стану. Скидання не обходять обов'язкове повторне налаштування, не змінюють профілі та grants цілі й контрольного користувача.\n\nДіалог підтвердження і граничні сценарії — захисне покриття реалізованого flow. Вимога до наступного входу в AC-02 перевіряється на користувачі з налаштованою 2FA. Поведінка входу для користувача, який ніколи не налаштовував 2FA, окремо не погоджена й не асертиться.\n\nПовторний запит 2026-12-15: перевірити напис «Скинути 2FA» замість «Скинути MFA» та конкурентні reset-запити без неконтрольованого HTTP 500. Попередні результати збережені окремо від нового прогону.\n\n## Покриття\n\n- AC-01 → TC-UI-USR-2FA-001 → `UserMfaResetUiTest.profileShowsRequested2faButtonLabel`.\n- AC-02 → TC-UI-USR-2FA-002 → `UserMfaResetUiTest.resetRequiresNewAuthenticatorAndPreservesAccess`.\n- AC-03 → TC-USR-2FA-002 → `UserMfaResetApiTest.readOnlyAndAnonymousResetAreDenied`; TC-UI-USR-2FA-004 → `UserMfaResetUiTest.readOnlyUserCannotSeeResetButton`.\n- AC-04 → TC-USR-2FA-001 → `UserMfaResetApiTest.repeatedResetWithoutOtpPreservesProfilesAndCredentials`; TC-USR-2FA-003 → `UserMfaResetApiTest.unknownUserReturnsControlledError`; TC-UI-USR-2FA-003 → `UserMfaResetUiTest.cancellationKeepsExistingAuthenticator`.\n- AC-05 → TC-USR-2FA-004 → `UserMfaResetApiTest.concurrentResetsKeepMandatoryEnrollment`.\n\n## Запуск і дані\n\nПідтримувані suites `user-2fa` (фіча) і `users` (домен); класи також зареєстровані в `regression`, UI-клас — в `ui`.\nERP за замовчуванням dev: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`.\nГлобальне керування користувачами не потребує локацій. Використовуються лише ізольовані профілі з унікальним маркером; cleanup деактивує їх і перевіряє disabled та відсутність активних grants повторним GET.\nПаролі, TOTP secrets і коди залишаються в пам'яті. Enrollment-скріншоти маскують QR, secret і коди.\n\nЗміна не генерує унікальних номерів, не резервує ресурси й не змінює залишки. Основний ризик — життєвий цикл автентифікатора; послідовність reset → повторний enrollment → новий вхід перевіряється наскрізно. Конкурентні reset/reset перевіряються двома прогрітими API-клієнтами через barrier з доказом перекриття HTTP. Це не доводить перекриття серверних транзакцій; одночасний reset/enrollment не покрито.\n",
    "module": "ADM",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-ADM-USERS",
    "acceptanceCriteria": [
      {
        "id": 1156,
        "acId": "AC-01",
        "text": "Адміністратор із правом керування користувачами бачить на профілі наявного користувача кнопку з написом «Скинути 2FA».",
        "featureDbId": 218,
        "featureId": "REQ-ADM-USERS-2FA",
        "featureTitle": "Скинути 2FA у профілі користувача",
        "testIds": [
          "TC-UI-USR-2FA-001"
        ]
      },
      {
        "id": 1157,
        "acId": "AC-02",
        "text": "Підтверджене скидання налаштованої 2FA стосується вибраного користувача. Наступний вхід вимагає нового налаштування автентифікатора до доступу в ERP. Після нового налаштування старий TOTP не підходить, новий дозволяє вхід із незміненим паролем. Профіль, grants і автентифікатор іншого користувача незмінні.",
        "featureDbId": 218,
        "featureId": "REQ-ADM-USERS-2FA",
        "featureTitle": "Скинути 2FA у профілі користувача",
        "testIds": [
          "TC-UI-USR-2FA-002"
        ]
      },
      {
        "id": 1158,
        "acId": "AC-03",
        "text": "Користувач без права керування користувачами не бачить кнопку; прямий API-запит заборонено. Анонімний API-запит відхилено. Відмова зберігає налаштовану 2FA цілі.",
        "featureDbId": 218,
        "featureId": "REQ-ADM-USERS-2FA",
        "featureTitle": "Скинути 2FA у профілі користувача",
        "testIds": [
          "TC-UI-USR-2FA-004",
          "TC-USR-2FA-002"
        ]
      },
      {
        "id": 1159,
        "acId": "AC-04",
        "text": "Скасування реалізованого діалогу не надсилає reset-запит і зберігає чинний автентифікатор. Невідомий ID дає контрольовану клієнтську помилку без зміни наявного профілю. Повторне скидання користувача без OTP не змінює профіль, grants та іншого користувача.",
        "featureDbId": 218,
        "featureId": "REQ-ADM-USERS-2FA",
        "featureTitle": "Скинути 2FA у профілі користувача",
        "testIds": [
          "TC-UI-USR-2FA-003",
          "TC-USR-2FA-001",
          "TC-USR-2FA-003"
        ]
      },
      {
        "id": 1160,
        "acId": "AC-05",
        "text": "Два одночасні скидання налаштованої 2FA повертають успіх або контрольований конфлікт (200/409), щонайменше одне успішне; HTTP 500 неприпустимий навіть після зміни стану. Скидання не обходять обов'язкове повторне налаштування, не змінюють профілі та grants цілі й контрольного користувача.",
        "featureDbId": 218,
        "featureId": "REQ-ADM-USERS-2FA",
        "featureTitle": "Скинути 2FA у профілі користувача",
        "testIds": [
          "TC-USR-2FA-004"
        ]
      }
    ]
  },
  "cases": {
    "TC-UI-USR-2FA-001": {
      "id": 2695,
      "testId": "TC-UI-USR-2FA-001",
      "title": "Точний напис кнопки Скинути 2FA у профілі",
      "description": "Автотест: src/test/java/com/erp/tests/ui/UserMfaResetUiTest.java#profileShowsRequested2faButtonLabel; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "Кнопка видима з написом Скинути 2FA.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-USR-2FA-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.243818",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1156,
      "acId": "AC-01",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Як ADMIN відкрити Профіль створеного користувача; перевірити кнопку і точний напис.",
          "expectedText": "Кнопка видима з написом Скинути 2FA."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:24.170282",
      "updatedAt": "2026-12-15T14:11:58.293587"
    },
    "TC-UI-USR-2FA-002": {
      "id": 2696,
      "testId": "TC-UI-USR-2FA-002",
      "title": "Скидання налаштованої 2FA й обов'язкове повторне налаштування",
      "description": "Автотест: src/test/java/com/erp/tests/ui/UserMfaResetUiTest.java#resetRequiresNewAuthenticatorAndPreservesAccess; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "POST=200; нове налаштування обов'язкове до доступу ERP; старий код відхилено, новий дає вхід зі старим паролем. Профілі/grants незмінні, крім часу входу; контрольний TOTP працює.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-USR-2FA-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.300608",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1157,
      "acId": "AC-02",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Налаштувати TOTP цілі й контролю через browser OAuth CONFIGURE_TOTP. Зберегти профілі/grants; як ADMIN натиснути reset і підтвердити. Перевірити POST без body, success, наступний вхід і недоступність ERP до нового enrollment. Налаштувати новий TOTP; перевірити старий/новий код у новій сесії та чинний TOTP контролю; повторно GET профілі/grants.",
          "expectedText": "POST=200; нове налаштування обов'язкове до доступу ERP; старий код відхилено, новий дає вхід зі старим паролем. Профілі/grants незмінні, крім часу входу; контрольний TOTP працює."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:24.39868",
      "updatedAt": "2026-12-15T14:11:58.348757"
    },
    "TC-UI-USR-2FA-003": {
      "id": 2697,
      "testId": "TC-UI-USR-2FA-003",
      "title": "Скасування не скидає налаштований TOTP",
      "description": "Автотест: src/test/java/com/erp/tests/ui/UserMfaResetUiTest.java#cancellationKeepsExistingAuthenticator; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "POST не надсилається; TOTP і профіль збережено, крім часу входу.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-USR-2FA-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.35413",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1159,
      "acId": "AC-04",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Налаштувати TOTP цілі; відкрити підтвердження, скасувати, reload. Перевірити кількість reset POST та вхід із поточним TOTP і повторний GET.",
          "expectedText": "POST не надсилається; TOTP і профіль збережено, крім часу входу."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:24.608087",
      "updatedAt": "2026-12-15T14:11:58.398058"
    },
    "TC-UI-USR-2FA-004": {
      "id": 2698,
      "testId": "TC-UI-USR-2FA-004",
      "title": "Читач без users.update не бачить кнопку",
      "description": "Автотест: src/test/java/com/erp/tests/ui/UserMfaResetUiTest.java#readOnlyUserCannotSeeResetButton; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "Профіль доступний; кнопка reset відсутня.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-USR-2FA-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.402934",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1158,
      "acId": "AC-03",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити читача тільки з users.read; відкрити ним профіль іншого ізольованого користувача.",
          "expectedText": "Профіль доступний; кнопка reset відсутня."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:24.817146",
      "updatedAt": "2026-12-15T14:11:58.4332"
    },
    "TC-USR-2FA-001": {
      "id": 2699,
      "testId": "TC-USR-2FA-001",
      "title": "Повторний reset без OTP не змінює профілі й доступ",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserMfaResetApiTest.java#repeatedResetWithoutOtpPreservesProfilesAndCredentials; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "Обидва POST=200, порожня відповідь; профілі/grants та контроль незмінні. Контракт наступного входу без початкового OTP цим не перевіряється.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-2FA-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.437947",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1159,
      "acId": "AC-04",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ціль і контроль без TOTP; зберегти профілі та grants; двічі POST reset-mfa без body; повторно GET.",
          "expectedText": "Обидва POST=200, порожня відповідь; профілі/grants та контроль незмінні. Контракт наступного входу без початкового OTP цим не перевіряється."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:25.040559",
      "updatedAt": "2026-12-15T14:11:58.47159"
    },
    "TC-USR-2FA-002": {
      "id": 2700,
      "testId": "TC-USR-2FA-002",
      "title": "API не дозволяє скинути 2FA читачеві й анонімному клієнту",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserMfaResetApiTest.java#readOnlyAndAnonymousResetAreDenied; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "Читач=403, анонім=401; профіль/grants незмінні, чинний TOTP збережено.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-2FA-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.476825",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1158,
      "acId": "AC-03",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Налаштувати TOTP цілі. Як читач тільки з users.read та ANONYMOUS виконати POST; повторно GET; перевірити вхід із поточним TOTP.",
          "expectedText": "Читач=403, анонім=401; профіль/grants незмінні, чинний TOTP збережено."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:25.222864",
      "updatedAt": "2026-12-15T14:11:58.512967"
    },
    "TC-USR-2FA-003": {
      "id": 2701,
      "testId": "TC-USR-2FA-003",
      "title": "Невідомий ID повертає контрольовану помилку",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserMfaResetApiTest.java#unknownUserReturnsControlledError; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "HTTP 4xx; контрольний профіль незмінний.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-2FA-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.519039",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1159,
      "acId": "AC-04",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити контроль; POST reset-mfa на випадковий UUID; повторно GET контроль.",
          "expectedText": "HTTP 4xx; контрольний профіль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:25.433358",
      "updatedAt": "2026-12-15T14:11:58.55526"
    },
    "TC-USR-2FA-004": {
      "id": 2702,
      "testId": "TC-USR-2FA-004",
      "title": "Конкурентні скидання зберігають обов'язковий enrollment",
      "description": "Автотест: src/test/java/com/erp/tests/functional/access/UserMfaResetApiTest.java#concurrentResetsKeepMandatoryEnrollment; suites user-2fa/users; ERP dev.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ADMIN; browser OAuth. Лише ізольовані глобальні профілі; локації не потрібні.",
      "testData": null,
      "expectedResult": "HTTP перекриваються; щонайменше один 200, інші 200/409; HTTP 500 неприпустимий. Повторне налаштування обов'язкове до ERP; профілі та grants цілі й контролю незмінні, крім часу входу.",
      "tags": "2fa,mfa-reset,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-USR-2FA-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T14:11:58.560725",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1160,
      "acId": "AC-05",
      "featureDbId": 218,
      "featureId": "REQ-ADM-USERS-2FA",
      "featureTitle": "Скинути 2FA у профілі користувача",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Налаштувати TOTP; зберегти профілі та grants цілі й контролю; прогріти два API-клієнти ADMIN; із barrier надіслати reset тієї самої цілі, зберегти UTC і монотонні інтервали. Наступний вхід; повторно GET профілі та grants цілі й контролю.",
          "expectedText": "HTTP перекриваються; щонайменше один 200, інші 200/409; HTTP 500 неприпустимий. Повторне налаштування обов'язкове до ERP; профілі та grants цілі й контролю незмінні, крім часу входу."
        },
        {
          "stepOrder": 2,
          "actionText": "Cleanup створених профілів з повторним GET та перевіркою grants.",
          "expectedText": "Профілі disabled, активні grants відсутні."
        }
      ],
      "createdAt": "2026-12-07T15:52:25.648236",
      "updatedAt": "2026-12-15T14:11:58.600336"
    }
  }
}
```
