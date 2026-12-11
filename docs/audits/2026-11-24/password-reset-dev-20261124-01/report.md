# Скидання пароля — перевірка ERP dev, 24.11.2026

**Статус роботи агента: завершено.** За останнім виконанням кожного з 13 кейсів: **13 PASS / 0 FAIL / 0 SKIP** (9 сценаріїв фічі та 4 суміжної регресії). Доведених дефектів ERP у перевіреному scope не виявлено. Усі 6 AC мають фактичні перевірки. Це висновок про наведене покриття, а не повну ERP-регресію.

ERP: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Production ERP не використовувалася. Паролі залишалися лише в пам'яті тестів; HTTP-діагностика редагує секрети, скріншоти результату показують маскування.

## Фактичні прогони

- `01`: **9 PASS / 4 FAIL / 0 SKIP**, configuration failures 0. Три FAIL спричинені помилковим canonical ключем `user.read` замість `users.read`; четвертий — селектором, який шукав логін як окремий елемент замість рядка «Логін: …». Це помилки тестів, історію збережено.
- `02`: **7 PASS / 1 FAIL / 0 SKIP**, configuration failures 0. 24 генерації без `l,I,1,O,0`, ізоляція й повний UI flow пройшли. Залишився парсинг текстового `Access Denied` як JSON після правильного HTTP403; виправлено тест, очікування 403 збережено. Фільтр групи у suite також виконав 4 явно включені регресійні методи.
- `03`: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures 0 — точний ретест `readOnlyAndAnonymousCannotReset`: читач 403, анонімний 401; пароль цілі незмінний.
- Фінальний framework: **157 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest` PASS. [Деталі](framework-results.md).
- [Первинні статуси й зв'язок останніх результатів](execution-results.md). Кожний прогін має окремий remoteRunId; попередні FAIL не переписувалися.

## AC → TC → метод → результат і доказ

- **AC-01** → TC-UI-USR-RESET-001 / 002 → `resetFromUserFormAndCompleteFirstLogin` (02 PASS) / `cancelDoesNotSendResetOrChangePassword` (01 PASS): реальні кліки, підтвердження, скасування без POST; вхід поточним паролем після скасування.
- **AC-02** → TC-USR-RESET-001 → `generatedAlphabetAndIsolation` (02 PASS): рівно 24 успішні POST, кожний непорожній пароль без заборонених символів, ID/username відповідають цілі.
- **AC-03** → TC-USR-RESET-002 (01 PASS) / TC-UI-USR-RESET-001 (02 PASS) → `mandatoryChangeAndSingleUse` / UI flow: старий пароль відхилено; до заміни ERP me=401; mismatch відхилено; новий пароль працює, спожитий тимчасовий відхилено в нових сесіях.
- **AC-04** → TC-USR-RESET-003 / 006 (01 PASS) → `secondResetInvalidatesFirstTemporaryPassword` / `concurrentResetsLeaveOneUsableCredential`: повторний reset анулює перший; два прогріті клієнти мають перекриття HTTP, рівно один придатний пароль, контроль незмінний.
- **AC-05** → TC-USR-RESET-004 (03 PASS), 005 (01 PASS), TC-UI-USR-RESET-003 (02 PASS) → `readOnlyAndAnonymousCannotReset`, `unknownUserDoesNotChangeExistingUser`, `readOnlyUserHasNoResetButton`: заборони API/UI, невідомий UUID без впливу на контроль.
- **AC-06** → TC-USR-RESET-001 (02 PASS), 006 (01 PASS), TC-UI-USR-RESET-001 (02 PASS): повторні GET профілів і grants, контрольний пароль незмінний; логін цілі, маскування, показ/приховування, закриття й reload без відновлення секрету.

Усі методи автоматизовані, активні та мають стабільні TestCaseId. Невиконаних запланованих AC немає. Алфавіт перевірено вибіркою з 24 генерацій: це не формальний доказ для всіх майбутніх паролів. Перекриття клієнтських запитів не доводить одночасне виконання транзакцій сервера.

## Тести та запуск

- [API автотести](C:\Users\gigam\IdeaProjects\erp-auto-test\src\test\java\com\erp\tests\functional\access\UserPasswordResetApiTest.java).
- [UI автотести](C:\Users\gigam\IdeaProjects\erp-auto-test\src\test\java\com\erp\tests\ui\UserPasswordResetUiTest.java).
- [Вимоги й план покриття](C:\Users\gigam\IdeaProjects\erp-auto-test\docs\REQ-ADM-USERS-RESET.md).
- [Підтримуваний suite users](C:\Users\gigam\IdeaProjects\erp-auto-test\src\test\resources\suites\users.xml); нові класи також у regression, API у functional, UI у ui.
- Основний запуск: `mvn -o test -Denv=dev -Dsuite=users -Dtcm.enabled=false -Dsuite.artifact.sweep=false -Dtest.output.directory=target/password-reset-dev-20261124-01`.
- Ретест 02: той самий suite з `-Dgroups=password-reset-permissions`; ретест 03: `-Dtest=UserPasswordResetApiTest#readOnlyAndAnonymousCannotReset`. Діагностичний `-Dtest` не завантажує suite listeners; фактичний результат опубліковано окремим імпортом.
- Java 21; `mvn -o surefire:test -Dsuite=framework` на останньому скомпільованому коді. Відокремлені Allure каталоги: `target/password-reset-dev-20261124-01/allure-results`, `target/password-reset-dev-20261124-02/allure-results`, `target/password-reset-dev-20261124-03/allure-results`.

