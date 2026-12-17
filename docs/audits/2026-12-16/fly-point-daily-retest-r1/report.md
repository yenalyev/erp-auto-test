# CPMA-5855 — повторна перевірка денних залишків

> **Актуальний висновок, 16.12.2026:** виправлення залишків на dev підтверджене в перевірених API/UI сценаріях: денна формула, перенесення на наступний день, операції заднім числом і штатне списання Файти від екіпажу. Вимогу до зміни сортування скасовано, тому відсутність кнопок не є чинним дефектом. Після цієї зміни виконано лише три зачеплені тести — 3 PASS; повний suite повторно не запускався. Єдиного фінального прогону «21 із 21 PASS» немає. Нічний cron окремо не перевірений. Нижче збережено історичні результати попереднього контракту; див. [оновлення контракту та ретест](../fly-point-sort-withdrawal-r1/report.md).

Дата: 16.12.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server. Production ERP та точка «Кіото» не тестуються. Контракт: 15 + 20 − 7 = 28; кінець дня переходить на початок наступного, без добового зсуву. Після останньої операції застосовується вже погоджений таймаут точних залишків до 300 секунд.

## План і фактичне покриття

До запуску всі рядки мали статус «Заплановано»; нижче внесено фактичні результати цього історичного прогону до скасування вимоги сортування. Актуальний висновок наведено на початку звіту.

| AC | TC → автотест | Сценарій | Статус |
|---|---|---|---|
| AC-07 | TC-FP-HIST-API-011 → FlyPointOperationHistoryApiTest#dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements | 15+20−7=28, наступний день 28−3=25; деталі, повторний GET, контрольна точка | PASS: [API-011](dev/TC-FP-HIST-API-011.md), [UI-004](dev/TC-FP-HIST-UI-004.md) |
| AC-07 | TC-FP-HIST-UI-004 → FlyPointsUiTest#dailySummaryMatchesExpandedMovementsAndCurrentStock | Реальне відкриття вкладки, денні клітинки, розгортання 35/28, скриншоти | PASS: [API-011](dev/TC-FP-HIST-API-011.md), [UI-004](dev/TC-FP-HIST-UI-004.md) |
| AC-04 | TC-FP-HIST-API-002/008 | Надходження та видача заднім числом, період, фізичні залишки | PASS: [002](dev/TC-FP-HIST-API-002.md), [008](dev/TC-FP-HIST-API-008.md) |
| AC-05 | TC-FP-HIST-API-004/005 | Сумісні надходження та конфліктні видачі через barrier; перекриття, точні запаси, відсутність дублів | PASS: [004](dev/TC-FP-HIST-API-004.md), [005](dev/TC-FP-HIST-API-005.md) |
| AC-08 | TC-FP-HIST-API-012/013/014, TC-FP-HIST-UI-005 | Найраніший рух, кілька контрагентів дня, без знімка та з початковим знімком, фільтри API/UI | PASS: [012](dev/TC-FP-HIST-API-012.md), [013](dev/TC-FP-HIST-API-013.md), [014](dev/TC-FP-HIST-API-014.md), [UI-005](dev/TC-FP-HIST-UI-005.md) |
| AC-01 | TC-UI-FLY-POINTS-005/006 | Картка, порожня історія, повернення до залишків | PASS обох; [TestNG](dev-testng.xml) |
| AC-02 | TC-FP-HIST-API-001/007/009/010, TC-FP-HIST-UI-002 | Типи рухів, скасування, одноразове списання, денні колонки й розгортання | API PASS; UI-002 колонки й деталі PASS, сортування FAIL; [результати](dev-results.md) |
| AC-03 | TC-FP-HIST-API-003, TC-FP-HIST-UI-002/003 | Відбори та зміна сортування за попередньою редакцією AC-03 | API PASS; історичні UI FAIL через сортування. Цю вимогу згодом скасовано, три зачеплені кейси повторено: [3 PASS](../fly-point-sort-withdrawal-r1/report.md). Початкові докази: [UI-002](dev/TC-FP-HIST-UI-002.md), [UI-003](dev/TC-FP-HIST-UI-003.md) |
| AC-06 | TC-FP-HIST-API-006 | Доступ своєї точки, 403 для іншого підрозділу | PASS: [006](dev/TC-FP-HIST-API-006.md) |

