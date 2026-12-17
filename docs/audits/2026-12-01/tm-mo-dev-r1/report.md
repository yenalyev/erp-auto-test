# CPMA-568. Техкарта з двома рівнозначними виробами

Прогін `tm-mo-dev-20261201-r1`, 1 грудня 2026 року, Europe/Kyiv. ERP dev `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Перед запуском фронтенд повернув HTTP 200, API профілю без сесії повернув 401. Погоджений варіант 2 збережено в [`REQ-MFG-MULTI-OUTPUT`](../../../REQ-MFG-MULTI-OUTPUT.md).

## Ревізії

- Backend `git fetch forgejo` успішний. Локальна `develop` `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` мала 0 власних комітів і відставала на 338. Робоче дерево `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` містило локальні зміни. Отримано й фактично прочитано `forgejo/develop` `26db326f64b8d02fdbe38f78d5eef4246dc2dacb` через `git show` та `git grep`. [Репозиторій Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git).
- Frontend `git fetch forgejo` успішний. Локальна `develop` `3d7bbc089eb320b8918e7a43f79492023f13a836` мала 0 власних комітів і відставала на 431. Робоче дерево `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` містило локальні зміни. Отримано й фактично прочитано `forgejo/develop` `2f749e98fe73d62104ca848c7ecb1d352b9ccdb3` через `git grep`. [Репозиторій Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git).
- Обидва checkouts залишилися на `codex/planerka` через локальні зміни. Ревізії Forgejo використано для звірки DTO, форми та обходу графа. Результат розгорнутої ERP визначено за окремим dev-прогоном.

## Покриття

- `tech-map-multi-output` перевіряє погоджений сценарій `лист 1 → A 2 + B 3`, запас, права, цикли, конкурентні POST, виробничі форми, брак і звіти. Підтримуваний suite також містить раніше додані кейси ваги та фактичного випуску CPMA-1212.
- `tech-map-adjacent` охоплює глобальні й локальні плани, журнал, пошук кінцевих карт, переміщення, зворотні залишки й одновихідну сумісність. Новий `TC-TM-ADJ-API-007` перевіряє, що два запуски карти `B 3 → C 1` використовують 6 B з норми 3 на запуск і потребують 2 листи. [Тест](../../../../src/test/java/com/erp/tests/functional/tech_map/TechMapAdjacentApiTest.java).
- На dev перевіряється відхилення запису циклу через другий вихід. Запобіжник для обходу вже наявних циклічних даних звірено в backend-коді. Для живого сценарію потрібен ізольований знімок зі старим циклом. [Калькулятор і запобіжник обходу у Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend/src/commit/26db326f64b8d02fdbe38f78d5eef4246dc2dacb/src/main/java/org/pm/tk/facade/TechnologicalMapFacade.java).
- Backend-тести відстеження ресурсів і віртуального складу звірено в Forgejo. ERP dev обмежує видачі для відстеження налаштованим деревом «Цукрарня», а віртуальний склад використовує налаштований фільтр підрозділів. Наскрізні кейси цих двох звітів з власним деревом лишаються відкритими. [Відстеження спільного запуску](https://forgejo.faita.army/CandyShop/candyshop-backend/src/commit/26db326f64b8d02fdbe38f78d5eef4246dc2dacb/src/test/java/org/pm/tk/service/ResourceViewerSharedRunTest.java) · [Віртуальний склад](https://forgejo.faita.army/CandyShop/candyshop-backend/src/commit/26db326f64b8d02fdbe38f78d5eef4246dc2dacb/src/test/java/org/pm/tk/controller/virtualstorage/TrackRelocationsIT.java).

## Перевірка фреймворку

Після обох змін тестового коду `framework` дав 190 PASS, 0 FAIL, 0 SKIP. `RegressionSuiteCompletenessTest` пройшов. [Фінальний TestNG](../../../../target/tm-mo-dev-20261201-r1/framework-final/surefire/testng-results.xml).

## Основний набір і ретест циклів

`tech-map-multi-output` дав **30 PASS, 0 FAIL, 0 SKIP**. Це 18 базових кейсів рівнозначних виходів, 7 кейсів ваги і 5 кейсів фактичного випуску CPMA-1212. Точковий ретест розширеного сценарію циклів дав **1 PASS, 0 FAIL, 0 SKIP**. Обидва виконання завершилися без збоїв конфігурації. [Тестові результати й докази Allure](results.md).

- AC-01 → `TC-TM-MO-API-001` → `persistAndVersionBothOutputs` → PASS для норм, версії, історії та сусідньої карти.
- AC-02 → `TC-TM-MO-UI-001` → `createAndReopenTwoOutputs` → PASS для створення й повторного відкриття двох виходів.
- AC-03 → `TC-TM-MO-API-003` і `TC-TM-MO-UI-002` → `manufactureBothOutputsAndReverseStock`, `createProductionWithTwoOutputBatches` → PASS. Три запуски дали 6 A та 9 B у різних партіях. Сировина у вибраній партії 11 → 8 → 11 після видалення. Сусідня партія містила 30 протягом сценарію.
- AC-04 → `TC-TM-MO-API-004` → `invalidOutputSetsAreAtomic` → PASS. Некоректні виходи й кількість запусків не створили записів чи змін залишків.
- AC-05 → `TC-TM-MO-API-002` → `rejectCyclesThroughSecondOutput` → PASS. POST і PUT відхилили прямий та непрямий цикли через другий вихід. Повторне читання підтвердило збережений стан.
- AC-06 → `TC-TM-MO-API-005` → `concurrentCompatibleProductionKeepsBothOutputs` → PASS. Сумісні POST перекрилися й повернули 200/200. У конфлікті за залишок POST повернули 400/200 і зберегли рівно одне виготовлення. Allure містить інтервали клієнтських викликів. Перекриття транзакцій БД лишається непідтвердженим.
- AC-07 → `TC-TM-MO-API-006` → `foreignLocationWriteIsForbidden` → PASS для доступу власника на власній локації та відмови на контрольній без побічного руху запасів.
- AC-09 → `TC-TM-MO-API-007` і `TC-TM-MO-UI-003` → `editRunsKeepsBothBatchIdentities`, `editProductionKeepsBothOutputBatches` → PASS для перерахунку двох виробів зі збереженням номерів та UUID, включно з відхиленням підміни партії через API.
- AC-10 → `TC-TM-MO-API-008` і `TC-TM-MO-UI-004` → `defectUsesSelectedOutputBatchOnly`, `createDefectForEachOutputInForm` → PASS для незалежного списання та повернення браку і відхилення надлишкового списання.
- AC-11 → `TC-TM-MO-API-009–011` і `TC-TM-MO-UI-005–007` → PASS для добового звіту, статистики, витрат і Excel. Обидва виходи відображені, витрати сировини враховано один раз. Імена методів і докази наведено у [покейсових результатах](results.md).
- AC-13–16 → `TC-TM-MO-API-012–016`, `TC-TM-MO-UI-008–009` → PASS. Імена методів і докази наведено у [покейсових результатах](results.md).

## Суміжна регресія

`tech-map-adjacent` дав **12 PASS, 1 FAIL, 0 SKIP**. Збоїв конфігурації немає. [Тестові результати, методи, знімки й докази](results.md#tech-map-adjacent).

- AC-01 → `TC-TM-ADJ-API-001` → `threeOutputsRemainLinkedToTheirResourcesWhenReordered` → PASS для перестановки версій і збереження норм трьох виходів.
- AC-03 → `TC-TM-ADJ-API-002` → `readDeletedProductionReturnsControlledClientError` → FAIL. Видалення та повернення залишків підтверджено. Прямий GET видаленого запису повернув 500.
- AC-08 → `TC-TM-ADJ-API-003`, `005`, `006`, `007` і `TC-TM-ADJ-UI-001`, `003`, `005`, `006` → PASS для глобального й локального планів, переміщень двох партій, історії, пошуку кінцевих карт і калькулятора. Для трьох запусків виходи A=6 і B=9 потребують 3 листи. Потреба у 6 B у наступній карті дає 2 запуски та 2 листи. AC-08 виконано частково. Відкриті перевірки описано вище в розділі покриття.
- AC-12 → `TC-TM-ADJ-API-004` і `TC-TM-ADJ-UI-002`, `004` → PASS для збереження, редагування й видалення одновихідного виготовлення. Форма підтверджує одну партію за норм 1 і 2 одиниці на запуск.

## Відтворений дефект ERP

**Прямий GET видаленого виготовлення повертає HTTP 500.** `TC-TM-ADJ-API-002`, розширення перевірки AC-03.

1. Створити виготовлення з двома виходами й записати його ID. На dev це `17223` у тестовій локації `14488`.
2. Видалити виготовлення та повторно прочитати журнал і залишки. Запис зникає з журналу, кількості повертаються до початкових.
3. Виконати `GET /api/v1/productions/17223?storageId=14488`. Очікується контрольована відповідь 4xx для відсутнього запису. Фактично повертається `500 Something went wrong`.

За прямим посиланням на вже видалене виготовлення клієнт отримує серверну помилку. Дефект повторює поведінку від 26 листопада. [Відповідь dev](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/f6ce2c26-ed98-4067-b80a-ea3e774ef794-attachment.txt) · [Попередній ретест](../../2026-11-26/tm-mo-failed-retest.md).

## Прибирання і TCM

Allure підтвердив **44/44** завершень прибирання без помилок. Власні виготовлення видалено й перевірено через журнал. Фікстура повторно прочитала архівовані ресурси та локації. Загальний повтор прибирання обох підтримуваних наборів прибрав 0 додаткових локацій і областей. [Перевірка конфігурації та Allure](results.md).

У двох TCM повторно прочитано вимогу, 16 AC і 38 пов’язаних автоматизованих кейсів. Додано `TC-TM-ADJ-API-007` і розширено `TC-TM-MO-API-002`. У stage записи відновлено за бізнес-ID зі схваленого production TCM. Для ERP dev прочитано збережені 25 PASS основного прогону, 12 PASS і 1 FAIL суміжного прогону та 1 PASS ретесту. П’ять додаткових кейсів CPMA-1212 з основного набору наведено у локальному TestNG і Allure.

- Production TCM. [Вимога й критерії](http://tcm.local/features/202) · [Калькулятор](http://tcm.local/test-cases/by-test-id/TC-TM-ADJ-API-007) · [Цикли](http://tcm.local/test-cases/by-test-id/TC-TM-MO-API-002) · [Основний прогін](http://tcm.local/test-runs/444) · [Суміжний прогін](http://tcm.local/test-runs/445) · [Ретест циклів](http://tcm.local/test-runs/443).
- Stage TCM. [Вимога й критерії](http://localhost:18100/features/122) · [Калькулятор](http://localhost:18100/test-cases/by-test-id/TC-TM-ADJ-API-007) · [Цикли](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-API-002) · [Основний прогін](http://localhost:18100/test-runs/141) · [Суміжний прогін](http://localhost:18100/test-runs/142) · [Ретест циклів](http://localhost:18100/test-runs/140).

**Статус роботи — частково виконано.** Основний сценарій варіанта 2 підтверджено на dev. Зафіксовано один дефект API. Наскрізне відстеження двох виробів, віртуальний склад та обхід історичного циклу залишаються відкритими в AC-08.
