# Ретест попартійного обліку у батьківській локації

01.12.2026 о 14:34 за Києвом ретест підтвердив уточнені AC-06–08. Два FAIL початкового прогону виникли через помилкові очікування тестів. Користувач підтвердив каскад до виробничих локацій і вікно без вибору області для невиробничої батьківської локації. Початкові результати збережено. [Початковий прогін](../batch-scope-dev-20261201-r1/report.md)

## Прогони

- `manual-input-batches` на ERP dev — **38 PASS, 0 FAIL, 0 SKIP**. Усі 8 кейсів фічі й 30 кейсів суміжної регресії пройшли. Статуси 8 кейсів узгоджуються між TestNG і Allure, конфігураційних помилок немає. [ERP dev](https://dev.cukerochka.sbs) · [Результати TestNG](dev-testng.xml)
- `framework` — **190 PASS, 0 FAIL, 0 SKIP**, включно з `RegressionSuiteCompletenessTest`. [Результати TestNG](framework-testng.xml)

## Покриття AC

- **AC-06.** `TC-MIB-SCOPE-UI-001` → `modalDefaultsToCascadeForBothSwitchDirections` → PASS. Для виробничого батька в обох напрямках є дві опції та вибраний каскад. Скасування зберігає попередній стан. `TC-MIB-SCOPE-UI-003` → `nonProducingParentConfirmsCascadeWithoutScopeChoice` → PASS. Для невиробничого батька обидва вікна лише підтверджують каскад. Фактичні PUT містять `includeChildren=true`, а повторні GET підтверджують зміну виробничих нащадків і FIFO на звичайній дочірній локації. [Виробничий батько](evidence/TC-MIB-SCOPE-UI-001-02.png) · [Невиробничий батько](evidence/TC-MIB-SCOPE-UI-003-02.png)
- **AC-07.** `TC-MIB-SCOPE-API-001` → `cascadeSetsAndClearsNestedLocationsOnly` → PASS. Каскад охопив виробничу гілку, оминув екіпаж і точку вильоту та зберіг контрольну локацію й режим іншого ресурсу. `TC-MIB-SCOPE-API-003` → `cascadeLeavesNonProducingChildInFifo` → PASS. Після ввімкнення GET повернув MANUAL лише для трьох виробничих локацій, після вимкнення всі чотири локації були у FIFO. `TC-MIB-SCOPE-API-004` → `locationHeadCanCascadeOnlyWithinAssignedBranch` → PASS. Чужа гілка повернула 403, призначена змінилась. `TC-MIB-SCOPE-API-005` → `concurrentCascadesKeepAConsistentSubtree` → PASS. Одна сумісна й три протилежні пари запитів із клієнтським перекриттям зберегли узгоджений режим піддерева. [Зчитування після ввімкнення](evidence/TC-MIB-SCOPE-API-003-02.md) · [Після вимкнення](evidence/TC-MIB-SCOPE-API-003-03.md) · [Конкурентні запити](evidence/TC-MIB-SCOPE-API-005-04.md)
- **AC-08.** `TC-MIB-SCOPE-API-002` → `onlyThisLocationPreservesMixedDescendantSettings` → PASS. `TC-MIB-SCOPE-UI-002` → `onlyThisLocationPersistsAndLeavesChildrenIndependent` → PASS. PUT із `includeChildren=false` змінив лише виробничу батьківську локацію. Повторні GET підтвердили змішані режими нащадків. [Вибір у вікні](evidence/TC-MIB-SCOPE-UI-002-02.png) · [Зчитування станів](evidence/TC-MIB-SCOPE-API-002-02.md)

[Вимога](../../../REQ-MANUAL_RESOURCE_BATCH_ACCOUNTING.md#попартійний-облік-у-батьківській-локації) · [Кейси](../../../MANUAL_RESOURCE_BATCH_ACCOUNTING_TEST_CASES.md#батьківська-локація) · [API-тести](../../../../src/test/java/com/erp/tests/functional/resource/ResourceBatchScopeApiTest.java) · [UI-тести](../../../../src/test/java/com/erp/tests/ui/ResourceBatchScopeUiTest.java)

## Очищення й TCM

- Усі 8 cleanup-хуків пройшли. GET підтвердив архівацію 40 локацій і 9 ресурсів. Рольовий кейс підтвердив деактивацію створеного керівника.
- Production TCM — прочитано після збереження AC-06–08, виправлені кейси та окремий ретест з 8 PASS. Початковий прогін №435 зберіг свої результати. [REQ-WMS-013](http://tcm.local/projects/1?feature=138) · [UI-кейс](http://tcm.local/test-cases/2589) · [API-кейс](http://tcm.local/test-cases/2592) · [Ретест №436](http://tcm.local/test-runs/436)
- Stage TCM — прочитано після збереження AC-06–08, виправлені кейси та окремий ретест з 8 PASS. Початковий прогін №132 зберіг свої результати. [REQ-WMS-013](http://localhost:18100/projects/1?feature=119) · [UI-кейс](http://localhost:18100/test-cases/1336) · [API-кейс](http://localhost:18100/test-cases/1339) · [Ретест №133](http://localhost:18100/test-runs/133)

## Ревізії SUT

Forgejo відхилив автентифікацію під час повторного `fetch` обох репозиторіїв. Для звірки прочитано refs, отримані під час початкового прогону. Обидва робочі дерева містили локальні зміни.

- Backend — робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Доступна й прочитана `forgejo/develop` — `c3d692a98e42a92dcd46e42858b9850800901901`. Локальна `develop` позаду на 336 комітів. [Forgejo backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Frontend — робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Доступна й прочитана `forgejo/develop` — `24cf9453bebe6e6e55c4d8e5505bada190598863`. Локальна `develop` позаду на 429 комітів. [Forgejo frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)
