# Скинути 2FA — ERP dev — 2026-12-07

**Роботу агента завершено: виявлено два дефекти продукту.** Останній результат кожного з 8 кейсів: **6 PASS / 2 FAIL / 0 SKIP**. Суміжна регресія: 8 PASS; окремий повтор трьох сценаріїв: 3 PASS. Остаточний framework: 191 PASS, 0 FAIL/SKIP, включно з `RegressionSuiteCompletenessTest`.

ERP-прогони виконано 7 грудня; фінальна framework-перевірка завершилася **2026-12-08 09:05 Europe/Kyiv**. Поточну документацію і результати в обох TCM перечитано під час завершення роботи.

## Контракт і scope

Запит: Доступ → Користувачі → деталі користувача → Профіль; додати кнопку «Скинути 2FA».
Користувач уточнив у чаті: адміністратор із правом керування користувачами; після скидання наступний вхід вимагає повторного налаштування 2FA.
Бізнес-контракт: [REQ-ADM-USERS-2FA](../../../REQ-ADM-USERS-2FA.md).

Фактичний endpoint у конфігурації та логах запуску: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Production ERP не тестується. Production і stage нижче — лише середовища TCM.

## Джерела реалізації та свіжість

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`.
  Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево має сторонні локальні зміни.
  Локальна `develop`: `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`.
  `git fetch forgejo` завершився помилкою автентифікації: credentials incorrect/expired.
  Нова ревізія не отримана; свіжість backend не підтверджена. Наявний remote ref і фактично прочитана ревізія: `forgejo/develop`, `c12a56ac49fbd85848b2363940b9f88311f5f27e`.
  Порівняння локальної develop з наявним ref: 0 локальних комітів поза ref, 398 відсутніх локально комітів.
  Checkout/merge не виконувалися через незбережені локальні зміни та невдалий fetch.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`.
  Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево має сторонні локальні зміни.
  Локальна `develop`: `3d7bbc089eb320b8918e7a43f79492023f13a836`.
  `git fetch forgejo` успішний; отриманий SHA та фактично прочитана ревізія `forgejo/develop`: `cc99b0c837f8aa4b1951fc807b28a3d8f6234bb5`.
  Порівняння локальної develop з отриманим ref: 0 локальних комітів поза ref, 503 відсутні локально коміти.
  Checkout/merge не виконувалися через незбережені локальні зміни. Читання через `git show`/`git grep forgejo/develop`.

Знайдено `UserController.resetMfa` → `KeycloakFacade.resetMfa`: POST `/api/v1/users/{id}/reset-mfa`, право `user.update`, без request body, void-відповідь.
Для налаштованих OTP додається `CONFIGURE_TOTP` до видалення OTP credentials; без OTP метод повертається без змін.
Frontend `ResetMfaButton.tsx` / `UserUpdatePage.tsx`: permission gate CanUpdate USER, діалог, success toast; напис «Скинути MFA».
Код пояснює реалізацію; розгорнуту поведінку підтверджують лише нижченаведені прогони.

## Traceability до запуску

- AC-01 → TC-UI-USR-2FA-001 → `UserMfaResetUiTest.profileShowsRequested2faButtonLabel` — заплановано: видимість і точний напис у профілі.
- AC-02 → TC-UI-USR-2FA-002 → `UserMfaResetUiTest.resetRequiresNewAuthenticatorAndPreservesAccess` — заплановано: наявний TOTP → UI reset → mandatory setup/me=401 → новий enrollment → старий код відхилено/новий прийнято; контрольний TOTP, профілі/grants незмінні.
- AC-03 → TC-USR-2FA-002 → `UserMfaResetApiTest.readOnlyAndAnonymousResetAreDenied`; TC-UI-USR-2FA-004 → `UserMfaResetUiTest.readOnlyUserCannotSeeResetButton` — заплановано: 403/401, UI gate, збережений TOTP після відмови.
- AC-04 → TC-USR-2FA-001 / TC-USR-2FA-003 / TC-UI-USR-2FA-003 → `repeatedResetWithoutOtpPreservesProfilesAndCredentials` / `unknownUserReturnsControlledError` / `cancellationKeepsExistingAuthenticator` — заплановано: межі API, скасування, відсутність сторонніх змін.
- AC-05 → TC-USR-2FA-004 → `UserMfaResetApiTest.concurrentResetsKeepMandatoryEnrollment` — заплановано: два прогріті клієнти, barrier, перекриття HTTP, контрольований результат, mandatory enrollment/me=401.

