# Скасування інвентаризації — ретест 26.11.2026

Статус роботи: **частково виконано** — календарна частина AC-02 недоступна без керованого часу або власного історичного запису. Стан продукту: **виявлено два дефекти AC-05**. ERP dev: https://dev.cukerochka.sbs/server; UI: https://dev.cukerochka.sbs. Час звіту — Europe/Kyiv. Production ERP не тестувався.

## Контракт і трасування AC

Джерело очікувань — [REQ-INV-REVERT](../../../REQ-INV-REVERT.md) і наявні ідентичні AC в обох TCM, прочитані до оновлення. Повторно використано 8 API та 3 UI кейси; API-003 має 4 набори даних. Історичні результати 24.11 не зараховуються за новий прогін.

- AC-01 → TC-INV-REVERT-API-001 → InventoryRevertApiTest#restoresStockBatchesAndOnlyItsHistory → **PASS**: точні залишки/партії/історія, незмінні ресурс і контрольна локація. Доказ: [HTTP і повторні GET](inventory-revert-20261126-r1-http-evidence.md).
- AC-02 → TC-INV-REVERT-API-003/004 і TC-INV-REVERT-UI-003 → rejectsUncountedStates / rejectsPreviousAndMismatchedLocation / previousRecordHasNoRevertAction → **частково**: усі 4 незавершені/непроведені стани, попередній запис і чужа локація — PASS. Доказ: [протокол](inventory-revert-20261126-r1-execution.md). Минулий день і межа півночі заблоковані відсутністю керованого часу або ізольованого власного історичного запису; API не дозволяє задавати closedAt. Наявний код перевірки дня не замінює фактичне виконання AC.
- AC-03 → TC-INV-REVERT-API-002 → sameRequestCanBeCountedAndRevertedAgain → **PASS**: REQUESTED, audit, коментар, повторне проведення та скасування. Доказ: [HTTP](inventory-revert-20261126-r1-http-evidence.md).
- AC-04 → TC-INV-REVERT-API-005 → requiresAdjustOnExactLocation → **PASS**: відмова status-only і на чужій локації, scoped positive з автором runtime actor. Доказ: [протокол](inventory-revert-20261126-r1-execution.md).
- AC-05 → TC-INV-REVERT-API-006/007/008 → concurrentRevertAppliesExactlyOnce / usedSurplusRejectsEntireRollback / concurrentIssueAndRevertPreserveBothDeltas → **FAIL / PASS / FAIL**: подвійне скасування дало два rollback; атомарна відмова після витрати надлишку пройшла; сумісна видача повернула 409. Доказ: [HTTP, точний залишок і часові інтервали](inventory-revert-20261126-r1-http-evidence.md), дефекти нижче. Запити прогріті, бар'єр і клієнтське перекриття перевірено. Перекриття транзакцій БД не доводиться; виконана одна контрольована пара кожної гонки.
- AC-06 → TC-INV-REVERT-UI-001/002/003 → confirmationCanBeDismissedWithoutMutation / confirmMovesRecordToRequestedAndPersistsAudit / previousRecordHasNoRevertAction → **3 PASS**: реальні UI-дії, скасування діалогу без POST, підтвердження з коментарем, вкладка запитів, audit та reload. Доказ: [UI-протокол і скріншоти](inventory-revert-20261126-r1-execution.md); [audit](0539b8b9-95ac-4432-bfc5-b1ccb0689ef4-attachment.png) переглянуто візуально.

До виконання всі наведені сценарії були позначені запланованими. Після прогону замінено на фактичні результати; невиконані частини не зараховуються за PASS.

Зачеплена регресія включена в suite: повторний життєвий цикл, статуси, історія, ізоляція ресурсу й сусідньої локації. Повна ERP-регресія не запитується. Іменовані багатопартійні сценарії та активне бронювання окремо не покриті; PASS сумарного залишку їх не доводить.

## Ревізії SUT

- Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; remote forgejo; робоча гілка codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b. Fetch відхилено: Credentials are incorrect or have expired / Authentication failed. Новий SHA не отримано; свіжість не підтверджено. Прочитано попередньо наявний forgejo/develop 0763440acbf03bcb6bc988c830c1de65ef1b353d; локальна develop має 0 власних і відстає на 239 комітів. Дерево брудне, checkout/merge не виконано.
- Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; remote forgejo; робоча гілка codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9. Fetch успішний; отриманий і прочитаний forgejo/develop 47b90cfb5d328924c8bd1c53fc4f3449d132664a; локальна develop має 0 власних і відстає на 337 комітів. Дерево брудне, checkout/merge не виконано.

Прочитані InventoryProcessController/InventoryFacade, InventoryProcessesPage та inventoryProcess API через git show/grep ref. Endpoint POST /storages/{storageId}/inventory/{id}/revert, тіло {comment}; UI надсилає необов'язковий коментар. Продуктові файли не змінено. Deployment доводиться лише фактичним прогоном.

## Виконання, cleanup і TCM

Підтримуваний runner scripts/run_inventory_revert_dev.ps1, RunId inventory-revert-20261126-r1. Endpoint перевірено за dev.properties і runner; DB/SSH вимкнені. Ізольовані root/source/control та ресурси створюються через fixtures як ADMIN; права перевіряються runtime actor на створених локаціях. Cleanup виконується навіть при падінні, архівує тільки зареєстровані власні ID й повторно читає active=false. Масовий sweep і автоматична публікація вимкнені; результати публікуються після перевірки.

Фактичний TestNG: **12 PASS / 2 FAIL / 0 SKIP**, configuration failures/skips — 0; Maven exit 1 через два продуктові FAIL. [Машинні результати](inventory-revert-20261126-r1-results.json), [протокол](inventory-revert-20261126-r1-execution.md), [редаговані HTTP-транскрипти](inventory-revert-20261126-r1-http-evidence.md). 11 унікальних кейсів: 9 PASS / 2 FAIL. API-003 виконувався з чотирма станами. Нових дублів тестів не створено; у двох наявних @Description описано відомі дефекти, assertions не послаблено. Продуктовий код не виправлявся.

[Framework](framework.md): фінальна перевірка після змін метаданих тестів — 160 PASS / 0 FAIL / 0 SKIP, configuration failures/skips — 0; RegressionSuiteCompletenessTest — PASS. Виправлена помилка передавання аргументів PowerShell не була виконанням ERP-тестів чи продуктовим дефектом.

Cleanup **завершено**: tracked hooks без конфігураційних помилок; незалежний [фінальний GET-аудит](cleanup-final-readback.json) підтвердив **42 неактивні локації без залишків і 56 неактивних ресурсів**, result=SUCCESS, readOnly=true, JVM exit 0. [Маніфест](owned-artifacts.json) складено лише з POST-створень цього прогону, точні імена й ID перевірено перед read-only аудитом. Helper перекомпільовано зі свіжим classpath фактично виконаного Surefire JVM, а не старих target/classes. Завершене внутрішнє переміщення API-007 збережено за політикою API; його локації обнулено перед архівацією. Невідомі ID не очищалися. Fixture деактивувала runtime actor і відкликала його grants; configuration failures — 0.

Поточні snapshots вимог TCM до змін: [production](prod-before.md), [stage](stage-before.md). MCP налаштовані на старі адреси localhost:8100 і tcm.lab; використано AI API http://tcm.local і http://localhost:18100 з окремими токенами без їх виводу. [Production preparation](prod-preparation.json), [stage preparation](stage-preparation.json) підтвердили збереження документації, усіх 6 незмінених AC та 11 automation=true кейсів із правильними AC/automation IDs.

