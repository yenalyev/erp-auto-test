# Видимість і кастомне введення транспортної заявки — dev, 19.12.2026

**Фіча не виконує погоджені AC. Роботу агента завершено з виявленими дефектами.** Кастомні, довідникові й змішані заявки зберігаються та відтворюються, кастомний текст не отримує прихованих ID. Водночас пошукові API розкривають приховані сутності/атрибути, дерево некоректно обробляє аліаси й FULL_ACCESS, а дата/час не залишаються обов’язковими.

Повний прогін `transport-custom-dev-r2`: **9 PASS / 13 FAIL / 0 SKIP**. Уточнений `r3`: **0 PASS / 4 FAIL / 0 SKIP**. Configuration failures=0 в обох. Останні фактичні результати 22 кейсів — 9 PASS / 13 FAIL; це зведення двох реальних виконань, не окремий синтетичний run. Framework після фінальних змін — **193 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS.

ERP runtime перевірено: `https://dev.cukerochka.sbs/server`; UI `/logistics/my-requests/create`. Production ERP не тестувався. Джерело очікувань — вісім AC користувача, REQ-LOG-TR AC-01/04/07/14/19/20/24 та чинні правила REQ-REGION. Продуктовий код не редагувався. Нових зовнішніх issues не створено.

## Покриття восьми AC

| AC користувача | Контракт → тести | Фактичний висновок / доказ |
|---|---|---|
| 1. Довідник або власний текст у трьох полях | AC-04 → API-009, UI-005/006; UI-001/002/003 | PASS способів заповнення: доступні location/resource options вибираються; усі кастомні й змішані комбінації зберігаються. Обмеження видимості оцінено окремо нижче |
| 2. Доступні локації й аліаси | AC-19 → API-001/002/012; UI-001/002/008 | FAIL. REGIONS UI-дерево приховує звичайну сторонню локацію (PASS), але flat search/keyset API розкриває її. FULL_ACCESS і REGIONS-аліаси обробляються неправильно; приватна назва anchor видима замість аліасу |
| 3. Ресурси та правильний контекст | AC-20 → API-003/004/005, UI-003/007 | FAIL. Прихований ресурс у stock/dictionary і пагінації; forged storageId розкриває stock=7 та weight=0,777. До from stock поточної home=9 не використано (stockAmount=null). Зміна from перевірена відносно незалежного scoped autocomplete |
| 4. Незалежний кастомний текст, без підтвердження прихованої сутності | AC-24 → API-009/011, UI-005/003/008 | Частина збереження PASS: точні приховані/відкликані назви приймаються як текст і не блокуються. Загалом FAIL: autocomplete за точною прихованою назвою ресурсу показує entity-option і підтверджує існування |
| 5. Без автоматичної прив’язки/підстановки та без нових рядків довідника | AC-24 → API-009, UI-005 | PASS перевіреної поведінки: fromStorageId/toStorageId/resourceId=null, addressId=null, збережені власні адреси й вага, немає resource-unit підказки/автовага порожня до ручного введення. Catalog і location ID snapshots незмінні. Витік атрибутів через suggestions — окремий FAIL AC-3/4 |
| 6. Submit, валідація, повторне відкриття | AC-01/04/07 → API-009/010, UI-005/006; TC-TR-UI-001 | FAIL загалом: submit/GET/edit reload PASS для dictionary/custom/mixed. Проте POST без loadingDate або loadingTime повертає 200, UI не підсвічує обов’язкову дату. Інші перевірені route/cargo/negative weight/missing length відхиляються |
| 7. Дерево, пошук, сторінки, API та revoke | AC-19/20/24 → API-002/003/006/011/012, UI-004/008 | FAIL. UI-дерево після revoke location приховує option й лишає власний текст (PASS). Flat API й ресурсний autocomplete після revoke продовжують розкривати сутність. Пагінація API перевірена size=1 через повну ізольовану вибірку |
| 8. FULL_ACCESS/ADMIN та відсутність ledger side effects | AC-14/19/20 → API-007/008/009, UI-005/006; TC-TR-API-009 | FAIL через FULL_ACCESS дерево лише з власною локацією. Незалежний звичайний FULL_ACCESS selector і ADMIN логістичні варіанти PASS. Stock/relocation/catalog snapshots незмінні; concurrent compatible creates — 2×200, унікальні номери, один запис адреси |

API/UI prefixes у таблиці — `TC-TR-VIS-`. До запуску покриття позначено у [плані](coverage-plan.md). Повний зв’язок AC → TC → метод → фактичний прогін наведено нижче. Дозволена/прихована доступність звірялась звичайними контекстними selectors, а не дефектною логістичною відповіддю.

## Виявлені дефекти

### 1. Flat API локацій обходить REGIONS і повертає приховану адресу

