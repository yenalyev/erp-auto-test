# CPMA-1263 — ретест виробництва без горизонтальної прокрутки

4 грудня 2026 року, 16:21–16:24 Europe/Kyiv. ERP dev `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Chrome через Playwright, роль ADMIN. [Вимога](../../../REQ-MFG-RESP.md) · [Автотест](../../../../src/test/java/com/erp/tests/ui/ProductionResponsiveUiTest.java)

## Ретест CPMA-1263

**3 PASS, 0 FAIL, 0 SKIP**, без збоїв конфігурації. Перевірено 10 ширин від 375 до 2048 CSS px, включно з 767, 768 і 769 px. На 768 і 769 px з розгорнутим сайдбаром панель дій умістилася в документ, кнопка «Експорт в Excel» була повністю видима, переповнення документа та журналу не зафіксовано. Попереднє переповнення на 60 і 59 px відповідно більше не відтворилося. [Попередній прогін](../production-responsive-cpma-1263/report.md) · [TestNG](responsive-testng.xml) · [Виміри Playwright](measurements.md)

- **AC-01 → TC-MFG-RESP-UI-001 → `productionAdaptsWithoutHorizontalScroll` → PASS.** Окремі колонки, компактне групування партії та зміни, мобільна картка, дії, відкриття власного запису й повторний GET. [1440 px](TC-MFG-RESP-UI-001-1440.png) · [768 px](TC-MFG-RESP-UI-001-768.png) · [769 px](TC-MFG-RESP-UI-001-769.png)
- **AC-02 → TC-MFG-RESP-UI-002 → `disassembleAdaptsWithoutHorizontalScroll` → PASS.** Перемикання на «Розбір», групування партії та зміни, картка, дії, редагування й повторний GET. [1440 px](TC-MFG-RESP-UI-002-1440.png) · [768 px](TC-MFG-RESP-UI-002-768.png) · [769 px](TC-MFG-RESP-UI-002-769.png)
- **AC-03 → TC-MFG-RESP-UI-003 → `nonSeriesAdaptsWithoutHorizontalScroll` → PASS.** Довга назва переноситься, опис, кількість людей, сировина й дії доступні. Перевірено відкриття редагування та повторний GET. [1440 px](TC-MFG-RESP-UI-003-1440.png) · [375 px](TC-MFG-RESP-UI-003-375.png)

На 375 px вкладки переносяться на кілька рядків. Контейнер має `scrollWidth=343` і `clientWidth=343` на всіх трьох екранах. Перевірка охопила стан «Зміна не вказана». Записи з призначеною зміною, інші ролі й браузери, збереження редагування та вміст XLSX були поза scope цього UX-ретесту. Перегонів у сценарії верстки немає. [Виміри](measurements.md) · [Смуга вкладок на 375 px](TC-MFG-RESP-UI-003-375.png)

## Суміжна регресія колонки «Локація»

**6 PASS, 0 FAIL, 0 SKIP**, без збоїв конфігурації. Перевірено заголовок і значення колонки, її доступність у різних робочих просторах, приховування й відновлення, збереження налаштувань після перезавантаження. Чотири TCM-кейси відповідають шести виконанням TestNG через три варіанти робочого простору в одному кейсі. [TestNG](location-testng.xml)

## Перевірки тестового коду

Suite `framework` — **191 PASS, 0 FAIL, 0 SKIP**, включно з `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`. У наявних автотестах актуалізовано описи перевірки панелі, самі assertions залишилися чинними. Початковий запуск framework у sandbox завис. Повторний запуск завершився успішно, завислий процес зупинено. [TestNG](framework-testng.xml)

## Cleanup

`cleanupResponsiveData` і `cleanupColumnData` — PASS. Видалено власні записи, деактивовано техкарти й ресурси. Повторні API GET підтвердили архівацію локацій `15029`, `15030` для ретесту та `15031`, `15032`, `15033` для суміжної регресії. [TestNG ретесту](responsive-testng.xml) · [TestNG регресії](location-testng.xml)

## TCM

У двох TCM уточнено перевірку панелі дій на 768 і 769 CSS px та послідовність ширин у трьох кейсах. Вимогу, AC, зв’язки з автотестами й нові результати повторно прочитано в обох середовищах. Історичний FAIL доступний у попередньому прогоні.

- **Stage, проєкт 1.** [REQ-MFG-RESP](http://localhost:18100/features/131) · [UI-001](http://localhost:18100/test-cases/1479) · [UI-002](http://localhost:18100/test-cases/1480) · [UI-003](http://localhost:18100/test-cases/1481) · [Ретест 170](http://localhost:18100/test-runs/170) · [Регресія 171](http://localhost:18100/test-runs/171) · [Звірка ретесту](tcm-stage-responsive.md) · [Звірка регресії](tcm-stage-location.md)
- **Production, проєкт 1.** [REQ-MFG-RESP](http://tcm.local/features/210) · [UI-001](http://tcm.local/test-cases/2640) · [UI-002](http://tcm.local/test-cases/2641) · [UI-003](http://tcm.local/test-cases/2642) · [Ретест 473](http://tcm.local/test-runs/473) · [Регресія 474](http://tcm.local/test-runs/474) · [Звірка ретесту](tcm-production-responsive.md) · [Звірка регресії](tcm-production-location.md)

## Ревізії ERP

- **Backend `tk`.** Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Forgejo відхилив поточні облікові дані під час fetch. Маршрути прочитано з раніше отриманого `forgejo/develop` `e7da2cbeb174d76901af3f3d614be9ea6cc7aa08`. Локальна `develop` має 0 власних комітів і відстає від цього ref на 354.
- **Frontend `tk-ui`.** Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Для fetch потрібна авторизація. Верстку прочитано з раніше отриманого `forgejo/develop` `d75835d16c4c96285eef2a330b7c945eb493244d`. Локальна `develop` має 0 власних комітів і відстає від цього ref на 455.

Свіжість обох refs не підтверджено. В обох робочих деревах були локальні зміни. Висновок про dev ґрунтується на браузерних вимірах. SHA розгорнутої збірки не визначали.
