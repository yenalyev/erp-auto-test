# Виробничі зміни та планування

Прогін `production-shift-sync-dev-20261202-173346-01` від 2 грудня 2026 року виконано на dev ERP. Застосунок працював на `https://dev.cukerochka.sbs`, API — на `https://dev.cukerochka.sbs/server`. Календарні дати сценарію визначено за Europe/Kyiv.

## Підсумок прогону

- ERP — **3 PASS, 5 FAIL, 0 SKIP**, без збоїв конфігурації TestNG. Нові перевірки фічі дали 4 FAIL. Суміжні — 3 PASS і 1 FAIL у перевірці доступу.
- Framework — **191 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
- Джерела результатів і доказів — [TestNG dev](dev-testng.xml), [TestNG framework](framework-testng.xml), [відповіді API](api-evidence.md), [стан кнопок редагування](ui-edit-controls.png), [екран після відкриття](ui-current-date-before.png), [екран після оновлення календаря та перезавантаження](ui-current-date-after.png).

## Покриття REQ-SHIFT

- **AC-01 · Довідник і доступ до локацій.** `TC-SHIFT-001` → `ShiftCrudApiTest.adminCanCreateReadDeleteShift` → PASS. Створений запис з’явився у списку. Після видалення контрольний запис залишився. `TC-SHIFT-002` → `ShiftCrudApiTest.outsiderCannotCreateShiftOnOwner1` → FAIL. Користувач із роллю власника іншої локації створив запис на локації сценарію з HTTP 200. Історія TCM уже містила FAIL цього кейсу. `TC-SHIFT-UI-001` → `CoverageGapUiSmokeTest.shiftsTabOpens` → PASS. `TC-SHIFT-UI-002` → `CoverageGapUiSmokeTest.productionCreateFormHasShiftField` → PASS. Режим без планування не проганяли, бо на перевіреному dev модуль доступний.
- **AC-02 · Блокування редагування.** `TC-SHIFT-SYNC-API-001` → `PlanningShiftSyncApiTest.dictionaryRejectsEditsForBothShiftSources` → FAIL. Обидва PUT довідника дали HTTP 200, а GET підтвердив нові версії обох записів із 06:20–13:50 та 7 працівниками. Початковий запис планування лишився незмінним. `TC-SHIFT-SYNC-UI-001` → `PlanningShiftSyncUiTest.bothShiftSourcesAreReadOnlyInProductionTab` → FAIL. Планова зміна заблокована, неперенесену можна відкрити на редагування.
- **AC-03 · Значення поточного дня.** `TC-SHIFT-SYNC-API-002` → `PlanningShiftSyncApiTest.dictionaryReadsCurrentPlanningDayAfterChanges` → FAIL. `TC-SHIFT-SYNC-UI-002` → `PlanningShiftSyncUiTest.productionTabDisplaysCurrentPlanningDayAfterReload` → FAIL. GET дня планування на 02.12 підтвердив 09:15–15:45 і 1 працівника, а після оновлення — 10:20–14:35 і 2 працівників. Розклад 03.12 залишився 12:10–20:40 і 1 працівник. API та екран виробничого довідника в обох читаннях зберегли 07:00–19:00 і 0 працівників. Контрольний неперенесений запис у сценарії синхронізації залишився незмінним.

Суміжна регресія охопила життєвий цикл довідника, доступ іншого власника, навігацію і форму виготовлення. Повна ERP-регресія поза межами цієї перевірки. Заборона запису й вибір розкладу за датою перевірені послідовними запитами. Обидва інваріанти порушено без одночасних дій. Сценарій конкурентного редагування окремо не запускався.

## Ревізії Forgejo

- Backend, `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch успішний. Отримано і прочитано `forgejo/develop` на `279ed5287620fc38907c2b1efe492baab46dff9a`. Локальний `develop` мав 0 власних комітів і відставав на 349. Через незбережені зміни в робочому дереві checkout не перемикали. Код читали через Git refs.
- Frontend, `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch успішний. Отримано і прочитано `forgejo/develop` на `317617b5ccf4cb1a35a26bf75a525ae481943bc3`. Локальний `develop` мав 0 власних комітів і відставав на 445. Через незбережені зміни в робочому дереві checkout не перемикали. Код читали через Git refs.
- У прочитаному backend `ShiftFacade.getAll` формує відповіді з legacy записів і додає статус керування плануванням. Його шлях `update` зберігає нову версію довідника. У frontend `ShiftPage` передає режим блокування для секції `PLANNING`. Фактичну поведінку dev підтверджують API та UI результати прогону.

## Очищення тестових даних

Усі чотири `cleanupShifts` пройшли. Планові зміни 371, 373, 380 і 382 мають статус `DELETED` за повторним GET планування. Тестові неперенесені зміни відсутні у списках, персонал 400–403 видалено та повторно звірено. У суміжній регресії запис, створений тестом доступу, видалено, а тестове надання прав відкликано.

Окремий GET після прогону підтвердив `active=false` і HTTP 200 для всіх 13 локацій прогону, ID 14882–14894.

## Синхронізація TCM

- Production TCM — [REQ-SHIFT і кейси](http://tcm.local/projects/1?feature=101), [прогін 460](http://tcm.local/test-runs/460). Оновлено AC-01 (404), додано AC-02 (1112) й AC-03 (1113). Чотири кейси синхронізації мають внутрішні ID 2632–2635.
- Stage TCM — [REQ-SHIFT і кейси](http://localhost:18100/projects/1?feature=101), [прогін 157](http://localhost:18100/test-runs/157). Оновлено AC-01 (404), додано AC-02 (598) й AC-03 (599). Чотири кейси синхронізації мають внутрішні ID 1460–1463.

В обох TCM повторно прочитано вимогу, зв’язки трьох AC з вісьмома автокейсами та підсумки завершеного прогону dev. У кожному прогоні збережено 3 PASS і 5 FAIL із фактичними причинами падіння. Після повторної синхронізації у кожному TCM є один запис цього прогону.
