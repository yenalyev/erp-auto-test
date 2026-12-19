# Ретест нульових кандидатів несерійного виробництва — 19.12.2026

ERP dev: UI https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server.
Фактичний підтримуваний suite `non-series-stock-options`: **8 PASS / 0 FAIL /
0 SKIP**, configuration failures 0. Описаний дефект у цьому прогоні не
відтворився. Історичні невдалі прогони збережено без змін.

## AC → TC → автотест → доказ

Чинна вимога: [REQ-NSP-STOCK-OPTIONS](../../../REQ-NSP-STOCK-OPTIONS.md).
План до запуску: [plan.md](plan.md). Методи UI належать
[NonSeriesStockOptionsUiTest](../../../../src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java).
Повні фактичні результати й 27 скріншотів: [execution.md](execution.md),
[TestNG](surefire/testng-results.xml), [хеші тестового коду](tested-source-hashes.md).

| AC користувача / чинний AC | TC-NSP-STOCK- / метод | Результат |
|---|---|---|
| Збережені рядки незалежно від stock / AC-04 | UI-004 / editKeepsPreviouslyConsumedMaterialAtZeroStock | PASS: обидва рядки 3/0.125 видимі, доступно 3/0.25; зміна опису, save, GET без повторного списання. [Екран](allure/081b0af6-8031-41b1-8eb2-fb33e6dbdab9-attachment.png) |
| Нові кандидати лише з додатного локального stock / AC-05 | UI-005 / editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage | PASS: рівно B/C, A при поточному 0 відсутній у списку й пошуку; інша локація/каталог виключені; save і GET трьох рядків, точна зміна тільки C. [Список](allure/88e68681-3ee8-441c-9dca-5f5d7220015e-attachment.png), [пошук A](allure/d08ee44e-9b4d-4b80-8c54-2a6b6a4de203-attachment.png) |
| Без додатних залишків порожній список / AC-05 | UI-006 / editHasNoAddOptionsWhenAllLocalStockIsConsumed | PASS: повний список та пошук A/B/C порожні, рецепт і запаси поточної/контрольної локацій незмінні. [Список](allure/57b5d5d1-6c12-423a-b83a-1d04aa27a4e7-attachment.png), [пошук невикористаного C](allure/5a548dd2-5d93-4541-9f72-83b0cd591825-attachment.png) |
| Межа stock + попередня витрата / AC-04 | UI-007 / editValidatesCurrentStockPlusPreviouslyConsumedQuantity | PASS: 3/0.25 дозволено, 3.001/0.251 блокуються; GET рецепта/запасів незмінний. [Блокування](allure/3f42b89a-8e23-48fc-91f5-665874c5dc09-attachment.png) |
| Суміжні AC-01/02 | API-001 / formSourceKeepsExactLocalQuantitiesAndIsolation | PASS: джерело точних кількостей та ізоляція main/control/empty |
| Суміжні AC-01/02 | UI-001 / listsOnlyNonZeroLocalStockIncludingFractions | PASS: створення, дробові, нульові, повний список і пошук |
| Суміжний AC-03 | UI-002 / reopeningReflectsStockTransitions | PASS: повторне відкриття після 0→0.5→0 |
| Суміжний AC-02 | UI-003 / switchingLocationsDoesNotLeakOptionsIntoEmptyLocation | PASS: реальна зміна workspace й порожня локація |

Усі чотири AC користувача підтверджено в зазначених сценаріях.
Повна ERP-регресія, інші ролі, конкурентне списання та server-side overdraw
не виконувалися. Обґрунтування scope перегонів — у плані.

## Зміни та актуальність

Дублі не додавалися. UI-006 посилено пошуком усіх трьох нульових ресурсів
і накопиченням помилок списку/пошуку перед фінальним assert; GET та перевірка
незмінності виконуються навіть при неправильному списку. Очікування не послаблено.
Документація й TCM payload уточнені відповідно. Класи вже зареєстровані в
regression, non-series-production та ui; виконано підтримуваний domain suite.

Обидва Forgejo fetch успішні. Dirty checkout не оновлювали й не редагували.
URL, гілки, робочі SHA, fetched/read SHA та витяги реалізації —
[source-evidence.md](source-evidence.md). У frontend develop новий рядок
використовує `opt.inStock`, а збережений також допускає власний resource ID.
Це пояснює очікуваний відбір у коді; збіг розгорнутого SHA не встановлено.

## Cleanup

PASS: власні виробництва видалені, складські рядки прибрані; 8 локацій і
10 ресурсів архівовано з GET active=false. Обидва fixture cleanup та
globalTeardown PASS. [ID та підтвердження](cleanup.md). Масовий sweep вимкнено.

## TCM і перевірки framework

Stage: [вимога, 5 AC, 8 кейсів](http://localhost:18100/features/163),
[dev-прогін 497](http://localhost:18100/test-runs/497): 8 matched, unmatched=0;
статуси всіх items і кейсів перевірено повторним GET.
[Контракт](tcm-stage-readback.md), [прогін](tcm-stage-run.md).
Production: [вимога, 5 AC, 8 кейсів](http://tcm.local/features/233),
[dev-прогін 825](http://tcm.local/test-runs/825): matched=8, unmatched=0;
статуси всіх items і кейсів перевірено повторним GET.
[Контракт](tcm-production-readback.md), [прогін](tcm-production-run.md).

`framework`: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures 0;
`RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`
PASS. [Підсумок](framework-summary.md), [TestNG](framework/testng-results.xml).
`git diff --check` для змінених тесту, документації та sync-скрипта PASS.

TCM використовував явні AI API endpoint-и `http://tcm.local` та
`http://localhost:18100`, project 1. MCP-пошук повернув fetch failed, тому
його результат не використано як контракт. Початкові sandbox-спроби
мережевого доступу не пройшли; доступ через дозволений запуск підтверджено.
Перший stage readback виявив зміну локального документа під час синхронізації;
фінальну незмінну редакцію повторно записано і перевірено. Повільний перший
production sync зупинено; ідемпотентний повтор із кешуванням DNS лише всередині
процесу завершився успішно. Endpoint, токен і сервер не змінювалися.
Історичні прогони та стабільні REQ/AC/TC ID збережені.

Перед імпортом сформовано [окремий payload цього виконання](tcm-import.md),
remoteRunId `nsp-add-zero-dev-20261219-r1`, ERP environment=dev.

Статус роботи агента: **завершено**. Стан продукту: **PASS у перевіреному scope**,
описаний дефект не відтворено на поточному dev. Cleanup і синхронізація обох TCM
підтверджені; висновок не поширюється на неперевірені частини поза scope.
