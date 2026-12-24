# CPMA-1065 — ретест на dev, 19.12.2026 (Europe/Kyiv)

> Оновлення 19.12.2026: пізніший [ретест виробленої партії](../produced-batch-retest-r1/report.md) дав PASS у двох прогонах, включно з початковою послідовністю. Наведений нижче FAIL належить історичному r3. Причину зміни результату не встановлено.

**CPMA-1065 не відтворено у фінальному прогоні:** карта, інвентаризація та видача одного дня працюють через API й UI; контроль із картою −3 дні також PASS. Виявлено окрему суміжну проблему виробленої партії. Фінальний прогін: **4 PASS / 1 FAIL / 0 SKIP**, configuration failures=0. Framework: **193 PASS**, включно з `RegressionSuiteCompletenessTest`.

ERP endpoint перевірено з runtime: `https://dev.cukerochka.sbs/server`, UI `https://dev.cukerochka.sbs`. Production ERP не тестувався. Джерело контракту — наданий опис CPMA-1065; результати 22/26.10.2026 збережені як історичний контекст і не приписані цьому виконанню.

## Покриття AC → TC → тест → результат

| Контракт | TC та метод | Фактичний r3 результат / доказ |
|---|---|---|
| REQ-RVW-BOM AC-11: карта B×2 → A×1 створена першою того самого дня; інвентаризація A=10 без production; FIFO-видача A=4 | TC-RVW-BOM-031 → `ResourceViewerBomApiTest#testInventoryCreatedProductFallsBackToHistoricalTechMap` | PASS: GET production порожній; точний relocationId у журналі за B+отримувачем; B=8; isProduct=true |
| AC-11: контроль дати карти −3 дні | TC-RVW-BOM-038 → `ResourceViewerBomApiTest#testInventoryFallbackWithThreeDayOldMap` | PASS: змінено created_at лише власної карти; дату підтверджено API GET до інвентаризації; B=8; isProduct=true |
| AC-11: UI фільтр B і сумарна кількість | TC-UI-RVW-BOM-001 → `ResourceViewerUiTest#inventorySameDayMapIsVisibleByComponent` | PASS: встановлено власного отримувача; реальні вибір B та кнопка Шукати; один рядок A й сума B=8; скріншот у r3 |
| Ізоляція read-only декомпозиції | `InventoryBomFallbackFixture#assertViewer` у трьох сценаріях | PASS: сторонній target без рядків і з нульовою сумою; A=6 до/після читань; фізичний B=0; контрольна локація=0 |
| Суміжна регресія: пряма видача B | TC-RVW-BOM-001 → `testDirectIssueOfTrackedResource` | PASS |
| Суміжна регресія: вироблена партія A з B | TC-RVW-BOM-002 → `testSelfProducedProductWithTrackedComponent` | FAIL: журнал не знаходить переміщення за B; сума B=0 замість 8 |

Докази: [TestNG r3](r3/testng-results.md), [статуси r3](r3/summary.md), [детальний trace виробленої партії](produced-batch-regression.md), [framework](framework-final.md). JSON-відповіді CPMA-1065, часові мітки, ID і скріншоти збережено в каталозі [r3](r3/).

Перегони не додавалися: предмет AC — читання історії; arrange послідовний на власних локаціях без конкурентного спільного залишку. ADMIN виконує arrange; системна роль Resource Viewer — read. Повна ERP-регресія та окрема RBAC-матриця не входили до scope. Створено окремі динамічні батьківські, контрольні та робочі локації; нові тести не містять fixed location ID. Існуючий setup використовує інфраструктурні root anchors через LocationProfileFixture; продуктивні записи на них не змінювались.

## Окрема суміжна проблема

**Вироблена партія не знаходиться за її компонентом у Resource Viewer.**

1. На ізольованій production-локації створити карту B×2 → A×1.
2. Виготовити 10 A; production ID=17500, карта=6324, B=19075, A=19076. API підтвердив output totalAmount=10 і input totalAmount=20, batch=AT-4d618abd.
3. Видати 4 A із цієї партії, batchUuid=d3ce7c04-fa3b-489b-a7f9-dbf9a2770ed6, isProduced=true; relocationId=34453.
4. Відкрити журнал за B та власним отримувачем.

Expected: переміщення 34453, B=8. Actual: HTTP 200, content=[], сума B=0. FAIL повторено в r2 та r3; незмінний збій більше не повторювався. Це відмінний від CPMA-1065 сценарій: тут є production record. Причину в продуктовому коді не встановлено; продуктовий код не змінювався. Зовнішнього issue не створено. Повні payload і відповіді: [докази](produced-batch-regression.md).

## Історія спроб

- r1: початковий діагностичний запуск старого TC-031 у sandbox. DNS `ERR_NAME_NOT_RESOLVED` при login, тест не виконався (1 SKIP, 2 configuration failures). Нових ERP-даних не створено; результат продукту не визначався.
- [r2](r2/summary.md): 1 PASS / 3 FAIL / 1 SKIP, configuration failures=0. TC-031: B=8/isProduct=true при діагностичному пошуку за relocationId, але новий assert помилково вимагав порожній масив sums для стороннього target замість допустимого рядка amount=0. UI: новий тест помилково вимагав номер накладної, який у send generateInvoice=false відсутній. Обидві власні помилки виправлено; −3 дні тоді SKIP через вимкнену БД. TC-002 був справжнім суміжним FAIL.
- [r3](r3/summary.md): фінальні 4 PASS / 1 FAIL / 0 SKIP. Dev БД увімкнена; UI і API відтворюють початковий пошук B+отримувач. Пошук за точним relocationId збережено тільки як додаткову діагностику.

