# Масове редагування обладнання — 15.12.2026

ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server.
Контракт: опис користувача, [REQ-EQU-BULK-EDIT](../../../REQ-EQU-BULK-EDIT.md).
Історичні прогони збережено. Продуктовий код не змінюється.

## Покриття AC → TC → метод → результат

| AC / критерій користувача | TC → метод | Фактичний результат |
| --- | --- | --- |
| AC-01: кнопка, одиниці, права | UI-001 → groupedCountCollapsedListScrollAndReopen; UI-005 → readerCannotSeeBulkEditAction; API-003 → scopedPermissionsRejectEntireMixedSelection | PASS |
| AC-02 / критерій 1: 3 позиції, розгортання, scroll, reopen, ellipsis | UI-001; UI-002 → commonProviderPrefillAndDirtyState | PASS |
| AC-03 / критерій 2: однакові й різні джерела, бейджі, dirty state | UI-002; UI-003 → mixedProvidersSaveAndPreserveFiltersAndSort | PASS |
| AC-04 / критерій 3: точна зміна provider, контроль, reload, DESC, toast, очищення вибору | API-001 → changesOnlyProviderForEverySelectedUnit; UI-003 | PASS |
| AC-05 / критерій 4: атомарні відмови та UI error/retry | API-002 → invalidRequestChangesNoUnits; API-003; UI-004 → rejectedSaveKeepsDialogSelectionAndSupportsRetry | PASS у виконаних варіантах; межі нижче |
| AC-06: конкурентне редагування | API-004 → concurrentBatchesPreserveAtomicProvider | PASS |

Повні TC ID мають префікс TC-EQU-BULK-. API: EquipmentBulkEditApiTest;
UI: EquipmentBulkEditUiTest. Наявні класи зареєстровані у feature,
equipment, ui та regression suites. Суміжна регресія: equipment-quantity.
Framework suite перевіряє інфраструктуру та RegressionSuiteCompletenessTest.

Ризик перегонів: одночасна зміна одного набору може порушити атомарність.
Виконано barrier, однакові й конфліктні джерела, HTTP intervals,
повторні GET усієї партії та контролю. HTTP overlap не доводить overlap БД.
UI HTTP 500 injection доводить обробку помилки; серверні відмови API
окремо перевіряють відсутність часткових змін.

Початковий план усіх наведених сценаріїв записано до запуску.
Фактичні статуси: [TestNG / Allure summary](execution-summary.md).
Докази для кожного UI-кроку, PUT, concurrency та cleanup:
[індекс 50 артефактів](evidence/index.md).

## Первинний прогін фічі та framework

Feature suite: **9 PASS / 0 FAIL / 0 SKIP**, 4 API та 5 UI.
Allure: 9 passed. **48/48 configuration entries PASS**; configuration
failures відсутні. Maven exit 0. Тривалість із компіляцією 6 хв 49 с,
завершення 15.12.2026 09:50:49 Europe/Kyiv.

Cleanup: **9/9 PASS**, усі дев'ять Equipment quantity cleanup містять
errors=0. Повторні GET підтверджують видалення власних одиниць,
архівацію моделей і локацій, видалення категорій та деактивацію акторів.
Контрольні одиниці входять до перевірок незмінності перед cleanup.

Framework: **191 PASS / 0 FAIL / 0 SKIP**, 15 configuration entries PASS;
RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite
PASS. [Framework summary](framework-summary.md).

Команди: mvn -o test -Denv=dev -Dsuite=equipment-bulk-edit та
-Dsuite=framework; для dev use.database=false, ssh.enabled=false,
suite.artifact.sweep=false, tcm.enabled=false, google.sheets.enabled=false.
Кожний прогін має власні reports/Allure directories. Нативні матеріали:
target/equipment-bulk-edit-20261215-01 та окремий каталог -framework.

## Розширення довідника і суміжна регресія

Після першого успішного прогону візуальна звірка показала п'ять
бейджів. Forgejo enum EquipmentProvider і UI EQUIPMENT_PROVIDER_LABELS
підтверджують GOVERNMENT, MARIKEIT, BGV, ARSENAL, VOLUNTEER.
Наявний тестовий enum містив лише GOVERNMENT/FUND/VOLUNTEER,
тому колишні сценарії не перевіряли повноту актуального довідника.

API-001 розширено послідовним записом MARIKEIT/BGV/ARSENAL з повторним
GET усієї партії та незмінних контролів. UI-002 тепер перевіряє всі
п'ять бейджів, підписи, відсутність зайвих лічильників та
взаємовиключний вибір із ✓ й dirty state. Стабільні TC ID збережені;
запущено окремий run 02. Перший прогін не доводить ці додані перевірки.

