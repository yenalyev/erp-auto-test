# CPMA-1272 — перевірка журналу «Отримано»

Дата: 11.12.2026, Europe/Kyiv. ERP: dev, UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не тестувався.

## Контракт і scope

[Вимога та AC](../../../REQ-CPMA-1272.md). У журналі не відображаються дубль «№ від комірника» і бейдж опційних документів. Основний номер, документи та інші статуси зберігаються.

Перевірки: 1920/1280/768/375 px; OPTIONAL без зв’язків, OPTIONAL із частковим покриттям і COVERED; розгорнуті поля, reload, меню документів, перехід на накладну; API snapshots і stock. Права не змінюються; ADMIN використовує власні динамічні локації. Race-перевірка не потрібна для зміни відображення без мутацій.

## Свіжість SUT

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote `forgejo`, гілка робочого дерева `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Наявний `forgejo/develop`: `48977b6f5e98b08b08b4cf519620d2b909bd621e`; саме ця ревізія прочитана через `git show`/`git grep`. Дерево містило 102 змінені/нові записи; локальна develop має 0 комітів поза наявним ref та відстає на 437.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote `forgejo`, гілка робочого дерева `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Наявний `forgejo/develop`: `335bff491f56eab2289d298c5027e88ec0e4d332`; саме ця ревізія прочитана. Дерево містило 78 змінених/нових записів; локальна develop має 0 комітів поза наявним ref та відстає на 545.
- Для обох `git fetch forgejo` спочатку обмежив sandbox (`FETCH_HEAD: Permission denied`); дозволений повтор поза sandbox завершився `Authentication failed`: Forgejo повідомив про неправильні/прострочені credentials. Новий SHA не отримано, свіжість коду **не підтверджено**. Checkout не оновлювався через fetch failure та сторонні зміни. GitLab origin не використовувався.
- Frontend ref містить явне приховування ReceiptDocumentsBadge для OPTIONAL у `relocation-history-columns.tsx`. Це доказ доступної реалізації, а не розгортання. Backend ReceiptDocumentsService визначає OPTIONAL для необов’язкового неповного покриття; повне покриття — COVERED.

## Автоматизація і запуск

- Тест: [ReceivedJournalAppearanceUiTest.java](../../../../src/test/java/com/erp/tests/ui/ReceivedJournalAppearanceUiTest.java).
- Page Object: [ReceivedJournalPage.java](../../../../src/main/java/com/erp/pages/ReceivedJournalPage.java).
- Suites: клас доданий до `relocations`, `ui`, `regression`; група `cpma-1272`.
- Підготовка: існуючі SupplierInvoiceFlowFixture та InvoiceImportFixture, API через ApiExecutor. Зовнішні локації/ресурси не використовуються для запису; sweep чужих/історичних фікстур вимкнений.
- Прогін: `mvn test -Dsuite=relocations -Dgroups=cpma-1272 -Denv=dev -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`, окремий output `target/cpma-1272-dev-r1`.
- Публікація TCM виконується окремим перевіреним імпортом цього самого виконання. Не створювалися одноразові suite XML.
- Обов’язкові перевірки коду: suite `framework`, output `target/cpma-1272-framework-r1`. Початковий запуск sandbox зупинився на записі Maven resolver-status.properties за межами workspace до виконання тестів; повтор поза sandbox дозволений.

Початковий ERP-прогін r1: **1 PASS / 2 FAIL / 0 SKIP**, configuration failures 0, cleanup PASS. Причина двох FAIL — помилка автотесту: Playwright не підтримує Java regex-прапорець UNICODE_CASE. Виправлено прапорець без зміни очікувань; продукт за цими двома кейсами ще не оцінений. TC-003 пройшов на всіх чотирьох ширинах. [Фактичні результати r1](r1-results.md), [TestNG r1](r1-testng-results.xml). Історію збережено в TCM: production run 552, stage run 249, обидва 3/3 matched і verified readback.

