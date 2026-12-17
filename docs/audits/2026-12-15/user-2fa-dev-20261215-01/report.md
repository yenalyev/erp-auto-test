# Скинути 2FA — ретест ERP dev, 2026-12-15

**Ретест успішний: 8 PASS / 0 FAIL / 0 SKIP. Обидва повідомлені дефекти не відтворилися в цьому виконанні на dev.** Суміжна регресія: 3 PASS. Framework: 192 PASS, включно з RegressionSuiteCompletenessTest. Configuration failures/SKIP відсутні в усіх трьох прогонах. Статус продукту: перевірені сценарії відповідають контракту; повну ERP-регресію не виконували.

Запит: Доступ → Користувачі → деталі користувача → Профіль; точний напис «Скинути 2FA» та два конкурентні reset-запити без HTTP 500. Контракт: [REQ-ADM-USERS-2FA](../../../REQ-ADM-USERS-2FA.md). Попередній прогін 2026-12-07 збережено без змін.

## Середовище та scope

Фактичні frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server` підтверджені логами обох ERP-прогонів у [результатах](results-and-evidence.md). Production ERP не тестувалося. Глобальне керування профілями не потребує локацій; створено лише унікальні fixture-профілі. Cleanup: деактивація кожного створеного ID, повторний GET disabled та відсутність активних grants. Масовий sweep вимкнений.

Ризик перегонів: обидва запити видаляють один OTP credential. Два прогріті API-клієнти стартують через barrier; записуються UTC і монотонні інтервали, перевіряється HTTP-перекриття. Це не доводить перекриття транзакцій сервера. Перевіряються mandatory enrollment, недоступність ERP до його завершення та незмінність профілів/grants цілі й контролю. Одночасний reset/enrollment, чинні сесії та кілька OTP-пристроїв цим набором не перевіряються.

## Джерела коду

| SUT | Forgejo | Гілка / HEAD checkout | Ref, фактично прочитаний SHA | Оновлення |
| --- | --- | --- | --- | --- |
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | наявний `forgejo/develop`: `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d` | Fetch: authentication failed, credentials incorrect/expired. Новий SHA не отримано; свіжість не підтверджена. Дерево зі сторонніми змінами; checkout/merge не виконувалися. Локальна develop: 0 комітів поза ref, 464 позаду. |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | отриманий `forgejo/develop`: `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681` | Fetch успішний. Дерево зі сторонніми змінами; checkout/merge не виконувалися. Локальна develop: 0 комітів поза ref, 571 позаду; HEAD має 4 коміти поза ref. |

Код читався через `git show` / `git grep forgejo/develop`; продуктові файли не редагувалися. Backend: `UserController.resetMfa` → `KeycloakFacade.resetMfa`, POST `/api/v1/users/{id}/reset-mfa`, без body, право user.update. У наявному ref обробляється NotFoundException конкурентного видалення OTP. Frontend: `ResetMfaButton.tsx`, `UserUpdatePage.tsx`, `src/api/users.ts`; у прочитаному ref напис уже «Скинути 2FA». Код не доводить розгортання цих змін на dev.

## AC → TC → автотест → результат

До запуску всі нижчеперелічені перевірки були заплановані. Фактичні статуси звірено з TestNG XML та Allure; докази кожного методу — [результати й докази](results-and-evidence.md).

| AC | TC | Метод | Фактичний результат |
| --- | --- | --- | --- |
| AC-01 | TC-UI-USR-2FA-001 | UserMfaResetUiTest.profileShowsRequested2faButtonLabel | PASS: точний напис «Скинути 2FA», screenshot |
| AC-02 | TC-UI-USR-2FA-002 | UserMfaResetUiTest.resetRequiresNewAuthenticatorAndPreservesAccess | PASS: UI reset=200; mandatory enrollment/me=401; старий TOTP відхилено, новий працює; контрольний TOTP і профілі/grants збережено |
| AC-03 | TC-USR-2FA-002 | UserMfaResetApiTest.readOnlyAndAnonymousResetAreDenied | PASS: 403/401, TOTP цілі збережено |
| AC-03 | TC-UI-USR-2FA-004 | UserMfaResetUiTest.readOnlyUserCannotSeeResetButton | PASS: кнопка відсутня для читача |
| AC-04 | TC-USR-2FA-001 | UserMfaResetApiTest.repeatedResetWithoutOtpPreservesProfilesAndCredentials | PASS: 200/200; профілі/grants незмінні |
| AC-04 | TC-USR-2FA-003 | UserMfaResetApiTest.unknownUserReturnsControlledError | PASS: контрольована 4xx, контроль незмінний |
| AC-04 | TC-UI-USR-2FA-003 | UserMfaResetUiTest.cancellationKeepsExistingAuthenticator | PASS: скасування не надсилає POST; чинний TOTP працює |
| AC-05 | TC-USR-2FA-004 | UserMfaResetApiTest.concurrentResetsKeepMandatoryEnrollment | PASS: 200/200, HTTP-перекриття 553,5 мс; mandatory enrollment/me=401, профілі/grants незмінні |

Suite фічі: `user-2fa`; суміжна регресія: список, деталі, редагування профілю через підтримуваний runner; framework suite включає RegressionSuiteCompletenessTest. Повна ERP-регресія не потрібна для зміни лише тестових доказів/перевірки grants.

Усі 5 AC виконано в обсязі наведених 8 сценаріїв. Неперевірені частини: reset/enrollment одночасно, кілька OTP-пристроїв, чинні сесії після reset, вхід після reset для користувача, який ніколи не налаштовував OTP. Це не частина описаного ретесту. Клієнтське перекриття не гарантує перегонів у кожній серверній транзакції; одиничний успішний прогін не доводить відсутності всіх можливих конкурентних збоїв.

## Ретест повідомлених дефектів

1. **Неправильний напис кнопки.** Вхід ADMIN → профіль створеного користувача. Expected: «Скинути 2FA». Actual: «Скинути 2FA». PASS, [screenshot](feature/evidence/b00c99a9-f60e-4704-a000-0b5f0928d7a3-attachment.png). Попередній дефект не відтворився.
2. **HTTP 500 при конкурентному reset.** Ізольованому користувачу налаштовано TOTP, прогріто два ADMIN-клієнти, barrier → два POST без body на той самий ID. Expected: 200/200 або 200/409, без 500. Actual: 200/200; обидва стартували 2026-12-15 14:08:19.385861 UTC, завершилися 14:08:19.939851900 та 14:08:19.963157400 UTC. Перекриття 553,5 мс; новий enrollment обов'язковий, до нього /users/me=401, профілі/grants незмінні. PASS, [HTTP-інтервали](feature/evidence/517fc8d0-6dc8-4c29-a543-42b1992f793e-attachment.txt.md). Попередній дефект не відтворився; нових баг-тікетів не потрібно.

## Тестові зміни

Використано наявні runnable API/UI класи зі стабільними TestCaseId; вони вже зареєстровані в user-2fa, users, regression, UI-клас також в ui. Конкурентний тест доповнено профільними grants цілі/контролю та UTC timestamps. Очікування 200/409 збережене; HTTP 500 спричиняє FAIL. TCM script отримав параметр output-dir і унікальний default run ID, щоб нові прогони не перезаписували історію.

- [API-тести](../../../../src/test/java/com/erp/tests/functional/access/UserMfaResetApiTest.java).
- [UI-тести](../../../../src/test/java/com/erp/tests/ui/UserMfaResetUiTest.java).
- [Runner](../../../../scripts/run_user_2fa_dev.ps1), [TCM sync](../../../../scripts/sync_tcm_user_2fa.py).

Виконано `scripts/run_user_2fa_dev.ps1 -Mode feature -RunId user-2fa-dev-20261215-01`; аналогічно Mode framework (user-2fa-framework-20261215-01) та Mode regression (user-2fa-users-regression-20261215-01, спільний скомпільований BuildDirectory фічі). Останній використовує дозволений діагностичний `-Dtest=UsersAdminUiTest#usersListLanding+viewUserDetail+editUserFirstName`; suite listeners у ньому не завантажуються. Публікацію виконано явно через sync script для обох ERP-прогонів; framework — локальні перевірки, окремий ERP-прогін у TCM для нього не створювався.

