# CPMA-1249. Групи альтернатив у списку техкарт

Прогін ERP `dev` використовує `https://dev.cukerochka.sbs` і API `https://dev.cukerochka.sbs/server`. Вкладення Jira повертає сторінку входу. Контракт узято з тексту задачі, а ширини 1600 і 1482 px обрано за межею 1482 px у фронтенді.

## Покриття вимог

- **Перенесення в «Сировину» — PASS на 1600 і 1482 px.** `REQ-MFG-001-ALT / AC-04` → `TC-UI-TM-ALT-005` → `TechMapAlternativeGroupsListUiTest.showsAlternativeGroupsInIngredientsAtBothBreakpoints`. Комірка містить звичайну сировину й власну групу. Окрема колонка відсутня. [1600 px](1600px.png), [1482 px](1482px.png).
- **Варіанти під назвою групи — PASS на 1600 і 1482 px.** Той самий AC і кейс підтвердили два вкладені варіанти з нормами 2 і 3.5 шт, ★ лише біля основного варіанта й окремий рядок без групи. [1600 px](1600px.png), [1482 px](1482px.png).

Сценарій перегляду не записує бізнес-дані. Підготовка виконується через API під `ADMIN` у динамічній виробничій локації. Перевірка відбувається в браузері. Поведінка прав і конкурентний запис поза зміною.

## Вихідний код ERP

- Backend — [Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git). `git fetch forgejo` успішний. Робоча гілка `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` містить локальні зміни. Локальна `develop` на `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` відстає на 349 комітів. Контролер прочитано з отриманого `forgejo/develop` `279ed5287620fc38907c2b1efe492baab46dff9a`.
- Frontend — [Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git). `git fetch forgejo` успішний. Робоча гілка `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` містить локальні зміни. Локальна `develop` на `3d7bbc089eb320b8918e7a43f79492023f13a836` відстає на 445 комітів. Список, таблицю й компонент розгортання прочитано з отриманого `forgejo/develop` `317617b5ccf4cb1a35a26bf75a525ae481943bc3`. Зміна CPMA-1249 має SHA `957b62e38b5b06e4a75b70ed230462f4f02996bd`.

Через локальні зміни в обох робочих деревах ревізії прочитано через `git show`.

## Запуск

Перші дві спроби зупинилися до TestNG через помилки компіляції в паралельних змінах інвентаризації. Перевірка повторена в ізольованій копії робочих джерел після появи виправлень. Збіг тесту, фікстури, сторінки та потрібних suite підтверджений SHA-256.

- `alternative-groups` — **48 PASS / 0 FAIL / 0 SKIP**, 202 успішні конфігураційні виклики TestNG. Suite включає суміжні API та UI-сценарії техкарт, виготовлення, планів, відстеження ресурсів, готовності до збирання та статистики. `TC-UI-TM-ALT-005` підтверджено в TestNG і Allure, тривалість 27,193 с. [TestNG](../../../../target/cpma-1249-verification/target/surefire-reports/testng-results.xml).
- `framework` — **191 PASS / 0 FAIL / 0 SKIP**, 15 успішних конфігураційних викликів. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` пройшов. [TestNG](../../../../target/cpma-1249-verification/target/framework-surefire/testng-results.xml).
- Cleanup тестових даних `tm-mo-e1c49f71` пройшов. GET підтвердив відсутність обох створених карт в активному списку й неактивний стан п’яти ресурсів, робочої, контрольної та батьківської локацій. Allure cleanup містить `failures=[]`.

## TCM

Після оновлення повторно прочитано опис вимоги, AC-04, кроки кейсу й зв’язок з автотестом. У кожному TCM опубліковано окремий прогін CPMA-1249 з фактичним результатом **1 PASS** для ERP `dev`. Обидва прогони прив’язали один кейс без пропусків. У кейсі підтверджено `PASS / AUTO`.

- Production TCM, проєкт 1. [REQ-MFG-001-ALT / AC-04](http://tcm.local/projects/1?feature=79), [TC-UI-TM-ALT-005](http://tcm.local/test-cases/by-test-id/TC-UI-TM-ALT-005), [прогін 452](http://tcm.local/test-runs/452).
- Stage TCM, проєкт 1. [REQ-MFG-001-ALT / AC-04](http://localhost:18100/projects/1?feature=79), [TC-UI-TM-ALT-005](http://localhost:18100/test-cases/by-test-id/TC-UI-TM-ALT-005), [прогін 149](http://localhost:18100/test-runs/149).
