# Отримання з точки вильоту — прибрати «Оплата готівкою»

Дата: 2026-11-21, Europe/Kyiv. Фінальний run: crew-return-no-cash-dev-20261121-02; початковий run-01 збережений окремо.

## Scope і джерело очікувань

Явний запит користувача: прибрати галочку «Оплата готівкою» на формі «Отримання з точки вильоту».
Контракт і зв’язки: [план](../../../CREW_RETURN_NO_CASH_TEST_PLAN.md).
SUT не редагувався. ERP endpoint перевірений у dev.properties до запуску:
https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server.

## Ревізії SUT

- `tk`: branch `codex/planerka`; прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`;
  після успішного `git fetch origin`, origin/develop `e135111830cb2f6f9d4a34700df91d83942a075a`.
  Локальна develop відстає на 58 комітів, локальних комітів поза remote develop — 0.
  Checkout не оновлений: дерево містить чужі modified/untracked файли. Stash/reset/switch/merge не виконувалися.
- `tk-ui`: branch `codex/planerka`; HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`;
  після успішного fetch origin/develop `077c4e3e165461cf0c68d9b82929bbb4653daa46`.
  Локальна develop відстає на 87 комітів, локальних комітів поза remote develop — 0.
  Checkout не оновлений через чужі modified/untracked файли.
  Контракт форми й hook прочитані через `git show origin/develop:...` саме з remote SHA:
  `src/pages/relocation/input/RelocationInputForCrewForm.tsx`,
  `RelocationCreateInputCrewPage.tsx`, `useRelocationCreateInput.ts`.
- Remote форма все ще містить checkbox `#isPaidByCash` і label; hook початково надсилає
  `isPaidByCash=false`, `paidAmount=0` у POST receive. Це свідчення коду, не доказ розгортання.

## Реалізація й запуск

Розширено існуючий CrewReturnUITest (нові 005/006/007); збережено чужий
наявний search-тест 004. Нова підтримувана suite `crew-return-form.xml`
включає 001/002/003/005/006/007. Клас уже включений у regression.xml і relocations.xml.
Підготовка ADMIN; UI — новий UNIT_KOMIRNIK із правами на створені локації.
Root, warehouse, external supplier, unit/fly-point/crew та регіони створюються динамічно.
Seeder має overload із явним supplier ID. Конфігураційні склади й OWNER_1 не використовуються.

Фактична команда Maven: `test -Denv=dev -Dsuite=crew-return-form -Duse.database=false
-Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false
-Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`; Java 21,
окремі test.output.directory та allure.results.directory для збереження історії.
Listeners suite збережені; публікацію відключено свідомо, імпорт TCM окремий.
Перед запуском переглянуто BaseTest, BaseUITest, seeder, cleanup і listeners.

Framework: **145 PASS, 0 FAIL, 0 SKIP** на фінальному коді, configuration failures 0;
RegressionSuiteCompletenessTest — PASS.
[Фінальний TestNG XML](framework-final-testng-results.xml); [попередня перевірка](framework-testng-results.xml).
Перша sandbox-спроба Maven заблокована доступом до кешу .m2;
з дозволеним доступом той самий framework suite успішний.

## AC → TC → метод → результат

- AC-25 → TC-UI-CREW-RET-005 → cashPaymentAbsentOnEmptyForm → **PASS**:
  1440/390, initial і reload, checkbox та label відсутні, submit disabled.
- AC-25 → TC-UI-CREW-RET-006 → cashPaymentAbsentForUnattachedCrew → **PASS**:
  вибір екіпажу, ресурсу, кількості, приміток, 1440/390.
- AC-25 → TC-UI-CREW-RET-007 → cashPaymentAbsentForFlyPoint → **PASS**:
  вибір точки, ресурсу, кількості, приміток, 1440/390.
- AC-22, лише суміжна регресія → TC-UI-CREW-RET-001/002/003 →
  receiveFromCrewButtonVisible / happyPathUnattachedCrewReturn / happyPathAttachedCrewReturnDebitsFlyPoint
  → **PASS**: CTA, UI POST, GET збережених полів, точні Δ джерела/складу,
  прикріплений екіпаж і сусідня точка незмінні; sender точний. Повний AC-22 цим запуском не покривається.

## Межі та ризики

Ця зміна видаляє UI-control і не змінює алгоритм складського переміщення.
Новий ризик race condition відсутній; конкурентні складські операції, overship,
зміни прав, редагування, інші форми отримання та старі готівкові записи не задані запитом.
Повну ERP-регресію не запускали. Порівняння стану коду не підміняє UI-виконання.

## Фактичні результати й докази

- Фінальний dev-прогін 02: **6 PASS, 0 FAIL, 0 SKIP**, configuration failures 0.
  [TestNG](run-02/testng-results.xml), [TCM payload](run-02/tcm-results.json),
  [індекс 19 скріншотів і configuration results](run-02/evidence-index.json).
