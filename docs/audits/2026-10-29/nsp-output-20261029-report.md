# Несерійне виробництво: залишки, обладнання, без збереження

Дата: 2026-10-29, Europe/Kyiv. ERP: **dev**, `https://dev.cukerochka.sbs`; API `https://dev.cukerochka.sbs/server`. Production ERP не тестувався. Production/local TCM — сховища вимог і результатів цього dev-прогону.

## Поточний результат

**Роботу агента завершено з висновком «виявлено дефект».** За останнім фактичним виконанням кожного з11 кейсів: **10PASS/1FAIL/0SKIP**. Це підсумок кількох збережених виконань, а не окремий вигаданий Test Run. Фінальний вибірковий ретест04:6PASS/0FAIL/0SKIP, configuration failures0, усі6 cleanup PASS. Framework:145PASS/0FAIL/0SKIP. AC-01–05 і AC-07 підтверджені; AC-06 FAIL через гонку500. Усі погоджені перевірки виконані, докази збережені, cleanup і обидва TCM підтверджені. Продукт має дефект конкурентного EQUIPMENT і не отримує загальний PASS.

## Контракт і реалізація тестів

Джерело вимоги — запит користувача про три радіоопції. [REQ-NSP-OUTPUT](../../REQ-NSP-OUTPUT.md) зберігає очікування незалежно від реалізації. Початковий вибір, поведінка локацій без EQUIPMENT і зміна режиму збереженого запису не визначені запитом і виключені з нових бізнес-assert. Для трьох опцій кожен сценарій створює локацію з PRODUCE/EQUIPMENT.

- [NonSeriesOutputApiTest](../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesOutputApiTest.java): три lifecycle, невалідні дані/overdraw, конфліктні та сумісні конкурентні операції, динамічний керівник із правом лише на власну A.
- [NonSeriesOutputUiTest](../../../src/test/java/com/erp/tests/ui/NonSeriesOutputUiTest.java): три точні назви та взаємовиключення; реальні UI-збереження кожного режиму; перевірка фактичного POST payload і повторний GET.
- [NonSeriesOutputFixture](../../../src/main/java/com/erp/fixtures/NonSeriesOutputFixture.java): власні A/control, категорія, сировина20/9; витрати2×3=6; очікування raw14/control9; GET виробництва, каталогу, точної партії та реєстру обладнання; cleanup з перевіркою видалення/архівації.
- [NonSeriesOutputPage](../../../src/main/java/com/erp/pages/NonSeriesOutputPage.java): радіоопції та реальні поля без підміни UI API-викликами. API використано лише для arrange та перевірки результату.
- DTO доповнені `productKind`, `equipment`; нові runnable класи включені до `non-series-output.xml`, domain `non-series-production.xml`, `ui.xml` і `regression.xml`.

Сировину підготовлено інвентаризацією лише на власних динамічних локаціях. Фіксовані ID локацій, OWNER_1 або owner-storage конфігурація не використовуються. Роль OWNER_2 тимчасово прив'язується до створеного бізнес-користувача; користувач деактивується, кеш ролі скидається.

## Історія виконання

