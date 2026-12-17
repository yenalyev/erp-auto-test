# CPMA-5855 — денні залишки історії точки вильоту

Дата: 15.12.2026, Europe/Kyiv. Середовище виконання: dev, UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не тестувався. Основний сценарій дефекту пройшов у нових API/UI тестах; суміжна регресія має FAIL. Результат не означає повну перевірку production або нічного cron.

## Контракт і заплановане покриття

Очікування користувача: залишок на початок + надходження − списання = залишок на кінець; цей результат переходить на початок наступного дня. Приклад: 15 + 20 − 7 = 28.

| AC | TC / метод | Перевірка | Результат до запуску |
|---|---|---|---|
| AC-07 | TC-FP-HIST-API-011 / dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements | D−2: 15+20−7=28; D−1: 28−3=25; деталі; період; контрольна точка; фізичний запас | [PASS, відповіді API](dev/TC-FP-HIST-API-011.md) |
| AC-07 | TC-FP-HIST-UI-004 / dailySummaryMatchesExpandedMovementsAndCurrentStock | Реальні переходи до вкладки й розгортання; денні клітинки 15/+20/−7/28; деталі 35/28; запас отримувача | [PASS, скриншоти й відповідь](dev/TC-FP-HIST-UI-004.md) |
| AC-04 | TC-FP-HIST-API-002, 008 | Надходження та видача заднім числом | [FAIL 002](dev/TC-FP-HIST-API-002.md), [FAIL 008](dev/TC-FP-HIST-API-008.md), негайне читання |
| AC-05 | TC-FP-HIST-API-004, 005 | Сумісні конкурентні надходження та конфліктні видачі | [FAIL 004, проміжні залишки](dev/TC-FP-HIST-API-004.md); [PASS 005, відмова подвійній видачі](dev/TC-FP-HIST-API-005.md) |
| AC-01 | TC-UI-FLY-POINTS-005, 006 | Відкриття картки, історії та повернення до залишків | PASS обох; [TestNG](dev-results.md) |
| AC-02 | TC-FP-HIST-API-001, 007, 009, 010; TC-FP-HIST-UI-002 | Типи рухів, списання, втрата без подвійного списання, інвентаризація; колонки та сортування за операцією | 4 API PASS; UI FAIL: денні колонки замість колишнього плоского формату, відсутнє сортування за операцією |
| AC-03 | TC-FP-HIST-API-003; TC-FP-HIST-UI-003 | Відбори та сортування | API PASS; UI FAIL: кнопки сортування «Дата» / «Ресурс» відсутні; знаки, кольори, відбори до цих assert виконані |
| AC-06 | TC-FP-HIST-API-006 | Своя точка доступна, чужа повертає 403 | [PASS](dev/TC-FP-HIST-API-006.md) |

Очікування до 95 секунд стосується лише наявності balanceStart/balanceEnd після роботи асинхронного сервісу поправок. Точні значення перевіряються один раз після готовності. Тест не викликає глобальні jobs, не змінює snapshots і не підміняє відповіді API. Нічний cron о 23:57, часові межі DST і застосування міграцій на історичних production-даних залишаються неперевіреними цим запуском. Перекриття клієнтських запитів у конкурентних тестах не доводить перекриття транзакцій БД.

## Актуальність продуктових джерел

| Repo | Forgejo URL | Checkout / HEAD | Отриманий і прочитаний develop | Fetch / checkout |
|---|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 921edc24925b650872b91610d01e6d524d0b0042 | Fetch успішний; дерево має сторонні зміни, checkout не оновлювався; git show / git grep forgejo/develop |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | a103504ed0ad519709e6a89f930ec3e9a89bf30d | Fetch успішний; дерево має сторонні зміни, checkout не оновлювався; git show / git grep forgejo/develop |

Локальна develop не має власних комітів поза Forgejo, але відстає на 458 backend / 569 frontend комітів. Зміни робочого дерева збережено. Продуктовий код не редагувався.

## Перевірка гіпотези причини

У backend develop є коміт `50a9d651e5cdbc62c6ad2519981f2056adb4d223`, CPMA-5855 від 11.12.2026. Він додає zone Europe/Kyiv до snapshot cron, закриває closingDay=today та відкриває openingDay=today+1. V256 зміщує старі snapshots від 02.11.2026, V257 додає поправки для операцій, записаних до встановлення V238. Це підтвердження наявності виправлення у вихідному коді, не підтвердження розгортання або коректності production-даних.

