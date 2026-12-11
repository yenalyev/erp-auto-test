# CPMA-1066: суміжна регресія несерійних виробів

Дата: 2026-10-29, Europe/Kyiv. ERP **dev**: https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server. Продуктовий код і БД не змінювалися.

## Висновок

Цикл запланованих нижче перевірок завершено; **виявлено один дефект продукту у двох сценаріях**. Останні результати за 25 унікальними сценаріями: **23 PASS / 2 FAIL / 0 SKIP**. Нові суміжні сценарії: 18 API PASS, 2 API FAIL, 3 UI PASS; додатково пройшли дві попередні UI-регресії створення та видачі NSP. Це агрегат останніх виконань, а не окремий вигаданий прогін.

Framework на останньому коді: **145 PASS / 0 FAIL / 0 SKIP**, включно з RegressionSuiteCompletenessTest. [TestNG framework](nsp-adjacent-framework-last-code-testng.xml). [Індекс останніх статусів із джерелом кожного](nsp-adjacent-latest-result-index.json).

Перевірявся справжній результат POST несерійного виробництва з resource.nonSeries=true та власним UUID партії. Кожен сценарій створює динамічні A/B/C, власні raw/product; немає fixed storage IDs чи OWNER_1. Очікування включають точні кількості, партії, повторні GET та незмінність релевантної сировини/контрольних сутностей.

## Контракт

Користувач 2026-10-29 погодив: опис можна змінювати після часткового переміщення або браку; NSP можна використати як сировину іншого NSP; nonSeries заборонені у входах, виходах і альтернативах техкарт та у виходах виробничих замовлень. Очікування не переписувалися під відповіді ERP.

Збережено попередні погодження: відсутні статуси виробництва; два дні керівника рахуються від початку; контрольований 409 одночасних сумісних видач допускає безпечний повтор після GET. Суміжні джерела: REQ-DEF-006, REQ-EDIT_REL-007, REQ-WMS-003 AC-21–23, REQ-WMS-012. [Оновлений контракт](../../../docs/REQ-NSP-ADJACENT.md).

## AC → TC → автотест → результат

API-методи: [NonSeriesAdjacentApiTest](../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesAdjacentApiTest.java). UI-методи: [NonSeriesTransferUiTest](../../../src/test/java/com/erp/tests/ui/NonSeriesTransferUiTest.java).

| AC | TC | Метод | Останній результат |
|---|---|---|---|
| AC-14 | TC-NSP-ADJ-API-001 | storageDefectEditAndCancelRestoreOriginalBatch | PASS; [докази](nsp-adjacent-defect-retest-20261029-results.json) |
| AC-14 | TC-NSP-ADJ-API-002 | receivedDefectWriteOffAndReversalPreserveConservation | PASS; [докази](nsp-adjacent-defect-retest-20261029-results.json) |
| AC-14 | TC-NSP-ADJ-API-003 | relocationDefectRequiresActualReceipt | PASS; [докази](nsp-adjacent-defect-retest-20261029-results.json) |
| AC-14 | TC-NSP-ADJ-API-004 | unrelatedBatchCannotCoverDepletedRelocation | PASS; [докази](nsp-adjacent-defect-retest-20261029-results.json) |
| AC-15 | TC-NSP-ADJ-API-005 | editingInTransitQuantityUsesOnlyDeltaAndSameBatch | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-15 | TC-NSP-ADJ-API-006 | mixedSendCanReplaceBatchAndResourceWithoutDoubleTaking | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-15 | TC-NSP-ADJ-API-007 | redirectAndStaleEditAfterReceiptPreserveSettledDelivery | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-16 | TC-NSP-ADJ-API-008 | staleInventoryCannotRestoreIssuedNonSeriesOutput | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-16 | TC-NSP-ADJ-API-009 | receivedNonSeriesOutputCannotBeDeletedByStaleInventoryRow | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-15 | TC-NSP-ADJ-API-010 | concurrentDefectAndSendCannotSpendSameOutputTwice | PASS; [докази](nsp-adjacent-defect-retest-20261029-results.json) |
| AC-15 | TC-NSP-ADJ-API-011 | concurrentReceiveAndEditKeepOneCoherentFinalQuantity | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-17 | TC-NSP-ADJ-API-012 | batchInspectorShowsNonSeriesProvenanceAndActualIngredients | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-18 | TC-NSP-ADJ-API-013 | descriptionRemainsEditableAfterPartialTransfer | FAIL; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-18 | TC-NSP-ADJ-API-014 | descriptionRemainsEditableAfterDefect | FAIL; [докази](nsp-adjacent-defect-retest-20261029-results.json) |
| AC-19 | TC-NSP-ADJ-API-015 | nestedNonSeriesProductionUsesActualBatchAndTracesRawRecipe | PASS; [докази](nsp-adjacent-viewer-retest-20261029-results.json) |
| AC-20 | TC-NSP-ADJ-API-016 | serialMapsAndProductionOrdersRejectNonSeriesResources | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-20 | TC-NSP-ADJ-API-017 | resourceKindFiltersSeparateNonSeriesAndRegularProducts | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-17 | TC-NSP-ADJ-API-018 | resourceViewerScalesExactRecipesWithoutMixingSiblingBatches | PASS; [докази](nsp-adjacent-viewer-retest-20261029-results.json) |
| AC-09 | TC-NSP-ADJ-API-019 | productionExcelPreservesOriginalOutputAndUsageAfterMovement | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-10 | TC-NSP-ADJ-API-020 | limitedResourceScopesGainOutputOnlyAtProducerAndReceiver | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-15 | TC-NSP-ADJ-UI-001 | editingNonSeriesSendKeepsSelectedRowAcrossKindToggle | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-14 | TC-NSP-ADJ-UI-002 | receivedNonSeriesProductCanBeDefectedThroughRealForm | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |
| AC-17 | TC-NSP-ADJ-UI-003 | batchInspectorRendersNonSeriesProductionAndIngredients | PASS; [докази](nsp-adjacent-verified-20261029-results.json) |

