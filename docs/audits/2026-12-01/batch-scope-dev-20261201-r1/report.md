# Попартійний облік у батьківській локації

> **Уточнення контракту від 01.12.2026.** Користувач підтвердив, що для невиробничої батьківської локації вікно лише підтверджує каскад, а звичайна дочірня локація без виробництва зберігає FIFO. Два FAIL нижче відображають попередню інтерпретацію вимог. Початкові результати TestNG і TCM збережено для історії. [Ретест після уточнення](../batch-scope-dev-20261201-r2/report.md)

Початковий прогін завершено 01.12.2026 о 12:10 за Києвом. Випробувано активні локації на ERP dev. [ERP dev](https://dev.cukerochka.sbs)

## Прогони

- `manual-input-batches` на ERP dev — **36 PASS, 2 FAIL, 0 SKIP**, без конфігураційних помилок. Нові кейси — 6 PASS, 2 FAIL. Суміжна регресія ручного вибору партії — 30 PASS. TestNG і Allure узгоджуються за статусами нових кейсів. [Звіт TestNG](dev-testng.xml)
- `framework` — **190 PASS, 0 FAIL, 0 SKIP**, включно з `RegressionSuiteCompletenessTest`. [Звіт TestNG](framework-testng.xml)

## Покриття вимог за початковими очікуваннями

- **AC-06 · частково виконано.** `TC-MIB-SCOPE-UI-001` → `modalDefaultsToCascadeForBothSwitchDirections` → PASS. Виробнича батьківська локація показала дві опції при ввімкненні й вимкненні, з каскадом за замовчуванням. Після «Скасувати» GET підтвердив попередній режим. `TC-MIB-SCOPE-UI-003` → `ordinaryParentAlsoOffersBothScopes` → FAIL. Для локації без виробництва у вікні немає опцій. [Виробнича локація](evidence/TC-MIB-SCOPE-UI-001-02.png) · [Невиробнича локація](evidence/TC-MIB-SCOPE-UI-003-02.png)
- **AC-07 · частково виконано.** `TC-MIB-SCOPE-API-001` → `cascadeSetsAndClearsNestedLocationsOnly` → PASS. Виробничі нащадки до рівня внучатої локації змінили режим. Екіпаж, точка вильоту, контрольна локація та інший ресурс зберегли свій режим. `TC-MIB-SCOPE-API-003` → `cascadeAlsoEnablesOrdinaryNonProducingChild` → FAIL. Звичайна активна дочірня локація залишилась у FIFO. [Зчитування каскаду](evidence/TC-MIB-SCOPE-API-001-01.md) · [API-падіння](dev-testng.xml)
- **AC-07 · права й конкурентність.** `TC-MIB-SCOPE-API-004` → `locationHeadCanCascadeOnlyWithinAssignedBranch` → PASS. Для чужої гілки отримано HTTP 403, зі збереженням режиму. Для призначеної гілки зміна застосувалась до батьківської та дочірньої. `TC-MIB-SCOPE-API-005` → `concurrentCascadesKeepAConsistentSubtree` → PASS. Одна пара одночасних ввімкнень і три пари протилежних запитів завершились HTTP 200, із єдиним режимом у піддереві та збереженням контролю. Виміряне перекриття стосується клієнтських HTTP-запитів. [Права](evidence/TC-MIB-SCOPE-API-004-02.md) · [Одночасні запити](evidence/TC-MIB-SCOPE-API-005-04.md) · [Зчитування стану](evidence/TC-MIB-SCOPE-API-005-05.md)
- **AC-08 · виконано для виробничої батьківської локації.** `TC-MIB-SCOPE-API-002` → `onlyThisLocationPreservesMixedDescendantSettings` → PASS. `TC-MIB-SCOPE-UI-002` → `onlyThisLocationPersistsAndLeavesChildrenIndependent` → PASS. UI відправив `includeChildren=false` в обох напрямках, GET підтвердив зміну лише на батьківській. Для невиробничої батьківської локації UI пропонував лише каскад. [Вибір у вікні](evidence/TC-MIB-SCOPE-UI-002-02.png) · [Зчитування стану](evidence/TC-MIB-SCOPE-API-002-02.md)

[Вимога](../../../REQ-MANUAL_RESOURCE_BATCH_ACCOUNTING.md#попартійний-облік-у-батьківській-локації) · [Кейси](../../../MANUAL_RESOURCE_BATCH_ACCOUNTING_TEST_CASES.md#батьківська-локація) · [Автотести API](../../../../src/test/java/com/erp/tests/functional/resource/ResourceBatchScopeApiTest.java) · [Автотести UI](../../../../src/test/java/com/erp/tests/ui/ResourceBatchScopeUiTest.java)

## Падіння за початковими очікуваннями

### На невиробничій батьківській локації відсутній вибір області

1. На сторінці «Ресурси» у бічній панелі вибрати активну батьківську локацію без виробництва, яка має виробничого нащадка.
2. Натиснути «Обліковувати попартійно» для ресурсу у FIFO.

Очікувано модальне вікно показує дві опції з каскадом за замовчуванням. Фактично вікно пропонує застосування до всіх дочірніх виробничих локацій і містить 0 опцій вибору. Користувач не може застосувати зміни лише до вибраної локації. [Скриншот](evidence/TC-MIB-SCOPE-UI-003-02.png) · [Кейс у production TCM](http://tcm.local/test-cases/2589) · [Кейс у stage TCM](http://localhost:18100/test-cases/1336)

### Каскад пропускає звичайну активну дочірню локацію без виробництва

1. Для виробничої батьківської локації з виробничою гілкою та звичайною дочірньою локацією увімкнути попартійний облік із каскадом.
2. Повторно зчитати список ресурсів у попартійному режимі на обох гілках.

Очікувано цільовий ресурс є в списках обох гілок. Фактично ресурс `15885` є на виробничій внучатій локації, а GET для звичайної дочірньої `14138` повернув `[]`. У цій гілці каскадний режим для ресурсу не набуває чинності. [Асерт і час виконання](dev-testng.xml) · [Кейс у production TCM](http://tcm.local/test-cases/2592) · [Кейс у stage TCM](http://localhost:18100/test-cases/1339)

## Ревізії SUT

- Backend. `git fetch forgejo` успішно оновив `forgejo/develop` до `c3d692a98e42a92dcd46e42858b9850800901901`. Фактично прочитано цю ревізію. Локальна `develop` була позаду на 336 комітів. Робоче дерево на `codex/planerka` із HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` мало локальні зміни, тому checkout залишився на поточній гілці. [Forgejo backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Frontend. `git fetch forgejo` успішно підтвердив `forgejo/develop` на `24cf9453bebe6e6e55c4d8e5505bada190598863`. Фактично прочитано цю ревізію. Локальна `develop` була позаду на 429 комітів. Робоче дерево на `codex/planerka` із HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` мало локальні зміни, тому checkout залишився на поточній гілці. [Forgejo frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)

## Очищення й TCM

- Усі 8 cleanup-хуків нових кейсів пройшли. GET-перевірки підтвердили архівацію 39 локацій і 9 ресурсів. Рольовий тест також підтвердив деактивацію створеного керівника.
- Production TCM — додано AC-06–08 до `REQ-WMS-013` і 8 кейсів. У прогоні ERP dev №435 збережено 6 PASS і 2 FAIL. Повторний GET підтвердив вимогу, зв’язки, кроки та результати. [Вимога](http://tcm.local/projects/1?feature=138) · [Кейси та результати](http://tcm.local/test-runs/435)
- Stage TCM — створено відсутню `REQ-WMS-013` з AC-06–08 і 8 кейсами. У прогоні ERP dev №132 збережено 6 PASS і 2 FAIL. Повторний GET підтвердив вимогу, зв’язки, кроки та результати. [Вимога](http://localhost:18100/projects/1?feature=119) · [Кейси та результати](http://localhost:18100/test-runs/132)