## Cleanup і ревізії SUT

Локації не створювалися: user-admin використовує глобальні права. Hooks деактивували лише власні профілі та відкликали grants навіть після FAIL. Окремий read-only аудит через ApiExecutor і браузерний OAuth повторними GET підтвердив **26/26 профілів disabled і без активних grants**. [Поіменні докази](cleanup-verified.md). Sweep сторонніх/історичних даних вимкнений. Продуктовий код не змінювався.

[Повні URL Forgejo, SHA, гілки й стан робочих дерев](sut-revisions.md). Backend fetch відхилено через автентифікацію: прочитано кешований `forgejo/develop` SHA `da7e4b23f3ea528d343b317451fc218c3cd8ed59`; свіжість backend не підтверджена. Frontend fetch успішний, прочитано `forgejo/develop` SHA `d7fa28c1420b7618bbe875c2d37f296719ae11cf`. Обидва checkout містять сторонні зміни й не перемикалися. Версію розгорнутого SUT не ототожнюємо з локальним кодом; висновки поведінки підтверджені запуском dev.

## TCM

- **Production**: [вимога й 9 кейсів](http://tcm.local/projects/1?feature=199); історія фічі [357](http://tcm.local/test-runs/357) → [359](http://tcm.local/test-runs/359) → [361](http://tcm.local/test-runs/361). Регресія [358](http://tcm.local/test-runs/358), [360](http://tcm.local/test-runs/360). [Фінальна перевірка 13 PASS і automation links](prod-final-state.md).
- **Stage**: [вимога й 9 кейсів](http://localhost:18100/projects/1?feature=196); історія фічі [444](http://localhost:18100/test-runs/444) → [446](http://localhost:18100/test-runs/446) → [448](http://localhost:18100/test-runs/448). Регресія [445](http://localhost:18100/test-runs/445), [447](http://localhost:18100/test-runs/447). [Фінальна перевірка 13 PASS і automation links](stage-final-state.md).
- В обох TCM project 1, ERP environment=`dev`; 6 AC, 9 активних кейсів із automation=true і API/UI посиланнями. Збережено початкові FAIL як помилки тестів та окремі ретести. MCP був налаштований на старі адреси, тому використано правильні прямі endpoints. Stage публікує через runner API; перед імпортом план створено окремим suite-запитом, щоб обійти доведене `TestPlan not found` у вкладеній транзакції. Незавершених синхронізацій немає.

## Докази UI та конкуренції

- [TC-UI-USR-RESET-001 — reset button on user form](evidence/TC-UI-USR-RESET-001-02-0.png).
- [TC-UI-USR-RESET-001 — masked one-time result](evidence/TC-UI-USR-RESET-001-02-2.png).
- [TC-UI-USR-RESET-001 — closed result stays closed after reload](evidence/TC-UI-USR-RESET-001-02-3.png).
- [TC-UI-USR-RESET-001 — forced password change](evidence/TC-UI-USR-RESET-001-02-4.png).
- [TC-UI-USR-RESET-002 — cancel available](evidence/TC-UI-USR-RESET-002-01-0.png).
- [TC-UI-USR-RESET-003 — read-only user form](evidence/TC-UI-USR-RESET-003-02-0.png).
- [TC-USR-RESET-002 — mandatory password change](evidence/TC-USR-RESET-002-01-0.png).
- [Concurrent HTTP intervals](evidence/concurrent-http-intervals.md).

Allure вихідні результати й HTTP transcripts збережені в ізольованих каталогах target кожного прогону. У звіті немає облікових даних.
