# Докази прогонів CPMA-1235

## eq-ah-dev-20261130-r1

PASS 3, FAIL 1, SKIP 0. Конфігураційні збої або пропуски — 0.

- `assignmentAndReturnShareOneHistory` — **PASS**, 9287 мс.
- `concurrentReturnCreatesOneHistoryEvent` — **PASS**, 8113 мс.
- `operationsEquipmentTabShowsAssignmentAndReturn` — **PASS**, 3481 мс.
- `unitDialogShowsOneHistoryTable` — **FAIL**, 35281 мс.
  Timeout 30000ms exceeded

- Equipment comments cleanup — `marker=eqcomment-c55b4804; locations=[14078, 14079, 14080, 14081]; items=[3237]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-04a1291e; locations=[14074, 14075, 14076, 14077]; items=[3236]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-e44dcfa3; locations=[14070, 14071, 14072, 14073]; items=[3234, 3235]; historical sends=[]; errors=0`.
- TC-EQ-AH-UI-002 — вкладка Обладнання. [eq-ah-dev-20261130-r1-208778c9-b79b-4760-a0c7-b4c3236470db-attachment.png](eq-ah-dev-20261130-r1-208778c9-b79b-4760-a0c7-b4c3236470db-attachment.png)
- Assignment return overlap — `[ReturnAttempt[note=eqcomment-e44dcfa3 A, status=400, started=10541736816100, finished=10542066391600], ReturnAttempt[note=eqcomment-e44dcfa3 B, status=200, started=10541736788800, finished=10542033288200]]`.
- Equipment comments cleanup — `marker=eqcomment-e53d6c12; locations=[14066, 14067, 14068, 14069]; items=[3232, 3233]; historical sends=[]; errors=0`.

## eq-ah-dev-20261130-r2

PASS 4, FAIL 0, SKIP 0. Конфігураційні збої або пропуски — 0.

- `assignmentAndReturnShareOneHistory` — **PASS**, 7464 мс.
- `concurrentReturnCreatesOneHistoryEvent` — **PASS**, 6929 мс.
- `operationsEquipmentTabShowsAssignmentAndReturn` — **PASS**, 3879 мс.
- `unitDialogShowsOneHistoryTable` — **PASS**, 8867 мс.

- TC-EQ-AH-UI-001 — картка обладнання після перезавантаження. [eq-ah-dev-20261130-r2-c06d1144-c67b-42fd-a426-72bc54345763-attachment.png](eq-ah-dev-20261130-r2-c06d1144-c67b-42fd-a426-72bc54345763-attachment.png)
- Assignment return overlap — `[ReturnAttempt[note=eqcomment-fee31a54 A, status=200, started=10856064397500, finished=10856292418100], ReturnAttempt[note=eqcomment-fee31a54 B, status=400, started=10856064370900, finished=10856361159300]]`.
- TC-EQ-AH-UI-002 — вкладка Обладнання. [eq-ah-dev-20261130-r2-5893aac3-95d9-4842-a5e0-21b5df4ffd28-attachment.png](eq-ah-dev-20261130-r2-5893aac3-95d9-4842-a5e0-21b5df4ffd28-attachment.png)
- Equipment comments cleanup — `marker=eqcomment-09a8214a; locations=[14099, 14100, 14101, 14102]; items=[3247, 3248]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-a82b4b08; locations=[14107, 14108, 14109, 14110]; items=[3251]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-3ebbc945; locations=[14111, 14112, 14113, 14114]; items=[3252]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-fee31a54; locations=[14103, 14104, 14105, 14106]; items=[3249, 3250]; historical sends=[]; errors=0`.

## eq-ah-adjacent-20261130

PASS 0, FAIL 4, SKIP 0. Конфігураційні збої або пропуски — 0.

- `operationCommentAppearsInBothHistories (ADDED, Додано)` — **FAIL**, 25138 мс.
  Multiple Failures (6 failures)
- `operationCommentAppearsInBothHistories (ASSIGNED, Закріплено)` — **FAIL**, 4225 мс.
  com/erp/models/request/EquipmentAssignmentRequest$EquipmentAssignmentRequestBuilder
- `operationCommentAppearsInBothHistories (RETURNED, Повернено)` — **FAIL**, 1887 мс.
  com/erp/models/request/EquipmentAssignmentRequest$EquipmentAssignmentRequestBuilder
- `equipmentReaderNeedsHistoryRoutePermission` — **FAIL**, 426 мс.

- Equipment comments cleanup — `marker=eqcomment-a5bc2aa1; locations=[14086, 14087, 14088, 14089]; items=[3240, 3241]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-eeff1363; locations=[14090, 14091, 14092, 14093]; items=[3242, 3243]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-f0ec5fc8; locations=[14082, 14083, 14084, 14085]; items=[3238, 3239]; historical sends=[]; errors=0`.

## eq-ah-adjacent-20261130-r2

PASS 3, FAIL 0, SKIP 0. Конфігураційні збої або пропуски — 0.

- `operationCommentAppearsInBothHistories (ASSIGNED, Закріплено)` — **PASS**, 24618 мс.
- `operationCommentAppearsInBothHistories (RETURNED, Повернено)` — **PASS**, 21018 мс.
- `adminEquipmentHistoryFollowsLiveWorkspaceChanges` — **PASS**, 11745 мс.

- Equipment comments cleanup — `marker=eqcomment-b50d39fd; locations=[14115, 14116, 14117, 14118]; items=[3253, 3254]; historical sends=[]; errors=0`.
- Equipment comments cleanup — `marker=eqcomment-193f97d0; locations=[14119, 14120, 14121, 14122]; items=[3255, 3256]; historical sends=[]; errors=0`.

## eq-ah-framework-20261130-r2

PASS 190, FAIL 0, SKIP 0. Конфігураційні збої або пропуски — 0.

- `allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**, 165 мс.

