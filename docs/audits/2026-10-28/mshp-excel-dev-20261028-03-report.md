# Списання МШП — експорт в Excel: dev, 28.10.2026

## Підсумок

**11 PASS / 0 FAIL / 0 SKIP**, помилок конфігурації та cleanup немає. Експорт: 8 PASS; суміжна регресія історії МШП: 3 PASS. Framework: **142 PASS / 0 FAIL / 0 SKIP**. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.

ERP: `https://dev.cukerochka.sbs`, API: `https://dev.cukerochka.sbs/server`. Час — Europe/Kyiv, UTC+02:00. Виконання `mshp-excel-dev-20261028-03`; підтримуваний suite `low-value-write-off-export`.

## Перевірено

- Реальна UI-кнопка завантажує XLSX через `GET /api/v1/storages/inventory/low-value-resources/export`; відповідь 200, без page/size.
- Точний склад рядків: дата, локація, ресурс, числова кількість, одиниця виміру, автор, український коментар. Два ресурси одного списання експортуються окремими рядками; перевірено 1.25 і 0.5.
- Пошук ресурсу та наступна зміна пошуку; категорії; локації A й A+B; період сьогодні–сьогодні з включними межами та вчора без збігів.
- Перетин ресурсу, категорії, локації та періоду; скидання; порожня вибірка не містить сторонніх чи попередніх даних.
- З другої сторінки таблиці експортуються всі 26 операцій: 27 рядків ресурсів без дублів чи втрат.
- Бухгалтер читає історію та завантажує Excel; користувач без права отримує 403 у прямому API історії й експорту та на UI-маршруті, кнопка недоступна.
- Повторні GET підтверджують незмінність власних операцій і залишків A/B після експорту.
- Суміжна регресія: API-фільтри/пагінація (TC-MSHP-API-007), RBAC (TC-MSHP-API-008), UI-фільтри (TC-MSHP-UI-010).

Дефектів продукту в перевірених сценаріях не виявлено. Окремий race-сценарій не потрібен: експорт читає дані й не генерує номерів, резервів або змін залишків. Редагування історичних операцій та конкурентне списання належать окремій функціональності.

## Cleanup

Власні списання та надходження видалені; нульові складські рядки прибрані. Всі динамічні локації й ресурси архівовані з перевіркою GET, власні категорії видалені з повторним читанням списку, створені актори деактивовані з повторним GET. Обидва методи cleanup класів — PASS.

Незалежна read-only перевірка після прогону підтвердила **14 архівованих сутностей**: 6 локацій та 8 ресурсів двох fixtures; обидва manifest мають порожні operations і receives. Чужі дані не змінювались; suite sweep вимкнений.

- [Незалежний cleanup readback](mshp-excel-cleanup-readback.json).
- [Маніфести](mshp-excel-dev-20261028-03-evidence/cleanup-manifests/).

## Тести та відтворення

- [Вимоги, AC, кейси](../../MSHP_EXCEL_EXPORT_TEST_PLAN.md).
- [UI/API сценарії](../../../src/test/java/com/erp/tests/ui/LowValueWriteOffExportUiTest.java).
- [Fixture](../../../src/main/java/com/erp/fixtures/LowValueWriteOffExportFixture.java).
- [XLSX assertions](../../../src/main/java/com/erp/utils/assertions/LowValueWriteOffExportAssertions.java).
- [Suite](../../../src/test/resources/suites/low-value-write-off-export.xml).

```powershell
./scripts/run_low_value_write_off_dev.ps1 -Suite low-value-write-off-export -RunId <unique-run-id>
./scripts/run_low_value_write_off_dev.ps1 -Suite framework -RunId <unique-framework-id>
```

## Докази

- [TestNG: 11 PASS](mshp-excel-dev-20261028-03-evidence/testng-results.xml).
- [Framework: 142 PASS](mshp-excel-framework-20261028-03-testng.xml).
- [Усі статуси, тривалість і вкладення](mshp-excel-dev-20261028-03-results.json).
- [Контракт розгорнутого dev](mshp-excel-deployed-contract.md).
- [Excel із другої сторінки: всі 27 рядків](mshp-excel-dev-20261028-03-evidence/TC-MSHP-XLSX-UI-007-65.xlsx).
- [Скріншот журналу й експорту](mshp-excel-dev-20261028-03-evidence/TC-MSHP-XLSX-UI-001-0.png).

Збережено 25 скріншотів, 13 XLSX і 13 фактичних запитів експорту. Тести не обмежуються HTTP-статусом: Apache POI перевіряє кожний рядок і числовий тип кількості.

## TCM — збережено та повторно прочитано

Production TCM — `http://tcm.lab`, project 1, MCP `tcm-ai-prod`:

- [REQ-MSHP-EXCEL: вимога, 3 AC, 8 активних автоматизованих кейсів](http://tcm.lab/projects/1?feature=186).
- [Прогін експорту 235: 8 PASS](http://tcm.lab/test-runs/235).
- [Суміжна регресія 236: 3 PASS](http://tcm.lab/test-runs/236).
- [Повна верифікація](mshp-excel-production-final-verified.json).

Local TCM — `http://localhost:18100`, project 1, прямий AI API; MCP `tcm-ai` налаштований на порт 8100 й для local не використовувався:

- [REQ-MSHP-EXCEL: вимога, 3 AC, ті самі 8 кейсів](http://localhost:18100/projects/1?feature=181).
- [Прогін експорту 296: 8 PASS](http://localhost:18100/test-runs/296).
- [Суміжна регресія 297: 3 PASS](http://localhost:18100/test-runs/297).
- [Верифікація вимог/кейсів](mshp-excel-local-final-requirements.json), [збережений прогін](mshp-excel-dev-20261028-03-local-run.json), [збережена регресія](mshp-excel-dev-20261028-03-journal-regression-local-run.json).

Середовище всіх TCM-прогонів — **ERP dev**, незалежно від середовища TCM. Всі результати зіставлені з automation IDs; unmatched/outOfScope порожні. Синхронізацію завершено в обох TCM.

## Історія діагностики

Початкові прогони 01 і 02 містять помилки тестових селекторів (синтаксис/прапорці регулярного виразу та застарілі підписи порожнього стану/пагінації), а не підтверджені дефекти ERP. Їх виправлено, початкові результати не перезаписано: production 232/233, local 293/294. Суміжна регресія прогону 02 — 3 PASS (production 234, local 295). Cleanup обох запусків — без configuration failures.

Перший framework-запуск у sandbox не завершився й був зупинений після діагностики; loopback-тести повторено з потрібним доступом. Наступний framework мав 140 PASS, остаточний після всіх змін — 142 PASS. Непідтверджених PASS не публікували.
