# NSP: правка лише опису — dev, 2026-10-31, прогін01

Початковий дефект **не відтворюється на dev**: після прийнятого переміщення4 і після браку2 правка лише опису повертає200, новий опис підтверджений GET, решта даних незмінна. Підсумок погодженого API scope: **8 унікальних PASS**, framework **145 PASS**. Cleanup завершено, включно з контрольованим recovery після мережевого збою.

Робота агента **частково виконана** через недоступність production TCM; продуктову перевірку завершено. UI й окрема рольова матриця поза scope. Деталі спроб, докази та статуси синхронізації наведено нижче.

## Scope і план

Контракт користувача: NSP10 → прийняте переміщення4 або STORAGE брак2 → змінити лише опис. HTTP200, повторний GET нового опису; кількості, ресурс/партія, сировина, брак і переміщення незмінні. Середовище ERP: `https://dev.cukerochka.sbs/server`; доступ перевірено перед запуском. Роль ADMIN; власні динамічні A/B/C, ізольовані ресурси та маркер `nsp-transfer-UUID`.

- AC-18 → TC-NSP-ADJ-API-013 → `descriptionRemainsEditableAfterPartialTransfer` → **PASS**, докази нижче.
- AC-18 → TC-NSP-ADJ-API-014 → `descriptionRemainsEditableAfterDefect` → **PASS**, докази нижче.
- AC-18, суміжна регресія → TC-NSP-ADJ-API-021 → `descriptionEditReplayAndClearWithoutConsumption` → **PASS**, докази нижче.
- AC-18, сумісні перегони → TC-NSP-ADJ-API-022/023 → `concurrentDescriptionAndTransferPreserveBothChanges` / `concurrentDescriptionAndDefectPreserveBothChanges` → **PASS**, докази нижче.
- AC-14 → TC-NSP-ADJ-API-001 → складський брак create/edit/cancel → **PASS**, докази нижче.
- AC-15 → TC-NSP-ADJ-API-010 → конфліктні брак7/send7 з результату10 → **PASS**, докази нижче.
- Захист використаного результату → TC-NSP-MOVE-API-004 → зменшення/видалення після передачі7 відхиляється без змін → **PASS**, докази нижче.

Два початкові кейси існували; посилено snapshot/повторний GET та перевірку залежних записів навіть при HTTP400. Додано021–023. Обидва класи зареєстровані в regression.xml і non-series-transfer.xml / non-series-production.xml. Група `nsp-description` запускається через підтримуваний runner без одноразового XML.

Race condition релевантна: metadata PUT конкурує з витратою того самого batch. Реальні паралельні запити запускаються через barrier після прогріву авторизації; зберігаються monotonic start/end, перевіряється перекриття. Клієнтське перекриття не доводить перекриття транзакцій БД.

Не входить до цього ретесту: повна ERP-регресія, UI-навігація/вигляд, окрема рольова матриця та backdated access. Запит задає бізнес-операцію з HTTP/запасами; її перевірено API, тіло PUT звірено з актуальною формою UI. Інші AC REQ-NON-SER-MAN не оголошуються виконаними.

## Ревізії SUT

Fetch origin успішний для обох репозиторіїв. Checkout/ff-only не виконано: обидва робочі дерева містять локальні зміни. Локальні develop не мають комітів поза origin/develop (count0). Жодних продуктових змін агент не робив.

- tk: поточна гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; origin/develop `2ddb6cffd69ef39e9a6e442401bd39a0b3d5d8dd`.
- tk-ui: поточна гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; origin/develop `199cbdf99367542c2d1dbd7e76755855849a6552`.

Для контракту прочитано як локальні файли, так і свіжі версії `git show origin/develop`: NonSeriesProductionFacade.java і NonSeriesProductionFormPage.tsx. Локальний checkout застарілий; remote backend уже розділяє updateDetails/updateWithStock. Локальний код не доводить розгортання на dev.

## Перевірки та синхронізація