AC-14: складський брак 2→3→скасування; брак після приймання, списання 1 з браку 2, блокування edit/delete зі списаннями й відновлення початкового UUID. До приймання брак відхиляється; інша достатня партія не заміщує витрачену доставлену.

AC-15: GET snapshot без змін,6→4→7, empty/overdraw, змішані raw+NSP, заміна партії, перенаправлення B→C, незмінний відправник, stale edit після приймання, дві гонки та справжній UI-перемикач типу. AC-16: stale inventory після видачі й tombstone після додаткового приймання повертають 412 з актуальним snapshot/modifiedResourceIds; stock/history не змінюються, процес OPEN; після прийняття актуального залишку виданий продукт не відновлюється.

AC-17/19: інспектор показує actual ingredients, UUID, рух і залишки; вкладене NSP простежується до raw; різні рецепти партій raw 2/raw5 дають у viewer 8 і 5, total 13. Для ручного входу вкладеного NSP увімкнено batch selection на власній A. Viewer отримує явну senderIds=A, оскільки типовий scope звіту — цукерня.

AC-20: list/autocomplete default/false/true/includeNonSeries та direct API заборони в серійних техкартах/замовленнях. Додаткові AC-09/10: XLSX після передачі зберігає вироблено 10 і використано 20 без колонки статусу; RESOURCES scope відкриває продукт виробнику/отримувачу, не контрольній C. Попередні TC-NSP-MOVE-UI-001/002 — PASS у широкому прогоні.

## Дефект P2: опис NSP блокується після використання частини результату

TC-NSP-ADJ-API-013/014 залишаються ACTIVE і FAIL з очікуванням 200. Втрати запасів не виявлено.

1. Створити NSP 10 на A, usage raw 2/одиницю; зберегти GET snapshot.
2. Варіант A: передати й прийняти 4 на B. Варіант B: створити STORAGE defect 2 з UUID продукту через штатний multipart endpoint.
3. PUT виробництва: той самий продукт, кількість, дати й usage; змінити лише description.

**Expected:** 200, опис збережено; UUID, stock, сировина й брак незмінні.
**Actual:** 400: «Неможливо відмінити виробництво — продукт … вже було частково або повністю використано з цієї партії». Опис не змінюється. Повторні GET підтвердили незмінність stock та UUID.

API-013: [широкий прогін](nsp-adjacent-verified-20261029-results.json), production 1193/A6363, batch 98bfc3db-7257-4fd5-bfd3-f027508550f6; good A=6/B=4, raw=80. API-014: [ретест браку](nsp-adjacent-defect-retest-20261029-results.json), production 1234/A6403, batch c6f9859a-890a-4889-aabc-5663029bed4c; good A=8/B=0, defect 2, raw=80. HTTP request/response й before/after stock скопійовані в evidence-каталоги за посиланнями у JSON. Дані прибрані після перевірки.