Передумови: власна REGIONS home, одна відкрита локація й контрольна прихована external з адресою. З тієї самої сесії звичайний scoped selector приховує external.

Кроки: GET logistics locations з q=маркером/точною прихованою назвою, потім keyset size=1; відкликати visible location і повторити її exact q.

Expected: тільки доступні варіанти; прихованої/відкликаної назви й атрибутів немає. Actual: у r2 повертаються hidden=20283 і external=20284; адреса `tr-vis-d9c972cd secret address` видима. Після revoke exact search знову повертає відкликаний ID. Дерево UI при цьому звичайну приховану локацію вже приховує. Вплив: name/address disclosure через API, inconsistent revoke. API-002/011/012 FAIL.

### 2. Cargo-options розкриває приховані й відкликані ресурси, їхню вагу та залишок

Кроки: як REGIONS actor, шукати q=прихованою назвою з from=home; перебрати сторінки size=1; повторити із storageId прихованої локації; відкликати revocable resource та повторити запит/UI reload.

Expected: прихований/відкликаний ресурс відсутній; прихована локація дає 400/403 або порожній дозволений результат. Actual: HTTP 200; hidden resourceId=19099, unitWeightKg=0.777, stockAmount=7 у сторонній локації; entity-option у UI присутня після точного пошуку та після revoke. Вплив: disclosure існування ресурсу й атрибутів. API-003/005/006, UI-003/004 FAIL. Кастомне поле саме по собі зберігається без binding — це не виправляє leak у suggestions.

### 3. До вибору «Звідки» вантаж не використовує поточну локацію

Кроки: відкрити форму в owned home з allowed stock=9, не вибирати from, відкрити cargo autocomplete.

Expected: ресурсні області й stock поточної home. Actual r3: allowed stockAmount=null і третій прихований ресурс у відповіді; контрольне scoped autocomplete home повертає лише два дозволені ID. API-004 і UI-007 FAIL. Після вибору visible departure її результат окремо порівняно зі scoped autocomplete саме цієї локації; права іншого контексту не підмінялися обмеженнями home.

### 4. FULL_ACCESS дерево звужено до власної локації

Кроки: динамічний owner FULL_ACCESS → звичайний location selector у власному context → logistics tree; окремо повторити ADMIN.

Expected: передбачена FULL_ACCESS широка видимість власних контрольних локацій. Actual r3: звичайний FULL_ACCESS selector містить усі контролі, logistics tree лише fullHome=20302, без home/visible/hidden/external. ADMIN tree/flat/cargo контроль проходить. API-008 FAIL з єдиною помилкою саме FULL_ACCESS tree.

### 5. Дерево показує приватну назву REGIONS-anchor замість дозволеного аліасу

Кроки: створити власний REGIONS region з alias, anchor і внутрішньою локацією; додати home як member; звірити звичайний /names; прочитати logistics tree та знайти alias через flat API.

Expected: alias регіону без приватних внутрішніх назв; FULL_ACCESS-region також враховує власний alias visible location. Actual r3: звичайний selector показує дозволений alias, logistics tree повертає реальну приватну назву anchor=20306; region alias й visible alias відсутні, пошук за alias порожній. Приватна назва inside=20307 у дереві не розкрилась; висновок стосується саме anchor. API-012 FAIL. Вплив: disclosure прихованого імені та відсутність належного довідникового вибору.

### 6. Не збережено обов’язковість дати/часу

Кроки: сформувати повну кастомну заявку й окремо вилучити loadingDate, loadingTime; надіслати. У UI порожньої форми натиснути submit.

Expected: 400 без нової заявки; mandatory поля UI позначено. Actual: обидва POST повернули 200; усі неочікувано створені request IDs tracked та скасовані cleanup. UI не позначає дату як invalid; перевірка UI часу після першої невдалої date assertion не виконана, час окремо доведений API. API-010 та TC-TR-UI-001 FAIL.

Основні докази: [r2 results/HTTP](transport-custom-dev-r2/results.md), [r2 UI screenshots](transport-custom-dev-r2/screenshots.md), [r3 results](transport-custom-dev-r3/results.md), [r3 UI screenshots](transport-custom-dev-r3/screenshots.md). Кожен result містить точний assertion і контрольні IDs. Висновки ґрунтуються на ERP dev; читання коду лише пояснює можливий шлях реалізації.

## Виконання й межі

R1 зупинився на помилці package ResourceDataFactory у новій fixture; її виправлено. ERP не виконувався, TCM-прогін для компіляції не створювався.