- Початковий dev-прогін 01: **6 PASS, 0 FAIL, 0 SKIP**, configuration failures 0.
  [TestNG](run-01/testng-results.xml), [індекс доказів](run-01/evidence-index.json).
  Прогін 02 потрібен після додавання exact sender і контролю сусідньої точки;
  початкові результати не перезаписані.
- AC-25 повністю перевірений у погодженому scope: 005/006/007 — PASS.
  AC-22 — лише зазначена суміжна регресія 001/002/003, PASS; повне покриття AC-22 не заявляється.
- Підтверджених продуктових дефектів у цьому scope немає. Баг-тікет не створювався.
- На dev checkbox і label відсутні; візуально переглянуті desktop/mobile скріншоти.
  Це відрізняється від прочитаного remote develop. Причина різниці ревізій розгортання
  не встановлювалася; висновок про UI спирається на реальний dev, не на локальний код.

Докази фінального прогону:

- [TC-UI-CREW-RET-007 — 1440 filled](run-02/TC-UI-CREW-RET-007-0.png).
- [TC-UI-CREW-RET-007 — 390 filled](run-02/TC-UI-CREW-RET-007-1.png).
- [TC-UI-CREW-RET-006 — 1440 filled](run-02/TC-UI-CREW-RET-006-0.png).
- [TC-UI-CREW-RET-006 — 390 filled](run-02/TC-UI-CREW-RET-006-1.png).
- [TC-UI-CREW-RET-005 — 1440 initial](run-02/TC-UI-CREW-RET-005-0.png).
- [TC-UI-CREW-RET-005 — 390 reload](run-02/TC-UI-CREW-RET-005-3.png).

## Cleanup

Обидва `cleanupCrewReturnArtifacts` — PASS, окремих configuration failures немає.
Після кожного запуску власні області видалені, локації й ресурс архівовані.
Assertions підтвердили повторним GET `active=false` кожної власної локації та ресурсу,
GET кожної видаленої області — 400/404. Дані чужих прогонів не видалялися.
Динамічний користувач деактивований, тимчасова роль видалена штатною UserFixture.
Історичні relocation/adjustment записи на архівованих тестових локаціях збережені;
cleanup не є фізичним видаленням аудиторської історії.

[Cleanup 01](run-01/cleanup-evidence.md), [Cleanup 02](run-02/cleanup-evidence.md).

## TCM

Local http://localhost:18100, project 1:

- [REQ-CREW-TRANSFER / AC-25](http://localhost:18100/features/144): погоджений контракт
  доданий до існуючої вимоги, інші AC не переписані.
- Нові [TC-UI-CREW-RET-005](http://localhost:18100/test-cases/by-test-id/TC-UI-CREW-RET-005),
  [006](http://localhost:18100/test-cases/by-test-id/TC-UI-CREW-RET-006),
  [007](http://localhost:18100/test-cases/by-test-id/TC-UI-CREW-RET-007): automation=true,
  stable IDs і методи Java збережені, feature/AC/поля перечитані.
- Актуалізовані описи наявних [001](http://localhost:18100/test-cases/by-test-id/TC-UI-CREW-RET-001),
  [002](http://localhost:18100/test-cases/by-test-id/TC-UI-CREW-RET-002),
  [003](http://localhost:18100/test-cases/by-test-id/TC-UI-CREW-RET-003).
  Старі title/expected/AC/кроки збережені; додано динамічну підготовку, GET і cleanup.
- [Прогін 01 — 419](http://localhost:18100/test-runs/419): 6 PASS;
  [перечитані вимоги/кейси/результати](local-run-01-verified.json).
- [Фінальний прогін 02 — 420](http://localhost:18100/test-runs/420): **6 PASS**;
  [readback вимоги, AC, усіх шести кейсів і прогону](local-verified.json).
  В обох імпортах matched=6, unmatched/outOfScope=0.
  Статуси всіх шести кейсів після фінального імпорту — PASS; automation=true.
  Повторних дублів вимоги, AC, кейсів або прогонів не створено.

Production TCM: [блокування DNS](production-sync-blocked.md). MCP повертає fetch failed;
поза sandbox `tcm.lab` не розв’язується (`getaddrinfo failed`). Записи не прочитані й не змінені.
[Підготовлений payload](tcm-pending-payload.json) та два payload фактичних прогонів збережені.
Для продовження потрібен доступ до `http://tcm.lab`; скрипт синхронізації
`scripts/sync_tcm_crew_return_no_cash.py --environment production --audit ... --results ...`
прочитає production записи перед зміною та перевірить збережене.

## Статус

Продукт: перевірений UI-scope на dev — PASS, нових дефектів не знайдено.
Агент: **частково виконано повний цикл** через недоступність production TCM.
Автотести, погоджений dev scope, суміжна регресія, framework і cleanup завершені.
Невиконана частина — production TCM синхронізація вимог, кейсів і двох прогонів
із подальшим readback. Це інфраструктурне блокування, не FAIL продукту.
