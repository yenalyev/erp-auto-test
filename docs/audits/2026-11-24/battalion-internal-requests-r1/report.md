# Внутрішні запити батальйонів — dev, 2026-11-24

Історичний звіт. Уточнення від 2026-11-25 дозволяє запити понад залишок;
для кількості діє [оновлений AC-05](../../../REQ-BAT-INTERNAL-REQUESTS.md).
Початкові результати й докази збережені за контрактом на час виконання.

Статус: виконання триває. До фактичного TestNG/Allure readback PASS не оголошено.

## Контракт і scope

[REQ/AC та зв'язок із тестами](../../../REQ-BAT-INTERNAL-REQUESTS.md).
9 API, 5 UI сценарії; динамічні батьківські локації, два батальйони, власні
склади, ресурси, категорії та користувачі. Права запитів scoped на конкретний
створений склад. Для фактичного відправлення постачальнику також надаються
чинні `relocation.read/create`, `inventory.read` і `location.read` на його склад.
Користувач-запитувач не отримує права inventory постачальника. Для основних
UI сценаріїв він має базові `relocation.read`, `location.read`, `resource.read`
на своєму складі; окремий TC-BIR-UI-005 перевіряє тільки права запитів.

ERP frontend: `https://dev.cukerochka.sbs` (HTTP 200 під час preflight).
Backend: `https://dev.cukerochka.sbs/server` за конфігурацією dev;
остаточно звіряється з логом виконання. Production ERP не тестується.

## Ревізії SUT

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`.
  Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`.
  Дерево містить зміни. `git fetch forgejo` відхилено: Credentials are incorrect
  or have expired. Нового SHA не отримано. Збережений `forgejo/develop`
  `87f7f38f6ece9a0eb3863be2dd0144255c912fa5`; саме його читали через `git show/grep`.
  Local develop на 232 коміти позаду цього ref, локальних комітів поза ref немає.
  Свіжість backend-коду не підтверджено. HEAD не містить LocationRequestController.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`.
  Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`.
  Fetch успішний, `forgejo/develop` оновлено з `8ba02c1c` до
  `a691d7b085645e1b56c1f315808a3b0f4338a577`; прочитано саме цей ref.
  Local develop на 321 коміт позаду, локальних комітів поза ref немає.
  Checkout не оновлено через змінене робоче дерево.

Гілки, remotes і стан перевірено перед читанням SUT. URL чинних remotes
не змінювалися, stash/reset/checkout не виконувалися. Локальний код не є
доказом ревізії розгортання dev.

## Перед запуском

- Production TCM: `http://tcm.local`, project 1, feature DB id 201.
- Stage TCM: `http://localhost:18100`, project 1, feature DB id 199.
- MCP-конектори фактично налаштовані на `http://tcm.lab` та
  `http://localhost:8100`; використано AI API правильних endpoint.
- 8 AC та спочатку 13, згодом 14 кейсів upsert/readback в обох TCM. Кейси спочатку DRAFT,
  після реалізації runnable коду ACTIVE з API/UI automation ID.
- Ранній запуск Maven не стартував через PowerShell parsing dotted `-D`;
  виправлено quoting. Перший compile виявив помилкове використання
  Playwright `Response.json()` у двох рядках нового UI тесту; виправлено
  на парсинг `Response.text()`. Продуктові тести в цих спробах не виконувалися.

## Результати

Перший фактичний прогін: **2 PASS, 2 FAIL, 9 SKIP**, із configuration failures
через помилку нового helper: `JsonPath.getLong` для nullable `relocationId`.
Виправлено на `getObject(..., Long.class)`; відновлено cleanup лише власних
артефактів за успішними POST snapshots. Категорії не можна видалити, поки на
них посилаються навіть архівовані ресурси; helper переміщує лише власні ресурси
до наявної категорії, деактивує їх, а створені категорії видаляє.

R1 recovery: 12/12 локацій GET active=false, 2 запити у CANCELLED/DECLINED,
4 ресурси GET active=false, 4 категорії відсутні у повторному списку.
[Доказ власності](r1-ownership-proof.md), [cleanup readback](r1-cleanup-recovery.md),
[TestNG та Allure r1](dev-r1-results.md).

Framework-перевірка: **157 PASS, 0 FAIL, 0 SKIP**, configuration failures немає;
`RegressionSuiteCompletenessTest` PASS. [Фактичні методи](framework-final-results.md).
Після завершення змін буде виконано остаточний framework-прогін.

Повторний dev-прогін триває. Запланована суміжна
регресія: підтримуваний `battalion-relocation-access`; framework suite та
`RegressionSuiteCompletenessTest`. Повну ERP-регресію не заплановано:
змінюються тестові активи одного домену, а продуктовий код не змінюється.

## Докази й TCM

- [Production TCM contract readback](prod-contract-readback.md).
- [Stage TCM contract readback](stage-contract-readback.md).
- [Production пошук перед upsert](prod-search.md).
- [Stage пошук перед upsert](stage-search.md).
- [Production вимога](http://tcm.local/projects/1?feature=201).
- [Stage вимога](http://localhost:18100/projects/1?feature=199).

Фінальні результати й посилання на прогони будуть додані після виконання.
