# Адаптивна таблиця — вимірювання та прийняття меж, 2026-10-28

## Рішення користувача

Після початкових прогонів користувач явно погодив: виміряти точні фактичні ширини перемикання та прийняти їх як вимоги; назву меню «Колонки» також прийняти як очікувану поведінку. Це нова погоджена редакція контракту. Початкові FAIL за старими AC й докази залишаються в історії; статус старих прогонів не змінюється.

## План та середовище

ERP dev: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. ADMIN, Chromium, ширина в CSS px, розгорнуте бічне меню на табличних ширинах, початкова висота viewport 1000 px. Усі дані створює RelocationResponsiveFixture на власних динамічних parent/sender/recipient/supplier; три накладні й п'ять ресурсів. Cleanup з повторним GET архівації локацій.

TC-REL-RESP-UI-011 / exactModeSwitchWidths: через реальний resize і двійковий пошук знайти першу ширину кожного режиму на Видано/Отримано/В дорозі; визначення режиму за видимими native TH і computed line-clamp довгої примітки, без виклику продуктового layoutForWidth. Перевірити B-1/B/B+1 і повернення через межу, геометрію та відсутність overflow. Виконано: діагностичний пошук і фінальна перевірка погоджених меж — PASS.

Після вимірювання оновити AC-01…06/08, кейси та assert; запустити актуальний feature suite та framework/completeness, синхронізувати обидва TCM, повторно перевірити збережене.

Зміна презентаційна; нового конкурентного інваріанта немає. Бізнес-дії залишаються послідовною суміжною регресією.

## Ревізії SUT

git fetch origin успішний для tk і tk-ui. Обидва checkout codex/planerka брудні (67 і 48 записів відповідно); переключення/fast-forward заборонене clean-tree умовою і не виконувалось. tk HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b, origin/develop f3373f71b0e795650452a341cc601c98ff33bb7b, develop 0 локальних/4 відсутніх коміти. tk-ui HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9, origin/develop 53642b685a849816b00c1b8539847cea1fc3da09, develop 0 локальних/5 відсутніх комітів. Код UI фактично прочитаний через git show origin/develop; стан розгортання не виводиться із локального SHA.


## Виміряні та прийняті межі

У першому діагностичному виконанні на висоті 1000 px усі три вкладки показали однакові значення. 60 спостережень B-1/B/B+1 у двох напрямах, без горизонтального overflow. [Точний журнал спостережень](relocation-responsive-boundary-discovery-evidence/exact-mode-switch-widths.json).

| Режим | Нова погоджена ширина viewport |
|---|---|
| Картки | <1024 px |
| Маршрут без приміток | 1024–1263 px |
| Маршрут | 1264–1519 px |
| Компактні дії | 1520–1903 px |
| Повна таблиця | ≥1904 px |

Три верхні пороги на 16 px нижчі за початкові. Відкрите sidebar займає 248 px, штатні горизонтальні відступи — 24 px; доступна ширина контейнера становить viewport−272 px. UI-код використовує мінімальні ширини контейнера 1632/1248/992/736 та окремо примусово вмикає картки за viewport<1024. Точні viewport-межі стосуються цього стану sidebar, браузерного масштабу 100% та CSS px.

BUG-REL-RESP-01 і BUG-REL-RESP-02 прийняті користувачем як очікувана поведінка через зміну контракту. Продуктових виправлень не виконували; старі прогони та їхні FAIL не переписували.

## Трасування нового контракту до перевірок