У прочитаному коді NonSeriesProductionFacade.update безумовно виконує повний rollback перед merge; rollbackProductBatch вимагає всю початкову кількість у вихідній партії. Це пояснює блокування незалежного опису. [Backend update:104 на прочитаній ревізії](https://gitlab.com/epicsilence7/tk/-/blob/f77f09c9888d0d1e12d22f52bf8f90b22bc9d3d4/src/main/java/org/pm/tk/facade/NonSeriesProductionFacade.java#L104). Продуктовий код не виправлявся, зовнішній issue не створювався.

## Історія фактичних виконань

| Прогін | PASS / FAIL / SKIP | Configuration failures | Причини |
|---|---|---|---|
| [initial](nsp-adjacent-initial-20261029-results.json) |5 /7 /8|1|Власні тестові помилки й dev502/503|
| [UI initial](nsp-adjacent-ui-20261029-results.json) |0 /1 /4|1|Недоступність dev при setup/cleanup|
| [широкий API+UI](nsp-adjacent-verified-20261029-results.json) |16 /9 /0|0|1 продуктовий FAIL,6 через транспорт браку,2 через sender scope viewer|
| [брак, виправлений транспорт](nsp-adjacent-defect-retest-20261029-results.json) |5 /1 /0|0|Продуктовий FAIL зміни опису після браку|
| [viewer, явний sender](nsp-adjacent-viewer-retest-20261029-results.json) |2 /0 /0|0|Вкладений і розділений фактичний рецепт підтверджені|

Власні помилки виправлено: batches=null звичайного рядка замінено на клієнтський []; прибрано зайве origin; POST/PUT браку переведено на executeDefectCreate/Update з multipart; для ручного входу ввімкнено batch selection; viewer отримує явну senderIds=A. Історичні 500 цих API-викликів не оголошуються дефектами продукту. Фінальні висновки спираються на відповідні ретести.

## Перегони та cleanup

Прогріта авторизація, payload зі спільного snapshot, latch і перевірка перекриття монотонних інтервалів. У фінальній гонці defect 7/send 7:409/200, stock A=3; у edit/accept:409/200, узгоджена завершена видача. Приймання після lock conflict має лише один контрольований GET/повтор. Клієнтські інтервали не доводять overlap транзакцій БД. Кожен успіх tracked до assert.

Це продовження створило **136 власних локацій і 92 ресурси**. Для 132/90 збережено GET active=false у штатному cleanup, решту 4/2 підтверджено recovery після503. Залишки обнулено після скасування залежних операцій зі збереженням оригінальних партій. [Зведений доказ](nsp-adjacent-cleanup-proof.json), [recovery](nsp-adjacent-interrupted-cleanup-recovery.md). Sweep чужих даних вимкнений. FINISHED/RETURNED переміщення залишені як незмінна аудитна історія.

Історичні production 1119/receipt 26936 з циклу 2026-10-28 не змінювалися цим продовженням і залишаються раніше задокументованим боргом. Їх не включено в твердження про cleanup нових даних.

## Ревізії та deployment

Обидва git fetch origin успішні. Через dirty trees checkout/merge не виконувалися; код читався через git show origin/develop.

- tk: codex/planerka; HEAD6a68b563ff5365ac38b79e34ad2c56f1e898ae7b;67 dirty entries. Прочитано origin/develop=f77f09c9888d0d1e12d22f52bf8f90b22bc9d3d4; develop0 локальних/14 віддалених комітів.
- tk-ui: codex/planerka; HEAD06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9;51 dirty entries. Прочитано origin/develop=89b17bb131ee24e541f16bdce28b14fba76e9e3c; develop0/13.

Deployment SHA не встановлено. Локальний код не є доказом deployment. Dev після 502/503 двічі повернув штатний 401 без авторизації; авторизовані ретести завершилися.

## TCM та код

Оновлено AC-14–20 і 23 нові автоматизовані кейси з @TestCaseId. Клас у regression.xml, non-series-production.xml, non-series-transfer.xml. API/UI automation IDs відповідають виконуваному коду. Діагностичний -Test у підтримуваному runner не завантажує suite listeners, тому результати синхронізовано явно з незмінними remoteRunId.

- Production: [REQ-NON-SER-MAN, AC і кейси](http://tcm.lab/projects/1?feature=32), [API-001](http://tcm.lab/test-cases/2314), [API-013 FAIL](http://tcm.lab/test-cases/2326), [UI-001](http://tcm.lab/test-cases/2334). Історія: [283](http://tcm.lab/test-runs/283), [284](http://tcm.lab/test-runs/284), [289 широкий](http://tcm.lab/test-runs/289), [287 брак](http://tcm.lab/test-runs/287), [288 viewer](http://tcm.lab/test-runs/288). [Readback 25 актуальних статусів і 5 прогонів](nsp-adjacent-production-final-verified.json).
- Local: [REQ-NON-SER-MAN, AC і кейси](http://localhost:18100/projects/1?feature=32). Історія: [341](http://localhost:18100/test-runs/341), [342](http://localhost:18100/test-runs/342), [350 широкий](http://localhost:18100/test-runs/350), [351 брак](http://localhost:18100/test-runs/351), [352 viewer](http://localhost:18100/test-runs/352). [Readback](nsp-adjacent-local-tcm.json).

Повторним читанням перевірені документація, AC, 23 нові кейси та 25 останніх статусів; усі 5 фактичних прогонів мають environment=dev в обох TCM. Історичні FAIL/SKIP збережені без дублів.

Код підготовки й cleanup: [NonSeriesAdjacentFixture](../../../src/main/java/com/erp/fixtures/NonSeriesAdjacentFixture.java), [NonSeriesTransferFixture](../../../src/main/java/com/erp/fixtures/NonSeriesTransferFixture.java). Повторний запуск: scripts/run_non_series_transfer_dev.ps1 або mvn test -Denv=dev -Dsuite=non-series-transfer.

## Неперевірені частини

Повна ERP-регресія; міграція всіх старих status-based fixtures/кейсів; pre-migration legacy записи; DOCX накладні й повна category-фільтрація CPMA-1083; повна рольова матриця браку/редагування/інспектора; UI-діалог узгодження інвентаризаційного конфлікту; metadata крім опису. API інвентаризації не оголошується PASS усіх UI вимог REQ-WMS-003.

Завершено саме наведений цикл із дефектом; фіча не оголошується повністю перевіреною поза цим scope.