R2 — підтримуваний suite transport-request-visibility: 20 scoped кейсів + 2 вибрані чинні регресійні кейси. R3 — допустимий одноразовий `-Dtest` на API-004/008/012 і UI-007 після уточнення контролів: stock current home, повний незалежний FULL_ACCESS/ADMIN контроль, реальний REGIONS alias та per-departure resource oracle. У R2 UI-007 мав додаткове надмірне очікування про прихований ресурс після переходу до іншого FULL_ACCESS context; у R3 його замінено незалежним scoped oracle. Витік до вибору from підтверджено в обох. У R2 API-008 зупинявся на FULL_ACCESS; у R3 ADMIN перевірено незалежно. Assertions бізнес-очікувань не послаблено, тести не вимикались. Незмінних повторів заради PASS не виконувалось.

Пошук і pagination прав перевірено через API; actual selection/input/submit/reopen/reload — Playwright UI. Окремий UI scroll через 20+ cargo options не входив до набраного risk-based покриття: пагінація ізоляції доведена API size=1. Full ERP regression, експорт і загальна матриця логістичних ролей поза scope. Окрема роль створення перевірялась раніше; тут вона лише дозволяє POST і не додає location.read/resource.read/inventory.read (setup це перевіряє).

Concurrency: чинний TC-TR-API-009 використовує barrier, два справжні HTTP й перевіряє перетин інтервалів, 2×200, унікальні номери, повторні GET, один адресний запис та незмінні запаси/переміщення. Клієнтське перекриття не доводить перекриття транзакцій БД. Нової гонки у read-only фільтрації не виявляли.

## Автотести та перевірки коду

Розширено існуючі fixture/page/API/UI класи; нових runnable класів немає. Усі класи вже в regression.xml; підтримуваний feature suite доповнено лише двома регресійними методами. Оновлено Markdown контракт і TCM/collector scripts. Локальні сторонні зміни в repo збережено.

[Fixture](../../../../src/main/java/com/erp/fixtures/TransportRequestVisibilityFixture.java), [page](../../../../src/main/java/com/erp/pages/TransportRequestsPage.java), [API](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java), [suite](../../../../src/test/resources/suites/transport-request-visibility.xml), [REQ](../../../../docs/REQ-LOG-TR.md), [framework 193 PASS](framework-results.md). Python scripts скомпільовано; git diff --check для змінених активів пройшов.

