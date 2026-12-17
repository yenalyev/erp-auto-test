# LOCATION батальйону — ізоляція переміщень дочірнього складу

Дата: 29.10.2026, Europe/Kyiv. ERP **dev**:
`https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Прогін: `battalion-location-isolation-dev-20261029-02`.

## Контракт і покриття

Джерело очікування — явний запит користувача. `REQ-WMS-006 / AC-17`:
дві ролі «Керівник локації» та «Екіпажі: облік» з LOCATION лише на P
не дозволяють бачити A→C дочірнього складу A. Потрібне SUBTREE або
окремий LOCATION на A. API, UI і підсумки повинні відповідати одним правам.

План перед виконанням (усі методи `BattalionRelocationAccessUiTest`):

- AC-17 / LOCATION → `TC-BAT-REL-001` → `keeperLocationOpensBattalion`:
  точні P→C і відсутність A→C у API/UI, точні підсумки, прямий A — 403.
- AC-17 / SUBTREE LOCATION → `TC-BAT-REL-002` → `keeperLocationSubtreeOpensBattalion`:
  P→C і A→C доступні, сторонній батальйон — 403.
- AC-17 / SUBTREE усіх типів → `TC-BAT-REL-003` → `keeperFullSubtreeOpensBattalion`:
  та сама регресія доступного складу при ширшому scope.
- AC-17 / окремий LOCATION на A → `TC-BAT-REL-004` → `keeperExplicitChildLocationOpensBattalion`:
  чотири гранти без SUBTREE, обидва записи в P, тільки A→C у журналі A.

Для всіх сценаріїв: три вкладки через реальний sidebar, HTTP помилки сторінки,
дозволені власні історичні записи, сторонній контроль і незмінність залишків.
Екіпаж і точка створюються як довідникові контролі відкриття; переміщення
для них не створюються, тому це не повне покриття фільтрації CREW/FLY_POINT.
Предмет перевірки — читання журналу, яке не мутує спільний стан;
конкурентний сценарій не потрібен. ADMIN готує дані послідовно.

## Код SUT та свіжість

`git fetch origin` виконано для обох репозиторіїв. Оновлення checkout
пропущено через незбережені зміни; stash/reset не застосовувалися.
В обох гілка `codex/planerka`; локальні `develop` не мають комітів поза
`origin/develop`, але робочі дерева брудні. Свіжість прочитаного коду не підтверджено.

- tk HEAD: `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`;
  origin/develop: `b5aa68e3d9407377750db914e78c6d7af2141a2a`;
  local develop: `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`.
- tk-ui HEAD: `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`;
  origin/develop: `89b17bb131ee24e541f16bdce28b14fba76e9e3c`;
  local develop: `3d7bbc089eb320b8918e7a43f79492023f13a836`.

Прочитані файли поточного checkout:
`tk/.../facade/RelocationFacade.java:132–154` розширює senderIds/receiverIds
через `getSubStoragesIncluding`; `tk/.../controller/RelocationController.java`
перевіряє передані scope ID до виклику facade. Це потенційний шлях витоку,
а не доказ конкретної версії розгорнутого backend.
`tk-ui/src/pages/relocation/RelocationPage.tsx` передає workspace у
senderIds/receiverIds та стани CREATED,CANCELLED для «В дорозі».
Продуктовий код не змінювався.

## Запуск

Підтримуваний suite `battalion-relocation-access`, runner
`scripts/run_battalion_relocation_access_dev.ps1`. Клас уже зареєстрований
у `relocations.xml` і `regression.xml`; нового одноразового suite немає.
Вимкнено JDBC/SSH, orphan sweep і зовнішню автоматичну публікацію;
TCM синхронізується явно за фактичними результатами.
Framework запускається окремо з `-Suite framework`.

Перша спроба `...20261029-01` не дійшла до TestNG: стороння паралельна зміна
тестів історії операцій випередила компіляцію методу `receivedResourceCard()`
у page object. До повтору метод уже наявний; його не редагував цей агент.
[Доказ compilation failure](battalion-location-isolation-dev-20261029-01-build.md).
Для першої спроби TCM run не створювався, ERP-дані не створювалися.

Framework: **145 PASS / 0 FAIL / 0 SKIP**, configuration failures 0.
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
[Фактичний TestNG](battalion-location-framework-20261029-01-testng.xml).

## Фактичні результати та висновок

**4 PASS / 0 FAIL / 0 SKIP; configuration failures 0.**
Продукт: описаний дефект **не відтворився на поточному dev**.
Статус роботи агента: **виконано погоджений scope ретесту**.

- AC-17 / LOCATION → TC-BAT-REL-001 → `keeperLocationOpensBattalion` — **PASS**.
  P=6551, A=6552, C=6558; рівно два гранти LOCATION на P, без SUBTREE/A.
  `GET /relocations?states=CREATED&states=CANCELLED&senderIds=6551&receiverIds=6551&size=100`
  повернув HTTP 200, `totalElements=1`, ID **27384** P→C; дочірній
  ID **27387** A→C відсутній. Обидва створені у стані CREATED, що перевірено
  за відповідями setup у збереженому обліку переміщень.
  API підсумок — **1 шт., 0 обладнання**, UI — один рядок і 1 шт.
  Прямі API запити журналу та підсумків A — 403.
- AC-17 / SUBTREE LOCATION → TC-BAT-REL-002 → `keeperLocationSubtreeOpensBattalion` — **PASS**.
  Обидва дозволені записи в P, тільки дочірній у A, точні підсумки;
  три UI-вкладки пройшли.
- AC-17 / SUBTREE усіх типів → TC-BAT-REL-003 → `keeperFullSubtreeOpensBattalion` — **PASS**.
  Та сама регресія дозволеного дочірнього складу при ширшому scope.
- AC-17 / окремий LOCATION на A → TC-BAT-REL-004 → `keeperExplicitChildLocationOpensBattalion` — **PASS**.
  Рівно чотири LOCATION-гранти (по дві ролі на P та A), жодного SUBTREE.
  P показує обидва записи, A — тільки власний, підсумки відповідають спискам.

У всіх чотирьох сценаріях сторонній батальйон відхилено 403 без розкриття
контрольного маркера; власні «Отримано» та «Видано» відображаються правильно;
запити UI без HTTP >=400, залишки всіх семи локацій незмінні.

[TestNG](battalion-location-isolation-dev-20261029-02-evidence/testng-results.xml),
[фактичні результати, setup IDs/стани та індекс вкладень](battalion-location-isolation-dev-20261029-02-results.json),
[API LOCATION](battalion-location-isolation-dev-20261029-02-evidence/TC-BAT-REL-001-api.md),
[UI LOCATION — один рядок](battalion-location-isolation-dev-20261029-02-evidence/9f97a59a-67f3-421a-a3c9-0654f3a7f212-attachment.png),
[індекс доказів грантів, API, UI та cleanup](battalion-location-isolation-dev-20261029-02-evidence/evidence-index.md).
Збережено 16 скриншотів; стандартні HTTP headers/cookies у доказові Markdown не копіювалися.

Нових дефектів не виявлено. Історичний дефект від 27.10.2026 не видалено:
[попередній звіт з FAIL](../2026-10-27/battalion-relocation-access-dev-20261027-report.md),
[production run 204](http://tcm.lab/test-runs/204),
[local run 265](http://localhost:18100/test-runs/265).
Висновок стосується відтвореного сценарію на dev; конкретний продуктовий
коміт, версію розгортання та причину зміни поведінки не встановлювали.

## Cleanup

Чотири `cleanupScenario`, `retryCleanup` та `globalTeardown` — PASS.
Підтверджено окремими доказами: **28 локацій** active=false з повторним GET
і нульовими залишками; **4 користувачі** enabled=false та без активних грантів;
**4 ресурси** active=false з повторним GET. Відкриті переміщення завершено.
Історія **20 FINISHED** внутрішніх переміщень залишається в архівованих
локаціях за контрактом API: CREATED/FINISHED не підтримують DELETE.
Сторонні дані не прибиралися; orphan sweep вимкнено.

## TCM

В обох TCM оновлено існуючу REQ-WMS-006 / AC-17, актуалізовано
TC-BAT-REL-001…003 і додано TC-BAT-REL-004 без дублювання кейсів.
Усі чотири automation=true, пов'язані з runnable Java-методами.
Імпорт має стабільний `remoteRunId=battalion-location-isolation-dev-20261029-02`;
в обох environment=dev, 4 PASS, без unmatched/outOfScope.

- Production: [REQ/AC](http://tcm.lab/features/31/detail),
  [001](http://tcm.lab/test-cases/2218), [002](http://tcm.lab/test-cases/2219),
  [003](http://tcm.lab/test-cases/2220), [004](http://tcm.lab/test-cases/2352),
  [ретест 297](http://tcm.lab/test-runs/297).
- Local, порт **18100**: [REQ/AC](http://localhost:18100/features/31/detail),
  [001](http://localhost:18100/test-cases/2121), [002](http://localhost:18100/test-cases/2122),
  [003](http://localhost:18100/test-cases/2123), [004](http://localhost:18100/test-cases/2261),
  [ретест 358](http://localhost:18100/test-runs/358).

Порт 8100 у конфігурації MCP tcm-ai не використовувався для local;
синхронізація виконувалася через AI API на 18100. Початкова недоступність
локальної мережі в sandbox усунута запуском дозволеної синхронізації поза ним.
Production ERP не тестувалася.

Повторне читання збережених даних:
[production REQ/AC/кейси та PASS](battalion-location-isolation-final-prod-verified.json),
[production run](battalion-location-isolation-dev-20261029-02-prod-tcm.json),
[local REQ/AC/кейси та PASS](battalion-location-isolation-final-local-verified.json),
[local run](battalion-location-isolation-dev-20261029-02-local-tcm.json).

## Межі перевірки

Перевірено заявлений сценарій вихідних ресурсних переміщень і близьку
регресію прав, UI та власної історії. Не виконували повну ERP-регресію,
окремі вхідні дочірні переміщення, переміщення обладнання/CREW/FLY_POINT,
експорт або мутації від імені комірника. Ці сценарії не входять до
відтворення описаного дефекту; широкий AC-17 не оголошено вичерпно покритим
для всіх типів сутностей на підставі цього прогону.

Тести: `src/test/java/com/erp/tests/ui/BattalionRelocationAccessUiTest.java`.
Вимога: `docs/REQ-BAT-REL-ACCESS.md`.