Framework r1 та фінальний r2: кожен **191 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest` PASS. [Фінальний TestNG framework](framework-r2-testng-results.xml). Python-скрипти пройшли `py_compile`; змінені файли перевірені на trailing whitespace, suite XML — `git diff --check`.

ERP r2: **3 PASS / 0 FAIL / 0 SKIP**, configuration failures 0, cleanup PASS. Прогін 13:01–13:04 Europe/Kyiv повторив усі три сценарії зі свіжими власними даними. [Фактичні результати та cleanup readback](r2-results.md), [TestNG r2](r2-testng-results.xml). Окремі `target/cpma-1272-dev-r2` results та `evidence-r2` зберігають початкові докази r1. Повтор використовував наявні compiled classes у `target/cpma-1272-dev-r1`, але нові Surefire/Allure/evidence директорії; початкові результати не перезаписані.

## AC → TC → метод → фактичний результат

- AC-01 → TC-CPMA-1272-UI-001 → `keeperNumberIsNotRepeated`: **PASS**; три власні рядки, ширини 1920/1280/768/375, розгорнуті подробиці до й після reload. Основний номер лишився, дубльований підпис відсутній. [1920 px](evidence-r2/TC-CPMA-1272-UI-001-1920-1.png), [1280 px](evidence-r2/TC-CPMA-1272-UI-001-1280-1.png), [768 px](evidence-r2/TC-CPMA-1272-UI-001-768-1.png), [375 px](evidence-r2/TC-CPMA-1272-UI-001-375-1.png).
- AC-02 → TC-CPMA-1272-UI-002 → `optionalBadgeIsHiddenAndDocumentsRemainAccessible`: **PASS**; OPTIONAL без links та із частковим покриттям 2/4 на всіх чотирьох ширинах, у рядках/картках і подробицях. Меню «Деталі» та посилання часткової накладної доступні. [1920 px](evidence-r2/TC-CPMA-1272-UI-002-1920-32614.png), [375 px](evidence-r2/TC-CPMA-1272-UI-002-375-32614.png).
- AC-02, суміжна регресія → TC-CPMA-1272-UI-003 → `coveredBadgeAndInvoiceLinkRemainVisible`: **PASS**; COVERED 2/2 зі статусом «Закрито за документами», реальний перехід за посиланням на правильну накладну на всіх чотирьох ширинах. [1920 px](evidence-r2/TC-CPMA-1272-UI-003-1920.png), [375 px](evidence-r2/TC-CPMA-1272-UI-003-375.png).

Після кожного тесту API підтвердив незмінність snapshots трьох надходжень, documents і двох накладних; stock отримувача 9, контрольного ресурсу 0 та постачальника 0. Скріншоти ключових кроків і фінального стану прикріплені до Allure; 20 ключових PNG скопійовано в `evidence-r2`.

Обидві явні вимоги користувача перевірені. Окрему матрицю ролей, стани обов’язкових документів NONE/PARTIAL, експорт, інші вкладки та повну ERP-регресію не запускали: зміна стосується відображення журналу, суміжна регресія перевіряє COVERED і доступність документів. Це межі перевірки, а не підтверджений PASS цих окремих областей.

## Cleanup та TCM

Cleanup r1 та r2: **PASS**. Для r2 власні накладні 66/67 скасовані з matched=0, надходження 32613/32614/32615 видалені, залишки обнулені, ресурси 17829/17830 та локації 15902/15903/15904/15905 архівовані. Повторні GET підтвердили active=false; configuration failures 0, attachment `Supplier flow cleanup` містить errors=0. Власні історичні CANCELLED накладні збережені як аудит; сторонні дані не прибирались.

Production TCM: `http://tcm.local`, project 1, feature DB id 220. Stage TCM: `http://localhost:18100`, project 1, feature DB id 151. MCP сконфігуровані на інші адреси (`tcm.lab` / порт 8100), тому використано AI API потрібних endpoint без виведення токенів. Вимоги/кейси знайдено пошуком перед зміною; CPMA-1272 кейсів не було. Читання збережених визначень: [production](tcm-production-definitions.md), [stage](tcm-stage-definitions.md).

- Production: [вимога, 2 AC і 3 автоматизовані кейси](http://tcm.local/projects/1?feature=220); [фінальний прогін 553](http://tcm.local/test-runs/553), **3 PASS**. [Перевірений readback](cpma-1272-dev-20261211-r2-tcm-production-run.json). Початковий прогін [552](http://tcm.local/test-runs/552) збережено.
- Stage: [вимога, 2 AC і 3 автоматизовані кейси](http://localhost:18100/projects/1?feature=151); [фінальний прогін 250](http://localhost:18100/test-runs/250), **3 PASS**. [Перевірений readback](cpma-1272-dev-20261211-r2-tcm-stage-run.json). Початковий прогін [249](http://localhost:18100/test-runs/249) збережено.
- В обох імпортах 3/3 matched, unmatched/outOfScope відсутні; environment=dev; повторно прочитані результати прогону та executionStatus усіх трьох кейсів збігаються з TestNG. Автоматизація пов’язана з UI IDs; поля вимог, AC, кейсів перечитані після збереження.

## Висновок

Робота агента: **перевірки, автоматизацію, документацію, cleanup та синхронізацію TCM завершено**. Стан продукту в перевіреному scope dev: **дефектів CPMA-1272 не виявлено**, обидві явні вимоги виконуються. Обмеження: свіжість Forgejo develop не підтверджена через відмову авторизації; це не підміняло фактичний UI-прогін. Продуктовий код не змінювався.