| TC | REQ AC | Автотест | Останній статус | Реальний прогін / доказ |
|---|---|---|---|---|
| TC-TR-VIS-API-001 | AC-19 | [TransportRequestVisibilityApiTest#locationTreeHonorsRegions](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-002 | AC-19 | [TransportRequestVisibilityApiTest#locationSearchHonorsRegions](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-003 | AC-20 | [TransportRequestVisibilityApiTest#cargoSearchAndPaginationHonorResourceRegions](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-004 | AC-20 | [TransportRequestVisibilityApiTest#cargoWithoutDepartureHonorsActorScope](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r3](transport-custom-dev-r3/results.md) |
| TC-TR-VIS-API-005 | AC-20 | [TransportRequestVisibilityApiTest#hiddenLocationStockCannotBeReadThroughCargoOptions](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-006 | AC-20 | [TransportRequestVisibilityApiTest#revokedResourceDisappearsOnRepeatedSearch](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-007 | AC-19, AC-20 | [TransportRequestVisibilityApiTest#selectorReadsDoNotChangeRequestsOrInventory](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-008 | AC-19, AC-20 | [TransportRequestVisibilityApiTest#fullAccessAndAdminRetainEligibleOptions](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r3](transport-custom-dev-r3/results.md) |
| TC-TR-VIS-UI-001 | AC-19 | [TransportRequestVisibilityUiTest#fromPickerHidesOutsideRegionLocation](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-UI-002 | AC-19 | [TransportRequestVisibilityUiTest#toPickerHidesOutsideRegionLocation](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-UI-003 | AC-24, AC-20 | [TransportRequestVisibilityUiTest#cargoPickerHidesOutsideRegionResource](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-UI-004 | AC-20 | [TransportRequestVisibilityUiTest#cargoPickerRefreshesAfterResourceRevocation](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-009 | AC-24, AC-04, AC-14 | [TransportRequestVisibilityApiTest#customHiddenNamesAndMixedRequestsPersistWithoutBinding](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-010 | AC-01, AC-24 | [TransportRequestVisibilityApiTest#customPayloadRetainsValidation](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-011 | AC-19, AC-24 | [TransportRequestVisibilityApiTest#revokedLocationDisappearsButCustomTextStillSaves](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-API-012 | AC-19 | [TransportRequestVisibilityApiTest#locationPaginationAndAliasesHonorRegions](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java) | FAIL | [transport-custom-dev-r3](transport-custom-dev-r3/results.md) |
| TC-TR-VIS-UI-005 | AC-24, AC-04, AC-14 | [TransportRequestVisibilityUiTest#hiddenNamesCanBeTypedWithoutBindingAndReopened](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-UI-006 | AC-04, AC-07, AC-14 | [TransportRequestVisibilityUiTest#dictionaryAndMixedFieldsSubmitAndReopen](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-VIS-UI-007 | AC-20 | [TransportRequestVisibilityUiTest#cargoUsesWorkspaceThenSelectedDeparture](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | FAIL | [transport-custom-dev-r3](transport-custom-dev-r3/results.md) |
| TC-TR-VIS-UI-008 | AC-19, AC-24 | [TransportRequestVisibilityUiTest#locationRevocationKeepsCustomInputAvailable](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-API-009 | AC-14 | [TransportRequestApiTest#concurrentCreatesHaveUniqueNumbersAndNoStockEffects](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestApiTest.java) | PASS | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |
| TC-TR-UI-001 | AC-01 | [TransportRequestUiTest#missingFieldsAreHighlightedWithoutSubmitting](../../../../src/test/java/com/erp/tests/ui/TransportRequestUiTest.java) | FAIL | [transport-custom-dev-r2](transport-custom-dev-r2/results.md) |

[Машинна звірка останніх статусів](latest-case-results.md).

## Cleanup

AlwaysRun cleanup обох виконань підтверджено repeated GET; configuration failures=0. Чотири visibility fixtures: 26 власних локацій inactive, 12 ресурсів inactive, 9 областей GET=404, 8 користувачів disabled, 10 заявок у термінальних станах (CANCELLED). Початкові stock snapshots збіглися перед обнуленням. [Структурований readback](cleanup-summary.md).

Два суміжні fixture підтвердили ще 9 локацій inactive, 2 ресурси inactive та 2 CANCELLED заявки — [readbacks](adjacent-cleanup-readbacks.md). Усього сценарії відстежили 35 локацій, 14 ресурсів і 12 заявок; історичні production/logistics записи не видаляються. Сторонніх або невідомих ID cleanup не торкався. UI/API submission не змінив довідникових ID, stock або relocation IDs; лише дозволений arrange/cleanup створював та обнуляв власний початковий stock.

## Актуальність SUT

Обидва git fetch forgejo успішні; читались отримані refs через git show, checkout не змінено через dirty дерева. Backend URL https://forgejo.faita.army/CandyShop/candyshop-backend.git: codex/planerka HEAD=6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; fetched/read forgejo/develop=95fb2fcbca2021196264ed01b66856eb5e4164b7. Frontend URL https://forgejo.faita.army/CandyShop/candyshop-frontend.git: codex/planerka HEAD=06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; fetched/read=41d25c31f4c184c614a2d65963ed42423e9506d6. Local develop не має окремих комітів поза ref: 0/493 backend, 0/590 frontend. 102/78 dirty entries — checkout refresh неможливий без втручання в локальні зміни, тому його не виконано.

[URLs, SHA та прочитаний контракт](source-evidence.md). Deployed SHA dev через локальний код не підтверджувався. LogisticsLocationFacade.tree застосовує permission scope, flat find делегує глобальному service; cargo facade делегує service без actor context, UI передає route.from.storageId (null до вибору). Це пояснення з коду, а фактичні FAIL — із dev-прогонів.

## TCM

REQ-LOG-TR AC-04/19/20 уточнено, AC-24 додано без зміни решти бізнес-контракту. Збережено 12 наявних visibility TC ID, додано 8 API/UI кейсів, усі automation=true і мають runnable методи. AC-24 має прямі API/UI зв’язки, включно з FAIL для disclosure hidden resource. Непідтверджених PASS не публікувалось; історичні runs не перезаписані.

| TCM | REQ/AC і кейси | Повний R2 | Уточнений R3 |
|---|---|---|---|
| Production | [REQ-LOG-TR / AC](http://tcm.local/features/237) | [830](http://tcm.local/test-runs/830) | [831](http://tcm.local/test-runs/831) |
| Stage | [REQ-LOG-TR / AC](http://localhost:18100/features/167) | [502](http://localhost:18100/test-runs/502) | [503](http://localhost:18100/test-runs/503) |

[Production definition readback](production-cases-readback.md), [stage definition readback](stage-cases-readback.md); [production final 22 statuses](production-final-readback.md), [stage final 22 statuses](stage-final-readback.md). Первинна помилка TCM-helper порівнювала незмінні AC разом зі зміненим списком доданих кейсів; перевірку виправлено на стабільні id/text. Це була помилка перевірки синхронізації, а не зміна чужого бізнес-контракту; фінальні readbacks мають пріоритет.

Прямі посилання на оновлені кейси: production [custom API](http://tcm.local/test-cases/3120), [custom UI](http://tcm.local/test-cases/3124), [нерозкриття прихованої назви](http://tcm.local/test-cases/3024); stage [custom API](http://localhost:18100/test-cases/2065), [custom UI](http://localhost:18100/test-cases/2069), [нерозкриття прихованої назви](http://localhost:18100/test-cases/1958).
