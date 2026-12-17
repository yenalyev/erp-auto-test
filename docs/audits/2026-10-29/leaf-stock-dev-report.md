# Запаси локації — dev, 2026-10-29

Фінальний Run ID: `leaf-stock-dev-20261029-final`. Роботу агента завершено. Продукт у перевіреному scope: дефектів не виявлено, **4 PASS / 0 FAIL / 0 SKIP**, configuration failures: 0. Це висновок про improvement AC-13 та зазначену суміжну регресію, а не про всі AC модуля залишків.

ERP: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Production ERP не використовується.

## Фактичне покриття AC → TC → автотест → результат і доказ

- AC-13 → TC-INV-LEAF-UI-001 → `InventoryLeafStockUiTest#leafShowsOneQuantityAndBatches` → **PASS**. Один залишок 7.25, дубльована колонка відсутня; відкривається лише власна партія; контрольний запас 99 ізольований і незмінний. [Екран leaf](leaf-stock-evidence/leaf-positive.png), [партії](leaf-stock-evidence/leaf-batches.png).
- AC-13 → TC-INV-LEAF-UI-002 → `InventoryLeafStockUiTest#zeroLeafDoesNotDuplicateQuantity` → **PASS**. Після збереження нуля, повторного читання, увімкнення нульових залишків і пошуку показано один 0; контрольний запас не змінений. [Нуль після пошуку](leaf-stock-evidence/leaf-zero.png).
- AC-13 → TC-INV-LEAF-UI-003 → `InventoryLeafStockUiTest#emptyChildPreservesParentBreakdown` → **PASS**. Наявність активної порожньої дитини зберігає власну колонку батька, попри рівність власного й загального залишків 7.25. Доказ: result `a1c5c09d-e76e-4374-933a-6cdd1e3fa4e3-result.json` та screenshot `f5879413-2738-45b4-be80-1c6df83e7ef2-attachment.png` у [каталозі остаточного прогону](leaf-stock-evidence/leaf-stock-dev-20261029-final/).
- AC-13 → TC-INV-LEAF-UI-004 → `InventoryLeafStockUiTest#parentBreakdownThenArchivedChildReturnsToLeaf` → **PASS**. Підсумок 10.75 = батько 7.25 + дитина 3.5; після архівації останньої дитини та reload залишається одна колонка кількості 7.25. [Розподіл батька](leaf-stock-evidence/parent-breakdown.png), [leaf після архівації](leaf-stock-evidence/leaf-after-archive.png).

Суміжна регресія: кількості батька/дитини, нульові залишки й пошук, відкриття партій, ізоляція контрольної локації — виконано всередині чотирьох сценаріїв. Невиконаних частин AC-13 у погодженому scope немає. Поза scope: Excel, бронювання, повна рольова матриця, «Всі локації», мобільні та інші браузери; вимога їх не змінює. Перевірено ADMIN у Chrome, viewport 1280×720. Повна ERP-регресія не запускалась для локальної зміни відображення.

Framework suite на остаточно скомпільованих класах: **145 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**. [Фактичний TestNG XML](leaf-stock-framework-testng.xml). Клас зареєстровано у `inventory-leaf-stock.xml`, `inventory.xml`, `ui.xml`, `regression.xml`. Перевірено Python scripts через `py_compile` і відсутність помилок whitespace через `git diff --check`.

[Результати фічі та configuration/cleanup статуси](leaf-stock-dev-20261029-final-results.json), [TestNG XML](leaf-stock-evidence/leaf-stock-dev-20261029-final/testng-results.xml). У каталозі доказів збережено оригінальні Allure results, containers, HTTP attachments і 10 UI screenshots; ключові екрани переглянуто візуально.

## Контракт і ризик перегонів

Джерело очікувань — запит користувача та [REQ/AC і кроки кейсів](../../REQ-WMS-007-leaf-stock.md). Усі локації, включно з батьком, контролем і постачальником, створюються динамічно в `InventoryLeafStockFixture` через ADMIN. Немає OWNER_1, фіксованих storage ID або прихованого `resolveParentUnit` у використаному flow. API готує дані й контролює залишки, UI перевіряється реальними діями без mock.

Improvement змінює відображення; власне відображення не виконує конкурентних записів і не змінює інваріант обліку. Спеціальний race-тест не потрібний; prep/cleanup послідовні й ізольовані. Перевірено незмінність запасів цілі, контрольної локації та дитини до cleanup.

Існуючий AC-09 у TCM згадує старий перемикач ієрархії, якого немає в поточному UI. Цю історичну суперечність зафіксовано, AC-09 не переписано під реалізацію. Новий погоджений AC-13 не залежить від наявності такого перемикача.

## Джерела коду SUT

Fetch `origin` успішний для обох репозиторіїв. Checkout не оновлювався: обидва дерева мають незбережені зміни, гілка `codex/planerka`; не виконувалися stash/reset/switch/merge.

- Backend `tk`: checkout HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; remote `origin/develop` `8de83ab27570db8c35646fab34fa1ead94183696`; local develop відстає на 18, локальних комітів поза remote немає. Продуктовий backend-код не читався; для API використано наявні fixture/endpoints тестового фреймворку.
- Frontend `tk-ui`: checkout HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; remote `origin/develop` `e8c21aede2c39a4042a62ea9dab8a58fe8d154de`; local develop відстає на 19, локальних комітів поза remote немає. Прочитано робочий InventoryPage.tsx та `git show origin/develop:src/pages/inventory/InventoryPage.tsx`; контракт перевірок узято із запиту, не з коду. У remote є `showsOwnStockOnly`; свіжість checkout не підтверджено. Наявність коду не доводить його deployment на dev.