- `nsp-output-dev-20261029-01`: **0PASS/11FAIL/0SKIP**, configuration failures0. Усі FAIL спричинені помилкою setup тесту: category create очікував200 замість201. Це не дефекти ERP. Власні ресурси/локації прибрані; 11 категорій додатково видалені з перевіркою точних UUID і GET: [cleanup](nsp-output-initial-category-cleanup.md).
- `nsp-output-dev-20261029-02`: **8PASS/3FAIL/0SKIP**, configuration failures0, усі11 cleanup PASS. Один FAIL — дефект гонки500; два FAIL — помилка тестового пошуку STOCK у каталозі, що за замовчуванням виключає NSP. Фільтр виправлено на справжній backend-параметр `includeNonSeries=true` (UI поняття `kind=both` не є API-параметром). [Результати](nsp-output-dev-20261029-02-results.json).
- `nsp-output-dev-20261029-03`: **4PASS/3FAIL/4SKIP**, configuration failure1. Гонка500 відтворена; один UI FAIL — OAuth timeout під час dev503, ще один — уточнена помилка фільтра каталогу. API-сценарії після невдалого cleanup пропущені TestNG. [Результати](nsp-output-dev-20261029-03-results.json).
- Під час03 dev повертав503 `no available server`; пізніше відновився до401 на неавторизованому `/users/me`. Власні залишки перерваного scope прибрані після відновлення, без sweep: [доказ recovery](nsp-output-503-cleanup-recovery.md). ID6923/6924, raw6793, category255 та інші ID трьох точних UUID перевірені повторним GET.
- `nsp-output-recovered-api-20261029-04`: **6PASS/0FAIL/0SKIP**, configuration failures0, усі6 cleanup PASS. API001/003/004/007 та UI002/003 повторені після503. Методова селекція підтримується `-Dtest`; результати опубліковано явним імпортом, без suite listeners. [Результати](nsp-output-recovered-api-20261029-04-results.json).
- Фінальний `framework`: **145PASS/0FAIL/0SKIP**, включно з `RegressionSuiteCompletenessTest`, після останніх змін Java та реєстрації UI suite. [XML](nsp-output-framework-final-testng.xml).

Кожна спроба збережена окремо; виправлення тестової помилки не перетворює історичний FAIL на PASS. [Індекс останніх фактичних результатів](nsp-output-latest-result-index.json) містить джерело й executionId для кожного TC. Відсутніх або невиконаних TC у погодженому scope немає.

## AC → TC → метод → результат

- AC-01 → UI001 → `radioOptionsAreExclusive`: PASS03; точні три назви й кожен реальний клік, скріншоти.
- AC-02 → API001 `stockOutput`, UI002 `stockThroughUi`: **PASS04**. Повний повторний GET ресурсу nonSeries=true, точної UUID-партії з amount2, запасу, каталогу з includeNonSeries=true та відсутнього обладнання. UI накопичує2+2=4 на тому самому ресурсі; API перевіряє DELETE/повернення сировини. [Скріншот](nsp-output-stock.png).
- AC-03 → API002 `equipmentOutput`: **PASS03**, cleanup після відновлення підтверджено; UI003 `equipmentThroughUi`: **PASS04** після історичного OAuth503. Два обладнання з точними серійними та різними інвентарними номерами, без stock resource. [Скріншот](nsp-output-equipment.png).
- AC-04 → API003 `noneOutput`: **PASS04**; UI004 `noneThroughUi`: **PASS03**. Підтверджено запис/назву без resource/batch/equipment та витрати6.
- AC-05 → API001/003/004 + UI002/003: **PASS04**; API002 та UI004: **PASS03** із завершеним recovery. Повторне читання точних витрат/ізоляції та відкату; invalid/overdraw04 PASS. Контрольна локація9.
- AC-06 → API005 `conflictingOutputs`: PASS02/03; API006 `compatibleOutputs`: **FAIL02/03**, реальні перекривні запити, HTTP200+500. Критерій загалом FAIL.
- AC-07 → API007 `outputScope`: **PASS04**. Керівник прив'язаний лише до власної A, підміна контрольної локації відхилена403 для всіх трьох режимів.

## Доказ дефекту конкурентного EQUIPMENT

Підготувати власну локацію з PRODUCE/EQUIPMENT, raw20, категорію та ще відсутню модель. Одночасно через barrier надіслати два POST `non-series-production`: `productKind=EQUIPMENT`, одна модель/категорія, `amount=2`, витрата raw3 на одиницю; серійні номери запитів різні (`-1/-2` і `-3/-4`). Обидва запити використовують спільний початковий стан; сесія прогріта.

Очікування: два збережені результати із raw8 та чотирма окремими номерами, або контрольований конфлікт із безпечним повтором після GET. HTTP500 не є контрольованим бізнес-конфліктом.

Факти03: інтервали `896413322519200..896413951720000` (HTTP200) та `896413322538000..896413829936400` (HTTP500), монотонний клієнтський час у ns. Перекриття доведене на клієнті; перекриття транзакцій БД не встановлене.