Суміжний підтримуваний equipment-quantity suite: **9 PASS / 0 FAIL / 0 SKIP**,
7 TC ID (негативний API-кейс виконується з трьома параметрами).
Перевірено створення кількох одиниць, граничні/невалідні кількості,
ізоляцію отримань, конкурентну генерацію номерів та форму введення.
**33/33 configuration entries PASS**, Allure 9 passed,
**2/2 cleanup PASS**, обидва readback мають errors=0.
Maven exit 0; 1 хв 42 с; завершено 09:52:56 Europe/Kyiv.
[Summary](adjacent/execution-summary.md), [докази](adjacent/evidence/index.md),
[TCM payload](adjacent/results-payload.md). Нативні матеріали:
target/equipment-bulk-edit-20261215-01-adjacent.

## Остаточний розширений прогін 02

**9 PASS / 0 FAIL / 0 SKIP**, 4 API та 5 UI, включно з новими перевірками
повного довідника та scoped успіху. **48/48 configuration entries PASS**,
Allure 9 passed, **9/9 cleanup PASS** (усі errors=0), Maven exit 0.
Тривалість 5 хв 52 с; завершено 15.12.2026 09:59:41 Europe/Kyiv.

Усі рядки таблиці AC вище повторно PASS у run 02; AC-03 та AC-04
додатково перевірено для повного актуального довідника п'яти джерел.
Методи та стабільні TC ID збережені. [Фактичні результати](run-02/execution-summary.md),
[54 докази](run-02/evidence/index.md), [точний payload результатів](run-02/results-payload.md).
Повні нативні матеріали: target/equipment-bulk-edit-20261215-02.
Компіляція повторно використала classes каталогу run 01, а TestNG reports,
Allure та Maven log run 02 збережено окремо. Історичні результати не перезаписано.

Після останніх Java-змін завершальний framework suite:
**191 PASS / 0 FAIL / 0 SKIP**, Allure 191 passed,
15/15 configuration entries PASS. RegressionSuiteCompletenessTest
повторно PASS. Maven exit 0; 1 хв 04 с; завершено 10:01:12 Europe/Kyiv.
[Остаточний framework summary](run-02/framework-summary.md).

## Межі висновку

Нових продуктових дефектів у 9 виконаних сценаріях не виявлено.
Критерій 4 перевірено для невалідного джерела, порожнього вибору,
невідомого ID, змішаних scoped прав та читача. UI HTTP 500 змодельовано
в браузері; справжній серверний 500 після часткового запису всередині
транзакції не інжектувався. Це не доказ rollback за кожного можливого
внутрішнього збою. Повна матриця ролей/фільтрів/сортувань, сервісні
запити та комплекти не входять до цього опису фічі й не перевірялися.

## Ревізії джерел

Fetch Forgejo успішний для обох репозиторіїв. Робочі дерева містять
локальні зміни, тому checkout/merge не виконано. Читаються отримані refs
через git show / git grep. Локальні develop не мають власних комітів
поза Forgejo (left count 0); відстають на 456 / 564 коміти.

| Репозиторій | Forgejo URL | Робоча гілка, HEAD | Отримана й прочитана forgejo/develop |
| --- | --- | --- | --- |
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka, 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 5606ab57170b2f1f6801de487ccf340aeaccf20e |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka, 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 68eaf08ecae8827ea2b027bc9c1aca872c16f390 |

Контракт клієнта: PUT /api/v1/equipment/provider, JSON {ids,provider}.
Backend validateProviderUpdate перевіряє весь вибір до transactional
EquipmentFacade.updateProvider. Реальну поведінку dev визначає прогін.

## TCM: підготовка та обмеження запису

