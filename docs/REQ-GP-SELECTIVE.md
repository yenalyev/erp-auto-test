# REQ-GP-SELECTIVE — перерахунок без втрати ручних локальних планів

Джерело: запит користувача 2026-11-20. Батьківська вимога REQ-GLOBAL-PLAN. ERP dev.

Зміна техкарти повинна викликати потребу перерахувати глобальний план. Перерахунок не має безумовно переформовувати всі локальні плани: ручні додавання/видалення ресурсів і коригування кількості на незачеплених локаціях зберігаються. Прийнятні зазначені користувачем варіанти — явний вибір локацій для переформування або автоматичне оновлення тільки зачеплених техкартою. Для розгорнутого dev перевіряється наявний варіант preview та явного вибору конфліктного рядка; незачеплена локація захищена повністю. Вимоги не переписуються під фактичну реалізацію.

Детальніший default для ручного конфлікту на зачепленому ресурсі запит не визначає. Тест явно обирає нове значення A/S; збереження незачеплених B/control обов'язкове за обома дозволеними варіантами. Збереження самого id A не вимагається; незачеплений B має ті самі id, опис, період і output.

## AC і покриття

- AC-01: перерахунок після зміни техкарти не змінює незачеплену B з ручним додаванням, видаленням та кількістю, а також контрольну C; повторний однаковий generate не губить правки. TC-GP-SELECT-API-001 → unaffectedManualChangesSurviveRecalculationAndReplay.
- AC-02: structural edit створює нову версію техкарти; до reassignment snapshot/локальні плани незмінні, stale snapshot відхиляється400. Реальний replay з новою картою застосовує залежну потребу S20→30 та зберігає нові assignments. TC-GP-SELECT-API-003 → staleSnapshotDoesNotDestroyManualPlans; API-001 та обидва UI.
- AC-03: UI-перерахунок проходить через реальні вкладки й assignments; preview не змінює локальних планів. Скасування не викликає generate і не оновлює snapshot. TC-GP-SELECT-UI-001 → previewCancellationPreservesAllManualPlans.
- AC-04: явний вибір нового значення конфліктного A/S27→30 застосовує його без перезапису ручних B/control. TC-GP-SELECT-API-002 → explicitConflictChoiceUpdatesAffectedLocationOnly; UI-002 → explicitUiChoicePreservesOtherLocations.
- AC-05: читач без global-plan.generate не може обійти право прямим generate; дані незмінні. TC-GP-SELECT-API-004 → readerCannotRegeneratePlans; динамічний користувач, власні локації.
- AC-06: одночасна правка незачепленої B і перерахунок A зберігають обидві логічні зміни; конкурентний повтор generate не створює дублів і не губить ручні правки. Контрольовані409 допускають один replay лише після GET;500 неприпустимий. TC-GP-SELECT-API-005/006 → concurrentUnrelatedManualEditIsPreserved / concurrentRegenerationReplayIsIdempotent. Клієнтське перекриття доводиться, перекриття транзакцій БД — ні.

## Сценарій і фактичний payload

Власні root/A/B/C. GP: P10 на A, Q5/T6/V7 на B; P потребує S2, S виробляється на A. Перша генерація дає A=P10/S20 і B=Q5/T6/V7. Ручна B стає T99/V7/M4: Q прибрано, T змінено, M додано. C має окремий власний план M8. Structural edit карти P: S2→S3; повторні blocks взяті зі збереженого snapshot, замінено лише карту й залежну assignment S30 відповідно до UI rescale. Без порожніх assignments.

Розгорнутий bundle GlobalPlanWizardPage-B4R5hywV.js підтверджує POST /global-plans/{id}/generate/preview з blocks і POST /generate з blocks,takeGenerated=[{storageId,resourceId}]. Preview: locations/lines, conflict choices. Прочитаний origin/develop відстає від розгорнутого dev. Endpoint preview додано до ApiEndpointDefinition; URL не дублюється в новому API-коді.

Перевірено 2026-11-20 на dev: 8 PASS / 0 FAIL / 0 SKIP, configuration failures 0; cleanup 8 PASS. Framework suite: 145 PASS, включно з RegressionSuiteCompletenessTest. [Фактичний звіт](audits/2026-11-20/gp-selective-20261120-01/report.md). Автотест GlobalPlanSelectiveRegenerationTest, fixture GlobalPlanSelectiveFixture, підтримуваний suite global-plan-selective-regeneration; реєстрація в global-plans/ui/regression. Статус недоступної production TCM відокремлено від результатів ERP.

Cleanup лише власних GP/планів/карт/ресурсів/локацій з GET підтвердженням; успішні HTTP записуються до унікального manifest до assert. Масовий sweep вимкнений. Початкова генерація, stale guard, snapshot replay, повтор, права й конкуренція — суміжна регресія. Повна ERP-регресія, історичні періоди, експорти та виробничі замовлення не входять до цього scope.