## TCM

Фактичні MCP endpoint застарілі (`http://tcm.lab`, `http://localhost:8100`); використовується AI API погоджених адрес `http://tcm.local` та `http://localhost:18100`, project 1. Токени залишаються в пам'яті.

Sandbox-перевірка мережі не пройшла (DNS dev/tcm.local та timeout stage); дозволені запуски з мережевим доступом успішні. Збережені початкові `*-blocked.md` описують лише цю sandbox-спробу, а не кінцевий стан TCM. Перед записом збережено попередні об'єкти; після — повторно прочитано REQ, 5 AC, 8 TC та automation links. Результати обох виконань опубліковано з унікальними remoteRunId; matched/outOfScope/unmatched і статуси звірено повторним GET. У всіх записах environment=dev.

| TCM | Вимоги / кейси | Фіча: 8 PASS | Суміжна регресія: 3 PASS | Readback |
| --- | --- | --- | --- | --- |
| Production | [REQ / 8 TC](http://tcm.local/projects/1?feature=218) | [Прогін 620](http://tcm.local/test-runs/620) | [Прогін 619](http://tcm.local/test-runs/619) | [REQ/TC](prod-verified.md), [feature run](user-2fa-dev-20261215-01-prod-run-verified.md), [regression run](user-2fa-users-regression-20261215-01-prod-run-verified.md) |
| Stage | [REQ / 8 TC](http://localhost:18100/projects/1?feature=148) | [Прогін 298](http://localhost:18100/test-runs/298) | [Прогін 297](http://localhost:18100/test-runs/297) | [REQ/TC](stage-verified.md), [feature run](user-2fa-dev-20261215-01-stage-run-verified.md), [regression run](user-2fa-users-regression-20261215-01-stage-run-verified.md) |

Після імпорту фінально перечитано самі кейси: [production](prod-final-state.md), [stage](stage-final-state.md). Перевірено зв'язки REQ/AC/TC, automation IDs, погоджені очікування та актуальний executionStatus=PASS / executionStatusSource=AUTO для всіх 8 кейсів.

## Cleanup і статус роботи

Фіча: 13 із 13 власних профілів деактивовані; cleanupMfaUsers PASS після кожного з 8 методів, повторні GET підтверджують enabled=false та відсутність активних grants. Суміжна регресія: 2 власні профілі деактивовані, cleanupUsers PASS; додаткове повторне читання винесено в окремий доказ. [Cleanup evidence](cleanup-evidence.md), [повторний GET регресії](cleanup-regression-readback.md). Чужі дані не видалялися.

**Статус роботи агента: завершено.** Cleanup та синхронізацію обох TCM підтверджено. Перевірені сценарії продукту — PASS; описані два дефекти на dev у цьому прогоні не відтворилися. Обмеження свіжості backend-коду та неперевірені сценарії зазначені вище.
