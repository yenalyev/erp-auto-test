# Інвентаризація — скасування запису, dev, 24.11.2026

Статус роботи агента: **частково виконано** — доступні API/UI перевірки, ретести, framework, cleanup і синхронізація TCM завершені; дата попереднього дня й межа київської півночі не перевірені. Стан продукту: **у виконаному обсязі дефектів не виявлено**, повна перевірка фічі не підтверджена.

Останні фактичні виконання: **14 PASS / 0 FAIL / 0 SKIP** у 11 TC (11 API-виконань та 3 UI). Це підсумок повного suite з адресним ретестом, а не один удаваний новий прогін. [Машинне зведення](inventory-revert-latest-results.json).

## Контракт і середовище

ERP frontend: `https://dev.cukerochka.sbs`; backend: `https://dev.cukerochka.sbs/server`.
Фактичні адреси перевірені у runtime-конфігурації прогонів. Production ERP не тестувався.
Контракт: [REQ-INV-REVERT](../../REQ-INV-REVERT.md). Обмеження останнього проведення, поточного дня Europe/Kyiv, REQUESTED і scoped права inventory.adjust підтверджені користувачем у чаті.
Незалежні локації root/source/control створюються динамічно. Немає OWNER_1, фіксованих або конфігураційних ID локацій у нових тестах чи fixture.

## Джерела коду

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote `forgejo`, отриманий і прочитаний `forgejo/develop` = `da7e4b23f3ea528d343b317451fc218c3cd8ed59`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch успішний; локальна develop відстає на 220 комітів, локальних комітів поза отриманим develop — 0. Робоче дерево брудне, checkout/merge не виконувалися. Читання через git show/grep отриманого ref.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote `forgejo`, отриманий і прочитаний `forgejo/develop` = `4a8c035e607ab4144e3d4708d143b9bbce427341`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch успішний; локальна develop відстає на 309 комітів, локальних комітів поза отриманим develop — 0. Робоче дерево брудне, checkout/merge не виконувалися. Читання через git show/grep отриманого ref.
- Прочитані InventoryProcessController, InventoryFacade, StorageItemService, RevertInventoryIT; InventoryProcessesPage, inventory-process-columns, inventoryProcess API та InventoryCommentDialog. Продуктовий код не змінювався. Наявність коду не використовувалася як доказ deployment: rollback окремо викликаний на dev.

## План і трасування AC

До запуску сценарії були заплановані в REQ/TC. Після завершення звірено фактичні TestNG/Allure результати, повторні GET та наведені нижче докази. PASS означає виконаний описаний сценарій, а не всі можливі комбінації бізнес-правила.

