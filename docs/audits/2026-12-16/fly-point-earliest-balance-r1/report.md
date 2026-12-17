# Найраніша операція заднім числом: ретест dev

Дата: 16.12.2026, Europe/Kyiv. Цільовий дефект на dev не відтворився: усі п’ять критеріїв користувача підтверджені API та UI. У суміжній регресії виявлено відсутність UI-сортування. Роботу агента завершено: тести, докази, cleanup, вимоги/кейси та результати в обох TCM перевірені. Стан продукту: цільове виправлення пройшло; ширша UI-регресія має дефекти сортування. Джерело контракту — опис користувача та критерії приймання; історичний FAIL не підміняє нового результату.

ERP: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. HTTP доступність перевірена до запуску. Production ERP не тестується. TCM production `http://tcm.local`, stage `http://localhost:18100`, project 1; читання наявних записів виконано через AI API з відповідними токенами в пам’яті.

## План і фактичне покриття

До запуску всі рядки були позначені «Заплановано»; нижче внесено фактичний результат.

| Критерій користувача | REQ/AC | TC → метод | Фактичний результат і доказ |
|---|---|---|---|
| Конкурентні +10 D−1, +3 D−2 та +5 D дають 3/13/18 до 300 с | AC-05, AC-08 | API-004 → `simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock` | PASS: [r1, 53,538 с](dev-r1/TC-FP-HIST-API-004.md), [r2, 4,977 с](dev-r2/TC-FP-HIST-API-004.md) |
| Деталі відповідають денному кінцю | AC-07, AC-08 | API-004/012/013/014, UI-005 → `earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters` | PASS: [UI, усі дні 3/13/18 та скриншоти](dev-r1/TC-FP-HIST-UI-005.md), [денна формула 15+20−7=28](dev-r1/TC-FP-HIST-UI-004.md) |
| Період і контрагент не спотворюють баланс | AC-03, AC-08 | API-012/013/014, UI-005 | PASS: [прихований попередній і наступний рух](dev-r1/TC-FP-HIST-API-013.md), [реальні UI-відбори](dev-r1/TC-FP-HIST-UI-005.md) |
| Немає знімка, кілька рухів дня | AC-08 | API-013 → `multipleEarliestDayMovementsKeepFullBalancesUnderCounterpartyAndPeriodFilters` | PASS: [3/5/15/20 за 18,985 с, snapshots=0, pending=0](dev-r1/TC-FP-HIST-API-013.md) |
| Є початковий знімок, кілька рухів дня | AC-08 | API-014 → `openingSnapshotKeepsMultipleBackdatedMovementsAndFilteredBalancesConsistent` | PASS: [3/5/15/20 за 49,343 с, readback opening=0, cleanup snapshots=0](dev-r1/TC-FP-HIST-API-014.md) |
| Аналогічний послідовний сценарій | AC-04, AC-08 | API-012 → `sequentialEarliestBackdatedReceiptMatchesDailyEndWithoutSnapshot` | PASS: [3/13/18 за 52,446 с, pending=0](dev-r1/TC-FP-HIST-API-012.md) |

Повні TC ID мають префікс `TC-FP-HIST-`. API методи — у `FlyPointOperationHistoryApiTest`, UI — у `FlyPointsUiTest`.

Два контрагенти одного дня перевіряють прихований попередній і прихований наступний рух: +3 та +2 мають залишки 3 і 5, навіть коли інший рух невидимий. Денний кінець повного дня 5; після +10 D−1 та +5 D — 15 і 20. API порівнює фільтровані операції з повною історією й незалежно перевіряє числові очікування.

Початковий знімок API-014 — контрольований JDBC seam виключно власної пари точка/ресурс, нуль до першого руху перевіряється `stock_balance_at`. Це не перевірка нічного snapshot cron. Решта рухів створюється API; глобальні snapshot/correction jobs не запускаються. Власний знімок видаляється в `close` з повторним читанням. Відсутність знімків у негативній гілці підтверджується SQL, а не припущенням за API.

Ризик перегонів: зміна спільного запасу. API-004 використовує barrier, прогріту сесію, перевірку клієнтського перекриття та точні запаси; API-005 перевіряє дві конфліктні видачі. Клієнтське перекриття не доводить перекриття транзакцій БД.

## Джерела реалізації

