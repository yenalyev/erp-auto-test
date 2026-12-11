# CPMA-1263 — Виробництво без горизонтальної прокрутки

4 грудня 2026 року, Europe/Kyiv. ERP dev `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Playwright, Chromium, підтримуваний suite `production` з групою `production-responsive`. [Вимога](../../../REQ-MFG-RESP.md) · [Автотест](../../../../src/test/java/com/erp/tests/ui/ProductionResponsiveUiTest.java)

## Фінальний прогін dev

**1 PASS, 2 FAIL, 0 SKIP**, без збоїв конфігурації. Зафіксовано один дефект панелі дій, спільний для «Виготовлення» і «Розбору». Режими таблиці та карток, групування даних, відкриття редагування на 375 CSS px і повторний GET пройшли на трьох екранах. [Виміри й скриншоти](dev-r3/results.md) · [TestNG](dev-r3/testng-results.xml)

- **AC-01 → TC-MFG-RESP-UI-001 → `productionAdaptsWithoutHorizontalScroll` → FAIL.** Уміст і дії серійного запису доступні в усіх режимах. Документ переповнюється на 768 і 769 CSS px. [Компактний рядок](dev-r3/TC-MFG-RESP-UI-001-1440.png) · [Переповнення на 768 px](dev-r3/TC-MFG-RESP-UI-001-768.png) · [Редагування на 375 px](dev-r3/TC-MFG-RESP-UI-001-edit-375.png)
- **AC-02 → TC-MFG-RESP-UI-002 → `disassembleAdaptsWithoutHorizontalScroll` → FAIL.** Уміст і дії запису розбору доступні в усіх режимах. Документ переповнюється на 768 і 769 CSS px. [Компактний рядок](dev-r3/TC-MFG-RESP-UI-002-1440.png) · [Переповнення на 768 px](dev-r3/TC-MFG-RESP-UI-002-768.png) · [Редагування на 375 px](dev-r3/TC-MFG-RESP-UI-002-edit-375.png)
- **AC-03 → TC-MFG-RESP-UI-003 → `nonSeriesAdaptsWithoutHorizontalScroll` → PASS.** Довга назва, опис, кількість людей і сировина доступні в компактному рядку й картці. Журнал і документ умістилися на всіх перевірених ширинах. [Компактний рядок](dev-r3/TC-MFG-RESP-UI-003-1440.png) · [Картка на 375 px](dev-r3/TC-MFG-RESP-UI-003-375.png) · [Редагування на 375 px](dev-r3/TC-MFG-RESP-UI-003-edit-375.png)

Перевірено власні записи під ADMIN. Для серійного виробництва й розбору перевірено відображення стану «Зміна не вказана»; окремі взаємодії з призначеною зміною та інші браузери не входили до прогону. Робочий простір і тестові дані створено динамічно. `cleanupResponsiveData` — PASS. Повторні API GET підтвердили архівацію власних локацій `14980` і `14979`. [Доказ очищення](dev-r3/results.md)

У двох попередніх діагностичних прогонах виправлено зчитування заголовків та перевірку порядку тексту у клітинці. Збережено окремі результати діагностики. [Перший TestNG](r1-diagnostic/testng-results.xml) · [Другий TestNG](dev-r2/testng-results.xml)

## Відтворений дефект

1. Увійти з доступом до виготовлення, розбору й експорту. Обрати одну локацію та відкрити «Виробництво» з розгорнутим сайдбаром.
2. Встановити ширину вікна на 768 або 769 CSS px. Перевірити «Виготовлення», потім перемкнути «Тип робіт» на «Розбір».
3. Перевірити правий край панелі дій та ширину документа.

**Очікувано.** Панель дій і запис повністю вміщуються у вікно. Кнопка «Експорт в Excel» доступна без горизонтальної прокрутки сторінки.

**Фактично.** Документ має ширину 828 CSS px на обох перевірених розмірах. За ширини вікна 768 px переповнення становить 60 px, за 769 px — 59 px. Правий край кнопки «Експорт в Excel» має координату 828 px. На 767 і 375 px переповнення документа не зафіксовано. Картки записів містяться в журналі, але панель дій розширює всю сторінку.

У прочитаній ревізії `ProductionListPage.tsx` переводить обидві групи дій в один flex-рядок починаючи з `md`. Це узгоджується зі зміною між 767 і 768 px, зафіксованою на dev. [Екран на 768 px](dev-r3/TC-MFG-RESP-UI-001-768.png)

### Спільна смуга вкладок

Вимірювання навігації виконано окремо від ширини документа й журналу. На 375 px смуга вкладок займає 343 px, а її вміст — 980 px. Для доступу до правих вкладок потрібне внутрішнє горизонтальне гортання. У Forgejo `PageTabs.tsx` застосовує `overflow-x-auto`. Ця поведінка стосується спільної навігації трьох екранів.

## Суміжна регресія колонки «Локація»

**6 PASS, 0 FAIL, 0 SKIP**, без збоїв конфігурації. Перевірено назву й значення клітинок, перемикання робочих просторів, приховування й повернення колонок та збереження налаштувань після перезавантаження. Тести, які перевіряють окремі колонки, працюють на 2048 CSS px. Cleanup власних записів і локацій підтверджено. [Результати й cleanup](location-regression/results.md) · [Stage, прогін 167](http://localhost:18100/test-runs/167) · [Production, прогін 469](http://tcm.local/test-runs/469)

## Перевірки тестового коду

Suite `framework` — **191 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Результати](framework/results.md) · [TestNG](framework/testng-results.xml)

## TCM

В обох TCM повторно прочитано вимогу, три AC і три автоматизовані кейси після запису. Для фінального прогону підтверджено `environment=dev`, 1 PASS і 2 FAIL з причинами. Суміжний прогін містить 4 PASS-кейси, один з яких має три виконання у TestNG.

- **Stage, проєкт 1.** [REQ-MFG-RESP](http://localhost:18100/features/131) · [UI-001](http://localhost:18100/test-cases/1479) · [UI-002](http://localhost:18100/test-cases/1480) · [UI-003](http://localhost:18100/test-cases/1481) · [Прогін 168](http://localhost:18100/test-runs/168) · [Звірка](tcm-stage-cpma-1263-dev-20261204-r3.md). Для суміжного прогону відновлено відсутні записи з чинними бізнес-ідентифікаторами production TCM. [REQ-MFG-LOCATION](http://localhost:18100/features/132) · [Прогін 167](http://localhost:18100/test-runs/167) · [Звірка](tcm-stage-cpma-1263-dev-20261204-location.md)
- **Production, проєкт 1.** [REQ-MFG-RESP](http://tcm.local/features/210) · [UI-001](http://tcm.local/test-cases/2640) · [UI-002](http://tcm.local/test-cases/2641) · [UI-003](http://tcm.local/test-cases/2642) · [Прогін 470](http://tcm.local/test-runs/470) · [Звірка](tcm-production-cpma-1263-dev-20261204-r3.md) · [Суміжний прогін 469](http://tcm.local/test-runs/469) · [Звірка](tcm-production-cpma-1263-dev-20261204-location.md)

## Ревізії ERP

- **Backend `tk`.** Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. Fetch успішний. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Локальна `develop` має 0 власних комітів і відстає від Forgejo на 354. Через незакомічені зміни checkout не перемикався. Для перевірки маршрутів виробництва і розбору прочитано `forgejo/develop` `e7da2cbeb174d76901af3f3d614be9ea6cc7aa08`.
- **Frontend `tk-ui`.** Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. Fetch успішний. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Локальна `develop` має 0 власних комітів і відстає від Forgejo на 455. Через незакомічені зміни checkout не перемикався. Прочитано `forgejo/develop` `d75835d16c4c96285eef2a330b7c945eb493244d`, який містить CPMA-1263.

Висновок про dev ґрунтується на браузерному прогоні. SHA розгорнутої збірки не визначали.