Історичні TCM прогони не перезаписані. Локальні maven логи лишено в `.tmp`; до звіту винесено потрібні відповіді без cookie/auth headers.

## Актуальність SUT

| Репозиторій Forgejo | Checkout | Наявний cached forgejo/develop / прочитана ревізія | Fetch / оновлення |
|---|---|---|---|
| https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka, 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; дерево змінене | 95fb2fcbca2021196264ed01b66856eb5e4164b7 | Fetch спробовано; credentials incorrect/expired. Checkout не змінено |
| https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka, 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; дерево змінене | 41d25c31f4c184c614a2d65963ed42423e9506d6 | Fetch спробовано; credentials відсутні, interactive prompt вимкнено. Checkout не змінено |

Свіжість коду **не підтверджена**. Читання виконано через git show cached refs, без редагування SUT. Локальна develop не має окремих комітів відносно cached Forgejo ref (backend 0/493; frontend 0/590); dirty дерева виключають checkout refresh. У cached backend є unit test same-day fallback; це не доказ deployed ревізії. Поточний висновок про dev ґрунтується на виконанні. [SHA та прочитані файли](sut-revisions.md).

## TCM

REQ-RVW-BOM / AC-11 доповнено погодженим same-day контрактом; TC-031 збережено зі стабільним ID, додано TC-038 та TC-UI-RVW-BOM-001. Усі три автоматизовані, класи вже включені до resource-viewer.xml та regression.xml. Вимоги, кейси, зв'язки, результати прогонів і остаточні статуси повторно прочитані.

| TCM | REQ/AC та кейси | r2 → фінальний r3 |
|---|---|---|
| Production | [REQ/AC](http://tcm.local/features/111); [031](http://tcm.local/test-cases/633), [038](http://tcm.local/test-cases/3118), [UI](http://tcm.local/test-cases/3119) | [826](http://tcm.local/test-runs/826) → [827](http://tcm.local/test-runs/827) |
| Stage | [REQ/AC](http://localhost:18100/features/113); [031](http://localhost:18100/test-cases/633), [038](http://localhost:18100/test-cases/2063), [UI](http://localhost:18100/test-cases/2064) | [498](http://localhost:18100/test-runs/498) → [499](http://localhost:18100/test-runs/499) |

Readback definitions: [production](tcm-ai-prod-definitions-readback.md), [stage](tcm-ai-definitions-readback.md). Final case statuses: [production](tcm-ai-prod-final-statuses.md), [stage](tcm-ai-final-statuses.md).

## Cleanup і статус роботи

Нові CPMA-1065 fixtures: alwaysRun cleanup, завершення власної видачі, деактивація карти, обнулення/архівація локацій та деактивація ресурсів; active=false підтверджено GET. Configuration failures у r3: 0.

Додатковий cleanup старих суміжних тестів виконується строго за [manifest успішних POST r2/r3](owned-manifest.md): 49 локацій, 25 ресурсів, 19 переміщень, 9 карт. Дані поза цим переліком не змінюються. Фінальний readback: [cleanup](cleanup-final.md). Попередні діагностичні помилки maintenance-helper збережено окремо; вони не є configuration failures ERP-тестів.

Статус роботи агента: **завершено, виявлено суміжний дефект**. Cleanup завершено: GET підтвердив 49 неактивних локацій і 25 неактивних ресурсів; 19 переміщень у фінальних станах, 9 карт відсутні в активному списку; Errors=[]. Стан продукту: CPMA-1065 PASS у перевірених сценаріях, суміжний TC-RVW-BOM-002 FAIL.

## Змінені тестові активи

- [API тести](../../../../src/test/java/com/erp/tests/functional/resource_viewer/ResourceViewerBomApiTest.java): TC-031 завжди same-day; окремий runnable TC-038 для −3 дні.
- [UI тест](../../../../src/test/java/com/erp/tests/ui/ResourceViewerUiTest.java): TC-UI-RVW-BOM-001, реальна фільтрація B.
- [Ізольована fixture](../../../../src/main/java/com/erp/fixtures/InventoryBomFallbackFixture.java): динамічні локації/ресурси, production absence, точні суми й залишки, alwaysRun cleanup.
- [TCM sync](../../../../scripts/sync_tcm_cpma_1065.py), [collector](../../../../scripts/collect_cpma_1065.py), [cleanup recovery](../../../../scripts/Cpma1065CleanupRecovery.java).

Запуск фінального ERP-прогону: підтримуваний Maven runner, одноразова діагностична селекція `-Dtest=ResourceViewerBomApiTest#testInventoryCreatedProductFallsBackToHistoricalTechMap+testInventoryFallbackWithThreeDayOldMap+testDirectIssueOfTrackedResource+testSelfProducedProductWithTrackedComponent,ResourceViewerUiTest#inventorySameDayMapIsVisibleByComponent`, `-Denv=dev -Duse.database=true -Dssh.enabled=false`. Окремих одноразових suite XML не створено. Suite listeners не завантажувалися при `-Dtest`, тому результати синхронізовано явним idempotent importer за remoteRunId, з readback.
