# Повернення обладнання зі списання — ретест 29.10.2026

Середовище ERP: `dev`, frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Контракт: [REQ-EQU-RESTORE-HISTORY](../../REQ-EQU-RESTORE-HISTORY.md).
Використано наявні тести, без дублювання кейсів і без змін продуктового коду.

## Покриття перед запуском

- AC-01 → TC-EQRH-API-001 → `EquipmentRestoreHistoryApiTest.restorePersistsInBothHistories`: заплановано варіанти без коментаря та з Unicode/багаторядковим коментарем; один запис в обох історіях, повторний GET, збережене списання й незмінна контрольна одиниця.
- AC-01 → TC-EQRH-API-002 → `repeatedCyclesPreserveHistory`: заплановано два послідовні цикли списання/повернення.
- AC-02 → TC-EQRH-UI-001 → `EquipmentRestoreHistoryUiTest.restoreVisibleAfterReopen`: заплановано реальні UI-дії скасування/підтвердження, відображення запису в деталях та Історії операцій до/після reload, скріншоти.
- AC-03 → TC-EQRH-API-003 → `anonymousRestoreCannotMutate`: заплановано відхилення неавторизованого запиту без зміни стану/історії.
- AC-03 → TC-EQRH-API-004 → `restoreDoesNotLeakAcrossLocations`: заплановано історію робочої/батьківської/контрольної локацій та незмінну сусідню одиницю.
- AC-03 → TC-EQRH-API-005 → `concurrentRestoreHasOneTransition`: заплановано два запити зі спільного RETIRED snapshot, barrier, часові інтервали та рівно один перехід. Клієнтське перекриття не доводить перекриття транзакцій БД.

Суміжна регресія: збереження WRITE_OFF, повторні цикли, незмінність попередньої історії та сусідніх сутностей. Повна ERP-регресія й інші авторизовані бізнес-ролі поза цим прогоном.

## Код SUT

Для обох репозиторіїв виконано `git fetch origin`. Checkout залишено на `codex/planerka`: робочі дерева містять чужі незбережені зміни, тому умови безпечного переходу на develop не виконані.

- `tk`: HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; remote `origin/develop` `b5aa68e3d9407377750db914e78c6d7af2141a2a`; локальна develop: 0 власних / 16 відсутніх комітів. Контракт прочитано через `git show origin/develop:...EquipmentHistoryService.java`: RETIRED → AVAILABLE записує ADDED з `equipment.history.restored`.
- `tk-ui`: HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; remote `origin/develop` `89b17bb131ee24e541f16bdce28b14fba76e9e3c`; локальна develop: 0 власних / 13 відсутніх комітів. `EquipmentDetailDialog` надсилає `{status: AVAILABLE, comment}` через `equipmentApi.setStatus`.

Свіжість локальних checkout не підтверджена; прочитано свіжі remote blobs. Локальний/remote код не є доказом розгортання.

## Прогони та TCM