Початкові 20 методів уже існують у підтримуваному suite `fly-point-operation-history`, класи зареєстровані в `regression.xml`. Для перегонів прочитано процедуру concurrency.md; клієнтське перекриття не доводить перекриття транзакцій БД.

Додаткова перевірка AC-02/AC-07 → **TC-FP-HIST-API-015** → `FlyPointOperationHistoryApiTest#attachedCrewWriteOffKeepsPointDailyFormulaAndHistoryComplete`: **PASS**. Надходження 15 учора й 20 сьогодні на ізольовану точку; власний PENDING FLIGHT source зі storageId дочірнього екіпажу та flyPointStorageId точки, amount=7; клієнтський PUT complete з writeOffIdentifiers. Фізичний запас точки 28, контрольний 9 без змін; повна денна історія 15/+20/−7/28 з двома документами сьогодні й деталями 35/28. [Докази й cleanup source](crew-r2/TC-FP-HIST-API-015.md), [відповідь після поправок](crew-r2/TC-FP-HIST-API-015-04.md). Polling точних денних значень зайняв 5,038 с, не є production SLA. Новий метод автоматично входить у class-based feature та regression suites.

## Актуальність коду та перевірка гіпотези

| Repo | Forgejo URL | Checkout / HEAD | Отриманий і прочитаний develop | Fetch / оновлення |
|---|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 79f54ee44ad94161c16593e74b403d98d14986e9 | Fetch успішний поза sandbox; dirty tree, checkout збережено. Локальна develop: 0 власних / 466 віддалених комітів. Читання git show/grep forgejo/develop |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 88480a0afb82d0ddd0cd513b85d1904e578d8e16 | Fetch успішний поза sandbox; dirty tree, checkout збережено. Локальна develop: 0 власних / 572 віддалених коміти. Читання git show/grep forgejo/develop |

У develop є `50a9d651e5cdbc62c6ad2519981f2056adb4d223` від 11.12.2026: snapshot scheduler має `zone = "${tk.time-zone:Europe/Kyiv}"`, закриває поточний день і відкриває наступний. V256 зсуває історичні знімки (to_date від 02.11.2026, from_date від 03.11.2026); V257 додає поправки до старих рухів до встановлення V238. Межі міграцій у коді не доводять коректності або застосування на production.

Щохвилинний cron поправок не має zone, але обчислює вікна через `DateTimeUtil.defaultZone()`. Відсутність zone для щохвилинного запуску сама по собі не доводить добового зсуву. Frontend передає фільтри через `/fly-points/{id}/operation-history` і рендерить `balanceStart/balanceEnd` із API. SQL групує операції та обчислює залишки за бізнес-днем. Продуктовий код не редагувався.

Нічний scheduler, DST, production міграції/історичні дані «Кіото» не покриваються цим інтеграційним прогоном; це межі висновку. Глобальні jobs не запускаються. API-014 використовує наявний ізольований JDBC seam лише для власного початкового знімка з видаленням у finally.

Гіпотеза про екіпажі має підставу в актуальному коді: `RelocationUtil.stockOwnerOf` і SQL `stock_owner_id` відносять запас дочірнього CREW до батьківського FLY_POINT, тоді як `FlyPointDashboardRepository` у `filtered` має `roh.storage_id = :flyPointId`. Для runtime перевірки штатного списання Файти від екіпажу додано API-015; бізнес-очікування береться з чинних AC-02 (усі рухи, що змінюють запас) та AC-07 (денна формула), не з реалізації.

## Виконання

Перша sandbox-спроба не виконала бізнес-перевірок: **0 PASS / 0 FAIL / 20 SKIP**, 8 configuration failures (DNS dev і відсутній browser context). [Результати](sandbox-attempt-results.md), [TestNG](sandbox-attempt-testng.xml). Дані ERP не створювалися: setup зупинився до першого успішного запиту. Цей результат не є дефектом продукту.

Після дозволеної мережевої перевірки dev повернув HTTP 200. Новий незалежний прогін r2 використовує Java 21 та headless Chrome; TCM listener вимкнено для контрольованого імпорту фактичних результатів в обидва TCM. Suite sweep вимкнено; cleanup виконується лише для відстежених власних даних. Результати наведено нижче.

