# Служба лише з позначеним віддаленим майном

Дата Europe/Kyiv: 18.12.2026. ERP dev: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Погоджена зміна користувача: служба не має фізично власного майна. UI-015/UI-016 та REQ/AC/TC адаптовані без зміни стабільних ID; історичні прогони не переписуються. SUT не редагується.

## Контракт та фактичне покриття

| AC → TC → метод | Результат |
|---|---|
| REQ-EQU-SREQ / AC-10 → UI-015 → acceptClaimAndRemoteServiceCategoryHaveNoCategoryProfileBlocker | **PASS**: requested на L1, direct на L2; UI прийняття/Моє без профільного порівняння; stock A=[]; категорія створена через UI довідника; API actor A призначає її двом remote; GET categoryCount=2, фізичні поля/control/категорії B незмінні |
| AC-10 → UI-016 → remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate | **FAIL**: remote та otherRemote позначені A на різних L1/L2, stock A=[]; A update лише на службу, read без update L1/L2; UI category create та assets/count=2 успішні, count не відкриває список. remote selection/category/save/GET після save не досягнуті; жодного API assign |
| AC-10 → UI-016, контроль | PASS у виконаній частині: перед save GET remote/otherRemote/B/unmarked незмінні. Виключення B/unmarked зі списку та ізоляція після save не досягнуті через блокер |
| AC-10 → refresh/reopen/counters/помилки після remote UI save | За блокера попередніх кроків не зараховувати PASS; повнота цього покриття відсутня в поточному UI-016 |
| Framework | **193 PASS**, RegressionSuiteCompletenessTest PASS |

Динамічні A/B/parent/L1/L2/supplier, ADMIN arrange, scoped actor; фіксованих location ID й OWNER_1 немає. Cleanup існуючою fixture з повторними GET; sweep=false. Перегони категорії/позначки не перезапускаються в цьому звуженому ретесті; їхній попередньо зафіксований борг лишається відкритим. Навігаційна зміна не додає операцій із залишками/бронюванням/номерами.

UI-015 більше не створює майна на A й не містить bulk UI присвоєння власній одиниці. Його PASS означає UI marking/category creation та API remote categorization, а не remote UI save. UI-016 лишається виконуваним тестом з assert очікуваної UI-поведінки.

## Джерела SUT

Backend Forgejo https://forgejo.faita.army/CandyShop/candyshop-backend.git; frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git. Обидва fetch forgejo успішні. Робочі дерева змінені (102/78 записів status), тому checkout не оновлювали; читали git show forgejo/develop.

| SUT | Checkout / HEAD | Отримано й прочитано forgejo/develop | develop local-only / behind |
|---|---|---|---|
| Backend | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 5822b4c7f6594e23210e2164324aa00fb9118998 | 0 / 491 |
| Frontend | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | b90c0cc03f435b5cc2f157b9a776ca33ce32eb76 | 0 / 589 |

Frontend ServiceCategoriesPanel.tsx показує count у span без Link/onClick. Це доказ реалізації, а не заміна deployed UI-прогону. Endpoint dev перевірено в конфігурації та runtime. Production ERP не тестували.

## Історія

Попередні [UI-016 прогін з own+remote](../remote-category-ui-r2/report.md) і [UI-015 навігаційний ретест](../service-category-navigation-r1/report.md) збережені як історичні. Новий прогін: remote-only-service-20261218-r1 — **1 PASS / 1 FAIL / 0 SKIP**, configuration failures=0. [TestNG/Allure, snapshots, screenshots та cleanup](remote-only-service-20261218-r1-results.md), [TestNG XML](remote-only-service-20261218-r1/testng-results.xml), [підсумок](execution-summary.md).

## Підтверджений блокер у чинній моделі

Дані UI-016: A=20091, L1=20088, L2=20089; remote=4667 на L1, otherRemote=4668 на L2, обидві позначені A, serviceCategory=null. Stock A порожній (assert PASS). Маркер eqqty-3f6b61f4. Немає сценарного майна фізично на A.