- AC-01 → TC-001 / fullTable(1904,1919,2048): PASS, повна таблиця.
- AC-02 → TC-002 / compactActions(1520,1535,1903): PASS, компактні дії.
- AC-03 → TC-003 / combinedRoute(1264,1279,1519): PASS, маршрут.
- AC-04 → TC-004 / routeWithoutNotes(1024,1263): PASS, прихована примітка.
- AC-05 → TC-005 / mobileCards(375,768,1023): PASS, картки та нижні видимі дії без числового порога.
- AC-06 → TC-001…005 та TC-011 / exactModeSwitchWidths: PASS, 42 стани таблиці/карток та 120 сусідніх спостережень на висотах 1000/720 px.
- AC-07 → TC-006/010: PASS, деталі/індикатори й відсутність зайвої кнопки.
- AC-08 → TC-007: PASS, Колонки/точні значення/збереження після reload.
- AC-09 → TC-008: PASS, Esc/зовнішній клік/реальна прокрутка та межі viewport.
- AC-10 → TC-009: PASS, UI-дії на 1920/1536/768 px з повторним GET, точними залишками й контролем сусіднього запису. Інцидент до відкриття форми, без збереження.


## Тестові активи та запуски

Оновлено [REQ-REL-RESP](../../REQ-REL-RESP.md), поточний машинний маніфест [11 кейсів](../../relocation-responsive-cases.json), [UI-тести](../../../src/test/java/com/erp/tests/ui/RelocationResponsiveUiTest.java) та [Page Object](../../../src/main/java/com/erp/pages/RelocationResponsivePage.java). Клас уже зареєстрований у regression.xml, ui.xml і relocations.xml. Режими перевіряються на нових границях, а також на колишніх проблемних 1279/1535/1919 px.

Framework після зміни Java-тестів: **142 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS. [TestNG](relocation-responsive-accepted-framework-testng.xml), [підсумок](relocation-responsive-accepted-framework-results.json). Публікаційний скрипт тепер за замовчуванням читає поточний машинний маніфест, щоб наступний запуск не повернув старі AC з аудиту 2026-10-27; обидва Python-скрипти перевірені py_compile.

Перший прогін вимірювання: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. [TestNG](relocation-responsive-boundary-discovery-testng.xml), [результат](relocation-responsive-boundary-discovery-results.json), [cleanup](relocation-responsive-boundary-discovery-cleanup.json). Cleanup PASS, errors=0; власні локації 5662/5663/5664/5665 повторно GET з active=false, ресурси 6292…6296 архівовані, власні залишки прибрані; історичні передачі 26861…26863 збережені на архівованих локаціях.