| Репозиторій | Forgejo URL | Checkout / HEAD | Отриманий ref і фактично прочитаний SHA | Оновлення |
|---|---|---|---|---|
| backend | `https://forgejo.faita.army/CandyShop/candyshop-backend.git` | `codex/planerka`, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `forgejo/develop`, `7a98f91b978b2aad1a2c805f1549447981a25f97` | Fetch успішний; дерево зі сторонніми змінами, checkout не змінювали; develop 0 локальних / 465 віддалених комітів |
| frontend | `https://forgejo.faita.army/CandyShop/candyshop-frontend.git` | `codex/planerka`, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `forgejo/develop`, `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681` | Fetch успішний; дерево зі сторонніми змінами, checkout не змінювали; develop 0 локальних / 571 віддалених комітів |

Початкові sandbox fetch були відхилені filesystem permissions; повторні дозволені fetch успішні. Читання — через `git show/grep` віддалених refs. Backend `FlyPointDashboardRepository.pageOperationHistory` вже має гілку `balance_end − SUM(наступні рухи)` з повної `resource_operation_history`; frontend `OperationHistoryTab` рендерить денні групи та операції й передає період/контрагента в API. Ревізія локального коду не доводить розгортання; SHA deployed artifact не встановлено.

## Запуски

Підтримуваний suite `fly-point-operation-history`, Java 21. Дані динамічні та ізольовані; fixture cleanup із повторними GET. Suite artifact sweep вимкнений, щоб не торкатися сторонніх даних. Автоматичну публікацію listener вимкнено; фактичні результати буде синхронізовано окремо після перевірки TestNG та cleanup.

Компіляція: PASS (`mvn test-compile -DskipTests`), попередні загальні warnings без помилок.

| Виконання | PASS | FAIL | SKIP | Configuration failures/skips | Доказ |
|---|---|---|---|---|---|
| Повний підтримуваний `fly-point-operation-history`, r1 | 18 | 2 | 0 | 0 | [Результати](dev-r1-results.md), [TestNG XML](dev-r1-testng.xml) |
| Уточнені API-004 та UI-002, r2 | 1 | 1 | 0 | 0 | [Результати](dev-r2-results.md), [TestNG XML](dev-r2-testng.xml) |
| Framework після першої реалізації | 193 | 0 | 0 | 0 | [Результати](framework-results.md) |
| Framework після остаточного уточнення тестів | 193 | 0 | 0 | 0 | [Результати](framework-r2-results.md), [TestNG XML](framework-r2-testng.xml) |

Обидва framework прогони містять PASS `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`. Нові методи в уже зареєстрованих класах; UI-005 додано до підтримуваного domain suite. Повну ERP-регресію не запускали: перевірено весь domain suite (14 API + 6 UI) та локальний framework.

У r2 payload двох конкурентних receive готується до barrier зі спільного початкового стану, інтервали охоплюють саме API-виконання; збережено перевірку перекриття. У UI-002 усунуто застаріле очікування плоских заголовків, яке суперечило денному формату CPMA-5855/AC-07: тепер перевіряються денні колонки та розгорнуте +9 із залишком 9. Вимогу AC-03 до сортування не змінювали; тест лишився FAIL саме на ній. Цільові числові assert не послаблено.

### Фактична хронологія цільового конкурентного сценарію r1

Власні pointId=17066, resourceId=18303, знімків до внесення найранішої операції — 0. Проведення +3 і +5 мають клієнтське перекриття приблизно 0,356 с. Після polling pending corrections=0.

| День | Надходження | balanceAfter | balanceEnd |
|---|---|---|---|
| 14.12.2026 (D−2) | +3 | **3** | **3** |
| 15.12.2026 (D−1) | +10 | **13** | **13** |
| 16.12.2026 (D) | +5 | **18** | **18** |

Час у таблиці покриття — тривалість polling із Allure, не production SLA. UI-005 досяг точних значень за 42,081 с і також зафіксував pending=0. Фізичні запаси та незмінність контрольної точки перевірені окремими assert після polling.

## Суміжний дефект: недоступне сортування історії в UI

Назва: «Історія операцій точки: немає сортування за датою, ресурсом та операцією».

Кроки:

1. Створити власну точку та провести надходження; відкрити її картку → «Історія операцій».
2. Спробувати сортування за операцією; для сценарію з кількома ресурсами/датами також за датою та ресурсом.

Очікувано: за погодженим AC-03 користувач може змінити сортування; UI надсилає відповідний `sort` і застосовує порядок.

