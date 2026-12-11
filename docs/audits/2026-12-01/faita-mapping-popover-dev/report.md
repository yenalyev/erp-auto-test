# CPMA-1226 · Попап «Підрозділи, що використовували»

01.12.2026 користувач погодив попап і його структуру. Кнопка «Підрозділи» в рядку виробу відкриває попап із колонками **«Батальйон»**, **«Підрозділ»**, **«Подій»**, **«Остання»**. Погоджений UI-контракт підтверджено на ERP dev у вкладках «Амуніція» та «Ініціатори» в режимах «Співставлені» та «Неспівставлені». [AC-03](../../../REQ-FAITA-MAP.md#ким-використано-cpma-1226) · [Приклад попапа](evidence/ammunition-mapped-structure.png)

## Результати ретесту

ERP dev — frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. `faita-mapping-usage` — **4 PASS, 0 FAIL, 0 SKIP**. Усі конфігураційні методи TestNG пройшли. [TestNG](../../../../target/faita-mapping-popover-20261201/final/surefire/testng-results.xml)

- **AC-03 → TC-FMAP-UI-029 → `showsUsagePopoverStructureOnBothTabs` → PASS.** У чотирьох комбінаціях вкладки й режиму перевірено заголовок і порядок чотирьох колонок, кількість подій, дату й час, «Не вказано» для відсутньої назви підрозділу та порожні клітинки без батальйону чи дати. [Амуніція / співставлені](evidence/ammunition-mapped-structure.png) · [Амуніція / неспівставлені](evidence/ammunition-unmapped-structure.png) · [Ініціатори / співставлені](evidence/initiators-mapped-structure.png) · [Ініціатори / неспівставлені](evidence/initiators-unmapped-structure.png)
- **AC-03 → TC-FMAP-UI-030 → `showsUsageForSelectedRowAndHandlesMissingData` → PASS.** Запити відповідають вибраним рядкам. Після закриття попапа наступний рядок показує власний стан. У кожній таблиці перевірено «Немає даних» та «Не вдалося завантажити». [Порожній стан](evidence/initiators-unmapped-empty.png) · [Помилка завантаження](evidence/initiators-unmapped-error.png)
- **AC-03 → TC-FMAP-API-013 → `returnsNoUsageForUnknownSources` → PASS.** API повернув порожню історію для відсутніх джерел та 400 для відсутніх співставлень. [TestNG](../../../../target/faita-mapping-popover-20261201/final/surefire/testng-results.xml)
- **AC-03 → TC-FMAP-API-014 → `requiresAuthenticationForUsageEndpoints` → PASS.** П’ять GET без сесії повернули 401. [TestNG](../../../../target/faita-mapping-popover-20261201/final/surefire/testng-results.xml)

UI отримував синтетичні відповіді. Позитивну серверну агрегацію, шлях складеного виробу за наявною назвою та доступ авторизованого користувача без `faita-mapping::read` цей ретест не перевіряв. Тести не створювали даних в ERP. Браузерна сесія завершилася, окреме очищення даних не знадобилося.

## Суміжна регресія

- `faita-mapping-quick-options` — **3 PASS, 0 FAIL, 0 SKIP**. [TestNG](../../../../target/faita-mapping-popover-20261201/quick-options/surefire/testng-results.xml)
- `framework` — **190 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` пройшов. [TestNG](../../../../target/faita-mapping-popover-20261201/framework/surefire/testng-results.xml)

## Ревізії продукту

- Backend. Поточна гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево має локальні зміни. Fetch успішний. Отримано й прочитано `forgejo/develop` `bf437d43b9261f8a9055b80d18cf21b99038c765`. Локальна `develop` відставала на 332 коміти без власних комітів. [Repository](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Frontend. Поточна гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево має локальні зміни. Fetch успішний. Отримано й прочитано `forgejo/develop` `2fef9f0646bdde54836d0b630ab6510a12251a9e`. Локальна `develop` відставала на 428 комітів без власних комітів. [Repository](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)

Локальні checkout залишилися на поточних гілках через зміни в робочих деревах.

## TCM та історія

AC-03 і два UI-кейси оновлено за погодженням від 01.12.2026. Початковий результат від 30.11.2026 за вимогою окремої колонки збережено в історії. [Попередній звіт](../../2026-11-30/faita-mapping-usage-dev-r3/report.md)

- Production TCM. Повторне читання підтвердило AC-03, чотири кейси й новий прогін із 4 PASS. [Вимога](http://tcm.local/features/160) · [Кейс структури](http://tcm.local/test-cases/by-test-id/TC-FMAP-UI-029) · [Кейс станів](http://tcm.local/test-cases/by-test-id/TC-FMAP-UI-030) · [Прогін 430](http://tcm.local/test-runs/430) · [Історичний прогін 429](http://tcm.local/test-runs/429)
- Stage TCM. Після відновлення локального TCM повторне читання підтвердило AC-03, чотири кейси й новий прогін із 4 PASS. [Вимога](http://localhost:18100/features/118) · [Кейс структури](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-029) · [Кейс станів](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-030) · [Прогін 128](http://localhost:18100/test-runs/128) · [Історичний прогін 127](http://localhost:18100/test-runs/127)