Окремий діагностичний прогін: [production 246](http://tcm.lab/test-runs/246), [local 306](http://localhost:18100/test-runs/306). Він містить вимірювання на висоті 1000 px до фіксації числових assert; повний прогін нового контракту з висотами 1000/720 зберігається окремо.

Запуск фінального feature suite: env=dev, suite=relocations, groups=relocation-responsive; tcm.enabled=false, google.sheets.enabled=false, use.database=false, suite.artifact.sweep=false; test.output.directory=target/relocation-responsive-accepted-20261028. Реальні результати публікуються після завершення через дозволені TCM API зі стабільними remoteRunId, без зміни історичних результатів.


## Підтвердження точних меж у фінальному прогоні

TC-011 PASS: **120 спостережень** (B-1/B/B+1 та повернення через межу) на трьох вкладках за висот **720 і 1000 px**. Переходи однакові: 1024 / 1264 / 1520 / 1904. Кожен стан має власні PNG та JSON; документ і контейнери таблиці без горизонтального overflow, sidebar розгорнутий на табличних ширинах. [Фактичний журнал](relocation-responsive-accepted-evidence/exact-mode-switch-widths.json).

Початкові дефекти за попереднім контрактом описані в [історичному звіті](relocation-responsive-dev-report.md); їхнє прийняття не змінює старих TestNG/TCM результатів.


## Фінальний результат нового контракту

**Роботу завершено.** ERP dev, Chromium/ADMIN: **22 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. Усі **11 TC** та **10 AC** мають фактичне PASS-покриття. П'ять режимів перевірено у 42 станах; точні межі — ще 120 спостережень на висотах 720/1000 px. [Повний TestNG](relocation-responsive-accepted-dev-testng.xml), [фактичні результати](relocation-responsive-accepted-dev-results.json), [перевірка overflow 42 станів](relocation-responsive-accepted-overflow.json), [PNG/JSON докази](relocation-responsive-accepted-evidence/).

Попередні BUG-REL-RESP-01/02 мають статус «прийнято зміною вимог за рішенням користувача». Поточна поведінка відповідає новому погодженому контракту; виправлення SUT не виконували. Історичні FAIL за старою редакцією вимог залишені без змін.

Cleanup фінального виконання PASS, errors=0. Власні локації 5675/5676/5677/5678 повторно GET з active=false; залишки прибрано, ресурси 6321…6325 архівовано. Передачі 26869…26877 лишилися на архівованих власних локаціях. [Конфігурація й Allure-докази cleanup](relocation-responsive-accepted-cleanup.json). Разом із діагностичним прогоном підтверджено cleanup восьми власних локацій.

Межі перевірки: відкритий sidebar 248 px, CSS px, Chromium, штатні відступи, висоти 720/1000. Згорнуте меню, інші браузери, інший масштаб і міжпристроєве збереження не перевірялися. Повну ERP-регресію не запускали; суміжні дії, деталі, стовпці та меню перевірені в цьому feature suite. Збереження інциденту й повна RBAC-матриця лишилися поза scope, як у попередньому прогоні.

## TCM — синхронізація та повторне читання

Production: [REQ/AC та кейси](http://tcm.lab/projects/1?feature=185), [фінальний прогін 248](http://tcm.lab/test-runs/248), [read-back](relocation-responsive-accepted-production-final.json).

Local: [REQ/AC та кейси](http://localhost:18100/projects/1?feature=180), [фінальний прогін 309](http://localhost:18100/test-runs/309), [read-back](relocation-responsive-accepted-local-final.json).

В обох TCM перевірено документацію, 10 AC, 11 ACTIVE automated TC, зв’язки AC → TC → automation, усі PASS та фактичні executedAt. Environment=dev, version=accepted-contract-2026-10-28. Несинхронізованих записів немає.

- TC-REL-RESP-UI-001 / AC-01 / PASS: [production](http://tcm.lab/test-cases/2232), [local](http://localhost:18100/test-cases/2141).
- TC-REL-RESP-UI-002 / AC-02 / PASS: [production](http://tcm.lab/test-cases/2233), [local](http://localhost:18100/test-cases/2142).
- TC-REL-RESP-UI-003 / AC-03 / PASS: [production](http://tcm.lab/test-cases/2234), [local](http://localhost:18100/test-cases/2143).
- TC-REL-RESP-UI-004 / AC-04 / PASS: [production](http://tcm.lab/test-cases/2235), [local](http://localhost:18100/test-cases/2144).
- TC-REL-RESP-UI-005 / AC-05 / PASS: [production](http://tcm.lab/test-cases/2236), [local](http://localhost:18100/test-cases/2145).
- TC-REL-RESP-UI-006 / AC-07 / PASS: [production](http://tcm.lab/test-cases/2237), [local](http://localhost:18100/test-cases/2146).
- TC-REL-RESP-UI-007 / AC-08 / PASS: [production](http://tcm.lab/test-cases/2238), [local](http://localhost:18100/test-cases/2147).
- TC-REL-RESP-UI-008 / AC-09 / PASS: [production](http://tcm.lab/test-cases/2239), [local](http://localhost:18100/test-cases/2148).
- TC-REL-RESP-UI-009 / AC-10 / PASS: [production](http://tcm.lab/test-cases/2240), [local](http://localhost:18100/test-cases/2149).
- TC-REL-RESP-UI-010 / AC-07 / PASS: [production](http://tcm.lab/test-cases/2241), [local](http://localhost:18100/test-cases/2150).
- TC-REL-RESP-UI-011 / AC-06 / PASS: [production](http://tcm.lab/test-cases/2267), [local](http://localhost:18100/test-cases/2176).
