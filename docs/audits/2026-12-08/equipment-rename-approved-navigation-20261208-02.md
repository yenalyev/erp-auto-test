# Майно: погоджена навігація до моделей, 08.12.2026

## Результат

**16 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**.
8 TC фічі й 8 TC суміжної підказки пройшли на dev.
Framework: **191 PASS / 0 FAIL / 0 SKIP**;
`RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
За погодженим контрактом AC-01…AC-07 — PASS у scope цього suite.

## Погоджений контракт

Після попереднього ретесту користувач відповів «приймаємо за вимогу» на
опис перенесення моделей до групи «Майно». Актуальний AC-03:
«Майно → Моделі майна → /equipment-models». Вкладка «Майно» на `/resources`
не вимагається. «Категорії майна» в цій самій групі зберігає маршрут
`/equipment-categories`.

Оновлено [REQ-EQU-NAME](../../REQ-EQU-NAME.md), TC-EQU-NAME-UI-004
і `EquipmentTerminologyUiTest#propertyGroupModelsTabKeepsModelRoute`.
Стабільний TC ID збережено. Тест виконує реальні кліки меню й вкладки,
перевіряє URL, назву вкладки, доступність фільтра та відсутність старого
терміна в системному тексті. Загальні hooks перевіряють відсутність
бізнес-записів UI і незмінність трьох власних одиниць повторним GET.

Попередній FAIL TC-EQU-NAME-UI-004 зберігається в
[історичному звіті](equipment-rename-retest-20261208-01.md) та прогонах
[production 538](http://tcm.local/test-runs/538) / [stage 239](http://localhost:18100/test-runs/239).
Він не є відкритим дефектом за новим погодженим контрактом.

## Scope і перевірки

ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server/api/v1.
Підтримуваний suite `equipment-terminology`: 8 TC фічі + 8 TC суміжної підказки.
Після зміни Java-тесту також `framework`, включно з RegressionSuiteCompletenessTest.
Прогін `equipment-rename-approved-navigation-20261208-02`, Java 21,
окремі output/log/Allure/TestNG у `target` під цим ID.

ADMIN; усі локації та одиниці створюються динамічними fixtures;
для суміжної підказки також динамічний PRIMARY_LOCATION_OWNER.
Tracked cleanup увімкнений, глобальний orphan sweep вимкнений.
Перегони не потрібні: навігація і системні назви не мають інваріанта
конкурентної зміни залишків чи резервів. Повна ERP/RBAC-регресія поза scope.
SUT не редагувався. Ревізії Forgejo та прочитаний контракт наведено
в попередньому звіті цього сеансу; повторного читання SUT не було.

## AC → TC → автотест

Усі наведені нижче TC мають фактичний результат PASS у новому прогоні.

- AC-01 → TC-EQU-NAME-UI-001 → `sidebarAndListUsePropertyNameAndKeepRoute`.
- AC-02 → TC-EQU-NAME-UI-002 → `createFormAdviceAndCancellationUsePropertyName`.
- AC-03 → TC-EQU-NAME-UI-003 → `categoriesTabUsesPropertyName`;
  TC-EQU-NAME-UI-004 → `propertyGroupModelsTabKeepsModelRoute`.
- AC-04 → TC-EQU-NAME-UI-005 → `operationHistoryUsesPropertyTabAndPreservesData`.
- AC-05 → TC-EQU-NAME-UI-006 → `assignmentSendAndReturnDialogsUsePropertyNameWithoutSaving`.
- AC-06 → TC-EQU-NAME-UI-007 → `historyExportUsesPropertyColumnAndPreservesOwnRecord`.
- AC-07 → TC-EQU-NAME-API-001 → `accessCatalogUsesPropertyNameForEquipmentPermissions`.

[UI-тести](../../../src/test/java/com/erp/tests/ui/EquipmentTerminologyUiTest.java),
[API-тест](../../../src/test/java/com/erp/tests/functional/equipment/EquipmentTerminologyApiTest.java).
Класи зареєстровані у regression і відповідних domain/UI suites.

## Докази та cleanup

- [Фактичні результати](equipment-rename-approved-navigation-20261208-02-results.json).
- [TestNG](equipment-rename-approved-navigation-20261208-02-evidence/testng-results.xml),
  [framework TestNG](equipment-rename-approved-navigation-20261208-02-evidence/framework-testng-results.xml).
- [Скріншот «Майно → Моделі майна»](equipment-rename-approved-navigation-20261208-02-evidence/485b36d4-db85-4124-9519-4cd84d85756d-attachment.png).
- [Cleanup manifest](equipment-rename-approved-navigation-20261208-02-evidence/04e86f7f-d110-4a89-8ab9-72df6a3c5be4-attachment.txt):
  marker `eqcomment-d1adb965`, одиниці 3411/3412/3413, локації 15842/15843/15844/15845,
  `errors=0`. Одиниці списано, отримання видалено з GET 404; моделі архівовано;
  локації деактивовано з повторним GET `active=false`.

`cleanupOwnedWorkspace` і `globalTeardown` — PASS; глобальний cleanup
прибрав також створені рольові дані суміжної підказки. Власні одиниці
залишилися незмінними після UI-кроків до початку cleanup.

## TCM

REQ-EQU-NAME/AC-03 та TC-EQU-NAME-UI-004 оновлено в обох TCM зі збереженням ID;
після оновлення перечитано документацію, AC та automation links.
Використано AI API фактичних endpoint, бо MCP налаштовані на старі адреси:
production `http://tcm.local`, stage `http://localhost:18100`, project 1.

- Production: [вимога й кейси](http://tcm.local/features/215),
  [прогін фічі 542 — 8 PASS](http://tcm.local/test-runs/542),
  [прогін підказки 543 — 8 PASS](http://tcm.local/test-runs/543),
  [sync/readback вимог](equipment-rename-approved-navigation-20261208-02-prod-sync.json),
  [readback прогонів і кейсів](equipment-rename-approved-navigation-20261208-02-prod-runs.json).
- Stage: [вимога й кейси](http://localhost:18100/features/143),
  [прогін фічі 242 — 8 PASS](http://localhost:18100/test-runs/242),
  [прогін підказки 243 — 8 PASS](http://localhost:18100/test-runs/243),
  [sync/readback вимог](equipment-rename-approved-navigation-20261208-02-stage-sync.json),
  [readback прогонів і кейсів](equipment-rename-approved-navigation-20261208-02-stage-runs.json).

У кожному TCM перевірено 16 фактичних PASS, `executionStatus=PASS` кейсів,
зв'язки з відповідною вимогою та AC, назву/опис оновленого TC-004,
документацію й відсутність unmatched/outOfScope. ERP environment — `dev`.
Новий remoteRunId створив окремі прогони; старі FAIL не переписувалися.

## Статус роботи

Завершено. Вимога погоджена, автотест адаптований, 7 AC підтверджені в
визначеному scope, framework і suite completeness пройшли, cleanup та
синхронізація обох TCM підтверджені. Відкритих дефектів у цьому scope немає.