Одночасний reset/enrollment не перевіряється цим набором. Перекриття клієнтських HTTP-інтервалів не доводить перекриття транзакцій сервера.
Вхід після reset для профілю, який ніколи не мав OTP, окремо не погоджений; не асертиться.

## Тестові активи

- [UI](../../../../src/test/java/com/erp/tests/ui/UserMfaResetUiTest.java).
- [API](../../../../src/test/java/com/erp/tests/functional/access/UserMfaResetApiTest.java).
- [Browser OAuth/TOTP helper](../../../../src/main/java/com/erp/pages/MfaLoginPage.java).
- [Підтримуваний runner](../../../../scripts/run_user_2fa_dev.ps1), постійний suite `user-2fa` та доменний `users`; класи включені до `regression`, UI-клас — до `ui`.
- [TCM sync](../../../../scripts/sync_tcm_user_2fa.py).

## TCM

Конектори налаштовані на застарілі адреси (`tcm.lab`, `localhost:8100`), тому використано погоджені AI API без розкриття токенів.
- Production: [REQ та 8 кейсів](http://tcm.local/projects/1?feature=218); [повторно прочитаний стан](prod-verified.md).
- Stage: [REQ та 8 кейсів](http://localhost:18100/projects/1?feature=148); [повторно прочитаний стан](stage-verified.md).

До реалізації перевірено відсутність наявних кейсів 2FA і прочитано батьківську `REQ-ADM-USERS`. Перед записом збережено попередні об'єкти; після запису перевірено REQ, 5 AC, 8 TC і automation links.

## Історія запусків

Перший запуск `user-2fa-dev-20261207-01`: helper спочатку читав raw secret із hidden `totpSecret`, що не є Base32. Це помилка тесту; виправлено читанням manual setup Base32. Зачеплені сценарії потребують окремого повторного прогону; історію збережено.

Другий запуск уточнив submit-селектор поточної теми Keycloak. У третьому запуску скасування пройшло, конкурентний reset довів HTTP 500; дві перевірки входу вперлися в повторне використання вже спожитого одноразового коду enrollment. Helper тепер очікує нове 30-секундне вікно; фінальний четвертий запуск підтвердив ці два сценарії. Це виправлення тестового коду, а не SUT.

- `user-2fa-dev-20261207-01`: **16 виконань: 11 PASS / 5 FAIL / 0 SKIP**. У scope фічі 3 PASS / 5 FAIL: один дефект напису та чотири помилки підготовки/входу TOTP-helper. Додатково виконано 8 PASS регресії users. [TestNG](user-2fa-dev-20261207-01/testng-results.xml), [configuration/cleanup](user-2fa-dev-20261207-01/execution-summary.md).
- `user-2fa-dev-20261207-02`: **0 PASS / 4 FAIL / 0 SKIP**, селектор submit у helper. [TestNG](user-2fa-dev-20261207-02/testng-results.xml), [configuration/cleanup](user-2fa-dev-20261207-02/execution-summary.md).
- `user-2fa-dev-20261207-03`: **1 PASS / 3 FAIL / 0 SKIP**: скасування PASS, конкурентний HTTP 500 — дефект, дві перевірки входу — непридатний повторний OTP у helper. [TestNG](user-2fa-dev-20261207-03/testng-results.xml), [configuration/cleanup](user-2fa-dev-20261207-03/execution-summary.md).
- `user-2fa-dev-20261207-04`: **2 PASS / 1 FAIL / 0 SKIP**. UI lifecycle та відмова без прав PASS; конкурентний HTTP 500 FAIL. Після конкурентного reset окремо виконані й пройдені постумови: mandatory enrollment, me=401 до налаштування, незмінні профілі цілі/контролю. Перевірка HTTP-статусів виконується після них. [TestNG](user-2fa-dev-20261207-04/testng-results.xml), [configuration/cleanup](user-2fa-dev-20261207-04/execution-summary.md).
- `user-2fa-regression-20261207-01`: **3 PASS / 0 FAIL / 0 SKIP**: список, відкриття профілю й редагування імені. [TestNG](user-2fa-regression-20261207-01/testng-results.xml).
- Framework: початкові **191 PASS** і фінальні **191 PASS**, жодного FAIL/SKIP. [Фінальні результати та completeness](user-2fa-framework-20261207-02/execution-summary.md), [фінальний TestNG](user-2fa-framework-20261207-02/testng-results.xml).

Фінальний підсумок 6/2 — це останній фактичний результат кожного кейса, а не окремий вигаданий прогін із 8 виконань. Історію FAIL збережено. Повторів незмінного дефекту напису не було. Конкурентний сценарій повторено один раз після розширення постумов, щоб перевірити security state навіть за HTTP 500.

## Фактичне покриття AC

- **AC-01 — FAIL.** TC-UI-USR-2FA-001 → `profileShowsRequested2faButtonLabel`, прогін 01: кнопка є, але напис «Скинути MFA». [Скріншот](user-2fa-dev-20261207-01/allure-results/0e41169e-634e-4b35-b47e-4fb241594cbf-attachment.png).
- **AC-02 — PASS.** TC-UI-USR-2FA-002 → `resetRequiresNewAuthenticatorAndPreservesAccess`, прогін 04: реальний POST із підтвердження, mandatory setup і me=401 до нового enrollment; старий TOTP відхилено, новий прийнято зі старим паролем; контрольний TOTP працює, профілі/grants незмінні. [Підтвердження](user-2fa-dev-20261207-04/allure-results/eb2b5ed0-1827-403e-bc2f-e0192d0b6342-attachment.png), [успіх](user-2fa-dev-20261207-04/allure-results/ad678a1f-7524-41a4-8d6a-743711792618-attachment.png), [обов'язкове налаштування, QR/коди замасковано](user-2fa-dev-20261207-04/allure-results/7d19a514-42d3-457a-ab8b-6911b2fe2194-attachment.png).
- **AC-03 — PASS.** TC-USR-2FA-002 → `readOnlyAndAnonymousResetAreDenied`, прогін 04: 403/401, профіль/grants і чинний TOTP збережено. TC-UI-USR-2FA-004 → `readOnlyUserCannotSeeResetButton`, прогін 01: читач users.read відкриває профіль без кнопки. Докази — TestNG та відповідні Allure HTTP/скріншоти в каталогах цих прогонів.
- **AC-04 — PASS.** TC-USR-2FA-001 → `repeatedResetWithoutOtpPreservesProfilesAndCredentials`, прогін 01: дві порожні 200-відповіді, профілі/grants і контроль незмінні; пароль чи вхід без початкового OTP цим кейсом не доводяться. TC-USR-2FA-003 → `unknownUserReturnsControlledError`, прогін 01: контрольований 4xx, наявний профіль незмінний. TC-UI-USR-2FA-003 → `cancellationKeepsExistingAuthenticator`, прогін 03: reset POST не надсилається, чинний TOTP дає вхід. [Скасування](user-2fa-dev-20261207-03/allure-results/fbccb107-355a-4dd3-9062-9d9c79c156b6-attachment.png).
- **AC-05 — FAIL.** TC-USR-2FA-004 → `concurrentResetsKeepMandatoryEnrollment`, прогін 04: HTTP перекриття підтверджено, отримано 200 і 500. Перевірені постумови безпеки пройшли; неконтрольована помилка залишається дефектом. [Інтервали](user-2fa-dev-20261207-04/allure-results/5845ffc9-af00-4ed8-96ec-1330e00a57df-attachment.txt), TestNG прогону 04.

Підсумок AC: **3 PASS / 2 FAIL**, без непроведених релевантних AC. Межі поза цим scope: reset/enrollment одночасно, активні сесії після reset, кілька OTP-пристроїв та вхід користувача, який раніше не мав OTP. Повна ERP-регресія не запускалася; зачеплена регресія users виконана.

## Дефекти

### 1. Напис «Скинути MFA» замість погодженого «Скинути 2FA»

Кроки: увійти адміністратором із керуванням користувачами; Доступ → Користувачі → деталі наявного користувача → Профіль.
Expected: кнопка «Скинути 2FA».
Actual: «Скинути MFA».
Вплив: невідповідність погодженому UI-тексту; операція доступна. Доказ: TC-UI-USR-2FA-001 і наведений вище скріншот. Рекомендована важливість: Minor.

### 2. Конкурентне скидання тієї самої 2FA повертає HTTP 500

Кроки: створити ізольованого користувача й налаштувати TOTP; авторизувати два ADMIN API-клієнти; через barrier одночасно надіслати POST `/api/v1/users/{id}/reset-mfa` без body для тієї самої цілі.
Expected: успіх або контрольована конфліктна відмова; обов'язкове повторне налаштування збережено.
Actual: один запит 200, другий 500, тіло `Something went wrong`. У фінальному повторі обов'язкове налаштування й me=401 до завершення збереглися, профілі цілі та контролю незмінні.
Вплив: адміністратор отримує неконтрольовану серверну помилку після дії, яка вже змінила стан 2FA. Підтвердженого обходу 2FA немає. Рекомендована важливість: Major.
Доказ: TC-USR-2FA-004, прогони 03/04, інтервали та HTTP attachments; клієнтське перекриття близько 448 мс у прогоні 04. Коренева причина без серверного трасування не підтверджена; код видалення тих самих OTP credentials пояснює можливий конфлікт, але не є доказом причини.

Продуктовий код не змінювався; зовнішні issues не створювалися. Баг-тікети надано в чаті.

## Cleanup і фінальна синхронізація TCM

У всіх чотирьох ERP-прогонах фічі — **0 configuration failures**; усі **19 cleanupMfaUsers hooks PASS**, включно з падіннями тестів. `PasswordResetFixture.cleanup` деактивував створені профілі та повторними GET підтвердив `enabled=false` і відсутність активних grants. Локації не створювалися. Секрети генератора очищаються після методу; візуально перевірено маскування QR/кодів у доказі mandatory setup.

- Production: [вимога, 5 AC і 8 кейсів](http://tcm.local/projects/1?feature=218); історія фічі [516](http://tcm.local/test-runs/516) → [518](http://tcm.local/test-runs/518) → [519](http://tcm.local/test-runs/519) → [520](http://tcm.local/test-runs/520). Регресія [517, 8 PASS](http://tcm.local/test-runs/517), окремі [515, 3 PASS](http://tcm.local/test-runs/515). [Фінальне перечитування кейсів](prod-final-state.md).
- Stage: [вимога, 5 AC і 8 кейсів](http://localhost:18100/projects/1?feature=148); історія фічі [218](http://localhost:18100/test-runs/218) → [220](http://localhost:18100/test-runs/220) → [221](http://localhost:18100/test-runs/221) → [222](http://localhost:18100/test-runs/222). Регресія [219, 8 PASS](http://localhost:18100/test-runs/219), окремі [217, 3 PASS](http://localhost:18100/test-runs/217). [Фінальне перечитування кейсів](stage-final-state.md).

Кожний import перечитано: environment=`dev`, усі фактичні результати зіставлено, unmatched/outOfScope відсутні. Скрипт використовує AI import і підтримує runner API для stage, якщо AI import повертає HTTP 405. Поточні статуси кожного з 8 кейсів, AC-зв'язки, automation links і документацію вимоги перевірено окремо. Неперевірених PASS або штучного агрегованого прогону не створено. Синхронізацію завершено.