## Підсумок виконання та стан продукту

| Виконання | PASS | FAIL | SKIP | Configuration failures/skips | Доказ |
|---|---|---|---|---|---|
| Повний підтримуваний suite історії, dev | 18 | 2 | 0 | 0 | [Результати](dev-results.md), [TestNG](dev-testng.xml) |
| Новий сценарій списання екіпажу + регресія існуючого API-010 після зміни fixture | 2 | 0 | 0 | 0 | [Результати](crew-r2-results.md), [TestNG](crew-r2-testng.xml) |
| Framework після фінальних змін | 193 | 0 | 0 | 0 | [Результати](framework-verified-results.md), [TestNG](framework-verified-testng.xml) |
| Перша спроба підготовки сценарію екіпажу | 0 | 1 | 0 | 0 | [Результати](crew-r1-results.md), [TestNG](crew-r1-testng.xml) |

Історичний підсумок до скасування сортування за унікальними кейсами фічі: **19 PASS / 2 FAIL / 0 SKIP** (21 кейс із кількох запусків; API-010 повторено успішно). Це не результат одного прогону на 21 кейс. Повний domain suite на той момент містив 20 кейсів і дав 18 PASS / 2 FAIL; API-015 перевірено додатково. Після скасування вимоги виконано окремий ретест трьох зачеплених кейсів — 3 PASS. Повний suite після останніх змін не перезапускався, тому результат «21 із 21 PASS одним фінальним прогоном» не підтверджено. Початковий невдалий arrange і sandbox SKIP збережені окремо; вони не включені як продуктові дефекти. Повну ERP-регресію не запускали. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. Компіляція Java 21, синтаксис TCM sync Python та git diff --check — PASS.

Початкова спроба API-015 помилково використала звичайний relocation send від екіпажу з нульовим власним запасом замість штатного списання Файти з батьківської точки; API повернув HTTP 400 «залишок буде менше нуля». Assert історії не виконувався. Виправлено підготовку сценарію після читання `InventoryWriteOffService`: штатний write-off використовує flyPointStorage/батьківську точку. Числові очікування не послаблено; невдале виконання збережено як TEST_SETUP_INVALID. Воно не доводить дефект історії.

Цільова арифметика і перенесення залишків на нових dev даних підтверджені, дефект користувача в цих сценаріях не відтворився. Гіпотеза про пропуск штатного списання Файти від екіпажу **не підтвердилася**: рух є в історії точки, totalOut=7, balanceEnd=28. Це висновок для конкретного перевіреного source flow, не гарантія всіх можливих операцій екіпажів. SHA deployed artifact не встановлено.

### Скасований висновок про сортування

16.12.2026 користувач уточнив, що зміна сортування не потрібна, і попросив видалити баг. Баг-опис прибрано з цього звіту; відсутність кнопок більше не є дефектом за оновленим AC-03. Попередні фактичні FAIL UI-002/UI-003 збережено лише як історію виконання старого контракту; їх не переписували на PASS. [Актуальний контракт і новий ретест](../fly-point-sort-withdrawal-r1/report.md).

## Cleanup

`cleanUpHistoryFixtures`, `cleanupFlyPointsScenario` та `globalTeardown` основного suite — PASS. У фінальному сценарії екіпажу `cleanUpHistoryFixtures` і `globalTeardown` — PASS. Код hooks перевірив повторними GET `active=false` для всіх відстежених власних локацій і ресурсів. Configuration failures/skips відсутні в обох результативних dev прогонах. Початкова помилка arrange також має PASS cleanup. [TestNG основного прогону](dev-testng.xml), [TestNG нового сценарію](crew-r2-testng.xml).

API-014 видалив власний початковий знімок із readback snapshots=0; [доказ](dev/TC-FP-HIST-API-014.md). Проведені FLIGHT джерела залишилися audit history на архівованих власних локаціях; незавершені PENDING seeds видаляються в close з повторним читанням. [Cleanup джерела екіпажу](crew-r2/TC-FP-HIST-API-015-09.md). Глобальні jobs і sweep не запускалися, сторонні дані не видалялися.

## Змінені тестові активи