`StockSnapshotCorrectionService` запускається щохвилини, а його вікна обчислюються через DateTimeUtil.defaultZone(). Відсутність zone в щохвилинному cron сама по собі не доводить добовий зсув. Гіпотеза про екіпажі потребує окремого контрольованого сценарію; не оголошується підтвердженою.

## Прогони, cleanup та TCM

Підтримуваний suite `fly-point-operation-history`: **16 тестів, 11 PASS, 5 FAIL, 0 SKIP**. Окремо 1 configuration failure — `cleanupFlyPointsScenario`, HTTP 503 `no available server`. Тести не перепозначалися після діагностичних читань. [Фактичні результати](dev-results.md), [TestNG XML](dev-testng.xml).

`framework`: **191 PASS, 0 FAIL, 0 SKIP**, без configuration failures. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Результати](framework-results.md), [XML](framework-testng.xml). Нові методи знаходяться у вже зареєстрованих `FlyPointOperationHistoryApiTest` / `FlyPointsUiTest`, UI метод доданий у підтримуваний feature suite.

Запуск: Java 21, окремі build/results каталоги `target/fp-daily-build-20261215`, `target/fp-daily-dev-20261215-r1`, `target/fp-daily-framework-20261215`. `-Denv=dev -Dsuite=fly-point-operation-history -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`; TCM опубліковано окремо з фактичного XML, щоб явно синхронізувати обидва endpoints. Чинний TC-010 окремо використовує власний JDBC seed через наявну fixture; він PASS. Глобальні stock jobs та імпорт Файти не запускалися.

Після завершення основних сценаріїв dev тимчасово повертав HTTP 503 під час UI cleanup. API cleanup class hook — PASS; UI hook — FAIL. Дані для повторного cleanup відновлені з успішних POST request/response attachments саме цього виконання: [маніфест](owned-manifest.md). Сторонніх ID/пошуку за загальним префіксом не використовувалося. Перша recovery-спроба не врахувала залишки на активній локації (HTTP 400); додано штатний InventoryFixture.clearStock з перевіркою належності всіх ресурсів маніфесту. Друга зупинилася на надто вузькій перевірці тестової назви; її виправлено, зберігши звірку точних імен. **Фінальний recovery завершився успішно: 22 локації та 17 ресурсів, усі active=false підтверджені повторним GET.** [Readback cleanup](cleanup-recovery.md); первинні спроби збережені окремо. Проведені документи й рухи залишаються аудитом архівованих тестових локацій. Початковий configuration FAIL не переписано.

## Знайдені розбіжності та межі висновків

1. **Залишки після операцій заднім числом неправильні до роботи поправок.** TC-002: після +10 у D−2, +7 у D та додавання +5 у D−1, негайний GET показує для операції D залишок 17 замість 22. TC-008: після видачі −4 у D−1 пізніший рядок має 17 замість 13, а сама видача — 13 замість 6. HTTP 200, фізичний запас правильний; порушена узгодженість історії. Assert очікуваного контракту збережено. [Докази 002](dev/TC-FP-HIST-API-002.md), [008](dev/TC-FP-HIST-API-008.md).
2. **Паралельні сумісні отримання мають неправильні проміжні залишки при негайному читанні.** TC-004: клієнтські інтервали перекриваються приблизно 0,378 с. Для дат D−2/D−1/D після +3/+10/+5 очікуються 3/13/18, фактично 18/10/15; підсумковий запас 18 збережений. Це не доказ lost update; дефект стосується історії. Конфліктна паралельна видача TC-005 — PASS. [Інтервали та відповіді](dev/TC-FP-HIST-API-004.md).
3. **Чинний UI не відповідає попередньому контракту колонок і сортування.** TC-UI-002 очікує плоскі колонки операцій та сортування за операцією; фактично є денні підсумки з розгортанням, як у поточному запиті користувача. Цю розбіжність не оголошуємо дефектом виправлення CPMA-5855: плоский/денний формат потребує узгодження старого AC-02. Попередній зміст AC-02 не переписано під реалізацію. В TC-UI-003 відсутні кнопки сортування за датою та ресурсом, які вимагає чинний AC-03. [Скріншоти 002](dev/TC-FP-HIST-UI-002.md), [003](dev/TC-FP-HIST-UI-003.md).

