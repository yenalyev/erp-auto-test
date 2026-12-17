# Несерійне виробництво — три режими результату, 2026-10-31

ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server. Дата Europe/Kyiv. Повторний повний виклик test-feature за запитом користувача. Production ERP не тестується.

**Стан продукту в погодженому scope: 11 PASS / 0 FAIL / 0 SKIP**, configuration failures0. Усі7 AC виконані; історична гонка HTTP500 у цьому виконанні не відтворилася. Framework: **145 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS. Cleanup усіх11 сценаріїв PASS.

**Статус роботи агента: частково виконано.** Тестовий scope, перевірки коду, докази, cleanup і local TCM завершені. Production TCM недоступний через DNS; його вимоги/кейси/прогін цього виклику не синхронізовані. Умова завершення — відновити доступ до tcm.lab і виконати збережену процедуру з повторним GET. Це блокування синхронізації, а не дефект ERP.

## AC → TC → метод → результат і доказ

До запуску всі11 кейсів були заплановані; нижче фактичне виконання `nsp-output-dev-20261031-02`, 11:31:47–11:38:56 Europe/Kyiv. Повні TC ID мають префікс `TC-NSP-OUT-`.

- AC-01 → UI-001 → NonSeriesOutputUiTest.radioOptionsAreExclusive: **PASS**. Видима картка «Деталі», одна група, точні три опції, реальне натискання кожної та взаємовиключення. [Скріншот](ui-radio.png).
- AC-02 → API-001 stockOutput / UI-002 stockThroughUi: **PASS / PASS**. STOCK, ресурс і UUID-партія amount2, точний запас; без обладнання. UI додає2 до попередньо створених2, запас4. [Скріншот UI](ui-stock.png), повторні GET у [Allure-доказах](../nsp-output-dev-20261031-02-evidence/).
- AC-03 → API-002 equipmentOutput / UI-003 equipmentThroughUi: **PASS / PASS**. EQUIPMENT, два обладнання з точними серійними та унікальними інвентарними номерами, без складського ресурсу. [Скріншот](ui-equipment.png).
- AC-04 → API-003 noneOutput / UI-004 noneThroughUi: **PASS / PASS**. NONE, назва й запис, без ресурсу/партії/обладнання; фактичний UI POST не містить newProduct/productResourceId/equipment. [Скріншот](ui-none.png).
- AC-05 → API-001–004 і UI-002–004: **усі PASS**. Витрата6 із20 дає14, control9; invalid/overdraw не змінюють stock/journal/equipment; видалення виробництва повертає сировину20. [Фактичні результати й cleanup](../nsp-output-dev-20261031-02-results.json).
- AC-06 → API-005 conflictingOutputs / API-006 compatibleOutputs: **PASS / PASS**. Конфліктні POST отримали200/409, raw6; сумісні200/200, два виробництва1387/1388, чотири обладнання2800–2803, EQ-2026-1650–1653, raw8/control9. Перевірені точні серійні, одна модель та ізоляція. [Конфліктні інтервали](conflictingOutputs-intervals.txt), [сумісні інтервали](compatibleOutputs-intervals.txt), [збережений стан](compatibleOutputs-persisted-state.txt). Клієнтське перекриття доведене; перекриття транзакцій БД не доводиться. Повторів запитів у сумісному сценарії не було.
- AC-07 → API-007 outputScope: **PASS**. Динамічний керівник лише A; підміна control відхиляється403 для всіх режимів, її дані незмінні; NONE на A зберігається успішно. API-007 у [TestNG](../nsp-output-dev-20261031-02-testng.xml).

API: NonSeriesOutputApiTest; UI: NonSeriesOutputUiTest; fixtures: NonSeriesOutputFixture. Підтримуваний suite non-series-output, реєстрація у non-series-production/ui/regression; framework після зміни Java. Суміжна регресія: STOCK lifecycle, витрати/відкат, негативна атомарність, ізоляція та права. Повна ERP-регресія не потрібна для цього scope. Початковий вибір, локації без EQUIPMENT і редагування вже збереженого режиму не визначені запитом і не отримують нових очікувань.

Ризик перегонів обов'язковий: спільна сировина, нова модель й інвентарні номери. Наявні barrier-сценарії005/006 з прогрітою авторизацією, snapshot, інтервалами та повторним GET включені до запуску.

## Джерела коду

git fetch origin успішний для обох SUT. Робочі дерева містять сторонні зміни, тому checkout/ff не виконувався; stash/reset не застосовувалися. Локальні develop не мають комітів поза origin/develop (count0). Контракт прочитано через git show origin/develop, без редагування SUT.

- tk: branch codex/planerka; робочий HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; прочитаний remote SHA 2ddb6cffd69ef39e9a6e442401bd39a0b3d5d8dd.
- tk-ui: branch codex/planerka; робочий HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; прочитаний remote SHA 199cbdf99367542c2d1dbd7e76755855849a6552.