Після03: виробництво1307, EQUIPMENT, amount2; обладнання2764/2765, `EQ-2026-1626`/`EQ-2026-1627`; raw14/control9, один виробничий запис. Другий запит повернув `Something went wrong`. Часткового другого результату чи подвійного списання у збереженому snapshot не виявлено. Успішний результат і обидва номери відстежені та прибрані. Дефект впливає на надійність одночасного виготовлення; твердження про причину на сервері не робиться. Читання коду вказує на можливу гонку створення спільної нової моделі, але серверні логи dev недоступні й це лише гіпотеза.

Докази: `nsp-output-dev-20261029-03-evidence/` містить Allure result та redacted HTTP request/response. Окремі файли: [інтервали](nsp-output-race-intervals.txt), [повторний GET стану](nsp-output-race-state.txt), [радіоопції](nsp-output-radio.png). Assertions очікуваної поведінки залишені активними; SUT не редагувався. Повторення гонки після двох доведених однакових500 припинено.

## Оновлення джерел SUT

Для обох репозиторіїв `git fetch origin` успішний, локальна develop не має комітів поза origin/develop (count0). Checkout/ff не виконані через незбережені зміни; stash/reset/history rewrite не застосовувалися.

- tk: поточна гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, origin/develop `40d92890331f6502f4e1dffaa3b3f2f5ebdf3d0e`,67 змінених/untracked шляхів на момент перевірки.
- tk-ui: поточна гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, origin/develop `1cef4fc826e6da291ccdcf227d849fccdb8d1b65`,57 змінених/untracked шляхів.

Контракт DTO/controller/facade/validator та UI productPayload/RadioGroup читався через `git show origin/develop:<path>` саме з наведених remote SHA. Рівність робочого HEAD і origin/develop не підтверджена й не заявляється. Наявність зміни на dev встановлена окремо реальними API/UI-запитами, а не локальним кодом. SHA розгорнутого dev окремо не відомий.

## TCM

- [Production вимога193 та пов'язані11 кейсів](http://tcm.lab/features/193); [local вимога188 та кейси](http://localhost:18100/features/188). Збережені назви/очікування/automation links прочитані повторно: [prod](nsp-output-production-catalog.json), [local](nsp-output-local-catalog.json).
- Батьківські AC-07/AC-09 уточнено відповідно до нового запиту в обох TCM; документація батьківської фічі збережена. Автоматична перевірка відхилила спробу широкого переписування батьківської документації через ризик зачепити сторонні вимоги; використаний дозволений вузький шлях — дочірня вимога та два конкретні AC. [Local readback](nsp-output-local-parent-ac-readback.json).
- Історичні прогони01/02/03: production [318](http://tcm.lab/test-runs/318), [319](http://tcm.lab/test-runs/319), [320](http://tcm.lab/test-runs/320); local [379](http://localhost:18100/test-runs/379), [380](http://localhost:18100/test-runs/380), [381](http://localhost:18100/test-runs/381). Усі11 ID в кожному прогоні matched; статуси прочитані після імпорту.
- Фінальний ретест04: production [321](http://tcm.lab/test-runs/321), local [382](http://localhost:18100/test-runs/382),6PASS, matched6/6. Останні статуси всіх11 кейсів повторно прочитані та звірені з індексом10PASS/1FAIL: [prod readback](nsp-output-production-final-readback.json), [local readback](nsp-output-local-final-readback.json). Несинхронізованих вимог, кейсів чи результатів немає.
- Local MCP спрямований на8100, тому він не використовувався: записи обробляв AI API18100. Local імпорт через AI route повертає405; підтримуваний `/api/autotest/runs` після окремого GET suite успішний. До GET suite імпорт нового scope повертав500 `TestPlan not found`; це помилка створення плану local TCM, а не ERP чи результатів тестів.

## Межі

Повну ERP-регресію, сторонні браки/переміщення/експорти, заголовок панелі як окремий UX-контракт, початковий вибір та редагування режиму не перевіряли. Обсяг регресії обрано за ризиками: колишній STOCK flow, обидва нові виходи, точні витрати/відкат, ізоляція, роль і конкуренція. У погодженому scope немає невиконаних AC або інфраструктурних блокувань на момент завершення. Шість AC PASS, один AC FAIL — доведений product race500; це відокремлено від завершеності роботи агента.