Підготовку вимоги AC-18 і кейсів013/014/021/022/023 у local TCM завершено з повторним читанням: [вимога](http://localhost:18100/projects/1?feature=32). Доказ: local-tcm-prepared.json. Старі результати збережено, нові ще не опубліковано.

Production TCM: два виклики MCP повернули `fetch failed`; пряме читання `http://tcm.lab` поза sandbox дало DNS `getaddrinfo failed`. Записів production не змінено. `tcm-ai` налаштований на localhost:8100, тому для local використано AI API лише на погодженому localhost:18100. Токени не виводились. Payload для повторної синхронізації: tcm-pending-payload.json.

## Історія перевірок

- Framework спроба01: помилка компіляції в новому method reference; тести не виконувалися. Виправлено `NonSeriesAdjacentFixture::ok`.
- Framework спроба02: **145 PASS, 0 FAIL, 0 SKIP**; `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` PASS. [TestNG](framework-testng.xml).
- ERP спроба01: **0 PASS, 8 FAIL, 0 SKIP**, 0 configuration failures. Усі впали в arrange через застарілий create payload без обов'язкового `productKind=STOCK`; перевірки фічі не досягнуті. Це помилка тестової fixture, а не доказ дефекту продукту. Cleanup8/8 PASS; [результати](nsp-description-dev-20261031-01-results.json), [докази](nsp-description-dev-20261031-01-evidence.md), [TCM історія402](http://localhost:18100/test-runs/402).
- Виправлено create payload і створення власного зовнішнього постачальника у NonSeriesTransferFixture; він також tracked та перевіряється GET active=false. Фіксованих ID або OWNER_1 у нових сценаріях немає. Сировина й виріб ізольовані, спільні категорія/одиниця виміру лише читаються.

- ERP спроба02: **2 PASS, 0 FAIL, 6 SKIP**, одна configuration failure `cleanupAdjacentData`: `Connection refused` на GET залишку під час cleanup. PASS: TC-NSP-MOVE-API-004 і TC-NSP-ADJ-API-010; решта сценаріїв не виконані через TestNG configuration failure. [Результати](nsp-description-dev-20261031-02-results.json), [докази](nsp-description-dev-20261031-02-evidence.md), [TCM403](http://localhost:18100/test-runs/403).
- Після відновлення dev виконано контрольований recovery лише IDs із успішних відповідей: resources6906/6907; locations7016/7017/7018/7019. Виробництво1380 й надходження27636 вже були видалені, переміщення27637 повернене. Усі власні запаси нульові; stock rows прибрано, ресурси/локації архівовано, GET підтверджує active=false. [Manifest](cleanup-recovery-manifest.json), [підтверджений cleanup](cleanup-recovered.md), [код recovery](../../../../scripts/NspDescriptionCleanup.java).
- ERP спроба03: повтор лише шести SKIP через підтримуваний runner із `-Test`; він не завантажує suite listeners, тому TCM публікується окремо з TestNG XML. Одноразового suite XML не створено.

- ERP спроба03: **6 PASS, 0 FAIL, 0 SKIP**, 0 configuration failures, cleanup6/6 PASS. [Результати](nsp-description-dev-20261031-03-results.json), [TestNG](nsp-description-dev-20261031-03-testng.xml), [докази](nsp-description-dev-20261031-03-evidence.md).

## Остаточне покриття й оцінка продукту

Унікальні останні результати погодженого scope: **8 PASS, 0 FAIL, 0 SKIP** (2 виконані у спробі02 + 6 у спробі03), [машинний підсумок](final-coverage.json). Це не один штучно об'єднаний прогін; кожна спроба збережена окремо. Історичні8 FAIL підготовки та6 SKIP мережевого збою залишаються у звітах і TCM, але не є поточним результатом AC-18.

- AC-18 → [TC013](http://localhost:18100/test-cases/2235) → `descriptionRemainsEditableAfterPartialTransfer` → **PASS**: виробництво10, прийнято4, PUT200, повторний GET нового опису; A6/B4, raw80, партії й запис переміщення незмінні.
- AC-18 → [TC014](http://localhost:18100/test-cases/2236) → `descriptionRemainsEditableAfterDefect` → **PASS**: складський брак2, PUT200, повторний GET нового опису; A8/B0, raw80, партії та повний запис браку незмінні.
- AC-18, контроль → [TC021](http://localhost:18100/test-cases/2288) → `descriptionEditReplayAndClearWithoutConsumption` → **PASS**: правка, повтор того самого PUT та порожній опис; незмінні stock/batches і решта виробництва.
- AC-18, сумісні перегони → [TC022](http://localhost:18100/test-cases/2289) / [TC023](http://localhost:18100/test-cases/2290) → відповідні конкурентні методи → **PASS**: підтверджене клієнтське перекриття, обидва200, обидві зміни збережено, точні залишки й UUID. Не доведено перекриття транзакцій БД; контрольовані прогони не є стрес-тестом.
- AC-14 → TC001 → `storageDefectEditAndCancelRestoreOriginalBatch` → **PASS**, спроба03: брак2→3→скасування, точний UUID і відновлення.
- AC-15 → TC010 → `concurrentDefectAndSendCannotSpendSameOutputTwice` → **PASS**, спроба02: один успіх, одна контрольована відмова, залишок3; cleanup після мережевого переривання відновлено окремо.
- Захист використаного результату → TC-NSP-MOVE-API-004 → `reductionAndDeletionCannotInvalidateMovedOutput` → **PASS**, спроба02: заборонене зменшення/видалення не змінює дані.

Продукт: початковий дефект **не відтворюється на dev 2026-10-31** у двох погоджених сценаріях; цільовий AC-18 підтверджено API. Точний SHA розгорнутого backend не встановлювався. Інших продуктових дефектів у виконаному scope не виявлено. UI, окрема рольова матриця й повна ERP-регресія поза цим ретестом; інші AC фічі не оголошуються повністю покритими.

## Cleanup і статус роботи агента

Cleanup завершено: спроба01 —8/8 PASS; спроба02 — підтверджений recovery точних власних ресурсів/локацій; спроба03 —6/6 PASS із GET. Історію звичайних завершених/повернених переміщень залишено за правилами API. Жодних продуктових змін або зовнішніх issues не створювали.

Статус агента: **частково виконано** лише через недоступну production TCM синхронізацію. Тестовий scope, докази, cleanup та framework завершені. Local TCM: [REQ-NON-SER-MAN / AC-18 і кейси](http://localhost:18100/projects/1?feature=32) оновлені й повторно прочитані; усі п'ять кейсів мають automation=true та правильні API automation IDs. Історія: [402 —8 FAIL підготовки](http://localhost:18100/test-runs/402), [403 —2 PASS /6 SKIP](http://localhost:18100/test-runs/403), [404 —6 PASS](http://localhost:18100/test-runs/404). Run404 environment=dev, COMPLETED, рівно6 PASS; поточні8 кейсів погодженого scope мають PASS після повторного читання. Докази: [фінальний readback](local-tcm-final.json), [суміжні кейси](local-tcm-adjacent-final-readback.json), [історія402](local-tcm-attempt01.json), [історія403](local-tcm-attempt02.json). Для завершення потрібен DNS/мережевий доступ до `http://tcm.lab` або справний MCP `tcm-ai-prod`; [доказ блокування](production-tcm-blocker.md) і payload-и збережено.