Прямі GET підтвердили доступність обох погоджених endpoint і наявність
REQ-EQU-BULK-EDIT: [production feature 221](http://tcm.local/features/221),
[stage feature 153](http://localhost:18100/features/153), по 6 AC і 9 кейсів.
Попередній стан збережено: [production](production-before.md),
[stage](stage-before.md). MCP налаштовані на інші адреси (tcm.lab / :8100),
тому вони не використовувалися для змін на погоджених endpoint.

Автоматична перевірка дозволів двічі відхилила команду синхронізації:
запис вимог і кейсів може передати чутливі проєктні дані, а на думку
reviewer точний payload і destinations не мають явного погодження.
Повторний запит після read-only перевірки й посилання на явну інструкцію
наданої користувачем навички також відхилено. Обхід не виконується.
До окремого підтвердження зовнішніх змін TCM не зроблено; автоматичну
публікацію listener вимкнено. Користувач явно відповів
«Так, синхронізувати обидва TCM» на запит щодо цих payload, адрес,
вимоги, кейсів і трьох фактичних прогонів. Після цього перевірка
дозволів пропустила виконання погодженої команди.
[Погоджений обсяг синхронізації](pending-tcm-sync.md).

## Підтверджена синхронізація TCM

Production і stage завершено. Збережено існуючі REQ/AC/TC ID,
історичні прогони та зв'язки автоматизації. Вимога, 6 AC і 9 кейсів
оновлені без створення нових записів. Всі дев'ять кейсів мають
automation=true; title, expectedResult, steps та automation IDs
перевірені повторним GET. Точні тексти усіх шести AC та всієї
документації додатково звірено з локальним контрактом.

| Об'єкт | Production TCM | Stage TCM |
| --- | --- | --- |
| Вимога / 6 AC / кейси | [REQ-EQU-BULK-EDIT, 221](http://tcm.local/features/221) | [REQ-EQU-BULK-EDIT, 153](http://localhost:18100/features/153) |
| Перший прогін: 9 PASS | [591](http://tcm.local/test-runs/591) | [270](http://localhost:18100/test-runs/270) |
| Розширений прогін 02: 9 PASS | [592](http://tcm.local/test-runs/592) | [271](http://localhost:18100/test-runs/271) |
| Суміжний: 9 виконань / 7 TC PASS | [593](http://tcm.local/test-runs/593) | [272](http://localhost:18100/test-runs/272) |

| TC | Production | Stage |
| --- | --- | --- |
| TC-EQU-BULK-API-001 | [2755](http://tcm.local/test-cases/2755) | [1706](http://localhost:18100/test-cases/1706) |
| TC-EQU-BULK-API-002 | [2756](http://tcm.local/test-cases/2756) | [1707](http://localhost:18100/test-cases/1707) |
| TC-EQU-BULK-API-003 | [2757](http://tcm.local/test-cases/2757) | [1708](http://localhost:18100/test-cases/1708) |
| TC-EQU-BULK-API-004 | [2758](http://tcm.local/test-cases/2758) | [1709](http://localhost:18100/test-cases/1709) |
| TC-EQU-BULK-UI-001 | [2759](http://tcm.local/test-cases/2759) | [1710](http://localhost:18100/test-cases/1710) |
| TC-EQU-BULK-UI-002 | [2760](http://tcm.local/test-cases/2760) | [1711](http://localhost:18100/test-cases/1711) |
| TC-EQU-BULK-UI-003 | [2761](http://tcm.local/test-cases/2761) | [1712](http://localhost:18100/test-cases/1712) |
| TC-EQU-BULK-UI-004 | [2762](http://tcm.local/test-cases/2762) | [1713](http://localhost:18100/test-cases/1713) |
| TC-EQU-BULK-UI-005 | [2763](http://tcm.local/test-cases/2763) | [1714](http://localhost:18100/test-cases/1714) |

Докази визначень: [production](production-definitions.md),
[stage](stage-definitions.md). Остаточна звірка контракту:
[production](production-final-requirement-readback.md),
[stage](stage-final-requirement-readback.md).

Докази імпорту та GET: перший прогін
[production](production-equipment-bulk-edit-20261215-01-results.md) /
[stage](stage-equipment-bulk-edit-20261215-01-results.md); розширений
[production](run-02/production-equipment-bulk-edit-20261215-02-results.md) /
[stage](run-02/stage-equipment-bulk-edit-20261215-02-results.md); суміжний
[production](adjacent/production-equipment-bulk-edit-20261215-01-adjacent-results.md) /
[stage](adjacent/stage-equipment-bulk-edit-20261215-01-adjacent-results.md).

У всіх шести записах environment=dev; actual IDs/status/count звірені
з payload і локальними TestNG результатами. unmatched=0, outOfScope=0.

Початковий імпорт суміжного прогону правильно зберіг 7 унікальних TC,
але локальна перевірка очікувала 9 параметризованих виконань і дала
AssertionError. Це помилка звітування, не дефект ERP. Collector виправлено:
один TCM result на TC, найгірший статус усіх параметрів, сумарний час;
9 окремих виконань і значення параметрів залишені у TestNG/summary.
Повторний імпорт із тим самим remoteRunId оновив по 7 результатів у
593/272 (created=0), потім GET підтвердив 7 PASS. Початкові діагностичні
sync-error артефакти збережені як історія; блокування усунено.
Контрольний локальний сценарій довів, що пізніший PASS не приховує
попередній FAIL або SKIP і що тривалість/помилка не втрачаються.
Цей синтетичний сценарій у TCM не публікувався.

## Підсумковий статус

**Робота агента завершена:** тести розширені, feature та потрібна
суміжна регресія виконані, framework і completeness PASS, докази
збережені, cleanup підтверджено, обидва TCM синхронізовані та перевірені.

**Стан продукту:** усі виконані сценарії PASS, нових дефектів не виявлено.
Усі 4 критерії приймання мають фактичне покриття наведених сценаріїв;
межі перевірки внутрішнього серверного 500 й повної матриці наведено вище.

Тести: [API](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentBulkEditApiTest.java),
[UI](../../../../src/test/java/com/erp/tests/ui/EquipmentBulkEditUiTest.java).
Продуктові робочі дерева не змінено.