- [API-тести](../../../../src/test/java/com/erp/tests/functional/storage/FlyPointOperationHistoryApiTest.java): додано API-015 для штатного списання від екіпажу, з динамічними target/crew/control і повторними GET.
- [Fixture](../../../../src/main/java/com/erp/fixtures/FlyPointHistoryWriteOffFixture.java): окремі storageId source екіпажу та flyPointStorageId; старий constructor збережений, API-010 повторено.
- [Контракт/покриття](../../../REQ-FLY-POINT-HISTORY.md): додано зв'язок нового TC з чинними AC-02/AC-07; бізнес-вимоги не змінювалися.
- [TCM sync](../../../../scripts/sync_tcm_fly_point_history.py): кейс API-015, ті самі стабільні REQ/AC і automation mapping. Класи вже є в domain/UI/regression suites.

## TCM і завершення

**Погоджену роботу агента завершено.** Dev scope, новий автотест, зачеплену регресію, докази, cleanup та TCM перевірено. Актуальний стан продукту: виправлення залишків підтверджене на dev у перевірених сценаріях; сортування не є вимогою чи чинним дефектом. Це не означає, що після зміни контракту повторено всі 21 кейс: останній ретест охопив лише три зачеплені кейси. Production «Кіото», застосування/ефект production міграцій, реальний нічний cron і DST залишаються неперевіреними.

Під час цього історичного виконання в обох TCM оновлено й повторно прочитано **REQ-FLY-POINT-HISTORY, 8 AC та 21 кейс**; automation=true і метод нового API-015 перевірено. Зв'язки старих кейсів та REQ-CREW-STOCK/AC-27 збережено. Після кожного імпорту прочитано run items та executionStatus пов'язаних кейсів; об'єднання на той момент дало 19 PASS / 2 FAIL у кожному TCM, ERP environment=dev. Пізніші зміни AC-03 і прогін трьох кейсів описані в [окремому звіті](../fly-point-sort-withdrawal-r1/report.md). Історія попередніх прогонів збережена.

- [Production: вимога та кейси](http://tcm.local/projects/1?feature=214), [контракт readback](production-contract-readback.md).
- [Stage: вимога та кейси](http://localhost:18100/projects/1?feature=139), [контракт readback](stage-contract-readback.md).

| TCM | Виконання | Фактичні результати | Прогін / перевірений readback |
|---|---|---|---|
| Production | Основна історія точки, dev | 16 PASS / 2 FAIL / 0 SKIP | [658](http://tcm.local/test-runs/658), [readback](production-dev-REQ-FLY-POINT-HISTORY.md) |
| Production | Пов'язана картка/повернення до запасів | 2 PASS | [659](http://tcm.local/test-runs/659), [readback](production-dev-REQ-CREW-STOCK.md) |
| Production | Новий API-015 та повтор API-010 | 2 PASS | [660](http://tcm.local/test-runs/660), [readback](production-crew-r2-REQ-FLY-POINT-HISTORY.md) |
| Stage | Повний основний domain suite, dev | 18 PASS / 2 FAIL / 0 SKIP | [334](http://localhost:18100/test-runs/334), [readback](stage-dev-REQ-FLY-POINT-HISTORY.md) |
| Stage | Новий API-015 та повтор API-010 | 2 PASS | [335](http://localhost:18100/test-runs/335), [readback](stage-crew-r2-REQ-FLY-POINT-HISTORY.md) |

Окремо збережено sandbox SKIP: production [655](http://tcm.local/test-runs/655) і [656](http://tcm.local/test-runs/656), stage [332](http://localhost:18100/test-runs/332); початкову помилку підготовки API-015: production [657](http://tcm.local/test-runs/657), stage [333](http://localhost:18100/test-runs/333). TEST_SETUP_INVALID явно пояснено в errorMessage; ці записи не оголошуються дефектами продукту. Пізніші коректні результати опубліковано окремо, без перезапису історії. Наведені readback-файли фіксують стан на момент відповідного імпорту, а не є підтвердженням нового повного прогону після зміни контракту.

Синхронізація спочатку була заблокована sandbox DNS; повторена дозволеним доступом до точних endpoint http://tcm.local та http://localhost:18100, project 1. Для прискорення повторних звернень DNS кешувався лише всередині Python процесу; системні налаштування не змінювалися. Токени не включені у звіт. [Cleanup readback](cleanup-readback.md).