Фактично: кнопок сортування немає. [UI-002 r2](dev-r2/TC-FP-HIST-UI-002.md) підтверджує правильні денні колонки та деталі, але FAIL лише `expected count=1, actual=0` для «Операція». [UI-003 r1](dev-r1/TC-FP-HIST-UI-003.md) досяг перевірок сортування після виконання реальних відборів; FAIL для обох кнопок «Дата» й «Ресурс», count=0. API-відбори та API-сортування пройшли в API-003. Вплив: користувач UI не може змінити порядок за погодженими полями; це окремо від виправленого найранішого залишку. Зовнішній issue не створювали.

## Cleanup і межі

[Cleanup r1](cleanup-readback.md) — PASS; `cleanUpHistoryFixtures`, `cleanupFlyPointsScenario`, `globalTeardown` виконані. У r2 ті самі alwaysRun cleanup hooks також PASS, без configuration failures. Власні локації й ресурси перевірені повторними GET `active=false`, власний початковий знімок видалений із readback. Проведені документи залишаються audit history архівованих тестових точок; сторонні дані не видалялись.

Усі п’ять критеріїв поточного запиту покриті; неперевірених частин саме цих критеріїв немає. Вся ширша функціональність історії не оголошується PASS через UI-сортування AC-03. Не перевіряли нічне створення знімків, ненульовий legacy opening з неповною історією, історичний production, повний імпорт Файти та фактичне перекриття транзакцій БД. Сценарій з початковим знімком використовує достовірний нульовий opening для повністю відомої ізольованої історії.

## TCM

Контракт REQ-FLY-POINT-HISTORY доповнено AC-08, стабільні старі REQ/AC/TC збережені. Додано API-012/013/014 та UI-005, актуалізовано API-004 і UI-002.

- [Production: вимога й кейси](http://tcm.local/projects/1?feature=214), [readback](production-contract-readback.md).
- [Stage: вимога й кейси](http://localhost:18100/projects/1?feature=139), [readback](stage-contract-readback.md).
- UI-002 уточнено під денний формат зі збереженням вимоги сортування: [production readback після послідовного повтору](ui-contract-r2-final/production-contract-readback.md), [stage readback](ui-contract-r2/stage-contract-readback.md). Початкове production readback виявило старий заголовок; його не вважали успішним, запис повторили після завершення імпорту r1, всі очікувані поля підтверджені.

| TCM | Виконання | Результат | Прогін і readback |
|---|---|---|---|
| Production | r1, історія точки | 16 PASS / 2 FAIL / 0 SKIP | [650](http://tcm.local/test-runs/650), [readback](production-r1-REQ-FLY-POINT-HISTORY.md) |
| Production | r1, картка й перехід до залишків, пов’язана REQ-CREW-STOCK | 2 PASS / 0 FAIL / 0 SKIP | [651](http://tcm.local/test-runs/651), [readback](production-r1-REQ-CREW-STOCK.md) |
| Production | r2, API-004 та UI-002 | 1 PASS / 1 FAIL / 0 SKIP | [652](http://tcm.local/test-runs/652), [readback](production-r2-REQ-FLY-POINT-HISTORY.md) |
| Stage | r1, увесь domain suite | 18 PASS / 2 FAIL / 0 SKIP | [328](http://localhost:18100/test-runs/328), [readback](stage-r1-REQ-FLY-POINT-HISTORY.md) |
| Stage | r2, API-004 та UI-002 | 1 PASS / 1 FAIL / 0 SKIP | [329](http://localhost:18100/test-runs/329), [readback](stage-r2-REQ-FLY-POINT-HISTORY.md) |

Для кожного рядка повторно прочитано run items та executionStatus усіх пов’язаних кейсів; вони збігаються з фактичним XML, ERP environment=dev. Синхронізація завершена. Історичні production 602 / stage 280 та попередні докази збережені.

## Тестові активи

- [API-тести](../../../../src/test/java/com/erp/tests/functional/storage/FlyPointOperationHistoryApiTest.java): додано API-012/013/014, розширено API-004.
- [UI-тести](../../../../src/test/java/com/erp/tests/ui/FlyPointsUiTest.java): додано UI-005, актуалізовано денні колонки UI-002 зі збереженням FAIL на сортуванні.
- [Ізольований snapshot fixture](../../../../src/main/java/com/erp/fixtures/FlyPointHistorySnapshotFixture.java), [підтримуваний suite](../../../../src/test/resources/suites/fly-point-operation-history.xml).
- [Погоджений контракт](../../../REQ-FLY-POINT-HISTORY.md), [TCM sync](../../../../scripts/sync_tcm_fly_point_history.py), [збереження доказів](../../../../scripts/report_fly_point_history.py).

Продуктові файли не редагувалися. Тести не вимикалися й не переводилися в manual для отримання PASS.