- AC-01 → TC-INV-REVERT-API-001 → InventoryRevertApiTest#restoresStockBatchesAndOnlyItsHistory → **PASS** у повному suite. A 10→15, B 5→0 з removed=true, C незмінний 7, D 0→3; rollback точних кількостей, UUID/назв/дат/produced/кількостей наявних партій, історії та control. Доказ: [протокол і HTTP](inventory-revert-dev/inventory-revert-20261124-dev-http-evidence.md). Багатопартійні іменовані та minted-партії окремо не перевірялись.
- AC-02 → TC-INV-REVERT-API-003/004, TC-INV-REVERT-UI-003 → rejectsUncountedStates / rejectsPreviousAndMismatchedLocation / previousRecordHasNoRevertAction → **частково**: 4 стани без проведення, попередній запис, інша локація та UI недоступності — **PASS**. Доказ: [повний протокол](inventory-revert-dev/inventory-revert-20261124-dev-execution.md). Відмова для вчорашньої дати та межа півночі не виконані: API не дозволяє задавати closedAt; керованого часу/історичних власних даних немає.
- AC-03 → TC-INV-REVERT-API-002 → sameRequestCanBeCountedAndRevertedAgain → **PASS**: той самий ID, audit, збережені requestedAt/comment, очищені дані проведення, trim/порожній коментар, повторне проведення й повторна відмова. Доказ: [HTTP повного suite](inventory-revert-dev/inventory-revert-20261124-dev-http-evidence.md).
- AC-04 → TC-INV-REVERT-API-005 → requiresAdjustOnExactLocation → **PASS**: status-only 403, adjust на чужій локації 403, scoped positive 200 з автором створеного користувача. Доказ: [повний протокол](inventory-revert-dev/inventory-revert-20261124-dev-execution.md). ADMIN створює дані; окремий runtime actor отримує права лише на створену локацію.
- AC-05 → TC-INV-REVERT-API-006/007/008 → concurrentRevertAppliesExactlyOnce / usedSurplusRejectsEntireRollback / concurrentIssueAndRevertPreserveBothDeltas → **PASS**: конфліктні POST 200/409 з єдиним rollback; використаний надлишок дає атомарний 400; сумісні rollback +3 і видача -1 дають два 200, B=4 і суму партій 4. Доказ: [адресний ретест та часові інтервали](inventory-revert-final/inventory-revert-20261124-final-http-evidence.md), [PASS ретесту](inventory-revert-final/inventory-revert-20261124-final-execution.md). Для кожної гонки виконано одну контрольовану пару клієнтських запитів; це не доводить відсутність усіх можливих інтерлівінгів.
- AC-06 → TC-INV-REVERT-UI-001/002/003 → confirmationCanBeDismissedWithoutMutation / confirmMovesRecordToRequestedAndPersistsAudit / previousRecordHasNoRevertAction → **PASS**: реальні кліки, відсутність POST при відмові, підтвердження {comment}, вкладка «Запити», audit, reload та повторний GET. Доказ: [UI-протокол зі скріншотами](inventory-revert-dev/inventory-revert-20261124-dev-execution.md), [стан із audit](inventory-revert-dev/94796d46-6ca5-4309-ade5-1ef143fd4b3e-attachment.png). Позитивний скріншот також переглянуто візуально.

## Виконання та регресія

- Компіляція: BUILD SUCCESS. Початковий діагностичний прогін: 0 PASS / 1 FAIL / 0 SKIP; configuration failures — 0. Stock, batch, history rollback та control пройшли; помилка тесту — assert вимагав null diff, тоді як GET повертає []. Виправлено на відсутність елементів diff (null або порожній масив). Історія не стерта: [початковий протокол](inventory-revert-initial/inventory-revert-20261124-initial-execution.md), [HTTP-докази](inventory-revert-initial/inventory-revert-20261124-initial-http-evidence.md).
- Повний підтримуваний suite `inventory-revert`, `inventory-revert-20261124-dev`: **12 PASS / 1 FAIL / 0 SKIP**, окремо одна configuration failure cleanup. API-007 упав при спробі видалити внутрішнє переміщення в finally; бізнес-відмова rollback до цього пройшла. Виправлено cleanup за наявним InventoryConcurrentIssueFixture: прийняти переміщення, зберегти завершену історію, обнулити й архівувати власні локації.
- Перший адресний прогін API-007/008 `inventory-revert-20261124-compatible`: **0 PASS / 2 FAIL / 0 SKIP**, configuration failures — 0. Обидва впали на невірному видаленні вже прийнятого внутрішнього переміщення. Це помилки тесту, а не дефекти скасування. [Історія й докази](inventory-revert-compatible-initial/inventory-revert-20261124-compatible-execution.md).
- Фінальний адресний прогін `inventory-revert-20261124-final`: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0, Maven exit 0. [Протокол](inventory-revert-final/inventory-revert-20261124-final-execution.md).
- [Framework](inventory-revert-framework.md): після остаточних змін **156 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0; RegressionSuiteCompletenessTest — PASS; Maven exit 0. Початковий framework теж 156/0/0. Нові класи зареєстровані у regression, inventory-process, inventory та ui.
- Зачеплена регресія: повторне погодження/проведення того самого запиту, статуси без проведення, історія попереднього проведення, незмінний ресурс та сусідня локація. Повна ERP-регресія не входить у scope.
- Конкурентний сценарій: shortage-only B 5→2; два прогріті POST з одного snapshot через CountDownLatch. Зберігаються start/end System.nanoTime й перевіряється клієнтське перекриття. Це не доказ перекриття транзакцій PostgreSQL.

## Cleanup