## Історія запусків і cleanup

1. Підготовчу спробу зупинено після виявлення власної помилки підключення cleanup. Створено лише порожній root 6667, збережений у успішній POST-відповіді; його архівовано, GET підтвердив active=false. [Доказ recovery](leaf-stock-interrupted-cleanup.json). Завершених TestNG результатів ця спроба не дала, TCM-прогін для неї не вигадувався.
2. `leaf-stock-dev-20261029-attempt1`: **1 PASS / 0 FAIL / 3 SKIP**, окремо **1 configuration failure cleanupLeafStock**. Причина — тестова fixture спочатку обнулила запаси й архівувала локації, залишивши нульові складські рядки; ресурс не міг бути архівований через ці посилання. Виправлено cleanup на видалення власних складських рядків. Це помилка тесту, не дефект improvement. Власні локації 6668–6672 і ресурс 6761 прибрано recovery з повторним GET. [Результати спроби](leaf-stock-dev-20261029-attempt1-results.json), [доказ recovery](leaf-stock-attempt1-cleanup.json).
3. `leaf-stock-dev-20261029-final`: **4 PASS**, усі 4 `cleanupLeafStock` **PASS**. Архівовано 18 власних локацій 6673–6690 та 4 ресурси 6762–6765; для кожного збережений GET active=false. [Зведення перевірених cleanup доказів](leaf-stock-final-cleanup-framework.json). Невиконаного cleanup немає. Завершені отримання й історія інвентаризацій збережені за політикою API.

Orphan sweep вимкнений: дії стосувалися виключно даних цього запуску. Не виконувалися зміни продуктових файлів SUT.

## TCM — збережено й перевірено повторним читанням

Production: `http://tcm.lab`, project 1, через MCP `tcm-ai-prod`.

- [REQ-WMS-007 / AC-13](http://tcm.lab/projects/1?feature=62): документацію доповнено, DB ID AC-13 = 970.
- Кейси: [001](http://tcm.lab/test-cases/2358), [002](http://tcm.lab/test-cases/2359), [003](http://tcm.lab/test-cases/2360), [004](http://tcm.lab/test-cases/2361). Поля, кроки, очікування, automation=true, UI automation IDs і кінцеві PASS звірено GET.
- Остаточний [прогін 312 — 4 PASS](http://tcm.lab/test-runs/312); історичний [311 — 1 PASS, 3 SKIP, причина config failure](http://tcm.lab/test-runs/311).
- [Readback кейсів](leaf-stock-tcm-prod-final-readback.json), [readback фінального прогону](leaf-stock-dev-20261029-final-tcm-prod-run.json), [документація/AC](leaf-stock-tcm-prod-sync.json).

Local: `http://localhost:18100`, project 1, прямий AI API.

- [REQ-WMS-007 / AC-13](http://localhost:18100/projects/1?feature=62): документацію доповнено зі збереженням наявного тексту, DB ID AC-13 = 930.
- Кейси: [001](http://localhost:18100/test-cases/2267), [002](http://localhost:18100/test-cases/2268), [003](http://localhost:18100/test-cases/2269), [004](http://localhost:18100/test-cases/2270). Поля й automation links перевірені, кінцеві статуси PASS.
- Остаточний [прогін 373 — 4 PASS](http://localhost:18100/test-runs/373); історичний [372 — 1 PASS, 3 SKIP](http://localhost:18100/test-runs/372).
- [Readback вимоги/кейсів](leaf-stock-tcm-local-final-readback.json), [readback фінального прогону](leaf-stock-dev-20261029-final-tcm-local-run.json), [sync AC/кейсів](leaf-stock-tcm-local-sync.json).

MCP `tcm-ai` налаштований на 8100, тому не використаний для local. Local AI import повернув 405; застосовано підтримуваний autotest API з preflight та стабільними remoteRunId, без дублювання прогонів. ERP environment у всіх записах — `dev`. Під час підготовки виявлено колізію старого ID TC-WMS-007-025 з Excel-кейсом; застосовано окремий префікс TC-INV-LEAF-UI. Бізнес-текст, прив'язку й automation links зачепленого local Excel-кейса відновлено та перевірено; його результати не змінювалися.

## Змінені активи та відтворення

- [Автотести](../../../src/test/java/com/erp/tests/ui/InventoryLeafStockUiTest.java), [fixture](../../../src/main/java/com/erp/fixtures/InventoryLeafStockFixture.java), helper `UnitManagementPage#getResourceLocationAmount`.
- Запуск: `powershell -File scripts/run_inventory_leaf_stock_dev.ps1`; framework: той самий runner із `-Framework`.
- [Синхронізація local TCM і підготовка payload для production MCP](../../../scripts/sync_tcm_inventory_leaf_stock.py); [збір фактичних результатів і доказів](../../../scripts/report_inventory_leaf_stock.py).
- Компіляція/запуск фічі: `mvn test -Denv=dev -Dsuite=inventory-leaf-stock -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome` з окремими output/Allure каталогами. Автопублікація listener вимкнена, обидва TCM синхронізовано явно після перевірки XML.
- Framework: `mvn test -Dsuite=framework` — 145 PASS; додатково `mvn surefire:test -Dsuite=framework` на копії остаточно скомпільованих класів в окремому output — 145 PASS. Першу sandbox-спробу framework перервано через заблоковані локальні сокети; повтори поза sandbox успішні.