- Перший feature suite: `equipment-restore-history-dev-20261029-02`: **0 PASS, 0 FAIL, 7 SKIP тестових виконань; 14 configuration failures** (7 setup + 7 cleanup). Причина: sandbox DNS `net::ERR_NAME_NOT_RESOLVED` під час OAuth login. Surefire агрегує configuration failures інакше (`Tests run: 11, Failures: 4, Skipped: 7`); продуктову оцінку за цим запуском не робимо. [Фактичні результати](equipment-restore-history-dev-20261029-02-summary.json), [докази](equipment-restore-history-dev-20261029-02-evidence/attachments.json). Усі 7 cleanup attachments мають `locations=[]; items=[]; historical sends=[]`: ERP-дані не створилися; cleanup GET моделей також заблокував DNS.
- Повторний feature suite: `equipment-restore-history-dev-20261029-1142`: **6 PASS, 1 FAIL, 0 SKIP, 0 configuration failures**. Використано скомпільовані `classes`/`test-classes` першого запуску й `mvn -o surefire:test -Denv=dev -Dsuite=equipment-restore-history` з окремими output/Allure директоріями; suite listeners завантажені, автоматична публікація вимкнена для контрольованої синхронізації обох TCM. [Результати](equipment-restore-history-dev-20261029-1142-summary.json), [TestNG](equipment-restore-history-dev-20261029-1142-evidence/testng-results.xml), [індекс 87 вкладень](equipment-restore-history-dev-20261029-1142-evidence/attachments.json).
- Framework: `equipment-restore-history-framework-20261029-1137`: **145 PASS, 0 FAIL, 0 SKIP, 0 configuration failures**. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [TestNG](equipment-restore-history-framework-20261029-1137-testng.xml). Окрема директорія уникає конфлікту з уже зайнятим `framework-20261029-02`.
- Production TCM: `http://tcm.lab`, project 1, feature DB ID 191. Прочитано та оновлено наявну вимогу й усі 6 кейсів; без нових дублів.
- Local MCP налаштований на `localhost:8100`, тому не використаний для змін. Через прямий AI API `http://localhost:18100` синхронізовано й повторно прочитано вимогу, 3 AC та 6 кейсів; feature DB ID 186.
- Cleanup feature-прогону: усі 7 hooks PASS, 7 attachments з `errors=0`. Власні 28 локацій архівовані з GET `active=false`; 12 одиниць обладнання прибрано разом із власними надходженнями; моделі архівовані після перевірки `equipmentCount=0`; співробітники й категорії видалені. Чужі дані не прибиралися; suite sweep вимкнений.
- Sandbox-запуск збережено окремо: production [прогін 294](http://tcm.lab/test-runs/294), local [прогін 355](http://localhost:18100/test-runs/355): по 6 кейсів SKIPPED, TC-EQRH-API-001 агрегує два параметри. Причини DNS передано; повторний readback підтверджує статуси. Історію попередніх прогонів збережено.

## Фактичне покриття AC

- **AC-01 — PASS:** TC-EQRH-API-001, `restorePersistsInBothHistories` — 2 параметри PASS (без коментаря та з Unicode/переносом рядка); TC-EQRH-API-002, `repeatedCyclesPreserveHistory` — PASS. Повторні GET підтвердили один запис повернення для кожного послідовного переходу, збереження списання й попередньої історії. Докази API-історій прив'язані до методів в індексі вкладень.
- **AC-02 — PASS:** TC-EQRH-UI-001, `restoreVisibleAfterReopen` — PASS: реальні скасування/підтвердження, історія деталей і загальний журнал до/після reload. [Деталі після reload](equipment-restore-history-dev-20261029-1142-evidence/e1d13479-00fe-479a-804f-e29b86137a1c-attachment.png), [загальний журнал після reload](equipment-restore-history-dev-20261029-1142-evidence/99c905a4-d1e1-4bfa-8bad-9e032fc8c6ac-attachment.png). Повідомлення ідентифікує повернення, внутрішній код ADDED/підпис «Додано» допустимий за контрактом, окремий код операції вимогою не заданий.
- **AC-03 — FAIL у конкурентній частині:** TC-EQRH-API-003, `anonymousRestoreCannotMutate` — PASS; TC-EQRH-API-004, `restoreDoesNotLeakAcrossLocations` — PASS; TC-EQRH-API-005, `concurrentRestoreHasOneTransition` — FAIL, див. дефект нижче. Стан AVAILABLE та контрольна одиниця незмінна підтверджені; інваріант одного запису порушено.

## Виявлений дефект

**Назва:** конкурентне повернення однієї одиниці зі списання дублює історію.

1. Створити власну одиницю, перевести в RETIRED; зберегти snapshot обох історій.
2. З прогрітою авторизацією запустити через barrier два `PUT /api/v1/equipment/2625/status` з `{status: AVAILABLE, comment: "eqcomment-908285e6"}`.
3. Повторно GET історії одиниці та Історії операцій локації 6505.

**Expected:** рівно один новий запис повернення в кожній історії, незалежно від успішного no-op або контрольованої відмови другого запиту.

**Actual:** 200/200; історія одиниці збільшилася з 2 до 4 записів, локації — з 3 до 5. Два однакові повідомлення повернення мають час `2026-10-29T09:42:09.675Z` та `.685Z`. Запити перекривалися на 387.655 мс.

**Вплив:** один фактичний перехід стану виглядає як два повернення в аудиті обладнання. Це доведений дефект інваріанта історії; перекриття транзакцій БД окремо не вимірювалося.

Докази: [час/статуси запитів](equipment-restore-history-dev-20261029-1142-evidence/e6ac2074-23f2-4259-b066-1e3afaaed0ae-attachment.txt), [історія одиниці після](equipment-restore-history-dev-20261029-1142-evidence/b7cfb256-7085-4dbd-b0d2-7cf49378aa60-attachment.json), [історія локації після](equipment-restore-history-dev-20261029-1142-evidence/74193df5-2f50-4bd8-85f7-9313897552ee-attachment.json). Assert не змінено; в `@Description` додано відомий дефект. SUT не виправлявся. Повторів того самого конкурентного збою для отримання PASS не виконували.

## Фінальна синхронізація TCM

- Production: [вимога/AC](http://tcm.lab/projects/1?feature=191), [кейс дефекту](http://tcm.lab/test-cases/by-test-id/TC-EQRH-API-005), [прогін 295](http://tcm.lab/test-runs/295): 5 PASS / 1 FAIL кейсів. [Readback](equipment-restore-history-retest-1137-final-tcm-prod.json).
- Local: [вимога/AC](http://localhost:18100/projects/1?feature=186), [кейс дефекту](http://localhost:18100/test-cases/by-test-id/TC-EQRH-API-005), [прогін 356](http://localhost:18100/test-runs/356): 5 PASS / 1 FAIL кейсів. [Readback](equipment-restore-history-retest-1137-final-tcm-local.json).
- TC-EQRH-API-001 має два TestNG-виконання, тому 7 виконань відповідають 6 TCM-кейсам. В обох TCM збережено примітку про дефект без зміни Expected; фактичні статуси повторно прочитані.

Після додавання опису дефекту повторна компіляція framework була тимчасово заблокована стороннім `FlatCategoryFiltersUiTest`: під час компіляції ще не був доступний його `FlatCategoryFilterPage`. [Лог](equipment-restore-history-framework-20261029-1144-compile-blocked.log). Файл з'явився; фінальна перевірка повторена після зміни цієї умови: **145 PASS, 0 FAIL, 0 SKIP, 0 configuration failures**, completeness PASS. [Фінальний TestNG](equipment-restore-history-framework-20261029-1146-final-testng.xml), [лог](equipment-restore-history-framework-20261029-1146-final-maven.log).

## Підсумковий статус

Роботу агента завершено в заявленому scope, виявлено дефект продукту. AC-01 і AC-02 PASS; AC-03 FAIL лише за інваріантом конкурентного повернення. Фічу не оцінено як повністю успішну. Усі заплановані перевірки виконані, докази збережені, cleanup підтверджений, production/local TCM синхронізовані та повторно прочитані. [Остаточний readback local вимоги/кейсів](equipment-restore-history-retest-1137-local-final-readback.json). Продуктовий код не змінювався; тест залишає очікування одного запису й FAIL на дублі.

Тести: [API](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentRestoreHistoryApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/EquipmentRestoreHistoryUiTest.java). Повна ERP-регресія та широка матриця авторизованих бізнес-ролей не виконувалися; це межі заявленого scope, не приховані PASS.
