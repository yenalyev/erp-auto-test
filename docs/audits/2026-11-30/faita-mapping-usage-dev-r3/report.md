# CPMA-1226 · «Ким використано» у словниках Файти

Перевірка 30.11.2026 на ERP dev. Frontend — `https://dev.cukerochka.sbs`, API — `https://dev.cukerochka.sbs/server`. Фінальний прогін `faita-mapping-usage-dev-20261130-r3` дав **3 PASS, 1 FAIL, 0 SKIP**. У TestNG усі конфігураційні методи пройшли. [TestNG](../../../../target/faita-mapping-usage-20261130/final/surefire/testng-results.xml)

Стан продукту — **AC-03 не виконано** через відсутність колонки. Статус перевірки — **частково виконано**. Результати UI й негативних API-сценаріїв збережено, позитивна серверна агрегація лишилася без підтвердження.

## Покриття AC-03

Обсяг вимоги до сторінки застосовано до вкладок «Амуніція» й «Ініціатори» в обох режимах. [Вимога](../../../REQ-FAITA-MAP.md#ким-використано-cpma-1226) · [Тест-кейси](../../../FAITA_EXPENSE_MAPPING_TEST_CASES.md#ким-використано-cpma-1226)

- **FAIL · TC-FMAP-UI-029 → `showsWhoUsedColumnOnBothTabs`.** Заголовка «Ким використано» немає у жодній із чотирьох таблиць. Піктограма «Підрозділи» міститься в колонці дій без заголовка. [Амуніція / співставлені](evidence/ammunition-mapped-headers.png) · [Амуніція / неспівставлені](evidence/ammunition-unmapped-headers.png) · [Ініціатори / співставлені](evidence/initiators-mapped-headers.png) · [Ініціатори / неспівставлені](evidence/initiators-unmapped-headers.png)
- **PASS · TC-FMAP-UI-030 → `showsUsageForSelectedRowAndEmptyState`.** У всіх чотирьох таблицях кнопка в першому рядку відкрила точний список із двох синтетичних організмів. Для другого рядка окремий GET повернув порожню відповідь, і UI показав «Немає даних». Перевірено шлях GET для кожного натискання. [Амуніція / співставлені](evidence/ammunition-mapped-populated.png) · [Амуніція / неспівставлені](evidence/ammunition-unmapped-populated.png) · [Ініціатори / співставлені](evidence/initiators-mapped-populated.png) · [Ініціатори / неспівставлені](evidence/initiators-unmapped-populated.png) · [Порожні стани](evidence)
- **PASS · TC-FMAP-API-013 → `returnsNoUsageForUnknownSources`.** ADMIN отримав 200 із порожнім масивом для двох відсутніх джерел за ID та одного за синтетичною назвою. Два відсутні співставлення повернули 400. [TestNG](../../../../target/faita-mapping-usage-20261130/final/surefire/testng-results.xml)
- **PASS · TC-FMAP-API-014 → `requiresAuthenticationForUsageEndpoints`.** Без сесії усі п’ять GET повернули 401. [TestNG](../../../../target/faita-mapping-usage-20261130/final/surefire/testng-results.xml)

Коректність серверної агрегації непорожньої історії, позитивний сценарій для складеного виробу та доступ авторизованої ролі без дозволу `faita-mapping::read` залишилися неперевіреними. UI працював із синтетичними відповідями, а запити до ERP використовували відсутні джерела. Для повної перевірки позитивної агрегації потрібен ізольований набір подій. Нові тести не створювали даних ERP. Перехоплення закрилися разом із браузерною сесією. Окремих конкурентних записів у цьому сценарії немає.

## Дефект

**У «Словниках Файти» відсутня колонка «Ким використано».**

1. Увійти на dev як користувач із доступом до довідника.
2. Відкрити «Словники Файти» із сайдбара.
3. Переглянути заголовки на обох вкладках у режимах «Співставлені» та «Неспівставлені».

Очікування — окрема колонка «Ким використано» зі списком організмів для виробу. Фактична поведінка — список відкриває піктограма «Підрозділи» в колонці дій без заголовка. Через це користувач не бачить призначення дії з назви колонки.

## Ревізії продукту

- Backend [candyshop-backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git). Робоче дерево з локальними змінами, гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch Forgejo відхилив автентифікацію. Прочитано збережений `forgejo/develop` `f441a7f881396451651155ed5f4ffa6136775961`, зокрема зміни `889148d7e69d07721e0f12ba7f9206ebc6789076`. Локальна `develop` відставала від збереженої на 328 комітів і не мала власних комітів.
- Frontend [candyshop-frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git). Робоче дерево з локальними змінами, гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch Forgejo відхилив автентифікацію. Прочитано збережений `forgejo/develop` `bd39503d66f4f040fc82dedc1d19fe718c08fc99`, зокрема зміни `0af1ff7f5d717209f52d0a4426dbcb69b231e47b`. Локальна `develop` відставала від збереженої на 426 комітів і не мала власних комітів.

Нові SHA із Forgejo отримати не вдалося. Свіжість збережених refs не підтверджено. Робочі дерева залишилися на поточних гілках. Поведінку на dev підтверджено окремим виконанням.

## Суміжна регресія

- `faita-mapping-quick-options` — **3 PASS, 0 FAIL, 0 SKIP**. [TestNG](../../../../target/faita-mapping-usage-20261130/quick-options/surefire/testng-results.xml)
- `framework` від 01.12.2026 — **190 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` пройшов. Перший запуск у sandbox не зміг відкрити локальні mock-сервери, тому повтор виконано з доступом до loopback. [TestNG](../../../../target/faita-mapping-usage-20261130/framework-loopback/surefire/testng-results.xml)
- Перші два прогони виявили помилки UI-локаторів. Перший локатор очікував назву виробу без ID, другий порівнював заголовки списку як рядки даних. У фінальному прогоні обидва локатори виправлено. [Перший TestNG](../../../../target/faita-mapping-usage-20261130/feature/surefire/testng-results.xml) · [Другий TestNG](../../../../target/faita-mapping-usage-20261130/recheck/surefire/testng-results.xml)

## TCM

Після збереження повторно прочитано вимогу й AC-03, після імпорту — чотири кейси та чотири результати в кожному TCM. Підсумки збігаються з TestNG на ERP dev. У stage пошук за чинним бізнес-ID не повернув вимогу, тому створено запис із тим самим ID для цього завдання.

- Production TCM. [Вимога](http://tcm.local/features/160) · [TC-FMAP-UI-029](http://tcm.local/test-cases/by-test-id/TC-FMAP-UI-029) · [TC-FMAP-UI-030](http://tcm.local/test-cases/by-test-id/TC-FMAP-UI-030) · [TC-FMAP-API-013](http://tcm.local/test-cases/by-test-id/TC-FMAP-API-013) · [TC-FMAP-API-014](http://tcm.local/test-cases/by-test-id/TC-FMAP-API-014) · [Прогін 429](http://tcm.local/test-runs/429)
- Stage TCM. [Вимога](http://localhost:18100/features/118) · [TC-FMAP-UI-029](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-029) · [TC-FMAP-UI-030](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-030) · [TC-FMAP-API-013](http://localhost:18100/test-cases/by-test-id/TC-FMAP-API-013) · [TC-FMAP-API-014](http://localhost:18100/test-cases/by-test-id/TC-FMAP-API-014) · [Прогін 127](http://localhost:18100/test-runs/127)