Фактичні результати опубліковано окремими прогонами й повторно прочитано: [production 394](http://tcm.local/test-runs/394), [stage 490](http://localhost:18100/test-runs/490). В обох — 9 PASS / 2 FAIL, environment=dev, matched=11, unmatched/outOfScope порожні. [Production readback](prod-run.json), [stage readback](stage-run.json). Stage AI import повернув 405; штатний fallback Autotest API звірив automation scope і результат через AI GET. Історичні прогони збережено.

Вимоги та кейси: [production REQ-INV-REVERT](http://tcm.local/projects/1?feature=198), [stage REQ-INV-REVERT](http://localhost:18100/projects/1?feature=195). **Синхронізацію завершено**: [фінальний production readback](prod-final-readback.md) і [stage readback](stage-final-readback.md) підтвердили ідентичність актуальної документації REQ, незмінні 6 AC, 11 automation=true кейсів із правильними AC/automation links та фактичні executionStatus=9 PASS / 2 FAIL; обидва прогони повторно прочитані й відповідають локальному виконанню.

Перевірено доступність усіх локальних посилань звіту; збережено 7 UI-скріншотів. Sensitive Allure parameter count=0; нерозкритих Bearer tokens у доставлених HTTP-доказах не знайдено. Облікові дані у звіт не включено.

## Автотести й відтворення

- [API](../../../../src/test/java/com/erp/tests/functional/inventory/InventoryRevertApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/InventoryRevertUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/InventoryRevertFixture.java), [suite](../../../../src/test/resources/suites/inventory-revert.xml).
- Запуск: `scripts/run_inventory_revert_dev.ps1 -RunId inventory-revert-20261126-r1`.
- Докази: `python scripts/report_inventory_revert.py target/inventory-revert-20261126-r1 --output docs/audits/2026-11-26/inventory-revert-r1`.
- Для невиконаної календарної частини потрібні керований час або ізольовані власні історичні дані; для підтвердження свіжості backend — робочий доступ до його Forgejo remote. Повна перевірка фічі не заявляється.

## Виявлені дефекти

### 1. Подвійне конкурентне скасування двічі повертає нестачу

TC-INV-REVERT-API-006, AC-05. Власна локація 10902, процес 6019, ресурс 13063.

1. Підготувати залишок B=5 і провести інвентаризацію B=2.
2. Прогріти ADMIN-сесію, зі спільного CLOSED snapshot одночасно через бар'єр надіслати два POST revert з коментарем concurrent.
3. Прочитати залишок повторним GET.

Expected: рівно один 200, другий 409; B=5, єдиний відкат +3.
Actual: обидва запити 200; повторний GET B=8. Δ=+6 доводить подвійний відкат; AssertJ падає на точному persisted stock. Дані очищаються штатною fixture.

Клієнтські інтервали (монотонні нс): 674993638162300…674994100880500 і 674993638186400…674994135344500, обидва status=200. Перекриття запитів підтверджено; перекриття транзакцій БД окремо не виміряне.

Вплив: завищений складський залишок через дві дії користувачів/повторну відправку. Потенційна причина у прочитаному кешованому backend ref: InventoryFacade читає процес через звичайний findById до блокування залишків; обидві транзакції можуть пройти перевірку CLOSED. Це гіпотеза, а не підтвердження ревізії розгорнутого сервера.

### 2. Сумісна видача паралельно зі скасуванням відхиляється

TC-INV-REVERT-API-008, AC-05. Власні source=10899, recipient/control=10900, процес 6014, ресурс B=13059.

1. Підготувати B=5, провести інвентаризацію B=2.
2. Із прогрітою сесією через бар'єр виконати rollback +3 та видачу 1 одиниці до власної контрольної локації. Payload видачі не нав'язує застарілу версію: version=null.
3. Перевірити обидві відповіді й збережений результат.

Expected за чинним AC-05: обидві сумісні дії успішні, B=4, сума партій 4, єдине переміщення без lost update.
Actual: revert=200, send=409 з повідомленням «Дані змінив інший користувач. Оновіть сторінку та повторіть дію». Тест падає на статусі видачі; фінальні бізнес-assert після нього не виконані. Немає підстав оголошувати PASS збереження обох дельт.

Клієнтські інтервали (монотонні нс): rollback 674960332884700…674960854239400; send 674960332895600…674961114403500. Перекриття підтверджено. Вплив: сумісна видача вимагає повторення. Контракт не змінювався під фактичний 409. Повторний незмінний прогін цих двох гонок не виконується.