**Завершено.** Read-only [фінальний GET-аудит](inventory-revert-cleanup-final-readback.json) перевірив точні імена й ID всіх спроб: **54 локації inactive та без позитивного залишку; 72 ресурси inactive**. [Маніфест власних POST-створень](inventory-revert-all-artifacts.json). Role actor деактивовано штатним UserFixture; повідомлень про невдалу деактивацію користувача немає.

Після помилки cleanup API-007 залишився ресурс у переміщенні 27769. [Окремий recovery](inventory-revert-cleanup-recovery.json) підтвердив його завершення та повторну архівацію власних 7477/7478/7479 і ресурсів 7354…7357. Завершені переміщення й історія залишені за API-політикою. Автоматична перевірка спочатку відхилила запуск через ризик застарілого classpath; helper явно скомпільовано, javap підтвердив відсутність deleteRelocation, після чого дозволений запуск завершився успішно. Чужі ID не очищалися; перевірка маніфесту та endpoint передувала мутаціям.

## TCM

MCP-конфігурація містить старі адреси localhost:8100 і tcm.lab, тому використано AI API правильних endpoint з окремими токенами без їх виводу.

- Production: [REQ-INV-REVERT, 6 AC і 11 кейсів](http://tcm.local/projects/1?feature=198). Історія: [348 — початковий FAIL](http://tcm.local/test-runs/348), [350 — повний 12 PASS / 1 FAIL](http://tcm.local/test-runs/350), [351 — 2 FAIL cleanup](http://tcm.local/test-runs/351), [352 — фінальний ретест 2 PASS](http://tcm.local/test-runs/352).
- Stage: [REQ-INV-REVERT, 6 AC і 11 кейсів](http://localhost:18100/projects/1?feature=195). Історія: [435 — початковий FAIL](http://localhost:18100/test-runs/435), [437 — повний 12 PASS / 1 FAIL](http://localhost:18100/test-runs/437), [438 — 2 FAIL cleanup](http://localhost:18100/test-runs/438), [439 — фінальний ретест 2 PASS](http://localhost:18100/test-runs/439). AI import повертає 405; використано підтримуваний Autotest API з перевіркою scope і повторним AI GET.
- **Синхронізацію завершено:** [фінальний readback обох TCM](inventory-revert-tcm-final-readback.json) підтвердив ідентичну документацію, 6 AC, 11 automation=true кейсів, правильні AC/automation links і executionStatus=PASS для кожного кейсу. У всіх імпортах unmatched/outOfScope відсутні. Підсумок 14 PASS є локальним зведенням останніх фактичних виконань; окремий вигаданий TCM-прогін для нього не створювався.

## Неперевірені частини

- Відмова для завершення в інший день і межа Europe/Kyiv півночі: потрібен керований час або ізольований власний історичний запис.
- Захист активного бронювання та використаної конкретної іменованої партії: окремі додаткові ризики поза поточними 11 кейсами. Не оголошуються перевіреними за PASS сумарного залишку.

## Автотести й запуск

- [API](../../../src/test/java/com/erp/tests/functional/inventory/InventoryRevertApiTest.java), [UI](../../../src/test/java/com/erp/tests/ui/InventoryRevertUiTest.java), [fixture](../../../src/main/java/com/erp/fixtures/InventoryRevertFixture.java), [suite](../../../src/test/resources/suites/inventory-revert.xml).
- [Runner](../../../scripts/run_inventory_revert_dev.ps1): `-RunId inventory-revert-20261124-dev` запускає підтримуваний suite; `-Method 'InventoryRevertApiTest#usedSurplusRejectsEntireRollback+concurrentIssueAndRevertPreserveBothDeltas'` використаний лише для адресного повтору, без тимчасових XML. Suite listeners публікації вимкнені; фактичні результати синхронізовано скриптом з перевіркою.
- [Формування доказів](../../../scripts/report_inventory_revert.py), [синхронізація TCM](../../../scripts/sync_tcm_inventory_revert.py). HTTP-транскрипти проходять штатний HttpSecretRedactor; у raw Allure sensitive parameter count=0.
- Для завершення неперевіреної частини потрібен керований час або окремий власний історичний запис, після чого слід виконати відмову для іншого дня й перехід через Europe/Kyiv північ. Продуктовий код для цього не змінювався.