HEAD не дорівнює remote develop, свіжість робочих checkout не підтверджена. SHA розгорнутого dev невідомий; поведінку встановлює реальний прогін.

## Зміни й перевірки тестового коду

- [NonSeriesOutputPage](../../../../src/main/java/com/erp/pages/NonSeriesOutputPage.java): усі радіолокатори обмежені карткою з точним текстом «Деталі»; assert перевіряє її видимість, одну групу й три опції. Використано data-slot card, role й точні назви, без CSS-ланцюжків.
- [NonSeriesOutputUiTest](../../../../src/test/java/com/erp/tests/ui/NonSeriesOutputUiTest.java): уточнений контракт UI001, збережено стабільний TestCaseId та ключові скріншоти. [API-тести](../../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesOutputApiTest.java) і [fixture](../../../../src/main/java/com/erp/fixtures/NonSeriesOutputFixture.java) використані без послаблення очікувань.
- Нових runnable класів немає; обидва класи вже включені до domain/UI/regression і підтримуваного non-series-output suite. [Framework TestNG](framework-testng.xml):145PASS, configuration failures0; allRunnableErpTestsAreRegisteredInRegressionSuite PASS.
- Перший build `nsp-output-dev-20261031-01` зупинився до тестів через власну помилку типу Page.GetByRoleOptions після зміни на Locator. Виправлено на Locator.GetByRoleOptions; runtime-результатів першої спроби немає. Прогін02 містить повну успішну компіляцію628 main/428 test класів, потім11 фактично виконаних тестів.
- Framework запущено через `mvn -o surefire:test -Dsuite=framework` в окремій директорії з копією точних класів щойно скомпільованого прогону02. Повторна компіляція не виконувалась; результати feature не перезаписані. [Підсумок framework](framework-results.json).
- Синтаксис нового [TCM-скрипта](../../../../scripts/sync_tcm_nsp_output_retest.py) перевірено py_compile. Перевірка git diff --check для зачеплених активів успішна. Продуктовий код не змінювався.

Відтворення повного прогону з новим унікальним RunId:

```powershell
.\scripts\run_nsp_output_dev.ps1 -RunId nsp-output-dev-NEW
```

## Cleanup і докази

Усі11 cleanupOutputs **PASS**, configuration failures0. Власні динамічні A/control і сировина створені через fixtures, підготовка ADMIN. Власні виробництва та обладнання видалені з повторними GET, запаси прибрані, ресурси й локації архівовані з GET active=false, категорії видалені з GET400/404, порожні власні моделі архівовані204 з GET ARCHIVED/count0. Рольовий користувач деактивований; кеш тимчасової ролі очищений. Фіксовані ID локацій та OWNER_1 не використовуються. Масовий sweep вимкнений; сторонні дані не прибиралися. Неприбраних артефактів цього виконання немає.

[Структуровані результати](../nsp-output-dev-20261031-02-results.json), [TestNG](../nsp-output-dev-20261031-02-testng.xml), [індекс11 тестів і вкладень](evidence-index.json), [повні redacted Allure докази](../nsp-output-dev-20261031-02-evidence/) містять HTTP payload/response, повторні GET, скріншоти та cleanup. Скріншот EQUIPMENT переглянуто візуально: точні три опції знаходяться справа в панелі «Деталі».

## TCM

- Local [REQ/AC і11 кейсів](http://localhost:18100/features/188), [оновлений UI001](http://localhost:18100/test-cases/2278), [прогін405](http://localhost:18100/test-runs/405). Уточнено AC-01 і UI001 щодо картки «Деталі», до документації дочірньої фічі додано поточне покриття/звіт; інші AC й automation-зв'язки збережені. [Readback після оновлення](local-tcm-verified.json).
- Імпорт прогону02: **matched11/11**, unmatched0, outOfScope0; повторний GET прогону підтвердив11PASS і ERP environment=dev. [Імпорт/readback](../nsp-output-dev-20261031-02-local-tcm-run.json). Історичні прогони не переписані.
- [Фінальний readback REQ/AC,11 кейсів і прогону](local-tcm-final.json) звіряє незмінність збережених полів/automation та executionStatus=PASS усіх11 кейсів.
- Production TCM http://tcm.lab: MCP fetch failed; незалежний прямий AI GET не виконався через getaddrinfo failed [Errno11001]. Поточні production-об'єкти цього виклику не прочитані й не змінювалися. [Причина та команда продовження](production-tcm-blocker.md), [готовий payload фактичного прогону](../nsp-output-dev-20261031-02-tcm-import.json). Production-синхронізація залишається невиконаною; local MCP на іншому порту не використовувався, запити йшли явно на18100.

У погодженому функціональному scope немає невиконаних AC; результат обмежений описаними11 сценаріями та одним фактичним конкурентним виконанням. Повна ERP-регресія, початковий вибір, локації без EQUIPMENT і редагування режиму залишаються поза цим scope з наведених вище підстав. Невиконана дія повного циклу — синхронізація production TCM після відновлення доступу.