Для перевірки причини без повторних мутацій виконано read-only SQL і пізніший GET для власних point/resource IDs. [Початкове читання БД](dev-readonly-diagnosis.md) підтвердило успішно встановлені V256/V257 на dev 11.12.2026 та вікна поправок: +15 діє з D−2, +20/−7 — з D−1, −3 — з D. [Пізній API readback](dev-delayed-readback.md) показав для початкового документа TC-002 `operationId=32911` balanceAfter=22; початковий FAIL відображає видиму затримку до обробки поправок. До моменту цього readback API cleanup уже обнулив запаси, тому додані ним видаткові рухи й balanceEnd=0 у поточному дні є наслідком cleanup, а не повторним проявом дефекту. Не можна використовувати цей пізній GET як незалежний ретест початкового сценарію або як PASS у TCM.

Поточна перевірка довела денну арифметику, перенесення залишку та UI на нових ізольованих dev даних. Вона не перевіряла точку «Кіото», історичні production записи, діапазон міграції на production, реальне виконання нічного cron, DST, списання екіпажу зі спільного залишку та повний зовнішній імпорт Файти. Стверджувати, що весь історичний production дефект усунуто, підстав немає.

## Перевірена синхронізація TCM

Контракт REQ-FLY-POINT-HISTORY містить 7 AC; додано AC-07 та два автоматизовані кейси, збережено попередні ID і зв'язки. Перевірені 16 пов'язаних кейсів у кожному TCM. Старі прогони збережені. Токени прочитані лише в пам'ять, не включені в артефакти.

- Production: [вимога й кейси, feature 214](http://tcm.local/projects/1?feature=214); TC-FP-HIST-API-011 dbId=2782, TC-FP-HIST-UI-004 dbId=2783; [контракт readback](production-contract-readback.md). [Прогін 594](http://tcm.local/test-runs/594) — 14 результатів історії, 9 PASS/5 FAIL; [readback статусів](production-dev-REQ-FLY-POINT-HISTORY.md). [Прогін 595](http://tcm.local/test-runs/595) — 2 PASS кейсів картки в REQ-CREW-STOCK; [readback](production-dev-REQ-CREW-STOCK.md).
- Stage: [вимога й кейси, feature 139](http://localhost:18100/projects/1?feature=139); TC-FP-HIST-API-011 dbId=1722, TC-FP-HIST-UI-004 dbId=1723; [контракт readback](stage-contract-readback.md). [Прогін 273](http://localhost:18100/test-runs/273) — усі 16 результатів, 11 PASS/5 FAIL; [readback статусів](stage-dev-REQ-FLY-POINT-HISTORY.md).

У кожному прогоні ERP environment=`dev`; результат кожного кейса звірено з XML і повторно прочитаним executionStatus. Configuration failure cleanup зафіксовано в цьому звіті окремо від статусів тестових методів; він не прихований PASS основних сценаріїв.

## Змінені тестові активи

- [API тест](../../../../src/test/java/com/erp/tests/functional/storage/FlyPointOperationHistoryApiTest.java), метод `dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements` і поля денного Group.
- [UI тест](../../../../src/test/java/com/erp/tests/ui/FlyPointsUiTest.java), метод `dailySummaryMatchesExpandedMovementsAndCurrentStock`.
- [Fixture читання денних залишків](../../../../src/main/java/com/erp/fixtures/FlyPointDailyBalanceFixture.java), без мутацій SUT.
- [Підтримуваний suite](../../../../src/test/resources/suites/fly-point-operation-history.xml), [контракт](../../../REQ-FLY-POINT-HISTORY.md).
- Скрипти синхронізації/збирання доказів доповнені новими кейсами та attachments денних залишків; read-only probe й recovery utility використовують лише явні test-owned ID.

## Підсумковий статус

Подальше уточнення користувача 15.12.2026: погоджено очікування поправок до 120 секунд. Цей звіт описує первинне виконання до погодження; його статуси не переписуються. Зміна контракту та окремий повторний прогін — [новий звіт](../fly-point-history-wait-120s-r1/report.md).

Роботу агента в доступному dev scope завершено: тести реалізовані, підтримуваний suite і framework виконані, докази збережені, cleanup та синхронізація обох TCM підтверджені. Стан продукту: **основний сценарій CPMA-5855 PASS у двох нових тестах; суміжна регресія має 5 FAIL**. Повне приймання всієї історії операцій не підтверджене через розбіжності AC-02/03/04/05 і зазначені невиконані перевірки нічного cron / історичних production даних. Погодження нового формату колонок не підмінялося автоматичним переписуванням попередніх вимог.