Кроки: у просторі A створити категорію через UI довідника → перевірити дві remote в «Майні служби» → повернутись у довідник → натиснути «Не вказано: 2 одиниці».

Expected: відкривається список обох позначених A віддалених одиниць з можливістю UI-призначення категорії A без update L1/L2.

Actual: після кліку URL лишається https://dev.cukerochka.sbs/equipment-categories. Вибір remote та UI save недоступні, GET підтверджує незмінність. **UI-016 лишається відкритим FAIL**, підтвердженим уже без фізично власного майна. [Навігація і before/after GET](navigation-readback.md), [скриншот після кліку](screenshots/remote-only-service-20261218-r1/cf98481d-10c9-4ea6-8163-5e853b6096e3-attachment.png), [обидві remote в assets](screenshots/remote-only-service-20261218-r1/afda378a-0984-41e4-a487-9e079ed6ba7c-attachment.png).

## Cleanup та перевірка тестового коду

Cleanup обох методів та globalTeardown **PASS**, errors=0. Власні категорії A=20085/20091 видалені з повторним порожнім GET. Request 137 видалений; власне сценарне майно/receipts прибрано, актори деактивовані, моделі й 12 створених локацій/служб архівовані з GET readback. Маркери eqqty-4c0c0fbe/eqqty-3f6b61f4, retained retired history=[]. Сторонні дані не очищалися. Повний manifest — у results вище.

Framework **193 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, completeness PASS. [Framework summary](remote-only-service-framework-20261218-r1-summary.md), [XML](remote-only-service-framework-20261218-r1/testng-results.xml), [SHA256 тестового джерела](source-hash.md). git diff --check PASS; клас лишається в regression/domain/ui suites, нових runnable класів немає.

Статус роботи агента: **виконано погоджений ретест і адаптацію**. Продукт: remote UI assignment заблоковане; повне покриття AC-10 не заявляється. Наступні перевірки після виправлення маршруту: bulk select/category/save, GET/reopen, refresh/counters, помилки/пропуски, виключення B/unmarked та конкурентна зміна позначки/категорії.

Код: [EquipmentServiceRequestUiTest.java](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java), [синхронізація](../../../../scripts/verify_remote_only_service.py). Вимоги: [REQ](../../../REQ-EQU-SREQ.md), [IMP](../../../IMP-EQU-SREQ-REMOTE-CATEGORY.md).

## TCM

Оновлено документацію REQ та IMP, AC-10 зі збереженням інших його правил, UI-015/UI-016 (title, preconditions, steps, expected, description). Незмінні stable ID/automation IDs; інші AC не змінені. Readback: [production](production-definitions-verified.md), [stage](stage-definitions-verified.md).

| Запис | Production | Stage |
|---|---|---|
| REQ-EQU-SREQ / AC-10 | [230](http://tcm.local/features/230) | [160](http://localhost:18100/features/160) |
| UI-015 | [2959](http://tcm.local/test-cases/2959) | [1893](http://localhost:18100/test-cases/1893) |
| UI-016 | [2961](http://tcm.local/test-cases/2961) | [1895](http://localhost:18100/test-cases/1895) |
| Новий remote-only прогін | [815](http://tcm.local/test-runs/815) | [487](http://localhost:18100/test-runs/487) |

Синхронізація **завершена в обох TCM**: GET прогону підтвердив 1 PASS / 1 FAIL, останні UI-015=PASS/UI-016=FAIL повторно прочитані — [production](production-latest-results-verified.md), [stage](stage-latest-results-verified.md). Історичні прогони production 811/812 та stage 483/484 повторно прочитані до і після імпорту, об'єкти незмінні — [production](production-history-preserved.md), [stage](stage-history-preserved.md). Новий remoteRunId відокремлений від старих виконань; історичні результати не перетворювалися на PASS або SKIP.

API-012 і повна ERP-регресія цього разу не запускались: поточний scope — адаптація UI-015/UI-016, вимог та новий UI-ретест. Їхні попередні прогони не зараховані до результатів нової моделі.
